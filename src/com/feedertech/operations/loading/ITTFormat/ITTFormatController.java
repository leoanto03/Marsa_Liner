package com.feedertech.operations.loading.ITTFormat;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;

@RestController
@RequestMapping(value = "app/ittformat")
public class ITTFormatController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ITTFormatController.class);
	@Autowired
	private ITTFormatService objITTFormatService;

	@Autowired
	ServletContext context;
 
 
	@RequestMapping("/uploadfile")
	public @ResponseBody ITTFormatResultBean uploadfile(MultipartFile file, HttpServletRequest request) throws CustomException {
		ITTFormatResultBean objITTFormatResultBean = new ITTFormatResultBean();
		try {
			String msg = "Not a valid file format";
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {

					objITTFormatResultBean = objITTFormatService.uploadfile(file);
					if (TransModuleMailFormat.checkData(objITTFormatResultBean.getMessage()).equalsIgnoreCase("File uploaded successfully")) {
						objITTFormatResultBean.setSuccess(true);						 						
					}  else {
						objITTFormatResultBean.setSuccess(false);
						 
					}

				} else {
					objITTFormatResultBean.setSuccess(false);
					objITTFormatResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objITTFormatResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objITTFormatResultBean;
	}
	@RequestMapping("/list")
	public @ResponseBody ITTFormatResultBean list(@RequestBody ITTFormatBean bean) throws CustomException {
		ITTFormatResultBean objITTFormatResultBean = new ITTFormatResultBean();
		try {
			objITTFormatResultBean.setLittformatBean(objITTFormatService.list(bean));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objITTFormatResultBean;
	}
	@RequestMapping("/bulkdelete")
	public @ResponseBody ITTFormatResultBean bulkDelete(@RequestBody ITTFormatResultBean bean) throws CustomException {
		ITTFormatResultBean objITTFormatResultBean = new ITTFormatResultBean();
		try {
			objITTFormatResultBean=objITTFormatService.bulkDelete(bean.getLittformatBean());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objITTFormatResultBean;
	}
	
	@RequestMapping(value = "/excelexport", method = RequestMethod.POST)
	public @ResponseBody ITTFormatResultBean excellexport(@RequestBody ITTFormatBean bean) throws CustomException {
		ITTFormatResultBean ittFormatResultBean = new ITTFormatResultBean();
		try {
			objITTFormatService.excellexport(bean, ConfigurationProps.exportFilesPath, bean.getFilename());
			ittFormatResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ittFormatResultBean;
	}
}
