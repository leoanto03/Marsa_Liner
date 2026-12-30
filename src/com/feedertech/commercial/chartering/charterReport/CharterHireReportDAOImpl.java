package com.feedertech.commercial.chartering.charterReport;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;
import com.feedertech.salesmktg.reportBuilder.ReportBuilderQueryUtil;

@Repository
public class CharterHireReportDAOImpl implements CharterHireReportDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CharterHireReportDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<CommonUtilityBean> getVesselData(String formCode, String userId) {
		List<CommonUtilityBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReportBuilderQueryUtil.GET_VESSEL_DATA, new Object[] { formCode, userId });

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId(String.valueOf(row.get("id")));
				bean.setText(String.valueOf(row.get("text")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<CommonUtilityBean> getAllVesselData(String formCode, String userId) {
		List<CommonUtilityBean> list = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReportBuilderQueryUtil.GET_ALL_VESSEL_DATA, new Object[] { formCode, userId });

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId(String.valueOf(row.get("id")));
				bean.setText(String.valueOf(row.get("text")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<CommonUtilityBean> getCharterData(String formCode, String userId) {
		List<CommonUtilityBean> list = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReportBuilderQueryUtil.GET_CHARTER_DETAILS);

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId(String.valueOf(row.get("id")));
				bean.setText(String.valueOf(row.get("text")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<CharterHireReportBean> viewReport(CharterHireReportBean objCharterHireReportBean) {/*
																									 * List
																									 * <
																									 * CharterHireReportBean
																									 * >
																									 * reportBuilderBeanList
																									 * =
																									 * new
																									 * ArrayList
																									 * <
																									 * CharterHireReportBean
																									 * >
																									 * (
																									 * )
																									 * ;
																									 * HashMap
																									 * <
																									 * String
																									 * ,
																									 * String
																									 * >
																									 * headNamesMp
																									 * =
																									 * null
																									 * ;
																									 * HashMap
																									 * <
																									 * String
																									 * ,
																									 * String
																									 * >
																									 * headNamesMpWithAs
																									 * =
																									 * null
																									 * ;
																									 * try
																									 * {
																									 * String
																									 * orderby
																									 * =
																									 * ""
																									 * ;
																									 * String
																									 * whereCondition
																									 * =
																									 * ""
																									 * ;
																									 * String
																									 * joinConditions
																									 * =
																									 * ""
																									 * ;
																									 * 
																									 * if
																									 * (
																									 * !
																									 * CommonExcelUtils
																									 * .
																									 * checkEmptyString
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getVesselType
																									 * (
																									 * )
																									 * )
																									 * .
																									 * equals
																									 * (
																									 * ""
																									 * )
																									 * )
																									 * {
																									 * String
																									 * query
																									 * =
																									 * ""
																									 * ;
																									 * if
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getVesselType
																									 * (
																									 * )
																									 * .
																									 * equalsIgnoreCase
																									 * (
																									 * "All"
																									 * )
																									 * )
																									 * {
																									 * query
																									 * =
																									 * "('S','T')"
																									 * ;
																									 * }
																									 * else
																									 * if
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getVesselType
																									 * (
																									 * )
																									 * .
																									 * equalsIgnoreCase
																									 * (
																									 * "Owned"
																									 * )
																									 * )
																									 * {
																									 * query
																									 * =
																									 * "('S')"
																									 * ;
																									 * }
																									 * else
																									 * if
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getVesselType
																									 * (
																									 * )
																									 * .
																									 * equalsIgnoreCase
																									 * (
																									 * "Third Party"
																									 * )
																									 * )
																									 * {
																									 * query
																									 * =
																									 * "('T')"
																									 * ;
																									 * }
																									 * whereCondition
																									 * =
																									 * whereCondition
																									 * +
																									 * "VM.FLAG IN "
																									 * +
																									 * query
																									 * +
																									 * ""
																									 * ;
																									 * }
																									 * 
																									 * if
																									 * (
																									 * (
																									 * !
																									 * CommonExcelUtils
																									 * .
																									 * checkEmptyString
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getVesselCode
																									 * (
																									 * )
																									 * )
																									 * .
																									 * equals
																									 * (
																									 * ""
																									 * )
																									 * ||
																									 * (
																									 * !
																									 * CommonExcelUtils
																									 * .
																									 * checkEmptyString
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getaVesselCode
																									 * (
																									 * )
																									 * )
																									 * .
																									 * equals
																									 * (
																									 * ""
																									 * )
																									 * )
																									 * )
																									 * )
																									 * {
																									 * String
																									 * veselCode
																									 * =
																									 * objCharterHireReportBean
																									 * .
																									 * getVesselCode
																									 * (
																									 * )
																									 * ;
																									 * String
																									 * activeVesselCode
																									 * =
																									 * objCharterHireReportBean
																									 * .
																									 * getaVesselCode
																									 * (
																									 * )
																									 * ;
																									 * whereCondition
																									 * =
																									 * whereCondition
																									 * +
																									 * " and h.VESSEL_CODE IN ('"
																									 * +
																									 * veselCode
																									 * +
																									 * "','"
																									 * +
																									 * activeVesselCode
																									 * +
																									 * "')"
																									 * ;
																									 * }
																									 * 
																									 * if
																									 * (
																									 * !
																									 * CommonExcelUtils
																									 * .
																									 * checkEmptyString
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getChartercode
																									 * (
																									 * )
																									 * )
																									 * .
																									 * equals
																									 * (
																									 * ""
																									 * )
																									 * )
																									 * {
																									 * whereCondition
																									 * =
																									 * whereCondition
																									 * +
																									 * " and h.CHARTERER_CODE ='"
																									 * +
																									 * objCharterHireReportBean
																									 * .
																									 * getChartercode
																									 * (
																									 * )
																									 * +
																									 * "'"
																									 * ;
																									 * 
																									 * }
																									 * 
																									 * if
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getCharterPeriodfromdate
																									 * (
																									 * )
																									 * !=
																									 * null
																									 * &&
																									 * !
																									 * objCharterHireReportBean
																									 * .
																									 * getCharterPeriodfromdate
																									 * (
																									 * )
																									 * .
																									 * isEmpty
																									 * (
																									 * )
																									 * )
																									 * {
																									 * whereCondition
																									 * =
																									 * whereCondition
																									 * +
																									 * "and VACD.FROM_DATE >=to_date('"
																									 * +
																									 * objCharterHireReportBean
																									 * .
																									 * getCharterPeriodfromdate
																									 * (
																									 * )
																									 * +
																									 * "','DD/MM/YYYY') "
																									 * ;
																									 * }
																									 * if
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getCharterperiodtodate
																									 * (
																									 * )
																									 * !=
																									 * null
																									 * &&
																									 * !
																									 * objCharterHireReportBean
																									 * .
																									 * getCharterperiodtodate
																									 * (
																									 * )
																									 * .
																									 * isEmpty
																									 * (
																									 * )
																									 * )
																									 * {
																									 * whereCondition
																									 * =
																									 * whereCondition
																									 * +
																									 * "and VACD.TO_DATE <=to_date('"
																									 * +
																									 * objCharterHireReportBean
																									 * .
																									 * getCharterperiodtodate
																									 * (
																									 * )
																									 * +
																									 * "','DD/MM/YYYY') "
																									 * ;
																									 * }
																									 * 
																									 * HashMap
																									 * <
																									 * String
																									 * ,
																									 * String
																									 * >
																									 * groupHeadNamesMp
																									 * =
																									 * new
																									 * HashMap
																									 * <
																									 * String
																									 * ,
																									 * String
																									 * >
																									 * (
																									 * )
																									 * ;
																									 * groupHeadNamesMp
																									 * .
																									 * put
																									 * (
																									 * "VESSEL"
																									 * ,
																									 * " h.VESSEL_CODE "
																									 * )
																									 * ;
																									 * groupHeadNamesMp
																									 * .
																									 * put
																									 * (
																									 * "CHARTER"
																									 * ,
																									 * "h.CHARTERER_CODE"
																									 * )
																									 * ;
																									 * 
																									 * HashMap
																									 * <
																									 * String
																									 * ,
																									 * String
																									 * >
																									 * groupHeadNamesSelMp
																									 * =
																									 * new
																									 * HashMap
																									 * <
																									 * String
																									 * ,
																									 * String
																									 * >
																									 * (
																									 * )
																									 * ;
																									 * groupHeadNamesSelMp
																									 * .
																									 * put
																									 * (
																									 * "VESSEL"
																									 * ,
																									 * " h.VESSEL_CODE"
																									 * )
																									 * ;
																									 * groupHeadNamesSelMp
																									 * .
																									 * put
																									 * (
																									 * "CHARTER"
																									 * ,
																									 * "h.CHARTERER_CODE"
																									 * )
																									 * ;
																									 * 
																									 * if
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getMethodName
																									 * (
																									 * )
																									 * .
																									 * equalsIgnoreCase
																									 * (
																									 * "charterHireRate"
																									 * )
																									 * )
																									 * {
																									 * 
																									 * headNamesMp
																									 * =
																									 * new
																									 * HashMap
																									 * <
																									 * String
																									 * ,
																									 * String
																									 * >
																									 * (
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "FROM DATE"
																									 * ,
																									 * "from_Date"
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "TO DATE"
																									 * ,
																									 * "to_Date"
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "CHARTER HIRE AMOUNT"
																									 * ,
																									 * "VACD.CHARTER_HIRE_AMOUNT"
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "JV CHARTER HIRE AMOUNT"
																									 * ,
																									 * "VACD.JV_CHARTER_HIRE_AMOUNT"
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "ON HIRE DATE"
																									 * ,
																									 * "on_hire_date"
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "TOTAL CHARGES"
																									 * ,
																									 * ""
																									 * )
																									 * ;
																									 * 
																									 * headNamesMpWithAs
																									 * =
																									 * new
																									 * HashMap
																									 * <
																									 * String
																									 * ,
																									 * String
																									 * >
																									 * (
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "FROM DATE"
																									 * ,
																									 * "to_Char(from_Date,'dd/MM/yyyy') as charterPeriodfromdate"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "TO DATE"
																									 * ,
																									 * "to_char(to_Date,'dd/MM/yyyy') as charterperiodtodate"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "CHARTER HIRE AMOUNT"
																									 * ,
																									 * "SUM(nvl(VACD.CHARTER_HIRE_AMOUNT,0)) as hireCharges"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "JV CHARTER HIRE AMOUNT"
																									 * ,
																									 * "SUM(nvl(VACD.JV_CHARTER_HIRE_AMOUNT,0)) as otherCharges"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "ON HIRE DATE"
																									 * ,
																									 * "to_Char(on_hire_date,'dd/MM/yyyy') as onHiredate"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "TOTAL CHARGES"
																									 * ,
																									 * "SUM((nvl(VACD.charter_hire_amount,0) + nvl(VACD.jv_charter_hire_amount,0) )) as totalCharges"
																									 * )
																									 * ;
																									 * 
																									 * }
																									 * else
																									 * if
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getMethodName
																									 * (
																									 * )
																									 * .
																									 * equalsIgnoreCase
																									 * (
																									 * "charterHireInvoice"
																									 * )
																									 * )
																									 * {
																									 * 
																									 * headNamesMp
																									 * =
																									 * new
																									 * HashMap
																									 * <
																									 * String
																									 * ,
																									 * String
																									 * >
																									 * (
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "FROM DATE"
																									 * ,
																									 * "from_Date"
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "TO DATE"
																									 * ,
																									 * "to_Date"
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "CHARTER HIRE AMOUNT"
																									 * ,
																									 * "VACD.CHARTER_HIRE_AMOUNT"
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "JV CHARTER HIRE AMOUNT"
																									 * ,
																									 * "VACD.JV_CHARTER_HIRE_AMOUNT "
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "ON HIRE DATE"
																									 * ,
																									 * "on_hire_date"
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "TOTAL CHARGES"
																									 * ,
																									 * ""
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "COMMISSION"
																									 * ,
																									 * "ADD_COMM"
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "COMMUNICATION"
																									 * ,
																									 * "COMMUNICATION"
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "LASHIN"
																									 * ,
																									 * "LASHIN"
																									 * )
																									 * ;
																									 * headNamesMp
																									 * .
																									 * put
																									 * (
																									 * "OWNER EXPENSES"
																									 * ,
																									 * "OWNERS_EXPENSES"
																									 * )
																									 * ;
																									 * 
																									 * headNamesMpWithAs
																									 * =
																									 * new
																									 * HashMap
																									 * <
																									 * String
																									 * ,
																									 * String
																									 * >
																									 * (
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "FROM DATE"
																									 * ,
																									 * "to_Char(from_Date,'dd/MM/yyyy') as charterPeriodfromdate"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "TO DATE"
																									 * ,
																									 * "to_char(to_Date,'dd/MM/yyyy') as charterperiodtodate"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "CHARTER HIRE AMOUNT"
																									 * ,
																									 * "SUM(nvl(VACD.CHARTER_HIRE_AMOUNT,0)) as hireCharges"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "JV CHARTER HIRE AMOUNT"
																									 * ,
																									 * "SUM(nvl(VACD.JV_CHARTER_HIRE_AMOUNT,0)) as otherCharges"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "ON HIRE DATE"
																									 * ,
																									 * "to_Char(on_hire_date,'dd/MM/yyyy') as onHiredate"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "TOTAL CHARGES"
																									 * ,
																									 * "(nvl(VACD.charter_hire_amount,0) + nvl(VACD.jv_charter_hire_amount,0) ) as totalCharges"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "COMMISSION"
																									 * ,
																									 * "ADD_COMM"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "COMMUNICATION"
																									 * ,
																									 * "SUM(nvl(COMMUNICATION,0)) as COMMUNICATION"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "LASHIN"
																									 * ,
																									 * "SUM(nvl(LASHIN,0)) as LASHIN"
																									 * )
																									 * ;
																									 * headNamesMpWithAs
																									 * .
																									 * put
																									 * (
																									 * "OWNER EXPENSES"
																									 * ,
																									 * "SUM(nvl(VACD.OWNERS_EXPENSES,0)) as OWNERS_EXPENSES"
																									 * )
																									 * ;
																									 * 
																									 * }
																									 * 
																									 * String
																									 * selectCondition
																									 * =
																									 * ""
																									 * ,
																									 * groupHeaderCondition
																									 * =
																									 * ""
																									 * ,
																									 * groupHeaderSelectCoulmn
																									 * =
																									 * ""
																									 * ,
																									 * selectConditionwithAs
																									 * =
																									 * ""
																									 * ;
																									 * for
																									 * (
																									 * ReportHeaderBean
																									 * reportHdr
																									 * :
																									 * objCharterHireReportBean
																									 * .
																									 * getHeaderList
																									 * (
																									 * )
																									 * )
																									 * {
																									 * if
																									 * (
																									 * headNamesMp
																									 * .
																									 * get
																									 * (
																									 * reportHdr
																									 * .
																									 * getTitle
																									 * (
																									 * )
																									 * .
																									 * toUpperCase
																									 * (
																									 * )
																									 * )
																									 * !=
																									 * null
																									 * )
																									 * {
																									 * if
																									 * (
																									 * selectCondition
																									 * .
																									 * equals
																									 * (
																									 * ""
																									 * )
																									 * )
																									 * {
																									 * selectCondition
																									 * +=
																									 * headNamesMp
																									 * .
																									 * get
																									 * (
																									 * reportHdr
																									 * .
																									 * getTitle
																									 * (
																									 * )
																									 * .
																									 * toUpperCase
																									 * (
																									 * )
																									 * )
																									 * ;
																									 * selectConditionwithAs
																									 * +=
																									 * headNamesMpWithAs
																									 * .
																									 * get
																									 * (
																									 * reportHdr
																									 * .
																									 * getTitle
																									 * (
																									 * )
																									 * .
																									 * toUpperCase
																									 * (
																									 * )
																									 * )
																									 * ;
																									 * }
																									 * else
																									 * {
																									 * if
																									 * (
																									 * !
																									 * headNamesMp
																									 * .
																									 * get
																									 * (
																									 * reportHdr
																									 * .
																									 * getTitle
																									 * (
																									 * )
																									 * .
																									 * toUpperCase
																									 * (
																									 * )
																									 * )
																									 * .
																									 * equals
																									 * (
																									 * ""
																									 * )
																									 * )
																									 * {
																									 * selectCondition
																									 * +=
																									 * ","
																									 * +
																									 * headNamesMp
																									 * .
																									 * get
																									 * (
																									 * reportHdr
																									 * .
																									 * getTitle
																									 * (
																									 * )
																									 * .
																									 * toUpperCase
																									 * (
																									 * )
																									 * )
																									 * ;
																									 * }
																									 * 
																									 * selectConditionwithAs
																									 * +=
																									 * ","
																									 * +
																									 * headNamesMpWithAs
																									 * .
																									 * get
																									 * (
																									 * reportHdr
																									 * .
																									 * getTitle
																									 * (
																									 * )
																									 * .
																									 * toUpperCase
																									 * (
																									 * )
																									 * )
																									 * ;
																									 * }
																									 * 
																									 * }
																									 * }
																									 * 
																									 * for
																									 * (
																									 * ReportHeaderBean
																									 * reportGroupHdr
																									 * :
																									 * objCharterHireReportBean
																									 * .
																									 * getGroupHeaderList
																									 * (
																									 * )
																									 * )
																									 * {
																									 * System
																									 * .
																									 * out
																									 * .
																									 * println
																									 * (
																									 * groupHeadNamesMp
																									 * .
																									 * get
																									 * (
																									 * reportGroupHdr
																									 * .
																									 * getTitle
																									 * (
																									 * )
																									 * .
																									 * toUpperCase
																									 * (
																									 * )
																									 * )
																									 * )
																									 * ;
																									 * if
																									 * (
																									 * groupHeadNamesMp
																									 * .
																									 * get
																									 * (
																									 * reportGroupHdr
																									 * .
																									 * getTitle
																									 * (
																									 * )
																									 * .
																									 * toUpperCase
																									 * (
																									 * )
																									 * )
																									 * !=
																									 * null
																									 * )
																									 * {
																									 * groupHeaderCondition
																									 * =
																									 * groupHeaderCondition
																									 * +
																									 * groupHeadNamesMp
																									 * .
																									 * get
																									 * (
																									 * reportGroupHdr
																									 * .
																									 * getTitle
																									 * (
																									 * )
																									 * .
																									 * toUpperCase
																									 * (
																									 * )
																									 * )
																									 * +
																									 * ","
																									 * ;
																									 * groupHeaderSelectCoulmn
																									 * =
																									 * groupHeaderSelectCoulmn
																									 * +
																									 * groupHeadNamesSelMp
																									 * .
																									 * get
																									 * (
																									 * reportGroupHdr
																									 * .
																									 * getTitle
																									 * (
																									 * )
																									 * .
																									 * toUpperCase
																									 * (
																									 * )
																									 * )
																									 * +
																									 * ","
																									 * ;
																									 * if
																									 * (
																									 * reportGroupHdr
																									 * .
																									 * getTitle
																									 * (
																									 * )
																									 * .
																									 * trim
																									 * (
																									 * )
																									 * .
																									 * equalsIgnoreCase
																									 * (
																									 * "CHARTER"
																									 * )
																									 * )
																									 * {
																									 * joinConditions
																									 * =
																									 * joinConditions
																									 * +
																									 * "INNER JOIN mlo_master mlo ON mlo.mlo_code = h.CHARTERER_CODE"
																									 * ;
																									 * selectConditionwithAs
																									 * =
																									 * selectConditionwithAs
																									 * +
																									 * ", mlo.mlo_name as chartercode"
																									 * ;
																									 * groupHeaderCondition
																									 * =
																									 * groupHeaderCondition
																									 * +
																									 * "mlo.mlo_name ,"
																									 * ;
																									 * if
																									 * (
																									 * orderby
																									 * .
																									 * equals
																									 * (
																									 * ""
																									 * )
																									 * )
																									 * orderby
																									 * +=
																									 * "CHARTERER_CODE"
																									 * ;
																									 * else
																									 * orderby
																									 * +=
																									 * " ,CHARTERER_CODE"
																									 * ;
																									 * }
																									 * if
																									 * (
																									 * reportGroupHdr
																									 * .
																									 * getTitle
																									 * (
																									 * )
																									 * .
																									 * trim
																									 * (
																									 * )
																									 * .
																									 * equalsIgnoreCase
																									 * (
																									 * "VESSEL"
																									 * )
																									 * )
																									 * {
																									 * selectConditionwithAs
																									 * =
																									 * selectConditionwithAs
																									 * +
																									 * ", vessel_name as vesselCode"
																									 * ;
																									 * groupHeaderCondition
																									 * =
																									 * groupHeaderCondition
																									 * +
																									 * "vessel_name ,"
																									 * ;
																									 * if
																									 * (
																									 * orderby
																									 * .
																									 * equals
																									 * (
																									 * ""
																									 * )
																									 * )
																									 * orderby
																									 * +=
																									 * "VESSEL_CODE"
																									 * ;
																									 * else
																									 * orderby
																									 * +=
																									 * " ,VESSEL_CODE"
																									 * ;
																									 * }
																									 * 
																									 * }
																									 * }
																									 * 
																									 * String
																									 * query
																									 * =
																									 * ""
																									 * ;
																									 * if
																									 * (
																									 * !
																									 * selectConditionwithAs
																									 * .
																									 * equals
																									 * (
																									 * ""
																									 * )
																									 * )
																									 * {
																									 * query
																									 * +=
																									 * "Select "
																									 * +
																									 * groupHeaderSelectCoulmn
																									 * +
																									 * selectConditionwithAs
																									 * +
																									 * " from VESSEL_APPROVAL_CHRTRHIRE_HDR h INNER JOIN VESSEL_APPROVAL_CHRTRHIRE_DTL VACD ON h.CHARTER_HIRE_CODE=VACD.CHARTER_HIRE_CODE INNER JOIN VESSEL_MASTER VM ON VM.VESSEL_CODE = h.VESSEL_CODE "
																									 * +
																									 * joinConditions
																									 * ;
																									 * }
																									 * if
																									 * (
																									 * !
																									 * whereCondition
																									 * .
																									 * equals
																									 * (
																									 * ""
																									 * )
																									 * )
																									 * {
																									 * query
																									 * +=
																									 * " where "
																									 * +
																									 * whereCondition
																									 * ;
																									 * }
																									 * if
																									 * (
																									 * !
																									 * groupHeaderCondition
																									 * .
																									 * equals
																									 * (
																									 * ""
																									 * )
																									 * )
																									 * {
																									 * query
																									 * +=
																									 * " group by "
																									 * +
																									 * groupHeaderCondition
																									 * +
																									 * selectCondition
																									 * ;
																									 * }
																									 * 
																									 * query
																									 * +=
																									 * " ORDER BY "
																									 * +
																									 * orderby
																									 * ;
																									 * 
																									 * System
																									 * .
																									 * out
																									 * .
																									 * println
																									 * (
																									 * "Query="
																									 * +
																									 * query
																									 * )
																									 * ;
																									 * 
																									 * if
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getMethodName
																									 * (
																									 * )
																									 * .
																									 * equalsIgnoreCase
																									 * (
																									 * "charterHireRate"
																									 * )
																									 * )
																									 * {
																									 * reportBuilderBeanList
																									 * =
																									 * jdbcTemplate
																									 * .
																									 * query
																									 * (
																									 * query
																									 * ,
																									 * new
																									 * BeanPropertyRowMapper
																									 * <
																									 * CharterHireReportBean
																									 * >
																									 * (
																									 * CharterHireReportBean
																									 * .
																									 * class
																									 * )
																									 * )
																									 * ;
																									 * }
																									 * else
																									 * if
																									 * (
																									 * objCharterHireReportBean
																									 * .
																									 * getMethodName
																									 * (
																									 * )
																									 * .
																									 * equalsIgnoreCase
																									 * (
																									 * "charterHireInvoice"
																									 * )
																									 * )
																									 * {
																									 * double
																									 * commissionAmt
																									 * =
																									 * 0.0
																									 * ;
																									 * List
																									 * <
																									 * Map
																									 * <
																									 * String
																									 * ,
																									 * Object
																									 * >>
																									 * rows
																									 * =
																									 * jdbcTemplate
																									 * .
																									 * queryForList
																									 * (
																									 * query
																									 * )
																									 * ;
																									 * for
																									 * (
																									 * Map
																									 * <
																									 * String
																									 * ,
																									 * Object
																									 * >
																									 * rowstoIterate
																									 * :
																									 * rows
																									 * )
																									 * {
																									 * CharterHireReportBean
																									 * objbean
																									 * =
																									 * new
																									 * CharterHireReportBean
																									 * (
																									 * )
																									 * ;
																									 * 
																									 * objbean
																									 * .
																									 * setVesselCode
																									 * (
																									 * (
																									 * String
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "vesselCode"
																									 * )
																									 * )
																									 * ;
																									 * objbean
																									 * .
																									 * setChartercode
																									 * (
																									 * (
																									 * String
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "chartercode"
																									 * )
																									 * )
																									 * ;
																									 * objbean
																									 * .
																									 * setCharterPeriodfromdate
																									 * (
																									 * (
																									 * String
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "charterPeriodfromdate"
																									 * )
																									 * )
																									 * ;
																									 * objbean
																									 * .
																									 * setCharterperiodtodate
																									 * (
																									 * (
																									 * String
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "charterperiodtodate"
																									 * )
																									 * )
																									 * ;
																									 * objbean
																									 * .
																									 * setOnHiredate
																									 * (
																									 * (
																									 * String
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "onHiredate"
																									 * )
																									 * )
																									 * ;
																									 * 
																									 * objbean
																									 * .
																									 * setHireCharges
																									 * (
																									 * (
																									 * (
																									 * BigDecimal
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "hireCharges"
																									 * )
																									 * )
																									 * .
																									 * doubleValue
																									 * (
																									 * )
																									 * )
																									 * ;
																									 * objbean
																									 * .
																									 * setOtherCharges
																									 * (
																									 * (
																									 * (
																									 * BigDecimal
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "otherCharges"
																									 * )
																									 * )
																									 * .
																									 * doubleValue
																									 * (
																									 * )
																									 * )
																									 * ;
																									 * objbean
																									 * .
																									 * setCommunication
																									 * (
																									 * (
																									 * (
																									 * BigDecimal
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "COMMUNICATION"
																									 * )
																									 * )
																									 * .
																									 * doubleValue
																									 * (
																									 * )
																									 * )
																									 * ;
																									 * objbean
																									 * .
																									 * setLashin
																									 * (
																									 * (
																									 * (
																									 * BigDecimal
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "LASHIN"
																									 * )
																									 * )
																									 * .
																									 * doubleValue
																									 * (
																									 * )
																									 * )
																									 * ;
																									 * 
																									 * if
																									 * (
																									 * String
																									 * .
																									 * valueOf
																									 * (
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "addComm"
																									 * )
																									 * )
																									 * .
																									 * equalsIgnoreCase
																									 * (
																									 * "YES"
																									 * )
																									 * )
																									 * objbean
																									 * .
																									 * setAddComm
																									 * (
																									 * 2.5
																									 * )
																									 * ;
																									 * else
																									 * objbean
																									 * .
																									 * setAddComm
																									 * (
																									 * 0
																									 * )
																									 * ;
																									 * 
																									 * double
																									 * totCharges
																									 * =
																									 * (
																									 * (
																									 * BigDecimal
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "totalCharges"
																									 * )
																									 * )
																									 * .
																									 * doubleValue
																									 * (
																									 * )
																									 * ;
																									 * if
																									 * (
																									 * objbean
																									 * .
																									 * getAddComm
																									 * (
																									 * )
																									 * >
																									 * 0
																									 * )
																									 * {
																									 * commissionAmt
																									 * =
																									 * (
																									 * objbean
																									 * .
																									 * getAddComm
																									 * (
																									 * )
																									 * /
																									 * 100
																									 * )
																									 * *
																									 * totCharges
																									 * ;
																									 * }
																									 * objbean
																									 * .
																									 * setTotalCharges
																									 * (
																									 * totCharges
																									 * )
																									 * ;
																									 * 
																									 * double
																									 * charterExp
																									 * =
																									 * (
																									 * (
																									 * BigDecimal
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "COMMUNICATION"
																									 * )
																									 * )
																									 * .
																									 * doubleValue
																									 * (
																									 * )
																									 * +
																									 * (
																									 * (
																									 * BigDecimal
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "LASHIN"
																									 * )
																									 * )
																									 * .
																									 * doubleValue
																									 * (
																									 * )
																									 * ;
																									 * 
																									 * objbean
																									 * .
																									 * setCharterExpenses
																									 * (
																									 * charterExp
																									 * )
																									 * ;
																									 * 
																									 * double
																									 * ownersExp
																									 * =
																									 * (
																									 * (
																									 * BigDecimal
																									 * )
																									 * rowstoIterate
																									 * .
																									 * get
																									 * (
																									 * "OWNERS_EXPENSES"
																									 * )
																									 * )
																									 * .
																									 * doubleValue
																									 * (
																									 * )
																									 * ;
																									 * 
																									 * objbean
																									 * .
																									 * setOwnersExpenses
																									 * (
																									 * ownersExp
																									 * )
																									 * ;
																									 * 
																									 * double
																									 * netDueAmount
																									 * =
																									 * totCharges
																									 * -
																									 * commissionAmt
																									 * +
																									 * charterExp
																									 * -
																									 * ownersExp
																									 * ;
																									 * objbean
																									 * .
																									 * setNetDueAmount
																									 * (
																									 * netDueAmount
																									 * )
																									 * ;
																									 * 
																									 * reportBuilderBeanList
																									 * .
																									 * add
																									 * (
																									 * objbean
																									 * )
																									 * ;
																									 * }
																									 * 
																									 * }
																									 * 
																									 * }
																									 * catch
																									 * (
																									 * Exception
																									 * e
																									 * )
																									 * {
																									 * System
																									 * .
																									 * out
																									 * .
																									 * println
																									 * (
																									 * e
																									 * )
																									 * ;
																									 * LOGGER
																									 * .
																									 * error
																									 * (
																									 * "Error in "
																									 * ,
																									 * e
																									 * )
																									 * ;
																									 * e
																									 * .
																									 * printStackTrace
																									 * (
																									 * )
																									 * ;
																									 * 
																									 * }
																									 * 
																									 * return
																									 * reportBuilderBeanList
																									 * ;
																									 */
		List<CharterHireReportBean> reportBuilderBeanList = new ArrayList<>();
		HashMap<String, String> headNamesMp = null;
		HashMap<String, String> headNamesMpWithAs = null;
		try {
			String orderby = "";
			String whereCondition = "";
			String joinConditions = "";

			if (!CommonExcelUtils.checkEmptyString(objCharterHireReportBean.getVesselType()).equals("")) {
				String query = "";
				if (objCharterHireReportBean.getVesselType().equalsIgnoreCase("All")) {
					query = "('S','T')";
				} else if (objCharterHireReportBean.getVesselType().equalsIgnoreCase("Owned")) {
					query = "('S')";
				} else if (objCharterHireReportBean.getVesselType().equalsIgnoreCase("Third Party")) {
					query = "('T')";
				}
				whereCondition = whereCondition + "VM.FLAG IN " + query + "";
			}

			if ((!CommonExcelUtils.checkEmptyString(objCharterHireReportBean.getVesselCode()).equals("") || (!CommonExcelUtils.checkEmptyString(
					objCharterHireReportBean.getaVesselCode()).equals("")))) {
				String veselCode = objCharterHireReportBean.getVesselCode();
				String activeVesselCode = objCharterHireReportBean.getaVesselCode();
				whereCondition = whereCondition + " and h.VESSEL_CODE IN ('" + veselCode + "','" + activeVesselCode + "')";
			}

			if (!CommonExcelUtils.checkEmptyString(objCharterHireReportBean.getChartercode()).equals("")) {
				whereCondition = whereCondition + " and h.CHARTERER_CODE ='" + objCharterHireReportBean.getChartercode() + "'";

			}

			if (objCharterHireReportBean.getCharterPeriodfromdate() != null && !objCharterHireReportBean.getCharterPeriodfromdate().isEmpty()) {
				whereCondition = whereCondition + "and VACD.FROM_DATE >=to_date('" + objCharterHireReportBean.getCharterPeriodfromdate()
						+ "','DD/MM/YYYY') ";
			}
			if (objCharterHireReportBean.getCharterperiodtodate() != null && !objCharterHireReportBean.getCharterperiodtodate().isEmpty()) {
				whereCondition = whereCondition + "and VACD.TO_DATE <=to_date('" + objCharterHireReportBean.getCharterperiodtodate()
						+ "','DD/MM/YYYY') ";
			}

			HashMap<String, String> groupHeadNamesMp = new HashMap<>();
			groupHeadNamesMp.put("VESSEL", " h.VESSEL_CODE ");
			groupHeadNamesMp.put("CHARTER", "h.CHARTERER_CODE");

			String selectCondition = "", groupHeaderCondition = "";
			if (objCharterHireReportBean.getMethodName()!=null && !objCharterHireReportBean.getMethodName().isEmpty() && objCharterHireReportBean.getMethodName().equalsIgnoreCase("charterHireRate")) {

				headNamesMp = new HashMap<>();
				headNamesMp.put("FROM DATE", "VACD.from_Date");
				headNamesMp.put("TO DATE", "VACD.to_Date");
				headNamesMp.put("CHARTER HIRE AMOUNT", "VACD.CHARTER_HIRE_AMOUNT");
				headNamesMp.put("JV CHARTER HIRE AMOUNT", "VACD.JV_CHARTER_HIRE_AMOUNT");
				headNamesMp.put("ON HIRE DATE", "on_hire_date");
				headNamesMp.put("TOTAL CHARGES", "");

				headNamesMpWithAs = new HashMap<>();
				headNamesMpWithAs.put("FROM DATE", "to_Char(VACD.from_Date,'dd/MM/yyyy') as charterPeriodfromdate");
				headNamesMpWithAs.put("TO DATE", "to_char(VACD.to_Date,'dd/MM/yyyy') as charterperiodtodate");
				headNamesMpWithAs.put("CHARTER HIRE AMOUNT", "SUM(nvl(VACD.CHARTER_HIRE_AMOUNT,0)) as hireCharges");
				headNamesMpWithAs.put("JV CHARTER HIRE AMOUNT", "SUM(nvl(VACD.JV_CHARTER_HIRE_AMOUNT,0)) as otherCharges");
				headNamesMpWithAs.put("ON HIRE DATE", "to_Char(on_hire_date,'dd/MM/yyyy') as onHiredate");
				headNamesMpWithAs.put("TOTAL CHARGES", "SUM(nvl(VACD.charter_hire_amount,0) + nvl(VACD.jv_charter_hire_amount,0) ) as totalCharges");

				for (ReportHeaderBean objBean : objCharterHireReportBean.getHeaderList()) {
					if (objBean.getTitle().equalsIgnoreCase("From Date") || objBean.getTitle().equalsIgnoreCase("To Date")
							|| objBean.getTitle().equalsIgnoreCase("On Hire Date")) {
						if (selectCondition.equals("") && groupHeaderCondition.equals("")) {
							selectCondition += headNamesMpWithAs.get(objBean.getTitle().toUpperCase());
							groupHeaderCondition += headNamesMp.get(objBean.getTitle().toUpperCase());
						} else {
							selectCondition += "," + headNamesMpWithAs.get(objBean.getTitle().toUpperCase());
							groupHeaderCondition += "," + headNamesMp.get(objBean.getTitle().toUpperCase());
						}
					} else {
						if (selectCondition.equals(""))
							selectCondition += headNamesMpWithAs.get(objBean.getTitle().toUpperCase());
						else
							selectCondition += "," + headNamesMpWithAs.get(objBean.getTitle().toUpperCase());
					}

				}
				System.out.println("selectCondition1");
				System.out.println(selectCondition);
				System.out.println("groupby1");
				System.out.println(groupHeaderCondition);

			} else if (objCharterHireReportBean.getMethodName()!=null && !objCharterHireReportBean.getMethodName().isEmpty() && objCharterHireReportBean.getMethodName().equalsIgnoreCase("charterHireInvoice")) {

				headNamesMp = new HashMap<>();
				headNamesMp.put("FROM DATE", "VACD.from_Date");
				headNamesMp.put("TO DATE", "VACD.to_Date");
				headNamesMp.put("CHARTER HIRE AMOUNT", "VACD.CHARTER_HIRE_AMOUNT");
				headNamesMp.put("JV CHARTER HIRE AMOUNT", "VACD.JV_CHARTER_HIRE_AMOUNT ");
				headNamesMp.put("ON HIRE DATE", "on_hire_date");
				headNamesMp.put("TOTAL CHARGES", "");
				headNamesMp.put("CHARTER EXPENSES", "");
				headNamesMp.put("NET DUE AMOUNT", "");
				headNamesMp.put("COMMISSION", "ADD_COMM");
				headNamesMp.put("COMMUNICATION", "COMMUNICATION");
				headNamesMp.put("LASHING", "LASHIN");
				headNamesMp.put("OWNER EXPENSES", "OWNERS_EXPENSES");

				headNamesMpWithAs = new HashMap<>();
				headNamesMpWithAs.put("FROM DATE", "to_Char(VACD.from_Date,'dd/MM/yyyy') as charterPeriodfromdate");
				headNamesMpWithAs.put("TO DATE", "to_char(VACD.to_Date,'dd/MM/yyyy') as charterperiodtodate");
				headNamesMpWithAs.put("CHARTER HIRE AMOUNT", "SUM(nvl(VACD.CHARTER_HIRE_AMOUNT,0)) as hireCharges");
				headNamesMpWithAs.put("JV CHARTER HIRE AMOUNT", "SUM(nvl(VACD.JV_CHARTER_HIRE_AMOUNT,0)) as otherCharges");
				headNamesMpWithAs.put("ON HIRE DATE", "to_Char(on_hire_date,'dd/MM/yyyy') as onHiredate");
				headNamesMpWithAs.put("TOTAL CHARGES", "SUM(nvl(VACD.charter_hire_amount,0) + nvl(VACD.jv_charter_hire_amount,0) ) as totalCharges");
				headNamesMpWithAs.put("COMMISSION", "ADD_COMM");
				headNamesMpWithAs.put("COMMUNICATION", "SUM(coalesce(COMMUNICATION,0)) as COMMUNICATION");
				headNamesMpWithAs.put("LASHING", "SUM(nvl(LASHIN,0)) as LASHIN");
				headNamesMpWithAs.put("OWNER EXPENSES", "SUM(nvl(VACD.OWNERS_EXPENSES,0)) as OWNERS_EXPENSES");
				headNamesMpWithAs.put("CHARTER EXPENSES", "");
				headNamesMpWithAs.put("NET DUE AMOUNT", "");

				for (ReportHeaderBean objBean : objCharterHireReportBean.getHeaderList()) {
					if (!headNamesMpWithAs.get(objBean.getTitle().toUpperCase()).equals("")) {

						if (objBean.getTitle().equalsIgnoreCase("From Date") || objBean.getTitle().equalsIgnoreCase("To Date")
								|| objBean.getTitle().equalsIgnoreCase("On Hire Date") || objBean.getTitle().equalsIgnoreCase("Commission")) {
							if (selectCondition.equals(""))
								selectCondition += headNamesMpWithAs.get(objBean.getTitle().toUpperCase());
							else
								selectCondition += "," + headNamesMpWithAs.get(objBean.getTitle().toUpperCase());
							if (groupHeaderCondition.equals(""))
								groupHeaderCondition += headNamesMp.get(objBean.getTitle().toUpperCase());
							else
								groupHeaderCondition += "," + headNamesMp.get(objBean.getTitle().toUpperCase());

						} else {
							if (selectCondition.equals(""))
								selectCondition += headNamesMpWithAs.get(objBean.getTitle().toUpperCase());
							else
								selectCondition += "," + headNamesMpWithAs.get(objBean.getTitle().toUpperCase());
						}

					}
				}
				System.out.println("selectCondition1");
				System.out.println(selectCondition);
				System.out.println("groupby1");
				System.out.println(groupHeaderCondition);

			}

			/*
			 * for (ReportHeaderBean reportHdr :
			 * objCharterHireReportBean.getHeaderList()) { if
			 * (headNamesMp.get(reportHdr.getTitle().toUpperCase()) != null) {
			 * if (selectCondition.equals("")) { selectCondition +=
			 * headNamesMp.get(reportHdr.getTitle().toUpperCase());
			 * selectConditionwithAs +=
			 * headNamesMpWithAs.get(reportHdr.getTitle().toUpperCase()); } else
			 * { if
			 * (!headNamesMp.get(reportHdr.getTitle().toUpperCase()).equals(""))
			 * { selectCondition += "," +
			 * headNamesMp.get(reportHdr.getTitle().toUpperCase()); }
			 * 
			 * selectConditionwithAs += "," +
			 * headNamesMpWithAs.get(reportHdr.getTitle().toUpperCase()); }
			 * 
			 * } }
			 */
			for (ReportHeaderBean reportGroupHdr : objCharterHireReportBean.getGroupHeaderList()) {
				System.out.println(groupHeadNamesMp.get(reportGroupHdr.getTitle().toUpperCase()));

				if (reportGroupHdr.getTitle().trim().equalsIgnoreCase("CHARTER")) {
					joinConditions = joinConditions + "INNER JOIN mlo_master mlo ON mlo.mlo_code = h.CHARTERER_CODE";
					if (selectCondition.equals(""))
						selectCondition += groupHeadNamesMp.get(reportGroupHdr.getTitle().toUpperCase()) + ", mlo.mlo_name as chartercode";
					else
						selectCondition += "," + groupHeadNamesMp.get(reportGroupHdr.getTitle().toUpperCase()) + ", mlo.mlo_name as chartercode";

					if (groupHeaderCondition.equals(""))
						groupHeaderCondition += groupHeadNamesMp.get(reportGroupHdr.getTitle().toUpperCase()) + ", mlo.mlo_name ";
					else
						groupHeaderCondition += "," + groupHeadNamesMp.get(reportGroupHdr.getTitle().toUpperCase()) + ", mlo.mlo_name ";

					if (orderby.equals(""))
						orderby += "CHARTERER_CODE";
					else
						orderby += " ,CHARTERER_CODE";
				}
				if (reportGroupHdr.getTitle().trim().equalsIgnoreCase("VESSEL")) {
					if (selectCondition.equals(""))
						selectCondition += groupHeadNamesMp.get(reportGroupHdr.getTitle().toUpperCase()) + ", vessel_name as vesselCode";
					else
						selectCondition += "," + groupHeadNamesMp.get(reportGroupHdr.getTitle().toUpperCase()) + ", vessel_name as vesselCode";

					if (groupHeaderCondition.equals(""))
						groupHeaderCondition += groupHeadNamesMp.get(reportGroupHdr.getTitle().toUpperCase()) + ", vessel_name";
					else
						groupHeaderCondition += "," + groupHeadNamesMp.get(reportGroupHdr.getTitle().toUpperCase()) + ", vessel_name";
					if (orderby.equals(""))
						orderby += "VESSEL_CODE";
					else
						orderby += " ,VESSEL_CODE";
				}

			}

			String query = "";
			if (!selectCondition.equals("")) {
				query += "Select "
						+ selectCondition
						+ " from VESSEL_APPROVAL_CHRTRHIRE_HDR h INNER JOIN VESSEL_APPROVAL_CHRTRHIRE_DTL VACD ON h.CHARTER_HIRE_CODE=VACD.CHARTER_HIRE_CODE INNER JOIN VESSEL_MASTER VM ON VM.VESSEL_CODE = h.VESSEL_CODE "
						+ joinConditions;
			}
			if (!whereCondition.equals("")) {
				query += " where " + whereCondition;
			}
			if (!groupHeaderCondition.equals("")) {
				query += " group by " + groupHeaderCondition;
			}

			query += " ORDER BY " + orderby;

			System.out.println("Query=" + query);

			if (objCharterHireReportBean.getMethodName()!=null && !objCharterHireReportBean.getMethodName().isEmpty() && objCharterHireReportBean.getMethodName().equalsIgnoreCase("charterHireRate")) {
				reportBuilderBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(CharterHireReportBean.class));
			} else if (objCharterHireReportBean.getMethodName()!=null && !objCharterHireReportBean.getMethodName().isEmpty() && objCharterHireReportBean.getMethodName().equalsIgnoreCase("charterHireInvoice")) {
				double commissionAmt = 0.0;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
				for (Map<String, Object> rowstoIterate : rows) {
					CharterHireReportBean objbean = new CharterHireReportBean();

					objbean.setVesselCode((String) rowstoIterate.get("vesselCode"));
					objbean.setChartercode((String) rowstoIterate.get("chartercode"));
					objbean.setCharterPeriodfromdate((String) rowstoIterate.get("charterPeriodfromdate"));
					objbean.setCharterperiodtodate((String) rowstoIterate.get("charterperiodtodate"));
					objbean.setOnHiredate((String) rowstoIterate.get("onHiredate"));

					objbean.setHireCharges(((BigDecimal) rowstoIterate.get("hireCharges")).doubleValue());
					objbean.setOtherCharges(((BigDecimal) rowstoIterate.get("otherCharges")).doubleValue());
					objbean.setCommunication(((BigDecimal) rowstoIterate.get("COMMUNICATION")).doubleValue());
					objbean.setLashin(((BigDecimal) rowstoIterate.get("LASHIN")).doubleValue());

					if (String.valueOf(rowstoIterate.get("ADD_COMM")).equalsIgnoreCase("YES"))
						objbean.setAddComm(2.5);
					else
						objbean.setAddComm(0);

					double totCharges = ((BigDecimal) rowstoIterate.get("totalCharges")).doubleValue();
					if (objbean.getAddComm() > 0) {
						commissionAmt = (objbean.getAddComm() / 100) * totCharges;
					}
					objbean.setTotalCharges(totCharges);

					double charterExp = ((BigDecimal) rowstoIterate.get("COMMUNICATION")).doubleValue()
							+ ((BigDecimal) rowstoIterate.get("LASHIN")).doubleValue();

					objbean.setCharterExpenses(charterExp);

					double ownersExp = ((BigDecimal) rowstoIterate.get("OWNERS_EXPENSES")).doubleValue();

					objbean.setOwnersExpenses(ownersExp);

					double netDueAmount = totCharges - commissionAmt + charterExp - ownersExp;
					objbean.setNetDueAmount(netDueAmount);

					reportBuilderBeanList.add(objbean);
				}

			}

		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return reportBuilderBeanList;
	}
	
	@Override
	public List<CharterHireReportBean> activeVessels(String type) {
		List<CharterHireReportBean> reportBuilderBeanList = new ArrayList<>();
		try {
			if(type.equals("PA")) {
				reportBuilderBeanList = jdbcTemplate.query(CharterHireReportQueryUtil.active_charter_report+" select *,'Paid' status from a where voucher is not null order by drafts ", new BeanPropertyRowMapper<>(CharterHireReportBean.class));				
			}else {
				reportBuilderBeanList = jdbcTemplate.query(CharterHireReportQueryUtil.active_charter_report+" select *,'Pending' status from a where voucher is null order by drafts ", new BeanPropertyRowMapper<>(CharterHireReportBean.class));
			}

		}catch(Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3683","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return reportBuilderBeanList;
	}
	
	@Override
	public List<CharterHireReportBean> redeliveredVessels(String type) {
		List<CharterHireReportBean> reportBuilderBeanList = new ArrayList<>();
		try {
			if(type.equals("PA")) {
				reportBuilderBeanList = jdbcTemplate.query(CharterHireReportQueryUtil.redelivered_charter_report+" select *,'Paid' status from a where voucher is not null order by drafts ", new BeanPropertyRowMapper<>(CharterHireReportBean.class));				
			}else {
				reportBuilderBeanList = jdbcTemplate.query(CharterHireReportQueryUtil.redelivered_charter_report+" select *,'Pending' status from a where voucher is null order by drafts ", new BeanPropertyRowMapper<>(CharterHireReportBean.class));
			}

		}catch(Exception e) {
			e.printStackTrace();
		}
		return reportBuilderBeanList;
	}
	
}
