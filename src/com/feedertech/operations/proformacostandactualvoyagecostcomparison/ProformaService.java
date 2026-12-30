package com.feedertech.operations.proformacostandactualvoyagecostcomparison;

import java.util.List;

public interface ProformaService {

	void excellExport(ProformaReportResultBean objProformaReportResultBean, ProformaBean objProformaBean, String filePath);

	List<ProformaBean> searchportDtl(ProformaBean objProformaBean) throws Exception;

}
