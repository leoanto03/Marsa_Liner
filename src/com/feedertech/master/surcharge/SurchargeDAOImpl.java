package com.feedertech.master.surcharge;

import java.sql.Types;
import java.util.ArrayList;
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
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Repository
public class SurchargeDAOImpl implements SurchargeDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SurchargeDAOImpl.class);


@Autowired
AuditLogDAO auditLogDao;

@Autowired
UserLogDAO userlogDao;
	@Autowired
	DataSource dataSource;

	@SuppressWarnings("deprecation")
	@Override
	public List<SurchargeBean> getSurchargeMasterList(int limit, int offset) throws CustomException {
		List<SurchargeBean> lSurchargeBean = new ArrayList<SurchargeBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lSurchargeBean = jdbcTemplate.query(SurchargeQueryUtil.sSurchargeList, new BeanPropertyRowMapper<SurchargeBean>(SurchargeBean.class));
			
			try {
				SurchargeBean beanLog = new SurchargeBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselMasterList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lSurchargeBean;
	}

	@Override
	public List getAccountHead() {

		List<SelectivityBean> accountList = new ArrayList<SelectivityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SurchargeQueryUtil.sAccountHeadDropDown);
			for (Map<String, Object> row : rows) {
				SelectivityBean bean = new SelectivityBean();
				bean.setId(row.get("accountHeadCode").toString());
				bean.setText(row.get("accountHeadName").toString());

				accountList.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSector", e);
		}
		return accountList;

	}

	@Override
	public boolean addSuchargeMaster(SurchargeBean objSurchargeBean) throws CustomException {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		// SurchargeBean objBean = new SurchargeBean();

		String sSurchargeCode = "", sSurCode = "";
		String surchargeName = objSurchargeBean.getSurchargeName();

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		NamedParameterJdbcTemplate namedjdbcTemplateHeader = new NamedParameterJdbcTemplate(dataSource);

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			sSurchargeCode = jdbcTemplate.queryForObject(SurchargeQueryUtil.sGenerateSurchargeNo, String.class);

			Map<String, Object> hashMap = new HashMap<String, Object>();

			hashMap.put("surchargeCode", sSurchargeCode);
			hashMap.put("accountHeadCode", objSurchargeBean.getAccountHeadCode());
			hashMap.put("surchargeName", objSurchargeBean.getSurchargeName().trim().toUpperCase());
			hashMap.put("shortName", objSurchargeBean.getShortName().trim().toUpperCase());
			hashMap.put("description", objSurchargeBean.getDescription());
			hashMap.put("rowId", objSurchargeBean.getRowId());
			hashMap.put("locChargeIdfn", objSurchargeBean.getLocChargeIdfn());
			hashMap.put("surDeclrn", objSurchargeBean.getSurDeclrn());
			hashMap.put("createdBy", userDetails.getUserId());
			hashMap.put("isActive", objSurchargeBean.getIsActive().equals("T")?"Y":"N");
			hashMap.put("isDefault", objSurchargeBean.getIsDefault().equals("T")?"Y":"N");
			int i = jdbcTemplate.queryForInt(SurchargeQueryUtil.sCheckSurchargeNameAdd, new Object[] { surchargeName });
			objSurchargeBean.setSurchargeCode(sSurchargeCode);
			if (i == 0) {

				namedjdbcTemplateHeader.update(SurchargeQueryUtil.sAddSurchargeMaster, hashMap);
				isSuccess = true;

				UserLog userLog = userlogDao.userLogForInsert(objSurchargeBean, sSurchargeCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objSurchargeBean, userLog, null);		
			}
			
			///////sending alert to map for cordelia////
			final Email email = new Email();
			String[] to = {"support@paragondynamics.in"};
			email.setFromEmailAddress("appsupport@marsaocean.com");
			email.setToEmailAddress(to);
			StringBuffer sbq = new StringBuffer();
			sbq.append("<html><body >");
			sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "The following Surcharges are created today in MARSALINER System </b></FONT></td></tr></TABLE><br> ");

			sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
					+ "<TR style='background-color: red;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Surcharge ID</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Surcharge Name</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Account Head Code</b></font></TD>"
					+ "</tr>");
					sbq.append("<tr>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + sSurchargeCode + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objSurchargeBean.getSurchargeName().trim().toUpperCase() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objSurchargeBean.getAccountHeadCode() + "</font></TD>");
					sbq.append("</tr>");
			sbq.append("</table></body></html>");
			email.setBodyHtml(sbq.toString());
			email.setSubject("New Surcharge created in MARSALINER system. Please map in Cordelia");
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
					e.printStackTrace();
				}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in AddSurchargeMaster", e);
			throw new CustomException(SurChargeMsgUtil.ERROR_ADD);
		}
		return isSuccess;
	}

	@Override
	public SurchargeBean editSurchargeMaster(String surchargeCode) throws CustomException {
		SurchargeBean objSurchargeBean = new SurchargeBean();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { surchargeCode };
			Map row = jdbcTemplate.queryForMap(SurchargeQueryUtil.sEditSurchargeMaster, new Object[] { surchargeCode });
			//Map row = jdbcTemplate.queryForMap(SurchargeQueryUtil.sEditSurchargeMaster, params, types);
			objSurchargeBean.setSurchargeCode((String) row.get("sur_code"));
			objSurchargeBean.setAccountHeadCode((String) row.get("sur_no"));
			objSurchargeBean.setSurchargeName((String) row.get("sur_name"));
			objSurchargeBean.setShortName((String) row.get("sur_short_name"));
			objSurchargeBean.setDescription((String) row.get("sur_desc"));
			objSurchargeBean.setRowId(((long) row.get("trid")));
			objSurchargeBean.setSurDeclrn((String) row.get("SUR_DEC"));
			objSurchargeBean.setLocChargeIdfn((String) row.get("LOC_CHR_ID"));
			objSurchargeBean.setIsActive(String.valueOf(row.get("ACTIVE")).equals("Y")?"T":"F");
			objSurchargeBean.setIsDefault(String.valueOf(row.get("DEFAULT_VALUE")).equals("Y")?"T":"F");
			objSurchargeBean.setModifiedBy((String) row.get("modifiedBy"));
			objSurchargeBean.setModifiedDate((String) row.get("modifiedDate"));
			objSurchargeBean.setCreatedBy((String) row.get("createdBy"));
			objSurchargeBean.setCreatedDate((String) row.get("createdDate"));

			objSurchargeBean.setisEdit(true);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in editSurchargeMaster", e);
			throw new CustomException(SurChargeMsgUtil.ERROR_LIST);
		}
		return objSurchargeBean;
	}

	@Override
	public boolean updateSurchargeMaster(SurchargeBean objSurchargeBean) throws CustomException {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		// SurchargeBean objBean = new SurchargeBean();

		String surchargeName = objSurchargeBean.getSurchargeName();
		String sSurCode = objSurchargeBean.getSurchargeCode();
		SurchargeBean objsur = editSurchargeMaster(sSurCode);
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		NamedParameterJdbcTemplate namedjdbcTemplateHeader = new NamedParameterJdbcTemplate(dataSource);

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			Map<String, Object> hashMap = new HashMap<String, Object>();

			hashMap.put("surchargeCode", objSurchargeBean.getSurchargeCode());
			hashMap.put("accountHeadCode", objSurchargeBean.getAccountHeadCode());
			hashMap.put("surchargeName", objSurchargeBean.getSurchargeName().trim().toUpperCase());
			hashMap.put("shortName", objSurchargeBean.getShortName().trim().toUpperCase());
			hashMap.put("description", objSurchargeBean.getDescription());
			hashMap.put("rowId", objSurchargeBean.getRowId());
			hashMap.put("locChargeIdfn", objSurchargeBean.getLocChargeIdfn());
			hashMap.put("surDeclrn", objSurchargeBean.getSurDeclrn());
			hashMap.put("modifiedBy", userDetails.getUserId());
			hashMap.put("isActive", objSurchargeBean.getIsActive().equals("T")?"Y":"N");
			hashMap.put("isDefault", objSurchargeBean.getIsDefault().equals("T")?"Y":"N");

			int i = jdbcTemplate.queryForInt(SurchargeQueryUtil.sCheckSurchargeNameUpdate, new Object[] { sSurCode, surchargeName });

			if (i == 0) {
				namedjdbcTemplateHeader.update(SurchargeQueryUtil.sUpdateSurchargeMaster, hashMap);
				isSuccess = true;
				
				UserLog userLog = userlogDao.userLogForUpdate(objsur, objSurchargeBean, sSurCode, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objsur, objSurchargeBean, userLog, null);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in UpdateSurchargeMaster", e);
			throw new CustomException(SurChargeMsgUtil.ERROR_UPDATE);
		}
		return isSuccess;
	}

	private SurchargeBean getoldData(String sSurCode) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SurchargeBean obj = jdbcTemplate.queryForObject(SurchargeQueryUtil.sEditSurchargeMaster, new Object[] { sSurCode },
					new BeanPropertyRowMapper<SurchargeBean>(SurchargeBean.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}

	@Override
	public boolean deleteSurchargeMaster(String surchargeCode) throws CustomException {
		boolean isDeleted = false;
		int val = 1;
        SurchargeBean obj = editSurchargeMaster(surchargeCode);
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			val = jdbcTemplate.update(SurchargeQueryUtil.sDeleteSurchargeMaster, surchargeCode);
			isDeleted = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(obj, surchargeCode, userDetails.getUserId());
			auditLogDao.auditLogForDelete(obj, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in deleteSurchargeMaster ", e);
			throw new CustomException(SurChargeMsgUtil.ERROR_DELETE);
		}

		return isDeleted;
	}
}
