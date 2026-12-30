package com.feedertech.Schedulers;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingYettoApproveBean;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;

@Component("TransLoadingYettoApprove")
public class TransLoadingYettoApprove extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SchedularSummary schedularSummary;

	private static String scheduleId;

	@Value("${scheduler.TransLoadingYettoApprove}")
	public void setScheduleId(String val) {
		TransLoadingYettoApprove.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		Connection conn = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		String schedularSeqId = null;

		try {
			System.out.println("TransPendingYetToApproveList####START####");

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rsSeqmanual = null;

			PreparedStatement pslSeqmanual = conn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			pslSeqmanual.setString(1, scheduleId);
			rsSeqmanual = pslSeqmanual.executeQuery();
			while (rsSeqmanual.next()) {
				schedularSeqId = rsSeqmanual.getString("scheduler_id");
				if (schedularSeqId.contains("SC")) {
					schedularSeqId = null;
				}
			}
			ResultSet rsSeq = null;
			if (schedularSeqId == null) {

				PreparedStatement pslSeq = conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "TransPendingList-Yet-To-Approve scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			ResultSet rs = null;
			PreparedStatement pst = null;
			
			String date = null;
			PreparedStatement ps2 = conn
					.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

			String loadquery = "with allrec as ( "
					+ "select bdf.book_dtl_id firstlegbookdtlid,l.voyage_id ,simcompanyname(l.mlo) mlo,l.loading_id firstlegloading,l.sailing_dt ,l.no_of_teus ,bl.bl_no firstlegbl,sbd.invoice_no,sh.total, trd.transhipment_dtl_id, brdl.book_dtl_id  legbooking,  lsl.loading_id  legloading,lsl.approved_by legapproved, brdl.flag legflag,trd.flag01 ,trd.flag12 ,trd.flag23 ,trd.flag34,trd.pol,trd.pot1,trd.pot2,trd.pot3,trd.pot4,l.fpod firstlegfpod,brdl.pod,brdl.fpod  legfpod,case when null_or_empty(lsl.approved_by)=false and ((trd.flag34=1 and brdl.flag::int =4 and get_port_iso(l.fpod)=get_port_iso(brdl.pod) ) or (trd.flag23=1 and brdl.flag::int =3 and get_port_iso(l.fpod)=get_port_iso(brdl.pod)) or (trd.flag12=1 and brdl.flag::int =2 and get_port_iso(l.fpod)=get_port_iso(brdl.pod) )) then 'Complete'  else 'Incomplete' end status "
					+ "from booking_request_detail bdf "
					+ "join transhipment_request_detail trd on trd.booking_req_dtl_id=bdf.book_dtl_id "
					+ "left join loading_summary l on l.book_dtl_id=bdf.book_dtl_id "
					+ "left join bill_of_lading_hdr bl on bl.loading_no=l.loading_id "
					+ "left join singleinvoice_bl_dtl sbd on sbd.bl_no=bl.bl_no "
					+ "left join singleinvoice_hdr sh on sh.invoice_no =sbd.invoice_no "
					+ "left join  booking_request_detail brdl on brdl.transhipment_dtl_id =trd.transhipment_dtl_id "
					+ "left join loading_summary lsl on lsl.book_dtl_id=brdl.book_dtl_id "
					+ "where trd.pot1<>trd.fpod "
					+ "and null_or_empty(l.special,'') not in ('DF','D/F','Not to be Invoiced','SLOT SWAP','SWAP') and null_or_empty(l.billing_terms,'') not in ('DF','D/F','Not to be Invoiced', 'SLOT SWAP','SWAP') "
					+ "and l.slot_code ='BA1000' and  l.flag ::int<=1 and l.sailing_dt >= current_date - interval '365 days' AND l.sailing_dt <= current_date "
					+ "order by bdf.book_dtl_id "
					+ "),completedleg as ( "
					+ "select transhipment_dtl_id from allrec where status='Complete' "
					+ "),dtls as ( "
					+ "select firstlegbookdtlid,firstlegloading,voyage_id,mlo,pol,pot1,pot2,pot3,pot4,firstlegfpod,sailing_dt,no_of_teus,firstlegbl,total,transhipment_dtl_id,legbooking, invoice_no,legloading,case when (no_of_teus = 0 and null_or_empty(legbooking) = true) then 'CA Requested' when status='Complete' and  null_or_empty(legapproved)=false then 'discharge complete' "
					+ "when (status='Incomplete' and null_or_empty(legbooking)=true) or (flag01=0or flag12 =0 or flag23 =0 or flag34=0 ) then 'Assign pending' "
					+ "when status='Incomplete' and null_or_empty(legloading)=true then 'Approval pending' "
					+ " else 'Approval pending'  end status1 from allrec where null_or_empty(invoice_no)=false and transhipment_dtl_id not in(select transhipment_dtl_id from completedleg) "
					+ ") "
					+ "select firstlegbookdtlid,firstlegloading,voyage_id voyage,mlo,pol,pot1,coalesce(pot2,'') pot2,coalesce(pot3,'') pot3,coalesce(pot4,'') pot4,firstlegfpod,sailing_dt sailingDate,no_of_teus teus,firstlegbl,total,transhipment_dtl_id transhipmentdtlid,coalesce(string_agg(legbooking,','),'') legbooking,coalesce(string_agg(legloading,','),'') legloading,string_agg(status1,',') curstatus  from dtls group by firstlegbookdtlid,firstlegloading,voyage_id,mlo,pol,pot1,pot2,pot3,pot4,firstlegfpod,sailing_dt,no_of_teus,firstlegbl,total,transhipment_dtl_id order by sailing_dt";

//			pst = conn.prepareStatement(loadquery);
//
//			rs = pst.executeQuery();
			
			List<TransLoadingYettoApproveBean> list = jdbcTemplate.query(loadquery,new BeanPropertyRowMapper<>(TransLoadingYettoApproveBean.class));

			String fileName = ConfigurationProps.exportFilesPath + "/TransLoadingYetToApprove_"+date+".xls";
			System.out.println(fileName);
			WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
			// workbook.createSheet("Report", 0);
			WritableSheet excelSheet = workbook.createSheet("Report", 0);
			workbook.write();
			workbook.close();
			try (OutputStream os = new FileOutputStream(fileName)) {
				List<String> headers = Arrays.asList("First Leg Booking", "First leg Loading", "Voyage", "MLO", "Pol", "Pot1", "Pot2", "Pot3", "Pot4", "Fpod", "Sailing Date", "Teus", "First Leg BL","Total Invoice Amount", "Transhipment Book Id", "Leg Wise Booking", "Leg Wise Loading", "Status");
				Context context = new Context();
				context.putVar("subLedger", list);
				SimpleExporter exporter = new SimpleExporter();

				exporter.gridExport(headers,list,
						"firstlegbookdtlid,firstlegloading,voyage,mlo,pol,pot1,pot2,pot3,pot4,firstlegfpod,sailingDate,teus,firstlegbl,total,transhipmentdtlid,legbooking,legloading,curstatus",
						os);

			} catch (Exception e) {
			}

			Email email = new Email();

			String from = "appsupport@marsaocean.com";
			String[] to = { "gowtham@paragondynamics.in","sathiyamoorthy@paragondynamics.in" };

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			Calendar cal = Calendar.getInstance();

			StringBuffer st = new StringBuffer();

			st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
			st.append("\n\n\n Thanks,\n Team - marsashipping");

			email.setBodyText(st.toString());
			email.setSubject("Transhipment Loadings Yet To Approve (MARSALINER)");
			String[] bccMail = { "support@paragondynamics.in", "marsafeeders@gmail.com", "sgopes@gmail.com" };
			email.setBccEmailAddress(bccMail);
			sendMail(email, fileName);

			String finalstring = "";
			for (int i = 0; i < to.length; i++) {
				finalstring += to[i] + ",";
			}
			finalstring = finalstring.substring(0, finalstring.length() - 1);

			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) " + " values (?,?,?,?,now()) ";

			PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
			pstInsert.setString(1, email.getSubject());
			pstInsert.setString(2, email.getFromEmailAddress());
			pstInsert.setString(3, finalstring);
			pstInsert.setString(4, "N");
			int affectedRows = pstInsert.executeUpdate();
			pstInsert.close();

			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "TransPendingList-Yet-To-Approve scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
			System.out.println("TransPendingYetToApproveList####SCHEDULER COMPLETED####" + System.currentTimeMillis());
		} catch (Exception e) {
			System.out.println("TransPendingYetToApproveList####SCHEDULER ERROR####" + System.currentTimeMillis());
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;

		} finally {
			conn.close();
			System.out.println("TransPendingYetToApproveList####SCHEDULER FINALLY_COMPLETED####" + System.currentTimeMillis());
		}

	}

}
