package com.feedertech.master.country;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.input.ReversedLinesFileReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;


@Controller
@RequestMapping(value = "app/country")
public class CountryController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CountryController.class);

	@Autowired
	private CountryService countryService;

	// Getting List

	@RequestMapping("/list")
	public @ResponseBody CountryResultBean getCountryList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		CountryResultBean objCountryResultBean = new CountryResultBean();

		if (offset < 5000) {
			try {
				objCountryResultBean.setlCountryBean(countryService.getCountryList(limit, offset));
				objCountryResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objCountryResultBean;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addCountry(@RequestBody CountryBean objCountryBean) throws CustomException {
		boolean isSuccess = false;
		CountryResultBean objCountryResultBean = new CountryResultBean();
		try {

			isSuccess = countryService.addCountry(objCountryBean);
			objCountryResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/edit")
	public @ResponseBody CountryBean editcountryValues(@RequestBody String conId) throws CustomException {
		CountryBean countryList = new CountryBean();
		try {
			countryList = countryService.getcountryValues(conId);
			countryList.setIsEdit(true);
		} catch (Exception e) {
			countryList.setIsEdit(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return countryList;
	}

	@RequestMapping("/getCountry")
	public @ResponseBody List getCountry() throws CustomException {
		List sCountry = new ArrayList();
		try {
			sCountry = countryService.getCountry();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sCountry;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateCountry(@RequestBody CountryBean objCountryBean) throws CustomException {
		boolean isSuccess = false;
		CountryResultBean objCountryResultBean = new CountryResultBean();
		try {

			isSuccess = countryService.updateCountry(objCountryBean);
			objCountryResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteCountry(@RequestBody String conId) throws Exception {
		boolean isDeleted = false;
		isDeleted = countryService.deleteCountry(conId);
		return isDeleted;
	}
	
//Console Error
	
	
	@RequestMapping("/getError")
	public @ResponseBody CountryBean tail2() throws IOException {

	//File file = new File("//root//Softwares//Tomcat//logs//catalina.out");
		File file = new File("//home//caccount//apache-tomcat-9.0.104//logs//catalina.out");

	int n_lines = 600;
	int counter = 0; 
	String st;
	CountryBean objBranchBean = new CountryBean();
	try {
	List<String> str = new ArrayList();
	ReversedLinesFileReader object = new ReversedLinesFileReader(file);
	while(counter < n_lines) {

	st = object.readLine();
	str.add(st);
	objBranchBean.setGetTextList(str);
	counter++;
	}
	}
	catch (Exception e) {
		e.printStackTrace();
	}
	return objBranchBean;

	}
	
//query editor
	@RequestMapping("/queryAdd")
	public @ResponseBody CountryResultBean queryMasterInfo(@RequestBody CountryBean bean) throws Exception {
		CountryResultBean rb =null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		rb = countryService.queryMasterInfo(bean, userId);
		return rb;
	}

}
