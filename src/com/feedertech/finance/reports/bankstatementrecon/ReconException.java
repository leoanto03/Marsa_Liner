package com.feedertech.finance.reports.bankstatementrecon;

/** A problem the user can fix; its message is shown on the screen. */
public class ReconException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public ReconException(String message) {
		super(message);
	}
}
