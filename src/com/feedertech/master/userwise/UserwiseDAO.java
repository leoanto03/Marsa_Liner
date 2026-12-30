package com.feedertech.master.userwise;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface UserwiseDAO {

	public UserwiseResultBean getEmployee();

	public UserwiseResultBean getSector();

	public List getPort();

	public boolean adduserwiseSector(UserwiseRowBean objuserwiseData) throws Exception;

	public boolean edituserwiseSector(UserwiseRowBean objuserwiseData) throws Exception;

	public UserwiseRowBean getEmployeeValues(String objEmpId) throws Exception;

	public boolean deleteEmployeeInfo(UserwiseBean objEmployeeId) throws Exception;

	public List<UserwiseBean> getEmployeeViewList(int limit, int offset, String employee) throws CustomException;

	public List<UserwiseBean> getEmployeeDeleteList(int limit, int offset, String employee) throws CustomException;

	public List<UserwiseBean> getList(int limit, int offset) throws Exception;

	public boolean deleteEmployee(String empId) throws Exception;

}
