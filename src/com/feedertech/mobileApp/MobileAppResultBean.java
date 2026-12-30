package com.feedertech.mobileApp;

import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.voyage.scheduleVoyage.VoyageScheduleDtlBean;

public class MobileAppResultBean  extends BasicResultBean {

	/**
	 * 
	 */
	private String message;
	
	private boolean success;
	
	private String empName;
	
	private String userCreatedBy;

	private List<SelectivityBean> customerList;
	
	private MobileAppBean customerDetails;
	
	private PortChartBean portChartBean;
	
	private UserDetail UserDetail;
	
	private boolean registered;
	
	private PortChartBean portIsoChartBean;
	
	private List<SelectivityBean> portList;
	
	private List<SelectivityBean> portIsoList;
	
	private List<PortPayerBean> listOfPayers;
	
	private List<PortISOPayerBean> listOfPayersISO;
	
	private List<CommentsBean> commentsList;
	
	private List<CompleteListBean> overAllDetailsOfCustomer;
	
	private List<SelectivityBean> employeeList;
	
	private List<NotificationBean> notificationList;
	
	private List<VoyageScheduleDtlBean> scheduleVoyageList;
	
	private List<MobileAppBean> scheduleDetails;
	
	public List<NotificationBean> getNotificationList() {
		return notificationList;
	}

	public void setNotificationList(List<NotificationBean> notificationList) {
		this.notificationList = notificationList;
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

	

	@Override
	public String getMessage() {
		return message;
	}

	@Override
	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public boolean isSuccess() {
		return success;
	}

	@Override
	public void setSuccess(boolean success) {
		this.success = success;
	}
	
	public List<SelectivityBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<SelectivityBean> customerList) {
		this.customerList = customerList;
	}

	public MobileAppBean getCustomerDetails() {
		return customerDetails;
	}

	public void setCustomerDetails(MobileAppBean customerDetails) {
		this.customerDetails = customerDetails;
	}

	public List<SelectivityBean> getPortList() {
		return portList;
	}

	public void setPortList(List<SelectivityBean> portList) {
		this.portList = portList;
	}

	public List<CommentsBean> getCommentsList() {
		return commentsList;
	}

	public void setCommentsList(List<CommentsBean> commentsList) {
		this.commentsList = commentsList;
	}

	public List<SelectivityBean> getPortIsoList() {
		return portIsoList;
	}

	public void setPortIsoList(List<SelectivityBean> portIsoList) {
		this.portIsoList = portIsoList;
	}

	public List<CompleteListBean> getOverAllDetailsOfCustomer() {
		return overAllDetailsOfCustomer;
	}

	public void setOverAllDetailsOfCustomer(List<CompleteListBean> overAllDetailsOfCustomer) {
		this.overAllDetailsOfCustomer = overAllDetailsOfCustomer;
	}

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

	public List<SelectivityBean> getEmployeeList() {
		return employeeList;
	}

	public void setEmployeeList(List<SelectivityBean> employeeList) {
		this.employeeList = employeeList;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public List<VoyageScheduleDtlBean> getScheduleVoyageList() {
		return scheduleVoyageList;
	}

	public void setScheduleVoyageList(List<VoyageScheduleDtlBean> scheduleVoyageList) {
		this.scheduleVoyageList = scheduleVoyageList;
	}

	public List<MobileAppBean> getScheduleDetails() {
		return scheduleDetails;
	}

	public void setScheduleDetails(List<MobileAppBean> scheduleDetails) {
		this.scheduleDetails = scheduleDetails;
	}

	public UserDetail getUserDetail() {
		return UserDetail;
	}

	public void setUserDetail(UserDetail userDetail) {
		UserDetail = userDetail;
	}

	public boolean isRegistered() {
		return registered;
	}

	public void setRegistered(boolean registered) {
		this.registered = registered;
	}

	public String getUserCreatedBy() {
		return userCreatedBy;
	}

	public void setUserCreatedBy(String userCreatedBy) {
		this.userCreatedBy = userCreatedBy;
	}

	

}
