package com.feedertech.master.location;

import java.util.List;

public interface LocationService {

	List<LocationBean> getDistanceList(int limit, int offset) throws Exception;


	public boolean addDistance(LocationBean objDistanceBean) throws Exception;

	public LocationBean getdistanceValues(String locationCode) throws Exception;

	public boolean updateDistance(LocationBean objBean) throws Exception;

	public boolean deleteDistance(String locationCode) throws Exception;
}
