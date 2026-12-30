package com.feedertech.master.employee.staffmaster;

import java.util.List;

public interface StaffmasterService {

    List<StaffmasterBean> getList(int limit, int offset) throws Exception;
	
	public boolean save(StaffmasterBean Bean) throws Exception;

	public boolean update(StaffmasterBean Bean) throws Exception;

	public boolean delete(String rowId) throws Exception;
	
	public StaffmasterBean edit(String rowId) throws Exception;
	
	List<StaffmasterBean> getcompanyCode() throws Exception;
	
	public StaffmasterResultBean getDepartment();

	public StaffmasterResultBean getDesignation();
}
