package com.feedertech.finance.tracking;


import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;


@Controller
@RequestMapping(value ="app/userList")
public class ListController {
	private final static Logger LOGGER = LoggerFactory.getLogger(ListDaoImpl.class);

	@Autowired
	private ListService ListService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/searchlist")
	public @ResponseBody ListResultBean getList(@RequestBody ListBean invoicelist) throws CustomException, InterruptedException {
		ListResultBean resultBean = new ListResultBean();

	
			try {
				resultBean.setListBean(ListService.getList(invoicelist));
				resultBean.setSuccess(true);
			} catch (Exception e) {
				LOGGER.error("Error", e);
				throw new CustomException();
			}
			
			finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3710", "", "Search");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		
		return resultBean;
	}
	
	@RequestMapping("/gllist")
	public @ResponseBody ListResultBean gllist(@RequestBody ListBean invoicelist) throws CustomException, InterruptedException {
		ListResultBean resultBean = new ListResultBean();

	
			try {
				resultBean.setGllistBean(ListService.gllist(invoicelist));
				resultBean.setSuccess(true);
			} catch (Exception e) {
				LOGGER.error("Error", e);
				throw new CustomException();
			}
			

			finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3710", "", "Search");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		
		return resultBean;
	}
	
	@RequestMapping("/gllist1")
	public @ResponseBody ListResultBean gllist1(@RequestBody ListBean invoicelist) throws CustomException, InterruptedException {
		ListResultBean resultBean = new ListResultBean();

	
			try {
				resultBean.setGllistBean(ListService.gllist1(invoicelist));
				resultBean.setSuccess(true);
			} catch (Exception e) {
				LOGGER.error("Error", e);
				throw new CustomException();
			}
			
			finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3710", "", "Search");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		
		return resultBean;
	}
	
	
	
	@RequestMapping(value = "/excel", method = RequestMethod.POST)
	public @ResponseBody ListBean ExportExcel(@RequestBody ListBean reffbean) throws Exception {
	// TODO Auto-generated method stub
	try {

	List<ListBean> list=ListService.gllist(reffbean);
	if (list.size() == 0) {
		ListBean bean=new ListBean();
	list.add(bean);
	}
	if (list.size() > 0) {
	String fileName = ConfigurationProps.exportFilesPath + "/GLDetails.xls";
	System.out.println(fileName);
	WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
	//workbook.createSheet("Report", 0);
	WritableSheet excelSheet = workbook.createSheet("Report", 0);
	workbook.write();
	workbook.close();
	try (OutputStream os = new FileOutputStream(fileName)) {
	List<String> headers = Arrays.asList("Particulars","Date","Account Head	","Sub Group Name","Sub Account Name"
			,"Credit","Debit","Company Name");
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
	
	finally {
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3710", "", "Export Excel");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	return reffbean;

	}
	
	@RequestMapping(value = "/excel1", method = RequestMethod.POST)
	public @ResponseBody ListBean ExportExcel1(@RequestBody ListBean reffbean) throws Exception {
	// TODO Auto-generated method stub
	try {

	List<ListBean> list=ListService.gllist1(reffbean);
	if (list.size() == 0) {
		ListBean bean=new ListBean();
	list.add(bean);
	}
	if (list.size() > 0) {
	String fileName = ConfigurationProps.exportFilesPath + "/GLDetails.xls";
	System.out.println(fileName);
	WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
	//workbook.createSheet("Report", 0);
	WritableSheet excelSheet = workbook.createSheet("Report", 0);
	workbook.write();
	workbook.close();
	try (OutputStream os = new FileOutputStream(fileName)) {
	List<String> headers = Arrays.asList("LEDEGR DATE","ACCOUNT HEAD","A/C HEAD NAME","PARTICULARS","DEBIT","CREDIT"
			,"SUB GROUP CODE","CURRENCY","EX RATE","LOCAL DT","LOCAL CR","SL NO","COMPANY CODE","SHORT NAME","COMPANY NAME","SUB A/C CODE","SUPPLIER","VENDOR NAME","CUSTOMER","PAYER NAME","MLO NAME","PARTY INV NO","PARTY INV DT","VOYAGE","VESSEL","VESSEL NAME","SECTOR","SECTOR NAME","NARRATION","PORT CODE","AGENT","ALLOCATED TO","ALLOCATED TO2");
	Context context = new Context();
	context.putVar("subLedger", list);
	SimpleExporter exporter = new SimpleExporter();

	exporter.gridExport(headers,list,"ledger_dt,account_head,acct_head_name,particulars,debit, "
			+ "credit,sub_group_code,currency_code,conversion_rate,local_debit,local_credit,sl_no,company_code,short_name,company_name,sub_account_code,supplier_code,vendor_name,customer_code,payer_name,mlo_name,party_inv_no,party_inv_dt,voyage_code,vessel_code,vessel_name,sector_code,sector_name,narration,port_code,agent_code,allocated_to,allocated_to2", os);
	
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
	
	finally {
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3710", "", "Export Excel");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	return reffbean;

	}
	
//	@RequestMapping(value = "/invoicemovetodraft", method = RequestMethod.POST)
//	public @ResponseBody UserMasterResultBean invoicemovetodraft(@RequestBody ListBean invoiceDraft)
//			throws Exception {
//		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
//		boolean isSuccess=userMasterService.invoicemovetodraft(invoiceDraft) ;
//		objUserMasterResultBean.setSuccess(isSuccess);
//		return objUserMasterResultBean;
//	}
	
}
