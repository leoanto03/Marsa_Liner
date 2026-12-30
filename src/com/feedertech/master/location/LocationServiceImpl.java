package com.feedertech.master.location;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LocationServiceImpl implements LocationService {

	@Autowired
	LocationDAO objDistanceDAO;

	@Override
	public List<LocationBean> getDistanceList(int limit, int offset) throws Exception {
		return objDistanceDAO.getDistanceList(limit, offset);
	}

	

	@Override
	public boolean addDistance(LocationBean objDistanceBean) throws Exception {
		return objDistanceDAO.addDistance(objDistanceBean);
	}

	@Override
	public LocationBean getdistanceValues(String locationCode) throws Exception {
		return objDistanceDAO.getdistanceValues(locationCode);
	}

	@Override
	public boolean updateDistance(LocationBean objBean) throws Exception {
		return objDistanceDAO.updateDistance(objBean);
	}

	@Override
	public boolean deleteDistance(String locationCode) throws Exception {
		return objDistanceDAO.deleteDistance(locationCode);
	}

}
