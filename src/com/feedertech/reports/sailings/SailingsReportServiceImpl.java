package com.feedertech.reports.sailings;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogService;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Service
public class SailingsReportServiceImpl implements SailingsReportService {

	@Autowired
	private SailingsReportDAO sailingReportDAO;

	@Autowired
	ExportLogService exportLogService;

	@Override
	public List<SelectivityBean> getCompanyList() {
		return sailingReportDAO.getCompanyList();
	}

	@Override
	public List<SailingsReportBean> getSailingsReportOld(SailingsReportBean sailingsReportBean) {
		String Formcode = "F0293";
		String Exporttype = ".xlsx";
		String ExportName = "SailingsReport";

		try {
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return sailingReportDAO.getSailingsReportOld(sailingsReportBean);
	}

	@Override
	public List<SailingsReportBean> getSailingsReport(SailingsReportBean sailingsReportBean) {
		return sailingReportDAO.getSailingsReport(sailingsReportBean);
	}

	@Override
	public List<SailingsReportBean> getVoyageCompletionListOld(SailingsReportBean sailingsReportBean) {
		if (sailingsReportBean.getCompanyCode().equals("C0003")) {
			return sailingReportDAO.getVoyageCompletionList_sing(sailingsReportBean);
		} else {
			return sailingReportDAO.getVoyageCompletionListOld(sailingsReportBean);
		}
	}

	@Override
	public List<SailingsReportBean> getVoyageCompletionList(SailingsReportBean sailingsReportBean) {
		if (sailingsReportBean.getCompanyCode().equals("C0003")) {
			return sailingReportDAO.getVoyageCompletionList_sing(sailingsReportBean);
		} else {
			return sailingReportDAO.getVoyageCompletionList(sailingsReportBean);
		}
	}

	@Override
	public SailingsReportBean getWeek(String week, String year) throws CustomException {
		return sailingReportDAO.getWeek(week, year);
	}

}
