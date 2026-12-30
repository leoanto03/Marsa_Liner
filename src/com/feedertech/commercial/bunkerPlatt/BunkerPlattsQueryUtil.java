package com.feedertech.commercial.bunkerPlatt;

public class BunkerPlattsQueryUtil {
	public static final String UPDATE_TENDER_CALENDAR_STATUS = "update tender_calendar set status = 'false' where tender_calendar_id = ? ";

	public static final String GENERATE_CODE ="SELECT CASE WHEN MAX(bunker_code) IS NULL  THEN 'BP00001' ELSE rpad(MAX(bunker_code),2,'BP')|| lpad(cast(cast((SUBSTRING(MAX(bunker_code),3)) as int)+1  as text),5,'0') END as bunker_code FROM bunker_platts";

	public static final String Editfilename = "select file_name   from databank_files where bunker_code=?";
	public static  String EDIT = "select bunker_code as bunkerCode, port as port ,to_char(from_date,'dd/mm/yyyy') as date , high_sulphur as highsulphur,mgo_sulphur as mgsulphur ,low_sulphur as lowsulphur,sulphur_mgo as sulphurmgo,mgo_high_sulphur as mgohighsulphur, mops_sulphur as mopssulphur,go_ppm_sulphur as goppmsulphur from bunker_platts   where bunker_code=?";

	public static  String UPDATE_TENDER_CALENDAR = "update bunker_platts set mgo_high_sulphur= ?,sulphur_mgo = ? ,mops_sulphur = ?,go_ppm_sulphur = ?,bunker_code = ? ,port = ? ,from_date = to_date(?,'dd/mm/yyyy')  ,high_sulphur = ?,low_sulphur=?,mgo_sulphur=? ,modified_by =? ,modified_on= now()  where bunker_code = ?";

	public static  String DELETE_TENDER_CALENDAR = "DELETE  FROM tender_calendar  WHERE tender_calendar_id=?";

//	public static  String GET_TENDER_LIST = "select bunker_code as bunkerCode, port as port ,to_char(from_date,'dd/mm/yyyy') as date , high_sulphur as highsulphur,mgo_sulphur as mgsulphur ,low_sulphur as lowsulphur from bunker_platts  order by bunkerCode";

	public static final String get_count = "select count(*) from bunker_platts where port=? and from_date::date=to_date(?,'dd/mm/yyyy') ";
	
	public static final String get_bp_count = "select count(*) from bunker_platts where from_date::date=to_date(?,'dd/mm/yyyy') ";

	public static String GET_TENDER_LIST = "with bunker_rt as(select bunker_code as bunkerCode, port as port ,from_date , null_or_empty(high_sulphur,'0') as highsulphur,null_or_empty(mgo_sulphur,'0') as mgsulphur ,null_or_empty(low_sulphur,'0') as lowsulphur,null_or_empty(mgo_high_sulphur,'0')  as mgohighsulphur,"
			+ " null_or_empty(sulphur_mgo,'0') as sulphurmgo,null_or_empty(mops_sulphur,'0') as mopssulphur,null_or_empty(go_ppm_sulphur,'0') as goppmsulphur     from bunker_platts  order by port,from_date desc,created_on desc)   "
			+ "	 select bunkerCode, port as port ,to_char(from_date,'dd/mm/yyyy') as date , highsulphur, mgsulphur ,  lowsulphur,mgohighsulphur,sulphurmgo,mopssulphur,goppmsulphur,"
			+ "	 case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 "
			+ "	 then (b1.lowsulphur::numeric-((select b2.lowsulphur from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end lowsulphurdiffStatus, 	"
			+ "	  case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 "
			+ "	 then (b1.highsulphur::numeric-((select b2.highsulphur from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end highsulphurdiffStatus,"
			+ "	 case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 "
			+ "	 then (b1.mgsulphur::numeric-((select b2.mgsulphur from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end mgsulphurdiffStatus,"
			+ " case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0"
			+ "	 then (b1.mgohighsulphur::numeric-((select b2.mgohighsulphur from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end mgohighsulphurdiffStatus, "
			+ "   case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0	 then (null_or_empty(b1.sulphurmgo,'0')::numeric-((select null_or_empty(b2.sulphurmgo,'0') from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end sulphurmgodiffStatus,"
			+ "   case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0	 then (null_or_empty(b1.mopssulphur,'0')::numeric-((select null_or_empty(b2.mopssulphur,'0') from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end mopssulphurdiffStatus,"
			+ "   case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0	 then (null_or_empty(b1.goppmsulphur,'0')::numeric-((select null_or_empty(b2.goppmsulphur,'0') from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end goppmsulphurdiffStatus"
			+ " from bunker_rt b1 where port = 'AEFUJ'  ";
	
//	public static String GET_TENDER_LIST = "select from_date,to_char(from_date,'dd/mm/yyyy') as date, string_agg(port, '-') as port,  string_agg(null_or_empty(high_sulphur,'0'), '-') as highsulphur, "
//			+ " string_agg(null_or_empty(mgo_sulphur,'0') , '-')as mgsulphur , string_agg(null_or_empty(low_sulphur,'0'), '-') as lowsulphur, "
//			+ " string_agg(null_or_empty(mgo_high_sulphur,'0'), '-')  as mgohighsulphur, string_agg(null_or_empty(sulphur_mgo,'0'), '-') as sulphurmgo, "
//			+ " string_agg(null_or_empty(mops_sulphur,'0'), '-') as mopssulphur, string_agg(null_or_empty(go_ppm_sulphur,'0'), '-') as goppmsulphur    "
//			+ " from bunker_platts WHERE port IN ('AEFUJ', 'PSA', 'CICT', 'JCT' , 'BMCT' , 'ESALG') and from_date >= to_timestamp('01/07/2019','dd/mm/yyyy') group by from_date  order by from_date desc";
	
	public static  String ADD_TENDER_CALENDAR = "insert into bunker_platts(bunker_code,port,from_date,high_sulphur,low_sulphur,mgo_sulphur,mgo_high_sulphur,sulphur_mgo,mops_sulphur,go_ppm_sulphur,bio_fuel,bio_fuel_vlsfo_ucome,bio_fuel_vlsfo_fame,created_by,created_on)  "
			+ " values (?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,?,?,?,now())";
	
	public static  String ADD_TENDER_CALENDAR_NEW = "insert into bunker_platts(bunker_code,port,from_date,low_sulphur,high_sulphur,mgo_sulphur,sulphur_mgo,created_by,created_on) values (?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,now())";
	
	public static final String get_count_SPCL_PORT = "select count(*) from bunker_platts_special_calculation where port=? ";

	public static  String ADD_SPECIAL_PORT = "INSERT INTO bunker_platts_special_calculation (port, from_date, to_date, term_deal_jea1, term_deal_jea2, term_deal_jeddah, cochin_duty_paid, vizag_duty_paid, cochin_duty_paid_per, created_by, created_dt, modified_by, modified_dt) VALUES(?, to_date(?,'dd/mm/yyyy'), to_date(?,'dd/mm/yyyy'), ?, ?, ?, ?, ?, ?, ?, now(), '', null);";
	
	
	public static String select_previous_id = "SELECT  case when (select max(bunker_code)from bunker_platts where bunker_code~*?)"
				+"	 is null then '00001' ELSE   lpad(cast(cast((SUBSTRING((select max(bunker_code) from bunker_platts where bunker_code~*?),2)) "
				+"		 as int)+1  as text),4,'0')  END";

	public static String delete="delete from bunker_platts where bunker_code=?";

	public static String INSERT_FILES="insert into databank_files(bunker_code,file_name,file_path) values(?,?,?)";

	
	public static String deletedatabankfile="delete from databank_files where bunker_code=?;";

	public static final String qtyAEFUJ = "	select  low_sulphur::numeric(10,2)  as lowsulpharQtyAefuj,to_char(from_date,'dd/mm/yyyy') as date1 from bunker_platts  where get_port_iso(port)='AEFUJ' and from_date between  current_date - interval '21 days' and current_date  order by from_date ";

	public static final String qtyPSA = "select low_sulphur::numeric(10,2)  as lowsulpharQtyPsa,to_char(from_date,'dd/mm/yyyy') as date1 from bunker_platts  where get_port_iso(port)='SGSIN' and from_date between  current_date - interval '21 days' and current_date  order by from_date ";
	
	public static final String qtyINNSA = "select low_sulphur::numeric(10,2)  as lowsulpharQtyInnsa,to_char(from_date,'dd/mm/yyyy') as date1 from bunker_platts  where get_port_iso(port)='INNSA' and from_date between  current_date - interval '21 days' and current_date  order by from_date ";
	
	public static final String qtyLKCMB = "select low_sulphur::numeric(10,2)  as lowsulpharQtyLkcmb,to_char(from_date,'dd/mm/yyyy') as date1 from bunker_platts  where get_port_iso(port)='LKCMB' and from_date between  current_date - interval '21 days' and current_date  order by from_date ";
	
	public static final String qtyESALG = "select low_sulphur::numeric(10,2)  as lowsulpharQtyEsalg,to_char(from_date,'dd/mm/yyyy') as date1 from bunker_platts  where get_port_iso(port)='ESALG' and from_date between  current_date - interval '21 days' and current_date  order by from_date ";
	
	public static final String qtyGIGIB = "select low_sulphur::numeric(10,2)  as lowsulpharQtyGigib,to_char(from_date,'dd/mm/yyyy') as date1 from bunker_platts  where get_port_iso(port)='GIGIB' and from_date between  current_date - interval '21 days' and current_date  order by from_date ";
	
	
	public static final String QTYAEFUJWEEKLY = "select avg(low_sulphur::numeric(10,2))::numeric(10,2)  as avgAefuj, to_CHAR(from_date ,'IW') as weekno from bunker_platts where port = 'AEFUJ' and to_CHAR(from_date ,'YY') = to_CHAR(now() ,'YY')\r\n" + 
			"group by to_CHAR(from_date ,'IW')   order by weekno ASC";
	public static final String QTYPSAWEEKLY = "select avg(low_sulphur::numeric(10,2))::numeric(10,2) as avgPsa, to_CHAR(from_date ,'IW') as weekno from bunker_platts where port = 'PSA' and to_CHAR(from_date ,'YY') = to_CHAR(now() ,'YY')\r\n" + 
			"group by to_CHAR(from_date ,'IW')   order by weekno ASC";

	public static final String GET_TENDER_LIST_PSA = "with bunker_rt as(select bunker_code as bunkerCode, port as port ,from_date , null_or_empty(high_sulphur,'0') as highsulphur,null_or_empty(mgo_sulphur,'0') as mgsulphur ,null_or_empty(low_sulphur,'0') as lowsulphur,null_or_empty(mgo_high_sulphur,'0')  as mgohighsulphur,"
			+ " null_or_empty(sulphur_mgo,'0') as sulphurmgo,null_or_empty(mops_sulphur,'0') as mopssulphur,null_or_empty(go_ppm_sulphur,'0') as goppmsulphur     from bunker_platts  order by port,from_date desc,created_on desc)   "
			+ "	 select bunkerCode, port as port ,to_char(from_date,'dd/mm/yyyy') as date , highsulphur, mgsulphur ,  lowsulphur,mgohighsulphur,sulphurmgo,mopssulphur,goppmsulphur,"
			+ "	 case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 "
			+ "	 then (b1.lowsulphur::numeric-((select b2.lowsulphur from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end lowsulphurdiffStatus, 	"
			+ "	  case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 "
			+ "	 then (b1.highsulphur::numeric-((select b2.highsulphur from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end highsulphurdiffStatus,"
			+ "	 case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 "
			+ "	 then (b1.mgsulphur::numeric-((select b2.mgsulphur from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end mgsulphurdiffStatus,"
			+ " case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0"
			+ "	 then (b1.mgohighsulphur::numeric-((select b2.mgohighsulphur from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end mgohighsulphurdiffStatus, "
			+ "   case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0	 then (null_or_empty(b1.sulphurmgo,'0')::numeric-((select null_or_empty(b2.sulphurmgo,'0') from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end sulphurmgodiffStatus,"
			+ "   case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0	 then (null_or_empty(b1.mopssulphur,'0')::numeric-((select null_or_empty(b2.mopssulphur,'0') from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end mopssulphurdiffStatus,"
			+ "   case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0	 then (null_or_empty(b1.goppmsulphur,'0')::numeric-((select null_or_empty(b2.goppmsulphur,'0') from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end goppmsulphurdiffStatus"
			+ " from bunker_rt b1 where port = 'PSA' ";

	public static final String GET_Port_Headers = " SELECT DISTINCT port FROM bunker_platts ";

	public static final String max_row = "select case when (max(id_no)::text<>'' and null_or_empty(max(id_no)::text) = false) then max(id_no) else 0 end as max from bunkerplatts_pdf";

	public static final String ADD_pdf_data = "Insert into bunkerplatts_pdf(port_abb,bunker_dt,fuel_rates) values(?,to_timestamp(?,'dd/mm/yyyy'),?)";

	public static final String update_pdf_data = "Update bunkerplatts_pdf set page_text = ? where id_no =?";

	public static final String mapped_list = "select to_char(bunker_dt,'dd/mm/yyyy') as bunker_date,bfm.port,string_agg(bp.port_abb, '-') as portabb,string_agg(bp.fuel_rates::varchar, '-') as fuelrates,string_agg(bfm.fuel_type, '-') as fueltype from bunkerplatts_pdf bp left join bunkerplatts_fuelcode_mapping bfm on bfm.port_abb = bp.port_abb where null_or_empty(bfm.port) = false and bunker_dt = to_timestamp(?,'dd/mm/yyyy') group by bunker_dt,bfm.port  order by bfm.port asc";

	public static String CHECK_PORT = "select count(*) from port_master where port_name = ? ";
	
	public static String GET_PORT_CHECK ="select port_name from port_master where port_name = ? ";	
	
	public static String sInsertAEFUJport="insert into bunker_platts_dtl(port,date,low_sulphur,high_sulphur,mgo_low_sulphur,mgo_high_sulphur,mgo5) values (?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?)";
	
	public static String sInsertpsaport="insert into bunker_platts_dtl(port,date,low_sulphur,high_sulphur,mgo_low_sulphur,mgo_high_sulphur,go_ppm_sulphur,mops_sulphur) values (?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?)";

	public static String GET_TENDER_LIST_NEW = " select string_agg(bunker_code, '-') bunkerCode, from_date,to_char(from_date,'dd/mm/yyyy') as date, string_agg(get_port_iso(port), '-') as port,  string_agg(null_or_empty(high_sulphur,'0'), '-') as highsulphur, string_agg(null_or_empty(mgo_sulphur,'0') , '-')as mgsulphur , string_agg(null_or_empty(low_sulphur,'0'), '-') as lowsulphur, string_agg(null_or_empty(mgo_high_sulphur,'0'), '-')  as mgohighsulphur, string_agg(null_or_empty(sulphur_mgo,'0'), '-') as sulphurmgo, string_agg(null_or_empty(mops_sulphur,'0'), '-') as mopssulphur, string_agg(null_or_empty(go_ppm_sulphur,'0'), '-') as goppmsulphur from bunker_platts WHERE get_port_iso(port) IN ('AEFUJ', 'SGSIN', 'INNSA', 'LKCMB' , 'ESALG' , 'GIGIB', 'INCOK')  ";

	public static String GET_TENDER_LIST_NEW_WITH_DIFFERENCE = " select string_agg(bunker_code, '-') bunkerCode, from_date,to_char(from_date,'dd/mm/yyyy') as date, string_agg(get_port_iso(port), '-') as port,  "
			+ " string_agg(null_or_empty(high_sulphur,'0'), '-') as highsulphur, "
			+ " string_agg(null_or_empty(mgo_sulphur,'0') , '-') as mgsulphur, "
			+ " string_agg(null_or_empty(low_sulphur,'0'), '-') as lowsulphur, "
			+ " string_agg(null_or_empty(mgo_high_sulphur,'0'), '-') as mgohighsulphur, "
			+ " string_agg(null_or_empty(sulphur_mgo,'0'), '-') as sulphurmgo, "
			+ " string_agg(null_or_empty(mops_sulphur,'0'), '-') as mopssulphur, "
			+ " string_agg(null_or_empty(go_ppm_sulphur,'0'), '-') as goppmsulphur, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.high_sulphur,'0')::numeric - ((select null_or_empty(b2.high_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  highsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mgo_sulphur,'0')::numeric - ((select null_or_empty(b2.mgo_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mgsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.low_sulphur,'0')::numeric - ((select null_or_empty(b2.low_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  lowsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mgo_high_sulphur,'0')::numeric - ((select null_or_empty(b2.mgo_high_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mgohighsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.sulphur_mgo,'0')::numeric - ((select null_or_empty(b2.sulphur_mgo,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  sulphurmgoDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mops_sulphur,'0')::numeric - ((select null_or_empty(b2.mops_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mopssulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.go_ppm_sulphur,'0')::numeric - ((select null_or_empty(b2.go_ppm_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  goppmsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then ((select null_or_empty(b2.mops_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 )::numeric)::text else '0' end,'0'), '#') as  mopssulphurPrevValue "
			+ " from bunker_platts b1 "
			+ " WHERE get_port_iso(port) IN ('AEFUJ', 'SGSIN', 'INNSA', 'LKCMB' , 'ESALG' , 'GIGIB', 'INCOK', 'GRPIR','TGLFW') ";
	
	public static String GET_TENDER_LIST_NEW_WITH_DIFFERENCE_MiddleEast = " select string_agg(bunker_code, '-') bunkerCode, from_date,to_char(from_date,'dd/mm/yyyy') as date, string_agg(null_or_empty(get_port_iso(port),port), '-') as port, string_agg(null_or_empty(high_sulphur,'0'), '-') as highsulphur, string_agg(null_or_empty(mgo_sulphur,'0') , '-') as mgsulphur, string_agg(null_or_empty(low_sulphur,'0'), '-') as lowsulphur, string_agg(null_or_empty(mgo_high_sulphur,'0'), '-') as mgohighsulphur, string_agg(null_or_empty(sulphur_mgo,'0'), '-') as sulphurmgo, string_agg(null_or_empty(mops_sulphur,'0'), '-') as mopssulphur, string_agg(null_or_empty(go_ppm_sulphur,'0'), '-') as goppmsulphur, string_agg(null_or_empty(bio_fuel,'0'), '-') as biofuel, string_agg(null_or_empty(bio_fuel_vlsfo_ucome,'0'), '-') as biofuelUcome, string_agg(null_or_empty(bio_fuel_vlsfo_fame,'0'), '-') as biofuelFame, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.high_sulphur,'0')::numeric - ((select null_or_empty(b2.high_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  highsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mgo_sulphur,'0')::numeric - ((select null_or_empty(b2.mgo_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mgsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.low_sulphur,'0')::numeric - ((select null_or_empty(b2.low_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  lowsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mgo_high_sulphur,'0')::numeric - ((select null_or_empty(b2.mgo_high_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mgohighsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.sulphur_mgo,'0')::numeric - ((select null_or_empty(b2.sulphur_mgo,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  sulphurmgoDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mops_sulphur,'0')::numeric - ((select null_or_empty(b2.mops_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mopssulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.go_ppm_sulphur,'0')::numeric - ((select null_or_empty(b2.go_ppm_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  goppmsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then ((select null_or_empty(b2.mops_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 )::numeric)::text else '0' end,'0'), '#') as  mopssulphurPrevValue, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.bio_fuel,'0')::numeric - ((select null_or_empty(b2.bio_fuel,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  biofuelDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.bio_fuel_vlsfo_ucome,'0')::numeric - ((select null_or_empty(b2.bio_fuel_vlsfo_ucome,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  biofuelUcomeDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.bio_fuel_vlsfo_fame,'0')::numeric - ((select null_or_empty(b2.bio_fuel_vlsfo_fame,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  biofuelFameDiff "
			+ " from bunker_platts b1 "
			+ " WHERE get_port_iso(port) IN ('AEFUJ', 'AEKLF', 'INNSA', 'LKCMB' , 'KWSAA' , '')  ";
	
	public static String GET_EXCEL_LIST_NEW_MiddleEast = " select string_agg(bunker_code, '-') bunkerCode, from_date,to_char(from_date,'dd/mm/yyyy') as date, string_agg(null_or_empty(get_port_iso(port),port), '-') as port, "
			+ "string_agg(null_or_empty(high_sulphur,'0'), '-') as highsulphur, string_agg(null_or_empty(mgo_sulphur,'0') , '-') as mgsulphur, string_agg(null_or_empty(low_sulphur,'0'), '-') as lowsulphur, "
			+ "string_agg(null_or_empty(mgo_high_sulphur,'0'), '-') as mgohighsulphur, string_agg(null_or_empty(sulphur_mgo,'0'), '-') as sulphurmgo, "
			+ "string_agg(null_or_empty(mops_sulphur,'0'), '-') as mopssulphur, string_agg(null_or_empty(go_ppm_sulphur,'0'), '-') as goppmsulphur, "
			+ "string_agg(null_or_empty(bio_fuel,'0'), '-') as biofuel, string_agg(null_or_empty(bio_fuel_vlsfo_ucome,'0'), '-') as biofuelUcome, "
			+ "string_agg(null_or_empty(bio_fuel_vlsfo_fame,'0'), '-') as biofuelFame "
			+ " from bunker_platts b1 "
			+ " WHERE get_port_iso(port) IN ('AEFUJ', 'AEKLF', 'INNSA', 'LKCMB' , 'KWSAA' , '')  ";

	public static String GET_TENDER_LIST_NEW_WITH_DIFFERENCE_AsiaPacific = " select string_agg(bunker_code, '-') bunkerCode, from_date,to_char(from_date,'dd/mm/yyyy') as date, string_agg(null_or_empty(get_port_iso(port),port), '-') as port, string_agg(null_or_empty(high_sulphur,'0'), '-') as highsulphur, string_agg(null_or_empty(mgo_sulphur,'0') , '-') as mgsulphur, string_agg(null_or_empty(low_sulphur,'0'), '-') as lowsulphur, string_agg(null_or_empty(mgo_high_sulphur,'0'), '-') as mgohighsulphur, string_agg(null_or_empty(sulphur_mgo,'0'), '-') as sulphurmgo, string_agg(null_or_empty(mops_sulphur,'0'), '-') as mopssulphur, string_agg(null_or_empty(go_ppm_sulphur,'0'), '-') as goppmsulphur, string_agg(null_or_empty(bio_fuel,'0'), '-') as biofuel, string_agg(null_or_empty(bio_fuel_vlsfo_ucome,'0'), '-') as biofuelUcome, string_agg(null_or_empty(bio_fuel_vlsfo_fame,'0'), '-') as biofuelFame, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.high_sulphur,'0')::numeric - ((select null_or_empty(b2.high_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  highsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mgo_sulphur,'0')::numeric - ((select null_or_empty(b2.mgo_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mgsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.low_sulphur,'0')::numeric - ((select null_or_empty(b2.low_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  lowsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mgo_high_sulphur,'0')::numeric - ((select null_or_empty(b2.mgo_high_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mgohighsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.sulphur_mgo,'0')::numeric - ((select null_or_empty(b2.sulphur_mgo,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  sulphurmgoDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mops_sulphur,'0')::numeric - ((select null_or_empty(b2.mops_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mopssulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.go_ppm_sulphur,'0')::numeric - ((select null_or_empty(b2.go_ppm_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  goppmsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then ((select null_or_empty(b2.mops_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 )::numeric)::text else '0' end,'0'), '#') as  mopssulphurPrevValue, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.bio_fuel,'0')::numeric - ((select null_or_empty(b2.bio_fuel,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  biofuelDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.bio_fuel_vlsfo_ucome,'0')::numeric - ((select null_or_empty(b2.bio_fuel_vlsfo_ucome,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  biofuelUcomeDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.bio_fuel_vlsfo_fame,'0')::numeric - ((select null_or_empty(b2.bio_fuel_vlsfo_fame,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  biofuelFameDiff "
			+ " from bunker_platts b1 "
			+ " WHERE ((get_port_iso(port) IN ('SGSIN', 'KRKAN', 'KRINC', 'CNSHA' , 'HKHKG' , 'OSAKA','JPFKY','KRPUS','CNZOS','AUMEL','AUSYD')) or "
			+ " (port IN ('SGSIN', 'KRKAN', 'KRINC', 'CNSHA' , 'HKHKG' , 'OSAKA','JPFKY','KRPUS','CNZOS','AUMEL','AUSYD'))) ";
	
	public static String GET_EXCEL_LIST_NEW_AsiaPacific = " select string_agg(bunker_code, '-') bunkerCode, from_date,to_char(from_date,'dd/mm/yyyy') as date, string_agg(null_or_empty(get_port_iso(port),port), '-') as port, "
			+ "string_agg(null_or_empty(high_sulphur,'0'), '-') as highsulphur, string_agg(null_or_empty(mgo_sulphur,'0') , '-') as mgsulphur, string_agg(null_or_empty(low_sulphur,'0'), '-') as lowsulphur, "
			+ "string_agg(null_or_empty(mgo_high_sulphur,'0'), '-') as mgohighsulphur, string_agg(null_or_empty(sulphur_mgo,'0'), '-') as sulphurmgo, "
			+ "string_agg(null_or_empty(mops_sulphur,'0'), '-') as mopssulphur, string_agg(null_or_empty(go_ppm_sulphur,'0'), '-') as goppmsulphur, "
			+ "string_agg(null_or_empty(bio_fuel,'0'), '-') as biofuel, string_agg(null_or_empty(bio_fuel_vlsfo_ucome,'0'), '-') as biofuelUcome, "
			+ "string_agg(null_or_empty(bio_fuel_vlsfo_fame,'0'), '-') as biofuelFame "
			+ " from bunker_platts b1 "
			+ " WHERE ((get_port_iso(port) IN ('SGSIN', 'KRKAN', 'KRINC', 'CNSHA' , 'HKHKG' , 'OSAKA','JPFKY','KRPUS','CNZOS','AUMEL','AUSYD')) or "
			+ " (port IN ('SGSIN', 'KRKAN', 'KRINC', 'CNSHA' , 'HKHKG' , 'OSAKA','JPFKY','KRPUS','CNZOS','AUMEL','AUSYD'))) ";

	public static String GET_TENDER_LIST_NEW_WITH_DIFFERENCE_Europe = " select string_agg(bunker_code, '-') bunkerCode, from_date,to_char(from_date,'dd/mm/yyyy') as date, string_agg(null_or_empty(get_port_iso(port),port), '-') as port, string_agg(null_or_empty(high_sulphur,'0'), '-') as highsulphur, string_agg(null_or_empty(mgo_sulphur,'0') , '-') as mgsulphur, string_agg(null_or_empty(low_sulphur,'0'), '-') as lowsulphur, string_agg(null_or_empty(mgo_high_sulphur,'0'), '-') as mgohighsulphur, string_agg(null_or_empty(sulphur_mgo,'0'), '-') as sulphurmgo, string_agg(null_or_empty(mops_sulphur,'0'), '-') as mopssulphur, string_agg(null_or_empty(go_ppm_sulphur,'0'), '-') as goppmsulphur, string_agg(null_or_empty(bio_fuel,'0'), '-') as biofuel, string_agg(null_or_empty(bio_fuel_vlsfo_ucome,'0'), '-') as biofuelUcome, string_agg(null_or_empty(bio_fuel_vlsfo_fame,'0'), '-') as biofuelFame, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.high_sulphur,'0')::numeric - ((select null_or_empty(b2.high_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  highsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mgo_sulphur,'0')::numeric - ((select null_or_empty(b2.mgo_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mgsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.low_sulphur,'0')::numeric - ((select null_or_empty(b2.low_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  lowsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mgo_high_sulphur,'0')::numeric - ((select null_or_empty(b2.mgo_high_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mgohighsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.sulphur_mgo,'0')::numeric - ((select null_or_empty(b2.sulphur_mgo,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  sulphurmgoDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mops_sulphur,'0')::numeric - ((select null_or_empty(b2.mops_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mopssulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.go_ppm_sulphur,'0')::numeric - ((select null_or_empty(b2.go_ppm_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  goppmsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then ((select null_or_empty(b2.mops_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 )::numeric)::text else '0' end,'0'), '#') as  mopssulphurPrevValue, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.bio_fuel,'0')::numeric - ((select null_or_empty(b2.bio_fuel,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  biofuelDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.bio_fuel_vlsfo_ucome,'0')::numeric - ((select null_or_empty(b2.bio_fuel_vlsfo_ucome,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  biofuelUcomeDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.bio_fuel_vlsfo_fame,'0')::numeric - ((select null_or_empty(b2.bio_fuel_vlsfo_fame,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  biofuelFameDiff "
			+ " from bunker_platts b1 "
			+ " WHERE ((get_port_iso(port) IN ('ESALG', 'GIGIB', 'BEANR', 'FRIRK' , 'ZADUR' , 'SEGOT','PLGDN','DEHAM','TRIST','ESLPA','PTLIS','TGLFW','MTMAR','GRPIR','NLRTM','FOBMED','','','')) "
			+ "or (port IN ('ESALG', 'GIGIB', 'BEANR', 'FRIRK' , 'ZADUR' , 'SEGOT','PLGDN','DEHAM','TRIST','ESLPA','PTLIS','TGLFW','MTMAR','GRPIR','NLRTM','FOBMED','','',''))) ";

	public static String GET_EXCEL_LIST_NEW_Europe = " select string_agg(bunker_code, '-') bunkerCode, from_date,to_char(from_date,'dd/mm/yyyy') as date, string_agg(null_or_empty(get_port_iso(port),port), '-') as port, "
			+ "string_agg(null_or_empty(high_sulphur,'0'), '-') as highsulphur, string_agg(null_or_empty(mgo_sulphur,'0') , '-') as mgsulphur, string_agg(null_or_empty(low_sulphur,'0'), '-') as lowsulphur, "
			+ "string_agg(null_or_empty(mgo_high_sulphur,'0'), '-') as mgohighsulphur, string_agg(null_or_empty(sulphur_mgo,'0'), '-') as sulphurmgo, "
			+ "string_agg(null_or_empty(mops_sulphur,'0'), '-') as mopssulphur, string_agg(null_or_empty(go_ppm_sulphur,'0'), '-') as goppmsulphur, "
			+ "string_agg(null_or_empty(bio_fuel,'0'), '-') as biofuel, string_agg(null_or_empty(bio_fuel_vlsfo_ucome,'0'), '-') as biofuelUcome, "
			+ "string_agg(null_or_empty(bio_fuel_vlsfo_fame,'0'), '-') as biofuelFame "
			+ " from bunker_platts b1 "
			+ " WHERE ((get_port_iso(port) IN ('ESALG', 'GIGIB', 'BEANR', 'FRIRK' , 'ZADUR' , 'SEGOT','PLGDN','DEHAM','TRIST','ESLPA','PTLIS','TGLFW','MTMAR','GRPIR','NLRTM','FOBMED','','','')) "
			+ "or (port IN ('ESALG', 'GIGIB', 'BEANR', 'FRIRK' , 'ZADUR' , 'SEGOT','PLGDN','DEHAM','TRIST','ESLPA','PTLIS','TGLFW','MTMAR','GRPIR','NLRTM','FOBMED','','',''))) ";
	
	public static String GET_TENDER_LIST_NEW_WITH_DIFFERENCE_America = " select string_agg(bunker_code, '-') bunkerCode, from_date,to_char(from_date,'dd/mm/yyyy') as date, string_agg(null_or_empty(get_port_iso(port),port), '-') as port, string_agg(null_or_empty(high_sulphur,'0'), '-') as highsulphur, string_agg(null_or_empty(mgo_sulphur,'0') , '-') as mgsulphur, string_agg(null_or_empty(low_sulphur,'0'), '-') as lowsulphur, string_agg(null_or_empty(mgo_high_sulphur,'0'), '-') as mgohighsulphur, string_agg(null_or_empty(sulphur_mgo,'0'), '-') as sulphurmgo, string_agg(null_or_empty(mops_sulphur,'0'), '-') as mopssulphur, string_agg(null_or_empty(go_ppm_sulphur,'0'), '-') as goppmsulphur, string_agg(null_or_empty(bio_fuel,'0'), '-') as biofuel, string_agg(null_or_empty(bio_fuel_vlsfo_ucome,'0'), '-') as biofuelUcome, string_agg(null_or_empty(bio_fuel_vlsfo_fame,'0'), '-') as biofuelFame, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.high_sulphur,'0')::numeric - ((select null_or_empty(b2.high_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  highsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mgo_sulphur,'0')::numeric - ((select null_or_empty(b2.mgo_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mgsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.low_sulphur,'0')::numeric - ((select null_or_empty(b2.low_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  lowsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mgo_high_sulphur,'0')::numeric - ((select null_or_empty(b2.mgo_high_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mgohighsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.sulphur_mgo,'0')::numeric - ((select null_or_empty(b2.sulphur_mgo,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  sulphurmgoDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.mops_sulphur,'0')::numeric - ((select null_or_empty(b2.mops_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  mopssulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.go_ppm_sulphur,'0')::numeric - ((select null_or_empty(b2.go_ppm_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  goppmsulphurDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then ((select null_or_empty(b2.mops_sulphur,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 )::numeric)::text else '0' end,'0'), '#') as  mopssulphurPrevValue, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.bio_fuel,'0')::numeric - ((select null_or_empty(b2.bio_fuel,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  biofuelDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.bio_fuel_vlsfo_ucome,'0')::numeric - ((select null_or_empty(b2.bio_fuel_vlsfo_ucome,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  biofuelUcomeDiff, "
			+ " string_agg(null_or_empty(case when (select count(*) from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0  then (null_or_empty(b1.bio_fuel_vlsfo_fame,'0')::numeric - ((select null_or_empty(b2.bio_fuel_vlsfo_fame,'0') from bunker_platts b2 where b2.port =b1.port and b2.from_date<b1.from_date order by b2.from_date desc limit 1 ))::numeric)::text else '0' end,'0'), '#') as  biofuelFameDiff "
			+ " from bunker_platts b1 "
			+ " WHERE ((get_port_iso(port) IN ('USLAX', 'USSFO', 'USNYC', 'ARBUE' , 'PECLL' , 'COCTG','USCHS','ECGYE','USHOU','ECLLD','UYMVD','CAMTR','USMSY','USORF','USPHL','SANTOS','USSEA','CAYVR',''))"
			+ " or (port IN ('USLAX', 'USSFO', 'USNYC', 'ARBUE' , 'PECLL' , 'COCTG','USCHS','ECGYE','USHOU','ECLLD','UYMVD','CAMTR','USMSY','USORF','USPHL','SANTOS','USSEA','CAYVR',''))) ";

	public static String GET_EXCEL_LIST_NEW_America = " select string_agg(bunker_code, '-') bunkerCode, from_date,to_char(from_date,'dd/mm/yyyy') as date, string_agg(null_or_empty(get_port_iso(port),port), '-') as port, "
			+ "string_agg(null_or_empty(high_sulphur,'0'), '-') as highsulphur, string_agg(null_or_empty(mgo_sulphur,'0') , '-') as mgsulphur, string_agg(null_or_empty(low_sulphur,'0'), '-') as lowsulphur, "
			+ "string_agg(null_or_empty(mgo_high_sulphur,'0'), '-') as mgohighsulphur, string_agg(null_or_empty(sulphur_mgo,'0'), '-') as sulphurmgo, "
			+ "string_agg(null_or_empty(mops_sulphur,'0'), '-') as mopssulphur, string_agg(null_or_empty(go_ppm_sulphur,'0'), '-') as goppmsulphur, "
			+ "string_agg(null_or_empty(bio_fuel,'0'), '-') as biofuel, string_agg(null_or_empty(bio_fuel_vlsfo_ucome,'0'), '-') as biofuelUcome, "
			+ "string_agg(null_or_empty(bio_fuel_vlsfo_fame,'0'), '-') as biofuelFame "
			+ " from bunker_platts b1 "
			+ " WHERE ((get_port_iso(port) IN ('USLAX', 'USSFO', 'USNYC', 'ARBUE' , 'PECLL' , 'COCTG','USCHS','ECGYE','USHOU','ECLLD','UYMVD','CAMTR','USMSY','USORF','USPHL','SANTOS','USSEA','CAYVR',''))"
			+ " or (port IN ('USLAX', 'USSFO', 'USNYC', 'ARBUE' , 'PECLL' , 'COCTG','USCHS','ECGYE','USHOU','ECLLD','UYMVD','CAMTR','USMSY','USORF','USPHL','SANTOS','USSEA','CAYVR',''))) ";
	
	public static String getExcelExportData = "  select string_agg(bunker_code, '-') bunkerCode, from_date,to_char(from_date,'dd/mm/yyyy') as date, string_agg(get_port_iso(port), '-') as port,  string_agg(null_or_empty(high_sulphur,'0'), '-') as highsulphur, string_agg(null_or_empty(mgo_sulphur,'0') , '-')as mgsulphur , string_agg(null_or_empty(low_sulphur,'0'), '-') as lowsulphur, string_agg(null_or_empty(mgo_high_sulphur,'0'), '-')  as mgohighsulphur, string_agg(null_or_empty(sulphur_mgo,'0'), '-') as sulphurmgo, string_agg(null_or_empty(mops_sulphur,'0'), '-') as mopssulphur, string_agg(null_or_empty(go_ppm_sulphur,'0'), '-') as goppmsulphur from bunker_platts WHERE get_port_iso(port) IN ('AEFUJ', 'SGSIN', 'INNSA', 'LKCMB' , 'ESALG' , 'GIGIB', 'INCOK')  and 1=1 and from_date::date>=to_date(?,'DD/MM/YYYY') and from_date::date<=to_date(?,'DD/MM/YYYY') group by from_date  order by from_date desc  ";
	
	
	
	public static final String getDays = "	select distinct from_date as date,to_char(from_date,'dd/mm/yyyy') as date1 from bunker_platts  where from_date between  current_date - interval '21 days' and current_date  order by from_date asc ";

	public static final String vlsfoqtyAEFUJOnDateCount = "select  count(*) from bunker_platts  where get_port_iso(port)='AEFUJ' and null_or_empty(low_sulphur)=false and low_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String vlsfoqtyPSAOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='SGSIN' and null_or_empty(low_sulphur)=false and low_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String vlsfoqtyINNSAOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='INNSA' and null_or_empty(low_sulphur)=false and low_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String vlsfoqtyLKCMBOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='LKCMB' and null_or_empty(low_sulphur)=false and low_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String vlsfoqtyESALGOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='ESALG' and null_or_empty(low_sulphur)=false and low_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String vlsfoqtyGIGIBOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='GIGIB' and null_or_empty(low_sulphur)=false and low_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";

	public static final String vlsfoqtyAEFUJOnDate = "select  low_sulphur::numeric(9,2) as vlsfoFUJ from bunker_platts  where get_port_iso(port)='AEFUJ' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String vlsfoqtyPSAOnDate = "select low_sulphur::numeric(9,2) as vlsfoSIN from bunker_platts  where get_port_iso(port)='SGSIN' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String vlsfoqtyINNSAOnDate = "select low_sulphur::numeric(9,2) as vlsfoMUM from bunker_platts  where get_port_iso(port)='INNSA' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String vlsfoqtyLKCMBOnDate = "select low_sulphur::numeric(9,2) as vlsfoCOL from bunker_platts  where get_port_iso(port)='LKCMB' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String vlsfoqtyESALGOnDate = "select low_sulphur::numeric(9,2) as vlsfoALG from bunker_platts  where get_port_iso(port)='ESALG' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String vlsfoqtyGIGIBOnDate = "select low_sulphur::numeric(9,2) as vlsfoGIB from bunker_platts  where get_port_iso(port)='GIGIB' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";

	
	public static final String hsfoqtyAEFUJOnDateCount = "select  count(*) from bunker_platts  where get_port_iso(port)='AEFUJ' and null_or_empty(high_sulphur)=false and high_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String hsfoqtyPSAOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='SGSIN' and null_or_empty(high_sulphur)=false and high_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String hsfoqtyINNSAOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='INNSA' and null_or_empty(high_sulphur)=false and high_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String hsfoqtyLKCMBOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='LKCMB' and null_or_empty(high_sulphur)=false and high_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String hsfoqtyESALGOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='ESALG' and null_or_empty(high_sulphur)=false and high_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String hsfoqtyGIGIBOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='GIGIB' and null_or_empty(high_sulphur)=false and high_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";

	public static final String hsfoqtyAEFUJOnDate = "select high_sulphur::numeric(9,2) as hsfoFUJ from bunker_platts  where get_port_iso(port)='AEFUJ' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String hsfoqtyPSAOnDate = "select high_sulphur::numeric(9,2) as hsfoSIN from bunker_platts  where get_port_iso(port)='SGSIN' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String hsfoqtyINNSAOnDate = "select high_sulphur::numeric(9,2) as hsfoMUM from bunker_platts  where get_port_iso(port)='INNSA' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String hsfoqtyLKCMBOnDate = "select high_sulphur::numeric(9,2) as hsfoCOL from bunker_platts  where get_port_iso(port)='LKCMB' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String hsfoqtyESALGOnDate = "select high_sulphur::numeric(9,2) as hsfoALG from bunker_platts  where get_port_iso(port)='ESALG' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String hsfoqtyGIGIBOnDate = "select high_sulphur::numeric(9,2) as hsfoGIB from bunker_platts  where get_port_iso(port)='GIGIB' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";


	public static final String mgoqtyAEFUJOnDateCount = "select  count(*) from bunker_platts  where get_port_iso(port)='AEFUJ' and null_or_empty(mgo_high_sulphur)=false and mgo_high_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String mgoqtyPSAOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='SGSIN' and null_or_empty(mgo_high_sulphur)=false and mgo_high_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String mgoqtyINNSAOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='INNSA' and null_or_empty(mgo_high_sulphur)=false and mgo_high_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String mgoqtyLKCMBOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='LKCMB' and null_or_empty(mgo_high_sulphur)=false and mgo_high_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String mgoqtyESALGOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='ESALG' and null_or_empty(mgo_high_sulphur)=false and mgo_high_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String mgoqtyGIGIBOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='GIGIB' and null_or_empty(mgo_high_sulphur)=false and mgo_high_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";

	public static final String mgoqtyAEFUJOnDate = "select mgo_high_sulphur::numeric(9,2) as mgoFUJ from bunker_platts  where get_port_iso(port)='AEFUJ' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String mgoqtyPSAOnDate = "select mgo_high_sulphur::numeric(9,2) as mgoSIN from bunker_platts  where get_port_iso(port)='SGSIN' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String mgoqtyINNSAOnDate = "select mgo_high_sulphur::numeric(9,2) as mgoMUM from bunker_platts  where get_port_iso(port)='INNSA' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String mgoqtyLKCMBOnDate = "select mgo_high_sulphur::numeric(9,2) as mgoCOL from bunker_platts  where get_port_iso(port)='LKCMB' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String mgoqtyESALGOnDate = "select mgo_high_sulphur::numeric(9,2) as mgoALG from bunker_platts  where get_port_iso(port)='ESALG' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String mgoqtyGIGIBOnDate = "select mgo_high_sulphur::numeric(9,2) as mgoGIB from bunker_platts  where get_port_iso(port)='GIGIB' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";


	public static final String lsmgoqtyAEFUJOnDateCount = "select  count(*) from bunker_platts  where get_port_iso(port)='AEFUJ' and null_or_empty(mgo_sulphur)=false and mgo_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String lsmgoqtyPSAOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='SGSIN' and null_or_empty(mgo_sulphur)=false and mgo_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String lsmgoqtyINNSAOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='INNSA' and null_or_empty(mgo_sulphur)=false and mgo_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String lsmgoqtyLKCMBOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='LKCMB' and null_or_empty(mgo_sulphur)=false and mgo_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String lsmgoqtyESALGOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='ESALG' and null_or_empty(mgo_sulphur)=false and mgo_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String lsmgoqtyGIGIBOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='GIGIB' and null_or_empty(mgo_sulphur)=false and mgo_sulphur::numeric(9,2)!=0 and from_date::date=to_date(?,'DD/MM/YYYY') ";

	public static final String lsmgoqtyAEFUJOnDate = "select mgo_sulphur::numeric(9,2) as lsmgoFUJ from bunker_platts  where get_port_iso(port)='AEFUJ' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String lsmgoqtyPSAOnDate = "select mgo_sulphur::numeric(9,2) as lsmgoSIN from bunker_platts  where get_port_iso(port)='SGSIN' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String lsmgoqtyINNSAOnDate = "select mgo_sulphur::numeric(9,2) as lsmgoMUM from bunker_platts  where get_port_iso(port)='INNSA' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String lsmgoqtyLKCMBOnDate = "select mgo_sulphur::numeric(9,2) as lsmgoCOL from bunker_platts  where get_port_iso(port)='LKCMB' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String lsmgoqtyESALGOnDate = "select mgo_sulphur::numeric(9,2) as lsmgoALG from bunker_platts  where get_port_iso(port)='ESALG' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String lsmgoqtyGIGIBOnDate = "select mgo_sulphur::numeric(9,2) as lsmgoGIB from bunker_platts  where get_port_iso(port)='GIGIB' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";


	public static final String mopsqtyAEFUJOnDateCount = "select  count(*) from bunker_platts  where get_port_iso(port)='AEFUJ' and null_or_empty(mops_sulphur)=false and mops_sulphur!='0' and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String mopsqtyPSAOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='SGSIN' and null_or_empty(mops_sulphur)=false and mops_sulphur!='0' and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String mopsqtyINNSAOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='INNSA' and null_or_empty(mops_sulphur)=false and mops_sulphur!='0' and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String mopsqtyLKCMBOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='LKCMB' and null_or_empty(mops_sulphur)=false and mops_sulphur!='0' and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String mopsqtyESALGOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='ESALG' and null_or_empty(mops_sulphur)=false and mops_sulphur!='0' and from_date::date=to_date(?,'DD/MM/YYYY') ";
	
	public static final String mopsqtyGIGIBOnDateCount = "select count(*) from bunker_platts  where get_port_iso(port)='GIGIB' and null_or_empty(mops_sulphur)=false and mops_sulphur!='0' and from_date::date=to_date(?,'DD/MM/YYYY') ";

	public static final String mopsqtyAEFUJOnDate = "select mops_sulphur::numeric(9,2) as mopsFUJ from bunker_platts  where get_port_iso(port)='AEFUJ' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String mopsqtyPSAOnDate = "select mops_sulphur::numeric(9,2) as mopsSIN from bunker_platts  where get_port_iso(port)='SGSIN' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String mopsqtyINNSAOnDate = "select mops_sulphur::numeric(9,2) as mopsMUM from bunker_platts  where get_port_iso(port)='INNSA' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String mopsqtyLKCMBOnDate = "select mops_sulphur::numeric(9,2) as mopsCOL from bunker_platts  where get_port_iso(port)='LKCMB' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String mopsqtyESALGOnDate = "select mops_sulphur::numeric(9,2) as mopsALG from bunker_platts  where get_port_iso(port)='ESALG' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";
	
	public static final String mopsqtyGIGIBOnDate = "select mops_sulphur::numeric(9,2) as mopsGIB from bunker_platts  where get_port_iso(port)='GIGIB' and from_date::date=to_date(?,'DD/MM/YYYY') order by from_date asc ";

	public static final String getDaysYearly = " select distinct from_date as date,to_char(from_date,'dd/mm/yyyy') as date1 from bunker_platts  where to_char(from_date,'YYYY')=? order by from_date asc ";

	public static final String delete_old_data = "delete from bunker_platts where from_date::date=to_date(?,'dd/mm/yyyy') ";

	public static final String get_Special_port_date = "SELECT port, to_char(from_date,'DD/MM/YYYY') as fromdate, to_char(to_date,'DD/MM/YYYY') as toDate, term_deal_jea1 as termDealT1, term_deal_jea2 as termDealT2, term_deal_jeddah as termDealJeddah,cochin_duty_paid as cochinDutyPaidValue, vizag_duty_paid as vizagDutyPaidValue, cochin_duty_paid_per as cochinDutyPaidPerc FROM bunker_platts_special_calculation where port=?;";

	public static String delete_special_port = "delete from bunker_platts_special_calculation where port=?";

	public static String getBunker_List = " select bunker_code bunkerCode,port,to_char(from_date,'dd/mm/yyyy') fromDate,low_sulphur lowsulphur,high_sulphur highsulphur,mgo_sulphur mgsulphur,mgo_high_sulphur mgohighsulphur,sulphur_mgo sulphurmgo,mops_sulphur mopssulphur,go_ppm_sulphur goppmsulphur "
			+ " from  bunker_platts order by bunker_code asc ";
}
