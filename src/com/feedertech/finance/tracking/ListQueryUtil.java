package com.feedertech.finance.tracking;


public class ListQueryUtil {
	
	
	
  public static final String Bank_Payment="select * from vw_allocated_payment_list(?)";
 
  
  public static final String Bank_Receipt="select * from vw_allocated_receipt_list(?)";
  
  
  //public static final String Tds="SELECT voucher_no  as voucherNo, paid_to as partyName,voucher_no_new as invoiceNo,  tc_amount as usdAmount , bc_amount as localAmount,crt_on as allotedDate, crt_by as allotedBy FROM cb_payment_tds_dtl where voucher_no=? ";


public static final String GL_LIST = "select * from vw_gl_list(?)";

public static final String GL_LIST_ALL_COLUMN = "select * from gl_table_search_column(?,?,?)";
    
  
  
}

