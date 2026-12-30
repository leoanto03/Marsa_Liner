package com.feedertech.salesmktg.reports.voyagepl;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "voyagePL")
public class VoyagePLController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyagePLController.class);

	@Autowired
	private VoyagePLService voyagePLService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/vessel")
	public @ResponseBody VoyagePLResultBean getVessel() throws CustomException {
		VoyagePLResultBean objBean = new VoyagePLResultBean();

		try {
			objBean = voyagePLService.getvessel();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody VoyagePLResultBean getvoyage(@RequestBody String vesselId) throws CustomException {
		VoyagePLResultBean objBean = new VoyagePLResultBean();

		try {
			objBean = voyagePLService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping(value = "/exportExcel")
	public @ResponseBody VoyagePLResultBean exportExcel(@RequestParam("voyage") String voyage, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		VoyagePLResultBean objBean = new VoyagePLResultBean();
		try {
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");
		    voyagePLService.excelExport(ConfigurationProps.exportFilesPath, imgPath, voyage);
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0255", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBean;
	}

}
