package com.feedertech.finance.invoice.splitInvoice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SplitInvoiceServiceImpl implements SplitInvoiceService {

	@Autowired
	private SplitInvoiceDAO splitInvoiceDAO;

	@Override
	public List<SplitInvoiceBean> getCustomerList() throws Exception {
		return splitInvoiceDAO.getCustomerList();
	}

	@Override
	public List<SplitInvoiceBean> getPortList() throws Exception {
		return splitInvoiceDAO.getPortList();
	}

	@Override
	public List<SplitInvoiceBean> getSurchargeList(SplitInvoiceBean splitInvoiceBean) throws Exception {
		return splitInvoiceDAO.getSurchargeList(splitInvoiceBean);
	}

	@Override
	public List<SplitInvoiceBean> getVoyageList(SplitInvoiceBean splitInvoiceBean) throws Exception {
		return splitInvoiceDAO.getVoyageList(splitInvoiceBean);
	}

	@Override
	public List<SplitInvoiceBean> getContainerList() throws Exception {
		return splitInvoiceDAO.getContainerList();
	}

	@Override
	public List<SplitInvoiceBean> getInvoiceList(SplitInvoiceBean splitInvoiceBean, List<SplitInvoiceBean> surChargeList) throws Exception {
		return splitInvoiceDAO.getInvoiceList(splitInvoiceBean, surChargeList);
	}

}
