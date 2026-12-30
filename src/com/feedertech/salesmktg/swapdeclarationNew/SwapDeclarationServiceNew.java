package com.feedertech.salesmktg.swapdeclarationNew;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface SwapDeclarationServiceNew {

	List<SelectivityBean> getswapList();

	SwapDeclarationResultBeanNew saveSwapDec(SwapDeclarationBeanNew objBean);

	SwapDeclarationResultBeanNew getswapmasterList();

	SwapDeclarationResultBeanNew swapEditList(String swapDecId);

	SwapDeclarationResultBeanNew updateSwapDec(SwapDeclarationBeanNew objBean);

	SwapDeclarationResultBeanNew getSwapListExcess(String swapDecId);

	SwapDeclarationResultBeanNew saveSwapDecExcess(SwapDeclarationBeanNew objBean);

	SwapDeclarationResultBeanNew swapDecExcessUpdate(SwapDeclarationBeanNew objBean);

	SwapDeclarationResultBeanNew getSwapCyclePartnerList(String swapId, String swapBased);

	SwapDeclarationResultBeanNew deleteSwap(String swapDecId);

	SwapDeclarationBeanNew getPartnerSwapProAct(String voyage);

	SwapDeclarationResultBeanNew compJvPost(SwapDeclarationBeanNew objBean);

	SwapDeclarationResultBeanNew swapJvPost(SwapDeclarationBeanNew objBean);

	SwapDeclarationResultBeanNew getPortsForSwapExcess(String swapid, String sector, String refId);

	String getcycleTo(String swapId, String cycleNo);

	SwapDeclarationResultBeanNew parSwapJvPost(SwapDeclarationBeanNew objBean);

	SwapDeclarationResultBeanNew swapJvPostOld(SwapDeclarationBeanNew objBean);

}
