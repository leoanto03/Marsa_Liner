package com.feedertech.operations.dangerousGoods;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.Month;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.sql.DataSource;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.loading.slotMessage.SlotMessageDAO;
import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;

@Service
public class DangerousGoodsServiceImpl implements DangerousGoodsService {

	@Autowired
	DangerousGoodsDAO objBillOfLaddingDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	CommonUtilityDAO commonUtilityDAO;
	

	@Autowired
	SlotMessageDAO objSlotMessageDAO;
	
	@Override
	public List<DangerousGoodsBean> getDangerousGoodsList() {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getDangerousGoodsList();
	}



	@Override
	public DangerousGoodsResultBean getAutoGenNo() {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getAutoGenNo();
	}



	@Override
	public DangerousGoodsResultBean saveDG(DangerousGoodsBean dgBean,HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.saveDG(dgBean,request);
	}



	@Override
	public String approve(String id) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.approve(id);
	}



	@Override
	public String reject(String id) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.reject(id);
	}



	@Override
	public DangerousGoodsBean getdgDetail(int parseInt) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getdgDetail(parseInt);
	}



	@Override
	public DangerousGoodsBean edit(Integer dgId) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.edit( dgId);
	}



	@Override
	public DangerousGoodsResultBean updateDG(DangerousGoodsBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.edit(dgBean,request);
	}



	@Override
	public DangerousGoodsResultBean saveasDraftDG(DangerousGoodsBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.saveasDraftDG(dgBean,request);
	}



	@Override
	public DangerousGoodsResultBean updateasreq(DangerousGoodsBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.updateasreq(dgBean,request) ;
	}



	@Override
	public DangerousGoodsResultBean uploadFile(MultipartFile file) throws CustomException, IOException, Exception {
		
		return redExcelData(file.getInputStream(), file.getOriginalFilename(), file);
	}
	
	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}
	
	public DangerousGoodsResultBean redExcelData(InputStream fileobj, String fileName, MultipartFile file) throws Exception {

		ArrayList<DangerousGoodsBean> dangerousGoodsList = new ArrayList<>();
		String alertMsg = "";
		String error = "";
		DangerousGoodsBean objFileUploadBean = new DangerousGoodsBean();
		
		DangerousGoodsResultBean resultBean = new DangerousGoodsResultBean();

		
		boolean check = true;
		boolean success = false;
  		Iterator<Row> rowIterator = null;
		List<String> errorList = new ArrayList<>();
		try {
			String filePath = "";
			InputStream myxls = fileobj;
			String fileExtn = GetFileExtension(fileName);
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			Sheet sheet = null;
			int j = 0;
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
 				rowIterator = sheet.rowIterator();
				j = 1;
			}
			 
			int rowCnt = 0;
			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rowCnt += 1;
				Cell code = row.getCell(0);
				
				if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
					
					if (rowCnt > j) {
						
						
						Cell voyage = row.getCell(0);
 							if (voyage == null || voyage.getCellType() == Cell.CELL_TYPE_BLANK) {
 								error = 	 error + "\n" + "Row" + rowCnt + "Voyage field is empty. Excel file cannot be uploaded.";
								check = false;
 							} else {
 								if (objSlotMessageDAO.checkVoyage(voyage.getStringCellValue().trim()) == 0) {
 									error = 	 error + "\n" + "Row" + rowCnt +"The Given Voyage is not available";
									check = false;
								} else {
									objFileUploadBean.setVoyage(voyage.getStringCellValue().trim());
									check = true;
 								}
  
						}
 							
 							
 							
 							Cell cseq = row.getCell(1);
 							if (cseq == null || cseq.getCellType() == Cell.CELL_TYPE_BLANK) {
 								
 								error = 	 error + "\n" + "Row" + rowCnt + "Container Sequence field is empty. Excel file cannot be uploaded.";
								check = false;
 							} else {
  								String cseqnum = "";
  								if (cseq.getCellType() == Cell.CELL_TYPE_NUMERIC) {
  									cseqnum = cseq.toString();
   									objFileUploadBean.setContainerSeq(cseqnum.trim());
   									check = true;
 									
 								}else {
  									objFileUploadBean.setContainerSeq(cseq.getStringCellValue().trim());
  									check = true;
 								}
 								 
 						 
  
						}
 							
 							
 							Cell ctype = row.getCell(2);
 							if (ctype == null || ctype.getCellType() == Cell.CELL_TYPE_BLANK) {
 								
 								
 							}else {
    								String cseqnum = "";
   								if (ctype.getCellType() == Cell.CELL_TYPE_NUMERIC) {
  									cseqnum = cseq.toString();
   									objFileUploadBean.setContainerType(cseqnum.trim());
   									check = true;
  								}else {
  									objFileUploadBean.setContainerType(ctype.getStringCellValue().trim());
  									check = true;
 								}
  							}
 							 
 							
 							
 							Cell polcode = row.getCell(3);
 							if (polcode == null || polcode.getCellType() == Cell.CELL_TYPE_BLANK) {
 								
 								error = 	 error + "\n" + "Row" + rowCnt + "Pol & Pol Sequence field is empty. Excel file cannot be uploaded.";
								check = false;
								
 							} else {
 								
 								String polName = "";
 								String polSeq = "";
 								
 								if (polcode.getStringCellValue().contains("-")) {
 									String array1[] = polcode.getStringCellValue().split("-");

 									polSeq = array1[0];
 									polName = array1[1];
  	 								if (objSlotMessageDAO.checkPortSeq(polName, Integer.parseInt(polSeq), objFileUploadBean.getVoyage()) == 0) {
  	 									error = 	 error + "\n" + "Row" + rowCnt + "The Pol port should contains Sequence";
  	 									check = false;
   	 								}else {
  	 									objFileUploadBean.setPol(polcode.getStringCellValue());
  	 									check = true;
  	 								}
  								} else {
 									
 									error = 	 error + "\n" + "Row" + rowCnt + "The Pol port should contains Pol Sequence";
 									check = false;
  								}
 						 
						}
 							
 							
 							Cell podcode = row.getCell(4);
 							if (podcode == null || podcode.getCellType() == Cell.CELL_TYPE_BLANK) {
 								
 								error = 	 error + "\n" + "Row" + rowCnt + "Pod & Pod Sequence field is empty";
								check = false;
								
 							} else {
 								
 								String polName = "";
 								String polSeq = "";
 								
 								if (podcode.getStringCellValue().contains("-")) {
 									String array1[] = podcode.getStringCellValue().split("-");

 									polSeq = array1[0];
 									polName = array1[1];
  	 								if (objSlotMessageDAO.checkPortSeq(polName, Integer.parseInt(polSeq), objFileUploadBean.getVoyage()) == 0) {
  	 									error = 	 error + "\n" + "Row" + rowCnt + "The Pod port should contains Sequence";
  	 									check = false;
   	 								}else {
  	 									objFileUploadBean.setPod(podcode.getStringCellValue());
  	 									check = true;
  	 								}
  								} else {
 									
 									error = 	 error + "\n" + "Row" + rowCnt + "The Pod port should contains Pol Sequence";
 									check = false;
  								}
 						 
						}
 							
 							
 				     Cell desti = row.getCell(5);
 					 if (desti == null || desti.getCellType() == Cell.CELL_TYPE_BLANK) {
 					 
 					 
 					 }else {
  							if (desti.getCellType() == Cell.CELL_TYPE_STRING) {
									
									objFileUploadBean.setDestination(desti.getStringCellValue().trim());
									 
								} 
								 
 						}
 					 
 					 
 					   Cell bookingnum = row.getCell(6);
 	 					 if (bookingnum == null || bookingnum.getCellType() == Cell.CELL_TYPE_BLANK) {
 	 					 
 	 					 
 	 					 }else {
 	  							if (bookingnum.getCellType() == Cell.CELL_TYPE_STRING) {
  										objFileUploadBean.setBookingNo(bookingnum.getStringCellValue().trim());
  									} 
 									 
 	 						}
 	 					 
 	 					 
 	 					 Cell grossweigh = row.getCell(7);
 	 					 if (grossweigh == null || grossweigh.getCellType() == Cell.CELL_TYPE_BLANK) {
 	 					 
 	 					 
 	 					 }else {
 	  							if (grossweigh.getCellType() == Cell.CELL_TYPE_STRING) {
 	  								
  										objFileUploadBean.setGrossWeight(grossweigh.getStringCellValue().trim());
  										
  									} else if (grossweigh.getCellType() == Cell.CELL_TYPE_NUMERIC) {
  										
  										String gr = grossweigh.toString();  	
   										objFileUploadBean.setGrossWeight(gr);

  										
  									}
 									 
 	 						}
 							
 	 					 
 	 					 
 	 					 Cell netweigh = row.getCell(8);
 	 					 if (netweigh == null || netweigh.getCellType() == Cell.CELL_TYPE_BLANK) {
 	 					 
 	 					 
 	 					 }else {
 	  							if (netweigh.getCellType() == Cell.CELL_TYPE_STRING) {
 	  								
  										objFileUploadBean.setNetWeight(netweigh.getStringCellValue().trim());
  										
  									} else if (netweigh.getCellType() == Cell.CELL_TYPE_NUMERIC) {
  										
  										String netw = netweigh.toString();  	
   										objFileUploadBean.setNetWeight(netw);

  										
  									}
 									 
 	 						}
 	 					 
 	 					 
 	 					 Cell outpack = row.getCell(9);
 	 					 if (outpack == null || outpack.getCellType() == Cell.CELL_TYPE_BLANK) {
 	 						 
 	 						    error = 	 error + "\n" + "Row" + rowCnt + "Number and Type of Outer Packing should not be Empty";
								check = false;
 	 					 
 	 					 }else {
 	  							if (outpack.getCellType() == Cell.CELL_TYPE_STRING) {
 	  								
  										objFileUploadBean.setOuterPacking(outpack.getStringCellValue().trim());
  										
  										
  									} else if (outpack.getCellType() == Cell.CELL_TYPE_NUMERIC) {
  										
  										String opac = outpack.toString();  	
   										objFileUploadBean.setOuterPacking(opac);

  										
  									}
 									 
 	 						}
 	 					 
 	 					 
 	 					 
 	 					 Cell inpack = row.getCell(10);
 	 					 if (inpack == null || inpack.getCellType() == Cell.CELL_TYPE_BLANK) {
 	 						 
 	 						    error = 	 error + "\n" + "Row" + rowCnt + "Number and Type of Inner Packing should not be Empty";
								check = false;
 	 					 
 	 					 }else {
 	  							if (inpack.getCellType() == Cell.CELL_TYPE_STRING) {
 	  								
  										objFileUploadBean.setInnerPacking(inpack.getStringCellValue().trim());
  										
  										
  									} else if (inpack.getCellType() == Cell.CELL_TYPE_NUMERIC) {
  										
  										String opac = inpack.toString();  	
   										objFileUploadBean.setInnerPacking(opac);

  										
  									}
 									 
 	 						}
 	 					 
 	 					 
 	 					 Cell untest = row.getCell(11);
 	 					 if (untest == null || untest.getCellType() == Cell.CELL_TYPE_BLANK) {
 	 						 
 	 						    error = 	 error + "\n" + "Row" + rowCnt + "Is Outer Packing U.N Test Marked   should not be Empty";
								check = false;
 	 					 
 	 					 }else {
 	  							 
 	 						      if (untest.getCellType() == Cell.CELL_TYPE_STRING) {
   										objFileUploadBean.setTestMarked(untest.getStringCellValue().trim());
   									 } else {
   										 error = 	 error + "\n" + "Row" + rowCnt + "Is Outer Packing U.N Test Marked   is not Valid";
  										 check = false;
   									}
  	 						}
 	 					 
 	 					 
 	 					 Cell unno = row.getCell(12);
 	 					 if (unno == null || unno.getCellType() == Cell.CELL_TYPE_BLANK) {
  	 					 }else {
 	  							if (unno.getCellType() == Cell.CELL_TYPE_STRING) {
 	  								
  										objFileUploadBean.setUnNo(unno.getStringCellValue().trim());
  										
  									} else if (unno.getCellType() == Cell.CELL_TYPE_NUMERIC) {
  										
  										String unnn = unno.toString();  	
   										objFileUploadBean.setUnNo(unnn);

  										
  									}
 									 
 	 						}
 	 					 
 	 					 
 	 					Cell propShip = row.getCell(13);
	 					 if (propShip == null || propShip.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
 	 					 }else {
	  							if (propShip.getCellType() == Cell.CELL_TYPE_STRING) {
   										objFileUploadBean.setShippingName(propShip.getStringCellValue().trim());
  									}  
									 
	 						}
 	 					 
	 					 
	 					 Cell techName = row.getCell(14);
	 					 if (techName == null || techName.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
	  							if (techName.getCellType() == Cell.CELL_TYPE_STRING) {
	  								
  										objFileUploadBean.setTechnicalName(techName.getStringCellValue().trim());
  										
 									}  
									 
	 						}
	 					 
	 					 
	 					Cell imocls = row.getCell(15);
	 					 if (imocls == null || imocls.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
	  							if (imocls.getCellType() == Cell.CELL_TYPE_STRING) {
	  								
 										objFileUploadBean.setDgClass(imocls.getStringCellValue().trim());
 										
									}  
									 
	 						}
	 					 
	 					 
	 				     Cell packGrp = row.getCell(16);
	 					 if (packGrp == null || packGrp.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
	  							if (packGrp.getCellType() == Cell.CELL_TYPE_STRING) {
	  								
	  								String pkcheck = packGrp.getStringCellValue().trim();	
	  								
	  								   if (pkcheck.equals("I") || pkcheck.equals("II")|| pkcheck.equals("III")|| pkcheck.equals("IV")|| pkcheck.equals("V")) {
 	  									   
 	  									 objFileUploadBean.setPackingGroup(packGrp.getStringCellValue().trim());
 	  									 
	  								   }
										
										
									}  
									 
	 						}
	 					 
	 					Cell fpoint = row.getCell(17);
	 					 if (fpoint == null || fpoint.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
	  							if (fpoint.getCellType() == Cell.CELL_TYPE_STRING) {
	  								
										objFileUploadBean.setFlashPoint(fpoint.getStringCellValue().trim());
										
									}  
									 
	 						}
	 					 
	 					 
	 					Cell asub = row.getCell(18);
	 					 if (asub == null || asub.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
	  							if (asub.getCellType() == Cell.CELL_TYPE_STRING) {
	  								
										objFileUploadBean.setSubsidaryLevel(asub.getStringCellValue().trim());
										
									}  
									 
	 						}
	 					 
	 					 
	 					Cell emsnum = row.getCell(19);
	 					 if (emsnum == null || emsnum.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
	  							if (emsnum.getCellType() == Cell.CELL_TYPE_STRING) {
	  								
										objFileUploadBean.setEmsMfagNo(emsnum.getStringCellValue().trim());
										
									}  
									 
	 						}
	 					 
	 					 
	 					Cell marine = row.getCell(20);
	 					 if (marine == null || marine.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
	  							if (marine.getCellType() == Cell.CELL_TYPE_STRING) {
	  								
	  								String checkm  =  marine.getStringCellValue().trim();	  	
	  								
	  								if (checkm.equalsIgnoreCase("Yes") || checkm.equalsIgnoreCase("No") || checkm.equalsIgnoreCase("Y")|| checkm.equalsIgnoreCase("N")) {
	  									
	  									if (checkm.equalsIgnoreCase("Yes")) {
	  										
	  										objFileUploadBean.setMarinePollutant("Y");
	  										
	  									} else if (checkm.equalsIgnoreCase("No")) {
	  										
	  										objFileUploadBean.setMarinePollutant("N");
	  									}else {
 	  										objFileUploadBean.setMarinePollutant(checkm.toUpperCase());
	  									}
	  									
	  									
	  								}
	  								
										
										
									}  
									 
	 						}
	 					 
	 					 
	 					Cell state = row.getCell(21);
	 					 if (state == null || state.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
	  							if (state.getCellType() == Cell.CELL_TYPE_STRING) {
	  								
	  								String checks  =  state.getStringCellValue().trim();	  	
	  								
	  								if (checks.equalsIgnoreCase("Solid") || checks.equalsIgnoreCase("gas")|| checks.equalsIgnoreCase("liquid")) {
 	  									objFileUploadBean.setSolidLiquid(checks.toLowerCase());
	  								}
 									}  
									 
	 						}
 	 					 
	 					 
	 					Cell capadrum = row.getCell(22);
	 					 if (capadrum == null || capadrum.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
	 						 
	  							if (capadrum.getCellType() == Cell.CELL_TYPE_STRING) {
								
	  								objFileUploadBean.setDrumCapacity(capadrum.getStringCellValue().trim());
										
									}  
									 
	 						}
	 					 
	 					 
	 					 Cell emerg = row.getCell(23);
	 					 if (emerg == null || emerg.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
	 						 
	  							if (emerg.getCellType() == Cell.CELL_TYPE_STRING) {
								
	  								objFileUploadBean.setEmergencyContact(emerg.getStringCellValue().trim());
										
									}  
									 
	 						}
	 					 
	 					 
	 					Cell limitQty = row.getCell(24);
	 					 if (limitQty == null || limitQty.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
	  							if (limitQty.getCellType() == Cell.CELL_TYPE_STRING) {
	  								
	  								String limitQt  =  limitQty.getStringCellValue().trim();	  	
	  								
	  								if (limitQt.equalsIgnoreCase("Yes") || limitQt.equalsIgnoreCase("No") || limitQt.equalsIgnoreCase("Y")|| limitQt.equalsIgnoreCase("N")) {
	  									
	  									if (limitQt.equalsIgnoreCase("Yes")) {
	  										
	  										objFileUploadBean.setLimitedQty("Y");
	  										
	  									} else if (limitQt.equalsIgnoreCase("No")) {
	  										
	  										objFileUploadBean.setLimitedQty("N");
	  									}else {
 	  										objFileUploadBean.setLimitedQty(limitQt.toUpperCase());
	  									}
	  									
	  									
	  								}
	  								
										
										
									}  
									 
	 						}
	 					 
 	 					 
	 					 
	 					Cell excepQty = row.getCell(25);
	 					 if (excepQty == null || excepQty.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
	  							if (excepQty.getCellType() == Cell.CELL_TYPE_STRING) {
	  								
	  								String excepQt  =  excepQty.getStringCellValue().trim();	  	
	  								
	  								if (excepQt.equalsIgnoreCase("Yes") || excepQt.equalsIgnoreCase("No") || excepQt.equalsIgnoreCase("Y")|| excepQt.equalsIgnoreCase("N")) {
	  									
	  									if (excepQt.equalsIgnoreCase("Yes")) {
	  										
	  										objFileUploadBean.setExceptedQty("Y");
	  										
	  									} else if (excepQt.equalsIgnoreCase("No")) {
	  										
	  										objFileUploadBean.setExceptedQty("N");
	  									}else {
	  										objFileUploadBean.setExceptedQty(excepQt.toUpperCase());
	  									}
	  									
	  									
	  								}
	  								
										
										
									}  
									 
	 						}
	 					 
	 					 
	 					 Cell remarks = row.getCell(26);
	 					 if (remarks == null || remarks.getCellType() == Cell.CELL_TYPE_BLANK) {
	 						 
	 					 }else {
 	  					 
	 						 if (remarks.getCellType() == Cell.CELL_TYPE_STRING) {
								
	  								 objFileUploadBean.setRemarks(remarks.getStringCellValue().trim());
										
									}  
									 
	 						}
 							
 							
  							if(check) {
 								dangerousGoodsList.add(objFileUploadBean);
 							}
  							if (!error.equalsIgnoreCase("")) {
 								errorList.add(error);
 							}
 						 
						
					}

				}
				
				
				
			}
			
			int i = 0;
			if (errorList.size() == 0 && i <= 1) {
				
				 filePath = fileName;
				 //fileWrite(file, filePath, fileExtn);
				 
				 if (dangerousGoodsList.size() >0) {
					 
					 alertMsg = objBillOfLaddingDAO.uploadFile(dangerousGoodsList, objFileUploadBean);
					 
					 if (!alertMsg.contains("Uploaded")) {
						 
						 success = false;
						 resultBean.setMessage("Failed to update the uploaded Records... = "+alertMsg);
						 
					 }else {
						 success = true;
						 
					 }
					 
				 }else {
					 
					 success = false;
					 resultBean.setMessage("Error in Uploading details...");
					 
				 }
				 
				
 			}else {
				success = false;
				
				if (errorList.size() > 0) {
 
					List<String> answer = new ArrayList<>();

					for (String str : errorList)
						for (String s : str.split("\n")) {
							if (!s.isEmpty()) {
								answer.add(s);
							}
 						}
					resultBean.setSuccess(false);
					resultBean.setErrorList(answer);
 
				}
				
			}
			resultBean.setSuccess(success);
			
  		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

		return resultBean;
	}
	
	private String fileWrite(MultipartFile file, String filePathStr, String fileExt) {
		String fileName = "";
		FileOutputStream out = null;
		try {
			String contentType = file.getContentType();
			fileName = file.getOriginalFilename();
			int fileSize = (int) file.getSize();
			byte[] fileData = file.getBytes();

			String dateTime = new SimpleDateFormat("dd-MM-yyyy HHmmss").format(Calendar.getInstance().getTime());

			String filePath = ConfigurationProps.slotMessageFilesPath;
			fileName = filePath + "/SlotMessage_" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "/SlotMessage_" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;

			} else {
				System.out.println("File not found!");
			}
			out = new FileOutputStream(fileName, false);
			out.write(fileData);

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



	@Override
	public String bulkUploadfile(MultipartFile file) throws IOException {
		ArrayList<SlotMessageFileUploadBean> slotList = new ArrayList<>();
		String alertMsg = "";
		String quantityAlert = "";
		DangerousGoodsFileUploadBean objFileUploadBean1 = new DangerousGoodsFileUploadBean();

		List<DangerousGoodsFileUploadBean> DangerousGoodsFileUploadBeanList = new ArrayList<>();
		boolean check = true;
		String sContainersCount = null;
		String serviceCompany=null;
		InputStream fileobj=file.getInputStream();
	   String fileName=file.getOriginalFilename();	
		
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
			Row row = sheet.getRow(0);

			if (row == null) {
				quantityAlert = "Vessel Voyage name is empty. Excel file cannot be uploaded.";
				check = false;

			} else {

				Cell vesselVoy = row.getCell((short) 1);
				if (vesselVoy == null) {
					quantityAlert = "Vessel Voyage name is empty. Excel file cannot be uploaded.";
					check = false;
				} else {
//					if (objSlotMessageDAO.checkVessel(vesselVoy.getStringCellValue().trim()) == 0) {
//					//	quantityAlert += vesselVoy.getStringCellValue() + " : Vessel Voyage is not available or wrong";
//					//	check = false;
//					} else {
						objFileUploadBean1.setVessel(vesselVoy.getStringCellValue().trim());
				//	}

				}
				if (objFileUploadBean1.getVessel() == "") {
					quantityAlert = "Vessel Voyage name is empty. Excel file cannot be uploaded.";
					check = false;
				}
			}
			
			for (int rowCount = 2; rowCount <= sheet.getLastRowNum(); rowCount++) {
				DangerousGoodsFileUploadBean objFileUploadBean = new DangerousGoodsFileUploadBean();
				int cellCount=0;
				Row row1 = sheet.getRow(rowCount);
				
				objFileUploadBean.setVessel(objFileUploadBean1.getVessel());

				
				Cell containerNo = row1.getCell((short) cellCount);
				if(containerNo.getStringCellValue() == null || containerNo.getStringCellValue() == "" || containerNo.getStringCellValue().equalsIgnoreCase("")
					||	 containerNo.getStringCellValue().isEmpty()){
					//throw new CustomException("Container No is empty!");
					alertMsg="Container No is empty!";
					throw new CustomException("Container No is empty!");
				}
				objFileUploadBean.setContainerNo(containerNo.getStringCellValue());
				cellCount++;
				
				Cell lineOperator = row1.getCell((short) cellCount);
				objFileUploadBean.setLineOperator(lineOperator.getStringCellValue());
				cellCount++;
				
				
				Cell boxOperator = row1.getCell((short) cellCount);
				objFileUploadBean.setBoxOperator(boxOperator.getStringCellValue());
				cellCount++;
				
				Cell bookingNo = row1.getCell((short) cellCount);
				objFileUploadBean.setBookingNo(bookingNo.getStringCellValue());
				cellCount++;
				
				Cell approvalRefNo = row1.getCell((short) cellCount);
				objFileUploadBean.setApprovalRefNo(approvalRefNo.getStringCellValue());
				cellCount++;
				
				Cell pol = row1.getCell((short) cellCount);
				objFileUploadBean.setPol(pol.getStringCellValue());
				cellCount++;
				
				Cell pod = row1.getCell((short) cellCount);
				objFileUploadBean.setPod(pod.getStringCellValue());
				cellCount++;
				
				Cell type = row1.getCell((short) cellCount);
				objFileUploadBean.setContainerType(type.getStringCellValue());
				cellCount++;
				
				Cell count = row1.getCell((short) cellCount);
				objFileUploadBean.setCount(count.getNumericCellValue());
				cellCount++;
				
				Cell imo = row1.getCell((short) cellCount);
				objFileUploadBean.setImo(imo.getNumericCellValue());
				cellCount++;
				
				Cell unno = row1.getCell((short) cellCount);
				objFileUploadBean.setUnno(unno.getNumericCellValue());
				cellCount++;
				
				Cell pg = row1.getCell((short) cellCount);
				objFileUploadBean.setPg(pg.getNumericCellValue());
				cellCount++;
				
				Cell ltq = row1.getCell((short) cellCount);
				objFileUploadBean.setLtq(ltq.getNumericCellValue());
				cellCount++;
				
				Cell mp = row1.getCell((short) cellCount);
				objFileUploadBean.setMp(mp.getNumericCellValue());
				cellCount++;
				
				Cell dgclass = row1.getCell((short) cellCount);
				objFileUploadBean.setDgClass(dgclass.getNumericCellValue());
				cellCount++;
				
				DangerousGoodsFileUploadBeanList.add(objFileUploadBean);
				}
				
			 alertMsg=objBillOfLaddingDAO.saveDGRecordUpload(DangerousGoodsFileUploadBeanList);
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return alertMsg;
	}



	@Override
	public List<DangerousGoodsFileUploadBean> getdetaillist(String voyage ) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getdetaillist(voyage);
	}



	@Override
	public DangerousGoodsResultBean bulkApprove(List<DangerousGoodsFileUploadBean> dgBean) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.bulkApprove(dgBean);
	}



	@Override
	public DangerousGoodsResultBean bulkApproveReject(List<DangerousGoodsFileUploadBean> dgBean) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.bulkApproveReject(dgBean);
	}



	@Override
	public void insertFiles(String dgno, String fileName, String filepath) {
		objBillOfLaddingDAO.insertFiles(dgno,fileName,filepath);
		
	}



	@Override
	public String uploadfileNew(MultipartFile file) { 
 		 return objBillOfLaddingDAO.uploadfileNew(file); 
	 
	}



	@Override
	public DangerousGoodsResultBean updateasAppr(DangerousGoodsBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return  objBillOfLaddingDAO.updateasAppr(dgBean,request) ;
	}



	@Override
	public DangerousGoodsResultBean updtasreject(DangerousGoodsBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.updtasreject(dgBean,request) ;
	}



	@Override
	public boolean deleteDgGoods(Integer dNo) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.deleteDgGoods(dNo);
	}



	@Override
	public DangerousGoodsResultBean  getDGTicketsync() throws Exception {
 		
		System.out.println("DG Sync Starts.....");
    
        String host = "outlook.office365.com";
        String user = "appsupport@marsaocean.com";
        String clientId = "c42de536-b021-41e3-b126-339e84e8b516";
        String clientSecret = "kmZ8Q~2eQDD4X5-FCcX89IRPA_X0YGQdNkGaxcfB";
        String objectId = "49d2a78e-2c14-4c08-82a8-dc30921fa08e";
        
        DangerousGoodsResultBean result = new DangerousGoodsResultBean();

        String dateTimePattern = "ddMMyyyy";
		SimpleDateFormat format = new SimpleDateFormat(dateTimePattern);
		String datetime = format.format(new Date());
		
		//String scheduleId = "SCH0021";
 		System.out.println("DG Sync Properties crossed.....");
		try {
			
			System.out.println("DG Sync at connection....."+user);
			
			  

			String accessToken = getAccessToken(clientId, clientSecret);
			
//			System.out.println("Access token : "+accessToken);
  
		            
				  String graphApiUrl = "https://graph.microsoft.com/v1.0/users/" + objectId + "/mailFolders/inbox/messages";
		            String graphApiResponse = makeGraphApiCall(graphApiUrl, accessToken);
		         
		            // Commented on 17/02/2025 by Moorthy
//		            LocalDate hardcodedDate = LocalDate.of(2023, Month.DECEMBER, 20);
		            LocalDate hardcodedDate = LocalDate.of(2024, Month.DECEMBER, 30);

		            // Get the current date and time
		            Instant currentInstant = hardcodedDate.atStartOfDay(ZoneOffset.UTC).toInstant();
;
		            OffsetDateTime currentDateTime = OffsetDateTime.ofInstant(currentInstant, ZoneId.systemDefault());

 		            List<DangerousGoodsTktBean> tktCreateList = new ArrayList<>();
		            ObjectMapper objectMapper = new ObjectMapper();
		            JsonNode jsonNode = objectMapper.readTree(graphApiResponse);
		            JsonNode messagesNode = jsonNode.get("value");
		             
		            
		            for (JsonNode messageNode : messagesNode) {
		            	
		            	DangerousGoodsTktBean bean =  new DangerousGoodsTktBean();
		            	
			            OffsetDateTime receivedDateTime = OffsetDateTime.parse(messageNode.get("receivedDateTime").asText());
         
//			             System.out.println(receivedDateTime +"----"+ currentDateTime);
			            
		            	 if (receivedDateTime.isAfter(currentDateTime)) {
 		            	    String tomail ="";
		            	   JsonNode toNode = messageNode.get("toRecipients");
			                if (toNode != null && toNode.isArray()) {
			                	
			                    for (JsonNode recipient : toNode) {
			                        String receiverId = recipient.get("emailAddress").get("address").asText();
			                        if (tomail.isEmpty()) {
 			                        	tomail =receiverId;
			                        }else {
 			                        	tomail = tomail+","+receiverId;
			                        }
 			                    }
			                }  
//	  		                System.out.println("Mail sub :"+messageNode.get("subject").asText());

			                
	  		              String receiveDt = messageNode.get("receivedDateTime").asText();


			                ZonedDateTime utcDateTime = ZonedDateTime.parse(receiveDt, DateTimeFormatter.ISO_DATE_TIME);
			                ZonedDateTime istDateTime = utcDateTime.withZoneSameInstant(java.time.ZoneId.of("Asia/Kolkata"));
			                DateTimeFormatter istFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
			                String istFormatted = istDateTime.format(istFormatter);


  		                //System.out.println("Mail sub :"+messageNode.get("subject").asText()+"----" + messageNode.get("conversationId").asText());
   		                
  		                bean.setConversationID(messageNode.get("conversationId").asText());
  		                bean.setInternetMsgId(messageNode.get("internetMessageId").asText());
		            	bean.setFromMailId(messageNode.get("sender").get("emailAddress").get("address").asText());
		            	bean.setSubject(messageNode.get("subject").asText());
		            	bean.setReceivedDate(istFormatted);
		            	bean.setToMailId(tomail);
 		                tktCreateList.add(bean);
		            }
		            }
		            
		            

		            result.setSuccess(true);
		            if (tktCreateList.size() != 0) {
		            	
		            	result =	objBillOfLaddingDAO.TktAutoCreateDuringSync(tktCreateList);
		            }
		            
		            
 		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
			result.setMessage("Error  in Mail Sync.."+e.getMessage());
  
 		}finally { 
			
			
		}
		return result;
		
	}




	private String makeGraphApiCall(String apiUrl, String accessToken) throws IOException, URISyntaxException {
        CloseableHttpClient client = HttpClients.createDefault();
        
        // Commented on 17/02/2025 by Moorthy
//        URI uri = new URIBuilder(apiUrl).setParameter("$top", "10000").setParameter("$orderby", "receivedDateTime desc") .build();
        URI uri = new URIBuilder(apiUrl).setParameter("$top", "500").setParameter("$orderby", "receivedDateTime desc") .build();

        HttpGet httpGet = new HttpGet(uri);
        httpGet.addHeader("Authorization", "Bearer " + accessToken);

        try (CloseableHttpResponse response = client.execute(httpGet)) {
            if (response.getStatusLine().getStatusCode() == 200) {
                // Read and return the API response
                return EntityUtils.toString(response.getEntity());
            } else {
                throw new RuntimeException("Graph API call failed with status code: " + response.getStatusLine().getStatusCode());
            }
        }
    }

	public static String getAccessToken(String clientId, String clientSecret) throws Exception {
        // Set the token endpoint URL
        String tokenEndpoint = "https://login.microsoftonline.com/8048f916-b2e3-4b7f-b08d-17ad562448a4/oauth2/v2.0/token";
        // Replace YOUR_TENANT_ID with your actual tenant ID

        // Prepare the token request parameters
        List<BasicNameValuePair> data = new ArrayList<>();
        data.add(new BasicNameValuePair("grant_type", "client_credentials"));
        data.add(new BasicNameValuePair("client_id", clientId));
        data.add(new BasicNameValuePair("client_secret", clientSecret));
        data.add(new BasicNameValuePair("scope", "https://graph.microsoft.com/.default"));

        // Create the HTTP client and request
        HttpClient client = HttpClients.createDefault();
        HttpPost request = new HttpPost(tokenEndpoint);
        request.setHeader("Content-Type", "application/x-www-form-urlencoded");
        request.setEntity(new UrlEncodedFormEntity(data, StandardCharsets.UTF_8));

        // Send the token request and handle the response
        HttpResponse response = client.execute(request);

        if (response.getStatusLine().getStatusCode() == 200) {
            // Parse the JSON response to extract the access token
            HttpEntity entity = response.getEntity();
            BufferedReader reader = new BufferedReader(new InputStreamReader(entity.getContent()));
            StringBuilder jsonResponse = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                jsonResponse.append(line);
            }

            // Extract the access token from the JSON response
            String accessToken = jsonResponse.toString().split("\"access_token\":\"")[1].split("\"")[0];
            return accessToken;
        } else {
            throw new RuntimeException("Failed to obtain access token. HTTP Status Code: " + response.getStatusLine().getStatusCode());
        }
    }

	


	@Override
	public DangerousGoodsResultBean updateCreateTktDG(String fromMailId, String toId, String subject, String recvTime, String openButtonTime, String mailContnt) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.updateCreateTktDG( fromMailId,  toId,  subject,  recvTime,  openButtonTime,  mailContnt);
	}



	@Override
	public String updatecloseTktDG(String fromMailId, String subject) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.updatecloseTktDG( fromMailId,  subject);
	}



	@Override
	public String updateopenTktDG(String fromMailId, String subject) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.updateopenTktDG(fromMailId,subject);
	}



	@Override
	public List<DangerousGoodsTktBean> tktList(DangerousGoodsTktBean dgBean) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.tktList(dgBean);
	}



	@Override
	public String closeTktDG(String internetmsgid, String closeby) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.closeTktDG(internetmsgid,closeby);
	}



	@Override
	public String openTktDG(String openby,String internetmsgid) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.openTktDG(openby,internetmsgid);
	}



	@Override
	public String generateExcelReport(DangerousGoodsTktBean objRequestBean, String path, String number) {
 		String fileName = "";
		
		String Formcode = "F3541";
		String Exporttype=".xlsx";
		String ExportName="DG_Ticket_Report";
		
		List<DangerousGoodsTktBean> list = objBillOfLaddingDAO.tktList(objRequestBean);

		
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font = wb.createFont();
			XSSFColor my_color_flag = new XSSFColor(new java.awt.Color(130, 157, 196));
			
 			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			mainHeaderStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
			mainHeaderStyle.setFillForegroundColor(my_color_flag);	

			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);
			
			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			XSSFColor newcolor = new XSSFColor(new java.awt.Color(165, 212, 118));

			Font font1 = wb.createFont();
			font1.setFontHeight((short) 150);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			subHeaderStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
			subHeaderStyle.setFillForegroundColor(newcolor);
			
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font fonts1 = wb.createFont();
			fonts1.setFontHeight((short) 50);
			fonts1.setFontName("Arial");
			fonts1.setColor(HSSFColor.BLACK.index);
			fonts1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fonts1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(fonts1);
 			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			
			Sheet sheet1 = wb.createSheet("DG TICKET REPORT");
 			setExcelSubHeader(sheet1,list,objRequestBean, mainHeaderStyle,subHeaderStyle,my_style2);
 			
			
			for (int i = 0; i < 4; i++) {
				sheet1.autoSizeColumn(i);
			}
			writeExcel(wb, path, number);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
		}



	private void writeExcel(XSSFWorkbook myWorkBook, String filePath, String number) {
		//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
		String l_str_file_out = filePath  + "/DG_Ticket_Report" + number + ".xlsx";
		FileOutputStream fileOut = null;
 		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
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

 


	private void setExcelSubHeader(Sheet sheet1, List<DangerousGoodsTktBean> list, DangerousGoodsTktBean objRequestBean, XSSFCellStyle mainHeaderStyle,XSSFCellStyle subHeaderStyle, XSSFCellStyle my_style2) {


		try {
			
			int rowNumber = 0;			
			int count = 0;			

			Row rowHead = sheet1.createRow(rowNumber);
			rowHead.setHeight((short) 700);
			
			Cell cellH = rowHead.createCell(rowNumber++);
			cellH.setCellStyle(mainHeaderStyle);
			cellH.setCellValue("DG TICKET REPORT - "+objRequestBean.getFromDate()+" to "+ objRequestBean.getToDate());
			sheet1.addMergedRegion(new CellRangeAddress(0,1,0,19)); 

			
			
			Row row0 = sheet1.createRow(3);
			row0.setHeight((short) 500);
			subHeaderStyle.setWrapText(true);

		    Cell cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("S NO");
			


			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DG TKT ID	");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Mail Subject	");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Received From	");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Received Date	");

			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ticket Status");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ticket Open By");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Open Status Date/time");
			
			
		 
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Follow-up By");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Follow - up On ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Follow - up  Remarks ");
			
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pending Owner's Approval By");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pending Owner's Approval On ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pending Owner's Approval  Remarks ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Owner's Approval By ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Owner's Approval On ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Owner's Approval  Remarks ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Approved By");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Approved On ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Approved  Remarks ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rejected By ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rejected On ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rejected  Remarks ");
			
			
			
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TAT");
			
			Integer record = 4;
			int sno = 1;
			for (DangerousGoodsTktBean values : list) {
				
				   int checkc = 0;
				   Row row01 = sheet1.createRow(record++);

				    Cell cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);					
				    cell2.setCellValue(sno++);
					
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getDgTktNo());
					
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getSubject());
					
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getFromMailId());
					
				    
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getReceivedDate());
					
				    
				    

				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getStatus());
				    
				    

				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getOpenBy());
				    
				    

				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getOpenDt());
				    
				     
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getFollow_by());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getFollow_date());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getFollow_remarks());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getPoaby());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getPoadt());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getPoarem());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getOarby());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getOardt());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getOarrem());
				    
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getApproved_by());
				    
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getApproved_date());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getApproved_remarks());
				    
				    
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getRejected_by());
				    
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getRejected_date());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getRejected_remarks());
				    
				    
				     

				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getTat());
				    
				 
				
				
			}
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}

}



	@Override
	public String deleteTktDG(String internetmsgid, String deleteBy) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.deleteTktDG(internetmsgid,deleteBy);
	}



	@Override
	public boolean deleteTkt(String dNo) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.deleteTkt(dNo);
	}



	@Override
	public String changeStatus(String updateby,String internetmsgid, String remarks, String actiontype) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.changeStatus(updateby,internetmsgid,remarks,actiontype);
	}



	@Override
	public DGstatisticsBean dgstatscnt(DGstatisticsBean objRequestBean) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.dgstatscnt(  objRequestBean);
	}



	@Override
	public DangerousGoodsResultBean getDgPieforAprRejStats(DGstatisticsBean objRequestBean) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getDgPieforAprRejStats(objRequestBean);
	}



	@Override
	public DangerousGoodsResultBean getCountDetails(String status, String month, String year) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getCountDetails(status,month,year);
	}



	@Override
	public String generateCountDetailsExcel(DangerousGoodsTktBean objRequestBean, String exportFilesPath, String number) {



 		String fileName = "";
		
 		DangerousGoodsResultBean rstbean =  new  DangerousGoodsResultBean();
		
 		rstbean = objBillOfLaddingDAO.getCountDetails(objRequestBean.getStatus(),objRequestBean.getMonth(),objRequestBean.getYear());
		
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font = wb.createFont();
			XSSFColor my_color_flag = new XSSFColor(new java.awt.Color(130, 157, 196));
			
 			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			mainHeaderStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
			mainHeaderStyle.setFillForegroundColor(my_color_flag);	

			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);
			
		 

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			XSSFColor newcolor = new XSSFColor(new java.awt.Color(165, 212, 118));

			Font font1 = wb.createFont();
			font1.setFontHeight((short) 150);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			subHeaderStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
			subHeaderStyle.setFillForegroundColor(newcolor);
			
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font fonts1 = wb.createFont();
			fonts1.setFontHeight((short) 50);
			fonts1.setFontName("Arial");
			fonts1.setColor(HSSFColor.BLACK.index);
			fonts1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fonts1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(fonts1);
 			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			
			Sheet sheet1 = wb.createSheet("DG TICKET  STATS - "+objRequestBean.getStatus()+" "+objRequestBean.getStatsCount());
			
			
			
			setExcelSubHeaderStats(sheet1,rstbean.getCountList(),objRequestBean, mainHeaderStyle,subHeaderStyle,my_style2);
 			
 
 			
			
			for (int i = 0; i < 4; i++) {
				sheet1.autoSizeColumn(i);
			}
			writeExcelNew(wb, exportFilesPath, number,objRequestBean);
			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
		
		
	}



	private void setExcelSubHeaderStats(Sheet sheet1, List<DangerousGoodsTktBean> list, DangerousGoodsTktBean objRequestBean, XSSFCellStyle mainHeaderStyle,
			XSSFCellStyle subHeaderStyle, XSSFCellStyle my_style2) {


		try {
			
			int rowNumber = 0;			
			int count = 0;			

			Row rowHead = sheet1.createRow(rowNumber);
			rowHead.setHeight((short) 700);
			
			Cell cellH = rowHead.createCell(rowNumber++);
			cellH.setCellStyle(mainHeaderStyle);
			cellH.setCellValue("DG TICKET STATS REPORT - "+objRequestBean.getStatus().toUpperCase()+"  "+ objRequestBean.getStatsCount());
			sheet1.addMergedRegion(new CellRangeAddress(0,1,0,19)); 

			
			
			Row row0 = sheet1.createRow(3);
			row0.setHeight((short) 500);
			subHeaderStyle.setWrapText(true);

		    Cell cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("S NO");
			


			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DG TKT ID	");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Mail Subject	");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Received From	");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Received Date	");

			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ticket Status");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ticket Open By");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Open Status Date/time");
			
			
		 
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Follow-up By");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Follow - up On ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Follow - up  Remarks ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pending Owner's Approval By");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pending Owner's Approval On ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pending Owner's Approval Remarks ");			
			

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Owner's Approved By");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Owner's Approved On ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Owner's Approval Remarks ");	
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Approved By");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Approved On ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Approved  Remarks ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rejected By ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rejected On ");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rejected  Remarks ");
			
	
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TAT");
			
			Integer record = 4;
			int sno = 1;
			for (DangerousGoodsTktBean values : list) {
				
				   int checkc = 0;
				   Row row01 = sheet1.createRow(record++);

				    Cell cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);					
				    cell2.setCellValue(sno++);
					
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getDgTktNo());
					
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getSubject());
					
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getFromMailId());
					
				    
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getReceivedDate());
					
				    
				    

				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getStatus());
				    
				    

				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getOpenBy());
				    
				    

				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getOpenDt());
				    
				     
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getFollow_by());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getFollow_date());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getFollow_remarks());
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getPoaby());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getPoadt());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getPoarem());
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getOarby());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getOardt());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getOarrem());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getApproved_by());
				    
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getApproved_date());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getApproved_remarks());
				    
				    
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getRejected_by());
				    
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getRejected_date());
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getRejected_remarks());
				    
				    
				     

				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getTat());
				    
				 
				
				
			}
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}

}



	private void writeExcelNew(XSSFWorkbook wb, String filePath, String number, DangerousGoodsTktBean objRequestBean) {
		
		//"DG_STATS"+objRequestBean.getStatus()+ number+".xlsx"
		
 		String l_str_file_out = filePath  + "/DG_STATS" +objRequestBean.getStatus()+ number + ".xlsx";
		FileOutputStream fileOut = null;
 		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			wb.write(fileOut);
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



	@Override
	public DangerousGoodsResultBean updateRemarks(DangerousGoodsTktBean dgBean) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.updateRemarks(dgBean);
	}



	@Override
	public DangerousGoodsResultBean getFollowDetails(String tkt) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getFollowDetails(tkt);
	}



	@Override
	public Integer gettesttat() {

		Integer test  = 100;
		
		try {
			
	           // test = jdbcTemplate.queryForObject("select get_dg_nonweekend_tat( open_updated_date,rejected_date)  from  dangerous_goods  where dg_tkt_no  ='DGTKT2901202413416'", Integer.class);

	            
			
		}catch (Exception e) {
        e.printStackTrace();
        test = 000;
        }

		
		return test;
	}



	@Override
	public DangerousGoodsResultBean getDGstatsLineGraph(DGstatisticsBean objRequestBean) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getDGstatsLineGraph(objRequestBean);
	}



	@Override
	public List<SelectivityBean> getDgUsersList() {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getDgUsersList();
	}



	 
 



 

}
 
