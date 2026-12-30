package com.feedertech.finance.transaction.jvaccounts.jvType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class JvTypeDaoImpl implements JvTypeDao {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<JvTypeBean> getJVTypeList() {
		List<JvTypeBean> lJVTypeList = new ArrayList<JvTypeBean>();
		try {
			lJVTypeList = jdbcTemplate.query(JvTypeQueryUtil.GET_JV_TYPE_LIST, new BeanPropertyRowMapper<JvTypeBean>(JvTypeBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lJVTypeList;
	}

	@Override
	public List<JvTypeBean> getJVPartnerList() {
		List<JvTypeBean> lJVNameList = new ArrayList<JvTypeBean>();
		try {
			lJVNameList = jdbcTemplate.query(JvTypeQueryUtil.GET_JV_PARTNER_LIST, new BeanPropertyRowMapper<JvTypeBean>(JvTypeBean.class));
		} catch (DataAccessException e) {
		}
		return lJVNameList;
	}

	@Override
	public boolean saveJvType(JvTypeBean objJvTypeBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String sJvTypeNo = "";
		boolean isSuccess = false;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTypeQueryUtil.GET_JV_TYPE_NO);
			for (Map row : rows) {
				sJvTypeNo = (String) row.get("JV_TYPE_CODE");
			}
			int iTemp = jdbcTemplate.update(JvTypeQueryUtil.SAVE_JV_TYPE_HDR,
					new Object[] { sJvTypeNo, objJvTypeBean.getJvType(), objJvTypeBean.getJvTypeName() });
			
			if(iTemp>0){
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForInsert(objJvTypeBean, sJvTypeNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objJvTypeBean, userLog, null);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}


	


	@Override
	public JvTypeBean getJvTypeEditList(String jvTypeCode) {
		JvTypeBean objJvTypeBean = new JvTypeBean();

		try {

			objJvTypeBean = jdbcTemplate.queryForObject(JvTypeQueryUtil.GET_JV_TYPE_EDIT_LIST, new Object[]{jvTypeCode},new BeanPropertyRowMapper<JvTypeBean>(JvTypeBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objJvTypeBean;
	}

	@Override
	public boolean updateJvType(JvTypeBean objJvTypeBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			JvTypeBean oldJvTypeBean = getJvTypeEditList(objJvTypeBean.getJvTypeCode());
			int iTemp = jdbcTemplate.update(JvTypeQueryUtil.UPDATE_JV_TYPE_HDR,
					new Object[] { objJvTypeBean.getJvType(), objJvTypeBean.getJvTypeName(),objJvTypeBean.getJvTypeCode() });
			
			if(iTemp>0){
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldJvTypeBean, objJvTypeBean, objJvTypeBean.getJvTypeCode(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldJvTypeBean, objJvTypeBean, userLog, null);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public boolean deleteJvType(String jvTypeCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			JvTypeBean oldJvTypeBean = getJvTypeEditList(jvTypeCode);
			int iTemp = jdbcTemplate.update(JvTypeQueryUtil.DELETE_JV_TYPE_HDR,
					new Object[] { jvTypeCode });
			
			if(iTemp>0){
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForDelete(oldJvTypeBean, jvTypeCode, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldJvTypeBean, userLog, null);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public List<JvTypeBean> getJVTypeNameList() {
		List<JvTypeBean> lJVTypeNameList = new ArrayList<JvTypeBean>();

		try {

			lJVTypeNameList = jdbcTemplate.query(JvTypeQueryUtil.GET_JV_TYPE_NAME_LIST, new BeanPropertyRowMapper<JvTypeBean>(JvTypeBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lJVTypeNameList;
	}

	@Override
	public boolean savejvTypeDefn(JvTypeBean objJvTypeBean) {

		String sJvTypeNo = "";
		boolean isSuccess = false;
		try {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTypeQueryUtil.GET_JV_TYPE_DEFN_NO);
				for (Map row : rows) {
					sJvTypeNo = (String) row.get("JV_TYPE_DEFN_CODE");
				}
				System.out.println("sJvTypeNo::::::::::::;"+sJvTypeNo);
				/**
				 * INSERT INTO JV_TYPE_DEFINITION (JV_TYPE_DEFN_CODE,JV_TYPE_CODE,VALID_FROM,VALID_TO) VALUES(?,?,TO_DATE(?,'dd-mm-yy'),TO_DATE(?,'dd-mm-yy'))
				 */
			int iTemp = jdbcTemplate.update(JvTypeQueryUtil.SAVE_JV_TYPE_DEFN_HDR,
					new Object[] { sJvTypeNo, objJvTypeBean.getJvTypeCode(), objJvTypeBean.getValidFromDate(), objJvTypeBean.getValidToDate()});
			
			if (iTemp > 0) {
				List<JvTypeDetailBean> jvShareList = objJvTypeBean.getJvSharePercent();
				ArrayList lJvService = objJvTypeBean.getJvService();
				isSuccess = saveJVTypeDefnShareService(sJvTypeNo,objJvTypeBean, jvShareList,lJvService);
				
				isSuccess = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	

	
	private boolean saveJVTypeDefnShareService(String sJvTypeNo, JvTypeBean objJvTypeBean, List<JvTypeDetailBean> jvSharePercent, ArrayList lJvService) {
		boolean isSuccess = false;
		try{
			for (int i = 0; i < lJvService.size(); i++) {
				String serviceCode = lJvService.get(i).toString();
				for (JvTypeDetailBean objJvTypeDetailBean : jvSharePercent) {
					System.out.println("serviceCode::::::::::::;"+serviceCode);
					jdbcTemplate.update(JvTypeQueryUtil.SAVE_JV_TYPE_SHARE_SERVICE, new Object[] { sJvTypeNo, objJvTypeDetailBean.getJvCode(),
							objJvTypeDetailBean.getJvName(), serviceCode,objJvTypeDetailBean.getJvShare() });
				}
			}
			isSuccess = true;
		}catch(Exception ae){
			ae.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public List<JvTypeBean> getJVTypenDefnList() {
		List<JvTypeBean> lJVTypeList = new ArrayList<JvTypeBean>();
		try {
			lJVTypeList = jdbcTemplate.query(JvTypeQueryUtil.GET_JV_TYPE_DEFN_LIST, new BeanPropertyRowMapper<JvTypeBean>(JvTypeBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lJVTypeList;
	}

	@Override
	public JvTypeBean getJvTypeDefnEditList(String jvTypeDefnCode) {
		JvTypeBean objJvTypeBean = new JvTypeBean();
		List<JvTypeDetailBean> lJVShareList = new ArrayList<JvTypeDetailBean>();
		ArrayList lJVService = new ArrayList();
		ArrayList lJVPartner = new ArrayList();
		String serviceCode = "",jvPartnerCode="";
		try {
			objJvTypeBean = jdbcTemplate.queryForObject(JvTypeQueryUtil.GET_JV_TYPE_DEFN_EDIT_LIST, new Object[]{jvTypeDefnCode},new BeanPropertyRowMapper<JvTypeBean>(JvTypeBean.class));
			lJVShareList = jdbcTemplate.query(JvTypeQueryUtil.GET_JV_TYPE_SHARE_EDIT_LIST, new Object[]{jvTypeDefnCode}, new BeanPropertyRowMapper<JvTypeDetailBean>(JvTypeDetailBean.class));
			objJvTypeBean.setJvSharePercent(lJVShareList);
			
			lJVPartner = (ArrayList) jdbcTemplate.query(JvTypeQueryUtil.GET_JV_TYPE_Partner_EDIT_LIST, new Object[]{jvTypeDefnCode}, new BeanPropertyRowMapper<JvTypeBean>(JvTypeBean.class));
			objJvTypeBean.setJvPartner(lJVPartner);
			
			List<Map<String, Object>> jvPartnerRows = jdbcTemplate.queryForList(JvTypeQueryUtil.GET_JV_TYPE_Partner_EDIT_LIST, new Object[]{jvTypeDefnCode});
			for(Map row : jvPartnerRows){
				//lJVPartner.add(row.get("name"));				
			}
			//objJvTypeBean.setJvPartner(lJVPartner);
			
			List<Map<String, Object>> serviceRows = jdbcTemplate.queryForList(JvTypeQueryUtil.GET_JV_TYPE_SERVICE_EDIT_LIST, new Object[]{jvTypeDefnCode});
			
			for(Map row : serviceRows){
				lJVService.add(row.get("serviceCode"));				
			}
			
			objJvTypeBean.setJvService(lJVService);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objJvTypeBean;
	}

	@Override
	public boolean updatejvTypeDefn(JvTypeBean objJvTypeBean) {

		boolean isSuccess = false;
		try {
			
			int iTemp = jdbcTemplate.update(JvTypeQueryUtil.UPDATE_JV_TYPE_DEFN_HDR,
					new Object[] { objJvTypeBean.getJvTypeCode(), objJvTypeBean.getValidFromDate(),objJvTypeBean.getValidToDate(), objJvTypeBean.getJvTypeDefnCode() });
			
			if (iTemp > 0) {
				List<JvTypeDetailBean> jvShareList = objJvTypeBean.getJvSharePercent();
				ArrayList lJvService = objJvTypeBean.getJvService();
				
				jdbcTemplate.update(JvTypeQueryUtil.DELETE_JV_TYPE_DEFN_SHARE_SERVICE_HDR,
						new Object[] {objJvTypeBean.getJvTypeDefnCode()});
				isSuccess = saveJVTypeDefnShareService(objJvTypeBean.getJvTypeDefnCode(),objJvTypeBean, jvShareList,lJvService);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public boolean deleteJvTypeDefn(String jvTypeDefnCode) {

		boolean isSuccess = false;
		try {
			
			 jdbcTemplate.update(JvTypeQueryUtil.DELETE_JV_TYPE_DEFN_SHARE_SERVICE_HDR,
					new Object[] { jvTypeDefnCode });
			 int iTemp = jdbcTemplate.update(JvTypeQueryUtil.DELETE_JV_TYPE_DEFN_HDR,
					new Object[] { jvTypeDefnCode });
			
			
			
			
			if(iTemp>0)
				isSuccess = true;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
}
