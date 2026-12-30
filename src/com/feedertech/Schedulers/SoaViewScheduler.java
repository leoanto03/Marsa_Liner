package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("Soaschedular")
public class SoaViewScheduler {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.Soa.View}")
	public void setScheduleId(String val) {
		SoaViewScheduler.scheduleId = val;
	}


	public void SoaView() throws Exception {
		Connection conn = null;
		
		 String db = ConfigurationProps.DBConnection;
		 String user = ConfigurationProps.DBuserName;
		 String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			conn = DriverManager.getConnection(db, user, password);
			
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

			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "SoaView scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			ResultSet rs = null;
			PreparedStatement pst = null;
			Statement stq = null;

			String sToDate = "";
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			sToDate = sdf.format(new Date());

			pst = conn.prepareStatement("select * from vw_soa('COMPANYWISE',null, null, null, null, '" + sToDate + "') where null_or_empty(voyage)=false");

			rs = pst.executeQuery();
			PreparedStatement j = conn.prepareStatement("Delete from soa_base_fdr");
			j.execute();
//			if (j != 0) {
//				System.out.println("deleted");
//			}

			while (rs.next()) {
				
				String test =rs.getString("customername");
				String test1 =rs.getString("payername");
				if(test!=null) {
					if(test.contains("'")) {
						test= test.replace("'", " ");
					}
				}
				
				if(test1!=null) {
					if(test1.contains("'")) {
						test1= test1.replace("'", " ");
					}
				}
			/*	 System.out.println( rs.getString("customercode")+"-"+test+"-"+ rs.getString("transactionno")+"-"+rs.getString("transactiondate")+ "-"+
							rs.getDouble("transactionamount")+"-"+rs.getDouble("receivedamount")+"-"+rs.getDouble("balanceamount")+"-"+rs.getInt("ageindays")
							+"-"+rs.getString("vessel")+"-"+rs.getString("voyage").replace("'", "")+"-"+rs.getString("pol")+"-"+rs.getString("pod")+"-"+rs.getString("payercode")
							+"-"+ test1	+"-"+rs.getString("payertype")+"-"+	rs.getString("companytype")	+"-"+rs.getString("paymentcentername")+"-"+
							rs.getString("company")	+"-"+rs.getString("paymentcentercountry")+"-"+rs.getString("location")
							+"-"+ rs.getString("sailingdate") +"-"+ rs.getString("service") +"-"+ rs.getDouble("tcamount") );
*/
				PreparedStatement i = conn.prepareStatement("Insert into soa_base_fdr(customercode,customername," + "transactionno,transactiondate,transactionamount,receivedamount,balanceamount,"
						+ "ageindays,vessel,voyage,pol,pod,payercode,payername,payertype,companytype"
						+ ",paymentcentername,company_code,pc_country_code,location,sailingdate,service,tcamount,referenceno)" + "Values('"
						+ rs.getString("customercode")
						+ "','"
						+ test
						+ "','"
						+ rs.getString("transactionno")
						+ "','"
						+ rs.getString("transactiondate")
						+ "',"
						+ rs.getDouble("transactionamount")
						+ ","
						+ rs.getDouble("receivedamount")
						+ ","
						+ rs.getDouble("balanceamount")
						+ ","
						+ rs.getInt("ageindays")
						+ ",'"
						+ rs.getString("vessel")
						+ "','"
						+ rs.getString("voyage").replace("'", "")
						+ "','"
						+ rs.getString("pol")
						+ "','"
						+ rs.getString("pod")
						+ "','"
						+ rs.getString("payercode")
						+ "','"
						+ test1
						+ "','"
						+ rs.getString("payertype")
						+ "','"
						+ rs.getString("companytype")
						+ "','"
						+ rs.getString("paymentcentername")
						+ "','"
						+ rs.getString("company")
						+ "','"
						+ rs.getString("paymentcentercountry")
						+ "','"
						+ rs.getString("location")
						+ "','" + rs.getString("sailingdate") + "','" + rs.getString("service") + "'," + rs.getDouble("tcamount") + ""
								+ ",'" + rs.getString("referenceno") + "')");
				i.execute();
//				if (i == 1) {
//					// System.out.println("inserted");
//				}
				// pstinsert1.executeUpdate();

			}
			pst.close();
			rs.close();

			// stq = conn.createStatement();
			// stq.executeUpdate(query);
			// stq.close();

			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "SoaView scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;
		} finally {
			conn.close();
		}
	}

}
