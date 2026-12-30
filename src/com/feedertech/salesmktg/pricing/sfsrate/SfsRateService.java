package com.feedertech.salesmktg.pricing.sfsrate;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

public interface SfsRateService {

	SfsRateResultBean getList(SfsRateBean filter);

	SfsRateResultBean getSfsRate(String sfsNo);

	SfsRateResultBean save(SfsRateBean bean) throws Exception;

	SfsRateResultBean update(SfsRateBean bean) throws Exception;

	SfsRateResultBean delete(String sfsNo) throws Exception;

	SfsRateResultBean deletePortPair(String sfsNo, long sppId) throws Exception;

	/** Master data for the add/edit screen: ports, customers and surcharge heads. */
	SfsRateResultBean getMasterData();

	/**
	 * The SFS floor rates that apply to one CRR line. {@code lSfsRateBean} is
	 * empty when the customer has no rate filed for that port pair and window.
	 */
	SfsRateResultBean getRateForCrr(String mloCode, String pol, String pod, String sector, String validFrom, String validTill);

	/**
	 * Compares the rates entered on a CRR line against the customer's filed SFS
	 * floor. An empty list means the line may be saved.
	 */
	List<SfsRateViolationBean> checkFloor(String mloCode, String pol, String pod, String sector, String validFrom,
			String validTill, List<Map<String, Object>> enteredRows, int rowNo);

	/**
	 * Reads a vertical SFS Rate spreadsheet and creates the rate sheets in it.
	 * Nothing is written unless every row passes, so a rejected file leaves the
	 * database exactly as it was.
	 */
	SfsRateResultBean uploadFile(MultipartFile file, String ipAddress);

	/** Convenience wrapper for the CRR screens: one call, one result bean. */
	SfsRateResultBean checkCrrRates(SfsRateCheckBean bean);
}
