package com.feedertech.master.mrg;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPatriarch;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;


	
	@Service
	public class MrgServiceImpl implements MrgService {
		@Autowired
		MrgDAO exchangerateDAO;

		@Autowired
		JdbcTemplate jdbcTemplate;
 

		private Font font;
	@Override
	public List<MrgBean> getList(MrgBean MrgBean) {
		
		return exchangerateDAO.getList(MrgBean);
	}
	
	@Override
	public MrgResultBean insert(MrgBean exchangerate) throws Exception {
		// TODO Auto-generated method stub
		return exchangerateDAO.insert(exchangerate);
	}
	
	@Override
	public MrgResultBean getEdit(String mrgId)  {
		// TODO Auto-generated method stub
		return exchangerateDAO.getEdit(mrgId);
	}
	
	@Override
	public MrgResultBean update(MrgBean exchangerate) throws Exception {
		// TODO Auto-generated method stub
		return exchangerateDAO.update(exchangerate);
	}
	
	@Override
	public MrgResultBean delete(String mrgId) {
		// TODO Auto-generated method stub
		return exchangerateDAO.delete(mrgId);
	}

	@Override
	public MrgBean review(MrgBean bean) throws Exception {
		// TODO Auto-generated method stub
		return exchangerateDAO.review(bean);
	}
	@Override
	public MrgResultBean deleteselectedRow(MrgDtlBean tmpDelList) throws Exception  {
		// TODO Auto-generated method stub
		return exchangerateDAO.deleteselectedRow(tmpDelList);
	}

	@Override
	public MrgResultBean getView(String mrgId) {
		// TODO Auto-generated method stub
		return exchangerateDAO.getView(mrgId);
	}

	@Override
	public MrgBean SendMailRRR(MrgBean bean) {
		// TODO Auto-generated method stub
		return exchangerateDAO.SendMailRRR(bean);
	}
	



@Override
	public MrgBean reviewflo(MrgBean bean) throws Exception {
		// TODO Auto-generated method stub
		return exchangerateDAO.reviewflo(bean);
	}
	@Override
	public List<MrgBean> getdefaultchargeList(String pol, String crnyName, String type,String pod) {
		// TODO Auto-generated method stub
		return exchangerateDAO.getdefaultchargeList(pol, crnyName, type,pod);
	}

	@Override
	public MrgResultBean uploadFile(MultipartFile file) {

		MrgResultBean resultbean = new MrgResultBean();
//		

		List<String> errorList = new ArrayList<>();
		MrgResultBean resultBean = null;
		List<MrgResultBean> ThirdPartyVoyageResultBean = new ArrayList<>();
		MrgBean HeaderBean = null;
		List<MrgBean> detailBeanList = null;
		List<MrgBean> detailFreedaysBeanList = null;

		List<MrgBean> HeaderBeanList = new ArrayList<>();
		UserDetail userDtl = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		boolean isSuccess = false;
		String fileName = file.getOriginalFilename();
		Iterator<Row> rowIterator = null;
		Workbook workbook = null;
		int memberType = 0;
		String userFlag = "e";
		int i = 0;
		int k =0;
		boolean errorFlag = false;
		String error = "The file you are trying to import is not in the given format. Download the sample file and make sure that you are filling the data in same format ";
		try {
			org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
			org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
			int j = 0;
			int sheetCount = 0;
			Sheet sheet = null;
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {
				/*
				 * workbook = new HSSFWorkbook(file.getInputStream()); HSSFSheet sheet1 =
				 * (HSSFSheet) workbook.getSheetAt(0);
				 */

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				sheetCount = wb_hssf.getNumberOfSheets();
				//System.out.println("Sheetcount :" + sheetCount);
				sheet = wb_hssf.getSheetAt(0);
				rowIterator = sheet.rowIterator();
				j = 3;
			} else if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX") ) {

				workbook = new XSSFWorkbook(file.getInputStream());
				sheetCount = workbook.getNumberOfSheets();
				//System.out.println("Sheetcount :" + sheetCount);

				j = 3;

			} else {
				//System.out.println("Not a valid file format");
			}
			DataFormatter dataFormatter = new DataFormatter();
			int no = 0;

			for (no = 0; no < sheetCount; no++) {

				List<String> D20chargeList = new ArrayList<>();
				List<String> D40chargeList = new ArrayList<>();
				List<String> R20chargeList = new ArrayList<>();

				XSSFSheet sheet1 = (XSSFSheet) workbook.getSheetAt(no);
				rowIterator = sheet1.rowIterator();
				int rowCnt = 0;
				detailBeanList = new ArrayList<>();
				detailFreedaysBeanList = new ArrayList<>();
				resultBean = new MrgResultBean();
				HeaderBean = new MrgBean();
				while (rowIterator.hasNext()) {
					error = "";
					Row row = rowIterator.next();
					rowCnt += 1;
					
	// SURCHARGE GET DYNAMICALLY .....................................
					
					if(rowCnt == 3)
					{
					Cell charged20_1 = row.getCell(6);
					if (charged20_1 == null || charged20_1.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
								+ "Charge Code should not be empty";
						//System.out.println(error);
						resultbean.setMessage(error);
						throw new Exception(error);

					} else {
						String chargeCode = getChargeCount(charged20_1.getStringCellValue());
						if (chargeCode != null) {
							D20chargeList.add(chargeCode);
						} else {
							error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
									+ "  Charge Code Not Available in Charge Master pls create !..";
							//System.out.println(error);
							resultbean.setMessage(error);
							throw new Exception(error);

						}}

						Cell charged20_2 = row.getCell(7);
						if (charged20_2 == null || charged20_2.getCellType() == Cell.CELL_TYPE_BLANK) {
							error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
									+ "Charge Code should not be empty";
							//System.out.println(error);
							resultbean.setMessage(error);
							throw new Exception(error);

						} else {
							String chargeCode2 = getChargeCount(charged20_2.getStringCellValue());
							if (chargeCode2 != null) {
								D20chargeList.add(chargeCode2);
							} else {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ "  Charge Code Not Available in Charge Master pls create !..";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							}
						}
							Cell charged20_3 = row.getCell(8);
							if (charged20_3 == null || charged20_3.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ "Charge Code should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
								String chargeCode3 = getChargeCount(charged20_3.getStringCellValue());
								if (chargeCode3 != null) {
									D20chargeList.add(chargeCode3);
								} else {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ " Charge Code Not Available in Charge Master pls create !..";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								}}

							Cell charged20_4 = row.getCell(9);
							if (charged20_4 == null || charged20_4.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ "Charge Code should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
								String chargeCode4 = getChargeCount(charged20_4.getStringCellValue());
								if (chargeCode4 != null) {
									D20chargeList.add(chargeCode4);
								} else {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ "  Charge Code Not Available in Charge Master pls create !..";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								}}

							Cell charged20_5 = row.getCell(10);
							if (charged20_5 == null || charged20_5.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ "Charge Code should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
								String chargeCode5 = getChargeCount(charged20_5.getStringCellValue());
								if (chargeCode5 != null) {
									D20chargeList.add(chargeCode5);
								} else {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ "  Charge Code Not Available in Charge Master pls create !..";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								}}
							Cell charged20_6 = row.getCell(11);
							if (charged20_6 == null || charged20_6.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ "Charge Code should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
								String chargeCode6 = getChargeCount(charged20_6.getStringCellValue());
								if (chargeCode6 != null) {
									D20chargeList.add(chargeCode6);
								} else {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ "  Charge Code Not Available in Charge Master pls create !..";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								}}
							

							Cell charged20_7 = row.getCell(12);
							if (charged20_7 == null || charged20_7.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ "Charge Code should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
								String chargeCode7 = getChargeCount(charged20_7.getStringCellValue());
								if (chargeCode7 != null) {
									D20chargeList.add(chargeCode7);
								} else {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ "  Charge Code Not Available in Charge Master pls create !..";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								}}
							


							Cell charged20_8 = row.getCell(13);
							if (charged20_8 == null || charged20_8.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ "Charge Code should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
								String chargeCode8 = getChargeCount(charged20_8.getStringCellValue());
								if (chargeCode8 != null) {
									D20chargeList.add(chargeCode8);
								} else {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ "  Charge Code Not Available in Charge Master pls create !..";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								}}
							
							


							Cell charged20_9 = row.getCell(14);
							if (charged20_9 == null || charged20_9.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ "Charge Code should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
								String chargeCode9 = getChargeCount(charged20_9.getStringCellValue());
								if (chargeCode9 != null) {
									D20chargeList.add(chargeCode9);
								} else {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ "  Charge Code Not Available in Charge Master pls create !..";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								}}
							
							// D40 ...........................


							Cell charged40_1 = row.getCell(15);
							if (charged40_1 == null || charged40_1.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ "Charge Code should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
								String chargeCode = getChargeCount(charged40_1.getStringCellValue());
								if (chargeCode != null) {
									D40chargeList.add(chargeCode);
								} else {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ "  Charge Code Not Available in Charge Master pls create !..";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								}}

								Cell charged40_2 = row.getCell(16);
								if (charged40_2 == null || charged40_2.getCellType() == Cell.CELL_TYPE_BLANK) {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ "Charge Code should not be empty";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								} else {
									String chargeCode2 = getChargeCount(charged40_2.getStringCellValue());
									if (chargeCode2 != null) {
										D40chargeList.add(chargeCode2);
									} else {
										error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
												+ "  Charge Code Not Available in Charge Master pls create !..";
										//System.out.println(error);
										resultbean.setMessage(error);
										throw new Exception(error);

									}
								}
									Cell charged40_3 = row.getCell(17);
									if (charged40_3 == null || charged40_3.getCellType() == Cell.CELL_TYPE_BLANK) {
										error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
												+ "Charge Code should not be empty";
										//System.out.println(error);
										resultbean.setMessage(error);
										throw new Exception(error);

									} else {
										String chargeCode3 = getChargeCount(charged40_3.getStringCellValue());
										if (chargeCode3 != null) {
											D40chargeList.add(chargeCode3);
										} else {
											error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
													+ "  Charge Code Not Available in Charge Master pls create !..";
											//System.out.println(error);
											resultbean.setMessage(error);
											throw new Exception(error);

										}}

									Cell charged40_4 = row.getCell(18);
									if (charged40_4 == null || charged40_4.getCellType() == Cell.CELL_TYPE_BLANK) {
//										error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//												+ "Charge Code should not be empty";
//										//System.out.println(error);
//										resultbean.setMessage(error);
//										throw new Exception(error);

									} else {
										String chargeCode4 = getChargeCount(charged40_4.getStringCellValue());
										if (chargeCode4 != null) {
											D40chargeList.add(chargeCode4);
										} else {
											error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
													+ "  Charge Code Not Available in Charge Master pls create !..";
											//System.out.println(error);
											resultbean.setMessage(error);
											throw new Exception(error);

										}}

									Cell charged40_5 = row.getCell(19);
									if (charged40_5 == null || charged40_5.getCellType() == Cell.CELL_TYPE_BLANK) {
										error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
												+ "Charge Code should not be empty";
										//System.out.println(error);
										resultbean.setMessage(error);
										throw new Exception(error);

									} else {
										String chargeCode5 = getChargeCount(charged40_5.getStringCellValue());
										if (chargeCode5 != null) {
											D40chargeList.add(chargeCode5);
										} else {
											error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
													+ "  Charge Code Not Available in Charge Master pls create !..";
											//System.out.println(error);
											resultbean.setMessage(error);
											throw new Exception(error);

										}}
									Cell charged40_6 = row.getCell(20);
									if (charged40_6 == null || charged40_6.getCellType() == Cell.CELL_TYPE_BLANK) {
										error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
												+ "Charge Code should not be empty";
										//System.out.println(error);
										resultbean.setMessage(error);
										throw new Exception(error);

									} else {
										String chargeCode6 = getChargeCount(charged40_6.getStringCellValue());
										if (chargeCode6 != null) {
											D40chargeList.add(chargeCode6);
										} else {
											error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
													+ "  Charge Code Not Available in Charge Master pls create !..";
											//System.out.println(error);
											resultbean.setMessage(error);
											throw new Exception(error);

										}}

									Cell charged40_8 = row.getCell(21);
									if (charged40_8 == null || charged40_8.getCellType() == Cell.CELL_TYPE_BLANK) {
										error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
												+ "Charge Code should not be empty";
										//System.out.println(error);
										resultbean.setMessage(error);
										throw new Exception(error);

									} else {
										String chargeCode8 = getChargeCount(charged40_8.getStringCellValue());
										if (chargeCode8 != null) {
											D40chargeList.add(chargeCode8);
										} else {
											error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
													+ "  Charge Code Not Available in Charge Master pls create !..";
											//System.out.println(error);
											resultbean.setMessage(error);
											throw new Exception(error);

										}}

									Cell charged40_9 = row.getCell(22);
									if (charged40_9 == null || charged40_9.getCellType() == Cell.CELL_TYPE_BLANK) {
										error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
												+ "Charge Code should not be empty";
										//System.out.println(error);
										resultbean.setMessage(error);
										throw new Exception(error);

									} else {
										String chargeCode9 = getChargeCount(charged40_9.getStringCellValue());
										if (chargeCode9 != null) {
											D40chargeList.add(chargeCode9);
										} else {
											error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
													+ "  Charge Code Not Available in Charge Master pls create !..";
											//System.out.println(error);
											resultbean.setMessage(error);
											throw new Exception(error);

										}}
									

									Cell charged40_7 = row.getCell(23);
									if (charged40_7 == null || charged40_7.getCellType() == Cell.CELL_TYPE_BLANK) {
										error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
												+ "Charge Code should not be empty";
										//System.out.println(error);
										resultbean.setMessage(error);
										throw new Exception(error);

									} else {
										String chargeCode7 = getChargeCount(charged40_7.getStringCellValue());
										if (chargeCode7 != null) {
											D40chargeList.add(chargeCode7);
										} else {
											error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
													+ "  Charge Code Not Available in Charge Master pls create !..";
											//System.out.println(error);
											resultbean.setMessage(error);
											throw new Exception(error);

										}}
									
//								 R20.................................................
									
									
									// D40 ...........................


									Cell chargeR20_1 = row.getCell(24);
									if (chargeR20_1 == null || chargeR20_1.getCellType() == Cell.CELL_TYPE_BLANK) {
										error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
												+ "Charge Code should not be empty";
										//System.out.println(error);
										resultbean.setMessage(error);
										throw new Exception(error);

									} else {
										String chargeCode = getChargeCount(chargeR20_1.getStringCellValue());
										if (chargeCode != null) {
											R20chargeList.add(chargeCode);
										} else {
											error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
													+ "  Charge Code Not Available in Charge Master pls create !..";
											//System.out.println(error);
											resultbean.setMessage(error);
											throw new Exception(error);

										}}

										Cell chargeR20_2 = row.getCell(25);
										if (chargeR20_2 == null || chargeR20_2.getCellType() == Cell.CELL_TYPE_BLANK) {
											error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
													+ "Charge Code should not be empty";
											//System.out.println(error);
											resultbean.setMessage(error);
											throw new Exception(error);

										} else {
											String chargeCode2 = getChargeCount(chargeR20_2.getStringCellValue());
											if (chargeCode2 != null) {
												R20chargeList.add(chargeCode2);
											} else {
												error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
														+ "  Charge Code Not Available in Charge Master pls create !..";
												//System.out.println(error);
												resultbean.setMessage(error);
												throw new Exception(error);

											}
										}
											Cell chargeR20_3 = row.getCell(26);
											if (chargeR20_3 == null || chargeR20_3.getCellType() == Cell.CELL_TYPE_BLANK) {
												error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
														+ "Charge Code should not be empty";
												//System.out.println(error);
												resultbean.setMessage(error);
												throw new Exception(error);

											} else {
												String chargeCode3 = getChargeCount(chargeR20_3.getStringCellValue());
												if (chargeCode3 != null) {
													R20chargeList.add(chargeCode3);
												} else {
													error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
															+ "  Charge Code Not Available in Charge Master pls create !..";
													//System.out.println(error);
													resultbean.setMessage(error);
													throw new Exception(error);

												}}

											Cell chargeR20_4 = row.getCell(27);
											if (chargeR20_4 == null || chargeR20_4.getCellType() == Cell.CELL_TYPE_BLANK) {
												error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
														+ "Charge Code should not be empty";
												//System.out.println(error);
												resultbean.setMessage(error);
												throw new Exception(error);

											} else {
												String chargeCode4 = getChargeCount(chargeR20_4.getStringCellValue());
												if (chargeCode4 != null) {
													R20chargeList.add(chargeCode4);
												} else {
													error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
															+ "  Charge Code Not Available in Charge Master pls create !..";
													//System.out.println(error);
													resultbean.setMessage(error);
													throw new Exception(error);

												}}

											Cell chargeR20_5 = row.getCell(28);
											if (chargeR20_5 == null || chargeR20_5.getCellType() == Cell.CELL_TYPE_BLANK) {
												error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
														+ "Charge Code should not be empty";
												//System.out.println(error);
												resultbean.setMessage(error);
												throw new Exception(error);

											} else {
												String chargeCode5 = getChargeCount(chargeR20_5.getStringCellValue());
												if (chargeCode5 != null) {
													R20chargeList.add(chargeCode5);
												} else {
													error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
															+ "  Charge Code Not Available in Charge Master pls create !..";
													//System.out.println(error);
													resultbean.setMessage(error);
													throw new Exception(error);

												}}
											Cell chargeR20_6 = row.getCell(29);
											if (chargeR20_6 == null || chargeR20_6.getCellType() == Cell.CELL_TYPE_BLANK) {
												error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
														+ "Charge Code should not be empty";
												//System.out.println(error);
												resultbean.setMessage(error);
												throw new Exception(error);

											} else {
												String chargeCode6 = getChargeCount(chargeR20_6.getStringCellValue());
												if (chargeCode6 != null) {
													R20chargeList.add(chargeCode6);
												} else {
													error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
															+ "  Charge Code Not Available in Charge Master pls create !..";
													//System.out.println(error);
													resultbean.setMessage(error);
													throw new Exception(error);

												}}
											
											Cell chargeR20_7 = row.getCell(30);
											if (chargeR20_7 == null || chargeR20_7.getCellType() == Cell.CELL_TYPE_BLANK) {
												error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
														+ "Charge Code should not be empty";
												//System.out.println(error);
												resultbean.setMessage(error);
												throw new Exception(error);

											} else {
												String chargeCode7 = getChargeCount(chargeR20_7.getStringCellValue());
												if (chargeCode7 != null) {
													R20chargeList.add(chargeCode7);
												} else {
													error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
															+ "  Charge Code Not Available in Charge Master pls create !..";
													//System.out.println(error);
													resultbean.setMessage(error);
													throw new Exception(error);

												}}
											

											Cell chargeR20_8 = row.getCell(31);
											if (chargeR20_8 == null || chargeR20_8.getCellType() == Cell.CELL_TYPE_BLANK) {
												error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
														+ "Charge Code should not be empty";
												//System.out.println(error);
												resultbean.setMessage(error);
												throw new Exception(error);

											} else {
												String chargeCode8 = getChargeCount(chargeR20_8.getStringCellValue());
												if (chargeCode8 != null) {
													R20chargeList.add(chargeCode8);
												} else {
													error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
															+ "  Charge Code Not Available in Charge Master pls create !..";
													//System.out.println(error);
													resultbean.setMessage(error);
													throw new Exception(error);

												}}

											Cell chargeR20_9 = row.getCell(32);
											if (chargeR20_9 == null || chargeR20_9.getCellType() == Cell.CELL_TYPE_BLANK) {
												error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
														+ "Charge Code should not be empty";
												//System.out.println(error);
												resultbean.setMessage(error);
												throw new Exception(error);

											} else {
												String chargeCode9 = getChargeCount(chargeR20_9.getStringCellValue());
												if (chargeCode9 != null) {
													R20chargeList.add(chargeCode9);
												} else {
													error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
															+ "  Charge Code Not Available in Charge Master pls create !..";
													//System.out.println(error);
													resultbean.setMessage(error);
													throw new Exception(error);

												}}


											Cell chargeR20_10 = row.getCell(33);
											if (chargeR20_10 == null || chargeR20_10.getCellType() == Cell.CELL_TYPE_BLANK) {
												error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
														+ "Charge Code should not be empty";
												//System.out.println(error);
												resultbean.setMessage(error);
												throw new Exception(error);

											} else {
												String chargeCode10 = getChargeCount(chargeR20_10.getStringCellValue());
												if (chargeCode10 != null) {
													R20chargeList.add(chargeCode10);
												} else {
													error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
															+ "  Charge Code Not Available in Charge Master pls create !..";
													//System.out.println(error);
													resultbean.setMessage(error);
													throw new Exception(error);

												}}


											Cell chargeR20_11 = row.getCell(34);
											if (chargeR20_11 == null || chargeR20_11.getCellType() == Cell.CELL_TYPE_BLANK) {
												error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
														+ "Charge Code should not be empty";
												//System.out.println(error);
												resultbean.setMessage(error);
												throw new Exception(error);

											} else {
												String chargeCode11 = getChargeCount(chargeR20_11.getStringCellValue());
												if (chargeCode11 != null) {
													R20chargeList.add(chargeCode11);
												} else {
													error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
															+ "  Charge Code Not Available in Charge Master pls create !..";
													//System.out.println(error);
													resultbean.setMessage(error);
													throw new Exception(error);

												}}
											
					}
					// ................ END ......................................................			
									
				
					
					
					if (rowCnt > j) {
						HeaderBean = new MrgBean();
						boolean customFlag = false;
						Iterator<Cell> cellIterator = row.cellIterator();
						MrgBean detailBean = new MrgBean();
						MrgBean detailFreeBean = new MrgBean();
						detailBeanList = new ArrayList<>();
						detailFreedaysBeanList = new ArrayList<>();
						// }
//						if (rowCnt == 4) {
						
						

						Cell origin = row.getCell(0);
						if (origin == null || origin.getCellType() == Cell.CELL_TYPE_BLANK) {
//							error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//									+ " Origin Code should not be empty";
//							//System.out.println(error);
//							resultbean.setMessage(error);
//							throw new Exception(error);

						} else {
							boolean success = getPOLCount(origin.getStringCellValue());
							if (success == true) {
								HeaderBean.setOrigin(origin.getStringCellValue());

							} else {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " ORIGIN should Enter be Correctly";
//								//System.out.println(error);
//								resultbean.setMessage(error);
//								throw new Exception(error);

							}

						}
						
						
							Cell pol = row.getCell(1);
							if (pol == null || pol.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ " POL Code should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
								boolean success = getPOLCount(pol.getStringCellValue());
								if (success == true) {
									HeaderBean.setPol(pol.getStringCellValue());

								} else {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ " POL Code should be Enter Correctly";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								}

							}

						/*	Cell pot = row.getCell(2);
							if (pot == null || pot.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Origin Code should not be empty";
//								//System.out.println(error);
//								resultbean.setMessage(error);
//								throw new Exception(error);

							} else {
								boolean success = getPOLCount(pot.getStringCellValue());
								if (success == true) {
									HeaderBean.setPot(pot.getStringCellValue());

								} else {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ " POT should Enter be Correctly";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								}

							}*/
							
							Cell pod = row.getCell(2);
							boolean success1 = false;
							if (pod == null || pod.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ " POD Code should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
								boolean success = getPOLCount(pod.getStringCellValue());
								if (success == true) {
									
//									 success1 = getPORTpairCountcheck(HeaderBean.getPol(),pod.getStringCellValue());
//									if (success1 == true) {
									HeaderBean.setPod(pod.getStringCellValue());
//									}else {
//										error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//												+ " Port Pair already availabe !";
//										//System.out.println(error);
//										resultbean.setMessage(error);
////										throw new Exception(error);
//
//									}
								} else {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ " POD should be Enter Correctly";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								}

							}

							Cell destn = row.getCell(3);
							if (destn == null || destn.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Origin Code should not be empty";
//								//System.out.println(error);
//								resultbean.setMessage(error);
//								throw new Exception(error);

							} else {
								boolean success = getPOLCount(destn.getStringCellValue());
								if (success == true) {
									HeaderBean.setDestination1(destn.getStringCellValue());

								} else {
									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
											+ " Destination should be Enter Correctly";
									//System.out.println(error);
									resultbean.setMessage(error);
									throw new Exception(error);

								}

							}
//						}
							Cell validfrom = row.getCell(4);
							if (validfrom == null || validfrom.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Valid From should not be empty";
//								//System.out.println(error);
//								resultbean.setMessage(error);
//								throw new Exception(error);
								SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy");
								SimpleDateFormat format = new SimpleDateFormat("HH:mm");
								Date  todayDate = new Date();
								HeaderBean.setmrgDate(format1.format(todayDate));

							} else {

								SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy");
								SimpleDateFormat format = new SimpleDateFormat("HH:mm");
//								//System.out.println("Date ETA :" + format.format(date));

								HeaderBean.setmrgDate(format1.format(validfrom.getDateCellValue()));
							}
							
							
							boolean flagvalidDate =false;
							Cell validTill = row.getCell(5);
							if (validTill == null || validTill.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ " Valid Till should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
//								boolean success = getVesselCodeCount(vesselCode.getStringCellValue());
//								if (success == true) {
//									HeaderBean.setPod(validTill.getStringCellValue());
//									String str_date = String.valueOf(eta.getDateCellValue());
//									DateFormat formatter;
//									Date date;
//									formatter = new SimpleDateFormat("dd/MM/yyyy");
//									str_date = formatter.format(eta.getDateCellValue());
//									date = formatter.parse(str_date);
								flagvalidDate = true;
									SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy");
									SimpleDateFormat format = new SimpleDateFormat("HH:mm");
//									//System.out.println("Date ETA :" + format.format(date));

									HeaderBean.setValidTill(format1.format(validTill.getDateCellValue()));
									 success1 = getPORTpairCountcheckValidtill(HeaderBean.getPol(),HeaderBean.getPod(),HeaderBean.getValidTill());
									 if (success1 == true) {

//											Date  todayDate = new Date();
//											HeaderBean.setmrgDate(format1.format(todayDate));
											HeaderBean.setCurrencyName("USD");
											}else {
												error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
														+ " Port Pair already availabe !";
												//System.out.println(error);
												resultbean.setMessage(error);
//												throw new Exception(error);
		
											}
//								} else {
//									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//											+ " vessel Code should be Correctly";
//									//System.out.println(error);
//									throw new Exception(error);
//
//								}

							}
//							if()
//							  int rowCount = row.getLastRowNum()+1;
//							  if(rowCount >= 4 && rowCount <= 8) {
								  
							 
							  Cell rate1 = row.getCell(6);
							if (rate1 == null || rate1.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
//								boolean success = getVesselCodeCount(vesselCode.getStringCellValue());
//								if (success == true) {
								detailBean = new MrgBean();

								detailBean.setConType("D20");
//								detailBean.setChargeType("SC0001");
								
								detailBean.setChargeType(D20chargeList.get(0));
								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate1.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;

//								} else {
//									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//											+ " vessel Code should be Correctly";
//									//System.out.println(error);
//									throw new Exception(error);
//
//								}

							}
//							  }

							Cell rate2 = row.getCell(7);
							if (rate2 == null || rate2.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
//								boolean success = getVesselCodeCount(vesselCode.getStringCellValue());
//								if (success == true) {
								detailBean = new MrgBean();

								detailBean.setConType("D20");
//								detailBean.setChargeType("SC0017");
								detailBean.setChargeType(D20chargeList.get(1));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate2.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
//								} else {
//									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//											+ " vessel Code should be Correctly";
//									//System.out.println(error);
//									throw new Exception(error);
//
//								}

							}
							
							Cell rate3 = row.getCell(8);
							if (rate3 == null || rate3.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
//								boolean success = getVesselCodeCount(vesselCode.getStringCellValue());
//								if (success == true) {
								detailBean = new MrgBean();

								detailBean.setConType("D20");
//								detailBean.setChargeType("SC0096");
								detailBean.setChargeType(D20chargeList.get(2));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate3.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
//								} else {
//									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//											+ " vessel Code should be Correctly";
//									//System.out.println(error);
//									throw new Exception(error);
//
//								}

							}

							Cell rate4 = row.getCell(9);
							if (rate4 == null || rate4.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D20");
//								detailBean.setChargeType("SC0020");
								detailBean.setChargeType(D20chargeList.get(3));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate4.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
							}

							Cell rate5 = row.getCell(10);
							if (rate5 == null || rate5.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D20");
//								detailBean.setChargeType("SC0011");
								detailBean.setChargeType(D20chargeList.get(4));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate5.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}
							Cell rate6 = row.getCell(11);
							if (rate6 == null || rate6.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D20");
//								detailBean.setChargeType("SC0068");
								detailBean.setChargeType(D20chargeList.get(5));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate6.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}
							

							Cell rate7 = row.getCell(12);
							if (rate7 == null || rate7.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D20");
//								detailBean.setChargeType("SC0068");
								detailBean.setChargeType(D20chargeList.get(6));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate7.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							Cell rated208 = row.getCell(13);
							if (rated208 == null || rated208.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D20");
//								detailBean.setChargeType("SC0068");
								detailBean.setChargeType(D20chargeList.get(7));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rated208.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							Cell rated209 = row.getCell(14);
							if (rated209 == null || rated209.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D20");
//								detailBean.setChargeType("SC0068");
								detailBean.setChargeType(D20chargeList.get(8));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rated209.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}
						/*	
							Cell rate7 = row.getCell(8);
							if (rate7 == null || rate7.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D20");
								detailBean.setChargeType("SC0096");
								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate7.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}
*/
							Cell rate8 = row.getCell(15);
							if (rate8 == null || rate8.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D40H");
//								detailBean.setChargeType("SC0001");
								detailBean.setChargeType(D40chargeList.get(0));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate8.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							Cell rate9 = row.getCell(16);
							if (rate9 == null || rate9.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D40H");
//								detailBean.setChargeType("SC0017");
								detailBean.setChargeType(D40chargeList.get(1));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate9.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							Cell rate10 = row.getCell(17);
							if (rate10 == null || rate10.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D40H");
//								detailBean.setChargeType("SC0096");
								detailBean.setChargeType(D40chargeList.get(2));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate10.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							Cell rate11 = row.getCell(18);
							if (rate11 == null || rate11.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D40H");
//								detailBean.setChargeType("SC0020");
								detailBean.setChargeType(D40chargeList.get(3));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate11.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							Cell rate12 = row.getCell(19);
							if (rate12 == null || rate12.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D40H");
//								detailBean.setChargeType("SC0011");
								detailBean.setChargeType(D40chargeList.get(4));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate12.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}
							

							Cell rate13 = row.getCell(20);
							if (rate13 == null || rate13.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D40H");
//								detailBean.setChargeType("SC0068");
								detailBean.setChargeType(D40chargeList.get(5));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate13.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}


							Cell rate14 = row.getCell(21);
							if (rate14 == null || rate14.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D40H");
//								detailBean.setChargeType("SC0068");
								detailBean.setChargeType(D40chargeList.get(6));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate14.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}



							Cell rated408 = row.getCell(22);
							if (rated408 == null || rated408.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D40H");
//								detailBean.setChargeType("SC0068");
								detailBean.setChargeType(D40chargeList.get(7));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rated408.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}



							Cell rated409 = row.getCell(23);
							if (rated409 == null || rated409.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("D40H");
//								detailBean.setChargeType("SC0068");
								detailBean.setChargeType(D40chargeList.get(8));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rated409.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							 
							
							
							
							
							
							Cell rate15 = row.getCell(24);
							if (rate15 == null || rate15.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("R40H");
//								detailBean.setChargeType("SC0001");
								detailBean.setChargeType(R20chargeList.get(0));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate15.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							Cell rate16 = row.getCell(25);
							if (rate16 == null || rate16.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("R40H");
//								detailBean.setChargeType("SC0017");
								detailBean.setChargeType(R20chargeList.get(1));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate16.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							Cell rate17 = row.getCell(26);
							if (rate17 == null || rate17.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								detailBean = new MrgBean();

								detailBean.setConType("R40H");
//								detailBean.setChargeType("SC0096");
								detailBean.setChargeType(R20chargeList.get(2));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate17.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							Cell rate18 = row.getCell(27);
							if (rate18 == null || rate18.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								
								detailBean = new MrgBean();
								detailBean.setConType("R40H");
//								detailBean.setChargeType("SC0020");
								detailBean.setChargeType(R20chargeList.get(3));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate18.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}
							Cell rate19 = row.getCell(28);
							if (rate19 == null || rate19.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								
								detailBean = new MrgBean();
								detailBean.setConType("R40H");
//								detailBean.setChargeType("SC0056");
								detailBean.setChargeType(R20chargeList.get(4));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate19.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}
							Cell rate20 = row.getCell(29);
							if (rate20 == null || rate20.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								
								detailBean = new MrgBean();
								detailBean.setConType("R40H");
//								detailBean.setChargeType("SC0045");
								detailBean.setChargeType(R20chargeList.get(5));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate20.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}
							Cell rate21 = row.getCell(30);
							if (rate21 == null || rate21.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								
								detailBean = new MrgBean();
								detailBean.setConType("R40H");
//								detailBean.setChargeType("SC0045");
								detailBean.setChargeType(R20chargeList.get(6));

								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate21.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}
							Cell rate22 = row.getCell(31);
							if (rate22 == null || rate22.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								
								detailBean = new MrgBean();
								detailBean.setConType("R40H");
//								detailBean.setChargeType("SC0045");
								detailBean.setChargeType(R20chargeList.get(7));
								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate22.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							Cell rate23 = row.getCell(32);
							if (rate23 == null || rate23.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								
								detailBean = new MrgBean();
								detailBean.setConType("R40H");
//								detailBean.setChargeType("SC0045");
								detailBean.setChargeType(R20chargeList.get(8));
								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rate23.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							Cell rater408 = row.getCell(33);
							if (rater408 == null || rater408.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								
								detailBean = new MrgBean();
								detailBean.setConType("R40H");
//								detailBean.setChargeType("SC0045");
								detailBean.setChargeType(R20chargeList.get(9));
								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rater408.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}

							Cell rater409 = row.getCell(34);
							if (rater409 == null || rater409.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								
								detailBean = new MrgBean();
								detailBean.setConType("R40H");
//								detailBean.setChargeType("SC0045");
								detailBean.setChargeType(R20chargeList.get(10));
								detailBean.setLocalCurrency("USD");
								detailBean.setQuotedRate(rater409.getNumericCellValue());
								detailBeanList.add(detailBean);
								i++;
								}
							
/*
							Cell rate18 = row.getCell(21);
							if (rate18 == null || rate18.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								String HAZ = rate18.getStringCellValue();
								if(HAZ == "Y")
								{
									HeaderBean.setHazflag(true);

								}else {
									HeaderBean.setHazflag(false);

								}
							}
							


							Cell rate19 = row.getCell(22);
							if (rate19 == null || rate19.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								String OOG = rate19.getStringCellValue();
								if(OOG == "Y")
								{
									HeaderBean.setOogflag(true);

								}else {
									HeaderBean.setOogflag(false);

								}
							}*/
							
							detailFreeBean = new MrgBean();
							detailFreeBean.setConType("D20");
							detailFreedaysBeanList.add(detailFreeBean);
							detailFreeBean = new MrgBean();

							detailFreeBean.setConType("D40H");
							detailFreedaysBeanList.add(detailFreeBean);
							detailFreeBean = new MrgBean();

							detailFreeBean.setConType("R40H");
							
							if(success1) {
								if(flagvalidDate) {
								detailFreedaysBeanList.add(detailFreeBean);
								HeaderBean.setMrgFreeDaysDtl(detailFreedaysBeanList);
								HeaderBean.setMrgDtl(detailBeanList);
								if(HeaderBean.getMrgDtl().size() > 0) {
									HeaderBeanList.add(HeaderBean);
								}else {
//									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//									+ "Pls Enter Validity and change Type details !";
//							//System.out.println(error);
//							throw new Exception(error);
								}
								detailBeanList =new ArrayList<>();
								detailFreedaysBeanList= new ArrayList<>();
							}
							}
//							i++;
//							detailBean.setVoyageId(HeaderBean.getVoyageId());
//							detailBeanList.add(detailBean);
						}
					}
				}
//
//				HeaderBean.setCompanyCode("C0001");
//				//
//				HeaderBean.setActivityCode(" ");
//				resultBean = new ThirdPartyVoyageResultBean();
//				resultBean.setThirtyPartyVoyageHeader(HeaderBean);
//				resultBean.setVoyageDtlList(detailBeanList);
//				ThirdPartyVoyageResultBean.add(resultBean);
//			}
			if(HeaderBeanList.size()>0) {
			resultbean = exchangerateDAO.insertImport(HeaderBeanList);
			if(resultbean.getSuccess()) {
				if(resultbean.getTotalImportCount() > 0) {
			resultbean.setTotalImportCount(resultbean.getTotalImportCount());
			resultbean.setSuccess(true);
				} 
				else if(resultbean.getTotalUpdateCount() > 0) {
					resultbean.setTotalUpdateCount(resultbean.getTotalUpdateCount());
					resultbean.setSuccess(true);
						}					
				
				else {
					resultbean.setSuccess(false);
					error = "Error in Save !";
					resultbean.setMessage(resultbean.getMessage());

				}
			}else {
				resultbean.setSuccess(false);
//				error = "Uploaded Port Pairs Already Available ! Please Recheck....";
				resultbean.setMessage(resultbean.getMessage());

			}
			}
			else {
				resultbean.setSuccess(false);
				error = "Uploaded Port Pairs Already Available ! Please Recheck....";
				resultbean.setMessage(error);

			}
			
		} catch (Exception e) {
			resultbean.setMessage(error);
			resultbean.setSuccess(false);
			e.printStackTrace();

//			isSuccess = false;
		}

		return resultbean;

	}

	private String getChargeCount(String stringCellValue) {
		boolean success = false;
		String surChargeCode = null;
		int count = jdbcTemplate.queryForObject(MrgQueryutil.GET_CHARGE_COUNT, Integer.class, stringCellValue);
		if (count > 0) {
			success = true;
			 surChargeCode =  jdbcTemplate.queryForObject(MrgQueryutil.GET_CHARGE_CODE, String.class, stringCellValue);
		} else {
			success = false;

		}
		return surChargeCode;
	}

	private boolean getPOLCount(String pol) {
		boolean success = false;
		
		int count = jdbcTemplate.queryForObject(MrgQueryutil.GET_PORT_COUNT, Integer.class, pol.trim());
		if (count > 0) {
			success = true;
		} else {
			success = false;

		}
		return success;
	}

	private boolean getPORTpairCountcheck(String pol,String pod) {
		boolean success = false;
		
		int count = jdbcTemplate.queryForObject(MrgQueryutil.GET_PORT_PAIR_COUNT, Integer.class, pol.trim(),pod.trim());
		if (count > 0) {
			success = false;
		} else {
			success = true;

		}
		return success;
	}

	private boolean getPORTpairCountcheckValidtill(String pol,String pod,String validTill) {
		boolean success = false;
		String query = MrgQueryutil.GET_PORT_PAIR_COUNT_VALID;
		int count = jdbcTemplate.queryForObject(query, Integer.class, pol.trim(),pod.trim(),validTill);
//		if (count > 0) {
//			success = false;
//		} else {
//			success = true;
		success = true;
//		}
		return success;
	}
	@Override
	public List<MrgBean> getFeederDetail(String pol, String pod,String validfrom,String validTill) {
		// TODO Auto-generated method stub
		return exchangerateDAO.getFeederDetail(pol, pod,validfrom,validTill);
	}

	@Override
	public MrgBean getMRGno(String pol, String pod) {
		// TODO Auto-generated method stub
		return exchangerateDAO.getMRGno(pol, pod);
	}

	@Override
	public MrgBean viewFilter(MrgBean bean) {
		// TODO Auto-generated method stub
		return exchangerateDAO.viewFilter(bean);
	}

	@Override
	public MrgBean pdfExport(MrgBean bean, String exportFilesPath) {
		MrgBean bean1 =new MrgBean();
		MrgResultBean resultbean = new MrgResultBean();
		List<MrgBean> listbean = new ArrayList<>();
		try {
			Document document = new Document();
		
		
		         PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream("C:/Users/Administrator/Downloads/Freight Rates.pdf"));
		         document.open();
		         	
//					String logoImage= "https://swifly.sfsline.com/img/sfslogo.png";
//					//System.out.println("logoImage:::::::::::::"+logoImage);
//					Image jpg = Image.getInstance(logoImage);
//					jpg.setAbsolutePosition(30,750);
//					jpg.scaleAbsolute(150, 60);
//					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
//																		// 60);
//					document.add(jpg);
					
					document.addAuthor("tg");
					   document.addCreationDate();
					   document.addProducer();
					   document.addCreator("tg");
					   document.addTitle("Freight Rates");
					   document.setPageSize(PageSize.A4);
					   document.setMargins(50, 50, 50, 50);
					   
					   //open document
					   document.open();
						resultbean = exchangerateDAO.getView(bean.getMrgHdrNo());
						bean = resultbean.getMrgBean();
						listbean = resultbean.getLmrgBean();
						
						String logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";
						//System.out.println("logoImage:::::::::::::" + logoImage);
						Image jpg = Image.getInstance(logoImage);
						jpg.setAbsolutePosition(30f, 780f);
						jpg.scaleAbsolute(150f, 40f);

						document.add(jpg);
						
						logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";
						jpg = Image.getInstance(logoImage);
						jpg.setAbsolutePosition(500f, 780f);
						jpg.scaleAbsolute(75f, 40f);
						document.add(jpg);
					
					 Font bfBold123 = new Font(FontFamily.HELVETICA, 12,  Font.BOLD, new BaseColor(0, 0, 0)); 
						Paragraph paragraph = new Paragraph();
						
						Paragraph paragraphmain = new Paragraph();
						Paragraph paragraphmain1 = new Paragraph();
						Paragraph paragraphmain3 = new Paragraph();
						paragraphmain3 = new Paragraph("\n",bfBold123);
						paragraphmain = new Paragraph("Freight Rates \n",bfBold123);
						paragraphmain1 = new Paragraph("\n",bfBold123);
						paragraphmain.setAlignment(Element.ALIGN_CENTER);
						document.add(paragraphmain3);
						document.add(paragraphmain);
						document.add(paragraphmain1);
//						
						
						
						PdfPTable table = new PdfPTable(1);
						table.getDefaultCell().setBorder(0);
						Font bfBold12 = new Font(FontFamily.HELVETICA, 8,  Font.NORMAL, new BaseColor(0, 0, 0)); 
						Font bf12 = new Font(FontFamily.HELVETICA, 8); 
						 
						   table = new PdfPTable(2);
						   table.getDefaultCell().setBorder(0);
//						    table.setWidths(new int[]{4, 1});
						    table.setWidthPercentage(100);
//						    table.addCell("MRG No:"+bean.getmrgNo()+"");
//						    table.addCell("Origin : "+bean.getOrigin()+"");
////						    table.addCell("" + "");
//						    table.addCell("POL : " +bean.getPol()+"");
//						    
//						    table.addCell("POD : " +bean.getPod()+"");
////						    table.addCell("" + "");
//						    table.addCell("Destination : "+bean.getDestination1()+"");
//						    table.addCell("Validity : "+bean.getValidTill()+"");
//						    table.addCell("Yard Address: "+bean.getYardAddress()+"");
//						    table.addCell("RAC: "+bean.getQuotation()+"");
//						    table.addCell("Contact No.: " +bean.getSportName()+ "");
							Font tableFont = FontFactory.getFont("Helvetica", 10, Font.NORMAL);

						    table.addCell(new Paragraph("MRG No", tableFont));
						    table.addCell(new Paragraph(": " + bean.getmrgNo(), tableFont));

						    table.addCell(new Paragraph("Origin", tableFont));
						    table.addCell(new Paragraph(": " + bean.getOrigin1(), tableFont));

						    table.addCell(new Paragraph("POL", tableFont));
						    table.addCell(new Paragraph(": " + bean.getPol(), tableFont));

						    table.addCell(new Paragraph("POD", tableFont));
						    table.addCell(new Paragraph(": " + bean.getPod(), tableFont));
							

						    table.addCell(new Paragraph("Destination", tableFont));
						    table.addCell(new Paragraph(": " + bean.getDestinationName(), tableFont));

						    table.addCell(new Paragraph("Validity", tableFont));
						    table.addCell(new Paragraph(": " + bean.getValidTill(), tableFont));

							table.addCell("\n");
							table.addCell("\n");
							table.addCell("\n");
						    
						    
						    
						    
						    
						    document.add(table);

							   //create a paragraph
							   paragraph = new Paragraph("");

							   //specify column widths
							   float[] columnWidths = {3f, 1f, 1f, 1f,1.5f,1.5f};
							   //create PDF table with the given widths
							   table = new PdfPTable(columnWidths);
							   // set table width a percentage of the page width
							   table.setWidthPercentage(100f);
							 
							   //insert column headings
							   insertCell1(table, "Charge Type", Element.ALIGN_LEFT, 1, bfBold12);
							   insertCell1(table, "Container Type", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "Hazardous", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "Is OOG", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "Currency", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "Rate", Element.ALIGN_CENTER, 1, bfBold12);

							   table.setHeaderRows(1);
//							 
//							   insertCell(table, "TEMP", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell(table, "VENT", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell(table, "HUMIDITY", Element.ALIGN_CENTER, 1, bfBold12);
							   double orderTotal, total = 0;
							    
							   //just some random data to fill 
							   //for(int x=1; x<8; x++){
							   int i = 1;
							   for(MrgBean detail : listbean){
								   
								   
								   String temp ="";	
								   String vent ="";
								   String hum ="";
								   
								   if(detail.getTemp()!= null && detail.getTemp()!= "" )
								   {
									   temp = detail.getTemp();
								   }
								   else 
								   {
									   temp ="";
								   }
								   BaseColor color = BaseColor.BLACK;
								   if(detail.getConType().equalsIgnoreCase("D20")) {
									    color =  BaseColor.BLUE;
								   }
								   if(detail.getConType().equalsIgnoreCase("D40H")) {
									    color =  BaseColor.GREEN;
								   }
								   if(detail.getConType().equalsIgnoreCase("R40H")) {
									    color =  BaseColor.ORANGE;
								   }
								   insertCell(table, "" +detail.getChargeType()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   insertCell(table, "" +detail.getConType()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   insertCell(table, "" +detail.isHazardous()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   insertCell(table, "" +detail.isOog()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   insertCell(table, "" +detail.getCurrencyName()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   i++;
							   }
							   paragraph.add(table);
							   /*
							   //specify column widths
							   float[] columnWidths = {1f, 1f, 1f, 1f,1f,1f};
							   //create PDF table with the given widths
							   table = new PdfPTable(columnWidths);
							   // set table width a percentage of the page width
							   table.setWidthPercentage(100f);
							 
							   //insert column headings
							   insertCell(table, "", Element.ALIGN_LEFT, 1, bfBold12);
							   insertCell(table, "D20", Element.ALIGN_CENTER, 5, bfBold12);
							   table.setHeaderRows(1);
							 
							   //create section heading by cell merging
//							   insertCell(table, "1", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell(table, "Port Of Loading", Element.ALIGN_LEFT, 1, bfBold12);
//							   insertCell(table,  "" +bean.getPol()+"",Element.ALIGN_LEFT, 4, bfBold12);
//
//							   insertCell(table, "2", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell(table, "Port Of Discharge", Element.ALIGN_LEFT, 1, bfBold12);
//							   insertCell(table, "" +bean.getPod()+"", Element.ALIGN_LEFT, 4, bfBold12);
//							   
//							   insertCell(table, "3", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell(table, "Final Destination", Element.ALIGN_LEFT, 1, bfBold12);
//							   insertCell(table, "" +bean.getDestination()+"", Element.ALIGN_LEFT, 4, bfBold12);
//							   
//							   insertCell(table, "4", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell(table, "Commodity", Element.ALIGN_LEFT, 1, bfBold12);
//							   insertCell(table, ""+bean.getCommodityName()+"", Element.ALIGN_LEFT, 4, bfBold12);
//							   if()
							   for(MrgBean list1 :listbean) {
								if(list1.getConType() == "D20")
							   insertCell(table, ""+list1.getChargeName()+"", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell(table, "s2", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell(table, "s3", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell(table, "s4", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell(table, "s5", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell(table, "s6", Element.ALIGN_CENTER, 1, bfBold12);
//							   
							   }
							   paragraph.add(table);

							   //specify column widths
							   float[] columnWidths1 = {1f, 1f, 1f, 1f,1f,1f};
							   //create PDF table with the given widths
							   table = new PdfPTable(columnWidths1);
							   // set table width a percentage of the page width
							   table.setWidthPercentage(100f);
							 
							   //insert column headings
							   insertCell(table, "", Element.ALIGN_LEFT, 1, bfBold12);
							   insertCell(table, "D40H", Element.ALIGN_CENTER, 5, bfBold12);
							   table.setHeaderRows(1);
							 
							   insertCell(table, "s1", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell(table, "s2", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell(table, "s3", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell(table, "s4", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell(table, "s5", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell(table, "s6", Element.ALIGN_CENTER, 1, bfBold12);
							  
							   paragraph.add(table);

							   //specify column widths
							   float[] columnWidths11 = {1f, 1f, 1f, 1f,1f,1f};
							   //create PDF table with the given widths
							   table = new PdfPTable(columnWidths11);
							   // set table width a percentage of the page width
							   table.setWidthPercentage(100f);
							 
							   //insert column headings
							   insertCell(table, "", Element.ALIGN_LEFT, 1, bfBold12);
							   insertCell(table, "R40", Element.ALIGN_CENTER, 5, bfBold12);
							   table.setHeaderRows(1);
							 
							   insertCell(table, "s1", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell(table, "s2", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell(table, "s3", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell(table, "s4", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell(table, "s5", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell(table, "s6", Element.ALIGN_CENTER, 1, bfBold12);
							  
							   paragraph.add(table);*/
							   // add the paragraph to the document
							   document.add(paragraph);
		
		         document.close();
		         writer.close();

		         bean1.setSuccess(true);
//					bean.setMessage("No data !");
//}else {
		}catch(Exception e) {
			bean1.setSuccess(false);
			bean1.setMessage("No data !");
			e.printStackTrace();
			
		}
		return bean1;
	}
	public PdfPCell createCell(String content, int colspan, int rowspan, int border) {
	    font = new Font(FontFamily.HELVETICA, 10);

	    PdfPCell cell = new PdfPCell(new Phrase(content, font));
	    cell.setColspan(colspan);
	    cell.setRowspan(rowspan);
	    cell.setBorder(border);
	    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    return cell;
	}
	private void insertCell(PdfPTable table, String text, int align,BaseColor color, int colspan, Font font){
		   
		  //create a new cell with the specified Text and Font
		  PdfPCell cell = new PdfPCell(new Phrase(text.trim(), (com.itextpdf.text.Font) font));
		  //set the cell alignment
		  cell.setHorizontalAlignment(align);
		  //set the cell column span in case you want to merge two or more cells
		  cell.setColspan(colspan);
		  cell.setBorderColor(color);
		  //in case there is no text and you wan to create an empty row
		  if(text.trim().equalsIgnoreCase("")){
		   cell.setMinimumHeight(10f);
		  }
		  //add the call to the table
		  table.addCell(cell);
		   
		 }
	private void insertCell1(PdfPTable table, String text, int align, int colspan, Font font){
		   
		  //create a new cell with the specified Text and Font
		  PdfPCell cell = new PdfPCell(new Phrase(text.trim(), (com.itextpdf.text.Font) font));
		  //set the cell alignment
		  cell.setHorizontalAlignment(align);
		  //set the cell column span in case you want to merge two or more cells
		  cell.setColspan(colspan);
//		  cell.setBorderColor(color);/
		  //in case there is no text and you wan to create an empty row
		  if(text.trim().equalsIgnoreCase("")){
		   cell.setMinimumHeight(10f);
		  }
		  //add the call to the table
		  table.addCell(cell);
		   
		 }

	@Override
	public MrgBean pdfExportBulk(MrgBean bean, String exportFilesPath) {
//		MrgBean bean =new MrgBean();
		MrgResultBean resultbean = new MrgResultBean();
		List<MrgBean> listbean = new ArrayList<>();
		try {
//			Document document = new Document();
		

			Document document = new Document();
		         PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(exportFilesPath+"/Freight Rates.pdf"));
		         document.open();
		         	
//					String logoImage= "https://swifly.sfsline.com/img/sfslogo.png";
//					//System.out.println("logoImage:::::::::::::"+logoImage);
//					Image jpg = Image.getInstance(logoImage);
//					jpg.setAbsolutePosition(30,750);
//					jpg.scaleAbsolute(150, 60);
//					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
//																		// 60);
//					document.add(jpg);
					
					document.addAuthor("tg");
					   document.addCreationDate();
					   document.addProducer();
					   document.addCreator("tg");
					   document.addTitle("Freight Rates");
					   document.setPageSize(PageSize.A3);
					   document.setMargins(50, 50, 50, 50);
					   
					   //open document
					   document.open();
//					   for(MrgBean listbean1 :list) {
//						resultbean = exchangerateDAO.getView("MRG0007");
//						bean = resultbean.getMrgBean();
//						listbean = resultbean.getLmrgBean();
						listbean = exchangerateDAO.getMRG_VIEW_DETAILS(bean);
						String logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";
						//System.out.println("logoImage:::::::::::::" + logoImage);
						Image jpg = Image.getInstance(logoImage);
						jpg.setAbsolutePosition(30f, 1100f);
						jpg.scaleAbsolute(150f, 40f);

						document.add(jpg);
						
						logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";
						jpg = Image.getInstance(logoImage);
						jpg.setAbsolutePosition(700f, 1100f);
						jpg.scaleAbsolute(75f, 40f);
						document.add(jpg);
					
					 Font bfBold123 = new Font(FontFamily.HELVETICA, 12,  Font.BOLD, new BaseColor(0, 0, 0)); 
						Paragraph paragraph = new Paragraph();
						
						Paragraph paragraphmain = new Paragraph();
						Paragraph paragraphmain1 = new Paragraph();
						Paragraph paragraphmain3 = new Paragraph();
						paragraphmain3 = new Paragraph("\n",bfBold123);
						paragraphmain = new Paragraph("Freight Rates \n",bfBold123);
						paragraphmain1 = new Paragraph("\n",bfBold123);
						paragraphmain.setAlignment(Element.ALIGN_CENTER);
						document.add(paragraphmain3);
						document.add(paragraphmain);
						document.add(paragraphmain1);
//						
						
						
						PdfPTable table = new PdfPTable(1);
						table.getDefaultCell().setBorder(0);
						Font bfBold12 = new Font(FontFamily.HELVETICA, 8,  Font.NORMAL, new BaseColor(0, 0, 0)); 
						Font bf12 = new Font(FontFamily.HELVETICA, 8); 
						 
						   table = new PdfPTable(2);
						   table.getDefaultCell().setBorder(0);
//						    table.setWidths(new int[]{4, 1});
						    table.setWidthPercentage(100);
//						    table.addCell("MRG No:"+bean.getmrgNo()+"");
//						    table.addCell("Origin : "+bean.getOrigin()+"");
////						    table.addCell("" + "");
//						    table.addCell("POL : " +bean.getPol()+"");
//						    
//						    table.addCell("POD : " +bean.getPod()+"");
////						    table.addCell("" + "");
//						    table.addCell("Destination : "+bean.getDestination1()+"");
//						    table.addCell("Validity : "+bean.getValidTill()+"");
//						    table.addCell("Yard Address: "+bean.getYardAddress()+"");
//						    table.addCell("RAC: "+bean.getQuotation()+"");
//						    table.addCell("Contact No.: " +bean.getSportName()+ "");
							Font tableFont = FontFactory.getFont("Helvetica", 10, Font.NORMAL);

//						    table.addCell(new Paragraph("MRG No", tableFont));
//						    table.addCell(new Paragraph(": " + bean.getmrgNo(), tableFont));
//
//						    table.addCell(new Paragraph("Origin", tableFont));
//						    table.addCell(new Paragraph(": " + bean.getOrigin1(), tableFont));
//
//						    table.addCell(new Paragraph("POL", tableFont));
//						    table.addCell(new Paragraph(": " + bean.getPol(), tableFont));
//
//						    table.addCell(new Paragraph("POD", tableFont));
//						    table.addCell(new Paragraph(": " + bean.getPod(), tableFont));
//							
//
//						    table.addCell(new Paragraph("Destination", tableFont));
//						    table.addCell(new Paragraph(": " + bean.getDestinationName(), tableFont));
//
//						    table.addCell(new Paragraph("Validity", tableFont));
//						    table.addCell(new Paragraph(": " + bean.getValidTill(), tableFont));

							table.addCell("\n");
							table.addCell("\n");
							table.addCell("\n");
						    
						    
						    
						    
						    
						    document.add(table);

							   //create a paragraph
							   paragraph = new Paragraph("");

							   //specify column widths
							   float[] columnWidths = {1f, 1f, 1f, 1f, 1f,1f,5f,5f,5f};
							   //create PDF table with the given widths
							   table = new PdfPTable(columnWidths);
							   // set table width a percentage of the page width
							   table.setWidthPercentage(100f);
							 
							   //insert column headings
							   insertCell1(table, "Sl No", Element.ALIGN_LEFT, 1, bfBold12);
							   insertCell1(table, "Origin", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "POL", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "POD", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "Dest", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "Valid Till", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "D20", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "D40H", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "R40H", Element.ALIGN_CENTER, 1, bfBold12);
							   table.setHeaderRows(1);
//								  PdfPCell cell = new PdfPCell(new Phrase("S1", (com.itextpdf.text.Font) font));
//
//							 table.addCell(cell);
							   PdfPTable table2 = new PdfPTable(9);
//							    table2.addCell("Date");
//							    table2.addCell("Place");
//							    table2.addCell("Date");
//							    table2.addCell("Place");
//							    table2.addCell("Date");
//							    table2.addCell("Place");
							    table.addCell(new PdfPCell(table2));
							    PdfPTable table21 = new PdfPTable(9);
//							    table21.addCell("Date");
//							    table21.addCell("Place");
//							    table21.addCell("Date");
//							    table21.addCell("Place");
//							    table21.addCell("Date");
//							    table21.addCell("Place");
							    table.addCell(new PdfPCell(table21));
							    PdfPTable table211 = new PdfPTable(9);
//							    table211.addCell("Date");
//							    table211.addCell("Place");
//							    table211.addCell("Date");
//							    table211.addCell("Place");
//							    table211.addCell("Date");
//							    table211.addCell("Place");
							    table.addCell(new PdfPCell(table211));
							    PdfPTable table2111 = new PdfPTable(9);
//							    table2111.addCell("Date");
//							    table2111.addCell("Place");
//							    table2111.addCell("Date");
//							    table2111.addCell("Place");
//							    table2111.addCell("Date");
//							    table2111.addCell("Place");
							    table.addCell(new PdfPCell(table2111));
							    PdfPTable table21111 = new PdfPTable(9);
//							    table2111.addCell("Date");
//							    table2111.addCell("Place");
//							    table2111.addCell("Date");
//							    table2111.addCell("Place");
//							    table2111.addCell("Date");
//							    table2111.addCell("Place");
							    table.addCell(new PdfPCell(table21111));
							    
							 
							    PdfPTable table211111 = new PdfPTable(12);
							    
							   
//							    table21111.addCell("Date");
//							    table21111.addCell("Place");
//							    table21111.addCell("Date");
//							    table21111.addCell("Place");
//							    table21111.addCell("Date");
//							    table21111.addCell("Place");
							    table.addCell(new PdfPCell(table211111));
							    Font tableFont1 = FontFactory.getFont("Helvetica", 6, Font.NORMAL);
							   
							    
							    

							    int No20 = 0;

							    boolean flagD20_1 = true;
							    boolean flagD20_2 = true;
							    boolean flagD20_3 = true;
							    boolean flagD20_4 = true;
							    boolean flagD20_5 = true;
							    boolean flagD20_6 = true;
							    boolean flagD20_7 = true;
							    boolean flagD20_8 = true;
							    boolean flagD20_9 = true;
							    
							    for(MrgBean detail : listbean){
							    	if(!detail.getD20_rocf().equalsIgnoreCase("0") || detail.getD20_rocf() == "0") {
							    		flagD20_1 = false;
							    	}
							    	if(!detail.getD20_rbaf().equalsIgnoreCase("0") || detail.getD20_rbaf() == "0") {
							    		flagD20_2 = false;
							    	}
							    	if(!detail.getD20_rwrs().equalsIgnoreCase("0") || detail.getD20_rwrs() == "0") {
							    		flagD20_3 = false;
							    	}
							     	if(!detail.getD20_rlss().equalsIgnoreCase("0") || detail.getD20_rlss() == "0") {
							    		flagD20_4 = false;
							    	}

							    	if(!detail.getD20_rhaz().equalsIgnoreCase("0") || detail.getD20_rhaz() == "0") {
							    		flagD20_5 = false;
							    	}
							    	if(!detail.getD20_risp().equalsIgnoreCase("0") || detail.getD20_risp() == "0") {
							    		flagD20_6 = false;
							    	}
							    	if(!detail.getD20_rwcs().equalsIgnoreCase("0") || detail.getD20_rwcs() == "0") {
							    		flagD20_7 = false;
							    	}
							    	if(!detail.getD20_recr().equalsIgnoreCase("0") || detail.getD20_recr() == "0") {
							    		flagD20_8 = false;
							    	}
							    	if(!detail.getD20_rpcs().equalsIgnoreCase("0") || detail.getD20_rpcs() == "0") {
							    		flagD20_9 = false;
							    	}
							    }
//
							    	
								if(flagD20_1 == false) {
									No20++;
								}	
								if(flagD20_2 == false) {
									No20++;	
								}	
								if(flagD20_3 == false) {
									No20++;
								}	
								if(flagD20_4 == false) {
									No20++;
								}	
								if(flagD20_5 == false) {
									No20++;
								}	
								if(flagD20_6 == false) {
									No20++;
								}
								if(flagD20_7 == false) {
									No20++;
								}
								if(flagD20_8 == false) {
									No20++;
								}
								if(flagD20_9 == false) {
									No20++;
								}

								if(No20 == 0) {
									No20 = 9;
								}
							    PdfPTable d20 = new PdfPTable(No20);
						    	if(flagD20_1 == false) {

								    PdfPCell d20_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
								    d20.addCell(d20_myCell);
						    	}
//						    	
//
						    	if(flagD20_2== false) {
						    		   PdfPCell d20_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
									    d20.addCell(d20_myCell1);
						    	}
//						    	
//
						    	if(flagD20_3 == false) {

								    PdfPCell d20_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
								    d20.addCell(d20_myCell2);
						    	}
						    	if(flagD20_4 == false) {

								    PdfPCell d20_myCell3 = new PdfPCell(new Phrase("OPERATIONAL COST RECOVERY", tableFont1));
								    d20.addCell(d20_myCell3);
						    	}
						    	if(flagD20_5== false) {

								    PdfPCell d20_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
								    d20.addCell(d20_myCell4);
						    	}
//
						    	if(flagD20_6 == false) {

								    PdfPCell d20_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
								    d20.addCell(d20_myCell5);
						    	}
						    	if(flagD20_7 == false) {

								    PdfPCell d20_myCell6 = new PdfPCell(new Phrase("WINTER SEASON SURCHARGE", tableFont1));
								    d20.addCell(d20_myCell6);
						    	}

						    	if(flagD20_8 == false) {

								    PdfPCell d20_myCell6 = new PdfPCell(new Phrase("EMERGENCY COST RECOVERY", tableFont1));
								    d20.addCell(d20_myCell6);
						    	}
						    	if(flagD20_9 == false) {

								    PdfPCell d20_myCell6 = new PdfPCell(new Phrase("PORT CONGESTION SURCHARGE", tableFont1));
								    d20.addCell(d20_myCell6);
						    	}
							    
							    
							    /*
							    PdfPTable d20 = new PdfPTable(6);
							    PdfPCell myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
							    d20.addCell(myCell);
							    d20.addCell("OCEAN FREIGHT");

							    PdfPCell myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
							    d20.addCell(myCell1);
							    PdfPCell myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
							    d20.addCell(myCell2);
							    PdfPCell myCell3 = new PdfPCell(new Phrase("LOW SULPHUR SURCHAGE", tableFont1));
							    d20.addCell(myCell3);
							    PdfPCell myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
							    d20.addCell(myCell4);
							    PdfPCell myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
							    d20.addCell(myCell5);*/
//							    d20.addCell("BUNKER ADJUSTMENT FACTOR");
//							    d20.addCell("WAR RISK SURCHARGES");
//							    d20.addCell("LOW SULPHUR SURCHAGE");
//							    d20.addCell("IMCO / HAZARDOUS SURCHARGE");
//							    d20.addCell("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE");
							    table.addCell(new PdfPCell(d20));
//							    d40.addCell("ROCF");
//							    d40.addCell("RBAF");
//							    d40.addCell("RWRS");
//							    d40.addCell("RLSS");
//							    d40.addCell("RHAZ");
//							    d40.addCell("RISP");
//							    d40.addCell("OCEAN FREIGHT");
//							    d40.addCell("BUNKER ADJUSTMENT FACTOR");
//							    d40.addCell("WAR RISK SURCHARGES");
//							    d40.addCell("LOW SULPHUR SURCHAGE");
//							    d40.addCell("IMCO / HAZARDOUS SURCHARGE");
//							    d40.addCell("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE");
							   
							    int No40 = 0;

							    boolean flagD40_1 = true;
							    boolean flagD40_2 = true;
							    boolean flagD40_3 = true;
							    boolean flagD40_4 = true;
							    boolean flagD40_5 = true;
							    boolean flagD40_6 = true;
							    boolean flagD40_7 = true;
							    boolean flagD40_8 = true;
							    boolean flagD40_9 = true;
							    for(MrgBean detail : listbean){
							    	if(!detail.getD40_rocf().equalsIgnoreCase("0") || detail.getD40_rocf() == "0") {
							    		flagD40_1 = false;
							    	}
							    	if(!detail.getD40_rbaf().equalsIgnoreCase("0") || detail.getD40_rbaf() == "0") {
							    		flagD40_2 = false;
							    	}
							    	if(!detail.getD40_rwrs().equalsIgnoreCase("0") || detail.getD40_rwrs() == "0") {
							    		flagD40_3 = false;
							    	}
							     	if(!detail.getD40_rlss().equalsIgnoreCase("0") || detail.getD40_rlss() == "0") {
							    		flagD40_4 = false;
							    	}

							    	if(!detail.getD40_rhaz().equalsIgnoreCase("0") || detail.getD40_rhaz() == "0") {
							    		flagD40_5 = false;
							    	}
							    	if(!detail.getD40_risp().equalsIgnoreCase("0") || detail.getD40_risp() == "0") {
							    		flagD40_6 = false;
							    	}
							    	if(!detail.getD40_rwcs().equalsIgnoreCase("0") || detail.getD40_rwcs() == "0") {
							    		flagD40_7 = false;
							    	}
							    	if(!detail.getD40_recr().equalsIgnoreCase("0") || detail.getD40_recr() == "0") {
							    		flagD40_8 = false;
							    	}
							    	if(!detail.getD40_rpcs().equalsIgnoreCase("0") || detail.getD40_rpcs() == "0") {
							    		flagD40_9 = false;
							    	}
							    }
//
							    	
								if(flagD40_1 == false) {
									No40++;
								}	
								if(flagD40_2 == false) {
									No40++;	
								}	
								if(flagD40_3 == false) {
									No40++;
								}	
								if(flagD40_4 == false) {
									No40++;
								}	
								if(flagD40_5 == false) {
									No40++;
								}	
								if(flagD40_6 == false) {
									No40++;
								}
								if(flagD40_7 == false) {
									No40++;
								}

								if(flagD40_8 == false) {
									No40++;
								}
								if(flagD40_9 == false) {
									No40++;
								}
								if(No40 == 0) {
									No40 = 9;
								}
							    PdfPTable d40 = new PdfPTable(No40);
						    	if(flagD40_1 == false) {

								    PdfPCell d40_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
								    d40.addCell(d40_myCell);
						    	}
//						    	
//
						    	if(flagD40_2== false) {
						    		   PdfPCell d40_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
									    d40.addCell(d40_myCell1);
						    	}
//						    	
//
						    	if(flagD40_3 == false) {

								    PdfPCell d40_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
								    d40.addCell(d40_myCell2);
						    	}
						    	if(flagD40_4 == false) {

								    PdfPCell d40_myCell3 = new PdfPCell(new Phrase("OPERATIONAL COST RECOVERY", tableFont1));
								    d40.addCell(d40_myCell3);
						    	}
						    	if(flagD40_5== false) {

								    PdfPCell d40_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
								    d40.addCell(d40_myCell4);
						    	}
//
						    	if(flagD40_6 == false) {

								    PdfPCell d40_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
								    d40.addCell(d40_myCell5);
						    	}
						    	if(flagD40_7 == false) {

								    PdfPCell d40_myCell6 = new PdfPCell(new Phrase("WINTER SEASON SURCHARGE", tableFont1));
								    d40.addCell(d40_myCell6);
						    	}
						    	if(flagD40_8 == false) {

								    PdfPCell d40_myCell6 = new PdfPCell(new Phrase("EMERGENCY COST RECOVERY", tableFont1));
								    d40.addCell(d40_myCell6);
						    	}
						    	if(flagD40_9 == false) {

								    PdfPCell d40_myCell6 = new PdfPCell(new Phrase("PORT CONGESTION SURCHARGE", tableFont1));
								    d40.addCell(d40_myCell6);
						    	}
							    
//							    PdfPCell d40_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
//							    d40.addCell(d40_myCell);
							    /*d20.addCell("OCEAN FREIGHT");*/

//							    PdfPCell d40_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
//							    d40.addCell(d40_myCell1);
//							    PdfPCell d40_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
//							    d40.addCell(d40_myCell2);
////							    PdfPCell d40_myCell3 = new PdfPCell(new Phrase("LOW SULPHUR SURCHAGE", tableFont1));
////							    d40.addCell(d40_myCell3);
//							    PdfPCell d40_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
//							    d40.addCell(d40_myCell4);
//							    PdfPCell d40_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
//							    d40.addCell(d40_myCell5);
							    table.addCell(new PdfPCell(d40));
							    
							    

							    int NoR40 = 0;

							    boolean flagR40_1 = true;
							    boolean flagR40_2 = true;
							    boolean flagR40_3 = true;
							    boolean flagR40_4 = true;
							    boolean flagR40_5 = true;
							    boolean flagR40_6 = true;
							    boolean flagR40_7 = true;
							    boolean flagR40_8 = true;
							    boolean flagR40_9 = true;
							    boolean flagR40_10 = true;
							    boolean flagR40_11 = true;
							    boolean flagR40_12 = true;
							    for(MrgBean detail : listbean){
							    	if(!detail.getR40_rocf().equalsIgnoreCase("0") || detail.getR40_rocf() == "0") {
							    		flagR40_1 = false;
							    	}
							    	if(!detail.getR40_rbaf().equalsIgnoreCase("0") || detail.getR40_rbaf() == "0") {
							    		flagR40_2 = false;
							    	}
							    	if(!detail.getR40_rwrs().equalsIgnoreCase("0") || detail.getR40_rwrs() == "0") {
							    		flagR40_3 = false;
							    	}
							     	if(!detail.getR40_rlss().equalsIgnoreCase("0") || detail.getR40_rlss() == "0") {
							    		flagR40_4 = false;
							    	}

							    	if(!detail.getR40_rhaz().equalsIgnoreCase("0") || detail.getR40_rhaz() == "0") {
							    		flagR40_5 = false;
							    	}
							    	if(!detail.getR40_risp().equalsIgnoreCase("0") || detail.getR40_risp() == "0") {
							    		flagR40_6 = false;
							    	}
							    	if(!detail.getR40_rpcc().equalsIgnoreCase("0") || detail.getR40_rpcc() == "0") {
							    		flagR40_7 = false;
							    	}
							    	if(!detail.getR40_rpti().equalsIgnoreCase("0") || detail.getR40_rpti() == "0") {
							    		flagR40_8 = false;
							    	}
							    	if(!detail.getR40_rwcs().equalsIgnoreCase("0") || detail.getR40_rwcs() == "0") {
							    		flagR40_9 = false;
							    	}
							    	if(!detail.getR40_recr().equalsIgnoreCase("0") || detail.getR40_recr() == "0") {
							    		flagR40_10 = false;
							    	}
							    	if(!detail.getR40_rpcs().equalsIgnoreCase("0") || detail.getR40_rpcs() == "0") {
							    		flagR40_11 = false;
							    	}
							    	if(!detail.getR40_rrfr().equalsIgnoreCase("0") || detail.getR40_rrfr() == "0") {
							    		flagR40_12 = false;
							    	}
							    }
//
							    	
								if(flagR40_1 == false) {
									NoR40++;
								}	
								if(flagR40_2 == false) {
									NoR40++;	
								}	
								if(flagR40_3 == false) {
									NoR40++;
								}	
								if(flagR40_4 == false) {
									NoR40++;
								}	
								if(flagR40_5 == false) {
									NoR40++;
								}	
								if(flagR40_6 == false) {
									NoR40++;
								}	
								if(flagR40_7 == false) {
									NoR40++;
								}
								if(flagR40_8 == false) {
									NoR40++;
								}
								if(flagR40_9 == false) {
									NoR40++;
								}
								if(flagR40_10 == false) {
									NoR40++;
								}
								if(flagR40_11 == false) {
									NoR40++;
								}
								if(flagR40_12 == false) {
									NoR40++;
								}
								if(NoR40 == 0) {
									NoR40 = 12;
								}
							    PdfPTable R40 = new PdfPTable(NoR40);
						    	if(flagR40_1 == false) {

								    PdfPCell R40_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
								    R40.addCell(R40_myCell);
						    	}
//						    	
//
						    	if(flagR40_2== false) {
						    		   PdfPCell R40_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
									    R40.addCell(R40_myCell1);
						    	}
//						    	
//
						    	if(flagR40_3 == false) {

								    PdfPCell R40_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
								    R40.addCell(R40_myCell2);
						    	}
						    	if(flagR40_4 == false) {

								    PdfPCell R40_myCell3 = new PdfPCell(new Phrase("OPERATIONAL COST RECOVERY", tableFont1));
								    R40.addCell(R40_myCell3);
						    	}
						    	if(flagR40_5== false) {

								    PdfPCell R40_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
								    R40.addCell(R40_myCell4);
						    	}
//
						    	if(flagR40_6 == false) {

								    PdfPCell R40_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
								    R40.addCell(R40_myCell5);
						    	}

						    	if(flagR40_7 == false) {

								    PdfPCell R40_myCell6 = new PdfPCell(new Phrase("REEFER PRE COOLING CHARGE", tableFont1));
								    R40.addCell(R40_myCell6);
						    	}
						    	if(flagR40_8 == false) {

								    PdfPCell R40_myCell6 = new PdfPCell(new Phrase("PRE-TRIP INSPECTION", tableFont1));
								    R40.addCell(R40_myCell6);
						    	}
						    	if(flagR40_9 == false) {

								    PdfPCell R40_myCell6 = new PdfPCell(new Phrase("WINTER SEASON SURCHARGE", tableFont1));
								    R40.addCell(R40_myCell6);
						    	}
						    	if(flagR40_10 == false) {

								    PdfPCell R40_myCell6 = new PdfPCell(new Phrase("EMERGENCY COST RECOVERY", tableFont1));
								    R40.addCell(R40_myCell6);
						    	}

						    	if(flagR40_11 == false) {

								    PdfPCell R40_myCell6 = new PdfPCell(new Phrase("PORT CONGESTION SURCHARGE", tableFont1));
								    R40.addCell(R40_myCell6);
						    	}

						    	if(flagR40_12 == false) {

								    PdfPCell R40_myCell6 = new PdfPCell(new Phrase("REEFER SURCHARGE", tableFont1));
								    R40.addCell(R40_myCell6);
						    	}
							    
							    
							    
							    
							    
//							    PdfPTable R40 = new PdfPTable(6);
//							    R40.addCell("ROCF");
//							    R40.addCell("RBAF");
//							    R40.addCell("RWRS");
//							    R40.addCell("RLSS");
//							    R40.addCell("RPCC");
//							    R40.addCell("PRTI");
//							    R40.addCell("OCEAN FREIGHT");
//							    R40.addCell("BUNKER ADJUSTMENT FACTOR");
//							    R40.addCell("WAR RISK SURCHARGES");
//							    R40.addCell("LOW SULPHUR SURCHAGE");
//							    R40.addCell("IMCO / HAZARDOUS SURCHARGE");
//							    R40.addCell("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE");
//							    PdfPCell R40_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
//							    R40.addCell(R40_myCell);
//							    /*d20.addCell("OCEAN FREIGHT");*/
//
//							    PdfPCell R40_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
//							    R40.addCell(R40_myCell1);
//							    PdfPCell R40_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
//							    R40.addCell(R40_myCell2);
//							    PdfPCell R40_myCell3 = new PdfPCell(new Phrase("LOW SULPHUR SURCHAGE", tableFont1));
//							    R40.addCell(R40_myCell3);
//							    PdfPCell R40_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
//							    R40.addCell(R40_myCell4);
//							    PdfPCell R40_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
//							    R40.addCell(R40_myCell5);
//							    table.addCell(new PdfPCell(d40));
							    table.addCell(new PdfPCell(R40));
							    
							    
							   double orderTotal, total = 0;
							    
							   //just some random data to fill 
							   //for(int x=1; x<8; x++){
							   int i = 1;
							   if(listbean.size() > 0) {
							   for(MrgBean detail : listbean){
								   
								   
								   String temp ="";	
								   String vent ="";
								   String hum ="";
								   
//								   if(detail.getTemp()!= null && detail.getTemp()!= "" )
//								   {
//									   temp = detail.getTemp();
//								   }
//								   else 
//								   {
//									   temp ="";
//								   }
								   BaseColor color = BaseColor.BLACK;
//								   if(detail.getConType().equalsIgnoreCase("D20")) {
//									    color =  BaseColor.BLUE;
//								   }
//								   if(detail.getConType().equalsIgnoreCase("D40")) {
//									    color =  BaseColor.GREEN;
//								   }
//								   if(detail.getConType().equalsIgnoreCase("R40")) {
//									    color =  BaseColor.ORANGE;
//								   }
								   insertCell(table, "" +i+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   insertCell(table, "" +detail.getOrigin()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   insertCell(table, "" +detail.getPol()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   insertCell(table, "" +detail.getPod()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   
								   insertCell(table, "" +detail.getDestination1()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								      insertCell(table, "" +detail.getValid_till()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//								   insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//								   insertCell(table, "" +detail.getCurrencyName()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//								   insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//
//								   PdfPTable table22 = new PdfPTable(6);
////								    table2.addCell("Date");
////								    table2.addCell("Place");
////								    table2.addCell("Date");
////								    table2.addCell("Place");
////								    table2.addCell("Date");
////								    table2.addCell("Place");
//								    table.addCell(new PdfPCell(table22));
//								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//
//								    PdfPTable table212 = new PdfPTable(6);
////								    table21.addCell("Date");
////								    table21.addCell("Place");
////								    table21.addCell("Date");
////								    table21.addCell("Place");
////								    table21.addCell("Date");
////								    table21.addCell("Place");
//								    table.addCell(new PdfPCell(table212));
//								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//
//								    PdfPTable table2112 = new PdfPTable(6);
////								    table211.addCell("Date");
////								    table211.addCell("Place");
////								    table211.addCell("Date");
////								    table211.addCell("Place");
////								    table211.addCell("Date");
////								    table211.addCell("Place");
//								    table.addCell(new PdfPCell(table2112));
//								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//
//								    PdfPTable table21112 = new PdfPTable(6);
////								    table2111.addCell("Date");
////								    table2111.addCell("Place");
////								    table2111.addCell("Date");
////								    table2111.addCell("Place");
////								    table2111.addCell("Date");
////								    table2111.addCell("Place");
//								    table.addCell(new PdfPCell(table21112));
//								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//
//								    PdfPTable table211112 = new PdfPTable(6);
////								    table21111.addCell("Date");
////								    table21111.addCell("Place");
////								    table21111.addCell("Date");
////								    table21111.addCell("Place");
////								    table21111.addCell("Date");
////								    table21111.addCell("Place");
//								    table.addCell(new PdfPCell(table211112));
//								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//								   Font fontH1 = new Font(Currier, 16, Font.NORMAL);
								   BaseFont bf = BaseFont.createFont(
					                        BaseFont.TIMES_ROMAN,
					                        BaseFont.CP1252,
					                        BaseFont.EMBEDDED);
					                Font font = new Font(bf, 12);
					 
								    PdfPTable d20_test = new PdfPTable(No20);
								    
								    
								    
								    if(detail.getD20_rocf().equalsIgnoreCase("0") || detail.getD20_rocf().equalsIgnoreCase("null")) {
								    	detail.setD20_rocf("");
								    }
								    if(detail.getD20_rwrs().equalsIgnoreCase("0") || detail.getD20_rwrs().equalsIgnoreCase("null")) {
								    	detail.setD20_rwrs("");
								    }
								    if(detail.getD20_rbaf().equalsIgnoreCase("0") || detail.getD20_rbaf().equalsIgnoreCase("null")) {
								    	detail.setD20_rbaf("");
								    }
								    if(detail.getD20_rlss().equalsIgnoreCase("0") || detail.getD20_rlss().equalsIgnoreCase("null")) {
								    	detail.setD20_rlss("");
								    }
								    if(detail.getD20_rhaz().equalsIgnoreCase("0") || detail.getD20_rhaz().equalsIgnoreCase("null")) {
								    	detail.setD20_rhaz("");
								    }

								    if(detail.getD20_risp().equalsIgnoreCase("0") || detail.getD20_risp().equalsIgnoreCase("null")) {
								    	detail.setD20_risp("");
								    }
								    

								    if(detail.getD20_rwcs().equalsIgnoreCase("0") || detail.getD20_rwcs().equalsIgnoreCase("null")) {
								    	detail.setD20_rwcs("");
								    }


								    if(detail.getD20_recr().equalsIgnoreCase("0") || detail.getD20_recr().equalsIgnoreCase("null")) {
								    	detail.setD20_recr("");
								    }


								    if(detail.getD20_rpcs().equalsIgnoreCase("0") || detail.getD20_rpcs().equalsIgnoreCase("null")) {
								    	detail.setD20_rpcs("");
								    }
								    

									if(flagD20_1 == false) {
								    PdfPCell d20myCell = new PdfPCell(new Phrase(""+detail.getD20_rocf()+"", tableFont1));
								    d20_test.addCell(d20myCell);
									}
									if(flagD20_2 == false) {
								    PdfPCell d20myCell1 = new PdfPCell(new Phrase(""+detail.getD20_rbaf()+"", tableFont1));
								    d20_test.addCell(d20myCell1);
									}
									if(flagD20_3 == false) {
								    PdfPCell d20myCell2 = new PdfPCell(new Phrase(""+detail.getD20_rwrs()+"", tableFont1));
								    d20_test.addCell(d20myCell2);
									}
									if(flagD20_4 == false) {
								    PdfPCell d20myCell3 = new PdfPCell(new Phrase(""+detail.getD20_rlss()+"", tableFont1));
								    d20_test.addCell(d20myCell3);
									}
									if(flagD20_5 == false) {
								    PdfPCell d20myCell4 = new PdfPCell(new Phrase(""+detail.getD20_rhaz()+"", tableFont1));
								    d20_test.addCell(d20myCell4);
									}
									if(flagD20_6 == false) {
								    PdfPCell d20myCell5 = new PdfPCell(new Phrase(""+detail.getD20_risp()+"", tableFont1));
								    d20_test.addCell(d20myCell5); 
									}if(flagD20_7 == false) {
									    PdfPCell d20myCell5 = new PdfPCell(new Phrase(""+detail.getD20_rwcs()+"", tableFont1));
									    d20_test.addCell(d20myCell5); 
										}
									if(flagD20_8 == false) {
									    PdfPCell d20myCell5 = new PdfPCell(new Phrase(""+detail.getD20_recr()+"", tableFont1));
									    d20_test.addCell(d20myCell5); 
										}
									if(flagD20_9 == false) {
									    PdfPCell d20myCell5 = new PdfPCell(new Phrase(""+detail.getD20_rpcs()+"", tableFont1));
									    d20_test.addCell(d20myCell5); 
										}

								    
//								    PdfPTable d20_test = new PdfPTable(6);
								  /*  PdfPCell d20myCell = new PdfPCell(new Phrase(""+detail.getD20_rocf()+"", tableFont1));
								    d20_test.addCell(d20myCell);
								    d20.addCell("OCEAN FREIGHT");

								    PdfPCell d20myCell1 = new PdfPCell(new Phrase(""+detail.getD20_rwrs()+"", tableFont1));
								    d20_test.addCell(d20myCell1);
								    PdfPCell d20myCell2 = new PdfPCell(new Phrase(""+detail.getD20_rbaf()+"", tableFont1));
								    d20_test.addCell(d20myCell2);
								    PdfPCell d20myCell3 = new PdfPCell(new Phrase(""+detail.getD20_rlss()+"", tableFont1));
								    d20_test.addCell(d20myCell3);
								    PdfPCell d20myCell4 = new PdfPCell(new Phrase(""+detail.getD20_rlss()+"", tableFont1));
								    d20_test.addCell(d20myCell4);
								    PdfPCell d20myCell5 = new PdfPCell(new Phrase(""+detail.getD20_risp()+"", tableFont1));
								    d20_test.addCell(d20myCell5); */
//								    d20_test.addCell(""+detail.getD20_rocf()+"");
//								    d20_test.addCell(""+detail.getD20_rwrs()+"");
//								    d20_test.addCell(""+detail.getD20_rbaf()+"");
//								    d20_test.addCell(""+detail.getD20_rlss()+"");
//								    d20_test.addCell(""+detail.getD20_rhaz()+"");
//								    d20_test.addCell(""+detail.getD20_risp()+"");

								    
//								    d20_test.addCell("RBAF");
//								    d20_test.addCell("RWRS");
//								    d20_test.addCell("RLSS");
//								    d20_test.addCell("RHAZ");
//								    d20_test.addCell("RISP");
								    table.addCell(new PdfPCell(d20_test));
								    insertCell(d20_test, ""  , Element.ALIGN_CENTER,color, 1, bf12);

								    PdfPTable d40_test = new PdfPTable(No40);
//								    d40_test.addCell("ROCF");
//								    d40_test.addCell("RBAF");
//								    d40_test.addCell("RWRS");
//								    d40_test.addCell("RLSS");
//								    d40_test.addCell("RHAZ");
//								    d40_test.addCell("RISP");
								    
								    
								    
								    if(detail.getD40_rocf().equalsIgnoreCase("0") || detail.getD40_rocf().equalsIgnoreCase("null")) {
								    	detail.setD40_rocf("");
								    }
								    if(detail.getD40_rwrs().equalsIgnoreCase("0") || detail.getD40_rwrs().equalsIgnoreCase("null")) {
								    	detail.setD40_rwrs("");
								    }
								    if(detail.getD40_rbaf().equalsIgnoreCase("0") || detail.getD40_rbaf().equalsIgnoreCase("null")) {
								    	detail.setD40_rbaf("");
								    }
								    if(detail.getD40_rlss().equalsIgnoreCase("0") || detail.getD40_rlss().equalsIgnoreCase("null")) {
								    	detail.setD40_rlss("");
								    }
								    if(detail.getD40_rhaz().equalsIgnoreCase("0") || detail.getD40_rhaz().equalsIgnoreCase("null")) {
								    	detail.setD40_rhaz("");
								    }
								    if(detail.getD40_risp().equalsIgnoreCase("0") || detail.getD40_risp().equalsIgnoreCase("null")) {
								    	detail.setD40_risp("");
								    }

								    if(detail.getD40_rwcs().equalsIgnoreCase("0") || detail.getD40_rwcs().equalsIgnoreCase("null")) {
								    	detail.setD40_rwcs("");
								    }
								    if(detail.getD40_recr().equalsIgnoreCase("0") || detail.getD40_recr().equalsIgnoreCase("null")) {
								    	detail.setD40_recr("");
								    }
								    if(detail.getD40_rpcs().equalsIgnoreCase("0") || detail.getD40_rpcs().equalsIgnoreCase("null")) {
								    	detail.setD40_rpcs("");
								    }
								    
//								    d40_test.addCell(""+detail.getD40_rocf()+"");
//								    d40_test.addCell(""+detail.getD40_rwrs()+"");
//								    d40_test.addCell(""+detail.getD40_rbaf()+"");
//								    d40_test.addCell(""+detail.getD40_rlss()+"");
//								    d40_test.addCell(""+detail.getD40_rhaz()+"");
//								    d40_test.addCell(""+detail.getD40_risp()+"");
								    
									if(flagD40_1 == false) {
								    PdfPCell d40myCell = new PdfPCell(new Phrase(""+detail.getD40_rocf()+"", tableFont1));
								    d40_test.addCell(d40myCell);
									}
									if(flagD40_2 == false) {
								    PdfPCell d40myCell1 = new PdfPCell(new Phrase(""+detail.getD40_rbaf()+"", tableFont1));
								    d40_test.addCell(d40myCell1);
									}
									if(flagD40_3 == false) {
								    PdfPCell d40myCell2 = new PdfPCell(new Phrase(""+detail.getD40_rwrs()+"", tableFont1));
								    d40_test.addCell(d40myCell2);
									}
									if(flagD40_4 == false) {
								    PdfPCell d40myCell3 = new PdfPCell(new Phrase(""+detail.getD40_rlss()+"", tableFont1));
								    d40_test.addCell(d40myCell3);
									}
									if(flagD40_5 == false) {
								    PdfPCell d40myCell4 = new PdfPCell(new Phrase(""+detail.getD40_rhaz()+"", tableFont1));
								    d40_test.addCell(d40myCell4);
									}
									if(flagD40_6 == false) {
								    PdfPCell d40myCell5 = new PdfPCell(new Phrase(""+detail.getD40_risp()+"", tableFont1));
								    d40_test.addCell(d40myCell5); 
									}
									if(flagD40_7 == false) {
									    PdfPCell d40myCell6 = new PdfPCell(new Phrase(""+detail.getD40_rwcs()+"", tableFont1));
									    d40_test.addCell(d40myCell6); 
										}

									if(flagD40_8 == false) {
									    PdfPCell d40myCell6 = new PdfPCell(new Phrase(""+detail.getD40_recr()+"", tableFont1));
									    d40_test.addCell(d40myCell6); 
										}
									if(flagD40_9 == false) {
									    PdfPCell d40myCell6 = new PdfPCell(new Phrase(""+detail.getD40_rpcs()+"", tableFont1));
									    d40_test.addCell(d40myCell6); 
										}
								    
								    table.addCell(new PdfPCell(d40_test));
								    insertCell(d40_test, "" , Element.ALIGN_CENTER,color, 1, bf12);

								    PdfPTable R40_test = new PdfPTable(NoR40);
//								    R40_test.addCell("ROCF");
//								    R40_test.addCell("RBAF");
//								    R40_test.addCell("RWRS");
//								    R40_test.addCell("RLSS");
//								    R40_test.addCell("RHAZ");
//								    R40_test.addCell("RISP");
								    
   
								    
								    if(detail.getR40_rocf().equalsIgnoreCase("0") || detail.getR40_rocf().equalsIgnoreCase("null")) {
								    	detail.setR40_rocf("");
								    }
								    if(detail.getR40_rwrs().equalsIgnoreCase("0") || detail.getR40_rwrs().equalsIgnoreCase("null")) {
								    	detail.setR40_rwrs("");
								    }
								    if(detail.getR40_rbaf().equalsIgnoreCase("0") || detail.getR40_rbaf().equalsIgnoreCase("null")) {
								    	detail.setR40_rbaf("");
								    }
								    if(detail.getR40_rlss().equalsIgnoreCase("0") || detail.getR40_rlss().equalsIgnoreCase("null")) {
								    	detail.setR40_rlss("");
								    }
								    if(detail.getR40_rhaz().equalsIgnoreCase("0") || detail.getR40_rhaz().equalsIgnoreCase("null")) {
								    	detail.setR40_rhaz("");
								    }

								    if(detail.getR40_risp().equalsIgnoreCase("0") || detail.getR40_risp().equalsIgnoreCase("null")) {
								    	detail.setR40_risp("");
								    }
								    if(detail.getR40_rwcs().equalsIgnoreCase("0") || detail.getR40_rwcs().equalsIgnoreCase("null")) {
								    	detail.setR40_rwcs("");
								    }
								    if(detail.getR40_rrfr().equalsIgnoreCase("0") || detail.getR40_rrfr().equalsIgnoreCase("null")) {
								    	detail.setR40_rrfr("");
								    }
								    if(detail.getR40_recr().equalsIgnoreCase("0") || detail.getR40_recr().equalsIgnoreCase("null")) {
								    	detail.setR40_recr("");
								    }
								    if(detail.getR40_rpcs().equalsIgnoreCase("0") || detail.getR40_rpcs().equalsIgnoreCase("null")) {
								    	detail.setR40_rpcs("");
								    }
								    
//								    R40_test.addCell(""+detail.getR40_rocf()+"");
//								    R40_test.addCell(""+detail.getR40_rwrs()+"");
//								    R40_test.addCell(""+detail.getR40_rbaf()+"");
//								    R40_test.addCell(""+detail.getR40_rlss()+"");
//								    R40_test.addCell(""+detail.getR40_rhaz()+"");
//								    R40_test.addCell(""+detail.getR40_risp()+"");

									if(flagR40_1 == false) {
								    PdfPCell R40myCell = new PdfPCell(new Phrase(""+detail.getR40_rocf()+"", tableFont1));
								    R40_test.addCell(R40myCell);
									}
									if(flagR40_2 == false) {
								    PdfPCell R40myCell1 = new PdfPCell(new Phrase(""+detail.getR40_rbaf()+"", tableFont1));
								    R40_test.addCell(R40myCell1);
									}
									if(flagR40_3 == false) {
								    PdfPCell R40myCell2 = new PdfPCell(new Phrase(""+detail.getR40_rwrs()+"", tableFont1));
								    R40_test.addCell(R40myCell2);
									}
									if(flagR40_4 == false) {
								    PdfPCell R40myCell3 = new PdfPCell(new Phrase(""+detail.getR40_rlss()+"", tableFont1));
								    R40_test.addCell(R40myCell3);
									}
									if(flagR40_5 == false) {
								    PdfPCell R40myCell4 = new PdfPCell(new Phrase(""+detail.getR40_rlss()+"", tableFont1));
								    R40_test.addCell(R40myCell4);
									}
									if(flagR40_6 == false) {
								    PdfPCell R40myCell5 = new PdfPCell(new Phrase(""+detail.getR40_risp()+"", tableFont1));
								    R40_test.addCell(R40myCell5); 
									}
									if(flagR40_7 == false) {
									    PdfPCell R40myCell6 = new PdfPCell(new Phrase(""+detail.getR40_rpcc()+"", tableFont1));
									    R40_test.addCell(R40myCell6); 
										}

									if(flagR40_8 == false) {
									    PdfPCell R40myCell6 = new PdfPCell(new Phrase(""+detail.getR40_rpti()+"", tableFont1));
									    R40_test.addCell(R40myCell6); 
										}

									if(flagR40_9 == false) {
									    PdfPCell R40myCell6 = new PdfPCell(new Phrase(""+detail.getR40_rwcs()+"", tableFont1));
									    R40_test.addCell(R40myCell6); 
										}

									if(flagR40_10 == false) {
									    PdfPCell R40myCell6 = new PdfPCell(new Phrase(""+detail.getR40_recr()+"", tableFont1));
									    R40_test.addCell(R40myCell6); 
										}
									if(flagR40_11 == false) {
									    PdfPCell R40myCell6 = new PdfPCell(new Phrase(""+detail.getR40_rpcs()+"", tableFont1));
									    R40_test.addCell(R40myCell6); 
										}
									if(flagR40_12 == false) {
									    PdfPCell R40myCell6 = new PdfPCell(new Phrase(""+detail.getR40_rrfr()+"", tableFont1));
									    R40_test.addCell(R40myCell6); 
										}

								    
								 /*   PdfPCell R40myCell = new PdfPCell(new Phrase(""+detail.getR40_rocf()+"", tableFont1));
								    R40_test.addCell(R40myCell);
								    PdfPCell R40myCell1 = new PdfPCell(new Phrase(""+detail.getR40_rwrs()+"", tableFont1));
								    R40_test.addCell(R40myCell1);
								    PdfPCell R40myCell2 = new PdfPCell(new Phrase(""+detail.getR40_rbaf()+"", tableFont1));
								    R40_test.addCell(R40myCell2);
								    PdfPCell R40myCell3 = new PdfPCell(new Phrase(""+detail.getR40_rlss()+"", tableFont1));
								    R40_test.addCell(R40myCell3);
								    PdfPCell R40myCell4 = new PdfPCell(new Phrase(""+detail.getR40_rlss()+"", tableFont1));
								    R40_test.addCell(R40myCell4);
								    PdfPCell R40myCell5 = new PdfPCell(new Phrase(""+detail.getR40_risp()+"", tableFont1));
								    R40_test.addCell(R40myCell5); */

								    table.addCell(new PdfPCell(R40_test));
								    insertCell(R40_test, "" , Element.ALIGN_CENTER,color, 1, bf12);

								    
								   i++;
							   }
							   bean.setSuccess(true);
//								bean.setMessage("No data !");
		}else {
			bean.setSuccess(false);
			bean.setMessage("No data !");
//			throw new Exception("No data in MRG");
		}
							   paragraph.add(table);			
							   Paragraph paragraphNew = new Paragraph();
							   Paragraph paragraphNew1 = new Paragraph();
							   Paragraph paragraphNew2 = new Paragraph();
							   Paragraph paragraphNew3 = new Paragraph();
							   Paragraph paragraphNew4 = new Paragraph();
							   Paragraph paragraphNew5 = new Paragraph();
							   Paragraph paragraphNew6 = new Paragraph();
							   Paragraph paragraphNew7 = new Paragraph();
							   
							   paragraphNew7 = new Paragraph("Terms:");
							   
							   paragraphNew = new Paragraph("\u2022" + " "+ "BAF surcharge as per MGO / VLSFO will be applicable on all direct / through / CYFO /FICY shipments sailing basis monthly advisory.  ");

							   paragraphNew1 = new Paragraph("\u2022" +" "+  "Rates are subject to space availability\r\n" + 
							   		"");
							   paragraphNew2 = new Paragraph("\u2022" +" "+  "Rates quoted are in US Dollars.\r\n" + 
							   		"");
							   paragraphNew3 = new Paragraph("\u2022" +" "+  "Rate Validity: 3 Days from the date of customer's acceptance. If there is no acceptance from customer within 3 days from offer or       bookings are not placed within 5 days of offer, rates may differ.\r\n" + 
							   		"");
							   paragraphNew4 = new Paragraph("\u2022" +" "+  "HAZ Shipments are subject to obtaining VO's approval from POL to POT and POT to POD.\r\n" + 
							   		"");
							   paragraphNew5 = new Paragraph("\u2022" +" "+  "OOG surcharge: 100% on slot kills on Direct Service.\r\n" + 
							   		"");
							   paragraphNew6 = new Paragraph("\u2022" +" "+  "Flexi cargo acceptance is subject to OPS approval on brand and cargo. Rates to be offered at the time of booking for Direct Service\r\n" + 
							   		"");

							    document.add(paragraph);
							    
							    document.add(paragraphNew7);
							    paragraphNew.setFont(tableFont);
							    paragraphNew1.setFont(tableFont);
							    paragraphNew2.setFont(tableFont);
							    paragraphNew3.setFont(tableFont);
							    paragraphNew4.setFont(tableFont);
							    paragraphNew5.setFont(tableFont);
							    paragraphNew6.setFont(tableFont);
							    document.add(paragraphNew);
							    document.add(paragraphNew1);
							    document.add(paragraphNew2);
							    document.add(paragraphNew3);
							    document.add(paragraphNew4);
							    document.add(paragraphNew5);
							    document.add(paragraphNew6);

//		}
							    
		         document.close();
		         writer.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}


	@Override
	public MrgBean SendBulkMail(MrgBean bean,String exportFilesPath, HttpServletRequest request, HttpServletResponse response) {
//		MrgBean bean =new MrgBean();
		MrgResultBean resultbean = new MrgResultBean();
		List<MrgBean> listbean = new ArrayList<>();
		try {
//			Document document = new Document();
			pdfExportBulk(bean,exportFilesPath);
//
//			Document document = new Document();
//		         PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(exportFilesPath+"/Freight_Rates.pdf"));
//		         document.open();
//		         	
////					String logoImage= "https://swifly.sfsline.com/img/sfslogo.png";
////					//System.out.println("logoImage:::::::::::::"+logoImage);
////					Image jpg = Image.getInstance(logoImage);
////					jpg.setAbsolutePosition(30,750);
////					jpg.scaleAbsolute(150, 60);
////					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
////																		// 60);
////					document.add(jpg);
//					
//					document.addAuthor("tg");
//					   document.addCreationDate();
//					   document.addProducer();
//					   document.addCreator("tg");
//					   document.addTitle("Freight Rates");
//					   document.setPageSize(PageSize.A3);
//					   document.setMargins(50, 50, 50, 50);
//					   
//					   //open document
//					   document.open();
////					   for(MrgBean listbean1 :list) {
////						resultbean = exchangerateDAO.getView("MRG0007");
////						bean = resultbean.getMrgBean();
////						listbean = resultbean.getLmrgBean();
//						listbean = exchangerateDAO.getMRG_VIEW_DETAILS(bean);
//						String logoImage = "https://swifly.sfsline.com/img/sfslogo.png";
//						//System.out.println("logoImage:::::::::::::" + logoImage);
//						Image jpg = Image.getInstance(logoImage);
//						jpg.setAbsolutePosition(30f, 1100f);
//						jpg.scaleAbsolute(150f, 40f);
//
//						document.add(jpg);
//						
//						logoImage = "https://swifly.sfsline.com/img/sfslogo.png";
//						jpg = Image.getInstance(logoImage);
//						jpg.setAbsolutePosition(700f, 1100f);
//						jpg.scaleAbsolute(75f, 40f);
//						document.add(jpg);
//					
//					 Font bfBold123 = new Font(FontFamily.HELVETICA, 12,  Font.BOLD, new BaseColor(0, 0, 0)); 
//						Paragraph paragraph = new Paragraph();
//						
//						Paragraph paragraphmain = new Paragraph();
//						Paragraph paragraphmain1 = new Paragraph();
//						Paragraph paragraphmain3 = new Paragraph();
//						paragraphmain3 = new Paragraph("\n",bfBold123);
//						paragraphmain = new Paragraph("Freight Rates \n",bfBold123);
//						paragraphmain1 = new Paragraph("\n",bfBold123);
//						paragraphmain.setAlignment(Element.ALIGN_CENTER);
//						document.add(paragraphmain3);
//						document.add(paragraphmain);
//						document.add(paragraphmain1);
////						
//						
//						
//						PdfPTable table = new PdfPTable(1);
//						table.getDefaultCell().setBorder(0);
//						Font bfBold12 = new Font(FontFamily.HELVETICA, 8,  Font.NORMAL, new BaseColor(0, 0, 0)); 
//						Font bf12 = new Font(FontFamily.HELVETICA, 8); 
//						 
//						   table = new PdfPTable(2);
//						   table.getDefaultCell().setBorder(0);
////						    table.setWidths(new int[]{4, 1});
//						    table.setWidthPercentage(100);
////						    table.addCell("MRG No:"+bean.getmrgNo()+"");
////						    table.addCell("Origin : "+bean.getOrigin()+"");
//////						    table.addCell("" + "");
////						    table.addCell("POL : " +bean.getPol()+"");
////						    
////						    table.addCell("POD : " +bean.getPod()+"");
//////						    table.addCell("" + "");
////						    table.addCell("Destination : "+bean.getDestination1()+"");
////						    table.addCell("Validity : "+bean.getValidTill()+"");
////						    table.addCell("Yard Address: "+bean.getYardAddress()+"");
////						    table.addCell("RAC: "+bean.getQuotation()+"");
////						    table.addCell("Contact No.: " +bean.getSportName()+ "");
//							Font tableFont = FontFactory.getFont("Helvetica", 10, Font.NORMAL);
//
////						    table.addCell(new Paragraph("MRG No", tableFont));
////						    table.addCell(new Paragraph(": " + bean.getmrgNo(), tableFont));
////
////						    table.addCell(new Paragraph("Origin", tableFont));
////						    table.addCell(new Paragraph(": " + bean.getOrigin1(), tableFont));
////
////						    table.addCell(new Paragraph("POL", tableFont));
////						    table.addCell(new Paragraph(": " + bean.getPol(), tableFont));
////
////						    table.addCell(new Paragraph("POD", tableFont));
////						    table.addCell(new Paragraph(": " + bean.getPod(), tableFont));
////							
////
////						    table.addCell(new Paragraph("Destination", tableFont));
////						    table.addCell(new Paragraph(": " + bean.getDestinationName(), tableFont));
////
////						    table.addCell(new Paragraph("Validity", tableFont));
////						    table.addCell(new Paragraph(": " + bean.getValidTill(), tableFont));
//
//							table.addCell("\n");
//							table.addCell("\n");
//							table.addCell("\n");
//						    
//						    
//						    
//						    
//						    
//						    document.add(table);
//
//							   //create a paragraph
//							   paragraph = new Paragraph("");
//
//							   //specify column widths
//							   float[] columnWidths = {1f, 1f, 1f, 1f,1f,5f,5f,5f};
//							   //create PDF table with the given widths
//							   table = new PdfPTable(columnWidths);
//							   // set table width a percentage of the page width
//							   table.setWidthPercentage(100f);
//							 
//							   //insert column headings
//							   insertCell1(table, "Sl No", Element.ALIGN_LEFT, 1, bfBold12);
//							   insertCell1(table, "Origin", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell1(table, "POL", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell1(table, "POD", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell1(table, "Dest", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell1(table, "D20", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell1(table, "D40", Element.ALIGN_CENTER, 1, bfBold12);
//							   insertCell1(table, "R40", Element.ALIGN_CENTER, 1, bfBold12);
//							   table.setHeaderRows(1);
////								  PdfPCell cell = new PdfPCell(new Phrase("S1", (com.itextpdf.text.Font) font));
////
////							 table.addCell(cell);
//							   PdfPTable table2 = new PdfPTable(6);
////							    table2.addCell("Date");
////							    table2.addCell("Place");
////							    table2.addCell("Date");
////							    table2.addCell("Place");
////							    table2.addCell("Date");
////							    table2.addCell("Place");
//							    table.addCell(new PdfPCell(table2));
//							    PdfPTable table21 = new PdfPTable(6);
////							    table21.addCell("Date");
////							    table21.addCell("Place");
////							    table21.addCell("Date");
////							    table21.addCell("Place");
////							    table21.addCell("Date");
////							    table21.addCell("Place");
//							    table.addCell(new PdfPCell(table21));
//							    PdfPTable table211 = new PdfPTable(6);
////							    table211.addCell("Date");
////							    table211.addCell("Place");
////							    table211.addCell("Date");
////							    table211.addCell("Place");
////							    table211.addCell("Date");
////							    table211.addCell("Place");
//							    table.addCell(new PdfPCell(table211));
//							    PdfPTable table2111 = new PdfPTable(6);
////							    table2111.addCell("Date");
////							    table2111.addCell("Place");
////							    table2111.addCell("Date");
////							    table2111.addCell("Place");
////							    table2111.addCell("Date");
////							    table2111.addCell("Place");
//							    table.addCell(new PdfPCell(table2111));
//							    
//							 
//							    PdfPTable table21111 = new PdfPTable(6);
//							    
//							   
////							    table21111.addCell("Date");
////							    table21111.addCell("Place");
////							    table21111.addCell("Date");
////							    table21111.addCell("Place");
////							    table21111.addCell("Date");
////							    table21111.addCell("Place");
//							    table.addCell(new PdfPCell(table21111));
//							    Font tableFont1 = FontFactory.getFont("Helvetica", 6, Font.NORMAL);
//							   
//							    
//							    
//
//							    int No20 = 0;
//
//							    boolean flagD20_1 = true;
//							    boolean flagD20_2 = true;
//							    boolean flagD20_3 = true;
//							    boolean flagD20_4 = true;
//							    boolean flagD20_5 = true;
//							    boolean flagD20_6 = true;
//							    for(MrgBean detail : listbean){
//							    	if(!detail.getD20_rocf().equalsIgnoreCase("0") || detail.getD20_rocf() == "0") {
//							    		flagD20_1 = false;
//							    	}
//							    	if(!detail.getD20_rwrs().equalsIgnoreCase("0") || detail.getD20_rwrs() == "0") {
//							    		flagD20_2 = false;
//							    	}
//							    	if(!detail.getD20_rbaf().equalsIgnoreCase("0") || detail.getD20_rbaf() == "0") {
//							    		flagD20_3 = false;
//							    	}
//							     	if(!detail.getD20_rlss().equalsIgnoreCase("0") || detail.getD20_rlss() == "0") {
//							    		flagD20_4 = false;
//							    	}
//
//							    	if(!detail.getD20_rhaz().equalsIgnoreCase("0") || detail.getD20_rhaz() == "0") {
//							    		flagD20_5 = false;
//							    	}
//							    	if(!detail.getD20_risp().equalsIgnoreCase("0") || detail.getD20_risp() == "0") {
//							    		flagD20_6 = false;
//							    	}
//							    }
////
//							    	
//								if(flagD20_1 == false) {
//									No20++;
//								}	
//								if(flagD20_2 == false) {
//									No20++;	
//								}	
//								if(flagD20_3 == false) {
//									No20++;
//								}	
//								if(flagD20_4 == false) {
//									No20++;
//								}	
//								if(flagD20_5 == false) {
//									No20++;
//								}	
//								if(flagD20_6 == false) {
//									No20++;
//								}
//							    PdfPTable d20 = new PdfPTable(No20);
//						    	if(flagD20_1 == false) {
//
//								    PdfPCell d20_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
//								    d20.addCell(d20_myCell);
//						    	}
////						    	
////
//						    	if(flagD20_2== false) {
//						    		   PdfPCell d20_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
//									    d20.addCell(d20_myCell1);
//						    	}
////						    	
////
//						    	if(flagD20_3 == false) {
//
//								    PdfPCell d20_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
//								    d20.addCell(d20_myCell2);
//						    	}
//						    	if(flagD20_4 == false) {
//
//								    PdfPCell d20_myCell3 = new PdfPCell(new Phrase("LOW SULPHUR SURCHAGE", tableFont1));
//								    d20.addCell(d20_myCell3);
//						    	}
//						    	if(flagD20_5== false) {
//
//								    PdfPCell d20_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
//								    d20.addCell(d20_myCell4);
//						    	}
////
//						    	if(flagD20_6 == false) {
//
//								    PdfPCell d20_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
//								    d20.addCell(d20_myCell5);
//						    	}
//							    
//							    
//							    
//							    /*
//							    PdfPTable d20 = new PdfPTable(6);
//							    PdfPCell myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
//							    d20.addCell(myCell);
//							    d20.addCell("OCEAN FREIGHT");
//
//							    PdfPCell myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
//							    d20.addCell(myCell1);
//							    PdfPCell myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
//							    d20.addCell(myCell2);
//							    PdfPCell myCell3 = new PdfPCell(new Phrase("LOW SULPHUR SURCHAGE", tableFont1));
//							    d20.addCell(myCell3);
//							    PdfPCell myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
//							    d20.addCell(myCell4);
//							    PdfPCell myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
//							    d20.addCell(myCell5);*/
////							    d20.addCell("BUNKER ADJUSTMENT FACTOR");
////							    d20.addCell("WAR RISK SURCHARGES");
////							    d20.addCell("LOW SULPHUR SURCHAGE");
////							    d20.addCell("IMCO / HAZARDOUS SURCHARGE");
////							    d20.addCell("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE");
//							    table.addCell(new PdfPCell(d20));
////							    d40.addCell("ROCF");
////							    d40.addCell("RBAF");
////							    d40.addCell("RWRS");
////							    d40.addCell("RLSS");
////							    d40.addCell("RHAZ");
////							    d40.addCell("RISP");
////							    d40.addCell("OCEAN FREIGHT");
////							    d40.addCell("BUNKER ADJUSTMENT FACTOR");
////							    d40.addCell("WAR RISK SURCHARGES");
////							    d40.addCell("LOW SULPHUR SURCHAGE");
////							    d40.addCell("IMCO / HAZARDOUS SURCHARGE");
////							    d40.addCell("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE");
//							   
//							    int No40 = 0;
//
//							    boolean flagD40_1 = true;
//							    boolean flagD40_2 = true;
//							    boolean flagD40_3 = true;
//							    boolean flagD40_4 = true;
//							    boolean flagD40_5 = true;
//							    boolean flagD40_6 = true;
//							    for(MrgBean detail : listbean){
//							    	if(!detail.getD40_rocf().equalsIgnoreCase("0") || detail.getD40_rocf() == "0") {
//							    		flagD40_1 = false;
//							    	}
//							    	if(!detail.getD40_rwrs().equalsIgnoreCase("0") || detail.getD40_rwrs() == "0") {
//							    		flagD40_2 = false;
//							    	}
//							    	if(!detail.getD40_rbaf().equalsIgnoreCase("0") || detail.getD40_rbaf() == "0") {
//							    		flagD40_3 = false;
//							    	}
//							     	if(!detail.getD40_rlss().equalsIgnoreCase("0") || detail.getD40_rlss() == "0") {
//							    		flagD40_4 = false;
//							    	}
//
//							    	if(!detail.getD40_rhaz().equalsIgnoreCase("0") || detail.getD40_rhaz() == "0") {
//							    		flagD40_5 = false;
//							    	}
//							    	if(!detail.getD40_risp().equalsIgnoreCase("0") || detail.getD40_risp() == "0") {
//							    		flagD40_6 = false;
//							    	}
//							    }
////
//							    	
//								if(flagD40_1 == false) {
//									No40++;
//								}	
//								if(flagD40_2 == false) {
//									No40++;	
//								}	
//								if(flagD40_3 == false) {
//									No40++;
//								}	
//								if(flagD40_4 == false) {
//									No40++;
//								}	
//								if(flagD40_5 == false) {
//									No40++;
//								}	
//								if(flagD40_6 == false) {
//									No40++;
//								}
//							    PdfPTable d40 = new PdfPTable(No40);
//						    	if(flagD40_1 == false) {
//
//								    PdfPCell d40_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
//								    d40.addCell(d40_myCell);
//						    	}
////						    	
////
//						    	if(flagD40_2== false) {
//						    		   PdfPCell d40_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
//									    d40.addCell(d40_myCell1);
//						    	}
////						    	
////
//						    	if(flagD40_3 == false) {
//
//								    PdfPCell d40_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
//								    d40.addCell(d40_myCell2);
//						    	}
//						    	if(flagD40_4 == false) {
//
//								    PdfPCell d40_myCell3 = new PdfPCell(new Phrase("LOW SULPHUR SURCHAGE", tableFont1));
//								    d40.addCell(d40_myCell3);
//						    	}
//						    	if(flagD40_5== false) {
//
//								    PdfPCell d40_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
//								    d40.addCell(d40_myCell4);
//						    	}
////
//						    	if(flagD40_6 == false) {
//
//								    PdfPCell d40_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
//								    d40.addCell(d40_myCell5);
//						    	}
//							    
////							    PdfPCell d40_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
////							    d40.addCell(d40_myCell);
//							    /*d20.addCell("OCEAN FREIGHT");*/
//
////							    PdfPCell d40_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
////							    d40.addCell(d40_myCell1);
////							    PdfPCell d40_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
////							    d40.addCell(d40_myCell2);
//////							    PdfPCell d40_myCell3 = new PdfPCell(new Phrase("LOW SULPHUR SURCHAGE", tableFont1));
//////							    d40.addCell(d40_myCell3);
////							    PdfPCell d40_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
////							    d40.addCell(d40_myCell4);
////							    PdfPCell d40_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
////							    d40.addCell(d40_myCell5);
//							    table.addCell(new PdfPCell(d40));
//							    
//							    
//
//							    int NoR40 = 0;
//
//							    boolean flagR40_1 = true;
//							    boolean flagR40_2 = true;
//							    boolean flagR40_3 = true;
//							    boolean flagR40_4 = true;
//							    boolean flagR40_5 = true;
//							    boolean flagR40_6 = true;
//							    for(MrgBean detail : listbean){
//							    	if(!detail.getR40_rocf().equalsIgnoreCase("0") || detail.getR40_rocf() == "0") {
//							    		flagR40_1 = false;
//							    	}
//							    	if(!detail.getR40_rwrs().equalsIgnoreCase("0") || detail.getR40_rwrs() == "0") {
//							    		flagR40_2 = false;
//							    	}
//							    	if(!detail.getR40_rbaf().equalsIgnoreCase("0") || detail.getR40_rbaf() == "0") {
//							    		flagR40_3 = false;
//							    	}
//							     	if(!detail.getR40_rlss().equalsIgnoreCase("0") || detail.getR40_rlss() == "0") {
//							    		flagR40_4 = false;
//							    	}
//
//							    	if(!detail.getR40_rhaz().equalsIgnoreCase("0") || detail.getR40_rhaz() == "0") {
//							    		flagR40_5 = false;
//							    	}
//							    	if(!detail.getR40_risp().equalsIgnoreCase("0") || detail.getR40_risp() == "0") {
//							    		flagR40_6 = false;
//							    	}
//							    }
////
//							    	
//								if(flagR40_1 == false) {
//									NoR40++;
//								}	
//								if(flagR40_2 == false) {
//									NoR40++;	
//								}	
//								if(flagR40_3 == false) {
//									NoR40++;
//								}	
//								if(flagR40_4 == false) {
//									NoR40++;
//								}	
//								if(flagR40_5 == false) {
//									NoR40++;
//								}	
//								if(flagR40_6 == false) {
//									NoR40++;
//								}
//							    PdfPTable R40 = new PdfPTable(NoR40);
//						    	if(flagR40_1 == false) {
//
//								    PdfPCell R40_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
//								    R40.addCell(R40_myCell);
//						    	}
////						    	
////
//						    	if(flagR40_2== false) {
//						    		   PdfPCell R40_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
//									    R40.addCell(R40_myCell1);
//						    	}
////						    	
////
//						    	if(flagR40_3 == false) {
//
//								    PdfPCell R40_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
//								    R40.addCell(R40_myCell2);
//						    	}
//						    	if(flagR40_4 == false) {
//
//								    PdfPCell R40_myCell3 = new PdfPCell(new Phrase("LOW SULPHUR SURCHAGE", tableFont1));
//								    R40.addCell(R40_myCell3);
//						    	}
//						    	if(flagR40_5== false) {
//
//								    PdfPCell R40_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
//								    R40.addCell(R40_myCell4);
//						    	}
////
//						    	if(flagR40_6 == false) {
//
//								    PdfPCell R40_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
//								    R40.addCell(R40_myCell5);
//						    	}
//							    
//							    
//							    
//							    
//							    
//							    
//							    
////							    PdfPTable R40 = new PdfPTable(6);
////							    R40.addCell("ROCF");
////							    R40.addCell("RBAF");
////							    R40.addCell("RWRS");
////							    R40.addCell("RLSS");
////							    R40.addCell("RPCC");
////							    R40.addCell("PRTI");
////							    R40.addCell("OCEAN FREIGHT");
////							    R40.addCell("BUNKER ADJUSTMENT FACTOR");
////							    R40.addCell("WAR RISK SURCHARGES");
////							    R40.addCell("LOW SULPHUR SURCHAGE");
////							    R40.addCell("IMCO / HAZARDOUS SURCHARGE");
////							    R40.addCell("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE");
////							    PdfPCell R40_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
////							    R40.addCell(R40_myCell);
////							    /*d20.addCell("OCEAN FREIGHT");*/
////
////							    PdfPCell R40_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
////							    R40.addCell(R40_myCell1);
////							    PdfPCell R40_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
////							    R40.addCell(R40_myCell2);
////							    PdfPCell R40_myCell3 = new PdfPCell(new Phrase("LOW SULPHUR SURCHAGE", tableFont1));
////							    R40.addCell(R40_myCell3);
////							    PdfPCell R40_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
////							    R40.addCell(R40_myCell4);
////							    PdfPCell R40_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
////							    R40.addCell(R40_myCell5);
////							    table.addCell(new PdfPCell(d40));
//							    table.addCell(new PdfPCell(R40));
//							    
//							    
//							   double orderTotal, total = 0;
//							    
//							   //just some random data to fill 
//							   //for(int x=1; x<8; x++){
//							   int i = 1;
//							   if(listbean.size() > 0) {
//							   for(MrgBean detail : listbean){
//								   
//								   
//								   String temp ="";	
//								   String vent ="";
//								   String hum ="";
//								   
////								   if(detail.getTemp()!= null && detail.getTemp()!= "" )
////								   {
////									   temp = detail.getTemp();
////								   }
////								   else 
////								   {
////									   temp ="";
////								   }
//								   BaseColor color = BaseColor.BLACK;
////								   if(detail.getConType().equalsIgnoreCase("D20")) {
////									    color =  BaseColor.BLUE;
////								   }
////								   if(detail.getConType().equalsIgnoreCase("D40")) {
////									    color =  BaseColor.GREEN;
////								   }
////								   if(detail.getConType().equalsIgnoreCase("R40")) {
////									    color =  BaseColor.ORANGE;
////								   }
//								   insertCell(table, "" +i+"" , Element.ALIGN_CENTER,color, 1, bf12);
//								   insertCell(table, "" +detail.getOrigin()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//								   insertCell(table, "" +detail.getPol()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//								   insertCell(table, "" +detail.getPod()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//								   insertCell(table, "" +detail.getDestination1()+"" , Element.ALIGN_CENTER,color, 1, bf12);
////								   insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
////								   insertCell(table, "" +detail.getCurrencyName()+"" , Element.ALIGN_CENTER,color, 1, bf12);
////								   insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
////
////								   PdfPTable table22 = new PdfPTable(6);
//////								    table2.addCell("Date");
//////								    table2.addCell("Place");
//////								    table2.addCell("Date");
//////								    table2.addCell("Place");
//////								    table2.addCell("Date");
//////								    table2.addCell("Place");
////								    table.addCell(new PdfPCell(table22));
////								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
////
////								    PdfPTable table212 = new PdfPTable(6);
//////								    table21.addCell("Date");
//////								    table21.addCell("Place");
//////								    table21.addCell("Date");
//////								    table21.addCell("Place");
//////								    table21.addCell("Date");
//////								    table21.addCell("Place");
////								    table.addCell(new PdfPCell(table212));
////								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
////
////								    PdfPTable table2112 = new PdfPTable(6);
//////								    table211.addCell("Date");
//////								    table211.addCell("Place");
//////								    table211.addCell("Date");
//////								    table211.addCell("Place");
//////								    table211.addCell("Date");
//////								    table211.addCell("Place");
////								    table.addCell(new PdfPCell(table2112));
////								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
////
////								    PdfPTable table21112 = new PdfPTable(6);
//////								    table2111.addCell("Date");
//////								    table2111.addCell("Place");
//////								    table2111.addCell("Date");
//////								    table2111.addCell("Place");
//////								    table2111.addCell("Date");
//////								    table2111.addCell("Place");
////								    table.addCell(new PdfPCell(table21112));
////								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
////
////								    PdfPTable table211112 = new PdfPTable(6);
//////								    table21111.addCell("Date");
//////								    table21111.addCell("Place");
//////								    table21111.addCell("Date");
//////								    table21111.addCell("Place");
//////								    table21111.addCell("Date");
//////								    table21111.addCell("Place");
////								    table.addCell(new PdfPCell(table211112));
////								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
////								   Font fontH1 = new Font(Currier, 16, Font.NORMAL);
//								   BaseFont bf = BaseFont.createFont(
//					                        BaseFont.TIMES_ROMAN,
//					                        BaseFont.CP1252,
//					                        BaseFont.EMBEDDED);
//					                Font font = new Font(bf, 12);
//					 
//								    PdfPTable d20_test = new PdfPTable(No20);
//								    
//								    
//								    
//								    if(detail.getD20_rocf().equalsIgnoreCase("0") || detail.getD20_rocf().equalsIgnoreCase("null")) {
//								    	detail.setD20_rocf("");
//								    }
//								    if(detail.getD20_rwrs().equalsIgnoreCase("0") || detail.getD20_rwrs().equalsIgnoreCase("null")) {
//								    	detail.setD20_rwrs("");
//								    }
//								    if(detail.getD20_rbaf().equalsIgnoreCase("0") || detail.getD20_rbaf().equalsIgnoreCase("null")) {
//								    	detail.setD20_rbaf("");
//								    }
//								    if(detail.getD20_rlss().equalsIgnoreCase("0") || detail.getD20_rlss().equalsIgnoreCase("null")) {
//								    	detail.setD20_rlss("");
//								    }
//								    if(detail.getD20_rhaz().equalsIgnoreCase("0") || detail.getD20_rhaz().equalsIgnoreCase("null")) {
//								    	detail.setD20_rhaz("");
//								    }
//
//								    if(detail.getD20_risp().equalsIgnoreCase("0") || detail.getD20_risp().equalsIgnoreCase("null")) {
//								    	detail.setD20_risp("");
//								    }
//								    
//								    
//
//									if(flagD20_1 == false) {
//								    PdfPCell d20myCell = new PdfPCell(new Phrase(""+detail.getD20_rocf()+"", tableFont1));
//								    d20_test.addCell(d20myCell);
//									}
//									if(flagD20_2 == false) {
//								    PdfPCell d20myCell1 = new PdfPCell(new Phrase(""+detail.getD20_rwrs()+"", tableFont1));
//								    d20_test.addCell(d20myCell1);
//									}
//									if(flagD20_3 == false) {
//								    PdfPCell d20myCell2 = new PdfPCell(new Phrase(""+detail.getD20_rbaf()+"", tableFont1));
//								    d20_test.addCell(d20myCell2);
//									}
//									if(flagD20_4 == false) {
//								    PdfPCell d20myCell3 = new PdfPCell(new Phrase(""+detail.getD20_rlss()+"", tableFont1));
//								    d20_test.addCell(d20myCell3);
//									}
//									if(flagD20_5 == false) {
//								    PdfPCell d20myCell4 = new PdfPCell(new Phrase(""+detail.getD20_rhaz()+"", tableFont1));
//								    d20_test.addCell(d20myCell4);
//									}
//									if(flagD20_6 == false) {
//								    PdfPCell d20myCell5 = new PdfPCell(new Phrase(""+detail.getD20_risp()+"", tableFont1));
//								    d20_test.addCell(d20myCell5); 
//									}
//
//								    
////								    PdfPTable d20_test = new PdfPTable(6);
//								  /*  PdfPCell d20myCell = new PdfPCell(new Phrase(""+detail.getD20_rocf()+"", tableFont1));
//								    d20_test.addCell(d20myCell);
//								    d20.addCell("OCEAN FREIGHT");
//
//								    PdfPCell d20myCell1 = new PdfPCell(new Phrase(""+detail.getD20_rwrs()+"", tableFont1));
//								    d20_test.addCell(d20myCell1);
//								    PdfPCell d20myCell2 = new PdfPCell(new Phrase(""+detail.getD20_rbaf()+"", tableFont1));
//								    d20_test.addCell(d20myCell2);
//								    PdfPCell d20myCell3 = new PdfPCell(new Phrase(""+detail.getD20_rlss()+"", tableFont1));
//								    d20_test.addCell(d20myCell3);
//								    PdfPCell d20myCell4 = new PdfPCell(new Phrase(""+detail.getD20_rlss()+"", tableFont1));
//								    d20_test.addCell(d20myCell4);
//								    PdfPCell d20myCell5 = new PdfPCell(new Phrase(""+detail.getD20_risp()+"", tableFont1));
//								    d20_test.addCell(d20myCell5); */
////								    d20_test.addCell(""+detail.getD20_rocf()+"");
////								    d20_test.addCell(""+detail.getD20_rwrs()+"");
////								    d20_test.addCell(""+detail.getD20_rbaf()+"");
////								    d20_test.addCell(""+detail.getD20_rlss()+"");
////								    d20_test.addCell(""+detail.getD20_rhaz()+"");
////								    d20_test.addCell(""+detail.getD20_risp()+"");
//
//								    
////								    d20_test.addCell("RBAF");
////								    d20_test.addCell("RWRS");
////								    d20_test.addCell("RLSS");
////								    d20_test.addCell("RHAZ");
////								    d20_test.addCell("RISP");
//								    table.addCell(new PdfPCell(d20_test));
//								    insertCell(d20_test, ""  , Element.ALIGN_CENTER,color, 1, bf12);
//
//								    PdfPTable d40_test = new PdfPTable(No40);
////								    d40_test.addCell("ROCF");
////								    d40_test.addCell("RBAF");
////								    d40_test.addCell("RWRS");
////								    d40_test.addCell("RLSS");
////								    d40_test.addCell("RHAZ");
////								    d40_test.addCell("RISP");
//								    
//								    
//								    
//								    if(detail.getD40_rocf().equalsIgnoreCase("0") || detail.getD40_rocf().equalsIgnoreCase("null")) {
//								    	detail.setD40_rocf("");
//								    }
//								    if(detail.getD40_rwrs().equalsIgnoreCase("0") || detail.getD40_rwrs().equalsIgnoreCase("null")) {
//								    	detail.setD40_rwrs("");
//								    }
//								    if(detail.getD40_rbaf().equalsIgnoreCase("0") || detail.getD40_rbaf().equalsIgnoreCase("null")) {
//								    	detail.setD40_rbaf("");
//								    }
//								    if(detail.getD40_rlss().equalsIgnoreCase("0") || detail.getD40_rlss().equalsIgnoreCase("null")) {
//								    	detail.setD40_rlss("");
//								    }
//								    if(detail.getD40_rhaz().equalsIgnoreCase("0") || detail.getD40_rhaz().equalsIgnoreCase("null")) {
//								    	detail.setD40_rhaz("");
//								    }
//								    if(detail.getD40_risp().equalsIgnoreCase("0") || detail.getD40_risp().equalsIgnoreCase("null")) {
//								    	detail.setD40_risp("");
//								    }
//								    
////								    d40_test.addCell(""+detail.getD40_rocf()+"");
////								    d40_test.addCell(""+detail.getD40_rwrs()+"");
////								    d40_test.addCell(""+detail.getD40_rbaf()+"");
////								    d40_test.addCell(""+detail.getD40_rlss()+"");
////								    d40_test.addCell(""+detail.getD40_rhaz()+"");
////								    d40_test.addCell(""+detail.getD40_risp()+"");
//								    
//									if(flagD40_1 == false) {
//								    PdfPCell d40myCell = new PdfPCell(new Phrase(""+detail.getD40_rocf()+"", tableFont1));
//								    d40_test.addCell(d40myCell);
//									}
//									if(flagD40_2 == false) {
//								    PdfPCell d40myCell1 = new PdfPCell(new Phrase(""+detail.getD40_rwrs()+"", tableFont1));
//								    d40_test.addCell(d40myCell1);
//									}
//									if(flagD40_3 == false) {
//								    PdfPCell d40myCell2 = new PdfPCell(new Phrase(""+detail.getD40_rbaf()+"", tableFont1));
//								    d40_test.addCell(d40myCell2);
//									}
//									if(flagD40_4 == false) {
//								    PdfPCell d40myCell3 = new PdfPCell(new Phrase(""+detail.getD40_rlss()+"", tableFont1));
//								    d40_test.addCell(d40myCell3);
//									}
//									if(flagD40_5 == false) {
//								    PdfPCell d40myCell4 = new PdfPCell(new Phrase(""+detail.getD40_rhaz()+"", tableFont1));
//								    d40_test.addCell(d40myCell4);
//									}
//									if(flagD40_6 == false) {
//								    PdfPCell d40myCell5 = new PdfPCell(new Phrase(""+detail.getD40_risp()+"", tableFont1));
//								    d40_test.addCell(d40myCell5); 
//									}
//
//								    
//								    table.addCell(new PdfPCell(d40_test));
//								    insertCell(d40_test, "" , Element.ALIGN_CENTER,color, 1, bf12);
//
//								    PdfPTable R40_test = new PdfPTable(NoR40);
////								    R40_test.addCell("ROCF");
////								    R40_test.addCell("RBAF");
////								    R40_test.addCell("RWRS");
////								    R40_test.addCell("RLSS");
////								    R40_test.addCell("RHAZ");
////								    R40_test.addCell("RISP");
//								    
//   
//								    
//								    if(detail.getR40_rocf().equalsIgnoreCase("0") || detail.getR40_rocf().equalsIgnoreCase("null")) {
//								    	detail.setR40_rocf("");
//								    }
//								    if(detail.getR40_rwrs().equalsIgnoreCase("0") || detail.getR40_rwrs().equalsIgnoreCase("null")) {
//								    	detail.setR40_rwrs("");
//								    }
//								    if(detail.getR40_rbaf().equalsIgnoreCase("0") || detail.getR40_rbaf().equalsIgnoreCase("null")) {
//								    	detail.setR40_rbaf("");
//								    }
//								    if(detail.getR40_rlss().equalsIgnoreCase("0") || detail.getR40_rlss().equalsIgnoreCase("null")) {
//								    	detail.setR40_rlss("");
//								    }
//								    if(detail.getR40_rhaz().equalsIgnoreCase("0") || detail.getR40_rhaz().equalsIgnoreCase("null")) {
//								    	detail.setR40_rhaz("");
//								    }
//
//								    if(detail.getR40_risp().equalsIgnoreCase("0") || detail.getR40_risp().equalsIgnoreCase("null")) {
//								    	detail.setR40_risp("");
//								    }
////								    R40_test.addCell(""+detail.getR40_rocf()+"");
////								    R40_test.addCell(""+detail.getR40_rwrs()+"");
////								    R40_test.addCell(""+detail.getR40_rbaf()+"");
////								    R40_test.addCell(""+detail.getR40_rlss()+"");
////								    R40_test.addCell(""+detail.getR40_rhaz()+"");
////								    R40_test.addCell(""+detail.getR40_risp()+"");
//
//									if(flagR40_1 == false) {
//								    PdfPCell R40myCell = new PdfPCell(new Phrase(""+detail.getR40_rocf()+"", tableFont1));
//								    R40_test.addCell(R40myCell);
//									}
//									if(flagR40_2 == false) {
//								    PdfPCell R40myCell1 = new PdfPCell(new Phrase(""+detail.getR40_rwrs()+"", tableFont1));
//								    R40_test.addCell(R40myCell1);
//									}
//									if(flagR40_3 == false) {
//								    PdfPCell R40myCell2 = new PdfPCell(new Phrase(""+detail.getR40_rbaf()+"", tableFont1));
//								    R40_test.addCell(R40myCell2);
//									}
//									if(flagR40_4 == false) {
//								    PdfPCell R40myCell3 = new PdfPCell(new Phrase(""+detail.getR40_rlss()+"", tableFont1));
//								    R40_test.addCell(R40myCell3);
//									}
//									if(flagR40_5 == false) {
//								    PdfPCell R40myCell4 = new PdfPCell(new Phrase(""+detail.getR40_rlss()+"", tableFont1));
//								    R40_test.addCell(R40myCell4);
//									}
//									if(flagR40_6 == false) {
//								    PdfPCell R40myCell5 = new PdfPCell(new Phrase(""+detail.getR40_risp()+"", tableFont1));
//								    R40_test.addCell(R40myCell5); 
//									}
//
//								    
//								 /*   PdfPCell R40myCell = new PdfPCell(new Phrase(""+detail.getR40_rocf()+"", tableFont1));
//								    R40_test.addCell(R40myCell);
//								    PdfPCell R40myCell1 = new PdfPCell(new Phrase(""+detail.getR40_rwrs()+"", tableFont1));
//								    R40_test.addCell(R40myCell1);
//								    PdfPCell R40myCell2 = new PdfPCell(new Phrase(""+detail.getR40_rbaf()+"", tableFont1));
//								    R40_test.addCell(R40myCell2);
//								    PdfPCell R40myCell3 = new PdfPCell(new Phrase(""+detail.getR40_rlss()+"", tableFont1));
//								    R40_test.addCell(R40myCell3);
//								    PdfPCell R40myCell4 = new PdfPCell(new Phrase(""+detail.getR40_rlss()+"", tableFont1));
//								    R40_test.addCell(R40myCell4);
//								    PdfPCell R40myCell5 = new PdfPCell(new Phrase(""+detail.getR40_risp()+"", tableFont1));
//								    R40_test.addCell(R40myCell5); */
//
//								    table.addCell(new PdfPCell(R40_test));
//								    insertCell(R40_test, "" , Element.ALIGN_CENTER,color, 1, bf12);
//
//								    
//								   i++;
//							   }
//							   bean.setSuccess(true);
////								bean.setMessage("No data !");
//		}else {
//			bean.setSuccess(false);
//			bean.setMessage("No data !");
////			throw new Exception("No data in MRG");
//		}
//							   paragraph.add(table);			
//							   Paragraph paragraphNew = new Paragraph();
//							   Paragraph paragraphNew1 = new Paragraph();
//							   Paragraph paragraphNew2 = new Paragraph();
//							   Paragraph paragraphNew3 = new Paragraph();
//							   Paragraph paragraphNew4 = new Paragraph();
//							   Paragraph paragraphNew5 = new Paragraph();
//							   Paragraph paragraphNew6 = new Paragraph();
//							   Paragraph paragraphNew7 = new Paragraph();
//
//							   paragraphNew7 = new Paragraph("Terms:");
//							   paragraphNew = new Paragraph("\u2022" + " "+ "BAF surcharge as per MGO / VLSFO will be applicable on all direct / through / CYFO /FICY shipments sailing basis monthly advisory. swifly ");
//
//							   paragraphNew1 = new Paragraph("\u2022" +" "+  "Rates are subject to space availability\r\n" + 
//							   		"");
//							   paragraphNew2 = new Paragraph("\u2022" +" "+  "Rates quoted are in USD\r\n" + 
//							   		"");
//							   paragraphNew3 = new Paragraph("\u2022" +" "+  "Rate Validity : 3 Days from the date of customer's acceptance. If there is no acceptance from customer within 3 days from offfer or bookings placed witin 15 days of offer, rates may differ.\r\n" + 
//							   		"");
//							   paragraphNew4 = new Paragraph("\u2022" +" "+  "HAZ Shipments are subject to obtaining VO's approval from POL to POT and POT to POD\r\n" + 
//							   		"");
//							   paragraphNew5 = new Paragraph("\u2022" +" "+  "OOG surcharge : 100% on slot kills - Direct Service\r\n" + 
//							   		"");
//							   paragraphNew6 = new Paragraph("\u2022" +" "+  "Flexi Subject to OPS approval on brand and cargo. Rates to be offered at the time of booking - Direct Service\r\n" + 
//							   		"");
//
//							    document.add(paragraph);
//							    
//							    document.add(paragraphNew7);
//							    paragraphNew.setFont(tableFont);
//							    paragraphNew1.setFont(tableFont);
//							    paragraphNew2.setFont(tableFont);
//							    paragraphNew3.setFont(tableFont);
//							    paragraphNew4.setFont(tableFont);
//							    paragraphNew5.setFont(tableFont);
//							    paragraphNew6.setFont(tableFont);
//							    document.add(paragraphNew);
//							    document.add(paragraphNew1);
//							    document.add(paragraphNew2);
//							    document.add(paragraphNew3);
//							    document.add(paragraphNew4);
//							    document.add(paragraphNew5);
//							    document.add(paragraphNew6);
//
////		}
//							    
//		         document.close();
//		         writer.close();
//		
//		         
//		String	url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/#/swifly/" + ConfigurationProps.exportFilesPath+"/Freight Rates.pdf";
		String	url = ConfigurationProps.exportFilesPath+"/Freight Rates.pdf";

					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//					String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/#/swifly/transaction/approvals/agentCorrecion/approveclaim/" + agentCorrectionBean.getAgentCorrectionId();
//			        String link = "<a href='"+ConfigurationProps.exportFilesPath+"/Freight Rates.pdf' download = 'Freight Rates.pdf'>ACTIVAR CUENTA</a>";
					String logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";
					StringBuffer st = new StringBuffer();
					StringBuffer sb = new StringBuffer();
					st.append("<html><body>");
					st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='left' ><FONT face=Verdana size=2 color='BLACK'><b>"
							+ "Dear Sir/Madam</b></FONT></td></tr><br> "
							+ "\r\n" + 
							"</b></FONT></td></tr><br>"
							+ "<tr><td> Greetings from Swift Flow Shipping Services LLC.\r\n" + 
							"</b></FONT></td></tr><br>"
							+ "<tr><td> Thank you for the interest shown in working with us.\r\n" + 
							"</b></FONT></td></tr><br>"
							+ "<tr><td> Following our interaction, as requested by you, we at swifly are happy to forward our rate tariff for the port-pairs and the Container Sizes and Types that you have evinced interest in.\r\n" + 
							"\r\n" + 
							"\r\n" + 
							"</b></FONT></td></tr><br>"
							+ "<tr><td> Please see the rates below - "
							+ "<a  href='"+ConfigurationProps.exportFilesPath+"/Freight Rates.pdf'> <span style = 'color:red;'> <b>Freight Rates.pdf</b></span> </a>"
							+ "" + 
							"</b></FONT></td></tr><br>"
							
							+ "<tr><td> We look forward to the pleasure of assisting you in your shipping requirements.  If there is any additional information that you require, please feel free to contact us.\r\n" + 
							"\r\n" + 
							"\r\n" + 
							"</b></FONT></td></tr><br>"
							+ "<tr><td> <i>Please note that this is a system-generated e-mail from a <b>'no-reply'</b> e-mail ID.</i>  </td></tr><br>"
							+ "<tr><td> <i>For any further  assistance, please get in touch with your contact person in our local office.  <i> </td></tr><br>"

						/*	+ "<tr><td> Thank you for the interest shown in working with us.\r\n" + 
							"</b></FONT></td></tr><br>"*/
							/*+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
//							+ "MRG No-" +bean.getmrgNo()+ "</b></FONT></td></tr></TABLE><br> ");*/
					+ "</td></tr></TABLE><br> ");

//					Please find attached the Rate details from swifly.

							sb.append("<html><body>");


							
						
//							TERMS:
							   st.append("<b> TERMS:</b>");
		         st.append(" <li> BAF surcharge as per MGO / VLSFO will be applicable on all direct / through / CYFO /FICY shipments sailing basis monthly advisory. swifly</li></body></html>");
					st.append(" <li>Rates are subject to space availability</li></body></html>");
					st.append(" <li> Rates quoted are in USD</li></body></html>");
					st.append(" <li> Rate Validity : 3 Days from the date of customer's acceptance. If there is no acceptance from customer within 3 days from offfer or bookings placed witin 15 days of offer, rates may differ.</li></body></html>");
					st.append(" <li> HAZ Shipments are subject to obtaining VO's approval from POL to POT and POT to POD</li></body></html>");
					st.append(" <li>OOG surcharge : 100% on slot kills - Direct Service</li></body></html>");
					st.append(" <li>Flexi Subject to OPS approval on brand and cargo. Rates to be offered at the time of booking - Direct Service</li></body></html>");

					st.append("<br><br><b> <br><b> With Best Regards, <br>\r\n" + 
							" Team swifly </b><br><img style='width:86px;height:33px;' src=" + logoImage + "></body></html>");
					st.append("<html><body>");

					
			         Email email1 = new Email();
		         DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");  
		         LocalDateTime now = LocalDateTime.now();  
		         //System.out.println(dtf.format(now));  
		         email1.setSubject("Freight Rates - " + now);
		     	String assignedEamilId = userDetails.getEmail();
//				String assignedEamilId = "rohiniit.c@gmail.com";

				String toIds = assignedEamilId;
				String ccIds = "sgopes@gmail.com";

				String bccIds = "rohiniit.c@gmail.com";
//				String bccmail = userDetails.getEmail();
			//	String toIds = "mayuri@athena-logistics.com,system@athena-logistics.com,prasad@athena-logistics.com,sachin@athena-logistics.com,"+assignedEamilId;
				String[] bcc =   separtormailIds(bccIds);
				String[] to = separtormailIds(toIds);
				String[] cc = separtormailIds(ccIds);
				email1.setFromEmailAddress("appsupport@marsaocean.com");
				email1.setCcEmailAddress(cc);
				email1.setToEmailAddress(to);
				email1.setBccEmailAddress(bcc);
				email1.setBodyHtml(st.toString());
				//MailUtility.sendMail(email1,ConfigurationProps.exportFilesPath+"/Freight Rates.pdf");
				
				String result =MailUtility.multiSmtpTDR(email1, ConfigurationProps.exportFilesPath+"/Freight Rates.pdf");
				 if(result.equalsIgnoreCase("")) {

						 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "MRG",userDetails.getUserId(),"Success",String.join(",", email1.getFromEmailAddress()),String.join(",",email1.getToEmailAddress()),String.join(",",email1.getCcEmailAddress()),String.join(",",email1.getBccEmailAddress()),email1.getSubject(),email1.getBodyHtml(),"");

				 }else {
					 
					 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "MRG", userDetails.getUserId(),"Failed",String.join(",", email1.getFromEmailAddress()),String.join(",",email1.getToEmailAddress()),String.join(",",email1.getCcEmailAddress()),String.join(",",email1.getBccEmailAddress()),email1.getSubject(),email1.getBodyHtml(),result);
				 }
//				MrgBean.setMessage("Mail Sent successfully to " +to+","+bcc );

				bean.setSuccess(true);
				bean.setMessage("Mail Sent successfully to " +toIds+"" );
		         
		}catch(Exception e) {
			e.printStackTrace();

			bean.setMessage("Mail Sent Faild !");
			bean.setSuccess(false);
		}
		return bean;
	}
	public static String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}

	@Override
	public List<MrgBean> getMRG_VIEW_DETAILS(MrgBean MrgBean) {
		// TODO Auto-generated method stub
		return exchangerateDAO.getMRG_VIEW_DETAILS(MrgBean);
	}

	@Override
	public MrgResultBean uploadInsert(MrgBean bean) throws Exception {
		// TODO Auto-generated method stub
		return exchangerateDAO.uploadInsert(bean);
	}

	@Override
	public  List<MrgBean> getmrgLog() {
		// TODO Auto-generated method stub
		return exchangerateDAO.getmrgLog();
	}

	@Override
	public boolean excellExport(List<MrgBean> rsbean, String exportFilesPath) {
		// TODO Auto-generated method stub

		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			HSSFFont font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLACK.index);
			// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			
			HSSFCellStyle my_styled20 = workbook.createCellStyle();
			my_styled20.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_styled20.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_styled20.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_styled20.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_styled20.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styled20.setAlignment(my_styled20.ALIGN_CENTER);
			my_styled20.setFillForegroundColor(HSSFColor.MAROON.index);
			my_styled20.setFillPattern(my_styled20.SOLID_FOREGROUND);
			HSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.WHITE.index);
			// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 12);
			my_styled20.setFont(font1);

			HSSFCellStyle my_styled40 = workbook.createCellStyle();
			my_styled40.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_styled40.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_styled40.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_styled40.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_styled40.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styled40.setAlignment(my_styled40.ALIGN_CENTER);
			my_styled40.setFillForegroundColor(HSSFColor.GREEN.index);
			my_styled40.setFillPattern(my_styled40.SOLID_FOREGROUND);
			HSSFFont fontd40 = workbook.createFont();
			fontd40.setFontHeight((short) 200);
			fontd40.setFontName("Arial");
			fontd40.setColor(HSSFColor.WHITE.index);
			// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 12);
			my_styled40.setFont(fontd40);

			HSSFCellStyle my_styleR40 = workbook.createCellStyle();
			my_styleR40.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_styleR40.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_styleR40.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_styleR40.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_styleR40.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleR40.setAlignment(my_styleR40.ALIGN_CENTER);
			my_styleR40.setFillForegroundColor(HSSFColor.GREY_50_PERCENT.index);
			my_styleR40.setFillPattern(my_styleR40.SOLID_FOREGROUND);
			HSSFFont font11 = workbook.createFont();
			font11.setFontHeight((short) 200);
			font11.setFontName("Arial");
			font11.setColor(HSSFColor.WHITE.index);
			// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font11.setFontHeightInPoints((short) 12);
			my_styleR40.setFont(font11);
			
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			HSSFFont font111 = workbook.createFont();
			font111.setFontHeight((short) 200);
			font111.setFontName("Arial");
			font111.setColor(HSSFColor.BLACK.index);
//			font111.setBoldweight(font111.BOLDWEIGHT_BOLD);
			font111.setFontHeightInPoints((short) 10);
			my_style1.setFont(font111);
			
			

			HSSFCellStyle my_style_header = workbook.createCellStyle();
			my_style_header.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style_header.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style_header.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style_header.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style_header.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style_header.setAlignment(my_style.ALIGN_CENTER);
			my_style_header.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style_header.setFillPattern(my_style.SOLID_FOREGROUND);
			HSSFFont font_header= workbook.createFont();
			font_header.setFontHeight((short) 200);
			font_header.setFontName("Arial");
			font_header.setColor(HSSFColor.BLACK.index);
			font_header.setBoldweight(font111.BOLDWEIGHT_BOLD);
			font_header.setFontHeightInPoints((short) 10);
			my_style_header.setFont(font_header);
			
			
			
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			// Create a blank sheet
			HSSFSheet excelSheet1 = workbook.createSheet("Minimum Rate Guidelines");
			HSSFSheet excelSheet = workbook.createSheet("Freight Rates");
			//
			
			// set main header
			setExcelMainHeader(excelSheet, my_style,my_styled20,my_styled40,my_styleR40);
			setExcelMainHeader1(excelSheet1, my_style,my_styled20,my_styled40,my_styleR40);
		

//			InputStream inputStream = new FileInputStream(ConfigurationProps.exportFilesPath + "/sfslogo.png");
			// "/webapp/img/sfslogo.png");
//			String imgPath = "https://swifly.sfsline.com/img/sfslogo.png";
//			String logoImage= "http://213.42.28.69:8082/img/sfslogo.png";
//			String imgPath ="/src/main/webapp/img/sfslogo.png";
//			InputStream inputStream = new FileInputStream(imgPath);
			// Get the contents of an InputStream as a byte[].
//			byte[] bytes = IOUtils.toByteArray(inputStream);
			// Adds a picture to the workbook
//			int pictureIdx = workbook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
			// close the input stream
//			inputStream.close();
			// Returns an object that handles instantiating concrete classes
			CreationHelper helper = workbook.getCreationHelper();
			// Creates the top-level drawing patriarch.
			HSSFPatriarch drawing = excelSheet1.createDrawingPatriarch();

			// Create an anchor that is attached to the worksheet
			ClientAnchor anchor = helper.createClientAnchor();

			// create an anchor with upper left cell _and_ bottom right cell
			anchor.setCol1(0); // Column B
			anchor.setRow1(0); // Row 3
			anchor.setCol2(3); // Column C
			anchor.setRow2(4); // Row 4

			// Creates a picture
//			Picture pict = drawing.createPicture(anchor, pictureIdx);

			// Reset the image to the original size
			// pict.resize(); //don't do that. Let the anchor resize the image!

			// Create the Cell B3
			Cell cell = excelSheet1.createRow(2).createCell(0);

			Date date = new Date();
			String todayDate = date.toString();
			//System.out.println("date :" + todayDate);
			Cell cell1 = excelSheet1.createRow(2).createCell(3);
//			cell1.setCellValue("Exported Date :" + todayDate);
			
			
			// set header
			setExcelHeader(excelSheet, my_style1);
			setExcelHeader1(excelSheet1, my_style_header);

			// set Data
			setExcelRows(excelSheet, rsbean, my_style1, my_style2, my_style3);
			setExcelRows1(excelSheet1, rsbean, my_style1, my_style2, my_style3);

			// image insert

		 

			// export excell
			String filename = writeExcel(workbook, exportFilesPath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return true;

	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style, HSSFCellStyle my_styled20, HSSFCellStyle my_styled40, HSSFCellStyle my_styleR40) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 33));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("FREIGHT RATES");
		cell.setCellStyle(my_style);
		

		 row = excelSheet.createRow((short) 3);
		excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 5, 13));
		Cell cell1 = row.createCell((short) 5);
		cell1.setCellValue("D20");
		cell1.setCellStyle(my_styled20);

//		row = excelSheet.createRow((short) 3);
		excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 14, 22));
		Cell cell11 = row.createCell((short) 14);
		cell11.setCellValue("D40H");
		cell11.setCellStyle(my_styled40);
//		
//		Row row111 = excelSheet.createRow((short) 3);
		excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 23, 33));
		Cell cell111 = row.createCell((short) 23);
		cell111.setCellValue("R40H");
		cell111.setCellStyle(my_styleR40);
	
	}

	public void setExcelMainHeader1(HSSFSheet excelSheet, HSSFCellStyle my_style, HSSFCellStyle my_styled20, HSSFCellStyle my_styled40, HSSFCellStyle my_styleR40) {
//		Row row = excelSheet.createRow((short) 5);
//		excelSheet.addMergedRegion(new CellRangeAddress(4, 5, 0, 4));
//		Cell cell = row.createCell((short) 0);
//		cell.setCellValue("Minimum Rate Guidelines");
//		cell.setCellStyle(my_style);	
		Row row = excelSheet.createRow((short) 4);
		excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 0, 5));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Minimum Rate Guidelines");
		cell.setCellStyle(my_style);
		
	}
	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {

		try {

			Row row = excelSheet.createRow((short) 4);
			row.setHeight((short) 350);
			

//			excelSheet.addMergedRegion(new CellRangeAddress(0, 3, 3, 4));
	        Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Origin");
			
//			excelSheet.addMergedRegion(CellRangeAddress.valueOf("B4:B5"));
			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");

			Cell cell8 = row.createCell(2);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("POD");
//			excelSheet.addMergedRegion(CellRangeAddress.valueOf("C4:C5"));

			Cell cell9 = row.createCell(3);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Destination");
//			excelSheet.addMergedRegion(CellRangeAddress.valueOf("D4:D5"));

			Cell cell2 = row.createCell(4);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Validity");
//			excelSheet.addMergedRegion(CellRangeAddress.valueOf("E4:E5"));

			Cell cell3 = row.createCell(5);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("ROCF");
			Cell cell4 = row.createCell(6);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("RBAF");
			Cell cell5 = row.createCell(7);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("RWRS");
			Cell cell6 = row.createCell(8);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("RLSS");
			Cell cell7 = row.createCell(9);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("RHAZ");
			Cell cell13 = row.createCell(10);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("RISP");
			Cell cell134 = row.createCell(11);
			cell134.setCellStyle(my_style1);
			cell134.setCellValue("RWSC");
			Cell cell113 = row.createCell(12);
			cell113.setCellStyle(my_style1);
			cell113.setCellValue("RECR");
			Cell cell1111114 = row.createCell(13);
			cell1111114.setCellStyle(my_style1);
			cell1111114.setCellValue("RPCS");
			

			Cell cell14 = row.createCell(14);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("ROCF");
			Cell cell15 = row.createCell(15);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("RBAF");
			Cell cell16 = row.createCell(16);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("RWRS");
			Cell cell17 = row.createCell(17);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("RLSS");
			Cell cell18 = row.createCell(18);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("RHAZ");
			Cell cell19 = row.createCell(19);
			cell19.setCellStyle(my_style1);
			cell19.setCellValue("RISP");
//			Cell cell199 = row.createCell(18);
//			cell199.setCellStyle(my_style1);
//			cell199.setCellValue("RRFR");

			Cell cell20 = row.createCell(20);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("RWSC");

			Cell cell1121 = row.createCell(21);
			cell1121.setCellStyle(my_style1);
			cell1121.setCellValue("RECR");
			Cell cell122 = row.createCell(22);
			cell122.setCellStyle(my_style1);
			cell122.setCellValue("RPCS");
			
			
			Cell cell21 = row.createCell(23);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("ROCF");
			Cell cell22 = row.createCell(24);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("RBAF");
			Cell cell23 = row.createCell(25);
			cell23.setCellStyle(my_style1);
			cell23.setCellValue("RWRS");
			Cell cell24 = row.createCell(26);
			cell24.setCellStyle(my_style1);
			cell24.setCellValue("RLSS");
			Cell cell25 = row.createCell(27);
			cell25.setCellStyle(my_style1);
			cell25.setCellValue("RRFR");
			Cell cell26 = row.createCell(28);
			cell26.setCellStyle(my_style1);
			cell26.setCellValue("RISP");
			Cell cell27 = row.createCell(29);
			cell27.setCellStyle(my_style1);
			cell27.setCellValue("RPCC");

			Cell cell277 = row.createCell(30);
			cell277.setCellStyle(my_style1);
			cell277.setCellValue("RPTI");
			Cell cell28 = row.createCell(31);
			cell28.setCellStyle(my_style1);
			cell28.setCellValue("RWSC");

			Cell cell1132 = row.createCell(32);
			cell1132.setCellStyle(my_style1);
			cell1132.setCellValue("RECR");
			Cell cell1133 = row.createCell(33);
			cell1133.setCellStyle(my_style1);
			cell1133.setCellValue("RPCS");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void setExcelHeader1(HSSFSheet excelSheet1, HSSFCellStyle my_style1) {

		try {

			Row row = excelSheet1.createRow((short) 5);
			row.setHeight((short) 350);

//			excelSheet.addMergedRegion(new CellRangeAddress(0, 3, 3, 4));
	        Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Load Port");
			
//			excelSheet.addMergedRegion(CellRangeAddress.valueOf("B4:B5"));
			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Dsicharge Ports");

			Cell cell8 = row.createCell(2);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("D20");
//			excelSheet.addMergedRegion(CellRangeAddress.valueOf("C4:C5"));

			Cell cell9 = row.createCell(3);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("D40H");
//			excelSheet.addMergedRegion(CellRangeAddress.valueOf("D4:D5"));

			Cell cell2 = row.createCell(4);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("R40H");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void setExcelRows(HSSFSheet excelSheet, List<MrgBean> beanList,
			HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int record = 5, sno = 1;
		String code = "null";
		String vessel = "null";
		int i = 2;
		int j = 2;
		int k = 3;
		int oldcount = 5;
		try {

			int serial = 1;
			for (MrgBean Bean : beanList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style1);
				cell0.setCellValue(Bean.getOrigin());

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue(Bean.getPol());
				
				Cell cell8 = row.createCell(2);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue(Bean.getPod());
				
				Cell cell9 = row.createCell(3);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue(Bean.getDestination1());

				Cell cell2 = row.createCell(4);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue(Bean.getValid_till());
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(Double.parseDouble(Bean.getD20_rocf()));
				
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(Double.parseDouble(Bean.getD20_rbaf()));
				
				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(Double.parseDouble(Bean.getD20_rwrs()));
				
				Cell cell13 = row.createCell(8);
				cell13.setCellStyle(my_style2);
				cell13.setCellValue(Double.parseDouble(Bean.getD20_rlss()));
				
				Cell cell14 = row.createCell(9);
				cell14.setCellStyle(my_style2);
				cell14.setCellValue(Double.parseDouble(Bean.getD20_rhaz()));
				
				Cell cell15 = row.createCell(10);
				cell15.setCellStyle(my_style2);
				cell15.setCellValue(Double.parseDouble(Bean.getD20_risp()));
				

//				Cell cell154 = row.createCell(11);
//				cell154.setCellStyle(my_style2);
//				cell154.setCellValue(Double.parseDouble(Bean.getD20_rrfr()));

				Cell cell155 = row.createCell(11);
				cell155.setCellStyle(my_style2);
				cell155.setCellValue(Double.parseDouble(Bean.getD20_rwcs()));

				Cell cell15512 = row.createCell(12);
				cell15512.setCellStyle(my_style2);
				cell15512.setCellValue(Double.parseDouble(Bean.getD20_recr()));


				Cell cell15513 = row.createCell(13);
				cell15513.setCellStyle(my_style2);
				cell15513.setCellValue(Double.parseDouble(Bean.getD20_rpcs()));
				
				
				Cell cell113 = row.createCell(14);
				cell113.setCellStyle(my_style2);
				cell113.setCellValue(Double.parseDouble(Bean.getD40_rocf()));
				
				Cell cell17 = row.createCell(15);
				cell17.setCellStyle(my_style2);
				cell17.setCellValue(Double.parseDouble(Bean.getD40_rbaf()));
				
				Cell cell18 = row.createCell(16);
				cell18.setCellStyle(my_style2);
				cell18.setCellValue(Double.parseDouble(Bean.getD40_rwrs()));
				
				Cell cell19= row.createCell(17);
				cell19.setCellStyle(my_style2);
				cell19.setCellValue(Double.parseDouble(Bean.getD40_rlss()));
				
				Cell cell20 = row.createCell(18);
				cell20.setCellStyle(my_style2);
				cell20.setCellValue(Double.parseDouble(Bean.getD40_rhaz()));
				
				Cell cell21 = row.createCell(19);
				cell21.setCellStyle(my_style2);
				cell21.setCellValue(Double.parseDouble(Bean.getD40_risp()));
//				
//				Cell cell212 = row.createCell(19);
//				cell212.setCellStyle(my_style2);
//				cell212.setCellValue(Double.parseDouble(Bean.getD40_rrfr()));

				Cell cell213 = row.createCell(20);
				cell213.setCellStyle(my_style2);
				cell213.setCellValue(Double.parseDouble(Bean.getD40_rwcs()));


				Cell cell15521 = row.createCell(21);
				cell15521.setCellStyle(my_style2);
				cell15521.setCellValue(Double.parseDouble(Bean.getD40_recr()));


				Cell cell15522 = row.createCell(22);
				cell15522.setCellStyle(my_style2);
				cell15522.setCellValue(Double.parseDouble(Bean.getD40_rpcs()));
				
				
				Cell cell22 = row.createCell(23);
				cell22.setCellStyle(my_style2);
				cell22.setCellValue(Double.parseDouble(Bean.getR40_rocf()));
				
				Cell cell23 = row.createCell(24);
				cell23.setCellStyle(my_style2);
				cell23.setCellValue(Double.parseDouble(Bean.getR40_rbaf()));
				
				Cell cell24 = row.createCell(25);
				cell24.setCellStyle(my_style2);
				cell24.setCellValue(Double.parseDouble(Bean.getR40_rwrs()));
				
				Cell cell25= row.createCell(26);
				cell25.setCellStyle(my_style2);
				cell25.setCellValue(Double.parseDouble(Bean.getR40_rlss()));
				
				Cell cell26 = row.createCell(27);
				cell26.setCellStyle(my_style2);
				cell26.setCellValue(Double.parseDouble(Bean.getR40_rrfr()));
				
				Cell cell27 = row.createCell(28);
				cell27.setCellStyle(my_style2);
				cell27.setCellValue(Double.parseDouble(Bean.getR40_risp()));
				
				Cell cell271 = row.createCell(29);
				cell271.setCellStyle(my_style2);
				cell271.setCellValue(Double.parseDouble(Bean.getR40_rpcc()));

				Cell cell28 = row.createCell(30);
				cell28.setCellStyle(my_style2);
				cell28.setCellValue(Double.parseDouble(Bean.getR40_rpti()));
				
				Cell cell272 = row.createCell(31);
				cell272.setCellStyle(my_style2);
				cell272.setCellValue(Double.parseDouble(Bean.getR40_rwcs()));


				Cell cell15531 = row.createCell(32);
				cell15531.setCellStyle(my_style2);
				cell15531.setCellValue(Double.parseDouble(Bean.getR40_recr()));


				Cell cell15532 = row.createCell(33);
				cell15532.setCellStyle(my_style2);
				cell15532.setCellValue(Double.parseDouble(Bean.getR40_rpcs()));
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void setExcelRows1(HSSFSheet excelSheet, List<MrgBean> beanList,
			HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int record = 6, sno = 1;
		String code = "null";
		String vessel = "null";
		int i = 2;
		int j = 2;
		int k = 3;
		int oldcount = 5;
		try {

			int serial = 1;
			for (MrgDtlBean Bean : beanList.get(0).getMrgDetailList()) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style1);
				cell0.setCellValue(Bean.getPol());
				// CellRangeAddress cellRangeAddress = new CellRangeAddress(oldcount,
				// vesselCount+3,0, 0);
				// oldcount = +vesselCount;
				// vessel = Bean.getVesselCode();
				// excelSheet.addMergedRegion(cellRangeAddress);
				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue(Bean.getPod());
				
				Cell cell8 = row.createCell(2);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(Double.parseDouble(Bean.getD20sum()));
				
				Cell cell9 = row.createCell(3);
				cell9.setCellStyle(my_style3);
				cell9.setCellValue(Double.parseDouble(Bean.getD40sum()));
				
				Cell cell10 = row.createCell(4);
				cell10.setCellStyle(my_style3);
				cell10.setCellValue(Double.parseDouble(Bean.getR40sum()));
			}

		} catch (Exception e) {
		
			e.printStackTrace();
		}
		}

	private String writeExcel(HSSFWorkbook workbook, String pdfFile) {

		String l_str_file_out = pdfFile + "/" + "Freight Rates.xls";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

			fileOut = new FileOutputStream(l_str_file_out);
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
		return "Freight Rates.xls";
	}

	@Override
	public List<MrgBean> GETMRG_VIEW_DETAILS_NEW( List<MrgBean> bean) {
		// TODO Auto-generated method stub
		return exchangerateDAO.GETMRG_VIEW_DETAILS_NEW(bean);
	}

	@Override
	public List<MrgBean> pdfExportBulkNEW(List<MrgBean> bean, String exportFilesPath) {
//		MrgBean bean =new MrgBean();
		MrgResultBean resultbean = new MrgResultBean();
		List<MrgBean> listbean = new ArrayList<>();
		try {
//			Document document = new Document();
		

			Document document = new Document();
		         PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(exportFilesPath+"/Freight Rates.pdf"));
		         document.open();
		         	
//					String logoImage= "https://swifly.sfsline.com/img/sfslogo.png";
//					//System.out.println("logoImage:::::::::::::"+logoImage);
//					Image jpg = Image.getInstance(logoImage);
//					jpg.setAbsolutePosition(30,750);
//					jpg.scaleAbsolute(150, 60);
//					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
//																		// 60);
//					document.add(jpg);
					
					document.addAuthor("tg");
					   document.addCreationDate();
					   document.addProducer();
					   document.addCreator("tg");
					   document.addTitle("Freight Rates");
					   document.setPageSize(PageSize.A3);
					   document.setMargins(50, 50, 50, 50);
					   
					   //open document
					   document.open();
//					   for(MrgBean listbean1 :list) {
//						resultbean = exchangerateDAO.getView("MRG0007");
//						bean = resultbean.getMrgBean();
//						listbean = resultbean.getLmrgBean();
						listbean = exchangerateDAO.GETMRG_VIEW_DETAILS_NEW(bean);
						String logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";
						//System.out.println("logoImage:::::::::::::" + logoImage);
						Image jpg = Image.getInstance(logoImage);
						jpg.setAbsolutePosition(30f, 1100f);
						jpg.scaleAbsolute(150f, 40f);

						document.add(jpg);
						
						logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";
						jpg = Image.getInstance(logoImage);
						jpg.setAbsolutePosition(30f, 1100f);
						jpg.scaleAbsolute(150f, 40f);
						document.add(jpg);
					
					 Font bfBold123 = new Font(FontFamily.HELVETICA, 12,  Font.BOLD, new BaseColor(0, 0, 0)); 
						Paragraph paragraph = new Paragraph();
						
						Paragraph paragraphmain = new Paragraph();
						Paragraph paragraphmain1 = new Paragraph();
						Paragraph paragraphmain3 = new Paragraph();
						paragraphmain3 = new Paragraph("\n",bfBold123);
						paragraphmain = new Paragraph("Freight Rates \n",bfBold123);
						paragraphmain1 = new Paragraph("\n",bfBold123);
						paragraphmain.setAlignment(Element.ALIGN_CENTER);
						document.add(paragraphmain3);
						document.add(paragraphmain);
						document.add(paragraphmain1);
//						
						
						
						PdfPTable table = new PdfPTable(1);
						table.getDefaultCell().setBorder(0);
						Font bfBold12 = new Font(FontFamily.HELVETICA, 8,  Font.NORMAL, new BaseColor(0, 0, 0)); 
						Font bf12 = new Font(FontFamily.HELVETICA, 8); 
						 
						   table = new PdfPTable(2);
						   table.getDefaultCell().setBorder(0);
//						    table.setWidths(new int[]{4, 1});
						    table.setWidthPercentage(100);
//						    table.addCell("MRG No:"+bean.getmrgNo()+"");
//						    table.addCell("Origin : "+bean.getOrigin()+"");
////						    table.addCell("" + "");
//						    table.addCell("POL : " +bean.getPol()+"");
//						    
//						    table.addCell("POD : " +bean.getPod()+"");
////						    table.addCell("" + "");
//						    table.addCell("Destination : "+bean.getDestination1()+"");
//						    table.addCell("Validity : "+bean.getValidTill()+"");
//						    table.addCell("Yard Address: "+bean.getYardAddress()+"");
//						    table.addCell("RAC: "+bean.getQuotation()+"");
//						    table.addCell("Contact No.: " +bean.getSportName()+ "");
							Font tableFont = FontFactory.getFont("Helvetica", 10, Font.NORMAL);

//						    table.addCell(new Paragraph("MRG No", tableFont));
//						    table.addCell(new Paragraph(": " + bean.getmrgNo(), tableFont));
//
//						    table.addCell(new Paragraph("Origin", tableFont));
//						    table.addCell(new Paragraph(": " + bean.getOrigin1(), tableFont));
//
//						    table.addCell(new Paragraph("POL", tableFont));
//						    table.addCell(new Paragraph(": " + bean.getPol(), tableFont));
//
//						    table.addCell(new Paragraph("POD", tableFont));
//						    table.addCell(new Paragraph(": " + bean.getPod(), tableFont));
//							
//
//						    table.addCell(new Paragraph("Destination", tableFont));
//						    table.addCell(new Paragraph(": " + bean.getDestinationName(), tableFont));
//
//						    table.addCell(new Paragraph("Validity", tableFont));
//						    table.addCell(new Paragraph(": " + bean.getValidTill(), tableFont));

							table.addCell("\n");
							table.addCell("\n");
							table.addCell("\n");
						    
						    
						    
						    
						    
						    document.add(table);

							   //create a paragraph
							   paragraph = new Paragraph("");


							   //specify column widths
							   float[] columnWidths = {1f, 1f, 1f, 1f, 1f,1f,5f,1f,5f,1f,5f,1f};
							   //create PDF table with the given widths
							   table = new PdfPTable(columnWidths);
							   // set table width a percentage of the page width
							   table.setWidthPercentage(100f);
							 
							   //insert column headings
							   insertCell1(table, "Sl No", Element.ALIGN_LEFT, 1, bfBold12);
							   insertCell1(table, "Origin", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "POL", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "POD", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "Dest", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "Valid Till", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "D20", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "TOT-D20", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "D40H", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "TOT-D40H", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "R40H", Element.ALIGN_CENTER, 1, bfBold12);
							   insertCell1(table, "TOT-R40H", Element.ALIGN_CENTER, 1, bfBold12);
							   table.setHeaderRows(1);
//								  PdfPCell cell = new PdfPCell(new Phrase("S1", (com.itextpdf.text.Font) font));
//
//							 table.addCell(cell);
							   PdfPTable table2 = new PdfPTable(7);
//							    table2.addCell("Date");
//							    table2.addCell("Place");
//							    table2.addCell("Date");
//							    table2.addCell("Place");
//							    table2.addCell("Date");
//							    table2.addCell("Place");
							    table.addCell(new PdfPCell(table2));
							    PdfPTable table21 = new PdfPTable(7);
//							    table21.addCell("Date");
//							    table21.addCell("Place");
//							    table21.addCell("Date");
//							    table21.addCell("Place");
//							    table21.addCell("Date");
//							    table21.addCell("Place");
							    table.addCell(new PdfPCell(table21));
							    PdfPTable table211 = new PdfPTable(7);
//							    table211.addCell("Date");
//							    table211.addCell("Place");
//							    table211.addCell("Date");
//							    table211.addCell("Place");
//							    table211.addCell("Date");
//							    table211.addCell("Place");
							    table.addCell(new PdfPCell(table211));
							    PdfPTable table2111 = new PdfPTable(7);
//							    table2111.addCell("Date");
//							    table2111.addCell("Place");
//							    table2111.addCell("Date");
//							    table2111.addCell("Place");
//							    table2111.addCell("Date");
//							    table2111.addCell("Place");
							    table.addCell(new PdfPCell(table2111));
							    PdfPTable table21111 = new PdfPTable(7);
//							    table2111.addCell("Date");
//							    table2111.addCell("Place");
//							    table2111.addCell("Date");
//							    table2111.addCell("Place");
//							    table2111.addCell("Date");
//							    table2111.addCell("Place");
							    table.addCell(new PdfPCell(table21111));
							    
							 
							    PdfPTable table211111 = new PdfPTable(10);
							    
							   
//							    table21111.addCell("Date");
//							    table21111.addCell("Place");
//							    table21111.addCell("Date");
//							    table21111.addCell("Place");
//							    table21111.addCell("Date");
//							    table21111.addCell("Place");
							    table.addCell(new PdfPCell(table211111));
							    Font tableFont1 = FontFactory.getFont("Helvetica", 6, Font.NORMAL);
							   
							    
							    

							    int No20 = 0;

							    boolean flagD20_1 = true;
							    boolean flagD20_2 = true;
							    boolean flagD20_3 = true;
							    boolean flagD20_4 = true;
							    boolean flagD20_5 = true;
							    boolean flagD20_6 = true;
							    boolean flagD20_7 = true;
							    
							    for(MrgBean detail : listbean){
							    	if(!detail.getD20_rocf().equalsIgnoreCase("0") || detail.getD20_rocf() == "0") {
							    		flagD20_1 = false;
							    	}
							    	if(!detail.getD20_rbaf().equalsIgnoreCase("0") || detail.getD20_rbaf() == "0") {
							    		flagD20_2 = false;
							    	}
							    	if(!detail.getD20_rwrs().equalsIgnoreCase("0") || detail.getD20_rwrs() == "0") {
							    		flagD20_3 = false;
							    	}
							     	if(!detail.getD20_rlss().equalsIgnoreCase("0") || detail.getD20_rlss() == "0") {
							    		flagD20_4 = false;
							    	}

							    	if(!detail.getD20_rhaz().equalsIgnoreCase("0") || detail.getD20_rhaz() == "0") {
							    		flagD20_5 = false;
							    	}
							    	if(!detail.getD20_risp().equalsIgnoreCase("0") || detail.getD20_risp() == "0") {
							    		flagD20_6 = false;
							    	}
							    	if(!detail.getD20_rwcs().equalsIgnoreCase("0") || detail.getD20_rwcs() == "0") {
							    		flagD20_7 = false;
							    	}
							    }
//
							    	
								if(flagD20_1 == false) {
									No20++;
								}	
								if(flagD20_2 == false) {
									No20++;	
								}	
								if(flagD20_3 == false) {
									No20++;
								}	
								if(flagD20_4 == false) {
									No20++;
								}	
								if(flagD20_5 == false) {
									No20++;
								}	
								if(flagD20_6 == false) {
									No20++;
								}
								if(flagD20_7 == false) {
									No20++;
								}

								if(No20 == 0) {
									No20 = 7;
								}
							    PdfPTable d20 = new PdfPTable(No20);
						    	if(flagD20_1 == false) {

								    PdfPCell d20_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
								    d20.addCell(d20_myCell);
						    	}
//						    	
//
						    	if(flagD20_2== false) {
						    		   PdfPCell d20_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
									    d20.addCell(d20_myCell1);
						    	}
//						    	
//
						    	if(flagD20_3 == false) {

								    PdfPCell d20_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
								    d20.addCell(d20_myCell2);
						    	}
						    	if(flagD20_4 == false) {

								    PdfPCell d20_myCell3 = new PdfPCell(new Phrase("OPERATIONAL COST RECOVERY", tableFont1));
								    d20.addCell(d20_myCell3);
						    	}
						    	if(flagD20_5== false) {

								    PdfPCell d20_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
								    d20.addCell(d20_myCell4);
						    	}
//
						    	if(flagD20_6 == false) {

								    PdfPCell d20_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
								    d20.addCell(d20_myCell5);
						    	}
						    	if(flagD20_7 == false) {

								    PdfPCell d20_myCell6 = new PdfPCell(new Phrase("WINTER SEASON SURCHARGE", tableFont1));
								    d20.addCell(d20_myCell6);
						    	}
							    
							    
							    
							    /*
							    PdfPTable d20 = new PdfPTable(6);
							    PdfPCell myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
							    d20.addCell(myCell);
							    d20.addCell("OCEAN FREIGHT");

							    PdfPCell myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
							    d20.addCell(myCell1);
							    PdfPCell myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
							    d20.addCell(myCell2);
							    PdfPCell myCell3 = new PdfPCell(new Phrase("LOW SULPHUR SURCHAGE", tableFont1));
							    d20.addCell(myCell3);
							    PdfPCell myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
							    d20.addCell(myCell4);
							    PdfPCell myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
							    d20.addCell(myCell5);*/
//							    d20.addCell("BUNKER ADJUSTMENT FACTOR");
//							    d20.addCell("WAR RISK SURCHARGES");
//							    d20.addCell("LOW SULPHUR SURCHAGE");
//							    d20.addCell("IMCO / HAZARDOUS SURCHARGE");
//							    d20.addCell("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE");
							    table.addCell(new PdfPCell(d20));
							    PdfPTable tabled20 = new PdfPTable(7);
//							    table2.addCell("Date");
//							    table2.addCell("Place");
//							    table2.addCell("Date");
//							    table2.addCell("Place");
//							    table2.addCell("Date");
//							    table2.addCell("Place");
							    table.addCell(new PdfPCell(tabled20));
//							    d40.addCell("ROCF");
//							    d40.addCell("RBAF");
//							    d40.addCell("RWRS");
//							    d40.addCell("RLSS");
//							    d40.addCell("RHAZ");
//							    d40.addCell("RISP");
//							    d40.addCell("OCEAN FREIGHT");
//							    d40.addCell("BUNKER ADJUSTMENT FACTOR");
//							    d40.addCell("WAR RISK SURCHARGES");
//							    d40.addCell("LOW SULPHUR SURCHAGE");
//							    d40.addCell("IMCO / HAZARDOUS SURCHARGE");
//							    d40.addCell("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE");
							   
							    int No40 = 0;

							    boolean flagD40_1 = true;
							    boolean flagD40_2 = true;
							    boolean flagD40_3 = true;
							    boolean flagD40_4 = true;
							    boolean flagD40_5 = true;
							    boolean flagD40_6 = true;
							    boolean flagD40_7 = true;
							    for(MrgBean detail : listbean){
							    	if(!detail.getD40_rocf().equalsIgnoreCase("0") || detail.getD40_rocf() == "0") {
							    		flagD40_1 = false;
							    	}
							    	if(!detail.getD40_rbaf().equalsIgnoreCase("0") || detail.getD40_rbaf() == "0") {
							    		flagD40_2 = false;
							    	}
							    	if(!detail.getD40_rwrs().equalsIgnoreCase("0") || detail.getD40_rwrs() == "0") {
							    		flagD40_3 = false;
							    	}
							     	if(!detail.getD40_rlss().equalsIgnoreCase("0") || detail.getD40_rlss() == "0") {
							    		flagD40_4 = false;
							    	}

							    	if(!detail.getD40_rhaz().equalsIgnoreCase("0") || detail.getD40_rhaz() == "0") {
							    		flagD40_5 = false;
							    	}
							    	if(!detail.getD40_risp().equalsIgnoreCase("0") || detail.getD40_risp() == "0") {
							    		flagD40_6 = false;
							    	}
							    	if(!detail.getD40_rwcs().equalsIgnoreCase("0") || detail.getD40_rwcs() == "0") {
							    		flagD40_7 = false;
							    	}
							    }
//
							    	
								if(flagD40_1 == false) {
									No40++;
								}	
								if(flagD40_2 == false) {
									No40++;	
								}	
								if(flagD40_3 == false) {
									No40++;
								}	
								if(flagD40_4 == false) {
									No40++;
								}	
								if(flagD40_5 == false) {
									No40++;
								}	
								if(flagD40_6 == false) {
									No40++;
								}
								if(flagD40_7 == false) {
									No40++;
								}

								if(No40 == 0) {
									No40 = 7;
								}
							    PdfPTable d40 = new PdfPTable(No40);
						    	if(flagD40_1 == false) {

								    PdfPCell d40_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
								    d40.addCell(d40_myCell);
						    	}
//						    	
//
						    	if(flagD40_2== false) {
						    		   PdfPCell d40_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
									    d40.addCell(d40_myCell1);
						    	}
//						    	
//
						    	if(flagD40_3 == false) {

								    PdfPCell d40_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
								    d40.addCell(d40_myCell2);
						    	}
						    	if(flagD40_4 == false) {

								    PdfPCell d40_myCell3 = new PdfPCell(new Phrase("OPERATIONAL COST RECOVERY", tableFont1));
								    d40.addCell(d40_myCell3);
						    	}
						    	if(flagD40_5== false) {

								    PdfPCell d40_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
								    d40.addCell(d40_myCell4);
						    	}
//
						    	if(flagD40_6 == false) {

								    PdfPCell d40_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
								    d40.addCell(d40_myCell5);
						    	}
						    	if(flagD40_7 == false) {

								    PdfPCell d40_myCell6 = new PdfPCell(new Phrase("WINTER SEASON SURCHARGE", tableFont1));
								    d40.addCell(d40_myCell6);
						    	}
							    
//							    PdfPCell d40_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
//							    d40.addCell(d40_myCell);
							    /*d20.addCell("OCEAN FREIGHT");*/

//							    PdfPCell d40_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
//							    d40.addCell(d40_myCell1);
//							    PdfPCell d40_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
//							    d40.addCell(d40_myCell2);
////							    PdfPCell d40_myCell3 = new PdfPCell(new Phrase("LOW SULPHUR SURCHAGE", tableFont1));
////							    d40.addCell(d40_myCell3);
//							    PdfPCell d40_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
//							    d40.addCell(d40_myCell4);
//							    PdfPCell d40_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
//							    d40.addCell(d40_myCell5);
							    table.addCell(new PdfPCell(d40));
							    PdfPTable tabled40 = new PdfPTable(7);
//							    table2.addCell("Date");
//							    table2.addCell("Place");
//							    table2.addCell("Date");
//							    table2.addCell("Place");
//							    table2.addCell("Date");
//							    table2.addCell("Place");
							    table.addCell(new PdfPCell(tabled40));
							    

							    int NoR40 = 0;

							    boolean flagR40_1 = true;
							    boolean flagR40_2 = true;
							    boolean flagR40_3 = true;
							    boolean flagR40_4 = true;
							    boolean flagR40_5 = true;
							    boolean flagR40_6 = true;
							    boolean flagR40_7 = true;
							    boolean flagR40_8 = true;
							    boolean flagR40_9 = true;
							    boolean flagR40_10 = true;
							    for(MrgBean detail : listbean){
							    	if(!detail.getR40_rocf().equalsIgnoreCase("0") || detail.getR40_rocf() == "0") {
							    		flagR40_1 = false;
							    	}
							    	if(!detail.getR40_rbaf().equalsIgnoreCase("0") || detail.getR40_rbaf() == "0") {
							    		flagR40_2 = false;
							    	}
							    	if(!detail.getR40_rwrs().equalsIgnoreCase("0") || detail.getR40_rwrs() == "0") {
							    		flagR40_3 = false;
							    	}
							     	if(!detail.getR40_rlss().equalsIgnoreCase("0") || detail.getR40_rlss() == "0") {
							    		flagR40_4 = false;
							    	}

							    	if(!detail.getR40_rhaz().equalsIgnoreCase("0") || detail.getR40_rhaz() == "0") {
							    		flagR40_5 = false;
							    	}
							    	if(!detail.getR40_risp().equalsIgnoreCase("0") || detail.getR40_risp() == "0") {
							    		flagR40_6 = false;
							    	}
							    	if(!detail.getR40_rpcc().equalsIgnoreCase("0") || detail.getR40_rpcc() == "0") {
							    		flagR40_7 = false;
							    	}
							    	if(!detail.getR40_rpti().equalsIgnoreCase("0") || detail.getR40_rpti() == "0") {
							    		flagR40_8 = false;
							    	}
							    	if(!detail.getR40_rwcs().equalsIgnoreCase("0") || detail.getR40_rwcs() == "0") {
							    		flagR40_9 = false;
							    	}
							    	if(!detail.getR40_rrfr().equalsIgnoreCase("0") || detail.getR40_rrfr() == "0") {
							    		flagR40_10 = false;
							    	}
							    }
//
							    	
								if(flagR40_1 == false) {
									NoR40++;
								}	
								if(flagR40_2 == false) {
									NoR40++;	
								}	
								if(flagR40_3 == false) {
									NoR40++;
								}	
								if(flagR40_4 == false) {
									NoR40++;
								}	
								if(flagR40_5 == false) {
									NoR40++;
								}	
								if(flagR40_6 == false) {
									NoR40++;
								}	
								if(flagR40_7 == false) {
									NoR40++;
								}
								if(flagR40_8 == false) {
									NoR40++;
								}
								if(flagR40_9 == false) {
									NoR40++;
								}
								if(flagR40_10 == false) {
									NoR40++;
								}
								if(NoR40 == 0) {
									NoR40 = 10;
								}
							    PdfPTable R40 = new PdfPTable(NoR40);
						    	if(flagR40_1 == false) {

								    PdfPCell R40_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
								    R40.addCell(R40_myCell);
						    	}
//						    	
//
						    	if(flagR40_2== false) {
						    		   PdfPCell R40_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
									    R40.addCell(R40_myCell1);
						    	}
//						    	
//
						    	if(flagR40_3 == false) {

								    PdfPCell R40_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
								    R40.addCell(R40_myCell2);
						    	}
						    	if(flagR40_4 == false) {

								    PdfPCell R40_myCell3 = new PdfPCell(new Phrase("OPERATIONAL COST RECOVERY", tableFont1));
								    R40.addCell(R40_myCell3);
						    	}
						    	if(flagR40_5== false) {

								    PdfPCell R40_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
								    R40.addCell(R40_myCell4);
						    	}
//
						    	if(flagR40_6 == false) {

								    PdfPCell R40_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
								    R40.addCell(R40_myCell5);
						    	}

						    	if(flagR40_7 == false) {

								    PdfPCell R40_myCell6 = new PdfPCell(new Phrase("REEFER PRE COOLING CHARGE", tableFont1));
								    R40.addCell(R40_myCell6);
						    	}
						    	if(flagR40_8 == false) {

								    PdfPCell R40_myCell6 = new PdfPCell(new Phrase("PRE-TRIP INSPECTION", tableFont1));
								    R40.addCell(R40_myCell6);
						    	}
						    	if(flagR40_9 == false) {

								    PdfPCell R40_myCell6 = new PdfPCell(new Phrase("WINTER SEASON SURCHARGE", tableFont1));
								    R40.addCell(R40_myCell6);
						    	}
						    	if(flagR40_10 == false) {

								    PdfPCell R40_myCell6 = new PdfPCell(new Phrase("REEFER SURCHARGE", tableFont1));
								    R40.addCell(R40_myCell6);
						    	}
							    
							    
							    
							    
							    
							    
//							    PdfPTable R40 = new PdfPTable(6);
//							    R40.addCell("ROCF");
//							    R40.addCell("RBAF");
//							    R40.addCell("RWRS");
//							    R40.addCell("RLSS");
//							    R40.addCell("RPCC");
//							    R40.addCell("PRTI");
//							    R40.addCell("OCEAN FREIGHT");
//							    R40.addCell("BUNKER ADJUSTMENT FACTOR");
//							    R40.addCell("WAR RISK SURCHARGES");
//							    R40.addCell("LOW SULPHUR SURCHAGE");
//							    R40.addCell("IMCO / HAZARDOUS SURCHARGE");
//							    R40.addCell("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE");
//							    PdfPCell R40_myCell = new PdfPCell(new Phrase("OCEAN FREIGHT", tableFont1));
//							    R40.addCell(R40_myCell);
//							    /*d20.addCell("OCEAN FREIGHT");*/
//
//							    PdfPCell R40_myCell1 = new PdfPCell(new Phrase("BUNKER ADJUSTMENT FACTOR", tableFont1));
//							    R40.addCell(R40_myCell1);
//							    PdfPCell R40_myCell2 = new PdfPCell(new Phrase("WAR RISK SURCHARGES", tableFont1));
//							    R40.addCell(R40_myCell2);
//							    PdfPCell R40_myCell3 = new PdfPCell(new Phrase("LOW SULPHUR SURCHAGE", tableFont1));
//							    R40.addCell(R40_myCell3);
//							    PdfPCell R40_myCell4 = new PdfPCell(new Phrase("IMCO / HAZARDOUS SURCHARGE", tableFont1));
//							    R40.addCell(R40_myCell4);
//							    PdfPCell R40_myCell5 = new PdfPCell(new Phrase("INTERNATIONAL SHIP AND PORT FACILITY SECURITY CODE", tableFont1));
//							    R40.addCell(R40_myCell5);
//							    table.addCell(new PdfPCell(d40));
							    table.addCell(new PdfPCell(R40));
							    PdfPTable tabler40 = new PdfPTable(7);
//							    table2.addCell("Date");
//							    table2.addCell("Place");
//							    table2.addCell("Date");
//							    table2.addCell("Place");
//							    table2.addCell("Date");
//							    table2.addCell("Place");
							    table.addCell(new PdfPCell(tabler40));
							    
							   double orderTotal, total = 0;
							    
							   //just some random data to fill 
							   //for(int x=1; x<8; x++){
							   int i = 1;
							   if(listbean.size() > 0) {
							   for(MrgBean detail : listbean){
								   
								   
								   String temp ="";	
								   String vent ="";
								   String hum ="";
								   
//								   if(detail.getTemp()!= null && detail.getTemp()!= "" )
//								   {
//									   temp = detail.getTemp();
//								   }
//								   else 
//								   {
//									   temp ="";
//								   }
								   BaseColor color = BaseColor.BLACK;
//								   if(detail.getConType().equalsIgnoreCase("D20")) {
//									    color =  BaseColor.BLUE;
//								   }
//								   if(detail.getConType().equalsIgnoreCase("D40")) {
//									    color =  BaseColor.GREEN;
//								   }
//								   if(detail.getConType().equalsIgnoreCase("R40")) {
//									    color =  BaseColor.ORANGE;
//								   }
								   insertCell(table, "" +i+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   insertCell(table, "" +detail.getOrigin()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   insertCell(table, "" +detail.getPol()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   insertCell(table, "" +detail.getPod()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								   
								   insertCell(table, "" +detail.getDestination1()+"" , Element.ALIGN_CENTER,color, 1, bf12);
								      insertCell(table, "" +detail.getValid_till()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//								   insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//								   insertCell(table, "" +detail.getCurrencyName()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//								   insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//
//								   PdfPTable table22 = new PdfPTable(6);
////								    table2.addCell("Date");
////								    table2.addCell("Place");
////								    table2.addCell("Date");
////								    table2.addCell("Place");
////								    table2.addCell("Date");
////								    table2.addCell("Place");
//								    table.addCell(new PdfPCell(table22));
//								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//
//								    PdfPTable table212 = new PdfPTable(6);
////								    table21.addCell("Date");
////								    table21.addCell("Place");
////								    table21.addCell("Date");
////								    table21.addCell("Place");
////								    table21.addCell("Date");
////								    table21.addCell("Place");
//								    table.addCell(new PdfPCell(table212));
//								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//
//								    PdfPTable table2112 = new PdfPTable(6);
////								    table211.addCell("Date");
////								    table211.addCell("Place");
////								    table211.addCell("Date");
////								    table211.addCell("Place");
////								    table211.addCell("Date");
////								    table211.addCell("Place");
//								    table.addCell(new PdfPCell(table2112));
//								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//
//								    PdfPTable table21112 = new PdfPTable(6);
////								    table2111.addCell("Date");
////								    table2111.addCell("Place");
////								    table2111.addCell("Date");
////								    table2111.addCell("Place");
////								    table2111.addCell("Date");
////								    table2111.addCell("Place");
//								    table.addCell(new PdfPCell(table21112));
//								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//
//								    PdfPTable table211112 = new PdfPTable(6);
////								    table21111.addCell("Date");
////								    table21111.addCell("Place");
////								    table21111.addCell("Date");
////								    table21111.addCell("Place");
////								    table21111.addCell("Date");
////								    table21111.addCell("Place");
//								    table.addCell(new PdfPCell(table211112));
//								    insertCell(table, "" +detail.getQuotedRate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
//								   Font fontH1 = new Font(Currier, 16, Font.NORMAL);
								   BaseFont bf = BaseFont.createFont(
					                        BaseFont.TIMES_ROMAN,
					                        BaseFont.CP1252,
					                        BaseFont.EMBEDDED);
					                Font font = new Font(bf, 12);
					 
								    PdfPTable d20_test = new PdfPTable(No20);
								    
								    
								    
								    if(detail.getD20_rocf().equalsIgnoreCase("0") || detail.getD20_rocf().equalsIgnoreCase("null")) {
								    	detail.setD20_rocf("");
								    }
								    if(detail.getD20_rbaf().equalsIgnoreCase("0") || detail.getD20_rbaf().equalsIgnoreCase("null")) {
								    	detail.setD20_rbaf("");
								    }
								    if(detail.getD20_rwrs().equalsIgnoreCase("0") || detail.getD20_rwrs().equalsIgnoreCase("null")) {
								    	detail.setD20_rwrs("");
								    }
								    if(detail.getD20_rlss().equalsIgnoreCase("0") || detail.getD20_rlss().equalsIgnoreCase("null")) {
								    	detail.setD20_rlss("");
								    }
								    if(detail.getD20_rhaz().equalsIgnoreCase("0") || detail.getD20_rhaz().equalsIgnoreCase("null")) {
								    	detail.setD20_rhaz("");
								    }

								    if(detail.getD20_risp().equalsIgnoreCase("0") || detail.getD20_risp().equalsIgnoreCase("null")) {
								    	detail.setD20_risp("");
								    }
								    

								    if(detail.getD20_rwcs().equalsIgnoreCase("0") || detail.getD20_rwcs().equalsIgnoreCase("null")) {
								    	detail.setD20_rwcs("");
								    }
								    

									if(flagD20_1 == false) {
								    PdfPCell d20myCell = new PdfPCell(new Phrase(""+detail.getD20_rocf()+"", tableFont1));
								    d20_test.addCell(d20myCell);
									}
									if(flagD20_2 == false) {
								    PdfPCell d20myCell1 = new PdfPCell(new Phrase(""+detail.getD20_rbaf()+"", tableFont1));
								    d20_test.addCell(d20myCell1);
									}
									if(flagD20_3 == false) {
								    PdfPCell d20myCell2 = new PdfPCell(new Phrase(""+detail.getD20_rwrs()+"", tableFont1));
								    d20_test.addCell(d20myCell2);
									}
									if(flagD20_4 == false) {
								    PdfPCell d20myCell3 = new PdfPCell(new Phrase(""+detail.getD20_rlss()+"", tableFont1));
								    d20_test.addCell(d20myCell3);
									}
									if(flagD20_5 == false) {
								    PdfPCell d20myCell4 = new PdfPCell(new Phrase(""+detail.getD20_rhaz()+"", tableFont1));
								    d20_test.addCell(d20myCell4);
									}
									if(flagD20_6 == false) {
								    PdfPCell d20myCell5 = new PdfPCell(new Phrase(""+detail.getD20_risp()+"", tableFont1));
								    d20_test.addCell(d20myCell5); 
									}if(flagD20_7 == false) {
									    PdfPCell d20myCell5 = new PdfPCell(new Phrase(""+detail.getD20_rwcs()+"", tableFont1));
									    d20_test.addCell(d20myCell5); 
										}

								    
//								    PdfPTable d20_test = new PdfPTable(6);
								  /*  PdfPCell d20myCell = new PdfPCell(new Phrase(""+detail.getD20_rocf()+"", tableFont1));
								    d20_test.addCell(d20myCell);
								    d20.addCell("OCEAN FREIGHT");

								    PdfPCell d20myCell1 = new PdfPCell(new Phrase(""+detail.getD20_rwrs()+"", tableFont1));
								    d20_test.addCell(d20myCell1);
								    PdfPCell d20myCell2 = new PdfPCell(new Phrase(""+detail.getD20_rbaf()+"", tableFont1));
								    d20_test.addCell(d20myCell2);
								    PdfPCell d20myCell3 = new PdfPCell(new Phrase(""+detail.getD20_rlss()+"", tableFont1));
								    d20_test.addCell(d20myCell3);
								    PdfPCell d20myCell4 = new PdfPCell(new Phrase(""+detail.getD20_rlss()+"", tableFont1));
								    d20_test.addCell(d20myCell4);
								    PdfPCell d20myCell5 = new PdfPCell(new Phrase(""+detail.getD20_risp()+"", tableFont1));
								    d20_test.addCell(d20myCell5); */
//								    d20_test.addCell(""+detail.getD20_rocf()+"");
//								    d20_test.addCell(""+detail.getD20_rwrs()+"");
//								    d20_test.addCell(""+detail.getD20_rbaf()+"");
//								    d20_test.addCell(""+detail.getD20_rlss()+"");
//								    d20_test.addCell(""+detail.getD20_rhaz()+"");
//								    d20_test.addCell(""+detail.getD20_risp()+"");

								    
//								    d20_test.addCell("RBAF");
//								    d20_test.addCell("RWRS");
//								    d20_test.addCell("RLSS");
//								    d20_test.addCell("RHAZ");
//								    d20_test.addCell("RISP");
								    table.addCell(new PdfPCell(d20_test));
								    insertCell(d20_test, ""  , Element.ALIGN_CENTER,color, 1, bf12);
								    insertCell(table, "" +detail.getTot_d20()+"" , Element.ALIGN_CENTER,color, 1, tableFont1);

								    PdfPTable d40_test = new PdfPTable(No40);
//								    d40_test.addCell("ROCF");
//								    d40_test.addCell("RBAF");
//								    d40_test.addCell("RWRS");
//								    d40_test.addCell("RLSS");
//								    d40_test.addCell("RHAZ");
//								    d40_test.addCell("RISP");
								    
								    
								    
								    if(detail.getD40_rocf().equalsIgnoreCase("0") || detail.getD40_rocf().equalsIgnoreCase("null")) {
								    	detail.setD40_rocf("");
								    }
								    if(detail.getD40_rbaf().equalsIgnoreCase("0") || detail.getD40_rbaf().equalsIgnoreCase("null")) {
								    	detail.setD40_rbaf("");
								    }
								    if(detail.getD40_rwrs().equalsIgnoreCase("0") || detail.getD40_rwrs().equalsIgnoreCase("null")) {
								    	detail.setD40_rwrs("");
								    }
								    if(detail.getD40_rlss().equalsIgnoreCase("0") || detail.getD40_rlss().equalsIgnoreCase("null")) {
								    	detail.setD40_rlss("");
								    }
								    if(detail.getD40_rhaz().equalsIgnoreCase("0") || detail.getD40_rhaz().equalsIgnoreCase("null")) {
								    	detail.setD40_rhaz("");
								    }
								    if(detail.getD40_risp().equalsIgnoreCase("0") || detail.getD40_risp().equalsIgnoreCase("null")) {
								    	detail.setD40_risp("");
								    }

								    if(detail.getD40_rwcs().equalsIgnoreCase("0") || detail.getD40_rwcs().equalsIgnoreCase("null")) {
								    	detail.setD40_rwcs("");
								    }
								    
//								    d40_test.addCell(""+detail.getD40_rocf()+"");
//								    d40_test.addCell(""+detail.getD40_rwrs()+"");
//								    d40_test.addCell(""+detail.getD40_rbaf()+"");
//								    d40_test.addCell(""+detail.getD40_rlss()+"");
//								    d40_test.addCell(""+detail.getD40_rhaz()+"");
//								    d40_test.addCell(""+detail.getD40_risp()+"");
								    
									if(flagD40_1 == false) {
								    PdfPCell d40myCell = new PdfPCell(new Phrase(""+detail.getD40_rocf()+"", tableFont1));
								    d40_test.addCell(d40myCell);
									}
									if(flagD40_2 == false) {
								    PdfPCell d40myCell1 = new PdfPCell(new Phrase(""+detail.getD40_rbaf()+"", tableFont1));
								    d40_test.addCell(d40myCell1);
									}
									if(flagD40_3 == false) {
								    PdfPCell d40myCell2 = new PdfPCell(new Phrase(""+detail.getD40_rwrs()+"", tableFont1));
								    d40_test.addCell(d40myCell2);
									}
									if(flagD40_4 == false) {
								    PdfPCell d40myCell3 = new PdfPCell(new Phrase(""+detail.getD40_rlss()+"", tableFont1));
								    d40_test.addCell(d40myCell3);
									}
									if(flagD40_5 == false) {
								    PdfPCell d40myCell4 = new PdfPCell(new Phrase(""+detail.getD40_rhaz()+"", tableFont1));
								    d40_test.addCell(d40myCell4);
									}
									if(flagD40_6 == false) {
								    PdfPCell d40myCell5 = new PdfPCell(new Phrase(""+detail.getD40_risp()+"", tableFont1));
								    d40_test.addCell(d40myCell5); 
									}
									if(flagD40_7 == false) {
									    PdfPCell d40myCell6 = new PdfPCell(new Phrase(""+detail.getD40_rwcs()+"", tableFont1));
									    d40_test.addCell(d40myCell6); 
										}

								    
								    table.addCell(new PdfPCell(d40_test));
								    insertCell(d40_test, "" , Element.ALIGN_CENTER,color, 1, bf12);
								    insertCell(table, "" +detail.getTot_d40()+"" , Element.ALIGN_CENTER,color, 1, tableFont1);

								    PdfPTable R40_test = new PdfPTable(NoR40);
//								    R40_test.addCell("ROCF");
//								    R40_test.addCell("RBAF");
//								    R40_test.addCell("RWRS");
//								    R40_test.addCell("RLSS");
//								    R40_test.addCell("RHAZ");
//								    R40_test.addCell("RISP");
								    
   
								    
								    if(detail.getR40_rocf().equalsIgnoreCase("0") || detail.getR40_rocf().equalsIgnoreCase("null")) {
								    	detail.setR40_rocf("");
								    }
								    if(detail.getR40_rbaf().equalsIgnoreCase("0") || detail.getR40_rbaf().equalsIgnoreCase("null")) {
								    	detail.setR40_rbaf("");
								    }
								    if(detail.getR40_rwrs().equalsIgnoreCase("0") || detail.getR40_rwrs().equalsIgnoreCase("null")) {
								    	detail.setR40_rwrs("");
								    }
								    if(detail.getR40_rlss().equalsIgnoreCase("0") || detail.getR40_rlss().equalsIgnoreCase("null")) {
								    	detail.setR40_rlss("");
								    }
								    if(detail.getR40_rhaz().equalsIgnoreCase("0") || detail.getR40_rhaz().equalsIgnoreCase("null")) {
								    	detail.setR40_rhaz("");
								    }

								    if(detail.getR40_risp().equalsIgnoreCase("0") || detail.getR40_risp().equalsIgnoreCase("null")) {
								    	detail.setR40_risp("");
								    }
								    if(detail.getR40_rwcs().equalsIgnoreCase("0") || detail.getR40_rwcs().equalsIgnoreCase("null")) {
								    	detail.setR40_rwcs("");
								    }
								    if(detail.getR40_rrfr().equalsIgnoreCase("0") || detail.getR40_rrfr().equalsIgnoreCase("null")) {
								    	detail.setR40_rrfr("");
								    }
//								    R40_test.addCell(""+detail.getR40_rocf()+"");
//								    R40_test.addCell(""+detail.getR40_rwrs()+"");
//								    R40_test.addCell(""+detail.getR40_rbaf()+"");
//								    R40_test.addCell(""+detail.getR40_rlss()+"");
//								    R40_test.addCell(""+detail.getR40_rhaz()+"");
//								    R40_test.addCell(""+detail.getR40_risp()+"");

									if(flagR40_1 == false) {
								    PdfPCell R40myCell = new PdfPCell(new Phrase(""+detail.getR40_rocf()+"", tableFont1));
								    R40_test.addCell(R40myCell);
									}
									if(flagR40_2 == false) {
								    PdfPCell R40myCell1 = new PdfPCell(new Phrase(""+detail.getR40_rbaf()+"", tableFont1));
								    R40_test.addCell(R40myCell1);
									}
									if(flagR40_3 == false) {
								    PdfPCell R40myCell2 = new PdfPCell(new Phrase(""+detail.getR40_rwrs()+"", tableFont1));
								    R40_test.addCell(R40myCell2);
									}
									if(flagR40_4 == false) {
								    PdfPCell R40myCell3 = new PdfPCell(new Phrase(""+detail.getR40_rlss()+"", tableFont1));
								    R40_test.addCell(R40myCell3);
									}
									if(flagR40_5 == false) {
								    PdfPCell R40myCell4 = new PdfPCell(new Phrase(""+detail.getR40_rlss()+"", tableFont1));
								    R40_test.addCell(R40myCell4);
									}
									if(flagR40_6 == false) {
								    PdfPCell R40myCell5 = new PdfPCell(new Phrase(""+detail.getR40_risp()+"", tableFont1));
								    R40_test.addCell(R40myCell5); 
									}
									if(flagR40_7 == false) {
									    PdfPCell R40myCell6 = new PdfPCell(new Phrase(""+detail.getR40_rpcc()+"", tableFont1));
									    R40_test.addCell(R40myCell6); 
										}

									if(flagR40_8 == false) {
									    PdfPCell R40myCell6 = new PdfPCell(new Phrase(""+detail.getR40_rpti()+"", tableFont1));
									    R40_test.addCell(R40myCell6); 
										}

									if(flagR40_9 == false) {
									    PdfPCell R40myCell6 = new PdfPCell(new Phrase(""+detail.getR40_rwcs()+"", tableFont1));
									    R40_test.addCell(R40myCell6); 
										}
									if(flagR40_10 == false) {
									    PdfPCell R40myCell6 = new PdfPCell(new Phrase(""+detail.getR40_rrfr()+"", tableFont1));
									    R40_test.addCell(R40myCell6); 
										}

								    
								 /*   PdfPCell R40myCell = new PdfPCell(new Phrase(""+detail.getR40_rocf()+"", tableFont1));
								    R40_test.addCell(R40myCell);
								    PdfPCell R40myCell1 = new PdfPCell(new Phrase(""+detail.getR40_rwrs()+"", tableFont1));
								    R40_test.addCell(R40myCell1);
								    PdfPCell R40myCell2 = new PdfPCell(new Phrase(""+detail.getR40_rbaf()+"", tableFont1));
								    R40_test.addCell(R40myCell2);
								    PdfPCell R40myCell3 = new PdfPCell(new Phrase(""+detail.getR40_rlss()+"", tableFont1));
								    R40_test.addCell(R40myCell3);
								    PdfPCell R40myCell4 = new PdfPCell(new Phrase(""+detail.getR40_rlss()+"", tableFont1));
								    R40_test.addCell(R40myCell4);
								    PdfPCell R40myCell5 = new PdfPCell(new Phrase(""+detail.getR40_risp()+"", tableFont1));
								    R40_test.addCell(R40myCell5); */

								    table.addCell(new PdfPCell(R40_test));
								    insertCell(R40_test, "" , Element.ALIGN_CENTER,color, 1, bf12);
								    insertCell(table, "" +detail.getTot_r40()+"" , Element.ALIGN_CENTER,color, 1, tableFont1);

								    
								   i++;
							   }
//							   bean.setSuccess(true);
//								bean.setMessage("No data !");
		}else {
//			bean.setSuccess(false);
//			bean.setMessage("No data !");
//			throw new Exception("No data in MRG");
		}
							   paragraph.add(table);			
							   Paragraph paragraphNew = new Paragraph();
							   Paragraph paragraphNew1 = new Paragraph();
							   Paragraph paragraphNew2 = new Paragraph();
							   Paragraph paragraphNew3 = new Paragraph();
							   Paragraph paragraphNew4 = new Paragraph();
							   Paragraph paragraphNew5 = new Paragraph();
							   Paragraph paragraphNew6 = new Paragraph();
							   Paragraph paragraphNew7 = new Paragraph();
							   
							   paragraphNew7 = new Paragraph("Terms:");
							   
							   paragraphNew = new Paragraph("\u2022" + " "+ "BAF surcharge as per MGO / VLSFO will be applicable on all direct / through / CYFO /FICY shipments sailing basis monthly advisory.  ");

							   paragraphNew1 = new Paragraph("\u2022" +" "+  "Rates are subject to space availability\r\n" + 
							   		"");
							   paragraphNew2 = new Paragraph("\u2022" +" "+  "Rates quoted are in US Dollars.\r\n" + 
							   		"");
							   paragraphNew3 = new Paragraph("\u2022" +" "+  "Rate Validity: 3 Days from the date of customer's acceptance. If there is no acceptance from customer within 3 days from offer or       bookings are not placed within 5 days of offer, rates may differ.\r\n" + 
							   		"");
							   paragraphNew4 = new Paragraph("\u2022" +" "+  "HAZ Shipments are subject to obtaining VO's approval from POL to POT and POT to POD.\r\n" + 
							   		"");
							   paragraphNew5 = new Paragraph("\u2022" +" "+  "OOG surcharge: 100% on slot kills on Direct Service.\r\n" + 
							   		"");
							   paragraphNew6 = new Paragraph("\u2022" +" "+  "Flexi cargo acceptance is subject to OPS approval on brand and cargo. Rates to be offered at the time of booking for Direct Service\r\n" + 
							   		"");

							    document.add(paragraph);
							    
							    document.add(paragraphNew7);
							    paragraphNew.setFont(tableFont);
							    paragraphNew1.setFont(tableFont);
							    paragraphNew2.setFont(tableFont);
							    paragraphNew3.setFont(tableFont); 
							    paragraphNew4.setFont(tableFont);
							    paragraphNew5.setFont(tableFont);
							    paragraphNew6.setFont(tableFont);
							    document.add(paragraphNew);
							    document.add(paragraphNew1);
							    document.add(paragraphNew2);
							    document.add(paragraphNew3);
							    document.add(paragraphNew4);
							    document.add(paragraphNew5);
							    document.add(paragraphNew6);

//		}
							    
		         document.close();
		         writer.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public MrgResultBean searchList(MrgBean mrgBean) {
		// TODO Auto-generated method stub
		return exchangerateDAO.searchList(mrgBean);
	}

	@Override
	public MrgResultBean updateValidity(List<MrgBean> mrgBean) {
		// TODO Auto-generated method stub
		return exchangerateDAO.updateValidity(mrgBean);
	}



@Override
	public List<MrgBean> reviewlist(MrgBean bean) {
		// TODO Auto-generated method stub
		return exchangerateDAO.reviewlist(bean);
	}

@Override
	public List<MrgBean> unreviewlist() throws Exception {
		// TODO Auto-generated method stub
		return exchangerateDAO.unreviewlist();
	}
	
}
