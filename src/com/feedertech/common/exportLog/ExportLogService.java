package com.feedertech.common.exportLog;

import com.feedertech.common.util.CustomException;

public interface ExportLogService {

	ExportLogBean InsertExportLog(ExportLogBean logbean) throws CustomException;

}
