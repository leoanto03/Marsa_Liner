package com.feedertech.commercial.spca.spcareport;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SpcaReportResultBean extends BasicResultBean {
private ArrayList<SpcaReportBean> spcaReportBean;
	
	private List<SpcaReportBeanDtl> lSpcaReportBeanDtl;
	
	private List<SpcaReportBean> voyageList;

	public ArrayList<SpcaReportBean> getSpcaReportBean() {
		return spcaReportBean;
	}

	public void setSpcaReportBean(ArrayList<SpcaReportBean> spcaReportBean) {
		this.spcaReportBean = spcaReportBean;
		
	}

	public List<SpcaReportBeanDtl> getlSpcaReportBeanDtl() {
		return lSpcaReportBeanDtl;
	}

	public void setlSpcaReportBeanDtl(List<SpcaReportBeanDtl> lSpcaReportBeanDtl) {
		this.lSpcaReportBeanDtl = lSpcaReportBeanDtl;
	}

	public List<SpcaReportBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<SpcaReportBean> voyageList) {
		this.voyageList = voyageList;
	}
	
	

}
