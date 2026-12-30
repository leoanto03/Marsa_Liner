package com.feedertech.operations.agencyJobMaster;

import java.util.List;

public interface AgencyJobMasterService {

	public List<AgencyJobMasterBean> getAgencyJobMasterList();

	public AgencyJobMasterResultBean insertAgencyJobMaster(AgencyJobMasterBean bean);

	public AgencyJobMasterBean editAgencyJobMaster(int agencyId) throws Exception;

	public AgencyJobMasterResultBean updateAgencyJobMaster(AgencyJobMasterBean bean);

	public boolean deleteAgencyJobMaster(int agencyId) throws Exception;
	
}
