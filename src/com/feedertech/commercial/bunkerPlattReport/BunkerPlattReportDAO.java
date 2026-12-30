package com.feedertech.commercial.bunkerPlattReport;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface BunkerPlattReportDAO {
	List<BunkerPlattReportBean> getList(BunkerPlattReportBean list) throws CustomException;

}
