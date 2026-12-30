package com.feedertech.reports.creditAgreementReg;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "/app/creditAgreementReg")
public class creditAgreementRegController {

    private final static Logger LOGGER = LoggerFactory.getLogger(creditAgreementRegController.class);

    @Autowired
    private creditAgreementRegService creditAgreementService;

    @Autowired
    JdbcTemplate jdbcTemplate;

    @RequestMapping("/creditAgreementList")
    public @ResponseBody List<creditAgreementRegBean> getList() {
        List<creditAgreementRegBean> list = new ArrayList<>();
        try {
            list = creditAgreementService.getCreditAgreementList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @RequestMapping(value = "/creditAgreementSave")
    public @ResponseBody creditAgreementRegBean creditAgreementSave(
            @RequestParam(value = "files", required = false) List<MultipartFile> fileList,
            @RequestParam("data") String data, HttpServletRequest request) throws CustomException {
        creditAgreementRegBean newBean = new creditAgreementRegBean();
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            creditAgreementRegBean bean = objectMapper.readValue(data, new TypeReference<creditAgreementRegBean>() {});
            creditAgreementService.creditAgreementSave(bean, fileList);
            newBean.setSuccess(true);
        } catch (Exception e) {
            LOGGER.error("Error", e);
            throw new CustomException();
        }
        return newBean;
    }

    @RequestMapping(value = "/delete")
    public boolean deleteState(@RequestParam("creditId") String creditId) {
        boolean isDeleted = false;
        try {
            isDeleted = creditAgreementService.delete(creditId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isDeleted;
    }

    @RequestMapping(value = "/edit")
    public creditAgreementRegBean getedit(@RequestParam("creditId") String creditId) {
        creditAgreementRegBean bean = new creditAgreementRegBean();
        bean = creditAgreementService.getedit(creditId);
        return bean;
    }

    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public @ResponseBody creditAgreementRegBean update(
            @RequestParam(value = "files", required = false) List<MultipartFile> fileList,
            @RequestParam("data") String data, HttpServletRequest request) throws CustomException {
        creditAgreementRegBean resultBean = new creditAgreementRegBean();
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            creditAgreementRegBean bean = objectMapper.readValue(data, new TypeReference<creditAgreementRegBean>() {});
            resultBean = creditAgreementService.update(bean, fileList);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultBean;
    }

    @RequestMapping(value = "/view", method = RequestMethod.POST)
    public @ResponseBody creditAgreementRegBean view(@RequestParam("creditId") String creditId) {
        return creditAgreementService.getedit(creditId);
    }

    @RequestMapping(value = "/getPayerList")
    public @ResponseBody List<creditAgreementRegResultBean> getPayerList() {
        return creditAgreementService.getPayerList();
    }

    @RequestMapping(value = "/getCurrencyList")
    public @ResponseBody List<creditAgreementRegResultBean> getCurrencyList() {
        return creditAgreementService.getCurrencyList();
    }

    @RequestMapping(value = "/getPayerCredit")
    public @ResponseBody Map<String, Object> getPayerCredit(@RequestParam("payerCode") String payerCode) {
        return creditAgreementService.getPayerCredit(payerCode);
    }
}
