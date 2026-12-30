package com.feedertech.salesmktg.transhipmentsummary;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TranshipmentSummary extends BasicResultBean {

	private static final long serialVersionUID = 1L;
	private String id;
	private String text;
	private String pot1;
	private String pot2;
	private String pot3;
	private String pot4;
	private String fpod;
	private List<String> fpd;
	private String pol;
	private List<String> poll;
	private List<String> podl;
	private String polWithSeq;
	private String slotName;
	private String slotshortName;
	private String mloShortName;
	private List<String> mloshtname;
	private String vesselId;
	private String vesselName;
	private String voyageNo;
	private String sectorId;
	private String sectorName;
	private String slot;
	private String mlo;
	private String subslot;
	private String mloshort;
	private String portCode;
	private int totalEmpty;
	private int totalRefer;
	private int totaloogSlot;
	private int totalEmptyMoves;
	private int totalLatentMoves;
	private int totalMoves;
	private int m20;
	private int m40;
	private int m45;
	private int d20;
	private int d40;
	private int d45;
	private int r20;
	private int r40;
	private int oog20;
	private int oog40;
	private int ri20;
	private int ri40;
	private int mh40;
	private int dh40;
	private int rh40;
	private int di20;
	private int di40;
	private int mi20;
	private int mi40;
	private int flexi;
	private int total20;
	private int total40;
	private int total_tues;
	private int weight;
	private int oogsl;
	private String remarks;
	private int wo;

	private String stack;
	private String imCharge;
	private String invoiceTo;
	private String shipment;
	private int flexi20;
	private int flexi40;
	private int im5120;
	private int im5140;
	private String trasdtlId;
	private String bookdtlid;

	private String blNO;
	private String loadingId;
	private String sailingDate;
	private String customer;
	private String pod;
	private int imco_20;
	private int imco_40;
	private int flexi_20;
	private int flexi_40;
	private String stack_type;
	private String flag;
	private String location;
	private String special;
	private String terms_of_shipment;
	private String payer;
	private String slot_status;
	private int v_d20;
	private int v_d40;
	private int v_di20;
	private int v_di40;
	private int v_r20;
	private int v_r40;
	private int v_oog20;
	private int v_oog40;
	private int v_m20;
	private int v_m40;
	private int twntys;
	private int fortys;
	private String quotation_no;
	private int qpp_id;
	private String missing_sc;
	private String approved_by;
	private String approved_dt;
	private int oog_slot_loss;
	private int no_of_teus;
	private String pod_seq;
	private String company;
	private int no_of_days_delayed;
	private String person_in_charge;
	private String invoiceNo;
	private String billing_terms;
	private double total_weight;
	
	
	
	@Override
	public List getErrors() {
		return errors;
	}

	public void setErrors(List errors) {
		this.errors = errors;
	}

	List errors;

	public int getTotalEmpty() {
		return totalEmpty;
	}

	public void setTotalEmpty(int totalEmpty) {
		this.totalEmpty = totalEmpty;
	}

	public int getTotalRefer() {
		return totalRefer;
	}

	public void setTotalRefer(int totalRefer) {
		this.totalRefer = totalRefer;
	}

	public int getTotaloogSlot() {
		return totaloogSlot;
	}

	public void setTotaloogSlot(int totaloogSlot) {
		this.totaloogSlot = totaloogSlot;
	}

	public int getTotalEmptyMoves() {
		return totalEmptyMoves;
	}

	public void setTotalEmptyMoves(int totalEmptyMoves) {
		this.totalEmptyMoves = totalEmptyMoves;
	}

	public int getTotalLatentMoves() {
		return totalLatentMoves;
	}

	public void setTotalLatentMoves(int totalLatentMoves) {
		this.totalLatentMoves = totalLatentMoves;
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

	public String getPot4() {
		return pot4;
	}

	public void setPot4(String pot4) {
		this.pot4 = pot4;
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

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getMloshort() {
		return mloshort;
	}

	public void setMloshort(String mloshort) {
		this.mloshort = mloshort;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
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

	public int getMh40() {
		return mh40;
	}

	public void setMh40(int mh40) {
		this.mh40 = mh40;
	}

	public int getDh40() {
		return dh40;
	}

	public void setDh40(int dh40) {
		this.dh40 = dh40;
	}

	public int getRh40() {
		return rh40;
	}

	public void setRh40(int rh40) {
		this.rh40 = rh40;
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

	public int getFlexi() {
		return flexi;
	}

	public void setFlexi(int flexi) {
		this.flexi = flexi;
	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	public int getOogsl() {
		return oogsl;
	}

	public void setOogsl(int oogsl) {
		this.oogsl = oogsl;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public int getWo() {
		return wo;
	}

	public void setWo(int wo) {
		this.wo = wo;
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

	public int getTotal_tues() {
		return total_tues;
	}

	public void setTotal_tues(int total_tues) {
		this.total_tues = total_tues;
	}

	public int getTotal20() {
		return total20;
	}

	public int getTotal40() {
		return total40;
	}

	public void setTotal20(int total20) {
		this.total20 = total20;
	}

	public void setTotal40(int total40) {
		this.total40 = total40;
	}

	public String getSlotshortName() {
		return slotshortName;
	}

	public void setSlotshortName(String slotshortName) {
		this.slotshortName = slotshortName;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPolWithSeq() {
		return polWithSeq;
	}

	public void setPolWithSeq(String polWithSeq) {
		this.polWithSeq = polWithSeq;
	}

	public int getTotalMoves() {
		return totalMoves;
	}

	public void setTotalMoves(int totalMoves) {
		this.totalMoves = totalMoves;
	}

	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}

	public int getFlexi20() {
		return flexi20;
	}

	public void setFlexi20(int flexi20) {
		this.flexi20 = flexi20;
	}

	public int getFlexi40() {
		return flexi40;
	}

	public void setFlexi40(int flexi40) {
		this.flexi40 = flexi40;
	}

	public int getIm5120() {
		return im5120;
	}

	public void setIm5120(int im5120) {
		this.im5120 = im5120;
	}

	public int getIm5140() {
		return im5140;
	}

	public void setIm5140(int im5140) {
		this.im5140 = im5140;
	}

	public String getTrasdtlId() {
		return trasdtlId;
	}

	public void setTrasdtlId(String trasdtlId) {
		this.trasdtlId = trasdtlId;
	}

	public String getBookdtlid() {
		return bookdtlid;
	}

	public void setBookdtlid(String bookdtlid) {
		this.bookdtlid = bookdtlid;
	}

	public List<String> getFpd() {
		return fpd;
	}

	public void setFpd(List<String> fpd) {
		this.fpd = fpd;
	}

	public List<String> getPoll() {
		return poll;
	}

	public void setPoll(List<String> poll) {
		this.poll = poll;
	}

	public List<String> getPodl() {
		return podl;
	}

	public void setPodl(List<String> podl) {
		this.podl = podl;
	}

	public List<String> getMloshtname() {
		return mloshtname;
	}

	public void setMloshtname(List<String> mloshtname) {
		this.mloshtname = mloshtname;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	public String getBlNO() {
		return blNO;
	}

	public void setBlNO(String blNO) {
		this.blNO = blNO;
	}

	public String getLoadingId() {
		return loadingId;
	}

	public void setLoadingId(String loadingId) {
		this.loadingId = loadingId;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public int getImco_20() {
		return imco_20;
	}

	public void setImco_20(int imco_20) {
		this.imco_20 = imco_20;
	}

	public int getImco_40() {
		return imco_40;
	}

	public void setImco_40(int imco_40) {
		this.imco_40 = imco_40;
	}

	public int getFlexi_20() {
		return flexi_20;
	}

	public void setFlexi_20(int flexi_20) {
		this.flexi_20 = flexi_20;
	}

	public int getFlexi_40() {
		return flexi_40;
	}

	public void setFlexi_40(int flexi_40) {
		this.flexi_40 = flexi_40;
	}

	public String getStack_type() {
		return stack_type;
	}

	public void setStack_type(String stack_type) {
		this.stack_type = stack_type;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getSpecial() {
		return special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}

	public String getTerms_of_shipment() {
		return terms_of_shipment;
	}

	public void setTerms_of_shipment(String terms_of_shipment) {
		this.terms_of_shipment = terms_of_shipment;
	}

	public String getPayer() {
		return payer;
	}

	public void setPayer(String payer) {
		this.payer = payer;
	}

	public String getSlot_status() {
		return slot_status;
	}

	public void setSlot_status(String slot_status) {
		this.slot_status = slot_status;
	}

	public int getV_d20() {
		return v_d20;
	}

	public void setV_d20(int v_d20) {
		this.v_d20 = v_d20;
	}

	public int getV_d40() {
		return v_d40;
	}

	public void setV_d40(int v_d40) {
		this.v_d40 = v_d40;
	}

	public int getV_di20() {
		return v_di20;
	}

	public void setV_di20(int v_di20) {
		this.v_di20 = v_di20;
	}

	public int getV_di40() {
		return v_di40;
	}

	public void setV_di40(int v_di40) {
		this.v_di40 = v_di40;
	}

	public int getV_r20() {
		return v_r20;
	}

	public void setV_r20(int v_r20) {
		this.v_r20 = v_r20;
	}

	public int getV_r40() {
		return v_r40;
	}

	public void setV_r40(int v_r40) {
		this.v_r40 = v_r40;
	}

	public int getV_oog20() {
		return v_oog20;
	}

	public void setV_oog20(int v_oog20) {
		this.v_oog20 = v_oog20;
	}

	public int getV_oog40() {
		return v_oog40;
	}

	public void setV_oog40(int v_oog40) {
		this.v_oog40 = v_oog40;
	}

	public int getV_m20() {
		return v_m20;
	}

	public void setV_m20(int v_m20) {
		this.v_m20 = v_m20;
	}

	public int getV_m40() {
		return v_m40;
	}

	public void setV_m40(int v_m40) {
		this.v_m40 = v_m40;
	}

	public int getTwntys() {
		return twntys;
	}

	public void setTwntys(int twntys) {
		this.twntys = twntys;
	}

	public int getFortys() {
		return fortys;
	}

	public void setFortys(int fortys) {
		this.fortys = fortys;
	}

	public String getQuotation_no() {
		return quotation_no;
	}

	public void setQuotation_no(String quotation_no) {
		this.quotation_no = quotation_no;
	}

	public int getQpp_id() {
		return qpp_id;
	}

	public void setQpp_id(int qpp_id) {
		this.qpp_id = qpp_id;
	}

	public String getMissing_sc() {
		return missing_sc;
	}

	public void setMissing_sc(String missing_sc) {
		this.missing_sc = missing_sc;
	}

	public String getApproved_by() {
		return approved_by;
	}

	public void setApproved_by(String approved_by) {
		this.approved_by = approved_by;
	}

	public String getApproved_dt() {
		return approved_dt;
	}

	public void setApproved_dt(String approved_dt) {
		this.approved_dt = approved_dt;
	}

	public int getOog_slot_loss() {
		return oog_slot_loss;
	}

	public void setOog_slot_loss(int oog_slot_loss) {
		this.oog_slot_loss = oog_slot_loss;
	}

	public int getNo_of_teus() {
		return no_of_teus;
	}

	public void setNo_of_teus(int no_of_teus) {
		this.no_of_teus = no_of_teus;
	}

	public String getPod_seq() {
		return pod_seq;
	}

	public void setPod_seq(String pod_seq) {
		this.pod_seq = pod_seq;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public int getNo_of_days_delayed() {
		return no_of_days_delayed;
	}

	public void setNo_of_days_delayed(int no_of_days_delayed) {
		this.no_of_days_delayed = no_of_days_delayed;
	}

	public String getPerson_in_charge() {
		return person_in_charge;
	}

	public void setPerson_in_charge(String person_in_charge) {
		this.person_in_charge = person_in_charge;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getBilling_terms() {
		return billing_terms;
	}

	public void setBilling_terms(String billing_terms) {
		this.billing_terms = billing_terms;
	}

	public double getTotal_weight() {
		return total_weight;
	}

	public void setTotal_weight(double total_weight) {
		this.total_weight = total_weight;
	}
	
	
	
}