package com.feedertech.operation.report.transcontainerReport;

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
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/transcontdetail")
public class TransContainerDetailsController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransContainerDetailsController.class);

	@Autowired
	TransContainerDetailsService objTransContainerDetailsService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/vessel")
	public @ResponseBody TransContainerDetailsResultBean getVessel() throws CustomException {

		TransContainerDetailsResultBean transContainerDetailsResultBean = new TransContainerDetailsResultBean();
		try {
			transContainerDetailsResultBean.setlCommonUtilityBean(objTransContainerDetailsService.getVessel());
			transContainerDetailsResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transContainerDetailsResultBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody CommonUtilityResultBean getVoyage(@RequestBody String vessel) throws CustomException {

		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try {
			commonUtilityResultBean.setCommonUtilityBean(objTransContainerDetailsService.getVoyage(vessel));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/voyageport")
	public @ResponseBody CommonUtilityResultBean getVoyagePort(@RequestBody String voyage) throws CustomException {

		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try {
			commonUtilityResultBean.setCommonUtilityBean(objTransContainerDetailsService.getVoyagePort(voyage));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/submit")
	public @ResponseBody TransContainerDetailsResultBean getData(@RequestBody TransContainerDetailsBean bean) throws CustomException {

		TransContainerDetailsResultBean resultbean = new TransContainerDetailsResultBean();
		try {
			resultbean.setlTransContainerDetailsBean(objTransContainerDetailsService.getData(bean));
			resultbean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0351", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return resultbean;
	}

	@RequestMapping("/transtrace")
	public @ResponseBody TransContainerDetailsResultBean getTransTrace(@RequestBody TransContainerDetailsBean bean) throws CustomException {

		TransContainerDetailsResultBean resultbean = new TransContainerDetailsResultBean();
		try {
			resultbean.setlTransContainerDetailsBean(objTransContainerDetailsService.getTransTrace(bean));
			resultbean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultbean;
	}

	// excel
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody TransContainerDetailsResultBean exportExcel(@RequestBody TransContainerDetailsResultBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		TransContainerDetailsResultBean reportBuilderResultBean = new TransContainerDetailsResultBean();
		try {
			objTransContainerDetailsService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, objWholeData.getFilename());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/getTransVolumeReport", method = RequestMethod.POST)
	public @ResponseBody TransContainerDetailsResultBean excellexport(@RequestBody TransContainerDetailsBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		TransContainerDetailsResultBean reportBuilderResultBean = new TransContainerDetailsResultBean();
		try {
			objTransContainerDetailsService.getTransVolumeReport(objWholeData, ConfigurationProps.exportFilesPath, objWholeData.getFilename());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3494", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return reportBuilderResultBean;
	}
	
}
