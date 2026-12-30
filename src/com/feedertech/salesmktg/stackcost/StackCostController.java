package com.feedertech.salesmktg.stackcost;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/stackCost")
public class StackCostController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(StackCostController.class);

	@Autowired
	StackCostService objStackCostService;

	@RequestMapping("/list")
	public @ResponseBody StackCostResultBean viewData(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		StackCostResultBean stackCostResultBean = new StackCostResultBean();

		try {
			stackCostResultBean.setlStackCostBean(objStackCostService.viewData(limit, offset));
			stackCostResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return stackCostResultBean;
	}

	@RequestMapping("/add")
	public @ResponseBody StackCostResultBean save(@RequestBody StackCostBean bean) {
		StackCostResultBean rbean = new StackCostResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		try {
			rbean=objStackCostService.save(bean, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			rbean.setSuccess(false);
		}

		return rbean;
	}

	@RequestMapping("/update")
	public @ResponseBody StackCostResultBean update(@RequestBody StackCostBean bean) {
		StackCostResultBean rbean = new StackCostResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			rbean.setSuccess(objStackCostService.update(bean, userId));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			rbean.setSuccess(false);
		}

		return rbean;
	}

	@RequestMapping(value = "/getCustomerList")
	public @ResponseBody StackCostResultBean getcustomerList() throws CustomException {
		StackCostResultBean objStackCostResultBean = null;
		try {
			objStackCostResultBean = new StackCostResultBean();
			objStackCostResultBean.setLcustomerlist(objStackCostService.getcustomerList());
			objStackCostResultBean.setSuccess(true);

		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objStackCostResultBean;

	}

	// delete
	@RequestMapping("/delete")
	public @ResponseBody StackCostResultBean delete(@RequestParam String stackCostId) throws Exception {
	 
		return objStackCostService.delete(stackCostId);
	}

	@RequestMapping(value = "/editStackCost")
	public @ResponseBody StackCostBean editStackCost(@RequestBody String stackCostId) throws Exception {
		try {

			return objStackCostService.editStackCost(stackCostId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

	}
	
	
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody StackCostResultBean exportExcel( HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		StackCostResultBean reportBuilderResultBean = new StackCostResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objStackCostService.excellexport(ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping("/stackDeactivate")
	public @ResponseBody StackCostResultBean deactivate(@RequestBody StackCostBean bean) {
		StackCostResultBean rbean = new StackCostResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			rbean.setSuccess(objStackCostService.deactivate(bean, userId));
			if(rbean.isSuccess()) {
				objStackCostService.sendMail(bean, userId);
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			rbean.setSuccess(false);
		}

		return rbean;
	}
	
}
