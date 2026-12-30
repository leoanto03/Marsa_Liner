package com.feedertech.operations.loading.transModify;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransModifyServiceImpl implements TransModifyService {

	@Autowired
	TransModifyDAO objTransModifyDAO;

	@Override
	public List<TransModifyBean> getTransLegData(TransModifyBean ibean) {
		return objTransModifyDAO.getTransLegData(ibean);
	}

	@Override
	public String deleteData(TransModifyBean bean) {
		return objTransModifyDAO.deleteData(bean);
	}

	@Override
	public List<Object> getDPWTrans(TransModifyBean ibean) {
		return objTransModifyDAO.getDPWTrans(ibean);
	}

	@Override
	public TransModifyResultBean insertDpw(TransModifyResultBean bean) {
		return objTransModifyDAO.insertDpw(bean);
	}

	@Override
	public List<Object> dpwTransNew(TransModifyBean bean) {
		// TODO Auto-generated method stub
		return objTransModifyDAO.dpwTransNew(bean);
	}

	@Override
	public TransModifyResultBean insertDpwNew(TransModifyResultBean bean) {
		// TODO Auto-generated method stub
		return objTransModifyDAO.insertDpwNew(bean);
	}

}
