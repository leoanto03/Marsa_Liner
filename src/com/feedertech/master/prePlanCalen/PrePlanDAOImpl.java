package com.feedertech.master.prePlanCalen;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.salescall.SalesCallDAOImpl;
import com.feedertech.master.salescall.SalesCallQueryUtil;
import com.feedertech.master.salescallreport.SalesCallReportsQueryUtil;
import com.feedertech.master.user.UserDetail;



@Repository
@Transactional
public class PrePlanDAOImpl implements PrePlanDAO{
	
	private final static Logger LOGGER = LoggerFactory.getLogger(PrePlanDAOImpl.class);
	
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public PrePlanResultBean insertPrePlan(PrePlanBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		SalesCallDAOImpl salescallObj = new SalesCallDAOImpl();
		PrePlanResultBean resultBean = new PrePlanResultBean();
		try {

           String localNo="";
           int saleshdrId;
           Integer callnumber;
           int k=0;
			
			localNo=jdbcTemplate.queryForObject(PrePlanQueryUtil.local_no, String.class);
	
			String calCode  = jdbcTemplate.queryForObject(PrePlanQueryUtil.INSERT_HDR, new Object[] {localNo,
					bean.getRegion(),bean.getCountry(), bean.getTerritoryCode(),bean.getYear(),bean.getMonth(), 
					bean.getLocation(),bean.getType()
					,userDetails.getUserId()}, String.class);
			
			     bean.setCalCode(calCode);
			
			 
			 
			for (int j=0;j<bean.getSalescalenDtl().size(); j++) {
				
				String customerCode="";
				String customerName="";
				
				if ( bean.getSalescalenDtl().get(j).getCustomerName().contains("-")) {
					String array1[] =  bean.getSalescalenDtl().get(j).getCustomerName().split("-");
					customerCode = array1[0];
					customerName = array1[1];
				} 
				else {
					customerName=bean.getSalescalenDtl().get(j).getCustomerName();
				}
				
				//post plan entry
				String autoSaleshdrId = jdbcTemplate.queryForObject(SalesCallQueryUtil.get_sales_id_auto,String.class);
				
		       int i = jdbcTemplate.update(PrePlanQueryUtil.INSERT_DTL,
		    		   calCode,bean.getSalescalenDtl().get(j).getMeetDate(),customerCode,
		    		   customerName,bean.getSalescalenDtl().get(j).getCustomerType(),bean.getSalescalenDtl().get(j).getActivity(),bean.getSalescalenDtl().get(j).getLocationDtl(),bean.getSalescalenDtl().get(j).getObjective(),
		    		   bean.getSalescalenDtl().get(j).getMode(),bean.getSalescalenDtl().get(j).getAppointment(),bean.getSalescalenDtl().get(j).getPlanTimeSlot(),bean.getSalescalenDtl().get(j).getWeek(),autoSaleshdrId);
				
		     				
				callnumber = jdbcTemplate.queryForObject(PrePlanQueryUtil.getcallnumber,Integer.class);

				
				// Sales person
				 
				Integer count= jdbcTemplate.queryForObject(SalesCallReportsQueryUtil.get_sales_person_count, new Object[] {bean.getTerritoryCode()},Integer.class);
				
				String salesPerson="";
				if(count==1) {
				salesPerson= jdbcTemplate.queryForObject(SalesCallReportsQueryUtil.get_sales_person, new Object[] {bean.getTerritoryCode()},String.class);
				}
		
				k = jdbcTemplate.update(SalesCallQueryUtil.INSERT_HDR,callnumber,customerName,"", bean.getSalescalenDtl().get(j).getMeetDate(), salesPerson,"",bean.getSalescalenDtl().get(j).getMode(),"","",bean.getSalescalenDtl().get(j).getActivity(),autoSaleshdrId,userDetails.getUserId(),true,"");
				saleshdrId = jdbcTemplate.queryForObject(SalesCallQueryUtil.getsalescallhdr_id,
						new Object[] { autoSaleshdrId },(Integer.class));
				
				
				 jdbcTemplate.update(SalesCallQueryUtil.INSERT_DTL1,bean.getSalescalenDtl().get(j).getObjective(),null,"",
							"","",""
							,"","",autoSaleshdrId,saleshdrId,"","","");
				 
				 jdbcTemplate.update(SalesCallQueryUtil.INSERT_DTL2,"","","",
							"",null,autoSaleshdrId,saleshdrId, "");	

					
					/*if(sales.getObjdetailList().get(itern).salescallObjDate!=null) {
						jdbcTemplate.update(SalesCallQueryUtil.INSERT_SALES_CALENDAR,sales.customer,sales.modeOfContact,sales.getObjdetailList().get(itern).salescallObjDate,autoSaleshdrId,userDetails.getUserId());
					}
					if(sales.getObjdetailList().get(itern).nextCallDate!=null) {
						jdbcTemplate.update(SalesCallQueryUtil.INSERT_SALES_CALENDAR,sales.customer,sales.modeOfContact,sales.getObjdetailList().get(itern).nextCallDate,autoSaleshdrId,userDetails.getUserId());

					}*/
				
			    
	}
			if (k>0) {
				resultBean.setSuccess(true);
			}else {
				resultBean.setSuccess(false);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage(e.getMessage());
		}
		// TODO Auto-generated method stub
		return resultBean;
	}
	
	@Override
	public PrePlanResultBean getList(PrePlanBean bean) {
		PrePlanResultBean resultbean = new PrePlanResultBean();
		List<PrePlanDetailBean> list = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			
				
				
				if(bean.getPropertyCode()!=null && bean.getPropertyCode()!="" && bean.getPropertyCode().equalsIgnoreCase("AC")) {
					
					list = jdbcTemplate.query(PrePlanQueryUtil.LIST_FOR_AGENT_LOC(bean.getRegion(),bean.getCountry(),bean.getLocation(),bean.getMonth(),bean.getYear(),bean.getWeek(),bean.getType(), bean.getUserId()),
							new BeanPropertyRowMapper<PrePlanDetailBean>(PrePlanDetailBean.class));
				}
				
				else if(bean.getPropertyCode()!=null && bean.getPropertyCode()!="" && bean.getPropertyCode().equalsIgnoreCase("CC")) {
					
					list = jdbcTemplate.query(PrePlanQueryUtil.LIST_FOR_COUNTRY(bean.getUserId(), bean.getRegion(),bean.getCountry(),bean.getLocation(),bean.getMonth(),bean.getYear(),bean.getWeek(),bean.getType(),bean.getProTerritoryCode()),
							new BeanPropertyRowMapper<PrePlanDetailBean>(PrePlanDetailBean.class));
				}
                else if(bean.getPropertyCode()!=null && bean.getPropertyCode()!="" && bean.getPropertyCode().equalsIgnoreCase("RC")) {
					
					list = jdbcTemplate.query(PrePlanQueryUtil.LIST_FOR_REGION(bean.getUserId(), bean.getRegion(),bean.getCountry(),bean.getLocation(),bean.getMonth(),bean.getYear(),bean.getWeek(),bean.getType(),bean.getProTerritoryCode()),
							new BeanPropertyRowMapper<PrePlanDetailBean>(PrePlanDetailBean.class));
				}
				else {
					list = jdbcTemplate.query(PrePlanQueryUtil.LIST(bean.getRegion(),bean.getCountry(),bean.getLocation(),bean.getMonth(),bean.getYear(),bean.getWeek(),bean.getType(),bean.getProTerritoryCode(), userDetails.getUserId()),
							new BeanPropertyRowMapper<PrePlanDetailBean>(PrePlanDetailBean.class));
				}
				
				resultbean.setList(list);


		} catch (Exception e) {
			e.printStackTrace();
		}

		// TODO Auto-generated method stub
		return resultbean;
	}
	
	@Override
	public PrePlanResultBean edit(String calCode, Integer prePlanId) {
		// TODO Auto-generated method stub
		PrePlanResultBean rsltBean = new PrePlanResultBean();
		rsltBean.setSuccess(false);
		PrePlanBean bean = new PrePlanBean();

		try {

			bean = jdbcTemplate.queryForObject(PrePlanQueryUtil.EDIT_HDR, new Object[] { calCode },
					new BeanPropertyRowMapper<PrePlanBean>(PrePlanBean.class));
			
			List<PrePlanDetailBean> dtllistBean = jdbcTemplate.query(PrePlanQueryUtil.EDIT_DTL,
					new Object[] { calCode,prePlanId }, new BeanPropertyRowMapper<PrePlanDetailBean>(PrePlanDetailBean.class));

			rsltBean.setPrePlanBean(bean);
			rsltBean.setSalescalenDtl(dtllistBean);
			rsltBean.setSuccess(true);
		} catch (DataAccessException e) {
			// e.printStackTrace();

		}
		return rsltBean;
	}
	
	
	@Override
	public List getCustomer() throws Exception {
		List lPrePlanBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PrePlanQueryUtil.sCustomerDropDown);

			for (Map row : rows) {
				PrePlanDetailBean bean = new PrePlanDetailBean();
				bean.setCustomer((String) row.get("customer"));
				bean.setCustomerName((String) row.get("customerName"));
				lPrePlanBean.add(bean);
			}
			

		} catch (DataAccessException e) {
			LOGGER.error("Error in getPort", e);
		}
		return lPrePlanBean;
	}
	
	@Override
	public List getCustomerTerr(String terrCode) throws Exception {
		List lPrePlanBean = new ArrayList();
		try {
			String query = "";
			if(terrCode!=null && !terrCode.isEmpty()) {
				//query = "select cust_code customer,concat(cust_code,'-' ,cust_name ) customerName from CUSTOMER_MASTER where terr_code='"+terrCode+"' and active = true";

				query = "select cust_code customer,concat(cust_code,'-' ,cust_name ) customerName from CUSTOMER_MASTER";
			} else {
				//query = "select cust_code customer,concat(cust_code,'-' ,cust_name ) customerName from CUSTOMER_MASTER where active = true";
				query = "select cust_code customer,concat(cust_code,'-' ,cust_name ) customerName from CUSTOMER_MASTER";

			}
		 
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				PrePlanDetailBean bean = new PrePlanDetailBean();
				bean.setCustomer((String) row.get("customer"));
				bean.setCustomerName((String) row.get("customerName"));
				lPrePlanBean.add(bean);
				
			}
			

		} catch (DataAccessException e) {
			LOGGER.error("Error in getPort", e);
		}
		return lPrePlanBean;
	}
}
