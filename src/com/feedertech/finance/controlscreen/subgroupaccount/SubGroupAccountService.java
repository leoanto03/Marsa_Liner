package com.feedertech.finance.controlscreen.subgroupaccount;

import java.util.List;

import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public interface SubGroupAccountService {

	public SubGroupAccountResultListBean getGrpHeadDrpDwn() throws CustomException;

	public boolean addSubGroupAccount(SubGroupAccountBean objGrpHeadMasterBean, String userId) throws Exception;

	public List<SubGroupAccountBean> getSubGroupAccountList(int limit, int offset) throws Exception;

	public List<SubGroupAccountBean> getSubGroupAccountEditData(int subGroupHeadCode) throws CustomException;

	public boolean updateSubGroupAccount(SubGroupAccountBean objSubGroupAccountBean, String userId) throws Exception;

	public boolean deleteSubGroupAccount(String subGroupCode) throws Exception;

	public String getSubGroupCode(String grpHeadCode, String subGrpHeadCode) throws CustomException;
	
	public List<SubGroupAccountBean> getAccountcode(String subgroup) throws Exception;
}