package com.feedertech.commercial.bunkerPlattReport;

public class BunkerPlattReportQueryUtil {

//	public static final String VIEW_LIST = "select bunker_code as bunkerCode,port as port,to_char(from_date,'dd/mm/yyyy') as date, high_sulphur as highsulphur,low_sulphur as lowsulphur,mgo_sulphur as mgosulphur from bunker_platts  join port_master p on p.port_code=bunker_platts.port";

	public static final String VIEW_LIST = "with bunker_rt as("
			+ "select bunker_code as bunkerCode, port as port ,from_date , high_sulphur as highsulphur,mgo_sulphur as mgosulphur ,low_sulphur as lowsulphur,mgo_high_sulphur  as mgohighsulphur,(null_or_empty(sulphur_mgo,'0')::numeric) as sulphurmgo,(null_or_empty(mops_sulphur,'0')::numeric) as mopssulphur,(null_or_empty(go_ppm_sulphur,'0')::numeric) as goppmsulphur    from bunker_platts  order by port,from_date desc,created_on desc"
			+ ") 	"
			+ "select bunkerCode, port as port ,to_char(from_date,'dd/mm/yyyy') as date , highsulphur, mgosulphur ,  lowsulphur,mgohighsulphur,sulphurmgo,mopssulphur,goppmsulphur,"
			+ ""
			+ "case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 then (b1.lowsulphur::numeric - ((select b2.lowsulphur::numeric from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date and null_or_empty(b2.lowsulphur)=false order by b2.from_date desc limit 1))::numeric)::int::text else '0' end lowsulphurdiffStatus ,"
			+ ""
			+ " case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 then (b1.highsulphur::numeric-((select b2.highsulphur from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date and null_or_empty(b2.highsulphur)=false order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end highsulphurdiffStatus,"
			+ ""
			+ " case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 then (b1.mgosulphur::numeric-((select b2.mgosulphur from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date and null_or_empty(b2.mgosulphur)=false order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end mgosulphurdiffStatus,"
			+ ""
			+ " case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 then (b1.mgohighsulphur::numeric-((select b2.mgohighsulphur from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date and null_or_empty(b2.mgohighsulphur)=false order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end mgohighsulphurdiffStatus, "
			+ ""
			+ " case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 then (null_or_empty(b1.sulphurmgo,'0')::numeric-((select null_or_empty(b2.sulphurmgo,'0') from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date  order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end sulphurmgodiffStatus,"
			+ ""
			+ " case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 then (null_or_empty(b1.mopssulphur,'0')::numeric-((select null_or_empty(b2.mopssulphur,'0') from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date  order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end mopssulphurdiffStatus,"
			+ ""
			+ " case when (select count(*) from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date )>0 then (null_or_empty(b1.goppmsulphur,'0')::numeric-((select null_or_empty(b2.goppmsulphur,'0') from bunker_rt b2 where b2.port =b1.port and b2.from_date<b1.from_date  order by b2.from_date desc limit 1 ))::numeric)::int::text else '0' end goppmsulphurdiffStatus "
			+ ""
			+ " from bunker_rt b1 where 1=1  ";
}
