package com.feedertech.master.serviceProfile;

import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class ServiceProfileDAOImpl implements ServiceProfileDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ServiceProfileDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	@Override
	public List<ServiceProfileBean> getServiceMasterList(int limit, int offset) {
		List<ServiceProfileBean> lServiceMasterBean = new ArrayList<>();

		try {

			lServiceMasterBean = jdbcTemplate.query(ServiceProfileQueryUtil.sViewServiceMasterDetails, new BeanPropertyRowMapper<>(
					ServiceProfileBean.class));

			try {
				ServiceProfileBean beanLog = new ServiceProfileBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselSectorList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lServiceMasterBean;
	}

	@Override
	public ServiceProfileResultBean getCompanyLocation() {

		ServiceProfileResultBean objResultBean = new ServiceProfileResultBean();
		List<ServiceProfileBean> objCompanyLst = new ArrayList<>();
		List<ServiceProfileTableDetail> objPortTransmit = new ArrayList<>();
		try {
			objCompanyLst = jdbcTemplate.query(ServiceProfileQueryUtil.sCompanyLocationDropDown, new BeanPropertyRowMapper<>(
					ServiceProfileBean.class));
			objResultBean.setObjCompanyInfo(objCompanyLst);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSector", e);
		}

		try {
			objPortTransmit = jdbcTemplate.query(ServiceProfileQueryUtil.sPortDropDown, new BeanPropertyRowMapper<>(
					ServiceProfileTableDetail.class));
			objResultBean.setObjPortTransmitInfo(objPortTransmit);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSector", e);
		}

		return objResultBean;
	}

	@Override
	public ServiceProfileResultBean getportforEdit(String sectorCode) {

		ServiceProfileResultBean objResultBean = new ServiceProfileResultBean();
		List<ServiceProfileTableDetail> objPortTransmit = new ArrayList<>();
				try {
			objPortTransmit = jdbcTemplate.query(ServiceProfileQueryUtil.sPortDropDownforEdit, new Object[] { sectorCode }, new BeanPropertyRowMapper<>(
					ServiceProfileTableDetail.class));
			objResultBean.setObjPortTransmitInfo(objPortTransmit);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSector", e);
		}

		return objResultBean;
	}

	@SuppressWarnings("deprecation")
	@Override
	public ServiceProfileBean addServiceMaster(ServiceProfileResultBean objServiceMasterResultBean,String userId) throws Exception {
		ServiceProfileBean res = new ServiceProfileBean();
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		List<ServiceProfileTableDetail> objDetailData = objServiceMasterResultBean.getObjPortTransmitInfo();
		ServiceProfileBean objHeaderData = objServiceMasterResultBean.getCompanyInfoHeader();
		String sectorCode = objHeaderData.getSectorCode().trim().toUpperCase();
		String commenceDate = objHeaderData.getCommenceDate();
		String completionDate = objHeaderData.getCompletionDate();
		
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		java.sql.Timestamp timeStampDate2 = null;
		java.sql.Timestamp timeStampDate3=null;
		if (commenceDate != "") {
			Date date = formatter.parse(commenceDate);
			timeStampDate2 = new Timestamp(date.getTime());

		}
		if (completionDate != "") {
			Date date2 = formatter.parse(completionDate);
			timeStampDate3 = new Timestamp(date2.getTime());

		}
		try {
//			List<String> jvOwn = objHeaderData.getOwnJv();
			String message = "";
					for(int i = 0; i < objDetailData.size(); i++){
						for(int l = i+1; l < objDetailData.size(); l++){
							if(objDetailData.get(i).getPortCode().equals(objDetailData.get(l).getPortCode()) &&
									objDetailData.get(i).getTranshipmentHub().equals(objDetailData.get(l).getTranshipmentHub()) &&
									objDetailData.get(i).getLegDescription().equals(objDetailData.get(l).getLegDescription()))
								message += (i+1) + " and " +(l+1)+" Line's has repeation of port,hub and description combination.<br>";
						}
					}
					res.setSuccess(isSuccess);
					res.setMessage(message);

			if(message.equals("")){
			Map<String, Object> hashMap = new HashMap<>();

			hashMap.put("sectorCode", objHeaderData.getSectorCode().trim().toUpperCase());
			hashMap.put("sectorName", objHeaderData.getSectorName().trim().toUpperCase());
			hashMap.put("sectorSlnoNumber", generateSerialNumber());
//			hashMap.put("operationSince", objHeaderData.getOperationSince());
			hashMap.put("frequency", objHeaderData.getFrequency());
//			hashMap.put("eqmtCntrlEnable", objHeaderData.getEqmtCntrlEnable());
			hashMap.put("createdBy", userId);
			hashMap.put("isActive", objHeaderData.getIsActive());
			hashMap.put("timeStampcommenceDate", timeStampDate2);
			hashMap.put("timeStampcompletionDate", timeStampDate3);
//			hashMap.put("companyCode", objHeaderData.getCompanyCode());
//			hashMap.put("malaysiaSector", objHeaderData.getMalaysia_sector());
			hashMap.put("ownJv", objHeaderData.getOwnJv());

			int i = jdbcTemplate.queryForInt(ServiceProfileQueryUtil.sCheckServiceCodeAdd, new Object[] { objHeaderData.getSectorName() });

			if (i == 0) {

				namedParameterJdbcTemplate.update(ServiceProfileQueryUtil.sAddServiceMaster, hashMap);
				UserLog userLog = userlogDao.userLogForInsert(objHeaderData, objHeaderData.getSectorCode().trim().toUpperCase(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objHeaderData, userLog, null);
				isSuccess = true;
			}else{
				message ="Service Master already exists";
			}
			if(isSuccess){
				for (i = 0; i < objDetailData.size(); i++) {
					if(CommonExcelUtils.isEmpty(objDetailData.get(i).getPortCode()))
						continue;
					int sno = i + 1;
					String toPort = null;
					if (sno < objDetailData.size()) {
						toPort = (objDetailData.get(i + 1)).getPortCode();
					}

					Map<String, Object> hashMapDetail = new HashMap<>();

					hashMapDetail.put("sectorCode", sectorCode);
					hashMapDetail.put("portCode", objDetailData.get(i).getPortCode());
					hashMapDetail.put("portIsoCode", objDetailData.get(i).getPortIsoCode());
					hashMapDetail.put("transhipmentHub", objDetailData.get(i).getTranshipmentHub());
					hashMapDetail.put("legDescription", objDetailData.get(i).getLegDescription());
					hashMapDetail.put("sno", sno);
					hashMapDetail.put("toPort", toPort);
					hashMapDetail.put("berthHour", objDetailData.get(i).getBerthHour());
					hashMapDetail.put("berthMin", objDetailData.get(i).getBerthMin());
					hashMapDetail.put("stayHour", objDetailData.get(i).getStayHour());
					hashMapDetail.put("stayMin", objDetailData.get(i).getStayMin());
					hashMapDetail.put("steamingHour", objDetailData.get(i).getSteamingHour());
					hashMapDetail.put("steamingMin", objDetailData.get(i).getSteamingMin());
					hashMapDetail.put("distance", objDetailData.get(i).getDistance());
					hashMapDetail.put("speed", objDetailData.get(i).getSpeed());
					hashMapDetail.put("out", objDetailData.get(i).getOutValue());
					hashMapDetail.put("zone", objDetailData.get(i).getZoneValue());
					hashMapDetail.put("windowday", objDetailData.get(i).getWindowDay());
					hashMapDetail.put("windowtoday", objDetailData.get(i).getWindowToDay());
					hashMapDetail.put("windowfromdate", objDetailData.get(i).getFromDate() );
					hashMapDetail.put("windowtodate", objDetailData.get(i).getToDate());
					
					int j = jdbcTemplate
							.queryForInt(ServiceProfileQueryUtil.sCheckServiceMasterDetail, new Object[] { sectorCode,
									objDetailData.get(i).getPortCode(), objDetailData.get(i).getTranshipmentHub(),
									objDetailData.get(i).getLegDescription() });
					if (j == 0) {

						namedParameterJdbcTemplate.update(ServiceProfileQueryUtil.sAddServiceMasterDeatil, hashMapDetail);
						UserLog userLog = userlogDao.userLogForInsert(objDetailData.get(i), sectorCode, userDetails.getUserId());
						auditLogDao.auditLogForInsert(objDetailData.get(i), userLog, null);
						isSuccess = true;
					}
			} 
			}
			res.setSuccess(isSuccess);
			res.setMessage(message);

		}
		}catch (DataAccessException e) {
			//LOGGER.error("Error in addServiceMaster", e);
			throw new CustomException(ServiceProfileMsgUtil.ERROR_LIST);
		}

		try {
			
		
		}catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in addServiceMasterDetail", e);
			throw new CustomException(ServiceProfileMsgUtil.ERROR_LIST);
		}

		return res;
	}

	@Override
	public ServiceProfileBean addServiceDetail(ServiceProfileResultBean objServiceMasterResultBean ) throws Exception {
		ServiceProfileBean res = new ServiceProfileBean();
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		List<ServiceProfileDetail> objDetailData = objServiceMasterResultBean.getObjDetailInfo();
		ServiceProfileBean objHeaderData = objServiceMasterResultBean.getCompanyInfoHeader();
		String sectorCode = objHeaderData.getSectorCode().trim().toUpperCase();
		
		try {
			String message = "";
					for(int i = 0; i < objDetailData.size(); i++){
						for(int l = i+1; l < objDetailData.size(); l++){
							if(objDetailData.get(i).getVessel().equals(objDetailData.get(l).getVessel())  )
								message += (i+1) + " and " +(l+1)+" Line's has repetition of vessel.<br>";
						}
					}
					res.setSuccess(isSuccess);
					res.setMessage(message);

			if(message.equals("")){
			Map<String, Object> hashMap = new HashMap<>();

			int i = jdbcTemplate.queryForInt(ServiceProfileQueryUtil.sCheckServiceDetailAdd, new Object[] { objHeaderData.getSectorCode() });

			if (i == 1) {
				isSuccess = true;
			}else{
				message ="Service Profile not exists";
			}
			if(isSuccess){
				//delete//
				jdbcTemplate.update(ServiceProfileQueryUtil.sDeleteServiceProfDetail , sectorCode);
				for (i = 0; i < objDetailData.size(); i++) {
					int sno = i + 1;

					Map<String, Object> hashMapDetail = new HashMap<>();

					hashMapDetail.put("sectorCode", sectorCode);
					hashMapDetail.put("frequency", objDetailData.get(i).getFrequency());
					hashMapDetail.put("ownjv", objDetailData.get(i).getOwnJv() );
					hashMapDetail.put("vessel", objDetailData.get(i).getVessel() );
					hashMapDetail.put("nomcapacity", objDetailData.get(i).getNominalCapacity() );
					hashMapDetail.put("effectcapacity", objDetailData.get(i).getEffectiveCapacity() );
					
						namedParameterJdbcTemplate.update(ServiceProfileQueryUtil.sAddServiceMasterDetail, hashMapDetail);
						UserLog userLog = userlogDao.userLogForInsert(objDetailData.get(i), sectorCode, userDetails.getUserId());
						auditLogDao.auditLogForInsert(objDetailData.get(i), userLog, null);
						isSuccess = true;
			} 
			}
			res.setSuccess(isSuccess);
			res.setMessage(message);

		}
		}catch (Exception e) {
			//LOGGER.error("Error in addServiceMaster", e);
			e.printStackTrace();
			throw new CustomException(ServiceProfileMsgUtil.ERROR_LIST);
		}

		try {
			
		
		}catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in addServiceMasterDetail", e);
			throw new CustomException(ServiceProfileMsgUtil.ERROR_LIST);
		}

		return res;
	}
	
	public int generateSerialNumber() throws CustomException {
		int serialNumber;

		try {

			Map slNumber = jdbcTemplate.queryForMap(ServiceProfileQueryUtil.sGetSerialNo);

			serialNumber = Integer.parseInt(slNumber.get("sectorSlnoNumber").toString());

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Service Master", e);
			throw new CustomException(ServiceProfileMsgUtil.ERROR_LIST);
		}

		return serialNumber;
	}

	@Override
	public ServiceProfileResultBean editServiceMaster(String sectorCode) throws Exception {
		ServiceProfileResultBean objServiceMasterResultBean = new ServiceProfileResultBean();
		List<ServiceProfileTableDetail> objDetailData = new ArrayList<>();
		List<ServiceProfileDetail> objDetail = new ArrayList<>();
		ServiceProfileBean objHeaderData = new ServiceProfileBean();
		try {

			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { sectorCode };
			Map row = jdbcTemplate.queryForMap(ServiceProfileQueryUtil.sEditServiceMaster, params, types);

			objHeaderData.setSectorCode((String) row.get("sectorCode"));
			objHeaderData.setSectorName((String) row.get("sectorName"));
			objHeaderData.setSectorSlnoNumber((long) row.get("sectorSlnoNumber"));
//			objHeaderData.setOperationSince((String) row.get("operationSince"));
//			objHeaderData.setEqmtCntrlEnable((String) row.get("eqmtCntrlEnable"));
			objHeaderData.setIsActive((String) row.get("isActive"));
			objHeaderData.setCommenceDate((String) row.get("commenceDate"));
			objHeaderData.setCompletionDate((String) row.get("completionDate"));
//			objHeaderData.setCompanyCode((String) row.get("companyCode"));
			objHeaderData.setFrequency((String) row.get("frequency"));
			objHeaderData.setModifiedBy((String) row.get("modifiedBy"));
			objHeaderData.setCreatedDate((String) row.get("createdDate"));
			objHeaderData.setModifiedDate((String) row.get("modifiedDate"));
			objHeaderData.setCreatedBy((String) row.get("createdBy"));
//			objHeaderData.setMalaysia_sector((String) row.get("malaysia_sector"));
			objHeaderData.setOwnJv((String) row.get("ownJv"));
//					if (StringUtils.isNotBlank(ownJv)) {
//						String arrass[] = ownJv.split(",");
//						List alresult = new ArrayList();
//						for (int i = 0; i < arrass.length; i++) {
//							alresult.add(arrass[i]);
//						}
//						objHeaderData.setOwnJv(alresult);
//					}
			// detail
			 objDetailData = jdbcTemplate.query(ServiceProfileQueryUtil.sEditServiceMasterDetail, params,new BeanPropertyRowMapper<>(ServiceProfileTableDetail.class));
			 objDetail = jdbcTemplate.query(ServiceProfileQueryUtil.sEditServiceDetail, params,new BeanPropertyRowMapper<>(ServiceProfileDetail.class));
			objHeaderData.setisEdit(true);
			objServiceMasterResultBean.setObjPortTransmitInfo(objDetailData);
			objServiceMasterResultBean.setObjDetailInfo(objDetail);
			objServiceMasterResultBean.setCompanyInfoHeader(objHeaderData);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in EDIT Port", e);
			throw new CustomException("Error in EDIT Port");
		}

		return objServiceMasterResultBean;
	}
	@SuppressWarnings({ "rawtypes", "deprecation", "unchecked" })
	@Override
	public ServiceProfileBean updateServiceMaster(ServiceProfileResultBean objServiceMasterResultBean,String userId) throws CustomException, Exception {
		ServiceProfileBean result = new ServiceProfileBean();
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		String message = "";
		List<ServiceProfileTableDetail> objDetailData = objServiceMasterResultBean.getObjPortTransmitInfo();
		ServiceProfileBean objHeaderData = objServiceMasterResultBean.getCompanyInfoHeader();
		
		String sectorCode = objHeaderData.getSectorCode().trim().toUpperCase();
		ServiceProfileResultBean oldService = editServiceMaster(sectorCode);
		ServiceProfileBean oldHeader = oldService.getCompanyInfoHeader();
		List<ServiceProfileTableDetail> oldDetail = oldService.getObjPortTransmitInfo();
		String commenceDate = objHeaderData.getCommenceDate();
		String completionDate = objHeaderData.getCompletionDate();
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		java.sql.Timestamp timeStampDate2 = null;
		java.sql.Timestamp timeStampDate3=null;
		if (commenceDate != "") {
			Date date = formatter.parse(commenceDate);
			timeStampDate2 = new Timestamp(date.getTime());

		}
		if (completionDate != "") {
			Date date2 = formatter.parse(completionDate);
			timeStampDate3 = new Timestamp(date2.getTime());

		}

		try {
			
			Map<String, Object> hashMap = new HashMap<>();

			hashMap.put("sectorCode", objHeaderData.getSectorCode().trim().toUpperCase());
			hashMap.put("sectorName", objHeaderData.getSectorName().trim().toUpperCase());
			hashMap.put("sectorSlnoNumber", generateSerialNumber());
			hashMap.put("frequency", objHeaderData.getFrequency());
//			hashMap.put("operationSince", objHeaderData.getOperationSince());
//			hashMap.put("eqmtCntrlEnable", objHeaderData.getEqmtCntrlEnable());
			hashMap.put("modifiedBy", userId);
			hashMap.put("isActive", objHeaderData.getIsActive());
			hashMap.put("timeStampcommenceDate", timeStampDate2);
			hashMap.put("timeStampcompletionDate", timeStampDate3);
//			hashMap.put("companyCode", objHeaderData.getCompanyCode());
//			hashMap.put("malaysiaSector", objHeaderData.getMalaysia_sector());
			hashMap.put("ownJv", objHeaderData.getOwnJv() );
			
			int i = jdbcTemplate.queryForInt(ServiceProfileQueryUtil.sCheckServiceCodeUpdate,
					new Object[] { sectorCode, objHeaderData.getSectorName() });

			if (i == 0) {

				namedParameterJdbcTemplate.update(ServiceProfileQueryUtil.sUpdateServiceMaster, hashMap);
				UserLog userLog = userlogDao.userLogForUpdate(oldHeader, objHeaderData, sectorCode, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldHeader, objHeaderData, userLog, null);
				isSuccess = true;
				
			}else{
				message ="Service Master already exists";
				isSuccess = false;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addServiceMaster", e);
			throw new CustomException(ServiceProfileMsgUtil.ERROR_LIST);
		}
		int j = jdbcTemplate.queryForInt(ServiceProfileQueryUtil.sCheckServiceDetail, new Object[] { sectorCode });
		try {

			 if (isSuccess) { 
			jdbcTemplate.update(ServiceProfileQueryUtil.sDeleteServiceMasterDetail, sectorCode);
			
			for (int i = 0; i < objDetailData.size(); i++) {
				String portCode = (objDetailData.get(i)).getPortCode();
				if(CommonExcelUtils.isEmpty(portCode))
				continue;
				String transhipmentHub = (objDetailData.get(i)).getTranshipmentHub();
				String legDescription = (objDetailData.get(i)).getLegDescription();
				long slNo = (objDetailData.get(i)).getSlNo();
				int sno = i + 1;
				String toPort = null;
				if (sno < objDetailData.size()) {
					toPort = (objDetailData.get(i + 1)).getPortCode();
				}
			
					
				Map parameters = new HashMap();
				parameters.put("sectorCode", sectorCode);
				parameters.put("portCode", portCode);
				parameters.put("portIsoCode", objDetailData.get(i).getPortIsoCode());
				parameters.put("transhipmentHub", transhipmentHub);
				parameters.put("legDescription", legDescription);
				parameters.put("sno", sno);
				parameters.put("toPort", toPort);
				parameters.put("berthHour", objDetailData.get(i).getBerthHour());
				parameters.put("berthMin", objDetailData.get(i).getBerthMin());
				parameters.put("stayHour", objDetailData.get(i).getStayHour());
				parameters.put("stayMin", objDetailData.get(i).getStayMin());
				parameters.put("steamingHour", objDetailData.get(i).getSteamingHour());
				parameters.put("steamingMin", objDetailData.get(i).getSteamingMin());
				parameters.put("distance", objDetailData.get(i).getDistance());
				parameters.put("speed", objDetailData.get(i).getSpeed());
				parameters.put("out", objDetailData.get(i).getOutValue());
				parameters.put("zone", objDetailData.get(i).getZoneValue());
				parameters.put("windowday", objDetailData.get(i).getWindowDay());
				parameters.put("windowtoday", objDetailData.get(i).getWindowToDay());
				parameters.put("windowfromdate", objDetailData.get(i).getFromDate() );
				parameters.put("windowtodate", objDetailData.get(i).getToDate());

				int k = jdbcTemplate.queryForInt(ServiceProfileQueryUtil.sCheckServiceMasterDetail, new Object[] { sectorCode, portCode,
						transhipmentHub, legDescription });
				if (k == 0) {

					namedParameterJdbcTemplate.update(ServiceProfileQueryUtil.sAddServiceMasterDeatil, parameters);
					UserLog userLog = userlogDao.userLogForInsert(objDetailData.get(i), sectorCode, userDetails.getUserId());
					auditLogDao.auditLogForInsert(objDetailData.get(i), userLog, null);
					isSuccess = true;
				}
				

			}
			
			for(int i = 0; i < objDetailData.size(); i++){
				for(int l = i+1; l < objDetailData.size(); l++){
					if(objDetailData.get(i).getPortCode().equals(objDetailData.get(l).getPortCode()) &&
							objDetailData.get(i).getTranshipmentHub().equals(objDetailData.get(l).getTranshipmentHub()) &&
							objDetailData.get(i).getLegDescription().equals(objDetailData.get(l).getLegDescription()))
						message += (i+1) + " and " +(l+1)+" Line's has repeation of port,hub and description combination.<br>";
				}
			}
			
			 } 
			 result.setSuccess(isSuccess);
				result.setMessage(message);
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in addServiceMasterDetail", e);
			throw new CustomException(ServiceProfileMsgUtil.ERROR_UPDATE_SERVICE);
		}

		return result;
	}

	@Override
	public boolean deleteServiceMaster(String sectorCode) throws CustomException, Exception {
		boolean isDeleted = false;
		ServiceProfileResultBean oldService = editServiceMaster(sectorCode);
		ServiceProfileBean oldHeader = oldService.getCompanyInfoHeader();
		List<ServiceProfileTableDetail> oldDetail = oldService.getObjPortTransmitInfo();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
//			int id = jdbcTemplate.queryForObject(ServiceProfileQueryUtil.CHECK_FOREIGN_KEY,new Object[]{sectorCode,sectorCode}, Integer.class);
//			if(id==0){
			
			jdbcTemplate.update(ServiceProfileQueryUtil.sDeleteServiceProfDetail, sectorCode);
			int rowServiceDetail = jdbcTemplate.update(ServiceProfileQueryUtil.sDeleteServiceMasterDetail, sectorCode);
			int rowServiceHeader = jdbcTemplate.update(ServiceProfileQueryUtil.sDeleteServiceMaster, sectorCode);
			UserLog userLog = userlogDao.userLogForDelete(oldHeader, sectorCode, userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldHeader, userLog, null);
			for (int i = 0; i < oldDetail.size(); i++) {
				UserLog userLog1 = userlogDao.userLogForDelete(oldDetail.get(i), sectorCode, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldHeader, userLog1, null);
			}
			
			isDeleted = true;
			
//			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete ServiceMaster", e);
			throw new CustomException(ServiceProfileMsgUtil.ERROR_DELETE_SERVICE);
		}

		return isDeleted;
	}

	@Override
	public List getService() throws Exception {
		List lServiceMasterBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ServiceProfileQueryUtil.sServiceDropDown);

			for (Map row : rows) {
				ServiceProfileBean bean = new ServiceProfileBean();
				bean.setSectorCode((String) row.get("sectorCode"));
				bean.setSectorName((String) row.get("sectorName"));
				lServiceMasterBean.add(bean);
			}
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lServiceMasterBean;
	}

	@Override
	public List<ServiceProfileDetail> getServicePortReportList() {
		List<ServiceProfileDetail> reportList = new ArrayList<ServiceProfileDetail>();
		try {

			reportList = jdbcTemplate.query(ServiceProfileQueryUtil.getServicePortReportList, new BeanPropertyRowMapper<>(
					ServiceProfileDetail.class));
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return reportList;
	}
	 
}