package com.feedertech.common.excel.importexport;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class ExcelImportExportServiceImpl implements ExcelImportExportService {

	@Autowired
	ServletContext context;

	@Override
	public ReportResultBean mapXmlandExcelColumn(Row row, List<ExcelReportHeaderBean> hdrList, Class cls) {
		// TODO Auto-generated method stub
		Object beanObject = null;
		ReportResultBean reportRB = new ReportResultBean();
		try {
			beanObject = cls.newInstance();
			List<String> errorList = new ArrayList<String>();
			for (ExcelReportHeaderBean excelHeader : hdrList) {
				String message = null;
				Cell cell = row.getCell((short) excelHeader.getColumnIndex());
				boolean isValid = cellTypeValidation(cell, excelHeader.getCellType());
				if (isValid && excelHeader.getIsMandatory()) {
					isValid = cellDataValidation(cell, excelHeader.getCellType());
					if (!isValid) {
						message = "Row - " + (row.getRowNum()+1) + ", Column - " + (excelHeader.getColumnIndex() + 1) + " - Cell is Mandatory.";
					}
				} else {
					message = "Row - " + (row.getRowNum()+1) + ", Column - " + (excelHeader.getColumnIndex() + 1) + " - Cell Type should be " + excelHeader.getCellType() + ".";
				}
				if (isValid) {
					Object valueObject = getCellValue(cell, excelHeader.getCellType());
					message = setValueFromCellToBean(beanObject, valueObject, excelHeader.getProperty());
					if (message != null && !message.isEmpty()) {
						message = "Row - " + (row.getRowNum()+1) + ", Column - " + (excelHeader.getColumnIndex() + 1) + " - " + message;
					}
				}
				if (message != null && !message.isEmpty()) {
					errorList.add(message);
				}
			}
			if (errorList != null && errorList.size() > 0) {
				reportRB.setSuccess(false);
				reportRB.setErrorList(errorList);
			} else {
				reportRB.setSuccess(true);
				reportRB.setResult(beanObject);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportRB;
	}

	private boolean cellTypeValidation(Cell cell, String cellType) {
		boolean isValid = false;
		try {
			if(cell!= null){
				switch (cellType) {
				case XmlDomParserForExcel.CELL_TYPE_STRING:
					cell.getStringCellValue();
					isValid = true;
					break;
				case XmlDomParserForExcel.CELL_TYPE_NUMERIC:
					cell.getNumericCellValue();
					isValid = true;
					break;
				case XmlDomParserForExcel.CELL_TYPE_INTEGER:
					cell.getNumericCellValue();
					isValid = true;
					break;
				}
			}else{
				isValid = true;
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return isValid;
	}

	private boolean cellDataValidation(Cell cell, String cellType) {
		boolean isValid = false;
		try {
			if (cell != null) {
				switch (cellType) {
				case XmlDomParserForExcel.CELL_TYPE_STRING:
					String stringValue = cell.getStringCellValue();
					if (stringValue != null && !stringValue.trim().isEmpty()) {
						isValid = true;
					}
					break;
				case XmlDomParserForExcel.CELL_TYPE_NUMERIC:
					Double doubleValue = cell.getNumericCellValue();
					if (doubleValue != null && doubleValue != 0) {
						isValid = true;
					}
					break;
				case XmlDomParserForExcel.CELL_TYPE_INTEGER:
					Integer intValue = Double.valueOf((cell.getNumericCellValue())).intValue();
					if (intValue != null && intValue != 0) {
						isValid = true;
					}
					break;
				}
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return isValid;
	}

	private Object getCellValue(Cell cell, String cellType) {
		Object object = null;
		try {
			if (cell != null) {
				switch (cellType) {
				case XmlDomParserForExcel.CELL_TYPE_STRING:
					object = cell.getStringCellValue();
					break;
				case XmlDomParserForExcel.CELL_TYPE_NUMERIC:
					object = cell.getNumericCellValue();
					break;
				case XmlDomParserForExcel.CELL_TYPE_INTEGER:
					object = Double.valueOf((cell.getNumericCellValue())).intValue();
					break;
				}
			}
		} catch (Exception ex) {

		}
		return object;
	}

	private String setValueFromCellToBean(Object beanObject, Object valueObject, String beanProperty) {
		Method[] methods = beanObject.getClass().getMethods();
		String message = null;
		for (Method method : methods) {
			String propertyName = null;
			if (method.getName().startsWith("set")) {
				propertyName = method.getName().replace("set", "");
			} else if (method.getName().startsWith("is")) {
				propertyName = method.getName().replace("is", "");
			}
			if (beanProperty.equalsIgnoreCase(propertyName)) {
				Object[] paramValues = new Object[1];
				paramValues[0] = valueObject;
				try {
					method.invoke(beanObject, paramValues);
				} catch (IllegalAccessException e) {
					e.printStackTrace();
				} catch (IllegalArgumentException e) {
					message = beanProperty + " - Property Type mismatch in Xml and Bean.";
				} catch (InvocationTargetException e) {
					message = beanProperty + " - Can't find setter method in bean";
				}
				break;
			}
		}
		return message;
	}

	@Override
	public List<ExcelReportHeaderBean> getReportHeaderList(String xmlName) {
		List<ExcelReportHeaderBean> hdrList = null;
		try {
			hdrList = XmlDomParserForExcel.getReportHeader(context, xmlName);
		} catch (Exception ex) {

		}
		return hdrList;
	}

}
