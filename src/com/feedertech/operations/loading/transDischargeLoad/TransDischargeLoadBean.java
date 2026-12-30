package com.feedertech.operations.loading.transDischargeLoad;

import java.util.ArrayList;

public class TransDischargeLoadBean {

	private String stack;
	private String dis_hdr_id;
	private String line_code;
	private String voyage_agent_code;
	private String vessel_name;
	private String agent_voyage_number;
	private String port_code_dis;
	private String exp_arrive_date;
	private String rotation_number;
	private String mess_type;
	private String no_of_instalment;
	private String filename;
	private String filepath;
	private String containerNo;
	private String tvessel_name;
	private String tagent_voyage_number;
	private String origin_port;
	private String distination_port;
	private String container_no;
	private String fpod;
	private String pot1;
	private String size_type;
	private String designation;
	private String voyage;
	private String vessel;
	
    private ArrayList<TransDischargeLoadDtlBean> detailList;

	
	
	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getDis_hdr_id() {
		return dis_hdr_id;
	}

	public void setDis_hdr_id(String dis_hdr_id) {
		this.dis_hdr_id = dis_hdr_id;
	}

	public String getLine_code() {
		return line_code;
	}

	public void setLine_code(String line_code) {
		this.line_code = line_code;
	}

	public String getVoyage_agent_code() {
		return voyage_agent_code;
	}

	public void setVoyage_agent_code(String voyage_agent_code) {
		this.voyage_agent_code = voyage_agent_code;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getAgent_voyage_number() {
		return agent_voyage_number;
	}

	public void setAgent_voyage_number(String agent_voyage_number) {
		this.agent_voyage_number = agent_voyage_number;
	}

	public String getPort_code_dis() {
		return port_code_dis;
	}

	public void setPort_code_dis(String port_code_dis) {
		this.port_code_dis = port_code_dis;
	}

	public String getExp_arrive_date() {
		return exp_arrive_date;
	}

	public void setExp_arrive_date(String exp_arrive_date) {
		this.exp_arrive_date = exp_arrive_date;
	}

	public String getRotation_number() {
		return rotation_number;
	}

	public void setRotation_number(String rotation_number) {
		this.rotation_number = rotation_number;
	}

	public String getMess_type() {
		return mess_type;
	}

	public void setMess_type(String mess_type) {
		this.mess_type = mess_type;
	}

	public String getNo_of_instalment() {
		return no_of_instalment;
	}

	public void setNo_of_instalment(String no_of_instalment) {
		this.no_of_instalment = no_of_instalment;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	public String getContainerNo() {
		return containerNo;
	}

	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}

	public String getTvessel_name() {
		return tvessel_name;
	}

	public void setTvessel_name(String tvessel_name) {
		this.tvessel_name = tvessel_name;
	}

	public String getTagent_voyage_number() {
		return tagent_voyage_number;
	}

	public void setTagent_voyage_number(String tagent_voyage_number) {
		this.tagent_voyage_number = tagent_voyage_number;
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

	public ArrayList<TransDischargeLoadDtlBean> getDetailList() {
		return detailList;
	}

	public void setDetailList(ArrayList<TransDischargeLoadDtlBean> detailList) {
		this.detailList = detailList;
	}


public String mloLine;
public String exVesName;
public String exRotation;
public String tsVoyage;
public String loadvesRotation;
public String loadvesName;
public String agentName;
public String agentMail;
public String desIsoCode;
public String oriIsoCode;
public String loadPortIso;
public String pot1ISO;
public String pot2ISO;
public String pot3ISO;
public String getMloLine() {
	return mloLine;
}

public void setMloLine(String mloLine) {
	this.mloLine = mloLine;
}

public String getExVesName() {
	return exVesName;
}

public void setExVesName(String exVesName) {
	this.exVesName = exVesName;
}

public String getExRotation() {
	return exRotation;
}

public void setExRotation(String exRotation) {
	this.exRotation = exRotation;
}

public String getTsVoyage() {
	return tsVoyage;
}

public void setTsVoyage(String tsVoyage) {
	this.tsVoyage = tsVoyage;
}

public String getLoadvesRotation() {
	return loadvesRotation;
}

public void setLoadvesRotation(String loadvesRotation) {
	this.loadvesRotation = loadvesRotation;
}

public String getLoadvesName() {
	return loadvesName;
}

public void setLoadvesName(String loadvesName) {
	this.loadvesName = loadvesName;
}

public String getAgentName() {
	return agentName;
}

public void setAgentName(String agentName) {
	this.agentName = agentName;
}

public String getAgentMail() {
	return agentMail;
}

public void setAgentMail(String agentMail) {
	this.agentMail = agentMail;
}

public String getDesIsoCode() {
	return desIsoCode;
}

public void setDesIsoCode(String desIsoCode) {
	this.desIsoCode = desIsoCode;
}

public String getOriIsoCode() {
	return oriIsoCode;
}

public void setOriIsoCode(String oriIsoCode) {
	this.oriIsoCode = oriIsoCode;
}

public String getLoadPortIso() {
	return loadPortIso;
}

public void setLoadPortIso(String loadPortIso) {
	this.loadPortIso = loadPortIso;
}

public String getPot1ISO() {
	return pot1ISO;
}

public void setPot1ISO(String pot1iso) {
	pot1ISO = pot1iso;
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

public String getLoadrotation() {
	return loadrotation;
}

public void setLoadrotation(String loadrotation) {
	this.loadrotation = loadrotation;
}

public String getPort_invoice_no() {
	return port_invoice_no;
}

public void setPort_invoice_no(String port_invoice_no) {
	this.port_invoice_no = port_invoice_no;
}

public String getPort() {
	return port;
}

public void setPort(String port) {
	this.port = port;
}

public String getPot2ISO() {
	return pot2ISO;
}

public void setPot2ISO(String pot2iso) {
	pot2ISO = pot2iso;
}

public String getPot3ISO() {
	return pot3ISO;
}

public void setPot3ISO(String pot3iso) {
	pot3ISO = pot3iso;
}


public String getContainer_no() {
	return container_no;
}

public void setContainer_no(String container_no) {
	this.container_no = container_no;
}

public String getFpod() {
	return fpod;
}

public void setFpod(String fpod) {
	this.fpod = fpod;
}

public String getPot1() {
	return pot1;
}

public void setPot1(String pot1) {
	this.pot1 = pot1;
}

public String getSize_type() {
	return size_type;
}

public void setSize_type(String size_type) {
	this.size_type = size_type;
}

public String getDesignation() {
	return designation;
}

public void setDesignation(String designation) {
	this.designation = designation;
}

public String getVoyage() {
	return voyage;
}

public void setVoyage(String voyage) {
	this.voyage = voyage;
}

public String getVessel() {
	return vessel;
}

public void setVessel(String vessel) {
	this.vessel = vessel;
}


private String pol;
private String pod;
private String loadrotation;
private String port_invoice_no;
private String port;
}
