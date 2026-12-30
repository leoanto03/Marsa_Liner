package com.feedertech.operations.report;

import java.util.Random;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/reports")
public class invoicesummaryreportController {
	
	@Autowired
	private invoicesummaryreportService reportsService;
	
	@Autowired
	ServletContext context;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	
	/*@RequestMapping(value ="/viewSubmitReport" , method = RequestMethod.POST)
	public @ResponseBody reports1ResultBean generateLoadingSummaryDetails(@RequestBody reports1Bean bean)
	      throws CustomException {
		reports1ResultBean objFinalLoadingSummaryResultBean = new reports1ResultBean();
		try {
			objFinalLoadingSummaryResultBean = reportsService.getViewLoadingSummary(bean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objFinalLoadingSummaryResultBean;
	}*/

	@RequestMapping("/generateExcelReport")
	public @ResponseBody invoicesummaryreportResultBean generateExcelReport(@RequestBody invoicesummaryreportBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		invoicesummaryreportResultBean objresultBean = new invoicesummaryreportResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			objRequestBean.setNumber(number);
			reportsService.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("MARSALINER-Invoice_Summary_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3708","","Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objresultBean;
	}
	
	
	/*@RequestMapping(value = "/generateExcelReport", method = RequestMethod.POST)
	public @ResponseBody invoicesummaryreportBean ExportExcel(@RequestBody invoicesummaryreportBean objRequestBean) throws Exception {
	// TODO Auto-generated method stub
	try {

	List<invoicesummaryreportBean> list=reportsService.getlist(objRequestBean); 
	
	if (list.size() == 0) {
		invoicesummaryreportBean bean=new invoicesummaryreportBean();
	list.add(bean);
	}
	if (list.size() > 0) {
	String fileName = ConfigurationProps.exportFilesPath + "/MARSALINER-Invoice_Summary_Report.xlsx";
	System.out.println(fileName);
	WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
	//workbook.createSheet("Report", 0);
	WritableSheet excelSheet = workbook.createSheet("Report", 0);
	workbook.write();
	workbook.close();
	try (OutputStream os = new FileOutputStream(fileName)) {
	List<String> headers = Arrays.asList("COMPANY CODE","COMPANY NAME","INVOICE","INVOICE DATE","CUSTOMER/CONSIGNEE NAME"
			,"PAYER CODE","PAYER NAME","SECTOR","SAILING DATE","FREIGHT VALUE","TOTAL INVOICE AMOUNT (TC)","CURRENCY","TOTAL INVOICE AMOUNT (USD)","TEUS","GST/VAT","RECEIPT DATE","CUSTOMER TYPE");
	Context context = new Context();
	context.putVar("subLedger", list);
	SimpleExporter exporter = new SimpleExporter();

	exporter.gridExport(headers,list,"particulars,glDate,accthead,subGroup, "
			+ "subAccountName,credit,debit,company", os);
	
	} catch (Exception e) {
	}
	}
	} catch (DataAccessException e) {
	e.printStackTrace();
	} catch (IOException e1) {
	e1.printStackTrace();
	} catch (WriteException e1) {
	e1.printStackTrace();
	}
	return objRequestBean;

	}*/
}

