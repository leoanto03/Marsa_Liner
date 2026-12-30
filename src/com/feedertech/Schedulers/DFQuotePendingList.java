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
import java.util.Date;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("DFQuotePendingList")
public class DFQuotePendingList {

	DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");

	@Autowired
	SchedularSummary schedularSummary;

	private static String scheduleId;

	@Value("${scheduler.DFQuotePendingList}")
	public void setScheduleId(String val) {
		DFQuotePendingList.scheduleId = val;
	}

	public void dfquotependinglist() throws Exception {

		Connection pgConn = null;
		PreparedStatement pgPreStatement = null;
		String schedularSeqId = null;
		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;

		try {

			System.out.println(
					"Method DFQuotePendingList Calling .................." + dateTimeFormat.format(new Date()));
//			Class.forName("org.postgresql.Driver");
//			String url = "jdbc:postgresql://80.227.247.14:5441/marsa";
//			Properties props = new Properties();
//			props.setProperty("user", "postgres");
//			props.setProperty("password", "Paragon@01");
//			pgConn = DriverManager.getConnection(url, props);
			
			pgConn = DriverManager.getConnection(db, user, password);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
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

			PreparedStatement psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "DF Quote Pending List Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			boolean flagrs1 = false;
			Email email = new Email();
			StringBuffer stb = new StringBuffer();

			stb.append("<html><body>");
			stb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "DF Quote Pending List </b></FONT></td></tr></TABLE><br> ");

			stb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: yellow;'>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage Id</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Start Port</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>MLO</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sailed Date</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Quotation No</b></font></TD>"
							+ "</TR>");

			try {

				String queries = null;
				Statement st1 = null;
				ResultSet rs1 = null;

				queries = "with a1 as (select  dfq.quotation_no, get_cust_gen_code(customer) mlo,df_voyage,df_start_pol,      nvl_tmpstmp(nvl_tmpstmp(get_sailing_date(df_voyage,split_part(df_start_pol, '-', 2),     split_part(df_start_pol, '-', 1)),    df_sailing_date),now()::timestamp without time zone)::date sailing_dt,   to_date(case when TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') ='01/01/0001'    then '' else TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') end,'dd/mm/yyyy') validFrom,      to_date(case when TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') ='01/01/0001' then ''    else TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') end,'dd/mm/yyyy') validTill,    qpp.pol,qpp.pod  from df_quotation  dfq   join df_QUOTATION_PORT_PAIR QPP on qpp.quotation_no=dfq.quotation_no         join payer_master on payer_code= df_payer_code where  is_df_draft ='N' and dfq.quotation_no not in('DF1025','DF3537','DF3549','DF3550','DF3551','DF3552','DF3553','DF3554','DF3555','DF3556','DF3557','DF3558','DF3559','DF3560','DF3561','DF3562','DF3563','DF3564','DF3565','DF3566','DF3567','DF3568','DF3569','DF3570','DF3571','DF3572','DF3573','DF3574','DF3575','DF3576','DF3577','DF3578','DF3579','DF3580','DF3581','DF3582')     "
						+ "),vp as (    "
						+ "select voyage_id,from_port_id startport,sector_id from voyage_port join voyage using(voyage_id) where  port_sequence=1   "
						+ "),loading_all as ( "
						+ "select * from loading_summary  l  where flag::int<=1 and (l.special='DF' or l.billing_terms='DF')    and l.sailing_dt::date>=('2023-01-01')::date "
						+ "),loading as (   "
						+ "select distinct l.voyage_id,(case when null_or_empty(l.subslot,'BA1000') in ('BA1000','C00982')   then l.mlo else l.subslot end) mlo,  l.subslot,l.slot_code  slot,  nvl_tmpstmp(nvl_tmpstmp((select min(lss.sailing_dt) from loading_all lss where lss.voyage_id =l.voyage_id and lss.pol =null_or_empty(dmsp.port,startport) ),get_sailing_date(l.voyage_id,null_or_empty(dmsp.port,startport),'1')),get_sailing_date_isowise(l.voyage_id,null_or_empty(dmsp.port,startport)))   as sailDate, to_char(l.approved_dt,'dd/mm/yyyy') as approveddate,null_or_empty(dmsp.port,startport)  startport ,sector_id     from  loading_all l       inner join vp on vp.voyage_id = l.voyage_id  left join df_mlo_start_port dmsp on dmsp.mlo_name=l.mlo and dmsp.sector=sector_id   where flag::int<=1 and (l.special='DF' or l.billing_terms='DF')    and l.sailing_dt::date>=('2023-01-01')::date   "
						+ ") ,a2 as (   "
						+ "select distinct l.voyage_id,  l.mlo,sector_id,    startport,sailDate, approveddate, subslot,slot,   case when null_or_empty(a1.quotation_no) then 'N/A' else a1.quotation_no end as quotation_no       from  loading l     left join a1 on a1.mlo=l.mlo and  l.voyage_id =a1.df_voyage where  ((sector_id,l.mlo) not in (select 'WIS'::text,'C00325'::text union select 'CCG SERVICE'::text,'C00039'::text )) and  a1.quotation_no is null    and ((l.voyage_id, startport, l.mlo) not in(select df_voyage,df_port,df_mlo from exclusion_df_bl where df_voyage is not null and df_port is not null and df_mlo is not null    union select ed.voyage_id,ed.startport,get_company_code(ed.mlo ) from exclusion_df ed where ed.voyage_id is not null and ed.sector_id is not null and ed.startport is not null   )) order by sailDate desc        "
						+ ") select a2.voyage_id,sector_id,startport,simcompanyname(mlo) mlo,simcompanyname(slot) slot,simcompanyname(subslot) subslot,to_char(min(saildate),'dd/mm/yyyy')  saildate,quotation_no from a2 left join voyage_port vp on a2.voyage_id=vp.voyage_id  and get_port_iso(a2.startport)=get_port_iso(vp.from_port_id)  where a2.voyage_id not in('MAHI-0048','PRIME-0058','JUNO-0033','VRDA-0059','PRIME-0061','SPTG-0049') and null_or_empty(vp.from_port_id)=false and saildate::date >= ('2024-01-01') group by a2.voyage_id,sector_id,startport,mlo,slot,subslot,quotation_no  order by sector_id,saildate ";

				st1 = pgConn.createStatement();
				rs1 = st1.executeQuery(queries);
//				String tempstring = "";

				while (rs1.next()) {
//					tempstring = rs1.getString(1);
					stb.append("<TR>" + "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(1) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(2) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(3) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(4) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(5) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(6) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(7) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(8) + "</font></td>" + "</TR>");
					flagrs1 = true;
				}
				if (!flagrs1) {
					stb.append(
							"<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
				}
				stb.append("</table>\n\n\n\n\n\n\n\n");
				st1.close();

			} catch (Exception e) {
				e.printStackTrace();
				psl = pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				String msg = "Error_" + e.toString();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
			}
			stb.append("</TABLE>");
			stb.append("<style>td {border: 1px solid black;} .aBn{border:0px !important;}</style>"
					+ "<br><br>Best Regards,<br>MARSALINER Support.");
			stb.append("</body></html>");
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			String[] to = { "appsupport@marsaocean.com" };
			String[] cc = { "support@paragondynamics.in" };
 			email.setToEmailAddress(to);
			email.setCcEmailAddress(cc);
			email.setSubject("DF Quote Pending List @" + " " + dateTimeFormat.format(new Date()));
			email.setBodyHtml(stb.toString());
			MailUtility.sendMail(email, "");

			psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "DF Quote Pending List end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);

		} catch (Exception e) {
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
				PreparedStatement psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
				psl = pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				String msg = "Error_" + e.toString();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
			}

		}

	}

}
