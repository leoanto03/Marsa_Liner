package com.feedertech.finance.invoice.proformaInvoiceGenerate;

import java.util.ArrayList;

public class ProformaInvoiceGenerateBean {

	private String sectorCode;
	private String sectorName;
	private String vesselCode;
	private String vesselName;
	private String voyageId;
	private String pol;
	private String portseq;
	private String podseq;
	private String pod;
	private String slot;
	private String customer;
	private String companyCode;
	private String location;

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getPortseq() {
		return portseq;
	}

	public void setPortseq(String portseq) {
		this.portseq = portseq;
	}

	public String getPodseq() {
		return podseq;
	}

	public void setPodseq(String podseq) {
		this.podseq = podseq;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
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

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	private ProformaInvoiceGenerationValue invoiceGenrateVal = null;

	// Holds the voyage id list
	private ArrayList voyageIdList = new ArrayList();

	// Holds the pod list values
	private ArrayList podList = new ArrayList();

	// Holds the pol list values
	private ArrayList polList = new ArrayList();

	// Holds the slot name list
	private ArrayList slotNameList = new ArrayList();

	// Holds the slot id list
	private ArrayList slotIdList = new ArrayList();

	// Holds the mlo code list
	private ArrayList mloCodeList = new ArrayList();

	// Holds the mlo name list
	private ArrayList mloNameList = new ArrayList();

	// Holds the vessel code list
	private ArrayList vesselCodeList = new ArrayList();

	// Holds the vessel name list
	private ArrayList vesselNameList = new ArrayList();

	// Holds the submitInvoceGenerateList value
	private ArrayList submitInvoceGenerateList = new ArrayList();

	// Holds the invoice list
	private ArrayList invoceList = new ArrayList();

	// Holds the invoice view list for particular invoice number
	private ArrayList invoceViewList = new ArrayList();

	// Holds the container list
	private ArrayList containerList = new ArrayList();

	// Holds the ratelist
	private ArrayList ratelist = new ArrayList();

	// Holds the container value list
	private ArrayList searchContainerValueList = new ArrayList();

	private ArrayList companyCodeList = new ArrayList();
	private ArrayList companyNameList = new ArrayList();

	private String fromInvoiceNo = null;
	private String toInvoiceNo = null;
	private String invoiceNoHidden = null;

	// holds the TaxStatus of voyage_id (entered by suresh)
	private String taxStatus = null;

	// by harsha

	private String countrypayment = null;
	private ArrayList countryCodeForInvList = new ArrayList();
	private ArrayList countryNameForInvList = new ArrayList();

	// end

	// Holds the value object values
	public ProformaInvoiceGenerateBean() {

		super();
		invoiceGenrateVal = new ProformaInvoiceGenerationValue();
	}

	/**
	 * It returns value object
	 * 
	 * @return invoiceGenrateVal
	 */
	public ProformaInvoiceGenerationValue getInvoiceGenrateVal() {
		return invoiceGenrateVal;
	}

	/**
	 * It returns the mlo code list
	 * 
	 * @return mloCodeList
	 */
	public ArrayList getMloCodeList() {
		return mloCodeList;
	}

	/**
	 * It returns the mlo name list
	 * 
	 * @return mloNameList
	 */
	public ArrayList getMloNameList() {
		return mloNameList;
	}

	/**
	 * It returns the pod list
	 * 
	 * @return podList
	 */
	public ArrayList getPodList() {
		return podList;
	}

	/**
	 * It returns the pol list
	 * 
	 * @return polList
	 */
	public ArrayList getPolList() {
		return polList;
	}

	/**
	 * It returns the slot id list
	 * 
	 * @return slotIdList
	 */
	public ArrayList getSlotIdList() {
		return slotIdList;
	}

	/**
	 * It returns the vessel code list
	 * 
	 * @return vesselCodeList
	 */
	public ArrayList getVesselCodeList() {
		return vesselCodeList;
	}

	/**
	 * It returns the vessel name list
	 * 
	 * @return vesselNameList
	 */
	public ArrayList getVesselNameList() {
		return vesselNameList;
	}

	/**
	 * Set the value object
	 * 
	 * @param invoiceGenrateVal
	 */
	public void setInvoiceGenrateVal(ProformaInvoiceGenerationValue invoiceGenrateVal) {
		this.invoiceGenrateVal = invoiceGenrateVal;
	}

	/**
	 * Set the mlo code list
	 * 
	 * @param mloCodeList
	 */
	public void setMloCodeList(ArrayList mloCodeList) {
		this.mloCodeList = mloCodeList;
	}

	/**
	 * Set the mlo name list
	 * 
	 * @param mloNameList
	 */
	public void setMloNameList(ArrayList mloNameList) {
		this.mloNameList = mloNameList;
	}

	/**
	 * Set the pod list
	 * 
	 * @param podList
	 */
	public void setPodList(ArrayList podList) {
		this.podList = podList;
	}

	/**
	 * Set the pol list
	 * 
	 * @param polList
	 */
	public void setPolList(ArrayList polList) {
		this.polList = polList;
	}

	/**
	 * Set the slot id list
	 * 
	 * @param slotIdList
	 */
	public void setSlotIdList(ArrayList slotIdList) {
		this.slotIdList = slotIdList;
	}

	/**
	 * Set the vessel code list
	 * 
	 * @param vesselCodeList
	 */
	public void setVesselCodeList(ArrayList vesselCodeList) {
		this.vesselCodeList = vesselCodeList;
	}

	/**
	 * set the vessel name list
	 * 
	 * @param vesselNameList
	 */
	public void setVesselNameList(ArrayList vesselNameList) {
		this.vesselNameList = vesselNameList;
	}

	/**
	 * It returns the voyage id list
	 * 
	 * @return voyageIdList
	 */
	public ArrayList getVoyageIdList() {
		return voyageIdList;
	}

	/**
	 * Set voyage id list
	 * 
	 * @param voyageIdList
	 */
	public void setVoyageIdList(ArrayList voyageIdList) {
		this.voyageIdList = voyageIdList;
	}

	/**
	 * It returns the slot name list
	 * 
	 * @return slotNameList
	 */
	public ArrayList getSlotNameList() {
		return slotNameList;
	}

	/**
	 * set the slot name list
	 * 
	 * @param slotNameList
	 */
	public void setSlotNameList(ArrayList slotNameList) {
		this.slotNameList = slotNameList;
	}

	/**
	 * It returns the invoice geneation list
	 * 
	 * @return submitInvoceGenerateList
	 */
	public ArrayList getSubmitInvoceGenerateList() {
		return submitInvoceGenerateList;
	}

	/**
	 * Set the invoice generation list
	 * 
	 * @param submitInvoceGenerateList
	 */
	public void setSubmitInvoceGenerateList(ArrayList submitInvoceGenerateList) {
		this.submitInvoceGenerateList = submitInvoceGenerateList;
	}

	/**
	 * It returns the invoice list
	 * 
	 * @return invoceList
	 */
	public ArrayList getInvoceList() {
		return invoceList;
	}

	/**
	 * It returns the invoice list
	 * 
	 * @param invoceList
	 */
	public void setInvoceList(ArrayList invoceList) {
		this.invoceList = invoceList;
	}

	/**
	 * It returns the container list
	 * 
	 * @return containerList
	 */
	public ArrayList getContainerList() {
		return containerList;
	}

	/**
	 * It returns the rate list
	 * 
	 * @return ratelist
	 */
	public ArrayList getRatelist() {
		return ratelist;
	}

	/**
	 * It returns the container value list
	 * 
	 * @return searchContainerValueList
	 */
	public ArrayList getSearchContainerValueList() {
		return searchContainerValueList;
	}

	/**
	 * Set the container list
	 * 
	 * @param containerList
	 */
	public void setContainerList(ArrayList containerList) {
		this.containerList = containerList;
	}

	/**
	 * Set the rate list
	 * 
	 * @param ratelist
	 */
	public void setRatelist(ArrayList ratelist) {
		this.ratelist = ratelist;
	}

	/**
	 * Set the container value list
	 * 
	 * @param searchContainerValueList
	 */
	public void setSearchContainerValueList(ArrayList searchContainerValueList) {
		this.searchContainerValueList = searchContainerValueList;
	}

	/**
	 * @return
	 */
	public ArrayList getCompanyCodeList() {
		return companyCodeList;
	}

	/**
	 * @return
	 */
	public ArrayList getCompanyNameList() {
		return companyNameList;
	}

	/**
	 * @return
	 */
	public ArrayList getInvoceViewList() {
		return invoceViewList;
	}

	/**
	 * @param list
	 */
	public void setCompanyCodeList(ArrayList list) {
		companyCodeList = list;
	}

	/**
	 * @param list
	 */
	public void setCompanyNameList(ArrayList list) {
		companyNameList = list;
	}

	/**
	 * @param list
	 */
	public void setInvoceViewList(ArrayList list) {
		invoceViewList = list;
	}

	/**
	 * @return
	 */
	public String getFromInvoiceNo() {
		return fromInvoiceNo;
	}

	/**
	 * @return
	 */
	public String getToInvoiceNo() {
		return toInvoiceNo;
	}

	/**
	 * @param string
	 */
	public void setFromInvoiceNo(String string) {
		fromInvoiceNo = string;
	}

	/**
	 * @param string
	 */
	public void setToInvoiceNo(String string) {
		toInvoiceNo = string;
	}

	/**
	 * @return
	 */
	public String getInvoiceNoHidden() {
		return invoiceNoHidden;
	}

	/**
	 * @param string
	 */
	public void setInvoiceNoHidden(String string) {
		invoiceNoHidden = string;
	}

	/**
	 * @return
	 */
	public String getTaxStatus() {
		return taxStatus;
	}

	/**
	 * @param string
	 */
	public void setTaxStatus(String string) {
		taxStatus = string;
	}

	/**
	 * @return
	 */
	public ArrayList getCountryCodeForInvList() {
		return countryCodeForInvList;
	}

	/**
	 * @return
	 */
	public ArrayList getCountryNameForInvList() {
		return countryNameForInvList;
	}

	/**
	 * @return
	 */
	public String getCountrypayment() {
		return countrypayment;
	}

	/**
	 * @param list
	 */
	public void setCountryCodeForInvList(ArrayList list) {
		countryCodeForInvList = list;
	}

	/**
	 * @param list
	 */
	public void setCountryNameForInvList(ArrayList list) {
		countryNameForInvList = list;
	}

	/**
	 * @param string
	 */
	public void setCountrypayment(String string) {
		countrypayment = string;
	}

}
