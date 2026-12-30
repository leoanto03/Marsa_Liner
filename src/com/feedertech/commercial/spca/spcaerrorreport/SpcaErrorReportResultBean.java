package com.feedertech.commercial.spca.spcaerrorreport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SpcaErrorReportResultBean extends BasicResultBean{
	
	
	private List<spcaErrorReportBeanDtl> lSpcaErrorReportBeanDtl;

	public List<spcaErrorReportBeanDtl> getlSpcaErrorReportBeanDtl() {
		return lSpcaErrorReportBeanDtl;
	}

	public void setlSpcaErrorReportBeanDtl(List<spcaErrorReportBeanDtl> lSpcaErrorReportBeanDtl) {
		this.lSpcaErrorReportBeanDtl = lSpcaErrorReportBeanDtl;
	}

	
	

}
