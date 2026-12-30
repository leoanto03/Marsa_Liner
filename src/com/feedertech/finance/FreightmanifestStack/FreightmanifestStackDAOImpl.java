package com.feedertech.finance.FreightmanifestStack;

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
public class FreightmanifestStackDAOImpl implements FreightmanifestStackDAO{
	@Autowired
	DataSource dataSource;

	
	@Override
	public List<FreightmanifestStackBean> List() throws Exception {
		List<FreightmanifestStackBean> list = new ArrayList<FreightmanifestStackBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		FreightmanifestStackBean bean2 = new FreightmanifestStackBean();
		String whereCond = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
     
			list = jdbcTemplate.query(FreightmanifestStackQueryUtil.stack_list ,
					new BeanPropertyRowMapper<FreightmanifestStackBean>(FreightmanifestStackBean.class));

   
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	@Override
	public List<FreightmanifestStackBean> searchportDtl(FreightmanifestStackBean objFreightmanifestStackBean) throws Exception {
		List<FreightmanifestStackBean> searchList = new ArrayList<>();
		String whereCond = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			
				if (objFreightmanifestStackBean.getLineCode() != null && !objFreightmanifestStackBean.getLineCode().isEmpty()) {
			whereCond = whereCond + " and tdl.line_code='" + objFreightmanifestStackBean.getLineCode() + "'";
		}
				
				if (objFreightmanifestStackBean.getRotationNo() != null && !objFreightmanifestStackBean.getRotationNo().isEmpty()) {
			whereCond = whereCond + " and tdl.curr_rotation='" + objFreightmanifestStackBean.getRotationNo()+ "'";
		}
				if (objFreightmanifestStackBean.getVoyage() != null && !objFreightmanifestStackBean.getVoyage().isEmpty()) {
					whereCond = whereCond + " and st.voyage_name='" + objFreightmanifestStackBean.getVoyage()+ "'";
				}
				
				if (objFreightmanifestStackBean.getExvoyage() != null && !objFreightmanifestStackBean.getExvoyage().isEmpty()) {
					whereCond = whereCond + " and st.ex_voyage_name='" + objFreightmanifestStackBean.getExvoyage()+ "'";
				}
				
				if (objFreightmanifestStackBean.getStackusage() != null && !objFreightmanifestStackBean.getStackusage().isEmpty()) {
					whereCond = whereCond + " and st.stack_usage_id='" + objFreightmanifestStackBean.getStackusage()+ "'";
				}

			searchList = jdbcTemplate.query(FreightmanifestStackQueryUtil.stack_list_search + whereCond + "group by  st.stack_usage_id,voyage_name,st.pol,st.pod,st.fpod,st.ex_voyage_name, "
					+ "stack_invoice_id,stack_cost_id,st.customer,d20,d40,m20,m40,gih.invoice_dt,gih.bc_amount, "
					+ "gih.tc_amount,cr.creditnote_date,cu.cust_name,tdl.line_code,tdl.curr_rotation,cr.creditnote_no",
					new BeanPropertyRowMapper<FreightmanifestStackBean>(FreightmanifestStackBean.class));

			
			
		/*	searchList = jdbcTemplate.query(FreightmanifestStackQueryUtil.stack_list ,
					new BeanPropertyRowMapper<FreightmanifestStackBean>(FreightmanifestStackBean.class));*/

   
	
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return searchList;
	}
}
	

