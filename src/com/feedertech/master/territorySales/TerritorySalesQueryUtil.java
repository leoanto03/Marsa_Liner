package com.feedertech.master.territorySales;

import org.springframework.jdbc.core.PreparedStatementCreator;

public class TerritorySalesQueryUtil {

	
	public static String LIST_FOR_AGENT_LOC(TerritorySalesBean bean) {
		/*
		 * String query =
		 * "SELECT ts_code tsCode,  concat(reg_code,' - ',reg_name) as region, concat(country,' - ',country_name) as country, territory_code territoryCode, year, month, \r\n"
		 * + "       tsh.created_by, tsh.created_date\r\n" +
		 * "  FROM territory_sales_hdr tsh left join  region re on re.reg_code = region  left outer join  country_master cm on cm.country_code = country;\r\n"
		 * + "";
		 */
		if(bean.getToRegion()==null) {
			
			bean.setToRegion("");
		}
		
		String query = "select * from vw_get_territoryoutlooklist_for_agent_loc('" + bean.getRegion() + "','" + bean.getToRegion() + "','" + bean.getCountry() + "','"
				+ bean.getTerritoryCode() + "' , '" + bean.getMonth() + "', '" + bean.getYear() + "', '"+ bean.getUserId() +"')";
		//System.out.println(query);
		return query;
	}
	
	
   public static String LIST(TerritorySalesBean bean) {
	
	if(bean.getToRegion()==null) {
		
		bean.setToRegion("");
	}
   if(bean.getRegion()==null) {
		
		bean.setRegion("");
	}
	
	String query = "select * from vw_get_territoryoutlooklist('" + bean.getRegion() + "','" + bean.getToRegion() + "','" + bean.getCountry() + "','"
			+ bean.getTerritoryCode() + "' , '" + bean.getMonth() + "', '" + bean.getYear() + "', '"+ bean.getLocation() +"')";
	System.out.println(query);
	return query;
   }
	
   public static final String getTerritoryAllocation_code = "SELECT DISTINCT tah.ta_code  FROM territory_allocation_hdr tah  JOIN territory_allocation_dtl tad   ON tah.ta_code = tad.ta_code   WHERE tad.territory_code = ?";
	
	public static final String UPDATE_HDR = "UPDATE territory_sales_hdr SET  region=? ,to_region=?, country = ? , to_country = ?, year=?,month=?,modified_by=?,modified_date=now(),pol=? where ts_code=?";
	
	public static final String EDIT_HDR = "SELECT bp.ts_code as tsCode, concat(r.reg_code,'-',r.reg_name) as regionName, bp.region as region ,bp.to_region as toRegion,bp.year as year,bp.pol as polregion, \r\n"
			+ " bp.territory_code as territoryCode , bp.month  as month , bp.country, bp.to_country as tocountry, \r\n"
			+ " emc.user_name as created_by ,to_char(bp.CREATED_DATE,'dd/MM/yyyy')  as created_date,\r\n"
			+ "emm.user_name  AS modified_by, to_char(bp.MODIFIED_DATE,'dd/MM/yyyy') AS modified_date \r\n"
			+ " FROM territory_outlook_hdr bp join region r on r.reg_code=bp.region \r\n"
			+ " left join user_master emc on emc.user_id = bp.CREATED_BY \r\n"
			+ " left join user_master emm on emm.user_id = bp.MODIFIED_BY \r\n"
			+ " where ts_code= ?";

	public static final String EDIT_DTL = "\r\n"
			+ "SELECT ts_code as tsCode,pol as pol,pod as pod,teu as teus,0 as rev, customer as customer, 1 as dorder  FROM territory_sales_dtl where ts_code=? and customer=?\r\n"
			+ "			union \r\n"
			+ "			SELECT ts_code as tsCode,pol as pol,pod as pod,0 as teus,revenue as rev, customer as customer, 2 as dorder  \r\n"
			+ "			FROM territory_sales_dtl where ts_code=? and customer=?  \r\n"
			+ "			union \r\n"
			+ "			SELECT ts_code as tsCode,pol as pol,pod as pod,teus1 as teus1,0 as rev1, customer as customer, 3 as dorder  \r\n"
			+ "			FROM territory_sales_dtl where ts_code=? and customer=?\r\n"
			+ "			union \r\n"
			+ "			SELECT ts_code as tsCode,pol as pol,pod as pod,0 as teus1,revenue1 as rev1, customer as customer, 4 as dorder  \r\n"
			+ "			FROM territory_sales_dtl where ts_code=? and customer=? \r\n"
			+ "			\r\n"
			+ "			order by customer,pod,dorder";

	public static final String EDIT_DTL1 = "SELECT ts_code as tsCode,pol as pol,pod as pod,pod as id,teu as teus,revenue as rev, customer as customer,revenue1 as rev1,teus1 as tues1,get_customer_name_by_custid(customer) as customerName   FROM territory_sales_dtl where ts_code=?";
	
	public static final String EDIT_CUSTOMER_DTL = "SELECT distinct customer as customer , get_customer_name_by_custid(customer) as customerName   FROM territory_sales_dtl where ts_code=?   ";

	public static final String get_territory_SummaryList = "select * from vw_get_territory_summary(?,?,?,?,?,?)";
	
	public static final String get_Location_SummaryList = "select * from vw_get_territory_territory_location_summary(?,?,?,?,?)";
	
	public static final String get_Location_SummaryList_AgentLoc = "select * from vw_get_territory_territory_location_summary(?,?,?,?,?) where territorycode =?";
	
	public static final String get_CountryTerritory_SummaryList = "select * from vw_get_territory_country_territory_summary(?,?,?,?)";
	
	public static final String get_CountryToRegion_SummaryList = "select * from vw_get_territory_country_to_region_summary(?,?,?,?)";
	
	public static final String get_RegionToRegion_SummaryList = "select * from vw_get_territory_region_to_region_summary(?,?,?)";
	
	public static final String get_territory_SummaryList1 = "select * from vw_get_territory_summary(?,?,?,?,?,?)";
	
	
	public static final String local_no="select 'TS'|| nextval('territory_code_seq')" ;
	
    public static final String INSERT_HDR =  "INSERT INTO territory_outlook_hdr(ts_code, region, to_region, country, to_country,year,month,created_by,created_date, territory_code,pol) VALUES (?,?,?,?,?,?,?,?, now(),?,?) returning ts_code";
    
    public static final String INSERT_DTL =  "INSERT INTO territory_outlook_dtl(ts_code, cust_code,"
		+ "pod, d20_teus, d40_teus, r40_teus, tot_teus, d20_rev, d40_rev, r40_rev, tot_rev, cost_d20, cost_d40, cost_r40, total_cost) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

public static final String DELETE_HDR_ROW = "DELETE FROM territory_outlook_hdr WHERE ts_code=?";

public static final String DELETE_DTL_ROW = "DELETE FROM territory_outlook_dtl WHERE ts_code=?";

public static final String GET_SALES_PERSON_NAME_BY_TERRITORY_CODE = "select u.user_name from territory  t left join user_master u on t.territory_person = u.user_id where territory_code = ? ";

public static final String SELECT_DTL_COUNT = "select count(*) from territory_outlook_hdr where region =? and to_region = ? and country = ? and  territory_code = ? and pol = ? and year = ? and month = ? ";

public static final String SELECT_REV_COUNT = "select count(*) from territory_revenue_files where pol=?  and valid_year= ? and upper(valid_month)=to_char(to_date(?,'mm'), 'MON')";

public static final String UPDATE_Rev = "UPDATE territory_sales_dtl set revenue=? where ts_code=? and pod=? and customer=?";

public static final String UPDATE_Rev1 = "UPDATE territory_sales_dtl set revenue1=? where ts_code=? and pod=? and customer=?";

public static final String UPDATE_Teus1 = "UPDATE territory_sales_dtl set teus1=? where ts_code=? and pod=? and customer=?";

public static final String TERR_SUM_OUTPUT = " select * from vw_get_outlook_territory_port_wise_query (?, ?,?, ?,?,?,?) ";

public static final String GET_PORT_LIST_OUTLOOK = "select distinct portisocode from port_master  where region_code =  ?";

public static final String DELETE_OUTLOOK_DTL = "delete from territory_outlook_dtl where ts_code = ?";

public static final String GET_TERRITORY_OUTLOOK_PORTWISE_EDIT = "select * from vw_get_outlook_territory_port_wise_edit(?)";

public static final String GET_TERRITORY_ALLOCATION = "select * from vw_get_territory_allocation_outlook(?,?,?,?,?)";

public static final String GET_TERRITORY_OUTLOOK_OTHER_REGION = "select * from vw_get_territory_outlook_otherreg(?,?,?,?)";

public static final String GET_TERRITORY_OUTLOOK_VARIANCE = "select * from vw_get_terr_allocation_outlook_variance(?,?,?,?,?)";


		public static String POD_LIST(TerritorySalesBean bean) {
			String query = "select distinct pod from territory_sales_dtl inner join territory_sales_hdr using(ts_code)  where  region = '"+bean.getRegion()+"' "
					+ "and country = '"+bean.getCountry()+"' and territory_code = '"+bean.getTerritoryCode()+"' order by pod";
			//System.out.println(query);
			return query;
		}
		
		public static String POD_LISTExcel(TerritorySalesBean bean) {
			String query = "select portcode as pod  from port_master where region_code = '"+bean.getToRegion()+"' order by portcode asc ";
			//System.out.println(query);
			return query;
		}
		
		public static String TEU_REV_LIST(TerritorySalesBean bean, String podlist) {
			String query = "SELECT * FROM \r\n"
					+ "crosstab(\r\n"
					+ "$$\r\n"
					+ "select  c.cust_name as name, tsd.customer, tsd.pod, concat(tsd.teu,'-',tsd.revenue ,'###' ,tsd.reefer_teu,'-',tsd.reefer_revenue)   from territory_sales_dtl tsd   left join territory_sales_hdr  tsh on tsh.ts_code = tsd.ts_code \r\n"
					+ " left join customer_master c on c.cust_code = tsd.customer where tsh.territory_code = '"+bean.getTerritoryCode()+"' and tsh.region = '"+bean.getRegion()+"' and tsh.country = '"+bean.getCountry()+"' \r\n"
					+ "ORDER BY  tsd.customer;\r\n"
					+ " $$,$$\r\n"
					+ "select distinct pod from territory_sales_dtl \r\n"
					+ "inner join territory_sales_hdr using(ts_code) \r\n"
					+ "where  region = '"+bean.getRegion()+"' and country = '"+bean.getCountry()+"' and territory_code = '"+bean.getTerritoryCode()+"' order by pod$$\r\n"
					+ ") AS ct(name character varying, customer character varying, "+podlist+")";
			//System.out.println(query);
			return query;
		}
	
		public static String SUMMARYLIST(TerritorySalesBean bean, String userId) {
			
			
			
			  String query = "with t as(\r\n" + "SELECT *\r\n" + "FROM   crosstab(\r\n" +
			  "   $$select c.cust_name, to_region, coalesce(sum(coalesce(teu, 0)+coalesce(teus1, 0))||'-'||sum(coalesce(revenue, 0)+coalesce(revenue1, 0)),'0-0')\r\n"
			  + "   from territory_sales_hdr \r\n" +
			  " inner join territory_sales_dtl using(ts_code) inner join customer_master c on c.cust_code = customer \r\n"
			  + " where region = '"+bean.getRegion()+"' and country = '"+bean.getCountry()
			  +"' and year =  '"+bean.getYear()+"' and month =  '"+bean.getMonth()
			  +"'  group by region, c.cust_name, to_region\r\n" +
			  " order by c.cust_name, to_region$$, $$select 'FA' union select 'SEA' union select 'SA' union select 'ME' union select 'RS' union select 'EA'$$\r\n"
			  +
			  "   ) AS ct (\"customer\" text, \"NA\" varchar, \"SEA\" varchar, \"SA\" varchar, \"ME\" varchar, \"RS\" varchar, \"EA\" varchar)\r\n"
			  + "   )\r\n" +
			  "   select \"customer\", coalesce(\"NA\", '0-0') na, coalesce(\"SEA\", '0-0') sea, coalesce(\"SA\", '0-0') sa, coalesce(\"ME\", '0-0') me, coalesce(\"RS\", '0-0') rs, coalesce(\"EA\", '0-0') ea from t"
			  ;
			 
			
			//String query = "select * from vw_get_outlook_territory_port_wise('','','ME','SEA','','','AEJEA','','') limit 10";
			//System.out.println(query);
			
			
			
			
			return query;
		}
		
		public static String GET_TERRITORY_OUTLOOK_PORTWISE = "select * from vw_get_outlook_territory_port_wise(?, ?, ?, ?, ?)";
		
		public static String GET_TERRITORY_OUTLOOK_POD_LIST = "select distinct portisocode as pod, 0 as id from port_master  where region_code = ? and isactive = 'Y' and porttype = 'Port' and portisocode != 'ZZZ' \r\n" + 
				"ORDER BY id, pod" ;
		
		/*public static String GET_TERRITORY_OUTLOOK_POD_LIST_1 = "select distinct portisocode as pod, 0 as id from port_master  where region_code = ? and isactive = 'Y' and porttype = 'Port' and portisocode != 'ZZZ' \r\n" + 
				"union \r\n" + 
				"select 'TOTAL LOADING' as pod, 1 as id\r\n" + 
				"ORDER BY id, pod";*/
		
		public static String GET_TERRITORY_OUTLOOK_POD_LIST_1 = "select distinct portisocode as pod, 0 as id from port_master  where region_code = ? and isactive = 'Y' and porttype = 'Port' and "
				+ " portisocode not in ('ZZZ','IDPDG','IDPLM', 'IDPNJ','IDPNK','IDBTM','VNDAD','PHCEB','PHMNL','INHAL','AEFJR','QAMES','EGALY', 'TZDAR') union select 'TOTAL LOADING' as pod, 1 as id ORDER BY id, pod ";
		
		public static String get_region_list_count = "select  to_region as regioncode, count(distinct(pod)) as count     " + 
				"				       	from territory_outlook_dtl d  " + 
				"				       	inner join territory_outlook_hdr th using(ts_code)  " + 
				"				       	where (null_or_empty(?) or year = ?) " + 
				"						and (null_or_empty(?) or month = ?)    " + 
				"						and (null_or_empty(?) or th.region = ?)    " + 
				"						and (null_or_empty(?) or th.country = ? )   " + 
				"						and (null_or_empty(?) or th.pol = ?)    " + 
				"						and (null_or_empty(?) or th.territory_code = ? )   " + 
				"				       	group by to_region  " + 
				"				       	order by case when to_region = 'FA' then 1 when to_region = 'SEA' then 2   " + 
				"				       	when to_region = 'SA' then 3 when to_region = 'SA' then 4 when to_region = 'ME'   " + 
				"				       	then 5 when to_region = 'RS' then 6 else 7 end";
		
		public static String GET_TERRITORY_OUTLOOK_SUMMARY_POD_LIST = "select * from vw_get_territory_summary1_pod_excel(?)";

		public static String local_revno = "select 'TR'|| nextval('terr_rev_code_seq')";

		public static String update_ofd20 = "update territory_rev_dtl td set of_d20 = ? where   td.pod = ? and terr_rev = ?";

		public static String update_ofd40 = "update territory_rev_dtl td set of_d40 = ? where  td.pod = ? and terr_rev = ?";

		public static String update_ofr40 = "update territory_rev_dtl td set of_r40 = ? where  td.pod = ? and terr_rev = ?";

		public static String update_pold20 = "update territory_rev_dtl td set pol_d20 = ? where td.pod = ? and terr_rev = ?";

		public static String update_pold40 = "update territory_rev_dtl td set pol_d40 = ? where td.pod = ? and terr_rev = ?";

		public static String update_polr40 = "update territory_rev_dtl td set pol_r40 = ? where td.pod = ? and terr_rev = ?";

		public static String update_podd20 = "update territory_rev_dtl td set pod_d20 = ? where td.pod = ? and terr_rev = ?";

		public static String update_podd40 = "update territory_rev_dtl td set pod_d40 = ? where td.pod = ? and terr_rev = ?";

		public static String update_podr40 = "update territory_rev_dtl td set pod_r40 = ? where td.pod = ? and terr_rev = ?";

		public static String update_totd20 = "update territory_rev_dtl td set total_d20 = ? where td.pod = ? and terr_rev = ?";

		public static String update_totd40 = "update territory_rev_dtl td set total_d40 = ? where td.pod = ? and terr_rev = ?";

		public static String update_totr40 = "update territory_rev_dtl td set total_r40 = ? where td.pod = ? and terr_rev = ?";

		
		public static final String GET_TERRITORY_OUTLOOK_SUMMARYPORTWISE = "select * from vw_get_territory_summary_podwise(?,?,?,?,?,?,?)";

		public static final String GET_CODE_Upload = "SELECT CASE WHEN MAX(terr_rev_code) IS NULL THEN 'TR000001' ELSE rpad(MAX(terr_rev_code),2,'TR')|| lpad(cast(cast((SUBSTRING(MAX(terr_rev_code),3)) as int) + 1 as text),5,'0') END sNo FROM territory_revenue_files";

		public static final String INSERT_TERR_REV_DTL = "INSERT INTO public.territory_rev_dtl(terr_rev, pod,"
				+ " desti_region, of_d20, of_d40, of_r40, created_by, created_dt) " + 
				"	VALUES ( ?, ?, ?, ?, ?, ?, ?, now());";

		public static final String INSERT_TERR_REV_HDR = "INSERT INTO public.territory_rev_hdr( terr_rev, pol, origin_region, origin_country, desti_region, created_by, created_date, valid_from,valid_to) " + 
				"	VALUES (?, ?, ?, ?, ?, ?, now(), to_date(?,'DD/MM/YYYY  HH24:MI:SS'), to_date(?,'DD/MM/YYYY  HH24:MI:SS'));";

		public static final String GET_REV_SEARCH_LIST = " select * from vw_territory_rev(?, ?, ?, ?, ?)";

		public static final String GET_D20R40D40 = "select distinct on (th.pol, td.pod)  td.pod, td.of_d20 as oldOfd20, td.of_d40 as  oldOfd40, td.of_r40 as oldOfr40 from territory_rev_hdr th   " + 
				" join territory_rev_dtl td using (terr_rev)  where th.pol = ?  and td.pod = ?  " + 
				" group by th.pol,td.pod, td.of_d20, td.of_d40, td.of_r40, th.valid_from   " + 
				" order by th.pol,td.pod, th.valid_from desc";

		public static final String INSERT_FILES = "insert into territory_revenue_files (terr_rev_code, file_name, file_path,upload_by,upload_dt,pol,terr_rev_id,valid_from,valid_to, valid_month, valid_year) values(?,?,?,?,now(),?,?,to_date(?,'DD/MM/YYYY  HH24:MI:SS'),to_date(?,'DD/MM/YYYY  HH24:MI:SS'),?, to_char(now(),'yyyy'))";

		public static final String GET_TERR_REV_COUNT = "select count(*) from territory_rev_hdr where pol = ? and desti_region =? ";

		public static final String UPDATE_TERR_REV_HDR = "update territory_rev_hdr set modified_by = ? , modified_date = now() where terr_rev = ?";

		public static final String GET_TERR_REV_CODE = "select terr_rev from territory_rev_hdr where pol = ? and desti_region = ? order by created_date desc limit 1";//removing valid to null condition as valid to is user controlled.

		public static final String UPDATE_TERR_REV_HDR_FILE = "update territory_revenue_files set valid_to =to_timestamp(?,'dd/MM/YYYY') - interval '1 day'  where ? =Any(string_to_array( terr_rev_id, ','))";
		
		public static String filelist="select terr_rev_code as id,file_name as filename,file_path as filepath,to_char(upload_dt,'yyyy-mm-dd') as uploaddt,user_master.user_name as username,pol as pol,to_char(valid_from,'yyyy-mm-dd') as fromDate,"
				+ " case when valid_to is null then '-' else to_char(valid_to,'yyyy-mm-dd') end  as toDate  from territory_revenue_files join user_master on user_master.user_id=territory_revenue_files.upload_by "
				+ " where  upload_dt::date between (CURRENT_DATE  - INTERVAL '30 days') and now() order by upload_dt ";
		
		public static final String GET_POl_COUNT = "SELECT  count(*) FROM territory_revenue_files WHERE date_trunc('month', upload_dt)=date_trunc('month', current_date) and pol=?";

		public static String filelist1 = "select * from vw_get_revenue_import_log(?,?,?,?,?,?,?)";
		
        public static String filelist_country = "select * from vw_get_revenue_import_log_Country(?,?,?,?,?,?,?,?)";
		
		public static String filelist_Region = "select * from vw_get_revenue_import_log_Region(?,?,?,?,?,?,?,?)";
		
		public static String filelist_Agent = "select * from vw_get_revenue_import_log_Agent(?,?,?,?,?,?,?,?)";

		public static final String GET_LIST = "select ta_code as taCode,concat(region,'-',reg_name) as region ,year as year,month as month,pol as polregion,country,coalesce(pod,'') as podregion from territory_allocation_hdr left join region r on reg_code=region order by substring(ta_code,3)::int  desc";

		public static final String GET_EDIT = "select ta_code as taCode,region as region,country as country,year as year,month as month,pol as polregion,coalesce(pod,'') as podregion  from territory_allocation_hdr where  ta_code=?";

		public static final String GET_EDIT_dtl = " \r\n" + 
				"SELECT  h.region,h.pol,h.pod,h.year,h.month,\r\n" + 
				"				   h.ta_code,\r\n" + 
				"				  \r\n" + 
				"				   d.territory_code,\r\n" + 
				"				   CONCAT(d.territory_code, '-', em.emp_name) AS territoryName,\r\n" + 
				"				   d.container_type,\r\n" + 
				"				   d.teus\r\n" + 
				"				FROM \r\n" + 
				"				   territory_allocation_hdr h\r\n" + 
				"				LEFT JOIN \r\n" + 
				"				   territory_allocation_dtl d\r\n" + 
				"				   ON h.ta_code = d.ta_code\r\n" + 
				"				LEFT JOIN\r\n" + 
				"				   territory t\r\n" + 
				"				   ON t.territory_code = d.territory_code\r\n" + 
				"				LEFT JOIN\r\n" + 
				"				   employee_master em\r\n" + 
				"				   ON em.emp_id = t.territory_person\r\n" + 
				"				WHERE \r\n" + 
				"				   h.ta_code = ?\r\n" + 
				"				ORDER BY\r\n" + 
				"				   d.territory_code, d.container_type;";
		
		
		
		public static final String GET_TERRITORY_dtl = " \r\n" + 
				"SELECT  h.region,h.pol,h.pod,h.year,h.month,\r\n" + 
				"				   h.ta_code,\r\n" + 
				"				  \r\n" + 
				"				   d.territory_code,\r\n" + 
				"				   CONCAT(d.territory_code, '-', em.emp_name) AS territoryName,\r\n" + 
				"				   d.container_type,\r\n" + 
				"				   d.teus\r\n" + 
				"				FROM \r\n" + 
				"				   territory_allocation_hdr h\r\n" + 
				"				LEFT JOIN \r\n" + 
				"				   territory_allocation_dtl d\r\n" + 
				"				   ON h.ta_code = d.ta_code\r\n" + 
				"				LEFT JOIN\r\n" + 
				"				   territory t\r\n" + 
				"				   ON t.territory_code = d.territory_code\r\n" + 
				"				LEFT JOIN\r\n" + 
				"				   employee_master em\r\n" + 
				"				   ON em.emp_id = t.territory_person\r\n" + 
				"				WHERE \r\n" + 
				"				   h.ta_code = ? and d.territory_code= ? \r\n" + 
				"				ORDER BY\r\n" + 
				"				   d.territory_code, d.container_type;";
		
		
		public static final String GET_PrePlanViewTERRITORY_dtl = " \r\n" + 
				"SELECT  h.region,h.pol,h.pod,h.year,h.month,\r\n" + 
				"				   h.ta_code,\r\n" + 
				"				  \r\n" + 
				"				   d.territory_code,\r\n" + 
				"				   CONCAT(d.territory_code, '-', em.emp_name) AS territoryName,\r\n" + 
				"				   d.container_type,\r\n" + 
				"                  d.teus,\r\n" + 
				"				   d.actual\r\n" + 
				"				FROM \r\n" + 
				"				   territory_allocation_hdr h\r\n" + 
				"				LEFT JOIN \r\n" + 
				"				   territory_allocation_dtl d\r\n" + 
				"				   ON h.ta_code = d.ta_code\r\n" + 
				"				LEFT JOIN\r\n" + 
				"				   territory t\r\n" + 
				"				   ON t.territory_code = d.territory_code\r\n" + 
				"				LEFT JOIN\r\n" + 
				"				   employee_master em\r\n" + 
				"				   ON em.emp_id = t.territory_person\r\n" + 
				"				WHERE \r\n" + 
				"				   h.ta_code = ? and d.territory_code= ? \r\n" + 
				"				ORDER BY\r\n" + 
				"				   d.territory_code, d.container_type;";
		
		
		public static final String GET_EDIT_dtl_view = "select * from territory_allocation_dtl_view(?) "; 
		public static final String GET_EDIT_dtl_allocation = "select * from vw_get_territory_allocation(?,?,?,?) ";
		public static final String GET_EDIT_dtl_allocation_pod = "select * from vw_get_territory_allocation_nonpod(?,?,?,?,?) ";

		public static final String TERRITORY_ALLOCATION_CODE="select 'TA000'|| nextval('territory_allocation_code_seq')" ;
		
	    public static final String INSERT_TERRITORY_ALLOCATION_HDR =  "INSERT INTO territory_allocation_hdr(ta_code, region, country, year,month,budget_plan_id,created_by,created_date,pol,pod) VALUES (?,?,?,?,?,?,?, now(),?,?) returning ta_code";

	    public static final String INSERT_TERRITORY_ALLOCATION_DTL =  "INSERT INTO territory_allocation_dtl(ta_code, territory_code, container_type, teus\r\n" + 
	    		"	    		) VALUES (?,?,?,?)";
	    
	    public static final String INSERT_preplanTerritor_ALLOCATION_DTL =  "INSERT INTO territory_allocation_dtl(ta_code, territory_code, container_type, teus,actual\r\n" + 
	    		"	    		) VALUES (?,?,?,?,?)";
	    
		public static final String UPDATE_ALLOCATION_HDR = "update territory_allocation_hdr set modified_by =?, modified_date=now() WHERE ta_code=?";

		public static final String DELETE_ALLOCATION_DTL = "DELETE FROM territory_allocation_dtl WHERE ta_code=?";
		
		public static final String DELETE_PreplanALLOCATION_DTL = "DELETE FROM territory_allocation_dtl WHERE ta_code=? and territory_code=?";


		public static final String get_Location_SummaryList_2 = "select * from vw_get_territory_territory_location_summary2(?,?,?,?)";

		public static final String get_Location_SummaryList_2_AgentLoc = "select * from vw_get_territory_territory_location_summary2_for_agent_loc(?,?,?,?,?)";

		public static final String get_Location_SummaryList_2_for_country = "select * from vw_get_territory_territory_location_summary2_for_country(?,?,?,?,?)";

		public static final String GET_LIST_AC = "with agencytab as (select unnest(string_to_array(vendor_name, ',')) logagent from user_master where user_id = ? " 
		+ " ), t as ( select ta_code as taCode,concat(region,'-',reg_name) as region ,year as year,month as month,pol as polregion,coalesce(pod,'') as podregion," 
		+ " tah.country ,unnest(string_to_array(um.vendor_name, ',')) terragent from territory_allocation_hdr tah left join region r on reg_code=region " 
		+ "	left join user_master um on um.user_id = tah.created_by where pol in (with t as ( select unnest(string_to_array(a.port_agent, ',')) port  from agent_master  " 
		+ " a where agent_code in (select unnest(string_to_array(vendor_name, ',')) from user_master where user_id = ?) ) select distinct portisocode from t " 
		+ "	left outer join port_master on portisocode = port where null_or_empty(portisocode) = 'f' and porttype = 'Port' and isactive = 'Y' ) order by tah.created_date desc " 
		+ " ) select taCode,region,year,month,polregion,podregion,country from t  where terragent in(select agent_code from agent_master where port = polregion)";
		
				public static final String GET_LIST_CC = "select ta_code as taCode,concat(region,'-',reg_name) as region ,year as year,month as month,pol as polregion,coalesce(pod,'') as podregion, country from territory_allocation_hdr tah left join region r on reg_code=region where country in (with t as (select distinct country_code as country  from port_master where country_code in (with r as (select case when (select count(*) " 
				+ " from country_level_user where user_id = ?)::int  > 0 then (select country_code from country_level_user where user_id = ? ) else "
				+ "	(select  country from user_master where user_id = ?) end) select unnest(string_to_array(country, ',')) countrycode from r)) " 
				+ "	select country  from t where null_or_empty(country) = 'f' )  order by tah.created_date desc";
				
				
				public static final String GET_LIST_RC = "select ta_code as taCode,concat(region,'-',reg_name) as region ,year as year,month as month,pol as polregion,coalesce(pod,'') as podregion, country from territory_allocation_hdr tah left join region r on reg_code=region where region in (with t as ( " 
				    +  " select distinct reg_code  from region  where reg_code in (with r as (select case when (select count(*)  " 
					+   " from region_level_user where user_id = ?)::int  > 0 then (select region_code from region_level_user where user_id = ?) else " 
					+   " (select  reg_code as region_code from region where regional_head in (select user_ref_id_emp from user_master where user_id = ?) ) end) " 
					+   " select unnest(string_to_array(region_code, ',')) region_code from r))   select * from t)  order by tah.created_date desc";

				public static final String GET_LIST_LC = "select ta_code as taCode,concat(region,'-',reg_name) as region ,year as year,month as month,pol as polregion,coalesce(pod,'') as podregion, country from territory_allocation_hdr tah left join region r on reg_code=region where pol in (select * from regexp_split_to_table(? ,',') ) order by tah.created_date desc ";
					
		public static final String GET_POl_COUNT_CHECK = "SELECT  count(*) FROM port_master where portisocode=?";

		public static final String GET_FILE_COUNT = "select count(*) from territory_revenue_files where date(valid_from) = to_date(?, 'dd/mm/yyyy') and date(valid_to) = to_date(?, 'dd/mm/yyyy') and pol = ?";

		public static final String UPDATE_FILES_FLAG = "update territory_revenue_files set is_active = false where pol = ? and date(valid_from) = to_date(?, 'dd/mm/yyyy') and date(valid_to) = to_date(?, 'dd/mm/yyyy')";

		
		public static final String DELETE_TERRITORY_ALLOCATION_HDR ="delete from territory_allocation_hdr where ta_code=?";	

		public static final String DELETE_TERRITORY_ALLOCATION_DDTL ="delete from territory_allocation_dtl where ta_code=?";
		
		public static final String GET_SALESPERSON_LOCATION = "with t as (select unnest(string_to_array(port, ',')) port  from user_master where user_id = ? " 
		+ " ) select count(*) from t where port = ?";

		public static String POL_COUNT = "select count(*) from territory_allocation_hdr where region=? and country=? and year=? and month=? and  pol=? and null_or_empty(pod) is true";

		public static String POD_COUNT = "select count(*) from territory_allocation_hdr where region=? and country=? and year=? and month=? and pol=? and pod=? ";

		public static String GET_TERRITORY_CODE = "	select distinct terrcode as territory_code,salesperson ,0 as id from vw_get_territory_all_report(?,?,?,?,?,?) where salesperson !='TOTAL TEUS'\r\n" + 
				"union select '','TOTAL TEUS',1 as id order by id";
	
		
		//Added 28/11/2023
		public static final String Insert_Request_detail =" insert into terr_outlook_edit (ts_code,requested_by,requested_dt,requested_flag) values (?,?,now(),true) returning id ";	

		public static final String Update_approve_details ="update terr_outlook_edit set approved_by=?,approved_flag=true,approved_start_dt=now(),approved_end_dt=now() + interval '3 Hours'  where ts_code=? and null_or_empty(time_out_flag) ";	

		public static final String Update ="update terr_outlook_edit set time_out_flag='INVALID' where ts_code=? and null_or_empty(time_out_flag)";	

		public static final String GET_REQUEST_EDIT = "select ts_code as tsCode,concat(requested_by,'-',user_name) as requestedBy,to_char(requested_dt,'dd/mm/yyyy') as requestedDate,concat(requested_by,'-',user_name ,' has send a request for edit territory outlook on ', to_char(requested_dt,'dd/mm/yyyy')) as requestDetails  from terr_outlook_edit join user_master on user_id=requested_by where  ts_code=? and null_or_empty(time_out_flag)";

		public static final String GET_COUNT = "select count(*)  from terr_outlook_edit  where  ts_code=? and null_or_empty(time_out_flag)";

		public static final String GET_COUNT1 = "select count(*)  from terr_outlook_edit  where  ts_code=? and null_or_empty(time_out_flag) and null_or_empty(approved_by)";

		public static final String GET_HOUR_FLAG = "select case when approved_start_dt is null then false  when now () BETWEEN approved_start_dt AND approved_end_dt then true else false end from terr_outlook_edit where  ts_code=? and null_or_empty(time_out_flag)";

		public static final String GET_REQUEST_DETAIL = "select ts_code as tsCode,concat(requested_by,'-',user_name) as requestedBy,to_char(requested_dt,'dd/mm/yyyy') as requestedDate,concat(requested_by,'-',user_name ,' has already send a request for edit territory outlook on ', to_char(requested_dt,'dd/mm/yyyy')) as requestDetails  from terr_outlook_edit join user_master on user_id=requested_by where  ts_code=? and null_or_empty(time_out_flag)";

		public static final String GET_EDIT_CHECK= "select case when approved_start_dt is null then false  when now () BETWEEN approved_start_dt AND approved_end_dt then true else false end from terr_outlook_edit where  ts_code=? and null_or_empty(time_out_flag)";

		public static final String GET_DETAIL = "select territory_code as territorycode,concat(pol,'-',portname) as location,Upper(to_char(to_date (month, 'MM'), 'Month')) as month,year as year,region as region from territory_outlook_hdr join port_master on portcode=(select get_port_isocode(pol))  where ts_code=?";

}
