package com.feedertech.operations.report.rvcdailyreport;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.dangerousGoods.DGstatisticsBean;


public class RVCdailyReportResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private List<RVCdailyReportBean> lRVCdailyReportBean;
	private List<SelectivityBean> yearList;
	private String fileName;
	private String filePath;
	private String voyageList;
	private List<RVCdailyReportBean> lRVCReportBean;
	
	// Added variable for piechart
	private List<DGstatisticsBean> apr_reject_list;
	

	public List<RVCdailyReportBean> getlRVCdailyReportBean() {
		return lRVCdailyReportBean;
	}

	public void setlRVCdailyReportBean(List<RVCdailyReportBean> lRVCdailyReportBean) {
		this.lRVCdailyReportBean = lRVCdailyReportBean;
	}

	public List<SelectivityBean> getYearList() {
		return yearList;
	}

	public void setYearList(List<SelectivityBean> yearList) {
		this.yearList = yearList;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(String voyageList) {
		this.voyageList = voyageList;
	}

	public List<RVCdailyReportBean> getlRVCReportBean() {
		return lRVCReportBean;
	}

	public void setlRVCReportBean(List<RVCdailyReportBean> lRVCReportBean) {
		this.lRVCReportBean = lRVCReportBean;
	}

	public List<DGstatisticsBean> getApr_reject_list() {
		return apr_reject_list;
	}

	public void setApr_reject_list(List<DGstatisticsBean> apr_reject_list) {
		this.apr_reject_list = apr_reject_list;
	}
	
	
	@Override
	public String toString() {
		return "RVCdailyReportResultBean [lRVCdailyReportBean=" + lRVCdailyReportBean + ", yearList=" + yearList + ", fileName=" + fileName + ", filePath=" + filePath
				+ ", voyageList=" + voyageList + ", lRVCReportBean=" + lRVCReportBean + ", apr_reject_list=" + apr_reject_list + "]";
	}


}
