package com.feedertech.master.thcatuqr;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;

public interface ThcAtUqrService {

	List<ThcAtUqrBean> viewData(int limit, int offset) throws Exception;

	public boolean save(ThcAtUqrBean bean, String userId) throws Exception;
 

	public boolean update(ThcAtUqrBean bean, String userId);

	boolean delete(String id);
	public List<ThcAtUqrBean> List(ThcAtUqrBean bean)  throws Exception;

	public List<ThcAtUqrBean> SearchList(ThcAtUqrBean bean)  throws Exception;
	void excellExport (ThcAtUqrBean objQuotationsummaryResultBean,String pdfFile);

	public void thcUQrExcelExport(String path, String voyage, String vessel,String name) throws CustomException;
	
	public void thcUQrExcelExportTWF(String path, String voyage, String vessel,String name) throws CustomException;
	
	public EstimatesResultBean slotcostExcel(String path,String voyage,String filename);


public	ThcAtUqrResultBean getcheck(String voyage);

public ThcAtUqrResultBean getcheck1(String voyage);

public ThcAtUqrResultBean getcheck2(String voyage);



public ThcAtUqrResultBean getchecking1(List<ThcAtUqrBean> bean);



public ThcAtUqrResultBean getchecking(List<ThcAtUqrBean> bean);

public ThcAtUqrResultBean thcUQrExcelExportDA(String exportFilesPath, String voyage, String vessel, String filename, String port);

ThcAtUqrResultBean DA(String accountCode,String voyage, String vessel, String port, String portSeq);


}
