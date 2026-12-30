package com.feedertech.master.insuranceMaster;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;

@Service
public class InsMasterServiceImpl implements InsMasterService{

	@Autowired 
	private InsMasterDao Dao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public List<InsMasterBean> getList() throws Exception {
		// TODO Auto-generated method stub
		return Dao.getList();
	}

	@Override
	public  InsMasterBean Save(InsMasterBean bean, List<MultipartFile> fileList) throws Exception {
		// TODO Auto-generated method stub
		return Dao.Save(bean,fileList);
		
	}

	@Override
	public boolean delete(String documentId) throws Exception {
		// TODO Auto-generated method stub
		return Dao.delete(documentId);
	}

	@Override
	public InsMasterBean getedit(String documentId) throws Exception {
		// TODO Auto-generated method stub
		return Dao.getedit(documentId);
	}

	@Override
	public InsMasterBean update(InsMasterBean agencyAgreementBean, List<MultipartFile> fileList) throws Exception {
		// 
		return Dao.update(agencyAgreementBean,fileList);
	}
	
	@Override
	public List<SelectivityBean> getRiskTypeDropDown() throws Exception {
		// TODO Auto-generated method stub
		return Dao.getRiskTypeDropDown();
	}
	
	@Override
	public List<SelectivityBean> getRiskReferenceDropDown() throws Exception {
		// TODO Auto-generated method stub
		return Dao.getRiskReferenceDropDown();
	}
	



}
