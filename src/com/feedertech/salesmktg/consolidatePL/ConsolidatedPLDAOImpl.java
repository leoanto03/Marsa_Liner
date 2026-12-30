package com.feedertech.salesmktg.consolidatePL;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import javax.annotation.Resource;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.reports.finance.profitandloss.ProfitAndLossBean;


@Repository
public class ConsolidatedPLDAOImpl implements ConsolidatedPLReportDAO{

	//private final static Logger LOGGER = LoggerFactory.getLogger(ConsolidatedPLDAOImpl.class);
	

	@Resource
	 private DataSource dataSource;
	
//	@Resource
//	 private DataSource coastalDataSource;
	
	/*@Autowired
	private ConsolidatedPLReportService objChqDepoCollectionService;
	
	@Autowired
	private ProfitAndLossDAO profitAndLossDao;*/
	
	
	
	@Override
	public ConsolidatedPLResultBean getDropDown() {

		ConsolidatedPLResultBean resultBean = new ConsolidatedPLResultBean();
		List<SelectivityBean> monthList = new ArrayList<>();
		List<SelectivityBean> yearList = new ArrayList<>();

		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			monthList = jdbcTemplate.query(ConsolidatedPLQueryUtil.MONTH_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setMonthList(monthList);
			
			yearList = jdbcTemplate.query(ConsolidatedPLQueryUtil.YEAR_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setYearList(yearList);
			
			resultBean.setMessage("success");
		} catch (Exception e1) {
			resultBean.setMessage("failure");
		}

		return resultBean;
	}
	
	
	@Override
	public Map<String , ProfitAndLossBean> getProfitLossReportList(String companyCode, String month, String year, String db) {
		Map<String , ProfitAndLossBean> profitLossMap = new HashMap<>();
		try {
			JdbcTemplate jdbcTemplate = null;
			if(db.equals("feeder")){
				jdbcTemplate = new JdbcTemplate(dataSource);
			}else if(db.equals("coastal")){
//				jdbcTemplate = new JdbcTemplate(coastalDataSource);
			}
			List<ProfitAndLossBean> lProfitLossSGlist = new ArrayList<>();
			
			lProfitLossSGlist = jdbcTemplate.query(ConsolidatedPLQueryUtil.getProfitAndLossQuery(companyCode, month, year),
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
				profitLossMap.put(sgCode, objFinalProfitAndLossBean);
			}
		} catch (DataAccessException e) {

		}
		return profitLossMap;
	}

}

	
