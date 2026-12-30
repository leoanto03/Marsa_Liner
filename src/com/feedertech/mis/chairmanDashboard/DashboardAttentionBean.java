package com.feedertech.mis.chairmanDashboard;

/** One line of the Overview tab's "Needs attention" list. tone = bad / warn / info. */
public class DashboardAttentionBean {

	private String tone;
	private String vessel;
	private String text;

	public DashboardAttentionBean() {
	}

	public DashboardAttentionBean(String tone, String vessel, String text) {
		this.tone = tone;
		this.vessel = vessel;
		this.text = text;
	}

	public String getTone() {
		return tone;
	}

	public void setTone(String tone) {
		this.tone = tone;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}
}
