package com.feedertech.mis.unfinisedvoyage;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class UnfinishedvoyageResultBean extends BasicResultBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String fileName;
	private String filePath;
	private List<UnfinishedvoyageBean> listBean;
	private List<UnfinishedvoyagecostBean> costBean;
	private List<UnfinishedvoyageBean> subReport;
	private List<UnfinishedvoyageBean> subReportrevenue;
	private List<UnfinishedvoyageBean> subReportcost;
	private List<UnfinishedvoyagecostBean> cost1Bean;
	private List<UnfinishedvoyagecostBean> subreportcossum;
	private String closeDate;
	
	private String month;
	 private String year;
	 private String company;
	 private String jvnumber;
	 private String closedate1;
		private String tillDate;
		private List<UnfinishedvoyagecostBean> subreportvlsfosum;
		private List<UnfinishedvoyagecostBean> subreportlsmgosum;
		private List<UnfinishedvoyagecostBean> subreportmgosum;
		private List<UnfinishedvoyagecostBean> subreportlsfosum;
		private List<UnfinishedvoyageResultBean> cmrevebill;
		private List<UnfinishedvoyageResultBean> cmreveaccu;
		private List<UnfinishedvoyageResultBean> dfcmrevebill;
		private List<UnfinishedvoyageResultBean> dfcmreveaccu;
	 
		 private List<UnfinishedvoyageResultBean> showyearandmonth = new ArrayList<>(); 
		 private String mmdisp;
		 private Double cmrevbill;
		 private Double cmrevaccu;
		 private Double dfcmrvebill;
		 private Double dfcmrveacc;
		 
		 private List<UnfinishedvoyageResultBean> chartercost;
		 private List<UnfinishedvoyageResultBean> bunker;
		 private List<UnfinishedvoyageResultBean> insurance;
		 private List<UnfinishedvoyageResultBean> portcost;
		 private List<UnfinishedvoyageResultBean> agencycost;
		 private List<UnfinishedvoyageResultBean> sharejv;
		 private List<UnfinishedvoyageResultBean> slocost;
		 
	
		    private List<UnfinishedvoyageResultBean> showContainerTable1 = new ArrayList<>();
		    
		    private List<UnfinishedvoyageResultBean> showContainerTable2 = new ArrayList<>();
		    
		    private List<UnfinishedvoyageResultBean> showContainerTable3 = new ArrayList<>();
		    
		    private List<UnfinishedvoyageResultBean> showContainerTable4 = new ArrayList<>();
		    
 private List<UnfinishedvoyageResultBean> showContainerTablecostcharter = new ArrayList<>();
		    
		    private List<UnfinishedvoyageResultBean> showContainerTablebunker = new ArrayList<>();
		    
		    private List<UnfinishedvoyageResultBean> showContainerTableport = new ArrayList<>();
		    
		    private List<UnfinishedvoyageResultBean> showContainerTableagency = new ArrayList<>();
		    
  private List<UnfinishedvoyageResultBean> showContainerTableinsurance = new ArrayList<>();
		    
		    private List<UnfinishedvoyageResultBean> showContainerTablesharejv = new ArrayList<>();
		    
		    private List<UnfinishedvoyageResultBean> showContainerTableslot = new ArrayList<>();
	
		    private Double charter_cost;
		    private Double bunkers;
		    private Double insurence;
		    private Double port_cost;
		    private Double agency_cost;
		    private Double sharejvs;
		    private Double slocosts;
 private boolean flag;
 private boolean revenueflag;







 public boolean isRevenueflag() {
 	return revenueflag;
 }
 public void setRevenueflag(boolean revenueflag) {
 	this.revenueflag = revenueflag;
 }		    

	

	public boolean isFlag() {
	return flag;
}
public void setFlag(boolean flag) {
	this.flag = flag;
}
	public Double getCharter_cost() {
				return charter_cost;
			}
			public void setCharter_cost(Double charter_cost) {
				this.charter_cost = charter_cost;
			}
			public Double getBunkers() {
				return bunkers;
			}
			public void setBunkers(Double bunkers) {
				this.bunkers = bunkers;
			}
			public Double getInsurence() {
				return insurence;
			}
			public void setInsurence(Double insurence) {
				this.insurence = insurence;
			}
			public Double getPort_cost() {
				return port_cost;
			}
			public void setPort_cost(Double port_cost) {
				this.port_cost = port_cost;
			}
			public Double getAgency_cost() {
				return agency_cost;
			}
			public void setAgency_cost(Double agency_cost) {
				this.agency_cost = agency_cost;
			}
			public Double getSharejvs() {
				return sharejvs;
			}
			public void setSharejvs(Double sharejvs) {
				this.sharejvs = sharejvs;
			}
			public Double getSlocosts() {
				return slocosts;
			}
			public void setSlocosts(Double slocosts) {
				this.slocosts = slocosts;
			}
	public List<UnfinishedvoyageResultBean> getShowContainerTablecostcharter() {
				return showContainerTablecostcharter;
			}
			public void setShowContainerTablecostcharter(List<UnfinishedvoyageResultBean> showContainerTablecostcharter) {
				this.showContainerTablecostcharter = showContainerTablecostcharter;
			}
			public List<UnfinishedvoyageResultBean> getShowContainerTablebunker() {
				return showContainerTablebunker;
			}
			public void setShowContainerTablebunker(List<UnfinishedvoyageResultBean> showContainerTablebunker) {
				this.showContainerTablebunker = showContainerTablebunker;
			}
			public List<UnfinishedvoyageResultBean> getShowContainerTableport() {
				return showContainerTableport;
			}
			public void setShowContainerTableport(List<UnfinishedvoyageResultBean> showContainerTableport) {
				this.showContainerTableport = showContainerTableport;
			}
			public List<UnfinishedvoyageResultBean> getShowContainerTableagency() {
				return showContainerTableagency;
			}
			public void setShowContainerTableagency(List<UnfinishedvoyageResultBean> showContainerTableagency) {
				this.showContainerTableagency = showContainerTableagency;
			}
			public List<UnfinishedvoyageResultBean> getShowContainerTableinsurance() {
				return showContainerTableinsurance;
			}
			public void setShowContainerTableinsurance(List<UnfinishedvoyageResultBean> showContainerTableinsurance) {
				this.showContainerTableinsurance = showContainerTableinsurance;
			}
			public List<UnfinishedvoyageResultBean> getShowContainerTablesharejv() {
				return showContainerTablesharejv;
			}
			public void setShowContainerTablesharejv(List<UnfinishedvoyageResultBean> showContainerTablesharejv) {
				this.showContainerTablesharejv = showContainerTablesharejv;
			}
			public List<UnfinishedvoyageResultBean> getShowContainerTableslot() {
				return showContainerTableslot;
			}
			public void setShowContainerTableslot(List<UnfinishedvoyageResultBean> showContainerTableslot) {
				this.showContainerTableslot = showContainerTableslot;
			}
	public List<UnfinishedvoyageResultBean> getChartercost() {
				return chartercost;
			}
			public void setChartercost(List<UnfinishedvoyageResultBean> chartercost) {
				this.chartercost = chartercost;
			}
			public List<UnfinishedvoyageResultBean> getBunker() {
				return bunker;
			}
			public void setBunker(List<UnfinishedvoyageResultBean> bunker) {
				this.bunker = bunker;
			}
			public List<UnfinishedvoyageResultBean> getInsurance() {
				return insurance;
			}
			public void setInsurance(List<UnfinishedvoyageResultBean> insurance) {
				this.insurance = insurance;
			}
			public List<UnfinishedvoyageResultBean> getPortcost() {
				return portcost;
			}
			public void setPortcost(List<UnfinishedvoyageResultBean> portcost) {
				this.portcost = portcost;
			}
			public List<UnfinishedvoyageResultBean> getAgencycost() {
				return agencycost;
			}
			public void setAgencycost(List<UnfinishedvoyageResultBean> agencycost) {
				this.agencycost = agencycost;
			}
			public List<UnfinishedvoyageResultBean> getSharejv() {
				return sharejv;
			}
			public void setSharejv(List<UnfinishedvoyageResultBean> sharejv) {
				this.sharejv = sharejv;
			}
			public List<UnfinishedvoyageResultBean> getSlocost() {
				return slocost;
			}
			public void setSlocost(List<UnfinishedvoyageResultBean> slocost) {
				this.slocost = slocost;
			}
	public List<UnfinishedvoyageResultBean> getShowContainerTable1() {
				return showContainerTable1;
			}
			public void setShowContainerTable1(List<UnfinishedvoyageResultBean> showContainerTable1) {
				this.showContainerTable1 = showContainerTable1;
			}
			public List<UnfinishedvoyageResultBean> getShowContainerTable2() {
				return showContainerTable2;
			}
			public void setShowContainerTable2(List<UnfinishedvoyageResultBean> showContainerTable2) {
				this.showContainerTable2 = showContainerTable2;
			}
			public List<UnfinishedvoyageResultBean> getShowContainerTable3() {
				return showContainerTable3;
			}
			public void setShowContainerTable3(List<UnfinishedvoyageResultBean> showContainerTable3) {
				this.showContainerTable3 = showContainerTable3;
			}
			public List<UnfinishedvoyageResultBean> getShowContainerTable4() {
				return showContainerTable4;
			}
			public void setShowContainerTable4(List<UnfinishedvoyageResultBean> showContainerTable4) {
				this.showContainerTable4 = showContainerTable4;
			}
	public Double getCmrevbill() {
			return cmrevbill;
		}
		public void setCmrevbill(Double cmrevbill) {
			this.cmrevbill = cmrevbill;
		}
		public Double getCmrevaccu() {
			return cmrevaccu;
		}
		public void setCmrevaccu(Double cmrevaccu) {
			this.cmrevaccu = cmrevaccu;
		}
		public Double getDfcmrvebill() {
			return dfcmrvebill;
		}
		public void setDfcmrvebill(Double dfcmrvebill) {
			this.dfcmrvebill = dfcmrvebill;
		}
		public Double getDfcmrveacc() {
			return dfcmrveacc;
		}
		public void setDfcmrveacc(Double dfcmrveacc) {
			this.dfcmrveacc = dfcmrveacc;
		}

	public String getMmdisp() {
			return mmdisp;
		}
		public void setMmdisp(String mmdisp) {
			this.mmdisp = mmdisp;
		}
	public List<UnfinishedvoyageResultBean> getShowyearandmonth() {
			return showyearandmonth;
		}
		public void setShowyearandmonth(List<UnfinishedvoyageResultBean> showyearandmonth) {
			this.showyearandmonth = showyearandmonth;
		}
	public List<UnfinishedvoyageResultBean> getCmrevebill() {
			return cmrevebill;
		}
		public void setCmrevebill(List<UnfinishedvoyageResultBean> cmrevebill) {
			this.cmrevebill = cmrevebill;
		}
		public List<UnfinishedvoyageResultBean> getCmreveaccu() {
			return cmreveaccu;
		}
		public void setCmreveaccu(List<UnfinishedvoyageResultBean> cmreveaccu) {
			this.cmreveaccu = cmreveaccu;
		}
		public List<UnfinishedvoyageResultBean> getDfcmrevebill() {
			return dfcmrevebill;
		}
		public void setDfcmrevebill(List<UnfinishedvoyageResultBean> dfcmrevebill) {
			this.dfcmrevebill = dfcmrevebill;
		}
		public List<UnfinishedvoyageResultBean> getDfcmreveaccu() {
			return dfcmreveaccu;
		}
		public void setDfcmreveaccu(List<UnfinishedvoyageResultBean> dfcmreveaccu) {
			this.dfcmreveaccu = dfcmreveaccu;
		}
	public List<UnfinishedvoyagecostBean> getSubreportvlsfosum() {
			return subreportvlsfosum;
		}
		public void setSubreportvlsfosum(List<UnfinishedvoyagecostBean> subreportvlsfosum) {
			this.subreportvlsfosum = subreportvlsfosum;
		}
		public List<UnfinishedvoyagecostBean> getSubreportlsmgosum() {
			return subreportlsmgosum;
		}
		public void setSubreportlsmgosum(List<UnfinishedvoyagecostBean> subreportlsmgosum) {
			this.subreportlsmgosum = subreportlsmgosum;
		}
		public List<UnfinishedvoyagecostBean> getSubreportmgosum() {
			return subreportmgosum;
		}
		public void setSubreportmgosum(List<UnfinishedvoyagecostBean> subreportmgosum) {
			this.subreportmgosum = subreportmgosum;
		}
		public List<UnfinishedvoyagecostBean> getSubreportlsfosum() {
			return subreportlsfosum;
		}
		public void setSubreportlsfosum(List<UnfinishedvoyagecostBean> subreportlsfosum) {
			this.subreportlsfosum = subreportlsfosum;
		}
	public List<UnfinishedvoyagecostBean> getSubreportcossum() {
			return subreportcossum;
		}
		public void setSubreportcossum(List<UnfinishedvoyagecostBean> subreportcossum) {
			this.subreportcossum = subreportcossum;
		}
	public String getTillDate() {
			return tillDate;
		}
		public void setTillDate(String tillDate) {
			this.tillDate = tillDate;
		}
	public String getClosedate1() {
		return closedate1;
	}
	public void setClosedate1(String closedate1) {
		this.closedate1 = closedate1;
	}
	 
	 
	 
	
	
	

	
	public List<UnfinishedvoyagecostBean> getCost1Bean() {
		return cost1Bean;
	}
	public void setCost1Bean(List<UnfinishedvoyagecostBean> cost1Bean) {
		this.cost1Bean = cost1Bean;
	}
	public String getJvnumber() {
		return jvnumber;
	}
	public void setJvnumber(String jvnumber) {
		this.jvnumber = jvnumber;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public List<UnfinishedvoyageBean> getSubReportrevenue() {
		return subReportrevenue;
	}
	public void setSubReportrevenue(List<UnfinishedvoyageBean> subReportrevenue) {
		this.subReportrevenue = subReportrevenue;
	}
	public List<UnfinishedvoyageBean> getSubReportcost() {
		return subReportcost;
	}
	public void setSubReportcost(List<UnfinishedvoyageBean> subReportcost) {
		this.subReportcost = subReportcost;
	}
	public String getCloseDate() {
		return closeDate;
	}
	public void setCloseDate(String closeDate) {
		this.closeDate = closeDate;
	}
	public List<UnfinishedvoyageBean> getSubReport() {
		return subReport;
	}
	public void setSubReport(List<UnfinishedvoyageBean> subReport) {
		this.subReport = subReport;
	}
	public List<UnfinishedvoyageBean> getListBean() {
		return listBean;
	}
	public void setListBean(List<UnfinishedvoyageBean> listBean) {
		this.listBean = listBean;
	}
	
	
	public List<UnfinishedvoyagecostBean> getCostBean() {
		return costBean;
	}
	public void setCostBean(List<UnfinishedvoyagecostBean> costBean) {
		this.costBean = costBean;
	}
	
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	
	
	

}

