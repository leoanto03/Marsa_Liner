package com.feedertech.reports.finance.profitandlossstate;

import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.controlscreen.accountingyearclose.AccountingYearCloseBean;
import com.feedertech.finance.controlscreen.accountingyearclose.AccountingYearCloseQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Repository
public class ProfitAndLossStateDAOImpl implements ProfitAndLossStateDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ProfitAndLossDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	DataSource dataSource;


/*	@Override
	public List<SelectivityBean> getCompanyList() {
		List<SelectivityBean> lCompanyList = new ArrayList<>();
		try {

			lCompanyList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_COMPANY_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (DataAccessException e) {

		}
		return lCompanyList;
	}*/
	
	@Override
	public List<ProfitAndLossStateBean> getWeekList() {
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		try {

			lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.weeklist,new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
		} catch (DataAccessException e) {

		}
		return lCompanyList;
	}
	
	@Override
	public List<ProfitAndLossStateBean> getWeeklistmonthwise(String vessel) {
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		try {
			
			String companyCodes5[] = vessel.split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
 String query="select week_no as id,week_no as text from week_date where fin_year_id in ('2023') and EXTRACT(month FROM w_start_date::date) in(" + compCode5 + ")";
 
			lCompanyList = jdbcTemplate.query(query,new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
		} catch (DataAccessException e) {

		}
		return lCompanyList;
	}
	
	@Override
	public List<ProfitAndLossStateBean> getVesselList(ProfitAndLossStateBean value) {
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		try {
			
			String companyCodes5[] = value.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length >=1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
			
				
			String companyCodes[] = value.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length >=1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			if(!value.getYear().equalsIgnoreCase("") && !value.getMonth().equalsIgnoreCase("")){
				lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.vesselistyearmonth +" where  year in ('"+value.getYear()+"') and month in ("+compCode5+")",new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
			}
			else if(!value.getYear().equalsIgnoreCase("") && !value.getWeek().equalsIgnoreCase("")){
				lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.vesselistyearweek +" where  year in ('"+value.getYear()+"') and week in ("+compCode+")",new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
			}
			else if(!value.getMonth().equalsIgnoreCase("") && !value.getWeek().equalsIgnoreCase("")){
				lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.vesselistmonthweek +" where  month in ("+compCode5+") and week in ("+compCode+")",new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
			}		
			else if(!value.getYear().equalsIgnoreCase("")){
	lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.vesselistyear,new Object[]{value.getYear()},new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
	}else if(!value.getMonth().equalsIgnoreCase("")){
		lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.vesselistmonth +"where month in ("+compCode5+")",new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));

	}else if(!value.getWeek().equalsIgnoreCase("")){
		lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.vesselistweek +"where week in ("+compCode+")" ,new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));

	}

			//lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.vesselist,new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (DataAccessException e) {

		}
		return lCompanyList;
	}
	
	
	@Override
	public List<ProfitAndLossStateBean> getSectorList(ProfitAndLossStateBean value) {
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		try {
		
			String companyCodes5[] = value.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length >=1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
			
				
			String companyCodes[] = value.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length >=1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			 if(!value.getYear().equalsIgnoreCase("") && !value.getMonth().equalsIgnoreCase("")){
				lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.sectorlistyearmonth +" where  year in ('"+value.getYear()+"') and month in ("+compCode5+")",new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
			}
			else if(!value.getYear().equalsIgnoreCase("") && !value.getWeek().equalsIgnoreCase("")){
				lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.sectorlistyearweek +" where  year in ('"+value.getYear()+"') and week in ("+compCode+")",new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
			}
			else if(!value.getMonth().equalsIgnoreCase("") && !value.getWeek().equalsIgnoreCase("")){
				lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.sectorlistmonthweek +" where  month in ("+compCode5+") and week in ("+compCode+")",new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
			}		
			else if(!value.getYear().equalsIgnoreCase("")){
	lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.sectorlistyear,new Object[]{value.getYear()},new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
	}else if(!value.getMonth().equalsIgnoreCase("")){
		lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.sectorlistmonth +"where month in ("+compCode5+")",new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));

	}else if(!value.getWeek().equalsIgnoreCase("")){
		lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.sectorlistweek +"where week in ("+compCode+")" ,new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));

	}
		} catch (DataAccessException e) {

		}
		return lCompanyList;
	}
	 
	@Override
	public List<ProfitAndLossStateBean> getSectorlistall() {
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		try {

			lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.sectorlistall,new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
		} catch (DataAccessException e) {

		}
		return lCompanyList;
	}
	
	
	
	@Override
	public List<ProfitAndLossStateBean> getvoyagelist(ProfitAndLossStateBean value) {  
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		try {

			String companyCodes5[] = value.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length >=1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
			
				
			String companyCodes[] = value.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length >=1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			 if(!value.getYear().equalsIgnoreCase("") && !value.getMonth().equalsIgnoreCase("")){ 
				lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.voyageyearmonth +" where vm.vessel_code in ('"+value.getVesselcode()+"') and year in ('"+value.getYear()+"') and month in ("+compCode5+")",new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
			}
			else if(!value.getYear().equalsIgnoreCase("") && !value.getWeek().equalsIgnoreCase("")){
				lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.voyageyearweek +" where vm.vessel_code in ('"+value.getVesselcode()+"') and   year in ('"+value.getYear()+"') and week in ("+compCode+")",new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
			}
			else if(!value.getMonth().equalsIgnoreCase("") && !value.getWeek().equalsIgnoreCase("")){
				lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.voyagemonthweek +" where vm.vessel_code in ('"+value.getVesselcode()+"') and   month in ("+compCode5+") and week in ("+compCode+")",new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
			}		
			else if(!value.getYear().equalsIgnoreCase("")){
	lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.voyageyear + "where vm.vessel_code in ('"+value.getVesselcode()+"') and year in ('"+value.getYear()+"') "  ,new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
	}else if(!value.getMonth().equalsIgnoreCase("")){
		lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.voyagemonth +"where vm.vessel_code in ('"+value.getVesselcode()+"') and  month in ("+compCode5+")",new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));

	}else if(!value.getWeek().equalsIgnoreCase("")){
		lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.voyageweek +"where vm.vessel_code in ('"+value.getVesselcode()+"') and  week in ("+compCode+")" ,new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
	}
		} catch (DataAccessException e) {

		}
		return lCompanyList;
	}
	
	@Override
	public List<ProfitAndLossStateBean> getvoyagelistsectorwise(String vessel) {  
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		try {

			lCompanyList = jdbcTemplate.query(ProfitAndLossStateQueryUtil.voyagelistsectorwise,new Object[]{vessel},new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
		} catch (DataAccessException e) {

		}
		return lCompanyList;
	}
	
	
	
	

	
	
	@Override
	public List <Map<String,Object>>  getReportPL(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
			
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			
			String whereCond = "";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in ("+compCode2+") AND";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from l.sailing_dt) in ("+compCode5+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in ("+compCode2+") AND EXTRACT(month from l.sailing_dt) in ("+compCode5+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in("+compCode2+") AND EXTRACT(month from l.sailing_dt) in("+compCode5+")"
						+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";
				//+ "  AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND"
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";
					//	"WHERE EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in("+compCode2+") "
						+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";
						//+ "  AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from l.sailing_dt) in("+compCode5+")"
						+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";
				//+ " AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND"; 
			}
			
			//headerList.add(port);
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				
			}
			
			if(compCode1.equalsIgnoreCase("")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				
				
			}
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=""
					+ "select * from crosstab($$select category,sector,value from (SELECT "
					+ "	  sector_id as sector, "
					+ "      'volume_teus' AS category, "
					+ "      coalesce(sum(no_of_teus), 0) AS value "
					+ "    FROM loading_summary l "
					+ "    INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
					+ "    INNER JOIN sector_master s ON s.sector_code = v.sector_id "
					+  whereCond
					+ "     v.sector_id IN ("+compCode1+") "
					+ "    GROUP BY v.sector_id, v.third_party "
					+ "    UNION ALL "
					+ "    SELECT "
					+ "	  sector_id as sector, "
					+ "      'no_of_own_vye' AS category, "
					+ "      CASE WHEN (v.sector_id in("+compCode1+") AND v.third_party = 'S') THEN coalesce(count(distinct v.voyage_id), 0) ELSE 0 END "
					+ "     FROM loading_summary l "
					+ "    INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
					+ "    INNER JOIN sector_master s ON s.sector_code = v.sector_id "
					+  whereCond
					+ "     v.sector_id IN ("+compCode1+") "
					+ "    GROUP BY v.sector_id, v.third_party "
					+ "    UNION ALL "
					+ "    SELECT "
					+ "	  sector_id as sector, "
					+ "      'no_of_3rd_party_vye' AS category, "
					+ "      CASE WHEN v.third_party = 'T' THEN coalesce(count(distinct v.voyage_id), 0) ELSE 0 END "
					+ "     FROM loading_summary l "
					+ "    INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
					+ "    INNER JOIN sector_master s ON s.sector_code = v.sector_id "
					+  whereCond
					+ "    v.sector_id IN ("+compCode1+") "
					+ "    GROUP BY v.sector_id, v.third_party) a  $$, "
					+ "  $$"
					+ "select unnest('{" + String.join(",", headerList1) + "}'::text[])"
					+ "						$$ "
					+ ") "
					+ "AS ct (category varchar," + (String.join(" numeric, ", str+"")) + ");";
			}
			
			System.out.println("Sector wise : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLsectorcompExcel(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
			
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			
			String companyCodes6[] = objBalanceSheetBean.getCompany().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			
			String whereCond = "";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="pl.year in ("+compCode2+") and trim(v.company_wise) in ("+compCode6+") ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" pl.month in ("+compCode5+")  and trim(v.company_wise) in ("+compCode6+")  ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" pl.year in ("+compCode2+") AND pl.month in ("+compCode5+")   and trim(v.company_wise) in ("+compCode6+")";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in("+compCode2+") AND EXTRACT(month from l.sailing_dt) in("+compCode5+")"
						+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";
				//+ "  AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND"
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";
					//	"WHERE EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in("+compCode2+") "
						+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";
						//+ "  AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from l.sailing_dt) in("+compCode5+")"
						+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";
				//+ " AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND"; 
			}
			
			//headerList.add(port);
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				
			}
			
			if(compCode1.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select distinct string_agg(replace(sector_group_name,' ', '_'),',') sector from sector_group_master", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				
				
			}
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=
			""
			+ "select * from crosstab($$"
			+ "SELECT 	  distinct 'volume_teus' AS category,replace(sector_group_name,' ', '_') as sector,       SUM(no_of_teus) AS value     FROM loading_summary l "
			+ "INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
			+ "INNER JOIN sector_master s ON s.sector_code = v.sector_id "
			+ "inner join pl_completed_voyages pl on pl.voyage_no = l.voyage_id "
			+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ "where l.slot_code ='BA1000' and v.sector_id not in ('CCG SERVICE') " 
			+ " and "
			+ whereCond
			+ " and v.sector_id  in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm ))    GROUP BY sgm.sector_group_name "
			+ " "
			+ "union all "
			+ " "
			+ "select category,replace(sector,' ', '_') sector, sum(third_party) value from( "
			+ "SELECT 	  sgm.sector_group_name as sector,  'no_of_own_vye' AS category,v.voyage_id,       CASE WHEN "
			//+ "(v.third_party = 'S' and 
			+ " vessel_optr ='MARSALINER'" 
			//+ ") "
			+ " THEN coalesce(count(distinct v.voyage_id), 0) ELSE 0 END as third_party "
			+ "FROM voyage v "
			+ "LEFT OUTER JOIN loading_summary l ON v.voyage_id = l.voyage_id "
			+ "INNER JOIN sector_master s ON s.sector_code = v.sector_id "
			+ "inner join pl_completed_voyages pl on pl.voyage_no = v.voyage_id "
			+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ "WHERE "
			+ whereCond
			+ "and v.sector_id not in ('CCG SERVICE') AND    v.sector_id in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) group by sector, category, v.third_party, v.voyage_id) b  group by sector, category "
			+ " "
			+ "union all "
			+ " "
			+ "select category,replace(sector,' ', '_') sector, sum(third_party) value from( "
			+ "SELECT 	  sgm.sector_group_name as sector,  'no_of_3rd_party_vye' AS category,v.voyage_id,       CASE WHEN "
			//+ "(v.third_party = 'T' and 
			+ " vessel_optr !='MARSALINER'" 
			//+ ") 
			+ " THEN coalesce(count(distinct v.voyage_id), 0) ELSE 0 END as third_party "
			+ "FROM voyage v "
			+ "LEFT OUTER JOIN loading_summary l ON v.voyage_id = l.voyage_id "
			+ "INNER JOIN sector_master s ON s.sector_code = v.sector_id "
			+ "inner join pl_completed_voyages pl on pl.voyage_no = v.voyage_id "
			+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ "WHERE "
			+ whereCond
			+ " and v.sector_id not in ('CCG SERVICE') AND    v.sector_id in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) group by sector, category, v.third_party, v.voyage_id) b  group by sector, category $$,  "
			+ "  $$"
			+ "select unnest('{" + String.join(",", headerList1) + "}'::text[])"
			+ "						$$ )"
			+ "AS ct (category varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			
			
			
			
			}
			
			System.out.println("Sector wise completion volume tues : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLvoy(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			
			
			
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
			
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	
			
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
					String compCode61 = "";
					if (companyCodes61.length > 1) {
						for (int i = 0; i < companyCodes61.length; i++) {
							if (compCode61 == "") {
								compCode61 = "'" + companyCodes61[i] + "'";
							} else {
								compCode61 += "," + "'" + companyCodes61[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes61.length; i++) {
							compCode61 = "'" + companyCodes61[i] + "'";
						}
					}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			
			String whereCond = "";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in ("+compCode2+") and trim(v.company_wise) in ("+compCode61+") AND";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from l.sailing_dt) in ("+compCode5+") and trim(v.company_wise) in ("+compCode61+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in ("+compCode2+") AND EXTRACT(month from l.sailing_dt) in ("+compCode5+") and trim(v.company_wise) in ("+compCode61+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in("+compCode2+") AND EXTRACT(month from l.sailing_dt) in("+compCode5+")"
						+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";
				//+ "  AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND"
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";
					//	"WHERE EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in("+compCode2+") "
						+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";
						//+ "  AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from l.sailing_dt) in("+compCode5+")"
						+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";
				//+ " AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND"; 
			}
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			
			//headerList.add(port);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=""
					+ "select * from crosstab($$select category,voyage,value from (SELECT "
					+ "	  l.voyage_id as voyage, "
					+ "      'volume_teus' AS category, "
					+ "      coalesce(sum(no_of_teus), 0) AS value "
					+ "    FROM loading_summary l "
					+ "    INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
					+ "    INNER JOIN sector_master s ON s.sector_code = v.sector_id "
				    + whereCond
					+ "    l.voyage_id IN ("+compCode6+")  and TRIM(v.company_wise) IN ('"+objBalanceSheetBean.getCompany()+"') "
					+ "    GROUP BY l.voyage_id, v.third_party "
					+ "    UNION ALL "
					+ "    SELECT "
					+ "	  l.voyage_id as voyage, "
					+ "      'no_of_own_vye' AS category, "
					+ "      CASE WHEN (v.voyage_id in ("+compCode6+") AND v.third_party = 'S') THEN coalesce(count(distinct v.voyage_id), 0) ELSE 0 END "
					+ "     FROM loading_summary l "
					+ "    INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
					+ "    INNER JOIN sector_master s ON s.sector_code = v.sector_id "
					  + whereCond
					+ "     l.voyage_id IN ("+compCode6+")  and TRIM(v.company_wise) IN ('"+objBalanceSheetBean.getCompany()+"') "
					+ "    GROUP BY l.voyage_id, v.third_party, v.voyage_id "
					+ "    UNION ALL "
					+ "    SELECT "
					+ "	  l.voyage_id as voyage, "
					+ "      'no_of_3rd_party_vye' AS category, "
					+ "      CASE WHEN v.third_party = 'T' THEN coalesce(count(distinct v.voyage_id), 0) ELSE 0 END "
					+ "     FROM loading_summary l "
					+ "    INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
					+ "    INNER JOIN sector_master s ON s.sector_code = v.sector_id "
					  + whereCond
					+ "     l.voyage_id IN ("+compCode6+")  and TRIM(v.company_wise) IN ('"+objBalanceSheetBean.getCompany()+"') "
					+ "    GROUP BY v.voyage_id, v.third_party, l.voyage_id) a  $$, "
					+ "  $$"
					+ "select unnest('{" + String.join(",", headerList1) + "}'::text[])"
					+ "						$$ "
					+ ") "
					+ "AS ct (category varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			
			}
			
			System.out.println("Voyagewise volume tues : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLvoywise(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			
			
			
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
			
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			
			/*String companyCodes7[] = objBalanceSheetBean.getWeek().split(",");
			String compCode7 = "";
			if (companyCodes7.length > 1) {
				for (int i = 0; i < companyCodes7.length; i++) {
					if (compCode7 == "") {
						compCode7 = "'" + companyCodes7[i] + "'";
					} else {
						compCode7+= "," + "'" + companyCodes7[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes7.length; i++) {
					compCode7 = "'" + companyCodes7[i] + "'";
				}
			}	*/
			
			
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			
			String whereCond = "";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in ("+compCode2+") AND";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from l.sailing_dt) in ("+compCode5+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in ("+compCode2+") AND EXTRACT(month from l.sailing_dt) in ("+compCode5+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in("+compCode2+") AND EXTRACT(month from l.sailing_dt) in("+compCode5+")"
						+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";
				//+ "  AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND"
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";
					//	"WHERE EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in("+compCode2+") "
						+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";
						//+ "  AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from l.sailing_dt) in("+compCode5+")"
						+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";
				//+ " AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND"; 
			}
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage v INNER JOIN actual_voyage_time avt on avt.voyage_no =v.voyage_id", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			
			//headerList.add(port);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=""
					+ "select * from crosstab($$select category,voyage,value from (SELECT "
					+ "	  l.voyage_id as voyage, "
					+ "      'volume_teus' AS category, "
					+ "      coalesce(sum(no_of_teus), 0) AS value "
					+ "    FROM loading_summary l "
					+ "    INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
					+ "    INNER JOIN sector_master s ON s.sector_code = v.sector_id "
					+ "  INNER JOIN actual_voyage_time avt on avt.voyage_no =l.voyage_id "
				    + whereCond
					+ "    l.voyage_id IN ("+compCode6+") "
					+ "    GROUP BY l.voyage_id, v.third_party "
					+ "    UNION ALL "
					+ "    SELECT "
					+ "	  l.voyage_id as voyage, "
					+ "      'no_of_own_vye' AS category, "
					+ "      CASE WHEN (v.voyage_id in ("+compCode6+") AND v.third_party = 'S') THEN coalesce(count(distinct v.voyage_id), 0) ELSE 0 END "
					+ "     FROM loading_summary l "
					+ "    INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
					+ "    INNER JOIN sector_master s ON s.sector_code = v.sector_id "
					+ "  INNER JOIN actual_voyage_time avt on avt.voyage_no =l.voyage_id "
					  + whereCond
					+ "     l.voyage_id IN ("+compCode6+") "
					+ "    GROUP BY l.voyage_id, v.third_party, v.voyage_id "
					+ "    UNION ALL "
					+ "    SELECT "
					+ "	  l.voyage_id as voyage, "
					+ "      'no_of_3rd_party_vye' AS category, "
					+ "      CASE WHEN v.third_party = 'T' THEN coalesce(count(distinct v.voyage_id), 0) ELSE 0 END "
					+ "     FROM loading_summary l "
					+ "    INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
					+ "    INNER JOIN sector_master s ON s.sector_code = v.sector_id "
					+ "  INNER JOIN actual_voyage_time avt on avt.voyage_no =l.voyage_id "
					  + whereCond
					+ "     l.voyage_id IN ("+compCode6+") "
					+ "    GROUP BY v.voyage_id, v.third_party, l.voyage_id) a  $$, "
					+ "  $$"
					+ "select unnest('{" + String.join(",", headerList1) + "}'::text[])"
					+ "						$$ "
					+ ") "
					+ "AS ct (category varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			
			}
			
			System.out.println(sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	@Override
	public List <Map<String,Object>>  getReportPLvoywise1(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			
			
			
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
			
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			
			/*String companyCodes7[] = objBalanceSheetBean.getWeek().split(",");
			String compCode7 = "";
			if (companyCodes7.length > 1) {
				for (int i = 0; i < companyCodes7.length; i++) {
					if (compCode7 == "") {
						compCode7 = "'" + companyCodes7[i] + "'";
					} else {
						compCode7+= "," + "'" + companyCodes7[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes7.length; i++) {
					compCode7 = "'" + companyCodes7[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}
			
			
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			
			String whereCond = "";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" and pl.year in ("+compCode2+") and TRIM(v.company_wise) in ("+compCode61+") AND ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" and pl.month in("+compCode5+") and TRIM(v.company_wise) in ("+compCode61+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" and pl.year in ("+compCode2+") AND pl.month in ("+compCode5+") and TRIM(v.company_wise) in ("+compCode61+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=" WHERE pl.year in("+compCode2+") AND pl.month in("+compCode5+")"
					/*	+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";*/
				+ "  AND pl.week in ("+compCode+") AND";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=/*"WHERE  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";*/
						" WHERE pl.week in ("+compCode+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in("+compCode2+") "
						/*+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";*/
						+ "  AND pl.week in ("+compCode+") AND";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE pl.month in("+compCode5+") AND"
						/*+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";*/
				+ " pl.week in ("+compCode+") AND"; 
			}
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage v INNER JOIN actual_voyage_time avt on avt.voyage_no =v.voyage_id", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			
			//headerList.add(port);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=
			""
			+ "select category,voyage,value,sectorcode from ( "
			+ "SELECT 	  l.voyage_id as voyage,'volume_teus' AS category,sgm.sector_group_name as sectorcode,coalesce(sum(no_of_teus), 0) AS value     FROM loading_summary l "
			+ "INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
			+ "inner join pl_completed_voyages pl on pl.voyage_no = l.voyage_id "
			+ "INNER JOIN sector_master s ON s.sector_code = v.sector_id "
			+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ "WHERE l.slot_code ='BA1000' and v.sector_id not in ('CCG SERVICE') "
			+ whereCond
			+ " pl.sector_id in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm ))      GROUP BY l.voyage_id,sgm.sector_group_name,v.third_party ) a order by sectorcode,voyage";
			
		/*	""
			+ "select category,voyage,value,sectorcode from (SELECT 	  l.voyage_id as voyage,'volume_teus' AS category,s.sector_code as sectorcode,coalesce(sum(no_of_teus), 0) AS value     FROM loading_summary l     INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
			+ "INNER JOIN sector_master s ON s.sector_code = v.sector_id "
			+ "INNER JOIN actual_voyage_time avt on avt.voyage_no =l.voyage_id "
			+ "inner join pl_completed_voyages pl on pl.voyage_no = l.voyage_id "
			 + whereCond
			+ " l.voyage_id IN ("+compCode6+")     GROUP BY l.voyage_id,s.sector_code,v.third_party "
			+ ") a order by sectorcode,voyage";*/
			
			
			
			
			}
			
			System.out.println("Voyagewise completion volume tues : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLvoywise111(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			
			
			
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
			
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			
			/*String companyCodes7[] = objBalanceSheetBean.getWeek().split(",");
			String compCode7 = "";
			if (companyCodes7.length > 1) {
				for (int i = 0; i < companyCodes7.length; i++) {
					if (compCode7 == "") {
						compCode7 = "'" + companyCodes7[i] + "'";
					} else {
						compCode7+= "," + "'" + companyCodes7[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes7.length; i++) {
					compCode7 = "'" + companyCodes7[i] + "'";
				}
			}	*/
			
			
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			
			String whereCond = "";
			String whereCondunion = "";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" WHERE pl.year in ("+compCode2+") and TRIM(gl.company_code) in ("+compCode61+") ";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" WHERE pl.month in("+compCode5+")  and TRIM(gl.company_code) in ("+compCode61+") ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" WHERE pl.year in ("+compCode2+") AND pl.month in ("+compCode5+")  and TRIM(gl.company_code) in ("+compCode61+") ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCondunion="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCondunion="WHERE extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCondunion=" WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=" WHERE pl.year in("+compCode2+") AND pl.month in("+compCode5+")"
					/*	+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";*/
				+ "  AND pl.week in ("+compCode+") AND";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=/*"WHERE  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";*/
						" WHERE pl.week in ("+compCode+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in("+compCode2+") "
						/*+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";*/
						+ "  AND pl.week in ("+compCode+") AND";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE pl.month in("+compCode5+") AND"
						/*+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";*/
				+ " pl.week in ("+compCode+") AND"; 
			}
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage v INNER JOIN actual_voyage_time avt on avt.voyage_no =v.voyage_id", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			
			//headerList.add(port);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=
		
			/*""
			+ "select distinct sgm.sector_group_name  as sectorcode,pl.voyage_no  as voyage,0 as value from general_ledger gl "
			+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
			+ " INNER JOIN voyage v ON v.voyage_id = gl.voyage_code "
			+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
			+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id  "
			 + whereCond
			+ " order by sgm.sector_group_name,pl.voyage_no";*/
		
			" with a as(select distinct sgm.sector_group_name as sectorcode ,v.voyage_id voyage , 0 as value FROM voyage v "
			+ "LEFT OUTER JOIN loading_summary l ON v.voyage_id = l.voyage_id "
			+ "INNER JOIN sector_master s ON s.sector_code = v.sector_id "
			+ "inner join pl_completed_voyages pl on pl.voyage_no = v.voyage_id "
			+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ "INNER JOIN general_ledger gl ON gl.voyage_code=v.voyage_id"
			+ whereCond
			+ "AND    v.sector_id in(select distinct sector_code from sector_group_detail_master "
			+ "where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) "
			//+ " and v.third_party = 'S' "
			+ " and vessel_optr ='MARSALINER' "
			+ " union all "
			+ " select distinct sgm.sector_group_name as sectorcode ,v.voyage_id voyage , 0 as value FROM voyage v "
			+ "LEFT OUTER JOIN loading_summary l ON v.voyage_id = l.voyage_id "
			+ "INNER JOIN sector_master s ON s.sector_code = v.sector_id "
			+ "inner join pl_completed_voyages pl on pl.voyage_no = v.voyage_id "
			+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ "INNER JOIN general_ledger gl ON gl.voyage_code=v.voyage_id"
			+ whereCond
			+ "AND    v.sector_id in(select distinct sector_code from sector_group_detail_master "
			+ "where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) "
			//+ " and v.third_party = 'T' "
			+ " and vessel_optr !='MARSALINER'"
			+ " union all "
			+ "SELECT distinct sgm.sector_group_name as sectorcode, gl.voyage_code as voyage,0 as value FROM general_ledger gl  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join sector_group_detail_master sm on sm.sector_code=gl.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ whereCondunion
			+ " and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%') and (sg.pl_groupname='ROB INC' or sg.pl_groupname='ROB EXP') union "
			+ "SELECT distinct 'MISC VOY' as sectorcode, gl.voyage_code as voyage,0 as value FROM general_ledger gl  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ whereCondunion
			+ " and (sg.acct_head_code like '4%') and substring(particulars,1,5) in ('GSUGI') and gl.sector_code in('INDEFINITE') "
			+ ") select sectorcode,voyage from a order by sectorcode,voyage ";
		//	+ "order by sgm.sector_group_name, v.voyage_id";
			
			/*""
			+ "select distinct voyage,category,sectorcode, sum(no_of_own_vye) value from( "
			+ "SELECT v.voyage_id voyage, sgm.sector_group_name as sectorcode , 'no_of_own_vye' AS category, "
			+ "CASE WHEN (v.sector_id in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) ) AND (v.third_party = 'S' and vessel_optr ='MARSALINER') THEN coalesce(count(distinct v.voyage_id), 0) ELSE 0 end no_of_own_vye "
			+ "FROM loading_summary l "
			+ "INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
			+ "INNER JOIN sector_master s ON s.sector_code = v.sector_id "
			+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ "inner join pl_completed_voyages pl on pl.voyage_no = l.voyage_id "
			+ whereCond
			+ " GROUP BY v.voyage_id,sgm.sector_group_name, v.sector_id, v.third_party,vessel_optr ) a group by   voyage,sectorcode, category "
			+ " "
			+ "union all "
			+ " "
			+ "select distinct voyage,category,sectorcode, sum(third_party) value from( "
			+ "select v.voyage_id voyage, sgm.sector_group_name as sectorcode ,'no_of_3rd_party_vye' AS category,v.voyage_id, "
			+ "CASE WHEN (v.third_party = 'T' and vessel_optr !='MARSALINER') THEN coalesce(count(distinct v.voyage_id), 0) ELSE 0 END as third_party FROM voyage v "
			+ "LEFT OUTER JOIN loading_summary l ON v.voyage_id = l.voyage_id "
			+ "INNER JOIN sector_master s ON s.sector_code = v.sector_id "
			+ "inner join pl_completed_voyages pl on pl.voyage_no = v.voyage_id "
			+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ whereCond
			+ " AND    v.sector_id in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) group by sectorcode, category, v.third_party, v.voyage_id) b  group by voyage,sectorcode, category";*/
			
			
			
			}
			
			System.out.println("Voyagewise voyage taken : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLvoywise11(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		String query = "set datestyle to DMY" ;
		jdbcTemplate.execute(query);
		
		try {
			
			
			
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
			
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			
			/*String companyCodes7[] = objBalanceSheetBean.getWeek().split(",");
			String compCode7 = "";
			if (companyCodes7.length > 1) {
				for (int i = 0; i < companyCodes7.length; i++) {
					if (compCode7 == "") {
						compCode7 = "'" + companyCodes7[i] + "'";
					} else {
						compCode7+= "," + "'" + companyCodes7[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes7.length; i++) {
					compCode7 = "'" + companyCodes7[i] + "'";
				}
			}	*/
			
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}
			
			
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			
			String whereCond = "";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" WHERE pl.year in ("+compCode2+") AND";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" WHERE extract(month from l.sailing_dt) <("+compCode5+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" WHERE pl.year in ("+compCode2+") AND extract(month from l.sailing_dt) < ("+compCode5+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=" WHERE pl.year in("+compCode2+") AND pl.month in("+compCode5+")"
					/*	+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";*/
				+ "  AND pl.week in ("+compCode+") AND";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=/*"WHERE  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";*/
						" WHERE pl.week in ("+compCode+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in("+compCode2+") "
						/*+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";*/
						+ "  AND pl.week in ("+compCode+") AND";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE pl.month in("+compCode5+") AND"
						/*+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
						+ " "
						+ "	AND "
						+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";*/
				+ " pl.week in ("+compCode+") AND"; 
			}
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				if(!compCode2.equalsIgnoreCase("''") && compCode5.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"" 
								+ "select distinct string_agg(gl.voyage_code,',') as voyage from general_ledger gl "
								+ "inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
								+ "where (extract(year from gl.ledger_dt)=("+compCode2+") and (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '7%' or plvssgn.acct_head_code like '5%' or plvssgn.acct_head_code like '8%' or plvssgn.acct_head_code like '9%') and gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt where (TO_CHAR(avt.completion_date::timestamp, 'YYYY') =("+compCode2+")) order by voyage_no ) HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0", String.class);
				
				
				
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				}
				
				if(!compCode5.equalsIgnoreCase("''") && compCode2.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"" 
									+ "select distinct string_agg(gl.voyage_code,',') as voyage from general_ledger gl "
									+ "inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
									+ "where (extract(month from gl.ledger_dt)=("+compCode5+")) and (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '7%' or plvssgn.acct_head_code like '5%' or plvssgn.acct_head_code like '8%' or plvssgn.acct_head_code like '9%') and gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt where (TO_CHAR(avt.completion_date::timestamp, 'MM') < ("+compCode5+")) order by voyage_no ) HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0", String.class);
					
					System.out.println(companyCodes10);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
				
				
				
				if(!compCode2.equalsIgnoreCase("''") && !compCode5.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"" 
									+ "select distinct string_agg(gl.voyage_code,',') as voyage from general_ledger gl "
									+ "inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
									+ "where (extract(month from gl.ledger_dt)=("+compCode5+")) and (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '7%' or plvssgn.acct_head_code like '5%' or plvssgn.acct_head_code like '8%' or plvssgn.acct_head_code like '9%') and gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt where (TO_CHAR(avt.completion_date::timestamp, 'MM') < ("+compCode5+")) order by voyage_no ) HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0", String.class);
					
				
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
			}
			
			//headerList.add(port);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=
			""
			+ "select category,voyage,value,sectorcode from (SELECT 	  l.voyage_id as voyage,'volume_teus' AS category,sgm.sector_group_name as sectorcode,coalesce(sum(no_of_teus), 0) AS value     FROM loading_summary l     INNER JOIN voyage v ON v.voyage_id = l.voyage_id  INNER JOIN actual_voyage_time avt on avt.voyage_no =l.voyage_id inner join pl_completed_voyages pl on pl.voyage_no = l.voyage_id  INNER JOIN sector_master s ON s.sector_code = v.sector_id inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ whereCond
			+ " l.voyage_id IN ("+compCode6+")     GROUP BY l.voyage_id,sgm.sector_group_name,v.third_party ) a order by sectorcode,voyage";
			
			
			
	/*		""
			+ "select category,voyage,value,sectorcode from (SELECT "
			+ "l.voyage_id as voyage,'volume_teus' AS category,s.sector_code as sectorcode,coalesce(sum(no_of_teus), 0) AS value "
			+ "FROM loading_summary l     INNER JOIN voyage v ON v.voyage_id = l.voyage_id INNER JOIN sector_master s ON s.sector_code = v.sector_id "
			+ " inner join pl_completed_voyages pl on pl.voyage_no = l.voyage_id "
			 + whereCond
			+ " l.voyage_id not IN (select distinct voyage_no  from pl_completed_voyages pcv where voyage_no in("+compCode6+")) "
			+ "GROUP BY l.voyage_id,s.sector_code,v.third_party ) a order by sectorcode,voyage";*/
			
			
			
			}
			
			System.out.println(sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (Exception e) {
e.printStackTrace();
		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLinc(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			String weekdate="";
			//headerList.add(port);
			//compCode2.trim().equalsIgnoreCase("");
			
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
			weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
			}else if(!compCode2.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
			}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
			}else if(!compCode5.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
			}
			//jdbcTemplate.execute(weekdate);
			String weekdate1="";
			if(!weekdate.equalsIgnoreCase("")){
			 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
			}
             
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
		
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				
				String whereCond ="";
				String whereCond1="";
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					
					//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				
				
				
				if(whereCond.equalsIgnoreCase("")){
					whereCond="WHERE ";
					//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
					whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
				}
				
				
				if(compCode1.equalsIgnoreCase("")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int j = 0; j < companyCodes11.length; j++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes11[j] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes11[j] + "'";
							}
						}
					}
					
					
				}
				
				
				for(int i=0;i<headerList1.length;i++){
					if (str == "") {
						str = '"' + headerList1[i].toString() +'"'+" numeric";
					} else {
						str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
					}
					//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				
			sDynamicQuery=
			""
			+ "SELECT * FROM crosstab( "
			+ "  "
			+ " $$"
			+ "SELECT sg.pl_groupname  as row_name1,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value FROM general_ledger gl "
			//+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
			+ " inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ whereCond
			+ " AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            "
			+ " AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
			+  whereCond1
			+ " "
			+ " "
			+ ")       "
			+ "AND sector_code IN ("+compCode1+") and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%')    "
			+ " GROUP BY  sector_code, sg.pl_groupname     "
			+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     "
			+ "ORDER BY  sg.pl_groupname, sector_code "
			+ " "
			+ " "
			+ "$$,   $$"
			+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
			+ " "
			+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			}
				
			
			
			System.out.println("Sector wise Income : "+sDynamicQuery);
			
			
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLincsectorcompExcel(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		String sDynamicQueryTemp=null;
		List headerList = new ArrayList<>();
		
		try {
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes6[] = objBalanceSheetBean.getCompany().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			String weekdate="";
			//headerList.add(port);
			//compCode2.trim().equalsIgnoreCase("");
			
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
			weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
			}else if(!compCode2.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
			}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
			}else if(!compCode5.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
			}
			//jdbcTemplate.execute(weekdate);
			String weekdate1="";
			if(!weekdate.equalsIgnoreCase("")){
			 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
			}
             
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
		
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				
				String whereCond ="";
				String whereCond1="";
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode6+")  ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.month in ("+compCode5+") and  extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode6+")        ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month in ("+compCode5+")  and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode6+") ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode6+")  ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond1="WHERE extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode6+")        ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode6+") ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					
					//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				
				
				
				if(whereCond.equalsIgnoreCase("")){
					whereCond="WHERE ";
					//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
					whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
				}
				
				
				if(compCode1.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int j = 0; j < companyCodes11.length; j++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes11[j] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes11[j] + "'";
							}
						}
					}
					
					
				}
				
		/*		
				for(int i=0;i<headerList1.length;i++){
					if (str == "") {
						str = '"' + headerList1[i].toString() +'"'+" numeric";
					} else {
						str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
					}
					//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				
			
			""
			+ "SELECT * FROM crosstab(    $$with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no FROM general_ledger gl "
			+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
			+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
			+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ whereCond
			+ " AND sg.pl_groupname !='ROB INC' AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%')  "
			+ " union"
			+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
			+ " FROM general_ledger gl "
			+ "  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
			+ " inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ " inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+  whereCond1
			+ " AND sg.pl_groupname='ROB INC'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%')"
			+ ")"
			+ "select row_name1,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by  row_name1, category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 $$,   $$"
			+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
			+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			""
			+ "SELECT * FROM crosstab(    $$with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1,sector_code AS category, debit, credit, gl.sl_no FROM general_ledger gl "
			//+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
			+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code  "
			+ whereCond
			+ "AND sector_code IN ("+compCode1+") and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%') "
			//+ "GROUP BY  sector_code,gl.account_head, sg.pl_groupname,gl.particulars,gl.ledger_dt,gl.voyage_code, credit, debit HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 ORDER BY  sg.pl_groupname, sector_code,gl.account_head,gl.voyage_code,gl.particulars,gl.ledger_dt 
			+ " ) "
			+ "select row_name1,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by  row_name1, category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 $$,   $$"
			+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
			+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
					
					
			
			
			
			
			
			}*/
				
				sDynamicQuery="select * from vw_get_pandl_statment_query("+compCode6+", 'I', "+compCode2+","+compCode5+", 'I',"+compCode5+")";
				
				 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
			
			
			
			
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);
				System.out.println("Sector wise completion income : "+sDynamicQueryTemp);

		} catch (Exception e) {
e.printStackTrace();
		}
		return splPLList;
	}
	
	
	@Override
	public ProfitLossStateResultBean countcheck(ProfitAndLossStateBean objProfitAndLossBean) {  
		List<ProfitAndLossStateBean> lCompanyList = new ArrayList<>();
		ProfitLossStateResultBean bean=new ProfitLossStateResultBean();
		String	sDynamicQuery =null;
		String	sDynamicQuery1 =null;
		try {
			
			String companyCodes5[] = objProfitAndLossBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objProfitAndLossBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objProfitAndLossBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objProfitAndLossBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String whereCond ="";
			String whereCond1="";
			String sMessage = "";
			if(!objProfitAndLossBean.getYear().equalsIgnoreCase("") && objProfitAndLossBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE TRIM(company_code) IN ('"+objProfitAndLossBean.getCompany()+"') and pcv.year in ("+compCode2+") ";
			}
			
			if(objProfitAndLossBean.getYear().equalsIgnoreCase("") && !objProfitAndLossBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE TRIM(company_code) IN ('"+objProfitAndLossBean.getCompany()+"') and pcv.month in ("+compCode5+")  ";
			}
			
			if(!objProfitAndLossBean.getYear().equalsIgnoreCase("") && !objProfitAndLossBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE  TRIM(company_code) IN ('"+objProfitAndLossBean.getCompany()+"') and pcv.year in ("+compCode2+") AND pcv.month in ("+compCode5+") ";
			}
			
			if(!objProfitAndLossBean.getYear().equalsIgnoreCase("") && objProfitAndLossBean.getMonth().equalsIgnoreCase("")){
				whereCond1="and TRIM(company_code) IN ('"+objProfitAndLossBean.getCompany()+"') and pcv.year in ("+compCode2+") ";
			}
			
			if(objProfitAndLossBean.getYear().equalsIgnoreCase("") && !objProfitAndLossBean.getMonth().equalsIgnoreCase("")){
				whereCond1="and TRIM(company_code) IN ('"+objProfitAndLossBean.getCompany()+"') and pcv.month in ("+compCode5+")  ";
			}
			
			if(!objProfitAndLossBean.getYear().equalsIgnoreCase("") && !objProfitAndLossBean.getMonth().equalsIgnoreCase("")){
				whereCond1="and  TRIM(company_code) IN ('"+objProfitAndLossBean.getCompany()+"') and pcv.year in ("+compCode2+") AND pcv.month in ("+compCode5+") ";
			}
			
			if(!objProfitAndLossBean.getYear().equalsIgnoreCase("") && !objProfitAndLossBean.getMonth().equalsIgnoreCase("") && !objProfitAndLossBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			sDynamicQuery=""
					+ "select distinct count(*) from pl_completed_voyages pcv where sector_id not in( "
					+ "select distinct sgdm.sector_code from sector_group_detail_master sgdm "
					+ "inner join sector_master sm on sm.sector_code = sgdm.sector_code "
					+ "inner join pl_completed_voyages pcv on pcv.sector_id = sgdm.sector_code "
					+ whereCond
					+ ")"
					+ whereCond1 ;
			
			sDynamicQuery1=""
					+ "select string_agg(distinct sector_id,', ') as sector_id from pl_completed_voyages pcv where sector_id not in( "
					+ "select distinct sgdm.sector_code from sector_group_detail_master sgdm "
					+ "inner join sector_master sm on sm.sector_code = sgdm.sector_code "
					+ "inner join pl_completed_voyages pcv on pcv.sector_id = sgdm.sector_code "
					+ whereCond
					+ ")"
					+ whereCond1 ;
			
			int count=jdbcTemplate.queryForObject(sDynamicQuery,new Object[]{ },Integer.class);
			String sector=jdbcTemplate.queryForObject(sDynamicQuery1,new Object[]{ },String.class);
			
			System.out.println("The Sectors are not mapped with Sector Group query :" +  sDynamicQuery1);
			System.out.println("The Sectors are not mapped with Sector Group :" +  sector);
			
			if(count>0){
				sMessage = "The Sectors("+sector+") are not mapped with Sector Group";
				



			}
			
			bean.setMessgage(sMessage);

		} catch (Exception e) {
e.printStackTrace();
		}
		return bean;
	}
	
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexp(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		
		
		try {
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			//headerList.add(port);
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
			weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
			}else if(!compCode2.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
			}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
			}else if(!compCode5.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
			}
			//jdbcTemplate.execute(weekdate);
			String weekdate1="";
			if(!weekdate.equalsIgnoreCase("")){
			 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode1.equalsIgnoreCase("")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int j = 0; j < companyCodes11.length; j++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[j] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[j] + "'";
						}
					}
				}
				
				
			}
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=
			""
			+ "SELECT * FROM crosstab( "
			+ "  "
			+ " $$"
			+ "SELECT sg.pl_groupname  as row_name1,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value FROM general_ledger gl "
			//+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
			+ " inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ whereCond
			+ " AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            "
			+ " AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
			+  whereCond1
			+ " "
			+ " "
			+ ")       "
			+ "AND sector_code IN ("+compCode1+") and (sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%')"
			+ " GROUP BY  sector_code, sg.pl_groupname     "
			+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     "
			+ "ORDER BY  sg.pl_groupname, sector_code "
			+ " "
			+ " "
			+ "$$,   $$"
			+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
			+ " "
			+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			
			}
			
			System.out.println("Sector wise Expense : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexpsectorcompExcel(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		String sDynamicQueryTemp=null;
		List headerList = new ArrayList<>();
		
		
		
		try {
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes6[] = objBalanceSheetBean.getCompany().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode6+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.month in ("+compCode5+") and  extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode6+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month in ("+compCode5+")  and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode6+") ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode6+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode6+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode6+") ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			//headerList.add(port);
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
			weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
			}else if(!compCode2.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
			}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
			}else if(!compCode5.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
			}
			//jdbcTemplate.execute(weekdate);
			String weekdate1="";
			if(!weekdate.equalsIgnoreCase("")){
			 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode1.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int j = 0; j < companyCodes11.length; j++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[j] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[j] + "'";
						}
					}
				}
				
				
			}
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			/*for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			
			""
			+ "SELECT * FROM crosstab(    $$with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no FROM general_ledger gl "
			+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
			+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
			+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ whereCond
			+ " AND sg.pl_groupname !='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%') "
			+ " union"
			+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
			+ " FROM general_ledger gl "
			+ "  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
			+ " inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ " inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+  whereCond1
			+ " AND sg.pl_groupname='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%')"
			+ " )"
			+ "select row_name1,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by  row_name1, category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 $$,   $$"
			+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
			+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			}*/
			
			sDynamicQuery="select * from vw_get_pandl_statment_query("+compCode6+", 'E',"+compCode2+","+compCode5+", 'E',"+compCode5+") ";
		
				 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
					
					System.out.println("Sector wise completion expense : "+sDynamicQueryTemp);
					
					
							
					
						//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
						splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);
						
						
						System.out.println("Sector wise completion expense : "+sDynamicQueryTemp);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLPsect(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		String sDynamicQueryTemp=null;
		List headerList = new ArrayList<>();
		String query = "set datestyle to DMY" ;
		jdbcTemplate.execute(query);
		
		
		
		try {
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length >=1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length >=1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE (extract(year from gl.ledger_dt)) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+") AND ";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE (extract(year from gl.ledger_dt)) in ("+compCode2+") AND extract(month from gl.ledger_dt) in ("+compCode5+")  AND TRIM(gl.company_code) IN ("+compCode61+") and  ";
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE  TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") ";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE TO_CHAR(avt.completion_date::timestamp, 'MM')::numeric <  (select min(month) from pl_completed_voyages where month in ("+compCode5+")) ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") AND TO_CHAR(avt.completion_date::timestamp, 'MM')::numeric <  (select min(month) from pl_completed_voyages where month in ("+compCode5+")) ";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			//headerList.add(port);
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
			weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
			}else if(!compCode2.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
			}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
			}else if(!compCode5.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
			}
			//jdbcTemplate.execute(weekdate);
			String weekdate1="";
			if(!weekdate.equalsIgnoreCase("")){
			 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			
			/*if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}*/
			
		/*	if(!compCode2.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
								""
								+ "with sec as( "
								+ "select distinct sector_id   from pl_completed_voyages pcv where year in(select distinct max(year) from pl_completed_voyages where year in ("+compCode2+")) "
								+ "union "
								+ "select  distinct gl.sector_code AS sector_id from general_ledger gl "
								+ "inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(year from gl.ledger_dt)=("+compCode2+") AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") order by voyage_no ) group by gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  sector_id) "
								+ "select string_agg(sector_id,',') as sector_id from sec"
								
								, String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int j = 0; j < companyCodes11.length; j++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[j] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[j] + "'";
						}
					}
				}
				
				
			}
			
			
			
			if(!compCode5.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
								""
								+ "with sec as( "
								+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where month in("+compCode5+")) "
								+ "union "
								+ "select  distinct gl.sector_code AS sector_id from general_ledger gl "
								+ "inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(month from gl.ledger_dt) in ("+compCode5+") AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'MM')::numeric <  (select min(month) from pl_completed_voyages where month in ("+compCode5+")) order by voyage_no ) group by gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  sector_id) "
								+ "select string_agg(sector_id,',') as sector_id from sec"
								
								, String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int j = 0; j < companyCodes11.length; j++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[j] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[j] + "'";
						}
					}
				}
				
				
			}
			
			
			
			
			if(!compCode2.equalsIgnoreCase("''") && !compCode5.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
								""
								+ "with sec as( "
								+ "			select distinct sector_id   from pl_completed_voyages pcv where year in(select distinct max(year) from pl_completed_voyages where (year in ("+compCode2+"))) and month in(select distinct max(month) from pl_completed_voyages where (month in("+compCode5+"))) "
								+ "			union "
								+ "			select  distinct gl.sector_code AS sector_id from general_ledger gl "
								+ "			inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(year from gl.ledger_dt)=("+compCode2+") and extract(month from gl.ledger_dt) in ("+compCode5+") AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") and TO_CHAR(avt.completion_date::timestamp, 'MM')::numeric <  (select min(month) from pl_completed_voyages where month in ("+compCode5+")) order by voyage_no ) group by gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  sector_id) "
								+ "			select string_agg(sector_id,',') as sector_id from sec"
								, String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int j = 0; j < companyCodes11.length; j++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[j] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[j] + "'";
						}
					}
				}
				
				
			}*/
			
			if(compCode1.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select distinct string_agg(replace(sector_group_name,' ', '_'),',') sector from sector_group_master", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int j = 0; j < companyCodes11.length; j++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[j] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[j] + "'";
						}
					}
				}
				
				
			}
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			
			
			sDynamicQuery="select * from vw_get_pandl_statment_query("+compCode61+", 'P', "+compCode2+","+compCode5+", 'P',"+compCode5+")";
			
			 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
			 
			System.out.println("Sector wise Prior Period : "+sDynamicQueryTemp);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);
			

		} catch (Exception e) {
e.printStackTrace();
		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexpadminwise(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		
		
		try {
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			//headerList.add(port);
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode1.equalsIgnoreCase("")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int j = 0; j < companyCodes11.length; j++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[j] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[j] + "'";
						}
					}
				}
				
				
			}
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=
			""
			+ "SELECT * FROM crosstab( "
			+ "  "
			+ " $$"
			+ "SELECT sg.pl_groupname  as row_name1,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value FROM general_ledger gl "
			//+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
			+ " inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ whereCond
			+ " TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')        AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            "
			+ " AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
			+  whereCond1
			+ " "
			+ " "
			+ ")       "
			+ "AND sector_code IN ("+compCode1+") and  sg.pl_groupname in ('ADMIN') and (sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%')"
			+ " GROUP BY  sector_code, sg.pl_groupname     "
			+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     "
			+ "ORDER BY  sg.pl_groupname, sector_code "
			+ " "
			+ " "
			+ "$$,   $$"
			+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
			+ " "
			+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			
			}
			
			System.out.println(sDynamicQuery+"Expense");
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	@Override
	public List <Map<String,Object>>  getReportPLsectorcompexpadminwise(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		
		
		try {
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes6[] = objBalanceSheetBean.getCompany().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String whereCond = "";
			String whereCond1="";
			String whereCond2="";
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond2="WHERE EXTRACT(year from gl.ledger_dt) in ("+compCode2+") AND  TRIM(gl.company_code) IN ("+compCode6+")       ";
				
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond2="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND  TRIM(gl.company_code) IN ("+compCode6+")       ";
				
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond2="WHERE EXTRACT(year from gl.ledger_dt) in ("+compCode2+") and EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode6+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") AND ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.month in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") AND pl.month in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			//headerList.add(port);
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode1.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int j = 0; j < companyCodes11.length; j++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[j] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[j] + "'";
						}
					}
				}
				
				
			}
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			/*for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
*/

					sDynamicQuery=
				
					""
					+ "with ad as( "
					+ "select distinct acct_head_code, acct_head_name,particulars,sl_no,debit, credit  from general_ledger gl "
					+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
					+ whereCond2					
					+ "  AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')) "
					+ "and sub_group_code like any(array['6%','7%','8%']) and "
					+ "account_head in(select distinct acct_head_code  from account_head_master plvssgn where plvssgn.pl_groupname='ADMIN') "
					+ " union all "
					+ "select distinct acct_head_code, acct_head_name,particulars,sl_no,debit, credit  from general_ledger gl "
					+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
					+ whereCond2					
					+ "  AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')) "
					+ "and sub_group_code like any(array['6%','7%','8%']) and "
					+ "account_head in(select distinct acct_head_code  from account_head_master plvssgn where plvssgn.pl_groupname='ADMIN') and particulars like '%SUGI%'  "
					+ "), "
					+ "b as (select coalesce((sum(coalesce(debit,0))-sum(coalesce(credit,0))),0) as adminexpenses from ad)"
					+ " select coalesce(round((-adminexpenses)/1000,0),0) as adminexpenses from b" ;
					
				
		//	}
			
			System.out.println("Sector wise completion Admin expense : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	@Override
	public List <Map<String,Object>>  viewFinalTotal(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length >=1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			String weekdate="";
			//headerList.add(port);
			//compCode2.trim().equalsIgnoreCase("");
			
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
			weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
			}else if(!compCode2.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
			}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
			}else if(!compCode5.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
			}
			//jdbcTemplate.execute(weekdate);
			String weekdate1="";
			if(!weekdate.equalsIgnoreCase("")){
			 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
			}
             
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
		
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				
				String whereCond ="";
				String whereCond1="";
				String whereCond2="";
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")  ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.month in ("+compCode5+") and  extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")        ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month in ("+compCode5+")  and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+") ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					
					//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') ";
				}
				
				
				
				
				
				if(whereCond.equalsIgnoreCase("")){
					whereCond="WHERE ";
					//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
					whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
				}
				
				
				if(compCode1.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int j = 0; j < companyCodes11.length; j++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes11[j] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes11[j] + "'";
							}
						}
					}
					
					
				}
				
				
				for(int i=0;i<headerList1.length;i++){
					if (str == "") {
						str = '"' + headerList1[i].toString() +'"'+" numeric";
					} else {
						str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
					}
					//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				
					sDynamicQuery=
					""
					+ "SELECT * FROM crosstab(   $$with a as(SELECT '' as rowname1,sgm.sector_group_name AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value  FROM general_ledger gl "
					+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
					+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
					+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
					+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
					+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					+ whereCond
					+ " AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ("+objBalanceSheetBean.getCompanyCode()+")) "
					+ " and gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%' )  GROUP BY sgm.sector_group_name,rowname1  HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
					+ " "
					+ " union "
					+ " "
					+ "select  '' as row_name1,sgm.sector_group_name AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value from general_ledger gl inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					+ whereCond2
					+ " AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") AND TO_CHAR(avt.completion_date::timestamp, 'MM') <  (select min(month) from pl_completed_voyages where month in("+compCode5+")) order by voyage_no ) group by sgm.sector_group_name HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by category)"
					+ " select rowname1,category,sum(value) from a group by rowname1,category $$, "
					+ "$$"
					+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
					+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
					
					
					/* ""
					 + "SELECT * FROM crosstab(    $$with a as(SELECT '' as rowname1,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
						+ " FROM general_ledger gl "
						+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
						+ "inner JOIN profit_loss_vsl_servise_gfs_group_names sg ON sg.acct_head_code = gl.account_head "
						+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
						+ whereCond
						+ "AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ("+objBalanceSheetBean.getCompanyCode()+")) and sector_code IN ("+compCode1+")  and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%' )  GROUP BY sector_code,rowname1  HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0"
						+ "union" 
						+ " select  '' as rowname1,gl.sector_code AS category,(COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) as value from general_ledger gl inner join profit_loss_vsl_servise_gfs_group_names plvssgn on plvssgn.acct_head_code =gl.account_head " 
						+ whereCond2
						+" AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ('2023') and TO_CHAR(avt.completion_date::timestamp, 'MM') <  (select min(month) from pl_completed_voyages where month in("+compCode5+")) order by voyage_no ) group by gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  category)"
						+ "select rowname1,category,sum(value) as value from a group by rowname1,category $$, "
						+ "$$"
						+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
						+ "AS ct (rowname1 varchar," + (String.join(" numeric, ", str+"")) + ");";*/
					
			
		}
			System.out.println("Sector wise completion Final Total : "+sDynamicQuery);
				
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			
		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexpadmin(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		
		
		try {
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
			/*	+ "  and (gl.ledger_dt >=( select distinct w_start_date from week_date where  fin_year_id in("+compCode2+") and week_no in('"+objBalanceSheetBean.getWeek()+"')) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct w_end_date from week_date where  fin_year_id in("+compCode2+") and week_no in('"+objBalanceSheetBean.getWeek()+"')) ) AND ";*/
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				/*whereCond="WHERE (gl.ledger_dt >=( select distinct w_start_date from week_date where  fin_year_id in('2023') and week_no in('"+objBalanceSheetBean.getWeek()+"')) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct w_end_date from week_date where  fin_year_id in('2023') and week_no in('"+objBalanceSheetBean.getWeek()+"')) ) AND ";*/
				
				whereCond="WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				/*+ "  and (gl.ledger_dt >=( select distinct w_start_date from week_date where  fin_year_id in("+compCode2+") and week_no in('"+objBalanceSheetBean.getWeek()+"')) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct w_end_date from week_date where  fin_year_id in("+compCode2+") and week_no in('"+objBalanceSheetBean.getWeek()+"')) ) AND ";*/
				+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
			/*	+ "  and (gl.ledger_dt >=( select distinct w_start_date from week_date where  fin_year_id in('2023') and week_no in('"+objBalanceSheetBean.getWeek()+"')) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct w_end_date from week_date where  fin_year_id in('2023') and week_no in('"+objBalanceSheetBean.getWeek()+"')) ) AND ";*/
			    + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
			}
			
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			//headerList.add(port);
		/*	String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct TO_char(w_end_date,'DD/MM/YYYY') as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in('"+objBalanceSheetBean.getWeek()+"')";
				}else if(!compCode2.equalsIgnoreCase("''")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
				}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					weekdate="select distinct TO_char(w_end_date,'DD/MM/YYYY') as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in('"+objBalanceSheetBean.getWeek()+"')";
				}else if(!compCode5.equalsIgnoreCase("''")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
				}
			//jdbcTemplate.execute(weekdate);
			String weekdate1="";
			if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
			}
			
			if(compCode1.equalsIgnoreCase("")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int j = 0; j < companyCodes11.length; j++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[j] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[j] + "'";
						}
					}
				}
				
				
			}
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=
			""
			+ "SELECT * FROM crosstab( "
			+ "  "
			+ " $$"
			+ "SELECT sg.pl_groupname  as row_name1,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value FROM general_ledger gl "
			//+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
			+ " inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ whereCond
			+ " TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')        AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            "
			+ " AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
			+  whereCond1
			+ " "
			+ " "
			+ ")       "
			+ "AND sector_code IN ("+compCode1+") and sg.pl_groupname in ('ADMIN') and sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%'"
			+ " GROUP BY  sector_code, sg.pl_groupname     "
			+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     "
			+ "ORDER BY  sg.pl_groupname, sector_code "
			+ " "
			+ " "
			+ "$$,   $$"
			+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
			+ " "
			+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			
			}
			
			System.out.println(sDynamicQuery+"Expense");
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLincvoy(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")        ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=
			""
			+ "SELECT * FROM crosstab( "
			+ " "
			+ "$$"
			+ "SELECT sg.pl_groupname as row_name1,            voyage_code AS category,            (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value      FROM general_ledger gl     "
			//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
			+ " inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ whereCond
			+ " "
			+ " "
			+ " "
			+ " AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
			+ whereCond1
			+ " )       "
			+ ""
			+ "AND voyage_code IN ("+compCode6+") and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%')   GROUP BY voyage_code, sg.pl_groupname     HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER BY sg.pl_groupname, voyage_code "
			+ " "
			+ "$$,   $$"
			+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])"
			+ " "
			+ "$$) "
			+ " "
			+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			}
			
			System.out.println("Voyagewise income : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLincvoywise(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			/*String companyCodes7[] = objBalanceSheetBean.getWeek().split(",");
			String compCode7 = "";
			if (companyCodes7.length > 1) {
				for (int i = 0; i < companyCodes7.length; i++) {
					if (compCode7 == "") {
						compCode7 = "'" + companyCodes7[i] + "'";
					} else {
						compCode7+= "," + "'" + companyCodes7[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes7.length; i++) {
					compCode7 = "'" + companyCodes7[i] + "'";
				}
			}	*/
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
		
			
			
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
						
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage v INNER JOIN actual_voyage_time avt on avt.voyage_no =v.voyage_id", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=
			""
			+ "SELECT * FROM crosstab( "
			+ " "
			+ "$$"
			+ "SELECT sg.pl_groupname as row_name1,            voyage_code AS category,            (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value      FROM general_ledger gl     "
			//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
			+ " inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ " INNER JOIN actual_voyage_time avt on avt.voyage_no =gl.voyage_code "
			+ whereCond
			+ " "
			+ " "
			+ "TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')        "
			+ " AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
			+ whereCond1
			+ " )       "
			+ ""
			+ "AND voyage_code IN ("+compCode6+") and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%')    GROUP BY voyage_code, sg.pl_groupname     HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER BY sg.pl_groupname, voyage_code "
			+ " "
			+ "$$,   $$"
			+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])"
			+ " "
			+ "$$) "
			+ " "
			+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			}
			
			System.out.println(sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	@Override
	public List <Map<String,Object>>  getReportPLincvoywise1(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		String whereCondunion="";
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			/*String companyCodes7[] = objBalanceSheetBean.getWeek().split(",");
			String compCode7 = "";
			if (companyCodes7.length > 1) {
				for (int i = 0; i < companyCodes7.length; i++) {
					if (compCode7 == "") {
						compCode7 = "'" + companyCodes7[i] + "'";
					} else {
						compCode7+= "," + "'" + companyCodes7[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes7.length; i++) {
					compCode7 = "'" + companyCodes7[i] + "'";
				}
			}	*/
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.month in ("+compCode5+") and  extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month in ("+compCode5+")  and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCondunion="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCondunion="WHERE extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCondunion=" WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
		
			
			
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
						
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage v", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			String value="FRT";
			String value1="ADMIN";
			String value2="OTHINC";
			String value3="THCINC";
			String value4="ROBINC";
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=
			""
			+ "SELECT * FROM crosstab(    $$with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,sgm.sector_group_name as sector_code,sg.pl_groupname  as row_name1,gl.voyage_code AS category, debit, credit, gl.sl_no FROM general_ledger gl  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id  "
			+ whereCond
			+ " AND gl.voyage_code IN ("+compCode6+") and (sg.acct_head_code like '4%') and sg.pl_groupname!='ROB INC' union all "
			+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,sgm.sector_group_name as sector_code,sg.pl_groupname  as row_name1,gl.voyage_code AS category, debit, credit, gl.sl_no FROM general_ledger gl  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id  "
			+ whereCondunion
			+ " AND gl.voyage_code IN ("+compCode6+") and (sg.acct_head_code like '4%') and sg.pl_groupname='ROB INC'  "
			+ " union all"
			+" SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,'MISC VOY' as sector_code,sg.pl_groupname  as row_name1,gl.voyage_code AS category, debit, credit, gl.sl_no FROM general_ledger gl  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head   "
			+		 whereCondunion
			+ "	and (sg.acct_head_code like '4%') and substring(particulars,1,5) in ('GSUGI') "
			+ ")"
			+ "select category,sector_code,row_name1,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by  row_name1, category,sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0  ORDER BY sector_code,category,row_name1 $$,    $$"
			+ "select unnest('{FRT,ADMIN,OTH INC,THC INC,ROB INC}'::text[]) $$) "
			+ "AS ct (category varchar,sectorcode varchar,"+value+" numeric,"+value1+" numeric,"+value2+" numeric,"+value3+" numeric,"+value4+" numeric)";			
			
			
			
			
			
			
			}
			
			System.out.println("Voyagewise completion income : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLincvoywise11(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE (extract(year from gl.ledger_dt) in ("+compCode2+") AND ";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE extract(month from gl.ledger_dt)=("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE (extract(year from gl.ledger_dt)) in ("+compCode2+") AND extract(month from gl.ledger_dt) in ("+compCode5+")  AND ";
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE  TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") ";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE TO_CHAR(avt.completion_date::timestamp, 'MM') <  ("+compCode5+") ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") AND TO_CHAR(avt.completion_date::timestamp, 'MM') <  ("+compCode5+") ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
		
			
			
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
						
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			if(compCode6.equalsIgnoreCase("''")){
				if(!compCode2.equalsIgnoreCase("''") && compCode5.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						""
								+ "with vye as( "
								+ "select  distinct voyage_no as voyage   from pl_completed_voyages pcv1 where pcv1.sector_id in( "
								+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+"))))) "
								+ "select string_agg(voyage,',') as voyage from vye", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				}
				
				if(!compCode5.equalsIgnoreCase("''") && compCode2.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							""
									+ "with vye as( "
									+ "select  distinct voyage_no as voyage   from pl_completed_voyages pcv1 where pcv1.sector_id in( "
									+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where ( month in("+compCode5+"))))) "
									+ "select string_agg(voyage,',') as voyage from vye", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
				
				
				
				if(!compCode2.equalsIgnoreCase("''") && !compCode5.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							""
									+ "with vye as( "
									+ "select  distinct voyage_no as voyage   from pl_completed_voyages pcv1 where pcv1.sector_id in( "
									+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+") and month in("+compCode5+"))))) "
									+ "select string_agg(voyage,',') as voyage from vye", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
			}
			String value="FRT";
			String value1="ADMIN";
			String value2="OTHINC";
			String value3="THCINC";
			String value4="ROBINC";
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			
			
			
			sDynamicQuery=
	
			
			""
			+ "SELECT * FROM crosstab(  $$select gl.voyage_code,gl.sector_code as sectorcode,plvssgn.pl_groupname, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value from general_ledger gl "
			+ "inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
			+ whereCond
			+ "(plvssgn.acct_head_code like '4%') "
			+ "and gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt "
			+ whereCond1
			+ "order by voyage_no ) "
			+ "union all"
			+ "select gl.voyage_code,gl.sector_code as sectorcode,plvssgn.pl_groupname, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value from general_ledger gl "
			+ "inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
			+ whereCond
			+ "(plvssgn.acct_head_code like '4%') "
			+ "and gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt "
			+ whereCond1
			+ "order by voyage_no ) and substring(particulars,1,5) in ('GSUGI') "
			+ "group by  plvssgn.pl_groupname, gl.voyage_code,gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
			+ "order by  gl.sector_code,gl.voyage_code,plvssgn.pl_groupname $$ "
			+ ",   $$select unnest('{FRT,ADMIN,OTH INC,THC INC,ROBINC}'::text[]) $$) "
			+ "AS ct (category varchar,sectorcode varchar,"+value+" numeric,"+value1+" numeric,"+value2+" numeric,"+value3+" numeric,"+value4+" numeric)";	
			
			
			}
			
			System.out.println("Voyage wise completion income second sheet : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLinctotsec(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			//headerList.add(port);
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")        ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			
			if(compCode1.equalsIgnoreCase("")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				
				
			}
			//String headers = (String.join(" numeric, ", headerList));
			
			//for(int i=0;i<headerList1.length;i++){
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=""
				+ "with a as(SELECT sector_code AS category, "
				+ "(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
				+ "FROM general_ledger gl "
				//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head  
				+ " inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ whereCond
				+ " "
				+ " AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'             AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')          "
				+ whereCond1
				+ " )      "
				+ " AND sector_code IN ("+compCode1+") "
				+ " and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%') "
				+ " GROUP BY sector_code  HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER by sector_code)"
				+ " select * from a where category IN ("+compCode1+")";
				
				
				
				
		//	}
			
			System.out.println("Sector wise income total : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLinctotectorcompsec(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			//headerList.add(port);
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.month in ("+compCode5+") and  extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month in ("+compCode5+")  and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			
			if(compCode1.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				
				
			}
			//String headers = (String.join(" numeric, ", headerList));
			
			//for(int i=0;i<headerList1.length;i++){
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=
				" with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no FROM general_ledger gl "
				+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
				+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
				+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
				+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
				+ whereCond
				+ " AND sg.pl_groupname !='ROB INC'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%')  "
				+ " union"
				+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
				+ " FROM general_ledger gl "
				+ "  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
				+ " inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
				+ " inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
				+  whereCond1
				+ " AND sg.pl_groupname='ROB INC'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%')"
				+ " union "
				+  " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname as row_name1, 'MISC_VOY' AS category, debit, credit, gl.sl_no FROM general_ledger gl "
				+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
				+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
				+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
				+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
				+ whereCond
				+ " AND sg.pl_groupname !='ROB INC'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%') and particulars like '%SUGI%'"
				+ " union"
				+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code, sg.pl_groupname as row_name1,'MISC_VOY' AS category, debit, credit, gl.sl_no "
				+ " FROM general_ledger gl "
				+ "  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
				+ " inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
				+ " inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
				+  whereCond1
				+ " AND sg.pl_groupname='ROB INC'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%') and particulars like '%SUGI%'"
				+ ")"
				+ "select '' as row_name,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0";

				
			/*	+ "with a as(SELECT sector_code AS category, "
				+ "(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
				+ "FROM general_ledger gl LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head  inner JOIN "
				+ "profit_loss_vsl_servise_gfs_group_names sg ON sg.acct_head_code = gl.account_head  inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
				+ whereCond
				+ ""
				+ " AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'             AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')          "
				+ whereCond1
				+ " )      "
				+ " AND sector_code IN ("+compCode1+") "
				+ " and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%') "
				+ " GROUP BY sector_code  HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER by sector_code)"
				+ " select * from a where category IN ("+compCode1+")";*/
		//	}
			
			System.out.println("Sector wise completion income tot : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLincvoytot(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			//headerList.add(port);
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")        ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			//String headers = (String.join(" numeric, ", headerList));
			
			//for(int i=0;i<headerList1.length;i++){
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=	
				""
				+ "with a as( "
				+ "SELECT "
				+ "voyage_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
				+ "FROM general_ledger gl "
				//+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ " inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ whereCond 
				+ "  "
				+ "AND particulars NOT IN (         SELECT DISTINCT particulars "
				+ "FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' "
				+ "AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         ) "
				+ whereCond1
				+ "AND voyage_code IN ("+compCode6+") and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%') "
				+ "	GROUP BY voyage_code "
				+ "	HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
				+ "	ORDER BY voyage_code) "
				+ "	select * from a where category IN ("+compCode6+" )";
				
				
				
				
		//	}
			
			System.out.println("Voyagewise income tot : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLincvoytotwise(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			//headerList.add(port);
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			//jdbcTemplate.execute(weekdate);
			
			
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage v INNER JOIN actual_voyage_time avt on avt.voyage_no =v.voyage_id", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			//String headers = (String.join(" numeric, ", headerList));
			
			//for(int i=0;i<headerList1.length;i++){
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=	
				""
				+ "with a as( "
				+ "SELECT "
				+ "voyage_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
				+ "FROM general_ledger gl "
				//+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head INNER JOIN actual_voyage_time avt on avt.voyage_no =gl.voyage_code "
				+ whereCond 
				+ " TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND particulars NOT IN (         SELECT DISTINCT particulars "
				+ "FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' "
				+ "AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         ) "
				+ whereCond1
				+ "AND voyage_code IN ("+compCode6+") and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%') "
				+ "	GROUP BY voyage_code "
				+ "	HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
				+ "	ORDER BY voyage_code) "
				+ "	select * from a where category IN ("+compCode6+" )";
				
				
				
				
		//	}
			
			System.out.println(sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	@Override
	public List <Map<String,Object>>  getReportPLexpvoy(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
		
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
					String compCode61 = "";
					if (companyCodes61.length > 1) {
						for (int i = 0; i < companyCodes61.length; i++) {
							if (compCode61 == "") {
								compCode61 = "'" + companyCodes61[i] + "'";
							} else {
								compCode61 += "," + "'" + companyCodes61[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes61.length; i++) {
							compCode61 = "'" + companyCodes61[i] + "'";
						}
					}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
			
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=""
					+ "SELECT * FROM crosstab( "
					+ " "
					+ "$$"
					+ "SELECT sg.pl_groupname as row_name1,            voyage_code AS category,            (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value      FROM general_ledger gl     "
					//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
					+ " inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
					+ whereCond
					+ " "
					+ " "
					+ " "
					+ " AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
					+ whereCond1
					+ " )       "
					+ ""
					+ "AND voyage_code IN ("+compCode6+") and (sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '8%' or sg.acct_head_code like '8%') GROUP BY voyage_code, sg.pl_groupname     HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER BY sg.pl_groupname, voyage_code "
					+ " "
					+ "$$,   $$"
					+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])"
					+ " "
					+ "$$) "
					+ " "
					+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			
			
			
			
			
			}
			
			System.out.println("Voyagewise expense : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexpvoyadminwise(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
					String compCode61 = "";
					if (companyCodes61.length > 1) {
						for (int i = 0; i < companyCodes61.length; i++) {
							if (compCode61 == "") {
								compCode61 = "'" + companyCodes61[i] + "'";
							} else {
								compCode61 += "," + "'" + companyCodes61[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes61.length; i++) {
							compCode61 = "'" + companyCodes61[i] + "'";
						}
					}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
			
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=""
					+ "SELECT * FROM crosstab( "
					+ " "
					+ "$$"
					+ "SELECT sg.pl_groupname as row_name1,            voyage_code AS category,            (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value      FROM general_ledger gl     "
					//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
					+ " inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
					+ whereCond
					+ " "
					+ " "
					+ "  "
					+ " AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
					+ whereCond1
					+ " )       "
					+ ""
					+ " AND voyage_code IN ("+compCode6+") and (sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%') and  sg.pl_groupname in ('ADMIN') GROUP BY voyage_code, sg.pl_groupname     HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER BY sg.pl_groupname, voyage_code "
					+ " "
					+ "$$,   $$"
					+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])"
					+ " "
					+ "$$) "
					+ " "
					+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			
			
			
			
			
			}
			
			System.out.println("Voyagewise adminexpense : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexpvoywise(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
		/*	String companyCodes7[] = objBalanceSheetBean.getWeek().split(",");
			String compCode7 = "";
			if (companyCodes7.length > 1) {
				for (int i = 0; i < companyCodes7.length; i++) {
					if (compCode7 == "") {
						compCode7 = "'" + companyCodes7[i] + "'";
					} else {
						compCode7+= "," + "'" + companyCodes7[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes7.length; i++) {
					compCode7 = "'" + companyCodes7[i] + "'";
				}
			}
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}*/
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
			
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage v INNER JOIN actual_voyage_time avt on avt.voyage_no =v.voyage_id", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=""
					+ "SELECT * FROM crosstab( "
					+ " "
					+ "$$"
					+ "SELECT sg.pl_groupname as row_name1,            voyage_code AS category,            (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value      FROM general_ledger gl     "
					//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
					+ " inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head INNER JOIN actual_voyage_time avt on avt.voyage_no =gl.voyage_code "
					+ whereCond
					+ " "
					+ " "
					+ "TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')        "
					+ " AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
					+ whereCond1
					+ " )       "
					+ ""
					+ "AND voyage_code IN ("+compCode6+") and (sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '8%' or sg.acct_head_code like '8%') and sg.pl_groupname not in ('ADMIN') GROUP BY voyage_code, sg.pl_groupname     HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER BY sg.pl_groupname, voyage_code "
					+ " "
					+ "$$,   $$"
					+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])"
					+ " "
					+ "$$) "
					+ " "
					+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			
			
			
			
			
			}
			
			System.out.println(sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	@Override
	public List <Map<String,Object>>  getReportPLexpvoywise1(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")        ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.month in ("+compCode5+") and  extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month in ("+compCode5+")  and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")        ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
			
			
			/*if(compCode6.equalsIgnoreCase("''")){
				if(!compCode2.equalsIgnoreCase("''") && compCode5.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						""
								+ "with vye as( "
								+ "select  distinct voyage_no as voyage   from pl_completed_voyages pcv1 where pcv1.sector_id in( "
								+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+"))))) "
								+ "select string_agg(voyage,',') as voyage from vye", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				}
				
				if(!compCode5.equalsIgnoreCase("''") && compCode2.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							""
									+ "with vye as( "
									+ "select  distinct voyage_no as voyage   from pl_completed_voyages pcv1 where pcv1.sector_id in( "
									+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where ( month in("+compCode5+"))))) "
									+ "select string_agg(voyage,',') as voyage from vye", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
				
				
				
				if(!compCode2.equalsIgnoreCase("''") && !compCode5.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							""
									+ "with vye as( "
									+ "select  distinct voyage_no as voyage   from pl_completed_voyages pcv1 where pcv1.sector_id in( "
									+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+") and month in("+compCode5+"))))) "
									+ "select string_agg(voyage,',') as voyage from vye", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
			}*/
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage v", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			
			String value="AGF";
			String value1="BUNKER";
			String value2="CHIRE";
			String value3="INSURANCE";
			String value4="JVSHARE";
			String value5="OTHEXP";
			String value6="PDUES";
			String value7="SLOT";
			String value8="THCEXP";
			String value9="ADMIN";
			String value10="ROBEXP";
			
			sDynamicQuery=
			""
			+ "SELECT * FROM crosstab(    $$with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,sgm.sector_group_name as sector_code,sg.pl_groupname  as row_name1,gl.voyage_code AS category, debit, credit, gl.sl_no FROM general_ledger gl  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id  "
			+ whereCond
			+ " AND gl.voyage_code IN ("+compCode6+") and (sg.acct_head_code like '5%') and sg.pl_groupname!='ROB EXP'  union all"
			+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,sgm.sector_group_name as sector_code,sg.pl_groupname  as row_name1,gl.voyage_code AS category, debit, credit, gl.sl_no FROM general_ledger gl  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id  "
			+ whereCond1
			+ " AND gl.voyage_code IN ("+compCode6+") and (sg.acct_head_code like '5%') and sg.pl_groupname='ROB EXP'  "
			+ "  )"
			+ "select category,sector_code,row_name1,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by  row_name1, category,sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0  ORDER BY sector_code,category,row_name1 $$,"
			+ " $$ select unnest('{AGF,BUNKER,CHIRE,INSURANCE,JV SHARE,OTH EXP,PDUES,SLOT,THC EXP,ADMIN,ROB EXP}'::text[]) $$) "
			+ "AS ct (category varchar,sectorcode varchar,"+value+" numeric,"+value1+" numeric,"+value2+" numeric,"+value3+" numeric,"+value4+" numeric,"+value5+" numeric,"+value6+" numeric,"+value7+" numeric,"+value8+" numeric,"+value9+" numeric,"+value10+" numeric)";
			
		/*	+ "SELECT * FROM crosstab(  $$SELECT distinct voyage_code AS category,pl.sector_id as sectorcode, "
			+ "sg.subgroup_acct_name as row_name1, "
			+ "(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
			+ "FROM general_ledger gl     LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
			+ "inner JOIN profit_loss_vsl_servise_gfs_group_names sg ON sg.acct_head_code = gl.account_head INNER JOIN actual_voyage_time avt on avt.voyage_no =gl.voyage_code inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
			+ "INNER JOIN voyage v ON v.voyage_id = gl.voyage_code INNER JOIN sector_master s ON s.sector_code = v.sector_id "
			+  whereCond
			+ " "
			+ "AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' "
			+ "AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')          )   "
            + "and (sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%')    "
			+ "AND voyage_code IN ("+compCode6+") and (sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%')     GROUP BY voyage_code,pl.spl_groupnameup_acct_name "
			+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER BY pl.sector_id,voyage_code,sg.subgroup_acct_name "
			+ "$$,   $$"
			+ "select unnest('{AGF,BUNKER,CHIRE,INSURANCE,JV SHARE,OTH EXP,PDUES,SLOT,THC EXP,ADMIN}'::text[]) $$) "
			+ "AS ct (category varchar,sectorcode varchar,"+value+" numeric,"+value1+" numeric,"+value2+" numeric,"+value3+" numeric,"+value4+" numeric,"+value5+" numeric,"+value6+" numeric,"+value7+" numeric,"+value8+" numeric,"+value9+" numeric)";*/
	
			
			
			
			
			}
			
			System.out.println("Voyage wise completion expense : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (Exception e) {
e.printStackTrace();
		}
		return splPLList;
	}
	
	@Override
	public List <Map<String,Object>>  getReportPLexpvoywise11(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE (extract(year from gl.ledger_dt)) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+") AND ";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE extract(month from gl.ledger_dt)=("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE (extract(year from gl.ledger_dt)) in ("+compCode2+") AND extract(month from gl.ledger_dt)=("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")  AND ";
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE  TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") ";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE TO_CHAR(avt.completion_date::timestamp, 'MM') <  ("+compCode5+") ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") AND TO_CHAR(avt.completion_date::timestamp, 'MM') <  ("+compCode5+") ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
			
			
			if(compCode6.equalsIgnoreCase("''")){
				if(!compCode2.equalsIgnoreCase("''") && compCode5.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						""
								+ "with vye as( "
								+ "select  distinct voyage_no as voyage   from pl_completed_voyages pcv1 where pcv1.sector_id in( "
								+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+"))))) "
								+ "select string_agg(voyage,',') as voyage from vye", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				}
				
				if(!compCode5.equalsIgnoreCase("''") && compCode2.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							""
									+ "with vye as( "
									+ "select  distinct voyage_no as voyage   from pl_completed_voyages pcv1 where pcv1.sector_id in( "
									+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where ( month in("+compCode5+"))))) "
									+ "select string_agg(voyage,',') as voyage from vye", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
				
				
				
				if(!compCode2.equalsIgnoreCase("''") && !compCode5.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							""
									+ "with vye as( "
									+ "select  distinct voyage_no as voyage   from pl_completed_voyages pcv1 where pcv1.sector_id in( "
									+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+") and month in("+compCode5+"))))) "
									+ "select string_agg(voyage,',') as voyage from vye", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			
			String value="AGF";
			String value1="BUNKER";
			String value2="CHIRE";
			String value3="INSURANCE";
			String value4="JVSHARE";
			String value5="OTHEXP";
			String value6="PDUES";
			String value7="SLOT";
			String value8="THCEXP";
			String value9="ADMIN";
			String value10="FRT";
			String value12="OTHINC";
			String value13="THCINC";
			String value14="ROBEXP";
			String value15="ROBINC";
			sDynamicQuery=
			""
			+ "SELECT * FROM crosstab(  $$select gl.voyage_code,gl.sector_code as sectorcode,plvssgn.pl_groupname, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value from general_ledger gl "
			+ "inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
			+ whereCond
			+ " (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '5%') and gl.voyage_code  in(select distinct voyage_no from pl_completed_voyages pcv where to_date(LPAD(month::text,2,'0')||'/'||year,'mm/yyyy')<to_date("+compCode5+"||'/'||"+compCode2+",'mm/yyyy') order by voyage_no) and gl.voyage_code not in(select distinct voyage_id from voyage where sector_id in(select distinct sector_CODE from sector_MASTER where sector_CODE='INDEFINITE')) group by plvssgn.pl_groupname,gl.voyage_code,gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0  "
			+ " union all "
			+ "select gl.voyage_code,gl.sector_code as sectorcode,plvssgn.pl_groupname, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value from general_ledger gl "
			+ "inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
			+ whereCond
			+ " (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '5%') and gl.voyage_code  in(select distinct voyage_no from pl_completed_voyages pcv where to_date(LPAD(month::text,2,'0')||'/'||year,'mm/yyyy')<to_date("+compCode5+"||'/'||"+compCode2+",'mm/yyyy') order by voyage_no) and gl.particulars like '%SUGI%' and gl.voyage_code not in(select distinct voyage_id from voyage where sector_id in(select distinct sector_CODE from sector_MASTER where sector_CODE='INDEFINITE'))"
			+ " group by  plvssgn.pl_groupname, gl.voyage_code,gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  sectorcode,voyage_code,pl_groupname $$ "
			+ ",   $$select unnest('{FRT,OTH INC,THC INC,AGF,BUNKER,CHIRE,INSURANCE,JV SHARE,OTH EXP,PDUES,SLOT,THC EXP,ROBEXP,ROBINC}'::text[]) $$) "
			+ "AS ct (category varchar,sectorcode varchar,"+value10+" numeric,"+value12+" numeric,"+value13+" numeric,"+value+" numeric,"+value1+" numeric,"+value2+" numeric,"+value3+" numeric,"+value4+" numeric,"+value5+" numeric,"+value6+" numeric,"+value7+" numeric,"+value8+" numeric,"+value14+" numeric,"+value15+" numeric)";
			
			
			
			}
			
			System.out.println("Voyage wise completion expense second sheet : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexpvoywise3(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="extract(year from gl.ledger_dt) in ("+compCode2+") and pl.year in ("+compCode2+") ";
				
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="extract(month from gl.ledger_dt) <("+compCode5+") and pl.month <("+compCode5+")  ";
				
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="extract(year from gl.ledger_dt) in ("+compCode2+") AND extract(month from gl.ledger_dt) <("+compCode5+") and pl.year in ("+compCode2+")  and pl.month <("+compCode5+")   ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
			
			
			if(compCode6.equalsIgnoreCase("''")){
				if(!compCode2.equalsIgnoreCase("''") && compCode5.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						""
								+ "with vye as( "
								+ "select  distinct voyage_no as voyage   from pl_completed_voyages pcv1 where pcv1.sector_id in( "
								+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+"))))) "
								+ "select string_agg(voyage,',') as voyage from vye", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				}
				
				if(!compCode5.equalsIgnoreCase("''") && compCode2.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							""
									+ "with vye as( "
									+ "select  distinct voyage_no as voyage   from pl_completed_voyages pcv1 where pcv1.sector_id in( "
									+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where ( month in("+compCode5+"))))) "
									+ "select string_agg(voyage,',') as voyage from vye", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
				
				
				
				if(!compCode2.equalsIgnoreCase("''") && !compCode5.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							""
									+ "with vye as( "
									+ "select  distinct voyage_no as voyage   from pl_completed_voyages pcv1 where pcv1.sector_id in( "
									+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+") and month in("+compCode5+"))))) "
									+ "select string_agg(voyage,',') as voyage from vye", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			
			String value="AGF";
			String value1="BUNKER";
			String value2="CHIRE";
			String value3="INSURANCE";
			String value4="JVSHARE";
			String value5="OTHEXP";
			String value6="PDUES";
			String value7="SLOT";
			String value8="THCEXP";
			String value9="ADMIN";
			String value10="ROBEXP";
			sDynamicQuery=
		
			
			
			""
			+ "with a as(SELECT * FROM crosstab(  $$SELECT distinct voyage_code AS category,pl.sector_id as sectorcode, sg.pl_groupname as row_name1,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value FROM general_ledger gl "
			//+ "LEFT outer JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
			+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ "LEFT outer join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
			+ "LEFT outer JOIN voyage v ON v.voyage_id = gl.voyage_code "
			+ "LEFT outer JOIN sector_master s ON s.sector_code = v.sector_id "
			+ "where null_or_empty(gl.voyage_code)=false and "
			+ whereCond
			+ "AND  TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger  WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')  ) AND voyage_code not IN (select distinct voyage_no  from pl_completed_voyages pcv where voyage_no in("+compCode6+")) and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%' or sg.acct_head_code like '5%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%')    GROUP BY voyage_code,pl.sector_id,sg.pl_groupname HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER BY pl.sector_id,voyage_code,sg.pl_groupname $$,   $$select unnest('{FRT,ADMIN,OTH INC,THC INC,AGF,BUNKER,CHIRE,INSURANCE,JV SHARE,OTH EXP,PDUES,SLOT,THC EXP,ROBEXP,ROBINC}'::text[]) $$) AS ct (category varchar,sectorcode varchar,FRT numeric,ADMININ numeric,OTHINC numeric,THCINC numeric,AGF numeric,BUNKER numeric,CHIRE numeric,INSURANCE numeric,JVSHARE numeric,OTHEXP numeric,PDUES numeric,SLOT numeric,THCEXP numeric,ROBEXP numeric,ROBINC numeric)) select sum(frt) as frt,sum(adminin) as adminin,sum(othinc) as othinc,sum(thcinc) as thcinc,sum(agf) as agf,sum(bunker) as bunker,sum(chire) as chire,sum(insurance) as insurance,sum(jvshare) as jvshare,sum(othexp) as othexp,sum(pdues) as pdues,sum(slot) as slot,sum(thcexp) as thcexp,sum(ROBEXP) as ROBEXP,sum(ROBINC) as ROBINC from a";
			
			
			
			}
			
			System.out.println("Prior Period Voyagewise completion first sheet: "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexpvoywise4(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			String whereCond2="";
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") AND ";
				
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.month <(select min(month) from pl_completed_voyages where year='2023' and month in("+compCode5+")) AND ";
				
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") AND pl.month in <(select min(month) from pl_completed_voyages where year='2023' and month in("+compCode5+")) AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond2="WHERE EXTRACT(year from gl.ledger_dt) in ("+compCode2+") AND  ";
				
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond2="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND  ";
				
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond2="WHERE EXTRACT(year from gl.ledger_dt) in ("+compCode2+") and EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
			
			
			
			
			
			
			if(compCode6.equalsIgnoreCase("''")){
				if(!compCode2.equalsIgnoreCase("''") && compCode5.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select distinct string_agg(voyage_no,',') as voyage   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+")))", String.class);

				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				}
				
				if(!compCode5.equalsIgnoreCase("''") && compCode2.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select distinct string_agg(voyage_no,',') as voyage   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (month in("+compCode5+")))", String.class);

					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
				
				
				
				if(!compCode2.equalsIgnoreCase("''") && !compCode5.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select distinct string_agg(voyage_no,',') as voyage   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+") and month in("+compCode5+")))", String.class);

					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			
			String value="AGF";
			String value1="BUNKER";
			String value2="CHIRE";
			String value3="INSURANCE";
			String value4="JVSHARE";
			String value5="OTHEXP";
			String value6="PDUES";
			String value7="SLOT";
			String value8="THCEXP";
			String value9="ADMIN";
			
			sDynamicQuery= "select coalesce((-sum(coalesce(debit,0))-sum(coalesce(credit,0))),0) as adminexpenses from general_ledger gl "
			+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ whereCond2
			+ " TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')  AND particulars NOT IN ( SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"'))   and sub_group_code like any(array['6%']) and account_head in(select distinct acct_head_code  from account_head_master plvssgn pl_groupnamet_name='ADMIN')";
			
			}
			
			System.out.println("Voyagewise completion adminexpense : "+sDynamicQuery);

					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	@Override
	public List <Map<String,Object>>  getReportPLexpvoywise41(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			String whereCond2="";
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") AND ";
				
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.month <(select min(month) from pl_completed_voyages where year='2023' and month in("+compCode5+")) AND ";
				
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") AND pl.month in <(select min(month) from pl_completed_voyages where year='2023' and month in("+compCode5+")) AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond2="WHERE EXTRACT(year from gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")        ";
				
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond2="WHERE EXTRACT(month from gl.ledger_dt) < ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")        ";
				
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond2="WHERE EXTRACT(year from gl.ledger_dt) in ("+compCode2+") and EXTRACT(month from gl.ledger_dt) < ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
			
			
			if(compCode6.equalsIgnoreCase("''")){
				if(!compCode2.equalsIgnoreCase("''") && compCode5.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select distinct string_agg(voyage_no,',') as voyage   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+")))", String.class);

				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				}
				
				if(!compCode5.equalsIgnoreCase("''") && compCode2.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select distinct string_agg(voyage_no,',') as voyage   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (month in("+compCode5+")))", String.class);

					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
				
				
				
				if(!compCode2.equalsIgnoreCase("''") && !compCode5.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select distinct string_agg(voyage_no,',') as voyage   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+") and month in("+compCode5+")))", String.class);

					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			
			String value="AGF";
			String value1="BUNKER";
			String value2="CHIRE";
			String value3="INSURANCE";
			String value4="JVSHARE";
			String value5="OTHEXP";
			String value6="PDUES";
			String value7="SLOT";
			String value8="THCEXP";
			String value9="ADMIN";
			
			sDynamicQuery= "select coalesce((-sum(coalesce(debit,0))-sum(coalesce(credit,0))),0) as adminexpenses from general_ledger gl "
			+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ whereCond2
			+ " AND particulars NOT IN ( SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"'))   and sub_group_code like any(array['6%']) and account_head in(select distinct acct_head_code  from account_head_master plvssgn where pl_groupname='ADMIN')";
			
			}
			
			System.out.println("Voyage wise completion adminexpenses second sheet: "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexpvoywise42(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			String whereCond2="";
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") AND ";
				
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.month <(select min(month) from pl_completed_voyages where year='2023' and month in("+compCode5+")) AND ";
				
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") AND pl.month in <(select min(month) from pl_completed_voyages where year='2023' and month in("+compCode5+")) AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond2="WHERE EXTRACT(year from gl.ledger_dt) in ("+compCode2+") AND  TRIM(gl.company_code) IN ("+compCode61+")       ";
				
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond2="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")         ";
				
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond2="WHERE EXTRACT(year from gl.ledger_dt) in ("+compCode2+") and EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND pl.week in ("+compCode+") AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
			
			
			if(compCode6.equalsIgnoreCase("''")){
				if(!compCode2.equalsIgnoreCase("''") && compCode5.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select distinct string_agg(voyage_no,',') as voyage   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+")))", String.class);

				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				}
				
				if(!compCode5.equalsIgnoreCase("''") && compCode2.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select distinct string_agg(voyage_no,',') as voyage   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (month in("+compCode5+")))", String.class);

					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
				
				
				
				if(!compCode2.equalsIgnoreCase("''") && !compCode5.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select distinct string_agg(voyage_no,',') as voyage   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where (year in ("+compCode2+") and month in("+compCode5+")))", String.class);

					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes11[i] + "'";
							} else {
								compCode6+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					}
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			
			String value="AGF";
			String value1="BUNKER";
			String value2="CHIRE";
			String value3="INSURANCE";
			String value4="JVSHARE";
			String value5="OTHEXP";
			String value6="PDUES";
			String value7="SLOT";
			String value8="THCEXP";
			String value9="ADMIN";
			
			sDynamicQuery=
			""
			+ "with ad as( "
			+ "select distinct acct_head_code, acct_head_name,particulars,sl_no,debit, credit  from general_ledger gl "
			+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ whereCond2
			+ " AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')) "
			+ "and sub_group_code like any(array['6%','7%','8%']) and "
			+ "account_head in(select distinct acct_head_code  from account_head_master plvssgn where plvssgn.pl_groupname='ADMIN') "
			+ ") "
			+ "select acct_head_code, acct_head_name as acctname, coalesce((sum(coalesce(debit,0))-sum(coalesce(credit,0))),0) as adminexpenses from ad group by acct_head_code, acct_head_name order by acct_head_code, acct_head_name";
			
			}
			
			System.out.println("Admin expense breakup sheet : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	
	
	
	
	
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexpvoycompadminwise(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
		/*	String companyCodes7[] = objBalanceSheetBean.getWeek().split(",");
			String compCode7 = "";
			if (companyCodes7.length > 1) {
				for (int i = 0; i < companyCodes7.length; i++) {
					if (compCode7 == "") {
						compCode7 = "'" + companyCodes7[i] + "'";
					} else {
						compCode7+= "," + "'" + companyCodes7[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes7.length; i++) {
					compCode7 = "'" + companyCodes7[i] + "'";
				}
			}
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}*/
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
			
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage v INNER JOIN actual_voyage_time avt on avt.voyage_no =v.voyage_id", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			for(int i=0;i<headerList1.length;i++){
				if (str == "") {
					str = '"' + headerList1[i].toString() +'"'+" numeric";
				} else {
					str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
				}
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
			sDynamicQuery=""
					+ "SELECT * FROM crosstab( "
					+ " "
					+ "$$"
					+ "SELECT sg.pl_groupname as row_name1,            voyage_code AS category,            (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value      FROM general_ledger gl     "
					//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
					+ " inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head INNER JOIN actual_voyage_time avt on avt.voyage_no =gl.voyage_code "
					+ whereCond
					+ " "
					+ " "
					+ "TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')        "
					+ " AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
					+ whereCond1
					+ " )       "
					+ ""
					+ "AND voyage_code IN ("+compCode6+") and (sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%') and sg.pl_groupname in ('ADMIN') GROUP BY voyage_code, sg.pl_groupname     HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER BY sg.pl_groupname, voyage_code "
					+ " "
					+ "$$,   $$"
					+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])"
					+ " "
					+ "$$) "
					+ " "
					+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
			
			
			
			
			
			
			
			
			
			
			}
			
			System.out.println(sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	@Override
	public List <Map<String,Object>>  getReportPLexptotsec(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			//headerList.add(port);
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			//String str = "";
			String whereCond = "";
		
			
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode1.equalsIgnoreCase("")){
				
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				
				
			}
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=
				
			
				
				""
				+ "with a as(SELECT sector_code AS category, "
				+ "(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
				+ "FROM general_ledger gl "
				//+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head  "
				+ "inner JOIN "
				+ "account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ whereCond
				+ "  "
				+ " AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'             AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')          "
				+ whereCond1
				+ " )      "
				+ " AND sector_code IN ("+compCode1+") and sg.pl_groupname not in ('ADMIN')"
				+ " and (sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '8%') and sg.pl_groupname not in ('ADMIN')  " 
				+ " GROUP BY sector_code  HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER by sector_code)"
				+ " select * from a where category IN ("+compCode1+")";
			//}
			
			System.out.println("Sector wise expense total : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexptotectorcompsec(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			//headerList.add(port);
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			//String str = "";
			String whereCond = "";
		
			
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")        ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.month in ("+compCode5+") and  extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month in ("+compCode5+")  and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")        ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode1.equalsIgnoreCase("''")){
				
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				
				
			}
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=
				" with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no FROM general_ledger gl "
				+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
				+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
				+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
				+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
				+ whereCond
				+ " AND sg.pl_groupname !='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%') "
				+ " union"
				+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
				+ " FROM general_ledger gl "
				+ "  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
				+ " inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
				+ " inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
				+  whereCond1
				+ " AND sg.pl_groupname='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%')"
				+ " union all"
				+ "SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, 'MISC_VOY' AS category, debit, credit, gl.sl_no FROM general_ledger gl "
						+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
						+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
						+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
						+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
						+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
						+ whereCond
						+ " AND sg.pl_groupname !='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%') and particulars like '%SUGI%' "
						+ " union all"
						+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, 'MISC_VOY' AS category, debit, credit, gl.sl_no "
						+ " FROM general_ledger gl "
						+ "  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
						+ " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
						+ " inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
						+ " inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
						+  whereCond1
						+ " AND sg.pl_groupname='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%') and particulars like '%SUGI%' "
				+ " )"
				+ "select '' as row_name,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 ";
			
			System.out.println("Sector wise completion expense tot : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexpvoytot(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			//headerList.add(port);
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			//String str = "";
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=
				""
				+ "with a as(SELECT voyage_code AS category,            "
				+ "(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value      FROM general_ledger gl     "
				//+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head  "
				+ " inner JOIN account_head_master sg ON sg.acct_head_code = "
				+ "gl.account_head "
				+ whereCond
				+ " "
				+ "AND particulars NOT IN"
				+ " (         SELECT DISTINCT particulars         FROM general_ledger         "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            "
				+ "AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')          "
				+ whereCond1
				+ ")        "
				+ "AND voyage_code IN ("+compCode6+") "
				+ "and (sg.acct_head_code like '5%' or sg.acct_head_code like '6%'  or "
				+ "sg.acct_head_code like '8%'  or sg.acct_head_code like '9%') and sg.pl_groupname not in ('ADMIN')  "
				+ "GROUP BY voyage_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0    "
				+ " ORDER by voyage_code) select * from a where category IN ("+compCode6+")";
			
			System.out.println("Voyagewise expense tot : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLexpvoytotwise(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			//headerList.add(port);
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			
			
			/*if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}*/
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			//String str = "";
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage v INNER JOIN actual_voyage_time avt on avt.voyage_no =v.voyage_id", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=
				""
				+ "with a as( "
				+ "SELECT voyage_code AS category,            (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value      FROM general_ledger gl     "
				//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ "					   inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ "					   INNER JOIN actual_voyage_time avt on avt.voyage_no =gl.voyage_code "
				+ whereCond  
				+ " TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "					   AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger "
				+ "						WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' "
				+ "						AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')      "
				+ whereCond1
				+ "    ) "
				+ "AND voyage_code IN ("+compCode6+") "
				+ "and (sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%') "
				+ "					   and  sg.pl_groupname not in ('ADMIN') GROUP BY voyage_code "
				+ "					   HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
				+ "					   ORDER BY  voyage_code) "
				+ "	select * from a where category IN ("+compCode6+")";
			
			System.out.println(sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLincexptotsec(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			//headerList.add(port);
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode1.equalsIgnoreCase("")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				
				
			}
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=
				
						
						/*""
								+ "with a as(SELECT sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS "
								+ "value FROM general_ledger gl LEFT JOIN account_head_master ah ON ah.acct_head_code = "
								+ "gl.account_head INNER JOIN sub_group_acct_master sg ON sg.sub_group_acct_code = "
								+ "gl.sub_group_code  "
								+ whereCond
								+ "AND TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
								+ "AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger 	WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')  AND ledger_dt::date = TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')) "
								+ "AND gl.sector_code IN ("+compCode1+") and sub_group_code like '40%' or sub_group_code like '70%' GROUP BY  sector_code    HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 ORDER BY  sector_code), "
								+ "b as "
								+ "(SELECT sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS "
								+ "value FROM general_ledger gl LEFT JOIN account_head_master ah ON ah.acct_head_code = "
								+ "gl.account_head INNER JOIN sub_group_acct_master sg ON sg.sub_group_acct_code = "
								+ "gl.sub_group_code  "
								+ whereCond
								+ "AND TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
								+ "AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger 	WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')  AND ledger_dt::date = TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')) "
								+ "AND gl.sector_code IN ("+compCode1+") and sub_group_code like '50%' or sub_group_code like '60%' or sub_group_code like '80%' or sub_group_code like '90%' GROUP BY  sector_code    HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 ORDER BY  sector_code) "
								+ "select a.category,(a.value-b.value) as value from a join b on b.category=a.category where a.category IN ("+compCode1+")";*/
				
				
				""
				+ "select category,case when sum(expense)>0 and sum(income)>0 then sum(income)+sum(expense) when sum(expense)<=0 then sum(income)+sum(expense) when sum(expense)>0 then sum(income)+sum(expense) end as value from (SELECT sector_code AS category, case when sg.acct_head_code like '40%' or sg.acct_head_code like '70%' then (coalesce(sum((coalesce(credit, 0.0)) - (coalesce(debit, 0.0))), 0.0)) else 0 end AS income,case when sg.acct_head_code like '50%' or sg.acct_head_code like '60%' or sg.acct_head_code like '80%' or "
				+ "sg.acct_head_code like '90%' then (coalesce(sum((coalesce(credit, 0.0)) - (coalesce(debit, 0.0))), 0.0)) else 0 end as expense  FROM general_ledger gl     "
				//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ whereCond
				+ " AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ whereCond1          
				+ " ) "
				+ "AND sector_code IN ("+compCode1+") GROUP BY sector_code,sg.acct_head_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) "
				+ "- sum(coalesce(credit, 0.0)), 0.0)) != 0 ORDER BY sector_code) a group by category order by category";
				
				
				
				
			//}
			
			System.out.println("Sector wise income + expense total : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLincexptotectorcompsec(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		String sDynamicQueryTemp=null;
		List headerList = new ArrayList<>();
		String query = "set datestyle to DMY" ;
		jdbcTemplate.execute(query);
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
			//headerList.add(port);
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
			
			String whereCond = "";
			String whereCond1="";
			String whereCond2="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.month in ("+compCode5+") and  extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month in ("+compCode5+")  and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE (extract(year from gl.ledger_dt)) in ("+compCode2+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')  ";
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE extract(month from gl.ledger_dt) in ("+compCode5+")  and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')  ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond1="WHERE (extract(year from gl.ledger_dt)) in ("+compCode2+") AND extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')   ";
			}
			
			
			
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode1.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select distinct string_agg(replace(sector_group_name,' ', '_'),',') sector from sector_group_master", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				
				
			}
			
		/*	String str = "";
			//String headers = (String.join(" numeric, ", headerList));
			
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=
		

				""
				+ "with tot as (with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no FROM general_ledger gl inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
				+ whereCond
				+ " AND (sg.pl_groupname !='ROB INC' AND sg.pl_groupname !='ROB EXP') and gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%') "
				+ " union"
				+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
				+ " FROM general_ledger gl "
				+ "  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
				+ " inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
				+ " inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
				+  whereCond1
				+ " AND (sg.pl_groupname='ROB INC' AND sg.pl_groupname='ROB EXP')  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%') and (sg.acct_head_code like '5%')"
				+ " ) select '' as row_name1,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
				+ " "
				+ "union "
				+ " "
				+ "select  '' as row_name1,sgm.sector_group_name AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value from general_ledger gl inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
				+ whereCond1
				+ "   and   (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '5%') AND  gl.voyage_code  in(select distinct voyage_no from pl_completed_voyages pcv where to_date(LPAD(month::text,2,'0')||'/'||year,'mm/yyyy')<to_date("+compCode5+"||'/'||"+compCode2+",'mm/yyyy')order by voyage_no) group by sgm.sector_group_name HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  category) "
				+ "select row_name1,category,sum(value) as value from tot group by row_name1,category";*/
				
				
			//}
			
			sDynamicQuery="select * from vw_get_pandl_statment_grd_tot_query("+compCode61+", 'P',"+compCode2+","+compCode5+", 'I',"+compCode5+") ";

			
			 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
			
			System.out.println("Sector wise completion income and expense tot : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);
			

		} catch (Exception e) {
e.printStackTrace();
		}
		return splPLList;
	}
	
	
	@Override
	public String  getReportPLincexptotsectotsec(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		String splPLList = "";
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
		
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode1.equalsIgnoreCase("")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				
				
			}
			
			sDynamicQuery = 
			
				
				
				""
				+ "select string_agg(category,',') as voyage from (SELECT sector_code AS category FROM general_ledger gl     "
				//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head  inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
				+ whereCond
				+ " and (pl.year in("+compCode2+") or null_or_empty(pl.year)=true) or (pl.week in("+compCode+") or null_or_empty(pl.week)=true) or (pl.month in("+compCode5+") or null_or_empty(pl.month)=true) AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ whereCond1          
				+ " ) "
				+ "AND sector_code IN ("+compCode1+") GROUP BY sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) "
				+ "- sum(coalesce(credit, 0.0)), 0.0)) != 0 ORDER BY sector_code) a ";
				
				
				
				
			//}
			
			System.out.println("Sector wise sector heading : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
			//splPLList = jdbcTemplate.queryForList(sDynamicQuery);
				
				
				splPLList =jdbcTemplate.queryForObject(sDynamicQuery, new Object[] { }, String.class);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	 
	@Override
	public String  getReportPLincexptotsectotectorcompsec(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		String splPLList = "";
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		String query = "set datestyle to DMY" ;
		jdbcTemplate.execute(query);
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length >=1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
		
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(v.company_wise) IN ("+compCode61+")";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode1.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				
				
			}
			
			sDynamicQuery = 
	
			
			""
			+ "with a as(select distinct replace(sgm.sector_group_name,' ', '_') as sector_group_name from general_ledger gl inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id "
			+ " = sm.sector_group_id INNER JOIN voyage v ON v.voyage_id = gl.voyage_code "
			+ whereCond
			+ ")"
			+ " select string_agg(sector_group_name,',') as sector from a";
				
				
				
				
			//}
			
			System.out.println("Sector wise completion sector heading : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
			//splPLList = jdbcTemplate.queryForList(sDynamicQuery);
				
				
				splPLList =jdbcTemplate.queryForObject(sDynamicQuery, new Object[] { }, String.class);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	//Sector completion monthly wise second sheet cumulative start //
	
	@Override
	public String  getReportPLincexptotsectotectorcompsec_second_sheet(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		String splPLList = "";
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		String query = "set datestyle to DMY" ;
		jdbcTemplate.execute(query);
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length >=1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
		
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE extract(month from gl.ledger_dt) <= "+compCode5+" and TRIM(gl.company_code) IN ("+compCode61+")";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) <= "+compCode5+" AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode1.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select 'ADMIN'||','||string_agg(distinct sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				
				
			}
			
			sDynamicQuery = "with a as(select distinct  replace(sgm.sector_group_name ,' ', '_') sector_group_name"
			+ " from general_ledger gl inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
			+ "INNER JOIN pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
			+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
			+ "INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code "
			+ "INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
			+ "INNER JOIN voyage v ON v.voyage_id = gl.voyage_code "
			+ whereCond
			+ ")"
			+ " select 'ADMIN'||','||string_agg(distinct sector_group_name,',') as sector from a";
				
				
				
				
			//}
			
			System.out.println("Sector completion monthly wise second sheet cumulative heading : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
			//splPLList = jdbcTemplate.queryForList(sDynamicQuery);
				
				
				splPLList =jdbcTemplate.queryForObject(sDynamicQuery, new Object[] { }, String.class);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	//Sector completion monthly wise second sheet cumulative end //
	
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLincexptotsectotectorcompsecwise(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		String query = "set datestyle to DMY" ;
		jdbcTemplate.execute(query);
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length > 1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
		
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')        ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.month in ("+compCode5+") and  extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')        ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month in ("+compCode5+")  and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode1.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes11[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
				
				
			}
			
			sDynamicQuery = 
			
				
				
				""
				+ "select category as sector from (SELECT sector_code AS category FROM general_ledger gl     "
				//+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head  inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
				+ whereCond
				+ " and (pl.year in('2023') or null_or_empty(pl.year)=true) or (pl.week in("+compCode+") or null_or_empty(pl.week)=true) or (pl.month in("+compCode5+") or null_or_empty(pl.month)=true) AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ whereCond1          
				+ " ) "
				+ "AND sector_code IN ("+compCode1+") GROUP BY sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) "
				+ "- sum(coalesce(credit, 0.0)), 0.0)) != 0 "
				+ "union "
				+ "select  gl.sector_code AS category from general_ledger gl inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(year from gl.ledger_dt)=('2023') and extract(month from gl.ledger_dt)=("+compCode5+") AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ('2023') and TO_CHAR(avt.completion_date::timestamp, 'MM') <  ("+compCode5+") order by voyage_no ) group by gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  category"
				+ ") a ";
				
				
				
				
			//}
			
			System.out.println("Sector wise completion sector heading"+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
			//splPLList = jdbcTemplate.queryForList(sDynamicQuery);
				
				
				
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  getReportPLincexpvoytot(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			}/* else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			//headerList.add(port);
			

			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			//jdbcTemplate.execute(weekdate);
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")        ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
			//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			
			
			String str = "";/*"";
			//String headers = (String.join(" numeric, ", headerList));
			
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=""
				+ "with a as(SELECT voyage_code AS category, "
				+ "(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
				+ "FROM general_ledger gl     LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ "INNER JOIN sub_group_acct_master sg ON sg.sub_group_acct_code = gl.sub_group_code "
				+ whereCond
				+ "AND TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' "
				+ "AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND ledger_dt::date = TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')          ) "
				+ "AND voyage_code IN ("+compCode6+") "
				+ "and sub_group_code like '40%' or sub_group_code like '70%' "
				+ "GROUP BY voyage_code "
				+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
				+ "ORDER BY voyage_code) "
				+ ",b as( "
				+ "SELECT voyage_code AS category, "
				+ "(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
				+ "FROM general_ledger gl     LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ "INNER JOIN sub_group_acct_master sg ON sg.sub_group_acct_code = gl.sub_group_code "
				+ whereCond
				+ "AND TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' "
				+ "AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND ledger_dt::date = TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')          ) "
				+ "AND voyage_code IN ("+compCode6+") "
				+ "and sub_group_code like '50%' or sub_group_code like '60%' or sub_group_code like '80%' or sub_group_code like '90%' "
				+ "GROUP BY voyage_code "
				+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
				+ "ORDER BY voyage_code) "
				+ "select a.category,(a.value+b.value) as value from a join b on b.category=a.category where b.category IN ("+compCode6+")";*/
				
				
				
					sDynamicQuery=""
				+ "select category,case when sum(expense)>0 and sum(income)>0 then sum(income)+sum(expense) when sum(expense)<=0 then sum(income)+sum(expense) when sum(expense)>0  then sum(income)+sum(expense) end as value  from (SELECT voyage_code AS category, case when sg.acct_head_code like '40%' or sg.acct_head_code like '70%' then (coalesce(sum((coalesce(credit, 0.0)) - (coalesce(debit, 0.0))), 0.0)) else 0 end AS income,case when sg.acct_head_code like '50%' or sg.acct_head_code like '60%' or sg.acct_head_code like '80%' or "
				+ "sg.acct_head_code like '90%' then (coalesce(sum((coalesce(credit, 0.0)) - (coalesce(debit, 0.0))), 0.0)) else 0 end as expense  FROM general_ledger gl     "
				//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ whereCond
				+ " AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ whereCond1
				+ ") "
				+ "AND voyage_code IN ("+compCode6+") GROUP BY voyage_code,sg.acct_head_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) "
				+ "- sum(coalesce(credit, 0.0)), 0.0)) != 0 ORDER BY voyage_code) a group by category order by category";
			//}
			
			System.out.println("Voyagewise income+ expense tot : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public String  getReportPLincexpvoytotvoy(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		String splPLList = "";
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			}/* else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
		
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") and  (pl.year in('2023') or null_or_empty(pl.year)=true) AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") and (pl.month in("+compCode5+") or null_or_empty(pl.month)=true) AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond=" WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=" WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) and (pl.week in("+compCode+") or null_or_empty(pl.week)=true) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=" WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=" WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			
			
			String str = "";
				
				
				
					sDynamicQuery=""
				+ "select string_agg(category,',') as voyage from (SELECT voyage_code AS category FROM general_ledger gl     "
				//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code"
				+  whereCond
				+ " AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ whereCond1
				+ ") "
				+ "AND voyage_code IN ("+compCode6+") GROUP BY voyage_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) "
				+ "- sum(coalesce(credit, 0.0)), 0.0)) != 0 ORDER BY voyage_code) a ";
			//}
			
			System.out.println("Voyagewise Prior period : "+sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
			//	splPLList = jdbcTemplate.queryForList(sDynamicQuery);
				splPLList =jdbcTemplate.queryForObject(sDynamicQuery, new Object[] { }, String.class);

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	@Override
	public List <Map<String,Object>>  getReportPLincexpvoytotwise(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			}/* else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			//headerList.add(port);
			

			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage v INNER JOIN actual_voyage_time avt on avt.voyage_no =v.voyage_id", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			
			
			String str = "";/*"";
			//String headers = (String.join(" numeric, ", headerList));
			
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=""
				+ "with a as(SELECT voyage_code AS category, "
				+ "(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
				+ "FROM general_ledger gl     LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ "INNER JOIN sub_group_acct_master sg ON sg.sub_group_acct_code = gl.sub_group_code "
				+ whereCond
				+ "AND TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' "
				+ "AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND ledger_dt::date = TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')          ) "
				+ "AND voyage_code IN ("+compCode6+") "
				+ "and sub_group_code like '40%' or sub_group_code like '70%' "
				+ "GROUP BY voyage_code "
				+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
				+ "ORDER BY voyage_code) "
				+ ",b as( "
				+ "SELECT voyage_code AS category, "
				+ "(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
				+ "FROM general_ledger gl     LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ "INNER JOIN sub_group_acct_master sg ON sg.sub_group_acct_code = gl.sub_group_code "
				+ whereCond
				+ "AND TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' "
				+ "AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND ledger_dt::date = TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')          ) "
				+ "AND voyage_code IN ("+compCode6+") "
				+ "and sub_group_code like '50%' or sub_group_code like '60%' or sub_group_code like '80%' or sub_group_code like '90%' "
				+ "GROUP BY voyage_code "
				+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
				+ "ORDER BY voyage_code) "
				+ "select a.category,(a.value+b.value) as value from a join b on b.category=a.category where b.category IN ("+compCode6+")";*/
				
				
				
					sDynamicQuery=""
				+ "select category,case when sum(expense)>0 and sum(income)>0 then sum(income)+sum(expense) when sum(expense)<=0 then sum(income)+sum(expense) when sum(expense)>0  then sum(income)+sum(expense) end as value  from (SELECT voyage_code AS category, case when sg.acct_head_code like '40%' or sg.acct_head_code like '70%' then (coalesce(sum((coalesce(credit, 0.0)) - (coalesce(debit, 0.0))), 0.0)) else 0 end AS income,case when sg.acct_head_code like '50%' or sg.acct_head_code like '60%' or sg.acct_head_code like '80%' or "
				+ "sg.acct_head_code like '90%' then (coalesce(sum((coalesce(credit, 0.0)) - (coalesce(debit, 0.0))), 0.0)) else 0 end as expense  FROM general_ledger gl     "
				//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head INNER JOIN actual_voyage_time avt on avt.voyage_no =gl.voyage_code "
				+ whereCond
				+ " TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ whereCond1
				+ ") "
				+ "AND voyage_code IN ("+compCode6+") GROUP BY voyage_code,sg.acct_head_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) "
				+ "- sum(coalesce(credit, 0.0)), 0.0)) != 0 ORDER BY voyage_code) a group by category order by category";
			//}
			
			System.out.println(sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	@Override
	public String  getReportPLincexpvoytotwisevoy(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		String splPLList = "";
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		
		try {
			String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			}/* else {
				for (int i = 0; i < companyCodes6.length; i++) {
					compCode6 = "'" + companyCodes6[i] + "'";
				}
			}	*/
			
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length > 1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length >=1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length > 1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getVoyage().split(",");
			
			//headerList.add(port);
			

			String weekdate="";
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
						}else if(!compCode2.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
						}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
						}else if(!compCode5.equalsIgnoreCase("''")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
						}
						//jdbcTemplate.execute(weekdate);
						String weekdate1="";
						if(!weekdate.equalsIgnoreCase("")){
						 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
						}
						
			
			String whereCond = "";
			String whereCond1="";
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") and  (pl.year in('2023') or null_or_empty(pl.year)=true) AND ";
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") and (pl.month in("+compCode5+") or null_or_empty(pl.month)=true) AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in ("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND ";
			}
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond=
				"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) and (pl.week in("+compCode+") or null_or_empty(pl.week)=true) AND ";
				
				//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
				//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
				+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
				+ "	AND "
				+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				



			   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
						
			}
			
			
			if(whereCond.equalsIgnoreCase("")){
				whereCond="WHERE ";
				//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
				whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
			}
			
			if(compCode6.equalsIgnoreCase("''")){
				String companyCodes10 = jdbcTemplate.queryForObject(
						"select string_agg(voyage_id,',') as voyage from voyage v INNER JOIN actual_voyage_time avt on avt.voyage_no =v.voyage_id", String.class);
				String companyCodes11[]=companyCodes10.split(",");
				headerList1=companyCodes10.split(",");
				if (companyCodes11.length > 1) {
					for (int i = 0; i < companyCodes11.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes11[i] + "'";
						} else {
							compCode6+= "," + "'" + companyCodes11[i] + "'";
						}
					}
				}
			}
			
			
			String str = "";/*"";
			//String headers = (String.join(" numeric, ", headerList));
			
			
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				sDynamicQuery=""
				+ "with a as(SELECT voyage_code AS category, "
				+ "(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
				+ "FROM general_ledger gl     LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ "INNER JOIN sub_group_acct_master sg ON sg.sub_group_acct_code = gl.sub_group_code "
				+ whereCond
				+ "AND TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' "
				+ "AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND ledger_dt::date = TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')          ) "
				+ "AND voyage_code IN ("+compCode6+") "
				+ "and sub_group_code like '40%' or sub_group_code like '70%' "
				+ "GROUP BY voyage_code "
				+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
				+ "ORDER BY voyage_code) "
				+ ",b as( "
				+ "SELECT voyage_code AS category, "
				+ "(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
				+ "FROM general_ledger gl     LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ "INNER JOIN sub_group_acct_master sg ON sg.sub_group_acct_code = gl.sub_group_code "
				+ whereCond
				+ "AND TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' "
				+ "AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ "AND ledger_dt::date = TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')          ) "
				+ "AND voyage_code IN ("+compCode6+") "
				+ "and sub_group_code like '50%' or sub_group_code like '60%' or sub_group_code like '80%' or sub_group_code like '90%' "
				+ "GROUP BY voyage_code "
				+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
				+ "ORDER BY voyage_code) "
				+ "select a.category,(a.value+b.value) as value from a join b on b.category=a.category where b.category IN ("+compCode6+")";*/
				
				
				
					sDynamicQuery=""
				+ "select string_agg(category,',') as voyage from (SELECT distinct voyage_code AS category FROM general_ledger gl     "
				//+ " LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
				+ " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head INNER JOIN actual_voyage_time avt on avt.voyage_no =gl.voyage_code  inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code   "
				+ whereCond
				+ " TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')  AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger "
				+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"') "
				+ whereCond1
				+ ") "
				+ "AND voyage_code IN ("+compCode6+") GROUP BY voyage_code,sg.acct_head_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) "
				+ "- sum(coalesce(credit, 0.0)), 0.0)) != 0 ORDER BY voyage_code"
				+ ") a ";
			//}
			
			System.out.println(sDynamicQuery);
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
			// jdbcTemplate.queryforlist(sDynamicQuery);
				splPLList =jdbcTemplate.queryForObject(sDynamicQuery, new Object[] { }, String.class);

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public Map<String , ProfitAndLossStateBean> getProfitLossReportList(ProfitAndLossStateBean objProfitAndLossBean) {
		Map<String , ProfitAndLossStateBean> hmSgList = new HashMap<>();
		try {
			List<ProfitAndLossStateBean> lProfitLossSGlist = new ArrayList<>();
			String sDynamicQuery =null;
			
			
			String[] lCompany= objProfitAndLossBean.getCompany().split(",");
			List<String> lCompanyList = Arrays.asList(lCompany);
			String compCode = "";
			for (int i = 0; i < lCompanyList.size();i++) {
				if(compCode==""){
					compCode="'"+lCompanyList.get(i)+"'";
				}					
				else{
					compCode+=","+"'"+lCompanyList.get(i)+"'";
				}
			}
			
			//if(compCode.replaceAll("'", "").equals("C0029") || compCode.replaceAll("'", "").equals("C0033")){
				//sDynamicQuery = ProfitAndLossStateQueryUtil.GET_PROFIT_LOSS_EXCEL_HDR_C0017;
			if(compCode.replaceAll("'", "").equals("C0029") || compCode.replaceAll("'", "").equals("C0033") || compCode.replaceAll("'", "").equals("C0029,C0033") ){
				sDynamicQuery +="and  trim(gl.company_code) in ("+ compCode +")  and particulars not in (select distinct particulars from general_ledger where  upper(narration) like '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' and " 
						+ " trim(company_code) in ("+ compCode +") and ledger_dt::date = TO_DATE ('"+ objProfitAndLossBean.getToDate() +"', 'DD/MM/YYYY'))";
				sDynamicQuery += "group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(local_debit,0.0))-sum(coalesce(local_credit,0.0)),0.0)) != 0 order by sub_group_code";
			}
			
//			else{
//				sDynamicQuery +="and  trim(gl.company_code) in ("+ compCode +")";
//				sDynamicQuery += "group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0))  != 0 order by sub_group_code";
//			}
			
			else{
			//	sDynamicQuery = ProfitAndLossQueryUtil.GET_PROFIT_LOSS_EXCEL_HDR;
				sDynamicQuery +="and  trim(gl.company_code) in ("+ compCode +")  and particulars not in (select distinct particulars from general_ledger where  upper(narration) like '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' and " 
						+ " trim(company_code) in ("+ compCode +") and ledger_dt::date = TO_DATE ('"+ objProfitAndLossBean.getToDate() +"', 'DD/MM/YYYY'))";
			 	sDynamicQuery += "group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0))  != 0 order by sub_group_code";
			}
			System.out.println("P&L QUERY**"+sDynamicQuery);

			lProfitLossSGlist = jdbcTemplate.query(sDynamicQuery, new Object[] { 
					objProfitAndLossBean.getFromDate(),objProfitAndLossBean.getToDate() }, 
					new BeanPropertyRowMapper<>(ProfitAndLossStateBean.class));
			
			Set<String> sgSet = new HashSet<>();
			
			for(ProfitAndLossStateBean objBean :lProfitLossSGlist){
				sgSet.add(objBean.getSubGroupCode());
			}

			Set<String> treeSet = new TreeSet<>(new HashSet());
			treeSet.addAll(sgSet);
			
			for(String sgCode : treeSet){
				ProfitAndLossStateBean objFinalProfitAndLossBean = new ProfitAndLossStateBean();
				List<ProfitAndLossStateBean> seperatedList = new ArrayList<>();
				double dGroupAmount=0.0;
				for(ProfitAndLossStateBean objBean :lProfitLossSGlist){
					if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
						seperatedList.add(objBean);
						dGroupAmount +=objBean.getAmount();
					}
				}
			//	objFinalProfitAndLossBean.setlAccountHeadLevelList(seperatedList);
				objFinalProfitAndLossBean.setGroupAmount(dGroupAmount);
				objFinalProfitAndLossBean.setSubGroupCode(sgCode);
				hmSgList.put(sgCode, objFinalProfitAndLossBean);
			}
			System.out.println("compCode - " +compCode);
			//if(compCode.replaceAll("'", "").equals("C0029") || compCode.replaceAll("'", "").equals("C0033")){
			if(compCode.replaceAll("'", "").equals("C0029") || compCode.replaceAll("'", "").equals("C0033") || compCode.replaceAll("'", "").equals("C0029,C0033") ){
				for(String sgCode : treeSet){
					ProfitAndLossStateBean objFinalProfitAndLossBean = new ProfitAndLossStateBean();
					List<ProfitAndLossStateBean> seperatedList = new ArrayList<>();
					double dGroupAmount1=0.0, dGroupAmount=0.0;
					for(ProfitAndLossStateBean objBean :lProfitLossSGlist){
						if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
							seperatedList.add(objBean);
							dGroupAmount +=objBean.getAmount();
							dGroupAmount1 +=objBean.getAmount1();
						}
					}
		//			objFinalProfitAndLossBean.setlAccountHeadLevelList(seperatedList);
					objFinalProfitAndLossBean.setGroupAmount(dGroupAmount);
					objFinalProfitAndLossBean.setGroupAmount1(dGroupAmount1);
					objFinalProfitAndLossBean.setSubGroupCode(sgCode);
					hmSgList.put(sgCode, objFinalProfitAndLossBean);
				}
			}
			else {
				for(String sgCode : treeSet){
					ProfitAndLossStateBean objFinalProfitAndLossBean = new ProfitAndLossStateBean();
					List<ProfitAndLossStateBean> seperatedList = new ArrayList<>();
					double dGroupAmount=0.0;
					for(ProfitAndLossStateBean objBean :lProfitLossSGlist){
						if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
							seperatedList.add(objBean);
							dGroupAmount +=objBean.getAmount();
						}
					}
			//		objFinalProfitAndLossBean.setlAccountHeadLevelList(seperatedList);
					objFinalProfitAndLossBean.setGroupAmount(dGroupAmount);
					objFinalProfitAndLossBean.setSubGroupCode(sgCode);
					hmSgList.put(sgCode, objFinalProfitAndLossBean);
				}
			}
			
		} catch (DataAccessException e) {

		}
		return hmSgList;
	}

	/*@Override
	public List<ProfitAndLossBean> generatePLReport(ProfitAndLossBean objProfitAndLossBean) {
		List<ProfitAndLossBean> lPLHdrList = new ArrayList<>();
		try {

			if(objProfitAndLossBean.getCompany() == "C0029")
				lPLHdrList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PL_HDR_C0017, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany() }, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			else
				lPLHdrList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PL_HDR, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany() }, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
		} catch (DataAccessException e) {

		}
		return lPLHdrList;
	}

	@Override
	public List<ProfitAndLossBean> generatePLReportDtl(ProfitAndLossBean objProfitAndLossBean) {
		List<ProfitAndLossBean> lPLDtlList = new ArrayList<>();
		try {
			if(objProfitAndLossBean.getCompany() == "C0029")
				lPLDtlList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PL_DTL_C0017, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany(), objProfitAndLossBean.getGroupHeadCode() }, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			else
				lPLDtlList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PL_DTL, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany(), objProfitAndLossBean.getGroupHeadCode() }, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
		} catch (DataAccessException e) {

		}
		return lPLDtlList;
	}

	@Override
	public List<ProfitAndLossBean> generatePLReportAHDtl(ProfitAndLossBean objProfitAndLossBean) {
		List<ProfitAndLossBean> lPLAHDtlList = new ArrayList<>();
		try {
			if(objProfitAndLossBean.getCompany() == "C0029")
				lPLAHDtlList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PLAH_DTL_C0017, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany(), objProfitAndLossBean.getGroupHeadCode() }, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			else
				lPLAHDtlList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PLAH_DTL, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany(), objProfitAndLossBean.getGroupHeadCode() }, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
		} catch (DataAccessException e) {

		}
		return lPLAHDtlList;
	}

	@Override
	public Map<String , ProfitAndLossBean> getProfitLossReportList(ProfitAndLossBean objProfitAndLossBean) {
		Map<String , ProfitAndLossBean> hmSgList = new HashMap<>();
		try {
			List<ProfitAndLossBean> lProfitLossSGlist = new ArrayList<>();
			String sDynamicQuery =null;
			
			
			String[] lCompany= objProfitAndLossBean.getCompany().split(",");
			List<String> lCompanyList = Arrays.asList(lCompany);
			String compCode = "";
			for (int i = 0; i < lCompanyList.size();i++) {
				if(compCode==""){
					compCode="'"+lCompanyList.get(i)+"'";
				}					
				else{
					compCode+=","+"'"+lCompanyList.get(i)+"'";
				}
			}
			
			if(compCode.replaceAll("'", "").equals("C0029")){
				sDynamicQuery = ProfitAndLossQueryUtil.GET_PROFIT_LOSS_EXCEL_HDR_C0017;
				sDynamicQuery +="and  trim(gl.company_code) in ("+ compCode +")  and particulars not in (select distinct particulars from general_ledger where  upper(narration) like '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' and " 
						+ " trim(company_code) in ("+ compCode +") and ledger_dt::date = TO_DATE ('"+ objProfitAndLossBean.getToDate() +"', 'DD/MM/YYYY'))";
				sDynamicQuery += "group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(local_debit,0.0))-sum(coalesce(local_credit,0.0)),0.0)) != 0 order by sub_group_code";
			}
			
//			else{
//				sDynamicQuery +="and  trim(gl.company_code) in ("+ compCode +")";
//				sDynamicQuery += "group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0))  != 0 order by sub_group_code";
//			}
			
			else{
				sDynamicQuery = ProfitAndLossQueryUtil.GET_PROFIT_LOSS_EXCEL_HDR;
				sDynamicQuery +="and  trim(gl.company_code) in ("+ compCode +")  and particulars not in (select distinct particulars from general_ledger where  upper(narration) like '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' and " 
						+ " trim(company_code) in ("+ compCode +") and ledger_dt::date = TO_DATE ('"+ objProfitAndLossBean.getToDate() +"', 'DD/MM/YYYY'))";
			 	sDynamicQuery += "group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0))  != 0 order by sub_group_code";
			}
			System.out.println("P&L QUERY**"+sDynamicQuery);

			lProfitLossSGlist = jdbcTemplate.query(sDynamicQuery, new Object[] { 
					objProfitAndLossBean.getFromDate(),objProfitAndLossBean.getToDate() }, 
					new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			
			Set<String> sgSet = new HashSet<>();
			
			for(ProfitAndLossBean objBean :lProfitLossSGlist){
				sgSet.add(objBean.getSubGroupCode());
			}

			Set<String> treeSet = new TreeSet<>(new HashSet());
			treeSet.addAll(sgSet);
			
			for(String sgCode : treeSet){
				ProfitAndLossBean objFinalProfitAndLossBean = new ProfitAndLossBean();
				List<ProfitAndLossBean> seperatedList = new ArrayList<>();
				double dGroupAmount=0.0;
				for(ProfitAndLossBean objBean :lProfitLossSGlist){
					if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
						seperatedList.add(objBean);
						dGroupAmount +=objBean.getAmount();
					}
				}
				objFinalProfitAndLossBean.setlAccountHeadLevelList(seperatedList);
				objFinalProfitAndLossBean.setGroupAmount(dGroupAmount);
				objFinalProfitAndLossBean.setSubGroupCode(sgCode);
				hmSgList.put(sgCode, objFinalProfitAndLossBean);
			}
			System.out.println("compCode - " +compCode);
			if(compCode.replaceAll("'", "").equals("C0029")){
				for(String sgCode : treeSet){
					ProfitAndLossBean objFinalProfitAndLossBean = new ProfitAndLossBean();
					List<ProfitAndLossBean> seperatedList = new ArrayList<>();
					double dGroupAmount1=0.0, dGroupAmount=0.0;
					for(ProfitAndLossBean objBean :lProfitLossSGlist){
						if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
							seperatedList.add(objBean);
							dGroupAmount +=objBean.getAmount();
							dGroupAmount1 +=objBean.getAmount1();
						}
					}
					objFinalProfitAndLossBean.setlAccountHeadLevelList(seperatedList);
					objFinalProfitAndLossBean.setGroupAmount(dGroupAmount);
					objFinalProfitAndLossBean.setGroupAmount1(dGroupAmount1);
					objFinalProfitAndLossBean.setSubGroupCode(sgCode);
					hmSgList.put(sgCode, objFinalProfitAndLossBean);
				}
			}
			else {
				for(String sgCode : treeSet){
					ProfitAndLossBean objFinalProfitAndLossBean = new ProfitAndLossBean();
					List<ProfitAndLossBean> seperatedList = new ArrayList<>();
					double dGroupAmount=0.0;
					for(ProfitAndLossBean objBean :lProfitLossSGlist){
						if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
							seperatedList.add(objBean);
							dGroupAmount +=objBean.getAmount();
						}
					}
					objFinalProfitAndLossBean.setlAccountHeadLevelList(seperatedList);
					objFinalProfitAndLossBean.setGroupAmount(dGroupAmount);
					objFinalProfitAndLossBean.setSubGroupCode(sgCode);
					hmSgList.put(sgCode, objFinalProfitAndLossBean);
				}
			}
			
		} catch (DataAccessException e) {

		}
		return hmSgList;
	}
	
	public List<ProfitAndLossBean> getProfitLossReportList(ProfitAndLossBean objProfitAndLossBean) {
		List<ProfitAndLossBean> lProfitAndLossList = new ArrayList<ProfitAndLossBean>();
		try {
			List<ProfitAndLossBean> lTempProfitAndLossList = new ArrayList<ProfitAndLossBean>();
			lTempProfitAndLossList = generatePLReport(objProfitAndLossBean);

			for (ProfitAndLossBean objProfitAndLossFirstBean : lTempProfitAndLossList) {
				List<ProfitAndLossBean> lProfitLossSGList = new ArrayList<ProfitAndLossBean>();
				List<ProfitAndLossBean> lProfitLossSGTempList = new ArrayList<ProfitAndLossBean>();
				String sSubGroupCode = "";
				if ("E".equalsIgnoreCase(objProfitAndLossFirstBean.getGroupHeadCode()))
					sSubGroupCode = "600%";
				else
					sSubGroupCode = "400%";

				lProfitLossSGTempList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PL_DTL, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany(), sSubGroupCode }, new BeanPropertyRowMapper<ProfitAndLossBean>(ProfitAndLossBean.class));

				for (ProfitAndLossBean objProfitAndLossSecondBean : lProfitLossSGTempList) {
					List<ProfitAndLossBean> lProfitLossAHList = new ArrayList<ProfitAndLossBean>();
					lProfitLossAHList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PLAH_DTL, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany(), objProfitAndLossSecondBean.getGroupHeadCode() }, new BeanPropertyRowMapper<ProfitAndLossBean>(ProfitAndLossBean.class));
					objProfitAndLossSecondBean.setlAccountHeadLevelList(lProfitLossAHList);
					lProfitLossSGList.add(objProfitAndLossSecondBean);
				}
				objProfitAndLossFirstBean.setlSubGroupLevelList(lProfitLossSGList);
				lProfitAndLossList.add(objProfitAndLossFirstBean);
			}
		} catch (DataAccessException e) {

		}
		return lProfitAndLossList;
	}
	@Override
	public List<ProfitAndLossBean> getReportPL(ProfitAndLossBean objBalanceSheetBean) {
	

		List<ProfitAndLossBean> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		try {
			if(objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029")) {
				
				sDynamicQuery = "select * from vw_profit_and_loss_spl_myr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.query(sDynamicQuery, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			}
			else {
				sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.query(sDynamicQuery, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			}

		} catch (DataAccessException e) {

		}
		return splPLList;
	}*/
	
	@Override
	public List <Map<String,Object>>  viewcompExcel(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		String sDynamicQueryTemp=null;
		List headerList = new ArrayList<>();
		String query = "set datestyle to DMY" ;
		jdbcTemplate.execute(query);
		
		try {
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length >=1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			String weekdate="";
			//headerList.add(port);
			//compCode2.trim().equalsIgnoreCase("");
			
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
			weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
			}else if(!compCode2.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
			}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
			}else if(!compCode5.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
			}
			//jdbcTemplate.execute(weekdate);
			String weekdate1="";
			if(!weekdate.equalsIgnoreCase("")){
			 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
			}
             
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
		
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				
				String whereCond ="";
				String whereCond1="";
				String whereCond2="";
				String whereCond3="";
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")  ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.month <= "+compCode5+" and  extract(month from gl.ledger_dt) <= "+compCode5+" and TRIM(gl.company_code) IN ("+compCode61+")        ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month <= "+compCode5+"  and  extract(month from gl.ledger_dt) <= "+compCode5+" AND TRIM(gl.company_code) IN ("+compCode61+") ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')  ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE pl.month <= "+compCode5+"  and  extract(month from gl.ledger_dt) <= "+compCode5+" and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')        ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE pl.year in ("+compCode2+") and   pl.month <= "+compCode5+"  and  extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) <= "+compCode5+" AND TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					
					//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				

				//
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond3="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")  ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond3="WHERE extract(month from gl.ledger_dt) <= "+compCode5+" and TRIM(gl.company_code) IN ("+compCode61+")        ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond3="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") AND extract(month from gl.ledger_dt) <= "+compCode5+" AND TRIM(gl.company_code) IN ("+compCode61+") ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond3=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				//
				
				
				
				if(whereCond.equalsIgnoreCase("")){
					whereCond="WHERE ";
					//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
					whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
				}
				
				
				if(compCode1.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select string_agg(distinct sector_group_name,',') sector from sector_group_master", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int j = 0; j < companyCodes11.length; j++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes11[j] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes11[j] + "'";
							}
						}
					}
					
					
				}
				
				
			/*	for(int i=0;i<headerList1.length;i++){
					if (str == "") {
						str = '"' + headerList1[i].toString() +'"'+" numeric";
					} else {
						str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
					}*/
					//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				
//			sDynamicQuery=
//			""
//			+ "SELECT * FROM crosstab( "
//			+ "  "
//			+ " $$" 
//			+ "SELECT sg.subgroup_acct_name  as row_name1,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value FROM general_ledger gl "
//			+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
//			+ " inner JOIN profit_loss_vsl_servise_gfs_group_names sg ON sg.acct_head_code = gl.account_head  inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code   "
//			+ whereCond
//			+ "  AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            "
//			+ " AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
//			+  whereCond1
//			+ " "
//			+ " "
//			+ ")       "
//			+ "AND sector_code IN ("+compCode1+") and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%')    "
//			+ " GROUP BY  sector_code, sg.subgroup_acct_name     "
//			+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     "
//			+ "ORDER BY  sg.subgroup_acct_name, sector_code "
//			+ " "
//			+ " "
//			+ "$$,   $$"
//			+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
//			+ " "
//			+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
//			
//			}
				
				
				 /*sDynamicQuery= ""
						 + "SELECT * FROM crosstab(    $$with a as(  select month,year, category, sum(value) as value from (SELECT extract(month from gl.ledger_dt)::text as month, "
						 + " extract(year from gl.ledger_dt)::text as year,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value  "
						 + " FROM general_ledger gl inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
						 + whereCond
						 + " AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) "
						 + " LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('C0001')) and sector_code IN ("+compCode1+")  and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%')  GROUP BY sector_code, gl.ledger_dt  HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0  ) a group by year, month, category "
						 + "   union "
						 + "  select month,year, category, sum(value) as value from ( "
						 + "   select extract(month from gl.ledger_dt)::text as month, extract(year from gl.ledger_dt)::text as year,sgm.sector_group_name AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value from general_ledger gl "
						 + "   inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
						 + "   inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
						 + "   INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
						 + "   inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
						 + "   inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
						 + whereCond2
						 + "  and   (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '5%') AND gl.voyage_code  in(select distinct voyage_no from pl_completed_voyages pcv where to_date(LPAD(month::text,2,'0')||'/'||year,'mm/yyyy')<to_date("+compCode5+"||'/'||"+compCode2+",'mm/yyyy')order by voyage_no) group by sgm.sector_group_name,gl.ledger_dt HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  category) a group by year, month, category order by  year, month, category "
						 + " )"
						 + "select month,year,category,sum(value) as value from a group by month,year,category $$, $$"
						 + " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
						 + "AS ct (month varchar,year varchar," + (String.join(" numeric, ", str+"")) + ");";*/
				 
				 
					/*sDynamicQuery= ""
							 + " SELECT * FROM crosstab( $$with a as( "
							 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
							 + " FROM general_ledger gl "
							 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
							 + " INNER JOIN pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
							 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
							 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code "
							 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							 + whereCond
							 + " AND sg.pl_groupname !='ROB INC' AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%') "
							 + " UNION "
							 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no  "
							 + " FROM general_ledger gl "
							 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head  "
							 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code  "
							 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code  "
							 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							 + whereCond3
							 + " AND sg.pl_groupname='ROB INC'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) "
							 + " and (sg.acct_head_code like '4%') "
							 + " UNION "
							 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
							 + " FROM general_ledger gl "
							 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
							 + " INNER JOIN pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
							 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
							 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code "
							 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							 + whereCond2
							 + " AND sg.pl_groupname !='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%')  "
							 + " UNION "
							 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no  "
							 + " FROM general_ledger gl   "
							 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head  "
							 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code  "
							 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code  "
							 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							 + whereCond3
							 + " AND sg.pl_groupname='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%') "
							 + " UNION "
							 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, 'ADMIN' AS category, debit, credit, gl.sl_no  "
							 + " FROM general_ledger gl "
							 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head " 
							 + whereCond3
							 + " AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ("+compCode61+") ) "
							 + " and sub_group_code like any(array['6%','7%','8%']) "
							 + " and account_head in(select distinct acct_head_code  from account_head_master plvssgn where plvssgn.pl_groupname='ADMIN') "
							 + " UNION "
							 + " select distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head, gl.particulars, gl.ledger_dt::date, gl.voyage_code, plvssgn.pl_groupname  as row_name1,sgm.sector_group_name AS category, debit, credit, gl.sl_no "
							 + " from general_ledger gl "
							 + " INNER JOIN account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
							 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
							 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code "
							 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							 + whereCond3
							 + " and (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '5%') "
							 + " AND gl.voyage_code in(select distinct voyage_no from pl_completed_voyages pcv where "
							 + " to_date(LPAD(month::text,2,'0')||'/'||year,'mm/yyyy')<to_date("+compCode5+"||'/'||"+compCode2+",'mm/yyyy') order by voyage_no) ) "
							 + " select month,year,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) as value from a group by month,year,category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 $$, $$"
							 + " select unnest('{" + String.join(",", headerList1) + ",ADMIN}'::text[])   $$) "
							 + " AS ct (month varchar,year varchar," + (String.join(" numeric, ", str+"")) + ",\"ADMIN\" numeric);";*/
				 		
					sDynamicQuery="select * from vw_get_pandl_statment_grd_tot_query_sheet2("+compCode61+", 'P', "+compCode2+","+compCode5+", 'C',"+compCode5+")";
					
					 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
			
		//}
			System.out.println("Sector wise completion monthwise(second sheet) : "+sDynamicQuery);
			
			
					
			
				//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	
	@Override
	public List <Map<String,Object>>  viewcompExcelno(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		List headerList = new ArrayList<>();
		String query = "set datestyle to DMY" ;
		jdbcTemplate.execute(query);
		
		try {
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length >=1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
		
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
					String compCode61 = "";
					if (companyCodes61.length > 1) {
						for (int i = 0; i < companyCodes61.length; i++) {
							if (compCode61 == "") {
								compCode61 = "'" + companyCodes61[i] + "'";
							} else {
								compCode61 += "," + "'" + companyCodes61[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes61.length; i++) {
							compCode61 = "'" + companyCodes61[i] + "'";
						}
					}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			String weekdate="";
			//headerList.add(port);
			//compCode2.trim().equalsIgnoreCase("");
			
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
			weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
			}else if(!compCode2.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
			}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
			}else if(!compCode5.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
			}
			//jdbcTemplate.execute(weekdate);
			String weekdate1="";
			if(!weekdate.equalsIgnoreCase("")){
			 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
			}
             
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
		
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				
				String whereCond ="";
				String whereCond1="";
				String whereCond2="";
			
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE year in ("+compCode2+") and company IN ("+compCode61+")  ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE month <=("+compCode5+") and company IN ("+compCode61+")        ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE year in ("+compCode2+") and month <=("+compCode5+") AND company IN ("+compCode61+") ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					
					//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				   
							
				}
				
				
				
				
				
				if(whereCond.equalsIgnoreCase("")){
					whereCond="WHERE ";
					whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
				}
				
				
				if(compCode1.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int j = 0; j < companyCodes11.length; j++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes11[j] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes11[j] + "'";
							}
						}
					}
					
					
				}
				
				
				/*for(int i=0;i<headerList1.length;i++){
					if (str == "") {
						str = '"' + headerList1[i].toString() +'"'+" numeric";
					} else {
						str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
					}*/
					
				 sDynamicQuery=
				 ""
				 + "SELECT * FROM crosstab(   $$"
				 + "select month,year,company,to_char(created_dt,'dd/mm/yyyy hh:mm:ss') as date,created_by||'-'||get_empname(created_by) as empname,categoty,value from sector_monthwise "
				 +  whereCond2
				 + " group by month,year,company,created_dt,created_by,categoty,value order by month::int asc  $$, $$"
				 + " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
				 + " AS ct (month varchar, year varchar,company varchar,date varchar,empname varchar," + (String.join(" numeric, ", str+"")) + ");";
				 
		
			
	//	}
			System.out.println("Sector wise completion monthwise data store when Approve the P&L : "+sDynamicQuery);
			
			
					
			
				splPLList = jdbcTemplate.queryForList(sDynamicQuery);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	
	@Override
	public List <Map<String,Object>>  viewcompExcelno1(ProfitAndLossStateBean objBalanceSheetBean) {
	

		
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		String sDynamicQueryTemp=null;
		List headerList = new ArrayList<>();
		String query = "set datestyle to DMY" ;
		jdbcTemplate.execute(query);
		
		try {
			
			String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
			String compCode5 = "";
			if (companyCodes5.length >=1) {
				for (int i = 0; i < companyCodes5.length; i++) {
					if (compCode5 == "") {
						compCode5 = "'" + companyCodes5[i] + "'";
					} else {
						compCode5 += "," + "'" + companyCodes5[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes5.length; i++) {
					compCode5 = "'" + companyCodes5[i] + "'";
				}
			}	
				
			String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}	
			
			
			String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
			String compCode2 = "";
			if (companyCodes2.length > 1) {
				for (int i = 0; i < companyCodes2.length; i++) {
					if (compCode2== "") {
						compCode2 = "'" + companyCodes2[i] + "'";
					} else {
						compCode2 += "," + "'" + companyCodes2[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes2.length; i++) {
					compCode2 = "'" + companyCodes2[i] + "'";
				}
			}	
			
			String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
			String compCode1 = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (compCode1 == "") {
						compCode1 = "'" + companyCodes1[i] + "'";
					} else {
						compCode1+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/
			
			String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
			String compCode61 = "";
			if (companyCodes61.length > 1) {
				for (int i = 0; i < companyCodes61.length; i++) {
					if (compCode61 == "") {
						compCode61 = "'" + companyCodes61[i] + "'";
					} else {
						compCode61 += "," + "'" + companyCodes61[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes61.length; i++) {
					compCode61 = "'" + companyCodes61[i] + "'";
				}
			}	
			
			for (int i = 0; i < companyCodes1.length; i++) {
				String wherecond="Select"+companyCodes1[i];
				
			}
			
			String header = "";
			String headerList1[] = objBalanceSheetBean.getSector().split(",");
			String weekdate="";
			//headerList.add(port);
			//compCode2.trim().equalsIgnoreCase("");
			
			if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
			weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
			}else if(!compCode2.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
			}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
			}else if(!compCode5.equalsIgnoreCase("''")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
			}
			//jdbcTemplate.execute(weekdate);
			String weekdate1="";
			if(!weekdate.equalsIgnoreCase("")){
			 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
			}
             
			
			String str = "";
			//String headers = (String.join(" numeric, ", headerList));
		
				//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				
				String whereCond ="";
				String whereCond1="";
				String whereCond2="";
				String whereCond3="";
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")  ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.month <= "+compCode5+" and  extract(month from gl.ledger_dt) <= "+compCode5+" and TRIM(gl.company_code) IN ("+compCode61+")        ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month <= "+compCode5+"  and  extract(month from gl.ledger_dt) <= "+compCode5+" AND TRIM(gl.company_code) IN ("+compCode61+") ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')  ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE pl.month <= "+compCode5+"  and  extract(month from gl.ledger_dt) <= "+compCode5+" and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')        ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE pl.year in ("+compCode2+") and   pl.month <= "+compCode5+"  and  extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) <= "+compCode5+" AND TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					
					//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				

				//
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond3="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")  ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond3="WHERE extract(month from gl.ledger_dt) <= "+compCode5+" and TRIM(gl.company_code) IN ("+compCode61+")        ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond3="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") AND extract(month from gl.ledger_dt) <= "+compCode5+" AND TRIM(gl.company_code) IN ("+compCode61+") ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond3=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				//
				
				
				
				if(whereCond.equalsIgnoreCase("")){
					whereCond="WHERE ";
					//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
					whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
				}
				
				
				if(compCode1.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select string_agg(distinct sector_group_name,',') sector from sector_group_master", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int j = 0; j < companyCodes11.length; j++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes11[j] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes11[j] + "'";
							}
						}
					}
					
					
				}
				
				
			/*	for(int i=0;i<headerList1.length;i++){
					if (str == "") {
						str = '"' + headerList1[i].toString() +'"'+" numeric";
					} else {
						str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
					}*/
					//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
				
//			sDynamicQuery=
//			""
//			+ "SELECT * FROM crosstab( "
//			+ "  "
//			+ " $$" 
//			+ "SELECT sg.subgroup_acct_name  as row_name1,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value FROM general_ledger gl "
//			+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
//			+ " inner JOIN profit_loss_vsl_servise_gfs_group_names sg ON sg.acct_head_code = gl.account_head  inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code   "
//			+ whereCond
//			+ "  AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            "
//			+ " AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
//			+  whereCond1
//			+ " "
//			+ " "
//			+ ")       "
//			+ "AND sector_code IN ("+compCode1+") and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%')    "
//			+ " GROUP BY  sector_code, sg.subgroup_acct_name     "
//			+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     "
//			+ "ORDER BY  sg.subgroup_acct_name, sector_code "
//			+ " "
//			+ " "
//			+ "$$,   $$"
//			+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
//			+ " "
//			+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
//			
//			}
				
				
				 /*sDynamicQuery= ""
						 + "SELECT * FROM crosstab(    $$with a as(  select month,year, category, sum(value) as value from (SELECT extract(month from gl.ledger_dt)::text as month, "
						 + " extract(year from gl.ledger_dt)::text as year,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value  "
						 + " FROM general_ledger gl inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
						 + whereCond
						 + " AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) "
						 + " LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('C0001')) and sector_code IN ("+compCode1+")  and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%')  GROUP BY sector_code, gl.ledger_dt  HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0  ) a group by year, month, category "
						 + "   union "
						 + "  select month,year, category, sum(value) as value from ( "
						 + "   select extract(month from gl.ledger_dt)::text as month, extract(year from gl.ledger_dt)::text as year,sgm.sector_group_name AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value from general_ledger gl "
						 + "   inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
						 + "   inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
						 + "   INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
						 + "   inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
						 + "   inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
						 + whereCond2
						 + "  and   (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '5%') AND gl.voyage_code  in(select distinct voyage_no from pl_completed_voyages pcv where to_date(LPAD(month::text,2,'0')||'/'||year,'mm/yyyy')<to_date("+compCode5+"||'/'||"+compCode2+",'mm/yyyy')order by voyage_no) group by sgm.sector_group_name,gl.ledger_dt HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  category) a group by year, month, category order by  year, month, category "
						 + " )"
						 + "select month,year,category,sum(value) as value from a group by month,year,category $$, $$"
						 + " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
						 + "AS ct (month varchar,year varchar," + (String.join(" numeric, ", str+"")) + ");";*/
				 
				 
					/*sDynamicQuery= ""
							 + " SELECT * FROM crosstab( $$with a as( "
							 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
							 + " FROM general_ledger gl "
							 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
							 + " INNER JOIN pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
							 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
							 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code "
							 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							 + whereCond
							 + " AND sg.pl_groupname !='ROB INC' AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%') "
							 + " UNION "
							 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no  "
							 + " FROM general_ledger gl "
							 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head  "
							 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code  "
							 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code  "
							 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							 + whereCond3
							 + " AND sg.pl_groupname='ROB INC'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) "
							 + " and (sg.acct_head_code like '4%') "
							 + " UNION "
							 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
							 + " FROM general_ledger gl "
							 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
							 + " INNER JOIN pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
							 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
							 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code "
							 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							 + whereCond2
							 + " AND sg.pl_groupname !='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%')  "
							 + " UNION "
							 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no  "
							 + " FROM general_ledger gl   "
							 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head  "
							 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code  "
							 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code  "
							 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							 + whereCond3
							 + " AND sg.pl_groupname='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%') "
							 + " UNION "
							 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, 'ADMIN' AS category, debit, credit, gl.sl_no  "
							 + " FROM general_ledger gl "
							 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head " 
							 + whereCond3
							 + " AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ("+compCode61+") ) "
							 + " and sub_group_code like any(array['6%','7%','8%']) "
							 + " and account_head in(select distinct acct_head_code  from account_head_master plvssgn where plvssgn.pl_groupname='ADMIN') "
							 + " UNION "
							 + " select distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head, gl.particulars, gl.ledger_dt::date, gl.voyage_code, plvssgn.pl_groupname  as row_name1,sgm.sector_group_name AS category, debit, credit, gl.sl_no "
							 + " from general_ledger gl "
							 + " INNER JOIN account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
							 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
							 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code "
							 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							 + whereCond3
							 + " and (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '5%') "
							 + " AND gl.voyage_code in(select distinct voyage_no from pl_completed_voyages pcv where "
							 + " to_date(LPAD(month::text,2,'0')||'/'||year,'mm/yyyy')<to_date("+compCode5+"||'/'||"+compCode2+",'mm/yyyy') order by voyage_no) ) "
							 + " select month,year,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) as value from a group by month,year,category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 $$, $$"
							 + " select unnest('{" + String.join(",", headerList1) + ",ADMIN}'::text[])   $$) "
							 + " AS ct (month varchar,year varchar," + (String.join(" numeric, ", str+"")) + ",\"ADMIN\" numeric);";*/
				 		
					sDynamicQuery="select * from vw_get_pandl_statment_grd_tot_query_sheet2_storediff("+compCode61+", 'P', "+compCode2+","+compCode5+", 'C',"+compCode5+")";
					
					 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
			
	//	}
			System.out.println("Sector wise completion monthwise(second sheet difference) : "+sDynamicQuery);
			
			
					
			
				splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);
			

		} catch (DataAccessException e) {

		}
		return splPLList;
	}
	
	@Override
	public ProfitLossStateResultBean save(ProfitAndLossStateBean objAccountingYearCloseBean) {
		Integer save = null;
		String	sDynamicQuery =null;
		String	sDynamicQueryTemp =null;
		List<Map<String,Object>> splPLList = new ArrayList<>();
		String query = "set datestyle to DMY" ;
		jdbcTemplate.execute(query);

		int val = 1;
		ProfitLossStateResultBean objCurrencyResult = new ProfitLossStateResultBean();
		AccountingYearCloseBean bean=new AccountingYearCloseBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			
			String whereCond ="";
			String whereCond2="";
			
		
		     String multicompany ="";
		     String groupCode="";
		     int complen=0;
		     int k=1;
		     String companyCodes5[] = objAccountingYearCloseBean.getMonth().split(",");
				String compCode5 = "";
				if (companyCodes5.length >=1) {
					for (int i = 0; i < companyCodes5.length; i++) {
						if (compCode5 == "") {
							compCode5 = "" + companyCodes5[i] + "";
						} else {
							compCode5 += "," + "" + companyCodes5[i] + "";
						}
					}
			
				} else {
					for (int i = 0; i < companyCodes5.length; i++) {
						compCode5 = "" + companyCodes5[i] + "";
					}
				}	
				
				   String companyCodes51[] = objAccountingYearCloseBean.getMonth().split(",");
					String compCode51 = "";
					if (companyCodes51.length >=1) {
						for (int i = 0; i < companyCodes51.length; i++) {
							if (compCode51 == "") {
								compCode51 = "'" + companyCodes51[i] + "'";
							} else {
								compCode51 += "," + "'" + companyCodes51[i] + "'";
							}
						}
				
					} else {
						for (int i = 0; i < companyCodes51.length; i++) {
							compCode51 = "'" + companyCodes51[i] + "'";
						}
					}	
				
				String companyCodes2[] = objAccountingYearCloseBean.getYear().split(",");
				String compCode2 = "";
				if (companyCodes2.length >=1) {
					for (int i = 0; i < companyCodes2.length; i++) {
						if (compCode2== "") {
							compCode2 = "" + companyCodes2[i] + "";
						} else {
							compCode2 += "," + "" + companyCodes2[i] + "";
						}
					}
				} else {
					for (int i = 0; i < companyCodes2.length; i++) {
						compCode2 = "" + companyCodes2[i] + "";
					}
				}	
				
				String companyCodes21[] = objAccountingYearCloseBean.getYear().split(",");
				String compCode21 = "";
				if (companyCodes21.length >=1) {
					for (int i = 0; i < companyCodes21.length; i++) {
						if (compCode21== "") {
							compCode21 = "'" + companyCodes21[i] + "'";
						} else {
							compCode21 += "," + "'" + companyCodes21[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes21.length; i++) {
						compCode21 = "'" + companyCodes21[i] + "'";
					}
				}	
				
				String companyCodes61[] = objAccountingYearCloseBean.getCompany().split(",");
				String compCode61 = "";
				if (companyCodes61.length > 1) {
					for (int i = 0; i < companyCodes61.length; i++) {
						if (compCode61 == "") {
							compCode61 = "'" + companyCodes61[i] + "'";
						} else {
							compCode61 += "," + "'" + companyCodes61[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes61.length; i++) {
						compCode61 = "'" + companyCodes61[i] + "'";
					}
				}	
				
				
				if(!objAccountingYearCloseBean.getYear().equalsIgnoreCase("") && objAccountingYearCloseBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode21+") and  extract(year from gl.ledger_dt) in ("+compCode21+") and TRIM(gl.company_code) IN ('"+objAccountingYearCloseBean.getCompany()+"')  ";
				}
				
				if(objAccountingYearCloseBean.getYear().equalsIgnoreCase("") && !objAccountingYearCloseBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.month in ("+compCode51+") and  extract(month from gl.ledger_dt) in ("+compCode51+") and TRIM(gl.company_code) IN ('"+objAccountingYearCloseBean.getCompany()+"')        ";
				}
				
				if(!objAccountingYearCloseBean.getYear().equalsIgnoreCase("") && !objAccountingYearCloseBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode21+") and  extract(year from gl.ledger_dt) in ("+compCode21+") AND pl.month in ("+compCode51+")  and  extract(month from gl.ledger_dt) in ("+compCode51+") AND TRIM(gl.company_code) IN ('"+objAccountingYearCloseBean.getCompany()+"') ";
				}
				
					if(!objAccountingYearCloseBean.getYear().equalsIgnoreCase("") && objAccountingYearCloseBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE extract(year from gl.ledger_dt) in ("+compCode21+") and TRIM(gl.company_code) IN ('"+objAccountingYearCloseBean.getCompany()+"')";
				}
				
				if(objAccountingYearCloseBean.getYear().equalsIgnoreCase("") && !objAccountingYearCloseBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE extract(month from gl.ledger_dt) in ("+compCode51+") and TRIM(gl.company_code) IN ('"+objAccountingYearCloseBean.getCompany()+"')";
				}
				
				if(!objAccountingYearCloseBean.getYear().equalsIgnoreCase("") && !objAccountingYearCloseBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE extract(year from gl.ledger_dt) in ("+compCode21+") and extract(month from gl.ledger_dt) in ("+compCode51+") and TRIM(gl.company_code) IN ('"+objAccountingYearCloseBean.getCompany()+"') ";
				}
				
				String month[]=new String[2];
				List<String> monthList = new ArrayList<>();
		     if(k==companyCodes5.length){
		    	 String date=compCode5+"/"+compCode2;
					String fromdate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '0 month'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
                    String todate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
                    bean.setFromdate(fromdate);
                    bean.setTodate(todate);
                    int monthNumber = Integer.parseInt(compCode5);

    	            // Convert the month number to the corresponding Month enum
    	            Month monthEnum = Month.of(monthNumber);

    	            // Get the abbreviated month name (first 3 characters)
    	            String abbreviatedMonth = monthEnum.getDisplayName(java.time.format.TextStyle.SHORT, java.util.Locale.ENGLISH);
    	          pushDataToArray(month,abbreviatedMonth);
    	          
    	      
    	           
		     }
		     
		     
		     
				
		     complen=companyCodes5.length;
		     int complen1=complen-1;
             
                if(k<companyCodes5.length){
		     String date=companyCodes5[0]+"/"+compCode2;
			 String date1=companyCodes5[complen1]+"/"+compCode2;
			String fromdate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '0 month'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
            String todate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date1+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
            bean.setFromdate(fromdate);
            bean.setTodate(todate);
            int monthNumber = Integer.parseInt(companyCodes5[0]);

            // Convert the month number to the corresponding Month enum
            Month monthEnum = Month.of(monthNumber);

            // Get the abbreviated month name (first 3 characters)
            String abbreviatedMonth = monthEnum.getDisplayName(java.time.format.TextStyle.SHORT, java.util.Locale.ENGLISH);
        
            pushDataToArray(month,abbreviatedMonth);
            
            int monthNumber1 = Integer.parseInt(companyCodes5[complen1]);

            // Convert the month number to the corresponding Month enum
            Month monthEnum1 = Month.of(monthNumber);

            // Get the abbreviated month name (first 3 characters)
            String abbreviatedMonth1 = monthEnum1.getDisplayName(java.time.format.TextStyle.SHORT, java.util.Locale.ENGLISH);
            pushDataToArray(month,abbreviatedMonth1);
                
                }
                
             
            	String compCode211 = "";
            	if (month.length >=1) {
					for (int i = 0; i < month.length; i++) {
						if (compCode211== "") {
							compCode211 = "'" + month[i] + "'";
						} else if(month[i]!=null) {
							compCode211 += "," + "'" + month[i] + "'";
						}
					}
				} 
		    
				if(objAccountingYearCloseBean.getCompany() !=""){
					String groupCodes[] = objAccountingYearCloseBean.getCompany().split(",");
					for(int i=0;i<groupCodes.length;i++){
							groupCode=groupCodes[i];
							int j = jdbcTemplate.queryForInt(AccountingYearCloseQueryUtil.dateExists, new Object[] { bean.getFromdate(),bean.getTodate(),groupCode });
							
							if (j == 0) {
				                    save = jdbcTemplate.update(AccountingYearCloseQueryUtil.save, new Object[] { bean.getFromdate(),bean.getTodate(), userDetails.getUserId(), groupCode });
							
									if (save > 0) {
										UserLog userLog = userlogDao.userLogForInsert(objAccountingYearCloseBean, bean.getFromdate()+"-"+bean.getTodate(), userDetails.getUserId());
										auditLogDao.auditLogForInsert(objAccountingYearCloseBean, userLog, null);
									}
									objCurrencyResult.setSuccess(true);
									 sendMail(bean, userDetails.getUserId(),groupCode);
								} else {
									objCurrencyResult.setErrors("Already Account Closed for this period"+compCode211+"-"+compCode2);
									objCurrencyResult.setSuccess(false);

								}
					}
				}
				
		
				
				sDynamicQuery="select * from vw_get_pandl_statment_grd_tot_query_sheet2_store("+compCode61+", 'P','"+compCode2+"','"+compCode5+"', 'C','"+compCode5+"')";
				
				 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
				
				
				
				
				
				
				
				
				splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);
				
				for(Map row:splPLList){
					jdbcTemplate.update(ProfitAndLossStateQueryUtil.savemonthwise, new Object[] { row.get("mon"),row.get("yr"),row.get("category"),row.get("amt"),objAccountingYearCloseBean.getCompany(),userDetails.getUserId()});
				}
			



		} catch (Exception e) {
e.printStackTrace();
			

		}

		return objCurrencyResult;
	}
	
	
	   private static String[] pushDataToArray(String[] array, String newData) {
	        if (array[0]==null) {
	        	array[0]=newData;
	            return new String[]{newData};
	        } else {
	            String[] newArray = Arrays.copyOf(array, array.length + 1);
	            newArray[array.length] = newData;
	            return newArray;
	        }
	    }
	   
	   
	   @Override
		public ProfitLossStateResultBean  countcheckaccount(ProfitAndLossStateBean objBalanceSheetBean) {
		

			
			List<Map<String,Object>> splPLList = new ArrayList<>();
			String	sDynamicQuery =null;
			String	sDynamicQuery1 =null;
			List headerList = new ArrayList<>();
			ProfitLossStateResultBean bean=new ProfitLossStateResultBean();
			String sMessage = "";
			try {
				
				String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
				String compCode5 = "";
				if (companyCodes5.length > 1) {
					for (int i = 0; i < companyCodes5.length; i++) {
						if (compCode5 == "") {
							compCode5 = "'" + companyCodes5[i] + "'";
						} else {
							compCode5 += "," + "'" + companyCodes5[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes5.length; i++) {
						compCode5 = "'" + companyCodes5[i] + "'";
					}
				}	
					
				String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}	
				
				
				String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
				String compCode2 = "";
				if (companyCodes2.length > 1) {
					for (int i = 0; i < companyCodes2.length; i++) {
						if (compCode2== "") {
							compCode2 = "'" + companyCodes2[i] + "'";
						} else {
							compCode2 += "," + "'" + companyCodes2[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes2.length; i++) {
						compCode2 = "'" + companyCodes2[i] + "'";
					}
				}	
				
				String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
				String compCode1 = "";
				if (companyCodes1.length >=1) {
					for (int i = 0; i < companyCodes1.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes1[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes1[i] + "'";
						}
					}
				} /*else {
					for (int i = 0; i < companyCodes1.length; i++) {
						compCode1 = "'" + companyCodes1[i] + "'";
					}
				}	*/
				
				String companyCodes6[] = objBalanceSheetBean.getCompany().split(",");
				String compCode6 = "";
				if (companyCodes6.length > 1) {
					for (int i = 0; i < companyCodes6.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes6[i] + "'";
						} else {
							compCode6 += "," + "'" + companyCodes6[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes6.length; i++) {
						compCode6 = "'" + companyCodes6[i] + "'";
					}
				}	
				
				for (int i = 0; i < companyCodes1.length; i++) {
					String wherecond="Select"+companyCodes1[i];
					
				}
				
				String header = "";
				String headerList1[] = objBalanceSheetBean.getSector().split(",");
				String weekdate="";
				//headerList.add(port);
				//compCode2.trim().equalsIgnoreCase("");
				
				if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
				}else if(!compCode2.equalsIgnoreCase("''")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
				}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
				}else if(!compCode5.equalsIgnoreCase("''")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
				}
				//jdbcTemplate.execute(weekdate);
				String weekdate1="";
				if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}
	             
				
				String str = "";
				//String headers = (String.join(" numeric, ", headerList));
			
					//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
					
					String whereCond ="";
					String whereCond1="";
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode6+")  ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.month in ("+compCode5+") and  extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode6+")        ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month in ("+compCode5+")  and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode6+") ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond=
						"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
						
						//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					
					
					
					if(whereCond.equalsIgnoreCase("")){
						whereCond="WHERE ";
						//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
						whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
					}
					
					
					if(compCode1.equalsIgnoreCase("''")){
						String companyCodes10 = jdbcTemplate.queryForObject(
								"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int j = 0; j < companyCodes11.length; j++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[j] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[j] + "'";
								}
							}
						}
						
						
					}
					
					
					for(int i=0;i<headerList1.length;i++){
						if (str == "") {
							str = '"' + headerList1[i].toString() +'"'+" numeric";
						} else {
							str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
						}
						//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
					
				sDynamicQuery=
				 ""
				 + "SELECT distinct count(*) "
				 + "FROM general_ledger gl "
				 + "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				 + "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
				 + "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
				 + "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
				 + "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
				 + whereCond
				 + "AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '7%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%') and null_or_empty(sg.pl_groupname)=true";
			
				
				sDynamicQuery1=
						 ""
						 + "SELECT distinct string_agg(distinct gl.account_head||'-'||sg.acct_head_name,',')  as accountname "
						 + "FROM general_ledger gl "
						 + "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
						 + "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
						 + "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
						 + "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
						 + "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
						 + whereCond
						 + "AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '7%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%') and null_or_empty(sg.pl_groupname)=true";
				
				
				
				}
					
					int count=jdbcTemplate.queryForObject(sDynamicQuery,new Object[]{ },Integer.class);
					String account=jdbcTemplate.queryForObject(sDynamicQuery1,new Object[]{ },String.class);
					
					System.out.println("The account code have not group name :" +  sDynamicQuery1);
					System.out.println("The given account code have not group name :" +  account);
					
					if(count>0){
						sMessage = "A/C Group name is not mapped with the A/C head("+account+"). Please update in A/C head master";
						
						



					}
					
					bean.setMessgage(sMessage);
					
				
				
				System.out.println("Sector wise account group check: "+sDynamicQuery);
				
				
						
				
					//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
					splPLList = jdbcTemplate.queryForList(sDynamicQuery);
				
					bean.setMessgage(sMessage);
			} catch (Exception e) {

			}
			return bean;
		}
		
		
		
		@Override
		public ProfitLossStateResultBean  countcheckaccountvoyage(ProfitAndLossStateBean objBalanceSheetBean) {
		

			
			List<Map<String,Object>> splPLList = new ArrayList<>();
			String	sDynamicQuery =null;
			String	sDynamicQuery1 =null;
			List headerList = new ArrayList<>();
			ProfitLossStateResultBean bean=new ProfitLossStateResultBean();
			String sMessage = "";
			try {
				
				String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
				String compCode5 = "";
				if (companyCodes5.length > 1) {
					for (int i = 0; i < companyCodes5.length; i++) {
						if (compCode5 == "") {
							compCode5 = "'" + companyCodes5[i] + "'";
						} else {
							compCode5 += "," + "'" + companyCodes5[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes5.length; i++) {
						compCode5 = "'" + companyCodes5[i] + "'";
					}
				}	
					
				String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}	
				
				
				String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
				String compCode2 = "";
				if (companyCodes2.length > 1) {
					for (int i = 0; i < companyCodes2.length; i++) {
						if (compCode2== "") {
							compCode2 = "'" + companyCodes2[i] + "'";
						} else {
							compCode2 += "," + "'" + companyCodes2[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes2.length; i++) {
						compCode2 = "'" + companyCodes2[i] + "'";
					}
				}	
				
				String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
				String compCode1 = "";
				if (companyCodes1.length >=1) {
					for (int i = 0; i < companyCodes1.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes1[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes1[i] + "'";
						}
					}
				} /*else {
					for (int i = 0; i < companyCodes1.length; i++) {
						compCode1 = "'" + companyCodes1[i] + "'";
					}
				}	*/
				
				String companyCodes6[] = objBalanceSheetBean.getCompany().split(",");
				String compCode6 = "";
				if (companyCodes6.length > 1) {
					for (int i = 0; i < companyCodes6.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes6[i] + "'";
						} else {
							compCode6 += "," + "'" + companyCodes6[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes6.length; i++) {
						compCode6 = "'" + companyCodes6[i] + "'";
					}
				}	
				
				for (int i = 0; i < companyCodes1.length; i++) {
					String wherecond="Select"+companyCodes1[i];
					
				}
				
				String header = "";
				String headerList1[] = objBalanceSheetBean.getSector().split(",");
				String weekdate="";
				//headerList.add(port);
				//compCode2.trim().equalsIgnoreCase("");
				
				if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
				}else if(!compCode2.equalsIgnoreCase("''")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
				}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
				}else if(!compCode5.equalsIgnoreCase("''")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
				}
				//jdbcTemplate.execute(weekdate);
				String weekdate1="";
				if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}
	             
				
				String str = "";
				//String headers = (String.join(" numeric, ", headerList));
			
					//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
					
					String whereCond ="";
					String whereCond1="";
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode6+")  ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.month in ("+compCode5+") and  extract(month from gl.ledger_dt) in ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode6+")        ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month in ("+compCode5+")  and  extract(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode6+") ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond=
						"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
						
						//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					
					
					
					if(whereCond.equalsIgnoreCase("")){
						whereCond="WHERE ";
						//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
						whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
					}
					
					
					if(compCode1.equalsIgnoreCase("''")){
						String companyCodes10 = jdbcTemplate.queryForObject(
								"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int j = 0; j < companyCodes11.length; j++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[j] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[j] + "'";
								}
							}
						}
						
						
					}
					
					
					for(int i=0;i<headerList1.length;i++){
						if (str == "") {
							str = '"' + headerList1[i].toString() +'"'+" numeric";
						} else {
							str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
						}
						//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
					
				sDynamicQuery=
						""
								 + "SELECT distinct count(*)   FROM general_ledger gl  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
								 + "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
								 + "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id  "
								 + whereCond
								 + " and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '7%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%') "
								 + "and null_or_empty(sg.pl_groupname)=true";
			
			
				
				sDynamicQuery1=
						 ""
								 + "SELECT distinct string_agg(distinct gl.account_head||'-'||sg.acct_head_name,',') as accountname   FROM general_ledger gl  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
								 + "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
								 + "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id  "
								 + whereCond
								 + " and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%' or sg.acct_head_code like '6%' or sg.acct_head_code like '7%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%') "
								 + "and null_or_empty(sg.pl_groupname)=true";
				
				
				
				}
					
					int count=jdbcTemplate.queryForObject(sDynamicQuery,new Object[]{ },Integer.class);
					String account=jdbcTemplate.queryForObject(sDynamicQuery1,new Object[]{ },String.class);
					
					System.out.println("The account code have not group name :" +  sDynamicQuery1);
					System.out.println("The given account code have not group name :" +  account);
					
					if(count>0){
						sMessage = "A/C Group name is not mapped with the A/C head("+account+"). Please update in A/C head master";
						
						



					}
					
					bean.setMessgage(sMessage);
					
				
				
				System.out.println("Voyage wise account group check: "+sDynamicQuery);
				
				
						
				
					//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
					splPLList = jdbcTemplate.queryForList(sDynamicQuery);
				
					bean.setMessgage(sMessage);
			} catch (Exception e) {

			}
			return bean;
		}
	   

	
	private void sendMail(AccountingYearCloseBean customerMasterBean, String userId,String groupCode) {
		String mailid = "";
		String bodytext = "";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String query="";
            String shortname="";
            String date="";
            String query1="";
            String query4 = " set datestyle to DMY" ;
          
			jdbcTemplate.execute(query4);
            query="select short_name from company_master where company_code='"+groupCode+"'";
            query1="select to_char(created_dt,'dd/mm/yyyy HH24:MI:SS') from closing_account where fromdate='"+customerMasterBean.getFromdate()+"' and company_code='"+groupCode+"'";
			
            shortname = jdbcTemplate.queryForObject(query, String.class);
            date=jdbcTemplate.queryForObject(query1, String.class);
            
            mailid = "appsupport@marsaocean.com"; 
        	String[] to = {"support@paragondynamics.in"};
           
        	String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
		//	email.setCcEmailAddress(toCCMailIds);
		//	email.setBccEmailAddress(BCC);
			email.setSubject("MARSALINER SYSTEM ACCOUNTING PERIOD - CREATE :(" + groupCode+"-"+shortname + ")");

			StringBuffer sb = new StringBuffer();
			String path1 = "";

			sb.append("<html><body>");
			sb.append("<div>Dear Team,</div><br><br>");

			sb.append(
					"<div style=\"width:100%\">" + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">COMPANY NAME</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">FORM DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">TO DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CREATED BY</th>"
                    + "</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + groupCode+"-"+shortname + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerMasterBean.getFromdate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerMasterBean.getTodate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> ADD </td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + date + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">"
					+ userId+"-" +CommonUtil.returnEmptyForNull(userDetails.getUsername()) + "</td>";
			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;

			sb.append(trTag);
			
			sb.append("</tbody>");
			
			sb.append("</table>");
			sb.append("</body>");
			sb.append("\n\n\n\n\n Thanks,\n Team - marsashipping");
			sb.append("</table></body></html>");

			email.setBodyHtml(sb.toString());
		MailUtility.sendMail(email, path);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	//Cumulative Start//

		@Override
			public List <Map<String,Object>>  getReportPLsectorcompExcelCumulative(ProfitAndLossStateBean objBalanceSheetBean) {
			

				
				List<Map<String,Object>> splPLList = new ArrayList<>();
				String	sDynamicQuery =null;
				List headerList = new ArrayList<>();
				
				try {
					
					
					String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
					String compCode5 = "";
					if (companyCodes5.length > 1) {
						for (int i = 0; i < companyCodes5.length; i++) {
							if (compCode5 == "") {
								compCode5 = "'" + companyCodes5[i] + "'";
							} else {
								compCode5 += "," + "'" + companyCodes5[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes5.length; i++) {
							compCode5 = "'" + companyCodes5[i] + "'";
						}
					}	
					
						
					String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
					String compCode = "";
					if (companyCodes.length > 1) {
						for (int i = 0; i < companyCodes.length; i++) {
							if (compCode == "") {
								compCode = "'" + companyCodes[i] + "'";
							} else {
								compCode += "," + "'" + companyCodes[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes.length; i++) {
							compCode = "'" + companyCodes[i] + "'";
						}
					}	
					
					
					String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
					String compCode2 = "";
					if (companyCodes2.length > 1) {
						for (int i = 0; i < companyCodes2.length; i++) {
							if (compCode2== "") {
								compCode2 = "'" + companyCodes2[i] + "'";
							} else {
								compCode2 += "," + "'" + companyCodes2[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes2.length; i++) {
							compCode2 = "'" + companyCodes2[i] + "'";
						}
					}	
					
					String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
					String compCode1 = "";
					if (companyCodes1.length >=1) {
						for (int i = 0; i < companyCodes1.length; i++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes1[i] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes1[i] + "'";
							}
						}
					} /*else {
						for (int i = 0; i < companyCodes1.length; i++) {
							compCode1 = "'" + companyCodes1[i] + "'";
						}
					}	*/
					
					
					String companyCodes6[] = objBalanceSheetBean.getCompany().split(",");
					String compCode6 = "";
					if (companyCodes6.length > 1) {
						for (int i = 0; i < companyCodes6.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes6[i] + "'";
							} else {
								compCode6 += "," + "'" + companyCodes6[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes6.length; i++) {
							compCode6 = "'" + companyCodes6[i] + "'";
						}
					}	
					
					
					
					for (int i = 0; i < companyCodes1.length; i++) {
						String wherecond="Select"+companyCodes1[i];
						
					}
					
					String header = "";
					String headerList1[] = objBalanceSheetBean.getSector().split(",");
					
					
					String whereCond = "";
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="pl.year in ("+compCode2+") and trim(v.company_wise) in ("+compCode6+") ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond=" pl.month in ("+compCode5+")  and trim(v.company_wise) in ("+compCode6+")  ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond=" pl.year in ("+compCode2+") AND pl.month <= ("+compCode5+")   and trim(v.company_wise) in ("+compCode6+")";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in("+compCode2+") AND EXTRACT(month from l.sailing_dt) in("+compCode5+")"
								+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
								+ "	AND "
								+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
								
								+ " "
								+ "	AND "
								+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
								+ "	AND "
								+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";
						//+ "  AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND"
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
								+ "	AND "
								+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
								+ " "
								+ "	AND "
								+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
								+ "	AND "
								+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";
							//	"WHERE EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(YEAR FROM l.sailing_dt) in("+compCode2+") "
								+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
								+ "	AND "
								+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) "
								+ " "
								+ "	AND "
								+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
								+ "	AND "
								+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND";
								//+ "  AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND";
					}
					
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(month from l.sailing_dt) in("+compCode5+")"
								+ "  AND  (l.sailing_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
								+ "	AND "
								+ "	l.sailing_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) "
								+ " "
								+ "	AND "
								+ "	(v.sch_start_date >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
								+ "	AND "
								+ "	v.sch_end_date <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND";
						//+ " AND EXTRACT(WEEK from l.sailing_dt) in ("+compCode+") AND"; 
					}
					
					//headerList.add(port);
					
					if(whereCond.equalsIgnoreCase("")){
						whereCond="WHERE ";
						
					}
					
					if(compCode1.equalsIgnoreCase("''")){
						String companyCodes10 = jdbcTemplate.queryForObject(
								"select distinct string_agg(replace(sector_group_name,' ', '_'),',') sector from sector_group_master", String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int i = 0; i < companyCodes11.length; i++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[i] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[i] + "'";
								}
							}
						}
						
						
					}
					
					String str = "";
					//String headers = (String.join(" numeric, ", headerList));
					
					for(int i=0;i<headerList1.length;i++){
						if (str == "") {
							str = '"' + headerList1[i].toString() +'"'+" numeric";
						} else {
							str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
						}
						//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
					sDynamicQuery=
					""
					+ "select * from crosstab($$"
					+ "SELECT 	  distinct 'volume_teus' AS category,replace(sgm.sector_group_name ,' ', '_') as sector,       SUM(no_of_teus) AS value     FROM loading_summary l "
					+ "INNER JOIN voyage v ON v.voyage_id = l.voyage_id "
					+ "INNER JOIN sector_master s ON s.sector_code = v.sector_id "
					+ "inner join pl_completed_voyages pl on pl.voyage_no = l.voyage_id "
					+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
					+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					+ "where l.slot_code ='BA1000' "
					+ " and "
					+ whereCond
					+ " and v.sector_id in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm ))    GROUP BY sgm.sector_group_name "
					+ " "
					+ "union all "
					+ " "
					+ "select category,replace(sector,' ', '_') sector, sum(third_party) value from( "
					+ "SELECT 	  sgm.sector_group_name as sector,  'no_of_own_vye' AS category,v.voyage_id,       CASE WHEN "
					//+ "(v.third_party = 'S' and 
					+ " vessel_optr ='MARSALINER'" 
					//+ ") "
					+ " THEN coalesce(count(distinct v.voyage_id), 0) ELSE 0 END as third_party "
					+ "FROM voyage v "
					+ "LEFT OUTER JOIN loading_summary l ON v.voyage_id = l.voyage_id "
					+ "INNER JOIN sector_master s ON s.sector_code = v.sector_id "
					+ "inner join pl_completed_voyages pl on pl.voyage_no = v.voyage_id "
					+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
					+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					+ "WHERE "
					+ whereCond
					+ " AND    v.sector_id in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) group by sector, category, v.third_party, v.voyage_id) b  group by sector, category "
					+ " "
					+ "union all "
					+ " "
					+ "select category,replace(sector,' ', '_') sector, sum(third_party) value from( "
					+ "SELECT 	  sgm.sector_group_name as sector,  'no_of_3rd_party_vye' AS category,v.voyage_id,       CASE WHEN "
					//+ "(v.third_party = 'T' and 
					+ " vessel_optr !='MARSALINER'" 
					//+ ") 
					+ " THEN coalesce(count(distinct v.voyage_id), 0) ELSE 0 END as third_party "
					+ "FROM voyage v "
					+ "LEFT OUTER JOIN loading_summary l ON v.voyage_id = l.voyage_id "
					+ "INNER JOIN sector_master s ON s.sector_code = v.sector_id "
					+ "inner join pl_completed_voyages pl on pl.voyage_no = v.voyage_id "
					+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
					+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					+ "WHERE "
					+ whereCond
					+ " AND    v.sector_id in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) group by sector, category, v.third_party, v.voyage_id) b  group by sector, category $$,  "
					+ "  $$"
					+ "select unnest('{" + String.join(",", headerList1) + "}'::text[])"
					+ "						$$ )"
					+ "AS ct (category varchar," + (String.join(" numeric, ", str+"")) + ");";
					
					
					
					
					
					
					
					
					
					}
					
					System.out.println("Cumulative Sector wise completion volume tues : "+sDynamicQuery);
							
					
						//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
						splPLList = jdbcTemplate.queryForList(sDynamicQuery);
					

				} catch (DataAccessException e) {

				}
				return splPLList;
			}
			
			
			
			



		@Override
			public List <Map<String,Object>>  getReportPLincsectorcompExcelCumulative(ProfitAndLossStateBean objBalanceSheetBean) {
			

				
				List<Map<String,Object>> splPLList = new ArrayList<>();
				String	sDynamicQuery =null;
				String sDynamicQueryTemp=null;
				List headerList = new ArrayList<>();
				
				try {
					
					String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
					String compCode5 = "";
					if (companyCodes5.length > 1) {
						for (int i = 0; i < companyCodes5.length; i++) {
							if (compCode5 == "") {
								compCode5 = "'" + companyCodes5[i] + "'";
							} else {
								compCode5 += "," + "'" + companyCodes5[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes5.length; i++) {
							compCode5 = "'" + companyCodes5[i] + "'";
						}
					}	
						
					String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
					String compCode = "";
					if (companyCodes.length > 1) {
						for (int i = 0; i < companyCodes.length; i++) {
							if (compCode == "") {
								compCode = "'" + companyCodes[i] + "'";
							} else {
								compCode += "," + "'" + companyCodes[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes.length; i++) {
							compCode = "'" + companyCodes[i] + "'";
						}
					}	
					
					
					String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
					String compCode2 = "";
					if (companyCodes2.length > 1) {
						for (int i = 0; i < companyCodes2.length; i++) {
							if (compCode2== "") {
								compCode2 = "'" + companyCodes2[i] + "'";
							} else {
								compCode2 += "," + "'" + companyCodes2[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes2.length; i++) {
							compCode2 = "'" + companyCodes2[i] + "'";
						}
					}	
					
					String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
					String compCode1 = "";
					if (companyCodes1.length >=1) {
						for (int i = 0; i < companyCodes1.length; i++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes1[i] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes1[i] + "'";
							}
						}
					} /*else {
						for (int i = 0; i < companyCodes1.length; i++) {
							compCode1 = "'" + companyCodes1[i] + "'";
						}
					}	*/
					
					String companyCodes6[] = objBalanceSheetBean.getCompany().split(",");
					String compCode6 = "";
					if (companyCodes6.length > 1) {
						for (int i = 0; i < companyCodes6.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes6[i] + "'";
							} else {
								compCode6 += "," + "'" + companyCodes6[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes6.length; i++) {
							compCode6 = "'" + companyCodes6[i] + "'";
						}
					}	
					
					for (int i = 0; i < companyCodes1.length; i++) {
						String wherecond="Select"+companyCodes1[i];
						
					}
					
					String header = "";
					String headerList1[] = objBalanceSheetBean.getSector().split(",");
					String weekdate="";
					//headerList.add(port);
					//compCode2.trim().equalsIgnoreCase("");
					
					if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
					}else if(!compCode2.equalsIgnoreCase("''")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
					}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
					}else if(!compCode5.equalsIgnoreCase("''")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
					}
					//jdbcTemplate.execute(weekdate);
					String weekdate1="";
					if(!weekdate.equalsIgnoreCase("")){
					 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
					}
		             
					
					String str = "";
					//String headers = (String.join(" numeric, ", headerList));
				
						//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
						
						String whereCond ="";
						String whereCond1="";
						if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
							whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode6+")  ";
						}
						
						if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
							whereCond="WHERE pl.month <= ("+compCode5+") and  extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode6+")        ";
						}
						
						if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
							whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month <= ("+compCode5+")  and  extract(month from gl.ledger_dt) <= ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode6+") ";
						}
						
						if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
							whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode6+")  ";
						}
						
						if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
							whereCond1="WHERE extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode6+")        ";
						}
						
						if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
							whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) <= ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode6+") ";
						}
						
						if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							whereCond=
							"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
							+ "	AND "
							+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
							//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
									
						}
						
						
						if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
							+ "	AND "
							+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
							
							//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
									
						}
						
						
						if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
							+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
							+ "	AND "
							+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
							//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
									
						}
						
						if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							whereCond="WHERE EXTRACT(month from gl.ledger_dt) <= ("+compCode5+")"
							+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
							+ "	AND "
							+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
						   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
									
						}
						
						
						
						
						
						if(whereCond.equalsIgnoreCase("")){
							whereCond="WHERE ";
							//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
							whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
						}
						
						
						if(compCode1.equalsIgnoreCase("''")){
							String companyCodes10 = jdbcTemplate.queryForObject(
									"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
							String companyCodes11[]=companyCodes10.split(",");
							headerList1=companyCodes10.split(",");
							if (companyCodes11.length > 1) {
								for (int j = 0; j < companyCodes11.length; j++) {
									if (compCode1 == "") {
										compCode1 = "'" + companyCodes11[j] + "'";
									} else {
										compCode1+= "," + "'" + companyCodes11[j] + "'";
									}
								}
							}
							
							
						}
						
						
				/*		for(int i=0;i<headerList1.length;i++){
							if (str == "") {
								str = '"' + headerList1[i].toString() +'"'+" numeric";
							} else {
								str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
							}
							//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
						
					sDynamicQuery=
					""
					+ "SELECT * FROM crosstab(    $$with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no FROM general_ledger gl "
					+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
					+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
					+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
					+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
					+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					+ whereCond
					+ " AND sg.pl_groupname !='ROB INC' AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%')  "
					+ " union"
					+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
					+ " FROM general_ledger gl "
					+ "  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
					+ " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
					+ " inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
					+ " inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					+  whereCond1
					+ " AND sg.pl_groupname='ROB INC'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%')"
					+ ")"
					+ "select row_name1,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by  row_name1, category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 $$,   $$"
					+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
					+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
					
					""
					+ "SELECT * FROM crosstab(    $$with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1,sector_code AS category, debit, credit, gl.sl_no FROM general_ledger gl "
					//+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
					+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code  "
					+ whereCond
					+ "AND sector_code IN ("+compCode1+") and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%') "
					//+ "GROUP BY  sector_code,gl.account_head, sg.pl_groupname,gl.particulars,gl.ledger_dt,gl.voyage_code, credit, debit HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 ORDER BY  sg.pl_groupname, sector_code,gl.account_head,gl.voyage_code,gl.particulars,gl.ledger_dt 
					+ " ) "
					+ "select row_name1,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by  row_name1, category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 $$,   $$"
					+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
					+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
					
					
					
					
					
					}*/
						
					
					
					
					sDynamicQuery="select * from vw_get_pandl_statment_query("+compCode6+", 'I', "+compCode2+","+compCode5+", 'C',"+compCode5+")";
					
					 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
					 
						System.out.println("Cumulative Sector wise completion income : "+sDynamicQuery);

							
					
						//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
						splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);
					

				} catch (Exception e) {
e.printStackTrace();
				}
				return splPLList;
			}
			
			
			
			
			
			

		@Override
			public List <Map<String,Object>>  getReportPLexpsectorcompExcelCumulative(ProfitAndLossStateBean objBalanceSheetBean) {
			

				
				List<Map<String,Object>> splPLList = new ArrayList<>();
				String	sDynamicQuery =null;
				String sDynamicQueryTemp=null;
				List headerList = new ArrayList<>();
				
				
				
				try {
					
					String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
					String compCode5 = "";
					if (companyCodes5.length > 1) {
						for (int i = 0; i < companyCodes5.length; i++) {
							if (compCode5 == "") {
								compCode5 = "'" + companyCodes5[i] + "'";
							} else {
								compCode5 += "," + "'" + companyCodes5[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes5.length; i++) {
							compCode5 = "'" + companyCodes5[i] + "'";
						}
					}	
						
					String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
					String compCode = "";
					if (companyCodes.length > 1) {
						for (int i = 0; i < companyCodes.length; i++) {
							if (compCode == "") {
								compCode = "'" + companyCodes[i] + "'";
							} else {
								compCode += "," + "'" + companyCodes[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes.length; i++) {
							compCode = "'" + companyCodes[i] + "'";
						}
					}	
					
					
					String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
					String compCode2 = "";
					if (companyCodes2.length > 1) {
						for (int i = 0; i < companyCodes2.length; i++) {
							if (compCode2== "") {
								compCode2 = "'" + companyCodes2[i] + "'";
							} else {
								compCode2 += "," + "'" + companyCodes2[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes2.length; i++) {
							compCode2 = "'" + companyCodes2[i] + "'";
						}
					}	
					
					String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
					String compCode1 = "";
					if (companyCodes1.length >=1) {
						for (int i = 0; i < companyCodes1.length; i++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes1[i] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes1[i] + "'";
							}
						}
					} /*else {
						for (int i = 0; i < companyCodes1.length; i++) {
							compCode1 = "'" + companyCodes1[i] + "'";
						}
					}	*/
					
					String companyCodes6[] = objBalanceSheetBean.getCompany().split(",");
					String compCode6 = "";
					if (companyCodes6.length > 1) {
						for (int i = 0; i < companyCodes6.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes6[i] + "'";
							} else {
								compCode6 += "," + "'" + companyCodes6[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes6.length; i++) {
							compCode6 = "'" + companyCodes6[i] + "'";
						}
					}	
					
					for (int i = 0; i < companyCodes1.length; i++) {
						String wherecond="Select"+companyCodes1[i];
						
					}
					
					String whereCond = "";
					String whereCond1="";
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode6+")       ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.month <= ("+compCode5+") and  extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode6+")       ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month <= ("+compCode5+")  and  extract(month from gl.ledger_dt) <= ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode6+") ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode6+")       ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond1="WHERE extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode6+")       ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) <= ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode6+") ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond=
						"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
						
						//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(month from gl.ledger_dt) <= ("+compCode5+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					String header = "";
					String headerList1[] = objBalanceSheetBean.getSector().split(",");
					
					//headerList.add(port);
					String weekdate="";
					if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
					}else if(!compCode2.equalsIgnoreCase("''")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
					}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
					}else if(!compCode5.equalsIgnoreCase("''")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
					}
					//jdbcTemplate.execute(weekdate);
					String weekdate1="";
					if(!weekdate.equalsIgnoreCase("")){
					 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
					}
		             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
					
					
					if(whereCond.equalsIgnoreCase("")){
						whereCond="WHERE ";
					//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
						whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
					}
					
					if(compCode1.equalsIgnoreCase("''")){
						String companyCodes10 = jdbcTemplate.queryForObject(
								"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int j = 0; j < companyCodes11.length; j++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[j] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[j] + "'";
								}
							}
						}
						
						
					}
					
					String str = "";
					//String headers = (String.join(" numeric, ", headerList));
					
				/*	for(int i=0;i<headerList1.length;i++){
						if (str == "") {
							str = '"' + headerList1[i].toString() +'"'+" numeric";
						} else {
							str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
						}
						//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
					sDynamicQuery=
					
					""
					+ "SELECT * FROM crosstab(    $$with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no FROM general_ledger gl "
					+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
					+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
					+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
					+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
					+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					+ whereCond
					+ " AND sg.pl_groupname !='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%') "
					+ " union"
					+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
					+ " FROM general_ledger gl "
					+ "  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
					+ " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
					+ " inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
					+ " inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					+  whereCond1
					+ " AND sg.pl_groupname='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%')"
					+ " )"
					+ "select row_name1,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by  row_name1, category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 $$,   $$"
					+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
					+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
					
					
					
					
					
					}*/
					
					sDynamicQuery="select * from vw_get_pandl_statment_query("+compCode6+", 'E', "+compCode2+","+compCode5+", 'C',"+compCode5+")";
					
					 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
					
					System.out.println("Cumulative Sector wise completion expense : "+sDynamicQuery);
							
					
						//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
						splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);
					

				} catch (DataAccessException e) {

				}
				return splPLList;
			}
			
			
			
			
		@Override
			public List <Map<String,Object>>  getReportPLinctotectorcompsecCumulative(ProfitAndLossStateBean objBalanceSheetBean) {
			

				
				List<Map<String,Object>> splPLList = new ArrayList<>();
				String	sDynamicQuery =null;
				List headerList = new ArrayList<>();
				
				try {
					String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
					String compCode6 = "";
					if (companyCodes6.length > 1) {
						for (int i = 0; i < companyCodes6.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes6[i] + "'";
							} else {
								compCode6 += "," + "'" + companyCodes6[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes6.length; i++) {
							compCode6 = "'" + companyCodes6[i] + "'";
						}
					}	
					
					
					String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
					String compCode5 = "";
					if (companyCodes5.length > 1) {
						for (int i = 0; i < companyCodes5.length; i++) {
							if (compCode5 == "") {
								compCode5 = "'" + companyCodes5[i] + "'";
							} else {
								compCode5 += "," + "'" + companyCodes5[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes5.length; i++) {
							compCode5 = "'" + companyCodes5[i] + "'";
						}
					}	
						
					String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
					String compCode = "";
					if (companyCodes.length > 1) {
						for (int i = 0; i < companyCodes.length; i++) {
							if (compCode == "") {
								compCode = "'" + companyCodes[i] + "'";
							} else {
								compCode += "," + "'" + companyCodes[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes.length; i++) {
							compCode = "'" + companyCodes[i] + "'";
						}
					}	
					
					
					String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
					String compCode2 = "";
					if (companyCodes2.length > 1) {
						for (int i = 0; i < companyCodes2.length; i++) {
							if (compCode2== "") {
								compCode2 = "'" + companyCodes2[i] + "'";
							} else {
								compCode2 += "," + "'" + companyCodes2[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes2.length; i++) {
							compCode2 = "'" + companyCodes2[i] + "'";
						}
					}	
					
					String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
					String compCode1 = "";
					if (companyCodes1.length >=1) {
						for (int i = 0; i < companyCodes1.length; i++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes1[i] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes1[i] + "'";
							}
						}
					} /*else {
						for (int i = 0; i < companyCodes1.length; i++) {
							compCode1 = "'" + companyCodes1[i] + "'";
						}
					}	*/
					
					String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
					String compCode61 = "";
					if (companyCodes61.length > 1) {
						for (int i = 0; i < companyCodes61.length; i++) {
							if (compCode61 == "") {
								compCode61 = "'" + companyCodes61[i] + "'";
							} else {
								compCode61 += "," + "'" + companyCodes61[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes61.length; i++) {
							compCode61 = "'" + companyCodes61[i] + "'";
						}
					}	
					
					for (int i = 0; i < companyCodes1.length; i++) {
						String wherecond="Select"+companyCodes1[i];
						
					}
					
					String header = "";
					String headerList1[] = objBalanceSheetBean.getSector().split(",");
					
					//headerList.add(port);
					String weekdate="";
					if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
								weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
								}else if(!compCode2.equalsIgnoreCase("''")){
									weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
								}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
									weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
								}else if(!compCode5.equalsIgnoreCase("''")){
									weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
								}
								//jdbcTemplate.execute(weekdate);
								String weekdate1="";
								if(!weekdate.equalsIgnoreCase("")){
								 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
								}
		             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
					
					String str = "";
					String whereCond = "";
					String whereCond1="";
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.month <= ("+compCode5+") and  extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month <= ("+compCode5+")  and  extract(month from gl.ledger_dt) <= ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond1="WHERE extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) <= ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond=
						"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
						
						//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(month from gl.ledger_dt) <= ("+compCode5+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					
					
					
					if(whereCond.equalsIgnoreCase("")){
						whereCond="WHERE ";
						//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
						whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
					}
					
					
					if(compCode1.equalsIgnoreCase("''")){
						String companyCodes10 = jdbcTemplate.queryForObject(
								"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int i = 0; i < companyCodes11.length; i++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[i] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[i] + "'";
								}
							}
						}
						
						
					}
					//String headers = (String.join(" numeric, ", headerList));
					
					//for(int i=0;i<headerList1.length;i++){
					
						//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
						sDynamicQuery=
						" with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no FROM general_ledger gl "
						+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
						+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
						+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
						+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
						+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
						+ whereCond
						+ " AND sg.pl_groupname !='ROB INC'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%')  "
						+ " union"
						+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
						+ " FROM general_ledger gl "
						+ "  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
						+ " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
						+ " inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
						+ " inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
						+  whereCond1
						+ " AND sg.pl_groupname='ROB INC'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%')"
						+ ")"
						+ "select '' as row_name,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0";

						
					/*	+ "with a as(SELECT sector_code AS category, "
						+ "(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
						+ "FROM general_ledger gl LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head  inner JOIN "
						+ "profit_loss_vsl_servise_gfs_group_names sg ON sg.acct_head_code = gl.account_head  inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
						+ whereCond
						+ ""
						+ " AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         "
						+ "WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'             AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')          "
						+ whereCond1
						+ " )      "
						+ " AND sector_code IN ("+compCode1+") "
						+ " and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%') "
						+ " GROUP BY sector_code  HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER by sector_code)"
						+ " select * from a where category IN ("+compCode1+")";*/
				//	}
					
					System.out.println("Cumulative Sector wise completion income tot : "+sDynamicQuery);
							
					
						//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
						splPLList = jdbcTemplate.queryForList(sDynamicQuery);
					

				} catch (DataAccessException e) {

				}
				return splPLList;
			}
			
			
			

		@Override
			public List <Map<String,Object>>  getReportPLexptotectorcompsecCumulative(ProfitAndLossStateBean objBalanceSheetBean) {
			

				
				List<Map<String,Object>> splPLList = new ArrayList<>();
				String	sDynamicQuery =null;
				List headerList = new ArrayList<>();
				
				try {
					String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
					String compCode6 = "";
					if (companyCodes6.length > 1) {
						for (int i = 0; i < companyCodes6.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes6[i] + "'";
							} else {
								compCode6 += "," + "'" + companyCodes6[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes6.length; i++) {
							compCode6 = "'" + companyCodes6[i] + "'";
						}
					}	
					
					
					String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
					String compCode5 = "";
					if (companyCodes5.length > 1) {
						for (int i = 0; i < companyCodes5.length; i++) {
							if (compCode5 == "") {
								compCode5 = "'" + companyCodes5[i] + "'";
							} else {
								compCode5 += "," + "'" + companyCodes5[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes5.length; i++) {
							compCode5 = "'" + companyCodes5[i] + "'";
						}
					}	
						
					String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
					String compCode = "";
					if (companyCodes.length > 1) {
						for (int i = 0; i < companyCodes.length; i++) {
							if (compCode == "") {
								compCode = "'" + companyCodes[i] + "'";
							} else {
								compCode += "," + "'" + companyCodes[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes.length; i++) {
							compCode = "'" + companyCodes[i] + "'";
						}
					}	
					
					
					String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
					String compCode2 = "";
					if (companyCodes2.length > 1) {
						for (int i = 0; i < companyCodes2.length; i++) {
							if (compCode2== "") {
								compCode2 = "'" + companyCodes2[i] + "'";
							} else {
								compCode2 += "," + "'" + companyCodes2[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes2.length; i++) {
							compCode2 = "'" + companyCodes2[i] + "'";
						}
					}	
					
					String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
					String compCode1 = "";
					if (companyCodes1.length >=1) {
						for (int i = 0; i < companyCodes1.length; i++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes1[i] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes1[i] + "'";
							}
						}
					} /*else {
						for (int i = 0; i < companyCodes1.length; i++) {
							compCode1 = "'" + companyCodes1[i] + "'";
						}
					}	*/
					
					String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
					String compCode61 = "";
					if (companyCodes61.length > 1) {
						for (int i = 0; i < companyCodes61.length; i++) {
							if (compCode61 == "") {
								compCode61 = "'" + companyCodes61[i] + "'";
							} else {
								compCode61 += "," + "'" + companyCodes61[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes61.length; i++) {
							compCode61 = "'" + companyCodes61[i] + "'";
						}
					}	
					
					for (int i = 0; i < companyCodes1.length; i++) {
						String wherecond="Select"+companyCodes1[i];
						
					}
					
					String header = "";
					String headerList1[] = objBalanceSheetBean.getSector().split(",");
					
					//headerList.add(port);
					
					String weekdate="";
					if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
								weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
								}else if(!compCode2.equalsIgnoreCase("''")){
									weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
								}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
									weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
								}else if(!compCode5.equalsIgnoreCase("''")){
									weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
								}
								//jdbcTemplate.execute(weekdate);
								String weekdate1="";
								if(!weekdate.equalsIgnoreCase("")){
								 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
								}
		             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
					
					String str = "";
					//String headers = (String.join(" numeric, ", headerList));
					
					//String str = "";
					String whereCond = "";
				
					
					String whereCond1="";
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")        ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.month <= ("+compCode5+") and  extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month <= ("+compCode5+")  and  extract(month from gl.ledger_dt) <= ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")        ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond1="WHERE extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond1="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) <= ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond=
						"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
						
						//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(month from gl.ledger_dt) <= ("+compCode5+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					
					
					
					if(whereCond.equalsIgnoreCase("")){
						whereCond="WHERE ";
						//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
						whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
					}
					
					if(compCode1.equalsIgnoreCase("''")){
						
						String companyCodes10 = jdbcTemplate.queryForObject(
								"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int i = 0; i < companyCodes11.length; i++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[i] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[i] + "'";
								}
							}
						}
						
						
					}
					
						//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
						sDynamicQuery=
						" with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no FROM general_ledger gl "
						+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
						+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
						+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
						+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
						+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
						+ whereCond
						+ " AND sg.pl_groupname !='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%') "
						+ " union"
						+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
						+ " FROM general_ledger gl "
						+ "  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
						+ " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
						+ " inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
						+ " inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
						+  whereCond1
						+ " AND sg.pl_groupname='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%')"
						+ " )"
						+ "select '' as row_name,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 ";
					
					System.out.println("Cumulative Sector wise completion expense tot : "+sDynamicQuery);
							
					
						//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
						splPLList = jdbcTemplate.queryForList(sDynamicQuery);
					

				} catch (DataAccessException e) {

				}
				return splPLList;
			}
			
			
			
			


		@Override
			public String  getReportPLincexptotsectotectorcompsecCumulative(ProfitAndLossStateBean objBalanceSheetBean) {
			

				
				String splPLList = "";
				String	sDynamicQuery =null;
				List headerList = new ArrayList<>();
				String query = "set datestyle to DMY" ;
				jdbcTemplate.execute(query);
				
				try {
					String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
					String compCode6 = "";
					if (companyCodes6.length > 1) {
						for (int i = 0; i < companyCodes6.length; i++) {
							if (compCode6 == "") {
								compCode6 = "'" + companyCodes6[i] + "'";
							} else {
								compCode6 += "," + "'" + companyCodes6[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes6.length; i++) {
							compCode6 = "'" + companyCodes6[i] + "'";
						}
					}	
					
					
					String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
					String compCode5 = "";
					if (companyCodes5.length >=1) {
						for (int i = 0; i < companyCodes5.length; i++) {
							if (compCode5 == "") {
								compCode5 = "'" + companyCodes5[i] + "'";
							} else {
								compCode5 += "," + "'" + companyCodes5[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes5.length; i++) {
							compCode5 = "'" + companyCodes5[i] + "'";
						}
					}	
						
					String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
					String compCode = "";
					if (companyCodes.length > 1) {
						for (int i = 0; i < companyCodes.length; i++) {
							if (compCode == "") {
								compCode = "'" + companyCodes[i] + "'";
							} else {
								compCode += "," + "'" + companyCodes[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes.length; i++) {
							compCode = "'" + companyCodes[i] + "'";
						}
					}	
					
					
					String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
					String compCode2 = "";
					if (companyCodes2.length > 1) {
						for (int i = 0; i < companyCodes2.length; i++) {
							if (compCode2== "") {
								compCode2 = "'" + companyCodes2[i] + "'";
							} else {
								compCode2 += "," + "'" + companyCodes2[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes2.length; i++) {
							compCode2 = "'" + companyCodes2[i] + "'";
						}
					}	
					
					String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
					String compCode1 = "";
					if (companyCodes1.length >=1) {
						for (int i = 0; i < companyCodes1.length; i++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes1[i] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes1[i] + "'";
							}
						}
					} /*else {
						for (int i = 0; i < companyCodes1.length; i++) {
							compCode1 = "'" + companyCodes1[i] + "'";
						}
					}	*/
					
					String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
					String compCode61 = "";
					if (companyCodes61.length > 1) {
						for (int i = 0; i < companyCodes61.length; i++) {
							if (compCode61 == "") {
								compCode61 = "'" + companyCodes61[i] + "'";
							} else {
								compCode61 += "," + "'" + companyCodes61[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes61.length; i++) {
							compCode61 = "'" + companyCodes61[i] + "'";
						}
					}	
					
					for (int i = 0; i < companyCodes1.length; i++) {
						String wherecond="Select"+companyCodes1[i];
						
					}
					
					String header = "";
					String headerList1[] = objBalanceSheetBean.getSector().split(",");
				
					
					String whereCond = "";
					String whereCond1="";
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(v.company_wise) IN ("+compCode61+")";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(v.company_wise) IN ("+compCode61+")";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) <= ("+compCode5+") AND TRIM(v.company_wise) IN ("+compCode61+")       ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond=
						"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
						
						//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(month from gl.ledger_dt) <= ("+compCode5+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					
					String weekdate="";
					if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
								weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
								}else if(!compCode2.equalsIgnoreCase("''")){
									weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
								}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
									weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
								}else if(!compCode5.equalsIgnoreCase("''")){
									weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
								}
								//jdbcTemplate.execute(weekdate);
								String weekdate1="";
								if(!weekdate.equalsIgnoreCase("")){
								 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
								}
					
					if(whereCond.equalsIgnoreCase("")){
						whereCond="WHERE ";
						//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
						whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
					}
					
					if(compCode1.equalsIgnoreCase("''")){
						String companyCodes10 = jdbcTemplate.queryForObject(
								"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int i = 0; i < companyCodes11.length; i++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[i] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[i] + "'";
								}
							}
						}
						
						
					}
					
					sDynamicQuery = 
			
					
					""
					+ "with a as(select distinct replace(sgm.sector_group_name,' ', '_') as sector_group_name from general_ledger gl inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id "
					+ " = sm.sector_group_id INNER JOIN voyage v ON v.voyage_id = gl.voyage_code "
					+ whereCond
					+ ")"
					+ " select string_agg(sector_group_name,',') as sector from a";
						
						
						
						
					//}
					
					System.out.println("Cumulative Sector wise completion sector heading : "+sDynamicQuery);
							
					
						//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
					//splPLList = jdbcTemplate.queryForList(sDynamicQuery);
						
						
						splPLList =jdbcTemplate.queryForObject(sDynamicQuery, new Object[] { }, String.class);
					

				} catch (DataAccessException e) {

				}
				return splPLList;
			}
			
			
			
			
			

		@Override
			public List <Map<String,Object>>  getReportPLPsectCumulative(ProfitAndLossStateBean objBalanceSheetBean) {
			

				
				List<Map<String,Object>> splPLList = new ArrayList<>();
				String	sDynamicQuery =null;
				String sDynamicQueryTemp=null;
				List headerList = new ArrayList<>();
				String query = "set datestyle to DMY" ;
				jdbcTemplate.execute(query);
				double csc = 0,galex=0,sgs=0;
				
				
				
				try {
					int compCode33=0;
					String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
					String compCode5 = "";
					if (companyCodes5.length >=1) {
						for (int i = 0; i < companyCodes5.length; i++) {
							if (compCode5 == "") {
								compCode5 = "'" + companyCodes5[i] + "'";
							} else {
								compCode5 += "," + "'" + companyCodes5[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes5.length; i++) {
							compCode5 = "'" + companyCodes5[i] + "'";
						}
					}	
						
					String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
					String compCode = "";
					if (companyCodes.length > 1) {
						for (int i = 0; i < companyCodes.length; i++) {
							if (compCode == "") {
								compCode = "'" + companyCodes[i] + "'";
							} else {
								compCode += "," + "'" + companyCodes[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes.length; i++) {
							compCode = "'" + companyCodes[i] + "'";
						}
					}	
					
					
					String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
					String compCode2 = "";
					if (companyCodes2.length >=1) {
						for (int i = 0; i < companyCodes2.length; i++) {
							if (compCode2== "") {
								compCode2 = "'" + companyCodes2[i] + "'";
							} else {
								compCode2 += "," + "'" + companyCodes2[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes2.length; i++) {
							compCode2 = "'" + companyCodes2[i] + "'";
						}
					}	
					
					String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
					String compCode1 = "";
					if (companyCodes1.length >=1) {
						for (int i = 0; i < companyCodes1.length; i++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes1[i] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes1[i] + "'";
							}
						}
					} /*else {
						for (int i = 0; i < companyCodes1.length; i++) {
							compCode1 = "'" + companyCodes1[i] + "'";
						}
					}	*/
					
					String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
					String compCode61 = "";
					if (companyCodes61.length > 1) {
						for (int i = 0; i < companyCodes61.length; i++) {
							if (compCode61 == "") {
								compCode61 = "'" + companyCodes61[i] + "'";
							} else {
								compCode61 += "," + "'" + companyCodes61[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes61.length; i++) {
							compCode61 = "'" + companyCodes61[i] + "'";
						}
					}	
					
					for (int i = 0; i < companyCodes1.length; i++) {
						String wherecond="Select"+companyCodes1[i];
						
					}
					
					String whereCond = "";
					String whereCond1="";
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE (extract(year from gl.ledger_dt)) in ("+compCode2+") AND TRIM(gl.company_code) IN ("+compCode61+") AND ";
					}
					
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE extract(month from gl.ledger_dt) <= ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+") AND ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE (extract(year from gl.ledger_dt)) in ("+compCode2+") AND extract(month from gl.ledger_dt) <= ("+compCode5+")  AND TRIM(gl.company_code) IN ("+compCode61+") and  ";
					}
					
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond1="WHERE  TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") ";
					}
					
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond1="WHERE TO_CHAR(avt.completion_date::timestamp, 'MM')::numeric <  (select min(month) from pl_completed_voyages where month in ("+compCode5+")) ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond1="WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") AND TO_CHAR(avt.completion_date::timestamp, 'MM')::numeric <  (select min(month) from pl_completed_voyages where month in ("+compCode5+")) ";
					}
					
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
						
						//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(month from gl.ledger_dt) <= ("+compCode5+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					String header = "";
					String headerList1[] = objBalanceSheetBean.getSector().split(",");
					
					//headerList.add(port);
					String weekdate="";
					if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
					}else if(!compCode2.equalsIgnoreCase("''")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
					}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
					}else if(!compCode5.equalsIgnoreCase("''")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
					}
					//jdbcTemplate.execute(weekdate);
					String weekdate1="";
					if(!weekdate.equalsIgnoreCase("")){
					 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
					}
		             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
					
					
					/*if(whereCond.equalsIgnoreCase("")){
						whereCond="WHERE ";
					//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
						whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
					}*/
					
				/*	if(!compCode2.equalsIgnoreCase("''")){
						String companyCodes10 = jdbcTemplate.queryForObject(
										""
										+ "with sec as( "
										+ "select distinct sector_id   from pl_completed_voyages pcv where year in(select distinct max(year) from pl_completed_voyages where year in ("+compCode2+")) "
										+ "union "
										+ "select  distinct gl.sector_code AS sector_id from general_ledger gl "
										+ "inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(year from gl.ledger_dt)=("+compCode2+") AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") order by voyage_no ) group by gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  sector_id) "
										+ "select string_agg(sector_id,',') as sector_id from sec"
										
										, String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int j = 0; j < companyCodes11.length; j++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[j] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[j] + "'";
								}
							}
						}
						
						
					}
					
					
					
					if(!compCode5.equalsIgnoreCase("''")){
						String companyCodes10 = jdbcTemplate.queryForObject(
										""
										+ "with sec as( "
										+ "select distinct sector_id   from pl_completed_voyages pcv where month in(select distinct max(month) from pl_completed_voyages where month in("+compCode5+")) "
										+ "union "
										+ "select  distinct gl.sector_code AS sector_id from general_ledger gl "
										+ "inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(month from gl.ledger_dt) in ("+compCode5+") AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'MM')::numeric <  (select min(month) from pl_completed_voyages where month in ("+compCode5+")) order by voyage_no ) group by gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  sector_id) "
										+ "select string_agg(sector_id,',') as sector_id from sec"
										
										, String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int j = 0; j < companyCodes11.length; j++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[j] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[j] + "'";
								}
							}
						}
						
						
					}
					
					
					
					
					if(!compCode2.equalsIgnoreCase("''") && !compCode5.equalsIgnoreCase("''")){
						String companyCodes10 = jdbcTemplate.queryForObject(
										""
										+ "with sec as( "
										+ "			select distinct sector_id   from pl_completed_voyages pcv where year in(select distinct max(year) from pl_completed_voyages where (year in ("+compCode2+"))) and month in(select distinct max(month) from pl_completed_voyages where (month in("+compCode5+"))) "
										+ "			union "
										+ "			select  distinct gl.sector_code AS sector_id from general_ledger gl "
										+ "			inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(year from gl.ledger_dt)=("+compCode2+") and extract(month from gl.ledger_dt) in ("+compCode5+") AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") and TO_CHAR(avt.completion_date::timestamp, 'MM')::numeric <  (select min(month) from pl_completed_voyages where month in ("+compCode5+")) order by voyage_no ) group by gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  sector_id) "
										+ "			select string_agg(sector_id,',') as sector_id from sec"
										, String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int j = 0; j < companyCodes11.length; j++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[j] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[j] + "'";
								}
							}
						}
						
						
					}*/
					
					if(compCode1.equalsIgnoreCase("''")){
						String companyCodes10 = jdbcTemplate.queryForObject(
								"select distinct string_agg(replace(sector_group_name,' ', '_'),',') sector from sector_group_master", String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int j = 0; j < companyCodes11.length; j++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[j] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[j] + "'";
								}
							}
						}
						
						
					}
					
					String str = "";
					//String headers = (String.join(" numeric, ", headerList));
					
				/*	for(int i=0;i<headerList1.length;i++){
						if (str == "") {
							str = '"' + headerList1[i].toString() +'"'+" numeric";
						} else {
							str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
						}
						//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
					sDynamicQuery=			
					 ""
					 + "SELECT * FROM crosstab(   $$select  '' as row_name1,sgm.sector_group_name AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value from general_ledger gl "
					 + "inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					 + whereCond
					 + " (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '5%') AND gl.voyage_code  in(select distinct voyage_no from pl_completed_voyages pcv where to_date(LPAD(month::text,2,'0')||'/'||year,'mm/yyyy')<to_date("+compCode5+"||'/'||"+compCode2+",'mm/yyyy')order by voyage_no)"
					 + "group by sgm.sector_group_name HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  sgm.sector_group_name $$,   $$"
					+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
					+ " "
					+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
					
					
				
					}*/
					
					if (companyCodes5.length==1) {
					compCode33=Integer.parseInt(companyCodes5[0]);
						for(int i=1;i<=compCode33;){
							 String compCode512 = String.valueOf(i);
							compCode5 = "'" + compCode512 + "'";
							sDynamicQuery="select * from vw_get_pandl_statment_query("+compCode61+", 'P', "+compCode2+","+compCode5+", 'P',"+compCode5+")";
							
							 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
								splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);
							 for(Map row:splPLList){
								if(row.get("ahname").toString().equalsIgnoreCase("Prior")){
								 csc = csc + Double.parseDouble(row.get("csc").toString());
								galex = galex + Double.parseDouble(row.get("galex").toString());
								sgs = sgs + Double.parseDouble(row.get("sgs").toString());
								}
								
								
								
								
							}
							 i++;
						}
						
					}else{
						sDynamicQuery="select * from vw_get_pandl_statment_query("+compCode61+", 'P', "+compCode2+","+compCode5+", 'C',"+compCode5+")";
						
						 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
							splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);

					}
					
					
				
					 
					 
					
				
					
					System.out.println("Cumulative Sector wise Prior Period : "+sDynamicQuery);
							
					
						//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
						
						
					

				} catch (Exception e) {
		e.printStackTrace();
				}
				return splPLList;
			}
			
			
			
			
			


		@Override
			public List <Map<String,Object>>  viewFinalTotalCumulative(ProfitAndLossStateBean objBalanceSheetBean) {
			

				
				List<Map<String,Object>> splPLList = new ArrayList<>();
				String	sDynamicQuery =null;
				List headerList = new ArrayList<>();
				
				try {
					
					String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
					String compCode5 = "";
					if (companyCodes5.length >=1) {
						for (int i = 0; i < companyCodes5.length; i++) {
							if (compCode5 == "") {
								compCode5 = "'" + companyCodes5[i] + "'";
							} else {
								compCode5 += "," + "'" + companyCodes5[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes5.length; i++) {
							compCode5 = "'" + companyCodes5[i] + "'";
						}
					}	
						
					String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
					String compCode = "";
					if (companyCodes.length > 1) {
						for (int i = 0; i < companyCodes.length; i++) {
							if (compCode == "") {
								compCode = "'" + companyCodes[i] + "'";
							} else {
								compCode += "," + "'" + companyCodes[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes.length; i++) {
							compCode = "'" + companyCodes[i] + "'";
						}
					}	
					
					
					String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
					String compCode2 = "";
					if (companyCodes2.length > 1) {
						for (int i = 0; i < companyCodes2.length; i++) {
							if (compCode2== "") {
								compCode2 = "'" + companyCodes2[i] + "'";
							} else {
								compCode2 += "," + "'" + companyCodes2[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes2.length; i++) {
							compCode2 = "'" + companyCodes2[i] + "'";
						}
					}	
					
					String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
					String compCode1 = "";
					if (companyCodes1.length >=1) {
						for (int i = 0; i < companyCodes1.length; i++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes1[i] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes1[i] + "'";
							}
						}
					} /*else {
						for (int i = 0; i < companyCodes1.length; i++) {
							compCode1 = "'" + companyCodes1[i] + "'";
						}
					}	*/
					
					String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
					String compCode61 = "";
					if (companyCodes61.length > 1) {
						for (int i = 0; i < companyCodes61.length; i++) {
							if (compCode61 == "") {
								compCode61 = "'" + companyCodes61[i] + "'";
							} else {
								compCode61 += "," + "'" + companyCodes61[i] + "'";
							}
						}
					} else {
						for (int i = 0; i < companyCodes61.length; i++) {
							compCode61 = "'" + companyCodes61[i] + "'";
						}
					}	
					
					for (int i = 0; i < companyCodes1.length; i++) {
						String wherecond="Select"+companyCodes1[i];
						
					}
					
					String header = "";
					String headerList1[] = objBalanceSheetBean.getSector().split(",");
					String weekdate="";
					//headerList.add(port);
					//compCode2.trim().equalsIgnoreCase("");
					
					if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
					}else if(!compCode2.equalsIgnoreCase("''")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
					}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
					}else if(!compCode5.equalsIgnoreCase("''")){
						weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
					}
					//jdbcTemplate.execute(weekdate);
					String weekdate1="";
					if(!weekdate.equalsIgnoreCase("")){
					 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
					}
		             
					
					String str = "";
					//String headers = (String.join(" numeric, ", headerList));
				
						//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
						
						String whereCond ="";
						String whereCond1="";
						String whereCond2="";
						if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
							whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")  ";
						}
						
						if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
							whereCond="WHERE pl.month <= ("+compCode5+") and  extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")        ";
						}
						
						if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
							whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month <= ("+compCode5+")  and  extract(month from gl.ledger_dt) <= ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+") ";
						}
						
						if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							whereCond=
							"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
							+ "	AND "
							+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
							//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
									
						}
						
						
						if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
							+ "	AND "
							+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
							
							//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
									
						}
						
						
						if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
							+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
							+ "	AND "
							+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
							//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
									
						}
						
						if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							whereCond="WHERE EXTRACT(month from gl.ledger_dt) <= ("+compCode5+")"
							+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
							+ "	AND "
							+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
						   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
									
						}
						
						if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
							whereCond2="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')";
						}
						
						if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
							whereCond2="WHERE extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')";
						}
						
						if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
							whereCond2="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') ";
						}
						
						
						
						
						
						if(whereCond.equalsIgnoreCase("")){
							whereCond="WHERE ";
							//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
							whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
						}
						
						
						if(compCode1.equalsIgnoreCase("''")){
							String companyCodes10 = jdbcTemplate.queryForObject(
									"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
							String companyCodes11[]=companyCodes10.split(",");
							headerList1=companyCodes10.split(",");
							if (companyCodes11.length > 1) {
								for (int j = 0; j < companyCodes11.length; j++) {
									if (compCode1 == "") {
										compCode1 = "'" + companyCodes11[j] + "'";
									} else {
										compCode1+= "," + "'" + companyCodes11[j] + "'";
									}
								}
							}
							
							
						}
						
						
						for(int i=0;i<headerList1.length;i++){
							if (str == "") {
								str = '"' + headerList1[i].toString() +'"'+" numeric";
							} else {
								str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
							}
							//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
						
							sDynamicQuery=
							""
							+ "SELECT * FROM crosstab(   $$with a as(SELECT '' as rowname1,sgm.sector_group_name AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value  FROM general_ledger gl "
							+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
							+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
							+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
							+ "inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
							+ "inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							+ whereCond
							+ " AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ("+objBalanceSheetBean.getCompanyCode()+")) "
							+ " and gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%' )  GROUP BY sgm.sector_group_name,rowname1  HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
							+ " "
							+ " union "
							+ " "
							+ "select  '' as row_name1,sgm.sector_group_name AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value from general_ledger gl inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							+ whereCond2
							+ " AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ("+compCode2+") AND TO_CHAR(avt.completion_date::timestamp, 'MM') <  (select min(month) from pl_completed_voyages where month in("+compCode5+")) order by voyage_no ) group by sgm.sector_group_name HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by category)"
							+ " select rowname1,category,sum(value) from a group by rowname1,category $$, "
							+ "$$"
							+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
							+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
							
							
							/* ""
							 + "SELECT * FROM crosstab(    $$with a as(SELECT '' as rowname1,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
								+ " FROM general_ledger gl "
								+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
								+ "inner JOIN profit_loss_vsl_servise_gfs_group_names sg ON sg.acct_head_code = gl.account_head "
								+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
								+ whereCond
								+ "AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ("+objBalanceSheetBean.getCompanyCode()+")) and sector_code IN ("+compCode1+")  and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%' )  GROUP BY sector_code,rowname1  HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0"
								+ "union" 
								+ " select  '' as rowname1,gl.sector_code AS category,(COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) as value from general_ledger gl inner join profit_loss_vsl_servise_gfs_group_names plvssgn on plvssgn.acct_head_code =gl.account_head " 
								+ whereCond2
								+" AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ('2023') and TO_CHAR(avt.completion_date::timestamp, 'MM') <  (select min(month) from pl_completed_voyages where month in("+compCode5+")) order by voyage_no ) group by gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  category)"
								+ "select rowname1,category,sum(value) as value from a group by rowname1,category $$, "
								+ "$$"
								+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
								+ "AS ct (rowname1 varchar," + (String.join(" numeric, ", str+"")) + ");";*/
							
					
				}
					System.out.println("Cumulative Sector wise completion Final Total : "+sDynamicQuery);
						
						//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
						splPLList = jdbcTemplate.queryForList(sDynamicQuery);
					
				} catch (DataAccessException e) {

				}
				return splPLList;
			}
			
			
			
			
			
		@Override
			public List <Map<String,Object>>  viewcompExcelCumulative(ProfitAndLossStateBean objBalanceSheetBean) {
			

				
				
		

			
			List<Map<String,Object>> splPLList = new ArrayList<>();
			String	sDynamicQuery =null;
			String sDynamicQueryTemp=null;
			List headerList = new ArrayList<>();
			String query = "set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			try {
				
				String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
				String compCode5 = "";
				if (companyCodes5.length >=1) {
					for (int i = 0; i < companyCodes5.length; i++) {
						if (compCode5 == "") {
							compCode5 = "'" + companyCodes5[i] + "'";
						} else {
							compCode5 += "," + "'" + companyCodes5[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes5.length; i++) {
						compCode5 = "'" + companyCodes5[i] + "'";
					}
				}	
					
				String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}	
				
				
				String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
				String compCode2 = "";
				if (companyCodes2.length > 1) {
					for (int i = 0; i < companyCodes2.length; i++) {
						if (compCode2== "") {
							compCode2 = "'" + companyCodes2[i] + "'";
						} else {
							compCode2 += "," + "'" + companyCodes2[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes2.length; i++) {
						compCode2 = "'" + companyCodes2[i] + "'";
					}
				}	
				
				String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
				String compCode1 = "";
				if (companyCodes1.length >=1) {
					for (int i = 0; i < companyCodes1.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes1[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes1[i] + "'";
						}
					}
				} /*else {
					for (int i = 0; i < companyCodes1.length; i++) {
						compCode1 = "'" + companyCodes1[i] + "'";
					}
				}	*/
				
				String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
				String compCode61 = "";
				if (companyCodes61.length > 1) {
					for (int i = 0; i < companyCodes61.length; i++) {
						if (compCode61 == "") {
							compCode61 = "'" + companyCodes61[i] + "'";
						} else {
							compCode61 += "," + "'" + companyCodes61[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes61.length; i++) {
						compCode61 = "'" + companyCodes61[i] + "'";
					}
				}	
				
				for (int i = 0; i < companyCodes1.length; i++) {
					String wherecond="Select"+companyCodes1[i];
					
				}
				
				String header = "";
				String headerList1[] = objBalanceSheetBean.getSector().split(",");
				String weekdate="";
				//headerList.add(port);
				//compCode2.trim().equalsIgnoreCase("");
				
				if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
				}else if(!compCode2.equalsIgnoreCase("''")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
				}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
				}else if(!compCode5.equalsIgnoreCase("''")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
				}
				//jdbcTemplate.execute(weekdate);
				String weekdate1="";
				if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}
	             
				
				String str = "";
				//String headers = (String.join(" numeric, ", headerList));
			
					//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
					
					String whereCond ="";
					String whereCond1="";
					String whereCond2="";
					String whereCond3="";
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")  ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.month <= "+compCode5+" and  extract(month from gl.ledger_dt) <= "+compCode5+" and TRIM(gl.company_code) IN ("+compCode61+")        ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month <= "+compCode5+"  and  extract(month from gl.ledger_dt) <= "+compCode5+" AND TRIM(gl.company_code) IN ("+compCode61+") ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond=
						"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond2="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')  ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond2="WHERE pl.month <= "+compCode5+"  and  extract(month from gl.ledger_dt) <= "+compCode5+" and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')        ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond2="WHERE pl.year in ("+compCode2+") and   pl.month <= "+compCode5+"  and  extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) <= "+compCode5+" AND TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"') ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond=
						"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
						
						//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					

					//
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond3="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")  ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond3="WHERE extract(month from gl.ledger_dt) <= "+compCode5+" and TRIM(gl.company_code) IN ("+compCode61+")        ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond3="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") AND extract(month from gl.ledger_dt) <= "+compCode5+" AND TRIM(gl.company_code) IN ("+compCode61+") ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond3=
						"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					//
					
					
					
					if(whereCond.equalsIgnoreCase("")){
						whereCond="WHERE ";
						//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
						whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
					}
					
					
					if(compCode1.equalsIgnoreCase("''")){
						String companyCodes10 = jdbcTemplate.queryForObject(
								"select string_agg(distinct sector_group_name,',') sector from sector_group_master", String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int j = 0; j < companyCodes11.length; j++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[j] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[j] + "'";
								}
							}
						}
						
						
					}
					
					
					/*for(int i=0;i<headerList1.length;i++){
						if (str == "") {
							str = '"' + headerList1[i].toString() +'"'+" numeric";
						} else {
							str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
						}
						//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
					
//				sDynamicQuery=
//				""
//				+ "SELECT * FROM crosstab( "
//				+ "  "
//				+ " $$" 
//				+ "SELECT sg.subgroup_acct_name  as row_name1,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value FROM general_ledger gl "
//				+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
//				+ " inner JOIN profit_loss_vsl_servise_gfs_group_names sg ON sg.acct_head_code = gl.account_head  inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code   "
//				+ whereCond
//				+ "  AND particulars NOT IN (         SELECT DISTINCT particulars         FROM general_ledger         WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%'            "
//				+ " AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')         "
//				+  whereCond1
//				+ " "
//				+ " "
//				+ ")       "
//				+ "AND sector_code IN ("+compCode1+") and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%')    "
//				+ " GROUP BY  sector_code, sg.subgroup_acct_name     "
//				+ "HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     "
//				+ "ORDER BY  sg.subgroup_acct_name, sector_code "
//				+ " "
//				+ " "
//				+ "$$,   $$"
//				+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
//				+ " "
//				+ "AS ct (subGroupName varchar," + (String.join(" numeric, ", str+"")) + ");";
//				
//				}
					
					
					 sDynamicQuery= ""
							 + "SELECT * FROM crosstab(    $$with a as(  select month,year, category, sum(value) as value from (SELECT extract(month from gl.ledger_dt)::text as month, "
							 + " extract(year from gl.ledger_dt)::text as year,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value  "
							 + " FROM general_ledger gl inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
							 + whereCond
							 + " AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) "
							 + " LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('C0001')) and sector_code IN ("+compCode1+")  and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%')  GROUP BY sector_code, gl.ledger_dt  HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0  ) a group by year, month, category "
							 + "   union "
							 + "  select month,year, category, sum(value) as value from ( "
							 + "   select extract(month from gl.ledger_dt)::text as month, extract(year from gl.ledger_dt)::text as year,sgm.sector_group_name AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value from general_ledger gl "
							 + "   inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
							 + "   inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
							 + "   INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
							 + "   inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
							 + "   inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
							 + whereCond2
							 + "  and   (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '5%') AND gl.voyage_code  in(select distinct voyage_no from pl_completed_voyages pcv where to_date(LPAD(month::text,2,'0')||'/'||year,'mm/yyyy')<to_date("+compCode5+"||'/'||"+compCode2+",'mm/yyyy')order by voyage_no) group by sgm.sector_group_name,gl.ledger_dt HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  category) a group by year, month, category order by  year, month, category "
							 + " )"
							 + "select month,year,category,sum(value) as value from a group by month,year,category $$, $$"
							 + " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
							 + "AS ct (month varchar,year varchar," + (String.join(" numeric, ", str+"")) + ");";
					 
					 
						sDynamicQuery= ""
								 + " SELECT * FROM crosstab( $$with a as( "
								 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
								 + " FROM general_ledger gl "
								 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
								 + " INNER JOIN pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
								 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
								 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code "
								 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
								 + whereCond
								 + " AND sg.pl_groupname !='ROB INC' AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%') "
								 + " UNION "
								 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no  "
								 + " FROM general_ledger gl "
								 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head  "
								 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code  "
								 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code  "
								 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
								 + whereCond3
								 + " AND sg.pl_groupname='ROB INC'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) "
								 + " and (sg.acct_head_code like '4%') "
								 + " UNION "
								 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
								 + " FROM general_ledger gl "
								 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
								 + " INNER JOIN pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
								 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
								 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code "
								 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
								 + whereCond2
								 + " AND sg.pl_groupname !='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%')  "
								 + " UNION "
								 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no  "
								 + " FROM general_ledger gl   "
								 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head  "
								 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code  "
								 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code  "
								 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
								 + whereCond3
								 + " AND sg.pl_groupname='ROB EXP'  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '5%') "
								 + " UNION "
								 + " SELECT distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, 'ADMIN' AS category, debit, credit, gl.sl_no  "
								 + " FROM general_ledger gl "
								 + " INNER JOIN account_head_master sg ON sg.acct_head_code = gl.account_head " 
								 + whereCond3
								 + " AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ("+compCode61+") ) "
								 + " and sub_group_code like any(array['6%','7%','8%']) "
								 + " and account_head in(select distinct acct_head_code  from account_head_master plvssgn where plvssgn.pl_groupname='ADMIN') "
								 + " UNION "
								 + " select distinct extract(year from gl.ledger_dt) as year ,extract(month from gl.ledger_dt) as month, gl.account_head, gl.particulars, gl.ledger_dt::date, gl.voyage_code, plvssgn.pl_groupname  as row_name1,sgm.sector_group_name AS category, debit, credit, gl.sl_no "
								 + " from general_ledger gl "
								 + " INNER JOIN account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head "
								 + " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
								 + " INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code "
								 + " INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
								 + whereCond3
								 + " and (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '5%') "
								 + " AND gl.voyage_code in(select distinct voyage_no from pl_completed_voyages pcv where "
								 + " to_date(LPAD(month::text,2,'0')||'/'||year,'mm/yyyy')<to_date("+compCode5+"||'/'||"+compCode2+",'mm/yyyy') order by voyage_no) ) "
								 + " select month,year,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) as value from a group by month,year,category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 $$, $$"
								 + " select unnest('{" + String.join(",", headerList1) + ",ADMIN}'::text[])   $$) "
								 + " AS ct (month varchar,year varchar," + (String.join(" numeric, ", str+"")) + ",\"ADMIN\" numeric);";
					 		
					 
					 ""
						+ "SELECT * FROM crosstab(    $$with a as(SELECT pl.month as month,pl.year as year,sector_code AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value "
						+ " FROM general_ledger gl "
						//+ "LEFT JOIN account_head_master ah ON ah.acct_head_code = gl.account_head "
						+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
						+ "inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
						+ whereCond
						+ "AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('C0001')) and sector_code IN ("+compCode1+")  and (sg.acct_head_code like '4%' or sg.acct_head_code like '7%' or sg.acct_head_code like '5%' or sg.acct_head_code like '8%' or sg.acct_head_code like '9%')  GROUP BY sector_code, pl.year, pl.month  HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0     ORDER by sector_code)"
						+ "select month,year,category,value from a group by month,year,category,value $$, "
						+ "$$"
						+ " select unnest('{" + String.join(",", headerList1) + "}'::text[])   $$) "
						+ "AS ct (month varchar,year varchar," + (String.join(" numeric, ", str+"")) + ");";
				
			}*/
					
					sDynamicQuery="select * from vw_get_pandl_statment_gr_mon_tot_query("+compCode61+", 'P', "+compCode2+","+compCode5+", 'C',"+compCode5+")";
					
					 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
					
							
						//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
						splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);
					
					
				System.out.println("Sector wise completion monthwise data store when Approve the P&L : "+sDynamicQuery);
				
				
						
				
				
				

			} catch (DataAccessException e) {

			}
			return splPLList;
		
			}

		



		@Override
		public List <Map<String,Object>>  getReportPLincexptotectorcompsecCumulative(ProfitAndLossStateBean objBalanceSheetBean) {
		

			
			List<Map<String,Object>> splPLList = new ArrayList<>();
			String	sDynamicQuery =null;
			String sDynamicQueryTemp=null;
			List headerList = new ArrayList<>();
			String query = "set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			try {
				String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
				String compCode6 = "";
				if (companyCodes6.length > 1) {
					for (int i = 0; i < companyCodes6.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes6[i] + "'";
						} else {
							compCode6 += "," + "'" + companyCodes6[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes6.length; i++) {
						compCode6 = "'" + companyCodes6[i] + "'";
					}
				}	
				
				
				String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
				String compCode5 = "";
				if (companyCodes5.length > 1) {
					for (int i = 0; i < companyCodes5.length; i++) {
						if (compCode5 == "") {
							compCode5 = "'" + companyCodes5[i] + "'";
						} else {
							compCode5 += "," + "'" + companyCodes5[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes5.length; i++) {
						compCode5 = "'" + companyCodes5[i] + "'";
					}
				}	
					
				String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}	
				
				
				String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
				String compCode2 = "";
				if (companyCodes2.length > 1) {
					for (int i = 0; i < companyCodes2.length; i++) {
						if (compCode2== "") {
							compCode2 = "'" + companyCodes2[i] + "'";
						} else {
							compCode2 += "," + "'" + companyCodes2[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes2.length; i++) {
						compCode2 = "'" + companyCodes2[i] + "'";
					}
				}	
				
				String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
				String compCode1 = "";
				if (companyCodes1.length >=1) {
					for (int i = 0; i < companyCodes1.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes1[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes1[i] + "'";
						}
					}
				} /*else {
					for (int i = 0; i < companyCodes1.length; i++) {
						compCode1 = "'" + companyCodes1[i] + "'";
					}
				}	*/
				
				String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
				String compCode61 = "";
				if (companyCodes61.length > 1) {
					for (int i = 0; i < companyCodes61.length; i++) {
						if (compCode61 == "") {
							compCode61 = "'" + companyCodes61[i] + "'";
						} else {
							compCode61 += "," + "'" + companyCodes61[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes61.length; i++) {
						compCode61 = "'" + companyCodes61[i] + "'";
					}
				}	
				
				for (int i = 0; i < companyCodes1.length; i++) {
					String wherecond="Select"+companyCodes1[i];
					
				}
				
				String header = "";
				String headerList1[] = objBalanceSheetBean.getSector().split(",");
				
				//headerList.add(port);
				
				String weekdate="";
				if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
							}else if(!compCode2.equalsIgnoreCase("''")){
								weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
							}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
								weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
							}else if(!compCode5.equalsIgnoreCase("''")){
								weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
							}
							//jdbcTemplate.execute(weekdate);
							String weekdate1="";
							if(!weekdate.equalsIgnoreCase("")){
							 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
							}
	             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
				
				String whereCond = "";
				String whereCond1="";
				String whereCond2="";
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.month in ("+compCode5+") and  extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ("+compCode61+")       ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode2+") and  extract(year from gl.ledger_dt) in ("+compCode2+") AND pl.month <= ("+compCode5+")  and  extract(month from gl.ledger_dt) <= ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode61+")       ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond1="WHERE (extract(year from gl.ledger_dt)) in ("+compCode2+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')  ";
				}
				
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond1="WHERE extract(month from gl.ledger_dt) <= ("+compCode5+")  and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')  ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond1="WHERE (extract(year from gl.ledger_dt)) in ("+compCode2+") AND extract(month from gl.ledger_dt) <= ("+compCode5+") and TRIM(gl.company_code) IN ('"+objBalanceSheetBean.getCompany()+"')   ";
				}
				
				
				
				
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					
					//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(month from gl.ledger_dt)<= ("+compCode5+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				
				
				
				if(whereCond.equalsIgnoreCase("")){
					whereCond="WHERE ";
					//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
					whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
				}
				
				if(compCode1.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select distinct string_agg(sector_group_name,',') sector from sector_group_master", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes11[i] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					
					
				}
				
				String str = "";
				//String headers = (String.join(" numeric, ", headerList));
				
				
					//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
					sDynamicQuery=
			

					/*""
					+ "with tot as (with a as( SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no FROM general_ledger gl inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head inner join pl_completed_voyages pl on pl.voyage_no = gl.voyage_code INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					+ whereCond
					+ " AND (sg.pl_groupname !='ROB INC' AND sg.pl_groupname !='ROB EXP') and gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and (sg.acct_head_code like '4%' or sg.acct_head_code like '5%') "
					+ " union"
					+ " SELECT distinct gl.account_head,gl.particulars,gl.ledger_dt::date ,gl.voyage_code,sg.pl_groupname  as row_name1, sgm.sector_group_name AS category, debit, credit, gl.sl_no "
					+ " FROM general_ledger gl "
					+ "  inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
					+ " INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
					+ " inner join sector_group_detail_master sm on sm.sector_code=s.sector_code "
					+ " inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					+  whereCond1
					+ " AND (sg.pl_groupname='ROB INC' or sg.pl_groupname='ROB EXP')  AND gl.sector_code in(select distinct sector_code from sector_group_detail_master where sector_group_id in(select distinct sgm.sector_group_id from sector_group_master sgm )) and ((sg.acct_head_code like '4%') or (sg.acct_head_code like '5%'))"
					+ " ) select '' as row_name1,category,(COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0))  AS value from a group by category HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 "
					+ " "
					+ "union "
					+ " "
					+ "select  '' as row_name1,sgm.sector_group_name AS category, (COALESCE(sum(coalesce(credit, 0.0)) - sum(coalesce(debit, 0.0)), 0.0)) AS value from general_ledger gl inner join account_head_master plvssgn on plvssgn.acct_head_code =gl.account_head INNER JOIN sector_master s ON s.sector_code = gl.sector_code inner join sector_group_detail_master sm on sm.sector_code=s.sector_code inner join sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
					+ whereCond1
					+ "   and   (plvssgn.acct_head_code like '4%' or plvssgn.acct_head_code like '5%') AND  gl.voyage_code  in(select distinct voyage_no from pl_completed_voyages pcv where to_date(LPAD(month::text,2,'0')||'/'||year,'mm/yyyy')<to_date("+compCode5+"||'/'||"+compCode2+",'mm/yyyy')order by voyage_no) group by sgm.sector_group_name HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  category) "
					+ "select row_name1,category,sum(value) as value from tot group by row_name1,category";
					
					
				//}
				
				System.out.println("Cumulative Sector wise completion income and expense tot : "+sDynamicQuery);*/
							
							sDynamicQuery="select * from vw_get_pandl_statment_grd_tot_query("+compCode61+", 'P', "+compCode2+","+compCode5+", 'C',"+compCode5+")";
					
					 sDynamicQueryTemp = jdbcTemplate.queryForObject(sDynamicQuery,String.class);
					
			
							
					
						//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
						splPLList = jdbcTemplate.queryForList(sDynamicQueryTemp);
						
				
				

			} catch (Exception e) {
	e.printStackTrace();
			}
			return splPLList;
		}
			
			
			
			
		//Sector completion Cumulataive separate second sheet start //
		
		@Override
		public String  getReportPLincexptotsectotectorcompsec_second_sheet_Cumulative(ProfitAndLossStateBean objBalanceSheetBean) {
		

			
			String splPLList = "";
			String	sDynamicQuery =null;
			List headerList = new ArrayList<>();
			String query = "set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			try {
				String companyCodes6[] = objBalanceSheetBean.getVoyage().split(",");
				String compCode6 = "";
				if (companyCodes6.length > 1) {
					for (int i = 0; i < companyCodes6.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes6[i] + "'";
						} else {
							compCode6 += "," + "'" + companyCodes6[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes6.length; i++) {
						compCode6 = "'" + companyCodes6[i] + "'";
					}
				}	
				
				
				String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
				String compCode5 = "";
				if (companyCodes5.length >=1) {
					for (int i = 0; i < companyCodes5.length; i++) {
						if (compCode5 == "") {
							compCode5 = "'" + companyCodes5[i] + "'";
						} else {
							compCode5 += "," + "'" + companyCodes5[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes5.length; i++) {
						compCode5 = "'" + companyCodes5[i] + "'";
					}
				}	
					
				String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}	
				
				
				String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
				String compCode2 = "";
				if (companyCodes2.length > 1) {
					for (int i = 0; i < companyCodes2.length; i++) {
						if (compCode2== "") {
							compCode2 = "'" + companyCodes2[i] + "'";
						} else {
							compCode2 += "," + "'" + companyCodes2[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes2.length; i++) {
						compCode2 = "'" + companyCodes2[i] + "'";
					}
				}	
				
				String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
				String compCode1 = "";
				if (companyCodes1.length >=1) {
					for (int i = 0; i < companyCodes1.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes1[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes1[i] + "'";
						}
					}
				} /*else {
					for (int i = 0; i < companyCodes1.length; i++) {
						compCode1 = "'" + companyCodes1[i] + "'";
					}
				}	*/
				
				String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
				String compCode61 = "";
				if (companyCodes61.length > 1) {
					for (int i = 0; i < companyCodes61.length; i++) {
						if (compCode61 == "") {
							compCode61 = "'" + companyCodes61[i] + "'";
						} else {
							compCode61 += "," + "'" + companyCodes61[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes61.length; i++) {
						compCode61 = "'" + companyCodes61[i] + "'";
					}
				}	
				
				for (int i = 0; i < companyCodes1.length; i++) {
					String wherecond="Select"+companyCodes1[i];
					
				}
				
				String header = "";
				String headerList1[] = objBalanceSheetBean.getSector().split(",");
			
				
				String whereCond = "";
				String whereCond1="";
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE  extract(year from gl.ledger_dt) in ("+compCode2+") and TRIM(v.company_wise) IN ("+compCode61+")";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE extract(month from gl.ledger_dt) <= "+compCode5+" and TRIM(v.company_wise) IN ("+compCode61+")";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE extract(year from gl.ledger_dt) in ("+compCode2+") and  extract(month from gl.ledger_dt) <= "+compCode5+" AND TRIM(v.company_wise) IN ("+compCode61+")       ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					
					//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				
				String weekdate="";
				if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
							}else if(!compCode2.equalsIgnoreCase("''")){
								weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
							}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
								weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
							}else if(!compCode5.equalsIgnoreCase("''")){
								weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
							}
							//jdbcTemplate.execute(weekdate);
							String weekdate1="";
							if(!weekdate.equalsIgnoreCase("")){
							 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
							}
				
				if(whereCond.equalsIgnoreCase("")){
					whereCond="WHERE ";
					//whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
					whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
				}
				
				if(compCode1.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select 'ADMIN'||','||string_agg(distinct sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int i = 0; i < companyCodes11.length; i++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes11[i] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes11[i] + "'";
							}
						}
					}
					
					
				}
				
				sDynamicQuery = "with a as(select distinct sgm.sector_group_name "
				+ "from general_ledger gl inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
				+ "INNER JOIN pl_completed_voyages pl on pl.voyage_no = gl.voyage_code "
				+ "INNER JOIN sector_master s ON s.sector_code = gl.sector_code "
				+ "INNER JOIN sector_group_detail_master sm on sm.sector_code=s.sector_code "
				+ "INNER JOIN sector_group_master sgm on sgm.sector_group_id = sm.sector_group_id "
				+ "INNER JOIN voyage v ON v.voyage_id = gl.voyage_code "
				+ whereCond
				+ ")"
				+ " select 'ADMIN'||','||string_agg(distinct sector_group_name,',') as sector from a";
					
					
					
					
				//}
				
				System.out.println("Sector completion monthly wise second sheet cumulative heading : "+sDynamicQuery);
						
				
					//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				//splPLList = jdbcTemplate.queryForList(sDynamicQuery);
					
					
					splPLList =jdbcTemplate.queryForObject(sDynamicQuery, new Object[] { }, String.class);
				

			} catch (DataAccessException e) {

			}
			return splPLList;
		}

		
		
		

		@Override
		public List <Map<String,Object>>  viewcompExcelnoCumulative(ProfitAndLossStateBean objBalanceSheetBean) {
		

			
			List<Map<String,Object>> splPLList = new ArrayList<>();
			String	sDynamicQuery =null;
			List headerList = new ArrayList<>();
			String query = "set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			try {
				
				String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
				String compCode5 = "";
				if (companyCodes5.length >=1) {
					for (int i = 0; i < companyCodes5.length; i++) {
						if (compCode5 == "") {
							compCode5 = "'" + companyCodes5[i] + "'";
						} else {
							compCode5 += "," + "'" + companyCodes5[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes5.length; i++) {
						compCode5 = "'" + companyCodes5[i] + "'";
					}
				}	
					
				String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}	
				
				
				String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
				String compCode2 = "";
				if (companyCodes2.length > 1) {
					for (int i = 0; i < companyCodes2.length; i++) {
						if (compCode2== "") {
							compCode2 = "'" + companyCodes2[i] + "'";
						} else {
							compCode2 += "," + "'" + companyCodes2[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes2.length; i++) {
						compCode2 = "'" + companyCodes2[i] + "'";
					}
				}	
				
				String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
				String compCode1 = "";
				if (companyCodes1.length >=1) {
					for (int i = 0; i < companyCodes1.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes1[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes1[i] + "'";
						}
					}
				} /*else {
					for (int i = 0; i < companyCodes1.length; i++) {
						compCode1 = "'" + companyCodes1[i] + "'";
					}
				}	*/
			
				String companyCodes61[] = objBalanceSheetBean.getCompany().split(",");
						String compCode61 = "";
						if (companyCodes61.length > 1) {
							for (int i = 0; i < companyCodes61.length; i++) {
								if (compCode61 == "") {
									compCode61 = "'" + companyCodes61[i] + "'";
								} else {
									compCode61 += "," + "'" + companyCodes61[i] + "'";
								}
							}
						} else {
							for (int i = 0; i < companyCodes61.length; i++) {
								compCode61 = "'" + companyCodes61[i] + "'";
							}
						}	
				
				for (int i = 0; i < companyCodes1.length; i++) {
					String wherecond="Select"+companyCodes1[i];
					
				}
				
				String header = "";
				String headerList1[] = objBalanceSheetBean.getSector().split(",");
				String weekdate="";
				//headerList.add(port);
				//compCode2.trim().equalsIgnoreCase("");
				
				if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
				weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
				}else if(!compCode2.equalsIgnoreCase("''")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
				}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
				}else if(!compCode5.equalsIgnoreCase("''")){
					weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
				}
				//jdbcTemplate.execute(weekdate);
				String weekdate1="";
				if(!weekdate.equalsIgnoreCase("")){
				 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
				}
	             
				
				String str = "";
				//String headers = (String.join(" numeric, ", headerList));
			
					//str = str +'"' + headerList1[i].toString() +'"'+" numeric";
					
					String whereCond ="";
					String whereCond1="";
					String whereCond2="";
				
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond2="WHERE year in ("+compCode2+") and company IN ("+compCode61+")  ";
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond2="WHERE month in ("+compCode5+") and company IN ("+compCode61+")        ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
						whereCond2="WHERE year in ("+compCode2+") and month in ("+compCode5+") AND company IN ("+compCode61+") ";
					}
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond=
						"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
						
						//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					
					if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
						//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
								
					}
					
					if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
						whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
						+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
						+ "	AND "
						+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					   
								
					}
					
					
					
					
					
					if(whereCond.equalsIgnoreCase("")){
						whereCond="WHERE ";
						whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
					}
					
					
					if(compCode1.equalsIgnoreCase("''")){
						String companyCodes10 = jdbcTemplate.queryForObject(
								"select string_agg(distinct sector_group_name,',') sector from sector_group_master", String.class);
						String companyCodes11[]=companyCodes10.split(",");
						headerList1=companyCodes10.split(",");
						if (companyCodes11.length > 1) {
							for (int j = 0; j < companyCodes11.length; j++) {
								if (compCode1 == "") {
									compCode1 = "'" + companyCodes11[j] + "'";
								} else {
									compCode1+= "," + "'" + companyCodes11[j] + "'";
								}
							}
						}
						
						
					}
					
					
					for(int i=0;i<headerList1.length;i++){
						if (str == "") {
							str = '"' + headerList1[i].toString() +'"'+" numeric";
						} else {
							str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
						}
						
					 sDynamicQuery=
					 ""
					 + "SELECT * FROM crosstab(   $$"
					 + "select month,year,company,to_char(created_dt,'dd/mm/yyyy hh:mm:ss') as date,created_by||'-'||get_empname(created_by) as empname,categoty,value from sector_monthwise "
					 +  whereCond2
					 + " group by month,year,company,created_dt,created_by,categoty,value order by month::int asc  $$, $$"
					 + " select unnest('{" + String.join(",", headerList1) + ",ADMIN}'::text[])   $$) "
					 + " AS ct (month varchar, year varchar,company varchar,date varchar,empname varchar," + (String.join(" numeric, ", str+"")) + ",\"ADMIN\" numeric);";
					 
			
				
			}
				System.out.println("Cumulative Separte Sector wise completion monthwise data store when Approve the P&L : "+sDynamicQuery);
				
				
						
				
					splPLList = jdbcTemplate.queryForList(sDynamicQuery);
				

			} catch (DataAccessException e) {

			}
			return splPLList;
		}
		
		
		
		
		@Override
		public List <Map<String,Object>>  getReportPLsectorcompexpadminwiseCumulative(ProfitAndLossStateBean objBalanceSheetBean) {
		

			
			List<Map<String,Object>> splPLList = new ArrayList<>();
			String	sDynamicQuery =null;
			List headerList = new ArrayList<>();
			
			
			
			try {
				
				String companyCodes5[] = objBalanceSheetBean.getMonth().split(",");
				String compCode5 = "";
				if (companyCodes5.length > 1) {
					for (int i = 0; i < companyCodes5.length; i++) {
						if (compCode5 == "") {
							compCode5 = "'" + companyCodes5[i] + "'";
						} else {
							compCode5 += "," + "'" + companyCodes5[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes5.length; i++) {
						compCode5 = "'" + companyCodes5[i] + "'";
					}
				}	
					
				String companyCodes[] = objBalanceSheetBean.getWeek().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}	
				
				
				String companyCodes2[] = objBalanceSheetBean.getYear().split(",");
				String compCode2 = "";
				if (companyCodes2.length > 1) {
					for (int i = 0; i < companyCodes2.length; i++) {
						if (compCode2== "") {
							compCode2 = "'" + companyCodes2[i] + "'";
						} else {
							compCode2 += "," + "'" + companyCodes2[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes2.length; i++) {
						compCode2 = "'" + companyCodes2[i] + "'";
					}
				}	
				
				String companyCodes1[] = objBalanceSheetBean.getSector().split(",");
				String compCode1 = "";
				if (companyCodes1.length >=1) {
					for (int i = 0; i < companyCodes1.length; i++) {
						if (compCode1 == "") {
							compCode1 = "'" + companyCodes1[i] + "'";
						} else {
							compCode1+= "," + "'" + companyCodes1[i] + "'";
						}
					}
				} /*else {
					for (int i = 0; i < companyCodes1.length; i++) {
						compCode1 = "'" + companyCodes1[i] + "'";
					}
				}	*/
				
				String companyCodes6[] = objBalanceSheetBean.getCompany().split(",");
				String compCode6 = "";
				if (companyCodes6.length > 1) {
					for (int i = 0; i < companyCodes6.length; i++) {
						if (compCode6 == "") {
							compCode6 = "'" + companyCodes6[i] + "'";
						} else {
							compCode6 += "," + "'" + companyCodes6[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes6.length; i++) {
						compCode6 = "'" + companyCodes6[i] + "'";
					}
				}	
				
				for (int i = 0; i < companyCodes1.length; i++) {
					String wherecond="Select"+companyCodes1[i];
					
				}
				
				String whereCond = "";
				String whereCond1="";
				String whereCond2="";
				
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE EXTRACT(year from gl.ledger_dt) in ("+compCode2+") AND  TRIM(gl.company_code) IN ("+compCode6+")       ";
					
				}
				
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND  TRIM(gl.company_code) IN ("+compCode6+")       ";
					
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond2="WHERE EXTRACT(year from gl.ledger_dt) in ("+compCode2+") and EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND TRIM(gl.company_code) IN ("+compCode6+")       ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode2+") AND ";
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.month in ("+compCode5+") AND ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("")){
					whereCond="WHERE pl.year in ("+compCode2+") AND pl.month in ("+compCode5+") AND ";
				}
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond=
					"  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//"WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+") AND EXTRACT(month from gl.ledger_dt) in ("+compCode5+") AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
					
					//whereCond=" WHERE EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				if(!objBalanceSheetBean.getYear().equalsIgnoreCase("") && objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(YEAR FROM gl.ledger_dt) in("+compCode2+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct max(w_end_date) from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")) ) AND ";
					//+ " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				if(objBalanceSheetBean.getYear().equalsIgnoreCase("") && !objBalanceSheetBean.getMonth().equalsIgnoreCase("") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
					whereCond="WHERE EXTRACT(month from gl.ledger_dt) in ("+compCode5+")"
					+ "  and (gl.ledger_dt >=( select distinct min(w_start_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) "
					+ "	AND "
					+ "	gl.ledger_dt <=( select distinct min(w_end_date) from week_date where  fin_year_id in('2023') and week_no in("+compCode+")) ) AND ";
				   // + " AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+") AND";
							
				}
				
				
				String header = "";
				String headerList1[] = objBalanceSheetBean.getSector().split(",");
				
				//headerList.add(port);
				String weekdate="";
				if(!compCode2.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
							weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+") and week_no in("+compCode+")";
							}else if(!compCode2.equalsIgnoreCase("''")){
								weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where  fin_year_id in("+compCode2+")";
							}else if(!compCode5.equalsIgnoreCase("''") && !objBalanceSheetBean.getWeek().equalsIgnoreCase("")){
								weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+") and week_no in("+compCode+")";
							}else if(!compCode5.equalsIgnoreCase("''")){
								weekdate="select distinct max(TO_char(w_end_date,'DD/MM/YYYY')) as weekdate from week_date where EXTRACT(month from w_start_date) in ("+compCode5+")";
							}
							//jdbcTemplate.execute(weekdate);
							String weekdate1="";
							if(!weekdate.equalsIgnoreCase("")){
							 weekdate1 = jdbcTemplate.queryForObject(weekdate, String.class);
							}
	             // String weekdate1=jdbcTemplate.queryForObject(weekdate,new Object[]{}, String.class);
				
				
				if(whereCond.equalsIgnoreCase("")){
					whereCond="WHERE ";
				//	whereCond1=" AND EXTRACT(WEEK FROM ledger_dt::date) in("+compCode+")";
					whereCond1=" AND ledger_dt::date >= TO_DATE('"+weekdate1+"', 'DD/MM/YYYY')";
				}
				
				if(compCode1.equalsIgnoreCase("''")){
					String companyCodes10 = jdbcTemplate.queryForObject(
							"select string_agg(sector_code,',') sector from sector_master where sector_code not in('TESE','NESE')", String.class);
					String companyCodes11[]=companyCodes10.split(",");
					headerList1=companyCodes10.split(",");
					if (companyCodes11.length > 1) {
						for (int j = 0; j < companyCodes11.length; j++) {
							if (compCode1 == "") {
								compCode1 = "'" + companyCodes11[j] + "'";
							} else {
								compCode1+= "," + "'" + companyCodes11[j] + "'";
							}
						}
					}
					
					
				}
				
				String str = "";
				//String headers = (String.join(" numeric, ", headerList));
				
				for(int i=0;i<headerList1.length;i++){
					if (str == "") {
						str = '"' + headerList1[i].toString() +'"'+" numeric";
					} else {
						str+= "," +'"' + headerList1[i].toString() +'"'+" numeric";
					}
					//str = str +'"' + headerList1[i].toString() +'"'+" numeric";


						sDynamicQuery=
					
						""
						+ "with ad as( "
						+ "select distinct acct_head_code, acct_head_name,particulars,sl_no,debit, credit  from general_ledger gl "
						+ "inner JOIN account_head_master sg ON sg.acct_head_code = gl.account_head "
						+ whereCond2					
						+ "  AND particulars NOT IN (SELECT DISTINCT particulars FROM general_ledger WHERE UPPER(narration) LIKE '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' AND TRIM(company_code) IN ('"+objBalanceSheetBean.getCompany()+"')) "
						+ "and sub_group_code like any(array['6%','7%','8%']) and "
						+ "account_head in(select distinct acct_head_code  from account_head_master plvssgn where plvssgn.pl_groupname='ADMIN') "
						+ "), "
						+ "b as (select coalesce((sum(coalesce(debit,0))-sum(coalesce(credit,0))),0) as adminexpenses from ad)"
						+ " select coalesce(round((-adminexpenses)/1000,0),0) as adminexpenses from b" ;
						
					
						
					
				}
				
				System.out.println("CumulataiveSeparate Sector wise completion Admin expense : "+sDynamicQuery);
						
				
					//sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
					splPLList = jdbcTemplate.queryForList(sDynamicQuery);
				

			} catch (DataAccessException e) {

			}
			return splPLList;
		}
		
		
		//Sector completion Cumulataive separate second sheet end //
		
			
		
		
		
			
			
			//Cumulative End//
		
		
	
	
}

