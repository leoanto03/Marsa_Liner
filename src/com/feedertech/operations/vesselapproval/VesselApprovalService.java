package com.feedertech.operations.vesselapproval;

import java.util.List;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface VesselApprovalService {

	List<VesselMasterBean> getVesselApprovalList(int limit, int offset) throws Exception;

	List<VesselMasterBean> getVesselApprovalPostList(int limit, int offset,String type) throws Exception;

	 List<VAInsuranceBean> getVAInsuranceBeanList(Long vesselApprovalId,String tabNo) throws Exception;

	boolean saveVAInsuranceBean(List<VAInsuranceBean> lVAInsuranceBean, Long vesselApprovalId,String tabNo) throws Exception;

	VesselMasterBean getVesselMasterBean(Long vesselApprovalId) throws CustomException;

	boolean updateVesselMasterBean(VesselMasterBean objVesselMasterBean) throws Exception;

	VACharterHireHDRBean getCharterHireHDRBean(String charterHireCode, Long vesselApprovalId,String tabNo);

	String saveCharterHireHDRBean(VACharterHireHDRBean charterHireHDRBean) throws Exception;

	boolean updateCharterHireHDRBean(VACharterHireHDRBean charterHireHDRBean) throws Exception;

	List<SelectivityBean> getCurrencyList();

	List<SelectivityBean> getCharterList();

	List<VACharterHireStmtBean> getCharterHireStmtBean(String charterHireCode);

	boolean updateCharterHireStmtBean(VACharterHireStmtBean objVACharterHireStmtBean);
	
	VesselApprovalResultBean saveCharterHireStmtBean(VACharterHireStmtBean objVACharterHireStmtBean);

	boolean approveMailToBilling(VACharterHireDTLBean objVACharterHireDTLBean) throws Exception;

	List<SelectivityBean> getCharterNameList();

	boolean addCharterName(String charterName);
	
	boolean sendMailCharter(VACharterHireStmtBean objVACharterHireStmtBean, String path)  throws Exception;
	
	String  generateCharterHireReport(VACharterHireStmtBean objVACharterHireStmtBean, String path) throws Exception;

	String CharterHireSOAReport(String  charterCode, String exportFilesPath);

	List<VACharterHireHDRBean> getVACharterHireCodes(Long vesselApprovalId);

	String saveCharterHireMultipleHDRBean(VACharterHireHDRBean charterHireHDRBean, String oldCharterHireCode);

	VACharterHireStmtBean getCharterHireStmtDynamicBean(String charterHireCode);

	boolean saveCustomer(CustomMasterBean customerMasterBean, String userId);

	boolean generateStmtInvoice(VACharterHireStmtBean objVACharterHireStmtBean);
	
	boolean deleteStmt(String charterHireCode,String charterHireStmtCode);
	
	VesselApprovalResultBean updateCharterHireStmtBeanRdlvry(VesselMasterBean objVesselMasterBean);
	
	boolean updateVesselDetailBean(VesselMasterBean objVesselMasterBean) throws Exception;
	
	List<VAInsuranceBean> getInsuranceList(int limit, int offset) throws Exception;

	VesselApprovalResultBean vesselCodeModify(VesselMasterBean objVesselMasterBean)throws Exception;

	public  boolean getVessel(VesselMasterBean objVesselMasterBean);
	
	public VesselApprovalPrintBean getPrintDetails(String charterHireNo, Integer rowNo) throws Exception;

}
