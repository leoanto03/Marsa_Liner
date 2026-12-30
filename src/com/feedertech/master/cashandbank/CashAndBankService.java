package com.feedertech.master.cashandbank;

import java.util.ArrayList;
import java.util.List;

public interface CashAndBankService {

	public List<CashandBankResultBean> getAccountHeadList() throws Exception;

	public boolean addCashandBank(CashandBankBean objCashandBankBean) throws Exception;

	public boolean updateCashandBank(CashandBankBean objCashandBankBean) throws Exception;

	public ArrayList getCashandBankList() throws Exception;

	public boolean deleteCashandBank(String bankCode) throws Exception;
}
