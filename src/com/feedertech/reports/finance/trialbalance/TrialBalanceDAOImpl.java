package com.feedertech.reports.finance.trialbalance;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.reports.finance.generalLedger.GeneralLedgerBean;

@Repository
public class TrialBalanceDAOImpl implements TrialBalanceDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TrialBalanceDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<SelectivityBean> getCompanyList() {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			companyList = jdbcTemplate.query(TrialBalanceQueryUtil.GET_COMPANY_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return companyList;
	}
	
	@Override
	public List<SelectivityBean> getApplicationList() {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			companyList = jdbcTemplate.query(TrialBalanceQueryUtil.GET_APPLICATION_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return companyList;
	}
	
	@Override
	public List<SelectivityBean> getApplicationCompanyList(String application) {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String app=String.valueOf(application);
			String[] companyCodes6 = app.split(",");
			String compCode6 = "";
			if (companyCodes6.length >=1) {
				for (int i = 0; i < companyCodes6.length; i++) {
					if (compCode6 == "") {
						compCode6 = "'" + companyCodes6[i] + "'";
					} else {
						compCode6 += "," + "'" + companyCodes6[i] + "'";
					}
				}
			}
			//int appcomp=Integer.parseInt(app);
			String whereCond = ""; 
			whereCond=" where application_id in ("+compCode6+")";
			companyList = jdbcTemplate.query(TrialBalanceQueryUtil.GET_APPLICATIONCOMPANY_LIST+whereCond,new Object[]{},
					new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return companyList;
	}
	
	@Override
	public List<SelectivityBean> getApplicationCompanyListALL() {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			companyList = jdbcTemplate.query(TrialBalanceQueryUtil.GET_APPLICATIONCOMPANY_LISTALL,new Object[]{},
					new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return companyList;
	}
	
	
	@Override
	public List<SelectivityBean> getAccountHeadList() {
		List<SelectivityBean> accountHeadList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			accountHeadList = jdbcTemplate.query(TrialBalanceQueryUtil.GET_AccountHead_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadList", e);
		}
		return accountHeadList;
	}

	@Override
	public List<SelectivityBean> getSubGroupList() {
		List<SelectivityBean> lSubGroupList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if(userDetails.getUserId().equalsIgnoreCase("E365") || userDetails.getUserId().equalsIgnoreCase("E1226") || userDetails.getUserId().equalsIgnoreCase("E1255")){
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				lSubGroupList = jdbcTemplate.query(TrialBalanceQueryUtil.GET_SUBGRP_LIST_MYRA,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
			else {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				lSubGroupList = jdbcTemplate.query(TrialBalanceQueryUtil.GET_SUBGRP_LIST,
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lSubGroupList;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceSGList(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceSGList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'";
			String sDynamicQuery = TrialBalanceQueryUtil.GET_TB_SG_LEVEL_LIST;
			sDynamicQuery += " from fn_trial_balance_sg(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
					+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";

			if (objTrialBalanceBean.getSubGroupCode() != null && !objTrialBalanceBean.getSubGroupCode().isEmpty()) {
				sDynamicQuery += " where SUB_GROUP_CODE='"+objTrialBalanceBean.getSubGroupCode()+"' " ;
			}

			lTrialBalanceSGList = jdbcTemplate.query(sDynamicQuery, new BeanPropertyRowMapper<>(TrialBalanceBean.class));

			try {
				TrialBalanceBean beanLog = new TrialBalanceBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0021","general_ledger","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceSGList;
	}

	/**
	 * Builds the quoted, comma separated company code list used by every
	 * fn_trial_balance_* call. Falls back to the owner companies when the screen
	 * did not send a selection.
	 */
	private String resolveCompanyCodes(JdbcTemplate jdbcTemplate, TrialBalanceBean objTrialBalanceBean) {
		String compCode = "'";
		if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
			List<String> lCompany = new ArrayList<>();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
			for (Map row : rows) {
				lCompany.add((String) row.get("COMPANY_CODE"));
			}

			for (int i = 0; i < lCompany.size(); i++) {
				if (compCode.equals("'")) {
					compCode += lCompany.get(i);
				} else {
					compCode += "," + lCompany.get(i);
				}
			}

		} else {
			compCode += objTrialBalanceBean.getCompanyCode();
		}
		compCode += "'";
		return compCode;
	}

	/** Opens the "tb" CTE over the USD or AED sub group function. */
	private String buildSGCteQuery(String compCode, TrialBalanceBean objTrialBalanceBean) {
		String sFunction = "AED".equalsIgnoreCase(objTrialBalanceBean.getCurrency()) ? "fn_trial_balance_sg_aed" : "fn_trial_balance_sg";

		return TrialBalanceQueryUtil.TB_TYPE_CTE_PREFIX + sFunction + "(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate()
				+ "','DD-MM-YYYY'),to_date('" + objTrialBalanceBean.getToDate() + "','DD-MM-YYYY')) ) ";
	}


	/** Opens the "ah" CTE over the USD or AED account head function. */
	private String buildAHCteQuery(String compCode, TrialBalanceBean objTrialBalanceBean) {
		String sFunction = "AED".equalsIgnoreCase(objTrialBalanceBean.getCurrency()) ? "fn_trial_balance_ah_aed" : "fn_trial_balance_ah";

		return TrialBalanceQueryUtil.TB_TYPE_AH_CTE_PREFIX + sFunction + "(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate()
				+ "','DD-MM-YYYY'),to_date('" + objTrialBalanceBean.getToDate() + "','DD-MM-YYYY')) ) ";
	}

	/**
	 * Account head figures tagged with their sub group and group head, ordered the
	 * way the detailed statement is printed. The service turns this into the
	 * section / sub group / sub total / section total / grand total rows.
	 */
	@Override
	public List<TrialBalanceBean> getTrialBalanceDetailedList(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceDetailedList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = resolveCompanyCodes(jdbcTemplate, objTrialBalanceBean);

			boolean bWithNil = objTrialBalanceBean.isWithNil();
			boolean bSubGroupFilter = objTrialBalanceBean.getSubGroupCode() != null && !objTrialBalanceBean.getSubGroupCode().isEmpty();

			String sDynamicQuery = buildAHCteQuery(compCode, objTrialBalanceBean);
			sDynamicQuery += TrialBalanceQueryUtil.GET_TB_DETAILED_FROM_CTE;

			if (bWithNil) {
				if (bSubGroupFilter) {
					sDynamicQuery += " where trim(ahm.subgroup_acct_code) = '" + objTrialBalanceBean.getSubGroupCode() + "' ";
				}
				sDynamicQuery += TrialBalanceQueryUtil.GET_TB_DETAILED_NIL_PADDING;
				if (bSubGroupFilter) {
					sDynamicQuery += " and trim(ahm.subgroup_acct_code) = '" + objTrialBalanceBean.getSubGroupCode() + "' ";
				}
			} else {
				sDynamicQuery += " where " + TrialBalanceQueryUtil.GET_TB_AH_NON_NIL_FILTER;
				if (bSubGroupFilter) {
					sDynamicQuery += " and trim(ahm.subgroup_acct_code) = '" + objTrialBalanceBean.getSubGroupCode() + "' ";
				}
			}

			sDynamicQuery += " order by groupHeadId, subGroupCode, acctHeadCode";

			lTrialBalanceDetailedList = jdbcTemplate.query(sDynamicQuery, new BeanPropertyRowMapper<>(TrialBalanceBean.class));

			try {
				TrialBalanceBean beanLog = new TrialBalanceBean();
				auditLogDao.auditLogForInsertList(beanLog, "F0021", "general_ledger", "VIEW");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Trial Balance Detailed List", e);
		}
		return lTrialBalanceDetailedList;
	}

	/**
	 * Sub group figures tagged with their group head, ordered the way the concise
	 * statement is printed. The section, section total and grand total rows are
	 * built by the service on top of this list.
	 */
	@Override
	public List<TrialBalanceBean> getTrialBalanceConciseList(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceConciseList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = resolveCompanyCodes(jdbcTemplate, objTrialBalanceBean);

			boolean bWithNil = objTrialBalanceBean.isWithNil();
			boolean bSubGroupFilter = objTrialBalanceBean.getSubGroupCode() != null && !objTrialBalanceBean.getSubGroupCode().isEmpty();

			String sDynamicQuery = buildSGCteQuery(compCode, objTrialBalanceBean);
			sDynamicQuery += TrialBalanceQueryUtil.GET_TB_CONCISE_FROM_CTE;

			if (bWithNil) {
				if (bSubGroupFilter) {
					sDynamicQuery += " where trim(tb.sub_group_code) = '" + objTrialBalanceBean.getSubGroupCode() + "' ";
				}
				sDynamicQuery += TrialBalanceQueryUtil.GET_TB_CONCISE_NIL_PADDING;
				if (bSubGroupFilter) {
					sDynamicQuery += " and trim(sg.sub_group_acct_code) = '" + objTrialBalanceBean.getSubGroupCode() + "' ";
				}
			} else {
				sDynamicQuery += " where " + TrialBalanceQueryUtil.GET_TB_NON_NIL_FILTER;
				if (bSubGroupFilter) {
					sDynamicQuery += " and trim(tb.sub_group_code) = '" + objTrialBalanceBean.getSubGroupCode() + "' ";
				}
			}

			sDynamicQuery += " order by groupHeadId, subGroupCode";

			lTrialBalanceConciseList = jdbcTemplate.query(sDynamicQuery, new BeanPropertyRowMapper<>(TrialBalanceBean.class));

			try {
				TrialBalanceBean beanLog = new TrialBalanceBean();
				auditLogDao.auditLogForInsertList(beanLog, "F0021", "general_ledger", "VIEW");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Trial Balance Concise List", e);
		}
		return lTrialBalanceConciseList;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceSGListRPSplitup(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceSGList = new ArrayList<>();
		List<TrialBalanceBean> lTrialBalanceEXCLRPSGList = new ArrayList<>();
		List<TrialBalanceBean> lTrialBalanceRPONLYSGList = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String compCode = "'";
		if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
			List<String> lCompany = new ArrayList<>();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
			for (Map row : rows) {
				lCompany.add((String) row.get("COMPANY_CODE"));
			}

			for (int i = 0; i < lCompany.size(); i++) {
				if (compCode == "'") {
					compCode += lCompany.get(i);
				} else {
					compCode += "," + lCompany.get(i);
				}
			}

		} else {
			compCode += objTrialBalanceBean.getCompanyCode();
		}
		compCode += "'";
		String sDynamicQueryExclRP = TrialBalanceQueryUtil.GET_TB_SG_LEVEL_LIST;
		sDynamicQueryExclRP += " ,'N' as relatedParty from fn_trial_balance_sg_excl_rp(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
				+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";

		if (objTrialBalanceBean.getSubGroupCode() != null && !objTrialBalanceBean.getSubGroupCode().isEmpty()) {
			sDynamicQueryExclRP += " where SUB_GROUP_CODE='"+objTrialBalanceBean.getSubGroupCode()+"' " ;
		}

		lTrialBalanceEXCLRPSGList = jdbcTemplate.query(sDynamicQueryExclRP, new BeanPropertyRowMapper<>(TrialBalanceBean.class));

		lTrialBalanceSGList.addAll(lTrialBalanceEXCLRPSGList);
		
		TrialBalanceBean objBean = new TrialBalanceBean();
		objBean.setSubGroupCode("RELATED PARTY");
		lTrialBalanceSGList.add(objBean);

		String sDynamicQueryRPOnly = TrialBalanceQueryUtil.GET_TB_SG_LEVEL_LIST;
		sDynamicQueryRPOnly += " ,'Y' as relatedParty from fn_trial_balance_sg_rp_only(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
				+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";

		if (objTrialBalanceBean.getSubGroupCode() != null && !objTrialBalanceBean.getSubGroupCode().isEmpty()) {
			sDynamicQueryRPOnly += " where SUB_GROUP_CODE='"+objTrialBalanceBean.getSubGroupCode()+"' " ;
		}

		lTrialBalanceRPONLYSGList = jdbcTemplate.query(sDynamicQueryRPOnly, new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		lTrialBalanceSGList.addAll(lTrialBalanceRPONLYSGList);
		
		return lTrialBalanceSGList;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceAHLevel(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'"; 
			
			String sDynamicQuery=TrialBalanceQueryUtil.GET_TB_AH_LEVEL_LIST;
			
			if (objTrialBalanceBean.getFilterCode() != null && !objTrialBalanceBean.getFilterCode().isEmpty()) {
				sDynamicQuery += " from fn_trial_balance_ah_new(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
						+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'),'"+objTrialBalanceBean.getFilterCode()+"')";
					
			}else{
			sDynamicQuery += " from fn_trial_balance_ah(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
					+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";

				//sDynamicQuery += " where substr(acct_head_code,1,4)='"+objTrialBalanceBean.getFilterCode()+"' " ;
			}
			
			lTrialBalanceAHList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceAHList;
	}
	
	
	@Override
	public List<TrialBalanceBean> getTrialBalanceAHLevelAccount(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
		/*	if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'"; */
			
			String whereCond="";
			String whereCond1="";
			 if(!objTrialBalanceBean.getFromDate().equalsIgnoreCase("") && !objTrialBalanceBean.getToDate().equalsIgnoreCase("") && !objTrialBalanceBean.getCompanyCode().equalsIgnoreCase("") && objTrialBalanceBean.getApplicationcompany().equalsIgnoreCase("")){
				 whereCond="WHERE ledger_dt BETWEEN to_date('"+objTrialBalanceBean.getFromDate()+"','dd/mm/yyyy') AND to_date('"+objTrialBalanceBean.getToDate()+"','dd/mm/yyyy') AND company_name IN ('"+objTrialBalanceBean.getCompanyCode()+"')";
				 if(objTrialBalanceBean.getCompanyCode().contains("MARSALINER")){
					 whereCond1="WHERE ledger_dt BETWEEN to_date('"+objTrialBalanceBean.getFromDate()+"','dd/mm/yyyy') AND to_date('"+objTrialBalanceBean.getToDate()+"','dd/mm/yyyy') AND c.short_name IN ('"+objTrialBalanceBean.getCompanyCode()+"')";
					 }else{
						 whereCond1="WHERE ledger_dt BETWEEN to_date('"+objTrialBalanceBean.getFromDate()+"','dd/mm/yyyy') AND to_date('"+objTrialBalanceBean.getToDate()+"','dd/mm/yyyy') AND c.short_name IN ('"+objTrialBalanceBean.getCompanyCode()+"')";

					 }
			 }
			 
			 if(!objTrialBalanceBean.getFromDate().equalsIgnoreCase("") && !objTrialBalanceBean.getToDate().equalsIgnoreCase("") && !objTrialBalanceBean.getCompanyCode().equalsIgnoreCase("") && !objTrialBalanceBean.getApplicationcompany().equalsIgnoreCase("")){
				 whereCond="WHERE ledger_dt BETWEEN to_date('"+objTrialBalanceBean.getFromDate()+"','dd/mm/yyyy') AND to_date('"+objTrialBalanceBean.getToDate()+"','dd/mm/yyyy') AND company_name IN ('"+objTrialBalanceBean.getCompanyCode()+"')";
				 if(objTrialBalanceBean.getCompanyCode().contains("MARSALINER")){
					 whereCond1="WHERE ledger_dt BETWEEN to_date('"+objTrialBalanceBean.getFromDate()+"','dd/mm/yyyy') AND to_date('"+objTrialBalanceBean.getToDate()+"','dd/mm/yyyy') AND c.short_name IN ('"+objTrialBalanceBean.getCompanyCode()+"')";
					 }else{
						 whereCond1="WHERE ledger_dt BETWEEN to_date('"+objTrialBalanceBean.getFromDate()+"','dd/mm/yyyy') AND to_date('"+objTrialBalanceBean.getToDate()+"','dd/mm/yyyy') AND c.short_name IN ('"+objTrialBalanceBean.getCompanyCode()+"')";

					 }
			 }
			 
			 if(!objTrialBalanceBean.getFromDate().equalsIgnoreCase("") && !objTrialBalanceBean.getToDate().equalsIgnoreCase("") && !objTrialBalanceBean.getApplicationcompany().equalsIgnoreCase("") && objTrialBalanceBean.getCompanyCode().equalsIgnoreCase("")){
				 whereCond="WHERE ledger_dt BETWEEN to_date('"+objTrialBalanceBean.getFromDate()+"','dd/mm/yyyy') AND to_date('"+objTrialBalanceBean.getToDate()+"','dd/mm/yyyy') AND application IN ('"+objTrialBalanceBean.getApplicationcompany()+"')";
				 if(objTrialBalanceBean.getApplicationcompany().equalsIgnoreCase("MARSALINER")){
				 whereCond1="WHERE ledger_dt BETWEEN to_date('"+objTrialBalanceBean.getFromDate()+"','dd/mm/yyyy') AND to_date('"+objTrialBalanceBean.getToDate()+"','dd/mm/yyyy') AND c.short_name in ('MARSALINER-FDR','MARSALINER-SIN','MARSALINER-MALAYSIA')";
				 }else{
					 whereCond1="WHERE ledger_dt BETWEEN to_date('"+objTrialBalanceBean.getFromDate()+"','dd/mm/yyyy') AND to_date('"+objTrialBalanceBean.getToDate()+"','dd/mm/yyyy') AND c.short_name IN ('')";

				 }
			 }
			
			String sDynamicQuery=""
					+ "WITH date_filtered_gfs AS ( " 
					+ "     SELECT 'MARSALINER' as application,c.short_name as company_name,gl.account_head as entitycode,coalesce(a.gucoa,gl.account_head) as coa,a.acct_head_name as acctHeadName, "
					+ "           coalesce(sum(debit), 0) AS debitAmount, "
					+ "           coalesce(sum(credit), 0) AS creditAmount, "
					+ "           sum(coalesce(debit, 0)) - sum(coalesce(credit, 0)) AS currentBalance "
					+ "    FROM general_ledger gl left join account_head_master a on a.acct_head_code=gl.account_head "
					+ "     left join company_master c on c.company_code=gl.company_code   "
					+  whereCond1
					+ "    GROUP BY c.short_name, gl.account_head,a.acct_head_name,a.gucoa"
					+ "), "
					+ "date_filtered_coastal AS ( "
					+ "     SELECT application, company_name, account_head as entitycode,coalesce(gl.gucoa,account_head) as coa,gl.accountheadname as acctHeadName, "
					+ "           coalesce(sum(debit), 0) AS debitAmount, "
					+ "           coalesce(sum(credit), 0) AS creditAmount, "
					+ "           sum(coalesce(debit, 0)) - sum(coalesce(credit, 0)) AS currentBalance "
					+ "    FROM general_ledger_coastal gl "
					+  whereCond
					+ "    GROUP BY application, company_name, account_head,gl.accountheadname,gl.gucoa"
					+ "), "
					+ "date_filtered_mahi AS ( "
					+ "     SELECT application, company_name, account_head as entitycode,coalesce(gl.gucoa,account_head) as coa,gl.accountheadname as acctHeadName, "
					+ "           coalesce(sum(debit), 0) AS debitAmount, "
					+ "           coalesce(sum(credit), 0) AS creditAmount, "
					+ "           sum(coalesce(debit, 0)) - sum(coalesce(credit, 0)) AS currentBalance "
					+ "    FROM general_ledger_mahi gl  "
					+  whereCond
					+ "    GROUP BY application, company_name, account_head,gl.accountheadname,gl.gucoa"
					+ "), "
					+ "date_filtered_gfzfze AS ( "
					+ "     SELECT application, company_name, account_head as entitycode,coalesce(gl.gucoa,account_head) as coa,gl.accountheadname as acctHeadName, "
					+ "           coalesce(sum(debit), 0) AS debitAmount, "
					+ "           coalesce(sum(credit), 0) AS creditAmount, "
					+ "           sum(coalesce(debit, 0)) - sum(coalesce(credit, 0)) AS currentBalance "
					+ "    FROM general_ledger_fze gl  "
					+  whereCond
					+ "    GROUP BY application, company_name, account_head,gl.accountheadname,gl.gucoa"
					+ "), "
					+ "date_filtered_cordelia AS ( "
					+ "    SELECT application, company_name, account_head as entitycode,coalesce(gl.gucoa,account_head) as coa,gl.accountheadname as acctHeadName, "
					+ "           coalesce(sum(debit), 0) AS debitAmount, "
					+ "           coalesce(sum(credit), 0) AS creditAmount, "
					+ "           sum(coalesce(debit, 0)) - sum(coalesce(credit, 0)) AS currentBalance "
					+ "    FROM bk.general_ledger_cordelia gl  "
					+  whereCond
					+ "    GROUP BY application, company_name, account_head,gl.accountheadname,gl.gucoa"
					+ "), "
					+ "date_filtered_skyway AS ( "
					+ "    SELECT application, company_name, account_head as entitycode,coalesce(gl.gucoa,account_head) as coa,gl.accountheadname as acctHeadName, "
					+ "           coalesce(sum(debit), 0) AS debitAmount, "
					+ "           coalesce(sum(credit), 0) AS creditAmount, "
					+ "           sum(coalesce(debit, 0)) - sum(coalesce(credit, 0)) AS currentBalance "
					+ "    FROM general_ledger_skyway gl  "
					+  whereCond
					+ "    GROUP BY application, company_name, account_head,gl.accountheadname,gl.gucoa"
					+ "), "
					+ "date_filtered_trms AS ( "
					+ "    SELECT application, company_name, account_head as entitycode,coalesce(gl.gucoa,account_head) as coa,gl.accountheadname as acctHeadName, "
					+ "           coalesce(sum(debit), 0) AS debitAmount, "
					+ "           coalesce(sum(credit), 0) AS creditAmount, "
					+ "           sum(coalesce(debit, 0)) - sum(coalesce(credit, 0)) AS currentBalance "
					+ "    FROM general_ledger_trms gl  "
					+  whereCond
					+ "    GROUP BY application, company_name, account_head,gl.accountheadname,gl.gucoa"
					+ ") "
					+ "SELECT * FROM date_filtered_gfs "
					+ "UNION ALL "
					+ "SELECT * FROM date_filtered_coastal "
					+ "UNION ALL "
					+ "SELECT * FROM date_filtered_mahi "
					+ "UNION ALL "
					+ "SELECT * FROM date_filtered_gfzfze "
					+ "UNION ALL "
					+ "SELECT * FROM date_filtered_cordelia "
					+ "union all "
					+ "SELECT * FROM date_filtered_skyway "
					+ "union all "
					+ "SELECT * FROM date_filtered_trms";
			
			
/*			sDynamicQuery += " from fn_trial_balance_ah(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
					+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";*/

				System.out.println(sDynamicQuery);
			lTrialBalanceAHList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceAHList;
	}
	
	@Override
	public List<TrialBalanceBean> getTrialBalanceReportPayerWise(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'"; 
			
			String sDynamicQuery=TrialBalanceQueryUtil.GET_TB_Payer_LEVEL_LIST;
			
		 
				sDynamicQuery += " from fn_trial_balance_payer(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
						+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'),'" + objTrialBalanceBean.getAccountHead() + "','" + objTrialBalanceBean.getSubAcctCode() + "')";
				System.out.println("sDynamicQuery :"+sDynamicQuery);		 
			
			lTrialBalanceAHList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceAHList;
	}
	
	

	@Override
	public List<TrialBalanceBean> getTrialBalanceAHLevelView2(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'"; 
			
			String sDynamicQuery=TrialBalanceQueryUtil.GET_TB_AH_LEVEL_LIST;
			
			sDynamicQuery += " from fn_trial_balance_ah(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
					+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";

			if (objTrialBalanceBean.getFilterCode() != null && !objTrialBalanceBean.getFilterCode().isEmpty()) {
				sDynamicQuery += " where acct_head_code='"+objTrialBalanceBean.getFilterCode()+"' " ;
			}
			
			lTrialBalanceAHList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
			
			try {
				GeneralLedgerBean beanLog = new GeneralLedgerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0366","","View Ledger Balances");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceAHList;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceAHLevelRPonly(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'"; 
			
			String sDynamicQuery=TrialBalanceQueryUtil.GET_TB_AH_LEVEL_LIST;
			
			sDynamicQuery += " from fn_trial_balance_ah_rp_only(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
					+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";

			if (objTrialBalanceBean.getFilterCode() != null && !objTrialBalanceBean.getFilterCode().isEmpty()) {
				sDynamicQuery += " where substr(acct_head_code,1,4)='"+objTrialBalanceBean.getFilterCode()+"' " ;
			}
			
			lTrialBalanceAHList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceAHList;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceAHLevelExcludeRp(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'"; 
			
			String sDynamicQuery=TrialBalanceQueryUtil.GET_TB_AH_LEVEL_LIST;
			
			sDynamicQuery += " from fn_trial_balance_ah_excl_rp(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
					+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";

			if (objTrialBalanceBean.getFilterCode() != null && !objTrialBalanceBean.getFilterCode().isEmpty()) {
				sDynamicQuery += " where substr(acct_head_code,1,4)='"+objTrialBalanceBean.getFilterCode()+"' " ;
			}
			
			lTrialBalanceAHList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceAHList;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceSALevel(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceSALevelList = new ArrayList<>();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'"; 
			
			String sDynamicQuery=TrialBalanceQueryUtil.GET_TB_SA_LEVEL_LIST;
			
			if (objTrialBalanceBean.getAcctHeadCode() != null && !objTrialBalanceBean.getAcctHeadCode().isEmpty()) {
				sDynamicQuery += " from fn_trial_balance_sa_new(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
						+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'),'"+objTrialBalanceBean.getAcctHeadCode()+"')";

					sDynamicQuery += " where subaccountcode !=''";
		 	
			}else{
			
				sDynamicQuery += " from fn_trial_balance_sa(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
						+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";
				
			 		sDynamicQuery += " where subaccountcode !=''";
				
			}
       
			lTrialBalanceSALevelList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		
		
		
		return lTrialBalanceSALevelList;
	}
	
	@Override
	public List<TrialBalanceBean> getTrialBalanceSALevelView2(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceSALevelList = new ArrayList<>();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			String subaccountcode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'"; 
			
			String subAccount[] = objTrialBalanceBean.getSubAccountCode().split(",");
			String subAcct="";
			for(int i=0;i<subAccount.length;i++){
				if(subAcct==""){
					subAcct=subAccount[i];
				}					
				else{
					subAcct+="','"+subAccount[i];
				}
			}
			
			
			String sDynamicQuery=TrialBalanceQueryUtil.GET_TB_SA_LEVEL_LIST;
			
			sDynamicQuery += " from fn_trial_balance_sa(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
					+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";

			
			if (objTrialBalanceBean.getFilterCode() != null && !objTrialBalanceBean.getFilterCode().isEmpty()) {
				sDynamicQuery += " where accountheadcode ='"+objTrialBalanceBean.getFilterCode()+"'  AND subaccountcode in ('"+subAcct+"')" ;
			}
			
			lTrialBalanceSALevelList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
			
			System.out.println("SA Level-----"+sDynamicQuery);
			try {
				GeneralLedgerBean beanLog = new GeneralLedgerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0366","","View Ledger Balances");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		
		
		
		return lTrialBalanceSALevelList;
	}


	@Override
	public List<TrialBalanceBean> getTrialBalanceSALevelRPonly(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceSALevelList = new ArrayList<>();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'"; 
			
			String sDynamicQuery=TrialBalanceQueryUtil.GET_TB_SA_LEVEL_LIST;
			
			sDynamicQuery += " from fn_trial_balance_sa_rp_only(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
					+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";

			
//			if (objTrialBalanceBean.getAcctHeadCode() != null && !objTrialBalanceBean.getAcctHeadCode().isEmpty()) {
//				sDynamicQuery += " where accountheadcode ='"+objTrialBalanceBean.getAcctHeadCode()+"' " ;
//			}
//			sDynamicQuery += " AND subaccountcode !=''";
			if (objTrialBalanceBean.getAcctHeadCode() != null && !objTrialBalanceBean.getAcctHeadCode().isEmpty()) {
				sDynamicQuery += " where accountheadcode ='"+objTrialBalanceBean.getAcctHeadCode()+"'  AND subaccountcode !='' " ;
			}
			else{
				sDynamicQuery += " where subaccountcode !=''";
             }
			
			
			lTrialBalanceSALevelList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		
		
		
		return lTrialBalanceSALevelList;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceSALevelExcludeRP(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceSALevelList = new ArrayList<>();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'"; 
			
			String sDynamicQuery=TrialBalanceQueryUtil.GET_TB_SA_LEVEL_LIST;
			
			sDynamicQuery += " from fn_trial_balance_sa_excl_rp(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
					+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";

			
//			if (objTrialBalanceBean.getAcctHeadCode() != null && !objTrialBalanceBean.getAcctHeadCode().isEmpty()) {
//				sDynamicQuery += " where accountheadcode ='"+objTrialBalanceBean.getAcctHeadCode()+"' " ;
//			}
//			
//			sDynamicQuery += " AND subaccountcode !=''";
			if (objTrialBalanceBean.getAcctHeadCode() != null && !objTrialBalanceBean.getAcctHeadCode().isEmpty()) {
				sDynamicQuery += " where accountheadcode ='"+objTrialBalanceBean.getAcctHeadCode()+"'  AND subaccountcode !='' " ;
			}
			else{
				sDynamicQuery += " where subaccountcode !=''";
             }
			
			
			lTrialBalanceSALevelList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		
		
		
		return lTrialBalanceSALevelList;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceListRPSplit(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceList = new ArrayList<>();
		try {
			List<TrialBalanceBean> lTrialBalanceSGList = new ArrayList<>();
			lTrialBalanceSGList = getTrialBalanceSGListRPSplitup(objTrialBalanceBean);

			for (TrialBalanceBean objTrialBalanceSGBean : lTrialBalanceSGList) {
				objTrialBalanceSGBean.setFromDate(objTrialBalanceBean.getFromDate());
				objTrialBalanceSGBean.setToDate(objTrialBalanceBean.getToDate());
				objTrialBalanceSGBean.setCompanyCode(objTrialBalanceBean.getCompanyCode());
				List<TrialBalanceBean> lTrialBalanceAHList = new ArrayList<>();
				List<TrialBalanceBean> lTrialBalanceAHtempList = new ArrayList<>();
				if ("RELATED PARTY".equalsIgnoreCase(objTrialBalanceSGBean.getSubGroupCode())) {
					objTrialBalanceSGBean.setlTBAccountHeadLevelList(lTrialBalanceAHList);
					lTrialBalanceList.add(objTrialBalanceSGBean);
				} else {
					if ("Y".equalsIgnoreCase(objTrialBalanceSGBean.getRelatedParty())) {
						objTrialBalanceSGBean.setFilterCode(objTrialBalanceSGBean.getSubGroupCode());
						lTrialBalanceAHtempList = getTrialBalanceAHLevelRPonly(objTrialBalanceSGBean);
					} else {
						objTrialBalanceSGBean.setFilterCode(objTrialBalanceSGBean.getSubGroupCode());
						lTrialBalanceAHtempList = getTrialBalanceAHLevelExcludeRp(objTrialBalanceSGBean);
					}

					for (TrialBalanceBean objTrialBalanceAHBean : lTrialBalanceAHtempList) {
						objTrialBalanceAHBean.setFromDate(objTrialBalanceBean.getFromDate());
						objTrialBalanceAHBean.setToDate(objTrialBalanceBean.getToDate());
						objTrialBalanceAHBean.setCompanyCode(objTrialBalanceBean.getCompanyCode());
						objTrialBalanceAHBean.setFilterCode(objTrialBalanceAHBean.getAcctHeadCode());
						List<TrialBalanceBean> lTransactionList = new ArrayList<>();
						if ("Y".equalsIgnoreCase(objTrialBalanceAHBean.getRelatedParty())) {
							lTransactionList = getTrialBalanceSALevelRPonly(objTrialBalanceAHBean);
						} else {
							lTransactionList = getTrialBalanceSALevelExcludeRP(objTrialBalanceAHBean);
						}

						objTrialBalanceAHBean.setlTBTransactionList(lTransactionList);
						lTrialBalanceAHList.add(objTrialBalanceAHBean);
					}
					objTrialBalanceSGBean.setlTBAccountHeadLevelList(lTrialBalanceAHList);
					lTrialBalanceList.add(objTrialBalanceSGBean);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceList;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceList(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceList = new ArrayList<>();
		try {
			List<TrialBalanceBean> lTrialBalanceSGList = new ArrayList<>();
			
			lTrialBalanceSGList = getTrialBalanceSGList(objTrialBalanceBean);
			
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date date = new Date(); 
			for (TrialBalanceBean objTrialBalanceSGBean : lTrialBalanceSGList) {
				//System.out.println(" Sub Group List : "+dateFormat.format(date));
				//System.out.println(" Sub Group List Size : "+lTrialBalanceSGList.size());
				
				List<TrialBalanceBean> lTrialBalanceAHList = new ArrayList<>();
				List<TrialBalanceBean> lTrialBalanceAHtempList = new ArrayList<>();

				objTrialBalanceSGBean.setCompanyCode(objTrialBalanceBean.getCompanyCode());
				objTrialBalanceSGBean.setFromDate(objTrialBalanceBean.getFromDate());
				objTrialBalanceSGBean.setToDate(objTrialBalanceBean.getToDate());
				objTrialBalanceSGBean.setFilterCode(objTrialBalanceSGBean.getSubGroupCode());
				
				lTrialBalanceAHtempList=getTrialBalanceAHLevel(objTrialBalanceSGBean);
				Date date1 = new Date();
				//System.out.println(" ACC Head List : "+dateFormat.format(date1));
				//System.out.println(" ACC Head List Size : "+lTrialBalanceAHtempList.size());
				for (TrialBalanceBean objTrialBalanceAHBean : lTrialBalanceAHtempList) {
					List<TrialBalanceBean> lTransactionList = new ArrayList<>();
					objTrialBalanceAHBean.setCompanyCode(objTrialBalanceBean.getCompanyCode());
					objTrialBalanceAHBean.setFromDate(objTrialBalanceBean.getFromDate());
					objTrialBalanceAHBean.setToDate(objTrialBalanceBean.getToDate());
					objTrialBalanceAHBean.setFilterCode(objTrialBalanceSGBean.getAcctHeadCode());
					
					lTransactionList =getTrialBalanceSALevel(objTrialBalanceAHBean);
					objTrialBalanceAHBean.setlTBTransactionList(lTransactionList);
					lTrialBalanceAHList.add(objTrialBalanceAHBean);
					Date date2 = new Date();
					//System.out.println(" Sub Acc List : "+dateFormat.format(date2));
					//System.out.println(" Sub Acc List Size : "+lTransactionList.size());
				}
				
				objTrialBalanceSGBean.setlTBAccountHeadLevelList(lTrialBalanceAHList);
				lTrialBalanceList.add(objTrialBalanceSGBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceList;
	}
	
	
	@Override
	public List<TrialBalanceBean> getTrialBalanceListForAccount(TrialBalanceBean objTrialBalanceBean) {
		
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date date = new Date(); 
		List<TrialBalanceBean> lTrialBalanceAHtempList = new ArrayList<>();
		try {
		lTrialBalanceAHtempList=getTrialBalanceAHLevelAccount(objTrialBalanceBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lTrialBalanceAHtempList;
	}

	//Export Excel by account head
	@Override
	public List<TrialBalanceBean> getTrialBalanceGLList(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceList = new ArrayList<>();
		try {

				List<TrialBalanceBean> lTrialBalanceAHtempList = new ArrayList<>();
				
				lTrialBalanceAHtempList=getTrialBalanceAHFilterLevel(objTrialBalanceBean);
				
				for (TrialBalanceBean objTrialBalanceAHBean : lTrialBalanceAHtempList) {
					List<TrialBalanceBean> lSALevelTempList = new ArrayList<>();
					List<TrialBalanceBean> lSALevelList = new ArrayList<>();
					objTrialBalanceAHBean.setCompanyCode(objTrialBalanceBean.getCompanyCode());
					objTrialBalanceAHBean.setFromDate(objTrialBalanceBean.getFromDate());
					objTrialBalanceAHBean.setToDate(objTrialBalanceBean.getToDate());
					objTrialBalanceAHBean.setFilterCode(objTrialBalanceAHBean.getAcctHeadCode());
					objTrialBalanceAHBean.setFilterSubAccountCode(objTrialBalanceBean.getSubAccountCode());
					objTrialBalanceAHBean.setAcctHeadCode(objTrialBalanceBean.getAcctHeadCode());
					lSALevelTempList =getTrialBalanceSAFilterLevel(objTrialBalanceAHBean);
					
					if(lSALevelTempList.size() > 0){
						for (TrialBalanceBean objTrialBalanceSABean : lSALevelTempList) {
							List<TrialBalanceBean> lTransactionLevelList = new ArrayList<>();
							objTrialBalanceSABean.setCompanyCode(objTrialBalanceBean.getCompanyCode());
							objTrialBalanceSABean.setFromDate(objTrialBalanceBean.getFromDate());
							objTrialBalanceSABean.setToDate(objTrialBalanceBean.getToDate());
							objTrialBalanceSABean.setFilterCode(objTrialBalanceSABean.getSubAccountCode());
							objTrialBalanceSABean.setAcctHeadCode(objTrialBalanceSABean.getAcctHeadCode());
							objTrialBalanceSABean.setFilterSubAccountCode(objTrialBalanceBean.getSubAccountCode());
							lTransactionLevelList = getTransactionLevelList(objTrialBalanceSABean);
							objTrialBalanceSABean.setlSATransactionLevelList(lTransactionLevelList);
							lSALevelList.add(objTrialBalanceSABean);
							
						}
					}else{
						TrialBalanceBean objTrialBalanceSABean = new TrialBalanceBean();
						objTrialBalanceSABean.setCompanyCode(objTrialBalanceBean.getCompanyCode());
						objTrialBalanceSABean.setFromDate(objTrialBalanceBean.getFromDate());
						objTrialBalanceSABean.setToDate(objTrialBalanceBean.getToDate());
						objTrialBalanceSABean.setFilterCode(objTrialBalanceSABean.getSubAccountCode());
						objTrialBalanceSABean.setAcctHeadCode(objTrialBalanceAHBean.getAcctHeadCode());
						
						List<TrialBalanceBean> lTransactionLevelList = new ArrayList<>();
						lTransactionLevelList = getTransactionLevelListSA(objTrialBalanceSABean);
						objTrialBalanceSABean.setlSATransactionLevelList(lTransactionLevelList);
						lSALevelList.add(objTrialBalanceSABean);
					}
					
					
					objTrialBalanceAHBean.setlTBTransactionList(lSALevelList);
					lTrialBalanceList.add(objTrialBalanceAHBean);
					
				}
				
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceList;
	}

	

	public List<TrialBalanceBean> getTrialBalanceAHFilterLevel(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'"; 
			//System.out.println("");
			String sDynamicQuery=TrialBalanceQueryUtil.GET_TB_AH_LEVEL_LIST;
			
			if((userDetails.getUserId() =="E365" || userDetails.getUserId() =="E1226" || userDetails.getUserId() =="E1255") && (objTrialBalanceBean.getAcctHeadCode().equalsIgnoreCase("") || objTrialBalanceBean.getAcctHeadCode().equalsIgnoreCase(null)) ) {
			sDynamicQuery += " from fn_trial_balance_ah_Myra(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
					+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY')) where acct_head_code is not null ";
			}
			else {
				sDynamicQuery += " from fn_trial_balance_ah(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
						+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY')) where acct_head_code is not null ";
			}
			if (objTrialBalanceBean.getFilterCode() != null && !objTrialBalanceBean.getFilterCode().isEmpty()) {
				sDynamicQuery += " and substr(acct_head_code,1,4)='"+objTrialBalanceBean.getFilterCode()+"' " ;
			}
			if (objTrialBalanceBean.getAcctHeadCode() != null && !objTrialBalanceBean.getAcctHeadCode().isEmpty()) {
				sDynamicQuery += " and acct_head_code ='"+objTrialBalanceBean.getAcctHeadCode()+"' " ;
			}
			lTrialBalanceAHList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
			
			System.out.println("sDynamicQuery" + sDynamicQuery);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceAHList;
	}
	
	public List<TrialBalanceBean> getTrialBalanceSAFilterLevel(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceSALevelList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'"; 
			
			String sDynamicQuery=TrialBalanceQueryUtil.GET_TB_SA_LEVEL_LIST;
			if((userDetails.getUserId() =="E365" || userDetails.getUserId() =="E1226" || userDetails.getUserId() =="E1255") && (objTrialBalanceBean.getAcctHeadCode().equalsIgnoreCase("") || objTrialBalanceBean.getAcctHeadCode().equalsIgnoreCase(null)) ) {
				sDynamicQuery += " from fn_trial_balance_sa_Myra(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
						+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";
			}
			else {
				sDynamicQuery += " from fn_trial_balance_sa(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
						+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";
			}
			
//			if (objTrialBalanceBean.getAcctHeadCode() != null && !objTrialBalanceBean.getAcctHeadCode().isEmpty()) {
//				sDynamicQuery += " where accountheadcode ='"+objTrialBalanceBean.getAcctHeadCode()+"' " ;
//			}
//			sDynamicQuery += " AND subaccountcode !=''";
			if (objTrialBalanceBean.getAcctHeadCode() != null && !objTrialBalanceBean.getAcctHeadCode().isEmpty()) {
				sDynamicQuery += " where accountheadcode ='"+objTrialBalanceBean.getAcctHeadCode()+"'  AND subaccountcode !='' " ;
			}
			else{
				sDynamicQuery += " where subaccountcode !=''";
             }
			
			if (objTrialBalanceBean.getFilterSubAccountCode() != null && !objTrialBalanceBean.getFilterSubAccountCode().isEmpty()) {
				if(objTrialBalanceBean.getAcctHeadCode().equals("10070004") || objTrialBalanceBean.getAcctHeadCode().equals("10050001") || objTrialBalanceBean.getAcctHeadCode().equals("10050002") || objTrialBalanceBean.getAcctHeadCode().equals("50060004") ||  objTrialBalanceBean.getAcctHeadCode().equals("50000002"))
					sDynamicQuery += " AND trim(vessel_code) = '" + objTrialBalanceBean.getSubAccountCode() + "'";
				else
					sDynamicQuery += " AND subaccountcode ='"+objTrialBalanceBean.getSubAccountCode()+"' " ;
			}
			
			if (objTrialBalanceBean.getSubAccountCode() != null && !objTrialBalanceBean.getSubAccountCode().isEmpty()) {
				if(objTrialBalanceBean.getAcctHeadCode().equals("10070004") || objTrialBalanceBean.getAcctHeadCode().equals("10050001") || objTrialBalanceBean.getAcctHeadCode().equals("10050002") || objTrialBalanceBean.getAcctHeadCode().equals("50060004") ||  objTrialBalanceBean.getAcctHeadCode().equals("50000002"))
					sDynamicQuery += " AND trim(vessel_code) = '" + objTrialBalanceBean.getSubAccountCode() + "'";
				else
					sDynamicQuery += " AND subaccountcode ='"+objTrialBalanceBean.getSubAccountCode()+"' " ;
			}
			
			lTrialBalanceSALevelList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		
		
		
		return lTrialBalanceSALevelList;
	}
	
	private List<TrialBalanceBean> getTransactionLevelList(TrialBalanceBean objTrialBalanceSABean) {
		List<TrialBalanceBean> lTrialBalanceTransactionLevelList = new ArrayList<>();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceSABean.getCompanyCode() == null || objTrialBalanceSABean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceSABean.getCompanyCode();
			}
			compCode += "'"; 
			
			String sDynamicQuery = TrialBalanceQueryUtil.GET_TRANSACTION_LIST;
			
			sDynamicQuery +=" AND company_code in ("+ compCode +")";
			
			if (objTrialBalanceSABean.getFilterSubAccountCode() != null && !objTrialBalanceSABean.getFilterSubAccountCode().isEmpty()) {
				sDynamicQuery +=" AND sub_account_code = '"+ objTrialBalanceSABean.getFilterSubAccountCode() +"'";
			}
			
			lTrialBalanceTransactionLevelList = jdbcTemplate.query(sDynamicQuery, new Object[]{
					objTrialBalanceSABean.getAcctHeadCode(),
					objTrialBalanceSABean.getSubAccountCode(),
					objTrialBalanceSABean.getFromDate(),
					objTrialBalanceSABean.getToDate()
			},
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		
		
		
		return lTrialBalanceTransactionLevelList;
	}
	
	private List<TrialBalanceBean> getTransactionLevelListSA(TrialBalanceBean objTrialBalanceSABean) {
		List<TrialBalanceBean> lTrialBalanceTransactionLevelList = new ArrayList<>();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceSABean.getCompanyCode() == null || objTrialBalanceSABean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceSABean.getCompanyCode();
			}
			compCode += "'"; 
			
			String sDynamicQuery = TrialBalanceQueryUtil.GET_TRANSACTION_LIST_SA;
			
			sDynamicQuery +=" AND company_code in ("+ compCode +")";
			lTrialBalanceTransactionLevelList = jdbcTemplate.query(sDynamicQuery, new Object[]{
					objTrialBalanceSABean.getAcctHeadCode(),
					objTrialBalanceSABean.getFromDate(),
					objTrialBalanceSABean.getToDate()
			},
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceTransactionLevelList;
	}
	
	private List<TrialBalanceBean> exportTBExcelWithPlain(TrialBalanceBean objTrialBalanceSABean) {
		List<TrialBalanceBean> lTrialBalanceTransactionLevelList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			
		}catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceTransactionLevelList;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceListWithPlain(TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceTransactionLevelList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sDynamicQuery = TrialBalanceQueryUtil.GET_TB_WITH_PLAIN;
			lTrialBalanceTransactionLevelList = jdbcTemplate.query(sDynamicQuery, new Object[]{	trialBalanceBean.getCompanyCode(),trialBalanceBean.getFromDate(),trialBalanceBean.getToDate()},	new BeanPropertyRowMapper<>(TrialBalanceBean.class));
			
		}catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceTransactionLevelList;
	}
	
	@Override
	public Map<String, List<TrialBalanceBean>> getDebtandCredtCodes(TrialBalanceBean trialBalanceBean) {
		Map<String, List<TrialBalanceBean>> res = new HashMap<>();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			jdbcTemplate.execute("set datestyle to DMY");
			
			List<TrialBalanceBean> creditors = jdbcTemplate.query(TrialBalanceQueryUtil.PAYABLE_RECEIVABLE, new Object[]{	trialBalanceBean.getCompanyCode(),trialBalanceBean.getFromDate(),trialBalanceBean.getToDate(),"20010001"},	new BeanPropertyRowMapper<>(TrialBalanceBean.class));
            res.put("20010001", creditors);
			
			List<TrialBalanceBean> debtors = jdbcTemplate.query(TrialBalanceQueryUtil.PAYABLE_RECEIVABLE, new Object[]{	trialBalanceBean.getCompanyCode(),trialBalanceBean.getFromDate(),trialBalanceBean.getToDate(),"10080001"},	new BeanPropertyRowMapper<>(TrialBalanceBean.class));
			res.put("10080001", debtors);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceSGListAed(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceSGList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'";
			String sDynamicQuery = TrialBalanceQueryUtil.GET_TB_SG_LEVEL_LIST_AED;
			sDynamicQuery += " from fn_trial_balance_sg_aed(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
					+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";

			if (objTrialBalanceBean.getSubGroupCode() != null && !objTrialBalanceBean.getSubGroupCode().isEmpty()) {
				sDynamicQuery += " where SUB_GROUP_CODE='"+objTrialBalanceBean.getSubGroupCode()+"' " ;
			}

			lTrialBalanceSGList = jdbcTemplate.query(sDynamicQuery, new BeanPropertyRowMapper<>(TrialBalanceBean.class));

			try {
				TrialBalanceBean beanLog = new TrialBalanceBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0021","general_ledger","VIEW");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceSGList;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceAHLevelAed(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceAHList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'";

			String sDynamicQuery = TrialBalanceQueryUtil.GET_TB_AH_LEVEL_LIST_AED;

			if (objTrialBalanceBean.getFilterCode() != null && !objTrialBalanceBean.getFilterCode().isEmpty()) {
				sDynamicQuery += " from fn_trial_balance_ah_new_aed(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
						+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'),'"+objTrialBalanceBean.getFilterCode()+"')";

			}else{
			sDynamicQuery += " from fn_trial_balance_ah_aed(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
					+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";
			}

			lTrialBalanceAHList = jdbcTemplate.query(sDynamicQuery,
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lTrialBalanceAHList;
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceSALevelAed(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceSALevelList = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String compCode = "'";
			if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
				List<String> lCompany = new ArrayList<>();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
				for (Map row : rows) {
					lCompany.add((String) row.get("COMPANY_CODE"));
				}

				for (int i = 0; i < lCompany.size(); i++) {
					if (compCode == "'") {
						compCode += lCompany.get(i);
					} else {
						compCode += "," + lCompany.get(i);
					}
				}

			} else {
				compCode += objTrialBalanceBean.getCompanyCode();
			}
			compCode += "'";

			String sDynamicQuery=TrialBalanceQueryUtil.GET_TB_SA_LEVEL_LIST_AED;

			if (objTrialBalanceBean.getAcctHeadCode() != null && !objTrialBalanceBean.getAcctHeadCode().isEmpty()) {
				sDynamicQuery += " from fn_trial_balance_sa_new_aed(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
						+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'),'"+objTrialBalanceBean.getAcctHeadCode()+"')";

					sDynamicQuery += " where subaccountcode !=''";

			}else{

				sDynamicQuery += " from fn_trial_balance_sa_aed(" + compCode + ",to_date('" + objTrialBalanceBean.getFromDate() + "','DD-MM-YYYY'),to_date('"
						+ objTrialBalanceBean.getToDate() + "','DD-MM-YYYY'))";

					sDynamicQuery += " where subaccountcode !=''";

			}

			lTrialBalanceSALevelList = jdbcTemplate.query(sDynamicQuery,
					new BeanPropertyRowMapper<>(TrialBalanceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}

		return lTrialBalanceSALevelList;
	}
}
