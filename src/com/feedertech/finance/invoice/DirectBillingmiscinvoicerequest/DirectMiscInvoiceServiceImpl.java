package com.feedertech.finance.invoice.DirectBillingmiscinvoicerequest;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.master.user.UserDetail;

@Service	
public class DirectMiscInvoiceServiceImpl implements DirectMiscInvoiceService{


	@Autowired
	DirectMiscInvoiceDAO DirectMiscInvoiceDAO;

	
	@Override
	public List<DirectMiscInvoiceBean> getCountryList() throws Exception {
		return DirectMiscInvoiceDAO.getCountryList();
	}

	

@Override
public List<DirectMiscInvoiceBean> getReferenceNoList() {
	return DirectMiscInvoiceDAO.getReferenceNoList();
}


@Override
public List<DirectMiscInvoiceBean> getActivityTypeList() {
	return DirectMiscInvoiceDAO.getActivityTypeList();
}



@Override
public void insertFiles(String referenceNo, String filename, String path) {
	DirectMiscInvoiceDAO.insertFiles(referenceNo,filename,path);
	
}


@Override
public DirectMiscInvoiceBean checkFile(String refernceNo, String fileName) {
	return DirectMiscInvoiceDAO.checkFile(refernceNo, fileName);
}



@Override	
public DirectMiscInvoiceResultBean uploadlistfile(MultipartFile file,String mloshtname, String activityType) {		
	String alertMsg = "", quantityAlert = "";		
	StringBuffer sb = new StringBuffer();		
	boolean result = false;		
	List<DirectMiscInvoiceBean> membersList = new ArrayList<>();
	DirectMiscInvoiceResultBean resultbean = new DirectMiscInvoiceResultBean();
/*	String filepath = ConfigurationProps.slotMessageFilesPath+ "/TransDischargeLoad";
	DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");*/
	String path = "";
	
	Integer rowCnt=0;
	List<String> errorList = new ArrayList<>();
	try {	
		
	 	String fileName = file.getOriginalFilename();		
		org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF		
		// workBook		
		org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF		
		// WorkBook		
		Sheet sheet = null; // sheet can be used as common for XSSF and HSSF		
		// WorkBook		
		if (fileName.endsWith("xlsx")) {		
			wb_xssf = new XSSFWorkbook(file.getInputStream());		
			sheet = wb_xssf.getSheetAt(0);		
		}		
		if (fileName.endsWith("xls")) {		
			// 97 to 2003 format use HSSF class		
			POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());		
			wb_hssf = new HSSFWorkbook(fs);		
			sheet = wb_hssf.getSheetAt(0);		
		}		
				
		DirectMiscInvoiceBean bean1 = new DirectMiscInvoiceBean();
		
			
			List<DirectMiscInvoiceBean> list1 = new ArrayList<>();		
			for (int rowCount = 1; rowCount <= sheet.getLastRowNum(); rowCount++) {	
				
				String error= "";
				DirectMiscInvoiceBean bean = new DirectMiscInvoiceBean();		
				Row row = sheet.getRow(rowCount);		
				if (row != null) {		
				/*						
					Cell cust1 = row.getCell(0);		
					if(cust1 == null || cust1.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " MLO  should not be empty";
						System.out.println(error);
						
					}
					else {
	
						String str1=cust1.getStringCellValue().trim().toUpperCase();
						if(str1.equals(mloshtname))
						{
	            		bean.setCustomerCode(cust1.getStringCellValue().trim());
						}
							else{
								
								error = error + "\n" + "Row" + rowCnt +" " +mloshtname +"Excel Customer is different";
							}
												
					}
						*/		
					Cell containerno = row.getCell(0);		
					if(containerno == null || containerno.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " Container No  should not be empty";
						System.out.println(error);
						
					}
					else if (containerno.getCellType() == 1 || containerno.getCellType() == 2) {
						bean.setContainerNo(checkData(containerno.getStringCellValue().trim()));
					} else if (containerno.getCellType() == 0) {
						bean.setContainerNo(checkData(String.valueOf(Math.round(containerno.getNumericCellValue()))));
					} else if (containerno.getCellType() == 3 || containerno.getCellType() == 4 || containerno.getCellType() == 5) {
						bean.setContainerNo("");
					}
											
					/*
					Cell size = row.getCell(2);		
					if(size == null || size.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " size  should not be empty";
						System.out.println(error);
						
					}else if (size.getCellType() == 1 || size.getCellType() == 2) {
							bean.setSize(checkData(size.getStringCellValue().trim()));
						} else if (size.getCellType() == 0) {
							bean.setSize(checkData(String.valueOf(Math.round(size.getNumericCellValue()))));
						} else if (size.getCellType() == 3 || size.getCellType() == 4 || size.getCellType() == 5) {
							bean.setSize("");
						}
						
					
					
					Cell pol = row.getCell(3);		
					if(pol == null || pol.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " pol  should not be empty";
						System.out.println(error);
						
					}
					else if (pol.getCellType() == 1 || pol.getCellType() == 2) {
						bean.setPol(checkData(pol.getStringCellValue().trim()));
					} else if (pol.getCellType() == 0) {
						bean.setPol(checkData(String.valueOf(Math.round(pol.getNumericCellValue()))));
					} else if (pol.getCellType() == 3 || pol.getCellType() == 4 || pol.getCellType() == 5) {
						bean.setPol("");
					}
					
					
					Cell pot = row.getCell(4);		
					if(pot == null || pot.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " pot  should not be empty";
						System.out.println(error);
						
					}else if (pot.getCellType() == 1 || pot.getCellType() == 2) {
						bean.setPot(checkData(pot.getStringCellValue().trim()));
					} else if (pot.getCellType() == 0) {
						bean.setPot(checkData(String.valueOf(Math.round(pot.getNumericCellValue()))));
					} else if (pot.getCellType() == 3 || pot.getCellType() == 4 || pot.getCellType() == 5) {
						bean.setPot("");
					}
										
					
					Cell pod = row.getCell(5);		
					if(pod == null || pod.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " pod  should not be empty";
						System.out.println(error);
						
					}else if (pod.getCellType() == 1 || pod.getCellType() == 2) {
						bean.setPod(checkData(pod.getStringCellValue().trim()));
					} else if (pod.getCellType() == 0) {
						bean.setPod(checkData(String.valueOf(Math.round(pod.getNumericCellValue()))));
					} else if (pod.getCellType() == 3 || pod.getCellType() == 4 || pod.getCellType() == 5) {
						bean.setPod("");
					}
					*/
					Cell disrotation = row.getCell(1);		
					if(disrotation == null || disrotation.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " DischargeRotation  should not be empty";
						System.out.println(error);
						
					}else if (disrotation.getCellType() == 1 || disrotation.getCellType() == 2) {
						bean.setDisc_rotation(checkData(disrotation.getStringCellValue().trim()));
					} else if (disrotation.getCellType() == 0) {
						bean.setDisc_rotation(checkData(String.valueOf(Math.round(disrotation.getNumericCellValue()))));
					} else if (disrotation.getCellType() == 3 || disrotation.getCellType() == 4 || disrotation.getCellType() == 5) {
						bean.setDisc_rotation("");
					}
					
				/*	
					Cell loadrotation = row.getCell(2);		
					if(loadrotation == null || loadrotation.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " loadrotation  should not be empty";
						System.out.println(error);
						
					}else if (loadrotation.getCellType() == 1 || loadrotation.getCellType() == 2) {
						bean.setLoad_rotation(checkData(loadrotation.getStringCellValue().trim()));
					} else if (loadrotation.getCellType() == 0) {
						bean.setLoad_rotation(checkData(String.valueOf(Math.round(loadrotation.getNumericCellValue()))));
					} else if (loadrotation.getCellType() == 3 || loadrotation.getCellType() == 4 || loadrotation.getCellType() == 5) {
						bean.setLoad_rotation("");
					}*/
					
				/*	Cell imco = row.getCell(8);		
					if(imco == null || imco.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setImco("");
						
					}else if (imco.getCellType() == 1 || imco.getCellType() == 2) {
						bean.setImco(checkData(imco.getStringCellValue().trim()));
					} else if (imco.getCellType() == 0) {
						bean.setImco(checkData(String.valueOf(Math.round(imco.getNumericCellValue()))));
					} else if (imco.getCellType() == 3 || imco.getCellType() == 4 || imco.getCellType() == 5) {
						bean.setImco("");
					}
					
					
					
					Cell unno = row.getCell(9);		
					if(unno == null || unno.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setUnno("");
						
					}else if (unno.getCellType() == 1 || unno.getCellType() == 2) {
						bean.setUnno(checkData(unno.getStringCellValue().trim()));
					} else if (unno.getCellType() == 0) {
						bean.setUnno(checkData(String.valueOf(Math.round(unno.getNumericCellValue()))));
					} else if (unno.getCellType() == 3 || unno.getCellType() == 4 || unno.getCellType() == 5) {
						bean.setUnno("");
					}
					
					
					Cell oog = row.getCell(10);		
					if(oog == null || oog.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOog("");
						
					}else if (oog.getCellType() == 1 || oog.getCellType() == 2) {
						bean.setOog(checkData(oog.getStringCellValue().trim()));
					} else if (oog.getCellType() == 0) {
						bean.setOog(checkData(String.valueOf(Math.round(oog.getNumericCellValue()))));
					} else if (oog.getCellType() == 3 || oog.getCellType() == 4 || oog.getCellType() == 5) {
						bean.setOog("");
					}
					
					
					Cell temp = row.getCell(11);		
					if(temp == null || temp.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setTemp("");
						
					}else if (temp.getCellType() == 1 || temp.getCellType() == 2) {
						bean.setTemp(checkData(temp.getStringCellValue().trim()));
					} else if (temp.getCellType() == 0) {
						bean.setTemp(checkData(String.valueOf(Math.round(temp.getNumericCellValue()))));
					} else if (temp.getCellType() == 3 || temp.getCellType() == 4 || temp.getCellType() == 5) {
						bean.setTemp("");
					}
					*/
					
					/*Cell activitytype = row.getCell(12);		
					if(activitytype == null || activitytype.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " loadrotation  should not be empty";
						System.out.println(error);
						
					}*/
					
					//else {
					/*String Activity_Type[]= {"ITT REQUEST", "DATA AMMENDMENT", "OUT OF LIST", "POD CHANGE", "STACK CHANGE",  
						"MISC SERVICE REQUEST", "LOAD/DISH DELETION","BULK TRANSFER","MECCRC REPAIR", "REFER REPAIRS"};
						
					int length = Activity_Type.length;
					boolean flag = false;
					
					for(int i=0; i<length; i++){	
						
						String activityType = activitytype.getStringCellValue().trim().toUpperCase();
						String actType = Activity_Type[i];
						
						if(actType.equals(activityType)){
							flag = true;
												
						}
						}*/
					
							
							
					//if(flag==true){
						 /*   System.out.println("row " + rowCnt + " " + bean.getContainerNo() + " " 
						+ String.valueOf(Math.round(disrotation.getNumericCellValue())) + " " + activityType);*/
							
							String validation = DirectMiscInvoiceDAO.getContainer(containerno.getStringCellValue().trim(),
									String.valueOf(Math.round(disrotation.getNumericCellValue())));	
							
							if(validation.equalsIgnoreCase("NOTVALID"))
							{
								
								error = error + "\n" + "Row" + rowCnt + "   " +containerno.getStringCellValue()+" not a valid container";
								
							}
							
							else{
								String discrotation = String.valueOf(Math.round(disrotation.getNumericCellValue()));
								
								//MISC DUPLICATION CHECK//
								/*String duplicate = MiscInvoiceRequestDAO.getDuplicateContainer(containerno.getStringCellValue(), discrotation , cust1.getStringCellValue());	// duplicate container check
								
								if(duplicate.equalsIgnoreCase("NOTVALID")){
									
									error = error + "\n" + "Row" + rowCnt +" " +containerno.getStringCellValue()+" Container Already Exists";
																		
								}else{
									
									//bean.setActivity_type(activitytype.getStringCellValue().trim());
									
								}*/
								//MISC DUPLICATION CHECK//
							}
					/*}else{
						error = error + "\n" + "Row" + rowCnt + " " +activitytype.getStringCellValue()+" not a valid Activity Type";

					}*/
							
							
						//}	
						
					
				 	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String userId = userDetails.getUserId();	
							
					membersList.add(bean);
					
					if (!error.equalsIgnoreCase("")) {
						errorList.add(error);
					}										   				   
					
			}	
				rowCnt++;
			
			}if (errorList.size() == 0) {
				result = DirectMiscInvoiceDAO.updateList(membersList,mloshtname,activityType);
				
				
			} 	if (errorList.size() > 0) {
				
				result=false;
				List<String> answer = new ArrayList<>();

				for (String str : errorList)
					for (String s : str.split("\n")) {
						if (!s.isEmpty()) {
							answer.add(s);
						}

					}
			
				resultbean.setErrorList(answer);							
			} 				
			   resultbean.setSuccess(result);
			
	}catch (Exception e) {		
		e.printStackTrace();		
			
	}		
	return 	resultbean;		
}



public String checkData(String value) {
	try {
		final String STRIPPED_CHARS = " \t\u00A0\u1680\u180e\u2000\u200a\u202f\u205f\u3000";
		value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : StringUtils.strip(value, STRIPPED_CHARS).trim();
	} catch (Exception e) {

		return "";
	}

	return value;
}

}
