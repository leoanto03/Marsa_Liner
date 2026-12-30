package com.feedertech.reports.leaseDocReg;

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
public class leaseDocRegDaoImpl implements leaseDocRegDao{

    private final static Logger LOGGER = Logger.getLogger(leaseDocRegDaoImpl.class);

    @Autowired
    JdbcTemplate jdbcTemplate;

   
    @Autowired
    UserLogDAO userlogDao;
    
    @Override
    public List<leaseDocRegBean> getList() throws Exception {
        List<leaseDocRegBean> list = new ArrayList<leaseDocRegBean>();
        try {
            list = jdbcTemplate.query(leaseDocRegQueryUtil.GET_LIST, new BeanPropertyRowMapper<leaseDocRegBean>(leaseDocRegBean.class));
        } catch(Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public leaseDocRegBean Save(leaseDocRegBean bean, List<MultipartFile> fileList) {
        try {
            int maxseq = jdbcTemplate.queryForObject(leaseDocRegQueryUtil.GET_MAX_SEQ, Integer.class);
            String DocumentId = String.format("LDR%04d", maxseq + 1);
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String dateStr = bean.getIssueDate() != null ? LocalDate.parse(bean.getIssueDate().substring(0, 10)).format(formatter) : null;
            String dateStr2 = bean.getExpiryDate() != null ? LocalDate.parse(bean.getExpiryDate().substring(0, 10)).format(formatter) : null;

            jdbcTemplate.update(leaseDocRegQueryUtil.INSERT_HDR, DocumentId, bean.getDocumentName(), bean.getDocumentNumber(),
                    bean.getIssuingAuthority(), dateStr, dateStr2, bean.getStatus(), bean.getRemarks(), userDetails.getUsername());
            
            List<leaseDocRegBean> attachmentList = new ArrayList<>();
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
                        leaseDocRegBean attachment = new leaseDocRegBean();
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
                for(leaseDocRegBean documentDtl : bean.getAttachments()) {
                    jdbcTemplate.update(leaseDocRegQueryUtil.SAVE_DOCUMENT_DTL, DocumentId, documentDtl.getFileName(), documentDtl.getFilePath(), userDetails.getUsername());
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
    public boolean delete(String documentId) throws Exception {
        boolean isDeleted = false;
        try {
            jdbcTemplate.update(leaseDocRegQueryUtil.DELETE_ATTACHMENT, documentId);
            
            jdbcTemplate.update(leaseDocRegQueryUtil.DELETE, documentId);
            isDeleted = true;
        } catch(Exception e) {
            e.printStackTrace();
            LOGGER.error("Error in delete", e);
        }
        return isDeleted;
    }

    @Override
    public leaseDocRegBean getedit(String documentId) throws Exception {
        leaseDocRegBean reportBean = null; 
        try {
            List<leaseDocRegBean> list = jdbcTemplate.query(
                    leaseDocRegQueryUtil.EDIT,
                    new Object[] { documentId },
                    new BeanPropertyRowMapper<leaseDocRegBean>(leaseDocRegBean.class)
            );
            List<leaseDocRegBean> listdtl = jdbcTemplate.query(
                    leaseDocRegQueryUtil.EDIT_File,
                    new Object[] { documentId },
                    new BeanPropertyRowMapper<leaseDocRegBean>(leaseDocRegBean.class)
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
    public leaseDocRegBean update(leaseDocRegBean bean, List<MultipartFile> fileList) throws Exception {
        try {
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String dateStr = bean.getIssueDate() != null ? LocalDate.parse(bean.getIssueDate().substring(0, 10)).format(formatter) : null;
            String dateStr2 = bean.getExpiryDate() != null ? LocalDate.parse(bean.getExpiryDate().substring(0, 10)).format(formatter) : null;
            
            jdbcTemplate.update(leaseDocRegQueryUtil.UPDATE_HDR, bean.getDocumentName(), bean.getDocumentNumber(),
                    bean.getIssuingAuthority(), dateStr, dateStr2, bean.getStatus(),
                    bean.getRemarks(), userDetails.getUsername(), bean.getDocumentId());
            
            List<leaseDocRegBean> attachmentList = new ArrayList<>();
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
                        leaseDocRegBean attachment = new leaseDocRegBean();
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
                for(leaseDocRegBean documentDtl : bean.getAttachments()) {
                    jdbcTemplate.update(leaseDocRegQueryUtil.SAVE_DOCUMENT_DTL, bean.getDocumentId(), documentDtl.getFileName(), documentDtl.getFilePath(), userDetails.getUsername());
                }
            }

            bean.setSuccess(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bean;
    }


}
