package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDTOBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;

@Component("LoadingsApprovedWithoutPurchaseQuote")
public class LoadingsApprovedWithoutPurchaseQuote {
	
	
	DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
	
	@Autowired
	SchedularSummary schedularSummary;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	private static String scheduleId;
	@Value("${scheduler.LoadingsApprovedWithoutPurchaseQuote}")
	public void setScheduleId(String val) {
		LoadingsApprovedWithoutPurchaseQuote.scheduleId = val;
	}
	
	
	public void runSchedule() throws Exception {
		
		Connection pgConn = null;
		PreparedStatement pgPreStatement = null;
		 String schedularSeqId = null;
		 String quoteQuery = "";
		 List<LoadingSummaryDTOBean> lList = new ArrayList<>();
		 List<String> tempList = new ArrayList<>();
		
		try {
			System.out.println("Loadings Approved W/o PQ ####SCHEDULER START####"+ dateTimeFormat.format(new Date()));
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://80.227.247.14:5441/marsa";
			Properties props = new Properties();
			props.setProperty("user", "postgres");
			props.setProperty("password", "Paragon@01");
			pgConn = DriverManager.getConnection(url, props);
			
			String ip ;
			 try(final DatagramSocket socket = new DatagramSocket()){
				  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				  ip = socket.getLocalAddress().getHostAddress();
				}
			 
            ResultSet rsSeqmanual = null;
			
			PreparedStatement pslSeqmanual = pgConn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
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

				PreparedStatement pslSeq = pgConn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			PreparedStatement psl=pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Loadings Approved W/o PQ Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			System.out.println("Loadings Approved W/o PQ ####SCHEDULER Update START ####"+ dateTimeFormat.format(new Date()));
			
			quoteQuery = "select distinct ls.voyage_id voyage,port_sequence||'-'||pol pol,pod_seq||'-'||pod pod "
					+ " from loading_summary ls "
					+ " join voyage v on v.voyage_id = ls.voyage_id "
					+ " join mlo_master mm on ls.mlo = mm.mlo_code "
					+ " join vendor_master vm  on v.vessel_optr = vm.vendor_short_name "
					+ " join sector_master sm on sm.sector_code = v.sector_id "
					+ " where null_or_empty(ls.approved_by) = false and v.third_party = 'T' AND sm.sec_CompaNy_Code IN ('C0001','C0003','C0028','C0029') "
					+ " AND v.activity_Code = 'A0003' and null_or_empty(ls.billing_terms,'') not in ('Not to be Invoiced') and null_or_empty(ls.special,'') not in ('Not to be Invoiced') and ls.no_of_teus > 0 "
					+ " AND UPPER(TRIM(v.vessel_optr)) NOT IN ('IWS') AND v.sector_id NOT IN ('CCG SERVICE') and ls.sailing_dt::date > current_date - interval '4 months' and null_or_empty(ldpqno) = true order by ls.voyage_id asc";
			
			lList = jdbcTemplate.query(quoteQuery,new BeanPropertyRowMapper<>(LoadingSummaryDTOBean.class));
			
			String deleteQuery = "TRUNCATE table loading_appr_wo_pq_temp";
			jdbcTemplate.update(deleteQuery);
			System.out.println("Loadings Approved W/o PQ ####Temp insert START ####"+ dateTimeFormat.format(new Date()));
			for(int i=0;i<lList.size();i++){
				
						String updateQuery = "insert into loading_appr_wo_pq_temp (loadingid,voyage,pol,pod,pol_seq,pod_seq,pquot_no) select pqloadingid,voyage_id,pol,pod,port_sequence,pod_seq,coalesce(quotation_no,'') quotation_no from vw_pq_report_load_appr_PQ('"+lList.get(i).getVoyage()+"') where trim(PORT_SEQUENCE) ||'-'||pol IN ('" + lList.get(i).getPol() + "') and trim(POD_SEQ) ||'-'||POD IN ('" + lList.get(i).getPod() + "') ";
						jdbcTemplate.update(updateQuery);
				
			}
			System.out.println("Loadings Approved W/o PQ ####Temp insert END ####"+ dateTimeFormat.format(new Date()));
			System.out.println("Loadings Approved W/o PQ ####Quot Update START ####"+ dateTimeFormat.format(new Date()));
			String listQ = "select loadingid,voyage,pol,pod,pol_seq,pod_seq,coalesce(pquot_no,'') pquot_no from loading_appr_wo_pq_temp";
			
			List<Map<String,Object>> rowss = jdbcTemplate.queryForList(listQ);
			String ltemp = "";
			for (Map row : rowss) {
				int count = 0;
				String blgenerateFlag = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.blCheckQuery, new Object[] { row.get("loadingid").toString() }, String.class);
				
				if(row.get("pquot_no").toString() != null && !row.get("pquot_no").toString().isEmpty()) {
					
				if (!(blgenerateFlag).equals("C")) {

					String upquery = "UPDATE Bill_of_lading_hdr set bl_pqno = '" + row.get("pquot_no").toString() + "' WHERE loading_no= '" + row.get("loadingid").toString()
							+ "' and null_or_empty(bl_pqno) = true ";
					jdbcTemplate.update(upquery);

					String updateQuery = "UPDATE loading_summary SET ldpqno='" + row.get("pquot_no").toString() + "' WHERE loading_id= '" + row.get("loadingid").toString()
							+ "' and null_or_empty(ldpqno) = true";
					count = jdbcTemplate.update(updateQuery);
				} else {

					String updateQuery = "UPDATE loading_summary SET ldpqno='" + row.get("pquot_no").toString() + "' WHERE loading_id= '" + row.get("loadingid").toString()
							+ "' and null_or_empty(ldpqno) = true";
					count = jdbcTemplate.update(updateQuery);

				}
				
				}

				System.out.println("Loadings Approved W/o PQ ####Quot Update END ####"+ dateTimeFormat.format(new Date()));
				
				if (count > 0) {
					if (ltemp.equals("")) {
						ltemp = "'" + row.get("loadingid").toString() + "'";
					} else {
						ltemp = ltemp + ",'" + row.get("loadingid").toString() + "'";
					}
				}
			}
			
			
			System.out.println("Loadings Approved W/o PQ ####SCHEDULER Update End####"+ dateTimeFormat.format(new Date()));
			
			boolean flagrs1=false;
			Email email = new Email();
			StringBuffer stb = new StringBuffer();
			
			stb.append("<html><body>");
			stb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "Loadings Approved Without Purchase Quote @"+dateTimeFormat.format(new Date())+"</b></FONT></td></tr></TABLE><br> ");
			
			stb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: yellow;'>"	
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>LOADING ID</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SECTOR</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>MLO</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VESSEL OPERATOR</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SAILING DATE</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Created By</b></font></TD>"
						+ "</TR>");
			
			try {
				
				String queries = null;
				Statement st1 = null;
				ResultSet rs1 = null;
				
				queries = "select loading_id,ls.voyage_id,v.sector_id,port_sequence||'-'||pol pol,pod_seq||'-'||pod pod,fpod,mm.mlo_short_name,vm.vendor_short_name,to_char(ls.sailing_dt,'dd/mm/yyyy hh24:mi:ss') sailDt,lower(em.email_id) mailId ,em.emp_id||'-'||em.emp_name createdBy "
						+ " from loading_summary ls "
						+ " join voyage v on v.voyage_id = ls.voyage_id "
						+ " join mlo_master mm on ls.mlo = mm.mlo_code "
						+ " join vendor_master vm  on v.vessel_optr = vm.vendor_short_name "
						+ " join sector_master sm on sm.sector_code = v.sector_id "
						+ " join employee_master em on em.emp_id = ls.created_by  "
						+ " where null_or_empty(ls.approved_by) = false and v.third_party = 'T' AND sm.sec_CompaNy_Code IN ('C0001','C0003','C0028','C0029') "
						+ " AND v.activity_Code = 'A0003' and null_or_empty(ls.billing_terms,'') not in ('Not to be Invoiced') and null_or_empty(ls.special,'') not in ('Not to be Invoiced') and ls.no_of_teus > 0 "
						+ " AND UPPER(TRIM(v.vessel_optr)) NOT IN ('IWS') AND v.sector_id NOT IN ('CCG SERVICE') and ls.sailing_dt::date > current_date - interval '4 months' and null_or_empty(ldpqno) = true order by ls.voyage_id asc";
				
				st1 = pgConn.createStatement();
				rs1=st1.executeQuery(queries);
				String tempstring="";
				
				
				while (rs1.next()) {
										
					tempstring=rs1.getString(1);
						stb.append(
							"<TR>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(1)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(2)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(3)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(4)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(5)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(6)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(7)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(8)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(9)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(11)
								+ "</font></td>"
								+ "</TR>");
						flagrs1=true;
					
						// To add mail ids of user created these loadings
						if (!tempList.contains(rs1.getString(10))) {
							tempList.add(rs1.getString(10));
						}
	                }
				if(!flagrs1){
					stb.append("<tr><td align='left' height='22' colspan = '7'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
				}
				stb.append("</table>\n\n\n\n\n\n\n\n");
				st1.close();
				
			}catch(Exception e) {
				e.printStackTrace();
			}
					
			stb.append("</TABLE>");
			stb.append("<style>td {border: 1px solid black;} .aBn{border:0px !important;}</style>"
		            +"<br><br>Best Regards,<br>MARSALINER Support.");
            stb.append("</body></html>");
            
            String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
						
			tempList.add("appsupport@marsaocean.com");
			tempList.add("appsupport@marsaocean.com");
			tempList.add("appsupport@marsaocean.com");
			
			String[] tempArray = tempList.toArray(new String[0]);
			email.setToEmailAddress(tempArray);

			String[] bcc = {"support@paragondynamics.in"};
			email.setBccEmailAddress(bcc);
			
			email.setSubject("Loadings Approved Without Purchase Quote@"+dateTimeFormat.format(new Date()));
			email.setBodyHtml(stb.toString());
			MailUtility.sendMail(email, "");
			
			System.out.println("Loadings Approved W/o PQ ####End####"+ dateTimeFormat.format(new Date()));
			
			System.out.println("Updated Loadings With PQ ####Start####"+ dateTimeFormat.format(new Date()));
			
			//Update List with Purchase Quote for our reference only.
			
			if(ltemp != "") {
			
            stb = new StringBuffer();
			
			stb.append("<html><body>");
			stb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "Loadings Updated With Purchase Quote After Approval</b></FONT></td></tr></TABLE><br> ");
			
			stb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: orange;'>"	
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>LOADING ID</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Purchase Quote</b></font></TD>"
						+ "</TR>");
			
			try {
				
				String queries = null;
				Statement st1 = null;
				ResultSet rs1 = null;
				
				System.out.print(ltemp);
				
				queries = "select loadingid,voyage,pol_seq||'-'||pol,pod_seq||'-'||pod,pquot_no from loading_appr_wo_pq_temp where loadingid in ("+ltemp+")";
				
				st1 = pgConn.createStatement();
				rs1=st1.executeQuery(queries);
				String tempstring="";
				
				while (rs1.next()) {
					tempstring=rs1.getString(1);
						stb.append(
							"<TR>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(1)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(2)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(3)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(4)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(5)
								+ "</font></td>"
								+ "</TR>");
						flagrs1=true;
	                }
				if(!flagrs1){
					stb.append("<tr><td align='left' height='22' colspan = '7'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
				}
				stb.append("</table>\n\n\n\n\n\n\n\n");
				st1.close();
				
			}catch(Exception e) {
				e.printStackTrace();
			}
			stb.append("</TABLE>");
			stb.append("<style>td {border: 1px solid black;} .aBn{border:0px !important;}</style>"
		            +"<br><br>Best Regards,<br>MARSALINER Support.");
            stb.append("</body></html>");
            String from1 = "support@paragondynamics.in";
			email.setFromEmailAddress(from1);
 			String[] to1 = { "support@paragondynamics.in"};
			email.setToEmailAddress(to1);
			email.setSubject("Loadings Updated With Purchase Quote After Approval@"+dateTimeFormat.format(new Date()));
			email.setBodyHtml(stb.toString());
			MailUtility.sendMail(email, "");
			
			}
			
			System.out.println("Updated Loadings With PQ ####END####"+ dateTimeFormat.format(new Date()));
			
			psl=pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Loadings Approved W/o PQ end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
			System.out.println("Loadings Approved W/o PQ ####SCHEDULER END####"+ dateTimeFormat.format(new Date()));
			
		}catch(Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
	} finally {
		try {
			if (pgConn != null && !pgConn.isClosed()) {
				if (pgPreStatement != null) {
					pgPreStatement.close();
				}
				pgConn.close();
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
		
		
	}

}
