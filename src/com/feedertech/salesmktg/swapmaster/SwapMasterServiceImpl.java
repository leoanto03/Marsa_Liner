package com.feedertech.salesmktg.swapmaster;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;

@Service
public class SwapMasterServiceImpl implements SwapMasterService {
	
	@Autowired
	SwapMasterDAO swapmasterdao;

	@Override
	public SwapMasterResultBean addSwapMaster(SwapMasterBean objbean) {
		// TODO Auto-generated method stub
		return swapmasterdao.addSwapMaster(objbean);
	}

	@Override
	public SwapMasterResultBean listSwapMaster() {
		// TODO Auto-generated method stub
		return swapmasterdao.listSwapMaster();
	}

	@Override
	public SwapMasterResultBean editSwapMaster(String swapId) {
		// TODO Auto-generated method stub
		return swapmasterdao.editSwapMaster(swapId);
	}

	@Transactional
	@Override
	public boolean updateSwapMaster(SwapMasterBean objbean) {
		// TODO Auto-generated method stub
		return swapmasterdao.updateSwapMaster(objbean);
	}

	@Override
	public SwapMasterResultBean getSwapMasterDet(String swapdec, String swaptype,String cycle) {
		// TODO Auto-generated method stub
		return swapmasterdao.getSwapMasterDet(swapdec,swaptype,cycle);
	}

	@Override
	public SwapMasterResultBean deleteSwap(String swapId) {
		// TODO Auto-generated method stub
		return swapmasterdao.deleteSwap(swapId);
	}

	@Override
	public List<SelectivityBean> getPartnersList(String swapdec, String swaptype) {
		// TODO Auto-generated method stub
		return swapmasterdao.getPartnersList(swapdec,swaptype);
	}

	@Override
	public SwapMasterBean getPartnerSwapList(String sector,String swapdec) {
		// TODO Auto-generated method stub
		return swapmasterdao.getPartnerSwapList(sector,swapdec);
	}

	@Override
	public SwapMasterBean getPartnerSwapTeusAlloc(String sector, String swapdec, String partner) {
		// TODO Auto-generated method stub
		return swapmasterdao.getPartnerSwapList(sector,swapdec,partner);
	}

	@Override
	public Double getVesselCapacity(String vessel) {
		// TODO Auto-generated method stub
		return swapmasterdao.getVesselCapacity(vessel);
	}

	@Override
	public List<CommonUtilityBean> getPort(String sector) {
		// TODO Auto-generated method stub
		return swapmasterdao.getPort(sector) ;
	}

	@Override
	public SwapMasterBean getVesselDet(String swapId, String vessel, String cycle, String partner) {
		// TODO Auto-generated method stub
		return swapmasterdao.getVesselDet(swapId,vessel,cycle,partner);
	}

	@Override
	public SwapMasterBean getVesselDetNew(String swapId, String vessel, String cycle,String partner) {
		// TODO Auto-generated method stub
		return swapmasterdao.getVesselDetNew(swapId,vessel,cycle,partner);
	}

	@Override
	public List<SelectivityBean> getPayerList(String cust) {
		// TODO Auto-generated method stub
		return swapmasterdao.getPayerList(cust);
	}

	@Override
	public List<SelectivityBean> getVendorList(String cust) {
		// TODO Auto-generated method stub
		return swapmasterdao.getVendorList(cust);
	}
	
	

}
