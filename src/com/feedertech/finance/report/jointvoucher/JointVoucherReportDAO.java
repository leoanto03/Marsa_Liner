package com.feedertech.finance.report.jointvoucher;

import java.util.List;
import java.util.Map;

public interface JointVoucherReportDAO {
	public List<Map<String, Object>> portDetails(JointVoucherReportBean ibean);
	public List<Map<String, Object>> voyageslotDetails(JointVoucherReportBean ibean);
	public List<Map<String, Object>> voyageDetails(JointVoucherReportBean ibean);
	public List<Map<String, Object>> portCost(String voyage) ;
	public List<Map<String, Object>> cashflowDetails(JointVoucherReportBean ibean);
	public JointVoucherReportResultBean jvallocation(String voyage,double total,String jvDate);
	public List<Map<String, Object>> othercostDetail() ;
	
	public Map<String, Double> othercostCharges(String voyage);
	public List   jvallocationExcel(String voyage);
	
	}
