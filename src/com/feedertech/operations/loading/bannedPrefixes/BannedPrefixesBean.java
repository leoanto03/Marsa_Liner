package com.feedertech.operations.loading.bannedPrefixes;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "BANNED_PREFIXES" , formCode = "F3702")
public class BannedPrefixesBean {
	
	private String bpId;
	private String fromDate;
	private String toDate;
	private String vesselCode;
	private String prefixes;
	public Object getBannedPrefixesBean;
	private List<BannedPrefixesBean> lbanPrefixesBean;
	private boolean Success;
	private String message;
	private ArrayList bPrefixes;
	
	
	
	
	/**
	 * @return the bpId
	 */
	public String getBpId() {
		return bpId;
	}
	/**
	 * @param bpId the bpId to set
	 */
	public void setBpId(String bpId) {
		this.bpId = bpId;
	}
	/**
	 * @return the bPrefixes
	 */
	public ArrayList getbPrefixes() {
		return bPrefixes;
	}
	/**
	 * @param bPrefixes the bPrefixes to set
	 */
	public void setbPrefixes(ArrayList bPrefixes) {
		this.bPrefixes = bPrefixes;
	}
	/**
	 * @return the fromDate
	 */
	public String getFromDate() {
		return fromDate;
	}
	/**
	 * @param fromDate the fromDate to set
	 */
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	/**
	 * @return the toDate
	 */
	public String getToDate() {
		return toDate;
	}
	/**
	 * @param toDate the toDate to set
	 */
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	/**
	 * @return the vesselCode
	 */
	public String getVesselCode() {
		return vesselCode;
	}
	/**
	 * @param vesselCode the vesselCode to set
	 */
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	/**
	 * @return the prefixes
	 */
	public String getPrefixes() {
		return prefixes;
	}
	/**
	 * @param prefixes the prefixes to set
	 */
	public void setPrefixes(String prefixes) {
		this.prefixes = prefixes;
	}
	/**
	 * @return the getBannedPrefixesBean
	 */
	public Object getGetBannedPrefixesBean() {
		return getBannedPrefixesBean;
	}
	/**
	 * @param getBannedPrefixesBean the getBannedPrefixesBean to set
	 */
	public void setGetBannedPrefixesBean(Object getBannedPrefixesBean) {
		this.getBannedPrefixesBean = getBannedPrefixesBean;
	}
	/**
	 * @return the lbanPrefixesBean
	 */
	public List<BannedPrefixesBean> getLbanPrefixesBean() {
		return lbanPrefixesBean;
	}
	/**
	 * @param lbanPrefixesBean the lbanPrefixesBean to set
	 */
	public void setLbanPrefixesBean(List<BannedPrefixesBean> lbanPrefixesBean) {
		this.lbanPrefixesBean = lbanPrefixesBean;
	}
	/**
	 * @return the success
	 */
	public boolean isSuccess() {
		return Success;
	}
	/**
	 * @param success the success to set
	 */
	public void setSuccess(boolean success) {
		Success = success;
	}
	/**
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}
	/**
	 * @param message the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}
	
	

}
