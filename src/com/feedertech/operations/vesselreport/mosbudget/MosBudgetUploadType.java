package com.feedertech.operations.vesselreport.mosbudget;

/** Upload types and the full-year period code of mos_budget_upload_hdr. */
public final class MosBudgetUploadType {

	/** The voyage budget template: TEU, revenue and operation cost per source voyage per month. */
	public static final String OPERATION = "OPERATION";
	/** The HR & Admin monthly budget: one amount per GL account per month. */
	public static final String ADMIN = "ADMIN";
	/** Period code of an upload that covers January to December. */
	public static final String FULL_YEAR = "FY";
	/** The plan an upload belongs to (mos_budget_upload_hdr.budget_kind): the MOS Budget vs Actual screen... */
	public static final String BUDGET = "BUDGET";
	/** ...or the MOS Projection vs Actual screen. */
	public static final String PROJECTION = "PROJECTION";

	/** The plan, validated; anything else is refused. */
	public static String validKind(String kind) {
		if (!BUDGET.equals(kind) && !PROJECTION.equals(kind)) {
			throw new IllegalArgumentException("Unknown plan: must be BUDGET or PROJECTION.");
		}
		return kind;
	}

	/** The plan's word on screens and in files: "Budget" or "Projection". */
	public static String word(String kind) {
		return PROJECTION.equals(kind) ? "Projection" : "Budget";
	}

	/**
	 * True when the plan is kept by quarter rather than by month: a projection carries one figure per quarter
	 * and is compared with the actuals of that whole quarter. The budget stays monthly.
	 */
	public static boolean isQuarterly(String kind) {
		return PROJECTION.equals(kind);
	}

	private MosBudgetUploadType() {
	}
}
