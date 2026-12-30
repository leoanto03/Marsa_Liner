package com.feedertech.salesmktg.ratecontrol;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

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
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationDAO;

@Service
public class RateControlServiceImpl implements RateControlService {

	@Autowired
	RateControlDAO objrateControlDAO;
	@Autowired
	QuotationDAO objQuotationDAO;
	@Override
	public List<RateControlBean> getRateControlList(int limit, int offset) throws Exception {
		return objrateControlDAO.getRateControlList(limit, offset);
	}

	@Override
	public List<RateControlBean> getContainerTypeList() throws Exception {
		return objrateControlDAO.getContainerTypeList();
	}

	@Override
	public boolean addRateControl(RateControlBean objRateControlBean) throws Exception {
		return objrateControlDAO.addRateControl(objRateControlBean);
	}

	@Override
	public RateControlBean getRateControlEditList(String rateControlCode) throws Exception {
		return objrateControlDAO.getRateControlEditList(rateControlCode);
	}

	@Override
	public boolean deleteRateControl(String rCode) throws Exception {
		return objrateControlDAO.deleteRateControl(rCode);
	}

	@Override
	public boolean updateRateControl(RateControlBean objRateControlBean) throws Exception {
		return objrateControlDAO.updateRateControl(objRateControlBean);
	}
	
	@Override
	public boolean savePayerDetail(RateControlBean objRateControlBean,String mlocode) throws Exception {
		return objrateControlDAO.savePayerDetail(objRateControlBean,mlocode);
	}


	@Override
	public List getPort() throws CustomException {
		return objrateControlDAO.getPort();
	}

	@Override
	public int checkRateControl(RateControlBean ibean) {
		return objrateControlDAO.checkRateControl(ibean);
	}

	@Override
	public List<RateControlBean> getRateControlValidList(int limit, int offset) throws Exception {
		return objrateControlDAO.getRateControlValidList(limit,offset);
	}
	@Override
	public void exportExcel(String filename,String path)  {
	
		try {
			List<RateControlBean> list=objrateControlDAO.getRateControlList(0, 10000);
			if (list.size() == 0) {
				RateControlBean bean=new RateControlBean();
				 list.add(bean);
			}
			if (list.size() > 0) {
				String fName = "/"+filename+".xls";
				String fileName = path + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("CONTROL CODE","POL","POD","CATEGORY","FROM DATE","TO DATE","M20 FLOOR","M20 CEIL","M40 FLOOR","M40 CEIL","M45 FLOOR","M45 CEIL","D20 FLOOR",
							"D20 CEIL","D40 FLOOR","D40 CEIL","D45 FLOOR","D45 CEIL"
							 );
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "rateControlCode,pol,pod,category,fromdate,todate,m20floor,m20ceil,m40floor,m40ceil,m45floor,m45ceil,d20floor,d20ceil,d40floor,d40ceil,d45floor,d45ceil", os);
				} catch (Exception e) {
				}
	 
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}catch (Exception e1) {
			e1.printStackTrace();
		}

		
	}
	@Override
	public String bulkUploadFile(MultipartFile file, HttpServletRequest request) {


		String alertmsg = "";
		ArrayList detailList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		String userId = "";

		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId();

			String fileName = file.getOriginalFilename();

			org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
															// workBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
															// WorkBook
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
								// WorkBook
			if (fileName.toUpperCase().endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.toUpperCase().endsWith("XLS")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}
			ArrayList headerList = new ArrayList();
			StringBuffer sb = new StringBuffer();
			// reading values from xls file
			// iterate row wise
			for (int rowCount = 2; rowCount <= sheet.getLastRowNum(); rowCount++) {
				quantityAlert = "";
				RateControlBean rateControlBean = new RateControlBean();
				Row row = sheet.getRow(rowCount);
				if (row == null) {

				} else {
					 
					Cell pol = row.getCell((short) 0);
					Cell pod = row.getCell((short) 1);

					if ((pod == null || pod.getCellType() == Cell.CELL_TYPE_BLANK) && (pol == null || pol.getCellType() == Cell.CELL_TYPE_BLANK)) {
					} else {

						if (pol == null) {
							quantityAlert = "POL name is empty. Excel file cannot be uploaded.</li>";
							check = false;

							sb.append("row : " + (rowCount + 1) + " POL name is empty. Excel file cannot be uploaded.");
							sb.append("\r\n");

						} else if (pol.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							rateControlBean.setPol(pol.getStringCellValue().trim());

						} else if (pol.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append("row -" + (rowCount + 1) + ": POL CELL Format Should be String.");
							sb.append("\r\n");

						}
					
						String polda = objQuotationDAO.getcheckpolpodisexists(rateControlBean.getPol());
						if ("".equals(polda)) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : " + " POL is not available " + "Excel file cannot be uploaded.";

							sb.append("row- " + (rowCount + 1) + " : " + rateControlBean.getPol() + "  POL is not available  ");
							sb.append("\r\n");
							check = false;

						}

					 
						if (pod == null) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : POD name is empty. Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + " :   POD name is empty  ");
							sb.append("\r\n");

							check = false;

						} else if (pod.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							rateControlBean.setPod(pod.getStringCellValue().trim());

						} else if (pod.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = "<li> row " + (rowCount + 1) + " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";

							sb.append("row - " + (rowCount + 1) + " : POL CELL Format Should be String ");
							sb.append("\r\n");

							check = false;
						}

						
						String podval = objQuotationDAO.getcheckpolpodisexists(rateControlBean.getPod());
						if ("".equals(podval)) {
							quantityAlert = "<li> row- " + (rowCount + 1) + " :  POD is not available " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " :  POD is not available " + "Excel file cannot be uploaded.");
							sb.append("\r\n");

						}
						Cell mlocategory = row.getCell((short) 2);
						if (mlocategory == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " : Customer Catgeory is empty. Excel file cannot be uploaded.";
							sb.append(" row -" + (rowCount + 1) + " : Customer Catgeory is empty. ");
							sb.append("\r\n");
							check = false;

						} else if (mlocategory.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							rateControlBean.setCategory(mlocategory.getStringCellValue().trim());

						} else if (mlocategory.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = "Customer Catgeory  Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;
						}
						 
 
						java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
						Cell validfromCell = row.getCell(3);
						if (validfromCell == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :ValidFrom is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : ValidFrom is empty. ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quantityAlert = "<li> row" + (rowCount + 1) + " ValidFrom CELL Format Should be (DD/MM/YYYY) . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidFrom CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							rateControlBean.setFromdate(formatter.format(validfromCell.getDateCellValue()));

						}
						Cell validToCell = row.getCell(4);
						if (validToCell == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :ValidTo is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidTo is empty. ");
							sb.append("\r\n");

						} else if (validToCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY) . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");

						} else if (validToCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							rateControlBean.setTodate(formatter.format(validToCell.getDateCellValue()));

						}
						/*if (checkData(rateControlBean.getTodate()).isEmpty()) {
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY) . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : Valid Till is empty. ");
							sb.append("\r\n");
						}*/
						if (checkData(rateControlBean.getFromdate()).isEmpty()) {
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : Valid From CELL Format Should be (DD/MM/YYYY) . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : Valid From is empty. ");
							sb.append("\r\n");
						}

						if (!checkData(rateControlBean.getTodate()).isEmpty() && !checkData(rateControlBean.getFromdate()).isEmpty()) {

							SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
							Date date2 = sdf.parse(rateControlBean.getTodate());
							Date date1 = sdf.parse(rateControlBean.getFromdate());

							if (date1.after(date2)) {
								quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : Valid Till should be greater than the Valid From . "
										+ "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row- " + (rowCount + 1) + " : Valid Till should be greater than the Valid From. ");
								sb.append("\r\n");
							}

						}
					 List<RateControlBean> dtllist=new ArrayList<RateControlBean>();
					 RateControlBean dtlBean=new RateControlBean();
					 
					 dtlBean.setContainertype("D20");
					 dtlBean.setContainertypeId("D20");
					 
					 Cell cell = row.getCell(5);
						if (cell == null) {
							dtlBean.setFloorrate(new BigDecimal("0.0"));
						} else if (cell.getCellType() == 0) {
							dtlBean.setFloorrate(new BigDecimal(String.valueOf(cell.getNumericCellValue())));							 
						} else if (cell.getCellType() == 1) {
							dtlBean.setFloorrate(new BigDecimal("0.0"));
						}

					   cell = row.getCell(6);
						if (cell == null) {
							dtlBean.setCeilrate(new BigDecimal("0.0"));
						} else if (cell.getCellType() == 0) {
							dtlBean.setCeilrate(new BigDecimal(String.valueOf(cell.getNumericCellValue())));							 
						} else if (cell.getCellType() == 1) {
							dtlBean.setCeilrate(new BigDecimal("0.0"));
						}
						dtllist.add(dtlBean);
						
						  dtlBean=new RateControlBean();
						
						 dtlBean.setContainertype("D40");
						 dtlBean.setContainertypeId("D40");
						 
						 cell = row.getCell(7);
							if (cell == null) {
								dtlBean.setFloorrate(new BigDecimal("0.0"));
							} else if (cell.getCellType() == 0) {
								dtlBean.setFloorrate(new BigDecimal(String.valueOf(cell.getNumericCellValue())));							 
							} else if (cell.getCellType() == 1) {
								dtlBean.setFloorrate(new BigDecimal("0.0"));
							}

						   cell = row.getCell(8);
							if (cell == null) {
								dtlBean.setCeilrate(new BigDecimal("0.0"));
							} else if (cell.getCellType() == 0) {
								dtlBean.setCeilrate(new BigDecimal(String.valueOf(cell.getNumericCellValue())));							 
							} else if (cell.getCellType() == 1) {
								dtlBean.setCeilrate(new BigDecimal("0.0"));
							}
							dtllist.add(dtlBean);
							
							 dtlBean=new RateControlBean();
							 dtlBean.setContainertype("D45");
							 dtlBean.setContainertypeId("D45");
							 
							 cell = row.getCell(9);
								if (cell == null) {
									dtlBean.setFloorrate(new BigDecimal("0.0"));
								} else if (cell.getCellType() == 0) {
									dtlBean.setFloorrate(new BigDecimal(String.valueOf(cell.getNumericCellValue())));							 
								} else if (cell.getCellType() == 1) {
									dtlBean.setFloorrate(new BigDecimal("0.0"));
								}

							   cell = row.getCell(10);
								if (cell == null) {
									dtlBean.setCeilrate(new BigDecimal("0.0"));
								} else if (cell.getCellType() == 0) {
									dtlBean.setCeilrate(new BigDecimal(String.valueOf(cell.getNumericCellValue())));							 
								} else if (cell.getCellType() == 1) {
									dtlBean.setCeilrate(new BigDecimal("0.0"));
								}
								dtllist.add(dtlBean);
								
								
								 dtlBean=new RateControlBean();
								 dtlBean.setContainertype("M20");
								 dtlBean.setContainertypeId("M20");
								 
								 cell = row.getCell(11);
									if (cell == null) {
										dtlBean.setFloorrate(new BigDecimal("0.0"));
									} else if (cell.getCellType() == 0) {
										dtlBean.setFloorrate(new BigDecimal(String.valueOf(cell.getNumericCellValue())));							 
									} else if (cell.getCellType() == 1) {
										dtlBean.setFloorrate(new BigDecimal("0.0"));
									}

								   cell = row.getCell(12);
									if (cell == null) {
										dtlBean.setCeilrate(new BigDecimal("0.0"));
									} else if (cell.getCellType() == 0) {
										dtlBean.setCeilrate(new BigDecimal(String.valueOf(cell.getNumericCellValue())));							 
									} else if (cell.getCellType() == 1) {
										dtlBean.setCeilrate(new BigDecimal("0.0"));
									}
									dtllist.add(dtlBean);
									
									
									 dtlBean=new RateControlBean();
									 dtlBean.setContainertype("M40");
									 dtlBean.setContainertypeId("M40");
									 
									 cell = row.getCell(13);
										if (cell == null) {
											dtlBean.setFloorrate(new BigDecimal("0.0"));
										} else if (cell.getCellType() == 0) {
											dtlBean.setFloorrate(new BigDecimal(String.valueOf(cell.getNumericCellValue())));							 
										} else if (cell.getCellType() == 1) {
											dtlBean.setFloorrate(new BigDecimal("0.0"));
										}

									   cell = row.getCell(14);
										if (cell == null) {
											dtlBean.setCeilrate(new BigDecimal("0.0"));
										} else if (cell.getCellType() == 0) {
											dtlBean.setCeilrate(new BigDecimal(String.valueOf(cell.getNumericCellValue())));							 
										} else if (cell.getCellType() == 1) {
											dtlBean.setCeilrate(new BigDecimal("0.0"));
										}
										dtllist.add(dtlBean);
										
										
										 dtlBean=new RateControlBean();
										 dtlBean.setContainertype("M45");
										 dtlBean.setContainertypeId("M45");
										 
										 cell = row.getCell(15);
											if (cell == null) {
												dtlBean.setFloorrate(new BigDecimal("0.0"));
											} else if (cell.getCellType() == 0) {
												dtlBean.setFloorrate(new BigDecimal(String.valueOf(cell.getNumericCellValue())));							 
											} else if (cell.getCellType() == 1) {
												dtlBean.setFloorrate(new BigDecimal("0.0"));
											}

										   cell = row.getCell(16);
											if (cell == null) {
												dtlBean.setCeilrate(new BigDecimal("0.0"));
											} else if (cell.getCellType() == 0) {
												dtlBean.setCeilrate(new BigDecimal(String.valueOf(cell.getNumericCellValue())));							 
											} else if (cell.getCellType() == 1) {
												dtlBean.setCeilrate(new BigDecimal("0.0"));
											}
											dtllist.add(dtlBean);
					 
					 rateControlBean.setLratecontrol(dtllist);
						if (quantityAlert == null || quantityAlert.isEmpty()) {
						boolean result= objrateControlDAO.addRateControl(rateControlBean);
						sb.append("Excel file uploaded successfully");
						sb.append("\r\n");
						}else{
							sb.append(" ------------------------------------------- ");
							sb.append("\r\n");
						}

					}
				}

			}
			if(!sb.toString().isEmpty()){
				alertMsg = sb.toString();
			}else{
				alertMsg="Excel file uploaded successfully";
			}
			

			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

			String filepath = ConfigurationProps.slotMessageFilesPath + "/RateControl";
			String path = filepath + "/" + FILE_DATE_FORMAT.format(new Date()) + "_" + file.getOriginalFilename();
			String l_str_file_out = filepath + "/" + FILE_DATE_FORMAT.format(new Date()) + "_bulkuploadresult.txt";
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			writeExcel(alertMsg, l_str_file_out);

		} catch (Exception e) {
			e.printStackTrace();
			alertMsg = alertMsg + " Please check error:" + e.getMessage();
		}

		return alertMsg;

	
	}
	private void writeExcel(String alert, String l_str_file_out) {

		FileOutputStream fileOut = null;

		try {
			File file = new File(l_str_file_out);

			// if file doesnt exists, then create it
			if (!file.exists()) {
				file.createNewFile();
			}

			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(alert);
			bw.close();

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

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
	public RateControlResultBean selectExtend(RateControlBean bean) {
		// TODO Auto-generated method stub
		return objrateControlDAO.selectExtend(bean);
	}

	@Override
	public RateControlResultBean extendRate(RateControlResultBean bean) {
		// TODO Auto-generated method stub
		return objrateControlDAO.extendRate(bean);
	}

}
