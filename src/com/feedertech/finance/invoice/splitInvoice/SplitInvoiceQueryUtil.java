package com.feedertech.finance.invoice.splitInvoice;

public class SplitInvoiceQueryUtil {
	
	public static final String GET_CUSTOMER_LST ="select "
			+ "MLO_CODE as id,"
			+ "MLO_NAME as text "
			+ "from "
			+ "mlo_master "
			+ "where "
			+ "mlo_code is not null and "
			+ "mlo_name is not null "
			+ "order by MLO_NAME";
	
	public static final String GET_PORT_LIST ="select "
			+ "port_code as id,"
			+ "port_code as text "
			+ "from "
			+ "port_master";
	
	public static final String GET_SURCHARGE_LIST="select "
			+ "DISTINCT SUR_CODE as id,"
			+ "SUR_DESC as text "
			+ "from  "
			+ "singleinvoice_dtl si,surcharge_master,SINGLEINVOICE_BL_DTL sb, bill_of_lading_hdr bl "
			+ "where "
			+ "PARTICULARS = SUR_NO  and "
			+ "si.INVOICE_NO = sb.INVOICE_NO and "
			+ "sb.BL_NO = bl.BL_NO and "
			+ "MLO = ? "
			+ "order by SUR_CODE";
	
	public static final String GET_VOYAGE_LIST="   select "
			+ "distinct voyage as id,"
			+ "voyage as text "
			+ "from "
			+ "bill_of_lading_hdr "
			+ "where "
			+ "mlo = ?  "
			+ "order by voyage";
	
	public static final String GET_CONTAINER_LIST="  select "
			+ "CONTAINER_TYPE_ID as id,"
			+ "CONTAINER_TYPE as text "
			+ "from  "
			+ "CONTAINER_TYPE";
	
	public static final String GET_INVOICE_LIST="select "
			+ "distinct sih.INVOICE_NO as id, "
			+ "sih.INVOICE_NO as text,"
			+ "sur_code as surcharge,"
			+ "TO_CHAR(sih.Invoice_dt,'DD-MM-YYYY') as invoiceDate,"
			+ "MLO_NAME as companyName "
			+ "from  "
			+ "singleinvoice_dtl si, surcharge_master, SINGLEINVOICE_BL_DTL sb, "
			+ " bill_of_lading_hdr bl, singleinvoice_hdr sih,INVOICE_CON_DTL i, MLO_MASTER "
			+ "where "
			+ "PARTICULARS = SUR_NO and  "
			+ "si.INVOICE_NO = sb.INVOICE_NO and "
			+ "si.INVOICE_NO = sih.INVOICE_NO  and "
			+ "sb.BL_NO = bl.BL_NO and i.SUR_ID = sur_code and  "
			+ "CUSTOMER = MLO_CODE and "
			+ "MLO_CODE = ? and "
			+ "sur_code= ? and "
			+ "bl.voyage = ? "
			+ "order by mlo_name";

}
