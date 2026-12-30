package com.feedertech.salesmktg.managestack;

import java.util.List;

public interface ManageStackService {
	
	public List<ManageStackBean> getList();

	Object save(ManageStackBean bean) throws Exception;
	
	public int delete(String rowid) throws Exception;
	
	public int checkStackname(String checkStackname);

	public int deactiveStack(String rowid, String method);
}
