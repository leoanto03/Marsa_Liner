package com.feedertech.commercial.bunkerLab.labInvoiceConfirmation;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class LabInvoiceConfResultBean extends BasicResultBean {
	
	
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	//private LabInvoiceConfBean labInvoiceConfBean;
	private List<LabInvoiceConfBean> lLabInvoiceConfBeanExcel;
	/**
	 * @return the lLabInvoiceConfBeanExcel
	 */
	public List<LabInvoiceConfBean> getlLabInvoiceConfBeanExcel() {
		return lLabInvoiceConfBeanExcel;
	}
	/**
	 * @param lLabInvoiceConfBeanExcel the lLabInvoiceConfBeanExcel to set
	 */
	public void setlLabInvoiceConfBeanExcel(List<LabInvoiceConfBean> lLabInvoiceConfBeanExcel) {
		this.lLabInvoiceConfBeanExcel = lLabInvoiceConfBeanExcel;
	}

	private List<LabInvoiceConfBean> dataList;	
    private List<CommonUtilityBean> lCommonUtilityBean;
    private LabInvoiceConfBean LabInvoiceConfBean;
	private String type;
	private String voyage;
	private String vessel;
	private String vendorDate;
	private List<LabInvoiceConfBean> files;
	private String bunkerCode;
	private String remarks;
	private String port ;
	private String bunkerconfNumber ;
	private String vendor ;
	private boolean success;
	
	
	
	
		
	
	


	
	@Override
	public String getType() {
		return type;
	}
	@Override
	public void setType(String type) {
		this.type = type;
	}	
	@Override
	public boolean isSuccess() {
		return success;
	}
	@Override
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public List<LabInvoiceConfBean> getDataList() {
		return dataList;
	}
	public void setDataList(List<LabInvoiceConfBean> dataList) {
		this.dataList = dataList;
	}
	public List<CommonUtilityBean> getlCommonUtilityBean() {
		return lCommonUtilityBean;
	}
	public void setlCommonUtilityBean(List<CommonUtilityBean> lCommonUtilityBean) {
		this.lCommonUtilityBean = lCommonUtilityBean;
	}
	public LabInvoiceConfBean getLabInvoiceConfBean() {
		return LabInvoiceConfBean;
	}
	public void setLabInvoiceConfBean(LabInvoiceConfBean labInvoiceConfBean) {
		LabInvoiceConfBean = labInvoiceConfBean;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	/**
	 * @return the labInvoiceConfBean
	 *//*
	public LabInvoiceConfBean getLabInvoiceConfBean() {
		return labInvoiceConfBean;
	}
	*//**
	 * @param labInvoiceConfBean the labInvoiceConfBean to set
	 *//*
	public void setLabInvoiceConfBean(LabInvoiceConfBean labInvoiceConfBean) {
		this.labInvoiceConfBean = labInvoiceConfBean;
	}*/
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getVendorDate() {
		return vendorDate;
	}
	public void setVendorDate(String vendorDate) {
		this.vendorDate = vendorDate;
	}
	public List<LabInvoiceConfBean> getFiles() {
		return files;
	}
	public void setFiles(List<LabInvoiceConfBean> files) {
		this.files = files;
	}
	public String getBunkerCode() {
		return bunkerCode;
	}
	public void setBunkerCode(String bunkerCode) {
		this.bunkerCode = bunkerCode;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getBunkerconfNumber() {
		return bunkerconfNumber;
	}
	public void setBunkerconfNumber(String bunkerconfNumber) {
		this.bunkerconfNumber = bunkerconfNumber;
	}
	public String getVendor() {
		return vendor;
	}
	public void setVendor(String vendor) {
		this.vendor = vendor;
	}
	
	private List<SelectivityBean> labList;



	/**
	 * @return the labList
	 */
	public List<SelectivityBean> getLabList() {
		return labList;
	}
	/**
	 * @param labList the labList to set
	 */
	public void setLabList(List<SelectivityBean> labList) {
		this.labList = labList;
	}

}
