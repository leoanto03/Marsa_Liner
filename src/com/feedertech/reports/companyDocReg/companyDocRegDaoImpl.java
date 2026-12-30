package com.feedertech.reports.companyDocReg;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;

@Repository
@Transactional
public class companyDocRegDaoImpl implements companyDocRegDao{
	private final static Logger LOGGER = Logger.getLogger(companyDocRegDaoImpl.class);
	private static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
 

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	UserLogDAO userlogDao;
	



	@Override
	public List<companyDocRegBean> getagencyAgreementlist() {
		List<companyDocRegBean> list = new ArrayList<companyDocRegBean>();

 		try {
 
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		 
			list = jdbcTemplate.query(companyDocRegQueryUtil.List_Page,
					new BeanPropertyRowMapper<companyDocRegBean>(companyDocRegBean.class));
			 
		} catch (Exception e) {
			e.printStackTrace();
		
		}
		return list;
	}


	@Override
	public companyDocRegBean agencyAgreementSave(companyDocRegBean bean, List<MultipartFile> fileList) {
		
		try {
			int maxseq = jdbcTemplate.queryForObject(companyDocRegQueryUtil.GET_MAX_SEQ, Integer.class);

			
			String DocumentId = String.format("CDR%04d", maxseq+1);
	
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			String dateStr = normalizeDate(bean.getIssueDate());
			String dateStr2 = normalizeOptionalDate(bean.getExpiryDate());

			jdbcTemplate.update(companyDocRegQueryUtil.INSERT_HDR,DocumentId,bean.getDocumentName(),bean.getDocumentNumber(),
					bean.getIssuingAuthority(),dateStr,dateStr2,bean.getStatus(),
					bean.getRemarks(),bean.getDocType(),userDetails.getUsername());
			List<companyDocRegBean> attachmentList = new ArrayList<>();

			String filepath = null;

			if (fileList != null && !fileList.isEmpty()) {
			    for (MultipartFile file : fileList) {

			        filepath = ConfigurationProps.exportFilesPath + "/CompanyDocument/" + DocumentId;

			        File checkfile = new File(filepath);
			        if (!checkfile.exists()) {
			            checkfile.mkdirs();
			        }

			        String fileName = file.getOriginalFilename();
			        String filePath = filepath + "/" + fileName;

			        File serverFile = new File(filePath);

			        try (BufferedOutputStream stream =
			                     new BufferedOutputStream(new FileOutputStream(serverFile))) {

			            stream.write(file.getBytes());

			            companyDocRegBean attachment = new companyDocRegBean();
			            attachment.setFileName(fileName);
			            attachment.setFilePath(filePath);

			            attachmentList.add(attachment);

			        } catch (IOException e) {
			            e.printStackTrace();
			        }
			    }
			}
			bean.setAttachments(attachmentList);

			if(bean.getAttachments() != null) {
				for(companyDocRegBean documentDtl: bean.getAttachments()) {
					
						jdbcTemplate.update(companyDocRegQueryUtil.SAVE_DOCUMENT_DTL, DocumentId, documentDtl.getFilePath(), documentDtl.getFileName(), userDetails.getUserId() );
					
				}
			}
			
			bean.setSuccess(true);
		} catch(DuplicateKeyException e) {
			bean.setSuccess(false);
			
			e.printStackTrace();
		} catch(Exception e) {
			bean.setSuccess(false);
			e.printStackTrace();
		}
		return bean;
	}
	
	private int parseOrZero(String value) {
	    if (value == null || value.trim().isEmpty()) {
	        return 0;
	    }
	    return (int) Double.parseDouble(value);
	}


	@Override
	public boolean delete(String agentAgreementId) {
		// TODO Auto-generated method stub
		boolean isDeleted = false;
		Boolean isSuccess = false;
		companyDocRegResultBean reportResultBean =new companyDocRegResultBean();

		 

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
//			agencyAgreementBean oldbean = getedit(agentAgreementId); 
			jdbcTemplate.update(companyDocRegQueryUtil.DELETE, agentAgreementId);
			//UserLog userLog = userlogDao.userLogForDelete(oldbean, agentAgreementId, userDetails.getUserId());

			
			isDeleted = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			reportResultBean.setSuccess(isSuccess);	
	    	LOGGER.error("Error in delete", e);
		}
		return isDeleted;
	}
	@Override
	public companyDocRegBean getedit(String slotagreementnumber) {
	    // 1. Initialize an empty bean (to return null or empty if not found)
		companyDocRegBean reportBean = null; 

	    try {
	        List<companyDocRegBean> list = jdbcTemplate.query(
	        		companyDocRegQueryUtil.EDIT,
	                new Object[] { slotagreementnumber },
	                new BeanPropertyRowMapper<companyDocRegBean>(companyDocRegBean.class)
	        );
	        List<companyDocRegBean> listdtl = jdbcTemplate.query(
	        		companyDocRegQueryUtil.EDIT_File,
	                new Object[] { slotagreementnumber },
	                new BeanPropertyRowMapper<companyDocRegBean>(companyDocRegBean.class)
	         );
	        if (list != null && list.size() > 0) {
	            reportBean = list.get(0);
	            reportBean.setAttachments(listdtl); 
	            
	        }
	        
	    } catch (DataAccessException e) {
	        e.printStackTrace();
	        LOGGER.error("Error in edit", e);
	    }

	    return reportBean;
	}


	@Override
	public companyDocRegBean update(companyDocRegBean bean, List<MultipartFile> fileList) {
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			String dateStr = normalizeDate(bean.getIssueDate());
			String dateStr2 = normalizeOptionalDate(bean.getExpiryDate());
			
			jdbcTemplate.update(companyDocRegQueryUtil.UPDATE_HDR,bean.getDocumentName(),bean.getDocumentNumber(),
					bean.getIssuingAuthority(),dateStr,dateStr2,bean.getStatus(),
					bean.getRemarks(),bean.getDocType(),userDetails.getUsername(),bean.getDocumentId());
			List<companyDocRegBean> attachmentList = new ArrayList<>();

			
			String filepath = null;

			if (fileList != null && !fileList.isEmpty()) {
			    for (MultipartFile file : fileList) {

			        filepath = ConfigurationProps.exportFilesPath + "/CompanyDocument/" + bean.getDocumentId();

			        File checkfile = new File(filepath);
			        if (!checkfile.exists()) {
			            checkfile.mkdirs();
			        }

			        String fileName = file.getOriginalFilename();
			        String filePath = filepath + "/" + fileName;

			        File serverFile = new File(filePath);

			        try (BufferedOutputStream stream =
			                     new BufferedOutputStream(new FileOutputStream(serverFile))) {

			            stream.write(file.getBytes());

			            // ✅ map attachment
			            companyDocRegBean attachment = new companyDocRegBean();
			            attachment.setFileName(fileName);
			            attachment.setFilePath(filePath);

			            attachmentList.add(attachment);

			        } catch (IOException e) {
			            e.printStackTrace();
			        }
			    }
			}
			bean.setAttachments(attachmentList);

			if(bean.getAttachments() != null) {
				for(companyDocRegBean documentDtl: bean.getAttachments()) {
					
						jdbcTemplate.update(companyDocRegQueryUtil.SAVE_DOCUMENT_DTL, bean.getDocumentId(), documentDtl.getFilePath(), documentDtl.getFileName(), userDetails.getUserId());
					
				}
			}

			bean.setSuccess(true);
		} catch (Exception e) {
			bean.setSuccess(false);
			e.printStackTrace();
		
		}
		return bean;
	}

	private String normalizeOptionalDate(String value) {
		if (value == null || value.trim().isEmpty()) {
			return null;
		}
		return normalizeDate(value);
	}

	private String normalizeDate(String value) {
		if (value == null || value.trim().length() < 10) {
			throw new IllegalArgumentException("Date must be provided in dd/MM/yyyy or yyyy-MM-dd format");
		}

		String dateValue = value.trim().substring(0, 10);
		try {
			return LocalDate.parse(dateValue, DISPLAY_DATE_FORMATTER).format(DISPLAY_DATE_FORMATTER);
		} catch (DateTimeParseException e) {
			return LocalDate.parse(dateValue, DateTimeFormatter.ISO_LOCAL_DATE).format(DISPLAY_DATE_FORMATTER);
		}
	}


	



}
