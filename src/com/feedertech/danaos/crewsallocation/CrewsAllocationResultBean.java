package com.feedertech.danaos.crewsallocation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CrewsAllocationResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	List<CrewsAllocationBean> lCrewsAllocationBean;

	public List<CrewsAllocationBean> getlCrewsAllocationBean() {
		return lCrewsAllocationBean;
	}

	public void setlCrewsAllocationBean(List<CrewsAllocationBean> lCrewsAllocationBean) {
		this.lCrewsAllocationBean = lCrewsAllocationBean;
	}
	public List<CrewsAllocationBean> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<CrewsAllocationBean> searchList) {
		this.searchList = searchList;
	}
	private List<CrewsAllocationBean> searchList;

}
