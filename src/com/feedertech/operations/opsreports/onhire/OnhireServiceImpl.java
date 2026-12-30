package com.feedertech.operations.opsreports.onhire;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;

@Service
public class OnhireServiceImpl implements OnHireService {

	@Autowired
	OnHireDao onHireDao;

	@Override
	public List<SelectivityBean> getVesselList() throws Exception {
		// TODO Auto-generated method stub
		return onHireDao.getVesselList();
	}

	@Override
	public List<SelectivityBean> getVoyageList(String vesslCode) throws Exception {
		// TODO Auto-generated method stub
		return onHireDao.getVoyageList(vesslCode);
	}

	@Override
	public boolean deleteOnHire(String hireId) throws Exception {
		// TODO Auto-generated method stub
		return onHireDao.deleteOnHire(hireId);
	}

	@Override
	public boolean saveOnHire(String locationId, String userId, OnHireBean onHireBean) throws Exception {
		// TODO Auto-generated method stub
		return onHireDao.saveOnHire(locationId, userId, onHireBean);
	}

	@Override
	public boolean updateOnHire(String locationId, String userId, OnHireBean onHireBean) throws Exception {
		// TODO Auto-generated method stub
		return onHireDao.updateOnHire(locationId, userId, onHireBean);
	}

	@Override
	public List<OnHireBean> onHireList(String locationId, String userId) throws Exception {
		// TODO Auto-generated method stub
		return onHireDao.onHireList(locationId, userId);
	}

	@Override
	public OnHireBean viewDetailOnHireBean(String offHireId) throws Exception {
		// TODO Auto-generated method stub
		return onHireDao.viewDetailOnHireBean(offHireId);
	}

	@Override
	public List<SelectivityBean> getVoyageSectorList(String vesslCode) throws Exception {
		// TODO Auto-generated method stub
		return onHireDao.getVoyageSectorList(vesslCode);
	}

	@Override
	public List<SelectivityBean> getportOfCallList(String voyageId) throws Exception {
		// TODO Auto-generated method stub
		return onHireDao.getportOfCallList(voyageId);
	}
	
	
	@Override
	public OnHireResultBean checkVoyage(OnHireBean onHireBean) throws Exception {
		// TODO Auto-generated method stub
		return onHireDao.checkVoyage(onHireBean);
	}

	@Override
	public List<SelectivityBean> getOtherPlanVoyagePort() {
		// TODO Auto-generated method stub
		return onHireDao.getOtherPlanVoyagePort();
	}
	

}
