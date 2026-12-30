package com.feedertech.master.insTypeMaster;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.CustomException;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping(value = "/app/insuranceType")

public class InsTypeMasterController {
	
	@Autowired
    private InsTypeMasterService service;
    
    private final static Logger LOGGER = LoggerFactory.getLogger(InsTypeMasterController.class);
    
    // Get List
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public @ResponseBody List<InsTypeMasterBean> getList() throws Exception {
        List<InsTypeMasterBean> list = new ArrayList<>();
        try {
            list = service.getList();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Save
    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public @ResponseBody InsTypeMasterBean save(@RequestBody InsTypeMasterBean bean, HttpServletRequest request) throws CustomException {
        InsTypeMasterBean resultBean = new InsTypeMasterBean();
        try {
            resultBean = service.save(bean);
        } catch (Exception e) {
            LOGGER.error("Error in save", e);
            resultBean.setSuccess(false);
            resultBean.setMessage("Error in save");
        }
        return resultBean;
    }
    
    // Update
    @RequestMapping(value = "/update", method = RequestMethod.PUT)
    public @ResponseBody InsTypeMasterBean update(@RequestBody InsTypeMasterBean bean, HttpServletRequest request) throws CustomException {
        InsTypeMasterBean resultBean = new InsTypeMasterBean();
        try {
            resultBean = service.update(bean);
        } catch (Exception e) {
            LOGGER.error("Error in update", e);
            resultBean.setSuccess(false);
            resultBean.setMessage("Error in update");
        }
        return resultBean;
    }
    
    // Delete
    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
    public @ResponseBody InsTypeMasterBean delete(@RequestParam("insTypeCode") String insTypeCode) {
        InsTypeMasterBean resultBean = new InsTypeMasterBean();
        try {
            boolean isDeleted = service.delete(insTypeCode);
            resultBean.setSuccess(isDeleted);
            resultBean.setMessage(isDeleted ? "Deleted Successfully" : "Error in Delete");
        } catch(Exception e) {
            e.printStackTrace();
            resultBean.setSuccess(false);
            resultBean.setMessage("Error in Delete");
        }
        return resultBean;
    }
    
    // Get for Edit/View
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public @ResponseBody InsTypeMasterBean getEdit(@RequestParam("insTypeCode") String insTypeCode) throws Exception {
        InsTypeMasterBean bean = new InsTypeMasterBean();
        try {
            bean = service.getEdit(insTypeCode);
        } catch(Exception e) {
            e.printStackTrace();
        }
        return bean;
    }
    
    // Toggle Status
    @RequestMapping(value = "/toggleStatus", method = RequestMethod.POST)
    public @ResponseBody InsTypeMasterBean toggleStatus(@RequestBody InsTypeMasterBean bean) throws Exception {
        InsTypeMasterBean resultBean = new InsTypeMasterBean();
        try {
            resultBean = service.Status(bean);
        } catch(Exception e) {
            e.printStackTrace();
            resultBean.setSuccess(false);
            resultBean.setMessage("Error in toggle status");
        }
        return resultBean;
    }



}
