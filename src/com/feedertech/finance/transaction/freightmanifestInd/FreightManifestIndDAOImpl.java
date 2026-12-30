package com.feedertech.finance.transaction.freightmanifestInd;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class FreightManifestIndDAOImpl implements FreightManifestIndDAO{
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public FreightReportIndResultBean viewExcelReport(FreightReportIndBean bean, String company) {
		// TODO Auto-generated method stub

		FreightReportIndResultBean rBean = new FreightReportIndResultBean();
		List<FreightReportIndBean> lFreightReportBean = new ArrayList<>();
		try {
			
			String Query = "select * from get_fm_india('"+ bean.getFromDate() +"','"+ bean.getToDate() +"','"+company+"')";
			
			System.out.println(Query);

			lFreightReportBean = jdbcTemplate.query(Query,new BeanPropertyRowMapper<>(FreightReportIndBean.class));
			
			if(!lFreightReportBean.isEmpty()) {
				rBean.setLfreightReportInd(lFreightReportBean);
				rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
				rBean.setLfreightReportInd(new ArrayList<>());
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	

}
