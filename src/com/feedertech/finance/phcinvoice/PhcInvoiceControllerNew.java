package com.feedertech.finance.phcinvoice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.phcinvoicenew.PHCFilterBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewResultBean;

@RestController
@RequestMapping(value = "app/phc")
public class PhcInvoiceControllerNew {

	@Autowired
	private PHCInvoiceServiceNew objPhcInvoiceServiceNew;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/vwPendingBlList")
	public  List<PHCInvoiceBeanNew> viewPhcPendingList(@RequestBody PHCFilterBean objPHCInvoiceBean) throws CustomException {
		List<PHCInvoiceBeanNew> lPendingPhcToBl = new ArrayList<PHCInvoiceBeanNew>();
		lPendingPhcToBl = objPhcInvoiceServiceNew.viewPendingPhcToInvoiceList(objPHCInvoiceBean,"M");
			try {
				auditLogDao.auditLogForInsertList(new Object(), "F0410", "", "View");
			} catch (Exception e) {
				e.printStackTrace();
			}
		return lPendingPhcToBl;
	}
	
	@RequestMapping("/getPhcDetailBasedBil")
	public  PHCInvoiceNewResultBean viewPhcPendingList(@RequestParam("blNo") String blNo,@RequestParam("flag") String flag,@RequestParam("bookdtlid") String bookdtlid,@RequestParam("slNo") String slNo,@RequestParam("pr") String pr,@RequestParam("sp") String sp) throws CustomException {
		PHCInvoiceNewResultBean objPhcInvoiceNewResultBean= objPhcInvoiceServiceNew.viewPhcDetail(blNo,Integer.valueOf(flag),bookdtlid,slNo,pr,sp,"M");
		return objPhcInvoiceNewResultBean;
	}
	
	
	@RequestMapping("/checkPayerBl")
	public  PHCInvoiceNewResultBean checkBlExistSame(@RequestParam("blNo") String blNo,@RequestParam("payer") String payer) throws CustomException {
		PHCInvoiceNewResultBean objPhcInvoiceNewResultBean=new PHCInvoiceNewResultBean();
		boolean isExist=objPhcInvoiceServiceNew.checkBlExistWthSamePayer(blNo,payer,null);
		objPhcInvoiceNewResultBean.setSuccess(isExist);
		return objPhcInvoiceNewResultBean;
	}
}
