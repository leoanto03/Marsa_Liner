package com.feedertech.reports.finance.generalLedger;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserMasterBean;
import com.feedertech.reports.finance.trialbalance.TrialBalanceBean;

@RestController
@RequestMapping(value = "app/generalLedger")
public class GeneralLedgerController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(GeneralLedgerController.class);

	@Autowired
	GeneralLedgerService objGeneralLedgerService;

	@RequestMapping(value = "/getGeneralLedgerReport", method = RequestMethod.POST,consumes = "application/json",
	        produces = "application/json")
	public @ResponseBody GeneralLedgerResultBean getGeneralLedgerReport(@RequestBody GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		GeneralLedgerBean closeOpen = null;
		GeneralLedgerResultBean objGeneralLedgerResultBean = new GeneralLedgerResultBean();
		GeneralLedgerBean objGeneralLedgerOPBean = new GeneralLedgerBean();

		try {
			try {
				lGeneralLedgerList = objGeneralLedgerService.getGeneralLedgerReport(objGeneralLedgerBean);
			//	objGeneralLedgerOPBean=objGeneralLedgerService.getOpeningBalance(objGeneralLedgerBean);
				//lGeneralLedgerList.add(objGeneralLedgerOPBean);
		       closeOpen = objGeneralLedgerService.getOpeningBalance(objGeneralLedgerBean);
				objGeneralLedgerResultBean.setlGeneralLedgerList(lGeneralLedgerList);
				objGeneralLedgerResultBean.setAmt(closeOpen);
				
			objGeneralLedgerResultBean.setSuccess(true);
			} catch (Exception e) {
				objGeneralLedgerResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objGeneralLedgerResultBean;
	}

	@RequestMapping(value = "/getGeneralLedgerReportCurrBased", method = RequestMethod.POST,consumes = "application/json",
	        produces = "application/json")
	public @ResponseBody GeneralLedgerResultBean getGeneralLedgerReportCurrBased(@RequestBody GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		GeneralLedgerBean closeOpen = null;
		GeneralLedgerResultBean objGeneralLedgerResultBean = new GeneralLedgerResultBean();
		GeneralLedgerBean objGeneralLedgerOPBean = new GeneralLedgerBean();

		try {
			try {
				lGeneralLedgerList = objGeneralLedgerService.getGeneralLedgerReportCurrBased(objGeneralLedgerBean);
			//	objGeneralLedgerOPBean=objGeneralLedgerService.getOpeningBalance(objGeneralLedgerBean);
				//lGeneralLedgerList.add(objGeneralLedgerOPBean);
		       closeOpen = objGeneralLedgerService.getOpeningBalance(objGeneralLedgerBean);
				objGeneralLedgerResultBean.setlGeneralLedgerList(lGeneralLedgerList);
				objGeneralLedgerResultBean.setAmt(closeOpen);
				
			objGeneralLedgerResultBean.setSuccess(true);
			} catch (Exception e) {
				objGeneralLedgerResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objGeneralLedgerResultBean;
	}
	
	@RequestMapping(value = "/getGroupHeadList")
	public @ResponseBody List<SelectivityBean> getSubGroupList() throws CustomException {
		List<SelectivityBean> lGroupList = new ArrayList<>();

		try {
			lGroupList = objGeneralLedgerService.getGroupHeadList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lGroupList;
	}
	
	
	@RequestMapping(value = "/getsubLedgerReport", method = RequestMethod.POST)
	public @ResponseBody GeneralLedgerResultBean getsubLedgerReport(@RequestBody GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		List<TrialBalanceBean> lTrialBalanceAHLevelList = new ArrayList<>();

		GeneralLedgerResultBean objGeneralLedgerResultBean = new GeneralLedgerResultBean();
		try {
			try {
				lGeneralLedgerList = objGeneralLedgerService.getSubLedgerReport_only(objGeneralLedgerBean);
				
//				lTrialBalanceAHLevelList = trialBalanceService.getTrialBalanceAHLevel(objGeneralLedgerBean);

				objGeneralLedgerResultBean.setlGeneralLedgerList(lGeneralLedgerList);
				objGeneralLedgerResultBean.setSuccess(true);
//				lTrialBalanceAHLevelList = trialBalanceService.getTrialBalanceAHLevel(objGeneralLedgerBean);
//				objTrialBalanceResultBean.setlTrialBalanceAHLevelList(lTrialBalanceAHLevelList);
			} catch (Exception e) {
				objGeneralLedgerResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objGeneralLedgerResultBean;
	}

	
	
	@RequestMapping(value = "/getGeneralLedgerAHLevel", method = RequestMethod.POST)
	public @ResponseBody GeneralLedgerResultBean getGeneralLedgerAHLevel(@RequestBody GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerAHList = new ArrayList<>();
		GeneralLedgerResultBean objGeneralLedgerResultBean = new GeneralLedgerResultBean();
		try {
			try {
				lGeneralLedgerAHList = objGeneralLedgerService.getGeneralLedgerAHLevel(objGeneralLedgerBean);
				objGeneralLedgerResultBean.setlGeneralLedgerAHList(lGeneralLedgerAHList);
				objGeneralLedgerResultBean.setSuccess(true);
			} catch (Exception e) {
				objGeneralLedgerResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objGeneralLedgerResultBean;
	}
	
	@RequestMapping(value = "/getGeneralLedgerAHLevelCurrBased", method = RequestMethod.POST)
	public @ResponseBody GeneralLedgerResultBean getGeneralLedgerAHLevelCurrBased(@RequestBody GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerAHList = new ArrayList<>();
		GeneralLedgerResultBean objGeneralLedgerResultBean = new GeneralLedgerResultBean();
		try {
			try {
				lGeneralLedgerAHList = objGeneralLedgerService.getGeneralLedgerAHLevelCurrBased(objGeneralLedgerBean);
				objGeneralLedgerResultBean.setlGeneralLedgerAHList(lGeneralLedgerAHList);
				objGeneralLedgerResultBean.setSuccess(true);
			} catch (Exception e) {
				objGeneralLedgerResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objGeneralLedgerResultBean;
	}

	@RequestMapping(value = "/getGLTransactionLevel", method = RequestMethod.POST)
	public @ResponseBody GeneralLedgerResultBean getGLTransactionLevel(@RequestBody GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerTransactionList = new ArrayList<>();
		GeneralLedgerResultBean objGeneralLedgerResultBean = new GeneralLedgerResultBean();
		try {
			try {
				lGeneralLedgerTransactionList = objGeneralLedgerService.getGLTransactionLevel(objGeneralLedgerBean);
				objGeneralLedgerResultBean.setlGeneralLedgerTransactionList(lGeneralLedgerTransactionList);
				objGeneralLedgerResultBean.setSuccess(true);
			} catch (Exception e) {
				objGeneralLedgerResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objGeneralLedgerResultBean;
	}
	
	@RequestMapping(value = "/getGLTransactionLevelCurrBased", method = RequestMethod.POST)
	public @ResponseBody GeneralLedgerResultBean getGLTransactionLevelCurrBased(@RequestBody GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerTransactionList = new ArrayList<>();
		GeneralLedgerResultBean objGeneralLedgerResultBean = new GeneralLedgerResultBean();
		try {
			try {
				lGeneralLedgerTransactionList = objGeneralLedgerService.getGLTransactionLevelCurrBased(objGeneralLedgerBean);
				objGeneralLedgerResultBean.setlGeneralLedgerTransactionList(lGeneralLedgerTransactionList);
				objGeneralLedgerResultBean.setSuccess(true);
			} catch (Exception e) {
				objGeneralLedgerResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objGeneralLedgerResultBean;
	}

	//account head
	@RequestMapping(value = "/exportGeneralLedgerExcel", method = RequestMethod.POST)
	public @ResponseBody String exportGeneralLedgerExcel(@RequestBody GeneralLedgerBean objGeneralLedgerBean, HttpServletRequest request,
			HttpServletResponse response) {

		String exportedFilename = "";
		try {

			exportedFilename = objGeneralLedgerService.exportGeneralLedgerExcel(ConfigurationProps.exportFilesPath, objGeneralLedgerBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return "\"" + exportedFilename + "\"";
	}
	
	@RequestMapping(value = "/exportGeneralLedgerExcelCurrBased", method = RequestMethod.POST)
	public @ResponseBody String exportGeneralLedgerExcelCurrBased(@RequestBody GeneralLedgerBean objGeneralLedgerBean, HttpServletRequest request,
			HttpServletResponse response) {

		String exportedFilename = "";
		try {

			exportedFilename = objGeneralLedgerService.exportGeneralLedgerExcelCurrBased(ConfigurationProps.exportFilesPath, objGeneralLedgerBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return "\"" + exportedFilename + "\"";
	}
	//export excel
	@RequestMapping(value = "/exportGeneralLedgerExcelOP", method = RequestMethod.POST)
	public @ResponseBody GeneralLedgerResultBean exportGeneralLedgerExcelOP(@RequestBody GeneralLedgerBean objGeneralLedgerBean, HttpServletRequest request,
			HttpServletResponse response) {
		GeneralLedgerResultBean bean=new GeneralLedgerResultBean();
		boolean isSuccess = false;
		try {

			bean = objGeneralLedgerService.exportGeneralLedgerExcelOP(ConfigurationProps.exportFilesPath, objGeneralLedgerBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return bean;
	}
	
	@RequestMapping(value = "/exportGeneralLedgerExcelOPCurrBased", method = RequestMethod.POST)
	public @ResponseBody GeneralLedgerResultBean exportGeneralLedgerExcelOPCurrBased(@RequestBody GeneralLedgerBean objGeneralLedgerBean, HttpServletRequest request,
			HttpServletResponse response) {
		GeneralLedgerResultBean bean=new GeneralLedgerResultBean();
		boolean isSuccess = false;
		try {

			bean = objGeneralLedgerService.exportGeneralLedgerExcelOPCurrBased(ConfigurationProps.exportFilesPath, objGeneralLedgerBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return bean;
	}
	
	//export excel
		@RequestMapping(value = "/exportGeneralLedgerExcelRP", method = RequestMethod.POST)
		public @ResponseBody boolean exportGeneralLedgerExcelRP(@RequestBody GeneralLedgerBean objGeneralLedgerBean, HttpServletRequest request,
				HttpServletResponse response) {

			boolean isSuccess = false;
			try {

				isSuccess = objGeneralLedgerService.exportGeneralLedgerExcelRP(ConfigurationProps.exportFilesPath, objGeneralLedgerBean);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return isSuccess;
		}
	
	
	//export excel
		@RequestMapping(value = "/exportGeneralLedgerExcelOPSubLedger", method = RequestMethod.POST)
		public @ResponseBody boolean exportGeneralLedgerExcelOPSubLedger(@RequestBody GeneralLedgerBean objGeneralLedgerBean, HttpServletRequest request,
				HttpServletResponse response) {

			boolean isSuccess = false;
			try {

				isSuccess = objGeneralLedgerService.exportGeneralLedgerExcelOPSubLedger(ConfigurationProps.exportFilesPath, objGeneralLedgerBean);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
			}
			return isSuccess;
		}
	
	@RequestMapping(value = "/exportTransactionLevelExcel", method = RequestMethod.POST)
	public @ResponseBody String exportTransactionLevelExcel(@RequestBody GeneralLedgerBean objGeneralLedgerBean, HttpServletRequest request,
			HttpServletResponse response) {

		String exportedFileName = "";
		
		boolean isSuccess = false;
		try {

			exportedFileName = objGeneralLedgerService.exportTransactionLevelExcel(ConfigurationProps.exportFilesPath, objGeneralLedgerBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return "\"" + exportedFileName + "\"";
	}
	
	
	@RequestMapping(value = "/exportSubLedgerExcel", method = RequestMethod.POST)
	public @ResponseBody GeneralLedgerResultBean exportSubLedgerExcel(@RequestBody GeneralLedgerBean objGeneralLedgerBean, HttpServletRequest request,
			HttpServletResponse response) {
		GeneralLedgerResultBean objGeneralLedger=new GeneralLedgerResultBean();
		try {
			objGeneralLedger = objGeneralLedgerService.exportSubLedgerExcel(ConfigurationProps.exportFilesPath, objGeneralLedgerBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objGeneralLedger;
	}
	
	
	
	@RequestMapping(value = "/printGLReport")
	public @ResponseBody ModelAndView printLedgerReport(@RequestBody GeneralLedgerBean objStaffLedgerBean) {
		ModelAndView obj = null;
		obj = new ModelAndView("reports/finance/print/printGL");
		List<GeneralLedgerBean> lStaffLedgerList = new ArrayList<>();
		GeneralLedgerResultBean objStaffLedgerResultBean = new GeneralLedgerResultBean();
		GeneralLedgerBean closeOpen = null;
		try {
			

			objStaffLedgerResultBean = objGeneralLedgerService.getLedgerReportPrint(objStaffLedgerBean);
			closeOpen = objGeneralLedgerService.getOpeningBalanceValue(objStaffLedgerBean);
		//	objStaffLedgerResultBean.setlGeneralLedgerList(lStaffLedgerList);
			objStaffLedgerResultBean.setAmt(closeOpen);
			obj.addObject("staffLedgerList", objStaffLedgerResultBean.getObjLedger());
		//	obj.addObject("opbal", objStaffLedgerResultBean.getlGeneralLedgerList());


		} catch (Exception e) {
			objStaffLedgerResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
		}

		return obj;
	}
	
	
	@RequestMapping(value = "/auditReportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean auditReportExcel(@RequestBody GeneralLedgerBean objGeneralLedgerBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {

			isSuccess = objGeneralLedgerService.auditReportExcel(ConfigurationProps.exportFilesPath, objGeneralLedgerBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	
	@RequestMapping("/getCompanyList")
	public @ResponseBody List<UserMasterBean> getCompanyList() throws CustomException {
		List<UserMasterBean> lCompanyList = new ArrayList<>();

		try {
			lCompanyList = objGeneralLedgerService.getCompanyList();
			System.out.println(lCompanyList);
		} catch (Exception e) {
			throw new CustomException();
		}

		return lCompanyList;
	}
	
	
		// GL ledger seq based excel start //
				@RequestMapping(value = "/generateLedgerSeqExcel", method = RequestMethod.POST)
				public @ResponseBody String ledgerSeqExcel(@RequestBody GeneralLedgerBean objGeneralLedgerBean, HttpServletRequest request,
						HttpServletResponse response) throws CustomException {
					String exportedFileName = "";
					try {
						exportedFileName=objGeneralLedgerService.ledgerSeqExcel(ConfigurationProps.exportFilesPath, objGeneralLedgerBean);
						} catch (Exception e) {
						e.printStackTrace();
						}
					return "\"" +  exportedFileName + "\"";
				}
				
				// GL ledger seq based excel end //
				
           @RequestMapping("/getactivitytype")
          public @ResponseBody List<SelectivityBean> getActivitytype() throws CustomException {
             List<SelectivityBean> lActivityList = new ArrayList<>();
					try {
						lActivityList = objGeneralLedgerService.getActivitytype();
					} catch (Exception e) {
						//LOGGER.error("Error", e);
						throw new CustomException();
					}

					return lActivityList;
				}
           
           @RequestMapping("/getVoyageList")
       	public @ResponseBody List<SelectivityBean> getVoyageList(@RequestParam("activityCode") String activityCode) throws CustomException {
       		List<SelectivityBean> voyageLst = new ArrayList<>();
       		try {
       			voyageLst = objGeneralLedgerService.getVoyageList(activityCode);
       		} catch (Exception e) {
       			//LOGGER.error("Error", e);
       			throw new CustomException();
       		}

       		return voyageLst;
       	}
           
           @RequestMapping("/getVesselList")
          	public @ResponseBody List<SelectivityBean> getVesselList(@RequestParam("activityCode") String activityCode) throws CustomException {
          		List<SelectivityBean> vesselLst = new ArrayList<>();
          		try {
          			vesselLst = objGeneralLedgerService.getVesselList(activityCode);
          		} catch (Exception e) {
          			//LOGGER.error("Error", e);
          			throw new CustomException();
          		}

          		return vesselLst;
          	}
           
           @RequestMapping("/getSectorList")
         	public @ResponseBody List<SelectivityBean> getSectorList(@RequestParam("activityCode") String activityCode) throws CustomException {
         		List<SelectivityBean> sectorLst = new ArrayList<>();
         		try {
         			sectorLst = objGeneralLedgerService.getSectorList(activityCode);
         		} catch (Exception e) {
         			//LOGGER.error("Error", e);
         			throw new CustomException();
         		}

         		return sectorLst;
         	}
}
