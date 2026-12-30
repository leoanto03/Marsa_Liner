package com.feedertech.reports.finance.trialbalance;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/trialBalance")
public class TrialBalanceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TrialBalanceController.class);

	@Autowired
	private TrialBalanceService trialBalanceService;

	@RequestMapping(value = "/getCompanyList")
	public @ResponseBody List<SelectivityBean> getCompanyList() throws CustomException {
		List<SelectivityBean> lcompanyList = new ArrayList<SelectivityBean>();

		try {
			lcompanyList = trialBalanceService.getCompanyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lcompanyList;
	}
	
	@RequestMapping(value = "/getApplicationList")
	public @ResponseBody List<SelectivityBean> getApplicationList() throws CustomException {
		List<SelectivityBean> lcompanyList = new ArrayList<>();

		try {
			lcompanyList = trialBalanceService.getApplicationList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lcompanyList;
	}
	
	@RequestMapping(value = "/getApplicationCompanyList") 
	public @ResponseBody List<SelectivityBean> getApplicationCompanyList(@RequestParam("applicationcompany") String application)   {
		List<SelectivityBean> lcompanyList = new ArrayList<>();

		try {
			lcompanyList = trialBalanceService.getApplicationCompanyList(application);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lcompanyList;
	}
	
	@RequestMapping(value = "/getApplicationCompanyListALL") 
	public @ResponseBody List<SelectivityBean> getApplicationCompanyListALL()   {
		List<SelectivityBean> lcompanyList = new ArrayList<>();

		try {
			lcompanyList = trialBalanceService.getApplicationCompanyListALL();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lcompanyList;
	}
	
	@RequestMapping(value = "/getAccountHeadList")
	public @ResponseBody List<SelectivityBean> getAccountHeadList() throws CustomException {
		List<SelectivityBean> laccountHeadList = new ArrayList<>();

		try {
			laccountHeadList = trialBalanceService.getAccountHeadList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return laccountHeadList;
	}

	@RequestMapping(value = "/getSubGroupList")
	public @ResponseBody List<SelectivityBean> getSubGroupList() throws CustomException {
		List<SelectivityBean> lSubGroupList = new ArrayList<SelectivityBean>();

		try {
			lSubGroupList = trialBalanceService.getSubGroupList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubGroupList;
	}

	@RequestMapping(value = "/getTrialBalanceReport", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceReport(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceSGLevelList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceSGLevelList = trialBalanceService.getTrialBalanceSGList(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceSGLevelList(lTrialBalanceSGLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	/**
	 * Detailed (group head wise) statement expanded down to account head, already
	 * carrying its section, sub group, sub total, section total and grand total rows.
	 */
	@RequestMapping(value = "/getTrialBalanceReportDetailed", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceReportDetailed(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceConciseList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceConciseList = trialBalanceService.getTrialBalanceDetailedList(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceConciseList(lTrialBalanceConciseList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	/**
	 * Concise (group head wise) statement, already carrying its section,
	 * section total and grand total rows.
	 */
	@RequestMapping(value = "/getTrialBalanceReportConcise", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceReportConcise(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceConciseList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceConciseList = trialBalanceService.getTrialBalanceConciseList(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceConciseList(lTrialBalanceConciseList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}
	
	@RequestMapping(value = "/getTrialBalanceReportPayerWise", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceReportPayerWise(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHLevelList = new ArrayList<>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceAHLevelList = trialBalanceService.getTrialBalanceReportPayerWise(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceAHLevelList(lTrialBalanceAHLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	@RequestMapping(value = "/getTrialBalanceReportRPSplitup", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceReportRPSplitup(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceSGLevelList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceSGLevelList = trialBalanceService.getTrialBalanceSGListRPSplitup(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceSGLevelList(lTrialBalanceSGLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	@RequestMapping(value = "/getTrialBalanceAHLevel", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceAHLevel(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHLevelList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceAHLevelList = trialBalanceService.getTrialBalanceAHLevel(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceAHLevelList(lTrialBalanceAHLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	
	@RequestMapping(value = "/getTrialBalanceAHLevelView2", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceAHLevelView2(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHLevelList = new ArrayList<>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceAHLevelList = trialBalanceService.getTrialBalanceAHLevelView2(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceAHLevelListView2(lTrialBalanceAHLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	
	@RequestMapping(value = "/getTrialBalanceAHLevelRPonly", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceAHLevelRPonly(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHLevelList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceAHLevelList = trialBalanceService.getTrialBalanceAHLevelRPonly(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceAHLevelList(lTrialBalanceAHLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	@RequestMapping(value = "/getTrialBalanceAHLevelExcludeRp", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceAHLevelExcludeRp(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHLevelList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceAHLevelList = trialBalanceService.getTrialBalanceAHLevelExcludeRp(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceAHLevelList(lTrialBalanceAHLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	@RequestMapping(value = "/getTrialBalanceSALevel", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceSALevel(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceTransactionLevelList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceTransactionLevelList = trialBalanceService.getTrialBalanceSALevel(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceTransactionLevelList(lTrialBalanceTransactionLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}
	
	@RequestMapping(value = "/getTrialBalanceSALevelView2", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceSALevelView2(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceTransactionLevelList = new ArrayList<>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceTransactionLevelList = trialBalanceService.getTrialBalanceSALevelView2(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceTransactionLevelList(lTrialBalanceTransactionLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	@RequestMapping(value = "/getTrialBalanceSALevelRPonly", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceSALevelRPonly(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceTransactionLevelList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceTransactionLevelList = trialBalanceService.getTrialBalanceSALevelRPonly(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceTransactionLevelList(lTrialBalanceTransactionLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	@RequestMapping(value = "/getTrialBalanceSALevelExcludeRP", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceSALevelExcludeRP(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceTransactionLevelList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceTransactionLevelList = trialBalanceService.getTrialBalanceSALevelExcludeRP(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceTransactionLevelList(lTrialBalanceTransactionLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);  
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	@RequestMapping(value = "/getTrialBalanceReportAed", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceReportAed(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceSGLevelList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceSGLevelList = trialBalanceService.getTrialBalanceSGListAed(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceSGLevelList(lTrialBalanceSGLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	@RequestMapping(value = "/getTrialBalanceAHLevelAed", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceAHLevelAed(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHLevelList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceAHLevelList = trialBalanceService.getTrialBalanceAHLevelAed(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceAHLevelList(lTrialBalanceAHLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	@RequestMapping(value = "/getTrialBalanceSALevelAed", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceResultBean getTrialBalanceSALevelAed(@RequestBody TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceTransactionLevelList = new ArrayList<TrialBalanceBean>();
		TrialBalanceResultBean objTrialBalanceResultBean = new TrialBalanceResultBean();
		try {
			try {
				lTrialBalanceTransactionLevelList = trialBalanceService.getTrialBalanceSALevelAed(trialBalanceBean);
				objTrialBalanceResultBean.setlTrialBalanceTransactionLevelList(lTrialBalanceTransactionLevelList);
				objTrialBalanceResultBean.setSuccess(true);
			} catch (Exception e) {
				objTrialBalanceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objTrialBalanceResultBean;
	}

	@RequestMapping(value = "/exportTBExcel", method = RequestMethod.POST)
	public @ResponseBody String exportTBExcel(@RequestBody TrialBalanceBean trialBalanceBean, HttpServletRequest request,
			HttpServletResponse response) {
		String exportedFilename = "";
		try {
			exportedFilename = trialBalanceService.exportTBExcel(ConfigurationProps.exportFilesPath, trialBalanceBean);
		} catch (Exception e) {
//			LOGGER.error("Error", e);
		}
//		wrap in quotes to make it valid JSON string
		return "\"" + exportedFilename + "\"";
	}

	/**
	 * Export Excel (New) : writes the View Report (New) statement, Concise or
	 * Detailed according to the Type chosen on the screen.
	 */
	@RequestMapping(value = "/exportTBExcelNew", method = RequestMethod.POST)
	public @ResponseBody String exportTBExcelNew(@RequestBody TrialBalanceBean trialBalanceBean, HttpServletRequest request,
			HttpServletResponse response) {
		String exportedFilename = "";
		try {
			exportedFilename = trialBalanceService.exportTBExcelNew(ConfigurationProps.exportFilesPath, trialBalanceBean);
		} catch (Exception e) {
//			LOGGER.error("Error", e);
		}
//		wrap in quotes to make it valid JSON string
		return "\"" + exportedFilename + "\"";
	}

	@RequestMapping(value = "/exportTBExcelSplitRP", method = RequestMethod.POST)
	public @ResponseBody boolean exportTBExcelSplitRP(@RequestBody TrialBalanceBean trialBalanceBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = trialBalanceService.exportTBExcelSplitRP(ConfigurationProps.exportFilesPath, trialBalanceBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/exportTBExcelWithPlain", method = RequestMethod.POST)
	public @ResponseBody String exportTBExcelWithPlain(@RequestBody TrialBalanceBean trialBalanceBean, HttpServletRequest request,
			HttpServletResponse response) {

		String exportedFilename = "";
		try {
			exportedFilename = trialBalanceService.exportTBExcelWithPlain(ConfigurationProps.exportFilesPath, trialBalanceBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return "\"" + exportedFilename + "\"";
	}
	
	@RequestMapping(value = "/trialReportExcel", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceBean trialReportExcel(@RequestBody TrialBalanceBean trialBalanceBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm-ss");
			LocalDateTime now = LocalDateTime.now();
			isSuccess = trialBalanceService.trialReportExcel(ConfigurationProps.exportFilesPath, trialBalanceBean);
			
			trialBalanceBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return trialBalanceBean;
	}
	
/*	@RequestMapping(value = "/trialReportExcel", method = RequestMethod.POST)
	public @ResponseBody TrialBalanceBean trialReportExcel(@RequestBody TrialBalanceBean trialBalanceBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm-ss");
			LocalDateTime now = LocalDateTime.now();
			isSuccess = trialBalanceService.trialReportExcel(ConfigurationProps.exportFilesPath, trialBalanceBean);
			
			trialBalanceBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return trialBalanceBean;
	}*/
}