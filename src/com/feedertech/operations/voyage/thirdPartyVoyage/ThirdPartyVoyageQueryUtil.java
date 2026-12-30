package com.feedertech.operations.voyage.thirdPartyVoyage;

public class ThirdPartyVoyageQueryUtil {

	public static final String GET_VOYAGE_LIST = " select   v.voyage_id as voyageId  from   voyage v   where "
			+ " upper(v.third_party)='T' ";

	public static final String GET_THIRD_PARTY_VOYAGE_LIST = "select "
			+ "v.voyage_id as voyageId,ve.vessel_name as vesselName,ac.activity_name activityName, "
			+ "to_char(v.sch_start_date,'dd/mm/yyyy hh24:mm') as schStartDate, " + "to_char(v.sch_end_date,'dd/mm/yyyy hh24:mm') as schEndDate, "
			+ "s.sector_name as sectorName, " + "s.sector_code as sectorId, " + "vessel_code vesselCode, v.vessel_optr as vesselOperator " + "from "
			+ "voyage v,sector_master s,vessel_master ve , VIEW_USER_RIGHTS_FOR_LIST ur,activity_master ac  " + "where "
			+ "v.sector_id = s.sector_code and " + "v.vessel_id = ve.vessel_code and ur.company_code = s.sec_company_code  and "
			+ "v.activity_code=ac.activity_code and " + " v.third_party = 'T'  and v.created_date is not null and ur.form_code = ? and ur.user_id = ? ";


	public static final String GET_THIRD_PARTY_VOYAGE_LIST_SINGAPORE_OLD = "select "
			+ " v.voyage_id as voyageId,ve.vessel_name as vesselName,ac.activity_name activityName,"
			+ " to_char(v.sch_start_date,'dd/mm/yyyy hh24:mm') as schStartDate,  to_char(v.sch_end_date,'dd/mm/yyyy hh24:mm') as schEndDate," 
			+ " s.sector_name as sectorName,  s.sector_code as sectorId,  vessel_code vesselCode, v.vessel_optr as vesselOperator  from  "
			+ " voyage v,sector_master s,vessel_master ve ,activity_master ac,VIEW_USER_RIGHTS_FOR_LIST ur inner join employee_master emp on  emp.emp_id = ur.user_id  where "
			+ " v.sector_id = s.sector_code and  v.vessel_id = ve.vessel_code and ve.vessel_code=v.vessel_id and v.company_wise = emp.company_code  and "
			+ " v.activity_code=ac.activity_code and   v.third_party = 'T'  and v.created_date is not null and ur.form_code = ?  and ur.user_id = ?";
	
	public static final String GET_THIRD_PARTY_VOYAGE_LIST_SINGAPORE = "select distinct "
			+ " v.voyage_id as voyageId,ve.vessel_name as vesselName,ac.activity_name activityName,"
			+ " to_char(v.sch_start_date,'dd/mm/yyyy hh24:mm') as schStartDate,  to_char(v.sch_end_date,'dd/mm/yyyy hh24:mm') as schEndDate," 
			+ " s.sector_name as sectorName,  s.sector_code as sectorId,  vessel_code vesselCode, v.vessel_optr as vesselOperator,v.created_date  from  "
			+ " voyage v,sector_master s,vessel_master ve ,activity_master ac,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on  emp.emp_id = ur.user_id  where "
			+ " v.sector_id = s.sector_code and  v.vessel_id = ve.vessel_code and ve.vessel_code=v.vessel_id "
			+ " and (v.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA'))) or v.sector_id in('GALEX')) and "
			+ " v.activity_code=ac.activity_code and   v.third_party = 'T'  and v.created_date is not null and ur.form_code = ?  and ur.user_id = ?";
	
	public static final String GET_THIRD_PARTY_VOYAGE_LIST_MY = "select "
			+ " v.voyage_id as voyageId,ve.vessel_name as vesselName,ac.activity_name activityName,"
			+ " to_char(v.sch_start_date,'dd/mm/yyyy hh24:mm') as schStartDate,  to_char(v.sch_end_date,'dd/mm/yyyy hh24:mm') as schEndDate," 
			+ " s.sector_name as sectorName,  s.sector_code as sectorId,  vessel_code vesselCode, v.vessel_optr as vesselOperator  from  "
			+ " voyage v,sector_master s,vessel_master ve ,activity_master ac,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ " inner join employee_master emp on  emp.emp_id = ur.user_id  where "
			+ " v.sector_id = s.sector_code and  v.vessel_id = ve.vessel_code and ve.vessel_code=v.vessel_id "
			+ " and v.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG')))  and "
			+ " v.activity_code=ac.activity_code and   v.third_party = 'T'  and v.created_date is not null and ur.form_code = ?  and ur.user_id = ?";



	public static final String GET_THIRD_PARTY_VOYAGE_LIST_MALAYSIA = "select "
			+ " v.voyage_id as voyageId,ve.vessel_name as vesselName,ac.activity_name activityName,"
			+ " to_char(v.sch_start_date,'dd/mm/yyyy hh24:mm') as schStartDate,  to_char(v.sch_end_date,'dd/mm/yyyy hh24:mm') as schEndDate," 
			+ " s.sector_name as sectorName,  s.sector_code as sectorId,  vessel_code vesselCode, v.vessel_optr as vesselOperator  from  "
			+ " voyage v,sector_master s,vessel_master ve ,activity_master ac,VIEW_USER_RIGHTS_FOR_LIST ur inner join employee_master emp on  emp.emp_id = ur.user_id  where "
			+ " v.sector_id = s.sector_code and  v.vessel_id = ve.vessel_code and ve.vessel_code=v.vessel_id and v.company_wise = 'C0028'  and "
			+ " v.activity_code=ac.activity_code and   v.third_party = 'T'  and v.created_date is not null and ur.form_code = ?  and ur.user_id = ?";

	public static final String GET_VESSEL_LIST = " select * from ("
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code "
			+ "and sm.sec_company_code = ur.company_code and ur.form_code = ?  and ur.user_id =? and (v.FLAG='T' OR V.FLAG='O') and v.VESSEL_ACTIVE='Y'  "
			+ "and v.vessel_code not in (select vessel_code from VESSEL_APPROVAL_CHRTRHIRE_HDR where upper(charterer_code) like '%SIMA%') "
			+ "union "
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code "
			+ "and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id =? and v.VESSEL_ACTIVE='Y' "
			+ "and v.vessel_code in (select distinct vessel_id from voyage where upper(third_party) ='T')) as vslList order by vessel_name";

	
	public static final String GET_VESSEL_LIST_SINGAPORE_OLD = " select * from ("
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm,voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur  inner join employee_master emp on  emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code  "
			+ "and  voy.company_wise = emp.company_code and ur.form_code = ?  and ur.user_id =? and (v.FLAG='T' OR V.FLAG='O') and v.VESSEL_ACTIVE='Y'  and v.vessel_code=voy.vessel_id  "
			+ "and v.vessel_code not in (select vessel_code from VESSEL_APPROVAL_CHRTRHIRE_HDR where upper(charterer_code) like '%SIMA%') "
			+ "union "
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm,voyage voy, VIEW_USER_RIGHTS_FOR_LIST ur  inner join employee_master emp on emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code  "
			+ "and  voy.company_wise = emp.company_code and ur.form_code = ? and ur.user_id =? and v.VESSEL_ACTIVE='Y' and v.vessel_code=voy.vessel_id  "
			+ "and v.vessel_code in (select distinct vessel_id from voyage where upper(third_party) ='T')) as vslList order by vessel_name";
	
	public static final String GET_VESSEL_LIST_SINGAPORE = " select * from ("
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm,voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur  inner join employee_master emp on  emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code  "
			+ "and  voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')))"
			+ " and ur.form_code = ?  and ur.user_id =? and (v.FLAG='T' OR V.FLAG='O') and v.VESSEL_ACTIVE='Y'  and v.vessel_code=voy.vessel_id  "
			+ "and v.vessel_code not in (select vessel_code from VESSEL_APPROVAL_CHRTRHIRE_HDR where upper(charterer_code) like '%SIMA%') "
			+ "union "
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm,voyage voy, VIEW_USER_RIGHTS_FOR_LIST ur  inner join employee_master emp on emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code  "
			+ "and  voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')))"
			+ " and ur.form_code = ? and ur.user_id =? and v.VESSEL_ACTIVE='Y' and v.vessel_code=voy.vessel_id  "
			+ "and v.vessel_code in (select distinct vessel_id from voyage where upper(third_party) ='T')) as vslList order by vessel_name";	
	
	public static final String GET_VESSEL_LIST_SINGAPORE_JEASON = " select * from ("
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm,voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur  inner join employee_master emp on  emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code  "
			+ "and  voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA') or from_port_id in (select port_code from port_master where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) or to_port_id in  (select port_code from port_master where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) or sector_id in ('GALEX','ADHOC','CISC','SGS','ADHOC-SPICT','EBS','FAS')))"
			+ " and ur.form_code = ?  and ur.user_id =? and (v.FLAG='T' OR V.FLAG='O') and v.VESSEL_ACTIVE='Y'  and v.vessel_code=voy.vessel_id  "
			+ "and v.vessel_code not in (select vessel_code from VESSEL_APPROVAL_CHRTRHIRE_HDR where upper(charterer_code) like '%SIMA%') "
			+ "union "
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm,voyage voy, VIEW_USER_RIGHTS_FOR_LIST ur  inner join employee_master emp on emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code  "
			+ "and  voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA') or from_port_id in (select port_code from port_master where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) or to_port_id in  (select port_code from port_master where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) or sector_id in ('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','FAS') or null_or_empty(mktg_flag,'')='SIN-MKTG'))"
			+ " and ur.form_code = ? and ur.user_id =? and v.VESSEL_ACTIVE='Y' and v.vessel_code=voy.vessel_id  "
			+ "and v.vessel_code in (select distinct vessel_id from voyage where upper(third_party) ='T')) as vslList order by vessel_name";	
	
	public static final String GET_VESSEL_LIST_MY = " select * from ("
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm,voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur  inner join employee_master emp on  emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code  "
			+ "and  voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG')))"
			+ " and ur.form_code = ?  and ur.user_id =? and (v.FLAG='T' OR V.FLAG='O') and v.VESSEL_ACTIVE='Y'  and v.vessel_code=voy.vessel_id  "
			+ "and v.vessel_code not in (select vessel_code from VESSEL_APPROVAL_CHRTRHIRE_HDR where upper(charterer_code) like '%SIMA%') "
			+ "union "
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm,voyage voy, VIEW_USER_RIGHTS_FOR_LIST ur  inner join employee_master emp on emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code  "
			+ "and  voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG')))"
			+ " and ur.form_code = ? and ur.user_id =? and v.VESSEL_ACTIVE='Y' and v.vessel_code=voy.vessel_id  "
			+ "and v.vessel_code in (select distinct vessel_id from voyage where upper(third_party) ='T')) as vslList order by vessel_name";		

	
	public static final String GET_VESSEL_LIST_MALAYSIA = " select * from ("
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm,voyage voy,VIEW_USER_RIGHTS_FOR_LIST ur  inner join employee_master emp on  emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code  "
			+ "and  voy.company_wise = 'C0028' and ur.form_code = ?  and ur.user_id =? and (v.FLAG='T' OR V.FLAG='O') and v.VESSEL_ACTIVE='Y'  and v.vessel_code=voy.vessel_id  "
			+ "and v.vessel_code not in (select vessel_code from VESSEL_APPROVAL_CHRTRHIRE_HDR where upper(charterer_code) like '%SIMA%') "
			+ "union "
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm,voyage voy, VIEW_USER_RIGHTS_FOR_LIST ur  inner join employee_master emp on emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code  "
			+ "and  voy.company_wise = 'C0028' and ur.form_code = ? and ur.user_id =? and v.VESSEL_ACTIVE='Y'  and v.vessel_code=voy.vessel_id "
			+ "and v.vessel_code in (select distinct vessel_id from voyage where upper(third_party) ='T')) as vslList order by vessel_name";

	public static final String GET_ACTIVITY_TYPES = "select " + "activity_code," + "activity_name " + "from "
			+ "activity_master where upper(applicablefor)=upper('Third party') order by activity_name ";

	/*
	 * public static final String GET_SERVICE_LIST ="select " + "s.sector_code,"
	 * + "s.sector_name " + "from " +
	 * "vessel_master v,sector_master s,vessel_sector vs " + "where " +
	 * "v.vessel_code = vs.vessel and " + "vs.sector = s.sector_code and " +
	 * "v.vessel_code = ?";
	 */

	public static final String GET_SERVICE_LIST = "select distinct  s.sector_code, s.sector_name from  "
			+ " vessel_master v,sector_master s,vessel_service_master vs  where  sector_active ='Y' and  "
			+ " v.vessel_code = vs.vessel_code and   vs.sector_code = s.sector_code and v.vessel_code = ?"
			+ "union " 
			+"select SECTOR_CODE,SECTOR_NAME from SECTOR_MASTER where sector_code in('ADHOC-SIN','ADHOC AGI','ADHOCFME','ADHOCCISC')";

	/*public static final String GET_PORT_LIST = " select " + "sp.PORT_ID," + "sp.TO_PORT," + "sp.SL_NO,"
			+ "(select distance from distance_master where from_port=sp.PORT_ID and to_port=sp.TO_PORT)as distance " + "from " + "SECTOR_PORT sp "
			+ "where " + "SECTOR_ID =? " + "ORDER BY SL_NO";*/

	public static final String GET_SCHEDULE_VOYAGE_DTL = "select " + "vvs.VOYAGE_ID as voyageId," + "vvsd.PORT_CODE as fromPort,"
			+ "to_char(vvsd.ETA,'dd/mm/yyyy hh24:mi') as eta," + "vvsd.PORT_STAY_HOUR as portStayHour," + "vvsd.PORT_STAY_MIN as portStayMin,"
			+ "vvsd.END_PORT as toPort," + "vvsd.port_sequence as portSequence," + "vvsd.DISTANCE as distance," + "vvsd.SPEED as speed,"
			+ "vvsd.STEAMING_HOUR as steamingHour," + "vvsd.STEAMING_MIN as steamingMin," + "vvsd.ROTATION_NO as rotationId " + "from "
			+ "vessel_schedule vs, " + "VSL_VOYAGE_SCHEDULE vvs, " + "VSL_VOYAGE_SCHEDULE_DTL vvsd " + "where "
			+ "vs.vessel_schedule_id = vvs.vessel_schedule_id and " + "vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID "
			+ "and vs.VESSEL_CODE =? and vs.SERVICE_CODE =? and vvs.approved_by is not null " + " order by vvsd.ETA";

	public static final String CHECK_THIRD_PARTY_VOYAGE = "select " + "count(*) " + "from " + "voyage where voyage_id=? and sector_id=?";

	public static final String GET_DISTANCE = "select distance::varchar from distance_master where (from_port =? and to_port =?) or (to_port =? and from_port =?) limit 1 ";

	public static final String GET_SPEED_FOR_VESSEL = "select " + "vessel_speed  " + "from " + "vessel_master " + "where " + "vessel_code=?";
	

	
	public static final String INSERT_VOYAGE_HEADER = "insert " + "into voyage " + "(VOYAGE_ID," + "VESSEL_ID," + "SECTOR_ID," + "SCH_START_DATE,"
			+ "SCH_END_DATE," + "ACTIVITY_CODE," + "THIRD_PARTY," + "CREATED_BY," + "CREATED_DATE," + "STATUS," + "COMPANY_WISE,PRE_VOYAGE,"
			+ "vessel_optr," + "Proforma_Port_Cost," + "Chater_Hire_Cost," + "Total_Agency_Cost," + "Misc_Cost," + "Other_Expanses,"
			+ "Proforma_investment," + "FO_RVBUNKER_COST," + "GO_RVBUNKER_COST," + "Reason,charter_liability,awrp,add_comm,ewri,MKTG_FLAG,is_first_voyage,vessel_id_use,vlsfo_rvbunker_cost ,lsmgo_rvbunker_cost,Proforma_days,Proforma_hours,Proforma_mins, ebv_allocation, wbv_allocation, nbv_allocation, sbv_allocation, ebv_allocation_weight, wbv_allocation_weight, nbv_allocation_weight, sbv_allocation_weight,pq_finalizing_pic,next_voyage_avl)" + "VALUES(?,?,?,"
			+ "to_timestamp(?,'dd/mm/yyyy hh24:mi'),to_timestamp(?,'dd/mm/yyyy hh24:mi')," + "?,?,?,now(),'A',?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?)";

	public static final String INSERT_VOYAGE_PORT_DTL = "insert " + "into voyage_port " + "(VOYAGE_ID," + "PORT_SEQUENCE," + "portisocode,"  +"FROM_PORT_ID," + "ETA,"
			+ "rotation_no, " + "STAY_HRS," + "STAY_MIN," + "STAY_HRS_CON," + "SPEED," + "STEAMING_HOUR," + "STEAMING_MIN," + "STEAMING_CONT_HOUR,"
			+ "TO_PORT_ID,BERTH_HOUR,BERTH_MIN,IS_NEXT_VOYAGE,leg_dec, VOYAGE_REMARKS)" + "values(?,?,?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi')," + "?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String EDIT_VOYAGE_HEADER_DTL = "select sch_start_date as schStartDate,v.MKTG_FLAG as companyCode,"
			+ "sch_end_date as schEndDate,vessel_id vesselCode,sector_id as sectorId, vessel_optr as mloShortName,"
			+ "proforma_port_cost as portCost, chater_hire_cost as hireCost, total_agency_cost as agencyCost,"
			+ "activity_code as activityCode, (select activity_name from activity_master where activity_code=v.activity_code) as activityName,"
			+ "misc_cost as miscCost, other_expanses as otherExpenses , proforma_investment as proformaInsurance,"
			+ "fo_rvbunker_cost as foBunkerCost, go_rvbunker_cost as gobunkerCost,vlsfo_rvbunker_cost as vlsfobunkerCost, lsmgo_rvbunker_cost as lsmgobunkerCost," 
			+ "reason as reasonId,charter_liability as charterLiability,awrp awrp,add_comm as addComm,ewri,PRE_VOYAGE as voyageNo,is_first_voyage as isFirstVoyage,vessel_id_use as vesselCode1, "
			+ " vm.vessel_name as vesselName1,Proforma_days as proformaDays,Proforma_hours  as proformaHours ,  Proforma_mins as proformaMins, "
			+ " concat(empC.emp_id,' - ',empC.emp_name) as createdBy, to_char(v.created_date,'dd/mm/yyyy hh24:mi') as createdDate,concat(empM.emp_id,' - ',empM.emp_name) as modifiedBy, "
			+ " to_char(v.modified_dt,'dd/mm/yyyy hh24:mi') as modifiedDate, "
			+ " ebv_allocation::varchar as ebAllocation, "
			+ " ebv_allocation_weight::varchar as ebAllocationWeight, "
			+ " wbv_allocation::varchar as wbAllocation, "
			+ " wbv_allocation_weight::varchar as wbAllocationWeight, "
			+ " nbv_allocation::varchar as nbAllocation, "
			+ " nbv_allocation_weight::varchar as nbAllocationWeight, "
			+ " sbv_allocation::varchar as sbAllocation, "
			+ " sbv_allocation_weight::varchar as sbAllocationWeight,"
			+ " pq_finalizing_pic as  picfinalizingPQ, coalesce(next_voyage_avl,'Y') as isLastVoyage "
			+ " from voyage v "
			+ " left join company_master cm on cm.company_code= v.company_wise "
			+ " left join vessel_master vm on v.vessel_id_use=vm.vessel_code "
			+ " left join employee_master empC on empC.emp_id=v.created_by "
			+ " left join employee_master empM on empM.emp_id=v.modified_by "
			+ " where voyage_id=?";

	public static final String GET_THIRD_PARTY_VOYAGE_DTL = "select " + "vp.voyage_id as voyageId, v.vessel_id as vesselCode, "
			+ "port_sequence as portSequence, " + "from_port_id as fromPort, "
			+ " (select distinct case when approved_by is not null then 'Y' else 'N' end from loading_summary "
			+ "where voyage_id=vp.voyage_id and POL=VP.FROM_PORT_ID AND cast(port_sequence as int)=vp.port_sequence and approved_by is not null) as loadingFlag, "
			+ "to_char(eta,'dd/mm/yyyy hh24:mi') as eta, " + "stay_hrs as portStayHour, " + "stay_min as portStayMin, "
			+ "stay_hrs_con as portStayContHour,steaming_cont_hour as steamingContHour," + "etd as etd, " + "to_port_id as toPort, "
			+ "(select distance from distance_master where (from_port=vp.from_port_id and to_port=vp.to_port_id) or (from_port=vp.to_port_id and to_port=vp.from_port_id) limit 1) as distance," + "speed as speed, "
			+ "rotation_no as rotationId,berth_hour as berthingHour,berth_min as berthingMin,is_next_voyage as nextVoyage, voyage_remarks as remarks ,leg_dec  "
			+ "from voyage_port vp, voyage v where vp.voyage_id = v.voyage_id and vp.voyage_id=? order by port_sequence ";

	public static final String DELETE_VOYAGE_PORT_DTL = "DELETE " + "FROM " + "VOYAGE_PORT " + "WHERE VOYAGE_ID=?";

	public static final String UPDATE_VOYAGE_HEADER = "update " + "voyage " + "set " + "SCH_START_DATE=to_timestamp(?,'dd/mm/yyyy hh24:mi'),"
			+ "SCH_END_DATE=to_timestamp(?,'dd/mm/yyyy hh24:mi')," + "vessel_optr =?," + "Proforma_Port_Cost=?," + "Chater_Hire_Cost=?,"
			+ "Total_Agency_Cost=?," + "Misc_Cost=?," + "Other_Expanses=?," + "Proforma_investment=?," + "FO_RVBUNKER_COST=?,"
			+ "GO_RVBUNKER_COST=?," + "Reason=?,charter_liability=?,awrp=?,add_comm=?,ewri=?,voyage_id=?,PRE_VOYAGE=?,is_first_voyage=?,"
					+ "vlsfo_rvbunker_cost=?,lsmgo_rvbunker_cost=?,Proforma_days=?,Proforma_hours=?,Proforma_mins=?,mktg_flag=?,modified_by=?,modified_dt=now(), ebv_allocation=?, ebv_allocation_weight=?, wbv_allocation=?, wbv_allocation_weight=?, nbv_allocation=?, nbv_allocation_weight=?, sbv_allocation=?, sbv_allocation_weight=? , pq_finalizing_pic=? , next_voyage_avl = ? " + "where voyage_id=?";

	public static final String DELETE_THIRD_PARTY_VOYAGE = "delete " + "from " + "voyage " + "where " + "voyage_id=?";

	public static final String SELECT_MLO_SHORT_NAME = "select vendor_short_name as id ,coalesce(vendor_short_name || '-' ||  vendor_name) as text from vendor_master  where vendor_type like '%VO%'  and nullif(vendor_short_name,'') is not null and vendor_code not in ('V00622','V00400') " ;
		 
			// select m.mlo_short_name as id ,coalesce(m.mlo_short_name || '-' || vm.vendor_name,m.mlo_short_name) as text from mlo_master m inner join vendor_master vm on m.mlo_short_name=vm.vendor_short_name where is_vsl_operator='Y' and mlo_short_name is not null and  mlo_code not in ('BA1000')";
	/*	"	select mlo_short_name as id ,coalesce(mlo_short_name || '-' || mlo_name)  as text from mlo_master where is_vsl_operator='Y' and mlo_short_name is not null  "+
		"	 union "+ 
		"	 select vendor_short_name as id,coalesce(vendor_short_name || '-' ||  vendor_name )  as text from vendor_master where vendor_type  ='VO' and vendor_short_name is not null ";
*/
	public static final String GET_PRE_VOYAGE = "SELECT VOYAGE_ID FROM (select VOYAGE_ID from voyage  where VESSEL_ID =? and SECTOR_ID =? order by created_date desc) as temp limit 1";

	public static final String GET_BOOKING_REQUEST_COUNT = "SELECT count(book_req_id) from booking_request_header where voyage_no=?";
	
	public static final String SELECT_BOOKING_COUNT_FOR_VOYAGE ="select count(*) from BOOKING_REQUEST_DETAIL where BOOK_REQ_ID in " 
			+"(select BOOK_REQ_ID from BOOKING_REQUEST_HEADER where voyage_no = ?)";
	
	public static final String SELECT_PORT_MASTER="select PORT_CODE fromPort from PORT_MASTER where port_status='Y' and PORT_CODE is not null order by PORT_CODE";

	public static final String CHECK_VOYAGE_CREATION_DATE = "select count(*) from voyage where created_date::timestamp  >= to_timestamp('15/07/2016 14:00','dd/MM/yyyy hh24:mi') and voyage_id=? ";
	
	public static final String CHECK_PURCHASE_QUOT = "select count(*) from purchase_quotation_port_pair pqr inner join  purchase_quotation pq on "
			+ "pqr.quotation_no=pq.quotation_no "
			+ "inner join vendor_master vm on pq.vendor_id=vm.vendor_code where get_port_iso(pol)=get_port_iso(?)  "
			+ "and get_port_iso(pod)=get_port_iso(?) and vm.vendor_short_name=? and to_date(?,'dd/MM/yyyy') between valid_from::date and valid_till::date";

	public static final String SELECT_COMPANY_OF_SERVICE ="select SEC_COMPANY_CODE "
			+ "from sector_master where sector_code=?";

	public static final String CHECK_SAME_PORTS_ISO = "select count(*) where get_port_iso(?)=get_port_iso(?)";

	public static final String GET_PORT_LIST = " select sp.PORT_ID,sp.TO_PORT,sp.SL_NO,berth_hour,berth_min,port_stay_hour,port_stay_min, case when distance > 0 then  distance  else (select distance from distance_master where from_port=sp.PORT_ID and to_port=sp.TO_PORT)  end as distance,speed from SECTOR_PORT sp "
			+ "where " + "SECTOR_ID =? " + "ORDER BY SL_NO";
	
	public static final String SELECT_MLO_SHORT_NAME_union ="select vendor_short_name as id ,coalesce(vendor_short_name || '-' ||  vendor_name) as text from vendor_master  where vendor_type like '%VO%'  and nullif(vendor_short_name,'') is not null and vendor_code not in ('V00622','V00400') "
			+ "				union "
			+ "select vessel_optr as id ,case when vendor_short_name is null or vendor_short_name='' then   coalesce(vendor_short_name || '-' ||  vendor_name)   else vessel_optr end as text  from voyage voy inner join vendor_master "
			+ "				on vendor_master.vendor_short_name=voy.vessel_optr  where voyage_id = ?";
			
			
			/*"select m.mlo_short_name as id ,coalesce(m.mlo_short_name || '-' || vm.vendor_name,m.mlo_short_name) as text from mlo_master m left join vendor_master vm " 
				+" on m.mlo_short_name=vm.vendor_short_name where is_vsl_operator='Y' and mlo_short_name is not null and  mlo_code not in ('BA1000') "
				+" union "
				+" select m.mlo_short_name as id ,coalesce(m.mlo_short_name || '-' || vm.vendor_name,m.mlo_short_name) as text from mlo_master m left join vendor_master vm "  
				+" on m.mlo_short_name=vm.vendor_short_name left join voyage voy "
				+" on m.mlo_short_name=voy.vessel_optr where is_vsl_operator='Y' and mlo_short_name is not null  and voyage_id = ?";*/
	
	public static final String GET_VESSEL_LIST_WOOWN = " select * from ("
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code "
			+ "and sm.sec_company_code = ur.company_code and ur.form_code = ?  and ur.user_id =? and (v.FLAG='T' OR V.FLAG='O') and v.VESSEL_ACTIVE='Y'  "
			+ "and v.vessel_code not in (select distinct vessel_code from VESSEL_APPROVAL_CHRTRHIRE_HDR hd inner join vessel_approval_chrtrhire_dtl dtl on dtl.charter_hire_code=hd.charter_hire_code "
			+ "where upper(charterer_code) like '%SIMA%' and now()::date between from_date::date and to_date::date) ) as vslList order by vessel_name"; 
	
	public static final String GET_VESSEL_LIST_WOOWN1 = " select * from ("
			+ "select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed from vessel_master v,  "
			+ "vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code "
			+ "and sm.sec_company_code = ur.company_code and ur.form_code = ?  and ur.user_id =? and (v.FLAG='T' OR V.FLAG='O') and v.VESSEL_ACTIVE='Y'  "
			+ "and v.vessel_code not in (select distinct vessel_code from VESSEL_APPROVAL_CHRTRHIRE_HDR hd inner join vessel_approval_chrtrhire_dtl dtl on dtl.charter_hire_code=hd.charter_hire_code "
			+ "where upper(charterer_code) like '%SIMA%' and now()::date between from_date::date and to_date::date) ) as vslList order by vessel_name"; 
	
	public static final String GET_THIRD_PARTY_VOYAGE_DTL_FOR_COPY = "select " + "vp.voyage_id as voyageId, v.vessel_id as vesselCode, " + "port_sequence as portSequence, "
			+ "from_port_id as fromPort, " + " (select distinct case when approved_by is not null then ' ' else 'N' end from loading_summary "
			+ "where voyage_id=vp.voyage_id and POL=VP.FROM_PORT_ID AND cast(port_sequence as int)=vp.port_sequence and approved_by is not null) as loadingFlag, "
			+ "to_char(eta,'dd/mm/yyyy hh24:mi') as eta, " + "stay_hrs as portStayHour, " + "stay_min as portStayMin, "
			+ "stay_hrs_con as portStayContHour,steaming_cont_hour as steamingContHour," + "etd as etd, " + "to_port_id as toPort, "
			+ "(select distance from distance_master where from_port=vp.from_port_id and to_port=vp.to_port_id) as distance," + "speed as speed, "
			+ "rotation_no as rotationId,berth_hour as berthingHour,berth_min as berthingMin,is_next_voyage as nextVoyage, voyage_remarks as remarks,leg_dec  "
			+ "from voyage_port vp, voyage v where vp.voyage_id = v.voyage_id and vp.voyage_id=? order by port_sequence ";

	public static final String DELETE_booking_req_header = "delete from booking_request_header where voyage_no=? and (case when (select count(book_req_id) from booking_request_detail where book_req_id = (select book_req_id from booking_request_header where voyage_no=?)) = 0 then true else false end)";

	public static final String DELETE_transhipment_req_header = "delete from transhipment_request_header where voyage_no=? and (case when (select count(book_req_id) from transhipment_request_detail where book_req_id = (select book_req_id from transhipment_request_header where voyage_no=?)) = 0 then true else false end)";
	
	public static final String UPDATE_PREV_VOYAGE = "update voyage set pre_voyage =(select pre_voyage from voyage where voyage_id =?) where pre_voyage=?";

	public static final String IS_VOYAGE_PORT_AVAILABLE = "SELECT count(*) from voyage_port where voyage_id=? and  port_sequence =? and from_port_id=? and eta=to_timestamp(?,'dd/mm/yyyy hh24:mi:ss')::timestamp without time zone and null_or_empty(rotation_no,''::text)=null_or_empty(?,''::text) and berth_hour= ? and berth_min= ? and  stay_hrs = ? and stay_min= ? and stay_hrs_con= ?  and speed=? and  steaming_hour=? and steaming_min = ? and steaming_cont_hour= ? and null_or_empty(to_port_id,''::text)= null_or_empty(?,''::text) and is_next_voyage= ? and leg_dec =? and voyage_remarks = ? ";

	public static final String GET_CHECK_YOYAGE_DTL = "with correctiondtls as ("
			+ " select loading_no  from correction_advise  where  voyage =? "
			+ "),a1 as ( "
			+ " select *  from voyage_port  where voyage_id =?"
			+ "),a3 as ("
			+ " select a1.from_port_id as pol,a1.port_sequence polseq,a2.from_port_id toport,a2.port_sequence podseq from a1 cross join a1 a2 where a1.port_sequence<a2.port_sequence"
			+ "),loaddtls as ("
			+ " select distinct pol as port,port_sequence::int,pod,pod_seq::int   From loading_summary"
			+ " where voyage_id =? and loading_id not in(select loading_no  from correctiondtls )"
			+ "),bookdtlsnotappr as ("
			+ " select distinct brd.pol as port,brd.polseq port_sequence,brd.pod,brd.podseq pod_seq  From booking_request_detail  brd join booking_request_header brh using(book_req_id)"
			+ " where null_or_empty(brd.approved_by) and brh.voyage_no=? "
			+ "),bookdtlsappr as ( "
			+ "select distinct brd.pol as port,brd.polseq port_sequence,brd.pod,brd.podseq pod_seq  From booking_request_detail  brd join booking_request_header brh using(book_req_id) join loading_summary ls on ls.book_dtl_id =brd.book_dtl_id "
			+ "where null_or_empty(brd.approved_by)=false and brh.voyage_no=? and loading_id not in(select loading_no  from correctiondtls) "
			+ "),t1 as ( "
			+ "select * from loaddtls union select * from bookdtlsnotappr union select * from bookdtlsappr "
			+ "),t2 as ( "
			+ "select * from t1 where (port,port_sequence::int,pod,pod_seq) not in (select pol, polseq, toport, podseq from a3) "
			+ ")select case when count(*)>0 then false else true end from t2";
	
	public static final String GET_COUNT_VOYAGE_BK_UPDATE_BY =" select count(*) from bk.voyage v where ta='UN' and v.voyage_id=? limit 1 ";
	public static final String GET_COUNT_VOYAGE_BK_UPDATE_DT =" select count(*) from bk.voyage v where ta='UN' and v.voyage_id=? limit 1  ";

	public static final String GET_VOYAGE_BK_UPDATE_BY =" select v.modified_by from bk.voyage v where ta='UN' and v.voyage_id=? order by tt desc limit 1 ";
	public static final String GET_VOYAGE_BK_UPDATE_DT =" select v.modified_dt from bk.voyage v where ta='UN' and v.voyage_id=? order by tt desc limit 1  ";

	public static final String GET_VOYAGE_USER_LOG_UPDATE_BY =" select concat(empM.emp_id,' - ',empM.emp_name) as modifiedBy from user_log  left join employee_master empM on empM.emp_id=user_log.employee_id where form_code='F0110' and primary_data_id=? and action_type = ANY (VALUES ('UPDATE'),('DELETE')) and table_name=ANY (VALUES ('VOYAGE'),('VOYAGE_PORT')) order by log_date desc limit 1 ";
	public static final String GET_VOYAGE_USER_LOG_UPDATE_DT =" select to_char(log_date,'dd/mm/yyyy hh24:mi') as modifiedDate from user_log  left join employee_master empM on empM.emp_id=user_log.employee_id where form_code='F0110' and primary_data_id=? and action_type = ANY (VALUES ('UPDATE'),('DELETE')) and table_name=ANY (VALUES ('VOYAGE'),('VOYAGE_PORT')) order by log_date desc limit 1 ";

	public static final String GET_PREV_VOYAGES = "WITH RECURSIVE voyage_chain AS (SELECT voyage_id, pre_voy, 1 AS level FROM vw_pre_voyage WHERE voyage_id = ? UNION ALL SELECT vw.voyage_id, vw.pre_voy, vc.level + 1 FROM vw_pre_voyage vw JOIN voyage_chain vc ON vw.voyage_id = vc.pre_voy WHERE vc.level < 1) SELECT pre_voy as prevVoyage FROM voyage_chain order by prevvoyage desc";

	public static final String GET_NEXT_VOYAGES = "WITH RECURSIVE voyage_cte AS ( SELECT voyage_id, pre_voyage, next_voyage, 1 AS depth FROM view_prev_next_voyage WHERE pre_voyage = ? UNION all SELECT v.voyage_id, v.pre_voyage, v.next_voyage, cte.depth + 1 FROM view_prev_next_voyage v INNER JOIN voyage_cte cte ON v.pre_voyage = cte.voyage_id WHERE cte.depth < 2) SELECT voyage_id as nextvoyage FROM voyage_cte";

	public static final String GET_VOYAGE_DTL = "select  vp.voyage_id as voyageId, v.vessel_id as vesselCode, "
									+ "	port_sequence as portSequence,  from_port_id as fromPort, "
									+ "	(select distinct case when approved_by is not null then 'Y' else 'N' end from loading_summary "
									+ "	where voyage_id=vp.voyage_id and POL=VP.FROM_PORT_ID AND cast(port_sequence as int)=vp.port_sequence and approved_by is not null) as loadingFlag, "
									+ "	to_char(eta,'dd/mm/yyyy hh24:mi') as eta,  stay_hrs as portStayHour,  stay_min as portStayMin, "
									+ "	stay_hrs_con as portStayContHour,steaming_cont_hour as steamingContHour, etd as etd,  to_port_id as toPort, "
									+ "	(select distance from distance_master where (from_port=vp.from_port_id and to_port=vp.to_port_id) or (from_port=vp.to_port_id and to_port=vp.from_port_id) limit 1) as distance, speed as speed, "
									+ "	rotation_no as rotationId,berth_hour as berthingHour,berth_min as berthingMin,is_next_voyage as nextVoyage, voyage_remarks as remarks "
									+ "	from voyage_port vp, voyage v where vp.voyage_id = v.voyage_id and vp.voyage_id=? and is_next_voyage = 'N' order by port_sequence ";
	
	public static final String GET_VOYAGE_DTL_KCS = "select  vp.voyage_id as voyageId, v.vessel_id as vesselCode, "
			+ "	port_sequence as portSequence,  from_port_id as fromPort, "
			+ "	(select distinct case when approved_by is not null then 'Y' else 'N' end from loading_summary "
			+ "	where voyage_id=vp.voyage_id and POL=VP.FROM_PORT_ID AND cast(port_sequence as int)=vp.port_sequence and approved_by is not null) as loadingFlag, "
			+ "	to_char(eta,'dd/mm/yyyy hh24:mi') as eta,  stay_hrs as portStayHour,  stay_min as portStayMin, "
			+ "	stay_hrs_con as portStayContHour,steaming_cont_hour as steamingContHour, etd as etd,  to_port_id as toPort, "
			+ "	(select distance from distance_master where (from_port=vp.from_port_id and to_port=vp.to_port_id) or (from_port=vp.to_port_id and to_port=vp.from_port_id) limit 1) as distance, speed as speed, "
			+ "	rotation_no as rotationId,berth_hour as berthingHour,berth_min as berthingMin,is_next_voyage as nextVoyage, voyage_remarks as remarks "
			+ "	from voyage_port vp, voyage v where vp.voyage_id = v.voyage_id and vp.voyage_id=? order by port_sequence ";
	
	public static final String SELECT_VESSEL_NAME_BY_VESSEL_CODE = "select " + "vessel_name " + "from " + "vessel_master " + "where "
			+ "vessel_code=?";

	public static String getPortList=  "    with correctiondtls as ("
			+ "			 select loading_no  from correction_advise  where  voyage = ? "
			+ "			),a1 as ( "
			+ "			 select *  from voyage_port  where voyage_id = ? "
			+ "			),a3 as ("
			+ "			 select a1.from_port_id as pol,a1.port_sequence polseq,a2.from_port_id toport,a2.port_sequence podseq from a1 cross join a1 a2 where a1.port_sequence<a2.port_sequence"
			+ "			),loaddtls as ("
			+ "			 select distinct pol as port,port_sequence::int,pod,pod_seq::int   From loading_summary"
			+ "			 where voyage_id = ? and loading_id not in(select loading_no  from correctiondtls )"
			+ "			),bookdtlsnotappr as ("
			+ "			 select distinct brd.pol as port,brd.polseq port_sequence,brd.pod,brd.podseq pod_seq  From booking_request_detail  brd join booking_request_header brh using(book_req_id)"
			+ "			 where null_or_empty(brd.approved_by) and brh.voyage_no= ? "
			+ "			),bookdtlsappr as ( "
			+ "			select distinct brd.pol as port,brd.polseq port_sequence,brd.pod,brd.podseq pod_seq  From booking_request_detail  brd join booking_request_header brh using(book_req_id) join loading_summary ls on ls.book_dtl_id =brd.book_dtl_id "
			+ "			where null_or_empty(brd.approved_by)=false and brh.voyage_no= ? and loading_id not in(select loading_no  from correctiondtls) "
			+ "			),t1 as ( "
			+ "			select * from loaddtls union select * from bookdtlsnotappr union select * from bookdtlsappr "
			+ "			),t2 as ( "
			+ "			select * from t1 where (port,port_sequence::int,pod,pod_seq) not in (select pol, polseq, toport, podseq from a3) "
			+ "			)select port pol,port_sequence polseq,pod,pod_seq podseq from t2 order by port_sequence,pod_seq ";
	
	public static String check_sequence_mismatch=  " select pol,pol_seq as polseq,pod,pod_seq as podseq,status as text from check_port_sequence_mismatch(?) order by pol_seq,pod_seq ";

	public static final String HAS_NEXT_VOYAGE = "SELECT count(*) > 0 FROM view_prev_next_voyage WHERE pre_voyage = ?";
	
	public static final String GET_NEXT_VOYAGE = "SELECT voyage_id FROM view_prev_next_voyage WHERE pre_voyage = ?";

	public static final String GET_Sector = " Select coalesce(sector_id,'') sector from voyage where voyage_id = ? ";

	public static final String check_Nxt_Voy_Avl = "select case when next_voyage_avl = 'N' then false else true end from voyage where voyage_id = ?";

	public static final String SELECT_BOOKING_COUNT_FOR_VOYAGE_WITH_PORT = " select count(*) from BOOKING_REQUEST_DETAIL where BOOK_REQ_ID in (select BOOK_REQ_ID from BOOKING_REQUEST_HEADER where voyage_no = ?) and ((pol =? and polseq =?::int)or(pod =? and podseq =?::int)) ";
}
