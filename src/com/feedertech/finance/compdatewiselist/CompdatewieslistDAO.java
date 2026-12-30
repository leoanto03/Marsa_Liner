package com.feedertech.finance.compdatewiselist;

import java.io.IOException;
import java.util.List;


public interface CompdatewieslistDAO {
	
	public List<CompdatewieslistBean> generateExcelReport(CompdatewieslistBean objRequestBean) throws IOException, Exception;


}
