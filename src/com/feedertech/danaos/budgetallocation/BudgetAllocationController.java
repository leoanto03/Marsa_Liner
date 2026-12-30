package com.feedertech.danaos.budgetallocation;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/budgetallocation")
public class BudgetAllocationController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BudgetAllocationController.class);

	@Autowired
	private BudgetAllocationService budgetAllocationService;

	@RequestMapping("/list")
	public @ResponseBody BudgetAllocationResultBean getDanaosPurchaseInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		BudgetAllocationResultBean budgetAllocationResultBean = new BudgetAllocationResultBean();

		try {
			budgetAllocationResultBean.setBudgetAllocationBeanList(budgetAllocationService.getBudgetAllocationList());
			budgetAllocationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return budgetAllocationResultBean;
	}

	@RequestMapping("/view")
	public @ResponseBody BudgetAllocationBean getBudgetAllocationDtl(@RequestBody BudgetAllocationBean objBudgetAllocaitonBean) throws CustomException, InterruptedException {
		BudgetAllocationBean budgetAllocationBean = null;

		try {
			System.out.println("budget allocaiton dtl");
			budgetAllocationBean = budgetAllocationService.getBudgetAllocationDetails(objBudgetAllocaitonBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return budgetAllocationBean;
	}

	@RequestMapping("/getVessel")
	public @ResponseBody List<BudgetAllocationBean> getVesselList() throws CustomException {
		List<BudgetAllocationBean> vesselList = new ArrayList<BudgetAllocationBean>();

		try {
			vesselList = budgetAllocationService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}

	@RequestMapping("/uploadfile")
	public @ResponseBody BudgetAllocationResultBean uploadFile(MultipartFile file) throws CustomException {
		BudgetAllocationResultBean budgetAllocationResultBean = new BudgetAllocationResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					budgetAllocationService.uploadFile(file);
					budgetAllocationResultBean.setSuccess(true);
				} else {
					budgetAllocationResultBean.setSuccess(false);
					System.out.println("Not a valid file format");
				}

			} else {
				budgetAllocationResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return budgetAllocationResultBean;
	}
}
