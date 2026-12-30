package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("SurveyorPoYetToApprove")
public class SurveyorPoYetToApprove extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;

	private static String scheduleId;
	@Value("${scheduler.surveyor.pendingApproval}")
	public void setScheduleId(String val) {
		SurveyorPoYetToApprove.scheduleId = val;
	}
	
//	@Async
	public void runScheduleJob() throws Exception {
		Connection conn = null;
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
	     String schedularSeqId = null;

		try {
			//conn = jdbcTemplate.getDataSource().getConnection();
			
			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db,user,password);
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
			psl.setString(2, "Surveyor Purchase Order Pending for Approval Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			Email email = new Email();
				StringBuffer st = new StringBuffer();
				boolean flag = false;
				int count = 0;
				String countQuery = "  SELECT count(*) FROM (SELECT distinct PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf,bca.bc_number as bunkerNo,bca.surveyor_fee::text as surveyorFee, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, bca.type as type, (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode,pbs.purchase_inv_no as invoiceNo, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, TO_CHAR(nominated_date,'dd/mm/yyyy') AS nominationDate ,bca.surveyor_fee :: text as surveyorFee, '' :: text  as bunkerQuotId, (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=split_part(VESSEL_ID,'-',1)) AS vessel, split_part(VESSEL_ID,'-',1) as vesselId, VOYAGE_ID AS voyage,  (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, bca.remarks as remarks, VERIFY_REMARKS as verifyRemarks, VERIFY_FLAG as verifyFlag, (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, SUPPLIED_PORT AS port,'Verify'::text as verifyview,st.currency currencyCode,bunker_surveyor_code  FROM po_surveyor_supplied pbs join  surveyor bca  on pbs.PURCHASE_REF_NO=bca.po_ref_no join surveyor_tariff st on st.surveyor=bca.surveyor join surveyor_files sf on sf.surveyor_no=bca.bunker_surveyor_code where  (VERIFY_FLAG is  null and po_cancel is  null) order by PURCHASE_ORDER_NO desc,PURCHASE_REF_NO desc) po ";
				PreparedStatement pstNew = conn.prepareStatement(countQuery);

				ResultSet rsNew = pstNew.executeQuery();

				while (rsNew.next()) {
					count = rsNew.getInt("count") ;
				}
				if (count>1) {

					st.append("<html><body>");
					st.append("<div>Dear Sir,</div><br>");
					st.append(
							"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>"
									+ "The following Surveyor Purchase Order are pending for approval! </b></FONT></td></tr></TABLE><br> ");
					st.append(
							"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: green;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Surveyor</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Port</font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Bunker Confirmation No</font></td>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Type of Survey</font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Date of Survey</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice No</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Survey Fee</b></font></TD>"
									+ "</TR>");

					String finalquery = " SELECT distinct PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf,bca.bc_number as bunkerNo,bca.surveyor_fee::text as surveyorFee, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, bca.type as type, (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode,pbs.purchase_inv_no as invoiceNo, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, TO_CHAR(nominated_date,'dd/mm/yyyy') AS nominationDate ,bca.surveyor_fee :: text as surveyorFee, '' :: text  as bunkerQuotId, (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=split_part(VESSEL_ID,'-',1)) AS vessel, split_part(VESSEL_ID,'-',1) as vesselId, VOYAGE_ID AS voyage,  (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, bca.remarks as remarks, VERIFY_REMARKS as verifyRemarks, VERIFY_FLAG as verifyFlag, (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, SUPPLIED_PORT AS port,'Verify'::text as verifyview,st.currency currencyCode,bunker_surveyor_code  FROM po_surveyor_supplied pbs join  surveyor bca  on pbs.PURCHASE_REF_NO=bca.po_ref_no join surveyor_tariff st on st.surveyor=bca.surveyor join surveyor_files sf on sf.surveyor_no=bca.bunker_surveyor_code where  (VERIFY_FLAG is  null and po_cancel is  null) order by PURCHASE_ORDER_NO desc,PURCHASE_REF_NO desc ";
					PreparedStatement pst3 = conn.prepareStatement(finalquery);
					ResultSet rs3 = pst3.executeQuery();
					
					while (rs3.next()) {
						st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("vessel")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("voyage")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("supplierName")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("port")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("bunkerNo")
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("type")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("nominationDate")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("invoiceNo")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("surveyorFee")
								 + "</font></TD></TR>");
						flag = true;
						
						
					}

					st.append("</table></body></html>");
					rs3.close();
					pst3.close();
			}

				
				String from = "appsupport@marsaocean.com";
				String[] tempToEmailId = new String[] { "appsupport@marsaocean.com" }; 

				email.setSubject("Surveyor Purchase Order Pending for Approval");	
				
				email.setFromEmailAddress(from);
				email.setToEmailAddress(tempToEmailId);
				email.setBodyHtml(st.toString());
				
				 String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com" };
				 email.setBccEmailAddress(bccMail);
				 
				System.out.println("flag = "+flag);
				if (flag) {
				sendMail(email, "");
				}

			 psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "Surveyor Purchase Order Pending for Approval end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				conn.close();
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );


		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

			throw e;
		}finally{
			
			conn.close();
		}
	}

	
	
}
