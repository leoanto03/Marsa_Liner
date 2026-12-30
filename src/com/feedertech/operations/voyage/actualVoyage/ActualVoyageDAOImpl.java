package com.feedertech.operations.voyage.actualVoyage;

import java.sql.Types;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;

@Transactional
@Repository
public class ActualVoyageDAOImpl implements ActualVoyageDAO {
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<ActualVoyageHdrBean> getActualVoyageList(String voyageId) throws Exception {
		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();
		try {
			//String sql = ActualVoyageQueryUtil.GET_ACTUAL_VOYAGE_LIST;
			String sql = ActualVoyageQueryUtil.GET_ACTUAL_VOYAGE_LIST_OPTMZ;
			if (voyageId != null && !voyageId.isEmpty()) {
				sql += "and voyageId ='" + voyageId + "' order by created_date desc";
			} else {
				sql += " order by created_date desc";
			}
			actualVoyageList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));
			//System.out.println("actualVoyageList Sql :" +sql);

			/*
			 * for (ActualVoyageHdrBean voyageBean : actualVoyageList) { if
			 * (voyageBean.getVoyageId() != null) { List<Map<String, Object>>
			 * rows = jdbcTemplate.queryForList(ActualVoyageQueryUtil.
			 * GET_ACTUAL_START_END_DATE, voyageBean.getVoyageId(),
			 * voyageBean.getVoyageId()); for (Map<String, Object> row : rows) {
			 * if (row.get("actualStartDate") != null) {
			 * voyageBean.setActualStartDate(row.get("actualStartDate").toString
			 * ()); } if (row.get("actualEndDate") != null) {
			 * voyageBean.setActualEndDate(row.get("actualEndDate").toString());
			 * } } } }
			 */
		} catch (Exception e) {
			e.printStackTrace();
		}
		return actualVoyageList;
	}
	
//	@Override
//	public List<ActualVoyageHdrBean> getActualVoyageList(ActualVoyageHdrBean objActualVoyageHdrBean) throws Exception {
//	    List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();
//	    try {
//	        String sql =
//	            "with ori as ( "
//	            + " select v.voyage_id as voyageId, s.sector_name AS sectorName, ve.vessel_code as vesselCode, "
//	            + "        ve.vessel_name as vesselName, (select avt.status from actual_voyage_time avt where avt.voyage_no = v.voyage_id) as status, v.created_date "
//	            + " from voyage v, sector_master s, vessel_master ve "
//	            + " where v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code "
//	            + "   and v.voyage_id in (select voyage_no from vessel_departure_hdr) "
//	            + "   and v.created_date is not null "
//	            + "), "
//	            + "exceptionVoyage as ( "
//	            + " select v.voyage_id as voyageId, s.sector_name AS sectorName, ve.vessel_code as vesselCode, "
//	            + "        ve.vessel_name as vesselName, (select avt.status from actual_voyage_time avt where avt.voyage_no = v.voyage_id) as status, v.created_date "
//	            + " from voyage v, sector_master s, vessel_master ve "
//	            + " where v.third_party = 'S' "
//	            + "   and v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code "
//	            + "   and v.voyage_id not in (select voyageid from ori) "
//	            + "), "
//	            + "completedDate as (select voyage_no, completion_date as completiondate from ACTUAL_VOYAGE_TIME), "
//	            + "f as (select * from ori union select * from exceptionVoyage), "
//	            + "arrStart as ( "
//	            + " select VOYAGE_ID as voyage_id, "
//	            + "        min(vessel_arrived_harbour) as rawStartDate, "
//	            + "        to_char(min(vessel_arrived_harbour),'dd/mm/yyyy hh24:mi') as actualStartDate "
//	            + " from vessel_arrival_hdr group by VOYAGE_ID "
//	            + "), "
//	            + "depEnd as ( "
//	            + " select VOYAGE_NO as voyage_id, "
//	            + "        max(vessel_sailed) as rawEndDate, "
//	            + "        to_char(max(vessel_sailed),'dd/mm/yyyy hh24:mi') as actualEndDate "
//	            + " from VESSEL_DEPARTURE_HDR group by VOYAGE_NO "
//	            + "), "
//	            + "schDates as ( "
//	            + " select voyage_id, "
//	            + "        min(eta) as rawSchStart, "
//	            + "        max(eta) as rawSchEnd, "
//	            + "        to_char(min(eta),'dd/mm/yyyy hh24:mi') as schStart, "
//	            + "        to_char(max(eta),'dd/mm/yyyy hh24:mi') as schEnd "
//	            + " from voyage_port group by voyage_id "
//	            + ") "
//	            + "select f.*, c.completiondate, v.third_party as thirdParty, "
//	            + "  coalesce(arrStart.actualStartDate, schDates.schStart) as actualStartDate, "
//	            + "  coalesce(depEnd.actualEndDate,     schDates.schEnd)   as actualEndDate "
//	            + "from f "
//	            + "left join completedDate c  on c.voyage_no       = f.voyageid "
//	            + "left join arrStart         on arrStart.voyage_id = f.voyageId "
//	            + "left join depEnd           on depEnd.voyage_id   = f.voyageId "
//	            + "left join schDates         on schDates.voyage_id = f.voyageId "
//	            + "where 1=1 ";
//
//	        if (objActualVoyageHdrBean.getVoyageId() != null && !objActualVoyageHdrBean.getVoyageId().isEmpty()) {
//	            sql += "and f.voyageId = '" + objActualVoyageHdrBean.getVoyageId() + "' ";
//	        }
//	        // Date filter uses raw timestamp columns for accurate comparison
//	        if (objActualVoyageHdrBean.getActualStartDate() != null && !objActualVoyageHdrBean.getActualStartDate().isEmpty()) {
//	            sql += "and coalesce(arrStart.rawStartDate, schDates.rawSchStart)::date "
//	                 + ">= to_date('" + objActualVoyageHdrBean.getActualStartDate() + "','dd/mm/yyyy') ";
//	        }
//	        if (objActualVoyageHdrBean.getActualEndDate() != null && !objActualVoyageHdrBean.getActualEndDate().isEmpty()) {
//	            sql += "and coalesce(depEnd.rawEndDate, schDates.rawSchEnd)::date "
//	                 + "<= to_date('" + objActualVoyageHdrBean.getActualEndDate() + "','dd/mm/yyyy') ";
//	        }
//	        
//	     // --- NEW STATUS FILTER LOGIC ---
//	        if (objActualVoyageHdrBean.getStatus() != null && !objActualVoyageHdrBean.getStatus().trim().isEmpty()) {
//	            String status = objActualVoyageHdrBean.getStatus().trim();
//	            if ("Close".equalsIgnoreCase(status)) {
//	                sql += "and f.status = 'Close' ";
//	            } else if ("Completed".equalsIgnoreCase(status)) {
//	                sql += "and (f.status is null or f.status != 'Close') "
//	                     + "and (c.completiondate is not null or coalesce(depEnd.rawEndDate, schDates.rawSchEnd) < now()) ";
//	            } else if ("Scheduled".equalsIgnoreCase(status)) {
//	                sql += "and (f.status is null or f.status != 'Close') "
//	                     + "and c.completiondate is null "
//	                     + "and (coalesce(depEnd.rawEndDate, schDates.rawSchEnd) is null or coalesce(depEnd.rawEndDate, schDates.rawSchEnd) >= now()) "
//	                     + "and coalesce(arrStart.rawStartDate, schDates.rawSchStart) > now() ";
//	            } else if ("Ongoing".equalsIgnoreCase(status)) {
//	                sql += "and (f.status is null or f.status != 'Close') "
//	                     + "and c.completiondate is null "
//	                     + "and (coalesce(depEnd.rawEndDate, schDates.rawSchEnd) is null or coalesce(depEnd.rawEndDate, schDates.rawSchEnd) >= now()) "
//	                     + "and (coalesce(arrStart.rawStartDate, schDates.rawSchStart) is null or coalesce(arrStart.rawStartDate, schDates.rawSchStart) <= now()) ";
//	            }
//	        }
//
//	        sql += "order by f.created_date desc";
//
//	        actualVoyageList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	    return actualVoyageList;
//	}
	
	
	
	@Override
	public List<ActualVoyageHdrBean> getActualVoyageList(ActualVoyageHdrBean objActualVoyageHdrBean) throws Exception {
	    List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();
	    try {
	        String sql =
	            "with ori as ( "
	            + "  select v.voyage_id as voyageId, s.sector_name AS sectorName, ve.vessel_code as vesselCode, "
	            + "         ve.vessel_name vesselName, (select avt.status from actual_voyage_time avt where avt.voyage_no = v.voyage_id) as status, v.created_date "
	            + "  from voyage v, sector_master s, vessel_master ve "
	            + "  where v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code "
	            + "    and v.voyage_id in (select voyage_no from vessel_departure_hdr) "
	            + "    and v.created_date is not null "
	            + "), "
	            + "exceptionVoyage as ( "
	            + "  select v.voyage_id as voyageId, s.sector_name AS sectorName, ve.vessel_code as vesselCode, "
	            + "         ve.vessel_name vesselName, (select avt.status from actual_voyage_time avt where avt.voyage_no = v.voyage_id) as status, v.created_date "
	            + "  from voyage v, sector_master s, vessel_master ve "
	            + "  where v.third_party = 'S' "
	            + "    and v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code "
	            + "    and v.voyage_id not in (select voyageid from ori) "
	            + "), "
	            + "completedDate as ( "
	            + "  select voyage_no, completion_date as completiondate from ACTUAL_VOYAGE_TIME "
	            + "), "
	            + "f as ( "
	            + "  select * from ori union select * from exceptionVoyage "
	            + ") "
	            + "select f.*, c.completiondate, v.third_party as thirdParty, "
	            + "  to_char(v.sch_start_date, 'dd/mm/yyyy hh24:mi') as actualStartDate, "
	            + "  to_char(v.sch_end_date,   'dd/mm/yyyy hh24:mi') as actualEndDate "
	            + "from f "
	            + "inner join voyage v        on v.voyage_id = f.voyageId "
	            + "left  join completedDate c on c.voyage_no = f.voyageid "
	            + "where 1=1 ";

	        // 1. Voyage ID Filter
	        if (objActualVoyageHdrBean.getVoyageId() != null && !objActualVoyageHdrBean.getVoyageId().trim().isEmpty()) {
	            sql += "and f.voyageId = '" + objActualVoyageHdrBean.getVoyageId().trim() + "' ";
	        }

	        // 2. Start Date Filter (evaluated against v.sch_start_date)
	        if (objActualVoyageHdrBean.getActualStartDate() != null && !objActualVoyageHdrBean.getActualStartDate().trim().isEmpty()) {
	            sql += "and v.sch_start_date::date >= to_date('" + objActualVoyageHdrBean.getActualStartDate().trim() + "', 'dd/mm/yyyy') ";
	        }

	        // 3. End Date Filter (evaluated against v.sch_end_date)
	        if (objActualVoyageHdrBean.getActualEndDate() != null && !objActualVoyageHdrBean.getActualEndDate().trim().isEmpty()) {
	            sql += "and v.sch_end_date::date <= to_date('" + objActualVoyageHdrBean.getActualEndDate().trim() + "', 'dd/mm/yyyy') ";
	        }

	        // 4. Status Filter Logic (evaluated against v.sch_start_date & v.sch_end_date)
	        if (objActualVoyageHdrBean.getStatus() != null && !objActualVoyageHdrBean.getStatus().trim().isEmpty()) {
	            String status = objActualVoyageHdrBean.getStatus().trim();
	            if ("Close".equalsIgnoreCase(status)) {
	                sql += "and f.status = 'Close' ";
	            } else if ("Completed".equalsIgnoreCase(status)) {
	                sql += "and (f.status is null or f.status != 'Close') "
	                     + "and (c.completiondate is not null or v.sch_end_date < now()) ";
	            } else if ("Scheduled".equalsIgnoreCase(status)) {
	                sql += "and (f.status is null or f.status != 'Close') "
	                     + "and c.completiondate is null "
	                     + "and (v.sch_end_date is null or v.sch_end_date >= now()) "
	                     + "and v.sch_start_date > now() ";
	            } else if ("Ongoing".equalsIgnoreCase(status)) {
	                sql += "and (f.status is null or f.status != 'Close') "
	                     + "and c.completiondate is null "
	                     + "and (v.sch_end_date is null or v.sch_end_date >= now()) "
	                     + "and (v.sch_start_date is null or v.sch_start_date <= now()) ";
	            }
	        }

	        sql += "order by f.created_date desc";

	        actualVoyageList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return actualVoyageList;
	}
	
	
	@Override
	public List<ActualVoyageHdrBean> getVoyageList() throws Exception {
		List<ActualVoyageHdrBean> voyageList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ActualVoyageQueryUtil.GET_VOYAGE_LIST);
			for (Map<String, Object> row : rows) {
				ActualVoyageHdrBean voyageBean = new ActualVoyageHdrBean();
				if (row.get("voyage_id") != null) {
					voyageBean.setId(row.get("voyage_id").toString());
					voyageBean.setText(row.get("voyage_id").toString());
				}
				voyageList.add(voyageBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageList;
	}

	@Override
	public List<ActualVoyageHdrBean> getActualVoyageHdrList(String voyageId) throws Exception {
		List<ActualVoyageHdrBean> actualvoyageHdrList = new ArrayList<>();
		try {
			actualvoyageHdrList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_HDR_LIST, new Object[] { voyageId }, new BeanPropertyRowMapper<>(
					ActualVoyageHdrBean.class));
			if( actualvoyageHdrList==null || actualvoyageHdrList.size()==0){
				actualvoyageHdrList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_HDR_LIST_1, new Object[] { voyageId }, new BeanPropertyRowMapper<>(
						ActualVoyageHdrBean.class));	
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return actualvoyageHdrList;
	}

	@Override
	public List<ActualVoyageDtlBean> getActualVoyageDtlList(String voyageId) throws Exception {
		List<ActualVoyageDtlBean> actualvoyagePortList = new ArrayList<>();
		List<ActualVoyageDtlBean> actualvoyageDtlList = new ArrayList<>();
		List<ActualVoyageDtlBean> resActualvoyageDtlList = new ArrayList<>();
		try {
			if (!voyageId.isEmpty() && voyageId != null) {
				actualvoyagePortList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_DTL_PORT, new Object[] { voyageId }, new BeanPropertyRowMapper<>(
						ActualVoyageDtlBean.class));
				if(actualvoyagePortList==null || actualvoyagePortList.size()==0){
					actualvoyagePortList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_DTL_PORT_1, new Object[] { voyageId }, new BeanPropertyRowMapper<>(
							ActualVoyageDtlBean.class));	
				}
				for (ActualVoyageDtlBean portBean : actualvoyagePortList) {
					Object[] params = new Object[] { voyageId, portBean.getPortSequence().toString() };
					actualvoyageDtlList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_DTL_LIST, params, new BeanPropertyRowMapper<>(
							ActualVoyageDtlBean.class));
					if(actualvoyageDtlList==null || actualvoyageDtlList.size()==0 ){
						actualvoyageDtlList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_DTL_LIST_1, params, new BeanPropertyRowMapper<>(
								ActualVoyageDtlBean.class));	
					}
					
					for (ActualVoyageDtlBean voyageDtlBean : actualvoyageDtlList) {
						if (voyageDtlBean.getFromPort().equals(portBean.getFromPort())) {
							voyageDtlBean.setEtd(portBean.getEtd());
							voyageDtlBean.setDistance(portBean.getDistance());
							resActualvoyageDtlList.add(voyageDtlBean);
						}

					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resActualvoyageDtlList;
	}

	@Override
	public ActualVoyageHdrBean getCompletionDate(String voyageId) {
		ActualVoyageHdrBean completionDateBean = new ActualVoyageHdrBean();
		try {
			List<Map<String, Object>> completionDateRows = jdbcTemplate.queryForList(ActualVoyageQueryUtil.GET_COMPLETION_DATE, voyageId);
			for (Map<String, Object> row : completionDateRows) {
				if (row.get("completion_date") != null) {
					completionDateBean.setCompletionDate(row.get("completion_date").toString());
				}
				if (row.get("status") != null) {
					completionDateBean.setCompletionStatus(row.get("status").toString());
				}
				if(row.get("delay_reason") != null) {
					completionDateBean.setVoyageClosingDelayReason(row.get("delay_reason").toString());
				}
			}
			if (completionDateRows.size() <= 0) {
				Map<String, Object> map = jdbcTemplate.queryForMap(ActualVoyageQueryUtil.GET_SCH_END_DATE, voyageId,voyageId,voyageId);
				if (map.get("sch_end_date") != null) {
					completionDateBean.setCompletionDate(map.get("sch_end_date").toString());
					completionDateBean.setCompletionStatus("Open");
				}
			}
		} catch (Exception e) {

		}
		return completionDateBean;
	}

	@Override
	public ActualVoyageResultBean checkTdrClose(ActualVoyageHdrBean actualVoyageHdrBean){
		ActualVoyageResultBean rsBean = new ActualVoyageResultBean();
		try{
			rsBean.setSuccess(false);
			int count = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.CHECK_TDR_COUNT, new Object[] { actualVoyageHdrBean.getVoyageId(),actualVoyageHdrBean.getVoyageId(),actualVoyageHdrBean.getVoyageId(),actualVoyageHdrBean.getVoyageId() }, Integer.class);
			if(count>0){
				rsBean.setSuccess(false);	
			}else{
				rsBean.setSuccess(true);
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsBean;
	}

	
	@Override
	public boolean closeVoyage(ActualVoyageHdrBean actualVoyageHdrBean) throws Exception {
		boolean status = false;
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if (!actualVoyageHdrBean.getVoyageId().isEmpty() && !actualVoyageHdrBean.getCompletionDate().isEmpty()) {
				Object[] params = new Object[] { actualVoyageHdrBean.getVoyageId(), actualVoyageHdrBean.getCompletionDate(), "Close", userDetails.getUserId(), "AV",actualVoyageHdrBean.getBunkerOffHireFromFo(),actualVoyageHdrBean.getBunkerOffHireFromFoRate()
						,actualVoyageHdrBean.getBunkerOffHireFromDo(),actualVoyageHdrBean.getBunkerOffHireFromDoRate(),actualVoyageHdrBean.getBunkerOffHireFromLsmgo(),actualVoyageHdrBean.getBunkerOffHireFromLsmgoRate(),actualVoyageHdrBean.getBunkerOffHireFromVlsfo(),
						actualVoyageHdrBean.getBunkerOffHireFromVlsfoRate(), actualVoyageHdrBean.getVoyageClosingDelayReason()};
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, Types.VARCHAR};
				jdbcTemplate.update(ActualVoyageQueryUtil.INSERT_ACTUAL_VOYAGE_TIME,params,types);
			
					
				status = true;
				
				// Send close voyage mail
				sendCloseVoyageMailNotify(
				    actualVoyageHdrBean.getVoyageId(), 
				    actualVoyageHdrBean.getVesselName()
				);
				

				UserLog userLog = userlogDao.userLogForInsert(actualVoyageHdrBean, actualVoyageHdrBean.getVoyageId(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(actualVoyageHdrBean, userLog, null);

				int CheckvoyCount = 0;
				int CheckPinCount = 0;
				String emailId = "";
				List<Map<String, Object>> voyCount = jdbcTemplate.queryForList(ActualVoyageQueryUtil.CheckVoyageCount, new Object[] { actualVoyageHdrBean.getVoyageId() });
				for (Map row : voyCount) {
					CheckvoyCount = Integer.parseInt(String.valueOf(row.get("cnt")));
				}

				if (CheckvoyCount > 0) {
					List<Map<String, Object>> pinCount = jdbcTemplate.queryForList(ActualVoyageQueryUtil.CheckPinCount, new Object[] { actualVoyageHdrBean.getVoyageId() });
					for (Map row1 : pinCount) {
						CheckPinCount = Integer.parseInt(String.valueOf(row1.get("cnt")));
					}

				}

				if (CheckPinCount > 0) {

					List<Map<String, Object>> email_id = jdbcTemplate.queryForList(ActualVoyageQueryUtil.getEmail, new Object[] { actualVoyageHdrBean.getVoyageId() });
					for (Map row2 : email_id) {
						emailId = String.valueOf(row2.get("email_id"));
					}

					mailNotify(actualVoyageHdrBean.getVoyageId(), emailId, "Actual Voyage");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	public static void mailNotify1(String voyage, String voyageId, String header, String emailId, String screen) {
		try {
			/*
			 * Properties props = System.getProperties(); Session session =
			 * Session.getInstance(props); Message msg = new
			 * MimeMessage(session); msg.setFrom(new
			 * InternetAddress(emailId.ge);
			 */
			final Email email = new Email();
			String[] tempToEmailId = new String[] { emailId };
			StringBuffer sb = new StringBuffer();
			String path = "";
			String toCCMailIds = "appsupport@marsaocean.com";
			String[] ccEmailAddress = toCCMailIds.split(",");
			sb.append("<html><body>");
			sb.append("<div>Dear  Team,</div><br>");
			sb.append("<div style=\"width:100%;color:black;\">" + voyage);
			sb.append("<div></div><br>");
			sb.append("<div style=\"width:100%;color:black;\">" + voyageId + " in " + screen + "</div></body></html>");
			email.setBodyHtml(sb.toString());
			email.setFromEmailAddress("appsupport@marsaocean.com");
			email.setToEmailAddress(tempToEmailId);
			email.setCcEmailAddress(ccEmailAddress);
			email.setSubject(screen + " " + " Updated" + " " + header);
			try {

				new Thread(new Runnable() {
					@Override
					public void run() {

						try {
							MailUtility.sendMail(email, "");
						} catch (Exception e) {

							e.printStackTrace();
						}

					}
				}).start();

			} catch (Exception e) {
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void mailNotify(String voyageId, String emailId, String screen) {
		try {

			final Email email = new Email();
			String[] tempToEmailId = new String[] { "appsupport@marsaocean.com" };
			StringBuffer sb = new StringBuffer();
			String path = "";
			String toCCMailIds = "marsafeeders@gmail.com," + emailId;
			String[] ccEmailAddress = toCCMailIds.split(",");
			sb.append("<html><body>");
			sb.append("<div>Dear Commercial Team,</div><br>");
			sb.append("<div style=\"width:100%;color:red;\">" + voyageId + " voyage closed through " + screen + " . Still Bunker PIN not generated " + "</div></body></html>");
			email.setBodyHtml(sb.toString());
			email.setFromEmailAddress("appsupport@marsaocean.com");
			email.setToEmailAddress(tempToEmailId);
			email.setCcEmailAddress(ccEmailAddress);
			email.setSubject(voyageId + "  Voyage Closed . Still Bunker PIN not generated ");
			try {

				new Thread(new Runnable() {
					@Override
					public void run() {

						try {
							//MailUtility.sendMail(email, "");
						} catch (Exception e) {

							e.printStackTrace();
						}

					}
				}).start();

			} catch (Exception e) {
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void sendCloseVoyageMailNotify(String voyageId, String vesselName) {
	    try {
	        // Fix vesselName if null
	        if (vesselName == null || vesselName.isEmpty()) {
	            try {
	                vesselName = jdbcTemplate.queryForObject(
	                    "select ve.vessel_name from voyage v "
	                    + "join vessel_master ve on ve.vessel_code = v.vessel_id "
	                    + "where v.voyage_id = ?",
	                    new Object[]{voyageId}, String.class);
	            } catch (Exception e) {
	                vesselName = voyageId;
	            }
	        }

	        // ✅ Query actual_voyage_time table for the closing details
	        Map<String, Object> voyageTimeData = null;
	        try {
	            voyageTimeData = jdbcTemplate.queryForMap(
	                "select voyage_no, completion_date, status, "
	                + "coalesce(from_fo, 0)       as from_fo, "
	                + "coalesce(from_fo_rate, 0)  as from_fo_rate, "
	                + "coalesce(from_do, 0)       as from_do, "
	                + "coalesce(from_to_rate, 0)  as from_to_rate, "
	                + "coalesce(from_lsmgo, 0)    as from_lsmgo, "
	                + "coalesce(from_lsmgo_rate, 0) as from_lsmgo_rate, "
	                + "coalesce(from_vlsfo, 0)    as from_vlsfo, "
	                + "coalesce(from_vlsfo_rate, 0) as from_vlsfo_rate, "
	                + "coalesce(delay_reason, '-') as delay_reason "
	                + "from actual_voyage_time where voyage_no = ?",
	                new Object[]{voyageId});
	        } catch (Exception e) {
	        	e.printStackTrace();
	        }

	        // Build HTML email body
	        StringBuffer sb = new StringBuffer();
	        sb.append("<html><body style='font-family:Verdana,sans-serif;font-size:13px;color:#222;'>");
	        sb.append("<div>Dear All,</div><br>");
	        sb.append("<div>Voyage <b>").append(voyageId)
	          .append("</b> for vessel <b>").append(vesselName)
	          .append("</b> has been <b style='color:green;'>Closed</b>.</div><br>");

	        if (voyageTimeData != null && !voyageTimeData.isEmpty()) {

	            sb.append("<div style='color:blue;font-weight:bold;margin-bottom:8px;'>"
	                    + "Voyage Closing Details:"
	                    + "</div>");

	            sb.append("<table border='1' cellpadding='6' cellspacing='0' "
	                    + "style='border-collapse:collapse;width:100%;font-family:Verdana;"
	                    + "font-size:12px;border:1px solid #000;'>");

	            // ✅ HEADER ROW — horizontal
	            sb.append("<tr style='background-color:#2e7d32;color:#fff;'>")
	              .append("<th style='padding:8px 12px;border:1px solid #000;text-align:center;'>Voyage No</th>")
	              .append("<th style='padding:8px 12px;border:1px solid #000;text-align:center;'>Completion Date</th>")
	              .append("<th style='padding:8px 12px;border:1px solid #000;text-align:center;'>Status</th>")
	              .append("<th style='padding:8px 12px;border:1px solid #000;text-align:center;'>FO Qty</th>")
	              .append("<th style='padding:8px 12px;border:1px solid #000;text-align:center;'>FO Rate</th>")
	              .append("<th style='padding:8px 12px;border:1px solid #000;text-align:center;'>GO (DO) Qty</th>")
	              .append("<th style='padding:8px 12px;border:1px solid #000;text-align:center;'>GO (DO) Rate</th>")
	              .append("<th style='padding:8px 12px;border:1px solid #000;text-align:center;'>LSMGO Qty</th>")
	              .append("<th style='padding:8px 12px;border:1px solid #000;text-align:center;'>LSMGO Rate</th>")
	              .append("<th style='padding:8px 12px;border:1px solid #000;text-align:center;'>VLSFO Qty</th>")
	              .append("<th style='padding:8px 12px;border:1px solid #000;text-align:center;'>VLSFO Rate</th>")
	              .append("<th style='padding:8px 12px;border:1px solid #000;text-align:center;'>Delay Reason</th>")
	              .append("</tr>");

	            // ✅ DATA ROW — one single row with all values
	            sb.append("<tr style='background-color:#ffffff;text-align:center;'>")
	              .append("<td style='padding:7px 12px;border:1px solid #ccc;'>").append(voyageTimeData.get("voyage_no")).append("</td>")
	              .append("<td style='padding:7px 12px;border:1px solid #ccc;'>").append(voyageTimeData.get("completion_date")).append("</td>")
	              .append("<td style='padding:7px 12px;border:1px solid #ccc;'>").append(voyageTimeData.get("status")).append("</td>")
	              .append("<td style='padding:7px 12px;border:1px solid #ccc;'>").append(voyageTimeData.get("from_fo")).append("</td>")
	              .append("<td style='padding:7px 12px;border:1px solid #ccc;'>").append(voyageTimeData.get("from_fo_rate")).append("</td>")
	              .append("<td style='padding:7px 12px;border:1px solid #ccc;'>").append(voyageTimeData.get("from_do")).append("</td>")
	              .append("<td style='padding:7px 12px;border:1px solid #ccc;'>").append(voyageTimeData.get("from_to_rate")).append("</td>")
	              .append("<td style='padding:7px 12px;border:1px solid #ccc;'>").append(voyageTimeData.get("from_lsmgo")).append("</td>")
	              .append("<td style='padding:7px 12px;border:1px solid #ccc;'>").append(voyageTimeData.get("from_lsmgo_rate")).append("</td>")
	              .append("<td style='padding:7px 12px;border:1px solid #ccc;'>").append(voyageTimeData.get("from_vlsfo")).append("</td>")
	              .append("<td style='padding:7px 12px;border:1px solid #ccc;'>").append(voyageTimeData.get("from_vlsfo_rate")).append("</td>")
	              .append("<td style='padding:7px 12px;border:1px solid #ccc;'>").append(voyageTimeData.get("delay_reason")).append("</td>")
	              .append("</tr>");

	            sb.append("</table><br>");

	        } else {
	            sb.append("<div style='color:red;'>"
	                    + "Could not fetch voyage closing details from actual_voyage_time."
	                    + "</div><br>");
	        }
	        
	        sb.append("<br><div style='color:#555;'>This is an auto-generated notification.</div>");
	        sb.append("</body></html>");

	        // Build Email object
	        Email email = new Email();
	        String[] tempToEmailId = new String[]{"Kausalya@marsagrp.com"};
	        String[] ccEmailAddress = new String[]{
	            
	            "gowtham@paragondynamics.in"
	        };
	        email.setBodyHtml(sb.toString());
	        email.setFromEmailAddress("appinfo@marsaocean.com");
	        email.setToEmailAddress(tempToEmailId);
	        email.setCcEmailAddress(ccEmailAddress);
	        email.setSubject("Close Voyage [VSL- " + vesselName + " | Voyage- " + voyageId + "]");

	        // =====================================================================
	        // CONSOLE LOG — all prints OUTSIDE thread so they appear immediately
	        // =====================================================================
//	        System.out.println("");
//	        System.out.println("sendCloseVoyageMailNotify Close Voyage [VSL- " + vesselName + " and Voyage- " + voyageId + "]");
//	        System.out.println("=== CLOSE VOYAGE MAIL ===");
//	        System.out.println("Subject : Close Voyage [VSL- " + vesselName + " | Voyage- " + voyageId + "]");
//	        System.out.println("From    : appinfo@marsaocean.com");
//	        System.out.println("To      : Kausalya@marsagrp.com");
//	        System.out.println("");
//	        System.out.println("=== HTML BODY START===");
//	        System.out.println(sb.toString());
//	        System.out.println("=== HTML BODY END ===");
//	        System.out.println("");


	        // Thread ONLY for mail sending
	        final Email finalEmail = email;
	        new Thread(new Runnable() {
	            @Override
	            public void run() {
	                try {
	                   MailUtility.sendMail(finalEmail, ""); // uncomment when go live
	                    System.out.println("=== MAIL SENT ===");
	                } catch (Exception e) {
	                    System.out.println("=== MAIL FAILED: " + e.getMessage() + " ===");
	                    e.printStackTrace();
	                }
	            }
	        }).start();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	

	@Override
	public void excellexport(ActualVoyageResultBean objWholeData, String filepath) {
		// TODO Auto-generated method stub

	}

	@Override
	public String getAverageSpeed(ActualVoyageHdrBean voyageBean) {
		double avarageSpeed = 0;
		double totSpeed = 0;
		int voyageCount = 0;
		String voyageId = "";
		try {
			List<ActualVoyageHdrBean> speedList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_AVG_SPEED,
					new Object[] { voyageBean.getVoyageId()  }, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));
			for (ActualVoyageHdrBean obj : speedList) {
//					System.out.println("voyage" + obj.getVoyageId());
//					System.out.println("speed" + obj.getSpeed());
//					if (voyageId.isEmpty() || !voyageId.equalsIgnoreCase(obj.getVoyageId())) {
						voyageId = obj.getVoyageId();
						voyageCount++;
//					}
					totSpeed += obj.getSpeed();
//					System.out.println("voyage" + obj.getVoyageId());
//					System.out.println("totspeed" + totSpeed);

			}
			if (speedList.size() > 0)
				avarageSpeed = totSpeed / voyageCount;
//			System.out.println("avarageSpeed" + avarageSpeed);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return avarageSpeed + "";
	}

	@Override
	public ActualVoyageHdrBean checkVoyage(String voyageId) {
		ActualVoyageHdrBean actualVoyageHdrBean = new ActualVoyageHdrBean();
		int checkVoyageCnt = 0;
		try {
			String vesselopr = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.VOYAGE_OPERATOR, new Object[] { voyageId }, String.class);
			String vesseloperator = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.VOYAGE_OPERATOR1, new Object[] { voyageId }, String.class);
			String vesselactivity = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.VOYAGE_ACTIVITY, new Object[] { voyageId }, String.class);
			actualVoyageHdrBean.setVesselactivity(vesselactivity);
			try {
				String companycode = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.COMPANY_CODE, new Object[] { voyageId }, String.class);
				actualVoyageHdrBean.setCompanyCode(companycode);
			} catch (Exception e) {

			}

			actualVoyageHdrBean.setVesselOpr(vesseloperator);
			actualVoyageHdrBean.setVesselOwner(vesselopr);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ActualVoyageQueryUtil.checkVoyageReport, new Object[] { voyageId });
			for (Map row : rows) {
				checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
				if (checkVoyageCnt == 0) {
					Integer status = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.CHECK_ESTIMATES_COUNT, new Object[] { voyageId }, Integer.class);
					if (status == 1) {

						String estimatecode = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.ESTIMATES_CODE, new Object[] { voyageId }, String.class);
						actualVoyageHdrBean.setEstimatecode(estimatecode);
						actualVoyageHdrBean.setApproveflag(true);
						actualVoyageHdrBean.setSaveflag(false);
					} else {

						actualVoyageHdrBean.setSaveflag(true);
						actualVoyageHdrBean.setApproveflag(false);
					}
				} else {
					Integer status = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.CHECK_ESTIMATES_COUNT, new Object[] { voyageId }, Integer.class);
					if (status == 1) {
						String estimatecode = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.ESTIMATES_CODE, new Object[] { voyageId }, String.class);
						actualVoyageHdrBean.setEstimatecode(estimatecode);
						actualVoyageHdrBean.setSavethirdpartyflag(true);

					} else {

						actualVoyageHdrBean.setSavethirdpartyflag(true);

					}
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return actualVoyageHdrBean;
	}

	@Override
	public List<ActualVoyageHdrBean> getActualVoyageListfordash(String voyageId) throws Exception {

		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();
		List<ActualVoyageHdrBean> actualVoyageListCopy = new ArrayList<>();
		ActualVoyageHdrBean actVoyage = new ActualVoyageHdrBean();
		ActualVoyageHdrBean arrtVoyage = new ActualVoyageHdrBean();
		int actVoyageCount;
		int arrtVoyageCount;
		boolean delete = false;

		try {

			actualVoyageListCopy = jdbcTemplate.query(ActualVoyageQueryUtil.getActualVoyageListfordash, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));

			for (ActualVoyageHdrBean voyageBean : actualVoyageListCopy) {

				if (voyageBean.getVoyageId() != null) {

					actVoyageCount = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.Get_actual_check_count, Integer.class, voyageBean.getVoyageId());

					arrtVoyageCount = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.Get_arrived_rpt_count, Integer.class, voyageBean.getVoyageId());

					if (actVoyageCount == 0 && arrtVoyageCount == 0) {
						voyageBean.setIndex(1); // delete
					} else {
						voyageBean.setIndex(0); // add
					}

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(ActualVoyageQueryUtil.GET_ACTUAL_START_END_DATE, voyageBean.getVoyageId(), voyageBean.getVoyageId());
					for (Map<String, Object> row : rows) {
						if (row.get("actualStartDate") != null) {
							voyageBean.setActualStartDate(row.get("actualStartDate").toString());
						}
						if (row.get("actualEndDate") != null) {
							voyageBean.setActualEndDate(row.get("actualEndDate").toString());
						}
					}

					if (actVoyageCount > 0) {
						// actVoyage =
						// jdbcTemplate.queryForObject(ActualVoyageQueryUtil.Get_actual_check,new
						// BeanPropertyRowMapper(ActualVoyageHdrBean.class),voyageBean.getVoyageId());
						voyageBean.setCompletionDate(actVoyage.getCompletionDate());
						voyageBean.setCompletionStatus(actVoyage.getCompletionStatus());
					}

					arrtVoyageCount = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.Get_arrived_rpt_count, Integer.class, voyageBean.getVoyageId());

					if (arrtVoyageCount > 0) {
						// arrtVoyage =
						// jdbcTemplate.queryForObject(ActualVoyageQueryUtil.Get_arrived_rpt,new
						// BeanPropertyRowMapper(ActualVoyageHdrBean.class),voyageBean.getVoyageId());
						voyageBean.setCompletionDate(arrtVoyage.getCompletionDate());
						voyageBean.setCompletionStatus(arrtVoyage.getCompletionStatus());
					}

				}

			}

			for (int i = 0; i < actualVoyageListCopy.size(); i++) { // add into
																	// the list

				if (actualVoyageListCopy.get(i).getIndex() != null) {
					if (actualVoyageListCopy.get(i).getIndex() == 0) {
						actualVoyageList.add(actualVoyageListCopy.get(i));
					}
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return actualVoyageList;
	}

	@Override
	public List<ActualVoyageHdrBean> getActualVoyagecopyList() throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();
		try {
			jdbcTemplate.execute(" set datestyle to DMY");
			actualVoyageList = jdbcTemplate.query(ActualVoyageQueryUtil.getActualVoyageLists, new Object[] { userDetails.getUserId(), userDetails.getUserId() },
					new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return actualVoyageList;
	}

	@Override
	public ActualVoyageResultBean save(ActualVoyageHdrBean save) throws Exception {

		ActualVoyageResultBean ResultBean = new ActualVoyageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (save.getVoyageId() != null) {
				jdbcTemplate.update(ActualVoyageQueryUtil.saveactualVoyageList, new Object[] { save.getVoyageId(), userDetails.getUserId(), userDetails.getUserId() });
				ResultBean.setSuccess(true);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return ResultBean;
	}

	@Override
	public List<ActualVoyageHdrBean> getActualVoyageDashBoard() throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();
		try {
			jdbcTemplate.execute(" set datestyle to DMY");
			actualVoyageList = jdbcTemplate.query(ActualVoyageQueryUtil.getActualVoyage_DashBoardparam, new Object[] {}, new BeanPropertyRowMapper<>(
					ActualVoyageHdrBean.class));
			System.out.println("Manager DashBoard Query :- " + ActualVoyageQueryUtil.getActualVoyage_DashBoardparam);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return actualVoyageList;
	}

	@Override
	public String getvesselFromVoyage(String voyageId) {
		String vessel = "";
		try {
			if (voyageId != null) {
				Map vesselReq = jdbcTemplate.queryForMap(ActualVoyageQueryUtil.GET_Vessel_by_voyage, new Object[] { voyageId });
				vessel = (String) vesselReq.get("vessel_id");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return vessel;

	}

	@Override
	public String getvesselstatusVoyage(String voyageId) {
		String vessel = "";
		String status = "";
		try {
			if (voyageId != null) {
				status = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.CHECK_SHIFT_BOOKING_DONE, String.class, voyageId, voyageId, voyageId,voyageId,voyageId);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;

	}

	@Override
	public List<ActualVoyageHdrBean> getActualVoyageDashBoardparam(String year, String week,String type) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();
		try {
			jdbcTemplate.execute(" set datestyle to DMY");
			String Query = ActualVoyageQueryUtil.getActualVoyage_DashBoardparam+" where 1=1 ";
			if ((year != null && year != "" && !year.equalsIgnoreCase("undefined")) && (week != null && week != "" && !week.equalsIgnoreCase("undefined"))) {
				Query = Query + "  and  yeardate = '" + year.toString() + "' and week  = '" + week.toString() + "'  ";
			} if (year != null && year != "" && !year.equalsIgnoreCase("undefined")) {
				Query = Query + "  and yeardate = '" + year.toString() + "' ";
			} if (week != null && week != "" && !week.equalsIgnoreCase("undefined")) {
				Query = Query + "  and week = '" + week.toString() + "'  ";
			} 
			if(type!=null && !type.isEmpty() && type.equals("P")){
				Query = Query + "  and (status1='PENDING' or status2='PENDING' or status3='PENDING' or status5='PENDING')  ";
			}
			if(type!=null && !type.isEmpty() && type.equals("D")){
				Query = Query + "  and (status1='DONE' and status2='DONE' and status3='DONE' and status5='DONE')  ";
			}

				Query = Query + " order by weekdays desc";
				actualVoyageList = jdbcTemplate.query(Query, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return actualVoyageList;
	}
	
	
	@Override
	public List<ActualVoyageHdrBean> getActualVoyageDashBoardparamWpr(String year, String week,String type,String voyage) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();
		try {
			
			if(year.equalsIgnoreCase("")||year==null){
				year="0";
			}
			
			if(week.equalsIgnoreCase("")||week==null){
				week="0";
			}
			
			jdbcTemplate.execute(" set datestyle to DMY");
			String Query ="";
		
			
			
			if(type!=null && !type.isEmpty() && type.equals("D")){
			
				 Query = ActualVoyageQueryUtil.VIEW_PENDING_WPR_COMPLETED_LIST ;
		         actualVoyageList = jdbcTemplate.query(Query + " order by voyageid  ", new Object[] { year,week,voyage }, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));
				 
			}
			else if(type!=null && !type.isEmpty() && type.equals("A")){
				
				Query = ActualVoyageQueryUtil.getActualVoyage_DashBoardparamWpr_FN_ALL ;
				actualVoyageList = jdbcTemplate.query(Query + " order by voyageid  ", new Object[] { year,week,voyage }, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));
				System.out.println("print"+Query);
				
			}
			else{
				
				Query = ActualVoyageQueryUtil.getActualVoyage_DashBoardparamWpr_FN ;
				actualVoyageList = jdbcTemplate.query(Query + " order by voyageid ", new Object[] { year,week,voyage }, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));
				System.out.println("print"+Query);
				
			}
				

		} catch (Exception e) {
			e.printStackTrace();
		}

		return actualVoyageList;
	}

	@Override
	public ActualVoyageResultBean getPlanninglist() {
		// TODO Auto-generated method stub
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		List<SelectivityBean> planninglist = new ArrayList<>();
		List<SelectivityBean> operationlist = new ArrayList<>();

		List<SelectivityBean> tradelist = new ArrayList<>();

		List<SelectivityBean> transhipmentlist = new ArrayList<>();
		List<SelectivityBean> commericallist = new ArrayList<>();

		try {
			operationlist = jdbcTemplate.query(ActualVoyageQueryUtil.Operation_list, new BeanPropertyRowMapper<>(SelectivityBean.class));
			planninglist = jdbcTemplate.query(ActualVoyageQueryUtil.Planning_list, new BeanPropertyRowMapper<>(SelectivityBean.class));
			tradelist = jdbcTemplate.query(ActualVoyageQueryUtil.Trade_list, new BeanPropertyRowMapper<>(SelectivityBean.class));
			transhipmentlist = jdbcTemplate.query(ActualVoyageQueryUtil.Transhipment_list, new BeanPropertyRowMapper<>(SelectivityBean.class));
			commericallist = jdbcTemplate.query(ActualVoyageQueryUtil.Commerical_list, new BeanPropertyRowMapper<>(SelectivityBean.class));
			actualVoyageResultBean.setPlanninglist(planninglist);
			actualVoyageResultBean.setOperationlist(operationlist);
			actualVoyageResultBean.setTradelist(tradelist);
			actualVoyageResultBean.setTranshipmentlist(transhipmentlist);
			actualVoyageResultBean.setCommericallist(commericallist);
		} catch (Exception e) {

		}
		return actualVoyageResultBean;
	}

	@Override
	public ActualVoyageHdrBean getbookingList(String voyageId) {
		ActualVoyageHdrBean objBean = new ActualVoyageHdrBean();
		double dExchangeRate = 1.0;
		try {
			objBean = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET_BOOKING_LIST, new Object[] { voyageId }, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));
		} catch (DataAccessException e) {

		}
		return objBean;
	}

	@Override
	public ActualVoyageResultBean saveFeedback(FeedbackActualVoyageBean feedbackData) {

		ActualVoyageResultBean ResultBean = new ActualVoyageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			jdbcTemplate.update(ActualVoyageQueryUtil.DELETE_FEEDBACK_VOYAGE, new Object[] { feedbackData.getVoyage()});

			
			jdbcTemplate.update(
					ActualVoyageQueryUtil.SAVE_FEEDBACK_VOYAGE,
					new Object[] { feedbackData.getBooking(), feedbackData.getBookingratingCode(), feedbackData.getPlanning(), feedbackData.getPlanningratingCode(),
							feedbackData.getOperation(), feedbackData.getOperationratingCode(), feedbackData.getTrade(), feedbackData.getTraderatingCode(),
							feedbackData.getTranshipment(), feedbackData.getTranshipmentratingCode(), feedbackData.getBunker(), feedbackData.getBunkerratingCode(),
							feedbackData.getAgent(), feedbackData.getAgentratingCode(), feedbackData.getVoyage(), userDetails.getUserId() });
			ResultBean.setSuccess(true);

			/*jdbcTemplate.update(
					ActualVoyageQueryUtil.UPDATE_FEEDBACK_VOYAGE,
					new Object[] {  feedbackData.getVoyage() });*/
			int CheckvoyCount = 0;
			int CheckPinCount = 0;
			String emailId = "";
			List<Map<String, Object>> voyCount = jdbcTemplate.queryForList(ActualVoyageQueryUtil.CheckVoyageCount, new Object[] { feedbackData.getVoyage() });
			for (Map row : voyCount) {
				CheckvoyCount = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckvoyCount > 0) {
				List<Map<String, Object>> pinCount = jdbcTemplate.queryForList(ActualVoyageQueryUtil.CheckPinCount, new Object[] { feedbackData.getVoyage() });
				for (Map row1 : pinCount) {
					CheckPinCount = Integer.parseInt(String.valueOf(row1.get("cnt")));
				}

			}

			if (CheckPinCount > 0) {

				List<Map<String, Object>> email_id = jdbcTemplate.queryForList(ActualVoyageQueryUtil.getEmail, new Object[] { feedbackData.getVoyage() });
				for (Map row2 : email_id) {
					emailId = String.valueOf(row2.get("email_id"));
				}

				mailNotify(feedbackData.getVoyage(), emailId, "Actual Voyage");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return ResultBean;
	}

	@Override
	public FeedbackActualVoyageBean getEditList(String voyageId) {
		FeedbackActualVoyageBean feedbackActualVoyageBean = new FeedbackActualVoyageBean();
		try {
			int CheckvoyCount = 0;
	
			List<Map<String, Object>> voyCount = jdbcTemplate.queryForList(ActualVoyageQueryUtil.CheckVoyageCount_feedback, new Object[] {voyageId });
			for (Map row : voyCount) {
				CheckvoyCount = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckvoyCount > 0) {

			feedbackActualVoyageBean = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.GET_REVIEW_ACTUAL_VOYAGE, new Object[] { voyageId }, new BeanPropertyRowMapper<>(
					FeedbackActualVoyageBean.class));
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return feedbackActualVoyageBean;
	}
	
	
	@Override
	public ActualVoyageHdrBean getQuantity(String voyageId) {
		ActualVoyageHdrBean feedbackActualVoyageBean = new ActualVoyageHdrBean();
		try {
			/*int CheckvoyCount = 0;
	
			List<Map<String, Object>> voyCount = jdbcTemplate.queryForList(ActualVoyageQueryUtil.CheckVoyageCount_actual, new Object[] {voyageId });
			for (Map row : voyCount) {
				CheckvoyCount = Integer.parseInt(String.valueOf(row.get("cnt")));
			}*/

			feedbackActualVoyageBean = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.GET_ACTUAL_VOYAGE, new Object[] { voyageId }, new BeanPropertyRowMapper<>(
					ActualVoyageHdrBean.class));
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return feedbackActualVoyageBean;
	}
	

	@Override
	public FeedbackActualVoyageBean getvoyagecount(String voyageId) {
		FeedbackActualVoyageBean feedbackActualVoyageBean = new FeedbackActualVoyageBean();
		try {
			int CheckvoyCount = 0;
	
			List<Map<String, Object>> voyCount = jdbcTemplate.queryForList(ActualVoyageQueryUtil.CheckVoyageCount_feedback, new Object[] {voyageId });
			for (Map row : voyCount) {
				CheckvoyCount = Integer.parseInt(String.valueOf(row.get("cnt")));
			}
			feedbackActualVoyageBean.setVoyagecount(CheckvoyCount);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return feedbackActualVoyageBean;
	}

	@Override
	public ActualVoyageResultBean saveDtl(ActualVoyageDtlBean feedbackDatahdr) throws Exception {
		ActualVoyageResultBean ActualVoyageResultBean = new ActualVoyageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean success = false;
		try {

			int count = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.GET_COUNT_OPS_REMARKS, Integer.class, feedbackDatahdr.getVoyageId1());
			if (count > 0) {
				jdbcTemplate.update(ActualVoyageQueryUtil.Delete_OPS_REMARKS, new Object[] { feedbackDatahdr.getVoyageId1() });

				UserLog userLog = userlogDao.userLogForDelete(feedbackDatahdr, feedbackDatahdr.getVoyageId1(), userDetails.getUserId());
				auditLogDao.auditLogForDelete(feedbackDatahdr, userLog, null);

				for (ActualVoyageDtlBean feedbackData : feedbackDatahdr.getOpsdetailsList()) {

					int i = jdbcTemplate.update(ActualVoyageQueryUtil.Insert_OPS_REMARKS,
							new Object[] { feedbackData.getVesselName1(), feedbackData.getVoyageId1(), feedbackData.getFromPort(), feedbackData.getActualArrival(),
									feedbackData.getActualBerthing(), feedbackData.getPortStayHour(), feedbackData.getPortStayMin(), feedbackData.getPortstayCount(),
									feedbackData.getActualDeparture(), feedbackData.getToPort(), feedbackData.getDistance(), feedbackData.getSpeed(),
									feedbackData.getSteamingHour(), feedbackData.getSteamingMin(), feedbackData.getSteamingContHour(), feedbackData.getRotationNo(),
									feedbackData.getRemarks(), feedbackData.getPortSequence(), userDetails.getUserId() });

					UserLog userLog1 = userlogDao.userLogForInsert(feedbackData, feedbackData.getVoyageId1(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(feedbackData, userLog1, null);
				}
			} else {

				for (ActualVoyageDtlBean feedbackData : feedbackDatahdr.getOpsdetailsList()) {

					int i = jdbcTemplate.update(ActualVoyageQueryUtil.Insert_OPS_REMARKS,
							new Object[] { feedbackData.getVesselName1(), feedbackData.getVoyageId1(), feedbackData.getFromPort(), feedbackData.getActualArrival(),
									feedbackData.getActualBerthing(), feedbackData.getPortStayHour(), feedbackData.getPortStayMin(), feedbackData.getPortstayCount(),
									feedbackData.getActualDeparture(), feedbackData.getToPort(), feedbackData.getDistance(), feedbackData.getSpeed(),
									feedbackData.getSteamingHour(), feedbackData.getSteamingMin(), feedbackData.getSteamingContHour(), feedbackData.getRotationNo(),
									feedbackData.getRemarks(), feedbackData.getPortSequence(), userDetails.getUserId() });

					UserLog userLog = userlogDao.userLogForInsert(feedbackData, feedbackData.getVoyageId1(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(feedbackData, userLog, null);
				}

			}

			success = true;
			ActualVoyageResultBean.setSuccess(success);

		} catch (Exception e) {
//			System.out.println("Error in saveDtl:");
			e.printStackTrace();
		}
		return ActualVoyageResultBean;
	}
	@Override
	public List<ActualVoyageDtlBean> getActualVoyageDtlList1(String voyageId) throws Exception {
		List<ActualVoyageDtlBean> actualvoyagePortList = new ArrayList<>();
		List<ActualVoyageDtlBean> actualvoyageDtlList = new ArrayList<>();
		List<ActualVoyageDtlBean> resActualvoyageDtlList = new ArrayList<>();
		try {
			if (!voyageId.isEmpty() && voyageId != null) {
				/*actualvoyagePortList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_DTL_PORT, new Object[] { voyageId }, new BeanPropertyRowMapper<>(
						ActualVoyageDtlBean.class));
				for (ActualVoyageDtlBean portBean : actualvoyagePortList) {*/
				//	Object[] params = new Object[] { voyageId, portBean.getPortSequence().toString() };
					/*actualvoyageDtlList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_DTL_LIST, params, new BeanPropertyRowMapper<>(
							ActualVoyageDtlBean.class));*/
					Object[] params = new Object[] { voyageId,  voyageId, voyageId };
					actualvoyageDtlList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_DTL_LIST_OPS, params, new BeanPropertyRowMapper<>(
							ActualVoyageDtlBean.class));
					for (ActualVoyageDtlBean voyageDtlBean : actualvoyageDtlList) {
					//	if (voyageDtlBean.getFromPort().equals(portBean.getFromPort())) {
					//		voyageDtlBean.setEtd(portBean.getEtd());
					//		voyageDtlBean.setDistance(portBean.getDistance());
							int count  = 0;
							 count = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.GET_OPS_REMARKS_COUNT ,Integer.class,voyageId, voyageDtlBean.getFromPort(), voyageDtlBean.getPortSequence()  );
							if(count>0) {
								String remarks = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.GET_OPS_REMARKS ,String.class,voyageId, voyageDtlBean.getFromPort(), voyageDtlBean.getPortSequence()  );
								voyageDtlBean.setRemarks(remarks);
							}
						
							resActualvoyageDtlList.add(voyageDtlBean);
					//	}

					}
				/*}*/
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resActualvoyageDtlList;
	}
	
	@Override
	public List<ActualVoyageDtlBean> getopsremarks(ActualVoyageHdrBean actualVoyageHdrBean , String voyageId ) {
		List<ActualVoyageDtlBean> tempactualvoyagePortList = new ArrayList<>();
		List<ActualVoyageDtlBean> actualvoyagePortList = new ArrayList<>();

		ActualVoyageDtlBean objActualVoyageDtlBean = new ActualVoyageDtlBean();
		try {
		/*if(actualVoyageHdrBean.getArrivalDate() != null && !actualVoyageHdrBean.getArrivalDate().isEmpty()) {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			int count = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.CHECK_ACTUAL_WINDOW_DAY, new Object[] { actualVoyageHdrBean.getArrivalDate(), actualVoyageHdrBean.getVoyageId() }, Integer.class);
			if(count > 0){
				actualVoyageHdrBean.setSuccess(true);
			}else{
				actualVoyageHdrBean.setErrorMsg("Actual Window Date is not matched with Voyage's First Port.");
			}
		//}
		
	
		if(count > 0){
			actualVoyageHdrBean.setSuccess(true);*/
		String queryAndWhereCondition = ActualVoyageQueryUtil.GET_OPS_REMARKS_2;
		
			
			if (actualVoyageHdrBean.getVessel() != null && !actualVoyageHdrBean.getVessel().isEmpty()) {
				queryAndWhereCondition += " and vy.vessel_id='"+actualVoyageHdrBean.getVessel()+"'";
			}
			if (actualVoyageHdrBean.getVoyageId() != null && !actualVoyageHdrBean.getVoyageId().isEmpty()) {
				queryAndWhereCondition += " and v.voyage_id='"+actualVoyageHdrBean.getVoyageId()+"'";
			} 
			if (actualVoyageHdrBean.getActualStartDate() != null && !actualVoyageHdrBean.getActualStartDate().isEmpty()) {
				queryAndWhereCondition += " and actual_berthing::timestamp::date >= to_date('"+actualVoyageHdrBean.getActualStartDate()+"','dd/mm/yyyy')";
			} 
			if (actualVoyageHdrBean.getActualEndDate() != null && !actualVoyageHdrBean.getActualEndDate().isEmpty()) {
				queryAndWhereCondition += " and actual_berthing::timestamp::date <= to_date('"+actualVoyageHdrBean.getActualEndDate()+"','dd/mm/yyyy')";
			}	
			
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(actualVoyageHdrBean.getService()))) {
				queryAndWhereCondition += " AND  vy.sector_id =  '" + actualVoyageHdrBean.getService()  +"'";
			}
			//group by vy.vessel_id,v.voyage_id,v.port_sequence,actual_arrival,actual_berthing,actual_departure,ops.rotation_no,ops.remarks,ops.port_stay_hrs
		//	queryAndWhereCondition += "  order by v.voyage_id,v.port_sequence::int";
			queryAndWhereCondition += "union 	select distinct to_char(vport.eta,'dd/mm/yyyy hh24:mi:ss') as eta,voy.vessel_id vName,vport.voyage_id as voyageId1, abs(cast(port_sequence as integer)) as portSequence, vport.from_port_id as fromPort, null as actualArrival, null as actualBerthing, null as actualDeparture, null as commencedDischarge, null as completedDischarge, 0 as totalOPS, vport.rotation_no rotationNo,ops.remarks as remarks,null as delayDays,null as delayHrs ,COALESCE(optrn_hrs,0) optrnHrs, COALESCE(pilot_in,0) pilotIn, "
					+ " COALESCE(pilot_out,0) pilotOut, COALESCE(sea_distance,0) seaDistance, "
					+ " COALESCE(sea_speed,0) seaSpeed, COALESCE(sea_ts_speed,0) seaTsSpeed, COALESCE(port_in_days,0) portIndays, COALESCE(bunker_cons_speed,0) bunkerConsSpeed, "
					+ " COALESCE(bunker_cons_per_day_speed,0) bunkerConsPerDaySpeed,COALESCE(sea_ts_day,0) seaTsDay, "
					+ " COALESCE(bunker_cons_per_day_at_port,0) bunkerConsPerDayatPort,COALESCE(proforma_moves,0) proformaMoves, "
					+ " round(COALESCE(((((COALESCE(sea_speed,0)*COALESCE(bunker_cons_per_day_speed,0))/bunker_cons_speed) * COALESCE(sea_ts_speed,0) ) +(COALESCE(bunker_cons_per_day_at_port,0)*COALESCE(port_in_days,0))),0),2) bunkerLegProfoma from voyage_port vport "
					+ "	left join ops_remarks ops on ops.voyage=vport.voyage_id and vport.from_port_id=ops.from_port and vport.to_port_id=ops.to_port and vport.port_sequence::int=ops.portsequence::int "
					+ "	left join voyage voy on voy.voyage_id =vport.voyage_id left join vw_ops_remarks_tariff ort on ort.port = vport.from_port_id where vport.voyage_id ='"+actualVoyageHdrBean.getVoyageId()+"' and  abs(cast(port_sequence as integer)) not in (select  DISTINCT abs(cast(port_sequence as integer))  from "
					+ "	VESSEL_DEPARTURE_HDR  where 1=1 and voyage_no ='"+actualVoyageHdrBean.getVoyageId()+"')  and vport.is_next_voyage='Y' order by portSequence;";
			System.out.println(queryAndWhereCondition);
			tempactualvoyagePortList = jdbcTemplate.query(queryAndWhereCondition, new BeanPropertyRowMapper<>(ActualVoyageDtlBean.class));
			
			
			for(ActualVoyageDtlBean obj : tempactualvoyagePortList) {
				 objActualVoyageDtlBean = new ActualVoyageDtlBean();
				 objActualVoyageDtlBean.setvName(obj.getvName());
				 objActualVoyageDtlBean.setEta(obj.getEta());
				 objActualVoyageDtlBean.setvName(obj.getvName());
				 objActualVoyageDtlBean.setVoyageId1(obj.getVoyageId1());
				 objActualVoyageDtlBean.setFromPort(obj.getFromPort());
				 objActualVoyageDtlBean.setPortSequence(obj.getPortSequence());
				 objActualVoyageDtlBean.setActualArrival(obj.getActualArrival());
				 objActualVoyageDtlBean.setActualBerthing(obj.getActualBerthing());
				 objActualVoyageDtlBean.setActualDeparture(obj.getActualDeparture());
				 objActualVoyageDtlBean.setRotationNo(obj.getRotationNo());
				 objActualVoyageDtlBean.setRemarks(obj.getRemarks());
				 objActualVoyageDtlBean.setTotalOPS(obj.getTotalOPS());
				 objActualVoyageDtlBean.setDelayDays(obj.getDelayDays());
				 objActualVoyageDtlBean.setDelayHrs(obj.getDelayHrs());
				 objActualVoyageDtlBean.setProformaMoves(obj.getProformaMoves());
				 objActualVoyageDtlBean.setOptrnHrs(obj.getOptrnHrs());
				 objActualVoyageDtlBean.setBunkerLegProfoma(obj.getBunkerLegProfoma());
				 objActualVoyageDtlBean.setPilotOut(obj.getPilotOut());
				 objActualVoyageDtlBean.setSeaTsDay(obj.getSeaTsDay());
								 
				List<Map<String, Object>> voyCount = jdbcTemplate.queryForList(ActualVoyageQueryUtil.getmoves,
						new Object[] { objActualVoyageDtlBean.getVoyageId1(), objActualVoyageDtlBean.getFromPort(), objActualVoyageDtlBean.getPortSequence() });
				for (Map row : voyCount) {
					objActualVoyageDtlBean.setLoadMoves(Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("export_moves")))));
					objActualVoyageDtlBean.setDisMoves(Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("discharge_moves")))));
					objActualVoyageDtlBean.setLoadTonnage(Double.parseDouble(new DecimalFormat("##.##").format((row.get("export_tonnage")))));
					objActualVoyageDtlBean.setDisTonnage(Double.parseDouble(new DecimalFormat("##.##").format((row.get("discharge_tonnage")))));
					objActualVoyageDtlBean.setLoadTeus(Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("export_teus")))));
					objActualVoyageDtlBean.setDisTeus(Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("discharge_teus")))));
				}
				if(objActualVoyageDtlBean.getLoadMoves() == null) {
					 objActualVoyageDtlBean.setLoadMoves(0);
				}
				if(objActualVoyageDtlBean.getDisMoves() == null) {
				 objActualVoyageDtlBean.setDisMoves(0);
				}
				if(objActualVoyageDtlBean.getLoadTeus() == null) {
					 objActualVoyageDtlBean.setLoadTeus(0);
				}
				if(objActualVoyageDtlBean.getDisTeus() == null) {
				 objActualVoyageDtlBean.setDisTeus(0);
				}
				objActualVoyageDtlBean.setFromPort(obj.getPortSequence()+"-"+obj.getFromPort());
				actualvoyagePortList.add(objActualVoyageDtlBean);
			}
 					 
		/*} 
		
		else{
			objActualVoyageDtlBean.setErrorMsg("Actual Window Date is not matched with Voyage's First Port. Please select the Actual Window date for Voyage's First Port");
			actualvoyagePortList.add(objActualVoyageDtlBean);
		}*/
		//}
	}catch (Exception e) {
			e.printStackTrace();
		}
		return actualvoyagePortList;
	}
	
	
	
	//Actual Window new report start //
	
	@Override
	public List<ActualVoyageHdrBean> getactualWindow(ActualVoyageHdrBean actualVoyageHdrBean , String voyageId ) {
		ActualVoyageHdrBean objActualVoyageHdrBean = new ActualVoyageHdrBean();
		List<ActualVoyageHdrBean> actualWindowList = new ArrayList<>();	
		try {
			if(actualVoyageHdrBean.getArrivalDate() != null && !actualVoyageHdrBean.getArrivalDate().isEmpty()) {
				actualVoyageHdrBean.setSuccess(true);
				if(actualVoyageHdrBean.getService().equalsIgnoreCase("CCG SERVICE")) {
				String Query = ActualVoyageQueryUtil.GET_ACTUAL_WINDOW_CCG_SERVICE ;
				actualWindowList = jdbcTemplate.query(Query + " order by slno", new Object[] { actualVoyageHdrBean.getService(),actualVoyageHdrBean.getArrivalDate() }, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));
				}
				else if(actualVoyageHdrBean.getService().equalsIgnoreCase("IWCS")){
					String Query = ActualVoyageQueryUtil.GET_ACTUAL_WINDOW_IWCS_SERVICE ;
					actualWindowList = jdbcTemplate.query(Query + " order by slno", new Object[] { actualVoyageHdrBean.getService(),actualVoyageHdrBean.getArrivalDate() }, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));

				}
				else {
					String Query = ActualVoyageQueryUtil.GET_ACTUAL_WINDOW_CCG_SERVICE ;
					actualWindowList = jdbcTemplate.query(Query + " order by slno", new Object[] { actualVoyageHdrBean.getService(),actualVoyageHdrBean.getArrivalDate() }, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));
				}
				
				for(ActualVoyageHdrBean obj : actualWindowList) {
				
					 objActualVoyageHdrBean = new ActualVoyageHdrBean();
					 objActualVoyageHdrBean.setVessel(actualVoyageHdrBean.getVessel()); 
					 objActualVoyageHdrBean.setVoyageId(actualVoyageHdrBean.getVoyageId()); 
					 objActualVoyageHdrBean.setService(obj.getService()); 
					 objActualVoyageHdrBean.setPolSequence(obj.getPolSequence());
					 objActualVoyageHdrBean.setEtbdt(obj.getEtbdt()); 
				}
			}
	}catch (Exception e) {
			e.printStackTrace();
		}
		return actualWindowList;
	}
	
	//Actual Window new report end//
	
	@Override
	public 	List getActualbunkerCostStockValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(ActualVoyageQueryUtil.Actual_Bunker_Cost, new Object[] { voyage });

		} catch (DataAccessException e) {
			
		}
		return rows;
	}

	@Override
	public ActualVoyageResultBean checkLoadingsAvailable(String Voyage, String voyFlag) {
		// TODO Auto-generated method stub
		ActualVoyageResultBean rbean = new ActualVoyageResultBean();
		String portstr = "";
		boolean offhirecheck = true;
		String pol="",polseq="";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	   try {
		   
		   String nextVoyAvl = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.getNextVoyAvlFlag, new Object[] {Voyage},String.class);
		   
		   if(nextVoyAvl.equalsIgnoreCase("Y") || nextVoyAvl.isEmpty()) {
		   List<Map<String,Object>> listrow = jdbcTemplate.queryForList(ActualVoyageQueryUtil.getportswithSeq, new Object[] {Voyage});
		   
		   for(Map rows:listrow) {
			   
			   int count = jdbcTemplate.queryForInt(ActualVoyageQueryUtil.getLoadCount, new Object[] {rows.get("voyage").toString(),rows.get("portid").toString(),rows.get("pseq").toString()});
			   
			   if(count == 0 && voyFlag.equalsIgnoreCase("O") && (Integer.parseInt(rows.get("pseq").toString()) == (jdbcTemplate.queryForObject(ActualVoyageQueryUtil.getlastportSeq, new Object[] {Voyage,Voyage}, Integer.class)))) {
				   
				   pol = rows.get("portid").toString();
				   polseq = rows.get("pseq").toString();
				   
				   @SuppressWarnings("deprecation")
					int offhireCount = jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.getOffHireCount,rows.get("voyage").toString(),rows.get("portid").toString(),rows.get("pseq").toString());
					
					if(offhireCount == 0) {
						offhirecheck = false;
					}	
				   
				   count = 1;
			   }
			   
			   if(count == 0) {
				   if(portstr.isEmpty()) {
					   portstr = rows.get("pseq").toString()+"-"+rows.get("portid").toString();
				   }else {
					   portstr = portstr + " , " + rows.get("pseq").toString()+"-"+rows.get("portid").toString();
				   }				  
			   }
			   
		   }
		   if(!portstr.isEmpty() && !(userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E367")  || userDetails.getUserId().equals("E868"))) {
			   rbean.setSuccess(false);
			   rbean.setErrorMessage("No loadings available for the following POL < "+portstr+" >, Please enter NIL loading to close the voyage!");
		   }else if(!offhirecheck && !(userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E367")  || userDetails.getUserId().equals("E868"))){
			   rbean.setSuccess(false);
			   rbean.setErrorMessage("Off Hire is not available in the system for the voyage - "+ Voyage +" in the port - " + polseq +"-"+ pol + " Please add same inorder to close the voyage ");
		   }else {
			   rbean.setSuccess(true);
		   }
		   }else {
			   rbean.setSuccess(true);
		   }
		   
	   }catch (Exception e) {
		   e.printStackTrace();
		   rbean.setSuccess(false);
	   }
		return rbean;
	}

	@Override
	public ActualVoyageResultBean saveUnlockRemPendingWPR(ActualVoyageHdrBean objBean) {
		// TODO Auto-generated method stub
		ActualVoyageResultBean rBean = new ActualVoyageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int value = 0;
		try {
			
			if(objBean.getMethod().equalsIgnoreCase("Lock")) {
				value = jdbcTemplate.update(ActualVoyageQueryUtil.updateLock, new Object[] {userDetails.getUserId(),objBean.getWprid()});
			} else {
				value = jdbcTemplate.update(ActualVoyageQueryUtil.updateUnLock, new Object[] {userDetails.getUserId(),objBean.getWprid()});				
			}
			
			if(value > 0) {
				rBean.setSuccess(true);
			} else {
				rBean.setSuccess(false);
			}
			
			
//			int pendingId = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.getpendingcount, new Object[] {objBean.getVoyageId()}, Integer.class);
//			
//			if(pendingId > 0) {
			
//			int count = jdbcTemplate.update(ActualVoyageQueryUtil.saveRemarks, new Object[] { objBean.getYear(),objBean.getWeek(),objBean.getVoyageId(), objBean.getRemarks() });
//			if(count>0) {
//				int pendingwprid = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.getpendingid, new Object[] {objBean.getVoyageId()}, Integer.class);
//				jdbcTemplate.update(ActualVoyageQueryUtil.deleteVoyagependingWPRSlot, new Object[] { pendingwprid });
//				jdbcTemplate.update(ActualVoyageQueryUtil.deleteVoyagependingWPRRevCost, new Object[] { pendingwprid });
//				jdbcTemplate.update(ActualVoyageQueryUtil.deleteVoyagependingWPR, new Object[] { pendingwprid });
//				rBean.setSuccess(true);
//			}else {
//				rBean.setSuccess(false);
//				rBean.setMessage("Remarks Not Saved");
//			}
			
//			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
			rBean.setMessage("Error While Locking or Unlocking the voyage "+ e);
		}
		
		return rBean;
	}

	@Override
	public ActualVoyageResultBean getWPRApprovedVoyage() {
		// TODO Auto-generated method stub
		ActualVoyageResultBean rBean = new ActualVoyageResultBean();
		List<ActualVoyageHdrBean> apprList = new ArrayList<>();
		try {
			apprList = jdbcTemplate.query(ActualVoyageQueryUtil.get_wpr_approved_voyage_list, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));
			
			if(apprList.size() > 0) {
				rBean.setSuccess(true);
				rBean.setWprApprovedVoyageList(apprList);
			}else {
				rBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	/**
	 * Port-wise booking / loading / BL progress for one voyage, feeding the
	 * info-icon popup on the Actual Voyage list.
	 */
	@Override
	public List<VoyagePortStatusBean> getVoyagePortProgress(String voyageId) {
		List<VoyagePortStatusBean> portList = new ArrayList<>();
		if (voyageId == null || voyageId.trim().isEmpty()) {
			return portList;
		}
		try {
			Map<String, Object> params = new HashMap<>();
			params.put("voyageIds", Collections.singletonList(voyageId.trim()));
			portList = namedParameterJdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_PORT_PROGRESS, params,
					new BeanPropertyRowMapper<>(VoyagePortStatusBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return portList;
	}

	/**
	 * Voyage-level roll-up for the colour of the info icon. Takes the voyage ids
	 * the list is currently showing so the grid stays untouched.
	 */
	@Override
	public List<VoyageProgressRollupBean> getVoyageProgressRollup(List<String> voyageIds) {
		List<VoyageProgressRollupBean> rollupList = new ArrayList<>();
		if (voyageIds == null || voyageIds.isEmpty()) {
			return rollupList;
		}
		try {
			Map<String, Object> params = new HashMap<>();
			params.put("voyageIds", voyageIds);
			rollupList = namedParameterJdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_PROGRESS_ROLLUP, params,
					new BeanPropertyRowMapper<>(VoyageProgressRollupBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return rollupList;
	}
}
