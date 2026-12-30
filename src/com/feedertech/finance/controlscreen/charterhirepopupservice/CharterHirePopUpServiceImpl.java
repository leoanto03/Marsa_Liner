package com.feedertech.finance.controlscreen.charterhirepopupservice;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class CharterHirePopUpServiceImpl implements CharterHirePopUpService {
	
	@Autowired
	CharterHirePopUpDao CharterHirePopUpDao;
	@Override
	public List<CharterHirePopUpListBean> getList(String no) throws Exception {
		// TODO Auto-generated method stub
		return CharterHirePopUpDao.getList(no);
	}
	
	@Override
	public List<CharterHirePopUpListBean> getCalculationList(String no) throws Exception {
		// TODO Auto-generated method stub
		return CharterHirePopUpDao.getCalculationList(no);
	}
	@Override
	public CharterHirePopUpBean insert(CharterHirePopUpBean bean) throws Exception {
		// TODO Auto-generated method stub
		return CharterHirePopUpDao.insert(bean);
	}
	
	@Override
	public void insertFiles(String dbCode,String filename, String path) {
		CharterHirePopUpDao.insertFiles(dbCode,filename,path);
		
	}
	
	@Override
	public CharterHirePopUpBean edit(String no) throws Exception {
		// TODO Auto-generated method stub
		return CharterHirePopUpDao.edit(no);
	}
	@Override
	public CharterHirePopUpBean update(CharterHirePopUpBean bean) throws Exception {
		// TODO Auto-generated method stub
		return CharterHirePopUpDao.update(bean);
	}
	
	@Override
	public boolean deleteStmtFile(String charterHireStmtCode,String name){
		return CharterHirePopUpDao.deleteStmtFile(charterHireStmtCode, name);
	}
	
}
