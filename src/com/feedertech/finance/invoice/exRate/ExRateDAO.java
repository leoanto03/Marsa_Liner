package com.feedertech.finance.invoice.exRate;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface ExRateDAO {
	public List<SelectivityBean> getVoyageListNew();

	public List<SelectivityBean> getPayerList();

	public List<ExRateListBean> getQuotation();

	public ExRateResultBean add(ExRateListBean excbean);

	public List<ExRateListBean> getlist(int limit, int offset);

	public ExRateListBean getEdit(String dfID) throws CustomException;

	public ExRateResultBean update(ExRateListBean excbean);

	public boolean delete(String dfID);

	public List<ExRateListBean> getDeadCode(String quotation) throws CustomException;

	public ExRateResultBean approve(ExRateListBean excbean);

	public ExRateResultBean reject(ExRateListBean excbean);

	public void insertFiles(String code, String filename, String path);

	public boolean deletefile(ExRateListBean objcustomer);

	public ExRateListBean getViewDetails(String dfID);
}