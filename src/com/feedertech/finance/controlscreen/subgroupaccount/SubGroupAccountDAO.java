package com.feedertech.finance.controlscreen.subgroupaccount;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface SubGroupAccountDAO {

	public SubGroupAccountResultListBean getGrpHeadDrpDwn() throws CustomException;

	public boolean addSubGroupAccount(SubGroupAccountBean objSubGroupAccountBean, String userId) throws CustomException;

	public List<SubGroupAccountBean> getSubGroupAccountList(int limit, int offset) throws CustomException;

	public List<SubGroupAccountBean> getSubGroupAccountEditData(int subGroupHeadCode) throws CustomException;

	public boolean updateSubGroupAccount(SubGroupAccountBean objSubGroupAccountBean, String userId) throws CustomException;

	public boolean deleteSubGroupAccount(String subGroupCode) throws CustomException;

	public String getSubGroupCode(String grpHeadCode, String subGrpHeadCode) throws CustomException;
	
	public List<SubGroupAccountBean> getAccountcode(String subgroup) throws Exception;
}
