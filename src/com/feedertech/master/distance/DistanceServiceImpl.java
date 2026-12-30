package com.feedertech.master.distance;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DistanceServiceImpl implements DistanceService {

	@Autowired
	DistanceDAO objDistanceDAO;

	@Override
	public List<DistanceBean> getDistanceList(int limit, int offset) throws Exception {
		return objDistanceDAO.getDistanceList(limit, offset);
	}

	@Override
	public DistanceResultBean getPort() {
		return objDistanceDAO.getPort();
	}

	@Override
	public boolean addDistance(DistanceBean objDistanceBean) throws Exception {
		return objDistanceDAO.addDistance(objDistanceBean);
	}

	@Override
	public DistanceBean getdistanceValues(String dNo) throws Exception {
		return objDistanceDAO.getdistanceValues(dNo);
	}

	@Override
	public boolean updateDistance(DistanceBean objBean) throws Exception {
		return objDistanceDAO.updateDistance(objBean);
	}

	@Override
	public boolean deleteDistance(String dNo) throws Exception {
		return objDistanceDAO.deleteDistance(dNo);
	}
	
	@Override
	public int getPortsDistance(String fromPort, String toPort) throws Exception {
		return objDistanceDAO.getPortsDistance(fromPort, toPort);
	}

}
