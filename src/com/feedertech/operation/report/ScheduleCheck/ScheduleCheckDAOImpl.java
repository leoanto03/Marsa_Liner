package com.feedertech.operation.report.ScheduleCheck;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;

@Repository
public class ScheduleCheckDAOImpl implements ScheduleCheckDAO{
	@Autowired
	DataSource dataSource;	

	@Override
	public List<ScheduleCheckBean> searchportDtl(ScheduleCheckBean bean) throws Exception {
		List<ScheduleCheckBean> searchList = new ArrayList<>();
		//List<ScheduleCheckBean> objbean = new ArrayList<ScheduleCheckBean>();


		String polCond = "";
		String polScheCond = "";
		String fromDateCond = "";
		String fromDateSchedCond = "";
		try {
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
						
			if (bean.getPol() != null && !bean.getPol().isEmpty()) {
				polCond = " and get_port_iso(from_port_id) in (" + bean.getPol() + ")";
				polScheCond = " and get_port_iso(vvsd.port_code) in (" + bean.getPol() + ")";
			}
									
			if (bean.getFromDate() != null && !bean.getFromDate().isEmpty() && bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				fromDateCond = " and  vp.eta::date between to_date('"+bean.getFromDate()+"','DD/MM/YYYY') and to_date('"+bean.getToDate()+"','DD/MM/YYYY')";
				fromDateSchedCond = " and  vvsd.eta::date between to_date('"+bean.getFromDate()+"','DD/MM/YYYY') and to_date('"+bean.getToDate()+"','DD/MM/YYYY')";
			}
			System.out.println("Query : " + ScheduleCheckQueryUtil.get_details(fromDateCond, fromDateSchedCond, polCond, polScheCond));
			searchList = jdbcTemplate.query(ScheduleCheckQueryUtil.get_details(fromDateCond, fromDateSchedCond, polCond, polScheCond),
					new BeanPropertyRowMapper<>(ScheduleCheckBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return searchList;
	}



}
