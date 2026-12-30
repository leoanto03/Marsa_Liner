package com.feedertech.salesmktg.btlreports;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "performance_tracker", formCode = "F3849")
public class BtLReportsBean {

    private String vesselName;
	private String vesselId;
    private String eta;
    private String pol;
    private String bsa;
    private String tonnage;
    private String destination;
    private String teus;
    private String tons;
    private String createdBy;
    private String createdDate;
    private String voyageNo;
    private String serviceId;
    private String modifieddate;

   	private Double btf_teus;
    private Double btf_tons;   
    private String pod;
    private String fpod;
    
 // NEW FIELDS FROM UI
    private String trade;
    private String sales_remarks;
    private Double ff_teus_pct;  // Using Double because UI sends percentages like "21.52"
    private Double ff_tons_pct;

  
    
//    private Double ff_teus_pct;
//    private Double ff_tons_pct;
    
    @AuditLoggable(fieldName = "trade", displayName = "Trade")
    public String getTrade() {
		return trade;
	}

	public void setTrade(String trade) {
		this.trade = trade;
	}

	@AuditLoggable(fieldName = "sales_remarks", displayName = "Sales Remarks")
	public String getSales_remarks() {
		return sales_remarks;
	}

	public void setSales_remarks(String sales_remarks) {
		this.sales_remarks = sales_remarks;
	}

	@AuditLoggable(fieldName = "ff_teus_pct", displayName = "FF TEUs %")
	public Double getFf_teus_pct() {
		return ff_teus_pct;
	}

	public void setFf_teus_pct(Double ff_teus_pct) {
		this.ff_teus_pct = ff_teus_pct;
	}

	@AuditLoggable(fieldName = "ff_tons_pct", displayName = "FF Tons %")
	public Double getFf_tons_pct() {
		return ff_tons_pct;
	}

	public void setFf_tons_pct(Double ff_tons_pct) {
		this.ff_tons_pct = ff_tons_pct;
	}






	// -------- PROJECTION --------
    private Integer projection_20ft;

    @AuditLoggable(fieldName = "projection_20rf", displayName = "Projection 20RF")
	public Integer getProjection_20rf() {
		return projection_20rf;
	}

	public void setProjection_20rf(Integer projection_20rf) {
		this.projection_20rf = projection_20rf;
	}

	@AuditLoggable(fieldName = "booking_20rf", displayName = "Booking 20RF")
	public Integer getBooking_20rf() {
		return booking_20rf;
	}

	public void setBooking_20rf(Integer booking_20rf) {
		this.booking_20rf = booking_20rf;
	}

	@AuditLoggable(fieldName = "loading_20rf", displayName = "Loading 20RF")
	public Integer getLoading_20rf() {
		return loading_20rf;
	}

	public void setLoading_20rf(Integer loading_20rf) {
		this.loading_20rf = loading_20rf;
	}




	private Integer projection_40ft;
    private Integer projection_20rf;
    private Integer projection_40rf;
    private Integer projection_teus;
    private String projectionTonnage;

    // -------- BOOKING --------
    private Integer booking_20ft;
    private Integer booking_40ft;
    private Integer booking_20rf;
    private Integer booking_40rf;
    private Integer booking_teus;
    private String bookingTonnage;

    // -------- LOADING --------
    private Integer loading_20ft;
    private Integer loading_40ft;
    private Integer loading_20rf;
    private Integer loading_40rf;
    private Integer loading_teus;
    private String loadingTonnage;

    // -------- VARIANCE --------
    private Integer bsaProjectionVariance;
    private Integer bsaBookingVariance;
    private Integer bsaLoadingVariance;
    private Integer btlVsFore;

    // -------- BTL --------
    private Integer btlTeu;
    private String btlTonnage;


	private Integer btl_proj_teu;
    private Integer btl_proj_ton;
    
    private String principleRemarks;
    private String frontLineRemarks;

    private Integer btl_id;
    
    private Integer tracker_id;
    
    private String voyageId;
    private String voyage;
    private String vesselCode;
    
    private String etb;

	private String ets;
	
	private String berthingHour;

	private String berthingMin;

	private String berthingTime;

	private String portHour;

	private String portMin;

	private String distance;

	private String speed;

	private String steamingHour;

	private String steamingMin;

	private String remark;

	private String flag;

	private String voyageIdentity;

	private String voyageStatus;

	private String approvedBy;

	private String publishedBy;

	private String terminalCode;

	private String dateOfStatus;

	private String voyageFlag;
	
	private String schStartDate;
	
	private String schEndDate;
	
	private String hidePortFlag;
	
	private boolean hidePort;
	
	private Boolean sendmail;
	
	private Integer outValue;
	
	private Double zoneValue;
	
	private String leg;
	private String startPort;
	private Integer portSequence;
	private String endPort;

	private String instruction;
	private String headerBsa;

	@AuditLoggable(fieldName = "instruction", displayName = "Instruction")
	public String getInstruction() {
		return instruction;
	}

	public void setInstruction(String instruction) {
		this.instruction = instruction;
	}

	@AuditLoggable(fieldName = "headerBsa", displayName = "Header BSA")
	public String getHeaderBsa() {
		return headerBsa;
	}

	public void setHeaderBsa(String headerBsa) {
		this.headerBsa = headerBsa;
	}
	
	@AuditLoggable(fieldName = "etb", displayName = "ETB")
	public String getEtb() {
		return etb;
	}
	public void setEtb(String etb) {
		this.etb = etb;
	}
	
	@AuditLoggable(fieldName = "ets", displayName = "ETS")
	public String getEts() {
		return ets;
	}
	public void setEts(String ets) {
		this.ets = ets;
	}
	

    // -------- GETTERS & SETTERS --------
	
	@AuditLoggable(fieldName = "vesselId", displayName = "Vessel ID")
	public String getVesselId() {
		return vesselId;
	}
	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}
	
	 @AuditLoggable(fieldName = "projection_20ft", displayName = "Projection 20FT")
    public Integer getProjection_20ft() {
        return projection_20ft;
    }
    public void setProjection_20ft(Integer projection_20ft) {
        this.projection_20ft = projection_20ft;
    }

    @AuditLoggable(fieldName = "projection_40ft", displayName = "Projection 40FT")
    public Integer getProjection_40ft() {
        return projection_40ft;
    }
    public void setProjection_40ft(Integer projection_40ft) {
        this.projection_40ft = projection_40ft;
    }

    @AuditLoggable(fieldName = "projection_40rf", displayName = "Projection 40RF")
    public Integer getProjection_40rf() {
        return projection_40rf;
    }
    public void setProjection_40rf(Integer projection_40rf) {
        this.projection_40rf = projection_40rf;
    }

    @AuditLoggable(fieldName = "projection_teus", displayName = "Projection TEUs")
    public Integer getProjection_teus() {
        return projection_teus;
    }
    public void setProjection_teus(Integer projection_teus) {
        this.projection_teus = projection_teus;
    }

    @AuditLoggable(fieldName = "projectionTonnage", displayName = "Projection Tonnage")
    public String getProjectionTonnage() {
        return projectionTonnage;
    }
    public void setProjectionTonnage(String projectionTonnage) {
        this.projectionTonnage = projectionTonnage;
    }

    @AuditLoggable(fieldName = "booking_20ft", displayName = "Booking 20FT")
    public Integer getBooking_20ft() {
        return booking_20ft;
    }
    public void setBooking_20ft(Integer booking_20ft) {
        this.booking_20ft = booking_20ft;
    }

    @AuditLoggable(fieldName = "booking_40ft", displayName = "Booking 40FT")
    public Integer getBooking_40ft() {
        return booking_40ft;
    }
    public void setBooking_40ft(Integer booking_40ft) {
        this.booking_40ft = booking_40ft;
    }

    @AuditLoggable(fieldName = "booking_40rf", displayName = "Booking 40RF")
    public Integer getBooking_40rf() {
        return booking_40rf;
    }
    public void setBooking_40rf(Integer booking_40rf) {
        this.booking_40rf = booking_40rf;
    }

    @AuditLoggable(fieldName = "booking_teus", displayName = "Booking TEUs")
    public Integer getBooking_teus() {
        return booking_teus;
    }
    public void setBooking_teus(Integer booking_teus) {
        this.booking_teus = booking_teus;
    }

    @AuditLoggable(fieldName = "bookingTonnage", displayName = "Booking Tonnage")
    public String getBookingTonnage() {
        return bookingTonnage;
    }
    public void setBookingTonnage(String bookingTonnage) {
        this.bookingTonnage = bookingTonnage;
    }

    @AuditLoggable(fieldName = "loading_20ft", displayName = "Loading 20FT")
    public Integer getLoading_20ft() {
        return loading_20ft;
    }
    public void setLoading_20ft(Integer loading_20ft) {
        this.loading_20ft = loading_20ft;
    }

    @AuditLoggable(fieldName = "loading_40ft", displayName = "Loading 40FT")
    public Integer getLoading_40ft() {
        return loading_40ft;
    }
    public void setLoading_40ft(Integer loading_40ft) {
        this.loading_40ft = loading_40ft;
    }

    @AuditLoggable(fieldName = "loading_40rf", displayName = "Loading 40RF")
    public Integer getLoading_40rf() {
        return loading_40rf;
    }
    public void setLoading_40rf(Integer loading_40rf) {
        this.loading_40rf = loading_40rf;
    }

    @AuditLoggable(fieldName = "loading_teus", displayName = "Loading TEUs")
    public Integer getLoading_teus() {
        return loading_teus;
    }
    public void setLoading_teus(Integer loading_teus) {
        this.loading_teus = loading_teus;
    }

    @AuditLoggable(fieldName = "loadingTonnage", displayName = "Loading Tonnage")
    public String getLoadingTonnage() {
        return loadingTonnage;
    }
    public void setLoadingTonnage(String loadingTonnage) {
        this.loadingTonnage = loadingTonnage;
    }
    @AuditLoggable(fieldName = "bsaProjectionVariance", displayName = "BSA Projection Variance")
    public Integer getBsaProjectionVariance() {
        return bsaProjectionVariance;
    }
    public void setBsaProjectionVariance(Integer bsaProjectionVariance) {
        this.bsaProjectionVariance = bsaProjectionVariance;
    }

    @AuditLoggable(fieldName = "bsaBookingVariance", displayName = "BSA Booking Variance")
    public Integer getBsaBookingVariance() {
        return bsaBookingVariance;
    }
    public void setBsaBookingVariance(Integer bsaBookingVariance) {
        this.bsaBookingVariance = bsaBookingVariance;
    }

    @AuditLoggable(fieldName = "bsaLoadingVariance", displayName = "BSA Loading Variance")
    public Integer getBsaLoadingVariance() {
        return bsaLoadingVariance;
    }
    public void setBsaLoadingVariance(Integer bsaLoadingVariance) {
        this.bsaLoadingVariance = bsaLoadingVariance;
    }

    @AuditLoggable(fieldName = "btlTeu", displayName = "BTL TEU")
    public Integer getBtlTeu() {
        return btlTeu;
    }
    public void setBtlTeu(Integer btlTeu) {
        this.btlTeu = btlTeu;
    }

    @AuditLoggable(fieldName = "btlTonnage", displayName = "BTL Tonnage")
    public String getBtlTonnage() {
        return btlTonnage;
    }
    public void setBtlTonnage(String btlTonnage) {
        this.btlTonnage = btlTonnage;
    }

    @AuditLoggable(fieldName = "principleRemarks", displayName = "Principle Remarks")
    public String getPrincipleRemarks() {
        return principleRemarks;
    }
    public void setPrincipleRemarks(String principleRemarks) {
        this.principleRemarks = principleRemarks;
    }

    @AuditLoggable(fieldName = "frontLineRemarks", displayName = "Front Line Remarks")
    public String getFrontLineRemarks() {
        return frontLineRemarks;
    }
    public void setFrontLineRemarks(String frontLineRemarks) {
        this.frontLineRemarks = frontLineRemarks;
    }

    @AuditLoggable(fieldName = "btl_id", displayName = "BTL ID")
    public Integer getBtl_id() {
        return btl_id;
    }
    public void setBtl_id(Integer btl_id) {
        this.btl_id = btl_id;
    }

    @AuditLoggable(fieldName = "vesselName", displayName = "Vessel Name")
    public String getVesselName() {
        return vesselName;
    }
    public void setVesselName(String vesselName) {
        this.vesselName = vesselName;
    }

    @AuditLoggable(fieldName = "eta", displayName = "ETA")
    public String getEta() {
        return eta;
    }
    public void setEta(String eta) {
        this.eta = eta;
    }
    
    @AuditLoggable(fieldName = "pol", displayName = "POL")
    public String getPol() {
        return pol;
    }
    public void setPol(String pol) {
        this.pol = pol;
    }

    @AuditLoggable(fieldName = "bsa", displayName = "BSA")
    public String getBsa() {
        return bsa;
    }
    public void setBsa(String bsa) {
        this.bsa = bsa;
    }

    @AuditLoggable(fieldName = "tonnage", displayName = "Tonnage")
    public String getTonnage() {
        return tonnage;
    }
    public void setTonnage(String tonnage) {
        this.tonnage = tonnage;
    }

    @AuditLoggable(fieldName = "destination", displayName = "Destination")
    public String getDestination() {
        return destination;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }

    @AuditLoggable(fieldName = "teus", displayName = "TEUs")
    public String getTeus() {
        return teus;
    }
    public void setTeus(String teus) {
        this.teus = teus;
    }

    @AuditLoggable(fieldName = "tons", displayName = "Tons")
    public String getTons() {
        return tons;
    }
    public void setTons(String tons) {
        this.tons = tons;
    }

    @AuditLoggable(fieldName = "createdBy", displayName = "Created By")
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

    @AuditLoggable(fieldName = "voyageNo", displayName = "Voyage No")
    public String getVoyageNo() {
        return voyageNo;
    }
    public void setVoyageNo(String voyageNo) {
        this.voyageNo = voyageNo;
    }

    @AuditLoggable(fieldName = "serviceId", displayName = "Service ID")
    public String getServiceId() {
        return serviceId;
    }
    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public String getModifieddate() {
        return modifieddate;
    }
    public void setModifieddate(String modifieddate) {
        this.modifieddate = modifieddate;
    }
    
    @AuditLoggable(fieldName = "voyageId", displayName = "Voyage ID")
	public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	@AuditLoggable(fieldName = "vesselCode", displayName = "Vessel Code")
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	
	@AuditLoggable(fieldName = "berthingHour", displayName = "Berthing Hour")
	public String getBerthingHour() {
		return berthingHour;
	}
	public void setBerthingHour(String berthingHour) {
		this.berthingHour = berthingHour;
	}
	public String getBerthingMin() {
		return berthingMin;
	}
	public void setBerthingMin(String berthingMin) {
		this.berthingMin = berthingMin;
	}
	public String getBerthingTime() {
		return berthingTime;
	}
	public void setBerthingTime(String berthingTime) {
		this.berthingTime = berthingTime;
	}
	public String getPortHour() {
		return portHour;
	}
	public void setPortHour(String portHour) {
		this.portHour = portHour;
	}
	public String getPortMin() {
		return portMin;
	}
	public void setPortMin(String portMin) {
		this.portMin = portMin;
	}
	public String getDistance() {
		return distance;
	}
	public void setDistance(String distance) {
		this.distance = distance;
	}
	public String getSpeed() {
		return speed;
	}
	public void setSpeed(String speed) {
		this.speed = speed;
	}
	public String getSteamingHour() {
		return steamingHour;
	}
	public void setSteamingHour(String steamingHour) {
		this.steamingHour = steamingHour;
	}
	public String getSteamingMin() {
		return steamingMin;
	}
	public void setSteamingMin(String steamingMin) {
		this.steamingMin = steamingMin;
	}
	
	@AuditLoggable(fieldName = "remark", displayName = "Remark")
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	@AuditLoggable(fieldName = "flag", displayName = "Flag")
	public String getFlag() {
		return flag;
	}
	public void setFlag(String flag) {
		this.flag = flag;
	}
	public String getVoyageIdentity() {
		return voyageIdentity;
	}
	public void setVoyageIdentity(String voyageIdentity) {
		this.voyageIdentity = voyageIdentity;
	}
	public String getVoyageStatus() {
		return voyageStatus;
	}
	public void setVoyageStatus(String voyageStatus) {
		this.voyageStatus = voyageStatus;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public String getPublishedBy() {
		return publishedBy;
	}
	public void setPublishedBy(String publishedBy) {
		this.publishedBy = publishedBy;
	}
	public String getTerminalCode() {
		return terminalCode;
	}
	public void setTerminalCode(String terminalCode) {
		this.terminalCode = terminalCode;
	}
	public String getDateOfStatus() {
		return dateOfStatus;
	}
	public void setDateOfStatus(String dateOfStatus) {
		this.dateOfStatus = dateOfStatus;
	}
	public String getVoyageFlag() {
		return voyageFlag;
	}
	public void setVoyageFlag(String voyageFlag) {
		this.voyageFlag = voyageFlag;
	}
	public String getSchStartDate() {
		return schStartDate;
	}
	public void setSchStartDate(String schStartDate) {
		this.schStartDate = schStartDate;
	}
	public String getSchEndDate() {
		return schEndDate;
	}
	public void setSchEndDate(String schEndDate) {
		this.schEndDate = schEndDate;
	}
	public String getHidePortFlag() {
		return hidePortFlag;
	}
	public void setHidePortFlag(String hidePortFlag) {
		this.hidePortFlag = hidePortFlag;
	}
	public boolean isHidePort() {
		return hidePort;
	}
	public void setHidePort(boolean hidePort) {
		this.hidePort = hidePort;
	}
	public Boolean getSendmail() {
		return sendmail;
	}
	public void setSendmail(Boolean sendmail) {
		this.sendmail = sendmail;
	}
	
	public Integer getOutValue() {
		return outValue;
	}
	public void setOutValue(Integer outValue) {
		this.outValue = outValue;
	}
	public Double getZoneValue() {
		return zoneValue;
	}
	public void setZoneValue(Double zoneValue) {
		this.zoneValue = zoneValue;
	}
	public String getLeg() {
		return leg;
	}
	public void setLeg(String leg) {
		this.leg = leg;
	}
	
	@AuditLoggable(fieldName = "startPort", displayName = "Start Port")
	public String getStartPort() {
		return startPort;
	}
	public void setStartPort(String startPort) {
		this.startPort = startPort;
	}
	
	@AuditLoggable(fieldName = "endPort", displayName = "End Port")
	public String getEndPort() {
		return endPort;
	}
	public void setEndPort(String endPort) {
		this.endPort = endPort;
	}

//    public Integer getProjection_r20() {
//		return projection_r20;
//	}
//	public void setProjection_r20(Integer projection_r20) {
//		this.projection_r20 = projection_r20;
//	}
//	public Integer getBooking_r20() {
//		return booking_r20;
//	}
//	public void setBooking_r20(Integer booking_r20) {
//		this.booking_r20 = booking_r20;
//	}
//	public Integer getLoading_r20() {
//		return loading_r20;
//	}
//	public void setLoading_r20(Integer loading_r20) {
//		this.loading_r20 = loading_r20;
//	}
	
	 @AuditLoggable(fieldName = "btf_teus", displayName = "BTF TEUs")
	 public Double getBtf_teus() {
			return btf_teus;
		}
		public void setBtf_teus(Double btf_teus) {
			this.btf_teus = btf_teus;
		}
		
		@AuditLoggable(fieldName = "btf_tons", displayName = "BTF Tons")
		public Double getBtf_tons() {
			return btf_tons;
		}
		public void setBtf_tons(Double btf_tons) {
			this.btf_tons = btf_tons;
		}
		
		  @AuditLoggable(fieldName = "btl_proj_teu", displayName = "BTL Projection TEU")
	    public Integer getBtl_proj_teu() {
			return btl_proj_teu;
		}

		public void setBtl_proj_teu(Integer btl_proj_teu) {
			this.btl_proj_teu = btl_proj_teu;
		}



		
		private String cell_notes; 
//
//	    // 2. The existing map we discussed
    private Map<String, Object> notes = new HashMap<>();
//
	    public String getCell_notes() { return cell_notes; }
	    public void setCell_notes(String cell_notes) { this.cell_notes = cell_notes; }

	    @JsonAnyGetter
	    public Map<String, Object> getNotes() { return notes; }
	    
	    @JsonAnySetter
	    public void addNote(String key, Object value) { this.notes.put(key, value); }
		
		
		public void setNotes(Map<String, Object> notes) {
			this.notes = notes;
		}

	    @AuditLoggable(fieldName = "btl_proj_ton", displayName = "BTL Projection Ton")
		public Integer getBtl_proj_ton() {
			return btl_proj_ton;
		}

		public void setBtl_proj_ton(Integer btl_proj_ton) {
			this.btl_proj_ton = btl_proj_ton;
		}

		@AuditLoggable(fieldName = "voyage", displayName = "Voyage")
		public String getVoyage() {
			return voyage;
		}

		public void setVoyage(String voyage) {
			this.voyage = voyage;
		}

		@AuditLoggable(fieldName = "portSequence", displayName = "Port Sequence")
		public Integer getPortSequence() {
			return portSequence;
		}

		public void setPortSequence(Integer portSequence) {
			this.portSequence = portSequence;
		}

		@AuditLoggable(fieldName = "tracker_id", displayName = "Tracker ID")
		public Integer getTracker_id() {
			return tracker_id;
		}

		public void setTracker_id(Integer tracker_id) {
			this.tracker_id = tracker_id;
		}
		
		private String country;
		private List<String> polList;
		private List<String> voyageList;
		
		 @AuditLoggable(fieldName = "country", displayName = "Country")
	    public String getCountry() {
			return country;
		}
 
		public void setCountry(String country) {
			this.country = country;
		}
 
		@AuditLoggable(fieldName = "polList", displayName = "POL List")
		public List<String> getPolList() {
			return polList;
		}
 
		public void setPolList(List<String> polList) {
			this.polList = polList;
		}

		@AuditLoggable(fieldName = "voyageList", displayName = "Voyage List")
		public List<String> getVoyageList() {
			return voyageList;
		}

		public void setVoyageList(List<String> voyageList) {
			this.voyageList = voyageList;
		}

		@AuditLoggable(fieldName = "btlVsFore", displayName = "BTL Vs Forecast")
		public Integer getBtlVsFore() {
			return btlVsFore;
		}

		public void setBtlVsFore(Integer btlVsFore) {
			this.btlVsFore = btlVsFore;
		}

		@AuditLoggable(fieldName = "pod", displayName = "POD")
		public String getPod() {
			return pod;
		}

		public void setPod(String pod) {
			this.pod = pod;
		}

		@AuditLoggable(fieldName = "fpod", displayName = "FPOD")
		public String getFpod() {
			return fpod;
		}

		public void setFpod(String fpod) {
			this.fpod = fpod;
		}

		// List-screen completeness counters, populated only by trackerlist(). Not columns
		// of performance_tracker, so deliberately not @AuditLoggable.
		private Integer polCount;
		private Integer bsaPolCount;
		private Integer btlPolCount;

		public Integer getPolCount() {
			return polCount;
		}

		public void setPolCount(Integer polCount) {
			this.polCount = polCount;
		}

		public Integer getBsaPolCount() {
			return bsaPolCount;
		}

		public void setBsaPolCount(Integer bsaPolCount) {
			this.bsaPolCount = bsaPolCount;
		}

		public Integer getBtlPolCount() {
			return btlPolCount;
		}

		public void setBtlPolCount(Integer btlPolCount) {
			this.btlPolCount = btlPolCount;
		}

		// Comma-separated load ports with nothing entered yet, for the list tooltip.
		private String bsaMissingPols;
		private String btlMissingPols;

		public String getBsaMissingPols() {
			return bsaMissingPols;
		}

		public void setBsaMissingPols(String bsaMissingPols) {
			this.bsaMissingPols = bsaMissingPols;
		}

		public String getBtlMissingPols() {
			return btlMissingPols;
		}

		public void setBtlMissingPols(String btlMissingPols) {
			this.btlMissingPols = btlMissingPols;
		}

}
