package com.feedertech.master.ownershipDocReg;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping( value ="/app/legal/ownershipDocReg" )
public class ownershipDocRegController {

	@Autowired
	private ownershipDocRegService service;
	
	private final static Logger LOGGER = LoggerFactory.getLogger(ownershipDocRegController.class);
	@RequestMapping("/Doclist")
    public @ResponseBody List<ownershipDocRegBean> getList() throws Exception{
        List<ownershipDocRegBean> list = new ArrayList<>();
        try {
            list = service.getList();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    @RequestMapping(value = "/DocSave")        
    public @ResponseBody Map<String, Object> leaseDocSave(
            @RequestParam(value = "files", required = false) List<MultipartFile> fileList, 
            @RequestParam("data") String data, 
            HttpServletRequest request) throws CustomException {
        
        Map<String, Object> response = new HashMap<>();
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            ownershipDocRegBean bean = objectMapper.readValue(data, new TypeReference<ownershipDocRegBean>() {});
            ownershipDocRegBean savedBean = service.Save(bean, fileList);
            
            response.put("success", savedBean.isSuccess());
            response.put("data", savedBean);
            response.put("message", savedBean.isSuccess() ? "Saved successfully" : "Save failed");
            
        } catch (Exception e) {
            LOGGER.error("Error", e);
            response.put("success", false);
            response.put("message", e.getMessage());
            throw new CustomException();
        }
        return response;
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
    public ownershipDocRegBean getedit(@RequestParam("documentId") String documentId) throws Exception {
        ownershipDocRegBean bean = new ownershipDocRegBean();
        bean = service.getedit(documentId);
        return bean;
    }
    
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public @ResponseBody ownershipDocRegBean Update(@RequestParam(value = "files", required = false) List<MultipartFile> fileList, @RequestParam("data") String data, HttpServletRequest request) throws CustomException {
        ownershipDocRegBean objbranchResultBean = new ownershipDocRegBean();
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            ownershipDocRegBean bean = objectMapper.readValue(data, new TypeReference<ownershipDocRegBean>() {});
            objbranchResultBean = service.update(bean, fileList);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return objbranchResultBean;
    }

    @RequestMapping(value = "/uploadSigned")
    public @ResponseBody Map<String, Object> uploadSigned(
            @RequestParam("file") MultipartFile file,
            @RequestParam("documentId") String documentId,
            HttpServletRequest request) {
        Map<String, Object> response = new HashMap<>();
        try {
            service.uploadSigned(documentId, file);
            response.put("success", true);
            response.put("message", "Signed copy uploaded");
        } catch (Exception e) {
            LOGGER.error("Error", e);
            response.put("success", false);
            response.put("message", e.getMessage());
        }
        return response;
    }   


}
