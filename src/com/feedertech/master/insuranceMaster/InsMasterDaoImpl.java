package com.feedertech.master.insuranceMaster;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.activation.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.apache.log4j.Logger;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;
import com.mongodb.DuplicateKeyException;

@Repository
@Transactional
public class InsMasterDaoImpl implements InsMasterDao{

    private final static Logger LOGGER = Logger.getLogger(InsMasterDaoImpl.class);

    @Autowired
    JdbcTemplate jdbcTemplate;
    
    @Autowired
    UserLogDAO userlogDao;
    
    @Override
    public List<InsMasterBean> getList() throws Exception {
        List<InsMasterBean> list = new ArrayList<InsMasterBean>();
        try {
            list = jdbcTemplate.query(InsMasterQueryUtil.GET_LIST, new BeanPropertyRowMapper<InsMasterBean>(InsMasterBean.class));
        } catch(Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public InsMasterBean Save(InsMasterBean bean, List<MultipartFile> fileList) {
        try {
            int maxseq = jdbcTemplate.queryForObject(InsMasterQueryUtil.GET_MAX_SEQ, Integer.class);
            String documentId = String.format("LDR%04d", maxseq + 1);
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            
            LocalDate policyStartDate = bean.getPolicyStartDate() != null
                    ? LocalDate.parse(bean.getPolicyStartDate().substring(0, 10))
                    : null;

            LocalDate policyExpiryDate = bean.getPolicyExpiryDate() != null
                    ? LocalDate.parse(bean.getPolicyExpiryDate().substring(0, 10))
                    : null;

            jdbcTemplate.update(
                    InsMasterQueryUtil.INSERT_HDR,
                    documentId,
                    bean.getCompany(),
                    bean.getPolicyNumber(),
                    bean.getInsuranceType(),
                    bean.getInsuranceCompany(),
                    policyStartDate,
                    policyExpiryDate,
                    bean.getCoverageAmount(),
                    bean.getPremiumAmount(),
                    bean.getPaymentInterval(),
                    bean.getPolicyStatus(),
                    userDetails.getUsername()
                    );
            
            
        	for(InsMasterDetailBean dtl: bean.getDetailList()) {

				// Item 10 (Option A): claim_type is the second placeholder
				jdbcTemplate.update(InsMasterQueryUtil.INSERT_DTL, documentId, dtl.getClaimType(), dtl.getRiskType(), dtl.getRiskReference(), dtl.getDeductibleUsd(), dtl.getNilDeductible(), dtl.getLimitOfLiability(), dtl.getNilLoL(), dtl.getLimitPerYear(), dtl.getNilLpY());
			}
            
            List<InsMasterBean> attachmentList = new ArrayList<>();
            String filepath = null;

            if (fileList != null && !fileList.isEmpty()) {
                for (MultipartFile file : fileList) {
                    filepath = ConfigurationProps.exportFilesPath + "/InsuranceDoc/" + documentId;
                    File checkfile = new File(filepath);
                    if (!checkfile.exists()) {
                        checkfile.mkdirs();
                    }

                    String fileName = file.getOriginalFilename();
                    String filePath = filepath + "/" + fileName;
                    File serverFile = new File(filePath);

                    try (BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile))) {
                        stream.write(file.getBytes());
                        InsMasterBean attachment = new InsMasterBean();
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
                for(InsMasterBean documentDtl : bean.getAttachments()) {
                    jdbcTemplate.update(InsMasterQueryUtil.SAVE_DOCUMENT_DTL, documentId, documentDtl.getFileName(), documentDtl.getFilePath(), userDetails.getUsername());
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
            jdbcTemplate.update(InsMasterQueryUtil.DELETE_ATTACHMENT, documentId);
            
            jdbcTemplate.update(InsMasterQueryUtil.DELETE_DTL_ALL, documentId);

            jdbcTemplate.update(InsMasterQueryUtil.DELETE, documentId);
            isDeleted = true;
        } catch(Exception e) {
            e.printStackTrace();
            LOGGER.error("Error in delete", e);
        }
        return isDeleted;
    }

    @Override
    public InsMasterBean getedit(String documentId) throws Exception {
        InsMasterBean reportBean = null; 
        try {
            List<InsMasterBean> list = jdbcTemplate.query(
                    InsMasterQueryUtil.EDIT,
                    new Object[] { documentId },
                    new BeanPropertyRowMapper<InsMasterBean>(InsMasterBean.class)
            );
            
            List<InsMasterDetailBean> listDetail = jdbcTemplate.query(
                    InsMasterQueryUtil.EDIT_DTL,
                    new Object[] { documentId },
                    new BeanPropertyRowMapper<InsMasterDetailBean>(InsMasterDetailBean.class)
            );
            
            List<InsMasterBean> listdtl = jdbcTemplate.query(
                    InsMasterQueryUtil.EDIT_File,
                    new Object[] { documentId },
                    new BeanPropertyRowMapper<InsMasterBean>(InsMasterBean.class)
            );
            if (list != null && list.size() > 0) {
                reportBean = list.get(0);
                reportBean.setAttachments(listdtl); 
                reportBean.setDetailList(listDetail);
            }
        } catch (DataAccessException e) {
            e.printStackTrace();
            LOGGER.error("Error in edit", e);
        }
        return reportBean;
    }

    @Override
    public InsMasterBean update(InsMasterBean bean, List<MultipartFile> fileList) throws Exception {
        try {
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            LocalDate policyStartDate = bean.getPolicyStartDate() != null
                    ? LocalDate.parse(bean.getPolicyStartDate().substring(0, 10))
                    : null;

            LocalDate policyExpiryDate = bean.getPolicyExpiryDate() != null
                    ? LocalDate.parse(bean.getPolicyExpiryDate().substring(0, 10))
                    : null;
                    
            String deletedIds = "";
            if(bean.getDeletedList() != null) {
	            for(String id: bean.getDeletedList()) {
	            	deletedIds += id + ",";
	            }
            }

            jdbcTemplate.update(InsMasterQueryUtil.DELETE_DTL, deletedIds);

            jdbcTemplate.update(
                    InsMasterQueryUtil.UPDATE_HDR,
                    bean.getCompany(), bean.getPolicyNumber(), bean.getInsuranceType(), bean.getInsuranceCompany(), policyStartDate,policyExpiryDate, bean.getCoverageAmount(),
                    bean.getPremiumAmount(), bean.getPaymentInterval(),bean.getPolicyStatus(), userDetails.getUsername(),  bean.getInsDocId() );
            
        	for(InsMasterDetailBean dtl: bean.getDetailList()) {
        		if(dtl.getDtlId() == null) {
    				// Item 10 (Option A): include claim_type
    				jdbcTemplate.update(InsMasterQueryUtil.INSERT_DTL, bean.getInsDocId(), dtl.getClaimType(), dtl.getRiskType(), dtl.getRiskReference(), dtl.getDeductibleUsd(), dtl.getNilDeductible(), dtl.getLimitOfLiability(), dtl.getNilLoL(), dtl.getLimitPerYear(), dtl.getNilLpY());
        		} else {
        			jdbcTemplate.update(InsMasterQueryUtil.UPDATE_DTL, dtl.getClaimType(), dtl.getRiskType(), dtl.getRiskReference(), dtl.getDeductibleUsd(), dtl.getNilDeductible(), dtl.getLimitOfLiability(), dtl.getNilLoL(), dtl.getLimitPerYear(), dtl.getNilLpY(), Integer.parseInt(dtl.getDtlId()));
        		}
			}
            
            List<InsMasterBean> attachmentList = new ArrayList<>();
            String filepath = null;

            if (fileList != null && !fileList.isEmpty()) {
                for (MultipartFile file : fileList) {
                    filepath = ConfigurationProps.exportFilesPath + "/InsuranceDoc/" + bean.getInsDocId();
                    File checkfile = new File(filepath);
                    if (!checkfile.exists()) {
                        checkfile.mkdirs();
                    }

                    String fileName = file.getOriginalFilename();
                    String filePath = filepath + "/" + fileName;
                    File serverFile = new File(filePath);

                    try (BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile))) {
                        stream.write(file.getBytes());
                        InsMasterBean attachment = new InsMasterBean();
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
                for(InsMasterBean documentDtl : bean.getAttachments()) {
                    jdbcTemplate.update(InsMasterQueryUtil.SAVE_DOCUMENT_DTL, bean.getInsDocId(), documentDtl.getFileName(), documentDtl.getFilePath(), userDetails.getUsername());
                }
            }

            bean.setSuccess(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bean;
    }
    
    @Override
    public List<SelectivityBean> getRiskTypeDropDown() throws Exception {
        List<SelectivityBean> list = new ArrayList<SelectivityBean>();
        try {
            list = jdbcTemplate.query(InsMasterQueryUtil.GET_RISK_TYPE_DROPDOWN, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
        } catch(Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    @Override
    public List<SelectivityBean> getRiskReferenceDropDown() throws Exception {
        List<SelectivityBean> list = new ArrayList<SelectivityBean>();
        try {
            list = jdbcTemplate.query(InsMasterQueryUtil.GET_RISK_REFERENCE_DROPDOWN, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
        } catch(Exception e) {
            e.printStackTrace();
        }
        return list;
    }


}
