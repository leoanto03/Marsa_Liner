package com.feedertech.performancereport;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class PerformancereportDaoImpl implements PerformancereportDao {
		
	@Autowired
	DataSource dataSource;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<PerformancereportBean> getVoyagesClosed(String voyagesClosedFlag,String fromDate,String toDate) throws Exception {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<PerformancereportBean> listbean = new ArrayList<PerformancereportBean>();
		try{
			String whereCond = "";
			if(voyagesClosedFlag!=null && !voyagesClosedFlag.equals("A")){
				whereCond = " where third_party='"+voyagesClosedFlag+"' ";
			}
			if( fromDate!=null && !fromDate.isEmpty()){
				if(whereCond.isEmpty()){
					whereCond = " where closeDate1>=to_date('"+fromDate+"','dd/mm/yyyy') ";
				}else{
					whereCond = whereCond +" and closeDate1>=to_date('"+fromDate+"','dd/mm/yyyy') ";
				}
			}
			if( toDate!=null && !toDate.isEmpty()){
				if(whereCond.isEmpty()){
					whereCond = " where closeDate1<=to_date('"+toDate+"','dd/mm/yyyy') ";
				}else{
					whereCond = whereCond +" and closeDate1<=to_date('"+toDate+"','dd/mm/yyyy') ";
				}
			}
			if( (fromDate==null || fromDate.isEmpty()) &&  (toDate==null || toDate.isEmpty()) ){
				if(whereCond.isEmpty()){
					whereCond = " where closeDate1 between (now()-interval '10 days') and now() ";
				}else{
					whereCond = whereCond+" and closeDate1 between (now()-interval '10 days') and now()  ";
				}
			}
			listbean = jdbcTemplate.query(PerformancereportQueryUtil.get_voyages_closed+whereCond+" order by closedate desc", 
										  new BeanPropertyRowMapper<PerformancereportBean>(PerformancereportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listbean;
	}
	
	@Override
	public List<PerformancereportBean> getVoyagesToBeClosed() throws Exception {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<PerformancereportBean> listbean = new ArrayList<PerformancereportBean>();
		try{
			listbean = jdbcTemplate.query(PerformancereportQueryUtil.get_voyages_to_be_closed, 
										  new BeanPropertyRowMapper<PerformancereportBean>(PerformancereportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listbean;
	}
	
	@Override
	public List<PerformancereportBean> getCurrentVoyages(String currentvoyagesFlag) throws Exception {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<PerformancereportBean> listbean = new ArrayList<PerformancereportBean>();
		try{
			String whereCond = "";
			if(currentvoyagesFlag!=null && !currentvoyagesFlag.equals("A")){
				whereCond = " and third_party='"+currentvoyagesFlag+"' ";
			}
			listbean = jdbcTemplate.query(PerformancereportQueryUtil.get_current_voyages+whereCond+" order by sch_start_date::Date desc,v.voyage_id ", 
										  new BeanPropertyRowMapper<PerformancereportBean>(PerformancereportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listbean;
	}
	
	@Override
	public List<PerformancereportBean> getExpectedVoyages() throws Exception {
		List<PerformancereportBean> listbean = new ArrayList<PerformancereportBean>();
		try{
			listbean = jdbcTemplate.query(PerformancereportQueryUtil.get_expected_voyages, 
										  new BeanPropertyRowMapper<PerformancereportBean>(PerformancereportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listbean;
	}
	
	@Override
	public List<PerformancereportBean> getRV(PerformancereportBean rfBean) throws Exception {
		List<PerformancereportBean> rvList = new ArrayList<PerformancereportBean>();
		try{
			String whereCond = "",sector="";
			if(!rfBean.getCompletionDate().isEmpty() ){
				whereCond = " and completion_date::date<= to_date('"+rfBean.getCompletionDate()+"','dd/mm/yyyy') ";
			}
			if(!rfBean.getCommenceDate().isEmpty() ){
				whereCond = " and completion_date::date>= to_date('"+rfBean.getCommenceDate()+"','dd/mm/yyyy') ";
			}
			if(rfBean.getServiceList()!=null &&  rfBean.getServiceList().size()>0 ){
				for (int i = 0; i < rfBean.getServiceList().size(); i++) {
					sector += "'" + rfBean.getServiceList().get(i) + "',";
				}
				StringBuilder str = new StringBuilder(sector);
				sector = str.replace(sector.lastIndexOf(","), sector.lastIndexOf(",") + 1, "").toString();
				whereCond = " and sector_id in("+sector+")  ";
			}
			jdbcTemplate.execute(" set datestyle to DMY");
			rvList = jdbcTemplate.query(PerformancereportQueryUtil.get_rv+whereCond+" order by sector_id,voyage_no,completion_date ", 
										  new BeanPropertyRowMapper<PerformancereportBean>(PerformancereportBean.class));
			try {
				
				auditLogDao.auditLogForInsertList("", "F3653", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rvList;
	}
}
