package com.feedertech.master.insuranceMaster;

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
@RequestMapping(value ="/app/insMaster")
public class InsMasterController {

    private final static Logger LOGGER = LoggerFactory.getLogger(InsMasterController.class);
    
    @Autowired
    private InsMasterService service;
    
    @Autowired
    JdbcTemplate jdbcTemplate;
    
    @RequestMapping("/leaseDoclist")
    public @ResponseBody List<InsMasterBean> getList() throws Exception{
        List<InsMasterBean> list = new ArrayList<>();
        try {
            list = service.getList();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    @RequestMapping(value = "/leaseDocSave")        
    public @ResponseBody InsMasterBean leaseDocSave(@RequestParam(value = "files", required = false) List<MultipartFile> fileList, @RequestParam("data") String data, HttpServletRequest request) throws CustomException {
        InsMasterBean newBean = new InsMasterBean();
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            InsMasterBean bean = objectMapper.readValue(data, new TypeReference<InsMasterBean>() {});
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
    public InsMasterBean getedit(@RequestParam("documentId") String documentId) throws Exception {
        InsMasterBean bean = new InsMasterBean();
        bean = service.getedit(documentId);
        return bean;
    }
    
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public @ResponseBody InsMasterBean Update(@RequestParam(value = "files", required = false) List<MultipartFile> fileList, @RequestParam("data") String data, HttpServletRequest request) throws CustomException {
        InsMasterBean objbranchResultBean = new InsMasterBean();
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            InsMasterBean bean = objectMapper.readValue(data, new TypeReference<InsMasterBean>() {});
            objbranchResultBean = service.update(bean, fileList);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return objbranchResultBean;
    }
    
    @RequestMapping("/getRiskTypeDropDown")
    public @ResponseBody List<SelectivityBean> getRiskTypeDropDown() throws Exception{
        List<SelectivityBean> list = new ArrayList<>();
        try {
            list = service.getRiskTypeDropDown();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    @RequestMapping("/getRiskReferenceDropDown")
    public @ResponseBody List<SelectivityBean> getRiskReferenceDropDown() throws Exception{
        List<SelectivityBean> list = new ArrayList<>();
        try {
            list = service.getRiskReferenceDropDown();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
