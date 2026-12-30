package com.feedertech.finance.transaction.pendingBL;

import java.util.List;
import java.util.Random;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.Schedulers.PendingloadingsNotinvoiced;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/pendingBL")
public class PendingBLController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PendingBLController.class);
	@Autowired
	private PendingBlService objpendingBlService; 
	
	@Autowired
	private PendingloadingsNotinvoiced pendingloadingsNotinvoiced;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/getemployeeID", method = RequestMethod.GET)
	public @ResponseBody String getemployeeID() throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String employeeID = "";
		try {
			employeeID = userDetails.getUserId();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return employeeID;
	}
	
	@RequestMapping(value = "/getServiceList")
	public @ResponseBody List<PendingBlResultBean> getServiceList() throws CustomException {
		List<PendingBlResultBean> lList = null;

		try {
			lList = objpendingBlService.getServiceList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return lList;
	}

	@RequestMapping(value = "/getVesselList")
	public @ResponseBody List<PendingBlResultBean> getVesselList() throws CustomException {
		List<PendingBlResultBean> lList = null;

		try {
			lList = objpendingBlService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return lList;
	}

	@RequestMapping(value = "/getCompanyList")
	public @ResponseBody List<PendingBlResultBean> getCompanyList() throws CustomException {
		List<PendingBlResultBean> lList = null;

		try {
			lList = objpendingBlService.getCompanyList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return lList;
	}

	@RequestMapping(value = "/getSlotList")
	public @ResponseBody List<PendingBlResultBean> getSlotList() throws CustomException {
		List<PendingBlResultBean> lList = null;

		try {
			lList = objpendingBlService.getSlotList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return lList;
	}

	@RequestMapping("/getVoyageList")
	public @ResponseBody PendingBlResultBean getVoyageList(@RequestParam String vesselId) throws CustomException {
		PendingBlResultBean objPendingBlResultBean = new PendingBlResultBean();
		try {
			objPendingBlResultBean = objpendingBlService.getVoyageList(vesselId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objPendingBlResultBean;
	}

	@RequestMapping("/getPortList")
	public @ResponseBody PendingBlResultBean getPortList(@RequestParam String voyageId) throws CustomException {
		PendingBlResultBean objPendingBlResultBean = new PendingBlResultBean();
		try {
			objPendingBlResultBean = objpendingBlService.getPortList(voyageId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objPendingBlResultBean;
	}

	@RequestMapping(value = "/viewSubmitReport", method = RequestMethod.POST)
	public @ResponseBody PendingBlResultBean getViewPendingBLSummary(@RequestBody PendingBLBeanDTO objPendingBLBeanDTO) throws CustomException {
		PendingBlResultBean objPendingBlResultBeanBean = new PendingBlResultBean();
		try {
			objPendingBlResultBeanBean = objpendingBlService.getViewPendingBLSummary(objPendingBLBeanDTO);
			objPendingBlResultBeanBean.setHeaderList(XmlDomParser.getReportHeader(context, "PendingBL.xml"));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0333", "", "SUBMIT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPendingBlResultBeanBean;

	}

	
	@RequestMapping(value = "/viewSearchReport", method = RequestMethod.POST)
	public @ResponseBody PendingBlResultBean getViewPendingBLSummary1(@RequestBody PendingBLBeanDTO objPendingBLBeanDTO) throws CustomException {
		PendingBlResultBean objPendingBlResultBeanBean = new PendingBlResultBean();
		try {
//			if(!CommonExcelUtils.checkEmptyString(objPendingBLBeanDTO.getVoyage()).equals("") || !CommonExcelUtils.checkEmptyString(objPendingBLBeanDTO.getVoyage()).isEmpty()
//					||!CommonExcelUtils.checkEmptyString(objPendingBLBeanDTO.getBlno()).equals("") || !CommonExcelUtils.checkEmptyString(objPendingBLBeanDTO.getBlno()).isEmpty()){
//				objPendingBlResultBeanBean = objpendingBlService.getViewPendingBLSearchSummaryNewFn(objPendingBLBeanDTO);
//
//			}
			objPendingBlResultBeanBean = objpendingBlService.getViewPendingBLSearchSummary(objPendingBLBeanDTO);
	
			objPendingBlResultBeanBean.setHeaderList(XmlDomParser.getReportHeader(context, "PendingBLSearch.xml"));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0333", "", "SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPendingBlResultBeanBean;

	}
	

	@RequestMapping(value = "/getBlNo", method = RequestMethod.GET)
	public @ResponseBody PendingBlResultBean getBlNo(@RequestParam String blno) throws CustomException {
		
		PendingBlResultBean blResultBean = new PendingBlResultBean();
		try {
			blResultBean.setListbl(objpendingBlService.getBlNo(blno));
			blResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return blResultBean;

	}
	@RequestMapping("/generateExcelReport")
	public @ResponseBody PendingBlResultBean generateExcelReport(@RequestBody PendingBLBeanDTO objPendingBLBeanDTO, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		PendingBlResultBean objPendingBlResultBeanBean = new PendingBlResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			objPendingBLBeanDTO.setNumber(number);
			objpendingBlService.generateExcelReport(objPendingBLBeanDTO, ConfigurationProps.exportFilesPath);
			objPendingBlResultBeanBean.setFileName("PendingBL" + number + ".xlsx");
			objPendingBlResultBeanBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0333", "", "EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPendingBlResultBeanBean;

	}
	
	
	@RequestMapping("/generateExcelTobeInvoice")
	public @ResponseBody PendingBlResultBean generateExcelTobeInvoice(@RequestBody PendingBLBeanDTO objPendingBLBeanDTO,HttpServletRequest request, HttpServletResponse response) throws CustomException {
		PendingBlResultBean objPendingBlResultBeanBean = new PendingBlResultBean();
		try {
			String date = objpendingBlService.generateExcelTobeInvoice(objPendingBLBeanDTO,ConfigurationProps.exportFilesPath);
			objPendingBlResultBeanBean.setFileName("PendingTobeInvoice-" + date + ".xlsx");
			objPendingBlResultBeanBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0333", "", "PENDING TOBE INVOICED");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPendingBlResultBeanBean;

	}
	
	@RequestMapping("/generateExcelTobeInvoicePHC")
	public @ResponseBody PendingBlResultBean generateExcelTobeInvoicePHC(@RequestBody PendingBLBeanDTO objPendingBLBeanDTO,HttpServletRequest request, HttpServletResponse response) throws CustomException {
		PendingBlResultBean objPendingBlResultBeanBean = new PendingBlResultBean();
		try {
			String fileName = objpendingBlService.generateExcelTobeInvoicePHC(objPendingBLBeanDTO,ConfigurationProps.exportFilesPath);
			objPendingBlResultBeanBean.setFileName(fileName);
			objPendingBlResultBeanBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0333", "", "EXCEL PENDING PHC");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPendingBlResultBeanBean;

	}
	
	

	@RequestMapping(value = "/viewPendingPHCReport", method = RequestMethod.POST)
	public @ResponseBody PendingBlResultBean getViewPendingPHCSummary(@RequestBody PendingBLBeanDTO objPendingBLBeanDTO) throws CustomException {
		PendingBlResultBean objPendingBlResultBeanBean = new PendingBlResultBean();
		try {
			objPendingBlResultBeanBean = objpendingBlService.getViewPendingPHCSummary(objPendingBLBeanDTO);
			objPendingBlResultBeanBean.setHeaderList(XmlDomParser.getReportHeader(context, "PendingPHC.xml"));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0333", "", "PENDING PHC REPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPendingBlResultBeanBean;

	}
	
	
	@RequestMapping(value = "/updatePendingBL")
	public @ResponseBody PendingBlResultBean updateStatus(@RequestBody List<PendingBLBean> updatePendingBlList) throws CustomException {

		PendingBlResultBean objPendingBlResultBeanBean = new PendingBlResultBean();

		try {

			boolean isSuccess = objpendingBlService.updatePendingBL(updatePendingBlList);
			objPendingBlResultBeanBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objPendingBlResultBeanBean;
	}

	@RequestMapping("/triggerPendingSchedule")
	public @ResponseBody void triggerPendingSchedule() throws CustomException {
		try {
			pendingloadingsNotinvoiced.runScheduleJob();
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0333", "", "TRIGGER PENDING SCHEDULE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}
	
	

}
