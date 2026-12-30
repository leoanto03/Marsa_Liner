package com.feedertech.salesmktg.dfMlo;

import java.util.List;

public class DfMloDtlBean {

	private String dfId;
	private String customerName;
	private String sector;
	private String port;
	private List<DfMloBean> lDfMloBean;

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

}
