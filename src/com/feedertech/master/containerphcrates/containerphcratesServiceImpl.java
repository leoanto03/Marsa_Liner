package com.feedertech.master.containerphcrates;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class containerphcratesServiceImpl implements containerphcratesService {

	@Autowired
	containerphcratesDAO objcontainerphcratesDAO;

	@Override
	public List getlocation() {
		// TODO Auto-generated method stub
		return objcontainerphcratesDAO.getlocation();
	}

	@Override
	public List getcontainertype() {
		// TODO Auto-generated method stub
		return objcontainerphcratesDAO.getcontainertype();
	}

	@Override
	public List getportisocode() {
		// TODO Auto-generated method stub
		return objcontainerphcratesDAO.getportisocode();
	}

	@Override
	public List<containerphcratesBean> getcontainerphcratesList(int limit, int offset) throws Exception {

		return objcontainerphcratesDAO.getcontainerphcratesList(limit, offset);
	}

	@Override
	public boolean addContainerPHCRate(List<containerphcratesBean> objcontainerphcratesBean, String userId) throws Exception {

		return objcontainerphcratesDAO.addContainerPHCRate(objcontainerphcratesBean, userId);
	}

	@Override
	public containerphcratesBean editContainerPHCRate(String phc_rate_id) throws Exception {
		// TODO Auto-generated method stub
		return objcontainerphcratesDAO.editContainerPHCRate(phc_rate_id);
	}

	@Override
	public boolean updateContainerPHCRate(containerphcratesBean objcontainerphcratesBean, String userId) throws Exception {

		return objcontainerphcratesDAO.updateContainerPHCRate(objcontainerphcratesBean, userId);

	}

	@Override
	public boolean deleteContainerPHCRate(String phcrateid) throws Exception {
		// TODO Auto-generated method stub
		return objcontainerphcratesDAO.deleteContainerPHCRate(phcrateid);
	}

}
