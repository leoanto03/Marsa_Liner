package com.feedertech.finance.controlscreen.conscyclecosts;

import javax.servlet.ServletContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(value = "app/cosortCycleCost")
public class ConsortiumCycleCostController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ConsortiumCycleCostController.class);

	@Autowired
	ConsortiumCycleCostService objConsortiumCycleCostService;

	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public @ResponseBody ConsortiumCycleCostResultBean save(@RequestBody ConsortiumCycleCostBean bean) {
		ConsortiumCycleCostResultBean consortiumCycleCostResultBean = new ConsortiumCycleCostResultBean();
		try {
			consortiumCycleCostResultBean=objConsortiumCycleCostService.insert(bean);
			  
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			consortiumCycleCostResultBean.setSuccess(false);
			consortiumCycleCostResultBean.setMessage("Unable to save. " + e.getMessage());

		}
		return consortiumCycleCostResultBean;
	}
	

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody ConsortiumCycleCostResultBean update(@RequestBody ConsortiumCycleCostBean bean) {
		ConsortiumCycleCostResultBean consortiumCycleCostResultBean = new ConsortiumCycleCostResultBean();
		ConsortiumCycleCostBean consortiumCycleCostBean = new ConsortiumCycleCostBean();

		try {
			consortiumCycleCostResultBean=objConsortiumCycleCostService.update(bean);
			  
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			consortiumCycleCostResultBean.setSuccess(false);
			consortiumCycleCostResultBean.setMessage("Unable to update. " + e.getMessage());
		}
		return consortiumCycleCostResultBean;
	}
	
	@RequestMapping(value = "/list", method = RequestMethod.GET)
	public @ResponseBody ConsortiumCycleCostResultBean list() {
		ConsortiumCycleCostResultBean consortiumCycleCostResultBean = new ConsortiumCycleCostResultBean();
		try {
			consortiumCycleCostResultBean=objConsortiumCycleCostService.getData();
			  
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			consortiumCycleCostResultBean.setSuccess(false);
			consortiumCycleCostResultBean.setMessage("Unable to show data. " + e.getMessage());

		}
		return consortiumCycleCostResultBean;
	}
	
	
	@RequestMapping(value = "/edit", method = RequestMethod.POST)
	public @ResponseBody ConsortiumCycleCostResultBean edit(@RequestBody String cyclenumber) {
		ConsortiumCycleCostResultBean consortiumCycleCostResultBean = new ConsortiumCycleCostResultBean();
		try {
			consortiumCycleCostResultBean=objConsortiumCycleCostService.editData(cyclenumber);
			  
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			consortiumCycleCostResultBean.setSuccess(false);
			consortiumCycleCostResultBean.setMessage("Unable to show data. " + e.getMessage());

		}
		return consortiumCycleCostResultBean;
	}
	
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteData(@RequestBody String subGrpAcctCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = objConsortiumCycleCostService.deleteData(subGrpAcctCode);
		return isDeleted;
	}
	

}
