package com.feedertech.operations.loading.robCodRemoval;

import java.util.List;


public interface RobRemovalDAO {

	public List<RobRemovalBean> getRobList(int limit, int offset) throws Exception;


	public RobRemovalResultBean addDistance(List<RobRemovalBean> objDistanceBean) throws Exception;

	
}
