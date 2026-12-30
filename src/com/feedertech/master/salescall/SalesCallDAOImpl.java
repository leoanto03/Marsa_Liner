package com.feedertech.master.salescall;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.mrg.MrgBean;
import com.feedertech.master.mrg.MrgQueryutil;
import com.feedertech.master.user.UserDetail;


@Repository
@Transactional
public class SalesCallDAOImpl implements SalesCallDAO {
	private final static Logger LOGGER = Logger.getLogger(SalesCallDAOImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	

	@Override
	public List<SalesCallBean> getSalesCallList(SalesCallBean bean) {

		List<SalesCallBean> list = new ArrayList<SalesCallBean>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String executivename = "";
		String wherCond = "";
		try {
			
			/*if(bean.getRegion()!=null && !bean.getRegion().isEmpty()) {
				wherCond +=" and t.region='"+bean.getRegion()+"' ";
			}
			if(bean.getCountry()!=null && !bean.getCountry().isEmpty()) {
				wherCond +=" and t.country='"+bean.getCountry()+"' ";
			}
			if(bean.getLocation()!=null && !bean.getLocation().isEmpty()) {
				wherCond +=" and t.cal_location='"+bean.getLocation()+"' ";
			}
			if(bean.getYear()!=null && !bean.getYear().isEmpty()) {
				wherCond +=" and t.year='"+bean.getYear()+"' ";
			}
			if(bean.getMonth()!=null && !bean.getMonth().isEmpty()) {
				wherCond +=" and t.month='"+bean.getMonth()+"' ";
			} 
			if(bean.getWeek()!=null && !bean.getWeek().isEmpty()) {
				wherCond +=" and t.week in (SELECT * FROM regexp_split_to_table('"+bean.getWeek()+"', ','))";
			}
			

			if(bean.getRegion()!=null && !bean.getRegion().isEmpty()) {
				wherCond +=" and t.region='"+bean.getRegion()+"' ";
			}
			if(bean.getCountry()!=null && !bean.getCountry().isEmpty()) {
				wherCond +=" and t.country='"+bean.getCountry()+"' ";
			}
			if(bean.getLocation()!=null && !bean.getLocation().isEmpty()) {
				wherCond +=" and t.cal_location='"+bean.getLocation()+"' ";
			}
			if(bean.getYear()!=null && !bean.getYear().isEmpty()) {
				wherCond +=" and t.year='"+bean.getYear()+"' ";
			}
			if(bean.getMonth()!=null && !bean.getMonth().isEmpty()) {
				wherCond +=" and t.month='"+bean.getMonth()+"' ";
			} 
			if(bean.getWeek()!=null && !bean.getWeek().isEmpty()) {
				wherCond +=" and t.week in (SELECT * FROM regexp_split_to_table('"+bean.getWeek()+"', ','))";
			}*/
			
			
			if(bean.getTerritoryCode() == null || bean.getTerritoryCode().equalsIgnoreCase("")) {
				bean.setTerritoryCode("");
			}
			
			if(bean.getMonth() == null || bean.getMonth().equalsIgnoreCase("")) {
				bean.setMonth("");
			}
			
			
			if(bean.getProperCode().equalsIgnoreCase("AC")) {
				list = jdbcTemplate.query(SalesCallQueryUtil.list_for_agent_loc,
						new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class),bean.getRegion(),bean.getCountry(),bean.getLocation(),bean.getTerritoryCode(),bean.getYear(),bean.getMonth(),bean.getWeek(),userDetails.getUserId());

			}
			
			else if(bean.getProperCode().equalsIgnoreCase("CC")) {
				
				list = jdbcTemplate.query(SalesCallQueryUtil.post_call_list_for_CC,
						new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class),bean.getRegion(),bean.getCountry(),bean.getLocation(),bean.getTerritoryCode(),bean.getYear(),bean.getMonth(),bean.getWeek(),userDetails.getUserId());


			}
			else if(bean.getProperCode().equalsIgnoreCase("RC")) {
				
				list = jdbcTemplate.query(SalesCallQueryUtil.post_call_list_for_RC,
						new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class),bean.getRegion(),bean.getCountry(),bean.getLocation(),bean.getTerritoryCode(),bean.getYear(),bean.getMonth(),bean.getWeek(),userDetails.getUserId());

			}
			else {
				list = jdbcTemplate.query(SalesCallQueryUtil.post_call_list,
						new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class),bean.getRegion(),bean.getCountry(),bean.getLocation(),bean.getTerritoryCode(),bean.getYear(),bean.getMonth(),bean.getWeek());
			}
			/*for(int i=0;i<list.size();i++) {
				executivename = jdbcTemplate.queryForObject(SalesCallQueryUtil.getexecutivename,
						new Object[] { list.get(i).getExecutive()},String.class);
				list.get(i).setExecutive(executivename);
			}*/
			
		} catch (Exception e) {
			LOGGER.error("Error in getSalesCallList", e);
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public Integer getCallNumber() {
		int callnumber=0;
		try {
			
			callnumber = jdbcTemplate.queryForObject(SalesCallQueryUtil.getcallnumber,Integer.class);
			
		} catch (Exception e) {
			LOGGER.error("Error in getCallNumber", e);
			e.printStackTrace();
		}

		return callnumber;
	}

	@Override
	public SalesCallResultBean insert(SalesCallResultBean sales) throws Exception {
		Boolean isSuccess = false;
		String autoSaleshdrId = "";
		// TODO Auto-generated method stub
		
		int saleshdrId;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
	
			autoSaleshdrId = jdbcTemplate.queryForObject(SalesCallQueryUtil.get_sales_id_auto,String.class);
			sales.setSalescallAutoId(autoSaleshdrId);
			int i = jdbcTemplate.update(SalesCallQueryUtil.INSERT_HDR,sales.callNumber,sales.customer,sales.personMet, sales.visitDate,
					sales.executive,sales.typeOfCall,sales.modeOfContact,sales.designation,sales.getEmailId(),sales.getCustomerType(),autoSaleshdrId,userDetails.getUserId(),sales.getPrePlanUpdate(), sales.getPhoneNo());
			saleshdrId = jdbcTemplate.queryForObject(SalesCallQueryUtil.getsalescallhdr_id,
					new Object[] { autoSaleshdrId },(Integer.class));
			
			
			for (int itern=0;itern<sales.getObjdetailList().size();itern++) {
				
				if(sales.getObjdetailList().get(itern).nextCallDate == null ||  sales.getObjdetailList().get(itern).nextCallDate.isEmpty() ) {
					
					sales.getObjdetailList().get(itern).nextCallDate =null;
				}
				
				jdbcTemplate.update(SalesCallQueryUtil.INSERT_DTL1,sales.getObjdetailList().get(itern).objective,sales.getObjdetailList().get(itern).salescallObjDate,sales.getObjdetailList().get(itern).nextCallDate,
						sales.getObjdetailList().get(itern).status,sales.getObjdetailList().get(itern).objRemarks,sales.getObjdetailList().get(itern).commodity
						,sales.getObjdetailList().get(itern).conditions,sales.getObjdetailList().get(itern).support,sales.getObjdetailList().get(itern).notSupport,autoSaleshdrId,saleshdrId, sales.getObjdetailList().get(itern).objdiscussionUpd,sales.getObjdetailList().get(itern).cargoType);
				
				if(sales.getObjdetailList().get(itern).salescallObjDate!=null) {
					jdbcTemplate.update(SalesCallQueryUtil.INSERT_SALES_CALENDAR,sales.customer,sales.modeOfContact,sales.getObjdetailList().get(itern).salescallObjDate,autoSaleshdrId,userDetails.getUserId());
				}
				if(sales.getObjdetailList().get(itern).nextCallDate!=null) {
					jdbcTemplate.update(SalesCallQueryUtil.INSERT_SALES_CALENDAR,sales.customer,sales.modeOfContact,sales.getObjdetailList().get(itern).nextCallDate,autoSaleshdrId,userDetails.getUserId());

				}
			}
			for (int itern=0;itern<sales.getExpctddetailList().size();itern++) {
				
				if(sales.getExpctddetailList().get(itern).expectedOn == null) {
					sales.getExpctddetailList().get(itern).expectedOn =null;
				}
				
				jdbcTemplate.update(SalesCallQueryUtil.INSERT_DTL2,sales.getExpctddetailList().get(itern).pol,sales.getExpctddetailList().get(itern).pod,sales.getExpctddetailList().get(itern).containerType,
						sales.getExpctddetailList().get(itern).boxes,sales.getExpctddetailList().get(itern).expectedOn,autoSaleshdrId,saleshdrId, sales.getExpctddetailList().get(itern).cargoType);
			}
			if(i>0) {
				isSuccess = true;
				sales.setIsSuccess(isSuccess);
				 UserLog userLog = userlogDao.userLogForInsert(sales, autoSaleshdrId, userDetails.getUserId());
				 auditLogDao.auditLogForInsert(sales, userLog, null);
			}
		}catch (DataAccessException e) {
			LOGGER.error("Error in insert", e);
			e.printStackTrace();
			isSuccess = false;
			sales.setIsSuccess(isSuccess);
			sales.setMessage("Error in save :" + e.getMessage());
		}
		return sales;
	}

	@Override
	public SalesCallBean getSalesCallEdit(String salescallAutoId) {
		// TODO Auto-generated method stub
		SalesCallBean salesbean =new SalesCallBean();
		SalesCallBean salesbean2 =new SalesCallBean();
		
		try {
			List<SalesCallBean> dtl1listBean = new ArrayList<SalesCallBean>();
			List<SalesCallBean> dtl2listBean = new ArrayList<SalesCallBean>();
			
			
				salesbean = jdbcTemplate.queryForObject(SalesCallQueryUtil.EDIT_HDR,
						new Object[] { salescallAutoId },
						new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class));
				
				 int count = jdbcTemplate.queryForObject(SalesCallQueryUtil.GET_FROM_SALES_COUNT,
						new Object[] { salesbean.getCustomer() },(Integer.class));
					
				 if(count>0) {
				salesbean2 = jdbcTemplate.queryForObject(SalesCallQueryUtil.GET_FROM_SALES,
						new Object[] { salesbean.getCustomer() },
						new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class));
				
				salesbean.setPersonMet(salesbean2.getPersonMet());
				salesbean.setPhoneNo(salesbean2.getPhoneNo());
				salesbean.setDesignation(salesbean2.getDesignation());
				salesbean.setEmailId(salesbean2.getEmailId());
				 }

			int dl1 = jdbcTemplate.queryForObject(SalesCallQueryUtil.EDIT_DTL1_Count,new Object[]
					{salescallAutoId},(Integer.class));
		
			if(dl1>0) {
				 dtl1listBean = jdbcTemplate.query(SalesCallQueryUtil.EDIT_DTL1,new Object[]
						{salesbean.salescallAutoId},new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class));
			}
			
			int dl2 = jdbcTemplate.queryForObject(SalesCallQueryUtil.EDIT_DTL2_Count ,new Object[]
					{salescallAutoId},(Integer.class));
		
			if(dl2>0) {
				
				 dtl2listBean = jdbcTemplate.query(SalesCallQueryUtil.EDIT_DTL2,new Object[]
						{salesbean.salescallAutoId},new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class));
				
			}
				salesbean.setObjdetailList(dtl1listBean);
				salesbean.setExpctddetailList(dtl2listBean);
				
		}catch (DataAccessException e) {
			LOGGER.error("Error in getSalesCallEdit", e);
			e.printStackTrace();
		}
		return salesbean;
	}

	@Override
	public SalesCallResultBean update(SalesCallResultBean sales) throws Exception {
		// TODO Auto-generated method stub
		Boolean isSuccess = false;
		int saleshdrId;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			SalesCallBean oldbean = getSalesCallEdit(sales.getSalescallAutoId()); 
			
			int i=jdbcTemplate.update(SalesCallQueryUtil.UPDATE_HDR,sales.callNumber,sales.customer,sales.personMet,sales.visitDate, sales.executive,
					sales.typeOfCall,sales.modeOfContact,sales.designation,sales.getEmailId(),sales.getCustomerType(),userDetails.getUserId(),sales.phoneNo,sales.salescallAutoId);
			saleshdrId = sales.salescallHdrId;
			if(i>0) {
				int dlt1 = jdbcTemplate.update(SalesCallQueryUtil.delete_dtl_obj,sales.salescallAutoId);
				int caldlt1 = jdbcTemplate.update(SalesCallQueryUtil.delete_dtl_Cal,sales.salescallAutoId);
				if (dlt1>0) {
					for (int itern=0;itern<sales.getObjdetailList().size();itern++) {
						
						if(sales.getObjdetailList().get(itern).nextCallDate == null || sales.getObjdetailList().get(itern).nextCallDate.isEmpty()) {
							
							sales.getObjdetailList().get(itern).nextCallDate =null;
						}
						
						jdbcTemplate.update(SalesCallQueryUtil.INSERT_DTL1,sales.getObjdetailList().get(itern).objective,sales.getObjdetailList().get(itern).nextCallDate,
								sales.getObjdetailList().get(itern).status,sales.getObjdetailList().get(itern).objRemarks,sales.getObjdetailList().get(itern).commodity
								,sales.getObjdetailList().get(itern).conditions,sales.getObjdetailList().get(itern).support,sales.getObjdetailList().get(itern).notSupport,
								sales.salescallAutoId,saleshdrId, sales.getObjdetailList().get(itern).objdiscussionUpd,sales.getObjdetailList().get(itern).cargoType,sales.getObjdetailList().get(itern).assignto);
						
						if(sales.getObjdetailList().get(itern).salescallObjDate!=null) {
							jdbcTemplate.update(SalesCallQueryUtil.UPDATE_SALES_CALENDAR,sales.customer,sales.modeOfContact,sales.getObjdetailList().get(itern).salescallObjDate,sales.salescallAutoId,userDetails.getUserId());
						}
						if(sales.getObjdetailList().get(itern).nextCallDate!=null) {
							jdbcTemplate.update(SalesCallQueryUtil.UPDATE_SALES_CALENDAR,sales.customer,sales.modeOfContact,sales.getObjdetailList().get(itern).nextCallDate,sales.salescallAutoId,userDetails.getUserId());

						}	
						
						
					}
				}
				int dlt2 = jdbcTemplate.update(SalesCallQueryUtil.delete_dtl_expc,sales.salescallAutoId);
				if (dlt2>0) {
					for (int itern=0;itern<sales.getExpctddetailList().size();itern++) {
						
						if(sales.getExpctddetailList().get(itern).expectedOn == null) {
							sales.getExpctddetailList().get(itern).expectedOn =null;
						}
						
						jdbcTemplate.update(SalesCallQueryUtil.INSERT_DTL2,sales.getExpctddetailList().get(itern).pol,sales.getExpctddetailList().get(itern).pod,sales.getExpctddetailList().get(itern).containerType,
								sales.getExpctddetailList().get(itern).boxes,sales.getExpctddetailList().get(itern).expectedOn,sales.salescallAutoId,saleshdrId, sales.getExpctddetailList().get(itern).cargoType);	

					}
				}
			}
			if(i>0) {
				isSuccess = true;
				sales.setIsSuccess(isSuccess);
	        	UserLog userLog = userlogDao.userLogForUpdate(oldbean, sales, sales.getSalescallAutoId(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldbean, sales, userLog, null);
	        };
		}catch (DataAccessException e) {
			LOGGER.error("Error in update", e);
			e.printStackTrace();
			isSuccess = false;
			sales.setIsSuccess(isSuccess);
			sales.setMessage("Error in Update :" + e.getMessage());
		}
		return sales;
	}

	@Override
	public SalesCallBean delete(String salescallAutoId){
		// TODO Auto-generated method stub
		SalesCallBean salesbean =new SalesCallBean();
		 
		Boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			SalesCallBean oldbean = getSalesCallEdit(salescallAutoId); 
			jdbcTemplate.update(SalesCallQueryUtil.delete_dtl_Cal,salescallAutoId);
			jdbcTemplate.update(SalesCallQueryUtil.delete_dtl_obj, salescallAutoId);
			jdbcTemplate.update(SalesCallQueryUtil.delete_dtl_expc, salescallAutoId);
			int k = jdbcTemplate.update(SalesCallQueryUtil.delete_hdr,salescallAutoId);
			if(k>0) {
				isSuccess = true;
				salesbean.setIsSuccess(isSuccess);
	        	UserLog userLog = userlogDao.userLogForDelete(oldbean, salescallAutoId, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldbean, userLog, null);
	        };
			isSuccess = true;
			salesbean.setIsSuccess(isSuccess);
		} catch (DataAccessException e) {
			LOGGER.error("Error in delete", e);
			e.printStackTrace();
			isSuccess = false;
			salesbean.setIsSuccess(isSuccess);
			salesbean.setMessage("Error in Delete :" + e.getMessage());					
		}
		return salesbean;
	}

	@Override
	public List<SalesCallBean> getexecutive() {
		List <SalesCallBean> alexecutive = new ArrayList();
		SalesCallBean ddbean = null;
		try {

			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesCallQueryUtil.getexecutive);

			for (Map<String, Object> row : rows) {
				ddbean = new SalesCallBean();
				ddbean.setId(row.get("id").toString());
				ddbean.setText(row.get("text").toString());
				alexecutive.add(ddbean);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getexecutive", e);
		}
		return alexecutive;
	}
	
	@Override
	public List<SalesCallBean> getpol() {
		List <SalesCallBean> alpol = new ArrayList();
		SalesCallBean ddbean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		try {
			String paymentCountry = "";
			List<Map<String, Object>> rows = null;
			if(userDetails.getIsVendor().equalsIgnoreCase("Y")){
//				rows = jdbcTemplate.queryForList(SalesCallQueryUtil.get_Port_By_Agent(userDetails.getUserPortStr()),
//						new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
				paymentCountry = jdbcTemplate.queryForObject(SalesCallQueryUtil.get_Port_By_Agent, new Object[] { userDetails.getUserPortStr() }, String.class);
				//System.out.println(paymentCountry);
				rows = jdbcTemplate.queryForList(SalesCallQueryUtil.get_Port_By_Agent,(userDetails.getUserPortStr()));

			} else{ 
				rows = jdbcTemplate.queryForList(SalesCallQueryUtil.getPortList);
			}

			for (Map<String, Object> row : rows) {
				ddbean = new SalesCallBean();
				ddbean.setId(row.get("id").toString());
				ddbean.setText(row.get("text").toString());
				alpol.add(ddbean);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getpol", e);
		}
		return alpol;
	}
	
	@Override
	public List<SalesCallBean> getpod() {
		List <SalesCallBean> alpod = new ArrayList();
		SalesCallBean ddbean = null;
		try {

			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesCallQueryUtil.getPortList);

			for (Map<String, Object> row : rows) {
				ddbean = new SalesCallBean();
				ddbean.setId(row.get("id").toString());
				ddbean.setText(row.get("text").toString());
				alpod.add(ddbean);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getpod", e);
		}
		return alpod;
	}
	
	@Override
	public List<SalesCallBean> getcontainer() {
		List <SalesCallBean> alpod = new ArrayList();
		SalesCallBean ddbean = null;
		try {

			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesCallQueryUtil.getContainertype);

			for (Map<String, Object> row : rows) {
				ddbean = new SalesCallBean();
				ddbean.setId(row.get("id").toString());
				ddbean.setText(row.get("text").toString());
				alpod.add(ddbean);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getcontainer", e);
		}
		return alpod;
	}
	
	@Override
	public List<SalesCallBean> getcustomer() {
		List <SalesCallBean> alpod = new ArrayList();
		SalesCallBean ddbean = null;
		try {

			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesCallQueryUtil.getcustomer);

			for (Map<String, Object> row : rows) {
				ddbean = new SalesCallBean();
				ddbean.setId(row.get("id").toString());
				ddbean.setText(row.get("text").toString());
				alpod.add(ddbean);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getcontainer", e);
		}
		return alpod;
	}
	
	@Override
	public List<SalesCallBean> getsalesPlanEntryCustomer() {
		List <SalesCallBean> alpod = new ArrayList();
		SalesCallBean ddbean = null;
		try {

			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesCallQueryUtil.getsalesPlanEntryCustomer);

			for (Map<String, Object> row : rows) {
				ddbean = new SalesCallBean();
				ddbean.setId(row.get("id").toString());
				ddbean.setText(row.get("text").toString());
				alpod.add(ddbean);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getcontainer", e);
		}
		return alpod;
	}
	
	
	@Override
	public SalesCallResultBean SendMail(SalesCallBean bean) {
		
		SalesCallResultBean resultBean=new SalesCallResultBean();
		//SalesCallBean SalesBeanHdr = new SalesCallBean();
		MrgBean MrgBean = new MrgBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean success=false;
		try {
			
			Email email1 = new Email();
			StringBuffer st = new StringBuffer();
			StringBuffer sb = new StringBuffer();
			
			/*SalesBeanHdr = jdbcTemplate.queryForObject(SalesCallQueryUtil.EDIT_HDR,
					new Object[] { bean.getSalescallAutoId() },
					new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class));*/
			
			if(!bean.getEmailId().isEmpty() && bean.getEmailId()!=null) {
				
			/*List<SalesCallBean> dtl2listBean = jdbcTemplate.query(SalesCallQueryUtil.EDIT_DTL2,new Object[]
						{bean.getSalescallAutoId()},new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class));	*/
			
			String customerMailId  =  bean.getEmailId();	
				
			List<SalesCallBean> dtl2listBean = bean.getExpctddetailList();
			String logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";

			if(!dtl2listBean.isEmpty()) {
				
			for(SalesCallBean ratebean :dtl2listBean) {
				
			int count = jdbcTemplate.queryForObject(SalesCallQueryUtil.MRGCount,new Object[] { ratebean.getPol(),ratebean.getPod() },int.class);	
				
			

			if(count!=0) {
				
				
			MrgBean = jdbcTemplate.queryForObject(SalesCallQueryUtil.VIEW_HDR_NEW,
						new Object[] { ratebean.getPol(),ratebean.getPod()},
						new BeanPropertyRowMapper<MrgBean>(MrgBean.class));	
				
		
			
			st.append("<html><body>");
			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='left' ><FONT face=Verdana size=2 color='BLACK'><b>"
					+ "</b></FONT></td></tr><br>"
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "MRG No-" +MrgBean.getmrgNo()+ "</b></FONT></td></tr></TABLE><br> ");

			// HEADER ...................................
			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
					+ "<TR style='background-color: #bad1f7;'>"
					/*+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Sales Call Number</b></font></TD>"*/
			+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Customer Name</b></font></TD>"
			+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Person Met	</b></font></TD>"
			
		);

			
			sb.append("<html><body>");


				st.append("<TR>"
						/*+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
						+ bean.getCallNumber() + "</font></TD>"*/
								+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
						+ bean.getCustomer()+ "</font></TD>"
						+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
						
						+ bean.getPersonMet() + "</font></TD>"
					   );


			st.append("</table><br>");
			
			
			
			//////////////   ............................ detail1 ...................................
			
			st.append("<b> Freight Charges </b> <br>");
			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
					+ "<TR style='background-color: #bad1f7;'>"
					+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Charge Type</b></font></TD>"
					+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
			+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
			+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Container Type</b></font></TD>"
			+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Rate</b></font></TD>"
			+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Currency</b></font></TD>"
		);

			
			sb.append("<html><body>");

			boolean flag = false;
			boolean flagSin = false;
			String checkHub = "";
			List<MrgBean> lMrgBean = new ArrayList<>();

			lMrgBean =  jdbcTemplate.query(SalesCallQueryUtil.VIEW_DTL_NEW,
					new Object[] { MrgBean.getmrgNo(),ratebean.getContainerType() },
					new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
	
	if(!lMrgBean.isEmpty())	{	
	for(MrgBean ratebeanDtl :lMrgBean) {
				st.append("<TR><TD align='center'  height='22'> <FONT face=Verdana size=2>"
						+ ratebeanDtl.getChargeType() + "</font></TD>"
								+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
								+ ratebean.getPol()+ "</font></TD>"
						+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
								+ ratebean.getPod()+ "</font></TD>"
								+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
						+ ratebeanDtl.getConType()+ "</font></TD>"
						+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
						+ ratebeanDtl.getQuotedRate()+ "</font></TD>"
								+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
						+ ratebeanDtl.getCurrencyName() + "</font></TD>"
								/*+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
						+ ratebean.getApprovedRate() + "</font></TD>"*/);
			
	}
	
	st.append("</table><br>");
	
    //////////////............................ detail2 ...................................
	
	st.append("<b> Local Charges (" + ratebean.getPol() + ") </b> <br>");

	st.append(
			"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
					+ "<TR style='background-color: #bad1f7;'>"
					+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Charge Type</b></font></TD>"
					+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Container Type</b></font></TD>"
					+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Rate </b></font></TD>"
					+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Currency</b></font></TD>"
	);

	List<MrgBean> lMrgBeanorigin = new ArrayList<>();

	lMrgBeanorigin = jdbcTemplate.query(MrgQueryutil.VIEW_DTL_NEW_ORIGIN_MAIL, new Object[] { MrgBean.getmrgNo() },
			new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
	
	for (MrgBean bean1 : lMrgBeanorigin) {

		if (bean1.getCurrencyName() == null) {
			bean1.setCurrencyName("USD");
		}

		st.append("<TR><TD align='center'  height='22'> <FONT face=Verdana size=2>" + bean1.getChargeType()
				+ "</font></TD>" + "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
				+ bean1.getConType() + "</font></TD>"
				+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>" + bean1.getQuotedRate()
				+ "</font></TD>" + "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
				+ bean1.getCurrencyName() + "</font></TD>"
		);

	}
	st.append("</table><br>");
	
	
   //////////////............................ detail3 ...................................
	
	
	st.append("<b>  Local Charges (" + ratebean.getPod() + ")  </b> <br>");

	st.append(
			"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
					+ "<TR style='background-color: #bad1f7;'>"
					+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Charge Type</b></font></TD>"
					+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Container Type</b></font></TD>"
					+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Rate </b></font></TD>"
					+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Currency</b></font></TD>"
	);

    List<MrgBean> lMrgBeanDest = new ArrayList<>();

	lMrgBeanDest = jdbcTemplate.query(MrgQueryutil.VIEW_DTL_NEW_DESTINATION_MAIL,
			new Object[] { MrgBean.getmrgNo() }, new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
	
	for (MrgBean bean2 : lMrgBeanDest) {

		if (bean2.getCurrencyName() == null) {
			bean2.setCurrencyName("USD");
		}

		st.append("<TR><TD align='center'  height='22'> <FONT face=Verdana size=2>" + bean2.getChargeType()
				+ "</font></TD>" + "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
				+ bean2.getConType() + "</font></TD>"
				+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>" + bean2.getQuotedRate()
				+ "</font></TD>" + "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
				+ bean2.getCurrencyName() + "</font></TD>"
		);

	}
	st.append("</table><br>");
	

			}else {
				resultBean.setSuccess(false);
				resultBean.setMessage(ratebean.getContainerType() + "- Container Type is Not Matched with MRG data");	
				return resultBean;
			}
	
			}else {
				resultBean.setSuccess(false);
				resultBean.setMessage(""+ratebean.getPol()+" -Pol, "+ratebean.getPod()+" -Pod is Not Matched with MRG data");	
				return resultBean;
			}
	
			
			}
			st.append(
					"<br><b> </b><br><b> BAF surcharge as per MGO / VLSFO will be applicable on all direct / through / CYFO /FICY shipments sailing basis monthly advisory. swifly</b></body></html>");
			st.append("<br><b> </b><br><b> Rates are subject to space availability</b></body></html>");
			st.append("<br><b> </b><br><b> Rates quoted are in USD</b></body></html>");
			st.append(
					"<br><b> </b><br><b> Rate Validity : 3 Days from the date of customer's acceptance. If there is no acceptance from customer within 3 days from offfer or bookings placed witin 15 days of offer, rates may differ.</b></body></html>");
			st.append(
					"<br><b> </b><br><b> HAZ Shipments are subject to obtaining VO's approval from POL to POT and POT to POD</b></body></html>");
			st.append("<br><b> </b><br><b> OOG surcharge : 100% on slot kills - Direct Service</b></body></html>");
			st.append(
					"<br><b> </b><br><b> Flexi Subject to OPS approval on brand and cargo. Rates to be offered at the time of booking - Direct Service</b></body></html>");

			st.append("<br><br><b>By, </b><br><b> Pricing team, swifly</b><br><img style='width:86px;height:33px;' src=" + logoImage + "></body></html>");
			email1.setSubject("MRG");
			
		
			String assignedEamilId = customerMailId;

			String toIds = assignedEamilId;
			String bccmail = userDetails.getEmail();
			
			String[] bcc = { "sgopes@gmail.com", "support@paragondynamics.in" };
		
			String[] cc = {bccmail};
			String[] to = separtormailIds(toIds);
			email1.setFromEmailAddress("appsupport@marsaocean.com");
			email1.setCcEmailAddress(cc);
			email1.setToEmailAddress(to);
			email1.setBccEmailAddress(bcc);
			email1.setBodyHtml(st.toString());
			
			//MailUtility.sendMail(email1, "");
			
			String result =MailUtility.multiSmtpTDR(email1, "");
			 if(result.equalsIgnoreCase("")) {

					 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "MRG",userDetails.getUserId(),"Success",String.join(",", email1.getFromEmailAddress()),String.join(",",email1.getToEmailAddress()),String.join(",",email1.getCcEmailAddress()),String.join(",",email1.getBccEmailAddress()),email1.getSubject(),email1.getBodyHtml(),"");

			 }else {
				 
				 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "MRG", userDetails.getUserId(),"Failed",String.join(",", email1.getFromEmailAddress()),String.join(",",email1.getToEmailAddress()),String.join(",",email1.getCcEmailAddress()),String.join(",",email1.getBccEmailAddress()),email1.getSubject(),email1.getBodyHtml(),result);
			 }
			
			success=true;
			resultBean.setSuccess(success);
			resultBean.setMessage("Mail Sent successfully to " + toIds + "");
			
			}else {
				resultBean.setSuccess(false);
				resultBean.setMessage("Pol,Pod,ContainerType is empty");	
			}
			
			}else {
				resultBean.setSuccess(false);
				resultBean.setMessage("Email Id is empty");	
			}
		}catch(Exception e) {
			resultBean.setSuccess(false);
			resultBean.setMessage(e.getMessage());
		}
		return resultBean;
}

public static String[] separtormailIds(String toAdd) throws Exception {

String[] str = toAdd.split(",");
return str;
}	


      @Override
      public List getAssignToList(String Location) throws Exception {
	  List lPrePlanBean = new ArrayList();
	  try {
		  String query = "";
		   if(Location!=null && !Location.isEmpty()) {
			 query = "select territory_code as id,concat(territory_code,'-',emp_name) as text from territory t left join employee_master em  on em.emp_id=t.territory_person where location like '%"+Location+"%'";
		   } else {
			 query = "select territory_code as id,concat(territory_code,'-',emp_name) as text from territory t left join employee_master em  on em.emp_id=t.territory_person";
		   }
	 
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

		for (Map row : rows) {
			SalesCallBean bean = new SalesCallBean();
			bean.setId((String) row.get("id"));
			bean.setText((String) row.get("text"));
		    lPrePlanBean.add(bean);
			
		}
		

	} catch (DataAccessException e) {
		LOGGER.error("Error in getPort", e);
	}
	return lPrePlanBean;
}
      
      @Override
  	public List<SalesCallBean> getSalesCallListMob(SalesCallBean bean) {

  		List<SalesCallBean> list = new ArrayList<SalesCallBean>();

  		String executivename = "";
  		String wherCond = "";
  		try {
  		
  			
  			
  			if(bean.getTerritoryCode() == null || bean.getTerritoryCode().equalsIgnoreCase("")) {
  				bean.setTerritoryCode("");
  			}
  			
  			if(bean.getMonth() == null || bean.getMonth().equalsIgnoreCase("")) {
  				bean.setMonth("");
  			}
  			
  			
  			if(bean.getProperCode().equalsIgnoreCase("AC")) {
  				list = jdbcTemplate.query(SalesCallQueryUtil.list_for_agent_loc,
  						new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class),bean.getRegion(),bean.getCountry(),bean.getLocation(),bean.getTerritoryCode(),bean.getYear(),bean.getMonth(),bean.getWeek(),bean.getUserId());

  			}
  			
  			else if(bean.getProperCode().equalsIgnoreCase("CC")) {
  				
  				list = jdbcTemplate.query(SalesCallQueryUtil.post_call_list_for_CC,
  						new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class),bean.getRegion(),bean.getCountry(),bean.getLocation(),bean.getTerritoryCode(),bean.getYear(),bean.getMonth(),bean.getWeek(),bean.getUserId());


  			}
  			else if(bean.getProperCode().equalsIgnoreCase("RC")) {
  				
  				list = jdbcTemplate.query(SalesCallQueryUtil.post_call_list_for_RC,
  						new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class),bean.getRegion(),bean.getCountry(),bean.getLocation(),bean.getTerritoryCode(),bean.getYear(),bean.getMonth(),bean.getWeek(),bean.getUserId());

  			}
  			else {
  				list = jdbcTemplate.query(SalesCallQueryUtil.post_call_list,
  						new BeanPropertyRowMapper<SalesCallBean>(SalesCallBean.class),bean.getRegion(),bean.getCountry(),bean.getLocation(),bean.getTerritoryCode(),bean.getYear(),bean.getMonth(),bean.getWeek());
  			}
  			
  			
  		} catch (Exception e) {
  			LOGGER.error("Error in getSalesCallList", e);
  			e.printStackTrace();
  		}

  		return list;
  	}

	
}
