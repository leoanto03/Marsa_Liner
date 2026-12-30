package com.feedertech.finance.reports.receivable;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogService;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Service
public class AccountSettledInvoiceServiceImpl implements AccountSettledInvoiceService {

	@Autowired
	
	private AccountSettledInvoiceDAO objAccountSettledInvoiceDAO;

	@Autowired
	ExportLogService exportLogService;
	
	@Override
	public List<SelectivityBean> getCompanyList() {
		return objAccountSettledInvoiceDAO.getCompanyList();
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getInvoiceList(String jvcode) {
		return objAccountSettledInvoiceDAO.getInvoiceList(jvcode);
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getInvoiceListForMlo(String mloCode) {
		return objAccountSettledInvoiceDAO.getInvoiceListForMlo(mloCode);
	}

	@Override
	public List<SelectivityBean> getMloList() {
		return objAccountSettledInvoiceDAO.getMloList();
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getAccountSettledInvoiceReport(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean) {
		String Formcode = "F0297";
		String Exporttype = ".xlsx";
		String ExportName = "AccountSettledInvoices";
		try {

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return objAccountSettledInvoiceDAO.getAccountSettledInvoiceReport(accountSettledInvoiceReportBean);
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getAccountSettledInvoiceReportag(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean) {
		String Formcode = "F0297";
		String Exporttype = ".xlsx";
		String ExportName = "AgentCollection";
		try {

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return objAccountSettledInvoiceDAO.getAccountSettledInvoiceReportag(accountSettledInvoiceReportBean);
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getPurchaseInvoiceList() {
		return objAccountSettledInvoiceDAO.getPurchaseInvoiceList();
	}

	@Override
	public List<SelectivityBean> getVendorList() {
		return objAccountSettledInvoiceDAO.getVendorList();
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getInvoiceListForVendor(String vendorCode) {
		return objAccountSettledInvoiceDAO.getInvoiceListForVendor(vendorCode);
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getAccountPayableSettledInvoiceReport(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean) {

		String Formcode = "F0396";
		String Exporttype = ".xlsx";
		String ExportName = "AccountPayableSettledInvoices";
		try {
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);

		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return objAccountSettledInvoiceDAO.getAccountPayableSettledInvoiceReport(accountSettledInvoiceReportBean);
	}

	@Override
	public List<SelectivityBean> getUserList() {
		return objAccountSettledInvoiceDAO.getUserList();
	}

	@Override
	public List<Map<String, Object>> getCompanyFullName(String companyCode) {
		return objAccountSettledInvoiceDAO.getCompanyFullName(  companyCode);
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getAccountSettledInvoiceReport1(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean) {
		String Formcode = "F0297";
		String Exporttype = ".xlsx";
		String ExportName = "AccountSettledPayerWise";
		try {
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);

		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return objAccountSettledInvoiceDAO.getAccountSettledInvoiceReport1(accountSettledInvoiceReportBean);
	}
}
