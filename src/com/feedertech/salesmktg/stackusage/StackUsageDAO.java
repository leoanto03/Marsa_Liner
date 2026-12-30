package com.feedertech.salesmktg.stackusage;

import java.util.List;
import java.util.Map;

import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadDtlBean;

public interface StackUsageDAO {

	List<StackUsageBean> viewData(int limit, int offset) throws Exception;

	public boolean addStackUsage(StackUsageBean objCurrencyBean, String userId) throws Exception;
	


	List getCustomerList();

	StackUsageBean editStackUsage(String stackCostId);

	boolean updateStackUsage(StackUsageBean bean, String userId);

	boolean delete(String stackCostId);

	public List<StackUsageBean> getStackData(String stackusageId) throws Exception;
	
	public List<StackUsageBean> getContainerDetailsdelete(String stackusageId) throws Exception;

	
	
	
	public List<StackUtilizationReportBean> stackUtilization(StackUsageBean bean);

	 List<StackVsInvoiceBean> stackVsInvoice(StackUsageBean bean);
	 
	 public List<StackUsageBean> search(StackUsageBean bean);

	boolean closestack(List<StackUsageBean> lbean);

	List<StackUsageBean> editCurrvoyage(String stackusageid);
	public boolean updateCurrDetails(List<StackUsageBean> lbean);
	public boolean approveDetails(List<StackUsageBean> lbean);

	boolean updateconLoad(StackUsageBean bean);
	public boolean updateuploadLoad(StackUsageBean lbean);
	public String sendMail(String stackusage,String reason);

	boolean reverseapproveDetails(List<StackUsageBean> getlStackUsageBean);
	
	public String checkshipmentTerm(String stackusageid);
	
	public String getstackusageId(String containerId);
	public String getstackusageId_approve_status(String containerId,String rotation);
	public String getstackusageId_approve_status1(String containerId,String rotation);

	public boolean updateList(StackUsageBean lbean);
	public List<StackUsageBean> getApprovalStackData(String stackusageId) throws Exception;

	StackUsageResultBean autoapproval();
	
	public StackUsageBean getCATDLHDR(String stackusageId);
	
	public List<TransDischargeLoadDtlBean> getCATDLList (String stackusageId);
	
	StackUsageResultBean stckCorrectionRequest( StackUsageResultBean rsltBean);
	
	StackUsageResultBean viewStCorrectionApprove(String stackusageId);
	
	StackUsageResultBean stckCorrectionApprove(StackUsageResultBean rsltBean,UserDetail usrDtl);
	
	StackUsageResultBean stckCorrectionReject(StackUsageResultBean rsltBean);
	
	Boolean oldTdlRev(StackUsageResultBean rsltBean,UserDetail usrDtl);
	
	Boolean oldStackRev(StackUsageResultBean rsltBean,UserDetail usrDtl);
	
	List<Map<String, Object>> getTdlCntMoves();
	
	List<Map<String, Object>> getTdlCntMovesSummary();

	List<Map<String, Object>> getTdlOnlyList();

	List<Map<String, Object>> getCmOnlyList();

	List<Map<String, Object>> getVslMisMatchList();

	List<Map<String, Object>> getCntrTypMisMatchList();

	List<Map<String, Object>> getWghtMisMatchList();
	
	
	List<Map<String, Object>> getLoadTdlCntMoves();
	
	List<Map<String, Object>> getLoadTdlCntMovesSummary();

	List<Map<String, Object>> getLoadTdlOnlyList();

	List<Map<String, Object>> getLoadCmOnlyList();

	List<Map<String, Object>> getLoadVslMisMatchList();

	List<Map<String, Object>> getLoadCntrTypMisMatchList();

	List<Map<String, Object>> getLoadWghtMisMatchList();
	
	public StackUsageResultBean deleteContainerInStackUsage(List<StackUsageBean> bean) ;
	
	List<StackUsageBean> getPortNameList();
	
	//TGX start//
	List<Map<String, Object>> getTgxTdlCntMoves();
	
	List<Map<String, Object>> getTgxTdlOnlyList();

	List<Map<String, Object>> getTgxCmOnlyList();

	List<Map<String, Object>> getTgxVslMisMatchList();

	List<Map<String, Object>> getTgxCntrTypMisMatchList();

	List<Map<String, Object>> getTgxWghtMisMatchList();
	
	List<Map<String, Object>> getTgxTdlCntMovesSummary();
	
	StackUsageResultBean tgxdiscr();
	
	//TGX end//
	
	//TASS start//
		List<Map<String, Object>> getTassTdlCntMoves();
		
		List<Map<String, Object>> getTassTdlOnlyList();

		List<Map<String, Object>> getTassCmOnlyList();

		List<Map<String, Object>> getTassVslMisMatchList();

		List<Map<String, Object>> getTassCntrTypMisMatchList();

		List<Map<String, Object>> getTassWghtMisMatchList();
		
		List<Map<String, Object>> getTassTdlCntMovesSummary();
		
		StackUsageResultBean tassdiscr();
		
		//TASS end//	
}
