package com.feedertech.finance.controlscreen.charterhiremaster;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CustomerMasterResultBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.customer.CustomerMasterService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselapproval.VACharterHireHDRBean;
import com.feedertech.operations.vesselapproval.VACharterHireStmtBean;
import com.feedertech.operations.vesselapproval.VAInsuranceBean;
import com.feedertech.operations.vesselapproval.VesselApprovalResultBean;

/**
 * 
 * @author paragon
 *
 */
@Controller
@RequestMapping(value = "app/charterHireMaster")
public class CharterHireMasterController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CharterHireMasterController.class);
	@Autowired
	CharterHireMasterService objCharterHireMasterService;
	
	@Autowired
	private CustomerMasterService customerMasterService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Value("${export.files.serverPath}")
	public String ServerPath;

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addCharterHireMaster(@RequestBody VACharterHireHDRBean objCharterHiremasterdto) {
		boolean isSuccess = false;
		try {
			isSuccess = objCharterHireMasterService.insertCharterHireMaster(objCharterHiremasterdto);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean updateCharterHireMaster(@RequestBody VACharterHireHDRBean objCharterHiremasterdto) throws CustomException {
		boolean isSuccess = false;

		try {

			isSuccess = objCharterHireMasterService.updateCharterHireMaster(objCharterHiremasterdto);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/dropDownList")
	public @ResponseBody CharterHireMasterResultBean getDropDownList() throws CustomException {
		List lCurrencyList = new ArrayList();
		List lCharterList = new ArrayList();
		List livesselList = new ArrayList();

		CharterHireMasterResultBean objCharterHireMasterResultBean = new CharterHireMasterResultBean();
		try {
			lCurrencyList = objCharterHireMasterService.getCurrencyList();
			livesselList = objCharterHireMasterService.getVesselList();
			lCharterList = objCharterHireMasterService.getCharterList();
			objCharterHireMasterResultBean.setsDays(CommonUtil.getDaysList());
			objCharterHireMasterResultBean.setsMonths(CommonUtil.getMonthsList5Years());
			objCharterHireMasterResultBean.setPeriodTypes(CommonUtil.getPeriodTypes());
			objCharterHireMasterResultBean.setListCurrencyList(lCurrencyList);
			objCharterHireMasterResultBean.setListCharterlist(lCharterList);
			objCharterHireMasterResultBean.setListVesselList(livesselList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

		}

		return objCharterHireMasterResultBean;
	}

	@RequestMapping("/vesselList")
	public @ResponseBody List getVeeslList() throws CustomException {
		List livesselList = new ArrayList();

		try {
			livesselList = objCharterHireMasterService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return livesselList;
	}

	@RequestMapping("/charterList")
	public @ResponseBody List getCharterList() throws CustomException {
		List lCharterList = new ArrayList();

		try {
			lCharterList = objCharterHireMasterService.getCharterList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCharterList;
	}

	@RequestMapping("/currencyList")
	public @ResponseBody List getCurrencyList() throws CustomException {
		List lCurrencyList = new ArrayList();

		try {
			lCurrencyList = objCharterHireMasterService.getCurrencyList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCurrencyList;
	}

	@RequestMapping("/exchangeRate")
	public @ResponseBody Double getExchangeRateValue(@RequestParam("currencyCode") String currency) throws CustomException {
		double exchangeRate = 0.0;
		try {
			exchangeRate = objCharterHireMasterService.getExchangeRateValue(currency);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return exchangeRate;
	}

	@RequestMapping("/ownerName")
	public @ResponseBody CharterHireMasterResultBean getOwnerValue(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		CharterHireMasterResultBean objcharterhireresultbean = new CharterHireMasterResultBean();
		String owner = "";
		try {
			owner = objCharterHireMasterService.getOwnername(vesselCode);
			objcharterhireresultbean.setOwnerName(owner);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objcharterhireresultbean;
	}

	@RequestMapping("/list")
	public @ResponseBody CharterHireMasterResultBean getCharterHireMasterList() throws CustomException {
		CharterHireMasterResultBean objApprovalResultBean = new CharterHireMasterResultBean();
		try {
			objApprovalResultBean.setLvaCharterHireHDRBeans(objCharterHireMasterService.getCharterHireMasterList());

			objApprovalResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0007", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objApprovalResultBean;
	}

	@RequestMapping("/getCharterEditList")
	public @ResponseBody VACharterHireHDRBean getCharterHireEditList(@RequestParam("charterHireCode") String charterHireCode) throws CustomException {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		VACharterHireHDRBean objcharterhiredtobean = new VACharterHireHDRBean();
		objcharterhiredtobean = objCharterHireMasterService.getCharterHireEditList(charterHireCode);
		objVesselApprovalResultBean.setlVAInsuranceBean(objCharterHireMasterService.getVAInsuranceBeanList(charterHireCode));

		return objcharterhiredtobean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteCharterHire(@RequestBody String charterHireCode) throws CustomException {
		boolean isDeleted = false;
		try {
			isDeleted = objCharterHireMasterService.deleteCharterHireMaster(charterHireCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isDeleted;
	}
	
	
	@RequestMapping("/getvesselapproval")
	public @ResponseBody VesselApprovalResultBean getVesselApproval() throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		List<VACharterHireHDRBean>  alChBean = new ArrayList<>();
		List<VACharterHireStmtBean> lChStmtBean = new ArrayList<>();
		try { 
			objVesselApprovalResultBean.setlAllocationTypeBean(CommonUtil.getAllocationTypeList());
			objVesselApprovalResultBean.setsDays(CommonUtil.getDaysList());
			objVesselApprovalResultBean.setsMonths(CommonUtil.getMonthsList5Years());
			objVesselApprovalResultBean.setPeriodTypes(CommonUtil.getPeriodTypes());
			objVesselApprovalResultBean.setInsuranceTypeList(CommonUtil.getInsuranceTypeList());
			objVesselApprovalResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}

	
 	@RequestMapping("/saveinsurancebean")
	public @ResponseBody VesselApprovalResultBean saveInsuranceBean(@RequestBody List<VAInsuranceBean> lInsuranceBean) throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			if (lInsuranceBean.size() > 0) {
				boolean isSuccess = objCharterHireMasterService.saveVAInsuranceBean(lInsuranceBean);
				if (isSuccess) {
					objVesselApprovalResultBean.setlVAInsuranceBean(objCharterHireMasterService.getVAInsuranceBeanList(lInsuranceBean.get(0)
							.getCharterHireCode()));
					objVesselApprovalResultBean.setSuccess(isSuccess);
				}
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	} 
 	
	@RequestMapping("/getVAInsuranceBeanList")
	public @ResponseBody VesselApprovalResultBean getVAInsuranceBeanList(@RequestParam("charterHireCode") String charterHireCode) throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
					objVesselApprovalResultBean.setlVAInsuranceBean(objCharterHireMasterService.getVAInsuranceBeanList(charterHireCode));
					objVesselApprovalResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}

	// excel
	@RequestMapping(value = "/excelexport")
	public @ResponseBody VACharterHireHDRBean exportExcel(@RequestBody VACharterHireHDRBean reffbean, HttpServletRequest request,
			HttpServletRequest response) throws CustomException {
		VACharterHireHDRBean refbean = new VACharterHireHDRBean();
		List<VACharterHireHDRBean> list = new ArrayList<>();
	
		try {
			System.out.println("Inside export excel");
			System.out.println(ServerPath);
			list = objCharterHireMasterService.exportExcel(reffbean, ConfigurationProps.exportFilesPath+ "/ExcelCharterHireReport.xls");
			if (list.size()>0) {
				refbean.setMessage(ServerPath+ "/ExcelCharterHireReport.xls");
				System.out.println("After - "+ServerPath);
				refbean.setSuccess(true);
			} else {
				refbean.setSuccess(false);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return refbean;
	}
	
	//Controller Change
	@RequestMapping("/customerList")
	public @ResponseBody CustomerMasterResultBean getCustomerList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		userDetails.isAgent();
		System.out.println("list of customers");
		CustomerMasterResultBean objCustomerMasterResultBean = new CustomerMasterResultBean();
		objCustomerMasterResultBean.setCustomerList(customerMasterService.getCustomerList(limit, offset));
		objCustomerMasterResultBean.setCustomerNames(customerMasterService.getCustomerShortNames());
		objCustomerMasterResultBean.setSuccess(true);
		objCustomerMasterResultBean.setAgent(userDetails.isAgent());
		return objCustomerMasterResultBean;
	}
}
