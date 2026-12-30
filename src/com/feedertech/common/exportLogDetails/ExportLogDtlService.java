package com.feedertech.common.exportLogDetails;

import java.util.List;

public interface ExportLogDtlService {

	public List<ExportLogDtlBean> getList(int limit, int offset);

	public List<ExportLogDtlBean> searchQuoation(ExportLogDtlBean exportlogbean);

	public List<ExportLogDtlBean> gllist(ExportLogDtlBean exportbean);

	

}
