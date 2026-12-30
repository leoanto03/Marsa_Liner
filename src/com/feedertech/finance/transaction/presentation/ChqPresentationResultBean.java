package com.feedertech.finance.transaction.presentation;

import java.util.ArrayList;
import java.util.List;

public class ChqPresentationResultBean {

	private List<ChqPresentationBean> swapMasterList = new ArrayList<>();
	private boolean success;
	private String sReceiptCode;
	
	private List<ChqPresentationBean> chqListEx = new ArrayList<>();

	
	

	public String getsReceiptCode() {
		return sReceiptCode;
	}

	public void setsReceiptCode(String sReceiptCode) {
		this.sReceiptCode = sReceiptCode;
	}

	public List<ChqPresentationBean> getSwapMasterList() {
		return swapMasterList;
	}

	public void setSwapMasterList(List<ChqPresentationBean> swapMasterList) {
		this.swapMasterList = swapMasterList;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<ChqPresentationBean> getChqListEx() {
		return chqListEx;
	}

	public void setChqListEx(List<ChqPresentationBean> chqListEx) {
		this.chqListEx = chqListEx;
	}

}
