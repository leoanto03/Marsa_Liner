package com.feedertech.finance.asset.managelocation;

public class ManageLocationQueryUtil {

	public static String get_ManageStores_List = "select location_name as manageName,location_id as locationId,address_name as address,state_name as state,country_name as country,city_name as city,pin_code as zipCode,location.is_active as isActive ,def_table.value as locationType,employee.emp_name as locationIncharge from store_location location left join def_table on def_table.def_table_id=location.location_type left join employee_master employee on employee.emp_id=location.location_incharge where type = 'LO' order by location_id desc";

	public static String add_ManageStoresaddress_Data = "INSERT INTO address ( city_id,street,created_by,created_date) values(?,?,?,now()) RETURNING address_id";

	public static String add_ManageStores_Data = "INSERT INTO store_location(location_name,parent_location_id,location_type,location_incharge,location_activity,is_scrap_location,is_stock_location,is_active,created_by,created_date,type,is_parent_address,address_name,state_name,city_name,country_name,pin_code) values(?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?)";

	public static final String getEditList = " select location_id as locationId, location_name as manageName, coalesce(parent_location_id,0) as pid,address_name as address,state_name as state,city_name as city,pin_code as zipCode,country_name as country,location_type as lid, location_incharge as empId, location_activity as locationActivity, is_scrap_location as scrapLocation, is_active as isActive, location_incharge as locationIncharge, is_parent_address as isParentAddress from store_location where location_id=?";

	public static String update_ManageStores_Data = "UPDATE store_location SET location_name=?,parent_location_id=?,location_type=?,location_incharge=?,location_activity=?,is_scrap_location=?,is_active=?,modified_by=?,modified_date=?,is_parent_address=?,address_name=?,state_name=?,city_name=?,country_name=?,pin_code=? WHERE location_id= ?";

	public static final String delete_ManageStoresaddress_data = "DELETE FROM address WHERE address_id = ? ";

	public static final String delete_ManageStores_data = "DELETE FROM store_location WHERE location_id = ?";

	public static final String sCheckLocationName = "SELECT count(*) FROM store_location WHERE LOWER(location_name)=LOWER(?) and type='LO'";

	public static final String getParentIdEdit = "WITH RECURSIVE q AS (SELECT location_id ,cast(location_name as varchar(255)) as path FROM store_location WHERE parent_location_id is null UNION ALL SELECT ic.location_id,cast( q.path ||' / ' || cast(ic.location_name as varchar(255)) as  varchar(255)) FROM store_location ic JOIN q ON  ic.parent_location_id =  q.location_id ) SELECT location_id as pid,path as parentLocation  FROM q where location_id=?";

	public static final String update_ManageStoresaddress_Data = "update address set city_id=?,street=?,modified_by=?,modified_date = now() where address_id = ? RETURNING address_id";

	public static final String getEditAddressList = "select ad.city_id as cityId,ad.street as address,c.city_name as city from address ad left join city c on c.city_id = ad.city_id where ad.address_id =?";

	public static final String get_ParentLocation = "WITH RECURSIVE q AS (SELECT location_id ,cast(location_name as varchar(255)) as path FROM store_location WHERE parent_location_id is null UNION ALL SELECT ic.location_id,cast( q.path ||' / ' || cast(ic.location_name as varchar(255)) as  varchar(255)) FROM store_location ic JOIN q ON  ic.parent_location_id =  q.location_id where ic.type='LO') SELECT location_id as id,path as text FROM q";

	public static final String get_LocationType = "select def_table_id as id,value as text from def_table where form_field_id=45";

	public static final String get_LocationInCharge = "select emp_name as locationIncharge,emp_id as empId from employee_master";

	public static final String getState = "select state.state_name as state,pincode as zipCode from city left join state on state.state_code=city.state_code where city_id= ?";

	public static final String getCity = "select city_name as city,city_id as cityId from city";

	public static final String getCountry = "select c.pincode as zipCode,s.state_name as state,co.country_name as country from city c left join state s on s.state_code = c.state_code left join country_master co on co.country_name = s.country_code where c.city_id=? group by zipCode,state,country";

	public static final String getCityedit = "select a.city_id cityId,a.address_id as addressId ,c.city_name city from address a,city c where a.city_id=c.city_id and  a.address_id= ?";

	public static final String getParentAddress = " select address_name as address,state_name as state,city_name as city,pin_code as zipCode,country_name as country from store_location lo  where lo.location_id =? group by address,city,zipCode,state,country";

	public static final String deletePurchaseRequsitionSource = "delete from purchase_requisition where source_location = ?";

	public static final String deletePurchaseRequsitionDestination = "delete from purchase_requisition where source_location = ?";

	public static final String getAddressId = "select address_id from store_location where location_id=?";

	public static final String getAssetLocationList = "WITH RECURSIVE q AS (SELECT location_id ,cast(location_name as varchar(255)) as path FROM store_location WHERE parent_location_id is null  and type='LO' and is_active=true  UNION ALL SELECT ic.location_id,cast( q.path ||' / ' || cast(ic.location_name as varchar(255)) as  varchar(255)) FROM store_location ic JOIN q  ON  ic.parent_location_id =  q.location_id  where type='LO' ) SELECT location_id as locationId,path as manageName  FROM q order by manageName";
}
