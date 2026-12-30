package com.feedertech.reports.finance.staffLedger;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class StaffLedgerResultBean extends BasicResultBean {

	private List<StaffLedgerBean> lStaffLedger;

	private StaffLedgerBean objStaffLedger;

	public List<StaffLedgerBean> getlStaffLedger() {
		return lStaffLedger;
	}

	public void setlStaffLedger(List<StaffLedgerBean> lStaffLedger) {
		this.lStaffLedger = lStaffLedger;
	}

	public StaffLedgerBean getObjStaffLedger() {
		return objStaffLedger;
	}

	public void setObjStaffLedger(StaffLedgerBean objStaffLedger) {
		this.objStaffLedger = objStaffLedger;
	}

}
