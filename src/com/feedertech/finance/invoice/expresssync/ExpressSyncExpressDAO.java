package com.feedertech.finance.invoice.expresssync;

import java.sql.SQLException;

import javax.annotation.PostConstruct;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionTemplate;

import com.feedertech.common.util.CustomException;

/**
 * The only door to the Express database: the sync functions, on their own data source (resources/spring/dbconfig.xml,
 * bean expressSyncDataSource, looked up on first use so Ocean starts without it). The Express user ocean_sync_app may
 * only run these three functions. Every call is its own committed transaction: one document, all or nothing.
 *
 * The template and the transaction manager are deliberately not Spring beans: a second JdbcTemplate or transaction
 * manager bean would make existing Ocean fields that are autowired by type ambiguous and stop the application.
 */
@Repository
public class ExpressSyncExpressDAO {

	private static final Logger LOGGER = LoggerFactory.getLogger(ExpressSyncExpressDAO.class);

	static final String NOT_CONFIGURED = "The Express connection is not set up on this server: add the resource jdbc/EXPRESSsyncdatasource "
			+ "to context.xml (see the Express sync notes).";

	@Autowired
	@Qualifier("expressSyncDataSource")
	private DataSource expressSyncDataSource;

	private NamedParameterJdbcTemplate express;
	private TransactionTemplate transaction;

	@PostConstruct
	void init() {
		express = new NamedParameterJdbcTemplate(expressSyncDataSource);
		transaction = new TransactionTemplate(new DataSourceTransactionManager(expressSyncDataSource));
		transaction.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRES_NEW);
		transaction.setTimeout(120);
	}

	String status(String invoiceNo) throws CustomException {
		return call(ExpressSyncQueryUtil.EXPRESS_STATUS, new MapSqlParameterSource("invoiceNo", invoiceNo));
	}

	String syncInvoice(String payload) throws CustomException {
		return call(ExpressSyncQueryUtil.EXPRESS_SYNC_INVOICE, new MapSqlParameterSource("payload", payload));
	}

	String syncCreditNote(String payload) throws CustomException {
		return call(ExpressSyncQueryUtil.EXPRESS_SYNC_CREDIT_NOTE, new MapSqlParameterSource("payload", payload));
	}

	private String call(final String sql, final MapSqlParameterSource params) throws CustomException {
		try {
			return transaction.execute(new TransactionCallback<String>() {
				@Override
				public String doInTransaction(TransactionStatus status) {
					return express.queryForObject(sql, params, String.class);
				}
			});
		} catch (RuntimeException e) {
			LOGGER.error("Express sync: the Express database call failed", e);
			throw new CustomException(describe(e));
		}
	}

	/** A reason the person at the screen can act on. */
	static String describe(Throwable error) {
		Throwable root = error;
		for (Throwable t = error; t != null; t = t.getCause()) {
			root = t;
			if (t instanceof NamingException) {
				return NOT_CONFIGURED;
			}
			if (t instanceof SQLException) {
				String state = ((SQLException) t).getSQLState() == null ? "" : ((SQLException) t).getSQLState();
				if (state.startsWith("28")) {
					return "Express refused the sign-in of the sync user: check its password in context.xml and the pg_hba.conf of the Express server.";
				}
				if ("42883".equals(state)) {
					return "The Express sync script has not been run on the Express database.";
				}
				if ("42501".equals(state)) {
					return "The sync user has no right to do this on Express: run the Express sync script again.";
				}
				if ("3D000".equals(state)) {
					// 24-Dec-2026: the server's own text names the database that was asked for (FATAL: database "x" does not exist)
					return "The Express database named in context.xml does not exist on the Express server (" + t.getMessage() + "). Put the real name of the Express database in the url of jdbc/EXPRESSsyncdatasource.";
				}
				if (state.startsWith("08")) {
					return "Cannot reach the Express database: " + t.getMessage();
				}
				return "Express database error: " + t.getMessage();
			}
		}
		return "Cannot reach the Express database: " + root.getMessage();
	}
}
