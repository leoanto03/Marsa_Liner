package com.feedertech.reports.finance.receivableAgewise;

import java.util.ArrayList;
import java.util.List;

public interface ReceivableAgewiseDao {

	List<ReceivableAgewiseBean> getReceivableAgewiseHdr(ReceivableAgewiseBean objReceivableAgewiseBean);
	
	List<ReceivableAgewiseBean> getReceivableAgewiseHdrPayer(ReceivableAgewiseBean objReceivableAgewiseBean);
	
	List<ReceivableAgewiseBean> getReceivableAgewiseUMQOtherServiceHdrPayer(ReceivableAgewiseBean objReceivableAgewiseBean);
	
	List<ReceivableAgewiseBean> getArAgewiseDtl(ReceivableAgewiseBean objReceivableAgewiseBean);

	List<ReceivableAgewiseBean> getAccountReceivableList(ReceivableAgewiseBean objReceivableAgewiseBean);

	ReceivableAgewiseResultBean saveReceivableForeCasting(ReceivableAgewiseResultBean agewiseResultBean);
	
	 List<ReceivableAgewiseBean> getArAgewiseHdrForEntry(ReceivableAgewiseBean objReceivableAgewiseBean);
	 
	 List<ReceivableAgewiseBean> getArAgewiseHdrForEntryProject(ReceivableAgewiseBean objReceivableAgewiseBean);

	 
		List<ReceivableAgewiseBean> getReceivableAgewiseHdrPayerAdrian(ReceivableAgewiseBean objReceivableAgewiseBean);

		List<ReceivableAgewiseBean> getReceivableAgewiseHdrPayertrade(ReceivableAgewiseBean objReceivableAgewiseBean);


	void upload(ArrayList<ReceivableAgewiseBean> agewiseResultBean);

	List<ReceivableAgewiseBean> getReceivableAgewiseHdrFormat3(ReceivableAgewiseBean objReceivableAgewiseBean);

	List<ReceivableAgewiseBean> getConsolidatedCustomerAgewiseList(ReceivableAgewiseBean objReceivableAgewiseBean);
	
	List<ReceivableAgewiseBean> getConsolidatedPayerGroupAgewiseList(ReceivableAgewiseBean objReceivableAgewiseBean);
	
	List<ReceivableAgewiseBean> getConsolidatedCustomerOutstandAgewiseList(ReceivableAgewiseBean objReceivableAgewiseBean);

	List<ReceivableAgewiseBean> getPayerGroupList();

	boolean getCheckAgentCountry();

	ReceivableAgewiseResultBean getPayerSoaBreakup(ReceivableAgewiseBean bean);

}
