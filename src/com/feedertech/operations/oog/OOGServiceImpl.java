package com.feedertech.operations.oog;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.loading.slotMessage.SlotMessageBean;
import com.feedertech.operations.loading.slotMessage.SlotMessageDAO;
import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;

@Service
public class OOGServiceImpl implements OOGService {

	@Autowired
	OOGDAO objBillOfLaddingDAO;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	CommonUtilityDAO commonUtilityDAO;
	

	@Autowired
	SlotMessageDAO objSlotMessageDAO;
	
	@Override
	public List<OOGBean> getDangerousGoodsList() {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getDangerousGoodsList();
	}



	@Override
	public OOGResultBean getAutoGenNo() {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getAutoGenNo();
	}



	@Override
	public OOGResultBean saveDG(OOGBean dgBean,HttpServletRequest request) {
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
	public OOGBean getdgDetail(int parseInt) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getdgDetail(parseInt);
	}



	@Override
	public OOGBean edit(Integer dgId) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.edit( dgId);
	}



	@Override
	public OOGResultBean updateDG(OOGBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.edit(dgBean,request);
	}



	@Override
	public OOGResultBean saveasDraftDG(OOGBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.saveasDraftDG(dgBean,request);
	}



	@Override
	public OOGResultBean updateasreq(OOGBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.updateasreq(dgBean,request) ;
	}



	@Override
	public String uploadFile(MultipartFile file) throws CustomException, IOException, Exception {
		return redExcelData(file.getInputStream(), file.getOriginalFilename(), file);
	}
	
	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}
	
	public String redExcelData(InputStream fileobj, String fileName, MultipartFile file) throws Exception {

		ArrayList<SlotMessageFileUploadBean> slotList = new ArrayList<>();
		String alertMsg = "";
		String quantityAlert = "";
		SlotMessageFileUploadBean objFileUploadBean = new SlotMessageFileUploadBean();
		boolean check = true;
		String sContainersCount = null;
		String serviceCompany=null;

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
				quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
				check = false;

			} else {

				Cell vessel = row.getCell((short) 1);
				if (vessel == null) {
					quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
					check = false;
				} else {
					if (objSlotMessageDAO.checkVessel(vessel.getStringCellValue().trim()) == 0) {
						quantityAlert += vessel.getStringCellValue() + " : Vessel is not available or wrong";
						check = false;
					} else {
						objFileUploadBean.setVessel(vessel.getStringCellValue().trim());
					}

				}
				if (objFileUploadBean.getVessel() == "") {
					quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
					check = false;
				}
			}

			if (check) {
				Row row1 = sheet.getRow(1);
				if (row1 == null) {
					quantityAlert = "Voyage is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell vessel = row.getCell((short) 1);
					Cell voyage = row1.getCell((short) 1);
					if (voyage == null) {
						quantityAlert = "Voyage is empty. Excel file cannot be uploaded.";
						check = false;

					} else {
						if (objSlotMessageDAO.checkVoyageVessel(vessel.getStringCellValue().trim(),voyage.getStringCellValue().trim()) == 0) {
							//quantityAlert += voyage.getStringCellValue() + " : Voyage is not available or wrong ";
							quantityAlert += "Combination of vessel and voyage is not available ";
							check = false;
						} else {
							objFileUploadBean.setVoyage(voyage.getStringCellValue().trim());
							serviceCompany=commonUtilityDAO.getserviceBasedLocation(objFileUploadBean.getVoyage());
						}

					}
					if (objFileUploadBean.getVoyage() == "") {
						quantityAlert = "Voyage is empty. Excel file cannot be uploaded.";
						check = false;
					}
				}
			}
//			if (check) {
//				Row row1 = sheet.getRow(2);
//				if (row1 == null) {
//					quantityAlert = "Sailing date is empty. Excel file cannot be uploaded.";
//					check = false;
//
//				} else {
//					Cell saildt = row1.getCell((short) 6);
//					if (saildt == null) {
//						quantityAlert = "Sailing date is empty. Excel file cannot be uploaded.";
//						check = false;
//
//					} else if (saildt.getCellType() == 0) {
//						 Date javaDate= DateUtil.getJavaDate(saildt.getNumericCellValue());
//					     //   System.out.println(new SimpleDateFormat("MM/dd/yyyy").format(javaDate));
//						objFileUploadBean.setSailDate(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(javaDate));
//
//					} else if (saildt.getCellType() == 3 || saildt.getCellType() == 4 || saildt.getCellType() == 5) {
//						quantityAlert = "Sailing date is empty. Excel file cannot be uploaded.";
//						check = false;
//
//					} else if (saildt.getCellType() == 1) {
//						try {
//							objFileUploadBean.setSailDate(saildt.getStringCellValue().trim());
//						} catch (Exception e) {
//							quantityAlert = "Sailing date is empty or wrong. Excel file cannot be uploaded.";
//							check = false;
//						}
//
//					}
//				
//				}
//			}
			List<SlotMessageBean> mloPortSlotList = new ArrayList<>();
			mloPortSlotList = objSlotMessageDAO.getMloPortSlotList();
			List  polList = objSlotMessageDAO.getPort(objFileUploadBean.getVoyage());

		//	if (check) {
				Row row2 = sheet.getRow(2);
		//		if (row2 == null) {
		//			quantityAlert = "Port name is empty. Excel file cannot be uploaded.";
			//		check = false;

			//	} else {
				Cell port = row2.getCell((short) 1);
			//		if (port == null) {
			//			quantityAlert = "Port name is empty. " + "Excel file cannot be uploaded.";
			//			check = false;
				//	} else {

			//			if (objSlotMessageDAO.checkPort(port.getStringCellValue().trim()) == 0) {
				//			quantityAlert += port.getStringCellValue() + " : Port code are not available or wrong ";
				//			check = false;
				//		} else {
				//			objFileUploadBean.setPort(port.getStringCellValue().trim());
							
						//	if(!polList.contains(port.getStringCellValue().trim())){
						//		quantityAlert += port.getStringCellValue() + " : Port Not present in voyage or system . " + "Excel file cannot be uploaded.";
						//		check = false;
						///	}
					//	}
				//	}
				//	if (objFileUploadBean.getPort() == "") {
				//		quantityAlert = "Port name is empty. " + "Excel file cannot be uploaded.";
				//		check = false;
				//	}
				//}
		//	}
			filePath = objFileUploadBean.getVoyage() + "_" + objFileUploadBean.getPort();
			List<String> containerNoList=new ArrayList<>();
			if (check) {
				boolean flag = true;
				int i = 5;
				loop1: while (flag) {

					Row rowNext = sheet.getRow(i);

					if (rowNext == null) {
						flag = false;
						// System.out.println("containerNo111=");
					} else if ((rowNext.getCell((short) 1) == null || rowNext.getCell((short) 1).getCellType() == 3)
							&& (rowNext.getCell((short) 3) == null || rowNext.getCell((short) 3).getCellType() == 3)
							&& (rowNext.getCell((short) 4) == null || rowNext.getCell((short) 4).getCellType() == 3)
							&& (rowNext.getCell((short) 6) == null || rowNext.getCell((short) 6).getCellType() == 3)
							&& (rowNext.getCell((short) 14) == null || rowNext.getCell((short) 14).getCellType() == 3)) {

						break loop1;

					} else {
						SlotMessageFileUploadBean objFileUploadBean2 = new SlotMessageFileUploadBean();

						Cell stowage = rowNext.getCell((short) 0); // 2cell
						// System.out.println("stowage.getCellType()=" +
						// stowage.getCellType());
						if (stowage == null || stowage.getCellType() == 3) {
							objFileUploadBean2.setStowage(0);
						} else if (stowage.getCellType() == 0) {
							objFileUploadBean2.setStowage((long) stowage.getNumericCellValue());

						} else if (stowage.getCellType() == 1) {

							try {
								objFileUploadBean2.setStowage(Double.parseDouble(stowage.getStringCellValue()));
							} catch (Exception e) {
								quantityAlert = "Stowage should be in numeric. " + "Excel file cannot be uploaded";
								break loop1;
							}

						} else if (stowage.getCellType() == 4 || stowage.getCellType() == 5) {
							objFileUploadBean2.setStowage(0);

						} else {
							quantityAlert = "Stowage should be in numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell containerNo = rowNext.getCell((short) 1);

						if (containerNo == null) {
							objFileUploadBean2.setContainerNo("");
							quantityAlert = "Container No should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (containerNo.getCellType() == 0) {
							objFileUploadBean2.setContainerNo(String.valueOf(containerNo.getNumericCellValue()));

						} else if (containerNo.getCellType() == 3 || containerNo.getCellType() == 4 || containerNo.getCellType() == 5) {
							objFileUploadBean2.setContainerNo("0");
							quantityAlert = "Container No should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (containerNo.getCellType() == 1) {
							objFileUploadBean2.setContainerNo(containerNo.getStringCellValue().trim());

						} else if (objFileUploadBean2.getContainerNo().equalsIgnoreCase("")) {
							quantityAlert = "Container No should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Container No should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

//						Cell size = rowNext.getCell((short) 2);
//						if (size == null) {
//							objFileUploadBean2.setSize("0");
//							quantityAlert = "Size should Not be in Empty. " + "Excel file cannot be uploaded";
//							break loop1;
//						} else if (size.getCellType() == 0) {
//							objFileUploadBean2.setSize(String.valueOf((int) (size.getNumericCellValue())));
//
//							if (!("20".equals(objFileUploadBean2.getSize())) && !("40".equals(objFileUploadBean2.getSize()))
//									&& !("45".equals(objFileUploadBean2.getSize()))) {
//								quantityAlert = "Size should be in  20/40/45. " + "Excel file cannot be uploaded";
//								break loop1;
//							}
//
//						} else if (size.getCellType() == 1) {
//							objFileUploadBean2.setSize((size.getStringCellValue().trim()));
//							if (!("20".equals(objFileUploadBean2.getSize())) && !("40".equals(objFileUploadBean2.getSize()))
//									&& !("45".equals(objFileUploadBean2.getSize()))) {
//								quantityAlert = "Size should be in  20/40/45. " + "Excel file cannot be uploaded";
//								break loop1;
//							}
//
//						} else if (size.getCellType() == 3 || size.getCellType() == 4 || size.getCellType() == 5) {
//							objFileUploadBean2.setSize("0");
//							quantityAlert = "Size should Not be in Empty. " + "Excel file cannot be uploaded";
//							break loop1;
//
//						} else if (objFileUploadBean2.getSize().equalsIgnoreCase("")) {
//							quantityAlert = "Size should Not be in Empty. " + "Excel file cannot be uploaded";
//							break loop1;
//						} else {
//							quantityAlert = "Size should be in  numeric." + "Excel file cannot be uploaded";
//							break loop1;
//						}
						objFileUploadBean2.setPod("AEJE1");
						objFileUploadBean2.setPol("OMSOH");
					//	Cell pol = rowNext.getCell((short) 3);
//						if (pol == null) {
//							objFileUploadBean2.setPol("");
//							quantityAlert = "POL should Not be in Empty. " + "Excel file cannot be uploaded";
//							break loop1;
//						} else if (pol.getCellType() == 1) {
//							if (objSlotMessageDAO.checkPort(pol.getStringCellValue().trim()) == 0) {
//								quantityAlert = pol.getStringCellValue() + " : POL Port code are not available or wrong ";
//								break loop1;
//							} else {
//								objFileUploadBean2.setPol(pol.getStringCellValue().trim());
//								
//								if(!polList.contains(pol.getStringCellValue().trim())){
//									quantityAlert += pol.getStringCellValue() + " : POL Not present in voyage or system . " + "Excel file cannot be uploaded.";
//									break loop1;
//								}
//							}
//						} else if (pol.getCellType() == 3 || pol.getCellType() == 4 || pol.getCellType() == 5) {
//							objFileUploadBean2.setPod("");
//							quantityAlert = "POL should Not be in Empty. " + "Excel file cannot be uploaded";
//							break loop1;
//						} else if (objFileUploadBean2.getPol().equalsIgnoreCase("")) {
//							quantityAlert = "POL should Not be in Empty. " + "Excel file cannot be uploaded";
//							break loop1;
//						} else {
//							quantityAlert = "POL should be in  Alpha code. " + "Excel file cannot be uploaded";
//							break loop1;
//						}
//
//						Cell pod = rowNext.getCell((short) 4);
//						if (pod == null) {
//							objFileUploadBean2.setPod("");
//							quantityAlert = "POD should Not be in Empty. " + "Excel file cannot be uploaded";
//							break loop1;
//						} else if (pod.getCellType() == 1) {
//
//							if (objSlotMessageDAO.checkPort(pod.getStringCellValue().trim()) == 0) {
//								quantityAlert = pod.getStringCellValue() + " : POD Port code are not available or wrong ";
//								break loop1;
//							} else {
//								objFileUploadBean2.setPod(pod.getStringCellValue().trim());
//								
//								if(!polList.contains(pod.getStringCellValue().trim())){
//									quantityAlert += pod.getStringCellValue() + " : POD Not present in voyage or system . " + "Excel file cannot be uploaded.";
//									break loop1;
//								}
//							}
//						} else if (pod.getCellType() == 3 || pod.getCellType() == 4 || pod.getCellType() == 5) {
//							objFileUploadBean2.setPod("");
//							quantityAlert = "POD should Not be in Empty. " + "Excel file cannot be uploaded";
//							break loop1;
//						} else if (objFileUploadBean2.getPod().equalsIgnoreCase("")) {
//							quantityAlert = "POD should Not be in Empty. " + "Excel file cannot be uploaded";
//							break loop1;
//						} else {
//							quantityAlert = "POD should be in  Alpha code. " + "Excel file cannot be uploaded";
//							break loop1;
//						}

						Cell weight = rowNext.getCell((short) 5);
						if (weight == null) {
							objFileUploadBean2.setWeight(0);

						} else if (weight.getCellType() == 0) {

							objFileUploadBean2.setWeight(weight.getNumericCellValue());

						} else if (weight.getCellType() == 3 || weight.getCellType() == 4 || weight.getCellType() == 5) {
							objFileUploadBean2.setWeight(0);

						} else if (weight.getCellType() == 1) {
							try {
								objFileUploadBean2.setWeight(Double.parseDouble(weight.getStringCellValue()));
							} catch (Exception e) {
								quantityAlert = "Weight should be in numeric. " + "Excel file cannot be uploaded";
								break loop1;
							}

						} else {
							quantityAlert = "Weight should be in numeric. " + "Excel file cannot be uploaded";
							break loop1;

						}
						
						if(CommonExcelUtils.checkEmptyString(serviceCompany).equals("C0003")){
							String weightResul=Double.toString(objFileUploadBean2.getWeight());
							int beforedecimal=weightResul.indexOf(".");
							if(beforedecimal > 2) {
								quantityAlert = "Weight should be in metric Tons(MT). " + "Excel file cannot be uploaded";
								break loop1;
							}
						}

						Cell mlo = rowNext.getCell((short) 6);
						if (mlo == null) {
							objFileUploadBean2.setMlo("");
						//	quantityAlert = "MLO should Not be in Empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (mlo.getCellType() == 1) {
							objFileUploadBean2.setMlo(mlo.getStringCellValue().trim());
						} 

						

						Cell contr_type = rowNext.getCell((short) 7);
						// System.out.println("Container type=" +
						// contr_type.getCellType() + "=" +
						// contr_type.getStringCellValue());
						if (contr_type == null) {
							objFileUploadBean2.setContainerType("");
							break loop1;
						} else if (contr_type.getCellType() == 0) {
							objFileUploadBean2.setContainerType(String.valueOf(contr_type.getNumericCellValue()));

						} else if (contr_type.getCellType() == 1) {
							if (contr_type.getStringCellValue() != null && !contr_type.getStringCellValue().trim().isEmpty()) {
								if (contr_type.getStringCellValue().trim().equalsIgnoreCase("FULL")
										|| contr_type.getStringCellValue().trim().equalsIgnoreCase("MT")) {
									objFileUploadBean2.setContainerType(contr_type.getStringCellValue().trim().toUpperCase());
								} 
							} 
						} 

						Cell clas = rowNext.getCell((short) 8);
						if (clas == null)
							objFileUploadBean2.setClas("");
						else if (clas.getCellType() == 0) {
							objFileUploadBean2.setClas(String.valueOf(clas.getNumericCellValue()));

						} else if (clas.getCellType() == 1) {
							objFileUploadBean2.setClas(clas.getStringCellValue().trim());
						} else if (clas.getCellType() == 3 || clas.getCellType() == 4 || clas.getCellType() == 5) {
							objFileUploadBean2.setClas("");

						} 

						Cell setting = rowNext.getCell((short) 9);
						if (setting == null)
							objFileUploadBean2.setSetting("");
						else if (setting.getCellType() == 0) {
							objFileUploadBean2.setSetting(String.valueOf(setting.getNumericCellValue()));

						} else if (setting.getCellType() == 1) {
							objFileUploadBean2.setSetting(setting.getStringCellValue().trim());
						} else if (setting.getCellType() == 3 || setting.getCellType() == 4 || setting.getCellType() == 5) {
							objFileUploadBean2.setSetting("");

						} else {
							break loop1;

						}

						Cell slotloss = rowNext.getCell((short) 10);
						if (slotloss == null)
							objFileUploadBean2.setSlotloss("");
						else if (slotloss.getCellType() == 0) {
							objFileUploadBean2.setSlotloss(String.valueOf(slotloss.getNumericCellValue()));

						} else if (slotloss.getCellType() == 1) {
							objFileUploadBean2.setSlotloss(slotloss.getStringCellValue().trim());
						} else if (slotloss.getCellType() == 3 || slotloss.getCellType() == 4 || slotloss.getCellType() == 5) {
							objFileUploadBean2.setSlotloss("");

						} else {
							break loop1;

						}

						Cell fpod = rowNext.getCell((short) 11);
						if (fpod == null) {
							objFileUploadBean2.setFpod("");
							break loop1;
						} else if (fpod.getCellType() == 1) {

							if (objSlotMessageDAO.checkPort(fpod.getStringCellValue().trim()) == 0) {
								break loop1;
							} else {
								objFileUploadBean2.setFpod(fpod.getStringCellValue().trim());
							}
						} else if (fpod.getCellType() == 3 || fpod.getCellType() == 4 || fpod.getCellType() == 5) {
							objFileUploadBean2.setFpod("");
							break loop1;
						}

						Cell remarks = rowNext.getCell((short) 12);

						if (remarks == null || remarks.getCellType() == 3)
							objFileUploadBean2.setRemarks("-");
						else if (remarks.getCellType() == 0) {
							objFileUploadBean2.setRemarks(String.valueOf(remarks.getNumericCellValue()));

						} else if (remarks.getCellType() == 1) {
							objFileUploadBean2.setRemarks(remarks.getStringCellValue().trim());
						} else {
							quantityAlert = "Remarks should be in Alpha Numeric. " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell Polseq = rowNext.getCell((short) 13);
						if (Polseq == null || Polseq.getCellType() == 3) {
							break loop1;
						} else if (Polseq.getCellType() == 0) {
							if (Polseq.getNumericCellValue() > 0) {
								objFileUploadBean2.setPolSeqNo(String.valueOf((int) Polseq.getNumericCellValue()));
								if ((objSlotMessageDAO.checkPortSeq(objFileUploadBean2.getPol(), (int) Polseq.getNumericCellValue(),
										objFileUploadBean.getVoyage())) == 0) {
									quantityAlert = "Invalid Pol seq  " + "Excel file cannot be uploaded";
									break loop1;
								}
							} else {
								break loop1;
							}
						} else if (Polseq.getCellType() == 1) {
							int polSeq = 0;
							try {
								polSeq = Integer.parseInt(Polseq.getStringCellValue());
							} catch (Exception e) {
								quantityAlert = "Pol seq should be Numeric. " + "Excel file cannot be uploaded";
								break loop1;
							}
							if (polSeq > 0) {
								objFileUploadBean2.setPolSeqNo(String.valueOf(polSeq));
								if ((objSlotMessageDAO.checkPortSeq(objFileUploadBean2.getPol(), polSeq, objFileUploadBean.getVoyage())) == 0) {
									quantityAlert = "Invalid Pol seq  " + "Excel file cannot be uploaded";
									break loop1;
								}
							} else {
								quantityAlert = "Pol Seq should Not be in Empty or Zero. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} else if (objFileUploadBean2.getPolSeqNo().equalsIgnoreCase("")) {
							quantityAlert = "Pol Seq should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Pol seq should be Numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}
						
						/*
						 * Container no. validation
						 */
						
						if(i==5){
						containerNoList=objSlotMessageDAO.getContainerNoList(objFileUploadBean.getVoyage(), objFileUploadBean2.getPol(), Integer.parseInt(objFileUploadBean2.getPolSeqNo()));
						
						System.out.println("Container no list size: "+containerNoList.size());
						}
						 
						if(containerNoList.contains(objFileUploadBean2.getContainerNo().trim())){
							quantityAlert = "Row:"+ (rowNext.getRowNum()+1)+" Container No.: "+ objFileUploadBean2.getContainerNo()+" already uploaded for Voyage: "+objFileUploadBean.getVoyage()+", POL : "+objFileUploadBean2.getPol()+" and POL Seq : " +objFileUploadBean2.getPolSeqNo()+ ". Excel file cannot be uploaded.";
							break loop1;
						}

						Cell slot = rowNext.getCell((short) 14);
						if (slot == null || slot.getCellType() == 3) {
							// objFileUploadBean2.setSlot("");
							break loop1;
						} else if (slot.getCellType() == 1) {

							if (objSlotMessageDAO.checkSlot(slot.getStringCellValue().trim()) == 0) {
								break loop1;
							} else {
								objFileUploadBean2.setSlot(slot.getStringCellValue().trim());
							}

						} 
						
						Cell subSlot = rowNext.getCell((short) 15);
						if (subSlot == null || subSlot.getCellType() == 3) {
							quantityAlert = "Sub Slot should Not be in Empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (subSlot.getCellType() == 1) {
							if (objSlotMessageDAO.checkSubSlot(subSlot.getStringCellValue().trim()) == 0) {
								quantityAlert = subSlot.getStringCellValue() + " : Sub Slot is not available or wrong ";
								break loop1;
							} else {
								objFileUploadBean2.setSubSlot(subSlot.getStringCellValue().trim());
							}

						} 
						Cell stack = rowNext.getCell((short) 16);
						if (stack == null || stack.getCellType() == 3) {

							if (objFileUploadBean2.getPol().trim().matches("AEJE1|AEJE2|AEJE3|AEJE4")) {
								quantityAlert = "Stack Name should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							} else {
								objFileUploadBean2.setStack(null);
							}
						} else if (stack.getCellType() == 1) {
							if(stack.getStringCellValue().trim().equals("")){
							objFileUploadBean2.setStack(null);
							}else{
								objFileUploadBean2.setStack((stack.getStringCellValue()).trim().toUpperCase());
							}
						} else {
							quantityAlert = "Stack should be Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}
						 
						
							 
						
						
						Cell vgm = rowNext.getCell((short) 17);
						if (vgm == null){
							quantityAlert = "VGM should not be empty. " + "Excel file cannot be uploaded";
							break loop1;
						}else if (vgm.getCellType() == 0) {
							objFileUploadBean2.setVgm(String.valueOf(vgm.getNumericCellValue()));

						} else if (vgm.getCellType() == 1) {
							objFileUploadBean2.setVgm(vgm.getStringCellValue().trim());
						} else {
							quantityAlert = "VGM value is wrong.  " + "Excel file cannot be uploaded";
							break loop1;

						}
						
						Cell signingParty = rowNext.getCell((short) 18);
						if (signingParty == null){
							objFileUploadBean2.setSigningParty(null);
						}else if (signingParty.getCellType() == 0) {
							objFileUploadBean2.setSigningParty(String.valueOf(signingParty.getNumericCellValue()));

						} else if (signingParty.getCellType() == 1) {
							objFileUploadBean2.setSigningParty(signingParty.getStringCellValue().trim());
						} else if (signingParty.getCellType() == 3 || signingParty.getCellType() == 4 || signingParty.getCellType() == 5) {
							objFileUploadBean2.setSigningParty(null);
						} else {
							quantityAlert = "Signing party value is wrong.  " + "Excel file cannot be uploaded";
							break loop1;
						}
						
						Cell weightMethod = rowNext.getCell((short) 19);
						if (weightMethod == null){
							objFileUploadBean2.setWeightMethod(null);
						}else if (weightMethod.getCellType() == 0) {
							objFileUploadBean2.setWeightMethod(String.valueOf(weightMethod.getNumericCellValue()));

						} else if (weightMethod.getCellType() == 1) {
							objFileUploadBean2.setWeightMethod(weightMethod.getStringCellValue().trim());
						} else if (weightMethod.getCellType() == 3 || weightMethod.getCellType() == 4 || weightMethod.getCellType() == 5) {
							objFileUploadBean2.setWeightMethod(null);
						} else {
							quantityAlert = "Weight Method value is wrong.  " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell refNo = rowNext.getCell((short) 20);
						if (refNo == null){
							objFileUploadBean2.setRefNumber(null);
						}else if (refNo.getCellType() == 0) {
							objFileUploadBean2.setRefNumber(String.valueOf(refNo.getNumericCellValue()));

						} else if (refNo.getCellType() == 1) {
							objFileUploadBean2.setRefNumber(refNo.getStringCellValue().trim());
						} else if (refNo.getCellType() == 3 || refNo.getCellType() == 4 || refNo.getCellType() == 5) {
							objFileUploadBean2.setRefNumber(null);
						} else {
							quantityAlert = "Ref. Number value is wrong.  " + "Excel file cannot be uploaded";
							break loop1;

						}
						
						Cell shipmentterms = rowNext.getCell((short) 21);
						if (shipmentterms == null){
							objFileUploadBean2.setRefNumber(null);
						}else if (shipmentterms.getCellType() == 0) {
							objFileUploadBean2.setShipmentterm(String.valueOf(shipmentterms.getNumericCellValue()));

						} else if (shipmentterms.getCellType() == 1) {
							objFileUploadBean2.setShipmentterm(shipmentterms.getStringCellValue().trim());
						} else if (shipmentterms.getCellType() == 3 || shipmentterms.getCellType() == 4 || shipmentterms.getCellType() == 5) {
							objFileUploadBean2.setShipmentterm(null);
						}  
						
						if((CommonUtil.returnEmptyForNull(objFileUploadBean2.getStack()).equalsIgnoreCase("MARSALINER") || CommonUtil.returnEmptyForNull(objFileUploadBean2.getStack()).equalsIgnoreCase("TASS") || CommonUtil.returnEmptyForNull(objFileUploadBean2.getStack()).equalsIgnoreCase("VERESK")) && CommonUtil.returnEmptyForNull(objFileUploadBean2.getShipmentterm()).isEmpty()){
							quantityAlert = "Row:"+ (rowNext.getRowNum()+1)+" Please add shipment terms Ex:TBL,CYFO etc.";

							break loop1;
						}
						if(objFileUploadBean2.getStack()!=null && !objFileUploadBean2.getStack().isEmpty()&& (objFileUploadBean2.getStack().equalsIgnoreCase("MARSALINER") || objFileUploadBean2.getStack().equalsIgnoreCase("TASS") || objFileUploadBean2.getStack().equalsIgnoreCase("VERESK"))
								&& (CommonUtil.returnEmptyForNull(objFileUploadBean2.getShipmentterm()).toUpperCase().equals("CYFO") || CommonUtil.returnEmptyForNull(objFileUploadBean2.getShipmentterm()).toUpperCase().equals("TBL"))){
							List<String> transContNoList=new ArrayList<>();
							transContNoList=objSlotMessageDAO.getTransContainerNoList(objFileUploadBean.getVoyage(), objFileUploadBean2.getPol(),objFileUploadBean2.getFpod(), objFileUploadBean2.getMlo());
							if(transContNoList!=null && transContNoList.size()>0){						
							if(!transContNoList.contains(objFileUploadBean2.getContainerNo().trim())){
								quantityAlert = "Row:"+ (rowNext.getRowNum()+1)+" Container No.: "+ objFileUploadBean2.getContainerNo()+"  Not available in T/s Discharge Load. Excel file cannot be uploaded.";
								break loop1;
							}
							
							}
							}
						/*
						 * boolean isCustomerSlotExist = false; for
						 * (SlotMessageBean objSlotMessageBean :
						 * mloPortSlotList) { if (!isCustomerSlotExist) { if
						 * (objSlotMessageBean
						 * .getMloIsoCode().equals(objFileUploadBean2.getMlo()))
						 * { if (objSlotMessageBean.getPortIsoCode().equals(
						 * objFileUploadBean2.getPol())) { if
						 * (objSlotMessageBean
						 * .getSlot().equals(objFileUploadBean2.getSlot())) {
						 * isCustomerSlotExist = true;
						 * 
						 * } } } }
						 * 
						 * } if (isCustomerSlotExist) {
						 * slotList.add(objFileUploadBean2); } else {
						 * quantityAlert =
						 * "Customer Slot mapping not present in system for " +
						 * objFileUploadBean2.getMlo() + " - " +
						 * objFileUploadBean2.getPol() + " - " +
						 * objFileUploadBean2.getSlot() +
						 * " .Excel cannot be Uploaded"; break loop1; }
						 */

						slotList.add(objFileUploadBean2);
					}
					i++;
					sContainersCount = Integer.toString(i - 5);
				}
				if (quantityAlert == null || "".equals(quantityAlert)) {
					 fileWrite(file, filePath, fileExtn);
				 	alertMsg = objBillOfLaddingDAO.uploadFile(slotList, objFileUploadBean);
					if (alertMsg.contains("uploaded successfully!")) {
						alertMsg = alertMsg;
					} else {
						alertMsg = quantityAlert;
					}
				} else {
					alertMsg = quantityAlert;
				}
			} else {
				alertMsg = quantityAlert;
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

		return alertMsg;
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
		String alertMsg = "";
		String quantityAlert = "";
		OOGBean objFileUploadBean1 = new OOGBean();

		List<OOGBean> OOGBeanList = new ArrayList<>();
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
				OOGBean objFileUploadBean = new OOGBean();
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
				objFileUploadBean.setBookingRefNo(lineOperator.getStringCellValue());
				cellCount++;
				
				
				Cell boxOperator = row1.getCell((short) cellCount);
				objFileUploadBean.setCargoDtl(boxOperator.getStringCellValue());
				cellCount++;
				
				Cell bookingNo = row1.getCell((short) cellCount);
				objFileUploadBean.setContainerType(bookingNo.getStringCellValue());
				cellCount++;
				
				Cell approvalRefNo = row1.getCell((short) cellCount);
				objFileUploadBean.setNoOfContainers(approvalRefNo.getNumericCellValue());
				cellCount++;
				
				Cell pol = row1.getCell((short) cellCount);
				objFileUploadBean.setPol(pol.getStringCellValue());
				cellCount++;
				
				Cell pod = row1.getCell((short) cellCount);
				objFileUploadBean.setPod(pod.getStringCellValue());
				cellCount++;
				
				Cell count = row1.getCell((short) cellCount);
				objFileUploadBean.setLength(count.getNumericCellValue());
				cellCount++;
				
				Cell imo = row1.getCell((short) cellCount);
				objFileUploadBean.setWidth(imo.getNumericCellValue());
				cellCount++;
				
				Cell unno = row1.getCell((short) cellCount);
				objFileUploadBean.setHeight(unno.getNumericCellValue());
				cellCount++;
				
				Cell pg = row1.getCell((short) cellCount);
				objFileUploadBean.setOverLength(pg.getNumericCellValue());
				cellCount++;
				
				Cell ltq = row1.getCell((short) cellCount);
				objFileUploadBean.setOverWidth(ltq.getNumericCellValue());
				cellCount++;
				
				Cell mp = row1.getCell((short) cellCount);
				objFileUploadBean.setOverHeight(mp.getNumericCellValue());
				cellCount++;
				
				Cell netWeight = row1.getCell((short) cellCount);
				objFileUploadBean.setNetWeight(netWeight.getNumericCellValue());
				cellCount++;
				
				OOGBeanList.add(objFileUploadBean);
				}
				
			 alertMsg=objBillOfLaddingDAO.saveDGRecordUpload(OOGBeanList);
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return alertMsg;
	}



	@Override
	public List<OOGBean> getdetaillist(String voyage,String status) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getdetaillist(voyage,status);
	}



	@Override
	public OOGResultBean bulkApprove(List<OOGBean> dgBean) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.bulkApprove(dgBean);
	}



	@Override
	public OOGResultBean bulkApproveReject(List<OOGBean> dgBean) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.bulkApproveReject(dgBean);
	}
	
}
