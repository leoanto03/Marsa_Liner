package com.feedertech.operations.report.rvcdailyreport;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.dangerousGoods.DGstatisticsBean;

@Repository
@Transactional
public class RVCdailyReportDAOImpl implements RVCdailyReportDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<RVCdailyReportBean> getCompanyList() throws CustomException {
		List<RVCdailyReportBean> companyList = new ArrayList<>();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			List<RVCdailyReportBean> companyList1 = new ArrayList<>();
			List<RVCdailyReportBean> companyList2 = new ArrayList<>();
			RVCdailyReportBean selObj = new RVCdailyReportBean();
			selObj.setId("C0000");
			selObj.setText("ALL");
			companyList1.add(selObj);
			companyList2 = jdbcTemplate.query(RVCdailyReportQueryUtil.getCompanys, new Object[] { userId }, new BeanPropertyRowMapper<>(RVCdailyReportBean.class));
			companyList.addAll(companyList1);
			companyList.addAll(companyList2);
		} catch (DataAccessException e) {
			// LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return companyList;
	}

	@Override
	public List<SelectivityBean> getYearList() throws CustomException {
		List<SelectivityBean> yearList = new ArrayList<>();
		try {

			yearList = jdbcTemplate.query(RVCdailyReportQueryUtil.getYears, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (DataAccessException e) {
			// LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return yearList;
	}

	@Override
	public RVCdailyReportBean getWeek(RVCdailyReportBean objRequestBean) throws CustomException {
		RVCdailyReportBean RVCdailyReportBeanobj = new RVCdailyReportBean();
		try {
			if (objRequestBean.getWeek() != null && !objRequestBean.getWeek().trim().isEmpty() && objRequestBean.getYear() != null && !objRequestBean.getYear().trim().isEmpty()) {

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(RVCdailyReportQueryUtil.getWeek, new Object[] { objRequestBean.getYear(), objRequestBean.getWeek() });
				for (Map row : rows) {
					RVCdailyReportBeanobj.setFromDate(row.get("W_START_DATE").toString());
					RVCdailyReportBeanobj.setToDate(row.get("W_END_DATE").toString());
					RVCdailyReportBeanobj.setWeek(objRequestBean.getWeek());
				}
			} else {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(RVCdailyReportQueryUtil.getWeekUsignDate,
						new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate() });
				String weekNo = "";
				for (Map row : rows) {
					weekNo += " to " + row.get("WEEK_NO").toString();
				}
				RVCdailyReportBeanobj.setFromDate(objRequestBean.getFromDate());
				RVCdailyReportBeanobj.setToDate(objRequestBean.getToDate());
				if (weekNo.trim().length() > 0) {
					weekNo = weekNo.substring(3, weekNo.trim().length() + 1);
				}
				RVCdailyReportBeanobj.setWeek(weekNo);
			}
		} catch (DataAccessException e) {
			// LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return RVCdailyReportBeanobj;
	}

	@Override
	public RVCdailyReportResultBean getRVCVoyageList(RVCdailyReportBean objRequestBean) throws CustomException {
		RVCdailyReportResultBean rvcResultBean = new RVCdailyReportResultBean();
		List<RVCdailyReportBean> objRVC = new ArrayList<>();

		try {
			List<Map<String, Object>> rows = new ArrayList<>();
			List<Map<String, Object>> rows1 = new ArrayList<>();

			if (objRequestBean.getFromDate() != null && !objRequestBean.getFromDate().trim().isEmpty() && objRequestBean.getToDate() != null
					&& !objRequestBean.getToDate().trim().isEmpty()) {

				rows = jdbcTemplate.queryForList(RVCdailyReportQueryUtil.RVC_VOYAGE_LIST, new Object[] { objRequestBean.getFromDate().trim(), objRequestBean.getToDate().trim() });

			} else {

				rows1 = jdbcTemplate.queryForList(RVCdailyReportQueryUtil.RVC_COMPANY_VOYAGE_LIST, new Object[] { objRequestBean.getCompanyCode() });

			}

			int i = 1;
			String voyageStr = "";
			for (Map row : rows) {
				RVCdailyReportBean objBean = new RVCdailyReportBean();
				objBean.setVOYAGE_ID((String) row.get("VOYAGE_NO"));
				voyageStr += "'" + objBean.getVOYAGE_ID() + "',";

				objRVC.add(objBean);
				i++;
			}

			for (Map row1 : rows1) {
				RVCdailyReportBean objBean = new RVCdailyReportBean();
				objBean.setVOYAGE_ID((String) row1.get("voyage_id"));
				voyageStr += "'" + objBean.getVOYAGE_ID() + "',";

				objRVC.add(objBean);
				i++;
			}

			String voageStr1 = "";
			if (voyageStr.length() > 1) {
				voageStr1 = voyageStr.substring(0, voyageStr.length() - 1);
			}
			System.out.println("Voyage String : " + voageStr1);

			rvcResultBean.setVoyageList(voageStr1);
			rvcResultBean.setlRVCReportBean(objRVC);
		} catch (Exception e) {
			System.out.println(e);
			e.printStackTrace();
			// LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return rvcResultBean;
	}

	@Override
	public List<RVCdailyReportBean> ExcelRVCdailyReport(RVCdailyReportBean objRequestBean, List<RVCdailyReportBean> ob) throws Exception {

		List<RVCdailyReportBean> rvclistbean = new ArrayList<>();

		try {

			String obVoyList = "";
			for (int i = 0; i < ob.size(); i++) {
				obVoyList = obVoyList.isEmpty() ? ob.get(i).getVOYAGE_ID() : obVoyList + "," + ob.get(i).getVOYAGE_ID();
			}

			String query = "set datestyle to DMY";
			jdbcTemplate.execute(query);

			rvclistbean = jdbcTemplate.query(RVCdailyReportQueryUtil.RVC_DAILY_REPORT_LIST, new Object[] { obVoyList }, new BeanPropertyRowMapper<>(RVCdailyReportBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rvclistbean;
	}

	@Override
	public RVCdailyReportResultBean getDgPieforAprRejStats(String sector, String fromDate, String toDate, String range,String vslType, DGstatisticsBean objRequestBean) {

		RVCdailyReportResultBean bean = new RVCdailyReportResultBean();
		List<DGstatisticsBean> obj = new ArrayList<>();
		int day =0;
		try {
 			vslType = vslType.equals("A") ? "" : vslType;
 			if(range.equalsIgnoreCase("1")){
 				day = 0;
 			}else if(range.equalsIgnoreCase("2")){
 				day = 1;
 			}else if(range.equalsIgnoreCase("3")){
 				day = 2;
 			}
			System.out.println("VOYAGE DETAILS LOG : Year : " + fromDate);
			System.out.println("VOYAGE DETAILS LOG : Month : " + toDate);

			String query = "WITH voydtls AS ( SELECT v.voyage_id, v.sch_start_date, v.sch_end_date, vw_get_voyage_completion_dt AS eosp FROM voyage v CROSS JOIN LATERAL vw_get_voyage_completion_dt(v.voyage_id) WHERE v.sch_end_date::date BETWEEN to_date('"
					+ fromDate + "', 'dd/mm/yyyy') AND to_date('" + toDate +"', 'dd/mm/yyyy') "
							+ " and (v.sector_id='"+sector+"' or null_or_empty('"+sector+"')) "
							+ " and (v.third_party='"+vslType+"' or null_or_empty('"+vslType+"')) "
							+ "), f1 AS ( SELECT voyage_id AS voyage, sch_start_date, sch_end_date, eosp, avt.created_on, CASE WHEN extract(DOW FROM eosp) = 5 AND extract(hour FROM eosp) >= 12 THEN eosp::date + interval '3 days' + interval '18 hours' WHEN extract(DOW FROM eosp) = 6 THEN eosp::date + interval '2 day' + interval '18 hours' WHEN extract(DOW FROM eosp) = 0 AND extract(hour FROM eosp) < 18 THEN eosp::date + interval '1 day 18 hours' ELSE eosp + interval '24 hours' END AS calculatedEosp, em.emp_name AS name FROM voydtls JOIN actual_voyage_time avt ON avt.voyage_no = voydtls.voyage_id LEFT JOIN employee_master em ON em.emp_id = avt.created_by ), separa AS ( SELECT name, COALESCE((date_part('epoch', created_on - (calculatedEosp + interval '2 day')) / (3600 * 24)::double precision)::numeric(18, 2), 0) AS days FROM f1 ORDER BY days DESC ), combain AS ( SELECT name, COUNT(name) AS personCount, CASE WHEN days <= 1 THEN 'Voyage Completed on Time' ELSE 'Voyage Completed not in Time' END AS status, ROW_NUMBER() OVER () AS row_num FROM separa GROUP BY name, status ) SELECT string_agg(concat(concat(status, ' : ', personCount), ' '), '<br>') as typec, name, sum(personCount) as y, CASE WHEN row_num % 3 = 1 THEN '' WHEN row_num % 3 = 2 THEN '' WHEN row_num % 3 = 0 THEN '' END AS color FROM combain GROUP BY name, row_num;";

			query = "with voydtls as ("
					+ "select v.voyage_id, v.sch_start_date, v.sch_end_date, vw_get_voyage_completion_dt eosp from voyage v, vw_get_voyage_completion_dt(v.voyage_id) "
					+ "where  vw_get_voyage_completion_dt between to_date('" + fromDate + "','dd/mm/yyyy') and to_date('" + toDate + "','dd/mm/yyyy') "
					+ " and (v.sector_id='"+sector+"' or null_or_empty('"+sector+"')) "
					+ " and (v.third_party='"+vslType+"' or null_or_empty('"+vslType+"')) "
					+ "), f1 as ( "
					+ "select voyage_id as voyage, sch_start_date, sch_end_date, eosp, avt.created_on, "
					+ "	case when extract(DOW from eosp) = 5 and extract(hour from eosp) >= 12 "
					+ " then eosp::date + interval '3 days' + interval '18 hours' "
					+ "		when extract(DOW "
					+ "	from "
					+ "		eosp) = 6 then eosp::date + interval '2 day' + interval '18 hours' "
					+ "		when extract(DOW "
					+ "	from "
					+ "		eosp) = 0 "
					+ "		and extract(hour "
					+ "	from "
					+ "		eosp) < 18 then eosp::date + interval '1 day 18 hours' "
					+ "		else eosp + interval '24 hours' "
					+ "	end as calculatedEosp, "
					+ "	em.emp_name person "
					+ "from "
					+ "	voydtls "
					+ "join actual_voyage_time avt on "
					+ "	avt.voyage_no = voydtls.voyage_id "
					+ "left join employee_master em on "
					+ "	em.emp_id = avt.created_by ), "
					+ "	separa as ( "
					+ "select "
					+ "	person, "
					+ "	coalesce((date_part('epoch'::text, "
					+ "	created_on-(calculatedEosp + interval '"+day+" day')) / (3600 * 24)::double precision)::numeric(18, "
					+ "	2), "
					+ "	0) as days "
					+ "from "
					+ "	f1 "
					+ "order by "
					+ "	days desc "
					+ "), "
					+ "combain as ( "
					+ "select "
					+ "	person, "
					+ "	count(person) as personCount, "
					+ "	'Voyage Completed on Time' as status "
					+ "from "
					+ "	separa "
					+ "where "
					+ "	days <= 1 "
					+ "group by "
					+ "	person "
					+ "union "
					+ "select "
					+ "	person, "
					+ "	count(person) as personCount, "
					+ "	'Voyage Completed not in Time' as status "
					+ "from "
					+ "	separa "
					+ "where "
					+ "	days>1 "
					+ "group by "
					+ "	person) "
					+ "select "
					+ "	string_agg(concat(concat(status, "
					+ "	' : ', "
					+ "	personCount), "
					+ "	' ', "
					+ "	''), "
					+ "	'<br>') as typec, "
					+ "	person as name, "
					+ "	sum(personCount) as y, "
					+ "	'' as color "
					+ "from "
					+ "	combain "
					+ "group by "
					+ "	person;";
			System.out.println("RVC Pier Chart" + query);
			obj = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DGstatisticsBean.class));
			this.addColors(obj);
			bean.setApr_reject_list(obj);

		} catch (DataAccessException e) {
			System.out.println("EXCEPTION RAISED WHILE EXECUTING THE QUERY");
			e.printStackTrace();
		}
		return bean;
	}
	

	private void addColors(List<DGstatisticsBean> list) {
		Set<String> colors = new HashSet<>();
		Random randomGenerator = new Random();

		for (DGstatisticsBean obj : list) {
			
			boolean isColorAdded = false;
			String color;
			
			// Check if the newly generated color already available in the set. If it is available, then don't use this color for object. Generate another color.
			do {
				int red = randomGenerator.nextInt(256);
				int blue = randomGenerator.nextInt(256);
				int green = randomGenerator.nextInt(256);
				color = "rgb(" + red + "," + blue + "," + green + ")";
				isColorAdded = colors.add(color);
			} while (!isColorAdded);
			
			obj.setColor(color);
		}

	}

}
