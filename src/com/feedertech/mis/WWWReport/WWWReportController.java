package com.feedertech.mis.WWWReport;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value="mis/wwwReport")
public class WWWReportController {
	
	@Autowired
	WWWReportService wwwReportService;

	@Autowired
	AuditLogDAO auditLogDao;
	//private final static Logger LOGGER = LoggerFactory.getLogger(WWWReportController.class);


	@RequestMapping(value = "/getMainReport")

	public @ResponseBody WWWReportResultBean getMainReport(@RequestBody WWWReportBean wwwBean) {
		WWWReportResultBean resultBean = new WWWReportResultBean();
		WWWReportResultBean test = new WWWReportResultBean();
		WWWReportResultBean result = new WWWReportResultBean();
		try {
				resultBean =wwwReportService.getMainReport(wwwBean);
				test = wwwReportService.getList();
				result.setList1(resultBean);
				result.setList2(test);
		} catch (Exception e) {
			//LOGGER.error("Error in getMainReport", e);
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3492","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return result;
	}

/*	@RequestMapping(value = "/addWWWReport")
	public @ResponseBody  WWWReportResultBean addWWWReport(@RequestBody WWWReportResultBean bookingRequestData) throws Exception {
		WWWReportResultBean objBean = new WWWReportResultBean();
		System.out.println("hello");
		try {
			objBean = wwwReportService.addWWWReport(bookingRequestData);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}
		return objBean;

	}*/

	@RequestMapping(value = "/addWWWReport")
	public @ResponseBody  WWWReportResultBean addWWWReport(@RequestBody WWWReportBean reportBean) throws Exception {
		WWWReportResultBean objBean = new WWWReportResultBean();
		try {
			objBean = wwwReportService.addWWWReport(reportBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}
		return objBean;

	}
	

	@RequestMapping(value = "/updateWWWReport")
	public @ResponseBody  WWWReportResultBean updateWWWReport(@RequestBody WWWReportBean reportBean) throws Exception {
		WWWReportResultBean objBean = new WWWReportResultBean();
		try {
			objBean = wwwReportService.updateWWWReport(reportBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}
		return objBean;

	}
	
	
	@RequestMapping("/voyageList")
	public @ResponseBody WWWReportResultBean getvoyage() throws CustomException {
		WWWReportResultBean objsummarybean = null;

		try {
			objsummarybean = wwwReportService.getvoyage();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}


	@RequestMapping(value = "/getList")
	public @ResponseBody  WWWReportResultBean getList() throws Exception {
		WWWReportResultBean objBean = new WWWReportResultBean();
		try {
			objBean = wwwReportService.getList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}
		return objBean;

	}
	@RequestMapping(value = "/getEdit")
	public @ResponseBody  WWWReportResultBean getEdit() throws Exception {
		WWWReportResultBean objBean = null;
		try {
			objBean = wwwReportService.getEdit();
			objBean.setEdit(true);
			System.out.println("objBean+" + objBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3492","","Define Timeline");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBean;

	}

	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody WWWReportResultBean exportExcel(@RequestBody WWWReportResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		WWWReportResultBean objBean = new WWWReportResultBean();
		try {

			wwwReportService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			objBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3492","","Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBean;
	}


}
