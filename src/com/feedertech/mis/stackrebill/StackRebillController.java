package com.feedertech.mis.stackrebill;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/stackrebil")
public class StackRebillController {
	@Autowired
	private StackRebillService StackRebillService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody List<StackRebillBean> getList(@RequestBody StackRebillBean list) throws CustomException {
		List<StackRebillBean> bean = new ArrayList<>();

		try {
			bean = StackRebillService.getList(list);

		} catch (Exception e) {

			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3603", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return bean;
	}

	@RequestMapping(value = "/pendinglist", method = RequestMethod.POST)
	public @ResponseBody List<StackRebillBean> getPendingList(@RequestBody StackRebillBean list) throws CustomException {
		List<StackRebillBean> bean = new ArrayList<>();

		try {
			bean = StackRebillService.getPendingList(list);

		} catch (Exception e) {

			throw new CustomException();
		}

		return bean;
	}

	@RequestMapping(value = "/saveremarks", method = RequestMethod.POST)
	public @ResponseBody StackRebillResultBean saveRemarks(@RequestBody StackRebillResultBean objChequeDepositCollectionBean, HttpServletRequest request,
			HttpServletResponse response) {
		StackRebillResultBean objresultBean = new StackRebillResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = StackRebillService.saveremarks(objChequeDepositCollectionBean, request, response);
			objresultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objresultBean;
	}

	@RequestMapping(value = "/excelExport", method = RequestMethod.POST)
	public @ResponseBody StackRebillBean ExportExcel(@RequestBody StackRebillBean reffbean) throws Exception {
		// TODO Auto-generated method stub
		try {

			List<StackRebillBean> list = StackRebillService.getList(reffbean);
			if (list.size() == 0) {
				StackRebillBean bean = new StackRebillBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/StackRebillReport.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				// workbook.createSheet("Report", 0);
				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("STACK USAGE ID","INVOICENO","Rebill Invoice No.", "POL", "POD", "FPOD", "CUSTOMER", "DISCHARGE DATE", "REQ FOR REV. REASON", "CREDITNOTE NO.",
							"CREDITNOTE.BC", "CREDITNOTE.TC",  "INVOICE.BC", "INVOICE.TC","Rebill Amount");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list,
							"stack_usage_id,invoice_no,stackInvoiceIdNew,pol,pod,fpod,cust,discharge_dt,req_for_reverse_reason,creditnote_no,cn_bc ,cn_tc ,inv_bc ,inv_tc,rebill_amount ", os);

				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3603", "", "EXPORT EXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return reffbean;

	}

}
