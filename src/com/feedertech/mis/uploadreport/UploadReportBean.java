package com.feedertech.mis.uploadreport;

import java.util.List;

public class UploadReportBean {
	private String filename;
	private String voyage_id;
	private String loading_id;
	public String getTrasdtlId() {
		return trasdtlId;
	}

	public void setTrasdtlId(String trasdtlId) {
		this.trasdtlId = trasdtlId;
	}

	public String getBookdtlid() {
		return bookdtlid;
	}

	public void setBookdtlid(String bookdtlid) {
		this.bookdtlid = bookdtlid;
	}

	private String trasdtlId;
	private String bookdtlid;
	public String getCreated_date() {
		return created_date;
	}

	public void setCreated_date(String created_date) {
		this.created_date = created_date;
	}

	private String created_date;

	private String eta;
	
	public List<UploadReportBean> getDetailList() {
		return detailList;
	}

	public void setDetailList(List<UploadReportBean> detailList) {
		this.detailList = detailList;
	}

	private String mlo_name;
	
   private String scontainerno;
   private String pol;
   private String pod;
   private String  slot_msg_id;
   public String getAgent_voyage_number() {
	return agent_voyage_number;
}

public void setAgent_voyage_number(String agent_voyage_number) {
	this.agent_voyage_number = agent_voyage_number;
}

public String getCurr_voyage() {
	return curr_voyage;
}

public void setCurr_voyage(String curr_voyage) {
	this.curr_voyage = curr_voyage;
}



public String getRotation_number() {
	return rotation_number;
}

public void setRotation_number(String rotation_number) {
	this.rotation_number = rotation_number;
}

public String getCurr_rotation() {
	return curr_rotation;
}

public void setCurr_rotation(String curr_rotation) {
	this.curr_rotation = curr_rotation;
}


public String getLoad_port() {
	return load_port;
}

public void setLoad_port(String load_port) {
	this.load_port = load_port;
}


public String getCurr_vessel() {
	return curr_vessel;
}

public void setCurr_vessel(String curr_vessel) {
	this.curr_vessel = curr_vessel;
}

public String getOrigin_port() {
	return origin_port;
}

public void setOrigin_port(String origin_port) {
	this.origin_port = origin_port;
}

public String getDistination_port() {
	return distination_port;
}

public void setDistination_port(String distination_port) {
	this.distination_port = distination_port;
}

private String agent_voyage_number;
   private String curr_voyage;
   private String   curr_vessel;
   private String  rotation_number;
   private String   curr_rotation;
   private String  origin_port;
   private String  load_port;
   private String distination_port;
   public String getSlot_msg_id() {
	return slot_msg_id;
}

public void setSlot_msg_id(String slot_msg_id) {
	this.slot_msg_id = slot_msg_id;
}

public String getVoyage_no() {
	return voyage_no;
}

public void setVoyage_no(String voyage_no) {
	this.voyage_no = voyage_no;
}

public String getMlo_shrt_name() {
	return mlo_shrt_name;
}

public void setMlo_shrt_name(String mlo_shrt_name) {
	this.mlo_shrt_name = mlo_shrt_name;
}

private String voyage_no;
   private String mlo_shrt_name;
	private List<UploadReportBean> detailList;
	private List<UploadReportBean> grid2;

	private List<UploadReportBean> createdDate;

   public List<UploadReportBean> getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(List<UploadReportBean> createdDate) {
		this.createdDate = createdDate;
	}

public List<UploadReportBean> getGrid2() {
		return grid2;
	}

	public void setGrid2(List<UploadReportBean> grid2) {
		this.grid2 = grid2;
	}

public String getScontainerno() {
	return scontainerno;
}

public void setScontainerno(String scontainerno) {
	this.scontainerno = scontainerno;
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

public String getFpod() {
	return fpod;
}

public void setFpod(String fpod) {
	this.fpod = fpod;
}

private String fpod;

	public String getMlo_name() {
		return mlo_name;
	}

	public void setMlo_name(String mlo_name) {
		this.mlo_name = mlo_name;
	}

	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	public String getLoading_id() {
		return loading_id;
	}

	public void setLoading_id(String loading_id) {
		this.loading_id = loading_id;
	}

	public String getVoyage_id() {
		return voyage_id;
	}

	public void setVoyage_id(String voyage_id) {
		this.voyage_id = voyage_id;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

}
