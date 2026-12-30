package com.feedertech.danaos.migratedlpo;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface migratedlpoService {

	List<migratedlpoBean> getmigratedlpoList(int limit, int offset) throws Exception;

	public migratedlpoBean viewData(String lpoNo) throws CustomException;

	migratedlpoBean getLpoList(String lpoNO);

}
