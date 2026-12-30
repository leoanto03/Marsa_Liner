package com.feedertech.finance.controlscreen.accounthead;

public class AccountHeadMasterQueryUtil {

	public static final String GET_FIN_YEAR_ID = "select max(finyear_id) FIN_YEAR_ID from finyear_defn";

	public static final String AUTOGENERATE_OF_ACCT_HEAD_CODE_WITH_ZERO = "select ? || CASE WHEN MAX(acct_head_code) IS NULL THEN '0001' "
			+ "when MAX(TO_NUMBER(substr(acct_head_code,4))) < 9 then '000' " + "|| substr( TO_CHAR(MAX(TO_NUMBER(substr(acct_head_code,4)))+1),1) "
			+ "else substr(TO_CHAR(MAX(TO_NUMBER(substr(acct_head_code,4)))+1),1) "
			+ "end acct_head_code from account_head_master where acct_head_code like ?";

	public static final String AUTOGENERATE_OF_ACCT_HEAD_CODE_WITHOUT_ZERO = "select ? || CASE WHEN MAX(acct_head_code) IS NULL THEN '0001' "
			+ "when MAX(TO_NUMBER(substr(acct_head_code,4))) < 9 then '0' " + "|| substr( TO_CHAR(MAX(TO_NUMBER(substr(acct_head_code,4)))+1),2) "
			+ "else substr(TO_CHAR(MAX(TO_NUMBER(substr(acct_head_code,4)))+1),2) "
			+ "end acct_head_code from account_head_master where acct_head_code like ?";

	public static final String sAttributeList = "select ATTRIBUTE_NAME as attributeName from attribute";

	public static String sGetSGAccountAttributeMapping = " select ATTRIBUTE_NAME as attributeName from SG_ACCOUNT_ATTRIBUTE_MAPPING where SUB_GROUP_ACCOUNT=?";

	public static final String sInsertAccountAttributeMapping = " Insert into ACCOUNT_ATTRIBUTE_MAPPING values (?,?,?) ";

	public static String sInsertSubGroup = "INSERT INTO account_head_master(acct_head_code, subgroup_acct_code, acct_head_name, acct_head_desc, ACCT_HEAD_FOR, created_by, created_dt,ACCT_CURRENCY,FINYEAR_ID,ACCT_HEAD_STATUS,SERVICE_TYPE,comp_code,pl_groupname,gucoa) VALUES ( ?, ?, ?, ?, ?, ?, now(),?,?,?,?,?,?,?)";
	public static String sUpdateSubGroup = "UPDATE account_head_master SET acct_head_name=?, acct_head_desc=?, ACCT_HEAD_FOR=?, ACCT_CURRENCY=?,SERVICE_TYPE=?,ACCT_HEAD_STATUS=? , modified_by = ? , modified_dt = now(), comp_code =?,pl_groupname=?,gucoa=?  WHERE acct_head_code=?";

	public static String sAccountHeadList = "select s.acct_head_code as accountHeadCode, s.subgroup_acct_code as subGroupAccountCode, s.acct_head_name as accountHeadName, s.acct_head_desc as description, s.ACCT_HEAD_FOR as type,acct_head_status as acctHeadStatus from account_head_master s order by acct_head_status desc,s.acct_head_code ";

	public static String sGroupHeadDropDown = "select sub_group_acct_code as subGroupAccountCode,sub_group_acct_code || ' - ' || sub_group_acct_name as subGroupAccountName from SUB_GROUP_ACCT_MASTER";

	public static String sGroupDropDown = "select distinct subgroup_acct_name as subGroupAccountCode,pl_groupname as subGroupAccountName from profit_loss_vsl_servise_gfs_group_names where null_or_empty(pl_groupname)=false order by subgroup_acct_name";

	/*public static String sEditAccHeadValues = "select a.acct_head_code as accountHeadCode, a.acct_head_name as accountHeadName , a.subgroup_acct_code as subGroupAccountCode, a.acct_head_desc as description, a.ACCT_HEAD_FOR as type, s.sub_group_acct_name as subGroupAccountName, a.ACCT_CURRENCY currencyCode, a.ACCT_HEAD_STATUS acctHeadStatus from account_head_master a left join SUB_GROUP_ACCT_MASTER s on s.sub_group_acct_code = a.subgroup_acct_code where acct_head_code = ?";*/
	public static String sEditAccHeadValues = "select a.acct_head_code as accountHeadCode, a.acct_head_name as accountHeadName , a.subgroup_acct_code as subGroupAccountCode, "
	+ " a.acct_head_desc as description, a.ACCT_HEAD_FOR as type, s.sub_group_acct_name as subGroupAccountName, a.ACCT_CURRENCY currencyCode, a.SERVICE_TYPE serviceType,a.comp_code as companyName,cm.short_name as companyName1,"
	+ "  a.ACCT_HEAD_STATUS acctHeadStatus ,emc.emp_name as createdBy , emm.emp_name as modifiedBy ,"
	+" to_char(a.CREATED_DT,'dd/MM/yyyy')  as createdDate,"
	   + " to_char(a.MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate,(select distinct am.is_mandatory  from   account_head_master a   "
	                                                +"    left join account_attribute_mapping  am on am.  account_code = a.   acct_head_code   "
	                                                +"    where am.  account_code  = ? limit 1) isMandatory,pl_groupname as subGroupCode ,gucoa"
	+ " from account_head_master a"
	+ " left join SUB_GROUP_ACCT_MASTER s on s.sub_group_acct_code = a.subgroup_acct_code"
	+" left join employee_master emc on emc.emp_id = a.created_by"
	+ " left  join employee_master emm on emm.emp_id = a.MODIFIED_BY "
	+ " left join company_master cm on cm.company_code = a.comp_code "
	+"  where a.acct_head_code =  ?";


	public static String sDeleteSubGroupAccount = " delete from account_head_master where acct_head_code = ? ";

	public static String GETACCOUNTATTRIBUTEMAPPING = "select ATTRIBUTE_NAME as attributeName from ACCOUNT_ATTRIBUTE_MAPPING where ACCOUNT_CODE =?";

	public static String sDeleteAccountAttributeMapping = "DELETE from ACCOUNT_ATTRIBUTE_MAPPING where ACCOUNT_CODE =?";

	public static String AUTOGENERATE_OF_ACCT_HEAD_CODE = "select max(acct_head_code) as acct_code from account_head_master where SUBGROUP_ACCT_CODE = ?";
	
	public static String CHECK_ACC_HEAD_NAME = "select count(acct_head_name) from account_head_master where acct_head_name = ?";
}
