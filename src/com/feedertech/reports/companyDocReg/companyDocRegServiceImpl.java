package com.feedertech.reports.companyDocReg;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.UserLogDAO;

@Service
public class companyDocRegServiceImpl implements companyDocRegService{

	@Autowired
	private companyDocRegDao agencyAgreementDao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	UserLogDAO userlogDao;
	
public static String getDayWithSuffix(int day) {
	    if (day >= 11 && day <= 13) {
	        return day + "th";
	    }
	    switch (day % 10) {
	        case 1:  return day + "st";
	        case 2:  return day + "nd";
	        case 3:  return day + "rd";
	        default: return day + "th";
	    }
	}

	@Override
	public List<companyDocRegBean> getagencyAgreementlist() {
		// TODO Auto-generated method stub
		return agencyAgreementDao.getagencyAgreementlist();	}

	@Override
	public companyDocRegBean agencyAgreementSave(companyDocRegBean bean, List<MultipartFile> fileList) {
		return agencyAgreementDao.agencyAgreementSave(bean,fileList);	
		
	}

	@Override
	public boolean delete(String agentAgreementId) {
		// TODO Auto-generated method stub
		return agencyAgreementDao.delete(agentAgreementId);	
	}

	@Override
	public companyDocRegBean getedit(String agentAgreementId) {
		// TODO Auto-generated method stub
		return agencyAgreementDao.getedit(agentAgreementId);	
	}

	@Override
	public companyDocRegBean update(companyDocRegBean agencyAgreementBean, List<MultipartFile> fileList) {
		// TODO Auto-generated method stub
		return agencyAgreementDao.update(agencyAgreementBean,fileList);	
	}








}
