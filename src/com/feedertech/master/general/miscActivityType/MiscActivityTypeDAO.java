package com.feedertech.master.general.miscActivityType;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface MiscActivityTypeDAO {

	public List<MiscActivityTypeBean> getActivityMasterList() throws CustomException;

	public boolean addActivitMasterInfo(MiscActivityTypeBean objActivityMasterDto) throws CustomException;

	public boolean updateActivitMasterInfo(MiscActivityTypeBean objActivityMasterDto) throws CustomException;

	public boolean deleteActivitMasterInfo(String objActivityMasterId) throws CustomException;

	public MiscActivityTypeBean getactivityMasterInfo(String objActivityMasterId) throws CustomException;

}
