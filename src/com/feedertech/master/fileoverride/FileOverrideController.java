package com.feedertech.master.fileoverride;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value = "app/fileoverride")
public class FileOverrideController {

	@Autowired
	private FileOverrideService fileOverrideService;

	/**
	 * JS/JSP/CSS files are small, so this goes through the normal multipart resolver. Each uploaded file is searched for
	 * by name under the webapps base and the copy already there is backed up and replaced.
	 */
	@RequestMapping(value = "/upload", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public FileOverrideResultBean overrideFiles(
			@RequestParam(value = "files", required = false) MultipartFile[] files, HttpServletRequest request) {
		FileOverrideResultBean objResultBean = new FileOverrideResultBean();
		try {
			objResultBean = fileOverrideService.overrideFiles(files, request);
		} catch (Exception e) {
			e.printStackTrace();
			objResultBean.setSuccess(false);
			objResultBean.setMessage("Upload failed. Please check the server log for details.");
		}
		return objResultBean;
	}

	@RequestMapping(value = "/list", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public FileOverrideResultBean getFileOverrideLogList() {
		FileOverrideResultBean objResultBean = new FileOverrideResultBean();
		try {
			objResultBean = fileOverrideService.getFileOverrideLogList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	@RequestMapping(value = "/basepath", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public FileOverrideResultBean getBasePath() {
		FileOverrideResultBean objResultBean = new FileOverrideResultBean();
		try {
			objResultBean.setBasePath(fileOverrideService.getBasePath());
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

}
