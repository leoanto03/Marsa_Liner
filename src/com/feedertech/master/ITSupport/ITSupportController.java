package com.feedertech.master.ITSupport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Random;

import javax.servlet.http.HttpServletResponse;

import org.jxls.common.Context;
import org.springframework.security.core.context.SecurityContextHolder;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@RestController
@RequestMapping(value = "api/ITSupport")
public class ITSupportController {

	/**
	 * Users who see EVERY ticket on the IT Support list screen (itsupportCtrl.js getSupportList), and so
	 * on the header ticket button too. Keep in step with that screen. Everyone else sees their own.
	 */
	private static final Set<String> ALL_TICKETS_USER_IDS = new HashSet<String>(Arrays.asList("M001", "E046", "E1385", "M022"));

	@Autowired
	private ITSupportService ITSupportService;

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public ITSupportResultBean save(@RequestBody ITSupportBean ITSupportBean) {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.save(ITSupportBean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}
	
	@RequestMapping(value = "/getEmployeeMasterList", method = RequestMethod.GET)
	public ITSupportResultBean getEmployeeMasterList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getEmployeeMasterList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}
	
	@RequestMapping(value = "/getSupportTeamListNMUSer", method = RequestMethod.GET)
	public ITSupportResultBean getSupportTeamListNMUSer() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getSupportTeamListNMUSer();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getSupportTeamList", method = RequestMethod.GET)
	public ITSupportResultBean getSupportTeamList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getSupportTeamList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}


	@RequestMapping(value = "/getSupportTeamUsersList", method = RequestMethod.GET)
	public ITSupportResultBean getSupportTeamUsersList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getSupportTeamUsersList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getRegionHeadList", method = RequestMethod.GET)
	public ITSupportResultBean getRegionHeadList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getRegionHeadList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getSupportList", method = RequestMethod.GET)
	public ITSupportResultBean getSupportList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getSupportList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}
	
	
	@RequestMapping(value = "/discription", method = RequestMethod.GET)
	public ITSupportResultBean discription(@RequestParam("supportId") Integer supportId) {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getdiscription(supportId);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	/**
	 * Header ticket button: counts of the signed-in user's open / pending / needs-action tickets.
	 * Read-only. The user is always the session user; nothing about identity is read from the
	 * request. Answers HTTP 200 with success=false when the lookup fails, so the background poll
	 * never surfaces an error to the user.
	 */
	@RequestMapping(value = "/getMyTicketSummary", method = { RequestMethod.GET, RequestMethod.POST })
	public ITSupportTicketSummaryBean getMyTicketSummary(@RequestParam(value = "limit", required = false, defaultValue = "8") int limit,
			HttpServletResponse response) {
		Object principal = SecurityContextHolder.getContext().getAuthentication() == null ? null
				: SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (!(principal instanceof UserDetail)) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			ITSupportTicketSummaryBean denied = new ITSupportTicketSummaryBean();
			denied.setMessage("Not signed in");
			return denied;
		}
		String userId = ((UserDetail) principal).getUserId();
		int safeLimit = Math.max(0, Math.min(20, limit));
		try {
			return ITSupportService.getMyTicketSummary(userId, ALL_TICKETS_USER_IDS.contains(userId), safeLimit);
		} catch (Exception e) {
			e.printStackTrace();
			ITSupportTicketSummaryBean failed = new ITSupportTicketSummaryBean();
			failed.setMessage("Unable to load ticket summary");
			return failed;
		}
	}

	@RequestMapping(value = "/getSupportListBasedUser", method = RequestMethod.GET)
	public ITSupportResultBean getSupportListBasedUser() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getSupportListBasedUser();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping("/delete")
	public boolean deleteSupport(@RequestParam("supportId") Integer supportId) {
		boolean isDeleted = false;
		try {
			isDeleted = ITSupportService.deleteSupport(supportId);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isDeleted;
	}

	@RequestMapping(value = "/edit")
	public ITSupportResultBean getEdit(@RequestParam("supportId") Integer supportId) {

		ITSupportResultBean objResultBean = new ITSupportResultBean();

		objResultBean = ITSupportService.getEdit(supportId);

		return objResultBean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public ITSupportResultBean Update(@RequestBody ITSupportBean ITSupportBean) {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.update(ITSupportBean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getRaisedByList", method = RequestMethod.GET)
	public ITSupportResultBean getRaisedByList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getRaisedByList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getAssignedToList", method = RequestMethod.GET)
	public ITSupportResultBean getAssignedToList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getAssignedToList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/WaitUserConfirmCountList", method = RequestMethod.GET)
	public ITSupportResultBean WaitUserConfirmCountList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.WaitUserConfirmCountList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getModulesList", method = RequestMethod.GET)
	public ITSupportResultBean getModulesList(@RequestParam("edit") boolean editflag) {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getModulesList(editflag);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getModuleHeads", method = RequestMethod.GET)
	public ITSupportResultBean getModuleHeads(@RequestParam("moduleHead") String moduleHead) {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getModuleHeads(moduleHead);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getSearchList", method = RequestMethod.POST)
	public ITSupportResultBean getSearchList(@RequestBody ITSupportBean ITSupportBean) {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getSearchList(ITSupportBean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getSearchListBasedUser", method = RequestMethod.POST)
	public ITSupportResultBean getSearchListBasedUser(@RequestBody ITSupportBean ITSupportBean) {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getSearchListBasedUser(ITSupportBean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
	public ITSupportResultBean ExportExcel(@RequestBody ITSupportBean ITSupportBean) throws Exception {
		// TODO Auto-generated method stub
		// QuotationRateResultBean list;
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {

			// List<QuotationRateBean>
			// list=quotationService.listFilter(reffbean);
//			objResultBean = ITSupportService.getSearchList(ITSupportBean);
//			List<ITSupportBean> list = objResultBean.getSupportList();
//
//			if (list.size() == 0) {
//				ITSupportBean bean = new ITSupportBean();
//				list.add(bean);
//			}
//			if (list.size() > 0) {
//				String fileName = ConfigurationProps.exportFilesPath + "/ITSupport.xls";
//				System.out.println(fileName);
//				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
//				// workbook.createSheet("Report", 0);
//				WritableSheet excelSheet = workbook.createSheet("Report", 0);
//				workbook.write();
//				workbook.close();
//				try (OutputStream os = new FileOutputStream(fileName)) {
//					List<String> headers = Arrays.asList("TICKET NUMBER", "TURN AROUND TIME", "REQUEST DATE", "ISSUE TYPE", "SUBJECT", "DESCRIPTION", "RAISED BY", "ASSIGNED TO", "STATUS", "REMARKS", "MODULE");
//					Context context = new Context();
//					context.putVar("subLedger", list);
//					SimpleExporter exporter = new SimpleExporter();
//
//					exporter.gridExport(headers, list, "ticketNumber,turnaroundTime,requestDate,issueType,subject,description,raisedBy,assignedTo,status,remarks,moduleName", os);
//
//				} catch (Exception e) {
//				}
//			}
			
			objResultBean = ITSupportService.exportExcel(ITSupportBean,"Admin");
			
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/ExportExcelBasedUser", method = RequestMethod.POST)
	public ITSupportResultBean ExportExcelBasedUser(@RequestBody ITSupportBean ITSupportBean) throws Exception {
		// TODO Auto-generated method stub
		// QuotationRateResultBean list;
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {

			// List<QuotationRateBean>
			// list=quotationService.listFilter(reffbean);
//			objResultBean = ITSupportService.getSearchListBasedUser(ITSupportBean);
//			List<ITSupportBean> list = objResultBean.getSupportList();
//
//			if (list.size() == 0) {
//				ITSupportBean bean = new ITSupportBean();
//				list.add(bean);
//			}
//			if (list.size() > 0) {
//				String fileName = ConfigurationProps.exportFilesPath + "/ITSupport.xls";
//				System.out.println(fileName);
//				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
//				// workbook.createSheet("Report", 0);
//				WritableSheet excelSheet = workbook.createSheet("Report", 0);
//				workbook.write();
//				workbook.close();
//				try (OutputStream os = new FileOutputStream(fileName)) {
//					List<String> headers = Arrays.asList("TICKET NUMBER", "TURN AROUND TIME", "REQUEST DATE", "ISSUE TYPE", "SUBJECT", "DESCRIPTION", "RAISED BY", "ASSIGNED TO", "STATUS", "REMARKS", "MODULE");
//					Context context = new Context();
//					context.putVar("subLedger", list);
//					SimpleExporter exporter = new SimpleExporter();
//
//					exporter.gridExport(headers, list, "ticketNumber,turnaroundTime,requestDate,issueType,subject,description,raisedBy,assignedTo,status,remarks,moduleName", os);
//
//				} catch (Exception e) {
//				}
//			}
			
			objResultBean = ITSupportService.exportExcel(ITSupportBean,"UserBased");
					
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getCompletedList", method = RequestMethod.GET)
	public ITSupportResultBean getCompletedList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getCompletedList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getPendingList", method = RequestMethod.GET)
	public ITSupportResultBean getPendingList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getPendingList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getAssginedList", method = RequestMethod.GET)
	public ITSupportResultBean getAssginedList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getAssginedList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getAgendaList", method = RequestMethod.GET)
	public ITSupportResultBean getAgendaList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getAgendaList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getClosedList", method = RequestMethod.GET)
	public ITSupportResultBean getClosedList() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getClosedList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}

	@RequestMapping(value = "/getsuperUserList", method = RequestMethod.GET)
	public List<ITSupportBean> getsuperUserList(@RequestParam("userId") String userId) {
		List<ITSupportBean> list = new ArrayList<>();
		try {
			list = ITSupportService.getsuperUserList(userId);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;

	}

	@RequestMapping(value = "/getsuperUserListount", method = RequestMethod.GET)
	public ITSupportResultBean getsuperUserListount(@RequestParam("userId") String userId) {
		ITSupportResultBean list = new ITSupportResultBean();
		try {
			list = ITSupportService.getsuperUserListount(userId);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;

	}

	@RequestMapping(value = "/superUserList", method = RequestMethod.POST)
	public ITSupportResultBean superUserList(@RequestBody ITSupportBean ITSupportBean) {
		ITSupportResultBean list = new ITSupportResultBean();
		try {
			list = ITSupportService.getsuperUserId(ITSupportBean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;

	}

	@RequestMapping(value = "/uploadfileItSupport")
	public @ResponseBody ITSupportResultBean uploadfileItSupport(MultipartFile file) throws IOException {
		ITSupportResultBean ResultBean = new ITSupportResultBean();
		try {
			ResultBean = ITSupportService.uploadfileItSupport(file);
			ResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ResultBean;

	}
	
	@RequestMapping(value = "/getAdditionalCCMailList", method = RequestMethod.GET) 
	public ITSupportResultBean getAdditionalCCMailList() throws Exception  {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getAdditionalCCMailList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}
	
	@RequestMapping(value = "/getissueTypeDetails", method = RequestMethod.GET)
	public ITSupportResultBean getissueTypeDetails() {
		ITSupportResultBean objResultBean = new ITSupportResultBean();
		try {
			objResultBean = ITSupportService.getissueTypeDetails();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}
}
