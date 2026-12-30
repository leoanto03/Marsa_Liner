package com.feedertech.common.exportLogDetails;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ExportLogDtlServiceImpl implements ExportLogDtlService {

	@Autowired
	ExportLogDtlDAO exportlogdtldao;

	@Override
	public List<ExportLogDtlBean> getList(int limit, int offset) {

		return exportlogdtldao.getlist(limit, offset);
	}

	@Override
	public List<ExportLogDtlBean> searchQuoation(ExportLogDtlBean exportlogbean) {
		
		return exportlogdtldao.searchQuoation(exportlogbean);
	}

	@Override
	public List<ExportLogDtlBean> gllist(ExportLogDtlBean exportbean) {
		
		return exportlogdtldao.gllist(exportbean);
	}
	
	

	
}
