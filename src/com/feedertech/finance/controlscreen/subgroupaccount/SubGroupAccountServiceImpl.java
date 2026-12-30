package com.feedertech.finance.controlscreen.subgroupaccount;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.CustomException;

@Component
public class SubGroupAccountServiceImpl implements SubGroupAccountService {

	@Autowired
	SubGroupAccountDAO objSubGroupAccountDAO;

	@Override
	public boolean addSubGroupAccount(SubGroupAccountBean objSubGrpHeadBean, String userId) throws Exception {
		String subGrpHeadCode = "";
		if (objSubGrpHeadBean.getGrpHeadCode().equalsIgnoreCase("A")) {
			subGrpHeadCode = "1000";
			subGrpHeadCode = getSubGroupCode(objSubGrpHeadBean.getGrpHeadCode(), subGrpHeadCode);
		} else if (objSubGrpHeadBean.getGrpHeadCode().equalsIgnoreCase("L")) {
			subGrpHeadCode = "2000";
			subGrpHeadCode = getSubGroupCode(objSubGrpHeadBean.getGrpHeadCode(), subGrpHeadCode);
		} else if (objSubGrpHeadBean.getGrpHeadCode().equalsIgnoreCase("EQ")) {
			subGrpHeadCode = "3000";
			subGrpHeadCode = getSubGroupCode(objSubGrpHeadBean.getGrpHeadCode(), subGrpHeadCode);
		} else if (objSubGrpHeadBean.getGrpHeadCode().equalsIgnoreCase("I")) {
			subGrpHeadCode = "4000";
			subGrpHeadCode = getSubGroupCode(objSubGrpHeadBean.getGrpHeadCode(), subGrpHeadCode);
		} else if (objSubGrpHeadBean.getGrpHeadCode().equalsIgnoreCase("CS")) {
			subGrpHeadCode = "5000";
			subGrpHeadCode = getSubGroupCode(objSubGrpHeadBean.getGrpHeadCode(), subGrpHeadCode);
		} else if (objSubGrpHeadBean.getGrpHeadCode().equalsIgnoreCase("E")) {
			subGrpHeadCode = "6000";
			subGrpHeadCode = getSubGroupCode(objSubGrpHeadBean.getGrpHeadCode(), subGrpHeadCode);
		} else if (objSubGrpHeadBean.getGrpHeadCode().equalsIgnoreCase("OR")) {
			subGrpHeadCode = "7000";
			subGrpHeadCode = getSubGroupCode(objSubGrpHeadBean.getGrpHeadCode(), subGrpHeadCode);
		} else if (objSubGrpHeadBean.getGrpHeadCode().equalsIgnoreCase("OE")) {
			subGrpHeadCode = "8000";
			subGrpHeadCode = getSubGroupCode(objSubGrpHeadBean.getGrpHeadCode(), subGrpHeadCode);
		} else if (objSubGrpHeadBean.getGrpHeadCode().equalsIgnoreCase("FC")) {
			subGrpHeadCode = "9000";
			subGrpHeadCode = getSubGroupCode(objSubGrpHeadBean.getGrpHeadCode(), subGrpHeadCode);
		}
		String grp = subGrpHeadCode;
		objSubGrpHeadBean.setSubGroupCode(grp);
		return objSubGroupAccountDAO.addSubGroupAccount(objSubGrpHeadBean, userId);
	}

	@Override
	public List<SubGroupAccountBean> getSubGroupAccountList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objSubGroupAccountDAO.getSubGroupAccountList(limit, offset);
	}

	@Override
	public boolean updateSubGroupAccount(SubGroupAccountBean objSubGrpHeadBean, String userId) throws Exception {
		// TODO Auto-generated method stub
		return objSubGroupAccountDAO.updateSubGroupAccount(objSubGrpHeadBean, userId);
	}

	@Override
	public boolean deleteSubGroupAccount(String subGroupCode) throws Exception {
		return objSubGroupAccountDAO.deleteSubGroupAccount(subGroupCode);
	}

	@Override
	public String getSubGroupCode(String grpHeadCode, String subGrpHeadCode) throws CustomException {
		return objSubGroupAccountDAO.getSubGroupCode(grpHeadCode, subGrpHeadCode);
	}

	@Override
	public SubGroupAccountResultListBean getGrpHeadDrpDwn() throws CustomException {
		// TODO Auto-generated method stub
		return objSubGroupAccountDAO.getGrpHeadDrpDwn();
	}

	@Override
	public List<SubGroupAccountBean> getSubGroupAccountEditData(int subGroupHeadCode) throws CustomException {
		// TODO Auto-generated method stub
		return objSubGroupAccountDAO.getSubGroupAccountEditData(subGroupHeadCode);
	}
	
	@Override
	public List<SubGroupAccountBean> getAccountcode(String subgroup) throws Exception {
		// TODO Auto-generated method stub
		return objSubGroupAccountDAO.getAccountcode(subgroup);
	}

}
