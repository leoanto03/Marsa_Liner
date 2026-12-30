package com.feedertech.salesmktg.agentDirectory;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.customerEmails.CustomerEmailResultBean;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;


@Service
public class AgentDirectoryServiceImpl implements AgentDirectoryService {

    @Autowired
    private AgentDirectoryDAO agentDirectoryDAO;

    @Override
    public List<AgentDirectoryBean> getAgentList(int limit, int offset) throws Exception {
        // Fetch the list of agents from the DAO
        return agentDirectoryDAO.findAgentsWithPagination(limit, offset);
    }
//    
//    private static final Pattern EMAIL_PATTERN =
//            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\\\.[A-Za-z]{2,}$");
    
	@Override
	public String uploadFile(MultipartFile file,String actionFlag) throws CustomException, IOException, Exception {
		// TODO Auto-generated method stub
		return readExcelData(file.getInputStream(), file.getOriginalFilename(),actionFlag);
	}
	 public String readExcelData(InputStream fileInputStream, String fileName,String actionFlag) throws Exception {
	        List<AgentDirectoryBean> agentList = new ArrayList<>();
	        String message = "";
	        int count =0; 
	        try {
	            Workbook workbook = null;
	            String fileExtension = getFileExtension(fileName);

	            if (fileExtension.equalsIgnoreCase("xlsx")) {
	                workbook = new XSSFWorkbook(fileInputStream);
	            } else if (fileExtension.equalsIgnoreCase("xls")) {
	                POIFSFileSystem fs = new POIFSFileSystem(fileInputStream);
	                workbook = new HSSFWorkbook(fs);
	            } else {
	                throw new CustomException("Unsupported file format");
	            }

	            Sheet sheet = workbook.getSheetAt(0);
	            Iterator<Row> rowIterator = sheet.iterator();

	            // Skip the header row
	            if (rowIterator.hasNext()) {
	                rowIterator.next();
	            }

				while (rowIterator.hasNext()) {
					Row row = rowIterator.next();
					if (count == 0) {
						AgentDirectoryBean agentBean = new AgentDirectoryBean();

						// Assuming the columns are in the following order: POL, COMPANY NAME, NAME,// DESIGNATION, CONTACT NUMBER, EMAIL ID, REMARKS
						
						agentBean.setPol(getCellValue(row.getCell(0)));
						agentBean.setCompanyName(getCellValue(row.getCell(1)));
						agentBean.setName(getCellValue(row.getCell(2)));
						agentBean.setDesignation(getCellValue(row.getCell(3)));
						String contactNumber = getCellValue(row.getCell(4)).trim();
						if (!isValidContactNumber(contactNumber)) {
							message = "Invalid contact number at row " + (row.getRowNum() + 1) + ": " + contactNumber;
							count = 1;
							// throw new CustomException("Invalid contact number at row " + (row.getRowNum() + 1) + ": " + contactNumber);
							
						}
						agentBean.setContactNumber(contactNumber);

						String emailId = getCellValue(row.getCell(5)).trim();
						if (!isValidEmail(emailId)) {
							message = "Invalid contact number at row " + (row.getRowNum() + 1) + ": " + contactNumber;
							count = 1;
							// throw new CustomException("Invalid email format at row " + (row.getRowNum() + 1) + ": " + emailId);
							
						}
						agentBean.setEmailId(emailId);

						agentBean.setRemarks(getCellValue(row.getCell(6)));

						agentList.add(agentBean);
					}else {
						break;
					}
					
				}

				// Save the list to the database
				if (count == 0) {

					if (actionFlag.equals("U")) {
						String msg = agentDirectoryDAO.getAgentExists(agentList);
						if (msg.isEmpty()) {
							agentDirectoryDAO.saveAgents(agentList);
							message = "File uploaded successfully!";
						} else {
							message = msg;
						}
					} else if (actionFlag.equals("O")) {

						String msg =agentDirectoryDAO.UpdateAgents(agentList);
						message = msg;

					}

				}
	            

	        } catch (Exception e) {
	            e.printStackTrace();
	            throw new CustomException("Error processing file: " + e.getMessage());
	        }

	        return message;
	    }

	    private String getFileExtension(String fileName) {
	        int lastIndexOfDot = fileName.lastIndexOf(".");
	        if (lastIndexOfDot == -1) {
	            return "";
	        }
	        return fileName.substring(lastIndexOfDot + 1);
	    }

	    private String getCellValue(Cell cell) {
	        if (cell == null || cell.getCellType() == Cell.CELL_TYPE_BLANK) {
	            return ""; // Return empty string if the cell is null or blank
	        }
	        try {
	        	String value = cell.getStringCellValue().trim(); // If it's a string, return it
	            // Remove any non-printable characters
	            value = value.replaceAll("[^\\x20-\\x7E]", "");
	            return value;
	        } catch (IllegalStateException e) {
	            try {
	                double numericValue = cell.getNumericCellValue();
	                long longValue = (long) numericValue; // Convert to long to remove scientific notation
	                if (numericValue == longValue) {
	                    return String.valueOf(longValue); // If no decimal part, return as long
	                } else {
	                    return String.valueOf(numericValue); // Otherwise, return as double
	                }
	            } catch (Exception ex) {
	                return "";
	            }
	        }
	    }
	    
	    
	    private boolean isValidEmail(String email) {
	        if (email == null || email.trim().isEmpty()) {
	            return true; 
	        }
	        // Trim and clean the email string
	        email = email.trim().replaceAll("\\s+", "");
	        // Log the email string for debugging
	        System.out.println("Validating email: [" + email + "]");
	        // Comprehensive regex pattern for email validation
	        String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,63}$";
	        return email.matches(regex);
	    }



	    
	    private boolean isValidContactNumber(String contactNumber) {
	        if (contactNumber == null || contactNumber.trim().isEmpty()) {
	            return true; // Allow empty numbers
	        }
	        // Trim and clean the contact number string
	        contactNumber = contactNumber.trim().replaceAll("\\s+", "");
	        // Comprehensive regex pattern for contact number validation
	        String regex = "^(\\+?\\d{1,3}[-\\s]?)?(\\d{6,15})([-\\s]?\\d+)?$";
	        System.out.println("Validating contact number: [" + contactNumber + "]");
	        return contactNumber.matches(regex);
	    }
		@Override
		public void SaveuploadFile(MultipartFile file, String path) {
			// TODO Auto-generated method stub
			 agentDirectoryDAO.SaveuploadFile(file, path);
			
		}
	    
		@Override
		public AgentDirectoryBean editAgent(String agentCode) throws Exception {
			return agentDirectoryDAO.editAgent(agentCode);
		}
		
		@Override
		public AgentDirectoryResultBean updateAgent(AgentDirectoryBean agentDirectoryBean) {
			return agentDirectoryDAO.updateAgent(agentDirectoryBean);
		}
		
		@Override
		public void excellexport(String filepath, String fileNme) {

			try {
				// Create HSSFWork Book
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

				/**
				 * Style For Focus on SubHeader
				 */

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

				// Create a blank sheet
				XSSFSheet excelsheet = workbook.createSheet("Agent Directory");
				setExcelMainHeader(excelsheet, mainHeaderStyle);
				setExcelSubHeader(excelsheet, subHeaderStyle);
				setExcelRows(excelsheet, workbook, subHeaderStyle);
				
				for (int i = 0; i < 8; i++) {
					excelsheet.autoSizeColumn(i);
				}
				String fileName = null;
				if (fileNme != null) {
					fileName = fileNme;
				} else {
					fileName = "AgentDirectory";
				}
				writeExcel(workbook, filepath, fileName);
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		
		private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
			Row row = excelsheet.createRow(0);
			excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0,7));
			Cell cell = row.createCell((short) 0);
			cell.setCellStyle(mainHeaderstyle);
			cell.setCellValue("Agent Directory");

		}
		
		private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
			try {
				int count = 0;
				Row row = excelsheet.createRow((short) 2);
				row.setHeight((short) 1000);
				subHeaderStyle.setWrapText(true);

				Cell cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Agent Code");

				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("POL");

				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Company Name");
				
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Name");
				
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Designation");
				
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Contact Number");
				
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Email Id");
				
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Remarks");
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
			AgentDirectoryBean objBean = new AgentDirectoryBean();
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

				XSSFCellStyle my_style4 = workbook.createCellStyle();
				Font font5 = workbook.createFont();
				font5.setFontHeight((short) 200);
				font5.setFontName("Arial");
				font5.setColor(HSSFColor.BLACK.index);
				font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);

				font5.setFontHeightInPoints((short) 10);
				my_style4.setFont(font5);
				my_style4.setWrapText(true);
				my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
				my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
				my_style4.setFillPattern(CellStyle.ALIGN_FILL);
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

				List<Map<String, Object>> objrow = agentDirectoryDAO.generateExcelExport();
				for (Map rows : objrow) {

					Row row = excelsheet.createRow((short) rCount);
					int count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue((String.valueOf(rows.get("agentCode"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue((String.valueOf(rows.get("pol"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue((String.valueOf(rows.get("companyName"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("name"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("designation"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("contactNumber"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("emailId"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("remarks"))));

					rCount = rCount + 1;
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
			String fileName = null;
			if (!filePathName.equals("AgentDirectory")) {
				fileName = filePath + "/" + filePathName + ".xlsx";
			} else {
				fileName = filePath + "/AgentDirectory.xlsx";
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

		}


	}

