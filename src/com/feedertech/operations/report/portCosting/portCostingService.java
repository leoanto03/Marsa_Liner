package com.feedertech.operations.report.portCosting;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface portCostingService {

	public PortCostingResultBean getvessel(String formCode);

	public PortCostingResultBean getvoyage(String vesselId);

	public List<PortCosting> excelExport(String voyage) throws CustomException;

}
