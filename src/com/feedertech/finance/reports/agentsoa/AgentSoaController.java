package com.feedertech.finance.reports.agentsoa;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;

/**
 * Agent SOA : read-only report combining the payer (SOA Customer) and supplier
 * (Payable AgeWise) positions of a single agent into one consolidated table,
 * with a Statement Of Account popup per party. Kept entirely separate from
 * both existing implementations.
 */
@Controller
@RequestMapping(value = "app/agentSoa")
public class AgentSoaController {

	@Autowired
	private AgentSoaService objAgentSoaService;

	@RequestMapping(value = "/getAgentList", method = RequestMethod.GET)
	public @ResponseBody List<SelectivityBean> getAgentList() {
		List<SelectivityBean> lAgentList = new ArrayList<>();
		try {
			lAgentList = objAgentSoaService.getAgentList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lAgentList;
	}

	@RequestMapping(value = "/getAgentSoaReport", method = RequestMethod.POST)
	public @ResponseBody AgentSoaResultBean getAgentSoaReport(@RequestBody AgentSoaBean objAgentSoaBean) {
		AgentSoaResultBean objAgentSoaResultBean = new AgentSoaResultBean();
		try {
			objAgentSoaResultBean = objAgentSoaService.getAgentSoaReport(objAgentSoaBean);
			objAgentSoaResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objAgentSoaResultBean.setSuccess(false);
			objAgentSoaResultBean.setMessage(e.getMessage());
		}
		return objAgentSoaResultBean;
	}

	/** Statement Of Account popup for one payer or one supplier. */
	@RequestMapping(value = "/getPartyStatement", method = RequestMethod.POST)
	public @ResponseBody AgentSoaResultBean getPartyStatement(@RequestBody AgentSoaBean objAgentSoaBean) {
		AgentSoaResultBean objAgentSoaResultBean = new AgentSoaResultBean();
		try {
			objAgentSoaResultBean = objAgentSoaService.getPartyStatement(objAgentSoaBean);
			objAgentSoaResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objAgentSoaResultBean.setSuccess(false);
			objAgentSoaResultBean.setMessage(e.getMessage());
		}
		return objAgentSoaResultBean;
	}

	/** Returns the generated file name, served back through /filePath/. */
	@RequestMapping(value = "/exportAgentSoaExcel", method = RequestMethod.POST)
	public @ResponseBody String exportAgentSoaExcel(@RequestBody AgentSoaBean objAgentSoaBean,
			HttpServletRequest request, HttpServletResponse response) {
		String sExportedFileName = "";
		try {
			sExportedFileName = objAgentSoaService.exportAgentSoaExcel(ConfigurationProps.exportFilesPath,
					objAgentSoaBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// wrap in quotes to make it a valid JSON string
		return "\"" + sExportedFileName + "\"";
	}

	@RequestMapping(value = "/exportPartyStatement", method = RequestMethod.POST)
	public @ResponseBody String exportPartyStatement(@RequestBody AgentSoaBean objAgentSoaBean,
			HttpServletRequest request, HttpServletResponse response) {
		String sExportedFileName = "";
		try {
			sExportedFileName = objAgentSoaService.exportPartyStatement(ConfigurationProps.exportFilesPath,
					objAgentSoaBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "\"" + sExportedFileName + "\"";
	}
}
