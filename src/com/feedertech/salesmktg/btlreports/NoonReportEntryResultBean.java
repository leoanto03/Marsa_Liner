package com.feedertech.salesmktg.btlreports;

import java.util.List;

public class NoonReportEntryResultBean {

	private NoonReportEntryBean noonReportEntryBean;
	private List<loadingTblBean> loadingTblData;
	private List<PurifierTblBean> purifierTblData;
	private List<ConsumptionTblBean> consumptionTblData;
	public boolean Success;
	private List<NoonReportEntryBean> list;
	public String message;

	private String filePath;
	private List<NoonReportEntryBean> mainList;
	private List<NoonReportEntryBean> runningHrsList;
	private List<NoonReportEntryBean> purifierList;
	private List<NoonReportEntryBean> consumptionList;

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List<NoonReportEntryBean> getMainList() {
		return mainList;
	}

	public void setMainList(List<NoonReportEntryBean> mainList) {
		this.mainList = mainList;
	}

	public List<NoonReportEntryBean> getRunningHrsList() {
		return runningHrsList;
	}

	public void setRunningHrsList(List<NoonReportEntryBean> runningHrsList) {
		this.runningHrsList = runningHrsList;
	}

	public List<NoonReportEntryBean> getPurifierList() {
		return purifierList;
	}

	public void setPurifierList(List<NoonReportEntryBean> purifierList) {
		this.purifierList = purifierList;
	}

	public List<NoonReportEntryBean> getConsumptionList() {
		return consumptionList;
	}

	public void setConsumptionList(List<NoonReportEntryBean> consumptionList) {
		this.consumptionList = consumptionList;
	}

	public List<loadingTblBean> getLoadingTblData() {
		return loadingTblData;
	}

	public void setLoadingTblData(List<loadingTblBean> loadingTblData) {
		this.loadingTblData = loadingTblData;
	}

	public List<PurifierTblBean> getPurifierTblData() {
		return purifierTblData;
	}

	public void setPurifierTblData(List<PurifierTblBean> purifierTblData) {
		this.purifierTblData = purifierTblData;
	}

	public List<ConsumptionTblBean> getConsumptionTblData() {
		return consumptionTblData;
	}

	public void setConsumptionTblData(List<ConsumptionTblBean> consumptionTblData) {
		this.consumptionTblData = consumptionTblData;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public NoonReportEntryBean getNoonReportEntryBean() {
		return noonReportEntryBean;
	}

	public void setNoonReportEntryBean(NoonReportEntryBean noonReportEntryBean) {
		this.noonReportEntryBean = noonReportEntryBean;
	}

	public boolean isSuccess() {
		return Success;
	}

	public void setSuccess(boolean success) {
		Success = success;
	}

	public List<NoonReportEntryBean> getList() {
		return list;
	}

	public void setList(List<NoonReportEntryBean> list) {
		this.list = list;
	}

}
