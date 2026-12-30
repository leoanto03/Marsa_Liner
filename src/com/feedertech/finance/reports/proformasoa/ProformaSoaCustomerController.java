package com.feedertech.finance.reports.proformasoa;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

@RestController
@RequestMapping(value = "app/proformasoa")
public class ProformaSoaCustomerController {

	@Autowired
	private ProformaSoaCustomerService objSoaCustomerService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/soaCustomerList")
	public ProformaSoaCustomerResultBean getSoaCustomerList() throws Exception {
		ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
		objProformaSoaCustomerResultBean.setSoaCustomerList(objSoaCustomerService.getSoaCustomerList());
		objProformaSoaCustomerResultBean.setSuccess(true);
		return objProformaSoaCustomerResultBean;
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
 // FIRST VIEW//
	@RequestMapping(value = "/getSOACustomerReport", method = RequestMethod.POST)
	public @ResponseBody ProformaSoaCustomerResultBean getSOACustomerReport(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean) {
		List<ProformaSOACustomerBean> lsoaCustomerList = new ArrayList<>();
		ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
		try {
			try {
				lsoaCustomerList = objSoaCustomerService.getSOACustomerReport(objProformaSOACustomerBean);
				objProformaSoaCustomerResultBean.setlCustomerReportList(lsoaCustomerList);
				objProformaSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objProformaSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objProformaSoaCustomerResultBean;
	}
	
	//PROFORMA - FIRST VIEW//
	
	@RequestMapping(value = "/getSOACustomerReportProforma", method = RequestMethod.POST)
	public @ResponseBody ProformaSoaCustomerResultBean getSOACustomerReportProforma(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean) {
		List<ProformaSOACustomerBean> lsoaCustomerList = new ArrayList<>();
		ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
		try {
			try {
				lsoaCustomerList = objSoaCustomerService.getSOACustomerReportProforma(objProformaSOACustomerBean);
				objProformaSoaCustomerResultBean.setlCustomerReportList(lsoaCustomerList);
				objProformaSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objProformaSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3594", "", "View Report");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objProformaSoaCustomerResultBean;
	}

	@RequestMapping(value = "/exportSOACustomerReport", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOACustomerReport(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportSOACustomerReport(ConfigurationProps.exportFilesPath, objProformaSOACustomerBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	//Export Consolidated Excel if company wise
	@RequestMapping(value = "/exportSOAconsolidatedReport", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOAconsolidatedReport(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportSOAconsolidatedReport(ConfigurationProps.exportFilesPath, objProformaSOACustomerBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	
	@RequestMapping(value = "/getSOACustomerDtlReport", method = RequestMethod.POST)
	public @ResponseBody ProformaSoaCustomerResultBean getSOACustomerDtlReport(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean) {
		List<ProformaSOACustomerBean> lsoaCustomerDtlList = new ArrayList<>();
		ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.getSOACustomerDtlReport(objProformaSOACustomerBean);
				objProformaSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
				objProformaSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objProformaSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objProformaSoaCustomerResultBean;
	}

	//Consolidated if company wise with invoice amount
	@RequestMapping(value = "/getSOAConsolidatedReport", method = RequestMethod.POST)
	public @ResponseBody ProformaSoaCustomerResultBean getSOAConsolidatedReport(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean) {
		List<ProformaSOACustomerBean> lsoaCustomerDtlList = new ArrayList<>();
		ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.getSOAConsolidatedReport(objProformaSOACustomerBean);
				objProformaSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
				objProformaSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objProformaSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objProformaSoaCustomerResultBean;
	}
	
	
	// Proforma- View COnsolidated
		@RequestMapping(value = "/getSOAConsolidatedReportProforma", method = RequestMethod.POST)
		public @ResponseBody ProformaSoaCustomerResultBean getSOAConsolidatedReportProforma(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean) {
			List<ProformaSOACustomerBean> lsoaCustomerDtlList = new ArrayList<>();
			ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
			try {
				try {
					lsoaCustomerDtlList = objSoaCustomerService.getSOAConsolidatedReportProforma(objProformaSOACustomerBean);
					objProformaSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
					objProformaSoaCustomerResultBean.setSuccess(true);
				} catch (Exception e) {
					objProformaSoaCustomerResultBean.setSuccess(false);
					throw new CustomException();
				}

			} catch (Exception e) {
			}
			
			finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3594", "", "View Consolidated");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}

			return objProformaSoaCustomerResultBean;
		}

		// Proforma- View COnsolidated	- PAYMENT CENTER WISE
		@RequestMapping(value = "/getSOAConsolidatedReportPaymentCentreProforma", method = RequestMethod.POST)
		public @ResponseBody ProformaSoaCustomerResultBean getSOAConsolidatedReportPaymentCentreProforma(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean) {
			List<ProformaSOACustomerBean> lsoaCustomerDtlList = new ArrayList<>();
			ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
			try {
				try {
					lsoaCustomerDtlList = objSoaCustomerService.getSOAConsolidatedReportPaymentCentreProforma(objProformaSOACustomerBean);
					objProformaSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
					objProformaSoaCustomerResultBean.setSuccess(true);
				} catch (Exception e) {
					objProformaSoaCustomerResultBean.setSuccess(false);
					throw new CustomException();
				}

			} catch (Exception e) {
			}

			return objProformaSoaCustomerResultBean;
		}
	@RequestMapping(value = "/getSOAConsolidatedReportPaymentCentre", method = RequestMethod.POST)
	public @ResponseBody ProformaSoaCustomerResultBean getSOAConsolidatedReportPaymentCentre(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean) {
		List<ProformaSOACustomerBean> lsoaCustomerDtlList = new ArrayList<>();
		ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.getSOAConsolidatedReportPaymentCentre(objProformaSOACustomerBean);
				objProformaSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
				objProformaSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objProformaSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objProformaSoaCustomerResultBean;
	}
	
	
	
	

	@RequestMapping(value = "/getSOAConsolidatedReportIws", method = RequestMethod.POST)
	public @ResponseBody ProformaSoaCustomerResultBean getSOAConsolidatedReportIws(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean) {
		List<ProformaSOACustomerBean> lsoaCustomerDtlList = new ArrayList<>();
		ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.getSOAConsolidatedReportIws(objProformaSOACustomerBean);
				objProformaSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
				objProformaSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objProformaSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objProformaSoaCustomerResultBean;
	}

	@RequestMapping(value = "/getSOAConsolidatedReportPaymentCentreIws", method = RequestMethod.POST)
	public @ResponseBody ProformaSoaCustomerResultBean getSOAConsolidatedReportPaymentCentreIws(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean) {
		List<ProformaSOACustomerBean> lsoaCustomerDtlList = new ArrayList<>();
		ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.getSOAConsolidatedReportPaymentCentreIws(objProformaSOACustomerBean);
				objProformaSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
				objProformaSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objProformaSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objProformaSoaCustomerResultBean;
	}
	
	//Export Consolidated Excel if payment center
	@RequestMapping(value = "/exportSOAconsolidatedReportPaymentCentre", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOAconsolidatedReportPaymentCentre(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportSOAconsolidatedReportPaymentCentre(ConfigurationProps.exportFilesPath, objProformaSOACustomerBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3594", "", "Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return isSuccess;
	}
	
	@RequestMapping(value = "/bulkMail", method = RequestMethod.POST)
	public @ResponseBody ProformaSoaCustomerResultBean bulkMail(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean,HttpServletRequest request, HttpServletResponse response) {
		ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.bulkMail(objProformaSOACustomerBean,request,response);
			objProformaSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objProformaSoaCustomerResultBean;
	}
	
	
	@RequestMapping(value = "/bulkMail2", method = RequestMethod.POST)
	public @ResponseBody ProformaSoaCustomerResultBean bulkMail2(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean,HttpServletRequest request, HttpServletResponse response) {
		ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
		boolean isSuccess = false;
		try {	
		
			String path =ConfigurationProps.exportFilesPath;
		//	path = path + invoice.getVoyageIdwithdir() + "/" + invoice.getPayerName().trim() + "/" + invoiceNo + ".xlsx";
			path += "/" + objProformaSOACustomerBean.getPayerCode();

			isSuccess = objSoaCustomerService.exportSOAconsolidatedReport(path, objProformaSOACustomerBean);
			if(isSuccess = true){
            isSuccess = objSoaCustomerService.bulkMail2(objProformaSOACustomerBean,request,response);
			objProformaSoaCustomerResultBean.setSuccess(isSuccess);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objProformaSoaCustomerResultBean;
	}

	@RequestMapping(value = "/sendSOA", method = RequestMethod.POST)
	public @ResponseBody ProformaSoaCustomerResultBean sendSOA(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean,HttpServletRequest request, HttpServletResponse response) {
		ProformaSoaCustomerResultBean objProformaSoaCustomerResultBean = new ProformaSoaCustomerResultBean();
		boolean isSuccess = false;
		try {
			String path =ConfigurationProps.exportFilesPath  + "/" + objProformaSOACustomerBean.getPayerCode();
            //isSuccess = objSoaCustomerService.exportSOACustomerReport(ConfigurationProps.exportFilesPath, objProformaSOACustomerBean);
             isSuccess = objSoaCustomerService.exportSOAconsolidatedReport(path, objProformaSOACustomerBean);
			if(isSuccess = true){
            isSuccess = objSoaCustomerService.sendSOA(objProformaSOACustomerBean,request,response);
			objProformaSoaCustomerResultBean.setSuccess(isSuccess);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objProformaSoaCustomerResultBean;
	}
	//Export Consolidated Excel if company wise
		@RequestMapping(value = "/exportreceivable", method = RequestMethod.POST)
		public @ResponseBody boolean exportreceivable(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean, HttpServletRequest request,HttpServletResponse response) {

			boolean isSuccess = false;
			try {
				isSuccess = objSoaCustomerService.exportreceivableReport(ConfigurationProps.exportFilesPath, objProformaSOACustomerBean);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return isSuccess;
		}

		
		//Export Consolidated Excel if company wise--- Adrian report ///////
				@RequestMapping(value = "/exportSOAconsolidatedReportAdrian", method = RequestMethod.POST)
				public @ResponseBody boolean exportSOAconsolidatedReportSOAdrian(@RequestBody ProformaSOACustomerBean objProformaSOACustomerBean, HttpServletRequest request,
						HttpServletResponse response) {

					boolean isSuccess = false;
					try {
						isSuccess = objSoaCustomerService.exportSOAconsolidatedReportAdrian(ConfigurationProps.exportFilesPath, objProformaSOACustomerBean);
					} catch (Exception e) {
						e.printStackTrace();
					}
					return isSuccess;
				}

				@Scheduled(cron = "0 20 13 * * *")
				public void refreshCostingAuto() throws Exception {
					System.out.println("Refresh SOA Schedular Running...");

				    ProformaSOACustomerBean objProformaSOACustomerBean = new ProformaSOACustomerBean();
				    objProformaSOACustomerBean.setCompanyCode("C0003");
				    objProformaSOACustomerBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));

				    objProformaSOACustomerBean.setFromDate("");
				    objProformaSOACustomerBean.setIsCustomer("true");

					boolean isSuccess = false;
					isSuccess = objSoaCustomerService.exportSOAconsolidatedReport(ConfigurationProps.exportFilesPath,objProformaSOACustomerBean);
					String path = ConfigurationProps.exportFilesPath+"/SOACustomer.xls";
					System.out.println(path);
					Email email = new Email();
					email.setFromEmailAddress("support@paragondynamics.in");
					email.setCcEmailAddress(null);
					email.setBccEmailAddress(null);
					String toMail = null;
					toMail = "support@paragondynamics.in";
					toMail = toMail + "," + " ";
					String[] toMail1 = toMail.split(",");
					email.setToEmailAddress(toMail1);
					MailUtility.sendMail(email,path);
					
				}

}
