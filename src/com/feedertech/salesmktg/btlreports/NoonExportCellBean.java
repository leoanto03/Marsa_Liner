package com.feedertech.salesmktg.btlreports;

/**
 * One grid row of a noon report (running hours / purifier / consumption) carrying
 * the vessel and report date it belongs to, so the period export can group the
 * three child grids by vessel and pivot them date-wise without re-reading the header.
 *
 * col1..col13 keep the same positional meaning as the edit queries - the column
 * labels that go with them live in NoonReportExcelBuilder.
 */
public class NoonExportCellBean {

	private String vesselCode;
	private String vessel;
	private String sortDate;
	private String heading;
	private Integer displayOrder;

	private String col1;
	private String col2;
	private String col3;
	private String col4;
	private String col5;
	private String col6;
	private String col7;
	private String col8;
	private String col9;
	private String col10;
	private String col11;
	private String col12;
	private String col13;

	/** 1-based positional access, so the builder can loop the grid columns. */
	public String getCol(int index) {
		switch (index) {
		case 1:
			return col1;
		case 2:
			return col2;
		case 3:
			return col3;
		case 4:
			return col4;
		case 5:
			return col5;
		case 6:
			return col6;
		case 7:
			return col7;
		case 8:
			return col8;
		case 9:
			return col9;
		case 10:
			return col10;
		case 11:
			return col11;
		case 12:
			return col12;
		case 13:
			return col13;
		default:
			return null;
		}
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getSortDate() {
		return sortDate;
	}

	public void setSortDate(String sortDate) {
		this.sortDate = sortDate;
	}

	public String getHeading() {
		return heading;
	}

	public void setHeading(String heading) {
		this.heading = heading;
	}

	public Integer getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}

	public String getCol1() {
		return col1;
	}

	public void setCol1(String col1) {
		this.col1 = col1;
	}

	public String getCol2() {
		return col2;
	}

	public void setCol2(String col2) {
		this.col2 = col2;
	}

	public String getCol3() {
		return col3;
	}

	public void setCol3(String col3) {
		this.col3 = col3;
	}

	public String getCol4() {
		return col4;
	}

	public void setCol4(String col4) {
		this.col4 = col4;
	}

	public String getCol5() {
		return col5;
	}

	public void setCol5(String col5) {
		this.col5 = col5;
	}

	public String getCol6() {
		return col6;
	}

	public void setCol6(String col6) {
		this.col6 = col6;
	}

	public String getCol7() {
		return col7;
	}

	public void setCol7(String col7) {
		this.col7 = col7;
	}

	public String getCol8() {
		return col8;
	}

	public void setCol8(String col8) {
		this.col8 = col8;
	}

	public String getCol9() {
		return col9;
	}

	public void setCol9(String col9) {
		this.col9 = col9;
	}

	public String getCol10() {
		return col10;
	}

	public void setCol10(String col10) {
		this.col10 = col10;
	}

	public String getCol11() {
		return col11;
	}

	public void setCol11(String col11) {
		this.col11 = col11;
	}

	public String getCol12() {
		return col12;
	}

	public void setCol12(String col12) {
		this.col12 = col12;
	}

	public String getCol13() {
		return col13;
	}

	public void setCol13(String col13) {
		this.col13 = col13;
	}
}
