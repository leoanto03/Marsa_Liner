package com.feedertech.master.ownershipDocReg;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;
@Repository
@Transactional
public class ownershipDocRegDaoImpl implements ownershipDocRegDao{

	private final static Logger LOGGER = Logger.getLogger(ownershipDocRegDaoImpl.class);

    @Autowired
    JdbcTemplate jdbcTemplate;

  
    @Autowired
    UserLogDAO userlogDao;
	
	@Override
	public ownershipDocRegBean update(ownershipDocRegBean bean, List<MultipartFile> fileList) throws Exception {
		try {
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String dateStr = bean.getIssueDate() != null ? LocalDate.parse(bean.getIssueDate().substring(0, 10)).format(formatter) : null;
            String dateStr2 = bean.getExpiryDate() != null ? LocalDate.parse(bean.getExpiryDate().substring(0, 10)).format(formatter) : null;
            
            jdbcTemplate.update(ownershipDocRegQueryUtil.UPDATE_HDR, bean.getDocumentName(), bean.getDocumentNumber(),bean.getAssetType(),
                    bean.getIssuingAuthority(), dateStr, dateStr2, bean.getStatus(),
                    bean.getRemarks(), userDetails.getUsername(), bean.getDocumentId());
            
            List<ownershipDocRegBean> attachmentList = new ArrayList<>();
            String filepath = null;

            if (fileList != null && !fileList.isEmpty()) {
                for (MultipartFile file : fileList) {
                    filepath = ConfigurationProps.exportFilesPath + "/LeaseDocument/" + bean.getDocumentId();
                    File checkfile = new File(filepath);
                    if (!checkfile.exists()) {
                        checkfile.mkdirs();
                    }

                    String fileName = file.getOriginalFilename();
                    String filePath = filepath + "/" + fileName;
                    File serverFile = new File(filePath);

                    try (BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile))) {
                        stream.write(file.getBytes());
                        ownershipDocRegBean attachment = new ownershipDocRegBean();
                        attachment.setFileName(fileName);
                        attachment.setFilePath(filePath);
                        attachmentList.add(attachment);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
            bean.setAttachments(attachmentList);

            if (bean.getAttachments() != null) {
                for(ownershipDocRegBean documentDtl : bean.getAttachments()) {
                    jdbcTemplate.update(ownershipDocRegQueryUtil.SAVE_DOCUMENT_DTL, bean.getDocumentId(), documentDtl.getFileName(), documentDtl.getFilePath(), userDetails.getUsername());
                }
            }

            bean.setSuccess(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bean;
	}

	@Override
	public ownershipDocRegBean getedit(String documentId) throws Exception {
		ownershipDocRegBean reportBean = null; 
        try {
            List<ownershipDocRegBean> list = jdbcTemplate.query(
                    ownershipDocRegQueryUtil.EDIT,
                    new Object[] { documentId },
                    new BeanPropertyRowMapper<ownershipDocRegBean>(ownershipDocRegBean.class)
            );
            List<ownershipDocRegBean> listdtl = jdbcTemplate.query(
                    ownershipDocRegQueryUtil.EDIT_File,
                    new Object[] { documentId },
                    new BeanPropertyRowMapper<ownershipDocRegBean>(ownershipDocRegBean.class)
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
	public boolean delete(String documentId) throws Exception {
		boolean isDeleted = false;
        try {
            jdbcTemplate.update(ownershipDocRegQueryUtil.DELETE_ATTACHMENT, documentId);
            
            jdbcTemplate.update(ownershipDocRegQueryUtil.DELETE, documentId);
            isDeleted = true;
        } catch(Exception e) {
            e.printStackTrace();
            LOGGER.error("Error in delete", e);
        }
        return isDeleted;
	}

	@Override
	public ownershipDocRegBean Save(ownershipDocRegBean bean, List<MultipartFile> fileList) throws Exception {
		try {
            int maxseq = jdbcTemplate.queryForObject(ownershipDocRegQueryUtil.GET_MAX_SEQ, Integer.class);
            String DocumentId = String.format("ODR%04d", maxseq + 1);
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String dateStr = bean.getIssueDate() != null ? LocalDate.parse(bean.getIssueDate().substring(0, 10)).format(formatter) : null;
            String dateStr2 = bean.getExpiryDate() != null ? LocalDate.parse(bean.getExpiryDate().substring(0, 10)).format(formatter) : null;

            jdbcTemplate.update(ownershipDocRegQueryUtil.INSERT_HDR, DocumentId, bean.getDocumentName(), bean.getDocumentNumber(),bean.getAssetType(),
                    bean.getIssuingAuthority(), dateStr, dateStr2, bean.getStatus(), bean.getRemarks(), userDetails.getUsername());
            
            List<ownershipDocRegBean> attachmentList = new ArrayList<>();
            String filepath = null;

            if (fileList != null && !fileList.isEmpty()) {
                for (MultipartFile file : fileList) {
                    filepath = ConfigurationProps.exportFilesPath + "/LeaseDocument/" + DocumentId;
                    File checkfile = new File(filepath);
                    if (!checkfile.exists()) {
                        checkfile.mkdirs();
                    }

                    String fileName = file.getOriginalFilename();
                    String filePath = filepath + "/" + fileName;
                    File serverFile = new File(filePath);

                    try (BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile))) {
                        stream.write(file.getBytes());
                        ownershipDocRegBean attachment = new ownershipDocRegBean();
                        attachment.setFileName(fileName);
                        attachment.setFilePath(filePath);
                        attachmentList.add(attachment);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
            bean.setAttachments(attachmentList);

            if (bean.getAttachments() != null) {
                for(ownershipDocRegBean documentDtl : bean.getAttachments()) {
                    jdbcTemplate.update(ownershipDocRegQueryUtil.SAVE_DOCUMENT_DTL, DocumentId, documentDtl.getFileName(), documentDtl.getFilePath(), userDetails.getUsername());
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

	@Override
	public List<ownershipDocRegBean> getList() throws Exception {
		// TODO Auto-generated method stub
		List <ownershipDocRegBean> list = new ArrayList<ownershipDocRegBean>();
		try {
			list=jdbcTemplate.query(ownershipDocRegQueryUtil.GET_LIST, new BeanPropertyRowMapper<ownershipDocRegBean>(ownershipDocRegBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public boolean uploadSigned(String documentId, MultipartFile file) throws Exception {
		String dir = ConfigurationProps.exportFilesPath + "/OwnershipSigned/" + documentId;
		File checkfile = new File(dir);
		if (!checkfile.exists()) {
			checkfile.mkdirs();
		}
		String fileName = file.getOriginalFilename();
		String filePath = dir + "/" + fileName;
		try (BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(new File(filePath)))) {
			stream.write(file.getBytes());
		}
		jdbcTemplate.update(ownershipDocRegQueryUtil.UPLOAD_SIGNED, filePath, fileName, documentId);
		return true;
	}



}
