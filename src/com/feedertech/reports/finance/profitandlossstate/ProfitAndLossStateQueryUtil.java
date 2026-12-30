package com.feedertech.reports.finance.profitandlossstate;

public class ProfitAndLossStateQueryUtil {
	
	public static String weeklist="select week_no as id,week_no as text from week_date where fin_year_id in ('2023')";
	
	public static String weeklistmonthwise="select week_no as id,week_no as text from week_date where fin_year_id in ('2023')";
	
	public static String vesselist="select distinct v.vessel_code as id,v.vessel_name as text from vessel_master v inner join pl_completed_voyages p on p.vessel_name=v.vessel_name";
	
	public static String voyagelist="select distinct voyage_id as id,voyage_id as text from voyage v inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join pl_completed_voyages p on p.vessel_name=vm.vessel_name where vessel_id=?";
	
	public static String voyagelistsectorwise="select voyage_id as id,voyage_id as text from voyage where sector_id=? order by sch_start_date";
	
	public static String sectorlistyear="select distinct sector_id as id,sector_id as text  from pl_completed_voyages where year in (?) ";
	public static String sectorlistmonth="select distinct sector_id as id,sector_id as text  from pl_completed_voyages  ";
	public static String sectorlistweek="select distinct sector_id as id,sector_id as text  from pl_completed_voyages  ";
	public static String sectorlistyearmonth="select distinct sector_id as id,sector_id as text  from pl_completed_voyages ";
	public static String sectorlistyearweek="select distinct sector_id as id,sector_id as text  from pl_completed_voyages ";
	public static String sectorlistmonthweek="select distinct sector_id as id,sector_id as text  from pl_completed_voyages ";
	
	public static final String savemonthwise = "insert into sector_monthwise (month,year,categoty,value,company,created_by,created_dt) "
			+ "values (?,?,?,?,?,?,now())";

	
	public static String vesselistyear="select distinct v.vessel_code as id,v.vessel_name as text from vessel_master v inner join pl_completed_voyages p on p.vessel_name=v.vessel_name where year in (?) ";
	public static String vesselistmonth="select distinct v.vessel_code as id,v.vessel_name as text from vessel_master v inner join pl_completed_voyages p on p.vessel_name=v.vessel_name  ";
	public static String vesselistweek="select distinct v.vessel_code as id,v.vessel_name as text from vessel_master v inner join pl_completed_voyages p on p.vessel_name=v.vessel_name  ";
	public static String vesselistyearmonth="select distinct v.vessel_code as id,v.vessel_name as text from vessel_master v inner join pl_completed_voyages p on p.vessel_name=v.vessel_name ";
	public static String vesselistyearweek="select distinct v.vessel_code as id,v.vessel_name as text from vessel_master v inner join pl_completed_voyages p on p.vessel_name=v.vessel_name ";
	public static String vesselistmonthweek="select distinct v.vessel_code as id,v.vessel_name as text from vessel_master v inner join pl_completed_voyages p on p.vessel_name=v.vessel_name ";
	
	public static String voyageyear=""
			+ "select distinct pl.voyage_no as id, pl.voyage_no as text from pl_completed_voyages pl "
			+ "	inner join vessel_master vm on vm.vessel_name = pl.vessel_name "
			+ "	inner join voyage v on v.vessel_id = vm.vessel_code ";	
	public static String voyagemonth= "select distinct pl.voyage_no as id, pl.voyage_no as text from pl_completed_voyages pl "
			+ "	inner join vessel_master vm on vm.vessel_name = pl.vessel_name "
			+ "	inner join voyage v on v.vessel_id = vm.vessel_code ";	
	public static String voyageweek="select distinct pl.voyage_no as id, pl.voyage_no as text from pl_completed_voyages pl "
			+ "	inner join vessel_master vm on vm.vessel_name = pl.vessel_name "
			+ "	inner join voyage v on v.vessel_id = vm.vessel_code ";	
	public static String voyageyearmonth="select distinct pl.voyage_no as id, pl.voyage_no as text from pl_completed_voyages pl "
			+ "	inner join vessel_master vm on vm.vessel_name = pl.vessel_name "
			+ "	inner join voyage v on v.vessel_id = vm.vessel_code ";	
	public static String voyageyearweek="select distinct pl.voyage_no as id, pl.voyage_no as text from pl_completed_voyages pl "
			+ "	inner join vessel_master vm on vm.vessel_name = pl.vessel_name "
			+ "	inner join voyage v on v.vessel_id = vm.vessel_code ";	
	public static String voyagemonthweek="select distinct pl.voyage_no as id, pl.voyage_no as text from pl_completed_voyages pl "
			+ "	inner join vessel_master vm on vm.vessel_name = pl.vessel_name "
			+ "	inner join voyage v on v.vessel_id = vm.vessel_code ";	
	
	public static String sectorlistall="select sector_code as id,sector_code as text from sector_master where sector_code not in('TESE','NESE')";

	
	public static String GET_SECTOR_WISE="";
	
	 


}
