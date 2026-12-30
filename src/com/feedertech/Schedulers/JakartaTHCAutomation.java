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
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.jakarataTHC.JakarataTHCBean;
import com.feedertech.finance.invoice.jakarataTHC.JakarataTHCDAO;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewResultBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewService;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("JakartaTHCAutomation")
public class JakartaTHCAutomation {

	DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
	DateFormat dateTimeFormat1 = new SimpleDateFormat("dd/MM/yyyy");

	@Autowired
	SchedularSummary schedularSummary;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	JakarataTHCDAO jakTHCDao;
	
	@Autowired
	private PHCInvoiceNewService objPHCInvoiceService;

	private static String scheduleId;

	@Value("${scheduler.JakartaTHCAutomation}")
	public void setScheduleId(String val) {
		JakartaTHCAutomation.scheduleId = val;
	}

	@SuppressWarnings({ "deprecation", "unchecked", "rawtypes" })
	public void runSchedule() throws Exception {

		Connection pgConn = null;
		PreparedStatement pgPreStatement = null;
		String schedularSeqId = null;
		List<JakarataTHCBean> beanList = new ArrayList<>();
		List<PHCInvoiceNewBean> tmpList = new ArrayList<>();
		PHCInvoiceNewResultBean rBean = new PHCInvoiceNewResultBean();

		try {
			System.out.println("Jakarta THC Automation ####SCHEDULER START####" + dateTimeFormat.format(new Date()));
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://80.227.247.14:5441/marsa";
			Properties props = new Properties();
			props.setProperty("user", "postgres");
			props.setProperty("password", "Paragon@01");
			pgConn = DriverManager.getConnection(url, props);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			
			  ResultSet rsSeqmanual = null;
			  
			  PreparedStatement pslSeqmanual =
			  pgConn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			  pslSeqmanual.setString(1, scheduleId); rsSeqmanual =
			  pslSeqmanual.executeQuery(); while (rsSeqmanual.next()) { schedularSeqId =
			  rsSeqmanual.getString("scheduler_id"); if (schedularSeqId.contains("SC")) {
			  schedularSeqId = null; } }
			 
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
			psl.setString(2, "Jakarta THC Automation");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			
			Integer automationOnOff = jdbcTemplate.queryForObject(	"select count(*) from jak_thc_inv_automation where automation_on_off =true",new Object[] { }, Integer.class);
			Integer automationCount = jdbcTemplate.queryForObject(	"select distinct inv_count from jak_thc_inv_automation where automation_on_off =true",new Object[] { }, Integer.class);
			
			int slno = jdbcTemplate.queryForObject("select max(sl_id) from thc_inv_auto",new Object[] {},Integer.class);
			slno = slno + 1;
			
			if(automationOnOff!=null && automationOnOff>0){
				
			String listQ = "select ls.voyage_id as voyage,mm.mlo_code as customer,mm.mlo_short_name||'-'||mm.mlo_name as customerName,pm.payer_code as payer,"
					+ " pm.payer_short_name||'-'||pm.payer_name as payerName,ls.pol,ls.pod,ls.fpod,bolh.bl_no as blno,tjk.cost_id as jakId,to_char(ls.sailing_dt,'dd/mm/yyyy') sailingDt,"
					+ " ls.remarks,(COALESCE(ls.M20, 0) + COALESCE(ls.D20, 0) + COALESCE(ls.R20, 0) + COALESCE(ls.OOG20, 0) + COALESCE(ls.RI20, 0) + COALESCE(ls.FLEXI_20, 0) + COALESCE(ls.IMCO_20, 0)) AS total20,"
					+ " (COALESCE(ls.M40, 0) + COALESCE(ls.M45, 0) + COALESCE(ls.D40, 0) + COALESCE(ls.D45, 0) + COALESCE(ls.R40, 0) + COALESCE(ls.OOG40, 0) + COALESCE(ls.RI40, 0) + COALESCE(ls.FLEXI_40, 0) + COALESCE(ls.IMCO_40, 0)) AS TOTAL40 "
					+ " , case when null_or_empty(tjk.cost_id) then 'No Quotation (or) Sailing date is not between from and to date..!' else '' end as reason "
					+ " from loading_summary ls "
					+ " join ts_port_cost_idjkt tjk on tjk.cust_code = ls.mlo and ((tjk.pol = ls.pol) or (tjk.pol = ls.pod))  "
					+ " left join bill_of_lading_hdr bolh on bolh.loading_no = ls.loading_id "
					+ " left join mlo_master mm on mm.mlo_code = ls.mlo "
					+ " left join payer_master pm on pm.payer_code = tjk.payer_id  "
					+ " where ( ls.billing_terms in ('DF','D/F') or ls.special in ('DF','D/F') ) and case when ls.pol = 'IDJKT' then tjk.rate_type = 'Load' else tjk.rate_type = 'Discharge' end "
					+ " and bolh.bl_no not in (select distinct bl_no from phc_invoice_bl_dtl) and ls.sailing_dt between from_dt and to_dt "
					+ " limit " + automationCount;
			
			
			beanList = jdbcTemplate.query(listQ, new BeanPropertyRowMapper(JakarataTHCBean.class));
			
			
			
			for(int i=0; i < beanList.size(); i++) {
				
				double tcamt = 0;
				double bcamt = 0;
				
				rBean = jakTHCDao.viewPhcDetail(beanList.get(i));
				
				rBean.getPhcInvoice().setInvoiceDate(dateTimeFormat1.format(new Date()));
				rBean.getPhcInvoice().setCustomerCode(rBean.getPhcInvoice().getMlo());
				rBean.getPhcInvoice().setAccountName(beanList.get(i).getPayer());
				rBean.getPhcInvoice().setCurrencyCode("SGD");
				rBean.getPhcInvoice().setQuotationNo(beanList.get(i).getJakId());
				
				for(int x=0; x < rBean.getPhcInvoice().getCredittables().size(); x++) {
					
					bcamt += rBean.getPhcInvoice().getCredittables().get(x).getBcamount();
					tcamt += rBean.getPhcInvoice().getCredittables().get(x).getTcamount();
					
				}
				
				rBean.getPhcInvoice().setTotalBCAmount(bcamt);
				rBean.getPhcInvoice().setTotalTCAmount(tcamt);
				
				
				tmpList = jakTHCDao.saveTempData(rBean.getPhcInvoice(), "M001" , "A");

				for(PHCInvoiceNewBean firstrow:tmpList) {
					
					String insertQuery = "Insert into thc_inv_auto (sl_id,thc_no,thc_dt,voy_no,cust,payer,thc_bl,thc_amt) "
							+ " values("+slno+",'"+firstrow.getInvoiceNo()+"','"+firstrow.getInvoiceDate()+"','"+firstrow.getVoyage()+"','"+firstrow.getCustomerCode()+"','"+firstrow.getAccountName()+"','"+firstrow.getBlNo()+"',"+firstrow.getTotalBCAmount()+")";
					jdbcTemplate.execute(insertQuery);
					

					try {
						objPHCInvoiceService.sendMailForPHCInvoice(firstrow.getInvoiceNo(), "C0001","support@paragondynamics.in","M001", "both" );
					}catch (Exception e) {
						e.printStackTrace();
					}
				
				}
				
			}
			
			StringBuffer stb = new StringBuffer();
			
			Statement st1 = null;
			ResultSet rs1 = null;

			stb.append("<html><body>");

			stb.append(
					"<h1><FONT face=Verdana color='BLACK'> Auto Generated THC Jakrata Invoices @"+ dateTimeFormat1.format(new Date()) +"</FONT></h1> <br> ");
			
			stb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: BLACK;'>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice No</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice Date</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BL NO</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Payer</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice Amount</b></font></TD>"
							+ "</TR>");
			
			String invoicelist = "select thc_no,thc_dt,voy_no,cust,payer,thc_bl,thc_amt from thc_inv_auto where sl_id = "+ slno;
			st1 = pgConn.createStatement();
			rs1 = st1.executeQuery(invoicelist);

			while (rs1.next()) {
				stb.append("<TR>" + "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(1) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(2) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(3) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(6) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(4) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(5) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(7) + "</font></td>"
						+ "</TR>");
			}

			stb.append("</table>\n\n\n\n\n\n\n\n");

			stb.append("<style>td {border: 1px solid black;} .aBn{border:0px !important;}</style>"
					+ "<br><br>Best Regards,<br>MARSALINER Support.");
			stb.append("</body></html>");

			Email email = new Email();
			
			String from = "appsupport@marsaocean.com";
			email.setFromEmailAddress(from);

			String[] tempArray = getMailIdSeparate(
					"appsupport@marsaocean.com,support@paragondynamics.in");
			email.setToEmailAddress(tempArray);
			


			email.setSubject("Jakarta THC Auto generated Invoices @" + dateTimeFormat1.format(new Date()));
			email.setBodyHtml(stb.toString());

			MailUtility.sendMail(email, "");

			psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Jakarta THC Automation");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
			
			}
			
			System.out.println("Jakarta THC Automation ####SCHEDULER END####" + dateTimeFormat.format(new Date()));
			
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
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			}

		}
	}

	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

}
