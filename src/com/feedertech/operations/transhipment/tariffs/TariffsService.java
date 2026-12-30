package com.feedertech.operations.transhipment.tariffs;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface TariffsService {

	List<TariffsBean> getlist(int limit, int offset);

	TariffsResultBean add(TariffsBean tariffData) throws Exception;

	TariffsBean update(TariffsBean tariffData);

	TariffsBean getEdit(String tariffData);

	boolean delete(String tariffData);

	public List getPort() throws CustomException;

	//public void excellexport(String filespath, String fileNme);
	
	
	
	
	
	
	
	
	

	
	

}
