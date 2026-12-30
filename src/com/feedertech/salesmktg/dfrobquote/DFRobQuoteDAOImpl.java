package com.feedertech.salesmktg.dfrobquote;



import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;

@Repository
public class DFRobQuoteDAOImpl implements DFRobQuoteDAO{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate; 

	@Override
	public List<DFRobQuoteBean> getLoanMasterList() {
		List<DFRobQuoteBean> loanDtlList=new ArrayList<>();
		try{
			loanDtlList=jdbcTemplate.query(DFRobQuoteQueryUtil.SELECT_LOAN_MASTER_DTL,new BeanPropertyRowMapper<>(DFRobQuoteBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return loanDtlList;
	}
	
	@Override
	public DFRobQuoteResultBean saveLoanMaster(DFRobQuoteResultBean loanMasterResultBean) {
		DFRobQuoteResultBean resultBean =new DFRobQuoteResultBean();
		String loanCode="";
		try{
			DFRobQuoteBean headerBean=loanMasterResultBean.getDfrobHeader();
			Map<String, Object> paramMap=new HashMap<>();
			paramMap.put("month", headerBean.getMonth());
			paramMap.put("year", headerBean.getYear()); 
			//if(loanMasterResultBean.getSaveFlag().equalsIgnoreCase("S")){
				loanCode=jdbcTemplate.queryForObject(DFRobQuoteQueryUtil.GENERATE_DFROB_CODE,String.class);
				paramMap.put("dfrCode", loanCode);
			namedParameterJdbcTemplate.update(DFRobQuoteQueryUtil.INSERT_DFR_MASTER, paramMap);
		//	}
		/*else{
				loanCode=headerBean.getLoanCode();
//				paramMap.put("loanCode", headerBean.getLoanCode());
//				namedParameterJdbcTemplate.queryForObject(LoanMasterQueryUtil.UPDATE_LOAN_MASTER, paramMap,String.class);
				jdbcTemplate.update(DFRobQuoteQueryUtil.DELETE_LOAN_INTEREST_DTL,loanCode);
				jdbcTemplate.update(DFRobQuoteQueryUtil.DELETE_LOAN_REPAYMENT_DTL,loanCode);
			}*/
			//INSERT INTEREST DTL
			if(loanMasterResultBean.getDfrobDtl().size()>0){
				for(DFRobQuoteBean interestBean : loanMasterResultBean.getDfrobDtl()){
					jdbcTemplate.update(DFRobQuoteQueryUtil.INSERT_DFR_DTL,
							new Object[]{loanCode,interestBean.getService(),interestBean.getCustomer(),interestBean.getQty(),interestBean.getRate()});
				}
			}
			
			resultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public List<DFRobQuoteBean> getServicelist() {
		List<DFRobQuoteBean> companyList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			companyList = jdbcTemplate.query(DFRobQuoteQueryUtil.GET_SERVICE_LIST,
					new BeanPropertyRowMapper<>(DFRobQuoteBean.class));
			return companyList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return companyList;
	}
	
	@Override
	public List<DFRobQuoteBean> getCustomerList() {
		List<DFRobQuoteBean> companyList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			companyList = jdbcTemplate.query(DFRobQuoteQueryUtil.GET_Customer_LIST,
					new BeanPropertyRowMapper<>(DFRobQuoteBean.class));
			return companyList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return companyList;
	}
}

