package com.feedertech.edi.ediTemplate;

public class EdiQueryUtil {

	public static String GET_INVOICE_HDR = "select  Invoice_no,to_char(Invoice_dt,'YYYYMMDD') InvoiceDate,m.mlo_short_name customerName,a.mlo_short_name payerName,currency,Exchange_rate, " + " Total,AmtTotal from SINGLEINVOICE_HDR h," + " mlo_master m,mlo_master a where h.customer=m.mlo_code and h.agent=a.mlo_code and  Invoice_no=?";

	public static String GET_SURCHARGES_DTL = /*
											 * "select Sur_name,Sur_desc,qty,rate from (select sum(D20+M20+OOG20+R20+RI20)+2*sum(D40+D45+M40+M45+OOG40+R40+RI40) qty,sur_id,rate from( "
											 * +
											 * " select CASE WHEN Container_id=11  then qty ELSE  0 End D20, "
											 * +
											 * " CASE WHEN Container_id=14  then qty ELSE  0 End D40,"
											 * +
											 * "  CASE WHEN Container_id=20  then qty ELSE  0 End D45,"
											 * +
											 * " CASE WHEN Container_id=1  then qty ELSE  0 End M20,"
											 * +
											 * "   CASE WHEN Container_id=2  then qty ELSE  0 End M40,"
											 * +
											 * "    CASE WHEN Container_id=3  then qty ELSE  0 End M45,"
											 * +
											 * "    CASE WHEN Container_id=43  then qty ELSE  0 End OOG20,"
											 * +
											 * "    CASE WHEN Container_id=52  then qty ELSE  0 End OOG40,"
											 * +
											 * " CASE WHEN Container_id=24  then qty ELSE  0 End R20,"
											 * +
											 * "   CASE WHEN Container_id=26  then qty ELSE  0 End R40,"
											 * +
											 * "     CASE WHEN Container_id=53  then qty ELSE  0 End RI20,"
											 * +
											 * "     CASE WHEN Container_id=54  then qty ELSE  0 End RI40,sur_id,rate from INVOICE_CON_DTL"
											 * +
											 * "       where Invoice_no=? ) group by sur_id) Invoice,SURCHARGE_MASTER"
											 * +
											 * "     where SURCHARGE_MASTER.Sur_code=Invoice.sur_id"
											 * ;
											 */
	"select sur_name,Sur_desc,qty,qty*Rate Rate from INVOICE_CON_DTL ,SURCHARGE_MASTER where  SURCHARGE_MASTER.Sur_code=INVOICE_CON_DTL.sur_id and  Invoice_no=? order by  Sur_code";

	public static String GET_EDI_TEMPLATE = "select  distinct description description,sourcedata,database_fields," + "function_name,static_content,edi_template_name from edi_template_section_details,edi_template where" + " input_value=1 and edi_template.id=edi_template_section_details.edi_template_id and edi_template_id=?";

	public static String GET_EDITEMPLATE = "select * from edi_template order by id";
	public static String GET_COLUMNS = " select sh.status status, SH.INVOICE_NO invoiceNO," + " TO_CHAR(invoice_dt,'DD-MM-YYYY') InvoiceDt, " + " company_name companyname, ADDRESS1 || ADDRESS2 Address,  FAX_NO,SH.CURRENCY  " + " OFFICE_TELEPHONE, sh.CURRENCY, " + " sh.EXCHANGE_RATE, TOTAL TotalUSD , AMTTOTAL TotalLocal, " + " agent,customer,subtitle subtitle, " + " substr(sur_desc,4,length(sur_desc)-7)  AccountHeadname , " + " local localAmount , usd  AmountUSD,  POL, POD  from vbusiness_associate,SINGLEINVOICE_HDR SH,invoice_qty_description SA "
			+ " where agent = company_code  and SA.INVOICE_NO=SH.INVOICE_NO" + " and  rownum=1 ";
	public static String GET_TEMPLATE_ID = "select nvl(max(id),0)+1 template_id from edi_template";
	public static String INSERT_TEMPLATE = "INSERT INTO edi_template(id,edi_template_name) VALUES(?,?)";

	public static String GET_SECTION_ID = "select nvl(max(id),0)+1 section_id from edi_template_section";
	public static String INSERT_SECTION = "INSERT INTO edi_template_section(id,edi_template_id, section_name) VALUES (?,?, ?)";

	public static String GET_SECTION_DETAILS_ID = "select nvl(max(id),0)+1 section_details_id from edi_template_section_details";

	public static String INSERT_DETAILS = "INSERT INTO edi_template_section_details(" + " id,edi_template_id, section_id, section_name, description, sourcedata, " + " database_fields, static_content, function_name, mandatory, input_value, " + " alignment_left, data_length, prefix, suffix, padding_space, delimiter, " + " end_delimiter,is_date,date_format)" + " VALUES (?,?, ?, ?, ?, ?, " + "         ?, ?, ?, ?, ?, " + "         ?, ?, ?, ?, ?, ?, " + "         ?,?,?)";
	public static String GET__CUSTOMER_ID = "select nvl(max(id),0)+1  customer_id from edi_template_customer";
	public static String INSERT_CUSTOMER_DATA = "INSERT INTO edi_template_customer(customer_id, customer_name, template_id)  VALUES (GET_COMPANY_CODE(?), ?, ?)";

	public static String DELETE_EDITEMPLATE = "delete from edi_template where id=? ";
	public static String DELETE_SECTION = "delete from edi_template_section where edi_template_id=? ";
	public static String DELETE_DETAILS = "delete from edi_template_section_details where edi_template_id=? ";
	public static String DELETE_CUSTOMER_DATA = "delete from edi_template_customer where template_id=? ";

	public static String EDIT_EDITEMPLATE = "select * from edi_template where id=? order by id";
	public static String EDIT_SECTION = "select * from edi_template_section where edi_template_id=? order by id";

	public static String EDIT_DETAILS = "select * from edi_template_section_details where edi_template_id=? and section_id=? and section_name=? order by id";
	public static String EDIT_CUSTOMER_DATA = "select * from edi_template_customer where  template_id=?";

	public static String EDIT_SECTION1 = "select * from edi_template_section where edi_template_id=(select edi_template.id from edi_template_customer,edi_template where edi_template_customer.template_id=edi_template.id and edi_template_name=?" + " and edi_template_customer.customer_name=?) order by id";

	public static String EDIT_DETAILS1 = "select * from edi_template_section_details where edi_template_id=(select edi_template.id from edi_template_customer,edi_template where edi_template_customer.template_id=edi_template.id and edi_template_name=?" + " and edi_template_customer.customer_name=?) and section_id=? and section_name=? order by id";

	public static String INSERT_BAPLIE_HDR = "INSERT INTO baplie_data(vessel_code, voyage_id, pol, created_by, created_dt, file_name) VALUES (?, ?, ?, ?, now(), ?) returning baplie_id ";
	
	public static String INSERT_BAPLIE_DTL = "INSERT INTO baplie_data_dtl (baplie_id, slot, container_no, container_type, size, pol, pod, port, weight, created_dt) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, now()) ";

}
