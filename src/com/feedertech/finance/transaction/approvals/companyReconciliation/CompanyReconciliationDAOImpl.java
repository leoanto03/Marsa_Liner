package com.feedertech.finance.transaction.approvals.companyReconciliation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;

@Repository
public class CompanyReconciliationDAOImpl implements CompanyReconciliationDAO{

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Override
	public CompanyReconciliationResultBean getListOfGL(String companyCode) {
		CompanyReconciliationResultBean resultBean =new CompanyReconciliationResultBean();
		List<CompanyReconciliationBean> companyReconciliationList=new ArrayList<CompanyReconciliationBean>();
		try{
			String sql=CompanyReconciliationQueryUtil.SELECT_GL_DTL;
			if(!companyCode.isEmpty()){
				sql+=" and upper(gl.company_code)=upper('"+companyCode+"') ";
			}
			
			sql+=" order by ledger_dt desc";
			companyReconciliationList=jdbcTemplate.query(sql,
					new Object[]{AccountsConstants.MANAGING_COMPANY_OTHERS},
					new BeanPropertyRowMapper<CompanyReconciliationBean>(CompanyReconciliationBean.class));
			resultBean.setCompanyReconciliationList(companyReconciliationList);
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}

}
