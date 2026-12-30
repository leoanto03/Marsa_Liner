package com.feedertech.salesmktg.banbaplie;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResultBean;

@Controller
@RequestMapping(value = "app/banbaplie")
public class BanIdController {
	@Autowired
	BanIdService banbaplieservice;

	@RequestMapping("/list")
	public @ResponseBody BanIdResultBean getList() throws CustomException {
		BanIdResultBean resultBean = new BanIdResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List alresult = new ArrayList();
		resultBean.setSuccess(false);
		try {
			String userId = userDetails.getUserId();
			alresult = banbaplieservice.getList(userId);
			if (alresult.size() > 0) {
				resultBean.setListDetails(alresult);
				resultBean.setSuccess(true);
			}
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
		}

		return resultBean;
	}

	@RequestMapping("/uploadfile")
	public @ResponseBody BasicResultBean uploadFile(@RequestParam("file") MultipartFile file, @RequestParam("vessel") String vessel, @RequestParam("voyage") String voyage,
			@RequestParam("uploadType") String uploadType, HttpServletRequest request, HttpServletResponse response) throws CustomException {

		BasicResultBean objBasicResultBean = new BasicResultBean();
		BanIdResultBean insertBean = new BanIdResultBean();
		BanIdbean bean = new BanIdbean();
		bean.setVessel(vessel);
		bean.setVoyage(voyage);
		bean.setUploadType(uploadType);
		String msg = "";

		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				insertBean = banbaplieservice.getUploadFile(file, bean, ConfigurationProps.exportFilesPath);
				msg = insertBean.getErrorMsg();
				bean.setId(insertBean.getBanid());
				msg = banbaplieservice.getExcelFile(bean, ConfigurationProps.exportFilesPath, null);
				if (msg == "" || msg.isEmpty()) {
					objBasicResultBean.setSuccess(true);
					objBasicResultBean.setMessage("Success");
				} else {
					objBasicResultBean.setMessage(msg);
				}
			} else {
				objBasicResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBasicResultBean;
	}

	@RequestMapping("/uploadfileNew")
	public @ResponseBody BasicResultBean uploadFileNew(@RequestParam("file") MultipartFile file, @RequestParam("vessel") String vessel, @RequestParam("voyage") String voyage,
			@RequestParam("pol") String pol, @RequestParam("uploadType") String uploadType, HttpServletRequest request, HttpServletResponse response) throws CustomException {

		BasicResultBean objBasicResultBean = new BasicResultBean();
		BanIdResultBean insertBean = new BanIdResultBean();
		BanIdbean bean = new BanIdbean();
		bean.setVessel(vessel);
		bean.setVoyage(voyage);
		bean.setPol(pol);
		bean.setUploadType(uploadType);
		String msg = "";

		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				insertBean = banbaplieservice.getUploadFileNew(file, bean, ConfigurationProps.exportFilesPath);
				msg = insertBean.getErrorMsg();
				bean.setId(insertBean.getBanid());
				if (msg != null && !msg.isEmpty()) {
					objBasicResultBean.setMessage(msg);
				} else {
					msg = banbaplieservice.getExcelFileNew(bean, ConfigurationProps.exportFilesPath, null);
					if (msg != null && !msg.isEmpty()) {
						objBasicResultBean.setMessage(msg);
					} else {
						objBasicResultBean.setSuccess(true);
						objBasicResultBean.setMessage("Success");
					}
				}
			} else {
				objBasicResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBasicResultBean;
	}


	@RequestMapping("/voyagePort")
	public @ResponseBody LoadingSummaryResultBean getVoyagePort(@RequestParam("voyageCode") String voyageCode) throws CustomException {
		LoadingSummaryResultBean objBean = new LoadingSummaryResultBean();
		List vessellIst = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			objBean = banbaplieservice.getVoyagePortList(voyageCode, userDetails.isAgent(), userDetails.getUserPortStr());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

}
