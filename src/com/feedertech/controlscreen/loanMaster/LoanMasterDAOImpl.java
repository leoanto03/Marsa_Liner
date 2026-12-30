package com.feedertech.controlscreen.loanMaster;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class LoanMasterDAOImpl implements LoanMasterDAO{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate; 

	@Override
	public List<LoanMasterBean> getLoanMasterList() {
		List<LoanMasterBean> loanDtlList=new ArrayList<LoanMasterBean>();
		try{
			loanDtlList=jdbcTemplate.query(LoanMasterQueryUtil.SELECT_LOAN_MASTER_DTL,new BeanPropertyRowMapper<LoanMasterBean>(LoanMasterBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return loanDtlList;
	}
	
	@Override
	public LoanMasterResultBean saveLoanMaster(LoanMasterResultBean loanMasterResultBean) {
		LoanMasterResultBean resultBean =new LoanMasterResultBean();
		String loanCode="";
		try{
			LoanHeaderBean headerBean=loanMasterResultBean.getLoanHeader();
			Map<String, Object> paramMap=new HashMap<String, Object>();
			paramMap.put("companyCode", headerBean.getCompanyCode());
			paramMap.put("loanRefNo", headerBean.getLoanRefNo());
			paramMap.put("loanAmount", headerBean.getLoanAmount());
			paramMap.put("startDate", headerBean.getStartDate());
			paramMap.put("endDate", headerBean.getEndDate());
			if(loanMasterResultBean.getSaveFlag().equalsIgnoreCase("S")){
				loanCode=jdbcTemplate.queryForObject(LoanMasterQueryUtil.GENERATE_LOAN_CODE,String.class);
				paramMap.put("loanCode", loanCode);
				namedParameterJdbcTemplate.update(LoanMasterQueryUtil.INSERT_LOAN_MASTER, paramMap);
			}else{
				loanCode=headerBean.getLoanCode();
//				paramMap.put("loanCode", headerBean.getLoanCode());
//				namedParameterJdbcTemplate.queryForObject(LoanMasterQueryUtil.UPDATE_LOAN_MASTER, paramMap,String.class);
				jdbcTemplate.update(LoanMasterQueryUtil.DELETE_LOAN_INTEREST_DTL,loanCode);
				jdbcTemplate.update(LoanMasterQueryUtil.DELETE_LOAN_REPAYMENT_DTL,loanCode);
			}
			//INSERT REPAYMENT DTL
			if(loanMasterResultBean.getlRepaymentDtl().size()>0){
				for(RepaymentBean repaymentBean : loanMasterResultBean.getlRepaymentDtl()){
					jdbcTemplate.update(LoanMasterQueryUtil.INSERT_LOAN_REPAYMENT_DTL,
							new Object[]{loanCode,repaymentBean.getRepaymentDate(),repaymentBean.getRepaymentAmount()});
				}
			}
			
			//INSERT INTEREST DTL
			if(loanMasterResultBean.getlInterestDtl().size()>0){
				for(InterestBean interestBean : loanMasterResultBean.getlInterestDtl()){
					jdbcTemplate.update(LoanMasterQueryUtil.INSERT_LOAN_INTEREST_DTL,
							new Object[]{loanCode,interestBean.getInterestPercentage(),interestBean.getInterestFromDate(),interestBean.getInterestToDate()});
				}
			}
			
			resultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public LoanMasterResultBean getEditLoanDtl(String loanCode) {
		LoanMasterResultBean resultBean=new LoanMasterResultBean();
		 LoanHeaderBean loanHeader =new LoanHeaderBean();
		 List<RepaymentBean> lRepaymentDtl =new ArrayList<RepaymentBean>();
		 List<InterestBean> lInterestDtl =new ArrayList<InterestBean>();
		 try{
			 loanHeader=jdbcTemplate.queryForObject(LoanMasterQueryUtil.SELECT_LOAN_MASTER_BY_LOAN_CODE,new Object[]{loanCode},new BeanPropertyRowMapper<LoanHeaderBean>(LoanHeaderBean.class));
			 lRepaymentDtl=jdbcTemplate.query(LoanMasterQueryUtil.SELECT_LOAN_REPAY_BY_LOAN_CODE,new Object[]{loanCode},new BeanPropertyRowMapper<RepaymentBean>(RepaymentBean.class));
			 lInterestDtl=jdbcTemplate.query(LoanMasterQueryUtil.SELECT_LOAN_INTEREST_BY_LOAN_CODE,new Object[]{loanCode}, new BeanPropertyRowMapper<InterestBean>(InterestBean.class));
			 resultBean.setLoanHeader(loanHeader);
			 resultBean.setlInterestDtl(lInterestDtl);
			 resultBean.setlRepaymentDtl(lRepaymentDtl);
		 }catch(Exception e){
			 e.printStackTrace();
		 }
		return resultBean;
	}
	

}
