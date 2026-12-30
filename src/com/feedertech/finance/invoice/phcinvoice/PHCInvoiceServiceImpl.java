package com.feedertech.finance.invoice.phcinvoice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PHCInvoiceServiceImpl implements PHCInvoiceService {

	@Autowired
	PHCInvoiceDAO objPHCInvoiceDAO;

	@Override
	public List getPHCList() {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.getPHCList();
	}

	@Override
	public List getPolList(String voyage) {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.getPolList(voyage);
	}

	@Override
	public List getMloList(PHCInvoiceBean objPHCInvoiceBean) {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.getMloList(objPHCInvoiceBean);
	}

	@Override
	public List getCustomer(String mlo) {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.getCustomer(mlo);
	}

}
