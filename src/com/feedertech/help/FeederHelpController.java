package com.feedertech.help;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/feederhelp")
public class FeederHelpController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FeederHelpController.class);

	@Autowired
	private FeederHelpService objFeederHelpService;
	
	@Value("${export.files.absolutePath}")
	private String local;

	@RequestMapping("/faqlist")
	public @ResponseBody FeederHelpResultBean getFAQList(@RequestParam("formCode") String formCode) throws CustomException {
		FeederHelpResultBean objResultBean = new FeederHelpResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objResultBean.setlFeederHelpBean(objFeederHelpService.getFAQList(formCode, userId));
			objResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objResultBean;
	}

	@RequestMapping("/saveFaq")
	public @ResponseBody FeederHelpResultBean saveFaq(@RequestBody FeederHelpBean objFeederHelpBean) {
		boolean isSucess = false;
		FeederHelpResultBean objResultBean = new FeederHelpResultBean();
		try {
			isSucess = objFeederHelpService.saveFaq(objFeederHelpBean);
			objResultBean.setSuccess(isSucess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objResultBean;
	}

	@RequestMapping("/updateFaq")
	public @ResponseBody FeederHelpResultBean updateFaq(@RequestBody FeederHelpBean objFeederHelpBean) {
		boolean isSucess = false;
		FeederHelpResultBean objResultBean = new FeederHelpResultBean();
		try {
			isSucess = objFeederHelpService.updateFaq(objFeederHelpBean);
			objResultBean.setSuccess(isSucess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objResultBean;
	}

	@RequestMapping("deleteFaq")
	public @ResponseBody FeederHelpResultBean deleteFaq(@RequestParam("faqSlNo") String faqSlNo) {
		boolean isSucess = false;
		FeederHelpResultBean objResultBean = new FeederHelpResultBean();
		try {
			isSucess = objFeederHelpService.deleteFaq(faqSlNo);
			objResultBean.setSuccess(isSucess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objResultBean;
	}

	@RequestMapping("/wikilist")
	public @ResponseBody FeederHelpResultBean getWikiList(@RequestParam("formCode") String formCode) throws CustomException {
		FeederHelpResultBean objResultBean = new FeederHelpResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objResultBean.setlFeederWikiBean(objFeederHelpService.getWikiList(formCode, userId));
			objResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objResultBean;
	}

	@RequestMapping("/saveWiki")
	public @ResponseBody FeederHelpResultBean saveWiki(@RequestBody FeederWikiBean objFeederWikiBean) {
		boolean isSucess = false;
		FeederHelpResultBean objResultBean = new FeederHelpResultBean();
		try {
			isSucess = objFeederHelpService.saveWiki(objFeederWikiBean);
			objResultBean.setSuccess(isSucess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objResultBean;
	}

	@RequestMapping("/updateWiki")
	public @ResponseBody FeederHelpResultBean updateWiki(@RequestBody FeederWikiBean objFeederWikiBean) {
		boolean isSucess = false;
		FeederHelpResultBean objResultBean = new FeederHelpResultBean();
		try {
			isSucess = objFeederHelpService.updateWiki(objFeederWikiBean);
			objResultBean.setSuccess(isSucess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objResultBean;
	}

	@RequestMapping("deleteWiki")
	public @ResponseBody FeederHelpResultBean deleteWiki(@RequestParam("wikiSlNo") String wikiSlNo) {
		boolean isSucess = false;
		FeederHelpResultBean objResultBean = new FeederHelpResultBean();
		try {
			isSucess = objFeederHelpService.deleteWiki(wikiSlNo);
			objResultBean.setSuccess(isSucess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objResultBean;
	}

	@RequestMapping("/sendReplyWiki")
	public @ResponseBody FeederHelpResultBean sendReplyWiki(@RequestBody FeederWikiBean objFeederWikiBean) {
		boolean isSucess = false;
		FeederHelpResultBean objResultBean = new FeederHelpResultBean();
		try {
			isSucess = objFeederHelpService.sendReplyWiki(objFeederWikiBean);
			objResultBean.setSuccess(isSucess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objResultBean;
	}
	
	@RequestMapping(value = "/saveChangeLog", method = RequestMethod.POST)
	public @ResponseBody FeederHelpResultBean saveBookingRef(@RequestBody FeederHelpBean quotationBean) throws CustomException {
		FeederHelpResultBean quotationResultBean = new FeederHelpResultBean();
		try {
			
			quotationResultBean.setlFeederChangeBean(objFeederHelpService.saveChangeLog(quotationBean));
			quotationResultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return quotationResultBean;
	}
	
	@RequestMapping("/saveuploadfile" )
	public @ResponseBody FeederHelpResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("bookingrefNo") String contract, HttpServletRequest request) throws CustomException {
		FeederHelpResultBean resultBean= new FeederHelpResultBean();
		try {
			
			String quote = null;
			if(contract.contains(",")){
				String[] quotearray = contract.split(",");
				quote = quotearray[0];
			}else{
				 quote = contract;
			}
			
			
			Date currentDate = new Date();
			String date = currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds();
			
			String filepath = local + "/" + quote;
			
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();
			
			String fileName = local + "/" + quote +"/"+FileNameUtil.sanitize(file.getOriginalFilename());
			

			
		
			File convFile = new File(fileName);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			
			objFeederHelpService.insertFiles(contract, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping("/changeLogList")
	public @ResponseBody FeederHelpResultBean getRefList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		FeederHelpResultBean quotationResultBean = new FeederHelpResultBean();
		System.out.println(new Date());
		try {
			quotationResultBean.setlFeederChangeBean(objFeederHelpService.getRefList(limit, offset));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotationResultBean;
	}
	
	@RequestMapping(value = "/searchChangeLog", method = RequestMethod.POST)
	public @ResponseBody FeederHelpResultBean searchQuoation(@RequestBody FeederHelpBean quotationBean) throws CustomException {
		FeederHelpResultBean quotationResultBean = new FeederHelpResultBean();

		try {
			quotationResultBean.setlFeederChangeBean(objFeederHelpService.searchChangeLog(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}

		return quotationResultBean;

	}
	
	@RequestMapping("/deleteChangeLog")
	public @ResponseBody boolean deleteBookingRef(@RequestBody String bookingrefNo) throws CustomException {
		boolean delete = false;
		try {
			objFeederHelpService.deleteChangeLog(bookingrefNo);
			delete = true;
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return delete;

	}
	
	@RequestMapping("/editChangeLog")
	public @ResponseBody FeederHelpResultBean editChangeLog(@RequestBody String bookingrefNo) throws CustomException {

		FeederHelpResultBean quotationResultBean = new FeederHelpResultBean();

		try {
			quotationResultBean.setlFeederChangeBean(objFeederHelpService.editChangeLog(bookingrefNo));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}

		return quotationResultBean;

	}
	
	@RequestMapping(value = "/updateChangeLog", method = RequestMethod.POST)
	public @ResponseBody FeederHelpResultBean updateChangeLog(@RequestBody FeederHelpBean quotationBean) throws CustomException {
		FeederHelpResultBean quotationResultBean = new FeederHelpResultBean();
		try {

			quotationResultBean.setlFeederChangeBean(objFeederHelpService.updateChangeLog(quotationBean));
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return quotationResultBean;
	}
	
	@RequestMapping("/updateuploadfile" )
	public @ResponseBody FeederHelpResultBean updateuploadfile(@RequestParam("file") MultipartFile[] file,@RequestParam("bookingrefNo") String quotationNo,@RequestParam("titlePath") List<String> filepaths, HttpServletRequest request) throws CustomException {
		FeederHelpResultBean resultBean= new FeederHelpResultBean();
		try {
			
			String quote = null;
			if(quotationNo.contains(",")){
				String[] quotearray = quotationNo.split(",");
				quote = quotearray[0];
			}else{
				 quote = quotationNo;
			}
			
			
			List<String> check = new ArrayList<>();
			
			Date currentDate = new Date();
			String date = currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds();
			
			String filepath = local + "/" + quote;
			
			for(MultipartFile jam : file){
				String fileName = local + "/" + quote +"/"+jam.getOriginalFilename();
				
				File checkfile = new File(filepath);
				if (!checkfile.exists())
					checkfile.mkdir();
			
				File convFile = new File(fileName);

				FileOutputStream fos = new FileOutputStream(convFile);
				
				check.add(jam.getOriginalFilename());
				
				fos.write(jam.getBytes());
				fos.close();
			}		
			
			objFeederHelpService.updateFiles(quotationNo, check, filepath, filepaths);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
}
