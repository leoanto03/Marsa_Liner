package com.feedertech.master.sector;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.userwise.UserwiseMsgUtil;
import com.feedertech.master.vessel.VesselMasterMsgUtil;

@Repository
public class VesselSectorDAOImpl implements VesselSectorDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselSectorDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@SuppressWarnings("deprecation")
	@Override
	public boolean addVesselSector(VesselSectorBean objVesselSectorDTOBean) throws CustomException, ParseException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		int serId = 0;
		String service = objVesselSectorDTOBean.getSector();
		String vessel = objVesselSectorDTOBean.getVesselCode();
		BigDecimal Capacity = objVesselSectorDTOBean.getTotalCapacity();
		String weight = objVesselSectorDTOBean.getTotalWeight();
		Integer imcocapacity = Integer.valueOf(objVesselSectorDTOBean.getTotalImcoCapacity().intValue());
		BigDecimal refercapacity = objVesselSectorDTOBean.getTotalReferCapacity();
		BigDecimal oogcapacity = objVesselSectorDTOBean.getOogCapacity();

		try {
			int rows = jdbcTemplate.queryForInt(VesselSectorQueryUtil.IS_DUPLICATE_ENTRY_CHECK, vessel, service);
			if (rows == 0) {
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DECIMAL, Types.DECIMAL, Types.DECIMAL, Types.DECIMAL, Types.DECIMAL, Types.DECIMAL, Types.DECIMAL, Types.DECIMAL, Types.DECIMAL, Types.DECIMAL, Types.DECIMAL, Types.DECIMAL, Types.DECIMAL };
				Object[] params = new Object[] { service, vessel, Capacity, weight, imcocapacity, refercapacity, oogcapacity,objVesselSectorDTOBean.getEbAllocation(),objVesselSectorDTOBean.getWbAllocation(),objVesselSectorDTOBean.getNbAllocation(),objVesselSectorDTOBean.getSbAllocation(),objVesselSectorDTOBean.getEbAllocationWeight(),objVesselSectorDTOBean.getWbAllocationWeight(),objVesselSectorDTOBean.getNbAllocationWeight(),objVesselSectorDTOBean.getSbAllocationWeight() };
				Integer row = jdbcTemplate.queryForInt(VesselSectorQueryUtil.Add_VesselSector_Head, params, types);

				String sqlservice = "select max(service_id) from vessel_service_master";
				Integer autoserId = jdbcTemplate.queryForObject(sqlservice, Integer.class);
				UserLog userLog = userlogDao.userLogForInsert(objVesselSectorDTOBean, row.toString(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objVesselSectorDTOBean, userLog, null);
				List<VesselSectorAllocationBean> objVesselBean = objVesselSectorDTOBean.getVesselTab();
				Iterator<VesselSectorAllocationBean> vesIterator = objVesselBean.iterator();
				while (vesIterator.hasNext()) {
					VesselSectorAllocationBean value = vesIterator.next();
					String JVCode = value.getMloCode();
					Integer totalTeus = value.getTotalTeus();
					Integer vesweight = value.getWeight();
					BigDecimal percentage = value.getPercentage();
					Integer nhsmoves = value.getNhsmoves();
					String vesFromDate = objVesselSectorDTOBean.getVesFromDate();
					DateFormat formatter1;
					formatter1 = new SimpleDateFormat("dd/MM/yyyy");
					Date date1 = formatter1.parse(vesFromDate);
					java.sql.Timestamp timeStampDate1 = new Timestamp(date1.getTime());

					String vesToDate = objVesselSectorDTOBean.getVesToDate();
					DateFormat formatter2;
					formatter2 = new SimpleDateFormat("dd/MM/yyyy");
					Date date2 = formatter2.parse(vesToDate);
					java.sql.Timestamp timeStampDate2 = new Timestamp(date2.getTime());
					String vesallocType = "V";

					int[] vestypes = new int[] { Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.DECIMAL, Types.TIMESTAMP,
							Types.TIMESTAMP, Types.VARCHAR, Types.INTEGER };
					Object[] vesparams = new Object[] { row, JVCode, totalTeus, vesweight, percentage, timeStampDate1, timeStampDate2,
							vesallocType,nhsmoves };
					int vesrow = jdbcTemplate.update(VesselSectorQueryUtil.Add_VesselAllocation_detail, vesparams, vestypes);
					UserLog userLog1 = userlogDao.userLogForInsert(value, row.toString(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(value, userLog1, null);
				}

				List<VesselSectorPriorityBean> objpriBean = objVesselSectorDTOBean.getPriorityTab();
				Iterator<VesselSectorPriorityBean> priIterator = objpriBean.iterator();
				while (priIterator.hasNext()) {
					VesselSectorPriorityBean valuetab = priIterator.next();
					String cust = valuetab.getMloCode();
					String pol = valuetab.getPolCode();
					Integer pritotalTeus = valuetab.getTotalTeus();
					Integer priweight = valuetab.getWeight();
					BigDecimal pripercentage = valuetab.getPercentage();

					String vesFromDate = objVesselSectorDTOBean.getVesFromDate();
					DateFormat formatter1;
					formatter1 = new SimpleDateFormat("dd/MM/yyyy");
					Date date1 = formatter1.parse(vesFromDate);
					java.sql.Timestamp timeStampDate1 = new Timestamp(date1.getTime());

					String vesToDate = objVesselSectorDTOBean.getVesToDate();
					DateFormat formatter2;
					formatter2 = new SimpleDateFormat("dd/MM/yyyy");
					Date date2 = formatter2.parse(vesToDate);
					java.sql.Timestamp timeStampDate2 = new Timestamp(date2.getTime());
					String priallocType = "C";
					if (cust != null && cust != "") {
						int[] pritypes = new int[] { Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.NUMERIC,
								Types.TIMESTAMP, Types.TIMESTAMP, Types.VARCHAR };
						Object[] priparams = new Object[] { row, cust, pol, pritotalTeus, priweight, pripercentage, timeStampDate1,
								timeStampDate2, priallocType };
						int prirow = jdbcTemplate.update(VesselSectorQueryUtil.Add_priorityAllocation_detail, priparams, pritypes);
						UserLog userLog1 = userlogDao.userLogForInsert(valuetab, row.toString(), userDetails.getUserId());
						auditLogDao.auditLogForInsert(valuetab, userLog1, null);
					}
				}

				isAdded = true;
			} else {
				isAdded = false;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Vessel Sector", e);
			throw new CustomException(UserwiseMsgUtil.ERROR_ADD);
		}
		return isAdded;
	}

	@Override
	public boolean updateVesselSector(VesselSectorBean objVesselSectorDTOBean) throws CustomException, ParseException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isUpdated = false;
		int deleteVal = 1;
		String vesFromDate = "";
		String vesToDate = "";
		String priFromDate = "";
		String priToDate = "";
		String service = objVesselSectorDTOBean.getSector();
		String vessel = objVesselSectorDTOBean.getVesselCode();
		BigDecimal capacity = objVesselSectorDTOBean.getTotalCapacity();
		String weight = objVesselSectorDTOBean.getTotalWeight();
		BigDecimal imcocapacity = objVesselSectorDTOBean.getTotalImcoCapacity();
		BigDecimal refercapacity = objVesselSectorDTOBean.getTotalReferCapacity();
		BigDecimal oogcapacity = objVesselSectorDTOBean.getOogCapacity();
		Integer serviceId = Integer.parseInt(objVesselSectorDTOBean.getServiceId());
		VesselSectorBean vesselSectorBean = getVesselValues(objVesselSectorDTOBean.getServiceId());
		List<VesselSectorAllocationBean> oldVesselSectorAllocationBean = vesselSectorBean.getVesselTab();
		List<VesselSectorPriorityBean> oldVesselSectorPriorityBean = vesselSectorBean.getPriorityTab();
		try {
			int rows = jdbcTemplate.queryForInt(VesselSectorQueryUtil.IS_DUPLICATE_ENTRY_CHECK_Update, serviceId, vessel, service);
			if (rows == 0) {

				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.NUMERIC, Types.NUMERIC, Types.NUMERIC, Types.NUMERIC, Types.NUMERIC, Types.NUMERIC, Types.NUMERIC, Types.NUMERIC, Types.NUMERIC, Types.NUMERIC, Types.NUMERIC, Types.NUMERIC, Types.NUMERIC,
						Types.INTEGER };
				Object[] params = new Object[] { service, vessel, capacity, weight, imcocapacity, refercapacity, oogcapacity,objVesselSectorDTOBean.getEbAllocation(),objVesselSectorDTOBean.getWbAllocation(),objVesselSectorDTOBean.getNbAllocation(),objVesselSectorDTOBean.getSbAllocation(),objVesselSectorDTOBean.getEbAllocationWeight(),objVesselSectorDTOBean.getWbAllocationWeight(),objVesselSectorDTOBean.getNbAllocationWeight(),objVesselSectorDTOBean.getSbAllocationWeight(), serviceId };
				int row = jdbcTemplate.update(VesselSectorQueryUtil.Update_VesselSector_Head, params, types);
				UserLog userLog = userlogDao.userLogForUpdate(vesselSectorBean, objVesselSectorDTOBean, serviceId.toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(vesselSectorBean, objVesselSectorDTOBean, userLog, null);
				deleteVal = jdbcTemplate.update(VesselSectorQueryUtil.sDeleteVesselSectorDtl, serviceId);
				if(oldVesselSectorAllocationBean != null){
					for(VesselSectorAllocationBean bean : oldVesselSectorAllocationBean){
						UserLog userLog1 = userlogDao.userLogForDelete(bean, serviceId.toString(), userDetails.getUserId());
						auditLogDao.auditLogForDelete(bean, userLog1, null);
					}
				}
				if(oldVesselSectorPriorityBean != null){
					for(VesselSectorPriorityBean bean : oldVesselSectorPriorityBean){
						UserLog userLog1 = userlogDao.userLogForDelete(bean, serviceId.toString(), userDetails.getUserId());
						auditLogDao.auditLogForDelete(bean, userLog1, null);
					}
				}
				List<VesselSectorAllocationBean> objVesselBean = objVesselSectorDTOBean.getVesselTab();
				Iterator<VesselSectorAllocationBean> vesIterator = objVesselBean.iterator();
				while (vesIterator.hasNext()) {
					VesselSectorAllocationBean value = vesIterator.next();
					String JVCode = value.getMloCode();
					Integer totalTeus = value.getTotalTeus();
					Integer vesweight = value.getWeight();
					BigDecimal percentage = value.getPercentage();
					Integer nhsmoves =value.getNhsmoves();
					String vesGetFromDate = objVesselSectorDTOBean.getVesFromDate();
					value.setVesFromDate(vesGetFromDate);
					if (vesGetFromDate != "") {
						vesFromDate = vesGetFromDate;
					} else {
						vesFromDate = vesFromDate;
					}

					DateFormat formatter1;
					formatter1 = new SimpleDateFormat("dd/MM/yyyy");
					Date date1 = formatter1.parse(vesFromDate);
					java.sql.Timestamp timeStampDate1 = new Timestamp(date1.getTime());

					String vesGetToDate = objVesselSectorDTOBean.getVesToDate();
					value.setVesToDate(vesGetToDate);
					if (vesGetToDate != "") {
						vesToDate = vesGetToDate;
					} else {
						vesToDate = vesToDate;
					}

					DateFormat formatter2;
					formatter2 = new SimpleDateFormat("dd/MM/yyyy");
					Date date2 = formatter2.parse(vesToDate);
					java.sql.Timestamp timeStampDate2 = new Timestamp(date2.getTime());

					String vesallocType = "V";

					int[] vestypes = new int[] { Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.NUMERIC, Types.TIMESTAMP,
							Types.TIMESTAMP, Types.VARCHAR, Types.INTEGER };
					Object[] vesparams = new Object[] { serviceId, JVCode, totalTeus, vesweight, percentage, timeStampDate1, timeStampDate2,
							vesallocType,nhsmoves };
					int vesrow = jdbcTemplate.update(VesselSectorQueryUtil.Add_VesselAllocation_detail, vesparams, vestypes);
					UserLog userLog1 = userlogDao.userLogForInsert(value, serviceId.toString(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(value, userLog1, null);
				}

				List<VesselSectorPriorityBean> objpriBean = objVesselSectorDTOBean.getPriorityTab();
				Iterator<VesselSectorPriorityBean> priIterator = objpriBean.iterator();
				while (priIterator.hasNext()) {
					VesselSectorPriorityBean valuetab = priIterator.next();
					String cust = valuetab.getMloCode();
					String pol = valuetab.getPolCode();
					Integer pritotalTeus = valuetab.getTotalTeus();
					Integer priweight = valuetab.getWeight();
					BigDecimal pripercentage = valuetab.getPercentage();

					String vesGetFromDate = objVesselSectorDTOBean.getVesFromDate();

					if (vesGetFromDate != "") {
						vesFromDate = vesGetFromDate;
					} else {
						vesFromDate = vesFromDate;
					}

					DateFormat formatter1;
					formatter1 = new SimpleDateFormat("dd/MM/yyyy");
					Date date1 = formatter1.parse(vesFromDate);
					java.sql.Timestamp timeStampDate1 = new Timestamp(date1.getTime());

					String vesGetToDate = objVesselSectorDTOBean.getVesToDate();

					if (vesGetToDate != "") {
						vesToDate = vesGetToDate;
					} else {
						vesToDate = vesToDate;
					}

					DateFormat formatter2;
					formatter2 = new SimpleDateFormat("dd/MM/yyyy");
					Date date2 = formatter2.parse(vesToDate);
					java.sql.Timestamp timeStampDate2 = new Timestamp(date2.getTime());

					String priallocType = "C";
					if (cust != null && cust != "") {
						int[] pritypes = new int[] { Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.NUMERIC,
								Types.TIMESTAMP, Types.TIMESTAMP, Types.VARCHAR };
						Object[] priparams = new Object[] { serviceId, cust, pol, pritotalTeus, priweight, pripercentage, timeStampDate1,
								timeStampDate2, priallocType };
						int prirow = jdbcTemplate.update(VesselSectorQueryUtil.Add_priorityAllocation_detail, priparams, pritypes);
						UserLog userLog1 = userlogDao.userLogForInsert(valuetab, serviceId.toString(), userDetails.getUserId());
						auditLogDao.auditLogForInsert(valuetab, userLog1, null);
					}
				}
				isUpdated = true;
				
			} else {
				isUpdated = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Vessel Sector", e);
			throw new CustomException(UserwiseMsgUtil.ERROR_ADD);
		}
		return isUpdated;
	}

	@Override
	public List<VesselSectorBean> getVesselSectorList(int limit, int offset) {
		List<VesselSectorBean> lVesselSectorBean = new ArrayList<>();

		try {
			lVesselSectorBean = jdbcTemplate.query(VesselSectorQueryUtil.sViewVesselDetails, new BeanPropertyRowMapper<>(
					VesselSectorBean.class));

			try {
				VesselSectorBean beanLog = new VesselSectorBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselSectorList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lVesselSectorBean;
	}

	@Override
	public List getSector() {
		List<SelectivityBean> sectorList = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselSectorQueryUtil.sSectorDropDown);
			for (Map<String, Object> row : rows) {
				SelectivityBean bean = new SelectivityBean();
				bean.setId(row.get("sector").toString());
				bean.setText(row.get("sectorName").toString());
				sectorList.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSector", e);
		}
		return sectorList;
	}

	@Override
	public List getVessel() {

		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			List<Map<String, Object>> Row = jdbcTemplate.queryForList(VesselSectorQueryUtil.sVesselDropDown);
			for (Map<String, Object> row : Row) {
				SelectivityBean bean = new SelectivityBean();
				bean.setId(row.get("vesselCode").toString());
				bean.setText(row.get("vesselName").toString());
				vesselList.add(bean);
			}
		} catch (Exception e) {

		}
		return vesselList;
	}

	@Override
	public VesselSectorBean editVesselSector(VesselSectorBean objVesselSectorBean) throws CustomException {
		String sector = objVesselSectorBean.getSector();
		String vesselCode = objVesselSectorBean.getVesselCode();
		try {
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { sector, vesselCode };
			Map row = jdbcTemplate.queryForMap(VesselSectorQueryUtil.sEditVesselSector, params, types);

			objVesselSectorBean.setSector((String) row.get("sector"));
			objVesselSectorBean.setVesselCode((String) row.get("vesselCode"));
			objVesselSectorBean.setVesselName((String) row.get("vesselName"));
			objVesselSectorBean.setVesselCapacity((BigDecimal) row.get("vesselCapacity"));

		}

		catch (DataAccessException e) {
			//LOGGER.error("Error in editVesselSector", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return objVesselSectorBean;
	}

	@Override
	public boolean deleteVesselSector(String serviceId) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0;
		int value1 = 0;
		try {
			VesselSectorBean vesselSectorBean = getVesselValues(serviceId);
			List<VesselSectorAllocationBean> oldVesselSectorAllocationBean = vesselSectorBean.getVesselTab();
			List<VesselSectorPriorityBean> oldVesselSectorPriorityBean = vesselSectorBean.getPriorityTab();
			value = jdbcTemplate.update(VesselSectorQueryUtil.sDeleteVesselSectorDtl, Integer.parseInt(serviceId));
			value1 = jdbcTemplate.update(VesselSectorQueryUtil.sDeleteVesselSectorHeader, Integer.parseInt(serviceId));

			if (value != 0 && value1 != 0) {
				issucces = true;
				UserLog userLog = userlogDao.userLogForDelete(vesselSectorBean, serviceId, userDetails.getUserId());
				auditLogDao.auditLogForDelete(vesselSectorBean, userLog, null);
				if(oldVesselSectorAllocationBean != null){
					for(VesselSectorAllocationBean bean : oldVesselSectorAllocationBean){
						UserLog userLog1 = userlogDao.userLogForDelete(bean, serviceId, userDetails.getUserId());
						auditLogDao.auditLogForDelete(bean, userLog1, null);
					}
				}
				if(oldVesselSectorPriorityBean != null){
					for(VesselSectorPriorityBean bean : oldVesselSectorPriorityBean){
						UserLog userLog1 = userlogDao.userLogForDelete(bean, serviceId, userDetails.getUserId());
						auditLogDao.auditLogForDelete(bean, userLog1, null);
					}
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public VesselSectorResultBean getSlotAccount() throws Exception {
		VesselSectorResultBean resultBean = new VesselSectorResultBean();
		List<VesselSectorBean> slotList = new ArrayList<>();
		try {
			slotList = jdbcTemplate.query(VesselSectorQueryUtil.sSlotDropDown, new BeanPropertyRowMapper<>(VesselSectorBean.class));
			resultBean.setSlotAccountList(slotList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;

	}

	@Override
	public VesselSectorResultBean getCustomer() {
		VesselSectorResultBean resultBean = new VesselSectorResultBean();
		List<VesselSectorBean> customerList = new ArrayList<>();
		try {
			customerList = jdbcTemplate.query(VesselSectorQueryUtil.sCustomerDropDown, new BeanPropertyRowMapper<>(
					VesselSectorBean.class));
			resultBean.setCustomerList(customerList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public List<SelectivityBean> getPol() throws Exception {

		List<SelectivityBean> polList = new ArrayList<>();
		try {
			List<Map<String, Object>> Row = jdbcTemplate.queryForList(VesselSectorQueryUtil.sPortDropDown);
			for (Map<String, Object> row : Row) {
				SelectivityBean bean = new SelectivityBean();
				bean.setId(row.get("polCode").toString());
				bean.setText(row.get("polCode").toString());

				polList.add(bean);
			}
		} catch (Exception e) {
		}
		return polList;

	}

	@Override
	public List<SelectivityBean> getCapacity(String vesselCode) throws Exception {

		List<SelectivityBean> capacityList = new ArrayList<>();
		try {
			List<Map<String, Object>> Row = jdbcTemplate.queryForList(VesselSectorQueryUtil.sVesselCapacityOnchange, vesselCode);

			for (Map<String, Object> row : Row) {
				SelectivityBean bean = new SelectivityBean();
				bean.setId(row.get("vesselCapacity").toString());
				bean.setText(row.get("vesselCapacity").toString());
				capacityList.add(bean);
			}

			// TODO: handle exception
		} catch (Exception e) {
		}
		// TODO Auto-generated method stub
		return capacityList;
	}

	@Override
	public VesselSectorBean getVesselValues(String serviceId) throws CustomException {
		VesselSectorBean objBean = new VesselSectorBean();
		try {
			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] { Integer.parseInt(serviceId) };
			Map row = jdbcTemplate.queryForMap(VesselSectorQueryUtil.sEditHeaderInfo, params, types);
			objBean.setSector((String) row.get("sector_code"));
			objBean.setVesselCode((String) row.get("vessel_code"));
			objBean.setTotalCapacity((BigDecimal) (row.get("total_capacity")));
			objBean.setTotalWeight(String.valueOf(row.get("total_weight")));
			objBean.setTotalImcoCapacity((BigDecimal) (row.get("imco_capacity")));
			objBean.setOogCapacity((BigDecimal) (row.get("oog_capacity")));
			objBean.setTotalReferCapacity((BigDecimal) (row.get("refer_capacity")));
			objBean.setEbAllocation((Double) (row.get("eb_allocation")));
			objBean.setWbAllocation((Double) (row.get("wb_allocation")));
			objBean.setNbAllocation((Double) (row.get("nb_allocation")));
			objBean.setSbAllocation((Double) (row.get("sb_allocation")));
			objBean.setEbAllocationWeight((Double) (row.get("eb_wgt_allocation")));
			objBean.setWbAllocationWeight((Double) (row.get("wb_wgt_allocation")));
			objBean.setNbAllocationWeight((Double) (row.get("nb_wgt_allocation")));
			objBean.setSbAllocationWeight((Double) (row.get("sb_wgt_allocation")));
			List<VesselSectorPriorityBean> priDetailList = new ArrayList<>();
			List<VesselSectorAllocationBean> vesDetailList = new ArrayList<>();

			List<Map<String, Object>> vesrowdetails = jdbcTemplate.queryForList(VesselSectorQueryUtil.GET_vessDtl_Info, new Object[] { Integer.parseInt(serviceId) });
			for (Map row1 : vesrowdetails) {
				
				VesselSectorAllocationBean vestabInfo = new VesselSectorAllocationBean();
				vestabInfo.setMloCode((String) row1.get("mlo_code"));
				vestabInfo.setPercentage((BigDecimal) (row1.get("percentage")));
				vestabInfo.setTotalTeus((Integer) (row1.get("teus")));
				vestabInfo.setWeight((Integer) (row1.get("weight")));
				vestabInfo.setVesFromDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row1.get("from_date")));
				vestabInfo.setVesToDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row1.get("to_date")));
				vestabInfo.setNhsmoves((Integer) (row1.get("nhs_moves")));
				vesDetailList.add(vestabInfo);
				objBean.setVesselTab(vesDetailList);
			}

			List<Map<String, Object>> prirowdetails = jdbcTemplate.queryForList(VesselSectorQueryUtil.GET_prioDtl_Info, new Object[] { Integer.parseInt(serviceId) });
			for (Map row2 : prirowdetails) {
				VesselSectorPriorityBean priotabInfo = new VesselSectorPriorityBean();
				priotabInfo.setMloCode((String) row2.get("mlo_code"));
				priotabInfo.setPolCode((String) row2.get("pol"));
				priotabInfo.setPercentage((BigDecimal) (row2.get("percentage")));
				priotabInfo.setTotalTeus((Integer) (row2.get("teus")));
				priotabInfo.setWeight((Integer) (row2.get("weight")));
				priotabInfo.setPriFromDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row2.get("from_date")));
				priotabInfo.setPriToDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row2.get("to_date")));
				priDetailList.add(priotabInfo);
				objBean.setPriorityTab(priDetailList);
			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in getList", e);
			throw new CustomException(VesselMasterMsgUtil.ERROR_ADD);
		}
		return objBean;
	}
}
