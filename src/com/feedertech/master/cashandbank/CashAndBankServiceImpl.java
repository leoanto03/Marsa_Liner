package com.feedertech.master.cashandbank;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 
 * @author paragon
 *
 */
@Service
public class CashAndBankServiceImpl implements CashAndBankService {

	@Autowired
	CashAndBankDAO objCashAndBankDAO;

	@Override
	public List<CashandBankResultBean> getAccountHeadList() throws Exception {

		return objCashAndBankDAO.getAccountHeadList();
	}

	@Override
	public boolean addCashandBank(CashandBankBean objCashandBankBean) throws Exception {
		// TODO Auto-generated method stub
		return objCashAndBankDAO.addCashandBank(objCashandBankBean);
	}

	@Override
	public boolean updateCashandBank(CashandBankBean objCashandBankBean) throws Exception {
		// TODO Auto-generated method stub
		return objCashAndBankDAO.updateCashandBank(objCashandBankBean);
	}

	@Override
	public ArrayList getCashandBankList() throws Exception {
		// TODO Auto-generated method stub
		return objCashAndBankDAO.getCashandBankList();
	}

	@Override
	public boolean deleteCashandBank(String bankCode) throws Exception {
		return objCashAndBankDAO.deleteCashandBank(bankCode);
	}

}
