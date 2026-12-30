package com.feedertech.salesmktg.reports.loadingUnitReport;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface LoadingUnitReportService {

	public LoadingUnitReportResultBean exportConsumptionExcel(String exportFilesPath, String imgPath, String vessel, String voyage, String fromDate, String toDate);

	public LoadingUnitReportResultBean getSearchList(LoadingUnitReportBean objBean);

	public LoadingUnitReportResultBean exportBookingvsRateRequest(String exportFilesPath,
			LoadingUnitReportBean objBean);

	public LoadingUnitReportResultBean approveRR(String rrno);

	public LoadingUnitReportResultBean rejectRR(String rrno);

	public String uploadFile(MultipartFile file) throws Exception;


}
