package com.feedertech.master.crmCustomer;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;



@AuditLoggableType(tableName = "customer_master", formCode = "F0040")
public class CRMCustomer {	
	public String getLevel1() {
		return level1;
	}
	public void setLevel1(String level1) {
		this.level1 = level1;
	}
	public String getLevel2() {
		return level2;
	}
	public void setLevel2(String level2) {
		this.level2 = level2;
	}
	public String custCode;
	public String  deptName;
	public String  dob;
	public String  sob;
	public String  iecode;
	public String  haucode;
	public String rpName;
	public String trade;
	public String salesname;
	public String polinvoice;
	public String podinvoice;
	public String poldetinvoice;
	public String poddetinvoice;
	public String excemption;
	public String password;
	public String userid;
	public String nop;
	public String dob1;
	public String region;
	public String country;
	public String approvedDays;
	public String approvedValue;
	public String creditAprovedBy;
	public String validTill;
	public String isCreditApp;
	public String level1;
	public String level2;
	public String sezCustomer;
	public String sezWp;
	private Boolean istendExRcheck;
	private Double  tenderExrate;	
	private Boolean blcreationcheck;

	public String getSezWp() {
		return sezWp;
	}
	public void setSezWp(String sezWp) {
		this.sezWp = sezWp;
	}
	public String customerLocation;
	public String custLocation;
	public String salescallAutoId;
    public String executive;
    public String visitDate;
    public String personMet;
    public String customer;
    public String nextCallDate;
    public String customerCatType;
    public String vendor;
    
	public String getNextCallDate() {
		return nextCallDate;
	}
	public void setNextCallDate(String nextCallDate) {
		this.nextCallDate = nextCallDate;
	}
	public String getCustLocation() {
		return custLocation;
	}
	public void setCustLocation(String custLocation) {
		this.custLocation = custLocation;
	}
	public String getSalescallAutoId() {
		return salescallAutoId;
	}
	public void setSalescallAutoId(String salescallAutoId) {
		this.salescallAutoId = salescallAutoId;
	}
	public String getExecutive() {
		return executive;
	}
	public void setExecutive(String executive) {
		this.executive = executive;
	}
	public String getVisitDate() {
		return visitDate;
	}
	public void setVisitDate(String visitDate) {
		this.visitDate = visitDate;
	}
	public String getPersonMet() {
		return personMet;
	}
	public void setPersonMet(String personMet) {
		this.personMet = personMet;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getCustomerLocation() {
		return customerLocation;
	}
	public void setCustomerLocation(String customerLocation) {
		this.customerLocation = customerLocation;
	}
	public String getSezCustomer() {
		return sezCustomer;
	}
	public void setSezCustomer(String sezCustomer) {
		this.sezCustomer = sezCustomer;
	}
	public String getIsCreditApp() {
		return isCreditApp;
	}
	public void setIsCreditApp(String isCreditApp) {
		this.isCreditApp = isCreditApp;
	}
	public String bookDate;


	public String getApprovedDays() {
		return approvedDays;
	}
	public void setApprovedDays(String approvedDays) {
		this.approvedDays = approvedDays;
	}
	public String getApprovedValue() {
		return approvedValue;
	}
	public void setApprovedValue(String approvedValue) {
		this.approvedValue = approvedValue;
	}
	public String getCreditAprovedBy() {
		return creditAprovedBy;
	}
	public void setCreditAprovedBy(String creditAprovedBy) {
		this.creditAprovedBy = creditAprovedBy;
	}
	public String getValidTill() {
		return validTill;
	}
	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}
	public String userName;
	public String emailID;
	public String CustomerID;
	private Integer webRegUniqId;
	public Integer custCredential;
	public Integer checkExistCount;

	private String cargotype;
	private String freetime;
	private String remarks;
	private Integer teuval;
	private Integer tues;
	private String demFTPOL;
	private Double demWPOL;
	private String demINPOL;
	private Double demIAPOL;
	private String detFTPOL;
	private Double detWPOL;
	private String detINPOL;
	private Double detIAPOL;
	private String demFTPOD;
	private Double demWPOD;
	private String demINPOD;
	private Double demIAPOD;
	private String detFTPOD;
	private Double detWPOD;
	private String detINPOD;
	private Double detIAPOD;
	private Double bookingtotrev;
	private String commodity;
	private String cancel_dt;
	private String cancel_remarks;
 
	private String blno;
 	private String alloted_dt;
 	private String transactionno;
	private Integer invoiceVal;
	private String receipt_voucher_no;
	private String credittype;
	
	private String quotation;
	private String detention_code;
	private Integer teuvol;
	private String polusd;
	private String podusd;
	private String polfreedays;
	private String podfreedays;
	
	
	//detention report customer view
	private String detention;
	private String demurrage;
	
	
 	 

	
	public Double getBookingtotrev() {
		return bookingtotrev;
	}
	public void setBookingtotrev(Double bookingtotrev) {
		this.bookingtotrev = bookingtotrev;
	}
	public String getDetention() {
		return detention;
	}
	public void setDetention(String detention) {
		this.detention = detention;
	}
	public String getDemurrage() {
		return demurrage;
	}
	public void setDemurrage(String demurrage) {
		this.demurrage = demurrage;
	}
	public String getPolfreedays() {
		return polfreedays;
	}
	public void setPolfreedays(String polfreedays) {
		this.polfreedays = polfreedays;
	}
	public String getPodfreedays() {
		return podfreedays;
	}
	public void setPodfreedays(String podfreedays) {
		this.podfreedays = podfreedays;
	}
	public String getQuotation() {
		return quotation;
	}
	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}
	public String getDetention_code() {
		return detention_code;
	}
	public void setDetention_code(String detention_code) {
		this.detention_code = detention_code;
	}
	public Integer getTeuvol() {
		return teuvol;
	}
	public void setTeuvol(Integer teuvol) {
		this.teuvol = teuvol;
	}
	public String getPolusd() {
		return polusd;
	}
	public void setPolusd(String polusd) {
		this.polusd = polusd;
	}
	public String getPodusd() {
		return podusd;
	}
	public void setPodusd(String podusd) {
		this.podusd = podusd;
	}
	public Integer getInvoiceVal() {
		return invoiceVal;
	}
	public void setInvoiceVal(Integer invoiceVal) {
		this.invoiceVal = invoiceVal;
	}
	public String getBlno() {
		return blno;
	}
	public void setBlno(String blno) {
		this.blno = blno;
	}
	public String getAlloted_dt() {
		return alloted_dt;
	}
	public void setAlloted_dt(String alloted_dt) {
		this.alloted_dt = alloted_dt;
	}
	public String getTransactionno() {
		return transactionno;
	}
	public void setTransactionno(String transactionno) {
		this.transactionno = transactionno;
	}
	 
	public String getReceipt_voucher_no() {
		return receipt_voucher_no;
	}
	public void setReceipt_voucher_no(String receipt_voucher_no) {
		this.receipt_voucher_no = receipt_voucher_no;
	}
	public String getCredittype() {
		return credittype;
	}
	public void setCredittype(String credittype) {
		this.credittype = credittype;
	}
	public String getCancel_dt() {
		return cancel_dt;
	}
	public void setCancel_dt(String cancel_dt) {
		this.cancel_dt = cancel_dt;
	}
	public String getCancel_remarks() {
		return cancel_remarks;
	}
	public void setCancel_remarks(String cancel_remarks) {
		this.cancel_remarks = cancel_remarks;
	}
	public Integer getTeuval() {
		return teuval;
	}
	public void setTeuval(Integer teuval) {
		this.teuval = teuval;
	}

	public String getCommodity() {
		return commodity;
	}
	public void setCommodity(String commodity) {
		this.commodity = commodity;
	}
	public String getCargotype() {
		return cargotype;
	}
	public void setCargotype(String cargotype) {
		this.cargotype = cargotype;
	}
	public String getFreetime() {
		return freetime;
	}
	public void setFreetime(String freetime) {
		this.freetime = freetime;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public Integer getCheckExistCount() {
		return checkExistCount;
	}
	public void setCheckExistCount(Integer checkExistCount) {
		this.checkExistCount = checkExistCount;
	}
	public Integer getCustCredential() {
		return custCredential;
	}
	public void setCustCredential(Integer custCredential) {
		this.custCredential = custCredential;
	}
	public Integer getWebRegUniqId() {
		return webRegUniqId;
	}
	public void setWebRegUniqId(Integer webRegUniqId) {
		this.webRegUniqId = webRegUniqId;
	}
	public String getCustomerID() {
		return CustomerID;
	}
	public void setCustomerID(String customerID) {
		CustomerID = customerID;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEmailID() {
		return emailID;
	}
	public void setEmailID(String emailID) {
		this.emailID = emailID;
	}

	public String getNop() {
		return nop;
	}
	public void setNop(String nop) {
		this.nop = nop;
	}
	public String getDob1() {
		return dob1;
	}
	public void setDob1(String dob1) {
		this.dob1 = dob1;
	}
	public Boolean isblock;
	
	
	public String nongstView;
	public String isblockView;
	public String cargoView;
	
	
	
	
	
	
	
	public String getCargoView() {
		return cargoView;
	}
	public void setCargoView(String cargoView) {
		this.cargoView = cargoView;
	}
	public String getNongstView() {
		return nongstView;
	}
	public void setNongstView(String nongstView) {
		this.nongstView = nongstView;
	}
	public String getIsblockView() {
		return isblockView;
	}
	public void setIsblockView(String isblockView) {
		this.isblockView = isblockView;
	}
	public Boolean getIsblock() {
		return isblock;
	}
	public void setIsblock(Boolean isblock) {
		this.isblock = isblock;
	}
	public String getExcemption() {
		return excemption;
	}
	public void setExcemption(String excemption) {
		this.excemption = excemption;
	}
	public String getUserid() {
		return userid;
	}
	public void setUserid(String userid) {
		this.userid = userid;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getSalesname() {
		return salesname;
	}
	public void setSalesname(String salesname) {
		this.salesname = salesname;
	}
	public String getTrade() {
		return trade;
	}
	public void setTrade(String trade) {
		this.trade = trade;
	}
	public String territoryCode;
	public String website;

	public String keyName;

	public String getTerritoryCode() {
		return territoryCode;
	}
	public void setTerritoryCode(String territoryCode) {
		this.territoryCode = territoryCode;
	}
	public String getWebsite() {
		return website;
	}
	public void setWebsite(String website) {
		this.website = website;
	}
	public String getKeyName() {
		return keyName;
	}
	public void setKeyName(String keyName) {
		this.keyName = keyName;
	}
	public String activeName;

	public String getCreatedon() {
		return createdon;
	}
	public void setCreatedon(String createdon) {
		this.createdon = createdon;
	}
	public String getModifiedby() {
		return modifiedby;
	}
	public void setModifiedby(String modifiedby) {
		this.modifiedby = modifiedby;
	}
	public String getModifiedon() {
		return modifiedon;
	}
	public void setModifiedon(String modifiedon) {
		this.modifiedon = modifiedon;
	}
	public String createdon;

	public String modifiedby;

	public String modifiedon;

	public String getRpName() {
		return rpName;
	}
	public void setRpName(String rpName) {
		this.rpName = rpName;
	}
	public String getActiveName() {
		return activeName;
	}
	public void setActiveName(String activeName) {
		this.activeName = activeName;
	}
	public String getIecode() {
		return iecode;
	}
	public void setIecode(String iecode) {
		this.iecode = iecode;
	}
	public String getHaucode() {
		return haucode;
	}
	public void setHaucode(String haucode) {
		this.haucode = haucode;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String  desgnName;
	public String  custTypeName;
	public String getCustTypeName() {
		return custTypeName;
	}
	public void setCustTypeName(String custTypeName) {
		this.custTypeName = custTypeName;
	}
	public String getDeptName() {
		return deptName;
	}
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	public String getDesgnName() {
		return desgnName;
	}
	public void setDesgnName(String desgnName) {
		this.desgnName = desgnName;
	}
	public String  custname ;
	public String  custshortname; 
	public String  address; 
	public String  officeno ;
	public String  area ;
	public String  telexno ;
	public String  countryname; 
	public String  state; 
	public String pinCode;
	public String IbanNo;
	public String custAcNo;
	public String bankAdd;
	public String fileformat;
	public String depttype;
	public String ctype;
	public String  dateofbirth;
	public String 	category1;
	public String 	natureofBusiness1;
	private String vesselOpr;
	private String activeStatus;
	public String 	panNo;

	public String year;
	public String month;
	
	
	
	
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getPinCode() {
		return pinCode;
	}
	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}
	private String notifyEmail;
	
	
	
	public String getNotifyEmail() {
		return notifyEmail;
	}
	public void setNotifyEmail(String notifyEmail) {
		this.notifyEmail = notifyEmail;
	}
	public String getPanNo() {
		return panNo;
	}
	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}
	public String getVesselOpr() {
		return vesselOpr;
	}
	public void setVesselOpr(String vesselOpr) {
		this.vesselOpr = vesselOpr;
	}
	public String getActiveStatus() {
		return activeStatus;
	}
	public void setActiveStatus(String activeStatus) {
		this.activeStatus = activeStatus;
	}
	public List<CRMCustomer> getCustomerDtl() {
		return customerDtl;
	}
	public void setCustomerDtl(List<CRMCustomer> customerDtl) {
		this.customerDtl = customerDtl;
	}
	private List<CRMCustomer> customerDtl;
	private List<CRMCustomer> customerDtl1;


	public List<CRMCustomer> getCustomerDtl1() {
		return customerDtl1;
	}
	public void setCustomerDtl1(List<CRMCustomer> customerDtl1) {
		this.customerDtl1 = customerDtl1;
	}
	public String	name;
	public String department;
	public String designation;
	public String emailId;
	public String mobileNo;
	public String telNo;
	public String dateofBirth;

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getTelNo() {
		return telNo;
	}
	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}
	public String getDateofBirth() {
		return dateofBirth;
	}
	public void setDateofBirth(String dateofBirth) {
		this.dateofBirth = dateofBirth;
	}
	public String 	compcons1;

	public String getNatureofBusiness1() {
		return natureofBusiness1;
	}
	public void setNatureofBusiness1(String natureofBusiness1) {
		this.natureofBusiness1 = natureofBusiness1;
	}
	public String getCompcons1() {
		return compcons1;
	}
	public void setCompcons1(String compcons1) {
		this.compcons1 = compcons1;
	}
	public Float  crdays;

	public Float getCrdays() {
		return crdays;
	}
	public void setCrdays(Float crdays) {
		this.crdays = crdays;
	}
	public String getCategory1() {
		return category1;
	}
	public void setCategory1(String category1) {
		this.category1 = category1;
	}
	
	public String getDateofbirth() {
		return dateofbirth;
	}
	public void setDateofbirth(String dateofbirth) {
		this.dateofbirth = dateofbirth;
	}
	public String getFileformat() {
		return fileformat;
	}
	public void setFileformat(String fileformat) {
		this.fileformat = fileformat;
	}
	public String getDepttype() {
		return depttype;
	}
	public void setDepttype(String depttype) {
		this.depttype = depttype;
	}
	public String getCtype() {
		return ctype;
	}
	public void setCtype(String ctype) {
		this.ctype = ctype;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String branchName;
	public String	category;
	public String getIbanNo() {
		return IbanNo;
	}
	public void setIbanNo(String ibanNo) {
		IbanNo = ibanNo;
	}
	public String getCustAcNo() {
		return custAcNo;
	}
	public void setCustAcNo(String custAcNo) {
		this.custAcNo = custAcNo;
	}
	public String getBankAdd() {
		return bankAdd;
	}
	public void setBankAdd(String bankAdd) {
		this.bankAdd = bankAdd;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getAcctInNameId() {
		return acctInNameId;
	}
	public void setAcctInNameId(String acctInNameId) {
		this.acctInNameId = acctInNameId;
	}
	public String getAcctInNameNo() {
		return acctInNameNo;
	}
	public void setAcctInNameNo(String acctInNameNo) {
		this.acctInNameNo = acctInNameNo;
	}
	public String getAcctInName() {
		return acctInName;
	}
	public void setAcctInName(String acctInName) {
		this.acctInName = acctInName;
	}
	public String getPropNo() {
		return propNo;
	}
	public void setPropNo(String propNo) {
		this.propNo = propNo;
	}
	public String getPropName() {
		return propName;
	}
	public void setPropName(String propName) {
		this.propName = propName;
	}
	public String getNatureofBusiness() {
		return natureofBusiness;
	}
	public void setNatureofBusiness(String natureofBusiness) {
		this.natureofBusiness = natureofBusiness;
	}
	public String getRegNo() {
		return regNo;
	}
	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getCompcons() {
		return compcons;
	}
	public void setCompcons(String compcons) {
		this.compcons = compcons;
	}
	public String getAddress1() {
		return address1;
	}
	public void setAddress1(String address1) {
		this.address1 = address1;
	}
	public String getAuthorId() {
		return authorId;
	}
	public void setAuthorId(String authorId) {
		this.authorId = authorId;
	}
	public String getAuthorNo() {
		return authorNo;
	}
	public void setAuthorNo(String authorNo) {
		this.authorNo = authorNo;
	}
	public String getAuthorName() {
		return authorName;
	}
	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}
	public String getDirectorId() {
		return directorId;
	}
	public void setDirectorId(String directorId) {
		this.directorId = directorId;
	}
	public String getDirectorNo() {
		return directorNo;
	}
	public void setDirectorNo(String directorNo) {
		this.directorNo = directorNo;
	}
	public String getDirectorName() {
		return directorName;
	}
	public void setDirectorName(String directorName) {
		this.directorName = directorName;
	}
	public String getLicenseNo() {
		return licenseNo;
	}
	public void setLicenseNo(String licenseNo) {
		this.licenseNo = licenseNo;
	}
	public String getTaxNo() {
		return taxNo;
	}
	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}
	public String getCodeNo() {
		return codeNo;
	}
	public void setCodeNo(String codeNo) {
		this.codeNo = codeNo;
	}
	public String getTradename() {
		return tradename;
	}
	public void setTradename(String tradename) {
		this.tradename = tradename;
	}
	public String bankName;
	public String acctInNameId;
	public String acctInNameNo;
	public String acctInName;
	public String propNo;
	public String propid;
	public String getPropid() {
		return propid;
	}
	public void setPropid(String propid) {
		this.propid = propid;
	}
	public String propName;
	public String natureofBusiness;
	public String regNo;
	public String fromDate;
	public String compcons;
	public String address1;
	public String authorId;
	public String authorNo;
	public String authorName;
	public String directorId;
	public String directorNo;
	public String directorName;
	public String licenseNo;
	public String taxNo;
	public String codeNo;
	public String companyRegDate;
	public String tradename;
	
	
	public Float  crlimit; 
	private String filename;
	public List<CRMCustomer> getFiles() {
		return files;
	}
	public void setFiles(List<CRMCustomer> files) {
		this.files = files;
	}
	private String filepath;
	private List<CRMCustomer> files;
	private List<CRMCustomer> files1;
	private List<CRMCustomer> files2;
	private List<CRMCustomer> files3;
	private List<CRMCustomer> filestax;
	private List<CRMCustomer> filesgst;

	
	public String getCompanyRegDate() {
		return companyRegDate;
	}
	public void setCompanyRegDate(String companyRegDate) {
		this.companyRegDate = companyRegDate;
	}
	public List<CRMCustomer> getFilesgst() {
		return filesgst;
	}
	public void setFilesgst(List<CRMCustomer> filesgst) {
		this.filesgst = filesgst;
	}
	public List<CRMCustomer> getFilestax() {
		return filestax;
	}
	public void setFilestax(List<CRMCustomer> filestax) {
		this.filestax = filestax;
	}
	public List<CRMCustomer> getFiles3() {
		return files3;
	}
	public void setFiles3(List<CRMCustomer> files3) {
		this.files3 = files3;
	}
	public List<CRMCustomer> getFiles2() {
		return files2;
	}
	public void setFiles2(List<CRMCustomer> files2) {
		this.files2 = files2;
	}
	public List<CRMCustomer> getFiles1() {
		return files1;
	}
	public void setFiles1(List<CRMCustomer> files1) {
		this.files1 = files1;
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
	public String  faxno ;
	public String  tan ;

	public String getTan() {
		return tan;
	}
	public void setTan(String tan) {
		this.tan = tan;
	}
	public String  exchangerate ;
	public String  email ;
	public String  currency ;
	public String  bookingemail ;
	public String  bookingperson; 
	public String  salesemail ;
	public String  salesperson ;
	public String  operationemail ;
	public String  operationperson; 
	public String  financeemail ;
	public String  financeperson; 
	public String  faxnum ;
	public String  invoiceEmail;
	public String  quotationNo; 
	public String pol;
	public String pod;
	public String quotationDate;
	public String validDate;
	public String status;
	public String getQuotationNo() {
		return quotationNo;
	}
	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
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
	public String getQuotationDate() {
		return quotationDate;
	}
	public void setQuotationDate(String quotationDate) {
		this.quotationDate = quotationDate;
	}
	public String getValidDate() {
		return validDate;
	}
	public void setValidDate(String validDate) {
		this.validDate = validDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public List<CRMCustomer> getList() {
		return list;
	}
	public void setList(List<CRMCustomer> list) {
		this.list = list;
	}
	public String  telnum ;
	public String  custcategory ;
	public String  financeattn; 
	private List<CRMCustomer> list;
	private List<CRMCustomer> ratereqlist;
	private List<CRMCustomer> invoicelist;
	private List<CRMCustomer> searchList;
	
	
	
private List<CRMCustomer> detailsList;
	
	
	public List<CRMCustomer> getDetailsList() {
		return detailsList;
	}
	public void setDetailsList(List<CRMCustomer> detailsList) {
		this.detailsList = detailsList;
	}
	public List<CRMCustomer> getSearchList() {
		return searchList;
	}
	public void setSearchList(List<CRMCustomer> searchList) {
		this.searchList = searchList;
	}
	public List<CRMCustomer> getRatereqlist() {
		return ratereqlist;
	}
	public List<CRMCustomer> getInvoicelist() {
		return invoicelist;
	}
	public void setInvoicelist(List<CRMCustomer> invoicelist) {
		this.invoicelist = invoicelist;
	}
	public void setRatereqlist(List<CRMCustomer> ratereqlist) {
		this.ratereqlist = ratereqlist;
	}
	private List<CRMCustomer> bookinglist;
	private List<CRMCustomer> detentionReport;
	private List<CRMCustomer> customermrge;
	private List<CRMCustomer> customerrep;
	private List<CRMCustomer> bookingCancellist;
	private List<CRMCustomer> webCustomerlist;

	
	
	public List<CRMCustomer> getDetentionReport() {
		return detentionReport;
	}
	public void setDetentionReport(List<CRMCustomer> detentionReport) {
		this.detentionReport = detentionReport;
	}
	public List<CRMCustomer> getWebCustomerlist() {
		return webCustomerlist;
	}
	public void setWebCustomerlist(List<CRMCustomer> webCustomerlist) {
		this.webCustomerlist = webCustomerlist;
	}
	public List<CRMCustomer> getBookingCancellist() {
		return bookingCancellist;
	}
	public void setBookingCancellist(List<CRMCustomer> bookingCancellist) {
		this.bookingCancellist = bookingCancellist;
	}
	public List<CRMCustomer> getBookinglist() {
		return bookinglist;
	}
	public List<CRMCustomer> getCustomermrge() {
		return customermrge;
	}
	public void setCustomermrge(List<CRMCustomer> customermrge) {
		this.customermrge = customermrge;
	}
	public List<CRMCustomer> getCustomerrep() {
		return customerrep;
	}
	public void setCustomerrep(List<CRMCustomer> customerrep) {
		this.customerrep = customerrep;
	}
	public void setBookinglist(List<CRMCustomer> bookinglist) {
		this.bookinglist = bookinglist;
	}
	public boolean  subslot; 
	public boolean shipper;
	public boolean consignee;
	public boolean notifyParty;
	public boolean agreementParty;
	public boolean jvPartner;
	public String  custType ;
	public String  transactionNo ;


	public String getTransactionNo() {
		return transactionNo;
	}
	public void setTransactionNo(String transactionNo) {
		this.transactionNo = transactionNo;
	}
	public String getBlNo() {
		return blNo;
	}
	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}
	public String getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}
	public String  blNo ;
	public String  transactionDate ;

	public boolean  creditcust; 
	public String  paymentcenter ;
	public String  companytype ;
	public boolean  active ;
	public String  controllingAgent ;
	
	public boolean  slotoperator; 
	public boolean relatedparty; 
	public boolean both; 
	
	public boolean  nongst ;

	public String  nonGstRemarks ;

	

	public boolean isNongst() {
		return nongst;
	}
	public void setNongst(boolean nongst) {
		this.nongst = nongst;
	}
	public String getNonGstRemarks() {
		return nonGstRemarks;
	}
	public void setNonGstRemarks(String nonGstRemarks) {
		this.nonGstRemarks = nonGstRemarks;
	}
	public boolean isBoth() {
		return both;
	}
	public void setBoth(boolean both) {
		this.both = both;
	}
	public boolean gencargo; 
	public boolean refercargo; 
	public boolean isGencargo() {
		return gencargo;
	}
	public void setGencargo(boolean gencargo) {
		this.gencargo = gencargo;
	}
	public boolean isRefercargo() {
		return refercargo;
	}
	public void setRefercargo(boolean refercargo) {
		this.refercargo = refercargo;
	}
	public boolean booking;
	public boolean pricing;
	public boolean operations;
	public boolean finance;
	public String  vatno; 
	public boolean  bl; 
	public String  city; 
	public String  attachedfile; 
	public String  isvessel;
	public String  bookingNo;
	
	public String getBookingNo() {
		return bookingNo;
	}
	public void setBookingNo(String bookingNo) {
		this.bookingNo = bookingNo;
	}
	public String getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(String bookingDate) {
		this.bookingDate = bookingDate;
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
	public String  bookingDate;
	public String  vessel;
	public String  voyage;
	public Boolean isSuccess;
	public String message;
	public String editdetails;
	public String getEditdetails() {
		return editdetails;
	}
	public void setEditdetails(String editdetails) {
		this.editdetails = editdetails;
	}
	public String id;
	public String text;
	public String id1;
	public String text1;
	public String id2;
	public String text2;
	
	public String  payer ;
	public String  acctHead;
	private String createdby;
	
	
	

	public String getCreatedby() {
		return createdby;
	}
	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getId1() {
		return id1;
	}
	public void setId1(String id1) {
		this.id1 = id1;
	}
	public String getText1() {
		return text1;
	}
	public void setText1(String text1) {
		this.text1 = text1;
	}
	public String getId2() {
		return id2;
	}
	public void setId2(String id2) {
		this.id2 = id2;
	}
	public String getText2() {
		return text2;
	}
	public void setText2(String text2) {
		this.text2 = text2;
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
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Boolean getIsSuccess() {
		return isSuccess;
	}
	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}
	public String getCustCode() {
		return custCode;
	}
	public void setCustCode(String custCode) {
		this.custCode = custCode;
	}
	
	@AuditLoggable(fieldName = "custname", displayName = "Customer Name")
	public String getCustname() {
		return custname;
	}
	public void setCustname(String custname) {
		this.custname = custname;
	}
	
	@AuditLoggable(fieldName = "custshortname", displayName = "Customer Short Name")
	public String getCustshortname() {
		return custshortname;
	}
	
	
	public void setCustshortname(String custshortname) {
		this.custshortname = custshortname;
	}
	
	@AuditLoggable(fieldName = "address", displayName = "Address")
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getOfficeno() {
		return officeno;
	}
	public void setOfficeno(String officeno) {
		this.officeno = officeno;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public String getTelexno() {
		return telexno;
	}
	public void setTelexno(String telexno) {
		this.telexno = telexno;
	}
	public String getCountryname() {
		return countryname;
	}
	public void setCountryname(String countryname) {
		this.countryname = countryname;
	}
	
	@AuditLoggable(fieldName = "crlimit", displayName = "Crlimit")
	public Float getCrlimit() {
		return crlimit;
	}
	public void setCrlimit(Float crlimit) {
		this.crlimit = crlimit;
	}
	public String getFaxno() {
		return faxno;
	}
	public void setFaxno(String faxno) {
		this.faxno = faxno;
	}
	public String getExchangerate() {
		return exchangerate;
	}
	public void setExchangerate(String exchangerate) {
		this.exchangerate = exchangerate;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getBookingemail() {
		return bookingemail;
	}
	public void setBookingemail(String bookingemail) {
		this.bookingemail = bookingemail;
	}
	public String getBookingperson() {
		return bookingperson;
	}
	public void setBookingperson(String bookingperson) {
		this.bookingperson = bookingperson;
	}
	public String getSalesemail() {
		return salesemail;
	}
	public void setSalesemail(String salesemail) {
		this.salesemail = salesemail;
	}
	public String getSalesperson() {
		return salesperson;
	}
	public void setSalesperson(String salesperson) {
		this.salesperson = salesperson;
	}
	public String getOperationemail() {
		return operationemail;
	}
	public void setOperationemail(String operationemail) {
		this.operationemail = operationemail;
	}
	public String getOperationperson() {
		return operationperson;
	}
	public void setOperationperson(String operationperson) {
		this.operationperson = operationperson;
	}
	public String getFinanceemail() {
		return financeemail;
	}
	public void setFinanceemail(String financeemail) {
		this.financeemail = financeemail;
	}
	public String getFinanceperson() {
		return financeperson;
	}
	public void setFinanceperson(String financeperson) {
		this.financeperson = financeperson;
	}
	public String getFaxnum() {
		return faxnum;
	}
	public void setFaxnum(String faxnum) {
		this.faxnum = faxnum;
	}
	public String getInvoiceEmail() {
		return invoiceEmail;
	}
	public void setInvoiceEmail(String invoiceEmail) {
		this.invoiceEmail = invoiceEmail;
	}
	public String getTelnum() {
		return telnum;
	}
	public void setTelnum(String telnum) {
		this.telnum = telnum;
	}
	
	@AuditLoggable(fieldName = "custcategory", displayName = "Customer Category")
	public String getCustcategory() {
		return custcategory;
	}
	public void setCustcategory(String custcategory) {
		this.custcategory = custcategory;
	}
	public String getFinanceattn() {
		return financeattn;
	}
	public void setFinanceattn(String financeattn) {
		this.financeattn = financeattn;
	}
	public boolean isSubslot() {
		return subslot;
	}
	public void setSubslot(boolean subslot) {
		this.subslot = subslot;
	}
	public boolean isShipper() {
		return shipper;
	}
	public void setShipper(boolean shipper) {
		this.shipper = shipper;
	}
	public boolean isConsignee() {
		return consignee;
	}
	public void setConsignee(boolean consignee) {
		this.consignee = consignee;
	}
	public boolean isNotifyParty() {
		return notifyParty;
	}
	public void setNotifyParty(boolean notifyParty) {
		this.notifyParty = notifyParty;
	}
	public boolean isAgreementParty() {
		return agreementParty;
	}
	public void setAgreementParty(boolean agreementParty) {
		this.agreementParty = agreementParty;
	}
	public boolean isJvPartner() {
		return jvPartner;
	}
	public void setJvPartner(boolean jvPartner) {
		this.jvPartner = jvPartner;
	}
	public String getCustType() {
		return custType;
	}
	public void setCustType(String custType) {
		this.custType = custType;
	}
	public boolean isCreditcust() {
		return creditcust;
	}
	public void setCreditcust(boolean creditcust) {
		this.creditcust = creditcust;
	}
	
	@AuditLoggable(fieldName = "paymentcenter", displayName = "Payment Center")
	public String getPaymentcenter() {
		return paymentcenter;
	}
	public void setPaymentcenter(String paymentcenter) {
		this.paymentcenter = paymentcenter;
	}
	public String getCompanytype() {
		return companytype;
	}
	public void setCompanytype(String companytype) {
		this.companytype = companytype;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
	public String getControllingAgent() {
		return controllingAgent;
	}
	public void setControllingAgent(String controllingAgent) {
		this.controllingAgent = controllingAgent;
	}
	public boolean isSlotoperator() {
		return slotoperator;
	}
	public void setSlotoperator(boolean slotoperator) {
		this.slotoperator = slotoperator;
	}
	public boolean isRelatedparty() {
		return relatedparty;
	}
	public void setRelatedparty(boolean relatedparty) {
		this.relatedparty = relatedparty;
	}
	public boolean isBooking() {
		return booking;
	}
	public void setBooking(boolean booking) {
		this.booking = booking;
	}
	public boolean isPricing() {
		return pricing;
	}
	public void setPricing(boolean pricing) {
		this.pricing = pricing;
	}
	public boolean isOperations() {
		return operations;
	}
	public void setOperations(boolean operations) {
		this.operations = operations;
	}
	public boolean isFinance() {
		return finance;
	}
	public void setFinance(boolean finance) {
		this.finance = finance;
	}
	public String getVatno() {
		return vatno;
	}
	public void setVatno(String vatno) {
		this.vatno = vatno;
	}
	public boolean isBl() {
		return bl;
	}
	public void setBl(boolean bl) {
		this.bl = bl;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getAttachedfile() {
		return attachedfile;
	}
	public void setAttachedfile(String attachedfile) {
		this.attachedfile = attachedfile;
	}
	public String getIsvessel() {
		return isvessel;
	}
	public void setIsvessel(String isvessel) {
		this.isvessel = isvessel;
	}
	public String getAcctHead() {
		return acctHead;
	}
	public void setAcctHead(String acctHead) {
		this.acctHead = acctHead;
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
	public String getPolinvoice() {
		return polinvoice;
	}
	public void setPolinvoice(String polinvoice) {
		this.polinvoice = polinvoice;
	}
	public String getPodinvoice() {
		return podinvoice;
	}
	public void setPodinvoice(String podinvoice) {
		this.podinvoice = podinvoice;
	}
	public String getPoldetinvoice() {
		return poldetinvoice;
	}
	public void setPoldetinvoice(String poldetinvoice) {
		this.poldetinvoice = poldetinvoice;
	}
	public String getPoddetinvoice() {
		return poddetinvoice;
	}
	public void setPoddetinvoice(String poddetinvoice) {
		this.poddetinvoice = poddetinvoice;
	}
	public String getSob() {
		return sob;
	}
	public void setSob(String sob) {
		this.sob = sob;
	}
	public Integer getTues() {
		return tues;
	}
	public void setTues(Integer tues) {
		this.tues = tues;
	}
	public String getDemFTPOL() {
		return demFTPOL;
	}
	public void setDemFTPOL(String demFTPOL) {
		this.demFTPOL = demFTPOL;
	}
	public Double getDemWPOL() {
		return demWPOL;
	}
	public void setDemWPOL(Double demWPOL) {
		this.demWPOL = demWPOL;
	}
	public String getDemINPOL() {
		return demINPOL;
	}
	public void setDemINPOL(String demINPOL) {
		this.demINPOL = demINPOL;
	}
	public Double getDemIAPOL() {
		return demIAPOL;
	}
	public void setDemIAPOL(Double demIAPOL) {
		this.demIAPOL = demIAPOL;
	}
	public String getDetFTPOL() {
		return detFTPOL;
	}
	public void setDetFTPOL(String detFTPOL) {
		this.detFTPOL = detFTPOL;
	}
	public Double getDetWPOL() {
		return detWPOL;
	}
	public void setDetWPOL(Double detWPOL) {
		this.detWPOL = detWPOL;
	}
	public String getDetINPOL() {
		return detINPOL;
	}
	public void setDetINPOL(String detINPOL) {
		this.detINPOL = detINPOL;
	}
	public Double getDetIAPOL() {
		return detIAPOL;
	}
	public void setDetIAPOL(Double detIAPOL) {
		this.detIAPOL = detIAPOL;
	}
	public String getDemFTPOD() {
		return demFTPOD;
	}
	public void setDemFTPOD(String demFTPOD) {
		this.demFTPOD = demFTPOD;
	}
	public Double getDemWPOD() {
		return demWPOD;
	}
	public void setDemWPOD(Double demWPOD) {
		this.demWPOD = demWPOD;
	}
	public String getDemINPOD() {
		return demINPOD;
	}
	public void setDemINPOD(String demINPOD) {
		this.demINPOD = demINPOD;
	}
	public Double getDemIAPOD() {
		return demIAPOD;
	}
	public void setDemIAPOD(Double demIAPOD) {
		this.demIAPOD = demIAPOD;
	}
	public String getDetFTPOD() {
		return detFTPOD;
	}
	public void setDetFTPOD(String detFTPOD) {
		this.detFTPOD = detFTPOD;
	}
	public Double getDetWPOD() {
		return detWPOD;
	}
	public void setDetWPOD(Double detWPOD) {
		this.detWPOD = detWPOD;
	}
	public String getDetINPOD() {
		return detINPOD;
	}
	public void setDetINPOD(String detINPOD) {
		this.detINPOD = detINPOD;
	}
	public Double getDetIAPOD() {
		return detIAPOD;
	}
	public void setDetIAPOD(Double detIAPOD) {
		this.detIAPOD = detIAPOD;
	}
	public String getBookDate() {
		return bookDate;
	}
	public void setBookDate(String bookDate) {
		this.bookDate = bookDate;
	}
	
	public Boolean getIstendExRcheck() {
		return istendExRcheck;
	}
	public void setIstendExRcheck(Boolean istendExRcheck) {
		this.istendExRcheck = istendExRcheck;
	}
	public Double getTenderExrate() {
		return tenderExrate;
	}
	public void setTenderExrate(Double tenderExrate) {
		this.tenderExrate = tenderExrate;
		
		
	}
	
	private String bookmonth;
	private String cnttype;
	private Integer d20_g;
	private Integer d40_g;
	private Integer r40_g;
	private Integer totd20_g;
	private Integer totd40_g;
	private Integer totr40_g;
	private Integer tottus;
	
	
	public Integer getTotd20_g() {
		return totd20_g;
	}
	public void setTotd20_g(Integer totd20_g) {
		this.totd20_g = totd20_g;
	}
	public Integer getTotd40_g() {
		return totd40_g;
	}
	public void setTotd40_g(Integer totd40_g) {
		this.totd40_g = totd40_g;
	}
	public Integer getTotr40_g() {
		return totr40_g;
	}
	public void setTotr40_g(Integer totr40_g) {
		this.totr40_g = totr40_g;
	}
	public Integer getTottus() {
		return tottus;
	}
	public void setTottus(Integer tottus) {
		this.tottus = tottus;
	}
	public Double getTotmom() {
		return totmom;
	}
	public void setTotmom(Double totmom) {
		this.totmom = totmom;
	}
	private Double totmom;
	

	public Integer getD20_g() {
		return d20_g;
	}
	public void setD20_g(Integer d20_g) {
		this.d20_g = d20_g;
	}
	public Integer getD40_g() {
		return d40_g;
	}
	public void setD40_g(Integer d40_g) {
		this.d40_g = d40_g;
	}
	public Integer getR40_g() {
		return r40_g;
	}
	public void setR40_g(Integer r40_g) {
		this.r40_g = r40_g;
	}
	public String getBookmonth() {
		return bookmonth;
	}
	public void setBookmonth(String bookmonth) {
		this.bookmonth = bookmonth;
	}
	public String getCnttype() {
		return cnttype;
	}
	public void setCnttype(String cnttype) {
		this.cnttype = cnttype;
	}
	 
	private List<CRMCustomer> newcustomerlist;

	public List<CRMCustomer> getNewcustomerlist() {
		return newcustomerlist;
	}
	public void setNewcustomerlist(List<CRMCustomer> newcustomerlist) {
		this.newcustomerlist = newcustomerlist;
	}
	
	
	private String region_code;
	private String country_code;
	private String portcode;
	private String portname;
	private String agent_shrt_name;
	private Integer existingcust;
	private Integer bookcust;
	private Integer newcust;
	private Integer totalcust;
	private Integer custperc;
	private String lastweekno;
	private Integer newbookcust;

	public String getRegion_code() {
		return region_code;
	}
	public void setRegion_code(String region_code) {
		this.region_code = region_code;
	}
	public String getCountry_code() {
		return country_code;
	}
	public void setCountry_code(String country_code) {
		this.country_code = country_code;
	}
	public String getPortcode() {
		return portcode;
	}
	public void setPortcode(String portcode) {
		this.portcode = portcode;
	}
	public String getPortname() {
		return portname;
	}
	public void setPortname(String portname) {
		this.portname = portname;
	}
	public String getAgent_shrt_name() {
		return agent_shrt_name;
	}
	public void setAgent_shrt_name(String agent_shrt_name) {
		this.agent_shrt_name = agent_shrt_name;
	}
	public Integer getExistingcust() {
		return existingcust;
	}
	public void setExistingcust(Integer existingcust) {
		this.existingcust = existingcust;
	}
	public Integer getBookcust() {
		return bookcust;
	}
	public void setBookcust(Integer bookcust) {
		this.bookcust = bookcust;
	}
	public Integer getNewcust() {
		return newcust;
	}
	public void setNewcust(Integer newcust) {
		this.newcust = newcust;
	}
	public Integer getTotalcust() {
		return totalcust;
	}
	public void setTotalcust(Integer totalcust) {
		this.totalcust = totalcust;
	}
	public Integer getCustperc() {
		return custperc;
	}
	public void setCustperc(Integer custperc) {
		this.custperc = custperc;
	}
	public String getLastweekno() {
		return lastweekno;
	}
	public void setLastweekno(String lastweekno) {
		this.lastweekno = lastweekno;
	}
	public Integer getNewbookcust() {
		return newbookcust;
	}
	public void setNewbookcust(Integer newbookcust) {
		this.newbookcust = newbookcust;
	}
	
	
	private String saleshead;
	
	private String terperson;


	public String getSaleshead() {
		return saleshead;
	}
	public void setSaleshead(String saleshead) {
		this.saleshead = saleshead;
	}
	public String getTerperson() {
		return terperson;
	}
	public void setTerperson(String terperson) {
		this.terperson = terperson;
	}
	
	private String inactive_reason;
	private String activecheck;
	private boolean checkHead;

	public boolean isCheckHead() {
		return checkHead;
	}
	public void setCheckHead(boolean checkHead) {
		this.checkHead = checkHead;
	}
	public String getActivecheck() {
		return activecheck;
	}
	public void setActivecheck(String activecheck) {
		this.activecheck = activecheck;
	}
	public String getInactive_reason() {
		return inactive_reason;
	}
	public void setInactive_reason(String inactive_reason) {
		this.inactive_reason = inactive_reason;
	}		

	
	//for active customers
	private String activeCust;

	public String getActiveCust() {
		return activeCust;
	}
	public void setActiveCust(String activeCust) {
		this.activeCust = activeCust;
	}
	public String getCustomerCatType() {
		return customerCatType;
	}
	public void setCustomerCatType(String customerCatType) {
		this.customerCatType = customerCatType;
	}
	public String getVendor() {
		return vendor;
	}
	public void setVendor(String vendor) {
		this.vendor = vendor;
	}
	public Boolean getBlcreationcheck() {
		return blcreationcheck;
	}
	public void setBlcreationcheck(Boolean blcreationcheck) {
		this.blcreationcheck = blcreationcheck;
	}
	
	
}
