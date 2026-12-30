package com.feedertech.common.dao;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.ContainerInvoiceReportBean;

public interface ContainerInvoiceReportDAO {
	public ArrayList<ContainerInvoiceReportBean> getslotmsghdr(ContainerInvoiceReportBean bean);

	public List<ContainerInvoiceReportBean> getInvoice(String invoice);

	public List<ContainerInvoiceReportBean> getContainer(String container);

	public List<ContainerInvoiceReportBean> getBlNumber(String blnumber);
}
