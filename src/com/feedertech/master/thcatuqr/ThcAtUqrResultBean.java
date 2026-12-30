package com.feedertech.master.thcatuqr;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ThcAtUqrResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<ThcAtUqrBean> lThcAtUqrBean;
private double total;

private double amount;
public double getAmount() {
	return amount;
}

public void setAmount(double amount) {
	this.amount = amount;
}

public double getTotal() {
	return total;
}

public void setTotal(double total) {
	this.total = total;
}
	private List<ThcAtUqrBean> voyageList;
public List<ThcAtUqrBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<ThcAtUqrBean> voyageList) {
		this.voyageList = voyageList;
	}
private List<ThcAtUqrBean> dThcAtUqrBean;

	public List<ThcAtUqrBean> getdThcAtUqrBean() {
		return dThcAtUqrBean;
	}

	public void setdThcAtUqrBean(List<ThcAtUqrBean> dThcAtUqrBean) {
		this.dThcAtUqrBean = dThcAtUqrBean;
	}

	public List<ThcAtUqrBean> getlThcAtUqrBean() {
		return lThcAtUqrBean;
	}

	public void setlThcAtUqrBean(List<ThcAtUqrBean> lThcAtUqrBean) {
		this.lThcAtUqrBean = lThcAtUqrBean;
	}
	private String success;
	private String check;

	public String getCheck() {
		return check;
	}

	public void setCheck(String check) {
		this.check = check;
	}

	public String getSuccess() {
		return success;
	}

	public void setSuccess(String success) {
		this.success = success;
	}
	private String message;

	@Override
	public String getMessage() {
		return message;
	}

	@Override
	public void setMessage(String message) {
		this.message = message;
	}
	private String message1;

	public String getMessage1() {
		return message1;
	}

	public void setMessage1(String message1) {
		this.message1 = message1;
	}
	
	
 
}
