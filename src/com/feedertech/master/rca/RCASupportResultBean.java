package com.feedertech.master.rca;

import java.util.List;

import com.feedertech.master.ITSupport.ITSupportBean;
import com.feedertech.master.distance.DistanceBean;

public class RCASupportResultBean {

	private String AutoGenissueId;

	private List<String> listString;

	public RCASupportBean supportBean;

	private List<RCASupportBean> lRCASupportBean;

	public RCASupportBean getSupportBean() {
		return supportBean;
	}

	public void setSupportBean(RCASupportBean supportBean) {
		this.supportBean = supportBean;
	}

	public List<String> getListString() {
		return listString;
	}

	public void setListString(List<String> listString) {
		this.listString = listString;
	}

	public String getAutoGenissueId() {
		return AutoGenissueId;
	}

	public void setAutoGenissueId(String autoGenissueId) {
		AutoGenissueId = autoGenissueId;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<RCASupportBean> getlRCASupportBean() {
		return lRCASupportBean;
	}

	public void setlRCASupportBean(List<RCASupportBean> lRCASupportBean) {
		this.lRCASupportBean = lRCASupportBean;
	}

	public List<RCASupportBean> getTab1List() {
		return tab1List;
	}

	public void setTab1List(List<RCASupportBean> tab1List) {
		this.tab1List = tab1List;
	}

	public List<RCASupportBean> getTab2List() {
		return tab2List;
	}

	public void setTab2List(List<RCASupportBean> tab2List) {
		this.tab2List = tab2List;
	}

	public List<RCASupportBean> getTab3List() {
		return tab3List;
	}

	public void setTab3List(List<RCASupportBean> tab3List) {
		this.tab3List = tab3List;
	}

	public List<RCASupportBean> getTab4List() {
		return tab4List;
	}

	public void setTab4List(List<RCASupportBean> tab4List) {
		this.tab4List = tab4List;
	}

	public List<RCASupportBean> getTab5List() {
		return tab5List;
	}

	public void setTab5List(List<RCASupportBean> tab5List) {
		this.tab5List = tab5List;
	}

	public List<RCASupportBean> getTab6List() {
		return tab6List;
	}

	public void setTab6List(List<RCASupportBean> tab6List) {
		this.tab6List = tab6List;
	}

	public List<RCASupportBean> getTb1_files() {
		return tb1_files;
	}

	public void setTb1_files(List<RCASupportBean> tb1_files) {
		this.tb1_files = tb1_files;
	}

	public List<RCASupportBean> getTb2_files() {
		return tb2_files;
	}

	public void setTb2_files(List<RCASupportBean> tb2_files) {
		this.tb2_files = tb2_files;
	}

	public List<RCASupportBean> getTb4_files() {
		return tb4_files;
	}

	public void setTb4_files(List<RCASupportBean> tb4_files) {
		this.tb4_files = tb4_files;
	}

	public List<RCASupportBean> getTb5_files() {
		return tb5_files;
	}

	public void setTb5_files(List<RCASupportBean> tb5_files) {
		this.tb5_files = tb5_files;
	}

	private boolean success;
	private String message;

	private List<RCASupportBean> tab1List;
	private List<RCASupportBean> tab2List;
	private List<RCASupportBean> tab3List;
	private List<RCASupportBean> tab4List;
	private List<RCASupportBean> tab5List;
	private List<RCASupportBean> tab6List;
	
	private List<RCASupportBean> tb1_files;
	private List<RCASupportBean> tb2_files;
	private List<RCASupportBean> tb4_files;
	private List<RCASupportBean> tb5_files;

	private List<RunningVoyageBean> runningVoyageList;
	
	public List<RunningVoyageBean> getRunningVoyageList() {
		return runningVoyageList;
	}

	public void setRunningVoyageList(List<RunningVoyageBean> runningVoyageList) {
		this.runningVoyageList = runningVoyageList;
	}
}
