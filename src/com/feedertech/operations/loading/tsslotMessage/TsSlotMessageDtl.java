package com.feedertech.operations.loading.tsslotMessage;

public class TsSlotMessageDtl {

	private String mlo = null;
	private String slot = null;
	private String container_NO = null;
	private String size;
	private String status = null;

	private long stowage;
	private double weight;
	private String pol = null;
	private String pod = null;
	private String fpod = null;
	private String thru_Bl = null;
	private String refertemp = null;
	private String imco_class = null;
	private String oog_un_no = null;
	private String oog_L = null;
	private String oog_W = null;
	private String oog_H = null;
	private String remarks = null;
	private String voyageIdwithdir = null;
	private String slot_dtl_id = null;
	private String slot_hdr_id = null;
	private String mlo_name = null;
	private String slot_name = null;
	private String Notify1Addrress = null;
	private String dpwContainerSize = null;
	private int sl_no;
	private String voyage_id = null;
	private String vessel = null;
	private String sail_date = null;
	private String contr_type = null;
	private String clas = null;
	private String setting = null;
	private String slotloss = null;
	private String height = null;
	private String opt_port = null;
	private String ladenempty = null;
	private String CargoDesc1 = null;
	// Code Added by paragon-Rajen
	private String transhipmentmode = null;
	private String tradecode = null;
	private String shippername = null;
	private String shipperaddress = null;
	private String shippercountrycode = null;
	private String cargocode = null;
	private String consigneecode = null;
	private String consigneename = null;
	private String consigneeaddress = null;
	private String notifyname = null;
	private String checkdigit = null;
	private String notifyaddress = null;
	private String marksnumbers = null;
	private String cargodescription = null;
	private double commoditycode = 0;
	private String commoditydesc = null;
	private double packages = 0;
	private String packagetype = null;
	private String packagetypecode = null;
	private String refereq = null;
	private String polseqno = null;
	private double consignmentvolume = 0;
	private String dangerousgoodsindicator = null;
	private String sealnumber = null;
	private String minTempreq = null;
	// Code Ended

	private String mloCodePopup = null;
	private String mloNamePopup = null;
	private String mloshrtNamePopup = null;
	private boolean active = false;
	private boolean check = false;
	private boolean select;
	private String mlo_iso_code = null;

	private String portIso = null;

	private String fpodval = null;
	boolean fpodcheck = false;

	private String BillLoadingNo = null;
	private String PartneringLine = null;
	private String PartneringAgentCode = null;
	private String Polorgin = null;
	private String Polloading = null;

	private String DOL = null;
	private String ManifestRegNo = null;
	private String TransMode = null;
	private String BOLOwnerName = null;
	private String BOLOwnerAdd = null;
	private String CargoInd = null;
	private String StorageReqCode = null;
	private String ContServiceType = null;
	private String CountryOforgin = null;
	private String OrgConsName = null;
	private String OrgConsAddress = null;
	private String OrgVesselName = null;
	private String OrgVoyageNo = null;
	private String OrgBolNo = null;
	private String OrgShipperName = null;
	private String OrgShipperAdd = null;
	private String ShipperAdd = null;
	private String CNEECode = null;
	private String CNEEName = null;
	private String CNEEAddr = null;
	private String Notify1Code = null;
	private String Notify1Name = null;
	private String Notify1Addr = null;
	private String Notify2Code = null;
	private String Notify2Name = null;
	private String Notify2Addr = null;
	private String Notify3Code = null;
	private String Notify3Name = null;
	private String Notify3Addr = null;
	private String MarkNumber = null;
	private String CommCode = null;
	private String CommDesc = null;
	private String Package = null;
	private String ContainerNo = null;
	private String CargoVolumeCube = null;
	private String TotalQnty = null;
	private String FrightTonne = null;
	private String NoOfPallets = null;
	private String SlacInd = null;
	private String ContCarriage = null;
	private String Containernumber1 = null;
	private String CheckDigit1 = null;
	private double TareWeightMT;
	private String SealNo = null;
	private String MarksNum1 = null;
	private String CargoDesc = null;
	private String NewIndicator = null;
	private String CommtyCode = null;
	private String CNEEPackage = null;
	private String PackageType1 = null;
	private String PackageTypeCode1 = null;
	private String NoofPallets1 = null;
	private String CNEEWeightKg = null;
	private String CNEEVolumeCube = null;
	private String DangGoodsInd = null;
	private String IMOClassNo = null;
	private String UnDangGoodsInd = null;
	private String FlashPoint = null;
	private String TempUnit = null;
	private String StorageReqdangGoods = null;
	private String Refgreq = null;
	private String MaxTempreq = null;
	private String MinTempreq = null;
	private String billladingNo = null;
	private String portCodeOfOrgin = null;
	private String portCodeOfLoading = null;
	private String portCodeOfDischarge = null;
	private String portCodeOfDestination = null;
	private long containersize = 0;
	private String shipname = null;
	private String shippaddress = null;
	private int serialNo;
	
	
	private String isocode;

	public void setNotify1Addrress(String Notify1Addrress) {
		this.Notify1Addrress = Notify1Addrress;

	}

	public String getNotify1Addrress() {
		return Notify1Addrress;
	}

	public void SetContainersize(long containersize) {
		this.containersize = this.containersize;

	}

	public long getContainersize() {
		return containersize;

	}

	public void setShipname(String shipname) {
		this.shipname = shipname;
	}

	public String getShipname() {
		return shipname;
	}

	public String getShippaddress() {
		return shippaddress;
	}

	public void setShippaddress(String shippaddress) {
		this.shippaddress = shippaddress;
	}

	public void setBillladingNo(String billladingNo) {
		this.billladingNo = billladingNo;
	}

	public String getBillladingNo() {
		return billladingNo;
	}

	public void setdpwContainerSize(String dpwContainerSize) {
		this.dpwContainerSize = dpwContainerSize;
	}

	public String getdpwContainerSize() {
		return dpwContainerSize;
	}

	public void setMinTempreq(String MinTempreq) {
		this.MinTempreq = MinTempreq;
	}

	public String getMinTempreq() {
		return MinTempreq;
	}

	public void setMaxTempreq(String MaxTempreq) {
		this.MaxTempreq = MaxTempreq;
	}

	public String getMaxTempreq() {
		return MaxTempreq;
	}

	public void setRefgreq(String Refgreq) {
		this.Refgreq = Refgreq;
	}

	public String getRefgreq() {
		return Refgreq;
	}

	public void setStorageReqdangGoods(String StorageReqdangGoods) {
		this.StorageReqdangGoods = StorageReqdangGoods;
	}

	public String getStorageReqdangGoods() {
		return StorageReqdangGoods;
	}

	public void setTempUnit(String TempUnit) {
		this.TempUnit = TempUnit;
	}

	public String getTempUnit() {
		return TempUnit;
	}

	public void setFlashPoint(String FlashPoint) {
		this.FlashPoint = FlashPoint;
	}

	public String getFlashPoint() {
		return FlashPoint;
	}

	public void setUnDangGoodsInd(String UnDangGoodsInd) {
		this.UnDangGoodsInd = UnDangGoodsInd;
	}

	public void setCargoDesc1(String CargoDesc1) {
		this.CargoDesc1 = CargoDesc1;
	}

	public String getCargoDesc1() {
		return CargoDesc1;
	}

	public String getUnDangGoodsInd() {
		return UnDangGoodsInd;
	}

	public void setIMOClassNo(String IMOClassNo) {
		this.IMOClassNo = IMOClassNo;
	}

	public String getIMOClassNo() {
		return IMOClassNo;
	}

	public void setDangGoodsInd(String DangGoodsInd) {
		this.DangGoodsInd = DangGoodsInd;
	}

	public String getDangGoodsInd() {
		return DangGoodsInd;
	}

	public void setCNEEVolumeCube(String CNEEVolumeCube) {
		this.CNEEVolumeCube = CNEEVolumeCube;
	}

	public String getCNEEVolumeCube() {
		return CNEEVolumeCube;
	}

	public void setCNEEWeightKg(String CNEEWeightKg) {
		this.CNEEWeightKg = CNEEWeightKg;
	}

	public String getCNEEWeightKg() {
		return CNEEWeightKg;
	}

	public void setNoofPallets1(String NoofPallets1) {
		this.NoofPallets1 = NoofPallets1;
	}

	public String getNoofPallets1() {
		return NoofPallets1;
	}

	public void setPackageTypeCode1(String PackageTypeCode1) {
		this.PackageTypeCode1 = PackageTypeCode1;
	}

	public String getPackageTypeCode1() {
		return PackageTypeCode1;
	}

	public void setPackageType1(String PackageType1) {
		this.PackageType1 = PackageType1;
	}

	public String getPackageType1() {
		return PackageType1;
	}

	public void setCNEEPackage(String CNEEPackage) {
		this.CNEEPackage = CNEEPackage;
	}

	public String getCNEEPackage() {
		return CNEEPackage;
	}

	public void setCommtyCode(String CommtyCode) {
		this.CommtyCode = CommtyCode;
	}

	public String getCommtyCode() {
		return CommtyCode;
	}

	public void setNewIndicator(String NewIndicator) {
		this.NewIndicator = NewIndicator;
	}

	public String getNewIndicator() {
		return NewIndicator;
	}

	public void setCargoDesc(String CargoDesc) {
		this.CargoDesc = CargoDesc;
	}

	public String getCargoDesc() {
		return CargoDesc;
	}

	public void setMarksNum1(String MarksNum1) {
		this.MarksNum1 = MarksNum1;
	}

	public String getMarksNum1() {
		return MarksNum1;
	}

	public void setSealNo(String SealNo) {
		this.SealNo = SealNo;
	}

	public String getSealNo() {
		return SealNo;
	}

	public void setTareWeightMT(double TareWeightMT) {
		this.TareWeightMT = TareWeightMT;
	}

	public double getTareWeightMT() {
		return TareWeightMT;
	}

	public void setCheckDigit1(String CheckDigit1) {
		this.CheckDigit1 = CheckDigit1;
	}

	public String getCheckDigit1() {
		return CheckDigit1;
	}

	public void setContainernumber1(String Containernumber1) {
		this.Containernumber1 = Containernumber1;
	}

	public String getContainernumber1() {
		return Containernumber1;
	}

	public void setContCarriage(String ContCarriage) {
		this.ContCarriage = ContCarriage;
	}

	public String getContCarriage() {
		return ContCarriage;
	}

	public void setSlacInd(String SlacInd) {
		this.SlacInd = SlacInd;
	}

	public String getSlacInd() {
		return SlacInd;
	}

	public void setNoOfPallets(String NoOfPallets) {
		this.NoOfPallets = NoOfPallets;
	}

	public String getNoOfPallets() {
		return NoOfPallets;
	}

	public void setFrightTonne(String FrightTonne) {
		this.FrightTonne = FrightTonne;
	}

	public String getFrightTonne() {
		return FrightTonne;
	}

	public void setTotalQnty(String TotalQnty) {
		this.TotalQnty = TotalQnty;
	}

	public String getTotalQnty() {
		return TotalQnty;
	}

	public void setCargoVolumeCube(String CargoVolumeCube) {
		this.CargoVolumeCube = CargoVolumeCube;
	}

	public String getCargoVolumeCube() {
		return CargoVolumeCube;
	}

	public void setContainerNo(String ContainerNo) {
		this.ContainerNo = ContainerNo;
	}

	public String getContainerNo() {
		return ContainerNo;
	}

	public void setPackage(String Package) {
		this.Package = Package;
	}

	public String getPackage() {
		return Package;
	}

	public void setCommDesc(String CommDesc) {
		this.CommDesc = CommDesc;
	}

	public String getCommDesc() {
		return CommDesc;
	}

	public void setCommCode(String CommCode) {
		this.CommCode = CommCode;
	}

	public String getCommCode() {
		return CommCode;
	}

	public void setMarkNumber(String MarkNumber) {
		this.MarkNumber = MarkNumber;
	}

	public String getMarkNumber() {
		return MarkNumber;
	}

	public void setNotify3Addr(String Notify3Addr) {
		this.Notify3Addr = Notify3Addr;
	}

	public String getNotify3Addr() {
		return Notify3Addr;
	}

	public void setNotify3Name(String Notify3Name) {
		this.Notify3Name = Notify3Name;
	}

	public String getNotify3Name() {
		return Notify3Name;
	}

	public void setNotify3Code(String Notify3Code) {
		this.Notify3Code = Notify3Code;
	}

	public String getNotify3Code() {
		return Notify3Code;
	}

	public void setNotify2Addr(String Notify2Addr) {
		this.Notify2Addr = Notify2Addr;
	}

	public String getNotify2Addr() {
		return Notify2Addr;
	}

	public void setNotify2Name(String Notify2Name) {
		this.Notify2Name = Notify2Name;
	}

	public String getNotify2Name() {
		return Notify2Name;
	}

	public void setNotify2Code(String Notify2Code) {
		this.Notify2Code = Notify2Code;
	}

	public String getNotify2Code() {
		return Notify2Code;
	}

	public void setNotify1Addr(String Notify1Addr) {
		this.Notify1Addr = Notify1Addr;
	}

	public String getNotify1Addr() {
		return Notify1Addr;
	}

	public void setNotify1Name(String Notify1Name) {
		this.Notify1Name = Notify1Name;
	}

	public String getNotify1Name() {
		return Notify1Name;
	}

	public void setNotify1Code(String Notify1Code) {
		this.Notify1Code = Notify1Code;
	}

	public String getNotify1Code() {
		return Notify1Code;
	}

	public void setCNEEAddr(String CNEEAddr) {
		this.CNEEAddr = CNEEAddr;
	}

	public String getCNEEAddr() {
		return CNEEAddr;
	}

	public void setCNEEName(String CNEEName) {
		this.CNEEName = CNEEName;
	}

	public String getCNEEName() {
		return CNEEName;
	}

	public void setCNEECode(String CNEECode) {
		this.CNEECode = CNEECode;
	}

	public String getCNEECode() {
		return CNEECode;
	}

	public void setShipperAdd(String ShipperAdd) {
		this.ShipperAdd = ShipperAdd;
	}

	public String getShipperAdd() {
		return ShipperAdd;
	}

	public void setOrgShipperAdd(String OrgShipperAdd) {
		this.OrgShipperAdd = OrgShipperAdd;
	}

	public String getOrgShipperAdd() {
		return OrgShipperAdd;
	}

	public void setOrgShipperName(String OrgShipperName) {
		this.OrgShipperName = OrgShipperName;
	}

	public String getOrgShipperName() {
		return OrgShipperName;
	}

	public void setOrgBolNo(String OrgBolNo) {
		this.OrgBolNo = OrgBolNo;
	}

	public String getOrgBolNo() {
		return OrgBolNo;
	}

	public void setOrgVoyageNo(String OrgVoyageNo) {
		this.OrgVoyageNo = OrgVoyageNo;
	}

	public String getOrgVoyageNo() {
		return OrgVoyageNo;
	}

	public void setOrgVesselName(String OrgVesselName) {
		this.OrgVesselName = OrgVesselName;
	}

	public String getOrgVesselName() {
		return OrgVesselName;
	}

	public void setOrgConsAddress(String OrgConsAddress) {
		this.OrgConsAddress = OrgConsAddress;
	}

	public String getOrgConsAddress() {
		return OrgConsAddress;
	}

	public void setOrgConsName(String OrgConsName) {
		this.OrgConsName = OrgConsName;
	}

	public String getOrgConsName() {
		return OrgConsName;
	}

	public void setCountryOforgin(String CountryOforgin) {
		this.CountryOforgin = CountryOforgin;
	}

	public String getCountryOforgin() {
		return CountryOforgin;
	}

	public void setContServiceType(String ContServiceType) {
		this.ContServiceType = ContServiceType;
	}

	public String getContServiceType() {
		return ContServiceType;
	}

	public void setStorageReqCode(String StorageReqCode) {
		this.StorageReqCode = StorageReqCode;
	}

	public String getStorageReqCode() {
		return StorageReqCode;
	}

	public void setCargoInd(String CargoInd) {
		this.CargoInd = CargoInd;
	}

	public String getCargoInd() {
		return CargoInd;
	}

	public void setBOLOwnerAdd(String BOLOwnerAdd) {
		this.BOLOwnerAdd = BOLOwnerAdd;
	}

	public String getBOLOwnerAdd() {
		return BOLOwnerAdd;
	}

	public void setBOLOwnerName(String BOLOwnerName) {
		this.BOLOwnerName = BOLOwnerName;
	}

	public String getBOLOwnerName() {
		return BOLOwnerName;
	}

	public void setTransMode(String TransMode) {
		this.TransMode = TransMode;
	}

	public String getTransMode() {
		return TransMode;
	}

	public void setManifestRegNo(String ManifestRegNo) {
		this.ManifestRegNo = ManifestRegNo;
	}

	public String getManifestRegNo() {
		return ManifestRegNo;
	}

	public void setDOL(String DOL) {
		this.DOL = DOL;
	}

	public String getDOL() {
		return DOL;
	}

	public void setPolloading(String Polloading) {
		this.Polloading = Polloading;
	}

	public String getPolloading() {
		return Polloading;
	}

	public void setPolorgin(String Polorgin) {
		this.Polorgin = Polorgin;
	}

	public String getPolorgin() {
		return Polorgin;
	}

	public void setPartneringAgentCode(String PartneringAgentCode) {
		this.PartneringAgentCode = PartneringAgentCode;
	}

	public String getPartneringAgentCode() {
		return PartneringAgentCode;
	}

	public void setPartneringLine(String PartneringLine) {
		this.PartneringLine = PartneringLine;
	}

	public String getPartneringLine() {
		return PartneringLine;
	}

	public String getBillLoadingNo() {
		return BillLoadingNo;
	}

	public void setBillLoadingNo(String BillLoadingNo) {
		this.BillLoadingNo = BillLoadingNo;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.simatech.feeder.bom.CoreBusinessObject#toString()
	 */
	@Override
	public String toString() {
		StringBuffer bf = new StringBuffer();
		bf.append(mlo + "," + slot + "," + container_NO);

		return bf.toString();
	}

	/**
	 * @return
	 */
	public String getContainer_NO() {
		return container_NO;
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
	public String getImco_class() {
		return imco_class;
	}

	/**
	 * @return
	 */
	public String getsealnumber() {
		return sealnumber;
	}

	/**
	 * @return
	 */
	public String getMlo() {
		return mlo;
	}

	/**
	 * @return
	 */
	public String getOog_H() {
		return oog_H;
	}

	/**
	 * @return
	 */
	public String getOog_L() {
		return oog_L;
	}

	/**
	 * @return
	 */
	public String getOog_un_no() {
		return oog_un_no;
	}

	/**
	 * @return
	 */
	public String getOog_W() {
		return oog_W;
	}

	/**
	 * @return
	 */
	public String getPod() {
		return pod;
	}

	/**
	 * @return
	 */
	public String getPol() {
		return pol;
	}

	/**
	 * @return
	 */
	public String getRefertemp() {
		return refertemp;
	}

	/**
	 * @return
	 */
	public String getRemarks() {
		return remarks;
	}

	/**
	 * @param string
	 */
	public String getTranshipmentmode() {
		return transhipmentmode;
	}

	/**
	 * @param string
	 */
	public String getTradecode() {
		return tradecode;
	}

	/**
	 * @param string
	 */
	public String getShippername() {
		return shippername;
	}

	/**
	 * @param string
	 */
	public String getShipperaddress() {
		return shipperaddress;
	}

	/**
	 * @param string
	 */
	public String getShippercountrycode() {
		return shippercountrycode;
	}

	/**
	 * @param string
	 */
	public String getCargocode() {
		return cargocode;
	}

	/**
	 * @param string
	 */
	public String getConsigneecode() {
		return consigneecode;
	}

	/**
	 * @param string
	 */
	public String getConsigneename() {
		return consigneename;
	}

	/**
	 * @param string
	 */
	public String getConsigneeaddress() {
		return consigneeaddress;
	}

	/**
	 * @param string
	 */
	public String getNotifyname() {
		return notifyname;
	}

	/**
	 * @param string
	 */
	public String getCheckDigit() {
		return checkdigit;
	}

	/**
	 * @param string
	 */
	public String getNotifyaddress() {
		return notifyaddress;
	}

	/**
	 * @param string
	 */
	public String getMarksnumbers() {
		return marksnumbers;
	}

	/**
	 * @param string
	 */
	public String getCargodescription() {
		return cargodescription;
	}

	/**
	 * @param string
	 */
	public double getCommoditycode() {
		return commoditycode;
	}

	/**
	 * @param string
	 */
	public String getCommoditydesc() {
		return commoditydesc;
	}

	/**
	 * @param string
	 */
	public double getPackages() {
		return packages;
	}

	/**
	 * @param string
	 */
	public String getPackagetype() {
		return packagetype;
	}

	/**
	 * @param string
	 */
	public String getRefereq() {
		return refereq;
	}

	/**
	 * @param string
	 */
	public String getPackagetypecode() {
		return packagetypecode;
	}

	/**
	 * @param string
	 */
	public double getConsignmentvolume() {
		return consignmentvolume;
	}

	/**
	 * @param string
	 */
	public String getDangerousgoodsindicator() {
		return dangerousgoodsindicator;
	}

	/**
	 * @return
	 */
	public String getSize() {
		return size;
	}

	/**
	 * @return
	 */
	public String getSlot() {
		return slot;
	}

	/**
	 * @return
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * @return
	 */
	public long getStowage() {
		return stowage;
	}

	/**
	 * @return
	 */
	public String getThru_Bl() {
		return thru_Bl;
	}

	/**
	 * @return
	 */
	public double getWeight() {
		return weight;
	}

	/**
	 * @param string
	 */
	public void setContainer_NO(String container_NO) {
		this.container_NO = container_NO;
	}

	/**
	 * @param string
	 */
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	/**
	 * @param string
	 */
	public void setImco_class(String imco_class) {
		this.imco_class = imco_class;
	}

	/**
	 * @param string
	 */
	public void setsealnumber(String sealnumber) {
		this.sealnumber = sealnumber;
	}

	/**
	 * @param string
	 */
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	/**
	 * @param string
	 */
	public void setOog_H(String oog_H) {
		this.oog_H = oog_H;
	}

	/**
	 * @param string
	 */
	public void setOog_L(String oog_L) {
		this.oog_L = oog_L;
	}

	/**
	 * @param string
	 */
	public void setOog_un_no(String oog_un_no) {
		this.oog_un_no = oog_un_no;
	}

	/**
	 * @param string
	 */
	public void setOog_W(String oog_W) {
		this.oog_W = oog_W;
	}

	/**
	 * @param string
	 */
	public void setPod(String pod) {
		this.pod = pod;
	}

	/**
	 * @param string
	 */
	public void setPol(String pol) {
		this.pol = pol;
	}

	/**
	 * @param string
	 */
	public void setRefertemp(String refertemp) {
		this.refertemp = refertemp;
	}

	/**
	 * @param string
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	/**
	 * @param string
	 */
	public void setTranshipmentmode(String transhipmentmode) {
		this.transhipmentmode = transhipmentmode;
	}

	/**
	 * @param string
	 */
	public void setTrdeCode(String tradecode) {
		this.tradecode = tradecode;
	}

	/**
	 * @param string
	 */
	public void setShipperName(String shippername) {
		this.shippername = shippername;
	}

	/**
	 * @param string
	 */
	public void setShipperaddress(String shipperaddress) {
		this.shipperaddress = shipperaddress;
	}

	/**
	 * @param string
	 */
	public void setShipperCountryCode(String shippercountrycode) {
		this.shippercountrycode = shippercountrycode;
	}

	/**
	 * @param string
	 */
	public void setCargocode(String cargocode) {
		this.cargocode = cargocode;
	}

	/**
	 * @param string
	 */
	public void setConsigneecode(String consigneecode) {
		this.consigneecode = consigneecode;
	}

	/**
	 * @param string
	 */
	public void setConsigneename(String consigneename) {
		this.consigneename = consigneename;
	}

	/**
	 * @param string
	 */
	public void setConsigneeaddress(String consigneeaddress) {
		this.consigneeaddress = consigneeaddress;
	}

	/**
	 * @param string
	 */
	public void setNotifyname(String notifyname) {
		this.notifyname = notifyname;
	}

	/**
	 * @param string
	 */
	public void setCheckdigit(String checkdigit) {
		this.checkdigit = checkdigit;
	}

	/**
	 * @param string
	 */
	public void setNotifyaddress(String notifyaddress) {
		this.notifyaddress = notifyaddress;
	}

	/**
	 * @param string
	 */
	public void setMarksnumbers(String marksnumbers) {
		this.marksnumbers = marksnumbers;
	}

	/**
	 * @param string
	 */
	public void setCargodescription(String cargodescription) {
		this.cargodescription = cargodescription;
	}

	/**
	 * @param string
	 */
	public void setCommoditycode(double commoditycode) {
		this.commoditycode = commoditycode;
	}

	/**
	 * @param string
	 */
	public void setCommoditydesc(String commoditydesc) {
		this.commoditydesc = commoditydesc;
	}

	/**
	 * @param string
	 */
	public void setPackages(double packages) {
		this.packages = packages;
	}

	/**
	 * @param string
	 */
	public void setPackagetype(String packagetype) {
		this.packagetype = packagetype;
	}

	/**
	 * @param string
	 */
	public void setRefereq(String refereq) {
		this.refereq = refereq;
	}

	/**
	 * @param string
	 */
	public void setPackagetypecode(String packagetypecode) {
		this.packagetypecode = packagetypecode;
	}

	/**
	 * @param string
	 */
	public void setConsignmentvolume(double consignmentvolume) {
		this.consignmentvolume = consignmentvolume;
	}

	/**
	 * @param string
	 */
	public void setDangerousgoodsindicator(String dangerousgoodsindicator) {
		this.dangerousgoodsindicator = dangerousgoodsindicator;
	}

	/**
	 * @param string
	 */
	public void setSize(String size) {
		this.size = size;
	}

	/**
	 * @param string
	 */
	public void setSlot(String slot) {
		this.slot = slot;
	}

	/**
	 * @param string
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * @param string
	 */
	public void setStowage(long stowage) {
		this.stowage = stowage;
	}

	/**
	 * @param string
	 */
	public void setThru_Bl(String thru_Bl) {
		this.thru_Bl = thru_Bl;
	}

	/**
	 * @param d
	 */
	public void setWeight(double weight) {
		this.weight = weight;
	}

	/**
	 * @return
	 */
	public String getSlot_dtl_id() {
		return slot_dtl_id;
	}

	/**
	 * @param string
	 */
	public void setSlot_dtl_id(String slot_dtl_id) {
		this.slot_dtl_id = slot_dtl_id;
	}

	/**
	 * @return
	 */
	public String getMlo_name() {
		return mlo_name;
	}

	/**
	 * @return
	 */
	public String getSlot_name() {
		return slot_name;
	}

	/**
	 * @param string
	 */
	public void setMlo_name(String mlo_name) {
		this.mlo_name = mlo_name;
	}

	/**
	 * @param string
	 */
	public void setSlot_name(String slot_name) {
		this.slot_name = slot_name;
	}

	/**
	 * @return
	 */
	public String getSlot_hdr_id() {
		return slot_hdr_id;
	}

	/**
	 * @param string
	 */
	public void setSlot_hdr_id(String slot_hdr_id) {
		this.slot_hdr_id = slot_hdr_id;
	}

	/**
	 * @return
	 */
	public int getSl_no() {
		return sl_no;
	}

	/**
	 * @param string
	 */
	public void setSl_no(int sl_no) {
		this.sl_no = sl_no;
	}

	/**
	 * @return
	 */
	public String getVessel() {
		return vessel;
	}

	/**
	 * @return
	 */
	public String getVoyage_id() {
		return voyage_id;
	}

	/**
	 * @param string
	 */
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	/**
	 * @param string
	 */
	public void setVoyage_id(String voyage_id) {
		this.voyage_id = voyage_id;
	}

	/**
	 * @return
	 */
	public String getSail_date() {
		return sail_date;
	}

	/**
	 * @param string
	 */
	public void setSail_date(String sail_date) {
		this.sail_date = sail_date;
	}

	/**
	 * @return
	 */
	public String getClas() {
		return clas;
	}

	/**
	 * @return
	 */
	public String getContr_type() {
		return contr_type;
	}

	/**
	 * @return
	 */
	public String getHeight() {
		return height;
	}

	/**
	 * @return
	 */
	public String getOpt_port() {
		return opt_port;
	}

	/**
	 * @return
	 */
	public String getSetting() {
		return setting;
	}

	/**
	 * @param string
	 */
	public void setClas(String clas) {
		this.clas = clas;
	}

	/**
	 * @param string
	 */
	public void setContr_type(String contr_type) {
		this.contr_type = contr_type;
	}

	/**
	 * @param string
	 */
	public void setHeight(String height) {
		this.height = height;
	}

	/**
	 * @param string
	 */
	public void setOpt_port(String opt_port) {
		this.opt_port = opt_port;
	}

	/**
	 * @param string
	 */
	public void setSetting(String setting) {
		this.setting = setting;
	}

	/**
	 * @return
	 */
	public String getLadenempty() {
		return ladenempty;
	}

	/**
	 * @param string
	 */
	public void setLadenempty(String ladenempty) {
		this.ladenempty = ladenempty;
	}

	/**
	 * @return
	 */
	public String getMloCodePopup() {
		return mloCodePopup;
	}

	/**
	 * @return
	 */
	public String getMloNamePopup() {
		return mloNamePopup;
	}

	/**
	 * @param string
	 */
	public void setMloCodePopup(String mloCodePopup) {
		this.mloCodePopup = mloCodePopup;
	}

	/**
	 * @param string
	 */
	public void setMloNamePopup(String mloNamePopup) {
		this.mloNamePopup = mloNamePopup;
	}

	/**
	 * @return
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @return
	 */
	public boolean isCheck() {
		return check;
	}

	/**
	 * @param b
	 */
	public void setActive(boolean active) {
		this.active = active;
	}

	/**
	 * @param b
	 */
	public void setCheck(boolean check) {
		this.check = check;
	}

	public String getMloshrtNamePopup() {
		return mloshrtNamePopup;
	}

	/**
	 * @param string
	 */
	public void setMloshrtNamePopup(String mloshrtNamePopup) {
		this.mloshrtNamePopup = mloshrtNamePopup;
	}

	/**
	 * @return
	 */
	public String getMlo_iso_code() {
		return mlo_iso_code;
	}

	/**
	 * @param string
	 */
	public void setMlo_iso_code(String mlo_iso_code) {
		this.mlo_iso_code = mlo_iso_code;
	}

	/**
	 * @return
	 */
	public String getSlotloss() {
		return slotloss;
	}

	/**
	 * @param string
	 */
	public void setSlotloss(String slotloss) {
		this.slotloss = slotloss;
	}

	/**
	 * @return
	 */
	public String getFpodval() {
		return fpodval;
	}

	/**
	 * @param string
	 */
	public void setFpodval(String string) {
		fpodval = string;
	}

	/**
	 * @return
	 */
	public boolean isFpodcheck() {
		return fpodcheck;
	}

	/**
	 * @param b
	 */
	public void setFpodcheck(boolean b) {
		fpodcheck = b;
	}

	/**
	 * @return
	 */
	public String getVoyageIdwithdir() {
		return voyageIdwithdir;
	}

	/**
	 * @param string
	 */
	public void setVoyageIdwithdir(String voyageIdwithdir) {
		this.voyageIdwithdir = voyageIdwithdir;
	}

	/**
	 * @return
	 */
	public String getPortIso() {
		return portIso;
	}

	/**
	 * @param string
	 */
	public void setPortIso(String string) {
		portIso = string;
	}

	/**
	 * @return
	 */
	public String getPolseqno() {
		return polseqno;
	}

	/**
	 * @param string
	 */
	public void setPolseqno(String string) {
		polseqno = string;
	}

	public String getPortCodeOfOrgin() {
		return portCodeOfOrgin;
	}

	public void setPortCodeOfOrgin(String portCodeOfOrgin) {
		this.portCodeOfOrgin = portCodeOfOrgin;
	}

	public String getPortCodeOfLoading() {
		return portCodeOfLoading;
	}

	public void setPortCodeOfLoading(String portCodeOfLoading) {
		this.portCodeOfLoading = portCodeOfLoading;
	}

	public String getPortCodeOfDischarge() {
		return portCodeOfDischarge;
	}

	public void setPortCodeOfDischarge(String portCodeOfDischarge) {
		this.portCodeOfDischarge = portCodeOfDischarge;
	}

	public String getPortCodeOfDestination() {
		return portCodeOfDestination;
	}

	public void setPortCodeOfDestination(String portCodeOfDestination) {
		this.portCodeOfDestination = portCodeOfDestination;
	}

	public int getSerialNo() {
		return serialNo;
	}

	public void setSerialNo(int serialNo) {
		this.serialNo = serialNo;
	}

	public void setContainersize(long containersize) {
		this.containersize = containersize;
	}

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public String getIsocode() {
		return isocode;
	}

	public void setIsocode(String isocode) {
		this.isocode = isocode;
	}

}
