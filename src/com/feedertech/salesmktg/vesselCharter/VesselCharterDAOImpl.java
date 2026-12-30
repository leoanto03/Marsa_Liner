package com.feedertech.salesmktg.vesselCharter;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class VesselCharterDAOImpl implements VesselCharterDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

 	
	@SuppressWarnings( "deprecation ")
	@Override
	public VesselCharterResultBean chartersave(VesselCharterBean charterbean) throws CustomException {
		VesselCharterResultBean charter = new VesselCharterResultBean();
		boolean isSuccess = false;
		
		int countcheck=0;
		try {

			
			countcheck = jdbcTemplate.queryForInt(VesselCharterQueryUtil.CHECK_VESSEL_DATE, new Object[] {charterbean.getVesselCode(), charterbean.getCharterfromdate(), charterbean.getChartertodate() });
			if (countcheck == 0) {
				int iTemp = jdbcTemplate.update(VesselCharterQueryUtil.InsertCharter, charterbean.getVesselCode(), charterbean.getCharterfromdate(), charterbean.getChartertodate(),
						charterbean.getCharteramount());
				if (iTemp > 0) {
					isSuccess = true;
					charter.setSuccess(isSuccess);
					charter.setErrormessage( "Saved successfully ");

				}
			} else {
				charter.setErrormessage( " Vessel Code Alredy Mapped For this Charter From Date & To Date.Excel file cannot be uploaded ");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return charter;

	}

	@Override
	public List<VesselCharterBean> getList(int limit, int offset) throws CustomException {
		List<VesselCharterBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(VesselCharterQueryUtil.List, new BeanPropertyRowMapper<>(VesselCharterBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3739","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public VesselCharterBean edit(String charterid) throws CustomException {
		VesselCharterBean bean = new VesselCharterBean();
		try {

			Map row = jdbcTemplate.queryForMap(VesselCharterQueryUtil.editlist, charterid);

			bean.setVesselCode((String) row.get("vesselCode"));
			bean.setCharterfromdate((String) row.get("charterfromdate"));
			bean.setChartertodate((String) row.get("chartertodate"));
			bean.setCharteramount(Double.parseDouble((String.valueOf(row.get("charteramount")))));
			

		} catch (Exception e) {
			e.printStackTrace();

		}
		return bean;
	}

	@Override
	public VesselCharterResultBean update(VesselCharterBean charterbean) throws CustomException {

		VesselCharterResultBean bean = new VesselCharterResultBean();
		boolean isSuccess = false;
		try {

			int iTemp = jdbcTemplate.update(VesselCharterQueryUtil.UPDATE_HDR, charterbean.getVesselCode(), charterbean.getCharterfromdate(), charterbean.getChartertodate(),
					charterbean.getCharteramount(), charterbean.getCharterid());

			if (iTemp > 0) {
				isSuccess = true;
				bean.setSuccess(isSuccess);

			}
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}

	@Override
	public boolean delete(String smtpid) throws CustomException {
		boolean isdeleted = false;
		try {
			jdbcTemplate.update(VesselCharterQueryUtil.delete_DTL, smtpid);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}

	@SuppressWarnings( "deprecation ")
	@Override
	public int checkVessel(String vesselCode) throws CustomException {
		int isVessel = 0;
		try {
			isVessel = jdbcTemplate.queryForInt(VesselCharterQueryUtil.CHECK_VESSEL, new Object[] { vesselCode, vesselCode });

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isVessel;
	}

	@Override
	public String savefile(ArrayList<VesselCharterBean> chartbean, VesselCharterBean objFileUploadBean) throws CustomException {
		VesselCharterResultBean bean = new VesselCharterResultBean();
		String msg =  " ";
		int value = 0;
		try {
			for (int index = 0; index < chartbean.size(); index++) {

				Object[] params1 = new Object[] { chartbean.get(index).getVesselCode(), chartbean.get(index).getCharterfromdate(), chartbean.get(index).getChartertodate(),
						chartbean.get(index).getCharteramount() };

				value = jdbcTemplate.update(VesselCharterQueryUtil.InsertCharter, params1);
			}

			if (value != 0) {
				msg =  " Rows uploaded successfully! ";
			} else {
				msg = msg +  "File Upload Failed! ";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}

	@SuppressWarnings( "deprecation ")
	@Override
	public int uploadFile(String vesselCode, String charterfromdate, String chartertodate) throws CustomException {
		int count = 0;

		try {

			count = jdbcTemplate.queryForInt(VesselCharterQueryUtil.CHECK_VESSEL_DATE, new Object[] { vesselCode, charterfromdate, chartertodate });
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
	}

	@Override
	public List<VesselCharterBean> getExceldetail(VesselCharterBean reffbean) {

		List<VesselCharterBean> listbean = new ArrayList<>();

		try {
			String chfromdate = reffbean.getCharterfromdate();
			String chtodate = reffbean.getChartertodate();

			String query =  "select  rvc_mnl_charter_id as charterid,vessel_code as vesselCode,to_char(chfrom_date,'DD-MM-YYYY HH24:MI:SS') as charterfromdate, "
					+  "to_char(chto_date,'DD-MM-YYYY HH24:MI:SS') as chartertodate,rvccharteramt as charteramount from rvc_manual_charter  ";

			if (chfromdate != null && ! " ".equals(chfromdate)) {
				query = query +  " WHERE  chfrom_date >=  " +  "to_date(' " + chfromdate +  "','DD-MM-YYYY HH24:MI:SS') ";
			}

			if (chtodate != null && ! " ".equals(chtodate)) {
				query = query +  "  AND chto_date <=  " +  "to_date(' " + chtodate +  "','DD-MM-YYYY HH24:MI:SS') ";
			}

			query = query +  " order by vessel_code asc  ";
					
			listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(VesselCharterBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return listbean;
	}

	@Override
	public List<VesselCharterBean> viewReport(VesselCharterBean bean) {
		List<VesselCharterBean> listbean = new ArrayList<>();

		try {
			String chfromdate = bean.getCharterfromdate();
			String chtodate = bean.getChartertodate();

			String query =  "select  rvc_mnl_charter_id as charterid,vessel_code as vesselCode,to_char(chfrom_date,'DD-MM-YYYY HH24:MI:SS') as charterfromdate, "
					+  "to_char(chto_date,'DD-MM-YYYY HH24:MI:SS') as chartertodate,rvccharteramt as charteramount from rvc_manual_charter  ";

			if (chfromdate != null && ! " ".equals(chfromdate)) {
				query = query +  " WHERE  chfrom_date >=  " +  "to_date(' " + chfromdate +  "','DD-MM-YYYY ') ";
			}

			if (chtodate != null && ! " ".equals(chtodate)) {
				query = query +  "  AND chto_date <=  " +  "to_date(' " + chtodate +  "','DD-MM-YYYY ') ";
			}

			query = query +  " order by chfrom_date asc  ";
					System.out.print(query);
			listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(VesselCharterBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return listbean;
	}
 
	@Override
	public String portMemoUploadfile(MultipartFile file) {
	    VesselCharterBean headerBean = new VesselCharterBean();
	    String fileName = file.getOriginalFilename();
	    Iterator<Row> rowIterator = null;
	    Workbook workbook = null;
	    String message =  " ";
	    try {
			String filePath = ""; 
			String fileExtn = GetFileExtension(fileName);
	        if (fileName.endsWith( "xls")) {
	            workbook = new HSSFWorkbook(file.getInputStream());
	            HSSFSheet sheet = (HSSFSheet) workbook.getSheetAt(0);
	            rowIterator = sheet.rowIterator();
	        } else if (fileName.endsWith( "xlsx")) {
	            workbook = new XSSFWorkbook(file.getInputStream());
	            XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
	            rowIterator = sheet.rowIterator();
	        } else {
	            System.out.println( "Not a valid file format ");
	        }

	        int rowCnt = 0;
	        int cellInd = 0;
	        ArrayList<VesselCharterBean> detailBean1 = new ArrayList<>(); // Create the list outside the loop
	        while (rowIterator.hasNext()) {
	            Row row = rowIterator.next();
	            rowCnt += 1;
	            if (rowCnt >= 1) {
	                Iterator<Cell> cellIterator = row.cellIterator();
	                while (cellIterator.hasNext()) {
	                    Cell cell = cellIterator.next();
	                    switch (cell.getCellType()) {
	                        case Cell.CELL_TYPE_STRING:
	                            if (cellInd == 1) {
	                                headerBean.setPortIso(cell.getStringCellValue().trim());
	                            } else if (cellInd == 2) {
	                                headerBean.setPortName(cell.getStringCellValue().trim());
	                            } else if (cellInd == 3) {
	                                headerBean.setPortAuthority(cell.getStringCellValue().trim());
	                            } else if (cellInd == 4) {
	                                headerBean.setTerminalName(cell.getStringCellValue().trim());
	                            } else if (cellInd == 5) {
	                                headerBean.setPortOperator(cell.getStringCellValue().trim());
	                            } else if (cellInd == 6) {
	                                headerBean.setStevedoringComp(cell.getStringCellValue().trim());
	                            } else if (cellInd == 7) {
	                                headerBean.setMlwMeters(cell.getStringCellValue().trim());
	                            } else if (cellInd == 8) {
	                                headerBean.setGravityOfWater(cell.getStringCellValue().trim());
	                            } else if (cellInd == 9) {
	                                headerBean.setRestrictions(cell.getStringCellValue().trim());
	                            } else if (cellInd == 10) {
	                                headerBean.setTidalRange(cell.getStringCellValue().trim());
	                            } else if (cellInd == 11) {
	                                headerBean.setBridgeName(cell.getStringCellValue().trim());
	                            } else if (cellInd == 12) {
	                                headerBean.setTugsAvailable(cell.getStringCellValue().trim());
	                            } else if (cellInd == 13) {
	                                headerBean.setMinTugsReq(cell.getStringCellValue().trim());
	                            } else if (cellInd == 14) {
	                                headerBean.setBollardTugs(cell.getStringCellValue().trim());
	                            } else if (cellInd == 15) {
	                                headerBean.setAvgBerthDelay(cell.getStringCellValue().trim());
	                            } else if (cellInd == 16) {
	                                headerBean.setAvgPilotageTime(cell.getStringCellValue().trim());
	                            } else if (cellInd == 17) {
	                                headerBean.setRestrictionToPilot(cell.getStringCellValue().trim());
	                            } else if (cellInd == 18) {
	                                headerBean.setBerthingSide(cell.getStringCellValue().trim());
	                            } else if (cellInd == 19) {
	                                headerBean.setNoOfBerth(cell.getStringCellValue().trim());
	                            } else if (cellInd == 38) {
	                                headerBean.setRestrictionsOnNbr(cell.getStringCellValue().trim());
	                            } else if (cellInd == 39) {
	                                headerBean.setBetweenEachBollards(cell.getStringCellValue().trim());
	                            } else if (cellInd == 40) {
	                                headerBean.setCertifiedBollard(cell.getStringCellValue().trim());
	                            } else if (cellInd == 42) {
	                                headerBean.setYardArea(cell.getStringCellValue().trim());
	                            } else if (cellInd == 43) {
	                                headerBean.setReeferPlugs(cell.getStringCellValue().trim());
	                            } else if (cellInd == 44) {
	                                headerBean.setRTG(cell.getStringCellValue().trim());
	                            } else if (cellInd == 45) {
	                                headerBean.setEmptyContainer(cell.getStringCellValue().trim());
	                            } else if (cellInd == 46) {
	                                headerBean.setReachStacker(cell.getStringCellValue().trim());
	                            } else if (cellInd == 47) {
	                                headerBean.setForkLifts(cell.getStringCellValue().trim());
	                            } else if (cellInd == 48) {
	                                headerBean.setTrailers(cell.getStringCellValue().trim());
	                            } else if (cellInd == 49) {
	                                headerBean.setGateCutOff(cell.getStringCellValue().trim());
	                            } else if (cellInd == 50) {
	                                headerBean.setRestrictionsOnLDT(cell.getStringCellValue().trim());
	                            } else if (cellInd == 51) {
	                                headerBean.setDischargeDirectly(cell.getStringCellValue().trim());
	                            } else if (cellInd == 52) {
	                                headerBean.setBBorOOG(cell.getStringCellValue().trim());
	                            } else if (cellInd == 53) {
	                                headerBean.setCurrentWindowCharts(cell.getStringCellValue().trim());
	                            }else if (cellInd == 54) {                                                                  //new fileds
	                                headerBean.setShiftChangeTime(cell.getStringCellValue().trim()); 
	                            }else if (cellInd == 55) {
	                                headerBean.setNightTimeOperationsPossible(cell.getStringCellValue().trim());
	                            }else if (cellInd == 56) {
	                                headerBean.setBerthingUnberthing(cell.getStringCellValue().trim());
	                            }else if (cellInd == 57) {
	                                headerBean.setOvertimeApplicableonNormalDays(cell.getStringCellValue().trim());
	                            }else if (cellInd == 58) {
	                                headerBean.setCabotageRestrictions(cell.getStringCellValue().trim());
	                            }else if (cellInd == 59) {
	                                headerBean.setCraneintheterminal(cell.getStringCellValue().trim());
	                            }else if (cellInd == 60) {
	                                headerBean.setGeneralCargoBerth(cell.getStringCellValue().trim());
	                            }else if (cellInd == 61) {
	                                headerBean.setNonCellularVessel(cell.getStringCellValue().trim());
	                            }else if (cellInd == 62) {
	                                headerBean.setFlagRestrictions(cell.getStringCellValue().trim());
	                            }else if (cellInd == 63) {
	                                headerBean.setBallastorDeballast(cell.getStringCellValue().trim());
	                            }else if (cellInd == 64) {
	                                headerBean.setArmedGuardsWeapononboard(cell.getStringCellValue().trim());
	                            }else if (cellInd == 65) {
	                                headerBean.setAnchorageChargesapplicable(cell.getStringCellValue().trim());
	                            }else if (cellInd == 66) {
	                                headerBean.setWhetherBAPLIE22Accepted(cell.getStringCellValue().trim());
	                            }else if (cellInd == 67) {
	                                headerBean.setCutOffTimingsloadplansubmission(cell.getStringCellValue().trim());
	                            }
	                            break;
	                        case Cell.CELL_TYPE_NUMERIC:
	                        	if (cellInd == 1) {
	                                headerBean.setPortIso(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 2) {
	                                headerBean.setPortName(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 3) {
	                                headerBean.setPortAuthority(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 4) {
	                                headerBean.setTerminalName(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 5) {
	                                headerBean.setPortOperator(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 6) {
	                                headerBean.setStevedoringComp(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 7) {
	                                headerBean.setMlwMeters(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 8) {
	                                headerBean.setGravityOfWater(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 9) {
	                                headerBean.setRestrictions(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 10) {
	                                headerBean.setTidalRange(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 11) {
	                                headerBean.setBridgeName(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 12) {
	                                headerBean.setTugsAvailable(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 13) {
	                                headerBean.setMinTugsReq(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 14) {
	                                headerBean.setBollardTugs(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 15) {
	                                headerBean.setAvgBerthDelay(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 16) {
	                                headerBean.setAvgPilotageTime(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 17) {
	                                headerBean.setRestrictionToPilot(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 18) {
	                                headerBean.setBerthingSide(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 19) {
	                                headerBean.setNoOfBerth(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 38) {
	                                headerBean.setRestrictionsOnNbr(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 39) {
	                                headerBean.setBetweenEachBollards(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 40) {
	                                headerBean.setCertifiedBollard(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 42) {
	                                headerBean.setYardArea(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 43) {
	                                headerBean.setReeferPlugs(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 44) {
	                                headerBean.setRTG(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 45) {
	                                headerBean.setEmptyContainer(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 46) {
	                                headerBean.setReachStacker(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 47) {
	                                headerBean.setForkLifts(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 48) {
	                                headerBean.setTrailers(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 49) {
	                                headerBean.setGateCutOff(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 50) {
	                                headerBean.setRestrictionsOnLDT(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 51) {
	                                headerBean.setDischargeDirectly(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 52) {
	                                headerBean.setBBorOOG(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellInd == 53) {
	                                headerBean.setCurrentWindowCharts(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 54) {                                                                  //new fileds
	                                headerBean.setShiftChangeTime(String.valueOf((int) cell.getNumericCellValue())); 
	                            }else if (cellInd == 55) {
	                                headerBean.setNightTimeOperationsPossible(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 56) {
	                                headerBean.setBerthingUnberthing(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 57) {
	                                headerBean.setOvertimeApplicableonNormalDays(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 58) {
	                                headerBean.setCabotageRestrictions(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 59) {
	                                headerBean.setCraneintheterminal(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 60) {
	                                headerBean.setGeneralCargoBerth(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 61) {
	                                headerBean.setNonCellularVessel(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 62) {
	                                headerBean.setFlagRestrictions(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 63) {
	                                headerBean.setBallastorDeballast(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 64) {
	                                headerBean.setArmedGuardsWeapononboard(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 65) {
	                                headerBean.setAnchorageChargesapplicable(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 66) {
	                                headerBean.setWhetherBAPLIE22Accepted(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellInd == 67) {
	                                headerBean.setCutOffTimingsloadplansubmission(String.valueOf((int) cell.getNumericCellValue()));
	                            }
	                        	
	                            break;    
	                        
	                    
	                    }
	                }
	                cellInd++;
	            }

	            if (rowCnt > 21 && rowCnt < 39) {
	                VesselCharterBean bean = new VesselCharterBean();
	                Iterator<Cell> cellIterator = row.cellIterator();

	                int cellIndex = 21; // Reset the cell index for each row
	                while (cellIterator.hasNext() && cellIndex <= 39) {
	                    Cell cell = cellIterator.next();
	                    switch (cell.getCellType()) {
	                        case Cell.CELL_TYPE_STRING:
	                            if (cellIndex == 22) {
	                                bean.setColumnName(cell.getStringCellValue().trim());
	                            } else if (cellIndex == 23) {
	                                bean.setValueOne(cell.getStringCellValue().trim());
	                            } else if (cellIndex == 24) {
	                                bean.setValueTwo(cell.getStringCellValue().trim());
	                            } else if (cellIndex == 25) {
	                                bean.setValueThree(cell.getStringCellValue().trim());
	                            }
	                            break;
	                        case Cell.CELL_TYPE_NUMERIC:
	                            if (cellIndex == 22) {
	                                bean.setColumnName(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellIndex == 23) {
	                                bean.setValueOne(String.valueOf((int) cell.getNumericCellValue()));
	                            }else if (cellIndex == 24) {
	                                bean.setValueTwo(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cellIndex == 25) {
	                                bean.setValueThree(String.valueOf((int) cell.getNumericCellValue()));
	                            }
	                            break;
	                        case Cell.CELL_TYPE_BLANK:
	                            if (cellIndex == 22) {
	                                bean.setColumnName( " ");
	                            } else if (cellIndex == 23) {
	                                bean.setValueOne( " ");
	                            } else if (cellIndex == 24) {
	                                bean.setValueTwo( " ");
	                            } else if (cellIndex == 25) {
	                                bean.setValueThree( " ");
	                            }
	                            break;
	                    }
	                    cellIndex++;
	                }
	                detailBean1.add(bean);
	            }
	        }
	        filePath = "PortMemo" + "_" + headerBean.getPortIso();
	        String filePath1 = fileWrite(file, filePath, fileExtn);
	        headerBean.setFilePath(filePath1);
	        message = exportDataToDB(headerBean, detailBean1);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return message;
	}

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}

	private String exportDataToDB(VesselCharterBean headerBean, ArrayList<VesselCharterBean> detailBean) throws SQLException {
		Connection connection = null;
		int portMemoId = 0;
		String userName =  " ";
		String userPort =  " ";
		String versioncount = "";
		String message =  " ";
		int checkdataForToday = 0;
		int validport = 0;
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
	     connection = DriverManager.getConnection(db,user,password);
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        

		try{ 
			String userId = userDetail.getUserId();
			
			boolean containsValue2 = false;
			
			userName = jdbcTemplate.queryForObject(VesselCharterQueryUtil.GET_USER_NAME,new Object[] {userId},String.class);
 			validport = jdbcTemplate.queryForObject(VesselCharterQueryUtil.CHECK_PORT_ISO,new Object[] {headerBean.getPortIso()},Integer.class);
 			checkdataForToday = jdbcTemplate.queryForObject(VesselCharterQueryUtil.CHECK_PORT_UPLOADED_FOR_TODAY,new Object[] {headerBean.getPortIso()},Integer.class);

 			if(userDetail.isAgent() == true){
				 String value1 = userDetail.getUserPortStr();
			     String value2 = headerBean.getPortIso();
			     containsValue2 = value1.contains(value2);
			 }else{
				 containsValue2 = true;
			 }
 			
 			if(checkdataForToday ==0) {
 				 if(containsValue2){
 			    	   
 					if(validport !=0 ){
 					
 					if(!userName.isEmpty()){
 						
 						
 						
 						if (headerBean.getPortIso().equalsIgnoreCase("Port Code")) {
 		                    headerBean.setPortIso( " ");
 		                }  if (headerBean.getPortName().equalsIgnoreCase("Port Name :")) {
 		                    headerBean.setPortName( " ");
 		                }  if (headerBean.getPortAuthority().equalsIgnoreCase("Port Authority")) {
 		                    headerBean.setPortAuthority( " ");
 		                }  if (headerBean.getTerminalName().equalsIgnoreCase("Terminal Name with facility code:")) {
 		                    headerBean.setTerminalName( " ");
 		                }  if (headerBean.getPortOperator().equalsIgnoreCase("Port Operator")) {
 		                    headerBean.setPortOperator( " ");
 		                }  if (headerBean.getStevedoringComp().equalsIgnoreCase("Stevedoring companies if separate.")) {
 		                    headerBean.setStevedoringComp( " ");
 		                }  if (headerBean.getMlwMeters().equalsIgnoreCase("River/Channel Water Depth(MLW- Meters) :")) {
 		                    headerBean.setMlwMeters( " ");
 		                }  if (headerBean.getGravityOfWater().equalsIgnoreCase("Specific Gravity of water at Berth")) {
 		                    headerBean.setGravityOfWater( " ");
 		                }  if (headerBean.getRestrictions().equalsIgnoreCase("Restrictions if any - LOA / Draft , Night navigation , tide etc….")) {
 		                    headerBean.setRestrictions( " ");
 		                }  if (headerBean.getTidalRange().equalsIgnoreCase("Tidal range")) {
 		                    headerBean.setTidalRange( " ");
 		                }  if (headerBean.getBridgeName().equalsIgnoreCase("Bridge(s) Name and Air Draft Limitation(Meters) :")) {
 		                    headerBean.setBridgeName( " ");
 		                }  if (headerBean.getTugsAvailable().equalsIgnoreCase("No. of tugs available & Bollard pull")) {
 		                    headerBean.setTugsAvailable( " ");
 		                }  if (headerBean.getMinTugsReq().equalsIgnoreCase("Min. tugs required for pilotage")) {
 		                    headerBean.setMinTugsReq( " ");
 		                }  if (headerBean.getBollardTugs().equalsIgnoreCase( "Bollard pull of tugs")) {
 		                    headerBean.setBollardTugs( " ");
 		                }  if (headerBean.getAvgBerthDelay().equalsIgnoreCase( "Average Berthing delays expected, if any")) {
 		                    headerBean.setAvgBerthDelay( " ");
 		                }  if (headerBean.getAvgPilotageTime().equalsIgnoreCase( "Average Pilotage time (basis PBG to berth)")) {
 		                    headerBean.setAvgPilotageTime( " ");
 		                }  if (headerBean.getRestrictionToPilot().equalsIgnoreCase( "Any restriction to pilot embarking / disembarking time")) {
 		                    headerBean.setRestrictionToPilot( " ");
 		                }  if (headerBean.getBerthingSide().equalsIgnoreCase( "Berthing side ( Port /Stbd)")) {
 		                    headerBean.setBerthingSide( " ");
 		                }  if (headerBean.getNoOfBerth().equalsIgnoreCase( "No. of Berths")) {
 		                    headerBean.setNoOfBerth( " ");
 		                }  if (headerBean.getRestrictionsOnNbr().equalsIgnoreCase( "r)        Any restrictions on nbr of tiers that can be worked on deck") ) {
 		                    headerBean.setRestrictionsOnNbr( " ");
 		                }  if (headerBean.getBetweenEachBollards().equalsIgnoreCase( "s)       Distance Between Each Bollards") ) {
 		                    headerBean.setBetweenEachBollards( " ");
 		                }  if (headerBean.getCertifiedBollard().equalsIgnoreCase( "t)       Certified bollard capacity") ) {
 		                    headerBean.setCertifiedBollard( " ");
 		                }  if (headerBean.getYardArea().equalsIgnoreCase( "a. Yard Area (Acreage):") ) {
 		                    headerBean.setYardArea( " ");
 		                }  if (headerBean.getReeferPlugs().equalsIgnoreCase( "b. Reefer plugs available at the terminal") ) {
 		                    headerBean.setReeferPlugs( " ");
 		                }  if (headerBean.getRTG().equalsIgnoreCase( "c. RTG") ) {
 		                    headerBean.setRTG( " ");
 		                }  if (headerBean.getEmptyContainer().equalsIgnoreCase( "d. Empty Container Handler") ) {
 		                    headerBean.setEmptyContainer( " ");
 		                }  if (headerBean.getReachStacker().equalsIgnoreCase( "e. Reach Stacker") ) {
 		                    headerBean.setReachStacker( " ");
 		                }  if (headerBean.getForkLifts().equalsIgnoreCase( "f. Fork Lifts") ) {
 		                    headerBean.setForkLifts( " ");
 		                }  if (headerBean.getTrailers().equalsIgnoreCase( "g. Trailers") ) {
 		                    headerBean.setTrailers( " ");
 		                }  if (headerBean.getGateCutOff().equalsIgnoreCase( "Gate cut off time")) {
 		                    headerBean.setGateCutOff( " ");
 		                }  if (headerBean.getRestrictionsOnLDT().equalsIgnoreCase( "Restrictions on load/discharge/tranhshipment of Dangerou cargo (IMDG)") ) {
 		                    headerBean.setRestrictionsOnLDT( " ");
 		                }  if (headerBean.getDischargeDirectly().equalsIgnoreCase( "Specify which class can discharge directly at CT and direct delivery")) {
 		                    headerBean.setDischargeDirectly( " ");
 		                }  if (headerBean.getBBorOOG().equalsIgnoreCase( "BB/OOG restrictions") ) {
 		                    headerBean.setBBorOOG( " ");
 		                }  if (headerBean.getCurrentWindowCharts().equalsIgnoreCase( "Current Window charts, if available and also advise whether berthing arrangement is on FIFO or on Window basis") ) {
 		                    headerBean.setCurrentWindowCharts( " ");
 		                }  if (headerBean.getShiftChangeTime().equalsIgnoreCase("Shift Change Time")) { //new fileds
 		                   headerBean.setShiftChangeTime(" ");
 		                }  if (headerBean.getNightTimeOperationsPossible().equalsIgnoreCase("Night Time Operations Possible")) {
 		                   headerBean.setNightTimeOperationsPossible(" ");
 		                }  if (headerBean.getBerthingUnberthing().equalsIgnoreCase("Whether Bow Thruster is Mandatory for Berthing / Unberthing")) {
 		                   headerBean.setBerthingUnberthing(" ");
 		                }  if (headerBean.getOvertimeApplicableonNormalDays().equalsIgnoreCase("Overtime Applicable on Normal Days")) {
 		                   headerBean.setOvertimeApplicableonNormalDays(" ");
 		                }  if (headerBean.getCabotageRestrictions().equalsIgnoreCase("Cabotage Restrictions (e.g. Nigeria, Angola – if applicable)")) {
 		                   headerBean.setCabotageRestrictions(" ");
 		                }  if (headerBean.getCraneintheterminal().equalsIgnoreCase("Whether Vessel Can Work with Ship’s Crane in the terminal")) {
 		                   headerBean.setCraneintheterminal(" ");
 		                }  if (headerBean.getGeneralCargoBerth().equalsIgnoreCase("Whether Vessels are Accepted at General Cargo Berth")) {
 		                   headerBean.setGeneralCargoBerth(" ");
 		                }  if (headerBean.getNonCellularVessel().equalsIgnoreCase("Non Cellular Vessel Accepted or Not")) {
 		                   headerBean.setNonCellularVessel(" ");
 		                }  if (headerBean.getFlagRestrictions().equalsIgnoreCase("Flag Restrictions (if any)")) {
 		                   headerBean.setFlagRestrictions(" ");
 		                }  if (headerBean.getBallastorDeballast().equalsIgnoreCase("Ballast / Deballasting restrictions")) {
 		                   headerBean.setBallastorDeballast(" ");
 		                }  if (headerBean.getArmedGuardsWeapononboard().equalsIgnoreCase("Whether Armed Guards / Weapons permitted on board")) {
 		                   headerBean.setArmedGuardsWeapononboard(" ");
 		                }  if (headerBean.getAnchorageChargesapplicable().equalsIgnoreCase("Anchorage Charges applicable")) {
 		                   headerBean.setAnchorageChargesapplicable(" ");
 		                }  if (headerBean.getWhetherBAPLIE22Accepted().equalsIgnoreCase("Whether BAPLIE 2.2 Accepted")) {
 		                   headerBean.setWhetherBAPLIE22Accepted(" ");
 		                }  if (headerBean.getCutOffTimingsloadplansubmission().equalsIgnoreCase("Cut Off Timings for Discharge / load plan submission")) {
 		                   headerBean.setCutOffTimingsloadplansubmission(" ");
 		                } 

// 		                //header 
// 		                if (headerBean.getAvgPilotageTime().contains( "Average Pilotage time (basis PBG to berth) ") ) {
// 		                    headerBean.setAvgPilotageTime( " ");
// 		                }
// 		                if (headerBean.getRestrictionToPilot().contains( "Any restriction to pilot embarking / disembarking time ") ) {
// 		                    headerBean.setRestrictionToPilot( " ");
// 		                }
// 		                if (headerBean.getRestrictionsOnLDT().contains( "Specify which class can discharge directly at CT and direct delivery ") ) {
// 		                    headerBean.setRestrictionsOnLDT( " ");
// 		                }
// 		                if (headerBean.getCurrentWindowCharts().contains( " Current Window charts, if available and also advise whether berthing arrangement is on FIFO or on Window basis ") ) {
// 		                    headerBean.setCurrentWindowCharts( " ");
// 		                }
 		     			int cnt = jdbcTemplate.queryForObject(VesselCharterQueryUtil.get_version_count,new Object[] {headerBean.getPortIso()},Integer.class);
 		     			if(cnt == 0) {
 		     				versioncount = "V1";
 		     			}else {
 		     				versioncount = "V"+Integer.toString(cnt+1);
 		     			}
 		                
 						
 						portMemoId = jdbcTemplate.queryForObject(VesselCharterQueryUtil.INSERT_MEMO_HDR, new Object[] {userId,userName,headerBean.getPortIso(),headerBean.getPortName(),headerBean.getPortAuthority(),headerBean.getTerminalName(),headerBean.getPortOperator(),headerBean.getStevedoringComp(),
 							 headerBean.getMlwMeters(),headerBean.getGravityOfWater(),headerBean.getRestrictions(),headerBean.getTidalRange(),headerBean.getBridgeName(),headerBean.getTugsAvailable(),headerBean.getMinTugsReq(),headerBean.getBollardTugs(),headerBean.getAvgBerthDelay(),
 							 headerBean.getAvgPilotageTime(),headerBean.getRestrictionToPilot(),headerBean.getBerthingSide(),headerBean.getNoOfBerth(),headerBean.getRestrictionsOnNbr(),headerBean.getBetweenEachBollards(),headerBean.getCertifiedBollard(),headerBean.getYardArea(),
 							 headerBean.getReeferPlugs(),headerBean.getRTG(),headerBean.getEmptyContainer(),headerBean.getReachStacker(),headerBean.getForkLifts(), headerBean.getTrailers(),headerBean.getGateCutOff(),headerBean.getRestrictionsOnLDT(),headerBean.getDischargeDirectly(),
 							 headerBean.getBBorOOG(),headerBean.getCurrentWindowCharts(),headerBean.getFilePath(),versioncount,headerBean.getShiftChangeTime(),headerBean.getNightTimeOperationsPossible(),
 							 headerBean.getBerthingUnberthing(),headerBean.getOvertimeApplicableonNormalDays(),headerBean.getCabotageRestrictions(),headerBean.getCraneintheterminal(),headerBean.getGeneralCargoBerth(),headerBean.getNonCellularVessel(),
 							 headerBean.getFlagRestrictions(),headerBean.getBallastorDeballast(),headerBean.getArmedGuardsWeapononboard(),headerBean.getAnchorageChargesapplicable(),headerBean.getWhetherBAPLIE22Accepted(),headerBean.getCutOffTimingsloadplansubmission()},Integer.class);
 					}
 					if(portMemoId != 0){
 						
 						String insertQuery =  "insert into port_memo_dtl (port_memo_id,column_name,value_one,value_two,value_three) values (?,?,?,?,?) ";
 						PreparedStatement pstmt = connection.prepareStatement(insertQuery);
 						
 						 for (VesselCharterBean bean : detailBean) {
 					            pstmt.setInt(1, portMemoId);
 					            pstmt.setString(2, bean.getColumnName());
 					            pstmt.setString(3, bean.getValueOne());
 					            pstmt.setString(4, bean.getValueTwo());
 					            pstmt.setString(5, bean.getValueThree());  
 					            pstmt.executeUpdate();
 					        }
 						 connection.close();
 						message =  "uploaded successfully! ";
 					} 
 					}else{
 						message =  "Provided Port( "+headerBean.getPortIso()+" ) does not match with system. Kindly verify! ";
 				 }
 			 }else{
 				 	message =  "You do not have access for the port( "+headerBean.getPortIso()+" )! ";
 		         }
         }else {
 				message =  "Memo for "+headerBean.getPortIso()+" port is already submitted today!";
 			  }
		    
		}catch(Exception e){
			message =  "uploaded failed! ";
			e.printStackTrace();
		}
		return message;
		
		
	}

	@Override
	public List<Map<String, Object>> generateExcel(VesselCharterBean vesselPerf) {
		List<Map<String, Object>> rows = new ArrayList<>();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); 
		String userId = userDetail.getUserId();
		String where = "";
		try{
				if(userDetail.isAgent() == true){
					where = " and user_id = '"+userId+"'";
				 }else{
					 if (userDetail.getUserPortStr() != null && !userDetail.getUserPortStr().isEmpty() && userDetail.getUserPortList().length > 0) {
						 where = " and port_iso in ("+userDetail.getUserPortStr()+") ";
					 } else {
						 where = "and 1 = 1"; 
					 }
				 }
			String query =  "select * from port_memo_hdr hd join vw_port_memo_dtl dt on dt.port_memo_id = hd.port_memo_id "
							+ "where port_iso in ( '"+vesselPerf.getPortName()+ "' )  " + where;
			 rows = jdbcTemplate.queryForList(query ,new Object[]{});
		}catch(Exception e){
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> generateExcelExport(VesselCharterBean reffbean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			
              String query=""
					+ " with fromndtodate as ("
					+ " SELECT dt::date FROM generate_series( to_date('"+reffbean.getCharterfromdate()+"','dd/mm/yyyy'), to_date('"+reffbean.getChartertodate()+"','dd/mm/yyyy'), '1 day'::interval) dt order by dt desc "
					+ " ),vslapprhdr as ( "
					+ " select * from VESSEL_APPROVAL_CHRTRHIRE_HDR "
					+ " ),ewri as ( "
					+ " SELECT period_from,period_to,amount,vessel_approval_id  FROM VESSEL_APPROVAL_INSURANCE WHERE type in ('EWRI') "
					+ " ),ewridtl as ( "
					+ " select dt,ewri.vessel_approval_id,vslapprhdr.vessel_code, amount from fromndtodate join ewri ewri on dt::date "
					+ " between ewri.period_from::date and ewri.period_to::date join vslapprhdr on vslapprhdr.vessel_approval_id=ewri.vessel_approval_id "
					+ " ),vslapprdtl as ( "
					+ " select CHARTER_HIRE_CODE,from_date,to_date,charter_hire_amount from VESSEL_APPROVAL_CHRTRHIRE_DTL where CHARTER_HIRE_CODE is not null "
					+ " ),manualcharter as ( "
					+ " select * from rvc_manual_charter rmc "
					+ " ),cmrcialvspaplamt as ( "
					+ " select dt,CHARTER_HIRE_CODE,charter_hire_amount from fromndtodate join vslapprdtl vpd on dt::date between vpd.from_date::date and vpd.to_date::date "
					+ " ),cmramt1 as ( "
					+ " select ca.*,h.vessel_code,COALESCE(to_char(h.on_hire_date, 'dd/mm/yyyy'), '-') AS onhireDate,"
					+ " (CASE WHEN h.charter_period_min_type = 'M' THEN 'Min' ELSE 'Max' END || '-' || h.charter_period_min_count || '-' ||  "
					+ " CASE WHEN h.charter_period_max_type = 'M' THEN 'Min' ELSE 'Max' END || '-' || h.charter_period_max_count) AS permonth "
					+ " from cmrcialvspaplamt ca join vslapprhdr h on h.charter_hire_code = ca.charter_hire_code"
					+ " ),manualcharteramt as ( "
					+ " select dt,rvccharteramt,vessel_code from fromndtodate join manualcharter vpd on dt::date between vpd.chfrom_date::date and vpd.chto_date::date "
					+ " ),f1 as ( "
					+ " select distinct cfd.dt,cfd.vessel_code,cfd.CHARTER_HIRE_CODE,cfd.charter_hire_amount,null_or_empty(mfd.rvccharteramt,0) rvccharteramt,"
					+ " permonth from fromndtodate fd join cmramt1 cfd on fd.dt=cfd.dt left join manualcharteramt mfd on mfd.dt=cfd.dt and cfd.vessel_code=mfd.vessel_code "
					+ " ),f2 as ( "
					+ " select distinct vg.sector_id as sectorid,f1.VESSEL_CODE as vesselCode, vg.vessel_optr as vesseloptr,VM.nominal_teus AS nominalteus, "
					+ " null_or_empty(null_or_empty(VM.vessel_capacity,0),0) AS vesselcapacity ,f1.charter_hire_amount as charterAmount,"
					+ " f1.rvccharteramt, COALESCE(to_char(oh.on_hire_from, 'dd/mm/yyyy'), '-') as onhireDate,(vm.steaming_fuel || '/' || vm.f_o_consum_speed) AS consumhideling,OH.port_id AS onhireportid, "
					+ " permonth, COALESCE(to_char(onh.off_hire_from, 'dd/mm/yyyy'), '-') AS offhiredate, 30 as noticedays, onh.to_port AS offhiretoportid, "
					+ " ewridtl.amount ewriamount "
					+ " from f1 INNER JOIN VESSEL_MASTER VM ON VM.VESSEL_CODE = f1.VESSEL_CODE  "
					+ " INNER JOIN VOYAGE VG ON VG.VESSEL_ID = VM.VESSEL_CODE and f1.dt between vg.sch_start_date ::date and vg.sch_end_date::date "
					+ " LEFT JOIN on_hire OH ON OH.voyage_id = VG.voyage_id  and oh.on_hire_from between vg.sch_start_date ::date and vg.sch_end_date::date "
					+ " LEFT JOIN off_hire onh ON onh.voyage_id = VG.voyage_id  and onh.off_hire_from between vg.sch_start_date ::date and vg.sch_end_date::date "
					+ " left join ewridtl on ewridtl.vessel_code = VM.VESSEL_CODE and ewridtl.dt between vg.sch_start_date ::date and vg.sch_end_date::date "
					+ " )select sectorid, vesselCode, vesseloptr, nominalteus, vesselcapacity, round(avg(charterAmount),2) charterAmount, "
					+ " round(avg(rvccharteramt),2) rvccharteramt, onhireDate, consumhideling, onhireportid, permonth, offhiredate, noticedays, offhiretoportid, "
					+ " round(avg(ewriamount),2) ewriamount from f2 "
					+ " group by sectorid , vesselCode, vesseloptr, nominalteus, vesselcapacity, onhireDate, consumhideling, onhireportid, permonth, "
					+ " offhiredate, noticedays, offhiretoportid ";
					
			System.out.print(query);

			rows = jdbcTemplate.queryForList(query);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rows;
	}
	
	private String fileWrite(MultipartFile file, String filePathStr, String fileExt) {
		String fileName = "";
		String serverfileName = "";
		FileOutputStream out = null;
		try {
			String contentType = file.getContentType();
			fileName = file.getOriginalFilename();
			int fileSize = (int) file.getSize();
			byte[] fileData = file.getBytes();

			String dateTime = new SimpleDateFormat("dd-MM-yyyy HHmmss").format(Calendar.getInstance().getTime());

			String filePath = ConfigurationProps.uploadPath;
			String serverfilePath = ConfigurationProps.viewLibraryFiles;
			fileName = filePath + "port_memo/" + filePathStr + "_" + dateTime + "." + fileExt;
			serverfileName = serverfilePath + "/port_memo/" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "port_memo/" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;
				serverfileName = serverfilePath + "/port_memo/" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;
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

		return serverfileName;
	}

	@Override
	public List<VesselCharterBean> getPortMemolist(int limit, int offset) {
		List<VesselCharterBean> list = new ArrayList<>();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); 
		String userId = userDetail.getUserId();
		String where = "";
		try {
			if(userDetail.isAgent() == true){
				where = "where user_id = '"+userId+"'";
			 }else{
				 if (userDetail.getUserPortStr() != null && !userDetail.getUserPortStr().trim().isEmpty() && userDetail.getUserPortList().length > 0  && !userDetail.getUserPortStr().equals("''")) {
					 where = " where port_iso in ("+userDetail.getUserPortStr()+") ";
				 } else {
					 where = "where 1 = 1"; 
				 }
			 }
			list = jdbcTemplate.query(VesselCharterQueryUtil.portMemoList + where,new Object[]{}, new BeanPropertyRowMapper<>(VesselCharterBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public boolean deletePortMemo(Integer portMemoId) {
		boolean isdeleted = false;
		try {
			int dtlsuccess = jdbcTemplate.update(VesselCharterQueryUtil.delete_PORT_MEMO, portMemoId);
			if(dtlsuccess != 0){
				jdbcTemplate.update(VesselCharterQueryUtil.delete_PORT_MEMO_HDR, portMemoId);
				isdeleted = true;
			} 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}

	@Override
	public VesselCharterResultBean loadList(VesselCharterBean vesselcharterbean) throws CustomException {
		List<VesselCharterBean> chargesList = new ArrayList<>();
		VesselCharterResultBean bean = new VesselCharterResultBean();

		try {

			chargesList = jdbcTemplate.query(VesselCharterQueryUtil.Load_List, new BeanPropertyRowMapper<>(VesselCharterBean.class), vesselcharterbean.getVesselid(),
					vesselcharterbean.getSectorid());

			bean.setCharterdetail(chargesList);

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return bean;
	}

	@Override
	public VesselCharterResultBean charterhiresave(VesselCharterBean charterbean) {
		VesselCharterResultBean charter = new VesselCharterResultBean();
		boolean isSuccess = false;

		try {

			int iTemp = jdbcTemplate.update(VesselCharterQueryUtil.InsertCharterDetail, charterbean.getVesselid(), charterbean.getSectorid(), charterbean.getEffcapacity(),
					charterbean.getCharteramount(), charterbean.getRevisehire(), charterbean.getNoticedays(), charterbean.getCharterPeriodMinType(),
					charterbean.getCharterPeriodMinCount(), charterbean.getCharterPeriodMaxType(), charterbean.getCharterPeriodMaxCount(), charterbean.getEwriamount(),charterbean.getCharfromdate(),charterbean.getChartodate());
			if (iTemp > 0) {
				isSuccess = true;
				charter.setSuccess(isSuccess);
				charter.setErrormessage("Saved successfully ");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return charter;

	}

	@Override
	public List<VesselCharterBean> getCharterDetaillist(int limit, int offset) {
		List<VesselCharterBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(VesselCharterQueryUtil.getCharterDetaillist, new BeanPropertyRowMapper<>(VesselCharterBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public VesselCharterBean getEditCharterDetaillist(String charterid) throws CustomException {
		VesselCharterBean bean = new VesselCharterBean();
		try {

			Map row = jdbcTemplate.queryForMap(VesselCharterQueryUtil.EditCharterDetaillist, charterid);

			bean.setVesselid((String) row.get("vesselid"));
			bean.setSectorid((String) row.get("sectorid"));
			bean.setCharfromdate((String) row.get("charfromdate"));
			bean.setChartodate((String) row.get("chartodate"));
			bean.setEffcapacity(Double.parseDouble((String.valueOf(row.get("effcapacity")))));
			bean.setCharteramount(Double.parseDouble((String.valueOf(row.get("charterAmount")))));
			bean.setRevisehire(Double.parseDouble((String.valueOf(row.get("revisehire")))));
			bean.setNoticedays(Double.parseDouble((String.valueOf(row.get("noticedays")))));
			bean.setEwriamount(Double.parseDouble((String.valueOf(row.get("ewriamount")))));
			bean.setCharterPeriodMinType((String) row.get("charterPeriodMinType"));
			bean.setCharterPeriodMinCount((String) row.get("charterPeriodMinCount"));
			bean.setCharterPeriodMaxType((String) row.get("charterPeriodMaxType"));
			bean.setCharterPeriodMaxCount((String) row.get("charterPeriodMaxCount"));
			bean.setCharterid((String) row.get("charterid"));

		} catch (Exception e) {
			e.printStackTrace();

		}
		return bean;
	}

	@Override
	public VesselCharterResultBean UpdateCharterDetaillist(VesselCharterBean charterbean) throws CustomException {

		VesselCharterResultBean bean = new VesselCharterResultBean();
		boolean isSuccess = false;
		try {

			int iTemp = jdbcTemplate.update(VesselCharterQueryUtil.UpdateCharterDetaillist, charterbean.getVesselid(), charterbean.getSectorid(), charterbean.getEffcapacity(),
					charterbean.getCharteramount(), charterbean.getRevisehire(), charterbean.getNoticedays(), charterbean.getCharterPeriodMinType(),
					charterbean.getCharterPeriodMinCount(), charterbean.getCharterPeriodMaxType(), charterbean.getCharterPeriodMaxCount(), charterbean.getEwriamount(),charterbean.getCharfromdate(),charterbean.getChartodate(),charterbean.getCharterid());

			if (iTemp > 0) {
				isSuccess = true;
				bean.setSuccess(isSuccess);

			}
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}

	@Override
	public boolean deleteCharterDetaillist(String charterid) throws CustomException {
		boolean isdeleted = false;
		try {
			jdbcTemplate.update(VesselCharterQueryUtil.deleteCharterDetaillist, charterid);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}

}
