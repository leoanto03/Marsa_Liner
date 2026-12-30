package com.feedertech.master.port;

import java.io.Serializable;

/**
 * Outcome of a single statement executed by the Query Editor.
 *
 * A Query Editor submission may contain several statements separated by ';'. One
 * of these beans is produced per statement so the UI can show, for each of them,
 * what kind of statement it was, how many rows it touched and whether it failed.
 */
public class SqlExecResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 1-based position of the statement within the submitted script. */
	private int sequence;

	/** SELECT, INSERT, UPDATE, DELETE, ALTER, CREATE, DROP, TRUNCATE ... */
	private String statementType;

	/** Abbreviated statement text, for display in the status list. */
	private String sql;

	/** Rows returned, for statements that produce a result set. */
	private int rowCount;

	/** Rows affected, for INSERT / UPDATE / DELETE. -1 when not applicable. */
	private int rowsAffected = -1;

	private long elapsedMs;

	private boolean success;

	/** Populated only when success is false. */
	private String message;

	public int getSequence() {
		return sequence;
	}

	public void setSequence(int sequence) {
		this.sequence = sequence;
	}

	public String getStatementType() {
		return statementType;
	}

	public void setStatementType(String statementType) {
		this.statementType = statementType;
	}

	public String getSql() {
		return sql;
	}

	public void setSql(String sql) {
		this.sql = sql;
	}

	public int getRowCount() {
		return rowCount;
	}

	public void setRowCount(int rowCount) {
		this.rowCount = rowCount;
	}

	public int getRowsAffected() {
		return rowsAffected;
	}

	public void setRowsAffected(int rowsAffected) {
		this.rowsAffected = rowsAffected;
	}

	public long getElapsedMs() {
		return elapsedMs;
	}

	public void setElapsedMs(long elapsedMs) {
		this.elapsedMs = elapsedMs;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
