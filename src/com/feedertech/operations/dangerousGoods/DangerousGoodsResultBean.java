package com.feedertech.operations.dangerousGoods;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DangerousGoodsResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<DangerousGoodsBean> lBillOfLaddingResultBean;
	private List<DangerousGoodsBean> shipperList;
	private List<DangerousGoodsBean> blnoList;
	private List<DangerousGoodsFileUploadBean> DangerousGoodsFileUploadBeanList;
	
	private List<DangerousGoodsTktBean> tktList;
	private List<DGstatisticsBean> apr_reject_list;
	private List<DGstatisticsBean> avgtatperUsr;
	private List<DangerousGoodsTktBean> countList;
	private List<DangerousGoodsTktBean> followDetails;
	private List<DGstatisticsBean> dgSatsLineGrp;
	private List<DGstatisticsBean> dgSatsUserGrp;

	private String dgNo;
	private String avgtat;
	private Integer noofexceed24;
	
	private String dgtkNo;
	private String fileName;
	private Integer testVal;

	
	public DangerousGoodsBean setEditData;
	
	private List<DangerousGoodsBean> files;
	private List<String> errorList;
	

	
	public List<DangerousGoodsBean> getFiles() {
		return files;
	}

	public void setFiles(List<DangerousGoodsBean> files) {
		this.files = files;
	}

	public List<DangerousGoodsFileUploadBean> getDangerousGoodsFileUploadBeanList() {
		return DangerousGoodsFileUploadBeanList;
	}

	public void setDangerousGoodsFileUploadBeanList(List<DangerousGoodsFileUploadBean> dangerousGoodsFileUploadBeanList) {
		DangerousGoodsFileUploadBeanList = dangerousGoodsFileUploadBeanList;
	}

	public String getDgNo() {
		return dgNo;
	}

	public void setDgNo(String dgNo) {
		this.dgNo = dgNo;
	}

	public DangerousGoodsBean getSetEditData() {
		return setEditData;
	}

	public void setSetEditData(DangerousGoodsBean setEditData) {
		this.setEditData = setEditData;
	}

	public void setlBillOfLaddingResultBean(List<DangerousGoodsBean> lBillOfLaddingResultBean) {
		this.lBillOfLaddingResultBean = lBillOfLaddingResultBean;
	}

	public List<DangerousGoodsBean> getlBillOfLaddingResultBean() {
		return lBillOfLaddingResultBean;
	}

	public List<DangerousGoodsBean> getShipperList() {
		return shipperList;
	}

	public void setShipperList(List<DangerousGoodsBean> shipperList) {
		this.shipperList = shipperList;
	}

	public List<DangerousGoodsBean> getBlnoList() {
		return blnoList;
	}

	public void setBlnoList(List<DangerousGoodsBean> blnoList) {
		this.blnoList = blnoList;
	}

	public List<String> getErrorList() {
		return errorList;
	}

	public void setErrorList(List<String> errorList) {
		this.errorList = errorList;
	}

	public List<DangerousGoodsTktBean> getTktList() {
		return tktList;
	}

	public void setTktList(List<DangerousGoodsTktBean> tktList) {
		this.tktList = tktList;
	}

	public String getDgtkNo() {
		return dgtkNo;
	}

	public void setDgtkNo(String dgtkNo) {
		this.dgtkNo = dgtkNo;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public List<DGstatisticsBean> getApr_reject_list() {
		return apr_reject_list;
	}

	public void setApr_reject_list(List<DGstatisticsBean> apr_reject_list) {
		this.apr_reject_list = apr_reject_list;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getAvgtat() {
		return avgtat;
	}

	public void setAvgtat(String avgtat) {
		this.avgtat = avgtat;
	}

	public Integer getNoofexceed24() {
		return noofexceed24;
	}

	public void setNoofexceed24(Integer noofexceed24) {
		this.noofexceed24 = noofexceed24;
	}

	public List<DGstatisticsBean> getAvgtatperUsr() {
		return avgtatperUsr;
	}

	public void setAvgtatperUsr(List<DGstatisticsBean> avgtatperUsr) {
		this.avgtatperUsr = avgtatperUsr;
	}

	public List<DangerousGoodsTktBean> getCountList() {
		return countList;
	}

	public void setCountList(List<DangerousGoodsTktBean> countList) {
		this.countList = countList;
	}

	public List<DangerousGoodsTktBean> getFollowDetails() {
		return followDetails;
	}

	public void setFollowDetails(List<DangerousGoodsTktBean> followDetails) {
		this.followDetails = followDetails;
	}

	public Integer getTestVal() {
		return testVal;
	}

	public void setTestVal(Integer testVal) {
		this.testVal = testVal;
	}

	public List<DGstatisticsBean> getDgSatsLineGrp() {
		return dgSatsLineGrp;
	}

	public void setDgSatsLineGrp(List<DGstatisticsBean> dgSatsLineGrp) {
		this.dgSatsLineGrp = dgSatsLineGrp;
	}

	public List<DGstatisticsBean> getDgSatsUserGrp() {
		return dgSatsUserGrp;
	}

	public void setDgSatsUserGrp(List<DGstatisticsBean> dgSatsUserGrp) {
		this.dgSatsUserGrp = dgSatsUserGrp;
	}

}
