package com.feedertech.salesmktg.deadFreightQuotation;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.quotation.QuotationService;

@Controller
@RequestMapping(value = "app/deadFreightQuotation")
public class DeadFreightQuotationController {
	// private final static Logger LOGGER =
	// LoggerFactory.getLogger(DeadFreightQuotationController.class);

	@Autowired
	DeadFreightQuotationService objQuotationService;

	@Autowired
	QuotationService QuotationService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Value("${export.files.absolutePath}")
	private String local;

	@Value("${export.files.serverPath}")
	private String server;

	@RequestMapping("/list")
	public @ResponseBody DeadFreightQuotationResultBean getQuotationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();
		System.out.println(new Date());
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getQuotationList(limit, offset));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0222", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		System.out.println(new Date());
		return quotationResultBean;
	}

	@RequestMapping("/mlomaster")
	public @ResponseBody CommonUtilityResultBean getMLO(@RequestParam String mlo) throws CustomException {
		// System.out.println(new Date());
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		String value = "getMlo";
		try {
			commonUtilityResultBean.setCommonUtilityBean(objQuotationService.getMLO(mlo));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		// System.out.println(new Date());
		return commonUtilityResultBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody CommonUtilityResultBean getVoyage(@RequestParam String voyage) throws CustomException {
		// System.out.println(new Date());
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		String value = "getMlo";
		try {
			commonUtilityResultBean.setCommonUtilityBean(objQuotationService.getVoyage(voyage));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		// System.out.println(new Date());
		return commonUtilityResultBean;
	}
	
	@RequestMapping(value = "/getSailDateWithPol")
	public @ResponseBody DeadFreightQuotationBean getSailDateWithPol(@RequestParam String pol , @RequestParam String voyage) throws Exception {
		DeadFreightQuotationBean Bean = new DeadFreightQuotationBean();
		try {
			
			Bean = objQuotationService.getSailDateWithPol(pol,voyage);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// System.out.println(new Date());
		return Bean;
	}

	@RequestMapping(value = "/getQuotation", method = RequestMethod.GET)
	public @ResponseBody DeadFreightQuotationResultBean getQuotation(@RequestParam String quotation) throws CustomException {
		System.out.println(quotation);
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getQuotation(quotation));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;

	}

	@RequestMapping(value = "/searchQuoation", method = RequestMethod.POST)
	public @ResponseBody DeadFreightQuotationResultBean searchQuoation(@RequestBody DeadFreightQuotationBean quotationBean) throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.searchQuoation(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping(value = "/pendingExcess", method = RequestMethod.POST)
	public @ResponseBody DeadFreightQuotationResultBean pendingExcess(@RequestBody DeadFreightQuotationBean quotationBean) throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();
		boolean isSuccess = false;
		try {
			quotationResultBean.setlQuotationPendingExcessBean(objQuotationService.pendingExcess(quotationBean));
			isSuccess=objQuotationService.excelExport(quotationResultBean,ConfigurationProps.exportFilesPath,"PendingExcessInvoice");
			quotationResultBean.setSuccess(isSuccess);
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping(value = "/excessBuild", method = RequestMethod.POST)
	public @ResponseBody DeadFreightQuotationResultBean excessBuild(@RequestBody DeadFreightQuotationBean quotationBean) throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();

		try {
			quotationResultBean.setlQuotationExcessBuildBean(objQuotationService.excessBuild(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping(value = "/inActive", method = RequestMethod.POST)
	public @ResponseBody DeadFreightQuotationResultBean inActive(@RequestBody DeadFreightQuotationBean quotationBean) throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();

		try {
			quotationResultBean .setlQuotationInactiveQuotesBean (objQuotationService.inActive(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping(value = "/currency", method = RequestMethod.GET)
	public @ResponseBody DeadFreightQuotationResultBean getCurrency() throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getCurrency());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping("/handsonData")
	public @ResponseBody DeadFreightQuotationResultBean getDropDownValue() throws CustomException {
		DeadFreightQuotationResultBean bQuotationResultBean = new DeadFreightQuotationResultBean();
		try {
			bQuotationResultBean.setLdata(objQuotationService.getDropDownValue());
			bQuotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bQuotationResultBean;
	}

	@RequestMapping("/payer")
	public @ResponseBody DeadFreightQuotationResultBean getPayer() throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();
		System.out.println(new Date());
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getPayer());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return quotationResultBean;
	}

	@RequestMapping("/getMloMaster")
	public @ResponseBody DeadFreightQuotationResultBean getMloMaster() throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();
		System.out.println(new Date());
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getMloMaster());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return quotationResultBean;
	}

	@RequestMapping("/getPort")
	public @ResponseBody DeadFreightQuotationResultBean getPort() throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();
		System.out.println(new Date());
		try {
			quotationResultBean.setlQuotationBean(objQuotationService.getPort());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return quotationResultBean;
	}

	@RequestMapping("/getServicePort")
	public @ResponseBody List getServicePort(@RequestBody String service) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = objQuotationService.getServicePort(service);

		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/getSurcharge")
	public @ResponseBody List getSurcharge() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = objQuotationService.getSurcharge();

		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/getContainer")
	public @ResponseBody List getContainer() throws CustomException {
		List scontainer = new ArrayList();

		try {
			scontainer = objQuotationService.getContainer();

		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return scontainer;
	}

	@RequestMapping(value = "/saveQuotation", method = RequestMethod.POST)
	public @ResponseBody DeadFreightQuotationResultBean saveQuotation(@RequestBody DeadFreightQuotationBean quotationBean) throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();
		try {
			quotationResultBean = (objQuotationService.saveQuotationHeader(quotationBean));
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error", e);
			quotationResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}
		return quotationResultBean;
	}

	@RequestMapping(value = "/updateQuotation", method = RequestMethod.POST)
	public @ResponseBody DeadFreightQuotationResultBean updateQuotation(@RequestParam boolean isUpdate, @RequestBody DeadFreightQuotationBean quotationBean) throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();
		try {

			quotationResultBean = (objQuotationService.updateQuotationHeader(isUpdate, quotationBean));
			if (quotationResultBean.isSuccess() == true) {
				quotationResultBean.setSuccess(true);
			}else {
				quotationResultBean.setSuccess(false);
			}
			
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			quotationResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}
		return quotationResultBean;
	}

	@RequestMapping("/editQuotationDetails")
	public @ResponseBody DeadFreightQuotationResultBean editQuotationDetails(@RequestBody String quotationNo) throws CustomException {

		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.editQuotationSummary(quotationNo));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}

	@RequestMapping("/getSurchargeDefault")
	public @ResponseBody List getSurchargeDefault() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = objQuotationService.getSurchargeDefault();
			System.out.println(lSurcharge.toString());

		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/getSurchargeNOTDefault")
	public @ResponseBody List getSurchargeNOTDefault() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = objQuotationService.getSurchargeNOTDefault();

		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/deleteQuotation")
	public @ResponseBody boolean deleteQuotation(@RequestBody String quotationNo) throws CustomException {
		boolean delete = false;
		try {
			objQuotationService.deleteQuotation(quotationNo);
			delete = true;
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}

	@RequestMapping("/slotOperator")
	public @ResponseBody DeadFreightQuotationResultBean slotOPerator() throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();

		try {
			quotationResultBean.setlQuotationBean(objQuotationService.slotOPerator());
			quotationResultBean.setCustomerList(objQuotationService.customerList());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;
	}

	@RequestMapping("/saveuploadfile")
	public @ResponseBody DeadFreightQuotationResultBean saveuploadfile(@RequestParam("file") MultipartFile file, @RequestParam("quotationNo") String contract,
			HttpServletRequest request) throws CustomException {
		DeadFreightQuotationResultBean resultBean = new DeadFreightQuotationResultBean();
		try {

			String quote = null;
			if (contract.contains(",")) {
				String[] quotearray = contract.split(",");
				quote = quotearray[0];
			} else {
				quote = contract;
			}

			Date currentDate = new Date();
			String date = currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds();

			String filepath = local + "/" + quote;

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			String fileName = local + "/" + quote + "/" + FileNameUtil.sanitize(file.getOriginalFilename());

			File convFile = new File(fileName);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();

			objQuotationService.insertFiles(contract, FileNameUtil.sanitize(file.getOriginalFilename()), filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@RequestMapping("/updateuploadfile")
	public @ResponseBody DeadFreightQuotationResultBean updateuploadfile(@RequestParam("file") MultipartFile[] file, @RequestParam("quotationNo") String quotationNo,
			@RequestParam("titlePath") List<String> filepaths, HttpServletRequest request) throws CustomException {
		DeadFreightQuotationResultBean resultBean = new DeadFreightQuotationResultBean();
		try {

			String quote = null;
			if (quotationNo.contains(",")) {
				String[] quotearray = quotationNo.split(",");
				quote = quotearray[0];
			} else {
				quote = quotationNo;
			}

			List<String> check = new ArrayList<>();

			Date currentDate = new Date();
			String date = currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds();

			String filepath = local + "/" + quote;

			for (MultipartFile jam : file) {
				String fileName = local + "/" + quote + "/" + jam.getOriginalFilename();

				File checkfile = new File(filepath);
				if (!checkfile.exists())
					checkfile.mkdir();

				File convFile = new File(fileName);

				FileOutputStream fos = new FileOutputStream(convFile);

				check.add(jam.getOriginalFilename());

				fos.write(jam.getBytes());
				fos.close();

			}

			objQuotationService.updateFiles(quotationNo, check, filepath, filepaths);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@RequestMapping("/uploaddelete")
	public @ResponseBody boolean updelete(@RequestBody String vehicle) throws Exception {
		boolean isDeleted = false;
		isDeleted = objQuotationService.uploaddelete(vehicle);
		return isDeleted;
	}

	@RequestMapping("/getpolhdr")
	public @ResponseBody DeadFreightQuotationResultBean getpolhdr() throws CustomException {
		DeadFreightQuotationResultBean polResultBean = new DeadFreightQuotationResultBean();
		List<SelectivityBean> polList = new ArrayList<>();
		try {
			polList = objQuotationService.getpolhdr();
			polResultBean.setPolList(polList);

		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return polResultBean;
	}

	@RequestMapping("/getpodhdr")
	public @ResponseBody DeadFreightQuotationResultBean getpodhdr() throws CustomException {
		DeadFreightQuotationResultBean podResultBean = new DeadFreightQuotationResultBean();
		List<SelectivityBean> podList = new ArrayList<>();
		try {
			podList = objQuotationService.getpodhdr();
			podResultBean.setPodList(podList);

		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return podResultBean;
	}

	@RequestMapping("/cust&supplier")
	public @ResponseBody DeadFreightQuotationResultBean custsupplier(@RequestParam("type") String type) throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();

		try {
			quotationResultBean.setCustomerList(objQuotationService.customersupplierList(type));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;
	}

	@RequestMapping("/getCustomerList")
	public @ResponseBody DeadFreightQuotationResultBean getCustomerList() throws CustomException {
		DeadFreightQuotationResultBean resultBean = null;
		try {
			resultBean = objQuotationService.getCustomerList();
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}

	@RequestMapping("/getPayerList")
	public @ResponseBody DeadFreightQuotationResultBean getVoyageList(@RequestParam("customer") String customer) throws CustomException {
		DeadFreightQuotationResultBean resultBean = null;

		try {
			resultBean = objQuotationService.getPayerList(customer);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
    
	
	@RequestMapping("/popupcontrolctrl")
	public @ResponseBody DeadFreightQuotationResultBean popupcontrolctrl(@RequestBody DeadFreightQuotationBean quotationBean) throws CustomException {
		DeadFreightQuotationResultBean dfquotationResultBean = new DeadFreightQuotationResultBean();		
		try {
			dfquotationResultBean =objQuotationService.popupcontrolctrl(quotationBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return dfquotationResultBean;
	}
	
	@RequestMapping(value = "/excelExport", method = RequestMethod.POST)
	public @ResponseBody DeadFreightQuotationResultBean excelExportList(@RequestBody DeadFreightQuotationBean quotationBean) throws CustomException {
		DeadFreightQuotationResultBean quotationResultBean = new DeadFreightQuotationResultBean();
		try {
			quotationResultBean = objQuotationService.excelExportList(quotationBean,ConfigurationProps.exportFilesPath,"DFQuoteExcelExport");
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationResultBean;

	}
	
	@RequestMapping("/getServicePortwithSeq")
	public @ResponseBody List getServicePortwithSeq(@RequestBody String voyage) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = objQuotationService.getServicePortwithSeq(voyage);

		} catch (Exception e) {
         e.printStackTrace();
		}

		return sPort;
	}
	
	@RequestMapping("/getVesselBasedOnSector")
	public @ResponseBody List<SelectivityBean> getVesselBasedOnSector(@RequestParam("sector") String sector) throws CustomException {
		List<SelectivityBean> vesselList = new ArrayList();

		try {
			vesselList = objQuotationService.getVesselBasedOnSector(sector);

		} catch (Exception e) {
         e.printStackTrace();
		}

		return vesselList;
	}
	
	@RequestMapping("/getSectorBasedOnVoyage")
	public @ResponseBody DeadFreightQuotationResultBean getSectorBasedOnVoyage(@RequestParam("voyage") String voyage) throws CustomException {
		String sector = "";
		DeadFreightQuotationResultBean rBean = new DeadFreightQuotationResultBean();

		try {
			rBean.setSector(objQuotationService.getSectorBasedOnVoyage(voyage));

		} catch (Exception e) {
         e.printStackTrace();
		}

		return rBean;
	}
	
	@RequestMapping("/getDFVoyageList")
	public @ResponseBody DeadFreightQuotationResultBean getDFVoyageList() throws CustomException {
		DeadFreightQuotationResultBean resultBean = null;
		try {
			resultBean = objQuotationService.getDFVoyageList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
}
