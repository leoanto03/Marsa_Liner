package com.feedertech.finance.transaction.approvals.agentCorrection;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class AgentCorrectionResultBean extends BasicResultBean implements Serializable {

	private List<AgentCorrectionBean> soaCustomerList;
	private List<AgentCorrectionBean> lCustomerReportList;
	private List<AgentCorrectionBean> lCustomerDtlReportList;
	
	Integer agentCorrectionId=0;
	
	private List filesl1;
	private List filesl2;
	
	private String correctionId;
	 private String userId;
	 private String empId;

		private List files;
		
		private String filename;
		private String userAgent;

	String filePath;
	
	String claimId;
	
	String errorMessage;
	
	private String approverName;
	
	AgentCorrectionBean agentCorrectionBean;
	
	public AgentCorrectionBean getAgentCorrectionBean() {
		return agentCorrectionBean;
	}

	public void setAgentCorrectionBean(AgentCorrectionBean agentCorrectionBean) {
		this.agentCorrectionBean = agentCorrectionBean;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getClaimId() {
		return claimId;
	}

	public void setClaimId(String claimId) {
		this.claimId = claimId;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public Integer getAgentCorrectionId() {
		return agentCorrectionId;
	}

	public void setAgentCorrectionId(Integer agentCorrectionId) {
		this.agentCorrectionId = agentCorrectionId;
	}

	public List<AgentCorrectionBean> getSoaCustomerList() {
		return soaCustomerList;
	}

	public void setSoaCustomerList(List<AgentCorrectionBean> soaCustomerList) {
		this.soaCustomerList = soaCustomerList;
	}

	public List<AgentCorrectionBean> getlCustomerReportList() {
		return lCustomerReportList;
	}

	public void setlCustomerReportList(List<AgentCorrectionBean> lCustomerReportList) {
		this.lCustomerReportList = lCustomerReportList;
	}

	public List<AgentCorrectionBean> getlCustomerDtlReportList() {
		return lCustomerDtlReportList;
	}

	/*public void setlCustomerDtlReportList(List<DisputeCorrectionBean> lCustomerDtlReportList) {
		this.lCustomerDtlReportList = lCustomerDtlReportList;
	}*/

	public void setlCustomerDtlReportList(List<SelectivityBean> lsoaCustomerDtlList) {
		this.lCustomerDtlReportList = lCustomerDtlReportList;
		
	}

	public String getApproverName() {
		return approverName;
	}

	public void setApproverName(String approverName) {
		this.approverName = approverName;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public List getFiles() {
		return files;
	}

	public void setFiles(List files) {
		this.files = files;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getCorrectionId() {
		return correctionId;
	}

	public void setCorrectionId(String correctionId) {
		this.correctionId = correctionId;
	}

	public List getFilesl1() {
		return filesl1;
	}

	public List getFilesl2() {
		return filesl2;
	}

	public void setFilesl2(List filesl2) {
		this.filesl2 = filesl2;
	}

	public void setFilesl1(List filesl1) {
		this.filesl1 = filesl1;
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}


	
}
