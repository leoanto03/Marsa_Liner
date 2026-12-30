package com.feedertech.mis.stackrebill;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.util.CustomException;

public interface StackRebillService {
	public List<StackRebillBean> getList(StackRebillBean list) throws CustomException;
	public List<StackRebillBean> getPendingList(StackRebillBean list) throws CustomException;
	boolean saveremarks(StackRebillResultBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

}
