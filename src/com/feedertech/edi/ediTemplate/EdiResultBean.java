package com.feedertech.edi.ediTemplate;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class EdiResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private String vessel;
	private String voyage;
	private String sailingDate;
	private String port;
	private String polSeq;

	
	private List<EdiBean> lEdiBean;
	
	private List<EdiBean> bapileList;
	
	private List<EdiBean> dpaList;
	
	private List<String> missingDpaCont;
	
	private List<String> missingBaplieCont;
	
	public List<EdiBean> getBapileList() {
		return bapileList;
	}

	public void setBapileList(List<EdiBean> bapileList) {
		this.bapileList = bapileList;
	}

	public List<EdiBean> getDpaList() {
		return dpaList;
	}

	public void setDpaList(List<EdiBean> dpaList) {
		this.dpaList = dpaList;
	}

	
	
	

	public List<EdiBean> getlEdiBean() {
		return lEdiBean;
	}

	public void setlEdiBean(List<EdiBean> lEdiBean) {
		this.lEdiBean = lEdiBean;
	}

	public List<String> getMissingDpaCont() {
		return missingDpaCont;
	}

	public void setMissingDpaCont(List<String> missingDpaCont) {
		this.missingDpaCont = missingDpaCont;
	}

	public List<String> getMissingBaplieCont() {
		return missingBaplieCont;
	}

	public void setMissingBaplieCont(List<String> missingBaplieCont) {
		this.missingBaplieCont = missingBaplieCont;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getPolSeq() {
		return polSeq;
	}

	public void setPolSeq(String polSeq) {
		this.polSeq = polSeq;
	}


	
	
}
