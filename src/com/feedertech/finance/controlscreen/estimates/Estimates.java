package com.feedertech.finance.controlscreen.estimates;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "estimates", formCode = "F0246")
public class Estimates {
    private String invoiceNo;
    private String operationFlag;
    private String filePath; 
    
	public String getOperationFlag() {
		return operationFlag;
	}
	public void setOperationFlag(String operationFlag) {
		this.operationFlag = operationFlag;
	}
	private double bcAmount;
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}
	private String estimateCode;
	private List files;
	public List getFiles() {
		return files;
	}
	public void setFiles(List files) {
		this.files = files;
	}
	private String jvNo;
	private String vesselCode;
	private String voyageId;
	private String sectorCode;
	private String sectorName;
	private String vesselName;
	private String portCode;
	private String pod;
	private String voyagestatus;
	private double bcAmountApproved;
	private String port;
	private int portSequence;
	private String  accountHeadCode;
	
	private String  provisionAmt;
	private String  portRotation;
	private String pendingWprClosed;
	
	
	
	public String getProvisionAmt() {
		return provisionAmt;
	}
	public void setProvisionAmt(String provisionAmt) {
		this.provisionAmt = provisionAmt;
	}
	public String getPortRotation() {
		return portRotation;
	}
	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}
	public String getAccountHeadCode() {
		return accountHeadCode;
	}
	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	
	
	public int getPortSequence() {
		return portSequence;
	}
	public void setPortSequence(int portSequence) {
		this.portSequence = portSequence;
	}
	public double getBcAmountApproved() {
		return bcAmountApproved;
	}
	public List<EstimatesDtlBean> getLashCostList() {
		return lashCostList;
	}
	public void setLashCostList(List<EstimatesDtlBean> lashCostList) {
		this.lashCostList = lashCostList;
	}
	public void setBcAmountApproved(double bcAmountApproved) {
		this.bcAmountApproved = bcAmountApproved;
	}
	private double expectedRvDays;
	private double actualRvDays;
	private String currencyCode;
	private String currencyName;
	private double exchangeRate;
	private String companyName;
	private String companyCode;
	private String entryDate;
	private double charterHireCost;
	private double charterHireCostApproved;
	private double reeferAllowanceCost;
	private double reeferAllowanceCostApproved;
	public double getCharterHireCostApproved() {
		return charterHireCostApproved;
	}
	public void setCharterHireCostApproved(double charterHireCostApproved) {
		this.charterHireCostApproved = charterHireCostApproved;
	}
	private double charterHireCostcrt;
	private String voyageClose;
	private double charterHireCostbalance;
	private String charterRemarks;
	private String reeferAllowanceRemarks;
	private double fuelOilCost;
	private double fuelOilCostApproved;
	public double getFuelOilCostApproved() {
		return fuelOilCostApproved;
	}
	public void setFuelOilCostApproved(double fuelOilCostApproved) {
		this.fuelOilCostApproved = fuelOilCostApproved;
	}
	private double fuelOilCostcrt;
	private double fuelOilCostbalance;
	private String fuelRemarks;
	private double gasOilCost;
	private double gasOilCostApproved;
	public double getGasOilCostApproved() {
		return gasOilCostApproved;
	}
	public void setGasOilCostApproved(double gasOilCostApproved) {
		this.gasOilCostApproved = gasOilCostApproved;
	}
	private double gasOilCostcrt;
	private double gasOilCostbalance;
	private String gastOilRemarks;
	private double portCost;
	private String portRemarks;
	private double agencyCost;
	private String agencyRemarks;
	private double otherCost;
	private String otherRemarks;
	private String remarks;
	private double miscCalCost;
	private double miscCalCostApproved;
	public double getMiscCalCostApproved() {
		return miscCalCostApproved;
	}
	public void setMiscCalCostApproved(double miscCalCostApproved) {
		this.miscCalCostApproved = miscCalCostApproved;
	}
	private String created_date; 
	private String miscCalCostRemarks;
	private List<EstimatesDtlBean> otherCostDlt;
	private List<EstimatesDtlBean> otherCostList;
	private List<EstimatesDtlBean> portCostList;
	private List<EstimatesDtlBean> agencyCostList;
	private List<EstimatesDtlBean> monitoringCostList;
	private List<EstimatesDtlBean> insuranceCostList;
	private List<EstimatesDtlBean> slotCostList;
	private List<EstimatesDtlBean> voyagePortList;
	private List<EstimatesDtlBean> thcCostList;
	List<EstimatesDtlBean> ipastevedoringCostList;
	private List<EstimatesDtlBean> lashCostList;
	private List<EstimatesDtlBean> overtimeCostList;
	
	private String OFFHIRE_fromdate;
	private String OFFHIRE_todate;
	
	
	public String getOFFHIRE_fromdate() {
		return OFFHIRE_fromdate;
	}
	public void setOFFHIRE_fromdate(String oFFHIRE_fromdate) {
		OFFHIRE_fromdate = oFFHIRE_fromdate;
	}
	public String getOFFHIRE_todate() {
		return OFFHIRE_todate;
	}
	public void setOFFHIRE_todate(String oFFHIRE_todate) {
		OFFHIRE_todate = oFFHIRE_todate;
	}
	public List<EstimatesDtlBean> getIpastevedoringCostList() {
		return ipastevedoringCostList;
	}
	public void setIpastevedoringCostList(List<EstimatesDtlBean> ipastevedoringCostList) {
		this.ipastevedoringCostList = ipastevedoringCostList;
	}
	public List<EstimatesDtlBean> getOvertimeCostList() {
		return overtimeCostList;
	}
	public void setOvertimeCostList(List<EstimatesDtlBean> overtimeCostList) {
		this.overtimeCostList = overtimeCostList;
	}
	private String userId;
	private String status;
	private String voyageCostingStatus;
	private String estimatesStatus;
	private String vesselOwner;
	private String vesselOperator;
	private String activity;
	private String companyLocation;
	private String vesselOpeatorAcctCode;
	private String[] jvNoList;
	private String jvNoFO;
	private String jvNoGO;
	private String jvNoCH;
	private String jvNoReefAll;
	private int slNoFO;
	private int slNoGO;
	private int slNoCH;
	private int slNoReefAll;
	private String deletedEstDtl[];
	private boolean chartercostcheckap;
	private boolean chartercostcheck;
	private boolean reeferAllowancecostcheckap;
	private boolean reeferAllowancecostcheck;
	private String miscApprovedDt;
	private boolean misccalcostcheckap;
	private boolean misccalcostcheck;
	private String portSeq;
	private String journalNo;
	private String referenceNo;
	private int sljournalNo;
	private boolean bunkercostcheckap;
	private boolean bunkercostcheck;
	private boolean portcostcheckap;
	private boolean portcostcheck;
	private boolean agentcostcheckap;
	private boolean agentcostcheck;
	private boolean slotcostcheckap;
	private boolean slotcostcheck;
	private boolean gasOilCostcheckap;
	private boolean fuelOilCostcheckap;

	private boolean monitoringcostcheckap;
	private boolean monitoringcostcheck;
	
	private String operation;

	private String voyCommenceDt;
	private String voyCompletionDt;
	List<EstimatesDtlBean> estimatesDtlAllList;
	private String jvDate;
	private String jvCreatedDate;
	public String getJvCreatedDate() {
		return jvCreatedDate;
	}
	public void setJvCreatedDate(String jvCreatedDate) {
		this.jvCreatedDate = jvCreatedDate;
	}
	private String[] jvCostPostJvNo;

	public String[] getJvCostPostJvNo() {
		return jvCostPostJvNo;
	}
	public void setJvCostPostJvNo(String[] jvCostPostJvNo) {
		this.jvCostPostJvNo = jvCostPostJvNo;
	}
	/** List Status label only: estimate lines with an amount and how many are posted (EstimatesQueryUtil.ESTIMATE_POSTING_JOIN). */
	private Integer estLines;
	private Integer estPosted;

	public Integer getEstLines() {
		return estLines;
	}
	public void setEstLines(Integer estLines) {
		this.estLines = estLines;
	}
	public Integer getEstPosted() {
		return estPosted;
	}
	public void setEstPosted(Integer estPosted) {
		this.estPosted = estPosted;
	}
	private String chApprovedDt;
	private String reeferAllowanceApprovedDt;
	private String bukFOApprovedDt;
	private String bukGOApprovedDt;
	private String filename;

	private double audiCalCost;
	private double audiCalCostApproved;
	public double getAudiCalCostApproved() {
		return audiCalCostApproved;
	}
	public void setAudiCalCostApproved(double audiCalCostApproved) {
		this.audiCalCostApproved = audiCalCostApproved;
	}
	private String audiCalCostRemarks;
	private String audiApprovedDt;
	private boolean audicalcostcheckap;
	private boolean audicalcostcheck;

	private double termCost;
	private String termCostRemarks;
	private boolean termcalcostcheckap;
	private boolean termcalcostcheck;
	
	
	private double tallyCost;
	private String tallyCostRemarks;
	private boolean tallycalcostcheckap;
	private boolean tallycalcostcheck;
	

	private double agencymCost;
	private String agencyCostRemarks;
	private boolean agencycalcostcheckap;
	private boolean agencycalcostcheck;
	
	private List<EstimatesDtlBean> termCostList;
	private List<EstimatesDtlBean> tallyCostList;
	private List<EstimatesDtlBean> agencycrcCostList;

	
	
	public List<EstimatesDtlBean> getAgencycrcCostList() {
		return agencycrcCostList;
	}
	public void setAgencycrcCostList(List<EstimatesDtlBean> agencycrcCostList) {
		this.agencycrcCostList = agencycrcCostList;
	}
	public List<EstimatesDtlBean> getTallyCostList() {
		return tallyCostList;
	}
	public void setTallyCostList(List<EstimatesDtlBean> tallyCostList) {
		this.tallyCostList = tallyCostList;
	}
	public List<EstimatesDtlBean> getTermCostList() {
		return termCostList;
	}
	public void setTermCostList(List<EstimatesDtlBean> termCostList) {
		this.termCostList = termCostList;
	}
	public double getAgencymCost() {
		return agencymCost;
	}
	public void setAgencymCost(double agencymCost) {
		this.agencymCost = agencymCost;
	}
	public String getAgencyCostRemarks() {
		return agencyCostRemarks;
	}
	public void setAgencyCostRemarks(String agencyCostRemarks) {
		this.agencyCostRemarks = agencyCostRemarks;
	}
	public boolean isAgencycalcostcheckap() {
		return agencycalcostcheckap;
	}
	public void setAgencycalcostcheckap(boolean agencycalcostcheckap) {
		this.agencycalcostcheckap = agencycalcostcheckap;
	}
	public boolean isAgencycalcostcheck() {
		return agencycalcostcheck;
	}
	public void setAgencycalcostcheck(boolean agencycalcostcheck) {
		this.agencycalcostcheck = agencycalcostcheck;
	}
	public double getTallyCost() {
		return tallyCost;
	}
	public void setTallyCost(double tallyCost) {
		this.tallyCost = tallyCost;
	}
	public String getTallyCostRemarks() {
		return tallyCostRemarks;
	}
	public void setTallyCostRemarks(String tallyCostRemarks) {
		this.tallyCostRemarks = tallyCostRemarks;
	}
	public boolean isTallycalcostcheckap() {
		return tallycalcostcheckap;
	}
	public void setTallycalcostcheckap(boolean tallycalcostcheckap) {
		this.tallycalcostcheckap = tallycalcostcheckap;
	}
	public boolean isTallycalcostcheck() {
		return tallycalcostcheck;
	}
	public void setTallycalcostcheck(boolean tallycalcostcheck) {
		this.tallycalcostcheck = tallycalcostcheck;
	}
	public String getEstimateCode() {
		return estimateCode;
	}
	public void setEstimateCode(String estimateCode) {
		this.estimateCode = estimateCode;
	}
	public String getJvNo() {
		return jvNo;
	}
	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
	}
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	
	@AuditLoggable(fieldName = "voyage_code", displayName = "Voyage")
	public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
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
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getPortCode() {
		return portCode;
	}
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	public String getVoyagestatus() {
		return voyagestatus;
	}
	public void setVoyagestatus(String voyagestatus) {
		this.voyagestatus = voyagestatus;
	}
	@AuditLoggable(fieldName = "expected_days", displayName = "Expected RV Days")
	public double getExpectedRvDays() {
		return expectedRvDays;
	}
	public void setExpectedRvDays(double expectedRvDays) {
		this.expectedRvDays = expectedRvDays;
	}
	@AuditLoggable(fieldName = "actual_days", displayName = "Actual RV Days")
	public double getActualRvDays() {
		return actualRvDays;
	}
	public void setActualRvDays(double actualRvDays) {
		this.actualRvDays = actualRvDays;
	}
	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrencyCode() {
		return currencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}
	public String getCurrencyName() {
		return currencyName;
	}
	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	@AuditLoggable(fieldName = "company_code DT", displayName = "Company")
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	@AuditLoggable(fieldName = "Quot DT", displayName = "Entry Date")
	public String getEntryDate() {
		return entryDate;
	}
	public void setEntryDate(String entryDate) {
		this.entryDate = entryDate;
	}
	public double getCharterHireCost() {
		return charterHireCost;
	}
	public void setCharterHireCost(double charterHireCost) {
		this.charterHireCost = charterHireCost;
	}
	public double getCharterHireCostcrt() {
		return charterHireCostcrt;
	}
	public void setCharterHireCostcrt(double charterHireCostcrt) {
		this.charterHireCostcrt = charterHireCostcrt;
	}
	public String getVoyageClose() {
		return voyageClose;
	}
	public void setVoyageClose(String voyageClose) {
		this.voyageClose = voyageClose;
	}
	public double getCharterHireCostbalance() {
		return charterHireCostbalance;
	}
	public void setCharterHireCostbalance(double charterHireCostbalance) {
		this.charterHireCostbalance = charterHireCostbalance;
	}
	public String getCharterRemarks() {
		return charterRemarks;
	}
	public void setCharterRemarks(String charterRemarks) {
		this.charterRemarks = charterRemarks;
	}
	public double getFuelOilCost() {
		return fuelOilCost;
	}
	public void setFuelOilCost(double fuelOilCost) {
		this.fuelOilCost = fuelOilCost;
	}
	public double getFuelOilCostcrt() {
		return fuelOilCostcrt;
	}
	public void setFuelOilCostcrt(double fuelOilCostcrt) {
		this.fuelOilCostcrt = fuelOilCostcrt;
	}
	public double getFuelOilCostbalance() {
		return fuelOilCostbalance;
	}
	public void setFuelOilCostbalance(double fuelOilCostbalance) {
		this.fuelOilCostbalance = fuelOilCostbalance;
	}
	public String getFuelRemarks() {
		return fuelRemarks;
	}
	public void setFuelRemarks(String fuelRemarks) {
		this.fuelRemarks = fuelRemarks;
	}
	public double getGasOilCost() {
		return gasOilCost;
	}
	public void setGasOilCost(double gasOilCost) {
		this.gasOilCost = gasOilCost;
	}
	public double getGasOilCostcrt() {
		return gasOilCostcrt;
	}
	public void setGasOilCostcrt(double gasOilCostcrt) {
		this.gasOilCostcrt = gasOilCostcrt;
	}
	public double getGasOilCostbalance() {
		return gasOilCostbalance;
	}
	public void setGasOilCostbalance(double gasOilCostbalance) {
		this.gasOilCostbalance = gasOilCostbalance;
	}
	public String getGastOilRemarks() {
		return gastOilRemarks;
	}
	public void setGastOilRemarks(String gastOilRemarks) {
		this.gastOilRemarks = gastOilRemarks;
	}
	public double getPortCost() {
		return portCost;
	}
	public void setPortCost(double portCost) {
		this.portCost = portCost;
	}
	public String getPortRemarks() {
		return portRemarks;
	}
	public void setPortRemarks(String portRemarks) {
		this.portRemarks = portRemarks;
	}
	public double getAgencyCost() {
		return agencyCost;
	}
	public void setAgencyCost(double agencyCost) {
		this.agencyCost = agencyCost;
	}
	public String getAgencyRemarks() {
		return agencyRemarks;
	}
	public void setAgencyRemarks(String agencyRemarks) {
		this.agencyRemarks = agencyRemarks;
	}
	public double getOtherCost() {
		return otherCost;
	}
	public void setOtherCost(double otherCost) {
		this.otherCost = otherCost;
	}
	public String getOtherRemarks() {
		return otherRemarks;
	}
	public void setOtherRemarks(String otherRemarks) {
		this.otherRemarks = otherRemarks;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public double getMiscCalCost() {
		return miscCalCost;
	}
	public void setMiscCalCost(double miscCalCost) {
		this.miscCalCost = miscCalCost;
	}
	public String getCreated_date() {
		return created_date;
	}
	public void setCreated_date(String created_date) {
		this.created_date = created_date;
	}
	public String getMiscCalCostRemarks() {
		return miscCalCostRemarks;
	}
	public void setMiscCalCostRemarks(String miscCalCostRemarks) {
		this.miscCalCostRemarks = miscCalCostRemarks;
	}
	public List<EstimatesDtlBean> getOtherCostList() {
		return otherCostList;
	}
	public void setOtherCostList(List<EstimatesDtlBean> otherCostList) {
		this.otherCostList = otherCostList;
	}
	public List<EstimatesDtlBean> getPortCostList() {
		return portCostList;
	}
	public void setPortCostList(List<EstimatesDtlBean> portCostList) {
		this.portCostList = portCostList;
	}
	public List<EstimatesDtlBean> getAgencyCostList() {
		return agencyCostList;
	}
	public void setAgencyCostList(List<EstimatesDtlBean> agencyCostList) {
		this.agencyCostList = agencyCostList;
	}
	public List<EstimatesDtlBean> getInsuranceCostList() {
		return insuranceCostList;
	}
	public void setInsuranceCostList(List<EstimatesDtlBean> insuranceCostList) {
		this.insuranceCostList = insuranceCostList;
	}
	public List<EstimatesDtlBean> getSlotCostList() {
		return slotCostList;
	}
	public void setSlotCostList(List<EstimatesDtlBean> slotCostList) {
		this.slotCostList = slotCostList;
	}
	public List<EstimatesDtlBean> getVoyagePortList() {
		return voyagePortList;
	}
	public void setVoyagePortList(List<EstimatesDtlBean> voyagePortList) {
		this.voyagePortList = voyagePortList;
	}
	public List<EstimatesDtlBean> getThcCostList() {
		return thcCostList;
	}
	public void setThcCostList(List<EstimatesDtlBean> thcCostList) {
		this.thcCostList = thcCostList;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getVoyageCostingStatus() {
		return voyageCostingStatus;
	}
	public void setVoyageCostingStatus(String voyageCostingStatus) {
		this.voyageCostingStatus = voyageCostingStatus;
	}
	public String getEstimatesStatus() {
		return estimatesStatus;
	}
	public void setEstimatesStatus(String estimatesStatus) {
		this.estimatesStatus = estimatesStatus;
	}
	public String getVesselOwner() {
		return vesselOwner;
	}
	public void setVesselOwner(String vesselOwner) {
		this.vesselOwner = vesselOwner;
	}
	public String getVesselOperator() {
		return vesselOperator;
	}
	public void setVesselOperator(String vesselOperator) {
		this.vesselOperator = vesselOperator;
	}
	public String getActivity() {
		return activity;
	}
	public void setActivity(String activity) {
		this.activity = activity;
	}
	public String getCompanyLocation() {
		return companyLocation;
	}
	public void setCompanyLocation(String companyLocation) {
		this.companyLocation = companyLocation;
	}
	public String getVesselOpeatorAcctCode() {
		return vesselOpeatorAcctCode;
	}
	public void setVesselOpeatorAcctCode(String vesselOpeatorAcctCode) {
		this.vesselOpeatorAcctCode = vesselOpeatorAcctCode;
	}
	public String[] getJvNoList() {
		return jvNoList;
	}
	public void setJvNoList(String jvNoList) {
		if(jvNoList!=null && !jvNoList.trim().isEmpty()){
			this.jvNoList = jvNoList.split(" ");
		}	
	}
	public String getJvNoFO() {
		return jvNoFO;
	}
	public void setJvNoFO(String jvNoFO) {
		this.jvNoFO = jvNoFO;
	}
	public String getJvNoGO() {
		return jvNoGO;
	}
	public void setJvNoGO(String jvNoGO) {
		this.jvNoGO = jvNoGO;
	}
	public String getJvNoCH() {
		return jvNoCH;
	}
	public void setJvNoCH(String jvNoCH) {
		this.jvNoCH = jvNoCH;
	}
	public int getSlNoFO() {
		return slNoFO;
	}
	public void setSlNoFO(int slNoFO) {
		this.slNoFO = slNoFO;
	}
	public int getSlNoGO() {
		return slNoGO;
	}
	public void setSlNoGO(int slNoGO) {
		this.slNoGO = slNoGO;
	}
	public int getSlNoCH() {
		return slNoCH;
	}
	public void setSlNoCH(int slNoCH) {
		this.slNoCH = slNoCH;
	}
	public String[] getDeletedEstDtl() {
		return deletedEstDtl;
	}
	public void setDeletedEstDtl(String[] deletedEstDtl) {
		this.deletedEstDtl = deletedEstDtl;
	}
	public boolean isChartercostcheckap() {
		return chartercostcheckap;
	}
	public void setChartercostcheckap(boolean chartercostcheckap) {
		this.chartercostcheckap = chartercostcheckap;
	}
	public boolean isChartercostcheck() {
		return chartercostcheck;
	}
	public void setChartercostcheck(boolean chartercostcheck) {
		this.chartercostcheck = chartercostcheck;
	}
	public String getMiscApprovedDt() {
		return miscApprovedDt;
	}
	public void setMiscApprovedDt(String miscApprovedDt) {
		this.miscApprovedDt = miscApprovedDt;
	}
	public boolean isMisccalcostcheckap() {
		return misccalcostcheckap;
	}
	public void setMisccalcostcheckap(boolean misccalcostcheckap) {
		this.misccalcostcheckap = misccalcostcheckap;
	}
	public boolean isMisccalcostcheck() {
		return misccalcostcheck;
	}
	public void setMisccalcostcheck(boolean misccalcostcheck) {
		this.misccalcostcheck = misccalcostcheck;
	}
	public String getPortSeq() {
		return portSeq;
	}
	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}
	public String getJournalNo() {
		return journalNo;
	}
	public void setJournalNo(String journalNo) {
		this.journalNo = journalNo;
	}
	public int getSljournalNo() {
		return sljournalNo;
	}
	public void setSljournalNo(int sljournalNo) {
		this.sljournalNo = sljournalNo;
	}
	public boolean isBunkercostcheckap() {
		return bunkercostcheckap;
	}
	public void setBunkercostcheckap(boolean bunkercostcheckap) {
		this.bunkercostcheckap = bunkercostcheckap;
	}
	public boolean isBunkercostcheck() {
		return bunkercostcheck;
	}
	public void setBunkercostcheck(boolean bunkercostcheck) {
		this.bunkercostcheck = bunkercostcheck;
	}
	public boolean isPortcostcheckap() {
		return portcostcheckap;
	}
	public void setPortcostcheckap(boolean portcostcheckap) {
		this.portcostcheckap = portcostcheckap;
	}
	public boolean isPortcostcheck() {
		return portcostcheck;
	}
	public void setPortcostcheck(boolean portcostcheck) {
		this.portcostcheck = portcostcheck;
	}
	public boolean isAgentcostcheckap() {
		return agentcostcheckap;
	}
	public void setAgentcostcheckap(boolean agentcostcheckap) {
		this.agentcostcheckap = agentcostcheckap;
	}
	public boolean isAgentcostcheck() {
		return agentcostcheck;
	}
	public void setAgentcostcheck(boolean agentcostcheck) {
		this.agentcostcheck = agentcostcheck;
	}
	public boolean isSlotcostcheckap() {
		return slotcostcheckap;
	}
	public void setSlotcostcheckap(boolean slotcostcheckap) {
		this.slotcostcheckap = slotcostcheckap;
	}
	public boolean isSlotcostcheck() {
		return slotcostcheck;
	}
	public void setSlotcostcheck(boolean slotcostcheck) {
		this.slotcostcheck = slotcostcheck;
	}
	public boolean isGasOilCostcheckap() {
		return gasOilCostcheckap;
	}
	public void setGasOilCostcheckap(boolean gasOilCostcheckap) {
		this.gasOilCostcheckap = gasOilCostcheckap;
	}
	public boolean isFuelOilCostcheckap() {
		return fuelOilCostcheckap;
	}
	public void setFuelOilCostcheckap(boolean fuelOilCostcheckap) {
		this.fuelOilCostcheckap = fuelOilCostcheckap;
	}
	public String getOperation() {
		return operation;
	}
	public void setOperation(String operation) {
		this.operation = operation;
	}
	public String getVoyCommenceDt() {
		return voyCommenceDt;
	}
	public void setVoyCommenceDt(String voyCommenceDt) {
		this.voyCommenceDt = voyCommenceDt;
	}
	public String getVoyCompletionDt() {
		return voyCompletionDt;
	}
	public void setVoyCompletionDt(String voyCompletionDt) {
		this.voyCompletionDt = voyCompletionDt;
	}
	public List<EstimatesDtlBean> getEstimatesDtlAllList() {
		return estimatesDtlAllList;
	}
	public void setEstimatesDtlAllList(List<EstimatesDtlBean> estimatesDtlAllList) {
		this.estimatesDtlAllList = estimatesDtlAllList;
	}
	public String getJvDate() {
		return jvDate;
	}
	public void setJvDate(String jvDate) {
		this.jvDate = jvDate;
	}
	
	public String getChApprovedDt() {
		return chApprovedDt;
	}
	public void setChApprovedDt(String chApprovedDt) {
		this.chApprovedDt = chApprovedDt;
	}
	public String getBukFOApprovedDt() {
		return bukFOApprovedDt;
	}
	public void setBukFOApprovedDt(String bukFOApprovedDt) {
		this.bukFOApprovedDt = bukFOApprovedDt;
	}
	public String getBukGOApprovedDt() {
		return bukGOApprovedDt;
	}
	public void setBukGOApprovedDt(String bukGOApprovedDt) {
		this.bukGOApprovedDt = bukGOApprovedDt;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public double getAudiCalCost() {
		return audiCalCost;
	}
	public void setAudiCalCost(double audiCalCost) {
		this.audiCalCost = audiCalCost;
	}
	public String getAudiCalCostRemarks() {
		return audiCalCostRemarks;
	}
	public void setAudiCalCostRemarks(String audiCalCostRemarks) {
		this.audiCalCostRemarks = audiCalCostRemarks;
	}
	public String getAudiApprovedDt() {
		return audiApprovedDt;
	}
	public void setAudiApprovedDt(String audiApprovedDt) {
		this.audiApprovedDt = audiApprovedDt;
	}
	public boolean isAudicalcostcheckap() {
		return audicalcostcheckap;
	}
	public void setAudicalcostcheckap(boolean audicalcostcheckap) {
		this.audicalcostcheckap = audicalcostcheckap;
	}
	public boolean isAudicalcostcheck() {
		return audicalcostcheck;
	}
	public void setAudicalcostcheck(boolean audicalcostcheck) {
		this.audicalcostcheck = audicalcostcheck;
	}
	public double getTermCost() {
		return termCost;
	}
	public void setTermCost(double termCost) {
		this.termCost = termCost;
	}
	public String getTermCostRemarks() {
		return termCostRemarks;
	}
	public void setTermCostRemarks(String termCostRemarks) {
		this.termCostRemarks = termCostRemarks;
	}
	public boolean isTermcalcostcheckap() {
		return termcalcostcheckap;
	}
	public void setTermcalcostcheckap(boolean termcalcostcheckap) {
		this.termcalcostcheckap = termcalcostcheckap;
	}
	public boolean isTermcalcostcheck() {
		return termcalcostcheck;
	}
	public void setTermcalcostcheck(boolean termcalcostcheck) {
		this.termcalcostcheck = termcalcostcheck;
	}
	
	
	//code added for dashboard patrick 
	
	private String subject;
	private String ip_address;
	private String scheduletime;
	private String acheive;
	private String status1;
	private String mode;





	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getIp_address() {
		return ip_address;
	}
	public void setIp_address(String ip_address) {
		this.ip_address = ip_address;
	}
	public String getScheduletime() {
		return scheduletime;
	}
	public void setScheduletime(String scheduletime) {
		this.scheduletime = scheduletime;
	}
	public String getAcheive() {
		return acheive;
	}
	public void setAcheive(String acheive) {
		this.acheive = acheive;
	}
	public String getStatus1() {
		return status1;
	}
	public void setStatus1(String status1) {
		this.status1 = status1;
	}
	public String getMode() {
		return mode;
	}
	public void setMode(String mode) {
		this.mode = mode;
	}
	
	public double getVlsfoCost() {
		return vlsfoCost;
	}
	public void setVlsfoCost(double vlsfoCost) {
		this.vlsfoCost = vlsfoCost;
	}
	public double getLsmgoCost() {
		return lsmgoCost;
	}
	public void setLsmgoCost(double lsmgoCost) {
		this.lsmgoCost = lsmgoCost;
	}
	public String getVlsfoRemarks() {
		return vlsfoRemarks;
	}
	public void setVlsfoRemarks(String vlsfoRemarks) {
		this.vlsfoRemarks = vlsfoRemarks;
	}
	public String getLsmgoRemarks() {
		return lsmgoRemarks;
	}
	public void setLsmgoRemarks(String lsmgoRemarks) {
		this.lsmgoRemarks = lsmgoRemarks;
	}
	public boolean isVlsfoCostcheckap() {
		return vlsfoCostcheckap;
	}
	public void setVlsfoCostcheckap(boolean vlsfoCostcheckap) {
		this.vlsfoCostcheckap = vlsfoCostcheckap;
	}
	public boolean isLsmgoCostcheckap() {
		return lsmgoCostcheckap;
	}
	public void setLsmgoCostcheckap(boolean lsmgoCostcheckap) {
		this.lsmgoCostcheckap = lsmgoCostcheckap;
	}
	public double getLsmgoCostApproved() {
		return lsmgoCostApproved;
	}
	public void setLsmgoCostApproved(double lsmgoCostApproved) {
		this.lsmgoCostApproved = lsmgoCostApproved;
	}
	public double getVlsfoCostApproved() {
		return vlsfoCostApproved;
	}
	public void setVlsfoCostApproved(double vlsfoCostApproved) {
		this.vlsfoCostApproved = vlsfoCostApproved;
	}
	public String getBukVLSFOApprovedDt() {
		return bukVLSFOApprovedDt;
	}
	public void setBukVLSFOApprovedDt(String bukVLSFOApprovedDt) {
		this.bukVLSFOApprovedDt = bukVLSFOApprovedDt;
	}
	public String getBukLSMGOApprovedDt() {
		return bukLSMGOApprovedDt;
	}
	public void setBukLSMGOApprovedDt(String bukLSMGOApprovedDt) {
		this.bukLSMGOApprovedDt = bukLSMGOApprovedDt;
	}
	public int getSlNoVLSFO() {
		return slNoVLSFO;
	}
	public void setSlNoVLSFO(int slNoVLSFO) {
		this.slNoVLSFO = slNoVLSFO;
	}
	public int getSlNoLSMGO() {
		return slNoLSMGO;
	}
	public void setSlNoLSMGO(int slNoLSMGO) {
		this.slNoLSMGO = slNoLSMGO;
	}
	public String getJvNoVLSFO() {
		return jvNoVLSFO;
	}
	public void setJvNoVLSFO(String jvNoVLSFO) {
		this.jvNoVLSFO = jvNoVLSFO;
	}
	public String getJvNoLSMGO() {
		return jvNoLSMGO;                    
	}
	
	public void setJvNoLSMGO(String jvNoLSMGO) {
		this.jvNoLSMGO = jvNoLSMGO;
	}

	public List<EstimatesDtlBean> getMonitoringCostList() {
		return monitoringCostList;
	}
	public void setMonitoringCostList(List<EstimatesDtlBean> monitoringCostList) {
		this.monitoringCostList = monitoringCostList;
	}
	public boolean isMonitoringcostcheckap() {
		return monitoringcostcheckap;
	}
	public void setMonitoringcostcheckap(boolean monitoringcostcheckap) {
		this.monitoringcostcheckap = monitoringcostcheckap;
	}
	public boolean isMonitoringcostcheck() {
		return monitoringcostcheck;
	}
	public void setMonitoringcostcheck(boolean monitoringcostcheck) {
		this.monitoringcostcheck = monitoringcostcheck;
	}
	private double vlsfoCost;
	private double lsmgoCost ;
	private String vlsfoRemarks;
	 private String lsmgoRemarks;
	private boolean vlsfoCostcheckap;
	private boolean lsmgoCostcheckap;
	private double lsmgoCostApproved;
	private double vlsfoCostApproved;
	private String bukVLSFOApprovedDt;
	 private String bukLSMGOApprovedDt;
	 private int slNoVLSFO;
	 private int slNoLSMGO;
	 private String jvNoVLSFO;
	 private String jvNoLSMGO;
	 
	private double tallyEdiCost;
	private String tallyEdiCostRemarks;
	private boolean tallyedicalcostcheckap;
	private boolean tallyedicalcostcheck;
	private List<EstimatesDtlBean> tallyEdiCostList;
	
	public double getTallyEdiCost() {
		return tallyEdiCost;
	}
	public void setTallyEdiCost(double tallyEdiCost) {
		this.tallyEdiCost = tallyEdiCost;
	}
	public String getTallyEdiCostRemarks() {
		return tallyEdiCostRemarks;
	}
	public void setTallyEdiCostRemarks(String tallyEdiCostRemarks) {
		this.tallyEdiCostRemarks = tallyEdiCostRemarks;
	}
	public boolean isTallyedicalcostcheckap() {
		return tallyedicalcostcheckap;
	}
	public void setTallyedicalcostcheckap(boolean tallyedicalcostcheckap) {
		this.tallyedicalcostcheckap = tallyedicalcostcheckap;
	}
	public boolean isTallyedicalcostcheck() {
		return tallyedicalcostcheck;
	}
	public void setTallyedicalcostcheck(boolean tallyedicalcostcheck) {
		this.tallyedicalcostcheck = tallyedicalcostcheck;
	}
	public List<EstimatesDtlBean> getTallyEdiCostList() {
		return tallyEdiCostList;
	}
	public void setTallyEdiCostList(List<EstimatesDtlBean> tallyEdiCostList) {
		this.tallyEdiCostList = tallyEdiCostList;
	}
	
	private List<EstimatesDtlBean> ittChargesCostList;
	public List<EstimatesDtlBean> getIttChargesCostList() {
		return ittChargesCostList;
	}
	public void setIttChargesCostList(List<EstimatesDtlBean> ittChargesCostList) {
		this.ittChargesCostList = ittChargesCostList;
	}
	

	private boolean ittchargescalcostcheckap;
	private boolean ittchargescalcostcheck;
	
	public boolean isIttchargescalcostcheckap() {
		return ittchargescalcostcheckap;
	}
	public void setIttchargescalcostcheckap(boolean ittchargescalcostcheckap) {
		this.ittchargescalcostcheckap = ittchargescalcostcheckap;
	}
	public boolean isIttchargescalcostcheck() {
		return ittchargescalcostcheck;
	}
	public void setIttchargescalcostcheck(boolean ittchargescalcostcheck) {
		this.ittchargescalcostcheck = ittchargescalcostcheck;
	}
	
	private List<EstimatesDtlBean> lashingUnlashingList;
	
	public List<EstimatesDtlBean> getLashingUnlashingList() {
		return lashingUnlashingList;
	}
	public void setLashingUnlashingList(List<EstimatesDtlBean> lashingUnlashingList) {
		this.lashingUnlashingList = lashingUnlashingList;
	}
	
	private boolean lashingunlashingcalcostcheckap;
	private boolean lashingunlashingcalcostcheck;
	
	public boolean isLashingunlashingcalcostcheckap() {
		return lashingunlashingcalcostcheckap;
	}
	public void setLashingunlashingcalcostcheckap(boolean lashingunlashingcalcostcheckap) {
		this.lashingunlashingcalcostcheckap = lashingunlashingcalcostcheckap;
	}
	public boolean isLashingunlashingcalcostcheck() {
		return lashingunlashingcalcostcheck;
	}
	public void setLashingunlashingcalcostcheck(boolean lashingunlashingcalcostcheck) {
		this.lashingunlashingcalcostcheck = lashingunlashingcalcostcheck;
	}
	
	private List<EstimatesDtlBean> dardanellesList;
	
	public List<EstimatesDtlBean> getDardanellesList() {
		return dardanellesList;
	}
	public void setDardanellesList(List<EstimatesDtlBean> dardanellesList) {
		this.dardanellesList = dardanellesList;
	}
	
	private boolean dardanellescalcostcheckap;
	private boolean dardanellescalcostcheck;
	
	public boolean isDardanellescalcostcheckap() {
		return dardanellescalcostcheckap;
	}
	public void setDardanellescalcostcheckap(boolean dardanellescalcostcheckap) {
		this.dardanellescalcostcheckap = dardanellescalcostcheckap;
	}
	public boolean isDardanellescalcostcheck() {
		return dardanellescalcostcheck;
	}
	public void setDardanellescalcostcheck(boolean dardanellescalcostcheck) {
		this.dardanellescalcostcheck = dardanellescalcostcheck;
	}

	private List<EstimatesDtlBean> miscCostListNew;
	private boolean misccostcheckap;
	private boolean misccostcheck;
	
	public List<EstimatesDtlBean> getMiscCostListNew() {
		return miscCostListNew;
	}
	public void setMiscCostListNew(List<EstimatesDtlBean> miscCostListNew) {
		this.miscCostListNew = miscCostListNew;
	}
	
	public boolean isMisccostcheckap() {
		return misccostcheckap;
	}
	public void setMisccostcheckap(boolean misccostcheckap) {
		this.misccostcheckap = misccostcheckap;
	}
	public boolean isMisccostcheck() {
		return misccostcheck;
	}
	public void setMisccostcheck(boolean misccostcheck) {
		this.misccostcheck = misccostcheck;
	}
	
	List<EstimatesDtlBean> portChangeChargeList;

	public List<EstimatesDtlBean> getPortChangeChargeList() {
		return portChangeChargeList;
	}

    public void setPortChangeChargeList(List<EstimatesDtlBean> portChangeChargeList) {
		this.portChangeChargeList = portChangeChargeList;
	}
    
    List<EstimatesDtlBean> aqabaPortListChargeList;
    
    
	
	List<EstimatesDtlBean> freightTaxListChargeList;
	List<EstimatesDtlBean> tsCostPrivateVendorList;
	
	public List<EstimatesDtlBean> getTsCostPrivateVendorList() {
		return tsCostPrivateVendorList;
	}
	public void setTsCostPrivateVendorList(List<EstimatesDtlBean> tsCostPrivateVendorList) {
		this.tsCostPrivateVendorList = tsCostPrivateVendorList;
	}
	public List<EstimatesDtlBean> getFreightTaxListChargeList() {
		return freightTaxListChargeList;
	}
	public void setFreightTaxListChargeList(List<EstimatesDtlBean> freightTaxListChargeList) {
		this.freightTaxListChargeList = freightTaxListChargeList;
	}
	private boolean portchangechargecalcostcheckap;
	private boolean portchangechargecalcostcheck;
	
	private boolean aqabaPortListChargecheckap;
	private boolean aqabaPortListChargecheck;
	private boolean freightTaxListChargecheckap;
	private boolean freightTaxListChargecheck;
	
	public boolean isPortchangechargecalcostcheckap() {
		return portchangechargecalcostcheckap;
	}
	public void setPortchangechargecalcostcheckap(boolean portchangechargecalcostcheckap) {
		this.portchangechargecalcostcheckap = portchangechargecalcostcheckap;
	}
	public boolean isPortchangechargecalcostcheck() {
		return portchangechargecalcostcheck;
	}
	public void setPortchangechargecalcostcheck(boolean portchangechargecalcostcheck) {
		this.portchangechargecalcostcheck = portchangechargecalcostcheck;
	}
	
	List<EstimatesDtlBean> suezCanalTransitChargesList;

	public List<EstimatesDtlBean> getSuezCanalTransitChargesList() {
		return suezCanalTransitChargesList;
	}

    public void setSuezCanalTransitChargesList(List<EstimatesDtlBean> suezCanalTransitChargesList) {
		this.suezCanalTransitChargesList = suezCanalTransitChargesList;
	}
    
    private boolean suezcanaltransitchargescalcostcheckap;
	private boolean suezcanaltransitchargescalcostcheck;
	
	public boolean isSuezcanaltransitchargescalcostcheckap() {
		return suezcanaltransitchargescalcostcheckap;
	}
	public void setSuezcanaltransitchargescalcostcheckap(boolean suezcanaltransitchargescalcostcheckap) {
		this.suezcanaltransitchargescalcostcheckap = suezcanaltransitchargescalcostcheckap;
	}
	public boolean isSuezcanaltransitchargescalcostcheck() {
		return suezcanaltransitchargescalcostcheck;
	}
	public void setSuezcanaltransitchargescalcostcheck(boolean suezcanaltransitchargescalcostcheck) {
		this.suezcanaltransitchargescalcostcheck = suezcanaltransitchargescalcostcheck;
	}
	
	List<EstimatesDtlBean> reStowCostBudgetedList;
    List<EstimatesDtlBean> ittCostBudgetedList;
    
    private boolean restowcostbudgetedcalcostcheckap;
	private boolean restowcostbudgetedcalcostcheck;
	private boolean ittcostbudgetedcalcostcheckap;
	private boolean ittcostbudgetedcalcostcheck;
	
	public List<EstimatesDtlBean> getReStowCostBudgetedList() {
		return reStowCostBudgetedList;
	}
	public void setReStowCostBudgetedList(List<EstimatesDtlBean> reStowCostBudgetedList) {
		this.reStowCostBudgetedList = reStowCostBudgetedList;
	}
	public List<EstimatesDtlBean> getIttCostBudgetedList() {
		return ittCostBudgetedList;
	}
	public void setIttCostBudgetedList(List<EstimatesDtlBean> ittCostBudgetedList) {
		this.ittCostBudgetedList = ittCostBudgetedList;
	}
	public boolean isRestowcostbudgetedcalcostcheckap() {
		return restowcostbudgetedcalcostcheckap;
	}
	public void setRestowcostbudgetedcalcostcheckap(boolean restowcostbudgetedcalcostcheckap) {
		this.restowcostbudgetedcalcostcheckap = restowcostbudgetedcalcostcheckap;
	}
	public boolean isRestowcostbudgetedcalcostcheck() {
		return restowcostbudgetedcalcostcheck;
	}
	public void setRestowcostbudgetedcalcostcheck(boolean restowcostbudgetedcalcostcheck) {
		this.restowcostbudgetedcalcostcheck = restowcostbudgetedcalcostcheck;
	}
	public boolean isIttcostbudgetedcalcostcheckap() {
		return ittcostbudgetedcalcostcheckap;
	}
	public void setIttcostbudgetedcalcostcheckap(boolean ittcostbudgetedcalcostcheckap) {
		this.ittcostbudgetedcalcostcheckap = ittcostbudgetedcalcostcheckap;
	}
	public boolean isIttcostbudgetedcalcostcheck() {
		return ittcostbudgetedcalcostcheck;
	}
	public void setIttcostbudgetedcalcostcheck(boolean ittcostbudgetedcalcostcheck) {
		this.ittcostbudgetedcalcostcheck = ittcostbudgetedcalcostcheck;
	}
	
	public boolean isFreightTaxListChargecheck() {
		return freightTaxListChargecheck;
	}
	public void setFreightTaxListChargecheck(boolean freightTaxListChargecheck) {
		this.freightTaxListChargecheck = freightTaxListChargecheck;
	}
	
	public List<EstimatesDtlBean> getAqabaPortListChargeList() {
		return aqabaPortListChargeList;
	}
	public void setAqabaPortListChargeList(List<EstimatesDtlBean> aqabaPortListChargeList) {
		this.aqabaPortListChargeList = aqabaPortListChargeList;
	}
	public boolean isAqabaPortListChargecheckap() {
		return aqabaPortListChargecheckap;
	}
	public void setAqabaPortListChargecheckap(boolean aqabaPortListChargecheckap) {
		this.aqabaPortListChargecheckap = aqabaPortListChargecheckap;
	}
	public boolean isAqabaPortListChargecheck() {
		return aqabaPortListChargecheck;
	}
	public void setAqabaPortListChargecheck(boolean aqabaPortListChargecheck) {
		this.aqabaPortListChargecheck = aqabaPortListChargecheck;
	}
	public boolean isFreightTaxListChargecheckap() {
		return freightTaxListChargecheckap;
	}
	public void setFreightTaxListChargecheckap(boolean freightTaxListChargecheckap) {
		this.freightTaxListChargecheckap = freightTaxListChargecheckap;
	}
	
    public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	
	List<EstimatesDtlBean> stateAgentEmptyMonitoringList;
	private boolean stateagentemptymonitoringcalcostcheckap;
	private boolean stateagentemptymonitoringcalcostcheck;

	public List<EstimatesDtlBean> getStateAgentEmptyMonitoringList() {
		return stateAgentEmptyMonitoringList;
	}
	public void setStateAgentEmptyMonitoringList(List<EstimatesDtlBean> stateAgentEmptyMonitoringList) {
		this.stateAgentEmptyMonitoringList = stateAgentEmptyMonitoringList;
	}
	public boolean isStateagentemptymonitoringcalcostcheckap() {
		return stateagentemptymonitoringcalcostcheckap;
	}
	public void setStateagentemptymonitoringcalcostcheckap(boolean stateagentemptymonitoringcalcostcheckap) {
		this.stateagentemptymonitoringcalcostcheckap = stateagentemptymonitoringcalcostcheckap;
	}
	public boolean isStateagentemptymonitoringcalcostcheck() {
		return stateagentemptymonitoringcalcostcheck;
	}
	public void setStateagentemptymonitoringcalcostcheck(boolean stateagentemptymonitoringcalcostcheck) {
		this.stateagentemptymonitoringcalcostcheck = stateagentemptymonitoringcalcostcheck;
	}
	
	
	public String getJvNoOtherCost() {
		return jvNoOtherCost;
	}
	public void setJvNoOtherCost(String jvNoOtherCost) {
		this.jvNoOtherCost = jvNoOtherCost;
	}
	public String getJvstatusOtherCost() {
		return jvstatusOtherCost;
	}
	public void setJvstatusOtherCost(String jvstatusOtherCost) {
		this.jvstatusOtherCost = jvstatusOtherCost;
	}
	public String getCostType() {
		return costType;
	}
	public void setCostType(String costType) {
		this.costType = costType;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getApprovedDt() {
		return approvedDt;
	}
	public void setApprovedDt(String approvedDt) {
		this.approvedDt = approvedDt;
	}
	public String getDebitAccountHead() {
		return debitAccountHead;
	}
	public void setDebitAccountHead(String debitAccountHead) {
		this.debitAccountHead = debitAccountHead;
	}
	public String getCreditaccounthead() {
		return creditaccounthead;
	}
	public void setCreditaccounthead(String creditaccounthead) {
		this.creditaccounthead = creditaccounthead;
	}
	public String getMasterCode() {
		return masterCode;
	}
	public void setMasterCode(String masterCode) {
		this.masterCode = masterCode;
	}
	public String getIsEdit() {
		return isEdit;
	}
	public void setIsEdit(String isEdit) {
		this.isEdit = isEdit;
	}
	public List<EstimatesDtlBean> getOtherCostDlt() {
		return otherCostDlt;
	}
	public void setOtherCostDlt(List<EstimatesDtlBean> otherCostDlt) {
		this.otherCostDlt = otherCostDlt;
	}
	public List getFiles_Dlt() {
		return files_Dlt;
	}
	public void setFiles_Dlt(List files_Dlt) {
		this.files_Dlt = files_Dlt;
	}
	public String getPendingWprClosed() {
		return pendingWprClosed;
	}
	public void setPendingWprClosed(String pendingWprClosed) {
		this.pendingWprClosed = pendingWprClosed;
	}
	private String jvNoOtherCost;
	private String jvstatusOtherCost;
	private String costType;
	private int id;
	private String approvedDt;
	private String debitAccountHead;
	private String creditaccounthead;
	
	private String masterCode;
	
	private String isEdit;
	
	private List files_Dlt;
	
	private List<EstimatesDtlBean> approveList;
	
	public List<EstimatesDtlBean> getApproveList() {
		return approveList;
	}
	public void setApproveList(List<EstimatesDtlBean> approveList) {
		this.approveList = approveList;
	}
	public String getReferenceNo() {
		return referenceNo;
	}
	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}
	public String getReeferAllowanceRemarks() {
		return reeferAllowanceRemarks;
	}
	public void setReeferAllowanceRemarks(String reeferAllowanceRemarks) {
		this.reeferAllowanceRemarks = reeferAllowanceRemarks;
	}
	public double getReeferAllowanceCost() {
		return reeferAllowanceCost;
	}
	public void setReeferAllowanceCost(double reeferAllowanceCost) {
		this.reeferAllowanceCost = reeferAllowanceCost;
	}
	public double getReeferAllowanceCostApproved() {
		return reeferAllowanceCostApproved;
	}
	public void setReeferAllowanceCostApproved(double reeferAllowanceCostApproved) {
		this.reeferAllowanceCostApproved = reeferAllowanceCostApproved;
	}
	public boolean isReeferAllowancecostcheckap() {
		return reeferAllowancecostcheckap;
	}
	public void setReeferAllowancecostcheckap(boolean reeferAllowancecostcheckap) {
		this.reeferAllowancecostcheckap = reeferAllowancecostcheckap;
	}
	public boolean isReeferAllowancecostcheck() {
		return reeferAllowancecostcheck;
	}
	public void setReeferAllowancecostcheck(boolean reeferAllowancecostcheck) {
		this.reeferAllowancecostcheck = reeferAllowancecostcheck;
	}
	public String getJvNoReefAll() {
		return jvNoReefAll;
	}
	public void setJvNoReefAll(String jvNoReefAll) {
		this.jvNoReefAll = jvNoReefAll;
	}
	public int getSlNoReefAll() {
		return slNoReefAll;
	}
	public void setSlNoReefAll(int slNoReefAll) {
		this.slNoReefAll = slNoReefAll;
	}
	public String getReeferAllowanceApprovedDt() {
		return reeferAllowanceApprovedDt;
	}
	public void setReeferAllowanceApprovedDt(String reeferAllowanceApprovedDt) {
		this.reeferAllowanceApprovedDt = reeferAllowanceApprovedDt;
	}
	
	public boolean isTsCostPrivateVendorcalcostcheckap() {
		return tsCostPrivateVendorcalcostcheckap;
	}
	public void setTsCostPrivateVendorcalcostcheckap(boolean tsCostPrivateVendorcalcostcheckap) {
		this.tsCostPrivateVendorcalcostcheckap = tsCostPrivateVendorcalcostcheckap;
	}
	public boolean isTsCostPrivateVendorcalcostcheck() {
		return tsCostPrivateVendorcalcostcheck;
	}
	public void setTsCostPrivateVendorcalcostcheck(boolean tsCostPrivateVendorcalcostcheck) {
		this.tsCostPrivateVendorcalcostcheck = tsCostPrivateVendorcalcostcheck;
	}
	private boolean tsCostPrivateVendorcalcostcheckap;
	private boolean tsCostPrivateVendorcalcostcheck;
	
	private List<EstimatesDtlBean> portWiseVlsfoList;
	private List<EstimatesDtlBean> portWiseLsmgoList;
	private boolean portWiseVlsfoCheckAp;
	private boolean portWiseLsmgoCheckAp;
	private double totalBunkerCost;
	private List<EstimatesDtlBean> portWiseCharterHireCost;
	private boolean portWiseCharterHireCheckAp;

	public List<EstimatesDtlBean> getPortWiseVlsfoList() {
		return portWiseVlsfoList;
	}
	public void setPortWiseVlsfoList(List<EstimatesDtlBean> portWiseVlsfoList) {
		this.portWiseVlsfoList = portWiseVlsfoList;
	}
	public List<EstimatesDtlBean> getPortWiseLsmgoList() {
		return portWiseLsmgoList;
	}
	public void setPortWiseLsmgoList(List<EstimatesDtlBean> portWiseLsmgoList) {
		this.portWiseLsmgoList = portWiseLsmgoList;
	}
	public boolean isPortWiseVlsfoCheckAp() {
		return portWiseVlsfoCheckAp;
	}
	public void setPortWiseVlsfoCheckAp(boolean portWiseVlsfoCheckAp) {
		this.portWiseVlsfoCheckAp = portWiseVlsfoCheckAp;
	}
	public boolean isPortWiseLsmgoCheckAp() {
		return portWiseLsmgoCheckAp;
	}
	public void setPortWiseLsmgoCheckAp(boolean portWiseLsmgoCheckAp) {
		this.portWiseLsmgoCheckAp = portWiseLsmgoCheckAp;
	}
	public double getTotalBunkerCost() {
		return totalBunkerCost;
	}
	public void setTotalBunkerCost(double totalBunkerCost) {
		this.totalBunkerCost = totalBunkerCost;
	}
	public List<EstimatesDtlBean> getPortWiseCharterHireCost() {
		return portWiseCharterHireCost;
	}
	public void setPortWiseCharterHireCost(List<EstimatesDtlBean> portWiseCharterHireCost) {
		this.portWiseCharterHireCost = portWiseCharterHireCost;
	}
	public boolean isPortWiseCharterHireCheckAp() {
		return portWiseCharterHireCheckAp;
	}
	public void setPortWiseCharterHireCheckAp(boolean portWiseCharterHireCheckAp) {
		this.portWiseCharterHireCheckAp = portWiseCharterHireCheckAp;
	}
	
}