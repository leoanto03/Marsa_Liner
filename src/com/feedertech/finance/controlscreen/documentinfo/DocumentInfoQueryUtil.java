package com.feedertech.finance.controlscreen.documentinfo;

public class DocumentInfoQueryUtil {

	public static String GetCompanyName = "select company_code as id, location as text from company_master";

	public static String getCompanyName1 = "select LOCATION from company_master where company_code=? ";

	public static String generateInvoiceNo = " || nvl(lpad(to_char(max(to_number(substr(" + "invoice_no,5)))), decode(length(to_char(max(to_number(" + "substr(invoice_no,5))))),1,4,2,4,3,4,4,4, length(to_char" + "(max(to_number(substr(invoice_no,5)))))),'0'),'0001') " + "from singleinvoice_hdr	where invoice_no like ";

	public static String generateInvoiceNo09 = " || nvl(lpad(to_char(max(to_number(substr(" + "invoice_no,4)))), decode(length(to_char(max(to_number(" + "substr(invoice_no,4))))),1,4,2,4,3,4,4,4, length(to_char" + "(max(to_number(substr(invoice_no,4)))))),'0'),'0001') " + "from singleinvoice_hdr	where invoice_no like ";

	// Query to generate invoice no
	
    public static String generateInvoiceNoExceptDubai = " || nvl(lpad(to_char(max(to_number(substr(" + "invoice_no,7)))), decode(length(to_char(max(to_number(" + "substr(invoice_no,7))))),1,4,2,4,3,4,4,4, length(to_char" + "(max(to_number(substr(invoice_no,7)))))),'0'),'0001') " + "from singleinvoice_hdr	where invoice_no like ";
//SI     
    //1
	public static String generateInvoiceNoExceptDubaimin = " SELECT CASE WHEN MAX(invoice_no) IS NULL  THEN 'SIUA150001'ELSE "
			+ " rpad(MAX(invoice_no),7,'SIUA15')|| lpad(cast(cast((SUBSTRING(MAX(invoice_no),1)) as int)+1  as text),4,'0')"
  	        + " END FROM singleinvoice_hdr where invoice_no like "; 
	//2
	public static String generateInvoiceNoExceptDubaimin09 = " || nvl(lpad(to_char(min(to_number(substr(" + "invoice_no,6)))), decode(length(to_char(min(to_number(" + "substr(invoice_no,6))))),1,4,2,4,3,4,4,4, length(to_char" + "(min(to_number(substr(invoice_no,6)))))),'0'),'0001') " + "from singleinvoice_hdr	where invoice_no like ";
	public static String generateInvoiceNoExceptDubai09 = " || nvl(lpad(to_char(max(to_number(substr(" + "invoice_no,6)))), decode(length(to_char(max(to_number(" + "substr(invoice_no,6))))),1,4,2,4,3,4,4,4, length(to_char" + "(max(to_number(substr(invoice_no,6)))))),'0'),'0001') " + "from singleinvoice_hdr	where invoice_no like ";
	//3
	public static String generateInvoiceNomin = " || nvl(lpad(to_char(min(to_number(substr(" + "invoice_no,5)))), decode(length(to_char(min(to_number(" + "substr(invoice_no,5))))),1,4,2,4,3,4,4,4, length(to_char" + "(min(to_number(substr(invoice_no,5)))))),'0'),'0001') " + "from singleinvoice_hdr	where invoice_no like ";
    //4
	public static String generateInvoiceNomin09 = " || nvl(lpad(to_char(min(to_number(substr(" + "invoice_no,4)))), decode(length(to_char(min(to_number(" + "substr(invoice_no,4))))),1,4,2,4,3,4,4,4, length(to_char" + "(min(to_number(substr(invoice_no,4)))))),'0'),'0001') " + "from singleinvoice_hdr	where invoice_no like ";

	
	// Query to generate invoice no
	//public static String generateInvoiceNoExceptDubaimin = " || nvl(lpad(to_char(min(to_number(substr(" + "invoice_no,7)))), decode(length(to_char(min(to_number(" + "substr(invoice_no,7))))),1,4,2,4,3,4,4,4, length(to_char" + "(min(to_number(substr(invoice_no,7)))))),'0'),'0001') " + "from singleinvoice_hdr	where invoice_no like ";
	//1
	

	public static String generateInvoiceNoGI = "|| nvl(lpad(to_char(max(to_number(substr(" + "invoice_no,5)))), decode(length(to_char(max(to_number(" + "substr(invoice_no,5))))),1,4,2,4,3,4,4,4, length(to_char" + "(max(to_number(substr(invoice_no,5)))))),'0'),'0001') " + "from generalinvoice_hdr	where invoice_no like ";

	public static String generateInvoiceNoGI2009 = "|| nvl(lpad(to_char(max(to_number(substr(" + "invoice_no,4)))), decode(length(to_char(max(to_number(" + "substr(invoice_no,4))))),1,4,2,4,3,4,4,4, length(to_char" + "(max(to_number(substr(invoice_no,4)))))),'0'),'0001') " + "from generalinvoice_hdr	where invoice_no like ";

	// Query to generate invoice no for other than dubai user
	public static String generateInvoiceNoNotDubaiGI = "|| nvl(lpad(to_char(max(to_number(substr(" + "invoice_no,6)))), decode(length(to_char(max(to_number(" + "substr(invoice_no,6))))),1,4,2,4,3,4,4,4, length(to_char" + "(max(to_number(substr(invoice_no,6)))))),'0'),'0001') " + "from generalinvoice_hdr	where invoice_no like ";
	public static String generateInvoiceNominGI = "|| nvl(lpad(to_char(min(to_number(substr(" + "invoice_no,5)))+1), decode(length(to_char(min(to_number(" + "substr(invoice_no,5))))),1,4,2,4,3,4,4,4, length(to_char" + "(min(to_number(substr(invoice_no,5)))))),'0'),'0001') " + "from generalinvoice_hdr	where invoice_no like ";

	public static String generateInvoiceNominGI2009 = "|| nvl(lpad(to_char(min(to_number(substr(" + "invoice_no,4)))), decode(length(to_char(min(to_number(" + "substr(invoice_no,4))))),1,4,2,4,3,4,4,4, length(to_char" + "(min(to_number(substr(invoice_no,4)))))),'0'),'0001') " + "from generalinvoice_hdr	where invoice_no like ";

	public static String generateInvoiceNoNotDubaiminGI = "|| nvl(lpad(to_char(min(to_number(substr(" + "invoice_no,7)))), decode(length(to_char(min(to_number(" + "substr(invoice_no,7))))),1,4,2,4,3,4,4,4, length(to_char" + "(min(to_number(substr(invoice_no,7)))))),'0'),'0001') " + "from generalinvoice_hdr	where invoice_no like ";

	// Query to generate invoice no for other than dubai user
	public static String generateInvoiceNoNotDubaiminGI09 = "|| nvl(lpad(to_char(min(to_number(substr(" + "invoice_no,4)))), decode(length(to_char(min(to_number(" + "substr(invoice_no,4))))),1,4,2,4,3,4,4,4, length(to_char" + "(min(to_number(substr(invoice_no,4)))))),'0'),'0001') " + "from generalinvoice_hdr	where invoice_no like ";

	public static String generateInvoiceNopin = "|| nvl(lpad(to_char(max(to_number(substr(" + "INVOICE_NO,6)))), decode(length(to_char(max(to_number(" + "substr(INVOICE_NO,6))))),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(max(to_number(substr(INVOICE_NO,6)))))),'0'),'00001') " + "from purchase_invoice_hdr	where INVOICE_NO like ";

	public static String generateInvoiceNopin09 = "|| nvl(lpad(to_char(max(to_number(substr(" + "INVOICE_NO,5)))), decode(length(to_char(max(to_number(" + "substr(INVOICE_NO,5))))),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(max(to_number(substr(INVOICE_NO,5)))))),'0'),'00001') " + "from purchase_invoice_hdr	where INVOICE_NO like ";

	public static String generateInvoiceNo1pin = "|| nvl(lpad(to_char(max(to_number(" + "substr(INVOICE_NO,8)))), decode(length(to_char(max(to_number(" + "substr(INVOICE_NO,8)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max(" + "to_number(substr(INVOICE_NO,8)))+1))),'0'),'00001') from " + "purchase_invoice_hdr where INVOICE_NO like ";

	public static String generateInvoiceNo1pin09 = "|| nvl(lpad(to_char(max(to_number(" + "substr(INVOICE_NO,7)))), decode(length(to_char(max(to_number(" + "substr(INVOICE_NO,7)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max(" + "to_number(substr(INVOICE_NO,7)))+1))),'0'),'00001') from " + "purchase_invoice_hdr where INVOICE_NO like ";
	//4 times
	
	public static String generateInvoiceNopinmin = "|| nvl(lpad(to_char(min(to_number(substr(" + "INVOICE_NO,6)))), decode(length(to_char(min(to_number(" + "substr(INVOICE_NO,6))))),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(min(to_number(substr(INVOICE_NO,6)))))),'0'),'00001') " + "from purchase_invoice_hdr	where INVOICE_NO like ";
	public static String generateInvoiceNopinmin07 = "|| nvl(lpad(to_char(min(to_number(substr(" + "INVOICE_NO,5)))), decode(length(to_char(min(to_number(" + "substr(INVOICE_NO,5))))),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(min(to_number(substr(INVOICE_NO,5)))))),'0'),'00001') " + "from purchase_invoice_hdr	where INVOICE_NO like ";

	public static String generateInvoiceNo1pinmin = "|| nvl(lpad(to_char(min(to_number(" + "substr(INVOICE_NO,8)))), decode(length(to_char(min(to_number(" + "substr(INVOICE_NO,8))))),1,5,2,5,3,5,4,5,5,5, length(to_char(min(" + "to_number(substr(INVOICE_NO,8)))))),'0'),'00001') from " + "purchase_invoice_hdr where INVOICE_NO like ";

	public static String generateInvoiceNo1pinmin09 = "|| nvl(lpad(to_char(min(to_number(" + "substr(INVOICE_NO,7)))), decode(length(to_char(min(to_number(" + "substr(INVOICE_NO,7))))),1,5,2,5,3,5,4,5,5,5, length(to_char(min(" + "to_number(substr(INVOICE_NO,7)))))),'0'),'00001') from " + "purchase_invoice_hdr where INVOICE_NO like ";

	// Query to generate invoice no
	public static String generateInvoiceNoExceptDubaiphc = "|| nvl(lpad(to_char(max(to_number(substr(" + "invoice_no,8)))), decode(length(to_char(max(to_number(" + "substr(invoice_no,8))))),1,4,2,4,3,4,4,4, length(to_char" + "(max(to_number(substr(invoice_no,8)))+1))),'0'),'0001') " + "from phc_invoice_hdr	where invoice_no like ";
	// Query to generate invoice no
	public static String generateInvoiceNophc = "|| nvl(lpad(to_char(max(to_number(substr(" + "invoice_no,5)))), decode(length(to_char(max(to_number(" + "substr(invoice_no,5)))+1)),1,4,2,4,3,4,4,4, length(to_char" + "(max(to_number(substr(invoice_no,5)))))),'0'),'0001') " + "from phc_invoice_hdr	where invoice_no like ";

	// Query to generate invoice no
	public static String generateInvoiceNoExceptDubaiminphc = "|| nvl(lpad(to_char(min(to_number(substr(" + "invoice_no,8)))), decode(length(to_char(min(to_number(" + "substr(invoice_no,8))))),1,4,2,4,3,4,4,4, length(to_char" + "(min(to_number(substr(invoice_no,8)))+1))),'0'),'0001') " + "from phc_invoice_hdr	where invoice_no like ";
	// Query to generate invoice no
	public static String generateInvoiceNominphc = "|| nvl(lpad(to_char(min(to_number(substr(" + "invoice_no,5)))), decode(length(to_char(min(to_number(" + "substr(invoice_no,5))))),1,4,2,4,3,4,4,4, length(to_char" + "(min(to_number(substr(invoice_no,5)))))),'0'),'0001') " + "from phc_invoice_hdr	where invoice_no like ";

	public static String generateVoucherNo = "|| nvl(lpad(to_char(max(to_number(substr(" + "JOURNAL_NO,4)))), decode(length(to_char(max(to_number(" + "substr(JOURNAL_NO,4))))),1,4,2,4,3,4,4,4, length(to_char" + "(max(to_number(substr(JOURNAL_NO,4)))))),'0'),'0001') " + "from journalvoucher_hdr where JOURNAL_NO like ";

	public static String generateVoucherNo09 = "|| nvl(lpad(to_char(max(to_number(substr(" + "JOURNAL_NO,3)))), decode(length(to_char(max(to_number(" + "substr(JOURNAL_NO,3))))),1,4,2,4,3,4,4,4, length(to_char" + "(max(to_number(substr(JOURNAL_NO,3)))))),'0'),'0001') " + "from journalvoucher_hdr where JOURNAL_NO like ";
	// changed as per singapore 5.7.07

	public static String generateVoucherNo1 = " || nvl(lpad(to_char(max(to_number(substr(JOURNAL_NO,6)))), " + "decode(length(to_char(max(to_number(substr(JOURNAL_NO,6)))))," + "1,2,2,2,length(to_char(max(to_number(substr(JOURNAL_NO,6))))))," + "'0'),'01') from journalvoucher_hdr where JOURNAL_NO like ";

	public static String generateVoucherNo109 = " || nvl(lpad(to_char(max(to_number(substr(JOURNAL_NO,5)))), " + "decode(length(to_char(max(to_number(substr(JOURNAL_NO,5)))))," + "1,2,2,2,length(to_char(max(to_number(substr(JOURNAL_NO,5))))))," + "'0'),'01') from journalvoucher_hdr where JOURNAL_NO like ";

	public static String generateVoucherNoMIN = "|| nvl(lpad(to_char(min(to_number(substr(" + "JOURNAL_NO,3)))), decode(length(to_char(min(to_number(" + "substr(JOURNAL_NO,3))))),1,4,2,4,3,4,4,4, length(to_char" + "(min(to_number(substr(JOURNAL_NO,3)))))),'0'),'0001') " + "from journalvoucher_hdr where JOURNAL_NO like ";

	public static String generateVoucherNoMIN10 = "|| nvl(lpad(to_char(min(to_number(substr(" + "JOURNAL_NO,4)))), decode(length(to_char(min(to_number(" + "substr(JOURNAL_NO,4))))),1,4,2,4,3,4,4,4, length(to_char" + "(min(to_number(substr(JOURNAL_NO,4)))))),'0'),'0001') " + "from journalvoucher_hdr where JOURNAL_NO like ";
	// changed as per singapore 5.7.07

	public static String generateVoucherNo1MIN10 = " || nvl(lpad(to_char(min(to_number(substr(JOURNAL_NO,6)))), " + "decode(length(to_char(min(to_number(substr(JOURNAL_NO,6)))))," + "1,2,2,2,length(to_char(min(to_number(substr(JOURNAL_NO,6))))))," + "'0'),'01') from journalvoucher_hdr where JOURNAL_NO like ";

	public static String generateVoucherNo1MIN = " || nvl(lpad(to_char(min(to_number(substr(JOURNAL_NO,5)))), " + "decode(length(to_char(min(to_number(substr(JOURNAL_NO,5)))))," + "1,2,2,2,length(to_char(min(to_number(substr(JOURNAL_NO,5))))))," + "'0'),'01') from journalvoucher_hdr where JOURNAL_NO like ";

	public static String generateVoucherNo1DR = " || nvl(lpad(to_char(max(to_number(substr(" + "debitnote_no,7)))),decode(length(to_char(max(" + "to_number(substr(debitnote_no,7)))))," + "1,5,2,5,3,5,4,5,5,5,  length(to_char(max(to_number(" + "substr(debitnote_no,7)))))),'0'),'00001') " + "from DEBITNOTE_HDR where debitnote_no like ";
	// changed as per singapore 5.7.07

	public static String generateVoucherNo1DR09 = " || nvl(lpad(to_char(max(to_number(substr(" + "debitnote_no,6)))),decode(length(to_char(max(" + "to_number(substr(debitnote_no,6)))))," + "1,5,2,5,3,5,4,5,5,5,  length(to_char(max(to_number(" + "substr(debitnote_no,6)))))),'0'),'00001') " + "from DEBITNOTE_HDR where debitnote_no like ";

	public static String generateVoucherNoDR = " || nvl(lpad(to_char(max(" + "to_number(substr(debitnote_no,5))))," + " decode(length(to_char(max(to_number(substr(debitnote_no,5)))" + ")),1,5,2,5,3,5,4,5,5,5, length(to_char(max(to_number(" + "substr(debitnote_no,5)))))),'0'),'00001') from " + "DEBITNOTE_HDR	where debitnote_no like ";

	public static String generateVoucherNoDR09 = " || nvl(lpad(to_char(max(" + "to_number(substr(debitnote_no,4))))," + " decode(length(to_char(max(to_number(substr(debitnote_no,4)))" + ")),1,5,2,5,3,5,4,5,5,5, length(to_char(max(to_number(" + "substr(debitnote_no,4)))))),'0'),'00001') from " + "DEBITNOTE_HDR	where debitnote_no like ";

	public static String generateVoucherNo1DRmin = " || nvl(lpad(to_char(min(to_number(substr(" + "debitnote_no,7)))),decode(length(to_char(min(" + "to_number(substr(debitnote_no,7)))))," + "1,5,2,5,3,5,4,5,5,5, length(to_char(min(to_number(" + "substr(debitnote_no,7)))))),'0'),'00001') " + "from DEBITNOTE_HDR where debitnote_no like ";
	// changed as per singapore 5.7.07

	public static String generateVoucherNo1DRmin09 = " || nvl(lpad(to_char(min(to_number(substr(" + "debitnote_no,6)))),decode(length(to_char(min(" + "to_number(substr(debitnote_no,6)))))," + "1,5,2,5,3,5,4,5,5,5, length(to_char(min(to_number(" + "substr(debitnote_no,6)))))),'0'),'00001') " + "from DEBITNOTE_HDR where debitnote_no like ";

	public static String generateVoucherNoDRmin = "|| nvl(lpad(to_char(min(" + "to_number(substr(debitnote_no,5))))," + " decode(length(to_char(min(to_number(substr(debitnote_no,5)))" + ")),1,5,2,5,3,5,4,5,5,5, length(to_char(min(to_number(" + "substr(debitnote_no,5)))))),'0'),'00001') from " + "DEBITNOTE_HDR	where debitnote_no like ";

	public static String generateVoucherNoDRmin09 = "|| nvl(lpad(to_char(min(" + "to_number(substr(debitnote_no,4))))," + " decode(length(to_char(min(to_number(substr(debitnote_no,4)))" + ")),1,5,2,5,3,5,4,5,5,5, length(to_char(min(to_number(" + "substr(debitnote_no,4)))))),'0'),'00001') from " + "DEBITNOTE_HDR	where debitnote_no like ";

	public static String generateVoucherNoCN = "|| nvl(lpad(to_char(max(" + "to_number(substr(CREDITNOTE_NO,6))))," + " decode(length(to_char(max(to_number(substr(CREDITNOTE_NO,6)))" + ")),1,5,2,5,3,5,4,5,5,5, length(to_char(max(to_number(" + "substr(CREDITNOTE_NO,6)))))),'0'),'00001') from " + " creditnote_hdr	where CREDITNOTE_NO like ";
	// changed as per singapore 5.7.07

	public static String generateVoucherNoCN09 = "|| nvl(lpad(to_char(max(" + "to_number(substr(CREDITNOTE_NO,5))))," + " decode(length(to_char(max(to_number(substr(CREDITNOTE_NO,5)))" + ")),1,5,2,5,3,5,4,5,5,5, length(to_char(max(to_number(" + "substr(CREDITNOTE_NO,5)))))),'0'),'00001') from " + " creditnote_hdr	where CREDITNOTE_NO like ";

	public static String generateVoucherNo1CN = "|| nvl(lpad(to_char(max(to_number(substr(" + "CREDITNOTE_NO,7)))),decode(length(to_char(max" + "(to_number(substr(CREDITNOTE_NO,7)))))," + "1,5,2,5,3,5,4,5,5,5, length(to_char(max(to_number(" + "substr(CREDITNOTE_NO,7)))))),'0'),'00001')" + " from creditnote_hdr where CREDITNOTE_NO like ";

	public static String generateVoucherNo1CN09 = "|| nvl(lpad(to_char(max(to_number(substr(" + "CREDITNOTE_NO,6)))),decode(length(to_char(max" + "(to_number(substr(CREDITNOTE_NO,6)))))," + "1,5,2,5,3,5,4,5,5,5, length(to_char(max(to_number(" + "substr(CREDITNOTE_NO,6)))))),'0'),'00001')" + " from creditnote_hdr where CREDITNOTE_NO like ";

	public static String generateVoucherNoCNmin = "|| nvl(lpad(to_char(min(" + "to_number(substr(CREDITNOTE_NO,5))))," + " decode(length(to_char(min(to_number(substr(CREDITNOTE_NO,5)))" + ")),1,5,2,5,3,5,4,5,5,5, length(to_char(min(to_number(" + "substr(CREDITNOTE_NO,5)))+1))),'0'),'00001') from " + " creditnote_hdr	where CREDITNOTE_NO like ";
	// changed as per singapore 5.7.07

	public static String generateVoucherNoCNmin09 = "|| nvl(lpad(to_char(min(" + "to_number(substr(CREDITNOTE_NO,4))))," + " decode(length(to_char(min(to_number(substr(CREDITNOTE_NO,4)))" + "+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(min(to_number(" + "substr(CREDITNOTE_NO,4)))+1))),'0'),'00001') from " + " creditnote_hdr	where CREDITNOTE_NO like ";

	public static String generateVoucherNo1CNmin = " || nvl(lpad(to_char(min(to_number(substr(" + "CREDITNOTE_NO,7)))),decode(length(to_char(min" + "(to_number(substr(CREDITNOTE_NO,7)))))," + "1,5,2,5,3,5,4,5,5,5, length(to_char(min(to_number(" + "substr(CREDITNOTE_NO,7)))))),'0'),'00001')" + " from creditnote_hdr where CREDITNOTE_NO like ";

	public static String generateVoucherNo1CNmin09 = " || nvl(lpad(to_char(min(to_number(substr(" + "CREDITNOTE_NO,6)))),decode(length(to_char(min" + "(to_number(substr(CREDITNOTE_NO,6)))))," + "1,5,2,5,3,5,4,5,5,5, length(to_char(min(to_number(" + "substr(CREDITNOTE_NO,6)))))),'0'),'00001')" + " from creditnote_hdr where CREDITNOTE_NO like ";

	public static String generateVoucherNoBR = "|| nvl(lpad(to_char(max(to_number(substr(" + "VOUCHER_NO,4)))), decode(length(to_char(max(to_number(" + "substr(VOUCHER_NO,4))))),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(max(to_number(substr(VOUCHER_NO,4)))))),'0'),'00001') " + "from cashbank_receipt_hdr	where VOUCHER_NO like ";

	// changed as per singapore 5.7.07
	public static String generateVoucherNoBRmin = "|| nvl(lpad(to_char(min(to_number(substr(" + "VOUCHER_NO,4)))), decode(length(to_char(min(to_number(" + "substr(VOUCHER_NO,4))))),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(min(to_number(substr(VOUCHER_NO,4)))))),'0'),'00001') " + "from cashbank_receipt_hdr	where VOUCHER_NO like ";

	// changed as per singapore 5.7.07
	public static String generateVoucherNo1BRmin = "|| nvl(lpad(to_char(min(to_number(substr(" + "VOUCHER_NO,4)))), decode(length(to_char(min(to_number(" + "substr(VOUCHER_NO,4))))),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(min(to_number(substr(VOUCHER_NO,4)))))),'0'),'00001') " + "from cashbank_receipt_hdr where VOUCHER_NO like ";

	public static String generateVoucherNo1BRmin09 = "|| nvl(lpad(to_char(min(to_number(substr(" + "VOUCHER_NO,4)))), decode(length(to_char(min(to_number(" + "substr(VOUCHER_NO,4))))),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(min(to_number(substr(VOUCHER_NO,4)))))),'0'),'00001') " + "from cashbank_receipt_hdr where VOUCHER_NO like ";

	public static String generateVoucherNoBP = "|| nvl(lpad(to_char(max(to_number(substr(" + "VOUCHER_NO,5)))), decode(length(to_char(max(to_number(" + "substr(VOUCHER_NO,5))))),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(max(to_number(substr(VOUCHER_NO,5)))))),'0'),'00001') " + "from cashbank_pay_hdr	where VOUCHER_NO like ";

	public static String generateVoucherNoBP09 = "|| nvl(lpad(to_char(max(to_number(substr(" + "VOUCHER_NO,4)))), decode(length(to_char(max(to_number(" + "substr(VOUCHER_NO,4))))),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(max(to_number(substr(VOUCHER_NO,4)))))),'0'),'00001') " + "from cashbank_pay_hdr	where VOUCHER_NO like ";

	// changed as per singapore 5.7.07
	public static String generateVoucherNo1BP = "|| nvl(lpad(to_char(max(to_number(substr(VOUCHER_NO,7)))), " + "decode(length(to_char(max(to_number(substr(VOUCHER_NO,7)))))" + ",1,2,2,2, length(to_char(max(to_number(substr(VOUCHER_NO,7)))" + "))),'0'),'1') from cashbank_pay_hdr where VOUCHER_NO like ";

	public static String generateVoucherNo1BP09 = "|| nvl(lpad(to_char(max(to_number(substr(VOUCHER_NO,6)))), " + "decode(length(to_char(max(to_number(substr(VOUCHER_NO,6)))))" + ",1,2,2,2, length(to_char(max(to_number(substr(VOUCHER_NO,6)))" + "))),'0'),'1') from cashbank_pay_hdr where VOUCHER_NO like ";

	public static String generateVoucherNoBPmin = "|| nvl(lpad(to_char(min(to_number(substr(" + "VOUCHER_NO,5)))), decode(length(to_char(min(to_number(" + "substr(VOUCHER_NO,5))))),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(min(to_number(substr(VOUCHER_NO,5)))))),'0'),'00001') " + "from cashbank_pay_hdr	where VOUCHER_NO like ";

	public static String generateVoucherNo1BPmin = "|| nvl(lpad(to_char(min(to_number(substr(VOUCHER_NO,7)))), " + "decode(length(to_char(min(to_number(substr(VOUCHER_NO,7)))))" + ",1,2,2,2, length(to_char(min(to_number(substr(VOUCHER_NO,7)))" + "))),'0'),'1') from cashbank_pay_hdr where VOUCHER_NO like ";

	// To get single record from DB by using docutype minimum value display
	public static String singleInvoiceMin = "select  min(invoice_no) from singleinvoice_hdr " + "where to_char(invoice_dt,'yyyy') = ?";

	// To get single record from DB in General Invoice by using docutype
	public static String generalInvoiceMax = "select max(invoice_no) from generalinvoice_hdr " + "where to_char(invoice_dt,'yyyy') = ?";

	// To get single record from DB in General Invoice by using docutype
	public static String generalInvoiceMin = "select min(invoice_no) from generalinvoice_hdr " + "where to_char(invoice_dt,'yyyy') = ?";

	// To get single record from DB in CashBank Pay Header by using docutype
	public static String cashbankPayMax = "select max(voucher_no) from cashbank_pay_hdr " + "where to_char(voucher_dt,'yyyy') = ?";

	// To get single record from DB in CashBank Pay Header by using docutype
	public static String cashbankPayMin = "select min(voucher_no) from cashbank_pay_hdr " + "where to_char(voucher_dt,'yyyy') = ?";

	// To get single record from DB in CashBank Receipt Header by using docutype
	public static String cashbankReceiptMax = "select max(voucher_no) from cashbank_receipt_hdr " + "where to_char(voucher_dt,'yyyy') = ?";

	// To get single record from DB in CashBank Receipt Header by using docutype
	public static String cashbankReceiptMin = "select min(voucher_no) from cashbank_receipt_hdr " + "where to_char(voucher_dt,'yyyy') = ?";

	// To get single record from DB in General Invoice by using docutype
	public static String journalVoucherMax = "select max(journal_no) from journalvoucher_hdr " + "where to_char(journal_date,'yyyy') = ?";

	// To get single record from DB in General Invoice by using docutype
	public static String journalVoucherMin = "select min(journal_no) from journalvoucher_hdr " + "where to_char(journal_date,'yyyy') = ?";

	// To get single record from DB in Creditnote Header by using docutype
	public static String creditnoteHeaderMax = "select max(creditnote_no) from creditnote_hdr " + "where to_char(creditnote_date,'yyyy') = ?";

	// To get single record from DB in Creditnote Header by using docutype
	public static String creditnoteHeaderMin = "select min(creditnote_no) from creditnote_hdr " + "where to_char(creditnote_date,'yyyy') = ?";

	// To get single record from DB in DebitNote Header by using docutype
	public static String debitnoteHeaderMax = "select max(debitnote_no) from debitnote_hdr " + "where to_char(debitnote_date,'yyyy') = ?";

	// To get single record from DB in DebitNote Header by using docutype
	public static String debitnoteHeaderMin = "select min(debitnote_no) from debitnote_hdr " + "where to_char(debitnote_date,'yyyy') = ?";

	// To get single record from DB in Purchase Invoice Header by using docutype
	public static String purchaseInvoiceMax = "select max(invoice_no) from purchase_invoice_hdr " + "where to_char(invoice_dt,'yyyy') = ?";

	// To get single record from DB in Purchase Invoice Header by using docutype
	public static String purchaseInvoiceMin = "select min(invoice_no) from purchase_invoice_hdr " + "where to_char(invoice_dt,'yyyy') = ?";

	public static String disbursementMaxCodeGenerate = "SELECT CASE WHEN MAX(disbursement_code) IS NULL THEN 'DC00001'  ELSE " + "rpad(to_char(rPAD('DC',2)),2) ||lpad(to_char(MAX(TO_NUMBER(SUBSTR(" + "disbursement_code,4)))),5,0) END  FROM disbursement_accounting_hdr " + "where to_char(DISBURSEMENT_DATE,'yyyy') like ";

	public static String disbursementMinCodeGenerate = "SELECT CASE WHEN MIN(disbursement_code) IS NULL THEN 'DC00001'  ELSE " + "rpad(to_char(rPAD('DC',2)),2) ||lpad(to_char(MIN(TO_NUMBER(SUBSTR(" + "disbursement_code,4)))),5,0) END  FROM disbursement_accounting_hdr " + "where to_char(DISBURSEMENT_DATE,'yyyy') like ";

	public static String generatemaxpcnNo = "|| nvl(lpad(to_char(max(to_number(substr(" + "PUR_CREDITNOTE_NO,6)))), decode(length(to_char(max(to_number(" + "substr(PUR_CREDITNOTE_NO,6)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(max(to_number(substr(PUR_CREDITNOTE_NO,6)))+1))),'0'),'00001')" + "from purchase_creditnote_hdr	where PUR_CREDITNOTE_NO like ";

	public static String generatemaxpcnNo09 = "|| nvl(lpad(to_char(max(to_number(substr(" + "PUR_CREDITNOTE_NO,5)))), decode(length(to_char(max(to_number(" + "substr(PUR_CREDITNOTE_NO,5)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(max(to_number(substr(PUR_CREDITNOTE_NO,5)))+1))),'0'),'00001')" + "from purchase_creditnote_hdr	where PUR_CREDITNOTE_NO like ";

	public static String generatemaxpcnNo1 = "|| nvl(lpad(to_char(max(to_number(" + "substr(PUR_CREDITNOTE_NO,8)))), decode(length(to_char(max(to_number(" + "substr(PUR_CREDITNOTE_NO,8)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max(" + "to_number(substr(PUR_CREDITNOTE_NO,8)))+1))),'0'),'00001') from " + "purchase_creditnote_hdr where PUR_CREDITNOTE_NO like";

	public static String generatemaxpcnNo109 = "|| nvl(lpad(to_char(max(to_number(" + "substr(PUR_CREDITNOTE_NO,7)))), decode(length(to_char(max(to_number(" + "substr(PUR_CREDITNOTE_NO,7)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max(" + "to_number(substr(PUR_CREDITNOTE_NO,7)))+1))),'0'),'00001') from " + "purchase_creditnote_hdr where PUR_CREDITNOTE_NO like";

	// Query to generate invoice no
	public static String generateminpcnNo1 = "|| nvl(lpad(to_char(min(to_number(" + "substr(INVOICE_NO,7)))), decode(length(to_char(min(to_number(" + "substr(INVOICE_NO,7))))),1,3,2,3,3,3, length(to_char(min(" + "to_number(substr(INVOICE_NO,7)))))),'0'),'00001')from " + "purchase_invoice_hdr where INVOICE_NO like";

	public static String generateminpcnNo = "|| nvl(lpad(to_char(min(to_number(substr(" + "INVOICE_NO,5)))), decode(length(to_char(min(to_number(" + "substr(INVOICE_NO,5))))),1,5,2,5,3,5,4,5,5,5, length(to_char" + "(min(to_number(substr(INVOICE_NO,5)))))),'0'),'00001') " + "from purchase_invoice_hdr	where INVOICE_NO like ";

}
