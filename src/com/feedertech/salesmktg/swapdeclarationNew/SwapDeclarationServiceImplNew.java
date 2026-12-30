package com.feedertech.salesmktg.swapdeclarationNew;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;

@Transactional
@Service
public class SwapDeclarationServiceImplNew implements SwapDeclarationServiceNew{
	
	@Autowired
	SwapDeclarationDAONew swapDecDaoNew;

	@Override
	public List<SelectivityBean> getswapList() {
		// TODO Auto-generated method stub
		return swapDecDaoNew.getswapList();
	}

	@Transactional
	@Override
	public SwapDeclarationResultBeanNew saveSwapDec(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.saveSwapDec(objBean);
	}

	@Override
	public SwapDeclarationResultBeanNew getswapmasterList() {
		// TODO Auto-generated method stub
		return swapDecDaoNew.getswapmasterList();
	}

	@Override
	public SwapDeclarationResultBeanNew swapEditList(String swapDecId) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.swapEditList(swapDecId);
	}

	@Transactional
	@Override
	public SwapDeclarationResultBeanNew updateSwapDec(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.updateSwapDec(objBean);
	}

	@Override
	public SwapDeclarationResultBeanNew getSwapListExcess(String swapDecId) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.getSwapListExcess(swapDecId);
	}

	@Override
	public SwapDeclarationResultBeanNew saveSwapDecExcess(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.saveSwapDecExcess(objBean);
	}

	@Override
	public SwapDeclarationResultBeanNew swapDecExcessUpdate(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.swapDecExcessUpdate(objBean);
	}

	@Override
	public SwapDeclarationResultBeanNew getSwapCyclePartnerList(String swapId,String swapBased) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.getSwapCyclePartnerList(swapId,swapBased);
	}

	@Override
	public SwapDeclarationResultBeanNew deleteSwap(String swapDecId) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.deleteSwap(swapDecId);
	}

	@Override
	public SwapDeclarationBeanNew getPartnerSwapProAct(String voyage) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.getPartnerSwapProAct(voyage);
	}

	@Override
	public SwapDeclarationResultBeanNew compJvPost(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.compJvPost(objBean);
	}

	@Override
	public SwapDeclarationResultBeanNew swapJvPost(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.swapJvPost(objBean);
	}

	@Override
	public SwapDeclarationResultBeanNew getPortsForSwapExcess(String swapid, String sector, String refId) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.getPortsForSwapExcess(swapid,sector,refId);
	}

	@Override
	public String getcycleTo(String swapId,String cycleNo) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.getcycleTo(swapId,cycleNo);
	}

	@Transactional
	@Override
	public SwapDeclarationResultBeanNew parSwapJvPost(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.parSwapJvPost(objBean);
	}

	@Override
	public SwapDeclarationResultBeanNew swapJvPostOld(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		return swapDecDaoNew.swapJvPostOld(objBean);
	}

}
