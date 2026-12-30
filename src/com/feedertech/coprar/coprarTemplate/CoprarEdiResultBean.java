package com.feedertech.coprar.coprarTemplate;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CoprarEdiResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
	
	
	private List<CoprarEdiBean>coprarList;
	
	
	public List getVoyageList() {
		return voyageList;
	}

	public List<CoprarEdiBean> getCoprarList() {
		return coprarList;
	}

	public void setCoprarList(List<CoprarEdiBean> coprarList) {
		this.coprarList = coprarList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public List<CoprarEdiBean> getEdiList() {
		return ediList;
	}

	public void setEdiList(List<CoprarEdiBean> ediList) {
		this.ediList = ediList;
	}

	private List voyageList;
	
	private List<CoprarEdiBean> lhdrList;
	
	
	private List<CoprarEdiBean> ldtlList;
	
	

   private List<CoprarEdiBean> dishdrList;
	
	
	private List<CoprarEdiBean> disdtlList;
	
	
	
	
	
	public List<CoprarEdiBean> getDishdrList() {
		return dishdrList;
	}

	public void setDishdrList(List<CoprarEdiBean> dishdrList) {
		this.dishdrList = dishdrList;
	}

	public List<CoprarEdiBean> getDisdtlList() {
		return disdtlList;
	}

	public void setDisdtlList(List<CoprarEdiBean> disdtlList) {
		this.disdtlList = disdtlList;
	}

	public List<CoprarEdiBean> getLhdrList() {
		return lhdrList;
	}

	public void setLhdrList(List<CoprarEdiBean> lhdrList) {
		this.lhdrList = lhdrList;
	}

	public List<CoprarEdiBean> getLdtlList() {
		return ldtlList;
	}

	public void setLdtlList(List<CoprarEdiBean> ldtlList) {
		this.ldtlList = ldtlList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	private List<CoprarEdiBean> ediList;

	private List voyagePolList;

	private List voyagePodList;
	
	public String getFullPath() {
		return fullPath;
	}

	public void setFullPath(String fullPath) {
		this.fullPath = fullPath;
	}

	private String fullPath;

	

	public List getVoyagePodList() {
		return voyagePodList;
	}

	public void setVoyagePodList(List voyagePodList) {
		this.voyagePodList = voyagePodList;
	}

	public List getVoyagePolList() {
		return voyagePolList;
	}

	public void setVoyagePolList(List voyagePolList) {
		this.voyagePolList = voyagePolList;
	}

	private List<CoprarEdiBean> lEdiBean;
	
	private List<String> missingDpaCont;
	
	private List<String> missingBaplieCont;

	public List<CoprarEdiBean> getlEdiBean() {
		return lEdiBean;
	}

	public void setlEdiBean(List<CoprarEdiBean> lEdiBean) {
		this.lEdiBean = lEdiBean;
	}

	public List<String> getMissingDpaCont() {
		return missingDpaCont;
	}

	public void setMissingDpaCont(List<String> missingDpaCont) {
		this.missingDpaCont = missingDpaCont;
	}

	public List<String> getMissingBaplieCont() {
		return missingBaplieCont;
	}

	public void setMissingBaplieCont(List<String> missingBaplieCont) {
		this.missingBaplieCont = missingBaplieCont;
	}

}
