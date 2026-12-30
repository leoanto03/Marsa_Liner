package com.feedertech.finance.reports.receivable;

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

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.reports.finance.receivableAgewise.ReceivableAgewiseBean;

@RestController
@RequestMapping(value = "app/receivable")
public class SoaCustomerController {

	@Autowired
	private SoaCustomerService objSoaCustomerService;

	@Autowired
	private SoaAgentScope soaAgentScope;

	// Drives the read-only System User / Agent toggle and the Agent drop-down.
	// Identity comes from the authenticated principal, not from the request.
	@RequestMapping("/getSoaAgentContext")
	public java.util.Map<String, Object> getSoaAgentContext() {
		return soaAgentScope.getContext();
	}

	@Autowired
	private SoaAgentGroupService soaAgentGroupService;

	// Agent Group maintenance. Principal finance users only - an agent login can never change a group.
	// body: {action: ADD_GROUP|DELETE_GROUP|ADD_MEMBER|REMOVE_MEMBER, groupName, groupId, empId}
	@RequestMapping(value = "/updateSoaAgentGroup", method = RequestMethod.POST)
	public java.util.Map<String, Object> updateSoaAgentGroup(@RequestBody java.util.Map<String, String> body) {
		java.util.Map<String, Object> result = new java.util.HashMap<String, Object>();
		try {
			if (!soaAgentScope.isPrincipalUser()) {
				throw new IllegalArgumentException("Agent logins cannot change agent groups");
			}
			String action = body.get("action") == null ? "" : body.get("action");
			if ("ADD_GROUP".equals(action)) {
				soaAgentGroupService.createGroup(body.get("groupName"));
			} else if ("DELETE_GROUP".equals(action)) {
				soaAgentGroupService.deleteGroup(body.get("groupId"));
			} else if ("ADD_MEMBER".equals(action)) {
				soaAgentGroupService.addMember(body.get("groupId"), body.get("empId"));
			} else if ("REMOVE_MEMBER".equals(action)) {
				soaAgentGroupService.removeMember(body.get("groupId"), body.get("empId"));
			} else {
				throw new IllegalArgumentException("Unknown action");
			}
			result.put("success", true);
			result.put("agentGroups", soaAgentGroupService.getGroups());
		} catch (IllegalArgumentException e) {
			result.put("success", false);
			result.put("message", e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			result.put("success", false);
			result.put("message", "Could not save the agent group");
		}
		return result;
	}

	@RequestMapping("/soaCustomerList")
	public SoaCustomerResultBean getSoaCustomerList() throws Exception {
		SoaCustomerResultBean objSoaCustomerResultBean = new SoaCustomerResultBean();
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
	public @ResponseBody SoaCustomerResultBean getSOACustomerReport(@RequestBody SOACustomerBean objSOACustomerBean) {
		List<SOACustomerBean> lsoaCustomerList = new ArrayList<>();
		SoaCustomerResultBean objSoaCustomerResultBean = new SoaCustomerResultBean();
		try {
			try {
				String pol = objSOACustomerBean.getPol();

		        if (pol != null && !pol.isEmpty()) {

		            String[] polValues = pol.split("-");
		            if (polValues.length > 1) {
		            	objSOACustomerBean.setPol(polValues[1]); 
		            }
		        }
				lsoaCustomerList = soaAgentScope.run(objSOACustomerBean.getUserType(), objSOACustomerBean.getAgentGroup(), () -> objSoaCustomerService.getSOACustomerReport(objSOACustomerBean));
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
	public @ResponseBody boolean exportSOACustomerReport(@RequestBody SOACustomerBean objSOACustomerBean, HttpServletRequest request,
			HttpServletResponse response) {
		String pol = objSOACustomerBean.getPol();

        if (pol != null && !pol.isEmpty()) {

            String[] polValues = pol.split("-");
            if (polValues.length > 1) {
            	objSOACustomerBean.setPol(polValues[1]); 
            }
        }
		boolean isSuccess = false;
		try {
			isSuccess = soaAgentScope.run(objSOACustomerBean.getUserType(), objSOACustomerBean.getAgentGroup(), () -> objSoaCustomerService.exportSOACustomerReport(ConfigurationProps.exportFilesPath, objSOACustomerBean));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	//Export Consolidated Excel if company wise
	@RequestMapping(value = "/exportSOAconsolidatedReport", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOAconsolidatedReport(@RequestBody SOACustomerBean objSOACustomerBean, HttpServletRequest request,
			HttpServletResponse response) {
		boolean isSuccess = false;
		String pol = objSOACustomerBean.getPol();

        if (pol != null && !pol.isEmpty()) {

            String[] polValues = pol.split("-");
            if (polValues.length > 1) {
            	objSOACustomerBean.setPol(polValues[1]); 
            }
        }
		try {
			isSuccess = soaAgentScope.run(objSOACustomerBean.getUserType(), objSOACustomerBean.getAgentGroup(), () -> objSoaCustomerService.exportSOAconsolidatedReport(ConfigurationProps.exportFilesPath, objSOACustomerBean));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/exportCustomerAgeWiseExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportCustomerAgeWiseExcel(@RequestBody SOACustomerBean objSOACustomerBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = soaAgentScope.run(objSOACustomerBean.getUserType(), objSOACustomerBean.getAgentGroup(), () -> objSoaCustomerService.exportCustomerAgeWiseExcel(ConfigurationProps.exportFilesPath, objSOACustomerBean));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/exportSOAPayerGroupReport", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOAPayerGroupReport(@RequestBody SOACustomerBean objSOACustomerBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportSOAPayerGroupReport(ConfigurationProps.exportFilesPath, objSOACustomerBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	
	
	@RequestMapping(value = "/getSOACustomerDtlReport", method = RequestMethod.POST)
	public @ResponseBody SoaCustomerResultBean getSOACustomerDtlReport(@RequestBody SOACustomerBean objSOACustomerBean) {
		List<SOACustomerBean> lsoaCustomerDtlList = new ArrayList<>();
		SoaCustomerResultBean objSoaCustomerResultBean = new SoaCustomerResultBean();
		try {
			String pol = objSOACustomerBean.getPol();

	        if (pol != null && !pol.isEmpty()) {

	            String[] polValues = pol.split("-");
	            if (polValues.length > 1) {
	            	objSOACustomerBean.setPol(polValues[1]); 
	            }
	        }
			try {
				lsoaCustomerDtlList = soaAgentScope.run(objSOACustomerBean.getUserType(), objSOACustomerBean.getAgentGroup(), () -> objSoaCustomerService.getSOACustomerDtlReport(objSOACustomerBean));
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

	//Consolidated if company wise with invoice amount
	@RequestMapping(value = "/getSOAConsolidatedReport", method = RequestMethod.POST)
	public @ResponseBody SoaCustomerResultBean getSOAConsolidatedReport(@RequestBody SOACustomerBean objSOACustomerBean) {
		List<SOACustomerBean> lsoaCustomerDtlList = new ArrayList<>();
		SoaCustomerResultBean objSoaCustomerResultBean = new SoaCustomerResultBean();
		try {
			try {
				 String pol = objSOACustomerBean.getPol();

			        if (pol != null && !pol.isEmpty()) {

			            String[] polValues = pol.split("-");
			            if (polValues.length > 1) {
			            	objSOACustomerBean.setPol(polValues[1]); 
			            }
			        }
				lsoaCustomerDtlList = soaAgentScope.run(objSOACustomerBean.getUserType(), objSOACustomerBean.getAgentGroup(), () -> objSoaCustomerService.getSOAConsolidatedReport(objSOACustomerBean));
				objSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		}  catch (Exception e) {
			e.printStackTrace();
		}		

		return objSoaCustomerResultBean;
	}

	@RequestMapping(value = "/getSOAConsolidatedReportPaymentCentre", method = RequestMethod.POST)
	public @ResponseBody SoaCustomerResultBean getSOAConsolidatedReportPaymentCentre(@RequestBody SOACustomerBean objSOACustomerBean) {
		List<SOACustomerBean> lsoaCustomerDtlList = new ArrayList<>();
		SoaCustomerResultBean objSoaCustomerResultBean = new SoaCustomerResultBean();
		try {
			try {
				String pol = objSOACustomerBean.getPol();

		        if (pol != null && !pol.isEmpty()) {

		            String[] polValues = pol.split("-");
		            if (polValues.length > 1) {
		            	objSOACustomerBean.setPol(polValues[1]); 
		            }
		        }
				lsoaCustomerDtlList = soaAgentScope.run(objSOACustomerBean.getUserType(), objSOACustomerBean.getAgentGroup(), () -> objSoaCustomerService.getSOAConsolidatedReportPaymentCentre(objSOACustomerBean));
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
	public @ResponseBody SoaCustomerResultBean getSOAConsolidatedReportIws(@RequestBody SOACustomerBean objSOACustomerBean) {
		List<SOACustomerBean> lsoaCustomerDtlList = new ArrayList<>();
		SoaCustomerResultBean objSoaCustomerResultBean = new SoaCustomerResultBean();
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
	public @ResponseBody SoaCustomerResultBean getSOAConsolidatedReportPaymentCentreIws(@RequestBody SOACustomerBean objSOACustomerBean) {
		List<SOACustomerBean> lsoaCustomerDtlList = new ArrayList<>();
		SoaCustomerResultBean objSoaCustomerResultBean = new SoaCustomerResultBean();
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
	
	//Export Consolidated Excel if payment center
	@RequestMapping(value = "/exportSOAconsolidatedReportPaymentCentre", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOAconsolidatedReportPaymentCentre(@RequestBody SOACustomerBean objSOACustomerBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		
		String pol = objSOACustomerBean.getPol();

        if (pol != null && !pol.isEmpty()) {

            String[] polValues = pol.split("-");
            if (polValues.length > 1) {
            	objSOACustomerBean.setPol(polValues[1]); 
            }
        }
        
		try {
			isSuccess = soaAgentScope.run(objSOACustomerBean.getUserType(), objSOACustomerBean.getAgentGroup(), () -> objSoaCustomerService.exportSOAconsolidatedReportPaymentCentre(ConfigurationProps.exportFilesPath, objSOACustomerBean));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/bulkMail", method = RequestMethod.POST)
	public @ResponseBody SoaCustomerResultBean bulkMail(@RequestBody SOACustomerBean objSOACustomerBean,HttpServletRequest request, HttpServletResponse response) {
		SoaCustomerResultBean objSoaCustomerResultBean = new SoaCustomerResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.bulkMail(objSOACustomerBean,request,response);
			objSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}
	
	
	@RequestMapping(value = "/bulkMail2", method = RequestMethod.POST)
	public @ResponseBody SoaCustomerResultBean bulkMail2(@RequestBody SOACustomerBean objSOACustomerBean,HttpServletRequest request, HttpServletResponse response) {
		SoaCustomerResultBean objSoaCustomerResultBean = new SoaCustomerResultBean();
		boolean isSuccess = false;
		try {	
		
			String path =ConfigurationProps.exportFilesPath;
		//	path = path + invoice.getVoyageIdwithdir() + "/" + invoice.getPayerName().trim() + "/" + invoiceNo + ".xlsx";
			path += "/" + objSOACustomerBean.getPayerCode();

			isSuccess = objSoaCustomerService.exportSOAconsolidatedReport(path, objSOACustomerBean);
			if(isSuccess = true){
            isSuccess = objSoaCustomerService.bulkMail2(objSOACustomerBean,request,response);
			objSoaCustomerResultBean.setSuccess(isSuccess);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}

	@RequestMapping(value = "/sendSOA", method = RequestMethod.POST)
	public @ResponseBody SoaCustomerResultBean sendSOA(@RequestBody SOACustomerBean objSOACustomerBean,HttpServletRequest request, HttpServletResponse response) {
		SoaCustomerResultBean objSoaCustomerResultBean = new SoaCustomerResultBean();
		boolean isSuccess = false;
		String path="";
		try {
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objSOACustomerBean.getPayergroupcode()))) {
				path =ConfigurationProps.exportFilesPath  + "/" + objSOACustomerBean.getPayergroupcode();	
			}else {
				path =ConfigurationProps.exportFilesPath  + "/" + objSOACustomerBean.getPayerCode();
			}
            //isSuccess = objSoaCustomerService.exportSOACustomerReport(ConfigurationProps.exportFilesPath, objSOACustomerBean);
             isSuccess = objSoaCustomerService.exportSOAconsolidatedReport(path, objSOACustomerBean);
			if(isSuccess = true){
            isSuccess = objSoaCustomerService.sendSOA(objSOACustomerBean,request,response);
			objSoaCustomerResultBean.setSuccess(isSuccess);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}
	//Export Consolidated Excel if company wise
		@RequestMapping(value = "/exportreceivable", method = RequestMethod.POST)
		public @ResponseBody boolean exportreceivable(@RequestBody SOACustomerBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response) {

			boolean isSuccess = false;
			try {
				isSuccess = objSoaCustomerService.exportreceivableReport(ConfigurationProps.exportFilesPath, objSOACustomerBean);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return isSuccess;
		}

		
		//Export Consolidated Excel if company wise--- Adrian report ///////
				@RequestMapping(value = "/exportSOAconsolidatedReportAdrian", method = RequestMethod.POST)
				public @ResponseBody boolean exportSOAconsolidatedReportSOAdrian(@RequestBody SOACustomerBean objSOACustomerBean, HttpServletRequest request,
						HttpServletResponse response) {

					boolean isSuccess = false;
					try { 
						isSuccess = objSoaCustomerService.exportSOAconsolidatedReportAdrian(ConfigurationProps.exportFilesPath, objSOACustomerBean);
					} catch (Exception e) {
						e.printStackTrace();
					}
					return isSuccess;
				}
				
				@RequestMapping(value = "/exportCustomertrade1AgeWiseExcel", method = RequestMethod.POST)
				public @ResponseBody boolean exportCustomertrade1AgeWiseExcel(@RequestBody SOACustomerBean objSOACustomerBean, HttpServletRequest request,
						HttpServletResponse response) {

					boolean isSuccess = false;
					try {
						isSuccess = objSoaCustomerService.exportCustomertrade1AgeWiseExcel(ConfigurationProps.exportFilesPath, objSOACustomerBean);
					} catch (Exception e) {
						e.printStackTrace();
					}
					return isSuccess;
				}

				@Scheduled(cron = "0 20 13 * * *")
				public void refreshCostingAuto() throws Exception {
					System.out.println("Refresh SOA Schedular Running...");

				    SOACustomerBean objSOACustomerBean = new SOACustomerBean();
				    objSOACustomerBean.setCompanyCode("C0003");
				    objSOACustomerBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));

				    objSOACustomerBean.setFromDate("");
				    objSOACustomerBean.setIsCustomer("true");

					boolean isSuccess = false;
					isSuccess = objSoaCustomerService.exportSOAconsolidatedReport(ConfigurationProps.exportFilesPath,objSOACustomerBean);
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
				
				@RequestMapping(value = "/getCustomerOutstandingRpt", method = RequestMethod.POST)
				public @ResponseBody SoaCustomerResultBean getCustomerOutstandingRpt(@RequestBody SOACustomerBean objSOACustomerBean, HttpServletRequest request,
						HttpServletResponse response) {
					SoaCustomerResultBean objSoaCustomerResultBean = new SoaCustomerResultBean();
					ReceivableAgewiseBean objReceivableAgewiseBean = new ReceivableAgewiseBean();

					if (objSOACustomerBean.getToDate().trim() != "" && objSOACustomerBean.getToDate().trim() != null)
						objReceivableAgewiseBean.setToDate(objSOACustomerBean.getToDate());
					else
						objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));

					if (objSOACustomerBean.getFromDate().trim() != null && objSOACustomerBean.getFromDate().trim() != "")
						objReceivableAgewiseBean.setFromDate(objSOACustomerBean.getFromDate());
					else
						objReceivableAgewiseBean.setFromDate("");

					objReceivableAgewiseBean.setCompanyCode(objSOACustomerBean.getCompanyCode());
					objReceivableAgewiseBean.setCustomerCode(objSOACustomerBean.getCustomerCode());
					objReceivableAgewiseBean.setPayerCode(objSOACustomerBean.getPayerCode());
					objReceivableAgewiseBean.setCountryCode(objSOACustomerBean.getCountryCode());
					objReceivableAgewiseBean.setLimit(objSOACustomerBean.getLimit());
					if (objSOACustomerBean.getExpFlag() == null)
						objSOACustomerBean.setExpFlag("G");

					objReceivableAgewiseBean.setExpFlag(objSOACustomerBean.getExpFlag());
					
					try {
						objSoaCustomerResultBean.setlCustomerDtlReportList1(objSoaCustomerService.getCustomerOutstandingRpt( objReceivableAgewiseBean));
						objSoaCustomerResultBean.setSuccess(true);
					} catch (Exception e) {
						e.printStackTrace();
					}
					return objSoaCustomerResultBean;
				}
				
				@RequestMapping(value = "/exportCustomerOutstandingRpt", method = RequestMethod.POST)
				public @ResponseBody boolean exportCustomerOutstandingRpt(@RequestBody SOACustomerBean objSOACustomerBean, HttpServletRequest request,
						HttpServletResponse response) {

					boolean isSuccess = false;
					try {
						isSuccess = objSoaCustomerService.exportCustomerOutstandingRpt(ConfigurationProps.exportFilesPath, objSOACustomerBean);

					} catch (Exception e) {
						e.printStackTrace();
					}
					return isSuccess;
				}	
				

}
