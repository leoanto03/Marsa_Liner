package com.feedertech.salesmktg.swapmaster;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;

public interface SwapMasterService {

	SwapMasterResultBean addSwapMaster(SwapMasterBean objbean);

	SwapMasterResultBean listSwapMaster();

	SwapMasterResultBean editSwapMaster(String swapId);

	boolean updateSwapMaster(SwapMasterBean objbean);

	SwapMasterResultBean getSwapMasterDet(String swapdec, String swaptype, String cycle);

	SwapMasterResultBean deleteSwap(String swapId);

	List<SelectivityBean> getPartnersList(String swapdec, String swaptype);

	SwapMasterBean getPartnerSwapList(String sector, String swapdec);

	SwapMasterBean getPartnerSwapTeusAlloc(String sector, String swapdec, String partner);

	Double getVesselCapacity(String vessel);

	List<CommonUtilityBean> getPort(String sector);

	SwapMasterBean getVesselDet(String swapId, String vessel, String cycle, String partner);

	SwapMasterBean getVesselDetNew(String swapId, String vessel, String cycle, String partner);

	List<SelectivityBean> getPayerList(String cust);

	List<SelectivityBean> getVendorList(String cust);

}
