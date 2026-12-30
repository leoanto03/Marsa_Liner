package com.feedertech.finance.controlscreen.coastalCommission;

import java.util.List;

public interface CoastalCommissionService {

	List<CoastalCommissionBean> getCoastalCommissionList(int limit, int offset) throws Exception;

	public CoastalCommissionResultBean getVesselList();

	public List<CoastalCommissionBean> getVoyageList(String vessel);

	public List<CoastalCommissionBean> getPortList(String voyage);

	public CoastalCommissionResultBean getProvisionAmount(CoastalCommissionBean objCoastalCommissionBean) throws Exception;

	List<CoastalCommissionBean> getProvisionAmountList(CoastalCommissionBean objCoastalCommissionBean);

	public CoastalCommissionResultBean approveProvisionAmountForDirectGI(CoastalCommissionBean objCoastalCommissionBean) throws Exception;

	public CoastalCommissionResultBean approveProvisionAmountForDraftGI(CoastalCommissionBean objCoastalCommissionBean) throws Exception;

	public void insertFiles(String quotationNumber, String filename, String path);

	List<CoastalCommissionBean> getCoastalCommissionView(String invoiceNo) throws Exception;
	
	public void insertFilesGI(String giInvNo, String filename, String path);

}
