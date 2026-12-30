package com.feedertech.operation.report.longTermScheduleReport;

import java.util.List;

public class LongTermScheduleReportBean {
	
	
	private String fromDate;
	private String toDate;
	private String userId;

	private String sector;
	private  String vessel;
	private String voyage;
	private String pol;
	private String pod;
	private String customer;
	
	private String serviceHub;
	private String mktgflag;

	private String id;
	private String text;
	private String portSeqid;
	private String options;
	private List<String> polList;
	private List<String> podList;
	private List<String> sectorList;
	
	private String voyage_id;
	private String to_port;
	private String berth_no;
	private String no_of_tugs;
	private String  vessel_arrived_harbour;
	private String  vessel_pilot_station;
	private String  anchored;
	private String  pilot_on_board;
	private String  berthed;
	
	private String  draff_fwd;
	private String vessel_master_name;
	

	private String  draff_aft; 
	private String etd;
	private String sailing_delay_hrs; 
	private String  sailing_delay_min;
	private String sailing_delay_sec;
	private String  vessel_related_delay_hrs;
	private String  vessel_related_delay_min; 
	private String  vessel_related_delay_sec; 
	private String  port_sequence;
	private String  tdr_remarks;
	private String  portcall_remarks;
	private String comments;
	private String  created_by; 
	private String created_date;
	private String  tug_berthing_hrs;
	private String anchored_away; 
	private String tug_1_hour;
	private String tug_1_min;
	private String  tug_2_hour; 
	private String  tug_2_min;
	private String   tug_3_hour;
	private String tug_3_min; 
	private String tug_4_hour; 
	private String  tug_4_min;
	private String pilot_away;
	private String pilot_hrs;
	
	private boolean success;

	private String lpod;
	private String lpol;
	private Integer lt20;
	private Integer lt40;
	private Integer dt20;
	private Integer dt40;

	// Publish & Send Mail: V / H = Long Term Schedule vertical / horizontal, VP = Vessel Position
	private String reportOption;
	// Y = separate (sheet per service), N = consolidated
	private String reportType;
	private List<String> mailIds;






	public String getReportOption() {
		return reportOption;
	}
	public void setReportOption(String reportOption) {
		this.reportOption = reportOption;
	}
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
	public List<String> getMailIds() {
		return mailIds;
	}
	public void setMailIds(List<String> mailIds) {
		this.mailIds = mailIds;
	}
	public Integer getLt20() {
		return lt20;
	}
	public void setLt20(Integer lt20) {
		this.lt20 = lt20;
	}
	public Integer getLt40() {
		return lt40;
	}
	public void setLt40(Integer lt40) {
		this.lt40 = lt40;
	}
	public Integer getDt20() {
		return dt20;
	}
	public void setDt20(Integer dt20) {
		this.dt20 = dt20;
	}
	public Integer getDt40() {
		return dt40;
	}
	public void setDt40(Integer dt40) {
		this.dt40 = dt40;
	}
	public String getLpod() {
		return lpod;
	}
	public void setLpod(String lpod) {
		this.lpod = lpod;
	}
	public String getLpol() {
		return lpol;
	}
	public void setLpol(String lpol) {
		this.lpol = lpol;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getVessel_master_name() {
		return vessel_master_name;
	}
	public void setVessel_master_name(String vessel_master_name) {
		this.vessel_master_name = vessel_master_name;
	}
	public String getDraff_aft() {
		return draff_aft;
	}
	public void setDraff_aft(String draff_aft) {
		this.draff_aft = draff_aft;
	}
	public String getEtd() {
		return etd;
	}
	public void setEtd(String etd) {
		this.etd = etd;
	}
	public String getSailing_delay_hrs() {
		return sailing_delay_hrs;
	}
	public void setSailing_delay_hrs(String sailing_delay_hrs) {
		this.sailing_delay_hrs = sailing_delay_hrs;
	}
	public String getSailing_delay_min() {
		return sailing_delay_min;
	}
	public void setSailing_delay_min(String sailing_delay_min) {
		this.sailing_delay_min = sailing_delay_min;
	}
	public String getSailing_delay_sec() {
		return sailing_delay_sec;
	}
	public void setSailing_delay_sec(String sailing_delay_sec) {
		this.sailing_delay_sec = sailing_delay_sec;
	}
	public String getVessel_related_delay_hrs() {
		return vessel_related_delay_hrs;
	}
	public void setVessel_related_delay_hrs(String vessel_related_delay_hrs) {
		this.vessel_related_delay_hrs = vessel_related_delay_hrs;
	}
	public String getVessel_related_delay_min() {
		return vessel_related_delay_min;
	}
	public void setVessel_related_delay_min(String vessel_related_delay_min) {
		this.vessel_related_delay_min = vessel_related_delay_min;
	}
	public String getVessel_related_delay_sec() {
		return vessel_related_delay_sec;
	}
	public void setVessel_related_delay_sec(String vessel_related_delay_sec) {
		this.vessel_related_delay_sec = vessel_related_delay_sec;
	}
	public String getPort_sequence() {
		return port_sequence;
	}
	public void setPort_sequence(String port_sequence) {
		this.port_sequence = port_sequence;
	}
	public String getTdr_remarks() {
		return tdr_remarks;
	}
	public void setTdr_remarks(String tdr_remarks) {
		this.tdr_remarks = tdr_remarks;
	}
	public String getPortcall_remarks() {
		return portcall_remarks;
	}
	public void setPortcall_remarks(String portcall_remarks) {
		this.portcall_remarks = portcall_remarks;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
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
	public String getTug_berthing_hrs() {
		return tug_berthing_hrs;
	}
	public void setTug_berthing_hrs(String tug_berthing_hrs) {
		this.tug_berthing_hrs = tug_berthing_hrs;
	}
	public String getAnchored_away() {
		return anchored_away;
	}
	public void setAnchored_away(String anchored_away) {
		this.anchored_away = anchored_away;
	}
	public String getTug_1_hour() {
		return tug_1_hour;
	}
	public void setTug_1_hour(String tug_1_hour) {
		this.tug_1_hour = tug_1_hour;
	}
	public String getTug_1_min() {
		return tug_1_min;
	}
	public void setTug_1_min(String tug_1_min) {
		this.tug_1_min = tug_1_min;
	}
	public String getTug_2_hour() {
		return tug_2_hour;
	}
	public void setTug_2_hour(String tug_2_hour) {
		this.tug_2_hour = tug_2_hour;
	}
	public String getTug_2_min() {
		return tug_2_min;
	}
	public void setTug_2_min(String tug_2_min) {
		this.tug_2_min = tug_2_min;
	}
	public String getTug_3_hour() {
		return tug_3_hour;
	}
	public void setTug_3_hour(String tug_3_hour) {
		this.tug_3_hour = tug_3_hour;
	}
	public String getTug_3_min() {
		return tug_3_min;
	}
	public void setTug_3_min(String tug_3_min) {
		this.tug_3_min = tug_3_min;
	}
	public String getTug_4_hour() {
		return tug_4_hour;
	}
	public void setTug_4_hour(String tug_4_hour) {
		this.tug_4_hour = tug_4_hour;
	}
	public String getTug_4_min() {
		return tug_4_min;
	}
	public void setTug_4_min(String tug_4_min) {
		this.tug_4_min = tug_4_min;
	}
	public String getPilot_away() {
		return pilot_away;
	}
	public void setPilot_away(String pilot_away) {
		this.pilot_away = pilot_away;
	}
	public String getPilot_hrs() {
		return pilot_hrs;
	}
	public void setPilot_hrs(String pilot_hrs) {
		this.pilot_hrs = pilot_hrs;
	}
	public String getVessel_arrived_harbour() {
		return vessel_arrived_harbour;
	}
	public void setVessel_arrived_harbour(String vessel_arrived_harbour) {
		this.vessel_arrived_harbour = vessel_arrived_harbour;
	}
	public String getVessel_pilot_station() {
		return vessel_pilot_station;
	}
	public void setVessel_pilot_station(String vessel_pilot_station) {
		this.vessel_pilot_station = vessel_pilot_station;
	}
	public String getAnchored() {
		return anchored;
	}
	public void setAnchored(String anchored) {
		this.anchored = anchored;
	}
	public String getPilot_on_board() {
		return pilot_on_board;
	}
	public void setPilot_on_board(String pilot_on_board) {
		this.pilot_on_board = pilot_on_board;
	}
	public String getBerthed() {
		return berthed;
	}
	public void setBerthed(String berthed) {
		this.berthed = berthed;
	}
	public String getDraff_fwd() {
		return draff_fwd;
	}
	public void setDraff_fwd(String draff_fwd) {
		this.draff_fwd = draff_fwd;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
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
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getServiceHub() {
		return serviceHub;
	}
	public void setServiceHub(String serviceHub) {
		this.serviceHub = serviceHub;
	}
	public String getMktgflag() {
		return mktgflag;
	}
	public void setMktgflag(String mktgflag) {
		this.mktgflag = mktgflag;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getPortSeqid() {
		return portSeqid;
	}
	public void setPortSeqid(String portSeqid) {
		this.portSeqid = portSeqid;
	}
	public String getOptions() {
		return options;
	}
	public void setOptions(String options) {
		this.options = options;
	}
	public List<String> getPolList() {
		return polList;
	}
	public void setPolList(List<String> polList) {
		this.polList = polList;
	}
	public List<String> getPodList() {
		return podList;
	}
	public void setPodList(List<String> podList) {
		this.podList = podList;
	}
	public List<String> getSectorList() {
		return sectorList;
	}
	public void setSectorList(List<String> sectorList) {
		this.sectorList = sectorList;
	}
	public String getVoyage_id() {
		return voyage_id;
	}
	public void setVoyage_id(String voyage_id) {
		this.voyage_id = voyage_id;
	}
	public String getTo_port() {
		return to_port;
	}
	public void setTo_port(String to_port) {
		this.to_port = to_port;
	}
	public String getBerth_no() {
		return berth_no;
	}
	public void setBerth_no(String berth_no) {
		this.berth_no = berth_no;
	}
	public String getNo_of_tugs() {
		return no_of_tugs;
	}
	public void setNo_of_tugs(String no_of_tugs) {
		this.no_of_tugs = no_of_tugs;
	}
	
	
	
}
