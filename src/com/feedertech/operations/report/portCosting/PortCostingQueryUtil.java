package com.feedertech.operations.report.portCosting;

public class PortCostingQueryUtil {

	public final static String GET_VESSEL = "select distinct id,text,vessel_name,vesselCode from (select distinct v.vessel_code as id , v.vessel_code || '-' || v.vessel_name as text, "
			+ " v.vessel_name, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, "
			+ " sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code "
			+ " and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ?  "
			+ " union "
			+ " select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text,v.vessel_name, v.vessel_code as vesselCode from voyage_POL_POD_SEQ a, "
			+ " vessel_master v, vessel_service_master vsm,sector_master sm  where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code "
			+ " and vsm.sector_code = 'ADHOC1' )temp  order by id";

	
	public final static String GET_VESSEL_SIN_FDR = "select distinct id,text,vessel_name,vesselCode from (select distinct v.vessel_code as id , v.vessel_code || '-' || v.vessel_name as text, "
			+ " v.vessel_name, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, "
			+ " sector_master sm, voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code "
			+ " and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')) or (from_port_id in ('MYPKG') or to_port_id in  ('MYPKG')))"
			+ " and  voy.vessel_id=v.vessel_code and ur.form_code = ? and ur.user_id = ?  "
			+ " union "
			+ " select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text,v.vessel_name, v.vessel_code as vesselCode from voyage_POL_POD_SEQ a, "
			+ " vessel_master v, vessel_service_master vsm,sector_master sm  where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code "
			+ " and v.vessel_code = 'NWIN' union  select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text,v.vessel_name, v.vessel_code as vesselCode "
			+ " from voyage_POL_POD_SEQ a,  vessel_master v, vessel_service_master vsm,sector_master sm  where a.vessel_id = v.vessel_code "
			+ " and vsm.vessel_code = v.vessel_code  and vsm.sector_code = 'GALEX' )temp "
			+ " where temp.id in (select vessel_id from voyage where sch_end_date::date > (current_date - INTERVAL '12 months')::date) "
			+ " order by id";

	public final static String GET_VESSEL_SIN_FDR_FOR_JEASON = "select distinct id,text,vessel_name,vesselCode from (select distinct v.vessel_code as id , v.vessel_code || '-' || v.vessel_name as text, "
			+ " v.vessel_name, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, "
			+ " sector_master sm, voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code "
			+ " and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')) or (from_port_id in ('MYPKG','KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN') or to_port_id in  ('MYPKG','KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) or null_or_empty(mktg_flag,'')='SIN-MKTG' )"
			+ " and  voy.vessel_id=v.vessel_code and ur.form_code = ? and ur.user_id = ?  "
			+ " union "
			+ " select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text,v.vessel_name, v.vessel_code as vesselCode "
			+ " from voyage_POL_POD_SEQ a inner join  vessel_master v on a.vessel_id = v.vessel_code  inner join vessel_service_master vsm on vsm.vessel_code = v.vessel_code "
			+ " inner join sector_master sm on vsm.sector_code=sm.sector_code where v.vessel_code = 'NWIN' "
			+ " union "
			+ " select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text,v.vessel_name, v.vessel_code as vesselCode"
			+ " from voyage_POL_POD_SEQ a inner join  vessel_master v on a.vessel_id = v.vessel_code  inner join vessel_service_master vsm on vsm.vessel_code = v.vessel_code"
			+ " inner join sector_master sm on vsm.sector_code=sm.sector_code where (vsm.sector_code in ('CIX','GALEX','ADHOC','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','FAS','COSMOS','FMS') ))temp "
			+ " where temp.id in (select vessel_id from voyage where sch_end_date::date > (current_date - INTERVAL '18 months')::date) "
			+ " order by id";
	
	public final static String GET_VESSEL_MY_FDR = "select distinct id,text,vessel_name,vesselCode from (select distinct v.vessel_code as id , v.vessel_code || '-' || v.vessel_name as text, "
			+ " v.vessel_name, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, "
			+ " sector_master sm, voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code "
			+ " and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG')))"
			+ " and  voy.vessel_id=v.vessel_code and ur.form_code = ? and ur.user_id = ?  "
			+ " union "
			+ " select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text,v.vessel_name, v.vessel_code as vesselCode from voyage_POL_POD_SEQ a, "
			+ " vessel_master v, vessel_service_master vsm,sector_master sm  where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code "
			+ " and vsm.sector_code = 'ADHOC1' )temp "
			+ " where temp.id in (select vessel_id from voyage where sch_end_date::date > (current_date - INTERVAL '18 months')::date) "
			+ " order by id";	
	
	public final static String GET_VESSEL_MALAYSIA = "select distinct id,text,vessel_name,vesselCode from (select distinct v.vessel_code as id , v.vessel_code || '-' || v.vessel_name as text, "
			+ " v.vessel_name, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, "
			+ " sector_master sm, voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur  inner join employee_master emp on emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code "
			+ " and voy.company_wise = 'C0028' and  voy.vessel_id=v.vessel_code and ur.form_code = ? and ur.user_id = ?  "
			+ " union "
			+ " select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text,v.vessel_name, v.vessel_code as vesselCode from voyage_POL_POD_SEQ a, "
			+ " vessel_master v, vessel_service_master vsm,sector_master sm  where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code "
			+ " and vsm.sector_code = 'ADHOC1' )temp "
			+ " where temp.id in (select vessel_id from voyage where sch_end_date::date > (current_date - INTERVAL '18 months')::date) "
			+ " order by id";
	public final static String GET_VOYAGE = "select voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  from voyage where vessel_id = ? order by voyage_id";
	
	public final static String GET_VOYAGE_SIN_USER = "select voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  from voyage where vessel_id = ? "
			+ " and	voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA'))) order by voyage_id";
	
	public final static String GET_VOYAGE_MY_USER = "select voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  from voyage where vessel_id = ? "
			+ " and	voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG'))) order by voyage_id";



	public final static String sGetPortCostingValues =

	"select vm.vessel_name as vessel,v.TO_PORT as PORT,to_char(v.vessel_arrived_harbour,'dd/mm/yyyy hh24:mi') as vessel_arrived_harbour,"
			+ "   to_char(v.berthed,'dd/mm/yyyy hh24:mi')as berthed, to_char(d.bosp_dt,'dd/mm/yyyy hh24:mi') as DEPARTURE_DT, "
			+ "  change(d.hatch_cover_moves) as hatch_cover_moves,change(nvl(d.GEAR_BOX,'0')) as GEAR_BOX,v.no_of_tugs as no_of_tugs,d.Tugs_For_Sailing as Tugs_For_Sailing,"
			+ "(select sum(TOTAL_WEIGHT) from loading_summary where voyage_id= v.VOYAGE_ID and pol = v.TO_PORT  and PORT_SEQUENCE = v.PORT_SEQUENCE and APPROVED_DT is not null) "
			+ "as LOAD_TONS,  "
			+ " (select sum(TOTAL_WEIGHT) from loading_summary where voyage_id= v.VOYAGE_ID and pod = v.TO_PORT  and APPROVED_DT is not null) as DISCHARGE_TONS,   "
			+ "  nvl(PORT_TARIFF_HDR.AMT_USD,0) as AMT_USD,nvl(PORT_TARIFF_HDR.EXG_RATE,0) as EXG_RATE, "
			+ "  '0' as LIGHT_DUES,'0' as LIGHT_DUES_CARGO,'' as OHTER_INFO, "
			+ " CONCAT((case when (v.COMMENTS = ' ' or v.COMMENTS is null) then '-' else concat('Arrival Remarks: ', v.COMMENTS) end),"
			+ " (case when (d.REMARKS  = ' ' or d.REMARKS  is null) then '-' else concat(' Departure Remarks: ', d.REMARKS) end)) as REMARKS from "
			+ "  vessel_departure_hdr d, vessel_master vm, Vessel_Arrival_Hdr v left outer join "
			+ " PORT_TARIFF_HDR on PORT_TARIFF_HDR.VOYAGE_ID = v.VOYAGE_ID and "
			+ "  PORT_TARIFF_HDR.PORT_SEQUENCE = v.PORT_SEQUENCE where  v.VESSEL=vm.VESSEL_CODE "
			+ "  and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID= ? order by  v.PORT_SEQUENCE::int ";


	public static final String GET_VESSEL_USER_AND_SECTOR = " select distinct id,text,vessel_name,vesselCode from (select distinct v.vessel_code as id , v.vessel_code || '-' || v.vessel_name as text, v.vessel_name, v.vessel_code as vesselCode "
			+ " from vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? "
			+ " and  vsm.sector_code in ('SMX','COSMOS'))temp  order by id ";

}
