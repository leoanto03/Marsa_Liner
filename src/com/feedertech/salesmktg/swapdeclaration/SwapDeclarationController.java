package com.feedertech.salesmktg.swapdeclaration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/swapdeclaration")
public class SwapDeclarationController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SwapDeclarationController.class);

	@Autowired
	SwapDeclarationService objSwapDeclarationService;

	@RequestMapping("/list")
	public @ResponseBody SwapDeclarationResultBean viewData(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();

		try {
			swapDeclarationResultBean.setlSwapDeclarationBean(objSwapDeclarationService.viewData());
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}

	@RequestMapping("/search")
	public @ResponseBody SwapDeclarationResultBean search(@RequestBody SwapDeclarationBean bean) {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();

		try {
			swapDeclarationResultBean.setlSwapDeclarationBean(objSwapDeclarationService.search(bean));
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}

	@RequestMapping("/mloslot")
	public @ResponseBody SwapDeclarationResultBean getMloSlot() {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();

		try {
			swapDeclarationResultBean.setlSwapDeclarationBean(objSwapDeclarationService.getMloSlot());
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}

	@RequestMapping("/swapVoyage")
	public @ResponseBody SwapDeclarationResultBean getSwapVoyage(@RequestBody String vessel) {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();

		try {
			swapDeclarationResultBean.setlSwapDeclarationBean(objSwapDeclarationService.getSwapVoyage(vessel));
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}

	@RequestMapping("/swapVoyagePort")
	public @ResponseBody SwapDeclarationResultBean getVoyagePort(@RequestBody String voyage) {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();

		try {
			swapDeclarationResultBean.setlSwapDeclarationBean(objSwapDeclarationService.getVoyagePort(voyage));
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}

	@RequestMapping("/surcharge")
	public @ResponseBody SwapDeclarationResultBean getSurcharge() {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();
		try {
			swapDeclarationResultBean.setlSwapDeclarationBean(objSwapDeclarationService.getSurcharge());
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody SwapDeclarationResultBean save(@RequestBody SwapDeclarationBean bean) {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();

		try {
			swapDeclarationResultBean.setlSwapDeclarationBean(objSwapDeclarationService.save(bean));
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}

	@RequestMapping("/update")
	public @ResponseBody SwapDeclarationResultBean update(@RequestBody SwapDeclarationBean bean) {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();

		try {
			swapDeclarationResultBean.setlSwapDeclarationBean(objSwapDeclarationService.update(bean));
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody SwapDeclarationResultBean edit(@RequestBody String swapNo) {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();

		try {
			swapDeclarationResultBean.setlSwapDeclarationBean(objSwapDeclarationService.edit(swapNo));
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteQuotation(@RequestBody String swapNo) throws CustomException {
		boolean delete = false;
		try {
			objSwapDeclarationService.delete(swapNo);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
	
	@RequestMapping("/getVoyageList")
	public @ResponseBody SwapDeclarationResultBean getVoyageList() {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();

		try {
			swapDeclarationResultBean.setlSwapDeclarationBean(objSwapDeclarationService.getVoyageList());
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}
	
	@RequestMapping("/getSectorList")
	public @ResponseBody SwapDeclarationResultBean getSectorList() {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();

		try {
			swapDeclarationResultBean.setlSwapDeclarationBean(objSwapDeclarationService.getSectorList());
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}
	
	@RequestMapping("/getPortList")
	public @ResponseBody SwapDeclarationResultBean getPortList() {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();

		try {
			swapDeclarationResultBean.setlSwapDeclarationBean(objSwapDeclarationService.getPortList());
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}
	
	@RequestMapping("/view")
	public @ResponseBody SwapDeclarationResultBean view(@RequestBody String swapNo) {
		SwapDeclarationResultBean swapDeclarationResultBean = new SwapDeclarationResultBean();

		try {
			swapDeclarationResultBean.setlSwapDeclarationBeanView(objSwapDeclarationService.view(swapNo));
			swapDeclarationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return swapDeclarationResultBean;
	}
}
