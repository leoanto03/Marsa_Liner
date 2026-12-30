package com.feedertech.reports.creditAgreementReg;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

public interface creditAgreementRegService {

    public List<creditAgreementRegBean> getCreditAgreementList();

    public creditAgreementRegBean creditAgreementSave(creditAgreementRegBean bean, List<MultipartFile> fileList);

    public boolean delete(String creditId);

    public creditAgreementRegBean getedit(String creditId);

    public creditAgreementRegBean update(creditAgreementRegBean bean, List<MultipartFile> fileList);

    public List<creditAgreementRegResultBean> getPayerList();

    public List<creditAgreementRegResultBean> getCurrencyList();

    public Map<String, Object> getPayerCredit(String payerCode);
}
