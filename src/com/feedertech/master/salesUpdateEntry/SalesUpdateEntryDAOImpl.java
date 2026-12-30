package com.feedertech.master.salesUpdateEntry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;





@Repository
@Transactional
public class SalesUpdateEntryDAOImpl implements SalesUpdateEntryDAO{

	private final static Logger LOGGER = LoggerFactory.getLogger(SalesUpdateEntryDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	@Override
	public SalesUpdateEntryBean getTerrcode(String custCode ) {
		SalesUpdateEntryBean rbean = new SalesUpdateEntryBean();
		String territoryCode  = "";
  		try {
  		
  			try {
  				
  				territoryCode	=  jdbcTemplate.queryForObject(SalesUpdateEntryQueryUtil.GET_TERRITORY_CODE,new Object[] { custCode }, String.class);

  				
  			}catch (EmptyResultDataAccessException e) {
  				
  				territoryCode = "";
  				
 			}
           	rbean.setTerrCode(territoryCode);

               	
 			} catch (Exception e) {
			           e.printStackTrace();
		}
		return rbean;
	}
	
	
	
	@Override
	public SalesUpdateEntryResultBean insertSalesSupport(SalesUpdateEntryBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		SalesUpdateEntryResultBean resultBean = new SalesUpdateEntryResultBean();
		
		try {
			
            
			Integer hdrId = 0;
			hdrId = jdbcTemplate.queryForObject(SalesUpdateEntryQueryUtil.INSERT, new Object[] {bean.getCreatedDate(),
					bean.getCallDate(),bean.getCustomer(),bean.getCapCode(), bean.getCustExist(),bean.getTerrCode(),bean.getConctPerson(), 
					bean.getConctPhone(),bean.getConctMail(),bean.getConctLoc(),bean.getCustType(),bean.getCommodity(),bean.getOperType(),
					bean.getOperPorts(), bean.getVisitReqd(),bean.getTentVstDate(),bean.getFollowUpDate(),bean.getIsPotential(),bean.getRemarks(),
					userDetails.getUserId()}, Integer.class);
			
			/*for(FollowUpBean dtls: bean.getFollowUpDtls()) {
				jdbcTemplate.update(SalesUpdateEntryQueryUtil.INSERT_FOLLOW_UP_DTL,
						hdrId,
						dtls.getVisitedBy(), dtls.getVisitDate(), dtls.getRemarks(), userDetails.getUserId()
						);
			}*/
			
			
			 resultBean.setSuccess(true);
			
			
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage(e.getMessage());
		}
		// TODO Auto-generated method stub
		return resultBean;
	}
	
	
	@Override
	public SalesUpdateEntryResultBean edit(Integer salesSupportId) {
		// TODO Auto-generated method stub
		SalesUpdateEntryResultBean rsltBean = new SalesUpdateEntryResultBean();
		rsltBean.setSuccess(false);
		SalesUpdateEntryBean salesUpdateEntryBean = new SalesUpdateEntryBean();
		
		List<FollowUpBean> dtlList = new ArrayList<>();

		try {

			salesUpdateEntryBean = jdbcTemplate.queryForObject(SalesUpdateEntryQueryUtil.EDIT, new Object[] { salesSupportId },
					new BeanPropertyRowMapper<SalesUpdateEntryBean>(SalesUpdateEntryBean.class));
			
			dtlList = jdbcTemplate.query(SalesUpdateEntryQueryUtil.EDIT_FOLLOW_UP_DTL, new Object[] { salesSupportId },
					new BeanPropertyRowMapper<FollowUpBean>(FollowUpBean.class));
			
			salesUpdateEntryBean.setFollowUpDtls(dtlList);
			
			rsltBean.setSalesUpdateEntryBean(salesUpdateEntryBean);
			rsltBean.setSuccess(true);
		} catch (DataAccessException e) {
			// e.printStackTrace();

		}
		return rsltBean;
	}
	
	

	@Override
	public SalesUpdateEntryBean update(SalesUpdateEntryBean bean) throws Exception {
		// TODO Auto-generated method stub
		Boolean isSuccess = false;
		SalesUpdateEntryBean beanlist = new SalesUpdateEntryBean();
	       UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String deletedList = "";
			if(bean.getDeletedList() != null) {
				for(Integer row: bean.getDeletedList()) {
					deletedList += row + ",";
				}
			}
			
			// delete deleted list id's
			jdbcTemplate.update(SalesUpdateEntryQueryUtil.DELETE_FOLLOW_UP_DTL,deletedList);
			
			// update hdr
		    int hdr = jdbcTemplate.update(SalesUpdateEntryQueryUtil.UPDATE,bean.getCreatedDate(),
					bean.getCallDate(),bean.getCustomer(),bean.getCapCode(), bean.getCustExist(),bean.getTerrCode(),bean.getConctPerson(), 
					bean.getConctPhone(),bean.getConctMail(),bean.getConctLoc(),bean.getCustType(),bean.getCommodity(),bean.getOperType(),
					bean.getOperPorts(), bean.getVisitReqd(),bean.getTentVstDate(),bean.getFollowUpDate(),bean.getIsPotential(),bean.getRemarks(),userDetails.getUserId(),bean.getSalesSupportId());
		
		    // update followUpDtl
		    for(FollowUpBean dtls: bean.getFollowUpDtls()) {
		    	if(dtls.getId() == null || dtls.getId() == 0) {
		    		// add new dtl
					jdbcTemplate.update(SalesUpdateEntryQueryUtil.INSERT_FOLLOW_UP_DTL,
						bean.getSalesSupportId(),
						dtls.getVisitedBy(), dtls.getVisitDate(), dtls.getRemarks(), userDetails.getUserId()
					);
		    	} else {
		    		// update existing dtl
		    		jdbcTemplate.update(SalesUpdateEntryQueryUtil.UPDATE_FOLLOW_UP_DTL,
							dtls.getVisitedBy(), dtls.getVisitDate(), dtls.getRemarks(), userDetails.getUserId(), dtls.getId()
					);
		    	}
			}
			    
			    
				isSuccess = true;
			  beanlist.setIsSuccess(isSuccess);
		}catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			beanlist.setMessage("Error in update :" + e.getMessage());
		}	
		return beanlist;
	}
	

	

	@Override
	public SalesUpdateEntryBean view(Integer salesSupportId) throws Exception {
		SalesUpdateEntryBean bean = new SalesUpdateEntryBean();
		List<FollowUpBean> dtlList = new ArrayList<>();

		try {
			
			bean = jdbcTemplate.queryForObject(SalesUpdateEntryQueryUtil.EDIT, new Object[] { salesSupportId },
					new BeanPropertyRowMapper<SalesUpdateEntryBean>(SalesUpdateEntryBean.class));
			
			dtlList = jdbcTemplate.query(SalesUpdateEntryQueryUtil.EDIT_FOLLOW_UP_DTL, new Object[] { salesSupportId },
					new BeanPropertyRowMapper<FollowUpBean>(FollowUpBean.class));
			
			bean.setFollowUpDtls(dtlList);
			
			bean.setIsSuccess(true);

		}catch (DataAccessException e) {
			e.printStackTrace();
		}
		return bean;
	}

	
	@Override
	public List<SalesUpdateEntryBean> saleslist(SalesUpdateEntryBean bean) {
		List<SalesUpdateEntryBean> salesbean = new ArrayList<SalesUpdateEntryBean>();

		try {
			

			salesbean = jdbcTemplate.query(SalesUpdateEntryQueryUtil.SALES_UPDATE_LIST,new Object[] { bean.getFromDate(),bean.getToDate(),bean.getCustomer(),bean.getVisitdtFrom(), bean.getVisitdtTo(), bean.getCreatedBy()},
					new BeanPropertyRowMapper<SalesUpdateEntryBean>(SalesUpdateEntryBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return salesbean;
	}
	
	
	
	@Override
	public SalesUpdateEntryBean deleteSales(Integer salesSupportId) {
		SalesUpdateEntryBean agentBean =new SalesUpdateEntryBean();
		Boolean isSuccess = false;
	   try {
			
			int value = 0;
			
			value = jdbcTemplate.update(SalesUpdateEntryQueryUtil.DELETE_SALES_UPDATE, salesSupportId);
			
			isSuccess = true;
			agentBean.setIsSuccess(isSuccess);
			
		} catch (DataAccessException e) {
			e.printStackTrace();
			LOGGER.error("Error in delete", e);
		}

		return agentBean;
	}
	
	@Override
	public List<SalesUpdateEntryBean> getCustomerSales() {

		List<SalesUpdateEntryBean> customerList = new ArrayList<SalesUpdateEntryBean>();
		try {


			customerList = jdbcTemplate.query(SalesUpdateEntryQueryUtil.get_Customer1,new Object[] {},new BeanPropertyRowMapper<SalesUpdateEntryBean>(SalesUpdateEntryBean.class));
			
			return customerList;
		} catch (DataAccessException e) {
			LOGGER.error("Error in Get customerList", e);
		}
		return customerList;
	
	}
	
	@Override
	public List<SelectivityBean> getEmployeeDropDown() {

		List<SelectivityBean> employeeList = new ArrayList<SelectivityBean>();
		try {
			
			employeeList = jdbcTemplate.query(SalesUpdateEntryQueryUtil.GET_EMPLOYEE_DROPDOWN,new Object[] {},new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			
		} catch (DataAccessException e) {
			LOGGER.error("Error in Get customerList", e);
		}
		return employeeList;
	
	}
}
