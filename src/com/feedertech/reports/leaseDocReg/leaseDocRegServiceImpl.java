package com.feedertech.reports.leaseDocReg;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.UserLogDAO;

@Service
public class leaseDocRegServiceImpl implements leaseDocRegService{

	@Autowired 
	private leaseDocRegDao Dao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public List<leaseDocRegBean> getList() throws Exception {
		// TODO Auto-generated method stub
		return Dao.getList();
	}

	@Override
	public  leaseDocRegBean Save(leaseDocRegBean bean, List<MultipartFile> fileList) throws Exception {
		// TODO Auto-generated method stub
		return Dao.Save(bean,fileList);
		
	}

	@Override
	public boolean delete(String documentId) throws Exception {
		// TODO Auto-generated method stub
		return Dao.delete(documentId);
	}

	@Override
	public leaseDocRegBean getedit(String documentId) throws Exception {
		// TODO Auto-generated method stub
		return Dao.getedit(documentId);
	}

	@Override
	public leaseDocRegBean update(leaseDocRegBean agencyAgreementBean, List<MultipartFile> fileList) throws Exception {
		// 
		return Dao.update(agencyAgreementBean,fileList);
	}
	
	
	



}
