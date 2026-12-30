package com.feedertech.finance.transaction.accountpayable.msaPageFiltering;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/msaPageFiltering")
public class MsaPageFilteringController {

	@Autowired
	private MsaPageFilteringService msaPageFilteringService;

	@RequestMapping("/getCompanyList")
	public @ResponseBody MsaPageFilteringResultBean getCompanyListHole() {
		MsaPageFilteringResultBean objMsaPageFilteringResultBean = new MsaPageFilteringResultBean();
		objMsaPageFilteringResultBean.setCompanyList(msaPageFilteringService.getCompanyListHole());
		return objMsaPageFilteringResultBean;
	}

	@RequestMapping("/getAgentList")
	public @ResponseBody List getAgentList(@RequestParam("companyCode") String companyCode) throws CustomException {
		List agentList = new ArrayList();
		try {
			agentList = msaPageFilteringService.getAgentList(companyCode);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentList;
	}

}
