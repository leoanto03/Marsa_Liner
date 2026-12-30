package com.feedertech.salesmktg.reports.voyagepl;

import com.feedertech.common.util.BasicResultBean;

public class VoyagePL extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private String id;
	private String text;
	private String vessel;
	private String voyageNo;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

}
