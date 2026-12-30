package com.feedertech.master.general.miscActivityType;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;

@Service
public class MiscActivityTypeServiceImpl implements MiscActivityTypeService {

	@Autowired
	MiscActivityTypeDAO objActivitytMasterDAO;

	@Override
	public List<MiscActivityTypeBean> getActivityMasterList() throws Exception {
		return objActivitytMasterDAO.getActivityMasterList();
	}

	@Override
	@Transactional
	public boolean addActivitMasterInfo(MiscActivityTypeBean ObjActivityMasterDto) throws CustomException {
		return objActivitytMasterDAO.addActivitMasterInfo(ObjActivityMasterDto);
	}

	@Override
	@Transactional
	public boolean updateActivitMasterInfo(MiscActivityTypeBean ObjActivityMasterDto) throws CustomException {
		return objActivitytMasterDAO.updateActivitMasterInfo(ObjActivityMasterDto);
	}

	@Override
	public boolean deleteActivitMasterInfo(String objActivityMasterId) throws CustomException {
		return objActivitytMasterDAO.deleteActivitMasterInfo(objActivityMasterId);
	}

	@Override
	public MiscActivityTypeBean getactivityMasterInfo(String objActivityMasterId) throws Exception {

		return objActivitytMasterDAO.getactivityMasterInfo(objActivityMasterId);
	}

}
