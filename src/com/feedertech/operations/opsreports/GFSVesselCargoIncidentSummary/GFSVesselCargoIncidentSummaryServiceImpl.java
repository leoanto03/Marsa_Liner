package com.feedertech.operations.opsreports.GFSVesselCargoIncidentSummary;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.operations.documentation.BillOfLaddingBean;
import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;

@Service
public class GFSVesselCargoIncidentSummaryServiceImpl implements GFSVesselCargoIncidentSummaryService {

	@Autowired
	GFSVesselCargoIncidentSummaryDAO gfsVesselCargoIncidentSummaryDAO;

	@Override
	public List<String> getCustomerList() {
		// TODO Auto-generated method stub
		return gfsVesselCargoIncidentSummaryDAO.getCustomerList();
	}

	@Override
	public List<GFSVesselCargoIncidentSummaryBean> getList(int limit, int offset) {
		// TODO Auto-generated method stub
		return gfsVesselCargoIncidentSummaryDAO.getList(limit, offset);
	}

	@Override
	public GFSVesselCargoIncidentSummaryResultBean save(GFSVesselCargoIncidentSummaryBean bean) {
		// TODO Auto-generated method stub
		return gfsVesselCargoIncidentSummaryDAO.save(bean);
	}

	@Override
	public GFSVesselCargoIncidentSummaryBean getBySlNo(int slno) {
		// TODO Auto-generated method stub
		return gfsVesselCargoIncidentSummaryDAO.getBySlNo(slno);
	}

	@Override
	public boolean update(GFSVesselCargoIncidentSummaryBean bean) {
		// TODO Auto-generated method stub
		return gfsVesselCargoIncidentSummaryDAO.update(bean);
	}

	@Override
	public boolean delete(int slno) {
		// TODO Auto-generated method stub
		return gfsVesselCargoIncidentSummaryDAO.delete(slno);
	}

	@Override
	public GFSVesselCargoIncidentSummaryResultBean excelExport(GFSVesselCargoIncidentSummaryFilterBean filterBean,
			String filePath, String fileName) {
		// TODO Auto-generated method stub
		GFSVesselCargoIncidentSummaryResultBean result = new GFSVesselCargoIncidentSummaryResultBean();
		try {
			List<GFSVesselCargoIncidentSummaryBean> list = gfsVesselCargoIncidentSummaryDAO.getFilterList(filterBean);

			if (list != null && !list.isEmpty()) {
				XSSFWorkbook workbook = new XSSFWorkbook();
				XSSFSheet sheet = workbook.createSheet("MARSALINER Cargo Incidents");

				// Header style
				XSSFCellStyle headerStyle = workbook.createCellStyle();
				XSSFFont headerFont = workbook.createFont();
				headerFont.setFontName("Arial");
				headerFont.setBold(true);
				headerFont.setFontHeightInPoints((short) 11);
				headerStyle.setFont(headerFont);
				headerStyle.setBorderBottom(BorderStyle.THIN);
				headerStyle.setBorderTop(BorderStyle.THIN);
				headerStyle.setBorderLeft(BorderStyle.THIN);
				headerStyle.setBorderRight(BorderStyle.THIN);
				headerStyle.setAlignment(HorizontalAlignment.CENTER);

				// Body style
				XSSFCellStyle bodyStyle = workbook.createCellStyle();
				XSSFFont bodyFont = workbook.createFont();
				bodyFont.setFontName("Arial");
				bodyFont.setFontHeightInPoints((short) 10);
				bodyStyle.setFont(bodyFont);
				bodyStyle.setBorderBottom(BorderStyle.THIN);
				bodyStyle.setBorderTop(BorderStyle.THIN);
				bodyStyle.setBorderLeft(BorderStyle.THIN);
				bodyStyle.setBorderRight(BorderStyle.THIN);

				// Header row
				Row headerRow = sheet.createRow(0);
				String[] headers = { "Sector", "Vessel", "Voyage", "POL", "Incident Date", "Customer", "Claim Amount",
						"Commodity", "Remarks", "Claimee", "Is Amount Recovered", "Amount Recovered"};
				for (int i = 0; i < headers.length; i++) {
					Cell cell = headerRow.createCell(i);
					cell.setCellValue(headers[i]);
					cell.setCellStyle(headerStyle);
				}

				// Data rows
				int rowNum = 1;
				for (GFSVesselCargoIncidentSummaryBean bean : list) {
					Row row = sheet.createRow(rowNum++);
					int col = 0;

					row.createCell(col++).setCellValue(bean.getSector());
					row.createCell(col++).setCellValue(bean.getVesselId());
					row.createCell(col++).setCellValue(bean.getVoyageNo());
					row.createCell(col++).setCellValue(bean.getPol());
					row.createCell(col++).setCellValue(bean.getIncidentDate());
					row.createCell(col++).setCellValue(bean.getCustomer());
					row.createCell(col++).setCellValue(bean.getClaimAmount());
					row.createCell(col++).setCellValue(bean.getCommodity());
					row.createCell(col++).setCellValue(bean.getRemark());
					row.createCell(col++).setCellValue(bean.getClaimee());
					row.createCell(col++).setCellValue(bean.getIsAmountRec());
					row.createCell(col++).setCellValue(bean.getAmountRec());

					for (int i = 0; i < col; i++) {
						row.getCell(i).setCellStyle(bodyStyle);
					}
				}

				// Autosize columns
				for (int i = 0; i < headers.length; i++) {
					sheet.autoSizeColumn(i);
				}

				// Write to file
				writeExcel(workbook, filePath, fileName);

				result.setSuccess(true);
			} else {
				result.setSuccess(false);
				result.setMessage(
						"No result set Present or Error While fetching the Result, Please Check with Support..!");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String fileName) {
		FileOutputStream out = null;
		try {
			File dir = new File(filePath);
			if (!dir.exists()) {
				dir.mkdirs();
			}

			String fullPath = filePath + File.separator + fileName + ".xlsx";
			out = new FileOutputStream(fullPath);
			workbook.write(out);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (out != null)
					out.close();
				// Don't call workbook.close() on old POI
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

	@Override
	public String uploadFile(MultipartFile file) throws Exception {
		// TODO Auto-generated method stub
		return redExcelData(file.getInputStream(), file.getOriginalFilename(), file);
	}

	private String redExcelData(InputStream fileobj, String fileName, MultipartFile file) {
		// TODO Auto-generated method stub
		ArrayList<GFSVesselCargoIncidentSummaryBean> incidentList = new ArrayList<>();
		String alertMsg = "";
		String quantityAlert = "";
		boolean check = true;

		try {
			String filePath = "";
			InputStream myxls = fileobj;
			String fileExtn = GetFileExtension(fileName);
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			Sheet sheet = null;

			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_hssf = new HSSFWorkbook(fs);
				sheet = wb_hssf.getSheetAt(0);
			}

			boolean flag = true;
			int i = 1;
			loop1: while (flag) {

				Row row = sheet.getRow(i);

				if (row == null) {
					flag = false;
				} else {

					GFSVesselCargoIncidentSummaryBean bean = new GFSVesselCargoIncidentSummaryBean();

					// Sector
					Cell sector = row.getCell((short) 0);
					if (sector == null) {
						quantityAlert = "Sector is empty. Excel file cannot be uploaded.";
						break loop1;
					} else {

						if (gfsVesselCargoIncidentSummaryDAO.checkSector(sector.getStringCellValue().trim()) == 0) {
							quantityAlert += sector.getStringCellValue() + " : sector is not available or wrong";
							break loop1;
						} else {
							bean.setSector(sector.getStringCellValue().trim());
						}

					}
					if (bean.getSector() == "") {
						quantityAlert = "Sector is empty. Excel file cannot be uploaded.";
						break loop1;
					}

					// Vessel
					Cell vessel = row.getCell((short) 1);
					if (vessel == null) {
						quantityAlert = "Vessel is empty. Excel file cannot be uploaded.";
						break loop1;
					} else {

						if (gfsVesselCargoIncidentSummaryDAO.checkVessel(vessel.getStringCellValue().trim()) == 0) {
							quantityAlert += vessel.getStringCellValue() + " : Vessel is not available or wrong";
							break loop1;
						} else {
							bean.setVesselId(vessel.getStringCellValue().trim());
						}

					}
					if (bean.getVesselId() == "") {
						quantityAlert = "Vessel is empty. Excel file cannot be uploaded.";
						break loop1;
					}

					// Voyage
					Cell voyage = row.getCell((short) 2);
					if (voyage == null) {
						quantityAlert = "Voyage is empty. Excel file cannot be uploaded.";
						break loop1;
					} else {

						if (gfsVesselCargoIncidentSummaryDAO.checkVoyage(voyage.getStringCellValue().trim()) == 0) {
							quantityAlert += voyage.getStringCellValue() + " : Voyage is not available or wrong";
							break loop1;
						} else {
							bean.setVoyageNo(voyage.getStringCellValue().trim());
						}

					}
					if (bean.getVoyageNo() == "") {
						quantityAlert = "Voyage is empty. Excel file cannot be uploaded.";
						break loop1;
					}

					// POL
					Cell pol = row.getCell((short) 3);
					if (pol == null) {
						quantityAlert = "POL is empty. Excel file cannot be uploaded.";
						break loop1;
					} else {

						if (gfsVesselCargoIncidentSummaryDAO.checkPol(pol.getStringCellValue().trim()) == 0) {
							quantityAlert += pol.getStringCellValue() + " : POL is not available or wrong";
							break loop1;
						} else {
							bean.setPol(pol.getStringCellValue().trim());
						}

					}
					if (bean.getPol() == "") {
						quantityAlert = "POL is empty. Excel file cannot be uploaded.";
						break loop1;
					}

					// Incident Date
					Cell incDate = row.getCell((short) 4);
					if (incDate == null) {
						quantityAlert = "Incident Date is empty. Excel file cannot be uploaded.";
						break loop1;
					} else {
						bean.setIncidentDate(incDate.getStringCellValue().trim());
					}
					if (bean.getIncidentDate() == "") {
						quantityAlert = "Incident Date is empty. Excel file cannot be uploaded.";
						break loop1;
					}

					// Customer
					Cell mlo = row.getCell((short) 5);
					if (mlo == null) {
						quantityAlert = "Customer is empty. Excel file cannot be uploaded.";
						break loop1;
					} else {

//					if (gfsVesselCargoIncidentSummaryDAO.checkMlo(mlo.getStringCellValue().trim()) == 0) {
//						quantityAlert += mlo.getStringCellValue() + " : Customer is not available or wrong";
//						break loop1;
//					} else {
						bean.setCustomer((gfsVesselCargoIncidentSummaryDAO.getCustomerName(mlo.getStringCellValue().trim()) == ""? mlo.getStringCellValue().trim() : gfsVesselCargoIncidentSummaryDAO.getCustomerName(mlo.getStringCellValue().trim())));
//					}

					}
					if (bean.getCustomer() == "") {
						quantityAlert = "Customer is empty. Excel file cannot be uploaded.";
						break loop1;
					}

					// Claim Amount
					Cell claimAmt = row.getCell((short) 6);
					if (claimAmt == null || claimAmt.getCellType() == 3) {
						bean.setClaimAmount(0);
					}  else if (claimAmt.getCellType() == 0) {
						bean.setClaimAmount((long) claimAmt.getNumericCellValue());

					}  else if (claimAmt.getCellType() == 1) {

						try {
							bean.setClaimAmount(Double.parseDouble(claimAmt.getStringCellValue()));
						} catch (Exception e) {
							quantityAlert = "Claim Amount should be in numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

					} else if (claimAmt.getCellType() == 4 || claimAmt.getCellType() == 5) {
						bean.setClaimAmount(0);

					} else {
						quantityAlert = "Claim Amount should be in numeric. " + "Excel file cannot be uploaded";
						break loop1;
					}

					// Commodity
					Cell commodity = row.getCell((short) 7);
					if (commodity == null) {
						quantityAlert = "Commodity is empty. Excel file cannot be uploaded.";
						break loop1;
					} else {
						bean.setCommodity(commodity.getStringCellValue().trim());
					}
					if (bean.getCommodity() == "") {
						quantityAlert = "Commodity is empty. Excel file cannot be uploaded.";
						break loop1;
					}

					// Remarks
					Cell remarks = row.getCell((short) 8);
					bean.setRemark(remarks.getStringCellValue().trim());

					incidentList.add(bean);
					i++;

				}
			}

			if (quantityAlert == null || "".equals(quantityAlert)) {

				alertMsg = gfsVesselCargoIncidentSummaryDAO.uploadFile(incidentList);

				if (alertMsg.contains("uploaded successfully!")) {
				} else {
					alertMsg = alertMsg + quantityAlert;
				}
			} else {
				alertMsg = quantityAlert;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alertMsg;

	}

	protected String GetFileExtension(String fname2) {
		// TODO Auto-generated method stub
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}

	@Override
	public void insertFiles(int slno, String filename, String filepath) {
		// TODO Auto-generated method stub
		gfsVesselCargoIncidentSummaryDAO.insertFiles(slno,filename,filepath);
	}

}
