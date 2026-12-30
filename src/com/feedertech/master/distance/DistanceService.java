package com.feedertech.master.distance;

import java.util.List;

public interface DistanceService {

	List<DistanceBean> getDistanceList(int limit, int offset) throws Exception;

	public DistanceResultBean getPort();

	public boolean addDistance(DistanceBean objDistanceBean) throws Exception;

	public DistanceBean getdistanceValues(String dNo) throws Exception;

	public boolean updateDistance(DistanceBean objBean) throws Exception;

	public boolean deleteDistance(String dNo) throws Exception;
	
	public int getPortsDistance(String fromPort, String toPort) throws Exception;
}
