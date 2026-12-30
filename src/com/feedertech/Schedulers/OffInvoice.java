package com.feedertech.Schedulers;



import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPrintSetup;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.hssf.util.Region;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;

@Component("OffInvoice")
public class OffInvoice extends MailUtility {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.OffInvoice}")
	public void setScheduleId(String val) {
		OffInvoice.scheduleId = val;
	}
	

	    public static final String DEFAULT_ENCODING = "UTF-8";
	    static BASE64Encoder enc = new BASE64Encoder();
        static BASE64Decoder dec = new BASE64Decoder();

        public void runScheduleJob() throws Exception {
		Connection conn = null;
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			System.out.println("OffInvoice####Start####");
			

			Class.forName("org.postgresql.Driver");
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
				psl.setString(2, "OffInvoice scheduler start");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
			
			ResultSet rs = null;

			PreparedStatement pst = null;
			// boolean flag = false;
			String date = null;
			PreparedStatement ps2 = conn
					.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

			String loadquery = null;

             // where   approved_dt ::date <= now()::date-1 ";

			loadquery = "select * from (select sh.INVOICE_NO, to_char(sh.invoice_dt,'dd/mm/yyyy') as invoice_dt,get_company(l.mlo) as customer,get_payer_account_name(sh.agent) as payer, " +
					" total as usd,sh.amttotal as local, sh.QUOTATION_NO,e.emp_name as CREATED_BY,'IMCO 5.1' as MISSED_SC , bh.BL_NO, " +
					" l.LOADING_ID,l.VOYAGE_ID,l.pol,l.pod,l.FPOD, 	to_char(l.SAILING_DT,'dd/mm/yyyy') SAILING_DT,to_char(l.approved_dt,'dd/mm/yyyy') approved_dt, " +
					" l.M20,l.M40,l.M45,l.D20,l.D40,l.D45,l.R20,l.R40,l.OOG20,l.OOG40,l.RI20,l.RI40,l.MH40,l.DH40,l.RH40,l.DI20,l.DI40,l.MI20,l.MI40,l.FLEXI_20,l.FLEXI_40, " +
					" l.IMco_20 as IMCO51_20,l.IMco_40 as IMCO51_40,l.OOG_SLOT_LOSS,l.no_of_teus TEUS,l.REMARKS,l.STACK_TYPE,l.SPECIAL,l.SHIPMENT, l.di45,l.odo20,l.odo40,l.oogi20,l.oogi40, " +
					" coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks, " +
					" (case when qc.nil_val = 'NIL' then 'S/C NOT APPLICABLE IN QUOTE' else 'S/C NOT DEFINED  IN QUOTE' end) as reason " +
					" from bill_of_lading_hdr bh,loading_summary l, singleinvoice_bl_dtl s, singleinvoice_hdr sh, employee_master e, quotation f, quotation_port_pair qp " +
					" left outer join quotation_container_charges qc on qp.quotation_no = qc.quotation_no and qc.qpp_id = qp.qpp_id and qc.surcharge_id ='SC0005' " +
					"  where f.quotation_no = sh.quotation_no and  qp.quotation_no = sh.quotation_no and qp.pol = bh.pol " +
					" and qp.pod = (case when bh.fpod is not null then bh.fpod else bh.pod end) and l.loading_id = bh.loading_no " +
					" and (l.imco_20 > 0 or l.imco_40 > 0) and bh.bl_no = s.bl_no and l.BL_GENERATED != 'C' " +
					" and sh.invoice_no = s.invoice_no and e.emp_id = sh.created_by " +
					" and sh.invoice_no not in (select invoice_no from invoice_con_dtl where sur_id ='SC0005') " +
					" UNION ALL " +
					" select sh.INVOICE_NO, to_char(sh.invoice_dt,'dd/mm/yyyy') as invoice_dt,get_company(l.mlo) as customer,get_payer_account_name(sh.agent) as payer, " +
					" total as usd,sh.amttotal as local, sh.QUOTATION_NO,e.emp_name as CREATED_BY,'IMCO' as MISSED_SC , bh.BL_NO, " +
					" l.LOADING_ID,l.VOYAGE_ID,l.pol,l.pod,l.FPOD, to_char(l.SAILING_DT,'dd/mm/yyyy') SAILING_DT,to_char(l.approved_dt,'dd/mm/yyyy') approved_dt, " +
					" l.M20,l.M40,l.M45,l.D20,l.D40,l.D45,l.R20,l.R40,l.OOG20,l.OOG40,l.RI20,l.RI40,l.MH40,l.DH40,l.RH40,l.DI20,l.DI40,l.MI20,l.MI40,l.FLEXI_20,l.FLEXI_40, " +
					" l.IMco_20 as IMCO51_20,l.IMco_40 as IMCO51_40,l.OOG_SLOT_LOSS,l.no_of_teus TEUS,l.REMARKS,l.STACK_TYPE,l.SPECIAL,l.SHIPMENT, l.di45,l.odo20,l.odo40,l.oogi20,l.oogi40, " +
					" coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks, " +
					" (case when qc.nil_val = 'NIL' then 'S/C NOT APPLICABLE IN QUOTE' else 'S/C NOT DEFINED  IN QUOTE' end) as reason " +
					" from bill_of_lading_hdr bh,loading_summary l, singleinvoice_bl_dtl s, singleinvoice_hdr sh, employee_master e, quotation f, quotation_port_pair qp" +
					" left outer join quotation_container_charges qc on qp.quotation_no = qc.quotation_no and qc.qpp_id = qp.qpp_id and qc.surcharge_id ='SC0002'  " +
					"  where f.quotation_no = sh.quotation_no and  qp.quotation_no = sh.quotation_no and qp.pol = bh.pol " +
					" and qp.pod = (case when bh.fpod is not null then bh.fpod else bh.pod end) and l.loading_id = bh.loading_no " +
					" and (l.di20 > 0 or l.di40 > 0 or di45 > 0 or l.ri20 > 0 or l.ri40 > 0 or l.oogi20 > 0 or l.oogi40 > 0) " +
					" and bh.bl_no = s.bl_no and l.BL_GENERATED != 'C' " +
					" and sh.invoice_no = s.invoice_no and e.emp_id = sh.created_by " +
					" and sh.invoice_no not in (select invoice_no from invoice_con_dtl where sur_id ='SC0002') " +
					/*" UNION ALL " +
					" select sh.INVOICE_NO, to_char(sh.invoice_dt,'dd/mm/yyyy') as invoice_dt,get_company(l.mlo) as customer,get_payer_account_name(sh.agent) as payer, " +
					" total as usd,sh.amttotal as local, sh.QUOTATION_NO,e.emp_name as CREATED_BY,'ODO' as MISSED_SC , bh.BL_NO, " +
					" l.LOADING_ID,l.VOYAGE_ID,l.pol,l.pod,l.FPOD, to_char(l.SAILING_DT,'dd/mm/yyyy') SAILING_DT,to_char(l.approved_dt,'dd/mm/yyyy') approved_dt, " +
					" l.M20,l.M40,l.M45,l.D20,l.D40,l.D45,l.R20,l.R40,l.OOG20,l.OOG40,l.RI20,l.RI40,l.MH40,l.DH40,l.RH40,l.DI20,l.DI40,l.MI20,l.MI40,l.FLEXI_20,l.FLEXI_40, " +
					" l.IMco_20 as IMCO51_20,l.IMco_40 as IMCO51_40,l.OOG_SLOT_LOSS,l.no_of_teus TEUS,l.REMARKS,l.STACK_TYPE,l.SPECIAL,l.SHIPMENT, l.di45,l.odo20,l.odo40,l.oogi20,l.oogi40, " +
					" coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks, " +
					" (case when qc.nil_val = 'NIL' then 'S/C NOT APPLICABLE IN QUOTE' else 'S/C NOT DEFINED  IN QUOTE' end) as reason " +
					" from bill_of_lading_hdr bh,loading_summary l, singleinvoice_bl_dtl s, singleinvoice_hdr sh, employee_master e, quotation f, quotation_port_pair qp " +
					" left outer join quotation_container_charges qc on qp.quotation_no = qc.quotation_no and qc.qpp_id = qp.qpp_id and qc.surcharge_id ='SC0013'  " +
					"  where f.quotation_no = sh.quotation_no and  qp.quotation_no = sh.quotation_no and qp.pol = bh.pol " +
					" and qp.pod = (case when bh.fpod is not null then bh.fpod else bh.pod end) and l.loading_id = bh.loading_no " +
					" and (l.odo20 > 0 or l.odo40 > 0) and bh.bl_no = s.bl_no and l.BL_GENERATED != 'C' " +
					" and sh.invoice_no = s.invoice_no and e.emp_id = sh.created_by " +
					" and sh.invoice_no not in (select invoice_no from invoice_con_dtl where sur_id ='SC0013') " +*/
					" UNION ALL " +
					" select sh.INVOICE_NO, to_char(sh.invoice_dt,'dd/mm/yyyy') as invoice_dt,get_company(l.mlo) as customer,get_payer_account_name(sh.agent) as payer, " +
					" total as usd,sh.amttotal as local, sh.QUOTATION_NO,e.emp_name as CREATED_BY,'RF' as MISSED_SC , bh.BL_NO, " +
					" l.LOADING_ID,l.VOYAGE_ID,l.pol,l.pod,l.FPOD, to_char(l.SAILING_DT,'dd/mm/yyyy') SAILING_DT,to_char(l.approved_dt,'dd/mm/yyyy') approved_dt, " +
					" l.M20,l.M40,l.M45,l.D20,l.D40,l.D45,l.R20,l.R40,l.OOG20,l.OOG40,l.RI20,l.RI40,l.MH40,l.DH40,l.RH40,l.DI20,l.DI40,l.MI20,l.MI40,l.FLEXI_20,l.FLEXI_40, " +
					" l.IMco_20 as IMCO51_20,l.IMco_40 as IMCO51_40,l.OOG_SLOT_LOSS,l.no_of_teus TEUS,l.REMARKS,l.STACK_TYPE,l.SPECIAL,l.SHIPMENT, l.di45,l.odo20,l.odo40,l.oogi20,l.oogi40, " +
					" coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,	" +
					" (case when qc.nil_val = 'NIL' then 'S/C NOT APPLICABLE IN QUOTE' else 'S/C NOT DEFINED  IN QUOTE' end) as reason " +
					" from bill_of_lading_hdr bh,loading_summary l, singleinvoice_bl_dtl s, singleinvoice_hdr sh, employee_master e, quotation f, quotation_port_pair qp " +
					" left outer join quotation_container_charges qc on qp.quotation_no = qc.quotation_no and qc.qpp_id = qp.qpp_id and qc.surcharge_id ='SC0003'  " +
					"  where f.quotation_no = sh.quotation_no and  qp.quotation_no = sh.quotation_no and qp.pol = bh.pol " +
					" and qp.pod = (case when bh.fpod is not null then bh.fpod else bh.pod end) and l.loading_id = bh.loading_no and (l.r20 > 0 or l.r40 > 0 or l.ri20 > 0 or l.ri40 > 0) and bh.bl_no = s.bl_no and l.BL_GENERATED != 'C' " +
					" and sh.invoice_no = s.invoice_no and e.emp_id = sh.created_by " +
					" and sh.invoice_no not in (select invoice_no from invoice_con_dtl where sur_id ='SC0003')" +
					" UNION ALL " +
					" select sh.INVOICE_NO, to_char(sh.invoice_dt,'dd/mm/yyyy') as invoice_dt,get_company(l.mlo) as customer,get_payer_account_name(sh.agent) as payer, " +
					" total as usd,sh.amttotal as local, sh.QUOTATION_NO,e.emp_name as CREATED_BY,'OOG' as MISSED_SC , bh.BL_NO, " +
					" l.LOADING_ID,l.VOYAGE_ID,l.pol,l.pod,l.FPOD, to_char(l.SAILING_DT,'dd/mm/yyyy') SAILING_DT,to_char(l.approved_dt,'dd/mm/yyyy') approved_dt, " +
					" l.M20,l.M40,l.M45,l.D20,l.D40,l.D45,l.R20,l.R40,l.OOG20,l.OOG40,l.RI20,l.RI40,l.MH40,l.DH40,l.RH40,l.DI20,l.DI40,l.MI20,l.MI40,l.FLEXI_20,l.FLEXI_40, " +
					" l.IMco_20 as IMCO51_20,l.IMco_40 as IMCO51_40,l.OOG_SLOT_LOSS,l.no_of_teus TEUS,l.REMARKS,l.STACK_TYPE,l.SPECIAL,l.SHIPMENT, l.di45,l.odo20,l.odo40,l.oogi20,l.oogi40, " +
					" coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,	" +
					" (case when (qc.nil_val = 'NIL' or l.special='Nil Slot Loss' ) then 'S/C NOT APPLICABLE IN QUOTE' else 'S/C NOT DEFINED  IN QUOTE' end) as reason " +
					" from bill_of_lading_hdr bh,loading_summary l, singleinvoice_bl_dtl s, singleinvoice_hdr sh, employee_master e, quotation f, quotation_port_pair qp " +
					" left outer join quotation_container_charges qc on qp.quotation_no = qc.quotation_no and qc.qpp_id = qp.qpp_id and qc.surcharge_id ='SC0006'  " +
					"  where f.quotation_no = sh.quotation_no and  qp.quotation_no = sh.quotation_no and qp.pol = bh.pol " +
					" and qp.pod = (case when bh.fpod is not null then bh.fpod else bh.pod end) and l.loading_id = bh.loading_no " +
					" and (l.oog_slot_loss > 0) and bh.bl_no = s.bl_no and l.BL_GENERATED != 'C' " +
					" and sh.invoice_no = s.invoice_no and e.emp_id = sh.created_by " +
					" and sh.invoice_no not in (select invoice_no from invoice_con_dtl where sur_id ='SC0006')" +
					" UNION ALL " +
					" select sh.INVOICE_NO, to_char(sh.invoice_dt,'dd/mm/yyyy') as invoice_dt,get_company(l.mlo) as customer,get_payer_account_name(sh.agent) as payer, " +
					" total as usd,sh.amttotal as local, sh.QUOTATION_NO,e.emp_name as CREATED_BY,'FLEXI' as MISSED_SC , bh.BL_NO, " +
					" l.LOADING_ID,l.VOYAGE_ID,l.pol,l.pod,l.FPOD, to_char(l.SAILING_DT,'dd/mm/yyyy') SAILING_DT,to_char(l.approved_dt,'dd/mm/yyyy') approved_dt, " +
					" l.M20,l.M40,l.M45,l.D20,l.D40,l.D45,l.R20,l.R40,l.OOG20,l.OOG40,l.RI20,l.RI40,l.MH40,l.DH40,l.RH40,l.DI20,l.DI40,l.MI20,l.MI40,l.FLEXI_20,l.FLEXI_40, " +
					" l.IMco_20 as IMCO51_20,l.IMco_40 as IMCO51_40,l.OOG_SLOT_LOSS,l.no_of_teus TEUS,l.REMARKS,l.STACK_TYPE,l.SPECIAL,l.SHIPMENT, l.di45,l.odo20,l.odo40,l.oogi20,l.oogi40, " +
					" coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,	" +
					" (case when qc.nil_val = 'NIL' then 'S/C NOT APPLICABLE IN QUOTE' else 'S/C NOT DEFINED  IN QUOTE' end) as reason " +
					" from bill_of_lading_hdr bh,loading_summary l, singleinvoice_bl_dtl s, singleinvoice_hdr sh, employee_master e, quotation f, quotation_port_pair qp " +
					" left outer join quotation_container_charges qc on qp.quotation_no = qc.quotation_no and qc.qpp_id = qp.qpp_id and qc.surcharge_id ='SC0032'  " +
					"  where f.quotation_no = sh.quotation_no and  qp.quotation_no = sh.quotation_no and qp.pol = bh.pol " +
					" and qp.pod = (case when bh.fpod is not null then bh.fpod else bh.pod end) and l.loading_id = bh.loading_no and l.special='FLEXI GENERAL' " +
					" and (l.flexi_20 > 0 or l.flexi_40 > 0) and bh.bl_no = s.bl_no and l.BL_GENERATED != 'C' " +
					" and sh.invoice_no = s.invoice_no and e.emp_id = sh.created_by " +
					" and sh.invoice_no not in (select invoice_no from invoice_con_dtl where sur_id ='SC0032')" +
					" UNION ALL " +
					" select sh.INVOICE_NO, to_char(sh.invoice_dt,'dd/mm/yyyy') as invoice_dt,get_company(l.mlo) as customer,get_payer_account_name(sh.agent) as payer, " +
					" total as usd,sh.amttotal as local, sh.QUOTATION_NO,e.emp_name as CREATED_BY,'OF' as MISSED_SC , bh.BL_NO, " +
					" l.LOADING_ID,l.VOYAGE_ID,l.pol,l.pod,l.FPOD, to_char(l.SAILING_DT,'dd/mm/yyyy') SAILING_DT,to_char(l.approved_dt,'dd/mm/yyyy') approved_dt, " +
					" l.M20,l.M40,l.M45,l.D20,l.D40,l.D45,l.R20,l.R40,l.OOG20,l.OOG40,l.RI20,l.RI40,l.MH40,l.DH40,l.RH40,l.DI20,l.DI40,l.MI20,l.MI40,l.FLEXI_20,l.FLEXI_40, " +
					" l.IMco_20 as IMCO51_20,l.IMco_40 as IMCO51_40,l.OOG_SLOT_LOSS,l.no_of_teus TEUS,l.REMARKS,l.STACK_TYPE,l.SPECIAL,l.SHIPMENT, l.di45,l.odo20,l.odo40,l.oogi20,l.oogi40, " +
					" coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks, " +
					" (case when qc.nil_val = 'NIL' then 'S/C NOT APPLICABLE IN QUOTE' else 'S/C NOT DEFINED  IN QUOTE' end) as reason " +
					" from bill_of_lading_hdr bh,loading_summary l, singleinvoice_bl_dtl s, singleinvoice_hdr sh, employee_master e, quotation f, quotation_port_pair qp " +
					" left outer join quotation_container_charges qc on qp.quotation_no = qc.quotation_no and qc.qpp_id = qp.qpp_id and qc.surcharge_id ='SC0001'  " +
					"  where f.quotation_no = sh.quotation_no and  qp.quotation_no = sh.quotation_no and qp.pol = bh.pol " +
					" and qp.pod = (case when bh.fpod is not null then bh.fpod else bh.pod end) and l.loading_id = bh.loading_no " +
					" and (l.m20 > 0 or l.m40 > 0 or l.m45 > 0 or l.d20 > 0 or l.d40 > 0 or l.d45 > 0) and bh.bl_no = s.bl_no and l.BL_GENERATED != 'C' " +
					" and sh.invoice_no = s.invoice_no and e.emp_id = sh.created_by " +
					" and sh.invoice_no not in (select invoice_no from invoice_con_dtl where sur_id ='SC0001')" +

					" UNION ALL " +
					" select sh.INVOICE_NO, to_char(sh.invoice_dt,'dd/mm/yyyy') as invoice_dt,get_company(l.mlo) as customer,get_payer_account_name(sh.agent) as payer, " +
					" total as usd,sh.amttotal as local, sh.QUOTATION_NO,e.emp_name as CREATED_BY,'OT/FR' as MISSED_SC , bh.BL_NO, " +
					" l.LOADING_ID,l.VOYAGE_ID,l.pol,l.pod,l.FPOD, to_char(l.SAILING_DT,'dd/mm/yyyy') SAILING_DT,to_char(l.approved_dt,'dd/mm/yyyy') approved_dt, " +
					" l.M20,l.M40,l.M45,l.D20,l.D40,l.D45,l.R20,l.R40,l.OOG20,l.OOG40,l.RI20,l.RI40,l.MH40,l.DH40,l.RH40,l.DI20,l.DI40,l.MI20,l.MI40,l.FLEXI_20,l.FLEXI_40, " +
					" l.IMco_20 as IMCO51_20,l.IMco_40 as IMCO51_40,l.OOG_SLOT_LOSS,l.no_of_teus TEUS,l.REMARKS,l.STACK_TYPE,l.SPECIAL,l.SHIPMENT, l.di45,l.odo20,l.odo40,l.oogi20,l.oogi40, " +
					" coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks, " +
					" (case when qc.nil_val = 'NIL' then 'S/C NOT APPLICABLE IN QUOTE' else 'S/C NOT DEFINED  IN QUOTE' end) as reason " +
					" from bill_of_lading_hdr bh,loading_summary l, singleinvoice_bl_dtl s, singleinvoice_hdr sh, employee_master e, quotation f, quotation_port_pair qp " +
					" left outer join quotation_container_charges qc on qp.quotation_no = qc.quotation_no and qc.qpp_id = qp.qpp_id and qc.surcharge_id ='SC0042'  " +
					"  where f.quotation_no = sh.quotation_no and  qp.quotation_no = sh.quotation_no and qp.pol = bh.pol " +
					" and qp.pod = (case when bh.fpod is not null then bh.fpod else bh.pod end) and l.loading_id = bh.loading_no " +
					" and l.special='OT/FR IG' " +
					" and bh.bl_no = s.bl_no and l.BL_GENERATED != 'C' " +
					" and sh.invoice_no = s.invoice_no and e.emp_id = sh.created_by " +
					" and sh.invoice_no not in (select invoice_no from invoice_con_dtl where sur_id ='SC0042')" +


					" )temp where to_date(invoice_dt,'dd/mm/yyyy') = now()::date -1 order by temp.MISSED_SC,to_date(temp.invoice_dt,'dd/mm/yyyy') ";

			System.out.println("Query = "+loadquery);

			pst = conn.prepareStatement(loadquery);

			rs = pst.executeQuery();



			String filename = createExceltomail(rs, date);
			String path = ConfigurationProps.exportFilesPath;
			File fc = new File(path);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}

			 System.out.println(path);

			Email email = new Email();

			String from = "appsupport@marsaocean.com";
			//String from = "appsupport@marsaocean.com";

			String[] to = {"appsupport@marsaocean.com"};
			
		    //String[] to = {"md.abbasworld@gmail.com"};
	        //String[] to = {"sgopes@gmail.com"};
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			Calendar cal = Calendar.getInstance();

			StringBuffer st = new StringBuffer();

			st.append("Off Invoice Alert");
			st.append("\n\n\n Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
			st.append("\n\n Thanks,\n Team - marsashipping");

			email.setBodyText(st.toString());
			email.setSubject("Off Invoice Alert (MARSALINER)");
			String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
			email.setBccEmailAddress(bccMail);
			sendMail(email, path + filename);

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
		 
			psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "OffInvoice scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );

			System.out.println("OffInvoice####COMPLETED####");
		} catch (Exception e) {
			System.out.println("OffInvoice####ERROR####");
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			e.printStackTrace();

			throw e;

		}finally{
			conn.close();
		}
	}

	public static String createExceltomail(ResultSet rs, String date)
			throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet1 = wb.createSheet("Offinvoice");
		sheet1.setZoom(4, 5);
		HSSFRow header = sheet1.createRow((short) 0);
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		style.setFont(font);
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		HSSFCell cell = header.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("Offinvoice");

		sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 29));

		// HSSFFooter footer = sheet1.getFooter();
		sheet1.setFitToPage(true);
		sheet1.setMargin((short) 0, 0.20);
		sheet1.setMargin((short) 1, 0.20);
		sheet1.setMargin((short) 2, 0.20);
		sheet1.setMargin((short) 3, 0.20);
		// iSheet.setMargin(HSSFSheet.LeftMargin, 0);
		HSSFPrintSetup ps = sheet1.getPrintSetup();

		// sheet1.setAutobreaks(true);

		ps.setFitHeight((short) 1);
		ps.setFitWidth((short) 1);
		ps.setFooterMargin(0);
		ps.setLandscape(true);
		ps.setLeftToRight(true);
		ps.setScale((short) 75);
		ps.setPaperSize((short) 9);
		ps.setHeaderMargin(0);
		getheadings(sheet1, wb);
		HSSFRow hssfRow = null;

		int p1 = 2;

		//CellStyle dateCellStyle = wb.createCellStyle();

		HSSFCellStyle dateCellStyle = wb.createCellStyle();
		HSSFCellStyle colorCellStyle = wb.createCellStyle();
		HSSFCellStyle colorCellStyle1 = wb.createCellStyle();


		HSSFFont redFont = wb.createFont();
		redFont.setColor(HSSFColor.RED.index);

		HSSFFont greenFont = wb.createFont();
		greenFont.setColor(HSSFColor.BLUE.index);

		colorCellStyle.setFont(redFont);
		colorCellStyle1.setFont(greenFont);

		HSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);

		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");



			while(rs.next()){

						hssfRow = sheet1.createRow((short) p1);

						cell = hssfRow.createCell((short) 0);
						cell.setCellValue(rs.getString("INVOICE_NO"));

						Date today0 = dt1.parse(rs.getString("INVOICE_DT"));

						cell = hssfRow.createCell((short) 1);
						cell.setCellValue(today0);
						cell.setCellStyle(dateCellStyle);

						cell = hssfRow.createCell((short) 2);
						cell.setCellValue(rs.getString("CUSTOMER"));

						cell = hssfRow.createCell((short) 3);
						cell.setCellValue(rs.getString("PAYER"));

						cell = hssfRow.createCell((short) 4);
						cell.setCellValue(rs.getString("USD"));

						cell = hssfRow.createCell((short) 5);
						cell.setCellValue(rs.getString("LOCAL"));

						cell = hssfRow.createCell((short) 6);
						cell.setCellValue(rs.getString("QUOTATION_NO"));

						cell = hssfRow.createCell((short) 7);
						cell.setCellValue(rs.getString("CREATED_BY"));

						cell = hssfRow.createCell((short) 8);
						cell.setCellValue(rs.getString("MISSED_SC"));


						cell = hssfRow.createCell((short) 9);
						cell.setCellValue(rs.getString("MISSED_SC") +" "+ rs.getString("REASON"));
						if(rs.getString("REASON").toString().equals("S/C NOT APPLICABLE IN QUOTE")){
						cell.setCellStyle(colorCellStyle1);
						}else{
						cell.setCellStyle(colorCellStyle);
						}

						cell = hssfRow.createCell((short) 10);
						cell.setCellValue(rs.getString("BL_NO"));

						cell = hssfRow.createCell((short) 11);
						cell.setCellValue(rs.getString("LOADING_ID"));

						cell = hssfRow.createCell((short) 12);
						cell.setCellValue(rs.getString("VOYAGE_ID"));

						cell = hssfRow.createCell((short) 13);
						cell.setCellValue(rs.getString("POL"));

						cell = hssfRow.createCell((short) 14);
						cell.setCellValue(rs.getString("POD"));

						cell = hssfRow.createCell((short) 15);
						cell.setCellValue(rs.getString("FPOD"));

						Date today = dt1.parse(rs.getString("SAILING_DT"));


						cell = hssfRow.createCell((short) 16);
						cell.setCellValue(today);
						cell.setCellStyle(dateCellStyle);

						Date today1 = dt1.parse(rs.getString("APPROVED_DT"));

						cell = hssfRow.createCell((short) 17);
						cell.setCellValue(today1);
						cell.setCellStyle(dateCellStyle);

						cell = hssfRow.createCell((short) 18);
						cell.setCellValue(rs.getInt("M20"));

						cell = hssfRow.createCell((short) 19);
						cell.setCellValue(rs.getInt("M40"));

						cell = hssfRow.createCell((short) 20);
						cell.setCellValue(rs.getInt("M45"));

						cell = hssfRow.createCell((short) 21);
						cell.setCellValue(rs.getInt("D20"));

						cell = hssfRow.createCell((short) 22);
						cell.setCellValue(rs.getInt("D40"));

						cell = hssfRow.createCell((short) 23);
						cell.setCellValue(rs.getInt("D45"));

						cell = hssfRow.createCell((short) 24);
						cell.setCellValue(rs.getInt("R20") );

						cell = hssfRow.createCell((short) 25);
						cell.setCellValue(rs.getInt("R40"));

						cell = hssfRow.createCell((short) 26);
						cell.setCellValue(rs.getInt("OOG20"));

						cell = hssfRow.createCell((short) 27);
						cell.setCellValue(rs.getInt("OOG40"));

						cell = hssfRow.createCell((short) 28);
						cell.setCellValue(rs.getInt("RI20"));

						cell = hssfRow.createCell((short) 29);
						cell.setCellValue(rs.getInt("RI40"));

						cell = hssfRow.createCell((short) 30);
						cell.setCellValue(rs.getInt("MH40"));

						cell = hssfRow.createCell((short) 31);
						cell.setCellValue(rs.getInt("DH40"));

						cell = hssfRow.createCell((short) 32);
						cell.setCellValue(rs.getInt("RH40"));

						cell = hssfRow.createCell((short) 33);
						cell.setCellValue(rs.getInt("DI20"));

						cell = hssfRow.createCell((short) 34);
						cell.setCellValue(rs.getInt("DI40"));

						cell = hssfRow.createCell((short) 35);
						cell.setCellValue(rs.getInt("DI45"));

						cell = hssfRow.createCell((short) 36);
						cell.setCellValue(rs.getInt("ODO20"));

						cell = hssfRow.createCell((short) 37);
						cell.setCellValue(rs.getInt("ODO40"));

						cell = hssfRow.createCell((short) 38);
						cell.setCellValue(rs.getInt("OOGI20"));

						cell = hssfRow.createCell((short) 39);
						cell.setCellValue(rs.getInt("OOGI40"));

						cell = hssfRow.createCell((short) 40);
						cell.setCellValue(rs.getInt("MI20"));

						cell = hssfRow.createCell((short) 41);
						cell.setCellValue(rs.getInt("MI40"));

						cell = hssfRow.createCell((short) 42);
						cell.setCellValue(rs.getInt("FLEXI_20"));

						cell = hssfRow.createCell((short) 43);
						cell.setCellValue(rs.getInt("FLEXI_40"));

						cell = hssfRow.createCell((short) 44);
						cell.setCellValue(rs.getInt("IMCO51_20"));

						cell = hssfRow.createCell((short) 45);
						cell.setCellValue(rs.getInt("IMCO51_40"));

						cell = hssfRow.createCell((short) 46);
						cell.setCellValue(rs.getInt("OOG_SLOT_LOSS"));

						cell = hssfRow.createCell((short) 47);
						cell.setCellValue(rs.getInt("TEUS"));

						cell = hssfRow.createCell((short) 48);
						cell.setCellValue(rs.getString("REMARKS"));

						cell = hssfRow.createCell((short) 49);
						cell.setCellValue(rs.getString("quote_remarks"));

						cell = hssfRow.createCell((short) 50);
						cell.setCellValue(rs.getString("STACK_TYPE"));

						cell = hssfRow.createCell((short) 51);
						cell.setCellValue(rs.getString("SPECIAL"));

						cell = hssfRow.createCell((short) 52);
						cell.setCellValue(rs.getString("SHIPMENT"));


					p1++;

		}




		Properties pr = System.getProperties();
		String path = ConfigurationProps.exportFilesPath;
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		// System.out.println(path);
		FileOutputStream fileOut = new FileOutputStream(path
				+ "Offinvoice-" + date + ".xls");
		// BufferedOutputStream buffout = new BufferedOutputStream(new
		// FileOutputStream(path + "Raterpt.xls"));
		wb.write(fileOut);
		fileOut.close();
		return "Offinvoice-" + date + ".xls";
	}

	/**
	 * @param sheet1
	 * @param wb
	 */
	private static void getheadings(HSSFSheet sheet1, HSSFWorkbook wb) {

				HSSFRow row1 = sheet1.createRow((short) 1);
				// Or do it on one line.
				HSSFCellStyle style = wb.createCellStyle();

				setHeading(wb, style);
				setHeadingborder(wb, style);

				HSSFCell cell = row1.createCell((short) 0);
				cell.setCellStyle(style);
				cell.setCellValue("INVOICE NO");

				cell = row1.createCell((short) 1);
				cell.setCellStyle(style);
				cell.setCellValue("INVOICE DT");

				cell = row1.createCell((short) 2);
				cell.setCellStyle(style);
				cell.setCellValue("CUST.");

				cell = row1.createCell((short) 3);
				cell.setCellStyle(style);
				cell.setCellValue("PAYER");

				cell = row1.createCell((short) 4);
				cell.setCellStyle(style);
				cell.setCellValue("USD");

				cell = row1.createCell((short) 5);
				cell.setCellStyle(style);
				cell.setCellValue("LOCAL");

				cell = row1.createCell((short) 6);
				cell.setCellStyle(style);
				cell.setCellValue("QUOT. NO");

				cell = row1.createCell((short) 7);
				cell.setCellStyle(style);
				cell.setCellValue("CREATED BY");

				cell = row1.createCell((short) 8);
				cell.setCellStyle(style);
				cell.setCellValue("MISSED S/C");

				cell = row1.createCell((short) 9);
				cell.setCellStyle(style);
				cell.setCellValue("REASON FOR MISSING");

				cell = row1.createCell((short) 10);
				cell.setCellStyle(style);
				cell.setCellValue("BL NO");


				cell = row1.createCell((short) 11);
				cell.setCellStyle(style);
				cell.setCellValue("LOADING ID");

				cell = row1.createCell((short) 12);
				cell.setCellStyle(style);
				cell.setCellValue("VOYAGE");

				cell = row1.createCell((short) 13);
				cell.setCellStyle(style);
				cell.setCellValue("POL");


				cell = row1.createCell((short) 14);
				cell.setCellStyle(style);
				cell.setCellValue("POD");

				cell = row1.createCell((short) 15);
				cell.setCellStyle(style);
				cell.setCellValue("FPOD");

				cell = row1.createCell((short) 16);
				cell.setCellStyle(style);
				cell.setCellValue("SAILING DT");

				cell = row1.createCell((short) 17);
				cell.setCellStyle(style);
				cell.setCellValue("APPROVED DT");


				cell = row1.createCell((short) 18);
				cell.setCellStyle(style);
				cell.setCellValue("M20");

				cell = row1.createCell((short) 19);
				cell.setCellStyle(style);
				cell.setCellValue("M40");

				cell = row1.createCell((short) 20);
				cell.setCellStyle(style);
				cell.setCellValue("M45");

				cell = row1.createCell((short) 21);
				cell.setCellStyle(style);
				cell.setCellValue("D20");

				cell = row1.createCell((short) 22);
				cell.setCellStyle(style);
				cell.setCellValue("D40");

				cell = row1.createCell((short) 23);
				cell.setCellStyle(style);
				cell.setCellValue("D45");

				cell = row1.createCell((short) 24);
				cell.setCellStyle(style);
				cell.setCellValue("R20");

				cell = row1.createCell((short) 25);
				cell.setCellStyle(style);
				cell.setCellValue("R40");


				cell = row1.createCell((short) 26);
				cell.setCellStyle(style);
				cell.setCellValue("OOG20");

				cell = row1.createCell((short) 27);
				cell.setCellStyle(style);
				cell.setCellValue("OOG40");

				cell = row1.createCell((short) 28);
				cell.setCellStyle(style);
				cell.setCellValue("RI20");

				cell = row1.createCell((short) 29);
				cell.setCellStyle(style);
				cell.setCellValue("RI40");

				cell = row1.createCell((short) 30);
				cell.setCellStyle(style);
				cell.setCellValue("MH40");

				cell = row1.createCell((short) 31);
				cell.setCellStyle(style);
				cell.setCellValue("DH40");

				cell = row1.createCell((short) 32);
				cell.setCellStyle(style);
				cell.setCellValue("RH40");

				cell = row1.createCell((short) 33);
				cell.setCellStyle(style);
				cell.setCellValue("DI20");

				cell = row1.createCell((short) 34);
				cell.setCellStyle(style);
				cell.setCellValue("DI40");

				cell = row1.createCell((short) 35);
				cell.setCellStyle(style);
				cell.setCellValue("DI45");

				cell = row1.createCell((short) 36);
				cell.setCellStyle(style);
				cell.setCellValue("ODO20");

				cell = row1.createCell((short) 37);
				cell.setCellStyle(style);
				cell.setCellValue("ODO40");

				cell = row1.createCell((short) 38);
				cell.setCellStyle(style);
				cell.setCellValue("OOGI20");

				cell = row1.createCell((short) 39);
				cell.setCellStyle(style);
				cell.setCellValue("OOGI40");


				cell = row1.createCell((short) 40);
				cell.setCellStyle(style);
				cell.setCellValue("MI20");

				cell = row1.createCell((short) 41);
				cell.setCellStyle(style);
				cell.setCellValue("MI40");

				cell = row1.createCell((short) 42);
				cell.setCellStyle(style);
				cell.setCellValue("FLEXI 20");

				cell = row1.createCell((short) 43);
				cell.setCellStyle(style);
				cell.setCellValue("FLEXI 40");

				cell = row1.createCell((short) 44);
				cell.setCellStyle(style);
				cell.setCellValue("IM51 20");

				cell = row1.createCell((short) 45);
				cell.setCellStyle(style);
				cell.setCellValue("IM51 40");

				cell = row1.createCell((short) 46);
				cell.setCellStyle(style);
				cell.setCellValue("OOG SL");

				cell = row1.createCell((short) 47);
				cell.setCellStyle(style);
				cell.setCellValue("TOT TEUS");

				cell = row1.createCell((short) 48);
				cell.setCellStyle(style);
				cell.setCellValue("FLS REMARKS");

				cell = row1.createCell((short) 49);
				cell.setCellStyle(style);
				cell.setCellValue("QUOTE REMARKS");


			    cell = row1.createCell((short) 50);
				cell.setCellStyle(style);
				cell.setCellValue("STACK");

				cell = row1.createCell((short) 51);
				cell.setCellStyle(style);
				cell.setCellValue("SPECIAL");


				cell = row1.createCell((short) 52);
				cell.setCellStyle(style);
				cell.setCellValue("SHIPMENT");


	}

	    public static String base64encode(String text) {
	        try {
	            return enc.encode(text.getBytes(DEFAULT_ENCODING));
	        } catch (UnsupportedEncodingException e) {
	            return null;
	        }
	    }//base64encode

	    public static String base64decode(String text) {
	        try {
	            return new String(dec.decodeBuffer(text), DEFAULT_ENCODING);
	        } catch (IOException e) {
	            return null;
	        }
	    }//base64decode



	private static void setHeading(HSSFWorkbook wb, HSSFCellStyle cellStyle) {
		HSSFFont font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		cellStyle.setFont(font);
		cellStyle.setWrapText(true);

	}

	private static void setHeadingborder(HSSFWorkbook wb,
			HSSFCellStyle cellStyle) {
		HSSFFont font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		cellStyle.setFont(font);
		cellStyle.setWrapText(true);
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		cellStyle.setBottomBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		cellStyle.setLeftBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setRightBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		cellStyle.setTopBorderColor(HSSFColor.BLACK.index);


	}

}

