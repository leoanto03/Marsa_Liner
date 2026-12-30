package com.feedertech.finance.compdatewiselist;

import java.io.IOException;


public interface CompdatewieslistService {
	
	public String generateExcelReport(CompdatewieslistBean objRequestBean, String path, String number) throws IOException;


}
