package com.feedertech.salesmktg.reports.loadingUnitReport;

import com.feedertech.common.util.BasicResultBean;

public class LoadingUnitReportBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private String id;
	private String text;
	private String vessel;
	private String voyageNo;
	private String port;
	private String vessel_arrived_harbour;
	private String berthed;
	private String DEPARTURE_DT;
	private String hatch_cover_moves;
	private String GEAR_BOX;
	private String no_of_tugs;
	private Double tugs_For_Sailing;
	private Double LOAD_TONS;
	private Double DISCHARGE_TONS;
	private Double AMT_USD;
	private Double EXG_RATE;
	private Double LIGHT_DUES;
	private Double LIGHT_DUES_CARGO;
	private String OHTER_INFO;
	private String pol;
	private String pod;
	
	
//	For Report and List View ---- Booking V/S Rate Request Module
	
	private String mlo;
	private String fpod;
	private Integer twentygp;
	private Integer fortygp;
	private Integer fortyhc;
	private Integer fortyft;
	private Integer teus;
	private double weight;
	private double ofunit;
	private double reeferunit;
	private double dgunit;
	private double lssunit;
	private double ewriunit;
	
	private double ofmtwenty;
	private double ofmforty;
	private double ofmfortyfive;
	private double ofdtwenty;
	private double ofdforty;
	private double ofdfortyfive;
	
	private String filePath;
	private String fileName;
	private String bookdtlid;
	private String bookingdate;
	private String raterequestno;
	private String remarks;
	private String createdby; 
	

	private Integer m20;
	private Integer m40;
	private Integer m45;
	private Integer d20;
	private Integer d40;
	private Integer d45;
	private Integer r20;
	private Integer r40;
	private String status;
	private String generatedQuote;
	private Integer updateCount;
	
	
	public Integer getUpdateCount() {
		return updateCount;
	}

	public void setUpdateCount(Integer updateCount) {
		this.updateCount = updateCount;
	}

	public String getGeneratedQuote() {
		return generatedQuote;
	}

	public void setGeneratedQuote(String generatedQuote) {
		this.generatedQuote = generatedQuote;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getR20() {
		return r20;
	}

	public void setR20(Integer r20) {
		this.r20 = r20;
	}

	public Integer getR40() {
		return r40;
	}

	public void setR40(Integer r40) {
		this.r40 = r40;
	}

	public Integer getM20() {
		return m20;
	}

	public void setM20(Integer m20) {
		this.m20 = m20;
	}

	public Integer getM40() {
		return m40;
	}

	public void setM40(Integer m40) {
		this.m40 = m40;
	}

	public Integer getM45() {
		return m45;
	}

	public void setM45(Integer m45) {
		this.m45 = m45;
	}

	public Integer getD20() {
		return d20;
	}

	public void setD20(Integer d20) {
		this.d20 = d20;
	}

	public Integer getD40() {
		return d40;
	}

	public void setD40(Integer d40) {
		this.d40 = d40;
	}

	public Integer getD45() {
		return d45;
	}

	public void setD45(Integer d45) {
		this.d45 = d45;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public String getBookdtlid() {
		return bookdtlid;
	}

	public void setBookdtlid(String bookdtlid) {
		this.bookdtlid = bookdtlid;
	}

	public String getBookingdate() {
		return bookingdate;
	}

	public void setBookingdate(String bookingdate) {
		this.bookingdate = bookingdate;
	}

	public String getRaterequestno() {
		return raterequestno;
	}

	public void setRaterequestno(String raterequestno) {
		this.raterequestno = raterequestno;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public double getOfmtwenty() {
		return ofmtwenty;
	}

	public void setOfmtwenty(double ofmtwenty) {
		this.ofmtwenty = ofmtwenty;
	}

	public double getOfmforty() {
		return ofmforty;
	}

	public void setOfmforty(double ofmforty) {
		this.ofmforty = ofmforty;
	}

	public double getOfmfortyfive() {
		return ofmfortyfive;
	}

	public void setOfmfortyfive(double ofmfortyfive) {
		this.ofmfortyfive = ofmfortyfive;
	}

	public double getOfdtwenty() {
		return ofdtwenty;
	}

	public void setOfdtwenty(double ofdtwenty) {
		this.ofdtwenty = ofdtwenty;
	}

	public double getOfdforty() {
		return ofdforty;
	}

	public void setOfdforty(double ofdforty) {
		this.ofdforty = ofdforty;
	}

	public double getOfdfortyfive() {
		return ofdfortyfive;
	}

	public void setOfdfortyfive(double ofdfortyfive) {
		this.ofdfortyfive = ofdfortyfive;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public Integer getTwentygp() {
		return twentygp;
	}

	public void setTwentygp(Integer twentygp) {
		this.twentygp = twentygp;
	}

	public Integer getFortygp() {
		return fortygp;
	}

	public void setFortygp(Integer fortygp) {
		this.fortygp = fortygp;
	}

	public Integer getFortyhc() {
		return fortyhc;
	}

	public void setFortyhc(Integer fortyhc) {
		this.fortyhc = fortyhc;
	}

	public Integer getFortyft() {
		return fortyft;
	}

	public void setFortyft(Integer fortyft) {
		this.fortyft = fortyft;
	}

	public Integer getTeus() {
		return teus;
	}

	public void setTeus(Integer teus) {
		this.teus = teus;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public double getOfunit() {
		return ofunit;
	}

	public void setOfunit(double ofunit) {
		this.ofunit = ofunit;
	}

	public double getReeferunit() {
		return reeferunit;
	}

	public void setReeferunit(double reeferunit) {
		this.reeferunit = reeferunit;
	}

	public double getDgunit() {
		return dgunit;
	}

	public void setDgunit(double dgunit) {
		this.dgunit = dgunit;
	}

	public double getLssunit() {
		return lssunit;
	}

	public void setLssunit(double lssunit) {
		this.lssunit = lssunit;
	}

	public double getEwriunit() {
		return ewriunit;
	}

	public void setEwriunit(double ewriunit) {
		this.ewriunit = ewriunit;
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

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getVessel_arrived_harbour() {
		return vessel_arrived_harbour;
	}

	public void setVessel_arrived_harbour(String vessel_arrived_harbour) {
		this.vessel_arrived_harbour = vessel_arrived_harbour;
	}

	public String getBerthed() {
		return berthed;
	}

	public void setBerthed(String berthed) {
		this.berthed = berthed;
	}

	public String getDEPARTURE_DT() {
		return DEPARTURE_DT;
	}

	public void setDEPARTURE_DT(String dEPARTURE_DT) {
		DEPARTURE_DT = dEPARTURE_DT;
	}

	public String getHatch_cover_moves() {
		return hatch_cover_moves;
	}

	public void setHatch_cover_moves(String hatch_cover_moves) {
		this.hatch_cover_moves = hatch_cover_moves;
	}

	public String getGEAR_BOX() {
		return GEAR_BOX;
	}

	public void setGEAR_BOX(String gEAR_BOX) {
		GEAR_BOX = gEAR_BOX;
	}

	public String getNo_of_tugs() {
		return no_of_tugs;
	}

	public void setNo_of_tugs(String no_of_tugs) {
		this.no_of_tugs = no_of_tugs;
	}

	public Double getTugs_For_Sailing() {
		return tugs_For_Sailing;
	}

	public void setTugs_For_Sailing(Double tugs_For_Sailing) {
		this.tugs_For_Sailing = tugs_For_Sailing;
	}

	public Double getLOAD_TONS() {
		return LOAD_TONS;
	}

	public void setLOAD_TONS(Double lOAD_TONS) {
		LOAD_TONS = lOAD_TONS;
	}

	public Double getDISCHARGE_TONS() {
		return DISCHARGE_TONS;
	}

	public void setDISCHARGE_TONS(Double dISCHARGE_TONS) {
		DISCHARGE_TONS = dISCHARGE_TONS;
	}

	public Double getAMT_USD() {
		return AMT_USD;
	}

	public void setAMT_USD(Double aMT_USD) {
		AMT_USD = aMT_USD;
	}

	public Double getEXG_RATE() {
		return EXG_RATE;
	}

	public void setEXG_RATE(Double eXG_RATE) {
		EXG_RATE = eXG_RATE;
	}

	public Double getLIGHT_DUES() {
		return LIGHT_DUES;
	}

	public void setLIGHT_DUES(Double lIGHT_DUES) {
		LIGHT_DUES = lIGHT_DUES;
	}

	public Double getLIGHT_DUES_CARGO() {
		return LIGHT_DUES_CARGO;
	}

	public void setLIGHT_DUES_CARGO(Double lIGHT_DUES_CARGO) {
		LIGHT_DUES_CARGO = lIGHT_DUES_CARGO;
	}

	public String getOHTER_INFO() {
		return OHTER_INFO;
	}

	public void setOHTER_INFO(String oHTER_INFO) {
		OHTER_INFO = oHTER_INFO;
	}

}