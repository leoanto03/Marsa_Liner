package com.feedertech.commercial.bunkerPlatt;

import java.sql.Date;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.dashboardscreen.ChartBean;

public class BunkerPlattsResultBean extends BasicResultBean {
	private List<BunkerPlatts> dataList;
	private List<BunkerPlattsBean> newDataList;
	private List<BunkerPlatts> PsaList;

	private String lowsulpharQty;
	private String fromdate;
	private String daily;
	private Date date;
	private String aefuj;

	private List searchlist;
	private List avglist;
	private List<BunkerPlatts> headerList;
	private String fileName;
	private String filePath;


	private List<BunkerPlatts> dataListME;
	private List<BunkerPlatts> portStatusME;
	private List<BunkerPlatts> dataListAP;
	private List<BunkerPlatts> portStatusAP;
	private List<BunkerPlattsBeanEurope> dataListEurope;
	private List<BunkerPlatts> portStatusEurope;
	private List<BunkerPlattsBeanAmerica> dataListAmerica;
	private List<BunkerPlatts> portStatusAmerica;
	
	public List<BunkerPlatts> getDataListME() {
		return dataListME;
	}

	public void setDataListME(List<BunkerPlatts> dataListME) {
		this.dataListME = dataListME;
	}

	public List<BunkerPlatts> getPortStatusME() {
		return portStatusME;
	}

	public void setPortStatusME(List<BunkerPlatts> portStatusME) {
		this.portStatusME = portStatusME;
	}

	public List<BunkerPlatts> getDataListAP() {
		return dataListAP;
	}

	public void setDataListAP(List<BunkerPlatts> dataListAP) {
		this.dataListAP = dataListAP;
	}

	public List<BunkerPlatts> getPortStatusAP() {
		return portStatusAP;
	}

	public void setPortStatusAP(List<BunkerPlatts> portStatusAP) {
		this.portStatusAP = portStatusAP;
	}

	public List<BunkerPlattsBeanEurope> getDataListEurope() {
		return dataListEurope;
	}

	public void setDataListEurope(List<BunkerPlattsBeanEurope> dataListEurope) {
		this.dataListEurope = dataListEurope;
	}

	public List<BunkerPlatts> getPortStatusEurope() {
		return portStatusEurope;
	}

	public void setPortStatusEurope(List<BunkerPlatts> portStatusEurope) {
		this.portStatusEurope = portStatusEurope;
	}

	public List<BunkerPlattsBeanAmerica> getDataListAmerica() {
		return dataListAmerica;
	}

	public void setDataListAmerica(List<BunkerPlattsBeanAmerica> dataListAmerica) {
		this.dataListAmerica = dataListAmerica;
	}

	public List<BunkerPlatts> getPortStatusAmerica() {
		return portStatusAmerica;
	}

	public void setPortStatusAmerica(List<BunkerPlatts> portStatusAmerica) {
		this.portStatusAmerica = portStatusAmerica;
	}

	public List<BunkerPlattsBean> getNewDataList() {
		return newDataList;
	}

	public void setNewDataList(List<BunkerPlattsBean> newDataList) {
		this.newDataList = newDataList;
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

	public List getSearchlist() {
		return searchlist;
	}

	public void setSearchlist(List searchlist) {
		this.searchlist = searchlist;
	}

	public List getAvglist() {
		return avglist;
	}

	public void setAvglist(List avglist) {
		this.avglist = avglist;
	}

	public List<BunkerPlatts> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<BunkerPlatts> headerList) {
		this.headerList = headerList;
	}

	public List<BunkerPlatts> getPsaList() {
		return PsaList;
	}

	public void setPsaList(List<BunkerPlatts> psaList) {
		PsaList = psaList;
	}

	public String getAefuj() {
		return aefuj;
	}

	public void setAefuj(String aefuj) {
		this.aefuj = aefuj;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date datt) {
		this.date = datt;
	}

	public String getLowsulpharQty() {
		return lowsulpharQty;
	}

	public void setLowsulpharQty(String lowsulpharQty) {
		this.lowsulpharQty = lowsulpharQty;
	}

	public String getFromdate() {
		return fromdate;
	}

	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}

	private String weekly;

	public String getDaily() {
		return daily;
	}

	public void setDaily(String daily) {
		this.daily = daily;
	}

	public String getWeekly() {
		return weekly;
	}

	public void setWeekly(String weekly) {
		this.weekly = weekly;
	}

	private ChartBean chartBean;
	private boolean success;

	public ChartBean getChartBean() {
		return chartBean;
	}

	public void setChartBean(ChartBean chartBean) {
		this.chartBean = chartBean;
	}

	@Override
	public boolean isSuccess() {
		return success;
	}

	@Override
	public void setSuccess(boolean success) {
		this.success = success;
	}

	public BunkerPlatts getBunkerPlatts() {
		return BunkerPlatts;
	}

	public void setBunkerPlatts(BunkerPlatts bunkerPlatts) {
		BunkerPlatts = bunkerPlatts;
	}

	private BunkerPlatts BunkerPlatts;

	public List<BunkerPlatts> getDataList() {
		return dataList;
	}

	public void setDataList(List<BunkerPlatts> dataList) {
		this.dataList = dataList;
	}

}
