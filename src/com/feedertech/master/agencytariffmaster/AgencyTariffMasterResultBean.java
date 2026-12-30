package com.feedertech.master.agencytariffmaster;

import java.util.List;

public class AgencyTariffMasterResultBean {
	
	
	private String fromdatefile;
	private String todatefile;
	private String files;
	private String atmidcode;
	private Integer siNo;
	private boolean success;
	private List<AgencyTariffMasterBean> lRateControlBean;
	public String getFiles() {
		return files;
	}
	public void setFiles(String files) {
		this.files = files;
	}
	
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
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public List<AgencyTariffMasterBean> getlRateControlBean() {
		return lRateControlBean;
	}
	public void setlRateControlBean(List<AgencyTariffMasterBean> lRateControlBean) {
		this.lRateControlBean = lRateControlBean;
	}
	public String getAtmidcode() {
		return atmidcode;
	}
	public void setAtmidcode(String atmidcode) {
		this.atmidcode = atmidcode;
	}
	public Integer getSiNo() {
		return siNo;
	}
	public void setSiNo(Integer siNo) {
		this.siNo = siNo;
	}
	

}
