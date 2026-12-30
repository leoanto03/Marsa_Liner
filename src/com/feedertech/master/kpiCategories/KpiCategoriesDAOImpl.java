package com.feedertech.master.kpiCategories;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

import jxl.common.Logger;

@Repository
@Transactional
public class KpiCategoriesDAOImpl implements KpiCategoriesDAO {
	private final static Logger LOGGER = Logger.getLogger(KpiCategoriesDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<KpiCategoriesBean> getList() {
		// TODO Auto-generated method stub
		List<KpiCategoriesBean> list = new ArrayList<KpiCategoriesBean>();

		

		try {
			
			list = jdbcTemplate.query(KpiCategoriesQueryUtil.list,new BeanPropertyRowMapper<KpiCategoriesBean>(KpiCategoriesBean.class) );

		}catch(Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getKPIList",e);
		}
		
		return list;
	}

	@Override
	public KpiCategoriesBean getEdit(String id) {
		// TODO Auto-generated method stub
		KpiCategoriesBean bean = new KpiCategoriesBean();
		try {
			
			bean = jdbcTemplate.queryForObject(KpiCategoriesQueryUtil.edit,
					
					new BeanPropertyRowMapper<>(KpiCategoriesBean.class),id);

					
		}catch(DataAccessException e) {
			e.printStackTrace();
			LOGGER.error("Error in getKPIList",e);
		}
		
		
		return bean;
	}

	@Override
	public KpiCategoriesBean insert(KpiCategoriesBean bean) {
		// TODO Auto-generated method stub
		
		Boolean isSuccess = false;
		KpiCategoriesBean kpibean = new KpiCategoriesBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			int nameCount = jdbcTemplate.queryForObject(KpiCategoriesQueryUtil.CHECK_DUPLICATE_NAME, 
                    new Object[]{bean.getCatname()}, Integer.class);
if (nameCount > 0) {
	kpibean.setIsSuccess(false);
	kpibean.setMessage("KPI Name already exists!");
return kpibean;
}

int shortCount = jdbcTemplate.queryForObject(KpiCategoriesQueryUtil.CHECK_DUPLICATE_SHORTNAME, 
        new Object[]{bean.getCatshortname()}, Integer.class);
if (shortCount > 0) {
	kpibean.setIsSuccess(false);
	kpibean.setMessage("KPI Short Name already exists!");
    return kpibean;
}
						
			String catcode = jdbcTemplate.queryForObject(KpiCategoriesQueryUtil.edit_code, new Object[] {"K","K"},String.class);
			catcode = "K"+catcode;
			bean.setCatcode(catcode);
			int i = jdbcTemplate.update(KpiCategoriesQueryUtil.insert,new Object[] {
					bean.getCatcode(),
					bean.getCatname(),
					bean.getCatshortname(),
					bean.getDescription(),
					bean.getStatus(),
					userDetails.getUserId()

			});
			if(i>0) {
				isSuccess = true;
				kpibean.setIsSuccess(isSuccess);
				
			}
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setIsSuccess(isSuccess);
			
		}
		
		return kpibean;
	}
	
	@Override
	public KpiCategoriesBean update(KpiCategoriesBean bean) {
	    KpiCategoriesBean resultBean = new KpiCategoriesBean();
	    Boolean isSuccess = false;
	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    try {
	        String id = bean.getCatcode();
	        if (id == null || id.isEmpty()) {
	            resultBean.setMessage("Error: ID is missing");
	            return resultBean;
	        }

	        //  Check duplicate KPI Name (excluding current record)
	        int nameCount = jdbcTemplate.queryForObject(KpiCategoriesQueryUtil.CHECK_DUPLICATE_NAME_EXCLUDE_ID,
	                                                    new Object[]{bean.getCatname(), id}, Integer.class);
	        if (nameCount > 0) {
	            resultBean.setIsSuccess(false);
	            resultBean.setMessage("KPI Name already exists!");
	            return resultBean;
	        }

	        //  Check duplicate KPI Short Name (excluding current record)
	        int shortCount = jdbcTemplate.queryForObject(KpiCategoriesQueryUtil.CHECK_DUPLICATE_SHORTNAME_EXCLUDE_ID,
	                                                     new Object[]{bean.getCatshortname(), id}, Integer.class);
	        if (shortCount > 0) {
	            resultBean.setIsSuccess(false);
	            resultBean.setMessage("KPI Short Name already exists!");
	            return resultBean;
	        }

	        //  Proceed with update if no duplicates
	        int rows = jdbcTemplate.update(KpiCategoriesQueryUtil.update, new Object[] {
	            bean.getCatname(),
	            bean.getCatshortname(),
	            bean.getDescription(),
	            bean.getStatus(),
	            userDetails.getUserId(),
	            id
	        });

	        if (rows > 0) {
	            isSuccess = true;
	            resultBean.setIsSuccess(true);
	            resultBean.setMessage("Updated Successfully!");
	        } else {
	            resultBean.setIsSuccess(false);
	            resultBean.setMessage("Update Failed!");
	        }

	    } catch (DataAccessException e) {
	        e.printStackTrace();
	        resultBean.setIsSuccess(false);
	        resultBean.setMessage("Error during Update: " + e.getMessage());
	    }

	    return resultBean;
	}


	

	@Override
	public boolean delete(String id) {
		// TODO Auto-generated method stub
		KpiCategoriesBean bean = new KpiCategoriesBean();
		
		boolean isDeleted = false;
		boolean isSuccess = true;
 		
		try {
			
 			jdbcTemplate.update(KpiCategoriesQueryUtil.delete,id);
			isDeleted = true;
			
		}catch(Exception e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setIsSuccess(isSuccess);
			
		}
		return isDeleted;
	}
	
    


}
