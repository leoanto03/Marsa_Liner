package com.feedertech.danaos.crewsallocation;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface CrewAllocationDAO {

	List<CrewsAllocationBean> getCrewsAllocation() throws CustomException;

	// CrewsAllocationBean getCrewsAllocationView(String vesselCode, String
	// period) throws CustomException;

	CrewsAllocationBean getCrewsAllocationView(CrewsAllocationBean objCrewsAllocationBean) throws CustomException;

	CrewsAllocationResultBean crewAllotmentApprove(CrewsAllocationBean objCrewsAllocationBean) throws CustomException;

	CrewsAllocationResultBean searchlist(CrewsAllocationBean refbean);
	
	CrewsAllocationBean ExcelExport(List<CrewsAllocationBean> list) throws CustomException;
	
	public List<CrewsAllocationBean> generateDynamicExcel(CrewsAllocationBean bean);


}
