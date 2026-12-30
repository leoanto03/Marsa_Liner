package com.feedertech.finance.reports.agentsoa;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

/**
 * Agent SOA : read-only data access.
 *
 * <p>Nothing here writes. Each call goes to a dedicated fn_agent_soa_*
 * function, which in turn delegates to the existing SOA Customer and Payable
 * Ageing engines - the allocation / outstanding logic stays exactly where it
 * already lives, and the sign convention is owned in SQL.</p>
 */
@Repository
public class AgentSoaDAOImpl implements AgentSoaDAO {

	/** Audit log form code for Agent SOA. */
	static final String FORM_CODE = "F3899";

	static final String TYPE_SUPPLIER = "SUPPLIER";

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	private AuditLogDAO auditLogDao;

	@Override
	public List<SelectivityBean> getAgentList() throws CustomException {
		try {
			return namedParameterJdbcTemplate.query(AgentSoaQueryUtil.GET_AGENT_LIST, new MapSqlParameterSource(),
					new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException("Error in Agent SOA - Get Agent List");
		}
	}

	@Override
	public List<AgentSoaRowBean> getConsolidated(AgentSoaBean objAgentSoaBean) throws CustomException {
		List<AgentSoaRowBean> lAgentRows = new ArrayList<>();
		try {
			setDateStyle();
			lAgentRows = namedParameterJdbcTemplate.query(AgentSoaQueryUtil.GET_CONSOLIDATED,
					reportParams(objAgentSoaBean), new BeanPropertyRowMapper<>(AgentSoaRowBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException("Error in Agent SOA - Get Consolidated");
		} finally {
			try {
				auditLogDao.auditLogForInsertList(new AgentSoaBean(), FORM_CODE, "", "VIEW");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return lAgentRows;
	}

	@Override
	public List<AgentSoaBean> getBreakup(AgentSoaBean objAgentSoaBean) throws CustomException {
		try {
			setDateStyle();
			return namedParameterJdbcTemplate.query(AgentSoaQueryUtil.GET_BREAKUP, reportParams(objAgentSoaBean),
					new BeanPropertyRowMapper<>(AgentSoaBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException("Error in Agent SOA - Get Breakup");
		}
	}

	@Override
	public List<AgentSoaStatementBean> getPartyStatement(AgentSoaBean objAgentSoaBean) throws CustomException {
		boolean bSupplier = TYPE_SUPPLIER.equalsIgnoreCase(objAgentSoaBean.getPartyType());
		try {
			setDateStyle();
			return namedParameterJdbcTemplate.query(
					bSupplier ? AgentSoaQueryUtil.GET_SUPPLIER_STATEMENT : AgentSoaQueryUtil.GET_PAYER_STATEMENT,
					statementParams(objAgentSoaBean), new BeanPropertyRowMapper<>(AgentSoaStatementBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException("Error in Agent SOA - Get Statement Of Account");
		} finally {
			try {
				auditLogDao.auditLogForInsertList(new AgentSoaBean(), FORM_CODE, "", "VIEW STATEMENT");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@Override
	public AgentSoaAgeingBean getPartyAgeing(AgentSoaBean objAgentSoaBean) throws CustomException {
		boolean bSupplier = TYPE_SUPPLIER.equalsIgnoreCase(objAgentSoaBean.getPartyType());
		try {
			setDateStyle();
			List<AgentSoaAgeingBean> lAgeing = namedParameterJdbcTemplate.query(
					bSupplier ? AgentSoaQueryUtil.GET_SUPPLIER_AGEING : AgentSoaQueryUtil.GET_PAYER_AGEING,
					statementParams(objAgentSoaBean), new BeanPropertyRowMapper<>(AgentSoaAgeingBean.class));
			return lAgeing.isEmpty() ? new AgentSoaAgeingBean() : lAgeing.get(0);
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException("Error in Agent SOA - Get Ageing Summary");
		}
	}

	@Override
	public String getAgentName(String agentCode) {
		try {
			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("agentCode", agentCode);
			List<String> lNames = namedParameterJdbcTemplate.queryForList(AgentSoaQueryUtil.GET_AGENT_NAME, params,
					String.class);
			return lNames.isEmpty() ? agentCode : lNames.get(0);
		} catch (DataAccessException e) {
			e.printStackTrace();
			return agentCode;
		}
	}

	/** Same date handling the SOA Customer consolidated report applies. */
	private void setDateStyle() {
		namedParameterJdbcTemplate.getJdbcOperations().execute(AgentSoaQueryUtil.SET_DATESTYLE_DMY);
	}

	private MapSqlParameterSource reportParams(AgentSoaBean objAgentSoaBean) {
		MapSqlParameterSource params = new MapSqlParameterSource();
		params.addValue("companyCode", objAgentSoaBean.getCompanyCode());
		params.addValue("agentCode", objAgentSoaBean.getAgentCode());
		params.addValue("fromDate", objAgentSoaBean.getFromDate());
		params.addValue("toDate", objAgentSoaBean.getToDate());
		return params;
	}

	private MapSqlParameterSource statementParams(AgentSoaBean objAgentSoaBean) {
		MapSqlParameterSource params = new MapSqlParameterSource();
		params.addValue("companyCode", objAgentSoaBean.getCompanyCode());
		params.addValue("partyCode", objAgentSoaBean.getPartyCode());
		params.addValue("toDate", objAgentSoaBean.getToDate());
		return params;
	}
}
