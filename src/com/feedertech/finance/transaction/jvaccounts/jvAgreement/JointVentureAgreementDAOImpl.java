package com.feedertech.finance.transaction.jvaccounts.jvAgreement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import com.feedertech.master.user.UserDetail;

@Repository
public class JointVentureAgreementDAOImpl implements JointVentureAgreementDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(JointVentureAgreementDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<JointVentureAgreementBean> getJointVentureAgreementHdrList(int limit, int offset) {
		List<JointVentureAgreementBean> lJVAHdrList = new ArrayList<JointVentureAgreementBean>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lJVAHdrList = jdbcTemplate.query(JointVentureAgreementQueryUtil.GET_JV_AGREEMENT_HDR_LIST,
					new BeanPropertyRowMapper<JointVentureAgreementBean>(JointVentureAgreementBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in JV Agreement List", e);
		}
		return lJVAHdrList;
	}

	@Override
	public List<JointVentureAgreementBean> getJVPartnerList() {
		List<JointVentureAgreementBean> lJVNameList = new ArrayList<JointVentureAgreementBean>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lJVNameList = jdbcTemplate.query(JointVentureAgreementQueryUtil.getJVPartnerList, new BeanPropertyRowMapper<JointVentureAgreementBean>(
					JointVentureAgreementBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in JV Name List", e);
		}
		return lJVNameList;
	}

	@Override
	public List<SelectivityBean> getVoyageList(String vesselCodes) {
		List<SelectivityBean> objVoyageList = new ArrayList<SelectivityBean>();
		try {
			for (String sVesselCode : vesselCodes.split(",")) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JointVentureAgreementQueryUtil.GET_VOYAGE_LIST, sVesselCode);

				for (Map row : rows) {
					SelectivityBean objSelectivityBean = new SelectivityBean();
					objSelectivityBean.setId((String) row.get("VOYAGE_ID"));
					objSelectivityBean.setText((String) row.get("VOYAGE_ID"));
					objVoyageList.add(objSelectivityBean);
				}
			}

		} catch (Exception e) {
			//LOGGER.error("Error in Voyage List", e);
		}
		return objVoyageList;
	}

	@Override
	public List getContainer() {
		List lJVBean = new ArrayList();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JointVentureAgreementQueryUtil.sGetContainerTypes);

			lJVBean.add("Type of Containers");
			for (Map row : rows) {
				lJVBean.add(row.get("container_type"));

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getContainer", e);
		}
		return lJVBean;
	}

	/**
	 * save JV Agreement Hdr Data *****************
	 * 
	 * @param objJointVentureAgreementBean
	 * @param userId
	 */
	@Override
	public List<JointVentureAgreementBean> saveJVAgreeData(JointVentureAgreementBean objJointVentureAgreementBean, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<JointVentureAgreementBean> alJvAgreeList = new ArrayList<JointVentureAgreementBean>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			String sJvAgreeNo = generateJVAgreementNumber();
			String sJvVesselCode = objJointVentureAgreementBean.getJvVesselCode();
			String sJvTypes = objJointVentureAgreementBean.getJvTypes();
			String sJvCode = objJointVentureAgreementBean.getJvPartnerCode();
			String sCommencementDate = objJointVentureAgreementBean.getCommencementDate();
			String sCompletionDate = objJointVentureAgreementBean.getCompletionDate();
			String jvRemarks = objJointVentureAgreementBean.getJvRemarks();
			String sJvVoyageCode = objJointVentureAgreementBean.getJvVoyageCode();
			String sJvPartnerShortName = objJointVentureAgreementBean.getJvPartnerShortName();

			// save jv agreement header table
			jdbcTemplate.update(JointVentureAgreementQueryUtil.SAVE_JV_AGREEMENT_HDR, new Object[] { sJvAgreeNo, sJvVesselCode, sJvTypes, sJvCode,
					sCommencementDate, sCompletionDate, userId, jvRemarks, sJvVoyageCode, sJvPartnerShortName });
			UserLog userLog = userlogDao.userLogForInsert(objJointVentureAgreementBean, sJvAgreeNo, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objJointVentureAgreementBean, userLog, null);
			
			objJointVentureAgreementBean.setJvAgreementNo(sJvAgreeNo);

			// save jv agreement detail table
			saveJVAgreementDetail(objJointVentureAgreementBean);

			ArrayList jvShareList = objJointVentureAgreementBean.getJvSharePercent();
			ArrayList jvVesselList = objJointVentureAgreementBean.getJvVessel();
			ArrayList jvVoyageList = objJointVentureAgreementBean.getVoyage();

			// save jv agreement share table
			saveJVAgreementShare(objJointVentureAgreementBean, jvShareList);
			// save jv agreement vessel
			saveJVAgreementVessel(objJointVentureAgreementBean, jvVesselList);

			// save jv agreement voyage table
			if (jvVoyageList.size() > 0)
				saveJVAgreementVoyage(objJointVentureAgreementBean, jvVoyageList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the JV Agreement Records!", e);
		}

		alJvAgreeList.add(objJointVentureAgreementBean);

		return alJvAgreeList;
	}

	/**
	 * save jv Agreement Detail table *****************************************
	 * 
	 * set datas into bean and parse into insertJVAgreementDetail() method
	 * 
	 * @param objJointVentureAgreementBean
	 * 
	 */
	private void saveJVAgreementDetail(JointVentureAgreementBean objJointVentureAgreementBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean flagJvDet = false, flagJvContainer = false;

			String jvAgreeNo = objJointVentureAgreementBean.getJvAgreementNo();

			ArrayList lJvAgreeDetailList = objJointVentureAgreementBean.getJvagreetables();
			for (int i = 0; i < lJvAgreeDetailList.size(); i++) {
				HashMap map = (HashMap) lJvAgreeDetailList.get(i);

				JointVentureAgreementDetailBean objAgreementDetailBean = new JointVentureAgreementDetailBean();
				String jvAgreementDtlNo = generateJVAgreementDetailNumber();

				objAgreementDetailBean.setFromPort((String) map.get("fromPort"));
				objAgreementDetailBean.setToPort((String) map.get("toPort"));
				objAgreementDetailBean.setTuesAllocation(Double.valueOf(map.get("tuesAllocation").toString()));
				objAgreementDetailBean.setWeightAllocation(Double.valueOf(map.get("weightAllocation").toString()));
				objAgreementDetailBean.setLegSelection((String) map.get("legSelection"));

				ArrayList containerChargesData = (ArrayList) map.get("containerChargesData");
				if (containerChargesData != null) {
					for (int j = 0; j < containerChargesData.size(); j++) {
						HashMap contmap = (HashMap) containerChargesData.get(j);

						objAgreementDetailBean.setGrandTotal(Double.valueOf(contmap.get("grandTotal").toString()));
						objAgreementDetailBean.setCostPerTue(Double.valueOf(contmap.get("costPerTue").toString()));
						objAgreementDetailBean.setM20(Integer.valueOf(contmap.get("m20").toString()));
						objAgreementDetailBean.setM40(Integer.valueOf(contmap.get("m40").toString()));
						objAgreementDetailBean.setM45(Integer.valueOf(contmap.get("m45").toString()));
						objAgreementDetailBean.setD20(Integer.valueOf(contmap.get("d20").toString()));
						objAgreementDetailBean.setD40(Integer.valueOf(contmap.get("d40").toString()));
						objAgreementDetailBean.setD45(Integer.valueOf(contmap.get("d45").toString()));
						objAgreementDetailBean.setR20(Integer.valueOf(contmap.get("r20").toString()));
						objAgreementDetailBean.setR40(Integer.valueOf(contmap.get("r40").toString()));
						objAgreementDetailBean.setOog20(Integer.valueOf(contmap.get("oog20").toString()));
						objAgreementDetailBean.setOog40(Integer.valueOf(contmap.get("oog40").toString()));
						objAgreementDetailBean.setRi20(Integer.valueOf(contmap.get("ri20").toString()));
						objAgreementDetailBean.setRi40(Integer.valueOf(contmap.get("ri40").toString()));

						objAgreementDetailBean.setMh40(Integer.valueOf(contmap.get("mh40").toString()));
						objAgreementDetailBean.setDh40(Integer.valueOf(contmap.get("dh40").toString()));
						objAgreementDetailBean.setRh40(Integer.valueOf(contmap.get("rh40").toString()));

						objAgreementDetailBean.setDi20(Integer.valueOf(contmap.get("di20").toString()));
						objAgreementDetailBean.setDi40(Integer.valueOf(contmap.get("di40").toString()));
						objAgreementDetailBean.setOogSlot(Integer.valueOf(contmap.get("oogSlot").toString()));
						objAgreementDetailBean.setTotalCon20s(Integer.valueOf(contmap.get("con20s").toString()));
						objAgreementDetailBean.setTotalCon40s(Integer.valueOf(contmap.get("con40s").toString()));

						flagJvDet = insertJVAgreementDetail(objJointVentureAgreementBean, objAgreementDetailBean, jvAgreementDtlNo, jvAgreeNo);
					
					}
				}

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the JV Agreement Detail Records!", e);
		}
	}

	/**
	 * Insert detail record - jv_acct_dtl_new
	 * 
	 * @param objJointVentureAgreementBean
	 * @param objAgreementDetailBean
	 * @param jvAgreementDtlNo
	 * @param jvAgreeNo
	 * @return
	 */
	private boolean insertJVAgreementDetail(JointVentureAgreementBean objJointVentureAgreementBean,
		
			JointVentureAgreementDetailBean objAgreementDetailBean, String jvAgreementDtlNo, String jvAgreeNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isFlag = false;
		try {
			jdbcTemplate.update(
					JointVentureAgreementQueryUtil.SAVE_JV_AGREEMENT_DTL,
					new Object[] { jvAgreementDtlNo, jvAgreeNo, objAgreementDetailBean.getFromPort(), objAgreementDetailBean.getToPort(),
							objAgreementDetailBean.getTuesAllocation(), objAgreementDetailBean.getWeightAllocation(),
							objAgreementDetailBean.getLegSelection(), objAgreementDetailBean.getGrandTotal(), objAgreementDetailBean.getCostPerTue(),
							objAgreementDetailBean.getM20(), objAgreementDetailBean.getM40(), objAgreementDetailBean.getM45(),
							objAgreementDetailBean.getD20(), objAgreementDetailBean.getD40(), objAgreementDetailBean.getD45(),
							objAgreementDetailBean.getR20(), objAgreementDetailBean.getR40(), objAgreementDetailBean.getOog20(),
							objAgreementDetailBean.getOog40(), objAgreementDetailBean.getRi20(), objAgreementDetailBean.getRi40(),
							objAgreementDetailBean.getMh40(), objAgreementDetailBean.getDh40(), objAgreementDetailBean.getRh40(),
							objAgreementDetailBean.getDi20(), objAgreementDetailBean.getDi40(), objAgreementDetailBean.getOogSlot(),
							objAgreementDetailBean.getTotalCon20s(), objAgreementDetailBean.getTotalCon40s() });
			UserLog userLog = userlogDao.userLogForInsert(objAgreementDetailBean, jvAgreementDtlNo, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objAgreementDetailBean, userLog, null);
			isFlag = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the  JV Agreement Detail Records!", e);
		}
		return isFlag;
	}

	/**
	 * insert jv agreement share with jvAgreementNo
	 * 
	 * @param objJointVentureAgreementBean
	 * @param jvShareList
	 */
	private void saveJVAgreementShare(JointVentureAgreementBean objJointVentureAgreementBean, ArrayList jvShareList) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			for (int i = 0; i < jvShareList.size(); i++) {
				HashMap shareMap = (HashMap) jvShareList.get(i);
				String jvCode = (String) shareMap.get("jvCode");
				String jvName = (String) shareMap.get("jvName");
				double jvShare = Double.valueOf(shareMap.get("jvShare").toString());

				jdbcTemplate.update(JointVentureAgreementQueryUtil.SAVE_JV_AGREEMENT_SHARE,
						new Object[] { objJointVentureAgreementBean.getJvAgreementNo(), jvCode, jvName, jvShare });

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the  JV Agreement Share Records!", e);
		}
	}

	/**
	 * insert jv agreement vessel with jvAgreementNo
	 * 
	 * @param objJointVentureAgreementBean
	 * @param jvVesselList
	 */
	private void saveJVAgreementVessel(JointVentureAgreementBean objJointVentureAgreementBean, ArrayList jvVesselList) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			for (int i = 0; i < jvVesselList.size(); i++) {
				HashMap vesselMap = (HashMap) jvVesselList.get(i);
				String vesselCode = (String) vesselMap.get("vesselCode");

				jdbcTemplate.update(JointVentureAgreementQueryUtil.SAVE_JV_AGREEMENT_VESSEL,
						new Object[] { objJointVentureAgreementBean.getJvAgreementNo(), vesselCode });
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the  JV Agreement Share Records!", e);
		}
	}

	/**
	 * insert jv agreement voyage with jvAgreementNo
	 * 
	 * @param objJointVentureAgreementBean
	 * @param jvVoyageList
	 */
	private void saveJVAgreementVoyage(JointVentureAgreementBean objJointVentureAgreementBean, ArrayList jvVoyageList) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			for (int i = 0; i < jvVoyageList.size(); i++) {
				HashMap voyageMap = (HashMap) jvVoyageList.get(i);
				String voyageCode = (String) voyageMap.get("text");

				jdbcTemplate.update(JointVentureAgreementQueryUtil.SAVE_JV_AGREEMENT_VOYAGE,
						new Object[] { objJointVentureAgreementBean.getJvAgreementNo(), voyageCode });
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the  JV Agreement Share Records!", e);
		}
	}

	/**
	 * Not used container table
	 * **************************************************
	 * 
	 * 
	 * @param objJointVentureAgreementBean
	 * @param objAgreementDetailBean
	 * @param containerChargesData
	 * @return
	 */
	private boolean insertJVAgreementContainerDetail(JointVentureAgreementBean objJointVentureAgreementBean,
			JointVentureAgreementDetailBean objAgreementDetailBean, ArrayList containerChargesData) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isFlag = false;
		try {

			for (int k = 0; k < containerChargesData.size(); k++) {
				HashMap containermap = (HashMap) containerChargesData.iterator();

				Iterator<Map.Entry<Integer, Integer>> entries = containermap.entrySet().iterator();
				while (entries.hasNext()) {
					Map.Entry<Integer, Integer> entry = entries.next();
					System.out.println("Key = " + entry.getKey() + ", Value = " + entry.getValue());

				}

			}
			isFlag = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the  JV Agreement Detail Records!", e);
		}
		return isFlag;
	}

	/**
	 * generate JV Agreement No
	 * 
	 * Sample no: JV00001
	 * 
	 * @return
	 */
	public String generateJVAgreementNumber() {

		String JVAgreementHdrNoValue = "";
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JointVentureAgreementQueryUtil.AUTO_GEN_JVAGREEMENT_NO);
			for (Map row : rows) {
				JVAgreementHdrNoValue = (String) row.get("JV_ACCT_ID");
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate JV Agreement Number", e);
		}
		return JVAgreementHdrNoValue;
	}

	/**
	 * generate JV Agreement Detail No
	 * 
	 * Sample no: JD00001
	 * 
	 * @return
	 */
	private String generateJVAgreementDetailNumber() {

		String JVAgreementDtlNoValue = "";
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JointVentureAgreementQueryUtil.AUTO_GEN_JVAGREEMENT_DTL_NO);
			for (Map row : rows) {
				JVAgreementDtlNoValue = (String) row.get("JV_DTL_ID");
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate JV Agreement Detail Number", e);
		}
		return JVAgreementDtlNoValue;
	}

	/**
	 * get View Datas
	 * 
	 * @param jvAgreementNo
	 */
	@Override
	public JointVentureAgreementBean getJointVentureAgreementViewDatas(String jvAgreementNo) {
		System.out.println("jvAgreementNo");
		System.out.println(jvAgreementNo);
		
		JointVentureAgreementBean objJointVentureAgreementBean = new JointVentureAgreementBean();
		objJointVentureAgreementBean = getJvAgreementHeaderDatas(jvAgreementNo, objJointVentureAgreementBean);
		objJointVentureAgreementBean = getJvAgreementDetailDatas(jvAgreementNo, objJointVentureAgreementBean);
		objJointVentureAgreementBean = getJvAgreementShareDatas(jvAgreementNo, objJointVentureAgreementBean);
		objJointVentureAgreementBean = getJvAgreementVesselDatas(jvAgreementNo, objJointVentureAgreementBean);
		objJointVentureAgreementBean = getJvAgreementVoyageDatas(jvAgreementNo, objJointVentureAgreementBean);

		return objJointVentureAgreementBean;
	}

	private JointVentureAgreementBean getJvAgreementHeaderDatas(String jvAgreementNo, JointVentureAgreementBean objJointVentureAgreementBean) {
		List<JointVentureAgreementBean> partner = new ArrayList<JointVentureAgreementBean>();
		JointVentureAgreementBean bean = new JointVentureAgreementBean();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			objJointVentureAgreementBean = jdbcTemplate.queryForObject(JointVentureAgreementQueryUtil.GET_JV_AGREEMENT_HDR_DATA,
					new Object[] { jvAgreementNo }, new BeanPropertyRowMapper<JointVentureAgreementBean>(JointVentureAgreementBean.class));

			String name = objJointVentureAgreementBean.getJvPartnerShortName();
			List<String> myList = new ArrayList<String>(Arrays.asList(name.split(",")));
			
			objJointVentureAgreementBean.setJvPartner1(myList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in JV Name List", e);
		}
		return objJointVentureAgreementBean;
	}

	@SuppressWarnings("unchecked")
	private JointVentureAgreementBean getJvAgreementDetailDatas(String jvAgreementNo, JointVentureAgreementBean objJointVentureAgreementBean) {
		ArrayList<JointVentureAgreementDetailBean> lJVDtlList = new ArrayList<JointVentureAgreementDetailBean>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lJVDtlList = (ArrayList) jdbcTemplate.query(JointVentureAgreementQueryUtil.GET_JV_AGREEMENT_DETAIL_DATA, new Object[] { jvAgreementNo },
					new BeanPropertyRowMapper<JointVentureAgreementBean>(JointVentureAgreementBean.class));
			objJointVentureAgreementBean.setJvagreetables(lJVDtlList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get JV Share List", e);
		}
		return objJointVentureAgreementBean;
	}

	@SuppressWarnings("unchecked")
	private JointVentureAgreementBean getJvAgreementShareDatas(String jvAgreementNo, JointVentureAgreementBean objJointVentureAgreementBean) {
		ArrayList<JointVentureAgreementBean> lJVShareList = new ArrayList<JointVentureAgreementBean>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lJVShareList = (ArrayList) jdbcTemplate.query(JointVentureAgreementQueryUtil.GET_JV_AGREEMENT_SHARE_DATA, new Object[] { jvAgreementNo },
					new BeanPropertyRowMapper<JointVentureAgreementBean>(JointVentureAgreementBean.class));
			objJointVentureAgreementBean.setJvSharePercent(lJVShareList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get JV Share List", e);
		}
		return objJointVentureAgreementBean;
	}

	@SuppressWarnings("unchecked")
	private JointVentureAgreementBean getJvAgreementVesselDatas(String jvAgreementNo, JointVentureAgreementBean objJointVentureAgreementBean) {
		ArrayList<JointVentureAgreementBean> lJVVesselList = new ArrayList<JointVentureAgreementBean>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lJVVesselList = (ArrayList) jdbcTemplate.query(JointVentureAgreementQueryUtil.GET_JV_AGREEMENT_VESSEL_DATA,
					new Object[] { jvAgreementNo }, new BeanPropertyRowMapper<JointVentureAgreementBean>(JointVentureAgreementBean.class));
			objJointVentureAgreementBean.setJvVessel(lJVVesselList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get JV Vessel List", e);
		}
		return objJointVentureAgreementBean;
	}

	@SuppressWarnings("unchecked")
	private JointVentureAgreementBean getJvAgreementVoyageDatas(String jvAgreementNo, JointVentureAgreementBean objJointVentureAgreementBean) {
		ArrayList<JointVentureAgreementBean> lJVVoyageList = new ArrayList<JointVentureAgreementBean>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lJVVoyageList = (ArrayList) jdbcTemplate.query(JointVentureAgreementQueryUtil.GET_JV_AGREEMENT_VOYAGE_DATA,
					new Object[] { jvAgreementNo }, new BeanPropertyRowMapper<JointVentureAgreementBean>(JointVentureAgreementBean.class));
			objJointVentureAgreementBean.setVoyage(lJVVoyageList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get JV Voyage List", e);
		}
		return objJointVentureAgreementBean;
	}

	@Override
	public List<JointVentureAgreementBean> getVesselList() {
		List<JointVentureAgreementBean> vesselList = new ArrayList<JointVentureAgreementBean>();
		try {
			vesselList = jdbcTemplate.query(JointVentureAgreementQueryUtil.GET_VESSEL_LIST, new BeanPropertyRowMapper<JointVentureAgreementBean>(
					JointVentureAgreementBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return vesselList;
	}

}
