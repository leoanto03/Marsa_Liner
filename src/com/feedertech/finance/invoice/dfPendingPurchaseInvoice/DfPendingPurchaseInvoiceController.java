package com.feedertech.finance.invoice.dfPendingPurchaseInvoice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.disbursementInvoice.ProvisionalAllocationBean;
import com.feedertech.finance.invoice.dfInvoice.copy.DfInvoiceBean;

@RestController
@RequestMapping(value = "app/dfPurchaseinvoice")
public class DfPendingPurchaseInvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(DfInvoiceController.class);

	@Autowired
	private DfPendingPurchaseInvoiceService invoiceService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/dfPendingInvoiceGenerateNewlist")
	public @ResponseBody DfPendingPurchaseInvoiceResultBean dfPendingInvoiceGenerateNewlist( ) throws Exception {
		DfPendingPurchaseInvoiceResultBean invoiceResultBean = new DfPendingPurchaseInvoiceResultBean();
		try {
		invoiceResultBean.setInvoiceGenerateList(invoiceService.dfPendingInvoiceGenerateNewlist() );
		invoiceResultBean.setSuccess(true);
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3790","","View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return invoiceResultBean;
	}
	
	@RequestMapping("/getdfviewList")
	public @ResponseBody DfPendingPurchaseGIBean getdfviewList(@RequestParam ("quotNo") String  quotation, @RequestParam ("quotType") String  qType,@RequestParam ("supplier") String  supplier, @RequestParam ("voyage") String  voyage) throws Exception {
		DfPendingPurchaseGIBean objBean = new DfPendingPurchaseGIBean();
		try {
		objBean = invoiceService.getdfviewList(quotation,qType,supplier,voyage);
		} catch(Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}
	
	@RequestMapping("/getAllocateCharges")
	public @ResponseBody List<ProvisionalAllocationBean> getAllocateCharges(@RequestParam ("quotNo") String  quotation, @RequestParam ("quotType") String  qType,@RequestParam ("supplier") String  supplier, @RequestParam ("voyage") String  voyage) throws CustomException {
		List<ProvisionalAllocationBean> chargesList = new ArrayList<>();
		try {
			chargesList=invoiceService.getAllocateCharges(quotation,qType,supplier,voyage);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return chargesList;
	}
	
	@RequestMapping("/updatePiano")
	public @ResponseBody DfPendingPurchaseInvoiceResultBean updatePiano(@RequestBody DfPendingPurchaseGIBean objBean) throws CustomException {
		DfPendingPurchaseInvoiceResultBean rbean = new DfPendingPurchaseInvoiceResultBean();
		try {
			rbean=invoiceService.updatePiano(objBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping("/dfFilterInvoiceGeneratelist")
	public @ResponseBody DfPendingPurchaseInvoiceResultBean dfPendingInvoiceGeneratelist(@RequestBody DfInvoiceBean objBean) throws Exception {
		DfPendingPurchaseInvoiceResultBean invoiceResultBean = new DfPendingPurchaseInvoiceResultBean();
		invoiceResultBean.setInvoiceGenerateList(invoiceService.dfPendingInvoiceGeneratelist(objBean) );
		invoiceResultBean.setSuccess(true);
		return invoiceResultBean;
	}
}
