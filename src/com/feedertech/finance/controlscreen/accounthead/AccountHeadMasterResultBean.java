package com.feedertech.finance.controlscreen.accounthead;

import java.io.Serializable;
import java.util.List;

/*import com.feedertech.core.util.BasicResultBean;*/
import com.feedertech.common.util.BasicResultBean;

public class AccountHeadMasterResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<AccountHeadMasterBean> lAccountHeadMasterBeanBean;
	private boolean isExists;

	public List<AccountHeadMasterBean> getlAccountHeadMasterBeanBean() {
		return lAccountHeadMasterBeanBean;
	}

	public void setlAccountHeadMasterBeanBean(List<AccountHeadMasterBean> lAccountHeadMasterBeanBean) {

		this.lAccountHeadMasterBeanBean = lAccountHeadMasterBeanBean;
	}

	private List subGroupHeadList;
private List subGroupList;
	
	

	public List getSubGroupList() {
		return subGroupList;
	}

	public void setSubGroupList(List subGroupList) {
		this.subGroupList = subGroupList;
	}

	public List getSubGroupHeadList() {
		return subGroupHeadList;
	}

	public void setSubGroupHeadList(List subGroupHeadList) {
		this.subGroupHeadList = subGroupHeadList;
	}

	public boolean isExists() {
		return isExists;
	}

	public void setExists(boolean isExists) {
		this.isExists = isExists;
	}

}
