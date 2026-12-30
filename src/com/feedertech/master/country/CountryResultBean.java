package com.feedertech.master.country;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import com.feedertech.common.util.BasicResultBean;

public class CountryResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<CountryBean> lCountryBean;
	private String querycheck;
	private  List<Map<String, Object>>  lgllist;

	

	public String getQuerycheck() {
		return querycheck;
	}

	public void setQuerycheck(String querycheck) {
		this.querycheck = querycheck;
	}

	public List<Map<String, Object>> getLgllist() {
		return lgllist;
	}

	public void setLgllist(List<Map<String, Object>> lgllist) {
		this.lgllist = lgllist;
	}

	public List<CountryBean> getlCountryBean() {
		return lCountryBean;
	}

	public void setlCountryBean(List<CountryBean> lCountryBean) {
		this.lCountryBean = lCountryBean;
	}
}
