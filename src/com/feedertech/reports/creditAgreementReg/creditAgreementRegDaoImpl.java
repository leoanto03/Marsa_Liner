package com.feedertech.reports.creditAgreementReg;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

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
public class creditAgreementRegDaoImpl implements creditAgreementRegDao {
    private final static Logger LOGGER = Logger.getLogger(creditAgreementRegDaoImpl.class);

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    DataSource dataSource;

    @Autowired
    UserLogDAO userlogDao;

    @Override
    public List<creditAgreementRegBean> getCreditAgreementList() {
        List<creditAgreementRegBean> list = new ArrayList<creditAgreementRegBean>();
        try {
            JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
            list = jdbcTemplate.query(creditAgreementRegQueryUtil.List_Page,
                    new BeanPropertyRowMapper<creditAgreementRegBean>(creditAgreementRegBean.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public creditAgreementRegBean creditAgreementSave(creditAgreementRegBean bean, List<MultipartFile> fileList) {
        try {
            int maxseq = jdbcTemplate.queryForObject(creditAgreementRegQueryUtil.GET_MAX_SEQ, Integer.class);

            String creditId = String.format("CAR%04d", maxseq + 1);

            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            jdbcTemplate.update(creditAgreementRegQueryUtil.INSERT_HDR, creditId, bean.getPayerCode(), bean.getPayerName(),
                    bean.getAgreementDate(), bean.getCurrencyCode(), parseNumericOrNull(bean.getCreditLimit()),
                    parseNumericOrNull(bean.getCreditDays()), bean.getStatus(), bean.getRemarks(), userDetails.getUsername());

            saveAttachments(bean, fileList, creditId, userDetails);

            bean.setSuccess(true);
        } catch (DuplicateKeyException e) {
            bean.setSuccess(false);
            e.printStackTrace();
        } catch (Exception e) {
            bean.setSuccess(false);
            e.printStackTrace();
        }
        return bean;
    }

    @Override
    public boolean delete(String creditId) {
        boolean isDeleted = false;
        try {
            jdbcTemplate.update(creditAgreementRegQueryUtil.DELETE, creditId);
            isDeleted = true;
        } catch (DataAccessException e) {
            e.printStackTrace();
            LOGGER.error("Error in delete", e);
        }
        return isDeleted;
    }

    @Override
    public creditAgreementRegBean getedit(String creditId) {
        creditAgreementRegBean reportBean = null;
        try {
            List<creditAgreementRegBean> list = jdbcTemplate.query(
                    creditAgreementRegQueryUtil.EDIT,
                    new Object[] { creditId },
                    new BeanPropertyRowMapper<creditAgreementRegBean>(creditAgreementRegBean.class));
            List<creditAgreementRegBean> listdtl = jdbcTemplate.query(
                    creditAgreementRegQueryUtil.EDIT_File,
                    new Object[] { creditId },
                    new BeanPropertyRowMapper<creditAgreementRegBean>(creditAgreementRegBean.class));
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
    public creditAgreementRegBean update(creditAgreementRegBean bean, List<MultipartFile> fileList) {
        try {
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            jdbcTemplate.update(creditAgreementRegQueryUtil.UPDATE_HDR, bean.getPayerCode(), bean.getPayerName(),
                    bean.getAgreementDate(), bean.getCurrencyCode(), parseNumericOrNull(bean.getCreditLimit()),
                    parseNumericOrNull(bean.getCreditDays()), bean.getStatus(), bean.getRemarks(),
                    userDetails.getUsername(), bean.getCreditId());

            saveAttachments(bean, fileList, bean.getCreditId(), userDetails);

            bean.setSuccess(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bean;
    }

    // Writes each newly-attached file under exportFilesPath/CreditAgreement/<creditId>
    // and records a row in credit_agreement_attachment.
    private void saveAttachments(creditAgreementRegBean bean, List<MultipartFile> fileList, String creditId,
            UserDetail userDetails) {
        List<creditAgreementRegBean> attachmentList = new ArrayList<>();
        if (fileList != null && !fileList.isEmpty()) {
            for (MultipartFile file : fileList) {
                String filepath = ConfigurationProps.exportFilesPath + "/CreditAgreement/" + creditId;
                File checkfile = new File(filepath);
                if (!checkfile.exists()) {
                    checkfile.mkdirs();
                }
                String fileName = file.getOriginalFilename();
                String filePath = filepath + "/" + fileName;
                File serverFile = new File(filePath);
                try (BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile))) {
                    stream.write(file.getBytes());
                    creditAgreementRegBean attachment = new creditAgreementRegBean();
                    attachment.setFileName(fileName);
                    attachment.setFilePath(filePath);
                    attachmentList.add(attachment);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        bean.setAttachments(attachmentList);
        for (creditAgreementRegBean documentDtl : attachmentList) {
            jdbcTemplate.update(creditAgreementRegQueryUtil.SAVE_DOCUMENT_DTL, creditId,
                    documentDtl.getFileName(), documentDtl.getFilePath(), userDetails.getUserId());
        }
    }

    @Override
    public List<creditAgreementRegResultBean> getPayerList() {
        List<creditAgreementRegResultBean> list = new ArrayList<creditAgreementRegResultBean>();
        try {
            list = jdbcTemplate.query(creditAgreementRegQueryUtil.GET_PAYER_LIST,
                    new BeanPropertyRowMapper<creditAgreementRegResultBean>(creditAgreementRegResultBean.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<creditAgreementRegResultBean> getCurrencyList() {
        List<creditAgreementRegResultBean> list = new ArrayList<creditAgreementRegResultBean>();
        try {
            list = jdbcTemplate.query(creditAgreementRegQueryUtil.GET_CURRENCY_LIST,
                    new BeanPropertyRowMapper<creditAgreementRegResultBean>(creditAgreementRegResultBean.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Map<String, Object> getPayerCredit(String payerCode) {
        Map<String, Object> map = null;
        try {
            map = jdbcTemplate.queryForMap(creditAgreementRegQueryUtil.GET_PAYER_CREDIT, payerCode);
        } catch (DataAccessException e) {
            LOGGER.error("Error in getPayerCredit", e);
        }
        return map;
    }

    // Credit limit/days may arrive blank — store NULL rather than fail the numeric cast.
    private Object parseNumericOrNull(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
