package com.feedertech.master.general.directBillingMiscActivityType;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface directBillingMiscActivityTypeDAO {

	public List<directBillingMiscActivityTypeBean> getActivityMasterList() throws CustomException;

	public boolean addActivitMasterInfo(directBillingMiscActivityTypeBean objActivityMasterDto) throws CustomException;

	public boolean updateActivitMasterInfo(directBillingMiscActivityTypeBean objActivityMasterDto) throws CustomException;

	public boolean deleteActivitMasterInfo(String objActivityMasterId) throws CustomException;

	public directBillingMiscActivityTypeBean getactivityMasterInfo(String objActivityMasterId) throws CustomException;

}
