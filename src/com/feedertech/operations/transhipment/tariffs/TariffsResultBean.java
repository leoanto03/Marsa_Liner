package com.feedertech.operations.transhipment.tariffs;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;


public class TariffsResultBean extends BasicResultBean implements Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List listRateControlBean;

	private List<TariffsBean> lRateControlBean;

	private List<TariffsBean> exchangerateBean;
	private List<TariffsBean> objEmailBankExcel;
	
	
	
	public List getListRateControlBean() {
		return listRateControlBean;
	}
	
	public void setListRateControlBean(List listRateControlBean) {
		this.listRateControlBean = listRateControlBean;
	}
	
	
	public List<TariffsBean> getlRateControlBean() {
		return lRateControlBean;
	}
	
	public void setlRateControlBean(List<TariffsBean> lRateControlBean) {
		this.lRateControlBean = lRateControlBean;
	}
	
	
	public List<TariffsBean> getExchangerateBean() {
		return exchangerateBean;
	}
	
	public void setExchangerateBean(List<TariffsBean> exchangerateBean) {
		this.exchangerateBean = exchangerateBean;
	}
	
	
	public List<TariffsBean> getObjEmailBankExcel() {
		return objEmailBankExcel;
	}
	
	public void setObjEmailBankExcel(List<TariffsBean> objEmailBankExcel) {
		this.objEmailBankExcel = objEmailBankExcel;
	}
	
	
	

}
