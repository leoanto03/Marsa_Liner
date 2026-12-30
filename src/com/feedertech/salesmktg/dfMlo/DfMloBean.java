package com.feedertech.salesmktg.dfMlo;

import java.util.ArrayList;
import java.util.List;

public class DfMloBean {

	private String dfId;
	private String customerName;
	private String sector;
	private String port;
	private boolean success;
	private String message;
	public Object getDfMloBean;
	private List<DfMloBean> lDfMloBean;
	private ArrayList<DfMloDtlBean> dgMloDetail;

	private String filename;

	/**
	 * @return the dgMloDetail
	 */
	public ArrayList<DfMloDtlBean> getDgMloDetail() {
		return dgMloDetail;
	}

	/**
	 * @param dgMloDetail
	 *            the dgMloDetail to set
	 */
	public void setDgMloDetail(ArrayList<DfMloDtlBean> dgMloDetail) {
		this.dgMloDetail = dgMloDetail;
	}

	/**
	 * @return the success
	 */
	public boolean isSuccess() {
		return success;
	}

	/**
	 * @param success
	 *            the success to set
	 */
	public void setSuccess(boolean success) {
		this.success = success;
	}

	/**
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param message
	 *            the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * @return the getDfMloBean
	 */
	public Object getGetDfMloBean() {
		return getDfMloBean;
	}

	/**
	 * @param getDfMloBean
	 *            the getDfMloBean to set
	 */
	public void setGetDfMloBean(Object getDfMloBean) {
		this.getDfMloBean = getDfMloBean;
	}

	/**
	 * @return the lDfMloBean
	 */
	public List<DfMloBean> getlDfMloBean() {
		return lDfMloBean;
	}

	/**
	 * @param lDfMloBean
	 *            the lDfMloBean to set
	 */
	public void setlDfMloBean(List<DfMloBean> lDfMloBean) {
		this.lDfMloBean = lDfMloBean;
	}

	/**
	 * @return the dfId
	 */
	public String getDfId() {
		return dfId;
	}

	/**
	 * @param dfId
	 *            the dfId to set
	 */
	public void setDfId(String dfId) {
		this.dfId = dfId;
	}

	/**
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @param customerName
	 *            the customerName to set
	 */
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	/**
	 * @return the sector
	 */
	public String getSector() {
		return sector;
	}

	/**
	 * @param sector
	 *            the sector to set
	 */
	public void setSector(String sector) {
		this.sector = sector;
	}

	/**
	 * @return the port
	 */
	public String getPort() {
		return port;
	}

	/**
	 * @param port
	 *            the port to set
	 */
	public void setPort(String port) {
		this.port = port;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

}
