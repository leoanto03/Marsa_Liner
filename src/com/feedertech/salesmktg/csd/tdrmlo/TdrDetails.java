package com.feedertech.salesmktg.csd.tdrmlo;

public class TdrDetails {

	private String mloShortName;
	private String voyage;
	private String vessel;
	private String mlo;
	private String pol;
	private String pod;
	private String fpod;
	private String email;
	private String remarks;
	private boolean check;
	private boolean check1;
	private boolean active;
	private String book_dtl_id;
	private String book_req_dt;
	private String loadingid;
	private String slot;
	private String subSlot;
	private String blno;
	private String rotationNo;
	private String nextVoyage;

	public String getRotationNo() {
		return rotationNo;
	}

	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}

	public String getNextVoyage() {
		return nextVoyage;
	}

	public void setNextVoyage(String nextVoyage) {
		this.nextVoyage = nextVoyage;
	}

	private String mloFullName;
	private String mloName;
	private String address;
	private String address1;
	private String mloemail;
	private String tdremail;
	private boolean wonocheck;
	private String stack;
	private String special;

	private int M20;
	private int D20;
	private int OOG20;
	private int R20;
	private int RI20;
	private int M40;
	private int D40;
	private int OOG40;
	private int R40;
	private int RI40;
	private int M45;
	private int D45;
	private int SUM20;
	private int SUM40;
	private int SUM45;
	private int teus;
	private int imco20;
	private int imco40;
	private boolean copy;
	private boolean original;
	
	public int getFlexi40() {
		return flexi40;
	}

	public void setFlexi40(int flexi40) {
		this.flexi40 = flexi40;
	}

	public int getFlexi20() {
		return flexi20;
	}

	public void setFlexi20(int flexi20) {
		this.flexi20 = flexi20;
	}

	public int getSlotloss() {
		return slotloss;
	}

	public void setSlotloss(int slotloss) {
		this.slotloss = slotloss;
	}

	private int  flexi40;
	private int  flexi20;
	private int  slotloss;

	public int getImco20() {
		return imco20;
	}

	public void setImco20(int imco20) {
		this.imco20 = imco20;
	}

	public int getImco40() {
		return imco40;
	}

	public void setImco40(int imco40) {
		this.imco40 = imco40;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public boolean isCheck() {
		return check;
	}

	public void setCheck(boolean check) {
		this.check = check;
	}

	public boolean isCheck1() {
		return check1;
	}

	public void setCheck1(boolean check1) {
		this.check1 = check1;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public String getBook_dtl_id() {
		return book_dtl_id;
	}

	public void setBook_dtl_id(String book_dtl_id) {
		this.book_dtl_id = book_dtl_id;
	}

	public int getM20() {
		return M20;
	}

	public void setM20(int m20) {
		M20 = m20;
	}

	public int getD20() {
		return D20;
	}

	public void setD20(int d20) {
		D20 = d20;
	}

	public int getOOG20() {
		return OOG20;
	}

	public void setOOG20(int oOG20) {
		OOG20 = oOG20;
	}

	public int getR20() {
		return R20;
	}

	public void setR20(int r20) {
		R20 = r20;
	}

	public int getRI20() {
		return RI20;
	}

	public void setRI20(int rI20) {
		RI20 = rI20;
	}

	public int getM40() {
		return M40;
	}

	public void setM40(int m40) {
		M40 = m40;
	}

	public int getD40() {
		return D40;
	}

	public void setD40(int d40) {
		D40 = d40;
	}

	public int getOOG40() {
		return OOG40;
	}

	public void setOOG40(int oOG40) {
		OOG40 = oOG40;
	}

	public int getR40() {
		return R40;
	}

	public void setR40(int r40) {
		R40 = r40;
	}

	public int getRI40() {
		return RI40;
	}

	public void setRI40(int rI40) {
		RI40 = rI40;
	}

	public int getM45() {
		return M45;
	}

	public void setM45(int m45) {
		M45 = m45;
	}

	public int getD45() {
		return D45;
	}

	public void setD45(int d45) {
		D45 = d45;
	}

	public int getSUM20() {
		return SUM20;
	}

	public void setSUM20(int sUM20) {
		SUM20 = sUM20;
	}

	public int getSUM40() {
		return SUM40;
	}

	public void setSUM40(int sUM40) {
		SUM40 = sUM40;
	}

	public int getSUM45() {
		return SUM45;
	}

	public void setSUM45(int sUM45) {
		SUM45 = sUM45;
	}

	public int getTeus() {
		return teus;
	}

	public void setTeus(int teus) {
		this.teus = teus;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getBook_req_dt() {
		return book_req_dt;
	}

	public void setBook_req_dt(String book_req_dt) {
		this.book_req_dt = book_req_dt;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getMloFullName() {
		return mloFullName;
	}

	public void setMloFullName(String mloFullName) {
		this.mloFullName = mloFullName;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getMloemail() {
		return mloemail;
	}

	public void setMloemail(String mloemail) {
		this.mloemail = mloemail;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}

	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getSpecial() {
		return special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}

	public boolean isCopy() {
		return copy;
	}

	public void setCopy(boolean copy) {
		this.copy = copy;
	}

	public boolean isOriginal() {
		return original;
	}

	public void setOriginal(boolean original) {
		this.original = original;
	}

	public String getLoadingid() {
		return loadingid;
	}

	public void setLoadingid(String loadingid) {
		this.loadingid = loadingid;
	}

	public String getBlno() {
		return blno;
	}

	public void setBlno(String blno) {
		this.blno = blno;
	}

	public String getTdremail() {
		return tdremail;
	}

	public void setTdremail(String tdremail) {
		this.tdremail = tdremail;
	}

	public boolean isWonocheck() {
		return wonocheck;
	}

	public void setWonocheck(boolean wonocheck) {
		this.wonocheck = wonocheck;
	}

	

}
