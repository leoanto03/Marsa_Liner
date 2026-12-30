package com.feedertech.commercial.captainmessage;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/captainmessage")
public class CaptainMessageController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CaptainMessageController.class);

	@Autowired
	CaptainMessageService captainMessageService;

	@RequestMapping("/list")
	public @ResponseBody CaptainMessageResultBean getDisbursementAccList(@RequestBody CaptainMessageBean captainMessageBean) throws CustomException {

		CaptainMessageResultBean captainMessageResultBean = new CaptainMessageResultBean();

		try {
			captainMessageResultBean.setCaptainMessageBeanList(captainMessageService.getCaptainMessageList(captainMessageBean));
			captainMessageResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return captainMessageResultBean;
	}

	@RequestMapping(value = "/exportExcel")
	public @ResponseBody CaptainMessageResultBean exportExcelAverage(@RequestBody CaptainMessageBean captainMessageBean, HttpServletRequest request,
			HttpServletRequest response) throws CustomException {
		CaptainMessageResultBean captainMessageResultBean = new CaptainMessageResultBean();

		try {
			System.out.println("report=");
			captainMessageService.exportExcel(captainMessageBean, ConfigurationProps.exportFilesPath + "/Captain_Message_ALL.xls");
			captainMessageResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return captainMessageResultBean;

	}
}
