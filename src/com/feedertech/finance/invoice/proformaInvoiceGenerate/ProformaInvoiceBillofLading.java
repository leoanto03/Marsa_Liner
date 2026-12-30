package com.feedertech.finance.invoice.proformaInvoiceGenerate;

import java.util.ArrayList;

public class ProformaInvoiceBillofLading {
	public ProformaInvoiceBillofLading() {
	}

	private String termsOfShipMent = null;
	// following holds the details of the iterator
	// Find the company SIN
	private String voyage2;
	private String pol2;
	private String pod2;
	private String sinFlag;
	// holds the loading number
	private String loadingNo;
	// holds the BL Number
	private String blNo;
	// holds the MLO Name
	private String mloName;
	// holds the Voyage
	private String voyage;

	private String sailingDate;

	// bill of ladding iterate property
	// holds the loading No
	private ArrayList loadingNoList = new ArrayList();
	// holds the bill No.
	private ArrayList blNoList = new ArrayList();
	// holds the MLO Id
	private ArrayList mloIdList = new ArrayList();
	// holds the MLO Name
	private ArrayList mloNameList = new ArrayList();
	// holds the Voyage
	private ArrayList voyageList = new ArrayList();

	// searchlist
	// holds the bill number
	private String blNumber;
	// holds the bill date
	private String blDate;
	// holds the mlo name
	private String mlo;
	// holds the loadingno
	private String loadingNumber;

	// View BL
	// holds the Loading Number
	private String loadingNo1;
	// holds the Shipper Ref
	private String shipperRef;
	// holds the Agent Name
	private String agentName;
	// holds the Consignee
	private String consignee;
	// holds the Vessel
	private String vessel;
	// holds the Voyage
	private String voyage1;
	// holds the Service
	private String service;
	// holds the POL
	private String pol1;
	// holds the POD
	private String pod;
	// holds the Shipper
	private String shipper;
	// holds the Notify Party
	private String party;
	// holds the Pre Carriage By
	private String carriage;
	// holds the Place Of Delivery
	private String delivery;
	// holds the Frieght to be paid at
	private String paidAt;
	// holds the Value of Receipt
	private String receipt;
	// holds the Marks & Numbers
	private String mark;
	// holds the No of Packages or Shipping Units
	private String packages;
	// holds the Description of Goods & Pkgs
	private String goods;
	// holds the Gross Weight
	private String weight;
	// holds the Measurement
	private String measurement;
	// holds the Total
	private String total;
	// holds the Temperature Control Instructions
	private String tempControl;
	// holds the Freight Details,Charges etc.
	private String freightCharge;
	// holds the Freight Details,Charges etc.
	private String noofBill;
	// holds the Bill No.
	private String billNo;
	// holds the Bill Date.
	private String billDate;

	// Add Bill of Lading
	// holds the MLO
	private String amlo = null;
	// holds the Shipper.
	private String ashipper = null;
	// holds the Loading No.
	private String aloadingNo = null;
	// holds the Shipper Ref.
	private String ashipperRef = null;
	// holds the Agent Name.
	private String aagentName = null;
	// holds the Consignee.
	private String aconsignee = null;
	// holds the Notify Party.
	private String anotifyParty = null;
	// holds the Vessel.
	private String avessel = null;
	// holds the Voyage.
	private String avoyage = null;
	// holds the Service.
	private String aservice = null;
	// holds the POL.
	private String apol = null;
	// holds the POD.
	private String apod = null;
	// holds the Place of Delivery.
	private String apod1 = null;
	// holds the Carriage.
	private String acarriage = null;
	// holds the Freight Paid At.
	private String apaidAt = null;
	// holds the Value of Receipt.
	private String avalueofReceipt = null;
	// holds the No. of Bill.
	private String anoofBill = null;
	// holds the Marks.
	private String amarks = null;
	// holds the Packages.
	private String apackages = null;
	// holds the Goods.
	private String agoods = null;
	// holds the Weight.
	private String aweight = null;
	// holds the Measurement.
	private String ameasurement = null;
	// holds the Total.
	private String atotal = null;
	// holds the Temp' Control.
	private String atempControl = null;
	// holds the Freight Charges.
	private String afreightCharges = null;
	// holds the MLO Id
	private String mloId = null;
	// holds the Shipper Id
	private String shipperId = null;
	// holds the Consignee Id
	private String consigneeId = null;
	// holds the POL Id
	private String polId = null;
	// holds the POD Id
	private String podId = null;

	// Update Bill of Lading
	// holds the Bill No
	private String abillno = null;
	// holds the Bill Date
	private String abilldate = null;

	// holds the voyage
	private String fblVoyage1 = null;
	private String fpod = null;
	private String pot = null;

	private String shpcontainer_NO;
	private String shpsize;
	private double shpweight;
	private String shppol;
	private String shppod;
	private double totweight;
	private String totalweight = null;
	private ArrayList shpins_list = new ArrayList();
	// holds the VesselId
	private String vesselId;

	/**
	 * Return a string representing the business object that delineates all of
	 * the object attributes.
	 */
	@Override
	public String toString() {
		StringBuffer blbuff = new StringBuffer();
		// blbuff.append("MLOName:" +mlo+ "\n");
		return blbuff.toString();
	}

	/**
	 * @return Agent Name for Add
	 */
	public String getAagentName() {
		return aagentName;
	}

	/**
	 * @return Carriage for Add
	 */
	public String getAcarriage() {
		return acarriage;
	}

	/**
	 * @return Consignee for Add
	 */
	public String getAconsignee() {
		return aconsignee;
	}

	/**
	 * @return Freight Charges for Add
	 */
	public String getAfreightCharges() {
		return afreightCharges;
	}

	/**
	 * @return Agent Name
	 */
	public String getAgentName() {
		return agentName;
	}

	/**
	 * @return Goods for Add
	 */
	public String getAgoods() {
		return agoods;
	}

	/**
	 * @return Loading No. for Add
	 */
	public String getAloadingNo() {
		return aloadingNo;
	}

	/**
	 * @return Marks for Add
	 */
	public String getAmarks() {
		return amarks;
	}

	/**
	 * @return Measurement for Add
	 */
	public String getAmeasurement() {
		return ameasurement;
	}

	/**
	 * @return MLO Name for Add
	 */
	public String getAmlo() {
		return amlo;
	}

	/**
	 * @return No. of Bill for Add
	 */
	public String getAnoofBill() {
		return anoofBill;
	}

	/**
	 * @return Notify Party for Add
	 */
	public String getAnotifyParty() {
		return anotifyParty;
	}

	/**
	 * @return Packages for Add
	 */
	public String getApackages() {
		return apackages;
	}

	/**
	 * @return Freight Paid At for Add
	 */
	public String getApaidAt() {
		return apaidAt;
	}

	/**
	 * @return POD for Add
	 */
	public String getApod() {
		return apod;
	}

	/**
	 * @return Place of Delivery for Add
	 */
	public String getApod1() {
		return apod1;
	}

	/**
	 * @return POL for Add
	 */
	public String getApol() {
		return apol;
	}

	/**
	 * @return Service for Add
	 */
	public String getAservice() {
		return aservice;
	}

	/**
	 * @return Shipper Name for Add
	 */
	public String getAshipper() {
		return ashipper;
	}

	/**
	 * @return Shipper Ref for Add
	 */
	public String getAshipperRef() {
		return ashipperRef;
	}

	/**
	 * @return Temperature Control for Add
	 */
	public String getAtempControl() {
		return atempControl;
	}

	/**
	 * @return Total for Add
	 */
	public String getAtotal() {
		return atotal;
	}

	/**
	 * @return Value of Receipt for Add
	 */
	public String getAvalueofReceipt() {
		return avalueofReceipt;
	}

	/**
	 * @return Vessel for Add
	 */
	public String getAvessel() {
		return avessel;
	}

	/**
	 * @return Voyage for Add
	 */
	public String getAvoyage() {
		return avoyage;
	}

	/**
	 * @return Weight for Add
	 */
	public String getAweight() {
		return aweight;
	}

	/**
	 * @return Bill Date for view
	 */
	public String getBillDate() {
		return billDate;
	}

	/**
	 * @return Bill No. for view
	 */
	public String getBillNo() {
		return billNo;
	}

	/**
	 * @return Bill Date for search
	 */
	public String getBlDate() {
		return blDate;
	}

	/**
	 * @return Bill No. for search
	 */
	public String getBlNo() {
		return blNo;
	}

	/**
	 * @return Bill No List for search
	 */
	public ArrayList getBlNoList() {
		return blNoList;
	}

	/**
	 * @return Bill Number for search
	 */
	public String getBlNumber() {
		return blNumber;
	}

	/**
	 * @return Carriage
	 */
	public String getCarriage() {
		return carriage;
	}

	/**
	 * @return Consignee
	 */
	public String getConsignee() {
		return consignee;
	}

	/**
	 * @return Consignee Id
	 */
	public String getConsigneeId() {
		return consigneeId;
	}

	/**
	 * @return Place of Delivery
	 */
	public String getDelivery() {
		return delivery;
	}

	/**
	 * @return Freight Charge
	 */
	public String getFreightCharge() {
		return freightCharge;
	}

	/**
	 * @return Goods
	 */
	public String getGoods() {
		return goods;
	}

	/**
	 * @return Loading No
	 */
	public String getLoadingNo() {
		return loadingNo;
	}

	/**
	 * @return Loading No
	 */
	public String getLoadingNo1() {
		return loadingNo1;
	}

	/**
	 * @return List of Loading No
	 */
	public ArrayList getLoadingNoList() {
		return loadingNoList;
	}

	/**
	 * @return Loading Number
	 */
	public String getLoadingNumber() {
		return loadingNumber;
	}

	/**
	 * @return
	 */
	public String getMark() {
		return mark;
	}

	/**
	 * @return Measurement
	 */
	public String getMeasurement() {
		return measurement;
	}

	/**
	 * @return MLO
	 */
	public String getMlo() {
		return mlo;
	}

	/**
	 * @return MLO Id
	 */
	public String getMloId() {
		return mloId;
	}

	/**
	 * @return MLO Id List
	 */
	public ArrayList getMloIdList() {
		return mloIdList;
	}

	/**
	 * @return MLO Name
	 */
	public String getMloName() {
		return mloName;
	}

	/**
	 * @return MLO Name List
	 */
	public ArrayList getMloNameList() {
		return mloNameList;
	}

	/**
	 * @return No. of Bill
	 */
	public String getNoofBill() {
		return noofBill;
	}

	/**
	 * @return Packages
	 */
	public String getPackages() {
		return packages;
	}

	/**
	 * @return Paid At
	 */
	public String getPaidAt() {
		return paidAt;
	}

	/**
	 * @return Notify Party
	 */
	public String getParty() {
		return party;
	}

	/**
	 * @return POD
	 */
	public String getPod() {
		return pod;
	}

	/**
	 * @return POD Id
	 */
	public String getPodId() {
		return podId;
	}

	/**
	 * @return POL
	 */
	public String getPol1() {
		return pol1;
	}

	/**
	 * @return POL Id
	 */
	public String getPolId() {
		return polId;
	}

	/**
	 * @return Value of Receipt
	 */
	public String getReceipt() {
		return receipt;
	}

	/**
	 * @return Service
	 */
	public String getService() {
		return service;
	}

	/**
	 * @return Shipper
	 */
	public String getShipper() {
		return shipper;
	}

	/**
	 * @return Shipper Id
	 */
	public String getShipperId() {
		return shipperId;
	}

	/**
	 * @return Shipper Ref
	 */
	public String getShipperRef() {
		return shipperRef;
	}

	/**
	 * @return Temperature Control
	 */
	public String getTempControl() {
		return tempControl;
	}

	/**
	 * @return Total
	 */
	public String getTotal() {
		return total;
	}

	/**
	 * @return Vessel
	 */
	public String getVessel() {
		return vessel;
	}

	/**
	 * @return Voyage
	 */
	public String getVoyage() {
		return voyage;
	}

	/**
	 * @return Voyage
	 */
	public String getVoyage1() {
		return voyage1;
	}

	/**
	 * @return List of Voyage
	 */
	public ArrayList getVoyageList() {
		return voyageList;
	}

	/**
	 * @return Weight
	 */
	public String getWeight() {
		return weight;
	}

	/**
	 * @param agentName
	 *            of the agent to be set.
	 */
	public void setAagentName(String string) {
		this.aagentName = string;
	}

	/**
	 * @param carriage
	 *            details of the carriage to be set.
	 */
	public void setAcarriage(String string) {
		this.acarriage = string;
	}

	/**
	 * @param consigneename
	 *            of the consignee to be set.
	 */
	public void setAconsignee(String aconsignee) {
		this.aconsignee = aconsignee;
	}

	/**
	 * @param freightCharges
	 *            charges of the freight to be set.
	 */
	public void setAfreightCharges(String afreightCharges) {
		this.afreightCharges = afreightCharges;
	}

	/**
	 * @param agentName
	 *            name of the agent to be set.
	 */
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	/**
	 * @param goods
	 *            description of the goods to be set.
	 */
	public void setAgoods(String agoods) {
		this.agoods = agoods;
	}

	/**
	 * @param loadingNo
	 *            number of the loading No to be set
	 */
	public void setAloadingNo(String aloadingNo) {
		this.aloadingNo = aloadingNo;
	}

	/**
	 * @param marks
	 *            marks details of the marks to be set.
	 */
	public void setAmarks(String amarks) {
		this.amarks = amarks;
	}

	/**
	 * @param measurement
	 *            of the measurement to be set.
	 */
	public void setAmeasurement(String ameasurement) {
		this.ameasurement = ameasurement;
	}

	/**
	 * @param mlo
	 *            name of the mlo to be set.
	 */
	public void setAmlo(String amlo) {
		this.amlo = amlo;
	}

	/**
	 * @param noofBill
	 *            of the number of bill to be set.
	 */
	public void setAnoofBill(String anoofBill) {
		this.anoofBill = anoofBill;
	}

	/**
	 * @param notifyParty
	 *            party name of the notify party to be set.
	 */
	public void setAnotifyParty(String anotifyParty) {
		this.anotifyParty = anotifyParty;
	}

	/**
	 * @param packages
	 *            no. of packages of the packages to be set.
	 */
	public void setApackages(String apackages) {
		this.apackages = apackages;
	}

	/**
	 * @param paidAt
	 *            paid at details of the freight to be set.
	 */
	public void setApaidAt(String apaidAt) {
		this.apaidAt = apaidAt;
	}

	/**
	 * @param pod
	 *            name of the pod to be set.
	 */
	public void setApod(String apod) {
		this.apod = apod;
	}

	/**
	 * @param pod1
	 *            name of the pod to be set.
	 */
	public void setApod1(String apod1) {
		this.apod1 = apod1;
	}

	/**
	 * @param pol
	 *            name of the pol to be set.
	 */
	public void setApol(String apol) {
		this.apol = apol;
	}

	/**
	 * @param service
	 *            name of the service to be set.
	 */
	public void setAservice(String aservice) {
		this.aservice = aservice;
	}

	/**
	 * @param shipper
	 *            name of the shipper to be set.
	 */
	public void setAshipper(String ashipper) {
		this.ashipper = ashipper;
	}

	/**
	 * @param shipperRef
	 *            name of the shipper reference to be set.
	 */
	public void setAshipperRef(String ashipperRef) {
		this.ashipperRef = ashipperRef;
	}

	/**
	 * @param tempControl
	 *            details of the temperature control to be set.
	 */
	public void setAtempControl(String atempControl) {
		this.atempControl = atempControl;
	}

	/**
	 * @param total
	 *            amount of the total to be set.
	 */
	public void setAtotal(String atotal) {
		this.atotal = atotal;
	}

	/**
	 * @param avalueofReceipt
	 *            value of the receipt to be set.
	 */
	public void setAvalueofReceipt(String avalueofReceipt) {
		this.avalueofReceipt = avalueofReceipt;
	}

	/**
	 * @param vessel
	 *            name of the vessel to be set.
	 */
	public void setAvessel(String avessel) {
		this.avessel = avessel;
	}

	/**
	 * @param voyage
	 *            id of the voyage to be set.
	 */
	public void setAvoyage(String avoyage) {
		this.avoyage = avoyage;
	}

	/**
	 * @param weight
	 *            details of the weight to be set.
	 */
	public void setAweight(String aweight) {
		this.aweight = aweight;
	}

	/**
	 * @param billDate
	 *            date of the bill date to be set.
	 */
	public void setBillDate(String billDate) {
		this.billDate = billDate;
	}

	/**
	 * @param billNo
	 *            number of the bill no. to be set.
	 */
	public void setBillNo(String string) {
		this.billNo = string;
	}

	/**
	 * @param blDate
	 *            date of the bill date to be set.
	 */
	public void setBlDate(String blDate) {
		this.blDate = blDate;
	}

	/**
	 * @param blNo
	 *            number of the bill no. to be set.
	 */
	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	/**
	 * @param blNoList
	 *            list of the bill no to be set.
	 */
	public void setBlNoList(ArrayList blNoList) {
		this.blNoList = blNoList;
	}

	/**
	 * @param blNumber
	 *            number of the bill number to be set.
	 */
	public void setBlNumber(String blNumber) {
		this.blNumber = blNumber;
	}

	/**
	 * @param carriage
	 *            details of the carriage to be set.
	 */
	public void setCarriage(String carriage) {
		this.carriage = carriage;
	}

	/**
	 * @param consignee
	 *            name of the consignee to be set.
	 */
	public void setConsignee(String consignee) {
		this.consignee = consignee;
	}

	/**
	 * @param consigneeId
	 *            id of the consignee id to be set.
	 */
	public void setConsigneeId(String consigneeId) {
		this.consigneeId = consigneeId;
	}

	/**
	 * @param delivery
	 *            place of the delivery to be set.
	 */
	public void setDelivery(String delivery) {
		this.delivery = delivery;
	}

	/**
	 * @param freightCharge
	 *            charges of the freight to be set.
	 */
	public void setFreightCharge(String freightCharge) {
		this.freightCharge = freightCharge;
	}

	/**
	 * @param goods
	 *            description of the goods to be set.
	 */
	public void setGoods(String goods) {
		this.goods = goods;
	}

	/**
	 * @param loadingNo
	 *            number of the loading no to be set.
	 */
	public void setLoadingNo(String loadingNo) {
		this.loadingNo = loadingNo;
	}

	/**
	 * @param loadingNo1
	 *            number of the loading no to be set.
	 */
	public void setLoadingNo1(String loadingNo1) {
		this.loadingNo1 = loadingNo1;
	}

	/**
	 * @param loadingNoList
	 *            list of the loading no. to be set.
	 */
	public void setLoadingNoList(ArrayList loadingNoList) {
		this.loadingNoList = loadingNoList;
	}

	/**
	 * @param loadingNumber
	 *            number of the loading no. to be set.
	 */
	public void setLoadingNumber(String loadingNumber) {
		this.loadingNumber = loadingNumber;
	}

	/**
	 * @param mark
	 *            name of the mark to be set.
	 */
	public void setMark(String mark) {
		this.mark = mark;
	}

	/**
	 * @param measurement
	 *            details of the measurement to be set.
	 */
	public void setMeasurement(String measurement) {
		this.measurement = measurement;
	}

	/**
	 * @param mlo
	 *            name of the mlo to be set.
	 */
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	/**
	 * @param mloId
	 *            id of the mlo id to be set.
	 */
	public void setMloId(String mloId) {
		this.mloId = mloId;
	}

	/**
	 * @param mloIdList
	 *            list of the mlo id to be set.
	 */
	public void setMloIdList(ArrayList mloIdList) {
		this.mloIdList = mloIdList;
	}

	/**
	 * @param mloName
	 *            name of the mlo to be set.
	 */
	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	/**
	 * @param mloNameList
	 *            list of the mlo name to be set.
	 */
	public void setMloNameList(ArrayList mloNameList) {
		this.mloNameList = mloNameList;
	}

	/**
	 * @param noofBill
	 *            number of the no of bill to be set.
	 */
	public void setNoofBill(String noofBill) {
		this.noofBill = noofBill;
	}

	/**
	 * @param packages
	 *            details of the packages to be set.
	 */
	public void setPackages(String packages) {
		this.packages = packages;
	}

	/**
	 * @param paidAt
	 *            paid details of the freight to be set.
	 */
	public void setPaidAt(String paidAt) {
		this.paidAt = paidAt;
	}

	/**
	 * @param party
	 *            name of the notify party to be set.
	 */
	public void setParty(String party) {
		this.party = party;
	}

	/**
	 * @param pod
	 *            name of the pod to be set.
	 */
	public void setPod(String pod) {
		this.pod = pod;
	}

	/**
	 * @param podId
	 *            id of the pod id to be set.
	 */
	public void setPodId(String podId) {
		this.podId = podId;
	}

	/**
	 * @param pol1
	 *            name of the pol to be set.
	 */
	public void setPol1(String pol1) {
		this.pol1 = pol1;
	}

	/**
	 * @param polId
	 *            id of the pol to be set.
	 */
	public void setPolId(String polId) {
		this.polId = polId;
	}

	/**
	 * @param receipt
	 *            value of the receipt to be set.
	 */
	public void setReceipt(String receipt) {
		this.receipt = receipt;
	}

	/**
	 * @param service
	 *            name of the service to be set.
	 */
	public void setService(String service) {
		this.service = service;
	}

	/**
	 * @param shipper
	 *            name of the shipper to be set.
	 */
	public void setShipper(String shipper) {
		this.shipper = shipper;
	}

	/**
	 * @param shipperId
	 *            id of the shipper to be set.
	 */
	public void setShipperId(String string) {
		this.shipperId = string;
	}

	/**
	 * @param shipperRef
	 *            name of the shipper ref to be set.
	 */
	public void setShipperRef(String shipperRef) {
		this.shipperRef = shipperRef;
	}

	/**
	 * @param tempControl
	 *            details of the temperature control to be set.
	 */
	public void setTempControl(String tempControl) {
		this.tempControl = tempControl;
	}

	/**
	 * @param total
	 *            amount of the total to be set.
	 */
	public void setTotal(String total) {
		this.total = total;
	}

	/**
	 * @param vessel
	 *            name of the vessel to be set.
	 */
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	/**
	 * @param voyage
	 *            name of the voyage to be set.
	 */
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	/**
	 * @param voyage1
	 *            name of the voyage to be set.
	 */
	public void setVoyage1(String voyage1) {
		this.voyage1 = voyage1;
	}

	/**
	 * @param voyageList
	 *            list of the voyage to be set.
	 */
	public void setVoyageList(ArrayList voyageList) {
		this.voyageList = voyageList;
	}

	/**
	 * @param weight
	 *            details of the weight to be set.
	 */
	public void setWeight(String weight) {
		this.weight = weight;
	}

	/**
	 * @return
	 */
	public String getAbilldate() {
		return abilldate;
	}

	/**
	 * @return
	 */
	public String getAbillno() {
		return abillno;
	}

	/**
	 * @param abilldate
	 *            details of the bill date to be set.
	 */
	public void setAbilldate(String abilldate) {
		this.abilldate = abilldate;
	}

	/**
	 * @param weight
	 *            details of the weight to be set.
	 */
	public void setAbillno(String abillno) {
		this.abillno = abillno;
	}

	/**
	 * @return fblVoyage
	 */
	public String getFblVoyage1() {
		return fblVoyage1;
	}

	/**
	 * @param fblVoyage
	 */
	public void setFblVoyage1(String fblVoyage1) {
		this.fblVoyage1 = fblVoyage1;
	}

	/**
	 * @return
	 */
	public String getFpod() {
		return fpod;
	}

	/**
	 * @return
	 */
	public String getPot() {
		return pot;
	}

	/**
	 * @param fpod
	 */
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	/**
	 * @param pot
	 */
	public void setPot(String pot) {
		this.pot = pot;
	}

	/**
	 * @return
	 */
	public ArrayList getShpins_list() {
		return shpins_list;
	}

	/**
	 * @param list
	 */
	public void setShpins_list(ArrayList list) {
		shpins_list = list;
	}

	/**
	 * @return
	 */
	public String getShpcontainer_NO() {
		return shpcontainer_NO;
	}

	/**
	 * @return
	 */
	public String getShppod() {
		return shppod;
	}

	/**
	 * @return
	 */
	public String getShppol() {
		return shppol;
	}

	/**
	 * @return
	 */
	public String getShpsize() {
		return shpsize;
	}

	/**
	 * @return
	 */

	/**
	 * @param string
	 */
	public void setShpcontainer_NO(String string) {
		shpcontainer_NO = string;
	}

	/**
	 * @param string
	 */
	public void setShppod(String string) {
		shppod = string;
	}

	/**
	 * @param string
	 */
	public void setShppol(String string) {
		shppol = string;
	}

	/**
	 * @param string
	 */
	public void setShpsize(String string) {
		shpsize = string;
	}

	/**
	 * @param string
	 */

	/**
	 * @return
	 */
	public double getShpweight() {
		return shpweight;
	}

	/**
	 * @param d
	 */
	public void setShpweight(double d) {
		shpweight = d;
	}

	/**
	 * @return
	 */
	public double getTotweight() {
		return totweight;
	}

	/**
	 * @param d
	 */
	public void setTotweight(double d) {
		totweight = d;
	}

	/**
	 * @return
	 */
	public String getVesselId() {
		return vesselId;
	}

	/**
	 * @param string
	 */
	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	/**
	 * @return
	 */
	public String getTotalweight() {
		return totalweight;
	}

	/**
	 * @param string
	 */
	public void setTotalweight(String string) {
		totalweight = string;
	}

	/**
	 * @return
	 */
	public String getSailingDate() {
		return sailingDate;
	}

	/**
	 * @param string
	 */
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	/**
	 * @return
	 */
	public String getSinFlag() {
		return sinFlag;
	}

	/**
	 * @param string
	 */
	public void setSinFlag(String string) {
		sinFlag = string;
	}

	/**
	 * @return
	 */
	public String getPod2() {
		return pod2;
	}

	/**
	 * @return
	 */
	public String getPol2() {
		return pol2;
	}

	/**
	 * @return
	 */
	public String getVoyage2() {
		return voyage2;
	}

	/**
	 * @param string
	 */
	public void setPod2(String string) {
		pod2 = string;
	}

	/**
	 * @param string
	 */
	public void setPol2(String string) {
		pol2 = string;
	}

	/**
	 * @param string
	 */
	public void setVoyage2(String string) {
		voyage2 = string;
	}

	/**
	 * @return
	 */
	public String getTermsOfShipMent() {
		return termsOfShipMent;
	}

	/**
	 * @param string
	 */
	public void setTermsOfShipMent(String string) {
		termsOfShipMent = string;
	}
}
