package com.feedertech.finance.invoice.exRate;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface ExRateService {

	public List<SelectivityBean> getVoyageListNew();

	public List<SelectivityBean> getPayerList();

	public List<ExRateListBean> getQuotation();

	public ExRateResultBean add(ExRateListBean excbean) throws CustomException;

	public ExRateListBean edit(String dfID) throws Exception;

	public List<ExRateListBean> getList(int limit, int offset);

	public ExRateResultBean update(ExRateListBean excbean);

	public boolean delete(String dfID);

	public List<ExRateListBean> getDeadCode(String quotation) throws CustomException;

	public ExRateResultBean approve(ExRateListBean excbean);

	public ExRateResultBean reject(ExRateListBean excbean);
	
	public void insertFiles(String code, String  filename,String  path);
	
	public boolean deletefile(ExRateListBean objcustomer);
	
	public ExRateListBean getViewDetails(String dfID);

}
