package com.feedertech.master.userwise;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserwiseServiceImpl implements UserwiseService {

	@Autowired
	UserwiseDAO objuserwiseDAO;

	@Override
	public UserwiseResultBean getEmployee() {
		return objuserwiseDAO.getEmployee();
	}

	@Override
	public UserwiseResultBean getSector() {
		return objuserwiseDAO.getSector();
	}

	@Override
	public List getPort() {
		return objuserwiseDAO.getPort();
	}

	@Override
	public boolean adduserwiseSector(UserwiseRowBean objuserwiseData) throws Exception {
		return objuserwiseDAO.adduserwiseSector(objuserwiseData);
	}

	@Override
	public boolean edituserwiseSector(UserwiseRowBean objuserwiseData) throws Exception {
		return objuserwiseDAO.edituserwiseSector(objuserwiseData);
	}

	@Override
	public boolean deleteEmployeeInfo(UserwiseBean objEmployeeId) throws Exception {

		return objuserwiseDAO.deleteEmployeeInfo(objEmployeeId);
	}

	@Override
	public UserwiseRowBean getEmployeeValues(String objEmpId) throws Exception {

		return objuserwiseDAO.getEmployeeValues(objEmpId);
	}

	@Override
	public List<UserwiseBean> getEmployeeViewList(int limit, int offset, String employee) throws Exception {
		return objuserwiseDAO.getEmployeeViewList(limit, offset, employee);

	}

	@Override
	public boolean deleteEmployee(String empId) throws Exception {
		return objuserwiseDAO.deleteEmployee(empId);
	}

	@Override
	public List<UserwiseBean> getEmployeeDeleteList(int limit, int offset, String employee) throws Exception {
		return objuserwiseDAO.getEmployeeDeleteList(limit, offset, employee);
	}

	@Override
	public List<UserwiseBean> getList(int limit, int offset) throws Exception {
		return objuserwiseDAO.getList(limit, offset);
	}

}
