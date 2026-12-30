package com.feedertech.salesmktg.swapdeclaration;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SwapDeclarationServiceImpl implements SwapDeclarationService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SwapDeclarationServiceImpl.class);
	@Autowired
	SwapDeclarationDAO objSwapDeclarationDAO;

	@Override
	public List<SwapDeclarationBean> viewData() {
		return objSwapDeclarationDAO.viewData();
	}

	@Override
	public List<SwapDeclarationBean> search(SwapDeclarationBean swapDeclarationBean) {
		return objSwapDeclarationDAO.search(swapDeclarationBean);
	}

	@Override
	public List<SwapDeclarationBean> getMloSlot() {
		return objSwapDeclarationDAO.getMloSlot();
	}

	@Override
	public List<SwapDeclarationBean> getSwapVoyage(String vessel) {
		return objSwapDeclarationDAO.getSwapVoyage(vessel);
	}

	@Override
	public List<SwapDeclarationBean> getVoyagePort(String voyage) {
		return objSwapDeclarationDAO.getVoyagePort(voyage);
	}

	@Override
	public List getSurcharge() {
		return objSwapDeclarationDAO.getSurcharge();
	}

	@Override
	public List<SwapDeclarationBean> save(SwapDeclarationBean bean) {
		return objSwapDeclarationDAO.save(bean);
	}

	@Override
	public List<SwapDeclarationBean> edit(String swapNo) {
		return objSwapDeclarationDAO.edit(swapNo);
	}

	@Override
	public List<SwapDeclarationBean> update(SwapDeclarationBean bean) {
		return objSwapDeclarationDAO.update(bean);
	}

	@Override
	public void delete(String swapNo) {
		objSwapDeclarationDAO.delete(swapNo);
	}
	
	@Override
	public List<SwapDeclarationBean> getVoyageList() {
		return objSwapDeclarationDAO.getVoyageList();
	}
	
	@Override
	public List<SwapDeclarationBean> getSectorList() {
		return objSwapDeclarationDAO.getSectorList();
	}
	
	@Override
	public List<SwapDeclarationBean> getPortList() {
		return objSwapDeclarationDAO.getPortList();
	}
	
	@Override
	public List<SwapDeclarationBean> view(String swapNo) {
		return objSwapDeclarationDAO.view(swapNo);
	}

}
