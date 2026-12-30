package com.feedertech.finance.asset.depreciationappreciation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class DepreciationAppreciationServiceImpl implements DepreciationAppreciationService {

	@Autowired
	public DepreciationAppreciationDAO depreciationAppreciationDAO;

	@Override
	public List<DepreciationAppreciationBean> getDepreciationList() throws CustomException {
		return depreciationAppreciationDAO.getDepreciationList();
	}

	@Override
	public boolean save(DepreciationAppreciationBean depreciationAppreciationBean) throws CustomException {
		return depreciationAppreciationDAO.save(depreciationAppreciationBean);
	}

	@Override
	public DepreciationAppreciationResultBean getCategoryList() throws CustomException {
		return depreciationAppreciationDAO.getCategoryList();
	}

	/*
	 * @Override public DepreciationAppreciationBean geteditList(String id)
	 * throws CustomException { return
	 * depreciationAppreciationDAO.geteditList(id); }
	 */

	@Override
	public DepreciationAppreciationResultBean getDropDownList() throws CustomException {
		return depreciationAppreciationDAO.getDropDownList();
	}

	@Override
	public boolean update(DepreciationAppreciationBean depreciationAppreciationBean) throws CustomException {
		return depreciationAppreciationDAO.update(depreciationAppreciationBean);
	}

	@Override
	public void getDelete(int id) throws CustomException {
		depreciationAppreciationDAO.getDelete(id);
	}

	@Override
	public DepreciationAppreciationBean geteditList(int id) throws CustomException {
		return depreciationAppreciationDAO.geteditList(id);
	}
}
