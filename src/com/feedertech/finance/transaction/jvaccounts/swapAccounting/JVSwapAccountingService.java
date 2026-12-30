package com.feedertech.finance.transaction.jvaccounts.swapAccounting;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface JVSwapAccountingService {

	List<JVSwapAccountingBean> getJVSwapAccountingHdrList(int limit, int offset);

	List<JVSwapAccountingBean> getCustomerList();

	List<JVSwapAccountingBean> getVoyageList();

	List<JVSwapAccountingBean> getSwapVoyageList();

	List<JVSwapAccountingBean> getSwapPortList();

	List<JVSwapAccountingBean> getSwapSlotList();

	List<JVSwapAccountingDetailBean> getVolumeAndWeight(String ssfVoyage, String swapVoyage, String pol, String pod, String slot, String swapDec) throws CustomException;

	List<JVSwapAccountingBean> getBlNoList(String customer, String voyage, String pol, String pod, String slot);

	List<JVSwapAccountingDetailBean> getActualWeight(String blCode, String swapType, String voyage, float exRate, String pol, String pod, String slot, String swapVoyage, int volume, int weight);

	boolean saveSwapAcct(JVSwapAccountingBean swapAccountingBean);

	JVSwapAccountingBean getSwapDataForEdit(String swapCode);

	boolean updateSwapAcct(JVSwapAccountingBean swapAccountingBean);
	
	public void delete(String swapNo);

}
