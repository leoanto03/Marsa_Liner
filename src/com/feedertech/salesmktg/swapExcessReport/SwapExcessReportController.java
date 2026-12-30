package com.feedertech.salesmktg.swapExcessReport;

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

@RestController
@RequestMapping(value="app/swapExcessReport")
public class SwapExcessReportController {
	
	@Autowired
	SwapExcessReportService swapExcess;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/excessList")
	public @ResponseBody SwapExcessReportResultBean excessList(@RequestBody SwapExcessReportBean objBean) throws Exception{
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		try {
			rBean = swapExcess.excessList(objBean);
			rBean.setSuccess(true);
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3771","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}
	
	
	@RequestMapping("/excessExport")
	public @ResponseBody SwapExcessReportResultBean excessExport(@RequestBody SwapExcessReportBean objBean) throws Exception{
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			rBean.setMessage(swapExcess.excessExport(objBean, ConfigurationProps.exportFilesPath, number));
			
			if(rBean.getMessage().equalsIgnoreCase("")) {
			rBean.setFilePath(ConfigurationProps.exportFilesPath);
			rBean.setFileName("Swap_Excess_Rate_Report" + number + ".xlsx");
			rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3771","","Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}
	
	@RequestMapping("/getInvoiceList")
	public @ResponseBody SwapExcessReportResultBean getexcessSwapInvList() {
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		try {
			rBean = swapExcess.getexcessSwapInvList();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/excessJv")
	public @ResponseBody SwapExcessReportResultBean excessJv(@RequestBody SwapExcessReportBean objBean) throws Exception{
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		try {
			rBean = swapExcess.excessJv(objBean);
			//rBean.setSuccess(true);
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3771","","Excess Jv");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}
	
	@RequestMapping("/getDataForInv")
	public @ResponseBody SwapExcessReportResultBean getDataForInv(@RequestParam ("seaId") String seaId,@RequestParam ("swapId") String swapId,@RequestParam ("cycle") String cyc) {
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		try {
			rBean = swapExcess.getDataForInv(seaId,swapId,cyc);			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/getExchangeRate")
	public @ResponseBody SwapExcessReportResultBean getExchangeRate(@RequestParam ("currency") String currency,@RequestParam ("date") String invDate) {
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		try {
			rBean = swapExcess.getExchangeRate(currency,invDate);			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/saveGI")
	public @ResponseBody SwapExcessReportResultBean saveGI(@RequestBody SwapExcessReportBean objBean) {
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		try {
			rBean = swapExcess.saveGI(objBean);			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/saveDraft")
	public @ResponseBody SwapExcessReportResultBean saveDraft(@RequestBody SwapExcessReportBean objBean) {
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		try {
			rBean = swapExcess.saveDraft(objBean);			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/getDataForApproval")
	public @ResponseBody SwapExcessReportResultBean getDataForApproval(@RequestParam ("seaId") String seaId) {
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		try {
			rBean = swapExcess.getDataForApproval(seaId);			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/getSearchList")
	public @ResponseBody SwapExcessReportResultBean searchList(@RequestBody SwapExcessReportBean objBean) throws Exception{
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		try {
			rBean = swapExcess.getSearchList(objBean);
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3784","","Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}
	
	@RequestMapping("/getCustomerList")
	public @ResponseBody List<SelectivityBean> getCustomerList() {
		List<SelectivityBean> rbean = new ArrayList<>();
		try {
			rbean = swapExcess.getCustomerList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping("/excessExportInvoice")
	public @ResponseBody SwapExcessReportResultBean excessExportInvoice(@RequestBody SwapExcessReportBean objBean) throws Exception{
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			rBean.setMessage(swapExcess.excessExportInvoice(objBean, ConfigurationProps.exportFilesPath, number));
			
			if(rBean.getMessage().equalsIgnoreCase("")) {
			rBean.setFilePath(ConfigurationProps.exportFilesPath);
			rBean.setFileName("Swap_Excess_Pending_invoice_" + number + ".xlsx");
			rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3784","","Excel Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}

}
