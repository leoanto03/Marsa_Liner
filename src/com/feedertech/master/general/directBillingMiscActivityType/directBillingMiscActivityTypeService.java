package com.feedertech.master.general.directBillingMiscActivityType;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface directBillingMiscActivityTypeService {

	public List<directBillingMiscActivityTypeBean> getActivityMasterList() throws Exception;

	public boolean addActivitMasterInfo(directBillingMiscActivityTypeBean ObjActivityMasterDto) throws CustomException;

	public boolean updateActivitMasterInfo(directBillingMiscActivityTypeBean ObjActivityMasterDto) throws CustomException;

	public boolean deleteActivitMasterInfo(String objActivityMasterId) throws Exception;

	public directBillingMiscActivityTypeBean getactivityMasterInfo(String activityNumber) throws Exception;

}
