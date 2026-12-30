package com.feedertech.operations.loading.transhipmentloading;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TransLoadingResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	// private List<TransloadingBean> lpopupList;
	private List<TransLoadingBean> transhipmentLoading;
	private TransLoadingHeaderBean transhipmentLoadingHeader;
	private TransLoadingResultBean popUpDataList;
	private HashMap<String, ArrayList<TransLoadingBean>> lpopUpDataList;
	private List popupKeys;
	private List valueList;
	private List vesselList;
	private String vesselId;
	private List portList;
	private List voyageList;
	private List polSeqList;
	private List podSeqList;
	private List etaetdlist;
	private Integer minvaue;
	//
	private String minVessel;
	public String getMinVessel() {
		return minVessel;
	}

	public void setMinVessel(String minVessel) {
		this.minVessel = minVessel;
	}

	public String getMinVoyage() {
		return minVoyage;
	}

	public void setMinVoyage(String minVoyage) {
		this.minVoyage = minVoyage;
	}

	public String getMinEtd() {
		return minEtd;
	}

	public void setMinEtd(String minEtd) {
		this.minEtd = minEtd;
	}

	private String minVoyage;
	private String minEtd;
	//
	private List<TransLoadingBean> vesselListMin;
private String eta;
private String fromPol;
public String getEta() {
	return eta;
}

public void setEta(String eta) {
	this.eta = eta;
}

public String getEtd() {
	return etd;
}

public void setEtd(String etd) {
	this.etd = etd;
}

private String etd;
	private List genrateReportList;
	private TransLoadingResultBean transLoadingReportList;

	private String pol;
	private String pod;
	private int polSeq;
	private int podSeq;
	private String flagName;
	private String loadingIds;
	private String  bookingdtlIdforSync;

	public TransLoadingResultBean getPopUpDataList() {
		return popUpDataList;
	}

	public void setPopUpDataList(TransLoadingResultBean popUpDataList) {
		this.popUpDataList = popUpDataList;
	}

	public TransLoadingResultBean getTransLoadingReportList() {
		return transLoadingReportList;
	}

	public void setTransLoadingReportList(TransLoadingResultBean transLoadingReportList) {
		this.transLoadingReportList = transLoadingReportList;
	}

	public List getGenrateReportList() {
		return genrateReportList;
	}

	public void setGenrateReportList(List genrateReportList) {
		this.genrateReportList = genrateReportList;
	}

	public List getVesselList() {
		return vesselList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
	}

	public HashMap<String, ArrayList<TransLoadingBean>> getLpopUpDataList() {
		return lpopUpDataList;
	}

	public void setLpopUpDataList(HashMap<String, ArrayList<TransLoadingBean>> lpopUpDataList) {
		this.lpopUpDataList = lpopUpDataList;
	}

	public List getPopupKeys() {
		return popupKeys;
	}

	public void setPopupKeys(List popupKeys) {
		this.popupKeys = popupKeys;
	}

	public List getValueList() {
		return valueList;
	}

	public void setValueList(List valueList) {
		this.valueList = valueList;
	}

	public List<TransLoadingBean> getTranshipmentLoading() {
		return transhipmentLoading;
	}

	public void setTranshipmentLoading(List<TransLoadingBean> transhipmentLoading) {
		this.transhipmentLoading = transhipmentLoading;
	}

	public TransLoadingHeaderBean getTranshipmentLoadingHeader() {
		return transhipmentLoadingHeader;
	}

	public void setTranshipmentLoadingHeader(TransLoadingHeaderBean transhipmentLoadingHeader) {
		this.transhipmentLoadingHeader = transhipmentLoadingHeader;
	}

	public String getPol() {
		return pol;
	}

	public String getPod() {
		return pod;
	}

	public String getFlagName() {
		return flagName;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public int getPolSeq() {
		return polSeq;
	}

	public int getPodSeq() {
		return podSeq;
	}

	public void setPolSeq(int polSeq) {
		this.polSeq = polSeq;
	}

	public void setPodSeq(int podSeq) {
		this.podSeq = podSeq;
	}

	public void setFlagName(String flagName) {
		this.flagName = flagName;
	}

	public List getPolSeqList() {
		return polSeqList;
	}

	public void setPolSeqList(List polSeqList) {
		this.polSeqList = polSeqList;
	}

	public List getPodSeqList() {
		return podSeqList;
	}

	public void setPodSeqList(List podSeqList) {
		this.podSeqList = podSeqList;
	}

	public String getLoadingIds() {
		return loadingIds;
	}

	public void setLoadingIds(String loadingIds) {
		this.loadingIds = loadingIds;
	}

	public List getEtaetdlist() {
		return etaetdlist;
	}

	public void setEtaetdlist(List etaetdlist) {
		this.etaetdlist = etaetdlist;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public List<TransLoadingBean> getVesselListMin() {
		return vesselListMin;
	}

	public void setVesselListMin(List<TransLoadingBean> vesselListMin) {
		this.vesselListMin = vesselListMin;
	}

	public Integer getMinvaue() {
		return minvaue;
	}

	public void setMinvaue(Integer minvaue) {
		this.minvaue = minvaue;
	}

	public String getFromPol() {
		return fromPol;
	}

	public void setFromPol(String fromPol) {
		this.fromPol = fromPol;
	}

	public String getBookingdtlIdforSync() {
		return bookingdtlIdforSync;
	}

	public void setBookingdtlIdforSync(String bookingdtlIdforSync) {
		this.bookingdtlIdforSync = bookingdtlIdforSync;
	}

}