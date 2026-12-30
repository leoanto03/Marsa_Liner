package com.feedertech.common.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.model.AllocatedInvoiceListBean;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.controlscreen.attributes.AttributeBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.transaction.pendingBL.PendingBlResultBean;
import com.feedertech.salesmktg.quotation.TradeNotice;

@Service
public class CommonUtilityServiceImpl implements CommonUtilityService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CommonUtilityServiceImpl.class);
	private static final String CACHE = "defaultCache";

	@Autowired
	CommonUtilityDAO commonUtilityDAO;

	@Override
	// @Cacheable(value = "defaultCache")
	public List<CommonUtilityBean> getMLO() {
		// System.out.println("inside");
		return commonUtilityDAO.getMLO();
	}
	
	@Override
	public List getPortCode() {
		return commonUtilityDAO.getPortCode();
	}
	
	@Override
	public List<SelectivityBean> getOriginDestination() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getOriginDestination();
	}
	
	@Override
	public List<SelectivityBean> getshipConsigneeList() {
		return commonUtilityDAO.getshipConsigneeList();
	}
	
	@Override
	public List<SelectivityBean> getCommodityList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getCommodityList();
	}
	
	@Override
	public List<SelectivityBean> getServiceList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getServiceList();
	}
	@Override
	public List<SelectivityBean> getTerritoryCodeList(String country) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getTerritoryCodeList(country);
	}
	
	@Override
	public List<SelectivityBean> getSpecialList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getSpecialList();
	}
	
	@Override
	public List<SelectivityBean> getcargotype() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getcargotype();
	}
	
	@Override
	public List<SelectivityBean> getCustomerCateory() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getCustomerCateory();
	}
	
	@Override
	// @Cacheable(value = "defaultCache")
	public List<SelectivityBean> getcommodity() {
		// //System.out.println("inside");
		return commonUtilityDAO.getcommodity();
	}
	
	@Override
	public List<SelectivityBean> getRegionList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getRegionList();
	}
	
	@Override
	public List<SelectivityBean> getcontainerTypeList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getcontainerTypeList();
	}
	
	
	@Override
	public List getCustList() {
		return commonUtilityDAO.getCustDropDownList();
	}

	@Override
	public List getSector() {
		return commonUtilityDAO.getSector();
	}

	@Override
	public List getPort() {
		return commonUtilityDAO.getPort();
	}

	/**
	 * get Account Head Data from ACCOUNT_HEAD_MASTER tbl
	 */
	@Override
	public List<CommonUtilityBean> getAccountHeadData() {
		return commonUtilityDAO.getAccountHeadData();
	}

	@Override
	public List<CommonUtilityBean> getPhcContainers() {
		return commonUtilityDAO.getPhcContainers();
	}

	@Override
	public List<CommonUtilityBean> getSubAccountCodeData() {
		return commonUtilityDAO.getSubAccountCodeData();
	}
	
	@Override
	// @Cacheable(value = "defaultCache")
	public List<SelectivityBean> getCustomer() {
		// //System.out.println("inside");
		return commonUtilityDAO.getCustomer();
	}
	
	@Override
	public List<CommonUtilityBean> getSubAccountCodeDataALL() { //GL
		return commonUtilityDAO.getSubAccountCodeDataALL();
	}

	@Override
	public List<AttributeBean> getAttributesList(String sAccountCode) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getAttributesList(sAccountCode);
	}

	@Override
	public List getVoyageList(String vesselCode) {
		return commonUtilityDAO.getVoyageList(vesselCode);
	}
	
	@Override
	public List getVoyageListcredit(String vesselCode) {
		return commonUtilityDAO.getVoyageListcredit(vesselCode);
	}
	
	@Override
	public List getVoyageListByCompany( String company) {
		return commonUtilityDAO.getVoyageListByCompany( company);
	}
	
	@Override
	public List getVoyageListByCompanyCredit( String company) {
		return commonUtilityDAO.getVoyageListByCompanyCredit( company);
	}
	
	@Override
	public List getVoyageListByCompanyWithClosureExclude( String company) {
		return commonUtilityDAO.getVoyageListByCompanyWithClosureExclude( company);
	}
	
	@Override
	public List getVoyageListByVesselAndCompany(String vesselCode, String company) {
		return commonUtilityDAO.getVoyageListByVesselAndCompany(vesselCode,company);
	}
	
	@Override
	public List getVoyageList1(String vesselCode) {
		return commonUtilityDAO.getVoyageList1(vesselCode);
	}
	
	
	@Override
	public List getVoyageListforGalex(String vesselCode,String service,String startDate) {
		return commonUtilityDAO.getVoyageListforGalex(vesselCode,service,startDate);
	}
	
	@Override
	public List getVoyageSectorList(String vesselCode) {
		return commonUtilityDAO.getVoyageSectorList(vesselCode);
	}
	
	@Override
	public List<CommonUtilityBean> getEmployeeList() {
		return commonUtilityDAO.getEmployeeList();
	}

	@Override
	public List<CommonUtilityBean> getPortList() {
		return commonUtilityDAO.getPortList();
	}
	
	@Override
	public List<CommonUtilityBean> getPortISoCodeList() {
		return commonUtilityDAO.getPortISoCodeList();
	}
	
	@Override
	public List<CommonUtilityBean> getPortISO_portList() {
		return commonUtilityDAO.getPortISO_portList();
	}
	

	@Override
	public List<CommonUtilityBean> getDepartmentList() {
		return commonUtilityDAO.getDepartmentList();
	}

	@Override
	public List<CommonUtilityBean> getAgentList() {
		return commonUtilityDAO.getAgentList();
	}

	@Override
	public List<CommonUtilityBean> getCountryList() {
		return commonUtilityDAO.getCountryList();
	}

	@Override
	public List<CommonUtilityBean> getDesignationList() {
		return commonUtilityDAO.getDesignationList();
	}

	@Override
	public List<CommonUtilityBean> getCustomerList() {
		return commonUtilityDAO.getCustomerList();
	}
	
	@Override
	public List<CommonUtilityBean> getQuotationList() {
		return commonUtilityDAO.getQuotationList();
	}

	@Override
	public double getExchangeRate(String currencyCode) {
		return commonUtilityDAO.getExchangeRate(currencyCode);
	}

	@Override
	public List<CommonUtilityBean> getVesselList() {
		return commonUtilityDAO.getVesselList();
	}
	
	@Override
	public List<CommonUtilityBean> getBargeVoyageList() {
		return commonUtilityDAO.getBargeVoyageList();
	}
	
	@Override
	public List<CommonUtilityBean> getVesselListcredit() {
		return commonUtilityDAO.getVesselListcredit();
	}

	@Override
	public List<CommonUtilityBean> getSectorList() {
		return commonUtilityDAO.getSectorList();
	}
	
	@Override
	public List<CommonUtilityBean> getSectorListCredit() {
		return commonUtilityDAO.getSectorListCredit();
	}
	
	
	@Override
	public List<CommonUtilityBean> getSLot() {
		return commonUtilityDAO.getSLot();
	}
	
	@Override
	public List<SelectivityBean> getYearList() {
		
		return commonUtilityDAO.getYearList();
	}
	
	@Override
	public List<CommonUtilityBean> getSubSLot() {
		return commonUtilityDAO.getSubSLot();
	}

	@Override
	public List<CommonUtilityBean> getVoyageList() {
		return commonUtilityDAO.getVoyageList();
	}

	@Override
	public List<CommonUtilityBean> getSupplierList() {
		return commonUtilityDAO.getSupplierList();
	}

	@Override
	public List<CommonUtilityBean> getCompanyList() {
		return commonUtilityDAO.getCompanyList();
	}

	@Override
	public String getCompanyCurrency(String sCompanyCode) {
		return commonUtilityDAO.getCompanyCurrency(sCompanyCode);
	}

	@Override
	public List<CommonUtilityBean> getAccountSgList(String sSubGroupCode) {
		return commonUtilityDAO.getAccountSgList(sSubGroupCode);
	}

	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtors() {
		return commonUtilityDAO.getSubAccountCodeListTradeDebtors();
	}
	
	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsALL() { //GL
		return commonUtilityDAO.getSubAccountCodeListTradeDebtorsALL();
	}

	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeCreditors() {
		return commonUtilityDAO.getSubAccountCodeListTradeCreditors();
	}
	
	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeCreditorsALL() { //GL
		return commonUtilityDAO.getSubAccountCodeListTradeCreditorsALL();
	}

	@Override
	public boolean checkUniqueNameExists(String value, String fieldName, String screenName) {
		return commonUtilityDAO.checkUniqueNameExists(value, fieldName, screenName);
	}

	@Override
	public List<CommonUtilityBean> getCostCentreList() {
		return commonUtilityDAO.getCostCentreList();
	}

	@Override
	public List<AttributeBean> getSurveyorList() {
		return commonUtilityDAO.getSurveyorList();
	}

	@Override
	public List<CommonUtilityBean> getCompanyLocationList() {
		return commonUtilityDAO.getCompanyLocationList();
	}
	
	@Override
	public List<CommonUtilityBean> getCompanyLocationListForBunker() {
		return commonUtilityDAO.getCompanyLocationListForBunker();
	}

	@Override
	public List<CommonUtilityBean> getStaffListForAdvances(String companyCode) {
		return commonUtilityDAO.getStaffListForAdvances(companyCode);
	}
	
	@Override
	public List<CommonUtilityBean> getStaffListForAdvancesALL(String companyCode) {
		return commonUtilityDAO.getStaffListForAdvancesALL(companyCode);
	}

	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCP() {
		return commonUtilityDAO.getSubAccountCodeListTradeDebtorsCP();
	}

	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR() {
		return commonUtilityDAO.getSubAccountCodeListTradeDebtorsCR();
	}
	
	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR1() {
		return commonUtilityDAO.getSubAccountCodeListTradeDebtorsCR1();
	}

	@Override
	public List<CommonUtilityBean> getPayerGroup() {
		return commonUtilityDAO.getPayerGroup();
	}
	
	@Override
	public CommonUtilityBean getVesselService(String sVoyageCode) {
		return commonUtilityDAO.getVesselService(sVoyageCode);
	}
	
	@Override
	public CommonUtilityBean getVesselServiceCredit(String sVoyageCode) {
		return commonUtilityDAO.getVesselServiceCredit(sVoyageCode);
	}

	
	@Override
	public double getDefaultExchangeRate(String currencyCode) {
		return commonUtilityDAO.getDefaultExchangeRate(currencyCode);
	}
	
	@Override
	public double getDatebasedExchangeRate(String currencyCode,String invoicedate) {
		return commonUtilityDAO.getDatebasedExchangeRate(currencyCode,invoicedate);
	}
	
	

	@Override
	public List<CommonUtilityBean> getassetList() {
		return commonUtilityDAO.getassetList();
	}

	@Override
	public List<CommonUtilityBean> getJvPartnerAccount() {
		return commonUtilityDAO.getJvPartnerAccount();
	}

	@Override
	public List<PurchaseInvoiceListBean> getAgentAccountList() {
		return commonUtilityDAO.getAgentAccountList();
	}

	@Override
	public CommonUtilityBean getExchangeRateWithCurrency(String currencyCode) {
		return commonUtilityDAO.getExchangeRateWithCurrency(currencyCode);
	}

	@Override
	public List<CommonUtilityBean> getSectorBasedVessel(String sectorCode) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getSectorBasedVessel(sectorCode);
	}

	@Override
	public CommonUtilityBean getSupplierCurrency(String supplierCode) {
		return commonUtilityDAO.getSupplierCurrency(supplierCode);
	}

	@Override
	public CommonUtilityBean getCompanyName() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getCompanyName();
	}

	@Override
	public List<CommonUtilityBean> getSupplierListWthAcctCode() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getSupplierListWthAcctCode();
	}

	@Override
	public List<CommonUtilityBean> getSurchargePort() {
		return commonUtilityDAO.getSurchargePort();
	}

	@Override
	public CommonUtilityBean getExchangeRateWithCurrencyBySailingDate(String currencyCode, String sailingDate) {
		return commonUtilityDAO.getExchangeRateWithCurrencyBySailingDate(currencyCode,sailingDate);
	}

	@Override
	public CommonUtilityBean getExchangeRateWithCurrencyByMaxDate(String currencyCode) {
		return commonUtilityDAO.getExchangeRateWithCurrencyByMaxDate(currencyCode);
	}

	@Override
	public List<CommonUtilityBean> getSectorWiseCompany() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getSectorWiseCompany();
	}

	@Override
	public List<CommonUtilityBean> getonlySupplier() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getonlySupplier();
	}

	@Override
	public List<CommonUtilityBean> getonlypayer() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getonlypayer();
	}
	
	@Override
	public List<CommonUtilityBean> getonlypayerForJV() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getonlypayerForJV();
	}
	
	@Override
	public List<CommonUtilityBean> getVessel() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getVessel();
	}
	
	@Override
	public List<CommonUtilityBean> getStaffList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getStaffList();
	}
	
	@Override
	public List<CommonUtilityBean> getVendorList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getVendorList();
	}
	
	@Override
	public List<CommonUtilityBean> getVendorListALL() { //GL
		// TODO Auto-generated method stub
		return commonUtilityDAO.getVendorListALL();
	}

	@Override
	public List<CommonUtilityBean> getVatTypeList(String company) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getVatTypeList(company);
	}
	@Override
	public List<CommonUtilityBean> getVatPercList(String company) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getVatPercList(company);
	}

	@Override
	public List<CommonUtilityBean> getVoyageService(String sServiceId) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getVoyageService(sServiceId);
	}

	@Override
	public CommonUtilityBean getCost(String voyage) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getCost(voyage) ;
	}

	@Override
	public List<CommonUtilityBean> getVatAccountList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getVatAccountList() ;
	}

	@Override
	public List<CommonUtilityBean> getSubslotPayer() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getSubslotPayer() ;
	}
	
	@Override
	public String getCompanyByVoyage(String voyage) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getCompanyByVoyage( voyage) ;
	}
	
	@Override
	public List<CommonUtilityBean> getVatAccountListInv(String company,String currency) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getVatAccountListInv(company,currency) ;
	}
	
	
	@Override
	public List<CommonUtilityBean> getAccountHeadDataCN() {
		return commonUtilityDAO.getAccountHeadDataCN();
	}

	@Override
	public CommonUtilityBean getTrademailid(TradeNotice tradeNotice) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getTrademailid(tradeNotice);
	}

	@Override
	public List<CommonUtilityBean> getCompVoyageDash() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getCompVoyageDash();
	}

	@Override
	public List<CommonUtilityBean> getVoyageListStack() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getVoyageListStack();
	}
	
	@Override
	public List<CommonUtilityBean> tradecreditorslist() {
		return commonUtilityDAO.tradecreditorslist();
	}
	
	@Override
	public PendingBlResultBean getPortByVoyage(String voyageId) {
		return commonUtilityDAO.getPortByVoyage(voyageId);
	}

	@Override
	public PendingBlResultBean getPortByVoyageISO(String voyageId) {
		return commonUtilityDAO.getPortByVoyageISO(voyageId);
	}
	
	@Override
	public CommonUtilityResultBean getPortByIso(String portIso) {
		return commonUtilityDAO.getPortByIso(portIso);
	}
	
	@Override
	public PendingBlResultBean getPortwithoutseqByVoyage(String voyageId) {
		return commonUtilityDAO.getPortwithoutseqByVoyage(voyageId);
	}
	 
	@Override
	public PendingBlResultBean getPortwithoutseqByVoyageCredit(String voyageId) {
		return commonUtilityDAO.getPortwithoutseqByVoyageCredit(voyageId);
	}
	
	
	
	@Override
	public List<CommonUtilityBean> getPayerByCode(String payerCode) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getPayerByCode(payerCode);
	}
	
	@Override
	public List<SelectivityBean> getVslOptrList() {
		List<SelectivityBean> mloList = new ArrayList<>();
		try {
			mloList = commonUtilityDAO.getVslOptrList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mloList;
	}
	
	@Override
	public List<AllocatedInvoiceListBean> getAllocatedInvoicelist(AllocatedInvoiceListBean invoicelist){
		return commonUtilityDAO.getAllocatedInvoicelist(invoicelist);
	}
	
	@Override
	public CommonUtilityBean reverseValidation(CommonUtilityBean commonUtilityBean) {
		return commonUtilityDAO.reverseValidation(commonUtilityBean);
	}
	
	@Override
	public List<CommonUtilityBean> getCompanyList(String formCode) {
		return commonUtilityDAO.getCompanyList(formCode);
	}
	
	@Override
	public List<CommonUtilityBean> getUserListByVouchersCreated( ) {
		return commonUtilityDAO.getUserListByVouchersCreated( );
	}
	
	@Override
	public List<CommonUtilityBean> getVoucherTypeList( ) {
		return commonUtilityDAO.getVoucherTypeList( );
	}
	
	@Override
	public List<CommonUtilityBean> getDeptList( ) {
		return commonUtilityDAO.getDeptList( );
	}
	
	@Override
	public CommonUtilityResultBean getUserEntryReport(CommonUtilityBean commonUtilityBean) {
		return commonUtilityDAO.getUserEntryReport(commonUtilityBean );
	}
	

	@Override
	public void generateExcel(String sFilePath, CommonUtilityBean commonUtilityBean) {
		CommonUtilityResultBean objCommonUtilityResultBean = new CommonUtilityResultBean();
		objCommonUtilityResultBean= commonUtilityDAO.getUserEntryReport(commonUtilityBean );
		 
		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			DataFormat format = workbook.createDataFormat();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style1.setDataFormat(format.getFormat("#,###,###,##0"));
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(format.getFormat("#,##0;[Red](#,###,###,##0);\"-\""));

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style3.setDataFormat(format.getFormat("#,##0;[Red](#,###,###,##0);\"-\""));

			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style4.setFont(font1);

			CellStyle cellDateStyle = workbook.createCellStyle();
			CreationHelper createHelper = workbook.getCreationHelper();
			cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
			cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Format 1");

			HSSFSheet excelSheet1 = workbook.createSheet("Format 2");
 
				// set excel agewise header
				setExcelHeader(excelSheet, my_style1);
				setExcelHeader1(excelSheet1, my_style1);

				setExcelRows(excelSheet, objCommonUtilityResultBean.getlCommonUtilityBean(), my_style1, my_style2, my_style3, my_style4);
				setExcelRows1(excelSheet1, objCommonUtilityResultBean.getlCommonUtilityBean1(), my_style1, my_style2, my_style3, my_style4);
 
				for (int i = 0; i < 20; i++) {
					excelSheet.autoSizeColumn(i);
				}

				for (int i = 0; i < 20; i++) {
					excelSheet1.autoSizeColumn(i);
				}
  
 
			String sFileUrl = writeExcel(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}
	
	 
	

	public void setExcelRows(HSSFSheet excelSheet, List<CommonUtilityBean> list, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
			HSSFCellStyle my_style4) {
		int record = 3, sno = 1;
		Integer dTotalcount =  0;
		String preEmp="";
		Integer total=0;
		try {

			for (CommonUtilityBean objCommonUtilityBean : list) {
			 
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objCommonUtilityBean.getCreatedby());
				
				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(objCommonUtilityBean.getVouchertype());
				
				cell2 = row.createCell(3);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(objCommonUtilityBean.getVouchercount());
				if("Total".equalsIgnoreCase(objCommonUtilityBean.getVouchertype())) {
				dTotalcount=dTotalcount+objCommonUtilityBean.getVouchercount();
				}
				
				total=total+objCommonUtilityBean.getVouchercount();
				preEmp=objCommonUtilityBean.getCreatedby();
			}
			
		 
			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);

			Cell cell= row.createCell(1);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Total");
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("");
			
			cell2 = row.createCell(3);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dTotalcount);
			
			for (int i = 0; i < 14; i++) {
				excelSheet.autoSizeColumn(i);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRows1(HSSFSheet excelSheet, List<CommonUtilityBean> list, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
			HSSFCellStyle my_style4) {
		int record = 3, sno = 1;
		Integer jv =  0,pin =  0,pia =  0,dpi=0,dpa=0,pcn =  0,phc =  0,si =  0,gi =  0,cn =  0,dn =  0,br =  0,ar =  0,bp =  0,sett =  0,con =  0,abr =  0,abp =  0,total =  0;
		try {

			for (CommonUtilityBean objCommonUtilityBean : list) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				cell0 = row.createCell(1);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getCreatedby());
				
				cell0 = row.createCell(2);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getJv1());
				jv=jv+objCommonUtilityBean.getJv1();
				
				cell0 = row.createCell(3);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getPin());
				pin=pin+objCommonUtilityBean.getPin();
				
				cell0 = row.createCell(4);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getDpi());
				dpi=dpi+objCommonUtilityBean.getDpi();
				
				cell0 = row.createCell(5);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getPia());
				pia=pia+objCommonUtilityBean.getPia();
				
				cell0 = row.createCell(6);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getDpa());
				dpa=dpa+objCommonUtilityBean.getDpa();
				
				cell0 = row.createCell(7);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getPcn());
				pcn=pcn+objCommonUtilityBean.getPcn();
				
				cell0 = row.createCell(8);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getPhc());
				phc=phc+objCommonUtilityBean.getPhc();
				
				cell0 = row.createCell(9);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getSi());
				si=si+objCommonUtilityBean.getSi();
				
				cell0 = row.createCell(10);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getGi());
				gi=gi+objCommonUtilityBean.getGi();
				
				cell0 = row.createCell(11);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getCn());
				cn=cn+objCommonUtilityBean.getCn();
				
				cell0 = row.createCell(12);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getDn());
				dn=dn+objCommonUtilityBean.getDn();
				
				cell0 = row.createCell(13);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getBr());
				br=br+objCommonUtilityBean.getBr();
				
				cell0 = row.createCell(14);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getAr());
				ar=ar+objCommonUtilityBean.getAr();
				
				cell0 = row.createCell(15);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getBp());
				bp=bp+objCommonUtilityBean.getBp();
				
				cell0 = row.createCell(16);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getSett());
				sett=sett+objCommonUtilityBean.getSett();
				
				cell0 = row.createCell(17);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getCon());
				con=con+objCommonUtilityBean.getCon();
				
				cell0 = row.createCell(18);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getAbr());
				abr=abr+objCommonUtilityBean.getAbr();
				
				cell0 = row.createCell(19);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getAbp());
				abp=abp+objCommonUtilityBean.getAbp();
				
				cell0 = row.createCell(20);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objCommonUtilityBean.getTotal());
				total=total+objCommonUtilityBean.getTotal();
				
				
				
				 
			}
			
			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);
			

			Cell cell  = row.createCell(0);
			cell.setCellStyle(my_style2);
			cell.setCellValue("");
			
			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Total");
			
			cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(jv);
			
			cell2 = row.createCell(3);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(pin);
			
			cell2 = row.createCell(4);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dpi);
			
			cell2 = row.createCell(5);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(pia);
			
			cell2 = row.createCell(6);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dpa);
			
			cell2 = row.createCell(7);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(pcn);
			
			cell2 = row.createCell(8);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(phc);
			
			cell2 = row.createCell(9);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(si);
			
			cell2 = row.createCell(10);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(gi);
			
			cell2 = row.createCell(11);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(cn);
			
			cell2 = row.createCell(12);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dn);
			
			cell2 = row.createCell(13);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(br);
			
			cell2 = row.createCell(14);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(ar);
			
			cell2 = row.createCell(15);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(bp);
			
			cell2 = row.createCell(16);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(sett);
			
			cell2 = row.createCell(17);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(con);
			
			cell2 = row.createCell(18);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(abr);
			
			cell2 = row.createCell(19);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(abp);
			
			cell2 = row.createCell(20);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(total);
			
			
			for (int i = 0; i < 20; i++) {
				excelSheet.autoSizeColumn(i);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("User");
			// //System.out.println("NO 3 condition");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Voucher Type");

			Cell cell13 = row.createCell(3);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Count");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public List<SelectivityBean> getPortByEmpAgn() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getPortByEmpAgn();
	}
	
	public void setExcelHeader1(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("User");
			// //System.out.println("NO 3 condition");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("JV");

			Cell cell13 = row.createCell(3);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("PIN");
			
			cell13 = row.createCell(4);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("DPI");

			cell13 = row.createCell(5);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("PIA");
			
			cell13 = row.createCell(6);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("DPA");

			cell13 = row.createCell(7);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("PCN");

			cell13 = row.createCell(8);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("PHC");

			cell13 = row.createCell(9);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("SI");

			cell13 = row.createCell(10);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("GI");

			cell13 = row.createCell(11);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("CN");

			cell13 = row.createCell(12);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("DN");

			cell13 = row.createCell(13);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("BR");

			cell13 = row.createCell(14);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("AR");

			cell13 = row.createCell(15);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("BP");

			cell13 = row.createCell(16);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("SETT");

			cell13 = row.createCell(17);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("CON");

			cell13 = row.createCell(18);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("ABR");

			cell13 = row.createCell(19);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("ABP");

			cell13 = row.createCell(20);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Total");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/UserEntry.xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/UserEntry.xls";
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return url;
	}

	@Override
	public List<CommonUtilityBean> getVoyageListNew() {
		return commonUtilityDAO.getVoyageListNew();
		}
	
	@Override
	public List<CommonUtilityBean> getBankAcct() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getBankAcct(  );
	}

	@Override
	public List<CommonUtilityBean> getSectorByPort(String port) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getSectorByPort( port );
	}

	@Override
	public List<SelectivityBean> getFormList(String form) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getFormList(form);
	}

	@Override
	public List<SelectivityBean> portPairListByVoyage(String voyageCode) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.portPairListByVoyage(voyageCode);
	}

	@Override
	public List<CommonUtilityBean> getVoyageServiceSwap(String service,String refId) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getVoyageServiceSwap(service,refId);
	}

	@Override
	public List<CommonUtilityBean> SectorBasedVesselSwap(String sectorCode) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.SectorBasedVesselSwap( sectorCode );
	}

	@Override
	public List<CommonUtilityBean> getSectorForSwap(String swapId) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getSectorForSwap(swapId);
	}

	@Override
	public List<CommonUtilityBean> getSectorForNONGFSSwap(String swapId) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getSectorForNONGFSSwap(swapId);
	}

	@Override
	public CommonUtilityBean getPayerCurrency(String payercode) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getPayerCurrency(payercode);
	}

	@Override
	public List<CommonUtilityBean> getBothVesselList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getBothVesselList();
	}

	@Override
	public List<CommonUtilityBean> getBothVesselListCompany(String CompanyCode) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getBothVesselListCompany(CompanyCode);
	}
	
	@Override
	public List<CommonUtilityBean> getBothSectorList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getBothSectorList();
	}

	@Override
	public List<CommonUtilityBean> getSectorBasedVesselList(String service) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getSectorBasedVesselList(service);
	}

	@Override
	public List getVesselBasedSlot(String vesselCode) {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getVesselBasedSlot(vesselCode);
	}
	
	@Override
	public List<String> saveUploadFiles(MultipartFile[] files, String folderPath, boolean withTime) throws IOException{
		return commonUtilityDAO.saveUploadFiles(files, folderPath, withTime);
	}
	
	@Override
	public void deleteUploadFiles(String folderPath) {
		commonUtilityDAO.deleteUploadFiles(folderPath);
	}

	@Override
	public double getLocalCurrencyExRate(String date) {
		return commonUtilityDAO.getLocalCurrencyExRate(date);
	}

	@Override
	public List<CommonUtilityBean> getVATDateList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getVATDateList();
	}

	@Override
	public List<SelectivityBean> getAccountCodeList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getAccountCodeList();
	}

	@Override
	public List<SelectivityBean> getAllSupplierList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getAllSupplierList();
	}

	@Override
	public List<SelectivityBean> getPayerList() {
		// TODO Auto-generated method stub
		return commonUtilityDAO.getPayerList();
	}
	
 }
