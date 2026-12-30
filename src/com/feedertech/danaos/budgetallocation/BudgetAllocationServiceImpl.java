package com.feedertech.danaos.budgetallocation;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

@Service
public class BudgetAllocationServiceImpl implements BudgetAllocationService {

	@Autowired
	BudgetAllocationDAO budgetAllocationDAO;

	@Override
	public List<BudgetAllocationBean> getBudgetAllocationList() throws CustomException {
		return budgetAllocationDAO.getBudgetAllocationList();
	}

	@Override
	public BudgetAllocationBean getBudgetAllocationDetails(BudgetAllocationBean budgetAllocationBean) throws CustomException {
		return budgetAllocationDAO.getBudgetAllocationDetails(budgetAllocationBean);
	}

	@Override
	public List<BudgetAllocationBean> getVesselList() {
		return budgetAllocationDAO.getVesselList();
	}

	@Override
	public void uploadFile(MultipartFile file) throws IOException, Exception {
		budgetAllocationDAO.uploadFile(redExcelData(file.getInputStream(), file.getOriginalFilename()));

	}

	public ArrayList<BudgetAllocationDtlBean> redExcelData(InputStream fileobj, String fileName) throws Exception {

		ArrayList<BudgetAllocationDtlBean> budgetList = new ArrayList<BudgetAllocationDtlBean>();
		ArrayList allocationList1 = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;

		ArrayList detailList = new ArrayList();
		boolean check = true;
		boolean checkdepreport = false;
		String strYear = "";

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

		Row row = sheet.getRow(1);
		if (row == null) {
			quantityAlert = "Year is empty. Excel file cannot be uploaded.";
			check = false;

		} else {

			Cell year = row.getCell((short) 0);
			if (year == null) {
				quantityAlert = "Year is empty. Excel file cannot be uploaded.";
				check = false;

			} else if (year.getCellType() == 3) {

				quantityAlert = " Year CELL Format is Wrong. " + "Excel file cannot be uploaded.";
				check = false;
			} else if (year.getCellType() > 0) {
				String stryear = year.getStringCellValue();
				strYear = stryear.substring(stryear.trim().length() - 4);
				System.out.println();

			} else if (year.getCellType() == 0) {
				quantityAlert = " Year CELL Format Should be String . " + "Excel file cannot be uploaded.";
				check = false;
			} else {
				quantityAlert = " Year CELL Format is Wrong. " + "Excel file cannot be uploaded.";
				check = false;
			}

		}

		ArrayList vesselList = new ArrayList();

		ArrayList vesselList1 = new ArrayList();

		if (check) {

			boolean flag = true;
			int i = 3;

			loop1: while (flag) {

				/*
				 * LinkedHashMap linkMap = new LinkedHashMap();
				 * BudgetAllocationBean objBudgetAllocationBean = new
				 * BudgetAllocationBean();
				 */
				Row rowNext = sheet.getRow(i);

				if (rowNext == null) {
					flag = false;

				} else {
					String budgetCode = "";
					if (i == 3) {
						int c = 3;
						boolean ifVessel = true;
						while (ifVessel) {

							Cell vessl = rowNext.getCell((short) c);
							if (vessl != null && vessl.getStringCellValue() != null && !vessl.getStringCellValue().trim().isEmpty()) {
								vesselList.add(vessl);
							} else {
								ifVessel = false;
								break;
							}
							c++;

						}
						vesselList1 = budgetAllocationDAO.getDanaosVesselIds(vesselList);
					}
					if (i >= 4) {
						Cell budgetCodeCell = rowNext.getCell((short) 1);
						if (budgetCodeCell.getCellType() == HSSFCell.CELL_TYPE_STRING) {
							budgetCode = budgetCodeCell.getStringCellValue().trim();
						} else if (budgetCodeCell.getCellType() == HSSFCell.CELL_TYPE_NUMERIC) {
							budgetCode = String.valueOf((int) budgetCodeCell.getNumericCellValue()).trim();
						}
					}
					if (budgetCode == null || budgetCode.isEmpty() || budgetCode.equals("0")) {

					} else {
						int indx = 0;
						BudgetAllocationDtlBean objBean = null;
						if (i >= 4) {
							for (int cel = 3; cel < (3 + vesselList.size()); cel++) {
								objBean = new BudgetAllocationDtlBean();
								objBean.setYear(Integer.parseInt(strYear));
								objBean.setBudgetCode(budgetCode);

								Cell budgetAmount = rowNext.getCell((short) cel);
								if (budgetAmount != null && budgetAmount.getNumericCellValue() > 0 && vesselList1.get(indx) != null) {
									objBean.setVesselId(vesselList1.get(indx).toString());
									if (budgetAmount.getCellType() == HSSFCell.CELL_TYPE_STRING) {
										objBean.setAllocatedAmount(Double.parseDouble(budgetAmount.getStringCellValue().trim()));
									} else if (budgetAmount.getCellType() == HSSFCell.CELL_TYPE_NUMERIC) {
										objBean.setAllocatedAmount(budgetAmount.getNumericCellValue());
									}
									budgetList.add(objBean);

								}
								indx++;

							}

						}
					}
				}

				i++;
			}

		}

		/*
		 * if (quantityAlert == null) {
		 * 
		 * alertMsg = objBudgetAllocationDAO.uploadFile(budgetList, userId);
		 * 
		 * if (alertMsg.equals("Excel file uploaded successfully")) {
		 * 
		 * alertMsg = alertMsg;
		 * 
		 * connection.setAutoCommit(true);
		 * 
		 * } else {
		 * 
		 * alertMsg = alertMsg;
		 * 
		 * }
		 * 
		 * allocationList1.add(alertMsg);
		 * 
		 * }
		 */

		return budgetList;

	}

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String fname = "";
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		fname = fileName.substring(0, mid);
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}
}
