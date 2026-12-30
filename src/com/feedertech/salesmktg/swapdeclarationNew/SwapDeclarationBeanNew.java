package com.feedertech.salesmktg.swapdeclarationNew;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.salesmktg.swapmaster.SwapMasterBean;

public class SwapDeclarationBeanNew {
	
	private String swapId;
	private String swapDec;
	private String swapType;
	private String swapDecId;
	private String partners;
	private String cycles;
	private double gfsteus;
	private double nongfsteus;
	private double gfsswapValue;
	private double nongfsswapValue;
	private String gfssector;
	private String nongfssector;
	private String gfsvoyage;
	private String nongfsvoyage;
	private String gfsallocation;
	private String nongfsallocation;
	private String gfsPartners;
	private String nongfsPartners;
	private double gfsproformaCost;
	private double gfsactualCost;
	private double nongfsproformaCost;
	private double nongfsactualCost;
	private double gfsTotTeus;
	private double nongfsTotTeus;
	private double gfsTotSwap;
	private double nongfsTotSwap;
	private double totDiff;
	private ArrayList swapDeclarList;
	private ArrayList charges;
	private ArrayList chargesDetails;
	private ArrayList chargesDetailsNew;
	private ArrayList handson;
	private ArrayList handsonswap;
	private boolean showAdd;
	private String gfsCycleFrom;
	private List<SelectivityBean> cycleList;
	private String gfscomments;
	private String nongfscomments;
	private double gfsamount;
	private double nongfsamount;
	private String gfsPol;
	private String gfsPod;
	private String nongfsPol;
	private String nongfsPod;
	private ArrayList gfscharges;
	private ArrayList partnerscharges;
	private String decGfsPartner;
	private String decNonGfsPartner;
	private ArrayList voyageDetails;
	private ArrayList voyageDetailsNew;
	private boolean voyageClose;
	private List<SwapMasterBean> allocationDet;
	private String refCode;
	private double gfsTotComp;
	private double nongfsTotComp;
	private String gfsVessel;
	private String nongfsVessel;
	private double teustotgfs;
	private String jvCycle;
	private String jvDate;
	
	private double gfsProformaTot;
	private double gfsActualTot;
	private double gfsswapValueTot;
	private double nongfsswapValueTot;
	
	private boolean amtDiffFlag;
	private boolean compamt;
	private double oldgfsswapValue;
	
	private boolean buttonFlag;
	private int rowInd;
	private String gfsjv;
	private String nongfsjv;
	private boolean newCycle;
	
	
	
	
	public boolean isNewCycle() {
		return newCycle;
	}
	public void setNewCycle(boolean newCycle) {
		this.newCycle = newCycle;
	}
	public String getGfsjv() {
		return gfsjv;
	}
	public void setGfsjv(String gfsjv) {
		this.gfsjv = gfsjv;
	}
	public String getNongfsjv() {
		return nongfsjv;
	}
	public void setNongfsjv(String nongfsjv) {
		this.nongfsjv = nongfsjv;
	}
	public int getRowInd() {
		return rowInd;
	}
	public void setRowInd(int rowInd) {
		this.rowInd = rowInd;
	}
	public boolean isButtonFlag() {
		return buttonFlag;
	}
	public void setButtonFlag(boolean buttonFlag) {
		this.buttonFlag = buttonFlag;
	}
	public double getOldgfsswapValue() {
		return oldgfsswapValue;
	}
	public void setOldgfsswapValue(double oldgfsswapValue) {
		this.oldgfsswapValue = oldgfsswapValue;
	}
	public boolean isCompamt() {
		return compamt;
	}
	public void setCompamt(boolean compamt) {
		this.compamt = compamt;
	}
	public String getJvDate() {
		return jvDate;
	}
	public void setJvDate(String jvDate) {
		this.jvDate = jvDate;
	}
	public boolean isAmtDiffFlag() {
		return amtDiffFlag;
	}
	public void setAmtDiffFlag(boolean amtDiffFlag) {
		this.amtDiffFlag = amtDiffFlag;
	}
	public double getGfsProformaTot() {
		return gfsProformaTot;
	}
	public void setGfsProformaTot(double gfsProformaTot) {
		this.gfsProformaTot = gfsProformaTot;
	}
	public double getGfsActualTot() {
		return gfsActualTot;
	}
	public void setGfsActualTot(double gfsActualTot) {
		this.gfsActualTot = gfsActualTot;
	}
	public double getGfsswapValueTot() {
		return gfsswapValueTot;
	}
	public void setGfsswapValueTot(double gfsswapValueTot) {
		this.gfsswapValueTot = gfsswapValueTot;
	}
	public double getNongfsswapValueTot() {
		return nongfsswapValueTot;
	}
	public void setNongfsswapValueTot(double nongfsswapValueTot) {
		this.nongfsswapValueTot = nongfsswapValueTot;
	}
	public String getJvCycle() {
		return jvCycle;
	}
	public void setJvCycle(String jvCycle) {
		this.jvCycle = jvCycle;
	}
	public double getTeustotgfs() {
		return teustotgfs;
	}
	public void setTeustotgfs(double teustotgfs) {
		this.teustotgfs = teustotgfs;
	}
	public String getGfsVessel() {
		return gfsVessel;
	}
	public void setGfsVessel(String gfsVessel) {
		this.gfsVessel = gfsVessel;
	}
	public String getNongfsVessel() {
		return nongfsVessel;
	}
	public void setNongfsVessel(String nongfsVessel) {
		this.nongfsVessel = nongfsVessel;
	}
	public double getGfsTotComp() {
		return gfsTotComp;
	}
	public void setGfsTotComp(double gfsTotComp) {
		this.gfsTotComp = gfsTotComp;
	}
	public double getNongfsTotComp() {
		return nongfsTotComp;
	}
	public void setNongfsTotComp(double nongfsTotComp) {
		this.nongfsTotComp = nongfsTotComp;
	}
	public String getRefCode() {
		return refCode;
	}
	public void setRefCode(String refCode) {
		this.refCode = refCode;
	}
	public List<SwapMasterBean> getAllocationDet() {
		return allocationDet;
	}
	public void setAllocationDet(List<SwapMasterBean> allocationDet) {
		this.allocationDet = allocationDet;
	}
	public boolean isVoyageClose() {
		return voyageClose;
	}
	public void setVoyageClose(boolean voyageClose) {
		this.voyageClose = voyageClose;
	}
	public ArrayList getVoyageDetails() {
		return voyageDetails;
	}
	public void setVoyageDetails(ArrayList voyageDetails) {
		this.voyageDetails = voyageDetails;
	}
	public ArrayList getVoyageDetailsNew() {
		return voyageDetailsNew;
	}
	public void setVoyageDetailsNew(ArrayList voyageDetailsNew) {
		this.voyageDetailsNew = voyageDetailsNew;
	}
	public String getDecGfsPartner() {
		return decGfsPartner;
	}
	public void setDecGfsPartner(String decGfsPartner) {
		this.decGfsPartner = decGfsPartner;
	}
	public String getDecNonGfsPartner() {
		return decNonGfsPartner;
	}
	public void setDecNonGfsPartner(String decNonGfsPartner) {
		this.decNonGfsPartner = decNonGfsPartner;
	}
	public ArrayList getGfscharges() {
		return gfscharges;
	}
	public void setGfscharges(ArrayList gfscharges) {
		this.gfscharges = gfscharges;
	}
	public ArrayList getPartnerscharges() {
		return partnerscharges;
	}
	public void setPartnerscharges(ArrayList partnerscharges) {
		this.partnerscharges = partnerscharges;
	}
	public double getNongfsproformaCost() {
		return nongfsproformaCost;
	}
	public void setNongfsproformaCost(double nongfsproformaCost) {
		this.nongfsproformaCost = nongfsproformaCost;
	}
	public double getNongfsactualCost() {
		return nongfsactualCost;
	}
	public void setNongfsactualCost(double nongfsactualCost) {
		this.nongfsactualCost = nongfsactualCost;
	}
	public String getGfsPol() {
		return gfsPol;
	}
	public void setGfsPol(String gfsPol) {
		this.gfsPol = gfsPol;
	}
	public String getGfsPod() {
		return gfsPod;
	}
	public void setGfsPod(String gfsPod) {
		this.gfsPod = gfsPod;
	}
	public String getNongfsPol() {
		return nongfsPol;
	}
	public void setNongfsPol(String nongfsPol) {
		this.nongfsPol = nongfsPol;
	}
	public String getNongfsPod() {
		return nongfsPod;
	}
	public void setNongfsPod(String nongfsPod) {
		this.nongfsPod = nongfsPod;
	}
	public String getGfscomments() {
		return gfscomments;
	}
	public void setGfscomments(String gfscomments) {
		this.gfscomments = gfscomments;
	}
	public String getNongfscomments() {
		return nongfscomments;
	}
	public void setNongfscomments(String nongfscomments) {
		this.nongfscomments = nongfscomments;
	}
	public double getGfsamount() {
		return gfsamount;
	}
	public void setGfsamount(double gfsamount) {
		this.gfsamount = gfsamount;
	}
	public double getNongfsamount() {
		return nongfsamount;
	}
	public void setNongfsamount(double nongfsamount) {
		this.nongfsamount = nongfsamount;
	}
	public ArrayList getHandson() {
		return handson;
	}
	public void setHandson(ArrayList handson) {
		this.handson = handson;
	}
	public ArrayList getHandsonswap() {
		return handsonswap;
	}
	public void setHandsonswap(ArrayList handsonswap) {
		this.handsonswap = handsonswap;
	}
	public List<SelectivityBean> getCycleList() {
		return cycleList;
	}
	public void setCycleList(List<SelectivityBean> cycleList) {
		this.cycleList = cycleList;
	}
	public String getGfsCycleFrom() {
		return gfsCycleFrom;
	}
	public void setGfsCycleFrom(String gfsCycleFrom) {
		this.gfsCycleFrom = gfsCycleFrom;
	}
	public boolean isShowAdd() {
		return showAdd;
	}
	public void setShowAdd(boolean showAdd) {
		this.showAdd = showAdd;
	}
	public String getSwapId() {
		return swapId;
	}
	public void setSwapId(String swapId) {
		this.swapId = swapId;
	}
	public double getGfsTotTeus() {
		return gfsTotTeus;
	}
	public void setGfsTotTeus(double gfsTotTeus) {
		this.gfsTotTeus = gfsTotTeus;
	}
	public double getNongfsTotTeus() {
		return nongfsTotTeus;
	}
	public void setNongfsTotTeus(double nongfsTotTeus) {
		this.nongfsTotTeus = nongfsTotTeus;
	}
	public double getGfsTotSwap() {
		return gfsTotSwap;
	}
	public void setGfsTotSwap(double gfsTotSwap) {
		this.gfsTotSwap = gfsTotSwap;
	}
	public double getNongfsTotSwap() {
		return nongfsTotSwap;
	}
	public void setNongfsTotSwap(double nongfsTotSwap) {
		this.nongfsTotSwap = nongfsTotSwap;
	}
	public double getTotDiff() {
		return totDiff;
	}
	public void setTotDiff(double totDiff) {
		this.totDiff = totDiff;
	}
	public String getSwapDec() {
		return swapDec;
	}
	public void setSwapDec(String swapDec) {
		this.swapDec = swapDec;
	}
	public String getSwapType() {
		return swapType;
	}
	public void setSwapType(String swapType) {
		this.swapType = swapType;
	}
	public String getSwapDecId() {
		return swapDecId;
	}
	public void setSwapDecId(String swapDecId) {
		this.swapDecId = swapDecId;
	}
	public String getPartners() {
		return partners;
	}
	public void setPartners(String partners) {
		this.partners = partners;
	}
	public String getCycles() {
		return cycles;
	}
	public void setCycles(String cycles) {
		this.cycles = cycles;
	}
	public double getGfsteus() {
		return gfsteus;
	}
	public void setGfsteus(double gfsteus) {
		this.gfsteus = gfsteus;
	}
	public double getNongfsteus() {
		return nongfsteus;
	}
	public void setNongfsteus(double nongfsteus) {
		this.nongfsteus = nongfsteus;
	}
	public double getGfsswapValue() {
		return gfsswapValue;
	}
	public void setGfsswapValue(double gfsswapValue) {
		this.gfsswapValue = gfsswapValue;
	}
	public double getNongfsswapValue() {
		return nongfsswapValue;
	}
	public void setNongfsswapValue(double nongfsswapValue) {
		this.nongfsswapValue = nongfsswapValue;
	}
	public String getGfssector() {
		return gfssector;
	}
	public void setGfssector(String gfssector) {
		this.gfssector = gfssector;
	}
	public String getNongfssector() {
		return nongfssector;
	}
	public void setNongfssector(String nongfssector) {
		this.nongfssector = nongfssector;
	}
	public String getGfsvoyage() {
		return gfsvoyage;
	}
	public void setGfsvoyage(String gfsvoyage) {
		this.gfsvoyage = gfsvoyage;
	}
	public String getNongfsvoyage() {
		return nongfsvoyage;
	}
	public void setNongfsvoyage(String nongfsvoyage) {
		this.nongfsvoyage = nongfsvoyage;
	}
	public String getGfsallocation() {
		return gfsallocation;
	}
	public void setGfsallocation(String gfsallocation) {
		this.gfsallocation = gfsallocation;
	}
	public String getNongfsallocation() {
		return nongfsallocation;
	}
	public void setNongfsallocation(String nongfsallocation) {
		this.nongfsallocation = nongfsallocation;
	}
	public String getGfsPartners() {
		return gfsPartners;
	}
	public void setGfsPartners(String gfsPartners) {
		this.gfsPartners = gfsPartners;
	}
	public String getNongfsPartners() {
		return nongfsPartners;
	}
	public void setNongfsPartners(String nongfsPartners) {
		this.nongfsPartners = nongfsPartners;
	}
	public double getGfsproformaCost() {
		return gfsproformaCost;
	}
	public void setGfsproformaCost(double gfsproformaCost) {
		this.gfsproformaCost = gfsproformaCost;
	}
	public double getGfsactualCost() {
		return gfsactualCost;
	}
	public void setGfsactualCost(double gfsactualCost) {
		this.gfsactualCost = gfsactualCost;
	}
	public ArrayList getSwapDeclarList() {
		return swapDeclarList;
	}
	public void setSwapDeclarList(ArrayList swapDeclarList) {
		this.swapDeclarList = swapDeclarList;
	}
	public ArrayList getCharges() {
		return charges;
	}
	public void setCharges(ArrayList charges) {
		this.charges = charges;
	}
	public ArrayList getChargesDetails() {
		return chargesDetails;
	}
	public void setChargesDetails(ArrayList chargesDetails) {
		this.chargesDetails = chargesDetails;
	}
	public ArrayList getChargesDetailsNew() {
		return chargesDetailsNew;
	}
	public void setChargesDetailsNew(ArrayList chargesDetailsNew) {
		this.chargesDetailsNew = chargesDetailsNew;
	}
	
}
