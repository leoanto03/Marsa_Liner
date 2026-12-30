package com.feedertech.finance.controlscreen.subgroupaccount;

public class SubGroupAccountQueryUtil {

	

	public static String sInsertSGAccountAttributeMapping = " Insert into SG_ACCOUNT_ATTRIBUTE_MAPPING (SUB_GROUP_ACCOUNT,ATTRIBUTE_NAME) values(?,?) ";

	public static String sGetSGAccountAttributeMapping = " select ATTRIBUTE_NAME as attributeName from SG_ACCOUNT_ATTRIBUTE_MAPPING where SUB_GROUP_ACCOUNT=?";

	public static String sDeleteSGAccountAttributeMapping = " DELETE from SG_ACCOUNT_ATTRIBUTE_MAPPING where SUB_GROUP_ACCOUNT=?";

	public static String grpHeadDrpDwn = "select group_head_code as id,group_head_name as text from  group_head_master";

	public static String sAddSubGroup = "INSERT INTO SUB_GROUP_ACCT_MASTER (SUB_GROUP_ACCT_CODE, SUB_GROUP_ACCT_NAME, GROUP_HEAD_CODE, SUB_GROUP_ACCT_DESC, CREATED_BY, CREATED_DT, TYPE) VALUES(:subGroupCode,:subGroupName,:grpHeadCode,:subGroupDesc,:createdBy,now(),:sgType)";

	public static String sGetSubGroup = "SELECT SUB_GROUP_ACCT_CODE subGroupCode, SUB_GROUP_ACCT_NAME subGroupName, GROUP_HEAD_CODE groupHeadCode, SUB_GROUP_ACCT_DESC subGroupDesc FROM SUB_GROUP_ACCT_MASTER order by subGroupCode desc";

	public static String sGetSubGroups = "SELECT SUB_GROUP_ACCT_CODE subGroupCode, SUB_GROUP_ACCT_NAME subGroupName, GROUP_HEAD_CODE grpHeadCode, SUB_GROUP_ACCT_DESC subGroupDesc FROM SUB_GROUP_ACCT_MASTER where SUB_GROUP_ACCT_CODE = ?";

	public static String sUpdateSubGroup = "UPDATE SUB_GROUP_ACCT_MASTER SET SUB_GROUP_ACCT_NAME=:subGroupName, GROUP_HEAD_CODE=:groupHeadCode, SUB_GROUP_ACCT_DESC=:subGroupDesc, MODIFIED_BY=:modifiedBy, MODIFIED_DT=now(), TYPE=:sgType WHERE SUB_GROUP_ACCT_CODE=:subGroupCode";

	public static String sDeleteSubGroup = "DELETE  FROM SUB_GROUP_ACCT_MASTER WHERE SUB_GROUP_ACCT_CODE=?";

	public static String sGetSubGroupCode = "SELECT CASE WHEN COALESCE(max(to_number(SUB_GROUP_ACCT_CODE)), 0)" + " >= ? and COALESCE(max(to_number(SUB_GROUP_ACCT_CODE)), 0) < ?+1000 THEN COALESCE(max(to_number(SUB_GROUP_ACCT_CODE)), " + "0)+1 else ? END as SUB_GROUP_ACCT_CODE FROM SUB_GROUP_ACCT_MASTER WHERE GROUP_HEAD_CODE = ?";

	public static String sGetSubGroupAcctEdit = "SELECT SUB_GROUP_ACCT_CODE subGroupCode, SUB_GROUP_ACCT_NAME subGroupName, SUB_GROUP_ACCT_MASTER.GROUP_HEAD_CODE groupHeadCode,group_head_name groupHeadName, SUB_GROUP_ACCT_DESC subGroupDesc, TYPE sgType FROM SUB_GROUP_ACCT_MASTER inner join group_head_master gm on gm.group_head_code = SUB_GROUP_ACCT_MASTER.GROUP_HEAD_CODE where SUB_GROUP_ACCT_CODE=?";

	public static final String GET_SUB_GROUP_CODE = "SELECT CASE WHEN MAX(SUB_GROUP_ACCT_CODE) IS NULL THEN ? ELSE rpad(MAX(SUB_GROUP_ACCT_CODE),1) || "+  
			"lpad(cast(cast((SUBSTRING(MAX(SUB_GROUP_ACCT_CODE),3)) as int)+1 as text),3,'0') END FROM SUB_GROUP_ACCT_MASTER WHERE GROUP_HEAD_CODE = ? ";
	
	
	public static String sGetaccountcode= "select subgroup_acct_code from account_head_master where acct_head_code =?";
}
