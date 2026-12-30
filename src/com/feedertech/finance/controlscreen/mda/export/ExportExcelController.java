package com.feedertech.finance.controlscreen.mda.export;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.mda.MDAAccountingDtlBean;
import com.feedertech.finance.controlscreen.mda.MDAAccountingResultBean;

@Controller
@RequestMapping(value = "app/mdaexport")
public class ExportExcelController {
	
	@Autowired
	ExportExcelService objService;
	
	@RequestMapping("/exportAMF")
	public @ResponseBody MDAAccountingResultBean exportAMF(@RequestBody List<MDAAccountingDtlBean> lAgencyMonitoringList) throws CustomException {
		MDAAccountingResultBean objAccountingResultBean = new MDAAccountingResultBean();
		boolean isSuccess=false;
		try {
			
			isSuccess = objService.exportAMF(lAgencyMonitoringList,ConfigurationProps.amfFilesPath);
			objAccountingResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objAccountingResultBean;
	}

}
