package com.feedertech.master.mrg;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;


@AuditLoggableType(tableName = "mrg_hdr_new", formCode = "F6192")

public class MrgBean {
	
	private Integer mrgId;
	private String fromDate;
	private String customer;
	private String toDate;
	private String customerCategory;
	private String origin;
	private String pol;
	private String serviceType;
	private String pod;
	private String createdBy;
	private String createdDate;
	private String mrgHdrNo;
	private List<MrgDtlBean> mrgDetailList;

	private String freight;
	private String userid;
	private String otCharge;
	private String bookingStatus;
	private String mrgNo;
	private String rejectRemarks;
	private String approveRemarks;
	private String doType;
	private String status1;
	private String user;
	private String location;
	private Integer service;
	private Integer aol;
	private Integer freeDays;
	private String salesPerson;
	private String dimensionName;
	private Integer dropoffID;
	private Integer vendor;
	private String attention;
	private boolean hazardous;
	private boolean empty;
	private boolean oog;
	private boolean allowOtherPorts;
	private String dropoff;
	private String mrgDate;
	private String validTill;
	private String id;
	private String text;
	private Double mrg;
//	private mrgBean bean;
	private String name;
	private String chargeHeads1;
	private String unitName;
	private String currencyName;
	private String paymentMethod;
	private String transactionType;
	private String partyBin;
	private String customerType;
	private String branchName;
	private String customer1;
	private String nominatedBy1;
	private String shipper1;
	private String policdName;
    private String Pod;
    private String orginName;
    private String destination1;
    private String salesPerson1;
    private String salesType1;
    private String aod1;
    private Integer unit;
	private Integer shipper;	
	private Integer branch;	
	private Integer aod;	
	private Integer destination;	
	private Integer salesType;	
	private String carrier;
	private String termConditions;	
	private Integer mode;	
	private Integer currency;	
	private Integer term;	
	private String termName;
	private String conType;
	private String chargeType;
	private String commodity;	
	private Integer consignee;	
	private Integer nominatedBy;	
	private String validityDate;	
	private String remarks;
//	private Integer mrgId;
	private String custName;
	private String aolName;
	private String aodName;
	private String createdOn;
	private String modifiedOn;
	private String modifiedBy;
	private String destinationName;
	private String  vessel;
	private String  address;
	private String  address2;
	private String  address3;
	private String custAddress1;
	private String custAddress2;
	private String custAddress3;
	private String custAddress4;
	private String commodityName;
	private String fileName;
	private String gstnNo;
	private String Status;
	private String shipmentTerm;
	private String special;
	private String cargoType;
	private String term1;
	private Integer qty;
	private Integer rate;
	private Double quotedRate;
	private String chargeCode;
	private String chargeName;
	private String approvedBy;
	private Integer mrgcount;
	private String localCurrency;
	private String customername;
	private String viewotCharge;
	private String viewfreight;
	private Boolean allowOtherPort;
	private String approvedDate;
	private Integer mrgDtlId;
	private String payAt;
	private Integer polFreeDays;
	private Integer podFreeDays;
	private Integer mrgFreeDaysId;
	private Boolean soc;
	private String  mrgcreated;
	private String spl;
	private String cartype;
	private String detentionmrgType;
	private Integer podFreeDaysdemurrage;
	private Integer polFreeDaysdemurrage;
	private Double volume;
	private String freightRemarks;
	private String  pot;
//	private String  servicetype;
	private String  cargoDesc;
	private String bltype;
	private List files;
	private List files1;
	private List files2;
	private String issueDate;
	private String freightRequested;
	private String requestfor;
	private int totalrequest;
	private int pending;
	private int approved;
	private int rejected;
	private int daysCount;
	private String cargoRemarks;
	private String classval;
	private String custcategory;

	
	
	private String rejectedRemarks;
	private String quotationNoNew;

	private String temp;
	private String ventsetting;
	private String humiditySetting;
	private Integer freightType;

	private Integer polFreeDaysApproved;
	private Integer podFreeDaysApproved;

	private Integer polFreeDaysDMApproved;
	private Integer poldFreeDaysDMApproved;

	private Integer approvedRate;
	private double appovedPercentage;
	private double rejectedPercentage;
	private String region;
	private String country;

	private Integer noOfBox;

	private List<MrgBean> mrgDtl;
	private List<MrgBean> mrgFreeDaysDtl;
	private String pod1;
	private String pol1;
	private String pot1;
	private String origin1;
	private String chargeType1;
	private String currecyCode;
	private String cargoType1;
	private String freight1;
	private boolean hazflag;
	private boolean oogflag;
	private String localchargFlag;

	private List<MrgBean> mrgDtlorigin;
	private List<MrgBean> mrgDtldestination;

	private String message;
	private boolean success;
	private double mrgAmount;
	private String mrgNewNo;
	private boolean haz;
	private boolean rfr;
	private boolean oognew;
	private String containerType;
	private double filterTotal;
	private double filterTotalorigin;
	private double filterTotaldest;	
	private String valid_till;
	private String d20_rocf;
	private String d20_rbaf;
	private String d20_rwrs;
	private String d20_rlss;
	private String d20_rhaz;
	private String d20_risp;
	private String d40_rocf;
	private String d40_rbaf;
	private String d40_rwrs;
	private String d40_rlss;
	private String d40_rhaz;
	private String d40_risp;
	
	private String R40_rocf;
	private String R40_rbaf;
	private String R40_rwrs;
	private String R40_rlss;
	private String R40_rhaz;
	private String R40_risp;
	
	private String filePath;
	private String ipAddress;
	private String uploadedBy;
	private String uploadedDate;
	private String buttonName;
	private String chargeTypeName;	
	private boolean select;
	
	
	
	private String d20_rrfr;
	private String d40_rrfr;
	private String R40_rrfr;


	private String d20_rwcs;
	private String d40_rwcs;
	private String R40_rwcs;
	private String r40_rpcc;
	private String r40_rpti;
	private String polId;
	private String podId;
	
	

	private String reviewdateflo;
	private String floperson2;
	private String floperson1;
	private String reviewdateflo1;
	private String agentreviewdate;
	private String agentperson2;
	private String agentperson1;
	private String agentreviewdate1;
	
	
	private String agent;
	private String port;
	
	
	
	private String revesion2;
	private String revesion1;
	private Integer quotationDtlId;
	private String empname;
	private String logDate;
	private String actionType;
	private String description;

	private String d20_recr;
	private String D20_rpcs;

	private String d40_recr;
	private String D40_rpcs;

	private String r40_recr;
	private String r40_rpcs;
	private Boolean isMinimumAcceptableFreight;
	private String isMinimumAcceptableFreightflag;
	
	private String tot_d20;
	private String tot_d40;
	private String tot_r40;
	
	
	
	public String getTot_d20() {
		return tot_d20;
	}
	public void setTot_d20(String tot_d20) {
		this.tot_d20 = tot_d20;
	}
	public String getTot_d40() {
		return tot_d40;
	}
	public void setTot_d40(String tot_d40) {
		this.tot_d40 = tot_d40;
	}
	public String getTot_r40() {
		return tot_r40;
	}
	public void setTot_r40(String tot_r40) {
		this.tot_r40 = tot_r40;
	}
	public String getIsMinimumAcceptableFreightflag() {
		return isMinimumAcceptableFreightflag;
	}
	public void setIsMinimumAcceptableFreightflag(String isMinimumAcceptableFreightflag) {
		this.isMinimumAcceptableFreightflag = isMinimumAcceptableFreightflag;
	}
	public String getD20_recr() {
		return d20_recr;
	}
	public void setD20_recr(String d20_recr) {
		this.d20_recr = d20_recr;
	}
	public String getD20_rpcs() {
		return D20_rpcs;
	}
	public void setD20_rpcs(String d20_rpcs) {
		D20_rpcs = d20_rpcs;
	}
	public String getD40_recr() {
		return d40_recr;
	}
	public void setD40_recr(String d40_recr) {
		this.d40_recr = d40_recr;
	}
	public String getD40_rpcs() {
		return D40_rpcs;
	}
	public void setD40_rpcs(String d40_rpcs) {
		D40_rpcs = d40_rpcs;
	}
	public String getR40_recr() {
		return r40_recr;
	}
	public void setR40_recr(String r40_recr) {
		this.r40_recr = r40_recr;
	}
	public String getR40_rpcs() {
		return r40_rpcs;
	}
	public void setR40_rpcs(String r40_rpcs) {
		this.r40_rpcs = r40_rpcs;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public String getLogDate() {
		return logDate;
	}
	public void setLogDate(String logDate) {
		this.logDate = logDate;
	}
	public String getActionType() {
		return actionType;
	}
	public void setActionType(String actionType) {
		this.actionType = actionType;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Integer getQuotationDtlId() {
		return quotationDtlId;
	}
	public void setQuotationDtlId(Integer quotationDtlId) {
		this.quotationDtlId = quotationDtlId;
	}
	public String getRevesion2() {
		return revesion2;
	}
	public void setRevesion2(String revesion2) {
		this.revesion2 = revesion2;
	}
	public String getRevesion1() {
		return revesion1;
	}
	public void setRevesion1(String revesion1) {
		this.revesion1 = revesion1;
	}
	public String getAgent() {
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getAgentreviewdate() {
		return agentreviewdate;
	}
	public void setAgentreviewdate(String agentreviewdate) {
		this.agentreviewdate = agentreviewdate;
	}
	public String getAgentperson2() {
		return agentperson2;
	}
	public void setAgentperson2(String agentperson2) {
		this.agentperson2 = agentperson2;
	}
	public String getAgentperson1() {
		return agentperson1;
	}
	public void setAgentperson1(String agentperson1) {
		this.agentperson1 = agentperson1;
	}
	public String getAgentreviewdate1() {
		return agentreviewdate1;
	}
	public void setAgentreviewdate1(String agentreviewdate1) {
		this.agentreviewdate1 = agentreviewdate1;
	}
	public String getReviewdateflo() {
		return reviewdateflo;
	}
	public void setReviewdateflo(String reviewdateflo) {
		this.reviewdateflo = reviewdateflo;
	}
	public String getFloperson2() {
		return floperson2;
	}
	public void setFloperson2(String floperson2) {
		this.floperson2 = floperson2;
	}
	public String getFloperson1() {
		return floperson1;
	}
	public void setFloperson1(String floperson1) {
		this.floperson1 = floperson1;
	}
	public String getReviewdateflo1() {
		return reviewdateflo1;
	}
	public void setReviewdateflo1(String reviewdateflo1) {
		this.reviewdateflo1 = reviewdateflo1;
	}
	public String getPolId() {
		return polId;
	}
	public void setPolId(String polId) {
		this.polId = polId;
	}
	public String getPodId() {
		return podId;
	}
	public void setPodId(String podId) {
		this.podId = podId;
	}
	public String getR40_rpcc() {
		return r40_rpcc;
	}
	public void setR40_rpcc(String r40_rpcc) {
		this.r40_rpcc = r40_rpcc;
	}
	public String getR40_rpti() {
		return r40_rpti;
	}
	public void setR40_rpti(String r40_rpti) {
		this.r40_rpti = r40_rpti;
	}
	public String getD20_rwcs() {
		return d20_rwcs;
	}
	public void setD20_rwcs(String d20_rwcs) {
		this.d20_rwcs = d20_rwcs;
	}
	public String getD40_rwcs() {
		return d40_rwcs;
	}
	public void setD40_rwcs(String d40_rwcs) {
		this.d40_rwcs = d40_rwcs;
	}
	public String getR40_rwcs() {
		return R40_rwcs;
	}
	public void setR40_rwcs(String r40_rwcs) {
		R40_rwcs = r40_rwcs;
	}
	public String getD20_rrfr() {
		return d20_rrfr;
	}
	public void setD20_rrfr(String d20_rrfr) {
		this.d20_rrfr = d20_rrfr;
	}
	public String getD40_rrfr() {
		return d40_rrfr;
	}
	public void setD40_rrfr(String d40_rrfr) {
		this.d40_rrfr = d40_rrfr;
	}
	public String getR40_rrfr() {
		return R40_rrfr;
	}
	public void setR40_rrfr(String r40_rrfr) {
		R40_rrfr = r40_rrfr;
	}
	public boolean isSelect() {
		return select;
	}
	public void setSelect(boolean select) {
		this.select = select;
	}
	public String getChargeTypeName() {
		return chargeTypeName;
	}
	public void setChargeTypeName(String chargeTypeName) {
		this.chargeTypeName = chargeTypeName;
	}
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public String getIpAddress() {
		return ipAddress;
	}
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	public String getUploadedBy() {
		return uploadedBy;
	}
	public void setUploadedBy(String uploadedBy) {
		this.uploadedBy = uploadedBy;
	}
	public String getUploadedDate() {
		return uploadedDate;
	}
	public void setUploadedDate(String uploadedDate) {
		this.uploadedDate = uploadedDate;
	}
	public String getButtonName() {
		return buttonName;
	}
	public void setButtonName(String buttonName) {
		this.buttonName = buttonName;
	}
	public String getValid_till() {
		return valid_till;
	}
	public void setValid_till(String valid_till) {
		this.valid_till = valid_till;
	}
	public String getD20_rocf() {
		return d20_rocf;
	}
	public void setD20_rocf(String d20_rocf) {
		this.d20_rocf = d20_rocf;
	}
	public String getD20_rbaf() {
		return d20_rbaf;
	}
	public void setD20_rbaf(String d20_rbaf) {
		this.d20_rbaf = d20_rbaf;
	}
	public String getD20_rwrs() {
		return d20_rwrs;
	}
	public void setD20_rwrs(String d20_rwrs) {
		this.d20_rwrs = d20_rwrs;
	}
	public String getD20_rlss() {
		return d20_rlss;
	}
	public void setD20_rlss(String d20_rlss) {
		this.d20_rlss = d20_rlss;
	}
	public String getD20_rhaz() {
		return d20_rhaz;
	}
	public void setD20_rhaz(String d20_rhaz) {
		this.d20_rhaz = d20_rhaz;
	}
	public String getD20_risp() {
		return d20_risp;
	}
	public void setD20_risp(String d20_risp) {
		this.d20_risp = d20_risp;
	}
	public String getD40_rocf() {
		return d40_rocf;
	}
	public void setD40_rocf(String d40_rocf) {
		this.d40_rocf = d40_rocf;
	}
	public String getD40_rbaf() {
		return d40_rbaf;
	}
	public void setD40_rbaf(String d40_rbaf) {
		this.d40_rbaf = d40_rbaf;
	}
	public String getD40_rwrs() {
		return d40_rwrs;
	}
	public void setD40_rwrs(String d40_rwrs) {
		this.d40_rwrs = d40_rwrs;
	}
	public String getD40_rlss() {
		return d40_rlss;
	}
	public void setD40_rlss(String d40_rlss) {
		this.d40_rlss = d40_rlss;
	}
	public String getD40_rhaz() {
		return d40_rhaz;
	}
	public void setD40_rhaz(String d40_rhaz) {
		this.d40_rhaz = d40_rhaz;
	}
	public String getD40_risp() {
		return d40_risp;
	}
	public void setD40_risp(String d40_risp) {
		this.d40_risp = d40_risp;
	}
	public String getR40_rocf() {
		return R40_rocf;
	}
	public void setR40_rocf(String r40_rocf) {
		R40_rocf = r40_rocf;
	}
	public String getR40_rbaf() {
		return R40_rbaf;
	}
	public void setR40_rbaf(String r40_rbaf) {
		R40_rbaf = r40_rbaf;
	}
	public String getR40_rwrs() {
		return R40_rwrs;
	}
	public void setR40_rwrs(String r40_rwrs) {
		R40_rwrs = r40_rwrs;
	}
	public String getR40_rlss() {
		return R40_rlss;
	}
	public void setR40_rlss(String r40_rlss) {
		R40_rlss = r40_rlss;
	}
	public String getR40_rhaz() {
		return R40_rhaz;
	}
	public void setR40_rhaz(String r40_rhaz) {
		R40_rhaz = r40_rhaz;
	}
	public String getR40_risp() {
		return R40_risp;
	}
	public void setR40_risp(String r40_risp) {
		R40_risp = r40_risp;
	}
	public double getFilterTotal() {
		return filterTotal;
	}
	public void setFilterTotal(double filterTotal) {
		this.filterTotal = filterTotal;
	}
	public double getFilterTotalorigin() {
		return filterTotalorigin;
	}
	public void setFilterTotalorigin(double filterTotalorigin) {
		this.filterTotalorigin = filterTotalorigin;
	}
	public double getFilterTotaldest() {
		return filterTotaldest;
	}
	public void setFilterTotaldest(double filterTotaldest) {
		this.filterTotaldest = filterTotaldest;
	}
	public String getContainerType() {
		return containerType;
	}
	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}
	public boolean isHaz() {
		return haz;
	}
	public void setHaz(boolean haz) {
		this.haz = haz;
	}
	public boolean isRfr() {
		return rfr;
	}
	public void setRfr(boolean rfr) {
		this.rfr = rfr;
	}
	public boolean isOognew() {
		return oognew;
	}
	public void setOognew(boolean oognew) {
		this.oognew = oognew;
	}
	public String getMrgNewNo() {
		return mrgNewNo;
	}
	public void setMrgNewNo(String mrgNewNo) {
		this.mrgNewNo = mrgNewNo;
	}
	public double getMrgAmount() {
		return mrgAmount;
	}
	public void setMrgAmount(double mrgAmount) {
		this.mrgAmount = mrgAmount;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public List<MrgBean> getMrgDtlorigin() {
		return mrgDtlorigin;
	}
	public void setMrgDtlorigin(List<MrgBean> mrgDtlorigin) {
		this.mrgDtlorigin = mrgDtlorigin;
	}
	public List<MrgBean> getMrgDtldestination() {
		return mrgDtldestination;
	}
	public void setMrgDtldestination(List<MrgBean> mrgDtldestination) {
		this.mrgDtldestination = mrgDtldestination;
	}
	public String getLocalchargFlag() {
		return localchargFlag;
	}
	public void setLocalchargFlag(String localchargFlag) {
		this.localchargFlag = localchargFlag;
	}
	public boolean isHazflag() {
		return hazflag;
	}
	public void setHazflag(boolean hazflag) {
		this.hazflag = hazflag;
	}
	public boolean isOogflag() {
		return oogflag;
	}
	public void setOogflag(boolean oogflag) {
		this.oogflag = oogflag;
	}
	public String getFreight1() {
		return freight1;
	}
	public void setFreight1(String freight1) {
		this.freight1 = freight1;
	}
	public String getCargoType1() {
		return cargoType1;
	}
	public void setCargoType1(String cargoType1) {
		this.cargoType1 = cargoType1;
	}
	public String getPod1() {
		return pod1;
	}
	public void setPod1(String pod1) {
		this.pod1 = pod1;
	}
	public String getPol1() {
		return pol1;
	}
	public void setPol1(String pol1) {
		this.pol1 = pol1;
	}
	public String getPot1() {
		return pot1;
	}
	public void setPot1(String pot1) {
		this.pot1 = pot1;
	}
	public String getOrigin1() {
		return origin1;
	}
	public void setOrigin1(String origin1) {
		this.origin1 = origin1;
	}
	
	public String getChargeType1() {
		return chargeType1;
	}
	public void setChargeType1(String chargeType1) {
		this.chargeType1 = chargeType1;
	}
	public String getCurrecyCode() {
		return currecyCode;
	}
	public void setCurrecyCode(String currecyCode) {
		this.currecyCode = currecyCode;
	}
	public Integer getNoOfBox() {
		return noOfBox;
	}
	public void setNoOfBox(Integer noOfBox) {
		this.noOfBox = noOfBox;
	}
	public String getCustcategory() {
		return custcategory;
	}
	public void setCustcategory(String custcategory) {
		this.custcategory = custcategory;
	}
	public List<MrgBean> getMrgDtl() {
		return mrgDtl;
	}
	public void setMrgDtl(List<MrgBean> mrgDtl) {
		this.mrgDtl = mrgDtl;
	}
	public List<MrgBean> getMrgFreeDaysDtl() {
		return mrgFreeDaysDtl;
	}
	public void setMrgFreeDaysDtl(List<MrgBean> mrgFreeDaysDtl) {
		this.mrgFreeDaysDtl = mrgFreeDaysDtl;
	}
	public String getFreight() {
		return freight;
	}
	public void setFreight(String freight) {
		this.freight = freight;
	}
	public String getUserid() {
		return userid;
	}
	public void setUserid(String userid) {
		this.userid = userid;
	}
	public String getOtCharge() {
		return otCharge;
	}
	public void setOtCharge(String otCharge) {
		this.otCharge = otCharge;
	}
	public String getBookingStatus() {
		return bookingStatus;
	}
	public void setBookingStatus(String bookingStatus) {
		this.bookingStatus = bookingStatus;
	}
	public String getmrgNo() {
		return mrgNo;
	}
	public void setmrgNo(String mrgNo) {
		this.mrgNo = mrgNo;
	}
	public String getRejectRemarks() {
		return rejectRemarks;
	}
	public void setRejectRemarks(String rejectRemarks) {
		this.rejectRemarks = rejectRemarks;
	}
	public String getApproveRemarks() {
		return approveRemarks;
	}
	public void setApproveRemarks(String approveRemarks) {
		this.approveRemarks = approveRemarks;
	}
	public String getDoType() {
		return doType;
	}
	public void setDoType(String doType) {
		this.doType = doType;
	}
	public String getStatus1() {
		return status1;
	}
	public void setStatus1(String status1) {
		this.status1 = status1;
	}
	public String getUser() {
		return user;
	}
	public void setUser(String user) {
		this.user = user;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Integer getService() {
		return service;
	}
	public void setService(Integer service) {
		this.service = service;
	}
	public Integer getAol() {
		return aol;
	}
	public void setAol(Integer aol) {
		this.aol = aol;
	}
	public Integer getFreeDays() {
		return freeDays;
	}
	public void setFreeDays(Integer freeDays) {
		this.freeDays = freeDays;
	}
	public String getSalesPerson() {
		return salesPerson;
	}
	public void setSalesPerson(String salesPerson) {
		this.salesPerson = salesPerson;
	}
	public String getDimensionName() {
		return dimensionName;
	}
	public void setDimensionName(String dimensionName) {
		this.dimensionName = dimensionName;
	}
	public Integer getDropoffID() {
		return dropoffID;
	}
	public void setDropoffID(Integer dropoffID) {
		this.dropoffID = dropoffID;
	}
	public Integer getVendor() {
		return vendor;
	}
	public void setVendor(Integer vendor) {
		this.vendor = vendor;
	}
	public String getAttention() {
		return attention;
	}
	public void setAttention(String attention) {
		this.attention = attention;
	}
	public boolean isHazardous() {
		return hazardous;
	}
	public void setHazardous(boolean hazardous) {
		this.hazardous = hazardous;
	}
	public boolean isEmpty() {
		return empty;
	}
	public void setEmpty(boolean empty) {
		this.empty = empty;
	}
	public boolean isOog() {
		return oog;
	}
	public void setOog(boolean oog) {
		this.oog = oog;
	}
	public boolean isAllowOtherPorts() {
		return allowOtherPorts;
	}
	public void setAllowOtherPorts(boolean allowOtherPorts) {
		this.allowOtherPorts = allowOtherPorts;
	}
	public String getDropoff() {
		return dropoff;
	}
	public void setDropoff(String dropoff) {
		this.dropoff = dropoff;
	}
	@AuditLoggable(fieldName = "mrg_date", displayName = "mrg_date")

	public String getmrgDate() {
		return mrgDate;
	}
	public void setmrgDate(String mrgDate) {
		this.mrgDate = mrgDate;
	}
	@AuditLoggable(fieldName = "valid_till", displayName = "valid_till")

	public String getValidTill() {
		return validTill;
	}
	public void setValidTill(String validTill) {
		this.validTill = validTill;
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
	public Double getmrg() {
		return mrg;
	}
	public void setmrg(Double mrg) {
		this.mrg = mrg;
	}
//	public mrgBean getBean() {
//		return bean;
//	}
//	public void setBean(mrgBean bean) {
//		this.bean = bean;
//	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getChargeHeads1() {
		return chargeHeads1;
	}
	public void setChargeHeads1(String chargeHeads1) {
		this.chargeHeads1 = chargeHeads1;
	}
	public String getUnitName() {
		return unitName;
	}
	public void setUnitName(String unitName) {
		this.unitName = unitName;
	}
	@AuditLoggable(fieldName = "currency_code", displayName = "currency")

	public String getCurrencyName() {
		return currencyName;
	}
	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	public String getTransactionType() {
		return transactionType;
	}
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	public String getPartyBin() {
		return partyBin;
	}
	public void setPartyBin(String partyBin) {
		this.partyBin = partyBin;
	}
	public String getCustomerType() {
		return customerType;
	}
	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getCustomer1() {
		return customer1;
	}
	public void setCustomer1(String customer1) {
		this.customer1 = customer1;
	}
	public String getNominatedBy1() {
		return nominatedBy1;
	}
	public void setNominatedBy1(String nominatedBy1) {
		this.nominatedBy1 = nominatedBy1;
	}
	public String getShipper1() {
		return shipper1;
	}
	public void setShipper1(String shipper1) {
		this.shipper1 = shipper1;
	}
	public String getPolicdName() {
		return policdName;
	}
	public void setPolicdName(String policdName) {
		this.policdName = policdName;
	}
	public String getOrginName() {
		return orginName;
	}
	public void setOrginName(String orginName) {
		this.orginName = orginName;
	}
	@AuditLoggable(fieldName = "destination_id", displayName = "destination1")

	public String getDestination1() {
		return destination1;
	}
	public void setDestination1(String destination1) {
		this.destination1 = destination1;
	}
	public String getSalesPerson1() {
		return salesPerson1;
	}
	public void setSalesPerson1(String salesPerson1) {
		this.salesPerson1 = salesPerson1;
	}
	public String getSalesType1() {
		return salesType1;
	}
	public void setSalesType1(String salesType1) {
		this.salesType1 = salesType1;
	}
	public String getAod1() {
		return aod1;
	}
	public void setAod1(String aod1) {
		this.aod1 = aod1;
	}
	public Integer getUnit() {
		return unit;
	}
	public void setUnit(Integer unit) {
		this.unit = unit;
	}
	public Integer getShipper() {
		return shipper;
	}
	public void setShipper(Integer shipper) {
		this.shipper = shipper;
	}
	public Integer getBranch() {
		return branch;
	}
	public void setBranch(Integer branch) {
		this.branch = branch;
	}
	public Integer getAod() {
		return aod;
	}
	public void setAod(Integer aod) {
		this.aod = aod;
	}
	public Integer getDestination() {
		return destination;
	}
	public void setDestination(Integer destination) {
		this.destination = destination;
	}
	public Integer getSalesType() {
		return salesType;
	}
	public void setSalesType(Integer salesType) {
		this.salesType = salesType;
	}
	public String getCarrier() {
		return carrier;
	}
	public void setCarrier(String carrier) {
		this.carrier = carrier;
	}
	public String getTermConditions() {
		return termConditions;
	}
	public void setTermConditions(String termConditions) {
		this.termConditions = termConditions;
	}
	public Integer getMode() {
		return mode;
	}
	public void setMode(Integer mode) {
		this.mode = mode;
	}
	public Integer getCurrency() {
		return currency;
	}
	public void setCurrency(Integer currency) {
		this.currency = currency;
	}
	public Integer getTerm() {
		return term;
	}
	public void setTerm(Integer term) {
		this.term = term;
	}
	public String getTermName() {
		return termName;
	}
	public void setTermName(String termName) {
		this.termName = termName;
	}
	@AuditLoggable(fieldName = "container_type_code", displayName = "conType")
	public String getConType() {
		return conType;
	}
	public void setConType(String conType) {
		this.conType = conType;
	}

	@AuditLoggable(fieldName = "charge_type_code", displayName = "Surcharge")
	public String getChargeType() {
		return chargeType;
	}
	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}
	public String getCommodity() {
		return commodity;
	}
	public void setCommodity(String commodity) {
		this.commodity = commodity;
	}
	public Integer getConsignee() {
		return consignee;
	}
	public void setConsignee(Integer consignee) {
		this.consignee = consignee;
	}
	public Integer getNominatedBy() {
		return nominatedBy;
	}
	public void setNominatedBy(Integer nominatedBy) {
		this.nominatedBy = nominatedBy;
	}
	public String getValidityDate() {
		return validityDate;
	}
	public void setValidityDate(String validityDate) {
		this.validityDate = validityDate;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
//	public BigInteger getmrgId() {
//		return mrgId;
//	}
//	public void setmrgId(BigInteger mrgId) {
//		this.mrgId = mrgId;
//	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public String getAolName() {
		return aolName;
	}
	public void setAolName(String aolName) {
		this.aolName = aolName;
	}
	public String getAodName() {
		return aodName;
	}
	public void setAodName(String aodName) {
		this.aodName = aodName;
	}
	public String getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(String createdOn) {
		this.createdOn = createdOn;
	}
	public String getModifiedOn() {
		return modifiedOn;
	}
	public void setModifiedOn(String modifiedOn) {
		this.modifiedOn = modifiedOn;
	}
	@AuditLoggable(fieldName = "modified_by", displayName = "modified_by")
	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	public String getDestinationName() {
		return destinationName;
	}
	public void setDestinationName(String destinationName) {
		this.destinationName = destinationName;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getAddress2() {
		return address2;
	}
	public void setAddress2(String address2) {
		this.address2 = address2;
	}
	public String getAddress3() {
		return address3;
	}
	public void setAddress3(String address3) {
		this.address3 = address3;
	}
	public String getCustAddress1() {
		return custAddress1;
	}
	public void setCustAddress1(String custAddress1) {
		this.custAddress1 = custAddress1;
	}
	public String getCustAddress2() {
		return custAddress2;
	}
	public void setCustAddress2(String custAddress2) {
		this.custAddress2 = custAddress2;
	}
	public String getCustAddress3() {
		return custAddress3;
	}
	public void setCustAddress3(String custAddress3) {
		this.custAddress3 = custAddress3;
	}
	public String getCustAddress4() {
		return custAddress4;
	}
	public void setCustAddress4(String custAddress4) {
		this.custAddress4 = custAddress4;
	}
	public String getCommodityName() {
		return commodityName;
	}
	public void setCommodityName(String commodityName) {
		this.commodityName = commodityName;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getGstnNo() {
		return gstnNo;
	}
	public void setGstnNo(String gstnNo) {
		this.gstnNo = gstnNo;
	}
	public String getStatus() {
		return Status;
	}
	public void setStatus(String status) {
		Status = status;
	}
	public String getShipmentTerm() {
		return shipmentTerm;
	}
	public void setShipmentTerm(String shipmentTerm) {
		this.shipmentTerm = shipmentTerm;
	}
	public String getSpecial() {
		return special;
	}
	public void setSpecial(String special) {
		this.special = special;
	}
	public String getCargoType() {
		return cargoType;
	}
	public void setCargoType(String cargoType) {
		this.cargoType = cargoType;
	}
	public String getTerm1() {
		return term1;
	}
	public void setTerm1(String term1) {
		this.term1 = term1;
	}
	public Integer getQty() {
		return qty;
	}
	public void setQty(Integer qty) {
		this.qty = qty;
	}
	public Integer getRate() {
		return rate;
	}
	public void setRate(Integer rate) {
		this.rate = rate;
	}

	@AuditLoggable(fieldName = "quoted_rate", displayName = "Rate")
	public Double getQuotedRate() {
		return quotedRate;
	}
	public void setQuotedRate(Double quotedRate) {
		this.quotedRate = quotedRate;
	}
	public String getChargeCode() {
		return chargeCode;
	}
	public void setChargeCode(String chargeCode) {
		this.chargeCode = chargeCode;
	}
	public String getChargeName() {
		return chargeName;
	}
	public void setChargeName(String chargeName) {
		this.chargeName = chargeName;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public Integer getmrgcount() {
		return mrgcount;
	}
	public void setmrgcount(Integer mrgcount) {
		this.mrgcount = mrgcount;
	}
	@AuditLoggable(fieldName = "local_currency", displayName = "localCurrency")
	public String getLocalCurrency() {
		return localCurrency;
	}
	public void setLocalCurrency(String localCurrency) {
		this.localCurrency = localCurrency;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public String getViewotCharge() {
		return viewotCharge;
	}
	public void setViewotCharge(String viewotCharge) {
		this.viewotCharge = viewotCharge;
	}
	public String getViewfreight() {
		return viewfreight;
	}
	public void setViewfreight(String viewfreight) {
		this.viewfreight = viewfreight;
	}
	public Boolean getAllowOtherPort() {
		return allowOtherPort;
	}
	public void setAllowOtherPort(Boolean allowOtherPort) {
		this.allowOtherPort = allowOtherPort;
	}
	public String getApprovedDate() {
		return approvedDate;
	}
	public void setApprovedDate(String approvedDate) {
		this.approvedDate = approvedDate;
	}
	public Integer getmrgDtlId() {
		return mrgDtlId;
	}
	public void setmrgDtlId(Integer mrgDtlId) {
		this.mrgDtlId = mrgDtlId;
	}
	public String getPayAt() {
		return payAt;
	}
	public void setPayAt(String payAt) {
		this.payAt = payAt;
	}
	public Integer getPolFreeDays() {
		return polFreeDays;
	}
	public void setPolFreeDays(Integer polFreeDays) {
		this.polFreeDays = polFreeDays;
	}
	public Integer getPodFreeDays() {
		return podFreeDays;
	}
	public void setPodFreeDays(Integer podFreeDays) {
		this.podFreeDays = podFreeDays;
	}
	public Integer getmrgFreeDaysId() {
		return mrgFreeDaysId;
	}
	public void setmrgFreeDaysId(Integer mrgFreeDaysId) {
		this.mrgFreeDaysId = mrgFreeDaysId;
	}
	public Boolean getSoc() {
		return soc;
	}
	public void setSoc(Boolean soc) {
		this.soc = soc;
	}
	public String getmrgcreated() {
		return mrgcreated;
	}
	public void setmrgcreated(String mrgcreated) {
		this.mrgcreated = mrgcreated;
	}
	public String getSpl() {
		return spl;
	}
	public void setSpl(String spl) {
		this.spl = spl;
	}
	public String getCartype() {
		return cartype;
	}
	public void setCartype(String cartype) {
		this.cartype = cartype;
	}
	public String getDetentionmrgType() {
		return detentionmrgType;
	}
	public void setDetentionmrgType(String detentionmrgType) {
		this.detentionmrgType = detentionmrgType;
	}
	public Integer getPodFreeDaysdemurrage() {
		return podFreeDaysdemurrage;
	}
	public void setPodFreeDaysdemurrage(Integer podFreeDaysdemurrage) {
		this.podFreeDaysdemurrage = podFreeDaysdemurrage;
	}
	public Integer getPolFreeDaysdemurrage() {
		return polFreeDaysdemurrage;
	}
	public void setPolFreeDaysdemurrage(Integer polFreeDaysdemurrage) {
		this.polFreeDaysdemurrage = polFreeDaysdemurrage;
	}
	public Double getVolume() {
		return volume;
	}
	public void setVolume(Double volume) {
		this.volume = volume;
	}
	public String getFreightRemarks() {
		return freightRemarks;
	}
	public void setFreightRemarks(String freightRemarks) {
		this.freightRemarks = freightRemarks;
	}
	@AuditLoggable(fieldName = "pot_id", displayName = "pot_id")

	public String getPot() {
		return pot;
	}
	public void setPot(String pot) {
		this.pot = pot;
	}
	public String getCargoDesc() {
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	public String getBltype() {
		return bltype;
	}
	public void setBltype(String bltype) {
		this.bltype = bltype;
	}
	public List getFiles() {
		return files;
	}
	public void setFiles(List files) {
		this.files = files;
	}
	public List getFiles1() {
		return files1;
	}
	public void setFiles1(List files1) {
		this.files1 = files1;
	}
	public List getFiles2() {
		return files2;
	}
	public void setFiles2(List files2) {
		this.files2 = files2;
	}
	public String getIssueDate() {
		return issueDate;
	}
	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}
	public String getFreightRequested() {
		return freightRequested;
	}
	public void setFreightRequested(String freightRequested) {
		this.freightRequested = freightRequested;
	}
	public String getRequestfor() {
		return requestfor;
	}
	public void setRequestfor(String requestfor) {
		this.requestfor = requestfor;
	}
	public int getTotalrequest() {
		return totalrequest;
	}
	public void setTotalrequest(int totalrequest) {
		this.totalrequest = totalrequest;
	}
	public int getPending() {
		return pending;
	}
	public void setPending(int pending) {
		this.pending = pending;
	}
	public int getApproved() {
		return approved;
	}
	public void setApproved(int approved) {
		this.approved = approved;
	}
	public int getRejected() {
		return rejected;
	}
	public void setRejected(int rejected) {
		this.rejected = rejected;
	}
	public int getDaysCount() {
		return daysCount;
	}
	public void setDaysCount(int daysCount) {
		this.daysCount = daysCount;
	}
	public String getCargoRemarks() {
		return cargoRemarks;
	}
	public void setCargoRemarks(String cargoRemarks) {
		this.cargoRemarks = cargoRemarks;
	}
	public String getClassval() {
		return classval;
	}
	public void setClassval(String classval) {
		this.classval = classval;
	}
	public String getRejectedRemarks() {
		return rejectedRemarks;
	}
	public void setRejectedRemarks(String rejectedRemarks) {
		this.rejectedRemarks = rejectedRemarks;
	}
	public String getQuotationNoNew() {
		return quotationNoNew;
	}
	public void setQuotationNoNew(String quotationNoNew) {
		this.quotationNoNew = quotationNoNew;
	}
	public String getTemp() {
		return temp;
	}
	public void setTemp(String temp) {
		this.temp = temp;
	}
	public String getVentsetting() {
		return ventsetting;
	}
	public void setVentsetting(String ventsetting) {
		this.ventsetting = ventsetting;
	}
	public String getHumiditySetting() {
		return humiditySetting;
	}
	public void setHumiditySetting(String humiditySetting) {
		this.humiditySetting = humiditySetting;
	}
	public Integer getFreightType() {
		return freightType;
	}
	public void setFreightType(Integer freightType) {
		this.freightType = freightType;
	}
	public Integer getPolFreeDaysApproved() {
		return polFreeDaysApproved;
	}
	public void setPolFreeDaysApproved(Integer polFreeDaysApproved) {
		this.polFreeDaysApproved = polFreeDaysApproved;
	}
	public Integer getPodFreeDaysApproved() {
		return podFreeDaysApproved;
	}
	public void setPodFreeDaysApproved(Integer podFreeDaysApproved) {
		this.podFreeDaysApproved = podFreeDaysApproved;
	}
	public Integer getPolFreeDaysDMApproved() {
		return polFreeDaysDMApproved;
	}
	public void setPolFreeDaysDMApproved(Integer polFreeDaysDMApproved) {
		this.polFreeDaysDMApproved = polFreeDaysDMApproved;
	}
	public Integer getPoldFreeDaysDMApproved() {
		return poldFreeDaysDMApproved;
	}
	public void setPoldFreeDaysDMApproved(Integer poldFreeDaysDMApproved) {
		this.poldFreeDaysDMApproved = poldFreeDaysDMApproved;
	}

	@AuditLoggable(fieldName = "approved_rate", displayName = "Rate")
	public Integer getApprovedRate() {
		return approvedRate;
	}
	public void setApprovedRate(Integer approvedRate) {
		this.approvedRate = approvedRate;
	}
	public double getAppovedPercentage() {
		return appovedPercentage;
	}
	public void setAppovedPercentage(double appovedPercentage) {
		this.appovedPercentage = appovedPercentage;
	}
	public double getRejectedPercentage() {
		return rejectedPercentage;
	}
	public void setRejectedPercentage(double rejectedPercentage) {
		this.rejectedPercentage = rejectedPercentage;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public List<MrgDtlBean> getMrgDetailList() {
		return mrgDetailList;
	}
	public void setMrgDetailList(List<MrgDtlBean> mrgDetailList) {
		this.mrgDetailList = mrgDetailList;
	}
	public Integer getMrgId() {
		return mrgId;
	}
	public void setMrgId(Integer mrgId) {
		this.mrgId = mrgId;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getCustomerCategory() {
		return customerCategory;
	}
	public void setCustomerCategory(String customerCategory) {
		this.customerCategory = customerCategory;
	}
	@AuditLoggable(fieldName = "origin_id", displayName = "origin")

	public String getOrigin() {
		return origin;
	}
	public void setOrigin(String origin) {
		this.origin = origin;
	}
	@AuditLoggable(fieldName = "pol_id", displayName = "pol_id")
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getServiceType() {
		return serviceType;
	}
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}
	@AuditLoggable(fieldName = "pod_id", displayName = "pod_id")

	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	@AuditLoggable(fieldName = "created_by", displayName = "created_by")
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	@AuditLoggable(fieldName = "created_date", displayName = "created_date")

	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	@AuditLoggable(fieldName = "mrg_no", displayName = "MRG No")

	public String getMrgHdrNo() {
		return mrgHdrNo;
	}
	public void setMrgHdrNo(String mrgHdrNo) {
		this.mrgHdrNo = mrgHdrNo;
	}

	private String created_by;
	private String created_date;
	private String modified_by;
	private String modified_date;

	@AuditLoggable(fieldName = "created_by", displayName = "created_by")
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	
	@AuditLoggable(fieldName = "created_date", displayName = "created_date")
	public String getCreated_date() {
		return created_date;
	}
	public void setCreated_date(String created_date) {
		this.created_date = created_date;
	}
	
	@AuditLoggable(fieldName = "modified_by", displayName = "modified_by")
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	
	@AuditLoggable(fieldName = "modified_date", displayName = "modified_date")
	public String getModified_date() {
		return modified_date;
	}
	public void setModified_date(String modified_date) {
		this.modified_date = modified_date;
	}
	public Boolean getIsMinimumAcceptableFreight() {
		return isMinimumAcceptableFreight;
	}
	public void setIsMinimumAcceptableFreight(Boolean isMinimumAcceptableFreight) {
		this.isMinimumAcceptableFreight = isMinimumAcceptableFreight;
	}

	
	
}

