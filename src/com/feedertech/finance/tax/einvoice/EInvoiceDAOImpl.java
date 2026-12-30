package com.feedertech.finance.tax.einvoice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

/** E-Invoice Export : read-only data access. */
@Repository("eInvoiceExportDAOImpl")
public class EInvoiceDAOImpl implements EInvoiceDAO {

	/** Audit log form code; must match db/setup-2026-12-29-einvoice-export.sql. */
	static final String FORM_CODE = "F3905";

	/** The UAE company. C0002 (Marsa Neptune, Hong Kong) has no UAE tax registration. */
	private static final String UAE_COMPANY = "C0001";

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	private AuditLogDAO auditLogDao;

	@Override
	public List<EInvoiceLineBean> getReceivableLines(EInvoiceBean objEInvoiceBean) throws CustomException {
		return getLines(EInvoiceQueryUtil.GET_AR_LINES, objEInvoiceBean, "Error in E-Invoice Export - Sales Invoices");
	}

	@Override
	public List<EInvoiceLineBean> getPayableLines(EInvoiceBean objEInvoiceBean) throws CustomException {
		return getLines(EInvoiceQueryUtil.GET_AP_LINES, objEInvoiceBean,
				"Error in E-Invoice Export - Supplier Invoices");
	}

	private List<EInvoiceLineBean> getLines(String sQuery, EInvoiceBean objEInvoiceBean, String sError)
			throws CustomException {
		MapSqlParameterSource params = new MapSqlParameterSource();
		params.addValue("companyCode", UAE_COMPANY);
		params.addValue("fromDate", objEInvoiceBean.getFromDate());
		params.addValue("toDate", objEInvoiceBean.getToDate());
		try {
			return namedParameterJdbcTemplate.query(sQuery, params,
					new BeanPropertyRowMapper<>(EInvoiceLineBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException(sError);
		}
	}

	@Override
	public List<EInvoiceIssuerBean> getIssuers() throws CustomException {
		try {
			return namedParameterJdbcTemplate.query(EInvoiceQueryUtil.GET_ISSUERS, new MapSqlParameterSource(),
					new BeanPropertyRowMapper<>(EInvoiceIssuerBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException("Error in E-Invoice Export - Company Details");
		}
	}

	/** A failed audit entry must not stop the report. */
	@Override
	public void logActivity(String sAction) {
		try {
			auditLogDao.auditLogForInsertList(new EInvoiceBean(), FORM_CODE, "", sAction);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
