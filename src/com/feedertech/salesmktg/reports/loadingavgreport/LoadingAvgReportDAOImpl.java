package com.feedertech.salesmktg.reports.loadingavgreport;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceQueryUtil;

@Repository
public class LoadingAvgReportDAOImpl implements LoadingAvgReportDAO {
	// private final static Logger LOGGER =
	// LoggerFactory.getLogger(WeeklyPerformanceDAOImpl.class);
	int i = 0;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<SelectivityBean> getYearList() throws CustomException {
		List<SelectivityBean> yearList = new ArrayList<>();
		try {

			yearList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.getYears, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return yearList;
	}

	@Override
	public LoadingAvgReportBean getWeek(LoadingAvgReportBean weeklyPerformanceBeanObj) throws CustomException {
		LoadingAvgReportBean weeklyPerformanceBean = new LoadingAvgReportBean();
		try {
			if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty() && weeklyPerformanceBeanObj.getYear() != null
					&& !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
				/*
				 * String startDate = "01-jan-" +
				 * weeklyPerformanceBeanObj.getYear(); List<Map<String, Object>>
				 * rows = jdbcTemplate.queryForList(
				 * WeeklyPerformanceQueryUtil.getWeek, new Object[] { startDate,
				 * Integer.parseInt(weeklyPerformanceBeanObj.getWeek()),
				 * startDate,
				 * Integer.parseInt(weeklyPerformanceBeanObj.getWeek()) });
				 */
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getWeek,
						new Object[] { weeklyPerformanceBeanObj.getYear(), weeklyPerformanceBeanObj.getWeek() });
				for (Map row : rows) {
					weeklyPerformanceBean.setToDate(row.get("W_END_DATE").toString());
					weeklyPerformanceBean.setWeek(weeklyPerformanceBeanObj.getWeek());
				}
			} else {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getWeekUsignDate, new Object[] { weeklyPerformanceBeanObj.getToDate() });
				String weekNo = "";
				for (Map row : rows) {
					weekNo += " to " + row.get("WEEK_NO").toString();
				}
				weeklyPerformanceBean.setToDate(weeklyPerformanceBeanObj.getToDate());
				if (weekNo.trim().length() > 0) {
					weekNo = weekNo.substring(3, weekNo.trim().length() + 1);
				}
				weeklyPerformanceBean.setWeek(weekNo);
			}
			// weeklyPerformanceBean.setSelectedDate(selectedDate);
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return weeklyPerformanceBean;
	}

	@Override
	public LoadingAvgReportResultBean getLoadingsAvgReportList(LoadingAvgReportBean loadingAvgReportBean) throws CustomException {
		LoadingAvgReportResultBean loadAvgResultBean = new LoadingAvgReportResultBean();
		try {

			System.out.println("pol: " + loadingAvgReportBean.getPol());
			System.out.println("pod" + loadingAvgReportBean.getPod());
			System.out.println("pol iso" + loadingAvgReportBean.getPol());
			System.out.println("pod iso" + loadingAvgReportBean.getPodISO());
			System.out.println("to date: " + loadingAvgReportBean.getToDate());
			System.out.println("week: " + loadingAvgReportBean.getWeek());
			System.out.println("year: " + loadingAvgReportBean.getYear());
			System.out.println("slot: " + loadingAvgReportBean.getSlot());
			String whrCond = "", slot = "", subslot = "", service = "";
			
			

			if (loadingAvgReportBean.getSlot() != null && !loadingAvgReportBean.getSlot().trim().isEmpty()) {
				slot = loadingAvgReportBean.getSlot().replaceAll("'", "");
				loadAvgResultBean.setSlotText(jdbcTemplate.queryForObject(LoadingAvgReportQueryUtill.slotText, new Object[] { slot },
						new BeanPropertyRowMapper<>(String.class)) );
			}

			String polstr = "";
			if (loadingAvgReportBean.getPolISO() != null && !loadingAvgReportBean.getPolISO().isEmpty() ) {
				polstr = loadingAvgReportBean.getPolISO().replaceAll("'", "") +","+ loadingAvgReportBean.getPol().replaceAll("'", "");
			} else {
				polstr = loadingAvgReportBean.getPol().replaceAll("'", "");
			}

			String podstr = "";
			if (loadingAvgReportBean.getPodISO() != null && !loadingAvgReportBean.getPodISO().isEmpty() ) {
				podstr = loadingAvgReportBean.getPodISO().replaceAll("'", "") +","+ loadingAvgReportBean.getPod().replaceAll("'", "");
			} else {
				podstr = loadingAvgReportBean.getPod().replaceAll("'", "");
			}
			
			String fpodStr = "";
			if (loadingAvgReportBean.getFpodISO() != null && !loadingAvgReportBean.getFpodISO().isEmpty() ) {
				fpodStr = loadingAvgReportBean.getFpodISO().replaceAll("'", "") +","+ loadingAvgReportBean.getFpod().replaceAll("'", "");
			} else {
				fpodStr = loadingAvgReportBean.getFpod().replaceAll("'", "");
			}

			System.out.println("podstr: " + podstr);
			System.out.println("polstr: " + polstr);

			String whrCont = "";
			if (loadingAvgReportBean.getToDate() == null || loadingAvgReportBean.getToDate().equalsIgnoreCase("")) {
				whrCont = " now()::date ";
			} else {
				whrCont = " to_Date('" + loadingAvgReportBean.getToDate() + "','dd/mm/yyyy') ";
			}

			String monthListQ = "	with dt as (" + " select date_trunc('month', " + whrCont + ") - (interval '1' month * generate_series(0,5)) dt " + " ) "
					+ " select to_char(dt, 'monyy') mon_year from dt order by dt";

			System.out.println("monthListQ:" + monthListQ);

			List<String> monthList = new ArrayList<>();
			List<Map<String, Object>> montRow = jdbcTemplate.queryForList(monthListQ);
			// Month List
			for (Map mrow : montRow) {
				String month = (String) mrow.get("mon_year");
				monthList.add(month);

			}
			monthList.add("total teus");
			monthList.add("total weight");
			monthList.add("avg tues");
			monthList.add("avg weight");
			monthList.add("wgt per teu");
			loadAvgResultBean.setMonthList(monthList);
			Map<String, ArrayList<Double>> average = new LinkedHashMap<>();

			// order by customer,to_date('1-'||mon_year,'dd-mon-yy')

			if (loadingAvgReportBean.getSubSlot() != null && !loadingAvgReportBean.getSubSlot().trim().isEmpty()) {
				subslot = loadingAvgReportBean.getSubSlot();
			}
			if (loadingAvgReportBean.getSlot() != null && !loadingAvgReportBean.getSlot().trim().isEmpty()) {
				slot = loadingAvgReportBean.getSlot().replaceAll("'", "");
				loadAvgResultBean.setSlotText(jdbcTemplate.queryForObject(LoadingAvgReportQueryUtill.slotText, new Object[] { slot },String.class) );
			}
			if (loadingAvgReportBean.getSectorId() != null && !loadingAvgReportBean.getSectorId().trim().isEmpty()) {
				service = loadingAvgReportBean.getSectorId().replaceAll("'", "");
			}
			String monthListTeusQ = "select * from vw_monthly_loading_test(" + whrCont + ", '" + polstr + "', '" + podstr + "','" + fpodStr + "','" + slot + "','" + subslot + "','"
					+ service + "') order by total_tues desc";

			System.out.println("monthListTeusQ: " + monthListTeusQ);

			DecimalFormat df = new DecimalFormat("##.00");
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(monthListTeusQ);
			for (Map row : rows) {
				// get the customer
				String month = (String) row.get("mon_year");
				String customerName = (String) row.get("customer");
				int i = monthList.indexOf(month);
				Double tota_teus = Double.parseDouble(row.get("total_tues").toString());
				Double total_weight = Double.parseDouble(row.get("total_weight").toString());

				if (average.containsKey(customerName)) {
					ArrayList<Double> list = average.get(customerName);

					list.set(i, tota_teus);
					// list.set(i,total_weight);

					list.set(monthList.indexOf("total teus"), list.get(monthList.indexOf("total teus")) + tota_teus);
					list.set(monthList.indexOf("total weight"), list.get(monthList.indexOf("total weight")) + total_weight);
					list.set(monthList.indexOf("avg tues"), (list.get(monthList.indexOf("total teus"))) / 6);
					list.set(monthList.indexOf("avg weight"), (list.get(monthList.indexOf("total weight"))) / 6);
					list.set(monthList.indexOf("wgt per teu"),
							Double.valueOf(df.format((list.get(monthList.indexOf("total weight"))) / (list.get(monthList.indexOf("total teus"))))));
					// System.out.println(customerName+":
					// "+list.get(monthList.indexOf("tot_teus"))+" :
					// "+(list.get(monthList.indexOf("tot_teus"))+tota_teus)/6);
				} else {

					average.put(customerName, new ArrayList<Double>());
					ArrayList<Double> list = average.get(customerName);
					for (int indx = 0; indx < monthList.size(); indx++) {
						list.add(0.0);
					}

					list.set(i, tota_teus);
					// list.set(i,total_weight);

					list.set(monthList.indexOf("total teus"), list.get(monthList.indexOf("total teus")) + tota_teus);
					list.set(monthList.indexOf("total weight"), list.get(monthList.indexOf("total weight")) + total_weight);
					list.set(monthList.indexOf("avg tues"), (list.get(monthList.indexOf("total teus"))) / 6);
					list.set(monthList.indexOf("avg weight"), (list.get(monthList.indexOf("total weight"))) / 6);
					if(list.get(monthList.indexOf("total teus"))==0) {
						list.set(monthList.indexOf("wgt per teu"),
								Double.valueOf("0"));
					}else {
						list.set(monthList.indexOf("wgt per teu"),
								Double.valueOf(df.format((list.get(monthList.indexOf("total weight"))) / (list.get(monthList.indexOf("total teus"))))));						
					}
					average.put(customerName, list);

				}

				// get the month
				// check the index in month
				// get the array list and push the tot tues value.,
			}
			List<LoadingAvgReportMonthBean> loadingAvgList = new ArrayList<>();

			for (Entry<String, ArrayList<Double>> entry : average.entrySet()) {
				// System.out.println(entry.getKey() + "/" + entry.getValue());
				LoadingAvgReportMonthBean loadAvgObj = new LoadingAvgReportMonthBean();
				loadAvgObj.setCustomerName(entry.getKey());
				ArrayList<Double> teusList = entry.getValue();
				loadAvgObj.setMon1(teusList.get(0));
				loadAvgObj.setMon2(teusList.get(1));
				loadAvgObj.setMon3(teusList.get(2));
				loadAvgObj.setMon4(teusList.get(3));
				loadAvgObj.setMon5(teusList.get(4));
				loadAvgObj.setMon6(teusList.get(5));
				loadAvgObj.setTotalTeus(teusList.get(6));
				loadAvgObj.setTotWeight(teusList.get(7));
				loadAvgObj.setTotalWeight(teusList.get(8));
				loadAvgObj.setAvgWeight(teusList.get(9));
				loadAvgObj.setWgtPerTeu(teusList.get(10));

				loadingAvgList.add(loadAvgObj);
			}
			Collections.sort(loadingAvgList, new LoadingAvgReportMonthBean());
			loadAvgResultBean.setLoadingAvgList(loadingAvgList);
			loadAvgResultBean.setLoadingAvgReportBeanList(average);
			// System.out.println("average: "+loadingAvgList);
			for (LoadingAvgReportMonthBean obj : loadingAvgList) {
				System.out.println("month6 : : " + obj.getMon6());
			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return loadAvgResultBean;
	}

	@Override
	public LoadingAvgReportResultBean getLoadingsAvgWeeklyReportList(LoadingAvgReportBean loadingAvgReportBean) throws CustomException {
		LoadingAvgReportResultBean loadAvgResultBean = new LoadingAvgReportResultBean();
		try {

			// System.out.println("pol: " + loadingAvgReportBean.getPol());
			// System.out.println("pod" + loadingAvgReportBean.getPod());
			// System.out.println("pol iso" + loadingAvgReportBean.getPol());
			// System.out.println("pod iso" + loadingAvgReportBean.getPodISO());
			// System.out.println("to date: " +
			// loadingAvgReportBean.getToDate());
			// System.out.println("week: " + loadingAvgReportBean.getWeek());
			// System.out.println("year: " + loadingAvgReportBean.getYear());
			// System.out.println("slot: " + loadingAvgReportBean.getSlot());
			String slot = "", subslot = "", service = "";

			
			String polstr = "";
			if (loadingAvgReportBean.getPolISO() != null && !loadingAvgReportBean.getPolISO().isEmpty() ) {
				polstr = loadingAvgReportBean.getPolISO().replaceAll("'", "") +","+ loadingAvgReportBean.getPol().replaceAll("'", "");
			} else {
				polstr = loadingAvgReportBean.getPol().replaceAll("'", "");
			}

			String podstr = "";
			if (loadingAvgReportBean.getPodISO() != null && !loadingAvgReportBean.getPodISO().isEmpty() ) {
				podstr = loadingAvgReportBean.getPodISO().replaceAll("'", "") +","+ loadingAvgReportBean.getPod().replaceAll("'", "");
			} else {
				podstr = loadingAvgReportBean.getPod().replaceAll("'", "");
			}
			
			String fpodStr = "";
			if (loadingAvgReportBean.getFpodISO() != null && !loadingAvgReportBean.getFpodISO().isEmpty() ) {
				fpodStr = loadingAvgReportBean.getFpodISO().replaceAll("'", "") +","+ loadingAvgReportBean.getFpod().replaceAll("'", "");
			} else {
				fpodStr = loadingAvgReportBean.getFpod().replaceAll("'", "");
			}

			String fromdate = "", todate = "";
			if (loadingAvgReportBean.getToDate() == null || loadingAvgReportBean.getToDate().equalsIgnoreCase("")) {
				// whrCont = " now()::date " ;
			} else {
				todate = " to_Date('" + loadingAvgReportBean.getToDate() + "','dd/mm/yyyy') ";
			}

			if (loadingAvgReportBean.getFromDate() == null || loadingAvgReportBean.getFromDate().equalsIgnoreCase("")) {
				// whrCont = " now()::date ";
			} else {
				fromdate = " to_Date('" + loadingAvgReportBean.getFromDate() + "','dd/mm/yyyy') ";
			}

			if ((loadingAvgReportBean.getToDate() == null || loadingAvgReportBean.getToDate().equalsIgnoreCase(""))
					&& (loadingAvgReportBean.getFromDate() == null || loadingAvgReportBean.getFromDate().equalsIgnoreCase(""))) {
				fromdate = "( select get_week_start_date( (select date_trunc('week', (now() )) - (interval '8 week'))::date )) ";// (now()-
																																	// interval
																																	// '6
																																	// days')
				todate = "(select (now()- interval '7 days')::date )";// (now()-
																		// interval
																		// '6
																		// days')
			} else if (!(loadingAvgReportBean.getToDate() == null || loadingAvgReportBean.getToDate().equalsIgnoreCase(""))
					&& (loadingAvgReportBean.getFromDate() == null || loadingAvgReportBean.getFromDate().equalsIgnoreCase(""))) {
				fromdate = "( select get_week_start_date( (select date_trunc('week', to_Date('" + loadingAvgReportBean.getToDate()
						+ "','dd/mm/yyyy')) - (interval '7 week'))::date )) ";
				todate = " to_Date('" + loadingAvgReportBean.getToDate() + "','dd/mm/yyyy') ";
			} else if ((loadingAvgReportBean.getToDate() == null || loadingAvgReportBean.getToDate().equalsIgnoreCase(""))
					&& !(loadingAvgReportBean.getFromDate() == null || loadingAvgReportBean.getFromDate().equalsIgnoreCase(""))) {
				fromdate = " to_Date('" + loadingAvgReportBean.getFromDate() + "','dd/mm/yyyy') ";
				// todate = " ( select get_week_end_date( (select
				// date_trunc('week',
				// to_Date('"+loadingAvgReportBean.getFromDate()+"','dd/mm/yyyy'))
				// + (interval '7 week'))::date )) " ;
				todate = " now()::date ";
			}

			// String weeklyListQ="select w_start_date as dt,week_no as wk from
			// week_date where w_start_date >= get_week_start_date("+fromdate+")
			// and w_end_date <= get_week_end_date("+todate+")";

			String weeklyListQ = "SELECT to_Char(w_start_date,'DD/MM/YYYY') as dt,week_no as wk FROM week_date WHERE (W_START_DATE, W_END_DATE) OVERLAPS (get_week_start_date("
					+ fromdate + ") , get_week_end_date(" + todate + ")) order by wk";
			// All the weeks

			/*
			 * String weeklyListQ=" with dt as (" +" select date_trunc('week', "
			 * +todate+") - (interval '1 week' * generate_series(0,7)) dt "
			 * +" )"
			 * +" select  dt,  get_week_no(dt::date) wk  from dt order by dt";
			 */
			System.out.println("weeklyListQ :" + weeklyListQ);

			List<String> monthList = new ArrayList<>();
			List<String> monthList1 = new ArrayList<>();
			int avg = 1;
			List<Map<String, Object>> montRow = jdbcTemplate.queryForList(weeklyListQ);
			for (Map mrow : montRow) {
				String week = (String) mrow.get("wk");
				monthList.add(week);
				monthList1.add("Wk-" + week);
				++avg;
			}
			monthList.add("total teus");
			monthList.add("total weight");
			monthList.add("avg tues");
			monthList.add("avg weight");
			monthList.add("wgt per teu");
			monthList1.add("Total Teus");
			monthList1.add("total weight");
			monthList1.add("avg tues");
			monthList1.add("avg weight");
			monthList1.add("wgt per teu");
			loadAvgResultBean.setMonthList(monthList1);
			if (avg > 0)
				--avg;

			Map<String, ArrayList<Double>> average = new HashMap<>();

			if (loadingAvgReportBean.getSlot() != null && !loadingAvgReportBean.getSlot().trim().isEmpty()) {
					slot = loadingAvgReportBean.getSlot().replaceAll("'", "");
					loadAvgResultBean.setSlotText(jdbcTemplate.queryForObject(LoadingAvgReportQueryUtill.slotText, new Object[] { slot },String.class) );
			}
			if (loadingAvgReportBean.getSubSlot() != null && !loadingAvgReportBean.getSubSlot().trim().isEmpty()) {
				subslot = loadingAvgReportBean.getSubSlot();
			}
			if (loadingAvgReportBean.getSectorId() != null && !loadingAvgReportBean.getSectorId().trim().isEmpty()) {
				service = loadingAvgReportBean.getSectorId().replaceAll("'", "");
			}
			DecimalFormat df = new DecimalFormat("##.000");
			// String weeklyListTeusQ="select * from
			// vw_weekly_loading_test("+fromdate+","+todate+", '"+polstr+"',
			// '"+podstr+"','"+fpodStr+"','"+slot+"','"+subslot+"','"+service+"')
			// order by total_tues desc";

			String weeklyListTeusQ = "select * from vw_weekly_loading_test_ftdt(" + fromdate + "," + todate + ", '" + polstr + "', '" + podstr + "','" + fpodStr + "','" + slot
					+ "','" + subslot + "','" + service + "') order by total_tues desc";

			// System.out.println("weeklyListTeusQ*******8 :" +weeklyListTeusQ+"
			// ******* "+slot);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(weeklyListTeusQ);
			for (Map row : rows) {
				// get the customer
				String month = (String) row.get("mon_year");
				String customerName = (String) row.get("customer");
				int i = monthList.indexOf(month);
				Double tota_teus = Double.parseDouble(row.get("total_tues").toString());
				Double total_weight = Double.parseDouble(row.get("total_weight").toString());

				if (average.containsKey(customerName)) {
					ArrayList<Double> list = average.get(customerName);
					list.set(i, tota_teus);
					list.set(monthList.indexOf("total teus"), Double.valueOf(df.format(list.get(monthList.indexOf("total teus")) + tota_teus)));
					list.set(monthList.indexOf("total weight"), Double.valueOf(df.format(list.get(monthList.indexOf("total weight")) + total_weight)));
					list.set(monthList.indexOf("avg tues"), Double.valueOf(df.format((list.get(monthList.indexOf("total teus"))) / avg)));
					list.set(monthList.indexOf("avg weight"), Double.valueOf(df.format((list.get(monthList.indexOf("total weight"))) / avg)));
					list.set(monthList.indexOf("wgt per teu"),
							Double.valueOf(df.format((list.get(monthList.indexOf("total weight"))) / (list.get(monthList.indexOf("total teus"))))));
				} else {

					average.put(customerName, new ArrayList<Double>());
					ArrayList<Double> list = average.get(customerName);
					for (int indx = 0; indx < monthList.size(); indx++) {
						list.add(0.0);
					}

					list.set(i, tota_teus);
					list.set(monthList.indexOf("total teus"), Double.valueOf(df.format(list.get(monthList.indexOf("total teus")) + tota_teus)));
					list.set(monthList.indexOf("total weight"), Double.valueOf(df.format(list.get(monthList.indexOf("total weight")) + total_weight)));
					list.set(monthList.indexOf("avg tues"), Double.valueOf(df.format((list.get(monthList.indexOf("total teus"))) / avg)));
					list.set(monthList.indexOf("avg weight"), Double.valueOf(df.format((list.get(monthList.indexOf("total weight"))) / avg)));
					list.set(monthList.indexOf("wgt per teu"),
							Double.valueOf(df.format((list.get(monthList.indexOf("total weight"))) / (list.get(monthList.indexOf("total teus"))))));
					average.put(customerName, list);

				}

				// get the month
				// check the index in month
				// get the array list and push the tot tues value.,

			}

			System.out.println(average);

			List<LoadingAvgReportMonthBean> loadingAvgList = new ArrayList<>();

			List<List<Double>> weeklistl = new ArrayList<>();

			for (Entry<String, ArrayList<Double>> entry : average.entrySet()) {
				// System.out.println(entry.getKey() + "/" + entry.getValue());
				LoadingAvgReportMonthBean loadAvgObj = new LoadingAvgReportMonthBean();
				List<Double> weeklistinner = new ArrayList<>();
				loadAvgObj.setCustomerName(entry.getKey());
				ArrayList<Double> teusList = entry.getValue();
				weeklistinner.addAll(entry.getValue());
				weeklistl.add(weeklistinner);
				int i = teusList.size() - 1;
				loadAvgObj.setWeeklist(teusList);
				// loadAvgObj.setMon1(teusList.get(0));
				// loadAvgObj.setMon2(teusList.get(1));
				// loadAvgObj.setMon3(teusList.get(2));
				// loadAvgObj.setMon4(teusList.get(3));
				/*
				 * loadAvgObj.setMon5(teusList.get(4));
				 * loadAvgObj.setMon6(teusList.get(5));
				 * loadAvgObj.setMon7(teusList.get(6));
				 * loadAvgObj.setMon8(teusList.get(7));
				 * loadAvgObj.setTotalTeus(teusList.get(8));
				 * loadAvgObj.setTotWeight(teusList.get(9));
				 * loadAvgObj.setTotalWeight(teusList.get(10));
				 * loadAvgObj.setAvgWeight(teusList.get(11));
				 */
				loadingAvgList.add(loadAvgObj);
			}
			Collections.sort(loadingAvgList, new LoadingAvgReportMonthBean.OrderByLastWeek());
			loadAvgResultBean.setWeekList(weeklistl);
			loadAvgResultBean.setLoadingAvgList(loadingAvgList);
			loadAvgResultBean.setLoadingAvgReportBeanList(average);
			// for (LoadingAvgReportMonthBean obj : loadingAvgList) {
			// System.out.println("week6 : : " + obj.getMon8());
			// }

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e);
			// LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return loadAvgResultBean;
	}

	private String checkNullValue(String value) {
		String data = "";
		try {
			if (value != null && !value.trim().equals("null")) {
				data = value;
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}

	@Override
	public List<AverageRevBean> averageRevenue(LoadingAvgReportBean loadingAvgReportBean) {
		List<AverageRevBean> rbean = new ArrayList<>();
		String query = "";
		try {

			if(loadingAvgReportBean.getMethod().equalsIgnoreCase("N")) {
				
			query = LoadingAvgReportQueryUtill.GET_AVG_REVENUE;

			if (!checkNullValue(loadingAvgReportBean.getVoyage()).isEmpty()) {
				query = query + " and loading_summary.voyage_id ='" + loadingAvgReportBean.getVoyage() + "'";
			}else {
			if (!checkNullValue(loadingAvgReportBean.getSector()).isEmpty()) {
			    String sectors = loadingAvgReportBean.getSector().replace(",", "','");
			    query = query + " and loading_summary.voyage_id in (select voyage_id from voyage where sector_id in ('" + sectors + "'))";
			}
			}


			if (!checkNullValue(loadingAvgReportBean.getPol()).isEmpty()) {
				query = query + " and loading_summary.pol in ('" + loadingAvgReportBean.getPol().replace(",", "','")  + "')";
			}
			if (!checkNullValue(loadingAvgReportBean.getPod()).isEmpty()) {
				query = query + " and loading_summary.pod in ('" + loadingAvgReportBean.getPod().replace(",", "','")  + "')";
			}
			if (!checkNullValue(loadingAvgReportBean.getFpod()).isEmpty()) {
				query = query + " and loading_summary.fpod in ('" + loadingAvgReportBean.getFpod().replace(",", "','")  + "')";
			}
			if (!checkNullValue(loadingAvgReportBean.getSlot()).isEmpty()) {
				query = query + " and loading_summary.slot_code in ('" + loadingAvgReportBean.getSlot() + "')";
			}
			
			if (!checkNullValue(loadingAvgReportBean.getValidFrom()).isEmpty()) {
				query = query + " and loading_summary.sailing_dt::date >= "+" to_date('" + loadingAvgReportBean.getValidFrom() + "','dd/mm/yyyy')";
			}
			
			if (!checkNullValue(loadingAvgReportBean.getValidTo()).isEmpty()) {
				query = query + " and loading_summary.sailing_dt::date <= "+" to_date('" + loadingAvgReportBean.getValidTo() + "','dd/mm/yyyy')";
				
			}
			if (!checkNullValue(loadingAvgReportBean.getBound()).isEmpty() && !loadingAvgReportBean.getBound().equals("0")) {
				query = query + " and (select get_sector_port_bound(get_sector(loading_summary.voyage_id), loading_summary.pol, loading_summary.pod) limit 1) ='" + loadingAvgReportBean.getBound() + "'";
				
			}
//			if (!checkNullValue(loadingAvgReportBean.getSector()).isEmpty()) {
//				query = query + " and loading_summary.slot_code in ('" + loadingAvgReportBean.getSector() + "')";
//				
//			}
			

			query = query + " group by loading_summary.voyage_id,loading_summary.pol,loading_summary.pod,loading_summary.fpod,sector order by loading_summary.pol,loading_summary.pod,loading_summary.fpod) a where teus>0  ";
			
			} else {
				
				
				query = LoadingAvgReportQueryUtill.GET_AVG_REVENUE_DF;

				if (!checkNullValue(loadingAvgReportBean.getVoyage()).isEmpty()) {
					query = query + " and a.voyage ='" + loadingAvgReportBean.getVoyage() + "'";
				}else {
				if (!checkNullValue(loadingAvgReportBean.getSector()).isEmpty()) {
				    String sectors = loadingAvgReportBean.getSector().replace(",", "','");
				    query = query + " and a.voyage in (select voyage_id from voyage where sector_id in ('" + sectors + "'))";
				}
				}


				if (!checkNullValue(loadingAvgReportBean.getPol()).isEmpty()) {
					query = query + " and (dqpp.pol in ('" + loadingAvgReportBean.getPol().replace(",", "','")  + "') or split_part(dqpp.pol, '-', 2) in ('" + loadingAvgReportBean.getPol().replace(",", "','") + "'))";
				}
				if (!checkNullValue(loadingAvgReportBean.getPod()).isEmpty()) {
					query = query + " and (dqpp.pod in ('" + loadingAvgReportBean.getPod().replace(",", "','")  + "') or split_part(dqpp.pod, '-', 2) in ('" + loadingAvgReportBean.getPod().replace(",", "','") + "'))";
				}
//				if (!checkNullValue(loadingAvgReportBean.getFpod()).isEmpty()) {
//					query = query + " and loading_summary.fpod in ('" + loadingAvgReportBean.getFpod().replace(",", "','")  + "')";
//				}
//				if (!checkNullValue(loadingAvgReportBean.getSlot()).isEmpty()) {
//					query = query + " and loading_summary.slot_code in ('" + loadingAvgReportBean.getSlot() + "')";
//				}
				
				if (!checkNullValue(loadingAvgReportBean.getValidFrom()).isEmpty()) {
					query = query + " and a.sailingdate::date >= "+" to_date('" + loadingAvgReportBean.getValidFrom() + "','dd/mm/yyyy')";
				}
				
				if (!checkNullValue(loadingAvgReportBean.getValidTo()).isEmpty()) {
					query = query + " and a.sailingdate::date <= "+" to_date('" + loadingAvgReportBean.getValidTo() + "','dd/mm/yyyy')";
					
				}
				if (!checkNullValue(loadingAvgReportBean.getBound()).isEmpty() && !loadingAvgReportBean.getBound().equals("0")) {
					query = query + " and (select get_sector_port_bound(get_sector(a.voyage),case when dqpp.pol like '%-%' then split_part(dqpp.pol, '-', 2) else dqpp.pol end,  case when dqpp.pod like '%-%' then split_part(dqpp.pod, '-', 2) else dqpp.pod end)  limit 1) ='" + loadingAvgReportBean.getBound() + "'";
					
				}
//				if (!checkNullValue(loadingAvgReportBean.getSector()).isEmpty()) {
//					query = query + " and loading_summary.slot_code in ('" + loadingAvgReportBean.getSector() + "')";
//					
//				}
				

				query = query + " group by voyage,dqpp.pol,dqpp.pod,a.sectorname ) A order by pol,pod,voyage ";
				
				
			}
			System.out.println(query);
			rbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(AverageRevBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}

	@Override
	public List<AverageRevBean> averageRate(LoadingAvgReportBean loadingAvgReportBean) {
		List<AverageRevBean> rbean = new ArrayList<>();
		String query = "";
		try {
			
			if(loadingAvgReportBean.getMethod().equalsIgnoreCase("N")) {

			query = LoadingAvgReportQueryUtill.GET_AVG_RATE;

			if (!checkNullValue(loadingAvgReportBean.getPol()).isEmpty()) {
				query = query + " and quotation_port_pair.pol in ('" + loadingAvgReportBean.getPol().replace(",", "','") + "')";
			}
			if (!checkNullValue(loadingAvgReportBean.getPod()).isEmpty()) {
				query = query + " and quotation_port_pair.pod in ('" + loadingAvgReportBean.getPod().replace(",", "','")  + "')";
			}
			
			if (!checkNullValue(loadingAvgReportBean.getValidFrom()).isEmpty()) {
				query = query + " and QuotwithInvoiceMatch.sailing_dt::date >= "+" to_date('" + loadingAvgReportBean.getValidFrom() + "','dd/mm/yyyy')";
			}
			
			if (!checkNullValue(loadingAvgReportBean.getValidTo()).isEmpty()) {
				query = query + " and QuotwithInvoiceMatch.sailing_dt::date <= "+" to_date('" + loadingAvgReportBean.getValidTo() + "','dd/mm/yyyy')";
				
			}
			
			if (!checkNullValue(loadingAvgReportBean.getSector()).isEmpty()) {
				query = query + " and loading_summary.slot_code in ('" + loadingAvgReportBean.getSector() + "')";
				
			}

			query = query + " ORDER BY quotation_port_pair.pol,quotation_port_pair.pod) A GROUP BY POL,POD,bound,sector ";
			
			} else {
				
				query = LoadingAvgReportQueryUtill.GET_AVG_RATE_DF;

				if (!checkNullValue(loadingAvgReportBean.getPol()).isEmpty()) {
					query = query + " and (dqpp.pol in ('" + loadingAvgReportBean.getPol().replace(",", "','") + "') or split_part(dqpp.pol, '-', 2) in ('" + loadingAvgReportBean.getPol().replace(",", "','") + "'))";
				}
				if (!checkNullValue(loadingAvgReportBean.getPod()).isEmpty()) {
					query = query + " and (dqpp.pod in ('" + loadingAvgReportBean.getPod().replace(",", "','")  + "') or split_part(dqpp.pod, '-', 2) in ('" + loadingAvgReportBean.getPod().replace(",", "','") + "'))";
				}
				
				if (!checkNullValue(loadingAvgReportBean.getValidFrom()).isEmpty()) {
					query = query + " and a.sailingdate::date >= "+" to_date('" + loadingAvgReportBean.getValidFrom() + "','dd/mm/yyyy')";
				}
				
				if (!checkNullValue(loadingAvgReportBean.getValidTo()).isEmpty()) {
					query = query + " and a.sailingdate::date <= "+" to_date('" + loadingAvgReportBean.getValidTo() + "','dd/mm/yyyy')";
					
				}
				
//				if (!checkNullValue(loadingAvgReportBean.getSector()).isEmpty()) {
//					query = query + " and loading_summary.slot_code in ('" + loadingAvgReportBean.getSector() + "')";
//					
//				}

				query = query + " ) A GROUP BY POL,POD,bound,sector ORDER BY pol,pod ";
				
				System.out.println("AVG_DF - "+ query);
			}
			
//			System.out.println(query);
			rbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(AverageRevBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}

	@Override
	public List<String> getPortByIso(String portIso) {
		// TODO Auto-generated method stub
		List isolist = new ArrayList<>();
		List<Map<String, Object>> portList = new ArrayList<>();
		try {
			portList = jdbcTemplate.queryForList(LoadingAvgReportQueryUtill.getPortISO_portList,
					new Object[] { portIso });
			
			for(Map<String, Object> row : portList) {
				isolist.add(row.get("port_code"));
			}
					
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isolist;
	}

	 @Override
	    public List<LoadingAvgReportBean> getVoyageService(String service) {
	        String formattedService = Arrays.stream(service.split(","))
	                .map(s -> "'" + s.trim() + "'")
	                .collect(Collectors.joining(", "));

	        String query = LoadingAvgReportQueryUtill.GET_VOYAGE_SERVICE.replace("?", formattedService);

	        return jdbcTemplate.query(query, new BeanPropertyRowMapper<>(LoadingAvgReportBean.class));
	    }

}
