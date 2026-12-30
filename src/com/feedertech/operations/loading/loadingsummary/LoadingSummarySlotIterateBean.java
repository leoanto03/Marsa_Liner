package com.feedertech.operations.loading.loadingsummary;

import java.util.List;

public class LoadingSummarySlotIterateBean {

	private String pol;
	private String pod;
	private String slotName;
	private String portSequence;
	private List<LoadingSummarySlotBean> slotList;
	private List<LoadingSummarySlotBean> slotSubTotalList;
	private List<LoadingSummarySlotBean> slot;

	private int finaltotal20;
	private int finaltotal40;
	private int finaltotaltues;
	private double finaltotalweight;
	private double finaltotalSlotLoss;

	/**
	 * @return the pol
	 */
	public String getPol() {
		return pol;
	}

	/**
	 * @param pol
	 *            the pol to set
	 */
	public void setPol(String pol) {
		this.pol = pol;
	}

	/**
	 * @return the pod
	 */
	public String getPod() {
		return pod;
	}

	/**
	 * @param pod
	 *            the pod to set
	 */
	public void setPod(String pod) {
		this.pod = pod;
	}

	/**
	 * @return the slotName
	 */
	public String getSlotName() {
		return slotName;
	}

	/**
	 * @param slotName
	 *            the slotName to set
	 */
	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}

	/**
	 * @return the slotList
	 */
	public List<LoadingSummarySlotBean> getSlotList() {
		return slotList;
	}

	/**
	 * @param slotList
	 *            the slotList to set
	 */
	public void setSlotList(List<LoadingSummarySlotBean> slotList) {
		this.slotList = slotList;
	}

	/**
	 * @return the finaltotal20
	 */
	public int getFinaltotal20() {
		return finaltotal20;
	}

	/**
	 * @param finaltotal20
	 *            the finaltotal20 to set
	 */
	public void setFinaltotal20(int finaltotal20) {
		this.finaltotal20 = finaltotal20;
	}

	/**
	 * @return the finaltotaltues
	 */
	public int getFinaltotaltues() {
		return finaltotaltues;
	}

	/**
	 * @param finaltotaltues
	 *            the finaltotaltues to set
	 */
	public void setFinaltotaltues(int finaltotaltues) {
		this.finaltotaltues = finaltotaltues;
	}

	/**
	 * @return the finaltotalweight
	 */
	public double getFinaltotalweight() {
		return finaltotalweight;
	}

	/**
	 * @param finaltotalweight
	 *            the finaltotalweight to set
	 */
	public void setFinaltotalweight(double finaltotalweight) {
		this.finaltotalweight = finaltotalweight;
	}

	/**
	 * @return the finaltotal40
	 */
	public int getFinaltotal40() {
		return finaltotal40;
	}

	/**
	 * @param finaltotal40
	 *            the finaltotal40 to set
	 */
	public void setFinaltotal40(int finaltotal40) {
		this.finaltotal40 = finaltotal40;
	}

	/**
	 * @return the finaltotalSlotLoss
	 */
	public double getFinaltotalSlotLoss() {
		return finaltotalSlotLoss;
	}

	/**
	 * @param finaltotalSlotLoss
	 *            the finaltotalSlotLoss to set
	 */
	public void setFinaltotalSlotLoss(double finaltotalSlotLoss) {
		this.finaltotalSlotLoss = finaltotalSlotLoss;
	}

	/**
	 * @return the portSequence
	 */
	public String getPortSequence() {
		return portSequence;
	}

	/**
	 * @param portSequence
	 *            the portSequence to set
	 */
	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

	/**
	 * @return the slotSubTotalList
	 */
	public List<LoadingSummarySlotBean> getSlotSubTotalList() {
		return slotSubTotalList;
	}

	/**
	 * @param slotSubTotalList
	 *            the slotSubTotalList to set
	 */
	public void setSlotSubTotalList(List<LoadingSummarySlotBean> slotSubTotalList) {
		this.slotSubTotalList = slotSubTotalList;
	}

	public List<LoadingSummarySlotBean> getSlot() {
		return slot;
	}

	public void setSlot(List<LoadingSummarySlotBean> slot) {
		this.slot = slot;
	}

}
