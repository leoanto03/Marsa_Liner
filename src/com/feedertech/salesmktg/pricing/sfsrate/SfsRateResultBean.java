package com.feedertech.salesmktg.pricing.sfsrate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;

public class SfsRateResultBean {

	private boolean success;
	private String message;

	private List<SfsRateBean> lSfsRateBean = new ArrayList<>();
	private List<SelectivityBean> lPortList = new ArrayList<>();
	private List<SelectivityBean> lMloList = new ArrayList<>();
	private List<SelectivityBean> lSectorList = new ArrayList<>();
	private List<String> lSurcharge = new ArrayList<>();
	private List<Map<String, Object>> ldata = new ArrayList<>();

	/** Populated by the CRR floor check -- empty means the rates are acceptable. */
	private List<SfsRateViolationBean> lViolation = new ArrayList<>();

	/** Row-level problems from an upload; empty when the file was accepted. */
	private List<String> lUploadError = new ArrayList<>();

	private int totalCount;

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<SfsRateBean> getlSfsRateBean() {
		return lSfsRateBean;
	}

	public void setlSfsRateBean(List<SfsRateBean> lSfsRateBean) {
		this.lSfsRateBean = lSfsRateBean;
	}

	public List<SelectivityBean> getlPortList() {
		return lPortList;
	}

	public void setlPortList(List<SelectivityBean> lPortList) {
		this.lPortList = lPortList;
	}

	public List<SelectivityBean> getlMloList() {
		return lMloList;
	}

	public void setlMloList(List<SelectivityBean> lMloList) {
		this.lMloList = lMloList;
	}

	public List<SelectivityBean> getlSectorList() {
		return lSectorList;
	}

	public void setlSectorList(List<SelectivityBean> lSectorList) {
		this.lSectorList = lSectorList;
	}

	public List<String> getlSurcharge() {
		return lSurcharge;
	}

	public void setlSurcharge(List<String> lSurcharge) {
		this.lSurcharge = lSurcharge;
	}

	public List<Map<String, Object>> getLdata() {
		return ldata;
	}

	public void setLdata(List<Map<String, Object>> ldata) {
		this.ldata = ldata;
	}

	public List<SfsRateViolationBean> getlViolation() {
		return lViolation;
	}

	public void setlViolation(List<SfsRateViolationBean> lViolation) {
		this.lViolation = lViolation;
	}

	public List<String> getlUploadError() {
		return lUploadError;
	}

	public void setlUploadError(List<String> lUploadError) {
		this.lUploadError = lUploadError;
	}

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}
}
