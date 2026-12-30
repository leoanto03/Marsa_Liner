package com.feedertech.salesmktg.swapmaster;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public class SwapMasterBean {
	
    private String swapDec;
	private String sector;
	private String swapType;
	private String pol;
	private String pod;
	private String SwapId;
	private String partners;
	private String gfssector;
	private String gfsallocation;
	private String gfsPartners;
	private BigInteger gfsteus;
	private double gfston;
	private double gfsperTeu;
	private String gfspol;
	private String gfspod;
	private double gfscon45;
	private String nongfssector;
	private String nongfsallocation;
	private String nongfsPartners;
	private BigInteger nongfsteus;
	private double nongfston;
	private double nongfsperTeu;
	private String nongfspol;
	private String nongfspod;
	private double nongfscon45;
	private ArrayList swapMasterList;
	private ArrayList gfscharges;
	private ArrayList partnerscharges;
	private ArrayList charges;
	private ArrayList chargesDetails;
	private ArrayList chargesDetailsNew;
	private List<SelectivityBean> partnersList;
	private ArrayList vesselDet;
	private ArrayList vesselDetNew;
	private ArrayList polPodList;
	private ArrayList polPodListNew;
	private String gfsVessel;
	private double gfsVesselCap;
	private String nongfsVessel;
	private double nongfsVesselCap;
	private String decGfsPartner;
	private String decNonGfsPartner;
	private ArrayList voyageDetails;
	private ArrayList voyageDetailsNew;
	private String gfsvoyage;
	private String nongfsvoyage;
	private double gfsproformaCost;
	private double gfsactualCost;
	private double nongfsproformaCost;
	private double nongfsactualCost;
	private double gfsswapValue;
	private double nongfsswapValue;
	private String gfscomments;
	private String nongfscomments;
	private double gfsamount;
	private double nongfsamount;
	private String cycles;
	private String gfsCycleFrom;
	private String voyage;
	private int vesselCap;
	private int allocteus;
	private List<SelectivityBean> gfsvesselList;
	private List<SelectivityBean> vesselList;
	private String cycleFrom;
	private String cycleTo;
	
	private double gfsProformaTot;
	private double gfsActualTot;
	private double gfsswapValueTot;
	private double nongfsswapValueTot;
	private String gfscustPay;
	private String nongfscustPay;
	private double oldgfsswapValue;
	private boolean buttonFlag;
	private boolean voyageClose;
	private String gfsjv;
	private String nongfsjv;
	private boolean amtDiffFlag;
	private boolean jvAmtDiff;
	

	
	
	public boolean isJvAmtDiff() {
		return jvAmtDiff;
	}
	public void setJvAmtDiff(boolean jvAmtDiff) {
		this.jvAmtDiff = jvAmtDiff;
	}
	public boolean isAmtDiffFlag() {
		return amtDiffFlag;
	}
	public void setAmtDiffFlag(boolean amtDiffFlag) {
		this.amtDiffFlag = amtDiffFlag;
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
	public boolean isButtonFlag() {
		return buttonFlag;
	}
	public void setButtonFlag(boolean buttonFlag) {
		this.buttonFlag = buttonFlag;
	}
	public boolean isVoyageClose() {
		return voyageClose;
	}
	public void setVoyageClose(boolean voyageClose) {
		this.voyageClose = voyageClose;
	}
	public double getOldgfsswapValue() {
		return oldgfsswapValue;
	}
	public void setOldgfsswapValue(double oldgfsswapValue) {
		this.oldgfsswapValue = oldgfsswapValue;
	}
	public String getGfscustPay() {
		return gfscustPay;
	}
	public void setGfscustPay(String gfscustPay) {
		this.gfscustPay = gfscustPay;
	}
	public String getNongfscustPay() {
		return nongfscustPay;
	}
	public void setNongfscustPay(String nongfscustPay) {
		this.nongfscustPay = nongfscustPay;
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
	public String getCycleFrom() {
		return cycleFrom;
	}
	public void setCycleFrom(String cycleFrom) {
		this.cycleFrom = cycleFrom;
	}
	public String getCycleTo() {
		return cycleTo;
	}
	public void setCycleTo(String cycleTo) {
		this.cycleTo = cycleTo;
	}
	public List<SelectivityBean> getGfsvesselList() {
		return gfsvesselList;
	}
	public void setGfsvesselList(List<SelectivityBean> gfsvesselList) {
		this.gfsvesselList = gfsvesselList;
	}
	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}
	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public int getVesselCap() {
		return vesselCap;
	}
	public void setVesselCap(int vesselCap) {
		this.vesselCap = vesselCap;
	}
	public int getAllocteus() {
		return allocteus;
	}
	public void setAllocteus(int allocteus) {
		this.allocteus = allocteus;
	}
	public String getGfsCycleFrom() {
		return gfsCycleFrom;
	}
	public void setGfsCycleFrom(String gfsCycleFrom) {
		this.gfsCycleFrom = gfsCycleFrom;
	}
	public String getCycles() {
		return cycles;
	}
	public void setCycles(String cycles) {
		this.cycles = cycles;
	}
	public ArrayList getPolPodList() {
		return polPodList;
	}
	public void setPolPodList(ArrayList polPodList) {
		this.polPodList = polPodList;
	}
	public ArrayList getPolPodListNew() {
		return polPodListNew;
	}
	public void setPolPodListNew(ArrayList polPodListNew) {
		this.polPodListNew = polPodListNew;
	}
	public ArrayList getSwapMasterList() {
		return swapMasterList;
	}
	public void setSwapMasterList(ArrayList swapMasterList) {
		this.swapMasterList = swapMasterList;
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
	public double getGfsVesselCap() {
		return gfsVesselCap;
	}
	public void setGfsVesselCap(double gfsVesselCap) {
		this.gfsVesselCap = gfsVesselCap;
	}
	public double getNongfsVesselCap() {
		return nongfsVesselCap;
	}
	public void setNongfsVesselCap(double nongfsVesselCap) {
		this.nongfsVesselCap = nongfsVesselCap;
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
	public ArrayList getVesselDet() {
		return vesselDet;
	}
	public void setVesselDet(ArrayList vesselDet) {
		this.vesselDet = vesselDet;
	}
	public ArrayList getVesselDetNew() {
		return vesselDetNew;
	}
	public void setVesselDetNew(ArrayList vesselDetNew) {
		this.vesselDetNew = vesselDetNew;
	}
	public List<SelectivityBean> getPartnersList() {
		return partnersList;
	}
	public void setPartnersList(List<SelectivityBean> partnersList) {
		this.partnersList = partnersList;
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
	public double getGfscon45() {
		return gfscon45;
	}
	public void setGfscon45(double gfscon45) {
		this.gfscon45 = gfscon45;
	}
	public double getNongfscon45() {
		return nongfscon45;
	}
	public void setNongfscon45(double nongfscon45) {
		this.nongfscon45 = nongfscon45;
	}
	public ArrayList getChargesDetailsNew() {
		return chargesDetailsNew;
	}
	public void setChargesDetailsNew(ArrayList chargesDetailsNew) {
		this.chargesDetailsNew = chargesDetailsNew;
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
	public String getSwapDec() {
		return swapDec;
	}
	public void setSwapDec(String swapDec) {
		this.swapDec = swapDec;
	}
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	public String getSwapType() {
		return swapType;
	}
	public void setSwapType(String swapType) {
		this.swapType = swapType;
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
	public String getSwapId() {
		return SwapId;
	}
	public void setSwapId(String swapId) {
		SwapId = swapId;
	}
	public String getPartners() {
		return partners;
	}
	public void setPartners(String partners) {
		this.partners = partners;
	}
	public String getGfssector() {
		return gfssector;
	}
	public void setGfssector(String gfssector) {
		this.gfssector = gfssector;
	}
	public String getGfsallocation() {
		return gfsallocation;
	}
	public void setGfsallocation(String gfsallocation) {
		this.gfsallocation = gfsallocation;
	}
	public String getGfsPartners() {
		return gfsPartners;
	}
	public void setGfsPartners(String gfsPartners) {
		this.gfsPartners = gfsPartners;
	}
	public BigInteger getGfsteus() {
		return gfsteus;
	}
	public void setGfsteus(BigInteger gfsteus) {
		this.gfsteus = gfsteus;
	}
	public double getGfston() {
		return gfston;
	}
	public void setGfston(double gfston) {
		this.gfston = gfston;
	}
	public double getGfsperTeu() {
		return gfsperTeu;
	}
	public void setGfsperTeu(double gfsperTeu) {
		this.gfsperTeu = gfsperTeu;
	}
	public String getGfspol() {
		return gfspol;
	}
	public void setGfspol(String gfspol) {
		this.gfspol = gfspol;
	}
	public String getGfspod() {
		return gfspod;
	}
	public void setGfspod(String gfspod) {
		this.gfspod = gfspod;
	}
	public String getNongfssector() {
		return nongfssector;
	}
	public void setNongfssector(String nongfssector) {
		this.nongfssector = nongfssector;
	}
	public String getNongfsallocation() {
		return nongfsallocation;
	}
	public void setNongfsallocation(String nongfsallocation) {
		this.nongfsallocation = nongfsallocation;
	}
	public String getNongfsPartners() {
		return nongfsPartners;
	}
	public void setNongfsPartners(String nongfsPartners) {
		this.nongfsPartners = nongfsPartners;
	}
	public BigInteger getNongfsteus() {
		return nongfsteus;
	}
	public void setNongfsteus(BigInteger nongfsteus) {
		this.nongfsteus = nongfsteus;
	}
	public double getNongfston() {
		return nongfston;
	}
	public void setNongfston(double nongfston) {
		this.nongfston = nongfston;
	}
	public double getNongfsperTeu() {
		return nongfsperTeu;
	}
	public void setNongfsperTeu(double nongfsperTeu) {
		this.nongfsperTeu = nongfsperTeu;
	}
	public String getNongfspol() {
		return nongfspol;
	}
	public void setNongfspol(String nongfspol) {
		this.nongfspol = nongfspol;
	}
	public String getNongfspod() {
		return nongfspod;
	}
	public void setNongfspod(String nongfspod) {
		this.nongfspod = nongfspod;
	}
	
	
	
	

}
