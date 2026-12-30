package com.feedertech.finance.invoice.Pendingapproval;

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
public class PendingapprovalDAOImpl implements PendingapprovalDAO{
	@Autowired
	DataSource dataSource;

	
	@Override
	public List<PendingapprovalBean> List() throws Exception {
		List<PendingapprovalBean> list = new ArrayList<PendingapprovalBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		PendingapprovalBean bean2 = new PendingapprovalBean();
		String whereCond = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
     
			list = jdbcTemplate.query(PendingapprovalQueryUtil.list ,
					new BeanPropertyRowMapper<PendingapprovalBean>(PendingapprovalBean.class));

   
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	

	@Override
	public List<PendingapprovalBean> getList(PendingapprovalBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<PendingapprovalBean> lQuotationBean = new ArrayList<PendingapprovalBean>();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			
		
			lQuotationBean = jdbcTemplate.query(PendingapprovalQueryUtil.list,
					new BeanPropertyRowMapper<PendingapprovalBean>(PendingapprovalBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lQuotationBean;
	}
	

	
	@Override
	public List<PendingapprovalBean> searchportDtl(PendingapprovalBean objPendingapprovalBean) throws Exception {
		List<PendingapprovalBean> searchList = new ArrayList<>();
		String whereCond = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			

			
				if (objPendingapprovalBean.getLinecode()!= null && !objPendingapprovalBean.getLinecode().isEmpty()) {
			whereCond = whereCond + " and tdl.line_code='" + objPendingapprovalBean.getLinecode() + "'";
	          	}
				
				if (objPendingapprovalBean.getDischargerotation() != null && !objPendingapprovalBean.getDischargerotation().isEmpty()) {
			whereCond = whereCond + " and trim(tdl.voyage_id)='" + objPendingapprovalBean.getDischargerotation()+ "'";
		        }

				/*if (objPendingapprovalBean.getStackid() != null && !objPendingapprovalBean.getStackid().isEmpty()) {
					whereCond = whereCond + " and tdl.stack_usage_id='" + objPendingapprovalBean.getStackid()+ "'";
				}
				
				if (objPendingapprovalBean.getVessel() != null && !objPendingapprovalBean.getVessel().isEmpty()) {
					whereCond = whereCond + " and vessel='" + objPendingapprovalBean.getVessel()+ "'";
				}
				
				if (objPendingapprovalBean.getVoyage() != null && !objPendingapprovalBean.getVoyage().isEmpty()) {
					whereCond = whereCond + " and loadVoyage='" + objPendingapprovalBean.getVoyage()+ "'" 
									+ " or dischargeVoyage='" + objPendingapprovalBean.getVoyage()+ "'" ;
				}*/
				
				
	    	searchList = jdbcTemplate.query(PendingapprovalQueryUtil.list + whereCond + "  order by tdl.voyage_id, tdl.line_code",
			new BeanPropertyRowMapper<PendingapprovalBean>(PendingapprovalBean.class));
	    	//System.out.println(searchList);
		
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return searchList;
	}
	
	
}
