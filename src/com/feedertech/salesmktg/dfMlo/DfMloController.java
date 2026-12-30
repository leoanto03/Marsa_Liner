package com.feedertech.salesmktg.dfMlo;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/dfMlo")
public class DfMloController {

	@Autowired
	DfMloService dfMloService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/add")
	public @ResponseBody DfMloBean create(@RequestBody DfMloBean dgMloData) {
		DfMloBean Bean = new DfMloBean();
		try {
			Bean = dfMloService.add(dgMloData);
			// Bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return Bean;
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody DfMloBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		DfMloBean objagencybean = new DfMloBean();
		try {
			objagencybean.setlDfMloBean(dfMloService.getList(limit, offset));
			objagencybean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3706", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objagencybean;
	}

	@RequestMapping("/edit")
	public @ResponseBody DfMloDtlBean getEdit(@RequestBody String dfId) throws Exception {

		DfMloDtlBean bean = new DfMloDtlBean();
		bean = dfMloService.getEdit(dfId);
		// bean.setSuccess(true);

		return bean;

	}

	@RequestMapping(value = "/update")
	public @ResponseBody DfMloBean Update(@RequestBody DfMloBean dgMloData) {
		DfMloBean bean = new DfMloBean();
		try {
			bean = dfMloService.update(dgMloData);
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;

	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody String dgMloData) {
		boolean isdeleted = false;
		try {
			isdeleted = dfMloService.delete(dgMloData);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}

	@RequestMapping(value = "/generateExcell", method = RequestMethod.POST)
	public @ResponseBody DfMloResultBean exportExcel(@RequestBody DfMloResultBean objWholeData, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		DfMloResultBean mlobean = new DfMloResultBean();
		try {
			dfMloService.exportlist(objWholeData, ConfigurationProps.exportFilesPath, null);
			mlobean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mlobean;
	}
}
