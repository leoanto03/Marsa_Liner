package com.feedertech.common.controller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.FilenameUtils;
import org.apache.tika.Tika;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.AllocatedInvoiceListBean;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.attributes.AttributeBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.transaction.pendingBL.PendingBlResultBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResultBean;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageService;
import com.feedertech.salesmktg.quotation.TradeNotice;
import com.feedertech.salesmktg.swapdeclarationNew.SwapDeclarationResultBeanNew;

@Controller
@RequestMapping(value = "/app/commonUtility")
public class CommonUtilityController {
	private final static Logger LOGGER = LoggerFactory.getLogger(CommonUtilityController.class);
	
	private static final List<String> contentTypes = Arrays.asList("application/vnd.microsoft.portable-executable","application/x-msdownload");
	
	@Autowired
	private ScheduleVoyageService scheduleVoyageService;
	@Autowired
	CommonUtilityService commonUtilityService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/mlomaster")
	public @ResponseBody CommonUtilityResultBean getMLO() throws CustomException {
		// System.out.println(new Date());
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		String value = "getMlo";
		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getMLO());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		// System.out.println(new Date());
		return commonUtilityResultBean;
	}
	
	@RequestMapping("/getCommodityList")
	public @ResponseBody List<SelectivityBean> getCommodityList() throws CustomException {
		List<SelectivityBean> lPayerList = new ArrayList<SelectivityBean>();
		try {
			lPayerList = commonUtilityService.getCommodityList();
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPayerList;
	}
	
	@RequestMapping("/getcustomer")
	public @ResponseBody CommonUtilityResultBean getCustomer() throws CustomException {
		// //System.out.println(new Date());
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		String value = "getMlo";
		try {
			commonUtilityResultBean.setcusCommonUtilityBean(commonUtilityService.getCustomer());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		// //System.out.println(new Date());
		return commonUtilityResultBean;
	}
	
	@RequestMapping("/getServiceList")
	public @ResponseBody List<SelectivityBean> getServiceList() {
	
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		
		list=commonUtilityService.getServiceList();

		return list;
	}
	
	
	@RequestMapping("/getTerritoryCodeList")
	public @ResponseBody List<SelectivityBean> getTerritoryCodeList(@RequestParam("country") String country) {
	
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		
		list=commonUtilityService.getTerritoryCodeList(country);

		return list;
	}
	
	
	
	
	@RequestMapping("/getPortByEmpAgn")
	public @ResponseBody List<SelectivityBean> getSurChargeList() {
	
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		
		list=commonUtilityService.getPortByEmpAgn();

		return list;
	}
	
	@RequestMapping("/getSpecialList")
	public @ResponseBody List<SelectivityBean> getSpecialList() {
	
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		
		list=commonUtilityService.getSpecialList();

		return list;
	}
	
	
	@RequestMapping("/getCustomerCateory")
	public @ResponseBody CommonUtilityResultBean getCustomerCateory() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCustomercategory(commonUtilityService.getCustomerCateory());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
		//	LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	
	@RequestMapping("/getOriginDestination")
	public @ResponseBody List<SelectivityBean> getOriginDestination() {
	
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		
		list=commonUtilityService.getOriginDestination();

		return list;
	}
	
	@RequestMapping("/getPortCode")
	public @ResponseBody CommonUtilityResultBean getPortCodeList() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getPortCode());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	
	@RequestMapping("/getshipConsigneeList")
	public @ResponseBody List<SelectivityBean> getshipConsigneeList() throws CustomException {
		List<SelectivityBean> lCustomerList = new ArrayList<SelectivityBean>();
		try {
			lCustomerList = commonUtilityService.getshipConsigneeList();
		} catch (Exception e) {
		//	LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCustomerList;
	}
	
	@RequestMapping("/regionList")
	public @ResponseBody CommonUtilityResultBean getRegionList() throws CustomException {
 		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
 		try {
			commonUtilityResultBean.setRegionlCommonUtilityBean(commonUtilityService.getRegionList());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
		//	LOGGER.error("Error", e);
			throw new CustomException();
		}
 		return commonUtilityResultBean;
	}
	
	
	@RequestMapping("/containerTypeList")
	public @ResponseBody CommonUtilityResultBean getcontainerTypeList() throws CustomException {
 		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
 		try {
			commonUtilityResultBean.setContainerTypelCommonUtilityBean(commonUtilityService.getcontainerTypeList());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
		//	LOGGER.error("Error", e);
			throw new CustomException();
		}
 		return commonUtilityResultBean;
	}
	

	@RequestMapping("/dropDownList")
	public @ResponseBody LoadingSummaryResultBean getDropDownList() throws CustomException {

		List voyageList = new ArrayList();
		List custList = new ArrayList();
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			custList = commonUtilityService.getCustList();
			objLoadingSummaryResultBean.setCustList(custList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);

		}

		return objLoadingSummaryResultBean;
	}
	
	@RequestMapping("/cargotype")
	public @ResponseBody List<SelectivityBean> cargotype() {
	
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		
		list=commonUtilityService.getcargotype();

		return list;
	}

	@RequestMapping("/getSector")
	public @ResponseBody CommonUtilityResultBean getSector() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getSector());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	
	@RequestMapping("/getYearList")
	public @ResponseBody List<SelectivityBean> getYearList() {
	
		List<SelectivityBean> yearlist = new ArrayList<SelectivityBean>();
		
		yearlist=commonUtilityService.getYearList();

		return yearlist;
	}

	@RequestMapping("/getSLot")
	public @ResponseBody List<CommonUtilityBean> getSLot() throws CustomException {
		List<CommonUtilityBean> lAttributeList = new ArrayList<>();
		try {
			lAttributeList = commonUtilityService.getSLot();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAttributeList;
	}

	@RequestMapping("/getSubSLot")
	public @ResponseBody List<CommonUtilityBean> getSubSLot() throws CustomException {
		List<CommonUtilityBean> lAttributeList = new ArrayList<>();
		try {
			lAttributeList = commonUtilityService.getSubSLot();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAttributeList;
	}

	/**
	 * get Account Head Data from ACCOUNT_HEAD_MASTER tbl
	 *
	 * @return
	 * @throws CustomException
	 */
	@RequestMapping("/getCrDtlAccountHeadData")
	public @ResponseBody CommonUtilityResultBean getCrDtlAccountHeadData() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getAccountHeadData());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/getPhcContainers")
	public @ResponseBody CommonUtilityResultBean getPhcContainers() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getPhcContainers());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	/**
	 * get Account Port Code list from Port Master tbl.
	 *
	 * @return
	 * @throws CustomException
	 */

	@RequestMapping("/getPort")
	public @ResponseBody CommonUtilityResultBean getPort() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getPort());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/getSubAccountCodeList")
	public @ResponseBody CommonUtilityResultBean getSubAccountCodeData() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getSubAccountCodeData());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	
	@RequestMapping("/getSubAccountCodeListALL") //GL
	public @ResponseBody CommonUtilityResultBean getSubAccountCodeDataALL() throws CustomException { 
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getSubAccountCodeDataALL());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/getAttributesList")
	public @ResponseBody List<AttributeBean> getAttributesList(@RequestParam("accountCode") String sAccountCode) throws CustomException {
		List<AttributeBean> lAttributeList = new ArrayList<>();
		try {
			lAttributeList = commonUtilityService.getAttributesList(sAccountCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAttributeList;
	}

	@RequestMapping("/getAgentAccountList")
	public @ResponseBody List<PurchaseInvoiceListBean> getAgentAccountList() throws CustomException {
		List<PurchaseInvoiceListBean> lAccountList = new ArrayList<>();
		try {
			lAccountList = commonUtilityService.getAgentAccountList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAccountList;
	}

	@RequestMapping("/getAccountSgList")
	public @ResponseBody List<CommonUtilityBean> getAccountSgList(@RequestParam("subgroupcode") String sSubGroupCode) throws CustomException {
		List<CommonUtilityBean> lAccountSgList = new ArrayList<>();
		try {
			lAccountSgList = commonUtilityService.getAccountSgList(sSubGroupCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAccountSgList;
	}

	@RequestMapping("/getVoyageList")
	public @ResponseBody List<CommonUtilityBean> getVoyageList() throws CustomException {
		List<CommonUtilityBean> voyageLst = new ArrayList<>();
		try {
			voyageLst = commonUtilityService.getVoyageList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageLst;
	}
	
	@RequestMapping("/getVoyageListStack")
	public @ResponseBody List<CommonUtilityBean> getVoyageListStack() throws CustomException {
		List<CommonUtilityBean> voyageLst = new ArrayList<>();
		try {
			voyageLst = commonUtilityService.getVoyageListStack();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageLst;
	}

	@RequestMapping("/voyageList")
	public @ResponseBody List getVoyageList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = commonUtilityService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}
	
	@RequestMapping("/voyageListcredit")
	public @ResponseBody List getVoyageListcredit(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = commonUtilityService.getVoyageListcredit(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}
	
	@RequestMapping("/voyageListByVesselAndCompany")
	public @ResponseBody List getVoyageListByVesselAndCompany(@RequestParam("vesselCode") String vesselCode,@RequestParam("company") String company) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = commonUtilityService.getVoyageListByVesselAndCompany(vesselCode,company);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}
	
	@RequestMapping("/voyageListByCompany")
	public @ResponseBody List getVoyageListByCompany(@RequestParam("company") String company) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = commonUtilityService.getVoyageListByCompany(company);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return voyageList;
	}
	
	@RequestMapping("/voyageListByCompanycredit")
	public @ResponseBody List getVoyageListByCompanyCredit(@RequestParam("company") String company) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = commonUtilityService.getVoyageListByCompanyCredit(company);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}
	
	@RequestMapping("/voyageListByCompanyWithClosureExclude")
	public @ResponseBody List getVoyageListByCompanyWithClosureExclude(@RequestParam("company") String company) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = commonUtilityService.getVoyageListByCompanyWithClosureExclude(company);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return voyageList;
	}
	
	@RequestMapping("/voyageList1")
	public @ResponseBody List getVoyageList1(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = commonUtilityService.getVoyageList1(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}
	
	@RequestMapping("/getVoyageListforGalex")
	public @ResponseBody List getVoyageListforGalex(@RequestParam("vesselCode") String vesselCode,@RequestParam("service") String service,@RequestParam("startDate") String startDate) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = commonUtilityService.getVoyageListforGalex(vesselCode,service,startDate);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}
	
	

	@RequestMapping("/voyageSectorList")
	public @ResponseBody List getVoyageSectorList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = commonUtilityService.getVoyageSectorList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}

	@RequestMapping("/getVesselList")
	public @ResponseBody List<CommonUtilityBean> getVesselList() throws CustomException {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = commonUtilityService.getVesselList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	@RequestMapping("/getBargeVoyageList")
	public @ResponseBody List<CommonUtilityBean> getBargeVoyageList() throws CustomException {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = commonUtilityService.getBargeVoyageList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	@RequestMapping("/getBothVesselList")
	public @ResponseBody List<CommonUtilityBean> getBothVesselList() throws CustomException {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = commonUtilityService.getBothVesselList();
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	@RequestMapping("/getBothVesselListCompany")
	public @ResponseBody List<CommonUtilityBean> getBothVesselListCompany(@RequestParam ("CompanyCode") String CompanyCode) throws CustomException {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = commonUtilityService.getBothVesselListCompany(CompanyCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	@RequestMapping("/getVesselListcredit")
	public @ResponseBody List<CommonUtilityBean> getVesselListcredit() throws CustomException {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = commonUtilityService.getVesselListcredit();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}

	@RequestMapping("/getSectorList")
	public @ResponseBody List<CommonUtilityBean> getSectorList() throws CustomException {
		List<CommonUtilityBean> sectorList = new ArrayList<>();
		try {
			sectorList = commonUtilityService.getSectorList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sectorList;
	}
	
	@RequestMapping("/getBothSectorList")
	public @ResponseBody List<CommonUtilityBean> getBothSectorList() throws CustomException {
		List<CommonUtilityBean> sectorList = new ArrayList<>();
		try {
			sectorList = commonUtilityService.getBothSectorList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sectorList;
	}
	
	@RequestMapping("/getSectorListcredit")
	public @ResponseBody List<CommonUtilityBean> getSectorListCredit() throws CustomException {
		List<CommonUtilityBean> sectorList = new ArrayList<>();
		try {
			sectorList = commonUtilityService.getSectorListCredit();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sectorList;
	}
	
	

	@RequestMapping("/getEmployeeList")
	public @ResponseBody List<CommonUtilityBean> getEmployeeList() throws CustomException {
		List<CommonUtilityBean> lEmployeeList = new ArrayList<>();
		try {
			lEmployeeList = commonUtilityService.getEmployeeList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lEmployeeList;
	}

	@RequestMapping("/getPortList")
	public @ResponseBody List<CommonUtilityBean> getPortList() throws CustomException {
		List<CommonUtilityBean> lPortList = new ArrayList<>();
		try {
			lPortList = commonUtilityService.getPortList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPortList;
	}
	
	@RequestMapping("/getPortISoCodeList")
	public @ResponseBody List<CommonUtilityBean> getPortISoCodeList() throws CustomException {
		List<CommonUtilityBean> lPortList = new ArrayList<>();
		try {
			lPortList = commonUtilityService.getPortISoCodeList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPortList;
	}

	@RequestMapping("/getPortISO_portList")
	public @ResponseBody List<CommonUtilityBean> getPortISO_portList() throws CustomException {
		List<CommonUtilityBean> lPortList = new ArrayList<>();
		try {
			lPortList = commonUtilityService.getPortISO_portList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPortList;
	}

	@RequestMapping("/getDepartmentList")
	public @ResponseBody List<CommonUtilityBean> getDepartmentList() throws CustomException {
		List<CommonUtilityBean> lDepartmentList = new ArrayList<>();
		try {
			lDepartmentList = commonUtilityService.getDepartmentList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lDepartmentList;
	}

	@RequestMapping("/getAgentList")
	public @ResponseBody List<CommonUtilityBean> getAgentList() throws CustomException {
		List<CommonUtilityBean> lAgentList = new ArrayList<>();
		try {
			lAgentList = commonUtilityService.getAgentList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAgentList;
	}

	@RequestMapping("/getCountryList")
	public @ResponseBody List<CommonUtilityBean> getCountryList() throws CustomException {
		List<CommonUtilityBean> lCountryList = new ArrayList<>();
		try {
			lCountryList = commonUtilityService.getCountryList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCountryList;
	}

	@RequestMapping("/getDesignationList")
	public @ResponseBody List<CommonUtilityBean> getDesignationList() throws CustomException {
		List<CommonUtilityBean> lDesignationList = new ArrayList<>();
		try {
			lDesignationList = commonUtilityService.getDesignationList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lDesignationList;
	}

	@RequestMapping("/getCustomerList")
	public @ResponseBody List<CommonUtilityBean> getCustomerList() throws CustomException {
		List<CommonUtilityBean> lCustomerList = new ArrayList<>();
		try {
			lCustomerList = commonUtilityService.getCustomerList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCustomerList;
	}

	@RequestMapping("/getQuotationList")
	public @ResponseBody List<CommonUtilityBean> getQuotationList() throws CustomException {
		List<CommonUtilityBean> lQuotationList = new ArrayList<>();
		try {
			lQuotationList = commonUtilityService.getQuotationList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lQuotationList;
	}

	@RequestMapping("/getSupplierList")
	public @ResponseBody List<CommonUtilityBean> getSupplierList() throws CustomException {
		List<CommonUtilityBean> lSupplierList = new ArrayList<>();
		try {
			lSupplierList = commonUtilityService.getSupplierList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSupplierList;
	}

	@RequestMapping("/getCompanyList")
	public @ResponseBody List<CommonUtilityBean> getCompanyList() throws CustomException {
		List<CommonUtilityBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = commonUtilityService.getCompanyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}

	@RequestMapping("/getCompanyLocationList")
	public @ResponseBody List<CommonUtilityBean> getCompanyLocationList() throws CustomException {
		List<CommonUtilityBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = commonUtilityService.getCompanyLocationList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}

	@RequestMapping("/getCompanyLocationListForBunker")
	public @ResponseBody List<CommonUtilityBean> getCompanyLocationListForBunker() throws CustomException {
		List<CommonUtilityBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = commonUtilityService.getCompanyLocationListForBunker();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}

	@RequestMapping("/getCompanyCurrency")
	public @ResponseBody CommonUtilityBean getCompanyCurrency(@RequestParam("CompanyCode") String sCompanyCode) throws CustomException {
		String sCompanyCurrency = "";
		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try {
			sCompanyCurrency = commonUtilityService.getCompanyCurrency(sCompanyCode);
			objCommonUtilityBean.setCurrencyCode(sCompanyCurrency);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCommonUtilityBean;
	}

	@RequestMapping("/getExchangeRate")
	public @ResponseBody double getExchangeRate(@RequestParam("currencyCode") String CurrencyCode) throws CustomException {
		double dExchangeRate = 1.0;
		try {
			dExchangeRate = commonUtilityService.getExchangeRate(CurrencyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return dExchangeRate;
	}

	@RequestMapping("/getExchangeRateWithCurrency")
	public @ResponseBody CommonUtilityBean getExchangeRateWithCurrency(@RequestParam("currencyCode") String CurrencyCode) throws CustomException {
		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try {
			objCommonUtilityBean = commonUtilityService.getExchangeRateWithCurrency(CurrencyCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objCommonUtilityBean;
	}

	@RequestMapping("/getExchangeRateWithCurrencyByMaxDate")
	public @ResponseBody CommonUtilityBean getExchangeRateWithCurrencyByMaxDate(@RequestParam("currencyCode") String CurrencyCode) throws CustomException {
		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try {
			objCommonUtilityBean = commonUtilityService.getExchangeRateWithCurrencyByMaxDate(CurrencyCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objCommonUtilityBean;
	}
	
	@RequestMapping("/getPayerCurrency")
	public @ResponseBody CommonUtilityBean getPayerCurrency(@RequestParam("payerid") String payercode) throws CustomException {
		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try {
			objCommonUtilityBean = commonUtilityService.getPayerCurrency(payercode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objCommonUtilityBean;
	}

	@RequestMapping("/getExchangeRateWithCurrencyBySailingDate")
	public @ResponseBody CommonUtilityBean getExchangeRateWithCurrencyBySailingDate(@RequestParam("currencyCode") String CurrencyCode,
			@RequestParam("sailingDate") String sailingDate) throws CustomException {
		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try {
			objCommonUtilityBean = commonUtilityService.getExchangeRateWithCurrencyBySailingDate(CurrencyCode, sailingDate);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objCommonUtilityBean;
	}

	@RequestMapping("/getDefaultExchangeRate")
	public @ResponseBody double getDefaultExchangeRate(@RequestParam("currencyCode") String CurrencyCode) throws CustomException {
		double dExchangeRate = 1.0;
		try {
			dExchangeRate = commonUtilityService.getDefaultExchangeRate(CurrencyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return dExchangeRate;
	}
	
	@RequestMapping("/getDatebasedExchangeRate")
	public @ResponseBody double getDatebasedExchangeRate(@RequestParam("currencyCode") String CurrencyCode,@RequestParam("invoicedate") String invoicedate) throws CustomException {
		double dExchangeRate = 1.0;
		try {
			
			dExchangeRate = commonUtilityService.getDatebasedExchangeRate(CurrencyCode,invoicedate);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return dExchangeRate;
	}

	@RequestMapping("/getSubAccountCodeListTradeDebtors")
	public @ResponseBody List<CommonUtilityBean> getSubAccountCodeListTradeDebtors() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getSubAccountCodeListTradeDebtors();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubAccountList;
	}
	
	@RequestMapping("/getSubAccountCodeListTradeDebtorsALL") //GL
	public @ResponseBody List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsALL() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getSubAccountCodeListTradeDebtorsALL();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubAccountList;
	}

	@RequestMapping("/getonlypayer")
	public @ResponseBody List<CommonUtilityBean> getonlypayer() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getonlypayer();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubAccountList;
	}

	@RequestMapping("/getonlypayerForJV")
	public @ResponseBody List<CommonUtilityBean> getonlypayerForJV() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getonlypayerForJV();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubAccountList;
	}

	@RequestMapping("/getonlySupplier")
	public @ResponseBody List<CommonUtilityBean> getonlySupplier() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getonlySupplier();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubAccountList;
	}

	@RequestMapping("/getSubAccountCodeListTradeDebtorsCP")
	public @ResponseBody List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCP() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getSubAccountCodeListTradeDebtorsCP();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubAccountList;
	}

	@RequestMapping("/getSubAccountCodeListTradeDebtorsCR")
	public @ResponseBody List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getSubAccountCodeListTradeDebtorsCR();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubAccountList;
	}
	
	
	@RequestMapping("/getSubAccountCodeListTradeDebtorsCR1")
	public @ResponseBody List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR1() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getSubAccountCodeListTradeDebtorsCR1();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubAccountList;
	}

	@RequestMapping("/getSubAccountCodeListTradeCreditors")
	public @ResponseBody List<CommonUtilityBean> getSubAccountCodeListTradeCreditors() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getSubAccountCodeListTradeCreditors();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return lSubAccountList;
	}
	
	@RequestMapping("/getSubAccountCodeListTradeCreditorsALL") //GL
	public @ResponseBody List<CommonUtilityBean> getSubAccountCodeListTradeCreditorsALL() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getSubAccountCodeListTradeCreditorsALL();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return lSubAccountList;
	}
	
	@RequestMapping("/getPayerGroup")
	public @ResponseBody List<CommonUtilityBean> getPayerGroup() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getPayerGroup();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubAccountList;
	}

	@RequestMapping("/getassetList")
	public @ResponseBody List<CommonUtilityBean> getassetList() throws CustomException {
		List<CommonUtilityBean> lAssetList = new ArrayList<>();
		try {
			lAssetList = commonUtilityService.getassetList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return lAssetList;
	}

	@RequestMapping("/getStaffListForAdvances")
	public @ResponseBody List<CommonUtilityBean> getStaffListForAdvances(@RequestParam String companyCode) throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getStaffListForAdvances(companyCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return lSubAccountList;
	}
	
	@RequestMapping("/getStaffListForAdvancesALL")
	public @ResponseBody List<CommonUtilityBean> getStaffListForAdvancesALL(@RequestParam String companyCode) throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getStaffListForAdvancesALL(companyCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return lSubAccountList;
	}

	@RequestMapping("/getJvPartnerAccount")
	public @ResponseBody List<CommonUtilityBean> getJvPartnerAccount() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.getJvPartnerAccount();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return lSubAccountList;
	}

	/**
	 * get Account Head Data from ACCOUNT_HEAD_MASTER tbl
	 *
	 * @return
	 * @throws CustomException
	 */
	@RequestMapping("/getCostCentreData")
	public @ResponseBody CommonUtilityResultBean getCostCentreList() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getCostCentreList());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/checkUniqueNameExists")
	public @ResponseBody boolean checkUniqueNameExists(@RequestParam("codeAndName") String value, @RequestParam("formfield") String fieldName,
			@RequestParam("screenName") String screenName) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = commonUtilityService.checkUniqueNameExists(value, fieldName, screenName);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}

		return isSuccess;
	}

	@RequestMapping("/getSurveyorList")
	public @ResponseBody List<AttributeBean> getSurveyorList() throws CustomException {
		List<AttributeBean> lSurveyorList = new ArrayList<>();
		try {
			lSurveyorList = commonUtilityService.getSurveyorList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurveyorList;
	}

	@RequestMapping("/getVesselService")
	public @ResponseBody CommonUtilityBean getVesselService(@RequestParam("voyageCode") String sVoyageCode) throws CustomException {
		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try {
			objCommonUtilityBean = commonUtilityService.getVesselService(sVoyageCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCommonUtilityBean;
	}
	
	@RequestMapping("/getVesselServicecredit")
	public @ResponseBody CommonUtilityBean getVesselServiceCredit(@RequestParam("voyageCode") String sVoyageCode) throws CustomException {
		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try {
			objCommonUtilityBean = commonUtilityService.getVesselServiceCredit(sVoyageCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCommonUtilityBean;
	}

	@RequestMapping("/getSectorVessel")
	public @ResponseBody List<CommonUtilityBean> SectorBasedVessel(@RequestParam("sectorCode") String sectorCode) throws CustomException {
		List<CommonUtilityBean> objCommonUtilityBean = new ArrayList<>();
		try {
			objCommonUtilityBean = commonUtilityService.getSectorBasedVessel(sectorCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCommonUtilityBean;
	}

	@RequestMapping("/getSupplierCurrency")
	public @ResponseBody CommonUtilityBean getSupplierCurrency(@RequestParam("supplierCode") String supplierCode) throws CustomException {
		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try {
			objCommonUtilityBean = commonUtilityService.getSupplierCurrency(supplierCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCommonUtilityBean;
	}

	@RequestMapping("/companyName")
	public @ResponseBody CommonUtilityBean getCompanyName() throws CustomException {
		CommonUtilityBean commonUtilityBean = new CommonUtilityBean();

		try {
			commonUtilityBean = commonUtilityService.getCompanyName();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityBean;
	}

	@RequestMapping("/getAccountCodeListSupplier")
	public @ResponseBody List<CommonUtilityBean> getSupplierListWthAcctCode() throws CustomException {
		List<CommonUtilityBean> lsupplierList = new ArrayList<>();
		try {
			lsupplierList = commonUtilityService.getSupplierListWthAcctCode();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lsupplierList;
	}

	@RequestMapping("/getSurchargePort")
	public @ResponseBody CommonUtilityResultBean getSurchargePort() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getSurchargePort());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/getSectorCompany")
	public @ResponseBody List<CommonUtilityBean> getSectorWiseCompany() throws CustomException {
		List<CommonUtilityBean> lsupplierList = new ArrayList<>();
		try {
			lsupplierList = commonUtilityService.getSectorWiseCompany();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lsupplierList;
	}

	@RequestMapping("/getVessel")
	public @ResponseBody List<CommonUtilityBean> getVessel() throws CustomException {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = commonUtilityService.getVessel();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

		return vesselList;
	}

	@RequestMapping("/getStaffList")
	public @ResponseBody List<CommonUtilityBean> getStaffList() throws CustomException {
		List<CommonUtilityBean> getStaffList = new ArrayList<>();
		try {
			getStaffList = commonUtilityService.getStaffList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return getStaffList;
	}

	@RequestMapping("/getVendorList")
	public @ResponseBody List<CommonUtilityBean> getVendorList() throws CustomException {
		List<CommonUtilityBean> getVendorList = new ArrayList<>();
		try {
			getVendorList = commonUtilityService.getVendorList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return getVendorList;
	}
	
	@RequestMapping("/getVendorListALL") //GL
	public @ResponseBody List<CommonUtilityBean> getVendorListALL() throws CustomException { 
		List<CommonUtilityBean> getVendorList = new ArrayList<>();
		try {
			getVendorList = commonUtilityService.getVendorListALL();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return getVendorList;
	}

	@RequestMapping("/getSectorCompanyCode")
	public @ResponseBody CommonUtilityResultBean getSectorCompany(@RequestParam("sector") String sector) throws CustomException {
		String company = "";
		CommonUtilityResultBean rbean = new CommonUtilityResultBean();
		try {
			company = scheduleVoyageService.getSectorCompany(sector);
			rbean.setCode(company);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println(company);
		return rbean;
	}

	@RequestMapping("/getVatTypeList")
	public @ResponseBody List<CommonUtilityBean> getVatTypeList(@RequestParam("company") String company) throws CustomException {
		List<CommonUtilityBean> getVatTypeList = new ArrayList<>();
		try {
			getVatTypeList = commonUtilityService.getVatTypeList(company);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return getVatTypeList;
	}

	@RequestMapping("/getVatPercList")
	public @ResponseBody List<CommonUtilityBean> getVatPercList(@RequestParam("company") String company) throws CustomException {
		List<CommonUtilityBean> getVatPercList = new ArrayList<>();
		try {
			getVatPercList = commonUtilityService.getVatPercList(company);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return getVatPercList;
	}

	@RequestMapping("/getVoyageService")
	public @ResponseBody List<CommonUtilityBean> getVoyageService(@RequestParam("service") String service) throws CustomException {
		List<CommonUtilityBean> objCommonUtilityBean = new ArrayList<>();
		try {
			objCommonUtilityBean = commonUtilityService.getVoyageService(service);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCommonUtilityBean;
	}
	
	@RequestMapping("/getVoyageServiceSwap")
	public @ResponseBody List<CommonUtilityBean> getVoyageServiceSwap(@RequestParam("service") String service,@RequestParam("vessel") String refId) throws CustomException {
		List<CommonUtilityBean> objCommonUtilityBean = new ArrayList<>();
		try {
			objCommonUtilityBean = commonUtilityService.getVoyageServiceSwap(service,refId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCommonUtilityBean;
	}

	@RequestMapping("/getCost")
	public @ResponseBody CommonUtilityBean getCost(@RequestBody String voyage) throws CustomException {
		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try {
			objCommonUtilityBean = commonUtilityService.getCost(voyage);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objCommonUtilityBean;
	}

	@RequestMapping("/getVatAccountList")
	public @ResponseBody List<CommonUtilityBean> getVatAccountList() throws CustomException {
		List<CommonUtilityBean> getVatTypeList = new ArrayList<>();
		try {
			getVatTypeList = commonUtilityService.getVatAccountList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return getVatTypeList;
	}

	@RequestMapping("/getSubslotPayer")
	public @ResponseBody List<CommonUtilityBean> getSubslotPayer() throws CustomException {
		List<CommonUtilityBean> getVatTypeList = new ArrayList<>();
		try {
			getVatTypeList = commonUtilityService.getSubslotPayer();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return getVatTypeList;
	}
	
	
	@RequestMapping("/getVatAccountListInv")
	public @ResponseBody List<CommonUtilityBean> getVatAccountListInv(@RequestParam("company") String company,@RequestParam("currency") String currency) throws CustomException {
		List<CommonUtilityBean> getVatTypeList = new ArrayList<>();
		try {
			getVatTypeList = commonUtilityService.getVatAccountListInv(company,currency);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return getVatTypeList;
	}

	
	
	@RequestMapping("/getCrDtlAccountHeadDataCN")
	public @ResponseBody CommonUtilityResultBean getCrDtlAccountHeadDataCN() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getAccountHeadDataCN());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	
	
	@RequestMapping("/getTrademailid")
	public @ResponseBody CommonUtilityBean getTrademailid(@RequestBody TradeNotice tradeNotice) throws CustomException {
		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try {
			objCommonUtilityBean = commonUtilityService.getTrademailid(tradeNotice);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objCommonUtilityBean;
	}
	
	@RequestMapping(value = "/getCompVoyageDash")
	public @ResponseBody CommonUtilityResultBean getCompVoyageDash() throws Exception {
		CommonUtilityResultBean resultBean = new CommonUtilityResultBean();
		List<CommonUtilityBean> list = new ArrayList<>();		
		try {
			list = commonUtilityService.getCompVoyageDash();
			resultBean.setCommonUtilityBean(list);
 		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;

	}
	
	@RequestMapping("/tradecreditorslist")
	public @ResponseBody List<CommonUtilityBean> tradecreditorslist() throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = commonUtilityService.tradecreditorslist();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubAccountList;
	}
	
	@RequestMapping("/getPortByVoyage")
	public @ResponseBody PendingBlResultBean getPortByVoyage(@RequestParam String voyageId) throws CustomException {
		PendingBlResultBean objPendingBlResultBean = new PendingBlResultBean();
		try {
			objPendingBlResultBean = commonUtilityService.getPortByVoyage(voyageId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objPendingBlResultBean;
	}
	
	@RequestMapping("/getPortByVoyageISO")
	public @ResponseBody PendingBlResultBean getPortByVoyageISO(@RequestParam String voyageId) throws CustomException {

	    PendingBlResultBean objPendingBlResultBean = new PendingBlResultBean();

	    try {
	        objPendingBlResultBean = commonUtilityService.getPortByVoyageISO(voyageId);
	    } catch (Exception e) {
	        throw new CustomException();
	    }

	    return objPendingBlResultBean;
	}
	
	@RequestMapping("/getPortByISO")
	public @ResponseBody CommonUtilityResultBean getPortByISO(@RequestParam String portIso) throws CustomException {
		CommonUtilityResultBean objPendingBlResultBean = new CommonUtilityResultBean();
		try {
			objPendingBlResultBean = commonUtilityService.getPortByIso(portIso);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return objPendingBlResultBean;
	}
	
	@RequestMapping("/getPortwithoutseqByVoyage")
	public @ResponseBody PendingBlResultBean getPortwithoutseqByVoyage(@RequestParam String voyageId) throws CustomException {
		PendingBlResultBean objPendingBlResultBean = new PendingBlResultBean();
		try {
			objPendingBlResultBean = commonUtilityService.getPortwithoutseqByVoyage(voyageId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objPendingBlResultBean;
	} 
	
	@RequestMapping("/getPortwithoutseqByVoyagecredit")
	public @ResponseBody PendingBlResultBean getPortwithoutseqByVoyageCredit(@RequestParam String voyageId) throws CustomException {
		PendingBlResultBean objPendingBlResultBean = new PendingBlResultBean();
		try {
			objPendingBlResultBean = commonUtilityService.getPortwithoutseqByVoyageCredit(voyageId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objPendingBlResultBean;
	}
	
	@RequestMapping("/searchAllocatedInvoicelist")
	public @ResponseBody CommonUtilityResultBean getAllocatedInvoicelist(@RequestBody AllocatedInvoiceListBean invoicelist) throws CustomException, InterruptedException {
		CommonUtilityResultBean resultBean = new CommonUtilityResultBean();
		
			try {
				resultBean.setListBean(commonUtilityService.getAllocatedInvoicelist(invoicelist));
				resultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
			
			finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3646", "", "Search");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		
		return resultBean;
	}
	
	@RequestMapping("/reverseValidation")
	public @ResponseBody CommonUtilityBean reverseValidation(@RequestBody CommonUtilityBean commonUtilityBean) throws CustomException  {
		CommonUtilityBean resultBean = new CommonUtilityBean();
		
			try {
				resultBean =commonUtilityService.reverseValidation(commonUtilityBean);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		
		return resultBean;
	}
	
	@RequestMapping("/getCompanyListBYFormCode")
	public @ResponseBody List<CommonUtilityBean> getCompanyList(@RequestParam("formCode") String formCode) throws CustomException {
		List<CommonUtilityBean> lCompanyList = new ArrayList<>();

		try {
			lCompanyList = commonUtilityService.getCompanyList(formCode);
			System.out.println(lCompanyList);
		} catch (Exception e) {
			throw new CustomException();
		}

		return lCompanyList;
	}
	
	@RequestMapping("/getUserListByVouchersCreated")
	public @ResponseBody List<CommonUtilityBean> getUserListByVouchersCreated() throws CustomException {
		List<CommonUtilityBean> lUserList = new ArrayList<>();

		try {
			lUserList = commonUtilityService.getUserListByVouchersCreated();
			System.out.println(lUserList);
		} catch (Exception e) {
			throw new CustomException();
		}

		return lUserList;
	}
	
	@RequestMapping("/getVoucherTypeList")
	public @ResponseBody List<CommonUtilityBean> getVoucherTypeList() throws CustomException {
		List<CommonUtilityBean> lvoucherTypeList = new ArrayList<>();

		try {
			lvoucherTypeList = commonUtilityService.getVoucherTypeList();
			System.out.println(lvoucherTypeList);
		} catch (Exception e) {
			throw new CustomException();
		}

		return lvoucherTypeList;
	}
	
	@RequestMapping("/getVATDateList")
	public @ResponseBody List<CommonUtilityBean> getVATDateList() throws CustomException {
		List<CommonUtilityBean> lvoucherTypeList = new ArrayList<>();

		try {
			lvoucherTypeList = commonUtilityService.getVATDateList();
			System.out.println(lvoucherTypeList);
		} catch (Exception e) {
			throw new CustomException();
		}

		return lvoucherTypeList;
	}
	
	@RequestMapping("/getDeptList")
	public @ResponseBody List<CommonUtilityBean> getDeptList() throws CustomException {
		List<CommonUtilityBean> lDeptList = new ArrayList<>();

		try {
			lDeptList = commonUtilityService.getDeptList();
			System.out.println(lDeptList);
		} catch (Exception e) {
			throw new CustomException();
		}

		return lDeptList;
	}
	
	@RequestMapping("/getUserEntryReport")
	public @ResponseBody CommonUtilityResultBean getUserEntryReport(@RequestBody CommonUtilityBean commonUtilityBean) throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try {
			commonUtilityResultBean=commonUtilityService.getUserEntryReport(commonUtilityBean);
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return commonUtilityResultBean;
	}
	
	@RequestMapping(value="/getUserEntryReportExcel", method = RequestMethod.POST)
	public @ResponseBody CommonUtilityResultBean getUserEntryReportExcel(@RequestBody CommonUtilityBean commonUtilityBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try {
			commonUtilityService.generateExcel(ConfigurationProps.exportFilesPath,commonUtilityBean);
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return commonUtilityResultBean;
	}
	
	@RequestMapping("/getVoyageListNew")
	public @ResponseBody List<CommonUtilityBean> getVoyageListNew() throws CustomException {
		List<CommonUtilityBean> voyageLst = new ArrayList<>();
		try {
			voyageLst = commonUtilityService.getVoyageListNew();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageLst;
	}
	
	@RequestMapping("/validateFileServiceProfile")
	public @ResponseBody CommonUtilityResultBean validateFileServiceProfile(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws CustomException {
	    CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

	    try {
	        Tika tika = new Tika();
	        File finalFile = convert(file);
	        String fileContentType = tika.detect(finalFile);
	        String extension = FilenameUtils.getExtension(file.getOriginalFilename());

	        // Check for valid image MIME type and extension
	        boolean isJpg = fileContentType.equalsIgnoreCase("image/jpeg") && 
	                        (extension.equalsIgnoreCase("jpg") || extension.equalsIgnoreCase("jpeg"));
	        boolean isPng = fileContentType.equalsIgnoreCase("image/png") && 
	                        extension.equalsIgnoreCase("png");

	        if (isJpg || isPng) {
	            commonUtilityResultBean.setSuccess(true);
	            System.out.println("Valid File - " + file.getOriginalFilename());
	        } else {
	            commonUtilityResultBean.setSuccess(false);
	            commonUtilityResultBean.setMessage("Only JPG and PNG files are allowed: " + file.getOriginalFilename());
	        }

	    } catch (Exception e) {
	        commonUtilityResultBean.setSuccess(false);
	        commonUtilityResultBean.setMessage("Invalid File: " + file.getOriginalFilename());
	        e.printStackTrace();
	    }
	    return commonUtilityResultBean;
	}

	
	@RequestMapping("/validateFile")
	public @ResponseBody CommonUtilityResultBean validateFile(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean= new CommonUtilityResultBean();
		
		try {
			
			Tika tika = new Tika();
			File finalFile = convert(file);
			String fileContentType = tika.detect(finalFile);
			String extension = FilenameUtils.getExtension(file.getOriginalFilename());
			if (contentTypes.contains(fileContentType) && extension.equalsIgnoreCase("exe")) {
				commonUtilityResultBean.setSuccess(false);
				commonUtilityResultBean.setMessage("Invalid File"+file.getOriginalFilename());
			} else {
				commonUtilityResultBean.setSuccess(true);
				System.out.print("Valid File- " + file.getOriginalFilename());
			}
			
		} catch (Exception e) {
			commonUtilityResultBean.setSuccess(false);
			commonUtilityResultBean.setMessage("Invalid File"+file.getOriginalFilename());
			e.printStackTrace();
		}
		return commonUtilityResultBean;
	}
	
	@RequestMapping("/validateFiles")
	public @ResponseBody CommonUtilityResultBean validateFiles(@RequestParam("files") MultipartFile[] files, HttpServletRequest request) throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean= new CommonUtilityResultBean();

		for(MultipartFile file : files) {
			try {
				Tika tika = new Tika();
				File finalFile = convert(file);
				String fileContentType = tika.detect(finalFile);
				String extension = FilenameUtils.getExtension(file.getOriginalFilename());
				if (contentTypes.contains(fileContentType) && extension.equalsIgnoreCase("exe")) {
					commonUtilityResultBean.setSuccess(false);
					commonUtilityResultBean.setMessage("Invalid File "+file.getOriginalFilename());
					break;
				} else {
					commonUtilityResultBean.setSuccess(true);
					System.out.println("Valid File- " + file.getOriginalFilename());
				}
			} catch(Exception e) {
				commonUtilityResultBean.setSuccess(false);
				commonUtilityResultBean.setMessage("Invalid File "+file.getOriginalFilename());
				e.printStackTrace();
				return commonUtilityResultBean;
			}
		}
			
		return commonUtilityResultBean;
	}
	
	public File convert(MultipartFile file) throws IOException {
		File convFile = new File(file.getOriginalFilename());
		convFile.createNewFile();
		FileOutputStream fos = new FileOutputStream(convFile);
		fos.write(file.getBytes());
		fos.close();
		return convFile;
	}
	
	@RequestMapping("/getBankAcct")
	public @ResponseBody CommonUtilityResultBean getBankAcct() throws CustomException {
		// System.out.println(new Date());
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		String value = "getMlo";
		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getBankAcct());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		// System.out.println(new Date());
		return commonUtilityResultBean;
	}
	
	
	@RequestMapping("/getSectorByPort")
	public @ResponseBody CommonUtilityResultBean getSectorByPort(@RequestParam ("port") String port ) throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(commonUtilityService.getSectorByPort(port));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	
	@RequestMapping(value = "/getForms",method = RequestMethod.GET)
	public @ResponseBody List<SelectivityBean> getFormList(@RequestParam String form) throws Exception {
		 List<SelectivityBean> resultBean = new ArrayList<>();
		try {
			resultBean = commonUtilityService.getFormList(form);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping("/portPairList")
	public @ResponseBody List<SelectivityBean> portPairListByVoyage(@RequestParam("voyage") String voyageCode) throws CustomException {
		List<SelectivityBean> voyageList = new ArrayList<>();
		try {
			voyageList = commonUtilityService.portPairListByVoyage(voyageCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}
	
	
	@RequestMapping("/getSectorVesselSwap")
	public @ResponseBody List<CommonUtilityBean> SectorBasedVesselSwap(@RequestParam("sectorCode") String sectorCode) throws CustomException {
		List<CommonUtilityBean> objCommonUtilityBean = new ArrayList<>();
		try {
			objCommonUtilityBean = commonUtilityService.SectorBasedVesselSwap(sectorCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCommonUtilityBean;
	}
	
	
	@RequestMapping("/getSectorForSwap")
	public @ResponseBody SwapDeclarationResultBeanNew getSectorForSwap(@RequestParam("swapId") String swapId) throws CustomException {
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();

		try {
			rBean.setSecList(commonUtilityService.getSectorForSwap(swapId));
			rBean.setSecListNew(commonUtilityService.getSectorForNONGFSSwap(swapId));
			rBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return rBean;
	}
	
	@RequestMapping("/getSectorBasedVesselList")
	public @ResponseBody List<CommonUtilityBean> getSectorBasedVesselList(@RequestParam("service") String service) throws CustomException {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = commonUtilityService.getSectorBasedVesselList(service);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	@RequestMapping("/getVesselBasedSlot")
	public @ResponseBody List getVesselBasedSlot(@RequestParam("vessel") String vesselCode) throws CustomException {
		List slotList = new ArrayList();

		try {
			slotList = commonUtilityService.getVesselBasedSlot(vesselCode);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return slotList;
	}

	@RequestMapping("/getLocalCurrencyExRate")
	public @ResponseBody double getLocalCurrencyExRate(@RequestParam("date") String date) throws CustomException {
		double dExchangeRate = 1.0;
		System.out.println(date);
		try {
			dExchangeRate = commonUtilityService.getLocalCurrencyExRate(date);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return dExchangeRate;
	}
	
	@RequestMapping("/getAccountCodeList")
	public @ResponseBody List<SelectivityBean> getAccountCodeList()  {
		List<SelectivityBean> objCommonUtilityBean = new ArrayList<>();
		try {
			objCommonUtilityBean = commonUtilityService.getAccountCodeList();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCommonUtilityBean;
	}
	
	@RequestMapping("/getAllSupplierList")
	public @ResponseBody List<SelectivityBean> getAllSupplierList()  {
		List<SelectivityBean> objCommonUtilityBean = new ArrayList<>();
		try {
			objCommonUtilityBean = commonUtilityService.getAllSupplierList();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCommonUtilityBean;
	}
	
	@RequestMapping("/getPayerList")
	public @ResponseBody List<SelectivityBean> getPayerList()  {
		List<SelectivityBean> objCommonUtilityBean = new ArrayList<>();
		try {
			objCommonUtilityBean = commonUtilityService.getPayerList();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCommonUtilityBean;
	
	
 }
	
}


