package com.feedertech.operations.vesselapproval;

import java.util.List;
import java.util.Set;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface VesselApprovalDAO {

	List<VesselMasterBean> getVesselApprovalList(int limit, int offset) throws Exception;

	List<VesselMasterBean> getVesselApprovalPostList(int limit, int offset,String type) throws Exception;

	List<VAInsuranceBean> getVAInsuranceBeanList(Long vesselApprovalId,String tabNo);

	boolean insertVAInsuranceBean(List<VAInsuranceBean> lVAInsuranceBean, Long vesselApprovalId) throws Exception;

	boolean updateVAInsuranceBean(List<VAInsuranceBean> lVAInsuranceBean) throws Exception;

	boolean deleteVAInsuranceBean(Set<Long> insIdSet);

	VesselMasterBean getVesselMasterBean(Long vesselApprovalId) throws CustomException;

	boolean updateVesselMasterBean(VesselMasterBean objVesselMasterBean) throws Exception;

	VACharterHireHDRBean getCharterHireHDRBean(String charterHireCode);

	String insertCharterHireHDRBean(VACharterHireHDRBean charterHireHDRBean) throws Exception;

	boolean updateCharterHireHDRBean(VACharterHireHDRBean charterHireHDRBean) throws Exception;

	List<VACharterHireDTLBean> getCharterHireDTLBean(String charterHireCode);

	List<SelectivityBean> getCurrencyList();

	List<SelectivityBean> getCharterList();

	void updateVesselMasterCHCode(String charterHireCode,String newCharterHireCode, Long vesselApprovalId);

	List<VACharterHireStmtBean> getCharterHireStmtBean(String charterHireCode);

	boolean updateCharterHireStmtBean(VACharterHireStmtBean objVACharterHireStmtBean);

	VesselApprovalResultBean saveCharterHireStmtBean(VACharterHireStmtBean objVACharterHireStmtBean);
	
	boolean approveMailToBilling(VACharterHireDTLBean objVACharterHireDTLBean) throws Exception;

	List<SelectivityBean> getCharterNameList();

	boolean addCharterName(String charterName);
	
	String generateCharterHireReport(VACharterHireStmtBean objVACharterHireStmtBean,String path);

	boolean sendMailCharter(VACharterHireStmtBean objVACharterHireStmtBean, String path) throws Exception;

	String CharterHireSOAReport(String charterCode, String path);

	List<VACharterHireHDRBean> getVACharterHireCodes(Long vesselApprovalId);

	String insertCharterHireMultipleHDRBean(VACharterHireHDRBean charterHireHDRBean, String oldCharterHireCode);

	VACharterHireStmtBean getCharterHireStmtDynamicBean(String charterHireCode);

	boolean saveCustomer(CustomMasterBean customerMasterBean, String userId);

	boolean generateStmtInvoice(VACharterHireStmtBean objVACharterHireStmtBean);

	boolean deleteStmt(String charterHireCode,String charterHireStmtCode);
	
	VesselApprovalResultBean updateCharterHireStmtBeanRdlvry(VesselMasterBean objVesselMasterBean);
	
	boolean updateVesselDetailBean( VesselMasterBean objVesselMasterBean) throws Exception;

	List<VAInsuranceBean> getInsuranceList(int limit, int offset) throws Exception;

	VesselApprovalResultBean vesselCodeModify(VesselMasterBean objVesselMasterBean);

	public boolean getVessel(VesselMasterBean objVesselMasterBean);
	
	public VesselApprovalPrintBean getPrintDetails(String charterHireNo, Integer rowNo) throws Exception;

}
