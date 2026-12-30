package com.feedertech.salesmktg.ratecontrol;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CustomerDtlBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.customer.CustomerMasterQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class RateControlDAOImpl implements RateControlDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(RateControlDAOImpl.class);

	@Autowired
	DataSource dataSource;
	

@Autowired
AuditLogDAO auditLogDao;

@Autowired
UserLogDAO userlogDao;

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0.0" : value;
		} catch (Exception e) {

			return "0/0";
		}

		return value;
	}
	

	public BigDecimal checkDouble(BigDecimal value) {
		try {
			value = String.valueOf(value).trim() == null || String.valueOf(value).trim().equals("null") || String.valueOf(value).trim().isEmpty() ? new BigDecimal(0.0) : value;
		} catch (Exception e) {

			return new BigDecimal(0.0) ;
		}

		return value;
	}
	@Override
	public List<RateControlBean> getRateControlValidList(int limit, int offset) throws Exception {
		ArrayList<RateControlBean> controlList = new ArrayList<RateControlBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	String query =RateControlQueryUtil.sGetRateControlValidList;
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location="";
			

			query=query+" ORDER BY RATE_CTRL_ID desc";
			//System.out.println(query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				RateControlBean bean = new RateControlBean();
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				bean.setPol((String) (row.get("pol")));
				bean.setPod((String) (row.get("pod")));
				bean.setCategory((String) (row.get("category")));
				bean.setRateControlCode((String) (row.get("rateControlCode")));

				//	List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(RateControlQueryUtil.sGetRateControlDetailList, new Object[] {  bean.getRateControlCode() });
				//	for (Map rows2 : rows1) {
						bean.setD20ceil(checkData(String.valueOf(row.get("cd20"))));
						bean.setD20floor(checkData(String.valueOf(row.get("d20"))));
						bean.setM20ceil(checkData(String.valueOf(row.get("cm20"))));
						bean.setM20floor(checkData(String.valueOf(row.get("m20"))));
						bean.setM40ceil(checkData(String.valueOf(row.get("cm40"))));
						bean.setM40floor(checkData(String.valueOf(row.get("m40"))));
						bean.setD45ceil(checkData(String.valueOf(row.get("cd45"))));
						bean.setD45floor(checkData(String.valueOf(row.get("d45"))));
						bean.setD40ceil(checkData(String.valueOf(row.get("cd40"))));
						bean.setD40floor(checkData(String.valueOf(row.get("d40"))));
						bean.setM45ceil(checkData(String.valueOf(row.get("cm45"))));
						bean.setM45floor(checkData(String.valueOf(row.get("m45"))));
					 
				//	}
				
				
				controlList.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in adding list", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return controlList;

	}

	@Override
	public List<RateControlBean> getRateControlList(int limit, int offset) throws Exception {
		ArrayList<RateControlBean> controlList = new ArrayList<RateControlBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	String query =RateControlQueryUtil.sGetRateControlList;
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean isagent=userDetails.isAgent();
			String location=userDetails.getCompanyCode();
			String portstr=userDetails.getUserPortStr(); 
			 
			if(isagent){
				query=query+" where pol in ("+portstr+") and  created_by in ('"+userId+"') ";
			}else if(!location.equalsIgnoreCase("C0001")){
				query = query + " where created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			}
			

			query=query+" ORDER BY RATE_CTRL_ID desc";
			//System.out.println(query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				RateControlBean bean = new RateControlBean();
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				bean.setPol((String) (row.get("pol")));
				bean.setPod((String) (row.get("pod")));
				bean.setCategory((String) (row.get("category")));
				bean.setRateControlCode((String) (row.get("rateControlCode")));

				//	List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(RateControlQueryUtil.sGetRateControlDetailList, new Object[] {  bean.getRateControlCode() });
				//	for (Map rows2 : rows1) {
						bean.setD20ceil(checkData(String.valueOf(row.get("cd20"))));
						bean.setD20floor(checkData(String.valueOf(row.get("d20"))));
						bean.setM20ceil(checkData(String.valueOf(row.get("cm20"))));
						bean.setM20floor(checkData(String.valueOf(row.get("m20"))));
						bean.setM40ceil(checkData(String.valueOf(row.get("cm40"))));
						bean.setM40floor(checkData(String.valueOf(row.get("m40"))));
						bean.setD45ceil(checkData(String.valueOf(row.get("cd45"))));
						bean.setD45floor(checkData(String.valueOf(row.get("d45"))));
						bean.setD40ceil(checkData(String.valueOf(row.get("cd40"))));
						bean.setD40floor(checkData(String.valueOf(row.get("d40"))));
						bean.setM45ceil(checkData(String.valueOf(row.get("cm45"))));
						bean.setM45floor(checkData(String.valueOf(row.get("m45"))));
					 
				//	}
				
				
				controlList.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in adding list", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return controlList;

	}

	@Override
	public List getContainerTypeList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<RateControlBean> containerTypeList = jdbcTemplate.query(RateControlQueryUtil.GetContainerTypeList, new BeanPropertyRowMapper<RateControlBean>(RateControlBean.class));
			System.out.println("List Size" + containerTypeList);
			return containerTypeList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public boolean addRateControl(RateControlBean objRateControlBean) throws Exception {

		boolean issucces = false;
		int value = 0, value1 = 0;
		String rateControlCodeAutoIncrement = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		
			

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();


			String fromDate = objRateControlBean.getFromdate();

			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objRateControlBean.getTodate();

			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			
			//Date date1 = formatter1.parse(toDate);
			//java.sql.Timestamp todate = new Timestamp(date1.getTime());
			if(checkData(toDate).isEmpty()){
				toDate=null;
			}

			rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(RateControlQueryUtil.getRateControlCodeAutoIncrement, String.class);
			objRateControlBean.setRateControlCode(rateControlCodeAutoIncrement);
			//int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR };
			Object[] params = new Object[] { rateControlCodeAutoIncrement, objRateControlBean.getPol(), objRateControlBean.getPod(), fromDate, toDate, createdBy,objRateControlBean.getCategory() };

			value = jdbcTemplate.update(RateControlQueryUtil.sAddRateControl, params);
			if (value != 0) {
				if (objRateControlBean.getLratecontrol().size() > 0) {
					

				
					List<RateControlBean> lrateControlBean = objRateControlBean.getLratecontrol();
					
					for (int index = 0; index < lrateControlBean.size(); index++) {
						System.out.println("lrateControlBean.get(index).getContainertypeId().toLowerCase()"+lrateControlBean.get(index).getContainertypeId().toLowerCase());
						int[] types1 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.DOUBLE };
						Object[] params1 = new Object[] { rateControlCodeAutoIncrement, lrateControlBean.get(index).getContainertypeId().toLowerCase(), checkDouble(lrateControlBean.get(index).getFloorrate()), checkDouble(lrateControlBean.get(index).getCeilrate()) };
						value1 = jdbcTemplate.update(RateControlQueryUtil.sAddRateControlDetails, params1, types1);
						if (value1 != 0) {
							issucces = true;
		
							lrateControlBean.set(index, lrateControlBean.get(index));
							lrateControlBean.get(index).setPol(objRateControlBean.getPol());
							lrateControlBean.get(index).setPod(objRateControlBean.getPod());
							lrateControlBean.get(index).setFromdate(objRateControlBean.getFromdate());
							lrateControlBean.get(index).setTodate(objRateControlBean.getTodate());
							lrateControlBean.get(index).setCategory(objRateControlBean.getCategory());
							lrateControlBean.get(index).setRateControlCode(rateControlCodeAutoIncrement);
							System.out.println("lrateControlBean.get(index).getPol()++++++++++" +lrateControlBean.get(index).getPol());
							System.out.println("lrateControlBean.get(index).getcontainertype++++++++++" +lrateControlBean.get(index).getContainertypeId());
						    UserLog userLog = userlogDao.userLogForInsert(lrateControlBean.get(index), rateControlCodeAutoIncrement, userDetails.getUserId());
						    auditLogDao.auditLogForInsert(lrateControlBean.get(index), userLog, null);	

						}
					}
				}
			}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public RateControlBean getRateControlEditList(String rateControlCode) throws Exception {

		RateControlBean objRateControlBean = new RateControlBean();
		List<RateControlBean> lRateControlList = new ArrayList<RateControlBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			List<RateControlBean> containerTypeList = jdbcTemplate.query(RateControlQueryUtil.GetContainerTypeList, new BeanPropertyRowMapper<RateControlBean>(RateControlBean.class));

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RateControlQueryUtil.sGetRateControlEditList, new Object[] { rateControlCode });

			for (Map row : rows) {
				RateControlBean bean = new RateControlBean();
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				bean.setPol((String) (row.get("pol")));
				bean.setPod((String) (row.get("pod")));
				bean.setRateControlCode((String) (row.get("rateControlCode")));
				bean.setCategory((String) (row.get("category")));

				ArrayList detailList = new ArrayList();
				for(RateControlBean rebean:containerTypeList){
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(RateControlQueryUtil.sGetRateControlDetailEditList, new Object[] { rateControlCode,rebean.getContainertypeId() });
				if(rows1.size()>0){
					for (Map rows2 : rows1) {
						RateControlBean objBean = new RateControlBean();
						objBean.setCeilrate((BigDecimal) (rows2.get("ceilrate")));
						objBean.setFloorrate((BigDecimal) (rows2.get("floorrate")));
						objBean.setContainertypeId((String) (rows2.get("containertypeId")));
						objBean.setContainertype((String) (rows2.get("containertype")));
						
						
						detailList.add(objBean);
					}
				}else{
					RateControlBean objBean = new RateControlBean();
					objBean.setCeilrate(new BigDecimal("0.0"));
					objBean.setFloorrate(new BigDecimal("0.0"));
					objBean.setContainertypeId(rebean.getContainertypeId());
					objBean.setContainertype(rebean.getContainertype());
					
					
					detailList.add(objBean);
				}
			
				}

				bean.setLratecontrol(detailList);
				lRateControlList.add(bean);
			}

			objRateControlBean.setLratecontrol(lRateControlList);
		} catch (Exception ae) {
			ae.printStackTrace();

		}

		return objRateControlBean;

	}

	@Override
	public boolean deleteRateControl(String rCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0, detailValue = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			RateControlBean oldBean = getRateControlEditList(rCode);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RateControlQueryUtil.sGetRateControlEditList, new Object[] { rCode });
			List<RateControlBean> containerTypeList = jdbcTemplate.query(RateControlQueryUtil.GetContainerTypeList, new BeanPropertyRowMapper<RateControlBean>(RateControlBean.class));
			for(RateControlBean rebean:containerTypeList){
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(RateControlQueryUtil.sGetRateControlDetailEditList, new Object[] { rCode,rebean.getContainertypeId() });
					for (Map rows2 : rows1) {
						RateControlBean objBean = new RateControlBean();
						objBean.setCeilrate((BigDecimal) (rows2.get("ceilrate")));
						objBean.setFloorrate((BigDecimal) (rows2.get("floorrate")));
						objBean.setContainertypeId((String) (rows2.get("containertypeId")));
						objBean.setContainertype((String) (rows2.get("containertype")));
						UserLog userLog = userlogDao.userLogForDelete(objBean, rCode, userDetails.getUserId());
						auditLogDao.auditLogForDelete(objBean, userLog, null);
					}
			}
			detailValue = jdbcTemplate.update(RateControlQueryUtil.sDeleteRateControlDetails, rCode);
			
			if (detailValue != 0) {
				value = jdbcTemplate.update(RateControlQueryUtil.sDeleteRateControl, rCode);
				if (value != 0) {
					issucces = true;	
					for (Map row : rows) {
						RateControlBean bean = new RateControlBean();
						bean.setFromdate((String) (row.get("fromdate")));
						bean.setTodate((String) (row.get("todate")));
						bean.setPol((String) (row.get("pol")));
						bean.setPod((String) (row.get("pod")));
						bean.setRateControlCode((String) (row.get("rateControlCode")));
						bean.setCategory((String) (row.get("category")));
						UserLog userLog1 = userlogDao.userLogForDelete(bean, rCode, userDetails.getUserId());
						auditLogDao.auditLogForDelete(bean, userLog1, null);
					}
					
				}
			}
			issucces = true;	
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public boolean updateRateControl(RateControlBean objRateControlBean) throws Exception {

		boolean issucces = false;
		int value = 0, detailValue = 0;
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<RateControlBean> containerTypeList = jdbcTemplate.query(RateControlQueryUtil.GetContainerTypeList, new BeanPropertyRowMapper<RateControlBean>(RateControlBean.class));
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RateControlQueryUtil.sGetRateControlEditList, new Object[] { objRateControlBean.getRateControlCode() });

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String modifiedBy = userDetails.getUserId();

			String fromDate = objRateControlBean.getFromdate();

			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objRateControlBean.getTodate();
			
			if(objRateControlBean.getTodate()==null || objRateControlBean.getTodate().isEmpty()){
				toDate=null;
			}

			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			//Date date1 = formatter1.parse(toDate);
			//java.sql.Timestamp todate = new Timestamp(date1.getTime());
System.out.println(fromDate+"----"+toDate);
		//	int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { objRateControlBean.getPol(), objRateControlBean.getPod(), fromDate, toDate, modifiedBy,objRateControlBean.getCategory(), objRateControlBean.getRateControlCode() };

			value = jdbcTemplate.update(RateControlQueryUtil.sUpdateRateControl, params);
			for (Map row : rows) {
				RateControlBean bean = new RateControlBean();
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				bean.setPol((String) (row.get("pol")));
				bean.setPod((String) (row.get("pod")));
				bean.setRateControlCode((String) (row.get("rateControlCode")));
				bean.setCategory((String) (row.get("category")));
				UserLog userLog = userlogDao.userLogForUpdate(bean,objRateControlBean, objRateControlBean.getRateControlCode(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(bean,objRateControlBean, userLog, null);
			}
			
			if (value != 0) {

				if (objRateControlBean.getLratecontrol().size() > 0) {
					List<RateControlBean> lrateControlBean = objRateControlBean.getLratecontrol();
					
					int index = 0;
					for (index = 0; index < lrateControlBean.size(); index++) {
						RateControlBean bean = new RateControlBean();
					try{
					
						bean = jdbcTemplate.queryForObject(RateControlQueryUtil.sGetRateControlDetailEditList, new Object[] { objRateControlBean.getRateControlCode(), lrateControlBean.get(index).getContainertype()},
								new BeanPropertyRowMapper<RateControlBean>(RateControlBean.class));
						
					}catch(Exception e){
						int[] types1 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.DOUBLE };
						Object[] params1 = new Object[] { objRateControlBean.getRateControlCode(), lrateControlBean.get(index).getContainertypeId().toLowerCase(), checkDouble(lrateControlBean.get(index).getFloorrate()), checkDouble(lrateControlBean.get(index).getCeilrate()) };
						  jdbcTemplate.update(RateControlQueryUtil.sAddRateControlDetails, params1, types1);
						
					}
						int[] types1 = new int[] { Types.DOUBLE, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR };
						Object[] params1 = new Object[] {checkDouble( lrateControlBean.get(index).getFloorrate()), checkDouble(lrateControlBean.get(index).getCeilrate()), objRateControlBean.getRateControlCode(), lrateControlBean.get(index).getContainertypeId() };

						detailValue = jdbcTemplate.update(RateControlQueryUtil.sUpdateRateControlDetails, params1, types1);

						if (detailValue != 0) {
							issucces = true;
							UserLog userLog1 = userlogDao.userLogForUpdate(bean, lrateControlBean.get(index), objRateControlBean.getRateControlCode(), userDetails.getUserId());
							auditLogDao.auditLogForUpdate(bean, lrateControlBean.get(index), userLog1, null);
							 
						}
					}
					
						
					
				}

			}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}
	
	@Override
	public boolean savePayerDetail(RateControlBean objRateControlBean,String mlocode) throws Exception {
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean issucces = false;
		
		try {
			
						 
			int updated = jdbcTemplate.update(RateControlQueryUtil.INSERT_CUSTOMER_DTL, mlocode,objRateControlBean.getPol(),objRateControlBean.getPod(),objRateControlBean.getPayerCode());
					
			 issucces = updated > 0;		
				
			
			
		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}
	
	
	@Override
	public int checkRateControl(RateControlBean ibean){
		int count=0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RateControlQueryUtil.GET_CONTAINER_DATA,new Object[]{ibean.getPol(),ibean.getPod(),ibean.getCategory()});
		 
			for (Map row : rows) {
				
				count=Integer.parseInt(String.valueOf(row.get("countdate")));
 
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return count;
	}
	@Override
	public List getPort() throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<RateControlBean> portList = jdbcTemplate.query(RateControlQueryUtil.GetPort, new BeanPropertyRowMapper<RateControlBean>(RateControlBean.class));
			return portList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}


	@Override
	public RateControlResultBean selectExtend(RateControlBean bean) {	 
		RateControlResultBean rbean=new RateControlResultBean();
		List<RateControlBean> lRateControlBean = new ArrayList<RateControlBean>();
		try { 
			String pod = CommonUtil.returnEmptyForNull(bean.getPod());
			String pol = CommonUtil.returnEmptyForNull(bean.getPol());
			String validTo = CommonUtil.returnEmptyForNull(bean.getTodate());
		 
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			String sCurrentdate = sdf.format(new Date());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId=userDetails.isAgent();
			String location = userDetails.getCompanyCode();
			String query =RateControlQueryUtil.sGetRateControlList;	
			 
			boolean isagent=userDetails.isAgent(); 
			String portstr=userDetails.getUserPortStr(); 
			 
			if(isagent){
				query=query+" where pol in ("+portstr+") and  created_by in ('"+userId+"') ";
			}else if(!location.equalsIgnoreCase("C0001")){
				query = query + " where created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			}else{
				query = query + " where 1=1";
			}
			 
			  
			if (!CommonUtil.returnEmptyForNull(pol).isEmpty()) {
				query = query + " AND POL in ('" + pol + "')";
			}

			if (!CommonUtil.returnEmptyForNull(pod).isEmpty()) {
				query = query + " AND POD in ('" + pod + "' )";
			}
		 
			if (!CommonUtil.returnEmptyForNull(validTo).isEmpty()) {
				query = query + " and TO_DT <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			} else {
				query = query + " and  TO_DT>=now()";
			}
			 
			query = query + "  order by  TO_DT desc";
//System.out.println(query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] {});
			for (Map row : rows) {
				RateControlBean obj = new RateControlBean();
				obj.setFromdate((String) (row.get("fromdate")));
				obj.setTodate((String) (row.get("todate")));
				obj.setPol((String) (row.get("pol")));
				obj.setPod((String) (row.get("pod")));
				obj.setCategory((String) (row.get("category")));
				obj.setRateControlCode((String) (row.get("rateControlCode")));
				lRateControlBean.add(obj);
			}
			rbean.setlRateControlBean(lRateControlBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;

	
	}


	@Override
	public RateControlResultBean extendRate(RateControlResultBean bean) {
		RateControlResultBean rbean=new RateControlResultBean();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try { 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String modifiedBy = userDetails.getUserId();
			List<RateControlBean> list=bean.getlRateControlBean();
			for(RateControlBean ibean:list){
				jdbcTemplate.update(RateControlQueryUtil.EXTEND_RateControl, new Object[]{ibean.getTodate(),modifiedBy,ibean.getRateControlCode()});
			}
			rbean.setSuccess(true);
			rbean.setMessage("Extend Rate Control successfully");
		} catch (Exception e) {
			e.printStackTrace();
			rbean.setSuccess(false);
			rbean.setMessage(e.getMessage());
		}
		return rbean;
	}
}
