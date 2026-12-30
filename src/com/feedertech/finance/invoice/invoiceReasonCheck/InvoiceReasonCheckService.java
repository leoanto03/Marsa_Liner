package com.feedertech.finance.invoice.invoiceReasonCheck;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Transactional
@Service
public interface InvoiceReasonCheckService {

	List<SelectivityBean> getBlList() throws CustomException;

	List<SelectivityBean> getQuotationList(String blNo) throws CustomException;

	InvoiceReasonCheckResultBean findReason(InvoiceReasonCheckBean bean) throws CustomException;
}
