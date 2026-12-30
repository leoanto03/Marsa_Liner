package com.feedertech.finance.controlscreen.tsjvtariff;


import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/tsjvTariff")
public class TSJvTariffController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TSJvTariffController.class);

	@Autowired
	TSJvTariffService objJvTariffService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody TSJvTariffResultBean getJvTariffList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		TSJvTariffResultBean jvTariffResultBean = new TSJvTariffResultBean();
		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.getJvTariffList(limit, offset));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3540", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return jvTariffResultBean;
	}

	@RequestMapping("/jvtariffno")
	public @ResponseBody TSJvTariffResultBean getJvTariff(@RequestParam String jvno) {
		TSJvTariffResultBean jvTariffResultBean = new TSJvTariffResultBean();
		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.getJvTariff(jvno));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return jvTariffResultBean;
	}

	@RequestMapping("/search")
	public @ResponseBody TSJvTariffResultBean getSearchData(@RequestBody TSJvTariffBean lJvTariffBean) {
		TSJvTariffResultBean jvTariffResultBean = new TSJvTariffResultBean();
		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.search(lJvTariffBean));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return jvTariffResultBean;
	}
	
	
	@RequestMapping("/select")
	public @ResponseBody TSJvTariffResultBean selectTariff(@RequestBody TSJvTariffBean lJvTariffBean) {
		TSJvTariffResultBean jvTariffResultBean = new TSJvTariffResultBean();
		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.selectTariff(lJvTariffBean));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return jvTariffResultBean;
	}


	@RequestMapping("/excelexport")
	public @ResponseBody void getMlowiseQuotationSubmit(@RequestBody TSJvTariffBean lJvTariffBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objJvTariffService.jvTariffSubmitExpotExcel(lJvTariffBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3540", "", "EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}

	   
	@RequestMapping(value = "/saveJvTariff", method = RequestMethod.POST)
	public @ResponseBody TSJvTariffResultBean saveJVTariffHeader(@RequestBody TSJvTariffBean lJvTariffBean) {
		TSJvTariffResultBean jvTariffResultBean = new TSJvTariffResultBean();
		try {

			jvTariffResultBean.setlJvTariffBean(objJvTariffService.saveJVTariffHeader(lJvTariffBean));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			jvTariffResultBean.setMessage("Unable to save jv tariff" +e.getMessage());
			jvTariffResultBean.setSuccess(false);
			
		
		}
		return jvTariffResultBean;
	}

	@RequestMapping(value = "/updateJvTariff", method = RequestMethod.POST)
	public @ResponseBody TSJvTariffResultBean updateJvTariffHeader(@RequestBody TSJvTariffBean lJvTariffBean)  {
		TSJvTariffResultBean jvTariffResultBean = new TSJvTariffResultBean();
		try {

			jvTariffResultBean.setlJvTariffBean(objJvTariffService.updateJvTariffHeader(lJvTariffBean));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			jvTariffResultBean.setMessage("Unable to save jv tariff" +e.getMessage());
			jvTariffResultBean.setSuccess(false);
			
			
		}
		return jvTariffResultBean;
	}

	@RequestMapping("/jvtariffDetails")
	public @ResponseBody TSJvTariffResultBean getJvSummary(@RequestBody String jvTariffNo) throws CustomException {

		TSJvTariffResultBean jvTariffResultBean = new TSJvTariffResultBean();

		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.getJvSummary(jvTariffNo));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return jvTariffResultBean;

	}

	@RequestMapping("/editJvSummary")
	public @ResponseBody TSJvTariffResultBean editJvSummary(@RequestBody String jvTariffNo) throws CustomException {

		TSJvTariffResultBean jvTariffResultBean = new TSJvTariffResultBean();

		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.editJvSummary(jvTariffNo));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return jvTariffResultBean;

	}

	  

	@RequestMapping("/deleteJvTariff")
	public @ResponseBody boolean deleteJvTariff(@RequestBody String jvTariffNo) throws CustomException {
		boolean delete = false;
		try {
			objJvTariffService.deleteJvTariff(jvTariffNo);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
	  

	@RequestMapping("/print")
	public ModelAndView print(@RequestParam("jvTariffNo") String jvTariffNo) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("finance/controlscreen/jvtariff/tsjvtariffprint");

		List<TSJvTariffBean> objJvTariffBean = new ArrayList<TSJvTariffBean>();

		objJvTariffBean = objJvTariffService.getJvSummary(jvTariffNo);

		obj.addObject("lJvTariffobj", objJvTariffBean);
		obj.addObject("userName", userName);

		return obj;
	}

	@RequestMapping(value = "/extendQuote", method = RequestMethod.POST)
	public @ResponseBody TSJvTariffResultBean ectendQuotation(@RequestBody TSJvTariffResultBean lJvTariffResultBean) throws CustomException {
		TSJvTariffResultBean jvTariffResultBean = new TSJvTariffResultBean();
		try {

			jvTariffResultBean.setMessage(objJvTariffService.updateExtendTariff(lJvTariffResultBean));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			jvTariffResultBean.setSuccess(false);
			throw new CustomException();
		}
		return jvTariffResultBean;
	}
	
	
}
