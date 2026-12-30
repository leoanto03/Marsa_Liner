package com.feedertech.operations.loading.tsslotMessage;


public class TsSlotMessageBean {

	private String vessel = null;
	private String vesselCode = null;
	private String voyage = null;
	private String port = null;
	private String sailingdate;
	private String mlocode = null;
	private String mloname = null;
	private String mlo_short_name = null;
	private String container_no = null;
	private String pol = null;
	private String pod = null;
	private String portOfOrgin = null;
	private String portOfDestination = null;
	private String portOfDischarge = null;
	private String fromDate = null;
	private String toDate = null;

	private String smghdrid = null;
	private String slotmsgdt = null;
	private String created_by = null;
	private String slotloss = null;
	private String portSequence = null;
	/** Code Added by Paragon -rajen **/
	private String lincecode = null;

	private String agentvoynumber = null;
	private String messageType = null;
	private String numberofinstall = null;

	/** Coe Ended **/

	/** Code Added by Paragon -Rajen **/
	private String voyagentcode;
	private String rotationNo;
	private String lotnumber;;
	/** Code Ended **/
	private String orginpol = null;

	// private ArrayList detailList = new ArrayList();

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.simatech.feeder.bom.CoreBusinessObject#toString()
	 */
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * @return
	 */
	public String getPort() {
		return port;
	}

	/**
	 * @return
	 */
	public String getSailingDate() {
		return sailingdate;
	}

	/**
	 * @return
	 */
	public String getNumberofInstall() {
		return numberofinstall;
	}

	public void setNumberofInstall(String numberofinstall) {
		this.numberofinstall = numberofinstall;
	}

	public String getLineCode() {
		return lincecode;
	}

	public void setLineCode(String linecode) {
		this.lincecode = linecode;
	}

	public String getMessageType() {
		return messageType;
	}

	public void setMessageType(String messageType) {
		this.messageType = messageType;
	}

	/**
	 * @return
	 */
	public String getVessel() {
		return vessel;
	}

	/**
	 * @return
	 */
	public String getVoyage() {
		return voyage;
	}

	/**
	 * @param list
	 */

	/**
	 * @param string
	 */
	public void setPort(String port) {
		this.port = port;
	}

	/**
	 * @param string
	 */
	public void setSailingDate(String sailingdate) {
		this.sailingdate = sailingdate;
	}

	public void setVoyAgentCode(String voyagentcode) {
		this.voyagentcode = voyagentcode;
	}

	public String getVoyAgentCode() {
		return voyagentcode;
	}

	public void setAgentVoyageNumber(String agentvoynumber) {
		this.agentvoynumber = agentvoynumber;
	}

	public String getAgentVoyageNumber() {
		return agentvoynumber;
	}

	/**
	 * @param string
	 */
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	/**
	 * @param string
	 */
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	/** Code Added by Paragon-Rajen **/

	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}

	public void setlotnumber(String lotnumber) {
		this.lotnumber = lotnumber;
	}

	public String getRotationNo() {
		return rotationNo;
	}

	public String getlotnumber() {
		return lotnumber;
	}

	/** Code Ended **/
	/**
	 * @return
	 */
	public String getMlocode() {
		return mlocode;
	}

	/**
	 * @return
	 */
	public String getMloname() {
		return mloname;
	}

	/**
	 * @param string
	 */
	public void setMlocode(String mlocode) {
		this.mlocode = mlocode;
	}

	/**
	 * @param string
	 */
	public void setMloname(String mloname) {
		this.mloname = mloname;
	}

	/**
	 * @return
	 */
	public String getPod() {
		return pod;
	}

	/**
	 * @return
	 */
	public String getPol() {
		return pol;
	}

	/**
	 * @param string
	 */
	public void setPod(String pod) {
		this.pod = pod;
	}

	/**
	 * @param string
	 */
	public void setPol(String pol) {
		this.pol = pol;
	}

	/**
	 * @return
	 */
	public String getSmghdrid() {
		return smghdrid;
	}

	/**
	 * @param string
	 */
	public void setSmghdrid(String smghdrid) {
		this.smghdrid = smghdrid;
	}

	/**
	 * @return
	 */
	public String getCreated_by() {
		return created_by;
	}

	/**
	 * @return
	 */
	public String getSlotmsgdt() {
		return slotmsgdt;
	}

	/**
	 * @param string
	 */
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	/**
	 * @param string
	 */
	public void setSlotmsgdt(String slotmsgdt) {
		this.slotmsgdt = slotmsgdt;
	}

	/**
	 * @return
	 */
	public String getContainer_no() {
		return container_no;
	}

	/**
	 * @return
	 */
	public String getMlo_short_name() {
		return mlo_short_name;
	}

	/**
	 * @param string
	 */
	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	/**
	 * @param string
	 */
	public void setMlo_short_name(String mlo_short_name) {
		this.mlo_short_name = mlo_short_name;
	}

	/**
	 * @return
	 */
	public String getSlotloss() {
		return slotloss;
	}

	/**
	 * @param string
	 */
	public void setSlotloss(String slotloss) {
		this.slotloss = slotloss;
	}

	/**
	 * @return
	 */
	public String getPortSequence() {
		return portSequence;
	}

	/**
	 * @param string
	 */
	public void setPortSequence(String string) {
		portSequence = string;
	}

	/**
	 * @return
	 */
	public String getOrginpol() {
		return orginpol;
	}

	/**
	 * @param string
	 */
	public void setOrginpol(String string) {
		orginpol = string;
	}

	public String getSailingdate() {
		return sailingdate;
	}

	public void setSailingdate(String sailingdate) {
		this.sailingdate = sailingdate;
	}

	public String getLincecode() {
		return lincecode;
	}

	public void setLincecode(String lincecode) {
		this.lincecode = lincecode;
	}

	public String getAgentvoynumber() {
		return agentvoynumber;
	}

	public void setAgentvoynumber(String agentvoynumber) {
		this.agentvoynumber = agentvoynumber;
	}

	public String getNumberofinstall() {
		return numberofinstall;
	}

	public void setNumberofinstall(String numberofinstall) {
		this.numberofinstall = numberofinstall;
	}

	public String getVoyagentcode() {
		return voyagentcode;
	}

	public void setVoyagentcode(String voyagentcode) {
		this.voyagentcode = voyagentcode;
	}

	public String getLotnumber() {
		return lotnumber;
	}

	public void setLotnumber(String lotnumber) {
		this.lotnumber = lotnumber;
	}

	public String getPortOfOrgin() {
		return portOfOrgin;
	}

	public void setPortOfOrgin(String portOfOrgin) {
		this.portOfOrgin = portOfOrgin;
	}

	public String getPortOfDestination() {
		return portOfDestination;
	}

	public void setPortOfDestination(String portOfDestination) {
		this.portOfDestination = portOfDestination;
	}

	public String getPortOfDischarge() {
		return portOfDischarge;
	}

	public void setPortOfDischarge(String portOfDischarge) {
		this.portOfDischarge = portOfDischarge;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

}
