package com.feedertech.finance.reports.soaToBank;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "app/soaToBank")
public class SoaToBankController {

	@Autowired
	private SoaToBankService objSoaCustomerService;

	@RequestMapping("/soaCustomerList")
	public SoaToBankResultBean getSoaCustomerList() throws Exception {
		SoaToBankResultBean objSoaCustomerResultBean = new SoaToBankResultBean();
		objSoaCustomerResultBean.setSoaCustomerList(objSoaCustomerService.getSoaCustomerList());
		objSoaCustomerResultBean.setSuccess(true);
		return objSoaCustomerResultBean;
	}

	@RequestMapping("/getCompanyList")
	public List<SelectivityBean> getCompanyList() throws Exception {

		List<SelectivityBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = objSoaCustomerService.getCompanyList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lCompanyList;
	}

	@RequestMapping("/getPaymentCentreList")
	public List<SelectivityBean> getPaymentCentreList() throws Exception {

		List<SelectivityBean> lPaymentCentreList = new ArrayList<>();
		try {
			lPaymentCentreList = objSoaCustomerService.getPaymentCentreList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lPaymentCentreList;
	}

	@RequestMapping(value = "/getSOACustomerReport", method = RequestMethod.POST)
	public @ResponseBody SoaToBankResultBean getSOACustomerReport(@RequestBody SoaToBankBean objSOACustomerBean) {
		List<SoaToBankBean> lsoaCustomerList = new ArrayList<>();
		SoaToBankResultBean objSoaCustomerResultBean = new SoaToBankResultBean();
		try {
			try {
				lsoaCustomerList = objSoaCustomerService.getSOACustomerReport(objSOACustomerBean);
				objSoaCustomerResultBean.setlCustomerReportList(lsoaCustomerList);
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objSoaCustomerResultBean;
	}

	@RequestMapping(value = "/exportSOACustomerReport", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOACustomerReport(@RequestBody SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportSOACustomerReport(ConfigurationProps.exportFilesPath, objSOACustomerBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	// Export Consolidated Excel if company wise
	@RequestMapping(value = "/exportSOAconsolidatedReport", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOAconsolidatedReport(@RequestBody SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportSOAconsolidatedReport(ConfigurationProps.exportFilesPath, objSOACustomerBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@RequestMapping(value = "/getSOACustomerDtlReport", method = RequestMethod.POST)
	public @ResponseBody SoaToBankResultBean getSOACustomerDtlReport(@RequestBody SoaToBankBean objSOACustomerBean) {
		List<SoaToBankBean> lsoaCustomerDtlList = new ArrayList<>();
		SoaToBankResultBean objSoaCustomerResultBean = new SoaToBankResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.getSOACustomerDtlReport(objSOACustomerBean);
				objSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objSoaCustomerResultBean;
	}

	// Consolidated if company wise with invoice amount
	@RequestMapping(value = "/getSOAConsolidatedReport", method = RequestMethod.POST)
	public @ResponseBody SoaToBankResultBean getSOAConsolidatedReport(@RequestBody SoaToBankBean objSOACustomerBean) {
		List<SoaToBankBean> lsoaCustomerDtlList = new ArrayList<>();
		SoaToBankResultBean objSoaCustomerResultBean = new SoaToBankResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.getSOAConsolidatedReport(objSOACustomerBean);
				objSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objSoaCustomerResultBean;
	}

	@RequestMapping(value = "/getSOAConsolidatedReportPaymentCentre", method = RequestMethod.POST)
	public @ResponseBody SoaToBankResultBean getSOAConsolidatedReportPaymentCentre(@RequestBody SoaToBankBean objSOACustomerBean) {
		List<SoaToBankBean> lsoaCustomerDtlList = new ArrayList<>();
		SoaToBankResultBean objSoaCustomerResultBean = new SoaToBankResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.getSOAConsolidatedReportPaymentCentre(objSOACustomerBean);
				objSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objSoaCustomerResultBean;
	}

	@RequestMapping(value = "/getSOAConsolidatedReportIws", method = RequestMethod.POST)
	public @ResponseBody SoaToBankResultBean getSOAConsolidatedReportIws(@RequestBody SoaToBankBean objSOACustomerBean) {
		List<SoaToBankBean> lsoaCustomerDtlList = new ArrayList<>();
		SoaToBankResultBean objSoaCustomerResultBean = new SoaToBankResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.getSOAConsolidatedReportIws(objSOACustomerBean);
				objSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objSoaCustomerResultBean;
	}

	@RequestMapping(value = "/getSOAConsolidatedReportPaymentCentreIws", method = RequestMethod.POST)
	public @ResponseBody SoaToBankResultBean getSOAConsolidatedReportPaymentCentreIws(@RequestBody SoaToBankBean objSOACustomerBean) {
		List<SoaToBankBean> lsoaCustomerDtlList = new ArrayList<>();
		SoaToBankResultBean objSoaCustomerResultBean = new SoaToBankResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.getSOAConsolidatedReportPaymentCentreIws(objSOACustomerBean);
				objSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objSoaCustomerResultBean;
	}

	// Export Consolidated Excel if payment center
	@RequestMapping(value = "/exportSOAconsolidatedReportPaymentCentre", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOAconsolidatedReportPaymentCentre(@RequestBody SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportSOAconsolidatedReportPaymentCentre(ConfigurationProps.exportFilesPath, objSOACustomerBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@RequestMapping(value = "/bulkMail", method = RequestMethod.POST)
	public @ResponseBody SoaToBankResultBean bulkMail(@RequestBody SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		SoaToBankResultBean objSoaCustomerResultBean = new SoaToBankResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.bulkMail(objSOACustomerBean, request, response);
			objSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}

	@RequestMapping(value = "/bulkMail2", method = RequestMethod.POST)
	public @ResponseBody SoaToBankResultBean bulkMail2(@RequestBody SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		SoaToBankResultBean objSoaCustomerResultBean = new SoaToBankResultBean();
		boolean isSuccess = false;
		try {

			String path = ConfigurationProps.exportFilesPath + "/" + objSOACustomerBean.getPayerCode();
			// path = path + invoice.getVoyageIdwithdir() + "/" +
			// invoice.getPayerName().trim() + "/" + invoiceNo + ".xlsx";

			isSuccess = objSoaCustomerService.exportSOAconsolidatedReport(path, objSOACustomerBean);
			if (isSuccess = true) {
				isSuccess = objSoaCustomerService.bulkMail2(objSOACustomerBean, request, response);
				objSoaCustomerResultBean.setSuccess(isSuccess);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}

	@RequestMapping(value = "/sendSOA", method = RequestMethod.POST)
	public @ResponseBody SoaToBankResultBean sendSOA(@RequestBody SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		SoaToBankResultBean objSoaCustomerResultBean = new SoaToBankResultBean();
		boolean isSuccess = false;
		try {
			String path = ConfigurationProps.exportFilesPath + "/" + objSOACustomerBean.getPayerCode();
			// isSuccess =
			// objSoaCustomerService.exportSOACustomerReport(ConfigurationProps.exportFilesPath,
			// objSOACustomerBean);
			isSuccess = objSoaCustomerService.exportSOAconsolidatedReport(path, objSOACustomerBean);
			if (isSuccess = true) {
				isSuccess = objSoaCustomerService.sendSOA(objSOACustomerBean, request, response);
				objSoaCustomerResultBean.setSuccess(isSuccess);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}

	// Export Consolidated Excel if company wise
	@RequestMapping(value = "/exportreceivable", method = RequestMethod.POST)
	public @ResponseBody boolean exportreceivable(@RequestBody SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportreceivableReport(ConfigurationProps.exportFilesPath, objSOACustomerBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	// Export Consolidated Excel if company wise--- Adrian report ///////
	@RequestMapping(value = "/exportSOAconsolidatedReportAdrian", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOAconsolidatedReportSOAdrian(@RequestBody SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportSOAconsolidatedReportAdrian(ConfigurationProps.exportFilesPath, objSOACustomerBean,request);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}


	
	@RequestMapping(value = "/exportSOAconsolidatedReportAdrianChanges", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOAconsolidatedReportSOAdrianChanges(@RequestBody SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportSOAconsolidatedReportAdrianChanges(ConfigurationProps.exportFilesPath, objSOACustomerBean,request);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
 
	
	@RequestMapping("/bulkUpload")
	public @ResponseBody BasicResultBean bulkUpload(MultipartFile file) throws CustomException {
		BasicResultBean objBasicResultBean = new BasicResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS")  || fileName.endsWith("XLSX") ) {
					String sMessage = objSoaCustomerService.uploadFile(file);
					if(sMessage=="" || sMessage.isEmpty()){
						objBasicResultBean.setSuccess(true);
						objBasicResultBean.setMessage("Uploaded Sucessfully");
					}else{
						objBasicResultBean.setMessage(sMessage);
					}
					
				} else {
					objBasicResultBean.setSuccess(false);
					System.out.println("Not a valid file format");
				}

			} else {
				objBasicResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBasicResultBean;
	}

	
}
