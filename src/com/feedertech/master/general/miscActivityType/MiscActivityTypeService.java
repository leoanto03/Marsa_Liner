package com.feedertech.master.general.miscActivityType;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface MiscActivityTypeService {

	public List<MiscActivityTypeBean> getActivityMasterList() throws Exception;

	public boolean addActivitMasterInfo(MiscActivityTypeBean ObjActivityMasterDto) throws CustomException;

	public boolean updateActivitMasterInfo(MiscActivityTypeBean ObjActivityMasterDto) throws CustomException;

	public boolean deleteActivitMasterInfo(String objActivityMasterId) throws Exception;

	public MiscActivityTypeBean getactivityMasterInfo(String activityNumber) throws Exception;

}
