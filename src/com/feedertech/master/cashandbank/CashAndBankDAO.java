package com.feedertech.master.cashandbank;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.CustomException;

public interface CashAndBankDAO {

	public List<CashandBankResultBean> getAccountHeadList() throws CustomException;

	public boolean addCashandBank(CashandBankBean objCashandBankBean) throws CustomException;

	public boolean updateCashandBank(CashandBankBean objCashandBankBean) throws CustomException;

	public boolean deleteCashandBank(String bankCode) throws CustomException;

	public ArrayList getCashandBankList() throws CustomException;
}
