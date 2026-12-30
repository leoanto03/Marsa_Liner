package com.feedertech.finance.invoice.rfooginvoice;

public class RfoogInvoiceQueryUtil {

	public static final String GET_PENDING_OOG_RF_INVOICE = "select * from vw_get_rf_oog_pending_invoice_list(?, ? ,? ,?)";
	public static final String GET_CONTAINER_DETAILS = "select * from vw_get_rf_oog_pending_invoice_cntr_list(?, ?)";
	public static final String GET_INVOICE_LIST = "select * from vw_get_rf_oog_invoice_list()";

	public static String generateInvoice(String rotno, String customer, String payer, String chargeType, String userId) {
		if(rotno == null){
			rotno = "";
		}
		if(customer == null){
			customer = "";
		}
		if(payer == null){
			payer = "";
		}
		if(chargeType == null){
			chargeType = "";
		}
		if(userId == null){
			userId = "";
		}
		String query = "select * from sp_invoice_generate_rfoog('" + rotno + "','" + customer + "', '" + payer + "','" + chargeType + "', '" + userId + "')";
		return query;
	}

	public static final String SELECT_RFOOG_INVOICE_PRINT_HDR = "select * from vw_get_rf_oog_invoice_hdr(?)";
	public static final String SELECT_RFOOG_INVOICE_CHARGE_DTL = "select * from vw_get_rf_oog_invoice_charge_dtl(?)";
	public static final String SELECT_RFOOG_INVOICE_CONTAINER_DTL = "select * from vw_get_rf_oog_invoice_con_dtl(?)";
	
	public final static String  GETPAYE_COUNTRY = "select  pm.payment_center_country paymentCenter "
            +  "  from  rf_oog_invoice_hdr  r "
           +  "   left join payer_master  pm  "
           +  "   on pm.acct_head_code = r.customer where r.rog_invoice_no = ?";
}
