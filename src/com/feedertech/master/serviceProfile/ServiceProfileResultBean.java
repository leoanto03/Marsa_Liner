package com.feedertech.master.serviceProfile;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ServiceProfileResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<ServiceProfileBean> lServiceMasterBean;
	private List<ServiceProfileBean> objCompanyInfo;
	private String fileName;
	private List<ServiceProfileTableDetail> objPortTransmitInfo; // Detail
																// Information
	private ServiceProfileBean companyInfoHeader;// Header Information
	private List<ServiceProfileDetail> objDetailInfo;
	
	public List<ServiceProfileBean> getlServiceMasterBean() {
		return lServiceMasterBean;
	}

	public void setlServiceMasterBean(List<ServiceProfileBean> lServiceMasterBean) {
		this.lServiceMasterBean = lServiceMasterBean;
	}

	public List<ServiceProfileBean> getObjCompanyInfo() {
		return objCompanyInfo;
	}

	public void setObjCompanyInfo(List<ServiceProfileBean> objCompanyInfo) {
		this.objCompanyInfo = objCompanyInfo;
	}

	public List<ServiceProfileTableDetail> getObjPortTransmitInfo() {
		return objPortTransmitInfo;
	}

	public void setObjPortTransmitInfo(List<ServiceProfileTableDetail> objPortTransmitInfo) {
		this.objPortTransmitInfo = objPortTransmitInfo;
	}

	public ServiceProfileBean getCompanyInfoHeader() {
		return companyInfoHeader;
	}

	public void setCompanyInfoHeader(ServiceProfileBean companyInfoHeader) {
		this.companyInfoHeader = companyInfoHeader;
	}

	public List<ServiceProfileDetail> getObjDetailInfo() {
		return objDetailInfo;
	}

	public void setObjDetailInfo(List<ServiceProfileDetail> objDetailInfo) {
		this.objDetailInfo = objDetailInfo;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

}