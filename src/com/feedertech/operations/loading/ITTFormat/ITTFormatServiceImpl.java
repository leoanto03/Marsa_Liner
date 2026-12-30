package com.feedertech.operations.loading.ITTFormat;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Service
public class ITTFormatServiceImpl implements ITTFormatService {

	@Autowired
	ITTFormatDAO objITTFormatDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public ITTFormatResultBean uploadfile(MultipartFile file) {
		ITTFormatResultBean rbean = new ITTFormatResultBean();
		try {

			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;

			if (fileName.toLowerCase().endsWith("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.toLowerCase().endsWith("xls")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}
			String alertMsg = "";
			List<ITTFormatBean> list = new ArrayList<>();
			java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/M/yyyy");
			for (int rowCount = 2; rowCount <= sheet.getLastRowNum(); rowCount++) {
				ITTFormatBean bean = new ITTFormatBean();
				Row row = sheet.getRow(rowCount);
				Cell slno = row.getCell(0);
				if (slno == null) {
					bean.setSlno("");
				} else if (slno.getCellType() == 1) {
					bean.setSlno(checkNullValue(String.valueOf(slno.getStringCellValue())));
				} else if (slno.getCellType() == 0) {
					bean.setSlno(checkNullValue(String.valueOf(Math.round(slno.getNumericCellValue()))));
				}

				Cell date = row.getCell(1);
				if (date == null) {
					bean.setIttdate("");
				} else if (date.getCellType() == 1) {
					bean.setIttdate(checkNullValue(String.valueOf(date.getStringCellValue())));
				} else if (date.getCellType() == 0) {
					bean.setIttdate(formatter.format(date.getDateCellValue()));
				} else {
					alertMsg = " Date Format is Wrong. " + "Excel file cannot be uploaded.";
					rbean.setMessage(alertMsg);
					rbean.setSuccess(false);
					return rbean;
				}

				Cell linecode = row.getCell(2);
				if (linecode == null) {
					bean.setLineCode("");
				} else if (linecode.getCellType() == 1) {
					bean.setLineCode(checkNullValue(String.valueOf(linecode.getStringCellValue())));
				} else if (linecode.getCellType() == 0) {
					bean.setLineCode(checkNullValue(String.valueOf(Math.round(linecode.getNumericCellValue()))));
				}
				Cell stackCode = row.getCell(3);
				if (stackCode == null) {
					bean.setStackCode("");
				} else if (stackCode.getCellType() == 1) {
					bean.setStackCode(checkNullValue(String.valueOf(stackCode.getStringCellValue())));
				} else if (stackCode.getCellType() == 0) {
					bean.setStackCode(checkNullValue(String.valueOf(Math.round(stackCode.getNumericCellValue()))));
				}

				Cell containerNo = row.getCell(4);
				if (containerNo == null) {
					bean.setContainerNo("");
				} else if (containerNo.getCellType() == 1) {
					bean.setContainerNo(checkNullValue(String.valueOf(containerNo.getStringCellValue())));
				} else if (containerNo.getCellType() == 0) {
					bean.setContainerNo(checkNullValue(String.valueOf(Math.round(containerNo.getNumericCellValue()))));
				}
				Cell size = row.getCell(5);
				if (size == null) {
					bean.setSize("");
				} else if (size.getCellType() == 1) {
					bean.setSize(checkNullValue(String.valueOf(size.getStringCellValue())));
				} else if (size.getCellType() == 0) {
					bean.setSize(checkNullValue(String.valueOf(Math.round(size.getNumericCellValue()))));
				}

				Cell category = row.getCell(6);
				if (category == null) {
					bean.setCategory("");
				} else if (category.getCellType() == 1) {
					bean.setCategory(checkNullValue(String.valueOf(category.getStringCellValue())));
				} else if (category.getCellType() == 0) {
					bean.setCategory(checkNullValue(String.valueOf(Math.round(category.getNumericCellValue()))));
				}
				if (!checkNullValue(bean.getCategory()).isEmpty() && !bean.getCategory().equals("FULL") && !bean.getCategory().equals("MT")) {
					alertMsg = (rowCount + 1) + " " + bean.getCategory() + "  Category is Wrong . " + "Excel file cannot be uploaded.";
					rbean.setMessage(alertMsg);
					rbean.setSuccess(false);
					return rbean;
				}

				Cell itttype = row.getCell(7);
				if (itttype == null) {
					bean.setIttType("");
				} else if (itttype.getCellType() == 1) {
					bean.setIttType(checkNullValue(String.valueOf(itttype.getStringCellValue())));
				} else if (itttype.getCellType() == 0) {
					bean.setIttType(checkNullValue(String.valueOf(Math.round(itttype.getNumericCellValue()))));
				}

				Cell inboundcarrier = row.getCell(8);
				if (inboundcarrier == null) {
					bean.setInboundCarrier("");
				} else if (inboundcarrier.getCellType() == 1) {
					bean.setInboundCarrier(checkNullValue(String.valueOf(inboundcarrier.getStringCellValue())));
				} else if (inboundcarrier.getCellType() == 0) {
					bean.setInboundCarrier(checkNullValue(String.valueOf(Math.round(inboundcarrier.getNumericCellValue()))));
				}

				if (!checkNullValue(bean.getInboundCarrier()).isEmpty() && !objITTFormatDAO.checkVoyage(bean.getInboundCarrier())) {
					alertMsg = (rowCount + 1) + " " + bean.getInboundCarrier() + "  inbound carrier is Wrong .Please add system voyages";
					rbean.setMessage(alertMsg);
					rbean.setSuccess(false);
					return rbean;
				}

				Cell outboundcarrier = row.getCell(9);
				if (outboundcarrier == null) {
					bean.setOutboundCarrier("");
				} else if (outboundcarrier.getCellType() == 1) {
					bean.setOutboundCarrier(checkNullValue(String.valueOf(outboundcarrier.getStringCellValue())));
				} else if (outboundcarrier.getCellType() == 0) {
					bean.setOutboundCarrier(checkNullValue(String.valueOf(Math.round(outboundcarrier.getNumericCellValue()))));
				}
				if (!checkNullValue(bean.getOutboundCarrier()).isEmpty() && !objITTFormatDAO.checkVoyage(bean.getOutboundCarrier())) {
					alertMsg = (rowCount + 1) + " " + bean.getOutboundCarrier() + "  OutBound carrier is Wrong .Please add system voyage";
					rbean.setMessage(alertMsg);
					rbean.setSuccess(false);
					return rbean;
				}
				Cell accountof = row.getCell(10);
				if (accountof == null) {
					bean.setAccountof("");
				} else if (accountof.getCellType() == 1) {
					bean.setAccountof(checkNullValue(String.valueOf(accountof.getStringCellValue())));
				} else if (accountof.getCellType() == 0) {
					bean.setAccountof(checkNullValue(String.valueOf(Math.round(accountof.getNumericCellValue()))));
				}
				if (!checkNullValue(bean.getAccountof()).isEmpty() && !bean.getAccountof().toUpperCase().equals("MARSALINER") && !bean.getAccountof().toUpperCase().equals("IWS")
						&& !bean.getAccountof().toUpperCase().equals("JV") && !bean.getAccountof().toUpperCase().equals("DPW")) {
					alertMsg = (rowCount + 1) + " " + bean.getAccountof() + "  Account Of is Wrong . Account Of should be MARSALINER,IWS,JV or DPW";
					rbean.setMessage(alertMsg);
					rbean.setSuccess(false);
					return rbean;
				}
				list.add(bean);
			}
			rbean = objITTFormatDAO.insert(list, rbean);

		} catch (Exception e) {
			e.printStackTrace();
			rbean.setMessage("Unable to upload file.Please try again");
			rbean.setSuccess(false);
		}
		return rbean;

	}

	private String checkNullValue(String value) {
		try {

			if (value == null || value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}

	@Override
	public List<ITTFormatBean> list(ITTFormatBean bean) {
		// TODO Auto-generated method stub
		return objITTFormatDAO.list(bean);
	}

	@Override
	public ITTFormatResultBean bulkDelete(List<ITTFormatBean> littformatBean) {
		return objITTFormatDAO.bulkDelete(littformatBean);
	}

	@Override
	public void excellexport(ITTFormatBean bean, String filepath, String fileNme) {

		String Formcode = "F3522";
		String Exporttype=".XLS";
		String ExportName="ITT_EXCEL";
		try {
			List<ITTFormatBean> list = objITTFormatDAO.list(bean);
			if (list == null || list.size() == 0) {
				ITTFormatBean lbean = new ITTFormatBean();
				list.add(lbean);
			}
			if (list.size() > 0) {
				String fName = "/" + fileNme + ".xlsx";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();

				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Sr. No", "Date", "Line Code", "Stack Code", "Container no", "Size", "Category", "ITT_Type", "Inbound Carrier",
							"Outbound Carrier", "Account Of");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "slno,ittdate,lineCode,stackCode,containerNo," + "size,category,ittType,inboundCarrier,outboundCarrier,accountof", os);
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

	}
}
