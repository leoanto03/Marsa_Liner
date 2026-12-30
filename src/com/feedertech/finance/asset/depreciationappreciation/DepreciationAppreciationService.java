package com.feedertech.finance.asset.depreciationappreciation;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface DepreciationAppreciationService {

	public List<DepreciationAppreciationBean> getDepreciationList() throws CustomException;

	public boolean save(DepreciationAppreciationBean depreciationAppreciationBean) throws CustomException;

	public DepreciationAppreciationResultBean getCategoryList() throws CustomException;

	public DepreciationAppreciationBean geteditList(int id) throws CustomException;

	public boolean update(DepreciationAppreciationBean depreciationAppreciationBean) throws CustomException;

	public void getDelete(int id) throws CustomException;

	DepreciationAppreciationResultBean getDropDownList() throws CustomException;
}
