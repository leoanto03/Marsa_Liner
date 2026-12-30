package com.feedertech.danaos.budgetactuals;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.budgetallocation.BudgetAllocationBean;

@Controller
@RequestMapping(value = "app/budgetactuals")
public class BudgetActualsController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BudgetActualsController.class);

	@Autowired
	private BudgetActualsService budgetActualsService;

	@RequestMapping("/list")
	public @ResponseBody BudgetActualsResultBean getDanaosPurchaseInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		BudgetActualsResultBean budgetActualsResultBean = new BudgetActualsResultBean();

		try {
			budgetActualsResultBean.setBudgetActualsBeanList(budgetActualsService.getBudgetActualsList());
			budgetActualsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return budgetActualsResultBean;
	}

	@RequestMapping("/viewOld")
	public @ResponseBody BudgetActualsBean getBudgetAllocationDtl(@RequestBody BudgetActualsBean objBudgetActualsBean) throws CustomException,
			InterruptedException {
		BudgetActualsBean budgetActualsBean = null;

		try {
			System.out.println("budget actuals dtl" + objBudgetActualsBean.getDepartmentName() + "=" + objBudgetActualsBean.getBudgetDesc());
			budgetActualsBean = budgetActualsService.getBudgetAllocationDetails(objBudgetActualsBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return budgetActualsBean;
	}
	
	@RequestMapping("/view")
	public @ResponseBody BudgetAllocationBean getBudgetActuals(@RequestBody BudgetAllocationBean objBudgetAllocaitonBean) throws CustomException, InterruptedException {
		BudgetAllocationBean budgetAllocationBean = null;

		try {
			System.out.println("budget allocaiton dtl");
			budgetAllocationBean = budgetActualsService.getBudgetActuals(objBudgetAllocaitonBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return budgetAllocationBean;
	}

	@RequestMapping("/getVessel")
	public @ResponseBody List<BudgetActualsBean> getVesselList() throws CustomException {
		List<BudgetActualsBean> vesselList = new ArrayList<BudgetActualsBean>();

		try {
			vesselList = budgetActualsService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}

	@RequestMapping(value = "/exportExcel")
	public @ResponseBody BudgetActualsResultBean exportExcel(@RequestBody BudgetActualsBean objBudgetActualsBean, HttpServletRequest request,
			HttpServletRequest response) throws CustomException {
		BudgetActualsResultBean budgetActualsResultBean = new BudgetActualsResultBean();
		try {
			System.out.println("budget actual excel export=");
			String msg = budgetActualsService.excelExport(objBudgetActualsBean, ConfigurationProps.exportFilesPath + "/BudgetActuals.xls");
			budgetActualsResultBean.setSuccess(true);
			budgetActualsResultBean.setMessage(msg);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return budgetActualsResultBean;

	}
	
	
	@RequestMapping(value = "/budgetActualsExcelExport")
	public @ResponseBody BudgetActualsResultBean exportExcelBudgetVsActual(@RequestBody BudgetAllocationBean objBudgetAllocaitonBean, HttpServletRequest request,
			HttpServletRequest response) throws CustomException {
		BudgetActualsResultBean budgetActualsResultBean = new BudgetActualsResultBean();
		try {
			System.out.println("budget vs actual excel export");
			String msg = budgetActualsService.budgetActualsExcelExport(objBudgetAllocaitonBean, ConfigurationProps.exportFilesPath + "/BudgetActuals.xls");
			budgetActualsResultBean.setSuccess(true);
			budgetActualsResultBean.setMessage(msg);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return budgetActualsResultBean;

	}

}
