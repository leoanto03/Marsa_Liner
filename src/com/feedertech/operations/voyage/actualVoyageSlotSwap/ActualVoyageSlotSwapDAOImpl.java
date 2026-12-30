package com.feedertech.operations.voyage.actualVoyageSlotSwap;

import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;

@Transactional
@Repository
public class ActualVoyageSlotSwapDAOImpl implements ActualVoyageSlotSwapDAO {
	@Autowired
	JdbcTemplate jdbcTemplate;

	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	private ActualVoyageSlotSwapService actualVoyageService;
	
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageList(String voyageId) throws Exception {
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		try {
			String sql = ActualVoyageSlotSwapQueryUtil.GET_ACTUAL_VOYAGE_LIST;
			if (voyageId != null && !voyageId.isEmpty()) {
		
				sql += " voyage_id = "+ voyageId +"  and " + "created_date is not NULL  and am.activity_code ='A0004' group by v.voyage_id,s.sector_name,ve.vessel_code,am.activity_name,avt.completion_date order by created_date desc";
			} else {
				sql +=  " created_date is not NULL  and am.activity_code ='A0004' group by v.voyage_id,s.sector_name,ve.vessel_code,am.activity_name,avt.completion_date order by created_date desc";
			}
			System.out.println(sql);
			actualVoyageList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
			/*for (ActualVoyageSlotSwapHdrBean voyageBean : actualVoyageList) {
				if (voyageBean.getVoyageId() != null) {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_ACTUAL_START_END_DATE,
							voyageBean.getVoyageId(), voyageBean.getVoyageId());
					for (Map<String, Object> row : rows) {
						if (row.get("actualStartDate") != null) {
							voyageBean.setActualStartDate(row.get("actualStartDate").toString());
						}
						if (row.get("actualEndDate") != null) {
							voyageBean.setActualEndDate(row.get("actualEndDate").toString());
						}
					}
				}
			}*/
		} catch (Exception e) {
			e.printStackTrace();
		}
		return actualVoyageList;
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListDF(String voyageId) throws Exception {
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		try {
			String sql = ActualVoyageSlotSwapQueryUtil.GET_ACTUAL_VOYAGE_LIST;
			if (voyageId != null && !voyageId.isEmpty()) {
		//		and " + "" + "voyage_id in  ("
				sql += " voyage_id = "+ voyageId +"  and " + " created_date is not NULL  and am.activity_code ='A0014' group by v.voyage_id,s.sector_name,ve.vessel_code,am.activity_name  order by created_date desc";
			} else {
				sql +=   " created_date is not NULL  and am.activity_code ='A0009' group by v.voyage_id,s.sector_name,ve.vessel_code,am.activity_name,avt.completion_date order by created_date desc";
			}
			System.out.println(sql);
			actualVoyageList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
			/*for (ActualVoyageSlotSwapHdrBean voyageBean : actualVoyageList) {
				if (voyageBean.getVoyageId() != null) {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_ACTUAL_START_END_DATE,
							voyageBean.getVoyageId(), voyageBean.getVoyageId());
					for (Map<String, Object> row : rows) {
						if (row.get("actualStartDate") != null) {
							voyageBean.setActualStartDate(row.get("actualStartDate").toString());
						}
						if (row.get("actualEndDate") != null) {
							voyageBean.setActualEndDate(row.get("actualEndDate").toString());
						}
					}
				}
			}*/
		} catch (Exception e) {
			e.printStackTrace();
		}
		return actualVoyageList;
	}
	

	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListDFP(String voyageId) throws Exception {
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		try {
			String sql = ActualVoyageSlotSwapQueryUtil.GET_ACTUAL_VOYAGE_LIST;
			if (voyageId != null && !voyageId.isEmpty()) {
		//		and " + "" + "voyage_id in  ("
				sql += " voyage_id = "+ voyageId +"  and " + " created_date is not NULL  and am.activity_code ='A0014' group by v.voyage_id,s.sector_name,ve.vessel_code,am.activity_name  order by created_date desc";
			} else {
				sql +=   " created_date is not NULL  and am.activity_code ='A0014' group by v.voyage_id,s.sector_name,ve.vessel_code,am.activity_name,avt.completion_date order by created_date desc";
			}
			System.out.println(sql);
			actualVoyageList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
			/*for (ActualVoyageSlotSwapHdrBean voyageBean : actualVoyageList) {
				if (voyageBean.getVoyageId() != null) {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_ACTUAL_START_END_DATE,
							voyageBean.getVoyageId(), voyageBean.getVoyageId());
					for (Map<String, Object> row : rows) {
						if (row.get("actualStartDate") != null) {
							voyageBean.setActualStartDate(row.get("actualStartDate").toString());
						}
						if (row.get("actualEndDate") != null) {
							voyageBean.setActualEndDate(row.get("actualEndDate").toString());
						}
					}
				}
			}*/
		} catch (Exception e) {
			e.printStackTrace();
		}
		return actualVoyageList;
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListJV(String voyageId) throws Exception {
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		try {
			String sql = ActualVoyageSlotSwapQueryUtil.GET_ACTUAL_VOYAGE_LIST;
			if (voyageId != null && !voyageId.isEmpty()) {
		//		and " + "" + "voyage_id in  ("
				sql += " voyage_id = "+ voyageId +"  and " + " created_date is not NULL  and am.activity_code ='A0008' group by v.voyage_id,s.sector_name,ve.vessel_code,am.activity_name,avt.completion_date  order by created_date desc";
			} else {
				sql +=  " created_date is not NULL  and am.activity_code ='A0008' group by v.voyage_id,s.sector_name,ve.vessel_code,am.activity_name,avt.completion_date order by created_date desc";
			}
			System.out.println(sql);
			actualVoyageList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return actualVoyageList;
	}
	
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageList(ActualVoyageSlotSwapHdrBean objActualVoyageHdrBean) throws Exception {List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
	try {
		String sql = "select v.voyage_id as voyageId, s.sector_name AS sectorName, ve.vessel_code as vesselCode, "
				+ "ve.vessel_name vesselName,to_char(max(v.sch_start_date),'dd/mm/yyyy hh24:mi') scheduleStartDate, "
				+ "to_char(max(v.sch_end_date),'dd/mm/yyyy hh24:mi') scheduleEndDate,am.activity_name as activityType, get_voyage_status(v.voyage_id) as status "
				+ "from voyage v, sector_master s,vessel_master ve, activity_master am "
				+ "where am.activity_code = v.activity_code and v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code "
				+ "and v.activity_code ='A0004' ";
		
		if (objActualVoyageHdrBean.getVoyageId() != null && !objActualVoyageHdrBean.getVoyageId().isEmpty()) {
			sql += "AND v.voyage_id='" + objActualVoyageHdrBean.getVoyageId() + "' ";
		}
		if (objActualVoyageHdrBean.getActualStartDate() != null && !objActualVoyageHdrBean.getActualStartDate().isEmpty()) {
			sql += " AND v.sch_start_date::timestamp::date >= to_date('" + objActualVoyageHdrBean.getActualStartDate() + "','dd/mm/yyyy')";
		}
		if (objActualVoyageHdrBean.getActualEndDate() != null && !objActualVoyageHdrBean.getActualEndDate().isEmpty()) {
			sql += " AND  v.sch_end_date::timestamp::date <= to_date('" + objActualVoyageHdrBean.getActualEndDate() + "','dd/mm/yyyy')";
		}
		
		sql+= " group by v.voyage_id,s.sector_name,ve.vessel_code,ve.vessel_name,am.activity_name "; 
		
		actualVoyageList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
	}catch (Exception e) {
		e.printStackTrace();
	}
	return actualVoyageList;
}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListDF(ActualVoyageSlotSwapHdrBean objActualVoyageHdrBean) throws Exception {List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
	try {
		String sql = "select v.voyage_id as voyageId, s.sector_name AS sectorName, ve.vessel_code as vesselCode, "
				+ "ve.vessel_name vesselName,to_char(max(v.sch_start_date),'dd/mm/yyyy hh24:mi') scheduleStartDate, "
				+ "to_char(max(v.sch_end_date),'dd/mm/yyyy hh24:mi') scheduleEndDate,am.activity_name as activityType, get_voyage_status(v.voyage_id) as status "
				+ "from voyage v, sector_master s,vessel_master ve, activity_master am "
				+ "where am.activity_code = v.activity_code and v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code "
				+ "and v.activity_code ='A0009' ";
		
		if (objActualVoyageHdrBean.getVoyageId() != null && !objActualVoyageHdrBean.getVoyageId().isEmpty()) {
			sql += "AND v.voyage_id='" + objActualVoyageHdrBean.getVoyageId() + "' ";
		}
		if (objActualVoyageHdrBean.getActualStartDate() != null && !objActualVoyageHdrBean.getActualStartDate().isEmpty()) {
			sql += " AND v.sch_start_date::timestamp::date >= to_date('" + objActualVoyageHdrBean.getActualStartDate() + "','dd/mm/yyyy')";
		}
		if (objActualVoyageHdrBean.getActualEndDate() != null && !objActualVoyageHdrBean.getActualEndDate().isEmpty()) {
			sql += " AND  v.sch_end_date::timestamp::date <= to_date('" + objActualVoyageHdrBean.getActualEndDate() + "','dd/mm/yyyy')";
		}
		
		sql+= " group by v.voyage_id,s.sector_name,ve.vessel_code,ve.vessel_name,am.activity_name  "; 
		
		actualVoyageList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
	}catch (Exception e) {
		e.printStackTrace();
	}
	return actualVoyageList;
}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListDFP(ActualVoyageSlotSwapHdrBean objActualVoyageHdrBean) throws Exception {List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
	try {
		String sql = "select v.voyage_id as voyageId, s.sector_name AS sectorName, ve.vessel_code as vesselCode, "
				+ "ve.vessel_name vesselName,to_char(max(v.sch_start_date),'dd/mm/yyyy hh24:mi') scheduleStartDate, "
				+ "to_char(max(v.sch_end_date),'dd/mm/yyyy hh24:mi') scheduleEndDate,am.activity_name as activityType, get_voyage_status(v.voyage_id) as status "
				+ "from voyage v, sector_master s,vessel_master ve, activity_master am "
				+ "where am.activity_code = v.activity_code and v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code "
				+ "and v.activity_code ='A0014' ";
		
		if (objActualVoyageHdrBean.getVoyageId() != null && !objActualVoyageHdrBean.getVoyageId().isEmpty()) {
			sql += "AND v.voyage_id='" + objActualVoyageHdrBean.getVoyageId() + "' ";
		}
		if (objActualVoyageHdrBean.getActualStartDate() != null && !objActualVoyageHdrBean.getActualStartDate().isEmpty()) {
			sql += " AND v.sch_start_date::timestamp::date >= to_date('" + objActualVoyageHdrBean.getActualStartDate() + "','dd/mm/yyyy')";
		}
		if (objActualVoyageHdrBean.getActualEndDate() != null && !objActualVoyageHdrBean.getActualEndDate().isEmpty()) {
			sql += " AND  v.sch_end_date::timestamp::date <= to_date('" + objActualVoyageHdrBean.getActualEndDate() + "','dd/mm/yyyy')";
		}
		
		sql+= " group by v.voyage_id,s.sector_name,ve.vessel_code,ve.vessel_name,am.activity_name  "; 
		
		actualVoyageList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
	}catch (Exception e) {
		e.printStackTrace();
	}
	return actualVoyageList;
}
	
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListJV(ActualVoyageSlotSwapHdrBean objActualVoyageHdrBean) throws Exception {List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
	try {
		String sql = "select v.voyage_id as voyageId, s.sector_name AS sectorName, ve.vessel_code as vesselCode, "
				+ "ve.vessel_name vesselName,to_char(max(v.sch_start_date),'dd/mm/yyyy hh24:mi') scheduleStartDate, "
				+ "to_char(max(v.sch_end_date),'dd/mm/yyyy hh24:mi') scheduleEndDate,am.activity_name as activityType, get_voyage_status(v.voyage_id) as status "
				+ "from voyage v, sector_master s,vessel_master ve, activity_master am "
				+ "where am.activity_code = v.activity_code and v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code "
				+ "and v.activity_code ='A0008' ";
		
		if (objActualVoyageHdrBean.getVoyageId() != null && !objActualVoyageHdrBean.getVoyageId().isEmpty()) {
			sql += "AND v.voyage_id='" + objActualVoyageHdrBean.getVoyageId() + "' ";
		}
		if (objActualVoyageHdrBean.getActualStartDate() != null && !objActualVoyageHdrBean.getActualStartDate().isEmpty()) {
			sql += " AND v.sch_start_date::timestamp::date >= to_date('" + objActualVoyageHdrBean.getActualStartDate() + "','dd/mm/yyyy')";
		}
		if (objActualVoyageHdrBean.getActualEndDate() != null && !objActualVoyageHdrBean.getActualEndDate().isEmpty()) {
			sql += " AND  v.sch_end_date::timestamp::date <= to_date('" + objActualVoyageHdrBean.getActualEndDate() + "','dd/mm/yyyy')";
		}
		
		sql+= " group by v.voyage_id,s.sector_name,ve.vessel_code,ve.vessel_name,am.activity_name  "; 
		
		actualVoyageList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
	}catch (Exception e) {
		e.printStackTrace();
	}
	return actualVoyageList;
}

	@Override
	public List<ActualVoyageSlotSwapHdrBean> getVoyageList() throws Exception {
		List<ActualVoyageSlotSwapHdrBean> voyageList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_VOYAGE_LIST);
			for (Map<String, Object> row : rows) {
				ActualVoyageSlotSwapHdrBean voyageBean = new ActualVoyageSlotSwapHdrBean();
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
	public List<ActualVoyageSlotSwapHdrBean> getVoyageListDF() throws Exception {
		List<ActualVoyageSlotSwapHdrBean> voyageList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_VOYAGE_LIST_DF);
			for (Map<String, Object> row : rows) {
				ActualVoyageSlotSwapHdrBean voyageBean = new ActualVoyageSlotSwapHdrBean();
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
	public List<ActualVoyageSlotSwapHdrBean> getVoyageListDFP() throws Exception {
		List<ActualVoyageSlotSwapHdrBean> voyageList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_VOYAGE_LIST_DFP);
			for (Map<String, Object> row : rows) {
				ActualVoyageSlotSwapHdrBean voyageBean = new ActualVoyageSlotSwapHdrBean();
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
	public List<ActualVoyageSlotSwapHdrBean> getVoyageListJV() throws Exception {
		List<ActualVoyageSlotSwapHdrBean> voyageList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_VOYAGE_LIST_JV);
			for (Map<String, Object> row : rows) {
				ActualVoyageSlotSwapHdrBean voyageBean = new ActualVoyageSlotSwapHdrBean();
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
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageHdrList(String voyageId) throws Exception {
		List<ActualVoyageSlotSwapHdrBean> actualvoyageHdrList = new ArrayList<>();
		try {
			actualvoyageHdrList = jdbcTemplate.query(ActualVoyageSlotSwapQueryUtil.GET_VOYAGE_HDR_LIST, new Object[] { voyageId },
					new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return actualvoyageHdrList;
	}
	
	/*@Override
	public List<ActualVoyageDtlBean> getActualVoyageDtlList(String voyageId) throws Exception {
		List<ActualVoyageDtlBean> actualvoyagePortList = new ArrayList<ActualVoyageDtlBean>();
		List<ActualVoyageDtlBean> actualvoyageDtlList = new ArrayList<ActualVoyageDtlBean>();
		List<ActualVoyageDtlBean> resActualvoyageDtlList = new ArrayList<ActualVoyageDtlBean>();
		try {
			if (!voyageId.isEmpty() && voyageId != null) {
				actualvoyagePortList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_DTL_PORT, new Object[] { voyageId },
						new BeanPropertyRowMapper<ActualVoyageDtlBean>(ActualVoyageDtlBean.class));
				for (ActualVoyageDtlBean portBean : actualvoyagePortList) {
					Object[] params = new Object[] { voyageId, portBean.getPortSequence().toString() };
					actualvoyageDtlList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_DTL_LIST, params,
							new BeanPropertyRowMapper<ActualVoyageDtlBean>(ActualVoyageDtlBean.class));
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
	}*/

	@Override
	public List<ActualVoyageSlotSwapDtlBean> getActualVoyageDtlList(ActualVoyageSlotSwapHdrBean voyageBean) throws Exception {
		List<ActualVoyageSlotSwapDtlBean> actualvoyagePortList = new ArrayList<>();
		List<ActualVoyageSlotSwapDtlBean> actualvoyageDtlList = new ArrayList<>();
		List<ActualVoyageSlotSwapDtlBean> resActualvoyageDtlList = new ArrayList<>();
//		ActualVoyageSlotSwapDtlBean voyageDtlBean  = new ActualVoyageSlotSwapDtlBean();
		List<ActualVoyageSlotSwapHdrBean> portlist = new ArrayList<>();
//		portlist = actualVoyageService.getPortList(voyageBean);
		try {
			String etd = null;
			String berth = null;
			if (!voyageBean.getVoyageId().isEmpty() && voyageBean.getVoyageId() != null) {
				actualvoyagePortList = jdbcTemplate.query(ActualVoyageSlotSwapQueryUtil.GET_Voyage_dtl, new Object[] { voyageBean.getVoyageId() },
						new BeanPropertyRowMapper<>(ActualVoyageSlotSwapDtlBean.class));
				
				for (ActualVoyageSlotSwapDtlBean portBean : actualvoyagePortList) {
					String sql = "select to_char(to_timestamp('" + portBean.getEta() + "','dd/mm/yyyy hh24:mi')::timestamp + interval ' " + portBean.getBerthHour() + "  hours  " + portBean.getBerthMin() + " ' ,'dd/mm/yyyy hh24:mi')as berth";
					berth = jdbcTemplate.queryForObject(sql, new Object[] { }, String.class);
					String sql1 = "select to_char(to_timestamp('" + berth + "','dd/mm/yyyy hh24:mi')::timestamp + interval ' " + portBean.getStay() + "  hr' ,'dd/mm/yyyy hh24:mi')as etd";
					 etd = jdbcTemplate.queryForObject(sql1, new Object[] { }, String.class);
						portBean.setEtd(etd);
						portBean.setBerth(berth);
						resActualvoyageDtlList.add(portBean);
						
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resActualvoyageDtlList;
	}

	@Override
	public ActualVoyageSlotSwapHdrBean getCompletionDate(String voyageId) {
		ActualVoyageSlotSwapHdrBean completionDateBean = new ActualVoyageSlotSwapHdrBean();
		try {
			List<Map<String, Object>> completionDateRows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_COMPLETION_DATE, voyageId);
			for (Map<String, Object> row : completionDateRows) {
				if (row.get("completion_date") != null) {
					completionDateBean.setCompletionDate(row.get("completion_date").toString());
				}
				if (row.get("status") != null) {
					completionDateBean.setCompletionStatus(row.get("status").toString());
				}
			}
			if (completionDateRows.size() <= 0) {
				int count = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.GET_NextVoyage_Count, new Object[] { voyageId }, Integer.class);

			if(count>0)
			{
				Map<String, Object> map = jdbcTemplate.queryForMap(ActualVoyageSlotSwapQueryUtil.GET_SCH_END_DATE, voyageId);
				if (map.get("sch_end_date") != null) {
					completionDateBean.setCompletionDate(map.get("sch_end_date").toString());
					completionDateBean.setCompletionStatus("Open");
				}
			}
			
			else
			{
				Map<String, Object> map = jdbcTemplate.queryForMap(ActualVoyageSlotSwapQueryUtil.GET_SCH_END_DATE_NOt_NEXT_Voy, voyageId);
				if (map.get("sch_end_date") != null) {
					completionDateBean.setCompletionDate(map.get("sch_end_date").toString());
					completionDateBean.setCompletionStatus("Open");
				}
			}
			}
		} catch (Exception e) {

		}
		return completionDateBean;
	}
	
	@Override
	public ActualVoyageSlotSwapHdrBean getCompletionDateDF(String voyageId) {
		ActualVoyageSlotSwapHdrBean completionDateBean = new ActualVoyageSlotSwapHdrBean();
		try {
			List<Map<String, Object>> completionDateRows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_COMPLETION_DATE_DF, voyageId);
			for (Map<String, Object> row : completionDateRows) {
				if (row.get("completion_date") != null) {
					completionDateBean.setCompletionDate(row.get("completion_date").toString());
				}
				if (row.get("status") != null) {
					completionDateBean.setCompletionStatus(row.get("status").toString());
				}
			}
			if (completionDateRows.size() <= 0) {
				int count = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.GET_NextVoyage_Count, new Object[] { voyageId }, Integer.class);

			if(count>0)
			{
				Map<String, Object> map = jdbcTemplate.queryForMap(ActualVoyageSlotSwapQueryUtil.GET_SCH_END_DATE, voyageId);
				if (map.get("sch_end_date") != null) {
					completionDateBean.setCompletionDate(map.get("sch_end_date").toString());
					completionDateBean.setCompletionStatus("Open");
				}
			}
			
			else
			{
				Map<String, Object> map = jdbcTemplate.queryForMap(ActualVoyageSlotSwapQueryUtil.GET_SCH_END_DATE_NOt_NEXT_Voy, voyageId);
				if (map.get("sch_end_date") != null) {
					completionDateBean.setCompletionDate(map.get("sch_end_date").toString());
					completionDateBean.setCompletionStatus("Open");
				}
			}
			}
		} catch (Exception e) {

		}
		return completionDateBean;
	}
	

	@Override
	public ActualVoyageSlotSwapHdrBean getCompletionDateDFP(String voyageId) {
		ActualVoyageSlotSwapHdrBean completionDateBean = new ActualVoyageSlotSwapHdrBean();
		try {
			List<Map<String, Object>> completionDateRows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_COMPLETION_DATE_DF, voyageId);
			for (Map<String, Object> row : completionDateRows) {
				if (row.get("completion_date") != null) {
					completionDateBean.setCompletionDate(row.get("completion_date").toString());
				}
				if (row.get("status") != null) {
					completionDateBean.setCompletionStatus(row.get("status").toString());
				}
			}
			if (completionDateRows.size() <= 0) {
				int count = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.GET_NextVoyage_Count, new Object[] { voyageId }, Integer.class);

			if(count>0)
			{
				Map<String, Object> map = jdbcTemplate.queryForMap(ActualVoyageSlotSwapQueryUtil.GET_SCH_END_DATE, voyageId);
				if (map.get("sch_end_date") != null) {
					completionDateBean.setCompletionDate(map.get("sch_end_date").toString());
					completionDateBean.setCompletionStatus("Open");
				}
			}
			
			else
			{
				Map<String, Object> map = jdbcTemplate.queryForMap(ActualVoyageSlotSwapQueryUtil.GET_SCH_END_DATE_NOt_NEXT_Voy, voyageId);
				if (map.get("sch_end_date") != null) {
					completionDateBean.setCompletionDate(map.get("sch_end_date").toString());
					completionDateBean.setCompletionStatus("Open");
				}
			}
			}
		} catch (Exception e) {

		}
		return completionDateBean;
	}

	@Override
	public ActualVoyageSlotSwapHdrBean getCompletionDateJV(String voyageId) {
		ActualVoyageSlotSwapHdrBean completionDateBean = new ActualVoyageSlotSwapHdrBean();
		try {
			List<Map<String, Object>> completionDateRows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_COMPLETION_DATE_DF, voyageId);
			for (Map<String, Object> row : completionDateRows) {
				if (row.get("completion_date") != null) {
					completionDateBean.setCompletionDate(row.get("completion_date").toString());
				}
				if (row.get("status") != null) {
					completionDateBean.setCompletionStatus(row.get("status").toString());
				}
			}
			if (completionDateRows.size() <= 0) {
				int count = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.GET_NextVoyage_Count, new Object[] { voyageId }, Integer.class);

			if(count>0)
			{
				Map<String, Object> map = jdbcTemplate.queryForMap(ActualVoyageSlotSwapQueryUtil.GET_SCH_END_DATE, voyageId);
				if (map.get("sch_end_date") != null) {
					completionDateBean.setCompletionDate(map.get("sch_end_date").toString());
					completionDateBean.setCompletionStatus("Open");
				}
			}
			
			else
			{
				Map<String, Object> map = jdbcTemplate.queryForMap(ActualVoyageSlotSwapQueryUtil.GET_SCH_END_DATE_NOt_NEXT_Voy, voyageId);
				if (map.get("sch_end_date") != null) {
					completionDateBean.setCompletionDate(map.get("sch_end_date").toString());
					completionDateBean.setCompletionStatus("Open");
				}
			}
			}
		} catch (Exception e) {

		}
		return completionDateBean;
	}

	@Override
	public boolean closeVoyage(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		boolean status = false;
		int value =0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if (!actualVoyageHdrBean.getVoyageId().isEmpty() && !actualVoyageHdrBean.getCompletionDate().isEmpty()) {
				Object[] params = new Object[] { actualVoyageHdrBean.getVoyageId(), actualVoyageHdrBean.getCompletionDate(), "Close",userDetails.getUserId(), "AVS",actualVoyageHdrBean.getBunkerOffHireFromFo(),actualVoyageHdrBean.getBunkerOffHireFromFoRate()
						,actualVoyageHdrBean.getBunkerOffHireFromDo(),actualVoyageHdrBean.getBunkerOffHireFromDoRate(),actualVoyageHdrBean.getBunkerOffHireFromLsmgo(),actualVoyageHdrBean.getBunkerOffHireFromLsmgoRate(),actualVoyageHdrBean.getBunkerOffHireFromVlsfo(),
						actualVoyageHdrBean.getBunkerOffHireFromVlsfoRate(), actualVoyageHdrBean.getVoyageClosingDelayReason() };
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, Types.VARCHAR };
				value=jdbcTemplate.update(ActualVoyageSlotSwapQueryUtil.INSERT_ACTUAL_VOYAGE_TIME, params);
				
				if(value==1)
				status = true;
				

				// Send close voyage mail
				sendCloseVoyageMailNotify(
				    actualVoyageHdrBean.getVoyageId(),
				    actualVoyageHdrBean.getVesselName()
				);
				
				
				
				
				UserLog userLog = userlogDao.userLogForInsert(actualVoyageHdrBean, actualVoyageHdrBean.getVoyageId(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(actualVoyageHdrBean, userLog, null);

				
				int CheckvoyCount=0;
				int CheckPinCount=0;
				String emailId="";
			 List<Map<String, Object>>  voyCount = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.CheckVoyageCount, new Object[] { actualVoyageHdrBean.getVoyageId()});
				for (Map  row : voyCount) {
					CheckvoyCount = Integer.parseInt(String.valueOf( row.get("cnt")));
				}
				
						if (CheckvoyCount > 0) {
							List<Map<String, Object>> pinCount = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.CheckPinCount, new Object[] { actualVoyageHdrBean.getVoyageId() });
							for (Map row1 : pinCount) {
								CheckPinCount = Integer.parseInt(String.valueOf(row1.get("cnt")));
							}
						}
						
					if(CheckPinCount >0 ){	
						
						List<Map<String, Object>> email_id = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.getEmail, new Object[] { actualVoyageHdrBean.getVoyageId() });
						for (Map row2 : email_id) {
							emailId =  String.valueOf(row2.get("email_id")) ;
						}
				 
						
				mailNotify(actualVoyageHdrBean.getVoyageId(),emailId, "Actual Voyage Slot Swap");
					}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	
	@Override
	public boolean closeVoyageDF(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		boolean status = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if (!actualVoyageHdrBean.getVoyageId().isEmpty() && !actualVoyageHdrBean.getCompletionDate().isEmpty()) {
				Object[] params = new Object[] { actualVoyageHdrBean.getVoyageId(), actualVoyageHdrBean.getCompletionDate(), "Close",userDetails.getUserId(), "AVD",actualVoyageHdrBean.getBunkerOffHireFromFo(),actualVoyageHdrBean.getBunkerOffHireFromFoRate()
						,actualVoyageHdrBean.getBunkerOffHireFromDo(),actualVoyageHdrBean.getBunkerOffHireFromDoRate(),actualVoyageHdrBean.getBunkerOffHireFromLsmgo(),actualVoyageHdrBean.getBunkerOffHireFromLsmgoRate(),actualVoyageHdrBean.getBunkerOffHireFromVlsfo(),
						actualVoyageHdrBean.getBunkerOffHireFromVlsfoRate(), actualVoyageHdrBean.getVoyageClosingDelayReason() };
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, Types.VARCHAR  };
				jdbcTemplate.update(ActualVoyageSlotSwapQueryUtil.INSERT_ACTUAL_VOYAGE_TIME, params, types);
				status = true;
				

				// Send close voyage mail
				sendCloseVoyageMailNotify(
				    actualVoyageHdrBean.getVoyageId(),
				    actualVoyageHdrBean.getVesselName()
				);
				
				
				
				UserLog userLog = userlogDao.userLogForInsert(actualVoyageHdrBean, actualVoyageHdrBean.getVoyageId(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(actualVoyageHdrBean, userLog, null);

				
				int CheckvoyCount=0;
				int CheckPinCount=0;
				String emailId="";
			 List<Map<String, Object>>  voyCount = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.CheckVoyageCount, new Object[] { actualVoyageHdrBean.getVoyageId()});
				for (Map  row : voyCount) {
					CheckvoyCount = Integer.parseInt(String.valueOf( row.get("cnt")));
				}
				
						if (CheckvoyCount > 0) {
							List<Map<String, Object>> pinCount = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.CheckPinCount, new Object[] { actualVoyageHdrBean.getVoyageId() });
							for (Map row1 : pinCount) {
								CheckPinCount = Integer.parseInt(String.valueOf(row1.get("cnt")));
							}
						}
						
					if(CheckPinCount >0 ){	
						
						List<Map<String, Object>> email_id = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.getEmail, new Object[] { actualVoyageHdrBean.getVoyageId() });
						for (Map row2 : email_id) {
							emailId =  String.valueOf(row2.get("email_id")) ;
						}
				 
						
				mailNotify(actualVoyageHdrBean.getVoyageId(),emailId, "Actual Voyage - Dead Freight");
					}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	

	@Override
	public boolean closeVoyageDFP(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		boolean status = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if (!actualVoyageHdrBean.getVoyageId().isEmpty() && !actualVoyageHdrBean.getCompletionDate().isEmpty()) {
				Object[] params = new Object[] { actualVoyageHdrBean.getVoyageId(), actualVoyageHdrBean.getCompletionDate(), "Close",userDetails.getUserId(), "AVD",actualVoyageHdrBean.getBunkerOffHireFromFo(),actualVoyageHdrBean.getBunkerOffHireFromFoRate()
						,actualVoyageHdrBean.getBunkerOffHireFromDo(),actualVoyageHdrBean.getBunkerOffHireFromDoRate(),actualVoyageHdrBean.getBunkerOffHireFromLsmgo(),actualVoyageHdrBean.getBunkerOffHireFromLsmgoRate(),actualVoyageHdrBean.getBunkerOffHireFromVlsfo(),
						actualVoyageHdrBean.getBunkerOffHireFromVlsfoRate(), actualVoyageHdrBean.getVoyageClosingDelayReason() };
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, Types.VARCHAR  };
				jdbcTemplate.update(ActualVoyageSlotSwapQueryUtil.INSERT_ACTUAL_VOYAGE_TIME, params, types);
				status = true;
				
	            
	            // ← ADD HERE
	            sendCloseVoyageMailNotify(
	                actualVoyageHdrBean.getVoyageId(),
	                actualVoyageHdrBean.getVesselName()
	            );
				
				
				
				
				UserLog userLog = userlogDao.userLogForInsert(actualVoyageHdrBean, actualVoyageHdrBean.getVoyageId(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(actualVoyageHdrBean, userLog, null);

				
				int CheckvoyCount=0;
				int CheckPinCount=0;
				String emailId="";
			 List<Map<String, Object>>  voyCount = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.CheckVoyageCount, new Object[] { actualVoyageHdrBean.getVoyageId()});
				for (Map  row : voyCount) {
					CheckvoyCount = Integer.parseInt(String.valueOf( row.get("cnt")));
				}
				
						if (CheckvoyCount > 0) {
							List<Map<String, Object>> pinCount = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.CheckPinCount, new Object[] { actualVoyageHdrBean.getVoyageId() });
							for (Map row1 : pinCount) {
								CheckPinCount = Integer.parseInt(String.valueOf(row1.get("cnt")));
							}
						}
						
					if(CheckPinCount >0 ){	
						
						List<Map<String, Object>> email_id = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.getEmail, new Object[] { actualVoyageHdrBean.getVoyageId() });
						for (Map row2 : email_id) {
							emailId =  String.valueOf(row2.get("email_id")) ;
						}
				 
						
				mailNotify(actualVoyageHdrBean.getVoyageId(),emailId, "Actual Voyage - Dead Freight");
					}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	
	@Override
	public boolean closeVoyageJV(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		boolean status = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if (!actualVoyageHdrBean.getVoyageId().isEmpty() && !actualVoyageHdrBean.getCompletionDate().isEmpty()) {
				Object[] params = new Object[] { actualVoyageHdrBean.getVoyageId(), actualVoyageHdrBean.getCompletionDate(), "Close",userDetails.getUserId(), "AVJV",actualVoyageHdrBean.getBunkerOffHireFromFo(),actualVoyageHdrBean.getBunkerOffHireFromFoRate()
						,actualVoyageHdrBean.getBunkerOffHireFromDo(),actualVoyageHdrBean.getBunkerOffHireFromDoRate(),actualVoyageHdrBean.getBunkerOffHireFromLsmgo(),actualVoyageHdrBean.getBunkerOffHireFromLsmgoRate(),actualVoyageHdrBean.getBunkerOffHireFromVlsfo(),
						actualVoyageHdrBean.getBunkerOffHireFromVlsfoRate(), actualVoyageHdrBean.getVoyageClosingDelayReason() };
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, Types.VARCHAR };
				jdbcTemplate.update(ActualVoyageSlotSwapQueryUtil.INSERT_ACTUAL_VOYAGE_TIME, params, types);
				status = true;
				

				// Send close voyage mail
				sendCloseVoyageMailNotify(
				    actualVoyageHdrBean.getVoyageId(),
				    actualVoyageHdrBean.getVesselName()
				);
				
				
				
				UserLog userLog = userlogDao.userLogForInsert(actualVoyageHdrBean, actualVoyageHdrBean.getVoyageId(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(actualVoyageHdrBean, userLog, null);

				
				int CheckvoyCount=0;
				int CheckPinCount=0;
				String emailId="";
			 List<Map<String, Object>>  voyCount = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.CheckVoyageCount, new Object[] { actualVoyageHdrBean.getVoyageId()});
				for (Map  row : voyCount) {
					CheckvoyCount = Integer.parseInt(String.valueOf( row.get("cnt")));
				}
				
						if (CheckvoyCount > 0) {
							List<Map<String, Object>> pinCount = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.CheckPinCount, new Object[] { actualVoyageHdrBean.getVoyageId() });
							for (Map row1 : pinCount) {
								CheckPinCount = Integer.parseInt(String.valueOf(row1.get("cnt")));
							}
						}
						
					if(CheckPinCount >0 ){	
						
						List<Map<String, Object>> email_id = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.getEmail, new Object[] { actualVoyageHdrBean.getVoyageId() });
						for (Map row2 : email_id) {
							emailId =  String.valueOf(row2.get("email_id")) ;
						}
				 
						
				mailNotify(actualVoyageHdrBean.getVoyageId(),emailId, "Actual Voyage - Dead Freight");
					}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	
	@Override
	public ActualVoyageSlotSwapHdrBean getQuantity(String voyageId) {
		ActualVoyageSlotSwapHdrBean feedbackActualVoyageBean = new ActualVoyageSlotSwapHdrBean();
		try {
			/*int CheckvoyCount = 0;
	
			List<Map<String, Object>> voyCount = jdbcTemplate.queryForList(ActualVoyageQueryUtil.CheckVoyageCount_actual, new Object[] {voyageId });
			for (Map row : voyCount) {
				CheckvoyCount = Integer.parseInt(String.valueOf(row.get("cnt")));
			}*/

			feedbackActualVoyageBean = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.GET_ACTUAL_VOYAGE, new Object[] { voyageId }, new BeanPropertyRowMapper<>(
					ActualVoyageSlotSwapHdrBean.class));
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return feedbackActualVoyageBean;
	}
	
	public static void mailNotify1(String voyage,String voyageId,String header,String emailId, String screen) {
		try{
			/*Properties props = System.getProperties();
			Session session = Session.getInstance(props);
			Message msg = new MimeMessage(session);
			msg.setFrom(new InternetAddress(emailId.ge); */
				final Email email = new Email();
				String[] tempToEmailId = new String[] { emailId };
				StringBuffer sb = new StringBuffer();
				String path = "";
				String toCCMailIds = "gowtham@paragondynamics.in";
				String[] ccEmailAddress = toCCMailIds.split(",");
				sb.append("<html><body>");
				sb.append("<div>Dear  Team,</div><br>");
				sb.append("<div style=\"width:100%;color:black;\">"+voyage);
				sb.append("<div></div><br>");
				sb.append("<div style=\"width:100%;color:black;\">" + voyageId +" in "+ screen + "</div></body></html>");
				email.setBodyHtml(sb.toString());
				email.setFromEmailAddress("appinfo@marsaocean.com");
				email.setToEmailAddress(tempToEmailId);
				 email.setCcEmailAddress(ccEmailAddress);
				email.setSubject(  screen+" "+ " Updated"+" "+header );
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
	
	public static void mailNotify(String voyageId,String emailId, String screen) {
		try{

				final Email email = new Email();
				String[] tempToEmailId = new String[] { "appsupport@marsaocean.com" };
				StringBuffer sb = new StringBuffer();
				String path = "";
				String toCCMailIds = "marsafeeders@gmail.com,"+emailId;
				String[] ccEmailAddress = toCCMailIds.split(",");
				sb.append("<html><body>");
				sb.append("<div>Dear Commercial Team,</div><br>");
				sb.append("<div style=\"width:100%;color:red;\">" + voyageId +" voyage closed through "+ screen+" . Still Bunker PIN not generated " + "</div></body></html>");
				email.setBodyHtml(sb.toString());
				email.setFromEmailAddress("appinfo@marsaocean.com");
				email.setToEmailAddress(tempToEmailId);
				 email.setCcEmailAddress(ccEmailAddress);
				email.setSubject(  voyageId + "  Voyage Closed . Still Bunker PIN not generated " );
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
	        email.setFromEmailAddress(" appinfo@marsaocean.com");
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

	        // Console table

	        // Thread ONLY for mail sending
	        final Email finalEmail = email;
	        new Thread(new Runnable() {
	            @Override
	            public void run() {
	                try {
	                    MailUtility.sendMail(finalEmail, ""); 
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
	public void excellexport(ActualVoyageSlotSwapResultBean objWholeData, String filepath) {
		// TODO Auto-generated method stub

	}

	@Override
	public String getAverageSpeed(ActualVoyageSlotSwapHdrBean voyageBean) {
		double avarageSpeed = 0;
		double totSpeed = 0;
		int voyageCount = 0;
		String voyageId = "";
		try {
			List<ActualVoyageSlotSwapHdrBean> speedList = jdbcTemplate.query(ActualVoyageSlotSwapQueryUtil.GET_AVG_SPEED, new Object[] { voyageBean.getVoyageId()  }, new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
			for (ActualVoyageSlotSwapHdrBean obj : speedList) {
				if (voyageCount < 6) {
					System.out.println("voyage" + obj.getVoyageId());
					System.out.println("speed" + obj.getSpeed());
//					if (voyageId.isEmpty() || !voyageId.equalsIgnoreCase(obj.getVoyageId())) {
						voyageId = obj.getVoyageId();
						voyageCount++;
//					}
						totSpeed += obj.getSpeed();
						System.out.println("voyage" + obj.getVoyageId());
						System.out.println("totspeed" + totSpeed);
						
					
				}
			}
			if(speedList.size() > 0)
			avarageSpeed = totSpeed / voyageCount;
			System.out.println("avarageSpeed" + avarageSpeed);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return avarageSpeed + "";
	}

	@Override
	public ActualVoyageSlotSwapHdrBean checkVoyage(String voyageId) {
		ActualVoyageSlotSwapHdrBean actualVoyageHdrBean =new ActualVoyageSlotSwapHdrBean();
		int	checkVoyageCnt =0;
		try{
			String vesselopr = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.VOYAGE_OPERATOR, new Object[] { voyageId }, String.class);
			String vesseloperator = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.VOYAGE_OPERATOR1, new Object[] { voyageId }, String.class);
			String vesselactivity = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.VOYAGE_ACTIVITY, new Object[] { voyageId }, String.class);
			actualVoyageHdrBean.setVesselactivity(vesselactivity);
			try{
			String companycode = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.COMPANY_CODE, new Object[] {voyageId }, String.class);
			actualVoyageHdrBean.setCompanyCode(companycode);
			}
			catch(Exception e)
			{
				
			}
			
			actualVoyageHdrBean.setVesselOpr(vesseloperator);
			actualVoyageHdrBean.setVesselOwner(vesselopr);
			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.checkVoyageReport, new Object[] {  voyageId });
				for (Map row : rows) {
				 	checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
				 	if(checkVoyageCnt == 0){
						Integer status = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.CHECK_ESTIMATES_COUNT, new Object[] { voyageId }, Integer.class);
				 		if(status == 1){

							String estimatecode = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.ESTIMATES_CODE, new Object[] { voyageId }, String.class);
							actualVoyageHdrBean.setEstimatecode(estimatecode);
				 			actualVoyageHdrBean.setApproveflag(true);
				 			actualVoyageHdrBean.setSaveflag(false);
				 		}else{
				 			
				 			actualVoyageHdrBean.setSaveflag(true);
				 			actualVoyageHdrBean.setApproveflag(false);
				 		}
				 	}else {
				 		Integer status = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.CHECK_ESTIMATES_COUNT, new Object[] { voyageId }, Integer.class);
				 		if(status == 1){
				 			String estimatecode = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.ESTIMATES_CODE, new Object[] { voyageId }, String.class);
							actualVoyageHdrBean.setEstimatecode(estimatecode);
				 			actualVoyageHdrBean.setApprovethirdpartyflag(true);
				 			actualVoyageHdrBean.setSavethirdpartyflag(false);

				 		}else{
				 			
				 			actualVoyageHdrBean.setSavethirdpartyflag(true);
				 			actualVoyageHdrBean.setApprovethirdpartyflag(false);

				 		}
				 	}
				}
				
		
			
		}catch(DataAccessException e){
			e.printStackTrace();
		}
		 
		return actualVoyageHdrBean;
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListfordash(String voyageId) throws Exception {
		
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>(); 
		List<ActualVoyageSlotSwapHdrBean> actualVoyageListCopy = new ArrayList<>(); 
		ActualVoyageSlotSwapHdrBean actVoyage =  new ActualVoyageSlotSwapHdrBean();
		ActualVoyageSlotSwapHdrBean arrtVoyage =  new ActualVoyageSlotSwapHdrBean();
		int actVoyageCount;
		int arrtVoyageCount;
		boolean delete = false;

		try {
			
			actualVoyageListCopy  = jdbcTemplate.query(ActualVoyageSlotSwapQueryUtil.getActualVoyageListfordash, new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
				
			
			for (ActualVoyageSlotSwapHdrBean voyageBean : actualVoyageListCopy) {		    
			  
				if (voyageBean.getVoyageId() != null) {
					
					actVoyageCount = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.Get_actual_check_count,Integer.class,voyageBean.getVoyageId());
					
					arrtVoyageCount = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.Get_arrived_rpt_count,Integer.class,voyageBean.getVoyageId());
					
					
					if(actVoyageCount == 0 && arrtVoyageCount == 0){				
						voyageBean.setIndex(1);	//delete	
					}else{
						voyageBean.setIndex(0); //add
					}
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_ACTUAL_START_END_DATE,
							voyageBean.getVoyageId(), voyageBean.getVoyageId());
					for (Map<String, Object> row : rows) {
						if (row.get("actualStartDate") != null) {
							voyageBean.setActualStartDate(row.get("actualStartDate").toString());
						}
						if (row.get("actualEndDate") != null) {
							voyageBean.setActualEndDate(row.get("actualEndDate").toString());
						}
					}
					
					
					if(actVoyageCount>0){
						//	actVoyage = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.Get_actual_check,new BeanPropertyRowMapper(ActualVoyageHdrBean.class),voyageBean.getVoyageId());
						voyageBean.setCompletionDate(actVoyage.getCompletionDate());
						voyageBean.setCompletionStatus(actVoyage.getCompletionStatus());
					}
					
					arrtVoyageCount = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.Get_arrived_rpt_count,Integer.class,voyageBean.getVoyageId());
										
					if(arrtVoyageCount>0){
						//	arrtVoyage = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.Get_arrived_rpt,new BeanPropertyRowMapper(ActualVoyageHdrBean.class),voyageBean.getVoyageId());				
						voyageBean.setCompletionDate(arrtVoyage.getCompletionDate());
						voyageBean.setCompletionStatus(arrtVoyage.getCompletionStatus());
					}					
					
				
				}
				
			
			}
			
			
			
			for (int i = 0; i<actualVoyageListCopy.size(); i++) { //add into the list
				
				if(actualVoyageListCopy.get(i).getIndex() != null ){
					if(actualVoyageListCopy.get(i).getIndex() == 0){
						actualVoyageList.add(actualVoyageListCopy.get(i));
					}
				}
								
				
			}			
			
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return actualVoyageList;
	}

	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyagecopyList() throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>(); 		
		try{
			actualVoyageList  = jdbcTemplate.query(ActualVoyageSlotSwapQueryUtil.getActualVoyageLists,new Object[] {userDetails.getUserId(),userDetails.getUserId()}, new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return actualVoyageList;
	}

	@Override
	public ActualVoyageSlotSwapResultBean save(ActualVoyageSlotSwapHdrBean save) throws Exception {
		
		ActualVoyageSlotSwapResultBean ResultBean =  new ActualVoyageSlotSwapResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try{
			if(save.getVoyageId() != null){
				jdbcTemplate.update(ActualVoyageSlotSwapQueryUtil.saveactualVoyageList, new Object[] {save.getVoyageId(),userDetails.getUserId(),userDetails.getUserId()});
				ResultBean.setSuccess(true);
			}
			
			
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return ResultBean;
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageDashBoard() throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>(); 		
		try{
			actualVoyageList  = jdbcTemplate.query(ActualVoyageSlotSwapQueryUtil.getActualVoyage_DashBoard,new Object[]{}, new BeanPropertyRowMapper<>(ActualVoyageSlotSwapHdrBean.class));
			System.out.println("Manager DashBoard Query :- "+ActualVoyageSlotSwapQueryUtil.getActualVoyage_DashBoard);
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return actualVoyageList;
	}
	

@Override
	public String getvesselFromVoyage(String voyageId) {
		String vessel = "";
		try {
			if(voyageId!=null){
				Map vesselReq = jdbcTemplate.queryForMap(ActualVoyageSlotSwapQueryUtil.GET_Vessel_by_voyage, new Object[] { voyageId });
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
		if(voyageId!=null){
			status = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.CHECK_SHIFT_BOOKING_DONE,String.class,voyageId,voyageId,voyageId,voyageId,voyageId);

			}
	} catch (Exception e) {
		e.printStackTrace();
	}

	return status;

}

@Override
	public List<ActualVoyageSlotSwapHdrBean> getPortList(ActualVoyageSlotSwapHdrBean VoyageBean) throws Exception {
		List<ActualVoyageSlotSwapHdrBean> portList = new ArrayList<>();
		
		String sectorId = "";int seq=1;
		if (VoyageBean.getSectorId() != null) {
			sectorId = VoyageBean.getSectorId();
		}
		try {
//			if(sectorId.equalsIgnoreCase("ADHOC-SIN")){
			if(sectorId.matches("ADHOC-SIN|ADHOC AGI|ADHOCFME|ADHOCCISC")){	
				List<Map<String, Object>> portRows=jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.SELECT_PORT_MASTER);
				for(Map<String, Object> row:portRows){
					ActualVoyageSlotSwapHdrBean voyagePortBean = new ActualVoyageSlotSwapHdrBean();
					voyagePortBean.setFromPort(row.get("fromPort").toString());
					if(seq>1){
						voyagePortBean.setToPort(row.get("fromPort").toString());
					}
					voyagePortBean.setPortSequence(seq);
					seq++;
					portList.add(voyagePortBean);
				}
			}else{
				List<Map<String, Object>> portRow = jdbcTemplate.queryForList(ActualVoyageSlotSwapQueryUtil.GET_PORT_LIST, sectorId);
				for (Map<String, Object> row : portRow) {
					ActualVoyageSlotSwapHdrBean voyaggePortBean = new ActualVoyageSlotSwapHdrBean();
					if (row.get("PORT_ID") != null)
						voyaggePortBean.setFromPort(row.get("PORT_ID").toString());
					if (row.get("to_port") != null)
						voyaggePortBean.setToPort(row.get("to_port").toString());
					
					if (row.get("SL_NO") != null)
						voyaggePortBean.setPortSequence(Integer.parseInt(row.get("SL_NO").toString()));
					
					voyaggePortBean.setBerthingHour(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("berth_hour"))));
					voyaggePortBean.setBerthingMin(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("berth_min"))));
					voyaggePortBean.setPortStayHour(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("port_stay_hour"))));
					voyaggePortBean.setPortStayMin(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("port_stay_min"))));
//					voyaggePortBean.setSpeed(Math.round((int)CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("speed")))));
					/*if (!voyaggePortBean.getDistance().isEmpty() && voyaggePortBean.getDistance() != null)
						voyaggePortBean.setDistance(Math.round(Float.parseFloat(voyaggePortBean.getDistance())) + "");
					*/
					portList.add(voyaggePortBean);
			}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@Override
	public String getStartCompDate(String voyageId) {
		String startDate = new String();
		try{
			startDate = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.getStartDate, new Object[] {voyageId}, String.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return startDate;
	}

	
	
	
	
	
	@Override
	public ActualVoyageSlotSwapResultBean checkVoyageNextPrtSelected(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) {
		ActualVoyageSlotSwapResultBean beanReturn = new ActualVoyageSlotSwapResultBean();
		Integer voyDepCount = 0;
		Integer deptExist = 0;
		Integer startDate = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try{

			deptExist = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.checkDeptExist, new Object[] { actualVoyageHdrBean.getVoyageId() }, Integer.class);

			String voyageType = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.getVoyageType, new Object[] { actualVoyageHdrBean.getVoyageId() }, String.class);

			if (deptExist > 0 && voyageType.equalsIgnoreCase("S")) { 
				voyDepCount = jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.checkDeptVoyageExist, new Object[] { actualVoyageHdrBean.getVoyageId(), actualVoyageHdrBean.getVoyageId() }, Integer.class);
				if (voyDepCount == 0) {
					beanReturn.setSuccess(true);
				} else {

					beanReturn.setSuccess(true);

				}
			}else if(!voyageType.equalsIgnoreCase("S")) {
				beanReturn.setSuccess(true);
			} else {
				
				beanReturn.setSuccess(true);
				
			}
			
			/*
				 * else { startDate =
				 * jdbcTemplate.queryForObject(ActualVoyageSlotSwapQueryUtil.
				 * checkVoyageNextPrtSelected, new Object[] {
				 * actualVoyageHdrBean.getVoyageId() }, Integer.class); if
				 * (startDate == 0) { beanReturn.setSuccess(false); beanReturn.
				 * setMessage("No port are selected as Next Voyage port, please select the next voyage port and then try to close the voyage"
				 * ); } else { beanReturn.setSuccess(true); } }
				 */
		}catch(Exception e){
			e.printStackTrace();
		}
		return beanReturn;
	}
}

