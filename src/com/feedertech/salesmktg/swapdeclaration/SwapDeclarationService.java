package com.feedertech.salesmktg.swapdeclaration;

import java.util.List;

public interface SwapDeclarationService {

	public List<SwapDeclarationBean> viewData();

	public List<SwapDeclarationBean> search(SwapDeclarationBean swapDeclarationBean);

	public List<SwapDeclarationBean> getMloSlot();

	public List<SwapDeclarationBean> getSwapVoyage(String vessel);

	public List<SwapDeclarationBean> getVoyagePort(String voyage);

	public List getSurcharge();

	public List<SwapDeclarationBean> save(SwapDeclarationBean bean);

	public List<SwapDeclarationBean> edit(String swapNo);

	public List<SwapDeclarationBean> update(SwapDeclarationBean bean);

	public void delete(String swapNo);
	
	public List<SwapDeclarationBean> getVoyageList();
	
	public List<SwapDeclarationBean> getSectorList();
	
	public List<SwapDeclarationBean> getPortList();
	
	public List<SwapDeclarationBean> view(String swapNo);

}
