package com.feedertech.finance.transaction.pendingBL;

import java.io.IOException;
import java.util.List;

public interface PendingBlService {

	public List<PendingBlResultBean> getServiceList();

	public PendingBlResultBean getVoyageList(String vesselId);

	public PendingBlResultBean getPortList(String voyageId);

	public List<PendingBlResultBean> getVesselList();

	public List<PendingBlResultBean> getCompanyList();

	public List<PendingBlResultBean> getSlotList();

	public PendingBlResultBean getViewPendingBLSummary(PendingBLBeanDTO objPendingBLBeanDTO);
	
	public PendingBlResultBean getViewPendingBLSearchSummary(PendingBLBeanDTO objPendingBLBeanDTO);

	
	public List<PendingBLBean> getBlNo(String blno);

	
	public PendingBlResultBean getViewPendingPHCSummary(PendingBLBeanDTO objPendingBLBeanDTO);
	
	public PendingBLBeanDTO generateExcelReport(PendingBLBeanDTO objPendingBLBeanDTO, String path);

	public String generateExcelTobeInvoice(PendingBLBeanDTO objPendingBLBeanDTO,String path);
	
	public String  generateExcelTobeInvoicePHC(PendingBLBeanDTO objPendingBLBeanDTO,String path) throws IOException, Exception;
	
	public boolean updatePendingBL(List<PendingBLBean> updatePendingBlList);
	public PendingBlResultBean getViewPendingBLSearchSummaryNewFn(PendingBLBeanDTO objPendingBLBeanDTO);



}
