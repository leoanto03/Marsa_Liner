package com.feedertech.operations.agencyJobMaster;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AgencyJobMasterServiceImpl implements AgencyJobMasterService {

	@Autowired
	AgencyJobMasterDAO agencyJobMasterDAO;

	@Override
	public List<AgencyJobMasterBean> getAgencyJobMasterList() {
		return agencyJobMasterDAO.getAgencyJobMasterList();
	}

	@Override
	public AgencyJobMasterResultBean insertAgencyJobMaster(AgencyJobMasterBean bean) {
		return agencyJobMasterDAO.insertAgencyJobMaster(bean);
	}

	@Override
	public AgencyJobMasterBean editAgencyJobMaster(int empId) throws Exception {
		return agencyJobMasterDAO.editAgencyJobMaster(empId);
	}

	@Override
	public AgencyJobMasterResultBean updateAgencyJobMaster(AgencyJobMasterBean bean) {
		return agencyJobMasterDAO.updateAgencyJobMaster(bean);
	}

	@Override
	@Transactional
	public boolean deleteAgencyJobMaster(int agencyId) throws Exception {
		// TODO Auto-generated method stub
		return agencyJobMasterDAO.deleteAgencyJobMaster(agencyId);
	}
	
}