package com.feedertech.master.porttariffmaster;

import java.util.List;

public class PortTariffMasterResultBean {
	
	private String fromdatefile;
	private String todatefile;
	private String files;
	private String ptmidcode;
	private Integer siNo;
	private boolean success;
	private List<PortTariffMasterBean> lRateControlBean;
	
	
	public String getFromdatefile() {
		return fromdatefile;
	}
	public void setFromdatefile(String fromdatefile) {
		this.fromdatefile = fromdatefile;
	}
	public String getTodatefile() {
		return todatefile;
	}
	public void setTodatefile(String todatefile) {
		this.todatefile = todatefile;
	}
	public String getFiles() {
		return files;
	}
	public void setFiles(String files) {
		this.files = files;
	}
	public String getPtmidcode() {
		return ptmidcode;
	}
	public void setPtmidcode(String ptmidcode) {
		this.ptmidcode = ptmidcode;
	}
	public Integer getSiNo() {
		return siNo;
	}
	public void setSiNo(Integer siNo) {
		this.siNo = siNo;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public List<PortTariffMasterBean> getlRateControlBean() {
		return lRateControlBean;
	}
	public void setlRateControlBean(List<PortTariffMasterBean> lRateControlBean) {
		this.lRateControlBean = lRateControlBean;
	}

}
