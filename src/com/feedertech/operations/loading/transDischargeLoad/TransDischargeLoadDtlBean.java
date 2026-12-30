package com.feedertech.operations.loading.transDischargeLoad;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "T/S Discharge Load", formCode = "F3456")
public class TransDischargeLoadDtlBean {
	private String dis_load_id;
	private String shipment_term;
	private String stack_usage;
	private String mlo;
	private String mloId;
	private String container_no;
	private String check_digit;
	private String iso_code;
	private String designation;
	private String stowage;
	private String seal_no;
	private String cont_code;
	private String origin_port;
	private String load_port;
	private String pot1;
	private String pot2;
	private String pot3;
	private String distination_port;
	private String consignee;
	private String total_weight;
	private String imco;
	private String unno;
	private String imco_code_2;
	private String unno_2;
	private String imco_code_3;
	private String unno_3;
	private String reefer_set_temp;
	private String unit_of_temp;
	private String out_of_guage_ind;
	private String over_height;
	private String over_width_left;
	private String over_width_right;
	private String remarks;
    private String color;
	private String over_length_front;
	private String over_length_back;
	private String bill_of_loading;
	private String shipper_name;
	private String shipper_adddress;
	private String consignee_name;
	private String consignee_address;
	private String norify_name;
	private String notify_address;
	private String masrks_numer;
	private String commodity_desc;
	private String tare_weight;
	private String size_type;
	private String cargo_consign_weiht;
	private String created_by;
	private boolean select;
	private String agent_voyage_number;
	private String rotation_number;
	private String filename;
	private String created_dt;
	private String line_code;
	private String voyage_agent_code;
	private String vessel_name;
	private String port_code_dis;
	private String exp_arrive_date;
	private String mess_type;
	private String no_of_instalment;
	private String file_name;
	private String filepath;
	private String containerNo;
	private String load_vessel;
	private String load_rotation;
	private String payer_id;
	private String sub_slot;
	private String ts_thc_payer;
	private String acknowledge;
	private String mrn_No;
	private String stackusgtype;
	private String origin_port_iso;
	private String load_port_iso;
	private String pot1_iso;
	private String pot2_iso;
	private String pot3_iso;
	private String destination_port_iso;
	private String agent_name;
	private String contact;
	private String agent_email;
	private String bookingAgent;
	private String reason;
	private String  stackUsageCaDtlId;
	private String payerCode;
	private String thcPayerCode;
	private String outoflstcntr;
	private String specialRemarks;
	
	private int m20 =0;
	private int m40 =0;
	private int m45 =0;
	private int d20 =0;
	private int d40 =0;
	private int d45 =0;
	private int oog20Tdl =0;
	private int oog40Tdl =0;
	private List<CAransDischargeLoadDtlBean> subTdlCaList;
	
	private String imco_code_4;
	private String unno_4;
	private String imco_code_5;
	private String unno_5;
	private String imco_code_6;
	private String unno_6;
	private String pol;
	private String pod;
	private String fpod;
	private String voyage;
	private String vessel;
	private String module;
	
	public int getM20() {
		return m20;
	}

	public void setM20(int m20) {
		this.m20 = m20;
	}

	public int getM40() {
		return m40;
	}

	public void setM40(int m40) {
		this.m40 = m40;
	}

	public int getM45() {
		return m45;
	}

	public void setM45(int m45) {
		this.m45 = m45;
	}

	public int getD20() {
		return d20;
	}

	public void setD20(int d20) {
		this.d20 = d20;
	}

	public int getD40() {
		return d40;
	}

	public void setD40(int d40) {
		this.d40 = d40;
	}

	public int getD45() {
		return d45;
	}

	public void setD45(int d45) {
		this.d45 = d45;
	}

	@AuditLoggable(fieldName = "Dis Load Id", displayName = "Dis Load Id")
	public String getDis_load_id() {
		return dis_load_id;
	}

	public void setDis_load_id(String dis_load_id) {
		this.dis_load_id = dis_load_id;
	}
	@AuditLoggable(fieldName = "Shipment Terms", displayName = "Shipment Terms")
	public String getShipment_term() {
		return shipment_term;
	}

	public void setShipment_term(String shipment_term) {
		this.shipment_term = shipment_term;
	}
	@AuditLoggable(fieldName = "Stack Usage", displayName = "Stack Usage")
	public String getStack_usage() {
		return stack_usage;
	}

	public void setStack_usage(String stack_usage) {
		this.stack_usage = stack_usage;
	}
	@AuditLoggable(fieldName = "Customer", displayName = "Customer")
	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	@AuditLoggable(fieldName = "Container No", displayName = "Container No")
	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}
	@AuditLoggable(fieldName = "Check Digit", displayName = "Check Digit")
	public String getCheck_digit() {
		return check_digit;
	}

	public void setCheck_digit(String check_digit) {
		this.check_digit = check_digit;
	}
	@AuditLoggable(fieldName = "Iso Code", displayName = "Iso Code")
	public String getIso_code() {
		return iso_code;
	}

	public void setIso_code(String iso_code) {
		this.iso_code = iso_code;
	}
	@AuditLoggable(fieldName = "Designation", displayName = "Designation")
	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}
	@AuditLoggable(fieldName = "Stowage", displayName = "Stowage")
	public String getStowage() {
		return stowage;
	}

	public void setStowage(String stowage) {
		this.stowage = stowage;
	}
	@AuditLoggable(fieldName = "Seal No", displayName = "Seal No")
	public String getSeal_no() {
		return seal_no;
	}

	public void setSeal_no(String seal_no) {
		this.seal_no = seal_no;
	}
	@AuditLoggable(fieldName = "Cont Code", displayName = "Cont Code")
	public String getCont_code() {
		return cont_code;
	}

	public void setCont_code(String cont_code) {
		this.cont_code = cont_code;
	}
	@AuditLoggable(fieldName = "Origin Port", displayName = "Origin Port")
	public String getOrigin_port() {
		return origin_port;
	}

	public void setOrigin_port(String origin_port) {
		this.origin_port = origin_port;
	}
	@AuditLoggable(fieldName = "Load Port", displayName = "Load Port")
	public String getLoad_port() {
		return load_port;
	}

	public void setLoad_port(String load_port) {
		this.load_port = load_port;
	}
	@AuditLoggable(fieldName = "POT1", displayName = "POT1")
	public String getPot1() {
		return pot1;
	}

	public void setPot1(String pot1) {
		this.pot1 = pot1;
	}
	@AuditLoggable(fieldName = "POT2", displayName = "POT2")
	public String getPot2() {
		return pot2;
	}

	public void setPot2(String pot2) {
		this.pot2 = pot2;
	}
	@AuditLoggable(fieldName = "POT3", displayName = "POT3")
	public String getPot3() {
		return pot3;
	}

	public void setPot3(String pot3) {
		this.pot3 = pot3;
	}
	@AuditLoggable(fieldName = "Destination Port", displayName = "Destination Port")
	public String getDistination_port() {
		return distination_port;
	}

	public void setDistination_port(String distination_port) {
		this.distination_port = distination_port;
	}
	@AuditLoggable(fieldName = "Consignee", displayName = "Consignee")
	public String getConsignee() {
		return consignee;
	}

	public void setConsignee(String consignee) {
		this.consignee = consignee;
	}
	@AuditLoggable(fieldName = "Total Weight", displayName = "Total Weight")
	public String getTotal_weight() {
		return total_weight;
	}

	public void setTotal_weight(String total_weight) {
		this.total_weight = total_weight;
	}
	@AuditLoggable(fieldName = "IMCO", displayName = "IMCO")
	public String getImco() {
		return imco;
	}

	public void setImco(String imco) {
		this.imco = imco;
	}
	@AuditLoggable(fieldName = "UNNO", displayName = "UNNO")
	public String getUnno() {
		return unno;
	}

	public void setUnno(String unno) {
		this.unno = unno;
	}
	@AuditLoggable(fieldName = "IMCO 2", displayName = "IMCO 2")
	public String getImco_code_2() {
		return imco_code_2;
	}

	public void setImco_code_2(String imco_code_2) {
		this.imco_code_2 = imco_code_2;
	}
	@AuditLoggable(fieldName = "UNNO 2", displayName = "UNNO 2")
	public String getUnno_2() {
		return unno_2;
	}

	public void setUnno_2(String unno_2) {
		this.unno_2 = unno_2;
	}
	@AuditLoggable(fieldName = "IMCO 3", displayName = "IMCO 3")
	public String getImco_code_3() {
		return imco_code_3;
	}

	public void setImco_code_3(String imco_code_3) {
		this.imco_code_3 = imco_code_3;
	}
	@AuditLoggable(fieldName = "UNNO 3", displayName = "UNNO 3")
	public String getUnno_3() {
		return unno_3;
	}

	public void setUnno_3(String unno_3) {
		this.unno_3 = unno_3;
	}
	@AuditLoggable(fieldName = "REEFER SET TEMP", displayName = "REEFER SET TEMP")
	public String getReefer_set_temp() {
		return reefer_set_temp;
	}

	public void setReefer_set_temp(String reefer_set_temp) {
		this.reefer_set_temp = reefer_set_temp;
	}
	@AuditLoggable(fieldName = "UNIT OF TEMP", displayName = "UNIT OF TEMP")
	public String getUnit_of_temp() {
		return unit_of_temp;
	}

	public void setUnit_of_temp(String unit_of_temp) {
		this.unit_of_temp = unit_of_temp;
	}
	@AuditLoggable(fieldName = "OUT OF GUAGE IND", displayName = "OUT OF GUAGE IND")
	public String getOut_of_guage_ind() {
		return out_of_guage_ind;
	}

	public void setOut_of_guage_ind(String out_of_guage_ind) {
		this.out_of_guage_ind = out_of_guage_ind;
	}
	@AuditLoggable(fieldName = "Over Height", displayName = "Over Height")
	public String getOver_height() {
		return over_height;
	}

	public void setOver_height(String over_height) {
		this.over_height = over_height;
	}
	@AuditLoggable(fieldName = "Over width left", displayName = "Over width left")
	public String getOver_width_left() {
		return over_width_left;
	}

	public void setOver_width_left(String over_width_left) {
		this.over_width_left = over_width_left;
	}
	@AuditLoggable(fieldName = "Over width right", displayName = "Over width right")
	public String getOver_width_right() {
		return over_width_right;
	}

	public void setOver_width_right(String over_width_right) {
		this.over_width_right = over_width_right;
	}
	@AuditLoggable(fieldName = "Over length front", displayName = "Over length front")
	public String getOver_length_front() {
		return over_length_front;
	}

	public void setOver_length_front(String over_length_front) {
		this.over_length_front = over_length_front;
	}
	@AuditLoggable(fieldName = "Over length back", displayName = "Over length back")
	public String getOver_length_back() {
		return over_length_back;
	}

	public void setOver_length_back(String over_length_back) {
		this.over_length_back = over_length_back;
	}
	@AuditLoggable(fieldName = "Bill of loading", displayName = "Bill of loading")
	public String getBill_of_loading() {
		return bill_of_loading;
	}

	public void setBill_of_loading(String bill_of_loading) {
		this.bill_of_loading = bill_of_loading;
	}
	@AuditLoggable(fieldName = "Shipper Name", displayName = "Shipper Name")
	public String getShipper_name() {
		return shipper_name;
	}

	public void setShipper_name(String shipper_name) {
		this.shipper_name = shipper_name;
	}
	@AuditLoggable(fieldName = "Shipper Address", displayName = "Shipper Address")
	public String getShipper_adddress() {
		return shipper_adddress;
	}

	public void setShipper_adddress(String shipper_adddress) {
		this.shipper_adddress = shipper_adddress;
	}
	@AuditLoggable(fieldName = "Consignee Name", displayName = "Consignee Name")
	public String getConsignee_name() {
		return consignee_name;
	}

	public void setConsignee_name(String consignee_name) {
		this.consignee_name = consignee_name;
	}
	@AuditLoggable(fieldName = "Consignee Address", displayName = "Consignee Address")
	public String getConsignee_address() {
		return consignee_address;
	}

	public void setConsignee_address(String consignee_address) {
		this.consignee_address = consignee_address;
	}
	@AuditLoggable(fieldName = "Norify Name", displayName = "Norify Name")
	public String getNorify_name() {
		return norify_name;
	}

	public void setNorify_name(String norify_name) {
		this.norify_name = norify_name;
	}
	@AuditLoggable(fieldName = "Norify Address", displayName = "Norify Address")
	public String getNotify_address() {
		return notify_address;
	}

	public void setNotify_address(String notify_address) {
		this.notify_address = notify_address;
	}
	@AuditLoggable(fieldName = "Marks Number", displayName = "Marks Number")
	public String getMasrks_numer() {
		return masrks_numer;
	}

	public void setMasrks_numer(String masrks_numer) {
		this.masrks_numer = masrks_numer;
	}
	@AuditLoggable(fieldName = "Commodity Desc", displayName = "Commodity Desc")
	public String getCommodity_desc() {
		return commodity_desc;
	}

	public void setCommodity_desc(String commodity_desc) {
		this.commodity_desc = commodity_desc;
	}
	@AuditLoggable(fieldName = "Tare Weight", displayName = "Tare Weight")
	public String getTare_weight() {
		return tare_weight;
	}

	public void setTare_weight(String tare_weight) {
		this.tare_weight = tare_weight;
	}
	@AuditLoggable(fieldName = "Size Type", displayName = "Size Type")
	public String getSize_type() {
		return size_type;
	}

	public void setSize_type(String size_type) {
		this.size_type = size_type;
	}
	@AuditLoggable(fieldName = "Cargo Consign Weight", displayName = "Cargo Consign Weight")
	public String getCargo_consign_weiht() {
		return cargo_consign_weiht;
	}

	public void setCargo_consign_weiht(String cargo_consign_weiht) {
		this.cargo_consign_weiht = cargo_consign_weiht;
	}
	@AuditLoggable(fieldName = "Created By", displayName = "Created By")
	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}
	@AuditLoggable(fieldName = "Ex Voyage", displayName = "Ex Voyage")
	public String getAgent_voyage_number() {
		return agent_voyage_number;
	}

	public void setAgent_voyage_number(String agent_voyage_number) {
		this.agent_voyage_number = agent_voyage_number;
	}
	@AuditLoggable(fieldName = "Rotation No", displayName = "Rotation No")
	public String getRotation_number() {
		return rotation_number;
	}

	public void setRotation_number(String rotation_number) {
		this.rotation_number = rotation_number;
	}
	@AuditLoggable(fieldName = "File name", displayName = "File name")
	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}
	@AuditLoggable(fieldName = "Created Dt", displayName = "Created Dt")
	public String getCreated_dt() {
		return created_dt;
	}

	public void setCreated_dt(String created_dt) {
		this.created_dt = created_dt;
	}
	@AuditLoggable(fieldName = "Line Code", displayName = "Line Code")
	public String getLine_code() {
		return line_code;
	}

	public void setLine_code(String line_code) {
		this.line_code = line_code;
	}
	@AuditLoggable(fieldName = "Voyage Agent Code", displayName = "Voyage Agent Code")
	public String getVoyage_agent_code() {
		return voyage_agent_code;
	}

	public void setVoyage_agent_code(String voyage_agent_code) {
		this.voyage_agent_code = voyage_agent_code;
	}
	@AuditLoggable(fieldName = "Vessel Name", displayName = "Vessel Name")
	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	@AuditLoggable(fieldName = "Port Code Dis", displayName = "Port Code Dis")
	public String getPort_code_dis() {
		return port_code_dis;
	}

	public void setPort_code_dis(String port_code_dis) {
		this.port_code_dis = port_code_dis;
	}
	@AuditLoggable(fieldName = "Exp arrive Date", displayName = "Exp arrive Date")
	public String getExp_arrive_date() {
		return exp_arrive_date;
	}

	public void setExp_arrive_date(String exp_arrive_date) {
		this.exp_arrive_date = exp_arrive_date;
	}
	@AuditLoggable(fieldName = "Mess Type", displayName = "Mess Type")
	public String getMess_type() {
		return mess_type;
	}

	public void setMess_type(String mess_type) {
		this.mess_type = mess_type;
	}
	@AuditLoggable(fieldName = "no_of_instalment", displayName = "no_of_instalment")
	public String getNo_of_instalment() {
		return no_of_instalment;
	}

	public void setNo_of_instalment(String no_of_instalment) {
		this.no_of_instalment = no_of_instalment;
	}

	public String getFile_name() {
		return file_name;
	}

	public void setFile_name(String file_name) {
		this.file_name = file_name;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}
	@AuditLoggable(fieldName = "containerNo", displayName = "containerNo")
	public String getContainerNo() {
		return containerNo;
	}

	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}
	@AuditLoggable(fieldName = "load_vessel", displayName = "load_vessel")
	public String getLoad_vessel() {
		return load_vessel;
	}

	public void setLoad_vessel(String load_vessel) {
		this.load_vessel = load_vessel;
	}
	@AuditLoggable(fieldName = "load_rotation", displayName = "load_rotation")
	public String getLoad_rotation() {
		return load_rotation;
	}

	public void setLoad_rotation(String load_rotation) {
		this.load_rotation = load_rotation;
	}
	@AuditLoggable(fieldName = "remarks", displayName = "remarks")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	@AuditLoggable(fieldName = "Payer id", displayName = "Payer id")
	public String getPayer_id() {
		return payer_id;
	}

	public void setPayer_id(String payer_id) {
		this.payer_id = payer_id;
	}
	@AuditLoggable(fieldName = "Sub Slot", displayName = "Sub Slot")
	public String getSub_slot() {
		return sub_slot;
	}

	public void setSub_slot(String sub_slot) {
		this.sub_slot = sub_slot;
	}
	@AuditLoggable(fieldName = "TS THC PAYER", displayName = "TS THC PAYER")
	public String getTs_thc_payer() {
		return ts_thc_payer;
	}

	public void setTs_thc_payer(String ts_thc_payer) {
		this.ts_thc_payer = ts_thc_payer;
	}
	@AuditLoggable(fieldName = "Acknowledge", displayName = "Acknowledge")
	public String getAcknowledge() {
		return acknowledge;
	}

	public void setAcknowledge(String acknowledge) {
		this.acknowledge = acknowledge;
	}
	@AuditLoggable(fieldName = "MRN NO", displayName = "MRN NO")
	public String getMrn_No() {
		return mrn_No;
	}

	public void setMrn_No(String mrn_No) {
		this.mrn_No = mrn_No;
	}
	@AuditLoggable(fieldName = "StackUsage Type", displayName = "StackUsage Type")
	public String getStackusgtype() {
		return stackusgtype;
	}

	public void setStackusgtype(String stackusgtype) {
		this.stackusgtype = stackusgtype;
	}
	@AuditLoggable(fieldName = "Origin Port Iso", displayName = "Origin Port Iso")
	public String getOrigin_port_iso() {
		return origin_port_iso;
	}

	public void setOrigin_port_iso(String origin_port_iso) {
		this.origin_port_iso = origin_port_iso;
	}
	@AuditLoggable(fieldName = "Load Port Iso", displayName = "Load Port Iso")
	public String getLoad_port_iso() {
		return load_port_iso;
	}

	public void setLoad_port_iso(String load_port_iso) {
		this.load_port_iso = load_port_iso;
	}
	@AuditLoggable(fieldName = "POT1 Iso", displayName = "POT1 Iso")
	public String getPot1_iso() {
		return pot1_iso;
	}

	public void setPot1_iso(String pot1_iso) {
		this.pot1_iso = pot1_iso;
	}
	@AuditLoggable(fieldName = "POT2 Iso", displayName = "POT2 Iso")
	public String getPot2_iso() {
		return pot2_iso;
	}

	public void setPot2_iso(String pot2_iso) {
		this.pot2_iso = pot2_iso;
	}
	@AuditLoggable(fieldName = "POT3 Iso", displayName = "POT3 Iso")
	public String getPot3_iso() {
		return pot3_iso;
	}

	public void setPot3_iso(String pot3_iso) {
		this.pot3_iso = pot3_iso;
	}
	@AuditLoggable(fieldName = "DEST port Iso", displayName = "DEST port Iso")
	public String getDestination_port_iso() {
		return destination_port_iso;
	}

	public void setDestination_port_iso(String destination_port_iso) {
		this.destination_port_iso = destination_port_iso;
	}
	@AuditLoggable(fieldName = "Agent name", displayName = "Agent name")
	public String getAgent_name() {
		return agent_name;
	}

	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}
	@AuditLoggable(fieldName = "Contact", displayName = "Contact")
	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}
	@AuditLoggable(fieldName = "Agent Email", displayName = "Agent Email")
	public String getAgent_email() {
		return agent_email;
	}

	public void setAgent_email(String agent_email) {
		this.agent_email = agent_email;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getBookingAgent() {
		return bookingAgent;
	}

	public void setBookingAgent(String bookingAgent) {
		this.bookingAgent = bookingAgent;
	}

	public List<CAransDischargeLoadDtlBean> getSubTdlCaList() {
		return subTdlCaList;
	}

	public void setSubTdlCaList(List<CAransDischargeLoadDtlBean> subTdlCaList) {
		this.subTdlCaList = subTdlCaList;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getMloId() {
		return mloId;
	}

	public void setMloId(String mloId) {
		this.mloId = mloId;
	}

	public String getStackUsageCaDtlId() {
		return stackUsageCaDtlId;
	}

	public void setStackUsageCaDtlId(String stackUsageCaDtlId) {
		this.stackUsageCaDtlId = stackUsageCaDtlId;
	}

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	public String getThcPayerCode() {
		return thcPayerCode;
	}

	public void setThcPayerCode(String thcPayerCode) {
		this.thcPayerCode = thcPayerCode;
	}

	public int getOog20Tdl() {
		return oog20Tdl;
	}

	public void setOog20Tdl(int oog20Tdl) {
		this.oog20Tdl = oog20Tdl;
	}

	public int getOog40Tdl() {
		return oog40Tdl;
	}

	public void setOog40Tdl(int oog40Tdl) {
		this.oog40Tdl = oog40Tdl;
	}

	public String getOutoflstcntr() {
		return outoflstcntr;
	}

	public void setOutoflstcntr(String outoflstcntr) {
		this.outoflstcntr = outoflstcntr;
	}

	public String getSpecialRemarks() {
		return specialRemarks;
	}

	public void setSpecialRemarks(String specialRemarks) {
		this.specialRemarks = specialRemarks;
	}

	public String getImco_code_4() {
		return imco_code_4;
	}

	public void setImco_code_4(String imco_code_4) {
		this.imco_code_4 = imco_code_4;
	}

	public String getUnno_4() {
		return unno_4;
	}

	public void setUnno_4(String unno_4) {
		this.unno_4 = unno_4;
	}

	public String getImco_code_5() {
		return imco_code_5;
	}

	public void setImco_code_5(String imco_code_5) {
		this.imco_code_5 = imco_code_5;
	}

	public String getUnno_5() {
		return unno_5;
	}

	public void setUnno_5(String unno_5) {
		this.unno_5 = unno_5;
	}

	public String getImco_code_6() {
		return imco_code_6;
	}

	public void setImco_code_6(String imco_code_6) {
		this.imco_code_6 = imco_code_6;
	}

	public String getUnno_6() {
		return unno_6;
	}

	public void setUnno_6(String unno_6) {
		this.unno_6 = unno_6;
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

	public String getModule() {
		return module;
	}

	public void setModule(String module) {
		this.module = module;
	}

	
	 

}
