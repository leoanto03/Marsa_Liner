package com.feedertech.finance.asset.depreciationappreciation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DepreciationAppreciationResultBean extends BasicResultBean implements Serializable {

	private List<DepreciationAppreciationBean> itemList;
	private List<DepreciationAppreciationBean> appreComputationMethosList;
	private List<DepreciationAppreciationBean> depreComputationMethosList;
	private List<DepreciationAppreciationBean> appreMethodsList;
	private List<DepreciationAppreciationBean> depreMethodsList;
	private List<DepreciationAppreciationBean> depreciationList;
	private DepreciationAppreciationBean depreciationAppreciationBean;

	public List<DepreciationAppreciationBean> getDepreciationList() {
		return depreciationList;
	}

	public void setDepreciationList(List<DepreciationAppreciationBean> depreciationList) {
		this.depreciationList = depreciationList;
	}

	public List<DepreciationAppreciationBean> getItemList() {
		return itemList;
	}

	public void setItemList(List<DepreciationAppreciationBean> itemList) {
		this.itemList = itemList;
	}

	public List<DepreciationAppreciationBean> getAppreComputationMethosList() {
		return appreComputationMethosList;
	}

	public void setAppreComputationMethosList(List<DepreciationAppreciationBean> appreComputationMethosList) {
		this.appreComputationMethosList = appreComputationMethosList;
	}

	public List<DepreciationAppreciationBean> getDepreComputationMethosList() {
		return depreComputationMethosList;
	}

	public void setDepreComputationMethosList(List<DepreciationAppreciationBean> depreComputationMethosList) {
		this.depreComputationMethosList = depreComputationMethosList;
	}

	public List<DepreciationAppreciationBean> getAppreMethodsList() {
		return appreMethodsList;
	}

	public void setAppreMethodsList(List<DepreciationAppreciationBean> appreMethodsList) {
		this.appreMethodsList = appreMethodsList;
	}

	public List<DepreciationAppreciationBean> getDepreMethodsList() {
		return depreMethodsList;
	}

	public void setDepreMethodsList(List<DepreciationAppreciationBean> depreMethodsList) {
		this.depreMethodsList = depreMethodsList;
	}

	public DepreciationAppreciationBean getDepreciationAppreciationBean() {
		return depreciationAppreciationBean;
	}

	public void setDepreciationAppreciationBean(DepreciationAppreciationBean depreciationAppreciationBean) {
		this.depreciationAppreciationBean = depreciationAppreciationBean;
	}
}
