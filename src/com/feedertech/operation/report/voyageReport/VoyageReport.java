package com.feedertech.operation.report.voyageReport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VoyageReport extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private String id;
	private String text;
	private double noofmoves;
	private List<Object> linechartdata;
	private String port;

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

	public double getNoofmoves() {
		return noofmoves;
	}

	public void setNoofmoves(double noofmoves) {
		this.noofmoves = noofmoves;
	}

	public List<Object> getLinechartdata() {
		return linechartdata;
	}

	public void setLinechartdata(List<Object> linechartdata) {
		this.linechartdata = linechartdata;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

}