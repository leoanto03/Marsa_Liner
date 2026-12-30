package com.feedertech.finance.controlscreen.tariffTicketRequest;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.master.ITSupport.ITSupportResultBean;

@RestController
@RequestMapping(value = "app/tariffticket")
public class TariffTicketController {
	
	@Value("${export.files.absolutePath}")
	private String systemPath;
	
	@Autowired
	private TariffTicketService tariffTicketService;
	
	@RequestMapping("/list")
	public List<TariffRequestBean> getTariffTicketList(@RequestParam String tariffType, @RequestParam String port, @RequestParam String status, @RequestParam int limit, @RequestParam int offset) {
		List<TariffRequestBean> requestList = new ArrayList<>();
		try {
			
			requestList = tariffTicketService.getTariffTicketList(tariffType, port, status, limit, offset);
			
		} catch (Exception e) {
			System.out.println("ADDED LOG : ERROR WHILE FETHING REQUEST LIST");
			e.printStackTrace();
		}
		
		return requestList;
	}
	
	@RequestMapping("/getRequest")
	public TariffRequestBean getRequest(@RequestParam String ticketNo) {
		TariffRequestBean tariffRequest = new TariffRequestBean();
		try {
			tariffRequest = tariffTicketService.getRequest(ticketNo);
		} catch (Exception e) {
			System.out.println("ADDED LOG : ERROR WHILE GETTING REQUEST");
			e.printStackTrace();
		}
		
		return tariffRequest;
	}
	
	@RequestMapping("/getResponse")
	public TariffResponseBean getResponse(@RequestParam String ticketNo) {
		TariffResponseBean tariffResponse = new TariffResponseBean();
		try {
			tariffResponse = tariffTicketService.getResponse(ticketNo);
		} catch (Exception e) {
			System.out.println("ADDED LOG : ERROR WHILE GETTING RESPONSE");
			e.printStackTrace();
		}
		
		return tariffResponse;
	}
	
	@RequestMapping("/getTariffTicket")
	public TariffTicketBean getTariffTicket(@RequestParam String ticketNo) {
		TariffTicketBean tariffTicketBean = new TariffTicketBean();
		try {
			TariffRequestBean tariffRequest = tariffTicketService.getRequest(ticketNo);
			TariffResponseBean tariffResponse = tariffTicketService.getResponse(ticketNo);
			tariffTicketBean.setTariffTicketNo(ticketNo);
			tariffTicketBean.setTariffRequest(tariffRequest);
			tariffTicketBean.setTariffResponse(tariffResponse);
			
		} catch (Exception e) {
			System.out.println("ADDED LOG : ERROR WHILE SAVING REQUEST");
			e.printStackTrace();
		}
		
		return tariffTicketBean;
	}
	
	@RequestMapping(value = "/saveRequest", method = RequestMethod.POST)
	public CommonUtilityBean saveRequest(@RequestBody TariffRequestBean tariffRequest) {
		CommonUtilityBean resultBean = new CommonUtilityBean();
		resultBean.setSuccess(true);
		try {
			System.out.println("Request reached");
			String ticketNo = tariffRequest.getTariffTicketNo();
			if(ticketNo == null || ticketNo.isEmpty()) {
				ticketNo = tariffTicketService.generateNewTicket();
				tariffRequest.setTariffTicketNo(ticketNo);
				resultBean.setTariffTicketNo(ticketNo);
			}
			
			tariffTicketService.saveRequest(tariffRequest);
			
		} catch (Exception e) {
			resultBean.setSuccess(false);
			resultBean.setMessage("Error while saving ticket");
			System.out.println("ADDED LOG : ERROR WHILE SAVING REQUEST");
			e.printStackTrace();
		}
		
		return resultBean;
	}
	
	@RequestMapping("/updateRequest")
	public CommonUtilityBean updateRequest( @RequestBody TariffRequestBean tariffRequest) {
		CommonUtilityBean resultBean = new CommonUtilityBean();
		resultBean.setSuccess(true);
		try {
			tariffTicketService.updateRequest(tariffRequest);		
		} catch (Exception e) {
			resultBean.setSuccess(false);
			System.out.println("ADDED LOG : ERROR WHILE UPDATING REQUEST");
			e.printStackTrace();
		}
		
		return resultBean;
	}
	
	@RequestMapping("/submitRequest")
	public CommonUtilityBean submitRequest(@RequestBody TariffRequestBean tariffRequest, HttpServletRequest httpRequest) {
		CommonUtilityBean resultBean = new CommonUtilityBean();
		resultBean.setSuccess(true);
		try {
			
			String ticketNo = tariffRequest.getTariffTicketNo();
			if(ticketNo == null || ticketNo.isEmpty()) {
				ticketNo = tariffTicketService.generateNewTicket();	
				tariffRequest.setTariffTicketNo(ticketNo);
				resultBean.setTariffTicketNo(ticketNo);
				tariffTicketService.saveRequest(tariffRequest);
			} else {
				tariffTicketService.updateRequest(tariffRequest);
			}
			
			tariffTicketService.submitRequest(tariffRequest);
			
		} catch (Exception e) {
			System.out.println("ADDED LOG : ERROR WHILE SUBMITTING REQUEST");
			resultBean.setSuccess(false);
			e.printStackTrace();
		}
		
		return resultBean;
	}
	
	@RequestMapping("/approveRequest")
	public CommonUtilityBean approveRequest( @RequestBody TariffRequestBean tariffRequestBean) {
		CommonUtilityBean resultBean = new CommonUtilityBean();
		resultBean.setSuccess(true);
		try {
			
			boolean isApproved = tariffTicketService.approveRequest(tariffRequestBean.getTariffTicketNo(), tariffRequestBean.getApproverRemarks());
			// SEND APPROVE MAIL ALERT
			if(isApproved) {
				tariffTicketService.sendApproveAlert(tariffRequestBean.getTariffTicketNo());
			}
			
		} catch (Exception e) {
			resultBean.setSuccess(false);
			System.out.println("ADDED LOG : ERROR WHILE SUBMITTING REQUEST");
			e.printStackTrace();
		}
		
		return resultBean;
	}
	
	@RequestMapping("/saveResponse")
	public CommonUtilityBean saveResponse(@RequestBody TariffResponseBean tariffResponse) {
		CommonUtilityBean resultBean = new CommonUtilityBean();
		resultBean.setSuccess(true);
		try {
			tariffTicketService.saveResponse(tariffResponse);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			System.out.println("ADDED LOG : ERROR WHILE SAVING RESPONSE");
			e.printStackTrace();
		}
		
		return resultBean;
	}

	@RequestMapping("/updateResponse")
	public CommonUtilityBean updateResponse(@RequestBody TariffResponseBean tariffResponse) {
		CommonUtilityBean resultBean = new CommonUtilityBean();
		resultBean.setSuccess(true);
		try {
			tariffTicketService.updateResponse(tariffResponse);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			System.out.println("ADDED LOG : ERROR WHILE UPDATING RESPONSE");
			e.printStackTrace();
		}
		
		return resultBean;
	}
	
	@RequestMapping("/submitResponse")
	public CommonUtilityBean submitResponse(@RequestBody TariffResponseBean tariffResponse) {
		CommonUtilityBean resultBean = new CommonUtilityBean();
		resultBean.setSuccess(true);
		try {
			boolean isResponseSaved = tariffTicketService.isResponseSaved(tariffResponse.getTariffTicketNo());
			
			if(!isResponseSaved) {
				tariffTicketService.saveResponse(tariffResponse);
			} else {
				tariffTicketService.updateResponse(tariffResponse);
			}
			
			tariffTicketService.submitResponse(tariffResponse);
			// SEND AMENDMENT MAIL ALERT
			tariffTicketService.sendAmendmentAlert(tariffResponse);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			System.out.println("ADDED LOG : ERROR WHILE SUBMITTING RESPONSE");
			e.printStackTrace();
		}
		
		return resultBean;
	}
	
	@RequestMapping("/saveUploadFiles")
	public CommonUtilityBean saveUploadFiles(@RequestParam("files") MultipartFile[] files, @RequestParam String tariffTicketNo, @RequestParam String uploadType) {
		CommonUtilityBean resultBean = new CommonUtilityBean();
		resultBean.setSuccess(true);

		try {
			List<String> fileNames = new ArrayList<>();
			
			String folderPath = systemPath + "/TARIFF_TICKETS/" + tariffTicketNo + "/" + uploadType;
			File folderPathFile = new File(folderPath);
			if (!folderPathFile.exists()) {
				folderPathFile.mkdirs();
			}

			for (MultipartFile file : files) {
				String fileName = FileNameUtil.sanitize(file.getOriginalFilename()).trim().replaceAll("[#@&;$:'\\\"\\\\(\\\\)]", "_");
				fileNames.add(fileName);
				
				String filePath = folderPath + "/" + fileName;

				File outputFile = new File(filePath);
				FileOutputStream fos = new FileOutputStream(outputFile);
				fos.write(file.getBytes());
				fos.close();
			}
			
			tariffTicketService.saveUploadFiles(fileNames, folderPath, tariffTicketNo, uploadType);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			e.printStackTrace();
		}

		return resultBean;
	}
	
	@RequestMapping("/approveUserList")
	public List<CommonUtilityBean> getApproveUserList() {
		List<CommonUtilityBean> approveUserList = new ArrayList<>();
		try {
			approveUserList = tariffTicketService.getApproveUserList();
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return approveUserList;
	}
	
	@RequestMapping("/saveDiscussion")
	public CommonUtilityBean saveDiscussion(@RequestBody TariffTicketDiscussionBean discussionBean) {
		CommonUtilityBean responseBean = new CommonUtilityBean();
		responseBean.setSuccess(true);
		try {
			tariffTicketService.saveDiscussion(discussionBean);
		} catch(Exception e) {
			responseBean.setSuccess(false);
			e.printStackTrace();
		}
		
		return responseBean;
	}
	
	@RequestMapping(value = "/getSupportTeamUsersList", method = RequestMethod.GET)
	public ITSupportResultBean getSupportTeamUsersList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = tariffTicketService.getSupportTeamUsersList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}
	
	@RequestMapping(value = "/sendSubmitAlert", method = RequestMethod.GET)
	public CommonUtilityBean sendSubmitAlert(@RequestParam String tariffTicketNo) {
		CommonUtilityBean responseBean = new CommonUtilityBean();
		responseBean.setSuccess(true);
		try {
			tariffTicketService.sendSubmitAlert(tariffTicketNo);
		} catch(Exception e) {
			responseBean.setSuccess(false);
			e.printStackTrace();
		}
		
		return responseBean;
	}
	
	@RequestMapping(value = "/deleteTariffTicket")
	public CommonUtilityBean deleteTariffRequest(@RequestParam String tariffTicketNo) {
		CommonUtilityBean responseBean = new CommonUtilityBean();
		responseBean.setSuccess(true);
		try {
			tariffTicketService.deleteTariffRequest(tariffTicketNo);
		} catch(Exception e) {
			responseBean.setSuccess(false);
			e.printStackTrace();
		}
		
		return responseBean;
	}
	
}
