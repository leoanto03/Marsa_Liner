package com.feedertech.operations.voyage.reStowCostbudgetApprove;

import java.util.List;

import com.feedertech.operations.voyage.miscellaneousApprove.MiscellaneousApproveBean;

public class ReStowCostbudgetApproveBean {

	private String id;
	private String text;
	
	private String vesselCode;
	private String voyageCode;
	
	private String portRotation;
	private String review;
	private String command;
	
	private String firstLevelStatus;
	
	private String firstLevelApprovedDt;
	
	private String portCode;
	private String portSeq;
	
	private String expenseCode;
	
	private String firstLevelApprover;
	
	private String reStowCostNo;
	
	private Double tcAmount;
	private Double bcAmount;
	
	private List<ReStowCostbudgetApproveBean> fileList;
	private Integer filecount;
	
	private String filename;
	private String filePath;
	
	private String firstLevelReview;
	private String firstLevelCommand;
	
	private String message;
	private boolean isDelete;
	
	private String createdBy;
	
	private String color_flag;
	private String approve_by_reject_by;
	
	private String firstLevelRejectStatus;
	
	private String createdDate;
	private String firstLevelDate;
	
	private String sailingDate;
	
	private String lastStatus;
	private String lastUpdatedDate;
	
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
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	public String getVoyageCode() {
		return voyageCode;
	}
	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}
	public String getPortRotation() {
		return portRotation;
	}
	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}
	public String getReview() {
		return review;
	}
	public void setReview(String review) {
		this.review = review;
	}
	public String getCommand() {
		return command;
	}
	public void setCommand(String command) {
		this.command = command;
	}
	public String getFirstLevelStatus() {
		return firstLevelStatus;
	}
	public void setFirstLevelStatus(String firstLevelStatus) {
		this.firstLevelStatus = firstLevelStatus;
	}
	public String getFirstLevelApprovedDt() {
		return firstLevelApprovedDt;
	}
	public void setFirstLevelApprovedDt(String firstLevelApprovedDt) {
		this.firstLevelApprovedDt = firstLevelApprovedDt;
	}
	public String getPortCode() {
		return portCode;
	}
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	public String getPortSeq() {
		return portSeq;
	}
	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}
	public String getExpenseCode() {
		return expenseCode;
	}
	public void setExpenseCode(String expenseCode) {
		this.expenseCode = expenseCode;
	}
	public String getFirstLevelApprover() {
		return firstLevelApprover;
	}
	public void setFirstLevelApprover(String firstLevelApprover) {
		this.firstLevelApprover = firstLevelApprover;
	}
	public String getReStowCostNo() {
		return reStowCostNo;
	}
	public void setReStowCostNo(String reStowCostNo) {
		this.reStowCostNo = reStowCostNo;
	}
	public Double getTcAmount() {
		return tcAmount;
	}
	public void setTcAmount(Double tcAmount) {
		this.tcAmount = tcAmount;
	}
	public Double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(Double bcAmount) {
		this.bcAmount = bcAmount;
	}

	public Integer getFilecount() {
		return filecount;
	}
	public void setFilecount(Integer filecount) {
		this.filecount = filecount;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public String getFirstLevelReview() {
		return firstLevelReview;
	}
	public void setFirstLevelReview(String firstLevelReview) {
		this.firstLevelReview = firstLevelReview;
	}
	public String getFirstLevelCommand() {
		return firstLevelCommand;
	}
	public void setFirstLevelCommand(String firstLevelCommand) {
		this.firstLevelCommand = firstLevelCommand;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public boolean isDelete() {
		return isDelete;
	}
	public void setDelete(boolean isDelete) {
		this.isDelete = isDelete;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getFirstLevelRejectStatus() {
		return firstLevelRejectStatus;
	}
	public void setFirstLevelRejectStatus(String firstLevelRejectStatus) {
		this.firstLevelRejectStatus = firstLevelRejectStatus;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getFirstLevelDate() {
		return firstLevelDate;
	}
	public void setFirstLevelDate(String firstLevelDate) {
		this.firstLevelDate = firstLevelDate;
	}
	public String getSailingDate() {
		return sailingDate;
	}
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}
	public String getLastStatus() {
		return lastStatus;
	}
	public void setLastStatus(String lastStatus) {
		this.lastStatus = lastStatus;
	}
	public String getLastUpdatedDate() {
		return lastUpdatedDate;
	}
	public void setLastUpdatedDate(String lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}
	
	

	private List<String> chargeType;
	
	private Double viaQuay20Examount;
	private Double viaQuay20rate;
	private Double viaQuay40Examount;
	private Double viaQuay40rate;
	private Double viaQuay45Examount;
	private Double viaQuay45rate;
	private Double  oog20Examount;
	private Double  oog20rate;
	private Double  oog40Examount;
	private Double   oog40rate;
	private Double  oog45Examount;
	private Double  oog45rate;
	private Double   onBoard20Examount;
	private Double  onBoard20rate;
	private Double onBoard40Examount;
	private Double onBoard40rate;
	private Double onBoard45Examount;
    private Double onBoard45rate;
    private Double reeferPluginrate;
    private Double reeferPluginExamount;
    private boolean gstcheckflag;
    private Double gstPercentage;
    private Double gstPercentageExamount;

	public Double getReeferPluginrate() {
		return reeferPluginrate;
	}
	public void setReeferPluginrate(Double reeferPluginrate) {
		this.reeferPluginrate = reeferPluginrate;
	}
	public Double getReeferPluginExamount() {
		return reeferPluginExamount;
	}
	public void setReeferPluginExamount(Double reeferPluginExamount) {
		this.reeferPluginExamount = reeferPluginExamount;
	}
	public boolean isGstcheckflag() {
		return gstcheckflag;
	}
	public void setGstcheckflag(boolean gstcheckflag) {
		this.gstcheckflag = gstcheckflag;
	}
	public Double getGstPercentage() {
		return gstPercentage;
	}
	public void setGstPercentage(Double gstPercentage) {
		this.gstPercentage = gstPercentage;
	}
	public Double getGstPercentageExamount() {
		return gstPercentageExamount;
	}
	public void setGstPercentageExamount(Double gstPercentageExamount) {
		this.gstPercentageExamount = gstPercentageExamount;
	}
	public Double getViaQuay20Examount() {
		return viaQuay20Examount;
	}
	public void setViaQuay20Examount(Double viaQuay20Examount) {
		this.viaQuay20Examount = viaQuay20Examount;
	}
	public Double getViaQuay20rate() {
		return viaQuay20rate;
	}
	public void setViaQuay20rate(Double viaQuay20rate) {
		this.viaQuay20rate = viaQuay20rate;
	}
	public Double getViaQuay40Examount() {
		return viaQuay40Examount;
	}
	public void setViaQuay40Examount(Double viaQuay40Examount) {
		this.viaQuay40Examount = viaQuay40Examount;
	}
	public Double getViaQuay40rate() {
		return viaQuay40rate;
	}
	public void setViaQuay40rate(Double viaQuay40rate) {
		this.viaQuay40rate = viaQuay40rate;
	}
	public Double getViaQuay45Examount() {
		return viaQuay45Examount;
	}
	public void setViaQuay45Examount(Double viaQuay45Examount) {
		this.viaQuay45Examount = viaQuay45Examount;
	}
	public Double getViaQuay45rate() {
		return viaQuay45rate;
	}
	public void setViaQuay45rate(Double viaQuay45rate) {
		this.viaQuay45rate = viaQuay45rate;
	}
	public Double getOog20Examount() {
		return oog20Examount;
	}
	public void setOog20Examount(Double oog20Examount) {
		this.oog20Examount = oog20Examount;
	}
	public Double getOog20rate() {
		return oog20rate;
	}
	public void setOog20rate(Double oog20rate) {
		this.oog20rate = oog20rate;
	}
	public Double getOog40Examount() {
		return oog40Examount;
	}
	public void setOog40Examount(Double oog40Examount) {
		this.oog40Examount = oog40Examount;
	}
	public Double getOog40rate() {
		return oog40rate;
	}
	public void setOog40rate(Double oog40rate) {
		this.oog40rate = oog40rate;
	}
	public Double getOog45Examount() {
		return oog45Examount;
	}
	public void setOog45Examount(Double oog45Examount) {
		this.oog45Examount = oog45Examount;
	}
	public Double getOog45rate() {
		return oog45rate;
	}
	public void setOog45rate(Double oog45rate) {
		this.oog45rate = oog45rate;
	}
	public Double getOnBoard20Examount() {
		return onBoard20Examount;
	}
	public void setOnBoard20Examount(Double onBoard20Examount) {
		this.onBoard20Examount = onBoard20Examount;
	}
	public Double getOnBoard20rate() {
		return onBoard20rate;
	}
	public void setOnBoard20rate(Double onBoard20rate) {
		this.onBoard20rate = onBoard20rate;
	}
	public Double getOnBoard40Examount() {
		return onBoard40Examount;
	}
	public void setOnBoard40Examount(Double onBoard40Examount) {
		this.onBoard40Examount = onBoard40Examount;
	}
	public Double getOnBoard40rate() {
		return onBoard40rate;
	}
	public void setOnBoard40rate(Double onBoard40rate) {
		this.onBoard40rate = onBoard40rate;
	}
	public Double getOnBoard45Examount() {
		return onBoard45Examount;
	}
	public void setOnBoard45Examount(Double onBoard45Examount) {
		this.onBoard45Examount = onBoard45Examount;
	}
	public Double getOnBoard45rate() {
		return onBoard45rate;
	}
	public void setOnBoard45rate(Double onBoard45rate) {
		this.onBoard45rate = onBoard45rate;
	}
	public List<String> getChargeType() {
		return chargeType;
	}
	public void setChargeType(List<String> chargeType) {
		this.chargeType = chargeType;
	}
	public List<ReStowCostbudgetApproveBean> getFileList() {
		return fileList;
	}
	public void setFileList(List<ReStowCostbudgetApproveBean> fileList) {
		this.fileList = fileList;
	}
	
	public List<ReStowCostbudgetApproveBean> getlReStowCostbudgetApproveBean() {
		return lReStowCostbudgetApproveBean;
	}
	public void setlReStowCostbudgetApproveBean(List<ReStowCostbudgetApproveBean> lReStowCostbudgetApproveBean) {
		this.lReStowCostbudgetApproveBean = lReStowCostbudgetApproveBean;
	}



	public boolean isIstarifflistflag() {
		return istarifflistflag;
	}
	public void setIstarifflistflag(boolean istarifflistflag) {
		this.istarifflistflag = istarifflistflag;
	}



	public Double getBcAmountEx() {
		return bcAmountEx;
	}
	public void setBcAmountEx(Double bcAmountEx) {
		this.bcAmountEx = bcAmountEx;
	}



	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}



	public String getSectorCode() {
		return sectorCode;
	}
	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}



	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}



	private List<ReStowCostbudgetApproveBean> lReStowCostbudgetApproveBean;
	
	private boolean istarifflistflag;
	
	private Double bcAmountEx;
	
	private String fromDate;
	private String sectorCode;
	private String toDate;
	
	
	private boolean portvalidLnEn;
	private Double viaQuay20ExamountLaden;
	private Double viaQuay20rateLaden;
	private Double viaQuay20ExamountEmpty;
	private Double viaQuay20rateEmpty;
	private Double viaQuay40ExamountLaden;
	private Double viaQuay40rateLaden;
	private Double viaQuay40ExamountEmpty;
	private Double viaQuay40rateEmpty;
	private Double viaQuay45ExamountLaden;
	private Double viaQuay45rateLaden;
	private Double viaQuay45ExamountEmpty;
	private Double viaQuay45rateEmpty;
	
	private Double oog20ExamountLaden;
	private Double oog20rateLaden;
	private Double oog20ExamountEmpty;
	private Double oog20rateEmpty;
	private Double oog40ExamountLaden;
	private Double oog40rateLaden;
	private Double oog40ExamountEmpty;
	private Double oog40rateEmpty;
	private Double oog45ExamountLaden;
	private Double oog45rateLaden;
	private Double oog45ExamountEmpty;
	private Double oog45rateEmpty;
	
	private Double onBoard20ExamountLaden;
	private Double onBoard20rateLaden;
	private Double onBoard20ExamountEmpty;
	private Double onBoard20rateEmpty;
	private Double onBoard40ExamountLaden;
	private Double onBoard40rateLaden;
	private Double onBoard40ExamountEmpty;
	private Double onBoard40rateEmpty;
	private Double onBoard45ExamountLaden;
	private Double onBoard45rateLaden;
	private Double onBoard45ExamountEmpty;
	private Double onBoard45rateEmpty;
	
	public boolean isPortvalidLnEn() {
		return portvalidLnEn;
	}
	public void setPortvalidLnEn(boolean portvalidLnEn) {
		this.portvalidLnEn = portvalidLnEn;
	}
	public Double getViaQuay20ExamountLaden() {
		return viaQuay20ExamountLaden;
	}
	public void setViaQuay20ExamountLaden(Double viaQuay20ExamountLaden) {
		this.viaQuay20ExamountLaden = viaQuay20ExamountLaden;
	}
	public Double getViaQuay20rateLaden() {
		return viaQuay20rateLaden;
	}
	public void setViaQuay20rateLaden(Double viaQuay20rateLaden) {
		this.viaQuay20rateLaden = viaQuay20rateLaden;
	}
	public Double getViaQuay20ExamountEmpty() {
		return viaQuay20ExamountEmpty;
	}
	public void setViaQuay20ExamountEmpty(Double viaQuay20ExamountEmpty) {
		this.viaQuay20ExamountEmpty = viaQuay20ExamountEmpty;
	}
	public Double getViaQuay20rateEmpty() {
		return viaQuay20rateEmpty;
	}
	public void setViaQuay20rateEmpty(Double viaQuay20rateEmpty) {
		this.viaQuay20rateEmpty = viaQuay20rateEmpty;
	}
	public Double getViaQuay40ExamountLaden() {
		return viaQuay40ExamountLaden;
	}
	public void setViaQuay40ExamountLaden(Double viaQuay40ExamountLaden) {
		this.viaQuay40ExamountLaden = viaQuay40ExamountLaden;
	}
	public Double getViaQuay40rateLaden() {
		return viaQuay40rateLaden;
	}
	public void setViaQuay40rateLaden(Double viaQuay40rateLaden) {
		this.viaQuay40rateLaden = viaQuay40rateLaden;
	}
	public Double getViaQuay40ExamountEmpty() {
		return viaQuay40ExamountEmpty;
	}
	public void setViaQuay40ExamountEmpty(Double viaQuay40ExamountEmpty) {
		this.viaQuay40ExamountEmpty = viaQuay40ExamountEmpty;
	}
	public Double getViaQuay40rateEmpty() {
		return viaQuay40rateEmpty;
	}
	public void setViaQuay40rateEmpty(Double viaQuay40rateEmpty) {
		this.viaQuay40rateEmpty = viaQuay40rateEmpty;
	}
	public Double getViaQuay45ExamountLaden() {
		return viaQuay45ExamountLaden;
	}
	public void setViaQuay45ExamountLaden(Double viaQuay45ExamountLaden) {
		this.viaQuay45ExamountLaden = viaQuay45ExamountLaden;
	}
	public Double getViaQuay45rateLaden() {
		return viaQuay45rateLaden;
	}
	public void setViaQuay45rateLaden(Double viaQuay45rateLaden) {
		this.viaQuay45rateLaden = viaQuay45rateLaden;
	}
	public Double getViaQuay45ExamountEmpty() {
		return viaQuay45ExamountEmpty;
	}
	public void setViaQuay45ExamountEmpty(Double viaQuay45ExamountEmpty) {
		this.viaQuay45ExamountEmpty = viaQuay45ExamountEmpty;
	}
	public Double getViaQuay45rateEmpty() {
		return viaQuay45rateEmpty;
	}
	public void setViaQuay45rateEmpty(Double viaQuay45rateEmpty) {
		this.viaQuay45rateEmpty = viaQuay45rateEmpty;
	}
	public Double getOog20ExamountLaden() {
		return oog20ExamountLaden;
	}
	public void setOog20ExamountLaden(Double oog20ExamountLaden) {
		this.oog20ExamountLaden = oog20ExamountLaden;
	}
	public Double getOog20rateLaden() {
		return oog20rateLaden;
	}
	public void setOog20rateLaden(Double oog20rateLaden) {
		this.oog20rateLaden = oog20rateLaden;
	}
	public Double getOog20ExamountEmpty() {
		return oog20ExamountEmpty;
	}
	public void setOog20ExamountEmpty(Double oog20ExamountEmpty) {
		this.oog20ExamountEmpty = oog20ExamountEmpty;
	}
	public Double getOog20rateEmpty() {
		return oog20rateEmpty;
	}
	public void setOog20rateEmpty(Double oog20rateEmpty) {
		this.oog20rateEmpty = oog20rateEmpty;
	}
	public Double getOog40ExamountLaden() {
		return oog40ExamountLaden;
	}
	public void setOog40ExamountLaden(Double oog40ExamountLaden) {
		this.oog40ExamountLaden = oog40ExamountLaden;
	}
	public Double getOog40rateLaden() {
		return oog40rateLaden;
	}
	public void setOog40rateLaden(Double oog40rateLaden) {
		this.oog40rateLaden = oog40rateLaden;
	}
	public Double getOog40ExamountEmpty() {
		return oog40ExamountEmpty;
	}
	public void setOog40ExamountEmpty(Double oog40ExamountEmpty) {
		this.oog40ExamountEmpty = oog40ExamountEmpty;
	}
	public Double getOog40rateEmpty() {
		return oog40rateEmpty;
	}
	public void setOog40rateEmpty(Double oog40rateEmpty) {
		this.oog40rateEmpty = oog40rateEmpty;
	}
	public Double getOog45ExamountLaden() {
		return oog45ExamountLaden;
	}
	public void setOog45ExamountLaden(Double oog45ExamountLaden) {
		this.oog45ExamountLaden = oog45ExamountLaden;
	}
	public Double getOog45rateLaden() {
		return oog45rateLaden;
	}
	public void setOog45rateLaden(Double oog45rateLaden) {
		this.oog45rateLaden = oog45rateLaden;
	}
	public Double getOog45ExamountEmpty() {
		return oog45ExamountEmpty;
	}
	public void setOog45ExamountEmpty(Double oog45ExamountEmpty) {
		this.oog45ExamountEmpty = oog45ExamountEmpty;
	}
	public Double getOog45rateEmpty() {
		return oog45rateEmpty;
	}
	public void setOog45rateEmpty(Double oog45rateEmpty) {
		this.oog45rateEmpty = oog45rateEmpty;
	}
	public Double getOnBoard20ExamountLaden() {
		return onBoard20ExamountLaden;
	}
	public void setOnBoard20ExamountLaden(Double onBoard20ExamountLaden) {
		this.onBoard20ExamountLaden = onBoard20ExamountLaden;
	}
	public Double getOnBoard20rateLaden() {
		return onBoard20rateLaden;
	}
	public void setOnBoard20rateLaden(Double onBoard20rateLaden) {
		this.onBoard20rateLaden = onBoard20rateLaden;
	}
	public Double getOnBoard20ExamountEmpty() {
		return onBoard20ExamountEmpty;
	}
	public void setOnBoard20ExamountEmpty(Double onBoard20ExamountEmpty) {
		this.onBoard20ExamountEmpty = onBoard20ExamountEmpty;
	}
	public Double getOnBoard20rateEmpty() {
		return onBoard20rateEmpty;
	}
	public void setOnBoard20rateEmpty(Double onBoard20rateEmpty) {
		this.onBoard20rateEmpty = onBoard20rateEmpty;
	}
	public Double getOnBoard40ExamountLaden() {
		return onBoard40ExamountLaden;
	}
	public void setOnBoard40ExamountLaden(Double onBoard40ExamountLaden) {
		this.onBoard40ExamountLaden = onBoard40ExamountLaden;
	}
	public Double getOnBoard40rateLaden() {
		return onBoard40rateLaden;
	}
	public void setOnBoard40rateLaden(Double onBoard40rateLaden) {
		this.onBoard40rateLaden = onBoard40rateLaden;
	}
	public Double getOnBoard40ExamountEmpty() {
		return onBoard40ExamountEmpty;
	}
	public void setOnBoard40ExamountEmpty(Double onBoard40ExamountEmpty) {
		this.onBoard40ExamountEmpty = onBoard40ExamountEmpty;
	}
	public Double getOnBoard40rateEmpty() {
		return onBoard40rateEmpty;
	}
	public void setOnBoard40rateEmpty(Double onBoard40rateEmpty) {
		this.onBoard40rateEmpty = onBoard40rateEmpty;
	}
	public Double getOnBoard45ExamountLaden() {
		return onBoard45ExamountLaden;
	}
	public void setOnBoard45ExamountLaden(Double onBoard45ExamountLaden) {
		this.onBoard45ExamountLaden = onBoard45ExamountLaden;
	}
	public Double getOnBoard45rateLaden() {
		return onBoard45rateLaden;
	}
	public void setOnBoard45rateLaden(Double onBoard45rateLaden) {
		this.onBoard45rateLaden = onBoard45rateLaden;
	}
	public Double getOnBoard45ExamountEmpty() {
		return onBoard45ExamountEmpty;
	}
	public void setOnBoard45ExamountEmpty(Double onBoard45ExamountEmpty) {
		this.onBoard45ExamountEmpty = onBoard45ExamountEmpty;
	}
	public Double getOnBoard45rateEmpty() {
		return onBoard45rateEmpty;
	}
	public boolean isComOptcheckflag() {
		return comOptcheckflag;
	}
	public void setComOptcheckflag(boolean comOptcheckflag) {
		this.comOptcheckflag = comOptcheckflag;
	}
	public boolean isStabReqcheckflag() {
		return stabReqcheckflag;
	}
	public void setStabReqcheckflag(boolean stabReqcheckflag) {
		this.stabReqcheckflag = stabReqcheckflag;
	}
	public boolean isPlanMischeckflag() {
		return planMischeckflag;
	}
	public void setPlanMischeckflag(boolean planMischeckflag) {
		this.planMischeckflag = planMischeckflag;
	}
	public String getComOptremarks() {
		return comOptremarks;
	}
	public void setComOptremarks(String comOptremarks) {
		this.comOptremarks = comOptremarks;
	}
	public String getStabReqremarks() {
		return stabReqremarks;
	}
	public void setStabReqremarks(String stabReqremarks) {
		this.stabReqremarks = stabReqremarks;
	}
	public String getPlanMisremarks() {
		return planMisremarks;
	}
	public void setPlanMisremarks(String planMisremarks) {
		this.planMisremarks = planMisremarks;
	}
	public void setOnBoard45rateEmpty(Double onBoard45rateEmpty) {
		this.onBoard45rateEmpty = onBoard45rateEmpty;
	}
	
	public String getColor_flag() {
		return color_flag;
	}
	public void setColor_flag(String color_flag) {
		this.color_flag = color_flag;
	}



	public String getApprove_by_reject_by() {
		return approve_by_reject_by;
	}
	public void setApprove_by_reject_by(String approve_by_reject_by) {
		this.approve_by_reject_by = approve_by_reject_by;
	}



	private boolean comOptcheckflag;
	private boolean stabReqcheckflag;
	private boolean planMischeckflag;
	private String comOptremarks;
	private String stabReqremarks;
	private String planMisremarks;
	
}

