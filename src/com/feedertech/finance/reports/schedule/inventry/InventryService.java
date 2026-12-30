package com.feedertech.finance.reports.schedule.inventry;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface InventryService {

	List<InventryBean> getInventryList(String vesselCode) throws CustomException;

}
