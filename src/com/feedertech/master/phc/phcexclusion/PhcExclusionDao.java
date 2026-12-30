package com.feedertech.master.phc.phcexclusion;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public interface PhcExclusionDao {

	List<PhcExclusionBean> getList(int limit, int offset) throws Exception;

	public BasicResultBean addphc(PhcExclusionBean objSubGroupAccountBean, String userId) throws Exception;

	public PhcExclusionBean getAccountHeadValues(int id) throws Exception;

	public boolean deletephc(int id) throws Exception;

	public PhcExclusionResultBean updatephc(PhcExclusionBean objBean) throws Exception;

	public PhcExclusionResultBean portSeqList(String mlo) throws Exception;
}
