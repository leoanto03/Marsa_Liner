package com.feedertech.finance.stackdischarge;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
@RestController
@RequestMapping(value = "app/stackdischarge")
public class StackDischargeController {
	@Autowired
	private StackDischargeService StackDischargeService;
	
	@Autowired
	AuditLogDAO auditLogDao;
 
	@RequestMapping("/searchlist")
	public @ResponseBody List<StackDischargeBean> SearchList(@RequestBody StackDischargeBean bean) {
		
		System.out.println("Get all list...");
		List<StackDischargeBean> list = new ArrayList<>();
		try {
			list = StackDischargeService.SearchList(bean);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3597", "", "SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return list;
	}
	@RequestMapping("/list")
	public @ResponseBody List<StackDischargeBean> List() {
		
		System.out.println("Get all list...");
		List<StackDischargeBean> list = new ArrayList<>();
		try {
			list = StackDischargeService.List();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3597", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return list;
	}
	@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
	public StackDischargeBean ExportExcel(@RequestBody StackDischargeBean reffbean) throws Exception {
	// TODO Auto-generated method stub
	try {

	List<StackDischargeBean> list=StackDischargeService.SearchList(reffbean);
	if (list.size() == 0) {
		StackDischargeBean bean=new StackDischargeBean();
	list.add(bean);
	}
	if (list.size() > 0) {
	String fileName = ConfigurationProps.exportFilesPath + "/StackDischarge.xls";
	System.out.println(fileName);
	WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
	//workbook.createSheet("Report", 0);
	WritableSheet excelSheet = workbook.createSheet("Report", 0);
	workbook.write();
	workbook.close();
	try (OutputStream os = new FileOutputStream(fileName)) {
	List<String> headers = Arrays.asList("ROTATION NUMBER","LINE CODE","Rev.Inv","Revenue","Cost","Difference");
	Context context = new Context();
	context.putVar("subLedger", list);
	SimpleExporter exporter = new SimpleExporter();

	exporter.gridExport(headers,list,"rotationnumber,linecode,revinv,revenue,cost,differenece", os);
	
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
			auditLogDao.auditLogForInsertList(new Object(), "F3597", "", "EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	return reffbean;

	}
}
