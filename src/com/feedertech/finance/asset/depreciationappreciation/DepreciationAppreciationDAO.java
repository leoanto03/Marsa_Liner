package com.feedertech.finance.asset.depreciationappreciation;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface DepreciationAppreciationDAO {

	List<DepreciationAppreciationBean> getDepreciationList() throws CustomException;

	boolean save(DepreciationAppreciationBean depreciationAppreciationBean) throws CustomException;

	boolean update(DepreciationAppreciationBean depreciationAppreciationBean) throws CustomException;

	DepreciationAppreciationResultBean getCategoryList() throws CustomException;

	DepreciationAppreciationBean geteditList(int id) throws CustomException;

	DepreciationAppreciationResultBean getDropDownList() throws CustomException;

	public void getDelete(int id) throws CustomException;

}
