package com.feedertech.operations.transhipment.portCost;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TSPortCostResultBean extends BasicResultBean implements Serializable{

	private static final long serialVersionUID = 1L;

	private List listRateControlBean;

	private List<TSPortCostBean> lRateControlBean;

	private List<TSPortCostBean> exchangerateBean;
	private List<TSPortCostBean> objEmailBankExcel;
	
	

	public List<TSPortCostBean> getObjEmailBankExcel() {
		return objEmailBankExcel;
	}

	public void setObjEmailBankExcel(List<TSPortCostBean> objEmailBankExcel) {
		this.objEmailBankExcel = objEmailBankExcel;
	}

	public List<TSPortCostBean> getExchangerateBean() {
		return exchangerateBean;
	}

	public void setExchangerateBean(List<TSPortCostBean> exchangerateBean) {
		this.exchangerateBean = exchangerateBean;
	}

	public List<TSPortCostBean> getlRateControlBean() {
		return lRateControlBean;
	}

	public void setlRateControlBean(List<TSPortCostBean> lRateControlBean) {
		this.lRateControlBean = lRateControlBean;
	}

	public List getListRateControlBean() {
		return listRateControlBean;
	}

	public void setListRateControlBean(List listRateControlBean) {
		this.listRateControlBean = listRateControlBean;
	}

}
