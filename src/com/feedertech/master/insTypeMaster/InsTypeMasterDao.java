package com.feedertech.master.insTypeMaster;

import java.util.List;

public interface InsTypeMasterDao {

	List<InsTypeMasterBean> getList()throws Exception;

	InsTypeMasterBean save(InsTypeMasterBean bean)throws Exception;

	InsTypeMasterBean update(InsTypeMasterBean bean)throws Exception;

	boolean delete(String insTypeCode)throws Exception;

	InsTypeMasterBean getEdit(String insTypeCode)throws Exception;


	InsTypeMasterBean Status(InsTypeMasterBean bean)throws Exception;
	
	



}
