package com.feedertech.operations.vesselreport.tdrMlo;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TdrMlosResultBean extends BasicResultBean {
	
	private TdrMlosBean tdrmloBean;

	private TdrMlosReportBeanDtl tdrmloReportBeanDtl;

	private List<TdrMlosReportBeanDtl> ltdrmloReportBeanDtl;

	private boolean check;

	public TdrMlosBean getTdrmloBean() {
		return tdrmloBean;
	}

	public void setTdrmloBean(TdrMlosBean tdrmloBean) {
		this.tdrmloBean = tdrmloBean;
	}

	public TdrMlosReportBeanDtl getTdrmloReportBeanDtl() {
		return tdrmloReportBeanDtl;
	}

	public void setTdrmloReportBeanDtl(TdrMlosReportBeanDtl tdrmloReportBeanDtl) {
		this.tdrmloReportBeanDtl = tdrmloReportBeanDtl;
	}

	public List<TdrMlosReportBeanDtl> getLtdrmloReportBeanDtl() {
		return ltdrmloReportBeanDtl;
	}

	public void setLtdrmloReportBeanDtl(List<TdrMlosReportBeanDtl> ltdrmloReportBeanDtl) {
		this.ltdrmloReportBeanDtl = ltdrmloReportBeanDtl;
	}

	public boolean isCheck() {
		return check;
	}

	public void setCheck(boolean check) {
		this.check = check;
	}
	
	
	

}
