package com.feedertech.finance.controlscreen.grouphead;

import java.util.List;

public interface GroupHeadMasterService {

	public List<GroupHeadMasterListBean> getGroupHeadMasterList(int limit, int offset) throws Exception;
}
