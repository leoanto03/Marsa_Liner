package com.feedertech.finance.transaction.accountpayable.msaPageFiltering;

import java.io.Serializable;

public class MsaPageFilteringBean implements Serializable {
	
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

}
