package com.feedertech.commercial.bunkerRequest;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.common.util.CustomException;

public interface BunkerRequestService {
	public List<BunkerRequestBean> getBunkerRequestList() throws CustomException;
	
	public List<BunkerRequestBean> getBunkerRequestConfirmList() throws CustomException;


	public List getVessel();

	public String getFlag(String vesselId);

	public boolean checkETDofPort(String voyage, String port, String requiredDateFrom);

	public List getVoyage();

	public BunkerRequestResultBean getPortList();

	public BunkerRequestBean saveRequest(BunkerRequestBean objRequestBean, String userId, String companyCode, HttpServletRequest request)
			throws CustomException;

	public BunkerRequestBean editdata(String requestid) throws CustomException;

	public BunkerRequestResultBean getVesselList(String formCode) throws Exception;

	public BunkerRequestResultBean getVoyageList(String vesselCode) throws Exception;

	public boolean updateData(BunkerRequestBean objRequestBean, String userId, String companyCode) throws Exception;

	public boolean deleteData(String requestid) throws Exception;

	public boolean approveBunker(String requestid, String userId, String companyCode) throws Exception;

	public boolean unlockBunker(String requestid) throws Exception;

	public String generateExcelReport(BunkerRequestBean objRequestBean, String path, String number) throws IOException;

	public String approveBunkerMail(String requestid);

	public boolean approveBunkerRow(String requestid) throws Exception;
	
	public String generateBunkerDueReport(BunkerRequestBean objRequestBean, String exportFilesPath);
	
	public BunkerRequestResultBean sendBunekrDueMail(BunkerRequestBean objRequestBean);

	public String generateBunkerDueReportNew(BunkerRequestBean objRequestBean, String exportFilesPath);
	
	public String generatePaidSuppliedReport(BunkerRequestBean objRequestBean, String exportFilesPath);

	public BunkerRequestBean saveBunkerROB(BunkerRequestBean objRequestBean, String userId, HttpServletRequest request);

	public List<BunkerRequestBean> getbunkerRobEntrylist();

	public BunkerRequestResultBean getLastPort(String voyage);

	public BunkerRequestBean bunkerRObEdit(String requestid);

	public BunkerRequestBean updateBunkerROB(BunkerRequestBean objRequestBean, String userId, HttpServletRequest request);

	public boolean deleteBunkerRob(String requestid);

	public boolean sendPriceEnquiry(BunkerRequestBean bean) throws Exception;

}
