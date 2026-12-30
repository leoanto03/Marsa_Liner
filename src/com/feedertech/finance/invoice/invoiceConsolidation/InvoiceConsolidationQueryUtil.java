package com.feedertech.finance.invoice.invoiceConsolidation;

public class InvoiceConsolidationQueryUtil {
	
	public static final String GET_INVOICE_DTL_LIST="SELECT "
			+ "DISTINCT GRP_INVOICE_NO as invoiceNo,"
			+ "VOYAGE as voyageId,"
			+ "VESSEL_NAME as vesselName,"
			+ "MLO_NAME as customerName,"
			+ "GRP_INVOICE_DT groupInvoiceDate "
			+ "FROM "
			+ "VIEW_GROUP_INVOICES "
			+ "ORDER BY GRP_INVOICE_DT DESC";
	
	public static final String GET_VOYAGE_LIST="select "
			+ "voyage as id,"
			+ "voyage as text "
			+ "from "
			+ "(select distinct voyage "
			+ "from "
			+ "SINGLEINVOICE_BL_DTL,voyage  "
			+ "where "
			+ "invoice_no not in(select SINGLE_INVOICE_NO from group_invoice_hdr) and "
			+ "voyage_id = voyage) ";
	
	public static final String GET_COMPANY_LIST="select "
			+ "distinct Agent as id,"
			+ "company_name as text "
			+ "from "
			+ "SINGLEINVOICE_HDR,vbusiness_associate "
			+ "where "
			+ "Agent = company_code and "
			+ "invoice_no in(select INVOICE_NO  from singleinvoice_bl_dtl where voyage =?)";
	
	public static final String GET_INVOICE_NUMBERS="select "
			+ "distinct  Grp_Invoice_No as id,"
			+ "Grp_Invoice_No as text, "
			+ "company_name customerName "
			+ "from "
			+ "SINGLEINVOICE_HDR SH,  GROUP_INVOICE_HDR,vbusiness_associate "
			+ "where "
			+ "INVOICE_NO = SINGLE_INVOICE_NO and agent=vbusiness_associate.company_code";
	
	public static final String GET_PORT_LIST ="select distinct "
			+ "FROM_PORT_ID as id,"
			+ "FROM_PORT_ID as text "
			+ "from "
			+ "voyage_port where voyage_id = ?";
	
	public static final String GET_INVOICE_CONS_LIST="SELECT "
			+ "BA.company_NAME as customerName,"
			+ "VP.INVOICE_NO as invoiceNo," 
			+ "TO_CHAR(BLDTL.INVOICE_DT, 'DD/MM/YYYY') as invoiceDate, "
			+ "VP.CURR as currency, "
			+ "VP.RATE as rate, "
			+ "VP.AMTTOTAL as amountAED, "
			+ "VP.TOTAL as amountUSD, "
			+ "BLDTL.VOYAGE as voyageId,"
			+ " VP.MLO as customerCode, "
			+ "BLDTL.BL_NO billNo, "
			+ "HDR.POL as pol, "
			+ "HDR.POD as pod "
			+ "FROM "
			+ "VPENDING_INVOICES VP, vbusiness_associate BA, SINGLEINVOICE_BL_DTL BLDTL, BILL_OF_LADING_HDR HDR "
			+ "WHERE "
			+ "BLDTL.BL_NO = HDR.BL_NO AND VP.INVOICE_NO = BLDTL.INVOICE_NO AND "
			+ "VP.MLO = BA.company_CODE AND VP.INVOICE_NO LIKE 'S%' AND "
			+ "BLDTL.VOYAGE =? ";
			

}
