package com.feedertech.Schedulers;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

@Component("DFBookingWithoutDFQuote")
public class DFBookingWithoutDFQuote {

	DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");

	public void dfbookingwithoutdfquote() throws Exception {

		Connection pgConn = null;
		PreparedStatement pgPreStatement = null;
		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;

		try {

			System.out.println("Method DFBooking Calling .................."+ dateTimeFormat.format(new Date()));
			pgConn = DriverManager.getConnection(db, user, password);

			boolean flagrs1 = false;
			Email email = new Email();
			StringBuffer stb = new StringBuffer();

			stb.append("<html><body>");
			stb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "DF booking created without DF Quote </b></FONT></td></tr></TABLE><br> ");

			stb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage NO</b></font></TD>"
					+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Start Port</b></font></TD>"
					+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</b></font></TD>"
					+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</b></font></TD>"
					+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</b></font></TD>"
					+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Mlo</b></font></TD>"
					+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sailed Date</b></font></TD>"
					+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Created Date</b></font></TD>" + "</TR>");

			try {

				String queries = null;
				Statement st1 = null;
				ResultSet rs1 = null;

				queries = "with a1 as (select  dfq.quotation_no, get_cust_gen_code(customer) mlo,df_voyage,df_start_pol,    nvl_tmpstmp(nvl_tmpstmp(get_sailing_date(df_voyage,split_part(df_start_pol, '-', 2),    split_part(df_start_pol, '-', 1)),df_sailing_date),now()::timestamp without time zone)::date sailing_dt,    to_date(case when TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') end,'dd/mm/yyyy') validFrom,    to_date(case when TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') end,'dd/mm/yyyy') validTill,    qpp.pol,qpp.pod  from df_quotation  dfq  join df_QUOTATION_PORT_PAIR QPP on qpp.quotation_no=dfq.quotation_no    join payer_master on payer_code= df_payer_code where dfq.quotation_no not in(select inv_quotation from generalinvoice_hdr where null_or_empty(inv_quotation)=false ) and is_df_draft ='N' and dfq.quotation_no not in('DF1025') " + 
						"),booking as ( " + 
						"select distinct   bh.voyage_no,bd.pol,bd.pod,bd.fpod ,(case when null_or_empty(bd.subslot,'BA1000') !='BA1000' then bd.subslot else bd.mlo end) mlo,    to_char(get_sailing_date(bh.voyage_no,bd.pol,bd.polseq::text)::date,'dd/mm/yyyy') as sailDate,    to_char(bd.created_date,'dd/mm/yyyy') as created_date from booking_request_detail bd    join booking_request_header bh on bh.book_req_id = bd.book_req_id  where flag::int<=1 and (bd.special='DF' or bd.billing_terms='DF') and bd.created_date::date>=(now()- interval '1 day')::date " + 
						"),a2 as (  " + 
						"select distinct   bd.voyage_no,bd.pol,bd.pod,bd.fpod ,simcompanyname(bd.mlo) mlo,  sailDate,    created_date,to_date(sailDate,'dd/mm/yyyy') sa,null_or_empty(dmsp.port,'') as startPort  from booking bd    left join a1 on a1.mlo=bd.mlo and bd.voyage_no=a1.df_voyage left join df_mlo_start_port dmsp on dmsp.sector=get_sector(bd.voyage_no) and dmsp.mlo_name=bd.mlo  where  a1.quotation_no is null order by sailDate  " + 
						")    select distinct   voyage_no,startPort,pol,pod,fpod ,  mlo, sailDate,   created_date,sa from  a2   order by voyage_no, sa";

				st1 = pgConn.createStatement();
				rs1 = st1.executeQuery(queries);

				while (rs1.next()) {
					stb.append("<TR>" + "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(1) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(2) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(3) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(4) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(5) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(6) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(7) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(8) + "</font></td>"
							+ "</TR>");
					flagrs1 = true;
				}
				if (!flagrs1) {
					stb.append("<tr><td align='left' height='22' colspan = '8'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
				}
				stb.append("</table>\n\n\n\n\n\n\n\n");
				st1.close();

			} catch (Exception e) {
				e.printStackTrace();
			}
			stb.append("</TABLE>");
			stb.append("<style>td {border: 1px solid black;} .aBn{border:0px !important;}</style>" + "<br><br>Best Regards,<br>MARSALINER Support.");
			stb.append("</body></html>");
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			String[] to = { "appsupport@marsaocean.com" };
			 String[] cc = { "support@paragondynamics.in"};
 			email.setToEmailAddress(to);
			email.setCcEmailAddress(cc);
			email.setSubject("DF booking created without DF Quote @" + " " + dateTimeFormat.format(new Date()));
			email.setBodyHtml(stb.toString());
			MailUtility.sendMail(email, "");

		} catch (Exception e) {
			e.printStackTrace();
		}finally {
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
