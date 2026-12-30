package com.feedertech.common.auditlog;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.agencyAgreement.agencyAgreementBean;
import com.feedertech.master.agencyAgreement.agencyAgreementNVOBean;
import com.feedertech.master.mrg.MrgBean;
import com.feedertech.master.user.UserMasterBean;

public interface UserLogDAO {

	List<UserLog> getUserLogList(UserLog userLog) throws CustomException;
	
	List<UserLog> getUserIPLogList(UserLog userLog) throws CustomException;

	public List<UserMasterBean> getFormCodeList() throws Exception;
	public UserLog userLogForApprovePTI(Object newObject, String primaryId, String createdBy);

	public UserLog userLogForDeactivatePTI(Object newObject, String primaryId, String createdBy);

	public List<UserLog> getTableNameList() throws Exception;

	public UserLog userLogForInsert(Object newObject, String primaryId, String createdBy);

	public UserLog userLogForUpdate(Object oldObject, Object newObject, String primaryId, String createdBy);

	public UserLog userLogForDelete(Object oldObject, String primaryId, String createdBy);
	public UserLogResultBean getDropdownList() throws CustomException;

	public List<UserLog> generateExcelExport(String dateFrom,String dateTo, String employeeId, String formCode, String actionType);
	
	UserLog userLogForUpdateMRGCost(int k, String chargeType, String conType, Double approvedRate, MrgBean mrgBean,
			MrgBean obj, String getmrgNo, String userId,Integer mrgid);
	
	public UserLog userLogForInsertUpdateCost(Object newObject, String primaryId, String createdBy);

	UserLog agencyAgreementLogForInsert(agencyAgreementNVOBean agencyAgreementNVOBean, String agentNumber, String userId);

	UserLog agencyAgreementLogForInsert(agencyAgreementBean bean, String agentNumber, String userId);
	
	public List<UserLog> getVslVoyUserLogList(UserLog userLog)throws CustomException  ;

	
}
