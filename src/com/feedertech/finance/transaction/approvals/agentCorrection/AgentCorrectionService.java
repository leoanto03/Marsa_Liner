package com.feedertech.finance.transaction.approvals.agentCorrection;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.master.user.UserMasterBean;

public interface AgentCorrectionService {

	public List<AgentCorrectionBean> getList();
	public List<AgentCorrectionBean> getList1(AgentCorrectionBean agentCorrectionBean);
	
	List<UserMasterBean> getUserList(String department, String claimId) throws Exception;
	
	public AgentCorrectionResultBean getUserDetail(String mail);
	
	public AgentCorrectionResultBean getUserDetaill(String mail, String level);

	
	public AgentCorrectionResultBean save(AgentCorrectionBean agentCorrectionBean,HttpServletRequest request);
	
	
	public AgentCorrectionResultBean sendMail(AgentCorrectionBean agentCorrectionBean,HttpServletRequest request);
	
	public AgentCorrectionResultBean sendMaill1(AgentCorrectionBean agentCorrectionBean,HttpServletRequest request);
	
	public AgentCorrectionResultBean sendMaill2(AgentCorrectionBean agentCorrectionBean,HttpServletRequest request);

	public AgentCorrectionResultBean view(Integer agentCorrectionId);

	public AgentCorrectionResultBean approveLevel1(Integer agentCorrectionId,HttpServletRequest request);
	
	public AgentCorrectionResultBean rejectLevel1(Integer agentCorrectionId,HttpServletRequest request);

	public AgentCorrectionResultBean approveLevel2(Integer agentCorrectionId,HttpServletRequest request);
	
	public AgentCorrectionResultBean rejectLevel2(Integer agentCorrectionId,HttpServletRequest request);
	
	public AgentCorrectionResultBean getApproverName(Integer agentCorrectionId);
	
	boolean update(AgentCorrectionBean objSOACustomerBean);
	
	boolean updatelevel1(AgentCorrectionBean objSOACustomerBean);
	
	boolean updatelevel2(AgentCorrectionBean objSOACustomerBean);

	public List<SelectivityBean> getCompanyList();

	public List<SelectivityBean> departmentList();
	
	public List<SelectivityBean> getEmpDtl(String empId, String department);
	
	public List<SelectivityBean> agentList();
	
	public List<SelectivityBean> agentList1();
	
	public AgentCorrectionResultBean insertFiles(Integer agentCorrectionId, String filepath);

	public AgentCorrectionResultBean updateAC(AgentCorrectionBean objChequeDepositCollectionBean);
	
	public AgentCorrectionResultBean getmax();

	public AgentCorrectionResultBean approveLevelManual(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request);

	public AgentCorrectionResultBean rejectLevelManual(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request);

	public AgentCorrectionResultBean approveLevel2(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request);

	public AgentCorrectionResultBean rejectLevel2(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request);
	
	public AgentCorrectionResultBean insertFilescorrection(String id, List<String>  filename,String  path);
	
	public void updateFiles(String truckId, List<String>  filename,String  path,List<String> filepaths);
	
	public void updateFilesl1(String truckId, List<String>  filename,String  path,List<String> filepaths);
	
	public void updateFilesl2(String truckId, List<String>  filename,String  path,List<String> filepaths);
	
	boolean excellExport(AgentCorrectionResultBean objAgentCorrectionResultBean, AgentCorrectionBean objAgentCorrectionBean, String pdfFile) throws Exception;

	

	public List getMailList(String department);
	
	public String getDepMailId(String string);
	List<UserMasterBean> getUserList1(String department) throws Exception;
	public List<SelectivityBean> departmentList1();
	public List<PurchaseInvoiceListBean> getSupplierCur(String supplierCode) throws Exception;
//	public List<AgentCorrectionBean> getPort(String supplierCode,String voyageCode);
	public List<AgentCorrectionBean> getPort();

	public List<SelectivityBean> getAccountListDrpDwn() throws Exception;
	public List<SelectivityBean> getSubAccountListDrpDwn() throws Exception;
	public List<SelectivityBean> getAgentList(String companyCode);
	
	public List<AgentCorrectionBean> getFinanceUserList() throws CustomException;

	public void claimFilesDeleteExists(int agentCorrctionId);
	
	public List<SelectivityBean> getVesselList(String companyCode);
	
	List<AgentCorrectionBean> filterSearchText(String searchText);
	
	public void deleteClaim(String agentCorrectionId);


}
