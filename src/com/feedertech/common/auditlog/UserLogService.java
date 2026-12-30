package com.feedertech.common.auditlog;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserMasterBean;

public interface UserLogService {

	List<UserLog> getUserLogList(UserLog userLog) throws CustomException;
	
	List<UserLog> getUserIPLogList(UserLog userLog) throws CustomException;

	public List<UserMasterBean> getFormCodeList() throws Exception;

	public List<UserLog> getTableNameList() throws Exception;

	public UserLog userLogForInsert(Object newObject, String primaryId, String createdBy);

	public UserLog userLogForUpdate(Object oldObject, Object newObject, String primaryId, String createdBy);

	public UserLog userLogForDelete(Object oldObject, String primaryId, String createdBy);

	public UserLogResultBean getDropdownList() throws CustomException;

	public void excelExport(UserLog userLog, String filepath, String fileNme);
	
	public List<UserLog> getVslVoyUserLogList(UserLog userLog) throws CustomException ;
} 
