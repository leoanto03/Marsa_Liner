package com.feedertech.operations.loading.transSummary;

public class TransSummaryBean {
	private String id;
	private String text;
	private String port;
	private String dischargeDT;
	private String containerNo;
	private String exvoyage;
	private String noofday;
	private String customer;
	private String typeoffile;
	private String vessel;
	private String voyage;
	private String fromdate;
	private String todate;
	private String rotation;
	private String pol;
	private String pod;
	private String actualVoyage;
	private String sailingdate;
	private String shipmentterms;
	private String customershortname;
	private String originport;
	private String pot1;
	private String pot2;
	private String pot3;
	private String linecode;
	private String vesselName;
	private String voyageNo;
	private String crvoyage;
	private int m20;
	private int m40;
	private int m45;
	private int d20;
	private String remarks;
	private int d40;
	private int d45;
	private int r20;
	private int r40;
	private int ri20;
	private int ri40;
	private int di20;
	private int di40;
	private int mi20;
	private int mi40;
	private int oog20;
	private int oog40;
	private int dh40;
	private int mh40;
	private int rh40;
	private double weight;
	private int totalteus;
	private int imc5120;
	private int imc5140;
	private String bookingDtl;
	private int bookingexits;
	private boolean select;
	private String loadId;
	private String crvessel;
	private String filename;
	private String email;
	private String stackusage;
	private String loadvessel;
	private String loadrotation;
	private String transDtlId;
	private String countcontainer;
	private String loadApprove;
	private String datafrom;
	private String polseq;
	private String payerid;
	private String subslot;
	private String tvessel;
	private String tvoyage;
	private String noofinstalment;
	private String lvoyage;
	private String lvessel;
	private String exp_arrive_date;
	private int oogsl;
	private String origin_port;
	private String distination_port;
	private String stack;
	private String mrnno;
	private String billingTerms;
	private String tsdlfromdate;
	private String tsdltodate;
	private String specialrate;
	private String shipType;
	
	//PortInvoice Bean start//
	private String port_invoice_no;
	private String rotation_no;
	private String container_no;
	private String check_digit;
	private String iso_code;
	private String size_type;	
	private String charge_details;
	private String container_category;
	private String designation;
	private String container_status;
	private boolean success;
	private String missorexcess;
	//Port Invocie Bean end//
	
	private String stackusageid;
	private String stackusageidlist;


	public String getStackusageidlist() {
		return stackusageidlist;
	}

	public void setStackusageidlist(String stackusageidlist) {
		this.stackusageidlist = stackusageidlist;
	}

	public String getStackusageid() {
		return stackusageid;
	}

	public void setStackusageid(String stackusageid) {
		this.stackusageid = stackusageid;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getDischargeDT() {
		return dischargeDT;
	}

	public void setDischargeDT(String dischargeDT) {
		this.dischargeDT = dischargeDT;
	}

	public String getContainerNo() {
		return containerNo;
	}

	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}

	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	public String getNoofday() {
		return noofday;
	}

	public void setNoofday(String noofday) {
		this.noofday = noofday;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getFromdate() {
		return fromdate;
	}

	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}

	public String getTodate() {
		return todate;
	}

	public void setTodate(String todate) {
		this.todate = todate;
	}

	public String getRotation() {
		return rotation;
	}

	public void setRotation(String rotation) {
		this.rotation = rotation;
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

	public String getActualVoyage() {
		return actualVoyage;
	}

	public void setActualVoyage(String actualVoyage) {
		this.actualVoyage = actualVoyage;
	}

	public String getSailingdate() {
		return sailingdate;
	}

	public void setSailingdate(String sailingdate) {
		this.sailingdate = sailingdate;
	}

	public String getShipmentterms() {
		return shipmentterms;
	}

	public void setShipmentterms(String shipmentterms) {
		this.shipmentterms = shipmentterms;
	}

	public String getCustomershortname() {
		return customershortname;
	}

	public void setCustomershortname(String customershortname) {
		this.customershortname = customershortname;
	}

	public String getOriginport() {
		return originport;
	}

	public void setOriginport(String originport) {
		this.originport = originport;
	}

	public String getPot1() {
		return pot1;
	}

	public void setPot1(String pot1) {
		this.pot1 = pot1;
	}

	public String getPot2() {
		return pot2;
	}

	public void setPot2(String pot2) {
		this.pot2 = pot2;
	}

	public String getPot3() {
		return pot3;
	}

	public void setPot3(String pot3) {
		this.pot3 = pot3;
	}

	public String getLinecode() {
		return linecode;
	}

	public void setLinecode(String linecode) {
		this.linecode = linecode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public int getM20() {
		return m20;
	}

	public void setM20(int m20) {
		this.m20 = m20;
	}

	public int getM40() {
		return m40;
	}

	public void setM40(int m40) {
		this.m40 = m40;
	}

	public int getM45() {
		return m45;
	}

	public void setM45(int m45) {
		this.m45 = m45;
	}

	public int getD20() {
		return d20;
	}

	public void setD20(int d20) {
		this.d20 = d20;
	}

	public int getD40() {
		return d40;
	}

	public void setD40(int d40) {
		this.d40 = d40;
	}

	public int getD45() {
		return d45;
	}

	public void setD45(int d45) {
		this.d45 = d45;
	}

	public int getR20() {
		return r20;
	}

	public void setR20(int r20) {
		this.r20 = r20;
	}

	public int getR40() {
		return r40;
	}

	public void setR40(int r40) {
		this.r40 = r40;
	}

	public int getRi20() {
		return ri20;
	}

	public void setRi20(int ri20) {
		this.ri20 = ri20;
	}

	public int getRi40() {
		return ri40;
	}

	public void setRi40(int ri40) {
		this.ri40 = ri40;
	}

	public int getDi20() {
		return di20;
	}

	public void setDi20(int di20) {
		this.di20 = di20;
	}

	public int getDi40() {
		return di40;
	}

	public void setDi40(int di40) {
		this.di40 = di40;
	}

	public int getMi20() {
		return mi20;
	}

	public void setMi20(int mi20) {
		this.mi20 = mi20;
	}

	public int getMi40() {
		return mi40;
	}

	public void setMi40(int mi40) {
		this.mi40 = mi40;
	}

	public int getOog20() {
		return oog20;
	}

	public void setOog20(int oog20) {
		this.oog20 = oog20;
	}

	public int getOog40() {
		return oog40;
	}

	public void setOog40(int oog40) {
		this.oog40 = oog40;
	}

	public int getDh40() {
		return dh40;
	}

	public void setDh40(int dh40) {
		this.dh40 = dh40;
	}

	public int getMh40() {
		return mh40;
	}

	public void setMh40(int mh40) {
		this.mh40 = mh40;
	}

	public int getRh40() {
		return rh40;
	}

	public void setRh40(int rh40) {
		this.rh40 = rh40;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public int getTotalteus() {
		return totalteus;
	}

	public void setTotalteus(int totalteus) {
		this.totalteus = totalteus;
	}

	public int getImc5120() {
		return imc5120;
	}

	public void setImc5120(int imc5120) {
		this.imc5120 = imc5120;
	}

	public int getImc5140() {
		return imc5140;
	}

	public void setImc5140(int imc5140) {
		this.imc5140 = imc5140;
	}

	public String getBookingDtl() {
		return bookingDtl;
	}

	public void setBookingDtl(String bookingDtl) {
		this.bookingDtl = bookingDtl;
	}

	public int getBookingexits() {
		return bookingexits;
	}

	public void setBookingexits(int bookingexits) {
		this.bookingexits = bookingexits;
	}

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public String getLoadId() {
		return loadId;
	}

	public void setLoadId(String loadId) {
		this.loadId = loadId;
	}

	public String getCrvessel() {
		return crvessel;
	}

	public void setCrvessel(String crvessel) {
		this.crvessel = crvessel;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getCrvoyage() {
		return crvoyage;
	}

	public void setCrvoyage(String crvoyage) {
		this.crvoyage = crvoyage;
	}

	public String getTypeoffile() {
		return typeoffile;
	}

	public void setTypeoffile(String typeoffile) {
		this.typeoffile = typeoffile;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getStackusage() {
		return stackusage;
	}

	public void setStackusage(String stackusage) {
		this.stackusage = stackusage;
	}

	public String getLoadvessel() {
		return loadvessel;
	}

	public void setLoadvessel(String loadvessel) {
		this.loadvessel = loadvessel;
	}

	public String getLoadrotation() {
		return loadrotation;
	}

	public void setLoadrotation(String loadrotation) {
		this.loadrotation = loadrotation;
	}

	public String getTransDtlId() {
		return transDtlId;
	}

	public void setTransDtlId(String transDtlId) {
		this.transDtlId = transDtlId;
	}

	public String getCountcontainer() {
		return countcontainer;
	}

	public void setCountcontainer(String countcontainer) {
		this.countcontainer = countcontainer;
	}

	public String getLoadApprove() {
		return loadApprove;
	}

	public void setLoadApprove(String loadApprove) {
		this.loadApprove = loadApprove;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getDatafrom() {
		return datafrom;
	}

	public void setDatafrom(String datafrom) {
		this.datafrom = datafrom;
	}

	public String getPolseq() {
		return polseq;
	}

	public void setPolseq(String polseq) {
		this.polseq = polseq;
	}

	public String getPayerid() {
		return payerid;
	}

	public void setPayerid(String payerid) {
		this.payerid = payerid;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	public String getTvessel() {
		return tvessel;
	}

	public void setTvessel(String tvessel) {
		this.tvessel = tvessel;
	}

	public String getTvoyage() {
		return tvoyage;
	}

	public void setTvoyage(String tvoyage) {
		this.tvoyage = tvoyage;
	}

	public String getNoofinstalment() {
		return noofinstalment;
	}

	public void setNoofinstalment(String noofinstalment) {
		this.noofinstalment = noofinstalment;
	}

	public String getLvoyage() {
		return lvoyage;
	}

	public void setLvoyage(String lvoyage) {
		this.lvoyage = lvoyage;
	}

	public String getLvessel() {
		return lvessel;
	}

	public void setLvessel(String lvessel) {
		this.lvessel = lvessel;
	}

	public String getExp_arrive_date() {
		return exp_arrive_date;
	}

	public void setExp_arrive_date(String exp_arrive_date) {
		this.exp_arrive_date = exp_arrive_date;
	}

	public int getOogsl() {
		return oogsl;
	}

	public void setOogsl(int oogsl) {
		this.oogsl = oogsl;
	}

	public String getOrigin_port() {
		return origin_port;
	}

	public void setOrigin_port(String origin_port) {
		this.origin_port = origin_port;
	}

	public String getDistination_port() {
		return distination_port;
	}

	public void setDistination_port(String distination_port) {
		this.distination_port = distination_port;
	}

	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getMrnno() {
		return mrnno;
	}

	public void setMrnno(String mrnno) {
		this.mrnno = mrnno;
	}

	public String getBillingTerms() {
		return billingTerms;
	}

	public void setBillingTerms(String billingTerms) {
		this.billingTerms = billingTerms;
	}

	public String getTsdlfromdate() {
		return tsdlfromdate;
	}

	public void setTsdlfromdate(String tsdlfromdate) {
		this.tsdlfromdate = tsdlfromdate;
	}

	public String getTsdltodate() {
		return tsdltodate;
	}

	public void setTsdltodate(String tsdltodate) {
		this.tsdltodate = tsdltodate;
	}

	public String getSpecialrate() {
		return specialrate;
	}

	public void setSpecialrate(String specialrate) {
		this.specialrate = specialrate;
	}

	public String getPort_invoice_no() {
		return port_invoice_no;
	}

	public void setPort_invoice_no(String port_invoice_no) {
		this.port_invoice_no = port_invoice_no;
	}

	public String getRotation_no() {
		return rotation_no;
	}

	public void setRotation_no(String rotation_no) {
		this.rotation_no = rotation_no;
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	public String getCheck_digit() {
		return check_digit;
	}

	public void setCheck_digit(String check_digit) {
		this.check_digit = check_digit;
	}

	public String getIso_code() {
		return iso_code;
	}

	public void setIso_code(String iso_code) {
		this.iso_code = iso_code;
	}

	public String getSize_type() {
		return size_type;
	}

	public void setSize_type(String size_type) {
		this.size_type = size_type;
	}

	public String getCharge_details() {
		return charge_details;
	}

	public void setCharge_details(String charge_details) {
		this.charge_details = charge_details;
	}

	public String getContainer_category() {
		return container_category;
	}

	public void setContainer_category(String container_category) {
		this.container_category = container_category;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getContainer_status() {
		return container_status;
	}

	public void setContainer_status(String container_status) {
		this.container_status = container_status;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMissorexcess() {
		return missorexcess;
	}

	public void setMissorexcess(String missorexcess) {
		this.missorexcess = missorexcess;
	}
	private String currRotation;
	private String MAINPORT;
	private String DISTINATION_PORT;
	private String CONSIGNEE;
	private String TOTAL_WEIGHT;
	private String IMCO;
	private String UNNO;
	private String IMCO_CODE_2;
	private String UNNO_2;
	private String REEFER_SET_TEMP;
	private String UNIT_OF_TEMP;
	private String IMCO_CODE_3;
	private String UNNO_3;
	private String OUT_OF_GUAGE_IND;
	private String OVER_HEIGHT;
	private String OVER_WIDTH_RIGHT;
	private String OVER_WIDTH_LEFT;
	private String total_weight;
	private String OVER_LENGTH_BACK;
	private String OVER_LENGTH_FRONT;
	private String LOAD_ROTATION_NO;
	private String transhipment;
	private String SEAL_NO;
	private String CONT_CODE;
    private String terminalid;
	public String getCurrRotation() {
		return currRotation;
	}

	public void setCurrRotation(String currRotation) {
		this.currRotation = currRotation;
	}

	public String getMAINPORT() {
		return MAINPORT;
	}

	public void setMAINPORT(String mAINPORT) {
		MAINPORT = mAINPORT;
	}

	public String getDISTINATION_PORT() {
		return DISTINATION_PORT;
	}

	public void setDISTINATION_PORT(String dISTINATION_PORT) {
		DISTINATION_PORT = dISTINATION_PORT;
	}

	public String getCONSIGNEE() {
		return CONSIGNEE;
	}

	public void setCONSIGNEE(String cONSIGNEE) {
		CONSIGNEE = cONSIGNEE;
	}

	public String getTOTAL_WEIGHT() {
		return TOTAL_WEIGHT;
	}

	public void setTOTAL_WEIGHT(String tOTAL_WEIGHT) {
		TOTAL_WEIGHT = tOTAL_WEIGHT;
	}

	public String getIMCO() {
		return IMCO;
	}

	public void setIMCO(String iMCO) {
		IMCO = iMCO;
	}

	public String getUNNO() {
		return UNNO;
	}

	public void setUNNO(String uNNO) {
		UNNO = uNNO;
	}

	public String getIMCO_CODE_2() {
		return IMCO_CODE_2;
	}

	public void setIMCO_CODE_2(String iMCO_CODE_2) {
		IMCO_CODE_2 = iMCO_CODE_2;
	}

	public String getUNNO_2() {
		return UNNO_2;
	}

	public void setUNNO_2(String uNNO_2) {
		UNNO_2 = uNNO_2;
	}

	public String getREEFER_SET_TEMP() {
		return REEFER_SET_TEMP;
	}

	public void setREEFER_SET_TEMP(String rEEFER_SET_TEMP) {
		REEFER_SET_TEMP = rEEFER_SET_TEMP;
	}

	public String getUNIT_OF_TEMP() {
		return UNIT_OF_TEMP;
	}

	public void setUNIT_OF_TEMP(String uNIT_OF_TEMP) {
		UNIT_OF_TEMP = uNIT_OF_TEMP;
	}

	public String getIMCO_CODE_3() {
		return IMCO_CODE_3;
	}

	public void setIMCO_CODE_3(String iMCO_CODE_3) {
		IMCO_CODE_3 = iMCO_CODE_3;
	}

	public String getUNNO_3() {
		return UNNO_3;
	}

	public void setUNNO_3(String uNNO_3) {
		UNNO_3 = uNNO_3;
	}

	public String getOUT_OF_GUAGE_IND() {
		return OUT_OF_GUAGE_IND;
	}

	public void setOUT_OF_GUAGE_IND(String oUT_OF_GUAGE_IND) {
		OUT_OF_GUAGE_IND = oUT_OF_GUAGE_IND;
	}

	public String getOVER_HEIGHT() {
		return OVER_HEIGHT;
	}

	public void setOVER_HEIGHT(String oVER_HEIGHT) {
		OVER_HEIGHT = oVER_HEIGHT;
	}

	public String getOVER_WIDTH_RIGHT() {
		return OVER_WIDTH_RIGHT;
	}

	public void setOVER_WIDTH_RIGHT(String oVER_WIDTH_RIGHT) {
		OVER_WIDTH_RIGHT = oVER_WIDTH_RIGHT;
	}

	public String getOVER_WIDTH_LEFT() {
		return OVER_WIDTH_LEFT;
	}

	public void setOVER_WIDTH_LEFT(String oVER_WIDTH_LEFT) {
		OVER_WIDTH_LEFT = oVER_WIDTH_LEFT;
	}

	public String getTotal_weight() {
		return total_weight;
	}

	public void setTotal_weight(String total_weight) {
		this.total_weight = total_weight;
	}

	public String getOVER_LENGTH_BACK() {
		return OVER_LENGTH_BACK;
	}

	public void setOVER_LENGTH_BACK(String oVER_LENGTH_BACK) {
		OVER_LENGTH_BACK = oVER_LENGTH_BACK;
	}

	public String getOVER_LENGTH_FRONT() {
		return OVER_LENGTH_FRONT;
	}

	public void setOVER_LENGTH_FRONT(String oVER_LENGTH_FRONT) {
		OVER_LENGTH_FRONT = oVER_LENGTH_FRONT;
	}

	public String getLOAD_ROTATION_NO() {
		return LOAD_ROTATION_NO;
	}

	public void setLOAD_ROTATION_NO(String lOAD_ROTATION_NO) {
		LOAD_ROTATION_NO = lOAD_ROTATION_NO;
	}

	public String getTranshipment() {
		return transhipment;
	}

	public void setTranshipment(String transhipment) {
		this.transhipment = transhipment;
	}

	public String getSEAL_NO() {
		return SEAL_NO;
	}

	public void setSEAL_NO(String sEAL_NO) {
		SEAL_NO = sEAL_NO;
	}

	public String getCONT_CODE() {
		return CONT_CODE;
	}

	public void setCONT_CODE(String cONT_CODE) {
		CONT_CODE = cONT_CODE;
	}

	public String getTerminalid() {
		return terminalid;
	}

	public void setTerminalid(String terminalid) {
		this.terminalid = terminalid;
	}

	public String mloLine;
	public String exVesName;
	public String exRotation;
	public String tsVoyage;
	public String loadvesRotation;
	public String loadvesName;
	public String agentName;
	public String agentMail;
	public String desIsoCode;
	public String oriIsoCode;
	public String loadPortIso;
	public String pot1ISO;
	public String pot2ISO;
	public String pot3ISO;
	public String getMloLine() {
		return mloLine;
	}

	public void setMloLine(String mloLine) {
		this.mloLine = mloLine;
	}

	public String getExVesName() {
		return exVesName;
	}

	public void setExVesName(String exVesName) {
		this.exVesName = exVesName;
	}

	public String getExRotation() {
		return exRotation;
	}

	public void setExRotation(String exRotation) {
		this.exRotation = exRotation;
	}

	public String getTsVoyage() {
		return tsVoyage;
	}

	public void setTsVoyage(String tsVoyage) {
		this.tsVoyage = tsVoyage;
	}

	public String getLoadvesRotation() {
		return loadvesRotation;
	}

	public void setLoadvesRotation(String loadvesRotation) {
		this.loadvesRotation = loadvesRotation;
	}

	public String getLoadvesName() {
		return loadvesName;
	}

	public void setLoadvesName(String loadvesName) {
		this.loadvesName = loadvesName;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getAgentMail() {
		return agentMail;
	}

	public void setAgentMail(String agentMail) {
		this.agentMail = agentMail;
	}

	public String getDesIsoCode() {
		return desIsoCode;
	}

	public void setDesIsoCode(String desIsoCode) {
		this.desIsoCode = desIsoCode;
	}

	public String getOriIsoCode() {
		return oriIsoCode;
	}

	public void setOriIsoCode(String oriIsoCode) {
		this.oriIsoCode = oriIsoCode;
	}

	public String getLoadPortIso() {
		return loadPortIso;
	}

	public void setLoadPortIso(String loadPortIso) {
		this.loadPortIso = loadPortIso;
	}

	public String getPot1ISO() {
		return pot1ISO;
	}

	public void setPot1ISO(String pot1iso) {
		pot1ISO = pot1iso;
	}

	public String getPot2ISO() {
		return pot2ISO;
	}

	public void setPot2ISO(String pot2iso) {
		pot2ISO = pot2iso;
	}

	public String getPot3ISO() {
		return pot3ISO;
	}

	public void setPot3ISO(String pot3iso) {
		pot3ISO = pot3iso;
	}
public Boolean mean;


public Boolean getMean() {
	return mean;
}

public void setMean(Boolean mean) {
	this.mean = mean;
}

public String getShipType() {
	return shipType;
}

public void setShipType(String shipType) {
	this.shipType = shipType;
}
}
