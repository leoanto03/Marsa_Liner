package com.feedertech.salesmktg.deadFreightProvision;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.quotation.QuotationService;

@Controller
@RequestMapping(value = "app/deadFreightProvision")
public class DeadFreightProvisionController {

	@Autowired
	DeadFreightProvisionService objProvisionService;

	@Autowired
	QuotationService QuotationService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Value("${export.files.absolutePath}")
	private String local;

	@Value("${export.files.serverPath}")
	private String server;

	@RequestMapping("/list")
	public @ResponseBody DeadFreightProvisionResultBean getQuotationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		DeadFreightProvisionResultBean quotationResultBean = new DeadFreightProvisionResultBean();
		System.out.println(new Date());
		try {
			quotationResultBean.setlQuotationBean(objProvisionService.getQuotationList(limit, offset));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3776", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		System.out.println(new Date());
		return quotationResultBean;
	}

	@RequestMapping(value = "/getQuotation", method = RequestMethod.GET)
	public @ResponseBody DeadFreightProvisionResultBean getQuotation(@RequestParam String quotation) throws CustomException {
		System.out.println(quotation);
		DeadFreightProvisionResultBean quotationResultBean = new DeadFreightProvisionResultBean();
		try {
			quotationResultBean.setlQuotationBean(objProvisionService.getQuotation(quotation));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;

	}
	
	@RequestMapping(value = "/searchQuoation", method = RequestMethod.POST)
	public @ResponseBody DeadFreightProvisionResultBean searchQuoation(@RequestBody DeadFreightProvisionBean quotationBean) throws CustomException {
		DeadFreightProvisionResultBean quotationResultBean = new DeadFreightProvisionResultBean();

		try {
			quotationResultBean.setlQuotationBean(objProvisionService.searchQuoation(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	@RequestMapping(value = "/saveQuotation", method = RequestMethod.POST)
	public @ResponseBody DeadFreightProvisionResultBean saveQuotation(@RequestBody DeadFreightProvisionBean quotationBean) throws CustomException {
		DeadFreightProvisionResultBean quotationResultBean = new DeadFreightProvisionResultBean();
		try {
			quotationResultBean = (objProvisionService.saveQuotationHeader(quotationBean));
		} catch (Exception e) {
			e.printStackTrace();

			quotationResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}
		return quotationResultBean;
	}

	@RequestMapping(value = "/updateQuotation", method = RequestMethod.POST)
	public @ResponseBody DeadFreightProvisionResultBean updateQuotation(@RequestBody DeadFreightProvisionBean quotationBean) throws CustomException {
		DeadFreightProvisionResultBean quotationResultBean = new DeadFreightProvisionResultBean();
		try {

			quotationResultBean = (objProvisionService.updateQuotationHeader(quotationBean));
			if (quotationResultBean.isSuccess() == true) {
				quotationResultBean.setSuccess(true);
			} else {
				quotationResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			quotationResultBean.setMessage(e.getMessage());
			// throw new CustomException();

		}
		return quotationResultBean;
	}

	@RequestMapping("/editQuotationDetails")
	public @ResponseBody DeadFreightProvisionResultBean editQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		DeadFreightProvisionResultBean quotationResultBean = new DeadFreightProvisionResultBean();

		try {
			quotationResultBean.setlQuotationBean(objProvisionService.editQuotationSummary(quotationNo));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			// throw new CustomException();
		}

		return quotationResultBean;

	}
	
	@RequestMapping("/deleteQuotation")
	public @ResponseBody boolean deleteQuotation(@RequestBody String quotationNo) throws CustomException {
		boolean delete = false;
		try {
			objProvisionService.deleteQuotation(quotationNo);
			delete = true;
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
	
//	@RequestMapping("/excessExport")
//	public @ResponseBody DeadFreightProvisionResultBean excessExport(@RequestBody DeadFreightProvisionBean objBean) throws Exception{
//		DeadFreightProvisionResultBean rBean = new DeadFreightProvisionResultBean();
//		try {
//			Random r = new Random();
//			String number = String.valueOf(r.nextInt()).substring(1, 3);
//			objProvisionService.excessExport(objBean, ConfigurationProps.exportFilesPath, number);
//			rBean.setFileName("Provision_Report.xlsx");
//			rBean.setSuccess(true);
//			
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
//		return rBean;
//	}
	
	@RequestMapping("/excessExport")
	public @ResponseBody DeadFreightProvisionResultBean excessExport(@RequestBody DeadFreightProvisionReportBean objBean) throws Exception{
		DeadFreightProvisionResultBean rBean = new DeadFreightProvisionResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			rBean.setMessage(objProvisionService.excessNewExport(objBean, ConfigurationProps.exportFilesPath, number));
			
			if(rBean.getMessage().equalsIgnoreCase("")) {
			rBean.setFilePath(ConfigurationProps.exportFilesPath);
			rBean.setFileName("Provision_Report" + number + ".xlsx");
			rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	@RequestMapping(value = "/approveJv", method = RequestMethod.POST)
	public @ResponseBody DeadFreightProvisionResultBean approveJvorDFquote(@RequestBody DeadFreightProvisionBean quotationBean) throws CustomException {
		DeadFreightProvisionResultBean quotationResultBean = new DeadFreightProvisionResultBean();
		try {

			quotationResultBean = (objProvisionService.approveJvorDFquote(quotationBean));
			if (quotationResultBean.isSuccess() == true) {
				quotationResultBean.setSuccess(true);
			} else {
				quotationResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			quotationResultBean.setMessage(e.getMessage());
			// throw new CustomException();

		}
		return quotationResultBean;
	}
	
	@RequestMapping("/getServicePortwithSeq")
	public @ResponseBody List getServicePortwithSeq(@RequestBody String voyage) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = objProvisionService.getServicePortwithSeq(voyage);

		} catch (Exception e) {
         e.printStackTrace();
		}

		return sPort;
	}
	
	@RequestMapping("/getPortList")
	public @ResponseBody List<CommonUtilityBean> getPortList() throws CustomException {
		List<CommonUtilityBean> lPortList = new ArrayList<>();
		try {
			lPortList = objProvisionService.getPortList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPortList;
	}
	
	@RequestMapping("/getportByService")
	public @ResponseBody List getportByService(@RequestParam ("service") String service) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = objProvisionService.getportByService(service);

		} catch (Exception e) {
         e.printStackTrace();
		}

		return sPort;
	}
	
	@RequestMapping(value = "/inActive", method = RequestMethod.POST)
	public @ResponseBody DeadFreightProvisionResultBean inActive(@RequestBody DeadFreightProvisionBean quotationBean) throws CustomException {
		DeadFreightProvisionResultBean quotationResultBean = new DeadFreightProvisionResultBean();

		try {
			quotationResultBean .setlQuotationInactiveQuotesBean (objProvisionService.inActive(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return quotationResultBean;

	}
	
	@RequestMapping("/getCustomerList")
	public @ResponseBody List getCustomerList() throws Exception {
		List sCust = new ArrayList();

		try {
			sCust = objProvisionService.getCustomerList();

		} catch (Exception e) {
         e.printStackTrace();
		}

		return sCust;
	}
	
	@RequestMapping("/getSector") 
	public @ResponseBody List getSector() throws Exception {
		List sSec = new ArrayList();

		try {
			sSec = objProvisionService.getSector();

		} catch (Exception e) {
         e.printStackTrace();
		}

		return sSec;
	}
	
	@RequestMapping("/getSupplierList")
	public @ResponseBody List getSupplierList() throws Exception {
		List sCust = new ArrayList();

		try {
			sCust = objProvisionService.getSupplierList();

		} catch (Exception e) {
         e.printStackTrace();
		}

		return sCust;
	}
	
	@RequestMapping("/getGenVoyInfo")
	public @ResponseBody DeadFreightProvisionResultBean getGenVoyInfo(@RequestBody DeadFreightProvisionBean quotationBean) throws CustomException {
		DeadFreightProvisionResultBean rBean = new DeadFreightProvisionResultBean();
		try {
			rBean.setInvoiceList(objProvisionService.getGenVoyInfo(quotationBean));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
}
