package com.feedertech.reports.creditAgreementReg;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

public interface creditAgreementRegDao {

    List<creditAgreementRegBean> getCreditAgreementList();

    creditAgreementRegBean creditAgreementSave(creditAgreementRegBean bean, List<MultipartFile> fileList);

    boolean delete(String creditId);

    creditAgreementRegBean getedit(String creditId);

    creditAgreementRegBean update(creditAgreementRegBean bean, List<MultipartFile> fileList);

    List<creditAgreementRegResultBean> getPayerList();

    List<creditAgreementRegResultBean> getCurrencyList();

    Map<String, Object> getPayerCredit(String payerCode);
}
