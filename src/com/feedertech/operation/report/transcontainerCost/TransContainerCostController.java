package com.feedertech.operation.report.transcontainerCost;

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
@RequestMapping(value = "app/transcontcost")
public class TransContainerCostController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransContainerCostController.class);

	@Autowired
	TransContainerCostService objTransContainerDetailsService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/vessel")
	public @ResponseBody TransContainerCostResultBean getVessel() throws CustomException {

		TransContainerCostResultBean transContainerDetailsResultBean = new TransContainerCostResultBean();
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
	
	@RequestMapping("/voyageportIso")
	public @ResponseBody CommonUtilityResultBean getVoyagePortIso() throws CustomException {

		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try {
			String voyage="";
			commonUtilityResultBean.setCommonUtilityBean(objTransContainerDetailsService.getVoyagePortIso(voyage));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}


	@RequestMapping("/submit")
	public @ResponseBody TransContainerCostResultBean getData(@RequestBody TransContainerCostBean bean) throws CustomException {

		TransContainerCostResultBean resultbean = new TransContainerCostResultBean();
		try {
			resultbean.setlTransContainerDetailsBean(objTransContainerDetailsService.getData(bean));
			resultbean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3427", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return resultbean;
	}

	@RequestMapping("/insertData")
	public @ResponseBody TransContainerCostResultBean insertData(@RequestBody TransContainerCostResultBean bean) throws CustomException {

		TransContainerCostResultBean resultbean = new TransContainerCostResultBean();
		try {
			resultbean.setSuccess(objTransContainerDetailsService.insertData(bean.getlTransContainerDetailsBean()));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultbean;
	}

	@RequestMapping("/approveData")
	public @ResponseBody TransContainerCostResultBean approveData(@RequestBody TransContainerCostResultBean bean) throws CustomException {

		TransContainerCostResultBean resultbean = new TransContainerCostResultBean();
		try {
			resultbean.setSuccess(objTransContainerDetailsService.approveData(bean.getlTransContainerDetailsBean()));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultbean;
	}

	// excel
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody TransContainerCostResultBean exportExcel(@RequestBody TransContainerCostResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TransContainerCostResultBean reportBuilderResultBean = new TransContainerCostResultBean();
		try {

			objTransContainerDetailsService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

}
