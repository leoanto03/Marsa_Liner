package com.feedertech.salesmktg.fLSQuotesReport;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FLSQuotesReportServiceImpl implements FLSQuotesReportService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FLSQuotesReportServiceImpl.class);
	@Autowired
	FLSQuotesReportDAO objFLSQuotesReportDAO;

	@Override
	public FLSQuotesReportBean getReportData(FLSQuotesReportBean bean) {
		return objFLSQuotesReportDAO.getReportData(bean);
	}

}
