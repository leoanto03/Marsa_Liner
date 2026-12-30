package com.feedertech.salesmktg.managestack;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ManageStackServiceImpl implements ManageStackService{
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(ManageStackServiceImpl.class);
	
	@Autowired
	ManageStackDao  ManageStackDao;

	@Override
	public List<ManageStackBean> getList() {
		// TODO Auto-generated method stub
		return ManageStackDao.getList();
	}



	@Override
	public Object save(ManageStackBean bean) throws Exception {
		
		return ManageStackDao.save(bean);
	}



	@Override
	public int delete(String rowid) throws Exception {
		// TODO Auto-generated method stub
		return ManageStackDao.delete(rowid);
	}



	@Override
	public int checkStackname(String checkStackname) {
		// TODO Auto-generated method stub
		return ManageStackDao.checkStackname(checkStackname);
	}



	@Override
	public int deactiveStack(String rowid, String method) {
		// TODO Auto-generated method stub
		return ManageStackDao.deactiveStack(rowid,method);
	}
	
	
	
	
	

}
