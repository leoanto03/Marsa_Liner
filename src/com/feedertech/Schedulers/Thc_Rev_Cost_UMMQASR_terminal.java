package com.feedertech.Schedulers;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportDAO;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportQueryUtil;

@Component("Thc_Rev_Cost_UMMQASR_terminal")
public class Thc_Rev_Cost_UMMQASR_terminal extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	TransRevenueReportDAO resn;

	private static String scheduleId;
	@Value("${scheduler.Thc_Rev_Cost_UMMQASR_terminal}")
	public void setScheduleId(String val) {
		Thc_Rev_Cost_UMMQASR_terminal.scheduleId = val;
	}
	
	public void runScheduleJob() throws Exception {
		Connection conn = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		
		try {
			System.out.println("Thc_Rev_Cost_UMMQASR_terminal  ####START####");
			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db,user,password);
			//conn = DriverManager.getConnection("jdbc:postgresql://80.227.247.14:5441/marsa","postgres","Paragon@01");
			ResultSet rs = null;
			PreparedStatement pst = null;
			Statement stq = null;
			Statement stq1 = null;
			

			String query1 = "set datestyle to DMY";
			stq1 = conn.createStatement();
			stq1.executeUpdate(query1);
			stq1.close();
			
			String piaquery = "with t as (select sh.invoice_dt,loading_no,si.invoice_no,quotation_no, bl.voyage voyage_id,ic.pol,ic.pod,sum(amount_bc) as rev,simcompanyname(bl.mlo) customer,to_char(sh.created_dt,'Mon') as month,to_char(sh.invoice_dt,'YYYY') as year from invoice_con_dtl ic ,singleinvoice_hdr sh, singleinvoice_bl_dtl si , bill_of_lading_hdr bl where si.invoice_no = ic.invoice_no and sh.invoice_no = ic.invoice_no and bl.bl_no = si.bl_no and sur_id in ('SC0014','SC0031') group by sh.invoice_dt,loading_no,si.invoice_no,quotation_no, bl.voyage,ic.pol,ic.pod,simcompanyname(bl.mlo),to_char(sh.created_dt,'Mon'),to_char(sh.invoice_dt,'YYYY'))" + 
					"					 ,a as(select distinct t.*,vp.port_sequence port_seq from t join loading_summary lo on t.loading_no = lo.loading_id and t.pol = lo.pol left join voyage_port vp on vp.voyage_id = t.voyage_id and from_port_id = lo.pol where t.pol in('BMT','ICT','IQBGT','IQSJ','IQSS','UQR') and to_char(invoice_dt,'YYYY')='2021'  and invoice_dt::date = (now()-interval '1 day')::date " + 
					"					 union " + 
					"					 select distinct t.*,vp.port_sequence from t join loading_summary lo on t.loading_no = lo.loading_id and t.pod = lo.pod left join voyage_port vp on vp.voyage_id = t.voyage_id and from_port_id = lo.pod where t.pod in('BMT','ICT','IQBGT','IQSJ','IQSS','UQR') and to_char(invoice_dt,'YYYY')='2021' and invoice_dt::date = (now()-interval '1 day')::date order by invoice_dt, invoice_no " + 
					"					 ) " + 
					"					 select *,case when  pol in('BMT','ICT','IQBGT','IQSJ','IQSS','UQR') then pol when pod in('BMT','ICT','IQBGT','IQSJ','IQSS','UQR') then pod end as port from a ";
			
			pst = conn.prepareStatement(piaquery);
			List<CommonUtilityBean> pialist = new ArrayList<>();
			rs = pst.executeQuery();
			while (rs.next()) {
				 String port_seq = rs.getString("port_seq");
                 String port = rs.getString("port");
                 String loading = rs.getString("loading_no");
                 String voyage = rs.getString("voyage_id");
                 String pol = rs.getString("pol");
                 String pod = rs.getString("pod");
                 /*String fpod = rs.getString("fpod");*/
                 Double rev = Double.parseDouble(rs.getString("rev"));
                 String invoice = rs.getString("invoice_no");
                 String customer = rs.getString("customer");
                 String quotation = rs.getString("quotation_no");
                 String month = rs.getString("month");
                 String year = rs.getString("year");
                 
				Double cost1 = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_REV_COST_UMMQASR_TERMINAL_WISE, new Object[] { voyage,port,port_seq,loading }, Double.class);
				
				Double diff= 	 (double) (Math.round(rev) - Math.round(cost1));
					
					 CommonUtilityBean pia = new  CommonUtilityBean();
								 pia.setPort(port);
								 pia.setLoading(loading);
								 pia.setPol(pol);
								 pia.setPod(pod);
								/* pia.setFpod(fpod);*/
								 pia.setRev(rev);
								 pia.setVoyage(voyage);
								 pia.setPort_seq(port_seq);
								 pia.setCost1(cost1);
								 pia.setInvoice(invoice);
								 pia.setCustomer(customer);
								 pia.setQuotation(quotation);
								 pia.setMonth(month);
								 pia.setYear(year);
								 pia.setDiff(diff);
								 
								 pialist.add(pia);
								 
				}
								 
						Email email = new Email();
						boolean flag=false;
							StringBuffer st = new StringBuffer();
							st.append("<html><body>");
							st.append(
									"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
											+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
											+ "THC REV AND COST FOR UMMQASR TERMINAL WISE </b></FONT></td></tr></TABLE><br> ");

							st.append(
									"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
											+ "<TR style='background-color: black;'>"
											+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Voyage</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Pol</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Pod</b></font></TD>"
											/*+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Fpod</b></font></TD>"*/
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>THC AT UQR Rev</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>THC AT UQR Cost</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Diff</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Invoice</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Quotation</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Customer</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Month</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Year</b></font></TD>"
											+ "</TR>");
				 
							//while (rs.next()) { 
							
							
							for(CommonUtilityBean  listbean:pialist) {
								if(listbean.getDiff() > 0 && !"".equals(listbean.getCost1()) && listbean.getCost1() > 0 ) {
								st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + listbean.getVoyage() + "</font></TD>"
										+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + listbean.getPol() + "</font></TD>"
										+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + listbean.getPod() + "</font></TD> "
										/*+ " <TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2> " + listbean.getFpod() +  "</font></TD> "*/
										+ "<TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>" + listbean.getRev() +"</font></TD> "
										+ "<TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>" + listbean.getCost1() + "</font></TD> "
										+ "<TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>" + listbean.getDiff() + "</font></TD>"
										+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + listbean.getInvoice() + "</font></TD>"
										+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + listbean.getQuotation() + "</font></TD>"
										+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2> " + listbean.getCustomer() + "</font></TD> "
										+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" +  listbean.getMonth() + "</font></TD> "
										+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + listbean.getYear() + "</font></TD></tr>");

								/*}
							}		
									                 
							st.append("</TABLE></body></html>");*/
							
							flag=true;
							}
						}
						if(!flag){
							st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2 color='red'><b> No records found! </b></FONT></td></tr>");	
						}
						st.append("</table>\n\n\n\n\n\n\n\n");
							String from = "appsupport@marsaocean.com";
							String[] to = { "support@paragondynamics.in"};	 


								email.setFromEmailAddress(from);
								email.setToEmailAddress(to);
								email.setSubject("THC_Rev_Cost_UMMQASR _Terminal_wise");
								email.setBodyHtml(st.toString());
				                System.out.println(st.toString());
				                System.out.println("TO ADDRESS RECEIPT:" +to);
								sendMail(email, "");
								conn.close();
								pst.close();
						rs.close();
			System.out.println("Thc_Rev_Cost_UMMQASR_terminal####COMPLETED####");
		} catch (Exception e) {
			System.out.println("Thc_Rev_Cost_UMMQASR_terminal ####ERROR####");
			e.printStackTrace();
			throw e;
		}finally{
			conn.close();
		}
	}


}