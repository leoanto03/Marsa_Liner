package com.feedertech.master.employee.empdetails;

import java.util.List;

public interface EmpdetailsDAO {

	List<EmpdetailsBean> getEmpdetailsList(int limit, int offset) throws Exception;

}