package com.feedertech.finance.controlscreen.jvtariff;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.jvtariffcategory.JvTariffCategoryBean;
import com.feedertech.finance.controlscreen.jvtariffcategory.JvTariffCategoryResultBean;
import com.feedertech.finance.controlscreen.jvtariffcategory.JvTariffCategoryService;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/jvTariff")
public class JvTariffController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(JvTariffController.class);

	@Autowired
	JvTariffService objJvTariffService;
	
	@Autowired
	JvTariffCategoryService objJvTariffService1;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody JvTariffResultBean getJvTariffList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		JvTariffResultBean jvTariffResultBean = new JvTariffResultBean();
		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.getJvTariffList(limit, offset));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0342", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return jvTariffResultBean;
	}

	@RequestMapping("/jvtariffno")
	public @ResponseBody JvTariffResultBean getJvTariff(@RequestParam String jvno) {
		JvTariffResultBean jvTariffResultBean = new JvTariffResultBean();
		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.getJvTariff(jvno));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return jvTariffResultBean;
	}

	@RequestMapping("/search")
	public @ResponseBody JvTariffResultBean getSearchData(@RequestBody JvTariffBean lJvTariffBean) {
		JvTariffResultBean jvTariffResultBean = new JvTariffResultBean();
		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.search(lJvTariffBean));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return jvTariffResultBean;
	}
	
	
	@RequestMapping("/select")
	public @ResponseBody JvTariffResultBean selectTariff(@RequestBody JvTariffBean lJvTariffBean) {
		JvTariffResultBean jvTariffResultBean = new JvTariffResultBean();
		try {
			jvTariffResultBean.setlJvTariffBean(objJvTariffService.selectTariff(lJvTariffBean));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return jvTariffResultBean;
	}


	@RequestMapping("/excelexport")
	public @ResponseBody void getMlowiseQuotationSubmit(@RequestBody JvTariffBean lJvTariffBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objJvTariffService.jvTariffSubmitExpotExcel(lJvTariffBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0342", "", "EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}

	@RequestMapping("/handsonData")
	public @ResponseBody JvTariffResultBean getDropDownValue() throws CustomException {
		JvTariffResultBean jvTariffResultBean = new JvTariffResultBean();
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
	public @ResponseBody JvTariffResultBean getJvPartner() throws CustomException {
		JvTariffResultBean jvTariffResultBean = new JvTariffResultBean();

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
	public @ResponseBody JvTariffResultBean saveJVTariffHeader(@RequestBody JvTariffBean lJvTariffBean) {
		JvTariffResultBean jvTariffResultBean = new JvTariffResultBean();
		try {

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
	
	
	
	
	
	
	@RequestMapping(value = "/checkDuplicateTariff", method = RequestMethod.POST)

	public @ResponseBody JvTariffResultBean checkDuplicateTariff(@RequestBody JvTariffBean quotationBean) throws CustomException {
		JvTariffResultBean objTariffRB = new JvTariffResultBean();
		try {
			objTariffRB =objJvTariffService.checkDuplicateTariff(quotationBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objTariffRB;
	}
	
	@RequestMapping(value = "/Duplicate", method = RequestMethod.POST)

	public @ResponseBody JvTariffResultBean Duplicate(@RequestBody JvTariffBean quotationBean) throws CustomException {

		JvTariffResultBean objTariffRB = new JvTariffResultBean();
		try {
			objTariffRB=objJvTariffService.Duplicate(quotationBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objTariffRB;
	}
	
	

	@RequestMapping(value = "/updateJvTariff", method = RequestMethod.POST)
	public @ResponseBody JvTariffResultBean updateJvTariffHeader(@RequestBody JvTariffBean lJvTariffBean)  {
		JvTariffResultBean jvTariffResultBean = new JvTariffResultBean();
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
	public @ResponseBody JvTariffResultBean getJvSummary(@RequestBody String jvTariffNo) throws CustomException {

		JvTariffResultBean jvTariffResultBean = new JvTariffResultBean();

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
	public @ResponseBody JvTariffResultBean editJvSummary(@RequestBody String jvTariffNo) throws CustomException {

		JvTariffResultBean jvTariffResultBean = new JvTariffResultBean();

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

	@RequestMapping("/bulkuploadfile")
	public @ResponseBody JvTariffResultBean bulkuploadfile(MultipartFile file, HttpServletRequest request) throws CustomException {
		JvTariffResultBean objJvTariffResultBean = new JvTariffResultBean();
		try {
			String msg = "Not a valid file format";
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename().toLowerCase();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {

					msg = objJvTariffService.bulkUploadFile(file);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objJvTariffResultBean.setSuccess(true);
						objJvTariffResultBean.setMessage(msg);
					} else {
						objJvTariffResultBean.setSuccess(false);
						objJvTariffResultBean.setMessage(msg);
					}

				} else {
					objJvTariffResultBean.setSuccess(false);
					objJvTariffResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objJvTariffResultBean.setSuccess(false);
			}
			writeExcel(msg, ConfigurationProps.exportFilesPath);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0342", "", "BULK UPLOAD");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objJvTariffResultBean;
	}

	private void writeExcel(String alert, String path) {
		String l_str_file_out = path + "/bulkuploadresult.txt";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			// if file doesnt exists, then create it
			if (!file.exists()) {
				file.createNewFile();
			}

			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(alert);
			bw.close();

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	@RequestMapping("/print")
	public ModelAndView print(@RequestParam("jvTariffNo") String jvTariffNo) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("finance/controlscreen/jvtariff/jvtariffprint");

		List<JvTariffBean> objJvTariffBean = new ArrayList<>();

		objJvTariffBean = objJvTariffService.getJvSummary(jvTariffNo);

		obj.addObject("lJvTariffobj", objJvTariffBean);
		obj.addObject("userName", userName);

		return obj;
	}

	@RequestMapping(value = "/extendQuote", method = RequestMethod.POST)
	public @ResponseBody JvTariffResultBean ectendQuotation(@RequestBody JvTariffResultBean lJvTariffResultBean) throws CustomException {
		JvTariffResultBean jvTariffResultBean = new JvTariffResultBean();
		try {

			jvTariffResultBean.setMessage(objJvTariffService.updateExtendTariff(lJvTariffResultBean));
			jvTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			jvTariffResultBean.setSuccess(false);
			throw new CustomException();
		}
		return jvTariffResultBean;
	}
	
	
	@RequestMapping("/verifyflag")
	public @ResponseBody boolean verifyflag(@RequestParam String jvtariffNo,@RequestParam String flag) throws CustomException {
		boolean delete = false;
		try {
			objJvTariffService.verifyFlag(jvtariffNo, flag);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
	
	//Controller Chanbge
	@RequestMapping(value = "/saveJvTariff1", method = RequestMethod.POST)
	public @ResponseBody JvTariffCategoryResultBean saveJVTariffHeader(@RequestBody JvTariffCategoryBean lJvTariffBean)  {
		JvTariffCategoryResultBean jvTariffResultBean = new JvTariffCategoryResultBean();
		try {

//			jvTariffResultBean.setlJvTariffBean(objJvTariffService.saveJVTariffHeader(lJvTariffBean));
//			jvTariffResultBean.setSuccess(true);
			
			jvTariffResultBean.setlJvTariffBean(objJvTariffService1.saveJVTariffHeader(lJvTariffBean));
			

            if(jvTariffResultBean.getlJvTariffBean().size()>0){
            	lJvTariffBean.setJvTariffNo(jvTariffResultBean.getlJvTariffBean().get(0).getJvTariffNo());
            	jvTariffResultBean =objJvTariffService1.checkDuplicateTariff(lJvTariffBean);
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
	
	
}
