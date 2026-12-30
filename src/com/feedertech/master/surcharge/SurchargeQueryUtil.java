package com.feedertech.master.surcharge;

public class SurchargeQueryUtil {
	/************* For Surcharge ******/

	public static String sSurchargeList = "select * from (select sur.SUR_CODE surchargeCode, sur.SUR_NAME surchargeName   , sur.sur_short_name shortName  ,"
			+ " acct.acct_head_name accountHeadName,active as isActive from SURCHARGE_MASTER sur,"
			+ " account_head_master acct where acct.acct_head_code=sur.SUR_NO"
			+ " order by sur.created_dt desc) as surcharge";
	
	public static String sGenerateSurchargeNo = "SELECT CASE WHEN MAX(Sur_code) IS NULL  THEN 'SC0001' ELSE rpad(MAX(Sur_code),2,'SC')|| lpad(cast(cast((SUBSTRING(MAX(Sur_code),4)) as int)+1  as text),4,'0') END FROM surcharge_master";

	/*public static String sGenerateSurchargeNo = "SELECT CASE WHEN MAX(Sur_code) IS NULL THEN 'SC0001'  ELSE  'SC' || lpad(max(substr(trim(Sur_code),3))+1,4,0) END    FROM surcharge_master ";*/

	public static String sCheckSurchargeNameUpdate = "SELECT count(*) FROM surcharge_master WHERE sur_code<>? and sur_name=?";
	public static String sCheckSurchargeNameAdd = "SELECT count(*) FROM surcharge_master WHERE sur_name=?";

	public static String sAccountHeadDropDown = "select  acct_head_code accountHeadCode, acct_head_code || ' - ' || acct_head_name accountHeadName from account_head_master where  upper(acct_head_status)='Y' ORDER BY acct_head_name ASC";

	public static String sAddSurchargeMaster = "insert into SURCHARGE_MASTER"
			+ " (SUR_CODE,SUR_NO,SUR_NAME,SUR_SHORT_NAME,SUR_DESC,TRID,"
			+ " LOC_CHR_ID,SUR_DEC,CREATED_BY,"
			+ " ACTIVE,DEFAULT_VALUE,CREATED_DT)"
			+ " values(:surchargeCode, :accountHeadCode, :surchargeName, :shortName, :description, :rowId , :locChargeIdfn, :surDeclrn, :createdBy, :isActive, :isDefault, current_timestamp)";

/*	public static String sEditSurchargeMaster = "select sur_code ,sur_no ,sur_name , sur_short_name ," + " sur_desc ,trid ,SUR_DEC ,LOC_CHR_ID ,"
			+ " ACTIVE ,DEFAULT_VALUE ,MODIFIED_BY  AS modifiedBy,"
			+ "to_char(MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate  FROM SURCHARGE_MASTER  WHERE SUR_CODE=?";*/
	
	public static String sEditSurchargeMaster = "select sur_code ,sur_no ,sur_name , sur_short_name ,sur_desc ,trid ,SUR_DEC ,LOC_CHR_ID ,emc.emp_name as createdBy ,"
	+ "  emm.emp_name  AS modifiedBy,  "
	+ " ACTIVE ,DEFAULT_VALUE , to_char(SURCHARGE_MASTER.CREATED_DT,'dd/MM/yyyy')  as createdDate,"
     +    "  to_char(SURCHARGE_MASTER.MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate  FROM SURCHARGE_MASTER "
     + " left join employee_master emc on emc.emp_id = SURCHARGE_MASTER.created_by"
     + " left join employee_master emm on emm.emp_id = SURCHARGE_MASTER.MODIFIED_BY WHERE SUR_CODE=?" ;

	public static String sUpdateSurchargeMaster = "UPDATE SURCHARGE_MASTER SET SUR_NO = :accountHeadCode, SUR_NAME = :surchargeName, SUR_SHORT_NAME = :shortName,"
			+ " SUR_DESC = :description, TRID = :rowId, LOC_CHR_ID = :locChargeIdfn, SUR_DEC = :surDeclrn, MODIFIED_BY = :modifiedBy, ACTIVE = :isActive,"
			+ " DEFAULT_VALUE = :isDefault, MODIFIED_DT = current_timestamp WHERE SUR_CODE = :surchargeCode";

	public static String sDeleteSurchargeMaster = "DELETE  FROM SURCHARGE_MASTER WHERE SUR_CODE=?";

}
