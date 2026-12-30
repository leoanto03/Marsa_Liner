package com.feedertech.operation.report.coprarReport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

//import org.joda.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.finance.invoice.proformaInvoice.ProformaInvoiceDAOImpl;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateDAOImpl;
import com.feedertech.master.user.UserDetail;

@Repository
public class CoprarReportDAOImpl implements CoprarReportDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CoprarReportController.class);

//	private static final MailUtility MailUtility = null;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	ProformaInvoiceDAOImpl proformaInvoiceDAOImpl;
	
	@Autowired
	ProformaInvoiceGenerateDAOImpl proformaInvoiceGenerateDAOImpl;
	

	@Override
	public List<CoprarReport> getList(int limit, int offset, String formCode, String userId, boolean isAgent, String portList,String companyCode) {
		List<CoprarReport> lRequest = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		lRequest = jdbcTemplate.query(CoprarReportQueryUtil.get_coprar_list,new BeanPropertyRowMapper<>(CoprarReport.class));	
		
		try {
			CoprarReport beanLog = new CoprarReport();
			auditLogDao.auditLogForInsertList(beanLog, "", "", "LIST");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return lRequest;
	}
	

	@Override
	public List<CoprarReport> getCSVList(int limit, int offset, String formCode, String userId, boolean isAgent, String portList,String companyCode) {
		List<CoprarReport> lRequest = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		lRequest = jdbcTemplate.query(CoprarReportQueryUtil.get_coprar_csv_list,new BeanPropertyRowMapper<>(CoprarReport.class));		
		return lRequest;
	}

	
	public String[] getStringSplit(String text) {
		String[] str = text.split(",");
		return str;
	}

	@Override
	public boolean checkVslVoy(String vessel, String voyage) {
		boolean isValid = false;
		try {
			int count = jdbcTemplate.queryForInt(CoprarReportQueryUtil.CHK_VSL_VOY_SER, new Object[] { voyage, vessel });
			if (count > 0)
				isValid = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isValid;
	}

	@Override
	public String fetchvesselcapacity(String pol, String pod, String VoyageId) {
		String vesselCapacity = "", portSequence = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(CoprarReportQueryUtil.GETVESSELCAPACITY,
					new Object[] { VoyageId, pol, pod });
			for (Map row : rows1) {
				vesselCapacity = String.valueOf(row.get("avaialable"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel capacity", e);
		}
		return vesselCapacity;

	}

	@Override
	public List getstack() {
		List stackList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = new ArrayList<>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(!userDetails.isAgent()){
				////not agent
				rows = jdbcTemplate.queryForList(CoprarReportQueryUtil.GET_STACK);
			}else{
				////for agents
				rows = jdbcTemplate.queryForList(CoprarReportQueryUtil.GET_STACK_AGENT+" order by code asc");
			}
			for (Map row : rows) {
				CoprarReport bean = new CoprarReport();
				stackList.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in slot", e);
		}
		return stackList;
	}

	@Override
	public boolean checkVsl(String vessel) {
		boolean isValid = false;
		try {
			int count = jdbcTemplate.queryForInt(CoprarReportQueryUtil.CHK_VSL, new Object[] { vessel });
			if (count > 0)
				isValid = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isValid;
	}

	@Override
	public String getVesselCode(String vessel) {
		String vesselCode = "";
		try {
			vesselCode = (jdbcTemplate.queryForObject(CoprarReportQueryUtil.GET_VSL_CODE, new Object[] { vessel }, String.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselCode;
	}

	@Override
	public boolean checkFileExist(String fileName) {
		boolean isValid = false;
		try {
			int count = jdbcTemplate.queryForInt(CoprarReportQueryUtil.CHK_fileExist, new Object[] { fileName.toUpperCase() });
			if (count > 0)
				isValid = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isValid;
	}

	@Override
	public String InsertUploadData(List<CoprarReport> bean, boolean isOverWriteable, String filename, String filepath) {
		String alertmsg = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
		for (CoprarReport beanNew : bean) {
				Object[] paramDtl = new Object[] { beanNew.getVessel(), beanNew.getVesselCode(), beanNew.getVoyage(), beanNew.getVoyageCode(), beanNew.getVoyageExp(), beanNew.getVoyageCodeExp(), beanNew.getSender(), beanNew.getPort(),
						beanNew.getOperator(), beanNew.getPol(), beanNew.getPod(), beanNew.getBookingID(), beanNew.getNumber(), beanNew.getType(), beanNew.getF_t(), beanNew.getWeight(), beanNew.getPrefix(),
						beanNew.getContainerID(), beanNew.getDg_cl(), beanNew.getUnno(), beanNew.getSec_nd_lab(), beanNew.getT_set(), beanNew.getT_min(), beanNew.getT_max(), beanNew.getCommodity(), beanNew.getOh(),
						beanNew.getOwl(), beanNew.getOwr(), beanNew.getOlf(), beanNew.getOla(), beanNew.getUc_l(), beanNew.getUc_w(), beanNew.getUc_h(), beanNew.getRemark(),
						beanNew.getSpec(), beanNew.getLost_tue(), beanNew.getLength(), beanNew.getIshc(), beanNew.getReefp(), beanNew.getIsdg(), beanNew.getIsoog(), beanNew.getIsunco(),
						beanNew.getFull(), beanNew.getEmpty(), beanNew.getWeight2(), beanNew.getSpecrem(), beanNew.getVgm(), beanNew.getFdest(), beanNew.getOdest1(), beanNew.getOdest2(), beanNew.getOdest3(),userDetails.getUserId(), filename, filepath};
					jdbcTemplate.update(CoprarReportQueryUtil.INSERT_COPRAR_DETAIL, paramDtl);
		}
	} catch (Exception e) {
		e.printStackTrace();
		alertmsg = "Unable to save data from file. Please contact Support team!";
	}
		return alertmsg;
	}
	
	@Override
	public boolean InsertExcelUploadData(CoprarReportCSV bean, String filename, String filepath) {
		boolean status = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
		for (CoprarReportCSV beanNew : bean.getResultBean()) {
				Object[] paramDtl = new Object[] { beanNew.getVessel(), beanNew.getVoyage(), beanNew.getRotationNo(), beanNew.getLineCode(), beanNew.getContainerNo(), beanNew.getCheckDigit(), beanNew.getIsoCode(), beanNew.getDesignation(),
						beanNew.getStowage(), beanNew.getSealNo(), beanNew.getContentCode(), beanNew.getOriginalPort(), beanNew.getLoadPort(), beanNew.getDischargePort(), beanNew.getDesignationPort(), beanNew.getConsigneeName(), beanNew.getWeight(), beanNew.getImcoCode(),
						beanNew.getUnNoofIMCO(), beanNew.getImcoCode2(), beanNew.getUnNoofIMCO2(), beanNew.getImcoCode3(), beanNew.getUnNoofIMCO3(), beanNew.getReeferSetTemp(), beanNew.getUnitOfTemp(), beanNew.getOogIndic(), beanNew.getOogCMSTop(),
						beanNew.getOogCMSRight(), beanNew.getOogCMSLeft(), beanNew.getOogCMSFront(), beanNew.getOogCMSBack(), beanNew.getSourceCode(), beanNew.getVesselCode(), beanNew.getAgentVoyageNo(), beanNew.getOutbountRotation(),
						beanNew.getIptIndicator(), beanNew.getDamageIndicator(), beanNew.getTerminalID(), beanNew.getContainerCategory(), beanNew.getContainerCategoryStatus(), beanNew.getSea_airCargoIndicator(), beanNew.getStackGroupCode(), beanNew.getConsigneeCode(),
						userDetails.getUserId(), filename, filepath };
				jdbcTemplate.update(CoprarReportQueryUtil.INSERT_COPRAR_CSV_DETAIL, paramDtl);
		}
		status = true;
	} catch (Exception e) {
		e.printStackTrace();
		status = false;
	}
		return status;
	}


	@Override
	public List<Map<String, Object>> generateExcel(CoprarReport bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String voyageNo = bean.getVoyageCode();

			String query = CoprarReportQueryUtil.get_coprar_excel_details;
			rows = jdbcTemplate.queryForList(query ,new Object[]{ voyageNo });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in generateExcel", e);
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> generateExcelCSV(CoprarReport bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String voyageNo = bean.getVoyageCode();

			String query = CoprarReportQueryUtil.get_coprar_CSV_excel_details;
			rows = jdbcTemplate.queryForList(query ,new Object[]{ voyageNo });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in generateExcelCSV", e);
		}
		return rows;

	}
	
}