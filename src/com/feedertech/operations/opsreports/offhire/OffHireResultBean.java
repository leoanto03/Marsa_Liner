package com.feedertech.operations.opsreports.offhire;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class OffHireResultBean extends BasicResultBean {

	private List<OffHireBean> offHireList;

	private List<SelectivityBean> vesselList;
	private List<SelectivityBean> voyageList;
	private List<SelectivityBean> streamFromSourcePort;
	private List<SelectivityBean> streamToSourcePort;
	private OffHireBean offHireBean;
	private String fileName;
	private String imgPath;
	private boolean success;
	private String offHireId;
	
	
	public String getOffHireId() {
		return offHireId;
	}

	public void setOffHireId(String offHireId) {
		this.offHireId = offHireId;
	}

	@Override
	public boolean isSuccess() {
		return success;
	}

	@Override
	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getImgPath() {
		return imgPath;
	}

	public void setImgPath(String imgPath) {
		this.imgPath = imgPath;
	}



	public List<OffHireBean> getOffHireList() {
		return offHireList;
	}

	public void setOffHireList(List<OffHireBean> offHireList) {
		this.offHireList = offHireList;
	}

	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<SelectivityBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<SelectivityBean> voyageList) {
		this.voyageList = voyageList;
	}

	public List<SelectivityBean> getStreamFromSourcePort() {
		return streamFromSourcePort;
	}

	public void setStreamFromSourcePort(List<SelectivityBean> streamFromSourcePort) {
		this.streamFromSourcePort = streamFromSourcePort;
	}

	public List<SelectivityBean> getStreamToSourcePort() {
		return streamToSourcePort;
	}

	public void setStreamToSourcePort(List<SelectivityBean> streamToSourcePort) {
		this.streamToSourcePort = streamToSourcePort;
	}

	public OffHireBean getOffHireBean() {
		return offHireBean;
	}

	public void setOffHireBean(OffHireBean offHireBean) {
		this.offHireBean = offHireBean;
	}
	
	public List<OffHireBean> getDataList() {
		return dataList;
	}

	public void setDataList(List<OffHireBean> dataList) {
		this.dataList = dataList;
	}

	private List<OffHireBean> dataList;

}