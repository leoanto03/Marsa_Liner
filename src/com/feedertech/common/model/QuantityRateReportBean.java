package com.feedertech.common.model;

import java.io.Serializable;

public class QuantityRateReportBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private String mloshortname;
	private String pol;
	private String pod;
	private String validfrom;
	private String validto;
	private String rate;
	private String container;
	private String quotationNo;
	private String quatity;
	private String quotationdt;
	private double rateD20 = 0.0;
	private double rateD40 = 0.0;
	private double quatityD20 = 0.0;
	private double quatityD40 = 0.0;
	private double rateM20 = 0.0;
	private double rateM40 = 0.0;
	private double quatityM20 = 0.0;
	private double quatityM40 = 0.0;
	private double rateR20 = 0.0;
	private double rateR40 = 0.0;
	private double quatityR20 = 0.0;
	private double quatityR40 = 0.0;
	private String contType;
	private String vessel;
	private String voyage;
	private String quotationType;
	private String mloshtname;
	private String validFrom;
	private String validTo;
	private String filename;
	private String sector;
	private double rateOOG20 = 0.0;
	private double rateOOG40 = 0.0;
	private double quatityOOG20 = 0.0;
	private double quatityOOG40 = 0.0;
	private String sailingdt;
	private String shipment;
	private String shipmentterms;
	private double thcd20;
	private double thcd40;
	private double thcm20;
	private double thcm40;
	public String getMloshortname() {
		return mloshortname;
	}

	public void setMloshortname(String mloshortname) {
		this.mloshortname = mloshortname;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getValidfrom() {
		return validfrom;
	}

	public void setValidfrom(String validfrom) {
		this.validfrom = validfrom;
	}

	public String getValidto() {
		return validto;
	}

	public void setValidto(String validto) {
		this.validto = validto;
	}

	public String getRate() {
		return rate;
	}

	public void setRate(String rate) {
		this.rate = rate;
	}

	public String getContainer() {
		return container;
	}

	public void setContainer(String container) {
		this.container = container;
	}

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	public String getQuatity() {
		return quatity;
	}

	public void setQuatity(String quatity) {
		this.quatity = quatity;
	}

	public String getQuotationdt() {
		return quotationdt;
	}

	public void setQuotationdt(String quotationdt) {
		this.quotationdt = quotationdt;
	}

 
	public double getRateD20() {
		return rateD20;
	}

	public void setRateD20(double rateD20) {
		this.rateD20 = rateD20;
	}

	public double getRateD40() {
		return rateD40;
	}

	public void setRateD40(double rateD40) {
		this.rateD40 = rateD40;
	}

	public double getQuatityD20() {
		return quatityD20;
	}

	public void setQuatityD20(double quatityD20) {
		this.quatityD20 = quatityD20;
	}

	public double getQuatityD40() {
		return quatityD40;
	}

	public void setQuatityD40(double quatityD40) {
		this.quatityD40 = quatityD40;
	}

	public double getRateM20() {
		return rateM20;
	}

	public void setRateM20(double rateM20) {
		this.rateM20 = rateM20;
	}

	public double getRateM40() {
		return rateM40;
	}

	public void setRateM40(double rateM40) {
		this.rateM40 = rateM40;
	}

	public double getQuatityM20() {
		return quatityM20;
	}

	public void setQuatityM20(double quatityM20) {
		this.quatityM20 = quatityM20;
	}

	public double getQuatityM40() {
		return quatityM40;
	}

	public void setQuatityM40(double quatityM40) {
		this.quatityM40 = quatityM40;
	}

	public double getRateR20() {
		return rateR20;
	}

	public void setRateR20(double rateR20) {
		this.rateR20 = rateR20;
	}

	public double getRateR40() {
		return rateR40;
	}

	public void setRateR40(double rateR40) {
		this.rateR40 = rateR40;
	}

	public double getQuatityR20() {
		return quatityR20;
	}

	public void setQuatityR20(double quatityR20) {
		this.quatityR20 = quatityR20;
	}

	public double getQuatityR40() {
		return quatityR40;
	}

	public void setQuatityR40(double quatityR40) {
		this.quatityR40 = quatityR40;
	}

	public void setRateOOG20(double rateOOG20) {
		this.rateOOG20 = rateOOG20;
	}

	public void setRateOOG40(double rateOOG40) {
		this.rateOOG40 = rateOOG40;
	}

	public void setQuatityOOG20(double quatityOOG20) {
		this.quatityOOG20 = quatityOOG20;
	}

	public void setQuatityOOG40(double quatityOOG40) {
		this.quatityOOG40 = quatityOOG40;
	}

	public String getContType() {
		return contType;
	}

	public void setContType(String contType) {
		this.contType = contType;
	}

	/**
	 * @return the vessel
	 */
	public String getVessel() {
		return vessel;
	}

	/**
	 * @return the voyage
	 */
	public String getVoyage() {
		return voyage;
	}

	/**
	 * @param vessel
	 *            the vessel to set
	 */
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	/**
	 * @param voyage
	 *            the voyage to set
	 */
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	/**
	 * @return the quotationType
	 */
	public String getQuotationType() {
		return quotationType;
	}

	/**
	 * @param quotationType
	 *            the quotationType to set
	 */
	public void setQuotationType(String quotationType) {
		this.quotationType = quotationType;
	}

	/**
	 * @return the mloshtname
	 */
	public String getMloshtname() {
		return mloshtname;
	}

	/**
	 * @param mloshtname
	 *            the mloshtname to set
	 */
	public void setMloshtname(String mloshtname) {
		this.mloshtname = mloshtname;
	}

	/**
	 * @return the validFrom
	 */
	public String getValidFrom() {
		return validFrom;
	}

	/**
	 * @return the validTo
	 */
	public String getValidTo() {
		return validTo;
	}

	/**
	 * @param validFrom
	 *            the validFrom to set
	 */
	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	/**
	 * @param validTo
	 *            the validTo to set
	 */
	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	/**
	 * @return the filename
	 */
	public String getFilename() {
		return filename;
	}

	/**
	 * @param filename
	 *            the filename to set
	 */
	public void setFilename(String filename) {
		this.filename = filename;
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

	

	public String getSailingdt() {
		return sailingdt;
	}

	public void setSailingdt(String sailingdt) {
		this.sailingdt = sailingdt;
	}

	public double getRateOOG20() {
		return rateOOG20;
	}

	public double getRateOOG40() {
		return rateOOG40;
	}

	public double getQuatityOOG20() {
		return quatityOOG20;
	}

	public double getQuatityOOG40() {
		return quatityOOG40;
	}

	public String getShipment() {
		return shipment;
	}

	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	public String getShipmentterms() {
		return shipmentterms;
	}

	public void setShipmentterms(String shipmentterms) {
		this.shipmentterms = shipmentterms;
	}

	public double getThcd20() {
		return thcd20;
	}

	public void setThcd20(double thcd20) {
		this.thcd20 = thcd20;
	}

	public double getThcd40() {
		return thcd40;
	}

	public void setThcd40(double thcd40) {
		this.thcd40 = thcd40;
	}

	public double getThcm20() {
		return thcm20;
	}

	public void setThcm20(double thcm20) {
		this.thcm20 = thcm20;
	}

	public double getThcm40() {
		return thcm40;
	}

	public void setThcm40(double thcm40) {
		this.thcm40 = thcm40;
	}

}
