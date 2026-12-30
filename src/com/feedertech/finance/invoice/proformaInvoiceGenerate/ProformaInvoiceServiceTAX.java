package com.feedertech.finance.invoice.proformaInvoiceGenerate;

public class ProformaInvoiceServiceTAX {

	private String invTaxAC;
	private double invTaxLocal;
	private double invTaxUSD;
	private double invTaxEx_rate;
	private String strinvTaxUSD;
	private String strinvTaxLocal;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.simatech.feeder.bom.CoreBusinessObject#toString()
	 */
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * @return
	 */
	public String getInvTaxAC() {
		return invTaxAC;
	}

	/**
	 * @return
	 */
	public double getInvTaxEx_rate() {
		return invTaxEx_rate;
	}

	/**
	 * @return
	 */
	public double getInvTaxLocal() {
		return invTaxLocal;
	}

	/**
	 * @return
	 */
	public double getInvTaxUSD() {
		return invTaxUSD;
	}

	/**
	 * @param string
	 */
	public void setInvTaxAC(String string) {
		invTaxAC = string;
	}

	/**
	 * @param d
	 */
	public void setInvTaxEx_rate(double d) {
		invTaxEx_rate = d;
	}

	/**
	 * @param d
	 */
	public void setInvTaxLocal(double d) {
		invTaxLocal = d;
	}

	/**
	 * @param d
	 */
	public void setInvTaxUSD(double d) {
		invTaxUSD = d;
	}

	/**
	 * @return
	 */
	public String getStrinvTaxLocal() {
		return strinvTaxLocal;
	}

	/**
	 * @return
	 */
	public String getStrinvTaxUSD() {
		return strinvTaxUSD;
	}

	/**
	 * @param string
	 */
	public void setStrinvTaxLocal(String string) {
		strinvTaxLocal = string;
	}

	/**
	 * @param string
	 */
	public void setStrinvTaxUSD(String string) {
		strinvTaxUSD = string;
	}

}