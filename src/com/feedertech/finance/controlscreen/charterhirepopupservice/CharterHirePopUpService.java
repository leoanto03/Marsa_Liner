package com.feedertech.finance.controlscreen.charterhirepopupservice;
import java.util.List;

import org.springframework.stereotype.Service;
@Service
public interface CharterHirePopUpService  {
	public List<CharterHirePopUpListBean> getList(String no)  throws Exception;
	
	public List<CharterHirePopUpListBean> getCalculationList(String no)  throws Exception;

	public CharterHirePopUpBean insert(CharterHirePopUpBean bean) throws Exception;
	public void insertFiles(String dbCode,String  filename,String  path) ;
	public CharterHirePopUpBean edit(String no) throws Exception;
	
	public CharterHirePopUpBean update(CharterHirePopUpBean bean) throws Exception;
	
	public boolean deleteStmtFile(String charterHireStmtCode,String name);
	
}
