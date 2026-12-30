package com.feedertech.operations.loading.tsslotMessage;

import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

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

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

@Service
public class TsSlotMessageServiceImpl implements TsSlotMessageService {

	@Autowired
	TsSlotMessageDAO objtsSlotMessageDAO;

	@Override
	public List<SelectivityBean> getmloList() throws Exception {
		return objtsSlotMessageDAO.getmloList();
	}

	@Override
	public List<SelectivityBean> getVesselList() throws Exception {
		return objtsSlotMessageDAO.getVesselList();
	}

	@Override
	public List<SelectivityBean> getVoyageList(String vesselCode) throws Exception {
		return objtsSlotMessageDAO.getVoyageList(vesselCode);
	}

	@Override
	public List<SelectivityBean> getPolList(String voyageId, boolean isAgent, String portList) throws Exception {
		return objtsSlotMessageDAO.getPolList(voyageId, isAgent, portList);
	}

	@Override
	public List<SelectivityBean> getpodList(String voyageId, boolean isAgent, String portList) throws Exception {
		return objtsSlotMessageDAO.getpodList(voyageId, isAgent, portList);
	}

	@Override
	public List<TsSlotMessageDtl> getFilteredSlotMessageList(TsSlotMessageDtlBean slotMessageBean) {
		return objtsSlotMessageDAO.getFilteredSlotMessageList(slotMessageBean);
	}

	@Override
	public String bulkDeleteSlotMessage(String userId, List<TsSlotMessageDtl> lSlotMessageBean) {
		return objtsSlotMessageDAO.bulkDeleteSlotMessage(userId, lSlotMessageBean);
	}

	@Override
	public List<TsSlotMessageDtl> getExportExcelList(TsSlotMessageDtlBean slotMessageBean) {
		return objtsSlotMessageDAO.getExportExcelList(slotMessageBean);
	}

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}

	@Override
	public String uploadFile(MultipartFile file) {
		String alert = "";
		ArrayList detailList = new ArrayList();

		ArrayList detailList1 = new ArrayList();
		try {
			String quantityAlert = "";
			boolean check = true;
			InputStream myxls = file.getInputStream();
			String fileExtn = GetFileExtension(file.getOriginalFilename());
			org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
			// workBook
			// org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
			// WorkBook
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
								// WorkBook

			TsSlotMessageBean slotmsg = new TsSlotMessageBean();
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_xssf = new HSSFWorkbook(fs);

				sheet = wb_xssf.getSheetAt(0);
			}
			Row row1 = sheet.getRow(0);

			if (row1 == null) {
				quantityAlert = "Line code is empty. Excel file cannot be uploaded.";
				check = false;

			} else {
				// code added on 9.1.2015
				Cell Linecode = row1.getCell((short) 1);
				if (Linecode == null) {
					quantityAlert = "Line code is empty. Excel file cannot be uploaded.";
					check = false;

				} else {

					if ("MARSALINER".equals(Linecode.getStringCellValue()) ||  "TGX".equals(Linecode.getStringCellValue()) ||  "TASS".equals(Linecode.getStringCellValue())) {
						slotmsg.setLineCode(Linecode.getStringCellValue().trim());
					} else {
						quantityAlert = "Line code must be MARSALINER, TASS or TGX(only for these ports KWSWK,SADMM,BHBAH,ADANI,IMICT,IJNPT,GTI,NSIGT,NSICT,BMCT,ICT,UQR,BMT,IQBGT,IQSJ,INHZA in TGX). Excel file cannot be uploaded.";
						check = false;
					}

				}
				// end
			}

			if (check) {
				Row row2 = sheet.getRow(1);
				if (row2 == null) {
					quantityAlert = "Voyage Agent Code. Excel file cannot be uploaded.";
					check = false;

				} else {
					// code added on 9.1.2015

					Cell VoyageAgentCode = row2.getCell((short) 1);
					if (VoyageAgentCode == null) {
						quantityAlert = "Voyage Agent Code is empty. Excel file cannot be uploaded.";
						check = false;

					} else {

						long Agentcode = (long) VoyageAgentCode.getNumericCellValue();
						if (Agentcode == 19447) {
							slotmsg.setVoyAgentCode(Long.toString(Agentcode).trim());
						} else {
							quantityAlert = "VOYAGE AGENT CODE must be 19447 . Excel file cannot be uploaded.";
							check = false;
						}
					}
					// end

				}

			}

			if (check) {
				Row row3 = sheet.getRow(2);
				if (row3 == null) {
					quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell Vessel = row3.getCell((short) 1);
					if (Vessel == null) {
						quantityAlert = "Vessel name is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						// long vessel =(long) Vessel.getNumericCellValue();

						if (objtsSlotMessageDAO.checkVessel(Vessel.getStringCellValue().trim()) == 0) {
							quantityAlert += Vessel.getStringCellValue() + " : Vessel is not available or wrong ";
							check = false;

						} else {
							slotmsg.setVessel(objtsSlotMessageDAO.getVesselCode(Vessel.getStringCellValue().trim()));
						}

					}

				}

			}
			if (check) {
				Row row4 = sheet.getRow(3);
				if (row4 == null) {
					quantityAlert = "AgentVoyageNumber is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell AgentVoyageNumber = row4.getCell((short) 1);
					if (AgentVoyageNumber == null) {
						quantityAlert = "Agent Voyage Number is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						// long voyNumber =(long)
						// AgentVoyageNumber.getNumericCellValue();

						if (objtsSlotMessageDAO.checkVoyage(AgentVoyageNumber.getStringCellValue().trim()) == 0) {
							quantityAlert += AgentVoyageNumber.getStringCellValue() + " : Voyage is not available or wrong ";
							check = false;

						} else {
							slotmsg.setAgentVoyageNumber(AgentVoyageNumber.getStringCellValue().trim());
						}

					}

				}

			}
			if (check) {
				Row row5 = sheet.getRow(4);
				if (row5 == null) {
					quantityAlert = "Port is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell Port = row5.getCell((short) 1);
					if (Port == null) {
						quantityAlert = "Port is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						// long port = (long)Port.getNumericCellValue();
						// slotmsg.setPort(Long.toString(port));
						if (objtsSlotMessageDAO.checkPort(Port.getStringCellValue().trim()) == 0) {
							quantityAlert = Port.getStringCellValue() + " : Port code are not available or wrong ";
							check = false;

						} else {
							slotmsg.setPort(Port.getStringCellValue().trim());
						}

					}

				}

			}
			if (check) {
				Row row6 = sheet.getRow(5);
				if (row6 == null) {
					quantityAlert = "Sailing date empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell sailingDate = row6.getCell((short) 1);
					if (sailingDate == null) {
						quantityAlert = "sailingDate is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						try{
							java.util.Date saildate = sailingDate.getDateCellValue();
							String DateNo = new SimpleDateFormat("DD").format(saildate);
							String Month = new SimpleDateFormat("MMM").format(saildate);
							String Year = new SimpleDateFormat("yyyy").format(saildate);
							String todaydate = null;
							int Date = saildate.getDate();
							System.out.println("Date =" + Date);
							if (Date < 10)
								todaydate = "0" + Date;
							else
								todaydate = "" + Date;
							String Saildate = "" + todaydate + "-" + Month + "-" + Year;
	
							slotmsg.setSailingDate(Saildate);
						}catch(Exception e){
							quantityAlert = "Sailing date format is invalid.Date format should be (dd/mm/yyyy)";
							check = false;
						}

					}

				}

			}
			if (check) {
				Row row7 = sheet.getRow(6);
				if (row7 == null) {
					quantityAlert = "Rotation Number empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell rotationNo = row7.getCell((short) 1);
					if (rotationNo == null) {
						quantityAlert = "rotationNo is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						long rotNo = (long) rotationNo.getNumericCellValue();
						slotmsg.setRotationNo(Long.toString(rotNo));

					}

				}

			}

			if (check) {
				Row row8 = sheet.getRow(7);
				if (row8 == null) {
					quantityAlert = "Message Type empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell messageType = row8.getCell((short) 1);
					if (messageType == null) {
						quantityAlert = "messageType is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {

						slotmsg.setMessageType(messageType.getStringCellValue());
					}

				}

			}
			if (check) {
				Row row9 = sheet.getRow(8);
				if (row9 == null) {
					quantityAlert = "No of Instalment empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell NumberofInstall = row9.getCell((short) 1);
					if (NumberofInstall == null) {
						quantityAlert = "No of Instalment is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						long NoofInstall = (long) NumberofInstall.getNumericCellValue();
						System.out.println("Messagetype=" + NoofInstall);
						slotmsg.setNumberofInstall(Long.toString(NoofInstall));

					}
				}

			}
			if (check) {
				boolean flag = true;
				int i = 13;
				loop1: while (flag) {

					TsSlotMessageDtl slotmsgdtl = new TsSlotMessageDtl();
					Row rowNext = sheet.getRow(i);

					if (rowNext == null) {
						System.out.print("Row is Empty");
						flag = false;

					} else if (rowNext.getCell((short) 1) == null || rowNext.getCell((short) 1).getCellType() == 3) {
						break loop1;

					} else {
						// Cell bay = rowNext.getCell((short) 0);
						// if (bay == null)
						// slotmsgdtl.setSl_no(0);
						// else
						// slotmsgdtl.setSl_no(
						// (int) bay.getNumericCellValue());

						Cell BillLoadingNo = rowNext.getCell((short) 0);
						// 2cell
						try {
							if (BillLoadingNo == null)
								quantityAlert = "Bill of loading number is Empty. Excel file cannot be uploaded.";

							else if (BillLoadingNo.getCellType() == 0) {
								try {
									slotmsgdtl.setBillLoadingNo(BillLoadingNo.getStringCellValue());
									System.out.println("BillLoading No :" + BillLoadingNo.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										System.out.println("Exception of the billofloading =" + ex);
										long bolNo = (long) BillLoadingNo.getNumericCellValue();
										slotmsgdtl.setBillLoadingNo(Long.toString(bolNo));

									}
								}

							}

							else if (BillLoadingNo.getCellType() == 1) {
								try {
									slotmsgdtl.setBillLoadingNo(BillLoadingNo.getStringCellValue().trim());
									System.out.println("BillLoading No :" + BillLoadingNo.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										System.out.println("Exception of the billofloading =" + ex);
										long bolNo = (long) BillLoadingNo.getNumericCellValue();
										slotmsgdtl.setBillLoadingNo(Long.toString(bolNo).trim());

									}
								}

							} else if (BillLoadingNo.getCellType() == 2) {
								try {
									slotmsgdtl.setBillLoadingNo(BillLoadingNo.getStringCellValue().trim());
									System.out.println("BillLoading No :" + BillLoadingNo.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										System.out.println("Exception of the billofloading =" + ex);
										long bolNo = (long) BillLoadingNo.getNumericCellValue();
										slotmsgdtl.setBillLoadingNo(Long.toString(bolNo).trim());

									}
								}

							}

							else if (BillLoadingNo.getCellType() == 3 || BillLoadingNo.getCellType() == 4 || BillLoadingNo.getCellType() == 5) {
								slotmsgdtl.setBillLoadingNo("");

							} else {
								quantityAlert = "BillLoadingNo should be in String. " + "Excel file cannot be uploaded";
								break loop1;

							}
						} catch (Exception ex) {
							quantityAlert = "BillLoadingNo should be in String Excel file cannot be uploaded";
							System.out.println("Exception of the billofloading =" + ex);
						}

						// ************************//
						Cell PartneringLine = rowNext.getCell((short) 1);
						try {
							if (PartneringLine == null)
								slotmsgdtl.setPartneringLine("");
							else if (PartneringLine.getCellType() == 1) {
								slotmsgdtl.setPartneringLine(PartneringLine.getStringCellValue());
								System.out.println("PartneringLine= " + PartneringLine.getStringCellValue());

							} else if (PartneringLine.getCellType() == 2) {
								slotmsgdtl.setPartneringLine(PartneringLine.getStringCellValue());

							} else if (PartneringLine.getCellType() == 3 || PartneringLine.getCellType() == 4 || PartneringLine.getCellType() == 5) {
								slotmsgdtl.setPartneringLine("");

							} else {
								quantityAlert = "PartneringLine should be in Alpha numeric. " + "Excel file cannot be uploaded";
								slotmsgdtl.setPartneringLine("");
								break loop1;

							}
						} catch (Exception ex) {
							quantityAlert = "PartneringLine should be in Alpha numeric. " + "Excel file cannot be uploaded";
						}

						Cell PartneringAgentCode = rowNext.getCell((short) 2);
						try {
							if (PartneringAgentCode == null)
								slotmsgdtl.setPartneringAgentCode("");
							else if (PartneringAgentCode.getCellType() == 0) {
								try {
									slotmsgdtl.setPartneringAgentCode(PartneringAgentCode.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										long partnercode = (long) PartneringAgentCode.getNumericCellValue();
										slotmsgdtl.setPartneringAgentCode(Long.toString(partnercode));
									}
								}

							} else if (PartneringAgentCode.getCellType() == 1) {
								try {
									slotmsgdtl.setPartneringAgentCode(PartneringAgentCode.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										long partnercode = (long) PartneringAgentCode.getNumericCellValue();
										slotmsgdtl.setPartneringAgentCode(Long.toString(partnercode));
									}
								}

							} else if (PartneringAgentCode.getCellType() == 3 || PartneringAgentCode.getCellType() == 4
									|| PartneringAgentCode.getCellType() == 5) {
								slotmsgdtl.setPartneringAgentCode("");

							} else if (PartneringAgentCode.getCellType() == 2) {
								try {
									slotmsgdtl.setPartneringAgentCode(PartneringAgentCode.getStringCellValue().trim());
								} catch (Exception ex) {
									if (ex != null) {
										long partnercode = (long) PartneringAgentCode.getNumericCellValue();
										slotmsgdtl.setPartneringAgentCode(Long.toString(partnercode));
									}
								}

							} else {
								quantityAlert = "PartneringAgentCode should be in Alpha numeric or String. " + "Excel file cannot be uploaded";
								// slotmsgdtl.setPartneringAgentCode("");
								break loop1;

							}
						} catch (Exception ex) {
							quantityAlert = "PartneringAgentCode should be in Alpha numeric. " + "Excel file cannot be uploaded";
						}
						Cell polorgin = rowNext.getCell((short) 3);
						try {
							Cell Linecode = row1.getCell((short) 1);
							if ("TGX".equals(Linecode.getStringCellValue())) {
							if (polorgin == null) {
								quantityAlert = "port code of orgin is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (polorgin.getCellType() == 1) {

								if (objtsSlotMessageDAO.checkPort(polorgin.getStringCellValue().trim()) == 0) {
									quantityAlert = polorgin.getStringCellValue() + " : Port code of orgin are not available or wrong ";
									check = false;
									break loop1;
								} else {
									if ("KWSWK".equals(polorgin.getStringCellValue()) || "SADMM".equals(polorgin.getStringCellValue()) || "BHBAH".equals(polorgin.getStringCellValue())
											 || "ADANI".equals(polorgin.getStringCellValue()) || "IMICT".equals(polorgin.getStringCellValue())  || "IJNPT".equals(polorgin.getStringCellValue())
											 || "GTI".equals(polorgin.getStringCellValue())   || "NSIGT".equals(polorgin.getStringCellValue()) || "NSICT".equals(polorgin.getStringCellValue())
											 || "BMCT".equals(polorgin.getStringCellValue())  || "ICT".equals(polorgin.getStringCellValue())   || "UQR".equals(polorgin.getStringCellValue())
											 || "BMT".equals(polorgin.getStringCellValue())   || "IQBGT".equals(polorgin.getStringCellValue()) || "IQSJ".equals(polorgin.getStringCellValue())
											 || "INHZA".equals(polorgin.getStringCellValue())) 
											{
										slotmsgdtl.setPolorgin(polorgin.getStringCellValue().trim());
											}
											else {
												quantityAlert = polorgin.getStringCellValue() + " : Port code of orgin, but line code is " + Linecode +". Please check the POL and Line Code.";
												check = false;
												break loop1;
											}
									}

							} else if (polorgin.getCellType() == 3 || polorgin.getCellType() == 4 || polorgin.getCellType() == 5) {
								slotmsgdtl.setPolorgin("");
								quantityAlert = "port code of orgin is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "POL-Origin should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						}
						else{

							if (polorgin == null) {
								quantityAlert = "port code of orgin is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (polorgin.getCellType() == 1) {

								if (objtsSlotMessageDAO.checkPort(polorgin.getStringCellValue().trim()) == 0) {
									quantityAlert = polorgin.getStringCellValue() + " : Port code of orgin are not available or wrong ";
									check = false;
									break loop1;
								} else {
									slotmsgdtl.setPolorgin(polorgin.getStringCellValue().trim());
								}

							} else if (polorgin.getCellType() == 3 || polorgin.getCellType() == 4 || polorgin.getCellType() == 5) {
								slotmsgdtl.setPolorgin("");
								quantityAlert = "port code of orgin is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "POL-Origin should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						
						}
							
						} catch (Exception ex) {
							quantityAlert = "POL-Origin should be in string or alphanumeric. " + "Excel file cannot be uploaded";

						}
						// ************************//

						// 4th cell
						Cell polloading = rowNext.getCell((short) 4);
						try {
							if (polloading == null) {
								quantityAlert = "port code of loading is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (polloading.getCellType() == 1) {
								if (objtsSlotMessageDAO.checkPort(polloading.getStringCellValue().trim()) == 0) {
									quantityAlert = polloading.getStringCellValue() + " : Port code of loading are not available or wrong ";
									check = false;
									break loop1;
								} else {
									slotmsgdtl.setPolloading(polloading.getStringCellValue().trim());
								}

							} else if (polloading.getCellType() == 3 || polloading.getCellType() == 4 || polloading.getCellType() == 5) {
								slotmsgdtl.setPolloading("");
								quantityAlert = "port code of loading is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "Port code of loading should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "POL-Loading should be in string or alphanumeric. " + "Excel file cannot be uploaded";
						}
						// 5th cell
						Cell pod = rowNext.getCell((short) 5);
						try {
							if (pod == null) {
								quantityAlert = "port code of discharge is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (pod.getCellType() == 1 || pod.getCellType() == 2) {
								if (objtsSlotMessageDAO.checkPort(pod.getStringCellValue().trim()) == 0) {
									quantityAlert = pod.getStringCellValue() + " : Port code of discharge are not available or wrong ";
									check = false;
									break loop1;
								} else {
									slotmsgdtl.setPod(pod.getStringCellValue().trim());
								}

							} else if (pod.getCellType() == 3 || pod.getCellType() == 4 || pod.getCellType() == 5) {
								slotmsgdtl.setPod("");
								quantityAlert = "port code of discharge is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "Port code of discharge should be in  Alpha code. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Port code of discharge should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						// ************************//
						// 6th cell
						Cell fpod = rowNext.getCell((short) 6);
						try {
							if (fpod == null) {
								quantityAlert = "port of destination is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (fpod.getCellType() == 1 || fpod.getCellType() == 2) {
								if (objtsSlotMessageDAO.checkPort(fpod.getStringCellValue().trim()) == 0) {
									quantityAlert = fpod.getStringCellValue() + " : Port code of destination are not available or wrong ";
									break loop1;
								} else {
									slotmsgdtl.setFpod(fpod.getStringCellValue().trim());
								}

							} else if (fpod.getCellType() == 3 || fpod.getCellType() == 4 || fpod.getCellType() == 5) {
								slotmsgdtl.setFpod("");
								quantityAlert = "Port code of destination should be in  Alpha code. " + "Excel file cannot be uploaded";
								check = false;
								break loop1;

							} else {
								quantityAlert = "Port code of destination should be in  Alpha code. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Port code of destination should be in string or Alpha numeric. " + "Excel file cannot be uploaded";
						}
						// 7th cell
						Cell DOL = rowNext.getCell((short) 7);
						if (DOL == null)
							slotmsgdtl.setDOL("");
						else if (DOL.getCellType() == 0) {
							java.util.Date DateLoading = DOL.getDateCellValue();
							String Month = new SimpleDateFormat("MMM").format(DateLoading);
							String Year = new SimpleDateFormat("yy").format(DateLoading);
							String curdate = null;
							int Date = DateLoading.getDate();

							if (Date > 10)
								curdate = "" + Date;
							else
								curdate = "0" + Date;
							String DateLoad = "" + curdate + "-" + Month + "-" + Year;
							slotmsgdtl.setDOL(DateLoad);
						} else if (DOL.getCellType() == 1) {
							java.util.Date DateLoading = DOL.getDateCellValue();
							String Month = new SimpleDateFormat("MMM").format(DateLoading);
							String Year = new SimpleDateFormat("yy").format(DateLoading);
							int Date = DateLoading.getDate();
							String DateLoad = "" + Date + "-" + Month + "-" + Year;
							slotmsgdtl.setDOL(DateLoad);
						} else if (DOL.getCellType() == 2) {
							java.util.Date DateLoading = DOL.getDateCellValue();
							String Month = new SimpleDateFormat("MMM").format(DateLoading);
							String Year = new SimpleDateFormat("yy").format(DateLoading);
							int Date = DateLoading.getDate();
							String DateLoad = "" + Date + "-" + Month + "-" + Year;
							slotmsgdtl.setDOL(DateLoad);
						} else if (DOL.getCellType() == 3 || DOL.getCellType() == 4 || DOL.getCellType() == 5) {
							slotmsgdtl.setDOL("");

						} else {
							quantityAlert = "Date of Loading should not be empty. " + "Excel file cannot be uploaded";
							break loop1;
						}
						// 8th cell
						Cell ManifestRegNo = rowNext.getCell((short) 8);
						try {
							if (ManifestRegNo == null)
								slotmsgdtl.setManifestRegNo("");
							else if (ManifestRegNo.getCellType() == 1) {
								slotmsgdtl.setManifestRegNo(ManifestRegNo.getStringCellValue().trim());
							} else if (ManifestRegNo.getCellType() == 2) {
								slotmsgdtl.setManifestRegNo(ManifestRegNo.getStringCellValue().trim());
							} else if (ManifestRegNo.getCellType() == 3 || ManifestRegNo.getCellType() == 4 || ManifestRegNo.getCellType() == 5) {
								slotmsgdtl.setManifestRegNo("");

							} else {
								quantityAlert = "Manifest Reg No should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Manifest Reg No should be string or alphanumeric " + "Excel file cannot be uploaded";
						}
						// 9th cell
						Cell TrdeCode = rowNext.getCell((short) 9);
						try {
							if (TrdeCode == null)
								slotmsgdtl.setTrdeCode("");
							else if (TrdeCode.getCellType() == 1) {
								slotmsgdtl.setTrdeCode(TrdeCode.getStringCellValue().trim());
							} else if (TrdeCode.getCellType() == 2) {
								slotmsgdtl.setTrdeCode(TrdeCode.getStringCellValue().trim());
							} else if (TrdeCode.getCellType() == 3 || TrdeCode.getCellType() == 4 || TrdeCode.getCellType() == 5) {
								slotmsgdtl.setTrdeCode("");

							} else {
								quantityAlert = "Trade Code should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Trade Code should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 10th cell
						Cell TransMode1 = rowNext.getCell((short) 10);
						try {
							if (TransMode1 == null)
								slotmsgdtl.setTransMode("");
							else if (TransMode1.getCellType() == 1) {
								slotmsgdtl.setTransMode(TransMode1.getStringCellValue().trim());
							} else if (TransMode1.getCellType() == 2) {
								slotmsgdtl.setTransMode(TransMode1.getStringCellValue().trim());
							} else if (TransMode1.getCellType() == 3 || TransMode1.getCellType() == 4 || TransMode1.getCellType() == 5) {
								slotmsgdtl.setTransMode("");

							} else {
								quantityAlert = "Trade  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Trade  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}
						// 11th cell
						Cell Container_Size = rowNext.getCell((short) 11);
						try {
							if (Container_Size == null)
								quantityAlert = "Container Size is empty.Excel file cannot be uploaded";
							else if (Container_Size.getCellType() == 0) {
								long contsize = (long) Container_Size.getNumericCellValue();
								slotmsgdtl.setdpwContainerSize(Long.toString(contsize));
							} else if (Container_Size.getCellType() == 1) {
								long contsize = (long) Container_Size.getNumericCellValue();
								slotmsgdtl.setdpwContainerSize(Long.toString(contsize));

							} else if (Container_Size.getCellType() == 2) {
								long contsize = (long) Container_Size.getNumericCellValue();
								slotmsgdtl.setdpwContainerSize(Long.toString(contsize));
							} else if (Container_Size.getCellType() == 3 || TransMode1.getCellType() == 4 || TransMode1.getCellType() == 5) {
								slotmsgdtl.setdpwContainerSize("");

							} else {
								quantityAlert = "Container_Size should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Container_Size should be number. " + "Excel file cannot be uploaded";
						}

						// 12th cell
						Cell BOLOwnerName = rowNext.getCell((short) 12);
						try {
							if (BOLOwnerName == null)
								slotmsgdtl.setBOLOwnerName("");
							else if (BOLOwnerName.getCellType() == 1) {
								slotmsgdtl.setBOLOwnerName(BOLOwnerName.getStringCellValue().trim());
							} else if (BOLOwnerName.getCellType() == 2) {
								slotmsgdtl.setBOLOwnerName(BOLOwnerName.getStringCellValue().trim());
							} else if (BOLOwnerName.getCellType() == 3 || BOLOwnerName.getCellType() == 4 || BOLOwnerName.getCellType() == 5) {
								slotmsgdtl.setBOLOwnerName("");

							} else {
								quantityAlert = "BOLOwner Name should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "BOLOwner Name should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 13th cell
						Cell BOLOwnerAdd = rowNext.getCell((short) 13);
						try {
							if (BOLOwnerAdd == null)
								slotmsgdtl.setBOLOwnerAdd("");
							else if (BOLOwnerAdd.getCellType() == 1) {
								slotmsgdtl.setBOLOwnerAdd(BOLOwnerAdd.getStringCellValue().trim());
							} else if (BOLOwnerAdd.getCellType() == 2) {
								slotmsgdtl.setBOLOwnerAdd(BOLOwnerAdd.getStringCellValue().trim());
							} else if (BOLOwnerAdd.getCellType() == 3 || BOLOwnerAdd.getCellType() == 4 || BOLOwnerAdd.getCellType() == 5) {
								slotmsgdtl.setBOLOwnerAdd("");

							} else {
								quantityAlert = "BOL Owner Address should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "BOL Owner Address should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}
						// 14th cell
						Cell CargoCode = rowNext.getCell((short) 14);
						try {
							if (CargoCode == null)
								slotmsgdtl.setCargocode("");
							else if (CargoCode.getCellType() == 1) {
								slotmsgdtl.setCargocode(CargoCode.getStringCellValue().trim());
							} else if (CargoCode.getCellType() == 2) {
								slotmsgdtl.setCargocode(CargoCode.getStringCellValue().trim());
							} else if (CargoCode.getCellType() == 3 || CargoCode.getCellType() == 4 || CargoCode.getCellType() == 5) {
								slotmsgdtl.setCargocode("");

							} else {
								quantityAlert = "Cargo Code should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Cargo Code should be string or alphanumeric" + "Excel file cannot be uploaded";
						}

						// 15th cell
						Cell CargoInd = rowNext.getCell((short) 15);
						try {
							if (CargoInd == null)
								slotmsgdtl.setCargoInd("");
							else if (CargoInd.getCellType() == 1) {
								slotmsgdtl.setCargoInd(CargoInd.getStringCellValue().trim());
							} else if (CargoInd.getCellType() == 2) {
								slotmsgdtl.setCargoInd(CargoInd.getStringCellValue().trim());
							} else if (CargoInd.getCellType() == 3 || CargoInd.getCellType() == 4 || CargoInd.getCellType() == 5) {
								slotmsgdtl.setCargoInd("");

							} else {
								quantityAlert = "Cargo Indicator should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Cargo Indicator should be string or empty. " + "Excel file cannot be uploaded";
						}
						// 16th cell
						Cell StorageReqCode = rowNext.getCell((short) 16);
						try {
							if (StorageReqCode == null)
								slotmsgdtl.setStorageReqCode("");
							else if (StorageReqCode.getCellType() == 1) {
								slotmsgdtl.setStorageReqCode(StorageReqCode.getStringCellValue().trim());
							} else if (StorageReqCode.getCellType() == 2) {
								slotmsgdtl.setStorageReqCode(StorageReqCode.getStringCellValue().trim());
							} else if (StorageReqCode.getCellType() == 3 || StorageReqCode.getCellType() == 4 || StorageReqCode.getCellType() == 5) {
								slotmsgdtl.setStorageReqCode("");

							} else {
								quantityAlert = "Storage Request should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Storage Request should be string or empty. " + "Excel file cannot be uploaded";
						}

						// 17th cell
						Cell ContServiceType = rowNext.getCell((short) 17);
						try {
							if (ContServiceType == null)
								slotmsgdtl.setContServiceType("");
							else if (ContServiceType.getCellType() == 1) {
								slotmsgdtl.setContServiceType(ContServiceType.getStringCellValue().trim());
							} else if (ContServiceType.getCellType() == 2) {
								slotmsgdtl.setContServiceType(ContServiceType.getStringCellValue().trim());
							} else if (ContServiceType.getCellType() == 3 || ContServiceType.getCellType() == 4 || ContServiceType.getCellType() == 5) {
								slotmsgdtl.setContServiceType("");

							} else {
								quantityAlert = "Storage Request Code should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Storage Request Code should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 18th cell
						Cell CountryOforgin = rowNext.getCell((short) 18);
						try {
							if (CountryOforgin == null)
								slotmsgdtl.setCountryOforgin("");
							else if (CountryOforgin.getCellType() == 1) {
								slotmsgdtl.setCountryOforgin(CountryOforgin.getStringCellValue().trim());
							} else if (CountryOforgin.getCellType() == 2) {
								slotmsgdtl.setCountryOforgin(CountryOforgin.getStringCellValue().trim());
							} else if (CountryOforgin.getCellType() == 3 || CountryOforgin.getCellType() == 4 || CountryOforgin.getCellType() == 5) {
								slotmsgdtl.setCountryOforgin("");

							} else {
								quantityAlert = "Country Oforg should not be empty. " + "Excel file cannot be uploaded";

								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Country Oforg should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}
						// 19th cell
						Cell OrgConsName = rowNext.getCell((short) 19);
						try {
							if (OrgConsName == null)
								slotmsgdtl.setOrgConsName("");
							else if (OrgConsName.getCellType() == 0) {
								slotmsgdtl.setOrgConsName(OrgConsName.getStringCellValue().trim());
							} else if (OrgConsName.getCellType() == 1) {
								slotmsgdtl.setOrgConsName(OrgConsName.getStringCellValue().trim());
							} else if (OrgConsName.getCellType() == 2) {
								slotmsgdtl.setOrgConsName(OrgConsName.getStringCellValue().trim());
							} else if (OrgConsName.getCellType() == 3 || OrgConsName.getCellType() == 4 || OrgConsName.getCellType() == 5) {
								slotmsgdtl.setOrgConsName("");

							} else {
								quantityAlert = "OrgConsName  should not be empty. " + "Excel file cannot be uploaded";

								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "OrgConsName  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 20th cell
						Cell OrgConsAddress = rowNext.getCell((short) 20);
						try {
							if (OrgConsAddress == null)
								slotmsgdtl.setOrgConsAddress("");
							else if (OrgConsAddress.getCellType() == 0) {
								slotmsgdtl.setOrgConsAddress(OrgConsAddress.getStringCellValue().trim());
							} else if (OrgConsAddress.getCellType() == 1) {
								slotmsgdtl.setOrgConsAddress(OrgConsAddress.getStringCellValue().trim());
							} else if (OrgConsAddress.getCellType() == 2) {
								slotmsgdtl.setOrgConsAddress(OrgConsAddress.getStringCellValue().trim());
							} else if (OrgConsAddress.getCellType() == 3 || OrgConsAddress.getCellType() == 4 || OrgConsAddress.getCellType() == 5) {
								slotmsgdtl.setOrgConsAddress("");

							} else {
								quantityAlert = "OrgConsAddress  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "OrgConsAddress  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 21th cell
						Cell OrgVesselName = rowNext.getCell((short) 21);
						try {
							if (OrgVesselName == null)
								slotmsgdtl.setOrgVesselName("");
							else if (OrgVesselName.getCellType() == 1) {
								slotmsgdtl.setOrgVesselName(OrgVesselName.getStringCellValue().trim());
							} else if (OrgVesselName.getCellType() == 2) {
								slotmsgdtl.setOrgVesselName(OrgVesselName.getStringCellValue().trim());
							} else if (OrgVesselName.getCellType() == 3 || OrgVesselName.getCellType() == 4 || OrgVesselName.getCellType() == 5) {
								slotmsgdtl.setOrgVesselName("");

							} else {
								quantityAlert = "Orginal Vessel namein  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Orginal Vessel namein  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 22th cell
						Cell OrgVoyageNo = rowNext.getCell((short) 22);
						try {
							if (OrgVoyageNo == null)
								slotmsgdtl.setOrgVoyageNo("");
							else if (OrgVoyageNo.getCellType() == 1) {
								slotmsgdtl.setOrgVoyageNo(OrgVoyageNo.getStringCellValue().trim());
							} else if (OrgVoyageNo.getCellType() == 2) {
								slotmsgdtl.setOrgVoyageNo(OrgVoyageNo.getStringCellValue().trim());
							} else if (OrgVoyageNo.getCellType() == 3 || OrgVoyageNo.getCellType() == 4 || OrgVoyageNo.getCellType() == 5) {
								slotmsgdtl.setOrgVoyageNo("");

							} else {
								quantityAlert = "Orginal Voyage Number   should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Orginal Voyage Number   should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 23 cell
						Cell OrgBolNo = rowNext.getCell((short) 23);
						try {
							if (OrgBolNo == null)
								slotmsgdtl.setOrgBolNo("");
							else if (OrgBolNo.getCellType() == 1) {
								slotmsgdtl.setOrgBolNo(OrgBolNo.getStringCellValue().trim());
							} else if (OrgBolNo.getCellType() == 2) {
								slotmsgdtl.setOrgBolNo(OrgBolNo.getStringCellValue().trim());
							} else if (OrgBolNo.getCellType() == 3 || OrgBolNo.getCellType() == 4 || OrgBolNo.getCellType() == 5) {
								slotmsgdtl.setOrgBolNo("");

							} else {
								quantityAlert = "Orginal BOL  Number   should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Orginal BOL  Number   should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 24th cell
						Cell OrgShipperName = rowNext.getCell((short) 24);
						try {
							if (OrgShipperName == null)
								slotmsgdtl.setOrgShipperName("");
							else if (OrgShipperName.getCellType() == 1) {
								slotmsgdtl.setOrgShipperName(OrgShipperName.getStringCellValue().trim());
							} else if (OrgShipperName.getCellType() == 2) {
								slotmsgdtl.setOrgShipperName(OrgShipperName.getStringCellValue().trim());
							} else if (OrgShipperName.getCellType() == 3 || OrgShipperName.getCellType() == 4 || OrgShipperName.getCellType() == 5) {
								slotmsgdtl.setOrgShipperName("");

							} else {
								quantityAlert = "Orginal Shipper  Name  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Orginal Shipper  Name  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 25th cell
						Cell OrgShipperAdd = rowNext.getCell((short) 25);
						try {
							if (OrgShipperAdd == null)
								slotmsgdtl.setOrgShipperAdd("");
							else if (OrgShipperAdd.getCellType() == 1) {
								slotmsgdtl.setOrgShipperAdd(OrgShipperAdd.getStringCellValue().trim());
							} else if (OrgShipperAdd.getCellType() == 2) {
								slotmsgdtl.setOrgShipperAdd(OrgShipperAdd.getStringCellValue().trim());
							} else if (OrgShipperAdd.getCellType() == 3 || OrgShipperAdd.getCellType() == 4 || OrgShipperAdd.getCellType() == 5) {
								slotmsgdtl.setOrgShipperAdd("");

							} else {
								quantityAlert = "Orginal Shipper  Name   should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Orginal Shipper  Name   should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 26th cell
						Cell ShipperName = rowNext.getCell((short) 26);
						try {
							if (ShipperName == null)
								quantityAlert = "Shipper Name is Empty. Excel file cannot be uploaded";
							else if (ShipperName.getCellType() == 1) {
								slotmsgdtl.setShipperName(ShipperName.getStringCellValue().trim());
							} else if (ShipperName.getCellType() == 2) {
								slotmsgdtl.setShipperName(ShipperName.getStringCellValue().trim());
							} else if (ShipperName.getCellType() == 3 || ShipperName.getCellType() == 4 || ShipperName.getCellType() == 5) {
								slotmsgdtl.setShipperName("");

							} else {
								quantityAlert = " Shipper  Name   should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Shipper  Name   should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 27th cell
						Cell ShipperAdd = rowNext.getCell((short) 27);
						try {
							if (ShipperAdd == null)
								quantityAlert = "Shipper Address is Empty. Excel file cannot be uploaded";
							else if (ShipperAdd.getCellType() == 1) {
								slotmsgdtl.setShipperAdd(ShipperAdd.getStringCellValue().trim());
							} else if (ShipperAdd.getCellType() == 2) {
								slotmsgdtl.setShipperAdd(ShipperAdd.getStringCellValue().trim());
							} else if (ShipperAdd.getCellType() == 3 || ShipperAdd.getCellType() == 4 || ShipperAdd.getCellType() == 5) {
								slotmsgdtl.setShipperAdd("");

							} else {
								quantityAlert = " Shipper  Address   should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Shipper  Address   should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 28 cell
						Cell ShipperCountryCode = rowNext.getCell((short) 28);
						try {
							if (ShipperCountryCode == null)
								slotmsgdtl.setShipperCountryCode("");
							else if (ShipperCountryCode.getCellType() == 1) {
								slotmsgdtl.setShipperCountryCode(ShipperCountryCode.getStringCellValue().trim());
							} else if (ShipperCountryCode.getCellType() == 2) {
								slotmsgdtl.setShipperCountryCode(ShipperCountryCode.getStringCellValue().trim());
							} else if (ShipperCountryCode.getCellType() == 3 || ShipperCountryCode.getCellType() == 4
									|| ShipperCountryCode.getCellType() == 5) {
								slotmsgdtl.setShipperCountryCode("");

							} else {
								quantityAlert = " ShipperCountryCode  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " ShipperCountryCode  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 29th cell
						Cell CNEECode = rowNext.getCell((short) 29);
						try {
							if (CNEECode == null)
								slotmsgdtl.setCNEECode("");
							else if (CNEECode.getCellType() == 1) {
								slotmsgdtl.setCNEECode(CNEECode.getStringCellValue().trim());
							} else if (CNEECode.getCellType() == 2) {
								slotmsgdtl.setCNEECode(CNEECode.getStringCellValue().trim());
							} else if (CNEECode.getCellType() == 3 || CNEECode.getCellType() == 4 || CNEECode.getCellType() == 5) {
								slotmsgdtl.setCNEECode("");

							} else {
								quantityAlert = " CNEE  Code  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CNEE  Code  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 30th cell
						Cell CNEEName = rowNext.getCell((short) 30);
						try {
							if (CNEEName == null)
								quantityAlert = "Consignee Name is Empty. Excel file cannot be uploaded";
							else if (CNEEName.getCellType() == 1) {
								slotmsgdtl.setCNEEName(CNEEName.getStringCellValue().trim());
							} else if (CNEEName.getCellType() == 2) {
								slotmsgdtl.setCNEEName(CNEEName.getStringCellValue().trim());
							} else if (CNEEName.getCellType() == 3 || CNEEName.getCellType() == 4 || CNEEName.getCellType() == 5) {
								slotmsgdtl.setCNEEName("");

							} else {
								quantityAlert = " CNEE  Name should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CNEE  Name should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 31th cell
						Cell CNEEAddr = rowNext.getCell((short) 31);
						try {
							if (CNEEAddr == null)
								quantityAlert = "Consignee Address is Empty. Excel file cannot be uploaded";
							else if (CNEEAddr.getCellType() == 1) {
								slotmsgdtl.setCNEEAddr(CNEEAddr.getStringCellValue().trim());
							} else if (CNEEAddr.getCellType() == 2) {
								slotmsgdtl.setCNEEAddr(CNEEAddr.getStringCellValue().trim());
							} else if (CNEEAddr.getCellType() == 3 || CNEEAddr.getCellType() == 4 || CNEEAddr.getCellType() == 5) {
								slotmsgdtl.setCNEEAddr("");

							} else {
								quantityAlert = " CNEE  Address should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CNEE  Address should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 32th cell
						Cell Notify1Code = rowNext.getCell((short) 32);
						try {
							if (Notify1Code == null)
								slotmsgdtl.setNotify1Code("");
							else if (Notify1Code.getCellType() == 1) {
								slotmsgdtl.setNotify1Code(Notify1Code.getStringCellValue().trim());
							} else if (Notify1Code.getCellType() == 2) {
								slotmsgdtl.setNotify1Code(Notify1Code.getStringCellValue().trim());
							} else if (Notify1Code.getCellType() == 3 || Notify1Code.getCellType() == 4 || Notify1Code.getCellType() == 5) {
								slotmsgdtl.setNotify1Code("");

							} else {
								quantityAlert = " Notify1Code  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Notify1Code  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 33th cell
						Cell Notify1Name = rowNext.getCell((short) 33);
						try {
							if (Notify1Name == null)
								quantityAlert = " Notify1 Name is Empty. Excel file cannot be uploaded";
							else if (Notify1Name.getCellType() == 1) {
								slotmsgdtl.setNotify1Name(Notify1Name.getStringCellValue().trim());
							} else if (Notify1Name.getCellType() == 2) {
								slotmsgdtl.setNotify1Name(Notify1Name.getStringCellValue().trim());
							} else if (Notify1Name.getCellType() == 3 || Notify1Name.getCellType() == 4 || Notify1Name.getCellType() == 5) {
								slotmsgdtl.setNotify1Name("");

							} else {
								quantityAlert = " Notify1Name should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Notify1Name should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 34th cell
						Cell Notify1Addr = rowNext.getCell((short) 34);
						try {
							if (Notify1Addr == null)
								quantityAlert = " Notify1 Address is Empty. Excel file cannot be uploaded";
							else if (Notify1Addr.getCellType() == 1) {
								slotmsgdtl.setNotify1Addrress(Notify1Addr.getStringCellValue().trim());
								System.out.println("Notify1Addr =" + Notify1Addr.getStringCellValue());
							} else if (Notify1Addr.getCellType() == 2) {
								slotmsgdtl.setNotify1Addrress(Notify1Addr.getStringCellValue().trim());
								System.out.println(Notify1Addr.getStringCellValue().trim());
							} else if (Notify1Addr.getCellType() == 3) {
								slotmsgdtl.setNotify1Addrress(Notify1Addr.getStringCellValue().trim());
							} else if (Notify1Addr.getCellType() == 4 || Notify1Addr.getCellType() == 5) {
								slotmsgdtl.setNotify1Addrress("");

							} else {
								quantityAlert = " Notify1Addr should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Notify1Addr should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 35th cell
						Cell Notify2Code = rowNext.getCell((short) 35);
						try {
							if (Notify2Code == null)
								slotmsgdtl.setNotify2Code("");
							else if (Notify2Code.getCellType() == 1) {
								slotmsgdtl.setNotify2Code(Notify2Code.getStringCellValue().trim());
							} else if (Notify2Code.getCellType() == 2) {
								slotmsgdtl.setNotify2Code(Notify2Code.getStringCellValue().trim());
							} else if (Notify2Code.getCellType() == 3 || Notify2Code.getCellType() == 4 || Notify2Code.getCellType() == 5) {
								slotmsgdtl.setNotify2Code("");

							} else {
								quantityAlert = " Notify2Code should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Notify2Code should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 36th cell
						Cell Notify2Name = rowNext.getCell((short) 36);
						try {
							if (Notify2Name == null)
								slotmsgdtl.setNotify2Name("");
							else if (Notify2Name.getCellType() == 1) {
								slotmsgdtl.setNotify2Name(Notify2Name.getStringCellValue().trim());
							} else if (Notify2Name.getCellType() == 2) {
								slotmsgdtl.setNotify2Name(Notify2Name.getStringCellValue().trim());
							} else if (Notify2Name.getCellType() == 3 || Notify2Name.getCellType() == 4 || Notify2Name.getCellType() == 5) {
								slotmsgdtl.setNotify2Name("");

							} else {
								quantityAlert = " Notify2Name should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Notify2Name should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 37th cell
						Cell Notify2Addr = rowNext.getCell((short) 37);
						try {
							if (Notify2Addr == null)
								slotmsgdtl.setNotify2Addr("");
							else if (Notify2Addr.getCellType() == 1) {
								slotmsgdtl.setNotify2Addr(Notify2Addr.getStringCellValue().trim());
							} else if (Notify2Addr.getCellType() == 2) {
								slotmsgdtl.setNotify2Addr(Notify2Addr.getStringCellValue().trim());
							} else if (Notify2Addr.getCellType() == 3 || Notify2Addr.getCellType() == 4 || Notify2Addr.getCellType() == 5) {
								slotmsgdtl.setNotify1Addr("");

							} else {
								quantityAlert = " Notify2Addr should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Notify2Addr should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 38th cell
						Cell Notify3Code = rowNext.getCell((short) 38);
						try {
							if (Notify3Code == null)
								slotmsgdtl.setNotify3Code("");
							else if (Notify3Code.getCellType() == 1) {
								slotmsgdtl.setNotify3Code(Notify3Code.getStringCellValue().trim());
							} else if (Notify3Code.getCellType() == 2) {
								slotmsgdtl.setNotify3Code(Notify3Code.getStringCellValue().trim());
							} else if (Notify3Code.getCellType() == 3 || Notify3Code.getCellType() == 4 || Notify3Code.getCellType() == 5) {
								slotmsgdtl.setNotify3Code("");

							} else {
								quantityAlert = " Notify1Code should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Notify1Code should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 39th cell
						Cell Notify3Name = rowNext.getCell((short) 39);
						try {
							if (Notify3Name == null)
								slotmsgdtl.setNotify3Name("");
							else if (Notify3Name.getCellType() == 1) {
								slotmsgdtl.setNotify3Name(Notify3Name.getStringCellValue().trim());
							} else if (Notify3Name.getCellType() == 2) {
								slotmsgdtl.setNotify3Name(Notify3Name.getStringCellValue().trim());
							} else if (Notify3Name.getCellType() == 3 || Notify3Name.getCellType() == 4 || Notify3Name.getCellType() == 5) {
								slotmsgdtl.setNotify3Name("");

							} else {
								quantityAlert = " Notify3Name  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Notify3Name  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 40th cell
						Cell Notify3Addr = rowNext.getCell((short) 40);
						try {
							if (Notify3Addr == null)
								slotmsgdtl.setNotify3Addr("");
							else if (Notify3Addr.getCellType() == 1) {
								slotmsgdtl.setNotify3Addr(Notify3Addr.getStringCellValue().trim());
							} else if (Notify3Addr.getCellType() == 2) {
								slotmsgdtl.setNotify3Addr(Notify3Addr.getStringCellValue().trim());
							} else if (Notify3Addr.getCellType() == 3 || Notify3Addr.getCellType() == 4 || Notify3Addr.getCellType() == 5) {
								slotmsgdtl.setNotify3Addr("");

							} else {
								quantityAlert = " Notify3Addr  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Notify3Addr  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 41th cell
						Cell MarkNumber = rowNext.getCell((short) 41);
						try {
							if (MarkNumber == null)
								quantityAlert = " Mark&Number is Empty. Excel file cannot be uploaded";
							else if (MarkNumber.getCellType() == 1) {
								slotmsgdtl.setMarkNumber(MarkNumber.getStringCellValue().trim());
							} else if (MarkNumber.getCellType() == 2) {
								slotmsgdtl.setMarkNumber(MarkNumber.getStringCellValue().trim());
							} else if (MarkNumber.getCellType() == 3 || MarkNumber.getCellType() == 4 || MarkNumber.getCellType() == 5) {
								slotmsgdtl.setMarkNumber("");

							} else {
								quantityAlert = " MarkNumber should not be empty ." + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " MarkNumber should be string or alphanumeric ." + "Excel file cannot be uploaded";
						}

						// 42th cell
						try {
							Cell CommCode = rowNext.getCell((short) 42);
							if (CommCode == null)
								slotmsgdtl.setCommCode("");
							else if (CommCode.getCellType() == 0) {
								try {
									// code added on 9.1.2015
									long commoditycode = (long) CommCode.getNumericCellValue();
									if (commoditycode == 770000) {
										slotmsgdtl.setCommCode(Long.toString(commoditycode));
									} else {
										quantityAlert = " Commodity code must be 770000 ." + "Excel file cannot be uploaded";
										break loop1;

									}
									// end
								} catch (Exception ex) {
									if (ex != null) {

										slotmsgdtl.setCommCode(CommCode.getStringCellValue());
									}
								}
							} else if (CommCode.getCellType() == 1) {
								try {
									long commoditycode = (long) CommCode.getNumericCellValue();
									slotmsgdtl.setCommCode(Long.toString(commoditycode));
								} catch (Exception ex) {
									if (ex != null) {
										slotmsgdtl.setCommCode(CommCode.getStringCellValue());
									}
								}
							} else if (CommCode.getCellType() == 2) {

								try {
									long commoditycode = (long) CommCode.getNumericCellValue();
									slotmsgdtl.setCommCode(Long.toString(commoditycode));
								} catch (Exception ex) {
									if (ex != null) {
										slotmsgdtl.setCommCode(CommCode.getStringCellValue());
									}
								}
							}

							else if (CommCode.getCellType() == 3 || CommCode.getCellType() == 4 || CommCode.getCellType() == 5) {
								slotmsgdtl.setCommCode("");

							} else {
								quantityAlert = " CommCode  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CommCode  should be Number. " + "Excel file cannot be uploaded";

						}
						// 43th cell
						Cell CommDesc = rowNext.getCell((short) 43);
						try {
							if (CommDesc == null)
								quantityAlert = " Mark&Number is Empty. Excel file cannot be uploaded";
							else if (CommDesc.getCellType() == 1) {
								slotmsgdtl.setCommDesc(CommDesc.getStringCellValue().trim());
							} else if (CommDesc.getCellType() == 2) {
								slotmsgdtl.setCommDesc(CommDesc.getStringCellValue().trim());
							} else if (CommDesc.getCellType() == 3 || CommDesc.getCellType() == 4 || CommDesc.getCellType() == 5) {
								slotmsgdtl.setCommDesc("");

							} else {
								quantityAlert = " CommDesc  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CommDesc  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 44th cell
						Cell Package = rowNext.getCell((short) 44);
						try {
							if (Package == null) {
								quantityAlert = " Package  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
							// slotmsgdtl.setPackage("");
							else if (Package.getCellType() == 0) {
								long Pkg = (long) Package.getNumericCellValue();
								if (Pkg == 0) {
									quantityAlert = " Package  should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								} else {
									slotmsgdtl.setPackage(Long.toString(Pkg));
								}
							} else if (Package.getCellType() == 1) {
								// long Pkg = (long)
								// Package.getNumericCellValue();
								if (Package.getStringCellValue() == "0") {
									quantityAlert = " Package  should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								} else {
									slotmsgdtl.setPackage(Package.getStringCellValue());
								}
							} else if (Package.getCellType() == 2) {
								long Pkg = (long) Package.getNumericCellValue();
								if (Pkg == 0) {
									quantityAlert = " Package  should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								} else {
									slotmsgdtl.setPackage(Long.toString(Pkg));
								}

							} else if (Package.getCellType() == 3 || Package.getCellType() == 4 || Package.getCellType() == 5) {
								slotmsgdtl.setPackage("");

							} else {
								quantityAlert = " Package  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}

						} catch (Exception ex) {
							quantityAlert = " Package  should be Number. " + "Excel file cannot be uploaded";
						}

						// 45th cell
						Cell PackageType = rowNext.getCell((short) 45);
						try {
							if (PackageType == null)
								slotmsgdtl.setPackagetype("");
							else if (PackageType.getCellType() == 0) {
								slotmsgdtl.setPackagetype(PackageType.getStringCellValue().trim());
							} else if (PackageType.getCellType() == 1) {
								slotmsgdtl.setPackagetype(PackageType.getStringCellValue().trim());
							} else if (PackageType.getCellType() == 2) {
								slotmsgdtl.setPackagetype(PackageType.getStringCellValue().trim());
							} else if (PackageType.getCellType() == 3 || PackageType.getCellType() == 4 || PackageType.getCellType() == 5) {
								slotmsgdtl.setPackagetype("");

							} else {
								quantityAlert = " PackageType  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Package  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 46th cell
						Cell PackageTypeCode = rowNext.getCell((short) 46);
						try {
							if (PackageTypeCode == null)
								slotmsgdtl.setPackagetypecode("");
							else if (PackageTypeCode.getCellType() == 1) {
								slotmsgdtl.setPackagetypecode(PackageTypeCode.getStringCellValue().trim());
							} else if (PackageTypeCode.getCellType() == 2) {
								slotmsgdtl.setPackagetypecode(PackageTypeCode.getStringCellValue().trim());
							} else if (PackageTypeCode.getCellType() == 3 || PackageTypeCode.getCellType() == 4 || PackageTypeCode.getCellType() == 5) {
								slotmsgdtl.setPackagetypecode("");

							} else {
								quantityAlert = " PackageTypeCode should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " PackageTypeCode should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 47th cell
						Cell ContainerNo = rowNext.getCell((short) 47);
						try {
							if (ContainerNo == null)
								slotmsgdtl.setContainerNo("");
							else if (ContainerNo.getCellType() == 1) {
								slotmsgdtl.setContainerNo(ContainerNo.getStringCellValue().trim());
							} else if (ContainerNo.getCellType() == 2) {
								slotmsgdtl.setContainerNo(ContainerNo.getStringCellValue().trim());
							} else if (ContainerNo.getCellType() == 3 || ContainerNo.getCellType() == 4 || ContainerNo.getCellType() == 5) {
								slotmsgdtl.setContainerNo("");

							} else {
								quantityAlert = " ContainerNo should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " ContainerNo should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 48th cell
						Cell CheckDigit = rowNext.getCell((short) 48);
						try {
							if (CheckDigit == null)
								slotmsgdtl.setCheckdigit("");
							else if (CheckDigit.getCellType() == Cell.CELL_TYPE_NUMERIC) {

								slotmsgdtl.setCheckdigit(String.valueOf(CheckDigit.getNumericCellValue()));
							} else if (CheckDigit.getCellType() == 1) {

								slotmsgdtl.setCheckdigit(CheckDigit.getStringCellValue().trim());
							} else if (CheckDigit.getCellType() == 2) {

								slotmsgdtl.setCheckdigit(CheckDigit.getStringCellValue().trim());
							} else if (CheckDigit.getCellType() == 3 || CheckDigit.getCellType() == 4 || CheckDigit.getCellType() == 5) {
								slotmsgdtl.setCheckDigit1("");

							} else {
								quantityAlert = " CheckDigit should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CheckDigit should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 49th cell
						Cell CargoVolumeCube = rowNext.getCell((short) 49);
						try {
							if (CargoVolumeCube == null)
								slotmsgdtl.setCargoVolumeCube("");
							else if (CargoVolumeCube.getCellType() == 1) {
								slotmsgdtl.setCargoVolumeCube(CargoVolumeCube.getStringCellValue().trim());
							} else if (CargoVolumeCube.getCellType() == 2) {
								slotmsgdtl.setCargoVolumeCube(CargoVolumeCube.getStringCellValue().trim());
							} else if (CargoVolumeCube.getCellType() == 3 || CargoVolumeCube.getCellType() == 4 || CargoVolumeCube.getCellType() == 5) {
								slotmsgdtl.setCargoVolumeCube("");

							} else {
								quantityAlert = " CargoVolumeCube should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CargoVolumeCube should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 50th cell
						Cell TotalQnty = rowNext.getCell((short) 50);
						try {
							if (TotalQnty == null)
								slotmsgdtl.setTotalQnty("");
							else if (TotalQnty.getCellType() == 1) {
								slotmsgdtl.setTotalQnty(TotalQnty.getStringCellValue().trim());
							} else if (TotalQnty.getCellType() == 2) {
								slotmsgdtl.setTotalQnty(TotalQnty.getStringCellValue().trim());
							} else if (TotalQnty.getCellType() == 3 || TotalQnty.getCellType() == 4 || TotalQnty.getCellType() == 5) {
								slotmsgdtl.setTotalQnty("");

							} else {
								quantityAlert = " TotalQnty should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " TotalQnty should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 51th cell
						Cell FrightTonne = rowNext.getCell((short) 51);
						try {
							if (FrightTonne == null)
								slotmsgdtl.setFrightTonne("");
							else if (FrightTonne.getCellType() == 1) {
								slotmsgdtl.setFrightTonne(FrightTonne.getStringCellValue().trim());
							} else if (FrightTonne.getCellType() == 2) {
								slotmsgdtl.setFrightTonne(FrightTonne.getStringCellValue().trim());
							} else if (FrightTonne.getCellType() == 3 || FrightTonne.getCellType() == 4 || FrightTonne.getCellType() == 5) {
								slotmsgdtl.setFrightTonne("");

							} else {
								quantityAlert = " FrightTonne should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " FrightTonne should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 52th cell
						Cell NoOfPallets = rowNext.getCell((short) 52);
						try {
							if (NoOfPallets == null)
								slotmsgdtl.setNoOfPallets("");
							else if (NoOfPallets.getCellType() == 1) {
								slotmsgdtl.setNoOfPallets(NoOfPallets.getStringCellValue().trim());
							} else if (NoOfPallets.getCellType() == 2) {
								slotmsgdtl.setNoOfPallets(NoOfPallets.getStringCellValue().trim());
							} else if (NoOfPallets.getCellType() == 3 || NoOfPallets.getCellType() == 4 || NoOfPallets.getCellType() == 5) {
								slotmsgdtl.setNoOfPallets("");

							} else {
								quantityAlert = " NoOfPallets should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " NoOfPallets should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 53th cell
						Cell SlacInd = rowNext.getCell((short) 53);
						try {
							if (SlacInd == null)
								slotmsgdtl.setSlacInd("");
							else if (SlacInd.getCellType() == 1) {
								slotmsgdtl.setSlacInd(SlacInd.getStringCellValue().trim());
							} else if (SlacInd.getCellType() == 2) {
								slotmsgdtl.setSlacInd(SlacInd.getStringCellValue().trim());
							} else if (SlacInd.getCellType() == 3 || SlacInd.getCellType() == 4 || SlacInd.getCellType() == 5) {
								slotmsgdtl.setSlacInd("");

							} else {
								quantityAlert = " Slac Ind should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Slac Ind should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 54th cell
						Cell ContCarriage = rowNext.getCell((short) 54);
						try {
							if (ContCarriage == null)
								slotmsgdtl.setContCarriage("");
							else if (ContCarriage.getCellType() == 1) {
								slotmsgdtl.setContCarriage(ContCarriage.getStringCellValue().trim());
							} else if (ContCarriage.getCellType() == 2) {
								slotmsgdtl.setContCarriage(ContCarriage.getStringCellValue().trim());
							} else if (ContCarriage.getCellType() == 3 || ContCarriage.getCellType() == 4 || ContCarriage.getCellType() == 5) {
								slotmsgdtl.setContCarriage("");

							} else {
								quantityAlert = " Cont Carriage should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Cont Carriage should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 55th cell
						Cell Remarks = rowNext.getCell((short) 55);
						try {
							if (Remarks == null)
								slotmsgdtl.setRemarks("");
							else if (Remarks.getCellType() == 1) {
								slotmsgdtl.setRemarks(Remarks.getStringCellValue().trim());
							} else if (Remarks.getCellType() == 2) {
								slotmsgdtl.setRemarks(Remarks.getStringCellValue().trim());
							} else if (Remarks.getCellType() == 3 || Remarks.getCellType() == 4 || Remarks.getCellType() == 5) {
								slotmsgdtl.setRemarks("");

							} else {
								quantityAlert = " Remarks be should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Remarks be should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 56th cell
						Cell Containernumber1 = rowNext.getCell((short) 56);
						try {
							if (Containernumber1 == null)
								quantityAlert = " Containernumber is Empty. Excel file cannot be uploaded";
							else if (Containernumber1.getCellType() == 1) {
								slotmsgdtl.setContainernumber1(Containernumber1.getStringCellValue().trim());
							} else if (Containernumber1.getCellType() == 2) {
								slotmsgdtl.setContainernumber1(Containernumber1.getStringCellValue().trim());
							} else if (Containernumber1.getCellType() == 3 || Containernumber1.getCellType() == 4
									|| Containernumber1.getCellType() == 5) {
								slotmsgdtl.setContainernumber1("");

							} else {
								quantityAlert = " Containernumber1 should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Containernumber1 should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 57th cell
						Cell CheckDigit1 = rowNext.getCell((short) 57);
						try {
							if (CheckDigit1 == null)
								// slotmsgdtl.setCheckdigit("");
								quantityAlert = " CheckDigit is Empty. Excel file cannot be uploaded";
							else if (CheckDigit1.getCellType() == 0) {
								long chkdigit1 = (long) CheckDigit1.getNumericCellValue();
								slotmsgdtl.setCheckDigit1(Long.toString(chkdigit1));
							} else if (CheckDigit1.getCellType() == 1) {
								long chkdigit1 = (long) CheckDigit1.getNumericCellValue();
								slotmsgdtl.setCheckDigit1(Long.toString(chkdigit1));
							} else if (CheckDigit1.getCellType() == 2) {
								long chkdigit1 = (long) CheckDigit1.getNumericCellValue();
								slotmsgdtl.setCheckDigit1(Long.toString(chkdigit1));
							} else if (CheckDigit1.getCellType() == 3 || CheckDigit1.getCellType() == 4 || CheckDigit1.getCellType() == 5) {
								slotmsgdtl.setCheckDigit1("");

							} else {
								quantityAlert = " CheckDigit1 should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CheckDigit1 should be Number. " + "Excel file cannot be uploaded";
						}

						// 58th cell
						Cell TareWeightMT = rowNext.getCell((short) 58);
						try {// code added on 9/1/2015
							if (TareWeightMT == null)
								quantityAlert = " TareWeight is Empty. Excel file cannot be uploaded";
							else if (TareWeightMT.getCellType() == 0) {
								double tarewt = 0.0;
								double tare = TareWeightMT.getNumericCellValue();
								String tarewieght = Double.toString(tare);

								if (tarewieght.charAt(1) == '.' && tarewieght.length() < 4) {
									tarewt = Double.parseDouble(tarewieght);
									slotmsgdtl.setTareWeightMT(tarewt);
								} else {
									quantityAlert = "TareWeight must be decimal(eg:2.2,2.4)" + "only one value accepted before & after '.' ";
									break loop1;
								}

								System.out.println("tarewt =" + tarewt);
							} else if (TareWeightMT.getCellType() == 1) {
								double tarewt = TareWeightMT.getNumericCellValue();

								slotmsgdtl.setTareWeightMT(tarewt);
							} else if (TareWeightMT.getCellType() == 2) {
								double tarewt = TareWeightMT.getNumericCellValue();

								slotmsgdtl.setTareWeightMT(tarewt);
							} else if (TareWeightMT.getCellType() == 3 || TareWeightMT.getCellType() == 4 || TareWeightMT.getCellType() == 5) {
								slotmsgdtl.setTareWeightMT(0);

							} else {
								quantityAlert = " TareWeightMT should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
							// end
						} catch (Exception ex) {

							quantityAlert = " TareWeightMT should be Number. " + "Excel file cannot be uploaded";
						}

						// 59th cell
						Cell SealNo = rowNext.getCell((short) 59);
						try {
							if (SealNo == null)
								quantityAlert = " SealNo is Empty. Excel file cannot be uploaded";
							else if (SealNo.getCellType() == 0) {
								// long seal =
								// (long)SealNo.getNumericCellValue();
								try {
									slotmsgdtl.setSealNo(SealNo.getStringCellValue().trim());
								} catch (Exception ex) {
									if (ex.getMessage() != null) {
										long SNo = (long) SealNo.getNumericCellValue();
										slotmsgdtl.setSealNo(Long.toString(SNo));
									}
								}

							} else if (SealNo.getCellType() == 1) {
								// long seal =
								// (long)SealNo.getStringCellValue();
								slotmsgdtl.setSealNo(SealNo.getStringCellValue().trim());
							} else if (SealNo.getCellType() == 2) {
								slotmsgdtl.setSealNo(SealNo.getStringCellValue().trim());
							} else if (SealNo.getCellType() == 3 || SealNo.getCellType() == 4 || SealNo.getCellType() == 5) {
								slotmsgdtl.setSealNo("");

							} else {
								quantityAlert = " SealNo should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " SealNo should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 60th cell
						Cell MarksNum1 = rowNext.getCell((short) 60);
						try {
							if (MarksNum1 == null)
								slotmsgdtl.setMarksNum1("");
							else if (MarksNum1.getCellType() == 0) {

								slotmsgdtl.setMarksNum1(MarksNum1.getStringCellValue());
							} else if (MarksNum1.getCellType() == 1) {

								slotmsgdtl.setMarksNum1(MarksNum1.getStringCellValue());
							} else if (MarksNum1.getCellType() == 2) {
								slotmsgdtl.setMarksNum1(MarksNum1.getStringCellValue());
							} else if (MarksNum1.getCellType() == 3) {
								slotmsgdtl.setMarksNum1(MarksNum1.getStringCellValue());
							} else if (MarksNum1.getCellType() == 4 || MarksNum1.getCellType() == 5) {
								slotmsgdtl.setMarksNum1("");

							} else {
								quantityAlert = " MarksNum1 should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " MarksNum1 should be string or alphanumeric. " + "Excel file cannot be uploaded";

						}

						// 61th cell
						Cell CargoDesc = rowNext.getCell((short) 61);
						try {
							if (CargoDesc == null)
								slotmsgdtl.setCargoDesc("");
							else if (CargoDesc.getCellType() == 1) {
								// long cargodesc =
								// (long)CargoDesc.getNumericCellValue();
								slotmsgdtl.setCargoDesc1(CargoDesc.getStringCellValue().trim());

							} else if (CargoDesc.getCellType() == 2) {

								slotmsgdtl.setCargoDesc1(CargoDesc.getStringCellValue());

							} else if (CargoDesc.getCellType() == 3) {

								slotmsgdtl.setCargoDesc1(CargoDesc.getStringCellValue());

							} else if (CargoDesc.getCellType() == 4 || CargoDesc.getCellType() == 5) {
								slotmsgdtl.setCargoDesc("");

							} else {
								quantityAlert = " CargoDesc should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CargoDesc should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 62th cell
						Cell NewIndicator = rowNext.getCell((short) 62);
						try {
							if (NewIndicator == null)
								slotmsgdtl.setNewIndicator("");
							else if (NewIndicator.getCellType() == 1) {
								slotmsgdtl.setNewIndicator(NewIndicator.getStringCellValue().trim());
							} else if (NewIndicator.getCellType() == 2) {
								slotmsgdtl.setNewIndicator(NewIndicator.getStringCellValue().trim());
							} else if (NewIndicator.getCellType() == 3 || NewIndicator.getCellType() == 4 || NewIndicator.getCellType() == 5) {
								slotmsgdtl.setNewIndicator("");

							} else {
								quantityAlert = " NewIndicator should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " NewIndicator should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 63th cell
						Cell CommtyCode = rowNext.getCell((short) 63);
						try {
							// code added on 9/1/2015
							if (CommtyCode == null)
								slotmsgdtl.setCommtyCode("");
							else if (CommtyCode.getCellType() == 0) {
								try {
									long commtycode = (long) CommtyCode.getNumericCellValue();
									if (commtycode == 770000) {
										slotmsgdtl.setCommtyCode(Long.toString(commtycode));
									} else {
										quantityAlert = " Commodity code must be 770000 " + "Excel file cannot be uploaded";
										break loop1;
									}
								} catch (Exception ex) {
									if (ex != null) {
										slotmsgdtl.setCommtyCode(CommtyCode.getStringCellValue());
									}
								}
							} else if (CommtyCode.getCellType() == 1) {

								try {
									long commtycode = (long) CommtyCode.getNumericCellValue();
									slotmsgdtl.setCommtyCode(Long.toString(commtycode));
								} catch (Exception ex) {
									if (ex != null) {
										slotmsgdtl.setCommtyCode(CommtyCode.getStringCellValue());
									}
								}
							} else if (CommtyCode.getCellType() == 2) {
								try {
									long commtycode = (long) CommtyCode.getNumericCellValue();
									slotmsgdtl.setCommtyCode(Long.toString(commtycode));
								} catch (Exception ex) {
									if (ex != null) {
										slotmsgdtl.setCommtyCode(CommtyCode.getStringCellValue());
									}
								}
							} else if (CommtyCode.getCellType() == 3 || CommtyCode.getCellType() == 4 || CommtyCode.getCellType() == 5) {
								slotmsgdtl.setCommtyCode("");

							} else {
								quantityAlert = " CommtyCode should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
							// end
						} catch (Exception ex) {
							quantityAlert = " CommtyCode should be Number. " + "Excel file cannot be uploaded";
						}

						// 64th cell
						Cell CNEEPackage = rowNext.getCell((short) 64);
						try {
							if (CNEEPackage == null)
								slotmsgdtl.setCNEEPackage("");

							else if (CNEEPackage.getCellType() == 0) {
								try {
									long cneepkg = (long) CNEEPackage.getNumericCellValue();
									slotmsgdtl.setCNEEPackage(Long.toString(cneepkg));
								}

								catch (Exception ex) {
									if (ex != null) {
										slotmsgdtl.setCNEEPackage(CNEEPackage.getStringCellValue());
									}
								}
							} else if (CNEEPackage.getCellType() == 1) {
								try {
									long cneepkg = (long) CNEEPackage.getNumericCellValue();
									slotmsgdtl.setCNEEPackage(Long.toString(cneepkg));
								}

								catch (Exception ex) {
									if (ex != null) {
										slotmsgdtl.setCNEEPackage(CNEEPackage.getStringCellValue());
									}
								}
							}

							else if (CNEEPackage.getCellType() == 2) {
								try {
									long cneepkg = (long) CNEEPackage.getNumericCellValue();
									slotmsgdtl.setCNEEPackage(Long.toString(cneepkg));
								} catch (Exception ex) {
									if (ex != null) {
										slotmsgdtl.setCNEEPackage(CNEEPackage.getStringCellValue());
									}
								}
							} else if (CNEEPackage.getCellType() == 3 || CNEEPackage.getCellType() == 4 || CNEEPackage.getCellType() == 5) {
								slotmsgdtl.setCNEEPackage("");

							} else {
								quantityAlert = " CNEEPackage should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CNEEPackage should be Number. " + "Excel file cannot be uploaded";
						}

						// 65th cell
						Cell PackageType1 = rowNext.getCell((short) 65);
						try {
							if (PackageType1 == null)
								slotmsgdtl.setPackageType1("");
							else if (PackageType1.getCellType() == 0) {
								long pkgtype = (long) PackageType1.getNumericCellValue();
								slotmsgdtl.setPackageType1(Long.toString(pkgtype));
							} else if (PackageType1.getCellType() == 1) {
								slotmsgdtl.setPackageType1(PackageType1.getStringCellValue());
							} else if (PackageType1.getCellType() == 2) {
								long pkgtype = (long) PackageType1.getNumericCellValue();
								slotmsgdtl.setPackageType1(Long.toString(pkgtype));
							} else if (PackageType1.getCellType() == 3 || PackageType1.getCellType() == 4 || PackageType1.getCellType() == 5) {
								slotmsgdtl.setPackageType1("");

							} else {
								quantityAlert = " PackageType1 should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " PackageType1 should be Numbers. " + "Excel file cannot be uploaded";
						}

						// 66th cell
						Cell PackageTypeCode1 = rowNext.getCell((short) 66);
						try {
							if (PackageTypeCode1 == null)
								slotmsgdtl.setPackageTypeCode1("");
							else if (PackageTypeCode1.getCellType() == 1) {
								slotmsgdtl.setPackageTypeCode1(PackageTypeCode1.getStringCellValue().trim());
							} else if (PackageTypeCode1.getCellType() == 2) {
								slotmsgdtl.setPackageTypeCode1(PackageTypeCode1.getStringCellValue().trim());
							} else if (PackageTypeCode1.getCellType() == 3 || PackageTypeCode1.getCellType() == 4
									|| PackageTypeCode1.getCellType() == 5) {
								slotmsgdtl.setPackageTypeCode1("");

							} else {
								quantityAlert = " PackageTypeCode1 should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " PackageTypeCode1 should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 67th cell
						Cell NoofPallets1 = rowNext.getCell((short) 67);
						try {
							if (NoofPallets1 == null)
								slotmsgdtl.setNoofPallets1("");
							else if (NoofPallets1.getCellType() == 0) {
								long noofpallerts = (long) NoofPallets1.getNumericCellValue();
								slotmsgdtl.setNoofPallets1(Long.toString(noofpallerts));
							} else if (NoofPallets1.getCellType() == 1) {
								slotmsgdtl.setNoofPallets1(NoofPallets1.getStringCellValue().trim());
							} else if (NoofPallets1.getCellType() == 2) {
								slotmsgdtl.setNoofPallets1(NoofPallets1.getStringCellValue().trim());
							} else if (NoofPallets1.getCellType() == 3 || NoofPallets1.getCellType() == 4 || NoofPallets1.getCellType() == 5) {
								slotmsgdtl.setNoofPallets1("");

							} else {
								quantityAlert = " NoofPallets1 should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " NoofPallets1 should be Number. " + "Excel file cannot be uploaded";
						}

						// 68th cell
						Cell CNEEWeightKg = rowNext.getCell((short) 68);
						try {
							if (CNEEWeightKg == null)
								quantityAlert = " Consignment Weight in Kg is Empty. Excel file cannot be uploaded";
							else if (CNEEWeightKg.getCellType() == 0) {
								long cneeweight = (long) CNEEWeightKg.getNumericCellValue();
								slotmsgdtl.setCNEEWeightKg(Long.toString(cneeweight));
							} else if (CNEEWeightKg.getCellType() == 1) {
								long cneeweight = (long) CNEEWeightKg.getNumericCellValue();
								slotmsgdtl.setCNEEWeightKg(Long.toString(cneeweight));
							} else if (CNEEWeightKg.getCellType() == 2) {
								long cneeweight = (long) CNEEWeightKg.getNumericCellValue();
								slotmsgdtl.setCNEEWeightKg(Long.toString(cneeweight));
							} else if (CNEEWeightKg.getCellType() == 3 || CNEEWeightKg.getCellType() == 4 || CNEEWeightKg.getCellType() == 5) {
								slotmsgdtl.setCNEEWeightKg("");

							} else {
								quantityAlert = " CNEEWeightKg should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CNEEWeightKg should be Number. " + "Excel file cannot be uploaded";
						}

						// 69th cell
						Cell CNEEVolumeCube = rowNext.getCell((short) 69);
						try {

							if (CNEEVolumeCube == null)
								slotmsgdtl.setCNEEVolumeCube("");
							else if (CNEEVolumeCube.getCellType() == 0) {
								long cneecube = (long) CNEEVolumeCube.getNumericCellValue();
								slotmsgdtl.setCNEEVolumeCube(Long.toString(cneecube));
							} else if (CNEEVolumeCube.getCellType() == 1) {
								long cneecube = (long) CNEEVolumeCube.getNumericCellValue();
								slotmsgdtl.setCNEEVolumeCube(Long.toString(cneecube));
							} else if (CNEEVolumeCube.getCellType() == 2) {
								long cneecube = (long) CNEEVolumeCube.getNumericCellValue();
								slotmsgdtl.setCNEEVolumeCube(Long.toString(cneecube));
							} else if (CNEEVolumeCube.getCellType() == 3 || CNEEVolumeCube.getCellType() == 4 || CNEEVolumeCube.getCellType() == 5) {
								slotmsgdtl.setCNEEVolumeCube("");

							} else {
								quantityAlert = " CNEEVolumeCube should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CNEEVolumeCube should be Number. " + "Excel file cannot be uploaded";
						}

						// 70th cell
						Cell DangGoodsInd = rowNext.getCell((short) 70);
						try {

							if (DangGoodsInd == null)
								slotmsgdtl.setDangGoodsInd("");
							else if (DangGoodsInd.getCellType() == Cell.CELL_TYPE_NUMERIC) {
								slotmsgdtl.setDangGoodsInd(String.valueOf(DangGoodsInd.getNumericCellValue()));
							} else if (DangGoodsInd.getCellType() == 1) {
								slotmsgdtl.setDangGoodsInd(DangGoodsInd.getStringCellValue().trim());
							} else if (DangGoodsInd.getCellType() == 2) {
								slotmsgdtl.setDangGoodsInd(DangGoodsInd.getStringCellValue().trim());
							} else if (DangGoodsInd.getCellType() == 3 || DangGoodsInd.getCellType() == 4 || DangGoodsInd.getCellType() == 5) {
								slotmsgdtl.setDangGoodsInd("");

							} else {
								quantityAlert = " DangGoodsInd should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " DangGoodsInd should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 71th cell
						Cell IMOClassNo = rowNext.getCell((short) 71);
						try {
							if (IMOClassNo == null)
								slotmsgdtl.setIMOClassNo("");
							else if (IMOClassNo.getCellType() == Cell.CELL_TYPE_NUMERIC) {
								long imoclass = (long) IMOClassNo.getNumericCellValue();
								slotmsgdtl.setIMOClassNo(Long.toString(imoclass));
							} else if (IMOClassNo.getCellType() == 1) {
								// long imoclass = (long)
								// IMOClassNo.getNumericCellValue();
								slotmsgdtl.setIMOClassNo(IMOClassNo.getStringCellValue());
							} else if (IMOClassNo.getCellType() == 2) {
								// long imoclass = (long)
								// IMOClassNo.getNumericCellValue();
								slotmsgdtl.setIMOClassNo(IMOClassNo.getStringCellValue());
							} else if (IMOClassNo.getCellType() == 3 || IMOClassNo.getCellType() == 4 || IMOClassNo.getCellType() == 5) {
								slotmsgdtl.setIMOClassNo("");

							} else {
								quantityAlert = " IMOClassNo should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " IMOClassNo should be Numeber. " + "Excel file cannot be uploaded";
						}

						// 72th cell
						Cell UnDangGoodsInd = rowNext.getCell((short) 72);
						try {
							if (UnDangGoodsInd == null)
								slotmsgdtl.setUnDangGoodsInd("");
							else if (UnDangGoodsInd.getCellType() == Cell.CELL_TYPE_NUMERIC) {
								slotmsgdtl.setUnDangGoodsInd(String.valueOf((int) UnDangGoodsInd.getNumericCellValue()));
							} else if (UnDangGoodsInd.getCellType() == 1) {
								slotmsgdtl.setUnDangGoodsInd(UnDangGoodsInd.getStringCellValue().trim());
							} else if (UnDangGoodsInd.getCellType() == 2) {
								slotmsgdtl.setUnDangGoodsInd(UnDangGoodsInd.getStringCellValue().trim());
							} else if (UnDangGoodsInd.getCellType() == 3 || UnDangGoodsInd.getCellType() == 4 || UnDangGoodsInd.getCellType() == 5) {
								slotmsgdtl.setUnDangGoodsInd("");

							} else {
								quantityAlert = " UnDangGoodsInd should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " UnDangGoodsInd should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 73th cell
						Cell FlashPoint = rowNext.getCell((short) 73);
						try {
							if (FlashPoint == null)
								slotmsgdtl.setFlashPoint("");
							else if (FlashPoint.getCellType() == Cell.CELL_TYPE_NUMERIC) {
								slotmsgdtl.setFlashPoint(String.valueOf(FlashPoint.getNumericCellValue()));
							} else if (FlashPoint.getCellType() == 1) {
								slotmsgdtl.setFlashPoint(FlashPoint.getStringCellValue().trim());
							} else if (FlashPoint.getCellType() == 2) {
								slotmsgdtl.setFlashPoint(FlashPoint.getStringCellValue().trim());
							} else if (FlashPoint.getCellType() == 3 || FlashPoint.getCellType() == 4 || FlashPoint.getCellType() == 5) {
								slotmsgdtl.setFlashPoint("");

							} else {
								quantityAlert = " FlashPoint should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " FlashPoint should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 74th cell
						Cell TempUnit = rowNext.getCell((short) 74);
						try {
							if (TempUnit == null)
								slotmsgdtl.setTempUnit("");
							else if (TempUnit.getCellType() == Cell.CELL_TYPE_NUMERIC) {
								slotmsgdtl.setTempUnit(String.valueOf(TempUnit.getNumericCellValue()));
							} else if (TempUnit.getCellType() == 1) {
								slotmsgdtl.setTempUnit(TempUnit.getStringCellValue().trim());
							} else if (TempUnit.getCellType() == 2) {
								slotmsgdtl.setTempUnit(TempUnit.getStringCellValue().trim());
							} else if (TempUnit.getCellType() == 3 || TempUnit.getCellType() == 4 || TempUnit.getCellType() == 5) {
								slotmsgdtl.setTempUnit("");

							} else {
								quantityAlert = " TempUnit should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " TempUnit should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 75th cell
						Cell StorageReqdangGoods = rowNext.getCell((short) 75);
						try {
							if (StorageReqdangGoods == null)
								slotmsgdtl.setStorageReqdangGoods("");
							else if (StorageReqdangGoods.getCellType() == Cell.CELL_TYPE_NUMERIC) {
								slotmsgdtl.setStorageReqdangGoods(String.valueOf(StorageReqdangGoods.getNumericCellValue()));
							} else if (StorageReqdangGoods.getCellType() == 1) {
								slotmsgdtl.setStorageReqdangGoods(StorageReqdangGoods.getStringCellValue().trim());
							} else if (StorageReqdangGoods.getCellType() == 2) {
								slotmsgdtl.setStorageReqdangGoods(StorageReqdangGoods.getStringCellValue().trim());
							} else if (StorageReqdangGoods.getCellType() == 3) {
								slotmsgdtl.setStorageReqdangGoods(StorageReqdangGoods.getStringCellValue().trim());
							} else if (StorageReqdangGoods.getCellType() == 4 || StorageReqdangGoods.getCellType() == 5) {
								slotmsgdtl.setStorageReqdangGoods("");

							} else {
								quantityAlert = " StorageReqdangGoods should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " StorageReqdangGoods should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 76th cell
						Cell Refgreq = rowNext.getCell((short) 76);
						try {
							if (Refgreq == null)
								slotmsgdtl.setRefgreq("");
							else if (Refgreq.getCellType() == 1) {
								slotmsgdtl.setRefgreq(Refgreq.getStringCellValue().trim());
							} else if (Refgreq.getCellType() == 2) {
								slotmsgdtl.setRefgreq(Refgreq.getStringCellValue().trim());
							} else if (Refgreq.getCellType() == 3 || Refgreq.getCellType() == 4 || Refgreq.getCellType() == 5) {
								slotmsgdtl.setRefgreq("");

							} else {
								quantityAlert = " Refgreq should not be empty." + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Refgreq should be string or alphanumeric." + "Excel file cannot be uploaded";
						}

						// 77th cell
						Cell MinTempreq = rowNext.getCell((short) 77);
						try {
							if (MinTempreq == null)
								slotmsgdtl.setMinTempreq("");
							else if (MinTempreq.getCellType() == 0) {
								slotmsgdtl.setMinTempreq(MinTempreq.getStringCellValue().trim());
							} else if (MinTempreq.getCellType() == 1) {
								slotmsgdtl.setMinTempreq(MinTempreq.getStringCellValue().trim());
							} else if (MinTempreq.getCellType() == 2) {
								slotmsgdtl.setMinTempreq(MinTempreq.getStringCellValue().trim());
							} else if (MinTempreq.getCellType() == 3 || MinTempreq.getCellType() == 4 || MinTempreq.getCellType() == 5) {
								slotmsgdtl.setMinTempreq("");

							} else {
								quantityAlert = " MinTempreq be in  Date code. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {// quantityAlert =
							// " MinTempreq should be in string or alphanumeric. "
							// + "Excel file cannot be uploaded";
							System.out.println("Exception = " + ex);

						}

						// 78th cell
						Cell MaxTempreq = rowNext.getCell((short) 78);
						try {
							if (MaxTempreq == null)
								slotmsgdtl.setMaxTempreq("");
							else if (MaxTempreq.getCellType() == 0) {
								/*
								 * long maxTemp = (long)
								 * MaxTempreq.getNumericCellValue();
								 * slotmsgdtl.setMaxTempreq
								 * (Long.toString(maxTemp));
								 */
								slotmsgdtl.setMaxTempreq(MaxTempreq.getStringCellValue().trim());
							} else if (MaxTempreq.getCellType() == 1) {
								slotmsgdtl.setMaxTempreq(MaxTempreq.getStringCellValue().trim());
							} else if (MaxTempreq.getCellType() == 2) {
								slotmsgdtl.setMaxTempreq(MaxTempreq.getStringCellValue().trim());
							} else if (MaxTempreq.getCellType() == 3 || MaxTempreq.getCellType() == 4 || MaxTempreq.getCellType() == 5) {
								slotmsgdtl.setMaxTempreq("");

							} else {
								/*
								 * quantityAlert =
								 * " MaxTempreq be in  Date code. " +
								 * "Excel file cannot be uploaded";
								 */

								break loop1;
							}
						} catch (Exception ex) {/*
												 * quantityAlert =
												 * " MaxTempreq should be in  Number. "
												 * +
												 * "Excel file cannot be uploaded"
												 * ;
												 */
							System.out.println("Exception =" + ex);
						}

						// 79h cell
						Cell TempUnit1 = rowNext.getCell((short) 79);
						try {
							if (TempUnit1 == null)
								slotmsgdtl.setTempUnit("");
							else if (TempUnit1.getCellType() == 0) {
								/*
								 * long mixTemp = (long)
								 * TempUnit1.getNumericCellValue();
								 */
								slotmsgdtl.setTempUnit(TempUnit1.getStringCellValue().trim());
							} else if (TempUnit1.getCellType() == 1) {
								/*
								 * long mixTemp = (long)
								 * TempUnit1.getNumericCellValue();
								 * slotmsgdtl.setTempUnit
								 * (Long.toString(mixTemp));
								 */
								slotmsgdtl.setTempUnit(TempUnit1.getStringCellValue().trim());
							} else if (TempUnit1.getCellType() == 2) {
								/*
								 * long mixTemp = (long)
								 * TempUnit1.getNumericCellValue();
								 * slotmsgdtl.setTempUnit
								 * (Long.toString(mixTemp));
								 */
								slotmsgdtl.setTempUnit(TempUnit1.getStringCellValue().trim());
							} else if (TempUnit1.getCellType() == 3 || TempUnit1.getCellType() == 4 || TempUnit1.getCellType() == 5) {
								slotmsgdtl.setTempUnit("");

							} else {
								quantityAlert = " TempUnit should be String. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " MaxTempreq should be in  Number. " + "Excel file cannot be uploaded";
						}
						detailList.add(slotmsgdtl);

					}
					i++;

				}
				if (quantityAlert.isEmpty()) {
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String userId = userDetails.getUserId();
					alert = objtsSlotMessageDAO.TSuploadFile(slotmsg, detailList, userId);

				} else {
					alert = quantityAlert;

				}
			} else {
				alert = quantityAlert;
			}

		} catch (Exception e) {
			e.printStackTrace();
			alert = "unable to upload file";
		}

		return alert;

	}

	@Override
	public String uploadNewFormatFile(MultipartFile file) {


		String alert = "";
		ArrayList detailList = new ArrayList();

		ArrayList detailList1 = new ArrayList();
		try {
			String quantityAlert = "";
			boolean check = true;
			InputStream myxls = file.getInputStream();
			String fileExtn = GetFileExtension(file.getOriginalFilename());
			org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
			// workBook
			// org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
			// WorkBook
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
								// WorkBook

			TsSlotMessageBean slotmsg = new TsSlotMessageBean();
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_xssf = new HSSFWorkbook(fs);

				sheet = wb_xssf.getSheetAt(0);
			}
			Row row1 = sheet.getRow(0);

			if (row1 == null) {
				quantityAlert = "Line code is empty. Excel file cannot be uploaded.";
				check = false;

			} else {
				// code added on 9.1.2015
				Cell Linecode = row1.getCell((short) 1);
				if (Linecode == null) {
					quantityAlert = "Line code is empty. Excel file cannot be uploaded.";
					check = false;

				} else {

					if ("MARSALINER".equals(Linecode.getStringCellValue()) || "TGX".equals(Linecode.getStringCellValue()) || "TASS".equals(Linecode.getStringCellValue())) {
						slotmsg.setLineCode(Linecode.getStringCellValue().trim());
					} else {
						quantityAlert = "Line code must be MARSALINER, TASS or TGX(only for these ports KWSWK,SADMM,BHBAH,ADANI,IMICT,IJNPT,GTI,NSIGT,NSICT,BMCT,ICT,UQR,BMT,IQBGT,IQSJ,INHZA in TGX). Excel file cannot be uploaded.";
						check = false;
					}

				}
				// end
			}

			if (check) {
				Row row2 = sheet.getRow(1);
				if (row2 == null) {
					quantityAlert = "Voyage Agent Code. Excel file cannot be uploaded.";
					check = false;

				} else {
					// code added on 9.1.2015

					Cell VoyageAgentCode = row2.getCell((short) 1);
					if (VoyageAgentCode == null) {
						quantityAlert = "Voyage Agent Code is empty. Excel file cannot be uploaded.";
						check = false;

					} else {

						long Agentcode = (long) VoyageAgentCode.getNumericCellValue();
						if (Agentcode == 19447) {
							slotmsg.setVoyAgentCode(Long.toString(Agentcode).trim());
						} else {
							quantityAlert = "VOYAGE AGENT CODE must be 19447 . Excel file cannot be uploaded.";
							check = false;
						}
					}
					// end

				}

			}

			if (check) {
				Row row3 = sheet.getRow(2);
				if (row3 == null) {
					quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell Vessel = row3.getCell((short) 1);
					if (Vessel == null) {
						quantityAlert = "Vessel name is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						// long vessel =(long) Vessel.getNumericCellValue();

						if (objtsSlotMessageDAO.checkVessel(Vessel.getStringCellValue().trim()) == 0) {
							quantityAlert += Vessel.getStringCellValue() + " : Vessel is not available or wrong ";
							check = false;

						} else {
							slotmsg.setVessel(objtsSlotMessageDAO.getVesselCode(Vessel.getStringCellValue().trim()));
						}

					}

				}

			}
			if (check) {
				Row row4 = sheet.getRow(3);
				if (row4 == null) {
					quantityAlert = "AgentVoyageNumber is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell AgentVoyageNumber = row4.getCell((short) 1);
					if (AgentVoyageNumber == null) {
						quantityAlert = "Agent Voyage Number is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						// long voyNumber =(long)
						// AgentVoyageNumber.getNumericCellValue();

						if (objtsSlotMessageDAO.checkVoyage(AgentVoyageNumber.getStringCellValue().trim()) == 0) {
							quantityAlert += AgentVoyageNumber.getStringCellValue() + " : Voyage is not available or wrong ";
							check = false;

						} else {
							slotmsg.setAgentVoyageNumber(AgentVoyageNumber.getStringCellValue().trim());
						}

					}

				}

			}
			if (check) {
				Row row5 = sheet.getRow(4);
				if (row5 == null) {
					quantityAlert = "Port is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell Port = row5.getCell((short) 1);
					if (Port == null) {
						quantityAlert = "Port is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						// long port = (long)Port.getNumericCellValue();
						// slotmsg.setPort(Long.toString(port));
						if (objtsSlotMessageDAO.checkPort(Port.getStringCellValue().trim()) == 0) {
							quantityAlert = Port.getStringCellValue() + " : Port code are not available or wrong ";
							check = false;

						} else {
							slotmsg.setPort(Port.getStringCellValue().trim());
						}

					}

				}

			}
			if (check) {
				Row row6 = sheet.getRow(5);
				if (row6 == null) {
					quantityAlert = "Sailing date empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell sailingDate = row6.getCell((short) 1);
					if (sailingDate == null) {
						quantityAlert = "sailingDate is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						java.util.Date saildate = sailingDate.getDateCellValue();
						String DateNo = new SimpleDateFormat("DD").format(saildate);
						String Month = new SimpleDateFormat("MMM").format(saildate);
						String Year = new SimpleDateFormat("yyyy").format(saildate);
						String todaydate = null;
						int Date = saildate.getDate();
						System.out.println("Date =" + Date);
						if (Date < 10)
							todaydate = "0" + Date;
						else
							todaydate = "" + Date;
						String Saildate = "" + todaydate + "-" + Month + "-" + Year;

						slotmsg.setSailingDate(Saildate);

					}

				}

			}
			if (check) {
				Row row7 = sheet.getRow(6);
				if (row7 == null) {
					quantityAlert = "Rotation Number empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell rotationNo = row7.getCell((short) 1);
					if (rotationNo == null) {
						quantityAlert = "rotationNo is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						long rotNo = (long) rotationNo.getNumericCellValue();
						slotmsg.setRotationNo(Long.toString(rotNo));

					}

				}

			}

			if (check) {
				Row row8 = sheet.getRow(7);
				if (row8 == null) {
					quantityAlert = "Message Type empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell messageType = row8.getCell((short) 1);
					if (messageType == null) {
						quantityAlert = "messageType is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {

						slotmsg.setMessageType(messageType.getStringCellValue());
					}

				}

			}
			if (check) {
				Row row9 = sheet.getRow(8);
				if (row9 == null) {
					quantityAlert = "No of Instalment empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell NumberofInstall = row9.getCell((short) 1);
					if (NumberofInstall == null) {
						quantityAlert = "No of Instalment is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						long NoofInstall = (long) NumberofInstall.getNumericCellValue();
						System.out.println("Messagetype=" + NoofInstall);
						slotmsg.setNumberofInstall(Long.toString(NoofInstall));

					}
				}

			}
			if (check) {
				boolean flag = true;
				int i = 11;
				loop1: while (flag) {

					TsSlotMessageDtl slotmsgdtl = new TsSlotMessageDtl();
					Row rowNext = sheet.getRow(i);

					if (rowNext == null) {
						System.out.print("Row is Empty");
						flag = false;

					} else if (rowNext.getCell((short) 23) == null || rowNext.getCell((short) 23).getCellType() == 3) {
						break loop1;

					} else {
						// Cell bay = rowNext.getCell((short) 0);
						// if (bay == null)
						// slotmsgdtl.setSl_no(0);
						// else
						// slotmsgdtl.setSl_no(
						// (int) bay.getNumericCellValue());

						Cell BillLoadingNo = rowNext.getCell((short) 23);
						// 2cell
						try {
							if (BillLoadingNo == null)
								quantityAlert = "Bill of loading number is Empty. Excel file cannot be uploaded.";

							else if (BillLoadingNo.getCellType() == 0) {
								try {
									slotmsgdtl.setBillLoadingNo(BillLoadingNo.getStringCellValue());
									System.out.println("BillLoading No :" + BillLoadingNo.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										System.out.println("Exception of the billofloading =" + ex);
										long bolNo = (long) BillLoadingNo.getNumericCellValue();
										slotmsgdtl.setBillLoadingNo(Long.toString(bolNo));

									}
								}

							}

							else if (BillLoadingNo.getCellType() == 1) {
								try {
									slotmsgdtl.setBillLoadingNo(BillLoadingNo.getStringCellValue().trim());
									System.out.println("BillLoading No :" + BillLoadingNo.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										System.out.println("Exception of the billofloading =" + ex);
										long bolNo = (long) BillLoadingNo.getNumericCellValue();
										slotmsgdtl.setBillLoadingNo(Long.toString(bolNo).trim());

									}
								}

							} else if (BillLoadingNo.getCellType() == 2) {
								try {
									slotmsgdtl.setBillLoadingNo(BillLoadingNo.getStringCellValue().trim());
									System.out.println("BillLoading No :" + BillLoadingNo.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										System.out.println("Exception of the billofloading =" + ex);
										long bolNo = (long) BillLoadingNo.getNumericCellValue();
										slotmsgdtl.setBillLoadingNo(Long.toString(bolNo).trim());

									}
								}

							}

							else if (BillLoadingNo.getCellType() == 3 || BillLoadingNo.getCellType() == 4 || BillLoadingNo.getCellType() == 5) {
								slotmsgdtl.setBillLoadingNo("");

							} else {
								quantityAlert = "BillLoadingNo should be in String. " + "Excel file cannot be uploaded";
								break loop1;

							}
						} catch (Exception ex) {
							quantityAlert = "BillLoadingNo should be in String Excel file cannot be uploaded";
							System.out.println("Exception of the billofloading =" + ex);
						}

						Cell custcell = rowNext.getCell((short) 0);
						try {
							if (custcell == null) {
								quantityAlert = "Customer is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (custcell.getCellType() == 1 || custcell.getCellType() == 2) {
								if (objtsSlotMessageDAO.checkCustomer(custcell.getStringCellValue().trim()) == 0) {
									quantityAlert = custcell.getStringCellValue() + " : Customer are not available or wrong ";
									check = false;
									break loop1;
								} else {
									slotmsgdtl.setMlo(custcell.getStringCellValue().trim());
								}

							} else if (custcell.getCellType() == 3 || custcell.getCellType() == 4 || custcell.getCellType() == 5) {
								slotmsgdtl.setMlo("");

							} else {
								quantityAlert = "Customer  should be in  Alpha code. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Customer  should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						Cell isocodecell = rowNext.getCell((short) 3);
						try {
							if (isocodecell == null) {
								quantityAlert = "ISO CODE is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (isocodecell.getCellType() == 1 || isocodecell.getCellType() == 2) {

								slotmsgdtl.setIsocode(isocodecell.getStringCellValue().trim());

							} else if (isocodecell.getCellType() == 3 || isocodecell.getCellType() == 4 || isocodecell.getCellType() == 5) {
								slotmsgdtl.setIsocode("");

							} else if (isocodecell.getCellType() == 0) {
								slotmsgdtl.setIsocode(String.valueOf(isocodecell.getNumericCellValue()));

							}
						} catch (Exception ex) {
							// quantityAlert =
							// "Customer  should be in  string or Alpha numeric. "
							// + "Excel file cannot be uploaded";
						}

						slotmsgdtl.setPartneringLine(slotmsg.getLineCode());

						slotmsgdtl.setPartneringAgentCode(slotmsg.getVoyAgentCode());

						Cell polorgin = rowNext.getCell((short) 8);
						try {
							if (polorgin == null) {
								quantityAlert = "port code of orgin is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (polorgin.getCellType() == 1) {

								if (objtsSlotMessageDAO.checkPort(polorgin.getStringCellValue().trim()) == 0) {
									quantityAlert = polorgin.getStringCellValue() + " : Port code of orgin are not available or wrong ";
									check = false;
									break loop1;
								} else {
									slotmsgdtl.setPolorgin(polorgin.getStringCellValue().trim());
								}

							} else if (polorgin.getCellType() == 3 || polorgin.getCellType() == 4 || polorgin.getCellType() == 5) {
								slotmsgdtl.setPolorgin("");
								quantityAlert = "port code of orgin is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "POL-Origin should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "POL-Origin should be in string or alphanumeric. " + "Excel file cannot be uploaded";

						}
						// ************************//

						// 4th cell
						Cell polloading = rowNext.getCell((short) 9);
						try {
							if (polloading == null) {
								quantityAlert = "port code of loading is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (polloading.getCellType() == 1) {
								if (objtsSlotMessageDAO.checkPort(polloading.getStringCellValue().trim()) == 0) {
									quantityAlert = polloading.getStringCellValue() + " : Port code of loading are not available or wrong ";
									check = false;
									break loop1;
								} else {
									slotmsgdtl.setPolloading(polloading.getStringCellValue().trim());
								}

							} else if (polloading.getCellType() == 3 || polloading.getCellType() == 4 || polloading.getCellType() == 5) {
								slotmsgdtl.setPolloading("");
								quantityAlert = "port code of loading is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "Port code of loading should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "POL-Loading should be in string or alphanumeric. " + "Excel file cannot be uploaded";
						}
						// 5th cell
						Cell pod = rowNext.getCell((short) 10);
						try {
							if (pod == null) {
								quantityAlert = "port code of discharge is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (pod.getCellType() == 1 || pod.getCellType() == 2) {
								if (objtsSlotMessageDAO.checkPort(pod.getStringCellValue().trim()) == 0) {
									quantityAlert = pod.getStringCellValue() + " : Port code of discharge are not available or wrong ";
									check = false;
									break loop1;
								} else {
									slotmsgdtl.setPod(pod.getStringCellValue().trim());
								}

							} else if (pod.getCellType() == 3 || pod.getCellType() == 4 || pod.getCellType() == 5) {
								slotmsgdtl.setPod("");
								quantityAlert = "port code of discharge is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "Port code of discharge should be in  Alpha code. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Port code of discharge should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						// ************************//
						// 6th cell
						Cell fpod = rowNext.getCell((short) 11);
						try {
							if (fpod == null) {
								quantityAlert = "port of destination is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (fpod.getCellType() == 1 || fpod.getCellType() == 2) {
								if (objtsSlotMessageDAO.checkPort(fpod.getStringCellValue().trim()) == 0) {
									quantityAlert = fpod.getStringCellValue() + " : Port code of destination are not available or wrong ";
									break loop1;
								} else {
									slotmsgdtl.setFpod(fpod.getStringCellValue().trim());
								}

							} else if (fpod.getCellType() == 3 || fpod.getCellType() == 4 || fpod.getCellType() == 5) {
								slotmsgdtl.setFpod("");
								quantityAlert = "Port code of destination should be in  Alpha code. " + "Excel file cannot be uploaded";
								check = false;
								break loop1;

							} else {
								quantityAlert = "Port code of destination should be in  Alpha code. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Port code of destination should be in string or Alpha numeric. " + "Excel file cannot be uploaded";
						}
						// 7th cell

						slotmsgdtl.setDOL("");
						slotmsgdtl.setManifestRegNo("");

						slotmsgdtl.setTrdeCode("T");

						slotmsgdtl.setTransMode("S");

						// 11th cell
						Cell Container_Size = rowNext.getCell((short) 33);
						try {
							if (Container_Size == null)
								quantityAlert = "Container Size is empty.Excel file cannot be uploaded";
							else if (Container_Size.getCellType() == 0) {
								long contsize = (long) Container_Size.getNumericCellValue();
								slotmsgdtl.setdpwContainerSize(Long.toString(contsize));
							} else if (Container_Size.getCellType() == 1) {
								long contsize = (long) Container_Size.getNumericCellValue();
								slotmsgdtl.setdpwContainerSize(Long.toString(contsize));

							} else if (Container_Size.getCellType() == 2) {
								long contsize = (long) Container_Size.getNumericCellValue();
								slotmsgdtl.setdpwContainerSize(Long.toString(contsize));
							} else if (Container_Size.getCellType() == 3 || Container_Size.getCellType() == 4 || Container_Size.getCellType() == 5) {
								slotmsgdtl.setdpwContainerSize("");

							} else {
								quantityAlert = "Container_Size should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Container_Size should be number. " + "Excel file cannot be uploaded";
						}
						slotmsgdtl.setBOLOwnerName("");
						slotmsgdtl.setBOLOwnerAdd("");
						slotmsgdtl.setCargocode("F");
						slotmsgdtl.setCargoInd("N");
						slotmsgdtl.setStorageReqCode("");
						slotmsgdtl.setContServiceType("FCL/FCL");
						slotmsgdtl.setCountryOforgin(objtsSlotMessageDAO.checkPortIsoCode(slotmsgdtl.getPolorgin()));

						slotmsgdtl.setOrgConsName("");
						slotmsgdtl.setOrgConsAddress("");
						slotmsgdtl.setOrgVesselName("");
						slotmsgdtl.setOrgVoyageNo("");

						slotmsgdtl.setOrgBolNo("");
						slotmsgdtl.setOrgShipperName("");
						slotmsgdtl.setOrgShipperAdd("");

						// 26th cell
						Cell ShipperName = rowNext.getCell((short) 24);
						try {
							if (ShipperName == null)
								quantityAlert = "Shipper Name is Empty. Excel file cannot be uploaded";
							else if (ShipperName.getCellType() == 1) {
								slotmsgdtl.setShipperName(ShipperName.getStringCellValue().trim());
							} else if (ShipperName.getCellType() == 2) {
								slotmsgdtl.setShipperName(ShipperName.getStringCellValue().trim());
							} else if (ShipperName.getCellType() == 3 || ShipperName.getCellType() == 4 || ShipperName.getCellType() == 5) {
								slotmsgdtl.setShipperName("");

							} else {
								quantityAlert = " Shipper  Name   should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Shipper  Name   should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 27th cell
						Cell ShipperAdd = rowNext.getCell((short) 25);
						try {
							if (ShipperAdd == null)
								quantityAlert = "Shipper Address is Empty. Excel file cannot be uploaded";
							else if (ShipperAdd.getCellType() == 1) {
								slotmsgdtl.setShipperAdd(ShipperAdd.getStringCellValue().trim());
							} else if (ShipperAdd.getCellType() == 2) {
								slotmsgdtl.setShipperAdd(ShipperAdd.getStringCellValue().trim());
							} else if (ShipperAdd.getCellType() == 3 || ShipperAdd.getCellType() == 4 || ShipperAdd.getCellType() == 5) {
								slotmsgdtl.setShipperAdd("");

							} else {
								quantityAlert = " Shipper  Address   should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Shipper  Address   should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						slotmsgdtl.setShipperCountryCode(objtsSlotMessageDAO.checkPortIsoCode(slotmsgdtl.getPolorgin()));
						slotmsgdtl.setCNEECode("T9999");

						// 30th cell
						Cell CNEEName = rowNext.getCell((short) 26);
						try {
							if (CNEEName == null)
								quantityAlert = "Consignee Name is Empty. Excel file cannot be uploaded";
							else if (CNEEName.getCellType() == 1) {
								slotmsgdtl.setCNEEName(CNEEName.getStringCellValue().trim());
							} else if (CNEEName.getCellType() == 2) {
								slotmsgdtl.setCNEEName(CNEEName.getStringCellValue().trim());
							} else if (CNEEName.getCellType() == 3 || CNEEName.getCellType() == 4 || CNEEName.getCellType() == 5) {
								slotmsgdtl.setCNEEName("");

							} else {
								quantityAlert = " CNEE  Name should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CNEE  Name should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 31th cell
						Cell CNEEAddr = rowNext.getCell((short) 27);
						try {
							if (CNEEAddr == null)
								quantityAlert = "Consignee Address is Empty. Excel file cannot be uploaded";
							else if (CNEEAddr.getCellType() == 1) {
								slotmsgdtl.setCNEEAddr(CNEEAddr.getStringCellValue().trim());
							} else if (CNEEAddr.getCellType() == 2) {
								slotmsgdtl.setCNEEAddr(CNEEAddr.getStringCellValue().trim());
							} else if (CNEEAddr.getCellType() == 3 || CNEEAddr.getCellType() == 4 || CNEEAddr.getCellType() == 5) {
								slotmsgdtl.setCNEEAddr("");

							} else {
								quantityAlert = " CNEE  Address should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CNEE  Address should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}
						slotmsgdtl.setNotify1Code("");

						// 33th cell
						Cell Notify1Name = rowNext.getCell((short) 28);
						try {
							if (Notify1Name == null)
								quantityAlert = " Notify1 Name is Empty. Excel file cannot be uploaded";
							else if (Notify1Name.getCellType() == 1) {
								slotmsgdtl.setNotify1Name(Notify1Name.getStringCellValue().trim());
							} else if (Notify1Name.getCellType() == 2) {
								slotmsgdtl.setNotify1Name(Notify1Name.getStringCellValue().trim());
							} else if (Notify1Name.getCellType() == 3 || Notify1Name.getCellType() == 4 || Notify1Name.getCellType() == 5) {
								slotmsgdtl.setNotify1Name("");

							} else {
								quantityAlert = " Notify1Name should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Notify1Name should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 34th cell
						Cell Notify1Addr = rowNext.getCell((short) 29);
						try {
							if (Notify1Addr == null)
								quantityAlert = " Notify1 Address is Empty. Excel file cannot be uploaded";
							else if (Notify1Addr.getCellType() == 1) {
								slotmsgdtl.setNotify1Addrress(Notify1Addr.getStringCellValue().trim());
								System.out.println("Notify1Addr =" + Notify1Addr.getStringCellValue());
							} else if (Notify1Addr.getCellType() == 2) {
								slotmsgdtl.setNotify1Addrress(Notify1Addr.getStringCellValue().trim());
								System.out.println(Notify1Addr.getStringCellValue().trim());
							} else if (Notify1Addr.getCellType() == 3) {
								slotmsgdtl.setNotify1Addrress(Notify1Addr.getStringCellValue().trim());
							} else if (Notify1Addr.getCellType() == 4 || Notify1Addr.getCellType() == 5) {
								slotmsgdtl.setNotify1Addrress("");

							} else {
								quantityAlert = " Notify1Addr should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Notify1Addr should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}
						slotmsgdtl.setNotify2Code("");
						slotmsgdtl.setNotify2Name("");
						slotmsgdtl.setNotify1Addr("");
						slotmsgdtl.setNotify3Code("");
						slotmsgdtl.setNotify3Name("");
						slotmsgdtl.setNotify3Addr("");

						// 41th cell
						Cell MarkNumber = rowNext.getCell((short) 30);
						try {
							if (MarkNumber == null)
								quantityAlert = " Mark&Number is Empty. Excel file cannot be uploaded";
							else if (MarkNumber.getCellType() == 1) {
								slotmsgdtl.setMarkNumber(MarkNumber.getStringCellValue().trim());
							} else if (MarkNumber.getCellType() == 2) {
								slotmsgdtl.setMarkNumber(MarkNumber.getStringCellValue().trim());
							} else if (MarkNumber.getCellType() == 3 || MarkNumber.getCellType() == 4 || MarkNumber.getCellType() == 5) {
								slotmsgdtl.setMarkNumber("N/M");

							} else {
								quantityAlert = " MarkNumber should not be empty ." + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " MarkNumber should be string or alphanumeric ." + "Excel file cannot be uploaded";
						}

						// 42th cell
						slotmsgdtl.setCommCode(Long.toString(770000));

						// 43th cell
						Cell CommDesc = rowNext.getCell((short) 31);
						try {
							if (CommDesc == null)
								quantityAlert = " CommDesc is Empty. Excel file cannot be uploaded";
							else if (CommDesc.getCellType() == 1) {
								slotmsgdtl.setCommDesc(CommDesc.getStringCellValue().trim());
							} else if (CommDesc.getCellType() == 2) {
								slotmsgdtl.setCommDesc(CommDesc.getStringCellValue().trim());
							} else if (CommDesc.getCellType() == 3 || CommDesc.getCellType() == 4 || CommDesc.getCellType() == 5) {
								slotmsgdtl.setCommDesc("");

							} else {
								quantityAlert = " CommDesc  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CommDesc  should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}
						slotmsgdtl.setPackage(Long.toString(1));
						slotmsgdtl.setPackagetype("CONTAINER");

						slotmsgdtl.setPackagetypecode("CTR");

						slotmsgdtl.setContainerNo("");
						slotmsgdtl.setCheckDigit1("");
						slotmsgdtl.setCargoVolumeCube("");
						slotmsgdtl.setTotalQnty("");
						slotmsgdtl.setFrightTonne("");
						slotmsgdtl.setNoOfPallets("");
						slotmsgdtl.setSlacInd("");

						slotmsgdtl.setContCarriage("");
						slotmsgdtl.setRemarks("");

						// 56th cell
						Cell Containernumber1 = rowNext.getCell((short) 1);
						try {
							if (Containernumber1 == null)
								quantityAlert = " Containernumber is Empty. Excel file cannot be uploaded";
							else if (Containernumber1.getCellType() == 1) {
								slotmsgdtl.setContainernumber1(Containernumber1.getStringCellValue().trim());
							} else if (Containernumber1.getCellType() == 2) {
								slotmsgdtl.setContainernumber1(Containernumber1.getStringCellValue().trim());
							} else if (Containernumber1.getCellType() == 3 || Containernumber1.getCellType() == 4
									|| Containernumber1.getCellType() == 5) {
								slotmsgdtl.setContainernumber1("");

							} else {
								quantityAlert = " Containernumber1 should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " Containernumber1 should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 57th cell
						Cell CheckDigit1 = rowNext.getCell((short) 2);
						try {
							if (CheckDigit1 == null)
								// slotmsgdtl.setCheckdigit("");
								quantityAlert = " CheckDigit is Empty. Excel file cannot be uploaded";
							else if (CheckDigit1.getCellType() == 0) {
								long chkdigit1 = (long) CheckDigit1.getNumericCellValue();
								slotmsgdtl.setCheckDigit1(Long.toString(chkdigit1));
							} else if (CheckDigit1.getCellType() == 1) {
								long chkdigit1 = (long) CheckDigit1.getNumericCellValue();
								slotmsgdtl.setCheckDigit1(Long.toString(chkdigit1));
							} else if (CheckDigit1.getCellType() == 2) {
								long chkdigit1 = (long) CheckDigit1.getNumericCellValue();
								slotmsgdtl.setCheckDigit1(Long.toString(chkdigit1));
							} else if (CheckDigit1.getCellType() == 3 || CheckDigit1.getCellType() == 4 || CheckDigit1.getCellType() == 5) {
								slotmsgdtl.setCheckDigit1("");

							} else {
								quantityAlert = " CheckDigit1 should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CheckDigit1 should be Number. " + "Excel file cannot be uploaded";
						}

						// 58th cell
						Cell TareWeightMT = rowNext.getCell((short) 32);
						try {// code added on 9/1/2015
							if (TareWeightMT == null)
								quantityAlert = " TareWeight is Empty. Excel file cannot be uploaded";
							else if (TareWeightMT.getCellType() == 0) {
								double tarewt = 0.0;
								double tare = TareWeightMT.getNumericCellValue();
								String tarewieght = Double.toString(tare);

								if (tarewieght.charAt(1) == '.' && tarewieght.length() < 4) {
									tarewt = Double.parseDouble(tarewieght);
									slotmsgdtl.setTareWeightMT(tarewt);
								} else {
									quantityAlert = "TareWeight must be decimal(eg:2.2,2.4)" + "only one value accepted before & after '.' ";
									break loop1;
								}

								System.out.println("tarewt =" + tarewt);
							} else if (TareWeightMT.getCellType() == 1) {
								double tarewt = TareWeightMT.getNumericCellValue();

								slotmsgdtl.setTareWeightMT(tarewt);
							} else if (TareWeightMT.getCellType() == 2) {
								double tarewt = TareWeightMT.getNumericCellValue();

								slotmsgdtl.setTareWeightMT(tarewt);
							} else if (TareWeightMT.getCellType() == 3 || TareWeightMT.getCellType() == 4 || TareWeightMT.getCellType() == 5) {
								slotmsgdtl.setTareWeightMT(0);

							} else {
								quantityAlert = " TareWeightMT should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
							// end
						} catch (Exception ex) {

							quantityAlert = " TareWeightMT should be Number. " + "Excel file cannot be uploaded";
						}

						// 59th cell
						Cell SealNo = rowNext.getCell((short) 6);
						try {
							if (SealNo == null)
								quantityAlert = " SealNo is Empty. Excel file cannot be uploaded";
							else if (SealNo.getCellType() == 0) {
								// long seal =
								// (long)SealNo.getNumericCellValue();
								try {
									slotmsgdtl.setSealNo(SealNo.getStringCellValue().trim());
								} catch (Exception ex) {
									if (ex.getMessage() != null) {
										long SNo = (long) SealNo.getNumericCellValue();
										slotmsgdtl.setSealNo(Long.toString(SNo));
									}
								}

							} else if (SealNo.getCellType() == 1) {
								// long seal =
								// (long)SealNo.getStringCellValue();
								slotmsgdtl.setSealNo(SealNo.getStringCellValue().trim());
							} else if (SealNo.getCellType() == 2) {
								slotmsgdtl.setSealNo(SealNo.getStringCellValue().trim());
							} else if (SealNo.getCellType() == 3 || SealNo.getCellType() == 4 || SealNo.getCellType() == 5) {
								slotmsgdtl.setSealNo("");

							} else {
								quantityAlert = " SealNo should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " SealNo should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}
						slotmsgdtl.setMarksNum1("N/M");

						// 61th cell
						Cell CargoDesc = rowNext.getCell((short) 31);
						try {
							if (CargoDesc == null)
								slotmsgdtl.setCargoDesc("");
							else if (CargoDesc.getCellType() == 1) {
								// long cargodesc =
								// (long)CargoDesc.getNumericCellValue();
								slotmsgdtl.setCargoDesc1(CargoDesc.getStringCellValue().trim());

							} else if (CargoDesc.getCellType() == 2) {

								slotmsgdtl.setCargoDesc1(CargoDesc.getStringCellValue());

							} else if (CargoDesc.getCellType() == 3) {

								slotmsgdtl.setCargoDesc1(CargoDesc.getStringCellValue());

							} else if (CargoDesc.getCellType() == 4 || CargoDesc.getCellType() == 5) {
								slotmsgdtl.setCargoDesc("");

							} else {
								quantityAlert = " CargoDesc should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CargoDesc should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}
						slotmsgdtl.setNewIndicator("N");

						// 63th cell
						Cell CommtyCode = rowNext.getCell((short) 6);
						try {
							// code added on 9/1/2015
							if (CommtyCode == null)
								slotmsgdtl.setCommtyCode("");
							else if (CommtyCode.getCellType() == 0) {
								try {
									long commtycode = (long) CommtyCode.getNumericCellValue();
									if (commtycode == 770000) {
										slotmsgdtl.setCommtyCode(Long.toString(commtycode));
									} else {
										quantityAlert = " Commodity code must be 770000 " + "Excel file cannot be uploaded";
										break loop1;
									}
								} catch (Exception ex) {
									if (ex != null) {
										slotmsgdtl.setCommtyCode(CommtyCode.getStringCellValue());
									}
								}
							} else if (CommtyCode.getCellType() == 1) {

								try {
									long commtycode = (long) CommtyCode.getNumericCellValue();
									slotmsgdtl.setCommtyCode(Long.toString(commtycode));
								} catch (Exception ex) {
									if (ex != null) {
										slotmsgdtl.setCommtyCode(CommtyCode.getStringCellValue());
									}
								}
							} else if (CommtyCode.getCellType() == 2) {
								try {
									long commtycode = (long) CommtyCode.getNumericCellValue();
									slotmsgdtl.setCommtyCode(Long.toString(commtycode));
								} catch (Exception ex) {
									if (ex != null) {
										slotmsgdtl.setCommtyCode(CommtyCode.getStringCellValue());
									}
								}
							} else if (CommtyCode.getCellType() == 3 || CommtyCode.getCellType() == 4 || CommtyCode.getCellType() == 5) {
								slotmsgdtl.setCommtyCode("");

							} else {
								quantityAlert = " CommtyCode should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
							// end
						} catch (Exception ex) {
							quantityAlert = " CommtyCode should be Number. " + "Excel file cannot be uploaded";
						}
						slotmsgdtl.setCNEEPackage(Long.toString(1));

						slotmsgdtl.setPackageType1("CONTAINER");
						slotmsgdtl.setPackageTypeCode1("CTR");

						slotmsgdtl.setNoofPallets1("");

						// 68th cell
						Cell CNEEWeightKg = rowNext.getCell((short) 34);
						try {
							if (CNEEWeightKg == null)
								quantityAlert = " Consignment Weight in Kg is Empty. Excel file cannot be uploaded";
							else if (CNEEWeightKg.getCellType() == 0) {
								long cneeweight = (long) CNEEWeightKg.getNumericCellValue();
								slotmsgdtl.setCNEEWeightKg(Long.toString(cneeweight));
							} else if (CNEEWeightKg.getCellType() == 1) {
								long cneeweight = (long) CNEEWeightKg.getNumericCellValue();
								slotmsgdtl.setCNEEWeightKg(Long.toString(cneeweight));
							} else if (CNEEWeightKg.getCellType() == 2) {
								long cneeweight = (long) CNEEWeightKg.getNumericCellValue();
								slotmsgdtl.setCNEEWeightKg(Long.toString(cneeweight));
							} else if (CNEEWeightKg.getCellType() == 3 || CNEEWeightKg.getCellType() == 4 || CNEEWeightKg.getCellType() == 5) {
								slotmsgdtl.setCNEEWeightKg("");

							} else {
								quantityAlert = " CNEEWeightKg should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = " CNEEWeightKg should be Number. " + "Excel file cannot be uploaded";
						}

						slotmsgdtl.setCNEEVolumeCube("");
						slotmsgdtl.setDangGoodsInd("N");
						slotmsgdtl.setIMOClassNo("");
						slotmsgdtl.setUnDangGoodsInd("");
						slotmsgdtl.setFlashPoint("");
						slotmsgdtl.setTempUnit("");
						slotmsgdtl.setStorageReqdangGoods("");
						slotmsgdtl.setRefgreq("N");
						slotmsgdtl.setMinTempreq("");
						slotmsgdtl.setMaxTempreq("");
						slotmsgdtl.setTempUnit("");
						detailList.add(slotmsgdtl);
					}
					i++;

				}
				if (quantityAlert.isEmpty()) {
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String userId = userDetails.getUserId();
					alert = objtsSlotMessageDAO.TSuploadFile(slotmsg, detailList, userId);

				} else {
					alert = quantityAlert;

				}
			} else {
				alert = quantityAlert;
			}

		} catch (Exception e) {
			e.printStackTrace();
			alert = "unable to upload file";
		}

		return alert;

	
		
	}

}
