package com.feedertech.finance.report.jointvoucher;

import java.util.List;

public class JointVoucherReportBean {

	private String voyage;
	private String pol;
	private String pod;
	private String Fpod;
	private String customer;
	private String slot;
	private String surcharges;
 
 
	private String revenue;
	private String sailingdate;
	private String validTo;
	private String validFrom;
	private String id;
	private String text;
	private String jvtype;
	private String jvtypeName;
	private String filename;
	private String sector;
	private int totalempty20;
	private int totalempty40;
	private int totalladen20;
	private int totalladen40;
	private int slotloss;
	private double imco20;
	private double imco40;
	private String remarks;
	private String category;
	private String jvtariff;
	private int di20qty;
	private int di40qty;
	private String filname;
	private List diff;
	private List slotlist;
	private List rowcount;
	

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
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

	public String getFpod() {
		return Fpod;
	}

	public void setFpod(String fpod) {
		Fpod = fpod;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getSurcharges() {
		return surcharges;
	}

	public void setSurcharges(String surcharges) {
		this.surcharges = surcharges;
	}

 
	public String getRevenue() {
		return revenue;
	}

	public void setRevenue(String revenue) {
		this.revenue = revenue;
	}

	public String getSailingdate() {
		return sailingdate;
	}

	public void setSailingdate(String sailingdate) {
		this.sailingdate = sailingdate;
	}

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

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
	 * @return the jvtype
	 */
	public String getJvtype() {
		return jvtype;
	}

	/**
	 * @param jvtype
	 *            the jvtype to set
	 */
	public void setJvtype(String jvtype) {
		this.jvtype = jvtype;
	}

	public String getJvtypeName() {
		return jvtypeName;
	}

	public void setJvtypeName(String jvtypeName) {
		this.jvtypeName = jvtypeName;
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
	 * @return the totalempty20
	 */
	public int getTotalempty20() {
		return totalempty20;
	}

	/**
	 * @return the totalempty40
	 */
	public int getTotalempty40() {
		return totalempty40;
	}

	/**
	 * @return the totalladen20
	 */
	public int getTotalladen20() {
		return totalladen20;
	}

	/**
	 * @return the totalladen40
	 */
	public int getTotalladen40() {
		return totalladen40;
	}

	/**
	 * @return the slotloss
	 */
	public int getSlotloss() {
		return slotloss;
	}

	/**
	 * @return the imco20
	 */
	public double getImco20() {
		return imco20;
	}

	/**
	 * @return the imco40
	 */
	public double getImco40() {
		return imco40;
	}

	/**
	 * @return the remarks
	 */
	public String getRemarks() {
		return remarks;
	}

	/**
	 * @return the category
	 */
	public String getCategory() {
		return category;
	}

	/**
	 * @return the jvtariff
	 */
	public String getJvtariff() {
		return jvtariff;
	}

	/**
	 * @param sector
	 *            the sector to set
	 */
	public void setSector(String sector) {
		this.sector = sector;
	}

	/**
	 * @param totalempty20
	 *            the totalempty20 to set
	 */
	public void setTotalempty20(int totalempty20) {
		this.totalempty20 = totalempty20;
	}

	/**
	 * @param totalempty40
	 *            the totalempty40 to set
	 */
	public void setTotalempty40(int totalempty40) {
		this.totalempty40 = totalempty40;
	}

	/**
	 * @param totalladen20
	 *            the totalladen20 to set
	 */
	public void setTotalladen20(int totalladen20) {
		this.totalladen20 = totalladen20;
	}

	/**
	 * @param totalladen40
	 *            the totalladen40 to set
	 */
	public void setTotalladen40(int totalladen40) {
		this.totalladen40 = totalladen40;
	}

	/**
	 * @param slotloss
	 *            the slotloss to set
	 */
	public void setSlotloss(int slotloss) {
		this.slotloss = slotloss;
	}

	/**
	 * @param imco20
	 *            the imco20 to set
	 */
	public void setImco20(double imco20) {
		this.imco20 = imco20;
	}

	/**
	 * @param imco40
	 *            the imco40 to set
	 */
	public void setImco40(double imco40) {
		this.imco40 = imco40;
	}

	/**
	 * @param remarks
	 *            the remarks to set
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	/**
	 * @param category
	 *            the category to set
	 */
	public void setCategory(String category) {
		this.category = category;
	}

	/**
	 * @param jvtariff
	 *            the jvtariff to set
	 */
	public void setJvtariff(String jvtariff) {
		this.jvtariff = jvtariff;
	}

	/**
	 * @return the di20qty
	 */
	public int getDi20qty() {
		return di20qty;
	}

	/**
	 * @return the di40qty
	 */
	public int getDi40qty() {
		return di40qty;
	}

	/**
	 * @param di20qty
	 *            the di20qty to set
	 */
	public void setDi20qty(int di20qty) {
		this.di20qty = di20qty;
	}

	/**
	 * @param di40qty
	 *            the di40qty to set
	 */
	public void setDi40qty(int di40qty) {
		this.di40qty = di40qty;
	}

	public String getFilname() {
		return filname;
	}

	public void setFilname(String filname) {
		this.filname = filname;
	}

	public List getDiff() {
		return diff;
	}

	public void setDiff(List diff) {
		this.diff = diff;
	}

	public List getSlotlist() {
		return slotlist;
	}

	public void setSlotlist(List slotlist) {
		this.slotlist = slotlist;
	}

	public List getRowcount() {
		return rowcount;
	}

	public void setRowcount(List rowcount) {
		this.rowcount = rowcount;
	}

}
