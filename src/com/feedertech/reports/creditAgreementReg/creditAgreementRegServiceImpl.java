package com.feedertech.reports.creditAgreementReg;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.UserLogDAO;

@Service
public class creditAgreementRegServiceImpl implements creditAgreementRegService {

    @Autowired
    private creditAgreementRegDao creditAgreementDao;

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    UserLogDAO userlogDao;

    @Override
    public List<creditAgreementRegBean> getCreditAgreementList() {
        return creditAgreementDao.getCreditAgreementList();
    }

    @Override
    public creditAgreementRegBean creditAgreementSave(creditAgreementRegBean bean, List<MultipartFile> fileList) {
        return creditAgreementDao.creditAgreementSave(bean, fileList);
    }

    @Override
    public boolean delete(String creditId) {
        return creditAgreementDao.delete(creditId);
    }

    @Override
    public creditAgreementRegBean getedit(String creditId) {
        return creditAgreementDao.getedit(creditId);
    }

    @Override
    public creditAgreementRegBean update(creditAgreementRegBean bean, List<MultipartFile> fileList) {
        return creditAgreementDao.update(bean, fileList);
    }

    @Override
    public List<creditAgreementRegResultBean> getPayerList() {
        return creditAgreementDao.getPayerList();
    }

    @Override
    public List<creditAgreementRegResultBean> getCurrencyList() {
        return creditAgreementDao.getCurrencyList();
    }

    @Override
    public Map<String, Object> getPayerCredit(String payerCode) {
        return creditAgreementDao.getPayerCredit(payerCode);
    }
}
