package com.feedertech.master.schedulertab;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/schedulertab")
public class SchedulertabController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SchedulertabController.class);

	@Autowired
	private SchedulertabService SchedulertabService;

	@RequestMapping("/list")
	public @ResponseBody SchedulertabResultBean getschedulertabList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException {
		SchedulertabResultBean objschedulertabResultBean = new SchedulertabResultBean();
		if (offset < 5000) {
			try {
				objschedulertabResultBean.setlschedulertabBean(SchedulertabService.getschedulertabList(limit, offset));
				objschedulertabResultBean.setSuccess(true);
				objschedulertabResultBean.setlschedulertab2Bean(SchedulertabService.getschedulertab2List(limit, offset));
				objschedulertabResultBean.setSuccess(true);
				objschedulertabResultBean.setlschedulertab3Bean(SchedulertabService.getschedulertab3List(limit, offset));
				objschedulertabResultBean.setSuccess(true);
				objschedulertabResultBean.setlschedulertab4Bean(SchedulertabService.getschedulertab4List(limit, offset));
				objschedulertabResultBean.setSuccess(true);
			} catch (Exception e) {

				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objschedulertabResultBean;
	}

}
