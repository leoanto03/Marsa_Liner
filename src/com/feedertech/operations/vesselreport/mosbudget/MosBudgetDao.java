package com.feedertech.operations.vesselreport.mosbudget;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Repository;

@Repository
public class MosBudgetDao {

	/*
	 * Actuals remain sourced from the established WPR view. Revenue and cost are
	 * voyage-level numbers in that view, so they must not be joined directly to
	 * loading_summary rows (which would multiply them). Approved BA1000 loaded
	 * TEUs are split by the month of each leg's sailing date; the voyage-level
	 * TEU total, revenue and cost come back on every month row so the service can
	 * apportion them by loaded TEUs. Every month of a voyage is returned (not just
	 * the financial year's) so the apportioning denominators are complete.
	 */
	private static final String ACTUALS_BY_LOADING_MONTH = "WITH legs AS ("
			+ " SELECT BTRIM(lo.voyage_id::text) AS voyage_id, date_trunc('month', lo.sailing_dt)::date AS actual_month,"
			+ "        SUM(COALESCE(lo.no_of_teus, 0)) AS teu"
			+ " FROM loading_summary lo"
			+ " INNER JOIN voyage_port vp ON lo.voyage_id::text = vp.voyage_id::text"
			+ "   AND lo.pol::text = vp.from_port_id::text"
			+ " WHERE lo.approved_by IS NOT NULL"
			+ "   AND lo.slot_code::text = 'BA1000'"
			+ "   AND lo.sailing_dt IS NOT NULL"
			+ "   AND (vp.is_next_voyage = 'N' OR vp.is_next_voyage IS NULL)"
			+ "   AND lo.port_sequence::integer = vp.port_sequence"
			+ " GROUP BY 1, 2"
			+ " )"
			+ ", voyage_totals AS ("
			+ " SELECT voyage_id, SUM(teu) AS voyage_teu, MAX(actual_month) AS final_month"
			+ " FROM legs"
			+ " GROUP BY voyage_id"
			+ " HAVING MAX(actual_month) >= make_date(?, 1, 1)"
			+ "   AND MIN(actual_month) < make_date(? + 1, 1, 1)"
			+ " )"
			+ ", wpr AS ("
			+ " SELECT BTRIM(w.voyage_no::text) AS voyage_id, MAX(BTRIM(w.sector_id::text)) AS service,"
			+ "        SUM(COALESCE(NULLIF(NULLIF(BTRIM(w.revenue::text), ''), 'NaN')::numeric, 0)) AS revenue,"
			+ "        SUM(COALESCE(NULLIF(NULLIF(BTRIM(w.cost::text), ''), 'NaN')::numeric, 0)) AS cost"
			+ " FROM vw_wpr_performance_sailing_report_test w"
			+ " GROUP BY 1"
			+ " )"
			+ " SELECT l.actual_month AS sailing_date, wpr.service, l.voyage_id AS source_voyage, l.teu AS actual_teu,"
			+ "        vt.voyage_teu, wpr.revenue AS voyage_revenue, wpr.cost AS voyage_cost,"
			+ "        (l.actual_month = vt.final_month) AS final_month"
			+ " FROM legs l"
			+ " INNER JOIN voyage_totals vt ON vt.voyage_id = l.voyage_id"
			+ " INNER JOIN wpr ON wpr.voyage_id = l.voyage_id"
			+ " ORDER BY l.actual_month, l.voyage_id";

	/** Marsa Liner Shipping LLC: the company whose HR & Admin GL accounts are the actual admin cost. */
	private static final String ADMIN_COST_COMPANY = "C0001";

	/*
	 * Which active upload supplies each quarter of one plan (budget or projection), upload type and year: a
	 * full-year upload ('FY') covers all four quarters, a quarterly upload its own; where they overlap the
	 * most recent upload wins (rn = 1). Parameters: plan, upload type, financial year.
	 */
	private static final String COVER = "WITH cover AS ("
			+ " SELECT h.budget_upload_id, q.quarter,"
			+ "        ROW_NUMBER() OVER (PARTITION BY q.quarter ORDER BY h.uploaded_at DESC, h.budget_upload_id DESC) AS rn"
			+ " FROM mos_budget_upload_hdr h"
			+ " CROSS JOIN (VALUES ('Q1'), ('Q2'), ('Q3'), ('Q4')) AS q (quarter)"
			+ " WHERE h.active = TRUE AND h.budget_kind = ? AND h.upload_type = ? AND h.financial_year = ?"
			+ "   AND (h.quarter = q.quarter OR h.quarter = 'FY')"
			+ " )";

	@Autowired
	private JdbcTemplate jdbcTemplate;

	/** Operation rows of the plan in force for the year (see {@link #COVER}). */
	public List<MosBudgetDetail> findActiveDetails(String kind, int financialYear) {
		String sql = COVER
				+ " SELECT d.financial_year, d.quarter, d.budget_month, d.service, d.cycle,"
				+ " d.source_voyage, d.report_voyage, d.budget_teu, d.budget_revenue, d.budget_cost"
				+ " FROM mos_budget_detail d"
				+ " INNER JOIN cover c ON c.budget_upload_id = d.budget_upload_id AND c.quarter = d.quarter AND c.rn = 1"
				+ " ORDER BY d.budget_month, d.service, d.source_voyage";
		return jdbcTemplate.query(sql, new Object[] { kind, MosBudgetUploadType.OPERATION, financialYear },
				new BeanPropertyRowMapper<MosBudgetDetail>(MosBudgetDetail.class));
	}

	/** Admin cost lines of the plan in force for the year (see {@link #COVER}). */
	public List<MosBudgetAdminDetail> findActiveAdminDetails(String kind, int financialYear) {
		String sql = COVER
				+ " SELECT d.financial_year, d.quarter, d.budget_month, d.account_code, d.account_name, d.amount_original, d.amount_usd"
				+ " FROM mos_budget_admin_detail d"
				+ " INNER JOIN cover c ON c.budget_upload_id = d.budget_upload_id AND c.quarter = d.quarter AND c.rn = 1"
				+ " ORDER BY d.budget_month, d.account_code";
		return jdbcTemplate.query(sql, new Object[] { kind, MosBudgetUploadType.ADMIN, financialYear },
				new BeanPropertyRowMapper<MosBudgetAdminDetail>(MosBudgetAdminDetail.class));
	}

	/** The quarters (Q1..Q4) that have an active upload of this plan and type: a full-year upload covers all four. */
	public Set<String> findCoveredQuarters(String kind, String uploadType, int financialYear) {
		return new TreeSet<String>(jdbcTemplate.queryForList(COVER + " SELECT quarter FROM cover WHERE rn = 1",
				new Object[] { kind, uploadType, financialYear }, String.class));
	}

	/**
	 * Actual admin cost in USD by month (index 0 = January): the GL debit less credit, already in USD, of
	 * Marsa Ocean (C0001) on the given HR & Admin accounts, by ledger date.
	 */
	public BigDecimal[] findAdminActualByMonth(int financialYear, Collection<String> accountCodes) {
		final BigDecimal[] result = new BigDecimal[12];
		Arrays.fill(result, BigDecimal.ZERO);
		if (accountCodes.isEmpty()) {
			return result;
		}
		StringBuilder codes = new StringBuilder();
		for (String code : accountCodes) {
			codes.append(codes.length() == 0 ? "" : ",").append(code);
		}
		String sql = "SELECT EXTRACT(MONTH FROM ledger_dt)::integer AS month_no,"
				+ " SUM(COALESCE(debit, 0) - COALESCE(credit, 0)) AS amount"
				+ " FROM general_ledger"
				+ " WHERE company_code = ? AND account_head = ANY (string_to_array(?, ','))"
				+ "   AND ledger_dt >= make_date(?, 1, 1) AND ledger_dt < make_date(? + 1, 1, 1)"
				+ " GROUP BY 1";
		jdbcTemplate.query(sql, new Object[] { ADMIN_COST_COMPANY, codes.toString(), financialYear, financialYear }, new RowCallbackHandler() {
			@Override
			public void processRow(ResultSet resultSet) throws SQLException {
				BigDecimal amount = resultSet.getBigDecimal("amount");
				result[resultSet.getInt("month_no") - 1] = amount == null ? BigDecimal.ZERO : amount;
			}
		});
		return result;
	}

	/** Account codes from the list that are not in the chart of accounts. */
	public List<String> findUnknownAccounts(Collection<String> accountCodes) {
		StringBuilder codes = new StringBuilder();
		for (String code : accountCodes) {
			codes.append(codes.length() == 0 ? "" : ",").append(code);
		}
		return jdbcTemplate.queryForList("SELECT code FROM unnest(string_to_array(?, ',')) AS code"
				+ " WHERE NOT EXISTS (SELECT 1 FROM account_head_master a WHERE a.acct_head_code = code)"
				+ " ORDER BY code", new Object[] { codes.toString() }, String.class);
	}

	public List<MosBudgetActual> findActualsByLoadingMonth(int financialYear) {
		return jdbcTemplate.query(ACTUALS_BY_LOADING_MONTH, new Object[] { financialYear, financialYear },
				new BeanPropertyRowMapper<MosBudgetActual>(MosBudgetActual.class));
	}

	/** Active uploads of the plan, both types, operation first, full-year before quarters, with the quarters each one supplies. */
	public List<MosBudgetStatus> findActiveStatus(String kind, int financialYear) {
		String sql = "WITH cover AS ("
				+ " SELECT h.budget_upload_id, q.quarter,"
				+ "        ROW_NUMBER() OVER (PARTITION BY h.upload_type, q.quarter ORDER BY h.uploaded_at DESC, h.budget_upload_id DESC) AS rn"
				+ " FROM mos_budget_upload_hdr h"
				+ " CROSS JOIN (VALUES ('Q1'), ('Q2'), ('Q3'), ('Q4')) AS q (quarter)"
				+ " WHERE h.active = TRUE AND h.budget_kind = ? AND h.financial_year = ?"
				+ "   AND (h.quarter = q.quarter OR h.quarter = 'FY')"
				+ " )"
				+ " SELECT h.budget_upload_id, h.upload_type, h.currency_code, h.uploaded_file_name, (h.uploaded_file IS NOT NULL) AS file_stored,"
				+ " h.financial_year, h.quarter, h.uploaded_at, h.uploaded_by, h.row_count,"
				+ " h.budget_teu, h.budget_revenue, h.budget_cost,"
				+ " (SELECT string_agg(c.quarter, ',' ORDER BY c.quarter) FROM cover c"
				+ "   WHERE c.budget_upload_id = h.budget_upload_id AND c.rn = 1) AS covered_quarters"
				+ " FROM mos_budget_upload_hdr h WHERE h.active = TRUE AND h.budget_kind = ? AND h.financial_year = ?"
				+ " ORDER BY CASE h.upload_type WHEN 'OPERATION' THEN 0 ELSE 1 END,"
				+ " CASE h.quarter WHEN 'FY' THEN '0' ELSE h.quarter END, h.uploaded_at";
		return jdbcTemplate.query(sql, new Object[] { kind, financialYear, kind, financialYear },
				new BeanPropertyRowMapper<MosBudgetStatus>(MosBudgetStatus.class));
	}

	/** The upload header (financial_year, quarter, budget_kind, upload_type, uploaded_file_name, uploaded_file), or null when the id is unknown. */
	public Map<String, Object> findUpload(int budgetUploadId) {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList("SELECT financial_year, quarter, budget_kind, upload_type, uploaded_file_name, uploaded_file"
				+ " FROM mos_budget_upload_hdr WHERE budget_upload_id = ?", budgetUploadId);
		return rows.isEmpty() ? null : rows.get(0);
	}

	public List<MosBudgetDetail> findDetailsByUpload(int budgetUploadId) {
		String sql = "SELECT financial_year, quarter, budget_month, service, cycle,"
				+ " source_voyage, report_voyage, budget_teu, budget_revenue, budget_cost"
				+ " FROM mos_budget_detail WHERE budget_upload_id = ?"
				+ " ORDER BY budget_detail_id";
		return jdbcTemplate.query(sql, new Object[] { budgetUploadId }, new BeanPropertyRowMapper<MosBudgetDetail>(MosBudgetDetail.class));
	}

	/** Soft delete: the quarter drops out of the export but the upload and its rows are kept for audit. */
	public int deactivateUpload(int budgetUploadId, String deletedBy) {
		return jdbcTemplate.update("UPDATE mos_budget_upload_hdr SET active = FALSE, superseded_at = CURRENT_TIMESTAMP,"
				+ " deleted_by = ?, deleted_at = CURRENT_TIMESTAMP"
				+ " WHERE budget_upload_id = ? AND active = TRUE", deletedBy, budgetUploadId);
	}

	/**
	 * Saves an operation upload of the plan for one quarter (Q1..Q4) or the full year ('FY'). A full-year upload
	 * supersedes every active operation upload of the plan and year; a quarterly one only the same quarter's.
	 */
	public void replaceOperationUpload(final String kind, final int financialYear, final String period, final String fileName,
			final byte[] fileContent, final String uploadedBy, final List<MosBudgetDetail> details) {
		BigDecimal totalTeu = BigDecimal.ZERO;
		BigDecimal totalRevenue = BigDecimal.ZERO;
		BigDecimal totalCost = BigDecimal.ZERO;
		for (MosBudgetDetail detail : details) {
			totalTeu = totalTeu.add(detail.getBudgetTeu());
			totalRevenue = totalRevenue.add(detail.getBudgetRevenue());
			totalCost = totalCost.add(detail.getBudgetCost());
		}

		final Integer uploadId = insertHeader(kind, MosBudgetUploadType.OPERATION, financialYear, period, null, fileName, fileContent, uploadedBy,
				details.size(), totalTeu, totalRevenue, totalCost);

		jdbcTemplate.batchUpdate("INSERT INTO mos_budget_detail"
				+ " (budget_upload_id, financial_year, quarter, budget_month, service, cycle, source_voyage, report_voyage,"
				+ " budget_teu, budget_revenue, budget_cost) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
				new BatchPreparedStatementSetter() {
					@Override
					public void setValues(PreparedStatement statement, int index) throws SQLException {
						MosBudgetDetail detail = details.get(index);
						statement.setInt(1, uploadId.intValue());
						statement.setInt(2, detail.getFinancialYear());
						statement.setString(3, detail.getQuarter());
						statement.setDate(4, detail.getBudgetMonth());
						statement.setString(5, detail.getService());
						statement.setString(6, detail.getCycle());
						statement.setString(7, detail.getSourceVoyage());
						statement.setString(8, detail.getReportVoyage());
						statement.setBigDecimal(9, detail.getBudgetTeu());
						statement.setBigDecimal(10, detail.getBudgetRevenue());
						statement.setBigDecimal(11, detail.getBudgetCost());
					}

					@Override
					public int getBatchSize() {
						return details.size();
					}
				});
	}

	/**
	 * Saves an admin cost upload for one quarter or the full year, with the same supersede rule as
	 * {@link #replaceOperationUpload}. {@code lineCount} is the number of account lines in the file.
	 */
	public void replaceAdminUpload(final String kind, final int financialYear, final String period, final String currencyCode,
			final String fileName, final byte[] fileContent, final String uploadedBy, final int lineCount, final List<MosBudgetAdminDetail> details) {
		BigDecimal totalUsd = BigDecimal.ZERO;
		for (MosBudgetAdminDetail detail : details) {
			totalUsd = totalUsd.add(detail.getAmountUsd());
		}

		final Integer uploadId = insertHeader(kind, MosBudgetUploadType.ADMIN, financialYear, period, currencyCode, fileName, fileContent,
				uploadedBy, lineCount, BigDecimal.ZERO, BigDecimal.ZERO, totalUsd);

		jdbcTemplate.batchUpdate("INSERT INTO mos_budget_admin_detail"
				+ " (budget_upload_id, financial_year, quarter, budget_month, account_code, account_name, amount_original, amount_usd)"
				+ " VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
				new BatchPreparedStatementSetter() {
					@Override
					public void setValues(PreparedStatement statement, int index) throws SQLException {
						MosBudgetAdminDetail detail = details.get(index);
						statement.setInt(1, uploadId.intValue());
						statement.setInt(2, detail.getFinancialYear());
						statement.setString(3, detail.getQuarter());
						statement.setDate(4, detail.getBudgetMonth());
						statement.setString(5, detail.getAccountCode());
						statement.setString(6, detail.getAccountName());
						statement.setBigDecimal(7, detail.getAmountOriginal());
						statement.setBigDecimal(8, detail.getAmountUsd());
					}

					@Override
					public int getBatchSize() {
						return details.size();
					}
				});
	}

	/** Supersedes the uploads the new one replaces, then inserts its header and returns the new id. */
	private Integer insertHeader(String kind, String uploadType, int financialYear, String period, String currencyCode, String fileName,
			byte[] fileContent, String uploadedBy, int rowCount, BigDecimal totalTeu, BigDecimal totalRevenue, BigDecimal totalCost) {
		if (MosBudgetUploadType.FULL_YEAR.equals(period)) {
			jdbcTemplate.update("UPDATE mos_budget_upload_hdr SET active = FALSE, superseded_at = CURRENT_TIMESTAMP"
					+ " WHERE active = TRUE AND budget_kind = ? AND upload_type = ? AND financial_year = ?", kind, uploadType, financialYear);
		} else {
			jdbcTemplate.update("UPDATE mos_budget_upload_hdr SET active = FALSE, superseded_at = CURRENT_TIMESTAMP"
					+ " WHERE active = TRUE AND budget_kind = ? AND upload_type = ? AND financial_year = ? AND quarter = ?",
					kind, uploadType, financialYear, period);
		}
		return jdbcTemplate.queryForObject("INSERT INTO mos_budget_upload_hdr"
				+ " (budget_kind, upload_type, financial_year, quarter, currency_code, uploaded_file_name, uploaded_file, uploaded_by, row_count,"
				+ " budget_teu, budget_revenue, budget_cost)"
				+ " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING budget_upload_id", new Object[] { kind, uploadType, financialYear, period,
						currencyCode, fileName, fileContent, uploadedBy, rowCount, totalTeu, totalRevenue, totalCost }, Integer.class);
	}
}
