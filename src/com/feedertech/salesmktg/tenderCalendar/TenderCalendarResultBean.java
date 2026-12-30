package com.feedertech.salesmktg.tenderCalendar;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TenderCalendarResultBean  extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<TenderCalendarBean> tenderCalendarList;
	private TenderCalendarBean tenderCalendarBean;
	public List<TenderCalendarBean> getTenderCalendarList() {
		return tenderCalendarList;
	}

	public void setTenderCalendarList(List<TenderCalendarBean> tenderCalendarList) {
		this.tenderCalendarList = tenderCalendarList;
	}

	public TenderCalendarBean getTenderCalendarBean() {
		return tenderCalendarBean;
	}

	public void setTenderCalendarBean(TenderCalendarBean tenderCalendarBean) {
		this.tenderCalendarBean = tenderCalendarBean;
	}
}
