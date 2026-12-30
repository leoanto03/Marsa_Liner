package com.feedertech.finance.reports.income.revenueCompletion;

import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/revenueCompletionClosure")
public class RevenueCompletionClosureController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(RevenueCompletionClosureController.class);

	@Autowired
	private RevenueCompletionClosureService objReportBuilderService;
	@Autowired
	ServletContext context;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/getVesselData")
	public @ResponseBody RevenueCompletionClosureResultBean getVesselData() throws CustomException {
		RevenueCompletionClosureResultBean objBean = new RevenueCompletionClosureResultBean();
		try {

			objBean.setlRevenueCompletionClosureBean(objReportBuilderService.getVesselData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getVoyageData")
	public @ResponseBody RevenueCompletionClosureResultBean getVoyageData(@RequestBody String vessel) throws CustomException {
		RevenueCompletionClosureResultBean objBean = new RevenueCompletionClosureResultBean();
		try {
			objBean.setlRevenueCompletionClosureBean(objReportBuilderService.getVoyageData(vessel));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getPortData")
	public @ResponseBody RevenueCompletionClosureResultBean getPortData(@RequestBody String voyage) throws CustomException {
		RevenueCompletionClosureResultBean objBean = new RevenueCompletionClosureResultBean();
		try {
			objBean.setlRevenueCompletionClosureBean(objReportBuilderService.getPortData(voyage));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getServiceData")
	public @ResponseBody RevenueCompletionClosureResultBean getServiceData() throws CustomException {
		RevenueCompletionClosureResultBean objBean = new RevenueCompletionClosureResultBean();
		try {
			objBean.setlRevenueCompletionClosureBean(objReportBuilderService.getServiceData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getSlotData")
	public @ResponseBody RevenueCompletionClosureResultBean getSlotData() throws CustomException {
		RevenueCompletionClosureResultBean objBean = new RevenueCompletionClosureResultBean();
		try {
			objBean.setlRevenueCompletionClosureBean(objReportBuilderService.getSlotData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/add")
	public @ResponseBody RevenueCompletionClosureResultBean getAddData(@RequestBody RevenueCompletionClosureBean bean) throws CustomException {
		RevenueCompletionClosureResultBean objBean = new RevenueCompletionClosureResultBean();
		try {
			objBean.setlRevenueCompletionClosureBean(objReportBuilderService.getAddData(bean));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0371", "", "Add");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody RevenueCompletionClosureResultBean getEditData(@RequestBody RevenueCompletionClosureBean bean) throws CustomException {
		RevenueCompletionClosureResultBean objBean = new RevenueCompletionClosureResultBean();
		try {
			objBean.setlRevenueCompletionClosureBean(objReportBuilderService.getEditData(bean));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0371", "", "Edit");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/view")
	public @ResponseBody RevenueCompletionClosureResultBean getViewData(@RequestBody RevenueCompletionClosureBean bean) throws CustomException {
		RevenueCompletionClosureResultBean objBean = new RevenueCompletionClosureResultBean();
		try {
			objBean.setlRevenueCompletionClosureBean(objReportBuilderService.getViewData(bean));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0371", "", "View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}

	@RequestMapping("/closeData")
	public @ResponseBody RevenueCompletionClosureResultBean insertData(@RequestBody List<RevenueCompletionClosureBean> bean) throws CustomException {
		RevenueCompletionClosureResultBean objBean = new RevenueCompletionClosureResultBean();
		try {
			objBean.setSuccess(objReportBuilderService.insertData(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody RevenueCompletionClosureResultBean exportExcel(@RequestBody RevenueCompletionClosureResultBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		RevenueCompletionClosureResultBean reportBuilderResultBean = new RevenueCompletionClosureResultBean();
		try {
			objReportBuilderService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

}
