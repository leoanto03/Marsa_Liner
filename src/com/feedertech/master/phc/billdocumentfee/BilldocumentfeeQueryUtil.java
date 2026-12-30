package com.feedertech.master.phc.billdocumentfee;

public class BilldocumentfeeQueryUtil {

	public static String sGetBillValues = "SELECT pbd.PAYERFEE_ID as feeId, p.payer_name as mloName,cm.location as location, " +
			" pbd.BILL_FEE as billfees,COALESCE(pbd.BILL_AMOUNT,0) as billamount,pbd.DC_FEE as documentfees, " +
			" COALESCE(pbd.DC_AMOUNT,0) as documentamount from PAYER_BL_DOC_FEE pbd,company_master cm, payer_master p " +
			" where pbd.payer_code = p.payer_code and pbd.LOCATION_ID = cm.company_code ORDER BY payerfee_id desc";

	public static String sAddbill = "insert into PAYER_BL_DOC_FEE (PAYERFEE_ID, PAYER_CODE , LOCATION_ID, BILL_FEE, BILL_AMOUNT, DC_FEE,DC_AMOUNT) values (?,?,?,?,?,?,?)";
	public static String slocationDropDown = "select COMPANY_CODE as id, LOCATION as text from COMPANY_MASTER where is_operation='Y' order by location ASC";
	public static String smloDropDown = "select  payer_code as mloName, payer_code as id,coalesce(payer_name,'') as text from payer_MASTER ORDER BY payer_name ASC";
	public static String getFeeIdAutoIncrement = "SELECT CASE WHEN MAX(payerfee_id) IS NULL  THEN 'SPF0001' ELSE rpad(MAX(payerfee_id),3,'SPF')|| lpad(cast(cast((SUBSTRING(MAX(payerfee_id),4)) as int)+1  as text),4,'0') END FROM PAYER_BL_DOC_FEE";
	public static String sDeletebillDetail = "delete from PAYER_BL_DOC_FEE where PAYERFEE_ID = ?";
	public static String sUpdatebill = "update PAYER_BL_DOC_FEE set PAYER_CODE =?,LOCATION_ID =?,BILL_FEE =?, BILL_AMOUNT = ?, DC_FEE = ?, DC_AMOUNT = ? where PAYERFEE_ID = ?";
	/*
	 * public static String sEditBill =
	 * "select payer_code mloId, location_id location, bill_fee billfees,  bill_amount billamount, dc_fee documentfees, dc_amount documentamount from payer_bl_doc_fee where payerfee_id = 'PF0206'"
	 * ;
	 */

	public static String sEditBill = "select PAYERFEE_ID as feeId, PAYER_CODE as mloName, LOCATION_ID as location, BILL_FEE as billfees, COALESCE(BILL_AMOUNT,0) as billamount,DC_FEE as documentfees,COALESCE(DC_AMOUNT,0) as  documentamount from PAYER_BL_DOC_FEE where PAYERFEE_ID = ? ";

}
