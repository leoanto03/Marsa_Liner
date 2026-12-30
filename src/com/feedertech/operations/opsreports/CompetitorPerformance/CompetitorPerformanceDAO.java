package com.feedertech.operations.opsreports.CompetitorPerformance;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;

public interface CompetitorPerformanceDAO {

	public List<CompetitorPerformanceBean> getCompetitorPerformanceList(int limit, int offset) throws CustomException;

	public CompetitorPerformanceBean getDetails(String mmrId);

	public void delete(String mmrId);

	public void bulkDelete(CompetitorPerformanceBean objCompetitorPerformanceBean);

	public CompetitorPerformanceResultBean getPort();

	public String uploadFile(CompetitorPerformanceBean objBean, List bookingList, String userId);

	public String uploadFileFormat1(CompetitorPerformanceBean objBean, List bookingList, String userId);

	public String uploadFileFormat4(CompetitorPerformanceBean objBean, List bookingList, List heading, String userId);

	public String uploadFileFormat2(List total, List rowNum, List heading, CompetitorPerformanceBean objBean, String userId);

	public String uploadFileFormat3(List total, List rowNum, List heading, CompetitorPerformanceBean objBean, String userId);
	
	public String uploadFileFormat5(  CompetitorPerformanceBean objBean, String userId);

	public String uploadFileFormat6(CompetitorPerformanceBean objBean, List bookingList, String userId);

	public String cmnRptUpload(CompetitorPerformanceBean objBean, List bookingList, String userId);
	
	public String milahaService(CompetitorPerformanceBean objBean, List bookingList, String userId);
	
	public String galexServiceUpload(CompetitorPerformanceBean objBean, List bookingList, String userId);
	
	public String katUpload(CompetitorPerformanceBean objBean,   List<Map<String, String>> hmList, String userId);

	public String kpctUpload(CompetitorPerformanceBean objBean, List<Map<String, String>> hmList, String userId);
	
	public CompetitorPerformanceBean generateCompetitorReport(CompetitorPerformanceBean objCompetitorPerformanceBean, String path)
			throws CustomException;

	public CompetitorPerformanceBean generateCompReportFLS(CompetitorPerformanceBean objCompetitorPerformanceBean, String path)
			throws CustomException;
	
	public CompetitorPerformanceBean generateCompReport(CompetitorPerformanceBean objCompetitorPerformanceBean, String path)
			throws CustomException;

}
