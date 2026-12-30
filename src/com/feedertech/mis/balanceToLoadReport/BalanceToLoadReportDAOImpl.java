package com.feedertech.mis.balanceToLoadReport;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.dashboardscreen.AdministratorBean;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.mis.utilization.UtilizationQueryUtil;

@Repository
public class BalanceToLoadReportDAOImpl implements BalanceToLoadReportDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public BalanceToLoadReportResultBean btlexport(String vessel, String voyage, String port,String slot) {
		// TODO Auto-generated method stub
		BalanceToLoadReportResultBean rBean  = new BalanceToLoadReportResultBean();
		String whereCond = "",Query="";
		try {
			if(vessel != null && !vessel.isEmpty()) {
				whereCond = whereCond+" and vessel in ("+vessel+") ";
			}
			if(port != null && !port.isEmpty()) {
				whereCond = whereCond+" and port in ('"+port+"') ";
			}
			if(slot != null && !slot.isEmpty()) {
				whereCond = whereCond+" and slot in (get_customer_short_name('"+slot+"')) ";
			}
			
			Query = "select * from get_btl_balance_with_mlo('"+voyage+"') where 1=1 " + whereCond + " order by voyage,polseq::int,slot asc";
			System.out.println(Query);
			
			rBean.setBeanList(jdbcTemplate.query(Query,new BeanPropertyRowMapper<>(BalanceToLoadReportBean.class)));
			
			if(rBean.getBeanList().size() > 0) {
				rBean.setSuccess(true);
			} else {
				rBean.setSuccess(false);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	@Override
	public List<SelectivityBean> getServiceVoyageList(String serviceId) {
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			String query = "select vessel_code as id, vessel_code || ' - ' || vessel_name as text from( " 
					+ " select distinct ve.vessel_code, ve.vessel_name, count(ls.voyage_id) as voy_count from (select distinct ls.voyage_id from loading_summary ls " 
					+ " where ls.sailing_dt::date <= now()::date) ls  "
					+ " inner join voyage v on v.voyage_id = ls.voyage_id " 
					+ " inner join vessel_master ve on ve.vessel_code = v.vessel_id " 
					+ " inner join vessel_service_master vsm on vsm.vessel_code = v.vessel_id where v.sector_id in ("+serviceId+")" 
					+ " group by ve.vessel_code) as t   "
					+ " order by vessel_name ";
			
			vesselList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselList;
	}

	@Override
	public ChartBean getVoyageList(String vesselId, String serviceId) {
		ChartBean chartBean = new ChartBean();
	
		
		List<AdministratorBean> voyageList = new ArrayList<>();
		List<String> chartLabel = new ArrayList<>();

		String voyageId = "";
		try {
			String temp = "select distinct v.voyage_id voyage,ve.vessel_capacity,net_reg_ton as vesselWeight from loading_summary ls "
					+ "inner join voyage v on v.voyage_id = ls.voyage_id "
					+ "inner join vessel_master ve on ve.vessel_code = v.vessel_id "
					+ "where ls.sailing_dt <= now() and ve.vessel_code in ("+vesselId+") and v.sector_id in ("+serviceId+") order by v.voyage_id desc ";
			
			voyageList = jdbcTemplate.query(temp, new BeanPropertyRowMapper<>(AdministratorBean.class));
			
			if(voyageList.isEmpty() && !vesselId.isEmpty()) {
				
			String query = "select distinct v.voyage_id voyage,ve.vessel_capacity,net_reg_ton as vesselWeight from loading_summary ls "
						+ "inner join voyage v on v.voyage_id = ls.voyage_id "
						+ "inner join vessel_master ve on ve.vessel_code = v.vessel_id "
						+ "where ls.sailing_dt <= now() and ve.vessel_code in ("+vesselId+") and v.sector_id in ("+serviceId+") " 
						+ "order by v.voyage_id desc ";
			
			voyageList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(AdministratorBean.class));
				
			}
			
			for (AdministratorBean voyageBean : voyageList) {
				
				voyageId = voyageBean.getVoyage();
				chartLabel.add(voyageId);
				
			}
			chartBean.setVoyageList(voyageList);
			chartBean.setChartLabel(chartLabel);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return chartBean;
		}
}
