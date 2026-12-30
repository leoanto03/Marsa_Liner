package com.feedertech.master.ownershipDocReg;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.UserLogDAO;

@Service
public class ownershipDocRegServiceImpl implements ownershipDocRegService{
	
	@Autowired
	private ownershipDocRegDao Dao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	UserLogDAO userlogDao;
	@Override
	public ownershipDocRegBean update(ownershipDocRegBean bean, List<MultipartFile> fileList) throws Exception {
		// TODO Auto-generated method stub
		return Dao.update(bean,fileList);

	}

	@Override
	public ownershipDocRegBean getedit(String documentId) throws Exception {
		// TODO Auto-generated method stub
		return Dao.getedit(documentId);
	}

	@Override
	public boolean delete(String documentId) throws Exception {
		// TODO Auto-generated method stub
		return Dao.delete(documentId);
	}

	@Override
	public ownershipDocRegBean Save(ownershipDocRegBean bean, List<MultipartFile> fileList) throws Exception {
		// TODO Auto-generated method stub
		return Dao.Save(bean,fileList);
	}

	@Override
	public List<ownershipDocRegBean> getList() throws Exception {

		return Dao.getList();

	}

	@Override
	public boolean uploadSigned(String documentId, MultipartFile file) throws Exception {
		return Dao.uploadSigned(documentId, file);
	}



}
