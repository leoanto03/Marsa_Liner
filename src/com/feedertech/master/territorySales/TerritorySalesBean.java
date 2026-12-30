package com.feedertech.master.territorySales;


import java.util.HashMap;
import java.util.List;
import java.util.Map;




public class TerritorySalesBean {
	private List<LocalDtlBean> localDtl;
	private List<TerritorySalesBean> localDtlDRY;
	private List<TerritorySalesBean> localDtlReefer;
	
	private List<TerritorySalesBean> lTerritorySalesBean;

	
	private List<TerritorySalesBean> localDtlTotal;
	
	private List<TerritorySalesBean> localDtlCountryTotal;
	
	private List<TerritorySalesBean> localDtlPortTotal;
	
	private List<TerritorySalesBean> lBCRegionWiseList;
	
	private List<TerritorySalesBean> lBCCountryWiseList;
	
	
	private TerritorySalesBean lBCRegionWiseBean ;
	
	private TerritorySalesBean budgetCreationResult;
	
	private TerritorySalesBean budgetOutlookBean;
	
	private TerritorySalesBean allocationTotalBean;
	
     private List<TerritorySalesBean> lbudgetOutlookList;
	

	private List<LocalDtlBean> podList;
	
	private List<LocalDtlBean> podList1;
	
	private Map<String, List<LocalDtlBean>> outLookMapForTerritory;
	
	private List<Map<String, Object>> outlookPodList;
	
	
	private String Territory_Allocation_code;
	
	
	
	public String getTerritory_Allocation_code() {
		return Territory_Allocation_code;
	}
	public void setTerritory_Allocation_code(String territory_Allocation_code) {
		Territory_Allocation_code = territory_Allocation_code;
	}
	public TerritorySalesBean getAllocationTotalBean() {
		return allocationTotalBean;
	}
	public void setAllocationTotalBean(TerritorySalesBean allocationTotalBean) {
		this.allocationTotalBean = allocationTotalBean;
	}
	public List<Map<String, Object>> getOutlookPodList() {
		return outlookPodList;
	}
	public void setOutlookPodList(List<Map<String, Object>> outlookPodList) {
		this.outlookPodList = outlookPodList;
	}
	public Map<String, List<LocalDtlBean>> getOutLookMapForTerritory() {
		return outLookMapForTerritory;
	}
	public void setOutLookMapForTerritory(Map<String, List<LocalDtlBean>> outLookMapForTerritory) {
		this.outLookMapForTerritory = outLookMapForTerritory;
	}
	public List<TerritorySalesBean> getLbudgetOutlookList() {
		return lbudgetOutlookList;
	}
	public void setLbudgetOutlookList(List<TerritorySalesBean> lbudgetOutlookList) {
		this.lbudgetOutlookList = lbudgetOutlookList;
	}
	
	
	public TerritorySalesBean getBudgetOutlookBean() {
		return budgetOutlookBean;
	}
	public void setBudgetOutlookBean(TerritorySalesBean budgetOutlookBean) {
		this.budgetOutlookBean = budgetOutlookBean;
	}
	public TerritorySalesBean getBudgetCreationResult() {
		return budgetCreationResult;
	}
	public void setBudgetCreationResult(TerritorySalesBean budgetCreationResult) {
		this.budgetCreationResult = budgetCreationResult;
	}
	public TerritorySalesBean getlBCRegionWiseBean() {
		return lBCRegionWiseBean;
	}
	public void setlBCRegionWiseBean(TerritorySalesBean lBCRegionWiseBean) {
		this.lBCRegionWiseBean = lBCRegionWiseBean;
	}
	public TerritorySalesBean getlBCCountryWiseBean() {
		return lBCCountryWiseBean;
	}
	public void setlBCCountryWiseBean(TerritorySalesBean lBCCountryWiseBean) {
		this.lBCCountryWiseBean = lBCCountryWiseBean;
	}
	public TerritorySalesBean getlBCPortWiseBean() {
		return lBCPortWiseBean;
	}
	public void setlBCPortWiseBean(TerritorySalesBean lBCPortWiseBean) {
		this.lBCPortWiseBean = lBCPortWiseBean;
	}
	private TerritorySalesBean lBCCountryWiseBean ;
	
	private TerritorySalesBean lBCPortWiseBean ;
	
	public List<TerritorySalesBean> getlBCRegionWiseList() {
		return lBCRegionWiseList;
	}
	public void setlBCRegionWiseList(List<TerritorySalesBean> lBCRegionWiseList) {
		this.lBCRegionWiseList = lBCRegionWiseList;
	}
	public List<TerritorySalesBean> getlBCCountryWiseList() {
		return lBCCountryWiseList;
	}
	public void setlBCCountryWiseList(List<TerritorySalesBean> lBCCountryWiseList) {
		this.lBCCountryWiseList = lBCCountryWiseList;
	}
	public List<TerritorySalesBean> getlBCPortWiseList() {
		return lBCPortWiseList;
	}
	public void setlBCPortWiseList(List<TerritorySalesBean> lBCPortWiseList) {
		this.lBCPortWiseList = lBCPortWiseList;
	}
	private List<TerritorySalesBean> lBCPortWiseList;
	
	public List<TerritorySalesBean> getLocalDtlCountryTotal() {
		return localDtlCountryTotal;
	}
	public void setLocalDtlCountryTotal(List<TerritorySalesBean> localDtlCountryTotal) {
		this.localDtlCountryTotal = localDtlCountryTotal;
	}
	public List<TerritorySalesBean> getLocalDtlTotal() {
		return localDtlTotal;
	}
	public void setLocalDtlTotal(List<TerritorySalesBean> localDtlTotal) {
		this.localDtlTotal = localDtlTotal;
	}
	private List<TerritorySalesBean> viewdtl;

	public List<TerritorySalesBean> getViewdtl() {
		return viewdtl;
	}
	public void setViewdtl(List<TerritorySalesBean> viewdtl) {
		this.viewdtl = viewdtl;
	}
	private List<TerritorySalesBean> monthlist;
	public List<TerritorySalesBean> getMonthlist() {
		return monthlist;
	}
	public void setMonthlist(List<TerritorySalesBean> monthlist) {
		this.monthlist = monthlist;
	}
	
	private Map<String, Object> monthslist;
	private int count;
	
	/*private List<Integer> monthslist;
	public List<Integer> getMonthslist() {
		return monthslist;
	}
	public void setMonthslist(ArrayList<Integer> monthsList2) {
		this.monthslist = monthsList2;
	}*/
	
	
	private String filename;
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	private String filepath;
	
	private String territorycode;

	private String uploaddt;
	
	private String slNo;
	private String territoryCode;
	private String territoryName;
	private String monthName;
	
	public String getTerritoryName() {
		return territoryName;
	}
	public void setTerritoryName(String territoryName) {
		this.territoryName = territoryName;
	}
	private String customerName;
	
	
	public String getSlNo() {
		return slNo;
	}
	public void setSlNo(String slNo) {
		this.slNo = slNo;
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
	public String getUploaddt() {
		return uploaddt;
	}
	public void setUploaddt(String uploaddt) {
		this.uploaddt = uploaddt;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	private String username;

	private String check;

	public Map<String, Object> getMonthslist() {
		return monthslist;
	}
	public void setMonthslist(Map<String, Object> monthslist) {
		this.monthslist = monthslist;
	}
	private String year;
	private String yearval;
	private String container;
	private String conttype;
	private String vessel;
	private String voyage;
	private String blNo;
	private String customer;
    private String quotation;
    private String vslSailingdate;
    private String dischargedt;
    private String d20;
    private String d40;
    private String r40;
    private String teus;
    private String freightInv;
    private String importInv;
    private String generalInv;
    private String detentionInv;
    private String nonInv;
    private double freightInvAmt;
    private double importInvAmt;
    private double generalInvAmt;
    private double detentionAmt;
    private double creditNoteAmt;
    private double nonInvamt;
    private String toRegion;
    private String custCode;
    private String eastafrica;
    private String middleeast;
    private String northasia;
    private String polcode;
    private String regioncode;
    private String countrycode;
    private String southasia;
    private String southeastasia;
    private String mediterrian;
    private String redsea;
    private String totalloading;
    private String podcode;
    
    
    public String getPodcode() {
		return podcode;
	}
	public void setPodcode(String podcode) {
		this.podcode = podcode;
	}
	public String getMediterrian() {
		return mediterrian;
	}
	public void setMediterrian(String mediterrian) {
		this.mediterrian = mediterrian;
	}
	public String getYearval() {
		return yearval;
	}
	public void setYearval(String yearval) {
		this.yearval = yearval;
	}
	public double getNonInvamt() {
		return nonInvamt;
	}
	public void setNonInvamt(double nonInvamt) {
		this.nonInvamt = nonInvamt;
	}
	public String getNonInv() {
		return nonInv;
	}
	public void setNonInv(String nonInv) {
		this.nonInv = nonInv;
	}
	
	
	private String creditNote;

	public String getFreightInv() {
		return freightInv;
	}
	public void setFreightInv(String freightInv) {
		this.freightInv = freightInv;
	}
	public String getImportInv() {
		return importInv;
	}
	public void setImportInv(String importInv) {
		this.importInv = importInv;
	}
	public String getGeneralInv() {
		return generalInv;
	}
	public void setGeneralInv(String generalInv) {
		this.generalInv = generalInv;
	}
	public String getDetentionInv() {
		return detentionInv;
	}
	public void setDetentionInv(String detentionInv) {
		this.detentionInv = detentionInv;
	}
	public double getFreightInvAmt() {
		return freightInvAmt;
	}
	public void setFreightInvAmt(double freightInvAmt) {
		this.freightInvAmt = freightInvAmt;
	}
	public double getImportInvAmt() {
		return importInvAmt;
	}
	public void setImportInvAmt(double importInvAmt) {
		this.importInvAmt = importInvAmt;
	}
	public double getGeneralInvAmt() {
		return generalInvAmt;
	}
	public void setGeneralInvAmt(double generalInvAmt) {
		this.generalInvAmt = generalInvAmt;
	}
	public double getDetentionAmt() {
		return detentionAmt;
	}
	public void setDetentionAmt(double detentionAmt) {
		this.detentionAmt = detentionAmt;
	}
	public double getCreditNoteAmt() {
		return creditNoteAmt;
	}
	public void setCreditNoteAmt(double creditNoteAmt) {
		this.creditNoteAmt = creditNoteAmt;
	}
	public String getCreditNote() {
		return creditNote;
	}
	public void setCreditNote(String creditNote) {
		this.creditNote = creditNote;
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
	public String getBlNo() {
		return blNo;
	}
	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getQuotation() {
		return quotation;
	}
	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}
	public String getVslSailingdate() {
		return vslSailingdate;
	}
	public void setVslSailingdate(String vslSailingdate) {
		this.vslSailingdate = vslSailingdate;
	}
	public String getDischargedt() {
		return dischargedt;
	}
	public void setDischargedt(String dischargedt) {
		this.dischargedt = dischargedt;
	}
	public String getD20() {
		return d20;
	}
	public void setD20(String d20) {
		this.d20 = d20;
	}
	public String getD40() {
		return d40;
	}
	public void setD40(String d40) {
		this.d40 = d40;
	}
	public String getR40() {
		return r40;
	}
	public void setR40(String r40) {
		this.r40 = r40;
	}
	public String getTeus() {
		return teus;
	}
	private Integer  actual;

	public Integer  getActual() {
		return actual;
	}
	public void setActual(Integer  actual) {
		this.actual = actual;
	}
	public void setTeus(String teus) {
		this.teus = teus;
	}
	public String getContainer() {
		return container;
	}
	public void setContainer(String container) {
		this.container = container;
	}
	private String reg;
	public String getCheck() {
		return check;
	}
	public void setCheck(String check) {
		this.check = check;
	}
	private String mon;
	public String getReg() {
		return reg;
	}
	public void setReg(String reg) {
		this.reg = reg;
	}
	public String getMon() {
		return mon;
	}
	public void setMon(String mon) {
		this.mon = mon;
	}
	private String origincountry;
	private String type;
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	private String destiregion;

	public String getDestiregion() {
		return destiregion;
	}
	public void setDestiregion(String destiregion) {
		this.destiregion = destiregion;
	}
	private String destinationcountry;
	public String getOrigincountry() {
		return origincountry;
	}
	public void setOrigincountry(String origincountry) {
		this.origincountry = origincountry;
	}
	public String getDestinationcountry() {
		return destinationcountry;
	}
	public void setDestinationcountry(String destinationcountry) {
		this.destinationcountry = destinationcountry;
	}
	public String getDummymonth() {
		return dummymonth;
	}
	public void setDummymonth(String dummymonth) {
		this.dummymonth = dummymonth;
	}
	private String dummymonth;
	private Double revenue;
	private Double teu;
	private Double reefer_revenue;
	private Double reefer_teu;
	private Double cost;
	private Double costD20;
	private Double costD40H;
	private Double costR40H;
	private Double revenueD20;
	private Double revenueD40H;
	private Double revenueR40H;
	private Double dfteuD20;
	private Double totalgp;
	private Double budgetvolume;
	private Double budgetrevenue;
	private Double actualsvolume;
	private Double actualsrevenue;
	private Double outlookvolume;
	private Double outlookrevenue;
	private Double bvavolume;
	private Double bvarevenue;
	private Double ovavolume;
	private Double ovarevenue;
	private Double budgetvolumetotal;
	private Double budgetrevenuetotal;
	private Double actualsvolumetotal;
	private Double actualsrevenuetotal;
	private Double outlookvolumetotal;
	private Double outlookrevenuetotal;
	private Double bvavolumetotal;
	private Double bvarevenuetotal;
	private Double ovavolumetotal;
	private Double ovarevenuetotal;
	private Double budgetvolumecountrytotal;
	private Double budgetrevenuecountrytotal;
	private Double actualsvolumecountrytotal;
	private Double actualsrevenuecountrytotal;
	private Double outlookvolumecountrytotal;
	private Double outlookrevenuecountrytotal;
	private Double bvavolumecountrytotal;
	private Double bvarevenuecountrytotal;
	private Double ovavolumecountrytotal;
	private Double ovarevenuecountrytotal;
	private Double budgetvolumeporttotal;
	private Double budgetrevenueporttotal;
	private Double actualsvolumeporttotal;
	private Double actualsrevenueporttotal;
	private Double outlookvolumeporttotal;
	private Double outlookrevenueporttotal;
	private Double bvavolumeporttotal;
	private Double bvarevenueporttotal;
	private Double ovavolumeporttotal;
	private Double ovarevenueporttotal;
	private String polregion;
	private String podregion;
	private String polcountry;
	private String podcountry;
	private String polregioncode;
	private String podregioncode;
	private String polcountrycode;
	private String podcountrycode;
	private Double budgetrevenuept;
	private Double outlookvolumeteu;
	private Double outlookrevenueto;
	private String ovitr40ho;
	private String oritr40hO;
	private Double outlookrevenuerf;

	private String outlookrev;
	private Double totalVolume;
	private Double totalRevenue;
	private Double pendingSts;
	
	private String propertyCode;
	
	private String userId;
	
	
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getPropertyCode() {
		return propertyCode;
	}
	public void setPropertyCode(String propertyCode) {
		this.propertyCode = propertyCode;
	}
	public Double getPendingSts() {
		return pendingSts;
	}
	public void setPendingSts(Double pendingSts) {
		this.pendingSts = pendingSts;
	}
	public Double getSts() {
		return sts;
	}
	public void setSts(Double sts) {
		this.sts = sts;
	}
	public Double getRvs() {
		return rvs;
	}
	public void setRvs(Double rvs) {
		this.rvs = rvs;
	}
	public Double getTotalSts() {
		return totalSts;
	}
	public void setTotalSts(Double totalSts) {
		this.totalSts = totalSts;
	}
	public Double getProjectedVol() {
		return projectedVol;
	}
	public void setProjectedVol(Double projectedVol) {
		this.projectedVol = projectedVol;
	}
	public Double getProjectedRevenue() {
		return projectedRevenue;
	}
	public void setProjectedRevenue(Double projectedRevenue) {
		this.projectedRevenue = projectedRevenue;
	}
	public Double getOvprojVolume() {
		return ovprojVolume;
	}
	public void setOvprojVolume(Double ovprojVolume) {
		this.ovprojVolume = ovprojVolume;
	}
	public Double getOvprojRevenue() {
		return ovprojRevenue;
	}
	public void setOvprojRevenue(Double ovprojRevenue) {
		this.ovprojRevenue = ovprojRevenue;
	}
	private Double sts;
	private Double rvs;
	private Double totalSts;
	private Double projectedVol;
	private Double projectedRevenue;
	private Double ovprojVolume;
	private Double ovprojRevenue;
	private Double budgetRevenuePerTeu;
	public Double getBudgetRevenuePerTeu() {
		return budgetRevenuePerTeu;
	}
	public void setBudgetRevenuePerTeu(Double budgetRevenuePerTeu) {
		this.budgetRevenuePerTeu = budgetRevenuePerTeu;
	}
	public Double getActualsRevenuePerTeu() {
		return actualsRevenuePerTeu;
	}
	public void setActualsRevenuePerTeu(Double actualsRevenuePerTeu) {
		this.actualsRevenuePerTeu = actualsRevenuePerTeu;
	}
	public Double getOutlookRevenuePerTeu() {
		return outlookRevenuePerTeu;
	}
	public void setOutlookRevenuePerTeu(Double outlookRevenuePerTeu) {
		this.outlookRevenuePerTeu = outlookRevenuePerTeu;
	}
	private Double actualsRevenuePerTeu;
	private Double outlookRevenuePerTeu;
	
	public Double getTotalVolume() {
		return totalVolume;
	}
	public void setTotalVolume(Double totalVolume) {
		this.totalVolume = totalVolume;
	}
	public Double getTotalRevenue() {
		return totalRevenue;
	}
	public void setTotalRevenue(Double totalRevenue) {
		this.totalRevenue = totalRevenue;
	}
	public String getOutlookFrom() {
		return outlookFrom;
	}
	public void setOutlookFrom(String outlookFrom) {
		this.outlookFrom = outlookFrom;
	}
	private String outlookFrom;

	
	
	
	
	public String getPolregioncode() {
		return polregioncode;
	}
	public void setPolregioncode(String polregioncode) {
		this.polregioncode = polregioncode;
	}
	public String getPodregioncode() {
		return podregioncode;
	}
	public void setPodregioncode(String podregioncode) {
		this.podregioncode = podregioncode;
	}
	public String getPolcountrycode() {
		return polcountrycode;
	}
	public void setPolcountrycode(String polcountrycode) {
		this.polcountrycode = polcountrycode;
	}
	public String getPodcountrycode() {
		return podcountrycode;
	}
	public void setPodcountrycode(String podcountrycode) {
		this.podcountrycode = podcountrycode;
	}
	public Double getBudgetvolume() {
		return budgetvolume;
	}
	public void setBudgetvolume(Double budgetvolume) {
		this.budgetvolume = budgetvolume;
	}
	public Double getBudgetrevenue() {
		return budgetrevenue;
	}
	public void setBudgetrevenue(Double budgetrevenue) {
		this.budgetrevenue = budgetrevenue;
	}
	public Double getActualsvolume() {
		return actualsvolume;
	}
	public void setActualsvolume(Double actualsvolume) {
		this.actualsvolume = actualsvolume;
	}
	public Double getActualsrevenue() {
		return actualsrevenue;
	}
	public void setActualsrevenue(Double actualsrevenue) {
		this.actualsrevenue = actualsrevenue;
	}
	public Double getOutlookvolume() {
		return outlookvolume;
	}
	public void setOutlookvolume(Double outlookvolume) {
		this.outlookvolume = outlookvolume;
	}
	public Double getOutlookrevenue() {
		return outlookrevenue;
	}
	public void setOutlookrevenue(Double outlookrevenue) {
		this.outlookrevenue = outlookrevenue;
	}
	public Double getBvavolume() {
		return bvavolume;
	}
	public void setBvavolume(Double bvavolume) {
		this.bvavolume = bvavolume;
	}
	public Double getBvarevenue() {
		return bvarevenue;
	}
	public void setBvarevenue(Double bvarevenue) {
		this.bvarevenue = bvarevenue;
	}
	public Double getOvavolume() {
		return ovavolume;
	}
	public void setOvavolume(Double ovavolume) {
		this.ovavolume = ovavolume;
	}
	public Double getOvarevenue() {
		return ovarevenue;
	}
	public void setOvarevenue(Double ovarevenue) {
		this.ovarevenue = ovarevenue;
	}
	public String getPolregion() {
		return polregion;
	}
	public void setPolregion(String polregion) {
		this.polregion = polregion;
	}
	public String getPodregion() {
		return podregion;
	}
	public void setPodregion(String podregion) {
		this.podregion = podregion;
	}
	public String getPolcountry() {
		return polcountry;
	}
	public void setPolcountry(String polcountry) {
		this.polcountry = polcountry;
	}
	public String getPodcountry() {
		return podcountry;
	}
	public void setPodcountry(String podcountry) {
		this.podcountry = podcountry;
	}
	public Double getTotalgp() {
		return totalgp;
	}
	public void setTotalgp(Double totalgp) {
		this.totalgp = totalgp;
	}
	public Double getTotalrevenue() {
		return totalrevenue;
	}
	public void setTotalrevenue(Double totalrevenue) {
		this.totalrevenue = totalrevenue;
	}
	public Double getTotalcost() {
		return totalcost;
	}
	public void setTotalcost(Double totalcost) {
		this.totalcost = totalcost;
	}
	private Double dfteuD40H;
	private Double totalvolume;
	private Double totalvolumeO;
	private Double totalrevenueBud;
	private Double totalvolumeBud;
	private Double totalvolumeOut;
	private Double totalrevenueOut;
	private Double totalvolumeActual;
	private Double actuald20;
	private Double actuald40;
	private Double actualr40;



	public Double getTotalvolumeO() {
		return totalvolumeO;
	}
	public void setTotalvolumeO(Double totalvolumeO) {
		this.totalvolumeO = totalvolumeO;
	}
	private Double totalrevenue;
	private Double totalrevenueO;
	public Double getTotalvolume() {
		return totalvolume;
	}
	public void setTotalvolume(Double totalvolume) {
		this.totalvolume = totalvolume;
	}
	private Double totalcost;
	public Double getCostD20() {
		return costD20;
	}
	public void setCostD20(Double costD20) {
		this.costD20 = costD20;
	}
	public Double getCostD40H() {
		return costD40H;
	}
	public void setCostD40H(Double costD40H) {
		this.costD40H = costD40H;
	}
	public Double getCostR40H() {
		return costR40H;
	}
	public void setCostR40H(Double costR40H) {
		this.costR40H = costR40H;
	}
	public Double getRevenueD20() {
		return revenueD20;
	}
	public void setRevenueD20(Double revenueD20) {
		this.revenueD20 = revenueD20;
	}
	public Double getRevenueD40H() {
		return revenueD40H;
	}
	public void setRevenueD40H(Double revenueD40H) {
		this.revenueD40H = revenueD40H;
	}
	public Double getRevenueR40H() {
		return revenueR40H;
	}
	public void setRevenueR40H(Double revenueR40H) {
		this.revenueR40H = revenueR40H;
	}
	public Double getDfteuD20() {
		return dfteuD20;
	}
	public void setDfteuD20(Double dfteuD20) {
		this.dfteuD20 = dfteuD20;
	}
	public Double getDfteuD40H() {
		return dfteuD40H;
	}
	public void setDfteuD40H(Double dfteuD40H) {
		this.dfteuD40H = dfteuD40H;
	}
	public Double getDfteuR40H() {
		return dfteuR40H;
	}
	public void setDfteuR40H(Double dfteuR40H) {
		this.dfteuR40H = dfteuR40H;
	}
	private Double dfteuR40H;
	private String revenueD20O;
	private String revenueD40HO;
	private String revenueR40HO;
	public String getRevenueD20O() {
		return revenueD20O;
	}
	public void setRevenueD20O(String revenueD20O) {
		this.revenueD20O = revenueD20O;
	}
	public String getRevenueD40HO() {
		return revenueD40HO;
	}
	public void setRevenueD40HO(String revenueD40HO) {
		this.revenueD40HO = revenueD40HO;
	}
	public String getRevenueR40HO() {
		return revenueR40HO;
	}
	public void setRevenueR40HO(String revenueR40HO) {
		this.revenueR40HO = revenueR40HO;
	}
	private String d20O;
	private String r40HO;
	private String d40HO;
	
	public String getD20O() {
		return d20O;
	}
	public void setD20O(String d20o) {
		d20O = d20o;
	}
	public String getR40HO() {
		return r40HO;
	}
	public void setR40HO(String r40ho) {
		r40HO = r40ho;
	}
	public String getD40HO() {
		return d40HO;
	}
	public void setD40HO(String d40ho) {
		d40HO = d40ho;
	}
	public Double getCost() {
		return cost;
	}
	public void setCost(Double cost) {
		this.cost = cost;
	}
	public String getConttype() {
		return conttype;
	}
	public void setConttype(String conttype) {
		this.conttype = conttype;
	}
	public Double getRevenue() {
		return revenue;
	}
	public void setRevenue(Double revenue) {
		this.revenue = revenue;
	}
	private String period;
	private String month;
	private String monthval;
	private String pol;
	private String region;
	private String country;
	private String id;
	private String text;
	private String regionName;
	private String regionSearch;
	private String tsCode;
	
	
	private String regionTs1;
	private String countryTs1;
	private String monthTs1;
	private String yearTs1;
	private String territoryCodeTs1;
	private String polregionTs1;
	private String polregionTs2;
	
	
	public String getRegionTs1() {
		return regionTs1;
	}
	public String getPolregionTs2() {
		return polregionTs2;
	}
	public void setPolregionTs2(String polregionTs2) {
		this.polregionTs2 = polregionTs2;
	}
	public void setRegionTs1(String regionTs1) {
		this.regionTs1 = regionTs1;
	}
	public String getCountryTs1() {
		return countryTs1;
	}
	public void setCountryTs1(String countryTs1) {
		this.countryTs1 = countryTs1;
	}
	public String getMonthTs1() {
		return monthTs1;
	}
	public void setMonthTs1(String monthTs1) {
		this.monthTs1 = monthTs1;
	}
	public String getYearTs1() {
		return yearTs1;
	}
	public void setYearTs1(String yearTs1) {
		this.yearTs1 = yearTs1;
	}
	public String getTerritoryCodeTs1() {
		return territoryCodeTs1;
	}
	public void setTerritoryCodeTs1(String territoryCodeTs1) {
		this.territoryCodeTs1 = territoryCodeTs1;
	}
	public String getPolregionTs1() {
		return polregionTs1;
	}
	public void setPolregionTs1(String polregionTs1) {
		this.polregionTs1 = polregionTs1;
	}
	public String getMonthval() {
		return monthval;
	}
	public void setMonthval(String monthval) {
		this.monthval = monthval;
	}
	public Double getTotalrevenueBud() {
		return totalrevenueBud;
	}
	public void setTotalrevenueBud(Double totalrevenueBud) {
		this.totalrevenueBud = totalrevenueBud;
	}
	public Double getTotalvolumeBud() {
		return totalvolumeBud;
	}
	public void setTotalvolumeBud(Double totalvolumeBud) {
		this.totalvolumeBud = totalvolumeBud;
	}
	public Double getTotalvolumeOut() {
		return totalvolumeOut;
	}
	public void setTotalvolumeOut(Double totalvolumeOut) {
		this.totalvolumeOut = totalvolumeOut;
	}
	public Double getTotalrevenueOut() {
		return totalrevenueOut;
	}
	public void setTotalrevenueOut(Double totalrevenueOut) {
		this.totalrevenueOut = totalrevenueOut;
	}
	public Double getTotalvolumeActual() {
		return totalvolumeActual;
	}
	public void setTotalvolumeActual(Double totalvolumeActual) {
		this.totalvolumeActual = totalvolumeActual;
	}
	public Double getActuald20() {
		return actuald20;
	}
	public void setActuald20(Double actuald20) {
		this.actuald20 = actuald20;
	}
	public Double getActuald40() {
		return actuald40;
	}
	public void setActuald40(Double actuald40) {
		this.actuald40 = actuald40;
	}
	public Double getActualr40() {
		return actualr40;
	}
	public void setActualr40(Double actualr40) {
		this.actualr40 = actualr40;
	}
	public String getRegionSearch() {
		return regionSearch;
	}
	public void setRegionSearch(String regionSearch) {
		this.regionSearch = regionSearch;
	}
	public String getRegionName() {
		return regionName;
	}
	public void setRegionName(String regionName) {
		this.regionName = regionName;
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
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	private String code;
	public Boolean isSuccess;
    public String message;
    
    private String tocountry;
	public Boolean getIsSuccess() {
		return isSuccess;
	}
	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}

	public List<LocalDtlBean> getLocalDtl() {
		return localDtl;
	}
	public void setLocalDtl(List<LocalDtlBean> localDtl) {
		this.localDtl = localDtl;
	}
	private String pod;
	private double dfteu;
	private double rfteu;

	private double janteu;
	private double janrev;
	
	private double febteu;
	private double febrev;
	
	
	public double getJanteu() {
		return janteu;
	}
	public void setJanteu(double janteu) {
		this.janteu = janteu;
	}
	public double getJanrev() {
		return janrev;
	}
	public void setJanrev(double janrev) {
		this.janrev = janrev;
	}
	public double getFebteu() {
		return febteu;
	}
	public void setFebteu(double febteu) {
		this.febteu = febteu;
	}
	public double getFebrev() {
		return febrev;
	}
	public void setFebrev(double febrev) {
		this.febrev = febrev;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getPeriod() {
		return period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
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
	public double getDfteu() {
		return dfteu;
	}
	public void setDfteu(double dfteu) {
		this.dfteu = dfteu;
	}
	public double getRfteu() {
		return rfteu;
	}
	public void setRfteu(double rfteu) {
		this.rfteu = rfteu;
	}
	private String created_by;
	private String created_date;
	private String modified_by;
	private String modified_date;
	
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

	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public String getModified_date() {
		return modified_date;
	}
	public void setModified_date(String modified_date) {
		this.modified_date = modified_date;
	}
	public Double getTotalrevenueO() {
		return totalrevenueO;
	}
	public void setTotalrevenueO(Double totalrevenueO) {
		this.totalrevenueO = totalrevenueO;
	}
	public Double getBudgetvolumetotal() {
		return budgetvolumetotal;
	}
	public void setBudgetvolumetotal(Double budgetvolumetotal) {
		this.budgetvolumetotal = budgetvolumetotal;
	}
	public Double getBudgetrevenuetotal() {
		return budgetrevenuetotal;
	}
	public void setBudgetrevenuetotal(Double budgetrevenuetotal) {
		this.budgetrevenuetotal = budgetrevenuetotal;
	}
	public Double getActualsvolumetotal() {
		return actualsvolumetotal;
	}
	public void setActualsvolumetotal(Double actualsvolumetotal) {
		this.actualsvolumetotal = actualsvolumetotal;
	}
	public Double getActualsrevenuetotal() {
		return actualsrevenuetotal;
	}
	public void setActualsrevenuetotal(Double actualsrevenuetotal) {
		this.actualsrevenuetotal = actualsrevenuetotal;
	}
	public Double getOutlookvolumetotal() {
		return outlookvolumetotal;
	}
	public void setOutlookvolumetotal(Double outlookvolumetotal) {
		this.outlookvolumetotal = outlookvolumetotal;
	}
	public Double getOutlookrevenuetotal() {
		return outlookrevenuetotal;
	}
	public void setOutlookrevenuetotal(Double outlookrevenuetotal) {
		this.outlookrevenuetotal = outlookrevenuetotal;
	}
	public Double getBvavolumetotal() {
		return bvavolumetotal;
	}
	public void setBvavolumetotal(Double bvavolumetotal) {
		this.bvavolumetotal = bvavolumetotal;
	}
	public Double getBvarevenuetotal() {
		return bvarevenuetotal;
	}
	public void setBvarevenuetotal(Double bvarevenuetotal) {
		this.bvarevenuetotal = bvarevenuetotal;
	}
	public Double getOvavolumetotal() {
		return ovavolumetotal;
	}
	public void setOvavolumetotal(Double ovavolumetotal) {
		this.ovavolumetotal = ovavolumetotal;
	}
	public Double getOvarevenuetotal() {
		return ovarevenuetotal;
	}
	public Double getBudgetvolumecountrytotal() {
		return budgetvolumecountrytotal;
	}
	public void setBudgetvolumecountrytotal(Double budgetvolumecountrytotal) {
		this.budgetvolumecountrytotal = budgetvolumecountrytotal;
	}
	public Double getBudgetrevenuecountrytotal() {
		return budgetrevenuecountrytotal;
	}
	public void setBudgetrevenuecountrytotal(Double budgetrevenuecountrytotal) {
		this.budgetrevenuecountrytotal = budgetrevenuecountrytotal;
	}
	public Double getActualsvolumecountrytotal() {
		return actualsvolumecountrytotal;
	}
	public void setActualsvolumecountrytotal(Double actualsvolumecountrytotal) {
		this.actualsvolumecountrytotal = actualsvolumecountrytotal;
	}
	public Double getActualsrevenuecountrytotal() {
		return actualsrevenuecountrytotal;
	}
	public void setActualsrevenuecountrytotal(Double actualsrevenuecountrytotal) {
		this.actualsrevenuecountrytotal = actualsrevenuecountrytotal;
	}
	public Double getOutlookvolumecountrytotal() {
		return outlookvolumecountrytotal;
	}
	public void setOutlookvolumecountrytotal(Double outlookvolumecountrytotal) {
		this.outlookvolumecountrytotal = outlookvolumecountrytotal;
	}
	public Double getOutlookrevenuecountrytotal() {
		return outlookrevenuecountrytotal;
	}
	public void setOutlookrevenuecountrytotal(Double outlookrevenuecountrytotal) {
		this.outlookrevenuecountrytotal = outlookrevenuecountrytotal;
	}
	public Double getBvavolumecountrytotal() {
		return bvavolumecountrytotal;
	}
	public void setBvavolumecountrytotal(Double bvavolumecountrytotal) {
		this.bvavolumecountrytotal = bvavolumecountrytotal;
	}
	public Double getBvarevenuecountrytotal() {
		return bvarevenuecountrytotal;
	}
	public void setBvarevenuecountrytotal(Double bvarevenuecountrytotal) {
		this.bvarevenuecountrytotal = bvarevenuecountrytotal;
	}
	public Double getOvavolumecountrytotal() {
		return ovavolumecountrytotal;
	}
	public void setOvavolumecountrytotal(Double ovavolumecountrytotal) {
		this.ovavolumecountrytotal = ovavolumecountrytotal;
	}
	public Double getOvarevenuecountrytotal() {
		return ovarevenuecountrytotal;
	}
	public void setOvarevenuecountrytotal(Double ovarevenuecountrytotal) {
		this.ovarevenuecountrytotal = ovarevenuecountrytotal;
	}
	public void setOvarevenuetotal(Double ovarevenuetotal) {
		this.ovarevenuetotal = ovarevenuetotal;
	}
	public List<TerritorySalesBean> getLocalDtlPortTotal() {
		return localDtlPortTotal;
	}
	public void setLocalDtlPortTotal(List<TerritorySalesBean> localDtlPortTotal) {
		this.localDtlPortTotal = localDtlPortTotal;
	}
	public Double getBudgetvolumeporttotal() {
		return budgetvolumeporttotal;
	}
	public void setBudgetvolumeporttotal(Double budgetvolumeporttotal) {
		this.budgetvolumeporttotal = budgetvolumeporttotal;
	}
	public Double getBudgetrevenueporttotal() {
		return budgetrevenueporttotal;
	}
	public void setBudgetrevenueporttotal(Double budgetrevenueporttotal) {
		this.budgetrevenueporttotal = budgetrevenueporttotal;
	}
	public Double getActualsvolumeporttotal() {
		return actualsvolumeporttotal;
	}
	public void setActualsvolumeporttotal(Double actualsvolumeporttotal) {
		this.actualsvolumeporttotal = actualsvolumeporttotal;
	}
	public Double getActualsrevenueporttotal() {
		return actualsrevenueporttotal;
	}
	public void setActualsrevenueporttotal(Double actualsrevenueporttotal) {
		this.actualsrevenueporttotal = actualsrevenueporttotal;
	}
	public Double getOutlookvolumeporttotal() {
		return outlookvolumeporttotal;
	}
	public void setOutlookvolumeporttotal(Double outlookvolumeporttotal) {
		this.outlookvolumeporttotal = outlookvolumeporttotal;
	}
	public Double getOutlookrevenueporttotal() {
		return outlookrevenueporttotal;
	}
	public void setOutlookrevenueporttotal(Double outlookrevenueporttotal) {
		this.outlookrevenueporttotal = outlookrevenueporttotal;
	}
	public Double getBvavolumeporttotal() {
		return bvavolumeporttotal;
	}
	public void setBvavolumeporttotal(Double bvavolumeporttotal) {
		this.bvavolumeporttotal = bvavolumeporttotal;
	}
	public Double getBvarevenueporttotal() {
		return bvarevenueporttotal;
	}
	public void setBvarevenueporttotal(Double bvarevenueporttotal) {
		this.bvarevenueporttotal = bvarevenueporttotal;
	}
	public Double getOvavolumeporttotal() {
		return ovavolumeporttotal;
	}
	public void setOvavolumeporttotal(Double ovavolumeporttotal) {
		this.ovavolumeporttotal = ovavolumeporttotal;
	}
	public Double getOvarevenueporttotal() {
		return ovarevenueporttotal;
	}
	public void setOvarevenueporttotal(Double ovarevenueporttotal) {
		this.ovarevenueporttotal = ovarevenueporttotal;
	}
	
	public Double getBudgetrevenuept() {
		return budgetrevenuept;
	}
	public void setBudgetrevenuept(Double budgetrevenuept) {
		this.budgetrevenuept = budgetrevenuept;
	}
	public String getOutlookrev() {
		return outlookrev;
	}
	public void setOutlookrev(String outlookrev) {
		this.outlookrev = outlookrev;
	}
	public Double getOutlookvolumeteu() {
		return outlookvolumeteu;
	}
	public void setOutlookvolumeteu(Double outlookvolumeteu) {
		this.outlookvolumeteu = outlookvolumeteu;
	}
	public Double getOutlookrevenueto() {
		return outlookrevenueto;
	}
	public void setOutlookrevenueto(Double outlookrevenueto) {
		this.outlookrevenueto = outlookrevenueto;
	}
	public String getOvitr40ho() {
		return ovitr40ho;
	}
	public void setOvitr40ho(String ovitr40ho) {
		this.ovitr40ho = ovitr40ho;
	}
	
	public String getOritr40hO() {
		return oritr40hO;
	}
	public void setOritr40hO(String oritr40hO) {
		this.oritr40hO = oritr40hO;
	}
	public Double getOutlookrevenuerf() {
		return outlookrevenuerf;
	}
	public void setOutlookrevenuerf(Double outlookrevenuerf) {
		this.outlookrevenuerf = outlookrevenuerf;
	}
	
	
	private String outLookFlagVol;
	public String getOutLookFlagVol() {
		return outLookFlagVol;
	}
	public void setOutLookFlagVol(String outLookFlagVol) {
		this.outLookFlagVol = outLookFlagVol;
	}
	public double getBudgetVolDry() {
		return budgetVolDry;
	}
	public void setBudgetVolDry(double budgetVolDry) {
		this.budgetVolDry = budgetVolDry;
	}
	public double getBudgetRevDry() {
		return budgetRevDry;
	}
	public void setBudgetRevDry(double budgetRevDry) {
		this.budgetRevDry = budgetRevDry;
	}
	public double getBudgetRevByTeu() {
		return budgetRevByTeu;
	}
	public void setBudgetRevByTeu(double budgetRevByTeu) {
		this.budgetRevByTeu = budgetRevByTeu;
	}
	public double getOutlookVolD20() {
		return outlookVolD20;
	}
	public void setOutlookVolD20(double outlookVolD20) {
		this.outlookVolD20 = outlookVolD20;
	}
	public double getOutlookVolD40() {
		return outlookVolD40;
	}
	public void setOutlookVolD40(double outlookVolD40) {
		this.outlookVolD40 = outlookVolD40;
	}
	public double getOutlookVolTeu() {
		return outlookVolTeu;
	}
	public void setOutlookVolTeu(double outlookVolTeu) {
		this.outlookVolTeu = outlookVolTeu;
	}
	
	public double getOutlookRevByTeu() {
		return outlookRevByTeu;
	}
	public void setOutlookRevByTeu(double outlookRevByTeu) {
		this.outlookRevByTeu = outlookRevByTeu;
	}
	public double getBudgetVolRf() {
		return budgetVolRf;
	}
	public void setBudgetVolRf(double budgetVolRf) {
		this.budgetVolRf = budgetVolRf;
	}
	public double getBudgetRevRf() {
		return budgetRevRf;
	}
	public void setBudgetRevRf(double budgetRevRf) {
		this.budgetRevRf = budgetRevRf;
	}
	public double getBudgetRevRfByTue() {
		return budgetRevRfByTue;
	}
	public void setBudgetRevRfByTue(double budgetRevRfByTue) {
		this.budgetRevRfByTue = budgetRevRfByTue;
	}
	public double getOutlookVolRf() {
		return outlookVolRf;
	}
	public void setOutlookVolRf(double outlookVolRf) {
		this.outlookVolRf = outlookVolRf;
	}
	public double getOutlookRevRf() {
		return outlookRevRf;
	}
	public void setOutlookRevRf(double outlookRevRf) {
		this.outlookRevRf = outlookRevRf;
	}
	
	
	private double budgetVolDry;
	private double budgetRevDry;
	private double budgetRevByTeu;
	private double outlookVolD20;
	private double outlookVolD40;
	private double outlookVolTeu;
	private double outlookRevDry;
	private double outlookRevByTeu;
	private double budgetVolRf;
	private double budgetRevRf;
	private double budgetRevRfByTue;
	private double outlookVolRf;
	private double oldrevenuer40PerTeu;
	private double oldrevperteu;
	public double getOldrevperteu() {
		return oldrevperteu;
	}
	public void setOldrevperteu(double oldrevperteu) {
		this.oldrevperteu = oldrevperteu;
	}
	public double getOutlookRevDry() {
		return outlookRevDry;
	}
	public void setOutlookRevDry(double outlookRevDry) {
		this.outlookRevDry = outlookRevDry;
	}
	private double outlookRevRf;
    private double outlookRevRfByTeu;

	public double getOutlookRevRfByTeu() {
		return outlookRevRfByTeu;
	}
	public void setOutlookRevRfByTeu(double outlookRevRfByTeu) {
		this.outlookRevRfByTeu = outlookRevRfByTeu;
	}
	public double getOldrevenuer40PerTeu() {
		return oldrevenuer40PerTeu;
	}
	public void setOldrevenuer40PerTeu(double oldrevenuer40PerTeu) {
		this.oldrevenuer40PerTeu = oldrevenuer40PerTeu;
	}
	
	public List<String> errorList;


	public List<String> getErrorList() {
		return errorList;
	}

	public void setErrorList(List<String> errorList) {
		this.errorList = errorList;
	}
	public List<TerritorySalesBean> getLocalDtlDRY() {
		return localDtlDRY;
	}
	public void setLocalDtlDRY(List<TerritorySalesBean> localDtlDRY) {
		this.localDtlDRY = localDtlDRY;
	}
	public List<TerritorySalesBean> getLocalDtlReefer() {
		return localDtlReefer;
	}
	public void setLocalDtlReefer(List<TerritorySalesBean> localDtlReefer) {
		this.localDtlReefer = localDtlReefer;
	}
	public String getTerritoryCode() {
		return territoryCode;
	}
	public void setTerritoryCode(String territoryCode) {
		this.territoryCode = territoryCode;
	}
	public String getTsCode() {
		return tsCode;
	}
	public void setTsCode(String tsCode) {
		this.tsCode = tsCode;
	}
	public Double getTeu() {
		return teu;
	}
	public void setTeu(Double teu) {
		this.teu = teu;
	}
	

	public String getTeuAndRev() {
		return teuAndRev;
	}
	public void setTeuAndRev(String teuAndRev) {
		this.teuAndRev = teuAndRev;
	}
	public Double getReefer_revenue() {
		return reefer_revenue;
	}
	public void setReefer_revenue(Double reefer_revenue) {
		this.reefer_revenue = reefer_revenue;
	}
	public Double getReefer_teu() {
		return reefer_teu;
	}
	public void setReefer_teu(Double reefer_teu) {
		this.reefer_teu = reefer_teu;
	}
	public String getToRegion() {
		return toRegion;
	}
	public void setToRegion(String toRegion) {
		this.toRegion = toRegion;
	}
	public String getTocountry() {
		return tocountry;
	}
	public void setTocountry(String tocountry) {
		this.tocountry = tocountry;
	}
	private String teuAndRev;
	
	
	private String NA;
	private String SEA;
	private String SA;
	private String ME;
	private String RS;
	private String EA;



	public String getNA() {
		return NA;
	}
	public void setNA(String nA) {
		NA = nA;
	}
	public String getSEA() {
		return SEA;
	}
	public void setSEA(String sEA) {
		SEA = sEA;
	}
	public String getSA() {
		return SA;
	}
	public void setSA(String sA) {
		SA = sA;
	}
	public String getME() {
		return ME;
	}
	public void setME(String mE) {
		ME = mE;
	}
	public String getRS() {
		return RS;
	}
	public void setRS(String rS) {
		RS = rS;
	}
	public String getEA() {
		return EA;
	}
	public void setEA(String eA) {
		EA = eA;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public List<LocalDtlBean> getPodList() {
		return podList;
	}
	public void setPodList(List<LocalDtlBean> podList) {
		this.podList = podList;
	}
	public List<LocalDtlBean> getPodList1() {
		return podList1;
	}
	public void setPodList1(List<LocalDtlBean> podList1) {
		this.podList1 = podList1;
	}
	public String getCustCode() {
		return custCode;
	}
	public void setCustCode(String custCode) {
		this.custCode = custCode;
	}

	public String getEastafrica() {
		return eastafrica;
	}
	public void setEastafrica(String eastafrica) {
		this.eastafrica = eastafrica;
	}
	public String getMiddleeast() {
		return middleeast;
	}
	public void setMiddleeast(String middleeast) {
		this.middleeast = middleeast;
	}
	public String getNorthasia() {
		return northasia;
	}
	public void setNorthasia(String northasia) {
		this.northasia = northasia;
	}
	public String getSouthasia() {
		return southasia;
	}
	public void setSouthasia(String southasia) {
		this.southasia = southasia;
	}
	public String getSoutheastasia() {
		return southeastasia;
	}
	public void setSoutheastasia(String southeastasia) {
		this.southeastasia = southeastasia;
	}
	public String getRedsea() {
		return redsea;
	}
	public void setRedsea(String redsea) {
		this.redsea = redsea;
	}
	public List<TerritorySalesBean> getlTerritorySalesBean() {
		return lTerritorySalesBean;
	}
	public void setlTerritorySalesBean(List<TerritorySalesBean> lTerritorySalesBean) {
		this.lTerritorySalesBean = lTerritorySalesBean;
	}
	
	public List<TerritorySummaryReport> getTerritorySummaryList() {
		return territorySummaryList;
	}
	public void setTerritorySummaryList(List<TerritorySummaryReport> territorySummaryList) {
		this.territorySummaryList = territorySummaryList;
	}
	public String getTerritorycode() {
		return territorycode;
	}
	public void setTerritorycode(String territorycode) {
		this.territorycode = territorycode;
	}
	public String getPolcode() {
		return polcode;
	}
	public void setPolcode(String polcode) {
		this.polcode = polcode;
	}
	public String getCountrycode() {
		return countrycode;
	}
	public void setCountrycode(String countrycode) {
		this.countrycode = countrycode;
	}
	public String getRegioncode() {
		return regioncode;
	}
	public void setRegioncode(String regioncode) {
		this.regioncode = regioncode;
	}
	public String getTotalloading() {
		return totalloading;
	}
	public void setTotalloading(String totalloading) {
		this.totalloading = totalloading;
	}
	private List<TerritorySummaryReport> territorySummaryList;
	
	

	private List<TerritorySalesBean> localDtls;
	public List<TerritorySalesBean> getLocalTerrDtls() {
		return localTerrDtls;
	}
	public void setLocalTerrDtls(List<TerritorySalesBean> localTerrDtls) {
		this.localTerrDtls = localTerrDtls;
	}
	private List<TerritorySalesBean> localTerrDtls;
	private List<LocalDtlBean> territoryList;
	private String budgetCode;
	private Integer d20teus;
	private Integer d40teus;
	private Integer r40teus;
	private Double d20rev;
	private Double d40rev;
	private Double r40rev;
	private String taCode;
	public String countryName;
	private Integer totalTeus;
	private Double totalRev;
	
	public Integer getTotalTeus() {
		return totalTeus;
	}
	public void setTotalTeus(Integer totalTeus) {
		this.totalTeus = totalTeus;
	}
	public Double getTotalRev() {
		return totalRev;
	}
	public void setTotalRev(Double totalRev) {
		this.totalRev = totalRev;
	}
	public String getCountryName() {
		return countryName;
	}
	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}
	public String getTaCode() {
		return taCode;
	}
	public void setTaCode(String taCode) {
		this.taCode = taCode;
	}
	public Integer getD20teus() {
		return d20teus;
	}
	public void setD20teus(Integer d20teus) {
		this.d20teus = d20teus;
	}
	public Integer getD40teus() {
		return d40teus;
	}
	public void setD40teus(Integer d40teus) {
		this.d40teus = d40teus;
	}
	public Integer getR40teus() {
		return r40teus;
	}
	public void setR40teus(Integer r40teus) {
		this.r40teus = r40teus;
	}
	public Double getD20rev() {
		return d20rev;
	}
	public void setD20rev(Double d20rev) {
		this.d20rev = d20rev;
	}
	public Double getD40rev() {
		return d40rev;
	}
	public void setD40rev(Double d40rev) {
		this.d40rev = d40rev;
	}
	public Double getR40rev() {
		return r40rev;
	}
	public void setR40rev(Double r40rev) {
		this.r40rev = r40rev;
	}
	public String getBudgetCode() {
		return budgetCode;
	}
	public void setBudgetCode(String budgetCode) {
		this.budgetCode = budgetCode;
	}
	
	public List<LocalDtlBean> getTerritoryList() {
		return territoryList;
	}
	public void setTerritoryList(List<LocalDtlBean> territoryList) {
		this.territoryList = territoryList;
	}
	public List<TerritorySalesBean> getLocalDtls() {
		return localDtls;
	}
	public void setLocalDtls(List<TerritorySalesBean> localDtls) {
		this.localDtls = localDtls;
	}

	
	private String terrcode;
	private Integer actd20;
	private Integer actd40h;
	private Integer actr40h;
	private Integer actteus;
	private Integer vard20;
	private Integer vard40h;
	private Integer varr40h;
	private Integer varteus;
	
	
	private Integer dry20outlook;
	private Integer dry40outlook;
	private Integer reeferoutlook;
	private Integer teusoutlook;
	
	private Integer vardry20outlook;
	private Integer vardry40outlook;
	private Integer varreeferoutlook;
	private Integer varteusoutlook;
	
	private Integer tottues;
	
	
	public Integer getTottues() {
		return tottues;
	}
	public void setTottues(Integer tottues) {
		this.tottues = tottues;
	}
	public Integer getVardry20outlook() {
		return vardry20outlook;
	}
	public void setVardry20outlook(Integer vardry20outlook) {
		this.vardry20outlook = vardry20outlook;
	}
	public Integer getVardry40outlook() {
		return vardry40outlook;
	}
	public void setVardry40outlook(Integer vardry40outlook) {
		this.vardry40outlook = vardry40outlook;
	}
	public Integer getVarreeferoutlook() {
		return varreeferoutlook;
	}
	public void setVarreeferoutlook(Integer varreeferoutlook) {
		this.varreeferoutlook = varreeferoutlook;
	}
	public Integer getVarteusoutlook() {
		return varteusoutlook;
	}
	public void setVarteusoutlook(Integer varteusoutlook) {
		this.varteusoutlook = varteusoutlook;
	}
	public Integer getDry20outlook() {
		return dry20outlook;
	}
	public void setDry20outlook(Integer dry20outlook) {
		this.dry20outlook = dry20outlook;
	}
	public Integer getDry40outlook() {
		return dry40outlook;
	}
	public void setDry40outlook(Integer dry40outlook) {
		this.dry40outlook = dry40outlook;
	}
	public Integer getReeferoutlook() {
		return reeferoutlook;
	}
	public void setReeferoutlook(Integer reeferoutlook) {
		this.reeferoutlook = reeferoutlook;
	}
	public Integer getTeusoutlook() {
		return teusoutlook;
	}
	public void setTeusoutlook(Integer teusoutlook) {
		this.teusoutlook = teusoutlook;
	}
	public Integer getVard20() {
		return vard20;
	}
	public void setVard20(Integer vard20) {
		this.vard20 = vard20;
	}
	public Integer getVard40h() {
		return vard40h;
	}
	public void setVard40h(Integer vard40h) {
		this.vard40h = vard40h;
	}
	public Integer getVarr40h() {
		return varr40h;
	}
	public void setVarr40h(Integer varr40h) {
		this.varr40h = varr40h;
	}
	public Integer getVarteus() {
		return varteus;
	}
	public void setVarteus(Integer varteus) {
		this.varteus = varteus;
	}
	public String getTerrcode() {
		return terrcode;
	}
	public void setTerrcode(String terrcode) {
		this.terrcode = terrcode;
	}
	public Integer getActd20() {
		return actd20;
	}
	public void setActd20(Integer actd20) {
		this.actd20 = actd20;
	}
	public Integer getActd40h() {
		return actd40h;
	}
	public void setActd40h(Integer actd40h) {
		this.actd40h = actd40h;
	}
	public Integer getActr40h() {
		return actr40h;
	}
	public void setActr40h(Integer actr40h) {
		this.actr40h = actr40h;
	}
	public Integer getActteus() {
		return actteus;
	}
	public void setActteus(Integer actteus) {
		this.actteus = actteus;
	}
	public String getSalesperson() {
		return salesperson;
	}
	public void setSalesperson(String salesperson) {
		this.salesperson = salesperson;
	}
	public String salesperson;
	
	private List<TerritorySalesBean> allocationList;
	private Map<String, List<TerritorySalesBean>> outLookMapAllocation;
	
	public List<TerritorySalesBean> getAllocationList() {
		return allocationList;
	}
	public void setAllocationList(List<TerritorySalesBean> allocationList) {
		this.allocationList = allocationList;
	}
	public Map<String, List<TerritorySalesBean>> getOutLookMapAllocation() {
		return outLookMapAllocation;
	}
	public void setOutLookMapAllocation(Map<String, List<TerritorySalesBean>> outLookMapAllocation) {
		this.outLookMapAllocation = outLookMapAllocation;
	}
	private List<TerritorySalesBean> otherRegionList;
	private List<TerritorySalesBean> varianceList;
	public Integer vartotteus;
	public Integer varr40;
	public Integer vard40;
	
	public String regCode;
	
	public Integer getVartotteus() {
		return vartotteus;
	}
	public void setVartotteus(Integer vartotteus) {
		this.vartotteus = vartotteus;
	}
	public Integer getVarr40() {
		return varr40;
	}
	public void setVarr40(Integer varr40) {
		this.varr40 = varr40;
	}
	public Integer getVard40() {
		return vard40;
	}
	public void setVard40(Integer vard40) {
		this.vard40 = vard40;
	}
	
	public List<TerritorySalesBean> getOtherRegionList() {
		return otherRegionList;
	}
	public void setOtherRegionList(List<TerritorySalesBean> otherRegionList) {
		this.otherRegionList = otherRegionList;
	}
	public List<TerritorySalesBean> getVarianceList() {
		return varianceList;
	}
	public void setVarianceList(List<TerritorySalesBean> varianceList) {
		this.varianceList = varianceList;
	}
	public String getRegCode() {
		return regCode;
	}
	public void setRegCode(String regCode) {
		this.regCode = regCode;
	}
	public String getMonthName() {
		return monthName;
	}
	public void setMonthName(String monthName) {
		this.monthName = monthName;
	}
	
	private List<TerritorySalesBean> terrAllocationReport;
	private List<TerritorySalesBean> territoryWiseReport;
	private List<Map<String, Object>> territorycodeList;
	private Map<String, List<TerritorySalesBean>> terrAllocationAllReport;
	private Map<String, List<TerritorySalesBean>> terrAllocationAllTotalReport;
	private List<TerritorySalesBean> territory;
	
	

	public Map<String, List<TerritorySalesBean>> getTerrAllocationAllTotalReport() {
		return terrAllocationAllTotalReport;
	}
	public void setTerrAllocationAllTotalReport(Map<String, List<TerritorySalesBean>> terrAllocationAllTotalReport) {
		this.terrAllocationAllTotalReport = terrAllocationAllTotalReport;
	}
	public List<TerritorySalesBean> getTerritory() {
		return territory;
	}
	public void setTerritory(List<TerritorySalesBean> territory) {
		this.territory = territory;
	}
	public List<Map<String, Object>> getTerritorycodeList() {
		return territorycodeList;
	}
	public void setTerritorycodeList(List<Map<String, Object>> territorycodeList) {
		this.territorycodeList = territorycodeList;
	}
	public Map<String, List<TerritorySalesBean>> getTerrAllocationAllReport() {
		return terrAllocationAllReport;
	}
	public void setTerrAllocationAllReport(Map<String, List<TerritorySalesBean>> terrAllocationAllReport) {
		this.terrAllocationAllReport = terrAllocationAllReport;
	}
	public List<TerritorySalesBean> getTerrAllocationReport() {
		return terrAllocationReport;
	}
	public void setTerrAllocationReport(List<TerritorySalesBean> terrAllocationReport) {
		this.terrAllocationReport = terrAllocationReport;
	}
	public List<TerritorySalesBean> getTerritoryWiseReport() {
		return territoryWiseReport;
	}
	public void setTerritoryWiseReport(List<TerritorySalesBean> territoryWiseReport) {
		this.territoryWiseReport = territoryWiseReport;
	}

	private String location;



	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	
	private String regionNew;
	private String countryNew;



	public String getRegionNew() {
		return regionNew;
	}
	public void setRegionNew(String regionNew) {
		this.regionNew = regionNew;
	}
	public String getCountryNew() {
		return countryNew;
	}
	public void setCountryNew(String countryNew) {
		this.countryNew = countryNew;
	}
	
	private String requestedBy;
	private String requestedDate;
	private String approvedBy;
	private String approveStartDate;
	private String approveEndDate;
	private boolean requestedFlag;
	private boolean approvedFlag;
	private String requestDetails;
	private boolean hourFlag;
	private boolean monthFlag;
	
    public boolean isMonthFlag() {
		return monthFlag;
	}
	public void setMonthFlag(boolean monthFlag) {
		this.monthFlag = monthFlag;
	}
	public boolean isHourFlag() {
		return hourFlag;
	}
	public void setHourFlag(boolean hourFlag) {
		this.hourFlag = hourFlag;
	}
	public String getRequestDetails() {
		return requestDetails;
	}
	public void setRequestDetails(String requestDetails) {
		this.requestDetails = requestDetails;
	}
	public String getRequestedBy() {
		return requestedBy;
	}
	public void setRequestedBy(String requestedBy) {
		this.requestedBy = requestedBy;
	}
	public String getRequestedDate() {
		return requestedDate;
	}
	public void setRequestedDate(String requestedDate) {
		this.requestedDate = requestedDate;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public String getApproveStartDate() {
		return approveStartDate;
	}
	public void setApproveStartDate(String approveStartDate) {
		this.approveStartDate = approveStartDate;
	}
	public String getApproveEndDate() {
		return approveEndDate;
	}
	public void setApproveEndDate(String approveEndDate) {
		this.approveEndDate = approveEndDate;
	}
	public boolean isRequestedFlag() {
		return requestedFlag;
	}
	public void setRequestedFlag(boolean requestedFlag) {
		this.requestedFlag = requestedFlag;
	}
	public boolean isApprovedFlag() {
		return approvedFlag;
	}
	public void setApprovedFlag(boolean approvedFlag) {
		this.approvedFlag = approvedFlag;
	}
	
	
}
