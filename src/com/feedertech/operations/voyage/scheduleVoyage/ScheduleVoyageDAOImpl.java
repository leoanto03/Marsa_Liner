package com.feedertech.operations.voyage.scheduleVoyage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Types;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.stream.Collectors;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.QuantityRateReportBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationDAO;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.master.user.UserDetail;
import com.feedertech.mis.balanceToLoadReport.BalanceToLoadReportBean;
import com.feedertech.mis.balanceToLoadReport.BalanceToLoadReportResultBean;
import com.feedertech.operations.voyage.planVoyage.PlanVoyageDAO;
import com.feedertech.operations.voyage.planVoyage.PlanVoyageDTOBean;
import com.feedertech.operations.voyage.planVoyage.PlanVoyageQueryUtil;
import com.feedertech.operations.voyage.planVoyage.PlanVoyageResultBean;
import com.feedertech.operations.voyage.planVoyage.VoyageBean;
import com.feedertech.operations.voyage.planVoyage.VoyagePortBean;
import com.google.common.base.Strings;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ListMultimap;

@Transactional
@Repository
public class ScheduleVoyageDAOImpl implements ScheduleVoyageDAO {
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	PlanVoyageDAO planVoyageDao;
	
	@Autowired
	GFSVoyageIntegrationDAO gfsvoyageintegrationDAO;
	
	@Autowired
	private ScheduleVoyageServiceImpl scheduleVoyageService;

	@Override
	public List<VoyageScheduleDtlBean> getScheduleVoyageList(String voyageId, String formCode, String userId) throws Exception {
		List<VoyageScheduleDtlBean> scheduleVoyageList = new ArrayList<>();
		UserDetail obj = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			if (formCode == null && userId == null) {
				scheduleVoyageList = jdbcTemplate.query(ScheduleVoyageQueryUtil.SELECT_SCHEDULE_VOYAGE_LIST_MOBIL_SERV, new BeanPropertyRowMapper<>(
						VoyageScheduleDtlBean.class));
			} else {
				if(obj.getCompanyCode().equalsIgnoreCase("C0001")){
				scheduleVoyageList = jdbcTemplate.query(ScheduleVoyageQueryUtil.SELECT_SCHEDULE_VOYAGE_LIST, new BeanPropertyRowMapper<>(
						VoyageScheduleDtlBean.class), formCode, userId);
				}
				else if(obj.getCompanyCode().equalsIgnoreCase("C0028")  || obj.getCompanyCode().equalsIgnoreCase("C0029")){
					
					if(obj.getUserId().equals("E685") || obj.getUserId().equals("E751") || obj.getUserId().equals("E829")) {
						
						scheduleVoyageList = jdbcTemplate.query(ScheduleVoyageQueryUtil.SELECT_SCHEDULE_VOYAGE_LIST_SINGAPORE_SECTOR, new BeanPropertyRowMapper<>(
								VoyageScheduleDtlBean.class), formCode, userId);
					}else {
						scheduleVoyageList = jdbcTemplate.query(ScheduleVoyageQueryUtil.SELECT_SCHEDULE_VOYAGE_LIST_SINGAPORE, new BeanPropertyRowMapper<>(
								VoyageScheduleDtlBean.class), formCode, userId);
					}
					
					}/*else if(obj.getCompanyCode().equalsIgnoreCase("C0029")){
						scheduleVoyageList = jdbcTemplate.query(ScheduleVoyageQueryUtil.SELECT_SCHEDULE_VOYAGE_LIST_MALAYSIA, new BeanPropertyRowMapper<VoyageScheduleDtlBean>(
								VoyageScheduleDtlBean.class), formCode, userId);
						}*/
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return scheduleVoyageList;
	}
	
	
	@Override
	public List<VoyageScheduleDtlBean> getScheduleVoyageSearch(ScheduleVoyageResultBean scheduleVoyageResultBean,String userId) throws Exception {
		List<VoyageScheduleDtlBean> scheduleVoyageList = new ArrayList<>();
		UserDetail obj = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String formCode = scheduleVoyageResultBean.getFormCode();
		try {
			String wherecondition = "";

			String SearchQuery = "select vs.vessel_schedule_id vesselScheduleId, vs.vessel_code vesselCode,  \r\n"
					+ "						v.vessel_name vesselName, v.flag AS vesselType,vs.service_code serviceCode,  vsl.vsl_voyage_schedule_id vesselVoyageScheduleId, \r\n"
					+ "						vsl.voyage_id voyageId,  case  when vsl.published_by is not null then 'Published'  \r\n"
					+ "						when vsl.approved_by is not null then 'Approved'  else  'Pending' end as voyageStatus , vs.ves_sch_rmks remark,  \r\n"
					+ "						case  when vsl.published_dt is not null then to_char(vsl.published_dt,'dd/mm/yyyy hh24:mi')   \r\n"
					+ "						when vsl.approved_dt is not null then to_char(vsl.approved_dt,'dd/mm/yyyy hh24:mi')  \r\n"
					+ "						else  null end as dateOfStatus,  \r\n"
					+ "					    (SELECT to_char(MIN(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schstartdate,  \r\n"
					+ "					    (SELECT to_char(MAX(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schenddate   \r\n"
					+ "						from vessel_schedule vs inner join  \r\n"
					+ "						vsl_voyage_schedule vsl on vs.vessel_schedule_id=vsl.vessel_schedule_id  \r\n"
					+ "						inner join vessel_master v on v.vessel_code=vs.vessel_code  inner join sector_master sm on sm.SECTOR_CODE = vs.SERVICE_CODE  \r\n"
					+ "						inner join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = sm.sec_company_code \r\n"
					+ "						 and ur.form_code = ? and ur.user_id = ? ";
			// "'CUKL','FOJA','GFMQ','KRTA','MARI','STBL'"

			if (scheduleVoyageResultBean.getServiceCode() != null
					&& !scheduleVoyageResultBean.getServiceCode().isEmpty()) {

				SearchQuery += " AND vs.service_code = ? ";

			}

			if (scheduleVoyageResultBean.getVesselCode() != null
					&& !scheduleVoyageResultBean.getVesselCode().isEmpty()) {

				SearchQuery += " AND vs.vessel_code IN (" + scheduleVoyageResultBean.getVesselCode() + ") ";

			}
			
			if (scheduleVoyageResultBean.getServiceCode() != null
					&& !scheduleVoyageResultBean.getServiceCode().isEmpty()) {
				
				scheduleVoyageList = jdbcTemplate.query(SearchQuery,new Object[] { formCode, userId, scheduleVoyageResultBean.getServiceCode() },
						new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
			
			}
			else {

			scheduleVoyageList = jdbcTemplate.query(SearchQuery,new Object[] { formCode, userId},
					new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return scheduleVoyageList;
	}
	

	@Override
	public List<VesselScheduleBean> getVesselList(String formCode, String userId) throws Exception {
		List<VesselScheduleBean> vesselList = new ArrayList<>();
		UserDetail obj = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if(obj.getCompanyCode().equalsIgnoreCase("C0001")){
				List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(ScheduleVoyageQueryUtil.GET_VESSEL_LIST, new Object[] { formCode, userId });
				for (Map<String, Object> row : vesselRow) {
					VesselScheduleBean objScheduleVoyageBean = new VesselScheduleBean();
					if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
						objScheduleVoyageBean.setText(row.get("vessel_name").toString());
						objScheduleVoyageBean.setId(row.get("vessel_code").toString());
					}
					if (row.get("vessel_speed") != null) {
						objScheduleVoyageBean.setSpeed(row.get("vessel_speed").toString());
					}
					vesselList.add(objScheduleVoyageBean);
				}
			} else if(obj.getCompanyCode().equalsIgnoreCase("C0028")){
				
				if(obj.getUserId().equals("E685") || obj.getUserId().equals("E751") || obj.getUserId().equals("E829")) {

					 List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(ScheduleVoyageQueryUtil.GET_VESSEL_LIST_SINGAPORE_USERS, new Object[] { formCode, userId });
					for (Map<String, Object> row : vesselRow) {
						VesselScheduleBean objScheduleVoyageBean = new VesselScheduleBean();
						if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
							objScheduleVoyageBean.setText(row.get("vessel_name").toString());
							objScheduleVoyageBean.setId(row.get("vessel_code").toString());
						}
						if (row.get("vessel_speed") != null) {
							objScheduleVoyageBean.setSpeed(row.get("vessel_speed").toString());
						}
						vesselList.add(objScheduleVoyageBean);
					}
					
					
				} else {
				  List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(ScheduleVoyageQueryUtil.GET_VESSEL_LIST_SINGAPORE, new Object[] { formCode, userId });
				  for (Map<String, Object> row : vesselRow) {
					VesselScheduleBean objScheduleVoyageBean = new VesselScheduleBean();
					if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
						objScheduleVoyageBean.setText(row.get("vessel_name").toString());
						objScheduleVoyageBean.setId(row.get("vessel_code").toString());
					}
					if (row.get("vessel_speed") != null) {
						objScheduleVoyageBean.setSpeed(row.get("vessel_speed").toString());
					}
					vesselList.add(objScheduleVoyageBean);
				}
				}
			}else if(obj.getCompanyCode().equalsIgnoreCase("C0029")){
				
				List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(ScheduleVoyageQueryUtil.GET_VESSEL_LIST_SINGAPORE, new Object[] { formCode, userId });
				for (Map<String, Object> row : vesselRow) {
					VesselScheduleBean objScheduleVoyageBean = new VesselScheduleBean();
					if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
						objScheduleVoyageBean.setText(row.get("vessel_name").toString());
						objScheduleVoyageBean.setId(row.get("vessel_code").toString());
					}
					if (row.get("vessel_speed") != null) {
						objScheduleVoyageBean.setSpeed(row.get("vessel_speed").toString());
					}
					vesselList.add(objScheduleVoyageBean);
				}
			}
			
		} catch (Exception e) {

		}
		return vesselList;
	}
	
	
	
	public List<VesselScheduleBean> getVesselListforIMR(String cycleCode, String userId) throws Exception {

	    List<VesselScheduleBean> vesselList = new ArrayList<>();
	    UserDetail obj = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    try {
	        if (obj.getCompanyCode().equalsIgnoreCase("C0001")) {

	            // Step 1: Convert input string to clean array
	            String[] cyclesArray = cycleCode.split(",");

	            List<String> cycles = new ArrayList<>();
	            for (String c : cyclesArray) {
	                cycles.add(c.trim().replace("'", "")); // remove quotes if coming
	            }

	            // Step 2: Create placeholders (?, ?, ?)
	            String placeholders = String.join(",", Collections.nCopies(cycles.size(), "?"));

	            // Step 3: Build query dynamically
	            String query = 
	                    "SELECT DISTINCT vessel_code, vessel_name " +
	                    "FROM ( " +

	                    " SELECT sp.non_gfs_vessel AS vessel_code, vm.vessel_name AS vessel_name " +
	                    " FROM swap_declar_partner sp " +
	                    " LEFT JOIN vessel_master vm ON vm.vessel_code = sp.non_gfs_vessel " +
	                    " WHERE sp.non_gfs_sector = 'IMR' " +
	                    " AND sp.non_gfs_cycle IN (" + placeholders + ") " +

	                    " UNION " +

	                    " SELECT gfs.gfs_vessel AS vessel_code, vm.vessel_name AS vessel_name " +
	                    " FROM swap_declar_gfs gfs " +
	                    " LEFT JOIN vessel_master vm ON vm.vessel_code = gfs.gfs_vessel " +
	                    " WHERE gfs.gfs_sector = 'IMR' " +
	                    " AND gfs.gfs_cycle IN (" + placeholders + ") " +

	                    ") t";

	            // Step 4: Prepare parameters (twice because query has IN twice)
	            List<Object> params = new ArrayList<>();
	            params.addAll(cycles);
	            params.addAll(cycles);

	            // Step 5: Execute query
	            List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(query, params.toArray());

	            // Step 6: Map result
	            for (Map<String, Object> row : vesselRow) {
	                if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
	                    VesselScheduleBean bean = new VesselScheduleBean();
	                    bean.setText(row.get("vessel_name").toString());
	                    bean.setId(row.get("vessel_code").toString());
	                    vesselList.add(bean);
	                }
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace(); // don’t silently ignore errors
	    }

	    return vesselList;
	}
	
	@Override
	public List<VesselScheduleBean> getVessel(String formCode, String userId,String sectorId) throws Exception {
		List<VesselScheduleBean> vesselList = new ArrayList<>();
		UserDetail obj = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if(obj.getCompanyCode().equalsIgnoreCase("C0001")){
				List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(ScheduleVoyageQueryUtil.GET_VESSEL, new Object[] { formCode, userId ,sectorId});
				for (Map<String, Object> row : vesselRow) {
					VesselScheduleBean objScheduleVoyageBean = new VesselScheduleBean();
					if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
						objScheduleVoyageBean.setText(row.get("vessel_name").toString());
						objScheduleVoyageBean.setId(row.get("vessel_code").toString());
					}
					if (row.get("vessel_speed") != null) {
						objScheduleVoyageBean.setSpeed(row.get("vessel_speed").toString());
					}
					vesselList.add(objScheduleVoyageBean);
				}
			} else if(obj.getCompanyCode().equalsIgnoreCase("C0028")){
				
				if(obj.getUserId().equals("E685") || obj.getUserId().equals("E751") || obj.getUserId().equals("E829")) {

					 List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(ScheduleVoyageQueryUtil.GET_VESSEL_LIST_SINGAPORE_USERS, new Object[] { formCode, userId });
					for (Map<String, Object> row : vesselRow) {
						VesselScheduleBean objScheduleVoyageBean = new VesselScheduleBean();
						if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
							objScheduleVoyageBean.setText(row.get("vessel_name").toString());
							objScheduleVoyageBean.setId(row.get("vessel_code").toString());
						}
						if (row.get("vessel_speed") != null) {
							objScheduleVoyageBean.setSpeed(row.get("vessel_speed").toString());
						}
						vesselList.add(objScheduleVoyageBean);
					}
					
					
				} else {
				  List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(ScheduleVoyageQueryUtil.GET_VESSEL_LIST_SINGAPORE, new Object[] { formCode, userId });
				  for (Map<String, Object> row : vesselRow) {
					VesselScheduleBean objScheduleVoyageBean = new VesselScheduleBean();
					if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
						objScheduleVoyageBean.setText(row.get("vessel_name").toString());
						objScheduleVoyageBean.setId(row.get("vessel_code").toString());
					}
					if (row.get("vessel_speed") != null) {
						objScheduleVoyageBean.setSpeed(row.get("vessel_speed").toString());
					}
					vesselList.add(objScheduleVoyageBean);
				}
				}
			}else if(obj.getCompanyCode().equalsIgnoreCase("C0029")){
				
				List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(ScheduleVoyageQueryUtil.GET_VESSEL_LIST_SINGAPORE, new Object[] { formCode, userId });
				for (Map<String, Object> row : vesselRow) {
					VesselScheduleBean objScheduleVoyageBean = new VesselScheduleBean();
					if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
						objScheduleVoyageBean.setText(row.get("vessel_name").toString());
						objScheduleVoyageBean.setId(row.get("vessel_code").toString());
					}
					if (row.get("vessel_speed") != null) {
						objScheduleVoyageBean.setSpeed(row.get("vessel_speed").toString());
					}
					vesselList.add(objScheduleVoyageBean);
				}
			}
			
		} catch (Exception e) {

		}
		return vesselList;
	}
	

	@Override
	public List<SelectivityBean> getSectorList(String vesselCode, String companyCode) throws Exception {
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			
			List<String> vesselCodes = scheduleVoyageService.toList(vesselCode);
			
			
			Map<String, Object> params = new HashMap<>();
	        params.put("vesselList", vesselCodes);
	        
			
			List<Map<String, Object>> vesselRow = namedParameterJdbcTemplate.queryForList(ScheduleVoyageQueryUtil.GET_SECTOR_LIST, params);
			for (Map<String, Object> row : vesselRow) {
				SelectivityBean objScheduleVoyageBean = new SelectivityBean();
				if (row.get("SECTOR") != null) {
					objScheduleVoyageBean.setId(row.get("SECTOR").toString());
					objScheduleVoyageBean.setText(row.get("SECTOR").toString());
					objScheduleVoyageBean.setCompany(row.get("sec_company_code").toString());
				}
				vesselList.add(objScheduleVoyageBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselList;
	}

	@Override
	public List<VoyageScheduleDtlBean> getPortList(String sectorId) throws Exception {
		List<VoyageScheduleDtlBean> portList = new ArrayList<>();
		try {
			portList = jdbcTemplate.query(ScheduleVoyageQueryUtil.GET_PORT_LIST, new Object[] { sectorId }, new BeanPropertyRowMapper<>(
					VoyageScheduleDtlBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}
	
	@Override
	public List<VoyageScheduleDtlBean> getPortList1 (List<String> serviceCodes) throws Exception {
		List<VoyageScheduleDtlBean> portList = new ArrayList<>();
		try {
			 Map<String, Object> params = new HashMap<>();
			    params.put("serviceList", serviceCodes);
			portList = namedParameterJdbcTemplate.query(ScheduleVoyageQueryUtil.GET_PORT_LIST1,  
					params,
					new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@Override
	public List<VoyageScheduleDtlBean> getVoyagePortList(String vesselId, String sectorId) throws Exception {
		List<VoyageScheduleDtlBean> portList = new ArrayList<>();
		try {
			portList = jdbcTemplate.query(ScheduleVoyageQueryUtil.GET_PLAN_PORT_LIST, new Object[] { vesselId, sectorId }, new BeanPropertyRowMapper<>(
					VoyageScheduleDtlBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}
	
	@Override
	public List<VoyageScheduleDtlBean> getVoyagePortList1(List<String> vesselCodes, List<String> serviceCodes) throws Exception {
		List<VoyageScheduleDtlBean> portList = new ArrayList<>();
		try {
			  Map<String, Object> params = new HashMap<>();
		        params.put("vesselList", vesselCodes);
		        
		        params.put("serviceList", serviceCodes);
			
			portList = namedParameterJdbcTemplate.query(ScheduleVoyageQueryUtil.GET_PLAN_PORT_LIST1,  params, new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
	
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@Override
	public VoyageScheduleDtlBean getDistance(String fromPort, String toPort, String serviceCode) throws Exception {
		VoyageScheduleDtlBean dtlBean = new VoyageScheduleDtlBean();
		List<VoyageScheduleDtlBean> rowList = new ArrayList<>();
		try {
			rowList = jdbcTemplate.query(ScheduleVoyageQueryUtil.GET_DISTANCE, new Object[] { fromPort, toPort, serviceCode }, new BeanPropertyRowMapper<>(
					VoyageScheduleDtlBean.class));
			if (rowList.size() > 0) {
				dtlBean = rowList.get(0);
			} else {
				try {
					dtlBean = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.GET_DISTANCE_IN_MASTER, new Object[] { fromPort, toPort,serviceCode },
							new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
				} catch (EmptyResultDataAccessException em) {
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dtlBean;
	}
	
	
	@Override
	public VoyageScheduleDtlBean getDistance1(String fromPort, String toPort,  List<String> serviceCodes) throws Exception {
		VoyageScheduleDtlBean dtlBean = new VoyageScheduleDtlBean();
		List<VoyageScheduleDtlBean> rowList = new ArrayList<>();
		try {
			Map<String, Object> params = new HashMap<>();
	        params.put("fromPort", fromPort);
	        params.put("toPort", toPort);
	        params.put("serviceList", serviceCodes);
			
	        rowList = namedParameterJdbcTemplate.query(
	                ScheduleVoyageQueryUtil.GET_DISTANCE1,params,  new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class) );
	        
			if (rowList.size() > 0) {
				dtlBean = rowList.get(0);
			} else {
				try {
					dtlBean = namedParameterJdbcTemplate.queryForObject(
			                ScheduleVoyageQueryUtil.GET_DISTANCE_IN_MASTER1,  params,    new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
					
				} catch (EmptyResultDataAccessException em) {
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dtlBean;
	}

	@SuppressWarnings("deprecation")
	@Transactional
	@Override
	public synchronized ScheduleVoyageResultBean saveScheduleVoyage(ScheduleVoyageResultBean scheduleVoyageResultBean) throws Exception {

	    ScheduleVoyageResultBean result = new ScheduleVoyageResultBean();
	    String voyageId = "";

	    try {
	        String res = "";
	        VesselScheduleBean vesselScheduleBean = scheduleVoyageResultBean.getVesselScheduleList();
	        List<VoyageScheduleDtlBean> voyageScheduleDtlList = scheduleVoyageResultBean.getVoyageScheduleDtlList();

	        if (vesselScheduleBean.getVesselCode() != "" && vesselScheduleBean.getServiceCode() != "") {

	            int[] vesselTypes = new int[]{Types.VARCHAR, Types.VARCHAR, Types.VARCHAR};
	            Object[] vesselParams = new Object[]{
	                    vesselScheduleBean.getVesselCode(),
	                    vesselScheduleBean.getServiceCode(),
	                    vesselScheduleBean.getRemarks()
	            };

	            int vesselScheduleId = 0;
	            int voyageScheduleId = 0;
	            int portSequence = 1;

	            try {
	                vesselScheduleId = jdbcTemplate.queryForInt(
	                        ScheduleVoyageQueryUtil.CHECK_VESSEL_SCHEDULE,
	                        vesselScheduleBean.getVesselCode(),
	                        vesselScheduleBean.getServiceCode()
	                );
	            } catch (EmptyResultDataAccessException e) {

	                jdbcTemplate.update(ScheduleVoyageQueryUtil.INSERT_VESSEL_SCHEDULE, vesselParams, vesselTypes);
	                Map vesselSchedule = jdbcTemplate.queryForMap(ScheduleVoyageQueryUtil.GET_VESSEL_SCHEDULE_ID);
	                vesselScheduleId = Integer.parseInt(vesselSchedule.get("vessel_schedule_id").toString());

	                UserLog userLog = userlogDao.userLogForInsert(
	                        vesselScheduleBean,
	                        vesselScheduleId + "",
	                        vesselScheduleBean.getUserId()
	                );

	                auditLogDao.auditLogForInsert(vesselScheduleBean, userLog, null);
	            }

	            List<VoyageScheduleDtlBean> portList = new ArrayList<>();
	            int planCount = 0;
	            PlanVoyageResultBean rBean = null;

	            for (VoyageScheduleDtlBean voyageScheduleDtlBean : voyageScheduleDtlList) {

	                if (voyageScheduleDtlBean.getFlag() != null &&
	                        (voyageScheduleDtlBean.getFlag().equalsIgnoreCase("planVoyage")
	                                || voyageScheduleDtlBean.getFlag().equalsIgnoreCase("actualVoyage"))) {

	                    String tempVoyageId = voyageScheduleDtlBean.getVesselCode()
	                            .concat(voyageScheduleDtlBean.getVoyageId())
	                            .replaceAll("\\s+", "");

	                    if (voyageScheduleDtlBean.getFlag().equalsIgnoreCase("planVoyage")) {
	                        planCount++;
	                    }

	                    if (!voyageScheduleDtlBean.getVoyageId().isEmpty() &&
	                            !voyageId.equals(tempVoyageId)) {

	                        if (portList.size() > 0 && planCount > 0) {
	                            rBean = updatePlanVoyage(voyageId, portList);
	                            if (rBean.getMessage() != null) res += rBean.getMessage();
	                            planCount = 1;
	                        }

	                        portSequence = 1;

	                        voyageId = tempVoyageId;
	                        portList = new ArrayList<>();

	                        voyageScheduleDtlBean.setPortSequence(portSequence);
	                        portList.add(voyageScheduleDtlBean);

	                    } else if (voyageId.equals(tempVoyageId)) {

	                        portSequence++;
	                        voyageScheduleDtlBean.setPortSequence(portSequence);
	                        portList.add(voyageScheduleDtlBean);
	                    }

	                } else if (voyageScheduleDtlBean.getFlag() != null &&
	                           voyageScheduleDtlBean.getFlag().equalsIgnoreCase("E")) {
	                    break;
	                }
	            }

	            if (portList.size() > 0 && planCount > 0) {
	                rBean = updatePlanVoyage(voyageId, portList);
	                if (rBean.getMessage() != null) res += rBean.getMessage();
	            }

	            if (!res.isEmpty()) result.setSuccess(true);

	            for (VoyageScheduleDtlBean voyageScheduleDtlBean : voyageScheduleDtlList) {

	                System.out.println(voyageScheduleDtlBean.getFlag());
	                System.out.println(voyageScheduleDtlBean.getVesselCode() + " " +
	                        voyageScheduleDtlBean.getVoyageId() + "---" +
	                        voyageScheduleDtlBean.getStartPort());

	                if (voyageScheduleDtlBean.getFlag() != null &&
	                        voyageScheduleDtlBean.getFlag().equalsIgnoreCase("planVoyage")) {

	                   Integer count= jdbcTemplate.update(
	                            ScheduleVoyageQueryUtil.UPDATE_VOYAGE_SCHEDULE_DTL_RMK,
	                            voyageScheduleDtlBean.getRemark(),
	                            voyageScheduleDtlBean.getPol(),
	                            voyageScheduleDtlBean.isSendmail(),
	                            voyageScheduleDtlBean.getVoyageId(),
	                            voyageScheduleDtlBean.getStartPort(),
	                            voyageScheduleDtlBean.getEndPort(),
	                            voyageScheduleDtlBean.getPortSequence()
	                    );

	                    result.setSuccess(true);
	                }
	                
	                if (voyageScheduleDtlBean.getFlag() != null &&
	                        voyageScheduleDtlBean.getFlag().equalsIgnoreCase("actualVoyage")) {

	                    jdbcTemplate.update(
	                            ScheduleVoyageQueryUtil.UPDATE_VOYAGE_SD_DTL_ActualVoy,
	                            voyageScheduleDtlBean.getRemark(),
	                            voyageScheduleDtlBean.getPol(),
	                            voyageScheduleDtlBean.isSendmail(),
	                            voyageScheduleDtlBean.getVesselCode() + voyageScheduleDtlBean.getVoyageId(),
	                            voyageScheduleDtlBean.getStartPort(),
	                            voyageScheduleDtlBean.getEndPort(),
	                            voyageScheduleDtlBean.getPortSequence()
	                    );

	                    result.setSuccess(true);
	                }

	                if (voyageScheduleDtlBean.getFlag() != null &&
	                        !voyageScheduleDtlBean.getFlag().equalsIgnoreCase("planVoyage") &&
	                        !voyageScheduleDtlBean.getFlag().equalsIgnoreCase("actualVoyage")) {

	                    // FIXED — Always use per-row vessel code
	                    String tempVoyageId = null;

	                    if (voyageScheduleDtlBean.getVoyageId() != null &&
	                            !voyageScheduleDtlBean.getVoyageId().isEmpty()) {

	                        tempVoyageId = voyageScheduleDtlBean.getVesselCode()
	                                .concat(voyageScheduleDtlBean.getVoyageId())
	                                .replaceAll("\\s+", "");
	                    }

	                    if (tempVoyageId != null && !voyageId.equals(tempVoyageId)) {
	                        voyageId = tempVoyageId;
	                        portSequence = 1;
	                    }

	                    VoyageScheduleDtlBean voyVslSchDtlBean = null;

	                    try {
	                        voyVslSchDtlBean = jdbcTemplate.queryForObject(
	                                ScheduleVoyageQueryUtil.CHECK_VOYAGE_VESSEL_SCHEDULE_ID,
	                                new Object[]{voyageId.trim()},
	                                new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class)
	                        );
	                    } catch (EmptyResultDataAccessException ex) {}

	                    if (voyageScheduleDtlBean.getFlag().equalsIgnoreCase("E")) {

	                        if (voyVslSchDtlBean != null &&
	                                voyVslSchDtlBean.getVesselScheduleId() != null &&
	                                Integer.parseInt(voyVslSchDtlBean.getVesselScheduleId()) !=
	                                        Integer.parseInt(voyageScheduleDtlBean.getVesselVoyageScheduleId())) {

	                            throw new CustomException(
	                                    voyageId + " Voyage already exists for the service " +
	                                            voyVslSchDtlBean.getServiceCode());
	                        }

	                        VoyageScheduleBean prevVoyageBean = jdbcTemplate.queryForObject(
	                                ScheduleVoyageQueryUtil.SELECT_VSL_VOYAGE_SCH_BY_ID,
	                                new Object[]{Integer.parseInt(voyageScheduleDtlBean.getVesselVoyageScheduleId())},
	                                new BeanPropertyRowMapper<>(VoyageScheduleBean.class)
	                        );

	                        jdbcTemplate.update(
	                                ScheduleVoyageQueryUtil.UPDATE_VOYAGE_SCHEDULE,
	                                voyageId.trim(),
	                                Integer.parseInt(voyageScheduleDtlBean.getVesselVoyageScheduleId())
	                        );

	                        VoyageScheduleBean newVoyageBean = new VoyageScheduleBean();
	                        newVoyageBean.setVoyageId(voyageId.trim());

	                        UserLog userLog = userlogDao.userLogForUpdate(
	                                prevVoyageBean,
	                                newVoyageBean,
	                                voyageScheduleDtlBean.getVesselVoyageScheduleDtlId(),
	                                vesselScheduleBean.getUserId()
	                        );

	                        auditLogDao.auditLogForUpdate(prevVoyageBean, newVoyageBean, userLog, null);

	                        updateVoyageScheduleDetail(
	                                Integer.parseInt(voyageScheduleDtlBean.getVesselVoyageScheduleDtlId()),
	                                voyageScheduleDtlBean,
	                                portSequence,
	                                vesselScheduleBean.getUserId()
	                        );

	                        result.setSuccess(true);
	                        portSequence++;

	                    } else {

	                        if (!voyageId.isEmpty() &&
	                                voyageScheduleDtlBean.getStartPort() != null &&
	                                !voyageScheduleDtlBean.getStartPort().isEmpty() &&
	                                voyageScheduleDtlBean.getEta() != null &&
	                                !voyageScheduleDtlBean.getEta().isEmpty()) {

	                            Object[] voyageParams = new Object[]{vesselScheduleId, voyageId.trim()};
	                            int[] voyageTypes = new int[]{Types.INTEGER, Types.VARCHAR};

	                            try {
	                                voyageScheduleId = jdbcTemplate.queryForInt(
	                                        ScheduleVoyageQueryUtil.CHECK_VOYAGE_SCHEDULE_ID,
	                                        voyageParams,
	                                        voyageTypes
	                                );

	                                if (voyVslSchDtlBean != null &&
	                                        voyVslSchDtlBean.getVesselScheduleId() != null &&
	                                        Integer.parseInt(voyVslSchDtlBean.getVesselScheduleId()) != voyageScheduleId) {

	                                    throw new CustomException(
	                                            voyageId + " Voyage already exists for the service " +
	                                                    voyVslSchDtlBean.getServiceCode());
	                                }

	                            } catch (EmptyResultDataAccessException ex) {

	                                if (voyVslSchDtlBean != null &&
	                                        voyVslSchDtlBean.getVesselScheduleId() != null &&
	                                        Integer.parseInt(voyVslSchDtlBean.getVesselScheduleId()) != 0) {

	                                    throw new CustomException(
	                                            voyageId + " Voyage already exists for the service " +
	                                                    voyVslSchDtlBean.getServiceCode());
	                                }

	                                jdbcTemplate.update(
	                                        ScheduleVoyageQueryUtil.INSERT_VOYAGE_SCHEDULE,
	                                        voyageParams,
	                                        voyageTypes
	                                );

	                                Map voyageSchedule = jdbcTemplate.queryForMap(
	                                        ScheduleVoyageQueryUtil.GET_VOYAGE_SCHEDULE_ID
	                                );

	                                voyageScheduleId = Integer.parseInt(
	                                        voyageSchedule.get("vsl_voyage_schedule_id").toString());

	                                VoyageScheduleBean voyageBean = new VoyageScheduleBean();
	                                voyageBean.setVesselScheduleId(vesselScheduleId + "");
	                                voyageBean.setVoyageId(voyageId.trim());

	                                UserLog userLog = userlogDao.userLogForInsert(
	                                        voyageBean, voyageScheduleId + "", vesselScheduleBean.getUserId());
	                                auditLogDao.auditLogForInsert(voyageBean, userLog, null);
	                            }

	                            insertVoyageScheduleDetail(
	                                    voyageScheduleId,
	                                    voyageScheduleDtlBean,
	                                    portSequence,
	                                    vesselScheduleBean.getUserId()
	                            );

	                            portSequence++;
	                            result.setSuccess(true);
	                        }
	                    }
	                }
	            }

	        }

	        result.setMessage(res);

	    } catch (Exception e) {

	        e.printStackTrace();
	        result.setSuccess(false);
	        TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

	        if (e.getMessage() != null && e.getMessage().contains("SIMA.UK_VSLVOYSCHID_PRTSEQ")) {
	            result.setMessage(" Because of wrong port sequence occured .");

	        } else if (e.getMessage() != null && e.getMessage().contains("vsl_voyage_schedule_id_port_sequenc_key")) {
	            result.setMessage(voyageId + " Voyage already exist .");

	        } else {
	            result.setMessage(e.getMessage());
	        }
	    }

	    return result;
	}


	public void insertVoyageScheduleDetail(int voyageScheduleId, VoyageScheduleDtlBean objVoyageSchedule, int portSequence, String userId) {
		String voyageScheduleDtlId = "";
		String isHide = "";
		if (objVoyageSchedule.getStartPort() != null && !objVoyageSchedule.getStartPort().isEmpty() && objVoyageSchedule.getEta() != null && !objVoyageSchedule.getEta().isEmpty()) {
			if (objVoyageSchedule.isHidePort()) {
				isHide = "Y";
			} else {
				isHide = "N";
			}
			int[] vesselTypes = new int[] { Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER,
					Types.INTEGER, Types.FLOAT, Types.FLOAT, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.DOUBLE, Types.VARCHAR, Types.BOOLEAN };
			Object[] vesselDtlParams = new Object[] { voyageScheduleId, objVoyageSchedule.getPol().trim(),objVoyageSchedule.getStartPort().trim(), portSequence, objVoyageSchedule.getRotationNo(),
					objVoyageSchedule.getEta(), objVoyageSchedule.getRemark(), Integer.parseInt(checkEmptyStringToZero(objVoyageSchedule.getBerthingHour())),
					Integer.parseInt(checkEmptyStringToZero(objVoyageSchedule.getBerthingMin())), Integer.parseInt(checkEmptyStringToZero(objVoyageSchedule.getPortHour())),
					Integer.parseInt(checkEmptyStringToZero(objVoyageSchedule.getPortMin())), Float.parseFloat(checkEmptyStringToZero(objVoyageSchedule.getDistance())),
					Float.parseFloat(checkEmptyStringToZero(objVoyageSchedule.getSpeed())), Float.parseFloat(checkEmptyStringToZero(objVoyageSchedule.getSteamingHour())),
					Integer.parseInt(checkEmptyStringToZero(objVoyageSchedule.getSteamingMin())), objVoyageSchedule.getEndPort(), isHide, objVoyageSchedule.getOutValue(),
					objVoyageSchedule.getZoneValue(), objVoyageSchedule.getLeg(),objVoyageSchedule.isSendmail() };
			Map voyageSchedule = jdbcTemplate.queryForMap(ScheduleVoyageQueryUtil.GET_VOYAGE_SCHEDULE_DTL_ID);
			voyageScheduleDtlId = voyageSchedule.get("vsl_voyage_schedule_dtl_id").toString();
			jdbcTemplate.update(ScheduleVoyageQueryUtil.INSERT_VOYAGE_SCHEDULE_DTL, vesselDtlParams, vesselTypes);
			VoyageScheduleDtlBean dtlBean = objVoyageSchedule;
			dtlBean.setVesselVoyageScheduleId(voyageScheduleId + "");
			UserLog userLog = userlogDao.userLogForInsert(dtlBean, voyageScheduleDtlId + "", userId);
			auditLogDao.auditLogForInsert(dtlBean, userLog, null);
		}
	}

	public void updateVoyageScheduleDetail(int vesselVoyageScheduleDtlId, VoyageScheduleDtlBean objVoyageSchedule, int portSequence, String userId) {
	    String isHide = "";
	    if (objVoyageSchedule.getStartPort() != null && !objVoyageSchedule.getStartPort().isEmpty() && objVoyageSchedule.getEta() != null && !objVoyageSchedule.getEta().isEmpty()
	            && objVoyageSchedule.getEtb() != null && !objVoyageSchedule.getEtb().isEmpty() && objVoyageSchedule.getEts() != null && !objVoyageSchedule.getEts().isEmpty()) {
	        if (objVoyageSchedule.isHidePort()) {
	            isHide = "Y";
	        } else {
	            isHide = "N";
	        }
	        VoyageScheduleDtlBean prevVoyageDtlBean = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.SELECT_VSL_VOYAGE_SCH_DTL_BY_ID,
	                new Object[] { vesselVoyageScheduleDtlId }, new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
	        if (prevVoyageDtlBean.getHidePortFlag().equalsIgnoreCase("Y")) {
	            prevVoyageDtlBean.setHidePort(true);
	        } else {
	            prevVoyageDtlBean.setHidePort(false);
	        }
	        
	        int[] vesselTypes = new int[] { Types.VARCHAR,Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.FLOAT, Types.FLOAT,
	                Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.DOUBLE, Types.VARCHAR, Types.BOOLEAN, Types.INTEGER };
	        
	     
	        Object[] vesselDtlParams = new Object[] { objVoyageSchedule.getPol(),objVoyageSchedule.getStartPort(), portSequence, objVoyageSchedule.getEta(),
	                Integer.parseInt(objVoyageSchedule.getBerthingHour()), Integer.parseInt(objVoyageSchedule.getBerthingMin()), Integer.parseInt(objVoyageSchedule.getPortHour()),
	                Integer.parseInt(objVoyageSchedule.getPortMin()), Float.parseFloat(objVoyageSchedule.getDistance()), Float.parseFloat(objVoyageSchedule.getSpeed()),
	                (int) Double.parseDouble(objVoyageSchedule.getSteamingHour()), Integer.parseInt(objVoyageSchedule.getSteamingMin()), objVoyageSchedule.getEndPort(),
	                objVoyageSchedule.getRotationNo(), objVoyageSchedule.getRemark(), isHide, objVoyageSchedule.getOutValue(), objVoyageSchedule.getZoneValue(),
	                objVoyageSchedule.getLeg(), objVoyageSchedule.isSendmail(), vesselVoyageScheduleDtlId };
	        
	        jdbcTemplate.update(ScheduleVoyageQueryUtil.UPDATE_VOYAGE_SCHEDULE_DTL, vesselDtlParams, vesselTypes);

	        // FOR LOG
	        VoyageScheduleDtlBean newVoyageDtlBean = objVoyageSchedule;
	        newVoyageDtlBean.setVoyageId(objVoyageSchedule.getVesselCode().concat(objVoyageSchedule.getVoyageId().trim()));
	        UserLog userLog = userlogDao.userLogForUpdate(prevVoyageDtlBean, newVoyageDtlBean, vesselVoyageScheduleDtlId + "", userId);
	        auditLogDao.auditLogForUpdate(prevVoyageDtlBean, newVoyageDtlBean, userLog, null);
	    }
	}

	public void updatePlanVoyage(VoyageScheduleDtlBean objVoyageSchedule, String userId) {
		objVoyageSchedule.setVoyageId(objVoyageSchedule.getVesselCode().concat(objVoyageSchedule.getVoyageId().trim()));
		if (objVoyageSchedule.getStartPort() != null && !objVoyageSchedule.getStartPort().isEmpty() && objVoyageSchedule.getEta() != null && !objVoyageSchedule.getEta().isEmpty()
				&& objVoyageSchedule.getEtb() != null && !objVoyageSchedule.getEtb().isEmpty() && objVoyageSchedule.getEts() != null && !objVoyageSchedule.getEts().isEmpty()) {
			VoyageScheduleDtlBean prevVoyageDtlBean = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.SELECT_PLAN_VOYAGE, new Object[] { objVoyageSchedule.getVoyageId(),
					objVoyageSchedule.getPortSequence() }, new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
			Map<String, Object> planmap = new HashMap<>();
			planmap.put("startport", objVoyageSchedule.getStartPort());
			planmap.put("pol", objVoyageSchedule.getPol());
			planmap.put("eta", objVoyageSchedule.getEta());
			if (objVoyageSchedule.getBerthingHour() == null) {
				objVoyageSchedule.setBerthingHour("0");
			}
			planmap.put("berthhour", Integer.parseInt(objVoyageSchedule.getBerthingHour()));
			if (objVoyageSchedule.getBerthingMin() == null) {
				objVoyageSchedule.setBerthingMin("0");
			}
			planmap.put("berthmin", Integer.parseInt(objVoyageSchedule.getBerthingMin()));
			if (objVoyageSchedule.getPortHour() == null) {
				objVoyageSchedule.setPortHour("0");
			}
			planmap.put("porthour", Integer.parseInt(objVoyageSchedule.getPortHour()));
			if (objVoyageSchedule.getPortMin() == null) {
				objVoyageSchedule.setPortMin("0");
			}
			planmap.put("portmin", Integer.parseInt(objVoyageSchedule.getPortMin()));
			planmap.put("speed", Float.parseFloat(objVoyageSchedule.getSpeed()));
			planmap.put("steamhour", parseIntegerValue(objVoyageSchedule.getSteamingHour()));
			planmap.put("steammin", Integer.parseInt(objVoyageSchedule.getSteamingMin()));
			planmap.put("endport", objVoyageSchedule.getEndPort());
			planmap.put("rotationno", objVoyageSchedule.getRotationNo());
			planmap.put("outvalue", objVoyageSchedule.getOutValue());
			planmap.put("zone", objVoyageSchedule.getZoneValue());
			planmap.put("legdesc", objVoyageSchedule.getLeg());
			planmap.put("voyageid", objVoyageSchedule.getVoyageId());
			planmap.put("portseq", objVoyageSchedule.getPortSequence());
			namedParameterJdbcTemplate.update(ScheduleVoyageQueryUtil.UPDATE_PLAN_VOYAGE, planmap);

			// FOR LOG
			VoyageScheduleDtlBean newVoyageDtlBean = objVoyageSchedule;
			newVoyageDtlBean.setPortStayContHour(prevVoyageDtlBean.getPortStayContHour());
			newVoyageDtlBean.setSteamingContHour(prevVoyageDtlBean.getSteamingContHour());
			UserLog userLog = userlogDao.userLogForUpdate(prevVoyageDtlBean, newVoyageDtlBean, newVoyageDtlBean.getVoyageId() + " " + newVoyageDtlBean.getPortSequence(), userId);
			auditLogDao.auditLogForUpdate(prevVoyageDtlBean, newVoyageDtlBean, userLog, null);
			
//			String idCopy = objVoyageSchedule.getVoyageId();
//			new Thread(new Runnable() {
//				@Override
//				public void run() {
//					gfsvoyageintegrationDAO.getVoyageSyncDetails(idCopy, "Schedule Plan Voyage Update");
//				}
//			}).start();
		}
	}

	public void updatePlanVoyageHeader(VoyageScheduleDtlBean objVoyageSchedule, String userId, String method) {
		try {
		if (objVoyageSchedule.getStartPort() != null && !objVoyageSchedule.getStartPort().isEmpty() && objVoyageSchedule.getEta() != null && !objVoyageSchedule.getEta().isEmpty()
				&& objVoyageSchedule.getEtb() != null && !objVoyageSchedule.getEtb().isEmpty() && objVoyageSchedule.getEts() != null && !objVoyageSchedule.getEts().isEmpty()) {

			VoyageBean prevVoyageBean = new VoyageBean();
			
			prevVoyageBean = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.SELECT_PLAN_VOYAGE_HDR , new Object[] { objVoyageSchedule.getVoyageId(), objVoyageSchedule.getVoyageId() }, new BeanPropertyRowMapper<>(VoyageBean.class));
			
			Map<String, Object> planmap = new HashMap<>();
			String eta = "";
			String ets = "";
			if (method.equals("A")) {
				eta = objVoyageSchedule.getEta();
				planmap.put("eta", eta);
				planmap.put("voyageid", objVoyageSchedule.getVoyageId());
				namedParameterJdbcTemplate.update(ScheduleVoyageQueryUtil.UPDATE_PLAN_VOYAGE_HDR_Sch_Strt_Dt, planmap);				
			} else if (method.equals("B")) {
				ets = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.calculate_ets, new Object[] { objVoyageSchedule.getEta(),Integer.parseInt(objVoyageSchedule.getBerthingHour()),
						Integer.parseInt(objVoyageSchedule.getPortHour()), parseIntegerValue(objVoyageSchedule.getSteamingHour()), objVoyageSchedule.getOutValue(), Integer.parseInt(objVoyageSchedule.getBerthingMin()), Integer.parseInt(objVoyageSchedule.getPortMin()), Integer.parseInt(objVoyageSchedule.getSteamingMin()) }, String.class);
				planmap.put("eta", ets);
				planmap.put("voyageid", objVoyageSchedule.getVoyageId());
				namedParameterJdbcTemplate.update(ScheduleVoyageQueryUtil.UPDATE_PLAN_VOYAGE_HDR_Sch_End_Dt, planmap);
			}

			// FOR LOG
			VoyageBean newVoyageDtlBean = new VoyageBean();
			newVoyageDtlBean.setSchStartDate(eta);
			newVoyageDtlBean.setSchEndDate(ets);
			UserLog userLog = userlogDao.userLogForUpdate(prevVoyageBean, newVoyageDtlBean, objVoyageSchedule.getVoyageId(), userId);
			auditLogDao.auditLogForUpdate(prevVoyageBean, newVoyageDtlBean, userLog, null);
		}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	
	/////////////////CYCLELIST/////////////////
	@Override
	public List<SelectivityBean> getCycleList(String serviceList) {
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
	            ScheduleVoyageQueryUtil.GET_CYCLES_WITH_DATES,
	            new Object[] { serviceList }
	        );

	        List<SelectivityBean> cycleList = new ArrayList<>();

	        for (Map<String, Object> row : rows) {
	            SelectivityBean bean = new SelectivityBean();
	            bean.setId(String.valueOf(row.get("id")));
	            bean.setText(String.valueOf(row.get("text")));
	            cycleList.add(bean);
	        }

	        return cycleList;

	    } catch (Exception e) {
	        throw new RuntimeException("Error fetching cycle list", e);
	    }
	}
	/////////////////CYCLELIST/////////////////

	
	@Override
	public List<VoyageScheduleDtlBean> getVoyageScheduleDtlList(String vesselCode, String serviceCode, List<VoyageScheduleDtlBean> portList, String speed, int actualVoyageLength,
			String lastActualVoyageId, String lastActualEts, String flag, String actulaVoyageIds) throws Exception {
		// lastActualEts = "";
		List<VoyageScheduleDtlBean> voyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> tempVoyageScheduleDtlList = new ArrayList<>();
		Map<Integer, VoyageScheduleDtlBean> portCodeMap = new TreeMap<>();
		Map<Integer, VoyageScheduleDtlBean> tempPortCodeMap = new TreeMap<>();
		List<VoyageScheduleDtlBean> actualvoyagePortList = new ArrayList<>();
		DecimalFormat voyageFormat = new DecimalFormat("0000");
		String voyageCode = "";
		int index = 0;
		int voyageIndex = 1;
		speed = "14";
		try {
			int rowIndex = 1;
			String actualVoyagePrefix = "";
			String actualVoyageStr = "";
			String sql = ScheduleVoyageQueryUtil.GET_SCHEDULE_DTL;
			// sql+=(flag.equals("V"))?" limit 5) ":" limit 2) ";
			if (!actulaVoyageIds.isEmpty()) {
				sql += " and voyage_id not in (" + actulaVoyageIds + ") ";
			}
			sql += " AND SERVICE_CODE='" + serviceCode.trim() + "' and voyage_id not in (select voyage_id from voyage v where v.VESSEL_id ='" + vesselCode.trim()
					+ "' and v.sector_id ='" + serviceCode.trim() + "')";
			sql += " order by eta::timestamp,cast(regexp_replace(substring(voyage_id,position('-' in voyage_id)+1), '[^\\d]', '', 'g') as int), vvsd.port_sequence " + ") t1 ";
			/*
			 * + "where t1.voyageId not in " +
			 * "(select voyage_id from voyage where vessel_id ='"
			 * +vesselCode.trim
			 * ()+"' and sector_id ='"+serviceCode.trim()+"' and " +
			 * "voyage_id not in " +
			 * "(select v.voyage_id from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id  where vessel_id ='"
			 * +vesselCode.trim()+"' and sector_id ='"+serviceCode.trim()+
			 * "' order by created_date desc limit 1))";
			 */
			System.out.println(sql);
			voyageScheduleDtlList = jdbcTemplate.query(sql, new Object[] { vesselCode.trim(), serviceCode.trim(), vesselCode.trim(), serviceCode.trim(), vesselCode.trim(),
					serviceCode.trim() }, new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
			System.out.print(sql);
			for (VoyageScheduleDtlBean obj : portList) {
				portCodeMap.put(obj.getPortSequence(), obj);
			}

			if (voyageScheduleDtlList.size() > 0) {
				tempVoyageScheduleDtlList.addAll(voyageScheduleDtlList);
			} else {
				rowIndex = actualVoyageLength + 1;
				for (int count = 0; count < 2; count++) {
					if (!lastActualVoyageId.isEmpty()) {
						int voyageNumber = Integer.parseInt(lastActualVoyageId.replaceAll("[^0-9]", ""));
						actualVoyagePrefix = lastActualVoyageId.substring(0, lastActualVoyageId.indexOf(lastActualVoyageId.replaceAll("[^0-9]", "")));
						voyageNumber++;
						// actualVoyageStr = voyageFormat.format(voyageNumber);
						actualVoyageStr = Strings.padStart(voyageNumber + "",
								lastActualVoyageId.length() - (lastActualVoyageId.indexOf(lastActualVoyageId.replaceAll("[^0-9]", ""))), '0');
						lastActualVoyageId = actualVoyagePrefix.concat(actualVoyageStr);
					}
					if (lastActualVoyageId.isEmpty()) {
						lastActualVoyageId = "0001";
					}
					for (Integer portId : portCodeMap.keySet()) {
						VoyageScheduleDtlBean remainingDtlBean = new VoyageScheduleDtlBean();
						VoyageScheduleDtlBean portListBean = new VoyageScheduleDtlBean();
						portListBean = portCodeMap.get(portId);
						remainingDtlBean.setStartPort(portListBean.getStartPort());
						remainingDtlBean.setPol(portListBean.getPol());
						remainingDtlBean.setEndPort(portListBean.getEndPort());
						if (portListBean.getDistance() != null)
							remainingDtlBean.setDistance(portListBean.getDistance());
						else
							remainingDtlBean.setDistance("0");
						remainingDtlBean.setVesselCode(vesselCode.trim().concat("-"));
						remainingDtlBean.setVoyageId(lastActualVoyageId);
						remainingDtlBean.setSpeed(portListBean.getSpeed().trim());
						remainingDtlBean.setBerthingHour(portListBean.getBerthingHour());
						remainingDtlBean.setBerthingMin(portListBean.getBerthingMin());
						remainingDtlBean.setPortHour(portListBean.getPortHour());
						remainingDtlBean.setPortMin(portListBean.getPortMin());
						remainingDtlBean.setOutValue(portListBean.getOutValue());
						remainingDtlBean.setZoneValue(portListBean.getZoneValue());
						remainingDtlBean.setLeg(portListBean.getLeg());
						remainingDtlBean.setVoyageStatus("Pending");
						remainingDtlBean.setFlag("S");
						if (lastActualEts != null && !lastActualEts.isEmpty()) {
							remainingDtlBean.setEta(lastActualEts);
							remainingDtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(E" + rowIndex + ",'MINUTES',G" + rowIndex + "),'HOURS',F" + rowIndex + "))");
							remainingDtlBean.setEts("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(H" + rowIndex + ",'MINUTES',J" + rowIndex + "),'HOURS',I" + rowIndex + "))");
						}else{
							SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");
							Date date = new Date();
							System.out.println(format.format(date));
							remainingDtlBean.setEta(format.format(date));
							remainingDtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(E" + rowIndex + ",'MINUTES',G" + rowIndex + "),'HOURS',F" + rowIndex + "))");
							remainingDtlBean.setEts("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(H" + rowIndex + ",'MINUTES',J" + rowIndex + "),'HOURS',I" + rowIndex + "))");
						}
						/* ETA Calculation */
						SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm");
						if (lastActualEts != null && !lastActualEts.isEmpty()) {
							Date d = df.parse(lastActualEts);
							Calendar cal = Calendar.getInstance();
							cal.setTime(d);
							cal.add(Calendar.HOUR_OF_DAY, Integer.parseInt(remainingDtlBean.getBerthingHour()));
							cal.add(Calendar.MINUTE, Integer.parseInt(remainingDtlBean.getBerthingMin()));
							cal.add(Calendar.HOUR_OF_DAY, Integer.parseInt(remainingDtlBean.getPortHour()));
							cal.add(Calendar.MINUTE, Integer.parseInt(remainingDtlBean.getPortMin()));
							String ets = df.format(cal.getTime());
							if (!remainingDtlBean.getSpeed().equals("0")) {
								cal.add(Calendar.HOUR_OF_DAY, Math.round(Float.parseFloat(remainingDtlBean.getDistance()) / Float.parseFloat(remainingDtlBean.getSpeed())));
								cal.add(Calendar.MINUTE, Math.round(Float.parseFloat(remainingDtlBean.getDistance()) % Float.parseFloat(remainingDtlBean.getSpeed())));
							}
							lastActualEts = df.format(cal.getTime());
						}
						if (portListBean.getSteamingHour() != null && portListBean.getSteamingMin() != null) {
							remainingDtlBean.setSteamingHour(portListBean.getSteamingHour());
							remainingDtlBean.setSteamingMin(portListBean.getSteamingMin());

						} else if (!remainingDtlBean.getSpeed().equals("0") && !remainingDtlBean.getSpeed().equals("0.00")) {
							remainingDtlBean.setSteamingHour("=STEAMHOUR(M" + rowIndex + ",N" + rowIndex + ")");
							remainingDtlBean.setSteamingMin("=STEAMMIN(M" + rowIndex + ",N" + rowIndex + ")");
						} else {
							remainingDtlBean.setSteamingHour("=QUOTIENT(0,1)");
							remainingDtlBean.setSteamingMin("=MOD(0,1)");
						}
						remainingDtlBean.setVoyageIdentity("V" + voyageIndex);
						if (remainingDtlBean.getVesselCode() == null || remainingDtlBean.getVesselCode().isEmpty()) {
							remainingDtlBean.setVesselCode(vesselCode.trim().concat("-"));
						}
						tempVoyageScheduleDtlList.add(remainingDtlBean);
						rowIndex++;
					}
					voyageIndex++;
				}

				// tempVoyageScheduleDtlList.addAll(tempVoyageScheduleDtlList);
				rowIndex = 1;
			}
			String lastEta = "";
			String lastDistance = "";
			String lastSpeed = "";
			if (actualVoyageLength > 0)
				rowIndex = actualVoyageLength + 1;
			for (VoyageScheduleDtlBean dtlBean : voyageScheduleDtlList) {
				dtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(E" + rowIndex + ",'MINUTES',G" + rowIndex + "),'HOURS',F" + rowIndex + "))");
				dtlBean.setEts("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(H" + rowIndex + ",'MINUTES',J" + rowIndex + "),'HOURS',I" + rowIndex + "))");
				rowIndex++;
				// String distance = getDistance(dtlBean.getStartPort(),
				// dtlBean.getEndPort());
				if (dtlBean.getDistance() != null && !dtlBean.getDistance().isEmpty())
					dtlBean.setDistance(dtlBean.getDistance());
				else
					dtlBean.setDistance("0");
				SimpleDateFormat sformat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
				SimpleDateFormat etaFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				Date eta = sformat.parse(dtlBean.getEta());
				dtlBean.setEta(etaFormat.format(eta));
				lastEta = dtlBean.getEta();
				lastDistance = dtlBean.getDistance();
				lastSpeed = dtlBean.getSpeed();
				String voyageId = dtlBean.getVoyageId();
				dtlBean.setVoyageId(voyageId.substring(voyageId.indexOf("-") + 1, voyageId.length()).trim());
				dtlBean.setFlag("E");
				dtlBean.setVesselCode(dtlBean.getVesselCode().trim().concat("-"));
				if (dtlBean.getApprovedBy() != null) {
					dtlBean.setVoyageStatus("Approved");
				} else {
					dtlBean.setVoyageStatus("Pending");
				}
				if (dtlBean.getPublishedBy() != null) {
					dtlBean.setVoyageStatus("Published");
				}
				if (dtlBean.getHidePortFlag().equalsIgnoreCase("Y")) {
					dtlBean.setHidePort(true);
				} else {
					dtlBean.setHidePort(false);
				}

				index++;
			}

			if (index == 1) {
				for (VoyageScheduleDtlBean obj : portList) {
					portCodeMap.put(obj.getPortSequence(), obj);
				}
				int voyageNum = Integer.parseInt(voyageCode.replaceAll("[^0-9]", ""));
				voyageNum++;
				String voyageStr = voyageFormat.format(voyageNum);
				String voyagePrefix = voyageCode.substring(0, voyageCode.indexOf(voyageCode.replaceAll("[^0-9]", "")));
				for (Integer portId : portCodeMap.keySet()) {
					VoyageScheduleDtlBean remainingDtlBean = new VoyageScheduleDtlBean();
					VoyageScheduleDtlBean portListBean = new VoyageScheduleDtlBean();
					portListBean = portCodeMap.get(portId);
					remainingDtlBean.setStartPort(portListBean.getStartPort());
					remainingDtlBean.setEndPort(portListBean.getEndPort());
					// String distance =
					// getDistance(remainingDtlBean.getStartPort(),
					// remainingDtlBean.getEndPort());
					if (portListBean.getDistance() != null)
						remainingDtlBean.setDistance(portListBean.getDistance());
					else
						remainingDtlBean.setDistance("0");
					remainingDtlBean.setVesselCode(vesselCode.trim().concat("-"));
					remainingDtlBean.setVoyageId(voyagePrefix.concat(voyageStr));
					remainingDtlBean.setSpeed(portListBean.getSpeed().trim());
					remainingDtlBean.setBerthingHour(portListBean.getBerthingHour());
					remainingDtlBean.setBerthingMin(portListBean.getBerthingMin());
					remainingDtlBean.setPortHour(portListBean.getPortHour());
					remainingDtlBean.setPortMin(portListBean.getPortMin());
					remainingDtlBean.setOutValue(portListBean.getOutValue());
					remainingDtlBean.setZoneValue(portListBean.getZoneValue());
					remainingDtlBean.setLeg(portListBean.getLeg());
					remainingDtlBean.setFlag("S");
					remainingDtlBean.setVoyageStatus("Pending");

					if (portListBean.getSteamingHour() != null && portListBean.getSteamingMin() != null) {
						remainingDtlBean.setSteamingHour(portListBean.getSteamingHour());
						remainingDtlBean.setSteamingMin(portListBean.getSteamingMin());

					} else if (!remainingDtlBean.getSpeed().equals("0")) {
						remainingDtlBean.setSteamingHour("=STEAMHOUR(M" + rowIndex + ",N" + rowIndex + ")");
						remainingDtlBean.setSteamingMin("=STEAMMIN(M" + rowIndex + ",N" + rowIndex + ")");
					} else {
						remainingDtlBean.setSteamingHour("=QUOTIENT(0,1)");
						remainingDtlBean.setSteamingMin("=MOD(0,1)");
					}
					tempVoyageScheduleDtlList.add(remainingDtlBean);
					rowIndex++;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return tempVoyageScheduleDtlList;
	}
	
	
	@Override
	public List<VoyageScheduleDtlBean> getVoyageScheduleDtlList1(List<String> vesselCode,List<String> serviceCode , List<VoyageScheduleDtlBean> portList, String speed, int actualVoyageLength,
			String lastActualVoyageId, String lastActualEts, String flag, String actulaVoyageIds) throws Exception {
		// lastActualEts = "";
		List<VoyageScheduleDtlBean> voyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> tempVoyageScheduleDtlList = new ArrayList<>();
		Map<Integer, VoyageScheduleDtlBean> portCodeMap = new TreeMap<>();
		Map<Integer, VoyageScheduleDtlBean> tempPortCodeMap = new TreeMap<>();
		List<VoyageScheduleDtlBean> actualvoyagePortList = new ArrayList<>();
		DecimalFormat voyageFormat = new DecimalFormat("0000");
		String voyageCode = "";
		int index = 0;
		int voyageIndex = 1;
		speed = "14";
	try {
		  Map<String, Object> params = new HashMap<>();
		   
		    params.put("serviceList", serviceCode);
		    params.put("vesselList", vesselCode);	  
			
			int rowIndex = 1;
			String actualVoyagePrefix = "";
			String actualVoyageStr = "";
			String sql = ScheduleVoyageQueryUtil.GET_SCHEDULE_DTL1;
			
//
//			sql += "     ORDER BY \r\n" + 
//					"   cvm.cycle asc,"
//					+ " CASE \r\n" + 
//					"         WHEN sv.vesselCode = 'KRTA' THEN 1 \r\n" + 
//					"         WHEN sv.vesselCode = 'MARI' THEN 2 \r\n" + 
//					"         WHEN sv.vesselCode = 'GFMQ' THEN 3 \r\n" + 
//					"         WHEN sv.vesselCode = 'FOJA' THEN 4 \r\n" + 
//					"         ELSE 5 \r\n" + 
//					"       END, \r\n" + 
//					"       sv.voyageId ASC";
		
			
			voyageScheduleDtlList = namedParameterJdbcTemplate.query( sql, params,
			        new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
			System.out.print(sql);
			for (VoyageScheduleDtlBean obj : portList) {
				portCodeMap.put(obj.getPortSequence(), obj);
			}

			if (voyageScheduleDtlList.size() > 0) {
				tempVoyageScheduleDtlList.addAll(voyageScheduleDtlList);
			} 

			String lastEta = "";
			String lastDistance = "";
			String lastSpeed = "";
			if (actualVoyageLength > 0)
				rowIndex = actualVoyageLength + 1;
			for (VoyageScheduleDtlBean dtlBean : voyageScheduleDtlList) {
//				dtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D" + rowIndex + ",'MINUTES',F" + rowIndex + "),'HOURS',E" + rowIndex + "))");
//				dtlBean.setEts("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(G" + rowIndex + ",'MINUTES',I" + rowIndex + "),'HOURS',H" + rowIndex + "))");
				rowIndex++;
				// String distance = getDistance(dtlBean.getStartPort(),
				// dtlBean.getEndPort());
				if (dtlBean.getDistance() != null && !dtlBean.getDistance().isEmpty())
					dtlBean.setDistance(dtlBean.getDistance());
				else
					dtlBean.setDistance("0");
				SimpleDateFormat sformat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
				SimpleDateFormat etaFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				Date eta = sformat.parse(dtlBean.getEta());
				Date etb = sformat.parse(dtlBean.getEtb());
				Date ets = sformat.parse(dtlBean.getEts());
				dtlBean.setEta(etaFormat.format(eta));
				dtlBean.setEtb(etaFormat.format(etb));
				dtlBean.setEts(etaFormat.format(ets));
				lastEta = dtlBean.getEta();
				lastDistance = dtlBean.getDistance();
				lastSpeed = dtlBean.getSpeed();
				String voyageId = dtlBean.getVoyageId();
				dtlBean.setVoyageId(voyageId.substring(voyageId.indexOf("-") + 1, voyageId.length()).trim());
				dtlBean.setFlag("E");
				dtlBean.setVesselCode(dtlBean.getVesselCode().trim().concat("-"));
				if (dtlBean.getApprovedBy() != null) {
					dtlBean.setVoyageStatus("Approved");
				} else {
					dtlBean.setVoyageStatus("Pending");
				}
				if (dtlBean.getPublishedBy() != null) {
					dtlBean.setVoyageStatus("Published");
				}
//				if (dtlBean.getHidePortFlag().equalsIgnoreCase("Y")) {
//					dtlBean.setHidePort(true);
//				} else {
//					dtlBean.setHidePort(false);
//				}

				index++;
			}

			if (index == 1) {
				for (VoyageScheduleDtlBean obj : portList) {
					portCodeMap.put(obj.getPortSequence(), obj);
				}
				int voyageNum = Integer.parseInt(voyageCode.replaceAll("[^0-9]", ""));
				voyageNum++;
				String voyageStr = voyageFormat.format(voyageNum);
				String voyagePrefix = voyageCode.substring(0, voyageCode.indexOf(voyageCode.replaceAll("[^0-9]", "")));
				
				for (String vessel : vesselCode) {
				for (Integer portId : portCodeMap.keySet()) {
					VoyageScheduleDtlBean remainingDtlBean = new VoyageScheduleDtlBean();
					VoyageScheduleDtlBean portListBean = new VoyageScheduleDtlBean();
					portListBean = portCodeMap.get(portId);
					remainingDtlBean.setStartPort(portListBean.getStartPort());
					remainingDtlBean.setEndPort(portListBean.getEndPort());
					// String distance =
					// getDistance(remainingDtlBean.getStartPort(),
					// remainingDtlBean.getEndPort());
					if (portListBean.getDistance() != null)
						remainingDtlBean.setDistance(portListBean.getDistance());
					else
						remainingDtlBean.setDistance("0");
					remainingDtlBean.setVesselCode(vessel.trim().concat("-"));
					remainingDtlBean.setVoyageId(voyagePrefix.concat(voyageStr));
					remainingDtlBean.setSpeed(portListBean.getSpeed().trim());
					remainingDtlBean.setBerthingHour(portListBean.getBerthingHour());
					remainingDtlBean.setBerthingMin(portListBean.getBerthingMin());
					remainingDtlBean.setPortHour(portListBean.getPortHour());
					remainingDtlBean.setPortMin(portListBean.getPortMin());
					remainingDtlBean.setOutValue(portListBean.getOutValue());
					remainingDtlBean.setZoneValue(portListBean.getZoneValue());
					remainingDtlBean.setLeg(portListBean.getLeg());
					remainingDtlBean.setFlag("S");
					remainingDtlBean.setVoyageStatus("Pending");

					if (portListBean.getSteamingHour() != null && portListBean.getSteamingMin() != null) {
						remainingDtlBean.setSteamingHour(portListBean.getSteamingHour());
						remainingDtlBean.setSteamingMin(portListBean.getSteamingMin());

					} else if (!remainingDtlBean.getSpeed().equals("0")) {
						remainingDtlBean.setSteamingHour("=STEAMHOUR(L" + rowIndex + ",M" + rowIndex + ")");
						remainingDtlBean.setSteamingMin("=STEAMMIN(L" + rowIndex + ",M" + rowIndex + ")");
					} else {
						remainingDtlBean.setSteamingHour("=QUOTIENT(0,1)");
						remainingDtlBean.setSteamingMin("=MOD(0,1)");
					}
					tempVoyageScheduleDtlList.add(remainingDtlBean);
					rowIndex++;
				}
				
			}
			
			}

	//}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tempVoyageScheduleDtlList;
	}
	

	@Override
	public List<VoyageScheduleDtlBean> getIMRbasedSchedule(List<String> vesselCode,List<String> serviceCode , List<String> cycleList, List<VoyageScheduleDtlBean> portList, String speed, int actualVoyageLength,
			String lastActualVoyageId, String lastActualEts, String flag, String actulaVoyageIds) throws Exception {
		// lastActualEts = "";
		List<VoyageScheduleDtlBean> voyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> tempVoyageScheduleDtlList = new ArrayList<>();
		Map<Integer, VoyageScheduleDtlBean> portCodeMap = new TreeMap<>();
		Map<Integer, VoyageScheduleDtlBean> tempPortCodeMap = new TreeMap<>();
		List<VoyageScheduleDtlBean> actualvoyagePortList = new ArrayList<>();
		DecimalFormat voyageFormat = new DecimalFormat("0000");
		String voyageCode = "";
		int index = 0;
		int voyageIndex = 1;
		speed = "14";
	try {
		
		String lvesselOrder = String.join(",", vesselCode);
		  Map<String, Object> params = new HashMap<>();
		   
		    params.put("serviceList", serviceCode);
		    params.put("vesselList", vesselCode);
		    params.put("cycleList", cycleList);
		    params.put("vesselOrder", lvesselOrder);
	
			int rowIndex = 1;
			String actualVoyagePrefix = "";
			String actualVoyageStr = "";
			String sql = ScheduleVoyageQueryUtil.getIMRbasedSchedule;
		
			
			voyageScheduleDtlList = namedParameterJdbcTemplate.query( sql, params,
			        new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
			System.out.print(sql);
			for (VoyageScheduleDtlBean obj : portList) {
				portCodeMap.put(obj.getPortSequence(), obj);
			}

			if (voyageScheduleDtlList.size() > 0) {
				tempVoyageScheduleDtlList.addAll(voyageScheduleDtlList);
			} 

			String lastEta = "";
			String lastDistance = "";
			String lastSpeed = "";
			if (actualVoyageLength > 0)
				rowIndex = actualVoyageLength + 1;
			for (VoyageScheduleDtlBean dtlBean : voyageScheduleDtlList) {
//				dtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D" + rowIndex + ",'MINUTES',F" + rowIndex + "),'HOURS',E" + rowIndex + "))");
//				dtlBean.setEts("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(G" + rowIndex + ",'MINUTES',I" + rowIndex + "),'HOURS',H" + rowIndex + "))");
				rowIndex++;
				// String distance = getDistance(dtlBean.getStartPort(),
				// dtlBean.getEndPort());
				if (dtlBean.getDistance() != null && !dtlBean.getDistance().isEmpty())
					dtlBean.setDistance(dtlBean.getDistance());
				else
					dtlBean.setDistance("0");
				SimpleDateFormat sformat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
				SimpleDateFormat etaFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				Date eta = sformat.parse(dtlBean.getEta());
				Date etb = sformat.parse(dtlBean.getEtb());
				Date ets = sformat.parse(dtlBean.getEts());
				dtlBean.setEta(etaFormat.format(eta));
				dtlBean.setEtb(etaFormat.format(etb));
				dtlBean.setEts(etaFormat.format(ets));
				lastEta = dtlBean.getEta();
				lastDistance = dtlBean.getDistance();
				lastSpeed = dtlBean.getSpeed();
				String voyageId = dtlBean.getVoyageId();
				dtlBean.setVoyageId(voyageId.substring(voyageId.indexOf("-") + 1, voyageId.length()).trim());
				dtlBean.setFlag("E");
				dtlBean.setVesselCode(dtlBean.getVesselCode().trim().concat("-"));
				if (dtlBean.getApprovedBy() != null) {
					dtlBean.setVoyageStatus("Approved");
				} else {
					dtlBean.setVoyageStatus("Pending");
				}
				if (dtlBean.getPublishedBy() != null) {
					dtlBean.setVoyageStatus("Published");
				}
//				if (dtlBean.getHidePortFlag().equalsIgnoreCase("Y")) {
//					dtlBean.setHidePort(true);
//				} else {
//					dtlBean.setHidePort(false);
//				}

				index++;
			}

			if (index == 1) {
				for (VoyageScheduleDtlBean obj : portList) {
					portCodeMap.put(obj.getPortSequence(), obj);
				}
				int voyageNum = Integer.parseInt(voyageCode.replaceAll("[^0-9]", ""));
				voyageNum++;
				String voyageStr = voyageFormat.format(voyageNum);
				String voyagePrefix = voyageCode.substring(0, voyageCode.indexOf(voyageCode.replaceAll("[^0-9]", "")));
				
				for (String vessel : vesselCode) {
				for (Integer portId : portCodeMap.keySet()) {
					VoyageScheduleDtlBean remainingDtlBean = new VoyageScheduleDtlBean();
					VoyageScheduleDtlBean portListBean = new VoyageScheduleDtlBean();
					portListBean = portCodeMap.get(portId);
					remainingDtlBean.setStartPort(portListBean.getStartPort());
					remainingDtlBean.setEndPort(portListBean.getEndPort());
					// String distance =
					// getDistance(remainingDtlBean.getStartPort(),
					// remainingDtlBean.getEndPort());
					if (portListBean.getDistance() != null)
						remainingDtlBean.setDistance(portListBean.getDistance());
					else
						remainingDtlBean.setDistance("0");
					remainingDtlBean.setVesselCode(vessel.trim().concat("-"));
					remainingDtlBean.setVoyageId(voyagePrefix.concat(voyageStr));
					remainingDtlBean.setSpeed(portListBean.getSpeed().trim());
					remainingDtlBean.setBerthingHour(portListBean.getBerthingHour());
					remainingDtlBean.setBerthingMin(portListBean.getBerthingMin());
					remainingDtlBean.setPortHour(portListBean.getPortHour());
					remainingDtlBean.setPortMin(portListBean.getPortMin());
					remainingDtlBean.setOutValue(portListBean.getOutValue());
					remainingDtlBean.setZoneValue(portListBean.getZoneValue());
					remainingDtlBean.setLeg(portListBean.getLeg());
					remainingDtlBean.setFlag("S");
					remainingDtlBean.setVoyageStatus("Pending");

					if (portListBean.getSteamingHour() != null && portListBean.getSteamingMin() != null) {
						remainingDtlBean.setSteamingHour(portListBean.getSteamingHour());
						remainingDtlBean.setSteamingMin(portListBean.getSteamingMin());

					} else if (!remainingDtlBean.getSpeed().equals("0")) {
						remainingDtlBean.setSteamingHour("=STEAMHOUR(L" + rowIndex + ",M" + rowIndex + ")");
						remainingDtlBean.setSteamingMin("=STEAMMIN(L" + rowIndex + ",M" + rowIndex + ")");
					} else {
						remainingDtlBean.setSteamingHour("=QUOTIENT(0,1)");
						remainingDtlBean.setSteamingMin("=MOD(0,1)");
					}
					tempVoyageScheduleDtlList.add(remainingDtlBean);
					rowIndex++;
				}
				
			}
			
			}

	//}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tempVoyageScheduleDtlList;
	}
	

	@Override
	public List<VoyageScheduleDtlBean> getVoyageScheduleDtlListNonImr(List<String> vesselCode,List<String> serviceCode , List<VoyageScheduleDtlBean> portList, String speed, int actualVoyageLength,
			String lastActualVoyageId, String lastActualEts, String flag, String actulaVoyageIds) throws Exception {
		

		// lastActualEts = "";
		List<VoyageScheduleDtlBean> voyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> tempVoyageScheduleDtlList = new ArrayList<>();
		Map<Integer, VoyageScheduleDtlBean> portCodeMap = new TreeMap<>();
		Map<Integer, VoyageScheduleDtlBean> tempPortCodeMap = new TreeMap<>();
		List<VoyageScheduleDtlBean> actualvoyagePortList = new ArrayList<>();
		DecimalFormat voyageFormat = new DecimalFormat("0000");
		String voyageCode = "";
		int index = 0;
		int voyageIndex = 1;
		speed = "14";
	try {
		  Map<String, Object> params = new HashMap<>();
		   
		    params.put("serviceList", serviceCode);
		    params.put("vesselList", vesselCode);

		    List<String> filteredVessels = namedParameterJdbcTemplate.queryForList(ScheduleVoyageQueryUtil.mappingSql, params, String.class);
		
		for (String vesselNo : filteredVessels) {
		  
			 params.put("vessel", vesselNo);
			int rowIndex = 1;
			String actualVoyagePrefix = "";
			String actualVoyageStr = "";
			String sql = ScheduleVoyageQueryUtil.GET_SCHEDULE_DTL1NonIMR;
			// sql+=(flag.equals("V"))?" limit 5) ":" limit 2) ";
			if (!actulaVoyageIds.isEmpty()) {
				sql += " and voyage_id not in (" + actulaVoyageIds + ") ";
			}
			sql += " AND SERVICE_CODE IN (:serviceList) ";

			sql += " order by eta::timestamp,cast(regexp_replace(substring(voyage_id,position('-' in voyage_id)+1), '[^\\d]', '', 'g') as int), vvsd.port_sequence " + ") t1 ";
		
			
			voyageScheduleDtlList = namedParameterJdbcTemplate.query( sql, params,
			        new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
			System.out.print(sql);
			for (VoyageScheduleDtlBean obj : portList) {
				portCodeMap.put(obj.getPortSequence(), obj);
			}

			if (voyageScheduleDtlList.size() > 0) {
				tempVoyageScheduleDtlList.addAll(voyageScheduleDtlList);
			} else {
				rowIndex = actualVoyageLength + 1;
				for (int count = 0; count < 2; count++) {
					if (!lastActualVoyageId.isEmpty()) {
						int voyageNumber = Integer.parseInt(lastActualVoyageId.replaceAll("[^0-9]", ""));
						actualVoyagePrefix = lastActualVoyageId.substring(0, lastActualVoyageId.indexOf(lastActualVoyageId.replaceAll("[^0-9]", "")));
						voyageNumber++;
						// actualVoyageStr = voyageFormat.format(voyageNumber);
						actualVoyageStr = Strings.padStart(voyageNumber + "",
								lastActualVoyageId.length() - (lastActualVoyageId.indexOf(lastActualVoyageId.replaceAll("[^0-9]", ""))), '0');
						lastActualVoyageId = actualVoyagePrefix.concat(actualVoyageStr);
					}
					if (lastActualVoyageId.isEmpty()) {
						lastActualVoyageId = "0001";
					}
					
			
					for (Integer portId : portCodeMap.keySet()) {
						VoyageScheduleDtlBean remainingDtlBean = new VoyageScheduleDtlBean();
						VoyageScheduleDtlBean portListBean = new VoyageScheduleDtlBean();
						portListBean = portCodeMap.get(portId);
						remainingDtlBean.setStartPort(portListBean.getStartPort());
						remainingDtlBean.setEndPort(portListBean.getEndPort());
						if (portListBean.getDistance() != null)
							remainingDtlBean.setDistance(portListBean.getDistance());
						else
							remainingDtlBean.setDistance("0");
						remainingDtlBean.setVesselCode(portListBean.getVesselCode().trim());
						remainingDtlBean.setServiceCode(portListBean.getServiceCode().trim());
						remainingDtlBean.setVoyageId(lastActualVoyageId);
						remainingDtlBean.setSpeed(portListBean.getSpeed().trim());
						remainingDtlBean.setBerthingHour(portListBean.getBerthingHour());
						remainingDtlBean.setBerthingMin(portListBean.getBerthingMin());
						remainingDtlBean.setPortHour(portListBean.getPortHour());
						remainingDtlBean.setPortMin(portListBean.getPortMin());
						remainingDtlBean.setOutValue(portListBean.getOutValue());
						remainingDtlBean.setZoneValue(portListBean.getZoneValue());
						remainingDtlBean.setLeg(portListBean.getLeg());
						remainingDtlBean.setVoyageStatus("Pending");
						remainingDtlBean.setFlag("S");
						if (lastActualEts != null && !lastActualEts.isEmpty()) {
							remainingDtlBean.setEta(lastActualEts);
							remainingDtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D" + rowIndex + ",'MINUTES',F" + rowIndex + "),'HOURS',E" + rowIndex + "))");
							remainingDtlBean.setEts("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(G" + rowIndex + ",'MINUTES',I" + rowIndex + "),'HOURS',H" + rowIndex + "))");
						}else{
							SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");
							Date date = new Date();
							System.out.println(format.format(date));
							remainingDtlBean.setEta(format.format(date));
							remainingDtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D" + rowIndex + ",'MINUTES',F" + rowIndex + "),'HOURS',E" + rowIndex + "))");
							remainingDtlBean.setEts("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(G" + rowIndex + ",'MINUTES',I" + rowIndex + "),'HOURS',H" + rowIndex + "))");
						}
						/* ETA Calculation */
						SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm");
						if (lastActualEts != null && !lastActualEts.isEmpty()) {
							Date d = df.parse(lastActualEts);
							Calendar cal = Calendar.getInstance();
							cal.setTime(d);
							cal.add(Calendar.HOUR_OF_DAY, Integer.parseInt(remainingDtlBean.getBerthingHour()));
							cal.add(Calendar.MINUTE, Integer.parseInt(remainingDtlBean.getBerthingMin()));
							cal.add(Calendar.HOUR_OF_DAY, Integer.parseInt(remainingDtlBean.getPortHour()));
							cal.add(Calendar.MINUTE, Integer.parseInt(remainingDtlBean.getPortMin()));
							String ets = df.format(cal.getTime());
							if (!remainingDtlBean.getSpeed().equals("0")) {
								cal.add(Calendar.HOUR_OF_DAY, Math.round(Float.parseFloat(remainingDtlBean.getDistance()) / Float.parseFloat(remainingDtlBean.getSpeed())));
								cal.add(Calendar.MINUTE, Math.round(Float.parseFloat(remainingDtlBean.getDistance()) % Float.parseFloat(remainingDtlBean.getSpeed())));
							}
							lastActualEts = df.format(cal.getTime());
						}
						if (portListBean.getSteamingHour() != null && portListBean.getSteamingMin() != null) {
							remainingDtlBean.setSteamingHour(portListBean.getSteamingHour());
							remainingDtlBean.setSteamingMin(portListBean.getSteamingMin());

						} else if (!remainingDtlBean.getSpeed().equals("0") && !remainingDtlBean.getSpeed().equals("0.00")) {
							remainingDtlBean.setSteamingHour("=STEAMHOUR(L" + rowIndex + ",M" + rowIndex + ")");
							remainingDtlBean.setSteamingMin("=STEAMMIN(L" + rowIndex + ",M" + rowIndex + ")");
						} else {
							remainingDtlBean.setSteamingHour("=QUOTIENT(0,1)");
							remainingDtlBean.setSteamingMin("=MOD(0,1)");
						}
						remainingDtlBean.setVoyageIdentity("V" + voyageIndex);
						if (remainingDtlBean.getVesselCode() == null || remainingDtlBean.getVesselCode().isEmpty()) {
							remainingDtlBean.setVesselCode(vesselNo.trim().concat("-"));
						}
						tempVoyageScheduleDtlList.add(remainingDtlBean);
						rowIndex++;
					}
					
				
					voyageIndex++;
				}

				// tempVoyageScheduleDtlList.addAll(tempVoyageScheduleDtlList);
				rowIndex = 1;
			}
			String lastEta = "";
			String lastDistance = "";
			String lastSpeed = "";
			if (actualVoyageLength > 0)
				rowIndex = actualVoyageLength + 1;
			for (VoyageScheduleDtlBean dtlBean : voyageScheduleDtlList) {
				dtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D" + rowIndex + ",'MINUTES',F" + rowIndex + "),'HOURS',E" + rowIndex + "))");
				dtlBean.setEts("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(G" + rowIndex + ",'MINUTES',I" + rowIndex + "),'HOURS',H" + rowIndex + "))");
				rowIndex++;
				// String distance = getDistance(dtlBean.getStartPort(),
				// dtlBean.getEndPort());
				if (dtlBean.getDistance() != null && !dtlBean.getDistance().isEmpty())
					dtlBean.setDistance(dtlBean.getDistance());
				else
					dtlBean.setDistance("0");
				SimpleDateFormat sformat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
				SimpleDateFormat etaFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				Date eta = sformat.parse(dtlBean.getEta());
				dtlBean.setEta(etaFormat.format(eta));
				lastEta = dtlBean.getEta();
				lastDistance = dtlBean.getDistance();
				lastSpeed = dtlBean.getSpeed();
				String voyageId = dtlBean.getVoyageId();
				dtlBean.setVoyageId(voyageId.substring(voyageId.indexOf("-") + 1, voyageId.length()).trim());
				dtlBean.setFlag("E");
				dtlBean.setVesselCode(dtlBean.getVesselCode().trim().concat("-"));
				if (dtlBean.getApprovedBy() != null) {
					dtlBean.setVoyageStatus("Approved");
				} else {
					dtlBean.setVoyageStatus("Pending");
				}
				if (dtlBean.getPublishedBy() != null) {
					dtlBean.setVoyageStatus("Published");
				}
				if (dtlBean.getHidePortFlag().equalsIgnoreCase("Y")) {
					dtlBean.setHidePort(true);
				} else {
					dtlBean.setHidePort(false);
				}

				index++;
			}

			if (index == 1) {
				for (VoyageScheduleDtlBean obj : portList) {
					portCodeMap.put(obj.getPortSequence(), obj);
				}
				int voyageNum = Integer.parseInt(voyageCode.replaceAll("[^0-9]", ""));
				voyageNum++;
				String voyageStr = voyageFormat.format(voyageNum);
				String voyagePrefix = voyageCode.substring(0, voyageCode.indexOf(voyageCode.replaceAll("[^0-9]", "")));
				
				for (String vessel : vesselCode) {
				for (Integer portId : portCodeMap.keySet()) {
					VoyageScheduleDtlBean remainingDtlBean = new VoyageScheduleDtlBean();
					VoyageScheduleDtlBean portListBean = new VoyageScheduleDtlBean();
					portListBean = portCodeMap.get(portId);
					remainingDtlBean.setStartPort(portListBean.getStartPort());
					remainingDtlBean.setEndPort(portListBean.getEndPort());
					// String distance =
					// getDistance(remainingDtlBean.getStartPort(),
					// remainingDtlBean.getEndPort());
					if (portListBean.getDistance() != null)
						remainingDtlBean.setDistance(portListBean.getDistance());
					else
						remainingDtlBean.setDistance("0");
					remainingDtlBean.setVesselCode(vessel.trim().concat("-"));
					remainingDtlBean.setVoyageId(voyagePrefix.concat(voyageStr));
					remainingDtlBean.setSpeed(portListBean.getSpeed().trim());
					remainingDtlBean.setBerthingHour(portListBean.getBerthingHour());
					remainingDtlBean.setBerthingMin(portListBean.getBerthingMin());
					remainingDtlBean.setPortHour(portListBean.getPortHour());
					remainingDtlBean.setPortMin(portListBean.getPortMin());
					remainingDtlBean.setOutValue(portListBean.getOutValue());
					remainingDtlBean.setZoneValue(portListBean.getZoneValue());
					remainingDtlBean.setLeg(portListBean.getLeg());
					remainingDtlBean.setFlag("S");
					remainingDtlBean.setVoyageStatus("Pending");

					if (portListBean.getSteamingHour() != null && portListBean.getSteamingMin() != null) {
						remainingDtlBean.setSteamingHour(portListBean.getSteamingHour());
						remainingDtlBean.setSteamingMin(portListBean.getSteamingMin());

					} else if (!remainingDtlBean.getSpeed().equals("0")) {
						remainingDtlBean.setSteamingHour("=STEAMHOUR(L" + rowIndex + ",M" + rowIndex + ")");
						remainingDtlBean.setSteamingMin("=STEAMMIN(L" + rowIndex + ",M" + rowIndex + ")");
					} else {
						remainingDtlBean.setSteamingHour("=QUOTIENT(0,1)");
						remainingDtlBean.setSteamingMin("=MOD(0,1)");
					}
					tempVoyageScheduleDtlList.add(remainingDtlBean);
					rowIndex++;
				}
				
			}
			
			}

	}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tempVoyageScheduleDtlList;
		
	}


	@SuppressWarnings({ "deprecation", "unused" })
	@Override
	public boolean deleteVoyage(VoyageScheduleDtlBean voyageScheduleDtlBean, String userId) {
		boolean result = false;
		int vesselScheduleDtlCount = 0;
		int voyageScheduleCount = 0;

		try {
			int voyCount = 0;
			voyCount = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.GET_VOYAGE_COUNT, new Object[] { voyageScheduleDtlBean.getVoyageId() ,voyageScheduleDtlBean.getVoyageId()  }, Integer.class);
			if(voyCount==0){
				if (voyageScheduleDtlBean.getVesselVoyageScheduleDtlId() != null && !voyageScheduleDtlBean.getVesselVoyageScheduleDtlId().isEmpty()) {
					jdbcTemplate.update(ScheduleVoyageQueryUtil.DELETE_VSL_VOYAGE_SCHEDULE_DTL, Integer.parseInt(voyageScheduleDtlBean.getVesselVoyageScheduleDtlId()));
					// FOR LOG
					VoyageScheduleDtlBean dtlBean = voyageScheduleDtlBean;
					dtlBean.setVoyageId((voyageScheduleDtlBean.getVesselCode().concat(voyageScheduleDtlBean.getVoyageId())));
					UserLog userLog = userlogDao.userLogForDelete(dtlBean, voyageScheduleDtlBean.getVesselVoyageScheduleDtlId(), userId);
					auditLogDao.auditLogForDelete(dtlBean, userLog, null);
				}
				vesselScheduleDtlCount = jdbcTemplate.queryForInt(ScheduleVoyageQueryUtil.CHECK_VOYAGE_FOR_DELETE, Integer.parseInt(voyageScheduleDtlBean.getVesselVoyageScheduleId()));
				if (vesselScheduleDtlCount == 0 && !voyageScheduleDtlBean.getVesselVoyageScheduleId().isEmpty() && voyageScheduleDtlBean.getVesselVoyageScheduleId() != null) {
					VoyageScheduleBean voyageBean = new VoyageScheduleBean();
					voyageBean.setVesselScheduleId(voyageScheduleDtlBean.getVesselScheduleId() + "");
					voyageBean.setVoyageId(voyageScheduleDtlBean.getVoyageId());
					jdbcTemplate.update(ScheduleVoyageQueryUtil.DELETE_VSL_VOYAGE_SCHEDULE, Integer.parseInt(voyageScheduleDtlBean.getVesselVoyageScheduleId()));
					// FOR LOG
					UserLog userLog = userlogDao.userLogForDelete(voyageBean, voyageScheduleDtlBean.getVesselVoyageScheduleId(), userId);
					auditLogDao.auditLogForDelete(voyageBean, userLog, null);
				}
				BigInteger scheduleId = new BigInteger(voyageScheduleDtlBean.getVesselScheduleId());
				voyageScheduleCount = jdbcTemplate.queryForInt(ScheduleVoyageQueryUtil.CHECK_VESSEL_FOR_DELETE, Integer.parseInt(voyageScheduleDtlBean.getVesselScheduleId()));
				if (voyageScheduleCount == 0 && !voyageScheduleDtlBean.getVesselVoyageScheduleId().isEmpty() && voyageScheduleDtlBean.getVesselVoyageScheduleId() != null) {
					VesselScheduleBean vesselBean = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.SELECT_VESSEL_SCHEDULE,
							new Object[] { Integer.parseInt(voyageScheduleDtlBean.getVesselScheduleId()) }, new BeanPropertyRowMapper<>(VesselScheduleBean.class));
					jdbcTemplate.update(ScheduleVoyageQueryUtil.DELETE_VESSEL_SCHEDULE, Integer.parseInt(voyageScheduleDtlBean.getVesselScheduleId()));
					// FOR LOG
					UserLog userLog = userlogDao.userLogForDelete(vesselBean, voyageScheduleDtlBean.getVesselScheduleId(), userId);
					auditLogDao.auditLogForDelete(vesselBean, userLog, null);
				}
				result = true;
			}else{
				result = false;
			}
		} catch (Exception e) {
			result = false;
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public boolean deleteVoyageByVoyageId(String voyageIds,String service,String userId) {
		boolean result = false;
		try {
			String[] voyages = voyageIds.split(",");
			for (String voyageId : voyages) {
				int voyCount = 0;
				voyCount = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.GET_VOYAGE_COUNT, new Object[] { voyageId ,voyageId  }, Integer.class);
				if(voyCount==0){
					jdbcTemplate.update(ScheduleVoyageQueryUtil.DELETE_VSL_VOYAGE_SCHEDULE_DTL_BY_VOYAGEID, voyageId,service);
					jdbcTemplate.update(ScheduleVoyageQueryUtil.DELETE_VSL_VOYAGE_SCHEDULE_BY_VOYAGEID, voyageId,service);					
				}
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<VoyageScheduleDtlBean> getActualVoyageDtlList(String vessel_code, String service_code, String flag) throws Exception {
		List<VoyageScheduleDtlBean> actualVoyageDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> actualvoyagePortList = new ArrayList<>();
		List<VoyageScheduleDtlBean> resActualVoyageDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> tempActualVoyageDtlList = new ArrayList<>();
		int rowIndex = 1;
		String vesselCode = vessel_code.trim();
		String serviceCode = service_code.trim();
		String voyageCode = "";
		int voyageCount = 0;
		try {
			String prevAndCrntVoyages = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.GET_PRE_CURRENT_VOYAGES, new Object[] { vesselCode.trim(), serviceCode.trim(),
					vesselCode.trim(), serviceCode.trim(), vesselCode.trim(), serviceCode.trim() }, String.class);
			// String
			// prevAndCrntVoyages=jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.VOYAGES,
			// String.class);
			String actualQry = ScheduleVoyageQueryUtil.GET_VOYAGE_DTL_PORT(prevAndCrntVoyages);
			// actualQry+=(flag.equals("V"))?" limit 5) ":" limit 2) ";
			actualvoyagePortList = jdbcTemplate.query(actualQry, new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));

			for (VoyageScheduleDtlBean portBean : actualvoyagePortList) {
				if (!portBean.getVoyageId().equals(voyageCode)) {
					voyageCode = portBean.getVoyageId();
					voyageCount++;
				}
				/* if (voyageCount < 3) { */
				Object[] params = new Object[] { portBean.getVoyageId(), portBean.getVoyageId(), serviceCode.trim(), portBean.getPortSequence() + "" };
				actualVoyageDtlList = jdbcTemplate.query(ScheduleVoyageQueryUtil.GET_ACTUAL_VOYAGE_DTL, params, new BeanPropertyRowMapper<>(
						VoyageScheduleDtlBean.class));
				for (VoyageScheduleDtlBean voyageDtlBean : actualVoyageDtlList) {
					if (voyageDtlBean.getStartPort().equals(portBean.getStartPort())) {
						voyageDtlBean.setEts(portBean.getEts());
						String dateEta = voyageDtlBean.getEta();
						String dateEtb = voyageDtlBean.getEtb();
						String dateEts = voyageDtlBean.getEts();

						SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");
						Date dEta = null;
						Date dEtb = null;
						Date dEts = null;
						try {
							dEta = format.parse(dateEta);
							dEtb = format.parse(dateEtb);
							dEts = format.parse(dateEts);
							long portDiff = dEts.getTime() - dEtb.getTime();
							long portMins = portDiff / (60 * 1000) % 60;
							long portHours = portDiff / (60 * 60 * 1000) % 24;
							long portDays = portDiff / (24 * 60 * 60 * 1000);
							long totportHours = portDays * 24 + portHours;
							voyageDtlBean.setPortHour(totportHours + "");
							voyageDtlBean.setPortMin(portMins + "");

							long berthDiff = dEtb.getTime() - dEta.getTime();
							long berthMins = berthDiff / (60 * 1000) % 60;
							long berthHours = berthDiff / (60 * 60 * 1000) % 24;
							long berthDays = berthDiff / (24 * 60 * 60 * 1000);
							long totBerthHours = berthDays * 24 + berthHours;
							voyageDtlBean.setBerthingHour(totBerthHours + "");
							voyageDtlBean.setBerthingMin(berthMins + "");
						} catch (Exception e) {
							e.printStackTrace();
						}
						// voyageDtlBean.setRemark(portBean.getRemark());
						voyageDtlBean.setVoyageId(portBean.getVoyageId());
						voyageDtlBean.setVesselCode(portBean.getVesselCode());
						VoyageScheduleDtlBean distanceBean = getDistance(voyageDtlBean.getStartPort(), voyageDtlBean.getEndPort(), service_code);
						if (distanceBean.getDistance() != null && !distanceBean.getDistance().isEmpty())
							voyageDtlBean.setDistance(distanceBean.getDistance());
						else
							voyageDtlBean.setDistance("0");
						resActualVoyageDtlList.add(voyageDtlBean);
					}

				}
				/* } */
			}

			for (int index = resActualVoyageDtlList.size() - 1; index >= 0; index--) {
				VoyageScheduleDtlBean dtlBean = new VoyageScheduleDtlBean();
				dtlBean = resActualVoyageDtlList.get(index);

				String voyageId = dtlBean.getVoyageId();
				dtlBean.setVoyageId(voyageId.substring(voyageId.indexOf("-") + 1, voyageId.length()).trim());
				dtlBean.setFlag("actualVoyage");
				dtlBean.setVoyageFlag("actualVoyage");
				dtlBean.setVesselCode(dtlBean.getVesselCode() + "-");
				if (dtlBean.getSpeed().equals("0") || dtlBean.getSpeed().equals("0.00") || dtlBean.getSpeed().equals("0.0")) {
					dtlBean.setSteamingHour("=QUOTIENT(0,1)");
					dtlBean.setSteamingMin("=MOD(0,1)");
				} else {
					dtlBean.setSteamingHour("=STEAMHOUR(M" + rowIndex + ",N" + rowIndex + ")");
					dtlBean.setSteamingMin("=STEAMMIN(M" + rowIndex + ",N" + rowIndex + ")");
				}
				// dtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D"
				// + rowIndex + ",'MINUTES',F" + rowIndex + "),'HOURS',E" +
				// rowIndex
				// + "))");

				rowIndex++;
				resActualVoyageDtlList.set(index, dtlBean);
				tempActualVoyageDtlList.add(resActualVoyageDtlList.get(index));
			}
			String lastVoyage = null;
			if (tempActualVoyageDtlList.size() > 0) {
				lastVoyage = tempActualVoyageDtlList.get(tempActualVoyageDtlList.size() - 1).getVesselCode().trim()
						+ tempActualVoyageDtlList.get(tempActualVoyageDtlList.size() - 1).getVoyageId();
			}
			List<VoyageScheduleDtlBean> planVoyageList = new ArrayList<>();
			List<VoyageScheduleDtlBean> lastVoyagePlanList = jdbcTemplate.query(ScheduleVoyageQueryUtil.getPlanLastVoyageDtl(prevAndCrntVoyages, lastVoyage),
					new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
			if (lastVoyagePlanList != null && lastVoyagePlanList.size() > 0) {
				planVoyageList.addAll(lastVoyagePlanList);
			}
			List<VoyageScheduleDtlBean> otherPlanList = jdbcTemplate.query(ScheduleVoyageQueryUtil.getPlanVoyageDtl(prevAndCrntVoyages, lastVoyage, service_code),
					new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
			if (otherPlanList != null && otherPlanList.size() > 0) {
				planVoyageList.addAll(otherPlanList);
			}
			for (VoyageScheduleDtlBean dtlBean : planVoyageList) {
				dtlBean.setVoyageId(dtlBean.getVoyageId().replace(dtlBean.getVesselCode().trim(), ""));
				if (dtlBean.getSpeed().equals("0") || dtlBean.getSpeed().equals("0.00") || dtlBean.getSpeed().equals("0.0")) {
					dtlBean.setSteamingHour("=QUOTIENT(0,1)");
					dtlBean.setSteamingMin("=MOD(0,1)");
				} else {
					dtlBean.setSteamingHour("=STEAMHOUR(M" + rowIndex + ",N" + rowIndex + ")");
					dtlBean.setSteamingMin("=STEAMMIN(M" + rowIndex + ",N" + rowIndex + ")");
				}
				dtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(E" + rowIndex + ",'MINUTES',G" + rowIndex + "),'HOURS',F" + rowIndex + "))");
				// dtlBean.setEts("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(G"
				// + rowIndex + ",'MINUTES',I" + rowIndex + "),'HOURS',H" +
				// rowIndex
				// + "))");
				dtlBean.setFlag("planVoyage");
				dtlBean.setVoyageFlag("planVoyage");
				rowIndex++;
			}
			tempActualVoyageDtlList.addAll(planVoyageList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return tempActualVoyageDtlList;
	}
	
	
	
	
	@Override
	public List<VoyageScheduleDtlBean> getActualVoyageDtlList1(List<String> vessel_code,List<String> service_code ,String flag) throws Exception {
		List<VoyageScheduleDtlBean> actualVoyageDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> actualvoyagePortList = new ArrayList<>();
		List<VoyageScheduleDtlBean> resActualVoyageDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> tempActualVoyageDtlList = new ArrayList<>();
		int rowIndex = 1;

		String voyageCode = "";
		int voyageCount = 0;
		try {
			
			Map<String, Object> params = new HashMap<>();
			params.put("vesselList", vessel_code);     
			params.put("serviceList", service_code); 
			
			
			String prevAndCrntVoyages = namedParameterJdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.GET_PRE_CURRENT_VOYAGES1,params , String.class);
			// String
			// prevAndCrntVoyages=jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.VOYAGES,
			// String.class);
			String actualQry = ScheduleVoyageQueryUtil.GET_VOYAGE_DTL_PORT(prevAndCrntVoyages);
			// actualQry+=(flag.equals("V"))?" limit 5) ":" limit 2) ";
			actualvoyagePortList = jdbcTemplate.query(actualQry, new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));

			for (VoyageScheduleDtlBean portBean : actualvoyagePortList) {
				if (!portBean.getVoyageId().equals(voyageCode)) {
					voyageCode = portBean.getVoyageId();
					voyageCount++;
				}
				/* if (voyageCount < 3) { */
				Map<String, Object> params2 = new HashMap<>();
				params2.put("voyageId1", portBean.getVoyageId());
				params2.put("voyageId2", portBean.getVoyageId());
				params2.put("serviceList", service_code);  
				params2.put("portSeq", portBean.getPortSequence());

				actualVoyageDtlList = namedParameterJdbcTemplate.query(
				    ScheduleVoyageQueryUtil.GET_ACTUAL_VOYAGE_DTL1,
				    params2,
				    new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class)
				);
				for (VoyageScheduleDtlBean voyageDtlBean : actualVoyageDtlList) {
					if (voyageDtlBean.getStartPort().equals(portBean.getStartPort())) {
						voyageDtlBean.setEts(portBean.getEts());
						String dateEta = voyageDtlBean.getEta();
						String dateEtb = voyageDtlBean.getEtb();
						String dateEts = voyageDtlBean.getEts();

						SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");
						Date dEta = null;
						Date dEtb = null;
						Date dEts = null;
						try {
							dEta = format.parse(dateEta);
							dEtb = format.parse(dateEtb);
							dEts = format.parse(dateEts);
							long portDiff = dEts.getTime() - dEtb.getTime();
							long portMins = portDiff / (60 * 1000) % 60;
							long portHours = portDiff / (60 * 60 * 1000) % 24;
							long portDays = portDiff / (24 * 60 * 60 * 1000);
							long totportHours = portDays * 24 + portHours;
							voyageDtlBean.setPortHour(totportHours + "");
							voyageDtlBean.setPortMin(portMins + "");

							long berthDiff = dEtb.getTime() - dEta.getTime();
							long berthMins = berthDiff / (60 * 1000) % 60;
							long berthHours = berthDiff / (60 * 60 * 1000) % 24;
							long berthDays = berthDiff / (24 * 60 * 60 * 1000);
							long totBerthHours = berthDays * 24 + berthHours;
							voyageDtlBean.setBerthingHour(totBerthHours + "");
							voyageDtlBean.setBerthingMin(berthMins + "");
						} catch (Exception e) {
							e.printStackTrace();
						}
						// voyageDtlBean.setRemark(portBean.getRemark());
						voyageDtlBean.setVoyageId(portBean.getVoyageId());
						voyageDtlBean.setVesselCode(portBean.getVesselCode());
						VoyageScheduleDtlBean distanceBean = getDistance1(voyageDtlBean.getStartPort(), voyageDtlBean.getEndPort(), service_code);
						if (distanceBean.getDistance() != null && !distanceBean.getDistance().isEmpty())
							voyageDtlBean.setDistance(distanceBean.getDistance());
						else
							voyageDtlBean.setDistance("0");
						resActualVoyageDtlList.add(voyageDtlBean);
					}

				}
				/* } */
			}

			for (int index = resActualVoyageDtlList.size() - 1; index >= 0; index--) {
				VoyageScheduleDtlBean dtlBean = new VoyageScheduleDtlBean();
				dtlBean = resActualVoyageDtlList.get(index);

				String voyageId = dtlBean.getVoyageId();
				dtlBean.setVoyageId(voyageId.substring(voyageId.indexOf("-") + 1, voyageId.length()).trim());
				dtlBean.setFlag("actualVoyage");
				dtlBean.setVoyageFlag("actualVoyage");
				dtlBean.setVesselCode(dtlBean.getVesselCode() + "-");
				if (dtlBean.getSpeed().equals("0") || dtlBean.getSpeed().equals("0.00") || dtlBean.getSpeed().equals("0.0")) {
					dtlBean.setSteamingHour("=QUOTIENT(0,1)");
					dtlBean.setSteamingMin("=MOD(0,1)");
				} else {
					dtlBean.setSteamingHour("=STEAMHOUR(L" + rowIndex + ",M" + rowIndex + ")");
					dtlBean.setSteamingMin("=STEAMMIN(L" + rowIndex + ",M" + rowIndex + ")");
				}
				// dtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D"
				// + rowIndex + ",'MINUTES',F" + rowIndex + "),'HOURS',E" +
				// rowIndex
				// + "))");

				rowIndex++;
				resActualVoyageDtlList.set(index, dtlBean);
				tempActualVoyageDtlList.add(resActualVoyageDtlList.get(index));
			}
			String lastVoyage = null;
			if (tempActualVoyageDtlList.size() > 0) {
				lastVoyage = tempActualVoyageDtlList.get(tempActualVoyageDtlList.size() - 1).getVesselCode().trim()
						+ tempActualVoyageDtlList.get(tempActualVoyageDtlList.size() - 1).getVoyageId();
			}
			List<VoyageScheduleDtlBean> planVoyageList = new ArrayList<>();
			List<VoyageScheduleDtlBean> lastVoyagePlanList = jdbcTemplate.query(ScheduleVoyageQueryUtil.getPlanLastVoyageDtl(prevAndCrntVoyages, lastVoyage),
					new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
			if (lastVoyagePlanList != null && lastVoyagePlanList.size() > 0) {
				planVoyageList.addAll(lastVoyagePlanList);
			}
			
			Map<String, Object> PvDparams = new HashMap<>();
			PvDparams.put("prevAndCrntVoyages", prevAndCrntVoyages); 
			PvDparams.put("lastVoyage", lastVoyage);
			PvDparams.put("serviceList", service_code); 
			List<VoyageScheduleDtlBean> otherPlanList = namedParameterJdbcTemplate.query(
				    ScheduleVoyageQueryUtil.getPlanVoyageDtl1(), PvDparams,
				    new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class)
				);
			if (otherPlanList != null && otherPlanList.size() > 0) {
				planVoyageList.addAll(otherPlanList);
			}
			for (VoyageScheduleDtlBean dtlBean : planVoyageList) {
				dtlBean.setVoyageId(dtlBean.getVoyageId().replace(dtlBean.getVesselCode().trim(), ""));
				if (dtlBean.getSpeed().equals("0") || dtlBean.getSpeed().equals("0.00") || dtlBean.getSpeed().equals("0.0")) {
					dtlBean.setSteamingHour("=QUOTIENT(0,1)");
					dtlBean.setSteamingMin("=MOD(0,1)");
				} else {
					dtlBean.setSteamingHour("=STEAMHOUR(L" + rowIndex + ",M" + rowIndex + ")");
					dtlBean.setSteamingMin("=STEAMMIN(L" + rowIndex + ",M" + rowIndex + ")");
				}
				dtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D" + rowIndex + ",'MINUTES',F" + rowIndex + "),'HOURS',E" + rowIndex + "))");
				// dtlBean.setEts("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(G"
				// + rowIndex + ",'MINUTES',I" + rowIndex + "),'HOURS',H" +
				// rowIndex
				// + "))");
				dtlBean.setFlag("planVoyage");
				dtlBean.setVoyageFlag("planVoyage");
				rowIndex++;
			}
			tempActualVoyageDtlList.addAll(planVoyageList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return tempActualVoyageDtlList;
	}
	
	
	

	@SuppressWarnings("deprecation")
	@Override
	public boolean approve(String vesselCode, String serviceCode, String userId) throws Exception {
		boolean status = false;
		int vesselScheduleId = 0;
		String vesselId = vesselCode.trim();
		try {
			try {
				vesselScheduleId = jdbcTemplate.queryForInt(ScheduleVoyageQueryUtil.CHECK_VESSEL, vesselId, serviceCode);
				jdbcTemplate.update(ScheduleVoyageQueryUtil.APPROVE_VESSEL, userId, vesselScheduleId);
				status = true;
			} catch (Exception e) {
				e.printStackTrace();
				}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	@SuppressWarnings("deprecation")
	@Override
	public int getVoyageLength(String vesselCode) throws Exception {
		int voyageLength = 0;
		try {
			voyageLength = jdbcTemplate.queryForInt(ScheduleVoyageQueryUtil.GET_VOYAGE_LENGTH, vesselCode);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageLength;
	}

	@SuppressWarnings("deprecation")
	@Override
	public int getVoyageDtlLength(String vesselCode, String serviceCode) {
		int voyageDtlLength = 0;
		try {
			voyageDtlLength = jdbcTemplate.queryForInt(ScheduleVoyageQueryUtil.GET_VOYAGE_DTL_LENGTH, vesselCode.trim(), serviceCode.trim());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageDtlLength;
	}
	

	@SuppressWarnings("deprecation")
	@Override
	public int getVoyageDtlLength1(List<String> vesselCodes,List<String> serviceCodes ) {
		int voyageDtlLength = 0;
		try {
			//voyageDtlLength = jdbcTemplate.queryForInt(ScheduleVoyageQueryUtil.GET_VOYAGE_DTL_LENGTH, vesselCodes.trim(), serviceCodes.trim());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageDtlLength;
	}

	@SuppressWarnings("deprecation")
	@Override
	public List<EmployeeBean> getAgentList(List<VoyageScheduleDtlBean> portList, String vesselCode, String serviceCode) {
		List<EmployeeBean> agentList = new ArrayList<>();
		List<EmployeeBean> employeeTableList = new ArrayList<>();
		List<EmployeeBean> resEmailList = new ArrayList<>();
		int vesselScheduleId = 0;
		try {

			employeeTableList = jdbcTemplate.query(ScheduleVoyageQueryUtil.GET_EMAIL_BANK_SERV_DTL, new Object[] { serviceCode.trim() }, new BeanPropertyRowMapper<>(
					EmployeeBean.class));

			try {
				vesselScheduleId = jdbcTemplate.queryForInt(ScheduleVoyageQueryUtil.GET_VESSEL_SCHEDULE_ID_FOR_MAIL, vesselCode.trim(), serviceCode.trim());
				for (EmployeeBean employeeBean : employeeTableList) {
					if (employeeBean.getEmailId() != null) {
						if (employeeBean.getEmailId().indexOf(",") != -1) {
							String emailIds[] = employeeBean.getEmailId().split(",");
							for (String email : emailIds) {
								EmployeeBean emailBean = new EmployeeBean();
								emailBean.setEmailId(email);
								emailBean.setCountryCode(employeeBean.getCountryCode());
								emailBean.setTypeofMails(employeeBean.getTypeofMails());
								emailBean.setVesselScheduleId(vesselScheduleId);
								emailBean.setServiceCode(serviceCode);
								agentList.add(emailBean);
							}
						} else {
							employeeBean.setVesselScheduleId(vesselScheduleId);
							agentList.add(employeeBean);
						}

					}
				}
				Map receivedEmail = jdbcTemplate.queryForMap(ScheduleVoyageQueryUtil.GET_EMAIL_BANK_SERV_LOG_DTL, new Object[] { serviceCode.trim() });
				for (EmployeeBean agentBean : agentList) {
					if (receivedEmail.get("email") != null) {
						if (receivedEmail.get("email").toString().indexOf(",") != -1) {
							String receivedEmailIds[] = receivedEmail.get("email").toString().split(",");
							for (String emailId : receivedEmailIds) {
								if (agentBean.getEmailId().equalsIgnoreCase(emailId))
									agentBean.setChecked(true);
							}
						} else {
							if (agentBean.getEmailId().equalsIgnoreCase(receivedEmail.get("email").toString()))
								agentBean.setChecked(true);

						}
					}
					resEmailList.add(agentBean);
				}
			} catch (EmptyResultDataAccessException ex) {

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentList;
	}
	
	@Override
	public List<EmployeeBean> getAgentList2(List<VoyageScheduleDtlBean> portList, String serviceCode) {

	    List<EmployeeBean> agentList = new ArrayList<>();

	    try {

	        List<EmployeeBean> employeeTableList = jdbcTemplate.query(
	            ScheduleVoyageQueryUtil.GET_EMAIL_BANK_SERV_DTL,
	            new Object[]{serviceCode.trim()},
	            new BeanPropertyRowMapper<>(EmployeeBean.class)
	        );

	        for (EmployeeBean employeeBean : employeeTableList) {

	            if (employeeBean.getEmailId() == null) continue;

	            String[] emails = employeeBean.getEmailId().split(",");

	            for (String email : emails) {
	                EmployeeBean emailBean = new EmployeeBean();

	                emailBean.setEmailId(email.trim());
	                emailBean.setCountryCode(employeeBean.getCountryCode());
	                emailBean.setTypeofMails(employeeBean.getTypeofMails());
	                emailBean.setServiceCode(serviceCode);

	                agentList.add(emailBean);
	            }
	        }

	        // ✅ Mark previously selected emails
	        try {
	            Map<String, Object> receivedEmail =
	                jdbcTemplate.queryForMap(
	                    ScheduleVoyageQueryUtil.GET_EMAIL_BANK_SERV_LOG_DTL,
	                    new Object[]{serviceCode.trim()}
	                );

	            if (receivedEmail.get("email") != null) {

	                String[] selectedEmails =
	                    receivedEmail.get("email").toString().split(",");

	                for (EmployeeBean agent : agentList) {
	                    for (String email : selectedEmails) {
	                        if (agent.getEmailId().equalsIgnoreCase(email.trim())) {
	                            agent.setChecked(true);
	                        }
	                    }
	                }
	            }

	        } catch (EmptyResultDataAccessException ex) {
	            // no previous selection
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return agentList;
	}
	
	@Override
	public List<EmployeeBean> getEmail( String serviceCode) {
		List<EmployeeBean> agentList = new ArrayList<>();
		List<EmployeeBean> employeeTableList = new ArrayList<>();
		List<EmployeeBean> resEmailList = new ArrayList<>();
		int vesselScheduleId = 0;
		try {
			if(serviceCode.contains(",")) {

	            String[] codes = serviceCode.split(",");

	            String inSql = String.join(",", Collections.nCopies(codes.length, "?"));

	            String query = "select email as emailId,countryCode,type_of_email as typeofMails from email_bank_service where sector_code IN (" + inSql + ")";

	            employeeTableList = jdbcTemplate.query(query,codes, new BeanPropertyRowMapper<>(EmployeeBean.class)
	            );

	        } else {

	            employeeTableList = jdbcTemplate.query(ScheduleVoyageQueryUtil.GET_EMAIL_BANK_SERV_DTL, new Object[]{ serviceCode.trim() },
	                    new BeanPropertyRowMapper<>(EmployeeBean.class)
	            );

	        }
//			employeeTableList = jdbcTemplate.query(ScheduleVoyageQueryUtil.GET_EMAIL_BANK_SERV_DTL, new Object[] { serviceCode.trim() }, new BeanPropertyRowMapper<>(
//					EmployeeBean.class));

			try {
				for (EmployeeBean employeeBean : employeeTableList) {
					if (employeeBean.getEmailId() != null) {
						if (employeeBean.getEmailId().indexOf(",") != -1) {
							String emailIds[] = employeeBean.getEmailId().split(",");
							for (String email : emailIds) {
								EmployeeBean emailBean = new EmployeeBean();
								emailBean.setEmailId(email);
								emailBean.setVesselScheduleId(vesselScheduleId);
								emailBean.setServiceCode(serviceCode);
								emailBean.setCountryCode(employeeBean.getCountryCode());
								emailBean.setTypeofMails(employeeBean.getTypeofMails());
								agentList.add(emailBean);
							}
						} else {
							employeeBean.setVesselScheduleId(vesselScheduleId);
							agentList.add(employeeBean);
						}

					}
				}
				Map receivedEmail = jdbcTemplate.queryForMap(ScheduleVoyageQueryUtil.GET_EMAIL_BANK_SERV_LOG_DTL, new Object[] { serviceCode.trim() });
				for (EmployeeBean agentBean : agentList) {
					if (receivedEmail.get("email") != null) {
						if (receivedEmail.get("email").toString().indexOf(",") != -1) {
							String receivedEmailIds[] = receivedEmail.get("email").toString().split(",");
							for (String emailId : receivedEmailIds) {
								if (agentBean.getEmailId().equalsIgnoreCase(emailId))
									agentBean.setChecked(true);
							}
						} else {
							if (agentBean.getEmailId().equalsIgnoreCase(receivedEmail.get("email").toString()))
								agentBean.setChecked(true);

						}
					}
					resEmailList.add(agentBean);
				}
			} catch (EmptyResultDataAccessException ex) {

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentList;
	}
	
	
	@SuppressWarnings("deprecation")
	@Override
	public List<EmployeeBean> getAgentList1(List<VoyageScheduleDtlBean> portList, List<String> vesselCode,List<String> serviceCode ) {
		List<EmployeeBean> agentList = new ArrayList<>();
		List<EmployeeBean> employeeTableList = new ArrayList<>();
		List<EmployeeBean> resEmailList = new ArrayList<>();
		int vesselScheduleId = 0;
	try {
//
//			employeeTableList = jdbcTemplate.query(ScheduleVoyageQueryUtil.GET_EMAIL_BANK_SERV_DTL, new Object[] { serviceCode.trim() }, new BeanPropertyRowMapper<>(
//					EmployeeBean.class));
//
//			try {
//				vesselScheduleId = jdbcTemplate.queryForInt(ScheduleVoyageQueryUtil.GET_VESSEL_SCHEDULE_ID_FOR_MAIL, vesselCode.trim(), serviceCode.trim());
//				for (EmployeeBean employeeBean : employeeTableList) {
//					if (employeeBean.getEmailId() != null) {
//						if (employeeBean.getEmailId().indexOf(",") != -1) {
//							String emailIds[] = employeeBean.getEmailId().split(",");
//							for (String email : emailIds) {
//								EmployeeBean emailBean = new EmployeeBean();
//								emailBean.setEmailId(email);
//								emailBean.setVesselScheduleId(vesselScheduleId);
//								emailBean.setServiceCode(serviceCode);
//								agentList.add(emailBean);
//							}
//						} else {
//							employeeBean.setVesselScheduleId(vesselScheduleId);
//							agentList.add(employeeBean);
//						}
//
//					}
//				}
//				Map receivedEmail = jdbcTemplate.queryForMap(ScheduleVoyageQueryUtil.GET_EMAIL_BANK_SERV_LOG_DTL, new Object[] { serviceCode.trim() });
//				for (EmployeeBean agentBean : agentList) {
//					if (receivedEmail.get("email") != null) {
//						if (receivedEmail.get("email").toString().indexOf(",") != -1) {
//							String receivedEmailIds[] = receivedEmail.get("email").toString().split(",");
//							for (String emailId : receivedEmailIds) {
//								if (agentBean.getEmailId().equalsIgnoreCase(emailId))
//									agentBean.setChecked(true);
//							}
//						} else {
//							if (agentBean.getEmailId().equalsIgnoreCase(receivedEmail.get("email").toString()))
//								agentBean.setChecked(true);
//
//						}
//					}
//					resEmailList.add(agentBean);
//				}
//			} catch (EmptyResultDataAccessException ex) {
//
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentList;
	}

	@SuppressWarnings("deprecation")
	@Override
	public void insertAgentDtl(List<EmployeeBean> agentList, String userId) {
		String emaidIds = "";
		String serviceCode = "";
		int vesselScheduleId = 0;
		try {

			for (EmployeeBean employeeBean : agentList) {
				if (!employeeBean.getEmailId().isEmpty()) {
					if (emaidIds.isEmpty()) {
						emaidIds = employeeBean.getEmailId();
					} else {
						emaidIds += "," + employeeBean.getEmailId();
					}
				}
				vesselScheduleId = employeeBean.getVesselScheduleId();
				serviceCode = employeeBean.getServiceCode();
			}
			Object[] params = new Object[] { vesselScheduleId, serviceCode, emaidIds, userId };
			int[] types = new int[] { Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			jdbcTemplate.update(ScheduleVoyageQueryUtil.INSERT_EMAIL_BANK_SERVICE_LOG, params, types);
			jdbcTemplate.update(ScheduleVoyageQueryUtil.UPDATE_PUBLISH_STATUS, userId, vesselScheduleId);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<VoyageScheduleDtlBean> getTerminalList() throws Exception {
		List<VoyageScheduleDtlBean> terminalList = new ArrayList<>();
		try {
			terminalList = jdbcTemplate.query(ScheduleVoyageQueryUtil.SELECT_TERMINAL_FOR_PORT, new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return terminalList;
	}

	@Override
	public String getVesselName(String vesselCode) throws Exception {
		String vesselName = "";
		try {
			vesselName = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.SELECT_VESSEL_NAME_BY_VESSEL_CODE, new Object[] { vesselCode }, String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselName;
	}

	@Override
	public boolean deleteWholeVoyage(VoyageScheduleDtlBean voyageScheduleDtlBean, String userId) {
		boolean result = false;
		int vesselScheduleDtlCount = 0;
		int voyageScheduleCount = 0;

		try {
			int voyCount = 0;
			
		
			voyCount = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.GET_VOYAGE_COUNT, new Object[] { voyageScheduleDtlBean.getVoyageId() ,voyageScheduleDtlBean.getVoyageId()  }, Integer.class);
			if(voyCount==0){
				VesselScheduleBean vesselBean = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.SELECT_VESSEL_SCHEDULE,
						new Object[] { Integer.parseInt(voyageScheduleDtlBean.getVesselScheduleId()) }, new BeanPropertyRowMapper<>(VesselScheduleBean.class));
				List<VoyageScheduleDtlBean> voyageScheduleDtlList = getVoyageScheduleDtlList(vesselBean.getVesselCode(), vesselBean.getServiceCode(),
						getPortList(vesselBean.getServiceCode()), "14", 0, "", "", "", "");

				if (voyageScheduleDtlBean.getVesselVoyageScheduleId() != null && !voyageScheduleDtlBean.getVesselVoyageScheduleId().isEmpty()) {
					jdbcTemplate.update(ScheduleVoyageQueryUtil.DELETE_VSL_VOYAGE_SCHEDULE_DTL_FOR_VOYAGE, Integer.parseInt(voyageScheduleDtlBean.getVesselVoyageScheduleId()));
					// For Log
					for (VoyageScheduleDtlBean dtlBean : voyageScheduleDtlList) {
						if (dtlBean.getVesselVoyageScheduleId().equalsIgnoreCase(voyageScheduleDtlBean.getVesselVoyageScheduleId())) {
							dtlBean.setVoyageId((vesselBean.getVesselCode().concat("-" + dtlBean.getVoyageId())));
							UserLog userLog = userlogDao.userLogForDelete(dtlBean, dtlBean.getVesselVoyageScheduleDtlId(), userId);
							auditLogDao.auditLogForDelete(dtlBean, userLog, null);
						}
					}
				}
				vesselScheduleDtlCount = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.CHECK_VOYAGE_FOR_DELETE,
						new Object[] { Integer.parseInt(voyageScheduleDtlBean.getVesselVoyageScheduleId()) }, Integer.class);
				if (vesselScheduleDtlCount == 0 && !voyageScheduleDtlBean.getVesselVoyageScheduleId().isEmpty() && voyageScheduleDtlBean.getVesselVoyageScheduleId() != null) {
					jdbcTemplate.update(ScheduleVoyageQueryUtil.DELETE_VSL_VOYAGE_SCHEDULE, Integer.parseInt(voyageScheduleDtlBean.getVesselVoyageScheduleId()));
					// For log
					VoyageScheduleBean voyageBean = new VoyageScheduleBean();
					voyageBean.setVesselScheduleId(voyageScheduleDtlBean.getVesselScheduleId() + "");
					voyageBean.setVoyageId(voyageScheduleDtlBean.getVoyageId());
					UserLog userLog = userlogDao.userLogForDelete(voyageBean, voyageScheduleDtlBean.getVesselVoyageScheduleId(), userId);
					auditLogDao.auditLogForDelete(voyageBean, userLog, null);
				}
				voyageScheduleCount = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.CHECK_VESSEL_FOR_DELETE,
						new Object[] { Integer.parseInt(voyageScheduleDtlBean.getVesselScheduleId()) }, Integer.class);
				if (voyageScheduleCount == 0 && !voyageScheduleDtlBean.getVesselVoyageScheduleId().isEmpty() && voyageScheduleDtlBean.getVesselVoyageScheduleId() != null) {
					jdbcTemplate.update(ScheduleVoyageQueryUtil.DELETE_VESSEL_SCHEDULE, Integer.parseInt(voyageScheduleDtlBean.getVesselScheduleId()));
					// For log
					UserLog userLog = userlogDao.userLogForDelete(vesselBean, voyageScheduleDtlBean.getVesselScheduleId(), userId);
					auditLogDao.auditLogForDelete(vesselBean, userLog, null);
				}

				result = true;
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;

	}

	@Override
	public boolean checkServiceExist(VesselScheduleBean scheduleBean, String companyCode) {
		boolean result = false;
		int count = 0;
		try {
			//count = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.CHECK_SERVICE_EXIST, new Object[] { companyCode, scheduleBean.getServiceCode() }, Integer.class);
			count = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.CHECK_SERVICE_EXIST_W_O_COMPANY, new Object[] { scheduleBean.getServiceCode() }, Integer.class);
			if (count > 0)
				result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public String getLocationOfService(String serviceId) {
		String location = "";
		try {
			location = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.SELECT_LOCATION_OF_SERVICE, new Object[] { serviceId }, String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return location;
	}

	@Override
	public List<VesselScheduleBean> getVesselVoyageList(String vesselCode, String serviceCode) throws Exception {
		List<VesselScheduleBean> voyageList = null;
		try {
			voyageList = jdbcTemplate.query(ScheduleVoyageQueryUtil.SELECT_VOYAGE_LIST, new BeanPropertyRowMapper<>(VesselScheduleBean.class), vesselCode.trim(),
					serviceCode.trim());
			for (VesselScheduleBean voyageBean : voyageList) {
				List<VoyageScheduleDtlBean> portList = null;
				portList = jdbcTemplate.query(ScheduleVoyageQueryUtil.SELECT_PORT_LIST, new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class),
						voyageBean.getVoyageId());
				voyageBean.setvScheduleList(portList);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageList;
	}

	@Override
	public int chkVesselServiceCount(String vesselCode, String sectorCode) {
		// TODO Auto-generated method stub
		int count = 0;
		try {
			count = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.VESSEL_SERVICE_COUNT, new Object[] { vesselCode, sectorCode }, Integer.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
	}

	public static String checkEmptyStringToZero(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null") || s1.isEmpty()) {
			return "0";
		} else {
			return s1;
		}
	}

	@Override
	public HashMap<String, String> getPortsOfSector(String sectorId) throws Exception {
		HashMap<String, String> portMap = new HashMap<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ScheduleVoyageQueryUtil.GET_SECTOR_PORTS, new Object[] { sectorId });
			for (Map<String, Object> row : rows) {
				if (row.get("port_id") != null) {
					portMap.put(row.get("port_id").toString(), row.get("port_id").toString());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portMap;
	}

	@Override
	public boolean checkVesselCode(String vesselCode) {
		// TODO Auto-generated method stub
		boolean result = false;
		try {
			int count = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.CHECK_VESSEL_CODE, new Object[] { vesselCode }, Integer.class);
			if (count > 0)
				result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	private Integer parseIntegerValue(String value) {
	    if (value == null || value.trim().isEmpty()) {
	        return null;
	    }

	    try {
	        return new BigDecimal(value.trim()).intValueExact();
	    } catch (ArithmeticException e) {
	        throw new IllegalArgumentException(
	            "Invalid integer value: " + value, e);
	    }
	}

    @Transactional
	public PlanVoyageResultBean updatePlanVoyage(String voyageId, List<VoyageScheduleDtlBean> voyageDtlList) {
		PlanVoyageResultBean result = new PlanVoyageResultBean();
		int portSeq = 1;
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ListMultimap<String, Integer> oldPortMap = ArrayListMultimap.create();
		ListMultimap<String, Integer> newPortMap = ArrayListMultimap.create();
		String oldPorts = "";
		String newPorts = "";
		String schStartDate = "";
		String schEndDate = "";
		int countVyDtlPrt = 0;
		try {
			// FOR LOG
			List<VoyagePortBean> voyageDtl = jdbcTemplate.query(ScheduleVoyageQueryUtil.GET_PLAN_VOYAGE_DTL, new Object[] { voyageId }, new BeanPropertyRowMapper<>(
					VoyagePortBean.class));

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ScheduleVoyageQueryUtil.SELECT_PLAN_VOYAGE_HDR, new Object[] { voyageId, voyageId });
			for (Map<String, Object> row : rows) {
				if (row.get("schStartDate") != null && !row.get("schStartDate").toString().isEmpty()) {
					schStartDate = row.get("schStartDate").toString();
				}
				if (row.get("schEndDate") != null && !row.get("schEndDate").toString().isEmpty()) {
					schEndDate = row.get("schEndDate").toString();
				}
				countVyDtlPrt = Integer.parseInt(row.get("countDtl").toString()) ;
			}
			
			boolean isUpdate = false;
			for (int index = 0; index < voyageDtl.size(); index++) {
				VoyagePortBean existBean = voyageDtl.get(index);
				VoyageScheduleDtlBean newBean = voyageDtlList.get(index);
				if (voyageDtlList.size() == voyageDtl.size()) {
					existBean.setDeleteStatus("Deleted by system for update");
				} else {
					isUpdate = true;
					existBean.setDeleteStatus("Deleted by user");
					break;
				}
				if (!isUpdate) {
					if (existBean.getFromPort() != null && newBean.getStartPort() != null && newBean.getEndPort() != null && existBean.getToPort() != null) {
						if (existBean.getFromPort().equals(newBean.getStartPort()) && existBean.getToPort().equals(newBean.getEndPort())
								&& existBean.getPortSequence() == newBean.getPortSequence()) {

						} else {
							isUpdate = true;
						}
					}
				}
			}

			boolean voyageClosedCheck = checkVoyageClosed(voyageId);
			PlanVoyageDTOBean samePolPodCheck = checkSamePortPair(voyageDtlList);
			PlanVoyageDTOBean prePODandCrrPOLCheck = prePODandCurrPOLmatch(voyageDtlList);
			 if (!voyageClosedCheck) { 
				if (!samePolPodCheck.isSamePolPodCheck()) {
					if (!prePODandCrrPOLCheck.isPrePODandCrrPOLCheck()) {
	
			if (isUpdate) {
				for (int index = 0; index < voyageDtl.size(); index++) {
					VoyagePortBean existBean = voyageDtl.get(index);
					oldPortMap.put(existBean.getFromPort(), existBean.getPortSequence());
					oldPorts += existBean.getFromPort() + "->";
					UserLog userLog = userlogDao.userLogForDelete(existBean, voyageId, userDetail.getUserId());
					auditLogDao.auditLogForDelete(existBean, userLog, voyageId);
				}
				jdbcTemplate.update(ScheduleVoyageQueryUtil.DELETE_VOYAGE_PORT_DTL, voyageId);
				for (VoyageScheduleDtlBean voyagePortBean : voyageDtlList) {
					// if (voyagePortBean.getVoyageId() != null &&
					// !voyagePortBean.getVoyageId().isEmpty())
					if (voyageId != null && !voyageId.isEmpty() && voyagePortBean.getStartPort() != null && !voyagePortBean.getStartPort().isEmpty()) {
						int[] dtlTypes = new int[] { Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER,
								Types.INTEGER, Types.INTEGER, Types.NUMERIC, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.CHAR, Types.INTEGER, Types.DOUBLE,
								Types.VARCHAR,Types.VARCHAR};
						Object[] dtlParams = new Object[] { voyageId, portSeq,  voyagePortBean.getPol(),voyagePortBean.getStartPort(), voyagePortBean.getEta(), voyagePortBean.getRotationNo(),
								voyagePortBean.getBerthingHour(), voyagePortBean.getBerthingMin(), voyagePortBean.getPortHour(), voyagePortBean.getPortMin(),
								voyagePortBean.getPortStayContHour(), voyagePortBean.getSpeed(), parseIntegerValue(voyagePortBean.getSteamingHour()), voyagePortBean.getSteamingMin(),
								voyagePortBean.getSteamingContHour(), voyagePortBean.getEndPort(), 'N', voyagePortBean.getOutValue(), voyagePortBean.getZoneValue(),
								voyagePortBean.getLeg(),voyagePortBean.getRemark() };
						jdbcTemplate.update(PlanVoyageQueryUtil.INSERT_VOYAGE_PORT_DTL, dtlParams, dtlTypes);
						// FOR LOG
						UserLog userLogs = userlogDao.userLogForInsert(voyagePortBean, voyageId + "", userDetail.getUserId());
						auditLogDao.auditLogForInsert(voyagePortBean, userLogs, null);
					}
					newPortMap.put(voyagePortBean.getStartPort(), portSeq);
					newPorts += voyagePortBean.getEndPort() + "->";
					portSeq++;

				}
				System.out.println(oldPortMap);
				System.out.println(newPortMap);
				if (oldPorts.length() > 0 && newPorts.length() > 0) {
					oldPorts = oldPorts.substring(0, oldPorts.length() - 2);
					newPorts = newPorts.substring(0, newPorts.length() - 2);
					int bookingCount = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.SELECT_BOOKING_COUNT_FOR_VOYAGE, new Object[] { voyageId }, Integer.class);
					if (bookingCount > 0) {
						boolean isUpdateable = planVoyageDao.updatePortRotation(newPortMap, oldPortMap, voyageId);
						if (!isUpdateable)
							result.setMessage("<br>Voyage Id : "
									+ voyageId
									+ "<br>Old Ports : "
									+ oldPorts
									+ "<br>New Ports : "
									+ newPorts
									+ "<br>Please use Shift Booking to change the ports that will reflect in Booking,Transhipment,Loading,Slot Message,Vessel Arrival and Vessel Departure.");
					}
				}
				result.setSuccess(true);
				
//				String idCopy = voyageId.trim();
//				new Thread(new Runnable() {
//					@Override
//					public void run() {
//						gfsvoyageintegrationDAO.getVoyageSyncDetails(idCopy, "Schedule Plan Voyage Insert");
//					}
//				}).start();
			} else {
				for (VoyageScheduleDtlBean objVoyageSchedule : voyageDtlList) {
					if (objVoyageSchedule.getFlag() != null && objVoyageSchedule.getFlag().equalsIgnoreCase("planVoyage")) {
						updatePlanVoyage(objVoyageSchedule, userDetail.getUserId());
					}
				}
			}

					} else {
						result.setSuccess(false);
						result.setMessage("Voyage - " + voyageId + " " +prePODandCrrPOLCheck.getMessge() + " Current From port and Previous To port is not matching. Hence the voyage is not updated in plan voyage.");
					}
				} else {
					result.setSuccess(false);
					result.setMessage("Voyage - " + voyageId + " " + samePolPodCheck.getMessge() + " From Port & To Port are same. Hence the voyage is not updated in plan voyage.");
				}
			 } else {
				result.setSuccess(false);
				result.setMessage(voyageId + "Voyage is closed! Hence the changes will not be updated in the plan voyage");
			} 
				
			for (VoyageScheduleDtlBean objVoyageSchedule : voyageDtlList) {
				if (objVoyageSchedule.getFlag() != null && objVoyageSchedule.getFlag().equalsIgnoreCase("planVoyage")) {
					if (objVoyageSchedule.getPortSequence() == 1) {
						if (!schStartDate.equalsIgnoreCase(objVoyageSchedule.getEta())) {
							updatePlanVoyageHeader(objVoyageSchedule, userDetail.getUserId(),"A");
						}
					}
					if (objVoyageSchedule.getPortSequence() == voyageDtlList.size()) {
						if (!schEndDate.equalsIgnoreCase(objVoyageSchedule.getEta())) {
							updatePlanVoyageHeader(objVoyageSchedule, userDetail.getUserId(),"B");
						}
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(
			        "Failed to update Plan Voyage for Voyage ID: " + voyageId,
			        e
			    );
		}
		return result;
	}
	
	public boolean checkVoyageClosed(String voyageId) throws Exception {
		int closedVoyageCount = 0;
		boolean value = false;
		try {
			if (!voyageId.isEmpty()) {
				closedVoyageCount = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.CHECK_CLOSED_VOYAGE, voyageId);
				if (closedVoyageCount > 0) {
					value = true;
				} else {
					value = false;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return value;

	}

	public PlanVoyageDTOBean checkSamePortPair(List<VoyageScheduleDtlBean> list) {
		// TODO Auto-generated method stub
		PlanVoyageDTOBean beanValue = new PlanVoyageDTOBean();
		boolean condition = false;
		String errorMsg = "";
		try {
			int i = 0;
			for (VoyageScheduleDtlBean voyagePortBean : list) {
				if ((voyagePortBean.getStartPort() != null && !voyagePortBean.getStartPort().isEmpty()) && (voyagePortBean.getEndPort() != null && !voyagePortBean.getEndPort().isEmpty())) {
					if (voyagePortBean.getStartPort().trim().toString().equalsIgnoreCase(voyagePortBean.getEndPort().trim())) {
						condition = true;
						errorMsg = "Row "+ i+1;
					}
				}
				i++;
			}
			beanValue.setSamePolPodCheck(condition);
			beanValue.setMessge(errorMsg);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanValue;
	}

	public PlanVoyageDTOBean prePODandCurrPOLmatch(List<VoyageScheduleDtlBean> list) {
		// TODO Auto-generated method stub
		PlanVoyageDTOBean beanValue = new PlanVoyageDTOBean();
		boolean condition = false;
		String errorMsg = "";
		try {
			for (int i=0;i < list.size();i++) {
				if (i > 0) {
					VoyageScheduleDtlBean voyagePortBeanPrevious = list.get(i-1);
					VoyageScheduleDtlBean voyagePortBeanCurrent = list.get(i);
				if ((voyagePortBeanCurrent.getStartPort() != null && !voyagePortBeanCurrent.getStartPort().isEmpty()) && (voyagePortBeanPrevious.getEndPort() != null && !voyagePortBeanPrevious.getEndPort().isEmpty())) {
					if (!voyagePortBeanCurrent.getStartPort().trim().toString().equalsIgnoreCase(voyagePortBeanPrevious.getEndPort().trim().toString())) {
						condition = true;
						errorMsg = "Row "+ (i + 1);
					}
				}
				}
			}
			beanValue.setPrePODandCrrPOLCheck(condition);
			beanValue.setMessge(errorMsg);
		} catch (Exception e) {
			e.printStackTrace();
			condition = false;
		}
		return beanValue;
	}

	@Override
	public List<VesselScheduleBean> getYMLVesselVoyageList(String vesselCode, String serviceCode) throws Exception {
		List<VesselScheduleBean> voyageList = null;
		try {
			voyageList = jdbcTemplate.query(ScheduleVoyageQueryUtil.SELECT_VOYAGE_LIST, new BeanPropertyRowMapper<>(VesselScheduleBean.class), vesselCode.trim(),
					serviceCode.trim());
			for (VesselScheduleBean voyageBean : voyageList) {
				List<VoyageScheduleDtlBean> portList = null;
				portList = jdbcTemplate.query(ScheduleVoyageQueryUtil.SELECT_YML_PORT_LIST, new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class),
						voyageBean.getVoyageId());
				voyageBean.setvScheduleList(portList);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageList;
	}

	@Override
	public VesselScheduleBean getTRANSMAREDIList(String voyageNo ) throws Exception {
		VesselScheduleBean voyageList = null;
		try {
			voyageList = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.EDI_TRSMR_LIST, new Object[] { voyageNo.trim() },
					new BeanPropertyRowMapper<>(VesselScheduleBean.class));
			List<VoyageScheduleDtlBean> portList = null;
			portList = jdbcTemplate.query(ScheduleVoyageQueryUtil.EDI_TRSMR_PORT_LIST, new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class), voyageNo);
			voyageList.setvScheduleList(portList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageList;
	}
	
	@Override
	public String getSectorCompany(String sector) {
		String company = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.GET_SECTOR_COMAPNY, new Object[] { sector }, String.class);
		return company;
	}

	@Override
	public boolean checkglvoyage(VoyageScheduleDtlBean voyageScheduleDtlBean, String userId) {
		boolean result = false;

		try {

			int voyglCount = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.GET_VOYAGE_GL_COUNT, new Object[] { voyageScheduleDtlBean.getVoyageId() }, Integer.class);
			if (voyglCount == 0) {
				result = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}
	
	
	@Override
	public List<VoyageScheduleDtlBean> viewReport(String vessel,String service) {
		// TODO Auto-generated method stub	
		List<VoyageScheduleDtlBean> scheduleVoyageList = new ArrayList<>();
		try {
         
			UserDetail obj = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			String userId = obj.getUserId();
			
			vessel = vessel.replace("'", ""); // remove quotes if any
	        List<String> vessels = Arrays.asList(vessel.split(","));

	        service = service.replace("'", ""); // remove quotes if any
	        List<String> services = Arrays.asList(service.split(","));
	        
	        Map<String, Object> params = new HashMap<>();
	        params.put("vesselList", vessels);
	        
	        params.put("serviceList", services);
	        
	        params.put("userId", userId);

			
			scheduleVoyageList = namedParameterJdbcTemplate.query(ScheduleVoyageQueryUtil.SELECT_SCHEDULE_VOYAGE_LIST_search,  
					params,
					new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class));
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return scheduleVoyageList;
	}
	
	
	@Override
	public List<SelectivityBean> getServiceList(String vessel) {
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			 vessel = vessel.replace("'", "");
		        List<String> vessels = Arrays.asList(vessel.split(","));

		        Map<String, Object> params = new HashMap<>();
		        params.put("vesselList", vessels);

		        List<Map<String, Object>> vesselRow =
		        		namedParameterJdbcTemplate.queryForList(
		                        ScheduleVoyageQueryUtil.GET_Service_LIST,
		                        params
		                );

		        for (Map<String, Object> row : vesselRow) {
		            SelectivityBean bean = new SelectivityBean();

		            bean.setId(row.get("sector").toString());  
		            bean.setText(row.get("sector").toString());
		            bean.setCompany(row.get("sec_company_code").toString());

		            vesselList.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselList;
	}
	
	
	@Override
	public List<SelectivityBean> getService() {
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {

			List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(ScheduleVoyageQueryUtil.GET_Service);

		        for (Map<String, Object> row : vesselRow) {
		            SelectivityBean bean = new SelectivityBean();

		            bean.setId(row.get("sector").toString());  
		            bean.setText(row.get("sector").toString());
		            bean.setCompany(row.get("sec_company_code").toString());

		            vesselList.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselList;
	}
	
	
	@Override
	public List<VoyageScheduleDtlBean> schedulemail(ScheduleVoyageResultBean scheduleVoyageResultBean, HttpServletRequest request) {

	    List<VoyageScheduleDtlBean> combinedList = new ArrayList<>();

	    try {

	        // 1. Get all services/sectors & emails
	        String sqlSector = "SELECT sector_code, email FROM email_bank_service";
	        List<Map<String, Object>> sectorRows = jdbcTemplate.queryForList(sqlSector);

	        for (Map<String, Object> sectorRow : sectorRows) {

	            String sectorCode = sectorRow.get("sector_code").toString();
	            String emailCsv   = sectorRow.get("email") != null
	                    ? sectorRow.get("email").toString()
	                    : "";

	            // Build email list
	            List<EmployeeBean> emailList = new ArrayList<>();
	            if (!emailCsv.trim().isEmpty()) {
	                for (String e : emailCsv.split(",")) {
	                    if (!e.trim().isEmpty()) {
	                        EmployeeBean eb = new EmployeeBean();
	                        eb.setEmailId(e.trim());
	                        emailList.add(eb);
	                    }
	                }
	            }

	            // 2. Fetch vessels for this service
	            String sqlVessel =
	                    "SELECT vessel_code FROM vessel_service_master WHERE sector_code = ?";
	            List<Map<String, Object>> vesselRows =
	                    jdbcTemplate.queryForList(sqlVessel, sectorCode);

	            if (vesselRows == null || vesselRows.isEmpty()) {
	                continue;
	            }
	            
	            boolean isIMR = "IMR".equalsIgnoreCase(sectorCode);
	            List<VoyageScheduleDtlBean> imrCombinedList = new ArrayList<>();
	            VesselScheduleBean imrHeader = null;

	            // 3. PROCESS EACH VESSEL SEPARATELY
	            for (Map<String, Object> vRow : vesselRows) {

	                String vesselCode = vRow.get("vessel_code").toString();

	                String sqlFinal =
	                        "SELECT vs.vessel_schedule_id AS vesselScheduleId, " +
	                        "vm.vessel_name AS vesselName, " +
	                        "vs.VESSEL_CODE AS vesselCode, " +
	                        "vvs.vsl_voyage_schedule_id AS vesselVoyageScheduleId, " +
	                        "vs.service_code AS serviceCode, " +
	                        "vvsd.VSL_VOYAGE_SCHEDULE_DTL_ID AS vesselVoyageScheduleDtlId, " +
	                        "vvs.APPROVED_BY AS approvedBy, " +
	                        "vvs.PUBLISHED_BY AS publishedBy, " +
	                        "vvs.VOYAGE_ID AS voyageId, " +
	                        "vvsd.PORT_CODE AS startPort, " +
	                        "to_char(vvsd.ETA,'DD/MM/YYYY HH24:MI') AS eta, " +
	                        "vvsd.BERTH_HOUR AS berthingHour, " +
	                        "vvsd.BERTH_MIN AS berthingMin, " +
	                        "vvsd.PORT_STAY_HOUR AS portHour, " +
	                        "vvsd.PORT_STAY_MIN AS portMin, " +
	                        "vvsd.END_PORT AS endPort, " +
	                        "vvsd.port_sequence AS portSequence, " +
	                        "vvsd.DISTANCE AS distance, " +
	                        "ROUND(vvsd.SPEED::numeric,2) AS speed, " +
	                        "vvsd.STEAMING_HOUR AS steamingHour, " +
	                        "vvsd.STEAMING_MIN AS steamingMin, " +
	                        "vvsd.ROTATION_NO AS rotationNo, " +
	                        "vvsd.sendmail AS sendmail, " +
	                        "vvsd.VSL_VOY_SCH_DTL_RMKS AS remark, " +
	                        "vvsd.is_hide AS hidePortFlag, " +
	                        "vvsd.out_value AS outValue, " +
	                        "vvsd.zone_value AS zoneValue, " +
	                        "CASE WHEN vvsd.leg_dec='0' THEN '' ELSE vvsd.leg_dec END AS leg " +
	                        "FROM vessel_schedule vs, VSL_VOYAGE_SCHEDULE vvs, " +
	                        "VSL_VOYAGE_SCHEDULE_DTL vvsd, vessel_master vm " +
	                        "WHERE vs.vessel_schedule_id = vvs.vessel_schedule_id " +
	                        "AND vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID " +
	                        "AND vm.vessel_code = vs.vessel_code " +
	                        "AND vvsd.sendmail = true " +
	                        "AND vs.service_code = ? " +
	                        "AND vs.VESSEL_CODE = ?";
	                
	                
	                String sqlFinalIMR =
	                        "WITH cycle_voyage_map AS ( " +
	                        " SELECT DISTINCT sgv.gfs_voyage AS voyageid, sd.gfs_cycle AS cycle " +
	                        " FROM swap_master_gfs_voyage_det sgv, swap_declar_gfs sd " +
	                        " WHERE sd.swap_id = sgv.swap_id " +
	                        " AND sd.dec_gfs_ves_id = sgv.dec_gfs_ves_id " +
	                        " AND sd.gfs_cycle = sgv.dec_gfs_voy_id " +
	                        " AND sd.gfs_sector = ? " +
	                        " AND sd.gfs_vessel = ? " +
	                        " UNION " +
	                        " SELECT DISTINCT sgv.non_gfs_voyage AS voyageid, sd.non_gfs_cycle AS cycle " +
	                        " FROM swap_master_partner_voyage_det sgv, swap_declar_partner sd " +
	                        " WHERE sd.swap_id = sgv.swap_id " +
	                        " AND sd.dec_non_gfs_ves_id = sgv.dec_non_gfs_ves_id " +
	                        " AND sd.non_gfs_cycle = sgv.dec_non_gfs_voy_id " +
	                        " AND sd.non_gfs_sector = ? " +
	                        " AND sd.non_gfs_vessel = ? " +
	                        ") " +
	                        "SELECT cvm.cycle AS cycle, " +
	                        "vs.vessel_schedule_id AS vesselScheduleId, " +
	                        "vm.vessel_name AS vesselName, " +
	                        "vs.VESSEL_CODE AS vesselCode, " +
	                        "vvs.vsl_voyage_schedule_id AS vesselVoyageScheduleId, " +
	                        "vs.service_code AS serviceCode, " +
	                        "vvsd.VSL_VOYAGE_SCHEDULE_DTL_ID AS vesselVoyageScheduleDtlId, " +
	                        "vvs.APPROVED_BY AS approvedBy, " +
	                        "vvs.PUBLISHED_BY AS publishedBy, " +
	                        "vvs.VOYAGE_ID AS voyageId, " +
	                        "vvsd.PORT_CODE AS startPort, " +
	                        "to_char(vvsd.ETA,'DD/MM/YYYY HH24:MI') AS eta, " +
	                        "vvsd.BERTH_HOUR AS berthingHour, " +
	                        "vvsd.BERTH_MIN AS berthingMin, " +
	                        "vvsd.PORT_STAY_HOUR AS portHour, " +
	                        "vvsd.PORT_STAY_MIN AS portMin, " +
	                        "vvsd.END_PORT AS endPort, " +
	                        "vvsd.port_sequence AS portSequence, " +
	                        "vvsd.DISTANCE AS distance, " +
	                        "ROUND(vvsd.SPEED::numeric,2) AS speed, " +
	                        "vvsd.STEAMING_HOUR AS steamingHour, " +
	                        "vvsd.STEAMING_MIN AS steamingMin, " +
	                        "vvsd.ROTATION_NO AS rotationNo, " +
	                        "vvsd.sendmail AS sendmail, " +
	                        "vvsd.VSL_VOY_SCH_DTL_RMKS AS remark, " +
	                        "vvsd.is_hide AS hidePortFlag, " +
	                        "vvsd.out_value AS outValue, " +
	                        "vvsd.zone_value AS zoneValue, " +
	                        "CASE WHEN vvsd.leg_dec='0' THEN '' ELSE vvsd.leg_dec END AS leg " +
	                        "FROM vessel_schedule vs, VSL_VOYAGE_SCHEDULE vvs, " +
	                        "VSL_VOYAGE_SCHEDULE_DTL vvsd, vessel_master vm, cycle_voyage_map cvm " +
	                        "WHERE vs.vessel_schedule_id = vvs.vessel_schedule_id " +
	                        "AND vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID " +
	                        "AND vm.vessel_code = vs.vessel_code " +
	                        "AND vvsd.sendmail = true  " +
	                        "AND cvm.voyageid =vvs.voyage_id "+
	                        "AND vs.service_code = ?  " +
	                        "AND vs.VESSEL_CODE = ?  " +
	                        "AND cvm.cycle IS NOT NULL  " +
	                        "AND cvm.cycle <> '' "+
	                        "ORDER BY CAST(regexp_replace(cvm.cycle, '[^0-9]', '', 'g') AS INTEGER)";


//	                List<VoyageScheduleDtlBean> vesselData =
//	                        jdbcTemplate.query(
//	                                sqlFinal,
//	                                new Object[]{sectorCode, vesselCode},
//	                                new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class)
//	                        );
	                
	                List<VoyageScheduleDtlBean> vesselData;

	                if (isIMR) {

	                    vesselData = jdbcTemplate.query(
	                            sqlFinalIMR,
	                            new Object[]{
	                                    sectorCode, vesselCode,   // gfs
	                                    sectorCode, vesselCode,   // non-gfs
	                                    sectorCode, vesselCode    // main filter
	                            },
	                            new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class)
	                    );

	                } else {

	                    vesselData = jdbcTemplate.query(
	                    		sqlFinal,
	                            new Object[]{sectorCode, vesselCode},
	                            new BeanPropertyRowMapper<>(VoyageScheduleDtlBean.class)
	                    );
	                }

	                

	                if (vesselData == null || vesselData.isEmpty()) {
	                    continue;
	                }

	                // 4. Calculate ETB / ETS
	                DateTimeFormatter formatter =
	                        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

//	                for (VoyageScheduleDtlBean dtl : vesselData) {
//
//	                    if (dtl.getEta() == null || dtl.getEta().trim().isEmpty()) {
//	                        continue;
//	                    }
//
//	                    LocalDateTime eta =
//	                            LocalDateTime.parse(dtl.getEta(), formatter);
//
//	                    int bh = Integer.parseInt(dtl.getBerthingHour());
//	                    int bm = Integer.parseInt(dtl.getBerthingMin());
//	                    int ph = Integer.parseInt(dtl.getPortHour());
//	                    int pm = Integer.parseInt(dtl.getPortMin());
//
//	                    LocalDateTime etb = eta.plusHours(bh).plusMinutes(bm);
//	                    LocalDateTime ets = etb.plusHours(ph).plusMinutes(pm);
//
//	                    dtl.setEtb(etb.format(formatter));
//	                    dtl.setEts(ets.format(formatter));
//	                }
	                
	               
	                for (int i = 0; i < vesselData.size(); i++) {

	                    VoyageScheduleDtlBean dtl = vesselData.get(i);

	                    if (dtl.getEta() == null || dtl.getEta().trim().isEmpty()) {
	                        continue;
	                    }

	                    LocalDateTime eta =
	                            LocalDateTime.parse(dtl.getEta().trim(), formatter);

	                    int bh = (dtl.getBerthingHour() == null || dtl.getBerthingHour().trim().isEmpty())
	                            ? 0 : Integer.parseInt(dtl.getBerthingHour());

	                    int bm = (dtl.getBerthingMin() == null || dtl.getBerthingMin().trim().isEmpty())
	                            ? 0 : Integer.parseInt(dtl.getBerthingMin());

	                    int ph = (dtl.getPortHour() == null || dtl.getPortHour().trim().isEmpty())
	                            ? 0 : Integer.parseInt(dtl.getPortHour());

	                    int pm = (dtl.getPortMin() == null || dtl.getPortMin().trim().isEmpty())
	                            ? 0 : Integer.parseInt(dtl.getPortMin());

	                    int sh = (dtl.getSteamingHour() == null || dtl.getSteamingHour().trim().isEmpty())
	                            ? 0 : Integer.parseInt(dtl.getSteamingHour());

	                    int sm = (dtl.getSteamingMin() == null || dtl.getSteamingMin().trim().isEmpty())
	                            ? 0 : Integer.parseInt(dtl.getSteamingMin());

	                    // ===== ETB =====
	                    LocalDateTime etb = eta.plusHours(bh).plusMinutes(bm);
	                    dtl.setEtb(etb.format(formatter));

	                    // ===== ETS =====
	                    LocalDateTime ets = etb.plusHours(ph).plusMinutes(pm);
	                    dtl.setEts(ets.format(formatter));

	                    // ===== NEXT ETA (STEAMING) =====
	                    if (i + 1 < vesselData.size()) {

	                        VoyageScheduleDtlBean nextDtl = vesselData.get(i + 1);

	                        LocalDateTime nextEta =
	                                ets.plusHours(sh)
	                                   .plusMinutes(sm);

	                        nextDtl.setEta(nextEta.format(formatter));
	                    }
	                }

	                

	                // 5. Build mail bean PER VESSEL
	                VoyageScheduleDtlBean first = vesselData.get(0);

	                VesselScheduleBean vesselHeader = new VesselScheduleBean();
	                vesselHeader.setVesselCode(first.getVesselCode());
	                vesselHeader.setServiceCode(first.getServiceCode());
	                vesselHeader.setVesselName(first.getVesselName());

	                ScheduleVoyageResultBean mailBean =
	                        new ScheduleVoyageResultBean();
	                mailBean.setVesselScheduleList(vesselHeader);
	                mailBean.setVoyageScheduleDtlList(vesselData);

	                // 6. Send mail (PER VESSEL)
//	                scheduleVoyageService.sendMailHTML(emailList, mailBean);
//
//	                combinedList.addAll(vesselData);
	                
	                if (isIMR) {

	                    // collect all IMR vessels
	                    imrCombinedList.addAll(vesselData);

	                    // header only once (first vessel)
	                    if (imrHeader == null) {
	                        imrHeader = vesselHeader;
	                    }

	                } else {

	                    // existing behavior for non-IMR
	                    scheduleVoyageService.sendMailHTML(emailList, mailBean);
	                    combinedList.addAll(vesselData);
	                }

	            }
	            
	            if (isIMR && !imrCombinedList.isEmpty()) {

	                ScheduleVoyageResultBean imrMailBean =new ScheduleVoyageResultBean();

	                imrMailBean.setVesselScheduleList(imrHeader);
	                imrMailBean.setVoyageScheduleDtlList(imrCombinedList);
	                String today =
	                        LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
	                imrMailBean.setMailSubject(
	                        "IMR SERVICE // VESSEL SCHEDULE // " + today
	                );

	                scheduleVoyageService.sendMailHTML(emailList, imrMailBean);

	                combinedList.addAll(imrCombinedList);
	            }

	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return combinedList;
	}

	@Override
	public List<String> getVesselsByService(String serviceCode) {
	    String sql = "SELECT vessel_code FROM vessel_service_master WHERE sector_code = ?";
	    return jdbcTemplate.queryForList(sql, new Object[]{serviceCode}, String.class);
	}
	
	@Override
	public List<String> getAllNonIMRServices() {
	    return jdbcTemplate.queryForList(ScheduleVoyageQueryUtil.GET_NON_IMR_SERVICE, String.class);
	}
	
}
