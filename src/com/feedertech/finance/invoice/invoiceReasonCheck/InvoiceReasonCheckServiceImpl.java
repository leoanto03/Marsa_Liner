package com.feedertech.finance.invoice.invoiceReasonCheck;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Transactional
@Service
public class InvoiceReasonCheckServiceImpl implements InvoiceReasonCheckService {

	@Autowired
	InvoiceReasonCheckDAO invoiceReasonCheckDAO;

	@Override
	public List<SelectivityBean> getBlList() throws CustomException {
		return invoiceReasonCheckDAO.getBlList();
	}

	@Override
	public List<SelectivityBean> getQuotationList(String blNo) throws CustomException {
		return invoiceReasonCheckDAO.getQuotationList(blNo);
	}

	@Override
	public InvoiceReasonCheckResultBean findReason(InvoiceReasonCheckBean bean) throws CustomException {
		return invoiceReasonCheckDAO.findReason(bean);
	}
}
