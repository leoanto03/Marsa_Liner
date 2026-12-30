package com.feedertech.master.containerphcrates;

import java.util.List;

public interface containerphcratesService {

	public List<containerphcratesBean> getcontainerphcratesList(int limit, int offset) throws Exception;

	public List getlocation();

	public List getcontainertype();

	public List getportisocode();

	public boolean addContainerPHCRate(List<containerphcratesBean> objcontainerphcratesBean, String userId) throws Exception;

	public containerphcratesBean editContainerPHCRate(String phc_rate_id) throws Exception;

	public boolean updateContainerPHCRate(containerphcratesBean objcontainerphcratesBean, String userId) throws Exception;

	boolean deleteContainerPHCRate(String phcrateid) throws Exception;
}
