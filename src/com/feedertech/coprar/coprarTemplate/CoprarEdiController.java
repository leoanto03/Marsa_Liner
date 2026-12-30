package com.feedertech.coprar.coprarTemplate;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/coprarEdi")
public class CoprarEdiController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CoprarEdiController.class);
	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;


	@Autowired
	CoprarEdiService sEdiService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getVoyageList")
	public @ResponseBody CoprarEdiResultBean getVoyageList() throws CustomException {
		CoprarEdiResultBean objBean = null;
		try {
			objBean = sEdiService.getVoyageList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}
	
	
	
	@RequestMapping("/voyagePolList")
	public @ResponseBody CoprarEdiResultBean getVoyagePolList(@RequestParam("voyage") String voyage) throws CustomException {
		CoprarEdiResultBean objBean = new CoprarEdiResultBean();
		

		try {
			objBean = sEdiService.getVoyagePolList(voyage);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	
	
	
	
	
	@RequestMapping("/voyagePodList")
	public @ResponseBody CoprarEdiResultBean getVoyagePodList(@RequestParam("voyage") String voyage) throws CustomException {
		CoprarEdiResultBean objBean = new CoprarEdiResultBean();
		

		try {
			objBean = sEdiService.getVoyagePodList(voyage);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	
	@RequestMapping(value = "/loadcoprar", method = RequestMethod.GET)
	public @ResponseBody CoprarEdiResultBean getScheduleVoyageList(@RequestParam("voyage") String voyage,@RequestParam("pol") String pol, @RequestParam("shipmentterms") String shipmentterms,@RequestParam("loadrotno") String loadrotno,HttpServletRequest request) throws Exception {
		CoprarEdiResultBean coprarResultBean = new CoprarEdiResultBean();
		
		try {
			
			coprarResultBean=sEdiService.getCoprarList(voyage,pol,shipmentterms,loadrotno);
			if(coprarResultBean.getLhdrList() != null && coprarResultBean.getLhdrList().size() > 0){
				String fullPath = sEdiService.generatecoprarEdiTextDocument(coprarResultBean, ediFileUploadPath);
				coprarResultBean.setFullPath(fullPath);
				coprarResultBean.setSuccess(true);
			}else{
				coprarResultBean.setSuccess(false);
				coprarResultBean.setMessage("No Records found");
			}
		} catch (Exception e) {
			
			e.printStackTrace();
	} finally {
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3598", "", "GENERATE");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
		return coprarResultBean;
		
	}
	

	
	
	
	@RequestMapping(value = "/dischargecoprar", method = RequestMethod.GET)
	public  @ResponseBody CoprarEdiResultBean getdischargeVoyageList(@RequestParam("voyage") String voyage,@RequestParam("pod") String pod,@RequestParam("shipmentterms") String shipmentterms,@RequestParam("disrotno") String disrotno, HttpServletRequest request) throws Exception {
		CoprarEdiResultBean coprarResultBean = new CoprarEdiResultBean();
	
		try {
			
				coprarResultBean=sEdiService.getCoprardischrageList(voyage,pod,shipmentterms,disrotno);
				if(coprarResultBean.getDishdrList() != null && coprarResultBean.getDishdrList().size() > 0){
					String fullPath = sEdiService.generatecoprarEdidischrageTextDocument(coprarResultBean, ediFileUploadPath);
					coprarResultBean.setFullPath(fullPath);
					coprarResultBean.setSuccess(true);
				}else{
					coprarResultBean.setSuccess(false);
					coprarResultBean.setMessage("No Records found");
				}
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	
		return coprarResultBean;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}