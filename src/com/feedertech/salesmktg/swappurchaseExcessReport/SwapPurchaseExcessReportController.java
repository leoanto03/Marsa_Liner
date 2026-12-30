package com.feedertech.salesmktg.swappurchaseExcessReport;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.disbursementInvoice.ProvisionalAllocationBean;
import com.feedertech.finance.invoice.dfPendingPurchaseInvoice.DfPendingPurchaseGIBean;

@RestController
@RequestMapping(value="app/swapPurchaseExcessReport")
public class SwapPurchaseExcessReportController {

	@Autowired
	SwapPurchaseExcessReportService swapPurchaseExcess;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getInvoiceList")
	public @ResponseBody SwapPurchaseExcessReportResultBean getexcessSwapInvList() {
		SwapPurchaseExcessReportResultBean rBean = new SwapPurchaseExcessReportResultBean();
		try {
			rBean = swapPurchaseExcess.getexcessSwapInvList();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/getSearchList")
	public @ResponseBody SwapPurchaseExcessReportResultBean searchList(@RequestBody SwapPurchaseExcessReportBean objBean) throws Exception{
		SwapPurchaseExcessReportResultBean rBean = new SwapPurchaseExcessReportResultBean();
		try {
			rBean = swapPurchaseExcess.getSearchList(objBean);
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3808","","Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}
	
	@RequestMapping("/getdfviewList")
	public @ResponseBody DfPendingPurchaseGIBean getdfviewList(@RequestParam ("seaId") String seaId,@RequestParam ("swapId") String swapId,@RequestParam ("cycle") String cyc) throws Exception {
		DfPendingPurchaseGIBean objBean = new DfPendingPurchaseGIBean();
		try {
		objBean = swapPurchaseExcess.getdfviewList(seaId,swapId,cyc);
		} catch(Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}
	
	@RequestMapping("/getAllocateCharges")
	public @ResponseBody List<ProvisionalAllocationBean> getAllocateCharges(@RequestParam ("seaId") String seaId,@RequestParam ("swapId") String swapId,@RequestParam ("cycle") String cyc,@RequestParam ("voyage") String voyage) throws CustomException {
		List<ProvisionalAllocationBean> chargesList = new ArrayList<>();
		try {
			chargesList=swapPurchaseExcess.getAllocateCharges(seaId,swapId,cyc,voyage);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return chargesList;
	}
	
	@RequestMapping("/updatePiano")
	public @ResponseBody SwapPurchaseExcessReportResultBean updatePiano(@RequestBody DfPendingPurchaseGIBean objBean) throws CustomException {
		SwapPurchaseExcessReportResultBean rbean = new SwapPurchaseExcessReportResultBean();
		try {
			rbean=swapPurchaseExcess.updatePiano(objBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping("/getPartnersList")
	public @ResponseBody List<SelectivityBean> getPartnersList() {
		List<SelectivityBean> rbean = new ArrayList<>();
		try {
			rbean = swapPurchaseExcess.getPartnersList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping("/excelExport")
	public @ResponseBody SwapPurchaseExcessReportResultBean excessExport(@RequestBody SwapPurchaseExcessReportBean objBean) throws Exception{
		SwapPurchaseExcessReportResultBean rBean = new SwapPurchaseExcessReportResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			rBean.setMessage(swapPurchaseExcess.excessExport(objBean, ConfigurationProps.exportFilesPath, number));
			
			if(rBean.getMessage().equalsIgnoreCase("")) {
			rBean.setFilePath(ConfigurationProps.exportFilesPath);
			rBean.setFileName("Swap_Purchase_Excess_" + number + ".xlsx");
			rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3808","","Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}
}

