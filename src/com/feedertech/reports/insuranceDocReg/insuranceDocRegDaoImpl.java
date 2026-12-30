package com.feedertech.reports.insuranceDocReg;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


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
public class insuranceDocRegDaoImpl implements insuranceDocRegDao{

    private final static Logger LOGGER = Logger.getLogger(insuranceDocRegDaoImpl.class);

    @Autowired
    JdbcTemplate jdbcTemplate;

   
    @Autowired
    UserLogDAO userlogDao;
    
    @Override
    public List<insuranceDocRegBean> getList() throws Exception {
        List<insuranceDocRegBean> list = new ArrayList<insuranceDocRegBean>();
        try {
            list = jdbcTemplate.query(insuranceDocRegQueryUtil.GET_LIST, new BeanPropertyRowMapper<insuranceDocRegBean>(insuranceDocRegBean.class));
        } catch(Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public insuranceDocRegBean Save(insuranceDocRegBean bean, List<MultipartFile> fileList) {
        try {
            int maxseq = jdbcTemplate.queryForObject(insuranceDocRegQueryUtil.GET_MAX_SEQ, Integer.class);
            String documentId = String.format("LDR%04d", maxseq + 1);
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            
            LocalDate policyStartDate = bean.getPolicyStartDate() != null
                    ? LocalDate.parse(bean.getPolicyStartDate().substring(0, 10))
                    : null;

            LocalDate policyExpiryDate = bean.getPolicyExpiryDate() != null
                    ? LocalDate.parse(bean.getPolicyExpiryDate().substring(0, 10))
                    : null;

            jdbcTemplate.update(
                    insuranceDocRegQueryUtil.INSERT_HDR,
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
            List<insuranceDocRegBean> attachmentList = new ArrayList<>();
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
                        insuranceDocRegBean attachment = new insuranceDocRegBean();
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
                for(insuranceDocRegBean documentDtl : bean.getAttachments()) {
                    jdbcTemplate.update(insuranceDocRegQueryUtil.SAVE_DOCUMENT_DTL, documentId, documentDtl.getFileName(), documentDtl.getFilePath(), userDetails.getUsername());
                }
            }

            // 2026-05-22 (UAT review): save deductible-detail rows (claim_type tagged)
            if (bean.getDetailList() != null) {
                for (insuranceDocRegDetailBean dtl : bean.getDetailList()) {
                    jdbcTemplate.update(insuranceDocRegQueryUtil.INSERT_DTL,
                        documentId,
                        dtl.getClaimType(),
                        dtl.getRiskType(),
                        dtl.getRiskReference(),
                        dtl.getDeductibleUsd(),
                        dtl.getNilDeductible(),
                        dtl.getLimitOfLiability(),
                        dtl.getNilLoL(),
                        dtl.getLimitPerYear(),
                        dtl.getNilLpY());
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
            jdbcTemplate.update(insuranceDocRegQueryUtil.DELETE_ATTACHMENT, documentId);
            
            jdbcTemplate.update(insuranceDocRegQueryUtil.DELETE, documentId);
            isDeleted = true;
        } catch(Exception e) {
            e.printStackTrace();
            LOGGER.error("Error in delete", e);
        }
        return isDeleted;
    }

    @Override
    public insuranceDocRegBean getedit(String documentId) throws Exception {
        insuranceDocRegBean reportBean = null; 
        try {
            List<insuranceDocRegBean> list = jdbcTemplate.query(
                    insuranceDocRegQueryUtil.EDIT,
                    new Object[] { documentId },
                    new BeanPropertyRowMapper<insuranceDocRegBean>(insuranceDocRegBean.class)
            );
            List<insuranceDocRegBean> listdtl = jdbcTemplate.query(
                    insuranceDocRegQueryUtil.EDIT_File,
                    new Object[] { documentId },
                    new BeanPropertyRowMapper<insuranceDocRegBean>(insuranceDocRegBean.class)
            );
            // 2026-05-22 (UAT review): also load the deductible-detail grid
            List<insuranceDocRegDetailBean> detailList = jdbcTemplate.query(
                    insuranceDocRegQueryUtil.EDIT_DTL,
                    new Object[] { documentId },
                    new BeanPropertyRowMapper<insuranceDocRegDetailBean>(insuranceDocRegDetailBean.class)
            );
            if (list != null && list.size() > 0) {
                reportBean = list.get(0);
                reportBean.setAttachments(listdtl);
                reportBean.setDetailList(detailList);
            }
        } catch (DataAccessException e) {
            e.printStackTrace();
            LOGGER.error("Error in edit", e);
        }
        return reportBean;
    }

    @Override
    public insuranceDocRegBean update(insuranceDocRegBean bean, List<MultipartFile> fileList) throws Exception {
        try {
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            LocalDate policyStartDate = bean.getPolicyStartDate() != null
                    ? LocalDate.parse(bean.getPolicyStartDate().substring(0, 10))
                    : null;

            LocalDate policyExpiryDate = bean.getPolicyExpiryDate() != null
                    ? LocalDate.parse(bean.getPolicyExpiryDate().substring(0, 10))
                    : null;

            jdbcTemplate.update(
                    insuranceDocRegQueryUtil.UPDATE_HDR,
                    bean.getCompany(), bean.getPolicyNumber(), bean.getInsuranceType(), bean.getInsuranceCompany(), policyStartDate,policyExpiryDate, bean.getCoverageAmount(),
                    bean.getPremiumAmount(), bean.getPaymentInterval(),bean.getPolicyStatus(), userDetails.getUsername(),  bean.getInsDocId() );
            
            List<insuranceDocRegBean> attachmentList = new ArrayList<>();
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
                        insuranceDocRegBean attachment = new insuranceDocRegBean();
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
                for(insuranceDocRegBean documentDtl : bean.getAttachments()) {
                    jdbcTemplate.update(insuranceDocRegQueryUtil.SAVE_DOCUMENT_DTL, bean.getInsDocId(), documentDtl.getFileName(), documentDtl.getFilePath(), userDetails.getUsername());
                }
            }

            // 2026-05-22 (UAT review): handle deductible-detail rows on update.
            //  - rows the user marked for delete come back in deletedList
            //  - rows with no dtlId are new -> INSERT
            //  - rows with a dtlId already exist  -> UPDATE
            if (bean.getDeletedList() != null && !bean.getDeletedList().isEmpty()) {
                jdbcTemplate.update(insuranceDocRegQueryUtil.DELETE_DTL,
                    String.join(",", bean.getDeletedList()));
            }
            if (bean.getDetailList() != null) {
                for (insuranceDocRegDetailBean dtl : bean.getDetailList()) {
                    if (dtl.getDtlId() == null || dtl.getDtlId().isEmpty()) {
                        jdbcTemplate.update(insuranceDocRegQueryUtil.INSERT_DTL,
                            bean.getInsDocId(),
                            dtl.getClaimType(),
                            dtl.getRiskType(),
                            dtl.getRiskReference(),
                            dtl.getDeductibleUsd(),
                            dtl.getNilDeductible(),
                            dtl.getLimitOfLiability(),
                            dtl.getNilLoL(),
                            dtl.getLimitPerYear(),
                            dtl.getNilLpY());
                    } else {
                        jdbcTemplate.update(insuranceDocRegQueryUtil.UPDATE_DTL,
                            dtl.getClaimType(),
                            dtl.getRiskType(),
                            dtl.getRiskReference(),
                            dtl.getDeductibleUsd(),
                            dtl.getNilDeductible(),
                            dtl.getLimitOfLiability(),
                            dtl.getNilLoL(),
                            dtl.getLimitPerYear(),
                            dtl.getNilLpY(),
                            Integer.parseInt(dtl.getDtlId()));
                    }
                }
            }

            bean.setSuccess(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bean;
    }

    // 2026-05-22 (UAT review): dropdowns for the merged deductible-detail grid
    @Override
    public List<SelectivityBean> getRiskTypeDropDown() {
        try {
            return jdbcTemplate.query(insuranceDocRegQueryUtil.GET_RISK_TYPE_DROPDOWN,
                new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<SelectivityBean> getRiskReferenceDropDown() {
        try {
            return jdbcTemplate.query(insuranceDocRegQueryUtil.GET_RISK_REFERENCE_DROPDOWN,
                new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<SelectivityBean> getClaimTypeDropDown() {
        try {
            return jdbcTemplate.query(insuranceDocRegQueryUtil.GET_CLAIM_TYPE_DROPDOWN,
                new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

}
