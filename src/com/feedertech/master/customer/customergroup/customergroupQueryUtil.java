package com.feedertech.master.customer.customergroup;

public class customergroupQueryUtil {

	public static String sAddCustomerGroup = "INSERT INTO CUSTOMER_GROUP_MASTER (CUSTOMER_GROUP_NAME)VALUES(?) returning CUSTOMER_GROUP_ID";
	
	public static String sAddSectorGroup = "INSERT INTO sector_group_master (sector_group_name,created_by,created_dt)VALUES(?,?,now()) returning sector_group_id";

	
	public static String SELECT_GROUP_NAME = "select CUSTOMER_GROUP_NAME from customer_group_master  where customer_GROUP_ID=?";
	
	public static String SELECT_sector_NAME = "select sector_group_name as CUSTOMER_GROUP_NAME from sector_group_master  where sector_group_id=?";

	
	public static String SELECT_SECTOR_NAME = "select sector_group_name as CUSTOMER_GROUP_NAME from sector_group_master  where sector_GROUP_ID=?";


	public static String sViewCustomerDetails = "SELECT MLO_CODE customercode,MLO_NAME customername  from MLO_MASTER where mlo_active='Y' order by MLO_CODE ASC";
	
	public static String sViewSectorDetails = "select sector_code,sector_code from sector_master where sector_active='Y' and sector_code not in (select sector_code from sector_group_detail_master)  union all select 'ALL' as sector_code,'ALL' as sector_code";


	public static String sViewCustomerDetailsView = " SELECT MLO_CODE customercode,MLO_NAME customername  from MLO_MASTER where MLO_CODE in (select customer_code from customer_group_detail_master where customer_group_id=?) order by MLO_CODE ASC ";

	
	public static String sViewSectorDetailsView = " select sector_code as customercode,sector_code as customername from sector_group_detail_master where sector_group_id=? order by sector_code ASC ";

	
	public static String sViewCustomerList = "SELECT CUSTOMER_GROUP_ID,CUSTOMER_GROUP_NAME from customer_group_master order by CUSTOMER_GROUP_ID DESC";
	
	//public static String sViewSectorList = "select distinct ps.pl_groupname as CUSTOMER_GROUP_NAME,sector_group_id as CUSTOMER_GROUP_ID from sector_group_master sg inner join profit_loss_vsl_servise_gfs_group_names ps on ps.subgroup_acct_name=sg.sector_group_name  where null_or_empty(ps.pl_groupname)=false";
	public static String sViewSectorList = "select  sector_group_name as CUSTOMER_GROUP_NAME,sector_group_id as CUSTOMER_GROUP_ID from sector_group_master";
	public static String sViewSectorListedit =  "select sector_code,sector_code from sector_master where sector_active='Y'  union all select 'ALL' as sector_code,'ALL' as sector_code";

	public static String sViewGroupList  = "select distinct subgroup_acct_name as id,pl_groupname as text from profit_loss_vsl_servise_gfs_group_names where null_or_empty(pl_groupname)=false order by subgroup_acct_name";

	public static String DELETE_CUSTOMER_GROUP = "DELETE  FROM CUSTOMER_GROUP_MASTER WHERE CUSTOMER_GROUP_ID = ?";
	public static String DELETE_CUSTOMER_GROUP_DETAIL = "DELETE  FROM CUSTOMER_GROUP_DETAIL_MASTER WHERE CUSTOMER_GROUP_ID =?";
	
	public static String sector_group_master = "DELETE  FROM sector_group_master WHERE sector_group_id = ?";
	public static String sector_group_detail_master = "DELETE  FROM sector_group_detail_master WHERE sector_group_id =?";

	public static String sDeleteCustomerGroupDetail = "DELETE  FROM CUSTOMER_GROUP_DETAIL_MASTER WHERE CUSTOMER_GROUP_ID =? and CUSTOMER_CODE=?";

	public static String sAddCustomerGroupDetail = "INSERT INTO CUSTOMER_GROUP_DETAIL_MASTER (CUSTOMER_GROUP_ID,CUSTOMER_CODE)VALUES(:customergroupid,:customercode)";

	public static String sAddSectorGroupDetail = "INSERT INTO sector_group_detail_master (sector_group_id,sector_code)VALUES(:customergroupid,:customercode)";
	
	public static String sEditCustomerGroup = "select CUSTOMER_GROUP_ID customergroupid,CUSTOMER_GROUP_NAME customergroupname  FROM CUSTOMER_GROUP_MASTER where CUSTOMER_GROUP_ID =?";

	public static String sEditSectorGroup = "select sector_group_id customergroupid,sector_group_name customergroupname  FROM sector_group_master where sector_group_id =?";
	
	public static String sUpdateCustomerGroup = "UPDATE CUSTOMER_GROUP_MASTER SET  CUSTOMER_GROUP_NAME=:customergroupname WHERE CUSTOMER_GROUP_ID=:customergroupid";
	
	public static String sUpdatesectorGroup = "UPDATE sector_group_master SET  sector_group_name=:customergroupname,modified_by=:userid,modified_dt=now() WHERE sector_group_id=:customergroupid";


	public static String sUpdateCustomerGroupDetail = "UPDATE CUSTOMER_GROUP_DETAIL_MASTER SET  CUSTOMER_CODE=:customercode WHERE CUSTOMER_GROUP_ID=:customergroupid";

	public static String sEditCustomerGroupDetail = "select customer_code customercode from customer_group_detail_master where CUSTOMER_GROUP_ID=?";
	
	public static String sEditsectorGroupDetail = "select sector_code as id,sector_code as customername from sector_group_detail_master where sector_group_id=?";
	
	public static String sEditsectorGroupDetail1 = "select sector_code as id,sector_code as customername from sector_master where sector_active='Y' and sector_code not in (select DISTINCT sector_code from sector_group_detail_master)  ORDER BY  sector_code";



	public static String sCheckCustomerGroupID = "SELECT count(*) FROM CUSTOMER_GROUP_DETAIL_MASTER WHERE CUSTOMER_GROUP_ID =? and customer_code=?";

	public static String sChecsectorgroupname = "select count(*) from sector_group_master where sector_group_name=?";
	
	public static String sCheccustomergroupname = "select count(*) from CUSTOMER_GROUP_MASTER where CUSTOMER_GROUP_NAME=?";


	public static String sCheccustomergroupnameUpdate = "select count(*) from CUSTOMER_GROUP_MASTER where CUSTOMER_GROUP_NAME=? AND CUSTOMER_GROUP_ID!=?";
	
	public static String sChecsectorgroupnameUpdate = "select count(*) from sector_group_master where sector_group_name=? AND sector_group_id=?";


	public static String sCheckCustomerGroupID1 = "SELECT count(*) FROM CUSTOMER_GROUP_DETAIL_MASTER WHERE CUSTOMER_GROUP_ID =?  ";
	
	public static String sChecksectorGroupID1 = "SELECT count(*) FROM sector_group_detail_master WHERE sector_group_id =?  ";

	
	public static String sDeleteCustomerGroupDetail1 = "DELETE  FROM CUSTOMER_GROUP_DETAIL_MASTER WHERE CUSTOMER_GROUP_ID =?  ";
}
