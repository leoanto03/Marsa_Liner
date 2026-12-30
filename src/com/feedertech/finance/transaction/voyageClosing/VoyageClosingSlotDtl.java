package com.feedertech.finance.transaction.voyageClosing;

public class VoyageClosingSlotDtl {
	private String vessel;
	private String voyage;
	private String sector;
	private String slotId;
	private String slotName;
	private String subSlotId;
	private String subSlot;	
	private String mlo;
	private String mloName;
	private String pol;
	private String pod;
	private String polSeq;
	private String podSequence;
	private String pot;
	private String fpod;
	private String flag;
	private int m20;
	private int m40;
	private int m45;
	private int d20;
	private int d40;
	private int d45;
	private int r20;
	private int r40;
	private int OOG20;
	private int OOG40;
	private int rI20;
	private int rI40;

	private int dI20;
	private int dI40;	
	private int dI45;	
	private int mI20;
	private int mI40;	
	private int odo20;
	private int odo40;
	private int oogi20;
	private int oogi40;	
	private int im20;
	private int im40;
	private int flexi20;
	private int flexi40;
	private int oogSlotLoss;
	private int total20;
	private int total40;
	
	
	private double m20Rate;
	private double m40Rate;
	private double m45Rate;
	private double d20Rate;
	private double d40Rate;
	private double d45Rate;
	private double r20Rate;
	private double r40Rate;
	private double OOG20Rate;
	private double OOG40Rate;
	private double rI20Rate;
	private double rI40Rate;
	private double totalCost;
	private String purchasequotno;
	private double rev;
	private double rebate;
	private String stack;
	
	private String pqNo;
	
	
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
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	public String getSlotId() {
		return slotId;
	}
	public void setSlotId(String slotId) {
		this.slotId = slotId;
	}
	public String getSlotName() {
		return slotName;
	}
	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}
	public String getSubSlotId() {
		return subSlotId;
	}
	public void setSubSlotId(String subSlotId) {
		this.subSlotId = subSlotId;
	}
	public String getSubSlot() {
		return subSlot;
	}
	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}
	public String getMlo() {
		return mlo;
	}
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	public String getMloName() {
		return mloName;
	}
	public void setMloName(String mloName) {
		this.mloName = mloName;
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
	public String getPolSeq() {
		return polSeq;
	}
	public void setPolSeq(String polSeq) {
		this.polSeq = polSeq;
	}
	public String getPodSequence() {
		return podSequence;
	}
	public void setPodSequence(String podSequence) {
		this.podSequence = podSequence;
	}
	public String getPot() {
		return pot;
	}
	public void setPot(String pot) {
		this.pot = pot;
	}
	public String getFpod() {
		return fpod;
	}
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}
	public String getFlag() {
		return flag;
	}
	public void setFlag(String flag) {
		this.flag = flag;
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
	public int getOOG20() {
		return OOG20;
	}
	public void setOOG20(int oOG20) {
		OOG20 = oOG20;
	}
	public int getOOG40() {
		return OOG40;
	}
	public void setOOG40(int oOG40) {
		OOG40 = oOG40;
	}
	public int getrI20() {
		return rI20;
	}
	public void setrI20(int rI20) {
		this.rI20 = rI20;
	}
	public int getrI40() {
		return rI40;
	}
	public void setrI40(int rI40) {
		this.rI40 = rI40;
	}
	public int getdI20() {
		return dI20;
	}
	public void setdI20(int dI20) {
		this.dI20 = dI20;
	}
	public int getdI40() {
		return dI40;
	}
	public void setdI40(int dI40) {
		this.dI40 = dI40;
	}
	public int getdI45() {
		return dI45;
	}
	public void setdI45(int dI45) {
		this.dI45 = dI45;
	}
	public int getmI20() {
		return mI20;
	}
	public void setmI20(int mI20) {
		this.mI20 = mI20;
	}
	public int getmI40() {
		return mI40;
	}
	public void setmI40(int mI40) {
		this.mI40 = mI40;
	}
	public int getOdo20() {
		return odo20;
	}
	public void setOdo20(int odo20) {
		this.odo20 = odo20;
	}
	public int getOdo40() {
		return odo40;
	}
	public void setOdo40(int odo40) {
		this.odo40 = odo40;
	}
	public int getOogi20() {
		return oogi20;
	}
	public void setOogi20(int oogi20) {
		this.oogi20 = oogi20;
	}
	public int getOogi40() {
		return oogi40;
	}
	public void setOogi40(int oogi40) {
		this.oogi40 = oogi40;
	}
	public int getIm20() {
		return im20;
	}
	public void setIm20(int im20) {
		this.im20 = im20;
	}
	public int getIm40() {
		return im40;
	}
	public void setIm40(int im40) {
		this.im40 = im40;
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
	public int getOogSlotLoss() {
		return oogSlotLoss;
	}
	public void setOogSlotLoss(int oogSlotLoss) {
		this.oogSlotLoss = oogSlotLoss;
	}
	public int getTotal20() {
		return total20;
	}
	public void setTotal20(int total20) {
		this.total20 = total20;
	}
	public int getTotal40() {
		return total40;
	}
	public void setTotal40(int total40) {
		this.total40 = total40;
	}
	public double getM20Rate() {
		return m20Rate;
	}
	public void setM20Rate(double m20Rate) {
		this.m20Rate = m20Rate;
	}
	public double getM40Rate() {
		return m40Rate;
	}
	public void setM40Rate(double m40Rate) {
		this.m40Rate = m40Rate;
	}
	public double getM45Rate() {
		return m45Rate;
	}
	public void setM45Rate(double m45Rate) {
		this.m45Rate = m45Rate;
	}
	public double getD20Rate() {
		return d20Rate;
	}
	public void setD20Rate(double d20Rate) {
		this.d20Rate = d20Rate;
	}
	public double getD40Rate() {
		return d40Rate;
	}
	public void setD40Rate(double d40Rate) {
		this.d40Rate = d40Rate;
	}
	public double getD45Rate() {
		return d45Rate;
	}
	public void setD45Rate(double d45Rate) {
		this.d45Rate = d45Rate;
	}
	public double getR20Rate() {
		return r20Rate;
	}
	public void setR20Rate(double r20Rate) {
		this.r20Rate = r20Rate;
	}
	public double getR40Rate() {
		return r40Rate;
	}
	public void setR40Rate(double r40Rate) {
		this.r40Rate = r40Rate;
	}
	public double getOOG20Rate() {
		return OOG20Rate;
	}
	public void setOOG20Rate(double oOG20Rate) {
		OOG20Rate = oOG20Rate;
	}
	public double getOOG40Rate() {
		return OOG40Rate;
	}
	public void setOOG40Rate(double oOG40Rate) {
		OOG40Rate = oOG40Rate;
	}
	public double getrI20Rate() {
		return rI20Rate;
	}
	public void setrI20Rate(double rI20Rate) {
		this.rI20Rate = rI20Rate;
	}
	public double getrI40Rate() {
		return rI40Rate;
	}
	public void setrI40Rate(double rI40Rate) {
		this.rI40Rate = rI40Rate;
	}
	public double getTotalCost() {
		return totalCost;
	}
	public void setTotalCost(double totalCost) {
		this.totalCost = totalCost;
	}
	public String getPqNo() {
		return pqNo;
	}
	public void setPqNo(String pqNo) {
		this.pqNo = pqNo;
	}
	public String getPurchasequotno() {
		return purchasequotno;
	}
	public void setPurchasequotno(String purchasequotno) {
		this.purchasequotno = purchasequotno;
	}
	public double getRev() {
		return rev;
	}
	public void setRev(double rev) {
		this.rev = rev;
	}
	public double getRebate() {
		return rebate;
	}
	public void setRebate(double rebate) {
		this.rebate = rebate;
	}
	public String getStack() {
		return stack;
	}
	public void setStack(String stack) {
		this.stack = stack;
	}
 
}
