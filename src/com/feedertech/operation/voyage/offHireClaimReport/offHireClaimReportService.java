package com.feedertech.operation.voyage.offHireClaimReport;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.operations.voyage.reStowCostbudgetApprove.ReStowCostbudgetApproveBean;


public interface offHireClaimReportService  {
	
	public offHireClaimReportResultBean getVesselList();
	
	public List<offHireClaimReportBean> getVoyageList(String vessel);
	
	public List<offHireClaimReportBean> getPortList(String voyage);
	
	public offHireClaimReportBean getVoyagePortDetails(String voyageCode, String portCode, String offHireNo) throws CustomException;
	
	public offHireClaimReportResultBean addOffHireClaimReport(
			offHireClaimReportBean objReStowCostbudgetApproveBean, MultipartFile[] files, HttpServletRequest request)  throws Exception;
	
	public List<offHireClaimReportBean> getClaimList(int limit, int offset) throws Exception;
	
	offHireClaimReportBean editClaim(String claimNo);
	
	offHireClaimReportResultBean update(offHireClaimReportBean objOffHireClaimReportBean, MultipartFile[] files) throws CustomException;
	
	boolean delete(String claimNo);

	public List<offHireClaimReportBean> getList(offHireClaimReportBean objOffHireClaimReportBean);

	public List<offHireClaimReportBean> getoffhireList(String voyageCode, String portCode);
	

}
