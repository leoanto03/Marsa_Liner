package com.feedertech.Schedulers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

@Component("QuotationTendorExpiry")
public class QuotationTendorExpiry extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		
		try {
			
			conn = jdbcTemplate.getDataSource().getConnection();

			StringBuffer st = new StringBuffer();

			Email email = new Email();
		 
			st = new StringBuffer();

				  email = new Email();
							st.append("<html><body>");
							st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
									+ "</b></FONT></td></tr></TABLE><br> ");
			 			st.append(
											"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
												+ "<TR style='background-color: yellow;'>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Quotation_No</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Quotation_TYPE</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font></TD>"
													+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Payer</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></td>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SECTOR</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TERMS_OF_SHIPMENT</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VALID_FROM</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VALID_TILL</b></font></TD>"
									+ "</TR>");



			 				//}
						String  finalquery="  SELECT q.QUOTATION_NO,q.QUOTATION_TYPE  "+
			"    ,mlo_short_name   "+
			"    ,payer_short_name   "+
			"    ,POL   "+
			"    ,POD ,  "+
			"    COALESCE(SECTOR, '-') SECTOR   "+
			"  ,qpp.TERMS_OF_SHIPMENT    "+
			"    , to_char(VALID_FROM,'dd/mm/yyyy')   VALID_FROM "+
			"   , to_char(VALID_TILL,'dd/mm/yyyy')   VALID_TILL "+
			"    ,current_date+ 7 sysdate   "+
			"  FROM quotation q   "+
			"  INNER JOIN quotation_port_pair qpp ON q.QUOTATION_NO = qpp.QUOTATION_NO   "+
			"  INNER JOIN mlo_master ON mlo_code = mlo_id  "+
			"  INNER JOIN payer_master ON qpp.SHIPPER_ID = payer_code   "+
			"  where q.active='Y' and qpp.active='Y' and     q.quotation_type in ('TENDER','CONTRACT')  "+
			"    AND VALID_TILL <=current_date+ 30 AND   "+
			"   VALID_TILL >= current_date and ((sector is not null and sector <>'' and  q.quotation_no like '%QO%' and sector in (select sector from sector_master  where sec_company_code  <> 'C0001')) or ( q.quotation_no like 'QT%' and  pol  in (select regexp_split_to_table(port,E',')  from employee_master  where company_code <> 'C0001' and login_flag='A') )) "+
			"  ORDER BY q.QUOTATION_NO ASC ";

						System.out.println(finalquery);
 

					PreparedStatement	  pst3 = conn.prepareStatement(finalquery);
						ResultSet  rs3 = pst3.executeQuery();
						//int rowCount = rs3.getRow();

						 boolean  flag=false;
						while (rs3.next()) {
						st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("QUOTATION_NO")+
								"<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("QUOTATION_TYPE")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("mlo_short_name")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("payer_short_name")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("POL")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("POD")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("SECTOR")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("TERMS_OF_SHIPMENT")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("VALID_FROM")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("VALID_TILL")+
									"</font></TD></TR>");
									flag=true;
						}
						st.append("</table></body></html>");
						System.out.println("Row count is flag:"+flag);


			 			rs3.close();
			 			pst3.close();
			 			
						String  from ="feedsoft@feedertech.sg";
						String[] to = {"appsupport@marsaocean.com"};
						//String[] to = {"md.abbasworld@gmail.com", "ilsmuthu@gmail.com","support@feedertech.sg"};

						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
						email.setBodyHtml(st.toString());
						String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
						email.setBccEmailAddress(bccMail);
						email.setSubject("TENDER and CONTRACT Quotations expiring in 30 days  -SIN ");

			           sendMail(email, "");



			} catch (Exception e) {
				e.printStackTrace();
				throw e;
			}finally {
				if (conn!= null)
					try {
						conn.close();
					} catch (SQLException e) {
						e.printStackTrace();
					}
			}
}






}