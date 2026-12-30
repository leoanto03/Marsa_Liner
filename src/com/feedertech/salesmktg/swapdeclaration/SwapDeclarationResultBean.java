package com.feedertech.salesmktg.swapdeclaration;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SwapDeclarationResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<SwapDeclarationBean> lSwapDeclarationBean;

	public List<SwapDeclarationBean> getlSwapDeclarationBean() {
		return lSwapDeclarationBean;
	}

	public void setlSwapDeclarationBean(List<SwapDeclarationBean> lSwapDeclarationBean) {
		this.lSwapDeclarationBean = lSwapDeclarationBean;
	}
	
	private List<SwapDeclarationBean> lSwapDeclarationBeanView;

	public List<SwapDeclarationBean> getlSwapDeclarationBeanView() {
		return lSwapDeclarationBeanView;
	}

	public void setlSwapDeclarationBeanView(List<SwapDeclarationBean> lSwapDeclarationBeanView) {
		this.lSwapDeclarationBeanView = lSwapDeclarationBeanView;
	}

}
