package com.feedertech.common.service;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.ContainerInvoiceReportBean;

public interface ContainerInvoiceReportService {
	public ArrayList<ContainerInvoiceReportBean> getslotmsghdr(ContainerInvoiceReportBean bean);

	public void excellexport(List<ContainerInvoiceReportBean> containerInvoiceReportBean, String path);

	public List<ContainerInvoiceReportBean> getInvoice(String invoice);

	public List<ContainerInvoiceReportBean> getContainer(String container);

	public List<ContainerInvoiceReportBean> getBlNumber(String blnumber);
}
