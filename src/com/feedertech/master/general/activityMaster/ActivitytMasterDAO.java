package com.feedertech.master.general.activityMaster;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface ActivitytMasterDAO {

	public List<ActivityMasterBean> getActivityMasterList() throws CustomException;

	public boolean addActivitMasterInfo(ActivityMasterBean objActivityMasterDto) throws CustomException;

	public boolean updateActivitMasterInfo(ActivityMasterBean objActivityMasterDto) throws CustomException;

	public boolean deleteActivitMasterInfo(String objActivityMasterId) throws CustomException;

	public ActivityMasterBean getactivityMasterInfo(String objActivityMasterId) throws CustomException;

}
