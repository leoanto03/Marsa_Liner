package com.feedertech.master.serviceProfileNew;

import java.util.List;

public class ServiceProBean {

	private String service;
	private String sectorCode;
	private String nominalCapacity;
	private int slno;

	private String frequency;
	private String gfsOwnOrJv;
	private String vesselOperator;
	private double noOfVessels;
	private String vessels;
	private String effectiveCapacityTeu;
	private String portRotation;
	private String status;

	private List<ServiceProBean> fileList;
	private List<ServiceProBean> files;
	private String filename;

	public List<ServiceProBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<ServiceProBean> fileList) {
		this.fileList = fileList;
	}

	public List<ServiceProBean> getFiles() {
		return files;
	}

	public void setFiles(List<ServiceProBean> files) {
		this.files = files;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	private String description;

	public int getSlno() {
		return slno;
	}

	public void setSlno(int slno) {
		this.slno = slno;
	}

	public String getFrequency() {
		return frequency;
	}

	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}

	public String getGfsOwnOrJv() {
		return gfsOwnOrJv;
	}

	public void setGfsOwnOrJv(String gfsOwnOrJv) {
		this.gfsOwnOrJv = gfsOwnOrJv;
	}

	public String getVesselOperator() {
		return vesselOperator;
	}

	public void setVesselOperator(String vesselOperator) {
		this.vesselOperator = vesselOperator;
	}

	public String getVessels() {
		return vessels;
	}

	public void setVessels(String vessels) {
		this.vessels = vessels;
	}

	public String getEffectiveCapacityTeu() {
		return effectiveCapacityTeu;
	}

	public void setEffectiveCapacityTeu(String effectiveCapacityTeu) {
		this.effectiveCapacityTeu = effectiveCapacityTeu;
	}

	public String getPortRotation() {
		return portRotation;
	}

	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getNominalCapacity() {
		return nominalCapacity;
	}

	public void setNominalCapacity(String nominalCapacity) {
		this.nominalCapacity = nominalCapacity;
	}

	public double getNoOfVessels() {
		return noOfVessels;
	}

	public void setNoOfVessels(double noOfVessels) {
		this.noOfVessels = noOfVessels;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

}
