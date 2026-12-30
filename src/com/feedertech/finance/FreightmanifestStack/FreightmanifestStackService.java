package com.feedertech.finance.FreightmanifestStack;

import java.util.List;


public interface FreightmanifestStackService {

	
	public List<FreightmanifestStackBean> List()  throws Exception;


	
	public List<FreightmanifestStackBean> searchportDtl(FreightmanifestStackBean objFreightmanifestStackBean) throws Exception;
	
	void excellExport (FreightmanifestStackResultBean objFreightmanifestStackResultBean, FreightmanifestStackBean objFreightmanifestStackBean,String pdfFile);
}
