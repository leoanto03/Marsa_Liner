package com.feedertech.operations.vesselreport.weeklyperformanceUtilization;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceDAO;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceQueryUtil;
import com.feedertech.reports.sailings.SailingsReportQueryUtil;

@Repository
public class WeeklyPerformanceUtilizationDAOImpl implements WeeklyPerformanceUtilizationDAO {
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	WeeklyPerformanceDAO objWeeklyPerformanceDAO;

	@Override
	public WeeklyPerformanceUtilizationResultBean getCheckReviewed(String year, String week) {
		WeeklyPerformanceUtilizationResultBean rsBean = new WeeklyPerformanceUtilizationResultBean();
		String message = "";
		try {
			int count = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.checkReviewed, new Object[] { year, week }, Integer.class);
			if (count > 0) {
				String tpFlag = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.getReviewedFlag, new Object[] { year, week }, String.class);
				rsBean.setTpFlag(tpFlag);
				rsBean.setIsReviewed(true);
				count = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_FINANCE_CHECK, new Object[] { year, week }, Integer.class);
				if (count > 0) {
					message = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_FINANCE_MSG, new Object[] { year, week }, String.class);
					rsBean.setFinReviewSaved(true);
				} else {
					rsBean.setFinReviewSaved(false);
				}
				count = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_OPS_CHECK, new Object[] { year, week }, Integer.class);
				if (count > 0) {
					message = message + "\n" + jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_OPS_MSG, new Object[] { year, week }, String.class);
					rsBean.setOpsReviewSaved(true);
				} else {
					rsBean.setOpsReviewSaved(false);
				}
				count = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_FINAL_CHECK, new Object[] { year, week }, Integer.class);
				if (count > 0) {
					message = message + "\n" + jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_FINAL_MSG, new Object[] { year, week }, String.class);
					rsBean.setFinalReviewSaved(true);
				} else {
					rsBean.setFinalReviewSaved(false);
				}
				// rsBean.setMessage(message);
			} else {
				rsBean.setIsReviewed(false);
				rsBean.setFinReviewSaved(false);
				rsBean.setOpsReviewSaved(false);
				rsBean.setFinalReviewSaved(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	}

	@Override
	public WeeklyPerformanceUtilizationBean getWeek(WeeklyPerformanceUtilizationBean weeklyperformutilizationbean) throws CustomException {
		WeeklyPerformanceUtilizationBean weeklyPerformanceBean = new WeeklyPerformanceUtilizationBean();
		try {
			if (weeklyperformutilizationbean.getWeek() != null && !weeklyperformutilizationbean.getWeek().trim().isEmpty() && weeklyperformutilizationbean.getYear() != null
					&& !weeklyperformutilizationbean.getYear().trim().isEmpty()) {

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getWeek,
						new Object[] { weeklyperformutilizationbean.getYear(), weeklyperformutilizationbean.getWeek() });
				for (Map row : rows) {
					weeklyPerformanceBean.setFromDate(row.get("W_START_DATE").toString());
					weeklyPerformanceBean.setToDate(row.get("W_END_DATE").toString());
					weeklyPerformanceBean.setWeek(weeklyperformutilizationbean.getWeek());
				}
			} else {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getWeekUsignDate,
						new Object[] { weeklyperformutilizationbean.getFromDate(), weeklyperformutilizationbean.getToDate() });
				String weekNo = "";
				for (Map row : rows) {
					weekNo += " to " + row.get("WEEK_NO").toString();
				}
				weeklyPerformanceBean.setFromDate(weeklyperformutilizationbean.getFromDate());
				weeklyPerformanceBean.setToDate(weeklyperformutilizationbean.getToDate());
				if (weekNo.trim().length() > 0) {
					weekNo = weekNo.substring(3, weekNo.trim().length() + 1);
				}
				weeklyPerformanceBean.setWeek(weekNo);
			}

		} catch (DataAccessException e) {
			// LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return weeklyPerformanceBean;
	}

	@Override
	public WeeklyPerformanceUtilizationResultBean getWeeklyPerformanceReviewedList(WeeklyPerformanceUtilizationBean weeklyperformutilizationbean) {
		List<WeeklyPerformanceUtilizationBean> objWeeklyPerformance1 = new ArrayList<>();

		WeeklyPerformanceUtilizationResultBean wprResultBean = new WeeklyPerformanceUtilizationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		StringBuffer wrCondition = new StringBuffer();
		if (userDetails.getCompanyCode().equals("C0028")) {
			if (userDetails.getUserId().equalsIgnoreCase("E730")) {
				wrCondition.append(" and ( (voyage in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector in( 'CIX','GALEX','CSC','SGS','ADHOC-SPICT')) ) ");
			} else {
				wrCondition.append(" and ( (voyage in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector in( 'CIX','GALEX','CSC')) ) ");
			}
		}
		try {
			if (weeklyperformutilizationbean.getType() == null || weeklyperformutilizationbean.getType().equals("A") || weeklyperformutilizationbean.getType().equals("S")) {
				objWeeklyPerformance1 = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_OWN_VOYAGE_RVW_LIST + wrCondition.toString() + " order by wpr_review_hdr_id",
						new Object[] { weeklyperformutilizationbean.getWeek(), weeklyperformutilizationbean.getYear() },
						new BeanPropertyRowMapper<>(WeeklyPerformanceUtilizationBean.class));
			}

			wprResultBean.setlWeeklyPerformanceUtilizationBean(objWeeklyPerformance1);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return wprResultBean;

	}

	@Override
	public WeeklyPerformanceUtilizationResultBean getWeeklyPerformanceList(WeeklyPerformanceUtilizationBean weeklyperformutilizationbean, int exportType) {
		List<WeeklyPerformanceUtilizationBean> objWeeklyPerformanceUtil1 = new ArrayList<>();
		WeeklyPerformanceUtilizationResultBean wprResultBean = new WeeklyPerformanceUtilizationResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			System.out.println("company: " + weeklyperformutilizationbean.getCompanyCode());

			System.out.println("week: " + weeklyperformutilizationbean.getWeek());
			System.out.println("year: " + weeklyperformutilizationbean.getYear());
			String whrCond = "";

			String companyCode = "";
			if (weeklyperformutilizationbean.getCompanyCode() == null || weeklyperformutilizationbean.getCompanyCode().equalsIgnoreCase("C0000")) {
				String Cmpny = jdbcTemplate.queryForObject(SailingsReportQueryUtil.GET_COMPANY_LIST_Filter, new Object[] { userId }, String.class);
				if (Cmpny.trim().equals("C0001")) {
					companyCode = " select distinct company_wise from voyage ";
				} else if (userDetails.getCompanyCode().equals("C0028")) {
					companyCode = "'C0001','C0028'";
				} else {
					companyCode = "'" + Cmpny.trim() + "'";
				}

			} else {
				if (weeklyperformutilizationbean.getCompanyCode().trim().equals("C0001")) {
					companyCode = "'" + weeklyperformutilizationbean.getCompanyCode().trim() + "'";
				} else if (userDetails.getCompanyCode().equals("C0028")) {
					companyCode = "'C0001','C0028'";
				} else {
					companyCode = "'" + weeklyperformutilizationbean.getCompanyCode().trim() + "'";
				}

			}

			if (weeklyperformutilizationbean.getFromDate() != null && !weeklyperformutilizationbean.getFromDate().trim().isEmpty()) {
				whrCond = whrCond + " and COMPLETION_DATE::date>=to_date('" + weeklyperformutilizationbean.getFromDate().trim() + "','dd/mm/yyyy')";
			}
			if (weeklyperformutilizationbean.getToDate() != null && !weeklyperformutilizationbean.getToDate().trim().isEmpty()) {
				whrCond = whrCond + " and COMPLETION_DATE::date<=to_date('" + weeklyperformutilizationbean.getToDate().trim() + "','dd/mm/yyyy')";
			}

			String query = " set datestyle to DMY";
			jdbcTemplate.execute(query);

			DecimalFormat df = new DecimalFormat("##.00");
			System.out.println("companyCode::" + companyCode + "=" + weeklyperformutilizationbean.getCompanyCode());

			String sGetWeeklyPerformanceValues = "with wpr as ( select * from vw_wpr_performance_sailing_report_test(?,?) ) select * from (SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, "
					+ "wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wpr.port_rotation "
					+ "else wpr.port_rotation end) as port_rotation,(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wprt.teus else wpr.teus end) as teus, "
					+ "(CASE WHEN revenue = 'NaN' THEN '0' "
					+ "ELSE revenue END) as revenue,(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr,v.activity_code,case when wprt.third_party='S' "
					+ "then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr "
					+ "where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 "
					+ "then 'C' else 'I' end) else '' end completionFlag  FROM wpr  wpr join (select voyage_id,string_agg(pol::text, '- '::text ORDER BY port_sequence) as port_rotation ,"
					+ "sum(teus) as teus,vessel_optr,third_party from vw_wpr_performance_third_party    group by voyage_id,vessel_optr,third_party) wprt on "
					+ "wpr.voyage_no=wprt.voyage_id inner join voyage v on v.voyage_id=voyage_no where COMPANY_CODE in (" + companyCode
					+ ")  and wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC'  " + " and wpr.sector_id not in('GALEX') " + " union   "
					+ " select * from (SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,  port_rotation, "
					+ "teus,  (CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue,"
					+ "(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr,v.activity_code,case when wpr.third_party='S' then "
					+ "(select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr "
					+ "where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end "
					+ " as completionFlag  FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( wpr.third_party='S'  or wpr.vessel_optr in ('YML','EMC')) and "
					+ "COMPANY_CODE in (" + companyCode
					+ ") and wpr.sector_id not in('IG1','CIX' ) and COMPLETION_DATE::date between  to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy') )intt "
					+ " where (completionFlag='C' or  vesseloptr in ('YML','EMC') ) ) aa " + " where ((sector_id,vesseloptr)not in(select'UAE-UMQ'::text,'TEHEMA'::text) ) and "
					+ "(sector_id in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','CSC','SGS','IG-1','JBS') or third_party='S' or(third_party='T' and activity_code='A0002')) and (sector_id not in('IWCS') ) and ( (activity_code!='A0003' or sector_id in( 'CIX') ) or ( activity_code!='A0003' and sector_id in('GALEX')) )  ";

			if (userDetails.getCompanyCode().equals("C0028")) {
				if (userDetails.getUserId().equalsIgnoreCase("E730")) {
					sGetWeeklyPerformanceValues = sGetWeeklyPerformanceValues
							+ " and ( (voyage_no in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector_id in( 'CIX','GALEX','CSC','SGS','ADHOC-SPICT')) ) and (voyage_no not ILIKE '%NWIN%')  ";
				} else {
					sGetWeeklyPerformanceValues = sGetWeeklyPerformanceValues
							+ " and ( (voyage_no in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector_id in( 'CIX','GALEX','CSC','ADHOC-SPICT')) ) and (voyage_no not ILIKE '%NWIN%')  ";
				}
			}
			
			System.out.println("weekly Query: " + sGetWeeklyPerformanceValues);
			List<Map<String, Object>> rows = new ArrayList<>();
			if(weeklyperformutilizationbean.getType()==null || weeklyperformutilizationbean.getType().equals("A") || weeklyperformutilizationbean.getType().equals("S")){
				if(exportType==0) {
					rows = jdbcTemplate.queryForList(sGetWeeklyPerformanceValues 
							+ " order by COMPANY_CODE,THIRD_PARTY,sector_id", new Object[] {weeklyperformutilizationbean.getFromDate().trim(),weeklyperformutilizationbean.getToDate().trim(),  
									weeklyperformutilizationbean.getFromDate().trim(),weeklyperformutilizationbean.getToDate().trim()});
				}else {
					rows = jdbcTemplate.queryForList(sGetWeeklyPerformanceValues 
							+ " order by sector_id,voyage_no", new Object[] {weeklyperformutilizationbean.getFromDate().trim(),weeklyperformutilizationbean.getToDate().trim(),  
									weeklyperformutilizationbean.getFromDate().trim(),weeklyperformutilizationbean.getToDate().trim()});	
				}
				
				System.out.println(rows);
			}
			int i = 1;
			String voyageStr = "";
			
			for (Map row : rows) {
				WeeklyPerformanceUtilizationBean objWeeklyPerformance = new WeeklyPerformanceUtilizationBean();
				objWeeklyPerformance.setVOYAGE_ID((String) row.get("VOYAGE_NO"));
				voyageStr += "'" + objWeeklyPerformance.getVOYAGE_ID() + "',";
				objWeeklyPerformance.setCompanyCode(row.get("COMPANY_CODE").toString());
				objWeeklyPerformanceUtil1.add(objWeeklyPerformance);
				 
			}

			String voageStr1 = "";
			if (voyageStr.length() > 1) {
				voageStr1 = voyageStr.substring(0, voyageStr.length() - 1);
			}
			System.out.println("Voyage String : " + voageStr1);

			wprResultBean.setVoyageList(voageStr1);
			wprResultBean.setlWeeklyPerformanceUtilizationBean(objWeeklyPerformanceUtil1);
		} catch (Exception e) {

		}

		return wprResultBean;
	}

	@Override
	public List<Map<String, Object>> getutilizationBreakup(String obVoyList) {
		List<Map<String, Object>> tmpProvAmt = new ArrayList<>();
		try {
			String[] voyageId = obVoyList.split(",");
			
			for (String passVoyage : voyageId) {
				
				List<Map<String, Object>> resultForVoyage = jdbcTemplate.queryForList(WeeklyPerformanceUtilizationQueryUtil.get_all_utilizationBreakup, new Object[] { passVoyage,passVoyage,passVoyage });
				 tmpProvAmt.addAll(resultForVoyage);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tmpProvAmt;
	}

}
