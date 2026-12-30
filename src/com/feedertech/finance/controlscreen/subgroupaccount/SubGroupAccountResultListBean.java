package com.feedertech.finance.controlscreen.subgroupaccount;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class SubGroupAccountResultListBean extends BasicResultBean implements Serializable {
	private List<SelectivityBean> objGrpHeadBeanBean;

	/**
	 * @return the objGrpHeadBeanBean
	 */
	public List<SelectivityBean> getObjGrpHeadBeanBean() {
		return objGrpHeadBeanBean;
	}

	/**
	 * @param objGrpHeadBeanBean
	 *            the objGrpHeadBeanBean to set
	 */
	public void setObjGrpHeadBeanBean(List<SelectivityBean> objGrpHeadBeanBean) {
		this.objGrpHeadBeanBean = objGrpHeadBeanBean;
	}

	private List<SubGroupAccountBean> objSubGroupAccountBeanBean;

	/**
	 * @return the objSubGroupAccountBeanBean
	 */
	public List<SubGroupAccountBean> getObjSubGroupAccountBeanBean() {
		return objSubGroupAccountBeanBean;
	}

	/**
	 * @param objSubGroupAccountBeanBean
	 *            the objSubGroupAccountBeanBean to set
	 */
	public void setObjSubGroupAccountBeanBean(List<SubGroupAccountBean> objSubGroupAccountBeanBean) {
		this.objSubGroupAccountBeanBean = objSubGroupAccountBeanBean;
	}

}
