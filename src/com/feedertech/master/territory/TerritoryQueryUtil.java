package com.feedertech.master.territory;

public class TerritoryQueryUtil {

	public static final String INSERT = "insert into territory  (territory_code,region,description,territory_head,territory_person,country_code,location, created_by,created_dt,location_category,is_active) values (?,?,?,?,?,?,?,?,now(),?,TRUE)";
	public static final String LIST = " select territory_code as territoryCode,concat(reg_code,'-',reg_name) as region,description as description,concat(em.emp_id,'-',em.emp_name) as territoryHead,concat(em1.emp_id,'-',em1.emp_name) as territoryPerson from   territory ty  left join  region re on re.reg_code = region left join employee_master em on em.emp_id = territory_head left join employee_master em1 on em1.emp_id = territory_person ";
	public static final String EDIT = "select territory_code as territoryCode,region as region,description as description,territory_head as territoryHead,territory_person as territoryPerson ,country_code as country, location as location, "
			+ " emc.user_name as created_by,a.created_dt as created_date , emm.user_name as modified_by , a.modified_dt as modified_date, a.location_category as locationCategory from  territory a "
			+ " left join user_master emc on emc.user_id = a.CREATED_BY left join user_master emm on emm.user_id = a.MODIFIED_BY where  territory_code =?";
	public static final String DELETE = "delete from territory where territory_code =? ";
	public static final String UPDATE = " update territory set region =? ,description=?,territory_head=?,territory_person=?,country_code=?, location = ? ,modified_by=?,modified_dt =now(),location_category=? where territory_code=? ";
	public static final String UPDATE_SALES_PRESON = "update territory  set territory_person = ?,modified_by=?,modified_dt =now()  where territory_code=?";
	public static final String UPDATE_SALES_PRESON_CUSTOMER = " update customer_master  set sales_person=? , terr_code = ? where cust_code=? ";
	public static final String GET_TERRITORY_LIST = " select territory_code as territoryCode,territory_code as territoryCode from territory  where territory_head =? ";
	
	public static final String GET_TERRITORYHEAD_LIST = " with t as(select distinct upper(concat(user_id,'-',user_name )) as headName ,territory_head as headCode ,country_code,user_id from territory    left join user_master um on um.user_id = territory_head  where region = ? order by country_code,user_id) select * from t where headCode not in( select territory_head from territory where is_active=false) ";
	
	public static final String GET_TERRITORYSALES_LIST = " select upper(concat(user_id,'-',user_name)) as salesName ,territory_person as salesCode, location as locationCode from territory     left join user_master um on um.user_id = territory_person   where territory_code =?";
	public static final String GET_CUSTOMER_LIST = "select upper(concat(cust_code,'-',cust_name)) as customerName,upper(cust_code) as customerCode,mode_of_contact as contact,sh.customer_type as category,to_char(salescall_obj_date,'dd/mm/yyyy')  from customer_master left join salescall_hdr sh on sh.lead_customer = cust_name  left join salescall_dtl_obj sdo on sdo.salescall_hdr_auto_id = sh.salescall_hdr_auto_id "
			+ " left join sales_plan_hdr sph on sph.customer_id = cust_name left join sales_plan_dtl spd on spd.sales_plan = sph.sales_code where sales_person = ? order by cust_name ";

	// "select upper(concat(cust_code,'-',cust_name)) as
	// customerName,upper(cust_code) as customerCode,category as category from
	// customer_master where sales_person = ? order by cust_name";
	public static final String COUNT_TERRITORY = "select count(*) from territory where territory_code = ? and is_active=true";
	
	public static final String COUNT_TERRITORY_SALES_PERSON = "select count(*) from territory where territory_person = ? and region=? and country_code=?";

	
	public static final String GET_COUNTRY_LIST = " select country_id as id,country_name as text from country_master where is_active=true ";
	public static final String GET_COUNTRY_LIST_REGION = "select country_id as id,country_name as text from country_master where region_code =?";
	public static final String GET_CUSTOMER_MEETING_DETAILS = "select objective as objective ,to_char(next_call_date,'dd/mm/yyyy') as nextCall from salescall_dtl_obj sdo left join salescall_hdr sh on sh.salescall_hdr_id = sdo.salescall_hdr_id where lead_customer = (select cust_name from customer_master where cust_code =? )";
	public static final String CHECK_SALES_PERSON = " select count(*) from  territory  where territory_head  =? ";
	
	
	public static final String GET_TERRITORYHEAD_LIST_2 = "with t as (select distinct upper(concat(user_id,'-',user_name )) as headName ,territory_head as headCode ,country_code,user_id from territory "
			+ "	left join user_master um on um.user_id = territory_head  where country_code = ? and region = ? and is_active=true order by country_code,user_id ) "
			+ " select * from t where headCode not in( select territory_head from territory where is_active=false) ";
	
	
	
	public static  final String GET_TERRITORYCODE_HEAD_LIST ="select distinct upper(concat(user_id,'-',user_name )) as headName ,territory_head as headCode ,country_code,user_id from territory left join user_master um on um.user_id = territory_head  where territory_code = ? order by country_code,user_id";

	public static String GET_CUSTOMER_LIST(String salesPerson, String year, String month, String country, String type,String location) {
		// TODO Auto-generated method stub
		String query="";
		
		if(type==null) {
		 query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, " + 
		 		"	coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, " + 
		 		"	coalesce(teusout,0) as teusout, coalesce(vard20,0) as vard20, coalesce(vard40,0) as vard40, coalesce(varr40,0) as varr40, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_teriview('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+country+"','"+location+"') order by customername";
		}else {
			query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, " + 
			 		"	coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, " + 
			 		"	coalesce(teusout,0) as teusout, coalesce(vard20,0) as vard20, coalesce(vard40,0) as vard40, coalesce(varr40,0) as varr40, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_teriview('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+country+"','"+location+"') order by customername";
		}
		//System.out.println("Customer List " + query);
		return query;
	}
	
	public static String GET_CUSTOMER_INACTIVE_LIST(String salesPerson, String year, String month, String country, String type) {
		// TODO Auto-generated method stub
		String query="";
		if(type==null) {
		 query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, " + 
		 		"	coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, " + 
		 		"	coalesce(teusout,0) as teusout, coalesce(vard20,0) as vard20, coalesce(vard40,0) as vard40, coalesce(varr40,0) as varr40, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_teriview_inactivecust('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+country+"') order by customername";
		}else {
			query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, " + 
			 		"	coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, " + 
			 		"	coalesce(teusout,0) as teusout, coalesce(vard20,0) as vard20, coalesce(vard40,0) as vard40, coalesce(varr40,0) as varr40, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_teriview_inactivecust('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+country+"') order by customername";
		}
		//System.out.println("Customer List " + query);
		return query;
	}
	
	public static String GET_CUSTOMER_LIST_ACTCUS(String salesPerson, String year, String month,String territoryCode, String country, String type) {
		// TODO Auto-generated method stub
		String query="";
		if(type==null) {
		 query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, " + 
		 		"	coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, " + 
		 		"	coalesce(teusout,0) as teusout, coalesce(vard20,0) as vard20, coalesce(vard40,0) as vard40, coalesce(varr40,0) as varr40, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_teriview_week_act_customers('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+territoryCode +"','"+country+"') order by customername";
		}else {
			query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, " + 
			 		"	coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, " + 
			 		"	coalesce(teusout,0) as teusout, coalesce(vard20,0) as vard20, coalesce(vard40,0) as vard40, coalesce(varr40,0) as varr40, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_teriview_week_act_customers('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+territoryCode +"','"+country+"') order by customername";
		}
		//System.out.println("Customer List " + query);
		return query;
	}
	
	public static String GET_CUSTOMER_LIST_ACTCUS_INACTIVECUST(String salesPerson, String year, String month,String territoryCode, String country, String type) {
		// TODO Auto-generated method stub
		String query="";
		if(type==null) {
		 query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, " + 
		 		"	coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, " + 
		 		"	coalesce(teusout,0) as teusout, coalesce(vard20,0) as vard20, coalesce(vard40,0) as vard40, coalesce(varr40,0) as varr40, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_teriview_week_act_customers_inactive('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+territoryCode +"','"+country+"') order by customername";
		}else {
			query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, " + 
			 		"	coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, " + 
			 		"	coalesce(teusout,0) as teusout, coalesce(vard20,0) as vard20, coalesce(vard40,0) as vard40, coalesce(varr40,0) as varr40, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_teriview_week_act_customers_inactive('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+territoryCode +"','"+country+"') order by customername";
		}
		//System.out.println("Customer List " + query);
		return query;
	}
	
	public static String GET_CUSTOMER_LIST_EXCEL(String salesPerson, String year, String month, String country, String type) {
		// TODO Auto-generated method stub
		String query="";
		if(type==null) {
		 query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, "
		 		+ " coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, "
		 		+ " coalesce(teusout,0) as teusout, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_teriview_excel('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+country+"') order by customername";
		}else {
			 query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, "
				 		+ " coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, "
				 		+ " coalesce(teusout,0) as teusout, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_teriview_excel('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+country+"') order by customername";
		}
		//System.out.println("Customer List " + query);
		return query;
	}
	
	public static String GET_CUSTOMER_LIST_EXCEL_INACTIVE_CUST(String salesPerson, String year, String month, String country, String type) {
		// TODO Auto-generated method stub
		String query="";
		if(type==null) {
		 query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, "
		 		+ " coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, "
		 		+ " coalesce(teusout,0) as teusout, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_teriview_excel_inactive_cust('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+country+"') order by customername";
		}else {
			 query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, "
				 		+ " coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, "
				 		+ " coalesce(teusout,0) as teusout, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_teriview_excel_inactive_cust('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+country+"') order by customername";
		}
		//System.out.println("Customer List " + query);
		return query;
	}
	
	
	public static String GET_CUSTOMER_LIST_EXCEL_ACT_WEEK(String salesPerson, String year, String month,String terrcode, String country, String type) {
		// TODO Auto-generated method stub
		String query="";
		if(type==null) {
		 query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, "
		 		+ " coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, "
		 		+ " coalesce(teusout,0) as teusout, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_week_cus_export('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+terrcode+"','"+country+"') order by customername";
		}else {
			 query = "select customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, "
				 		+ " coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, coalesce(reeferout, 0) as reeferout, "
				 		+ " coalesce(teusout,0) as teusout, coalesce(varteus,0) as varteus from vw_get_territory_new_backlist_week_cus_export('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+terrcode+"','"+country+"') order by customername";
		}
		//System.out.println("Customer List " + query);
		return query;
	}

	public static String LIST(TerritoryBean bean) {
		String query="";
		if(bean.getIsActive()) {
			 query = "select * from vw_get_territorylist_new_inactive('" + bean.getRegion() + "','" + bean.getCountry() + "','"
					+ bean.getTerritoryCode() + "','" + bean.getLocation() + "'   )";
			
		}else {
		
		 query = "select * from vw_get_territorylist_new('" + bean.getRegion() + "','" + bean.getCountry() + "','"
				+ bean.getTerritoryCode() + "','" + bean.getLocation() + "'   )";
		}
		
		System.out.println(query);
		return query;
	}
	
	public static String 
	LIST1(TerritoryBean bean, String salesHead) {

		String query = "select * from vw_get_territorylist_new('" + bean.getRegion() + "','" + bean.getCountry() + "','"
				+ bean.getTerritoryCode() + "','" + bean.getLocation()+ "' )" + salesHead;
		//System.out.println(query);
		return query;
	}

	public static String GET_SALES_PERSON() {

		String salesHeadQuery = "select * from vw_get_territory_salespersonlist()";
		return salesHeadQuery;
	}

	public static String GET_PORT_LIST(String country, String wherecond) {
		String query = "select * from portlist_for_country('" + country + "')  "+wherecond+"";
		//System.out.println(query);
		return query;
	}


	public static String GET_CUSTOMER_LIST_SALESPERSONWISE = "select concat(cust_code,'-',cust_name) as customerName,cust_code as customerCode,sales_person,active as activeFlag from territory   left outer join customer_master on territory_code =  terr_code and territory_person = sales_person where sales_person =? order by customer_master.active desc ";
	
	
	public static String CHECK_SALESPERSON = "  select  count(*) from territory where territory_person = ?  and is_active=true ";
	
	
	public static String UPDATE_SALEPERS = "UPDATE CUSTOMER_MASTER SET SALES_PERSON = ?   WHERE TERR_CODE = ?  ";
	
	
	public final static String CHECK_REGION_HEAD2 = "select   COUNT (*)  from region inner join user_master on user_ref_id_emp  =  regional_head where user_id in (select territory_head from territory where territory_head = ?)";

	
	public  final static String CHECK_REGION_HEAD = "select   COUNT (*)  from region inner join user_master on user_ref_id_emp  =  regional_head where user_id = ?";

	
	public static final String GET_TERRI_CODE = "select territory_code from territory where territory_person = ? and location=? and is_active=true";
	
	public static final String GET_LOCATION_CODE = "select location from territory where territory_code = ? and is_active=true";

	public static final String CHECK_TERRITORY_CODE = "select count(*) from territory where territory_person = ?";
	
	public static final String GET_CNTRY = "select country_code from territory  where  territory_code = ?";
	
	public static final String GET_LOCATION ="select location from territory  where  territory_code = ?";
	
	public static final String GET_TERRI_CODE_LIST = " Select territory_code as territoryCode,  territory_code as territoryCode from territory where location ~* ? and is_active=true order by territory_code";
	
	public static final String GET_TERRI_CODE_LIST_AC = " Select territory_code as territoryCode,  territory_code as territoryCode from territory where location = ? and location in (with t as ( select unnest(string_to_array(a.port, ',')) port  from agent_master a where agent_code in (select unnest(string_to_array(vendor_name, ',')) " 
	+ " from user_master where user_id = ?)) select distinct portisocode from t  left outer join port_master on portisocode = port where null_or_empty(portisocode) = 'f' and porttype = 'Port' and isactive = 'Y' ) and is_active=true order by territory_code";

	public static final String GET_LOCSALES_LIST = "select * from vw_get_territory_salesperson_location(?)";
	
	public static final String GET_CNTRY_LOC = "select country_code from territory  where  location = ? limit 1";
	
	public static final String GET_LOC_TERR_HEAD = "select distinct on (location) location as locationCode from territory where  territory_head =? ";
	
	public static final String GET_LOC_TERR_HEAD_AC = "select distinct on (location) location as locationCode from territory where  territory_head =? "
			+ " and location in (with t as ( select unnest(string_to_array(a.port, ',')) port  from agent_master a where agent_code in (select unnest(string_to_array(vendor_name, ',')) " 
			+" from user_master where user_id = ?)) select distinct portisocode from t  left outer join port_master on portisocode = port where null_or_empty(portisocode) = 'f' and porttype = 'Port' and isactive = 'Y' )";

	public static String GET_SALES_PERSON_OLD() {
		
		
		String qry = "select * from vw_get_territory_salespersonlist_new()";
	 
		
		return qry;
	}

	public static String GET_CUSTOMER_LIST_COUNTRY(String salesPerson, String year, String month, String country, String type) {


	String query = "select  customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40 , coalesce(reefer,0) as reefer, " + 
			" coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount,  " + 
			" coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, " + 
			" coalesce(reeferout,0) as reeferout, coalesce(teusout,0) as teusout, coalesce(vard20,0) as vard20, coalesce(vard40,0) as vard40, coalesce(varr40,0) as varr40, coalesce(varteus,0) as varteus  from vw_get_territory_new_backlist_teriview('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+country+"') order by customername";
		
	//System.out.println(query);
	
	return query;
	}
	
	public static String GET_CUSTOMER_LIST_COUNTRY_INACTIVE(String salesPerson, String year, String month, String country, String type) {


		String query = "select  customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40 , coalesce(reefer,0) as reefer, " + 
				" coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount,  " + 
				" coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, " + 
				" coalesce(reeferout,0) as reeferout, coalesce(teusout,0) as teusout, coalesce(vard20,0) as vard20, coalesce(vard40,0) as vard40, coalesce(varr40,0) as varr40, coalesce(varteus,0) as varteus  from vw_get_territory_new_backlist_teriview_inactivecust('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+country+"') order by customername";
			
		//System.out.println(query);
		
		return query;
		}

	public static String GET_CUSTOMER_LIST_REGION(String salesPerson, String year, String month, String region,
			String type) {
		String query = "select  customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  ,  " + 
				"	coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount,  " + 
				"	coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out,  " + 
				"	coalesce(reeferout,0) as reeferout, coalesce(teusout,0) as teusout,coalesce(vard20,0) as vard20,coalesce(vard40,0) as vard40,coalesce(varr40,0) as varr40,coalesce(varteus,0) as varteus  from vw_get_territory_new_backlist_teriview_region('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+region+"') order by customername";
		
		//System.out.println(query);
		
		return query;
	}
	
	public static String GET_CUSTOMER_LIST_REGION_INACTIVE(String salesPerson, String year, String month, String region,
			String type) {
		String query = "select  customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  ,  " + 
				"	coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount,  " + 
				"	coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out,  " + 
				"	coalesce(reeferout,0) as reeferout, coalesce(teusout,0) as teusout,coalesce(vard20,0) as vard20,coalesce(vard40,0) as vard40,coalesce(varr40,0) as varr40,coalesce(varteus,0) as varteus  from vw_get_territory_new_backlist_teriview_region_inactivecust('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+region+"') order by customername";
		
		//System.out.println(query);
		
		return query;
	}
	
	public static String GET_CUSTOMER_LIST_REGION_EXCEL(String salesPerson, String year, String month, String region,
			String type) {
		String query = "select  customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , "
				+ " coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, "
				+ " coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, "
				+ " coalesce(reeferout,0) as reeferout, coalesce(teusout,0) as teusout, "
				+ " varteus as varteus from vw_get_territory_new_backlist_teriview_region_excel('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+region+"') order by customername";
		
		//System.out.println(query);
		
		return query;
	}


	public static String GET_CUSTOMER_LIST_REGION_EXCEL_INACTIVE_CUST(String salesPerson, String year, String month, String region,
			String type) {
		String query = "select  customername , customercode , coalesce(dry20,0) as dry20 , coalesce(dry40,0) as dry40   , coalesce(reefer,0) as reefer  , "
				+ " coalesce(teus,0)  as teus , coalesce(blcount,0) as  blcount, "
				+ " coalesce(dry20out,0) as dry20out, coalesce(dry40out,0) as dry40out, "
				+ " coalesce(reeferout,0) as reeferout, coalesce(teusout,0) as teusout, "
				+ " varteus as varteus from vw_get_territory_new_backlist_teriview_region_excel_inactivecust('" + salesPerson + "','"+year+"','"+month+"','"+type+"','"+region+"') order by customername";
		
		//System.out.println(query);
		
		return query;
	}
	public static String GET_SALES_PERSON_EDIT() {

		String qry = "select * from vw_get_territory_salespersonlist_edit()";
	 
		
		return qry;
	}

	
	public static String GET_SALES_PERSON_COUNTRY(String country) {
		// TODO Auto-generated method stub
		String qry = "		SELECT e.emp_id as id,\r\n" + 
				"   concat(e.emp_id,'-', e.emp_name) AS text\r\n" + 
				"FROM \r\n" + 
				"    employee_master e\r\n" + 
				"    JOIN department_master de ON e.dept = de.dept_code\r\n" + 
				"WHERE \r\n" + 
				"    status='Y'\r\n" + 
				"ORDER BY \r\n" + 
				"    e.emp_name;";
		return qry;
	}
	
	
	public static String GET_SALES_PERSON_LOCATION(String locationid) {
		// TODO Auto-generated method stub
		String qry = "with t1 as ( " +
				"select user_id as id , concat(user_id,'-',user_name) as text, unnest(string_to_array(a.port, ',')) as portval from user_master a  where status='Y' " + 
				") " + 
				" select id, text from t1 where portval = '" + locationid + "' order by id";
		return qry;
	}

	public static String GET_SALES_PERSON_HEAD_COUNTRY(String country) {
		// TODO Auto-generated method stub
		String qry = "		SELECT e.emp_id as id,\r\n" + 
				"   concat(e.emp_id,'-', e.emp_name) AS text\r\n" + 
				"FROM \r\n" + 
				"    employee_master e\r\n" + 
				"    JOIN department_master de ON e.dept = de.dept_code\r\n" + 
				"WHERE \r\n" + 
				" status='Y'\r\n" + 
				"ORDER BY \r\n" + 
				"    e.emp_name; ";
		
		return qry;
	}

	public static String GET_SALES_PERSON_LOCATION(String region, String country, String location) {
		// TODO Auto-generated method stub
		String qry = "select distinct on (user_id) user_id as id,concat(user_id ,' - ',user_name) as text from user_master " + 
				"left join territory on territory_person = user_id " + 
				"where  (null_or_empty('" + region +  "') or region = '" + region + "') and " + 
				"	   (null_or_empty('" + country +  "') or country = '" + country + "') and  " + 
				"       status ='Y' order by user_id ";
		
		//System.out.println(qry);
		return qry;
	}

	public static String GET_LOCATION(String region, String country) {
		// TODO Auto-generated method stub
		
//		String query = " SELECT distinct portisocode as id,csl_portcode||' - '||portname as text  " + 
//				" FROM PORT_MASTER where porttype='Port' and country_code = '" + country + "' and region_code = '" + region + "' and isactive = 'Y'";
		
		String query = "SELECT distinct port_code as id,port_desc as text FROM PORT_MASTER where country_id = '" + country + "' ";
		return query;
		
	
	}
	
	
	public static String GET_LOCATION_NEW(String region, String country) {
		// TODO Auto-generated method stub
		
		String query = "select * from vw_get_reg_based_portlist_terr('"+region+"','"+country+"')";
		return query;
	}
	

	public static String GET_LOCATION_RRR(String region) {
		// TODO Auto-generated method stub
		
		String query = " SELECT distinct portisocode as id,csl_portcode||' - '||portname as text  " + 
				" FROM PORT_MASTER where porttype='Port' and region_code = '" + region + "' and isactive = 'Y'";
		return query;
	}
	
	public static final String GET_LOCATION_CATEGORY_COUNT = "select count(*) from territory where location=? ";

	public static final String GET_LOCATION_CATEGORY = "select distinct location_category from territory where location=? ";
	
	public static final String GET_LAST_LOCO ="(select * from regexp_split_to_table(?,',') as loco) order by loco desc limit 1";

	public static final String GET_TERRITORY = "select distinct substring(?,3,5) ";

	public static final String GET_TERRITORY_CODE = "SELECT distinct (?)||CASE WHEN (select count(territory_code ) " 
	        + " from territory where territory_code~*?) =0  " 
			+ " THEN '001' ELSE  lpad(cast(cast((SUBSTRING((select max(territory_code) from  " 
	        + " territory where location ~*?),4)) as int)+1  as text), 3,'0') END FROM (select 1) as t";

	public static String GET_CUSTOMER_LIST_OUTLOOK(String salesPerson, String year, String month) {
		// TODO Auto-generated method stub
		String query="";
		
		 query = "select customername , customercode , coalesce(dry20,0) as dry20out , coalesce(dry40,0) as dry40out   , coalesce(reefer,0) as reeferout  , coalesce(teus,0)  as teusout from vw_get_terrview_outlook('" + salesPerson + "','"+year+"','"+month+"') order by customername";
		
		//System.out.println("Customer List " + query);
		return query;
	}
	 
	public static final String GET_COUNT = "select count(*) from customer_master where sales_person =? and terr_code=? ";
	
	public static final String GET_LOCATION_CURR_SP = "select location from territory where territory_person = ?";

	public static final String GET_NEW_SALES_PERSON_DD = "select * from new_salesperson_dropdown(?,?)";
	
	public static final String GET_TerrOutlook_Count= "select count(*)  from territory where territory_code=? ";

	public static String UPDATE_ISACTIVE = "UPDATE territory SET is_active = false   WHERE territory_code = ? ";
	

	public static final String GET_TERRITORYHEAD_LIST_AGENT_LOC = "select distinct upper(concat(user_id,'-',user_name )) as headName ,territory_head as headCode ,country_code,user_id from territory   "
			+ " left join user_master um on um.user_id = territory_head  where country_code = ? and region = ? and location in (with t as ( select unnest(string_to_array(a.port_agent, ',')) port  from agent_master " 
			+"	a where agent_code in (select unnest(string_to_array(vendor_name, ',')) from user_master where user_id = ?) " 
			+ "	union select unnest(string_to_array(a.terminal_agent, ',')) from agent_master " 
			+"	a where agent_code in (select unnest(string_to_array(vendor_name, ',')) from user_master where user_id = ?) " 
			+" ) select distinct portisocode from t left outer join port_master on portisocode = port where null_or_empty(portisocode) = 'f' " 
			+ " and porttype = 'Port' and isactive = 'Y' ) order by country_code,user_id ";
	
	public static final String GET_Country_LIST_CC  = "select country_code as id , country_name as text from country_master where country_code in (select unnest(string_to_array(?, ',')) )";
	
	public static final String GET_REG_LIST_RC  = 
			"with t as (select distinct reg_code from region   where reg_code in (with r as (select case when (select count(*) \r\n" + 
			"	 from region_level_user where user_id =  ?)::int  > 0   then (select region_code from region_level_user where user_id =  ?) else  \r\n" + 
			"	 (select  reg_code as region_code from region where regional_head in (select user_ref_id_emp from user_master where user_id = ?) ) end) \r\n" + 
			"	 select unnest(string_to_array(region_code, ',')) region_code from r)) \r\n" + 
			"\r\n" + 
			",t1 as(\r\n" + 
			"	  select reg_code as id, reg_name as text from t  \r\n" + 
			"	 join region using(reg_code) )select * from t1 order by  case when id='FA' then 1 when id='SEA' then 2 when id='SA' then 3 when id='ME' then 4 when id='RS' then 5  when id='EA' then 6 when id='MED' then 7 end  ";


	public static final String GET_LOCATION_LIST_TC = "select distinct portisocode  as id,csl_portcode||' - '||portname as text from port_master p\r\n" + 
			"	 left outer join territory   on p.portcode in (select * from regexp_split_to_table(location ,',') )\r\n" + 
			"	 where territory_code = ?";
	
	public static final String GET_LOCATION_LIST_LC = "select distinct portisocode  as id,csl_portcode||' - '||portname as text from port_master p\r\n" + 
			"	 left outer join territory   on p.portcode in (select * from regexp_split_to_table(location ,',') )\r\n" + 
			"	 where territory_person = ?";
	
	
	public static final String GET_LOCATION_LIST_AC = " with t as (select  port  from agent_master " 
			+ "	a where agent_code in (select unnest(string_to_array(?, ','))) ) "
			+ " select distinct portisocode  as id,csl_portcode||' - '||portname as text from t left outer join port_master on portisocode = port " 
			+ " where null_or_empty(portisocode) = 'f'  and porttype='Port' and isactive = 'Y' ";

	public static final String GET_FORM_PROPERTY = "select property_code from user_rights_new " 
			+ " left outer join form_property using(form_property_id) " 
			+ " where company_user_id in(select company_user_id " 
			+ " from company_user where user_id=?) " 
			+ " and form_property_id in (select form_property_id from form_property where form_code = ? and property_code in ('V'))";
			
	public static final String GET_FORM_PROPERTY_COUNT = "select count(property_code) from user_rights_new " 
			+ " left outer join form_property using(form_property_id) " 
			+ " where company_user_id in(select company_user_id " 
			+ " from company_user where user_id=?) " 
			+ " and form_property_id in (select form_property_id from form_property where form_code = ? and property_code in ('V'))";
	
	
	        public static final String GET_TERRITORY_USERRIGHTS_COUNT_TC ="with tl as (select territory_code as territoryCode ,region ,\r\n" + 
	        "			location, country_code as country  from territory where territory_person=?\r\n" + 
	                "						)select count(*)from tl";
			
			public static final String GET_TERRITORY_USERRIGHTS_LIST_TC = "select territory_code as territoryCode ,region , location, country_code as country  from territory where territory_person=?";
			
			
			public static final String GET_TERRITORY_USERRIGHTS_COUNT_LC = "with lc as (\r\n" + 
			"			select region , location, country_code as country  from territory where territory_person=? \r\n" + 
			"			)select count (*) from lc";
			public static final String GET_TERRITORY_USERRIGHTS_LIST_LC = "select region , location, country_code as country  from territory where territory_person=?";
			
			
			public static final String GET_TERRITORY_USERRIGHTS_COUNT_CC="with r as ( select distinct region_code , country_code as country  from port_master where country_code in (  \r\n" + 
					"				 select unnest(string_to_array(country_code, ',')) countrycode from country_level_user  \r\n" + 
					"				 where user_id = ? ) ),\r\n" + 
					"				cnt as( select region_code as region, String_agg(country, ',') as country from r \r\n" + 
					"			 where null_or_empty(country) = 'f' group by region) select count(*) from cnt";
			public static final String GET_TERRITORY_USERRIGHTS_LIST_CC = "with r as ( select distinct region_code , country_code as country  from port_master where country_code in ( " 
			+ "	 select unnest(string_to_array(country_code, ',')) countrycode from country_level_user " 
			+ "	 where user_id = ? ) ) select region_code as region, String_agg(country, ',') as country from r " 
			+ " where null_or_empty(country) = 'f' group by region";

			public static final String GET_TERRITORY_USERRIGHTS_LIST_AC = " with t as( select unnest(string_to_array(port, ','))  as usrport,String_agg(distinct user_name,',') as agentCode from user_master where user_id = ? group by port " 
			+  " )select  distinct region_code as region, country_id as country,agentCode  from t join port_master on port_code  = t.usrport  ";
			
			public static final String GET_TERRITORY_USERRIGHTS_COUNT_RC ="with t as (select distinct reg_code from region where reg_code in (with r as (select case when (select count(*)  \r\n" + 
					"			 from region_level_user where user_id = ?)::int  > 0 then (select region_code from region_level_user where user_id = ?) else  \r\n" + 
					"			 (select  reg_code as region_code from region where regional_head in (select user_ref_id_emp from user_master where user_id = ?) ) end)  select unnest(string_to_array(region_code, ',')) region_code from r))  \r\n" + 
					"			,cnt as( select String_agg(reg_code, ',') as region from t	)select count(*) from cnt";
			
			public static final String GET_TERRITORY_USERRIGHTS_LIST_RC = " with t as (select distinct reg_code from region where reg_code in (with r as (select case when (select count(*) " 
			+" from region_level_user where user_id = ?)::int  > 0 then (select region_code from region_level_user where user_id = ?) else " 
			+" (select  reg_code as region_code from region where regional_head in (select user_ref_id_emp from user_master where user_id = ?) ) end)  select unnest(string_to_array(region_code, ',')) region_code from r)) " 
			+" select String_agg(reg_code, ',') as region from t  ";


//			public static final String GET_COUNT_FOR_AC = "with t as( select unnest(string_to_array(port, ','))  as usrport,String_agg(distinct vendor_name,',') as agentCode \r\n" + 
//					"		  from user_master where user_id = ? group by port  \r\n" + 
//					" )\r\n" + 
//					" ,cnt as (select  distinct region_code as region, country_code as country,agentCode \r\n" + 
//					" from t join port_master on portcode  = t.usrport)\r\n" + 
//					" select count(*) from cnt ";
			
			public static final String GET_COUNT_FOR_AC="WITH t AS (SELECT user_ref_flag FROM user_master WHERE user_id = ?)\r\n" + 
					"SELECT COUNT(*) FROM t";
			public static String LIST(TerritoryBean bean, String userId) {
				String salesHead = " where head ='" + userId + "'";
				String query="";
				if(bean.getIsActive()) {
					 query = "select * from vw_get_territorylist_new_inactive('" + bean.getRegion() + "','" + bean.getCountry() + "','"
							+ bean.getTerritoryCode() + "','" + bean.getLocation() + "'   )";
					
				}else {
				
				 query = "select * from vw_get_territorylist_new('" + bean.getRegion() + "','" + bean.getCountry() + "','"
						+ bean.getTerritoryCode() + "','" + bean.getLocation() + "'   )";
				}
				
				//System.out.println(query);
				return query;
			}
			
			public static String LIST_FOR_AGENT_LOC(TerritoryBean bean) {
				
				String query="";
				if(bean.getIsActive()) {
					 query = "select * from vw_get_territorylist_new_for_agent_loc_inactive('" + bean.getRegion() + "','" + bean.getCountry() + "', '"+ bean.getUserId()+"', '"+bean.getLocation()+"', '"+bean.getTerritoryCode()  +"'  )";

					
				}else {
				
					 query = "select * from vw_get_territorylist_new_for_agent_loc('" + bean.getRegion() + "','" + bean.getCountry() + "', '"+ bean.getUserId() +"', '"+bean.getLocation()+"', '"+bean.getTerritoryCode() +"'  )";

				}
				
				return query;
			}
			
			public static String LIST_FOR_Country(TerritoryBean bean) {
				String query="";
				if(bean.getIsActive()) {
					 query = "select * from vw_get_territorylist_new_for_country_inactive('"+ bean.getUserId() +"', '" + bean.getRegion() + "','" + bean.getCountry() + "',  '"+ bean.getTerritoryCode() + "','" + bean.getLocation() + "', '" + bean.getMonth() +"', '"+ bean.getYear() +" ' )";

					
				}else {
				
					 query = "select * from vw_get_territorylist_new_for_country('"+ bean.getUserId() +"', '" + bean.getRegion() + "','" + bean.getCountry() + "',  '"+ bean.getTerritoryCode() + "','" + bean.getLocation() + "', '" + bean.getMonth() +"', '"+ bean.getYear() +" ' )";

				}
				
				return query;
			}
			
			public static final String GET_TERRITORYHEAD_LIST_NEW = " select distinct upper(concat(user_id,'-',user_name )) as headName ,territory_head as headCode ,country_code,user_id from territory " 
			+ " left join user_master um on um.user_id = territory_head  where country_code in (select unnest(string_to_array(?, ','))) and region = ? order by country_code,user_id " ;
			
					
			public static String LIST_FOR_REGION(TerritoryBean bean) {
				String query="";
				if(bean.getIsActive()) {
					 query = "select * from vw_get_territorylist_new_for_region_inactive('"+ bean.getUserId() +"', '" + bean.getRegion() + "','" + bean.getCountry() + "',  '"+ bean.getTerritoryCode() + "','" + bean.getLocation() + "', '" + bean.getMonth() +"', '"+ bean.getYear() +" ' )";
					
				}else {
				
					 query = "select * from vw_get_territorylist_new_for_Region('"+ bean.getUserId() +"', '" + bean.getRegion() + "','" + bean.getCountry() + "',  '"+ bean.getTerritoryCode() + "','" + bean.getLocation() + "', '" + bean.getMonth() +"', '"+ bean.getYear() +" ' )";

				}
				
				
				return query;
			}
			
			public static final String GET_TERRITORY_USERRIGHTS_LIST_AC_PORT = "select distinct string_agg(a.port_agent, ',') as location from agent_master a where agent_code in (select unnest(string_to_array(vendor_name, ',')) from user_master where user_id = ?)"; 

}
