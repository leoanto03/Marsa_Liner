package com.feedertech.master.employee.staffmaster;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StaffmasterServiceImpl implements StaffmasterService{

	@Autowired
	StaffmasterDao StaffmasterDao;

	@Override
	public List<StaffmasterBean> getList(int limit, int offset) throws Exception {
		
		return StaffmasterDao.getList(limit, offset);
	}

	@Override
	public boolean save(StaffmasterBean Bean) throws Exception {
		
		return StaffmasterDao.save(Bean);
	}

	@Override
	public boolean update(StaffmasterBean Bean) throws Exception {
		
		return StaffmasterDao.update(Bean);
	}

	@Override
	public boolean delete(String rowId) throws Exception {
		
		return StaffmasterDao.delete(rowId);
	}

	@Override
	public StaffmasterBean edit(String rowId) throws Exception {
		
		return StaffmasterDao.edit(rowId);
	}

	@Override
	public List<StaffmasterBean> getcompanyCode() throws Exception {
		// TODO Auto-generated method stub
		return StaffmasterDao.getcompanyCode();
	}
	
	@Override
	public StaffmasterResultBean getDepartment() {
		
		return StaffmasterDao.getDepartment();
	}

	@Override
	public StaffmasterResultBean getDesignation() {
		
		return StaffmasterDao.getDesignation();
	}
	
}
