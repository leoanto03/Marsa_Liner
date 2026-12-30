package com.feedertech.finance.controlscreen.creditgroup;

public class CreditGroupQueryUtil {
	// public static String sCustomerDropDown =
	// "select mlo_CODE mloCode, mlo_name custName,mlo_name  text,mlo_CODE id, MLO_SHORT_NAME   from mlo_master order by mlo_name  ";

	public static String sCustomerDropDown = "select distinct mlo_code as id,mlo_name as text,mlo_short_name  as mloShortName from mlo_master  where upper(mlo_name) like '%' and credit_mlo_type='Y'";
	public static String insertDtl = "insert into CREDIT_GROUP_DTL(GROUP_ID,cust_code) values(?,?)";

	public static String insertHDR = "insert into CREDIT_GROUP_HDR(GROUP_ID,GROUP_NAME,CREDIT_LIMIT_AMT,CREDIT_LIMIT_DAYS ) values(?,?,?,?)";

	public static final String maxid = "SELECT CASE WHEN MAX(GROUP_ID) IS NULL  THEN 'CG001' ELSE rpad(MAX(GROUP_ID),2,'CG')|| lpad(cast(cast((SUBSTRING(MAX(GROUP_ID),3)) as int)+1  as text),3,'0') END FROM CREDIT_GROUP_HDR";

	public static final String selectQuery = "select GROUP_ID groupId, GROUP_NAME groupName, CREDIT_LIMIT_AMT creditLmtAmt,CREDIT_LIMIT_DAYS creditLmtDays from CREDIT_GROUP_HDR order by GROUP_NAME";

	public static final String editQuery = "select GROUP_ID groupId, GROUP_NAME groupName, CREDIT_LIMIT_AMT creditLmtAmt,CREDIT_LIMIT_DAYS creditLmtDays from CREDIT_GROUP_HDR where GROUP_ID = ?";

	public static final String DtleditQuery = "select cust_code as mloName from CREDIT_GROUP_DTL where GROUP_ID= ?";

	public static final String updateHDR = "update CREDIT_GROUP_HDR set  GROUP_NAME= ?,CREDIT_LIMIT_AMT= ?, CREDIT_LIMIT_DAYS= ? where GROUP_ID= ?";

	public static final String updateDTL = "update CREDIT_GROUP_DTL set  cust_code=  ? where GROUP_ID=  ?";

	public static final String deleteHDR = "delete from CREDIT_GROUP_HDR where  GROUP_ID=  ?";
	public static final String deleteDTL = "delete from  CREDIT_GROUP_DTL where  GROUP_ID=  ?";

	public static String namecheckQuery = "select count(*)  from CREDIT_GROUP_HDR where GROUP_NAME like ? ";
}
