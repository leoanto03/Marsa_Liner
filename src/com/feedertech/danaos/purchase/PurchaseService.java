package com.feedertech.danaos.purchase;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface PurchaseService {
	List<PurchaseBean> getpurchaseList(int limit, int offset) throws Exception;

	public PurchaseBean viewData(String inCode) throws CustomException;

}
