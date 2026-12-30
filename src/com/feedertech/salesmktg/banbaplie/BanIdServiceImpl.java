package com.feedertech.salesmktg.banbaplie;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResultBean;

@Service
public class BanIdServiceImpl implements BanIdService {
	@Autowired
	BanIdDAO banbapliedao;

	@Override
	public List getList(String userId) {
		return banbapliedao.getList(userId);
	}

	@SuppressWarnings({ "unused", "unused" })
	@Override
	public BanIdResultBean getUploadFile(MultipartFile file, BanIdbean bean, String exportFilesPath) {
		String filePath = "";
		Iterator<Row> rowIterator = null;
		Workbook workbook = null;
		String sMessage = "";
		int j = 0;
		String fileName = file.getOriginalFilename();
		String fileExtn = GetFileExtension(fileName);
		StringBuffer sb = new StringBuffer();
		List<BanIdbean> UploadBeanList = new ArrayList<>();
		BanIdResultBean value = new BanIdResultBean();
		try {
			if (fileName.endsWith("xls")) {
				workbook = new HSSFWorkbook(file.getInputStream());
				HSSFSheet sheet = (HSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
				j = 1;
			} else if (fileName.endsWith("xlsx")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
				j = 1;
			} else if (fileName.endsWith("XLS")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
				j = 1;
			} else if (fileName.endsWith("XLSX")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
				j = 1;
			} else {
				sb.append("Not a valid file format");
			}
			int rowCnt = 0;
			String newone = "";

			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rowCnt += 1;
				BanIdbean objInUploadBean = new BanIdbean();
				try {
					if (rowCnt > j) {

						Cell blnumber = row.getCell((short) 0);
						if (blnumber != null) {
							newone = blnumber.getStringCellValue().trim();
							objInUploadBean.setBlnumber(newone);
						}
						Cell containerno = row.getCell((short) 1);
						if (containerno != null) {
							newone = containerno.getStringCellValue().trim();
							objInUploadBean.setContainerno(newone);
						}
						Cell type = row.getCell((short) 2);
						if (type != null) {

							newone = type.getStringCellValue().trim();
							objInUploadBean.setType(newone);
						}

						Cell shippername = row.getCell((short) 3);
						if (shippername != null) {

							newone = shippername.getStringCellValue().trim();
							objInUploadBean.setShippername(newone);
						}
						Cell shipperaddress = row.getCell((short) 4);
						if (shipperaddress != null) {

							newone = shipperaddress.getStringCellValue().trim();
							objInUploadBean.setShipperaddress(newone);
						}
						Cell consigneename = row.getCell((short) 5);
						if (consigneename != null) {

							newone = consigneename.getStringCellValue().trim();
							objInUploadBean.setConsigneename(newone);
						}

						Cell Consigneeaddress = row.getCell((short) 6);
						if (Consigneeaddress != null) {

							newone = Consigneeaddress.getStringCellValue().trim();
							objInUploadBean.setConsigneeaddress(newone);
						}

						Cell notifiername = row.getCell((short) 7);
						if (notifiername != null) {

							newone = notifiername.getStringCellValue().trim();
							objInUploadBean.setNotifiername(newone);
						}

						Cell notifieraddress = row.getCell((short) 8);
						if (notifieraddress != null) {

							newone = notifieraddress.getStringCellValue().trim();
							objInUploadBean.setNotifieraddress(newone);
						}
						Cell origin = row.getCell((short) 9);
						if (origin != null) {

							newone = origin.getStringCellValue().trim();
							objInUploadBean.setOrigin(newone);
						}
						Cell pol = row.getCell((short) 10);
						if (pol != null) {

							newone = pol.getStringCellValue().trim();
							objInUploadBean.setPol(newone);
						}
						Cell pod = row.getCell((short) 11);
						if (pod != null) {

							newone = pod.getStringCellValue().trim();
							objInUploadBean.setPod(newone);
						}

						Cell delivery = row.getCell((short) 12);
						if (delivery != null) {

							newone = delivery.getStringCellValue().trim();
							objInUploadBean.setDelivery(newone);
						}
						Cell hscodes = row.getCell((short) 13);
						if (hscodes != null) {

							if (hscodes.getCellType() == 0) {
								objInUploadBean.setHscodes(String.valueOf(hscodes.getNumericCellValue()));
							} else {
								objInUploadBean.setHscodes(hscodes.getStringCellValue());
							}

						}
						Cell commodityfull = row.getCell((short) 14);
						if (commodityfull != null) {

							newone = commodityfull.getStringCellValue().trim();
							objInUploadBean.setCommodityfull(newone);
						}
						UploadBeanList.add(objInUploadBean);
					}
				} catch (Exception e) {
					e.printStackTrace();

				}

			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileNameNew = fileWriteForInyard(file, filePath, fileExtn, "HM");
			if (sb.toString().isEmpty()) {
				value = banbapliedao.insertintoTable(UploadBeanList, bean, userId, fileNameNew);
			} else {
				sMessage = sb.toString();
				value.setErrorMsg(sMessage);
				return value;
			}

		} catch (Exception e) {
			sMessage = "Error";
			value.setErrorMsg(sMessage);
			e.printStackTrace();
		}

		return value;
	}

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}

	private String fileWriteForInyard(MultipartFile file, String filePathStr, String fileExt, String type) {
		String fileName = "";
		FileOutputStream out = null;
		try {
			String filepath = ConfigurationProps.exportFilesPath + "/Inyardfile";
			String path = filepath + "/" + file.getOriginalFilename();
			fileName = path;
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (out != null) {
				try {
					out.close();
				} catch (IOException ioe) {
					ioe.printStackTrace();
				}
			}
		}

		return fileName;
	}

	private String fileWriteForBannedCont(MultipartFile file, String filePathStr, String fileExt, String type) {
		String fileName = "";
		FileOutputStream out = null;
		try {
			String filepath = ConfigurationProps.exportFilesPath + "/BannedContainerCheckUpload";
			String path = filepath + "/" + file.getOriginalFilename();
			fileName = path;
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (out != null) {
				try {
					out.close();
				} catch (IOException ioe) {
					ioe.printStackTrace();
				}
			}
		}

		return fileName;
	}

	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public String getExcelFile(BanIdbean bean, String filepath, String fileNme) {
		String fileName = null;
		try {

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			XSSFSheet excelsheet = workbook.createSheet("Banned Containers");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, bean, subHeaderStyle);

			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "BannedContainer";
			}

			for (int i = 0; i < 14; i++) {
				excelsheet.autoSizeColumn(i);
			}

			fileName = writeExcel1(workbook, filepath, fileName);
			fileName = "Success";
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Banned Containers");

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 2);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL_Number");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Container_No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Type");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Shipper_Name");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Shipper_Address/Country");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Consignee_Name");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Consignee_Address/Country");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Notifier_Name");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Notifier_Address/Country");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Origin");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delivery");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("HS_Codes");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Commodity_Full_Description");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelSubHeaderNew(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 2);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Container_No");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, BanIdbean bean, XSSFCellStyle subHeaderStyle) {

		List<BanIdbean> getBanid = banbapliedao.getBanid(bean);

		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 3;

			for (int i = 0; i < getBanid.size(); i++) {
				int count = 0;
				Row row = excelsheet.createRow((short) rCount);
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getBlnumber());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getContainerno());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getType());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getShippername());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getShipperaddress());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getConsigneename());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getConsigneeaddress());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getNotifiername());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getNotifieraddress());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getOrigin());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getPol());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getPod());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getDelivery());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getHscodes());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getCommodityfull());

				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	private void setExcelRowsBanConNo(XSSFSheet excelsheet, XSSFWorkbook workbook, BanIdbean bean, XSSFCellStyle subHeaderStyle) {

		List<BanIdbean> getBanid = banbapliedao.getBanConNo(bean);

		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 3;

			for (int i = 0; i < getBanid.size(); i++) {
				int count = 0;
				Row row = excelsheet.createRow((short) rCount);
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getBanid.get(i).getContainerno());
				
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String writeExcel1(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("Banned Containers")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/BannedContainer.xlsx";
		}

		System.out.println("file name");
		System.out.println(fileName);
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
			System.out.println(fileName);
			workbook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return fileName;
	}
	
	

	@SuppressWarnings({ "unused", "unused" })
	@Override
	public BanIdResultBean getUploadFileNew(MultipartFile file, BanIdbean bean, String exportFilesPath) {
		String filePath = "";
		Iterator<Row> rowIterator = null;
		Workbook workbook = null;
		String sMessage = "";
		int j = 0;
		String fileName = file.getOriginalFilename();
		String fileExtn = GetFileExtension(fileName);
		StringBuffer sb = new StringBuffer();
		List<BanIdbean> UploadBeanList = new ArrayList<>();
		BanIdResultBean value = new BanIdResultBean();
		try {
			if (fileName.endsWith("xls")) {
				workbook = new HSSFWorkbook(file.getInputStream());
				HSSFSheet sheet = (HSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
				j = 1;
			} else if (fileName.endsWith("xlsx")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
				j = 1;
			} else if (fileName.endsWith("XLS")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
				j = 1;
			} else if (fileName.endsWith("XLSX")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
				j = 1;
			} else {
				sb.append("Not a valid file format");
			}
			int rowCnt = 0;
			String newone = "";

			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rowCnt += 1;
				BanIdbean objInUploadBean = new BanIdbean();
				try {
					if (rowCnt > j) {
						Cell containerno = row.getCell((short) 0);
						if (containerno != null) {
							newone = containerno.getStringCellValue().trim();
							objInUploadBean.setContainerno(newone);
						}

						UploadBeanList.add(objInUploadBean);
					}
				} catch (Exception e) {
					e.printStackTrace();

				}

			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileNameNew = fileWriteForBannedCont(file, filePath, fileExtn, "HM");
			if (sb.toString().isEmpty()) {
				if (banbapliedao.checkPrefixAvailable(bean)) {
					value = banbapliedao.insertintoTableNew(UploadBeanList, bean, userId, fileNameNew);
				} else {
					value.setErrorMsg("Prefix not available! Please add prefix for this vessel or date range!");				
				}
			} else {
				sMessage = sb.toString();
				value.setErrorMsg(sMessage);
				return value;
			}

		} catch (Exception e) {
			sMessage = "Error";
			value.setErrorMsg(sMessage);
			e.printStackTrace();
		}

		return value;
	}
	

	@Override
	public String getExcelFileNew(BanIdbean bean, String filepath, String fileNme) {
		String fileName = null;
		try {

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			XSSFSheet excelsheet = workbook.createSheet("Banned Containers");
			setExcelSubHeaderNew(excelsheet, subHeaderStyle);
			setExcelRowsBanConNo(excelsheet, workbook, bean, subHeaderStyle);

			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "BannedContainer";
			}

			for (int i = 0; i < 1; i++) {
				excelsheet.autoSizeColumn(i);
			}

			fileName = writeExcel1(workbook, filepath, fileName);
			fileName = "Success";
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;

	}

	@Override
	public LoadingSummaryResultBean getVoyagePortList(String vesselCode, boolean isAgent, String portList) {
		return banbapliedao.getVoyagePortList(vesselCode, isAgent, portList);

	}

}
