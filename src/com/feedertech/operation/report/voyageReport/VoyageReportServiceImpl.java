package com.feedertech.operation.report.voyageReport;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VoyageReportServiceImpl implements VoyageReportService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyageReportServiceImpl.class);

	@Autowired
	VoyageReportDAO objVoyageReportDAO;

	@Override
	public List<VoyageReport> getLineChart(VoyageReport report) {
		return objVoyageReportDAO.getLineChart(report);
	}

}
