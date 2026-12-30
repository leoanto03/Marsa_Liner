package com.feedertech.operation.report.longTermScheduleReport;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class LongTermScheduleReportDAOImpl implements LongTermScheduleReportDAO{
	@Autowired
	DataSource dataSource;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public List<LongTermScheduleReportBean> getList(LongTermScheduleReportBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<LongTermScheduleReportBean> objbean = new ArrayList<>();
		String whereCond = "";
		String fromDt = "";
		String toDt = "";
		String  vessel = "";
		String  voyage = "";
		String  pol = "";
		String  pod = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			fromDt = bean.getFromDate();
			toDt = bean.getToDate();
			vessel =bean.getVessel();
			voyage=bean.getVoyage();
			pol=bean.getPol();
			pod=bean.getLpod();

			
			if (bean.getPol() != null && !bean.getPol().isEmpty()) {
				whereCond = whereCond + " and to_port in (" + bean.getPol() + ")";
			} 
			
			
			if (bean.getVessel() != null && !bean.getVessel().isEmpty()) {
				whereCond = whereCond + " and vessel='" + bean.getVessel() + "'";
			}
			
			if (bean.getVoyage() != null && !bean.getVoyage().isEmpty()) {
				whereCond = whereCond + " and voyage_id='" + bean.getVoyage() + "'";
			}
			
						
			if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
				whereCond = whereCond + " and vessel_arrived_harbour >=to_date('" + bean.getFromDate() + "','dd/mm/yyyy')";
			}

	
			if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				whereCond = whereCond + " and vessel_arrived_harbour <=to_date('" + bean.getToDate() + "','dd/mm/yyyy')";
			}
		
		
			objbean = jdbcTemplate.query(LongTermScheduleReportQueryUtil.list + whereCond + "",
					new BeanPropertyRowMapper<>(LongTermScheduleReportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}
	
	

	@Override
	public List<LongTermScheduleReportBean> searchportDtl(LongTermScheduleReportBean bean) throws Exception {
		List<LongTermScheduleReportBean> searchList = new ArrayList<>();
		String query = "";
		String fromDt = "";
		String toDt = "";
		String  sector = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			
			fromDt = bean.getFromDate();
			toDt = bean.getToDate();
			sector =bean.getSector();

			query = jdbcTemplate.queryForObject(LongTermScheduleReportQueryUtil.queryList, new Object[] { sector,fromDt,toDt }, String.class);
			

			query = jdbcTemplate.queryForObject(query, new Object[] { sector,fromDt,toDt }, String.class);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return searchList;
	}


	
	@Override
	public List<Map<String, Object>> longTermScheduleRpt(LongTermScheduleReportBean reffbean){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> row = new ArrayList<>();
		try{
			String checkCond ="";
			int count=0;
         
				
			count=jdbcTemplate.queryForObject(LongTermScheduleReportQueryUtil.countcheck,new Object[]{reffbean.getSector(),reffbean.getFromDate(),reffbean.getToDate()},Integer.class);
			
			if(count>0){
				String dynamicQuery = jdbcTemplate.queryForObject(LongTermScheduleReportQueryUtil.queryList,new Object[]{reffbean.getSector(),reffbean.getFromDate(),reffbean.getToDate()},String.class);
				//System.out.println("Long Term Scheduler Dynamic Query : "+dynamicQuery);
				row = jdbcTemplate.queryForList(dynamicQuery);
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return row;
	}

	@Override
	public Integer longTermScheduleRptHeaderCount(LongTermScheduleReportBean reffbean){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> row = new ArrayList<>();
		Integer count=0;	
		try{	
			count=jdbcTemplate.queryForObject(LongTermScheduleReportQueryUtil.countHeader,new Object[]{reffbean.getSector(),reffbean.getFromDate(),reffbean.getToDate()},Integer.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return count;
	}

	@Override
	public List<String> longTermScheduleRptHorizVoyDtl(LongTermScheduleReportBean reffbean){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<String> row = new ArrayList<>();
		try{
			int count=0;		
			count=jdbcTemplate.queryForObject(LongTermScheduleReportQueryUtil.countcheck,new Object[]{reffbean.getSector(),reffbean.getFromDate(),reffbean.getToDate()},Integer.class);
			if(count>0){
				row = jdbcTemplate.queryForList(LongTermScheduleReportQueryUtil.getVoyageDetails,new Object[]{reffbean.getSector(),reffbean.getFromDate(),reffbean.getToDate()},String.class);
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return row;
	}

	@Override
	public List<Map<String, Object>> longTermScheduleRptHorizVoyETADtl(LongTermScheduleReportBean reffbean, String voyage){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> row = new ArrayList<>();
		try{
			row = jdbcTemplate.queryForList(LongTermScheduleReportQueryUtil.getVoyageETADetails,new Object[]{reffbean.getSector(),reffbean.getFromDate(),reffbean.getToDate(), voyage});
		}catch(Exception e){
			e.printStackTrace();
		}
		return row;
	}
	
	@Override
	public LongTermScheduleReportResultBean longTermScheduleRptCons(LongTermScheduleReportBean reffbean){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		LongTermScheduleReportResultBean innerBean = new LongTermScheduleReportResultBean(); 
		try{
			String checkCond ="";
			int count=0;
			List<Map<String, Object>> row = new ArrayList<>();
				
			count=jdbcTemplate.queryForObject(LongTermScheduleReportQueryUtil.countcheck,new Object[]{reffbean.getSector(),reffbean.getFromDate(),reffbean.getToDate()},Integer.class);
			
			if(count>0){
				String dynamicQuery = jdbcTemplate.queryForObject(LongTermScheduleReportQueryUtil.queryList,new Object[]{reffbean.getSector(),reffbean.getFromDate(),reffbean.getToDate()},String.class);
				//System.out.println("Long Term Scheduler Dynamic Query : "+dynamicQuery);
				row = jdbcTemplate.queryForList(dynamicQuery);
				innerBean.setResultBean(row);
				innerBean.setSector(reffbean.getSector());
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return innerBean;
	}
	
	@Override
	public String getVesselOperator(LongTermScheduleReportBean reffbean, String vessel){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String vesselOperator = "";
		try{
			int count=0;
			List<Map<String, Object>> row = new ArrayList<>();
			String[] vslOper = vessel.split("-");
			count=jdbcTemplate.queryForObject(LongTermScheduleReportQueryUtil.countVesselOperator,new Object[]{ reffbean.getSector(),reffbean.getFromDate(),reffbean.getToDate(), vslOper[0] },Integer.class);
			
			if(count>0){
				vesselOperator = jdbcTemplate.queryForObject(LongTermScheduleReportQueryUtil.getVesselOperator,new Object[]{ reffbean.getSector(),reffbean.getFromDate(),reffbean.getToDate(), vslOper[0] },String.class);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return vesselOperator;
	}

	@Override
	public List<Map<String, Object>> getVesselPositionList(Date asOn, List<String> services) throws CustomException {
		try {
			boolean allServices = services == null || services.isEmpty();
			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("asOn", new Timestamp(asOn.getTime()));
			params.addValue("allServices", allServices);
			// IN () is invalid SQL, so pass a dummy value when every service is wanted
			params.addValue("services", allServices ? Collections.singletonList("#") : services);
			return namedParameterJdbcTemplate.queryForList(LongTermScheduleReportQueryUtil.VESSEL_POSITION_RPT, params);
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException("Unable to fetch the vessel position details");
		}
	}

}
