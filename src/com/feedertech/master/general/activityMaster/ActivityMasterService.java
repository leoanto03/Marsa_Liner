package com.feedertech.master.general.activityMaster;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface ActivityMasterService {

	public List<ActivityMasterBean> getActivityMasterList() throws Exception;

	public boolean addActivitMasterInfo(ActivityMasterBean ObjActivityMasterDto) throws CustomException;

	public boolean updateActivitMasterInfo(ActivityMasterBean ObjActivityMasterDto) throws CustomException;

	public boolean deleteActivitMasterInfo(String objActivityMasterId) throws Exception;

	public ActivityMasterBean getactivityMasterInfo(String activityNumber) throws Exception;

}
