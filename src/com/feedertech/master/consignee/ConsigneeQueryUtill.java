package com.feedertech.master.consignee;

public class ConsigneeQueryUtill {

	public static String sGetConsigneeValues = "SELECT consignee_id as conId, consignee_name as conName, consignee_detail as consigneedetail , ACTIVE_FLAG as isActive from consignee order by consignee_id desc";

	public static String sAddConsignee = "insert into consignee (consignee_id, consignee_name , consignee_detail, ACTIVE_FLAG  )  values (?,?,?,? )";

	public static String getConsigneeIdAutoIncrement = "SELECT CASE WHEN MAX(consignee_id) IS NULL  THEN 'C001' ELSE "
			+ " rpad(MAX(consignee_id),1,'C')||"
			 +" lpad(cast(cast((SUBSTRING(MAX(consignee_id),3)) as int)+1   as text),3,'0') END FROM consignee";

	public static String sDeleteConsigneeDetail = " delete from consignee where consignee_id = ? ";
	
	public static String sGetConsigneeValuesold = "SELECT consignee_id as conId, consignee_name as conName, consignee_detail as consigneedetail from consignee where consignee_id = ? order by consignee_id desc";


	public static String sUpdateconsignee = "update consignee set consignee_name = ? ,consignee_detail = ? ,ACTIVE_FLAG =? where consignee_id = ?";
}
