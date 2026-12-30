package com.feedertech.common.auditlog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.sql.DataSource;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.agencyAgreement.agencyAgreementBean;
import com.feedertech.master.agencyAgreement.agencyAgreementNVOBean;
import com.feedertech.master.mrg.MrgBean;
import com.feedertech.master.user.UserMasterBean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Repository
public class UserLogDAOImpl implements UserLogDAO {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(UserLogDAO.class);


	//private final static Logger LOGGER = LoggerFactory.getLogger(UserLogDAO.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Resource
	private DataSource dataSource;
	
	@Override
	public List<UserLog> getUserLogList(UserLog userLog) throws CustomException {
		// TODO Auto-generated method stub
		List<UserLog> userLogList = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			userLogList = jdbcTemplate.query(UserLogQueryUtil.getUserLogList(userLog.getDateFrom(), userLog.getDateTo(), userLog.getEmployeeId(), userLog.getFormCode(),userLog.getActionType()), new BeanPropertyRowMapper<>(UserLog.class));
			return userLogList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAuditLogList", e);
			throw new CustomException("");
		}
	}

	@Override
	public UserLog userLogForApprovePTI(Object newObject, String primaryId, String createdBy) {
		UserLog userLog = null;
		try {
			userLog = UserLogUtil.userLogForApprovePTI(newObject, primaryId, createdBy);
			userLog = insertUserLog(userLog);
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in userLogDescForApprovePTI", e);
		}
		return userLog;
	}
	
	
	@SuppressWarnings("deprecation")
	private UserLog insertUserLogMRG(UserLog userLog) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
 		
		try {
			if (userLog.getLogDescription() != null && !userLog.getLogDescription().isEmpty()) {
 				
				int i =	jdbcTemplate.update(UserLogQueryUtil.INSERT_USER_LOG_MRG, userLog.getEmployeeId(),userLog.getPrimaryDataId(),userLog.getFormCode(),
						userLog.getTableName(),userLog.getActionType(),userLog.getLogDescription(),userLog.getIpAddres(),userLog.getMrgId(),userLog.getSurcharge());
			
				//System.out.println("User Log  MRG Inserted..");

			}

 		} catch (Exception e) {
			e.printStackTrace();
		}
		return userLog;
	}
	
	
	@Override
	public UserLog userLogForInsertUpdateCost(Object newObject, String primaryId, String createdBy) {
		UserLog userLog = null;
		try {
			userLog = UserLogUtil.userLogForInsertUpdateCost(newObject, primaryId, createdBy);
			userLog = insertUserLog(userLog);
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in userLogForInsert", e);
		}
		return userLog;
	}
	
	@Override
	public UserLog userLogForUpdateMRGCost(int k, String chargeType, String conType, Double approvedRate,
			MrgBean oldObject, MrgBean newObject, String primaryId, String createdBy, Integer mrgId) {
		UserLog userLog = null;
		try {
			userLog = UserLogUtil.userLogDescForUpdateCost(k,chargeType, conType,approvedRate, oldObject, newObject, primaryId, createdBy,mrgId);
			userLog = insertUserLogMRG(userLog);
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in userLogForUpdate", e);
		}
		return userLog;
	}

public Query addCriteria(UserLog userLog, Query query){


	/*if (StringUtils.isNotBlank(userLog.getFormCode())) {
		query.addCriteria(Criteria.where("formCode").is(userLog.getFormCode()));
	}
	if (StringUtils.isNotBlank(userLog.getEmployeeId())) {
		query.addCriteria(Criteria.where("employeeId").is(userLog.getEmployeeId()));
	}

	if (StringUtils.isNotBlank(userLog.getTableName())) {
		query.addCriteria(Criteria.where("tableName").is(userLog.getTableName()));
	}
	
	if (StringUtils.isNotBlank(userLog.getActionType())) {
		query.addCriteria(Criteria.where("actionType").is(userLog.getActionType()));
	}
	
	query.with(new Sort(Sort.Direction.DESC, "_id"));*/

	return query;

}
//	@SuppressWarnings("unchecked")
//	@Override
//	public List<String> getFormCodeList() throws Exception {
//		List<String> formCodeList = new ArrayList<String>();
//		/*try {
//
//			formCodeList = mongoTemplate.getCollection("user_log").distinct("formCode");
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}*/
//		return formCodeList;
//	}

	@SuppressWarnings("unchecked")
	@Override
	public List<UserLog> getTableNameList() throws Exception {
		List<UserLog> tableNameList = new ArrayList<>();
		/*try {

			tableNameList = mongoTemplate.getCollection("user_log").distinct("tableName");

		} catch (Exception e) {
			e.printStackTrace();
		}*/
		return tableNameList;
	}

	private UserLog insertUserLog(UserLog userLog) {
		Integer userLogId = 0;
		Map<String, Object> userLogMap = new HashMap<>();
		userLogMap.put("employeeId", userLog.getEmployeeId());
		userLogMap.put("formCode", userLog.getFormCode());
		userLogMap.put("actionType", userLog.getActionType());
		userLogMap.put("primaryDataId", userLog.getPrimaryDataId());
		userLogMap.put("tableName", userLog.getTableName());
		userLogMap.put("logDesc", userLog.getLogDescription());
		userLogMap.put("userip", userLog.getIpAddres());
		userLogMap.put("userjson", userLog.getIpAddres());

		try {
			 ObjectMapper objectMapper = new ObjectMapper();
		        String requestJson = objectMapper.writeValueAsString(userLog);

		        userLogMap.put("requestJson", requestJson);
			int i= namedParameterJdbcTemplate.update(UserLogQueryUtil.INSERT_USER_LOG, userLogMap);
		   if(i>0)
		   {
			  // System.out.println("sfsdfsfs");
			   }
			//userLog.setUserLogId(userLogId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return userLog;
	}

	@Override
	public UserLog userLogForInsert(Object newObject, String primaryId, String createdBy) {
		UserLog userLog = null;
		try {
			userLog = UserLogUtil.userLogDescForInsert(newObject, primaryId, createdBy);
			userLog = insertUserLog(userLog);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in userLogForInsert", e);
		}
		return userLog;
	}

	@Override
	public UserLog userLogForUpdate(Object oldObject, Object newObject, String primaryId, String createdBy) {
		UserLog userLog = null;
		try {
			userLog = UserLogUtil.userLogDescForUpdate(oldObject, newObject, primaryId, createdBy);
			userLog = insertUserLog(userLog);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in userLogForUpdate", e);
		}
		return userLog;
	}

	@Override
	public UserLog userLogForDelete(Object oldObject, String primaryId, String createdBy) {
		UserLog userLog = null;
		try {
			userLog = UserLogUtil.userLogDescForDelete(oldObject, primaryId, createdBy);
			userLog = insertUserLog(userLog);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in userLogForDelete", e);
		}
		return userLog;
	}
	

	//User IP Log 

@Override
public List<UserLog> getUserIPLogList(UserLog userLog) throws CustomException{
	List<UserLog> getUserIPLogList = new ArrayList<>();
	//String wherCondition="";
	/*try {
		if (!CommonExcelUtils.checkEmptyString(userLog.getDateFrom()).equals("")) {
			if (wherCondition.isEmpty()) {
				wherCondition = " where ";
			} else {
				wherCondition = " and ";
			}
			wherCondition = wherCondition + "CREATED_DT::date >= to_date('"+ userLog.getDateFrom() + "','DD/MM/YYYY')";
		}
		if (!CommonExcelUtils.checkEmptyString(userLog.getDateTo()).equals("")) {
			if (wherCondition.isEmpty()) {
				wherCondition = " where ";
			} else {
				wherCondition = wherCondition +" and ";
			}
			wherCondition = wherCondition + "CREATED_DT::date <= to_date('" + userLog.getDateTo() + "','DD/MM/YYYY')";
		}
		if (!CommonExcelUtils.checkEmptyString(userLog.getEmployeeId()).equals("")) {
			if (wherCondition.isEmpty()) {
				wherCondition = " where ";
			} else {
				wherCondition = wherCondition + " and ";
			}
			wherCondition = wherCondition + "USER_ID ='"+userLog.getEmployeeId()+"'";
		}

		if (!CommonExcelUtils.checkEmptyString(userLog.getActionType()).equals("")) {
			if (wherCondition.isEmpty()) {
				wherCondition = " where ";
			} else {
				wherCondition = wherCondition +" and ";
			}
			wherCondition = wherCondition + "ACTION ='"+userLog.getActionType().toUpperCase()+"'";
		}
		System.out.println(wherCondition);
		getUserIPLogList = jdbcTemplate.query(UserLogQueryUtil.SELECT_UserIPLog(wherCondition), new BeanPropertyRowMapper<UserLog>(UserLog.class));
		return getUserIPLogList;

	} catch (DataAccessException e) {
		//LOGGER.error("Error in getUserIPLogList", e);
		throw new CustomException(ErrorMessage.ERROR_LIST);
	}*/
	return getUserIPLogList;
 }


@Override
public List<UserMasterBean> getFormCodeList() throws Exception {
	List<UserMasterBean> formCodeList = new ArrayList<>();
	UserLog user = new UserLog();
	List<SelectivityBean> onkk = new ArrayList<>();
//	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

	try {
		formCodeList = jdbcTemplate.query(UserLogQueryUtil.SELECT_USER_LOG_FORM_CODE, new BeanPropertyRowMapper<>(UserMasterBean.class));
		
		 
	} catch (Exception e) {
		e.printStackTrace();
	}
	return formCodeList;
}

@Override
public UserLogResultBean getDropdownList() throws CustomException {
	UserLogResultBean resultBean = new UserLogResultBean();
	
	List<UserLog> formCodeList = new ArrayList<>();
	List<UserLog> employeeList = new ArrayList<>();
	
	try {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		
		formCodeList = jdbcTemplate.query(UserLogQueryUtil.SELECT_USER_LOG_FORM_CODE, new BeanPropertyRowMapper<>(UserLog.class));	
		employeeList = jdbcTemplate.query(UserLogQueryUtil.SELECT_EMPLOYEE_LIST1, new BeanPropertyRowMapper<>(UserLog.class));	
		
		resultBean.setFormCodeList(formCodeList);
		resultBean.setEmployeeList(employeeList);
	}
	catch(DataAccessException e) {
		e.printStackTrace();
	}
	return resultBean;
}

@Override
public List<UserLog> generateExcelExport(String dateFrom,String dateTo, String employeeId, String formCode, String actionType) {
	List<UserLog> miscList = new ArrayList<>();
	try{
		
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String whereCondition = "";
		String whereCondition1 = "";

		/*if(dateFrom != null && !dateFrom.isEmpty() && dateTo != null && !dateTo.isEmpty()){
			
			whereCondition = "created_dt between to_date('" + dateFrom + "','dd/mm/yyyy') and to_date('" + dateTo + "','dd/mm/yyyy')" ;
		
		}
		if(employeeId != null && !employeeId.isEmpty()){
			
			whereCondition1 = " cust_code = '" + employeeId + "' ";
		}
		String orderBy = "order by reference_no, container_no, created_dt ";*/
		
		//miscList = jdbcTemplate.query(UserLogQueryUtil.EXCEL_LIST(userLog.getEmployeeId(), userLog.getFormCode(),userLog.getPrimaryDataId(),new BeanPropertyRowMapper<> (UserLog.class));
		System.out.println("UserLog Start time ==============>"+CommonExcelUtils.getCurrentTimeStamp());
		miscList = jdbcTemplate.query(UserLogQueryUtil.EXCEL_LIST(employeeId, formCode,actionType, dateFrom, dateTo),new BeanPropertyRowMapper<> (UserLog.class));
		System.out.println("UserLog End time ==============>"+CommonExcelUtils.getCurrentTimeStamp());
		//userLogList = jdbcTemplate.query(UserLogQueryUtil.getUserLogList(userLog.getEmployeeId(), userLog.getFormCode(),userLog.getPrimaryDataId()/*userLog.getTableName(),userLog.getActionType(),userLog.getLogDescription(),userLog.getUserIpAddress()*/), new BeanPropertyRowMapper<>(UserLog.class));


		
		

	}catch (Exception e){
		e.printStackTrace();
	}
	return miscList;
}

@Override
public UserLog userLogForDeactivatePTI(Object newObject, String primaryId, String createdBy) {
	UserLog userLog = null;
	try {
		userLog = UserLogUtil.userLogForDeactivatePTI(newObject, primaryId, createdBy);
		userLog = insertUserLog(userLog);
	} catch (Exception e) {
		e.printStackTrace();
		LOGGER.error("Error in userLogDescForDeactivatePTI", e);
	}
	return userLog;
}

//@Override
//public UserLog agencyAgreementLogForInsert(agencyAgreementNVOBean agencyAgreementNVOBean, String agentNumber,
//		String userId) {
//	// TODO Auto-generated method stub
//	return null;
//}
//
//@Override
//public UserLog agencyAgreementLogForInsert(agencyAgreementBean bean, String agentNumber, String userId) {
//	// TODO Auto-generated method stub
//	return null;
//}

@Override
public UserLog agencyAgreementLogForInsert(agencyAgreementBean bean, String agentNumber, String userId) {
    UserLog userLog = null;
    try {
        // ்
        userLog = UserLogUtil.userLogDescForInsert(bean, agentNumber, userId);
        
        //்
        userLog = insertUserLog(userLog);
    } catch (Exception e) {
        e.printStackTrace();
        LOGGER.error("Error in agencyAgreementLogForInsert (Standard Bean)", e);
    }
    return userLog;
}

@Override
public UserLog agencyAgreementLogForInsert(agencyAgreementNVOBean agencyAgreementNVOBean, String agentNumber, String userId) {
    UserLog userLog = null;
    try {
        // 
        userLog = UserLogUtil.userLogDescForInsert(agencyAgreementNVOBean, agentNumber, userId);
        
        //்
        userLog = insertUserLog(userLog);
    } catch (Exception e) {
        e.printStackTrace();
        LOGGER.error("Error in agencyAgreementLogForInsert (NVO Bean)", e);
    }
    return userLog;
}
 
 
@Override
public List<UserLog> getVslVoyUserLogList(UserLog userLog) throws CustomException  {
	List<UserLog> userLogList = new ArrayList<>(); 
    try {
        // Generates the targeted 14 table sequence tracking string template
        String sql = UserLogUtil.getVslVoyUserLogList(userLog.getVesselCode(), userLog.getVoyageId());
        System.out.print(sql);
        
        userLogList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(UserLog.class));
        return userLogList;
    } catch (DataAccessException e) {
        e.printStackTrace();
        throw new CustomException("");
    }
}
	
}
