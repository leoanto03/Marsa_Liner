package com.feedertech.operations.oog;

public class OOGBean {

	private Integer oogAppId;
	private String containerNo;
	private String vessel;
	private String voyage;
	private String containerType;
	private String cargoDtl;
	private String pol;
	private String pod;
	private String bookingRefNo;
	private double noOfContainers;
	private double length;
	private double width;
	private double height ;
	private double overLength;
	private double overWidth;
	private double netWeight;
	private double overHeight;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;
	private String status;
	private boolean select;

	
	
	public boolean isSelect() {
		return select;
	}
	public void setSelect(boolean select) {
		this.select = select;
	}
	public String getCargoDtl() {
		return cargoDtl;
	}
	public void setCargoDtl(String cargoDtl) {
		this.cargoDtl = cargoDtl;
	}
	public String getContainerNo() {
		return containerNo;
	}
	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getContainerType() {
		return containerType;
	}
	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	
	
	
	public double getNetWeight() {
		return netWeight;
	}
	public void setNetWeight(double netWeight) {
		this.netWeight = netWeight;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	public String getModifiedDate() {
		return modifiedDate;
	}
	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Integer getOogAppId() {
		return oogAppId;
	}
	public void setOogAppId(Integer oogAppId) {
		this.oogAppId = oogAppId;
	}
	public String getBookingRefNo() {
		return bookingRefNo;
	}
	public void setBookingRefNo(String bookingRefNo) {
		this.bookingRefNo = bookingRefNo;
	}
	
	public double getNoOfContainers() {
		return noOfContainers;
	}
	public void setNoOfContainers(double noOfContainers) {
		this.noOfContainers = noOfContainers;
	}
	public double getLength() {
		return length;
	}
	public void setLength(double length) {
		this.length = length;
	}
	public double getWidth() {
		return width;
	}
	public void setWidth(double width) {
		this.width = width;
	}
	public double getHeight() {
		return height;
	}
	public void setHeight(double height) {
		this.height = height;
	}
	public double getOverLength() {
		return overLength;
	}
	public void setOverLength(double overLength) {
		this.overLength = overLength;
	}
	public double getOverWidth() {
		return overWidth;
	}
	public void setOverWidth(double overWidth) {
		this.overWidth = overWidth;
	}
	public double getOverHeight() {
		return overHeight;
	}
	public void setOverHeight(double overHeight) {
		this.overHeight = overHeight;
	}

	
	
}
