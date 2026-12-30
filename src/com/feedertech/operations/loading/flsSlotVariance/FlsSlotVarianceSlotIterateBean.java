package com.feedertech.operations.loading.flsSlotVariance;

import java.util.List;

public class FlsSlotVarianceSlotIterateBean {

	private String pol;
	private String pod;
	private String slotName;
	private String portSequence;
	private List<FlsSlotVarianceSlotBean> slotList;
	private List<FlsSlotVarianceSlotBean> slotSubTotalList;

	private int finaltotal20;
	private int finaltotal40;
	private int finaltotaltues;
	private double finaltotalweight;
	private double finaltotalSlotLoss;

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

	public String getSlotName() {
		return slotName;
	}

	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}

	public String getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

	public List<FlsSlotVarianceSlotBean> getSlotList() {
		return slotList;
	}

	public void setSlotList(List<FlsSlotVarianceSlotBean> slotList) {
		this.slotList = slotList;
	}

	public List<FlsSlotVarianceSlotBean> getSlotSubTotalList() {
		return slotSubTotalList;
	}

	public void setSlotSubTotalList(List<FlsSlotVarianceSlotBean> slotSubTotalList) {
		this.slotSubTotalList = slotSubTotalList;
	}

	public int getFinaltotal20() {
		return finaltotal20;
	}

	public void setFinaltotal20(int finaltotal20) {
		this.finaltotal20 = finaltotal20;
	}

	public int getFinaltotal40() {
		return finaltotal40;
	}

	public void setFinaltotal40(int finaltotal40) {
		this.finaltotal40 = finaltotal40;
	}

	public int getFinaltotaltues() {
		return finaltotaltues;
	}

	public void setFinaltotaltues(int finaltotaltues) {
		this.finaltotaltues = finaltotaltues;
	}

	public double getFinaltotalweight() {
		return finaltotalweight;
	}

	public void setFinaltotalweight(double finaltotalweight) {
		this.finaltotalweight = finaltotalweight;
	}

	public double getFinaltotalSlotLoss() {
		return finaltotalSlotLoss;
	}

	public void setFinaltotalSlotLoss(double finaltotalSlotLoss) {
		this.finaltotalSlotLoss = finaltotalSlotLoss;
	}

}
