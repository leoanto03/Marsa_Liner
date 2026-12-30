package com.feedertech.master.containerphcrates;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface containerphcratesDAO {

	public List<containerphcratesBean> getcontainerphcratesList(int limit, int offset) throws CustomException;

	public List getlocation();

	public List getcontainertype();

	public List getportisocode();

	public boolean addContainerPHCRate(List<containerphcratesBean> objcontainerphcratesBean, String userId) throws CustomException;

	public containerphcratesBean editContainerPHCRate(String phc_rate_id) throws CustomException;

	public boolean updateContainerPHCRate(containerphcratesBean objcontainerphcratesBean, String userId) throws CustomException;

	public boolean deleteContainerPHCRate(String phcrateid) throws CustomException;

}
