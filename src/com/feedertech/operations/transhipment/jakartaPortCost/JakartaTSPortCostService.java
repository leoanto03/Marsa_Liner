package com.feedertech.operations.transhipment.jakartaPortCost;

import java.util.List;

public interface JakartaTSPortCostService {

	List<JakartaTSPortCostBean> getRateControlList(int limit, int offset);

	JakartaTSPortCostResultBean addRateControl(JakartaTSPortCostBean objTSPortCostBean);

	JakartaTSPortCostResultBean updateRateControl(JakartaTSPortCostBean objTSPortCostBean);

	JakartaTSPortCostBean getRateControlEditList(String rateControlCode);

	boolean deleteRateControl(String rCode);

	void excellexport(String exportFilesPath, String fileNme);

	void insertFiles(String quotation, String originalFilename, String filepath);

	List getDropDownValue();

}
