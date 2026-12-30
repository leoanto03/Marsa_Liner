package com.feedertech.mis.boundWiseUtilization;

import java.util.List;
import java.util.Map;

public interface BoundWiseUtilDAO {

	public List<Map<String, Object>> getEastList(BoundWiseUtilBean bean, String sec);

	public List<Map<String, Object>> getWestList(BoundWiseUtilBean bean, String secSplit);

	public List<Map<String, Object>> getEastAvgList(BoundWiseUtilBean bean, String secSplit);

	public List<Map<String, Object>> getWestAvgList(BoundWiseUtilBean bean,String secSplit);

}
