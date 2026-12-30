package com.feedertech.salesmktg.swap;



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
public class SwapDAOImpl implements SwapDAO{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate; 

	@Override
	public List<SwapBean> getLoanMasterList() {
		List<SwapBean> loanDtlList=new ArrayList<>();
		try{
			loanDtlList=jdbcTemplate.query(SwapQueryUtil.SELECT_SWAP_LIST_DTL,new BeanPropertyRowMapper<>(SwapBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return loanDtlList;
	}
	
	@Override
	public SwapResultBean saveLoanMaster(SwapResultBean loanMasterResultBean) {
		SwapResultBean resultBean =new SwapResultBean();
		String loanCode="";
		try{
			SwapBean headerBean=loanMasterResultBean.getSwaprobHeader();
			Map<String, Object> paramMap=new HashMap<>();
			paramMap.put("month", headerBean.getMonth());
			paramMap.put("year", headerBean.getYear()); 
			//if(loanMasterResultBean.getSaveFlag().equalsIgnoreCase("S")){
				loanCode=jdbcTemplate.queryForObject(SwapQueryUtil.GENERATE_SWAPROB_CODE,String.class);
				paramMap.put("swapCode", loanCode);
			namedParameterJdbcTemplate.update(SwapQueryUtil.INSERT_SWR_MASTER, paramMap);
		//	}
		/*else{
				loanCode=headerBean.getLoanCode();
//				paramMap.put("loanCode", headerBean.getLoanCode());
//				namedParameterJdbcTemplate.queryForObject(LoanMasterQueryUtil.UPDATE_LOAN_MASTER, paramMap,String.class);
				jdbcTemplate.update(DFRobQuoteQueryUtil.DELETE_LOAN_INTEREST_DTL,loanCode);
				jdbcTemplate.update(DFRobQuoteQueryUtil.DELETE_LOAN_REPAYMENT_DTL,loanCode);
			}*/
			//INSERT INTEREST DTL
			if(loanMasterResultBean.getSwaprobDtl().size()>0){
				for(SwapBean interestBean :loanMasterResultBean.getSwaprobDtl()){
					jdbcTemplate.update(SwapQueryUtil.INSERT_SWR_DTL,
							new Object[]{loanCode,interestBean.getVessel(),interestBean.getVoyage(),interestBean.getQty(),interestBean.getRate()});
				}
			}
			
			resultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public List<SwapBean> getServicelist() {
		List<SwapBean> companyList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			companyList = jdbcTemplate.query(SwapQueryUtil.GET_SERVICE_LIST,
					new BeanPropertyRowMapper<>(SwapBean.class));
			return companyList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return companyList;
	}
	
	@Override
	public List<SwapBean> getCustomerList() {
		List<SwapBean> companyList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			companyList = jdbcTemplate.query(SwapQueryUtil.GET_Customer_LIST,
					new BeanPropertyRowMapper<>(SwapBean.class));
			return companyList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return companyList;
	}
}

