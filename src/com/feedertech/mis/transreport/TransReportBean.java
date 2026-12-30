package com.feedertech.mis.transreport;

import com.feedertech.common.util.BasicResultBean;

public class TransReportBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private String id;
	private String text;
	private String pot;
	private String orginport;
	private String mlo;
	private String fromdate;
	private String service;
	private String todate;
	private String loadingId;
	private String voyageNo;
	private String sailingDt;
	private String loadport;
	private String pod;
	private String fpod;
	private String connectVessel;
	private int m20;
	private int m40;
	private int m45;
	private int d20;
	private int d40;
	private int d45;
	private int r20;
	private int r40;
	private int ri20;
	private int ri40;
	private int oog20;
	private int oog40;
	private int im5120;
	private int im5140;
	private int flexi20;
	private int flexi40;
	private int totalteus;
	private double weight;
	private String customer;
	private String filename;
	private String disVessel;
	private String disVoyage;
	private String loadVessel;
	private String loadVoyage;
	private String disRotation;
	private String loadRotation;
	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @return the text
	 */
	public String getText() {
		return text;
	}

	/**
	 * @return the pot
	 */
	public String getPot() {
		return pot;
	}

	/**
	 * @return the orginport
	 */
	public String getOrginport() {
		return orginport;
	}

	/**
	 * @return the mlo
	 */
	public String getMlo() {
		return mlo;
	}

	/**
	 * @return the fromdate
	 */
	public String getFromdate() {
		return fromdate;
	}

	/**
	 * @return the service
	 */
	public String getService() {
		return service;
	}

	/**
	 * @return the todate
	 */
	public String getTodate() {
		return todate;
	}

	/**
	 * @return the loadingId
	 */
	public String getLoadingId() {
		return loadingId;
	}

	/**
	 * @return the voyageNo
	 */
	public String getVoyageNo() {
		return voyageNo;
	}

	/**
	 * @return the loadport
	 */
	public String getLoadport() {
		return loadport;
	}

	/**
	 * @return the pod
	 */
	public String getPod() {
		return pod;
	}

	/**
	 * @return the fpod
	 */
	public String getFpod() {
		return fpod;
	}

	/**
	 * @return the connectVessel
	 */
	public String getConnectVessel() {
		return connectVessel;
	}

	/**
	 * @return the m20
	 */
	public int getM20() {
		return m20;
	}

	/**
	 * @return the m40
	 */
	public int getM40() {
		return m40;
	}

	/**
	 * @return the m45
	 */
	public int getM45() {
		return m45;
	}

	/**
	 * @return the d20
	 */
	public int getD20() {
		return d20;
	}

	/**
	 * @return the d40
	 */
	public int getD40() {
		return d40;
	}

	/**
	 * @return the d45
	 */
	public int getD45() {
		return d45;
	}

	/**
	 * @return the r20
	 */
	public int getR20() {
		return r20;
	}

	/**
	 * @return the r40
	 */
	public int getR40() {
		return r40;
	}

	/**
	 * @return the ri20
	 */
	public int getRi20() {
		return ri20;
	}

	/**
	 * @return the ri40
	 */
	public int getRi40() {
		return ri40;
	}

	/**
	 * @return the oog20
	 */
	public int getOog20() {
		return oog20;
	}

	/**
	 * @return the oog40
	 */
	public int getOog40() {
		return oog40;
	}

	/**
	 * @return the im5120
	 */
	public int getIm5120() {
		return im5120;
	}

	/**
	 * @return the im5140
	 */
	public int getIm5140() {
		return im5140;
	}

	/**
	 * @return the flexi20
	 */
	public int getFlexi20() {
		return flexi20;
	}

	/**
	 * @return the flexi40
	 */
	public int getFlexi40() {
		return flexi40;
	}

	/**
	 * @return the totalteus
	 */
	public int getTotalteus() {
		return totalteus;
	}

	/**
	 * @return the weight
	 */
	public double getWeight() {
		return weight;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * @param text
	 *            the text to set
	 */
	public void setText(String text) {
		this.text = text;
	}

	/**
	 * @param pot
	 *            the pot to set
	 */
	public void setPot(String pot) {
		this.pot = pot;
	}

	/**
	 * @param orginport
	 *            the orginport to set
	 */
	public void setOrginport(String orginport) {
		this.orginport = orginport;
	}

	/**
	 * @param mlo
	 *            the mlo to set
	 */
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	/**
	 * @param fromdate
	 *            the fromdate to set
	 */
	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}

	/**
	 * @param service
	 *            the service to set
	 */
	public void setService(String service) {
		this.service = service;
	}

	/**
	 * @param todate
	 *            the todate to set
	 */
	public void setTodate(String todate) {
		this.todate = todate;
	}

	/**
	 * @param loadingId
	 *            the loadingId to set
	 */
	public void setLoadingId(String loadingId) {
		this.loadingId = loadingId;
	}

	/**
	 * @param voyageNo
	 *            the voyageNo to set
	 */
	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	/**
	 * @param loadport
	 *            the loadport to set
	 */
	public void setLoadport(String loadport) {
		this.loadport = loadport;
	}

	/**
	 * @param pod
	 *            the pod to set
	 */
	public void setPod(String pod) {
		this.pod = pod;
	}

	/**
	 * @param fpod
	 *            the fpod to set
	 */
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	/**
	 * @param connectVessel
	 *            the connectVessel to set
	 */
	public void setConnectVessel(String connectVessel) {
		this.connectVessel = connectVessel;
	}

	/**
	 * @param m20
	 *            the m20 to set
	 */
	public void setM20(int m20) {
		this.m20 = m20;
	}

	/**
	 * @param m40
	 *            the m40 to set
	 */
	public void setM40(int m40) {
		this.m40 = m40;
	}

	/**
	 * @param m45
	 *            the m45 to set
	 */
	public void setM45(int m45) {
		this.m45 = m45;
	}

	/**
	 * @param d20
	 *            the d20 to set
	 */
	public void setD20(int d20) {
		this.d20 = d20;
	}

	/**
	 * @param d40
	 *            the d40 to set
	 */
	public void setD40(int d40) {
		this.d40 = d40;
	}

	/**
	 * @param d45
	 *            the d45 to set
	 */
	public void setD45(int d45) {
		this.d45 = d45;
	}

	/**
	 * @param r20
	 *            the r20 to set
	 */
	public void setR20(int r20) {
		this.r20 = r20;
	}

	/**
	 * @param r40
	 *            the r40 to set
	 */
	public void setR40(int r40) {
		this.r40 = r40;
	}

	/**
	 * @param ri20
	 *            the ri20 to set
	 */
	public void setRi20(int ri20) {
		this.ri20 = ri20;
	}

	/**
	 * @param ri40
	 *            the ri40 to set
	 */
	public void setRi40(int ri40) {
		this.ri40 = ri40;
	}

	/**
	 * @param oog20
	 *            the oog20 to set
	 */
	public void setOog20(int oog20) {
		this.oog20 = oog20;
	}

	/**
	 * @param oog40
	 *            the oog40 to set
	 */
	public void setOog40(int oog40) {
		this.oog40 = oog40;
	}

	/**
	 * @param im5120
	 *            the im5120 to set
	 */
	public void setIm5120(int im5120) {
		this.im5120 = im5120;
	}

	/**
	 * @param im5140
	 *            the im5140 to set
	 */
	public void setIm5140(int im5140) {
		this.im5140 = im5140;
	}

	/**
	 * @param flexi20
	 *            the flexi20 to set
	 */
	public void setFlexi20(int flexi20) {
		this.flexi20 = flexi20;
	}

	/**
	 * @param flexi40
	 *            the flexi40 to set
	 */
	public void setFlexi40(int flexi40) {
		this.flexi40 = flexi40;
	}

	/**
	 * @param totalteus
	 *            the totalteus to set
	 */
	public void setTotalteus(int totalteus) {
		this.totalteus = totalteus;
	}

	/**
	 * @param weight
	 *            the weight to set
	 */
	public void setWeight(double weight) {
		this.weight = weight;
	}

	/**
	 * @return the sailingDt
	 */
	public String getSailingDt() {
		return sailingDt;
	}

	/**
	 * @param sailingDt
	 *            the sailingDt to set
	 */
	public void setSailingDt(String sailingDt) {
		this.sailingDt = sailingDt;
	}

	/**
	 * @return the customer
	 */
	public String getCustomer() {
		return customer;
	}

	/**
	 * @param customer
	 *            the customer to set
	 */
	public void setCustomer(String customer) {
		this.customer = customer;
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

	public String getDisVessel() {
		return disVessel;
	}

	public void setDisVessel(String disVessel) {
		this.disVessel = disVessel;
	}

	public String getDisVoyage() {
		return disVoyage;
	}

	public void setDisVoyage(String disVoyage) {
		this.disVoyage = disVoyage;
	}

	public String getLoadVessel() {
		return loadVessel;
	}

	public void setLoadVessel(String loadVessel) {
		this.loadVessel = loadVessel;
	}

	public String getLoadVoyage() {
		return loadVoyage;
	}

	public void setLoadVoyage(String loadVoyage) {
		this.loadVoyage = loadVoyage;
	}

	public String getDisRotation() {
		return disRotation;
	}

	public void setDisRotation(String disRotation) {
		this.disRotation = disRotation;
	}

	public String getLoadRotation() {
		return loadRotation;
	}

	public void setLoadRotation(String loadRotation) {
		this.loadRotation = loadRotation;
	}

}