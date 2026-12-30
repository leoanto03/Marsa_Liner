package com.feedertech.salesmktg.preliminaryanalysis;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class AuditTrailReportServiceImpl implements AuditTrailReportService{

	@Autowired
	AuditTrailReportDAO auditreportdao;

	

	@Override
	public List<AuditTrailReportBean> getExceldetail(AuditTrailReportBean bean) {
		// TODO Auto-generated method stub
		return auditreportdao.getExceldetail(bean);
	}
	
	
	
}
