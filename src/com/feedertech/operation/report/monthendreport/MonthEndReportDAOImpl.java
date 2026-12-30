package com.feedertech.operation.report.monthendreport;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.excel.importexport.ReportConstants;
import com.feedertech.common.model.HighChartColumnBean;
import com.feedertech.common.model.HighChartColumnHeadingBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class MonthEndReportDAOImpl implements MonthEndReportDAO {
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@SuppressWarnings("deprecation")
	@Override
	@Transactional
	public MonthEndReportResultBean insertMonthEndReport(List<MonthEndReportDtl> monthEndReportDtlList) {
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		int count=0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			Map<String, Integer> attrMap = getMonthEndReportHdrMap();
			for (int index = 0; index < monthEndReportDtlList.size(); index++) {
				MonthEndReportDtl monthEndReportDtl = monthEndReportDtlList.get(index);
				MapSqlParameterSource params = new MapSqlParameterSource();
				Integer monthEndReportHdrId = null;
				if(attrMap != null && attrMap.containsKey(monthEndReportDtl.getVesselCode())){
					monthEndReportHdrId = attrMap.get(monthEndReportDtl.getVesselCode());
					count = jdbcTemplate.queryForInt(MonthEndReportQueryUtil.GET_Count, monthEndReportDtl.getMonth().toUpperCase(), monthEndReportHdrId);

				}
				

				if(count ==0){
				if (monthEndReportHdrId == null) {
					monthEndReportHdrId = jdbcTemplate.queryForInt(MonthEndReportQueryUtil.INSERT_MONTH_END_REPORT_HDR, monthEndReportDtl.getVesselCode(), userId);
					attrMap.put(monthEndReportDtl.getVesselCode(), monthEndReportHdrId);
				}
				params.addValue("monthEndReportHdrId", monthEndReportHdrId).addValue("month", monthEndReportDtl.getMonth().toUpperCase())
						.addValue("passageHrs", monthEndReportDtl.getPassageHrs()).addValue("passageFuel", monthEndReportDtl.getPassageFuel())
						.addValue("passageDo", monthEndReportDtl.getPassageDo()).addValue("passageHfo", monthEndReportDtl.getPassageHfo())
						.addValue("passageRate", monthEndReportDtl.getPassageRate()).addValue("manoeveringHrs", monthEndReportDtl.getManoeveringHrs())
						.addValue("manoeveringFuel", monthEndReportDtl.getManoeveringFuel()).addValue("manoeveringDo", monthEndReportDtl.getManoeveringDo())
						.addValue("manoeveringHfo", monthEndReportDtl.getManoeveringHfo()).addValue("manoeveringRate", monthEndReportDtl.getManoeveringRate())
						.addValue("anchorageHrs", monthEndReportDtl.getAnchorageHrs()).addValue("anchorageFuel", monthEndReportDtl.getAnchorageFuel())
						.addValue("anchorageDo", monthEndReportDtl.getAnchorageDo()).addValue("anchorageHfo", monthEndReportDtl.getAnchorageHfo())
						.addValue("anchorageRate", monthEndReportDtl.getAnchorageRate()).addValue("portHrs", monthEndReportDtl.getPortHrs())
						.addValue("portFuel", monthEndReportDtl.getPortFuel()).addValue("portDo", monthEndReportDtl.getPortDo())
						.addValue("portHfo", monthEndReportDtl.getPortHfo()).addValue("portRate", monthEndReportDtl.getPortRate())
						.addValue("distance", monthEndReportDtl.getDistance()).addValue("speed", monthEndReportDtl.getSpeed()).addValue("slip", monthEndReportDtl.getSlip())
						.addValue("foFlowMeterMe", monthEndReportDtl.getFoFlowMeterMe()).addValue("foFlowMeterMeCon", monthEndReportDtl.getFoFlowMeterMeCon())
						.addValue("foFlowMeterAe", monthEndReportDtl.getFoFlowMeterAe()).addValue("foFlowMeterAeCon", monthEndReportDtl.getFoFlowMeterAeCon())
						.addValue("foFlowMeterBlr", monthEndReportDtl.getFoFlowMeterBlr()).addValue("foFlowMeterBlrCon", monthEndReportDtl.getFoFlowMeterBlrCon())
						.addValue("foHfoConsumed", monthEndReportDtl.getFoHfoConsumed()).addValue("flMtrCons", monthEndReportDtl.getFlMtrCons())
						.addValue("loLukoilNavigo6soUsed", monthEndReportDtl.getLoLukoilNavigo6soUsed())
						.addValue("loLukoilNavigo6soRcvd", monthEndReportDtl.getLoLukoilNavigo6soRcvd())
						.addValue("loLukoilNavigo6soRob", monthEndReportDtl.getLoLukoilNavigo6soRob())
						.addValue("loLukoilNavigo6soRate", monthEndReportDtl.getLoLukoilNavigo6soRate())
						.addValue("loLukoilNavigo70MclUsed", monthEndReportDtl.getLoLukoilNavigo70MclUsed())
						.addValue("loLukoilNavigo70MclRcvd", monthEndReportDtl.getLoLukoilNavigo70MclRcvd())
						.addValue("loLukoilNavigo70MclRob", monthEndReportDtl.getLoLukoilNavigo70MclRob())
						.addValue("loLukoilNavigo70MclRate", monthEndReportDtl.getLoLukoilNavigo70MclRate())
						.addValue("loLukoilNavigo100MclUsed", monthEndReportDtl.getLoLukoilNavigo100MclUsed())
						.addValue("loLukoilNavigo100MclRcvd", monthEndReportDtl.getLoLukoilNavigo100MclRcvd())
						.addValue("loLukoilNavigo100MclRob", monthEndReportDtl.getLoLukoilNavigo100MclRob())
						.addValue("loLukoilNavigo100MclRate", monthEndReportDtl.getLoLukoilNavigo100MclRate())
						.addValue("loNavigoTpeo3030Used", monthEndReportDtl.getLoNavigoTpeo3030Used())
						.addValue("loNavigoTpeo3030Rcvd", monthEndReportDtl.getLoNavigoTpeo3030Rcvd()).addValue("loNavigoTpeo3030Rob", monthEndReportDtl.getLoNavigoTpeo3030Rob())
						.addValue("loNavigoTpeo3030Rate", monthEndReportDtl.getLoNavigoTpeo3030Rate())
						.addValue("loNavigoTpeo4040Used", monthEndReportDtl.getLoNavigoTpeo4040Used())
						.addValue("loNavigoTpeo4040Rcvd", monthEndReportDtl.getLoNavigoTpeo4040Rcvd()).addValue("loNavigoTpeo4040Rob", monthEndReportDtl.getLoNavigoTpeo4040Rob())
						.addValue("loNavigoTpeo4040Rate", monthEndReportDtl.getLoNavigoTpeo4040Rate()).addValue("aeRHours", monthEndReportDtl.getAeRHours())
						.addValue("totalHrs", monthEndReportDtl.getTotalHrs()).addValue("cheCoolTreatNcltUsed", monthEndReportDtl.getCheCoolTreatNcltUsed())
						.addValue("cheCoolTreatNcltRcvd", monthEndReportDtl.getCheCoolTreatNcltRcvd()).addValue("cheCoolTreatNcltRob", monthEndReportDtl.getCheCoolTreatNcltRob())
						.addValue("cheBwtOneShotUsed", monthEndReportDtl.getCheBwtOneShotUsed()).addValue("cheBwtOneShotRcvd", monthEndReportDtl.getCheBwtOneShotRcvd())
						.addValue("cheBwtOneShotRob", monthEndReportDtl.getCheBwtOneShotRob()).addValue("radarX", monthEndReportDtl.getRadarX())
						.addValue("radarS", monthEndReportDtl.getRadarS()).addValue("mEngSumpLevel", monthEndReportDtl.getmEngSumpLevel())
						.addValue("freshWaterRcvd", monthEndReportDtl.getFreshWaterRcvd()).addValue("freshWaterMade", monthEndReportDtl.getFreshWaterMade())
						.addValue("freshWaterUsed", monthEndReportDtl.getFreshWaterUsed()).addValue("freshWaterDaily", monthEndReportDtl.getFreshWaterDaily())
						.addValue("freshWaterRob", monthEndReportDtl.getFreshWaterRob())
						.addValue("createdBy", userId);
				jdbcTemplate.update(MonthEndReportQueryUtil.DELETE_MONTH_END_REPORT_DETAIL, monthEndReportHdrId, monthEndReportDtl.getMonth().toUpperCase());
				namedParameterJdbcTemplate.update(MonthEndReportQueryUtil.INSERT_MONTH_END_REPORT_DTL, params);
				resultBean.setSuccess(true);
			}
				else{
					resultBean.setMessage("Data Already Exists!");
					resultBean.setSuccess(false);
				}
		
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	
	

	@Override
	public MonthEndReportResultBean updatemonthendreport(List<MonthEndReportDtl> dtl) {
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		int count=0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			Map<String, Integer> attrMap = getMonthEndReportHdrMap();
			for (int index = 0; index < dtl.size(); index++) {
				MonthEndReportDtl monthEndReportDtl = dtl.get(index);
				MapSqlParameterSource params = new MapSqlParameterSource();
				Integer monthEndReportHdrId = monthEndReportDtl.getMonthEndReportHdrId();
				if(attrMap != null && attrMap.containsKey(monthEndReportDtl.getVesselCode())){
					monthEndReportHdrId = attrMap.get(monthEndReportDtl.getVesselCode());
					 count = jdbcTemplate.queryForInt(MonthEndReportQueryUtil.GET_Count_Update, monthEndReportDtl.getMonth().toUpperCase(), monthEndReportHdrId,monthEndReportDtl.getMonthEndReportDtlId());

				}
				if(count ==0){
				if (monthEndReportHdrId == null) {
					monthEndReportHdrId = jdbcTemplate.queryForInt(MonthEndReportQueryUtil.INSERT_MONTH_END_REPORT_HDR, monthEndReportDtl.getVesselCode(), userId);
					attrMap.put(monthEndReportDtl.getVesselCode(), monthEndReportHdrId);
				}
				params.addValue("monthEndReportHdrId", monthEndReportHdrId).addValue("month", monthEndReportDtl.getMonth().toUpperCase())
						.addValue("passageHrs", monthEndReportDtl.getPassageHrs()).addValue("passageFuel", monthEndReportDtl.getPassageFuel())
						.addValue("passageDo", monthEndReportDtl.getPassageDo()).addValue("passageHfo", monthEndReportDtl.getPassageHfo())
						.addValue("passageRate", monthEndReportDtl.getPassageRate()).addValue("manoeveringHrs", monthEndReportDtl.getManoeveringHrs())
						.addValue("manoeveringFuel", monthEndReportDtl.getManoeveringFuel()).addValue("manoeveringDo", monthEndReportDtl.getManoeveringDo())
						.addValue("manoeveringHfo", monthEndReportDtl.getManoeveringHfo()).addValue("manoeveringRate", monthEndReportDtl.getManoeveringRate())
						.addValue("anchorageHrs", monthEndReportDtl.getAnchorageHrs()).addValue("anchorageFuel", monthEndReportDtl.getAnchorageFuel())
						.addValue("anchorageDo", monthEndReportDtl.getAnchorageDo()).addValue("anchorageHfo", monthEndReportDtl.getAnchorageHfo())
						.addValue("anchorageRate", monthEndReportDtl.getAnchorageRate()).addValue("portHrs", monthEndReportDtl.getPortHrs())
						.addValue("portFuel", monthEndReportDtl.getPortFuel()).addValue("portDo", monthEndReportDtl.getPortDo())
						.addValue("portHfo", monthEndReportDtl.getPortHfo()).addValue("portRate", monthEndReportDtl.getPortRate())
						.addValue("distance", monthEndReportDtl.getDistance()).addValue("speed", monthEndReportDtl.getSpeed()).addValue("slip", monthEndReportDtl.getSlip())
						.addValue("foFlowMeterMe", monthEndReportDtl.getFoFlowMeterMe()).addValue("foFlowMeterMeCon", monthEndReportDtl.getFoFlowMeterMeCon())
						.addValue("foFlowMeterAe", monthEndReportDtl.getFoFlowMeterAe()).addValue("foFlowMeterAeCon", monthEndReportDtl.getFoFlowMeterAeCon())
						.addValue("foFlowMeterBlr", monthEndReportDtl.getFoFlowMeterBlr()).addValue("foFlowMeterBlrCon", monthEndReportDtl.getFoFlowMeterBlrCon())
						.addValue("foHfoConsumed", monthEndReportDtl.getFoHfoConsumed()).addValue("flMtrCons", monthEndReportDtl.getFlMtrCons())
						.addValue("loLukoilNavigo6soUsed", monthEndReportDtl.getLoLukoilNavigo6soUsed())
						.addValue("loLukoilNavigo6soRcvd", monthEndReportDtl.getLoLukoilNavigo6soRcvd())
						.addValue("loLukoilNavigo6soRob", monthEndReportDtl.getLoLukoilNavigo6soRob())
						.addValue("loLukoilNavigo6soRate", monthEndReportDtl.getLoLukoilNavigo6soRate())
						.addValue("loLukoilNavigo70MclUsed", monthEndReportDtl.getLoLukoilNavigo70MclUsed())
						.addValue("loLukoilNavigo70MclRcvd", monthEndReportDtl.getLoLukoilNavigo70MclRcvd())
						.addValue("loLukoilNavigo70MclRob", monthEndReportDtl.getLoLukoilNavigo70MclRob())
						.addValue("loLukoilNavigo70MclRate", monthEndReportDtl.getLoLukoilNavigo70MclRate())
						.addValue("loLukoilNavigo100MclUsed", monthEndReportDtl.getLoLukoilNavigo100MclUsed())
						.addValue("loLukoilNavigo100MclRcvd", monthEndReportDtl.getLoLukoilNavigo100MclRcvd())
						.addValue("loLukoilNavigo100MclRob", monthEndReportDtl.getLoLukoilNavigo100MclRob())
						.addValue("loLukoilNavigo100MclRate", monthEndReportDtl.getLoLukoilNavigo100MclRate())
						.addValue("loNavigoTpeo3030Used", monthEndReportDtl.getLoNavigoTpeo3030Used())
						.addValue("loNavigoTpeo3030Rcvd", monthEndReportDtl.getLoNavigoTpeo3030Rcvd()).addValue("loNavigoTpeo3030Rob", monthEndReportDtl.getLoNavigoTpeo3030Rob())
						.addValue("loNavigoTpeo3030Rate", monthEndReportDtl.getLoNavigoTpeo3030Rate())
						.addValue("loNavigoTpeo4040Used", monthEndReportDtl.getLoNavigoTpeo4040Used())
						.addValue("loNavigoTpeo4040Rcvd", monthEndReportDtl.getLoNavigoTpeo4040Rcvd()).addValue("loNavigoTpeo4040Rob", monthEndReportDtl.getLoNavigoTpeo4040Rob())
						.addValue("loNavigoTpeo4040Rate", monthEndReportDtl.getLoNavigoTpeo4040Rate()).addValue("aeRHours", monthEndReportDtl.getAeRHours())
						.addValue("totalHrs", monthEndReportDtl.getTotalHrs()).addValue("cheCoolTreatNcltUsed", monthEndReportDtl.getCheCoolTreatNcltUsed())
						.addValue("cheCoolTreatNcltRcvd", monthEndReportDtl.getCheCoolTreatNcltRcvd()).addValue("cheCoolTreatNcltRob", monthEndReportDtl.getCheCoolTreatNcltRob())
						.addValue("cheBwtOneShotUsed", monthEndReportDtl.getCheBwtOneShotUsed()).addValue("cheBwtOneShotRcvd", monthEndReportDtl.getCheBwtOneShotRcvd())
						.addValue("cheBwtOneShotRob", monthEndReportDtl.getCheBwtOneShotRob()).addValue("radarX", monthEndReportDtl.getRadarX())
						.addValue("radarS", monthEndReportDtl.getRadarS()).addValue("mEngSumpLevel", monthEndReportDtl.getmEngSumpLevel())
						.addValue("freshWaterRcvd", monthEndReportDtl.getFreshWaterRcvd()).addValue("freshWaterMade", monthEndReportDtl.getFreshWaterMade())
						.addValue("freshWaterUsed", monthEndReportDtl.getFreshWaterUsed()).addValue("freshWaterDaily", monthEndReportDtl.getFreshWaterDaily())
						.addValue("freshWaterRob", monthEndReportDtl.getFreshWaterRob())
						.addValue("createdBy", userId)
				        .addValue("monthEndReportDtlId", monthEndReportDtl.getMonthEndReportDtlId());
				namedParameterJdbcTemplate.update(MonthEndReportQueryUtil.Update_Month_End_Report_Dtl, params);
				resultBean.setSuccess(true);
			}
				else{
					resultBean.setMessage("Data Already Exists!");
					resultBean.setSuccess(false);
				}

			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public MonthEndReportResultBean getVesselList() {
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		List<SelectivityBean> vesselList = new ArrayList<SelectivityBean>();
		String[] vesselValues = ReportConstants.MonthEndReportVessel.getVesselCodes();
		String vesselCodes = "";
		for (String vesselCode : vesselValues) {
			if (vesselCodes.isEmpty()) {
				vesselCodes = "'" + vesselCode + "'";
			} else {
				vesselCodes = vesselCodes + ",'" + vesselCode + "'";
			}
		}
		try {
			vesselList = jdbcTemplate.query(MonthEndReportQueryUtil.getVesselList(vesselCodes), new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	

	@Override
	public MonthEndReportResultBean getallVesselList() {
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		List<SelectivityBean> vesselList = new ArrayList<SelectivityBean>();
		try {
			vesselList = jdbcTemplate.query(MonthEndReportQueryUtil.getAllVesselList(), new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	
	
	@Override
	public MonthEndReportResultBean getMonthEndReportDtl(String vesselCode) {
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		List<MonthEndReportDtl> monthEndReportDtlList = null;
		try {
			monthEndReportDtlList = jdbcTemplate.query(MonthEndReportQueryUtil.GET_MONTH_END_REPORT_DTL, new BeanPropertyRowMapper<MonthEndReportDtl>(MonthEndReportDtl.class),
					vesselCode);
			resultBean.setMonthEndReportDtlList(monthEndReportDtlList);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public MonthEndReportResultBean getAllMonthEndReportDtl() {
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		List<MonthEndReportDtl> monthEndReportDtlList = null;
		try {
			monthEndReportDtlList = jdbcTemplate.query(MonthEndReportQueryUtil.GET_ALL_MONTH_END_REPORT_DTL, new BeanPropertyRowMapper<MonthEndReportDtl>(MonthEndReportDtl.class));
			resultBean.setMonthEndReportDtlList(monthEndReportDtlList);
			resultBean.setSuccess(true);
		} catch (Exception e) {
		}
		return resultBean;
	}
	@Override
	public MonthEndReportResultBean vesselColChart(MonthEndReportResultBean resBean) {
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		List<HighChartColumnBean> highChartColumnBeanList = new ArrayList<HighChartColumnBean>();
		List<HighChartColumnHeadingBean> headerList = new ArrayList<HighChartColumnHeadingBean>();
		try {
			List<String> vessArr = Arrays.asList("HFO", "CYL", "SPEED");
			List<String> monthArr = resBean.getMonth();
			List<String> vessList = resBean.getVessel1();
			List<String> yearList = resBean.getYear();
//			Integer year = resBean.getYear();
			String query1 = "with month_list as (select distinct mh.vessel_code from month_end_report_hdr mh " 
			+ "inner join month_end_report_dtl md on md.month_end_report_hdr_id = mh.month_end_report_hdr_id "
			+ "where to_char(to_date(md.month_report,'MON-yy'),'yy')::text = :year ";
			String query1End=" order by mh.vessel_code),";
			String wherecode = "";
			String query="";
			String curryear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			curryear = curryear.substring(2);
			if(monthArr==null || monthArr.size()==0){
				monthArr=Arrays.asList("JAN-"+curryear, "FEB-"+curryear, "MAR-"+curryear, "APR-"+curryear, "MAY-"+curryear, "JUN-"+curryear, "JUL-"+curryear, "AUG-"+curryear, "SEP-"+curryear, "OCT-"+curryear, "NOV-"+curryear, "DEC-"+curryear );
			}
			if(yearList==null || yearList.size()==0){
				yearList=Arrays.asList("18");
			}
			else{
				List<String> yearList1= new ArrayList<String>();
				for(String yea : yearList){
					if(yea != null && !yea.equalsIgnoreCase("")){
					yearList1.add(yea);
					}
				}
				yearList=null;
				yearList=yearList1;
			}
			String vslData = jdbcTemplate.queryForObject(MonthEndReportQueryUtil.GET_MONTH_END_REPORT_CHART_HEADER, String.class, StringUtils.join(yearList, ","));
			
			String vess = null;
			if(vessList!=null && vessList.size()>0){
				
				vess = StringUtils.join(vessList, "','");
				vess = "'"+vess+"'";
				wherecode = " and mh.vessel_code in("+vess+")";
				vslData = StringUtils.join(vessList, ",");
			}
			query = query1+wherecode+query1End+MonthEndReportQueryUtil.getMonthEndReportChart(vess);
			System.out.println("monthend chart query-"+query);
//			for(Integer year : yearList){
			for (String month : monthArr) {
				String[] tmpYearMonth = month.split("-");
				HighChartColumnBean bean = new HighChartColumnBean();
				Map<String, Object> queryMap =new HashMap<String, Object>();
				queryMap.put("year", tmpYearMonth[1]);
				queryMap.put("mon", tmpYearMonth[0]);
				String tmpData = namedParameterJdbcTemplate.queryForObject(query, queryMap, String.class);
				List<Double> myList = new ArrayList<Double>();
				if (tmpData != null) {
					String[] arrTemp = tmpData.split(",",-1);
					for (String arrValue : arrTemp) {
						if (arrValue == null || arrValue.isEmpty()) {
							myList.add(null);
						} else {
							myList.add(Double.parseDouble(arrValue));
						}
					}
				} else {
					myList.add(null);
					myList.add(null);
					myList.add(null);
				}
				bean.setData(myList);
				bean.setName(month);
				bean.setType("column");
				// bean.getTooltip().setValueSuffix(valueSuffix);
				highChartColumnBeanList.add(bean);
			}
//		}
			resultBean.setSuccess(true);
			resultBean.setHighChartColumnBeanList(highChartColumnBeanList);
			if (vslData != null && vslData.length() > 0) {
				String[] arrTemp = vslData.split(",");
				for (String vess1 : arrTemp) {
					HighChartColumnHeadingBean headerBean = new HighChartColumnHeadingBean();
					headerBean.setName(vess1);
					headerBean.setCategories(vessArr);
					headerList.add(headerBean);
				}
			}
			resultBean.setHeaderList(headerList);
			
			try {
				
				auditLogDao.auditLogForInsertList("", "F3535", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
		}
		return resultBean;
	}
	
	@Override
	public MonthEndReportResultBean filterList(){
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean(); 
		try{
			resultBean.setVesselList(jdbcTemplate.query(MonthEndReportQueryUtil.VESSEL_LIST, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
//			resultBean.setMonthList(jdbcTemplate.query(MonthEndReportQueryUtil.MONTH_LIST, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
			resultBean.setYearList(jdbcTemplate.query(MonthEndReportQueryUtil.GET_YEAR, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@Override
	public MonthEndReportResultBean getMonthList(List<String> year){
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean(); 
		try{
			resultBean.setMonthList(jdbcTemplate.query("select distinct  substring(month_report,1,3)||'-'||substring(month_report,5,2) id,substring(month_report,1,3)||'-'||substring(month_report,5,2) as text,to_date(substring(month_report,1,3),'Mon') dat,substring(month_report,5,2) as yr  from month_end_report_dtl where substring(month_report,5,2)::text in ( '"+StringUtils.join(year, "','")+"') order by yr,dat",new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
			resultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@Override
	public Map<String, Integer> getMonthEndReportHdrMap(){
		Map<String, Integer> vesselCodeMap = new HashMap<String, Integer>();
		try{
			List<MonthEndReportHdr> hdrList = jdbcTemplate.query(MonthEndReportQueryUtil.GET_MONTH_END_REPORT_HDR, new BeanPropertyRowMapper<MonthEndReportHdr>(MonthEndReportHdr.class));
			for(MonthEndReportHdr monthEndReportHdr: hdrList){
				vesselCodeMap.put(monthEndReportHdr.getVesselCode(), monthEndReportHdr.getMonthEndReportHdrId());
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return vesselCodeMap;
	}
	
	@Override
	public boolean deleteMonthEndReportDtl(Integer monthEndReportDtlId){
		boolean isSuccess = false;
		try{
			jdbcTemplate.update(MonthEndReportQueryUtil.DELETE_MONTH_END_REPORT_DTL, monthEndReportDtlId);
			isSuccess = true;
		}catch(Exception e){
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public MonthEndReportResultBean getmonthEndReportDtlsEdit(Integer monthEndReportDtlId) {
		MonthEndReportResultBean monthResultBean = new MonthEndReportResultBean();
		List<MonthEndReportDtl> monthEndReportDtl = new ArrayList<MonthEndReportDtl>();
		List<SelectivityBean> vesselList = new ArrayList<SelectivityBean>();

		try {
			monthEndReportDtl = jdbcTemplate.query(MonthEndReportQueryUtil.GET_MONTH_END_REPORT_BY_HDR_DTL_ID, new BeanPropertyRowMapper<MonthEndReportDtl>(MonthEndReportDtl.class),monthEndReportDtlId);
			vesselList = jdbcTemplate.query(MonthEndReportQueryUtil.Get_Vessel_Edit, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class),monthEndReportDtl.get(0).getVesselCode());
			monthResultBean.setMonthEndReportDtlList(monthEndReportDtl);
			monthResultBean.setVesselList(vesselList);


		} catch (Exception e) {
			e.printStackTrace();
		}
		return monthResultBean;
}





	@Override
	public MonthEndReportResultBean SecondChart(MonthEndReportResultBean resBean) {
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		List<HighChartColumnBean> highChartColumnBeanList = new ArrayList<HighChartColumnBean>();
		List<HighChartColumnHeadingBean> headerList = new ArrayList<HighChartColumnHeadingBean>();
		try {
			List<String> vessArr = Arrays.asList("AEO USED", "AE R.Hrs");
			List<String> monthArr = resBean.getMonth();
			List<String> vessList = resBean.getVessel1();
			List<String> yearList = resBean.getYear();
//			Integer year = resBean.getYear();
			String query1 = "with month_list as (select distinct mh.vessel_code from month_end_report_hdr mh " 
			+ "inner join month_end_report_dtl md on md.month_end_report_hdr_id = mh.month_end_report_hdr_id "
			+ "where to_char(to_date(md.month_report,'MON-yy'),'yy')::text = :year ";
			String query1End=" order by mh.vessel_code),";
			String wherecode = "";
			String query="";
			String curryear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			curryear = curryear.substring(2);
			if(monthArr==null || monthArr.size()==0){
				monthArr=Arrays.asList("JAN-"+curryear, "FEB-"+curryear, "MAR-"+curryear, "APR-"+curryear, "MAY-"+curryear, "JUN-"+curryear, "JUL-"+curryear, "AUG-"+curryear, "SEP-"+curryear, "OCT-"+curryear, "NOV-"+curryear, "DEC-"+curryear );
			}
			if(yearList==null || yearList.size()==0){
				yearList=Arrays.asList("18");
			}
			else{
				List<String> yearList1= new ArrayList<String>();
				for(String yea : yearList){
					if(yea != null && !yea.equalsIgnoreCase("")){
					yearList1.add(yea);
					}
				}
				yearList=null;
				yearList=yearList1;
			}
			String vslData = jdbcTemplate.queryForObject(MonthEndReportQueryUtil.GET_MONTH_END_REPORT_CHART_HEADER, String.class, StringUtils.join(yearList, ","));
			String vess = null;
			if(vessList!=null && vessList.size()>0){
				
				vess = StringUtils.join(vessList, "','");
				vess = "'"+vess+"'";
				wherecode = " and mh.vessel_code in("+vess+")";
				vslData = StringUtils.join(vessList, ",");;
			}
			query = query1+wherecode+query1End+MonthEndReportQueryUtil.getMonthEndReportSecondChart(vess);
			System.out.println("monthend chart query-"+query);
//			for(Integer year : yearList){
			for (String month : monthArr) {
				String[] tmpYearMonth = month.split("-");
				HighChartColumnBean bean = new HighChartColumnBean();
				Map<String, Object> queryMap =new HashMap<String, Object>();
				queryMap.put("year", tmpYearMonth[1]);
				queryMap.put("mon", tmpYearMonth[0]);
				String tmpData = namedParameterJdbcTemplate.queryForObject(query, queryMap, String.class);
				List<Double> myList = new ArrayList<Double>();
				if (tmpData != null) {
					String[] arrTemp = tmpData.split(",",-1);
					for (String arrValue : arrTemp) {
						if (arrValue == null || arrValue.isEmpty()) {
							myList.add(null);
						} else {
							myList.add(Double.parseDouble(arrValue));
						}
					}
				} else {
					myList.add(null);
					myList.add(null);
					myList.add(null);
				}
				bean.setData(myList);
				bean.setName(month);
				bean.setType("column");
				// bean.getTooltip().setValueSuffix(valueSuffix);
				highChartColumnBeanList.add(bean);
			}
//			}
			resultBean.setSuccess(true);
			resultBean.setHighChartColumnBeanList(highChartColumnBeanList);
			if (vslData != null && vslData.length() > 0) {
				String[] arrTemp = vslData.split(",");
				for (String vess1 : arrTemp) {
					HighChartColumnHeadingBean headerBean = new HighChartColumnHeadingBean();
					headerBean.setName(vess1);
					headerBean.setCategories(vessArr);
					headerList.add(headerBean);
				}
			}
			resultBean.setHeaderList(headerList);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
		}
		return resultBean;
	}






}
