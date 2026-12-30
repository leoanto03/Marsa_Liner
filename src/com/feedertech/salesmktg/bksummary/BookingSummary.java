package com.feedertech.salesmktg.bksummary;

import java.math.BigDecimal;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BookingSummary extends BasicResultBean {

	private static final long serialVersionUID = 1L;
	private String id;
	private String text;
	private String slotName;
	private String subSlot;
	private String subslotShortName;
	private String slotshortName;
	private String vesselId;
	private String vesselName;
	private String voyageNo;
	private String sectorId;
	private String sectorName;
	private String slot;
	private String mlo;
	private String utilizedTues;
	private String utilizedWeight;
	private String mloShortName;
	private String portCode;
	private String portIsoCode;
	private String terminalCode;
	private String ssfUtil;
	
	private String remarks;
	private String pol;
	private String pod;
	private String fpod;
	private String wo;
	private Integer im51_20;
	private Integer im51_40;
	private String stack;
	private String imCharge;
	private String invoiceTo;
	private String shipment;
	private Integer flexi_20;
	private Integer flexi_40;
	private String exvoyage;
	private String polIsoCode;
	private String podIsoCode;
	private String fpodIsoCode;
	private String special;
	private String billingTerms;
	private Integer totalImco;
	private String docFile;
	private String bookDtlId;
	private String sailingDate;
	private Integer provamount;
	private String proquotno;

	private int flag;
	private List<String> polMultiSelectList;
	private List<String> podMultiSelectList;
	private List<String> fpodMultiSelectList;

	public String getPolIsoCode() {
		return polIsoCode;
	}

	public void setPolIsoCode(String polIsoCode) {
		this.polIsoCode = polIsoCode;
	}

	public String getPodIsoCode() {
		return podIsoCode;
	}

	public void setPodIsoCode(String podIsoCode) {
		this.podIsoCode = podIsoCode;
	}

	public String getFpodIsoCode() {
		return fpodIsoCode;
	}

	public void setFpodIsoCode(String fpodIsoCode) {
		this.fpodIsoCode = fpodIsoCode;
	}

	public Integer getFlexi_20() {
		return flexi_20;
	}

	public void setFlexi_20(Integer flexi_20) {
		this.flexi_20 = flexi_20;
	}

	public Integer getFlexi_40() {
		return flexi_40;
	}

	public void setFlexi_40(Integer flexi_40) {
		this.flexi_40 = flexi_40;
	}

	// vessel utilization
	// vessel capacity added for Slot based fields
	private BigDecimal slotweightpercentage;
	private BigDecimal slotallocteus;
	private BigDecimal slotallocweight;
	private BigDecimal slotallocpercentage;
	private BigDecimal slotutilteus;
	private BigDecimal slotutilweight;
	private BigDecimal slotutilpercentage;

	// vessel capacity added for Total Utilized based fields

	private BigDecimal totalallocation;
	private BigDecimal totalutilized;

	// vessel capacity added for SSF

	private BigDecimal ssfallocteus;
	private BigDecimal ssfallocweight;
	private BigDecimal ssfallocpercentage;
	private BigDecimal ssfutilteus;
	private BigDecimal ssfutilweight;
	private BigDecimal ssfutilpercentage;
	
	private String slotweightpercentagestr;
	private String slotutilpercentagestr;
	
	
	public String getSlotweightpercentagestr() {
		return slotweightpercentagestr;
	}

	public void setSlotweightpercentagestr(String slotweightpercentagestr) {
		this.slotweightpercentagestr = slotweightpercentagestr;
	}

	public String getSlotutilpercentagestr() {
		return slotutilpercentagestr;
	}

	public void setSlotutilpercentagestr(String slotutilpercentagestr) {
		this.slotutilpercentagestr = slotutilpercentagestr;
	}

	public Integer getPolSequence() {
		return polSequence;
	}

	public void setPolSequence(Integer polSequence) {
		this.polSequence = polSequence;
	}

	public Integer getPodSequence() {
		return podSequence;
	}

	public void setPodSequence(Integer podSequence) {
		this.podSequence = podSequence;
	}

	public Integer getM20() {
		return m20;
	}

	public void setM20(Integer m20) {
		this.m20 = m20;
	}

	public Integer getM40() {
		return m40;
	}

	public void setM40(Integer m40) {
		this.m40 = m40;
	}

	public Integer getM45() {
		return m45;
	}

	public void setM45(Integer m45) {
		this.m45 = m45;
	}

	public Integer getD20() {
		return d20;
	}

	public void setD20(Integer d20) {
		this.d20 = d20;
	}

	public Integer getD40() {
		return d40;
	}

	public void setD40(Integer d40) {
		this.d40 = d40;
	}

	public Integer getD45() {
		return d45;
	}

	public void setD45(Integer d45) {
		this.d45 = d45;
	}

	public Integer getR20() {
		return r20;
	}

	public void setR20(Integer r20) {
		this.r20 = r20;
	}

	public Integer getR40() {
		return r40;
	}

	public void setR40(Integer r40) {
		this.r40 = r40;
	}

	public Integer getOog20() {
		return oog20;
	}

	public void setOog20(Integer oog20) {
		this.oog20 = oog20;
	}

	public Integer getOog40() {
		return oog40;
	}

	public void setOog40(Integer oog40) {
		this.oog40 = oog40;
	}

	public Integer getRi20() {
		return ri20;
	}

	public void setRi20(Integer ri20) {
		this.ri20 = ri20;
	}

	public Integer getRi40() {
		return ri40;
	}

	public void setRi40(Integer ri40) {
		this.ri40 = ri40;
	}

	public Integer getMh40() {
		return mh40;
	}

	public void setMh40(Integer mh40) {
		this.mh40 = mh40;
	}

	public Integer getDh40() {
		return dh40;
	}

	public void setDh40(Integer dh40) {
		this.dh40 = dh40;
	}

	public Integer getRh40() {
		return rh40;
	}

	public void setRh40(Integer rh40) {
		this.rh40 = rh40;
	}

	public Integer getDi20() {
		return di20;
	}

	public void setDi20(Integer di20) {
		this.di20 = di20;
	}

	public Integer getDi40() {
		return di40;
	}

	public void setDi40(Integer di40) {
		this.di40 = di40;
	}

	public Integer getDi45() {
		return di45;
	}

	public void setDi45(Integer di45) {
		this.di45 = di45;
	}

	public Integer getMi20() {
		return mi20;
	}

	public void setMi20(Integer mi20) {
		this.mi20 = mi20;
	}

	public Integer getMi40() {
		return mi40;
	}

	public void setMi40(Integer mi40) {
		this.mi40 = mi40;
	}

	public Integer getOdo20() {
		return odo20;
	}

	public void setOdo20(Integer odo20) {
		this.odo20 = odo20;
	}

	public Integer getOdo40() {
		return odo40;
	}

	public void setOdo40(Integer odo40) {
		this.odo40 = odo40;
	}

	public Integer getOogi20() {
		return oogi20;
	}

	public void setOogi20(Integer oogi20) {
		this.oogi20 = oogi20;
	}

	public Integer getOogi40() {
		return oogi40;
	}

	public void setOogi40(Integer oogi40) {
		this.oogi40 = oogi40;
	}

	public Integer getFlexi() {
		return flexi;
	}

	public void setFlexi(Integer flexi) {
		this.flexi = flexi;
	}

	public Integer getTotal20() {
		return total20;
	}

	public void setTotal20(Integer total20) {
		this.total20 = total20;
	}

	public Integer getTotal40() {
		return total40;
	}

	public void setTotal40(Integer total40) {
		this.total40 = total40;
	}

	public Integer getTotalEmpty() {
		return totalEmpty;
	}

	public void setTotalEmpty(Integer totalEmpty) {
		this.totalEmpty = totalEmpty;
	}

	public Integer getTotalRefer() {
		return totalRefer;
	}

	public void setTotalRefer(Integer totalRefer) {
		this.totalRefer = totalRefer;
	}

	public Integer getTotaloogSlot() {
		return totaloogSlot;
	}

	public void setTotaloogSlot(Integer totaloogSlot) {
		this.totaloogSlot = totaloogSlot;
	}

	public Integer getTotalEmptyMoves() {
		return totalEmptyMoves;
	}

	public void setTotalEmptyMoves(Integer totalEmptyMoves) {
		this.totalEmptyMoves = totalEmptyMoves;
	}

	public Integer getTotalLatentMoves() {
		return totalLatentMoves;
	}

	public void setTotalLatentMoves(Integer totalLatentMoves) {
		this.totalLatentMoves = totalLatentMoves;
	}

	public Integer getTotalMoves() {
		return totalMoves;
	}

	public void setTotalMoves(Integer totalMoves) {
		this.totalMoves = totalMoves;
	}

	public Integer getTotal_tues() {
		return total_tues;
	}

	public void setTotal_tues(Integer total_tues) {
		this.total_tues = total_tues;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public Integer getOogsl() {
		return oogsl;
	}

	public void setOogsl(Integer oogsl) {
		this.oogsl = oogsl;
	}

	private Integer polSequence;
	private Integer podSequence;
	private Integer m20;
	private Integer m40;
	private Integer m45;
	private Integer d20;
	private Integer d40;
	private Integer d45;
	private Integer r20;
	private Integer r40;
	private Integer oog20;
	private Integer oog40;
	private Integer ri20;
	private Integer ri40;
	private Integer mh40;
	private Integer dh40;
	private Integer rh40;
	private Integer di20;
	private Integer di40;
	private Integer di45;
	private Integer mi20;
	private Integer mi40;
	
	private Integer odo20;
	private Integer odo40;
	private Integer oogi20;
	private Integer oogi40;
	
	private Integer flexi;
	private Integer total20;
	private Integer total40;
	private Integer totalEmpty;
	private Integer totalRefer;
	private Integer totaloogSlot;
	private Integer totalEmptyMoves;
	private Integer totalLatentMoves;
	private Integer totalMoves;
	private Integer total_tues;
	private double weight;
	private Integer oogsl;
	private String check;
	
	
	
	

	

	public String getCheck() {
		return check;
	}

	public void setCheck(String check) {
		this.check = check;
	}

	public BigDecimal getSlotallocteus() {
		return slotallocteus;
	}

	public void setSlotallocteus(BigDecimal slotallocteus) {
		this.slotallocteus = slotallocteus;
	}

	public BigDecimal getSlotallocweight() {
		return slotallocweight;
	}

	public void setSlotallocweight(BigDecimal slotallocweight) {
		this.slotallocweight = slotallocweight;
	}

	public BigDecimal getSlotallocpercentage() {
		return slotallocpercentage;
	}

	public void setSlotallocpercentage(BigDecimal slotallocpercentage) {
		this.slotallocpercentage = slotallocpercentage;
	}

	public BigDecimal getSlotutilteus() {
		return slotutilteus;
	}

	public void setSlotutilteus(BigDecimal slotutilteus) {
		this.slotutilteus = slotutilteus;
	}

	public BigDecimal getSlotutilweight() {
		return slotutilweight;
	}

	public void setSlotutilweight(BigDecimal slotutilweight) {
		this.slotutilweight = slotutilweight;
	}

	public BigDecimal getSlotutilpercentage() {
		return slotutilpercentage;
	}

	public void setSlotutilpercentage(BigDecimal slotutilpercentage) {
		this.slotutilpercentage = slotutilpercentage;
	}

	public BigDecimal getTotalallocation() {
		return totalallocation;
	}

	public void setTotalallocation(BigDecimal totalallocation) {
		this.totalallocation = totalallocation;
	}

	public BigDecimal getTotalutilized() {
		return totalutilized;
	}

	public void setTotalutilized(BigDecimal totalutilized) {
		this.totalutilized = totalutilized;
	}

	public BigDecimal getSsfallocteus() {
		return ssfallocteus;
	}

	public void setSsfallocteus(BigDecimal ssfallocteus) {
		this.ssfallocteus = ssfallocteus;
	}

	public BigDecimal getSsfallocweight() {
		return ssfallocweight;
	}

	public void setSsfallocweight(BigDecimal ssfallocweight) {
		this.ssfallocweight = ssfallocweight;
	}

	public BigDecimal getSsfallocpercentage() {
		return ssfallocpercentage;
	}

	public void setSsfallocpercentage(BigDecimal ssfallocpercentage) {
		this.ssfallocpercentage = ssfallocpercentage;
	}

	public BigDecimal getSsfutilteus() {
		return ssfutilteus;
	}

	public void setSsfutilteus(BigDecimal ssfutilteus) {
		this.ssfutilteus = ssfutilteus;
	}

	public BigDecimal getSsfutilweight() {
		return ssfutilweight;
	}

	public void setSsfutilweight(BigDecimal ssfutilweight) {
		this.ssfutilweight = ssfutilweight;
	}

	public BigDecimal getSsfutilpercentage() {
		return ssfutilpercentage;
	}

	public void setSsfutilpercentage(BigDecimal ssfutilpercentage) {
		this.ssfutilpercentage = ssfutilpercentage;
	}

	// vessel utilization

	@Override
	public List getErrors() {
		return errors;
	}

	public void setErrors(List errors) {
		this.errors = errors;
	}

	List errors;

	public String getPolwithSeq() {
		return polwithSeq;
	}

	public void setPolwithSeq(String polwithSeq) {
		this.polwithSeq = polwithSeq;
	}

	public String getPodwithSeq() {
		return podwithSeq;
	}

	public void setPodwithSeq(String podwithSeq) {
		this.podwithSeq = podwithSeq;
	}

	private String polwithSeq;
	private String podwithSeq;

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

	public String getId() {
		return id;
	}

	public String getText() {
		return text;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}



	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}



	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getImCharge() {
		return imCharge;
	}

	public void setImCharge(String imCharge) {
		this.imCharge = imCharge;
	}

	public String getInvoiceTo() {
		return invoiceTo;
	}

	public void setInvoiceTo(String invoiceTo) {
		this.invoiceTo = invoiceTo;
	}

	public String getShipment() {
		return shipment;
	}

	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getSlot() {
		return slot;
	}

	public String getSlotName() {
		return slotName;
	}

	public String getVesselId() {
		return vesselId;
	}

	public String getVesselName() {
		return vesselName;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public String getSectorId() {
		return sectorId;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}
	public String getSlotshortName() {
		return slotshortName;
	}

	public void setSlotshortName(String slotshortName) {
		this.slotshortName = slotshortName;
	}

	public Integer getIm51_20() {
		return im51_20;
	}

	public void setIm51_20(Integer im51_20) {
		this.im51_20 = im51_20;
	}

	public Integer getIm51_40() {
		return im51_40;
	}

	public void setIm51_40(Integer im51_40) {
		this.im51_40 = im51_40;
	}

	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}

	public String getTerminalCode() {
		return terminalCode;
	}

	public void setTerminalCode(String terminalCode) {
		this.terminalCode = terminalCode;
	}

	public String getPortIsoCode() {
		return portIsoCode;
	}

	public void setPortIsoCode(String portIsoCode) {
		this.portIsoCode = portIsoCode;
	}

	public String getUtilizedWeight() {
		return utilizedWeight;
	}

	public void setUtilizedWeight(String utilizedWeight) {
		this.utilizedWeight = utilizedWeight;
	}

	public String getUtilizedTues() {
		return utilizedTues;
	}

	public void setUtilizedTues(String utilizedTues) {
		this.utilizedTues = utilizedTues;
	}

	public String getSsfUtil() {
		return ssfUtil;
	}

	public void setSsfUtil(String ssfUtil) {
		this.ssfUtil = ssfUtil;
	}

	public BigDecimal getSlotweightpercentage() {
		return slotweightpercentage;
	}

	public void setSlotweightpercentage(BigDecimal slotweightpercentage) {
		this.slotweightpercentage = slotweightpercentage;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

	public String getSubslotShortName() {
		return subslotShortName;
	}

	public void setSubslotShortName(String subslotShortName) {
		this.subslotShortName = subslotShortName;
	}

	public int getFlag() {
		return flag;
	}

	public void setFlag(int flag) {
		this.flag = flag;
	}

	public String getSpecial() {
		return special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}

	public List<String> getPolMultiSelectList() {
		return polMultiSelectList;
	}

	public void setPolMultiSelectList(List<String> polMultiSelectList) {
		this.polMultiSelectList = polMultiSelectList;
	}

	public List<String> getPodMultiSelectList() {
		return podMultiSelectList;
	}

	public void setPodMultiSelectList(List<String> podMultiSelectList) {
		this.podMultiSelectList = podMultiSelectList;
	}

	public List<String> getFpodMultiSelectList() {
		return fpodMultiSelectList;
	}

	public void setFpodMultiSelectList(List<String> fpodMultiSelectList) {
		this.fpodMultiSelectList = fpodMultiSelectList;
	}

	public String getWo() {
		return wo;
	}

	public void setWo(String wo) {
		this.wo = wo;
	}

	public String getBillingTerms() {
		return billingTerms;
	}

	public void setBillingTerms(String billingTerms) {
		this.billingTerms = billingTerms;
	}

	public Integer getTotalImco() {
		return totalImco;
	}

	public void setTotalImco(Integer totalImco) {
		this.totalImco = totalImco;
	}

	public String getDocFile() {
		return docFile;
	}

	public void setDocFile(String docFile) {
		this.docFile = docFile;
	}

	public String getBookDtlId() {
		return bookDtlId;
	}

	public void setBookDtlId(String bookDtlId) {
		this.bookDtlId = bookDtlId;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public Integer getProvamount() {
		return provamount;
	}

	public void setProvamount(Integer provamount) {
		this.provamount = provamount;
	}

	public String getProquotno() {
		return proquotno;
	}

	public void setProquotno(String proquotno) {
		this.proquotno = proquotno;
	}

	
	
	

}