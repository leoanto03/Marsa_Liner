package com.feedertech.master.boundWiseSetup;

import java.util.ArrayList;
import java.util.List;


public interface BoundWiseSetupDao {
	
	public BoundWiseSetupResultBean add(BoundWiseSetupBean boundwisesetupBean);
	
	List<BoundWiseSetupBean> list(int limit, int offset) throws Exception;
}