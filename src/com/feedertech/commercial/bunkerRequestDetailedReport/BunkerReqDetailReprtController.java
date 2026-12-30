package com.feedertech.commercial.bunkerRequestDetailedReport;

import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.commercial.bunkerRequest.BunkerRequestResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "bunkerReqDetailedReport")
public class BunkerReqDetailReprtController {

	@Autowired
	BunkerReqDetailReprtService objPurchaseOrderService;

	@RequestMapping("/generateExcelReport")
	public @ResponseBody BunkerRequestResultBean generateExcelReport(@RequestBody BunkerReqDetailReprtBean objRequestBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		BunkerRequestResultBean objresultBean = new BunkerRequestResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			objPurchaseOrderService.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("BunkerReqDetailedReport" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objresultBean;

	}

}
