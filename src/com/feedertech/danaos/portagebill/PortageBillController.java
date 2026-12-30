package com.feedertech.danaos.portagebill;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.danaostosimamigration.DanaosToSimaMigrationBean;
import com.feedertech.danaos.lpo.DanaosLpoBean;

@Controller
@RequestMapping(value = "app/portagebill")
public class PortageBillController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PortageBillController.class);

	@Autowired
	private PortageBillService portageBillService;

	@RequestMapping("/list")
	public @ResponseBody PortageBillResultBean getLpoList() {
		System.out.println("list");
		PortageBillResultBean resultBean = new PortageBillResultBean();
		try {
			resultBean.setLpoList(portageBillService.getLpoList());
			resultBean.setSuccess(true);
		} catch (CustomException e) {

			e.printStackTrace();
		}

		return resultBean;
	}

	@RequestMapping("/view")
	public @ResponseBody DanaosLpoBean viewData(@RequestBody String lpoNo) throws Exception {
		System.out.println("view");
		DanaosLpoBean resultBean = new DanaosLpoBean();
		resultBean = portageBillService.viewData(lpoNo);

		return resultBean;

	}
	@RequestMapping("/savePortageBill")
	public @ResponseBody PortageBillResultBean savePortageBill(@RequestBody DanaosToSimaMigrationBean danaosToSimaMigrationBeanLPO)
			throws Exception {
		System.out.println("save portage bill");
		PortageBillResultBean resultBean = new PortageBillResultBean();

		try {
			resultBean=portageBillService.savePortageBill( danaosToSimaMigrationBeanLPO);
			if(resultBean.getMessage().equalsIgnoreCase("success")){
				resultBean.setSuccess(true);
				resultBean.setMessage("Portage Bill approved successfully!");
			}else
			{
				resultBean.setSuccess(false);
			}

		} catch (Exception e) {
			resultBean.setSuccess(false);
			resultBean.setMessage("Unable to approve Portage Bill!");
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
}
