package com.feedertech.master.general.directBillingMiscActivityType;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;

@Service
public class directBillingMiscActivityTypeServiceImpl implements directBillingMiscActivityTypeService {

	@Autowired
	directBillingMiscActivityTypeDAO objActivitytMasterDAO;

	@Override
	public List<directBillingMiscActivityTypeBean> getActivityMasterList() throws Exception {
		return objActivitytMasterDAO.getActivityMasterList();
	}

	@Override
	@Transactional
	public boolean addActivitMasterInfo(directBillingMiscActivityTypeBean ObjActivityMasterDto) throws CustomException {
		return objActivitytMasterDAO.addActivitMasterInfo(ObjActivityMasterDto);
	}

	@Override
	@Transactional
	public boolean updateActivitMasterInfo(directBillingMiscActivityTypeBean ObjActivityMasterDto) throws CustomException {
		return objActivitytMasterDAO.updateActivitMasterInfo(ObjActivityMasterDto);
	}

	@Override
	public boolean deleteActivitMasterInfo(String objActivityMasterId) throws CustomException {
		return objActivitytMasterDAO.deleteActivitMasterInfo(objActivityMasterId);
	}

	@Override
	public directBillingMiscActivityTypeBean getactivityMasterInfo(String objActivityMasterId) throws Exception {

		return objActivitytMasterDAO.getactivityMasterInfo(objActivityMasterId);
	}

}
