package com.feedertech.operations.documentation;

import java.util.List;
import java.util.Map;

import com.lowagie.text.Document;

public interface BillOfLaddingService {


	String GeneratedBLPDFformat(BillOfLaddingBean objbean, String pdfFile, String image1);

	boolean updatebillooladding(BillOfLaddingBean objBlNo);

	BillOfLaddingResultBean editbillofladding(String blNO);
	
	BillOfLaddingResultBean getShipperList();

	List<BillOfLaddingBean> getbillOfLaddingList(BillOfLaddingBean objbill);
	
	BillOfLaddingResultBean getBlno(String formCode);

	BillOfLaddingResultBean excelExportList(BillOfLaddingBean filter, String exportFilesPath, String FileName);

	String GeneratedBLPDFformatList(BillOfLaddingBean bean, Document document, String image1, String path2);

	
}
