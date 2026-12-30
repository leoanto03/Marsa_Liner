package com.feedertech.operations.loading.slotMessage;

import java.lang.reflect.Field;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.model.SlotMessageDTO;
import com.feedertech.common.model.SlotMessageResultBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.tdrconvert.TdrConvertQueryUtil;
import com.feedertech.operations.loading.flsSlotVariance.FlsSlotVarianceDAO;
import com.feedertech.operations.loading.flsSlotVariance.FlsSlotVarianceSlotBean;

@Repository
public class SlotMessageDAOImpl implements SlotMessageDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SlotMessageDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	ServletContext servletContext;
	
	@Autowired
	FlsSlotVarianceDAO objFlsSlotVarianceDAO;

	@SuppressWarnings("deprecation")
	/*
	 * //private final static Logger LOGGER =
	 * LoggerFactory.getLogger(VesselMasterDAOImpl.class);
	 */
	@Override
	public List<SlotMessageDTO> getSlotMessageList(int limit, int offset) throws Exception {
		List<SlotMessageDTO> objSlotMessageList = new ArrayList<>();
		try {
			objSlotMessageList = jdbcTemplate.query(MessageSlotQueryUtil.GET_MESSAGE_SLOT_LIST, new BeanPropertyRowMapper<>(
					SlotMessageDTO.class));
			
			try {
				SlotMessageDTO beanLog = new SlotMessageDTO();
				auditLogDao.auditLogForInsertList(beanLog, "", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objSlotMessageList;
	}

	@Override
	public List<SelectivityBean> getServiceList() throws Exception {
		List<SelectivityBean> objServiceList = new ArrayList<>();
		try {
			objServiceList = jdbcTemplate.query(MessageSlotQueryUtil.GET_SERVICE_LIST, new BeanPropertyRowMapper<>(
					SelectivityBean.class));

		} catch (Exception e) {

		}
		return objServiceList;
	}

	@Override
	public List<SelectivityBean> getmloList() throws Exception {
		List<SelectivityBean> objMloList = new ArrayList<>();
		try {
			objMloList = jdbcTemplate.query(MessageSlotQueryUtil.GET_MLO_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {

		}
		return objMloList;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<String> getContainerNoList(String voyage,String pol,int polSeq) throws Exception {
		List<String> containerNoList = new ArrayList<>();
		try {
//			System.out.println(voyage+" "+pol+" "+polSeq);
			containerNoList = jdbcTemplate.query(SlotMessageQueryUtil.GET_CONTAINER_NO, new Object[] { voyage,pol,polSeq },new RowMapper() {
			      @Override
				public Object mapRow(ResultSet resultSet, int i) throws SQLException {
			          return resultSet.getString(1);
			        }
			      });
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return containerNoList;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<String> getTransContainerNoList(String voyage,String pol,String pod,String mlo) throws Exception {
		List<String> containerNoList = new ArrayList<>();
		try {
		 
			containerNoList = jdbcTemplate.query(SlotMessageQueryUtil.GET_TRANS_CONTAINER_NO, new Object[] { voyage,pol,pod,mlo },new RowMapper() {
			      @Override
				public Object mapRow(ResultSet resultSet, int i) throws SQLException {
			          return resultSet.getString(1);
			        }
			      });
			
			

		} catch (Exception e) {

		}
		return containerNoList;
	}

	@Override
	public List<SelectivityBean> getVesselList() throws Exception {
		List<SelectivityBean> objVesselList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MessageSlotQueryUtil.GET_VESSEL_LIST);

			for (Map<String, Object> row : rows) {
				SelectivityBean objSelectivityBean = new SelectivityBean();
				objSelectivityBean.setId((String) row.get("vesselCode"));
				objSelectivityBean.setText((String) row.get("vesselName"));
				objVesselList.add(objSelectivityBean);

			}

		} catch (Exception e) {

		}
		return objVesselList;
	}

	@Override
	public List<SelectivityBean> getVoyageList(String vesselCode) throws Exception {
		List<SelectivityBean> objVoyageList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MessageSlotQueryUtil.GET_VOYAGE_LIST, vesselCode);

			for (Map<String, Object> row : rows) {
				SelectivityBean objSelectivityBean = new SelectivityBean();
				objSelectivityBean.setId((String) row.get("VOYAGE_ID"));
				objSelectivityBean.setText((String) row.get("VOYAGE_ID"));
				objVoyageList.add(objSelectivityBean);
			}
		} catch (Exception e) {

		}
		return objVoyageList;
	}

	@Override
	public List<SelectivityBean> getPolList(String voyageId, boolean isAgent, String portList) throws Exception {
		List<SelectivityBean> objPolList = new ArrayList<>();
		List<Map<String, Object>> rows = null;
		try {


			if (!isAgent) {
				rows = jdbcTemplate.queryForList(MessageSlotQueryUtil.GET_POL_LIST(null), new Object[] { voyageId });
			} else if (!portList.equalsIgnoreCase(null)) {
				rows = jdbcTemplate.queryForList(MessageSlotQueryUtil.GET_POL_LIST(portList), new Object[] { voyageId });
			}

			for (Map<String, Object> row : rows) {
				SelectivityBean objSelectivityBean = new SelectivityBean();
				objSelectivityBean.setId((String) row.get("port_seq_code"));
				objSelectivityBean.setText((String) row.get("port_seq_code"));
				objPolList.add(objSelectivityBean);
			}
		} catch (Exception e) {

		}
		return objPolList;
	}

	@Override
	public int checkPort(String portCode) throws Exception {
		int isPort = 0;
		try {
			isPort = jdbcTemplate.queryForInt(MessageSlotQueryUtil.CHECK_PORT, new Object[] { portCode });

		} catch (Exception e) {

		}
		return isPort;
	}

	@Override
	public int checkPortSeq(String portCode, int portSeq, String voyage) throws Exception {
		int isPort = 0;
		try {
			isPort = jdbcTemplate.queryForInt(MessageSlotQueryUtil.CHECK_PORT_SEQ, new Object[] { voyage, portSeq, portCode });

		} catch (Exception e) {

		}
		return isPort;
	}

	@Override
	public int checkSlot(String slotCode) throws Exception {
		int isSlot = 0;
		try {
			isSlot = jdbcTemplate.queryForInt(MessageSlotQueryUtil.CHECK_SLOT, new Object[] { slotCode });

		} catch (Exception e) {

		}
		return isSlot;
	}

	@Override
	public int checkSubSlot(String slotCode) throws Exception {
		int isSlot = 0;
		try {
			isSlot = jdbcTemplate.queryForInt(MessageSlotQueryUtil.CHECK_SUB_SLOT, new Object[] { slotCode });

		} catch (Exception e) {

		}
		return isSlot;
	}

	@Override
	public int checkVessel(String vesselCode) throws Exception {
		int isVessel = 0;
		try {
			isVessel = jdbcTemplate.queryForInt(MessageSlotQueryUtil.CHECK_VESSEL, new Object[] { vesselCode, vesselCode });

		} catch (Exception e) {

		}
		return isVessel;
	}

	@Override
	public int checkVoyage(String voyageCode) throws Exception {
		int isVoyage = 0;
		try {
			isVoyage = jdbcTemplate.queryForInt(MessageSlotQueryUtil.CHECK_VOYAGE, new Object[] { voyageCode });

		} catch (Exception e) {

		}
		return isVoyage;
	}

	@Override
	public int checkVoyageVessel(String vessel,String voyageCode) throws Exception {
		int isVoyage = 0;
		try {
			isVoyage = jdbcTemplate.queryForInt(MessageSlotQueryUtil.CHECK_VOYAGE_SLOT, new Object[] { vessel,vessel,voyageCode });

		} catch (Exception e) {

		}
		return isVoyage;
	}
	
	@Override
	public List<SelectivityBean> getpodList(String voyageId, boolean isAgent, String portList) throws Exception {
		List<SelectivityBean> objPodList = new ArrayList<>();
		List<Map<String, Object>> rows = null;
		try {


			if (!isAgent) {
				rows = jdbcTemplate.queryForList(MessageSlotQueryUtil.GET_POD_LIST);
			} else if (!portList.equalsIgnoreCase(null)) {
				rows = jdbcTemplate.queryForList(MessageSlotQueryUtil.GET_POD_LIST);
			}

			for (Map<String, Object> row : rows) {
				SelectivityBean objSelectivityBean = new SelectivityBean();
				objSelectivityBean.setId(row.get("port_code").toString());
				objSelectivityBean.setText(row.get("port_code").toString());
				objPodList.add(objSelectivityBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPodList;
	}

	@Override
	public boolean deleteSlotMessageRow(String slotMessageDtlId) throws Exception {
		boolean result = false;
		int status = 0;
		try {
			/*
			 * status =
			 * jdbcTemplate.update(MessageSlotQueryUtil.DELETE_SLOT_MESSAGE,
			 * slotMessageDtlId);
			 */
			result = true;
		} catch (Exception e) {

		}
		return result;
	}

	@Override
	public List<SlotMessageDTO> getNotMappedCustomerSlotList(SlotMessageBean slotMessageBean) {
		// TODO Auto-generated method stub
		List<SlotMessageDTO> objSlotMessageList = new ArrayList<>();
		String vesselName = "";
		try {

			/*
			 * List<Map<String, Object>> rows =
			 * jdbcTemplate.queryForList(MessageSlotQueryUtil.GETVESSELNAME, new
			 * Object[] { slotMessageBean.getVesselCode() }); for (Map row :
			 * rows) { vesselName = String.valueOf(row.get("vesselName")); }
			 */
//			System.out.println("slot=" + slotMessageBean.getVesselCode());
			String whereCondition = searchSlot(slotMessageBean, slotMessageBean.getVesselCode());

			String queryBuilder = MessageSlotQueryUtil.GET_NOT_MAPPED_SLOT_LIST + " and " + whereCondition;
			// Default List For Displaying Results For Testing
//			System.out.println(queryBuilder);

			objSlotMessageList = jdbcTemplate.query(queryBuilder, new BeanPropertyRowMapper<>(SlotMessageDTO.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return objSlotMessageList;
	}

	@Override
	public List<SlotMessageDTO> getFilteredSlotMessageList(SlotMessageBean slotMessageBean) {
		List<SlotMessageDTO> objSlotMessageList = new ArrayList<>();
		String vesselName = "";
		try {

			/*
			 * List<Map<String, Object>> rows =
			 * jdbcTemplate.queryForList(MessageSlotQueryUtil.GETVESSELNAME, new
			 * Object[] { slotMessageBean.getVesselCode() }); for (Map row :
			 * rows) { vesselName = String.valueOf(row.get("vesselName")); }
			 */
//			System.out.println("slot=" + slotMessageBean.getPol() + "=" + slotMessageBean.getPolSeqNumber());
			String whereCondition = searchSlot(slotMessageBean, slotMessageBean.getVesselCode());
//			System.out.println("Condition: " + whereCondition);

			String queryBuilder = MessageSlotQueryUtil.GET_FILTERED_SLOT_MESSAGE_LIST + "and " + whereCondition+" ) as temp" ;
			// Default List For Displaying Results For Testing
//			System.out.println(queryBuilder);

			objSlotMessageList = jdbcTemplate.query(queryBuilder, new BeanPropertyRowMapper<>(SlotMessageDTO.class));
//			System.out.println("Slot list Size: "+objSlotMessageList.size());
			
			
			try {
				SlotMessageDTO beanLog = new SlotMessageDTO();
				auditLogDao.auditLogForInsertList(beanLog, "", "", "Search");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objSlotMessageList;
	}

	public String search(SlotMessageBean slotMessageBean) throws SQLException {
//		System.out.println("search metthod");
		String whereCond = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean agentId = userDetails.isAgent();
		String location = userDetails.getCompanyCode();
		if (("").equals(slotMessageBean.getVesselCode())) {
			whereCond = whereCond + " upper(replace(dt.container_no,' ',''))  like '%" + slotMessageBean.getContainerNo().trim().toUpperCase() + "%'";
		} else {
			whereCond = " hdr.VOYAGE_NO='" + slotMessageBean.getVoyageCode().trim() + "'";

			if (!("").equals(slotMessageBean.getVesselCode()) && (slotMessageBean.getVoyageCode() == null || ("").equals(slotMessageBean.getVoyageCode().trim()))) {

				whereCond = whereCond + "and hdr.VOYAGE_NO like'" + slotMessageBean.getVesselCode().trim() + "%'";
			}
			if (slotMessageBean.getPol() != null && !("").equals(slotMessageBean.getPol().trim())) {
				whereCond = whereCond + "and dt.POL ='" + slotMessageBean.getPol().trim() + "'";
			}
			if (slotMessageBean.getPolIso() != null && !("").equals(slotMessageBean.getPolIso().trim())) {
				whereCond = whereCond + "and dt.POL in(VALUES(" + slotMessageBean.getPolIso().trim().replace("','", "'),('") + "))";
			}
			if (slotMessageBean.getPolSeqNumber() != null && !("").equals(slotMessageBean.getPolSeqNumber().trim())) {
				whereCond = whereCond + "and dt.POL_SEQ ='" + slotMessageBean.getPolSeqNumber().trim() + "'";
			}
			if (slotMessageBean.getPod() != null && !("").equals(slotMessageBean.getPod().trim())) {
				whereCond = whereCond + "and dt.POD  = '" + slotMessageBean.getPod().trim() + "'";
			}
			if (slotMessageBean.getPodIso() != null && !("").equals(slotMessageBean.getPodIso().trim())) {
				whereCond = whereCond + "and dt.POD in(VALUES(" + slotMessageBean.getPodIso().trim().replace("','", "'),('") + "))";
			}
			if (slotMessageBean.getFpod() != null && !("").equals(slotMessageBean.getFpod().trim())) {
				whereCond = whereCond + "and dt.FPOD  = '" + slotMessageBean.getFpod().trim() + "'";
			}
			if (slotMessageBean.getMlo() != null && !("").equals(slotMessageBean.getMlo().trim())) {
				whereCond = whereCond + "and dt.MLO_CODE  = '" + slotMessageBean.getMlo().trim() + "'";
			}
			if (slotMessageBean.getSlotAC() != null && !("").equals(slotMessageBean.getSlotAC().trim())) {
				whereCond = whereCond + "and dt.SLOT  = '" + slotMessageBean.getSlotAC().trim() + "'";
			}
			
			if (slotMessageBean.getReportDate() != null && !("").equals(slotMessageBean.getReportDate().trim())) {
				
				whereCond = whereCond + "and to_char(hdr.created_dt,'dd/mm/yyyy')  = '" + slotMessageBean.getReportDate() + "'";
			}
			if (slotMessageBean.getContainerNo() != null && !("").equals(slotMessageBean.getContainerNo().trim())) {
				whereCond = whereCond + "and dt.container_no  like '%" + slotMessageBean.getContainerNo().trim() + "%'";
			}	if(agentId){
				 String portstr=userDetails.getUserPortStr(); 
					if (location.equalsIgnoreCase("C0028") && !userId.equalsIgnoreCase("M001")) {
						if (slotMessageBean.getPol() == null || ("").equals(slotMessageBean.getPol().trim())
								|| slotMessageBean.getPol().trim().isEmpty()) {
							whereCond = whereCond + "and (dt.pol in ("+ portstr + ") or dt.POD in (" + portstr + "))";
						}
					} else {
						if (slotMessageBean.getPol() == null || ("").equals(slotMessageBean.getPol().trim())
								|| slotMessageBean.getPol().trim().isEmpty()) {
							whereCond = whereCond + "and dt.POD  in  (" + portstr + ")";
						}
					}
			}
		}
		return whereCond;
	}

	public String searchSlot(SlotMessageBean slotMessageBean, String vesselName) throws SQLException {
		String whereCond = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean agentId = userDetails.isAgent();
		if (("").equals(slotMessageBean.getVesselCode())) {
			whereCond = whereCond + " dt.container_no like '%" + slotMessageBean.getContainerNo().trim() + "%'";
		} else {
			whereCond = " hdr.VOYAGE_NO='" + slotMessageBean.getVoyageCode().trim() + "'";
			if (slotMessageBean.getVesselCode() != null && !("").equals(slotMessageBean.getVesselCode().trim()) && (slotMessageBean.getVoyageCode() == null || ("").equals(slotMessageBean.getVoyageCode().trim())) ) {

				whereCond = whereCond + "and hdr.VOYAGE_NO like'" + slotMessageBean.getVesselCode().trim() + "%'";
			}
			if (slotMessageBean.getPol() != null && !("").equals(slotMessageBean.getPol().trim())) {
				whereCond = whereCond + "and dt.POL ='" + slotMessageBean.getPol().trim() + "'";
			}
			if (slotMessageBean.getPolIso() != null && !("").equals(slotMessageBean.getPolIso().trim())) {
				whereCond = whereCond + "and dt.POL in(VALUES(" + slotMessageBean.getPolIso().trim().replace("','", "'),('") + "))";
			}
			if (slotMessageBean.getPolSeqNumber() != null && !("").equals(slotMessageBean.getPolSeqNumber().trim())) {
				whereCond = whereCond + "and dt.POL_SEQ ='" + slotMessageBean.getPolSeqNumber().trim() + "'";
			}
			if (slotMessageBean.getPod() != null && !("").equals(slotMessageBean.getPod().trim())) {
				whereCond = whereCond + "and dt.POD  = '" + slotMessageBean.getPod().trim() + "'";
			}
			if (slotMessageBean.getPodIso() != null && !("").equals(slotMessageBean.getPodIso().trim())) {
				whereCond = whereCond + "and dt.POD in(VALUES(" + slotMessageBean.getPodIso().trim().replace("','", "'),('") + "))";
			}
			if (slotMessageBean.getFpod() != null && !("").equals(slotMessageBean.getFpod().trim())) {
				whereCond = whereCond + "and dt.FPOD  = '" + slotMessageBean.getFpod().trim() + "'";
			}
			if (slotMessageBean.getMlo() != null && !("").equals(slotMessageBean.getMlo().trim())) {
				whereCond = whereCond + "and dt.MLO_CODE  = '" + slotMessageBean.getMlo().trim() + "'";
			}
			if (slotMessageBean.getSlotAC() != null && !("").equals(slotMessageBean.getSlotAC().trim())) {
				whereCond = whereCond + "and dt.SLOT  = '" + slotMessageBean.getSlotAC().trim() + "'";
			}
			if (slotMessageBean.getReportDate() != null && !("").equals(slotMessageBean.getReportDate().trim())) {
				
				whereCond = whereCond + "and to_char(hdr.created_dt,'dd/mm/yyyy')  = '" + slotMessageBean.getReportDate() + "'";
			}
			if (slotMessageBean.getContainerNo() != null && !("").equals(slotMessageBean.getContainerNo().trim())) {
				whereCond = whereCond + "and dt.container_no  like '%" + slotMessageBean.getContainerNo().trim() + "%'";
			}
			if(agentId){
				 String portstr=userDetails.getUserPortStr(); 
				if (slotMessageBean.getPol() == null || ("").equals(slotMessageBean.getPol().trim()) || slotMessageBean.getPol().trim().isEmpty()) {
					whereCond = whereCond + "and dt.POL  in  ("+portstr+")";
				}
			}
		}
		return whereCond;
	}

	@Override
	public List<ReportHeaderBean> getSlotHeader() throws Exception {

		List<ReportHeaderBean> slotHeaders1 = XmlDomParser.getReportHeader(servletContext, "slotMessage.xml");
//		System.out.println(slotHeaders1);

		List<ReportHeaderBean> slotHeaders = new ArrayList<>();
		for (Field field : SlotMessageDTO.class.getDeclaredFields()) {
			ReportHeaderBean reportHeaderBean = new ReportHeaderBean();
			reportHeaderBean.setId(field.getName());
			reportHeaderBean.setDirective("column");
			reportHeaderBean.setVisible(true);
			slotHeaders.add(reportHeaderBean);
		}

		return slotHeaders;
	}

	@Transactional
	@Override
	public synchronized SlotMessageResultBean  uploadFile(ArrayList<SlotMessageFileUploadBean> slotList, SlotMessageFileUploadBean objFileUploadBean) throws Exception {
	   
		SlotMessageResultBean resultBean = new SlotMessageResultBean();

		int value = 0, detailValue = 0;
		String getSlotMessageAutoIncrement = "", getSlotMessageDetailAutoIncrement = "";
		String createdBy = "";
		String msg = "";
//		String mloCode = "";
		String slotCode = "", subSlotCode;
	
		try {
			
			
//			String polCond = "'" + objFileUploadBean.getPort() + "'";
//	        List<FlsSlotVarianceSlotBean> loadingData = objFlsSlotVarianceDAO.getViewSlotVarianceSummary(
//	                objFileUploadBean.getVoyage(), polCond, 0, "", "", ""
//	        );
//
//	        Map<String, FlsSlotVarianceSlotBean> varianceMap = new java.util.LinkedHashMap<>();
//	        
//	        // 2. Map the DB Loading data and reset the S_* (Slot) fields to 0
//	        for (FlsSlotVarianceSlotBean bean : loadingData) {
//	            String key = (bean.getPol() + "|" + bean.getPod() + "|" + bean.getFpod() + "|" + bean.getSlot() + "|" + bean.getCust()).toUpperCase();
//	            resetSlotCountsToZero(bean); // Helper method defined below
//	            varianceMap.put(key, bean);
//	        }
//
//	        // 3. Aggregate the Uploaded Excel Data (slotList) in memory
//	        for (SlotMessageFileUploadBean excelRow : slotList) {
//	            String fpod = excelRow.getFpod() != null && !excelRow.getFpod().isEmpty() ? excelRow.getFpod() : excelRow.getPod();
//	            String key = (excelRow.getPol() + "|" + excelRow.getPod() + "|" + fpod + "|" + excelRow.getSlot() + "|" + excelRow.getMlo()).toUpperCase();
//	            
//	            FlsSlotVarianceSlotBean bean = varianceMap.get(key);
//	            if (bean == null) {
//	                bean = new FlsSlotVarianceSlotBean();
//	                bean.setPol(excelRow.getPol());
//	                bean.setPod(excelRow.getPod());
//	                bean.setFpod(fpod);
//	                bean.setSlot(excelRow.getSlot());
//	                bean.setCust(excelRow.getMlo());
//	                varianceMap.put(key, bean);
//	            }
//	            
//	            // Apply exact SQL rules to categorize the Excel row
//	            aggregateExcelRowToSlotBean(bean, excelRow); // Helper method defined below
//	        }
//
//	        // 4. Calculate Variances
//	        boolean hasVariance = false;
//	        List<FlsSlotVarianceSlotBean> finalVarianceList = new ArrayList<>();
//	        int sNo = 1;
//	        
//	        for (FlsSlotVarianceSlotBean bean : varianceMap.values()) {
//	            calculateVarianceDifferences(bean); // Helper method defined below
//	            if (hasNonZeroVariance(bean)) { // Helper method defined below
//	                bean.setsNo(sNo++);
//	                finalVarianceList.add(bean);
//	                hasVariance = true;
//	            }
//	        }
//
//	        // 5. If Variance exists, RETURN IMMEDIATELY. Do NOT save to DB.
//	        if (hasVariance) {
//	            resultBean.setSuccess(false);
//	            resultBean.setHasVariance(true);
//	            resultBean.setVarianceList(finalVarianceList);
//	            resultBean.setVessel(objFileUploadBean.getVessel());
//	            resultBean.setVoyage(objFileUploadBean.getVoyage());
//	            resultBean.setMessage("Variance detected. File not saved. Please fix the variances and re-upload.");
//	            return resultBean;
//	        }
			
			
			// 1. Dynamically extract unique POL-Sequence combinations and Customers from the uploaded file
						java.util.Set<String> excelPols = new java.util.HashSet<>();
						java.util.Set<String> excelMlos = new java.util.HashSet<>();
						
						for (SlotMessageFileUploadBean row : slotList) {
							String polSeq = row.getPolSeqNo() != null ? row.getPolSeqNo().trim() : "";
							String pol = row.getPol() != null ? row.getPol().trim() : "";
							if (!polSeq.isEmpty() && !pol.isEmpty()) {
								// Creates format "1-JEA" which perfectly matches your SQL concat logic
								excelPols.add("'" + polSeq + "-" + pol + "'");
							}
							if (row.getMlo() != null && !row.getMlo().trim().isEmpty()) {
								excelMlos.add(row.getMlo().trim().toUpperCase());
							}
						}
						
						// Join the POLs for the SQL query (e.g., "1-JEA,2-JEA")
						String polCond = String.join(",", excelPols);

						// 2. Fetch Loading Data from DB using the exact POL & Sequence from the file
						List<FlsSlotVarianceSlotBean> loadingData = objFlsSlotVarianceDAO.SlotMessageVarianceCheck(
								objFileUploadBean.getVoyage(), polCond, 0, "", "", ""
						);

						Map<String, FlsSlotVarianceSlotBean> varianceMap = new java.util.LinkedHashMap<>();
						
//						// 3. Map the DB Loading data ONLY for the customers present in the Excel file
//						if (loadingData != null) {
//							for (FlsSlotVarianceSlotBean bean : loadingData) {
//								String cust = bean.getCust() != null ? bean.getCust().trim().toUpperCase() : "";
//								
//								// STRICT FILTER: Only process this loading record if the customer is in the uploaded file
//								if (excelMlos.contains(cust)) {
//									String fpod = bean.getFpod() != null ? bean.getFpod().trim() : "";
//									String slot = bean.getSlot() != null ? bean.getSlot().trim() : "";
//									String key = (bean.getPol().trim() + "|" + bean.getPod().trim() + "|" + fpod + "|" + slot + "|" + cust).toUpperCase();
//									resetSlotCountsToZero(bean); 
//									varianceMap.put(key, bean);
//								}
//							}
//						}
//
//						// 4. Aggregate the Uploaded Excel Data (slotList) in memory
//						for (SlotMessageFileUploadBean excelRow : slotList) {
//							String fpod = excelRow.getFpod() != null ? excelRow.getFpod().trim() : "";
//							String cust = excelRow.getMlo() != null ? excelRow.getMlo().trim().toUpperCase() : "";
//							String slot = excelRow.getSlot() != null ? excelRow.getSlot().trim() : "";
//							String key = (excelRow.getPol().trim() + "|" + excelRow.getPod().trim() + "|" + fpod + "|" + slot + "|" + cust).toUpperCase();
//							
//							FlsSlotVarianceSlotBean bean = varianceMap.get(key);
//							if (bean == null) {
//								bean = new FlsSlotVarianceSlotBean();
//								bean.setPol(excelRow.getPol());
//								bean.setPod(excelRow.getPod());
//								bean.setFpod(fpod);
//								bean.setSlot(slot);
//								bean.setCust(cust);
//								varianceMap.put(key, bean);
//							}
//							
//							// Apply exact SQL rules to categorize the Excel row
//							aggregateExcelRowToSlotBean(bean, excelRow); 
//						}
						
						// 3. Map the DB Loading data ONLY for the customers present in the Excel file
						if (loadingData != null) {
							for (FlsSlotVarianceSlotBean bean : loadingData) {
								String cust = bean.getCust() != null ? bean.getCust().trim().toUpperCase() : "";
								
								// STRICT FILTER: Only process this loading record if the customer is in the uploaded file
								if (excelMlos.contains(cust)) {
									String fpod = bean.getFpod() != null ? bean.getFpod().trim() : "";
									String slot = bean.getSlot() != null ? bean.getSlot().trim() : "";
									
									// FIX: Add Stack to the DB Key
									String stack = bean.getStack() != null ? bean.getStack().trim().toUpperCase() : "";
									String key = (bean.getPol().trim() + "|" + bean.getPod().trim() + "|" + fpod + "|" + slot + "|" + cust + "|" + stack).toUpperCase();
									
									// Several bookings can share one key - the file is compared with their total.
									FlsSlotVarianceSlotBean sameKeyBean = varianceMap.get(key);
									if (sameKeyBean != null) {
										addLoadingCounts(sameKeyBean, bean);
									} else {
										resetSlotCountsToZero(bean);
										varianceMap.put(key, bean);
									}
								}
							}
						}

						// 4. Aggregate the Uploaded Excel Data (slotList) in memory
						for (SlotMessageFileUploadBean excelRow : slotList) {
							String fpod = excelRow.getFpod() != null ? excelRow.getFpod().trim() : "";
							String cust = excelRow.getMlo() != null ? excelRow.getMlo().trim().toUpperCase() : "";
							String slot = excelRow.getSlot() != null ? excelRow.getSlot().trim() : "";

							// FIX: Add Stack to the Excel Key
							String stack = excelRow.getStack() != null ? excelRow.getStack().trim().toUpperCase() : "";
							String key = (excelRow.getPol().trim() + "|" + excelRow.getPod().trim() + "|" + fpod + "|" + slot + "|" + cust + "|" + stack).toUpperCase();
							
							FlsSlotVarianceSlotBean bean = varianceMap.get(key);
							if (bean == null) {
								bean = new FlsSlotVarianceSlotBean();
								bean.setPol(excelRow.getPol());
								bean.setPod(excelRow.getPod());
								bean.setFpod(fpod);
								bean.setSlot(slot);
								bean.setCust(cust);
								bean.setStack(stack); // Save the stack in the new bean
								varianceMap.put(key, bean);
							}
							
							// Apply exact SQL rules to categorize the Excel row
							aggregateExcelRowToSlotBean(bean, excelRow); 
						}


						// 5. Calculate Variances
						boolean hasVariance = false;
						List<FlsSlotVarianceSlotBean> finalVarianceList = new ArrayList<>();
						int sNo = 1;
						
						for (FlsSlotVarianceSlotBean bean : varianceMap.values()) {
							calculateVarianceDifferences(bean); 
							if (hasNonZeroVariance(bean)) { 
								bean.setsNo(sNo++);
								finalVarianceList.add(bean);
								hasVariance = true;
							}
						}

						// 6. If Variance exists, RETURN IMMEDIATELY. Do NOT save to DB.
						if (hasVariance) {
							// Rollback transaction to be safe
							org.springframework.transaction.interceptor.TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
							
							resultBean.setSuccess(false);
							resultBean.setHasVariance(true);
							resultBean.setVarianceList(finalVarianceList);
							resultBean.setVessel(objFileUploadBean.getVessel());
							resultBean.setVoyage(objFileUploadBean.getVoyage());
							resultBean.setMessage("Variance detected. File not saved. Please fix the variances and re-upload.");
							return resultBean;
						}
			

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			createdBy = userDetails.getUserId();

			getSlotMessageAutoIncrement = jdbcTemplate.queryForObject(SlotMessageQueryUtil.sGetAutoGenerateNumber, String.class);

//			Date date = new Date();
//			java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MessageSlotQueryUtil.GET_VESSEL_CODE_VOY,
					new Object[] { objFileUploadBean.getVessel(), objFileUploadBean.getVessel(),objFileUploadBean.getVoyage() });
			for (Map<String, Object> row : rows) {
				objFileUploadBean.setVessel(String.valueOf(row.get("VESSEL_CODE")));
			}

			Object[] params = new Object[] { getSlotMessageAutoIncrement,  objFileUploadBean.getVessel(),
					objFileUploadBean.getVoyage(), objFileUploadBean.getPort(), objFileUploadBean.getSailDate(), createdBy };
			detailValue = jdbcTemplate.update(SlotMessageQueryUtil.sInsertSlotMessage, params);
			final StringBuilder conNos = new StringBuilder();
			slotList.forEach((val)->{
				conNos.append(val.getContainerNo() + ",");
	        });
//			System.out.println(conNos);
			int countCont = jdbcTemplate .queryForObject(SlotMessageQueryUtil.dupCheckVoyageWise, new Object[]{ objFileUploadBean.getVoyage(),conNos.toString().toUpperCase(),objFileUploadBean.getPort(),objFileUploadBean.getSailDate() },Integer.class);
			if(countCont==0) {
				for (int index = 0; index < slotList.size(); index++) {
					slotCode = "";
					subSlotCode = "";
					if (detailValue != 0) {
						// String slotCode
						getSlotMessageDetailAutoIncrement = jdbcTemplate.queryForObject(SlotMessageQueryUtil.sGetAutoGenerateDetailNumber, String.class);

						String mlocode1 = getMloIsoMapping(slotList.get(index).getMlo(), slotList.get(index).getPol(), slotList.get(index).getSlot());
						// if (!slotList.get(index).getSlot().equals("")) {
						// slotCode = getSlotCode(slotList.get(index).getSlot());
						// }
						
						if((mlocode1==null || mlocode1.isEmpty()) && slotList.get(index).getStack()!=null && !slotList.get(index).getStack().equals("") && slotList.get(index).getStack().equals("VERESK") ){
							List<Map<String, Object>> drows = jdbcTemplate.queryForList(SlotMessageQueryUtil.GET_TRANS_LOAD,new Object[]{slotList.get(index).getContainerNo(),
									objFileUploadBean.getVoyage(),slotList.get(index).getPod() });
						 

							for (Map drow : drows) { 
								mlocode1=String.valueOf(drow.get("mlo"));
							}
							
						}

						if (slotList.get(index).getSlot() != null && !slotList.get(index).getSlot().trim().isEmpty()) {
							slotCode = jdbcTemplate.queryForObject(SlotMessageQueryUtil.GET_MLO_CODE,
									new Object[] { slotList.get(index).getSlot().trim() }, String.class);
						}
						if (slotList.get(index).getSubSlot() != null && !slotList.get(index).getSubSlot().trim().isEmpty()) {
							subSlotCode = jdbcTemplate.queryForObject(SlotMessageQueryUtil.GET_MLO_CODE, new Object[] { slotList.get(index).getSubSlot()
									.trim() }, String.class);
						}
						
//						int[] types1 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER,
//								Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
//								Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR ,Types.VARCHAR};
						String remarks=null;
						if(slotList.get(index).getRemarks()!=null){
							remarks=slotList.get(index).getRemarks().toUpperCase();
						}
						Object[] params1 = new Object[] { getSlotMessageDetailAutoIncrement, getSlotMessageAutoIncrement, mlocode1,
								slotList.get(index).getContainerNo(), Integer.valueOf(slotList.get(index).getSize()), slotList.get(index).getStowage(),
								slotList.get(index).getWeight(), slotList.get(index).getPol(), slotList.get(index).getPod(),
								slotList.get(index).getFpod(), slotList.get(index).getContainerType(), slotList.get(index).getClas(),
								slotList.get(index).getSetting(), slotList.get(index).getSlotloss(), remarks,
								slotList.get(index).getPolSeqNo(), slotList.get(index).getStack(), slotCode, slotList.get(index).getMlo(), subSlotCode, getContainerType(slotList.get(index)),
								slotList.get(index).getVgm(),slotList.get(index).getUnNo(),slotList.get(index).getSigningParty(),slotList.get(index).getWeightMethod(),
								slotList.get(index).getRefNumber(),slotList.get(index).getShipmentterm(),slotList.get(index).getPodAgent()};

						value = jdbcTemplate.update(SlotMessageQueryUtil.sInsertSlotMessageDetails, params1);
						SlotMessageDTO oldObject = jdbcTemplate.queryForObject(MessageSlotQueryUtil.GET_FILTERED_SLOT_MESSAGE_DTL,
								new Object[] { getSlotMessageDetailAutoIncrement }, new BeanPropertyRowMapper<>(SlotMessageDTO.class));

						UserLog userLog = userlogDao.userLogForInsert(oldObject, getSlotMessageDetailAutoIncrement, createdBy);
						auditLogDao.auditLogForInsert(oldObject, userLog, null);
					}

				}
			}else{
				msg = "File Upload Failed! Already containers were uploaded!!";
			}

			List<Map<String, Object>> drows = jdbcTemplate.queryForList(SlotMessageQueryUtil.GET_SLOT_MSG_DATA,
					new Object[] {objFileUploadBean.getVoyage(), objFileUploadBean.getPort()  });
		 
			for (Map drow : drows) {  
				jdbcTemplate.update(TdrConvertQueryUtil.RE_UPDATE_DATA, new Object[] { drow.get("voyage_no"), drow.get("pol"), drow.get("pod"), drow.get("mlo_code") });
			}

			if (value != 0) {
				msg = msg+slotList.size() + " Rows uploaded successfully!";
				resultBean.setSuccess(true);
			} else {
				msg = msg+"File Upload Failed!";
				resultBean.setSuccess(false);
			}
			
			resultBean.setMessage(msg);

		} catch (Exception e) {
			e.printStackTrace();
			msg = e.getMessage();
			 resultBean.setSuccess(false);
		    resultBean.setMessage(e.getMessage());
		}

		return resultBean;
			
			
			
	}
	
	private void resetSlotCountsToZero(FlsSlotVarianceSlotBean bean) {
	    bean.setSd20(0); bean.setSd40(0); bean.setSdi20(0); bean.setSdi40(0);
	    bean.setSm20(0); bean.setSm40(0); bean.setSmi20(0); bean.setSmi40(0);
	    bean.setSr20(0); bean.setSr40(0); bean.setSo20(0); bean.setSo40(0);
	    bean.setSri20(0); bean.setSri40(0); bean.setSim5120(0); bean.setSim5140(0);
	    bean.setSflexi20(0); bean.setSflexi40(0); bean.setSweight(0.0);
	    bean.setSt20(0); bean.setSt40(0);
	}

	private void addLoadingCounts(FlsSlotVarianceSlotBean total, FlsSlotVarianceSlotBean line) {
	    total.setLd20(total.getLd20() + line.getLd20()); total.setLd40(total.getLd40() + line.getLd40());
	    total.setLdi20(total.getLdi20() + line.getLdi20()); total.setLdi40(total.getLdi40() + line.getLdi40());
	    total.setLm20(total.getLm20() + line.getLm20()); total.setLm40(total.getLm40() + line.getLm40());
	    total.setLmi20(total.getLmi20() + line.getLmi20()); total.setLmi40(total.getLmi40() + line.getLmi40());
	    total.setLr20(total.getLr20() + line.getLr20()); total.setLr40(total.getLr40() + line.getLr40());
	    total.setLo20(total.getLo20() + line.getLo20()); total.setLo40(total.getLo40() + line.getLo40());
	    total.setLri20(total.getLri20() + line.getLri20()); total.setLri40(total.getLri40() + line.getLri40());
	    total.setLim5120(total.getLim5120() + line.getLim5120()); total.setLim5140(total.getLim5140() + line.getLim5140());
	    total.setLflexi20(total.getLflexi20() + line.getLflexi20()); total.setLflexi40(total.getLflexi40() + line.getLflexi40());
	    total.setLweight(total.getLweight() + line.getLweight());

	    // The variance popup shows one row per key, so it lists every BL in the group.
	    if (line.getBlNo() != null && !line.getBlNo().isEmpty()) {
	        total.setBlNo(total.getBlNo() == null || total.getBlNo().isEmpty() ? line.getBlNo() : total.getBlNo() + ", " + line.getBlNo());
	    }
	}

	private void aggregateExcelRowToSlotBean(FlsSlotVarianceSlotBean bean, SlotMessageFileUploadBean row) {
	    String size = row.getSize() != null ? row.getSize().trim() : "";
	    String contrType = row.getContainerType() != null ? row.getContainerType().trim().toUpperCase() : "";
	    String setting = row.getSetting() != null ? row.getSetting().trim() : "";
	    String remarks = row.getRemarks() != null ? row.getRemarks().trim().toUpperCase().replaceAll("\\s+", "") : "";
	    String clas = row.getClas() != null ? row.getClas().trim() : "";
	    String slotLoss = row.getSlotloss() != null ? row.getSlotloss().trim() : "";
	    double weight = row.getWeight();

	    boolean isFull = "FULL".equals(contrType);
	    boolean isMt = "MT".equals(contrType);
	    boolean noSetting = setting.isEmpty();
	    boolean isFlexi = remarks.contains("FLEXI");
	    boolean isClass51 = "5.1".equals(clas);
	    boolean hasClass = !clas.isEmpty() && !clas.startsWith("0");
	    boolean noSlotLoss = slotLoss.isEmpty() || slotLoss.startsWith("0");
	    boolean isDamaged = remarks.contains("DAMAGEDUNIT");

	    if ("20".equals(size)) {
	        bean.setSweight(bean.getSweight() + weight);
	       // bean.setSt20(bean.getSt20() + 1);

	        if (noSetting && !isFlexi && !isClass51 && noSlotLoss && isFull) bean.setSd20(bean.getSd20() + 1);
	        if (isFull && noSetting && noSlotLoss && hasClass && !isClass51) bean.setSdi20(bean.getSdi20() + 1);
	        if (!hasClass && !noSetting) bean.setSr20(bean.getSr20() + 1);
	        if (!noSlotLoss && !isDamaged) bean.setSo20(bean.getSo20() + 1);
	        if (isMt) bean.setSm20(bean.getSm20() + 1);
	        if (hasClass && !noSetting) bean.setSri20(bean.getSri20() + 1);
	        if (isFull && noSetting && hasClass && isClass51) bean.setSim5120(bean.getSim5120() + 1);
	        if (noSetting && isFlexi && !isClass51 && noSlotLoss && isFull) bean.setSflexi20(bean.getSflexi20() + 1);
	        if (hasClass && isMt) bean.setSmi20(bean.getSmi20() + 1);
	    } else if ("40".equals(size) || "45".equals(size)) {
	        bean.setSweight(bean.getSweight() + weight);
	        //bean.setSt40(bean.getSt40() + 1);

	        if (noSetting && !isFlexi && !isClass51 && noSlotLoss && isFull) bean.setSd40(bean.getSd40() + 1);
	        if (isFull && noSetting && noSlotLoss && hasClass && !isClass51) bean.setSdi40(bean.getSdi40() + 1);
	        if (!hasClass && !noSetting) bean.setSr40(bean.getSr40() + 1);
	        if (!noSlotLoss && !isDamaged) bean.setSo40(bean.getSo40() + 1);
	        if (isMt) bean.setSm40(bean.getSm40() + 1);
	        if (hasClass && !noSetting) bean.setSri40(bean.getSri40() + 1);
	        if (isFull && noSetting && hasClass && isClass51) bean.setSim5140(bean.getSim5140() + 1);
	        if (noSetting && isFlexi && !isClass51 && noSlotLoss && isFull) bean.setSflexi40(bean.getSflexi40() + 1);
	        if (hasClass && isMt) bean.setSmi40(bean.getSmi40() + 1);
	    }
	}

//	private void calculateVarianceDifferences(FlsSlotVarianceSlotBean bean) {
//	    bean.setVd20(bean.getLd20() - bean.getSd20());
//	    bean.setVd40(bean.getLd40() - bean.getSd40());
//	    bean.setVdi20(bean.getLdi20() - bean.getSdi20());
//	    bean.setVdi40(bean.getLdi40() - bean.getSdi40());
//	    bean.setVmi20(bean.getLmi20() - bean.getSmi20());
//	    bean.setVmi40(bean.getLmi40() - bean.getSmi40());
//	    bean.setVr20(bean.getLr20() - bean.getSr20());
//	    bean.setVr40(bean.getLr40() - bean.getSr40());
//	    bean.setVo20(bean.getLo20() - bean.getSo20());
//	    bean.setVo40(bean.getLo40() - bean.getSo40());
//	    bean.setVm20(bean.getLm20() - bean.getSm20());
//	    bean.setVm40(bean.getLm40() - bean.getSm40());
//	    bean.setVri20(bean.getLri20() - bean.getSri20());
//	    bean.setVri40(bean.getLri40() - bean.getSri40());
//	    bean.setVim5120(bean.getLim5120() - bean.getSim5120());
//	    bean.setVim5140(bean.getLim5140() - bean.getSim5140());
//	    bean.setVflexi20(bean.getLflexi20() - bean.getSflexi20());
//	    bean.setVflexi40(bean.getLflexi40() - bean.getSflexi40());
//	    bean.setVt20(bean.getLt20() - bean.getSt20());
//	    bean.setVt40(bean.getLt40() - bean.getSt40());
//	    bean.setVweight(bean.getLweight() - bean.getSweight());
//	}
	
	
	private void calculateVarianceDifferences(FlsSlotVarianceSlotBean bean) {
		// 1. Calculate individual variances
		bean.setVd20(bean.getLd20() - bean.getSd20());
		bean.setVd40(bean.getLd40() - bean.getSd40());
		bean.setVdi20(bean.getLdi20() - bean.getSdi20());
		bean.setVdi40(bean.getLdi40() - bean.getSdi40());
		bean.setVmi20(bean.getLmi20() - bean.getSmi20());
		bean.setVmi40(bean.getLmi40() - bean.getSmi40());
		bean.setVr20(bean.getLr20() - bean.getSr20());
		bean.setVr40(bean.getLr40() - bean.getSr40());
		bean.setVo20(bean.getLo20() - bean.getSo20());
		bean.setVo40(bean.getLo40() - bean.getSo40());
		bean.setVm20(bean.getLm20() - bean.getSm20());
		bean.setVm40(bean.getLm40() - bean.getSm40());
		bean.setVri20(bean.getLri20() - bean.getSri20());
		bean.setVri40(bean.getLri40() - bean.getSri40());
		bean.setVim5120(bean.getLim5120() - bean.getSim5120());
		bean.setVim5140(bean.getLim5140() - bean.getSim5140());
		bean.setVflexi20(bean.getLflexi20() - bean.getSflexi20());
		bean.setVflexi40(bean.getLflexi40() - bean.getSflexi40());
		
		// 2. Force Slot Totals to ONLY include base types (D, M, R, OOG)
		bean.setSt20(bean.getSd20() + bean.getSm20() + bean.getSr20() + bean.getSo20());
		bean.setSt40(bean.getSd40() + bean.getSm40() + bean.getSr40() + bean.getSo40());

		// 3. Force Loading Totals to ONLY include base types (D, M, R, OOG)
		bean.setLt20(bean.getLd20() + bean.getLm20() + bean.getLr20() + bean.getLo20());
		bean.setLt40(bean.getLd40() + bean.getLm40() + bean.getLr40() + bean.getLo40());

		// 4. Calculate Variance Totals
		bean.setVt20(bean.getLt20() - bean.getSt20());
		bean.setVt40(bean.getLt40() - bean.getSt40());
		
		// Round weight variance to 2 decimal places
		bean.setVweight(Math.round((bean.getLweight() - bean.getSweight()) * 100.0) / 100.0);
	}

	private boolean hasNonZeroVariance(FlsSlotVarianceSlotBean bean) {
	    return bean.getVd20() != 0 || bean.getVd40() != 0 || bean.getVdi20() != 0 || bean.getVdi40() != 0 ||
	           bean.getVmi20() != 0 || bean.getVmi40() != 0 || bean.getVr20() != 0 || bean.getVr40() != 0 ||
	           bean.getVo20() != 0 || bean.getVo40() != 0 || bean.getVm20() != 0 || bean.getVm40() != 0 ||
	           bean.getVri20() != 0 || bean.getVri40() != 0 || bean.getVim5120() != 0 || bean.getVim5140() != 0 ||
	           bean.getVflexi20() != 0 || bean.getVflexi40() != 0 || bean.getVt20() != 0 || bean.getVt40() != 0 ||
	           !(bean.getVweight() > -2 && bean.getVweight() < 2);
	}

	private String getMloIsoMapping(String mloshortname, String pol, String slot) throws SQLException {
		String mlo_code = null;
		String mlo = "";
		// boolean flag = false;
		//System.out.println("" + mloshortname + pol + slot);

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(SlotMessageQueryUtil.getmlobabli, new Object[] { mloshortname, pol, slot });
		for (Map row : rows) {
			mlo_code = String.valueOf(row.get("mlo_code"));
		}
		if (rows.size() == 0) {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SlotMessageQueryUtil.getMlocode, new Object[] { mloshortname });
			for (Map row1 : rows1) {
				mlo_code = String.valueOf(row1.get("mlo_code"));
			}
		}

		return mlo_code;
	}
	
	
	public String getContainerType(SlotMessageFileUploadBean slotMsg){
		String contType=null;
		try{
		switch(slotMsg.getSize()){		
			case "20":
			{
				if(slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) 
						&& (isEmpty(slotMsg.getRemarks()) || !slotMsg.getRemarks().contains("FLEXI"))
						&& (isEmpty(slotMsg.getClas()) && !slotMsg.getClas().equals("5.1"))
						&& (isEmpty(slotMsg.getSlotloss()))){
					 return contType="D20";					
				}
				if(slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) 
						&& (isEmpty(slotMsg.getRemarks()) || !slotMsg.getRemarks().contains("FLEXI"))
						&& !isEmpty(slotMsg.getClas()) && !slotMsg.getClas().equals("5.1") && !slotMsg.getClas().startsWith("0")
						&& (isEmpty(slotMsg.getSlotloss()))){
					 return contType="DI20";					
				}
				if(!isEmpty(slotMsg.getSetting()) && isEmpty(slotMsg.getClas()) ){
					 return contType="R20";					
				}
				if(slotMsg.getContainerType().equalsIgnoreCase("MT") ){
					 return contType="M20";					
				}
				if( !isEmpty(slotMsg.getSetting()) && !isEmpty(slotMsg.getClas()) ){
					 return contType="RI20";					
				}
				if(slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) 						
						&& !isEmpty(slotMsg.getClas()) && slotMsg.getClas().equals("5.1") 
						&& !slotMsg.getClas().startsWith("0")
						&& (isEmpty(slotMsg.getSlotloss()))	){
					 return contType="IM51_20";					
				}
				if(slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) 
						&& slotMsg.getRemarks().contains("FLEXI")
						&& (isEmpty(slotMsg.getClas()) && !slotMsg.getClas().equals("5.1"))						
						&& (isEmpty(slotMsg.getSlotloss()))	){
					 return contType="FLEXI_20";					
				}
				if( !slotMsg.getSlotloss().startsWith("0") && (!isEmpty(slotMsg.getSlotloss()))	){
					 return contType="OOG20";					
				}
				break;
				
			}
			case "40":{				
				if(slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) 
						&& (isEmpty(slotMsg.getRemarks()) || !slotMsg.getRemarks().contains("FLEXI"))
						&& (isEmpty(slotMsg.getClas()) && !slotMsg.getClas().equals("5.1"))
						&& (isEmpty(slotMsg.getSlotloss()))	){
					 return contType="D40";					
				}
				if(slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) 
						&& (isEmpty(slotMsg.getRemarks()) || !slotMsg.getRemarks().contains("FLEXI"))
						&& !isEmpty(slotMsg.getClas()) && !slotMsg.getClas().equals("5.1") && !slotMsg.getClas().startsWith("0")
						&& (isEmpty(slotMsg.getSlotloss()))){
					 return contType="DI40";					
				}
				if(!isEmpty(slotMsg.getSetting()) && isEmpty(slotMsg.getClas()) ){
					 return contType="R40";					
				}
				if( !slotMsg.getSlotloss().startsWith("0") && (!isEmpty(slotMsg.getSlotloss()))	){
					 return contType="OOG40";					
				}
				if(slotMsg.getContainerType().equalsIgnoreCase("MT") ){
					 return contType="M40";					
				}
				if( !isEmpty(slotMsg.getSetting()) && !isEmpty(slotMsg.getClas()) ){
					 return contType="RI40";					
				}
				if(slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) 						
						&& !isEmpty(slotMsg.getClas()) && slotMsg.getClas().equals("5.1") 
						&& !slotMsg.getClas().startsWith("0")
						&& (isEmpty(slotMsg.getSlotloss()))){
					 return contType="IM51_40";					
				}
				if(slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) 
						&& slotMsg.getRemarks().contains("FLEXI")
						&& (isEmpty(slotMsg.getClas()) || !slotMsg.getClas().equals("5.1"))						
						&& (isEmpty(slotMsg.getSlotloss()))){
					 return contType="FLEXI_40";					
				}
				
			}
			case "45":{
				if(slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) 
						&& (isEmpty(slotMsg.getRemarks()) || !slotMsg.getRemarks().contains("FLEXI"))
						&& (isEmpty(slotMsg.getClas()) || !slotMsg.getClas().equals("5.1"))
						&& (isEmpty(slotMsg.getSlotloss()))	){
					 return contType="D40";					
				}
				if(slotMsg.getContainerType().equalsIgnoreCase("MT") ){
					 return contType="M40";					
				}
				if(slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) 
						&& slotMsg.getRemarks().contains("FLEXI")
						&& (isEmpty(slotMsg.getClas()) || !slotMsg.getClas().equals("5.1"))						
						&& (isEmpty(slotMsg.getSlotloss()))){
					 return contType="FLEXI_40";					
				}
				break;
			}
			default:{
				contType=null;
			}
		
		}
		}catch(Exception e){
			e.printStackTrace();
		}
		return contType;
		
	}
	
	public boolean isEmpty(String str){
		
		if (str!=null && !str.trim().isEmpty() && !str.equalsIgnoreCase("null")) {
			return false;
		} else {
			return true;
		}
	}
	
	@Override
	public List<SlotMessageDTO> getSlotMessageReport(SlotMessageBean slotMessageList) throws Exception {
		// TODO Auto-generated method stub
		List<SlotMessageDTO> objSlotMessageList = new ArrayList<>();
		try {
			String whereCondition = search(slotMessageList);
//			System.out.println("POL Seq: " + slotMessageList.getPolSeqNumber());
			String queryBuilder = MessageSlotQueryUtil.GET_FILTERED_SLOT_MESSAGE_LIST + "and " + whereCondition+" ) as temp";
			// Default List For Displaying Results For Testing

			objSlotMessageList = jdbcTemplate.query(queryBuilder, new BeanPropertyRowMapper<>(SlotMessageDTO.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objSlotMessageList;
	}

	@Override
	public String bulkDeleteSlotMessage(String userId, List<SlotMessageDTO> lSlotMessageBean) throws Exception {
		String succ = "", slotMessageId = "";
		int  del=0,notDel=0,agentDel=0;
		String notDeleted = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String[] portarray = (userDetails.getUserPortList());
			Arrays.sort(portarray);
//			System.out.println("User Id=" + userId);
			for (int i = 0; i < lSlotMessageBean.size(); i++) {
				SlotMessageDTO slotMessageDTO = lSlotMessageBean.get(i);
				if (slotMessageDTO.isSelect() == true) {
					boolean portValid = false;
					if( (userDetails.isAgent() ==false && userDetails.getUserPortStr().replace("'","").length()==0)|| 
							(userDetails.getUserPortStr().replace("'","").length()>0&& Arrays.binarySearch(portarray, slotMessageDTO.getPol())>=0)||
							(userDetails.isAgent() ==true && Arrays.binarySearch(portarray, slotMessageDTO.getPol())>=0) ){
						portValid = true;
					}
						if(portValid){
							int invoiceAlloc = jdbcTemplate.queryForInt(MessageSlotQueryUtil.CHCECK_INVOICE_GEN, new Object[] { slotMessageDTO.getSlotMessageDetailId() });
							if(invoiceAlloc==1){
//								System.out.println("DELETED");
								SlotMessageDTO oldObject = jdbcTemplate
										.queryForObject(MessageSlotQueryUtil.GET_FILTERED_SLOT_MESSAGE_DTL_ALL, new Object[] { slotMessageDTO
												.getSlotMessageDetailId() }, new BeanPropertyRowMapper<>(SlotMessageDTO.class));
			
								List<Map<String, Object>> rows = jdbcTemplate.queryForList(MessageSlotQueryUtil.getSlotMessageHDRId,
										new Object[] { slotMessageDTO.getSlotMessageDetailId() });
								for (Map row : rows) {
									slotMessageId = String.valueOf(row.get("SLOT_MSG_ID"));
								}
								jdbcTemplate.update(MessageSlotQueryUtil.DELETE_SLOT_MESSAGE_ALL, slotMessageDTO.getSlotMessageDetailId());
								jdbcTemplate.update(MessageSlotQueryUtil.insertSlotMsgDeletedRecords, new Object[] { slotMessageDTO.getSlotMessageDetailId(),
										userId });
								int slotDtlCount = jdbcTemplate.queryForInt(MessageSlotQueryUtil.GET_COUNT_SLOT_MESSAGE_DTL, new Object[] { slotMessageId });
								if (slotDtlCount == 0) {
			
									 jdbcTemplate.update(MessageSlotQueryUtil.DELETE_SLOT_MESSAGE_HDR, slotMessageId);
								}
								UserLog userLog = userlogDao.userLogForDelete(oldObject, slotMessageDTO.getSlotMessageDetailId(), userId);
								auditLogDao.auditLogForDelete(oldObject, userLog, slotMessageDTO.getSlotMessageDetailId());
			
								del=1;
							}else{
//								System.out.println("NOT  DELETED");
								notDel=1;
								notDeleted += " '"+slotMessageDTO.getSlotMessageDetailId()+"'";
							}						
						}else{
							agentDel=1;
							notDeleted += " '"+slotMessageDTO.getSlotMessageDetailId()+"'";
					}
				}
			}
			if(del==1){
				succ = "Slot Message Deleted Successfully!";
				//succ = "Deleted successfully for Non Invoiced records.";
			}
			if(notDel==1){
				//succ += " Invoice generated. Slot message cannot be deleted for - ";
				succ += " Slot Message can not be deleted for the below invoiced records: ";
				succ += "  "+notDeleted;
			}
			if(agentDel==1){
				//succ += " Invoice generated. Slot message cannot be deleted for - ";
				succ += " Slot Message can not be deleted for the below other POL records: ";
				succ += "  "+notDeleted;
			}
			if(del==1 && (notDel==1 || agentDel==1) ){
				succ = "";
				succ = "Deleted successfully for Non Invoiced records.";
				succ += " Slot Message can not be deleted for the below invoiced records: ";
				if(agentDel==1){
					succ += " Slot Message can not be deleted for Other POL: ";
				}
				succ += "  "+notDeleted;
			}
			return succ;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Bulk Delete Slot Message", e);
			e.printStackTrace();
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List<SlotMessageBean> getMloPortSlotList() throws Exception {
		List<SlotMessageBean> mloPortSlotList = new ArrayList<>();
		try {
			mloPortSlotList = jdbcTemplate.query(SlotMessageQueryUtil.getMloPortSlotList, new BeanPropertyRowMapper<>(
					SlotMessageBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return mloPortSlotList;
	}
	
	@Override
	public  List getPort(String voyage) {
		ArrayList PortList = new ArrayList();
		List<Map<String, Object>> indianPortRowMap = jdbcTemplate.queryForList(SlotMessageQueryUtil.getPortByVoyage, new Object[] { voyage });
		for (Map row : indianPortRowMap) {
			PortList.add(row.get("pol"));
		} 
//		System.out.println("indianPortList" + PortList);
		return PortList;
	}
	
	
	
	@Override
	public String updateSlotMessage(List<SlotMessageFileUploadBean> SlotMessageFileUploadBean) {
		int value = 0, detailValue = 0;
		String getSlotMessageAutoIncrement = "", getSlotMessageDetailAutoIncrement = "";
		String createdBy = "";
		String msg = "";
//		String mloCode = "";
		String slotCode = "", subSlotCode;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			createdBy = userDetails.getUserId();
			
			for (SlotMessageFileUploadBean lSlotMessageFileUploadBean :SlotMessageFileUploadBean) {
				
				getSlotMessageAutoIncrement = jdbcTemplate.queryForObject(SlotMessageQueryUtil.sGetAutoGenerateNumber, String.class);

//				Date date = new Date();
//				java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(MessageSlotQueryUtil.GET_VESSEL_CODE_VOY,
						new Object[] { lSlotMessageFileUploadBean.getVessel(), lSlotMessageFileUploadBean.getVessel(),lSlotMessageFileUploadBean.getVoyage() });
				for (Map<String, Object> row : rows) {
					lSlotMessageFileUploadBean.setVessel(String.valueOf(row.get("VESSEL_CODE")));
				}

				Object[] params = new Object[] { getSlotMessageAutoIncrement,  lSlotMessageFileUploadBean.getVessel(),
						lSlotMessageFileUploadBean.getVoyage(), lSlotMessageFileUploadBean.getPort(), lSlotMessageFileUploadBean.getSailDate(), createdBy };
				detailValue = jdbcTemplate.update(SlotMessageQueryUtil.sInsertSlotMessage, params);
				final StringBuilder conNos = new StringBuilder();
				SlotMessageFileUploadBean.forEach((val)->{
					conNos.append(val.getContainerNo() + ",");
		        });
//				System.out.println(conNos);
				int countCont = jdbcTemplate .queryForObject(SlotMessageQueryUtil.dupCheckVoyageWise, new Object[]{ lSlotMessageFileUploadBean.getVoyage(),conNos.toString().toUpperCase(),lSlotMessageFileUploadBean.getPort(),lSlotMessageFileUploadBean.getSailDate() },Integer.class);
				if(countCont==0) {
					for (int index = 0; index < SlotMessageFileUploadBean.size(); index++) {
						slotCode = "";
						subSlotCode = "";
						if (detailValue != 0) {
							// String slotCode
							getSlotMessageDetailAutoIncrement = jdbcTemplate.queryForObject(SlotMessageQueryUtil.sGetAutoGenerateDetailNumber, String.class);

							String mlocode1 = getMloIsoMapping(SlotMessageFileUploadBean.get(index).getMlo(), SlotMessageFileUploadBean.get(index).getPol(), SlotMessageFileUploadBean.get(index).getSlot());
							// if (!slotList.get(index).getSlot().equals("")) {
							// slotCode = getSlotCode(slotList.get(index).getSlot());
							// }
							
							if((mlocode1==null || mlocode1.isEmpty()) && SlotMessageFileUploadBean.get(index).getStack()!=null && !SlotMessageFileUploadBean.get(index).getStack().equals("") && SlotMessageFileUploadBean.get(index).getStack().equals("VERESK") ){
								List<Map<String, Object>> drows = jdbcTemplate.queryForList(SlotMessageQueryUtil.GET_TRANS_LOAD,new Object[]{SlotMessageFileUploadBean.get(index).getContainerNo(),
										lSlotMessageFileUploadBean.getVoyage(),SlotMessageFileUploadBean.get(index).getPod() });
							 

								for (Map drow : drows) { 
									mlocode1=String.valueOf(drow.get("mlo"));
								}
								
							}

							if (SlotMessageFileUploadBean.get(index).getSlot() != null && !SlotMessageFileUploadBean.get(index).getSlot().trim().isEmpty()) {
								slotCode = jdbcTemplate.queryForObject(SlotMessageQueryUtil.GET_MLO_CODE,
										new Object[] { SlotMessageFileUploadBean.get(index).getSlot().trim() }, String.class);
							}
							if (SlotMessageFileUploadBean.get(index).getSubSlot() != null && !SlotMessageFileUploadBean.get(index).getSubSlot().trim().isEmpty()) {
								subSlotCode = jdbcTemplate.queryForObject(SlotMessageQueryUtil.GET_MLO_CODE, new Object[] { SlotMessageFileUploadBean.get(index).getSubSlot()
										.trim() }, String.class);
							}
							
//							int[] types1 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER,
//									Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
//									Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR ,Types.VARCHAR};
							String remarks=null;
							if(SlotMessageFileUploadBean.get(index).getRemarks()!=null){
								remarks=SlotMessageFileUploadBean.get(index).getRemarks().toUpperCase();
							}
							Object[] params1 = new Object[] { getSlotMessageDetailAutoIncrement, getSlotMessageAutoIncrement, mlocode1,
									SlotMessageFileUploadBean.get(index).getContainerNo(), toInt(SlotMessageFileUploadBean.get(index).getSize()), SlotMessageFileUploadBean.get(index).getStowage(),
									SlotMessageFileUploadBean.get(index).getWeight(), SlotMessageFileUploadBean.get(index).getPol(), SlotMessageFileUploadBean.get(index).getPod(),
									SlotMessageFileUploadBean.get(index).getFpod(), SlotMessageFileUploadBean.get(index).getContainerType(), SlotMessageFileUploadBean.get(index).getClas(),
									SlotMessageFileUploadBean.get(index).getSetting(), SlotMessageFileUploadBean.get(index).getSlotloss(), remarks,
									SlotMessageFileUploadBean.get(index).getPolSeqNo(), SlotMessageFileUploadBean.get(index).getStack(), slotCode, SlotMessageFileUploadBean.get(index).getMlo(), subSlotCode, getContainerType(SlotMessageFileUploadBean.get(index)),
									SlotMessageFileUploadBean.get(index).getVgm(),SlotMessageFileUploadBean.get(index).getUnNo(),SlotMessageFileUploadBean.get(index).getSigningParty(),SlotMessageFileUploadBean.get(index).getWeightMethod(),SlotMessageFileUploadBean.get(index).getRefNumber(),SlotMessageFileUploadBean.get(index).getShipmentterm()};

							value = jdbcTemplate.update(SlotMessageQueryUtil.sInsertSlotMessageDetails, params1);
							SlotMessageDTO oldObject = jdbcTemplate.queryForObject(MessageSlotQueryUtil.GET_FILTERED_SLOT_MESSAGE_DTL,
									new Object[] { getSlotMessageDetailAutoIncrement }, new BeanPropertyRowMapper<>(SlotMessageDTO.class));

							UserLog userLog = userlogDao.userLogForInsert(oldObject, getSlotMessageDetailAutoIncrement, createdBy);
							auditLogDao.auditLogForInsert(oldObject, userLog, null);
						}

					}
				}else{
					msg = "File Upload Failed! Already containers were uploaded!!";
				}

				List<Map<String, Object>> drows = jdbcTemplate.queryForList(SlotMessageQueryUtil.GET_SLOT_MSG_DATA,
						new Object[] {lSlotMessageFileUploadBean.getVoyage(), lSlotMessageFileUploadBean.getPort()  });
			 
				for (Map drow : drows) {  
					jdbcTemplate.update(TdrConvertQueryUtil.RE_UPDATE_DATA, new Object[] { drow.get("voyage_no"), drow.get("pol"), drow.get("pod"), drow.get("mlo_code") });
				}

				if (value != 0) {
					msg = msg+SlotMessageFileUploadBean.size() + " Rows uploaded successfully!";
					return msg;
				} else {
					msg = msg+"File Upload Failed!";
					 return msg; 
				}
				
			}

			

		} catch (Exception e) {
			e.printStackTrace();
			msg = e.getMessage();
		}

		return msg;
	}

	public static Integer toInt(Object value) {
	    if (value == null) {
	        return 0;
	    }

	    try {
	        return (int) Double.parseDouble(value.toString().trim());
	    } catch (Exception e) {
	        return 0;
	    }
	}

	@Override
	public String updateCustomerSlotMessage(String userId, List<SlotMessageDTO> lSlotMessageBean) {
		String succ = "";

		try {

			for (int i = 0; i < lSlotMessageBean.size(); i++) {
				SlotMessageDTO slotMessageDTO = lSlotMessageBean.get(i);
				if (slotMessageDTO.getMloCode() != null && !slotMessageDTO.getMloCode().trim().isEmpty()) {

					jdbcTemplate.update(MessageSlotQueryUtil.UPDATE_MLO_CODE, new Object[] { slotMessageDTO.getMloCode().trim(),
							slotMessageDTO.getSlotMessageDetailId().trim() });
					succ = "Customer Updated Successfully!";
				}
			}

		} catch (DataAccessException e) {
			succ = "Can't update Customer!";
			//LOGGER.error("Customer not update", e);

		}
		return succ;
	}

}
