package com.feedertech.commercial.insurance;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.insurance.lohapproval.LohApproval;
import com.feedertech.commercial.spca.spcareport.SpcaReportBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;

@Service
public class InsuranceMasterServiceImpl implements InsuranceMasterService {

	@Autowired
	InsuranceMasterDao insuranceMasterDao;
	
	@Autowired
	ExportLogDAO exportdao;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<InsuranceMasterBean> getInsuranceMasterList() {
		List<InsuranceMasterBean> lInsuranceMasterBean = insuranceMasterDao.getInsuranceMasterList();
		return lInsuranceMasterBean;
	}

	@Override
	public List<InsuranceMasterOtBean> getInsuranceMasterOtList() {
		List<InsuranceMasterOtBean> lInsuranceMasterOtBean = insuranceMasterDao.getInsuranceMasterOtList();
		return lInsuranceMasterOtBean;
	}

	@Override
	public List<InsuranceMasterBean> getInsuranceMaster(String vesselCode) {
		List<InsuranceMasterBean> lInsuranceMasterBean = insuranceMasterDao.getInsuranceMaster(vesselCode);
		for (InsuranceMasterBean insuranceMasterBean : lInsuranceMasterBean) {
			String ownerType = insuranceMasterBean.getOwnerType();
			if (ownerType.equalsIgnoreCase("S")) {
				insuranceMasterBean.setInsuranceTypeHMBean(insuranceMasterDao.getInsuranceTypeHM(insuranceMasterBean.getInsuranceMasterId()));
				insuranceMasterBean.setInsuranceTypePIBean(insuranceMasterDao.getInsuranceTypePI(insuranceMasterBean.getInsuranceMasterId()));
				insuranceMasterBean.setlInsuranceTypeAWRBean(insuranceMasterDao.getInsuranceTypeAWR(insuranceMasterBean.getInsuranceMasterId()));
				insuranceMasterBean.setlInsuranceTypeKNRLOHBean(insuranceMasterDao.getInsuranceTypeKNRLOH(insuranceMasterBean.getInsuranceMasterId()));
				insuranceMasterBean.setInsuranceTypeLOHBean(insuranceMasterDao.getInsuranceTypeLOH(insuranceMasterBean.getInsuranceMasterId()));
				insuranceMasterBean.setInsuranceTypeClassOTBean(insuranceMasterDao.getInsuranceTypeClassOT(insuranceMasterBean.getInsuranceMasterId()));
				insuranceMasterBean.setInsuranceTypeClassTWOBean(insuranceMasterDao.getInsuranceTypeClassTWO(insuranceMasterBean.getInsuranceMasterId()));
				insuranceMasterBean.setInsuranceTypeClassTBean(insuranceMasterDao.getInsuranceTypeClassT(insuranceMasterBean.getInsuranceMasterId()));
			} else if (ownerType.equalsIgnoreCase("C")) {
				insuranceMasterBean.setInsuranceTypeCLBean(insuranceMasterDao.getInsuranceTypeCL(insuranceMasterBean.getInsuranceMasterId()));
			}
		}
		return lInsuranceMasterBean;
	}

	@Override
	public InsuranceMasterOtBean getInsuranceMasterOt(Long insuranceMasterId) {
		return insuranceMasterDao.getInsuranceMasterOt(insuranceMasterId);
	}

	@Override
	public InsuranceMasterResultBean saveInsuranceMaster(InsuranceMasterBean objInsuranceMasterBean) throws Exception {
		InsuranceMasterResultBean insuranceMasterResultBean = new InsuranceMasterResultBean();
		Long insuranceMasterId = objInsuranceMasterBean.getInsuranceMasterId();
		if (insuranceMasterId==null || insuranceMasterId == NumberUtils.LONG_ZERO) {
			insuranceMasterId = insuranceMasterDao.saveInsuranceMaster(objInsuranceMasterBean);
		}
		if (insuranceMasterId > NumberUtils.LONG_ZERO) {
			boolean isSuccess = false;
			boolean isSaved = false;
			boolean isUpdated = false;
			if (objInsuranceMasterBean.getInsuranceTypeCode().equalsIgnoreCase(CommonUtil.INS_TYPE_AWR_CODE)) {
				List<InsuranceTypeAWRBean> lInsuranceTypeAWRBean = objInsuranceMasterBean.getlInsuranceTypeAWRBean();
				List<InsuranceTypeAWRBean> saveList = new ArrayList<InsuranceTypeAWRBean>();
				List<InsuranceTypeAWRBean> updateList = new ArrayList<InsuranceTypeAWRBean>();
				for (InsuranceTypeAWRBean insuranceTypeAWRBean : lInsuranceTypeAWRBean) {
					if (insuranceTypeAWRBean.getInsuranceTypeId() == NumberUtils.LONG_ZERO) {
						saveList.add(insuranceTypeAWRBean);
					} else {
						updateList.add(insuranceTypeAWRBean);
					}
				}

				if (saveList.size() > 0) {
					isSaved = insuranceMasterDao.saveInsuranceTypeAWR(saveList, insuranceMasterId);
				} else {
					isSaved = true;
				}

				if (updateList.size() > 0) {
					isUpdated = insuranceMasterDao.updateInsuranceTypeAWR(updateList);
				} else {
					isUpdated = true;
				}

				isSuccess = isUpdated && isSaved;

				if (isSuccess) {
					objInsuranceMasterBean.setlInsuranceTypeAWRBean(insuranceMasterDao.getInsuranceTypeAWR(insuranceMasterId));
				}
			} else if (objInsuranceMasterBean.getInsuranceTypeCode().equalsIgnoreCase(CommonUtil.INS_TYPE_KNRLOH_CODE)) {
				List<InsuranceTypeKNRLOHBean> lInsuranceTypeKNRLOHBean = objInsuranceMasterBean.getlInsuranceTypeKNRLOHBean();
				List<InsuranceTypeKNRLOHBean> saveList = new ArrayList<InsuranceTypeKNRLOHBean>();
				List<InsuranceTypeKNRLOHBean> updateList = new ArrayList<InsuranceTypeKNRLOHBean>();
				for (InsuranceTypeKNRLOHBean insuranceTypeKNRLOHBean : lInsuranceTypeKNRLOHBean) {
					if (insuranceTypeKNRLOHBean.getInsuranceTypeId() == NumberUtils.LONG_ZERO) {
						saveList.add(insuranceTypeKNRLOHBean);
					} else {
						updateList.add(insuranceTypeKNRLOHBean);
					}
				}

				if (saveList.size() > 0) {
					isSaved = insuranceMasterDao.saveInsuranceTypeKNRLOH(saveList, insuranceMasterId);
				} else {
					isSaved = true;
				}

				if (updateList.size() > 0) {
					isUpdated = insuranceMasterDao.updateInsuranceTypeKNRLOH(updateList);
				} else {
					isUpdated = true;
				}
				isSuccess = isUpdated && isSaved;
				if (isSuccess) {
					objInsuranceMasterBean.setlInsuranceTypeKNRLOHBean(insuranceMasterDao.getInsuranceTypeKNRLOH(insuranceMasterId));
				}
			} else if (objInsuranceMasterBean.getInsuranceTypeCode().equalsIgnoreCase(CommonUtil.INS_TYPE_HM_CODE)) {
				if (objInsuranceMasterBean.getInsuranceTypeHMBean().getInsuranceTypeId() == NumberUtils.LONG_ZERO) {
					isSuccess = insuranceMasterDao.saveInsuranceTypeHM(objInsuranceMasterBean.getInsuranceTypeHMBean(), insuranceMasterId);
				} else {
					isSuccess = insuranceMasterDao.updateInsuranceTypeHM(objInsuranceMasterBean.getInsuranceTypeHMBean());
				}
				if (isSuccess) {
					objInsuranceMasterBean.setInsuranceTypeHMBean(insuranceMasterDao.getInsuranceTypeHM(insuranceMasterId));
				}
			} else if (objInsuranceMasterBean.getInsuranceTypeCode().equalsIgnoreCase(CommonUtil.INS_TYPE_PI_CODE)) {
				if (objInsuranceMasterBean.getInsuranceTypePIBean().getInsuranceTypeId() == NumberUtils.LONG_ZERO) {
					isSuccess = insuranceMasterDao.saveInsuranceTypePI(objInsuranceMasterBean.getInsuranceTypePIBean(), insuranceMasterId);
				} else {
					isSuccess = insuranceMasterDao.updateInsuranceTypePI(objInsuranceMasterBean.getInsuranceTypePIBean());
				}
				if (isSuccess) {
					objInsuranceMasterBean.setInsuranceTypePIBean(insuranceMasterDao.getInsuranceTypePI(insuranceMasterId));
				}
			} else if (objInsuranceMasterBean.getInsuranceTypeCode().equalsIgnoreCase(CommonUtil.INS_TYPE_CL_CODE)) {
				if (objInsuranceMasterBean.getInsuranceTypeCLBean().getInsuranceTypeId() == NumberUtils.LONG_ZERO) {
					isSuccess = insuranceMasterDao.saveInsuranceTypeCL(objInsuranceMasterBean.getInsuranceTypeCLBean(), insuranceMasterId);
				} else {
					isSuccess = insuranceMasterDao.updateInsuranceTypeCL(objInsuranceMasterBean.getInsuranceTypeCLBean());
				}
				if (isSuccess) {
					objInsuranceMasterBean.setInsuranceTypeCLBean(insuranceMasterDao.getInsuranceTypeCL(insuranceMasterId));
				}
			} else if (objInsuranceMasterBean.getInsuranceTypeCode().equalsIgnoreCase(CommonUtil.INS_TYPE_LOH_CODE)) {
				if (objInsuranceMasterBean.getInsuranceTypeLOHBean().getInsuranceTypeId() == NumberUtils.LONG_ZERO) {
					isSuccess = insuranceMasterDao.saveInsuranceTypeLOH(objInsuranceMasterBean.getInsuranceTypeLOHBean(), insuranceMasterId);
				} else {
					isSuccess = insuranceMasterDao.updateInsuranceTypeLOH(objInsuranceMasterBean.getInsuranceTypeLOHBean());
				}
				if (isSuccess) {
					objInsuranceMasterBean.setInsuranceTypeLOHBean(insuranceMasterDao.getInsuranceTypeLOH(insuranceMasterId));
				}
			} else if (objInsuranceMasterBean.getInsuranceTypeCode().equalsIgnoreCase(CommonUtil.INS_TYPE_CLASSOT_CODE)) {
				if (objInsuranceMasterBean.getInsuranceTypeClassOTBean().getInsuranceTypeId() == NumberUtils.LONG_ZERO) {
					isSuccess = insuranceMasterDao.saveInsuranceTypeClassOT(objInsuranceMasterBean.getInsuranceTypeClassOTBean(), insuranceMasterId);
				} else {
					isSuccess = insuranceMasterDao.updateInsuranceTypeClassOT(objInsuranceMasterBean.getInsuranceTypeClassOTBean());
				}
				if (isSuccess) {
					objInsuranceMasterBean.setInsuranceTypeClassOTBean(insuranceMasterDao.getInsuranceTypeClassOT(insuranceMasterId));
				}
			} else if (objInsuranceMasterBean.getInsuranceTypeCode().equalsIgnoreCase(CommonUtil.INS_TYPE_CLASSTWO_CODE)) {
				if (objInsuranceMasterBean.getInsuranceTypeClassTWOBean().getInsuranceTypeId() == NumberUtils.LONG_ZERO) {
					isSuccess = insuranceMasterDao.saveInsuranceTypeClassTWO(objInsuranceMasterBean.getInsuranceTypeClassTWOBean(), insuranceMasterId);
				} else {
					isSuccess = insuranceMasterDao.updateInsuranceTypeClassTWO(objInsuranceMasterBean.getInsuranceTypeClassTWOBean());
				}
				if (isSuccess) {
					objInsuranceMasterBean.setInsuranceTypeClassTWOBean(insuranceMasterDao.getInsuranceTypeClassTWO(insuranceMasterId));
				}
			} else if (objInsuranceMasterBean.getInsuranceTypeCode().equalsIgnoreCase(CommonUtil.INS_TYPE_CLASST_CODE)) {
				if (objInsuranceMasterBean.getInsuranceTypeClassTBean().getInsuranceTypeId() == NumberUtils.LONG_ZERO) {
					isSuccess = insuranceMasterDao.saveInsuranceTypeClassT(objInsuranceMasterBean.getInsuranceTypeClassTBean(), insuranceMasterId);
				} else {
					isSuccess = insuranceMasterDao.updateInsuranceTypeClassT(objInsuranceMasterBean.getInsuranceTypeClassTBean());
				}
				if (isSuccess) {
					objInsuranceMasterBean.setInsuranceTypeClassTBean(insuranceMasterDao.getInsuranceTypeClassT(insuranceMasterId));
				}
			}

			if (isSuccess) {
				objInsuranceMasterBean.setInsuranceMasterId(insuranceMasterId);
				insuranceMasterResultBean.setInsuranceMasterBean(objInsuranceMasterBean);
				insuranceMasterResultBean.setSuccess(isSuccess);
			}
		}
		return insuranceMasterResultBean;
	}

	@Override
	public Long saveInsuranceMasterOt(InsuranceMasterOtBean objInsuranceMasterOtBean) {
		Long insuranceMasterId = NumberUtils.LONG_ZERO;
		if (objInsuranceMasterOtBean.getInsuranceMasterId() > NumberUtils.LONG_ZERO) {
			int isUpdated = insuranceMasterDao.updateInsuranceMasterOt(objInsuranceMasterOtBean);
			if (isUpdated > 0) {
				insuranceMasterId = objInsuranceMasterOtBean.getInsuranceMasterId();
			}
		} else {
			insuranceMasterId = insuranceMasterDao.saveInsuranceMasterOt(objInsuranceMasterOtBean);
		}
		return insuranceMasterId;
	}

	@Override
	@Transactional
	public boolean deleteInsuranceMaster(Long insuranceMasterId) {
		insuranceMasterDao.deleteInsuranceTypes(insuranceMasterId);
		insuranceMasterDao.deleteInsuranceMaster(insuranceMasterId);
		return true;
	}

	@Override
	public boolean deleteInsuranceMasterOt(Long insuranceMasterId) {
		return insuranceMasterDao.deleteInsuranceMasterOt(insuranceMasterId);
	}

	@Override
	public List<SpcaReportBean> getVesselList() {
		return insuranceMasterDao.getVesselList();
	}

	@Override
	public List<SelectivityBean> getVesselListMinimal() {
		return insuranceMasterDao.getVesselListMinimal();
	}

	@Override
	public List<BrokerBean> getBrokerList() {
		return insuranceMasterDao.getBrokerList();
	}

	@Override
	public List<ClubBean> getClubList() {
		return insuranceMasterDao.getClubList();
	}

	@Override
	public List<InsurerBean> getInsurerList() {
		return insuranceMasterDao.getInsurerList();
	}

	@Override
	public List<SelectivityBean> getFinancialYearList() {
		return insuranceMasterDao.getFinancialYearList();
	}

	@Override
	public InsuranceMasterResultBean getInsuranceTypesList(InsuranceMasterReportBean reportBean) {
		return insuranceMasterDao.getInsuranceTypesList(reportBean);
	}

	@Override
	public boolean addInsurerOrBroker(String code, String type) {
		return insuranceMasterDao.addInsurerOrBroker(code, type);
	}

	@Override
	public void excelExport(InsuranceMasterResultBean insuranceMasterResultBean, String path) throws Exception {
		HSSFWorkbook workbook = new HSSFWorkbook();
		
		
		String Formcode = "F0302";
		String Exporttype=".xls";
		String ExportName="insuranceMasterReport";

		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 350);
		font.setFontName("Arial");
		font.setColor(HSSFColor.GREEN.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 17);
		my_style.setFont(font);

		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		style.setAlignment(style.ALIGN_CENTER);
		style.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
		style.setFillPattern(style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 300);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight((short) 25);
		font1.setFontHeightInPoints((short) 10);
		style.setFont(font1);
		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		Font innerFont = workbook.createFont();
		innerFont.setFontHeight((short) 200);
		innerFont.setFontName("Arial");
		innerFont.setColor(HSSFColor.BLACK.index);
		innerFont.setFontHeightInPoints((short) 10);
		my_style2.setFont(innerFont);

		HSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style3.setAlignment(my_style3.ALIGN_CENTER);
		my_style3.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
		my_style3.setFillPattern(my_style3.SOLID_FOREGROUND);
		Font font3 = workbook.createFont();
		font3.setFontHeight((short) 350);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.RED.index);
		font3.setFontHeightInPoints((short) 12);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		my_style3.setFont(font3);
		// Create a blank sheet

		// set header
		if (insuranceMasterResultBean.getHmTypeList() != null && insuranceMasterResultBean.getHmTypeList().size() > 0) {
			HSSFSheet HMExcelSheet = workbook.createSheet("H&M Insurance");
			setExcelHeaderForHM(HMExcelSheet, style);

			setExcelRowsForHM(HMExcelSheet, insuranceMasterResultBean, my_style2, my_style3);

			setExcelMainHeader(HMExcelSheet, my_style, "H&M Insurance", 13);

			for (int i = 0; i < 20; i++) {
				HMExcelSheet.autoSizeColumn(i);
			}
		}
		if (insuranceMasterResultBean.getPiTypeList() != null && insuranceMasterResultBean.getPiTypeList().size() > 0) {
			HSSFSheet PIExcelSheet = workbook.createSheet("P&I Insurance");
			setExcelHeaderForPI(PIExcelSheet, style);

			setExcelRowsForPI(PIExcelSheet, insuranceMasterResultBean, my_style2, my_style3);

			setExcelMainHeader(PIExcelSheet, my_style, "P&I Insurance", 15);

			for (int i = 0; i < 20; i++) {
				PIExcelSheet.autoSizeColumn(i);
			}
		}
		if (insuranceMasterResultBean.getAwrTypeList() != null && insuranceMasterResultBean.getAwrTypeList().size() > 0) {
			HSSFSheet AWRExcelSheet = workbook.createSheet("AWR Insurance");
			setExcelHeaderForAWR(AWRExcelSheet, style);

			setExcelRowsForAWR(AWRExcelSheet, insuranceMasterResultBean, my_style2, my_style3);

			setExcelMainHeader(AWRExcelSheet, my_style, "AWRInsurance", 7);

			for (int i = 0; i < 7; i++) {
				AWRExcelSheet.autoSizeColumn(i);
			}
		}
		if (insuranceMasterResultBean.getKnrlohTypeList() != null && insuranceMasterResultBean.getKnrlohTypeList().size() > 0) {
			HSSFSheet KNRExcelSheet = workbook.createSheet("KNR+LOH Insurance");
			setExcelHeaderForKNRLOH(KNRExcelSheet, style);

			setExcelRowsForKNR(KNRExcelSheet, insuranceMasterResultBean, my_style2, my_style3);

			setExcelMainHeader(KNRExcelSheet, my_style, "KNR+LOH Insurance", 9);

			for (int i = 0; i < 20; i++) {
				KNRExcelSheet.autoSizeColumn(i);
			}
		}
		if (insuranceMasterResultBean.getClTypeList() != null && insuranceMasterResultBean.getClTypeList().size() > 0) {
			HSSFSheet KNRExcelSheet = workbook.createSheet("CL Insurance");
			setExcelHeaderForCL(KNRExcelSheet, style);

			setExcelRowsForCL(KNRExcelSheet, insuranceMasterResultBean, my_style2, my_style3);

			setExcelMainHeader(KNRExcelSheet, my_style, "CL Insurance", 18);

			for (int i = 0; i < 20; i++) {
				KNRExcelSheet.autoSizeColumn(i);
			}
		}
		if (insuranceMasterResultBean.getInsuranceTypeLOHBean() != null && insuranceMasterResultBean.getInsuranceTypeLOHBean().size() > 0) {
			HSSFSheet lohExcelSheet = workbook.createSheet("Loss Of Hire Insurance");
			setExcelHeaderForLoh(lohExcelSheet, style);

			setExcelRowsForLoh(lohExcelSheet, insuranceMasterResultBean, my_style2, my_style3);

			setExcelMainHeader(lohExcelSheet, my_style, "Loss Of Hire Insurance", 5);

			for (int i = 0; i < 20; i++) {
				lohExcelSheet.autoSizeColumn(i);
			}
		}
		if (insuranceMasterResultBean.getInsuranceTypeClassOTBean() != null && insuranceMasterResultBean.getInsuranceTypeClassOTBean().size() > 0) {
			HSSFSheet cotExcelSheet = workbook.createSheet("Class I&II Insurance");
			setExcelHeaderForCot(cotExcelSheet, style);

			setExcelRowsForCot(cotExcelSheet, insuranceMasterResultBean, my_style2, my_style3);

			setExcelMainHeader(cotExcelSheet, my_style, "Class I&II Insurance", 3);

			for (int i = 0; i < 20; i++) {
				cotExcelSheet.autoSizeColumn(i);
			}
		}
		if (insuranceMasterResultBean.getInsuranceTypeClassTBean() != null && insuranceMasterResultBean.getInsuranceTypeClassTBean().size() > 0) {
			HSSFSheet ctExcelSheet = workbook.createSheet("Class III Insurance");
			setExcelHeaderForCT(ctExcelSheet, style);

			setExcelRowsForCt(ctExcelSheet, insuranceMasterResultBean, my_style2, my_style3);

			setExcelMainHeader(ctExcelSheet, my_style, "Class III Insurance", 3);

			for (int i = 0; i < 20; i++) {
				ctExcelSheet.autoSizeColumn(i);
			}
		}
		System.out.println("No of Sheets" + workbook.getNumberOfSheets());
		if (workbook.getNumberOfSheets() == 0) {
			HSSFSheet excelSheet = workbook.createSheet("Insurance");
			setExcelMainHeader(excelSheet, my_style3, "No Record Found", 20);
		}
		writeExcel(workbook, path);
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);

		try {
			auditLogDao.auditLogForInsertList("","F0302","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style, String title, int columnCount) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				2, // last row (0-based)
				0, // first column (0-based)
				columnCount // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(title);
		cell.setCellStyle(my_style);
	}

	public void setExcelFodder(HSSFSheet excelSheet, HSSFCellStyle my_style, int lastRowNo) {

		Row row = excelSheet.createRow((short) lastRowNo);

		excelSheet.addMergedRegion(new CellRangeAddress(lastRowNo, // first row
				// (0-based)
				lastRowNo + 1, // last row (0-based)
				0, // first column (0-based)
				7 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("***  ***");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeaderForPI(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Vessel Name");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Broker");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Club");

			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("From Date");

			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("To Date");

			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("GRT");

			headerCell = headerRow.createCell((short) 6);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Rate");

			headerCell = headerRow.createCell((short) 7);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("XS Loss");

			headerCell = headerRow.createCell((short) 8);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Adjustment");

			headerCell = headerRow.createCell((short) 9);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("PniPremium");

			headerCell = headerRow.createCell((short) 10);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("TotalFdndPniPremium");

			headerCell = headerRow.createCell((short) 11);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("CollisionClaims");

			headerCell = headerRow.createCell((short) 12);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("FixednfloatingObjects");

			headerCell = headerRow.createCell((short) 13);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("CargoClaims");

			headerCell = headerRow.createCell((short) 14);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("CrewClaims");

			headerCell = headerRow.createCell((short) 15);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("AllOtherClaims");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderForHM(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Vessel Name");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Broker");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Insurer");

			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("From Date");

			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("To Date");

			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Value");

			headerCell = headerRow.createCell((short) 6);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Increased Value");

			headerCell = headerRow.createCell((short) 7);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Rate War Risk");

			headerCell = headerRow.createCell((short) 8);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Premium Value");

			headerCell = headerRow.createCell((short) 9);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Premium Increased Value");

			headerCell = headerRow.createCell((short) 10);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Premium War Risk");

			headerCell = headerRow.createCell((short) 11);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Deductibles");

			headerCell = headerRow.createCell((short) 12);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("MDAD");

			headerCell = headerRow.createCell((short) 13);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Total");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderForAWR(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Vessel Name");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Broker");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Insurer");

			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("From Date");

			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("To Date");

			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("count");

			headerCell = headerRow.createCell((short) 6);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("PortRotation");

			headerCell = headerRow.createCell((short) 7);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("premium");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderForKNRLOH(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Vessel Name");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Broker");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Insurer");

			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("From Date");

			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("To Date");

			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("count");

			headerCell = headerRow.createCell((short) 6);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("PortRotation");

			headerCell = headerRow.createCell((short) 7);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("KNRPremium");

			headerCell = headerRow.createCell((short) 8);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("LOHPremium");

			headerCell = headerRow.createCell((short) 9);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("TotalPremium");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderForCL(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Vessel Name");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Broker");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Club");

			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("From Date");

			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("To Date");

			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("NoOfDays");

			headerCell = headerRow.createCell((short) 6);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("MinNoOfDays");

			headerCell = headerRow.createCell((short) 7);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("RatePNI");

			headerCell = headerRow.createCell((short) 8);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("PremiumPNI");

			headerCell = headerRow.createCell((short) 9);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("RateDTHHNM");

			headerCell = headerRow.createCell((short) 10);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("PremiumDTHHNM");

			headerCell = headerRow.createCell((short) 11);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ValueFDND");

			headerCell = headerRow.createCell((short) 12);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("PremiumFDND");

			headerCell = headerRow.createCell((short) 13);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ValueBunker");

			headerCell = headerRow.createCell((short) 14);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("RateBunker");

			headerCell = headerRow.createCell((short) 15);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("PremiumBunker");

			headerCell = headerRow.createCell((short) 16);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("TotalPremium");

			headerCell = headerRow.createCell((short) 17);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("PerDayPremium");

			headerCell = headerRow.createCell((short) 18);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("GRT");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderForLoh(HSSFSheet excelSheet, HSSFCellStyle mystyle) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(mystyle);
			headerCell.setCellValue("Vessel Name");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(mystyle);
			headerCell.setCellValue("NoOfDays");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(mystyle);
			headerCell.setCellValue("Amount");

			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(mystyle);
			headerCell.setCellValue("Rate");

			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(mystyle);
			headerCell.setCellValue("Sum");

			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(mystyle);
			headerCell.setCellValue("Premium");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderForCot(HSSFSheet excelSheet, HSSFCellStyle mystyle) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(mystyle);
			headerCell.setCellValue("Vessel Name");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(mystyle);
			headerCell.setCellValue("Amount");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(mystyle);
			headerCell.setCellValue("Rate");

			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(mystyle);
			headerCell.setCellValue("Premium");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderForCT(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Vessel Name");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Amount");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Rate");

			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Premium");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(HSSFWorkbook myWorkBook, String path) {
		String filePath = path + "/insuranceMasterReport.xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + filePath);
		try {
			fileOut = new FileOutputStream(filePath);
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

	public void setExcelRowsForHM(HSSFSheet excelSheet, InsuranceMasterResultBean insuranceMasterResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int rowCount = 4;
		try {

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			List<InsuranceTypeHMBean> insuranceTypeHMList = insuranceMasterResultBean.getHmTypeList();
			for (InsuranceTypeHMBean objDtlList : insuranceTypeHMList) {

				Row row1 = excelSheet.createRow((short) rowCount);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getVesselName());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getBrokerName());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getInsurerName());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getFromDate());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getToDate());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getValue());

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getIncreasedValue());

				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getRateWarRisk());

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPremiumValue());

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPremiumIncreasedValue());

				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPremiumWarRisk());

				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getDeductibles());

				cell1 = row1.createCell((short) 12);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getMDAD());

				cell1 = row1.createCell((short) 13);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getTotal());

				rowCount++;
			}
			// setExcelFodder(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsForPI(HSSFSheet excelSheet, InsuranceMasterResultBean insuranceMasterResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int rowCount = 4;
		try {

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			List<InsuranceTypePIBean> insuranceTypePIList = insuranceMasterResultBean.getPiTypeList();
			for (InsuranceTypePIBean objDtlList : insuranceTypePIList) {

				Row row1 = excelSheet.createRow((short) rowCount);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getVesselName());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getBrokerName());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getClubName());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getFromDate());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getToDate());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getGrt());

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getRate());

				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getXsLoss());

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getAdjustment());

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPniPremium());

				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getTotalFdndPniPremium());

				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getCollisionClaims());

				cell1 = row1.createCell((short) 12);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getFixednfloatingObjects());

				cell1 = row1.createCell((short) 13);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getCargoClaims());

				cell1 = row1.createCell((short) 14);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getCrewClaims());

				cell1 = row1.createCell((short) 15);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getAllOtherClaims());

				rowCount++;
			}
			// setExcelFodder(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsForAWR(HSSFSheet excelSheet, InsuranceMasterResultBean insuranceMasterResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int rowCount = 4;
		try {

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			List<InsuranceTypeAWRBean> insuranceTypeAWRList = insuranceMasterResultBean.getAwrTypeList();
			for (InsuranceTypeAWRBean objDtlList : insuranceTypeAWRList) {

				Row row1 = excelSheet.createRow((short) rowCount);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getVesselName());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getBrokerName());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getInsurerName());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getFromDate());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getToDate());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getCount());

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPortRotation());

				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPremium());

				rowCount++;
			}
			// setExcelFodder(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsForKNR(HSSFSheet excelSheet, InsuranceMasterResultBean insuranceMasterResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int rowCount = 4;
		try {

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			List<InsuranceTypeKNRLOHBean> insuranceTypeKNRLOHList = insuranceMasterResultBean.getKnrlohTypeList();
			for (InsuranceTypeKNRLOHBean objDtlList : insuranceTypeKNRLOHList) {

				Row row1 = excelSheet.createRow((short) rowCount);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getVesselName());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getBrokerName());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getInsurerName());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getFromDate());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getToDate());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getCount());

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPortRotation());

				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getKnrPremium());

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getLohPremium());

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getTotalPremium());

				rowCount++;
			}
			// setExcelFodder(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsForCL(HSSFSheet excelSheet, InsuranceMasterResultBean insuranceMasterResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int rowCount = 4;
		try {

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			List<InsuranceTypeCLBean> insuranceTypeCLList = insuranceMasterResultBean.getClTypeList();
			for (InsuranceTypeCLBean objDtlList : insuranceTypeCLList) {

				Row row1 = excelSheet.createRow((short) rowCount);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getVesselName());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getBrokerName());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getClubName());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getFromDate());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getToDate());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getNoOfDays());

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getMinNoOfDays());

				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getRatePNI());

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPremiumPNI());

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getRateDTHHNM());

				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPremiumDTHHNM());

				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getValueFDND());

				cell1 = row1.createCell((short) 12);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPremiumFDND());

				cell1 = row1.createCell((short) 13);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getValueBunker());

				cell1 = row1.createCell((short) 14);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getRateBunker());

				cell1 = row1.createCell((short) 15);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPremiumBunker());

				cell1 = row1.createCell((short) 16);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getTotalPremium());

				cell1 = row1.createCell((short) 17);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPerDayPremium());

				cell1 = row1.createCell((short) 18);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getGrt());

				rowCount++;
			}
			// setExcelFodder(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsForLoh(HSSFSheet excelSheet, InsuranceMasterResultBean insuranceMasterResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int rowCount = 4;
		try {

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			List<InsuranceTypeLOHBean> insuranceTypeCLList = insuranceMasterResultBean.getInsuranceTypeLOHBean();
			for (InsuranceTypeLOHBean objDtlList : insuranceTypeCLList) {

				Row row1 = excelSheet.createRow((short) rowCount);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getVesselName());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getNoOfDays());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getDailyAmount());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getRate());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getSum());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPremium());

				rowCount++;
			}
			// setExcelFodder(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsForCot(HSSFSheet excelSheet, InsuranceMasterResultBean insuranceMasterResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int rowCount = 4;
		try {

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			List<InsuranceTypeClassOTBean> insuranceTypeCLList = insuranceMasterResultBean.getInsuranceTypeClassOTBean();
			for (InsuranceTypeClassOTBean objDtlList : insuranceTypeCLList) {

				Row row1 = excelSheet.createRow((short) rowCount);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getVesselName());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getDailyAmount().doubleValue());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getRate().doubleValue());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPremium().doubleValue());

				rowCount++;
			}
			// setExcelFodder(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsForCt(HSSFSheet excelSheet, InsuranceMasterResultBean insuranceMasterResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int rowCount = 4;
		try {

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			List<InsuranceTypeClassTBean> insuranceTypeCLList = insuranceMasterResultBean.getInsuranceTypeClassTBean();
			for (InsuranceTypeClassTBean objDtlList : insuranceTypeCLList) {

				Row row1 = excelSheet.createRow((short) rowCount);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getVesselName());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getDailyAmount());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getRate());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getPremium());

				rowCount++;
			}
			// setExcelFodder(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<SelectivityBean> getClaimVesselList() {
		return insuranceMasterDao.getClaimVesselList();
	}

	public static Object getKeyFromValue(Map hm, Object value) {
		for (Object o : hm.keySet()) {
			if (hm.get(o).equals(value)) {
				return o;
			}
		}
		return "";
	}

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}

	private String fileWrite(MultipartFile file, String filePathStr, String fileExt, String type) {
		String fileName = "";
		FileOutputStream out = null;
		try {
			String contentType = file.getContentType();
			fileName = file.getOriginalFilename();
			int fileSize = (int) file.getSize();
			byte[] fileData = file.getBytes();

			String dateTime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(Calendar.getInstance().getTime());

			String filePath = ConfigurationProps.slotMessageFilesPath;
			fileName = filePath + "/" + type + "_Premium_" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "/" + type + "_Premium_" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;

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
	public String uploadFile(MultipartFile file) {
		String alertMsg = "", quantityAlert = "";
		List<InsuranceTypeHMBean> list = new ArrayList<InsuranceTypeHMBean>();
		try {
			HashMap<String, String> vesselMap = new HashMap<String, String>();
			HashMap<String, String> brokerMap = new HashMap<String, String>();
			HashMap<String, String> insurerMap = new HashMap<String, String>();
			HashMap<String, String> clubMap = new HashMap<String, String>();
			vesselMap = insuranceMasterDao.gevesselList();
			brokerMap = insuranceMasterDao.getBrokerMap();
			insurerMap = insuranceMasterDao.getInsurerMap();
			clubMap = insuranceMasterDao.getClubMap();
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;

			String fileName = file.getOriginalFilename();
			Sheet sheet = null;
			StringBuffer sb = new StringBuffer();

			System.out.println(fileName);
			String filePath = "HM_Premium_" + file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			System.out.println(fileName);
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}

			for (int rowCount = 1; rowCount <= sheet.getLastRowNum(); rowCount++) {
				InsuranceTypeHMBean bean = new InsuranceTypeHMBean();
				Row row = sheet.getRow(rowCount);

				if (row == null) {
					alertMsg = rowCount + " ROW contains Null data . Excel file cannot be uploaded.";
					return alertMsg;
				} else if ((row.getCell((short) 0) == null || row.getCell((short) 0).getCellType() == 3)
						&& (row.getCell((short) 1) == null || row.getCell((short) 1).getCellType() == 3)
						&& (row.getCell((short) 5) == null || row.getCell((short) 5).getCellType() == 3)
						&& (row.getCell((short) 6) == null || row.getCell((short) 6).getCellType() == 3)) {

					alertMsg = rowCount + " ROW contains Null data . Excel file cannot be uploaded.";
					return alertMsg;

				} else {
					Cell vessel = row.getCell(0);

					if (vessel == null) {
						alertMsg = "vessel is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (vessel.getCellType() == 1) {
						String vesselName = checkNullValue(vessel.getStringCellValue()).trim().toUpperCase();
						if (checkNullValue(vesselMap.get(vesselName)).isEmpty()) {
							alertMsg = rowCount + " Row " + vesselName + " vessel Not Present in system . Excel file cannot be uploaded.";
							return alertMsg;
						} else {
							bean.setVesselCode(checkNullValue(vesselMap.get(vesselName)));
							/*
							 * bean.setVesselCode(getKeyFromValue(vesselMap,
							 * vesselName).toString()); String
							 * vesselCode=insuranceMasterDao.getVesselName(
							 * vesselName.toUpperCase().trim());
							 * bean.setVesselCode(vesselCode);
							 */
							bean.setVesselName(vesselName);
						}

					} else {
						alertMsg = "vessel Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell vesseltype = row.getCell(1);

					if (vesseltype == null) {
						alertMsg = "Vessel Type is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (vesseltype.getCellType() == 1) {
						String vesselty = checkNullValue(vesseltype.getStringCellValue()).trim();
						if ("S".equalsIgnoreCase(vesselty) || "C".equalsIgnoreCase(vesselty)) {
							bean.setVesselType(vesselty);
						} else {
							alertMsg = rowCount + " Row vessel type should be either " + " S " + "or" + " C " + " . Excel file cannot be uploaded.";
							return alertMsg;
						}
					} else {
						alertMsg = "Vessel Type Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell year = row.getCell(2);

					if (year == null) {
						alertMsg = "Year is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (year.getCellType() == 1) {
						String yearg = checkNullValue(year.getStringCellValue()).trim();
						bean.setYear(Double.parseDouble(yearg));
					} else if (year.getCellType() == 0) {
						bean.setYear(Double.parseDouble(String.valueOf(year.getNumericCellValue())));
					} else {
						alertMsg = "Year Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell fromDate = row.getCell(3);

					if (fromDate == null) {
						alertMsg = "From Date is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (DateUtil.isCellDateFormatted(fromDate)) {
						String frmDt = "";
						DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
						Date date = formatter.parse(fromDate.getDateCellValue().toString());
						System.out.println(date);

						Calendar cal = Calendar.getInstance();
						cal.setTime(date);
						frmDt = cal.get(Calendar.DATE) + "/" + (cal.get(Calendar.MONTH) + 1) + "/" + cal.get(Calendar.YEAR);
						bean.setFromDate(frmDt);
						System.out.println(frmDt);
					} else {
						alertMsg = "From Date Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell toDate = row.getCell(4);
					if (toDate == null) {
						alertMsg = "To Date is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (DateUtil.isCellDateFormatted(toDate)) {
						String toDt = "";
						DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
						Date date = formatter.parse(toDate.getDateCellValue().toString());
						System.out.println(date);

						Calendar cal = Calendar.getInstance();
						cal.setTime(date);
						toDt = cal.get(Calendar.DATE) + "/" + (cal.get(Calendar.MONTH) + 1) + "/" + cal.get(Calendar.YEAR);
						bean.setToDate(toDt);
						System.out.println(toDt);
					} else {
						alertMsg = "To Date Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell broker = row.getCell(5);

					if (broker == null) {
						alertMsg = "broker is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (broker.getCellType() == 1) {
						String brok = checkNullValue(broker.getStringCellValue()).trim().toUpperCase();
						if (checkNullValue(brokerMap.get(brok)).isEmpty()) {
							alertMsg = rowCount + " Row Broker Not Present in system . Excel file cannot be uploaded.";
							return alertMsg;
						} else {
							/*
							 * String bk=insuranceMasterDao.getBrokerName(
							 * brok); String temp[] = bk.split("-");
							 * bean.setBrokerCode(temp[0]);
							 */
							bean.setBrokerCode(checkNullValue(brokerMap.get(brok)));
						}

						/*
						 * String bk=insuranceMasterDao.getBrokerName( brok);
						 * String temp[] = bk.split("-");
						 * bean.setBrokerCode(temp[0]);
						 */
					} else if (broker.getCellType() == 0) {
						alertMsg = "broker Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "broker Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell insurer = row.getCell(6);

					if (insurer == null) {
						alertMsg = "insurer is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (insurer.getCellType() == 1) {
						String insu = checkNullValue(insurer.getStringCellValue()).trim().toUpperCase();
						if (checkNullValue(insurerMap.get(insu)).isEmpty()) {
							alertMsg = rowCount + " Row insurer Not Present in system . Excel file cannot be uploaded.";
							return alertMsg;
						} else {
							/*
							 * insurerMap
							 * 
							 * String in=insuranceMasterDao.getInsurerName(
							 * insu); String temp[] = in.split("-");
							 * bean.setInsurerCode(temp[0]);
							 */
							bean.setInsurerCode(checkNullValue(insurerMap.get(insu)));
						}

					} else if (insurer.getCellType() == 0) {
						alertMsg = "insurer Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "insurer Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell value = row.getCell(7);
					if (value == null) {
						alertMsg = "value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (value.getCellType() == 1) {
						String amountg = checkNullValue(value.getStringCellValue()).trim();
						bean.setValue(Double.parseDouble(amountg));
					} else if (value.getCellType() == 0) {
						bean.setValue(Double.parseDouble(String.valueOf(value.getNumericCellValue())));
					} else {
						alertMsg = "value Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell increseval = row.getCell(8);
					if (increseval == null) {
						alertMsg = "Increase value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (increseval.getCellType() == 1) {
						String amountg = checkNullValue(increseval.getStringCellValue()).trim();
						bean.setIncreasedValue(Double.parseDouble(amountg));
					} else if (increseval.getCellType() == 0) {
						bean.setIncreasedValue(Double.parseDouble(String.valueOf(increseval.getNumericCellValue())));
					} else {
						alertMsg = "Increase value Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell rateforval = row.getCell(9);
					if (rateforval == null) {
						alertMsg = "Rate for value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (rateforval.getCellType() == 1) {
						String amountg = checkNullValue(rateforval.getStringCellValue()).trim();
						bean.setRateValue1(new BigDecimal(amountg));
					} else if (rateforval.getCellType() == 0) {
						if (rateforval.getCellType() == Cell.CELL_TYPE_NUMERIC) {
							if (rateforval.getCellStyle().getDataFormatString().contains("%")) {
								// Detect Percent Values
								System.out.println("Percent value found = " + new BigDecimal(Double.toString(rateforval.getNumericCellValue())));
								bean.setRateValue1(new BigDecimal(Double.toString(rateforval.getNumericCellValue())));
							} else {
								bean.setRateValue1(new BigDecimal(Double.toString(rateforval.getNumericCellValue())));
							}
						}
						// bean.setRateValue(Double.parseDouble(String.valueOf(rateforval.getNumericCellValue())));
					} else {
						alertMsg = "rate for value Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell rateforiv = row.getCell(10);
					if (rateforiv == null) {
						alertMsg = "Rate for IV is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (rateforiv.getCellType() == 1) {
						String amountg = checkNullValue(rateforiv.getStringCellValue()).trim();
						bean.setRateIncreasedValue1(new BigDecimal(amountg));
					} else if (rateforiv.getCellType() == 0) {
						if (rateforiv.getCellType() == Cell.CELL_TYPE_NUMERIC) {
							if (rateforiv.getCellStyle().getDataFormatString().contains("%")) {
								// Detect Percent Values
								System.out.println("Percent value found = " + new BigDecimal(Double.toString(rateforiv.getNumericCellValue())));
								bean.setRateIncreasedValue1(new BigDecimal(Double.toString(rateforiv.getNumericCellValue())));
							} else {
								bean.setRateIncreasedValue1(new BigDecimal(Double.toString(rateforiv.getNumericCellValue())));
							}
						}
						// bean.setRateIncreasedValue(Double.parseDouble(String.valueOf(rateforiv.getNumericCellValue())));
					} else {
						alertMsg = "Rate for IV Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell rateforwarRisk = row.getCell(11);
					if (rateforwarRisk == null) {
						alertMsg = "Rate for War Risk is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (rateforwarRisk.getCellType() == 1) {
						String amountg = checkNullValue(rateforwarRisk.getStringCellValue()).trim();
						bean.setRateWarRisk1(new BigDecimal(amountg));
					} else if (rateforwarRisk.getCellType() == 0) {
						if (rateforwarRisk.getCellType() == Cell.CELL_TYPE_NUMERIC) {
							if (rateforwarRisk.getCellStyle().getDataFormatString().contains("%")) {
								// Detect Percent Values
								System.out.println("Percent value found = " + new BigDecimal(Double.toString(rateforwarRisk.getNumericCellValue())));
								bean.setRateWarRisk1(new BigDecimal(Double.toString(rateforwarRisk.getNumericCellValue())));
							} else {
								bean.setRateWarRisk1(new BigDecimal(Double.toString(rateforwarRisk.getNumericCellValue())));
							}
						}
						// bean.setRateWarRisk(Double.parseDouble(String.valueOf(rateforwarRisk.getNumericCellValue())));
					} else {
						alertMsg = "Rate for War Risk Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell deductables = row.getCell(12);
					if (deductables == null) {
						alertMsg = "Deductables is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (deductables.getCellType() == 1) {
						String amountg = checkNullValue(deductables.getStringCellValue()).trim();
						bean.setDeductibles(Double.parseDouble(amountg));
					} else if (deductables.getCellType() == 0) {
						bean.setDeductibles(Double.parseDouble(String.valueOf(deductables.getNumericCellValue())));
					} else {
						alertMsg = "Deductables Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell mdad = row.getCell(13);
					if (mdad == null) {
						alertMsg = "Mdad is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (mdad.getCellType() == 1) {
						String amountg = checkNullValue(mdad.getStringCellValue()).trim();
						bean.setMDAD(Double.parseDouble(amountg));
					} else if (mdad.getCellType() == 0) {
						bean.setMDAD(Double.parseDouble(String.valueOf(mdad.getNumericCellValue())));
					} else {
						alertMsg = "Mdad Format is Wrong or value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}

					// double premiumValue= ((new
					// BigDecimal(Double.toString(bean.getValue())))*(bean.getRateValue1()));
					BigDecimal premiumValue = bean.getRateValue1().multiply(new BigDecimal(Double.toString(bean.getValue())));
					bean.setPremiumValue1(premiumValue);

					// double premiumIncreasedValue =
					// round(((bean.getIncreasedValue()) *
					// (bean.getRateIncreasedValue())),2);
					BigDecimal premiumIncreasedValue = bean.getRateIncreasedValue1().multiply(new BigDecimal(Double.toString(bean.getIncreasedValue())));
					bean.setPremiumIncreasedValue1(premiumIncreasedValue);

					BigDecimal temppremiumWarRisk = (new BigDecimal(Double.toString(bean.getValue()))).add(new BigDecimal(Double.toString(bean.getIncreasedValue())));
					BigDecimal premiumWarRisk = bean.getRateWarRisk1().multiply(temppremiumWarRisk);
					// double premiumWarRisk = round(((bean.getValue()) +
					// (bean.getIncreasedValue()) * (bean.getRateWarRisk())),2);
					bean.setPremiumWarRisk1(premiumWarRisk);

					BigDecimal temptotal = premiumValue.add(premiumIncreasedValue);
					BigDecimal total = temptotal.add(premiumWarRisk);

					bean.setTotal1(total);

					list.add(bean);
				}

			}
			fileWrite(file, filePath, fileExtn, "HM");
			if (alertMsg == null || "".equals(alertMsg)) {
				quantityAlert = insuranceMasterDao.insertUploadData(list);
				if (quantityAlert.contains("uploaded successfully!")) {
					quantityAlert = quantityAlert;
				} else {
					quantityAlert = alertMsg;
				}
			} else {
				quantityAlert = alertMsg;
			}

		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			quantityAlert = error[0] + "-" + error[1];
		}

		return quantityAlert;
	}

	@Override
	public String uploadPIFile(MultipartFile file) {
		String alertMsg = "", quantityAlert = "";
		List<InsuranceTypePIBean> list = new ArrayList<InsuranceTypePIBean>();
		try {
			HashMap<String, String> vesselMap = new HashMap<String, String>();
			HashMap<String, String> brokerMap = new HashMap<String, String>();
			HashMap<String, String> insurerMap = new HashMap<String, String>();
			HashMap<String, String> clubMap = new HashMap<String, String>();
			vesselMap = insuranceMasterDao.gevesselList();
			brokerMap = insuranceMasterDao.getBrokerMap();
			insurerMap = insuranceMasterDao.getInsurerMap();
			clubMap = insuranceMasterDao.getClubMap();

			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;

			String fileName = file.getOriginalFilename();
			Sheet sheet = null;

			System.out.println(fileName);
			String filePath = "PI_Premium_" + file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			System.out.println(fileName);
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}

			for (int rowCount = 1; rowCount <= sheet.getLastRowNum(); rowCount++) {
				InsuranceTypePIBean bean = new InsuranceTypePIBean();
				Row row = sheet.getRow(rowCount);
				if (row != null) {

					Cell vessel = row.getCell(0);

					if (vessel == null) {
						alertMsg = "vessel is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (vessel.getCellType() == 1) {
						/*
						 * String vesselName =
						 * checkNullValue(vessel.getStringCellValue
						 * ()).trim().toUpperCase(); String
						 * vesselCode=insuranceMasterDao.getVesselName(
						 * vesselName.toUpperCase().trim());
						 * bean.setVesselCode(vesselCode);
						 * bean.setVesselName(vesselName);
						 */

						String vesselName = checkNullValue(vessel.getStringCellValue()).trim().toUpperCase();
						if (checkNullValue(vesselMap.get(vesselName)).isEmpty()) {
							alertMsg = rowCount + " Row " + vesselName + " vessel Not Present in system . Excel file cannot be uploaded.";
							return alertMsg;
						} else {
							bean.setVesselCode(checkNullValue(vesselMap.get(vesselName)));
							bean.setVesselName(vesselName);
						}

					} else {
						alertMsg = "vessel Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell vesseltype = row.getCell(1);

					if (vesseltype == null) {
						alertMsg = "Vessel Type is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (vesseltype.getCellType() == 1) {
						String vesselty = checkNullValue(vesseltype.getStringCellValue()).trim();
						if ("S".equalsIgnoreCase(vesselty) || "C".equalsIgnoreCase(vesselty)) {
							bean.setVesselType(vesselty);
						} else {
							alertMsg = rowCount + " Row vessel type should be either " + " S " + "or" + " C " + " . Excel file cannot be uploaded.";
							return alertMsg;
						}
					} else {
						alertMsg = "Vessel Type Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell year = row.getCell(2);

					if (year == null) {
						alertMsg = "Year is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (year.getCellType() == 1) {
						String yearg = checkNullValue(year.getStringCellValue()).trim();
						bean.setYear(Double.parseDouble(yearg));
					} else if (year.getCellType() == 0) {
						bean.setYear(Double.parseDouble(String.valueOf(year.getNumericCellValue())));
					} else {
						alertMsg = "Year Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell club = row.getCell(3);

					if (club == null) {
						alertMsg = "Club is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (club.getCellType() == 1) {
						/*
						 * String clubget =
						 * checkNullValue(club.getStringCellValue()).trim();
						 * bean.setClubName(clubget);
						 */

						String clubCode = checkNullValue(club.getStringCellValue()).trim();
						if (checkNullValue(clubMap.get(clubCode)).isEmpty()) {
							alertMsg = rowCount + " Row Club Not Present in system . Excel file cannot be uploaded.";
							return alertMsg;
						} else {
							bean.setClubCode(checkNullValue(clubMap.get(clubCode)));
						}
					} else {
						alertMsg = "Club Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell broker = row.getCell(4);

					if (broker == null) {
						alertMsg = "Broker is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (broker.getCellType() == 1) {
						/*
						 * String brokerget =
						 * checkNullValue(broker.getStringCellValue()).trim();
						 * String bk=insuranceMasterDao.getBrokerName(
						 * brokerget); String temp[] = bk.split("-");
						 * bean.setBrokerCode(temp[0]);
						 */
						String brok = checkNullValue(broker.getStringCellValue()).trim().toUpperCase();
						if (checkNullValue(brokerMap.get(brok)).isEmpty()) {
							alertMsg = rowCount + " Row Broker Not Present in system . Excel file cannot be uploaded.";
							return alertMsg;
						} else {
							bean.setBrokerCode(checkNullValue(brokerMap.get(brok)));
						}

					} else {
						alertMsg = "Broker Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell fromDate = row.getCell(5);

					if (fromDate == null) {
						alertMsg = "From Date is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (DateUtil.isCellDateFormatted(fromDate)) {
						String frmDt = "";
						DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
						Date date = formatter.parse(fromDate.getDateCellValue().toString());
						System.out.println(date);

						Calendar cal = Calendar.getInstance();
						cal.setTime(date);
						frmDt = cal.get(Calendar.DATE) + "/" + (cal.get(Calendar.MONTH) + 1) + "/" + cal.get(Calendar.YEAR);
						bean.setFromDate(frmDt);
						System.out.println(frmDt);
					} else {
						alertMsg = "From Date Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell toDate = row.getCell(6);
					if (toDate == null) {
						alertMsg = "To Date is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (DateUtil.isCellDateFormatted(toDate)) {
						String toDt = "";
						DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
						Date date = formatter.parse(toDate.getDateCellValue().toString());
						System.out.println(date);

						Calendar cal = Calendar.getInstance();
						cal.setTime(date);
						toDt = cal.get(Calendar.DATE) + "/" + (cal.get(Calendar.MONTH) + 1) + "/" + cal.get(Calendar.YEAR);
						bean.setToDate(toDt);
						System.out.println(toDt);
					} else {
						alertMsg = "To Date Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell rate = row.getCell(7);

					if (rate == null) {
						alertMsg = "Rate is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (rate.getCellType() == 1) {
						String getRate = checkNullValue(rate.getStringCellValue()).trim();
						bean.setRate(Double.parseDouble(getRate));
					} else if (rate.getCellType() == 0) {
						bean.setRate(Double.parseDouble(String.valueOf(rate.getNumericCellValue())));
					} else {
						alertMsg = "Rate Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell xsLoss = row.getCell(8);

					if (xsLoss == null) {
						alertMsg = "XS Loss is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (xsLoss.getCellType() == 1) {
						String getRate = checkNullValue(xsLoss.getStringCellValue()).trim();
						bean.setXsLoss(Double.parseDouble(getRate));
					} else if (xsLoss.getCellType() == 0) {
						bean.setXsLoss(Double.parseDouble(String.valueOf(xsLoss.getNumericCellValue())));
					} else {
						alertMsg = "XS Loss Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell adjustment = row.getCell(9);

					if (adjustment == null) {
						alertMsg = "Adjustment is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (adjustment.getCellType() == 1) {
						String getAdjustment = checkNullValue(adjustment.getStringCellValue()).trim();
						bean.setAdjustment(Double.parseDouble(getAdjustment));
					} else if (adjustment.getCellType() == 0) {
						bean.setAdjustment(Double.parseDouble(String.valueOf(adjustment.getNumericCellValue())));
					} else {
						alertMsg = "Adjustment Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell FDDPremium = row.getCell(10);

					if (FDDPremium == null) {
						alertMsg = "FD&D Premium is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (FDDPremium.getCellType() == 1) {
						String getFDDPremium = checkNullValue(FDDPremium.getStringCellValue()).trim();
						bean.setFdndPremium(Double.parseDouble(getFDDPremium));
					} else if (FDDPremium.getCellType() == 0) {
						bean.setFdndPremium(Double.parseDouble(String.valueOf(FDDPremium.getNumericCellValue())));
					} else {
						alertMsg = "FD&D Premium Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell CollisionClaims = row.getCell(11);

					if (CollisionClaims == null) {
						alertMsg = "Collision Claims is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (CollisionClaims.getCellType() == 1) {
						String getCollisionClaims = checkNullValue(CollisionClaims.getStringCellValue()).trim();
						bean.setCollisionClaims(Double.parseDouble(getCollisionClaims));
					} else if (CollisionClaims.getCellType() == 0) {
						bean.setCollisionClaims(Double.parseDouble(String.valueOf(CollisionClaims.getNumericCellValue())));
					} else {
						alertMsg = "Collision Claims Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell FFObjects = row.getCell(12);

					if (FFObjects == null) {
						alertMsg = "Fixed & Floating Objects is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (FFObjects.getCellType() == 1) {
						String getFFObjects = checkNullValue(FFObjects.getStringCellValue()).trim();
						bean.setFixednfloatingObjects(Double.parseDouble(getFFObjects));
					} else if (FFObjects.getCellType() == 0) {
						bean.setFixednfloatingObjects(Double.parseDouble(String.valueOf(FFObjects.getNumericCellValue())));
					} else {
						alertMsg = "Fixed & Floating Objects Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell CargoClaims = row.getCell(13);

					if (CargoClaims == null) {
						alertMsg = "Cargo Claims is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (CargoClaims.getCellType() == 1) {
						String getCargoClaims = checkNullValue(CargoClaims.getStringCellValue()).trim();
						bean.setCargoClaims(Double.parseDouble(getCargoClaims));
					} else if (CargoClaims.getCellType() == 0) {
						bean.setCargoClaims(Double.parseDouble(String.valueOf(CargoClaims.getNumericCellValue())));
					} else {
						alertMsg = "Cargo Claims Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell CrewClaims = row.getCell(14);

					if (CrewClaims == null) {
						alertMsg = "Crew Claims is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (CrewClaims.getCellType() == 1) {
						String getCrewClaims = checkNullValue(CrewClaims.getStringCellValue()).trim();
						bean.setCrewClaims(Double.parseDouble(getCrewClaims));
					} else if (CrewClaims.getCellType() == 0) {
						bean.setCrewClaims(Double.parseDouble(String.valueOf(CrewClaims.getNumericCellValue())));
					} else {
						alertMsg = "Crew Claims Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell AllotherClaims = row.getCell(15);

					if (AllotherClaims == null) {
						alertMsg = "All other Claims is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (AllotherClaims.getCellType() == 1) {
						String getAllotherClaims = checkNullValue(AllotherClaims.getStringCellValue()).trim();
						bean.setAllOtherClaims(Double.parseDouble(getAllotherClaims));
					} else if (AllotherClaims.getCellType() == 0) {
						bean.setAllOtherClaims(Double.parseDouble(String.valueOf(AllotherClaims.getNumericCellValue())));
					} else {
						alertMsg = "All other Claims Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					list.add(bean);
				}

			}

			System.out.println("Upload CLass Excel");
			fileWrite(file, filePath, fileExtn, "PI");
			if (alertMsg == null || "".equals(alertMsg)) {
				quantityAlert = insuranceMasterDao.insertPIUploadData(list);
				if (quantityAlert.contains("uploaded successfully!")) {
					quantityAlert = quantityAlert;
				} else {
					quantityAlert = alertMsg;
				}
			} else {
				quantityAlert = alertMsg;
			}

		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			quantityAlert = error[0] + "-" + error[1];
		}

		return quantityAlert;
	}

	@Override
	public String uploadClassFile(MultipartFile file) {
		String alertMsg = "", quantityAlert = "";
		List<InsuranceTypeClassOTBean> list = new ArrayList<InsuranceTypeClassOTBean>();
		try {
			HashMap<String, String> vesselMap = new HashMap<String, String>();
			HashMap<String, String> brokerMap = new HashMap<String, String>();
			HashMap<String, String> insurerMap = new HashMap<String, String>();
			HashMap<String, String> clubMap = new HashMap<String, String>();
			vesselMap = insuranceMasterDao.gevesselList();
			brokerMap = insuranceMasterDao.getBrokerMap();
			insurerMap = insuranceMasterDao.getInsurerMap();
			clubMap = insuranceMasterDao.getClubMap();

			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;

			String fileName = file.getOriginalFilename();
			Sheet sheet = null;

			System.out.println(fileName);
			String filePath = "Class123_Premium_" + file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			System.out.println(fileName);
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}

			for (int rowCount = 1; rowCount <= sheet.getLastRowNum(); rowCount++) {
				InsuranceTypeClassOTBean bean = new InsuranceTypeClassOTBean();
				Row row = sheet.getRow(rowCount);
				if (row != null) {

					Cell vessel = row.getCell(0);

					if (vessel == null) {
						alertMsg = "vessel is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (vessel.getCellType() == 1) {
						String vesselName = checkNullValue(vessel.getStringCellValue()).trim().toUpperCase();
						String vesselCode = insuranceMasterDao.getVesselName(vesselName.toUpperCase().trim());
						bean.setVesselCode(vesselCode);
						bean.setVesselName(vesselName);

						/*
						 * String vesselName =
						 * checkNullValue(vessel.getStringCellValue
						 * ()).trim().toUpperCase(); if
						 * (checkNullValue(vesselMap.get(vesselName)).isEmpty())
						 * { alertMsg = rowCount + " Row "+vesselName+
						 * " vessel Not Present in system . Excel file cannot be uploaded."
						 * ; return alertMsg; } else {
						 * bean.setVesselCode(checkNullValue
						 * (vesselMap.get(vesselName)));
						 * bean.setVesselName(vesselName); }
						 */
					} else {
						alertMsg = "vessel Format is Wrong or empty . Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell vesseltype = row.getCell(1);

					if (vesseltype == null) {
						alertMsg = "Vessel Type is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (vesseltype.getCellType() == 1) {
						String vesselty = checkNullValue(vesseltype.getStringCellValue()).trim();
						if ("S".equalsIgnoreCase(vesselty) || "C".equalsIgnoreCase(vesselty)) {
							bean.setVesselType(vesselty);
						} else {
							alertMsg = rowCount + " Row vessel type should be either " + " S " + "or" + " C " + " . Excel file cannot be uploaded.";
							return alertMsg;
						}
					} else {
						alertMsg = "Vessel Type Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell year = row.getCell(2);

					if (year == null) {
						alertMsg = "Year is empty   . Excel file cannot be uploaded.";
						return alertMsg;
					} else if (year.getCellType() == 1) {
						String yearg = checkNullValue(year.getStringCellValue()).trim();
						bean.setYear(Double.parseDouble(yearg));
					} else if (year.getCellType() == 0) {
						bean.setYear(Double.parseDouble(String.valueOf(year.getNumericCellValue())));
					} else {
						alertMsg = "Year Format is Wrong or empty . Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell classtype = row.getCell(3);

					if (classtype == null) {
						alertMsg = "Class Type is empty  . Excel file cannot be uploaded.";
						return alertMsg;
					} else if (classtype.getCellType() == 1) {
						String classType = checkNullValue(classtype.getStringCellValue()).trim();
						bean.setClassType(classType);
					} else {
						alertMsg = "Class Type Format is Wrong or empty . Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell amount = row.getCell(4);

					if (amount == null) {
						alertMsg = "Running Cost Format is Wrong   . Excel file cannot be uploaded.";
						return alertMsg;
					} else if (amount.getCellType() == 1) {
						String getAmount = checkNullValue(amount.getStringCellValue()).trim();
						bean.setDailyAmount(new BigDecimal(Double.toString(Double.parseDouble(getAmount))));
					} else if (amount.getCellType() == 0) {
						bean.setDailyAmount(new BigDecimal(Double.toString(Double.parseDouble(String.valueOf(amount.getNumericCellValue())))));
					} else {
						alertMsg = "Running Cost Format is Wrong or empty . Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell rate = row.getCell(5);

					if (rate == null) {
						alertMsg = "Rate is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (rate.getCellType() == 1) {
						String getRate = checkNullValue(rate.getStringCellValue()).trim();
						bean.setRate(new BigDecimal(Double.toString(Double.parseDouble(getRate))));
					} else if (rate.getCellType() == 0) {
						if (rate.getCellType() == Cell.CELL_TYPE_NUMERIC) {
							if (rate.getCellStyle().getDataFormatString().contains("%")) {
								// Detect Percent Values
								System.out.println("Percent value found = " + new BigDecimal(Double.toString(rate.getNumericCellValue())));
								bean.setRate(new BigDecimal(Double.toString(rate.getNumericCellValue())));
							} else {
								bean.setRate(new BigDecimal(Double.toString(rate.getNumericCellValue())));
							}
						}
					
					/*else if (rate.getCellType() == 0) {
						bean.setRate(Double.parseDouble(String.valueOf(rate.getNumericCellValue())));*/
					} else {
						alertMsg = "Rate Format is Wrong  or empty . Excel file cannot be uploaded.";
						return alertMsg;
					}

					/*
					 * Cell premium = row.getCell(6);
					 * 
					 * if (premium == null) { alertMsg =
					 * "Premium is empty. Excel file cannot be uploaded.";
					 * return alertMsg; }else if (premium.getCellType() == 1) {
					 * String getPremium =
					 * checkNullValue(premium.getStringCellValue()).trim();
					 * bean.setPremium(Double.parseDouble(getPremium)); }else if
					 * (premium.getCellType() == 0) {
					 * bean.setPremium(Double.parseDouble
					 * (String.valueOf(premium.getNumericCellValue()))); }else {
					 * alertMsg =
					 * "Premium Format is Wrong. Excel file cannot be uploaded."
					 * ; return alertMsg; }
					 */

					 
					BigDecimal premiumValue = bean.getDailyAmount().multiply(bean.getRate());
					bean.setPremium(premiumValue);
					list.add(bean);
				}

			}

			System.out.println("Upload CLass Excel");
			fileWrite(file, filePath, fileExtn, "Class123");
			if (alertMsg == null || "".equals(alertMsg)) {
				quantityAlert = insuranceMasterDao.insertClassUploadData(list);
				if (quantityAlert.contains("uploaded successfully!")) {
					quantityAlert = quantityAlert;
				} else {
					quantityAlert = alertMsg;
				}
			} else {
				quantityAlert = alertMsg;
			}

		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			quantityAlert = error[0] + "-" + error[1];
		}

		return quantityAlert;
	}

	@Override
	public String uploadCharterCLFile(MultipartFile file) {
		String alertMsg = "", quantityAlert = "";
		List<InsuranceTypeCLBean> list = new ArrayList<InsuranceTypeCLBean>();
		try {
			HashMap<String, String> vesselMap = new HashMap<String, String>();
			HashMap<String, String> brokerMap = new HashMap<String, String>();
			HashMap<String, String> insurerMap = new HashMap<String, String>();
			HashMap<String, String> clubMap = new HashMap<String, String>();
			vesselMap = insuranceMasterDao.gevesselList();
			brokerMap = insuranceMasterDao.getBrokerMap();
			insurerMap = insuranceMasterDao.getInsurerMap();
			clubMap = insuranceMasterDao.getClubMap();

			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;

			String fileName = file.getOriginalFilename();
			Sheet sheet = null;

			System.out.println(fileName);
			String filePath = "CharterCL_Premium_" + file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			System.out.println(fileName);
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}

			for (int rowCount = 1; rowCount <= sheet.getLastRowNum(); rowCount++) {
				InsuranceTypeCLBean bean = new InsuranceTypeCLBean();
				Row row = sheet.getRow(rowCount);
				if (row != null) {

					Cell vessel = row.getCell(0);

					if (vessel == null) {
						alertMsg = "vessel is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (vessel.getCellType() == 1) {
						/*
						 * String vesselName =
						 * checkNullValue(vessel.getStringCellValue
						 * ()).trim().toUpperCase(); String
						 * vesselCode=insuranceMasterDao.getVesselName(
						 * vesselName.toUpperCase().trim());
						 * bean.setVesselCode(vesselCode);
						 * bean.setVesselName(vesselName);
						 */
						String vesselName = checkNullValue(vessel.getStringCellValue()).trim().toUpperCase();
						if (checkNullValue(vesselMap.get(vesselName)).isEmpty()) {
							alertMsg = rowCount + " Row " + vesselName + " vessel Not Present in system . Excel file cannot be uploaded.";
							return alertMsg;
						} else {
							bean.setVesselCode(checkNullValue(vesselMap.get(vesselName)));
							bean.setVesselName(vesselName);
						}
					} else {
						alertMsg = "vessel Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell vesseltype = row.getCell(1);

					if (vesseltype == null) {
						alertMsg = "Vessel Type is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (vesseltype.getCellType() == 1) {
						String vesselty = checkNullValue(vesseltype.getStringCellValue()).trim();
						if ("S".equalsIgnoreCase(vesselty) || "C".equalsIgnoreCase(vesselty)) {
							bean.setVesselType(vesselty);
						} else {
							alertMsg = rowCount + " Row vessel type should be either " + " S " + "or" + " C " + " . Excel file cannot be uploaded.";
							return alertMsg;
						}
					} else {
						alertMsg = "Vessel Type Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell year = row.getCell(2);

					if (year == null) {
						alertMsg = "Year is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (year.getCellType() == 1) {
						String yearg = checkNullValue(year.getStringCellValue()).trim();
						bean.setYear(Double.parseDouble(yearg));
					} else if (year.getCellType() == 0) {
						bean.setYear(Double.parseDouble(String.valueOf(year.getNumericCellValue())));
					} else {
						alertMsg = "Year Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell fromDate = row.getCell(3);

					if (fromDate == null) {
						alertMsg = "From Date is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (DateUtil.isCellDateFormatted(fromDate)) {
						String frmDt = "";
						DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
						Date date = formatter.parse(fromDate.getDateCellValue().toString());
						System.out.println(date);

						Calendar cal = Calendar.getInstance();
						cal.setTime(date);
						frmDt = cal.get(Calendar.DATE) + "/" + (cal.get(Calendar.MONTH) + 1) + "/" + cal.get(Calendar.YEAR);
						bean.setFromDate(frmDt);
						System.out.println(frmDt);
					} else {
						alertMsg = "From Date Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell toDate = row.getCell(4);
					if (toDate == null) {
						alertMsg = "To Date is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (DateUtil.isCellDateFormatted(toDate)) {
						String toDt = "";
						DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
						Date date = formatter.parse(toDate.getDateCellValue().toString());
						System.out.println(date);

						Calendar cal = Calendar.getInstance();
						cal.setTime(date);
						toDt = cal.get(Calendar.DATE) + "/" + (cal.get(Calendar.MONTH) + 1) + "/" + cal.get(Calendar.YEAR);
						bean.setToDate(toDt);
						System.out.println(toDt);
					} else {
						alertMsg = "To Date Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell broker = row.getCell(5);

					if (broker == null) {
						alertMsg = "broker is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (broker.getCellType() == 1) {
						/*
						 * String brok =
						 * checkNullValue(broker.getStringCellValue()).trim();
						 * String bk=insuranceMasterDao.getBrokerName( brok);
						 * String temp[] = bk.split("-");
						 * bean.setBrokerCode(temp[0]);
						 */
						String brok = checkNullValue(broker.getStringCellValue()).trim().toUpperCase();
						if (checkNullValue(brokerMap.get(brok)).isEmpty()) {
							alertMsg = rowCount + " Row Broker Not Present in system . Excel file cannot be uploaded.";
							return alertMsg;
						} else {
							bean.setBrokerCode(checkNullValue(brokerMap.get(brok)));
						}
					} else if (broker.getCellType() == 0) {
						alertMsg = "broker Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "broker Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell club = row.getCell(6);

					if (club == null) {
						alertMsg = "club is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (club.getCellType() == 1) {
						/*
						 * String insu =
						 * checkNullValue(club.getStringCellValue()).trim();
						 * String in=insuranceMasterDao.getClubrName( insu);
						 * String temp[] = in.split("-");
						 * bean.setClubCode(temp[0]);
						 */
						String clubCode = checkNullValue(club.getStringCellValue()).trim();
						if (checkNullValue(clubMap.get(clubCode)).isEmpty()) {
							alertMsg = rowCount + " Row Club Not Present in system . Excel file cannot be uploaded.";
							return alertMsg;
						} else {
							bean.setClubCode(checkNullValue(clubMap.get(clubCode)));
						}
					} else if (club.getCellType() == 0) {
						alertMsg = "club Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "club Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell minnoofdays = row.getCell(7);
					if (minnoofdays == null) {
						alertMsg = "min no of days is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (minnoofdays.getCellType() == 1) {
						String amountg = checkNullValue(minnoofdays.getStringCellValue()).trim();
						bean.setMinNoOfDays((int) Double.parseDouble(amountg));
					} else if (minnoofdays.getCellType() == 0) {
						bean.setMinNoOfDays((int) Double.parseDouble(String.valueOf(minnoofdays.getNumericCellValue())));
					} else {
						alertMsg = "min no of days Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell grt = row.getCell(8);
					if (grt == null) {
						alertMsg = "Grt value is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (grt.getCellType() == 1) {
						String amountg = checkNullValue(grt.getStringCellValue()).trim();
						bean.setGrt(Double.parseDouble(amountg));
					} else if (grt.getCellType() == 0) {
						bean.setGrt(Double.parseDouble(String.valueOf(grt.getNumericCellValue())));
					} else {
						alertMsg = "grt value Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell ratePNI = row.getCell(9);
					if (ratePNI == null) {
						alertMsg = "Rate PNI is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (ratePNI.getCellType() == 1) {
						String amountg = checkNullValue(ratePNI.getStringCellValue()).trim();
						bean.setRatePNI(Double.parseDouble(amountg));
					} else if (ratePNI.getCellType() == 0) {
						bean.setRatePNI(Double.parseDouble(String.valueOf(ratePNI.getNumericCellValue())));
					} else {
						alertMsg = "Rate PNI Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell rateDthHNM = row.getCell(10);
					if (rateDthHNM == null) {
						alertMsg = "Rate DTH/H&M is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (rateDthHNM.getCellType() == 1) {
						String amountg = checkNullValue(rateDthHNM.getStringCellValue()).trim();
						bean.setRateDTHHNM(Double.parseDouble(amountg));
					} else if (rateDthHNM.getCellType() == 0) {
						bean.setRateDTHHNM(Double.parseDouble(String.valueOf(rateDthHNM.getNumericCellValue())));
					} else {
						alertMsg = "Rate DTH/H&M Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell valforFDD = row.getCell(11);
					if (valforFDD == null) {
						alertMsg = "Value for FD&D is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (valforFDD.getCellType() == 1) {
						String amountg = checkNullValue(valforFDD.getStringCellValue()).trim();
						bean.setValueFDND(Double.parseDouble(amountg));
					} else if (valforFDD.getCellType() == 0) {
						bean.setValueFDND(Double.parseDouble(String.valueOf(valforFDD.getNumericCellValue())));
					} else {
						alertMsg = "Value for FD&D Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell valbunker = row.getCell(12);
					if (valbunker == null) {
						alertMsg = "value for bunker is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (valbunker.getCellType() == 1) {
						String amountg = checkNullValue(valbunker.getStringCellValue()).trim();
						bean.setValueBunker(Double.parseDouble(amountg));
					} else if (valbunker.getCellType() == 0) {
						bean.setValueBunker(Double.parseDouble(String.valueOf(valbunker.getNumericCellValue())));
					} else {
						alertMsg = "value for bunker Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell rateBunker = row.getCell(13);
					if (rateBunker == null) {
						alertMsg = "Rate for Bunker is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (rateBunker.getCellType() == 1) {
						String amountg = checkNullValue(rateBunker.getStringCellValue()).trim();
						bean.setRateBunker(Double.parseDouble(amountg));
					} else if (rateBunker.getCellType() == 0) {
						bean.setRateBunker(Double.parseDouble(String.valueOf(rateBunker.getNumericCellValue())));
					} else {
						alertMsg = "Rate for Bunker Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					int days = (int) DATEDIFF(bean.getFromDate(), bean.getToDate());

					int noOfDays = days < bean.getMinNoOfDays() ? bean.getMinNoOfDays() : days;

					double premiumPNI = round(((((bean.getGrt() * bean.getRatePNI()) / 365) * noOfDays)), 2);
					double premiumDTHHNM = round(((((bean.getGrt() * bean.getRateDTHHNM()) / 365) * noOfDays)), 2);
					double premiumFDND = round(((bean.getValueFDND() / 365) * noOfDays), 2);
					//double premiumBunker = round(((((bean.getValueBunker() * bean.getRateBunker()) / 365) * noOfDays)), 2);
					double premiumBunker = round(bean.getValueBunker(), 2);

					double totalPremium = premiumBunker + premiumFDND + premiumDTHHNM + premiumPNI;
					double perDayPremium = totalPremium / noOfDays;

					bean.setPremiumPNI(premiumPNI);
					bean.setPremiumDTHHNM(premiumDTHHNM);
					bean.setPremiumFDND(premiumFDND);
					bean.setPremiumBunker(premiumBunker);
					bean.setTotalPremium(totalPremium);
					bean.setPerDayPremium(perDayPremium);

					list.add(bean);
				}

			}

			fileWrite(file, filePath, fileExtn, "CharterCL");
			if (alertMsg == null || "".equals(alertMsg)) {
				quantityAlert = insuranceMasterDao.insertUploadDataCL(list);
				if (quantityAlert.contains("uploaded successfully!")) {
					quantityAlert = quantityAlert;
				} else {
					quantityAlert = alertMsg;
				}
			} else {
				quantityAlert = alertMsg;
			}

		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			quantityAlert = error[0] + "-" + error[1];
		}

		return quantityAlert;
	}
	
	
	
	@Override
	public String uploadExcelForLoh(MultipartFile file) {
		String alertMsg = "", quantityAlert = "";
		List<LohApproval> list = new ArrayList<LohApproval>();
		try {
			HashMap<String, String> vesselMap = new HashMap<String, String>();
			HashMap<String, String> brokerMap = new HashMap<String, String>();
			HashMap<String, String> insurerMap = new HashMap<String, String>();
			HashMap<String, String> clubMap = new HashMap<String, String>();
			vesselMap = insuranceMasterDao.gevesselList();
			brokerMap = insuranceMasterDao.getBrokerMap();
			insurerMap = insuranceMasterDao.getInsurerMap();
			clubMap = insuranceMasterDao.getClubMap();

			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;

			String fileName = file.getOriginalFilename();
			Sheet sheet = null;

			System.out.println(fileName);
			String filePath = "LOH_Premium_" + file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			System.out.println(fileName);
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}

			for (int rowCount = 1; rowCount <= sheet.getLastRowNum(); rowCount++) {
				LohApproval bean = new LohApproval();
				Row row = sheet.getRow(rowCount);
				if (row != null) {

					Cell vessel = row.getCell(0);

					if (vessel == null) {
						alertMsg = "vessel is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (vessel.getCellType() == 1) {
						String vesselName = checkNullValue(vessel.getStringCellValue()).trim().toUpperCase();
						String vesselCode = insuranceMasterDao.getVesselName(vesselName.toUpperCase().trim());
						bean.setVesselCode(vesselCode);
						bean.setVesselName(vesselName);
 
					} else {
						alertMsg = "vessel Format is Wrong or empty . Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell vesseltype = row.getCell(1);

					if (vesseltype == null) {
						alertMsg = "Vessel Type is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (vesseltype.getCellType() == 1) {
						String vesselty = checkNullValue(vesseltype.getStringCellValue()).trim();
						if ("S".equalsIgnoreCase(vesselty) || "C".equalsIgnoreCase(vesselty)) {
							bean.setVesselType(vesselty);
						} else {
							alertMsg = rowCount + " Row vessel type should be either " + " S " + "or" + " C " + " . Excel file cannot be uploaded.";
							return alertMsg;
						}
					} else {
						alertMsg = "Vessel Type Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell year = row.getCell(2);

					if (year == null) {
						alertMsg = "Year is empty   . Excel file cannot be uploaded.";
						return alertMsg;
					} else if (year.getCellType() == 1) {
						String yearg = checkNullValue(year.getStringCellValue()).trim();
						bean.setYear(yearg);
					} else if (year.getCellType() == 0) {
						bean.setYear(String.valueOf(year.getNumericCellValue()));
					} else {
						alertMsg = "Year Format is Wrong or empty . Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell dailyHire = row.getCell(3);

					if (dailyHire == null) {
						alertMsg = "DailyHire is empty  . Excel file cannot be uploaded.";
						return alertMsg;
					} else if (dailyHire.getCellType() == 1) {
						bean.setDailyHire(new BigDecimal(Double.toString(Double.parseDouble(checkNullValue(dailyHire.getStringCellValue()).trim()))));
					}else if (dailyHire.getCellType() == 0) {
						bean.setDailyHire(new BigDecimal(Double.toString(Double.parseDouble(String.valueOf(dailyHire.getNumericCellValue())))));
					} else {
						alertMsg = "DailyHire Format is Wrong or empty . Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell days = row.getCell(4);

					if (days == null) {
						alertMsg = "Days Format is Wrong   . Excel file cannot be uploaded.";
						return alertMsg;
					} else if (days.getCellType() == 1) {
						bean.setDays(new BigDecimal(Double.toString(Double.parseDouble(checkNullValue(days.getStringCellValue()).trim()))));
					} else if (days.getCellType() == 0) {
						bean.setDays(new BigDecimal(Double.toString(Double.parseDouble(String.valueOf(days.getNumericCellValue())))));
					} else {
						alertMsg = "Days Format is Wrong or empty . Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell rate = row.getCell(5);

					if (rate == null) {
						alertMsg = "Rate is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (rate.getCellType() == 1) {
						String getRate = checkNullValue(rate.getStringCellValue()).trim();
						bean.setRatee(new BigDecimal(Double.toString(Double.parseDouble(getRate))));
					} else if (rate.getCellType() == 0) {
						if (rate.getCellType() == Cell.CELL_TYPE_NUMERIC) {
							if (rate.getCellStyle().getDataFormatString().contains("%")) {
								// Detect Percent Values
								System.out.println("Percent value found = " + new BigDecimal(Double.toString(rate.getNumericCellValue())));
								bean.setRatee(new BigDecimal(Double.toString(rate.getNumericCellValue())));
							} else {
								bean.setRatee(new BigDecimal(Double.toString(rate.getNumericCellValue())));
							}
						}
					
					/*else if (rate.getCellType() == 0) {
						bean.setRate(Double.parseDouble(String.valueOf(rate.getNumericCellValue())));*/
					} else {
						alertMsg = "Rate Format is Wrong  or empty . Excel file cannot be uploaded.";
						return alertMsg;
					}

					BigDecimal sum = bean.getDailyHire().multiply(bean.getDays());
					bean.setSumm(sum); 
					BigDecimal premiumValue = sum.multiply(bean.getRatee());
					bean.setPremiumAmt(premiumValue);
					list.add(bean);
				}

			}

			System.out.println("Upload Loh Excel");
			fileWrite(file, filePath, fileExtn, "LOH");
			if (alertMsg == null || "".equals(alertMsg)) {
				quantityAlert = insuranceMasterDao.insertLohUploadData(list);
				if (quantityAlert.contains("uploaded successfully!")) {
					quantityAlert = quantityAlert;
				} else {
					quantityAlert = alertMsg;
				}
			} else {
				quantityAlert = alertMsg;
			}

		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			quantityAlert = error[0] + "-" + error[1];
		}

		return quantityAlert;
	}

	public long DATEDIFF(String date1, String date2) {
		long MILLISECS_PER_DAY = 24 * 60 * 60 * 1000;
		long days = 0l;
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		Date dateIni = null;
		Date dateFin = null;
		try {
			dateIni = format.parse(date1);
			dateFin = format.parse(date2);
			days = (dateFin.getTime() - dateIni.getTime()) / MILLISECS_PER_DAY;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return days;
	}

	public static double round(double value, int places) {
		if (places < 0)
			throw new IllegalArgumentException();

		long factor = (long) Math.pow(10, places);
		value = value * factor;
		long tmp = Math.round(value);
		return (double) tmp / factor;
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
}
