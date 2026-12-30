package com.feedertech.salesmktg.banbaplie;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BanIdResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<BanIdbean> lPortNetBean;
	private String portNetData;
	private String errorMsg;
	private Integer countSize;
	private List listDetails;
	
	private boolean value;
	private int banid;

	
	public boolean isValue() {
		return value;
	}

	public void setValue(boolean value) {
		this.value = value;
	}

	public List<BanIdbean> getlPortNetBean() {
		return lPortNetBean;
	}

	public void setlPortNetBean(List<BanIdbean> lPortNetBean) {
		this.lPortNetBean = lPortNetBean;
	}

	public String getPortNetData() {
		return portNetData;
	}

	public void setPortNetData(String portNetData) {
		this.portNetData = portNetData;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getCountSize() {
		return countSize;
	}

	public void setCountSize(Integer countSize) {
		this.countSize = countSize;
	}

	public List getListDetails() {
		return listDetails;
	}

	public void setListDetails(List listDetails) {
		this.listDetails = listDetails;
	}

	public int getBanid() {
		return banid;
	}

	public void setBanid(int banid) {
		this.banid = banid;
	}

	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	

}
