package com.feedertech.finance.invoice.phcinvoice;

public class PHCInvoiceQueryUtil {

	public static final String getPHCList = "select a.invoice_no as invoice, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as invoiceDt, c.vessel_name as vessel ,m.mlo_name as mlo ,p.mlo_name as customer,b.voyage as voyage,a.phc_company_code as company from phc_invoice_hdr a, phc_invoice_bl_dtl b, vessel_master c ,mlo_master m,mlo_master p where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no and customer=m.mlo_code and payer=p.mlo_code order by a.created_dt desc";
	public static final String getCompanyList = "select COMPANY_CODE as id ,LOCATION as text from company_master";
	public static final String getVesselList = "select VESSEL_CODE as id ,VESSEL_NAME as text from vessel_master";

	public static final String getVoyageList = "select VESSEL_ID as id , VOYAGE_ID as text from voyage";
	public static final String getPolList = "select distinct from_port_id as id ,from_port_id as text  from voyage_port where voyage_id=?  union SELECT DISTINCT FPOD as id ,FPOD as text FROM BILL_OF_LADING_HDR WHERE VOYAGE=?  AND FPOD IS NOT NULL";

	public static final String getCustomer = "select payer_id as id ,payer as text from quotation_mlo_search where mlo_code= ?";
}
