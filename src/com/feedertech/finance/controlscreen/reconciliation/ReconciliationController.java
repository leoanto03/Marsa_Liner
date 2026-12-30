package com.feedertech.finance.controlscreen.reconciliation;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/reconciliation")
public class ReconciliationController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ReconciliationController.class);

	@Autowired
	ReconciliationService reconciliationService;
	
	@RequestMapping("/getList")
	public @ResponseBody Reconciliation getList(@RequestBody Reconciliation reconciliation) throws CustomException {
		Reconciliation objReconciliation = new Reconciliation();
		List<Reconciliation> reconciliationList = new ArrayList<Reconciliation>();
		try {
			reconciliationList = reconciliationService.getList(reconciliation);
			objReconciliation.setReconciliationList(reconciliationList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objReconciliation;
	}
	
	@RequestMapping("/save")
	public @ResponseBody boolean saveCustomer(@RequestBody Reconciliation reconciliation) throws Exception {
		boolean isSaved = false;
		try {
			isSaved = reconciliationService.save(reconciliation);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSaved;
	}
	
}