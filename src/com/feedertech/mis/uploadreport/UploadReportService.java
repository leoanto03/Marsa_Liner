package com.feedertech.mis.uploadreport;

import java.util.List;
import java.util.Map;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.CustomException;


public interface UploadReportService {
	public void pendingAssignCOntainer(UploadReportBean bean,String fileNme,String filepath) ;
	public List<Map<String, Object>> list(UploadReportBean bean) ;
	public List<SelectivityBean> getDropDown();
	public List<UploadReportBean> getList(UploadReportBean list) throws CustomException;

	public UploadReportBean getStatus(String containerId) throws Exception;

}
