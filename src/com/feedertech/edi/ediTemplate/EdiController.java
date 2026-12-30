package com.feedertech.edi.ediTemplate;

import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.operation.dpa.portnet.PortNetResultBean;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;

@Controller
@RequestMapping(value = "app/Edi")
public class EdiController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(EdiController.class);

	@Autowired
	EdiService sEdiService;

	@Autowired
	AuditLogDAO auditLogDao;


	
	@RequestMapping("/add")
	public @ResponseBody EdiResultBean addEdiTemplateDetails(@RequestBody EdiBean objEDIBean) throws CustomException {
		EdiResultBean bEdiResultBean = new EdiResultBean();
		try {
			bEdiResultBean.setSuccess(sEdiService.addEdiTemplateDetails(objEDIBean));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bEdiResultBean;
	}

	@RequestMapping("/update")
	public @ResponseBody EdiResultBean updateEdiTemplateDetails(@RequestBody EdiBean objEDIBean) throws CustomException {
		EdiResultBean bEdiResultBean = new EdiResultBean();
		try {
			bEdiResultBean.setSuccess(sEdiService.updateEdiTemplateDetails(objEDIBean));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bEdiResultBean;
	}

	@RequestMapping("/column")
	public @ResponseBody EdiResultBean getTemplateColumn() throws CustomException {
		EdiResultBean bEdiResultBean = new EdiResultBean();
		try {
			bEdiResultBean.setlEdiBean(sEdiService.getTemplateColumn());
			bEdiResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bEdiResultBean;
	}

	@RequestMapping("/templateData")
	public @ResponseBody EdiResultBean getEdiTemplateData() throws CustomException {
		EdiResultBean bEdiResultBean = new EdiResultBean();
		try {
			bEdiResultBean.setlEdiBean(sEdiService.getEdiTemplateData());
			bEdiResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0237", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return bEdiResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody EdiResultBean deleteEdi(@RequestBody String id) throws CustomException {
		EdiResultBean bEdiResultBean = new EdiResultBean();
		try {

			bEdiResultBean.setSuccess(sEdiService.delete(id));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bEdiResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody EdiResultBean getEditEdiTemplateData(@RequestBody int id) throws CustomException {
		EdiResultBean bEdiResultBean = new EdiResultBean();
		try {
			bEdiResultBean.setlEdiBean(sEdiService.getEditEdiTemplateData(id));
			bEdiResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bEdiResultBean;
	}

	@RequestMapping("/generateEdi")
	public @ResponseBody EdiResultBean generateEdiTemplate(@RequestBody int id) throws CustomException {
		EdiResultBean bEdiResultBean = new EdiResultBean();
		try {
			bEdiResultBean.setlEdiBean(sEdiService.generateEdiTemplate(id));
			bEdiResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bEdiResultBean;
	}

	@RequestMapping(value = "/ediformat", method = RequestMethod.POST)
	public @ResponseBody EdiResultBean generateEDI(@RequestBody EdiBean objEdiBean) {
		EdiResultBean bEdiResultBean = new EdiResultBean();
		Gson gson = new Gson();
		String json = gson.toJson(objEdiBean.getDetailData().get(0));

		HashMap<String, String> map = new Gson().fromJson(json, new TypeToken<HashMap<String, String>>() {
		}.getType());

		String response = "";

		try {
			response = CheckingJsonData(json);
			;
			if (response.contains("Exception")) {
				response = response.replace("java.lang.Exception:", "");
			} else {
				response = response;
			}
			bEdiResultBean.setMessage(response);
			bEdiResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			response = e.toString().replace("java.lang.Exception:", "");
		}

		return bEdiResultBean;

	}

	public String CheckingJsonData(String request) throws Exception {

		String response = "";
		try {

			JsonParser jsonParser = new JsonParser();
			JsonObject reqJObj = (JsonObject) jsonParser.parse(request);
			String func = "";
			String customer = "";

			HashMap<String, String> map = new Gson().fromJson(request, new TypeToken<HashMap<String, String>>() {
			}.getType());

			if (!request.contains("customer")) {
				throw new Exception("100:Mandatory element 'customer' is missing");
			} else {
				customer = reqJObj.get("customer").getAsString();
			}

			response = "Success";
			JsonArray estNumsArr = new JsonArray();
			String estimation = "";

			response = sEdiService.generateEDI(map);
			System.out.println(response);

		} catch (Exception e) {
			e.printStackTrace();
			response = e.toString();
		}
		return response;

	}

	@RequestMapping("/generateInvoiceEDI")
	public @ResponseBody EdiResultBean generateInvoiceEDI(@RequestBody String invoiceNumber, HttpServletRequest request) throws CustomException {
		EdiResultBean bEdiResultBean = new EdiResultBean();
		try {
			String data = sEdiService.generateInvoiceEDI(invoiceNumber, ConfigurationProps.exportFilesPath);
			System.out.println("TEST");
			;
			System.out.println(data);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0291", "", "GENERATEEDI");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return bEdiResultBean;
	}

	@RequestMapping("/uploadfile")
	public @ResponseBody PortNetResultBean uploadFile(@RequestParam("file") MultipartFile file, @RequestParam("vessel") String vessel, @RequestParam("voyage") String voyage, @RequestParam("pol") String pol, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		PortNetResultBean objPortNetResultBean = new PortNetResultBean();
		EdiBean bean = new EdiBean();
		bean.setVessel(vessel);
		bean.setVoyage(voyage);
		bean.setPol(pol);
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("edi") || fileName.endsWith("txt") || fileName.endsWith("EDI") || fileName.endsWith("TXT")) {
					boolean msg = sEdiService.getUploadFile(file, bean, ConfigurationProps.exportFilesPath);
					objPortNetResultBean.setSuccess(msg);
				} else {
					objPortNetResultBean.setSuccess(false);

				}

			} else {
				objPortNetResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0346", "", "EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPortNetResultBean;
	}

	@RequestMapping("/uploadcomparefile")
	public @ResponseBody EdiResultBean uploadCompFile(MultipartFile bailefile, MultipartFile dpafile, String port, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		EdiResultBean objEdiResultBean= new EdiResultBean();
		String message = "";
		try {
			if (!bailefile.isEmpty() && !dpafile.isEmpty()) {

				String fileName = bailefile.getOriginalFilename();
				String dpafileName = dpafile.getOriginalFilename();
				System.out.println(fileName + "--" + dpafileName);
				if ((fileName!=null && (fileName.toLowerCase().endsWith("edi") || fileName.toLowerCase().endsWith("txt") || fileName.endsWith("EDI") || fileName.endsWith("TXT")))
						&& (dpafileName!=null && (dpafileName.toUpperCase().endsWith("XLS") || dpafileName.toUpperCase().endsWith("XLSX") || dpafileName.endsWith("xlsx") || dpafileName.endsWith("xlsx")))) {
					message = sEdiService.uploadFile(dpafile);
					
			if (!"SUCCESS".equalsIgnoreCase(message)) {
					    objEdiResultBean.setSuccess(false);
					    objEdiResultBean.setMessage(message);
					return objEdiResultBean; 
					}
			
					objEdiResultBean = sEdiService.uploadCompFile(bailefile, dpafile, port, ConfigurationProps.exportFilesPath);
					objEdiResultBean.setSuccess(true);
				} else {
					objEdiResultBean.setSuccess(false);

				}

			} else {
				objEdiResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0347", "", "COMPAREFILE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objEdiResultBean;
	}
}
