package com.feedertech.danaos.lpo;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface DanaosLpoDAO {
	public List<DanaosLpoBean> getLpoList() throws CustomException;

	public DanaosLpoBean viewData(String lpoNo) throws CustomException;

}
