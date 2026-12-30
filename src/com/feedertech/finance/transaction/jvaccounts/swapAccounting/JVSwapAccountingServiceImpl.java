package com.feedertech.finance.transaction.jvaccounts.swapAccounting;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;

@Transactional
@Service
public class JVSwapAccountingServiceImpl implements JVSwapAccountingService {

	@Autowired
	JVSwapAccountingDAO objJVSwapAccountingDAO;

	@Override
	public List<JVSwapAccountingBean> getJVSwapAccountingHdrList(int limit, int offset) {
		// TODO Auto-generated method stub
		return objJVSwapAccountingDAO.getJVSwapAccountingHdrList(limit, offset);
	}

	@Override
	public List<JVSwapAccountingBean> getCustomerList() {
		// TODO Auto-generated method stub
		return objJVSwapAccountingDAO.getCustomerList();
	}

	@Override
	public List<JVSwapAccountingBean> getVoyageList() {
		// TODO Auto-generated method stub
		return objJVSwapAccountingDAO.getVoyageList();
	}

	@Override
	public List<JVSwapAccountingBean> getSwapVoyageList() {
		// TODO Auto-generated method stub
		return objJVSwapAccountingDAO.getSwapVoyageList();
	}

	@Override
	public List<JVSwapAccountingBean> getSwapPortList() {
		// TODO Auto-generated method stub
		return objJVSwapAccountingDAO.getSwapPortList();
	}

	@Override
	public List<JVSwapAccountingBean> getSwapSlotList() {
		// TODO Auto-generated method stub
		return objJVSwapAccountingDAO.getSwapSlotList();
	}

	@Override
	public List<JVSwapAccountingDetailBean> getVolumeAndWeight(String ssfVoyage, String swapVoyage, String pol, String pod, String slot,
			String swapDec) throws CustomException {
		// TODO Auto-generated method stub
		return objJVSwapAccountingDAO.getVolumeAndWeight(ssfVoyage, swapVoyage, pol, pod, slot, swapDec);
	}

	@Override
	public List<JVSwapAccountingBean> getBlNoList(String customer, String voyage, String pol, String pod, String slot) {
		// TODO Auto-generated method stub
		return objJVSwapAccountingDAO.getBlNoList(customer, voyage, pol, pod, slot);
	}

	@Override
	public List<JVSwapAccountingDetailBean> getActualWeight(String blCode, String swapType, String voyage, float exRate, String pol, String pod,
			String slot, String swapVoyage, int volume, int weight) {
		// TODO Auto-generated method stub
		return objJVSwapAccountingDAO.getActualWeight(blCode, swapType, voyage, exRate, pol, pod, slot, swapVoyage, volume, weight);
	}

	@Override
	public boolean saveSwapAcct(JVSwapAccountingBean swapAccountingBean) {
		return objJVSwapAccountingDAO.saveSwapAcct(swapAccountingBean);
	}

	@Override
	public JVSwapAccountingBean getSwapDataForEdit(String swapCode) {
		// TODO Auto-generated method stub
		return objJVSwapAccountingDAO.getSwapDataForEdit(swapCode);
	}

	@Override
	public boolean updateSwapAcct(JVSwapAccountingBean swapAccountingBean) {
		// TODO Auto-generated method stub
		return objJVSwapAccountingDAO.updateSwapAcct(swapAccountingBean);
	}

	@Override
	public void delete(String swapNo) {
		objJVSwapAccountingDAO.delete(swapNo);
	}

}
