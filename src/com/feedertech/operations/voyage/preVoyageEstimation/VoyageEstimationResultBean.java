package com.feedertech.operations.voyage.preVoyageEstimation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VoyageEstimationResultBean extends BasicResultBean implements Serializable{

	private VoyageEstimationHeaderBean header;
    private List<PortDetailBean> portDetails;
    private List<VoyageSectorLegBean> sectorLegs;
    private List<VoyEstWorksheetBean> matrixData;

    /* Sailed figures - never keyed, always read back from the voyage. */
    private List<VoyEstActualBean> actualLoading;
    private List<VoyEstPortTimeBean> actualPortTimes;
    private VoyEstCostActualBean actualCosting;
    /* service, status and date of the voyage - only those fields are filled */
    private VoyageEstimationHeaderBean voyageInfo;

	public VoyageEstimationHeaderBean getVoyageInfo() {
		return voyageInfo;
	}
	public void setVoyageInfo(VoyageEstimationHeaderBean voyageInfo) {
		this.voyageInfo = voyageInfo;
	}

	public VoyEstCostActualBean getActualCosting() {
		return actualCosting;
	}
	public void setActualCosting(VoyEstCostActualBean actualCosting) {
		this.actualCosting = actualCosting;
	}

    private List<VoyageEstimationHeaderBean> list;

	public List<VoyEstActualBean> getActualLoading() {
		return actualLoading;
	}
	public void setActualLoading(List<VoyEstActualBean> actualLoading) {
		this.actualLoading = actualLoading;
	}
	public List<VoyEstPortTimeBean> getActualPortTimes() {
		return actualPortTimes;
	}
	public void setActualPortTimes(List<VoyEstPortTimeBean> actualPortTimes) {
		this.actualPortTimes = actualPortTimes;
	}


	public VoyageEstimationHeaderBean getHeader() {
		return header;
	}
	public void setHeader(VoyageEstimationHeaderBean header) {
		this.header = header;
	}
	public List<PortDetailBean> getPortDetails() {
		return portDetails;
	}
	public void setPortDetails(List<PortDetailBean> portDetails) {
		this.portDetails = portDetails;
	}
	public List<VoyEstWorksheetBean> getMatrixData() {
		return matrixData;
	}
	public void setMatrixData(List<VoyEstWorksheetBean> matrixData) {
		this.matrixData = matrixData;
	}
	public List<VoyageSectorLegBean> getSectorLegs() {
		return sectorLegs;
	}
	public void setSectorLegs(List<VoyageSectorLegBean> sectorLegs) {
		this.sectorLegs = sectorLegs;
	}
	public List<VoyageEstimationHeaderBean> getList() {
		return list;
	}
	public void setList(List<VoyageEstimationHeaderBean> list) {
		this.list = list;
	}

}
