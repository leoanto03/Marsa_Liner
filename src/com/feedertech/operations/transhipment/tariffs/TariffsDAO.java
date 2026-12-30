package com.feedertech.operations.transhipment.tariffs;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface TariffsDAO {


	public List getPort() throws CustomException;

	public List<TariffsBean> getlist(int limit, int offset);

	public TariffsResultBean add(TariffsBean tariffData) throws Exception;

	public TariffsBean update(TariffsBean tariffData);

	public TariffsBean getEdit(String tariffData);

	public boolean delete(String tariffData);

	//public List<Map<String, Object>> generateExcelExport();
	
		

}
