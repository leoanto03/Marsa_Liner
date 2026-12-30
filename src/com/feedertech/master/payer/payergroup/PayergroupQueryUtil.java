package com.feedertech.master.payer.payergroup;

public class PayergroupQueryUtil {

	public static String sAddCustomerGroup = "INSERT INTO PAYER_GROUP_MASTER (PAYER_GROUP_NAME,countryname)VALUES(?,?) returning PAYER_GROUP_ID";
	
	public static String SELECT_GROUP_NAME = "select PAYER_GROUP_NAME from payer_group_master  where payer_GROUP_ID=?";

	public static String sViewCustomerDetails = "SELECT payer_code customercode,concat(payer_code||' - '||acct_head_code||' - '||payer_name) customername  from payer_MASTER  order by payer_code ASC";

	public static String sViewCustomerList = " SELECT PAYER_GROUP_ID,PAYER_GROUP_NAME,country_name countryname,(select string_agg(distinct payer_code||' - '||acct_head_code||' - '||payer_name,' <br> ') customername from payer_master left join payer_GROUP_DETAIL_MASTER using(payer_code)  where payer_group_id=a.payer_group_id) " + 
			"	 from payer_group_master a left join country_master on country_id=countryname order by PAYER_GROUP_NAME asc ";
			//"SELECT PAYER_GROUP_ID,PAYER_GROUP_NAME from payer_group_master order by PAYER_GROUP_ID DESC";

	public static String DELETE_CUSTOMER_GROUP = "DELETE  FROM PAYER_GROUP_MASTER WHERE PAYER_GROUP_ID = ?";
	public static String DELETE_CUSTOMER_GROUP_DETAIL = "DELETE  FROM payer_GROUP_DETAIL_MASTER WHERE payer_GROUP_ID =?";

	public static String sDeleteCustomerGroupDetail = "DELETE  FROM payer_GROUP_DETAIL_MASTER WHERE payer_GROUP_ID =? and payer_CODE=?";

	public static String sAddCustomerGroupDetail = "INSERT INTO PAYER_GROUP_DETAIL_MASTER (PAYER_GROUP_ID,PAYER_CODE)VALUES(:customergroupid,:customercode)";

	public static String sEditCustomerGroup = "select payer_GROUP_ID customergroupid,payer_GROUP_NAME customergroupname,countryName  FROM payer_GROUP_MASTER where payer_GROUP_ID =?";

	public static String sUpdateCustomerGroup = "UPDATE payer_GROUP_MASTER SET  payer_GROUP_NAME=:customergroupname,countryName=:countryname WHERE payer_GROUP_ID=:customergroupid";

	public static String sUpdateCustomerGroupDetail = "UPDATE payer_GROUP_DETAIL_MASTER SET  payer_CODE=:customercode WHERE payer_GROUP_ID=:customergroupid";

	public static String sEditCustomerGroupDetail = "select payer_code customercode from payer_group_detail_master where payer_GROUP_ID=?";

	public static String sCheckCustomerGroupID = "SELECT count(*) FROM payer_GROUP_DETAIL_MASTER WHERE payer_GROUP_ID =? and payer_code=?";

	public static String sCheccustomergroupname = "select count(*) from payer_GROUP_MASTER where payer_GROUP_NAME=?";

	public static String sCheccustomergroupnameUpdate = "select count(*) from payer_GROUP_MASTER where payer_GROUP_NAME=? AND payer_GROUP_ID!=?";

	public static String sCheckCustomerGroupID1 = "SELECT count(*) FROM payer_GROUP_DETAIL_MASTER WHERE payer_GROUP_ID =?  ";
	
	public static String sDeleteCustomerGroupDetail1 = "DELETE  FROM payer_GROUP_DETAIL_MASTER WHERE payer_GROUP_ID =?  ";
}
