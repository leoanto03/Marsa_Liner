package com.feedertech.commercial.bunkerRequest;

import java.util.ArrayList;

public class BunkerListBean {
	private String grade;
	private String qty;
	private String rob;
	private String type;
	private ArrayList crTblRow;

	public ArrayList getCrTblRow() {
		return crTblRow;
	}

	public void setCrTblRow(ArrayList crTblRow) {
		this.crTblRow = crTblRow;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public String getQty() {
		return qty;
	}

	public void setQty(String qty) {
		this.qty = qty;
	}

	public String getRob() {
		return rob;
	}

	public void setRob(String rob) {
		this.rob = rob;
	}

}
