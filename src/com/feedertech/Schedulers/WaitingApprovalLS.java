package com.feedertech.Schedulers;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;

//Loadings are waiting for Approval

@Component("WaitingApprovalLS")
public class WaitingApprovalLS extends MailUtility {

	@Autowired
	SchedularSummary schedularSummary;
	
	public static final String DEFAULT_ENCODING = "UTF-8";
	static BASE64Encoder enc = new BASE64Encoder();
	static BASE64Decoder dec = new BASE64Decoder();

	public static String scheduleId;

	@Value("${scheduler.WaitingApprovalLS}")
	public void setScheduleId(String val) {
		WaitingApprovalLS.scheduleId = val;
	}

	public  void runScheduleJob() throws Exception {

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		Connection conn = null;
		String schedularSeqId = null;

		try {

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			ResultSet rsSeqmanual = null;

			PreparedStatement pslSeqmanual = conn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			pslSeqmanual.setString(1, scheduleId);
			rsSeqmanual = pslSeqmanual.executeQuery();
			while (rsSeqmanual.next()) {
				schedularSeqId = rsSeqmanual.getString("scheduler_id");
				if (CommonUtil.returnEmptyForNull(schedularSeqId).contains("SC")) {
					schedularSeqId = null;
				}
			}

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rsSeq = null;
			if (schedularSeqId == null) {

				PreparedStatement pslSeq = conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			// ResultSet rs=null;
			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Pending Approval LS scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			ResultSet rs = null;

			PreparedStatement pst = null;

			Statement stq = null;

			String query = "delete from TEMP_WAITING_LS";

			String loadedfls = "SELECT v.vessel_name,D.VOYAGE_ID,D.POL,D.POD,sm.SECTOR_CODE,e.emp_name,TO_CHAR(D.CREATED_DT,'DD/MM/YYYY') as LOADED_DT, "
					+ " TO_CHAR(D.sailing_dt,'DD/MM/YYYY') AS SAILING_DT, " + " TO_CHAR(VP.ETD,'DD/MM/YYYY') AS ETD, m.mlo_short_name,m1.mlo_short_name as SLOT, e.EMAIL_ID "
					+ " FROM LOADING_summary D "
					+ " join voyage vo on  d.VOYAGE_ID=vo.VOYAGE_ID  " + 
					" join vessel_master v on vo.vessel_id=v.VESSEL_CODE " + 
					" join voyage_port vp on vp.voyage_id = vo.voyage_id and vp.PORT_SEQUENCE:: numeric  = D.PORT_SEQUENCE:: numeric  and vp.FROM_PORT_ID = D.POL" + 
					" join mlo_master m on m.mlo_code=d.mlo " + 
					" join mlo_master m1 on  m1.mlo_code = d.slot_code " + 
					" join sector_master sm on vo.sector_id=sm.SECTOR_CODE" + 
					" join employee_master e  on e.emp_id=D.CREATED_BY  "
					+ " WHERE   d.APPROVED_DT is null  and d.UNLOCK_DT is null  and vo.vessel_id != 'TEST'  "
					+ " and D.CREATED_DT ::date >= (now()-interval'2 year')::date   ";

			String unlockedfls = "SELECT v.vessel_name,D.VOYAGE_ID,D.POL,D.POD,sm.SECTOR_CODE,e.emp_name,TO_CHAR(D.UNLOCK_DT,'DD/MM/YYYY') as UNLOCK_DT, "
					+ " TO_CHAR(D.sailing_dt,'DD/MM/YYYY') AS SAILING_DT, " + " TO_CHAR(VP.ETD,'DD/MM/YYYY') AS ETD, m.mlo_short_name,m1.mlo_short_name as SLOT, e.EMAIL_ID "
					+ " FROM LOADING_summary D "
					+ " join voyage vo on d.VOYAGE_ID=vo.VOYAGE_ID "
					+ " join vessel_master v on vo.vessel_id=v.VESSEL_CODE "
					+ " join voyage_port vp on vp.voyage_id = vo.voyage_id and vp.PORT_SEQUENCE:: numeric  = D.PORT_SEQUENCE :: numeric and vp.FROM_PORT_ID = D.POL "
					+ " join mlo_master m on m.mlo_code=d.mlo "
					+ " join mlo_master m1 on m1.mlo_code = d.slot_code "
					+ " join sector_master sm on vo.sector_id=sm.SECTOR_CODE "
					+ " join employee_master e on e.emp_id=D.UNLOCK_BY "
					+ " WHERE d.UNLOCK_BY is not null and d.UNLOCK_DT is not null and vo.vessel_id != 'TEST' and D.UNLOCK_DT ::date >= (now()-interval'2 year')::date ";

			String insertquery = "insert into TEMP_WAITING_LS (VESSEL,VOYAGE,POL,POD,SERVICE,OPERATION_BY,OPERATION_DT,SAILING_DT,ETD,MLO,SLOT,EMAIL_ID) "
					+ " VALUES(?,?,?,?,?,?,TO_DATE(?,'DD/MM/YYYY'),TO_DATE(?,'DD/MM/YYYY'),TO_DATE(?,'DD/MM/YYYY'),?,?,?)";

			stq = conn.createStatement();
			stq.executeUpdate(query);
			stq.close();

			Email email = new Email();

			pst = conn.prepareStatement(unlockedfls);
			rs = pst.executeQuery();

			while (rs.next()) {

				PreparedStatement pstinsert = conn.prepareStatement(insertquery);

				pstinsert.setString(1, rs.getString(1));
				pstinsert.setString(2, rs.getString(2));
				pstinsert.setString(3, rs.getString(3));
				pstinsert.setString(4, rs.getString(4));

				pstinsert.setString(5, rs.getString(5));
				pstinsert.setString(6, rs.getString(6));
				pstinsert.setString(7, rs.getString(7));
				pstinsert.setString(8, rs.getString(8));

				pstinsert.setString(9, rs.getString(9));
				pstinsert.setString(10, rs.getString(10));

				pstinsert.setString(11, rs.getString(11));
				pstinsert.setString(12, rs.getString(12));

				pstinsert.execute();
				pstinsert.close();

			}

			pst.close();
			rs.close();

			// new
			PreparedStatement psEmail = null;
			ResultSet rsEmail = null;

			psEmail = conn.prepareStatement("select distinct OPERATION_BY,EMAIL_ID from TEMP_WAITING_LS");
			rsEmail = psEmail.executeQuery();

			while (rsEmail.next()) {
				StringBuffer st = new StringBuffer();
				st.append("<html><body>");
				st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td><FONT face=Verdana size=2 >"
						+ "Dear "
						+ rsEmail.getString(1)
						+ ",<br><br> The following loadings are unlocked by you but still waiting for approval. So please approve or delete these loadings in the system to avoid this mail in future.</FONT></td></tr></TABLE><br> ");

				st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: cyan;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>UNLOCKED BY</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>UNLOCKED DT</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SAILING DT</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETD</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SLOT</b></font></TD>" + "</TR>");

				// end

				String finalquery = "SELECT distinct vessel,voyage,pol,pod,service,OPERATION_BY,TO_CHAR(OPERATION_DT,'DD/MM/YYYY'),TO_CHAR(SAILING_DT,'DD/MM/YYYY'),TO_CHAR(ETD,'DD/MM/YYYY'),MLO,SLOT FROM TEMP_WAITING_LS where OPERATION_BY = ? order by TO_CHAR(OPERATION_DT,'DD/MM/YYYY'),vessel,voyage,pol,pod,SLOT,MLO";
				PreparedStatement pst3 = conn.prepareStatement(finalquery);
				pst3.setString(1, rsEmail.getString(1));
				ResultSet rs3 = pst3.executeQuery();

				boolean flag = false;
				while (rs3.next()) {
					st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(1)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(2)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(3)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(4)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(5)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(6)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(7)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(8)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(9)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(10)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(11) + "</font></TD></TR>");
					flag = true;
				}
				if (!flag) {
					st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
				}
				st.append("</table></body></html>");
				rs3.close();
				pst3.close();

				String from = "appsupport@marsaocean.com";

 				String toIds = "Kausalya@marsagrp.com";
				if (rsEmail.getString(2) != null) {
					if (!rsEmail.getString(2).equals(""))
							toIds = toIds + "," + rsEmail.getString(2);
				}

				String[] to = separtormailIds(toIds);

				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setBodyHtml(st.toString());
				email.setSubject("UNLOCKED LOADINGS ARE WAITING FOR APPROVAL (MARSALINER)");
				if (flag) {
					sendMail(email, "");
				}

				String finalstring = "";
				for (int i = 0; i < to.length; i++) {
					finalstring += to[i] + ",";
				}
				finalstring = finalstring.substring(0, finalstring.length() - 1);
				System.out.println("subject = " + email.getSubject() + " from id= " + from + " to id =" + finalstring);

				String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) " + " values (?,?,?,?,now()) ";

				PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
				pstInsert.setString(1, email.getSubject());
				pstInsert.setString(2, email.getFromEmailAddress());
				pstInsert.setString(3, finalstring);
				pstInsert.setString(4, "N");
				int affectedRows = pstInsert.executeUpdate();
				System.out.println(affectedRows + " row(s) affected !!");
				pstInsert.close();

			}

			rsEmail.close();
			psEmail.close();

			stq = conn.createStatement();
			stq.executeUpdate(query);
			stq.close();

			// Waiting Approval after loaded.

			pst = conn.prepareStatement(loadedfls);
			rs = pst.executeQuery();

			while (rs.next()) {

				PreparedStatement pstinsert = conn.prepareStatement(insertquery);

				pstinsert.setString(1, rs.getString(1));
				pstinsert.setString(2, rs.getString(2));
				pstinsert.setString(3, rs.getString(3));
				pstinsert.setString(4, rs.getString(4));

				pstinsert.setString(5, rs.getString(5));
				pstinsert.setString(6, rs.getString(6));
				pstinsert.setString(7, rs.getString(7));
				pstinsert.setString(8, rs.getString(8));

				pstinsert.setString(9, rs.getString(9));
				pstinsert.setString(10, rs.getString(10));

				pstinsert.setString(11, rs.getString(11));
				pstinsert.setString(12, rs.getString(12));

				pstinsert.execute();
				pstinsert.close();

			}

			pst.close();
			rs.close();

			// new
			psEmail = conn.prepareStatement("select distinct OPERATION_BY,EMAIL_ID from TEMP_WAITING_LS");
			rsEmail = psEmail.executeQuery();

			while (rsEmail.next()) {
				StringBuffer st = new StringBuffer();
				st.append("<html><body>");

				st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td><FONT face=Verdana size=2 >"
						+ "Dear "
						+ rsEmail.getString(1)
						+ ",<br><br> The following loadings are added by you but still waiting for approval. So please approve or delete these loadings in the system to avoid this mail in future.</FONT></td></tr></TABLE><br> ");

				st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: #ff9900;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>LOADED BY</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>LOADED DT</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SAILING DT</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETD</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SLOT</b></font></TD>" + "</TR>");

				String finalquery = "SELECT distinct vessel,voyage,pol,pod,service,OPERATION_BY,TO_CHAR(OPERATION_DT,'DD/MM/YYYY'),TO_CHAR(SAILING_DT,'DD/MM/YYYY'),TO_CHAR(ETD,'DD/MM/YYYY'),MLO,SLOT FROM TEMP_WAITING_LS where OPERATION_BY = ?   and ((vessel,voyage,pol,pod,TO_CHAR(OPERATION_DT,'DD/MM/YYYY'),TO_CHAR(SAILING_DT,'DD/MM/YYYY'),MLO,SLOT) not in (select vessel,voyage_no,pol,pod,TO_CHAR(loading_dt,'DD/MM/YYYY'),TO_CHAR(SAILING_DT,'DD/MM/YYYY'),MLO_name,sub_SLOT_name from temp_loading_not_approved ))  order by TO_CHAR(OPERATION_DT,'DD/MM/YYYY'),vessel,voyage,pol,pod,SLOT,MLO";

				PreparedStatement pst3 = conn.prepareStatement(finalquery);
				pst3.setString(1, rsEmail.getString(1));
				ResultSet rs3 = pst3.executeQuery();

				boolean flag = false;
				while (rs3.next()) {

					st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(1)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(2)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(3)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(4)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(5)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(6)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(7)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(8)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(9)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(10)
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(11) + "</font></TD></TR>");
					flag = true;
				}
				if (!flag) {
					st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
				}

				st.append("</table></body></html>");

				rs3.close();
				pst3.close();

				String from = "appsupport@marsaocean.com";

 				String toIds = "Kausalya@marsagrp.com";

				if (rsEmail.getString(2) != null) {
					if (!rsEmail.getString(2).equals(""))
						toIds = toIds + "," + rsEmail.getString(2);
				}

				String[] to = separtormailIds(toIds);
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setBodyHtml(st.toString());
				email.setSubject("LOADINGS ARE WAITING FOR APPROVAL (MARSALINER)");
				if (flag) {
					sendMail(email, "");
				}

			}

			rsEmail.close();
			psEmail.close();

			stq = conn.createStatement();
			stq.executeUpdate(query);
			stq.close();

			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Waiting Approval LS scheduler end");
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
		}finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
	}

	public static String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}

	public static String base64encode(String text) {
		try {
			return enc.encode(text.getBytes(DEFAULT_ENCODING));
		} catch (UnsupportedEncodingException e) {
			return null;
		}
	}// base64encode

	public static String base64decode(String text) {
		try {
			return new String(dec.decodeBuffer(text), DEFAULT_ENCODING);
		} catch (IOException e) {
			return null;
		}
	}// base64decode

}
