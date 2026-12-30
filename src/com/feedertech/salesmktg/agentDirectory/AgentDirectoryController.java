package com.feedertech.salesmktg.agentDirectory;

import java.io.File;
import java.io.FileOutputStream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.CustomerMasterResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.customerEmails.CustomerEmailResultBean;

@RestController
@RequestMapping("agentService/agentDirectory")
public class AgentDirectoryController {

    @Autowired
    private AgentDirectoryService agentDirectoryService;
    
    @Autowired
	AuditLogDAO auditLogDao;
    
    @Value("${report.export.files.absolutePath}")
	private String Agentpath;

    // Endpoint to fetch the agent list
    @RequestMapping(value = "/agentList", method = RequestMethod.GET)
    public AgentDirectoryResultBean getAgentList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
        AgentDirectoryResultBean resultBean = new AgentDirectoryResultBean();
        try {
            resultBean.setAgentList(agentDirectoryService.getAgentList(limit, offset));
            resultBean.setSuccess(true);
        } catch (Exception e) {
            e.printStackTrace();
            resultBean.setSuccess(false);
            resultBean.setMessage("Error retrieving agent list.");
        } finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3829", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
        
        return resultBean;
    }
    

    @RequestMapping(value = "/uploadfile", method = RequestMethod.POST)
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file, @RequestParam String actionFlag) {
        AgentDirectoryResultBean resultBean = new AgentDirectoryResultBean();
        String message = "";
        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String code = userDetails.getUserId();
        try {
            if (!file.isEmpty()) {
                String fileName = file.getOriginalFilename();
                if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
                    message = agentDirectoryService.uploadFile(file,actionFlag);
                    
                    String filepath = Agentpath+"AgentDirectory/" +code;

        			
        			String path = filepath +"/"+ file.getOriginalFilename();
        			
        			  File directory = new File(filepath);
        			    if (! directory.exists()){
        			        directory.mkdirs();
        			        
        			    }
        			File checkfile = new File(filepath);
        			if (!checkfile.exists())
        				checkfile.mkdir();

        			File convFile = new File(path);

        			FileOutputStream fos = new FileOutputStream(convFile);
        			fos.write(file.getBytes());
        			fos.close();
                    agentDirectoryService.SaveuploadFile(file,path);

                    if (message.contains("File uploaded successfully!")) {
                        resultBean.setSuccess(true);
                    } else {
                        resultBean.setSuccess(false);
                    }

                    resultBean.setMessage(message);
                } else {
                    resultBean.setSuccess(false);
                    message = "Not a valid file format";
                    resultBean.setMessage(message);
                }
            } else {
                resultBean.setMessage("Not a valid file content");
                resultBean.setSuccess(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
            resultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
            return new ResponseEntity<>(resultBean, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(resultBean, HttpStatus.OK);
    }
    
    
    
    @RequestMapping("/editAgent")
	public AgentDirectoryBean editCustomer(@RequestParam("agentCode") String agentCode) {
    	AgentDirectoryBean agentDirectoryBean = new AgentDirectoryBean();
		try {
			agentDirectoryBean = agentDirectoryService.editAgent(agentCode);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentDirectoryBean;
	}
    
    @RequestMapping("/updateAgent")
	public AgentDirectoryResultBean updateCustomer(@RequestBody AgentDirectoryBean agentDirectoryBean) {
    	AgentDirectoryResultBean result = new AgentDirectoryResultBean();
		try {
			result = agentDirectoryService.updateAgent(agentDirectoryBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
    
    @RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody AgentDirectoryResultBean exportExcel( HttpServletRequest request,HttpServletResponse response) throws CustomException {
    	AgentDirectoryResultBean reportResultBean = new AgentDirectoryResultBean();
		try {
			agentDirectoryService.excellexport(ConfigurationProps.exportFilesPath, null);
			reportResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportResultBean;
	}








}