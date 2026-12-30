package com.feedertech.common.dao;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.AllocatedInvoiceListBean;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.controlscreen.attributes.AttributeBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.transaction.pendingBL.PendingBlResultBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.salesmktg.quotation.TradeNotice;

public interface CommonUtilityDAO {

	public List<CommonUtilityBean> getMLO();
	
	public List<LoadingSummaryBean> getCustDropDownList();
	public List<SelectivityBean> getCustomer();

	public List getSector();
	public List<SelectivityBean> getOriginDestination();
	public List getPortCode();
	public List<SelectivityBean> getCommodityList();

	public List getPort();
	public List<SelectivityBean> getCustomerCateory();
	public List<SelectivityBean> getSpecialList();
	public List<SelectivityBean> getcargotype();
	public List<SelectivityBean> getServiceList();
	public List<SelectivityBean> getTerritoryCodeList(String country);
	public List<SelectivityBean> getRegionList();
	public List<SelectivityBean> getcontainerTypeList();
	public List<SelectivityBean> getYearList();
	public List<SelectivityBean> getcommodity();
	public List<SelectivityBean> getshipConsigneeList();

	public List<CommonUtilityBean> getAccountHeadData();

	public List<CommonUtilityBean> getPhcContainers();

	public List<CommonUtilityBean> getSubAccountCodeData();
	
	public List<CommonUtilityBean> getSubAccountCodeDataALL(); //GL

	public List<AttributeBean> getAttributesList(String sAccountCode);

	public List<CommonUtilityBean> getEmployeeList();

	public List<CommonUtilityBean> getPortList();
	
	public List<CommonUtilityBean> getPortISO_portList();

	public List<CommonUtilityBean> getDepartmentList();

	public List<CommonUtilityBean> getAgentList();

	public List<CommonUtilityBean> getCountryList();

	public List<CommonUtilityBean> getDesignationList();

	public List<CommonUtilityBean> getCustomerList();
	
	public List<CommonUtilityBean> getQuotationList(); 

	public double getExchangeRate(String currencyCode);

	public List<CommonUtilityBean> getVesselList();

	public List<CommonUtilityBean> getBargeVoyageList();
	
	public List<CommonUtilityBean> getVesselListcredit();

	public List<CommonUtilityBean> getSectorList();
	
	public List<CommonUtilityBean> getSectorListCredit();

	
	

	public List<CommonUtilityBean> getVoyageList();

	public List<CommonUtilityBean> getSupplierList();

	public List<CommonUtilityBean> getCompanyList();

	public String getCompanyCurrency(String sCompanyCode);

	public List<CommonUtilityBean> getAccountSgList(String sSubGroupCode);

	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtors();
	
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsALL(); //GL

	public List<CommonUtilityBean> getSubAccountCodeListTradeCreditors();
	
	public List<CommonUtilityBean> getSubAccountCodeListTradeCreditorsALL(); //GL

	public boolean checkUniqueNameExists(String value, String fieldName, String screenName);

	public List<CommonUtilityBean> getCostCentreList();

	public List<AttributeBean> getSurveyorList();

	public List<CommonUtilityBean> getCompanyLocationList();
	
	public List<CommonUtilityBean> getCompanyLocationListForBunker();

	public List<CommonUtilityBean> getStaffListForAdvances(String companyCode);
	
	public List<CommonUtilityBean> getStaffListForAdvancesALL(String companyCode);

	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCP();

	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR();
	
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR1();

	
	public CommonUtilityBean getVesselService(String sVoyageCode);
	
	public CommonUtilityBean getVesselServiceCredit(String sVoyageCode);


	public double getDefaultExchangeRate(String currencyCode);
	
	public double getDatebasedExchangeRate(String currencyCode,String invoicedate);

	public List<CommonUtilityBean> getassetList();

	public List<CommonUtilityBean> getJvPartnerAccount();

	public List<PurchaseInvoiceListBean> getAgentAccountList();

	public CommonUtilityBean getExchangeRateWithCurrency(String currencyCode);
	
	public List<CommonUtilityBean> getSectorBasedVessel(String sectorCode);

	public CommonUtilityBean getSupplierCurrency(String supplierCode);
	
	public  CommonUtilityBean getCompanyName();
	
	public List<CommonUtilityBean> getSupplierListWthAcctCode();
	
	public List<CommonUtilityBean> getSurchargePort();

	public CommonUtilityBean getExchangeRateWithCurrencyBySailingDate(String currencyCode, String sailingDate);

	public CommonUtilityBean getExchangeRateWithCurrencyByMaxDate(String currencyCode);
	
	public String getserviceBasedLocation(String voyage);
	
	public List<CommonUtilityBean> getSectorWiseCompany();

	public List<CommonUtilityBean> getonlySupplier();

	public List<CommonUtilityBean> getonlypayer();
	
	public List<CommonUtilityBean> getonlypayerForJV();

	public List<CommonUtilityBean> getSLot();

	public List<CommonUtilityBean> getSubSLot();
	
	public List<CommonUtilityBean> getVessel();
	
	public List<CommonUtilityBean> getStaffList();
	
	public List<CommonUtilityBean> getVendorList();
	
	public List<CommonUtilityBean> getVendorListALL(); //GL
	
	public List<CommonUtilityBean> getVatTypeList(String company) ;
	
	public List<CommonUtilityBean> getVatPercList(String company);
	
	public List<CommonUtilityBean> getVoyageService(String sServiceId);
	
	public CommonUtilityBean getCost(String voyage);
	
	public String getpayerToCode(String payername); 
	public List<CommonUtilityBean> getVatAccountList();

	public List<CommonUtilityBean> getSubslotPayer();
	
	public String getCompanyByVoyage(String voyage);

	public List<CommonUtilityBean> getVoyageList(String vesselCode);
	
	public List<CommonUtilityBean> getVoyageListcredit(String vesselCode);

	
	public List<CommonUtilityBean> getVoyageListforGalex(String vesselCode,String service,String startDate);
	
	public List<CommonUtilityBean> getVoyageSectorList(String vesselCode); 
	
	public List<CommonUtilityBean> getVatAccountListInv(String company,String currency);

	public List<CommonUtilityBean> getAccountHeadDataCN();

	public CommonUtilityBean getTrademailid(TradeNotice tradeNotice);

	public List<CommonUtilityBean> getCompVoyageDash();

	public List<CommonUtilityBean> getVoyageListStack();
	
	public List<CommonUtilityBean> tradecreditorslist();

	public PendingBlResultBean getPortByVoyage(String voyageId);

	public PendingBlResultBean getPortByVoyageISO(String voyageId);

	public CommonUtilityResultBean getPortByIso(String portIso);
	 
	public PendingBlResultBean getPortwithoutseqByVoyage(String voyageId);
 
	public PendingBlResultBean getPortwithoutseqByVoyageCredit(String voyageId);

	
	public List<CommonUtilityBean> getVoyageList1(String vesselCode);

	public List<CommonUtilityBean> getPortISoCodeList();

	public List<CommonUtilityBean> getPayerByCode(String payerCode);
	
	public List<SelectivityBean> getVslOptrList();

	public List<AllocatedInvoiceListBean> getAllocatedInvoicelist(AllocatedInvoiceListBean invoicelist);

	public CommonUtilityBean reverseValidation(CommonUtilityBean commonUtilityBean);

	public List getVoyageListByCompany( String company);
	
	public List getVoyageListByCompanyCredit( String company);

	public List getVoyageListByCompanyWithClosureExclude( String company);

	public List getVoyageListByVesselAndCompany(String vesselCode, String company);

	public List<CommonUtilityBean> getCompanyList(String formCode);

	public List<CommonUtilityBean> getUserListByVouchersCreated();

	public List<CommonUtilityBean> getVoucherTypeList();

	public CommonUtilityResultBean getUserEntryReport(CommonUtilityBean commonUtilityBean);

	public List<CommonUtilityBean> getDeptList();

	public List<CommonUtilityBean> getVoyageListNew();

	public List<CommonUtilityBean> getPayerGroup();
	
	public List<CommonUtilityBean> getBankAcct();

	public List<CommonUtilityBean> getSectorByPort(String port);

	public List<SelectivityBean> getFormList(String form);

	public List<SelectivityBean> portPairListByVoyage(String voyageCode);

	public List<CommonUtilityBean> getVoyageServiceSwap(String service, String refId);

	public List<CommonUtilityBean> SectorBasedVesselSwap(String sectorCode);

	public List<CommonUtilityBean> getSectorForSwap(String swapId);

	public List<CommonUtilityBean> getSectorForNONGFSSwap(String swapId);

	public CommonUtilityBean getPayerCurrency(String payercode);

	public List<CommonUtilityBean> getBothVesselList();
	
	public List<CommonUtilityBean> getBothVesselListCompany(String CompanyCode);


	public List<CommonUtilityBean> getBothSectorList();

	public List<CommonUtilityBean> getSectorBasedVesselList(String service);

	public List getVesselBasedSlot(String vesselCode);

	public List<String> saveUploadFiles(MultipartFile[] files, String folderPath, boolean withTime) throws IOException;

	public void deleteUploadFiles(String folderPath);
	
	public List<SelectivityBean> getPortByEmpAgn();

	public double getLocalCurrencyExRate(String date);

	public List<CommonUtilityBean> getVATDateList();

	public List<SelectivityBean> getAccountCodeList();

	public List<SelectivityBean> getAllSupplierList();
	
	public List<SelectivityBean> getPayerList();

	
}
