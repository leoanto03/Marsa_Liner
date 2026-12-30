package com.feedertech.master.employee.empdetails;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpdetailsServiceImpl implements EmpdetailsService {

	@Autowired
	EmpdetailsDAO objEmpdetailsDAO;

	@Override
	public List<EmpdetailsBean> getEmpdetailsList(int limit, int offset) throws Exception {
		return objEmpdetailsDAO.getEmpdetailsList(limit, offset);
	}

}
