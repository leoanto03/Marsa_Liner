package com.feedertech.finance.transaction.pendingBL;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.feedertech.finance.invoice.phcinvoicenew.PHCFilterBean;
import com.feedertech.finance.phcinvoice.PHCInvoiceBeanNew;

public interface PendingBLDao {

	public List<PendingBlResultBean> getServiceList();

	public PendingBlResultBean getVoyageList(String vesselId);

	public PendingBlResultBean getPortList(String voyageId);

	public List<PendingBlResultBean> getVesselList();

	public List<PendingBlResultBean> getCompanyList();

	public List<PendingBlResultBean> getSlotList();

	public PendingBlResultBean getViewPendingBLSummary(PendingBLBeanDTO objPendingBLBeanDTO);
	
	public PendingBlResultBean getViewPendingBLSearchSummary(PendingBLBeanDTO objPendingBLBeanDTO);

	public PendingBlResultBean getViewPendingBLSearchSummaryNewFn(PendingBLBeanDTO objPendingBLBeanDTO);

	public PendingBlResultBean getViewPendingPHCSummary(PendingBLBeanDTO objPendingBLBeanDTO);
	
	public PendingBLBeanDTO generateExcelReport(PendingBLBeanDTO objPendingBLBeanDTO, String path);

	public String generateExcelTobeInvoice(PendingBLBeanDTO objPendingBLBeanDTO,String path) throws SQLException;
	
	public String  generateExcelTobeInvoicePHC(List<PHCInvoiceBeanNew> dataList,String path) throws IOException, Exception;

	public List<PHCFilterBean> getPHCVoyageList(PendingBLBeanDTO bean,String type);

	public boolean updatePendingBL(List<PendingBLBean> updatePendingBlList);
	public List<PendingBLBean> getBlNo(String blno);


}
