package com.feedertech.operation.report.coprarReport;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.joda.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@SuppressWarnings("rawtypes")
@Service
public class CoprarReportServiceImpl implements CoprarReportService {

	@Autowired
	CoprarReportDAO CoprarReportDAO;
	
	@Override
	public List<CoprarReport> getList(int limit, int offset, String formCode, String userId) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return CoprarReportDAO.getList(limit, offset, formCode, userId, userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());
	}
	
	@Override
	public List<CoprarReport> getCSVList(int limit, int offset, String formCode, String userId) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return CoprarReportDAO.getCSVList(limit, offset, formCode, userId, userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());
	}
		
	@Override
	public String uploadFile(MultipartFile file, String actionFlag) {

		String alertMsg = "";
		String alertMsgCreditCustomer = "";
		boolean isOverWriteable = false;
		@SuppressWarnings("unused")
		boolean isDeleted = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;
			StringBuffer sb = new StringBuffer();
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}
			List<CoprarReport> detailList = new ArrayList<>();
			for (int rowCount = 1 ; rowCount <= sheet.getLastRowNum(); rowCount++) {
				CoprarReport bean = new CoprarReport();
				HSSFRow row = (HSSFRow) sheet.getRow(rowCount);
				int rownnum = rowCount + 1;
				System.out.println("row+++++++++++++++++++++++=" + row);
				if (row != null && row.getCell(0)!=null  && row.getCell(2)!=null) {
					String veselCode = "";
					String veselName = "";
					String voyage = "";
					String voyageID = "";
					String voyageExp = "";
					String voyageCodeExp = "";
					Cell vesselcodecel = row.getCell(0);
					if (vesselcodecel == null) {
						alertMsg = "Row : "+rownnum+" Vessel Name is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (vesselcodecel.getCellType() == 1) {
						veselName = checkNullValue(vesselcodecel.getStringCellValue()).trim();
					} else if (vesselcodecel.getCellType() == 0) {
						alertMsg = "Row : "+rownnum+" Vessel Name Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row : "+rownnum+" Vessel Name Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					if(CoprarReportDAO.checkVsl(veselName)) {
						veselCode = CoprarReportDAO.getVesselCode(veselName);
						bean.setVesselCode(veselCode);
					} else {
						alertMsg = "Row : "+rownnum+" Vessel is not available in system. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell voyagecodecel = row.getCell(1);
					if (voyagecodecel == null) {
						alertMsg = "Row : "+rownnum+" Imp voyage is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (voyagecodecel.getCellType() == 1) {
						voyage = checkNullValue(voyagecodecel.getStringCellValue()).trim();
					} else if (voyagecodecel.getCellType() == 0) {
						alertMsg = "Row : "+rownnum+" Imp voyage Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row : "+rownnum+" Imp voyage Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					voyageID = veselCode+"-"+voyage; 

					Cell voyagecodeexp = row.getCell(2);
					if (voyagecodeexp == null) {
						alertMsg = "Row : "+rownnum+" Exp voyage is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (voyagecodeexp.getCellType() == 1) {
						voyageExp = checkNullValue(voyagecodeexp.getStringCellValue()).trim();
					} else if (voyagecodeexp.getCellType() == 0) {
						alertMsg = "Row : "+rownnum+" Exp voyage Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row : "+rownnum+" Exp voyage Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					voyageCodeExp = veselCode+"-"+voyageExp; 

					if (!CoprarReportDAO.checkVslVoy(veselCode, voyageID)) {
						alertMsg = "Row : "+rownnum+" Please check Imp Voyage is valid";
						return alertMsg;
					} else {
						bean.setVoyageCode(voyageID);
					}
					if (!CoprarReportDAO.checkVslVoy(veselCode, voyageCodeExp)) {
						alertMsg = "Row : "+rownnum+" Please check Exp Voyage is valid";
						return alertMsg;
					} else {
						bean.setVoyageCodeExp(voyageCodeExp);
					}

					bean.setVessel(veselName);
					bean.setVoyage(voyage);
					bean.setVoyageExp(voyageExp);
					
					Cell sendercell = row.getCell(3);
					if (sendercell == null) {
						bean.setSender("");
					} else if (sendercell.getCellType() == 1) {
						String sender = checkNullValue(sendercell.getStringCellValue()).trim();
							bean.setSender(sender);
					} else if (sendercell.getCellType() == 0) {
						bean.setSender("");
					} else {
						bean.setSender("");
					}

					Cell portcell = row.getCell(4);
					if (portcell == null) {
						bean.setPort("");
					} else if (portcell.getCellType() == 1) {
						String port = checkNullValue(portcell.getStringCellValue()).trim();
						bean.setPort(port);
					} else if (portcell.getCellType() == 0) {
						bean.setPort("");
					} else {
						bean.setPort("");
					}

					Cell operatorcell = row.getCell(5);
					if (operatorcell == null) {
						bean.setOperator("");
					} else if (operatorcell.getCellType() == 1) {
						String operator = checkNullValue(operatorcell.getStringCellValue()).trim();
						bean.setOperator(operator);
					} else if (operatorcell.getCellType() == 0) {
						bean.setOperator("");
					} else {
						bean.setOperator("");
					}

					Cell polcell = row.getCell(6);
					if (polcell == null) {
						bean.setPol("");
					} else if (polcell.getCellType() == 1) {
						String pol = checkNullValue(polcell.getStringCellValue()).trim();
						bean.setPol(pol);
					} else if (polcell.getCellType() == 0) {
						bean.setPol("");
					} else {
						bean.setPol("");
					}

					Cell podcell = row.getCell(7);
					if (podcell == null) {
						bean.setPod("");
					} else if (podcell.getCellType() == 1) {
						String pod = checkNullValue(podcell.getStringCellValue()).trim();
						bean.setPod(pod);
					} else if (podcell.getCellType() == 0) {
						bean.setPod("");
					} else {
						bean.setPod("");
					}

					Cell bookingIDcell = row.getCell(8);
					if (bookingIDcell == null) {
						bean.setBookingID("");
					} else if (bookingIDcell.getCellType() == 1) {
						String bookingID = checkNullValue(bookingIDcell.getStringCellValue()).trim();
						bean.setBookingID(bookingID);
					} else if (bookingIDcell.getCellType() == 0) {
						bean.setPol("");
					} else {
						bean.setBookingID("");
					}

					Cell nocell = row.getCell(9);
					if (nocell == null) {
						bean.setNumber("");
					} else if (nocell.getCellType() == 1) {
						String no = checkNullValue(nocell.getStringCellValue()).trim();
						bean.setNumber(no);
					} else if (nocell.getCellType() == 0) {
						bean.setNumber("");
					} else {
						bean.setNumber("");
					}

					Cell typecell = row.getCell(10);
					if (typecell == null) {
						bean.setType("");
					} else if (typecell.getCellType() == 1) {
						String type = checkNullValue(typecell.getStringCellValue()).trim();
						bean.setType(type);
					} else if (typecell.getCellType() == 0) {
						bean.setType("");
					} else {
						bean.setType("");
					}

					Cell ftcell = row.getCell(11);
					if (ftcell == null) {
						bean.setF_t("");
					} else if (ftcell.getCellType() == 1) {
						String ft = checkNullValue(ftcell.getStringCellValue()).trim();
						bean.setF_t(ft);
					} else if (ftcell.getCellType() == 0) {
						bean.setF_t("");
					} else {
						bean.setF_t("");
					}

					Cell weightcell = row.getCell(12);
					if (weightcell == null) {
						bean.setWeight("");
					} else if (weightcell.getCellType() == 1) {
						String weight = checkNullValue(weightcell.getStringCellValue()).trim();
						bean.setWeight(weight);
					} else if (weightcell.getCellType() == 0) {
						bean.setWeight("");
					} else {
						bean.setWeight("");
					}

					Cell prefixcell = row.getCell(13);
					if (prefixcell == null) {
						bean.setPrefix("");
					} else if (prefixcell.getCellType() == 1) {
						String prefix = checkNullValue(prefixcell.getStringCellValue()).trim();
						bean.setPrefix(prefix);
					} else if (prefixcell.getCellType() == 0) {
						bean.setPrefix("");
					} else {
						bean.setPrefix("");
					}

					Cell containercell = row.getCell(14);
					if (containercell == null) {
						bean.setContainerID("");
					} else if (containercell.getCellType() == 1) {
						String containerID = checkNullValue(containercell.getStringCellValue()).trim();
						bean.setContainerID(containerID);
					} else if (containercell.getCellType() == 0) {
						bean.setContainerID("");
					} else {
						bean.setContainerID("");
					}

					Cell dgclcell = row.getCell(15);
					if (dgclcell == null) {
						bean.setDg_cl("");
					} else if (dgclcell.getCellType() == 1) {
						String dgcl = checkNullValue(dgclcell.getStringCellValue()).trim();
						bean.setDg_cl(dgcl);
					} else if (dgclcell.getCellType() == 0) {
						bean.setDg_cl("");
					} else {
						bean.setDg_cl("");
					}

					Cell unnocell = row.getCell(16);
					if (unnocell == null) {
						bean.setUnno("");
					} else if (unnocell.getCellType() == 1) {
						String unno = checkNullValue(unnocell.getStringCellValue()).trim();
						bean.setUnno(unno);
					} else if (unnocell.getCellType() == 0) {
						bean.setUnno("");
					} else {
						bean.setUnno("");
					}

					Cell secondLabcell = row.getCell(17);
					if (secondLabcell == null) {
						bean.setSec_nd_lab("");
					} else if (secondLabcell.getCellType() == 1) {
						String second = checkNullValue(secondLabcell.getStringCellValue()).trim();
						bean.setSec_nd_lab(second);
					} else if (secondLabcell.getCellType() == 0) {
						bean.setSec_nd_lab("");
					} else {
						bean.setSec_nd_lab("");
					}

					Cell tsetcell = row.getCell(18);
					if (tsetcell == null) {
						bean.setT_set("");
					} else if (tsetcell.getCellType() == 1) {
						String tset = checkNullValue(tsetcell.getStringCellValue()).trim();
						bean.setT_set(tset);
					} else if (tsetcell.getCellType() == 0) {
						bean.setT_set("");
					} else {
						bean.setT_set("");
					}

					Cell tMincell = row.getCell(19);
					if (tMincell == null) {
						bean.setT_min("");
					} else if (tMincell.getCellType() == 1) {
						String tMin = checkNullValue(tMincell.getStringCellValue()).trim();
						bean.setT_min(tMin);
					} else if (tMincell.getCellType() == 0) {
						bean.setT_min("");
					} else {
						bean.setT_min("");
					}

					Cell tMaxcell = row.getCell(20);
					if (tMaxcell == null) {
						bean.setT_max("");
					} else if (tMaxcell.getCellType() == 1) {
						String tMax = checkNullValue(tMaxcell.getStringCellValue()).trim();
						bean.setT_max(tMax);
					} else if (tMaxcell.getCellType() == 0) {
						bean.setT_max("");
					} else {
						bean.setT_max("");
					}

					Cell commoditycell = row.getCell(21);
					if (commoditycell == null) {
						bean.setCommodity("");
					} else if (commoditycell.getCellType() == 1) {
						String commodity = checkNullValue(commoditycell.getStringCellValue()).trim();
						bean.setCommodity(commodity);
					} else if (commoditycell.getCellType() == 0) {
						bean.setCommodity("");
					} else {
						bean.setCommodity("");
					}

					Cell ohcell = row.getCell(22);
					if (ohcell == null) {
						bean.setOh("");
					} else if (ohcell.getCellType() == 1) {
						String oh = checkNullValue(ohcell.getStringCellValue()).trim();
						bean.setOh(oh);
					} else if (ohcell.getCellType() == 0) {
						bean.setOh("");
					} else {
						bean.setOh("");
					}

					Cell owlcell = row.getCell(23);
					if (owlcell == null) {
						bean.setOwl("");
					} else if (owlcell.getCellType() == 1) {
						String owl = checkNullValue(owlcell.getStringCellValue()).trim();
						bean.setOwl(owl);
					} else if (owlcell.getCellType() == 0) {
						bean.setOwl("");
					} else {
						bean.setOwl("");
					}

					Cell owrcell = row.getCell(24);
					if (owrcell == null) {
						bean.setOwr("");
					} else if (owrcell.getCellType() == 1) {
						String owr = checkNullValue(owrcell.getStringCellValue()).trim();
						bean.setOwr(owr);
					} else if (owrcell.getCellType() == 0) {
						bean.setOwr("");
					} else {
						bean.setOwr("");
					}

					Cell olfcell = row.getCell(25);
					if (olfcell == null) {
						bean.setOlf("");
					} else if (olfcell.getCellType() == 1) {
						String olf = checkNullValue(olfcell.getStringCellValue()).trim();
						bean.setOlf(olf);
					} else if (olfcell.getCellType() == 0) {
						bean.setOlf("");
					} else {
						bean.setOlf("");
					}

					Cell olacell = row.getCell(26);
					if (olacell == null) {
						bean.setOla("");
					} else if (olacell.getCellType() == 1) {
						String ola = checkNullValue(olacell.getStringCellValue()).trim();
						bean.setOla(ola);
					} else if (olacell.getCellType() == 0) {
						bean.setOla("");
					} else {
						bean.setOla("");
					}

					Cell uclcell = row.getCell(27);
					if (uclcell == null) {
						bean.setUc_l("");
					} else if (uclcell.getCellType() == 1) {
						String ucl = checkNullValue(uclcell.getStringCellValue()).trim();
						bean.setUc_l(ucl);
					} else if (uclcell.getCellType() == 0) {
						bean.setUc_l("");
					} else {
						bean.setUc_l("");
					}

					Cell ucwcell = row.getCell(28);
					if (ucwcell == null) {
						bean.setUc_w("");
					} else if (ucwcell.getCellType() == 1) {
						String ucw = checkNullValue(ucwcell.getStringCellValue()).trim();
						bean.setUc_w(ucw);
					} else if (ucwcell.getCellType() == 0) {
						bean.setUc_w("");
					} else {
						bean.setUc_w("");
					}

					Cell uchcell = row.getCell(29);
					if (uchcell == null) {
						bean.setUc_h("");
					} else if (uchcell.getCellType() == 1) {
						String uch = checkNullValue(uchcell.getStringCellValue()).trim();
						bean.setUc_h(uch);
					} else if (uchcell.getCellType() == 0) {
						bean.setUc_h("");
					} else {
						bean.setUc_h("");
					}

					Cell remarkcell = row.getCell(30);
					if (remarkcell == null) {
						bean.setPol("");
					} else if (remarkcell.getCellType() == 1) {
						String remark = checkNullValue(remarkcell.getStringCellValue()).trim();
						bean.setRemark(remark);
					} else if (remarkcell.getCellType() == 0) {
						bean.setRemark("");
					} else {
						bean.setRemark("");
					}

					Cell speccell = row.getCell(31);
					if (speccell == null) {
						bean.setSpec("");
					} else if (speccell.getCellType() == 1) {
						String sepc = checkNullValue(speccell.getStringCellValue()).trim();
						bean.setSpec(sepc);
					} else if (speccell.getCellType() == 0) {
						bean.setSpec("");
					} else {
						bean.setSpec("");
					}

					Cell lostTuecell = row.getCell(32);
					if (lostTuecell == null) {
						bean.setLost_tue("");
					} else if (lostTuecell.getCellType() == 1) {
						String lostTue = checkNullValue(lostTuecell.getStringCellValue()).trim();
						bean.setLost_tue(lostTue);
					} else if (lostTuecell.getCellType() == 0) {
						bean.setLost_tue("");
					} else {
						bean.setLost_tue("");
					}

					Cell lengthcell = row.getCell(33);
					if (lengthcell == null) {
						bean.setLength("");
					} else if (lengthcell.getCellType() == 1) {
						String length = checkNullValue(lengthcell.getStringCellValue()).trim();
						bean.setLength(length);
					} else if (lengthcell.getCellType() == 0) {
						bean.setLength("");
					} else {
						bean.setLength("");
					}

					Cell ishccell = row.getCell(34);
					if (ishccell == null) {
						bean.setIshc("");
					} else if (ishccell.getCellType() == 1) {
						String ishc = checkNullValue(ishccell.getStringCellValue()).trim();
						bean.setIshc(ishc);
					} else if (ishccell.getCellType() == 0) {
						bean.setIshc("");
					} else {
						bean.setIshc("");
					}

					Cell reefpcell = row.getCell(35);
					if (reefpcell == null) {
						bean.setReefp("");
					} else if (reefpcell.getCellType() == 1) {
						String reefp = checkNullValue(reefpcell.getStringCellValue()).trim();
						bean.setReefp(reefp);
					} else if (reefpcell.getCellType() == 0) {
						bean.setReefp("");
					} else {
						bean.setReefp("");
					}

					Cell isdgcell = row.getCell(36);
					if (isdgcell == null) {
						bean.setIsdg("");
					} else if (isdgcell.getCellType() == 1) {
						String isdg = checkNullValue(isdgcell.getStringCellValue()).trim();
						bean.setIsdg(isdg);
					} else if (isdgcell.getCellType() == 0) {
						bean.setIsdg("");
					} else {
						bean.setIsdg("");
					}

					Cell isoogcell = row.getCell(37);
					if (isoogcell == null) {
						bean.setIsoog("");
					} else if (isoogcell.getCellType() == 1) {
						String isoog = checkNullValue(isoogcell.getStringCellValue()).trim();
						bean.setIsoog(isoog);
					} else if (isoogcell.getCellType() == 0) {
						bean.setIsoog("");
					} else {
						bean.setIsoog("");
					}

					Cell isuncocell = row.getCell(38);
					if (isuncocell == null) {
						bean.setIsunco("");
					} else if (isuncocell.getCellType() == 1) {
						String isunco = checkNullValue(isuncocell.getStringCellValue()).trim();
						bean.setIsunco(isunco);
					} else if (isuncocell.getCellType() == 0) {
						bean.setIsunco("");
					} else {
						bean.setIsunco("");
					}

					Cell fullcell = row.getCell(39);
					if (fullcell == null) {
						bean.setFull("");
					} else if (fullcell.getCellType() == 1) {
						String full = checkNullValue(fullcell.getStringCellValue()).trim();
						bean.setFull(full);
					} else if (fullcell.getCellType() == 0) {
						bean.setFull("");
					} else {
						bean.setFull("");
					}

					Cell emptycell = row.getCell(40);
					if (emptycell == null) {
						bean.setEmpty("");
					} else if (emptycell.getCellType() == 1) {
						String empty = checkNullValue(emptycell.getStringCellValue()).trim();
						bean.setEmpty(empty);
					} else if (emptycell.getCellType() == 0) {
						bean.setEmpty("");
					} else {
						bean.setEmpty("");
					}

					Cell weight1cell = row.getCell(41);
					if (weight1cell == null) {
						bean.setWeight2(0);
					} else if (weight1cell.getCellType() == 1) {
						bean.setWeight2(checkNullDouble(weight1cell.getStringCellValue()));
					} else if (weight1cell.getCellType() == 0) {
						if(weight1cell.getNumericCellValue() > 0){
							bean.setWeight2(weight1cell.getNumericCellValue());	
						}else{
							bean.setWeight2(0);
						}
					} else if (weightcell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setWeight2(0);
					} else {
						bean.setWeight2(0);
					}

					Cell specremcell = row.getCell(42);
					if (specremcell == null) {
						bean.setSpecrem("");
					} else if (specremcell.getCellType() == 1) {
						String specrem = checkNullValue(specremcell.getStringCellValue()).trim();
						bean.setSpecrem(specrem);
					} else if (specremcell.getCellType() == 0) {
						bean.setSpecrem("");
					} else {
						bean.setSpecrem("");
					}

					Cell vgmcell = row.getCell(43);
					if (vgmcell == null) {
						bean.setVgm("");
					} else if (vgmcell.getCellType() == 1) {
						String vgm = checkNullValue(vgmcell.getStringCellValue()).trim();
						bean.setVgm(vgm);
					} else if (vgmcell.getCellType() == 0) {
						bean.setVgm("");
					} else {
						bean.setVgm("");
					}

					Cell fdestcell = row.getCell(44);
					if (fdestcell == null) {
						bean.setFdest("");
					} else if (fdestcell.getCellType() == 1) {
						String fdest = checkNullValue(fdestcell.getStringCellValue()).trim();
						bean.setFdest(fdest);
					} else if (fdestcell.getCellType() == 0) {
						bean.setFdest("");
					} else {
						bean.setFdest("");
					}

					Cell odest1cell = row.getCell(45);
					if (odest1cell == null) {
						bean.setOdest1("");
					} else if (odest1cell.getCellType() == 1) {
						String odest1 = checkNullValue(odest1cell.getStringCellValue()).trim();
						bean.setOdest1(odest1);
					} else if (odest1cell.getCellType() == 0) {
						bean.setOdest1("");
					} else {
						bean.setOdest1("");
					}

					Cell odest2cell = row.getCell(46);
					if (odest2cell == null) {
						bean.setOdest2("");
					} else if (odest2cell.getCellType() == 1) {
						String odest2 = checkNullValue(odest2cell.getStringCellValue()).trim();
						bean.setOdest2(odest2);
					} else if (odest2cell.getCellType() == 0) {
						bean.setOdest2("");
					} else {
						bean.setOdest2("");
					}

					Cell odest3cell = row.getCell(47);
					if (odest3cell == null) {
						bean.setOdest3("");
					} else if (odest3cell.getCellType() == 1) {
						String odest3 = checkNullValue(odest3cell.getStringCellValue()).trim();
						bean.setOdest3(odest3);
					} else if (odest3cell.getCellType() == 0) {
						bean.setOdest3("");
					} else {
						bean.setOdest3("");
					}

			if (sb.toString().isEmpty()) {
				
			} else {
			}
				alertMsg = sb.toString();
			}
			detailList.add(bean);
			}

				// alertMsg = "Data uploaded successfully";
				DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

				String filepath = ConfigurationProps.slotMessageFilesPath+ "/COPRAR_REPORT";
				String path = filepath +"/" + FILE_DATE_FORMAT.format(new Date())+"_"+userDetails.getUserId()+ "_" + file.getOriginalFilename();

				alertMsg = CoprarReportDAO.InsertUploadData(detailList, isOverWriteable, file.getOriginalFilename(), path);
				
				File checkfile = new File(filepath);
				if (!checkfile.exists())
					checkfile.mkdir();

				File convFile = new File(path);
				FileOutputStream fos = new FileOutputStream(convFile);
				fos.write(file.getBytes());
				fos.close();
		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			alertMsg =error[0] + "-" + error[1];
		}
		return alertMsg;

	}
	

	@Override
	@Transactional
	public String uploadExcelFile(MultipartFile file, String actionFlag, String vessel, String voyage) {
		String alertMsg = "";
		@SuppressWarnings("unused")
		boolean isDeleted = false;
		try {
			CoprarReportCSV resultBean = new CoprarReportCSV();
			resultBean.setVessel(vessel);
			resultBean.setVessel(voyage);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;
			StringBuffer sb = new StringBuffer();
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				sheet = wb_hssf.getSheetAt(0);
			}
			List<CoprarReportCSV> detailList = new ArrayList<>();
			for (int rowCount = 1 ; rowCount <= sheet.getLastRowNum(); rowCount++) {
				CoprarReportCSV bean = new CoprarReportCSV();
				bean.setVessel(vessel);
				bean.setVoyage(voyage);
				HSSFRow row = (HSSFRow) sheet.getRow(rowCount);
				int rownnum = rowCount + 1;
				System.out.println("row+++++++++++++++++++++++=" + row);
				if (row != null && row.getCell(0)!=null  && row.getCell(2)!=null) {
					Cell rotationNumber = row.getCell(0);
					if (rotationNumber == null) {
						bean.setRotationNo("");
					} else if (rotationNumber.getCellType() == 1) {
						bean.setRotationNo(checkNullValue(rotationNumber.getStringCellValue()).trim());
					} else if (rotationNumber.getCellType() == 0) {
						bean.setRotationNo("");
					} else {
						bean.setRotationNo("");
					}
					
					Cell lineCode = row.getCell(1);
					if (lineCode == null) {
						bean.setLineCode("");
					} else if (lineCode.getCellType() == 1) {
						bean.setLineCode(checkNullValue(lineCode.getStringCellValue()).trim());
					} else if (lineCode.getCellType() == 0) {
						bean.setLineCode("");
					} else {
						bean.setLineCode("");
					}
					
					Cell containerNo = row.getCell(2);
					if (containerNo == null) {
						bean.setContainerNo("");
					} else if (containerNo.getCellType() == 1) {
						bean.setContainerNo(checkNullValue(containerNo.getStringCellValue()).trim());
					} else if (containerNo.getCellType() == 0) {
						bean.setContainerNo("");
					} else {
						bean.setContainerNo("");
					}
					
					Cell checkDigit = row.getCell(3);
					if (checkDigit == null) {
						bean.setCheckDigit("");
					} else if (checkDigit.getCellType() == 1) {
						bean.setCheckDigit(checkNullValue(checkDigit.getStringCellValue()).trim());
					} else if (checkDigit.getCellType() == 0) {
						bean.setCheckDigit("");
					} else {
						bean.setCheckDigit("");
					}
					
					Cell isoCode = row.getCell(4);
					if (isoCode == null) {
						bean.setIsoCode("");
					} else if (isoCode.getCellType() == 1) {
						bean.setIsoCode(checkNullValue(isoCode.getStringCellValue()).trim());
					} else if (isoCode.getCellType() == 0) {
						bean.setIsoCode("");
					} else {
						bean.setIsoCode("");
					}
					
					Cell designation = row.getCell(5);
					if (designation == null) {
						bean.setDesignation("");
					} else if (designation.getCellType() == 1) {
						bean.setDesignation(checkNullValue(designation.getStringCellValue()).trim());
					} else if (designation.getCellType() == 0) {
						bean.setDesignation("");
					} else {
						bean.setDesignation("");
					}
					
					Cell stowage = row.getCell(6);
					if (stowage == null) {
						bean.setStowage("");
					} else if (stowage.getCellType() == 1) {
						bean.setStowage(checkNullValue(stowage.getStringCellValue()).trim());
					} else if (stowage.getCellType() == 0) {
						bean.setStowage("");
					} else {
						bean.setStowage("");
					}
					
					Cell sealNo = row.getCell(7);
					if (sealNo == null) {
						bean.setSealNo("");
					} else if (sealNo.getCellType() == 1) {
						bean.setSealNo(checkNullValue(sealNo.getStringCellValue()).trim());
					} else if (sealNo.getCellType() == 0) {
						bean.setSealNo("");
					} else {
						bean.setSealNo("");
					}
					
					Cell contentCode = row.getCell(8);
					if (contentCode == null) {
						bean.setContentCode("");
					} else if (contentCode.getCellType() == 1) {
						bean.setContentCode(checkNullValue(contentCode.getStringCellValue()).trim());
					} else if (contentCode.getCellType() == 0) {
						bean.setContentCode("");
					} else {
						bean.setContentCode("");
					}
					
					Cell originalPort = row.getCell(9);
					if (originalPort == null) {
						bean.setOriginalPort("");
					} else if (originalPort.getCellType() == 1) {
						bean.setOriginalPort(checkNullValue(originalPort.getStringCellValue()).trim());
					} else if (originalPort.getCellType() == 0) {
						bean.setOriginalPort("");
					} else {
						bean.setOriginalPort("");
					}
					
					Cell loadPort = row.getCell(10);
					if (loadPort == null) {
						bean.setLoadPort("");
					} else if (loadPort.getCellType() == 1) {
						bean.setLoadPort(checkNullValue(loadPort.getStringCellValue()).trim());
					} else if (loadPort.getCellType() == 0) {
						bean.setLoadPort("");
					} else {
						bean.setLoadPort("");
					}
					
					Cell dischargePort = row.getCell(11);
					if (dischargePort == null) {
						bean.setDischargePort("");
					} else if (dischargePort.getCellType() == 1) {
						bean.setDischargePort(checkNullValue(dischargePort.getStringCellValue()).trim());
					} else if (dischargePort.getCellType() == 0) {
						bean.setDischargePort("");
					} else {
						bean.setDischargePort("");
					}
					
					Cell designationPort = row.getCell(12);
					if (designationPort == null) {
						bean.setDesignationPort("");
					} else if (designationPort.getCellType() == 1) {
						bean.setDesignationPort(checkNullValue(designationPort.getStringCellValue()).trim());
					} else if (designationPort.getCellType() == 0) {
						bean.setDesignationPort("");
					} else {
						bean.setDesignationPort("");
					}
					
					Cell consigneeName = row.getCell(13);
					if (consigneeName == null) {
						bean.setConsigneeName("");
					} else if (consigneeName.getCellType() == 1) {
						bean.setConsigneeName(checkNullValue(consigneeName.getStringCellValue()).trim());
					} else if (consigneeName.getCellType() == 0) {
						bean.setConsigneeName("");
					} else {
						bean.setConsigneeName("");
					}
					
					Cell weight = row.getCell(14);
					if (weight == null) {
						bean.setWeight("");
					} else if (weight.getCellType() == 1) {
						bean.setWeight(checkNullValue(weight.getStringCellValue()).trim());
					} else if (weight.getCellType() == 0) {
						bean.setWeight("");
					} else {
						bean.setWeight("");
					}
					
					Cell imcoCode = row.getCell(15);
					if (imcoCode == null) {
						bean.setImcoCode("");
					} else if (imcoCode.getCellType() == 1) {
						bean.setImcoCode(checkNullValue(imcoCode.getStringCellValue()).trim());
					} else if (imcoCode.getCellType() == 0) {
						bean.setImcoCode("");
					} else {
						bean.setImcoCode("");
					}
					
					Cell unNoofIMCO = row.getCell(16);
					if (unNoofIMCO == null) {
						bean.setUnNoofIMCO("");
					} else if (unNoofIMCO.getCellType() == 1) {
						bean.setUnNoofIMCO(checkNullValue(unNoofIMCO.getStringCellValue()).trim());
					} else if (unNoofIMCO.getCellType() == 0) {
						bean.setUnNoofIMCO("");
					} else {
						bean.setUnNoofIMCO("");
					}
					
					Cell imcoCode2 = row.getCell(17);
					if (imcoCode2 == null) {
						bean.setImcoCode2("");
					} else if (imcoCode2.getCellType() == 1) {
						bean.setImcoCode2(checkNullValue(imcoCode2.getStringCellValue()).trim());
					} else if (imcoCode2.getCellType() == 0) {
						bean.setImcoCode2("");
					} else {
						bean.setImcoCode2("");
					}
					
					Cell unNoofIMCO2 = row.getCell(18);
					if (unNoofIMCO2 == null) {
						bean.setUnNoofIMCO2("");
					} else if (unNoofIMCO2.getCellType() == 1) {
						bean.setUnNoofIMCO2(checkNullValue(unNoofIMCO2.getStringCellValue()).trim());
					} else if (unNoofIMCO2.getCellType() == 0) {
						bean.setUnNoofIMCO2("");
					} else {
						bean.setUnNoofIMCO2("");
					}
					
					Cell imcoCode3 = row.getCell(19);
					if (imcoCode3 == null) {
						bean.setImcoCode3("");
					} else if (imcoCode3.getCellType() == 1) {
						bean.setImcoCode3(checkNullValue(imcoCode3.getStringCellValue()).trim());
					} else if (imcoCode3.getCellType() == 0) {
						bean.setImcoCode3("");
					} else {
						bean.setImcoCode3("");
					}
					
					Cell unNoofIMCO3 = row.getCell(20);
					if (unNoofIMCO3 == null) {
						bean.setUnNoofIMCO3("");
					} else if (unNoofIMCO3.getCellType() == 1) {
						bean.setUnNoofIMCO3(checkNullValue(unNoofIMCO3.getStringCellValue()).trim());
					} else if (unNoofIMCO3.getCellType() == 0) {
						bean.setUnNoofIMCO3("");
					} else {
						bean.setUnNoofIMCO3("");
					}
					
					Cell reeferSetTemp = row.getCell(21);
					if (reeferSetTemp == null) {
						bean.setReeferSetTemp("");
					} else if (reeferSetTemp.getCellType() == 1) {
						bean.setReeferSetTemp(checkNullValue(reeferSetTemp.getStringCellValue()).trim());
					} else if (reeferSetTemp.getCellType() == 0) {
						bean.setReeferSetTemp("");
					} else {
						bean.setReeferSetTemp("");
					}
					
					Cell unitOfTemp = row.getCell(22);
					if (unitOfTemp == null) {
						bean.setUnitOfTemp("");
					} else if (unitOfTemp.getCellType() == 1) {
						bean.setUnitOfTemp(checkNullValue(unitOfTemp.getStringCellValue()).trim());
					} else if (unitOfTemp.getCellType() == 0) {
						bean.setUnitOfTemp("");
					} else {
						bean.setUnitOfTemp("");
					}
					
					Cell oogIndicator = row.getCell(23);
					if (oogIndicator == null) {
						bean.setOogIndic("");
					} else if (oogIndicator.getCellType() == 1) {
						bean.setOogIndic(checkNullValue(oogIndicator.getStringCellValue()).trim());
					} else if (oogIndicator.getCellType() == 0) {
						bean.setOogIndic("");
					} else {
						bean.setOogIndic("");
					}
					
					Cell oogCMSTop = row.getCell(24);
					if (oogCMSTop == null) {
						bean.setOogCMSTop("");
					} else if (oogCMSTop.getCellType() == 1) {
						bean.setOogCMSTop(checkNullValue(oogCMSTop.getStringCellValue()).trim());
					} else if (oogCMSTop.getCellType() == 0) {
						bean.setOogCMSTop("");
					} else {
						bean.setOogCMSTop("");
					}
					
					Cell oogCMSRight = row.getCell(25);
					if (oogCMSRight == null) {
						bean.setOogCMSRight("");
					} else if (oogCMSRight.getCellType() == 1) {
						bean.setOogCMSRight(checkNullValue(oogCMSRight.getStringCellValue()).trim());
					} else if (oogCMSRight.getCellType() == 0) {
						bean.setOogCMSRight("");
					} else {
						bean.setOogCMSRight("");
					}
					
					Cell oogCMSLeft = row.getCell(26);
					if (oogCMSLeft == null) {
						bean.setOogCMSLeft("");
					} else if (oogCMSLeft.getCellType() == 1) {
						bean.setOogCMSLeft(checkNullValue(oogCMSLeft.getStringCellValue()).trim());
					} else if (oogCMSLeft.getCellType() == 0) {
						bean.setOogCMSLeft("");
					} else {
						bean.setOogCMSLeft("");
					}
					
					Cell oogCMSFront = row.getCell(27);
					if (oogCMSFront == null) {
						bean.setOogCMSFront("");
					} else if (oogCMSFront.getCellType() == 1) {
						bean.setOogCMSFront(checkNullValue(oogCMSFront.getStringCellValue()).trim());
					} else if (oogCMSFront.getCellType() == 0) {
						bean.setOogCMSFront("");
					} else {
						bean.setOogCMSFront("");
					}
					
					Cell oogCMSBack = row.getCell(28);
					if (oogCMSBack == null) {
						bean.setOogCMSBack("");
					} else if (oogCMSBack.getCellType() == 1) {
						bean.setOogCMSBack(checkNullValue(oogCMSBack.getStringCellValue()).trim());
					} else if (oogCMSBack.getCellType() == 0) {
						bean.setOogCMSBack("");
					} else {
						bean.setOogCMSBack("");
					}
					
					Cell sourceCode = row.getCell(29);
					if (sourceCode == null) {
						bean.setSourceCode("");
					} else if (sourceCode.getCellType() == 1) {
						bean.setSourceCode(checkNullValue(sourceCode.getStringCellValue()).trim());
					} else if (sourceCode.getCellType() == 0) {
						bean.setSourceCode("");
					} else {
						bean.setSourceCode("");
					}
					
					Cell vesselCode = row.getCell(30);
					if (vesselCode == null) {
						bean.setVesselCode("");
					} else if (vesselCode.getCellType() == 1) {
						bean.setVesselCode(checkNullValue(vesselCode.getStringCellValue()).trim());
					} else if (vesselCode.getCellType() == 0) {
						bean.setVesselCode("");
					} else {
						bean.setVesselCode("");
					}
					
					Cell agentVoyageNo = row.getCell(31);
					if (agentVoyageNo == null) {
						bean.setAgentVoyageNo("");
					} else if (agentVoyageNo.getCellType() == 1) {
						bean.setAgentVoyageNo(checkNullValue(agentVoyageNo.getStringCellValue()).trim());
					} else if (agentVoyageNo.getCellType() == 0) {
						bean.setAgentVoyageNo("");
					} else {
						bean.setAgentVoyageNo("");
					}
					
					Cell outBountRotation = row.getCell(32);
					if (outBountRotation == null) {
						bean.setOutbountRotation("");
					} else if (outBountRotation.getCellType() == 1) {
						bean.setOutbountRotation(checkNullValue(outBountRotation.getStringCellValue()).trim());
					} else if (outBountRotation.getCellType() == 0) {
						bean.setOutbountRotation("");
					} else {
						bean.setOutbountRotation("");
					}
					
					Cell iptIndicator = row.getCell(33);
					if (iptIndicator == null) {
						bean.setIptIndicator("");
					} else if (iptIndicator.getCellType() == 1) {
						bean.setIptIndicator(checkNullValue(iptIndicator.getStringCellValue()).trim());
					} else if (iptIndicator.getCellType() == 0) {
						bean.setIptIndicator("");
					} else {
						bean.setIptIndicator("");
					}
					
					Cell damageIndicator = row.getCell(34);
					if (damageIndicator == null) {
						bean.setDamageIndicator("");
					} else if (damageIndicator.getCellType() == 1) {
						bean.setDamageIndicator(checkNullValue(damageIndicator.getStringCellValue()).trim());
					} else if (damageIndicator.getCellType() == 0) {
						bean.setDamageIndicator("");
					} else {
						bean.setDamageIndicator("");
					}
					
					Cell terminalID = row.getCell(35);
					if (terminalID == null) {
						bean.setTerminalID("");
					} else if (terminalID.getCellType() == 1) {
						bean.setTerminalID(checkNullValue(terminalID.getStringCellValue()).trim());
					} else if (terminalID.getCellType() == 0) {
						bean.setTerminalID("");
					} else {
						bean.setTerminalID("");
					}
					
					Cell containerCategory = row.getCell(36);
					if (containerCategory == null) {
						bean.setContainerCategory("");
					} else if (containerCategory.getCellType() == 1) {
						bean.setContainerCategory(checkNullValue(containerCategory.getStringCellValue()).trim());
					} else if (containerCategory.getCellType() == 0) {
						bean.setContainerCategory("");
					} else {
						bean.setContainerCategory("");
					}
					
					Cell containerCategoryStatus = row.getCell(37);
					if (containerCategoryStatus == null) {
						bean.setContainerCategoryStatus("");
					} else if (containerCategoryStatus.getCellType() == 1) {
						bean.setContainerCategoryStatus(checkNullValue(containerCategoryStatus.getStringCellValue()).trim());
					} else if (containerCategoryStatus.getCellType() == 0) {
						bean.setContainerCategoryStatus("");
					} else {
						bean.setContainerCategoryStatus("");
					}
					
					Cell sea_airCargoIndicator = row.getCell(38);
					if (sea_airCargoIndicator == null) {
						bean.setSea_airCargoIndicator("");
					} else if (sea_airCargoIndicator.getCellType() == 1) {
						bean.setSea_airCargoIndicator(checkNullValue(sea_airCargoIndicator.getStringCellValue()).trim());
					} else if (sea_airCargoIndicator.getCellType() == 0) {
						bean.setSea_airCargoIndicator("");
					} else {
						bean.setSea_airCargoIndicator("");
					}
					
					Cell stackGroupCode = row.getCell(39);
					if (stackGroupCode == null) {
						bean.setStackGroupCode("");
					} else if (stackGroupCode.getCellType() == 1) {
						bean.setStackGroupCode(checkNullValue(stackGroupCode.getStringCellValue()).trim());
					} else if (stackGroupCode.getCellType() == 0) {
						bean.setStackGroupCode("");
					} else {
						bean.setStackGroupCode("");
					}
					
					Cell consigneeCode = row.getCell(40);
					if (consigneeCode == null) {
						bean.setConsigneeCode("");
					} else if (consigneeCode.getCellType() == 1) {
						bean.setConsigneeCode(checkNullValue(consigneeCode.getStringCellValue()).trim());
					} else if (consigneeCode.getCellType() == 0) {
						bean.setConsigneeCode("");
					} else {
						bean.setConsigneeCode("");
					}
					

			if (sb.toString().isEmpty()) {
				
			} else {
			}
				alertMsg = sb.toString();
			}
			detailList.add(bean);
			}
			resultBean.setResultBean(detailList);

				// alertMsg = "Data uploaded successfully";
				DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

				String filepath = ConfigurationProps.slotMessageFilesPath+ "/COPRAR_REPORT_CSV";
				String path = filepath +"/" + FILE_DATE_FORMAT.format(new Date())+"_"+userDetails.getUserId()+ "_" + file.getOriginalFilename();

				boolean status = CoprarReportDAO.InsertExcelUploadData(resultBean, file.getOriginalFilename(), path);
				
				if (status) {
					alertMsg = "uploaded successfully!";
				} else {
					alertMsg = "Not Saved!";						
				}
				
				File checkfile = new File(filepath);
				if (!checkfile.exists())
					checkfile.mkdir();

				File convFile = new File(path);
				FileOutputStream fos = new FileOutputStream(convFile);
				fos.write(file.getBytes());
				fos.close();
		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			alertMsg =error[0] + "-" + error[1];
		}
		return alertMsg;

	}
	

	@SuppressWarnings("unchecked")		
	@Override	
	public String uploadCSVFile(MultipartFile file, String actionFlag, String vessel, String voyage) throws CustomException, IOException, Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<CoprarReportCSV> orginalObj = new ArrayList<>();
		CoprarReportCSV resultSet = new CoprarReportCSV();
		String quantityAlert = "";
		boolean check = true;
		int rowCount = 1;
		int countofLoop = 0;

		InputStream in;
		CoprarReportCSV bean = new CoprarReportCSV();
		String fileName = file.getOriginalFilename();
		try {
			String alertMsg = "";
			String rotationNo = null;
			String lineCode = null;
			String containerNo = null;
			Double hsfo = null;
			Double lmgo = null;
			Double mgo = null;
			in = file.getInputStream();

			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

			String filepath = ConfigurationProps.slotMessageFilesPath+ "/COPRAR_REPORT_CSV";
			String path = filepath +"/" + FILE_DATE_FORMAT.format(new Date())+"_"+userDetails.getUserId()+ "_" + file.getOriginalFilename();
			DateFormat FILE_Date_Mail = new SimpleDateFormat("dd-MM-yyyy");
			String dtfmt = FILE_Date_Mail.format(new Date());
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			BufferedReader reader = new BufferedReader(new InputStreamReader(in));
			
			String line;
			List list=new ArrayList();
			HashMap mMap = new HashMap();
			if(CoprarReportDAO.checkFileExist(fileName)) {
				quantityAlert = "This file is already uploaded.";
				check = false;
			} else {
				while ((line = reader.readLine()) != null) {
				CoprarReportCSV objFileUploadBean2 = new CoprarReportCSV();
				
				//System.out.println(line);
				
				String [] larr=line.replaceAll("\"\"", "").replaceAll("\"", "").split(",", -1);
			
				if(larr.length==41) {
					objFileUploadBean2.setVessel(vessel);
					objFileUploadBean2.setVoyage(voyage);
					if (larr[0] == null || larr[0] == "" || larr[0].isEmpty()) {
						quantityAlert = "<li> row " + (rowCount + 1) + " : Rotation Number is empty. CSV file cannot be uploaded.";
						check = false;
						break;
					} else {
						rotationNo = larr[0].trim();
						objFileUploadBean2.setRotationNo(larr[0].trim());		
					}
					
					if (larr[1] == null || larr[1] == "" || larr[1].isEmpty()) {
						quantityAlert = "<li> row " + (rowCount + 1) + " : Line Code is empty. CSV file cannot be uploaded.";
						check = false;
						break;
					} else {
						lineCode = larr[1].trim();
						objFileUploadBean2.setLineCode(larr[1].trim());		
					}
					
					if (larr[2] == null || larr[2] == "" || larr[2].isEmpty()) {
						quantityAlert = "<li> row " + (rowCount + 1) + " : Container no. is empty. CSV file cannot be uploaded.";
						check = false;
						break;
					} else {
						containerNo = larr[2].trim();
						objFileUploadBean2.setContainerNo(larr[2].trim());		
					}
					
					if (larr[3] == null || larr[3] == "" || larr[3].isEmpty()) {
						objFileUploadBean2.setCheckDigit("");	
					} else {
						objFileUploadBean2.setCheckDigit(larr[3].trim());		
					}
					
					if (larr[4] == null || larr[4] == "" || larr[4].isEmpty()) {
						objFileUploadBean2.setIsoCode("");	
					} else {
						objFileUploadBean2.setIsoCode(larr[4].trim());		
					}
					
					if (larr[5] == null || larr[5] == "" || larr[5].isEmpty()) {
						objFileUploadBean2.setDesignation("");	
					} else {
						objFileUploadBean2.setDesignation(larr[5].trim());		
					}
					
					if (larr[6] == null || larr[6] == "" || larr[6].isEmpty()) {
						objFileUploadBean2.setStowage("");	
					} else {
						objFileUploadBean2.setStowage(larr[6].trim());		
					}
					
					if (larr[7] == null || larr[7] == "" || larr[7].isEmpty()) {
						objFileUploadBean2.setSealNo("");	
					} else {
						objFileUploadBean2.setSealNo(larr[7].trim());		
					}
					
					if (larr[8] == null || larr[8] == "" || larr[8].isEmpty()) {
						objFileUploadBean2.setContentCode("");	
					} else {
						objFileUploadBean2.setContentCode(larr[8].trim());		
					}
					
					if (larr[9] == null || larr[9] == "" || larr[9].isEmpty()) {
						objFileUploadBean2.setOriginalPort("");	
					} else {
						objFileUploadBean2.setOriginalPort(larr[9].trim());		
					}
					
					if (larr[10] == null || larr[10] == "" || larr[10].isEmpty()) {
						objFileUploadBean2.setLoadPort("");	
					} else {
						objFileUploadBean2.setLoadPort(larr[10].trim());		
					}
					
					if (larr[11] == null || larr[11] == "" || larr[11].isEmpty()) {
						objFileUploadBean2.setDischargePort("");	
					} else {
						objFileUploadBean2.setDischargePort(larr[11].trim());		
					}
					
					if (larr[12] == null || larr[12] == "" || larr[12].isEmpty()) {
						objFileUploadBean2.setDesignationPort("");	
					} else {
						objFileUploadBean2.setDesignationPort(larr[12].trim());		
					}
					
					if (larr[13] == null || larr[13] == "" || larr[13].isEmpty()) {
						objFileUploadBean2.setConsigneeName("");	
					} else {
						objFileUploadBean2.setConsigneeName(larr[13].trim());		
					}
					
					if (larr[14] == null || larr[14] == "" || larr[14].isEmpty()) {
						objFileUploadBean2.setWeight("0");	
					} else {
						objFileUploadBean2.setWeight(larr[14].trim());		
					}
					
					if (larr[15] == null || larr[15] == "" || larr[15].isEmpty()) {
						objFileUploadBean2.setImcoCode("");	
					} else {
						objFileUploadBean2.setImcoCode(larr[15].trim());		
					}
					
					if (larr[16] == null || larr[16] == "" || larr[16].isEmpty()) {
						objFileUploadBean2.setUnNoofIMCO("");	
					} else {
						objFileUploadBean2.setUnNoofIMCO(larr[16].trim());		
					}
					
					if (larr[17] == null || larr[17] == "" || larr[17].isEmpty()) {
						objFileUploadBean2.setImcoCode2("");	
					} else {
						objFileUploadBean2.setImcoCode2(larr[17].trim());		
					}
					
					if (larr[18] == null || larr[18] == "" || larr[18].isEmpty()) {
						objFileUploadBean2.setUnNoofIMCO2("");	
					} else {
						objFileUploadBean2.setUnNoofIMCO2(larr[18].trim());		
					}
					
					if (larr[19] == null || larr[19] == "" || larr[19].isEmpty()) {
						objFileUploadBean2.setImcoCode3("");	
					} else {
						objFileUploadBean2.setImcoCode3(larr[19].trim());		
					}
					
					if (larr[20] == null || larr[20] == "" || larr[20].isEmpty()) {
						objFileUploadBean2.setUnNoofIMCO3("");	
					} else {
						objFileUploadBean2.setUnNoofIMCO3(larr[20].trim());		
					}
					
					if (larr[21] == null || larr[21] == "" || larr[21].isEmpty()) {
						objFileUploadBean2.setReeferSetTemp("");	
					} else {
						objFileUploadBean2.setReeferSetTemp(larr[21].trim());		
					}
					
					if (larr[22] == null || larr[22] == "" || larr[22].isEmpty()) {
						objFileUploadBean2.setUnitOfTemp("");	
					} else {
						objFileUploadBean2.setUnitOfTemp(larr[22].trim());		
					}
					
					if (larr[23] == null || larr[23] == "" || larr[23].isEmpty()) {
						objFileUploadBean2.setOogIndic("");	
					} else {
						objFileUploadBean2.setOogIndic(larr[23].trim());		
					}
					
					if (larr[24] == null || larr[24] == "" || larr[24].isEmpty()) {
						objFileUploadBean2.setOogCMSTop("");	
					} else {
						objFileUploadBean2.setOogCMSTop(larr[24].trim());		
					}
					
					if (larr[25] == null || larr[25] == "" || larr[25].isEmpty()) {
						objFileUploadBean2.setOogCMSRight("");	
					} else {
						objFileUploadBean2.setOogCMSRight(larr[25].trim());		
					}
					
					if (larr[26] == null || larr[26] == "" || larr[26].isEmpty()) {
						objFileUploadBean2.setOogCMSLeft("");	
					} else {
						objFileUploadBean2.setOogCMSLeft(larr[26].trim());		
					}
					
					if (larr[27] == null || larr[27] == "" || larr[27].isEmpty()) {
						objFileUploadBean2.setOogCMSFront("");	
					} else {
						objFileUploadBean2.setOogCMSFront(larr[27].trim());		
					}
					
					if (larr[28] == null || larr[28] == "" || larr[28].isEmpty()) {
						objFileUploadBean2.setOogCMSBack("");	
					} else {
						objFileUploadBean2.setOogCMSBack(larr[28].trim());		
					}
					
					if (larr[29] == null || larr[29] == "" || larr[29].isEmpty()) {
						objFileUploadBean2.setSourceCode("");	
					} else {
						objFileUploadBean2.setSourceCode(larr[29].trim());		
					}
					
					if (larr[30] == null || larr[30] == "" || larr[30].isEmpty()) {
						objFileUploadBean2.setVesselCode("");	
					} else {
						objFileUploadBean2.setVesselCode(larr[30].trim());		
					}
					
					if (larr[31] == null || larr[31] == "" || larr[31].isEmpty()) {
						objFileUploadBean2.setAgentVoyageNo("");	
					} else {
						objFileUploadBean2.setAgentVoyageNo(larr[31].trim());		
					}
					
					if (larr[32] == null || larr[32] == "" || larr[32].isEmpty()) {
						objFileUploadBean2.setOutbountRotation("");	
					} else {
						objFileUploadBean2.setOutbountRotation(larr[32].trim());		
					}
					
					if (larr[33] == null || larr[33] == "" || larr[33].isEmpty()) {
						objFileUploadBean2.setIptIndicator("");	
					} else {
						objFileUploadBean2.setIptIndicator(larr[33].trim());		
					}
					
					if (larr[34] == null || larr[34] == "" || larr[34].isEmpty()) {
						objFileUploadBean2.setDamageIndicator("");	
					} else {
						objFileUploadBean2.setDamageIndicator(larr[34].trim());		
					}
					
					if (larr[35] == null || larr[35] == "" || larr[35].isEmpty()) {
						objFileUploadBean2.setTerminalID("");	
					} else {
						objFileUploadBean2.setTerminalID(larr[35].trim());		
					}
					
					if (larr[36] == null || larr[36] == "" || larr[36].isEmpty()) {
						objFileUploadBean2.setContainerCategory("");	
					} else {
						objFileUploadBean2.setContainerCategory(larr[36].trim());		
					}
					
					if (larr[37] == null || larr[37] == "" || larr[37].isEmpty()) {
						objFileUploadBean2.setContainerCategoryStatus("");	
					} else {
						objFileUploadBean2.setContainerCategoryStatus(larr[37].trim());		
					}
					
					if (larr[38] == null || larr[38] == "" || larr[38].isEmpty()) {
						objFileUploadBean2.setSea_airCargoIndicator("");	
					} else {
						objFileUploadBean2.setSea_airCargoIndicator(larr[38].trim());		
					}
					
					if (larr[39] == null || larr[39] == "" || larr[39].isEmpty()) {
						objFileUploadBean2.setStackGroupCode("");	
					} else {
						objFileUploadBean2.setStackGroupCode(larr[39].trim());		
					}
					
					if (larr[40] == null || larr[40] == "" || larr[40].isEmpty()) {
						objFileUploadBean2.setConsigneeCode("");	
					} else {
						objFileUploadBean2.setConsigneeCode(larr[40].trim());		
					}

					orginalObj.add(objFileUploadBean2);
					rowCount++;
				} else {
					quantityAlert = "<li> row " + (rowCount + 1) + " : Length of the row is not 41. File will not be uploaded.";
					check = false;
					break;
				}
				
			}
			resultSet.setResultBean(orginalObj);
		}
			if (check) {
					// alertMsg = "Data uploaded successfully";
					boolean status = CoprarReportDAO.InsertExcelUploadData(resultSet, file.getOriginalFilename(), path);
					
					File convFile = new File(path);
					FileOutputStream fos = new FileOutputStream(convFile);
					fos.write(file.getBytes());
					fos.close();
					if (status) {
						quantityAlert = "uploaded successfully!";
					} else {
						quantityAlert = "Not Saved!";						
					}
			}
			

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return quantityAlert;
	}

	private String checkNullValue(String value) {
		try {

			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}

	private int checkNullInteger(String value) {

		int t = 0;
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			} else {
				t = Integer.parseInt(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	private double checkNullDouble(String value) {

		double t = 0;
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			} else {
				t = Double.parseDouble(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	@SuppressWarnings("unused")
	private int getLength(String text) {
		int decimalPlaces = 0;
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces).length();
			} else {
				decimalPlaces = text.length();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	private String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	public static boolean isNumeric(String str) {
		try {
			@SuppressWarnings("unused")
			double d = Double.parseDouble(str);
		} catch (NumberFormatException nfe) {
			return false;
		}
		return true;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	@Override
	public void generateExcel(CoprarReport bean, String filepath, String fileNme) {
	
		try {
			String voyage = bean.getVoyageCode();
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("COPRAR Report_" +voyage);
			sheet1.setZoom(5, 4);

			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			org.apache.poi.ss.usermodel.Cell cell;

			// Footer footer = sheet1.getFooter();
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);

			PrintSetup ps = sheet1.getPrintSetup();

			// sheet1.setAutobreaks(true);

			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);

			XSSFColor color_blue = getXSSFColor("336699");

			Font font2 = wb.createFont();
			CellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			/*Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Quotation For Mlo's");*/
			getReportHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 1;
			
			
			List<Map<String, Object>> rows = CoprarReportDAO.generateExcel(bean);
			CellStyle cellStyle1 = wb.createCellStyle();
			cellStyle1.setBorderBottom((short) 1);
			cellStyle1.setBorderTop((short) 1);
			cellStyle1.setBorderRight((short) 1);
			cellStyle1.setBorderLeft((short) 1);
 
			CreationHelper createHelper = wb.getCreationHelper();
			short dateFormat = createHelper.createDataFormat().getFormat("dd/mm/yyyy");
			
			CellStyle cellStyle2 = wb.createCellStyle();
			cellStyle2.setBorderBottom((short) 1);
			cellStyle2.setBorderTop((short) 1);
			cellStyle2.setBorderRight((short) 1);
			cellStyle2.setBorderLeft((short) 1);
			cellStyle2.setWrapText(true);
			cellStyle2.setDataFormat(dateFormat);
			
			for (Map rowdb : rows) {
				int colIndx = 0;
				
				Row = sheet1.createRow(rowIndx);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("vessel"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("voyage"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ex_voyage"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("sender"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("port"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("operator"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pol"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pod"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("booking_id"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("number"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("type"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("f_e"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("weight"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("prefix"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("container_id"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("dg_cl"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("unno"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("sec_lab"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("t_set"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("t_min"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("t_max"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("commodity"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oh"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("owl"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("owr"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("olf"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ola"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("uc_l"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("uc_w"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("uc_h"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("remark"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("spec"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lost_tue"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("length"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ishc"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("reefp"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("isdg"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("isoog"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("isunco"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("full_1"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("empty"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("weight_2"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("specrem"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("vgm"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fdest"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odest1"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odest2"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odest3"))));
				cell.setCellStyle(cellStyle1);
				
				rowIndx++;
			}
			
			sheet1.setDefaultColumnWidth(20);
			
			String fName = "/"+fileNme+".xlsx";
			String fileName = filepath + fName;

			FileOutputStream fileOut = new FileOutputStream(fileName);

			wb.write(fileOut);
			fileOut.close();

		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (Exception e) {

			e.printStackTrace();
		}
		
	}
	
	
	private void setHeading(Workbook wb, CellStyle cellStyle) {

		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		
		font.setFontName("Arial");
		font.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_LEFT);
		
		cellStyle.setBorderBottom((short) 1);
		cellStyle.setBorderTop((short) 1);
		cellStyle.setBorderRight((short) 1);
		cellStyle.setBorderLeft((short) 1);
		cellStyle.setFont(font);
		cellStyle.setFont(font);

		cellStyle.setFont(font);

		cellStyle.setFont(font);
		cellStyle.setWrapText(false);

	}
	
	private void getReportHeadings(Sheet sheet1, Workbook wb) {
		Row row1 = sheet1.createRow(0);
		
		CellStyle style = wb.createCellStyle();
		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.TEAL.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		
		int index=0;

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VSL Name");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Imp Voy");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Exp Voy");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Sender");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Port");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Operator");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Booking Id");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("No");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Type");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("F/E");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Wt (KGM)");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Prefix");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Ctr Id");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("DgCl");
	
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("UNNO");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("2nd Lab");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TSET");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TMIN");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TMAX");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Commodity");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OH");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWL");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWR");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OLF");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OLA");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("UC L");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("UC W");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("UC H");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Remark");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SPEC");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Lost TEU");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LENGTH");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ISHC");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("REEFP");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ISDG");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ISOOG");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ISUNCO");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Full");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Empty");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Weight");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SPECREM");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VGM");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FDEST");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODEST1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODEST2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODEST3");
		
	}
	

	@Override
	public void generateExcelCSV(CoprarReport bean, String filepath, String fileNme) {
	
		try {
			String voyage = bean.getVoyageCode();
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("COPRAR CSV Report_" +voyage);
			sheet1.setZoom(5, 4);

			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			org.apache.poi.ss.usermodel.Cell cell;

			// Footer footer = sheet1.getFooter();
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);

			PrintSetup ps = sheet1.getPrintSetup();

			// sheet1.setAutobreaks(true);

			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);

			XSSFColor color_blue = getXSSFColor("336699");

			Font font2 = wb.createFont();
			CellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			/*Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Quotation For Mlo's");*/
			getReportHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 1;
			
			
			List<Map<String, Object>> rows = CoprarReportDAO.generateExcelCSV(bean);
			CellStyle cellStyle1 = wb.createCellStyle();
			cellStyle1.setBorderBottom((short) 1);
			cellStyle1.setBorderTop((short) 1);
			cellStyle1.setBorderRight((short) 1);
			cellStyle1.setBorderLeft((short) 1);
 
			CreationHelper createHelper = wb.getCreationHelper();
			short dateFormat = createHelper.createDataFormat().getFormat("dd/mm/yyyy");
			
			CellStyle cellStyle2 = wb.createCellStyle();
			cellStyle2.setBorderBottom((short) 1);
			cellStyle2.setBorderTop((short) 1);
			cellStyle2.setBorderRight((short) 1);
			cellStyle2.setBorderLeft((short) 1);
			cellStyle2.setWrapText(true);
			cellStyle2.setDataFormat(dateFormat);
			
			for (Map rowdb : rows) {
				int colIndx = 0;
				
				Row = sheet1.createRow(rowIndx);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("vessel_name"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("voyageNo"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("voyageNo"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf("MARSALINER")));
				cell.setCellStyle(cellStyle1);
				
				String terminalId = String.valueOf(rowdb.get("terminal_id"));
				String port = "";
				if (terminalId.equalsIgnoreCase("T3")) {
					port = "AEJEC";
				} else if (terminalId.equalsIgnoreCase("T2")) {
					port = "AEJEB";
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(port));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("line_code"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(port));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("discharge_port"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(""));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("1");
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				String isoCode = String.valueOf(rowdb.get("iso_code"));
				cell.setCellValue(checkData(String.valueOf(rowdb.get("iso_code"))));
				cell.setCellStyle(cellStyle1);
				
				String fE = String.valueOf(rowdb.get("designation"));
				if (fE.trim().equalsIgnoreCase("T/S") || fE.trim().equalsIgnoreCase("EXP")) {
					fE = "F";
				} else if (fE.trim().equalsIgnoreCase("MT") || fE.trim().equalsIgnoreCase("TMT")) {
					fE = "E";
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(fE);
				cell.setCellStyle(cellStyle1);

				String weight = String.valueOf(rowdb.get("weight"));
				Double weigh = CommonExcelUtils.convertStringToDouble(weight);
				weigh = weigh * 100;
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(weigh);
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("XXXX");
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("1234567");
				cell.setCellStyle(cellStyle1);

				String imco = String.valueOf(rowdb.get("imco_code"));
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco_code"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("un_no_of_imco"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco_code_2"))));
				cell.setCellStyle(cellStyle1);
				
				String reeferTemp = String.valueOf(rowdb.get("reefer_temp"));
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("reefer_temp"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oog_cms_top"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oog_cms_right"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oog_cms_left"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oog_cms_front"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oog_cms_back"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);

				String containerLength = "";
				if (isoCode.trim().startsWith("4") || isoCode.trim().startsWith("L")) {
					containerLength = "40'";
				} else if (isoCode.trim().startsWith("9")) {
					containerLength = "45";
				}  else if (isoCode.trim().startsWith("2")) {
					containerLength = "20'";
				}
				String length = "";
				if (containerLength.equals("40'") && fE.equals("F")) {
					length = "40' FULL";
				} 
				if (containerLength.equals("20'") && fE.equals("F")) {
					length = "20' FULL";
				} 
				if (containerLength.equals("40'") && fE.equals("E")) {
					length = "40' EMPTY";
				} 
				if (containerLength.equals("20'") && fE.equals("E")) {
					length = "20' EMPTY";
				} 
				if (containerLength.equals("40'") && (reeferTemp != null && !reeferTemp.isEmpty())) {
					length = "REEFER 40'";
				}
				if (containerLength.equals("20'") && (reeferTemp != null && !reeferTemp.isEmpty())) {
					length = "REEFER 20'";
				}
				if (containerLength.equals("40'") && (imco != null && !imco.isEmpty())) {
					length = "DG40'";
				}
				if (containerLength.equals("20'") && (imco != null && !imco.isEmpty())) {
					length = "DG40'";
				}
				String oogTop = String.valueOf(rowdb.get("oog_cms_top"));
				String oogRight = String.valueOf(rowdb.get("oog_cms_right"));
				String oogLeft = String.valueOf(rowdb.get("oog_cms_left"));
				String oogFront = String.valueOf(rowdb.get("oog_cms_front"));
				String oogBack = String.valueOf(rowdb.get("oog_cms_back"));
				if (containerLength.equals("40'") && ((oogTop != null && !oogTop.isEmpty()) || (oogRight != null && !oogRight.isEmpty()) || (oogLeft != null && !oogLeft.isEmpty()) || (oogFront != null && !oogFront.isEmpty())  || (oogBack != null && !oogBack.isEmpty()))) {
					length = "OOG 40'";
				}
				if (containerLength.equals("20'") && ((oogTop != null && !oogTop.isEmpty()) || (oogRight != null && !oogRight.isEmpty()) || (oogLeft != null && !oogLeft.isEmpty()) || (oogFront != null && !oogFront.isEmpty())  || (oogBack != null && !oogBack.isEmpty()))) {
					length = "OOG 20'";
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(length);
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(containerLength);
				cell.setCellStyle(cellStyle1);

				String ishc = "";
				if (isoCode != null && !isoCode.isEmpty() && (isoCode.equals("4510") || isoCode.equals("4500") || isoCode.equals("9510") || isoCode.equals("9500"))) {
					ishc = "1";
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(ishc);
				cell.setCellStyle(cellStyle1);
				
				String reefP = "";
				if (reeferTemp != null && !reeferTemp.isEmpty()) {
					reefP = "1";
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(reefP);
				cell.setCellStyle(cellStyle1);

				String imcoP = "";
				if (imco != null && !imco.isEmpty()) {
					imcoP = "1";
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(imcoP);
				cell.setCellStyle(cellStyle1);

				String isOOG = "";
				String oogIndi = String.valueOf(rowdb.get("oog_indicator"));
				if (oogIndi != null && !oogIndi.isEmpty() && oogIndi.equals("Y")) {
					isOOG = "1";
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(isOOG);
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);

				String full = "";
				if (fE != null && !fE.isEmpty() && fE.equals("F")) {
					full = "1";
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(full);
				cell.setCellStyle(cellStyle1);

				String empty = "";
				if (fE != null && !fE.isEmpty() && fE.equals("E")) {
					empty = "1";
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(empty);
				cell.setCellStyle(cellStyle1);
				
				
				double weightNew = 0;
				if (weigh == 0) {
					weightNew = 0;
				} else if (weigh > 0) {
					weightNew = weigh / 1000;
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(weightNew);
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);

				String vgm = "0";
				if (fE != null && !fE.isEmpty() && fE.equals("F")) {
					vgm = "1";
				} else if (fE != null && !fE.isEmpty() && fE.equals("E")) {
					vgm = "0";
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(vgm);
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("designation_port"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue("");
				cell.setCellStyle(cellStyle1);
				
				rowIndx++;
			}
			
			sheet1.setDefaultColumnWidth(20);
			
			String fName = "/"+fileNme+".xlsx";
			String fileName = filepath + fName;

			FileOutputStream fileOut = new FileOutputStream(fileName);

			wb.write(fileOut);
			fileOut.close();

		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (Exception e) {

			e.printStackTrace();
		}
		
	}
	
}
