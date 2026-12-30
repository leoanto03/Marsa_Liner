package com.feedertech.operations.opsreports.CompetitorPerformance;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface CompetitorPerformanceService {

	public List<CompetitorPerformanceBean> getCompetitorPerformanceList(int limit, int offset) throws Exception;

	public CompetitorPerformanceBean getDetails(String mmrId);

	public void delete(String mmrId);

	public void bulkDelete(CompetitorPerformanceBean objCompetitorPerformanceBean);

	public CompetitorPerformanceResultBean getPort();

	public String uploadFile(MultipartFile file, String fromMonth, String fromYear, String pol, String pod);

	public String uploadFileFormat1(MultipartFile file, String fromMonth, String fromYear, String pol, String pod);

	public String uploadFileFormat2(MultipartFile file, String fromMonth, String fromYear, String pol, String pod);

	public String uploadFileFormat3(MultipartFile file, String fromMonth, String fromYear, String pol, String pod);

	public String uploadFileFormat4(MultipartFile file, String fromMonth, String fromYear, String pol, String pod);

	public String uploadFileFormat5(MultipartFile file, String fromYear, String pol, String pod);

	public String uploadFileFormat6(MultipartFile file, String fromMonth, String fromYear, String pol, String pod);

	public String cmnRptUpload(MultipartFile file, String fromMonth, String fromYear, String pol, String pod);
	
	public String milahaService(MultipartFile file, String fromMonth, String fromYear, String pol, String pod);
	
	public String galexServiceUpload(MultipartFile file, String fromMonth, String fromYear, String pol, String pod);

	public String kctUpload(MultipartFile file, String fromMonth, String fromYear, String pol, String pod);

	public String kpctUpload(MultipartFile file, String fromMonth, String fromYear, String pol, String pod);
	
	public CompetitorPerformanceBean generateCompReportFLS(CompetitorPerformanceBean objCompetitorPerformanceBean, String path)
			throws CustomException;
	
	public CompetitorPerformanceBean generateCompReport(CompetitorPerformanceBean objCompetitorPerformanceBean, String path)
			throws CustomException;

	public CompetitorPerformanceBean generateCompetitorReport(CompetitorPerformanceBean objCompetitorPerformanceBean, String path)
			throws CustomException;

}
