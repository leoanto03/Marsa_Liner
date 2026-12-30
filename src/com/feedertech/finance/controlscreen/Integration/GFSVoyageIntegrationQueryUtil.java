package com.feedertech.finance.controlscreen.Integration;

public class GFSVoyageIntegrationQueryUtil {

	public static String voyageLog =" insert into voyage_log_detail  (voyage,log_description,error_desc,status,created_dt) values (?,?,?,?,now())";

	public static String voyageLogg =" insert into voyage_log_detail  (voyage,log_description,created_dt) values (?,?,now())";
	
	public static String inserLog = " insert into voyage_sync_log_detail (voyage,status,error_code,description,resp_description,service,created_dt) values (?,?,?,?,?,?,now()) ";

	public static String inserMasterLog = " insert into master_details_sync_log_detail (master_id,status,error_code,description,resp_description,service,created_dt) values (?,?,?,?,?,?,now()) ";

//	public static String getVoyageSyncDetails = " select distinct vm.vessel_name vessel_name,vm.vessel_code vesselname, vm.registry , vm.imo_no imono, vm.call_sign callsign, v.sector_id||'-'||sm.sector_name sector_id ,sm.sector_code  service,am.activity_name activity_name,am.activity_code activityname,v.sch_start_date schstartdate,v.sch_end_date schenddate,v.vessel_optr vesseloptr,v.reason ,v.voyage_id voyageid,vp.from_port_id fromportid,vp.port_sequence portsequence,"
//			+ " vp.to_port_id toportid, vp.eta , "
//			//+ " --actdtl.eta as ata, "
//			+ " to_timestamp(to_char(nvl_tmpstmp(va.Vessel_Arrived_Harbour,vp.eta),'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi') ata,"
//			+ " vp.berth_hour berthhour,vp.berth_min  berthmin,to_timestamp(coalesce(to_char(vp.eta  +interval '1h' * berth_hour + interval '1m' * berth_min,'dd/mm/yyyy hh24:mi'),to_char (vp.eta ,'dd/mm/yyyy hh24:mi')),'dd/mm/yyyy hh24:mi') etb, "
//			+ " nvl_tmpstmp(va.berthed, to_timestamp(coalesce(to_char(vp.eta  +interval '1h'  * berth_hour + interval '1m' * berth_min,'dd/mm/yyyy hh24:mi'),to_char (vp.eta ,'dd/mm/yyyy hh24:mi')),'dd/mm/yyyy hh24:mi')::timestamp without time zone ) as atb, "
//			+ " vp.stay_hrs stayhrs,vp.stay_min staymin,vp.stay_hrs_con stayhrscon,"
//			+ " to_timestamp(coalesce(to_char((vp.eta  +interval '1h' * berth_hour   +interval '1h' * stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min), 'dd/mm/yyyy hh24:mi'),to_char (vp.eta ,'dd/mm/yyyy hh24:mi')),'dd/mm/yyyy hh24:mi') etd, "
//			//+ " --actdtl.ets atd, "
//			+ " to_timestamp(to_char(nvl_tmpstmp(vd.bosp_dt, nvl_tmpstmp((eta  +interval '1h' * berth_hour   +interval '1h' * stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min),vp.eta) ),'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi') atd,"
//			+ " port_distance(vp.from_port_id ,vp.to_port_id ) as distance, vp.speed , vp.steaming_hour steaminghour,vp.steaming_min steamingmin, vp.steaming_cont_hour steamingconthour,vp.rotation_no rotationno, v.created_date createddate, v.modified_dt modifieddt,'Feedertech' as systemflag,"
//			+ " case when vm.flag='T' then 'Third Party' when vm.flag = 'J' then 'JV Operated' when vm.flag = 'O' then 'Owned - Chartered out'  when vm.flag = 'C' then 'Chartered - MARSALINER'  when vm.flag = 'S' then 'Owned - MARSALINER' when vm.flag = 'R' then 'Owners Trading' when vm.flag = 'U' then 'Owners - ThirdParty' when vm.flag = 'V' then 'Owned - Tonnage' else '' END as typeofOperation "
//			+ " from voyage v "
//			+ " join voyage_port vp using(voyage_id) "
//			+ " join vessel_master vm on vm.vessel_code =v.vessel_id  "
//			+ " join activity_master am on am.activity_code =v.activity_code "
//			+ " join sector_master sm on sm.sector_code  =v.sector_id "
//			//+ " --left join fn_schedule_edi(v.voyage_id) actdtl ON actdtl.voyage_id=v.voyage_id and actdtl.startport=vp.from_port_id "
//			+ " left join VESSEL_ARRIVAL_HDR va on va.voyage_id=vp.voyage_id and va.to_port=vp.from_port_id and va.port_sequence::int=vp.port_sequence "
//			+ " left join VESSEL_DEPARTURE_HDR vd on vd.voyage_no=vp.voyage_id and vd.port_id=vp.from_port_id and vd.port_sequence::int=vp.port_sequence "
//			+ " where v.voyage_id =? order by portsequence asc ";
//			+ " where v.sch_start_date ::date>=to_date('01/06/2024','dd/mm/yyyy') and v.sch_start_date ::date<=to_date('30/06/2024','dd/mm/yyyy') "
//			+ " and v.voyage_id in(?) ";
	
	public static final String getVoyageSyncDetails = " select distinct vm.vessel_name vessel_name,vm.vessel_code vesselname, vm.registry , vm.imo_no imono, vm.call_sign callsign, v.sector_id||'-'||sm.sector_name sector_id ,"
			+ " sm.sector_code  service,am.activity_name activity_name,am.activity_code activityname,"
			+ " (select schstartdate from  vw_get_voyage_completion_start_and_end_date(v.voyage_id)) schstartdate,"
			+ " (select schenddate from  vw_get_voyage_completion_start_and_end_date(v.voyage_id)) schenddate,v.vessel_optr vesseloptr,"
			+ " v.reason ,v.voyage_id voyageid,vp.from_port_id fromportid,vp.port_sequence portsequence,"
			+ " vp.to_port_id toportid, vp.eta , "
			+ " to_timestamp(to_char(COALESCE(va.Vessel_Arrived_Harbour),'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi') ata,"
			+ " vp.berth_hour berthhour,vp.berth_min  berthmin,to_timestamp(coalesce(to_char(vp.eta  +interval '1h' * berth_hour + interval '1m' * berth_min,'dd/mm/yyyy hh24:mi'),to_char (vp.eta ,'dd/mm/yyyy hh24:mi')),'dd/mm/yyyy hh24:mi') etb, "
			+ " to_timestamp(to_char(COALESCE(va.berthed),'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi') atb, "
			+ " vp.stay_hrs stayhrs,vp.stay_min staymin,vp.stay_hrs_con stayhrscon,"
			+ " to_timestamp(coalesce(to_char((vp.eta  +interval '1h' * berth_hour   +interval '1h' * stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min), 'dd/mm/yyyy hh24:mi'),to_char (vp.eta ,'dd/mm/yyyy hh24:mi')),'dd/mm/yyyy hh24:mi') etd, "
			+ " to_timestamp(to_char(COALESCE(vd.bosp_dt),'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi') atd,"
			+ " port_distance(vp.from_port_id ,vp.to_port_id ) as distance, vp.speed , vp.steaming_hour steaminghour,vp.steaming_min steamingmin, vp.steaming_cont_hour steamingconthour,vp.rotation_no rotationno, v.created_date createddate, v.modified_dt modifieddt,'Feedertech' as systemflag,"
			+ " case when vm.flag='T' then 'Third Party' when vm.flag = 'J' then 'JV Operated' when vm.flag = 'O' then 'Owned - Chartered out'  when vm.flag = 'C' then 'Chartered - MARSALINER'  when vm.flag = 'S' then 'Owned - MARSALINER' when vm.flag = 'R' then 'Owners Trading' when vm.flag = 'U' then 'Owners - ThirdParty' when vm.flag = 'V' then 'Owned - Tonnage' else '' END as typeofOperation "
			+ " from voyage v "
			+ " join voyage_port vp using(voyage_id) "
			+ " join vessel_master vm on vm.vessel_code =v.vessel_id  "
			+ " join activity_master am on am.activity_code =v.activity_code "
			+ " join sector_master sm on sm.sector_code  =v.sector_id "
			+ " left join VESSEL_ARRIVAL_HDR va on va.voyage_id=vp.voyage_id and va.to_port=vp.from_port_id and va.port_sequence::int=vp.port_sequence "
			+ " left join VESSEL_DEPARTURE_HDR vd on vd.voyage_no=vp.voyage_id and vd.port_id=vp.from_port_id and vd.port_sequence::int=vp.port_sequence "
			+ " where vp.is_next_voyage!='Y' and v.voyage_id =? order by portsequence asc ";

	public static final String getSectorPortSync = "select sector_id, port_id portCode, trans_hub transhipmentHub, leg_dec legDescription, sl_no slNo, to_port toPort,"
			+ " berth_hour berthHour, berth_min berthMin, port_stay_hour stayHour, port_stay_min stayMin, steaming_hour steamingHour, steaming_min steamingMin, distance,"
			+ " speed, out_value outValue, zone_value zoneValue, window_day windowDay, window_from_date fromDate, window_to_date toDate, window_to_day windowToDay,"
			+ " bunker_port bunkerPort,'Feedertech' as systemflag from sector_port where sector_id = ? ";

	

	public static String getActivitySyncDetails =" select activity_code activitycode,activity_name activityname,activity_flag activityflag,"
			+ "activity_short activityshort,applicablefor from  activity_master where activity_code =?";

	public static String getCountrySyncDetails = " select country_id countryid,country_name countryname,country_desc countrydesc,"
			+ "port_abbrevation portabbrevation,client_type clienttype from  country_master where country_id =? ";

	public static String getPortSyncDetails = " SELECT port_code portcode, port_name portname, country_id countryid, port_desc portdesc, port_email portemail, "
			+ " port_status portstatus, created_by createdby, created_dt createddt, modified_by modifiedby, modified_dt modifieddt, "
			+ " docks_id docksid, berths_id berthsid, rtg, qgc, rmqc, rmgc, no_of_cranes noofcranes, reefer_points reeferpoints, "
			+ " icd, reach_stack reachstack, empty_handlers emptyhandlers, website_address websiteaddress, port_iso_code portisocode, "
			+ " trans_free_days transfreedays, is_port isport, old_port_code oldportcode, service_tax servicetax, dpw, lcn_code lcncode, "
			+ " mol_port_name molportname, unece, rebate, std, dst FROM port_master where port_code =?";
	
	public static String getDistanceSyncDetails=" SELECT d_no dno,from_port fromport, to_port toport, distance, created_by createdby,"
			+ "created_dt createddt, modified_by modifiedby, modified_dt modifieddt, leg_dec legdec FROM distance_master where d_no =?::numeric";
	
	public static String getServiceSyncDetails = " SELECT sector_code sectorcode, sector_name sectorname, sector_slno sectorslno, "
			+ " operation_since operationsince, eqpt_cntrl eqptcntrl, created_by createdby, created_dt createddt, modified_by modifiedby, "
			+ " modified_dt modifieddt, sector_active sectoractive, commence_date commencedate, completion_date completiondate, "
			+ " sec_company_code seccompanycode, malaysia_sector malaysiasector FROM sector_master where sector_code =?";

	public static String getVesselSyncDetails = " SELECT vessel_code AS vesselCode, vessel_name AS vesselName, owners, imo_no AS imoNo, "
			+ " flagofficial_no AS flagOfficialNo, call_sign AS callSign, year_place_build AS yearPlaceBuild, loa_lbp AS loaLbp, beam, "
			+ " gt_nt AS gtNt, net_reg_ton AS netRegTon, summer_dwt_draft AS summerDwtDraft, no_crew AS noCrew, f_w_capacity AS fwCapacity, "
			+ " f_o_capacity AS foCapacity, fuel_oil_type AS fuelOilType, f_o_consum_speed AS foConsumpSpeed, g_o_capacity AS goCapacity, "
			+ " gas_oil_type AS gasOilType, g_o_consum AS goConsump, vessel_speed AS vesselSpeed, vessel_capacity AS vesselCapacity, "
			+ " vessel_iraq_capacity AS vesselIraqCapacity, created_by AS createdBy, created_dt AS createdDt, modified_by AS modifiedBy, "
			+ " modified_dt AS modifiedDt, acct_head_code AS acctHeadCode, flag, crane_capacity AS craneCapacity, no_of_reefer AS noOfReefer, "
			+ " geared, high_cube_load AS highCubeLoad, swl_capacity AS swlCapacity, deck, no_of_cranes AS noOfCranes, "
			+ " steaming_fuel AS steamingFuel, steaming_gas AS steamingGas, vessel_active AS vesselActive, summar_dwt AS summerDwt, "
			+ " summar_draft AS summerDraft, class_code AS classCode, summer_draft AS summerDraft, dwt, registry, nominal_teus AS nominalTeus, "
			+ " satc_no AS satcNo, fo_me_cons_12_kts AS foMeCons12Kts, fo_me_cons_13_kts AS foMeCons13Kts, fo_me_cons_14_kts AS foMeCons14Kts, "
			+ " fo_me_cons_15_kts AS foMeCons15Kts, fo_me_cons_16_kts AS foMeCons16Kts, fo_me_cons_17_kts AS foMeCons17Kts, "
			+ " per_aux_cons_sea AS perAuxConsSea, port_cons_with_cranes AS portConsWithCranes, port_cons_without_cranes AS portConsWithoutCranes,"
			+ " per_reefer_cons_sea AS perReeferConsSea, per_reefer_cons_port AS perReeferConsPort, mobile_number AS mobileNumber, status, "
			+ " vessel_draft_id AS vesselDraftId, from_date AS fromDate, to_date AS toDate, reg_ton AS regTon, "
			+ " commercial_category AS commercialCategory, commercial_vessel_type AS commercialVesselType, charter_type AS charterType, "
			+ " fuel_oil_cst AS fuelOilCst, no_of_reefer_under AS noOfReeferUnder, purchase_date AS purchaseDate, "
			+ " vessel_email_id AS vesselEmailId, minispeed AS miniSpeed, maxspeed AS maxSpeed FROM vessel_master where vessel_code = ? ";
	
	public static String getCompanySyncDetails = " SELECT company_code companycode, company_name companyname, address, ph_no phno, fax_no faxno, "
			+ " email, person_incharge personincharge, relationship, inter_comp_group intercompgroup, created_by createdby, "
			+ " created_date createddate, modified_by modifiedby, modified_date modifieddate, location, currency, short_name shortname, "
			+ " display_name displayname, display_address displayaddress, is_operation isoperation, country, account_head accounthead,"
			+ " intra_name intraname , vat_no vatno, active FROM company_master where company_code = ? ";
	
	public static String getVendorSyncDetails = " SELECT vendor_name , vendor_code , vendor_address, vendor_address1, vendor_country_id, "
			+ " vendor_off_tel_num, vendor_fax_num, vendor_telex_num, vendor_email, vendor_credit_limit, vendor_curr_code, vendor_exg_rate, "
			+ " vendor_contact_person, vendor_contact_email, vendor_contact_tel_num, vendor_contact_fax_num, vendor_type, vendor_jv_type, "
			+ " vendor_active, vendor_credit_period, vendor_credit_period_type, vendor_credit_amt, bene_bank_acct_num, bene_bank_acct_name, "
			+ " bene_address, bene_swift_code, corres_bank_acct_num, corres_bank_acct_name, corres_bank_acct_addr, corres_bank_swift_code, "
			+ " vendor_short_name, vendor_credit_amt_type, created_by, created_date, modified_by, modified_date, acct_head_code, bunker_supplier, "
			+ " opening_balance, opening_balance_dt, related_party, vat_no FROM vendor_master where vendor_code =? ";
	
	public static String getUserSyncDetails = "SELECT emp_id AS empId, emp_name AS empName, dt_of_join AS dtOfJoin, dt_of_birth AS dtOfBirth, "
			+ " brth_identy AS brthIdenty, blood_group AS bloodGroup, designation AS designation, dept AS dept, acct_head_code AS acctHeadCode, "
			+ " basic_pay AS basicPay, gross_sal AS grossSal, net_sal AS netSal, address AS address, contact_no AS contactNo, email_id AS emailId, "
			+ " password AS password, passport_no AS passportNo, place_issue AS placeIssue, status AS status, sa_right AS saRight, payment_mode AS paymentMode,"
			+ " bankacct_no AS bankAcctNo, created_by AS createdBy, created_dt AS createdDt, modified_by AS modifiedBy, modified_dt AS modifiedDt,"
			+ " dt_of_leave AS dtOfLeave, dt_probation_from AS dtProbationFrom, dt_probation_to AS dtProbationTo, confirmation_dt AS confirmationDt, "
			+ " company_code AS companyCode, access_status AS accessStatus, ch_password_dt AS chPasswordDt, login_flag AS loginFlag, port AS port, "
			+ " profile_img AS profileImg, service_loc AS serviceLoc, assigned_support_user AS assignedSupportUser, file_remarks AS fileRemarks, "
			+ " deactive_dt AS deactiveDt FROM employee_master WHERE login_flag = 'A' AND status = 'Y' and emp_id =? ";


	public static String getActivityCheckCount ="select count(*) from sync_voyage_trg where sync_on_off =true and service_name='Activity'"; 
	
	public static String getPortCheckCount ="select count(*) from sync_voyage_trg where sync_on_off =true and service_name='Port'";
	
	public static String getCountryCheckCount ="select count(*) from sync_voyage_trg where sync_on_off =true and service_name='Country'";
	
	public static String getVesselCheckCount ="select count(*) from sync_voyage_trg where sync_on_off =true and service_name='Vessel'";
	
	public static String getServiceCheckCount ="select count(*) from sync_voyage_trg where sync_on_off =true and service_name='Service'";
	
	public static String getDistanceCheckCount ="select count(*) from sync_voyage_trg where sync_on_off =true and service_name='Distance'";
	
	public static String getCompanyCheckCount ="select count(*) from sync_voyage_trg where sync_on_off =true and service_name='Company'";
	
	public static String getVendorCheckCount ="select count(*) from sync_voyage_trg where sync_on_off =true and service_name='Vendor'";
	
	public static String getUserCheckCount ="select count(*) from sync_voyage_trg where sync_on_off =true and service_name='User'";
	
	public static String getScheduleVoyageCheckCount = " select count(*) from sync_voyage_trg where sync_on_off =true and service_name='Schedule' ";
	
	public static String getSyncVoyageCheckCount = " select count(*) from sync_voyage_trg where sync_on_off =true and service_name='PlanVoyage' ";
	
	public static String checkVoyageType = "select third_party from voyage where voyage_id = ?";

	public static String inserLog_Safeen_Voyage = " insert into safeen_voyage_sync_log_detail (voyage,status,error_code,description,resp_description,service,created_dt) values (?,?,?,?,?,?,now()) ";

	public static String getVoyageLit =" SELECT distinct vvs.voyage_id voyageid FROM vessel_schedule vs join vsl_voyage_schedule vvs on vs.vessel_schedule_id=vvs.vessel_schedule_id "
			+ " join vsl_voyage_schedule_dtl vvsd on vvsd.vsl_voyage_schedule_id=vvs.vsl_voyage_schedule_id WHERE vvs.voyage_id NOT IN (SELECT voyage_id FROM voyage) and vvsd.eta > to_date('01/01/2025','dd/mm/yyyy')";

	public static String getScheduleVoyageSyncDetails ="select distinct vm.vessel_name vessel_name,vm.vessel_code vesselname, vm.registry , vm.imo_no imono, vm.call_sign callsign,"
			+ " vs.service_code||'-'||sm.sector_name sector_id ,sm.sector_code  service,'' as activityname,"
			+ " (SELECT TO_CHAR(MIN(eta), 'dd-mm-yyyy hh24:mi:ss') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id = vvs.vsl_voyage_schedule_id  ) AS schstartdate,"
			+ " (SELECT TO_CHAR(MAX(eta), 'dd-mm-yyyy hh24:mi:ss') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id = vvs.vsl_voyage_schedule_id) AS schenddate,"
			+ " '' vesseloptr,'' as reason , vvs.voyage_id as voyageid, vvsd.port_code as fromportid,vvsd.port_sequence as portsequence, vvsd.end_port as toportid, vvsd.eta AS eta,  "
			+ " '' as ata, vvsd.berth_hour as berthhour,vvsd.berth_min as berthmin,"
			+ " to_timestamp(to_char(vvsd.eta + interval '1h' * vvsd.berth_hour + interval '1m' * vvsd.berth_min, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') AS etb,"
			+ " ''as  atb, vvsd.port_stay_hour as stayhrs,vvsd.port_stay_min as staymin, '' as stayhrscon,"
			+ " TO_TIMESTAMP(TO_CHAR(vvsd.eta + INTERVAL '1h' * vvsd.berth_hour + INTERVAL '1h' * null_or_empty(vvsd.port_stay_hour,0) + INTERVAL '1m' * vvsd.berth_min + INTERVAL '1m' * null_or_empty(vvsd.port_stay_min,0), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') AS etd,  '' as atd,COALESCE(port_distance(vvsd.port_code, vvsd.end_port),vvsd.distance) AS distance,ROUND(vvsd.speed::numeric,2) AS speed,vvsd.steaming_hour as steaminghour, vvsd.steaming_min as steamingmin, "
			+ " vvsd.steaming_cont_hour as steamingconthour,'' as rotationno, vvs.approved_dt as createddate, vvs.approved_dt as modifieddt,"
			+ " 'Feedertech' as systemflag,case when vm.flag='T' then 'Third Party' when vm.flag = 'J' then 'JV Operated' when vm.flag = 'O' then 'Owned - Chartered out'  when vm.flag = 'C' then 'Chartered - MARSALINER'  when vm.flag = 'S' then 'Owned - MARSALINER' when vm.flag = 'R' then 'Owners Trading' when vm.flag = 'U' then 'Owners - ThirdParty' when vm.flag = 'V' then 'Owned - Tonnage' else '' END as typeofOperation"
			+ " from  vessel_schedule vs join vsl_voyage_schedule vvs on vs.vessel_schedule_id=vvs.vessel_schedule_id "
			+ " join vsl_voyage_schedule_dtl vvsd on vvsd.vsl_voyage_schedule_id=vvs.vsl_voyage_schedule_id left join vessel_master vm on vm.vessel_code =vs.vessel_code  "
			+ " left join sector_master sm on sm.sector_code  =vs.service_code where vvsd.is_hide!= 'Y' and  vvs.voyage_id =? order by portsequence asc";

	

	

	
	
}
