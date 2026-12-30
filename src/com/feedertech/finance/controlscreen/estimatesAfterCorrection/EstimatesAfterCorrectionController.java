package com.feedertech.finance.controlscreen.estimatesAfterCorrection;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceDtlBean;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.tariffTicketRequest.TariffRequestBean;

import jxl.write.WritableWorkbook;

@RestController
@RequestMapping(value = "app/estimatesAfterCorrection")
public class EstimatesAfterCorrectionController {
	
	@Autowired
	private EstimatesAfterCorrectionService estimatesService;
	
	@RequestMapping("/list")
	public List<EstimatesAfterCorrectionBean> getList(@RequestParam String voyage, @RequestParam String port, @RequestParam String accountHead, @RequestParam int limit, @RequestParam int offset) {
		List<EstimatesAfterCorrectionBean> list = new ArrayList<>();
		try {
			
			list = estimatesService.getList(voyage, port, accountHead, limit, offset);
			
		} catch (Exception e) {
			System.out.println("ADDED LOG : ERROR WHILE FETHING LIST");
			e.printStackTrace();
		}
		
		return list;
	}
	
	
	@RequestMapping("/exportExcelReport")
	public List<EstimatesAfterCorrectionBean> getexportExcelReport(@RequestParam String voyage, @RequestParam String port, @RequestParam String accountHead, @RequestParam int limit, @RequestParam int offset) {
		List<EstimatesAfterCorrectionBean> list = new ArrayList<>();
		String exportFilesPath=ConfigurationProps.exportFilesPath;
		try {
			
			list = estimatesService.getList(voyage, port, accountHead, limit, offset);
			
			if (list.size() > 0) {
				String fName = "/estimatesAfterCorrectionReport.xls";
				 String fileName = exportFilesPath + fName;
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Sheet1", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("VOYAGE","PORT","PORTSEQUENCE","ACCOUNTHEAD CODE","ACCOUNTHEAD NAME","ESTIMATE AMOUNT","CORRECTED ESTIMATE AMOUNT","DIFFERENCE","REASON","STATUS","APPROVE DATE","JOURNAL NO.");
					Context context = new Context();
					context.putVar("list", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers,list,"voyage,port,portSequence,accountHeadCode,accountHeadName,estAmount,corrEstAmount,difference,reason,status,approvedDate,journalNo", os);
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
		} catch (Exception e) {
			System.out.println("ADDED LOG : ERROR WHILE FETHING LIST");
			e.printStackTrace();
		}
		
		return list;
	}
	
	@RequestMapping("/getChargeDifference")
	public CommonUtilityBean getChargeDifference(@RequestParam String voyage, @RequestParam String port, @RequestParam String accountHead) {
		CommonUtilityBean responseBean = new CommonUtilityBean();
		try {
			
			estimatesService.getChargeDifference(voyage, port, accountHead);
			responseBean.setSuccess(true);
			
		} catch(Exception e) {
			responseBean.setSuccess(false);
			e.printStackTrace();
		}
		
		return responseBean;
	}
	
	@RequestMapping("/approve")
	public CommonUtilityBean approve(@RequestBody Estimates obj) {
		CommonUtilityBean responseBean = new CommonUtilityBean();
		try {
			
			responseBean = estimatesService.approve(obj);
			responseBean.setSuccess(true);
			
		} catch(Exception e) {
			responseBean.setSuccess(false);
			e.printStackTrace();
		}
		
		return responseBean;
	}
	
	@RequestMapping("/deleteEntry")
	public CommonUtilityBean deleteEntry(@RequestParam int id) {
		CommonUtilityBean responseBean = new CommonUtilityBean();
		responseBean.setSuccess(true);
		try {
			estimatesService.deleteEntry(id);
		} catch(Exception e) {
			responseBean.setSuccess(false);
			e.printStackTrace();
		}
		
		return responseBean;
	} 

}
