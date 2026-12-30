package com.feedertech.salesmktg.transquotnew;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;
////import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.google.gson.Gson;

@Repository
public class TransQuotSelDAOImpl implements TransQuotSelDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransQuotSelDAOImpl.class);
	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List getDropDownValue() {
		List lQuotationBean = new ArrayList<QuotationBean>();
		try {
			HashMap<String, List<QuotationBean>> map = new HashMap<>();
			map.put("surchargeDefault", getSurchargeDefault());
			map.put("surcharge", getSurcharge());
			map.put("container", getContainer());
			map.put("accountheaddata", getAccountHeadData());

			lQuotationBean.add(map);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lQuotationBean;
	}

	@Override
	public List getPotPort() {
		List lTransQuotBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.POT_PORTS);

			for (Map row : rows) {
				TransQuotSelBean bean = new TransQuotSelBean();
				bean.setId((String) row.get("port_code"));
				bean.setText((String) row.get("port_name"));
				bean.setPortCode((String) row.get("port_code"));
				bean.setPortName((String) row.get("port_name"));
				bean.setPortDesc((String) row.get("port_desc"));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	public List getAccountHeadData() {
		List lTransQuotBean = new ArrayList();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_ACCOUNT_HEAD_DATA);
			for (Map row : rows) {
				TransQuotSelBean bean = new TransQuotSelBean();
				bean.setId((String) row.get("ACCT_HEAD_CODE"));
				bean.setText((String) row.get("ACCT_HEAD_NAME"));

				lTransQuotBean.add(bean);

			}
		} catch (Exception e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List<TransQuotSelBean> getTransQuotList(int limit, int offset) {
		List<TransQuotSelBean> lTransQuotBean = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query = TransQuotSelQueryUtil.GETCODESTANDARDALL;
			if (!userId.equalsIgnoreCase("M001") && !userId.equalsIgnoreCase("E002") && !userId.equalsIgnoreCase("E427") && !userId.equalsIgnoreCase("E046")) {

				query = query + " and (is_private is null or is_private ='' or is_private ='N')";

			}

			lTransQuotBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(TransQuotSelBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0148","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lTransQuotBean;
	}

	@Override
	public List getQuotation(String quotation) {
		List lTransQuotBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_QUOTATION + "where quotationNo like '%" + checkData(quotation).toUpperCase()
					+ "%'  limit 50");

			for (Map row : rows) {
				TransQuotSelBean bean = new TransQuotSelBean();
				bean.setId((String) row.get("quotationNo"));
				bean.setText((String) row.get("quotationNo"));
				bean.setQuotationNo((String) row.get("quotationNo"));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List getMloMaster() {
		List lTransQuotBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.getMLOName);
			int i = 0;
			for (Map row : rows) {
				TransQuotSelBean bean = new TransQuotSelBean();
				bean.setId("s" + i);
				bean.setText((String) row.get("MLO_Name"));
				bean.setMloName((String) row.get("MLO_Name"));
				bean.setMloCode((String) row.get("MLO_CODE"));
				bean.setMlo((String) row.get("MLO_SHORT_NAME"));
				bean.setPayerCode((String) row.get("PAYER_ID"));
				bean.setPayername((String) row.get("payer"));
				lTransQuotBean.add(bean);
				i++;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List<TransQuotSelBean> getVessel() {
		List<TransQuotSelBean> lTransQuotBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.VESSEL);
			for (Map row : rows) {
				TransQuotSelBean bean = new TransQuotSelBean();
				bean.setId((String) row.get("vesselCode"));
				bean.setText((String) row.get("vesselName"));

				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lTransQuotBean;
	}

	@Override
	public List<TransQuotSelBean> getVoyage() {
		List<TransQuotSelBean> lTransQuotBean = new ArrayList<>();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.VOYAGE);
			for (Map row : rows) {
				TransQuotSelBean bean = new TransQuotSelBean();
				bean.setId((String) row.get("voyageCode"));
				bean.setText((String) row.get("voyageCode"));
				bean.setVessel((String) row.get("vessel_id"));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lTransQuotBean;
	}

	@Override
	public List<TransQuotSelBean> getVesselVoyage(String vessel) {
		List<TransQuotSelBean> lTransQuotBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_VOYAGE, new Object[] { vessel });

			for (Map row : rows) {
				TransQuotSelBean bean = new TransQuotSelBean();
				bean.setId((String) row.get("voyageCode"));
				bean.setText((String) row.get("voyageCode"));
				bean.setVessel(vessel);
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lTransQuotBean;
	}

	@Override
	public List getPort() {
		List lTransQuotBean = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = null;
			if (userDetails.getUserId().equalsIgnoreCase("E824")) {
				rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.ports_malaysia);
			} else {
				rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.ports);
			}
			for (Map row : rows) {
				TransQuotSelBean bean = new TransQuotSelBean();
				bean.setId((String) row.get("port_code"));
				bean.setText((String) row.get("port_name"));
				bean.setPortCode((String) row.get("port_code"));
				bean.setPortName((String) row.get("port_name"));
				bean.setPortDesc((String) row.get("port_desc"));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List getSurcharge() {

		List lTransQuotBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.getSurcharge);

			for (Map row : rows) {

				lTransQuotBean.add(row.get("sur_name"));

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List getSurchargeDefault() {

		List lTransQuotBean1 = new ArrayList();
		List lTransQuotBean5 = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.getSurcharge_Defalut);
			HashMap map = new HashMap();

			for (Map row : rows) {

				map = new HashMap();
				map.put("Type", row.get("sur_name"));
				map.put("D20", 0.0);
				map.put("D40", 0.0);
				map.put("D45", 0.0);

				map.put("M20", 0.0);
				map.put("M40", 0.0);
				map.put("M45", 0.0);
				map.put("nilvalues", "");
				lTransQuotBean5.add(map);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
			e.printStackTrace();
		}
		return lTransQuotBean5;
	}

	@Override
	public List getSurchargeNOTDefault() {

		List lTransQuotBean1 = new ArrayList();
		List lTransQuotBean5 = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.getSurcharge_NDefalut);
			HashMap map = new HashMap();

			for (Map row : rows) {

				map = new HashMap();
				map.put("text", row.get("sur_name"));
				map.put("id", row.get("sur_code"));
				lTransQuotBean5.add(row.get("sur_name"));// row.get("sur_name")
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean5;
	}

	@Override
	public List getColumnType() {

		List lTransQuotBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransQuotSelQueryUtil.containerQuery);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.getSurcharge);

			HashMap map = new HashMap();
			map.put("data", "Type");
			map.put("type", "text");
			map.put("readOnly", true);
			lTransQuotBean.add(map);

			for (Map row1 : rows1) {
				map = new HashMap();
				map.put("data", row1.get("container_type"));
				map.put("type", "numeric");
				map.put("format", "0.0");
				lTransQuotBean.add(map);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List getContainer() {
		List lTransQuotBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.containerQuery);

			lTransQuotBean.add("TYPE OF CHARGES");
			for (Map row : rows) {

				lTransQuotBean.add(row.get("container_type"));

			}
			// lTransQuotBean.add("");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List getServicePort(String service) {
		List lTransQuotBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.portPairQuery, new Object[] { service });

			for (Map row : rows) {
				TransQuotSelBean bean = new TransQuotSelBean();
				bean.setId((String) row.get("port_id"));
				bean.setText((String) row.get("port_id"));
				bean.setPortCode((String) row.get("port_id"));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List<TransQuotSelBean> searchTransQuot(TransQuotSelBean transQuotBean) {
		List<TransQuotSelBean> lTransQuotBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = transQuotBean.getQuotationNo();
			String mloshtname = transQuotBean.getMloshtname();
			String validFrom = transQuotBean.getValidFrom();
			String pod = transQuotBean.getPod();
			String pol = transQuotBean.getPol();
			String mlo = transQuotBean.getMlo();
			String validTo = transQuotBean.getValidTo();
			String validCreated = transQuotBean.getCreateDate();
			String shipment = transQuotBean.getTermsofshipment();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.GET_EMP_LOCATION, new Object[] { userId });

			for (Map row : rows) {
				location = checkData(String.valueOf(row.get("company_code"))).trim();
			}
			String query = "SELECT DISTINCT QPP.ACTIVE activeportpair,QPP.VALID_TILL,BA.MLO_NAME mloName,qpp.pol,qpp.pod, Q.QUOTATION_NO quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt, "
					+ "q.CREATED_DT,coalesce(substr(coalesce(q.remarks,''),0,(case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')=0 THEN length(coalesce(q.remarks,'')) "
					+ "ELSE strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')-1 END)),'')	 remarks,TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom,TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') "
					+ "validTill  FROM QUOTATION Q,MLO_MASTER BA,  QUOTATION_PORT_PAIR QPP WHERE Q.QUOTATION_NO LIKE 'QT%'   and Q.MLO_ID=BA.MLO_CODE AND "
					+ " Q.QUOTATION_NO=QPP.QUOTATION_NO ";

			if (!location.equalsIgnoreCase("C0001")) {
				query = query + " AND created_by in (select emp_id from employee_master where company_code where company_code='" + location + "')";
			}

			if (!userId.equalsIgnoreCase("M001") && !userId.equalsIgnoreCase("E002") && !userId.equalsIgnoreCase("E427") && !userId.equalsIgnoreCase("E046")) {

				query = query + " and (is_private is null or is_private ='' or is_private ='N')";

			}

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + " AND upper(Q.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD='" + pod + "' ";
			}

			if (!"".equals(mloshtname) && mloshtname != null) {
				query = query + " AND upper(BA.MLO_NAME) LIKE  '" + mloshtname.toUpperCase() + "%'";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}
			
			if (!"".equals(validCreated) && validCreated != null) {
				query = query + " and Q.CREATED_DT::date = " + "to_date('" + validCreated + "','dd/mm/yyyy')";
			}

			if (!"".equals(shipment) && shipment != null) {
				query = query + " AND upper(qpp.terms_of_shipment) LIKE  '" + shipment.toUpperCase() + "%'";
			}

			query = query + " order by qpp.VALID_TILL desc";
			//System.out.println(query);
			lTransQuotBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(TransQuotSelBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lTransQuotBean;

	}

	public String generateQuotationNo() {

		String quotationNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.quotationNoQuery);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("Quotation");
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return quotationNoValue;
	}

	@Override
	public List<TransQuotSelBean> saveQuotationHeader(TransQuotSelBean lTransQuotBean,int saveType) throws Exception {

		String quotationNo = generateQuotationNo();
		System.out.println("--------------" + quotationNo);
		List<TransQuotSelBean> list = new ArrayList<>();
		try {
			String issueDate = lTransQuotBean.getDataOfIssues();
			String mloId = lTransQuotBean.getMlo();
			String currencyCode = lTransQuotBean.getCurrencyCode();
			String remarks = lTransQuotBean.getRemarks();
			//String currencyCode = "USD";
			String exchangeRate = "1.0";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String payerCode = lTransQuotBean.getPayerName();
			String quotationType = lTransQuotBean.getQuotationType();
			String vessel = lTransQuotBean.getVessel();
			String voyage = lTransQuotBean.getVoyage();
			String oldQuotation = lTransQuotBean.getOldQuotation();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String allinrate = lTransQuotBean.isAllinrate() ? "Y" : "N";
			String isprivate = lTransQuotBean.isIsprivate() ? "Y" : "N";
			//String prmoc = lTransQuotBean.isPrmoc() ? "Y" : "N";
			String t_s_jal_act = lTransQuotBean.isTsJalAc() ? "Y" : "N";
			String strDate = sm.format(new Date());
			String phcpayer = lTransQuotBean.getPhcPayer();
			String thcuqrpayer = lTransQuotBean.getThcuqrpayer();
			String thcjeapayer = lTransQuotBean.getThcjeapayer();
			String containerType = lTransQuotBean.getContainerType();
			String containerTypeBilling = lTransQuotBean.getContainerTypeBilling();
			String teus = lTransQuotBean.getTeus();
			int projVolume = checkIntegerData(lTransQuotBean.getProjVolume());
			String subslot = lTransQuotBean.getSubslot();
			remarks = checkData(remarks) + " " + " <> C.D:" + strDate + " C.B:" + userId;

			if (!checkData(quotationType).equals("ONEOFF")) {
				voyage = "";
				vessel = "";
			}

			jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationQuery, new Object[] { quotationNo, issueDate, mloId, remarks, currencyCode, exchangeRate, userId, "Y",
					payerCode, quotationType, vessel, voyage, oldQuotation, allinrate, phcpayer, thcuqrpayer, thcjeapayer, isprivate, containerType,containerTypeBilling,subslot,teus,t_s_jal_act,lTransQuotBean.isPcsInvoice(),projVolume });
			saveQuotationPortPair(lTransQuotBean, quotationNo, payerCode, phcpayer, thcuqrpayer, thcjeapayer,saveType);

			List<TransQuotSelBean> listport = editQuotationSummary(quotationNo);

			String json = new Gson().toJson(listport);

			lTransQuotBean.setTsData(json);
			
			UserLog userLog = userlogDao.userLogForInsert(lTransQuotBean, quotationNo, userId);
			auditLogDao.auditLogForInsert(lTransQuotBean, userLog, null);
			String checkrateCom="";
			/*if(userDetails.getCompanyCode().equals("C0003")){
				checkrateCom= rateQuotComSin(quotationNo); 
			}*/
			lTransQuotBean.setCompareRQ(checkrateCom);
			lTransQuotBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		list.add(lTransQuotBean);
		return list;
	}
	
	public int checkIntegerData(String value) {
		int val=0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0 :Integer.parseInt(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	@Override
	public List<TransQuotSelBean> updateQuotationHeader(TransQuotSelBean lTransQuotBean,int saveType) throws Exception {

		String quotationNo = lTransQuotBean.getQuotationNo();
		List<TransQuotSelBean> list = new ArrayList<>();
		try {
			String issueDate = lTransQuotBean.getDataOfIssues();
			String mloId = lTransQuotBean.getMlo();
			String remarks = lTransQuotBean.getRemarks();
			String currencyCode = lTransQuotBean.getCurrencyCode();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String payerCode = lTransQuotBean.getPayerName();
			String quotationType = lTransQuotBean.getQuotationType();
			String vessel = lTransQuotBean.getVessel();
			String voyage = lTransQuotBean.getVoyage();
			String updatedremarks = lTransQuotBean.getUpdateHistory();
			String allinrate = lTransQuotBean.isAllinrate() ? "Y" : "N";
			String isprivate = lTransQuotBean.isIsprivate() ? "Y" : "N";
			//String prmoc = lTransQuotBean.isPrmoc() ? "Y" : "N";
			String t_s_jal_act = lTransQuotBean.isTsJalAc() ? "Y" : "N";
			String phcpayer = lTransQuotBean.getPhcPayer();
			String thcuqrpayer = lTransQuotBean.getThcuqrpayer();
			String thcjeapayer = lTransQuotBean.getThcjeapayer();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String containerType = lTransQuotBean.getContainerType();
			String containerTypeBilling = lTransQuotBean.getContainerTypeBilling();
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = sm.format(new Date());
			String subslot = lTransQuotBean.getSubslot();
			String teus=lTransQuotBean.getTeus();
			int projVolume = checkIntegerData(lTransQuotBean.getProjVolume());
			List<TransQuotSelBean> oldlistport = editQuotationSummary(quotationNo);

			String oldjson = new Gson().toJson(oldlistport);

			TransQuotSelBean bean = new TransQuotSelBean();

			bean.setTsData(oldjson);

			remarks = checkData(remarks) + " " + checkData(updatedremarks) + " <> M.D:" + strDate + " M.B:" + userId + checkData(lTransQuotBean.getValidRemarks());

			jdbcTemplate.update(TransQuotSelQueryUtil.updateQuotationQuery, new Object[] { mloId, issueDate, remarks,currencyCode, userId, "Y", payerCode, quotationType, vessel, voyage,
					allinrate, phcpayer, thcuqrpayer, thcjeapayer, isprivate, containerType,containerTypeBilling,subslot,teus,t_s_jal_act,lTransQuotBean.isPcsInvoice(),projVolume, quotationNo });

			jdbcTemplate.update(TransQuotSelQueryUtil.deleteService, new Object[] { quotationNo });
			jdbcTemplate.update(TransQuotSelQueryUtil.deletePOT, new Object[] { quotationNo });
			jdbcTemplate.update(TransQuotSelQueryUtil.deleteCharges, new Object[] { quotationNo });
			jdbcTemplate.update(TransQuotSelQueryUtil.deleteChargesTrans, new Object[] { quotationNo });
			jdbcTemplate.update(TransQuotSelQueryUtil.deletePortPair, new Object[] { quotationNo });

			saveQuotationPortPair(lTransQuotBean, quotationNo, payerCode, phcpayer, thcuqrpayer, thcjeapayer,saveType);

			List<TransQuotSelBean> newlistport = editQuotationSummary(quotationNo);

			String newjson = new Gson().toJson(newlistport);

			lTransQuotBean.setTsData(newjson);
			String checkrateCom="";
			UserLog userLog = userlogDao.userLogForUpdate(bean, lTransQuotBean, quotationNo, userId);
			auditLogDao.auditLogForUpdate(bean, lTransQuotBean, userLog, quotationNo);
			/*if(userDetails.getCompanyCode().equals("C0003")){
				checkrateCom= rateQuotComSin(quotationNo); 
			}*/
			lTransQuotBean.setCompareRQ(checkrateCom);
			lTransQuotBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		list.add(lTransQuotBean);
		return list;
	}

	public void saveQuotationPortPair(TransQuotSelBean lTransQuotBean, String quotationNo, String payer, String phcpayer, String thcuqrpayer, String thcjeapayer,int saveType) throws Exception {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			ArrayList chargesDetails = lTransQuotBean.getChargesDetails();
			if(saveType==1){
				////ISO based///
				
				for (int j = 0; j < chargesDetails.size(); j++) {
					String polPorts ="",podPorts =""; 
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					if( objchargesDetails.get("pol").getClass().toString().equalsIgnoreCase("class java.util.ArrayList") && ((ArrayList)objchargesDetails.get("pol")).size()>=1 ){
						for(int sb=0;sb<((ArrayList)objchargesDetails.get("pol")).size();sb++){
							HashMap polsub = (HashMap) (((ArrayList)objchargesDetails.get("pol")).get(sb));
							polPorts = polPorts.isEmpty() ? (polsub.get("id")).toString():polPorts+","+(polsub.get("id"));					
						}
					}
					String[] portquotegen = null;
					if(!polPorts.isEmpty()){
						portquotegen = polPorts.split(",");	
					}
					
					////for pod multiple
					if( objchargesDetails.get("fpod").getClass().toString().equalsIgnoreCase("class java.util.ArrayList") && ((ArrayList)objchargesDetails.get("fpod")).size()>=1 ){
						for(int sb=0;sb<((ArrayList)objchargesDetails.get("fpod")).size();sb++){
							HashMap podsub = (HashMap) (((ArrayList)objchargesDetails.get("fpod")).get(sb));
							podPorts = podPorts.isEmpty() ? (podsub.get("id")).toString():podPorts+","+(podsub.get("id"));					
						}
					}
					String[] podquotegen = null;
					if(!podPorts.isEmpty()){
						podquotegen = podPorts.split(",");	
					}
					if( (portquotegen!=null && portquotegen.length>=1) || (podquotegen!=null && podquotegen.length>=1) ){
						for(String polgen : portquotegen){
							for(String podgen : podquotegen){
								HashMap tmpObj = (HashMap) ((HashMap) chargesDetails.get(j)).clone() ;
								tmpObj.put("pol", polgen );
								tmpObj.put("fpod", podgen);
								chargesDetails.add(tmpObj);								
							}
						}	
					}
				}
				
				////removal of multiple port pair obj////
				for (int j = chargesDetails.size()-1; j >=0; j--) {
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					if( ( objchargesDetails.get("pol").getClass().toString().equalsIgnoreCase("class java.util.ArrayList") || objchargesDetails.get("fpod").getClass().toString().equalsIgnoreCase("class java.util.ArrayList") ) &&
							(((ArrayList)objchargesDetails.get("pol")).size()>=1 || ((ArrayList)objchargesDetails.get("fpod")).size()>=1)  ){
						chargesDetails.remove(j);
					}
				}
				
				//////handson data////
				for (int j = 0; j <chargesDetails.size(); j++) {
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson00");
					ArrayList handsonData1 = (ArrayList) objchargesDetails.get("handson10");
					ArrayList handsonresult = (ArrayList) objchargesDetails.get("handsonresult0");
					for (int sj = 0; sj <chargesDetails.size(); sj++) {
						if(handsonData==null){
							handsonData = (ArrayList) objchargesDetails.get("handson0"+sj);
						}else{
							///if handlson available loops breaks 
							break;
						}
					}
					for (int sj = 0; sj <chargesDetails.size(); sj++) {
						if(handsonData1==null){
							handsonData1 = (ArrayList) objchargesDetails.get("handson1"+sj);
						}else{
							///if handlson available loops breaks 
							break;
						}
					}
					for (int sj = 0; sj <chargesDetails.size(); sj++) {
						if(handsonresult==null){
							handsonresult = (ArrayList) objchargesDetails.get("handsonresult"+sj);
						}else{
							///if handlson available loops breaks 
							break;
						}
					}
					
					objchargesDetails.put("handson"+0+j, handsonData );
					objchargesDetails.put("handson"+1+j, handsonData1 );
					objchargesDetails.put("handsonresult"+j, handsonresult );
				}

			}
						
			for (int j = 0; j < chargesDetails.size(); j++) {
				int k = j;
				k = jdbcTemplate.queryForObject(QuotationQueryUtil.GET_PORT_PAIR_EXIST, new Object[] { quotationNo }, Integer.class);
				HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
				ArrayList pot = (ArrayList) objchargesDetails.get("potList");
				ArrayList handsonData = (ArrayList) objchargesDetails.get("handson0" + j);
				ArrayList handsonresult = (ArrayList) objchargesDetails.get("handsonresult" + j);

				ArrayList<HashMap> service = (ArrayList<HashMap>) objchargesDetails.get("service");
				boolean flag = insertQuotationCharges(quotationNo, k + 1, handsonData, 1);
				userId = userDetails.getUserId();
				if(!checkData(String.valueOf(service.get(0).get("userid"))).isEmpty()){
					userId=checkData(String.valueOf(service.get(0).get("userid")));
				}
				jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationServiceQuery, new Object[] { quotationNo, k + 1, service.get(0).get("service"), 1,service.get(0).get("approve"),userId });
				ArrayList lflag = new ArrayList();
				lflag.add(flag);
				for (int p = 0; p < pot.size(); p++) {
					HashMap objpot = (HashMap) pot.get(p);
					insertQuotationPot(quotationNo, k + 1, (String) objpot.get("pot"));
					int s = p + 1;
					ArrayList handsonDatas = (ArrayList) objchargesDetails.get("handson" + s + j);
					userId = userDetails.getUserId();
					if(!checkData(String.valueOf(service.get(p + 1).get("userid"))).isEmpty()){
						userId=checkData(String.valueOf(service.get(p + 1).get("userid")));
					}

					flag = insertQuotationCharges(quotationNo, k + 1, handsonDatas, p + 2);
					jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationServiceQuery, new Object[] { quotationNo, k + 1, service.get(p + 1).get("service"), p + 2, service.get(p + 1).get("approve"),userId });
					lflag.add(flag);

				}

				flag = insertQuotationTotalCharges(quotationNo, k + 1, handsonresult, 1);
				System.out.println(lflag.contains(true));
				if (lflag.contains(true)) {
					insertQuotationPortPair(objchargesDetails, quotationNo, k + 1, payer, phcpayer, thcuqrpayer, thcjeapayer);
					 
					String location = userDetails.getCompanyCode();
					System.out.println(location);
					if (!location.equals("C0001") && lTransQuotBean.getQuotationType().equals("ONGOING")) {
					/*	blockOldQuotation(checkData((String) objchargesDetails.get("subValidTo")), checkData(String.valueOf(objchargesDetails.get("remarks"))),
								checkData((String) objchargesDetails.get("termsofshipment")), checkData((String) objchargesDetails.get("pol")),
								checkData((String) objchargesDetails.get("fpod")), payer, lTransQuotBean.getMlo(), lTransQuotBean.getQuotationType(), quotationNo,
								lTransQuotBean.getVessel(), lTransQuotBean.getVoyage(), checkData((String) objchargesDetails.get("subValidfroms")),
								checkData((String) objchargesDetails.get("subValidTos")), (String) objchargesDetails.get("pot1"), (String) objchargesDetails.get("pot2"),
								(String) objchargesDetails.get("pot3"), lTransQuotBean.isPrmoc());*/
						
						sendsinOldPayerQuotation(checkData((String) objchargesDetails.get("subValidTo")),
					 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
					 			checkData((String) objchargesDetails.get("termsofshipment")),checkData((String) objchargesDetails.get("pol")),
					 					checkData((String) objchargesDetails.get("fpod")),payer
					 			,lTransQuotBean.getMlo(),lTransQuotBean.getQuotationType(),quotationNo,
					 			lTransQuotBean.getVessel(),lTransQuotBean.getVoyage(),
					 			checkData((String) objchargesDetails.get("subValidfroms")),checkData((String) objchargesDetails.get("subValidTos")),
					 			(String) objchargesDetails.get("pot1"),(String) objchargesDetails.get("pot2"), (String) objchargesDetails.get("pot3"),lTransQuotBean.isPrmoc(),quotationNo,k + 1);


					}

				
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private void insertQuotationPot(String quotationNo, int qppId, String pot) throws Exception {

		String validFromDate = null;

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationPot, new Object[] { qppId, quotationNo, pot });

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private void insertQuotationPortPair(HashMap quotationDetail, String quotationNo, int qppId, String payer, String phcpayer, String thcuqrpayer, String thcjeapayer)
			throws Exception {

		String validFromDate = null;

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String subValidTo = null, subValidFrom = null;
			if (!checkData((String) quotationDetail.get("subValidfroms")).isEmpty()) {
				subValidFrom = (String) quotationDetail.get("subValidfroms");
			}
			if (!checkData((String) quotationDetail.get("subValidTos")).isEmpty()) {
				subValidTo = (String) quotationDetail.get("subValidTos");
			}

			jdbcTemplate.update(
					TransQuotSelQueryUtil.insertQuotationPortPair,
					new Object[] { qppId, quotationNo, 1, (String) quotationDetail.get("pol"), (String) quotationDetail.get("fpod"), (String) quotationDetail.get("pot1"), null,
							"SOC", subValidFrom, subValidTo, (String) quotationDetail.get("termsofshipment"), payer, (String) quotationDetail.get("pot2"),
							(String) quotationDetail.get("pot3"), (String) quotationDetail.get("pot4"), phcpayer, thcuqrpayer, thcjeapayer,
							getDoubleData(String.valueOf(quotationDetail.get("qty1"))), getDoubleData(String.valueOf(quotationDetail.get("qty2"))),
							getDoubleData(String.valueOf(quotationDetail.get("qty3"))), getDoubleData(String.valueOf(quotationDetail.get("rate1"))),
							getDoubleData(String.valueOf(quotationDetail.get("rate2"))), getDoubleData(String.valueOf(quotationDetail.get("rate3"))) ,(String) quotationDetail.get("pricingremarks"),(String) quotationDetail.get("tremarks")});

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private boolean insertQuotationCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId) throws Exception {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);
				String type = "";
				surName = (String) handMap.get("Type");
				if (checkData(surName).contains("T/S THC") && (checkData(surName).contains("DISCHARGE") || checkData(surName).contains("LOADING"))) {
					if (surName.indexOf("-") != -1) {
						int count = StringUtils.countMatches(surName, "-");
						String arr[] = surName.split("-");
						if (count>1 && (checkData(surName).contains("DISCHARGE") || checkData(surName).contains("LOADING"))) {
							String lastToken = surName.substring( 0,surName.lastIndexOf("-"));
							surchargeCode = findAccountHead(lastToken);
							type = "-" + arr[2];
						} else {
							surchargeCode = findAccountHead(arr[0]);
							type = "-" + arr[1];
						}
					}

				} else if (!checkData(surName).isEmpty()) {
					surchargeCode = findSurchargeCode(surName);
				}

				double quantityValue = 0.0;
				if (surName != null && !surchargeCode.isEmpty()) {
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					double quantityValue_M20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M20"))));
					double quantityValue_M40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M40"))));
					double quantityValue_M45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M45"))));
					double quantityValue_D20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D20"))));
					double quantityValue_D40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D40"))));
					double quantityValue_D45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D45"))));
					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;
					String nilvalue = checkData(String.valueOf(handMap.get("nilvalues")));
					/*
					 * if (surName.toUpperCase().contains("OOG")) {
					 * quantityValue_D20 = 0.0; quantityValue_D40 = 0.0;
					 * quantityValue_D45 = 0.0; quantityValue_OOG20 = (Integer)
					 * handMap.get("D20"); quantityValue_OOG40 = (Integer)
					 * handMap.get("D40"); } if
					 * (surName.toUpperCase().contains("REEFER")) {
					 * quantityValue_D20 = 0.0; quantityValue_D40 = 0.0;
					 * quantityValue_D45 = 0.0; quantityValue_R20 = (Integer)
					 * handMap.get("D20"); quantityValue_R40 = (Integer)
					 * handMap.get("D40"); }
					 * 
					 * if (surName.toUpperCase().contains("REEFER") &&
					 * surName.toUpperCase().contains("IMCO")) {
					 * quantityValue_D20 = 0.0; quantityValue_D40 = 0.0;
					 * quantityValue_D45 = 0.0; quantityValue_R20 = 0.0;
					 * quantityValue_R40 = 0.0; quantityValue_RI20 = (Integer)
					 * handMap.get("D20"); quantityValue_RI40 = (Integer)
					 * handMap.get("D40"); }
					 */
					/*
					 * if ((quantityValue_M20 != 0.0) || (quantityValue_M40 !=
					 * 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20
					 * != 0.0) || (quantityValue_D40 != 0.0) ||
					 * (quantityValue_D45 != 0.0)) {
					 */
					flag = true;
					if (nilvalue.equals("NIL")) {
						
						if( surchargeCode.equalsIgnoreCase("SC0011")   ){
							quantityValue_M20 = -999;
							quantityValue_M40 = -999;
							quantityValue_M45 = -999;
							quantityValue_D20 = -999;
							quantityValue_D40 = -999;
							quantityValue_D45 = -999;
						}else{
							quantityValue_M20 = -1;
							quantityValue_M40 = -1;
							quantityValue_M45 = -1;
							quantityValue_D20 = -1;
							quantityValue_D40 = -1;
							quantityValue_D45 = -1;
						}
					}

					jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationChargesQuery_New, new Object[] { quotationNumber, qppId, surchargeCode, quantityValue_M20,
							quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45, quantityValue_OOG20, quantityValue_OOG40,
							quantityValue_R20, quantityValue_R40, quantityValue_RI20, quantityValue_RI40, transId, type, nilvalue });

					// }

				}
				// }

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}

	public String checkDoubleData(String value) {
		try {

			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0.0" : value;

			if (value.equals("NIL")) {
				value = "-1";
			}
		} catch (Exception e) {

			return "0.0";
		}

		return value;
	}

	public double getDoubleData(String value) {
		double val = 0.0;
		try {

			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);

		} catch (Exception e) {

			return 0.0;
		}

		return val;
	}

	private String convertNullString(String value) {
		try {
			if (!value.trim().equals("null") && value != null) {
				value = value;
			} else {
				value = "";
			}
		} catch (Exception e) {
			return "";
		}
		return value;
	}

	private Double convertNullDouble(String value) {
		Double result = 0.0;
		try {
			if (!value.trim().equals("null") && value != null) {
				result = Double.parseDouble(value);
			}
		} catch (Exception e) {
			return result;
		}
		return result;
	}

	private boolean insertQuotationTotalCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId) throws Exception {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");

				double quantityValue = 0.0;
				if (!convertNullString(surName).isEmpty() && !convertNullString(surName).startsWith("OF") && !convertNullString(surName).contains("T/S THC")) {

					surchargeCode = convertNullString(surName).equals("TOTAL OF AND TRANSHIPMENT THC") ? findSurchargeCode("OF") : findSurchargeCode(convertNullString(surName));

					surName = convertNullString(surName).equals("OF AND TRANSHIPMENT THC") ? "OF" : surName;
					if (!convertNullString(surName).isEmpty() && !convertNullString(surchargeCode).isEmpty()) {

						double quantityValue_M20 = getDoubleData(String.valueOf(handMap.get("M20")).equals("NIL")?"-1":String.valueOf(handMap.get("M20")));
						double quantityValue_M40 = getDoubleData(String.valueOf(handMap.get("M40")).equals("NIL")?"-1":String.valueOf(handMap.get("M40")));
						double quantityValue_M45 = getDoubleData(String.valueOf(handMap.get("M45")).equals("NIL")?"-1":String.valueOf(handMap.get("M45")));
						double quantityValue_D20 = getDoubleData(String.valueOf(handMap.get("D20")).equals("NIL")?"-1":String.valueOf(handMap.get("D20")));
						double quantityValue_D40 = getDoubleData(String.valueOf(handMap.get("D40")).equals("NIL")?"-1":String.valueOf(handMap.get("D40")));
						double quantityValue_D45 = getDoubleData(String.valueOf(handMap.get("D45")).equals("NIL")?"-1":String.valueOf(handMap.get("D45")));

						double quantityValue_OOG20 = 0.0;
						double quantityValue_OOG40 = 0.0;
						double quantityValue_R20 = 0.0;
						double quantityValue_R40 = 0.0;
						double quantityValue_RI20 = 0.0;
						double quantityValue_RI40 = 0.0;
						/*
						 * if (surName.toUpperCase().contains("OOG")) {
						 * quantityValue_D20 = 0.0; quantityValue_D40 = 0.0;
						 * quantityValue_D45 = 0.0; quantityValue_OOG20 =
						 * (Integer) handMap.get("D20"); quantityValue_OOG40 =
						 * (Integer) handMap.get("D40"); } if
						 * (surName.toUpperCase().contains("REEFER")) {
						 * quantityValue_D20 = 0.0; quantityValue_D40 = 0.0;
						 * quantityValue_D45 = 0.0; quantityValue_R20 =
						 * (Integer) handMap.get("D20"); quantityValue_R40 =
						 * (Integer) handMap.get("D40"); }
						 * 
						 * if (surName.toUpperCase().contains("REEFER") &&
						 * surName.toUpperCase().contains("IMCO")) {
						 * quantityValue_D20 = 0.0; quantityValue_D40 = 0.0;
						 * quantityValue_D45 = 0.0; quantityValue_R20 = 0.0;
						 * quantityValue_R40 = 0.0; quantityValue_RI20 =
						 * (Integer) handMap.get("D20"); quantityValue_RI40 =
						 * (Integer) handMap.get("D40"); }
						 */
						String nilvalue = checkData(String.valueOf(handMap.get("nilvalues")));

						if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0) || (quantityValue_D40 != 0.0)
								|| (quantityValue_D45 != 0.0) || nilvalue.equals("NIL")) {

							if (nilvalue.equals("NIL")) {
								
								if( surchargeCode.equalsIgnoreCase("SC0011")   ){
									quantityValue_M20 = -999;
									quantityValue_M40 = -999;
									quantityValue_M45 = -999;
									quantityValue_D20 = -999;
									quantityValue_D40 = -999;
									quantityValue_D45 = -999;
								}else{
									quantityValue_M20 = -1;
									quantityValue_M40 = -1;
									quantityValue_M45 = -1;
									quantityValue_D20 = -1;
									quantityValue_D40 = -1;
									quantityValue_D45 = -1;
								}
								
							}
							flag = true;


							jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationChargesQuery_TOTAL_CHARGES, new Object[] { quotationNumber, qppId, surchargeCode,
									quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
									quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
									quantityValue_RI40, qppId, checkData(nilvalue) });

							/*
							 * jdbcTemplate.update(TransQuotSelQueryUtil.
							 * insertQuotationChargesQuery_TOTAL_CHARGES, new
							 * Object[] { quotationNumber, qppId, surchargeCode,
							 * quantityValue_M20, quantityValue_M40,
							 * quantityValue_M45, quantityValue_D20,
							 * quantityValue_D40, quantityValue_D45,
							 * quantityValue_OOG20, quantityValue_OOG40,
							 * quantityValue_R20, quantityValue_R40,
							 * quantityValue_RI20, quantityValue_RI40, transId,
							 * nilvalue });
							 */

						}

					}
				}

			}

			/*jdbcTemplate.update(TransQuotSelQueryUtil.INSERT_TOTAL_CHARGES_OF, new Object[] { quotationNumber, qppId });
			jdbcTemplate.update(TransQuotSelQueryUtil.INSERT_TOTAL_CHARGES_OTHER, new Object[] { quotationNumber, qppId });*/

			jdbcTemplate.queryForList(TransQuotSelQueryUtil.UPDATE_NIL_VALUE, new Object[] { quotationNumber, qppId });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}

	private void chargesInsertTrans(String quotationNumber, String surchargeCode, String containerId, double quantityValue, int qppId, int transId) {

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate
					.update(TransQuotSelQueryUtil.insertQuotationChargesQueryTrans, new Object[] { quotationNumber, qppId, containerId, surchargeCode, quantityValue, transId });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void chargesInsert(String quotationNumber, String surchargeCode, String containerId, double quantityValue, int qppId, int transId) {

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationChargesQuery, new Object[] { quotationNumber, qppId, containerId, surchargeCode, quantityValue, transId });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(TransQuotSelQueryUtil.findSurchargeCode + "where sur_name like '" + containerKey.toUpperCase() + "'");
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.findSurchargeCode + "where trim(sur_name) like trim('" + containerKey.toUpperCase()
					+ "')");

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}

	private String findAccountHead(String containerKey) {

		String surchargeCode = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.findAccountHead, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("ACCT_HEAD_CODE");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}

	@Override
	public List<TransQuotSelBean> editQuotationSummary(String quotation) {
		List<TransQuotSelBean> list = new ArrayList<>();
		TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.fetchQuotHeader, new Object[] { quotation });
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (Map row : rows) {
				lTransQuotBean.setQuotationNo(quotation);
				lTransQuotBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lTransQuotBean.setMloName(checkData((String) row.get("mlo_name")));
				lTransQuotBean.setMlo(checkData((String) row.get("mlo_code")));
				lTransQuotBean.setRemarks(checkData((String) row.get("remarks")));
				lTransQuotBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lTransQuotBean.setExchangeRate(checkData((String) row.get("RATE")));
				lTransQuotBean.setPayerName(checkData((String) row.get("payer_code")));
				lTransQuotBean.setQuotationType((checkData((String) row.get("quotation_type"))));
				lTransQuotBean.setVessel(checkData((String) row.get("Vessel")));
				lTransQuotBean.setVoyage(checkData((String) row.get("voyage")));
				lTransQuotBean.setApproveby(checkData((String) row.get("APPROVED_BY")));
				lTransQuotBean.setUpdateHistory(checkData((String) row.get("updation_history")));
				lTransQuotBean.setPhcPayer(checkData((String) row.get("phc_payer")));
				lTransQuotBean.setThcjeapayer(checkData((String) row.get("thc_jea_payer")));
				lTransQuotBean.setThcuqrpayer(checkData((String) row.get("thc_uqr_payer")));
				lTransQuotBean.setAllinrate(Boolean.valueOf(checkData(String.valueOf(row.get("all_in_rate"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setIsprivate(Boolean.valueOf(checkData(String.valueOf(row.get("is_private"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setPrmoc(Boolean.valueOf(checkData(String.valueOf(row.get("is_prmoc"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setVerify(Boolean.valueOf(checkData(String.valueOf(row.get("verify_flag"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setContainerType(checkData((String) row.get("container_type")));
				lTransQuotBean.setContainerTypeBilling(checkData((String) row.get("container_type_billing")));
				lTransQuotBean.setFiles(fetchFileName(quotation));
				lTransQuotBean.setSubslot(checkData((String) row.get("sub_slot")));
				lTransQuotBean.setTeus(checkData((String) row.get("quot_teus")));
				lTransQuotBean.setProjVolume(checkData((String) row.get("quot_proj_volume")));
				lTransQuotBean.setCustomerapprovedate(checkData((String) row.get("customerapprovedate")));
				lTransQuotBean.setTsJalAc(Boolean.valueOf(checkData(String.valueOf(row.get("t_s_jal_act"))).equals("Y") ? "true" : "false"));
				

				if((checkData(lTransQuotBean.getApproveby()).isEmpty() || checkData(lTransQuotBean.getApproveby()).equals("N")) && lTransQuotBean.isVerify() && !lTransQuotBean.getQuotationType().equals("TENDER") && !userId.equals("E276") && !userId.equals("E046")){
					lTransQuotBean.setApproveby("Y");
				}else if((checkData(lTransQuotBean.getApproveby()).isEmpty() || checkData(lTransQuotBean.getApproveby()).equals("N")) && lTransQuotBean.isVerify() && lTransQuotBean.getQuotationType().equals("TENDER")){
					lTransQuotBean.setApproveby("Y");
				}
					
				
			}
			editQuotationDetails(quotation, lTransQuotBean);
			list.add(lTransQuotBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	private List<QuotationFileBean> fetchFileName(String quotationNo) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String filepath = ConfigurationProps.quotationFilesPath + "/" + quotationNo;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath("/MARSALINER/"+filepath);
						bean.setQuotation(quotationNo);
						quotCharges.add(bean);

					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	public String checkInvoiceGenerated(String quotation, TransQuotSelBean lTransQuotBean) {
		String approvedby = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.checkingquots, new Object[] { quotation, lTransQuotBean.getPol(), lTransQuotBean.getPod() });
		for (Map row : rows) {
			approvedby = checkData(String.valueOf(row.get("quotation_no")));
			lTransQuotBean.setInvoiceDt(String.valueOf(row.get("invoicedt")));

		}

		return approvedby;
	}

	@Override
	public List<TransQuotSelBean> saveAsQuotSummary(String quotation) {
		List<TransQuotSelBean> list = new ArrayList<>();
		TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {
				lTransQuotBean.setQuotationNo(quotation);
				lTransQuotBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lTransQuotBean.setMloName(checkData((String) row.get("mlo_name")));
				lTransQuotBean.setMlo(checkData((String) row.get("mlo_code")));
				lTransQuotBean.setRemarks(checkData((String) row.get("remarks")));
				lTransQuotBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lTransQuotBean.setExchangeRate(checkData((String) row.get("RATE")));
				lTransQuotBean.setPayerName(checkData((String) row.get("payer_code")));
				lTransQuotBean.setQuotationType((checkData((String) row.get("quotation_type"))));
				lTransQuotBean.setVessel(checkData((String) row.get("Vessel")));
				lTransQuotBean.setVoyage(checkData((String) row.get("voyage")));
				lTransQuotBean.setApproveby(checkData((String) row.get("APPROVED_BY")));
				lTransQuotBean.setUpdateHistory(checkData((String) row.get("updation_history")));
				lTransQuotBean.setPhcPayer(checkData((String) row.get("phc_payer")));
				lTransQuotBean.setThcjeapayer(checkData((String) row.get("thc_jea_payer")));
				lTransQuotBean.setThcuqrpayer(checkData((String) row.get("thc_uqr_payer")));
				lTransQuotBean.setAllinrate(Boolean.valueOf(checkData(String.valueOf(row.get("all_in_rate"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setIsprivate(Boolean.valueOf(checkData(String.valueOf(row.get("is_private"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setPrmoc(Boolean.valueOf(checkData(String.valueOf(row.get("is_prmoc"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setFiles(fetchFileName(quotation));
				lTransQuotBean.setContainerType(checkData((String) row.get("container_type")));
				lTransQuotBean.setContainerTypeBilling(checkData((String) row.get("container_type_billing")));
				lTransQuotBean.setSubslot(checkData((String) row.get("sub_slot")));
				lTransQuotBean.setTeus(checkData((String) row.get("quot_teus")));
				lTransQuotBean.setProjVolume(checkData((String) row.get("quot_proj_volume")));
				lTransQuotBean.setTsJalAc(Boolean.valueOf(checkData(String.valueOf(row.get("t_s_jal_act"))).equals("Y") ? "true" : "false"));
			}
			saveAsQuotationDetails(quotation, lTransQuotBean);
			list.add(lTransQuotBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	public void saveAsQuotationDetails(String quotation, TransQuotSelBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TransQuotSelBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.fetchPortPairView + " order by a.qpp_id", new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
				lTransQuotBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lTransQuotBean.setPod(checkData((String) row.get("pod")));
				lTransQuotBean.setPol(checkData((String) row.get("pol")));
				lTransQuotBean.setValidFrom(checkData((String) row.get("validfrom")));
				lTransQuotBean.setValidTill(checkData((String) row.get("validtill")));
				lTransQuotBean.setActive(checkData((String) row.get("active")));
				lTransQuotBean.setSectorCode(checkData((String) row.get("sector")));
				lTransQuotBean.setSectorName(checkData((String) row.get("sector_name")));
				lTransQuotBean.setTermsofshipment(checkData((String) row.get("terms_of_shipment")));
				lTransQuotBean.setQty1(getDoubleData(String.valueOf(row.get("lumpsum_qty1"))));
				lTransQuotBean.setRate1(getDoubleData(String.valueOf(row.get("lumpsum_rate1"))));
				lTransQuotBean.setQty2(getDoubleData(String.valueOf(row.get("lumpsum_qty2"))));
				lTransQuotBean.setRate2(getDoubleData(String.valueOf(row.get("lumpsum_rate2"))));
				lTransQuotBean.setQty3(getDoubleData(String.valueOf(row.get("lumpsum_qty3"))));
				lTransQuotBean.setRate3(getDoubleData(String.valueOf(row.get("lumpsum_rate3"))));
				lTransQuotBean.setPricingremarks(checkData(String.valueOf(row.get("pricing_remarks"))));
				lTransQuotBean.setTremarks(checkData(String.valueOf(row.get("tremarks"))));
				ArrayList pot = getQuotationPot(quotation, lTransQuotBean);
				ArrayList service = getQuotationService(quotation, lTransQuotBean);
				ArrayList hadson = new ArrayList();

				ArrayList hanson = editCharges(quotation, lTransQuotBean, i, pot);
				lTransQuotBean.setServiceList(service);
				lTransQuotBean.setPotList(pot);
				lTransQuotBean.setHandson(hanson);

				list.add(lTransQuotBean);
				TransQuotSelBean be = new TransQuotSelBean();
				be.setChargesDetails(list);
				ArrayList<TransQuotSelBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public String checkData(String value) {
		try {
			value = value == null || value == "null" || value.isEmpty() ? "" : value;
		} catch (Exception e) {
			return "";
		}

		return value;
	}

	public void editQuotationDetails(String quotation, TransQuotSelBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TransQuotSelBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.fetchPortPairView + " and active ='Y' order by a.qpp_id", new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
				lTransQuotBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lTransQuotBean.setPod(checkData((String) row.get("pod")));
				lTransQuotBean.setPol(checkData((String) row.get("pol")));
				lTransQuotBean.setValidFrom(checkData((String) row.get("validfrom")));
				lTransQuotBean.setValidTill(checkData((String) row.get("validtill")));
				lTransQuotBean.setActive(checkData((String) row.get("active")));
				lTransQuotBean.setSectorCode(checkData((String) row.get("sector")));
				lTransQuotBean.setSectorName(checkData((String) row.get("sector_name")));
				lTransQuotBean.setTermsofshipment(checkData((String) row.get("terms_of_shipment")));
				lTransQuotBean.setQty1(getDoubleData(String.valueOf(row.get("lumpsum_qty1"))));
				lTransQuotBean.setRate1(getDoubleData(String.valueOf(row.get("lumpsum_rate1"))));
				lTransQuotBean.setQty2(getDoubleData(String.valueOf(row.get("lumpsum_qty2"))));
				lTransQuotBean.setRate2(getDoubleData(String.valueOf(row.get("lumpsum_rate2"))));
				lTransQuotBean.setQty3(getDoubleData(String.valueOf(row.get("lumpsum_qty3"))));
				lTransQuotBean.setRate3(getDoubleData(String.valueOf(row.get("lumpsum_rate3"))));
				lTransQuotBean.setPricingremarks(checkData(String.valueOf(row.get("pricing_remarks"))));
				lTransQuotBean.setTremarks(checkData(String.valueOf(row.get("tremarks"))));
				ArrayList pot = getQuotationPot(quotation, lTransQuotBean);
				ArrayList service = getQuotationService(quotation, lTransQuotBean);
				ArrayList hadson = new ArrayList();
				checkInvoiceGenerated(quotation, lTransQuotBean);
				ArrayList hanson = editCharges(quotation, lTransQuotBean, i, pot);
				lTransQuotBean.setServiceList(service);
				lTransQuotBean.setPotList(pot);
				lTransQuotBean.setHandson(hanson);

				list.add(lTransQuotBean);
				TransQuotSelBean be = new TransQuotSelBean();
				be.setChargesDetails(list);
				ArrayList<TransQuotSelBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	private ArrayList editCharges(String quotation, TransQuotSelBean lTransQuotBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		HashMap map = new HashMap();

		ArrayList list = editQuotationHandSon(quotation, lTransQuotBean, 1);
		map.put("handson0" + chargedet, list);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			list = editQuotationHandSon(quotation, lTransQuotBean, i + 2);
			map.put("handson" + j + chargedet, list);
		}

		list = getQuotationHandSon(quotation, lTransQuotBean);
		map.put("handsonresult" + chargedet, list);
		result.add(map);
		return result;

	}

	private ArrayList quotationsumCharges(String quotation, TransQuotSelBean lTransQuotBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		HashMap map = new HashMap();

		ArrayList list = getQuotationHandSon(quotation, lTransQuotBean);
		map.put("handsonresult" + chargedet, list);
		result.add(list);

		list = viewQuotationHandSon(quotation, lTransQuotBean, 1);
		// map.put("handson0" + chargedet, list);

		result.add(list);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			list = viewQuotationHandSon(quotation, lTransQuotBean, i + 2);
			map.put("handson" + j + chargedet, list);
			result.add(list);
		}

		return result;

	}

	private ArrayList headingCharges(String quotation, TransQuotSelBean lTransQuotBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		String head = lTransQuotBean.getPol();
		result.add("TOTAL");
		if (pot.size() == 0) {
			head = lTransQuotBean.getPol() + "-" + lTransQuotBean.getPod();
		} else {
			HashMap map = (HashMap) pot.get(0);
			head = lTransQuotBean.getPol() + "-" + map.get("pot");
		}

		result.add(head);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			if (i == pot.size() - 1) {
				HashMap map = (HashMap) pot.get(i);
				head = map.get("pot") + "-" + lTransQuotBean.getPod();
			} else {
				HashMap map1 = (HashMap) pot.get(j - 1);
				HashMap map2 = (HashMap) pot.get(j);
				head = map1.get("pot") + "-" + map2.get("pot");
			}

			result.add(head);
		}

		return result;

	}

	@Override
	public List<TransQuotSelBean> getQuotationSummary(String quotation) {
		List<TransQuotSelBean> list = new ArrayList<>();
		TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {
				lTransQuotBean.setQuotationNo(quotation);
				lTransQuotBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lTransQuotBean.setMloCode(checkData((String) row.get("mlo_name")));
				lTransQuotBean.setRemarks(checkData((String) row.get("remarks")) + checkData((String) row.get("updation_history")));
				lTransQuotBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lTransQuotBean.setExchangeRate(checkData((String) row.get("RATE")));
				lTransQuotBean.setPayerCode(checkData((String) row.get("payer")));
				lTransQuotBean.setQuotationType((checkData((String) row.get("quotation_type"))));
				lTransQuotBean.setVessel(checkData((String) row.get("Vessel")));
				lTransQuotBean.setVoyage(checkData((String) row.get("voyage")));
				lTransQuotBean.setPayerAddress(checkData((String) row.get("payeraddress")));
				lTransQuotBean.setMloAddress(checkData((String) row.get("mloaddress")));
				lTransQuotBean.setOldQuotation(checkData((String) row.get("old_quotation_no")));
				lTransQuotBean.setMlo(checkData(String.valueOf(row.get("mlo_code"))));
				lTransQuotBean.setCreatedby(checkData((String) row.get("CREATED_BY")));
				lTransQuotBean.setCreateddt(checkData((String) row.get("CREATED_DT")));
				if (!lTransQuotBean.getOldQuotation().isEmpty()) {
					lTransQuotBean.setCreatedby(checkData((String) row.get("ratereq_create_by")).isEmpty() ? checkData((String) row.get("CREATED_BY")) : checkData((String) row
							.get("ratereq_create_by")));
					lTransQuotBean.setCreateddt(checkData((String) row.get("ratereq_create_dt")).isEmpty() ? checkData((String) row.get("CREATED_DT")) : checkData((String) row
							.get("ratereq_create_dt")));
					lTransQuotBean.setApprovedby(checkData((String) row.get("CREATED_BY")));
					lTransQuotBean.setApproveDate(checkData((String) row.get("CREATED_DT")));
				}
				lTransQuotBean.setModifiedby(checkData((String) row.get("MODIFIED_BY")));
				lTransQuotBean.setModifieddt(checkData((String) row.get("MODIFIED_DT")));
				lTransQuotBean.setAllinrate(Boolean.valueOf(checkData(String.valueOf(row.get("all_in_rate"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setIsprivate(Boolean.valueOf(checkData(String.valueOf(row.get("is_private"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setPrmoc(Boolean.valueOf(checkData(String.valueOf(row.get("is_prmoc"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setVerify(Boolean.valueOf(checkData(String.valueOf(row.get("verify_flag"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setPhcPayer(checkData((String) row.get("phcpayername")));
				lTransQuotBean.setFiles(fetchFileName(quotation));
				lTransQuotBean.setContainerType(checkData((String) row.get("container_type")));
				lTransQuotBean.setContainerTypeBilling(checkData((String) row.get("container_type_billing")));
				lTransQuotBean.setTendershare(checkData((String) row.get("tendershare")));
				lTransQuotBean.setSubslot(checkData((String) row.get("sub_slot")));
				lTransQuotBean.setSlotname(checkData((String) row.get("slotname")));
				lTransQuotBean.setCustomerapprovedate(checkData((String) row.get("customerapprovedate")));
				lTransQuotBean.setTeus(checkData((String) row.get("quot_teus")));
				lTransQuotBean.setProjVolume(checkData((String) row.get("quot_proj_volume")));
				lTransQuotBean.setTsJalAc(Boolean.valueOf(checkData(String.valueOf(row.get("t_s_jal_act"))).equals("Y") ? "true" : "false"));
			}
			getQuotationDetails(quotation, lTransQuotBean);
			list.add(lTransQuotBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	public void getQuotationDetails(String quotation, TransQuotSelBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TransQuotSelBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.fetchPortPairView + "  order by a.qpp_id", new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
				lTransQuotBean.setVessel(bean.getVessel());
				lTransQuotBean.setVoyage(bean.getVoyage());
				lTransQuotBean.setMloCode(bean.getMlo());
				lTransQuotBean.setQuotationType(bean.getQuotationType());
				lTransQuotBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lTransQuotBean.setPod(checkData((String) row.get("pod")));
				lTransQuotBean.setPol(checkData((String) row.get("pol")));
				lTransQuotBean.setValidFrom(checkData((String) row.get("validfrom")));
				lTransQuotBean.setValidTill(checkData((String) row.get("validtill")));
				lTransQuotBean.setActive(checkData((String) row.get("active")));
				lTransQuotBean.setTermsofshipment(checkData((String) row.get("terms_of_shipment")));
				lTransQuotBean.setQty1(getDoubleData(String.valueOf(row.get("lumpsum_qty1"))));
				lTransQuotBean.setRate1(getDoubleData(String.valueOf(row.get("lumpsum_rate1"))));
				lTransQuotBean.setQty2(getDoubleData(String.valueOf(row.get("lumpsum_qty2"))));
				lTransQuotBean.setRate2(getDoubleData(String.valueOf(row.get("lumpsum_rate2"))));
				lTransQuotBean.setQty3(getDoubleData(String.valueOf(row.get("lumpsum_qty3"))));
				lTransQuotBean.setRate3(getDoubleData(String.valueOf(row.get("lumpsum_rate3"))));
				lTransQuotBean.setPricingremarks(checkData(String.valueOf(row.get("pricing_remarks"))));
				lTransQuotBean.setTremarks(checkData(String.valueOf(row.get("tremarks"))));
				ArrayList pot = getQuotationPot(quotation, lTransQuotBean);

				ArrayList hanson = quotationsumCharges(quotation, lTransQuotBean, i, pot);

				ArrayList head = headingCharges(quotation, lTransQuotBean, i, pot);
				lTransQuotBean.setPotList(pot);
				lTransQuotBean.setHandson(hanson);

				List jvhanson = getJVQuotation(lTransQuotBean,pot);
				lTransQuotBean.setJvQuot(jvhanson);
				
				lTransQuotBean.setHeading(head);

				list.add(lTransQuotBean);
				TransQuotSelBean be = new TransQuotSelBean();
				be.setChargesDetails(list);
				ArrayList<TransQuotSelBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	
	public List getJVQuotation(TransQuotSelBean bean,ArrayList pot) {
		
		String pot1 = "";  // (String) map1.get("pot");
		String pot2 ="";
		String pot3 ="";
		String pot4 ="";
		
		for(int i=0;i<pot.size();i++) {
			if(i==0) {
				HashMap map1 = (HashMap) pot.get(i);
				pot1 = (String) map1.get("pot");
				
			}if(i==1) {
				HashMap map2 = (HashMap) pot.get(i);
				pot2 = (String) map2.get("pot");
				
			}if(i==2) {
				HashMap map3 = (HashMap) pot.get(i);
				pot3 = (String) map3.get("pot");
			}if(i==3) {
				HashMap map4 = (HashMap) pot.get(i);
				pot4 = (String) map4.get("pot");
				
			}
		}
				
	
		
		List list = new ArrayList();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.get_TS_JV,
					new Object[] { bean.getPol(), bean.getPod(), pot1, pot2, pot3, pot4, bean.getMloCode(),bean.getValidFrom(),bean.getValidTill(), bean.getPol(), bean.getPod(), pot1, pot2, pot3, pot4, bean.getMloCode(),bean.getValidFrom(),bean.getValidTill() });
			if(bean.getQuotationType().equals("ONEOFF")){
				rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.get_TS_JV_oneoff,
						new Object[] { bean.getPol(), bean.getPod(), pot1, pot2, pot3, pot4, bean.getMloCode(),bean.getValidFrom(),bean.getValidTill(), bean.getVessel(), bean.getVoyage(), bean.getPol(), bean.getPod(), pot1, pot2, pot3, pot4, bean.getMloCode(),bean.getValidFrom(),bean.getValidTill(), bean.getVessel(), bean.getVoyage() });
			}
			 
			for (Map row : rows) {

				HashMap map = new HashMap();
				String surname = (String) row.get("sur_name");
				map.put("Type", row.get("sur_name"));
				map.put("TARIFF", row.get("JV_TARIFF_NO"));
				map.put("M20", row.get("M20"));
				map.put("M40", row.get("M40"));
				map.put("M45", row.get("M45"));
				map.put("D45", row.get("D45"));
				map.put("D20", row.get("D20"));
				map.put("D40", row.get("D40"));

				list.add(map);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return list;
	}

	public ArrayList getQuotationPot(String quotation, TransQuotSelBean lTransQuotBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList pot = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.quotationPot, new Object[] { quotation, lTransQuotBean.getQpp_id() });
			for (Map row : rows) {
				HashMap map = new HashMap();
				map.put("pot", row.get("POT"));
				pot.add(map);
			}
		} catch (Exception e) {

			e.printStackTrace();
		}
		return pot;
	}

	public ArrayList getQuotationService(String quotation, TransQuotSelBean lTransQuotBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList service = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GetServiceQuotation, new Object[] { quotation, lTransQuotBean.getQpp_id() });
			for (Map row : rows) {
				HashMap map=new HashMap();
				map.put("service",row.get("service"));
				map.put("approve",row.get("approved"));
				map.put("userid",row.get("approved_by"));
				service.add(map);
			}
		} catch (Exception e) {

			e.printStackTrace();
		}
		return service;
	}

	public ArrayList editQuotationHandSon(String quotation, TransQuotSelBean lTransQuotBean, int transId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";
			HashMap map = new HashMap();
			if (lTransQuotBean.getTermsofshipment().equals("FIFO")) {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_CHARGES_SUR,
						new Object[] { quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation,
								lTransQuotBean.getQpp_id(), String.valueOf(transId) });
				for (Map row : rows1) {
					map = new HashMap();
					if (checkData((String) row.get("NIL_VAL")).equals("NIL")) {
						map.put("Type", row.get("sur_name"));
						map.put("M20", 0);
						map.put("M40", 0);
						map.put("M45", 0);
						map.put("D45", 0);
						map.put("D20", 0);
						map.put("D40", 0);
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					} else {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", row.get("M20"));
						map.put("M40", row.get("M40"));
						map.put("M45", row.get("M45"));
						map.put("D45", row.get("D45"));
						map.put("D20", row.get("D20"));
						map.put("D40", row.get("D40"));
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}

					hanson.add(map);
				}
			} else {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_CHARGES_FICY,
						new Object[] { quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation,
								lTransQuotBean.getQpp_id(), String.valueOf(transId) });
				for (Map row : rows1) {
					map = new HashMap();
					if (checkData((String) row.get("NIL_VAL")).equals("NIL")) {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", 0);
						map.put("M40", 0);
						map.put("M45", 0);
						map.put("D45", 0);
						map.put("D20", 0);
						map.put("D40", 0);
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					} else {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", row.get("M20"));
						map.put("M40", row.get("M40"));
						map.put("M45", row.get("M45"));
						map.put("D45", row.get("D45"));
						map.put("D20", row.get("D20"));
						map.put("D40", row.get("D40"));
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}

					hanson.add(map);
				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	public ArrayList viewQuotationHandSon(String quotation, TransQuotSelBean lTransQuotBean, int transId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";
			HashMap map = new HashMap();
			if (lTransQuotBean.getTermsofshipment().equals("FIFO")) {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_CHARGES_SUR,
						new Object[] { quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation,
								lTransQuotBean.getQpp_id(), String.valueOf(transId) });
				for (Map row : rows1) {
					map = new HashMap();

					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					} else {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", row.get("M20"));
						map.put("M40", row.get("M40"));
						map.put("M45", row.get("M45"));
						map.put("D45", row.get("D45"));
						map.put("D20", row.get("D20"));
						map.put("D40", row.get("D40"));
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}
					hanson.add(map);
				}
			} else {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_CHARGES_FICY,
						new Object[] { quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation,
								lTransQuotBean.getQpp_id(), String.valueOf(transId) });
				for (Map row : rows1) {
					map = new HashMap();
					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					} else {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", row.get("M20"));
						map.put("M40", row.get("M40"));
						map.put("M45", row.get("M45"));
						map.put("D45", row.get("D45"));
						map.put("D20", row.get("D20"));
						map.put("D40", row.get("D40"));
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}
					hanson.add(map);
				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	public ArrayList getQuotationHandSon(String quotation, TransQuotSelBean lTransQuotBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			List<Map<String, Object>> crows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.quotationChargesQuery, new Object[] { quotation, lTransQuotBean.getQpp_id() });
			for (Map row : crows) {
				HashMap map = new HashMap();

				map = new HashMap();
				surname = (String) row.get("sur_name");
				if (checkData(String.valueOf(row.get("sur_name"))).equals("OF")) {
					surname = "TOTAL T/S THC AND OF";

					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {
						map.put("Type", surname);
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));

					} else {
						map.put("Type", surname);
						map.put("M20", convertNullDouble(String.valueOf(row.get("M20"))));
						map.put("M40", convertNullDouble(String.valueOf(row.get("M40"))));
						map.put("M45", convertNullDouble(String.valueOf(row.get("M45"))));
						map.put("D45", convertNullDouble(String.valueOf(row.get("D45"))));
						map.put("D20", convertNullDouble(String.valueOf(row.get("D20"))));
						map.put("D40", convertNullDouble(String.valueOf(row.get("D40"))));
						map.put("nilvalues", checkData(String.valueOf(row.get("NIL_VAL"))));
					}
					hanson.add(map);

				} else {

					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {

						map.put("Type", surname);
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					} else {

						map.put("Type", surname);
						map.put("M20", convertNullDouble(String.valueOf(row.get("M20"))));
						map.put("M40", convertNullDouble(String.valueOf(row.get("M40"))));
						map.put("M45", convertNullDouble(String.valueOf(row.get("M45"))));
						map.put("D45", convertNullDouble(String.valueOf(row.get("D45"))));
						map.put("D20", convertNullDouble(String.valueOf(row.get("D20"))));
						map.put("D40", convertNullDouble(String.valueOf(row.get("D40"))));
						map.put("nilvalues", checkData(String.valueOf(row.get("NIL_VAL"))));
					}
					hanson.add(map);

				}

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	private HashMap fetchCharges(String quotationNo) {

		HashMap quotCharges = new HashMap();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.quotationChargesQuery, new Object[] { quotationNo });
			for (Map row : rows) {

				quotCharges.put(((String) row.get("chargekey")).trim(), (Integer.parseInt(String.valueOf(row.get("value")).trim())));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	private HashMap fetchEditCharges(String quotationNo) {

		HashMap quotCharges = new HashMap();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.editquotationChargesQuery, new Object[] { quotationNo });
			for (Map row : rows) {

				quotCharges.put(((String) row.get("chargekey")).trim(), (Integer.parseInt(String.valueOf(row.get("value")).trim())));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	private HashMap fetchChargesTran(String quotationNo) {

		HashMap quotCharges = new HashMap();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.quotationChargesTranQuery, new Object[] { quotationNo });
			for (Map row : rows) {

				quotCharges.put(((String) row.get("chargekey")).trim(), (Integer.parseInt(String.valueOf(row.get("value")).trim())));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	@Override
	public void deleteQuotation(String quotation, String qppid) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
		List<TransQuotSelBean> newlistport = editQuotationSummary(quotation);

		String newjson = new Gson().toJson(newlistport);

		lTransQuotBean.setTsData(newjson);

		UserLog userLog = userlogDao.userLogForDelete(lTransQuotBean, quotation, userId);
		auditLogDao.auditLogForDelete(lTransQuotBean, userLog, quotation);

		// jdbcTemplate.update(TransQuotSelQueryUtil.deleteQuotation, new
		// Object[] { userId,quotation });

		jdbcTemplate.update(TransQuotSelQueryUtil.deleteQuotation_port_pair, new Object[] { userId, quotation, Integer.parseInt(qppid) });
		
		String forCrr = jdbcTemplate.queryForObject(QuotationQueryUtil.old_Quot, String.class,quotation);
		Integer count = jdbcTemplate.queryForObject(QuotationQueryUtil.checkPrsnc_crr, Integer.class,forCrr);
		if(count!=0){
			jdbcTemplate.update(QuotationQueryUtil.CRR_inactive, new Object[] { forCrr });			
		}

	}

	private void blockOldQuotation(String valid_from, String remarks, String shipment, String pol, String pod, String shipperId, String mlo, String quotationType,
			String quotationno, String vessel, String voyage, String validfrom, String validtill, String pot1, String pot2, String pot3, boolean isprmoc) {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String strDate = sm.format(new Date());
			remarks = " <> M.D:" + strDate + " M.B:" + userId + " Auto Deactivated";
			String wherecondition = "";
			if (quotationType.equals("ONEOFF")) {
				wherecondition = " AND quotation.voyage='" + voyage + "'";
			} else if (!quotationType.equals("ONGOING")) {
				wherecondition = " AND quotation_port_pair.terms_of_shipment='" + shipment + "'";
			}
			String subValidTo = null, subValidFrom = null;
			if (!checkData(validfrom).isEmpty()) {
				subValidFrom = validfrom;
			}
			if (!checkData(validfrom).isEmpty()) {
				subValidTo = validtill;
			}
			String prmoc = isprmoc ? "Y" : "N";
			if (!checkData(pot1).isEmpty()) {
				wherecondition = wherecondition + " AND quotation_port_pair.pot='" + pot1 + "'";
			}
			if (!checkData(pot2).isEmpty()) {
				wherecondition = wherecondition + " AND quotation_port_pair.pot_2='" + pot2 + "'";
			}
			if (!checkData(pot3).isEmpty()) {
				wherecondition = wherecondition + " AND quotation_port_pair.pot_3='" + pot3 + "'";
			}

			wherecondition = wherecondition + ") ";

			jdbcTemplate.update(TransQuotSelQueryUtil.UPDATE_PREVIOUS_QUOTATION + wherecondition, new Object[] { quotationno, remarks, pol, pod, shipperId, mlo, quotationType,
					quotationno, subValidFrom, subValidTo, prmoc });

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public String sinOldQuotation(String valid_from, String remarks, String shipment, String pol, String pod, String shipperId, String mlo, String quotationType,
			String quotationno, String vessel, String voyage, String validfrom, String validtill, String pot1, String pot2, String pot3, boolean isprmoc) {
		String result = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String strDate = sm.format(new Date());
			remarks = " <> M.D:" + strDate + " M.B:" + userId + " Auto Deactivated";
			String wherecondition = "";
			if (quotationType.equals("ONEOFF")) {
				wherecondition = " AND quotation.voyage='" + voyage + "'";
			} else if (!quotationType.equals("ONGOING")) {
				wherecondition = " AND quotation_port_pair.terms_of_shipment='" + shipment + "'";
			}
			String subValidTo = null, subValidFrom = null;
			if (!checkData(validfrom).isEmpty()) {
				subValidFrom = validfrom;
			}
			if (!checkData(validfrom).isEmpty()) {
				subValidTo = validtill;
			}
			String prmoc = isprmoc ? "Y" : "N";
			if (!checkData(pot1).isEmpty()) {
				wherecondition = wherecondition + " AND quotation_port_pair.pot='" + pot1 + "'";
			}
			if (!checkData(pot2).isEmpty()) {
				wherecondition = wherecondition + " AND quotation_port_pair.pot_2='" + pot2 + "'";
			}
			if (!checkData(pot3).isEmpty()) {
				wherecondition = wherecondition + " AND quotation_port_pair.pot_3='" + pot3 + "'";
			}
			if (!checkData(quotationno).isEmpty()) {
				wherecondition = wherecondition + " and quotation.quotation_no <> '" + quotationno + "'";
			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_PREVIOUS_QUOTATION + wherecondition, new Object[] { pol, pod, shipperId, mlo,
					quotationType, subValidFrom, subValidTo, prmoc });
			if (rows.size() > 0) {
				for (Map row : rows) {
					result = row.get("quotation_no") + " Valid Quotation is Available for ( Valid From: " + row.get("valid_from") + "- Valid Till:" + row.get("valid_till")
							+ ") for customer " + row.get("customer") + " .Kindly amend validity date for or deactivate this quotation";
				}
			} else {
				result = "";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<TransQuotSelBean> selectQuoation(TransQuotSelBean quotationBean) {
		List<TransQuotSelBean> lQuotationBean = new ArrayList<>();
		try {

			String mloshtname = checkData(quotationBean.getMloshtname());
			String pod = checkData(quotationBean.getPod());
			String pol = checkData(quotationBean.getPol());
			String validTo = checkData(quotationBean.getValidTo());
			String payer = checkData(quotationBean.getPayerCode());
			String service = checkData(quotationBean.getSector());
			String typeupdate = checkData(quotationBean.getTypeupdate());
			String podiso = checkData(quotationBean.getPodiso());
			String poliso = checkData(quotationBean.getPoliso());
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location = "";
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(QuotationQueryUtil.GET_EMP_LOCATION, new Object[] { userId });

			for (Map row : rows1) {
				location = checkData(String.valueOf(row.get("company_code"))).trim();
			}
			String query =

			"select * from (SELECT DISTINCT "
					+ "( select to_char(max(invoice_dt),'dd/mm/yyyy') invoicedt  from QuotwithInvoiceMatch where quotation_no=QPP.quotation_no AND POL=qpp.pol AND POD=qpp.pod  group by quotation_no limit 1) approveby ,BA.MLO_SHORT_NAME mloName,QPP.SECTOR sectorname,QPP.POL,QPP.POD,Q.MLO_ID,"
					+ " Q.QUOTATION_NO quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt,QPP.QPP_ID,Q.shipper_id,pa.payer_short_name,"
					+ " q.CREATED_DT,"
					+ "COALESCE(substr(Q.remarks,0,(case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')=0 THEN length(Q.remarks) ELSE strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')-1 END)),'') remarks,"
					+ "  (case WHEN  strpos(substr(Q.remarks, 1),'<>') =0 or "
					+ " Q.remarks is null THEN '' ELSE substr(Q.remarks,strpos(substr(Q.remarks, 1),'<>') ) END) updation_history, "
					+ "TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom," + "TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill "
					+ ",QPP.VALID_TILL FROM QUOTATION Q,MLO_MASTER BA,payer_master pa, " + " QUOTATION_PORT_PAIR QPP WHERE " + "Q.ACTIVE='Y' and Qpp.ACTIVE='Y'"
					+ "and Q.MLO_ID=BA.MLO_CODE AND  pa.payer_code= Q.shipper_id and " + "Q.QUOTATION_NO=QPP.QUOTATION_NO  and Q.QUOTATION_NO like '%QT%' ";
			// /and (Q.approved_by is null or Q.approved_by='')
			if (!location.equalsIgnoreCase("C0001")) {
				query = query + " AND q.created_by in (select emp_id from employee_master where company_code ='" + location + "')";
				query = query + " AND q.quotation_type not in ('TENDER','ONEOFF')";
			}
			if (!userId.equalsIgnoreCase("M001") && !userId.equalsIgnoreCase("E002") && !userId.equalsIgnoreCase("E427") && !userId.equalsIgnoreCase("E046")) {

				query = query + " and (is_private is null or is_private ='' or is_private ='N')";

			}
			if(!userId.equalsIgnoreCase("E276") && 
					!userId.equalsIgnoreCase("E046") && location.equalsIgnoreCase("C0001")){
				query = query + " and Q.QUOTATION_TYPE not in  ('TENDER') ";
			}
			 
			if (!pol.isEmpty()) {
				query = query + " AND QPP.POL  in ('" + pol + "') ";
			}

			if (!pod.isEmpty()) {
				query = query + " AND QPP.POD  in ('" + pod + "') ";
			}
			if (!poliso.isEmpty()) {
				query = query + " AND get_port_iso(QPP.POL)  in ('" + poliso + "' )";
			}

			if (!podiso.isEmpty()) {
				query = query + " AND get_port_iso(QPP.POD) in ('" + podiso + "') ";
			}

			if (!mloshtname.isEmpty()) {
				query = query + " AND upper(Q.MLO_ID) LIKE  '" + mloshtname.toUpperCase() + "'";

			}
			if (!validTo.isEmpty()) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			} else {
				query = query + " and qpp.VALID_TILL>= now()";
			}
			if (!payer.isEmpty()) {
				query = query + " and upper(Q.shipper_id)  LIKE  '%" + payer + "%'";
			}
			if (!service.isEmpty()) {
				query = query + " and upper(QPP.SECTOR)  LIKE  '%" + service + "%'";
			}
			query = query + " ) a order by VALID_TILL desc";
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			String sCurrentdate = sdf.format(new Date());
			System.out.println("query--" + query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] {});
			for (Map row : rows) {
				TransQuotSelBean bean = new TransQuotSelBean();
				bean.setQuotationNo(checkData(String.valueOf(row.get("quotationNo"))));
				bean.setMloName(checkData(String.valueOf(row.get("mloName"))));
				bean.setMloCode(checkData(String.valueOf(row.get("MLO_ID"))));
				bean.setPayername(checkData(String.valueOf(row.get("payer_short_name"))));
				bean.setSectorName(checkData(String.valueOf(row.get("sectorname"))));
				bean.setPol(checkData(String.valueOf(row.get("pol"))));
				bean.setPod(checkData(String.valueOf(row.get("pod"))));
				bean.setValidFrom(checkData(String.valueOf(row.get("validFrom"))));
				bean.setValidTill(checkData(String.valueOf(row.get("validTill"))));
				bean.setQpp_id(Integer.parseInt(String.valueOf(row.get("QPP_ID"))));
				bean.setStartDate(checkData(String.valueOf(row.get("currentdate"))));
				bean.setEndDate(sCurrentdate);
				bean.setRemarks(checkData(String.valueOf(row.get("remarks"))));
				bean.setUpdateHistory(checkData(String.valueOf(row.get("updation_history"))));
				bean.setInvoiceDt(checkData(String.valueOf(row.get("approveby"))));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}

	@Override
	public String getCustomerEmail(String mlocode) {
		String approvedby = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.CUSTOMER_EMAIL, new Object[] { mlocode });
		for (Map row : rows) {
			approvedby = checkData(String.valueOf(row.get("MLO_FINANCE_EMAIL")));
		}

		return approvedby;
	}

	@Override
	public List getPortIsoCode() {
		List lTransQuotBean = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = null;
			if (userDetails.getUserId().equalsIgnoreCase("E824")) {
				 rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.ports_iso_malaysia);
			} else {
				 rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.ports_iso);
			}
			for (Map row : rows) {
				TransQuotSelBean bean = new TransQuotSelBean();
				bean.setId((String) row.get("port_iso_code"));
				bean.setText((String) row.get("port_iso_code"));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	public String rateQuotComSin(String quotation) {
		String html = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransQuotSelQueryUtil.QUOTATION_PORTS, new Object[] { quotation });
			for (Map row1 : rows1) {
				String ports = checkData(String.valueOf(row1.get("ports")));
				int  qpp_id=Integer.parseInt(String.valueOf(row1.get("qpp_id")));
				String ports_rotation = checkData(String.valueOf(row1.get("ports_rotation")));
				String Fp[] = ports.split(",");
				for (int f = 0; f < Fp.length; f++) {
					String Sp[] = Fp[f].split("-");
  				    int i=f+1;
						List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.RATE_QUOT_COMP_SIN, new Object[] { quotation,Sp[0],Sp[1],qpp_id,i });
						for (Map row : rows) {
							if (!checkData(String.valueOf(row.get("D20_com"))).isEmpty() || !checkData(String.valueOf(row.get("D40_com"))).isEmpty()
									|| !checkData(String.valueOf(row.get("D45_com"))).isEmpty() || !checkData(String.valueOf(row.get("M20_com"))).isEmpty()
									|| !checkData(String.valueOf(row.get("M40_com"))).isEmpty() || !checkData(String.valueOf(row.get("M45_com"))).isEmpty()) {
								html = html + "<tbody  style=\"border: 1px solid black;\"><tr>";
								html = html + "<td><b>Quotation No:</b></td><td>" + row.get("quotation_no") + "</td></tr> ";
								html = html + "<tr><td> <b>PORT ROTATION : </b></td><td>" + ports_rotation + "</td></tr>";
								html = html + "<tr><td> <b>FROM PORT : </b></td><td>" + Sp[0] + "</td></tr>";
								html = html + "<tr><td><b> TO PORT  : </b></td><td>" + Sp[1] + "</td></tr>";
								html = html + "<tr><td> <b>Customer :</b> </td><td>" + row.get("Customer") + "</td></tr>";
								html = html + "<tr><td colspan=2> <b>Quotation Rate and Rate Control Comparison</b> </td></tr><tr><td colspan=2>";

								html = html + "<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
								html = html + "<tr style='background: rgb(211, 190, 214)'>";
								html = html + "<th style=\"border: 1px solid black;\"  >Type/Size</th>";
								html = html + "<th style=\"border: 1px solid black;\"  >Quot</th>";
								html = html + "<th style=\"border: 1px solid black;\"  >RATE CONTROL FLOOR</th>";
								html = html + "</tr>";

								if (!checkData(String.valueOf(row.get("D20_com"))).isEmpty()) {

									html = html + "<tr >";
									html = html + "<td style=\"border: 1px solid black;\">D20</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("d20") + "</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("d20_floor_rate") + "</td>";
									html = html + "</tr>";

								}
								if (!checkData(String.valueOf(row.get("D40_com"))).isEmpty()) {
									html = html + "<tr >";
									html = html + "<td style=\"border: 1px solid black;\">D40</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("d40") + "</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("d40_floor_rate") + "</td>";
									html = html + "</tr>";
								}
								if (!checkData(String.valueOf(row.get("D45_com"))).isEmpty()) {
									html = html + "<tr >";
									html = html + "<td style=\"border: 1px solid black;\">D45</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("d45") + "</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("d45_floor_rate") + "</td>";
									html = html + "</tr>";
								}
								if (!checkData(String.valueOf(row.get("M20_com"))).isEmpty()) {
									html = html + "<tr >";
									html = html + "<td style=\"border: 1px solid black;\">M20</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("m20") + "</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("m20_floor_rate") + "</td>";
									html = html + "</tr>";
								}
								if (!checkData(String.valueOf(row.get("M40_com"))).isEmpty()) {
									html = html + "<tr >";
									html = html + "<td style=\"border: 1px solid black;\">M40</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("m40") + "</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("m40_floor_rate") + "</td>";
									html = html + "</tr>";
								}
								if (!checkData(String.valueOf(row.get("M45_com"))).isEmpty()) {
									html = html + "<tr >";
									html = html + "<td style=\"border: 1px solid black;\">M45</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("m45") + "</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("m45_floor_rate") + "</td>";
									html = html + "</tr>";
								}
								html=html+"</table><td></tr>";
								 
								html=html+"<br></tbody>";
								html=html+" </table>";
							}

						}
					 
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return html;
	}
	
	@Override
	public String sinOldPayerQuotation(String valid_from, String remarks, String shipment, String pol, String pod, String shipperId, String mlo, String quotationType,
			String quotationno, String vessel, String voyage, String validfrom, String validtill, String pot1, String pot2, String pot3, boolean isprmoc) {
		String result = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String strDate = sm.format(new Date());
			remarks = " <> M.D:" + strDate + " M.B:" + userId + " Auto Deactivated";
			String wherecondition = "";
			if (quotationType.equals("ONEOFF")) {
				wherecondition = " AND quotation.voyage='" + voyage + "'";
			} else if (!quotationType.equals("ONGOING")) {
				wherecondition = " AND quotation_port_pair.terms_of_shipment='" + shipment + "'";
			}
			String subValidTo = null, subValidFrom = null;
			if (!checkData(validfrom).isEmpty()) {
				subValidFrom = validfrom;
			}
			if (!checkData(validfrom).isEmpty()) {
				subValidTo = validtill;
			}
			String prmoc = isprmoc ? "Y" : "N";
			if (!checkData(pot1).isEmpty()) {
				wherecondition = wherecondition + " AND quotation_port_pair.pot='" + pot1 + "'";
			}
			if (!checkData(pot2).isEmpty()) {
				wherecondition = wherecondition + " AND quotation_port_pair.pot_2='" + pot2 + "'";
			}
			if (!checkData(pot3).isEmpty()) {
				wherecondition = wherecondition + " AND quotation_port_pair.pot_3='" + pot3 + "'";
			}
			if (!checkData(quotationno).isEmpty()) {
				wherecondition = wherecondition + " and quotation.quotation_no <> '" + quotationno + "'";
			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_PREVIOUS_PAYER_QUOTATION + wherecondition, new Object[] { pol, pod, shipperId, mlo,
					quotationType, subValidFrom, subValidTo, prmoc });
			if (rows.size() > 0) {
				for (Map row : rows) {				
					result = row.get("quotation_no")+"  Quotation is Available  with customer "+row.get("customer")+" and payer "+row.get("payer")+". ";
				}
			} else {
				result = "";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	public String sendsinOldPayerQuotation(String valid_from, String remarks, String shipment, String pol, String pod, String shipperId, String mlo, String quotationType,
			String quotationno, String vessel, String voyage, String validfrom, String validtill, String pot1, String pot2, String pot3, boolean isprmoc,String newquot,int newqpp) {
		String result = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String strDate = sm.format(new Date());
			remarks = " <> M.D:" + strDate + " M.B:" + userId + " Auto Deactivated";
			String wherecondition = "";
			if (quotationType.equals("ONEOFF")) {
				wherecondition = " AND quotation.voyage='" + voyage + "'";
			} else if (!quotationType.equals("ONGOING")) {
				wherecondition = " AND quotation_port_pair.terms_of_shipment='" + shipment + "'";
			}
			String subValidTo = null, subValidFrom = null;
			if (!checkData(validfrom).isEmpty()) {
				subValidFrom = validfrom;
			}
			if (!checkData(validfrom).isEmpty()) {
				subValidTo = validtill;
			}
			String prmoc = isprmoc ? "Y" : "N";
			if (!checkData(pot1).isEmpty()) {
				wherecondition = wherecondition + " AND quotation_port_pair.pot='" + pot1 + "'";
			}
			if (!checkData(pot2).isEmpty()) {
				wherecondition = wherecondition + " AND quotation_port_pair.pot_2='" + pot2 + "'";
			}
			if (!checkData(pot3).isEmpty()) {
				wherecondition = wherecondition + " AND quotation_port_pair.pot_3='" + pot3 + "'";
			}
			if (!checkData(quotationno).isEmpty()) {
				wherecondition = wherecondition + " and quotation.quotation_no <> '" + quotationno + "'";
			}
String quota="";
int qpp=0;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_PREVIOUS_PAYER_QUOTATION + wherecondition, new Object[] { pol, pod, shipperId, mlo,
					quotationType, subValidFrom, subValidTo, prmoc });
			if (rows.size() > 0) {
				for (Map row : rows) {						
					
					quota=String.valueOf(row.get("quotation_no"));
					qpp=Integer.parseInt(String.valueOf(row.get("qpp_id")));
				}
				String ofrate=	ofRateComparision(quota,qpp,newquot,newqpp);
				System.out.println(ofrate);
//				if(!checkData(ofrate).isEmpty()){
//					OFRateRequestMail(ofrate);
//				}
						
						
			} else {
				result = "";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	public void OFRateRequestMail(String Html) {

		Email email = new Email();
		boolean result = false;
		int index = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");

			sb.append(Html);

			sb.append("</table>");

			sb.append("</body></html>");
			String emails = "appsupport@marsaocean.com";
			if(userDetails.getCompanyCode().equals("C0003")){
				  emails = "appsupport@marsaocean.com";
				  String useremail=userDetails.getEmail();
					if(!checkData(useremail).isEmpty()){
						emails=emails+","+useremail;
					}
			}
			
			String[] toEmailId = emails.split(",");
			email.setBodyHtml(sb.toString());
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(toEmailId);
			email.setSubject("OF Rate Comparison");
			MailUtility.sendMail(email, "");	
			insertMailLog(email.getSubject(), email.getFromEmailAddress(), emails);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	public void insertMailLog(String mailsubject,String emailfrom,String emailto) {
		 
		try {
			 
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(
					CustomerRateReqQueryUtil.INSERT_MAIL_LOG,
					new Object[] {mailsubject,emailfrom,emailto,'N'});

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public String ofRateComparision(String oldQuotationNo, int oldqppid, String newQuotationNo, int newqppid) {

		String html="";
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		     List<Map<String, Object>>	 rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.OF_RATE_QUOT_COMP_SIN, new Object[] {oldQuotationNo,oldqppid,newQuotationNo,newqppid});
				for (Map row : rows) {
					if(!checkData(String.valueOf(row.get("D20"))).isEmpty() || 
							!checkData(String.valueOf(row.get("D40"))).isEmpty() ||
							!checkData(String.valueOf(row.get("D45"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M20"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M40"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M45"))).isEmpty()
							){
				    html=html+"<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
					html=html+"<tbody  style=\"border: 1px solid black;\"><tr>";				 
					html=html+"<tr><td><b>POL : </b></td><td>"+row.get("pol")+"</td></tr>";
					html=html+"<tr><td><b> POD : </b></td><td>"+row.get("pod")+"</td></tr>";
					html=html+"<tr><td> <b>Customer :</b> </td><td>"+row.get("Customer")+"</td></tr>";
					html=html+"<tr><td> <b>Quotation Type :</b> </td><td>"+row.get("quotation_type")+"</td></tr>";
					
					html=html+"<tr><td colspan=2> <b>OF Rate comparision between Old Quot and New Quot</b> </td></tr>";
					
					html=html+"<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
					html=html+"<tr style='background: rgb(211, 190, 214)'>";
					html=html+"<th style=\"border: 1px solid black;\"  >Type/Size</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >Old Quot("+row.get("quotation_no")+")</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >New Quot("+row.get("nquotation_no")+")</th>";
					html=html+"</tr>";
				
					
							
					if(!checkData(String.valueOf(row.get("D20"))).isEmpty()){
						String sd20[]=String.valueOf(row.get("D20")).split("-");
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D20</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sd20[0]+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sd20[1]+"</td>";
						html=html+"</tr>";
						
					}
					if(!checkData(String.valueOf(row.get("D40"))).isEmpty()){
						String sd40[]=String.valueOf(row.get("D40")).split("-");
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D40</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sd40[0]+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sd40[1]+"</td>";
						html=html+"</tr>";
						
					}
					if(!checkData(String.valueOf(row.get("D45"))).isEmpty()){
						String sd45[]=String.valueOf(row.get("D45")).split("-");
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D45</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sd45[0]+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sd45[1]+"</td>";
						html=html+"</tr>";
						
					}
					if(!checkData(String.valueOf(row.get("M20"))).isEmpty()){
						String sM20[]=String.valueOf(row.get("M20")).split("-");
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M20</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sM20[0]+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sM20[1]+"</td>";
						html=html+"</tr>";
						
					}
					if(!checkData(String.valueOf(row.get("M40"))).isEmpty()){
						String sM40[]=String.valueOf(row.get("M40")).split("-");
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M40</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sM40[0]+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sM40[1]+"</td>";
						html=html+"</tr>";
						
					}
					if(!checkData(String.valueOf(row.get("M45"))).isEmpty()){
						String sM45[]=String.valueOf(row.get("M45")).split("-");
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M45</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sM45[0]+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sM45[1]+"</td>";
						html=html+"</tr>";
						
					}
					html=html+"</table>";
					html=html+" </table>";
					html=html+"<br>";
					html=html+"<br></tbody>";
					html=html+" </table>";
					}
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return html;
	
	}

	@Override
	public boolean checkPayerLinkStatus(String mloCode, String payerCode, String pol, String fpod) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean flag = false;
		int id = 0;
		try {
			id = jdbcTemplate.queryForObject(TransQuotSelQueryUtil.CHECK_PAYER_LINK_EXISTS,new Object[]{ mloCode, payerCode, pol, fpod }, Integer.class);
			if (id > 0) {
				flag = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public TransQuotSelResultBean popupQuotationCheck(String transQuotSelBean) throws Exception {
		JSONObject jsonObj = new JSONObject(transQuotSelBean);
  		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
 		TransQuotSelResultBean transQuotSelResultBean = null;
	try {
		
		Integer resultCount = 0;
		resultCount = jdbcTemplate.queryForObject(TransQuotSelQueryUtil.CHECK_POPUP_QUOTATION_count,new Object[]{jsonObj.get("pol").toString(),jsonObj.get("fpod").toString(),jsonObj.get("subValidfroms").toString(),jsonObj.get("subValidTos").toString(),jsonObj.get("mlo").toString(),jsonObj.get("payerName").toString()}, Integer.class);
		if(resultCount>0){
			transQuotSelResultBean = jdbcTemplate.queryForObject(TransQuotSelQueryUtil.CHECK_POPUP_QUOTATION,new Object[]{jsonObj.get("pol").toString(),jsonObj.get("fpod").toString(),jsonObj.get("subValidfroms").toString(),jsonObj.get("subValidTos").toString(),jsonObj.get("mlo").toString(),jsonObj.get("payerName").toString()},new BeanPropertyRowMapper<> (TransQuotSelResultBean.class));
			transQuotSelResultBean.setSuccess(true);
		}else{
			transQuotSelResultBean.setSuccess(false);
		}
		
 		} catch (Exception e) {
			e.printStackTrace();
			transQuotSelResultBean.setSuccess(false);
		}
		return transQuotSelResultBean;
	}
}
