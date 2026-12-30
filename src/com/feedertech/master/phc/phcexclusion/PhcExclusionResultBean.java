package com.feedertech.master.phc.phcexclusion;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
/*import com.feedertech.core.util.BasicResultBean;*/
import com.feedertech.common.util.BasicResultBean;

public class PhcExclusionResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<PhcExclusionBean> lRphcExclusionBean;
	private List<SelectivityBean> portSeqList;

//	public List<PhcExclusionBean> getlAccountHeadMasterBeanBean() {
//		return lRphcExclusionBean;
//	}
//
//	public void setlAccountHeadMasterBeanBean(List<PhcExclusionBean> lphcExclusionBean) {
//
//		this.lRphcExclusionBean = lphcExclusionBean;
//	}

	private List subGroupHeadList;

	public List getSubGroupHeadList() {
		return subGroupHeadList;
	}

	public void setSubGroupHeadList(List subGroupHeadList) {
		this.subGroupHeadList = subGroupHeadList;
	}

	public List<PhcExclusionBean> getlRphcExclusionBean() {
		return lRphcExclusionBean;
	}

	public void setlRphcExclusionBean(List<PhcExclusionBean> lRphcExclusionBean) {
		this.lRphcExclusionBean = lRphcExclusionBean;
	}

	public List<SelectivityBean> getPortSeqList() {
		return portSeqList;
	}

	public void setPortSeqList(List<SelectivityBean> portSeqList) {
		this.portSeqList = portSeqList;
	}

}
