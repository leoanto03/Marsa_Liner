package com.feedertech.operations.report.portCosting;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Service
public class PortCostingServiceImpl implements portCostingService {

	@Autowired
	portCostingDAO portCostingDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public PortCostingResultBean getvessel(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		return portCostingDAO.getvessel(formCode, userDetails.getUserId());
	}

	@Override
	public PortCostingResultBean getvoyage(String vesselId) {
		// TODO Auto-generated method stub
		return portCostingDAO.getvoyage(vesselId);
	}

	@Override
	public List<PortCosting> excelExport(String voyage) throws CustomException {
		String Formcode = "F0198";
		String Exporttype = ".xlsx";
		String ExportName = "PortCosting";
		try {
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {

		}

		return portCostingDAO.excelExport(voyage);
	}

}
