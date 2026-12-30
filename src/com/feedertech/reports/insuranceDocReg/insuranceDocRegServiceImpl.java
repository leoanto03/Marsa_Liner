package com.feedertech.reports.insuranceDocReg;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;

@Service
public class insuranceDocRegServiceImpl implements insuranceDocRegService{

	@Autowired
	private insuranceDocRegDao Dao;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<insuranceDocRegBean> getList() throws Exception {
		return Dao.getList();
	}

	@Override
	public  insuranceDocRegBean Save(insuranceDocRegBean bean, List<MultipartFile> fileList) throws Exception {
		return Dao.Save(bean,fileList);
	}

	@Override
	public boolean delete(String documentId) throws Exception {
		return Dao.delete(documentId);
	}

	@Override
	public insuranceDocRegBean getedit(String documentId) throws Exception {
		return Dao.getedit(documentId);
	}

	@Override
	public insuranceDocRegBean update(insuranceDocRegBean agencyAgreementBean, List<MultipartFile> fileList) throws Exception {
		return Dao.update(agencyAgreementBean,fileList);
	}

	// 2026-05-22 (UAT review): dropdowns for the merged deductible-detail grid
	@Override
	public List<SelectivityBean> getRiskTypeDropDown() {
		return Dao.getRiskTypeDropDown();
	}

	@Override
	public List<SelectivityBean> getRiskReferenceDropDown() {
		return Dao.getRiskReferenceDropDown();
	}

	@Override
	public List<SelectivityBean> getClaimTypeDropDown() {
		return Dao.getClaimTypeDropDown();
	}

}
