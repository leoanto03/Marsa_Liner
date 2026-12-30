package com.feedertech.salesmktg.vesselCharter;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Controller
@RequestMapping(value = "app/vesselcharter")
public class VesselCharterController {

	@Autowired
	private VesselCharterService vesselcharterservice;
	
	@Autowired
	ExportLogDAO exportdao;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/save")
	public @ResponseBody VesselCharterResultBean create(@RequestBody VesselCharterBean charterbean) throws CustomException {
		VesselCharterResultBean Bean = new VesselCharterResultBean();
		try {

			Bean = vesselcharterservice.chartersave(charterbean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return Bean;
	}

	@RequestMapping(value = "/getlist")
	public @ResponseBody VesselCharterBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		VesselCharterBean objBean = new VesselCharterBean();
		try {
			objBean.setVesselcharterbean(vesselcharterservice.getList(limit, offset));
			objBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objBean.setSuccess(false);
		}
		return objBean;
	}
	
	@RequestMapping(value = "/getPortMemolist")
	public @ResponseBody VesselCharterBean getPortMemolist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		VesselCharterBean objBean = new VesselCharterBean();
		try {
			objBean.setVesselcharterbean(vesselcharterservice.getPortMemolist(limit, offset));
			objBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objBean.setSuccess(false);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3740", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBean;
	}

	@RequestMapping(value = "/edit")
	public @ResponseBody VesselCharterBean getEdit(@RequestBody String charterid) throws Exception {
		VesselCharterBean bean = new VesselCharterBean();
		try {
			bean = vesselcharterservice.edit(charterid);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody VesselCharterResultBean Update(@RequestBody VesselCharterBean charterbean) throws CustomException {

		VesselCharterResultBean bean = new VesselCharterResultBean();
		try {

			bean = vesselcharterservice.update(charterbean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody String charterid) throws CustomException {

		boolean isdeleted = false;
		try {
			isdeleted = vesselcharterservice.delete(charterid);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;
	}
	
	
	@RequestMapping(value = "/deletePortMemo")
	public @ResponseBody boolean deletePortMemo(@RequestBody Integer portMemoId) throws CustomException {

		boolean isdeleted = false;
		try {
			isdeleted = vesselcharterservice.deletePortMemo(portMemoId);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;
	}
	
	
	@RequestMapping("/uploadfile")
	public @ResponseBody VesselCharterResultBean uploadFile(MultipartFile file) throws CustomException {
		VesselCharterResultBean vesselresultbean = new VesselCharterResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = vesselcharterservice.uploadFile(file);

					if (message.contains("uploaded successfully!")) {
						vesselresultbean.setSuccess(true);
					} else {
						vesselresultbean.setSuccess(false);
					}

					vesselresultbean.setMessage(message);
				} else {
					vesselresultbean.setSuccess(false);
					message = "Not a valid file format";
					vesselresultbean.setMessage(message);
				}

			} else {
				vesselresultbean.setMessage("Not a valid file Content");
				vesselresultbean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			vesselresultbean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
		}
		return vesselresultbean;
	}
	
	
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody VesselCharterBean ExportExcel(@RequestBody VesselCharterBean reffbean) throws Exception {
		
		String Formcode = "F3740";
		String Exporttype=".xls";
		String ExportName="VesselCharter";
		
		try {

			List<VesselCharterBean> list = vesselcharterservice.getExceldetail(reffbean);
			if (list.size() == 0) {
				VesselCharterBean bean = new VesselCharterBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/VesselCharterHire.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));

				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Vessel Name", "Charter From Date", "Charter To Date", "Charter Amount");
					Context context = new Context();
					context.putVar("VesselCharter", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list, "vesselCode,charterfromdate,chartertodate,charteramount", os);

				} catch (Exception e) {
				}
			}
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return reffbean;

	}
	
	@RequestMapping("/viewReport")
	public @ResponseBody VesselCharterResultBean viewReport(@RequestBody VesselCharterBean bean) throws CustomException {
		VesselCharterResultBean objBean = new VesselCharterResultBean();
		try {
			objBean.setlVesselCharterBean(vesselcharterservice.viewReport(bean));
			
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	
	// port memo 
	
	
	@RequestMapping("/portMemoUploadfile")
	public @ResponseBody VesselCharterResultBean portMemoUploadfile(MultipartFile file) throws CustomException {
		VesselCharterResultBean vesselresultbean = new VesselCharterResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = vesselcharterservice.portMemoUploadfile(file);

					if (message.contains("uploaded successfully!")) {
						vesselresultbean.setSuccess(true);
					} else {
						vesselresultbean.setSuccess(false);
					}

					vesselresultbean.setMessage(message);
				} else {
					vesselresultbean.setSuccess(false);
					message = "Not a valid file format";
					vesselresultbean.setMessage(message);
				}

			} else {
				vesselresultbean.setMessage("Not a valid file Content");
				vesselresultbean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			vesselresultbean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
		}
		return vesselresultbean;
	}
	
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportExcel(@RequestBody VesselCharterBean vesselPerf, HttpServletRequest request,HttpServletResponse response) {
		boolean isSuccess = false;
		try {

			isSuccess = vesselcharterservice.exportExcel(ConfigurationProps.exportFilesPath, vesselPerf);
		}catch(Exception e){
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/generateExcelnew", method = RequestMethod.POST)
	public @ResponseBody VesselCharterResultBean exportExcel(@RequestBody VesselCharterBean reffbean) throws Exception {
		VesselCharterResultBean bean = new VesselCharterResultBean();
		try {
			vesselcharterservice.excellexport(ConfigurationProps.exportFilesPath, null,reffbean);
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("/getvesselapproval")
	public @ResponseBody VesselCharterResultBean getVesselApproval() throws Exception {
		VesselCharterResultBean charterbean = new VesselCharterResultBean();

		try {

			charterbean.setsDays(CommonUtil.getDaysListNew());
			charterbean.setsMonths(CommonUtil.getMonthsList5Years());
			charterbean.setPeriodTypes(CommonUtil.getPeriodTypes());

			charterbean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return charterbean;
	}
	
	
	
	@RequestMapping("/loadList")
	public @ResponseBody VesselCharterResultBean loadList(@RequestBody VesselCharterBean vesselcharterbean) throws Exception {
		VesselCharterResultBean charterbean = new VesselCharterResultBean();

		try {
			charterbean = vesselcharterservice.loadList(vesselcharterbean);

			charterbean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return charterbean;
	}

	@RequestMapping("/charterhiredetailsave")
	public @ResponseBody VesselCharterResultBean charterhiresave(@RequestBody VesselCharterBean charterbean) throws CustomException {
		VesselCharterResultBean Bean = new VesselCharterResultBean();
		try {

			Bean = vesselcharterservice.charterhiresave(charterbean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return Bean;
	}

	@RequestMapping(value = "/getcharterdetaillist")
	public @ResponseBody VesselCharterBean getCharterDetaillist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		VesselCharterBean objBean = new VesselCharterBean();
		try {
			objBean.setVesselcharterbean(vesselcharterservice.getCharterDetaillist(limit, offset));
			objBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objBean.setSuccess(false);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3743", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBean;
	}

	@RequestMapping(value = "/editdetail")
	public @ResponseBody VesselCharterBean getEditCharterDetaillist(@RequestBody String charterid) throws Exception {
		VesselCharterBean bean = new VesselCharterBean();
		try {
			bean = vesselcharterservice.getEditCharterDetaillist(charterid);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@RequestMapping(value = "/updatedetail")
	public @ResponseBody VesselCharterResultBean UpdateCharterDetaillist(@RequestBody VesselCharterBean charterbean) throws CustomException {

		VesselCharterResultBean bean = new VesselCharterResultBean();
		try {

			bean = vesselcharterservice.UpdateCharterDetaillist(charterbean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@RequestMapping(value = "/deletedetail")
	public @ResponseBody boolean deleteCharterDetaillist(@RequestBody String charterid) throws CustomException {

		boolean isdeleted = false;
		try {
			isdeleted = vesselcharterservice.deleteCharterDetaillist(charterid);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;
	}

}
