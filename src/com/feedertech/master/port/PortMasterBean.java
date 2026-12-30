package com.feedertech.master.port;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
@AuditLoggableType(tableName = "PORT_MASTER", formCode = "F0039")
public class PortMasterBean {

	private String portCode;
	private String portName;
	private String countryId;
	private String countryName;
	private String portDesc;
	private String portEmail;
	private String portStatus;
	private String docksId;
	private String docksName;
	private String berthId;
	private String breachName;
	private String rtg;
	private String qgc;
	private String rmqc;
	private String rmgc;
	private String noOfCranes;
	private String referPoints;
	private String icd;
	private String reachStack;
	private String modifiedBy;
	private String modifiedDate;
	private String empName;
	private String emptyHandlers;
	private String websiteAddress;
	private String portIsoCode;
	private long transFreeDays;
	private boolean success;
	private boolean isEdit;
	private List<String> mulPort = new ArrayList<>();
	private String terminalCodes;
	private String portType;
	private String isPort;
	private String createdBy;
	private String createdDate;
	private String querycheck;
	private String schematype;
	private String tabletype;
	private String table;

	/** Query Editor: run every statement of the script in one transaction. */
	private boolean runInTransaction;

	/** Query Editor: columns to include when generating INSERT scripts. */
	private java.util.List<String> columnList;

	public boolean isRunInTransaction() {
		return runInTransaction;
	}

	public void setRunInTransaction(boolean runInTransaction) {
		this.runInTransaction = runInTransaction;
	}

	public java.util.List<String> getColumnList() {
		return columnList;
	}

	public void setColumnList(java.util.List<String> columnList) {
		this.columnList = columnList;
	}
	private String dstsymb;
	private String dstimezone;
	private String stdsymb;
	private String stdtimezone;
	private String portIsoName;
	
	
	
	public String getDstsymb() {
		return dstsymb;
	}
	public void setDstsymb(String dstsymb) {
		this.dstsymb = dstsymb;
	}
	public String getDstimezone() {
		return dstimezone;
	}
	public void setDstimezone(String dstimezone) {
		this.dstimezone = dstimezone;
	}
	public String getStdsymb() {
		return stdsymb;
	}
	public void setStdsymb(String stdsymb) {
		this.stdsymb = stdsymb;
	}
	public String getStdtimezone() {
		return stdtimezone;
	}
	public void setStdtimezone(String stdtimezone) {
		this.stdtimezone = stdtimezone;
	}
	public String getQuerycheck() {
		return querycheck;
	}
	public void setQuerycheck(String querycheck) {
		this.querycheck = querycheck;
	}
	public String getSchematype() {
		return schematype;
	}
	public void setSchematype(String schematype) {
		this.schematype = schematype;
	}
	public String getTabletype() {
		return tabletype;
	}
	public void setTabletype(String tabletype) {
		this.tabletype = tabletype;
	}
	public String getTable() {
		return table;
	}
	public void setTable(String table) {
		this.table = table;
	}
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




	private String id;

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	private String text;

	@AuditLoggable(fieldName = "PORT_CODE", displayName = "Port Code")
	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	
	@AuditLoggable(fieldName = "PORT_NAME", displayName = "Port Name")
	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}
	@AuditLoggable(fieldName = "country_id", displayName = "Country")
	public String getCountryId() {
		return countryId;
	}

	public void setCountryId(String countryId) {
		this.countryId = countryId;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public String getPortDesc() {
		return portDesc;
	}

	public void setPortDesc(String portDesc) {
		this.portDesc = portDesc;
	}
	@AuditLoggable(fieldName = "port_email", displayName = "Port Email")
	public String getPortEmail() {
		return portEmail;
	}

	public void setPortEmail(String portEmail) {
		this.portEmail = portEmail;
	}

	public String getPortStatus() {
		return portStatus;
	}

	public void setPortStatus(String portStatus) {
		this.portStatus = portStatus;
	}
	public String getDocksId() {
		return docksId;
	}

	public void setDocksId(String docksId) {
		this.docksId = docksId;
	}

	public String getBerthId() {
		return berthId;
	}

	public void setBerthId(String berthId) {
		this.berthId = berthId;
	}
	@AuditLoggable(fieldName = "rtg", displayName = "RTG")
	public String getRtg() {
		return rtg;
	}

	public void setRtg(String rtg) {
		this.rtg = rtg;
	}
	@AuditLoggable(fieldName = "qgc", displayName = "QGC")
	public String getQgc() {
		return qgc;
	}

	public void setQgc(String qgc) {
		this.qgc = qgc;
	}
	@AuditLoggable(fieldName = "rmqc", displayName = "RMQC")
	public String getRmqc() {
		return rmqc;
	}

	public void setRmqc(String rmqc) {
		this.rmqc = rmqc;
	}
	@AuditLoggable(fieldName = "rmgc", displayName = "RMGC")
	public String getRmgc() {
		return rmgc;
	}

	public void setRmgc(String rmgc) {
		this.rmgc = rmgc;
	}
	@AuditLoggable(fieldName = "no_Of_cranes", displayName = "No Of Cranes")
	public String getNoOfCranes() {
		return noOfCranes;
	}

	public void setNoOfCranes(String noOfCranes) {
		this.noOfCranes = noOfCranes;
	}
	@AuditLoggable(fieldName = "reefer_points", displayName = "Refer Points")
	public String getReferPoints() {
		return referPoints;
	}

	public void setReferPoints(String referPoints) {
		this.referPoints = referPoints;
	}
	@AuditLoggable(fieldName = "icd", displayName = "ICD")
	public String getIcd() {
		return icd;
	}

	public void setIcd(String icd) {
		this.icd = icd;
	}
	@AuditLoggable(fieldName = "reach_stack", displayName = "Reach Stack")
	public String getReachStack() {
		return reachStack;
	}

	public void setReachStack(String reachStack) {
		this.reachStack = reachStack;
	}
	@AuditLoggable(fieldName = "empty_handlers", displayName = "Empty Handlers")
	public String getEmptyHandlers() {
		return emptyHandlers;
	}

	public void setEmptyHandlers(String emptyHandlers) {
		this.emptyHandlers = emptyHandlers;
	}
	@AuditLoggable(fieldName = "website_address", displayName = "Web side Address")
	public String getWebsiteAddress() {
		return websiteAddress;
	}

	public void setWebsiteAddress(String websiteAddress) {
		this.websiteAddress = websiteAddress;
	}
	@AuditLoggable(fieldName = "port_iso_code", displayName = "Port ISO Code")
	public String getPortIsoCode() {
		return portIsoCode;
	}

	public void setPortIsoCode(String portIsoCode) {
		this.portIsoCode = portIsoCode;
	}

	@AuditLoggable(fieldName = "docks_id", displayName = "Docks Name")
	public String getDocksName() {
		return docksName;
	}

	public void setDocksName(String docksName) {
		this.docksName = docksName;
	}
	@AuditLoggable(fieldName = "breach_id", displayName = "Breach Name")
	public String getBreachName() {
		return breachName;
	}

	public void setBreachName(String breachName) {
		this.breachName = breachName;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public boolean getisEdit() {
		return isEdit;
	}

	public void setisEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public List getMulPort() {
		return mulPort;
	}

	public void setMulPort(List mulPort) {
		this.mulPort = mulPort;
	}

	public void setMulPortItem(String Port) {
		this.mulPort.add(Port);
	}
	@AuditLoggable(fieldName = "port_status", displayName = "Port TYpe")
	public String getPortType() {
		return portType;
	}

	public void setPortType(String portType) {
		this.portType = portType;
	}
	@AuditLoggable(fieldName = "is_port", displayName = "is Port")
	public String getIsPort() {
		return isPort;
	}

	public void setIsPort(String isPort) {
		this.isPort = isPort;
	}
	@AuditLoggable(fieldName = "terminal_codes", displayName = "Terminal Codes")
	public String getTerminalCodes() {
		return terminalCodes;
	}

	public void setTerminalCodes(String terminalCodes) {
		this.terminalCodes = terminalCodes;
	}
	@AuditLoggable(fieldName = "trans_free_days", displayName = "Trans Free Days")
	public long getTransFreeDays() {
		return transFreeDays;
	}

	public void setTransFreeDays(long transFreeDays) {
		this.transFreeDays = transFreeDays;
	}
	public String getPortIsoName() {
		return portIsoName;
	}
	public void setPortIsoName(String portIsoName) {
		this.portIsoName = portIsoName;
	}

	

	



}
