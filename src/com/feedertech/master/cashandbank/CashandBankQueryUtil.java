package com.feedertech.master.cashandbank;

public class CashandBankQueryUtil {

	public static String getAccountHeadList = "select acct_head_code as id,acct_head_code || '-' || acct_head_name as text from account_head_master";

	//public static String getCashAndBankAutoIncrement = "SELECT CASE WHEN MAX(bank_id) IS NULL THEN 'CB0001' ELSE rpad(to_char(rpad('CB',2)),2)|| lpad(to_char(MAX(TO_NUMBER(SUBSTR(bank_id,3))+1)),4,0) END from cash_bank_hdr";

	public static String getCashAndBankAutoIncrement = " SELECT CASE WHEN MAX(bank_id) IS NULL  THEN 'CB0001' "
	+ " ELSE rpad(MAX(bank_id),2,'CB')|| lpad(cast(cast((SUBSTRING(MAX(bank_id),4))"
	+ "  as int)+1  as text),4,'0') END FROM cash_bank_hdr ";
	    
	public static String sInsertcashandBankHeader = "insert into cash_bank_hdr (bank_id , bank_name , bank_branch , bank_address ,bank_acct_no , bank_acct_head )  values (?,?,?,?,?,?)";

	public static String sInsertcashandBankDetail = "insert into cash_bank_dtl values(?,?)";

	public static String getCashandBankList = "select cbhr.bank_id as bankCode,cbhr.bank_name as bankName,cbhr.bank_branch as branchName,cbhr.bank_address as address,cbhr.bank_acct_no as accountNumber,cb.cheque_no as chequeNumber,cbhr.bank_acct_head as accountheadCode ,a.acct_head_name as accountHeadName from cash_bank_hdr cbhr,cash_bank_dtl cb, account_head_master a where cb.bank_id = cbhr.bank_id and  a.acct_head_code = cbhr.bank_acct_head order by cbhr.bank_id desc";

	public static String sUpdatecashandBankHeader = "update cash_bank_hdr set bank_address =:address ,bank_acct_no = :accountNumber , bank_acct_head = :accountheadCode where bank_id = :bankCode";

	public static String sUpdatecashandBankDetail = "update cash_bank_dtl set cheque_no = ? where bank_id = ?";

	public static String sDeletecashandBankHeader = " delete from cash_bank_hdr where bank_id = ?";

	public static String sDeletecashandBankDetail = " delete from cash_bank_dtl where bank_id = ? ";

}
