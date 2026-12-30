package com.feedertech.master.employee.empdetails;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/empdetails")
public class EmpdetailsController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(EmpdetailsController.class);

	@Autowired
	private EmpdetailsService empdetailsService;

	// Getting List

	@RequestMapping("/list")
	public @ResponseBody EmpdetailsResultBean getEmpdetailsList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		EmpdetailsResultBean objEmpdetailsResultBean = new EmpdetailsResultBean();

		if (offset < 5000) {
			try {
				objEmpdetailsResultBean.setlEmpdetailsBean(empdetailsService.getEmpdetailsList(limit, offset));
				objEmpdetailsResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objEmpdetailsResultBean;
	}
}