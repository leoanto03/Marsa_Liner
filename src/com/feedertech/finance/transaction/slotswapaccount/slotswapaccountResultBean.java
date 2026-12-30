package com.feedertech.finance.transaction.slotswapaccount;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class slotswapaccountResultBean  extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private slotswapaccountBean serialCode;
	
	private List<SelectivityBean> selectivitybean;
	
	private List<slotswapaccountBean> listbean;	
	
	private slotswapaccountBean normalbean;	

	public slotswapaccountBean getNormalbean() {
		return normalbean;
	}

	public void setNormalbean(slotswapaccountBean normalbean) {
		this.normalbean = normalbean;
	}

	public List<slotswapaccountBean> getListbean() {
		return listbean;
	}

	public void setListbean(List<slotswapaccountBean> listbean) {
		this.listbean = listbean;
	}

	public List<SelectivityBean> getSelectivitybean() {
		return selectivitybean;
	}

	public void setSelectivitybean(List<SelectivityBean> selectivitybean) {
		this.selectivitybean = selectivitybean;
	}

	public slotswapaccountBean getSerialCode() {
		return serialCode;
	}

	public void setSerialCode(slotswapaccountBean serialCode) {
		this.serialCode = serialCode;
	}
}
