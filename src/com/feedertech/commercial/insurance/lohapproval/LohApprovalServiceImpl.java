package com.feedertech.commercial.insurance.lohapproval;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LohApprovalServiceImpl implements LohApprovalService {
	
	@Autowired
	LohApprovalDao lohApprovalDao;
	
	@Override
	public LohApprovalResultBean getLohList(String year, String ownerType) {
		return lohApprovalDao.getLohList(year, ownerType);
	}
	
	@Override
	public LohApprovalResultBean getLohPeriodList(String year, int period) {
		return lohApprovalDao.getLohPeriodList(year, period);
	}
	
	@Override
	public LohApprovalResultBean getLohVslPeriodList(String year, int period,String Vessel) {
		return lohApprovalDao.getLohVslPeriodList(year, period,Vessel);
	}
	
	@Override
	public LohApprovalResultBean saveLohDetailList(LohApproval lohApproval) {
		return lohApprovalDao.saveLohDetailList(lohApproval);
	}
	
	@Override
	public LohApprovalResultBean editLohDetailList(LohApproval lohApproval) {
		return lohApprovalDao.editLohDetailList(lohApproval);
	}
	
	@Override
	public LohApprovalResultBean approveLohDetailList(LohApprovalResultBean resultBean) {
		return lohApprovalDao.approveLohDetailList(resultBean);
	}
	
	@Override
	public LohApprovalDtl sendMail(LohApprovalDtl lohApprovalDtl) {
		return lohApprovalDao.sendMail(lohApprovalDtl);
	}
}
