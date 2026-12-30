package com.feedertech.common.exportLog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceService;

@Service
public class ExportLogServiceImpl implements ExportLogService {

	@Autowired
	ExportLogDAO exportdao;

	@Autowired
	InvoiceService invoiceService;

	@Override
	public ExportLogBean InsertExportLog(ExportLogBean logbean) throws CustomException {

		return exportdao.InsertExportLog(logbean);
	}

}
