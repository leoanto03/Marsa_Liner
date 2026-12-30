package com.feedertech.salesmktg.stackusage;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadDtlBean;

public interface StackUsageService {

	List<StackUsageBean> viewData(int limit, int offset) throws Exception;

	public boolean save(StackUsageBean bean, String userId) throws Exception;

	List getcustomerList();

	StackUsageBean editStackUsage(String stackCostId);

	public boolean update(StackUsageBean bean, String userId);

	boolean delete(String stackCostId);

	public List<StackUsageBean> getStackData(String stackusageId) throws Exception;
	
	public List<StackUsageBean> getContainerDetailsdelete(String stackusageId) throws Exception;

	
	
	
	public void excellexport(StackUsageBean bean,String filepath) ;

	void stackvsinvoiceexcel(StackUsageBean objWholeData, String exportFilesPath);
	
	public List<StackUsageBean> search(StackUsageBean bean);

	boolean closestack(List<StackUsageBean> lbean);

	List<StackUsageBean> editCurrvoyage(String stackusageid);
	public boolean updateCurrDetails(List<StackUsageBean> lbean);
	public boolean approveDetails(List<StackUsageBean> lbean);

	boolean updateconLoad(StackUsageBean bean);
	
	public void excelcontainerdetail(String objWholeData, String filepath, String fileNme);
	
	public String uploadFile(MultipartFile file,String objWholeData);

	public String sendMail(String stackusage,String reason);

	boolean reverseapproveDetails(List<StackUsageBean> getlStackUsageBean);
	
	public String uploadlistfile(MultipartFile file);
	
	public List<StackUsageBean> getApprovalStackData(String stackusageId) throws Exception;

	StackUsageResultBean autoapproval();
	
	StackUsageResultBean tgxdiscr();
	
	public StackUsageBean getCATDLHDR (String stackusageId);
	
	public List<TransDischargeLoadDtlBean> getCATDLList (String stackusageId);
	
	StackUsageResultBean stckCorrectionRequest( StackUsageResultBean rsltBean);
	
	StackUsageResultBean viewStCorrectionApprove( String stackusageId);
	
	StackUsageResultBean stckCorrectionApprove( StackUsageResultBean rsltBean);
	
	StackUsageResultBean stckCorrectionReject( StackUsageResultBean rsltBean);
	
	public StackUsageResultBean deleteContainerInStackUsage(List<StackUsageBean> bean) ;
	
	List<StackUsageBean> getPortNameList();

	StackUsageResultBean tassdiscr();

}
