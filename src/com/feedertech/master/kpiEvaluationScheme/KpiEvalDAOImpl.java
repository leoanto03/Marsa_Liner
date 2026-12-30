package com.feedertech.master.kpiEvaluationScheme;

import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

import jxl.common.Logger;

@Repository
@Transactional
public class KpiEvalDAOImpl implements KpiEvalDAO{
	private final static Logger LOGGER = Logger.getLogger(KpiEvalDAOImpl.class);
	 

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public KpiEvalBean save(KpiEvalBean bean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		KpiEvalBean kpiEvalBean=new KpiEvalBean();

	    try {
	    	
	    	int schemeNameCount = jdbcTemplate.queryForObject(KpiEvalQueryUtil.CHECK_DUPLICATE_SCHEME_NAME, 
                    new Object[]{bean.getSchemeName()}, Integer.class);
if (schemeNameCount > 0) {
	kpiEvalBean.setIsSuccess(false);
	kpiEvalBean.setMessage("Scheme Name already exists!");
     return kpiEvalBean;
}
	        //  Generate next ES code (header)
	        String esCode = jdbcTemplate.queryForObject(
	                KpiEvalQueryUtil.GET_NEXT_ES_CODE,
	                new Object[] { "ES", "ES" },
	                String.class
	        );
	        esCode = "ES" + esCode;
	        bean.setEsCode(esCode);

	        //  Insert header record
	        jdbcTemplate.update(
	                KpiEvalQueryUtil.INSERT_EVAL_HDR,
	                bean.getEsCode(),
	                bean.getEntity(),
	                bean.getEfreq(),
	                bean.getSchemeName(),
	                bean.getValidFrom(),   // must be in 'YYYY-MM-DD HH24:MI:SS' format
	                bean.getValidTill(),
	                userDetails.getUserId()
	        );

	        
	        //  Insert detail records
	        if (bean.getKpiCatDtl() != null && !bean.getKpiCatDtl().isEmpty()) {
	            for (KpiEvalBean detail : bean.getKpiCatDtl()) {

	            	String esDtlCode = jdbcTemplate.queryForObject(
	                        KpiEvalQueryUtil.GET_NEXT_ES_DTL_CODE,
	                        new Object[] { "ESD", "ESD" },
	                        String.class
	                );
	                esDtlCode = "ESD" + esDtlCode;
	                bean.setKpiDtlCode(esDtlCode);
	                
	            	
	                jdbcTemplate.update(
	                        KpiEvalQueryUtil.INSERT_EVAL_DTL,
	                        bean.getKpiDtlCode(),
	                        bean.getEsCode(),          // FK reference
	                        detail.getKpiCategories(),// category name from dropdown
	                        detail.getPercentage()     // stored as INT via CAST()
	                );
	            }
	        }

	        bean.setIsSuccess(true);
	        bean.setMessage("Saved successfully.");
	        return bean;

	    } catch (Exception e) {
	        bean.setIsSuccess(false);
	        bean.setMessage("Error while saving: " + e.getMessage());
	        LOGGER.error("Error in KPI Evaluation Save", e);
	        throw e;
	    }
	}

	
	@Override
	public List<KpiEvalBean> getList() {
		// TODO Auto-generated method stub
		List<KpiEvalBean> list = new ArrayList<KpiEvalBean>();

		try {
			
			list = jdbcTemplate.query(KpiEvalQueryUtil.list,new BeanPropertyRowMapper<KpiEvalBean>(KpiEvalBean.class) );

		}catch(Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getKPIList",e);
		}
		
		return list;
	}
	
	public Boolean validateKpiCatCode(String catcode) {
	    Boolean exists = false;
	    try {
 
			Integer count = jdbcTemplate.queryForObject(KpiEvalQueryUtil.sql, new Object[]{catcode}, Integer.class);

	        if (count != null && count > 0) {
	            exists = true;  // code already exists
	        }
	    } catch (DataAccessException e) {
	        LOGGER.error("Error validating KPI Category Code", e);
	    }
	    return exists;
	}
	
	@Override
	public KpiEvalBean update(KpiEvalBean bean) throws Exception {
		boolean isSuccess = false;
		int evalDtl = 0;
		int l = 0;
		String hdrcode = bean.getEsCode();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		KpiEvalBean kpiEvalBean=new KpiEvalBean();

		try {
			String id = bean.getEsCode();
	        if (id == null || id.isEmpty()) {
	        	kpiEvalBean.setMessage("Error: ID is missing");
	            return kpiEvalBean;
	        }
			int schemeNameCount = jdbcTemplate.queryForObject(KpiEvalQueryUtil.CHECK_DUPLICATE_SCHEME_NAME_UPDATE, 
                    new Object[]{bean.getSchemeName(),id}, Integer.class);
if (schemeNameCount > 0) {
	kpiEvalBean.setIsSuccess(false);
	kpiEvalBean.setMessage("Scheme Name already exists!");
     return kpiEvalBean;
}

			int i = jdbcTemplate.update(KpiEvalQueryUtil.update, bean.getEntity(), bean.getEfreq(),
					bean.getSchemeName(), bean.getValidFrom(), bean.getValidTill(), userDetails.getUserId(), bean.getEsCode());
			if (i > 0) {
				
					jdbcTemplate.update(KpiEvalQueryUtil.Delete_List, hdrcode);
				

				for (KpiEvalBean evalbean : bean.getKpiCatDtl()) {

					String esDtlCode = jdbcTemplate.queryForObject(
	                        KpiEvalQueryUtil.GET_NEXT_ES_DTL_CODE,
	                        new Object[] { "ESD", "ESD" },
	                        String.class
	                );
	                esDtlCode = "ESD" + esDtlCode;
	                
						
	                jdbcTemplate.update(KpiEvalQueryUtil.INSERT_EVAL_DTL, esDtlCode, hdrcode, evalbean.getKpiCategories(), evalbean.getPercentage());

					} 

				}
						isSuccess = true;
						bean.setIsSuccess(isSuccess);

		} catch (DataAccessException e) {

			isSuccess = false;
			bean.setIsSuccess(isSuccess);
			bean.setMessage("Error in Update :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public KpiEvalBean delete(String esCode) throws Exception {
		// TODO Auto-generated method stub
		KpiEvalBean bean = new KpiEvalBean();
		boolean isSuccess = false;
		try {
			int j = jdbcTemplate.update(KpiEvalQueryUtil.delete_dtl, esCode);
		int l = jdbcTemplate.update(KpiEvalQueryUtil.delete_hdr, esCode);
		
		 bean.setIsSuccess(true);
	        bean.setMessage("Deleted Successfully");
		
		}catch (Exception e) {

			isSuccess = false;
			bean.setIsSuccess(isSuccess);
			bean.setMessage("Error in delete :" + e.getMessage());
			LOGGER.error("Error in KpiEvalBean Delete", e);

		}
		return bean;

	}
	@Override
	public KpiEvalBean edit(String esCode) throws Exception {
		// TODO Auto-generated method stub
		KpiEvalBean bean = new KpiEvalBean();
		try {

			bean = jdbcTemplate.queryForObject(KpiEvalQueryUtil.edit,
					new Object[] { esCode }, new BeanPropertyRowMapper<KpiEvalBean>(KpiEvalBean.class));

			List<KpiEvalBean> dtl = jdbcTemplate.query(KpiEvalQueryUtil.EDIT_DTL,
					new Object[] { esCode }, new BeanPropertyRowMapper<KpiEvalBean>(KpiEvalBean.class));

			bean.setKpiCatDtl(dtl);
		}catch(DataAccessException e) {
			e.printStackTrace();
			LOGGER.error("Error in getKPIList",e);
		}
		
		
		return bean;
	}
	@Override
	public List<SelectivityBean> getKpiCategoriesList() {
		// TODO Auto-generated method stub
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();

		try {
         	list = jdbcTemplate.query(KpiEvalQueryUtil.GET_DROPDOWN_KPICATEGORIES, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in KpiCategories", e);
		}

		return list;
	}


	@Override
	public KpiEvalBean view(String esCode) {
		KpiEvalBean bean = new KpiEvalBean();
		try {
			bean = jdbcTemplate.queryForObject(KpiEvalQueryUtil.edit,
					new Object[] { esCode }, new BeanPropertyRowMapper<KpiEvalBean>(KpiEvalBean.class));

			List<KpiEvalBean> listBean = jdbcTemplate.query(KpiEvalQueryUtil.EDIT_DTL,
					new Object[] { esCode }, new BeanPropertyRowMapper<KpiEvalBean>(KpiEvalBean.class));

			bean.setKpiCatDtl(listBean);

		} catch (DataAccessException e) {
			LOGGER.error("Error in Getting View Data", e);
		}
		return bean;
	}

	



}
