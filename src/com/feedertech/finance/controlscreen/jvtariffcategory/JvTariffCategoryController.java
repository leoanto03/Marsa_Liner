package com.feedertech.finance.controlscreen.jvtariffcategory;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/jvTariffcategory")
public class JvTariffCategoryController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(JvTariffCategoryController.class);

	@Autowired
	JvTariffCategoryService objJvTariffService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody JvTariffCategoryResultBean getQuotationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		JvTariffCategoryResultBean jvTariffResultBean = new JvTariffCategoryResultBean();
		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.getJvTariffList(limit, offset));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0343", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return jvTariffResultBean;
	}

	@RequestMapping("/custCategory")
	public @ResponseBody JvTariffCategoryResultBean getCustCategory() throws CustomException {
		JvTariffCategoryResultBean jvTariffResultBean = new JvTariffCategoryResultBean();
		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.getCustCategory());
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return jvTariffResultBean;
	}

	@RequestMapping("/handsonData")
	public @ResponseBody JvTariffCategoryResultBean getDropDownValue() throws CustomException {
		JvTariffCategoryResultBean jvTariffResultBean = new JvTariffCategoryResultBean();
		try {
			jvTariffResultBean.setLdata(objJvTariffService.getDropDownValue());
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return jvTariffResultBean;
	}

	@RequestMapping("/getJvPartner")
	public @ResponseBody JvTariffCategoryResultBean getJvPartner() throws CustomException {
		JvTariffCategoryResultBean jvTariffResultBean = new JvTariffCategoryResultBean();

		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.getJvPartner());
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return jvTariffResultBean;
	}

	@RequestMapping("/getServicePort")
	public @ResponseBody List getServicePort(@RequestBody String service) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = objJvTariffService.getServicePort(service);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/getSurcharge")
	public @ResponseBody List getSurcharge() throws CustomException {
		List lSurcharge = new ArrayList();

		try {
			lSurcharge = objJvTariffService.getSurcharge();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping(value = "/saveJvTariff", method = RequestMethod.POST)
	public @ResponseBody JvTariffCategoryResultBean saveJVTariffHeader(@RequestBody JvTariffCategoryBean lJvTariffBean)  {
		JvTariffCategoryResultBean jvTariffResultBean = new JvTariffCategoryResultBean();
		try {

//			jvTariffResultBean.setlJvTariffBean(objJvTariffService.saveJVTariffHeader(lJvTariffBean));
//			jvTariffResultBean.setSuccess(true);
			
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.saveJVTariffHeader(lJvTariffBean));
			

            if(jvTariffResultBean.getlJvTariffBean().size()>0){
            	lJvTariffBean.setJvTariffNo(jvTariffResultBean.getlJvTariffBean().get(0).getJvTariffNo());
            	jvTariffResultBean =objJvTariffService.checkDuplicateTariff(lJvTariffBean);
            }
            
            if(jvTariffResultBean.getMessage()!=null){
            	 jvTariffResultBean.setMessage(jvTariffResultBean.getMessage());
            }
            else{
            	jvTariffResultBean.setMessage("");
            }
           
            jvTariffResultBean.setMessage("Date Saved Successfully  " + jvTariffResultBean.getMessage());
            jvTariffResultBean.setJvTariffNo(lJvTariffBean.getJvTariffNo());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			jvTariffResultBean.setMessage("Unable to save jv tariff" +e.getMessage());
			jvTariffResultBean.setSuccess(false);
			
			
		}
		return jvTariffResultBean;
	}

	@RequestMapping(value = "/updateJvTariff", method = RequestMethod.POST)
	public @ResponseBody JvTariffCategoryResultBean updateJvTariffHeader(@RequestBody JvTariffCategoryBean lJvTariffBean)  {
		JvTariffCategoryResultBean jvTariffResultBean = new JvTariffCategoryResultBean();
		try {

			jvTariffResultBean.setlJvTariffBean(objJvTariffService.updateJvTariffHeader(lJvTariffBean));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			jvTariffResultBean.setMessage("Unable to save jv tariff" +e.getMessage());
			jvTariffResultBean.setSuccess(false);
			
			
		}
		return jvTariffResultBean;
	}

	@RequestMapping("/jvtariffDetails")
	public @ResponseBody JvTariffCategoryResultBean getJvSummary(@RequestBody String jvTariffNo) throws CustomException {

		JvTariffCategoryResultBean jvTariffResultBean = new JvTariffCategoryResultBean();

		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.getJvSummary(jvTariffNo));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return jvTariffResultBean;

	}

	@RequestMapping("/editJvSummary")
	public @ResponseBody JvTariffCategoryResultBean editJvSummary(@RequestBody String jvTariffNo) throws CustomException {

		JvTariffCategoryResultBean jvTariffResultBean = new JvTariffCategoryResultBean();

		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.editJvSummary(jvTariffNo));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return jvTariffResultBean;

	}

	@RequestMapping("/getSurchargeDefault")
	public @ResponseBody List getSurchargeDefault() throws CustomException {
		List lSurcharge = new ArrayList();
		try {
			lSurcharge = objJvTariffService.getSurchargeDefault();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/getSurchargeNOTDefault")
	public @ResponseBody List getSurchargeNOTDefault() throws CustomException {
		List lSurcharge = new ArrayList();
		try {
			lSurcharge = objJvTariffService.getSurchargeNOTDefault();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurcharge;
	}

	@RequestMapping("/deleteJvTariff")
	public @ResponseBody boolean deleteJvTariff(@RequestBody String jvTariffNo) throws CustomException {
		boolean delete = false;
		try {
			objJvTariffService.deleteJvTariff(jvTariffNo);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
	
	@RequestMapping(value = "/checkDuplicateTariff", method = RequestMethod.POST)

	public @ResponseBody JvTariffCategoryResultBean checkDuplicateTariff(@RequestBody JvTariffCategoryBean quotationBean) throws CustomException {
		JvTariffCategoryResultBean objTariffRB = new JvTariffCategoryResultBean();
		try {
			objTariffRB =objJvTariffService.checkDuplicateTariff(quotationBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objTariffRB;
	}
	
	@RequestMapping(value = "/Duplicate", method = RequestMethod.POST)

	public @ResponseBody JvTariffCategoryResultBean Duplicate(@RequestBody JvTariffCategoryBean quotationBean) throws CustomException {

		JvTariffCategoryResultBean objTariffRB = new JvTariffCategoryResultBean();
		try {
			objTariffRB=objJvTariffService.Duplicate(quotationBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objTariffRB;
	}
	

}
