package com.feedertech.master.prePlanCalen;


public class PrePlanQueryUtil {

	public static final String local_no="select 'CAL'|| nextval('preplan_cal_code_seq')" ;
	
    public static final String INSERT_HDR =  "INSERT INTO preplan_cal_hdr(cal_code, region, country,territory_code,year,month,cal_location,cal_type,created_by,created_date) VALUES (?,?,?,?,?,?,?,?,?,now()) returning cal_code";

    public static final String INSERT_DTL = " insert into preplan_cal_dtl(cal_code,cal_meet_date,cust_code,cust_name,"
			+ "cust_type,cust_activity,cust_location,plan_objective,plan_mode,plan_type,plan_time_slot,week,post_plan_id) values(?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,?,?,?)";

	public static final String getcallnumber = "select (COUNT(call_number)+1) as callNumber from salescall_hdr;";
	
	public static String LIST( String region, String country, String location, String month,
			String year, String week, String type, String territoryCode, String userId) {
		
		if (region == null || region.equals("null"))
			region = "";

		if (country == null || country.equals("null"))
			country = "";

		if (location == null || location.equals("null"))
			location = "";
		
		if (month == null || month.equals("null"))
			month = "";
		
		if (year == null || year.equals("null"))
			year = "";

		if (week == null || week.equals("null") || week.equalsIgnoreCase("''"))
			week = "";
		
		if (type == null || type.equals("null") || type.equalsIgnoreCase(""))
			type = "";
		
		if (territoryCode == null || territoryCode.equals("null") || territoryCode.equalsIgnoreCase(""))
			territoryCode = "";
		
		String query = "select * from vw_get_preplan_list('" + region + "','" + country + "','" + location + "','"
				+ month  + "' , '" + year + "',  '"+ week +"', '" + type + "', '"+ territoryCode +"')";
		//System.out.println(query);
		return query;
	}
	
	
	
	public static String LIST_FOR_COUNTRY(String userId, String region, String country, String location, String month,
			String year, String week, String type, String territoryCode) {
		
		if (region == null || region.equals("null"))
			region = "";

		if (country == null || country.equals("null"))
			country = "";

		if (location == null || location.equals("null"))
			location = "";
		
		if (month == null || month.equals("null"))
			month = "";
		
		if (year == null || year.equals("null"))
			year = "";

		if (week == null || week.equals("null") || week.equalsIgnoreCase("''"))
			week = "";
		
		if (type == null || type.equals("null") || type.equalsIgnoreCase(""))
			type = "";
		
		if (territoryCode == null || territoryCode.equals("null") || territoryCode.equalsIgnoreCase(""))
			territoryCode = "";
		
		String query = "select * from vw_get_preplan_list_for_country('"+userId+"', '" + region + "','" + country + "','" + location + "','"
				+ month  + "' , '" + year + "',  '"+ week +"', '" + type + "', '"+ territoryCode +"')";
		//System.out.println(query);
		return query;
	}
	
	

	public static String LIST_FOR_REGION(String userId, String region, String country, String location, String month,
			String year, String week, String type, String territoryCode) {
		
		if (region == null || region.equals("null"))
			region = "";

		if (country == null || country.equals("null"))
			country = "";

		if (location == null || location.equals("null"))
			location = "";
		
		if (month == null || month.equals("null"))
			month = "";
		
		if (year == null || year.equals("null"))
			year = "";

		if (week == null || week.equals("null") || week.equalsIgnoreCase("''"))
			week = "";
		
		if (type == null || type.equals("null") || type.equalsIgnoreCase(""))
			type = "";
		
		if (territoryCode == null || territoryCode.equals("null") || territoryCode.equalsIgnoreCase(""))
			territoryCode = "";
		
		String query = "select * from vw_get_preplan_list_for_region('"+userId+"', '" + region + "','" + country + "','" + location + "','"
				+ month  + "' , '" + year + "',  '"+ week +"', '" + type + "', '"+ territoryCode +"')";
		//System.out.println(query);
		return query;
	}
	
	
	
	public static String LIST_FOR_AGENT_LOC( String region, String country, String location, String month,
			String year, String week, String type,String userId) {
		
		if (region == null || region.equals("null"))
			region = "";

		if (country == null || country.equals("null"))
			country = "";

		if (month == null || month.equals("null"))
			month = "";
		
		if (year == null || year.equals("null"))
			year = "";

		if (week == null || week.equals("null") || week.equalsIgnoreCase("''"))
			week = "";
		
		if (type == null || type.equals("null") || type.equalsIgnoreCase(""))
			type = "";
		
		
		String query = "select * from vw_get_preplan_list_for_agent_loc_property('" + region + "','" + country + "','" + location + "','"
				+ month  + "' , '" + year + "',  '"+ week +"', '" + type + "', '"+ userId +"')";
		//System.out.println(query);
		return query;
	}
	
	public static final String EDIT_HDR = "SELECT cal_code as calCode,region,country,territory_code as territoryCode,year,TO_CHAR(TO_DATE (month, 'MM'), 'Mon')  as month, " 
	        + " cal_location as location,cal_type as type  " 
			+ " FROM preplan_cal_hdr  where cal_code =?";
	
	public static final String EDIT_DTL = "SELECT  cal_code as calCode, to_char(cal_meet_date,'dd/mm/yyyy') as meetDate, concat(tr.territory_code,' ( ',tr.territory_person,' - ',em.emp_name,' ) ') as territoryCodeDtl,  \r\n" + 
			"	       preplan_cal_dtl.cust_code as customer, case when null_or_empty(preplan_cal_dtl.cust_code)='t' then preplan_cal_dtl.cust_name else concat(preplan_cal_dtl.cust_code,'-',preplan_cal_dtl.cust_name) \r\n" + 
			"	      	end as customerName,preplan_cal_dtl.cust_type as customerType,  \r\n" + 
			"		   cust_activity  as activity, cust_location as locationDtl,   \r\n" + 
			"	       plan_objective as objective,  plan_mode as mode,  \r\n" + 
			"		   plan_type as appointment,plan_time_slot as planTimeSlot,week as week,post_plan_id as postPlanId, preplan_update as postplanstatus  \r\n" + 
			"		   from preplan_cal_dtl  \r\n" + 
			"          left join salescall_hdr shdr on salescall_hdr_auto_id = post_plan_id \r\n" + 
			"		  left join territory tr on tr.territory_code=shdr.executive \r\n" + 
			"		  left join employee_master em   on em.emp_id=tr.territory_person  \r\n" + 
			"		    where cal_code= ? and preplan_cal_dtl_id=?";

	public static String sCustomerDropDown = "select mlo_code, mlo_name,concat(mlo_code,'-' ,mlo_name ) customerName from mlo_master ";
	
	
	public static String sCustomerDropDownTerritory = "select cust_code customer,concat(cust_code,'-' ,cust_name ) customerName from CUSTOMER_MASTER where terr_code=? ";

	

}
