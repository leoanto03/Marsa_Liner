package com.feedertech.salesmktg.transRevRpt;

import java.util.HashMap;
import java.util.List;

public class InvoiceApprovalBean {
	
	private double thccostaed;
	private double thccostusd;
	private double port_invoice_cost;
	private double invoice_amt;
	private String invoice_no;
	private String remarks;
	private String status;
	private String loading_id;
	private List<InvoiceApprovalBean> containerList;
	private String container_no;
	private String container_type;
	private double  rate;
	private boolean is_invoiced;
	private int countcontainer;
	private String typedata;
	private double amt20aed;
	private double amt40aed;
	private String contr_type;
	private String slot_size;
	private double cont20;
	private double cont40;
	private double dbaed;
	private double dbusd;
	private int invoiceapprovalId;
	private String voyageId;
	private String pot;
	
	
	private String voyage_id; 
	private String potisocode; 
	private double loadladenaed; 
	private double loadladenusd;
	private double loadladen20; 
	private double loadladen40;
	private double loademptyaed;
	private double loademptyusd;
	private double loadempty20;
	private double loadempty40; 
	private double dischargeladen20;
	private double dischargeladen40;
	private double dischargeladenaed;
	private double dischargeladenusd; 
	private double  dischargeempty20; 
	private double dischargeempty40; 
	private double dischargeemptyaed; 
	private double dischargeemptyusd; 
	private double load_empty_20cont; 
	private double load_empty_40cont; 
	private double load_laden_20cont; 
	private double load_laden_40cont; 
	private double dis_empty_20cont; 
	private double dis_empty_40cont; 
	private double dis_laden_20cont; 
	private double dis_laden_40cont; 
	private double discharge_laden_port_cost; 
	private double discharge_empty_port_cost; 
	private double load_laden_port_cost; 
	private double load_empty_port_cost; 
	private String discharge_laden_status; 
	private String discharge_empty_status;
	private String load_laden_status; 
	private String load_empty_status; 
	private String discharge_laden_remarks; 
	private String discharge_empty_remarks; 
	private String load_laden_remarks; 
	private String load_empty_remarks; 
	private String discharge_laden_invoice_no; 
	private String discharge_empty_invoice_no; 
	private String load_laden_invoice_no; 
	private String load_empty_invoice_no; 
	private String journal_no ;
	 
	private String conn_voyage;
	private String dataOfIssue;
	private String lineCode;
	private String loadingremarks;
	 private String checkappornot;
	 private String shipmentterms;
	 private double accrualsthc;
	 private double tblcyfocost; 
	 private String voyage;
	 private String dischargevoyage;
		private boolean shortProvision; 
		private boolean excessProvision;
		private boolean allocType;
		private List accuralThcData;
		public String dischargeEmpty;
		public String dischargeLaden;
		public String loadEmpty;
		public String Laden;
		public String invoiceforallInv;
		public HashMap<String,HashMap<String,Object>> loadwisethc;
		public HashMap<String,HashMap<String,Object>> voywisethc;
		public String reason;
		private List oldPIAList;
		
		private String shipmentterm;
		private String flag;
		private String stack_usage;

		private String dischargedt;
		private String message;
		private String currency;
		private double exrate;
		private String port;
		
		
		
	
	public String getPort() {
			return port;
		}
		public void setPort(String port) {
			this.port = port;
		}
	public String getShipmentterm() {
			return shipmentterm;
		}
		public void setShipmentterm(String shipmentterm) {
			this.shipmentterm = shipmentterm;
		}
		public String getDischargedt() {
			return dischargedt;
		}
		public void setDischargedt(String dischargedt) {
			this.dischargedt = dischargedt;
		}
	public double getThccostaed() {
		return thccostaed;
	}
	public void setThccostaed(double thccostaed) {
		this.thccostaed = thccostaed;
	}
	public double getThccostusd() {
		return thccostusd;
	}
	public void setThccostusd(double thccostusd) {
		this.thccostusd = thccostusd;
	}
	public double getPort_invoice_cost() {
		return port_invoice_cost;
	}
	public void setPort_invoice_cost(double port_invoice_cost) {
		this.port_invoice_cost = port_invoice_cost;
	}
	public double getInvoice_amt() {
		return invoice_amt;
	}
	public void setInvoice_amt(double invoice_amt) {
		this.invoice_amt = invoice_amt;
	}
	public String getInvoice_no() {
		return invoice_no;
	}
	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getLoading_id() {
		return loading_id;
	}
	public void setLoading_id(String loading_id) {
		this.loading_id = loading_id;
	}
	public List<InvoiceApprovalBean> getContainerList() {
		return containerList;
	}
	public void setContainerList(List<InvoiceApprovalBean> containerList) {
		this.containerList = containerList;
	}
	public String getContainer_no() {
		return container_no;
	}
	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}
	public String getContainer_type() {
		return container_type;
	}
	public void setContainer_type(String container_type) {
		this.container_type = container_type;
	}
	public double getRate() {
		return rate;
	}
	public void setRate(double rate) {
		this.rate = rate;
	}
	public boolean isIs_invoiced() {
		return is_invoiced;
	}
	public void setIs_invoiced(boolean is_invoiced) {
		this.is_invoiced = is_invoiced;
	}
	public int getCountcontainer() {
		return countcontainer;
	}
	public void setCountcontainer(int countcontainer) {
		this.countcontainer = countcontainer;
	}
	public String getTypedata() {
		return typedata;
	}
	public void setTypedata(String typedata) {
		this.typedata = typedata;
	}
	public double getAmt20aed() {
		return amt20aed;
	}
	public void setAmt20aed(double amt20aed) {
		this.amt20aed = amt20aed;
	}
	public double getAmt40aed() {
		return amt40aed;
	}
	public void setAmt40aed(double amt40aed) {
		this.amt40aed = amt40aed;
	}
	public String getContr_type() {
		return contr_type;
	}
	public void setContr_type(String contr_type) {
		this.contr_type = contr_type;
	}
	public String getSlot_size() {
		return slot_size;
	}
	public void setSlot_size(String slot_size) {
		this.slot_size = slot_size;
	}
	public double getCont20() {
		return cont20;
	}
	public void setCont20(double cont20) {
		this.cont20 = cont20;
	}
	public double getCont40() {
		return cont40;
	}
	public void setCont40(double cont40) {
		this.cont40 = cont40;
	}
	public double getDbaed() {
		return dbaed;
	}
	public void setDbaed(double dbaed) {
		this.dbaed = dbaed;
	}
	public double getDbusd() {
		return dbusd;
	}
	public void setDbusd(double dbusd) {
		this.dbusd = dbusd;
	}
	public int getInvoiceapprovalId() {
		return invoiceapprovalId;
	}
	public void setInvoiceapprovalId(int invoiceapprovalId) {
		this.invoiceapprovalId = invoiceapprovalId;
	}
	public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}
	public String getPot() {
		return pot;
	}
	public void setPot(String pot) {
		this.pot = pot;
	}
	public String getVoyage_id() {
		return voyage_id;
	}
	public void setVoyage_id(String voyage_id) {
		this.voyage_id = voyage_id;
	}
	public String getPotisocode() {
		return potisocode;
	}
	public void setPotisocode(String potisocode) {
		this.potisocode = potisocode;
	}
	public double getLoadladenaed() {
		return loadladenaed;
	}
	public void setLoadladenaed(double loadladenaed) {
		this.loadladenaed = loadladenaed;
	}
	public double getLoadladenusd() {
		return loadladenusd;
	}
	public void setLoadladenusd(double loadladenusd) {
		this.loadladenusd = loadladenusd;
	}
	public double getLoadladen20() {
		return loadladen20;
	}
	public void setLoadladen20(double loadladen20) {
		this.loadladen20 = loadladen20;
	}
	public double getLoadladen40() {
		return loadladen40;
	}
	public void setLoadladen40(double loadladen40) {
		this.loadladen40 = loadladen40;
	}
	public double getLoademptyaed() {
		return loademptyaed;
	}
	public void setLoademptyaed(double loademptyaed) {
		this.loademptyaed = loademptyaed;
	}
	public double getLoademptyusd() {
		return loademptyusd;
	}
	public void setLoademptyusd(double loademptyusd) {
		this.loademptyusd = loademptyusd;
	}
	public double getLoadempty20() {
		return loadempty20;
	}
	public void setLoadempty20(double loadempty20) {
		this.loadempty20 = loadempty20;
	}
	public double getLoadempty40() {
		return loadempty40;
	}
	public void setLoadempty40(double loadempty40) {
		this.loadempty40 = loadempty40;
	}
	public double getDischargeladen20() {
		return dischargeladen20;
	}
	public void setDischargeladen20(double dischargeladen20) {
		this.dischargeladen20 = dischargeladen20;
	}
	public double getDischargeladen40() {
		return dischargeladen40;
	}
	public void setDischargeladen40(double dischargeladen40) {
		this.dischargeladen40 = dischargeladen40;
	}
	public double getDischargeladenaed() {
		return dischargeladenaed;
	}
	public void setDischargeladenaed(double dischargeladenaed) {
		this.dischargeladenaed = dischargeladenaed;
	}
	public double getDischargeladenusd() {
		return dischargeladenusd;
	}
	public void setDischargeladenusd(double dischargeladenusd) {
		this.dischargeladenusd = dischargeladenusd;
	}
	public double getDischargeempty20() {
		return dischargeempty20;
	}
	public void setDischargeempty20(double dischargeempty20) {
		this.dischargeempty20 = dischargeempty20;
	}
	public double getDischargeempty40() {
		return dischargeempty40;
	}
	public void setDischargeempty40(double dischargeempty40) {
		this.dischargeempty40 = dischargeempty40;
	}
	public double getDischargeemptyaed() {
		return dischargeemptyaed;
	}
	public void setDischargeemptyaed(double dischargeemptyaed) {
		this.dischargeemptyaed = dischargeemptyaed;
	}
	public double getDischargeemptyusd() {
		return dischargeemptyusd;
	}
	public void setDischargeemptyusd(double dischargeemptyusd) {
		this.dischargeemptyusd = dischargeemptyusd;
	}
	public double getLoad_empty_20cont() {
		return load_empty_20cont;
	}
	public void setLoad_empty_20cont(double load_empty_20cont) {
		this.load_empty_20cont = load_empty_20cont;
	}
	public double getLoad_empty_40cont() {
		return load_empty_40cont;
	}
	public void setLoad_empty_40cont(double load_empty_40cont) {
		this.load_empty_40cont = load_empty_40cont;
	}
	public double getLoad_laden_20cont() {
		return load_laden_20cont;
	}
	public void setLoad_laden_20cont(double load_laden_20cont) {
		this.load_laden_20cont = load_laden_20cont;
	}
	public double getLoad_laden_40cont() {
		return load_laden_40cont;
	}
	public void setLoad_laden_40cont(double load_laden_40cont) {
		this.load_laden_40cont = load_laden_40cont;
	}
	public double getDis_empty_20cont() {
		return dis_empty_20cont;
	}
	public void setDis_empty_20cont(double dis_empty_20cont) {
		this.dis_empty_20cont = dis_empty_20cont;
	}
	public double getDis_empty_40cont() {
		return dis_empty_40cont;
	}
	public void setDis_empty_40cont(double dis_empty_40cont) {
		this.dis_empty_40cont = dis_empty_40cont;
	}
	public double getDis_laden_20cont() {
		return dis_laden_20cont;
	}
	public void setDis_laden_20cont(double dis_laden_20cont) {
		this.dis_laden_20cont = dis_laden_20cont;
	}
	public double getDis_laden_40cont() {
		return dis_laden_40cont;
	}
	public void setDis_laden_40cont(double dis_laden_40cont) {
		this.dis_laden_40cont = dis_laden_40cont;
	}
	public double getDischarge_laden_port_cost() {
		return discharge_laden_port_cost;
	}
	public void setDischarge_laden_port_cost(double discharge_laden_port_cost) {
		this.discharge_laden_port_cost = discharge_laden_port_cost;
	}
	public double getDischarge_empty_port_cost() {
		return discharge_empty_port_cost;
	}
	public void setDischarge_empty_port_cost(double discharge_empty_port_cost) {
		this.discharge_empty_port_cost = discharge_empty_port_cost;
	}
	public double getLoad_laden_port_cost() {
		return load_laden_port_cost;
	}
	public void setLoad_laden_port_cost(double load_laden_port_cost) {
		this.load_laden_port_cost = load_laden_port_cost;
	}
	public double getLoad_empty_port_cost() {
		return load_empty_port_cost;
	}
	public void setLoad_empty_port_cost(double load_empty_port_cost) {
		this.load_empty_port_cost = load_empty_port_cost;
	}
	public String getDischarge_laden_status() {
		return discharge_laden_status;
	}
	public void setDischarge_laden_status(String discharge_laden_status) {
		this.discharge_laden_status = discharge_laden_status;
	}
	public String getDischarge_empty_status() {
		return discharge_empty_status;
	}
	public void setDischarge_empty_status(String discharge_empty_status) {
		this.discharge_empty_status = discharge_empty_status;
	}
	public String getLoad_laden_status() {
		return load_laden_status;
	}
	public void setLoad_laden_status(String load_laden_status) {
		this.load_laden_status = load_laden_status;
	}
	public String getLoad_empty_status() {
		return load_empty_status;
	}
	public void setLoad_empty_status(String load_empty_status) {
		this.load_empty_status = load_empty_status;
	}
	public String getDischarge_laden_remarks() {
		return discharge_laden_remarks;
	}
	public void setDischarge_laden_remarks(String discharge_laden_remarks) {
		this.discharge_laden_remarks = discharge_laden_remarks;
	}
	public String getDischarge_empty_remarks() {
		return discharge_empty_remarks;
	}
	public void setDischarge_empty_remarks(String discharge_empty_remarks) {
		this.discharge_empty_remarks = discharge_empty_remarks;
	}
	public String getLoad_laden_remarks() {
		return load_laden_remarks;
	}
	public void setLoad_laden_remarks(String load_laden_remarks) {
		this.load_laden_remarks = load_laden_remarks;
	}
	public String getLoad_empty_remarks() {
		return load_empty_remarks;
	}
	public void setLoad_empty_remarks(String load_empty_remarks) {
		this.load_empty_remarks = load_empty_remarks;
	}
	public String getDischarge_laden_invoice_no() {
		return discharge_laden_invoice_no;
	}
	public void setDischarge_laden_invoice_no(String discharge_laden_invoice_no) {
		this.discharge_laden_invoice_no = discharge_laden_invoice_no;
	}
	public String getDischarge_empty_invoice_no() {
		return discharge_empty_invoice_no;
	}
	public void setDischarge_empty_invoice_no(String discharge_empty_invoice_no) {
		this.discharge_empty_invoice_no = discharge_empty_invoice_no;
	}
	public String getLoad_laden_invoice_no() {
		return load_laden_invoice_no;
	}
	public void setLoad_laden_invoice_no(String load_laden_invoice_no) {
		this.load_laden_invoice_no = load_laden_invoice_no;
	}
	public String getLoad_empty_invoice_no() {
		return load_empty_invoice_no;
	}
	public void setLoad_empty_invoice_no(String load_empty_invoice_no) {
		this.load_empty_invoice_no = load_empty_invoice_no;
	}
	public String getJournal_no() {
		return journal_no;
	}
	public void setJournal_no(String journal_no) {
		this.journal_no = journal_no;
	}
	public String getConn_voyage() {
		return conn_voyage;
	}
	public void setConn_voyage(String conn_voyage) {
		this.conn_voyage = conn_voyage;
	}
	public String getDataOfIssue() {
		return dataOfIssue;
	}
	public void setDataOfIssue(String dataOfIssue) {
		this.dataOfIssue = dataOfIssue;
	}
	public String getLineCode() {
		return lineCode;
	}
	public void setLineCode(String lineCode) {
		this.lineCode = lineCode;
	}
	public String getLoadingremarks() {
		return loadingremarks;
	}
	public void setLoadingremarks(String loadingremarks) {
		this.loadingremarks = loadingremarks;
	}
	public String getCheckappornot() {
		return checkappornot;
	}
	public void setCheckappornot(String checkappornot) {
		this.checkappornot = checkappornot;
	}
	public String getShipmentterms() {
		return shipmentterms;
	}
	public void setShipmentterms(String shipmentterms) {
		this.shipmentterms = shipmentterms;
	}
	public double getAccrualsthc() {
		return accrualsthc;
	}
	public void setAccrualsthc(double accrualsthc) {
		this.accrualsthc = accrualsthc;
	}
	public double getTblcyfocost() {
		return tblcyfocost;
	}
	public void setTblcyfocost(double tblcyfocost) {
		this.tblcyfocost = tblcyfocost;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getDischargevoyage() {
		return dischargevoyage;
	}
	public void setDischargevoyage(String dischargevoyage) {
		this.dischargevoyage = dischargevoyage;
	}
	public boolean isShortProvision() {
		return shortProvision;
	}
	public void setShortProvision(boolean shortProvision) {
		this.shortProvision = shortProvision;
	}
	public boolean isExcessProvision() {
		return excessProvision;
	}
	public void setExcessProvision(boolean excessProvision) {
		this.excessProvision = excessProvision;
	}
	public boolean isAllocType() {
		return allocType;
	}
	public void setAllocType(boolean allocType) {
		this.allocType = allocType;
	}
	public List getAccuralThcData() {
		return accuralThcData;
	}
	public void setAccuralThcData(List accuralThcData) {
		this.accuralThcData = accuralThcData;
	}
	public String getInvoiceforallInv() {
		return invoiceforallInv;
	}
	public void setInvoiceforallInv(String invoiceforallInv) {
		this.invoiceforallInv = invoiceforallInv;
	}
	public HashMap<String, HashMap<String, Object>> getLoadwisethc() {
		return loadwisethc;
	}
	public void setLoadwisethc(HashMap<String, HashMap<String, Object>> loadwisethc) {
		this.loadwisethc = loadwisethc;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public List getOldPIAList() {
		return oldPIAList;
	}
	public void setOldPIAList(List oldPIAList) {
		this.oldPIAList = oldPIAList;
	}
	public HashMap<String, HashMap<String, Object>> getVoywisethc() {
		return voywisethc;
	}
	public void setVoywisethc(HashMap<String, HashMap<String, Object>> voywisethc) {
		this.voywisethc = voywisethc;
	}
	 
 
	private double oog20Aed;
	private double oog40Aed;
	private double imco20Aed;
	private double imco40Aed;

	private double contOOG20;
	private double contOOG40;
	private double contIMCO20;
	private double contIMCO40;
	
	public String getDischargeEmpty() {
		return dischargeEmpty;
	}
	public void setDischargeEmpty(String dischargeEmpty) {
		this.dischargeEmpty = dischargeEmpty;
	}
	public String getDischargeLaden() {
		return dischargeLaden;
	}
	public void setDischargeLaden(String dischargeLaden) {
		this.dischargeLaden = dischargeLaden;
	}
	public String getLoadEmpty() {
		return loadEmpty;
	}
	public void setLoadEmpty(String loadEmpty) {
		this.loadEmpty = loadEmpty;
	}
	public String getLaden() {
		return Laden;
	}
	public void setLaden(String laden) {
		Laden = laden;
	}
	public double getOog20Aed() {
		return oog20Aed;
	}
	public void setOog20Aed(double oog20Aed) {
		this.oog20Aed = oog20Aed;
	}
	public double getOog40Aed() {
		return oog40Aed;
	}
	public void setOog40Aed(double oog40Aed) {
		this.oog40Aed = oog40Aed;
	}
	public double getImco20Aed() {
		return imco20Aed;
	}
	public void setImco20Aed(double imco20Aed) {
		this.imco20Aed = imco20Aed;
	}
	public double getImco40Aed() {
		return imco40Aed;
	}
	public void setImco40Aed(double imco40Aed) {
		this.imco40Aed = imco40Aed;
	}
	public double getContOOG20() {
		return contOOG20;
	}
	public void setContOOG20(double contOOG20) {
		this.contOOG20 = contOOG20;
	}
	public double getContOOG40() {
		return contOOG40;
	}
	public void setContOOG40(double contOOG40) {
		this.contOOG40 = contOOG40;
	}
	public double getContIMCO20() {
		return contIMCO20;
	}
	public void setContIMCO20(double contIMCO20) {
		this.contIMCO20 = contIMCO20;
	}
	public double getContIMCO40() {
		return contIMCO40;
	}
	public void setContIMCO40(double contIMCO40) {
		this.contIMCO40 = contIMCO40;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public double getExrate() {
		return exrate;
	}
	public void setExrate(double exrate) {
		this.exrate = exrate;
	}
	public String getFlag() {
		return flag;
	}
	public void setFlag(String flag) {
		this.flag = flag;
	}
	public String getStack_usage() {
		return stack_usage;
	}
	public void setStack_usage(String stack_usage) {
		this.stack_usage = stack_usage;
	}
	
	
	
	
	
}
