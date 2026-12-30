package com.feedertech.operations.vesselreport.mosbudget;

import java.io.OutputStream;
import java.util.List;

/**
 * MOS Budget vs Actual and MOS Projection vs Actual: the same screen, files and rules for two plans.
 * {@code kind} is the plan: BUDGET or PROJECTION ({@link MosBudgetUploadType}).
 */
public interface MosBudgetService {

	/** {@code uploadType} OPERATION or ADMIN; {@code period} Q1..Q4 or FY (full year). */
	void upload(String kind, String uploadType, int financialYear, String period, String fileName, byte[] content, String uploadedBy)
			throws Exception;

	/** The plan (BUDGET or PROJECTION) of an upload, or null when the id is unknown. */
	String getUploadKind(int budgetUploadId);

	MosBudgetUploadedFile getUploadedFile(int budgetUploadId) throws Exception;

	void deleteUpload(int budgetUploadId, String deletedBy);

	List<MosBudgetStatus> getUploadStatus(String kind, int financialYear);

	void writeUploadTemplate(String kind, OutputStream outputStream) throws Exception;

	/** The single-sheet HR & Admin layout for the year, in AED. */
	void writeAdminTemplate(String kind, int financialYear, OutputStream outputStream) throws Exception;

	void writeBudgetVsActualExport(String kind, int financialYear, OutputStream outputStream) throws Exception;

	MosBudgetChartData getChartData(String kind, int financialYear);
}
