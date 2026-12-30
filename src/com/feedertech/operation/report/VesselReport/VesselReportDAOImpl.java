package com.feedertech.operation.report.VesselReport;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class VesselReportDAOImpl implements VesselReportDAO{
	@Autowired
	DataSource dataSource;

	@Override
	public List<VesselReportBean> getList(VesselReportBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<VesselReportBean> objbean = new ArrayList<VesselReportBean>();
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
		
		
			objbean = jdbcTemplate.query(VesselReportQueryUtil.list + whereCond + "",
					new BeanPropertyRowMapper<VesselReportBean>(VesselReportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}
	
	

	@Override
	public List<VesselReportBean> searchportDtl(VesselReportBean bean) throws Exception {
		List<VesselReportBean> searchList = new ArrayList<>();
		//List<VesselReportBean> objbean = new ArrayList<VesselReportBean>();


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
				whereCond = whereCond + " and vessel_arrived_harbour >=to_date('" + bean.getFromDate() + "','dd/mm/yyyy hh24:mi')";
			}

	
			if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				whereCond = whereCond + " and vessel_arrived_harbour <=to_date('" + bean.getToDate() + "','dd/mm/yyyy hh24:mi')";
			}
	
			searchList = jdbcTemplate.query(VesselReportQueryUtil.list + whereCond + "",
					new BeanPropertyRowMapper<VesselReportBean>(VesselReportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return searchList;
	}



}
