package com.feedertech.master.portform;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.sql.DataSource;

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
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;





@Repository
@Transactional

public class PortDAOImpl implements PortDAO {

	
	private final static Logger LOGGER = Logger.getLogger(PortDAOImpl.class);

	
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<PortBean> getPortformList() {

		List<PortBean> list = new ArrayList<PortBean>();

		try {
			

			list = jdbcTemplate.query(PortQueryUtil.list, new BeanPropertyRowMapper<PortBean>(PortBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getPortFormList", e);
		}

		return list;
	}
	
	@Override
	public List<PortBean> getdepotptilist() {

		List<PortBean> list = new ArrayList<PortBean>();

		try {
			

			list = jdbcTemplate.query(PortQueryUtil.DEPOT_PTI_LIST, new BeanPropertyRowMapper<PortBean>(PortBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in GET_DEPOT_PTI_LIST", e);
		}

		return list;
	}
	
	@Override
	public List<PortBean> portList(PortBean objPortBean,String formCode) {
		List<PortBean> list = new ArrayList<PortBean>();

		try {
			

			list = jdbcTemplate.query(PortQueryUtil.list, new BeanPropertyRowMapper<PortBean>(PortBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getPortFormList", e);
		}

		return list;
	}
	
	
	@Override
	public List<SelectivityBean> getDropdown() {

		List<SelectivityBean> list = new ArrayList<SelectivityBean>();

		try {
			

			list = jdbcTemplate.query(PortQueryUtil.GETlist, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getDropDown", e);
		}

		return list;
	}

	
	@Override
	public PortBean insert(PortBean portform) throws Exception {
		// TODO Auto-generated method stub
		
		Boolean isSuccess = false;
		
		PortBean portBean = new PortBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			
			String isactive="N";
			if( portform.getIsactive()) {
				isactive="Y";
			}
			Integer CheckPortUniqueIDCount = jdbcTemplate.queryForObject(PortQueryUtil.GET_PORT_DUPLICATE_COUNT, Integer.class,portform.getPortcode());

			if(CheckPortUniqueIDCount == 0) {
			int i=jdbcTemplate.update(PortQueryUtil.INSERT, portform.getPortcode().toUpperCase(), portform.getCslPortCode().toUpperCase(), portform.getPortname().toUpperCase(),
					portform.getEmail().toUpperCase(),portform.getRegion(), portform.getCountry(),
					portform.getPorttype(),portform.getPortisocode(), isactive,portform.getAgentname(),
					portform.getDepotagentname(),userDetails.getUserId(),portform.getThub(),portform.getCtrlBranch(),
					portform.getDemDet(),portform.getBlfreeDays(),portform.getDischargeDwell(),portform.getLoadDewll(),portform.getDry(),portform.getReefer(),
					portform.getCustomTransmode(),portform.getCarrierName1(),portform.getCarrierCode(),portform.getBondNo(),
					portform.getPortTransmode(),portform.getFpodPortCode(),portform.getHaulageType(),portform.getRrrBlock(),portform.getGatewayPort(),portform.getIsBoth(),portform.getNearbyhub(),portform.getCategory(),portform.getStorageCategory(),portform.getAppstorageTariff());
			 if(i>0) {
				 for(PortFreeDaysBean bean : portform.getFreeDaysData()){
					 int j=jdbcTemplate.update(PortQueryUtil.INSERT_PORT_FREE_DAYS, portform.getPortcode().toUpperCase(), bean.getFreeDays(),bean.getFromDate(),bean.getToDate() );	  
				 }
				 
				 if(portform.getPorttype().equalsIgnoreCase("ICD") || portform.getPorttype().equalsIgnoreCase("Depot") || portform.getPorttype().equalsIgnoreCase("Leasing Depot")  || portform.getPorttype().equalsIgnoreCase("Container Factory") || portform.getPorttype().equalsIgnoreCase("CFS") ) {
				 if(i> 0) {
					 Boolean active = false;
					 if(isactive.equalsIgnoreCase("Y")) {
						 active = true;
					 }
					 
					  jdbcTemplate.update(PortQueryUtil.Insert_depot, portform.getPortcode().toUpperCase(), portform.getPortname().toUpperCase(),portform.getPortisocode(), active,userDetails.getUserId(),portform.getDepotagentname() );
					
				 }
				 }
	            	UserLog userLog = userlogDao.userLogForInsert(portform, portform.getPortcode(), userDetails.getUserId()); 
	            	isSuccess = true;
	            	portBean.setIsSuccess(isSuccess);
	            }
			}
			else {
				portBean.setIsSuccess(false);
				portBean.setMessage("Location Code already Exists");

			}
	
			}catch (DataAccessException e) {
				e.printStackTrace();
				isSuccess = false;
				portBean.setIsSuccess(isSuccess);
				LOGGER.error("Error in save", e);
				portBean.setMessage("Error in save :" + e.getMessage());
			}
			return portBean;
		}
	@Override
	public PortBean update(PortBean portform) throws Exception {
Boolean isSuccess = false;
		
		PortBean portBean = new PortBean();
		PortBean oldbean = getEdit(portform.getPortcode());
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			
			String isactive="F";
			if( portform.getIsactive()) {
				isactive="Y";
			}
			
			String lmEmail="";
			if( portform.getEmail()==null || portform.getEmail().equalsIgnoreCase("null")) {
				lmEmail="";
			}else {
				lmEmail=portform.getEmail().toUpperCase();
			}
			
			
		int i=jdbcTemplate.update(PortQueryUtil.UPDATE, portform.getPortname().toUpperCase(), portform.getCslPortCode().toUpperCase(), lmEmail,portform.getRegion(),
					portform.getCountry(), portform.getPorttype(), portform.getPortisocode().toUpperCase(),
					isactive ,portform.getAgentname(),portform.getDepotagentname() ,userDetails.getUserId(),portform.getThub(),
					portform.getCtrlBranch(),portform.getDemDet(), portform.getBlfreeDays(),
					portform.getDischargeDwell(),portform.getLoadDewll(),portform.getDry(),portform.getReefer(),
					portform.getCustomTransmode(),portform.getCarrierName1(),portform.getCarrierCode(),portform.getBondNo(),
					portform.getPortTransmode(),portform.getFpodPortCode(),portform.getHaulageType(),portform.getRrrBlock(),portform.getGatewayPort(),portform.getIsBoth(),portform.getNearbyhub(),portform.getCategory(),portform.getStorageCategory(),portform.getAppstorageTariff(),
					portform.getPortcode().toUpperCase());
		
		if(i>0) {
			int j=jdbcTemplate.update(PortQueryUtil.DELETE_PORT_FREE_DAYS,   portform.getPortcode().toUpperCase() );
 			 for(PortFreeDaysBean bean : portform.getFreeDaysData()){
				 int k=jdbcTemplate.update(PortQueryUtil.INSERT_PORT_FREE_DAYS, portform.getPortcode().toUpperCase(), bean.getFreeDays(),bean.getFromDate(),bean.getToDate() );	  
			 }
 			 
         	UserLog userLog = userlogDao.userLogForUpdate(oldbean, portform, portform.getPortcode(), userDetails.getUserId());

        	isSuccess = true;
        	portBean.setIsSuccess(isSuccess);
        }
	}catch (DataAccessException e) {
		e.printStackTrace();
		isSuccess = false;
		portBean.setIsSuccess(isSuccess);
		portBean.setMessage("Error in update :" + e.getMessage());
		LOGGER.error("Error in update", e);
	}
	return portBean;
}
	
	
	
	
	
	
	
	@Override
	public boolean delete(String portcode) {
		// TODO Auto-generated method stub
		boolean isDeleted = false;
		
		PortBean oldbean = getEdit(portcode);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			int j=jdbcTemplate.update(PortQueryUtil.DELETE_PORT_FREE_DAYS,  portcode );
			jdbcTemplate.update(PortQueryUtil.voyage_port, portcode);
 			jdbcTemplate.update(PortQueryUtil.delete, portcode);
 			
			UserLog userLog = userlogDao.userLogForDelete(oldbean, portcode, userDetails.getUserId());

			isDeleted = true;
		} catch (DataAccessException e) {
			LOGGER.error("Error in delete", e);
		}

		return isDeleted;
	}

	@Override
	public PortBean getEdit(String portcode) {
		PortBean portbean =new PortBean();
		try {
			
			
			
		portbean = jdbcTemplate.queryForObject(PortQueryUtil.GET_PORTFORM,
					new Object[] { portcode },
					new BeanPropertyRowMapper<PortBean>(PortBean.class));
		List<PortFreeDaysBean> bean =jdbcTemplate.query(PortQueryUtil.port_free_days_edit,
				new Object[] { portcode },
				new BeanPropertyRowMapper<PortFreeDaysBean>(PortFreeDaysBean.class));
		portbean.setFreeDaysData(bean);
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return portbean;
	}
	

	@Override
public PortFreeDaysBean queryMasterInfo(PortBean bean, String userId) {
	Boolean isSuccess = false;

	PortFreeDaysBean Bean = new PortFreeDaysBean();

	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	String createdBy = userDetails.getUserId();

	jdbcTemplate.update(PortQueryUtil.updateLog, new Object[] { createdBy, bean.getQuerycheck() });

	try {

		if (bean.getQuerycheck().startsWith("insert")) {
			jdbcTemplate.update(bean.getQuerycheck());

		} else if (bean.getQuerycheck().startsWith("update")) {
			jdbcTemplate.update(bean.getQuerycheck());

		} else {

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(bean.getQuerycheck());

			Bean.setLgllist(rows1);
			 
		}
		Bean.setSuccess(true);

	} catch (DataAccessException e) {
		e.printStackTrace();
		isSuccess = false;
		Bean.setSuccess(isSuccess);
		Bean.setMessage("Error in Execution :" + e.getMessage());
	}
	return Bean;
}
	
	@Override
	public List<Map<String, Object>> list(PortBean portMasterBean) {
		

		PortFreeDaysBean bean = new PortFreeDaysBean();
		

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		 String userId = userDetails.getUserId();
		 List<Map<String, Object>> rows2=null;
		try {	
            rows2 = jdbcTemplate.queryForList(portMasterBean.getQuerycheck());
            int i =0;
            int j=0;
            
            for (Map<String, Object> map : rows2) {
            	i++;
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    //System.out.println(entry.getKey());
                    //System.out.println(entry.getValue());
                    j++;
                }
                
            }
            
            //System.out.println("i and j"+i+"-"+j);
	
            bean.setLgllist(rows2);
	bean.setSuccess(true);
		} catch (Exception e) {
				bean.setSuccess(false);
			bean.setMessage("Error :" + e.getMessage());
		}
		//List<Map<String, Object>> rows1 = bean.setLgllist(rows1);
		return rows2;			
	
	}

	@Override
	public PortBean insertImport(List<PortBean> portList) throws Exception {
		// TODO Auto-generated method stub
		
		Boolean isSuccess = false;

		int totalInsertCount = 0;
		int totalUpdateCount = 0;
		PortBean portBean = new PortBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
		try {
			
			
			for(PortBean portform:portList) {
			String isactive="N";
			if( portform.getIsactive()) {
				isactive="Y";
			}
			/*Integer CheckPortUniqueIDCount = jdbcTemplate.queryForObject(PortQueryUtil.CheckPortUniqueIDCount, Integer.class,portform.getPortUniqueId());

			if(CheckPortUniqueIDCount == 0) {*/
			
			
			Integer duplicateCount = jdbcTemplate.queryForObject(PortQueryUtil.CheckPortCount, Integer.class,portform.getPortcode());
			if(duplicateCount == 0)
			{
			int i=jdbcTemplate.update(PortQueryUtil.INSERT, portform.getPortcode().toUpperCase(), portform.getCslPortCode().toUpperCase(), portform.getPortname().toUpperCase(),
					portform.getEmail().toUpperCase(),portform.getRegion(), portform.getCountry(),
					portform.getPorttype(),portform.getPortisocode(), isactive,portform.getAgentname(),
					portform.getDepotagentname(),userDetails.getUserId(),portform.getThub(),portform.getCtrlBranch(),
					portform.getDemDet(),portform.getBlfreeDays(),portform.getDischargeDwell(),portform.getLoadDewll(),portform.getDry(),portform.getReefer(),portform.getStorageCategory());
//			 if(i>0) {
//				 for(PortFreeDaysBean bean : portform.getFreeDaysData()){
//					 int j=jdbcTemplate.update(PortQueryUtil.INSERT_PORT_FREE_DAYS, portform.getPortcode().toUpperCase(), bean.getFreeDays(),bean.getFromDate(),bean.getToDate() );	  
//				 }
				 
				 if(portform.getPorttype().equalsIgnoreCase("ICD") || portform.getPorttype().equalsIgnoreCase("Depot") || portform.getPorttype().equalsIgnoreCase("Leasing Depot") || portform.getPorttype().equalsIgnoreCase("Container Factory")|| portform.getPorttype().equalsIgnoreCase("CFS")) {
				 if(i> 0) {
					 Boolean active = false;
					 if(isactive.equalsIgnoreCase("Y")) {
						 active = true;
					 }
					 
					  jdbcTemplate.update(PortQueryUtil.Insert_depot, portform.getPortcode().toUpperCase(), portform.getPortname().toUpperCase(),portform.getPortisocode(), active,userDetails.getUserId(),portform.getDepotagentname() );
					
				 }
				 }
	            	UserLog userLog = userlogDao.userLogForInsert(portform, portform.getPortcode(), userDetails.getUserId()); 
	            	isSuccess = true;
	            	portBean.setIsSuccess(isSuccess);
	            	 totalInsertCount++;
	            }else {
					PortBean oldbean = getEdit(portform.getPortcode());

					int i=jdbcTemplate.update(PortQueryUtil.UPDATE, portform.getPortname().toUpperCase(), portform.getCslPortCode().toUpperCase(), portform.getEmail().toUpperCase(),portform.getRegion(),
								portform.getCountry(), portform.getPorttype(), portform.getPortisocode().toUpperCase(),
								isactive ,portform.getAgentname(),portform.getDepotagentname() ,userDetails.getUserId(),portform.getThub(),
								portform.getCtrlBranch(),portform.getDemDet(), portform.getBlfreeDays(),
								portform.getDischargeDwell(),portform.getLoadDewll(),portform.getDry(),portform.getReefer(),
								portform.getPortcode().toUpperCase()  );
					
//					if(i>0) {
//						int j=jdbcTemplate.update(PortQueryUtil.DELETE_PORT_FREE_DAYS,   portform.getPortcode().toUpperCase() );
//			 			 for(PortFreeDaysBean bean : portform.getFreeDaysData()){
//							 int k=jdbcTemplate.update(PortQueryUtil.INSERT_PORT_FREE_DAYS, portform.getPortcode().toUpperCase(), bean.getFreeDays(),bean.getFromDate(),bean.getToDate() );	  
//						 }
			 			 
			         	UserLog userLog = userlogDao.userLogForUpdate(oldbean, portform, portform.getPortcode(), userDetails.getUserId());

			        	isSuccess = true;
			        	portBean.setIsSuccess(isSuccess);
			        	totalUpdateCount++;
				}
			
			}

			portBean.setTotalImportCount(totalInsertCount);
			portBean.setTotalUpdateCount(totalUpdateCount);
			}catch (DataAccessException e) {

				portBean.setTotalImportCount(totalInsertCount);
				portBean.setTotalUpdateCount(totalUpdateCount);
				e.printStackTrace();
				isSuccess = false;
				portBean.setIsSuccess(isSuccess);
				LOGGER.error("Error in save", e);
				portBean.setMessage("Error in save :" + e.getMessage());
			}
			return portBean;
		}
	
	
	
	//Approve
	
	@Override
	public PortBean approve(PortBean portform) throws Exception {
		Boolean isSuccess = false;
		
		PortBean portBean = new PortBean();
		PortBean oldbean = getEdit(portform.getPortcode());
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			
			Integer statusCount = jdbcTemplate.queryForObject(PortQueryUtil.CHECK_DEPOTPTI_STATUS, Integer.class,portform.getPortcode());
			if(statusCount == 0)
			{
				int i=jdbcTemplate.update(PortQueryUtil.UPDATE_APPROVE, portform.getPortcode(),userDetails.getUserId());
				if(i>0) {
					UserLog userLog = userlogDao.userLogForApprovePTI(portBean, portform.getPortcode(), userDetails.getUserId());
		        	isSuccess = true;
		        	portBean.setIsSuccess(isSuccess);
		        }
			}else {
				
				int i=jdbcTemplate.update(PortQueryUtil.UPDATE_ACTIVATE, userDetails.getUserId(),portform.getPortcode() );
				if(i>0) {
					UserLog userLog = userlogDao.userLogForDeactivatePTI(portBean, portform.getPortcode(), userDetails.getUserId());
		        	isSuccess = true;
		        	portBean.setIsSuccess(isSuccess);
		        }
			}
			
		
		
		
	}catch (DataAccessException e) {
		e.printStackTrace();
		isSuccess = false;
		portBean.setIsSuccess(isSuccess);
		portBean.setMessage("Error in Approve :" + e.getMessage());
		LOGGER.error("Error in Approve", e);
	}
	return portBean;
}
	
	//De_Activate
	@Override
	public PortBean deactivate(PortBean portform) throws Exception {
		Boolean isSuccess = false;
		
		PortBean portBean = new PortBean();
		PortBean oldbean = getEdit(portform.getPortcode());
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			
			
		int i=jdbcTemplate.update(PortQueryUtil.UPDATE_DEACTIVATE,userDetails.getUserId(), portform.getPortcode() );
		
		if(i>0) {
			UserLog userLog = userlogDao.userLogForDeactivatePTI(portBean, portform.getPortcode(), userDetails.getUserId());
        	isSuccess = true;
        	portBean.setIsSuccess(isSuccess);
        }
	}catch (DataAccessException e) {
		e.printStackTrace();
		isSuccess = false;
		portBean.setIsSuccess(isSuccess);
		portBean.setMessage("Error in DEACTIVATE :" + e.getMessage());
		LOGGER.error("Error in DEACTIVATE", e);
	}
	return portBean;
}

	@Override
	public List<SelectivityBean> getCountry(String region) {
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();

		try {
			 
			list = jdbcTemplate.query(PortQueryUtil.GET_COUNTRY, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class),region);
	
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SelectivityBean> getPortcodeList() {
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();

		try {
			 
			list = jdbcTemplate.query(PortQueryUtil.get_port_list, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
	
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SelectivityBean> getPortcslDepot() {
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();

		try {
			 
			list = jdbcTemplate.query(PortQueryUtil.get_cslport_list, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
	
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
}
