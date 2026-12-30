package com.feedertech.master.vessel;

import java.sql.Types;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationService;
import com.feedertech.master.country.CommonMsgUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselapproval.VesselApprovalQueryUtil;


@Repository
public class VesselMasterDAOImpl implements VesselMasterDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselMasterDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	private GFSVoyageIntegrationService gfsvoyageintegrationservice;
	
	@SuppressWarnings("deprecation")
	@Override
	public boolean addVesselMaster(VesselMasterBean objVesselMasterBean, String userId) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		int i = 1;
		int j = 0;
		Integer masterId;
		Long vesAppId = objVesselMasterBean.getVesAppId();
		// String draftId = objVesselMasterBean.getDraftId();
		NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			Map<String, Object> vesselMap = new HashMap<>();

			vesselMap.put("vesselCode", objVesselMasterBean.getVesselCode().trim().toUpperCase());
			vesselMap.put("vesselName", objVesselMasterBean.getVesselName().trim().toUpperCase());

			vesselMap.put("vendorCode", objVesselMasterBean.getVendorCode());
			vesselMap.put("imoNumber", objVesselMasterBean.getImoNumber());
			vesselMap.put("flagOfficialNumber", objVesselMasterBean.getFlagOfficialNumber());
			vesselMap.put("callSign", objVesselMasterBean.getCallSign());
			vesselMap.put("yearPlace", objVesselMasterBean.getYearPlace());
			vesselMap.put("loaLBP", objVesselMasterBean.getLoaLBP());
			vesselMap.put("beam", objVesselMasterBean.getBeam());
			vesselMap.put("grossReg", objVesselMasterBean.getGrossReg());
			vesselMap.put("netRegdTonnage", objVesselMasterBean.getNetRegdTonnage());
			vesselMap.put("summerDwtDraft", objVesselMasterBean.getSummerDwtDraft());
			vesselMap.put("noOfCrew", objVesselMasterBean.getNoOfCrew());
			vesselMap.put("freshWaterCapacity", objVesselMasterBean.getFreshWaterCapacity());
			vesselMap.put("foCapacity", objVesselMasterBean.getFoCapacity());
			vesselMap.put("fuelOilType", objVesselMasterBean.getFuelOilType());
			vesselMap.put("fuelOilCst", objVesselMasterBean.getFuelOilCst());
			vesselMap.put("portFoConsumSpeed", objVesselMasterBean.getPortFoConsumSpeed());
			vesselMap.put("gasOilCapacity", objVesselMasterBean.getGasOilCapacity());
			vesselMap.put("gasOilType", objVesselMasterBean.getGasOilType());
			vesselMap.put("portGasOilConsumDay", objVesselMasterBean.getPortGasOilConsumDay());
			vesselMap.put("vesselSpeed", objVesselMasterBean.getVesselSpeed());
			vesselMap.put("vesselCapacity", objVesselMasterBean.getVesselCapacity());
			vesselMap.put("createdBy", userId);
			vesselMap.put("craneCapacity", objVesselMasterBean.getCraneCapacity());
			vesselMap.put("noRefPoints", objVesselMasterBean.getNoRefPoints());
			vesselMap.put("noRefPointsUnder", objVesselMasterBean.getNoRefPointsUnder());
			vesselMap.put("highCubeLoad", objVesselMasterBean.getHighCubeLoad());
			vesselMap.put("swlOfCranes", objVesselMasterBean.getSwlOfCranes());
			vesselMap.put("noOfCranes", objVesselMasterBean.getNoOfCranes());
			vesselMap.put("steamFoConsum", objVesselMasterBean.getSteamFoConsum());
			vesselMap.put("steamGasOilConsumDay", objVesselMasterBean.getSteamGasOilConsumDay());
			vesselMap.put("isActive", objVesselMasterBean.getIsActive());
			vesselMap.put("gear", objVesselMasterBean.getGear());
			vesselMap.put("deck", objVesselMasterBean.getDeck());
			vesselMap.put("isFlag", objVesselMasterBean.getIsFlag());
			vesselMap.put("classCode", objVesselMasterBean.getClassCode());
			vesselMap.put("summerDraft", objVesselMasterBean.getSummerDraft());
			vesselMap.put("dwt", objVesselMasterBean.getDwt());
			vesselMap.put("registry", objVesselMasterBean.getRegistry());
			vesselMap.put("nominalTeus", objVesselMasterBean.getNominalTeus());
			vesselMap.put("satcNo", objVesselMasterBean.getSatcNo());
			
//			vesselMap.put("fomeCons12Kts", objVesselMasterBean.getFomeCons12Kts());
//			vesselMap.put("fomeCons13Kts", objVesselMasterBean.getFomeCons13Kts());
//			vesselMap.put("fomeCons14Kts", objVesselMasterBean.getFomeCons14Kts());
//			vesselMap.put("fomeCons15Kts", objVesselMasterBean.getFomeCons15Kts());
//			vesselMap.put("fomeCons16Kts", objVesselMasterBean.getFomeCons16Kts());
//			vesselMap.put("fomeCons17Kts", objVesselMasterBean.getFomeCons17Kts());
			
			vesselMap.put("fomeCons8Kts", objVesselMasterBean.getFomeCons8Kts());
	        vesselMap.put("fomeCons9Kts", objVesselMasterBean.getFomeCons9Kts());
	        vesselMap.put("fomeCons10Kts", objVesselMasterBean.getFomeCons10Kts());
	        vesselMap.put("fomeCons11Kts", objVesselMasterBean.getFomeCons11Kts());
	        vesselMap.put("fomeCons12Kts", objVesselMasterBean.getFomeCons12Kts());
	        vesselMap.put("fomeCons13Kts", objVesselMasterBean.getFomeCons13Kts());
	        vesselMap.put("fomeCons14Kts", objVesselMasterBean.getFomeCons14Kts());
	        vesselMap.put("fomeCons15Kts", objVesselMasterBean.getFomeCons15Kts());
	        vesselMap.put("fomeCons16Kts", objVesselMasterBean.getFomeCons16Kts());
	        vesselMap.put("fomeCons17Kts", objVesselMasterBean.getFomeCons17Kts());
	        vesselMap.put("fomeCons18Kts", objVesselMasterBean.getFomeCons18Kts());

	       
	        vesselMap.put("foPortCons8Kts", objVesselMasterBean.getFoPortCons8Kts());
	        vesselMap.put("foPortCons9Kts", objVesselMasterBean.getFoPortCons9Kts());
	        vesselMap.put("foPortCons10Kts", objVesselMasterBean.getFoPortCons10Kts());
	        vesselMap.put("foPortCons11Kts", objVesselMasterBean.getFoPortCons11Kts());
	        vesselMap.put("foPortCons12Kts", objVesselMasterBean.getFoPortCons12Kts());
	        vesselMap.put("foPortCons13Kts", objVesselMasterBean.getFoPortCons13Kts());
	        vesselMap.put("foPortCons14Kts", objVesselMasterBean.getFoPortCons14Kts());
	        vesselMap.put("foPortCons15Kts", objVesselMasterBean.getFoPortCons15Kts());
	        vesselMap.put("foPortCons16Kts", objVesselMasterBean.getFoPortCons16Kts());
	        vesselMap.put("foPortCons17Kts", objVesselMasterBean.getFoPortCons17Kts());
	        vesselMap.put("foPortCons18Kts", objVesselMasterBean.getFoPortCons18Kts());
			
			vesselMap.put("perAuxConsSea", objVesselMasterBean.getPerAuxConsSea());
			vesselMap.put("portConsWithCranes", objVesselMasterBean.getPortConsWithCranes());
			vesselMap.put("portConsWithoutCranes", objVesselMasterBean.getPortConsWithoutCranes());
			vesselMap.put("perReeferConsSea", objVesselMasterBean.getPerReeferConsSea());
			vesselMap.put("perReeferConsPort", objVesselMasterBean.getPerReeferConsPort());
			vesselMap.put("mobNo", objVesselMasterBean.getMobNo());
			vesselMap.put("status", "A");
			vesselMap.put("fromDate", objVesselMasterBean.getFromDate());
			vesselMap.put("toDate", objVesselMasterBean.getToDate());
			vesselMap.put("comCategory",objVesselMasterBean.getComCategory());
			vesselMap.put("commVesselType",objVesselMasterBean.getCommVesselType());
			vesselMap.put("charteredType",objVesselMasterBean.getCharteredType());
			vesselMap.put("purchasedate", objVesselMasterBean.getPurchasedate());
			vesselMap.put("vesselEmailID", objVesselMasterBean.getVesselEmailID());

			i = jdbcTemplate.queryForInt(VesselMasterQueryUtil.sCheckVesselCodeAndNameUpdate, new Object[] { objVesselMasterBean.getVesselCode().trim().toUpperCase()});
			if (i == 0) {
				i = jdbcTemplate.queryForInt(VesselMasterQueryUtil.sCheckVesselname_imo_number, new Object[] { objVesselMasterBean.getVesselName().trim().toUpperCase(),objVesselMasterBean.getImoNumber(), objVesselMasterBean.getFromDate(), objVesselMasterBean.getToDate() });
			}
			if (i == 0) {
				namedjdbcTemplate.update(VesselMasterQueryUtil.sAddVesselMaster, vesselMap);
				UserLog userLog = userlogDao.userLogForInsert(objVesselMasterBean, objVesselMasterBean.getVesselCode().trim().toUpperCase(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objVesselMasterBean, userLog, null);
				isAdded = true;
				jdbcTemplate.update(VesselMasterQueryUtil.sAddVslLog,
						new Object[] { objVesselMasterBean.getVesselCode().trim().toUpperCase(), objVesselMasterBean.getFromDate(), objVesselMasterBean.getToDate(),
								objVesselMasterBean.getIsFlag() });
				if (vesAppId != null) {
					String OpStatus = "A";
					j = jdbcTemplate.update(VesselApprovalQueryUtil.VESSEL_OPERATION_STATUS,
							new Object[] { OpStatus, objVesselMasterBean.getVesselCode(),userDetails.getUserId(), vesAppId });
					int k = jdbcTemplate.queryForInt(VesselApprovalQueryUtil.CHK_VESSEL_APPROVAL_CHARTERHIRE_HDR, new Object[] { vesAppId });
					if (k > 0) {
						int l = jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_VESSEL_APPROVAL_CHARTERHIRE_HDR, new Object[] {
								objVesselMasterBean.getVesselCode(), vesAppId });
					}

				}
				System.out.println("isAdded");
				System.out.print(isAdded);
				
				gfsvoyageintegrationservice.vesselMasterSync(objVesselMasterBean.getVesselCode().trim().toUpperCase(),"Auto Sync - Save");
			}

		} catch (Exception e) {
			//LOGGER.error("Error in addVesselMaster", e);
			e.printStackTrace();
		}
		return isAdded;
	}

	@Override
	public List<VesselMasterBean> getVesselMasterList(int limit, int offset, String formCode, String userId) {
		List<VesselMasterBean> lVesselMasterBean = new ArrayList<>();

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lVesselMasterBean = jdbcTemplate.query(VesselMasterQueryUtil.sViewVesselDetails, new BeanPropertyRowMapper<>(
					VesselMasterBean.class));

			try {
				VesselMasterBean beanLog = new VesselMasterBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch ( Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lVesselMasterBean;
	}

	@Override
	public List<VesselMasterBean> getVesselMasterListExcel(int limit, int offset, String formCode, String userId) {
		List<VesselMasterBean> lVesselMasterBeanExcel = new ArrayList<>();

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lVesselMasterBeanExcel = jdbcTemplate.query(VesselMasterQueryUtil.sViewVesselDetailsExcel, new BeanPropertyRowMapper<>(
					VesselMasterBean.class));

		} catch ( Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in getVesselMasterList", e);
		}
		return lVesselMasterBeanExcel;
	}

	@Override
	public List<SelectivityBean> getOwner() throws Exception {

		List<SelectivityBean> ownerList = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> Row = jdbcTemplate.queryForList(VesselMasterQueryUtil.sOwnerDropDown);
			for (Map<String, Object> row : Row) {
				SelectivityBean bean = new SelectivityBean();
				bean.setId(row.get("vendorCode").toString());
				bean.setText(row.get("owner").toString());

				ownerList.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ownerList;
	}

	@Override
	public VesselMasterBean editVesselMaster(String vesselCode) throws CustomException {
		VesselMasterBean objVesselMasterBean = new VesselMasterBean();

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			objVesselMasterBean = jdbcTemplate.queryForObject(VesselMasterQueryUtil.GET_VESSEL_MASTER_DETAILS_FOR_EDIT, new Object[] { vesselCode },
					new BeanPropertyRowMapper<>(VesselMasterBean.class));

			objVesselMasterBean.setisEdit(true);

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Vessel Master List", e);
		}
		return objVesselMasterBean;
	}

	@Override
	public VesselMasterBean editVesselMasterDraft(String vesAppId) throws CustomException {
		VesselMasterBean objVesselMasterBean = new VesselMasterBean();
//		System.out.println(vesAppId);
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			objVesselMasterBean = jdbcTemplate.queryForObject(VesselMasterQueryUtil.GET_VESSEL_MASTER_DRAFT_DETAILS_FOR_EDIT,
					new Object[] { Integer.parseInt(vesAppId) }, new BeanPropertyRowMapper<>(VesselMasterBean.class));

			objVesselMasterBean.setisDraft(true);

		} catch ( Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Vessel Master Draft List", e);
			e.printStackTrace();
		}
		return objVesselMasterBean;
	}

	@Override
	public VesselMasterResultBean updateVesselMaster(VesselMasterBean objVesselMasterBean, String userId) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		int i = 1;
		Integer count = 0;
		Integer countCat = 0;
		VesselMasterResultBean bean = new VesselMasterResultBean();
		VesselMasterBean oldVesselMaster = editVesselMaster(objVesselMasterBean.getVesselCode().trim().toUpperCase());
		NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
		String vesselCode = objVesselMasterBean.getVesselCode().trim().toUpperCase();
		String typeFromDate = objVesselMasterBean.getTypFromDate();
		String opType = objVesselMasterBean.getIsFlag();
		String oldType = objVesselMasterBean.getOldVesselType();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			Map<String, Object> vesselMap = new HashMap<>();

			vesselMap.put("vesselCode", objVesselMasterBean.getVesselCode().trim().toUpperCase());
			vesselMap.put("vesselName", objVesselMasterBean.getVesselName().trim().toUpperCase());
			vesselMap.put("vendorCode", objVesselMasterBean.getVendorCode());
			vesselMap.put("imoNumber", objVesselMasterBean.getImoNumber());
			vesselMap.put("flagOfficialNumber", objVesselMasterBean.getFlagOfficialNumber());
			vesselMap.put("callSign", objVesselMasterBean.getCallSign());
			vesselMap.put("yearPlace", objVesselMasterBean.getYearPlace());
			vesselMap.put("loaLBP", objVesselMasterBean.getLoaLBP());
			vesselMap.put("beam", objVesselMasterBean.getBeam());
			vesselMap.put("grossReg", objVesselMasterBean.getGrossReg());
			vesselMap.put("netRegdTonnage", objVesselMasterBean.getNetRegdTonnage());
			vesselMap.put("summerDwtDraft", objVesselMasterBean.getSummerDwtDraft());
			vesselMap.put("noOfCrew", objVesselMasterBean.getNoOfCrew());
			vesselMap.put("freshWaterCapacity", objVesselMasterBean.getFreshWaterCapacity());
			vesselMap.put("foCapacity", objVesselMasterBean.getFoCapacity());
			vesselMap.put("fuelOilType", objVesselMasterBean.getFuelOilType());
			vesselMap.put("fuelOilCst", objVesselMasterBean.getFuelOilCst());
			vesselMap.put("portFoConsumSpeed", objVesselMasterBean.getPortFoConsumSpeed());
			vesselMap.put("gasOilCapacity", objVesselMasterBean.getGasOilCapacity());
			vesselMap.put("gasOilType", objVesselMasterBean.getGasOilType());
			vesselMap.put("portGasOilConsumDay", objVesselMasterBean.getPortGasOilConsumDay());
			vesselMap.put("vesselSpeed", objVesselMasterBean.getVesselSpeed());
			vesselMap.put("vesselCapacity", objVesselMasterBean.getVesselCapacity());
			vesselMap.put("modifiedBy", userId);
			vesselMap.put("craneCapacity", objVesselMasterBean.getCraneCapacity());
			vesselMap.put("noRefPoints", objVesselMasterBean.getNoRefPoints());
			vesselMap.put("noRefPointsUnder", objVesselMasterBean.getNoRefPointsUnder());			
			vesselMap.put("highCubeLoad", objVesselMasterBean.getHighCubeLoad());
			vesselMap.put("swlOfCranes", objVesselMasterBean.getSwlOfCranes());
			vesselMap.put("noOfCranes", objVesselMasterBean.getNoOfCranes());
			vesselMap.put("steamFoConsum", objVesselMasterBean.getSteamFoConsum());
			vesselMap.put("steamGasOilConsumDay", objVesselMasterBean.getSteamGasOilConsumDay());
			vesselMap.put("isActive", objVesselMasterBean.getIsActive());
			vesselMap.put("gear", objVesselMasterBean.getGear());
			vesselMap.put("deck", objVesselMasterBean.getDeck());
			vesselMap.put("isFlag", objVesselMasterBean.getIsFlag());
			vesselMap.put("classCode", objVesselMasterBean.getClassCode());
			vesselMap.put("summerDraft", objVesselMasterBean.getSummerDraft());
			vesselMap.put("dwt", objVesselMasterBean.getDwt());
			vesselMap.put("registry", objVesselMasterBean.getRegistry());
			vesselMap.put("nominalTeus", objVesselMasterBean.getNominalTeus());
			vesselMap.put("satcNo", objVesselMasterBean.getSatcNo());
			
//			vesselMap.put("fomeCons12Kts", objVesselMasterBean.getFomeCons12Kts());
//			vesselMap.put("fomeCons13Kts", objVesselMasterBean.getFomeCons13Kts());
//			vesselMap.put("fomeCons14Kts", objVesselMasterBean.getFomeCons14Kts());
//			vesselMap.put("fomeCons15Kts", objVesselMasterBean.getFomeCons15Kts());
//			vesselMap.put("fomeCons16Kts", objVesselMasterBean.getFomeCons16Kts());
//			vesselMap.put("fomeCons17Kts", objVesselMasterBean.getFomeCons17Kts());
			
			vesselMap.put("fomeCons8Kts", objVesselMasterBean.getFomeCons8Kts());
	        vesselMap.put("fomeCons9Kts", objVesselMasterBean.getFomeCons9Kts());
	        vesselMap.put("fomeCons10Kts", objVesselMasterBean.getFomeCons10Kts());
	        vesselMap.put("fomeCons11Kts", objVesselMasterBean.getFomeCons11Kts());
	        vesselMap.put("fomeCons12Kts", objVesselMasterBean.getFomeCons12Kts());
	        vesselMap.put("fomeCons13Kts", objVesselMasterBean.getFomeCons13Kts());
	        vesselMap.put("fomeCons14Kts", objVesselMasterBean.getFomeCons14Kts());
	        vesselMap.put("fomeCons15Kts", objVesselMasterBean.getFomeCons15Kts());
	        vesselMap.put("fomeCons16Kts", objVesselMasterBean.getFomeCons16Kts());
	        vesselMap.put("fomeCons17Kts", objVesselMasterBean.getFomeCons17Kts());
	        vesselMap.put("fomeCons18Kts", objVesselMasterBean.getFomeCons18Kts());

	       
	        vesselMap.put("foPortCons8Kts", objVesselMasterBean.getFoPortCons8Kts());
	        vesselMap.put("foPortCons9Kts", objVesselMasterBean.getFoPortCons9Kts());
	        vesselMap.put("foPortCons10Kts", objVesselMasterBean.getFoPortCons10Kts());
	        vesselMap.put("foPortCons11Kts", objVesselMasterBean.getFoPortCons11Kts());
	        vesselMap.put("foPortCons12Kts", objVesselMasterBean.getFoPortCons12Kts());
	        vesselMap.put("foPortCons13Kts", objVesselMasterBean.getFoPortCons13Kts());
	        vesselMap.put("foPortCons14Kts", objVesselMasterBean.getFoPortCons14Kts());
	        vesselMap.put("foPortCons15Kts", objVesselMasterBean.getFoPortCons15Kts());
	        vesselMap.put("foPortCons16Kts", objVesselMasterBean.getFoPortCons16Kts());
	        vesselMap.put("foPortCons17Kts", objVesselMasterBean.getFoPortCons17Kts());
	        vesselMap.put("foPortCons18Kts", objVesselMasterBean.getFoPortCons18Kts());
			
			
			vesselMap.put("perAuxConsSea", objVesselMasterBean.getPerAuxConsSea());
			vesselMap.put("portConsWithCranes", objVesselMasterBean.getPortConsWithCranes());
			vesselMap.put("portConsWithoutCranes", objVesselMasterBean.getPortConsWithoutCranes());
			vesselMap.put("perReeferConsSea", objVesselMasterBean.getPerReeferConsSea());
			vesselMap.put("perReeferConsPort", objVesselMasterBean.getPerReeferConsPort());
			vesselMap.put("mobNo", objVesselMasterBean.getMobNo());
			vesselMap.put("fromDate", objVesselMasterBean.getFromDate());
			vesselMap.put("toDate", objVesselMasterBean.getToDate());
			vesselMap.put("comCategory",objVesselMasterBean.getComCategory());
			vesselMap.put("commVesselType",objVesselMasterBean.getCommVesselType());
			vesselMap.put("charteredType",objVesselMasterBean.getCharteredType());
			vesselMap.put("purchasedate", objVesselMasterBean.getPurchasedate());
			vesselMap.put("vesselEmailID", objVesselMasterBean.getVesselEmailID());
			
			if(vesselMap.put("purchasedate", objVesselMasterBean.getPurchasedate())==""){
				namedjdbcTemplate.update(VesselMasterQueryUtil.sUpdatepurchasedate,vesselMap);
				

			}else
			{
				namedjdbcTemplate.update(VesselMasterQueryUtil.sUpdatepurchasedatevalue,vesselMap);
			}

			i = jdbcTemplate.queryForInt(VesselMasterQueryUtil.sCheckVesselCodeAndNameUpdate, new Object[] { vesselCode });
		
			if (i == 1) {
				i = jdbcTemplate.queryForInt(VesselMasterQueryUtil.sCheckVesselname_imo_number, new Object[] { objVesselMasterBean.getVesselName().trim().toUpperCase(),objVesselMasterBean.getImoNumber(), objVesselMasterBean.getFromDate(), objVesselMasterBean.getToDate()});
			}
			if (i == 1) {

				namedjdbcTemplate.update(VesselMasterQueryUtil.sUpdateVesselMaster, vesselMap);
				UserLog userLog = userlogDao.userLogForUpdate(oldVesselMaster, objVesselMasterBean, objVesselMasterBean.getVesselCode().trim().toUpperCase(),
						userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldVesselMaster, objVesselMasterBean, userLog, null);
				isAdded = true;

				if(!oldType.equals(opType)) {
				if (vesselCode != null && typeFromDate != null && objVesselMasterBean.isCheckType()) {

					isAdded = getTypeInsertLog(vesselCode, typeFromDate, oldType);

				}

				if (typeFromDate != null && !typeFromDate.isEmpty() && objVesselMasterBean.isCheckType()) {
					count = jdbcTemplate.queryForObject(VesselMasterQueryUtil.CheckCount, new Object[] { typeFromDate, vesselCode }, Integer.class);

					if (count == 0) {

						isAdded = updateTypeLog(vesselCode, typeFromDate, oldType);

					} else {
						isAdded = false;
						bean.setMessage("Log Not Updated");
					}

				}

				if (typeFromDate != null && !typeFromDate.isEmpty() && objVesselMasterBean.isCheckType()) {

					countCat = jdbcTemplate.queryForObject(VesselMasterQueryUtil.CheckCount, new Object[] { typeFromDate, vesselCode }, Integer.class);

					if (countCat == 0) {

						int[] typesReason = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
						Object[] reasonParams = new Object[] { vesselCode, typeFromDate, opType };
						jdbcTemplate.update(VesselMasterQueryUtil.INSERT_NEW_TYPE_LOG, reasonParams, typesReason);
						isAdded = true;
					} else {
						isAdded = false;
						bean.setMessage("Log Not Added");
					}
				}

			}
				
				gfsvoyageintegrationservice.vesselMasterSync(vesselCode,"Auto Sync - Update");
			}
			
			bean.setSuccess(isAdded);
		} catch (Exception e) {
			//LOGGER.error("Error in update Vessel Master", e);
			e.printStackTrace();
		}
		return bean;
	}

	private boolean updateTypeLog(String vesselCode, String typeFromDate, String oldType) {
		// TODO Auto-generated method stub
		boolean isupdate = false;
		
		try {
			if (oldType != null && !oldType.isEmpty()) {

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselMasterQueryUtil.GET_Date, new Object[] { vesselCode });

				
				VesselMasterBean bean = new VesselMasterBean();
				for (Map row : rows) {
					
					if(row.get("from_date").toString() != null && !row.get("from_date").toString().isEmpty() ) {
						
					bean.setTypFromDate(row.get("from_date").toString());
					bean.setVesselCode(row.get("vessel_code").toString());
					
					}
					
				}

				if(bean.getTypFromDate() != null && !bean.getTypFromDate().isEmpty() ) {
					
				int[] typesReason = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] reasonParams = new Object[] { typeFromDate, vesselCode.toUpperCase(), bean.getTypFromDate() };
				jdbcTemplate.update(VesselMasterQueryUtil.UPDATE_TYPE_LOG, reasonParams, typesReason);
				isupdate = true;
				
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isupdate;
	}

	private boolean getTypeInsertLog(String vesselCode, String typeFromDate,  String oldType) {
		// TODO Auto-generated method stub
		boolean issuccess = false;
		int count = 0;

		try {

			if (vesselCode != null) {

				count = jdbcTemplate.queryForObject(VesselMasterQueryUtil.sCheckFLAGLog, new Object[] { oldType, vesselCode }, Integer.class);

				if (count == 0) {

					jdbcTemplate.update(VesselMasterQueryUtil.INSERT_OLD_TYPE_LOG, vesselCode, typeFromDate, oldType);
					issuccess = true;

				} else {

					issuccess = false;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return issuccess;
	}

	@Override
	public VesselMasterResultBean deleteVesselMaster(String vesselCode, int vesAppId) throws CustomException {
		VesselMasterResultBean vesselMasterResultBean = new VesselMasterResultBean();
		int val = 0;
		int j = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselMasterBean oldVesselMaster = editVesselMaster(vesselCode);
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int checkVesselInVoyage = jdbcTemplate.queryForObject(VesselMasterQueryUtil.checkVesselInVoyage,Integer.class,vesselCode);
			if(checkVesselInVoyage==0){
				val = jdbcTemplate.update(VesselMasterQueryUtil.sDeleteVesselMaster, new Object[] { vesselCode });
				jdbcTemplate.update(VesselMasterQueryUtil.sDeleteVesselMasterlog, new Object[] { vesselCode });
				if (vesAppId != 0) {
					String OpStatus = "C";
					j = jdbcTemplate.update(VesselApprovalQueryUtil.CHNAGE_VESSEL_OPERATION_STATUS, new Object[] { OpStatus, vesAppId });
				}
				if (val > 0){
					UserLog userLog = userlogDao.userLogForDelete(oldVesselMaster, vesselCode, userDetails.getUserId());
					auditLogDao.auditLogForDelete(oldVesselMaster, userLog, null);
					vesselMasterResultBean.setSuccess(true);
				}
			}else{
				vesselMasterResultBean.setMessage("Cannot be deleted, Related record exists!!");
				vesselMasterResultBean.setSuccess(false);
			}
		} catch ( Exception e) {
			//LOGGER.error("Error in Delete Vessel Master", e);
			e.printStackTrace();
		}

		return vesselMasterResultBean;
	}

	@Override
	public List getVessel() {
		List lVesselMasterBean = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselMasterQueryUtil.sVesselDropDown);

			for (Map row : rows) {
				VesselMasterBean bean = new VesselMasterBean();
				bean.setVesselCode((String) row.get("vesselCode"));
				bean.setVesselName((String) row.get("vesselName"));
				lVesselMasterBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVessel", e);
		}
		return lVesselMasterBean;
	}

	@Override
	public VesselMasterResultBean checkCodeName(VesselMasterBean vesselMasterBean) throws CustomException {
		VesselMasterResultBean vesselMasterResultBean = new VesselMasterResultBean();
		boolean isDuplicate = false;
		int i = 0;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			i = jdbcTemplate.queryForInt(VesselMasterQueryUtil.CHECK_VESSEL_CODE, new Object[] { vesselMasterBean.getVesselCode().trim().toUpperCase() });
			if(i > 0)
				vesselMasterResultBean.setCode(true);
			/*else{
				i = jdbcTemplate.queryForInt(VesselMasterQueryUtil.CHECK_VESSEL_NAME, new Object[] { vesselMasterBean.getVesselName().trim().toUpperCase() });
				if(i > 0)
					vesselMasterResultBean.setName(true);
			}*/
		} catch (DataAccessException e) {
			//LOGGER.error("Error in checkCustomerExist", e);
			throw new CustomException(CommonMsgUtil.ERROR_CHECK_DUP);
		}

		return vesselMasterResultBean;
	}
	
	
	@Override
	public VesselMasterResultBean checkTypeofOperation(VesselMasterBean vesselMasterBean) throws CustomException {
		VesselMasterResultBean vesselMasterResultBean = new VesselMasterResultBean();
		boolean isCheck = false;
		int i = 0;
		
		try {
			SimpleDateFormat formatter1=new SimpleDateFormat("dd/MM/yyyy"); 
			String vesselCode ="",flagType="",fromDate="",toDate="";
			
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselMasterQueryUtil.CHECK_TYPE_OF_OPERATION, new Object[] { vesselMasterBean.getVesselCode().trim().toUpperCase() });
			
			for (Map row : rows) {
				 vesselCode = ((String) row.get("vesselCode"));
				 flagType = ((String) row.get("flag"));
				 fromDate = ((String) row.get("fromDate"));
				 toDate = ((String) row.get("toDate"));
			}
			
			 Date todt =formatter1.parse(toDate);
			 Date frmdt =formatter1.parse(vesselMasterBean.getFromDate());
			
			if(!flagType.equalsIgnoreCase(vesselMasterBean.getIsFlag())) {
				
				if(todt.after(frmdt)) {
					//vesselMasterResultBean.setErrors("Exist"); 
				} else {
					vesselMasterResultBean.setErrors("Not Exist");
				}
				
			}
			
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in checkCustomerExist", e);
			throw new CustomException(CommonMsgUtil.ERROR_CHECK_DUP);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return vesselMasterResultBean;
	}
	
	@Override
	public List<SelectivityBean> getTypeList(String vesselCode) throws CustomException {
		VesselMasterResultBean vesselMasterResultBean = new VesselMasterResultBean();
		boolean isDuplicate = false;
		List<SelectivityBean> list = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			list = jdbcTemplate.query(VesselMasterQueryUtil.GET_TYPE_LIST_EDIT, new BeanPropertyRowMapper<>(
					SelectivityBean.class),vesselCode);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in checkCustomerExist", e);
			throw new CustomException(CommonMsgUtil.ERROR_CHECK_DUP);
		}

		return list;
	}

	@Override
	public List<VesselMasterBean> getVesseldeplist() throws Exception {
		List<VesselMasterBean> list = new ArrayList<>();
		try{
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			list = jdbcTemplate.query(VesselMasterQueryUtil.Get_vessel_dep_list, new BeanPropertyRowMapper<>(
					VesselMasterBean.class));
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public VesselMasterResultBean getTypeHistory(String vesselCode) {
		// TODO Auto-generated method stub
		VesselMasterResultBean bean = new VesselMasterResultBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			bean.setlVesselMasterBean(jdbcTemplate.query(VesselMasterQueryUtil.get_Vessel_type_History, new BeanPropertyRowMapper<>(
					VesselMasterBean.class),vesselCode));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	
	
}
