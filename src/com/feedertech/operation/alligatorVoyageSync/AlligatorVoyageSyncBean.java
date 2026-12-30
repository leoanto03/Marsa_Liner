package com.feedertech.operation.alligatorVoyageSync;

import java.util.List;

public class AlligatorVoyageSyncBean {

	private String voywithbound;
    private String voy;
    private String vessel_id;
    private String vessel_name;
    private String sector_id;
    private String eta;
    private String gfsFromport;
    private Integer port_sequence;
    private String from_port_id;
    private String rotation_no;
    private String etd;
    private Integer stay_hrs;
    private Double speed;
    private Integer steaming_hour;
    private String call_id;
    private Integer agency_charges;
    private Integer port_charges;
    private Integer stay_hrs_con;
    private Integer steaming_cont_hour;
    private String to_port_id;
    private Integer stay_min;
    private Integer steaming_min;
    private Integer steaming_cont_min;
    private Integer berth_hour;
    private Integer berth_min;
    private String is_next_voyage;
    private Integer out_value;
    private Double zone_value;
    private String leg_dec;
    private String sch_start_date;
    private String sch_end_date;
    private String activity_code;
    private String third_party;
    private String created_by;
    private String created_date;
    private String status;
    private String company_wise;
    private String vessel_optr;
    private String vsl_operation_flag;
    private String proforma_port_cost;
    private Integer chater_hire_cost;
    private Integer total_agency_cost;
    private Integer misc_cost;
    private Integer other_expanses;
    private Integer proforma_investment;
    private String fo_rvbunker_cost;
    private String go_rvbunker_cost;
    private String reason;
    private String proforma_days;
    private String charter_liability;
    private String awrp;
    private String add_comm;
    private String ewri;
    private String proforma_hours;
    private String proforma_mins;
    private String mktg_flag;
    private String nextsector_id;
    private String vlsfo_rvbunker_cost;
    private String lsmgo_rvbunker_cost;
    private String bound;
    private String voyageWithBound;
    private Integer rowIndex;
    private Boolean success;
    
    private List<AlligatorVoyageSyncBean> excludeList; 
    
    
    
	public List<AlligatorVoyageSyncBean> getExcludeList() {
		return excludeList;
	}
	public void setExcludeList(List<AlligatorVoyageSyncBean> excludeList) {
		this.excludeList = excludeList;
	}
	public Integer getRowIndex() {
		return rowIndex;
	}
	public void setRowIndex(Integer rowIndex) {
		this.rowIndex = rowIndex;
	}
	public String getVoyageWithBound() {
		return voyageWithBound;
	}
	public void setVoyageWithBound(String voyageWithBound) {
		this.voyageWithBound = voyageWithBound;
	}
	public String getVoywithbound() {
		return voywithbound;
	}
	public void setVoywithbound(String voywithbound) {
		this.voywithbound = voywithbound;
	}
	public String getVoy() {
		return voy;
	}
	public void setVoy(String voy) {
		this.voy = voy;
	}
	public String getVessel_id() {
		return vessel_id;
	}
	public void setVessel_id(String vessel_id) {
		this.vessel_id = vessel_id;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getSector_id() {
		return sector_id;
	}
	public void setSector_id(String sector_id) {
		this.sector_id = sector_id;
	}
	public String getEta() {
		return eta;
	}
	public void setEta(String eta) {
		this.eta = eta;
	}
	public String getGfsFromport() {
		return gfsFromport;
	}
	public void setGfsFromport(String gfsFromport) {
		this.gfsFromport = gfsFromport;
	}
	public Integer getPort_sequence() {
		return port_sequence;
	}
	public void setPort_sequence(Integer port_sequence) {
		this.port_sequence = port_sequence;
	}
	public String getFrom_port_id() {
		return from_port_id;
	}
	public void setFrom_port_id(String from_port_id) {
		this.from_port_id = from_port_id;
	}
	public String getRotation_no() {
		return rotation_no;
	}
	public void setRotation_no(String rotation_no) {
		this.rotation_no = rotation_no;
	}
	public String getEtd() {
		return etd;
	}
	public void setEtd(String etd) {
		this.etd = etd;
	}
	public Integer getStay_hrs() {
		return stay_hrs;
	}
	public void setStay_hrs(Integer stay_hrs) {
		this.stay_hrs = stay_hrs;
	}
	public Double getSpeed() {
		return speed;
	}
	public void setSpeed(Double speed) {
		this.speed = speed;
	}
	public Integer getSteaming_hour() {
		return steaming_hour;
	}
	public void setSteaming_hour(Integer steaming_hour) {
		this.steaming_hour = steaming_hour;
	}
	public String getCall_id() {
		return call_id;
	}
	public void setCall_id(String call_id) {
		this.call_id = call_id;
	}
	public Integer getAgency_charges() {
		return agency_charges;
	}
	public void setAgency_charges(Integer agency_charges) {
		this.agency_charges = agency_charges;
	}
	public Integer getPort_charges() {
		return port_charges;
	}
	public void setPort_charges(Integer port_charges) {
		this.port_charges = port_charges;
	}
	public Integer getStay_hrs_con() {
		return stay_hrs_con;
	}
	public void setStay_hrs_con(Integer stay_hrs_con) {
		this.stay_hrs_con = stay_hrs_con;
	}
	public Integer getSteaming_cont_hour() {
		return steaming_cont_hour;
	}
	public void setSteaming_cont_hour(Integer steaming_cont_hour) {
		this.steaming_cont_hour = steaming_cont_hour;
	}
	public String getTo_port_id() {
		return to_port_id;
	}
	public void setTo_port_id(String to_port_id) {
		this.to_port_id = to_port_id;
	}
	public Integer getStay_min() {
		return stay_min;
	}
	public void setStay_min(Integer stay_min) {
		this.stay_min = stay_min;
	}
	public Integer getSteaming_min() {
		return steaming_min;
	}
	public void setSteaming_min(Integer steaming_min) {
		this.steaming_min = steaming_min;
	}
	public Integer getSteaming_cont_min() {
		return steaming_cont_min;
	}
	public void setSteaming_cont_min(Integer steaming_cont_min) {
		this.steaming_cont_min = steaming_cont_min;
	}
	public Integer getBerth_hour() {
		return berth_hour;
	}
	public void setBerth_hour(Integer berth_hour) {
		this.berth_hour = berth_hour;
	}
	public Integer getBerth_min() {
		return berth_min;
	}
	public void setBerth_min(Integer berth_min) {
		this.berth_min = berth_min;
	}
	public String getIs_next_voyage() {
		return is_next_voyage;
	}
	public void setIs_next_voyage(String is_next_voyage) {
		this.is_next_voyage = is_next_voyage;
	}
	public Integer getOut_value() {
		return out_value;
	}
	public void setOut_value(Integer out_value) {
		this.out_value = out_value;
	}
	public Double getZone_value() {
		return zone_value;
	}
	public void setZone_value(Double zone_value) {
		this.zone_value = zone_value;
	}
	public String getLeg_dec() {
		return leg_dec;
	}
	public void setLeg_dec(String leg_dec) {
		this.leg_dec = leg_dec;
	}
	public String getSch_start_date() {
		return sch_start_date;
	}
	public void setSch_start_date(String sch_start_date) {
		this.sch_start_date = sch_start_date;
	}
	public String getSch_end_date() {
		return sch_end_date;
	}
	public void setSch_end_date(String sch_end_date) {
		this.sch_end_date = sch_end_date;
	}
	public String getActivity_code() {
		return activity_code;
	}
	public void setActivity_code(String activity_code) {
		this.activity_code = activity_code;
	}
	public String getThird_party() {
		return third_party;
	}
	public void setThird_party(String third_party) {
		this.third_party = third_party;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public String getCreated_date() {
		return created_date;
	}
	public void setCreated_date(String created_date) {
		this.created_date = created_date;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCompany_wise() {
		return company_wise;
	}
	public void setCompany_wise(String company_wise) {
		this.company_wise = company_wise;
	}
	public String getVessel_optr() {
		return vessel_optr;
	}
	public void setVessel_optr(String vessel_optr) {
		this.vessel_optr = vessel_optr;
	}
	public String getVsl_operation_flag() {
		return vsl_operation_flag;
	}
	public void setVsl_operation_flag(String vsl_operation_flag) {
		this.vsl_operation_flag = vsl_operation_flag;
	}
	public String getProforma_port_cost() {
		return proforma_port_cost;
	}
	public void setProforma_port_cost(String proforma_port_cost) {
		this.proforma_port_cost = proforma_port_cost;
	}
	public Integer getChater_hire_cost() {
		return chater_hire_cost;
	}
	public void setChater_hire_cost(Integer chater_hire_cost) {
		this.chater_hire_cost = chater_hire_cost;
	}
	public Integer getTotal_agency_cost() {
		return total_agency_cost;
	}
	public void setTotal_agency_cost(Integer total_agency_cost) {
		this.total_agency_cost = total_agency_cost;
	}
	public Integer getMisc_cost() {
		return misc_cost;
	}
	public void setMisc_cost(Integer misc_cost) {
		this.misc_cost = misc_cost;
	}
	public Integer getOther_expanses() {
		return other_expanses;
	}
	public void setOther_expanses(Integer other_expanses) {
		this.other_expanses = other_expanses;
	}
	public Integer getProforma_investment() {
		return proforma_investment;
	}
	public void setProforma_investment(Integer proforma_investment) {
		this.proforma_investment = proforma_investment;
	}
	public String getFo_rvbunker_cost() {
		return fo_rvbunker_cost;
	}
	public void setFo_rvbunker_cost(String fo_rvbunker_cost) {
		this.fo_rvbunker_cost = fo_rvbunker_cost;
	}
	public String getGo_rvbunker_cost() {
		return go_rvbunker_cost;
	}
	public void setGo_rvbunker_cost(String go_rvbunker_cost) {
		this.go_rvbunker_cost = go_rvbunker_cost;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getProforma_days() {
		return proforma_days;
	}
	public void setProforma_days(String proforma_days) {
		this.proforma_days = proforma_days;
	}
	public String getCharter_liability() {
		return charter_liability;
	}
	public void setCharter_liability(String charter_liability) {
		this.charter_liability = charter_liability;
	}
	public String getAwrp() {
		return awrp;
	}
	public void setAwrp(String awrp) {
		this.awrp = awrp;
	}
	public String getAdd_comm() {
		return add_comm;
	}
	public void setAdd_comm(String add_comm) {
		this.add_comm = add_comm;
	}
	public String getEwri() {
		return ewri;
	}
	public void setEwri(String ewri) {
		this.ewri = ewri;
	}
	public String getProforma_hours() {
		return proforma_hours;
	}
	public void setProforma_hours(String proforma_hours) {
		this.proforma_hours = proforma_hours;
	}
	public String getProforma_mins() {
		return proforma_mins;
	}
	public void setProforma_mins(String proforma_mins) {
		this.proforma_mins = proforma_mins;
	}
	public String getMktg_flag() {
		return mktg_flag;
	}
	public void setMktg_flag(String mktg_flag) {
		this.mktg_flag = mktg_flag;
	}
	public String getNextsector_id() {
		return nextsector_id;
	}
	public void setNextsector_id(String nextsector_id) {
		this.nextsector_id = nextsector_id;
	}
	public String getVlsfo_rvbunker_cost() {
		return vlsfo_rvbunker_cost;
	}
	public void setVlsfo_rvbunker_cost(String vlsfo_rvbunker_cost) {
		this.vlsfo_rvbunker_cost = vlsfo_rvbunker_cost;
	}
	public String getLsmgo_rvbunker_cost() {
		return lsmgo_rvbunker_cost;
	}
	public void setLsmgo_rvbunker_cost(String lsmgo_rvbunker_cost) {
		this.lsmgo_rvbunker_cost = lsmgo_rvbunker_cost;
	}
	public String getBound() {
		return bound;
	}
	public void setBound(String bound) {
		this.bound = bound;
	}
	public Boolean getSuccess() {
		return success;
	}
	public void setSuccess(Boolean success) {
		this.success = success;
	}
	    
	    
}
