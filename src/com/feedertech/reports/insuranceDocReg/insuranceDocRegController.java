package com.feedertech.reports.insuranceDocReg;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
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
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
@RestController
@RequestMapping(value ="/app/insDocReg")
public class insuranceDocRegController {

    private final static Logger LOGGER = LoggerFactory.getLogger(insuranceDocRegController.class);
    
    @Autowired
    private insuranceDocRegService service;
    
    @Autowired
    JdbcTemplate jdbcTemplate;
    
    @RequestMapping("/leaseDoclist")
    public @ResponseBody List<insuranceDocRegBean> getList() throws Exception{
        List<insuranceDocRegBean> list = new ArrayList<>();
        try {
            list = service.getList();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    @RequestMapping(value = "/leaseDocSave")        
    public @ResponseBody insuranceDocRegBean leaseDocSave(@RequestParam(value = "files", required = false) List<MultipartFile> fileList, @RequestParam("data") String data, HttpServletRequest request) throws CustomException {
        insuranceDocRegBean newBean = new insuranceDocRegBean();
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            insuranceDocRegBean bean = objectMapper.readValue(data, new TypeReference<insuranceDocRegBean>() {});
            service.Save(bean, fileList);
            newBean.setSuccess(true);
        } catch (Exception e) {
            LOGGER.error("Error", e);
            throw new CustomException();
        }
        return newBean;
    }
    
    
    @RequestMapping(value="/delete") 
    public boolean deleteState(@RequestParam("documentId") String documentId){
        boolean isDeleted = false;
        try{
            isDeleted = service.delete(documentId);
        } catch(Exception e){
            e.printStackTrace();
        }
        return isDeleted;
    }
    
    
    @RequestMapping(value="/edit") 
    public insuranceDocRegBean getedit(@RequestParam("documentId") String documentId) throws Exception {
        insuranceDocRegBean bean = new insuranceDocRegBean();
        bean = service.getedit(documentId);
        return bean;
    }
    
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public @ResponseBody insuranceDocRegBean Update(@RequestParam(value = "files", required = false) List<MultipartFile> fileList, @RequestParam("data") String data, HttpServletRequest request) throws CustomException {
        insuranceDocRegBean objbranchResultBean = new insuranceDocRegBean();
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            insuranceDocRegBean bean = objectMapper.readValue(data, new TypeReference<insuranceDocRegBean>() {});
            objbranchResultBean = service.update(bean, fileList);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return objbranchResultBean;
    }

    // 2026-05-22 (UAT review): dropdowns for the merged deductible-detail grid
    @RequestMapping("/getRiskTypeDropDown")
    public @ResponseBody List<SelectivityBean> getRiskTypeDropDown() {
        try { return service.getRiskTypeDropDown(); } catch (Exception e) { e.printStackTrace(); return new ArrayList<>(); }
    }

    @RequestMapping("/getRiskReferenceDropDown")
    public @ResponseBody List<SelectivityBean> getRiskReferenceDropDown() {
        try { return service.getRiskReferenceDropDown(); } catch (Exception e) { e.printStackTrace(); return new ArrayList<>(); }
    }

    @RequestMapping("/getClaimTypeDropDown")
    public @ResponseBody List<SelectivityBean> getClaimTypeDropDown() {
        try { return service.getClaimTypeDropDown(); } catch (Exception e) { e.printStackTrace(); return new ArrayList<>(); }
    }

}
