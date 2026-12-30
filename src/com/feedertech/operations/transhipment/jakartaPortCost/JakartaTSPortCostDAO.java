package com.feedertech.operations.transhipment.jakartaPortCost;

import java.util.List;
import java.util.Map;

public interface JakartaTSPortCostDAO {

	List<JakartaTSPortCostBean> getRateControlList(int limit, int offset);

	JakartaTSPortCostResultBean addRateControl(JakartaTSPortCostBean objTSPortCostBean);

	JakartaTSPortCostResultBean updateRateControl(JakartaTSPortCostBean objTSPortCostBean);

	JakartaTSPortCostBean getRateControlEditList(String rateControlCode);

	boolean deleteRateControl(String rCode);

	List<Map<String, Object>> generateExcelExport();

	void insertFiles(String quotation, String originalFilename, String filepath);

	List getDropDownValue();

}
