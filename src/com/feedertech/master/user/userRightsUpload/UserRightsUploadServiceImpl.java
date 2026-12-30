package com.feedertech.master.user.userRightsUpload;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.master.user.UserMasterDAO;

@Service
public class UserRightsUploadServiceImpl implements UserRightsUploadService {

	@Autowired
	UserRightsUploadDAO userDao;

	@Autowired
	UserMasterDAO objUserMasterDAO;

	@Override
	public UserRightsUploadResultBean getUserCompanyList() {
		// TODO Auto-generated method stub
		return userDao.getUserCompanyList();
	}

	@Override
	public UserRightsUploadResultBean getUploadFile(MultipartFile file, String user, String company) {
		// TODO Auto-generated method stub
		List<String> propertyCode = new ArrayList<>();
		List<String> formPropertyId = new ArrayList<>();
		List headerList = new ArrayList<>();
		Iterator<Row> rowIterator = null;
		Workbook workbook = null;
		String sMessage = "";
		int j = 0;
		int cIndex = 0;
		String fileName = file.getOriginalFilename();
		StringBuffer sb = new StringBuffer();
		List<Integer> UploadBeanList = new ArrayList<>();
		UserRightsUploadResultBean value = new UserRightsUploadResultBean();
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
			String Head = "";
			String propertyType = "";
			String Code = "";

			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rowCnt += 1;
				try {

					if (rowCnt == 2) {

						for (int i = 1; i < 17; i++) {
							Cell Header = row.getCell((short) i);							
							Head = Header.getStringCellValue().trim().toUpperCase();
							if (Head.equals("VIEW")) {
								headerList.add(Head);
							}else if (Head.equals("ADD")) {
								headerList.add(Head);
							}else if (Head.equals("DELETE")) {
								headerList.add(Head);
							}else if (Head.equals("MODIFY")) {
								headerList.add(Head);
							}else if (Head.equals("UPLOAD")) {
								headerList.add(Head);
							}else if (Head.equals("APPROVE")) {
								headerList.add(Head);
							}else if (Head.equals("CORRECTION APPROVE")) {
								headerList.add(Head);
							}else if (Head.equals("ADVICE")) {
								headerList.add(Head);
							}else if (Head.equals("SEARCH")) {
								headerList.add(Head);
							}else if (Head.equals("ADMIN ADD")) {
								headerList.add(Head);
							}else if (Head.equals("ADMIN UNLOCK")) {
								headerList.add(Head);
							}else if (Head.equals("ADD UPDATE")) {
								headerList.add(Head);
							}else if (Head.equals("PRINT")) {
								headerList.add(Head);
							}else if (Head.equals("SEND MAIL")) {
								headerList.add(Head);
							}else if (Head.equals("DELETE ALL")) {
								headerList.add(Head);
							}else if (Head.equals("EXPORT")) {
								headerList.add(Head);
							} else {
								sMessage = "Please Check Column Header Name - " + Head;
								value.setErrorMsg(sMessage);
								break;
							}							
						}
					}
					
					if(sMessage.contains("Column Header")) {
						break;
					}
					if (rowCnt > 3) {
						if (rowCnt > j) {

							Cell formName = row.getCell((short) 0);
							if (formName != null) {
								newone = formName.getStringCellValue().trim();
								if(!newone.toUpperCase().equals("FINANCE") && !newone.toUpperCase().equals("MASTER") && !newone.toUpperCase().equals("OPERATIONS") && !newone.toUpperCase().equals("COMMERCIAL") && !newone.toUpperCase().equals("SALES") && !newone.toUpperCase().equals("PRICING") && !newone.toUpperCase().equals("EDI") && !newone.toUpperCase().equals("MIS") && !newone.toUpperCase().equals("DIGITAL") && !newone.toUpperCase().equals("DANAOS") && !newone.toUpperCase().equals("HELP")) {
								
								value = userDao.getformCode(newone);
								propertyCode = value.getPropertyCode();
								formPropertyId = value.getFormProperetyId();
								
								}else {
									continue;
								}
							}

							if ((propertyCode != null && !propertyCode.isEmpty()) || (formPropertyId != null && !formPropertyId.isEmpty())) {

								for (int k = 1; k <= headerList.size(); k++) {
									Cell cell = row.getCell((short) k);
									if (cell != null) {
										newone = cell.getStringCellValue().trim();
										if (newone.equals("Y")) {
											int index = k - 1;
											propertyType = headerList.get(index).toString().toUpperCase();

											if (propertyType.equals("VIEW")) {
												Code = "V";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("ADD")) {
												Code = "A";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("MODIFY")) {
												Code = "M";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("DELETE")) {
												Code = "D";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("SEARCH")) {
												Code = "S";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("APPROVE")) {
												Code = "AU";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("ADVICE")) {
												Code = "C";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("CORRECTION APPROVE")) {
												Code = "CA";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("ADMIN ADD")) {
												Code = "AUA";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("ADMIN UNLOCK")) {
												Code = "AUL";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("UPLOAD")) {
												Code = "UP";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("EXPORT")) {
												Code = "EX";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("PRINT")) {
												Code = "P";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("SEND MAIL")) {
												Code = "SM";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("DELETE ALL")) {
												Code = "DAL";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

											if (propertyType.equals("ADD UPDATE")) {
												Code = "AM";
												if (propertyCode.contains(Code)) {
													cIndex = propertyCode.indexOf(Code);
													UploadBeanList.add(Integer.parseInt(formPropertyId.get(cIndex)));
												}
											}

										}
									}
								}

							} else {
								break;
							}
						}
					}
					value.setMessage("True");
				} catch (Exception e) {
					e.printStackTrace();
				}

			}
			if(!sMessage.contains("Column Header")) {
			if ((propertyCode != null && !propertyCode.isEmpty()) || (formPropertyId != null && !formPropertyId.isEmpty())) {
				if (sb.toString().isEmpty()) {
					int CompanyUserId = objUserMasterDAO.insertCompanyUserId(company, user);
					value = userDao.insertintoTable(UploadBeanList, CompanyUserId);
					value.setErrorMsg("");
				} else {
					sMessage = sb.toString();
					value.setErrorMsg(sMessage);
					return value;
				}
			} else {
				sMessage = "Please check the form names!";
				value.setErrorMsg(sMessage);
			}
			}else {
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
	public boolean checkPropertyRights(MultipartFile file, String user, String company) {
		// TODO Auto-generated method stub
		boolean Check = false;
		Iterator<Row> rowIterator = null;
		Workbook workbook = null;		
		String fileName = file.getOriginalFilename();
		StringBuffer sb = new StringBuffer();
		List<String> FormNames = new ArrayList<>();
		int j = 0;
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
			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rowCnt += 1;
				String newone = "";
				try {

					if (rowCnt > 3) {
					
						
						Cell formName = row.getCell((short) 0);
						if (formName != null) {
							newone = formName.getStringCellValue().trim();
							if(!newone.toUpperCase().equals("FINANCE") && !newone.toUpperCase().equals("MASTER") && !newone.toUpperCase().equals("OPERATIONS") && !newone.toUpperCase().equals("COMMERCIAL") && !newone.toUpperCase().equals("SALES") && !newone.toUpperCase().equals("PRICING") && !newone.toUpperCase().equals("EDI") && !newone.toUpperCase().equals("MIS") && !newone.toUpperCase().equals("DIGITAL") && !newone.toUpperCase().equals("DANAOS") && !newone.toUpperCase().equals("HELP")) {
								FormNames.add(newone);
							
							
							}else {
								continue;
							}
						}
					
					}
					
				} catch (Exception e) {
					e.printStackTrace();
				}

			}
			Check = userDao.getformCodeCheck(FormNames,company, user);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return Check;
	}

}
