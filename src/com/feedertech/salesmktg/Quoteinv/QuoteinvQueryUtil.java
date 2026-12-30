package com.feedertech.salesmktg.Quoteinv;

public class QuoteinvQueryUtil {
	
	
	public static String getQuotation="select quotation_no as id,quotation_no as text from df_quotation order by quotation_no desc";
	
	public static String getGeneralInv="select invoice_no as id,invoice_no as text from generalinvoice_hdr where created_dt >  CURRENT_DATE - INTERVAL '3 months' order by invoice_no desc";
	
	public static String insertQuoteandinv="insert into quoteandinv(quote_no,gen_inv_no,created_by,created_date)values(?,?,?,now())";
	
	public static String gernerainvoicecount=" select count(*) from quoteandinv where gen_inv_no=?";
	
	public static String Quote_Invoice="select quote_no as quoteno,gen_inv_no as invoiceno from quoteandinv order by quote_no desc";


}
