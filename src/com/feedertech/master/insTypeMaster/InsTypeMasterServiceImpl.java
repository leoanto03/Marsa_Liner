package com.feedertech.master.insTypeMaster;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.UserLogDAO;

import org.springframework.jdbc.core.JdbcTemplate;

@Service

public class InsTypeMasterServiceImpl implements InsTypeMasterService{


	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	private InsTypeMasterDao Dao;
	
	@Override
	public List<InsTypeMasterBean> getList() throws Exception {
		// TODO Auto-generated method stub
		return Dao.getList();
	}

	@Override
	public InsTypeMasterBean save(InsTypeMasterBean bean) throws Exception {
		// TODO Auto-generated method stub
		return Dao.save(bean);
	}

	@Override
	public InsTypeMasterBean update(InsTypeMasterBean bean) throws Exception {
		// TODO Auto-generated method stub
		return Dao.update(bean);
	}

	@Override
	public boolean delete(String insTypeCode) throws Exception {
		// TODO Auto-generated method stub
		return Dao.delete(insTypeCode);
	}

	@Override
	public InsTypeMasterBean getEdit(String insTypeCode) throws Exception {
		// TODO Auto-generated method stub
		return Dao.getEdit(insTypeCode);
	}

	@Override
	public InsTypeMasterBean Status(InsTypeMasterBean bean) throws Exception {
		// TODO Auto-generated method stub
		return Dao.Status(bean);
	}



}
