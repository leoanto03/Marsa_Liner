package com.feedertech.operations.loading.flsSlotVariance;

public class FlsSlotVarianceSlotBean {


	private String needContMap = null;
	private String blNo = null;
	private String loadingId = null;
	private String mlocode = null;
	private String cust = null;
	private String fpod = null;	
	private String slot = null;	
	private String subSlot = null;	
	private int sNo;
	
	private String Stack;
	
	private int ld20;
	private int ld40;
	private int ldi20;
	private int ldi40;
	private int lmi20;
	private int lmi40;
	private int lri20;
	private int lri40;
	private int lim5120;
	private int lim5140;
	private int lflexi20;
	private int lflexi40;
	private int lr20;
	private int lr40;
	private int lo20;
	private int lo40;
	private int lm20;
	private int lm40;
	private int lt20;
	private int lt40;
	private int ltotal;
	private double lweight;
	

	private int sd20;
	private int sd40;
	private int sdi20;
	private int sdi40;
	private int smi20;
	private int smi40;	
	private int sri20;
	private int sri40;
	private int sim5120;
	private int sim5140;
	private int sflexi20;
	private int sflexi40;
	private int sr20;
	private int sr40;
	private int so20;
	private int so40;
	private int sm20;
	private int sm40;
	private int st20;
	private int st40;
	private int stotal;
	private double sweight;
	

	private int vd20;
	private int vd40;
	private int vdi20;
	private int vdi40;
	private int vmi20;
	private int vmi40;	
	private int vri20;
	private int vri40;
	private int vim5120;
	private int vim5140;
	private int vflexi20;
	private int vflexi40;
	private int vr20;
	private int vr40;
	private int vo20;
	private int vo40;
	private int vm20;
	private int vm40;
	private int vt20;
	private int vt40;
	private int vtotal;
	private double vweight;
	
	
	private String pol;
	private String pod;
	private String polSeq;
	private String slotid;
	private String slotName;
	
	private boolean oldLoading;
	private String approved_date;
	private String voyage;
	private String customer;
	private String empId;
	private String empName;
	public String getCustomer() {
		return customer;
	}

	public String getEmpId() {
		return empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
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

	public String getSlotid() {
		return slotid;
	}

	public void setSlotid(String slotid) {
		this.slotid = slotid;
	}

	public String getSlotName() {
		return slotName;
	}

	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}

	public String getMlocode() {
		return mlocode;
	}

	public void setMlocode(String mlocode) {
		this.mlocode = mlocode;
	}


	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public int getLd20() {
		return ld20;
	}

	public void setLd20(int ld20) {
		this.ld20 = ld20;
	}

	public int getLd40() {
		return ld40;
	}

	public void setLd40(int ld40) {
		this.ld40 = ld40;
	}

	public int getLdi20() {
		return ldi20;
	}

	public void setLdi20(int ldi20) {
		this.ldi20 = ldi20;
	}

	public int getLdi40() {
		return ldi40;
	}

	public void setLdi40(int ldi40) {
		this.ldi40 = ldi40;
	}

	public int getLri20() {
		return lri20;
	}

	public void setLri20(int lri20) {
		this.lri20 = lri20;
	}

	public int getLri40() {
		return lri40;
	}

	public void setLri40(int lri40) {
		this.lri40 = lri40;
	}

	public int getLr20() {
		return lr20;
	}

	public void setLr20(int lr20) {
		this.lr20 = lr20;
	}

	public int getLr40() {
		return lr40;
	}

	public void setLr40(int lr40) {
		this.lr40 = lr40;
	}

	public int getLo20() {
		return lo20;
	}

	public void setLo20(int lo20) {
		this.lo20 = lo20;
	}

	public int getLo40() {
		return lo40;
	}

	public void setLo40(int lo40) {
		this.lo40 = lo40;
	}

	public int getLm20() {
		return lm20;
	}

	public void setLm20(int lm20) {
		this.lm20 = lm20;
	}

	public int getLm40() {
		return lm40;
	}

	public void setLm40(int lm40) {
		this.lm40 = lm40;
	}

	public int getLt20() {
		return lt20;
	}

	public void setLt20(int lt20) {
		this.lt20 = lt20;
	}

	public int getLt40() {
		return lt40;
	}

	public void setLt40(int lt40) {
		this.lt40 = lt40;
	}

	public int getLtotal() {
		return ltotal;
	}

	public void setLtotal(int ltotal) {
		this.ltotal = ltotal;
	}

	public int getSd20() {
		return sd20;
	}

	public void setSd20(int sd20) {
		this.sd20 = sd20;
	}

	public int getSd40() {
		return sd40;
	}

	public void setSd40(int sd40) {
		this.sd40 = sd40;
	}

	public int getSdi20() {
		return sdi20;
	}

	public void setSdi20(int sdi20) {
		this.sdi20 = sdi20;
	}

	public int getSdi40() {
		return sdi40;
	}

	public void setSdi40(int sdi40) {
		this.sdi40 = sdi40;
	}

	public int getSri20() {
		return sri20;
	}

	public void setSri20(int sri20) {
		this.sri20 = sri20;
	}

	public int getSri40() {
		return sri40;
	}

	public void setSri40(int sri40) {
		this.sri40 = sri40;
	}

	public int getSr20() {
		return sr20;
	}

	public void setSr20(int sr20) {
		this.sr20 = sr20;
	}

	public int getSr40() {
		return sr40;
	}

	public void setSr40(int sr40) {
		this.sr40 = sr40;
	}

	public int getSo20() {
		return so20;
	}

	public void setSo20(int so20) {
		this.so20 = so20;
	}

	public int getSo40() {
		return so40;
	}

	public void setSo40(int so40) {
		this.so40 = so40;
	}

	public int getSm20() {
		return sm20;
	}

	public void setSm20(int sm20) {
		this.sm20 = sm20;
	}

	public int getSm40() {
		return sm40;
	}

	public void setSm40(int sm40) {
		this.sm40 = sm40;
	}

	public int getSt20() {
		return st20;
	}

	public void setSt20(int st20) {
		this.st20 = st20;
	}

	public int getSt40() {
		return st40;
	}

	public void setSt40(int st40) {
		this.st40 = st40;
	}

	public int getStotal() {
		return stotal;
	}

	public void setStotal(int stotal) {
		this.stotal = stotal;
	}

	public int getVd20() {
		return vd20;
	}

	public void setVd20(int vd20) {
		this.vd20 = vd20;
	}

	public int getVd40() {
		return vd40;
	}

	public void setVd40(int vd40) {
		this.vd40 = vd40;
	}

	public int getVdi20() {
		return vdi20;
	}

	public void setVdi20(int vdi20) {
		this.vdi20 = vdi20;
	}

	public int getVdi40() {
		return vdi40;
	}

	public void setVdi40(int vdi40) {
		this.vdi40 = vdi40;
	}

	public int getVri20() {
		return vri20;
	}

	public void setVri20(int vri20) {
		this.vri20 = vri20;
	}

	public int getVri40() {
		return vri40;
	}

	public void setVri40(int vri40) {
		this.vri40 = vri40;
	}

	public int getVr20() {
		return vr20;
	}

	public void setVr20(int vr20) {
		this.vr20 = vr20;
	}

	public int getVr40() {
		return vr40;
	}

	public void setVr40(int vr40) {
		this.vr40 = vr40;
	}

	public int getVo20() {
		return vo20;
	}

	public void setVo20(int vo20) {
		this.vo20 = vo20;
	}

	public int getVo40() {
		return vo40;
	}

	public void setVo40(int vo40) {
		this.vo40 = vo40;
	}

	public int getVm20() {
		return vm20;
	}

	public void setVm20(int vm20) {
		this.vm20 = vm20;
	}

	public int getVm40() {
		return vm40;
	}

	public void setVm40(int vm40) {
		this.vm40 = vm40;
	}

	public int getVt20() {
		return vt20;
	}

	public void setVt20(int vt20) {
		this.vt20 = vt20;
	}

	public int getVt40() {
		return vt40;
	}

	public void setVt40(int vt40) {
		this.vt40 = vt40;
	}

	public int getVtotal() {
		return vtotal;
	}

	public void setVtotal(int vtotal) {
		this.vtotal = vtotal;
	}

	public String getCust() {
		return cust;
	}

	public void setCust(String cust) {
		this.cust = cust;
	}

	public int getsNo() {
		return sNo;
	}

	public void setsNo(int sNo) {
		this.sNo = sNo;
	}

	public int getLim5120() {
		return lim5120;
	}

	public void setLim5120(int lim5120) {
		this.lim5120 = lim5120;
	}

	public int getLim5140() {
		return lim5140;
	}

	public void setLim5140(int lim5140) {
		this.lim5140 = lim5140;
	}

	public int getLflexi20() {
		return lflexi20;
	}

	public void setLflexi20(int lflexi20) {
		this.lflexi20 = lflexi20;
	}

	public int getLflexi40() {
		return lflexi40;
	}

	public void setLflexi40(int lflexi40) {
		this.lflexi40 = lflexi40;
	}

	public int getSim5120() {
		return sim5120;
	}

	public void setSim5120(int sim5120) {
		this.sim5120 = sim5120;
	}

	public int getSim5140() {
		return sim5140;
	}

	public void setSim5140(int sim5140) {
		this.sim5140 = sim5140;
	}

	public int getSflexi20() {
		return sflexi20;
	}

	public void setSflexi20(int sflexi20) {
		this.sflexi20 = sflexi20;
	}

	public int getSflexi40() {
		return sflexi40;
	}

	public void setSflexi40(int sflexi40) {
		this.sflexi40 = sflexi40;
	}

	public int getVim5120() {
		return vim5120;
	}

	public void setVim5120(int vim5120) {
		this.vim5120 = vim5120;
	}

	public int getVim5140() {
		return vim5140;
	}

	public void setVim5140(int vim5140) {
		this.vim5140 = vim5140;
	}

	public int getVflexi20() {
		return vflexi20;
	}

	public void setVflexi20(int vflexi20) {
		this.vflexi20 = vflexi20;
	}

	public int getVflexi40() {
		return vflexi40;
	}

	public void setVflexi40(int vflexi40) {
		this.vflexi40 = vflexi40;
	}

	public String getLoadingId() {
		return loadingId;
	}

	public void setLoadingId(String loadingId) {
		this.loadingId = loadingId;
	}

	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	public String getNeedContMap() {
		return needContMap;
	}

	public void setNeedContMap(String needContMap) {
		this.needContMap = needContMap;
	}

	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

	public int getLmi20() {
		return lmi20;
	}

	public void setLmi20(int lmi20) {
		this.lmi20 = lmi20;
	}

	public int getLmi40() {
		return lmi40;
	}

	public void setLmi40(int lmi40) {
		this.lmi40 = lmi40;
	}

	public int getSmi20() {
		return smi20;
	}

	public void setSmi20(int smi20) {
		this.smi20 = smi20;
	}

	public int getSmi40() {
		return smi40;
	}

	public void setSmi40(int smi40) {
		this.smi40 = smi40;
	}

	public int getVmi20() {
		return vmi20;
	}

	public void setVmi20(int vmi20) {
		this.vmi20 = vmi20;
	}

	public int getVmi40() {
		return vmi40;
	}

	public void setVmi40(int vmi40) {
		this.vmi40 = vmi40;
	}

	public double getLweight() {
		return lweight;
	}

	public void setLweight(double lweight) {
		this.lweight = lweight;
	}

	public double getSweight() {
		return sweight;
	}

	public void setSweight(double sweight) {
		this.sweight = sweight;
	}

	public double getVweight() {
		return vweight;
	}

	public void setVweight(double vweight) {
		this.vweight = vweight;
	}

	public String getApproved_date() {
		return approved_date;
	}

	public void setApproved_date(String approved_date) {
		this.approved_date = approved_date;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public boolean isOldLoading() {
		return oldLoading;
	}

	public void setOldLoading(boolean oldLoading) {
		this.oldLoading = oldLoading;
	}

	public String getStack() {
		return Stack;
	}

	public void setStack(String stack) {
		Stack = stack;
	}


	
	
	

}
