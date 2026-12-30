package com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.BasicResultBean;

public class BunkerSurveyorResultBean extends BasicResultBean{

	private boolean poExistCond;
	
	
	
	public boolean isPoExistCond() {
		return poExistCond;
	}


	public void setPoExistCond(boolean poExistCond) {
		this.poExistCond = poExistCond;
	}


	private List<BunkerSurveyorBean> dataList;
	
	private List<CommonUtilityBean> lCommonUtilityBean;
	public List<BunkerSurveyorBean> getDataList() {
		return dataList;
	}


	public List<CommonUtilityBean> getlCommonUtilityBean() {
		return lCommonUtilityBean;
	}


	public void setlCommonUtilityBean(List<CommonUtilityBean> lCommonUtilityBean) {
		this.lCommonUtilityBean = lCommonUtilityBean;
	}


	public void setDataList(List<BunkerSurveyorBean> dataList) {
		this.dataList = dataList;
	}


	public BunkerSurveyorBean getBunkerSurveyorBean() {
		return BunkerSurveyorBean;
	}


	public void setBunkerSurveyorBean(BunkerSurveyorBean bunkerSurveyorBean) {
		BunkerSurveyorBean = bunkerSurveyorBean;
	}


	private BunkerSurveyorBean BunkerSurveyorBean;
	private String    type;
	private String     voyage;
	private String    vessel;
	private String    surveyorDate;
	private List<BunkerSurveyorBean> files;
	
	
	public List<BunkerSurveyorBean> getFiles() {
		return files;
	}


	public void setFiles(List<BunkerSurveyorBean> files) {
		this.files = files;
	}


	public String getRemarks() {
		return remarks;
	}


	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	private String bunkerCode;
	private String remarks;
	public String getBunkerCode() {
		return bunkerCode;
	}
	public void setBunkerCode(String bunkerCode) {
		this.bunkerCode = bunkerCode;
	}
	public String getSurveyorDate() {
		return surveyorDate;
	}
	public void setSurveyorDate(String surveyorDate) {
		this.surveyorDate = surveyorDate;
	}
	private String     port ;
	private String     bunkerconfNumber ;
	private String    surveyor ;
	private boolean success;
	@Override
	public boolean isSuccess() {
		return success;
	}
	@Override
	public void setSuccess(boolean success) {
		this.success = success;
	}
	@Override
	public String getType() {
		return type;
	}
	@Override
	public void setType(String type) {
		this.type = type;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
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
	public String getSurveyor() {
		return surveyor;
	}
	public void setSurveyor(String surveyor) {
		this.surveyor = surveyor;
	}
	public String getSurveyFee() {
		return surveyFee;
	}
	public void setSurveyFee(String surveyFee) {
		this.surveyFee = surveyFee;
	}
	private String    surveyFee ;
}
