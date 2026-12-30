package com.feedertech.operations.service.serviceReport;

public class PortRotationQueryUtil {
	
	
	public static final String  getport_DETAILS= "select port_code as id, port_code as text from port_master  order by port_code asc";
	
	public static final String  getsector_DETAILS= "with a as ( "
			+ "select distinct sector_code from sector_master order by sector_code asc "
			+ ") "
			+ "select sector_code as service_dup_text from a "
			+ "union "
			+ "select distinct service_dup_text  from service_duplicate  where service_dup_text not in ('') and service_dup_text not in (select sector_code from a) order by service_dup_text asc ";
	
	public static final String  GET_VESSEL_DETAILS= ""
			+ "WITH data AS ( "
			+ "    SELECT vessel_code AS vesselId, "
			+ "           COALESCE(gt_nt,0) AS grt, "
			+ "           COALESCE(net_reg_ton,0) AS nrt, "
			+ "           COALESCE(no_of_reefer,0) AS reefer, "
			+ "           COALESCE(dwt,'0') AS dwt, "
			+ "           COALESCE(summer_draft,'0') AS draft, "
			+ "           COALESCE(loa_lbp,'0') AS loa, "
			+ "           COALESCE(beam,0) AS beam, "
			+ "           COALESCE(vessel_speed,0) AS speed, "
			+ "           COALESCE(vessel_capacity,0) AS effectivecapacity, "
			+ "           COALESCE(nominal_teus,'0') AS nominalcapacity "
			+ "    FROM vessel_master "
			+ "    WHERE vessel_code = ? "
			+ "      AND vessel_active = 'Y' "
			+ "), "
			+ "fallback AS ( "
			+ "    SELECT "
			+ "        '' AS vesselId, "
			+ "        0 AS grt, "
			+ "        0 AS nrt, "
			+ "        0 AS reefer, "
			+ "        '0' AS dwt, "
			+ "        '0' AS draft, "
			+ "        '0' AS loa, "
			+ "        0 AS beam, "
			+ "        0 AS speed, "
			+ "        0 AS effectivecapacity, "
			+ "        '0' AS nominalcapacity "
			+ ") "
			+ "SELECT * FROM data "
			+ "UNION ALL "
			+ "SELECT * FROM fallback "
			+ "WHERE NOT EXISTS (SELECT 1 FROM data);";

	public static final String servicecode = "SELECT CASE WHEN MAX(vessel_service_code) IS NULL  THEN 'SER0001' ELSE rpad(MAX(vessel_service_code),3,'SER')|| lpad(cast(cast((SUBSTRING(MAX(vessel_service_code),4)) as int)+1  as text),4,'0') END FROM project_declarations_details";

	public static final String sAddService= "INSERT INTO  project_declarations_details(vessel_service_id,vessel_service_code,vessel_id,sector_id,port_code,fuelCost,ewriCost,miscCost,totalCost,slotperTeus,ttlportCost,mdtonPort,ifotonPort,rvcharterHire,mgoport,ifoport,effectivecapacity,porttimeDays,distanceIn,speed,loa,dwt,grt,agencyFee,guardCode,postCost,charterhireCost,bunkerCost,mdconsumptiontonport,ifoconsumptiontonSea,chireDays,mgosea,ifosea,nominalcapacity,seatimeDays,beam,draft,reefer,nrt,voyageDays,teusUtilization,created_by,created_dt,mdrateperton,iforateperton,port_cons,sea_cons,ttlportcostmanual,clcover,crewbonus,suezcanaltool,daradanellesnbsb,vesselconDraft) VALUES (?,?,?,upper(?),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?,?) returning vessel_service_id";

	public static final String sGetServiceValues = "select (select count(vessel_service_code) from project_declarations_details where vessel_service_code = pd.vessel_service_code) as colspanCount,vessel_service_id as serviceNo, vessel_service_code serviceCode, vessel_id vesselId, sector_id serviceName, port_code portName, COALESCE(fuelCost  ,0) as  fuelCost,COALESCE(ewriCost  ,0) as   ewriCost,COALESCE(miscCost ,0) as miscCost,COALESCE(totalCost ,0) as totalCost,COALESCE(slotperTeus ,0) as slotperTeus,COALESCE(iforateperton ,0) as iforateperton,COALESCE(mdrateperton ,0) as mdrateperton,COALESCE(ttlportCost ,0) as ttlportCost,COALESCE(mdtonPort ,0) as mdtonPort,COALESCE(ifotonPort ,0) as ifotonPort,COALESCE(rvcharterHire ,0) as rvcharterHire,COALESCE(mgoport ,0) as mgoport,COALESCE(ifoport ,0) as ifoport,COALESCE(effectivecapacity ,0) as effectivecapacity,COALESCE(porttimeDays ,0) as porttimeDays,COALESCE(distanceIn ,0) as distanceIn,COALESCE(speed ,0) as speed,loa as loa,COALESCE(dwt ,0) as dwt,COALESCE(grt ,0) as grt,COALESCE(agencyFee ,0) as agencyFee,COALESCE(guardCode ,0) as guardCode,COALESCE(postCost ,0) as postCost,COALESCE(charterhireCost ,0) as charterhireCost,COALESCE(bunkerCost ,0) as bunkerCost,COALESCE(mdconsumptiontonport ,0) as mdconsumptiontonport,COALESCE(ifoconsumptiontonSea ,0) as ifoconsumptiontonSea,	COALESCE(chireDays ,0) as chireDays,	COALESCE(mgosea ,0) as mgosea,	COALESCE(ifosea ,0) as ifosea,COALESCE(nominalcapacity ,0) as nominalcapacity,COALESCE(seatimeDays ,0) as seatimeDays,COALESCE(beam ,0) as beam,COALESCE(draft ,0) as draft,COALESCE(reefer ,0) as reefer,COALESCE(nrt ,0) as nrt,COALESCE(voyageDays ,0) as voyageDays,COALESCE(teusUtilization,0) as  teusUtilization ,COALESCE(ttlportcostmanual,0) as ttlportcostmanual ,COALESCE(clcover,0) as clcover,COALESCE(crewbonus,0) as crewbonus,COALESCE(suezcanaltool,0) as suezcanaltool, COALESCE(daradanellesnbsb,0) as daradanellesnbsb, em.emp_name AS created_by ,pd.created_dt ,em2.emp_name AS modified_by ,pd.modified_dt,vesselconDraft from project_declarations_details pd LEFT JOIN employee_master em ON em.emp_id = pd.created_by LEFT JOIN employee_master em2 ON em2.emp_id = pd.modified_by order by vessel_service_code desc";
	
	//public static final String sEditService = " select COALESCE(teusUtilization,0) as  teusUtilization,vessel_service_id as serviceNo,vessel_service_code serviceCode, vessel_id vesselId, sector_id serviceName, port_code portName, COALESCE(fuelCost  ,0) as  fuelCost,COALESCE(ewriCost  ,0) as   ewriCost,COALESCE(miscCost ,0) as miscCost,COALESCE(totalCost ,0) as totalCost,COALESCE(slotperTeus ,0) as slotperTeus,COALESCE(ttlportCost ,0) as ttlportCost,COALESCE(mdtonPort ,0) as mdtonPort,COALESCE(iforateperton ,0) as iforateperton,COALESCE(mdrateperton ,0) as mdrateperton,COALESCE(ifotonPort ,0) as ifotonPort,COALESCE(rvcharterHire ,0) as rvcharterHire,COALESCE(mgoport ,0) as mgoport,COALESCE(ifoport ,0) as ifoport,COALESCE(effectivecapacity ,0) as effectivecapacity,COALESCE(porttimeDays ,0) as porttimeDays,COALESCE(distanceIn ,0) as distanceIn,COALESCE(speed ,0) as speed,loa as loa,COALESCE(dwt ,0) as dwt,COALESCE(grt ,0) as grt,COALESCE(agencyFee ,0) as agencyFee,COALESCE(guardCode ,0) as guardCode,COALESCE(postCost ,0) as postCost,COALESCE(charterhireCost ,0) as charterhireCost,COALESCE(bunkerCost ,0) as bunkerCost,COALESCE(mdconsumptiontonport ,0) as mdconsumptiontonport,COALESCE(ifoconsumptiontonSea ,0) as ifoconsumptiontonSea,	COALESCE(chireDays ,0) as chireDays,	COALESCE(mgosea ,0) as mgosea,	COALESCE(ifosea ,0) as ifosea,COALESCE(nominalcapacity ,0) as nominalcapacity,COALESCE(seatimeDays ,0) as seatimeDays,COALESCE(beam ,0) as beam,COALESCE(draft ,0) as draft,COALESCE(reefer ,0) as reefer,COALESCE(nrt ,0) as nrt,COALESCE(voyageDays ,0) as voyageDays,COALESCE(port_cons,0) as portCons,COALESCE(sea_cons,0) as seaCons,COALESCE(ttlportcostmanual,0) as ttlportcostmanual,COALESCE(clcover,0) as clcover,COALESCE(crewbonus,0) as crewbonus,COALESCE(suezcanaltool,0) as suezcanaltool, COALESCE(daradanellesnbsb,0) as daradanellesnbsb,(created_by ,created_dt ,modified_by ,modified_dt from project_declarations_details where vessel_service_id=?";
	
	
	public static final String sEditService = ""
			+ "SELECT "
			+ "    COALESCE(pd.teusUtilization, 0) AS teusUtilization, "
			+ "    pd.vessel_service_id AS serviceNo, "
			+ "    pd.vessel_service_code AS serviceCode, "
			+ "    pd.vessel_id AS vesselId, "
			+ "    pd.sector_id AS serviceName, "
			+ "    pd.port_code AS portName, "
			+ "    COALESCE(pd.fuelCost, 0) AS fuelCost, "
			+ "    COALESCE(pd.ewriCost, 0) AS ewriCost, "
			+ "    COALESCE(pd.miscCost, 0) AS miscCost, "
			+ "    COALESCE(pd.totalCost, 0) AS totalCost, "
			+ "    COALESCE(pd.slotperTeus, 0) AS slotperTeus, "
			+ "    COALESCE(pd.ttlportCost, 0) AS ttlportCost, "
			+ "    COALESCE(pd.mdtonPort, 0) AS mdtonPort, "
			+ "    COALESCE(pd.iforateperton, 0) AS iforateperton, "
			+ "    COALESCE(pd.mdrateperton, 0) AS mdrateperton, "
			+ "    COALESCE(pd.ifotonPort, 0) AS ifotonPort, "
			+ "    COALESCE(pd.rvcharterHire, 0) AS rvcharterHire, "
			+ "    COALESCE(pd.mgoport, 0) AS mgoport, "
			+ "    COALESCE(pd.ifoport, 0) AS ifoport, "
			+ "    COALESCE(pd.effectivecapacity, 0) AS effectivecapacity, "
			+ "    COALESCE(pd.porttimeDays, 0) AS porttimeDays, "
			+ "    COALESCE(pd.distanceIn, 0) AS distanceIn, "
			+ "    COALESCE(pd.speed, 0) AS speed, "
			+ "    pd.loa AS loa, "
			+ "    COALESCE(pd.dwt, 0) AS dwt, "
			+ "    COALESCE(pd.grt, 0) AS grt, "
			+ "    COALESCE(pd.agencyFee, 0) AS agencyFee, "
			+ "    COALESCE(pd.guardCode, 0) AS guardCode, "
			+ "    COALESCE(pd.postCost, 0) AS postCost, "
			+ "    COALESCE(pd.charterhireCost, 0) AS charterhireCost, "
			+ "    COALESCE(pd.bunkerCost, 0) AS bunkerCost, "
			+ "    COALESCE(pd.mdconsumptiontonport, 0) AS mdconsumptiontonport, "
			+ "    COALESCE(pd.ifoconsumptiontonSea, 0) AS ifoconsumptiontonSea, "
			+ "    COALESCE(pd.chireDays, 0) AS chireDays, "
			+ "    COALESCE(pd.mgosea, 0) AS mgosea, "
			+ "    COALESCE(pd.ifosea, 0) AS ifosea, "
			+ "    COALESCE(pd.nominalcapacity, 0) AS nominalcapacity, "
			+ "    COALESCE(pd.seatimeDays, 0) AS seatimeDays, "
			+ "    COALESCE(pd.beam, 0) AS beam, "
			+ "    COALESCE(pd.draft, 0) AS draft, "
			+ "    COALESCE(pd.reefer, 0) AS reefer, "
			+ "    COALESCE(pd.nrt, 0) AS nrt, "
			+ "    COALESCE(pd.voyageDays, 0) AS voyageDays, "
			+ "    COALESCE(pd.port_cons, 0) AS portCons, "
			+ "    COALESCE(pd.sea_cons, 0) AS seaCons, "
			+ "    COALESCE(pd.ttlportcostmanual, 0) AS ttlportcostmanual, "
			+ "    COALESCE(pd.clcover, 0) AS clcover, "
			+ "    COALESCE(pd.crewbonus, 0) AS crewbonus, "
			+ "    COALESCE(pd.suezcanaltool, 0) AS suezcanaltool, "
			+ "    COALESCE(pd.daradanellesnbsb, 0) AS daradanellesnbsb, "
			+ "    em.emp_name AS created_by, "
			+ "    pd.created_dt, "
			+ "    em2.emp_name AS modified_by, "
			+ "    pd.modified_dt "
			+ "FROM "
			+ "    project_declarations_details pd "
			+ "LEFT JOIN "
			+ "    employee_master em ON em.emp_id = pd.created_by "
			+ "LEFT JOIN "
			+ "    employee_master em2 ON em2.emp_id = pd.modified_by "
			+ "WHERE "
			+ "    pd.vessel_service_id = ?";
	
	public static final String detailedViewService = " select COALESCE(teusUtilization,0) as  teusUtilization,vessel_service_id as serviceNo,vessel_service_code serviceCode, vessel_id vesselId, sector_id serviceName, port_code portName, COALESCE(fuelCost  ,0) as  fuelCost,COALESCE(ewriCost  ,0) as   ewriCost,COALESCE(miscCost ,0) as miscCost,COALESCE(totalCost ,0) as totalCost,COALESCE(slotperTeus ,0) as slotperTeus,COALESCE(ttlportCost ,0) as ttlportCost,COALESCE(mdtonPort ,0) as mdtonPort,COALESCE(ifotonPort ,0) as ifotonPort,COALESCE(rvcharterHire ,0) as rvcharterHire,COALESCE(mgoport ,0) as mgoport,COALESCE(ifoport ,0) as ifoport,COALESCE(effectivecapacity ,0) as effectivecapacity,COALESCE(porttimeDays ,0) as porttimeDays,COALESCE(distanceIn ,0) as distanceIn,COALESCE(speed ,0) as speed,loa as loa,COALESCE(dwt ,0) as dwt,COALESCE(grt ,0) as grt,COALESCE(agencyFee ,0) as agencyFee,COALESCE(guardCode ,0) as guardCode,COALESCE(postCost ,0) as postCost,COALESCE(charterhireCost ,0) as charterhireCost,COALESCE(bunkerCost ,0) as bunkerCost,COALESCE(mdconsumptiontonport ,0) as mdconsumptiontonport,COALESCE(ifoconsumptiontonSea ,0) as ifoconsumptiontonSea,	COALESCE(chireDays ,0) as chireDays,	COALESCE(mgosea ,0) as mgosea,	COALESCE(ifosea ,0) as ifosea,COALESCE(nominalcapacity ,0) as nominalcapacity,COALESCE(seatimeDays ,0) as seatimeDays,COALESCE(beam ,0) as beam,COALESCE(draft ,0) as draft,COALESCE(reefer ,0) as reefer,COALESCE(nrt ,0) as nrt,COALESCE(voyageDays ,0) as voyageDays,COALESCE(iforateperton ,0) as iforateperton,COALESCE(mdrateperton ,0) as mdrateperton,COALESCE(port_cons,0) as portCons,COALESCE(sea_cons,0) as seaCons,COALESCE(ttlportcostmanual,0) as ttlportcostmanual,COALESCE(clcover,0) as clcover,COALESCE(crewbonus,0) as crewbonus,COALESCE(suezcanaltool,0) as suezcanaltool, COALESCE(daradanellesnbsb,0) as daradanellesnbsb from project_declarations_details where vessel_service_code=?";
	
	public static final String updateService ="UPDATE project_declarations_details set vessel_id =?,sector_id = upper(?), port_code =?,fuelCost =?,ewriCost =?,miscCost =?,totalCost =?,slotperTeus =?,ttlportCost =?,mdtonPort =?,ifotonPort =?,rvcharterHire =?,mgoport =?,ifoport =?,effectivecapacity =?,porttimeDays =?,distanceIn =?,speed =?,loa =?,dwt =?,grt =?,agencyFee =?,guardCode =?,postCost =?,charterhireCost =?,bunkerCost =?,mdconsumptiontonport =?,ifoconsumptiontonSea =?,chireDays =?,mgosea =?,ifosea =?,nominalcapacity =?,seatimeDays =?,beam =?,draft =?,reefer =?,nrt =?,voyageDays =?,teusUtilization=?,modified_by =?,modified_dt =now(),mdrateperton=?,iforateperton=?,port_cons=?,sea_cons=?,ttlportcostmanual=?,clcover=?,crewbonus=?,suezcanaltool=?,daradanellesnbsb=?,vesselconDraft=? where vessel_service_id = ?";
	
	public static final String delete ="delete from project_declarations_details where vessel_service_id =?";
	
	public static final String service_count ="select count(*) from service_duplicate where service_dup_text = upper(?)";
	
	public static final String service_save ="insert into service_duplicate(service_dup_text) values (upper(?))";
	
	public static final String project_schedular ="select v.vessel_id as vesselId,v.sector_id as serviceName,v.voyage_id as voyageNo,to_char(v.created_date,'dd/mm/yyyy') as createdDate, emp.emp_name as empName from voyage v inner join employee_master emp on emp.emp_id = v.created_by left join project_declarations_details vs on ((vs.vessel_id = v.vessel_id) and (vs.sector_id = v.sector_id)) where v.vessel_id is not null and v.sector_id  is not null and v.created_date::date > now()::date - interval '10' day group by v.vessel_id,v.sector_id,emp.emp_name,v.voyage_id,v.created_by order by v.created_date asc";
	
	public static final String GET_PORT_LIST = " select * from regexp_split_to_table(?, E'-') ";

	public static final String detailedService = ""
			+ "select serviceName||'-'||vessel_service_code as serviceName,portName,vesselId,voyageDays,nominalcapacity,effectivecapacity,speed,ifosea,ifoport,mgosea,mgoport,distanceIn,seatimeDays,porttimeDays, grt, nrt,reefer, dwt,draft,loa,beam,chireDays,rvcharterHire,iforateperton,ifoatSea,ifoportidle,mdrateperton,mgoatsea, "
			+ "mgoportidle,rvbunkercost,guardCode,crewbonus,clcover,agencyFee,ewriCost,miscCost,clcover,crewbonus,suezcanaltool,daradanellesnbsb from get_project_declarations_details(?)";

	public static final String GET_voyage_list = "select voyage_id  from voyage where  vessel_id=? order by created_by desc ";

	public static final String GET_CL_COUNT = "select count(*) from vw_get_insurance_amt(?,'CL')";

	public static final String GET_CL_AMOUNT = "select coalesce(sum(amt),0) as clamt from vw_get_insurance_amt(?,'CL')";

	public static final String GET_Crewbonus_COUNT = "select count(*) from vw_get_insurance_amt(?,'CB')";

	public static final String GET_Crewbonus_AMOUNT = "select coalesce(sum(amt),0) as clamt from vw_get_insurance_amt(?,'CB')";

	public static final String getvessel_DETAILS = "select vessel_code,vessel_code||' - '||vessel_name as vessel_name from vessel_master";
	
	public static String GET_PORT_COST_AMOUNT = " select * from port_tariff_based_sailed(?) ";
	
	public static String GET_PORT_COST_COUNT = " select count(*) from port_tariff_based_sailed(?) ";
	
	public static final String GET_VESSEL = "select vessel_id  from project_declarations_details where vessel_service_id =?";

	public static final String GET_DISTANCE = ""
			+ "select  dm.from_port as fromport ,dm.to_port as toport ,dm.distance ,coalesce(max(speed),0) as speed,coalesce(max(port_stay_hour),0) as portstay,coalesce(max(steaming_hour),0) as steaming_hour from distance_master dm left join SECTOR_PORT sp on dm.from_port=sp.port_id and dm.to_port=sp.to_port where dm.from_port =? and dm.to_port =? GROUP by from_port,dm.to_port";
	
	public static final String GET_DISTANCE1 = "select  ? as fromport ,? as toport ,0 as distance ,0 as speed,0 as portstay,0 as steaming_hour";

	public static final String add_port_details = "INSERT INTO port_details_project_declarations (vessel_service_id,vessel_service_code,sequence,port,nextvoyage, created_by, created_dt) VALUES(?,?,?,?,?,?,now());" ;

	public static final String GET_vessel_consumption = "select vessel_code ,speed,main_eng_cons,aux_eng_cons  from vessel_consumption where vessel_code = ? ";

	public static final String GET_PROJECTDC_DETAILS = ""
			+ "WITH data AS ( "
			+ "    SELECT voyage, "
			+ "           null_or_empty(charterhire_per_day,'0') AS charterhire_per_day, "
			+ "           COALESCE(ewri,'0') AS ewri, "
			+ "           COALESCE(armed_guard_cost,'0') AS armed_guard_cost, "
			+ "           COALESCE(misc_cost,'0') AS misc_cost, "
			+ "           COALESCE(crew_bonus,'0') AS crew_bonus, "
			+ "           COALESCE(cl,'0') AS cl, "
			+ "           COALESCE(suez_canal_transit_charges,'0') AS suez_canal_transit_charges, "
			+ "           COALESCE(dardanelles_charges,'0') AS dardanelles_charges "
			+ "    FROM voyage_details "
			+ "    WHERE vessel = ? "
			+ "    ORDER BY voyage DESC "
			+ "    LIMIT 1 "
			+ "), "
			+ "processed AS ( "
			+ "    SELECT "
			+ "        voyage, "
			+ "        CASE WHEN charterhire_per_day = '0' "
			+ "             THEN '0' "
			+ "             ELSE charterhire_per_day END AS chireDays, "
			+ " "
			+ "        CASE WHEN ewri = '0' "
			+ "             THEN '0' "
			+ "             ELSE ewri END AS ewriCost, "
			+ " "
			+ "        CASE WHEN armed_guard_cost = '0' "
			+ "             THEN '0' "
			+ "             ELSE armed_guard_cost END AS guardCode, "
			+ " "
			+ "        CASE WHEN misc_cost = '0' "
			+ "             THEN '0' "
			+ "             ELSE misc_cost END AS miscCost, "
			+ " "
			+ "        CASE WHEN crew_bonus = '0' "
			+ "             THEN '0' "
			+ "             ELSE crew_bonus END AS crewbonus, "
			+ " "
			+ "        CASE WHEN cl = '0' "
			+ "             THEN '0' "
			+ "             ELSE cl END AS clcover, "
			+ " "
			+ "        CASE WHEN suez_canal_transit_charges = '0' "
			+ "             THEN '0' "
			+ "             ELSE suez_canal_transit_charges END AS suezcanaltool, "
			+ " "
			+ "        CASE WHEN dardanelles_charges = '0' "
			+ "             THEN '0' "
			+ "             ELSE dardanelles_charges END AS daradanellesnbsb "
			+ "    FROM data "
			+ ") "
			+ "SELECT * FROM processed "
			+ " "
			+ "UNION ALL "
			//+ "-- Fallback empty row when NOT EXISTS "
			+ "SELECT "
			+ "    '' AS voyage, "
			+ "    '0' AS chireDays, "
			+ "    '0' AS ewriCost, "
			+ "    '0' AS guardCode, "
			+ "    '0' AS miscCost, "
			+ "    '0' AS crewbonus, "
			+ "    '0' AS clcover, "
			+ "    '0' AS suezcanaltool, "
			+ "    '0' AS daradanellesnbsb "
			+ "WHERE NOT EXISTS (SELECT 1 FROM data);";

	public static final String GET_VESSEL_NAME = "select vessel_name  from vessel_master vm where vessel_code = ?";

	public static final String GET_PORT_DATILS = "select vessel_service_code, sequence, port ,nextvoyage  from port_details_project_declarations where vessel_service_id = ? order by vessel_service_code";

	public static final String GET_PORTDETAILS_COUNT = " select count(*) from port_details_project_declarations where vessel_service_id = ?";

	public static final String GET_PROFODETAILS_COUNT = "select count(*) from proforma_details_project_declarations where vessel_service_id = ?";

	public static final String add_pro_details = "Insert into proforma_details_project_declarations (vessel_service_id,vessel_service_code,fromport,toport,Distance,speed,portstay,steaming_hour,created_by,created_dt) values (?,?,?,?,?,?,?,?,?,now())";

	public static final String add_pro_up_details = "Insert into proforma_details_project_declarations (vessel_service_id,vessel_service_code,fromport,toport,Distance,speed,portstay,steaming_hour,modified_by,modified_dt) values (?,?,?,?,?,?,?,?,?,now())";

	public static final String add_port_up_details = "INSERT INTO port_details_project_declarations (vessel_service_id,vessel_service_code,sequence,port,nextvoyage, modified_by, modified_dt) VALUES(?,?,?,?,?,?,now());";

	public static final String GET_proformadetails_DATILS = "select fromport,toport,Distance,speed,portstay,steaming_hour from proforma_details_project_declarations where vessel_service_id = ?" ;

	public static final String GET_PORTCOSTDETAILS_COUNT = "select count(*) from portcost_details_project_declarations where vessel_service_id = ?";

	public static final String add_portcost_details = "Insert into portcost_details_project_declarations (vessel_service_id,vessel_service_code,port,portCost,portCostmanual,created_by,created_dt) values (?,?,?,?,?,?,now())";

	public static final String add_portcost_up_details = "INSERT INTO portcost_details_project_declarations (vessel_service_id,vessel_service_code,port,portCost,portCostmanual, modified_by, modified_dt) VALUES(?,?,?,?,?,?,now());";

	public static final String GET_portcostdetails_DATILS = "select port as portName,portcost,portcostmanual from portcost_details_project_declarations where vessel_service_id = ?";

	public static final String GET_PORT_COST_LIST = "select portcost_details_id,port from portcost_details_project_declarations where vessel_service_id = ?";

	public static final String GET_PORT_COST_COUNT1 = "select count(*) from portcost_details_project_declarations where port=? and  vessel_service_id =? and portcost_details_id = ?";

	public static final String GET_PORT_COST_AMOUNT1 = "select portcostmanual from portcost_details_project_declarations where port=? and  vessel_service_id =?  and portcost_details_id = ? ";

	public static final String serviceno = "SELECT CASE WHEN max(vessel_service_id) IS NULL THEN 0 ELSE max(vessel_service_id) + 1 END AS next_vessel_service_id FROM project_declarations_details;";

	public static final String GET_PORT_COST_AMt_2 = "select portcostmanual from portcost_details_project_declarations where port=? and  vessel_service_id =?";;
	


	

}
