package com.feedertech.master.serviceProfileNew;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

import jxl.CellType;

import org.apache.poi.ss.usermodel.Sheet;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Workbook;
import java.util.Iterator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;

@Service
public class ServiceProServiceImpl implements ServiceProService {

	@Autowired
	private ServiceProDAO serviceProDAO;

	@Override
	public List<ServiceProBean> getserviceList(int limit, int offset) {
		// TODO Auto-generated method stub
		return serviceProDAO.serviceList(limit, offset);
	}

	@Override
	public String uploadFile(MultipartFile file, String actionFlag) throws CustomException, IOException, Exception {
		return readExcelData(file.getInputStream(), file.getOriginalFilename(), actionFlag);
	}

	private String readExcelData(InputStream fileInputStream, String fileName, String actionFlag) throws Exception {

		List<ServiceProBean> profileList = new ArrayList<>();
		String message = "";
		int errorFlag = 0;

		try {
			Workbook workbook;
			String fileExtension = getFileExtension(fileName);

			if (fileExtension.equalsIgnoreCase("xlsx")) {
				workbook = new XSSFWorkbook(fileInputStream);
			} else if (fileExtension.equalsIgnoreCase("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(fileInputStream);
				workbook = new HSSFWorkbook(fs);
			} else {
				throw new CustomException("Unsupported file format: " + fileExtension);
			}

			Sheet sheet = workbook.getSheetAt(0);
			int startingRowIndex = 5; // Start from 6th row
			int startingColumnIndex = 1; // Start from 2nd column

			for (int rowIndex = startingRowIndex; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
				Row row = sheet.getRow(rowIndex);
				if (row == null)
					continue;

				String firstColValue = getMergedCellValue(sheet, row, startingColumnIndex);
				if (firstColValue == null || firstColValue.trim().isEmpty()) {
					break; // Stop if first required column is empty
				}

				ServiceProBean profile = new ServiceProBean();
				profile.setService(getMergedCellValue(sheet, row, startingColumnIndex));
				profile.setFrequency(getMergedCellValue(sheet, row, startingColumnIndex + 1));
				profile.setGfsOwnOrJv(getMergedCellValue(sheet, row, startingColumnIndex + 2));
				profile.setVesselOperator(getCellValue(row.getCell(startingColumnIndex + 3)));

				String noOfVesselsStr = getCellValue(row.getCell(startingColumnIndex + 4)).trim();
				profile.setNoOfVessels(noOfVesselsStr.equals("-") ? 0 : Double.parseDouble(noOfVesselsStr));

				profile.setVessels(getCellValue(row.getCell(startingColumnIndex + 5)));
				profile.setNominalCapacity(getCellValue(row.getCell(startingColumnIndex + 6)));
				profile.setEffectiveCapacityTeu(getCellValue(row.getCell(startingColumnIndex + 7)));
				profile.setPortRotation(getCellValue(row.getCell(startingColumnIndex + 8)));

				profileList.add(profile);
			}

			if (!profileList.isEmpty()) {
				if (actionFlag.equals("U")) {
					String msg = serviceProDAO.checkAndInsertProfiles(profileList);
					message = "File uploaded successfully!";
				} else if (actionFlag.equals("O")) {
					String msg = serviceProDAO.updateServiceProfiles(profileList);
					message = msg;
				} else {
					message = "Invalid action flag.";
					errorFlag = 1;
				}
			} else {
				message = "No records found in file.";
				errorFlag = 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException("Error processing file: " + e.getMessage());
		}

		return message;
	}

	private String getMergedCellValue(Sheet sheet, Row row, int columnIndex) {
		Cell cell = row.getCell(columnIndex);

		// ✅ Return direct value if not blank
		if (cell != null && cell.getCellType() != Cell.CELL_TYPE_BLANK) {
			return getCellValue(cell);
		}

		// ✅ Check merged regions for top cell value
		for (int i = 0; i < sheet.getNumMergedRegions(); i++) {
			CellRangeAddress range = sheet.getMergedRegion(i);
			if (range.isInRange(row.getRowNum(), columnIndex)) {
				Row topRow = sheet.getRow(range.getFirstRow());
				if (topRow != null) {
					Cell topCell = topRow.getCell(range.getFirstColumn());
					return getCellValue(topCell);
				}
			}
		}

		return "";
	}

	private String getFileExtension(String fileName) {
		int lastIndexOfDot = fileName.lastIndexOf(".");
		if (lastIndexOfDot == -1)
			return "";
		return fileName.substring(lastIndexOfDot + 1);
	}

	private String getCellValue(Cell cell) {
		if (cell == null || cell.getCellType() == Cell.CELL_TYPE_BLANK)
			return "";
		try {
			return cell.getStringCellValue().trim().replaceAll("[^\\x20-\\x7E]", "");
		} catch (IllegalStateException e) {
			try {
				double numericValue = cell.getNumericCellValue();
				long longValue = (long) numericValue;
				return numericValue == longValue ? String.valueOf(longValue) : String.valueOf(numericValue);
			} catch (Exception ex) {
				return "";
			}
		}
	}

	@Override
	public void SaveuploadFile(MultipartFile file, String path) {
		// TODO Auto-generated method stub

	}

	@Override
	public ServiceProBean getServiceProfileBySlNo(int slno) {
		return serviceProDAO.getServiceProfileBySlNo(slno);

	}

	@Override
	public ServiceProfileResultBean updateServiceProfile(ServiceProBean bean) {

		return serviceProDAO.updateServiceProfile(bean);

	}

	@Override
	public ServiceProfileResultBean insertServiceProfile(ServiceProBean serviceProBean) {
		// TODO Auto-generated method stub
		return serviceProDAO.insertServiceProfile(serviceProBean);
	}

	@Override
	public ServiceProfileResultBean saveImageBlob(String sectorCode, String originalFilename, String extension,
			byte[] imageBlob, String filepath) {
		// TODO Auto-generated method stub
		return serviceProDAO.saveImageBlob(sectorCode, originalFilename, extension, imageBlob,filepath);
	}

	@Override
	public boolean deleteFile(ServiceProBean bean) {
		// TODO Auto-generated method stub
		return serviceProDAO.deleteFile(bean);
	}

}
