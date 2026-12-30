package com.feedertech.finance.reports.schedule.inventry;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface InventryDAO {
	// List<InventryBean> getInventryList(int limit, int offset) throws
	// Exception;

	List<InventryBean> getInventryList(String vesselCode) throws CustomException;

}
