package com.feedertech.master.boundWiseSetup;

import java.io.IOException;
import java.util.List;


public interface BoundWiseSetupService{
	public BoundWiseSetupResultBean add(BoundWiseSetupBean boundwwisebean);
	
	List<BoundWiseSetupBean> getList(int limit, int offset) throws Exception;
}