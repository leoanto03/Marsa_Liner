package com.feedertech.mobileApp;

import java.util.List;

public class CompleteListBean {
	
	private String id;
	
	private String text;
	
	private MobileAppBean customerDetails;
	
	private List<PortPayerBean> listOfPayers;
	
	private List<PortISOPayerBean> listOfPayersISO;
	
	private List<CommentsBean> commentsList; 
	
	private PortChartBean portChartBean;
	
	private PortChartBean portIsoChartBean;
	
	public PortChartBean getPortChartBean() {
		return portChartBean;
	}

	public void setPortChartBean(PortChartBean portChartBean) {
		this.portChartBean = portChartBean;
	}

	public PortChartBean getPortIsoChartBean() {
		return portIsoChartBean;
	}

	public void setPortIsoChartBean(PortChartBean portIsoChartBean) {
		this.portIsoChartBean = portIsoChartBean;
	}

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

	public MobileAppBean getCustomerDetails() {
		return customerDetails;
	}

	public void setCustomerDetails(MobileAppBean customerDetails) {
		this.customerDetails = customerDetails;
	}

	public List<PortPayerBean> getListOfPayers() {
		return listOfPayers;
	}

	public void setListOfPayers(List<PortPayerBean> listOfPayers) {
		this.listOfPayers = listOfPayers;
	}

	public List<PortISOPayerBean> getListOfPayersISO() {
		return listOfPayersISO;
	}

	public void setListOfPayersISO(List<PortISOPayerBean> listOfPayersISO) {
		this.listOfPayersISO = listOfPayersISO;
	}

	public List<CommentsBean> getCommentsList() {
		return commentsList;
	}

	public void setCommentsList(List<CommentsBean> commentsList) {
		this.commentsList = commentsList;
	}

	

}
