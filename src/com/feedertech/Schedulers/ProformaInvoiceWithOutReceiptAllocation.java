package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.salesmktg.proformainvoicerequest.ProformaBookingSummaryController;

@Component("ProformaInvoiceWithOutReceiptAllocation")
public class ProformaInvoiceWithOutReceiptAllocation extends MailUtility {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ProformaBookingSummaryController.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.ProformaInvoiceWithOutReceiptAlloc}")
	public void setScheduleId(String val) {
		ProformaInvoiceWithOutReceiptAllocation.scheduleId = val;
	}
	
	public void runScheduleJob() throws Exception {
		Connection conn = null;
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
	     
	 	String schedularSeqId = null;
		try {
			System.out.println(" Pending Allocation - Proforma Invoices ####START####");
			//conn = jdbcTemplate.getDataSource().getConnection();
			
			 conn = DriverManager.getConnection(db,user,password);
			 
			/*String schedularSeqId = null;
			ResultSet rsSeq=null;
			PreparedStatement pslSeq=conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
			rsSeq= pslSeq.executeQuery();
			while(rsSeq.next()){
				schedularSeqId = rsSeq.getString("scheduler_id");
			}*/
			
			 String ip ;
			 try(final DatagramSocket socket = new DatagramSocket()){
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

			PreparedStatement psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Pending Allocation - Proforma Invoices Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			StringBuffer st = new StringBuffer();
			String date = null;
			PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yyyy')  ");
			ResultSet	rsw = ps2.executeQuery();
			while (rsw.next()) {
				date=rsw.getString(1);
			}
			rsw.close();
			ps2.close();
			
			ProformaInvoiceWithOutReceiptAllocationBean bean = new ProformaInvoiceWithOutReceiptAllocationBean();

			String query1 = "select distinct em.emp_id as requestedBy from BOOKING_REQUEST_DETAIL bd  INNER JOIN BOOKING_REQUEST_HEADER bh on "
					+ "bh.BOOK_REQ_ID = bd.BOOK_REQ_ID INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID  LEFT OUTER JOIN MLO_MASTER MM "
					+ "ON bd.MLO = MM.MLO_CODE INNER JOIN proforma_invoice_request pir on pir.book_dtl_id = bd.book_dtl_id "
					+ "INNER JOIN proforma_invoice_bl_dtl pbl on pir.book_dtl_id =pbl.bl_no inner join employee_master em on em.emp_id=pir.created_by "
					+ "where pbl.invoice_no not in (select invoice from cb_receipt_invoice_dtl_proforma)";
			
			List<ProformaInvoiceWithOutReceiptAllocationBean> bean1 = new ArrayList<>();
			bean1 = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(ProformaInvoiceWithOutReceiptAllocationBean.class));

			for (int k=0;k<bean1.size();k++) {
				Email email = new Email();
				

				st.append("<html><body>");
				st.append("<div>Dear Team,</div><br><br>");
				st.append(
						"<div style=\"width:100%\">Pending Allocation - Proforma Invoices:" + "</b></div><br><br>");
				st.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
				st.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">SERIAL NO</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">BOOK. DTL ID</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">INVOICE NO</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">INVOICE DATE</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">VESSEL</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">VOYAGE</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">POL</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">POL SEQ</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">POD</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">POD SEQ</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">FPOD</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CUSTOMER</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">REQUESTED DATE</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">REQUESTED BY</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">LOADING AVAILABLE</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">LOADING APPROVED</th>"
						
						+ "</TR>");
				
			String flsquery = "select  ROW_NUMBER () OVER (ORDER BY invoice_dt) as srNo,bd.book_dtl_id as bookingDetailId, " + 
					"pbl.invoice_no as invoiceNo,TO_CHAR(pbl.invoice_dt,'DD-MM-YYYY') as invoiceDate,vm.VESSEL_NAME as vessel,"
					+ "bh.voyage_no as voyage,bd.POL,bd.polseq, bd.POD,bd.podseq,bd.FPOD,MM.MLO_SHORT_NAME as customer, "
					+ "TO_CHAR(pir.created_date,'DD-MM-YYYY') as requesteddate,concat(em.emp_id,' - ',em.emp_name) as requestedBy, "
					+ " case when ls.loading_id is not null then 'Yes' else 'No' end as loading_avail, "
					+ " case when ls.approved_dt is not null then 'Yes' else 'No' end as is_approved "
					+ "from BOOKING_REQUEST_DETAIL bd  INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID "
					+ "INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID  LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
					+ "INNER JOIN proforma_invoice_request pir on pir.book_dtl_id = bd.book_dtl_id "
					+ "INNER JOIN proforma_invoice_bl_dtl pbl on pir.book_dtl_id =pbl.bl_no "
					+ "inner join employee_master em on em.emp_id=pir.created_by "
					+ "left join loading_summary ls on ls.book_dtl_id = pir.book_dtl_id "
					+ " where pbl.invoice_no not in "
					+ "(select invoice from cb_receipt_invoice_dtl_proforma) and em.emp_id='"+bean1.get(k).getRequestedBy()+"' order by invoice_dt";

			PreparedStatement pst3 = conn.prepareStatement(flsquery);
			ResultSet rs3 = pst3.executeQuery();
			st.append("<tbody style=\"background: #efeded;\">");

			boolean flag=false;
			boolean failedFlag=false;
			boolean yetFlag=false;
			
			while (rs3.next()) {
				System.out.println(rs3.getString(12));
				st.append("<TR>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(1)+"</TD>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(2)+"</TD>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(3)+"</TD>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(4)+"</TD>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(5)+"</TD>"

							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(6)+"</TD>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(7)+"</TD>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(8)+"</TD>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(9)+"</TD>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(10)+"</TD>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(11)+"</TD>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(12)+"</TD>"

							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(13)+"</TD>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(14)+"</TD>"
							
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(15)+"</TD>"
							+ "<td style=\"padding: 6px;font-size: 12px;text-align: center;color: #000;\">"+rs3.getString(16)+"</TD>"
							
						+ "</TR>");
							flag=true;
			}
			pst3.close();
			rs3.close();
		st.append("</tbody>");
		st.append("</table><BR>");
		

		st.append("</body></html>");
		System.out.println("Row count is flag:"+flag);
		
		st.append("<br>");
		st.append("<div>Best Regards,</div>");
		//String emp = jdbcTemplate.queryForObject(ProformaBookingSummaryQueryUtil.getEmpName, new Object[] { userDetails.getUserId() }, String.class);

		st.append("Team - MARSALINER<br><br>");

		String from = "appsupport@marsaocean.com"; 
		
		String emailId = "";
		emailId = jdbcTemplate.queryForObject("select email_id from employee_master where emp_id='"+bean1.get(k).getRequestedBy()+"'", String.class);
		
		String[] to = new String[7];
		to[0] = emailId;
		to[1] = "appsupport@marsaocean.com";
		to[2] = "appsupport@marsaocean.com";
		to[3] = "leo@paragondynamics.in";
		to[4] = "appsupport@marsaocean.com";
		String[] ccmail = {"support@paragondynamics.in"};
		
		email.setFromEmailAddress(from);
		email.setToEmailAddress(to);
		email.setCcEmailAddress(ccmail);
		email.setBodyHtml(st.toString());
		email.setSubject("Pending Allocation - Proforma Invoices - "+date);
		String[] bccMail = { "sgopes@gmail.com" };
		email.setBccEmailAddress(bccMail);
	    if(flag){
		sendMail(email, "");
		//sendMail(email, "");
	    }
	    
		String finalstring="";
		for (int i = 0; i<to.length; i++) {
			finalstring += to[i]+",";
			}
		finalstring = finalstring.substring(0,finalstring.length()-1);
		System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+finalstring);

		String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "+
	" values (?,?,?,?,now()) ";
		
		PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
		 pstInsert.setString(1, email.getSubject());
		pstInsert.setString(2, email.getFromEmailAddress());
		pstInsert.setString(3, finalstring);
		pstInsert.setString(4, "N");
		int affectedRows = pstInsert.executeUpdate();
		System.out.println(affectedRows + " row(s) affected !!");
		pstInsert.close();
		
		st.delete(0, st.length());
			}
		psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
		psl.setString(1, scheduleId);
		psl.setString(2, "Pending Allocation - Proforma Invoices - end");
		psl.setString(3, schedularSeqId);
		psl.setString(4, ip);
		psl.execute();
		
		psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
		psl.setString(1, scheduleId);
		psl.execute();
		
		String msg ="Success";
		schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		
		System.out.println("Pending Allocation - Proforma Invoices ####COMPLETED####");
		
				
		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;
		}finally{			
			conn.close();
		}
	}


}
