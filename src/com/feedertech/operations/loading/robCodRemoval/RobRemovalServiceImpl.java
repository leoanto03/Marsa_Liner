package com.feedertech.operations.loading.robCodRemoval;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RobRemovalServiceImpl implements RobRemovalService {

	@Autowired
	RobRemovalDAO objDistanceDAO;

	@Override
	public List<RobRemovalBean> getRobList(int limit, int offset) throws Exception {
		return objDistanceDAO.getRobList(limit, offset);
	}
	
	@Override
	public RobRemovalResultBean addDistance(List<RobRemovalBean> objDistanceBean) throws Exception {
		return objDistanceDAO.addDistance(objDistanceBean);
	}

	


}
