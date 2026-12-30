package com.feedertech.operation.report.monthendreport;

public class MonthEndReportQueryUtil {
	
	public static String INSERT_MONTH_END_REPORT_HDR = " INSERT INTO month_end_report_hdr("
			+ "vessel_code, created_by, created_on) "
			+ "VALUES (?, ?, now()) returning month_end_report_hdr_id";
	
	
	
	public static String INSERT_MONTH_END_REPORT_DTL = " INSERT INTO month_end_report_dtl("
			+ "month_end_report_hdr_id, month_report, passage_hrs, passage_fuel, passage_do, passage_hfo, passage_rate, "
			+ "manoevering_hrs, manoevering_fuel, manoevering_do, manoevering_hfo, manoevering_rate, anchorage_hrs, anchorage_fuel, "
			+ "anchorage_do, anchorage_hfo, anchorage_rate, port_hrs, port_fuel, port_do, port_hfo, port_rate, distance, speed,"
			+ "slip, fo_flow_meter_me, fo_flow_meter_me_con, fo_flow_meter_ae, fo_flow_meter_ae_con, fo_flow_meter_blr, fo_flow_meter_blr_con,"
			+ "fo_hfo_consumed, fl_mtr_cons, lo_lukoil_navigo_6so_used, lo_lukoil_navigo_6so_rcvd, lo_lukoil_navigo_6so_rob, "
			+ "lo_lukoil_navigo_6so_rate, lo_lukoil_navigo_70mcl_used, lo_lukoil_navigo_70mcl_rcvd, lo_lukoil_navigo_70mcl_rob,"
			+ "lo_lukoil_navigo_70mcl_rate, lo_lukoil_navigo_100mcl_used, lo_lukoil_navigo_100mcl_rcvd, lo_lukoil_navigo_100mcl_rob,"
			+ "lo_lukoil_navigo_100mcl_rate, lo_navigo_tpeo_3030_used, lo_navigo_tpeo_3030_rcvd, lo_navigo_tpeo_3030_rob, "
			+ "lo_navigo_tpeo_3030_rate, lo_navigo_tpeo_4040_used, lo_navigo_tpeo_4040_rcvd, lo_navigo_tpeo_4040_rob, "
			+ "lo_navigo_tpeo_4040_rate, ae_r_hours, total_hrs, che_cool_treat_nclt_used, che_cool_treat_nclt_rcvd, che_cool_treat_nclt_rob, "
			+ "che_bwt_one_shot_used, che_bwt_one_shot_rcvd, che_bwt_one_shot_rob, radar_x, radar_s, m_eng_sump_level, fresh_water_rcvd, "
			+ "fresh_water_made, fresh_water_used, fresh_water_daily, fresh_water_rob, created_by, created_on) "
			+ "VALUES (:monthEndReportHdrId, :month, :passageHrs, :passageFuel, :passageDo, :passageHfo,:passageRate, "
			+ ":manoeveringHrs, :manoeveringFuel, :manoeveringDo, :manoeveringHfo, :manoeveringRate, :anchorageHrs, :anchorageFuel, "
			+ ":anchorageDo, :anchorageHfo, :anchorageRate, :portHrs, :portFuel, :portDo, :portHfo, :portRate, :distance, :speed, "
			+ ":slip, :foFlowMeterMe, :foFlowMeterMeCon, :foFlowMeterAe, :foFlowMeterAeCon, :foFlowMeterBlr, :foFlowMeterBlrCon, "
			+ ":foHfoConsumed, :flMtrCons, :loLukoilNavigo6soUsed, :loLukoilNavigo6soRcvd, :loLukoilNavigo6soRob, "
			+ ":loLukoilNavigo6soRate, :loLukoilNavigo70MclUsed, :loLukoilNavigo70MclRcvd, :loLukoilNavigo70MclRob, "
			+ ":loLukoilNavigo70MclRate, :loLukoilNavigo100MclUsed, :loLukoilNavigo100MclRcvd, :loLukoilNavigo100MclRob, "
			+ ":loLukoilNavigo100MclRate, :loNavigoTpeo3030Used, :loNavigoTpeo3030Rcvd, :loNavigoTpeo3030Rob, "
			+ ":loNavigoTpeo3030Rate, :loNavigoTpeo4040Used, :loNavigoTpeo4040Rcvd, :loNavigoTpeo4040Rob, "
			+ ":loNavigoTpeo4040Rate, :aeRHours, :totalHrs, :cheCoolTreatNcltUsed, :cheCoolTreatNcltRcvd, :cheCoolTreatNcltRob, "
			+ ":cheBwtOneShotUsed, :cheBwtOneShotRcvd, :cheBwtOneShotRob, :radarX, :radarS, :mEngSumpLevel, :freshWaterRcvd, "
			+ ":freshWaterMade, :freshWaterUsed, :freshWaterDaily, :freshWaterRob, :createdBy, now())";
	
	public static String GET_MONTH_END_REPORT_HDR_ID = "SELECT month_end_report_hdr_id from month_end_report_hdr where vessel_code = ?";
	
	public static String getVesselList(String vesselCode){
		String SELECT_ACTIVE_VESSELS = "select distinct vessel_code as id, vessel_code || '-' || vessel_name as text from vessel_master ve "
				+ "where vessel_active='Y' AND ve.vessel_code IN ("+vesselCode+")";
		return SELECT_ACTIVE_VESSELS;
	}
	
	public static final String GET_MONTH_END_REPORT_DTL = "SELECT month_end_report_dtl_id, "
			+ "month_end_report_hdr_id, month_report as month, passage_hrs, passage_fuel, passage_do, passage_hfo, passage_rate, "
			+ "manoevering_hrs, manoevering_fuel, manoevering_do, manoevering_hfo, manoevering_rate, anchorage_hrs, anchorage_fuel,to_date(month_report,'MON-YY') as dateConver, "
			+ "anchorage_do, anchorage_hfo, anchorage_rate, port_hrs, port_fuel, port_do, port_hfo, port_rate, distance, speed,"
			+ "slip, fo_flow_meter_me, fo_flow_meter_me_con, fo_flow_meter_ae, fo_flow_meter_ae_con, fo_flow_meter_blr, fo_flow_meter_blr_con,"
			+ "fo_hfo_consumed, fl_mtr_cons, lo_lukoil_navigo_6so_used as loLukoilNavigo6soUsed, lo_lukoil_navigo_6so_rcvd as loLukoilNavigo6soRcvd, lo_lukoil_navigo_6so_rob as loLukoilNavigo6soRob, "
			+ "lo_lukoil_navigo_6so_rate as loLukoilNavigo6soRate, lo_lukoil_navigo_70mcl_used as loLukoilNavigo70MclUsed, lo_lukoil_navigo_70mcl_rcvd as loLukoilNavigo70MclRcvd, lo_lukoil_navigo_70mcl_rob as loLukoilNavigo70MclRob,"
			+ "lo_lukoil_navigo_70mcl_rate as loLukoilNavigo70MclRate, lo_lukoil_navigo_100mcl_used as loLukoilNavigo100MclUsed, lo_lukoil_navigo_100mcl_rcvd as loLukoilNavigo100MclRcvd, lo_lukoil_navigo_100mcl_rob as loLukoilNavigo100MclRob,"
			+ "lo_lukoil_navigo_100mcl_rate as loLukoilNavigo100MclRate, lo_navigo_tpeo_3030_used as loNavigoTpeo3030Used, lo_navigo_tpeo_3030_rcvd as loNavigoTpeo3030Rcvd, lo_navigo_tpeo_3030_rob as loNavigoTpeo3030Rob, "
			+ "lo_navigo_tpeo_3030_rate as loNavigoTpeo3030Rate, lo_navigo_tpeo_4040_used as loNavigoTpeo4040Used, lo_navigo_tpeo_4040_rcvd as loNavigoTpeo4040Rcvd, lo_navigo_tpeo_4040_rob as loNavigoTpeo4040Rob, "
			+ "lo_navigo_tpeo_4040_rate as loNavigoTpeo4040Rate, ae_r_hours, total_hrs, che_cool_treat_nclt_used, che_cool_treat_nclt_rcvd, che_cool_treat_nclt_rob, "
			+ "che_bwt_one_shot_used, che_bwt_one_shot_rcvd, che_bwt_one_shot_rob, radar_x, radar_s, m_eng_sump_level, fresh_water_rcvd, "
			+ "fresh_water_made, fresh_water_used, fresh_water_daily, fresh_water_rob FROM month_end_report_dtl "
			+ "WHERE month_end_report_hdr_id = (select month_end_report_hdr_id from month_end_report_hdr where vessel_code = ?) order by dateConver";
	
	public static final String GET_ALL_MONTH_END_REPORT_DTL = "SELECT md.month_end_report_dtl_id, "
			+ "md.month_end_report_hdr_id, mh.vessel_code, month_report as month, passage_hrs, passage_fuel, passage_do, passage_hfo, passage_rate, "
			+ "manoevering_hrs, manoevering_fuel, manoevering_do, manoevering_hfo, manoevering_rate, anchorage_hrs, anchorage_fuel, "
			+ "anchorage_do, anchorage_hfo, anchorage_rate, port_hrs, port_fuel, port_do, port_hfo, port_rate, distance, speed,"
			+ "slip, fo_flow_meter_me, fo_flow_meter_me_con, fo_flow_meter_ae, fo_flow_meter_ae_con, fo_flow_meter_blr, fo_flow_meter_blr_con,"
			+ "fo_hfo_consumed, fl_mtr_cons, lo_lukoil_navigo_6so_used as loLukoilNavigo6soUsed, lo_lukoil_navigo_6so_rcvd as loLukoilNavigo6soRcvd, lo_lukoil_navigo_6so_rob as loLukoilNavigo6soRob, "
			+ "lo_lukoil_navigo_6so_rate as loLukoilNavigo6soRate, lo_lukoil_navigo_70mcl_used as loLukoilNavigo70MclUsed, lo_lukoil_navigo_70mcl_rcvd as loLukoilNavigo70MclRcvd, lo_lukoil_navigo_70mcl_rob as loLukoilNavigo70MclRob,"
			+ "lo_lukoil_navigo_70mcl_rate as loLukoilNavigo70MclRate, lo_lukoil_navigo_100mcl_used as loLukoilNavigo100MclUsed, lo_lukoil_navigo_100mcl_rcvd as loLukoilNavigo100MclRcvd, lo_lukoil_navigo_100mcl_rob as loLukoilNavigo100MclRob,"
			+ "lo_lukoil_navigo_100mcl_rate as loLukoilNavigo100MclRate, lo_navigo_tpeo_3030_used as loNavigoTpeo3030Used, lo_navigo_tpeo_3030_rcvd as loNavigoTpeo3030Rcvd, lo_navigo_tpeo_3030_rob as loNavigoTpeo3030Rob, "
			+ "lo_navigo_tpeo_3030_rate as loNavigoTpeo3030Rate, lo_navigo_tpeo_4040_used as loNavigoTpeo4040Used, lo_navigo_tpeo_4040_rcvd as loNavigoTpeo4040Rcvd, lo_navigo_tpeo_4040_rob as loNavigoTpeo4040Rob, "
			+ "lo_navigo_tpeo_4040_rate as loNavigoTpeo4040Rate, ae_r_hours, total_hrs, che_cool_treat_nclt_used, che_cool_treat_nclt_rcvd, che_cool_treat_nclt_rob, "
			+ "che_bwt_one_shot_used, che_bwt_one_shot_rcvd, che_bwt_one_shot_rob, radar_x, radar_s, m_eng_sump_level, fresh_water_rcvd, "
			+ "fresh_water_made, fresh_water_used, fresh_water_daily, fresh_water_rob FROM month_end_report_dtl md "
			+ "inner join month_end_report_hdr mh on mh.month_end_report_hdr_id = md.month_end_report_hdr_id ";
			

	public static String getMonthEndReportChart(String vesselCode){ 
		String GET_MONTH_END_REPORT_CHART = "t as (  select  substring(month_report,1,3) mon,to_date(month_report,'Mon'), substring(month_report,5,2),md.*,mh.vessel_code from month_end_report_dtl md "
				+ "inner join month_end_report_hdr mh on mh.month_end_report_hdr_id = md.month_end_report_hdr_id where substring(month_report,5,2)::text=:year "
				+ "order by  mh.vessel_code ,substring(month_report,5,2) desc ,to_date(substring(month_report,1,3),'Mon') ), "
				+ "t1 as (select  month_list.vessel_code, passage_rate,lo_lukoil_navigo_70mcl_rate,speed from month_list "
				+ "left join (select * from t where t.mon=:mon ";
		if(vesselCode != null && !vesselCode.isEmpty()){
			GET_MONTH_END_REPORT_CHART	+= " and t.vessel_code in ("+vesselCode+") ";
		}
		GET_MONTH_END_REPORT_CHART	+= ") as t on t.vessel_code = month_list.vessel_code ) "
				+ "select  string_agg(concat(coalesce(round(passage_rate::numeric,2)::varchar,''),',',coalesce(round(lo_lukoil_navigo_70mcl_rate::numeric,2)::varchar ,''),',',coalesce(round(speed::numeric,2)::varchar,'')),',') from t1 ";
		return GET_MONTH_END_REPORT_CHART;
	}
	


	public static String getMonthEndReportSecondChart(String vesselCode){ 
		String GET_MONTH_END_REPORT_CHART = "t as (  select  substring(month_report,1,3) mon,to_date(month_report,'Mon'), substring(month_report,5,2),md.*,mh.vessel_code from month_end_report_dtl md "
				+ "inner join month_end_report_hdr mh on mh.month_end_report_hdr_id = md.month_end_report_hdr_id where substring(month_report,5,2)::text=:year "
				+ "order by  mh.vessel_code ,substring(month_report,5,2) desc ,to_date(substring(month_report,1,3),'Mon') ), "
				+ "t1 as (select  month_list.vessel_code, lo_navigo_tpeo_3030_used,ae_r_hours from month_list "
				+ "left join (select * from t where t.mon=:mon ";
		if(vesselCode != null && !vesselCode.isEmpty()){
			GET_MONTH_END_REPORT_CHART	+= " and t.vessel_code in ("+vesselCode+") ";
		}
		GET_MONTH_END_REPORT_CHART	+= ") as t on t.vessel_code = month_list.vessel_code ) "
				+ "select  string_agg(concat(coalesce(round(lo_navigo_tpeo_3030_used::numeric,2)::varchar,''),',',coalesce(round(ae_r_hours::numeric,2)::varchar ,'')),',') from t1 ";
		return GET_MONTH_END_REPORT_CHART;
	}
	
	
	
	
	public static final String GET_MONTH_END_REPORT_CHART_HEADER = "select string_agg( distinct vessel_code,',' order by vessel_code) from month_end_report_hdr mh inner join month_end_report_dtl md on " 
			+ "md.month_end_report_hdr_id = mh.month_end_report_hdr_id where to_char(to_date(md.month_report,'MON-yy'),'yy')::text in( ?)";
	
	public static final String GET_YEAR = "select distinct substring(month_report,5,2)::text as id, ('2'||lpad(substring(month_report,5,2),3,'0')) as text from month_end_report_dtl  order by id";
	
	public static final String DELETE_MONTH_END_REPORT_DETAIL = "delete from  month_end_report_dtl where month_end_report_hdr_id = ? and month_report=? ";

	public static final String VESSEL_LIST = "select distinct rh.vessel_code as id,rh.vessel_code||'-'||vm.vessel_name as text from month_end_report_hdr rh inner join vessel_master vm on vm.vessel_code=rh.vessel_code order by rh.vessel_code";

	public static final String MONTH_LIST = "select distinct  substring(month_report,1,3)||'-'||substring(month_report,5,2) id,substring(month_report,1,3)||'-'||substring(month_report,5,2) as text,to_date(substring(month_report,1,3),'Mon') dat,substring(month_report,5,2) as yr  from month_end_report_dtl where substring(month_report,5,2)::text in ( :year) order by yr,dat";
	
	public static final String GET_MONTH_END_REPORT_HDR = "select vessel_code, month_end_report_hdr_id from month_end_report_hdr";
	
	public static final String DELETE_MONTH_END_REPORT_DTL = "delete from  month_end_report_dtl where month_end_report_dtl_id=? ";
	
	public static final String GET_MONTH_END_REPORT_BY_HDR_DTL_ID="SELECT month_end_report_dtl_id as monthEndReportDtlId, "
			+ " mh.month_end_report_hdr_id as monthEndReportHdrId,mh.vessel_code as vesselCode,month_report as month,passage_hrs as passageHrs, passage_fuel as passageFuel,passage_do as passageDo, passage_hfo as	passageHfo, passage_rate as passageRate," 
			+ " manoevering_hrs as manoeveringHrs,manoevering_fuel as manoeveringFuel,manoevering_do as manoeveringDo, manoevering_hfo as manoeveringHfo, manoevering_rate as manoeveringRate, anchorage_hrs as anchorageHrs, anchorage_fuel as anchorageFuel," 
			+ " anchorage_do as anchorageDo,anchorage_hfo as anchorageHfo,anchorage_rate as anchorageRate,port_hrs as portHrs, port_fuel as portFuel,port_do as portDo,port_hfo as portHfo, port_rate as portRate,distance, speed,"
			+ " slip, fo_flow_meter_me as foFlowMeterMe, fo_flow_meter_me_con as foFlowMeterMeCon, fo_flow_meter_ae foFlowMeterAe, fo_flow_meter_ae_con as foFlowMeterAeCon, fo_flow_meter_blr as foFlowMeterBlr, fo_flow_meter_blr_con as foFlowMeterBlrCon,"
			+ " fo_hfo_consumed as  foHfoConsumed, fl_mtr_cons as flMtrCons, lo_lukoil_navigo_6so_used as loLukoilNavigo6soUsed, lo_lukoil_navigo_6so_rcvd as loLukoilNavigo6soRcvd, lo_lukoil_navigo_6so_rob as loLukoilNavigo6soRob," 
			+ " lo_lukoil_navigo_6so_rate as loLukoilNavigo6soRate, lo_lukoil_navigo_70mcl_used as loLukoilNavigo70MclUsed, lo_lukoil_navigo_70mcl_rcvd as loLukoilNavigo70MclRcvd, lo_lukoil_navigo_70mcl_rob as loLukoilNavigo70MclRob,"
			+ " lo_lukoil_navigo_70mcl_rate as loLukoilNavigo70MclRate, lo_lukoil_navigo_100mcl_used as loLukoilNavigo100MclUsed, lo_lukoil_navigo_100mcl_rcvd as loLukoilNavigo100MclRcvd, lo_lukoil_navigo_100mcl_rob as loLukoilNavigo100MclRob,"
			+ " lo_lukoil_navigo_100mcl_rate as loLukoilNavigo100MclRate, lo_navigo_tpeo_3030_used as loNavigoTpeo3030Used, lo_navigo_tpeo_3030_rcvd as loNavigoTpeo3030Rcvd, lo_navigo_tpeo_3030_rob as loNavigoTpeo3030Rob, " 
			+ " lo_navigo_tpeo_3030_rate as loNavigoTpeo3030Rate, lo_navigo_tpeo_4040_used as loNavigoTpeo4040Used, lo_navigo_tpeo_4040_rcvd as loNavigoTpeo4040Rcvd, lo_navigo_tpeo_4040_rob as loNavigoTpeo4040Rob, "
			+ " lo_navigo_tpeo_4040_rate as loNavigoTpeo4040Rate, ae_r_hours as aeRHours, total_hrs as totalHrs, che_cool_treat_nclt_used as cheCoolTreatNcltUsed, che_cool_treat_nclt_rcvd as cheCoolTreatNcltRcvd, che_cool_treat_nclt_rob as cheCoolTreatNcltRob, " 
			+ " che_bwt_one_shot_used as cheBwtOneShotUsed, che_bwt_one_shot_rcvd as cheBwtOneShotRcvd, che_bwt_one_shot_rob as cheBwtOneShotRob, radar_x as radarX, radar_s as radarS, m_eng_sump_level as mEngSumpLevel, fresh_water_rcvd as freshWaterRcvd, " 
			+ " fresh_water_made as freshWaterMade, fresh_water_used as freshWaterUsed, fresh_water_daily as freshWaterDaily, fresh_water_rob as freshWaterRob FROM month_end_report_dtl md inner join  month_end_report_hdr mh on mh.month_end_report_hdr_id=md.month_end_report_hdr_id "
			+ " WHERE month_end_report_dtl_id=?";


         public static final String Update_Month_End_Report_Dtl=" Update  month_end_report_dtl set month_end_report_hdr_id=:monthEndReportHdrId, month_report=:month, passage_hrs=:passageHrs, passage_fuel=:passageFuel, passage_do=:passageDo, passage_hfo=:passageHfo, passage_rate=:passageRate, "
			+ "manoevering_hrs=:manoeveringHrs, manoevering_fuel=:manoeveringFuel, manoevering_do=:manoeveringDo, manoevering_hfo=:manoeveringHfo, manoevering_rate=:manoeveringRate, anchorage_hrs=:anchorageHrs, anchorage_fuel=:anchorageFuel, "
			+ "anchorage_do=:anchorageDo, anchorage_hfo=:anchorageHfo, anchorage_rate=:anchorageRate, port_hrs=:portHrs, port_fuel=:portFuel, port_do=:portDo, port_hfo=:portHfo, port_rate=:portRate, distance=:distance, speed=:speed,"
			+ "slip=:slip, fo_flow_meter_me=:foFlowMeterMe, fo_flow_meter_me_con=:foFlowMeterMeCon, fo_flow_meter_ae=:foFlowMeterAe, fo_flow_meter_ae_con=:foFlowMeterAeCon, fo_flow_meter_blr=:foFlowMeterBlr, fo_flow_meter_blr_con=:foFlowMeterBlrCon,"
			+ "fo_hfo_consumed=:foHfoConsumed, fl_mtr_cons=:flMtrCons, lo_lukoil_navigo_6so_used=:loLukoilNavigo6soUsed, lo_lukoil_navigo_6so_rcvd=:loLukoilNavigo6soRcvd, lo_lukoil_navigo_6so_rob=:loLukoilNavigo6soRob, "
			+ "lo_lukoil_navigo_6so_rate=:loLukoilNavigo6soRate, lo_lukoil_navigo_70mcl_used=:loLukoilNavigo70MclUsed, lo_lukoil_navigo_70mcl_rcvd=:loLukoilNavigo70MclRcvd, lo_lukoil_navigo_70mcl_rob=:loLukoilNavigo70MclRob,"
			+ "lo_lukoil_navigo_70mcl_rate=:loLukoilNavigo70MclRate, lo_lukoil_navigo_100mcl_used=:loLukoilNavigo100MclUsed, lo_lukoil_navigo_100mcl_rcvd=:loLukoilNavigo100MclRcvd, lo_lukoil_navigo_100mcl_rob=:loLukoilNavigo100MclRob,"
			+ "lo_lukoil_navigo_100mcl_rate=:loLukoilNavigo100MclRate, lo_navigo_tpeo_3030_used=:loNavigoTpeo3030Used, lo_navigo_tpeo_3030_rcvd=:loNavigoTpeo3030Rcvd, lo_navigo_tpeo_3030_rob=:loNavigoTpeo3030Rob, "
			+ "lo_navigo_tpeo_3030_rate=:loNavigoTpeo3030Rate, lo_navigo_tpeo_4040_used=:loNavigoTpeo4040Used, lo_navigo_tpeo_4040_rcvd=:loNavigoTpeo4040Rcvd, lo_navigo_tpeo_4040_rob=:loNavigoTpeo4040Rob, "
			+ "lo_navigo_tpeo_4040_rate=:loNavigoTpeo4040Rate, ae_r_hours=:aeRHours, total_hrs=:totalHrs, che_cool_treat_nclt_used=:cheCoolTreatNcltUsed, che_cool_treat_nclt_rcvd=:cheCoolTreatNcltRcvd, che_cool_treat_nclt_rob=:cheCoolTreatNcltRob, "
			+ "che_bwt_one_shot_used=:cheBwtOneShotUsed, che_bwt_one_shot_rcvd=:cheBwtOneShotRcvd, che_bwt_one_shot_rob=:cheBwtOneShotRob, radar_x=:radarX, radar_s=:radarS, m_eng_sump_level=:mEngSumpLevel, fresh_water_rcvd=:freshWaterRcvd, "
			+ "fresh_water_made=:freshWaterMade, fresh_water_used=:freshWaterUsed, fresh_water_daily=:freshWaterDaily, fresh_water_rob=:freshWaterRob,modified_by=:createdBy,modified_on=now() where month_end_report_dtl_id=:monthEndReportDtlId";
         
         
     	public static final String GET_Count = "select count(*) from month_end_report_dtl where month_report=? and month_end_report_hdr_id=?";
     	
     	public static final String GET_Count_Update = "select count(*) from month_end_report_dtl where month_report=? and month_end_report_hdr_id=? and month_end_report_dtl_id <> ?";

		public static String getAllVesselList() {
		String allVesselList="select distinct vessel_code as id, vessel_code || '-' || vessel_name as text from vessel_master ve "
				+ "where vessel_active='Y'";
			return allVesselList;
		}

     public static String Get_Vessel_Edit="select distinct vessel_code as id, vessel_code || '-' || vessel_name as text from vessel_master ve where vessel_active='Y' "
                               + " union "
                          + " select distinct vessel_code as id, vessel_code || '-' || vessel_name as text from vessel_master ve where vessel_code=?";
}
