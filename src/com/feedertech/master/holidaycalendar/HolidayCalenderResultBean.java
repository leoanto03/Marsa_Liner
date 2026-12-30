package com.feedertech.master.holidaycalendar;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class HolidayCalenderResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private List<HolidayCalenderBean> lBunkerRequest;
	
	private List<HolidayCalenderBean> holidayList;
	
	private String holidayMessage;
	

	public String getHolidayMessage() {
		return holidayMessage;
	}

	public void setHolidayMessage(String holidayMessage) {
		this.holidayMessage = holidayMessage;
	}

	public List<HolidayCalenderBean> getHolidayList() {
		return holidayList;
	}

	public void setHolidayList(List<HolidayCalenderBean> holidayList) {
		this.holidayList = holidayList;
	}

	private HolidayCalenderBean objBunkerBean;

	public List<HolidayCalenderBean> getlBunkerRequest() {
		return lBunkerRequest;
	}

	public void setlBunkerRequest(List<HolidayCalenderBean> lBunkerRequest) {
		this.lBunkerRequest = lBunkerRequest;
	}

	public HolidayCalenderBean getObjBunkerBean() {
		return objBunkerBean;
	}

	public void setObjBunkerBean(HolidayCalenderBean objBunkerBean) {
		this.objBunkerBean = objBunkerBean;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}
