package com.feedertech.salesmktg.pricing.sfsrate;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface SfsRateDAO {

	List<SfsRateBean> getList(SfsRateBean filter);

	SfsRateBean getSfsRate(String sfsNo);

	String saveSfsRate(SfsRateBean bean) throws Exception;

	String updateSfsRate(SfsRateBean bean) throws Exception;

	boolean deleteSfsRate(String sfsNo) throws Exception;

	boolean deletePortPair(String sfsNo, long sppId) throws Exception;

	/** Duplicate guard: same customer, same port pair, overlapping validity. */
	int countOverlappingPortPair(String sfsNo, String mloCode, String pol, String pod, String sector, String validFrom, String validTill);

	/**
	 * The rate sheet leg that applies to a CRR line, or {@code null} when the
	 * customer has no SFS rate filed for that port pair and window.
	 */
	SfsRatePortPairBean getRateForCrr(String mloCode, String pol, String pod, String sector, String validFrom, String validTill);

	SfsRatePortPairBean getRateForDate(String mloCode, String pol, String pod, String sector, String effectiveDate);

	List<SelectivityBean> getPortList();

	List<SelectivityBean> getMloList();

	List<SelectivityBean> getSectorList();

	List<String> getSurchargeList();

	/** Resolves an mlo_code from a customer code or short name; null if unknown. */
	String findMloCode(String customer);

	boolean portExists(String port);

	boolean sectorExists(String sector);

	boolean surchargeExists(String surName);

	void saveUploadLog(String fileName, String ipAddress, int rowCount, int sheetCount, String status, String remarks);
}
