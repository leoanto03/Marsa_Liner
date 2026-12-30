package com.feedertech.finance.controlscreen.tariffTicketRequest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.master.ITSupport.ITSupportBean;
import com.feedertech.master.ITSupport.ITSupportQueryUtil;
import com.feedertech.master.ITSupport.ITSupportResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportQueryUtil;

@Repository
public class TariffTicketDaoImpl implements TariffTicketDao {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	
	@Override
	public List<TariffRequestBean> getTariffTicketList(String tariffType, String port, String status, int limit, int offset) {
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		// List<TariffRequestBean> requestList = jdbcTemplate.query(TariffTicketQueryUtil.GET_TARIFF_TICKET_LIST, new Object[] { status, status, count, offset }, tariffRequestRowMapper(true) );
		List<TariffRequestBean> requestList = jdbcTemplate.query(TariffTicketQueryUtil.GET_TARIFF_TICKET_LIST, new Object[] { userDetails.getUserId(), tariffType, port, status, limit, offset }, tariffRequestRowMapper(true) );
		auditLogDao.auditLogForInsertList(new Object(), "F3816", "", "LIST");
		return requestList;
	}
	
	@Override
	public List<TariffRequestBean> getRequestList(String ticketNo) {
		List<TariffRequestBean> requestList = jdbcTemplate.query(TariffTicketQueryUtil.GET_REQUEST_LIST, new Object[] { ticketNo }, tariffRequestRowMapper(false) );
		
		for(TariffRequestBean tariffRequest : requestList) {
			List<TariffTicketFileBean> files = jdbcTemplate.query(TariffTicketQueryUtil.GET_TARIFF_FILES, new Object[] { ticketNo, "USER" }, new BeanPropertyRowMapper<TariffTicketFileBean>(TariffTicketFileBean.class));
			tariffRequest.setFiles(files);
		}
		return requestList;
	}
	
	@Override
	public List<TariffResponseBean> getResponseList(String ticketNo) {
		List<TariffResponseBean> responseList = jdbcTemplate.query(TariffTicketQueryUtil.GET_RESPONSE_LIST, new Object[] { ticketNo }, tariffResponseRowMapper(false) );
		
		for(TariffResponseBean tariffResponse : responseList) {
			List<TariffTicketFileBean> files = jdbcTemplate.query(TariffTicketQueryUtil.GET_TARIFF_FILES, new Object[] { ticketNo, "SUPPORT" }, new BeanPropertyRowMapper<TariffTicketFileBean>(TariffTicketFileBean.class));
			tariffResponse.setFiles(files);
		}
		return responseList;
	}

	@Override
	public String generateNewTicket() {
		String maxTicketNo = jdbcTemplate.queryForObject(TariffTicketQueryUtil.GET_MAX_TICKET, String.class);
		int number = Integer.parseInt(maxTicketNo.substring(4));
		return "TT" + String.format("%ty", new Date()) + "" + String.format("%05d", number + 1);
	}

	@Override
	public TariffRequestBean getRequest(String ticketNo) {
		List<TariffRequestBean> results = jdbcTemplate.query(TariffTicketQueryUtil.GET_REQUEST, new Object[] { ticketNo }, tariffRequestRowMapper(false)) ;
		TariffRequestBean tariffRequest = results.isEmpty() ? null : results.get(0);
		List<TariffTicketFileBean> files = jdbcTemplate.query(TariffTicketQueryUtil.GET_TARIFF_FILES, new Object[] { ticketNo, "USER" }, new BeanPropertyRowMapper<TariffTicketFileBean>(TariffTicketFileBean.class));
		tariffRequest.setFiles(files);
		return tariffRequest;
	}

	@Override
	public TariffResponseBean getResponse(String ticketNo) {
		List<TariffResponseBean> results = jdbcTemplate.query(TariffTicketQueryUtil.GET_RESPONSE, new Object[] { ticketNo }, tariffResponseRowMapper(false));
		TariffResponseBean tariffResponse = results.isEmpty() ? null : results.get(0);
		
		if(tariffResponse != null) {
			List<TariffTicketFileBean> files = jdbcTemplate.query(TariffTicketQueryUtil.GET_TARIFF_FILES, new Object[] { ticketNo, "SUPPORT" }, new BeanPropertyRowMapper<TariffTicketFileBean>(TariffTicketFileBean.class));
			tariffResponse.setFiles(files);
			
			List<TariffTicketDiscussionBean> discussions = jdbcTemplate.query(TariffTicketQueryUtil.GET_TARIFF_TICKET_DISCUSSION, new Object[] { ticketNo }, new BeanPropertyRowMapper<TariffTicketDiscussionBean>(TariffTicketDiscussionBean.class));
			tariffResponse.setDiscussions(discussions);
		}
		
		return tariffResponse;
	}

	@Override
	public TariffTicketBean getTariffTicket(String ticketNo) {
		TariffTicketBean tariffTicketBean = new TariffTicketBean();
		tariffTicketBean.setTariffRequest(getRequest(ticketNo));
		tariffTicketBean.setTariffResponse(getResponse(ticketNo));
		return tariffTicketBean;
	}

	@Override
	public List<CommonUtilityBean> getApproveUserList() {
		List<CommonUtilityBean> approveUserList = jdbcTemplate.query(TariffTicketQueryUtil.GET_APPROVE_USERS_LIST, new BeanPropertyRowMapper<CommonUtilityBean>(CommonUtilityBean.class));
		return approveUserList;
	}
	
	@Override
	public ITSupportResultBean getSupportTeamUsersList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportBean> supportTeamUserList = new ArrayList<>();
		Boolean isSuccess = false;
		try {
			
			supportTeamUserList = jdbcTemplate.query(TariffTicketQueryUtil.GET_SUPPORT_USER_LIST,
					new BeanPropertyRowMapper<>(ITSupportBean.class));
			bean.setSupportTeamUserList(supportTeamUserList);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_SUPPORT_TEAM_USERS :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public void saveRequest(TariffRequestBean tariffRequest) {
		
		String ports = String.join(",", tariffRequest.getPorts());
		String status = "SAVED";
		tariffRequest.setStatus(status);
		String requestSubject = getTariffType(tariffRequest.getTariffType()) + " " + tariffRequest.getRequestType() + " Request - " + ports + " - " + tariffRequest.getTariffTicketNo();
		tariffRequest.setSubject(requestSubject);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String requestBy = userDetails.getUserId();
		tariffRequest.setRequestBy(requestBy);
		
		jdbcTemplate.update(TariffTicketQueryUtil.INSERT_TARIFF_REQUEST, new Object[] {
				tariffRequest.getTariffTicketNo(), tariffRequest.getRequestBy(), tariffRequest.getSubject(),
				tariffRequest.getDescription(), tariffRequest.getEffectiveDate(), tariffRequest.getRequestType(), 
				tariffRequest.getTariffType(), ports, tariffRequest.getApprovedBy(), tariffRequest.getStatus(), tariffRequest.getCurrency()
		});
		
		// UPDATE LAST CREATED TICKET
		jdbcTemplate.update(TariffTicketQueryUtil.UPDATE_LAST_CREATED_TICKET, new Object[] { tariffRequest.getTariffTicketNo() });
		
	}

	@Override
	public void updateRequest(TariffRequestBean tariffRequest) {
		
		String ports = String.join(",", tariffRequest.getPorts());
		String status = "SAVED";
		tariffRequest.setStatus(status);
		String requestSubject = getTariffType(tariffRequest.getTariffType()) + " " + tariffRequest.getRequestType() + " Request - " + ports + " - " + tariffRequest.getTariffTicketNo();
		tariffRequest.setSubject(requestSubject);
		
		jdbcTemplate.update(TariffTicketQueryUtil.UPDATE_TARIFF_REQUEST, new Object[] {
				tariffRequest.getSubject(), tariffRequest.getDescription(), tariffRequest.getEffectiveDate(), tariffRequest.getRequestType(), 
				tariffRequest.getTariffType(), ports, tariffRequest.getApprovedBy(), tariffRequest.getStatus(), tariffRequest.getCurrency(), tariffRequest.getTariffTicketNo()
		});
		
		
		deleteDeletedFiles(tariffRequest.getTariffTicketNo(), "USER", tariffRequest.getFiles());
		
	}

	@Override
	public void submitRequest(TariffRequestBean tariffRequest) {
		
		String tariffTicketId = tariffRequest.getTariffTicketNo();
		
		jdbcTemplate.update(TariffTicketQueryUtil.SUBMIT_TARIFF_REQUEST, new Object[] {
				tariffTicketId
		});
						
	}
	
	@Override
	public boolean approveRequest(String ticketNo, String approverRemarks) {
		
		System.out.println("ADDED LOG TARIFF TICKET : INSIDE APPROVE REQUEST BEFORE");
		
		Boolean isRequestApproved = jdbcTemplate.queryForObject(TariffTicketQueryUtil.IS_REQUEST_APPROVED, new Object[] { ticketNo }, Boolean.class);
		if(isRequestApproved) {
			return false;
		}
		
		jdbcTemplate.update(TariffTicketQueryUtil.APPROVE_TARIFF_REQUEST, new Object[] {
				approverRemarks, ticketNo
		});
		
		System.out.println("ADDED LOG TARIFF TICKET : INSIDE APPROVE REQUEST AFTER");
		
		return true;
		
	}

	@Override
	public void saveResponse(TariffResponseBean tariffResponse) {
		String changesLevel = String.join(",", tariffResponse.getChangesLevel());
		String currencies = String.join(",", tariffResponse.getCurrencies());
		String modules = String.join(",", tariffResponse.getModules());
		String status = "SAVED";
		
		jdbcTemplate.update(TariffTicketQueryUtil.INSERT_TARIFF_RESPONSE, new Object[] {
				tariffResponse.getTariffTicketNo(), tariffResponse.getResponseBy(), tariffResponse.isDeploymentNeed(), changesLevel,
				tariffResponse.getTableChanges(), tariffResponse.getFunctionChanges(), tariffResponse.getViewChanges(), tariffResponse.getCodeChanges(), tariffResponse.getInterimCount(), tariffResponse.isSkypeOrCallDiscussionAvailable(),
				tariffResponse.isOtherModuleChangesAvailable(), modules, tariffResponse.isMoreThanOneCurrencyCalculation(), currencies, tariffResponse.getRemarks(), status
		});
	}

	@Override
	public void updateResponse(TariffResponseBean tariffResponse) {
		String changesLevel = String.join(",", tariffResponse.getChangesLevel());
		String currencies = String.join(",", tariffResponse.getCurrencies());
		String modules = String.join(",", tariffResponse.getModules());
		String status = "SAVED";
		
		jdbcTemplate.update(TariffTicketQueryUtil.UPDATE_TARIFF_RESPONSE, new Object[] {
				tariffResponse.getResponseBy(), tariffResponse.isDeploymentNeed(), changesLevel, tariffResponse.getTableChanges(), tariffResponse.getFunctionChanges(), tariffResponse.getViewChanges(), tariffResponse.getCodeChanges(), 
				tariffResponse.getInterimCount(), tariffResponse.isSkypeOrCallDiscussionAvailable(), tariffResponse.isOtherModuleChangesAvailable(), modules, tariffResponse.isMoreThanOneCurrencyCalculation(), currencies, tariffResponse.getRemarks(), status, tariffResponse.getTariffTicketNo()
		});
	}

	@Override
	public void submitResponse(TariffResponseBean tariffResponse) {
		String tariffTicketNo = tariffResponse.getTariffTicketNo();
		
		jdbcTemplate.update(TariffTicketQueryUtil.AMEND_RESPONSE, new Object[] { tariffTicketNo });
		jdbcTemplate.update(TariffTicketQueryUtil.AMEND_REQUEST, new Object[] { tariffTicketNo });
	}

	@Override
	public boolean isResponseSaved(String ticketNo) {
		boolean isResponseSaved = jdbcTemplate.queryForObject(TariffTicketQueryUtil.IS_RESPONSE_SAVED, new Object[] { ticketNo }, Boolean.class);
		return isResponseSaved;
	}

	@Override
	public void saveUploadFiles(List<String> fileNames, String folderPath, String tariffTicketNo, String uploadType) {
		
		for(String fileName : fileNames) {
			jdbcTemplate.update(TariffTicketQueryUtil.SAVE_FILE, new Object[] {
					folderPath, fileName, tariffTicketNo, uploadType.equals("REQUEST") ? "USER" : "SUPPORT"
			});
		}
		
	}

	@Override
	public void saveDiscussion(TariffTicketDiscussionBean discussionBean) {
		jdbcTemplate.update(TariffTicketQueryUtil.SAVE_DISCUSSION, new Object[] { 
				discussionBean.getTariffTicketNo(), discussionBean.getFrom(), discussionBean.getTo(), discussionBean.getDiscussionDate(), discussionBean.getContent(), discussionBean.getDiscussedIn()
		});
	}

	@Override
	public String getUserMailId(String userId) {
		return jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.email_id, new Object[] { userId }, String.class);
	}
	
	private RowMapper<TariffRequestBean> tariffRequestRowMapper(boolean dateWithTime) {
	    return (rs, rowNum) -> {
	        TariffRequestBean bean = new TariffRequestBean();
	        bean.setTariffTicketNo(rs.getString("tariff_ticket_id"));
	        bean.setRequestBy(rs.getString("created_by"));
	        
	        String effectiveDate = rs.getString("effective_date");
	        if(effectiveDate == null || effectiveDate.isEmpty()) {
	        	bean.setEffectiveDate("");
			} else {
				DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
				DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");

				LocalDate date = LocalDate.parse(effectiveDate, inputFormat);
				bean.setEffectiveDate(date.format(outputFormat));
			}
	        
	        bean.setRequestType(rs.getString("request_type"));
	        
	        String portsStr = rs.getString("ports");
			if (portsStr != null && !portsStr.isEmpty()) {
				bean.setPorts(Arrays.asList(portsStr.split(",")));
			} else {
				bean.setPorts(Collections.emptyList());
			}
			
	        bean.setSubject(rs.getString("request_subject"));
	        bean.setDescription(rs.getString("request_description"));
	        bean.setStatus(rs.getString("status"));
	        bean.setApprovedBy(rs.getString("approved_by"));
	        bean.setTariffType(rs.getString("tariff_type"));
	        bean.setApproverRemarks(rs.getString("approver_remarks"));
	        
	        if(rs.getString("currency") == null) {
	        	bean.setCurrency("NA");
	        } else {
		        bean.setCurrency(rs.getString("currency"));
	        }
	        
	        String requestDate = rs.getString("created_date");
	        String approvedDate = rs.getString("approved_date");
	        String amendedDate = rs.getString("amendment_date");

	        if (dateWithTime) {
	            bean.setRequestDate(requestDate);
	            bean.setApprovedDate(approvedDate);
	            bean.setAmendedDate(amendedDate);
	        } else {
	            // Converting '2024-01-20 20:20:00' -> '20/01/2024'
	            DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	            DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	            if (requestDate != null && !requestDate.isEmpty()) {
	                LocalDateTime dateTime = LocalDateTime.parse(requestDate.substring(0, requestDate.indexOf('.')), inputFormat);
	                bean.setRequestDate(dateTime.format(outputFormat));
	            } else {
	                bean.setRequestDate("");
	            }

	            if (approvedDate != null && !approvedDate.isEmpty()) {
	                LocalDateTime dateTime = LocalDateTime.parse(approvedDate.substring(0, approvedDate.indexOf('.')), inputFormat);
	                bean.setApprovedDate(dateTime.format(outputFormat));
	            } else {
	                bean.setApprovedDate("");
	            }

	            if (amendedDate != null && !amendedDate.isEmpty()) {
	                LocalDateTime dateTime = LocalDateTime.parse(amendedDate.substring(0, amendedDate.indexOf('.')), inputFormat);
	                bean.setAmendedDate(dateTime.format(outputFormat));
	            } else {
	                bean.setAmendedDate("");
	            }
	        }

	        return bean;
	    };
	}
	
	private RowMapper<TariffResponseBean> tariffResponseRowMapper(boolean dateWithTime) {
		return (rs, rowNum) -> {
			TariffResponseBean bean = new TariffResponseBean();

			bean.setTariffTicketNo(rs.getString("tariff_ticket_id"));
			bean.setResponseBy(rs.getInt("response_by"));

			String amendmentDate = rs.getString("amendment_date");
			if (dateWithTime) {
	            bean.setAmendmentDate(amendmentDate);
	        } else {
	            // Converting '2024-01-20 20:20:00' -> '20/01/2024'
	            DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	            DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	            if (amendmentDate != null && !amendmentDate.isEmpty()) {
	                LocalDateTime dateTime = LocalDateTime.parse(amendmentDate.substring(0, amendmentDate.indexOf('.')), inputFormat);
	                bean.setAmendmentDate(dateTime.format(outputFormat));
	            } else {
	                bean.setAmendmentDate("");
	            }
	        }

			bean.setDeploymentNeed(rs.getBoolean("deployment_need"));

			String changesLevelStr = rs.getString("changes_level");
			if (changesLevelStr != null && !changesLevelStr.isEmpty()) {
				bean.setChangesLevel(Arrays.asList(changesLevelStr.split(",")));
			} else {
				bean.setChangesLevel(Collections.emptyList());
			}

			bean.setFunctionChanges(rs.getString("function_changes"));
			bean.setTableChanges(rs.getString("table_changes"));
			bean.setViewChanges(rs.getString("view_changes"));
			bean.setCodeChanges(rs.getString("code_changes"));
			bean.setInterimCount(rs.getInt("interim_count"));
			bean.setSkypeOrCallDiscussionAvailable(rs.getBoolean("skype_call_discussion_available"));
			bean.setMoreThanOneCurrencyCalculation(rs.getBoolean("more_than_one_currency_calculation"));
			bean.setOtherModuleChangesAvailable(rs.getBoolean("other_module_changes_avail"));
			
			String modulesStr = rs.getString("module_changes");
			if (modulesStr != null && !modulesStr.isEmpty()) {
				bean.setModules(Arrays.asList(modulesStr.split(",")));
			} else {
				bean.setModules(Collections.emptyList());
			}

			String currenciesStr = rs.getString("currencies");
			if (currenciesStr != null && !currenciesStr.isEmpty()) {
				bean.setCurrencies(Arrays.asList(currenciesStr.split(",")));
			} else {
				bean.setCurrencies(Collections.emptyList());
			}

			bean.setRemarks(rs.getString("comment"));
			bean.setStatus(rs.getString("status"));

			return bean;
		};
	}
	
	private RowMapper<TariffTicketFileBean> tariffFilesRowMapper() {
		return (rs, rowNum) -> {
			TariffTicketFileBean bean = new TariffTicketFileBean();

			bean.setTariffTicketNo(rs.getString("tariff_ticket_id"));
			bean.setFilePath(rs.getString("filepath"));
			bean.setFileName(rs.getString("filename"));
			bean.setUploadBy(rs.getString("upload_by"));

			return bean;
		};
	}
	
	private RowMapper<TariffTicketDiscussionBean> tariffDiscussionRowMapper() {
		return (rs, rowNum) -> {
			TariffTicketDiscussionBean bean = new TariffTicketDiscussionBean();

			bean.setTariffTicketNo(rs.getString("tariff_ticket_id"));
			bean.setFrom(rs.getString("from_id"));
			bean.setTo(rs.getString("to_id"));
			bean.setDiscussedIn(rs.getString("discussed_in"));

			DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			
			String discussionDate = rs.getString("discussion_date");
			
			if (discussionDate != null && !discussionDate.isEmpty()) {
				LocalDate dateTime = LocalDate.parse(discussionDate, inputFormat);
				bean.setDiscussionDate(dateTime.format(outputFormat));
			} else {
				bean.setDiscussionDate("");
			}

			bean.setContent(rs.getString("content"));
			return bean;
		};
	}
	
	
	@Override
	public String getTariffType(String key) {
		Map<String, String> tariffTypesMap = new HashMap<>();
        tariffTypesMap.put("AGENCY", "AGENCY TARIFF");
        tariffTypesMap.put("AQABA", "AQABA COST");
        tariffTypesMap.put("CUSTOMER", "CUSTOMER TARIFF");
        tariffTypesMap.put("DARDANELLES", "DARDANELLES");
        tariffTypesMap.put("FREIGHT", "FREIGHT TAX");
        tariffTypesMap.put("IPASTEVEDORE", "IPA STEVEDORING COST");
        tariffTypesMap.put("ITT", "ITT CHARGES");
        tariffTypesMap.put("LASHINGUNLASHING", "LASHING/UNLASHING");
        tariffTypesMap.put("PORT", "PORT TARIFF");
        tariffTypesMap.put("PORTCHANGE", "PORT CHANGE CHARGE");
        tariffTypesMap.put("STATEAGENT", "STATE AGENT EMPTY MONITORING");
        tariffTypesMap.put("SUEZCANAL", "SUEZ CANAL TRANSIT CHARGE");
        tariffTypesMap.put("TALLY", "TALLY");
        tariffTypesMap.put("TERMINALSTEVEDORE", "TERMINAL STEVEDORE");
        tariffTypesMap.put("THC", "THC TARIFF");
        tariffTypesMap.put("TSTHC", "T/S THC TARIFF");
        tariffTypesMap.put("TS COST PRIVATE VENDOR", "T/S COST FOR PRIVATE VENDOR");
        
        return tariffTypesMap.get(key);
	}
	
	
	private void deleteDeletedFiles(String tariffTicketNo, String uploadBy, List<TariffTicketFileBean> currentFiles) {
		List<TariffTicketFileBean> savedFiles = jdbcTemplate.query(TariffTicketQueryUtil.GET_TARIFF_FILES, new Object[] { tariffTicketNo, uploadBy }, new BeanPropertyRowMapper<TariffTicketFileBean>(TariffTicketFileBean.class));
		for(TariffTicketFileBean savedFile : savedFiles) {
			boolean hasFile = currentFiles.stream().anyMatch(file -> file.getFileName().equals(savedFile.getFileName()));
			if(!hasFile) {
				jdbcTemplate.update(TariffTicketQueryUtil.DELETE_FILE, new Object[] { tariffTicketNo, savedFile.getFileName(), uploadBy });
			}
		}
	}

	@Override
	public void deleteTariffRequest(String tariffTicketNo) {
		jdbcTemplate.queryForObject(TariffTicketQueryUtil.DELETE_TARIFF_TICKET, new Object[] { tariffTicketNo }, String.class);
	}

	
}
