package com.feedertech.commercial.insurance.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

@Repository
public class InsClaimDaoImpl implements InsClaimDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(InsClaimDaoImpl.class);


	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;


	@Override
	public List<InsClaimBean> getInsClaimList(String finYear) {
		List<InsClaimBean> lInsClaimBean = new ArrayList<InsClaimBean>();
		try {
			lInsClaimBean = jdbcTemplate.query(InsClaimQueryUtil.GET_INS_CLAIM_LIST, new BeanPropertyRowMapper<InsClaimBean>(InsClaimBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0348","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lInsClaimBean;
	}

	@Override
	public InsClaimBean getInsClaim(Long insClaimRefId) {
		InsClaimBean insClaimBean = new InsClaimBean();
		try {
			insClaimBean = jdbcTemplate.queryForObject(InsClaimQueryUtil.GET_INS_CLAIM, new Object[] { insClaimRefId },
					new BeanPropertyRowMapper<InsClaimBean>(InsClaimBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return insClaimBean;
	}

	@Override
	public boolean insertInsClaim(InsClaimBean insClaimBean) {
		boolean isSaved = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					
			@SuppressWarnings("deprecation")
			Integer rAffected = jdbcTemplate.queryForInt(
					InsClaimQueryUtil.ADD_INS_CLAIM,
					new Object[] { insClaimBean.getInsClaimRefNo(), insClaimBean.getClubCode(), insClaimBean.getClaimVessel(),
							CommonUtil.stringToSqlDate(insClaimBean.getIncidentDate(), CommonUtil.DISPLAY_DATE_FORMAT1),
							insClaimBean.getClaimsDesc(), insClaimBean.getRemarks(), insClaimBean.getTotalLoss(),
							insClaimBean.getClubReimbursement(), insClaimBean.getSimatechLoss(), insClaimBean.getStatusCode(),
							insClaimBean.getFinYear(), insClaimBean.getTotalEstimation(), insClaimBean.getClaimOutstanding(),
							insClaimBean.getSurveyFees(), userDetails.getUserId() });
			if (rAffected > 0) {
				isSaved = true;
				UserLog userLog = userlogDao.userLogForInsert(insClaimBean,rAffected.toString(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(insClaimBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSaved;
	}

	@SuppressWarnings("deprecation")
	@Override
	public boolean updateInsClaim(InsClaimBean insClaimBean) {
		boolean isSaved = false;
		
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			InsClaimBean oldbean = getInsClaim(insClaimBean.getInsClaimRefId());
			Integer rAffected = jdbcTemplate.queryForInt(
					InsClaimQueryUtil.UPDATE_INS_CLAIM,
					new Object[] { insClaimBean.getClubCode(), insClaimBean.getClaimVessel(),
							CommonUtil.stringToSqlDate(insClaimBean.getIncidentDate(), CommonUtil.DISPLAY_DATE_FORMAT1),
							insClaimBean.getClaimsDesc(), insClaimBean.getRemarks(), insClaimBean.getTotalLoss(),
							insClaimBean.getClubReimbursement(), insClaimBean.getSimatechLoss(), insClaimBean.getStatusCode(),
							insClaimBean.getFinYear(), insClaimBean.getInsClaimRefNo(), insClaimBean.getTotalEstimation(),
							insClaimBean.getClaimOutstanding(), insClaimBean.getSurveyFees(),userDetails.getUserId(), insClaimBean.getInsClaimRefId() });
			if (rAffected > 0) {
				isSaved = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldbean, insClaimBean,rAffected.toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldbean, insClaimBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSaved;
	}

	@Override
	public boolean deleteInsClaim(Long insClaimRefId) {
		boolean isDeleted = false;
	
		try {
			String claim = String.valueOf(insClaimRefId);
			InsClaimBean claimBean ;
			claimBean = getInsClaim(insClaimRefId);
			int rAffected = jdbcTemplate.update(InsClaimQueryUtil.DELETE_INS_CLAIM, new Object[] { insClaimRefId });
			if (rAffected > 0) {
				isDeleted = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(claimBean, claim, userDetails.getUserId());
				auditLogDao.auditLogForDelete(claimBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isDeleted;
	}

	@Override
	public List<SelectivityBean> getStatusCodes() {

		List<SelectivityBean> lStatusCodes = new ArrayList<SelectivityBean>();
		try {
			lStatusCodes = jdbcTemplate.query(InsClaimQueryUtil.GET_STATUS_CODES, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return lStatusCodes;
	}

	@Override
	public InsClaimResultBean getInsListForReport(InsClaimBean claimBean) {
		InsClaimResultBean insClaimResultBean = new InsClaimResultBean();
		List<InsClaimBean> insClaimList = new ArrayList<InsClaimBean>();
		InsClaimBean claimCountBean = new InsClaimBean();
		String insReportQuery = "";
		int countSL = 0;
		int countUN = 0;
		int countARN = 0;
		int countANRH = 0;
		int countTotal = 0;

		try {
			insReportQuery = InsClaimQueryUtil.GET_INS_CLAIM_LIST_FOR_REPORT;
			if (!claimBean.getFromDate().isEmpty() || !claimBean.getToDate().isEmpty()) {
				insReportQuery += " where ";
			}
			if (claimBean.getFromDate() != null && !claimBean.getFromDate().isEmpty()) {
				insReportQuery += " IC.INCIDENT_DATE >=to_date('" + claimBean.getFromDate() + "','DD/MM/YYYY')";
			}
			if (claimBean.getFromDate() != null && !claimBean.getFromDate().isEmpty()) {
				insReportQuery += " and IC.INCIDENT_DATE <=to_date('" + claimBean.getToDate() + "','DD/MM/YYYY')";
			}
			insClaimList = jdbcTemplate.query(insReportQuery, new BeanPropertyRowMapper<InsClaimBean>(InsClaimBean.class));
			for (InsClaimBean inBean : insClaimList) {
				if (inBean.getStatusCode() != null && inBean.getStatusCode().trim().equalsIgnoreCase("SL"))
					countSL++;
				if (inBean.getStatusCode() != null && inBean.getStatusCode().trim().equalsIgnoreCase("UN"))
					countUN++;
				if (inBean.getStatusCode() != null && inBean.getStatusCode().trim().equalsIgnoreCase("ARN"))
					countARN++;
				if (inBean.getStatusCode() != null && inBean.getStatusCode().trim().equalsIgnoreCase("ANRH"))
					countANRH++;
				countTotal++;
			}
			claimCountBean.setCountSL(countSL);
			claimCountBean.setCountUN(countUN);
			claimCountBean.setCountARN(countARN);
			claimCountBean.setCountANRH(countANRH);
			claimCountBean.setTotalCount(countTotal);
			insClaimResultBean.setInsClaimList(insClaimList);
			insClaimResultBean.setInsClaimCount(claimCountBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F0349","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return insClaimResultBean;
	}

	@Override
	public List<InsClaimReportBean> viewClaimReport(InsClaimReportBean objInsClaimReportBean) {
		List<InsClaimReportBean> reportBuilderBeanList = new ArrayList<InsClaimReportBean>();
		HashMap<String, String> headNamesMpWithAs = null;
		try {
			String claimsTableColumnNames = "", orderBy = "", whereCondition = "", joinConditions = "";

			if ((!CommonExcelUtils.checkEmptyString(objInsClaimReportBean.getFinYear()).equals(""))) {
				String finYear = objInsClaimReportBean.getFinYear();
				whereCondition = whereCondition + " ic.FIN_YEAR ='" + finYear + "'";
			}
			if (!CommonExcelUtils.checkEmptyString(objInsClaimReportBean.getClubCode()).equals("")) {
				whereCondition = whereCondition + " and ic.CLUB_CODE ='" + objInsClaimReportBean.getClubCode() + "'";

			}
			
			whereCondition = whereCondition + " order by to_char(INCIDENT_DATE::date,'DD/MM/YYYY') asc ";
			
			headNamesMpWithAs = new HashMap<String, String>();

			headNamesMpWithAs.put("FINANCIAL YEAR", "FIN_YEAR as finYear");
			headNamesMpWithAs.put("CLAIM REF NO", "INS_CLAIM_REF_NO as insClaimRefNo");
			headNamesMpWithAs.put("CLUB", "Icm.Club_Name as clubCode");
			headNamesMpWithAs.put("VESSEL", "CLAIM_VESSEL as claimVessel");
			headNamesMpWithAs.put("TOTAL LOSS", "coalesce(TOTAL_LOSS,0) as totalLoss");
			headNamesMpWithAs.put("CLUB REIMBURSEMENT", "coalesce(CLUB_REIMBURSEMENT,0) as clubReimbursement");
			headNamesMpWithAs.put("MARSALINER LOSS", "coalesce(SIMATECH_LOSS,0) as simatechLoss");
			headNamesMpWithAs.put("TOTAL ESTIMATION", "coalesce(TOTAL_ESTIMATION,0) AS totalEstimation");

			headNamesMpWithAs.put("CLAIM OUTSTANDING", "coalesce(CLAIM_OUTSTANDING,0) as claimOutstanding");
			headNamesMpWithAs.put("SURVEY FEES", "coalesce(SURVEY_FEES,0) as surveyFees");

			headNamesMpWithAs.put("INCIDENT DATE", "TO_CHAR(INCIDENT_DATE,'DD/MM/YYYY') as incidentDate");
			headNamesMpWithAs.put("STATUS", "Ism.Status_Name as statusCode");
			headNamesMpWithAs.put("CLAIMS / DESCRIPTIONS", "CLAIMS_DESC as claimsDesc");
			headNamesMpWithAs.put("REMARKS", "REMARKS as remarks");

			for (ReportHeaderBean objBean : objInsClaimReportBean.getHeaderList()) {
				if (claimsTableColumnNames.equals(""))
					claimsTableColumnNames += headNamesMpWithAs.get(objBean.getTitle().toUpperCase());
				else
					claimsTableColumnNames += "," + headNamesMpWithAs.get(objBean.getTitle().toUpperCase());
			}

			String query = "";
			if (!claimsTableColumnNames.equals("")) {
				query += "Select " + claimsTableColumnNames
						+ " from INSURANCE_CLAIMS ic INNER JOIN Insurance_Status_Master ism ON ism.STATUS_CODE=ic.STATUS_CODE "
						+ " INNER JOIN Insurance_Club_Master icm ON icm.CLUB_CODE = ic.CLUB_CODE ";
			}
			if (!whereCondition.equals("")) {
				query += " where " + whereCondition;
			}
			
			System.out.println( "query : "+ query);

			reportBuilderBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<InsClaimReportBean>(InsClaimReportBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in View Claim Report", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0365","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return reportBuilderBeanList;
	}

	@Override
	public boolean addClaimVessel(String claimVessel) {
		boolean isSuccess = false;
		try {
			int psCount = jdbcTemplate.queryForObject(InsClaimQueryUtil.GET_CLAIM_VESSEL_COUNT, new Object[] { claimVessel }, Integer.class);
			if (psCount == 0) {
				System.out.println("claimVessel::::::::::::::" + claimVessel);
				int ps = jdbcTemplate.update(InsClaimQueryUtil.INSERT_CLAIM_VESSEL, new Object[] { claimVessel });
				if (ps > 0)
					isSuccess = true;
				else
					isSuccess = false;
			} else {
				isSuccess = false;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Add Claim Vessel", e);
		}
		return isSuccess;
	}
}
