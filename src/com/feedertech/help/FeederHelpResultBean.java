package com.feedertech.help;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class FeederHelpResultBean extends BasicResultBean {
	/**
	 * 
	 */
	private static final long serialVersionUID = 5769183723417857184L;

	private List<FeederHelpBean> lFeederHelpBean;

	private List<FeederWikiBean> lFeederWikiBean;
	
	private List<FeederHelpBean> lFeederChangeBean;

	public List<FeederHelpBean> getlFeederChangeBean() {
		return lFeederChangeBean;
	}

	public void setlFeederChangeBean(List<FeederHelpBean> lFeederChangeBean) {
		this.lFeederChangeBean = lFeederChangeBean;
	}

	public List<FeederHelpBean> getlFeederHelpBean() {
		return lFeederHelpBean;
	}

	public void setlFeederHelpBean(List<FeederHelpBean> lFeederHelpBean) {
		this.lFeederHelpBean = lFeederHelpBean;
	}

	public List<FeederWikiBean> getlFeederWikiBean() {
		return lFeederWikiBean;
	}

	public void setlFeederWikiBean(List<FeederWikiBean> lFeederWikiBean) {
		this.lFeederWikiBean = lFeederWikiBean;
	}

}
