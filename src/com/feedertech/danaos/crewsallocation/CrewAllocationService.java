package com.feedertech.danaos.crewsallocation;

import java.io.IOException;
import java.util.List;

import com.feedertech.common.util.CustomException;

public interface CrewAllocationService {

	List<CrewsAllocationBean> getCrewsAllocation() throws CustomException;

	// CrewsAllocationBean getCrewsAllocationView(String vesselCode, String
	// period) throws CustomException;

	CrewsAllocationBean getCrewsAllocationView(CrewsAllocationBean objCrewsAllocationBean) throws CustomException;

	CrewsAllocationResultBean crewAllotmentApprove(CrewsAllocationBean objCrewsAllocationBean) throws CustomException;

	public CrewsAllocationResultBean searchlist(CrewsAllocationBean refbean);
	
	String ExcelExport(CrewsAllocationBean ref, String filePath) throws CustomException, IOException;
	
	public void ExportExcel(CrewsAllocationBean reffbean, String filepath);
	




}
