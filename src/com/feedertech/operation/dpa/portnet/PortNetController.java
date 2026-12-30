package com.feedertech.operation.dpa.portnet;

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
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/portnet")
public class PortNetController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortNetController.class);

	@Autowired
	PortNetService objPortNetService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/voyage")
	public @ResponseBody CommonUtilityResultBean getVoyage(@RequestParam String voyage) throws CustomException {

		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try {
			commonUtilityResultBean.setCommonUtilityBean(objPortNetService.getVoyage(voyage));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/voyagePort")
	public @ResponseBody CommonUtilityResultBean getVoyagePort(@RequestBody String voyage) throws CustomException {

		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(objPortNetService.getVoyagePort(voyage));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/portNetData")
	public @ResponseBody PortNetResultBean getGridPortNetData() throws CustomException {

		PortNetResultBean objPortNetResultBean = new PortNetResultBean();
		try {
			objPortNetResultBean.setlPortNetBean(objPortNetService.getGridPortNetData());
			objPortNetResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0112", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objPortNetResultBean;
	}

	@RequestMapping("/uploadfile")
	public @ResponseBody PortNetResultBean uploadFile(MultipartFile file, HttpServletRequest request, HttpServletResponse response)
			 {
		PortNetResultBean objPortNetResultBean = new PortNetResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					String filepath = request.getServletContext().getRealPath("/assets/DPA");

					String msg = objPortNetService.getUploadFile(file, filepath);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully.")) {
						objPortNetResultBean.setSuccess(true);
						objPortNetResultBean.setMessage(msg);
					} else {
						objPortNetResultBean.setSuccess(false);
						objPortNetResultBean.setMessage(msg);
					}

				} else {
					objPortNetResultBean.setSuccess(false);
					objPortNetResultBean.setMessage("Not a valid file format");

				}

			} else {
				objPortNetResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			objPortNetResultBean.setSuccess(false);
			objPortNetResultBean.setMessage("Unable to upload file " +e.getMessage());
		}
		return objPortNetResultBean;
	}

	@RequestMapping("/deletePortNet")
	public @ResponseBody PortNetResultBean deletePortNet(@RequestBody PortNetBean bean) throws CustomException {

		PortNetResultBean objPortNetResultBean = new PortNetResultBean();
		try {
			objPortNetResultBean.setSuccess(objPortNetService.deletePortNet(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objPortNetResultBean;
	}

	@RequestMapping("/searchGridPortNetData")
	public @ResponseBody PortNetResultBean searchGridPortNetData(@RequestBody PortNetBean bean) throws CustomException {

		PortNetResultBean objPortNetResultBean = new PortNetResultBean();
		try {
			objPortNetResultBean.setlPortNetBean(objPortNetService.searchGridPortNetData(bean));
			objPortNetResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objPortNetResultBean;
	}

}
