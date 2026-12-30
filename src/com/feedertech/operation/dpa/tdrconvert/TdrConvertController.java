package com.feedertech.operation.dpa.tdrconvert;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/tdrConvert")
public class TdrConvertController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TdrConvertController.class);

	@Autowired
	TdrConvertService objTdrConvertService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/searchData")
	public @ResponseBody TdrConvertResultBean getVessel(@RequestBody TdrConvertBean bean) throws CustomException {

		TdrConvertResultBean resultBean = new TdrConvertResultBean();
		try {
			resultBean.setlTdrConvertResultBean(objTdrConvertService.getPortMsgData(bean));
			resultBean.setSuccess(true);
			
			String msg="";
			for(TdrConvertResultBean lpbn :resultBean.getlTdrConvertResultBean()) {
				if(!lpbn.getMessage().isEmpty()) {
					msg = msg+"\n\n"+lpbn.getMessage();	
				}
			}
			
			String errFileDownloadServerName = "filePath/DPA/";
			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");
			String fileName = "TDR_error_" +FILE_DATE_FORMAT.format(new Date()) + "_result.txt";
			///Error written to file for downloading
			try {
				
				String filepath = ConfigurationProps.exportFilesPath+ "/DPA/";
				errFileDownloadServerName=errFileDownloadServerName+fileName;
				String l_str_file_out = filepath + fileName;
				File checkfile = new File(l_str_file_out);
				if (!checkfile.exists()) {
					checkfile.createNewFile();
				}
				FileWriter fw = new FileWriter(checkfile.getAbsoluteFile());
				BufferedWriter bw = new BufferedWriter(fw);
				bw.write(msg);
				bw.close();
			}catch(IOException e){
				e.printStackTrace();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F0114", "", "List");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
			resultBean.setCode(errFileDownloadServerName);
			resultBean.setType(fileName);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}

	@RequestMapping("/covertSlot")
	public @ResponseBody TdrConvertResultBean convertToSlot(@RequestBody TdrConvertBean bean) throws CustomException {

		TdrConvertResultBean resultBean = new TdrConvertResultBean();
		try {

			String msg = objTdrConvertService.convertToSlot(bean);
			if (msg.equals("Data saved successfully")) {
				resultBean.setSuccess(true);
				resultBean.setMessage(msg);
			} else {
				resultBean.setSuccess(false);
				resultBean.setMessage(msg);
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}

	@RequestMapping("/covertToTdr")
	public @ResponseBody TdrConvertResultBean covertToTdr(@RequestBody TdrConvertResultBean bean) throws CustomException {

		TdrConvertResultBean resultBean = new TdrConvertResultBean();
		try {
			String msg = objTdrConvertService.convertToTdr(bean.getlTdrConvertBean());
			if (msg.equals("Data saved successfully")) {
				resultBean.setSuccess(true);
				resultBean.setMessage(msg);
			} else {
				resultBean.setSuccess(false);
				resultBean.setMessage(msg);
				
				String errFileDownloadServerName = "filePath/DPA/";
				DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");
				String fileName = "/TDR_error_" +FILE_DATE_FORMAT.format(new Date()) + "_result.txt";
				///Error written to file for downloading
				try {
					
					String filepath = ConfigurationProps.exportFilesPath+ "/DPA/";
					errFileDownloadServerName=errFileDownloadServerName+fileName;
					String l_str_file_out = filepath + fileName;
					File checkfile = new File(l_str_file_out);
					if (!checkfile.exists()) {
						checkfile.createNewFile();
					}
					FileWriter fw = new FileWriter(checkfile.getAbsoluteFile());
					BufferedWriter bw = new BufferedWriter(fw);
					bw.write(msg);
					bw.close();
				}catch(IOException e){
					e.printStackTrace();
				}
				resultBean.setCode(errFileDownloadServerName);
				resultBean.setType(fileName);
			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}

}
