package com.feedertech.commercial.bunkerRateEnquiry;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.bunkerRate.BunkerRateBean;
import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.purchaseOrder.PurchaseOrderBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;



@Repository
public class BunkerEnquiryDAOImpl implements BunkerEnquiryDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BunkerEnquiryDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<BunkerEnquiry> getBunkerEnquireList() throws CustomException {

		List<BunkerEnquiry> bunkerRateList = new ArrayList<>();
		try {

			bunkerRateList = jdbcTemplate.query(BunkerEnquiryQueryUtil.GETBUNKERRATELIST,
					new BeanPropertyRowMapper<>(BunkerEnquiry.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		try {
			BunkerEnquiry beanLog = new BunkerEnquiry();
			auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return bunkerRateList;
	}

	@Override
	public List<BunkerEnquiry> getSupplierName() throws CustomException {
		BunkerEnquiryResultBean objBunkerEnquiryResultBean = null;
		List alresult = new ArrayList();

		try {

			List<Map<String, Object>> row = jdbcTemplate.queryForList(BunkerEnquiryQueryUtil.GETSUPPLIERLIST);
			for (Map<String, Object> rows : row) {
				objBunkerEnquiryResultBean = new BunkerEnquiryResultBean();
				objBunkerEnquiryResultBean.setId(rows.get("id").toString());
				objBunkerEnquiryResultBean.setText(rows.get("text").toString());
				alresult.add(objBunkerEnquiryResultBean);
			}

		} catch (DataAccessException e) {

		}
		return alresult;
	}

	@Override
	public List<BunkerEnquiry> getBunkerRequest() throws CustomException {

		BunkerEnquiryResultBean objBunkerEnquiryResultBean = null;
		List alresult = new ArrayList();

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> row = jdbcTemplate.queryForList(BunkerEnquiryQueryUtil.GETBUNKERREQUESTLIST);
			for (Map<String, Object> rows : row) {
				objBunkerEnquiryResultBean = new BunkerEnquiryResultBean();
				objBunkerEnquiryResultBean.setId(rows.get("id").toString());
				objBunkerEnquiryResultBean.setText(rows.get("text").toString());
				alresult.add(objBunkerEnquiryResultBean);
			}
		} catch (DataAccessException e) {

		}

		return alresult;
	}

	private String getquotationNo(BunkerEnquiry objBunkerEnquiry) {

		String quotation_id = "";

		String bunkerreqnum = objBunkerEnquiry.getBunkerRequestNo().toUpperCase();
		String brm = bunkerreqnum.substring(0, 4);

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if ("BRQT".equalsIgnoreCase(brm)) {

				quotation_id = jdbcTemplate.queryForObject(BunkerEnquiryQueryUtil.THIRDPARTYBUNKQUOTATION_ID, String.class);

			} else {
				quotation_id = jdbcTemplate.queryForObject(BunkerEnquiryQueryUtil.BUNKQUOTATION_ID, String.class);
			}

		} catch (DataAccessException e) {

		}

		return quotation_id;

	}

	@Override
	public boolean addBunkerEnquiry(BunkerEnquiry objBunkerEnquiry) throws Exception {
		boolean isSuccess = false;
		System.out.println("noooooooooooooooo");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objBunkerEnquiry.setQuotationId(getquotationNo(objBunkerEnquiry));
			String companyCode = userDetails.getCompanyCode();
			String userId = userDetails.getUserId();
			String doj = objBunkerEnquiry.getQdate();
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(doj);
			java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());

			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.TIMESTAMP, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { objBunkerEnquiry.getSupplierName(), objBunkerEnquiry.getQuotationId(), timeStampDate,
					objBunkerEnquiry.getBunkerRequestNo(), userId };

			// if (value > 0) {
			// isSuccess = addBunkerEnquiryDtl(objBunkerEnquiry);

			// }
			isSuccess = true;
			int value = jdbcTemplate.update(BunkerEnquiryQueryUtil.ADDBUNKERQUOTATION, params, types);
		    UserLog userLog = userlogDao.userLogForInsert(objBunkerEnquiry, objBunkerEnquiry.getQuotationId(), userDetails.getUserId());
		auditLogDao.auditLogForInsert(objBunkerEnquiry, userLog, null);	
		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	private boolean addBunkerEnquiryDtl(BunkerEnquiry objBunkerEnquiry) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean isSuccess = false;
		try {

			Map<String, String> objaddBunkerEnquiryDtl = new HashMap<>();

			objaddBunkerEnquiryDtl.put("BT001", objBunkerEnquiry.getFueloil());
			objaddBunkerEnquiryDtl.put("BT002", objBunkerEnquiry.getGasoil());
			objaddBunkerEnquiryDtl.put("BT004", objBunkerEnquiry.getMiscellaneous());
			Set<String> keys = objaddBunkerEnquiryDtl.keySet();
			DecimalFormat df = null;
			float localCurrInt = 0;
			for (String bunkerId : keys) {
				float usdCurr = 0;

				String localCurr = objaddBunkerEnquiryDtl.get(bunkerId);
				String exchangeRate = objBunkerEnquiry.getVendorExgRate();
				float exchangeRateInt = Float.parseFloat(exchangeRate);
				if (localCurr != "") {
					localCurrInt = Float.parseFloat(localCurr);

					usdCurr = localCurrInt / exchangeRateInt;
					df = new DecimalFormat("#.##");
				}

				String active = (localCurr != "") ? "Y" : "N";

				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] params = new Object[] { objBunkerEnquiry.getQuotationId(), bunkerId, localCurrInt, df.format(usdCurr), active,
						objBunkerEnquiry.bunkerRequestNo };

				int count = jdbcTemplate.update(BunkerEnquiryQueryUtil.ADDBUNKERQUOTATION_DTL, params, types);

				isSuccess = true;
			}

		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return isSuccess;
	}

	@Override
	public BunkerEnquiry onChangeSupplier(String supplierName) throws CustomException {

		BunkerEnquiry objBunkerEnquiry = null;
		List<SelectivityBean> bunkerQuotList = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { supplierName };

			List<Map<String, Object>> row = jdbcTemplate.queryForList(BunkerEnquiryQueryUtil.SUPPLIERNAMELIST, params, types);
			for (Map<String, Object> rows : row) {
				objBunkerEnquiry = new BunkerEnquiry();
				objBunkerEnquiry.setVendorCode(rows.get("VENDOR_CODE").toString());
				objBunkerEnquiry.setVendorCurrCode(rows.get("VENDOR_CURR_CODE").toString());
				objBunkerEnquiry.setVendorExgRate(rows.get("VENDOR_EXG_RATE").toString());
			}
			bunkerQuotList = getQuotationListWithSupplier(supplierName);
			// BUNKER_QUOT_ID
			objBunkerEnquiry.setQuotationList(bunkerQuotList);

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objBunkerEnquiry;
	}

	public List<SelectivityBean> getQuotationListWithSupplier(String supplierName) {
		List<SelectivityBean> bunkerQuotList = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			bunkerQuotList = jdbcTemplate.query(BunkerEnquiryQueryUtil.GET_QUOTATION_LIST, new Object[] { supplierName },
					new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get bunkerQuotList", e);
		}
		return bunkerQuotList;
	}

	@Override
	public BunkerEnquiry delete(String quotationId) throws CustomException {
		BunkerEnquiry objBunkerEnquiry = edit(quotationId);
		int value, value2;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			//value = jdbcTemplate.update(BunkerEnquiryQueryUtil.DELTEBUNKERQUOTATIONDTL, quotationId);
			value2 = jdbcTemplate.update(BunkerEnquiryQueryUtil.DELTEBUNKERQUOTATIONHDR, quotationId);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(objBunkerEnquiry, quotationId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(objBunkerEnquiry, userLog, null);

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objBunkerEnquiry;
	}

	@Override
	public BunkerEnquiry edit(String quotationId) throws CustomException {
		BunkerEnquiry objBunkerEnquiry = null;

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> lbunkerquotation = jdbcTemplate.queryForList(BunkerEnquiryQueryUtil.GETSELECTEDQUOTATIONID,
					new Object[] { quotationId });

			for (Map<String, Object> row : lbunkerquotation) {
				objBunkerEnquiry = new BunkerEnquiry();
				objBunkerEnquiry.setSupplierName(row.get("supplierName").toString());
				objBunkerEnquiry.setQdate((String) row.get("qdate"));
				objBunkerEnquiry.setBunkerRequestNo(CommonExcelUtils.checkEmptyString(row.get("bunkerRequestNo").toString()));
				objBunkerEnquiry.setFueloil((String) row.get("fuelOil"));
				objBunkerEnquiry.setGasoil((String) row.get("gasOil"));
				objBunkerEnquiry.setMiscellaneous((String) row.get("miscellaneous"));
				objBunkerEnquiry.setVendorExgRate((String) row.get("currencyRate"));
				objBunkerEnquiry.setRemarks((String) row.get("remarks"));
				objBunkerEnquiry.setBunkerQuotationNo((String) row.get("BUNKER_QUOT_ID"));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objBunkerEnquiry;

	}

	@Override
	public boolean updateBunkerEnquiry(BunkerEnquiry objBunkerEnquiry) throws CustomException {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// objBunkerEnquiry.setQuotationId(getquotationNo(objBunkerEnquiry));
			String Id = objBunkerEnquiry.getQuotationId();
			String userId = userDetails.getUserId();
			BunkerEnquiry objOld = edit(Id);
			// float exchangeRate =
			// Float.parseFloat(objBunkerEnquiry.getVendorExgRate().toString());
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.VARCHAR, Types.VARCHAR};
			Object[] params = new Object[] { objBunkerEnquiry.getSupplierName(), objBunkerEnquiry.getBunkerRequestNo(),objBunkerEnquiry.getQdate(), userId,
					objBunkerEnquiry.getQuotationId() };

			int value = jdbcTemplate.update(BunkerEnquiryQueryUtil.UPDATEBUNKERQUOTATION, params, types);
			

			// if (value > 0) {
			// isSuccess = updateBunkerEnquiryDtl(objBunkerEnquiry);

			// }
			isSuccess = true;
			UserLog userLog = userlogDao.userLogForUpdate(objOld, objBunkerEnquiry, objBunkerEnquiry.getQuotationId(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(objOld, objBunkerEnquiry, userLog, null);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	@Override
	public BunkerEnquiryResultBean uploadBunkerFile(MultipartFile file, String filePath) throws CustomException {
		BunkerEnquiryResultBean bunkerRateResultBean = new BunkerEnquiryResultBean();
		try {
			byte[] bytes = file.getBytes();
			File dir = new File(filePath);
			if (!dir.exists())
				dir.mkdirs();
			// Create the file on server
			File serverFile = new File(dir.getAbsolutePath() + File.separator + file.getOriginalFilename());
			String fileAbsolutePath = serverFile.getAbsolutePath();
			bunkerRateResultBean.setText(fileAbsolutePath);
			BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));
			stream.write(bytes);
			stream.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bunkerRateResultBean;
	}

	private boolean updateBunkerEnquiryDtl(BunkerEnquiry objBunkerRateBean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean isSuccess = false;
		String bargingRadio = "";
		try {

			Map<String, String> objaddBunkerRateDtl = new HashMap<>();

			objaddBunkerRateDtl.put("BT001", objBunkerRateBean.getFueloil());
			objaddBunkerRateDtl.put("BT002", objBunkerRateBean.getGasoil());
			objaddBunkerRateDtl.put("BT004", objBunkerRateBean.getMiscellaneous());
			Set<String> keys = objaddBunkerRateDtl.keySet();
			DecimalFormat df = null;
			float localCurrInt = 0;
			for (String bunkerId : keys) {
				double usdCurr = 0.00;

				String localCurr = objaddBunkerRateDtl.get(bunkerId);
				String exchangeRate = objBunkerRateBean.getVendorExgRate();

				float exchangeRateInt = Float.parseFloat(exchangeRate);
				if (localCurr != "" && localCurr != null) {
					localCurrInt = Float.parseFloat(localCurr);

					usdCurr = localCurrInt / exchangeRateInt;
					// df = new DecimalFormat("#.##");
				}

				String active = (localCurr != "") ? "Y" : "N";

				int rowCount = jdbcTemplate.queryForInt(BunkerEnquiryQueryUtil.countCheck, bunkerId, objBunkerRateBean.getQuotationId());

				if (rowCount > 0) {
					int[] types = new int[] { Types.NUMERIC, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { localCurrInt, usdCurr, active, objBunkerRateBean.bunkerRequestNo, bunkerId,
							objBunkerRateBean.getQuotationId() };

					int count = jdbcTemplate.update(BunkerEnquiryQueryUtil.UPDATEBUNKERQUOTATION_DTL, params, types);
				} else {
					int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.NUMERIC, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { objBunkerRateBean.getQuotationId(), bunkerId, localCurrInt, usdCurr, active,
							objBunkerRateBean.bunkerRequestNo };

					int count = jdbcTemplate.update(BunkerEnquiryQueryUtil.ADDBUNKERQUOTATION_DTL, params, types);
				}

				isSuccess = true;

			}

		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return isSuccess;
	}

	@Override
	public List<BunkerEnquiry> getBunkerReqDetails(String bunkerRequestNo) {
		BunkerEnquiry objBunkerEnquiry = new BunkerEnquiry();
		List<BunkerEnquiry> bunkerReqList = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			bunkerReqList = jdbcTemplate.query(BunkerEnquiryQueryUtil.GET_BUNKER_REQ_DETAILS, new Object[] { bunkerRequestNo },
					new BeanPropertyRowMapper<>(BunkerEnquiry.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get bunkerQuotList", e);
		}
		return bunkerReqList;
	}

	@Override
	public List<BunkerEnquiry> getBunkerRequestDetails() throws CustomException {

		BunkerEnquiryResultBean objBunkerEnquiryResultBean = null;
		List alresult = new ArrayList();

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> row = jdbcTemplate.queryForList(BunkerEnquiryQueryUtil.GET_BUNKER_REQuest_DETAILS);
			for (Map<String, Object> rows : row) {
				objBunkerEnquiryResultBean = new BunkerEnquiryResultBean();
				objBunkerEnquiryResultBean.setId(rows.get("id").toString());
				objBunkerEnquiryResultBean.setText(rows.get("id").toString());
				alresult.add(objBunkerEnquiryResultBean);
			}
		} catch (DataAccessException e) {

		}

		return alresult;
	}

	@Override
	public BunkerEnquiryResultBean mail(String quotationId) throws Exception {
		BunkerEnquiryResultBean objResultBean = new BunkerEnquiryResultBean();

		BunkerRateBean objBunkerRateBean = null;
		PurchaseOrderBean objPOBean = null;
		boolean isSuccess = false;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();
			objBunkerRateBean = new BunkerRateBean();
			objPOBean = new PurchaseOrderBean();
			objBunkerRateBean = jdbcTemplate.queryForObject(BunkerEnquiryQueryUtil.GET_BUNKERCONF_SUPPLY_DETAILS_FOR_MAIL,
					new Object[] { quotationId }, new BeanPropertyRowMapper<>(BunkerRateBean.class));

			List<PurchaseOrderBean> purchaseDtlList = new ArrayList<>();

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerEnquiryQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL,
					new Object[] { userDetail.getUserId() }, new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));

			Email email = new Email();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			String toMailIds = objBunkerRateBean.getVendorEmail();
			String[] toMailAddress = getMailIdSeparate(toMailIds);
			email.setFromEmailAddress(fromEmailId);
			email.setToEmailAddress(toMailAddress);
			String toCCMailIds = "appsupport@marsaocean.com";
			String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
			email.setCcEmailAddress(ccEmailAddress);
			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("<html><body>");
			sb.append("<div>Dear " + CommonUtil.returnEmptyForNull(objBunkerRateBean.getVendorContPerson()) + ",</div>Good day<br><br>");
			sb.append("<div style=\"width:100%\"> Please let us have your best quote for supply of the following quantities: </div><br><br>");
			sb.append("<div style=\"width:100%\"><b>Port:</b> " + objBunkerRateBean.getPol() + "</div>");
			sb.append("<div style=\"width:100%\"><b>Supply date :</b> " + objBunkerRateBean.getSupplyDate() + " - "
					+ objBunkerRateBean.getSupplyToDate() + " (pls supply upon berthing the vessel) " + "</div>");

			if (objBunkerRateBean.getFueloil() != "0") {
				sb.append("<div style=\"width:100%\"><b>Quantity :</b> " + objBunkerRateBean.getFueloil() + "</div><br><br>");
			} else if (objBunkerRateBean.getGasoil() != "0") {
				sb.append("<div style=\"width:100%\"><b>Quantity : </b>" + objBunkerRateBean.getFueloil() + "</div><br><br>");
			} else if (objBunkerRateBean.getFueloil() != "0" && objBunkerRateBean.getGasoil() != "0") {
				sb.append("<div style=\"width:100%\"><b>Fo Quantity :</b> " + objBunkerRateBean.getFueloil() + "</div>");
				sb.append("<div style=\"width:100%\"><b>Go Quantity : </b>" + objBunkerRateBean.getGasoil() + "</div><br><br>");

			}

			sb.append(
					"<div style=\"width:100%\">Supply should not go against EU Regulation 267/2012 and Fuel Oil to be supplied - not an Iranian origin."
							+ "</div><br>");

			String divTag = "";
			String sDivHtml = "<div>";
			if (objBunkerRateBean.getFueloil() != "0") {

				sb.append(
						"<div style=\"width:100%\"><b>Fuel Specification:</b>  FO 380 cst:  ISO 8217 : 2010 Fuel quality standard for HFO (380 cst) at 50 Degree C. Bunker Fuel Oil for the main "
								+ "</div>");
				sb.append("<div style=\"width:100%\">engine(s) to be supplied to RMG 380 standard or better." + "</div>");
				sb.append("<div style=\"width:100%\">Sulfur content  should be less than 3.5%" + "</div> <br><br>");
			} else if (objBunkerRateBean.getFueloil() != "0") {

				sb.append(
						"<div style=\"width:100%\"><b>MGO - MGO Bunker Specification:</b> ISO 8217: 2005 Fuel quality standard for distillate marine fuels MGO Fuel for auxiliary engines to be supplied to DMA standard or better. "
								+ "</div><br><br>");

			} else if (objBunkerRateBean.getFueloil() != "0" && objBunkerRateBean.getGasoil() != "0") {
				sb.append(
						"<div style=\"width:100%\">Fuel Specification:  FO 380 cst:  ISO 8217 : 2010 Fuel quality standard for HFO (380 cst) at 50 Degree C. Bunker Fuel Oil for the main "
								+ "</div>");
				sb.append("<div style=\"width:100%\">engine(s) to be supplied to RMG 380 standard or better." + "</div>");
				sb.append("<div style=\"width:100%\">Sulfur content  should be less than 3.5%" + "</div><br>");

				sb.append(
						"<div style=\"width:100%\">MGO - MGO Bunker Specification: ISO 8217: 2005 Fuel quality standard for distillate marine fuels MGO Fuel for auxiliary engines to be supplied to DMA standard or better. "
								+ "</div><br><br>");

			}

			divTag = divTag + sDivHtml;
			sb.append(divTag);

			sb.append(
					"<div style=\"width:100%\">Supply should not go against EU Regulation 267/2012 and Fuel Oil to be supplied - not an Iranian origin."
							+ "</div><br><br>");
			sb.append("<div style=\"width:100%\"><b>Remarks:" + "</div><br>");
			sb.append(
					"<div style=\"width:100%\">\t  1.  The bunker sample will be taken from the receiving <b> vessel’s manifold</b> " + "</div><br>");
			sb.append(
					"<div style=\"width:100%\">\t  2.  The bunker sample retained by our vessel will be tested again (if any disputes arises) and the results will be final and binding.  "
							+ "</div><br>");
			sb.append("<div style=\"width:100%\">\t  3.  If cappuccino effect is found, we will revert by 2 days later after the supply. "
					+ "</div><br>");
			sb.append(
					"<div style=\"width:100%\">\t  4.  A competent surveyor will be supervising the bunker supply by checking the quantity and quality, will sound the supplying barge and the receiving vessel before and after the supply. "
							+ "</div><br>");
			sb.append("<div style=\"width:100%\">\t  5.  All the samples to be mentioned in the BDN which has to be signed by both Chief Engineer. "
					+ "</div><br>");

			sb.append("<div style=\"width:100%\">\t  6.  Any quality dispute, sample will be tested in any mutually agreed reputable lab. "
					+ "</div><br>");

			sb.append("<div style=\"width:100%\">\t  7.  Supplier to comply with Marpol Annex VI regulation. " + "</div><br>");

			sb.append("<div style=\"width:100%\">\t  8.  Supplier to provide MSDS as per MARPOL Annex I " + "</div><br>");

			sb.append(
					"<div style=\"width:100%;color:#b30010;\">Pls invoice/bill us under your Singaporean Company and kindly raise your invoice to: <b> Marsa Liner Shipping LLC.</b></div><br>");

			System.out.println(" ************ " + divTag);

			sb.append("<p style=\"width:100%;padding:20px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");

			sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
					+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "</p>");
			sb.append(
					"<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" + "T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone())
							+ "<br>F: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "<br>Email: "
							+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()) + "</p>");

			sb.append("</body></html>");

			email.setBodyHtml(sb.toString());
			if (objBunkerRateBean.getFueloil() != "0") {
				email.setSubject(objBunkerRateBean.getVesselName() + " -  Requirement of FO @ " + objBunkerRateBean.getPol() + " on "
						+ objBunkerRateBean.getSupplyDate() + " - " + objBunkerRateBean.getSupplyToDate());
			} else if (objBunkerRateBean.getGasoil() != "0") {
				email.setSubject(objBunkerRateBean.getVesselName() + " -  Requirement of GO @ " + objBunkerRateBean.getPol() + " on "
						+ objBunkerRateBean.getSupplyDate() + " - " + objBunkerRateBean.getSupplyToDate());
			} else if (objBunkerRateBean.getFueloil() != "0" && objBunkerRateBean.getGasoil() != "0") {
				email.setSubject(objBunkerRateBean.getVesselName() + " -  Requirement of FO & GO @ " + objBunkerRateBean.getPol() + " on "
						+ objBunkerRateBean.getSupplyDate() + " - " + objBunkerRateBean.getSupplyToDate());
			}

			MailUtility.sendMail(email, path);
			isSuccess = true;
			objResultBean.setSuccess(isSuccess);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Email Sent", e);
		}

		return objResultBean;
	}

	/**
	 * Get Comma Separated Mail Id's
	 * 
	 * @param emailids1
	 * @return
	 */
	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

}
