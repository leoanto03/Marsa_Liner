package com.feedertech.operations.vesselapproval;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Service
public class VesselApprovalServiceImpl implements VesselApprovalService {

	@Autowired
	VesselApprovalDAO vesselApprovalDAO;

	@Override
	public List<VesselMasterBean> getVesselApprovalList(int limit, int offset) throws Exception {
		return vesselApprovalDAO.getVesselApprovalList(limit, offset);
	}

	@Override
	public List<VesselMasterBean> getVesselApprovalPostList(int limit, int offset,String type) throws Exception {
		return vesselApprovalDAO.getVesselApprovalPostList(limit, offset,type);
	}
 
	 @Override
	public List<VAInsuranceBean> getVAInsuranceBeanList(Long vesselApprovalId,String tabNo) throws Exception {
		return vesselApprovalDAO.getVAInsuranceBeanList(vesselApprovalId,tabNo);
	}  

	@Override
	@Transactional
	public boolean saveVAInsuranceBean(List<VAInsuranceBean> lVAInsuranceBean, Long vesselApprovalId,String tabNo) throws Exception {
		List<VAInsuranceBean> saveList = new ArrayList<>();
		List<VAInsuranceBean> updateList = new ArrayList<>();
		Set<Long> insIdSetDel = new HashSet<>();
		for (VAInsuranceBean vaInsuranceBean : lVAInsuranceBean) {
			if (StringUtils.trimToEmpty(vaInsuranceBean.getStatus()).equalsIgnoreCase("I")) {
				saveList.add(vaInsuranceBean);
			} else if (StringUtils.trimToEmpty(vaInsuranceBean.getStatus()).equalsIgnoreCase("D")) {
				insIdSetDel.add(vaInsuranceBean.getInsuranceId());
			} else {
				updateList.add(vaInsuranceBean);
			}
		}
		if (saveList.size() > 0) {
			vesselApprovalDAO.insertVAInsuranceBean(saveList, vesselApprovalId);
		}

		if (updateList.size() > 0) {
			vesselApprovalDAO.updateVAInsuranceBean(updateList);
		}

		if (insIdSetDel.size() > 0) {
			vesselApprovalDAO.deleteVAInsuranceBean(insIdSetDel);
		}

		return true;
	}

	@Override
	public VesselMasterBean getVesselMasterBean(Long vesselApprovalId) throws CustomException {
		return vesselApprovalDAO.getVesselMasterBean(vesselApprovalId);
	}

	@Transactional
	@Override
	public boolean updateVesselMasterBean(VesselMasterBean objVesselMasterBean) throws Exception {
		return vesselApprovalDAO.updateVesselMasterBean(objVesselMasterBean);
	}

	@Override
	public VACharterHireHDRBean getCharterHireHDRBean(String charterHireCode, Long vesselApprovalId,String tabNo) {
		VACharterHireHDRBean charterHireHDRBean = vesselApprovalDAO.getCharterHireHDRBean(charterHireCode);
		charterHireHDRBean.setlChaterHireDTLBean(vesselApprovalDAO.getCharterHireDTLBean(charterHireCode));
		
		charterHireHDRBean.setlCharterHireStmtBean(vesselApprovalDAO.getCharterHireStmtBean(charterHireCode));
		charterHireHDRBean.setlVAInsuranceBean(vesselApprovalDAO.getVAInsuranceBeanList(vesselApprovalId,tabNo));
		
		return charterHireHDRBean;
	}

	@Override
	public List<VACharterHireStmtBean> getCharterHireStmtBean(String charterHireCode) {
		List<VACharterHireStmtBean> charterHireStmtBean = vesselApprovalDAO.getCharterHireStmtBean(charterHireCode);
		return charterHireStmtBean;
	}

	@Override
	public String saveCharterHireHDRBean(VACharterHireHDRBean charterHireHDRBean) throws Exception {
		return vesselApprovalDAO.insertCharterHireHDRBean(charterHireHDRBean);
	}

	@Override
	public boolean updateCharterHireHDRBean(VACharterHireHDRBean charterHireHDRBean) throws Exception {
		return vesselApprovalDAO.updateCharterHireHDRBean(charterHireHDRBean);
	}

	@Override
	public List<SelectivityBean> getCurrencyList() {
		return vesselApprovalDAO.getCurrencyList();
	}

	@Override
	public List<SelectivityBean> getCharterList() {
		return vesselApprovalDAO.getCharterList();
	}

	@Override
	public boolean updateCharterHireStmtBean(VACharterHireStmtBean objVACharterHireStmtBean) {
		return vesselApprovalDAO.updateCharterHireStmtBean(objVACharterHireStmtBean);
	}

	@Override
	public VesselApprovalResultBean saveCharterHireStmtBean(VACharterHireStmtBean objVACharterHireStmtBean) {
		return vesselApprovalDAO.saveCharterHireStmtBean(objVACharterHireStmtBean);
	}
	
	@Override
	public boolean approveMailToBilling(VACharterHireDTLBean objVACharterHireDTLBean) throws Exception {
		return vesselApprovalDAO.approveMailToBilling(objVACharterHireDTLBean);
	}

	@Override
	public List<SelectivityBean> getCharterNameList() {
		return vesselApprovalDAO.getCharterNameList();
	}

	@Override
	public boolean addCharterName(String charterName) {
		return vesselApprovalDAO.addCharterName(charterName);
	}
	
	@Override
	public String generateCharterHireReport(VACharterHireStmtBean objVACharterHireStmtBean,String path) throws Exception {
		  return vesselApprovalDAO.generateCharterHireReport(objVACharterHireStmtBean,path);
	}

	@Override
	public boolean sendMailCharter(VACharterHireStmtBean objVACharterHireStmtBean, String path) throws Exception {
		return  vesselApprovalDAO.sendMailCharter(objVACharterHireStmtBean,path);
	}

	@Override
	public String CharterHireSOAReport(String  charterCode, String path) {
		return  vesselApprovalDAO.CharterHireSOAReport(charterCode,path);
	}

	@Override
	public List<VACharterHireHDRBean> getVACharterHireCodes(Long vesselApprovalId) {
		return vesselApprovalDAO.getVACharterHireCodes(vesselApprovalId);
	}

	@Override
	public String saveCharterHireMultipleHDRBean(VACharterHireHDRBean charterHireHDRBean, String oldCharterHireCode) {
		return vesselApprovalDAO.insertCharterHireMultipleHDRBean(charterHireHDRBean, oldCharterHireCode);
	}

	@Override
	public VACharterHireStmtBean getCharterHireStmtDynamicBean(String charterHireCode) {
		return vesselApprovalDAO.getCharterHireStmtDynamicBean(charterHireCode);
	}

	@Override
	public boolean saveCustomer(CustomMasterBean customerMasterBean, String userId) {
		return vesselApprovalDAO.saveCustomer(customerMasterBean,userId);
	}

	@Override
	public boolean generateStmtInvoice(VACharterHireStmtBean objVACharterHireStmtBean) {
		return vesselApprovalDAO.generateStmtInvoice(objVACharterHireStmtBean);
	}

	@Override
	public boolean deleteStmt(String charterHireCode,String charterHireStmtCode) {
		return vesselApprovalDAO.deleteStmt( charterHireCode, charterHireStmtCode);
	}

	@Override
	public VesselApprovalResultBean updateCharterHireStmtBeanRdlvry(VesselMasterBean bean) {
		return vesselApprovalDAO.updateCharterHireStmtBeanRdlvry(bean);
	}
	
	@Override
	public boolean updateVesselDetailBean( VesselMasterBean objVesselMasterBean) throws Exception {
		return vesselApprovalDAO.updateVesselDetailBean(objVesselMasterBean);
	}

	@Override
	public List<VAInsuranceBean> getInsuranceList(int limit, int offset) throws Exception {
		return vesselApprovalDAO.getInsuranceList(limit, offset);
	}

	@Override
	public VesselApprovalResultBean vesselCodeModify(VesselMasterBean objVesselMasterBean) throws Exception {
		// TODO Auto-generated method stub
		return vesselApprovalDAO.vesselCodeModify(objVesselMasterBean);
	}

	@Override
	public boolean getVessel(VesselMasterBean objVesselMasterBean) {
		
		return vesselApprovalDAO.getVessel(objVesselMasterBean);
	}
	
	@Override
	public VesselApprovalPrintBean getPrintDetails(String charterHireNo, Integer rowNo) throws Exception {
		return vesselApprovalDAO.getPrintDetails(charterHireNo, rowNo);
	}
}
