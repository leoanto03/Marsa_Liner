package com.feedertech.salesmktg.stackcost;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class StackCostResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<StackCostBean> lStackCostBean;
	private List<StackCostBean> lcustomerlist;
	private String id;
	private String text;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public List<StackCostBean> getlStackCostBean() {
		return lStackCostBean;
	}

	public void setlStackCostBean(List<StackCostBean> lStackCostBean) {
		this.lStackCostBean = lStackCostBean;
	}

	public List<StackCostBean> getLcustomerlist() {
		return lcustomerlist;
	}

	public void setLcustomerlist(List<StackCostBean> lcustomerlist) {
		this.lcustomerlist = lcustomerlist;
	}

}
