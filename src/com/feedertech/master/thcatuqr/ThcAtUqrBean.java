package com.feedertech.master.thcatuqr;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "stack_cost", formCode = "F0375")

public class ThcAtUqrBean {
	public double bcAmount;
	public Double amount;
    public Double gst;
    public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public Double getGst() {
		return gst;
	}
	public void setGst(Double gst) {
		this.gst = gst;
	}
	public String invoiceNo;
	public double  muntajat;
	public double getMuntajat() {
		return muntajat;
	}
	public void setMuntajat(double muntajat) {
		this.muntajat = muntajat;
	}
	public double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	private double Generalmertic_rate;
	private double lcGeneralmertic;
	private double lcSTEVEDORE;
	private double import_Generalmertic;
	private double import_STEVEDORE;
	private double export_Generalmertic;
	private double export_STEVEDORE;
	private double qahmd_cost_tc;

	public double getQahmd_cost_tc() {
		return qahmd_cost_tc;
	}
	public void setQahmd_cost_tc(double qahmd_cost_tc) {
		this.qahmd_cost_tc = qahmd_cost_tc;
	}
	public double getLcGeneralmertic() {
		return lcGeneralmertic;
	}
	public void setLcGeneralmertic(double lcGeneralmertic) {
		this.lcGeneralmertic = lcGeneralmertic;
	}
	public double getLcSTEVEDORE() {
		return lcSTEVEDORE;
	}
	public void setLcSTEVEDORE(double lcSTEVEDORE) {
		this.lcSTEVEDORE = lcSTEVEDORE;
	}
	public double getImport_Generalmertic() {
		return import_Generalmertic;
	}
	public void setImport_Generalmertic(double import_Generalmertic) {
		this.import_Generalmertic = import_Generalmertic;
	}
	public double getImport_STEVEDORE() {
		return import_STEVEDORE;
	}
	public void setImport_STEVEDORE(double import_STEVEDORE) {
		this.import_STEVEDORE = import_STEVEDORE;
	}
	public double getExport_Generalmertic() {
		return export_Generalmertic;
	}
	public void setExport_Generalmertic(double export_Generalmertic) {
		this.export_Generalmertic = export_Generalmertic;
	}
	public double getExport_STEVEDORE() {
		return export_STEVEDORE;
	}
	public void setExport_STEVEDORE(double export_STEVEDORE) {
		this.export_STEVEDORE = export_STEVEDORE;
	}
	public double getGeneralmertic_rate() {
		return Generalmertic_rate;
	}
	public void setGeneralmertic_rate(double generalmertic_rate) {
		Generalmertic_rate = generalmertic_rate;
	}
	public double getSTEVEDORE_rate() {
		return STEVEDORE_rate;
	}
	public void setSTEVEDORE_rate(double sTEVEDORE_rate) {
		STEVEDORE_rate = sTEVEDORE_rate;
	}
	public double STEVEDORE_rate ;

	private double general_mertic;
	

	public double getGeneral_mertic() {
		return general_mertic;
	}
	public void setGeneral_mertic(double general_mertic) {
		this.general_mertic = general_mertic;
	}
	private double lcm20;
	private double lcm40;
	private double lcm45;
	private double lcd20;
	private double lcd40;
	private double lcd45;
	private double lcr20;
	private double lcr40;

	private double lcri20;
	private double lcri40;
	private double lcdi20;
	private double lcdi40;
	private double lcmi20;
	private double lcmi40;
	private double lcrh40;
	private double lcoogi20;
	private double lcoogi40;

	private double lcoog20;
	private double lcoog40;
	public double getLcoog20() {
		return lcoog20;
	}
	public void setLcoog20(double lcoog20) {
		this.lcoog20 = lcoog20;
	}
	public double getLcoog40() {
		return lcoog40;
	}
	public void setLcoog40(double lcoog40) {
		this.lcoog40 = lcoog40;
	}
	private double lcimco20;
	private double lcimco40;

	private double lcflexi20;
	private double lcflexi40;
	
	public double getLcm20() {
		return lcm20;
	}
	public void setLcm20(double lcm20) {
		this.lcm20 = lcm20;
	}
	public double getLcm40() {
		return lcm40;
	}
	public void setLcm40(double lcm40) {
		this.lcm40 = lcm40;
	}
	public double getLcm45() {
		return lcm45;
	}
	public void setLcm45(double lcm45) {
		this.lcm45 = lcm45;
	}
	public double getLcd20() {
		return lcd20;
	}
	public void setLcd20(double lcd20) {
		this.lcd20 = lcd20;
	}
	public double getLcd40() {
		return lcd40;
	}
	public void setLcd40(double lcd40) {
		this.lcd40 = lcd40;
	}
	public double getLcd45() {
		return lcd45;
	}
	public void setLcd45(double lcd45) {
		this.lcd45 = lcd45;
	}
	public double getLcr20() {
		return lcr20;
	}
	public void setLcr20(double lcr20) {
		this.lcr20 = lcr20;
	}
	public double getLcr40() {
		return lcr40;
	}
	public void setLcr40(double lcr40) {
		this.lcr40 = lcr40;
	}
	public double getLcri20() {
		return lcri20;
	}
	public void setLcri20(double lcri20) {
		this.lcri20 = lcri20;
	}
	public double getLcri40() {
		return lcri40;
	}
	public void setLcri40(double lcri40) {
		this.lcri40 = lcri40;
	}
	public double getLcdi20() {
		return lcdi20;
	}
	public void setLcdi20(double lcdi20) {
		this.lcdi20 = lcdi20;
	}
	public double getLcdi40() {
		return lcdi40;
	}
	public void setLcdi40(double lcdi40) {
		this.lcdi40 = lcdi40;
	}
	public double getLcmi20() {
		return lcmi20;
	}
	public void setLcmi20(double lcmi20) {
		this.lcmi20 = lcmi20;
	}
	public double getLcmi40() {
		return lcmi40;
	}
	public void setLcmi40(double lcmi40) {
		this.lcmi40 = lcmi40;
	}
	public double getLcrh40() {
		return lcrh40;
	}
	public void setLcrh40(double lcrh40) {
		this.lcrh40 = lcrh40;
	}
	public double getLcoogi20() {
		return lcoogi20;
	}
	public void setLcoogi20(double lcoogi20) {
		this.lcoogi20 = lcoogi20;
	}
	public double getLcoogi40() {
		return lcoogi40;
	}
	public void setLcoogi40(double lcoogi40) {
		this.lcoogi40 = lcoogi40;
	}
	public double getLcimco20() {
		return lcimco20;
	}
	public void setLcimco20(double lcimco20) {
		this.lcimco20 = lcimco20;
	}
	public double getLcimco40() {
		return lcimco40;
	}
	public void setLcimco40(double lcimco40) {
		this.lcimco40 = lcimco40;
	}
	public double getLcflexi20() {
		return lcflexi20;
	}
	public void setLcflexi20(double lcflexi20) {
		this.lcflexi20 = lcflexi20;
	}
	public double getLcflexi40() {
		return lcflexi40;
	}
	public void setLcflexi40(double lcflexi40) {
		this.lcflexi40 = lcflexi40;
	}
	public double import_m20;
	public double export_m45;
	public double getExport_m45() {
		return export_m45;
	}
	public void setExport_m45(double export_m45) {
		this.export_m45 = export_m45;
	}
	public double getExport_r20() {
		return export_r20;
	}
	public void setExport_r20(double export_r20) {
		this.export_r20 = export_r20;
	}
	public double getExport_r40() {
		return export_r40;
	}
	public void setExport_r40(double export_r40) {
		this.export_r40 = export_r40;
	}
	public double export_r20;
	public double export_r40;
	
	public double import_r20;
	public double import_r40;
public double getImport_r20() {
		return import_r20;
	}
	public void setImport_r20(double import_r20) {
		this.import_r20 = import_r20;
	}
	public double getImport_r40() {
		return import_r40;
	}
	public void setImport_r40(double import_r40) {
		this.import_r40 = import_r40;
	}
	public void setImport_m45(double import_m45) {
		this.import_m45 = import_m45;
	}
public double import_mh40;
	public double import_dh40;
	public double import_rh40;
	public double import_di20;
	public double import_di40;
	public double import_mi20;
	public double import_mi40;
	public double import_m40;
	public double import_m45;
	public double import_d20;
	public double import_d40;
	public double import_d45;
	public double import_ri20;
	public double import_ri40;
	public double import_oog20;
	public double import_oogi20;
	public double import_oogi40;
   public double import_oog40;
	public double import_imco20;
	public double import_imco40;
	public double import_flexi20;
	public double import_flexi40;
	public double export_flexi20;
	public double export_flexi40;


	public double getImport_flexi20() {
		return import_flexi20;
	}
	public void setImport_flexi20(double import_flexi20) {
		this.import_flexi20 = import_flexi20;
	}
	public double getImport_flexi40() {
		return import_flexi40;
	}
	public void setImport_flexi40(double import_flexi40) {
		this.import_flexi40 = import_flexi40;
	}
	public double getExport_flexi20() {
		return export_flexi20;
	}
	public void setExport_flexi20(double export_flexi20) {
		this.export_flexi20 = export_flexi20;
	}
	public double getExport_flexi40() {
		return export_flexi40;
	}
	public void setExport_flexi40(double export_flexi40) {
		this.export_flexi40 = export_flexi40;
	}
	public String  load_type;
public String getLoad_type() {
		return load_type;
	}
	public void setLoad_type(String load_type) {
		this.load_type = load_type;
	}
public double export_m20;
	public double export_mh40;
	public double export_dh40;
	public double export_rh40;
	public double export_di20;
	public double export_di40;
	public double export_mi20;
	public double export_mi40;
	public double export_m40;
	public double export_m245;
	public double export_d20;
	public double export_d40;
	public double export_d45;
	public double export_ri20;
	public double export_ri40;
	public double export_oog20;
	public double export_oogi20;
	public double export_oogi40;
   public double export_oog40;
	public double export_imco20;
	public double export_imco40;
public String qno;
	public String getQno() {
		return qno;
	}
	public void setQno(String qno) {
		this.qno = qno;
	}
	public double getImport_m20() {
		return import_m20;
	}
	public void setImport_m20(double import_m20) {
		this.import_m20 = import_m20;
	}
	public double getImport_mh40() {
		return import_mh40;
	}
	public void setImport_mh40(double import_mh40) {
		this.import_mh40 = import_mh40;
	}
	public double getImport_dh40() {
		return import_dh40;
	}
	public void setImport_dh40(double import_dh40) {
		this.import_dh40 = import_dh40;
	}
	public double getImport_rh40() {
		return import_rh40;
	}
	public void setImport_rh40(double import_rh40) {
		this.import_rh40 = import_rh40;
	}
	public double getImport_di20() {
		return import_di20;
	}
	public void setImport_di20(double import_di20) {
		this.import_di20 = import_di20;
	}
	public double getImport_di40() {
		return import_di40;
	}
	public void setImport_di40(double import_di40) {
		this.import_di40 = import_di40;
	}
	public double getImport_mi20() {
		return import_mi20;
	}
	public void setImport_mi20(double import_mi20) {
		this.import_mi20 = import_mi20;
	}
	public double getImport_mi40() {
		return import_mi40;
	}
	public void setImport_mi40(double import_mi40) {
		this.import_mi40 = import_mi40;
	}
	public double getImport_m40() {
		return import_m40;
	}
	public void setImport_m40(double import_m40) {
		this.import_m40 = import_m40;
	}
	public double getImport_m45() {
		return import_m45;
	}
	public void setImport_m245(double import_m45) {
		this.import_m45 = import_m45;
	}
	public double getImport_d20() {
		return import_d20;
	}
	public void setImport_d20(double import_d20) {
		this.import_d20 = import_d20;
	}
	public double getImport_d40() {
		return import_d40;
	}
	public void setImport_d40(double import_d40) {
		this.import_d40 = import_d40;
	}
	public double getImport_d45() {
		return import_d45;
	}
	public void setImport_d45(double import_d45) {
		this.import_d45 = import_d45;
	}
	public double getImport_ri20() {
		return import_ri20;
	}
	public void setImport_ri20(double import_ri20) {
		this.import_ri20 = import_ri20;
	}
	public double getImport_ri40() {
		return import_ri40;
	}
	public void setImport_ri40(double import_ri40) {
		this.import_ri40 = import_ri40;
	}
	public double getImport_oog20() {
		return import_oog20;
	}
	public void setImport_oog20(double import_oog20) {
		this.import_oog20 = import_oog20;
	}
	public double getImport_oogi20() {
		return import_oogi20;
	}
	public void setImport_oogi20(double import_oogi20) {
		this.import_oogi20 = import_oogi20;
	}
	public double getImport_oogi40() {
		return import_oogi40;
	}
	public void setImport_oogi40(double import_oogi40) {
		this.import_oogi40 = import_oogi40;
	}
	public double getImport_oog40() {
		return import_oog40;
	}
	public void setImport_oog40(double import_oog40) {
		this.import_oog40 = import_oog40;
	}
	public double getImport_imco20() {
		return import_imco20;
	}
	public void setImport_imco20(double import_imco20) {
		this.import_imco20 = import_imco20;
	}
	public double getImport_imco40() {
		return import_imco40;
	}
	public void setImport_imco40(double import_imco40) {
		this.import_imco40 = import_imco40;
	}
	public double getExport_m20() {
		return export_m20;
	}
	public void setExport_m20(double export_m20) {
		this.export_m20 = export_m20;
	}
	public double getExport_mh40() {
		return export_mh40;
	}
	public void setExport_mh40(double export_mh40) {
		this.export_mh40 = export_mh40;
	}
	public double getExport_dh40() {
		return export_dh40;
	}
	public void setExport_dh40(double export_dh40) {
		this.export_dh40 = export_dh40;
	}
	public double getExport_rh40() {
		return export_rh40;
	}
	public void setExport_rh40(double export_rh40) {
		this.export_rh40 = export_rh40;
	}
	public double getExport_di20() {
		return export_di20;
	}
	public void setExport_di20(double export_di20) {
		this.export_di20 = export_di20;
	}
	public double getExport_di40() {
		return export_di40;
	}
	public void setExport_di40(double export_di40) {
		this.export_di40 = export_di40;
	}
	public double getExport_mi20() {
		return export_mi20;
	}
	public void setExport_mi20(double export_mi20) {
		this.export_mi20 = export_mi20;
	}
	public double getExport_mi40() {
		return export_mi40;
	}
	public void setExport_mi40(double export_mi40) {
		this.export_mi40 = export_mi40;
	}
	public double getExport_m40() {
		return export_m40;
	}
	public void setExport_m40(double export_m40) {
		this.export_m40 = export_m40;
	}
	public double getExport_m245() {
		return export_m245;
	}
	public void setExport_m245(double export_m245) {
		this.export_m245 = export_m245;
	}
	public double getExport_d20() {
		return export_d20;
	}
	public void setExport_d20(double export_d20) {
		this.export_d20 = export_d20;
	}
	public double getExport_d40() {
		return export_d40;
	}
	public void setExport_d40(double export_d40) {
		this.export_d40 = export_d40;
	}
	public double getExport_d45() {
		return export_d45;
	}
	public void setExport_d45(double export_d45) {
		this.export_d45 = export_d45;
	}
	public double getExport_ri20() {
		return export_ri20;
	}
	public void setExport_ri20(double export_ri20) {
		this.export_ri20 = export_ri20;
	}
	public double getExport_ri40() {
		return export_ri40;
	}
	public void setExport_ri40(double export_ri40) {
		this.export_ri40 = export_ri40;
	}
	public double getExport_oog20() {
		return export_oog20;
	}
	public void setExport_oog20(double export_oog20) {
		this.export_oog20 = export_oog20;
	}
	public double getExport_oogi20() {
		return export_oogi20;
	}
	public void setExport_oogi20(double export_oogi20) {
		this.export_oogi20 = export_oogi20;
	}
	public double getExport_oogi40() {
		return export_oogi40;
	}
	public void setExport_oogi40(double export_oogi40) {
		this.export_oogi40 = export_oogi40;
	}
	public double getExport_oog40() {
		return export_oog40;
	}
	public void setExport_oog40(double export_oog40) {
		this.export_oog40 = export_oog40;
	}
	public double getExport_imco20() {
		return export_imco20;
	}
	public void setExport_imco20(double export_imco20) {
		this.export_imco20 = export_imco20;
	}
	public double getExport_imco40() {
		return export_imco40;
	}
	public void setExport_imco40(double export_imco40) {
		this.export_imco40 = export_imco40;
	}
	public boolean otheraccountcheckap;
	public boolean isOtheraccountcheckap() {
		return otheraccountcheckap;
	}
	public void setOtheraccountcheckap(boolean otheraccountcheckap) {
		this.otheraccountcheckap = otheraccountcheckap;
	}
	public double m20_rate;
	public double m40_rate;
	public double m45_rate;
	public double d20_rate;
	public double d40_rate;
	public double d45_rate;
	public double r20_rate;
	public double r40_rate;
	public double di20_rate;
	public double di40_rate;
	public double mi20_rate;
	public double mi40_rate;
	public double ri20_rate;
	public double ri40_rate;
	public double oog20_rate;
	public double oog40_rate;
	public double oog_loss_rate;
	public double flexi20_rate;
	public double flexi40_rate;
	public double im20_rate;
	public double im40_rate;

	public List<ThcAtUqrBean> thcCostList;


	public List<ThcAtUqrBean> getThcCostList() {
		return thcCostList;
	}
	public void setThcCostList(List<ThcAtUqrBean> thcCostList) {
		this.thcCostList = thcCostList;
	}
	public double flexi_40;
	public double flexi_20;
	public double imco_20;
	public double imco_40;


	public double getM20_rate() {
		return m20_rate;
	}
	public void setM20_rate(double m20_rate) {
		this.m20_rate = m20_rate;
	}
	public double getM40_rate() {
		return m40_rate;
	}
	public void setM40_rate(double m40_rate) {
		this.m40_rate = m40_rate;
	}
	public double getM45_rate() {
		return m45_rate;
	}
	public void setM45_rate(double m45_rate) {
		this.m45_rate = m45_rate;
	}
	public double getD20_rate() {
		return d20_rate;
	}
	public void setD20_rate(double d20_rate) {
		this.d20_rate = d20_rate;
	}
	public double getD40_rate() {
		return d40_rate;
	}
	public void setD40_rate(double d40_rate) {
		this.d40_rate = d40_rate;
	}
	public double getD45_rate() {
		return d45_rate;
	}
	public void setD45_rate(double d45_rate) {
		this.d45_rate = d45_rate;
	}
	public double getR20_rate() {
		return r20_rate;
	}
	public void setR20_rate(double r20_rate) {
		this.r20_rate = r20_rate;
	}
	public double getR40_rate() {
		return r40_rate;
	}
	public void setR40_rate(double r40_rate) {
		this.r40_rate = r40_rate;
	}
	public double getDi20_rate() {
		return di20_rate;
	}
	public void setDi20_rate(double di20_rate) {
		this.di20_rate = di20_rate;
	}
	public double getDi40_rate() {
		return di40_rate;
	}
	public void setDi40_rate(double di40_rate) {
		this.di40_rate = di40_rate;
	}
	public double getMi20_rate() {
		return mi20_rate;
	}
	public void setMi20_rate(double mi20_rate) {
		this.mi20_rate = mi20_rate;
	}
	public double getMi40_rate() {
		return mi40_rate;
	}
	public void setMi40_rate(double mi40_rate) {
		this.mi40_rate = mi40_rate;
	}
	public double getRi20_rate() {
		return ri20_rate;
	}
	public void setRi20_rate(double ri20_rate) {
		this.ri20_rate = ri20_rate;
	}
	public double getRi40_rate() {
		return ri40_rate;
	}
	public void setRi40_rate(double ri40_rate) {
		this.ri40_rate = ri40_rate;
	}
	public double getOog20_rate() {
		return oog20_rate;
	}
	public void setOog20_rate(double oog20_rate) {
		this.oog20_rate = oog20_rate;
	}
	public double getOog40_rate() {
		return oog40_rate;
	}
	public void setOog40_rate(double oog40_rate) {
		this.oog40_rate = oog40_rate;
	}
	public double getOog_loss_rate() {
		return oog_loss_rate;
	}
	public void setOog_loss_rate(double oog_loss_rate) {
		this.oog_loss_rate = oog_loss_rate;
	}
	public double getFlexi20_rate() {
		return flexi20_rate;
	}
	public void setFlexi20_rate(double flexi20_rate) {
		this.flexi20_rate = flexi20_rate;
	}
	public double getFlexi40_rate() {
		return flexi40_rate;
	}
	public void setFlexi40_rate(double flexi40_rate) {
		this.flexi40_rate = flexi40_rate;
	}
	public double getIm20_rate() {
		return im20_rate;
	}
	public void setIm20_rate(double im20_rate) {
		this.im20_rate = im20_rate;
	}
	public double getIm40_rate() {
		return im40_rate;
	}
	public void setIm40_rate(double im40_rate) {
		this.im40_rate = im40_rate;
	}
	public double getFlexi_40() {
		return flexi_40;
	}
	public void setFlexi_40(double flexi_40) {
		this.flexi_40 = flexi_40;
	}
	public double getFlexi_20() {
		return flexi_20;
	}
	public void setFlexi_20(double flexi_20) {
		this.flexi_20 = flexi_20;
	}
	public double getImco_20() {
		return imco_20;
	}
	public void setImco_20(double imco_20) {
		this.imco_20 = imco_20;
	}
	public double getImco_40() {
		return imco_40;
	}
	public void setImco_40(double imco_40) {
		this.imco_40 = imco_40;
	}
	public double getOog_slot_loss() {
		return oog_slot_loss;
	}
	public void setOog_slot_loss(double oog_slot_loss) {
		this.oog_slot_loss = oog_slot_loss;
	}
	public double oog_slot_loss;

	public String containerName;
	public String voyageId;

public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}
public String getContainerName() {
		return containerName;
	}
	public void setContainerName(String containerName) {
		this.containerName = containerName;
	}
public String pod;
public String podSeq;
public String rateType;
	public String getPod() {
	return pod;
}
public void setPod(String pod) {
	this.pod = pod;
}
public String getPodSeq() {
	return podSeq;
}
public void setPodSeq(String podSeq) {
	this.podSeq = podSeq;
}
public String getRateType() {
	return rateType;
}
public void setRateType(String rateType) {
	this.rateType = rateType;
}
	public Boolean Success;

	public Boolean getSuccess() {
		return Success;
	}
	public void setSuccess(Boolean success) {
		Success = success;
	}
	private String pol;

	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	private String jvNo;
	public String getJournal_no() {
		return journal_no;
	}
	public void setJournal_no(String journal_no) {
		this.journal_no = journal_no;
	}

	public double getJournal_debit() {
		return journal_debit;
	}
	public void setJournal_debit(double journal_debit) {
		this.journal_debit = journal_debit;
	}
	public double getJournal_credit() {
		return journal_credit;
	}
	public void setJournal_credit(double journal_credit) {
		this.journal_credit = journal_credit;
	}
	private String jvDate;
	private String narration;
	private String containerNo;
	private String containerType;
	private String loadDischarge;
	public String exVoyage;
	
	
	public String getExVoyage() {
		return exVoyage;
	}
	public void setExVoyage(String exVoyage) {
		this.exVoyage = exVoyage;
	}
	public String getLoadDischarge() {
		return loadDischarge;
	}
	public void setLoadDischarge(String loadDischarge) {
		this.loadDischarge = loadDischarge;
	}
	public String getContainerType() {
		return containerType;
	}
	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}
	public String getContainerNo() {
		return containerNo;
	}
	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}
	private String journal_no;
	private double journal_debit;
	private double rate;
	public double getRate() {
		return rate;
	}
	public void setRate(double rate) {
		this.rate = rate;
	}
	private double journal_credit;
	private double journal_creditusd;
	public double getJournal_creditusd() {
		return journal_creditusd;
	}
	public void setJournal_creditusd(double journal_creditusd) {
		this.journal_creditusd = journal_creditusd;
	}
	public String getJvNo() {
		return jvNo;
	}
	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
	}
	public String getJvDate() {
		return jvDate;
	}
	public void setJvDate(String jvDate) {
		this.jvDate = jvDate;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	private double credit;
	private double debit;
	
	public double getCredit() {
		return credit;
	}
	public void setCredit(double credit) {
		this.credit = credit;
	}
	public double getDebit() {
		return debit;
	}
	public void setDebit(double debit) {
		this.debit = debit;
	}
	private String invoice_no;
	public String getInvoice_no() {
		return invoice_no;
	}
	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}

	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	public double getLumpsum_rate() {
		return lumpsum_rate;
	}
	public void setLumpsum_rate(double lumpsum_rate) {
		this.lumpsum_rate = lumpsum_rate;
	}

	private int qty;
	private double lumpsum_rate;
	private String customer;
	private String customerName;
	private String port;
	private String id;	 
	private String text;  
	private double m20;
	private double m40;
	private double m45;
	private double d20;
	private double d40;
	private double d45;
	private double r20;
	private double r40;
	private double M20qty;
	private double M20rate;
	private double M40qty;
	private double M40rate;
	private double M45qty;
	private double M45rate;
	private double D20qty;
	private double D20rate;
	private double D40qty;
	private double D40rate;

	private double D45qty;
	private double D45rate;
	private double R20qty;
	private double R20rate;
	private double R40qty;
	private double	R40rate;
	public double getM20qty() {
		return M20qty;
	}
	public void setM20qty(double m20qty) {
		M20qty = m20qty;
	}
	public double getM20rate() {
		return M20rate;
	}
	public void setM20rate(double m20rate) {
		M20rate = m20rate;
	}
	public double getM40qty() {
		return M40qty;
	}
	public void setM40qty(double m40qty) {
		M40qty = m40qty;
	}
	public double getM40rate() {
		return M40rate;
	}
	public void setM40rate(double m40rate) {
		M40rate = m40rate;
	}
	public double getM45qty() {
		return M45qty;
	}
	public void setM45qty(double m45qty) {
		M45qty = m45qty;
	}
	public double getM45rate() {
		return M45rate;
	}
	public void setM45rate(double m45rate) {
		M45rate = m45rate;
	}
	public double getD20qty() {
		return D20qty;
	}
	public void setD20qty(double d20qty) {
		D20qty = d20qty;
	}
	public double getD20rate() {
		return D20rate;
	}
	public void setD20rate(double d20rate) {
		D20rate = d20rate;
	}
	public double getD40qty() {
		return D40qty;
	}
	public void setD40qty(double d40qty) {
		D40qty = d40qty;
	}
	public double getD40rate() {
		return D40rate;
	}
	public void setD40rate(double d40rate) {
		D40rate = d40rate;
	}
	public double getD45qty() {
		return D45qty;
	}
	public void setD45qty(double d45qty) {
		D45qty = d45qty;
	}
	public double getD45rate() {
		return D45rate;
	}
	public void setD45rate(double d45rate) {
		D45rate = d45rate;
	}
	public double getR20qty() {
		return R20qty;
	}
	public void setR20qty(double r20qty) {
		R20qty = r20qty;
	}
	public double getR20rate() {
		return R20rate;
	}
	public void setR20rate(double r20rate) {
		R20rate = r20rate;
	}
	public double getR40qty() {
		return R40qty;
	}
	public void setR40qty(double r40qty) {
		R40qty = r40qty;
	}
	public double getR40rate() {
		return R40rate;
	}
	public void setR40rate(double r40rate) {
		R40rate = r40rate;
	}
	private double oog20;
	private double oog40;
	private double imco20;
	private double imco40;	
	private double dh40;
	private double mh40;
	private String currency;
	private String shipment;
	private boolean iconview;
	
	private double ri20;
	private double ri40;
	private double di20;
	private double di40;
	private double mi20;
	private double mi40;
	private double rh40;
	private double oogi20;
	private double oogi40;
	private double flexi20;
	private double flexi40;
	private double generalMertic;
	private double stevedore;
	private String validFrom;
	private String validFrom1;
	private String validTill;
	private String validTill1;
	private String vesselId;
	public String getVesselId() {
		return vesselId;
	}
	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}
	public String getVoyageNo() {
		return voyageNo;
	}
	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	private String voyageNo;
	
	@AuditLoggable(fieldName = "Customer", displayName = "Customer")
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	@AuditLoggable(fieldName = "Customer Name", displayName = "Customer Name")
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	@AuditLoggable(fieldName = "PORT", displayName = "PORT")
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	@AuditLoggable(fieldName = "ID", displayName = "ID")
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
	@AuditLoggable(fieldName = "M20", displayName = "M20")
	public double getM20() {
		return m20;
	}
	public void setM20(double m20) {
		this.m20 = m20;
	}
	@AuditLoggable(fieldName = "M40", displayName = "M40")
	public double getM40() {
		return m40;
	}
	public void setM40(double m40) {
		this.m40 = m40;
	}
	@AuditLoggable(fieldName = "M45", displayName = "M45")
	public double getM45() {
		return m45;
	}
	public void setM45(double m45) {
		this.m45 = m45;
	}
	@AuditLoggable(fieldName = "D20", displayName = "D20")
	public double getD20() {
		return d20;
	}
	public void setD20(double d20) {
		this.d20 = d20;
	}
	@AuditLoggable(fieldName = "D40", displayName = "D40")
	public double getD40() {
		return d40;
	}
	public void setD40(double d40) {
		this.d40 = d40;
	}
	@AuditLoggable(fieldName = "D45", displayName = "D45")
	public double getD45() {
		return d45;
	}
	public void setD45(double d45) {
		this.d45 = d45;
	}
	@AuditLoggable(fieldName = "R20", displayName = "R20")
	public double getR20() {
		return r20;
	}
	public void setR20(double r20) {
		this.r20 = r20;
	}
	@AuditLoggable(fieldName = "R40", displayName = "R40")
	public double getR40() {
		return r40;
	}
	public void setR40(double r40) {
		this.r40 = r40;
	}
	@AuditLoggable(fieldName = "OOG20", displayName = "OOG20")
	public double getOog20() {
		return oog20;
	}
	public void setOog20(double oog20) {
		this.oog20 = oog20;
	}
	@AuditLoggable(fieldName = "OOG40", displayName = "OOG40")
	public double getOog40() {
		return oog40;
	}
	public void setOog40(double oog40) {
		this.oog40 = oog40;
	}
	@AuditLoggable(fieldName = "IMCO20", displayName = "IMCO20")
	public double getImco20() {
		return imco20;
	}
	public void setImco20(double imco20) {
		this.imco20 = imco20;
	}
	@AuditLoggable(fieldName = "IMCO40", displayName = "IMCO40")
	public double getImco40() {
		return imco40;
	}
	public void setImco40(double imco40) {
		this.imco40 = imco40;
	}
	@AuditLoggable(fieldName = "DH40", displayName = "DH40")
	public double getDh40() {
		return dh40;
	}
	public void setDh40(double dh40) {
		this.dh40 = dh40;
	}
	@AuditLoggable(fieldName = "MH40", displayName = "MH40")
	public double getMh40() {
		return mh40;
	}
	public void setMh40(double mh40) {
		this.mh40 = mh40;
	}
	@AuditLoggable(fieldName = "CURRENCY", displayName = "CURRENCY")
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	@AuditLoggable(fieldName = "SHIPMENT", displayName = "SHIPMENT")
	public String getShipment() {
		return shipment;
	}
	public void setShipment(String shipment) {
		this.shipment = shipment;
	}
	public double getRi20() {
		return ri20;
	}
	public void setRi20(double ri20) {
		this.ri20 = ri20;
	}
	public double getRi40() {
		return ri40;
	}
	public void setRi40(double ri40) {
		this.ri40 = ri40;
	}
	public double getDi20() {
		return di20;
	}
	public void setDi20(double di20) {
		this.di20 = di20;
	}
	public double getDi40() {
		return di40;
	}
	public void setDi40(double di40) {
		this.di40 = di40;
	}
	public double getMi20() {
		return mi20;
	}
	public void setMi20(double mi20) {
		this.mi20 = mi20;
	}
	public double getMi40() {
		return mi40;
	}
	public void setMi40(double mi40) {
		this.mi40 = mi40;
	}
	public double getRh40() {
		return rh40;
	}
	public void setRh40(double rh40) {
		this.rh40 = rh40;
	}
	public double getGeneralMertic() {
		return generalMertic;
	}
	public void setGeneralMertic(double generalMertic) {
		this.generalMertic = generalMertic;
	}
	public double getStevedore() {
		return stevedore;
	}
	public void setStevedore(double stevedore) {
		this.stevedore = stevedore;
	}
	public String getValidFrom() {
		return validFrom;
	}
	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}
	public String getValidTill() {
		return validTill;
	}
	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}
	public boolean isIconview() {
		return iconview;
	}
	public void setIconview(boolean iconview) {
		this.iconview = iconview;
	}
	@AuditLoggable(fieldName = "OOGI20", displayName = "OOGI20")
	public double getOogi20() {
		return oogi20;
	}
	public void setOogi20(double oogi20) {
		this.oogi20 = oogi20;
	}
	@AuditLoggable(fieldName = "OOGI40", displayName = "OOGI40")
	public double getOogi40() {
		return oogi40;
	}
	public void setOogi40(double oogi40) {
		this.oogi40 = oogi40;
	}
	
	private String exVoayge;
	private String loadVoyage;

	public String getExVoayge() {
		return exVoayge;
	}
	public void setExVoayge(String exVoayge) {
		this.exVoayge = exVoayge;
	}
	public String getLoadVoyage() {
		return loadVoyage;
	}
	public void setLoadVoyage(String loadVoyage) {
		this.loadVoyage = loadVoyage;
	}
	public String getValidFrom1() {
		return validFrom1;
	}
	public void setValidFrom1(String validFrom1) {
		this.validFrom1 = validFrom1;
	}
	public String getValidTill1() {
		return validTill1;
	}
	public void setValidTill1(String validTill1) {
		this.validTill1 = validTill1;
	}
	
	
	private int containerCount;
	public int getContainerCount() {
		return containerCount;
	}
	public void setContainerCount(int containerCount) {
		this.containerCount = containerCount;
	}
	public double getFlexi20() {
		return flexi20;
	}
	public void setFlexi20(double flexi20) {
		this.flexi20 = flexi20;
	}
	public double getFlexi40() {
		return flexi40;
	}
	public void setFlexi40(double flexi40) {
		this.flexi40 = flexi40;
	}
	
	private double lflexi20;
	private double lflexi40;
	
	public double getLflexi20() {
		return lflexi20;
	}
	public void setLflexi20(double lflexi20) {
		this.lflexi20 = lflexi20;
	}
	public double getLflexi40() {
		return lflexi40;
	}
	public void setLflexi40(double lflexi40) {
		this.lflexi40 = lflexi40;
	}
	
	private double administrationAndStampDuty;

	public double getAdministrationAndStampDuty() {
		return administrationAndStampDuty;
	}

	public void setAdministrationAndStampDuty(double administrationAndStampDuty) {
		this.administrationAndStampDuty = administrationAndStampDuty;
	}
	
	private double administrationAndStampDutyTc;
	
	public double getAdministrationAndStampDutyTc() {
		return administrationAndStampDutyTc;
	}
	
	public void setAdministrationAndStampDutyTc(double administrationAndStampDutyTc) {
		this.administrationAndStampDutyTc = administrationAndStampDutyTc;
	}
	
	private String rateTypeNew;
	
	public String getRateTypeNew() {
		return rateTypeNew;
	}
	public void setRateTypeNew(String rateTypeNew) {
		this.rateTypeNew = rateTypeNew;
	}
	
	private double mh40l;
	private double dh40l;
	private double rh40l;
	private double di20l;
	private double di40l;
	private double mi20l;
	private double mi40l;
	private double m20l;
	private double m40l;
	private double m45l;
	private double d20l;
	private double d40l;
	private double d45l;
	private double r20l;
	private double r40l;
	private double oog20l;
	private double oog40l;
	private double ri20l;
	private double ri40l;
	private double imco20l;
	private double imco40l;
	private double lcmh40l;
	private double lcdh40l;
	private double lcrh40l;
	private double lcdi20l;
	private double lcdi40l;
	private double lcmi20l;
	private double lcmi40l;
	private double lcm20l;
	private double lcm40l;
	private double lcm45l;
	private double lcd20l;
	private double lcd40l;
	private double lcd45l;
	private double lcr20l;
	private double lcr40l;
	private double lcoog20l;
	private double lcoog40l;
	private double lcri20l;
	private double lcri40l;
	private double lcimco20l;
	private double lcimco40l;
	private double oogi20l;
	private double oogi40l;
	private double flexi20l;
	private double flexi40l;
	private double lcoogi20l;
	private double lcoogi40l;
	private double lcflexi20l;
	private double lcflexi40l;
	private double mh40d;
	private double dh40d;
	private double rh40d;
	private double di20d;
	private double di40d;
	private double mi20d;
	private double mi40d;
	private double m20d;
	private double m40d;
	private double m45d;
	private double d20d;
	private double d40d;
	private double d45d;
	private double r20d;
	private double r40d;
	private double oog20d;
	private double oog40d;
	private double ri20d;
	private double ri40d;
	private double imco20d;
	private double imco40d;
	private double lcmh40d;
	private double lcdh40d;
	private double lcrh40d;
	private double lcdi20d;
	private double lcdi40d;
	private double lcmi20d;
	private double lcmi40d;
	private double lcm20d;
	private double lcm40d;
	private double lcm45d;
	private double lcd20d;
	private double lcd40d;
	private double lcd45d;
	private double lcr20d;
	private double lcr40d;
	private double lcoog20d;
	private double lcoog40d;
	private double lcri20d;
	private double lcri40d;
	private double lcimco20d;
	private double lcimco40d;
	private double oogi20d;
	private double oogi40d;
	private double flexi20d;
	private double flexi40d;
	private double lcoogi20d;
	private double lcoogi40d;
	private double lcflexi20d;
	private double lcflexi40d;

	public double getMh40l() {
		return mh40l;
	}

	public void setMh40l(double mh40l) {
		this.mh40l = mh40l;
	}

	public double getDh40l() {
		return dh40l;
	}

	public void setDh40l(double dh40l) {
		this.dh40l = dh40l;
	}

	public double getRh40l() {
		return rh40l;
	}

	public void setRh40l(double rh40l) {
		this.rh40l = rh40l;
	}

	public double getDi20l() {
		return di20l;
	}

	public void setDi20l(double di20l) {
		this.di20l = di20l;
	}

	public double getDi40l() {
		return di40l;
	}

	public void setDi40l(double di40l) {
		this.di40l = di40l;
	}

	public double getMi20l() {
		return mi20l;
	}

	public void setMi20l(double mi20l) {
		this.mi20l = mi20l;
	}

	public double getMi40l() {
		return mi40l;
	}

	public void setMi40l(double mi40l) {
		this.mi40l = mi40l;
	}

	public double getM20l() {
		return m20l;
	}

	public void setM20l(double m20l) {
		this.m20l = m20l;
	}

	public double getM40l() {
		return m40l;
	}

	public void setM40l(double m40l) {
		this.m40l = m40l;
	}

	public double getM45l() {
		return m45l;
	}

	public void setM45l(double m45l) {
		this.m45l = m45l;
	}

	public double getD20l() {
		return d20l;
	}

	public void setD20l(double d20l) {
		this.d20l = d20l;
	}

	public double getD40l() {
		return d40l;
	}

	public void setD40l(double d40l) {
		this.d40l = d40l;
	}

	public double getD45l() {
		return d45l;
	}

	public void setD45l(double d45l) {
		this.d45l = d45l;
	}

	public double getR20l() {
		return r20l;
	}

	public void setR20l(double r20l) {
		this.r20l = r20l;
	}

	public double getR40l() {
		return r40l;
	}

	public void setR40l(double r40l) {
		this.r40l = r40l;
	}

	public double getOog20l() {
		return oog20l;
	}

	public void setOog20l(double oog20l) {
		this.oog20l = oog20l;
	}

	public double getOog40l() {
		return oog40l;
	}

	public void setOog40l(double oog40l) {
		this.oog40l = oog40l;
	}

	public double getRi20l() {
		return ri20l;
	}

	public void setRi20l(double ri20l) {
		this.ri20l = ri20l;
	}

	public double getRi40l() {
		return ri40l;
	}

	public void setRi40l(double ri40l) {
		this.ri40l = ri40l;
	}

	public double getImco20l() {
		return imco20l;
	}

	public void setImco20l(double imco20l) {
		this.imco20l = imco20l;
	}

	public double getImco40l() {
		return imco40l;
	}

	public void setImco40l(double imco40l) {
		this.imco40l = imco40l;
	}

	public double getLcmh40l() {
		return lcmh40l;
	}

	public void setLcmh40l(double lcmh40l) {
		this.lcmh40l = lcmh40l;
	}

	public double getLcdh40l() {
		return lcdh40l;
	}

	public void setLcdh40l(double lcdh40l) {
		this.lcdh40l = lcdh40l;
	}

	public double getLcrh40l() {
		return lcrh40l;
	}

	public void setLcrh40l(double lcrh40l) {
		this.lcrh40l = lcrh40l;
	}

	public double getLcdi20l() {
		return lcdi20l;
	}

	public void setLcdi20l(double lcdi20l) {
		this.lcdi20l = lcdi20l;
	}

	public double getLcdi40l() {
		return lcdi40l;
	}

	public void setLcdi40l(double lcdi40l) {
		this.lcdi40l = lcdi40l;
	}

	public double getLcmi20l() {
		return lcmi20l;
	}

	public void setLcmi20l(double lcmi20l) {
		this.lcmi20l = lcmi20l;
	}

	public double getLcmi40l() {
		return lcmi40l;
	}

	public void setLcmi40l(double lcmi40l) {
		this.lcmi40l = lcmi40l;
	}

	public double getLcm20l() {
		return lcm20l;
	}

	public void setLcm20l(double lcm20l) {
		this.lcm20l = lcm20l;
	}

	public double getLcm40l() {
		return lcm40l;
	}

	public void setLcm40l(double lcm40l) {
		this.lcm40l = lcm40l;
	}

	public double getLcm45l() {
		return lcm45l;
	}

	public void setLcm45l(double lcm45l) {
		this.lcm45l = lcm45l;
	}

	public double getLcd20l() {
		return lcd20l;
	}

	public void setLcd20l(double lcd20l) {
		this.lcd20l = lcd20l;
	}

	public double getLcd40l() {
		return lcd40l;
	}

	public void setLcd40l(double lcd40l) {
		this.lcd40l = lcd40l;
	}

	public double getLcd45l() {
		return lcd45l;
	}

	public void setLcd45l(double lcd45l) {
		this.lcd45l = lcd45l;
	}

	public double getLcr20l() {
		return lcr20l;
	}

	public void setLcr20l(double lcr20l) {
		this.lcr20l = lcr20l;
	}

	public double getLcr40l() {
		return lcr40l;
	}

	public void setLcr40l(double lcr40l) {
		this.lcr40l = lcr40l;
	}

	public double getLcoog20l() {
		return lcoog20l;
	}

	public void setLcoog20l(double lcoog20l) {
		this.lcoog20l = lcoog20l;
	}

	public double getLcoog40l() {
		return lcoog40l;
	}

	public void setLcoog40l(double lcoog40l) {
		this.lcoog40l = lcoog40l;
	}

	public double getLcri20l() {
		return lcri20l;
	}

	public void setLcri20l(double lcri20l) {
		this.lcri20l = lcri20l;
	}

	public double getLcri40l() {
		return lcri40l;
	}

	public void setLcri40l(double lcri40l) {
		this.lcri40l = lcri40l;
	}

	public double getLcimco20l() {
		return lcimco20l;
	}

	public void setLcimco20l(double lcimco20l) {
		this.lcimco20l = lcimco20l;
	}

	public double getLcimco40l() {
		return lcimco40l;
	}

	public void setLcimco40l(double lcimco40l) {
		this.lcimco40l = lcimco40l;
	}

	public double getOogi20l() {
		return oogi20l;
	}

	public void setOogi20l(double oogi20l) {
		this.oogi20l = oogi20l;
	}

	public double getOogi40l() {
		return oogi40l;
	}

	public void setOogi40l(double oogi40l) {
		this.oogi40l = oogi40l;
	}

	public double getFlexi20l() {
		return flexi20l;
	}

	public void setFlexi20l(double flexi20l) {
		this.flexi20l = flexi20l;
	}

	public double getFlexi40l() {
		return flexi40l;
	}

	public void setFlexi40l(double flexi40l) {
		this.flexi40l = flexi40l;
	}

	public double getLcoogi20l() {
		return lcoogi20l;
	}

	public void setLcoogi20l(double lcoogi20l) {
		this.lcoogi20l = lcoogi20l;
	}

	public double getLcoogi40l() {
		return lcoogi40l;
	}

	public void setLcoogi40l(double lcoogi40l) {
		this.lcoogi40l = lcoogi40l;
	}

	public double getLcflexi20l() {
		return lcflexi20l;
	}

	public void setLcflexi20l(double lcflexi20l) {
		this.lcflexi20l = lcflexi20l;
	}

	public double getLcflexi40l() {
		return lcflexi40l;
	}

	public void setLcflexi40l(double lcflexi40l) {
		this.lcflexi40l = lcflexi40l;
	}

	public double getMh40d() {
		return mh40d;
	}

	public void setMh40d(double mh40d) {
		this.mh40d = mh40d;
	}

	public double getDh40d() {
		return dh40d;
	}

	public void setDh40d(double dh40d) {
		this.dh40d = dh40d;
	}

	public double getRh40d() {
		return rh40d;
	}

	public void setRh40d(double rh40d) {
		this.rh40d = rh40d;
	}

	public double getDi20d() {
		return di20d;
	}

	public void setDi20d(double di20d) {
		this.di20d = di20d;
	}

	public double getDi40d() {
		return di40d;
	}

	public void setDi40d(double di40d) {
		this.di40d = di40d;
	}

	public double getMi20d() {
		return mi20d;
	}

	public void setMi20d(double mi20d) {
		this.mi20d = mi20d;
	}

	public double getMi40d() {
		return mi40d;
	}

	public void setMi40d(double mi40d) {
		this.mi40d = mi40d;
	}

	public double getM20d() {
		return m20d;
	}

	public void setM20d(double m20d) {
		this.m20d = m20d;
	}

	public double getM40d() {
		return m40d;
	}

	public void setM40d(double m40d) {
		this.m40d = m40d;
	}

	public double getM45d() {
		return m45d;
	}

	public void setM45d(double m45d) {
		this.m45d = m45d;
	}

	public double getD20d() {
		return d20d;
	}

	public void setD20d(double d20d) {
		this.d20d = d20d;
	}

	public double getD40d() {
		return d40d;
	}

	public void setD40d(double d40d) {
		this.d40d = d40d;
	}

	public double getD45d() {
		return d45d;
	}

	public void setD45d(double d45d) {
		this.d45d = d45d;
	}

	public double getR20d() {
		return r20d;
	}

	public void setR20d(double r20d) {
		this.r20d = r20d;
	}

	public double getR40d() {
		return r40d;
	}

	public void setR40d(double r40d) {
		this.r40d = r40d;
	}

	public double getOog20d() {
		return oog20d;
	}

	public void setOog20d(double oog20d) {
		this.oog20d = oog20d;
	}

	public double getOog40d() {
		return oog40d;
	}

	public void setOog40d(double oog40d) {
		this.oog40d = oog40d;
	}

	public double getRi20d() {
		return ri20d;
	}

	public void setRi20d(double ri20d) {
		this.ri20d = ri20d;
	}

	public double getRi40d() {
		return ri40d;
	}

	public void setRi40d(double ri40d) {
		this.ri40d = ri40d;
	}

	public double getImco20d() {
		return imco20d;
	}

	public void setImco20d(double imco20d) {
		this.imco20d = imco20d;
	}

	public double getImco40d() {
		return imco40d;
	}

	public void setImco40d(double imco40d) {
		this.imco40d = imco40d;
	}

	public double getLcmh40d() {
		return lcmh40d;
	}

	public void setLcmh40d(double lcmh40d) {
		this.lcmh40d = lcmh40d;
	}

	public double getLcdh40d() {
		return lcdh40d;
	}

	public void setLcdh40d(double lcdh40d) {
		this.lcdh40d = lcdh40d;
	}

	public double getLcrh40d() {
		return lcrh40d;
	}

	public void setLcrh40d(double lcrh40d) {
		this.lcrh40d = lcrh40d;
	}

	public double getLcdi20d() {
		return lcdi20d;
	}

	public void setLcdi20d(double lcdi20d) {
		this.lcdi20d = lcdi20d;
	}

	public double getLcdi40d() {
		return lcdi40d;
	}

	public void setLcdi40d(double lcdi40d) {
		this.lcdi40d = lcdi40d;
	}

	public double getLcmi20d() {
		return lcmi20d;
	}

	public void setLcmi20d(double lcmi20d) {
		this.lcmi20d = lcmi20d;
	}

	public double getLcmi40d() {
		return lcmi40d;
	}

	public void setLcmi40d(double lcmi40d) {
		this.lcmi40d = lcmi40d;
	}

	public double getLcm20d() {
		return lcm20d;
	}

	public void setLcm20d(double lcm20d) {
		this.lcm20d = lcm20d;
	}

	public double getLcm40d() {
		return lcm40d;
	}

	public void setLcm40d(double lcm40d) {
		this.lcm40d = lcm40d;
	}

	public double getLcm45d() {
		return lcm45d;
	}

	public void setLcm45d(double lcm45d) {
		this.lcm45d = lcm45d;
	}

	public double getLcd20d() {
		return lcd20d;
	}

	public void setLcd20d(double lcd20d) {
		this.lcd20d = lcd20d;
	}

	public double getLcd40d() {
		return lcd40d;
	}

	public void setLcd40d(double lcd40d) {
		this.lcd40d = lcd40d;
	}

	public double getLcd45d() {
		return lcd45d;
	}

	public void setLcd45d(double lcd45d) {
		this.lcd45d = lcd45d;
	}

	public double getLcr20d() {
		return lcr20d;
	}

	public void setLcr20d(double lcr20d) {
		this.lcr20d = lcr20d;
	}

	public double getLcr40d() {
		return lcr40d;
	}

	public void setLcr40d(double lcr40d) {
		this.lcr40d = lcr40d;
	}

	public double getLcoog20d() {
		return lcoog20d;
	}

	public void setLcoog20d(double lcoog20d) {
		this.lcoog20d = lcoog20d;
	}

	public double getLcoog40d() {
		return lcoog40d;
	}

	public void setLcoog40d(double lcoog40d) {
		this.lcoog40d = lcoog40d;
	}

	public double getLcri20d() {
		return lcri20d;
	}

	public void setLcri20d(double lcri20d) {
		this.lcri20d = lcri20d;
	}

	public double getLcri40d() {
		return lcri40d;
	}

	public void setLcri40d(double lcri40d) {
		this.lcri40d = lcri40d;
	}

	public double getLcimco20d() {
		return lcimco20d;
	}

	public void setLcimco20d(double lcimco20d) {
		this.lcimco20d = lcimco20d;
	}

	public double getLcimco40d() {
		return lcimco40d;
	}

	public void setLcimco40d(double lcimco40d) {
		this.lcimco40d = lcimco40d;
	}

	public double getOogi20d() {
		return oogi20d;
	}

	public void setOogi20d(double oogi20d) {
		this.oogi20d = oogi20d;
	}

	public double getOogi40d() {
		return oogi40d;
	}

	public void setOogi40d(double oogi40d) {
		this.oogi40d = oogi40d;
	}

	public double getFlexi20d() {
		return flexi20d;
	}

	public void setFlexi20d(double flexi20d) {
		this.flexi20d = flexi20d;
	}

	public double getFlexi40d() {
		return flexi40d;
	}

	public void setFlexi40d(double flexi40d) {
		this.flexi40d = flexi40d;
	}

	public double getLcoogi20d() {
		return lcoogi20d;
	}

	public void setLcoogi20d(double lcoogi20d) {
		this.lcoogi20d = lcoogi20d;
	}

	public double getLcoogi40d() {
		return lcoogi40d;
	}

	public void setLcoogi40d(double lcoogi40d) {
		this.lcoogi40d = lcoogi40d;
	}

	public double getLcflexi20d() {
		return lcflexi20d;
	}

	public void setLcflexi20d(double lcflexi20d) {
		this.lcflexi20d = lcflexi20d;
	}

	public double getLcflexi40d() {
		return lcflexi40d;
	}

	public void setLcflexi40d(double lcflexi40d) {
		this.lcflexi40d = lcflexi40d;
	}
	
	private double exchangerate;
	
	public double getExchangerate() {
		return exchangerate;
	}
	public void setExchangerate(double exchangerate) {
		this.exchangerate = exchangerate;
	}

}
