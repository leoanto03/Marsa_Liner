package com.feedertech.finance.controlscreen.documentinfo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/documentinfo")
public class DocumentInfoController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(DocumentInfoController.class);

	@Autowired
	private DocumentInfoService documentInfoService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getLocationList")
	public @ResponseBody DocumentInfoResultBean getLocationList() throws CustomException {
		DocumentInfoResultBean objBean = null;
		try {
			objBean = documentInfoService.getLocationList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping(value = "/search", method = RequestMethod.POST)
	public @ResponseBody DocumentInfoBean getSearchList(@RequestBody DocumentInfoBean objInfoBean) throws Exception {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0219","","Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		
		DocumentInfoBean objDocumentInfoBean = new DocumentInfoBean();
		objDocumentInfoBean = documentInfoService.getSearchList(objInfoBean);
		return objDocumentInfoBean;
	}

}
