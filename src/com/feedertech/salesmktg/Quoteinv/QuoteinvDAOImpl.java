package com.feedertech.salesmktg.Quoteinv;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;


@Repository
public class QuoteinvDAOImpl implements QuoteinvDAO {
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<QuoteinvBean> getQuotation() {

		List<QuoteinvBean> lQuotationBean = new ArrayList<>();
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			lQuotationBean =  jdbcTemplate.query(QuoteinvQueryUtil.getQuotation,new BeanPropertyRowMapper<>(QuoteinvBean.class));

			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}
	
	@Override
	public List<QuoteinvBean> getGeneralinv() {

		List<QuoteinvBean> lQuotationBean1 = new ArrayList<>();
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			lQuotationBean1 =  jdbcTemplate.query(QuoteinvQueryUtil.getGeneralInv,new BeanPropertyRowMapper<>(QuoteinvBean.class));

			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean1;
	}
	
	@Override
	public boolean saveQuotationHeader(QuoteinvBean lQuotationBean) throws Exception{
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;

		try {
		String quote=lQuotationBean.getQuoteno();
		String general=lQuotationBean.getGeneral();
		jdbcTemplate.update(QuoteinvQueryUtil.insertQuoteandinv,new Object[] {quote,general,userDetails.getUserId()});
		isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
			isSuccess = false;
		}
		return isSuccess;
	}
	
	@Override
	public List<QuoteinvBean> getQuoteinvBean(QuoteinvBean quotationBean) {
		
	List<QuoteinvBean> QuoteinvBean = new ArrayList<>();
		
	try {
		String sDynamicQuery =QuoteinvQueryUtil.Quote_Invoice;
		
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(sDynamicQuery);
		for (Map row : rows) {
			QuoteinvBean newbean = new QuoteinvBean();
			newbean.setQuoteno(String.valueOf(row.get("quoteno")));
			newbean.setInvoiceno(String.valueOf(row.get("invoiceno")));
			QuoteinvBean.add(newbean);
		}
	} catch (DataAccessException e) {
		//LOGGER.error("Error in ", e);

	}
	return QuoteinvBean;
	
	}


}
