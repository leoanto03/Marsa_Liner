package com.feedertech.salesmktg.deadFreightProvision;

import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.df.DFBean;
import com.feedertech.finance.invoice.df.DFQueryutil;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.deadFreightQuotation.DeadFreightQuotationBean;
import com.feedertech.salesmktg.deadFreightQuotation.DeadFreightQuotationQueryUtil;

@Repository
public class DeadFreightProvisionDAOImpl implements DeadFreightProvisionDAO {

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	UserLogDAO userlogDao;

	@Value("${export.files.absolutePath}")
	private String local;

	@Value("${export.files.serverPath}")
	private String server;

	@Override
	public List<DeadFreightProvisionBean> getQuotationList(int limit, int offset) {
		List<DeadFreightProvisionBean> quotationBean = new ArrayList<>();
		try {
			quotationBean = jdbcTemplate.query(DeadFreightProvisionQueryUtil.GETCODESTANDARDALL, new BeanPropertyRowMapper<>(DeadFreightProvisionBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getTransQuotList", e);
		}
		return quotationBean;
	};

	public String generateQuotationNo() {

		String quotationNoValue = "";

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightProvisionQueryUtil.quotationNoQuery);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("Quotation");
			}

		} catch (DataAccessException sqle) {
			sqle.printStackTrace();
			// LOGGER.error("Error in searchTransQuot", sqle);
		}
		return quotationNoValue;
	}

	public double checkDoubleData(String value) {
		double val = 0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	public String checkData(String value) {
		value = value == null || value.equals("null") || value.isEmpty() ? "" : value;
		return value;
	}

	@Transactional
	@Override
	public DeadFreightProvisionResultBean saveQuotationHeader(DeadFreightProvisionBean quotationBean) throws Exception {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String quotationNo = generateQuotationNo();
		DeadFreightProvisionResultBean rsBean = new DeadFreightProvisionResultBean();
		List<DeadFreightProvisionBean> list = new ArrayList<>();
		try {
			String userId = userDetails.getUserId();
			Boolean flag = true;
			
			if (quotationBean.getVoyage() == "") {
				flag = jdbcTemplate.queryForObject(DeadFreightProvisionQueryUtil.CHECK_DETAILS, Boolean.class, quotationBean.getCustomer(), quotationBean.getService(),
						quotationBean.getValidFrom(), quotationBean.getValidTill());
			}else{
				flag = jdbcTemplate.queryForObject(DeadFreightProvisionQueryUtil.CHECK_DETAILS2, Boolean.class, quotationBean.getCustomer(), quotationBean.getService(),
						quotationBean.getValidFrom(), quotationBean.getValidTill(),quotationBean.getVoyage());
			}

			if (flag == true) {
				ArrayList chargesDetails = quotationBean.getChargesDetails();

				HashMap objchargesDetails = (HashMap) chargesDetails.get(0);

				for (int j = 0; j < objchargesDetails.size(); j++) {

					if (quotationBean.getVoyage() == "") {
						flag = jdbcTemplate.queryForObject(DeadFreightProvisionQueryUtil.CHECK_DETAILS1, Boolean.class, quotationBean.getCustomer(), 
								objchargesDetails.get("polIso"),objchargesDetails.get("podIso"), quotationBean.getService(),quotationBean.getValidFrom(), quotationBean.getValidTill());
					} else {
						flag = jdbcTemplate.queryForObject(DeadFreightProvisionQueryUtil.CHECK_DETAILS3, Boolean.class, quotationBean.getCustomer(), 
								objchargesDetails.get("pol"),objchargesDetails.get("pod"), quotationBean.getService(),quotationBean.getVoyage(),quotationBean.getValidFrom(), quotationBean.getValidTill());
					}

					if (flag == true) {
						break;
					} else {
						flag = false;
					}
				}
			}

			if (flag == false){
				
				if (quotationBean.getOldQuotationNo() != null && !quotationBean.getOldQuotationNo().isEmpty()) {
					jdbcTemplate.update(DeadFreightProvisionQueryUtil.saveAsQuotationQuery, new Object[] { quotationNo,
							userId, quotationBean.getType(), quotationBean.getCurrency(), quotationBean.getCustomer(),
							quotationBean.getService(), quotationBean.getOperatorCode(), quotationBean.getOption(),
							quotationBean.getRemarks(), quotationBean.getIsDraft(), "Y", quotationBean.getDfinvoice(),
							quotationBean.getValidFrom(), quotationBean.getValidTill(), quotationBean.getVoyage(),
							quotationBean.getDfTeus(), quotationBean.getDfWeight(), quotationBean.getDfRate(),
							quotationBean.getDfAmount(), quotationBean.getPayerCode(), quotationBean.getSailingDate(),
							quotationBean.getSport(), quotationBean.getVesselId(),quotationBean.getOldQuotationNo() });
				} else {
					jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertQuotationQuery, new Object[] { quotationNo,
							userId, quotationBean.getType(), quotationBean.getCurrency(), quotationBean.getCustomer(),
							quotationBean.getService(), quotationBean.getOperatorCode(), quotationBean.getOption(),
							quotationBean.getRemarks(), quotationBean.getIsDraft(), "Y", quotationBean.getDfinvoice(),
							quotationBean.getValidFrom(), quotationBean.getValidTill(), quotationBean.getVoyage(),
							quotationBean.getDfTeus(), quotationBean.getDfWeight(), quotationBean.getDfRate(),
							quotationBean.getDfAmount(), quotationBean.getPayerCode(), quotationBean.getSailingDate(),
							quotationBean.getSport(), quotationBean.getVesselId() });
				}

			saveQuotationPortPair(quotationBean, quotationNo);
			if(quotationBean.getOldQuotationNo() != null && !quotationBean.getOldQuotationNo().isEmpty()) {
				FileCopyThread(quotationBean.getOldQuotationNo(),quotationNo);
			}
			quotationBean.setQuotationNo(quotationNo);
			rsBean.setSuccess(true);
			ArrayList chargesDetails = quotationBean.getChargesDetails();
			HashMap objchargesDetails = null;

			for (int j = 0; j < chargesDetails.size(); j++) {
				int k = j;
				objchargesDetails = (HashMap) chargesDetails.get(j);

			}

			if (quotationBean.getIsDraft().equals("N") ) {
				dfQuoteCretation(quotationBean, quotationNo);
			}
			}else {
				rsBean.setMessage("Data Already Exists!");
				rsBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			rsBean.setSuccess(false);
			rsBean.setMessage("Please contact support!");
			throw e;
		}
		list.add(quotationBean);
		rsBean.setlQuotationBean(list);
		return rsBean;
	}

	private void FileCopyThread(String oldQuotationNo, String quotationNo) {
		System.out.println("Thread");
		List<DeadFreightProvisionBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(DeadFreightProvisionQueryUtil.getFileList, new Object[] { oldQuotationNo }, new BeanPropertyRowMapper<>(DeadFreightProvisionBean.class));

			for (DeadFreightProvisionBean objFileList : fileList) {

				String originalPath = ConfigurationProps.exportFilesPath + "/" + oldQuotationNo;
				String DestinationPath = ConfigurationProps.exportFilesPath + "/" + quotationNo;

				File checkfile1 = new File(DestinationPath);
				if (!checkfile1.exists())
					checkfile1.mkdir();

				int fileCheck = checkFileExists(originalPath, objFileList.getFileName());
				System.out.println("fileCheck :" + fileCheck);

				if (fileCheck == 1) {
					File original = new File(originalPath + "/" + objFileList.getFileName());
					File destination = new File(DestinationPath + "/" + objFileList.getFileName());

					com.google.common.io.Files.copy(original, destination);
					jdbcTemplate.update(DeadFreightQuotationQueryUtil.INSERT_FILES, new Object[] { quotationNo, objFileList.getFileName(), DestinationPath });
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public int checkFileExists(String originalPath, String argv) throws IOException {
		int flag = 0;
		try {
			File directory = new File(originalPath);
			String[] flist = directory.list();
			if (flist == null) {
				System.out.println("Empty directory.");
			} else {
				for (int i = 0; i < flist.length; i++) {
					String filename = flist[i];
					if (filename.equalsIgnoreCase(argv)) {
						System.out.println(filename + " found");
						flag = 1;
					}
				}
			}
			if (flag == 0) {
				System.out.println("File Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	private void saveQuotationPortPair(DeadFreightProvisionBean quotationBean, String quotationNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			ArrayList chargesDetails = quotationBean.getChargesDetails();

			for (int j = 0; j < chargesDetails.size(); j++) {
				int k = j;
				HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
				ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
			//	ArrayList handsonDataweight = (ArrayList) objchargesDetails.get("handsonweight");
				boolean flag = insertQuotationCharges(quotationNo, k + 1, handsonData, 1);
				//boolean flagweight = insertQuotationWeights(quotationNo, k + 1, handsonDataweight, 1);
				insertQuotationPortPair(objchargesDetails, quotationNo, k + 1);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private boolean insertQuotationWeights(String quotationNo, int qppId, ArrayList handsonDataweight, int j) {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for (int i = 0; i < handsonDataweight.size(); i++) {

				HashMap handMap = (HashMap) handsonDataweight.get(i);

				surName = (String) handMap.get("Type");
				// surchargeCode = findSurchargeCode(surName);

				if (surName != null) {

					double weight = checkDoubleData(String.valueOf(handMap.get("weight")));

					/* if (weight!=0.0) { */

					flag = true;

					jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertQuotationWeightsQuery, new Object[] { quotationNo, qppId, surName, weight });

					/* } */

				}

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}
	
	private boolean DFinsertQuotationWeights(String quotationNo, int qppId, ArrayList handsonDataweight, int j) {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for (int i = 0; i < handsonDataweight.size(); i++) {

				HashMap handMap = (HashMap) handsonDataweight.get(i);

				surName = (String) handMap.get("Type");
				// surchargeCode = findSurchargeCode(surName);

				if (surName != null) {

					double weight = checkDoubleData(String.valueOf(handMap.get("weight")));

					/* if (weight!=0.0) { */

					flag = true;

					jdbcTemplate.update(DeadFreightQuotationQueryUtil.insertQuotationWeightsQuery, new Object[] { quotationNo, qppId, surName, weight });

					/* } */

				}

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}

	private void insertQuotationPortPair(HashMap quotationDetail, String quotationNo, int qppId) {
		try {

			jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertQuotationPortPair,
					new Object[] { qppId, quotationNo, String.valueOf(quotationDetail.get("payercode")),String.valueOf(quotationDetail.get("pol")), String.valueOf(quotationDetail.get("pod")), 
							 String.valueOf(quotationDetail.get("premarks")),String.valueOf(quotationDetail.get("dfptw")),String.valueOf(quotationDetail.get("polIso")),String.valueOf(quotationDetail.get("podIso")),String.valueOf(quotationDetail.get("alloctw")),String.valueOf(quotationDetail.get("ldnRate")),String.valueOf(quotationDetail.get("mtyRate"))});

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private boolean insertQuotationCharges(String quotationNumber, int qppId, ArrayList handsonData, int j) {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(surName);

				if (surName != null && !surchargeCode.isEmpty()) {

					double quantityValue_M20 = checkDoubleData(String.valueOf(handMap.get("M20")));
					double quantityValue_M40 = checkDoubleData(String.valueOf(handMap.get("M40")));
					double quantityValue_M45 = checkDoubleData(String.valueOf(handMap.get("M45")));
					double quantityValue_D20 = checkDoubleData(String.valueOf(handMap.get("D20")));
					double quantityValue_D40 = checkDoubleData(String.valueOf(handMap.get("D40")));
					double quantityValue_D45 = checkDoubleData(String.valueOf(handMap.get("D45")));
					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;

					if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0) || (quantityValue_D40 != 0.0)
							|| (quantityValue_D45 != 0.0) || (quantityValue_OOG20 != 0.0) || (quantityValue_OOG40 != 0.0) || (quantityValue_R20 != 0.0)
							|| (quantityValue_R40 != 0.0) || (quantityValue_RI20 != 0.0) || (quantityValue_RI20 != 0.0)) {

						flag = true;

						jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertQuotationChargesQuery,
								new Object[] { quotationNumber, qppId, surchargeCode, quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40,
										quantityValue_D45, quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
										quantityValue_RI40 });

					}

				}

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}
	
	private boolean DFinsertQuotationCharges(String quotationNumber, int qppId, ArrayList handsonData, int j) {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(surName);

				if (surName != null && !surchargeCode.isEmpty()) {

					double quantityValue_M20 = checkDoubleData(String.valueOf(handMap.get("M20")));
					double quantityValue_M40 = checkDoubleData(String.valueOf(handMap.get("M40")));
					double quantityValue_M45 = checkDoubleData(String.valueOf(handMap.get("M45")));
					double quantityValue_D20 = checkDoubleData(String.valueOf(handMap.get("D20")));
					double quantityValue_D40 = checkDoubleData(String.valueOf(handMap.get("D40")));
					double quantityValue_D45 = checkDoubleData(String.valueOf(handMap.get("D45")));
					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;

					if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0) || (quantityValue_D40 != 0.0)
							|| (quantityValue_D45 != 0.0) || (quantityValue_OOG20 != 0.0) || (quantityValue_OOG40 != 0.0) || (quantityValue_R20 != 0.0)
							|| (quantityValue_R40 != 0.0) || (quantityValue_RI20 != 0.0) || (quantityValue_RI20 != 0.0)) {

						flag = true;

						jdbcTemplate.update(DeadFreightQuotationQueryUtil.insertQuotationChargesQuery,
								new Object[] { quotationNumber, qppId, surchargeCode, quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40,
										quantityValue_D45, quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
										quantityValue_RI40 });

					}

				}

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}

	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.findSurchargeCode, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}

	@Transactional
	@Override
	public DeadFreightProvisionResultBean updateQuotationHeader(DeadFreightProvisionBean quotationBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String quotationNo = quotationBean.getQuotationNo();
		List<DeadFreightProvisionBean> list = new ArrayList<>();
		DeadFreightProvisionResultBean bean = new DeadFreightProvisionResultBean();
		try {
			List<DeadFreightProvisionBean> old = editQuotationSummary(quotationNo);
			String userId = userDetails.getUserId();

			jdbcTemplate.update(DeadFreightProvisionQueryUtil.updateQuotationQuery,
					new Object[] { quotationBean.getType(), quotationBean.getCurrency(), quotationBean.getCustomer(), quotationBean.getService(), quotationBean.getOperatorCode(),
							quotationBean.getOption(), quotationBean.getRemarks(), quotationBean.getIsDraft(), userId, quotationBean.getDfinvoice(),
							quotationBean.getValidFrom(),quotationBean.getValidTill(),quotationBean.getVoyage(),quotationBean.getDfTeus(),
							quotationBean.getDfRate(),quotationBean.getDfWeight(),quotationBean.getDfAmount(),quotationBean.getPayerCode(),quotationBean.getSailingDate(),quotationBean.getSport(),quotationBean.getVesselId(), quotationNo });

			

			jdbcTemplate.update(DeadFreightProvisionQueryUtil.deleteCharges, new Object[] { quotationNo });

			jdbcTemplate.update(DeadFreightProvisionQueryUtil.deletePortPair, new Object[] { quotationNo });

			saveQuotationPortPair(quotationBean, quotationNo);

			quotationBean.setQuotationNo(quotationNo);
			
			if (quotationBean.getIsDraft().equals("N") ) {
				dfQuoteCretation(quotationBean, quotationNo);
			}
			
			bean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
			throw e;
		}
		list.add(quotationBean);
		bean.setlQuotationBean(list);

		return bean;
	}

	private DeadFreightProvisionResultBean dfQuoteCretation(DeadFreightProvisionBean quotationBean, String quotationNo) {
		DeadFreightProvisionResultBean bean = new DeadFreightProvisionResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Boolean flag = true;
		try {
			String userId = userDetails.getUserId();

			ArrayList chargesDetails = quotationBean.getChargesDetails();
			
			String voyage = "";
			String vessel = "";
			String pol = "";
			String payercode = "";
			String dfteus = "";
			String dfptw = "";
			String dfRate = "";
			String dfWeight = "";
			double dfAmount = 0;
			
			for (int j = 0; j < chargesDetails.size(); j++) {

				HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
				
				if(j == 0) {
					vessel = getVessel(quotationBean.getVoyage());
					pol = objchargesDetails.get("pol").toString();
					payercode = quotationBean.getPayerCode();
					dfptw = objchargesDetails.get("dfptw").toString();
					/* voyage = objchargesDetails.get("voyage").toString(); */
					/* dfteus = objchargesDetails.get("dfteus").toString(); */
					
//					dfRate = objchargesDetails.get("dfRate").toString();
//					dfWeight = objchargesDetails.get("dfWeight").toString();
//					dfAmount = Double.parseDouble(String.valueOf(objchargesDetails.get("dfAmount")));
				}
				
			}
				String dfquotationNo = generateDFQuotationNo();
				
				System.out.print(dfquotationNo + "---DF Quote No Created");
				jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertDFQuotationCreate,
						new Object[] { dfquotationNo, userId, quotationBean.getType(), quotationBean.getCurrency(), quotationBean.getCustomer(), quotationBean.getService(),
								quotationBean.getOperatorCode(), quotationBean.getOption(), quotationBean.getRemarks(), "Y", "Y",vessel, quotationBean.getVoyage(),
								pol, payercode, quotationBean.getDfTeus(), quotationBean.getDfRate(),quotationBean.getDfWeight(),quotationBean.getDfAmount(),dfptw,quotationBean.getSailingDate() });
				DFQuotationPortPair(quotationBean, dfquotationNo);
				int df = jdbcTemplate.update(DeadFreightProvisionQueryUtil.updatedfquoteno, new Object[] { dfquotationNo, quotationNo });

			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	private String getVessel(Object voyage) {

		String prevoyage = "";
		try {
			prevoyage = jdbcTemplate.queryForObject(DeadFreightProvisionQueryUtil.GET_PRE_VESSEL, new Object[] { voyage }, String.class);

		} catch (Exception e) {
		}
		return prevoyage;

	}

	private void dfJVposting(DeadFreightProvisionBean quotationBean, HashMap objchargesDetails, String userId) {
		String vessel = "";
		String voyage = "";
		String journalVoucherNo = "";
		String company = "";
		int slno = 0;
		try {
			DecimalFormat df = new DecimalFormat("#.0000");
			voyage = (String) objchargesDetails.get("voyage");

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightProvisionQueryUtil.getcompany, new Object[] { voyage });
			for (Map row : rows) {
				company = (String) row.get("company_wise");
				vessel = (String) row.get("vessel_id");
			}
			
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDateTime now = LocalDateTime.now();
			dtf.format(now);
			String str = dtf.format(now);

			journalVoucherNo = generateJournalNumber(company);
			String refernceNo = getRefernceNo(company, journalVoucherNo);
			System.out.println(":journalVoucherNo:::::::" + journalVoucherNo);
			quotationBean.setCompany(company);
			quotationBean.setJournalVoucherNo(journalVoucherNo);
			int jv = jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVHdr, quotationBean.getJournalVoucherNo(),str, quotationBean.getQuotationNo(), quotationBean.getCompany(),
					"M001", refernceNo,userId);
			if (jv > 0) {
				jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, quotationBean.getJournalVoucherNo(), "20050025", "USD", 1,
						Double.parseDouble(df.format(objchargesDetails.get("dfAmount"))) * 1, 0, quotationBean.getQuotationNo(), "",
						String.valueOf(objchargesDetails.get("voyage")), "vessel", quotationBean.getService(), "2005", "",
						Double.parseDouble(df.format(objchargesDetails.get("dfAmount"))), 0, ++slno, quotationBean.getCompany(), refernceNo,String.valueOf(objchargesDetails.get("voyage")));

				jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, quotationBean.getJournalVoucherNo(), "40000011", "USD", 1, 0,
						Double.parseDouble(df.format(objchargesDetails.get("dfAmount"))) * 1, quotationBean.getQuotationNo(), "", String.valueOf(objchargesDetails.get("voyage")),
						"vessel", quotationBean.getService(), "4000", "", 0, Double.parseDouble(df.format(objchargesDetails.get("dfAmount"))), ++slno, quotationBean.getCompany(),
						refernceNo,String.valueOf(objchargesDetails.get("voyage")));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private String getRefernceNo(String company, String journalNumber) {
		String refno = "";

		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(company)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(company)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}

	private String generateJournalNumber(String company) {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { company });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName + "MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName + "MJV";
				sJVYear = sLocnName + "MJV" + sCurrentYear;
				sJVstartingNo = sLocnName + "MJV" + sCurrentYear + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVYear = "MJV" + sCurrentYear;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + sCurrentYear + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	private String generateDFQuotationNo() {
		String quotationNoValue = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.quotationNoQuery);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("Quotation");
			}

		} catch (DataAccessException sqle) {
			sqle.printStackTrace();

		}
		return quotationNoValue;
	}

	private void DFQuotationPortPair(DeadFreightProvisionBean quotationBean, String dfquotationNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			ArrayList chargesDetails = quotationBean.getChargesDetails();

			for (int j = 0; j < chargesDetails.size(); j++) {
				int k = j;
				HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
				ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
				ArrayList handsonDataweight = (ArrayList) objchargesDetails.get("handsonweight");
				boolean flag = DFinsertQuotationCharges(dfquotationNo, k + 1, handsonData, 1);
				boolean flagweight = DFinsertQuotationWeights(dfquotationNo, k + 1, handsonDataweight, 1);

				DFinsertDFQuotationPortPair(objchargesDetails, dfquotationNo, k + 1,quotationBean);
				UserLog userLog = userlogDao.userLogForInsert(objchargesDetails, dfquotationNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objchargesDetails, userLog, null);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void insertDFQuotationPortPair(HashMap objchargesDetails, String dfquotationNo, int qppId) {
		try {

			jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertDFQuotationPortPair,
					new Object[] { qppId, dfquotationNo, String.valueOf(objchargesDetails.get("pol")), String.valueOf(objchargesDetails.get("pod")),
							String.valueOf(objchargesDetails.get("subValidfroms")), String.valueOf(objchargesDetails.get("subValidTos")),
							String.valueOf(objchargesDetails.get("premarks")) });

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
	private void DFinsertDFQuotationPortPair(HashMap objchargesDetails, String dfquotationNo, int qppId, DeadFreightProvisionBean quotationBean) {
		try {

//			jdbcTemplate.update(DeadFreightQuotationQueryUtil.insertQuotationPortPair,
//					new Object[] { qppId, dfquotationNo, String.valueOf(objchargesDetails.get("pol")), String.valueOf(objchargesDetails.get("pod")),
//							quotationBean.getService(), quotationBean.getValidFrom(), quotationBean.getValidTill(),
//							String.valueOf(objchargesDetails.get("premarks")), objchargesDetails.get("holdrelease")==null?false: objchargesDetails.get("holdrelease"),String.valueOf(objchargesDetails.get("dfptw")) });
			
			jdbcTemplate.update(DeadFreightQuotationQueryUtil.insertQuotationPortPair(qppId, dfquotationNo, String.valueOf(objchargesDetails.get("pol")), String.valueOf(objchargesDetails.get("pod")),
					String.valueOf(objchargesDetails.get("sector")), String.valueOf(objchargesDetails.get("subValidfroms")), String.valueOf(objchargesDetails.get("subValidTos")),
					String.valueOf(objchargesDetails.get("premarks")), objchargesDetails.get("holdrelease")==null?false: objchargesDetails.get("holdrelease"),String.valueOf(objchargesDetails.get("holdBy")), String.valueOf(objchargesDetails.get("holdDate")), String.valueOf(objchargesDetails.get("dftues"))));

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private boolean insertDFQuotationCharges(String dfquotationNo, int qppId, ArrayList handsonData) {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;
		try {
			for (int i = 0; i < handsonData.size(); i++) {
				HashMap handMap = (HashMap) handsonData.get(i);
				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(surName);
				if (surName != null && !surchargeCode.isEmpty()) {
					double quantityValue_M20 = checkDoubleData(String.valueOf(handMap.get("M20")));
					double quantityValue_M40 = checkDoubleData(String.valueOf(handMap.get("M40")));
					double quantityValue_M45 = checkDoubleData(String.valueOf(handMap.get("M45")));
					double quantityValue_D20 = checkDoubleData(String.valueOf(handMap.get("D20")));
					double quantityValue_D40 = checkDoubleData(String.valueOf(handMap.get("D40")));
					double quantityValue_D45 = checkDoubleData(String.valueOf(handMap.get("D45")));
					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;

					if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0) || (quantityValue_D40 != 0.0)
							|| (quantityValue_D45 != 0.0) || (quantityValue_OOG20 != 0.0) || (quantityValue_OOG40 != 0.0) || (quantityValue_R20 != 0.0)
							|| (quantityValue_R40 != 0.0) || (quantityValue_RI20 != 0.0) || (quantityValue_RI20 != 0.0)) {

						flag = true;

						jdbcTemplate.update(DeadFreightQuotationQueryUtil.insertQuotationChargesQuery,
								new Object[] { dfquotationNo, qppId, surchargeCode, quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40,
										quantityValue_D45, quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
										quantityValue_RI40 });

					}

				}

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}

	@Override
	public List<DeadFreightProvisionBean> editQuotationSummary(String quotation) throws Exception {
		List<DeadFreightProvisionBean> list = new ArrayList<>();
		List<DeadFreightProvisionBeanFile> lBean = new ArrayList<>();
		DeadFreightProvisionBean lQuotationBean = new DeadFreightProvisionBean();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightProvisionQueryUtil.fetchQuotHeader, new Object[] { quotation });

			List<String> pol = null;
			List<String> pod = null;

			for (Map row : rows) {

				lQuotationBean.setQuotationNo(checkData(quotation));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setDfTeus(checkData((String) row.get("df_teus")));
				lQuotationBean.setService(checkData((String) row.get("df_service")));
				lQuotationBean.setOperatorCode(checkData((String) row.get("slot_operator")));
				lQuotationBean.setDftype(checkData((String) row.get("dftype")));
				lQuotationBean.setOption(checkData((String) row.get("df_option")));
				lQuotationBean.setValidFrom(checkData(String.valueOf(row.get("validfrom"))));
				lQuotationBean.setValidTill(checkData(String.valueOf(row.get("validtill"))));
				lQuotationBean.setVoyage(checkData(String.valueOf(row.get("voyage"))));
				lQuotationBean.setDfTeus(checkData(String.valueOf(row.get("dfteus"))));
				lQuotationBean.setDfAmount(Double.parseDouble(String.valueOf(row.get("dfAmount"))));
				lQuotationBean.setDfWeight(checkData(String.valueOf(row.get("dfWeight"))));
				lQuotationBean.setDfRate(checkData(String.valueOf(row.get("dfrate"))));
				lQuotationBean.setCurrency(checkData((String) row.get("currency")));
				lQuotationBean.setPayerCode(checkData(String.valueOf(row.get("payercode"))));
				lQuotationBean.setCustomer(checkData((String) row.get("acctCode")));
				lQuotationBean.setCustomerName(checkData((String) row.get("customer")));
				lQuotationBean.setIsDraft(checkData((String) row.get("isDraft")));
				lQuotationBean.setDfinvoice(checkData((String) row.get("dfinvoice")));
				lQuotationBean.setPayerName(checkData((String) row.get("payername")));
				lQuotationBean.setSailingDate(checkData((String) row.get("sailDate")));
				lQuotationBean.setSport(checkData((String) row.get("sport")));
				lQuotationBean.setVesselId(checkData((String) row.get("df_vessel")));
			}

			lBean = jdbcTemplate.query(DeadFreightQuotationQueryUtil.list1, new BeanPropertyRowMapper<>(DeadFreightProvisionBeanFile.class), quotation);
			lQuotationBean.setlBean(lBean);
			lQuotationBean.setFilePath(server + "/" + quotation);

			editQuotationDetails(quotation, lQuotationBean);
			list.add(lQuotationBean);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	private void editQuotationDetails(String quotation, DeadFreightProvisionBean bean) {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<DeadFreightProvisionBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightProvisionQueryUtil.fetchPortPairView, new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				DeadFreightProvisionBean lQuotationBean = new DeadFreightProvisionBean();
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lQuotationBean.setPod(checkData(String.valueOf(row.get("pod"))));
				lQuotationBean.setPol(checkData(String.valueOf(row.get("pol"))));
				lQuotationBean.setPolIso(checkData(String.valueOf(row.get("polIso"))));
				lQuotationBean.setPodIso(checkData(String.valueOf(row.get("podIso"))));
				lQuotationBean.setPayerCode(checkData(String.valueOf(row.get("payercode"))));
				lQuotationBean.setPayername(checkData(String.valueOf(row.get("payername"))));
				lQuotationBean.setPremarks(checkData(String.valueOf(row.get("remarks"))));
				lQuotationBean.setDfptw(checkData((String) row.get("per_teu_wgt")));
				lQuotationBean.setAlloctw(checkData((String) row.get("alloctw")));
				lQuotationBean.setLdnRate(checkData((String) row.get("ldnrate")));
				lQuotationBean.setMtyRate(checkData((String) row.get("mtyrate")));
//				lQuotationBean.setVoyage(checkData(String.valueOf(row.get("voyage"))));
//				lQuotationBean.setDfTeus(checkData(String.valueOf(row.get("dfteus"))));
				
//				lQuotationBean.setDfAmount(Double.parseDouble(String.valueOf(row.get("dfAmount"))));
//				lQuotationBean.setDfWeight(checkData(String.valueOf(row.get("dfWeight"))));
//				lQuotationBean.setDfRate(checkData(String.valueOf(row.get("dfrate"))));
				
//				lQuotationBean.setValidFrom(checkData(String.valueOf(row.get("validfrom"))));
//				lQuotationBean.setValidTill(checkData(String.valueOf(row.get("validtill"))));
				lQuotationBean.setSectorCode(bean.getService());

				List portList = getServicePort(lQuotationBean.getSectorCode());
				lQuotationBean.setPortList(portList);
				ArrayList hanson = editCharges(quotation, lQuotationBean);
				//ArrayList hansonweight = editWeights(quotation, lQuotationBean);

				lQuotationBean.setHandson(hanson);
				//lQuotationBean.setHandsonweight(hansonweight);

				list.add(lQuotationBean);

				i++;
			}
			bean.setChargesDetails(list);

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	private ArrayList editWeights(String quotation, DeadFreightProvisionBean lQuotationBean) {
		ArrayList result = new ArrayList();
		result = editQuotationHandSonWeight(quotation, lQuotationBean);

		return result;

	}

	private ArrayList editQuotationHandSonWeight(String quotation, DeadFreightProvisionBean lQuotationBean) {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DeadFreightProvisionQueryUtil.GET_Weights_SUR, new Object[] { quotation, lQuotationBean.getQpp_id() });
			for (Map row : rows1) {
				map = new HashMap();
				surname = String.valueOf(row.get("sur_name"));
				map.put("Type", row.get("sur_name"));
				map.put("weight", row.get("weight"));

				hanson.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	private ArrayList editCharges(String quotation, DeadFreightProvisionBean lQuotationBean) {
		ArrayList result = new ArrayList();
		result = editQuotationHandSon(quotation, lQuotationBean);

		return result;

	}

	private ArrayList editQuotationHandSon(String quotation, DeadFreightProvisionBean lQuotationBean) {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DeadFreightProvisionQueryUtil.GET_CHARGES_SUR, new Object[] { quotation, lQuotationBean.getQpp_id() });
			for (Map row : rows1) {
				map = new HashMap();
				surname = String.valueOf(row.get("sur_name"));
				map.put("Type", row.get("sur_name"));
				map.put("M20", row.get("M20"));
				map.put("M40", row.get("M40"));
				map.put("M45", row.get("M45"));
				map.put("D45", row.get("D45"));
				map.put("D20", row.get("D20"));
				map.put("D40", row.get("D40"));

				hanson.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	private List getServicePort(String service) {
		List lQuotationBean = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.portPairQuery + "('" + service + "')", new Object[] {});

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setId((String) row.get("port_id"));
				bean.setText((String) row.get("port_id"));
				bean.setPortCode((String) row.get("port_id"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DeadFreightProvisionBean> getQuotation(String quotation) throws Exception {
		List<DeadFreightProvisionBean> lQuotationBean = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate
					.queryForList(DeadFreightProvisionQueryUtil.GET_QUOTATION + " where quotationNo like '" + quotation.toUpperCase().trim() + "%'  limit 50");

			for (Map row : rows) {
				DeadFreightProvisionBean bean = new DeadFreightProvisionBean();
				bean.setId((String) row.get("quotationNo"));
				bean.setText((String) row.get("quotationNo"));
				bean.setQuotationNo((String) row.get("quotationNo"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DeadFreightProvisionBean> searchQuoation(DeadFreightProvisionBean quotationBean) throws Exception {
		List<DeadFreightProvisionBean> lQuotationBean = new ArrayList<>();
		try {

			String quotationNo = quotationBean.getQuotationNo();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String podiso = quotationBean.getPodIso();
			String poliso = quotationBean.getPolIso();
			String validTo = quotationBean.getValidTo();
			String customerCode = quotationBean.getCustomerCode();
			String sector = quotationBean.getSector();

//			String query = " select distinct gh.invoice_no dfInvoiceNo,case when gh.bc_amount is null then 0 else gh.bc_amount end as dfInvoiceAmt,qi.gen_inv_no as excessInvoiceNo,"
//					+ " case when gh2.bc_amount is null then 0 else gh2.bc_amount end as excessInvoiceAmt,"
//					+ " case when a.df_option='1' then 'ROB' when a.df_option='2' then 'Pol Pod Wise' when a.df_option='3' then 'Legwise' end as option,"
//					+ " df_service sectorName,a.CREATED_DT,to_char(a.created_dt,'dd/mm/yyyy') createdDate,a.quotation_no quotationNo,a.remarks,a.customer, "
//					+ " case when a.customer like ('C%') then mlo.mlo_name  else v.vendor_name end as customerCode,case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft,"
//					+ " to_char(a.created_dt,'dd/mm/yyyy') createdDate,a.voyage as voyage,a.df_teus as dfTeus,a.df_rate dfRate from df_declare_quotation a join df_decl_port_pair QPP on qpp.quotation_no=a.quotation_no "
//					+ " left join quoteandinv qi on qi.quote_no= a.quotation_no left join mlo_master mlo on mlo.acct_head_code=a.customer "
//					+ " left join vendor_master v on v.acct_head_code=a.customer "
//					+ " left join (select * from generalinvoice_hdr gh1 where null_or_empty(gh1.inv_quotation)=false and gh1.invoice_no  "
//					+ " not in(select qiv.gen_inv_no from quoteandinv qiv ) ) gh on gh.inv_quotation =a.quotation_no   "
//					+ " left join generalinvoice_hdr gh2 on gh2.invoice_no = qi.gen_inv_no where a.active='Y'   "
//					+ " AND a.QUOTATION_NO=QPP.QUOTATION_NO ";
			
			String query = "with dfNor as ( "
					+ " select quot_no,df_voyage as voyage,df_invoice invNo,df_inv_amount,'DF' type from df_jv_posted where null_or_empty(df_invoice) = false "
					+ " ), dfExc as ( "
					+ " select df_ex_quot_no as quot_no,voyage,df_inv_number invNo,df_inv_amount,'Excess' type from df_excess_jv_posted dejp where null_or_empty(df_inv_number) = false "
					+ " ),invunion as ( "
					+ " select * from (select * from dfNor "
					+ " union  "
					+ " select * from dfExc) a order by voyage asc "
					+ " ),invVoyage as ( "
					+ " select quot_no,string_agg(voyage,'/') voyage,string_agg(invNo,'/') invNo from invunion group by quot_no "
					+ " ) "
					+ " select distinct a.quotation_no quotationNo,case when a.df_option='1' then 'ROB' when a.df_option='2' then 'Pol Pod Wise' when a.df_option='3' then 'Legwise' end as option, "
					+ " df_service sectorName,a.CREATED_DT,to_char(a.created_dt,'dd/mm/yyyy') createdDate,a.remarks,a.customer,case when a.customer like ('C%') then mlo.mlo_name  else v.vendor_name "
					+ " end as customerCode,case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft,to_char(a.created_dt,'dd/mm/yyyy') createdDate,"
					+ " a.voyage as voyage,a.df_teus as dfTeus,a.df_rate dfRate,case when dftype = '1' then 'Buy' else 'Sell' end as type,coalesce(inv.voyage,'-') as invVoy,coalesce(invNo,'-') invNo "
					+ " from df_declare_quotation a left join df_decl_port_pair QPP on qpp.quotation_no=a.quotation_no left join quoteandinv qi on qi.quote_no= a.quotation_no "
					+ " left join mlo_master mlo on mlo.acct_head_code=a.customer left join vendor_master v on v.acct_head_code=a.customer left join invVoyage inv on quot_no = a.quotation_no"
					+ " where a.active='Y' AND a.QUOTATION_NO=QPP.QUOTATION_NO ";
					
//					"select distinct a.quotation_no quotationNo,case when a.df_option='1' then 'ROB' when a.df_option='2' then 'Pol Pod Wise' when a.df_option='3' then 'Legwise' end as option,"
//					+ "					 df_service sectorName,a.CREATED_DT,to_char(a.created_dt,'dd/mm/yyyy') createdDate,a.remarks,a.customer, "
//					+ "					 case when a.customer like ('C%') then mlo.mlo_name  else v.vendor_name end as customerCode,case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft,"
//					+ "					 to_char(a.created_dt,'dd/mm/yyyy') createdDate,a.voyage as voyage,a.df_teus as dfTeus,a.df_rate dfRate from df_declare_quotation a left join df_decl_port_pair QPP on qpp.quotation_no=a.quotation_no "
//					+ "					 left join quoteandinv qi on qi.quote_no= a.quotation_no left join mlo_master mlo on mlo.acct_head_code=a.customer "
//					+ "					 left join vendor_master v on v.acct_head_code=a.customer "
//					+ "					 left join (select * from generalinvoice_hdr gh1 where null_or_empty(gh1.inv_quotation)=false and gh1.invoice_no  "
//					+ "					 not in(select qiv.gen_inv_no from quoteandinv qiv ) ) gh on gh.inv_quotation =a.quotation_no   "
//					+ "					 left join generalinvoice_hdr gh2 on gh2.invoice_no = qi.gen_inv_no where a.active='Y'   "
//					+ "					 AND a.QUOTATION_NO=QPP.QUOTATION_NO ";

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + "AND a.QUOTATION_NO='" + quotationNo + "'";
			}

			if (!"".equals(sector) && sector != null) {
				query = query + " AND df_service in (" + sector + ")";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD='" + pod + "' ";
			}
			
			if (!"".equals(poliso) && poliso != null) {
				query = query + " AND QPP.POLISO='" + poliso + "' ";
			}

			if (!"".equals(podiso) && podiso != null) {
				query = query + " AND QPP.PODISO='" + podiso + "' ";
			}

			if (!"".equals(customerCode) && customerCode != null) {
				query = query + " AND a.customer='" + customerCode + "' ";
			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and a.VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and a.VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}

			query = query + " order by a.CREATED_DT desc";
			 System.out.println(query);
			lQuotationBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DeadFreightProvisionBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}

	@Override
	public void deleteQuotation(String quotation) {

		jdbcTemplate.update(DeadFreightProvisionQueryUtil.deleteQuotation, new Object[] { quotation });

	}

	@Override
	public List<Map<String, Object>> excessExport(DeadFreightProvisionBean objBean) {
		List<Map<String, Object>> row = null;
		try {
			String query = "SELECT DISTINCT pol,port_sequence FROM loading_summary " + "WHERE (special='DF' OR billing_terms='DF') AND voyage_id = '" + objBean.getVoyage()
					+ "'order by port_sequence asc ";
			row = jdbcTemplate.queryForList(query);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return row;
	}

	@Override
	public List<Map<String, Object>> excesspod(DeadFreightProvisionBean objBean) {
		List<Map<String, Object>> row = null;
		try {
			String query = "select  pod,pod_seq  from loading_summary " + "where (special='DF' or billing_terms='DF') and voyage_id ='" + objBean.getVoyage()
					+ "'  order by  pod_seq  asc";
			row = jdbcTemplate.queryForList(query);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return row;
	}

	@Override
	public List<Map<String, Object>> excessloadinglist(DeadFreightProvisionBean objBean) {
		List<Map<String, Object>> row = null;
		List<Map<String, Object>> rows = null;
		List<String> lCompany = new ArrayList<>();
		String pol = "'";
		String poll = "'";
		try {

			String query = "SELECT DISTINCT pol,port_sequence FROM loading_summary " + "WHERE (special='DF' OR billing_terms='DF') AND voyage_id = '" + objBean.getVoyage()
					+ "' order by port_sequence asc ";
			rows = jdbcTemplate.queryForList(query);

			for (Map row1 : rows) {
				lCompany.add((String) row1.get("pol"));
			}

			// pol = String.join(",", lCompany);
			pol = String.join("','", lCompany);
			pol = "'" + pol + "'";

			String query1 = "SELECT * FROM crosstab(" + "  $$SELECT ls.pol AS row_name1, ls.pod AS category, no_of_teus AS value" + "  FROM loading_summary ls"
					+ "  WHERE (special = 'DF' OR billing_terms = 'DF')" + "    AND voyage_id = '" + objBean.getVoyage() + "'" + "    AND pol IN (" + pol + ")"
					+ "  GROUP BY ls.pol, ls.pod, no_of_teus" + "  ORDER BY ls.pol, ls.pod$$," + "  $$SELECT unnest(ARRAY["
					+ lCompany.stream().map(s -> "'" + s + "'").collect(Collectors.joining(",")) + "])$$)" + "AS ct (pol varchar, "
					+ lCompany.stream().map(s -> "\"" + s + "\" varchar").collect(Collectors.joining(",")) + ");";

			System.out.println(query1);

			row = jdbcTemplate.queryForList(query1);

		} catch (Exception e) {
			e.printStackTrace();

		}
		return row;
	}

	@Override
	public List<Map<String, Object>> excessTueslist(DeadFreightProvisionBean objBean) {
		List<Map<String, Object>> row = null;
		List<Map<String, Object>> rows = null;
		List<String> lCompany = new ArrayList<>();
		String pol = "'";
		String poll = "'";
		try {

			String query = "SELECT DISTINCT pol,port_sequence FROM loading_summary " + "WHERE (special='DF' OR billing_terms='DF') AND voyage_id = '" + objBean.getVoyage()
					+ "' order by port_sequence asc ";
			rows = jdbcTemplate.queryForList(query);

			for (Map row1 : rows) {
				lCompany.add((String) row1.get("pol"));
			}

			// pol = String.join(",", lCompany);
			pol = String.join("','", lCompany);
			pol = "'" + pol + "'";

			String query1 = "SELECT * FROM crosstab(" + "  $$SELECT ls.pol AS row_name1, ls.pod AS category, ROUND(total_weight) AS value" + "  FROM loading_summary ls"
					+ "  WHERE (special = 'DF' OR billing_terms = 'DF')" + "    AND voyage_id = '" + objBean.getVoyage() + "'" + "    AND pol IN (" + pol + ")"
					+ "  GROUP BY ls.pol, ls.pod, total_weight" + "  ORDER BY ls.pol, ls.pod$$," + "  $$SELECT unnest(ARRAY["
					+ lCompany.stream().map(s -> "'" + s + "'").collect(Collectors.joining(",")) + "])$$)" + "AS ct (pol varchar, "
					+ lCompany.stream().map(s -> "\"" + s + "\" varchar").collect(Collectors.joining(",")) + ");";

			System.out.println(query1);

			row = jdbcTemplate.queryForList(query1);

		} catch (Exception e) {
			e.printStackTrace();

		}
		return row;
	}

	@Override
	public List<Map<String, Object>> excessAAtotalList(DeadFreightProvisionBean objBean) {
		List<Map<String, Object>> row = null;
		List<Map<String, Object>> rows = null;
		List<String> lCompany = new ArrayList<>();
		String pol = "'";
		String poll = "'";
		try {

			String query = "SELECT DISTINCT pol,port_sequence FROM loading_summary " + "WHERE (special='DF' OR billing_terms='DF') AND voyage_id = '" + objBean.getVoyage()
					+ "' order by port_sequence asc";
			rows = jdbcTemplate.queryForList(query);

			for (Map row1 : rows) {
				lCompany.add((String) row1.get("pol"));
			}

			// pol = String.join(",", lCompany);
			pol = String.join("','", lCompany);
			pol = "'" + pol + "'";

			String query1 = "select ls.pol AS pol,SUM(no_of_teus) AS tues,ROUND(SUM(ls.total_weight)) AS weight FROM "
					+ "    loading_summary ls where (ls.special = 'DF' OR ls.billing_terms = 'DF') AND ls.voyage_id = '" + objBean.getVoyage() + "'" + "    AND ls.pol IN (" + pol
					+ ") GROUP by ls.pol,ls.port_sequence order by ls.port_sequence ";

			System.out.println(query1);

			row = jdbcTemplate.queryForList(query1);

		} catch (Exception e) {
			e.printStackTrace();

		}
		return row;
	}

	@Override
	public List<Map<String, Object>> excessImcoList(DeadFreightProvisionBean objBean) {
		List<Map<String, Object>> row = null;

		try {

			String query1 = "select ls.pol AS pol,ls.pod AS pod,ls.di20,ls.imco_20 as imco20,ls.port_sequence  FROM  "
					+ " loading_summary ls where (ls.special = 'DF' OR ls.billing_terms = 'DF') AND ls.voyage_id = '" + objBean.getVoyage() + "'"
					+ " GROUP by ls.pol,ls.di20,ls.imco_20,ls.pod,ls.port_sequence order by ls.port_sequence asc ";

			System.out.println(query1);

			row = jdbcTemplate.queryForList(query1);

		} catch (Exception e) {
			e.printStackTrace();

		}
		return row;
	}

	@Override
	public List<Map<String, Object>> excessTotalList(DeadFreightProvisionBean objBean) {
		List<Map<String, Object>> row = null;

		try {

			String query1 = "SELECT SUM(no_of_teus) AS teus,ROUND(SUM(ls.total_weight)) AS weight FROM loading_summary ls "
					+ " WHERE (ls.special = 'DF' OR ls.billing_terms = 'DF') AND ls.voyage_id = '" + objBean.getVoyage() + "'";

			System.out.println(query1);

			row = jdbcTemplate.queryForList(query1);

		} catch (Exception e) {
			e.printStackTrace();

		}
		return row;
	}

	@Override
	public List<Map<String, Object>> excessallocationlist(DeadFreightProvisionBean objBean) {
		List<Map<String, Object>> row = null;

		try {

			String query1 = "SELECT df.df_teus, df.dfweight FROM df_quotation df " + " left join df_quotation_port_pair dqpp on dqpp.quotation_no =df.quotation_no "
					+ " left JOIN loading_summary ls ON ls.voyage_id = df.df_voyage and ls.mlo=get_customer_account_code(customer) and ls.pol=dqpp.pol and ls.pod =dqpp.pod "
					+ " WHERE df.df_voyage =  '" + objBean.getVoyage() + "' and  (ls.special = 'DF' OR ls.billing_terms = 'DF') ;";

			System.out.println(query1);

			row = jdbcTemplate.queryForList(query1);

		} catch (Exception e) {
			e.printStackTrace();

		}
		return row;
	}

	@Override
	public List<Map<String, Object>> excessExportNew(DeadFreightProvisionReportBean objBean) {

		List<Map<String, Object>> row = null;
		List<DFBean> invList = new ArrayList<>();
		String whereCon = "";
		String Query = "";
		String quotNo = "";
		try {

			if (objBean.getMethod() == null || objBean.getMethod().isEmpty()) {

				if ((objBean.getVoyage() != null && objBean.getVoyage() != "") && (objBean.getCustomer() != null && objBean.getCustomer() != "")
						&& (objBean.getSector() != null && objBean.getSector() != "")) {

					whereCon = whereCon + "where result.voyage = '" + objBean.getVoyage() + "' and result.customercode = '" + objBean.getCustomer() + "' and result.sector = '"
							+ objBean.getSector() + "' ";

				} else if ((objBean.getVoyage() != null && objBean.getVoyage() != "") && ((objBean.getCustomer() != null && objBean.getCustomer() != ""))) {

					whereCon = whereCon + "where result.voyage = '" + objBean.getVoyage() + "' and result.customercode = '" + objBean.getCustomer() + "'";

				} else if ((objBean.getCustomer() != null && objBean.getCustomer() != "") && (objBean.getSector() != null && objBean.getSector() != "")) {

					whereCon = whereCon + "where result.customercode = '" + objBean.getCustomer() + "' and result.sector = '" + objBean.getSector() + "' ";

				}

				else if (objBean.getVoyage() != null && objBean.getVoyage() != "") {

					whereCon = whereCon + "where result.voyage = '" + objBean.getVoyage() + "'";

				} else if (objBean.getCustomer() != null && objBean.getCustomer() != "") {

					whereCon = whereCon + "where result.customercode = '" + objBean.getCustomer() + "'";

				} else if (objBean.getSector() != null && objBean.getSector() != "") {

					whereCon = whereCon + "where result.sector = '" + objBean.getSector() + "'";

				}

				if (objBean.getPol() != null && objBean.getPol() != "") {

					whereCon = whereCon + "and  result.pol = '" + objBean.getPol() + "'";

				}

				if (objBean.getPod() != null && objBean.getPod() != "") {
					whereCon = whereCon + "and result.pod = '" + objBean.getPod() + "'";

				}

				Query = " with excesscharges as(  select quotation_no ,pol,pod,sector,sum(m20) m20rate,sum(m40) m40rate,sum(d20) d20rate,"
						+ " sum(d40) d40rate, sum(r20) r20rate, sum(r40) r40rate,sum(imcod20) imco20rate,sum(imcod40) imco40rate,"
						+ " sum(imco51d20) imco5120rate, sum(imco51d40) imco5140rate, sum(flexid20) flexi20rate,sum(flexid40) flexi40rate"
						+ " from vw_df_quote_gfs_charges group by quotation_no ,pol,pod,sector ), " + " "
						+ " excessDec as (  select df.quotation_no,dfqpp.sector,mm.mlo_short_name as customer,df.customer as customercode,"
						+ " df.df_voyage,dfqpp.pol,dfqpp.pod dfpod,COALESCE(NULLIF(df.df_teus, ''), '0') AS df_teus,"
						+ " COALESCE(NULLIF(df.rate, ''), '0') AS dfrate ,COALESCE(NULLIF(df.df_amount, 0), 0) AS dfamount,"
						+ " COALESCE(NULLIF(df.dfweight, ''), '0') AS dfweight," + " null_or_empty(ec.m20rate,'0') m20rate,  null_or_empty(ec.m40rate,'0') as m40rate,"
						+ " null_or_empty(ec.d20rate,'0') d20rate, null_or_empty(ec.d40rate,'0') as d40rate, "
						+ " null_or_empty(ec.r20rate,'0') r20rate, null_or_empty(ec.r40rate,'0') r40rate,"
						+ " null_or_empty(ec.imco20rate,'0') imco20rate, null_or_empty(ec.imco40rate,'0') imco40rate,"
						+ " null_or_empty(ec.imco5120rate,'0') imco5120rate, null_or_empty(ec.imco5140rate,'0') imco5140rate,"
						+ " null_or_empty(ec.flexi20rate,'0') flexi20rate, null_or_empty(ec.flexi40rate,'0') flexi40rate   "
						+ " from df_quotation df   left join excesscharges ec on ec.quotation_no = df.quotation_no "
						+ " left join df_quotation_port_pair dfqpp on dfqpp.quotation_no = df.quotation_no "
						+ " left join mlo_master mm on mm.mlo_code=get_customer_account_code(df.customer)), " + " " + " loading as "
						+ " (  SELECT voyage_id, sailing_dt,mlo customercode, pol, port_sequence::int pol_seq, pod, "
						+ " pod_seq::int,sum(d20) d20,sum(r20) r20, sum(mi20+di20+ri20+oogi20) imco_20,sum(imco_20) imco51_20,"
						+ " sum(flexi_20) flexi_20,sum(d40) d40, sum(r40) r40, sum(d45) d45,sum(m20) m20, sum(m40) m40, "
						+ " sum(m45) m45,sum(imco_40) imco51_40,sum(mi40+di40+ri40+oogi40+di45) imco_40, sum(flexi_40) flexi_40,"
						+ " sum(oog_slot_loss) slotLoss, sum(no_of_teus) loadteus,sum(total_weight) loadtons, billing_terms "
						+ " FROM loading_summary ls WHERE ((special = 'DF' OR  billing_terms = 'DF') )  "
						+ " and voyage_id in (select df_voyage from excessDec) and pol in (select pol from excessDec)"
						+ " and pod in (select dfpod from excessDec) and mlo in (select get_customer_account_code(customercode) from excessDec) "
						+ " group by voyage_id,pol,port_sequence,pod,pod_seq,sailing_dt,mlo,billing_terms  " + " ORDER BY voyage_id,port_sequence::int,pod_seq::int )," + " "
						+ " detPreVoy as ( select pol_seq,pol,voyage_id from loading  order by pol_seq asc limit 1  )  , "
						+ " exVoyage as ( select * from get_pre_voyage((select voyage_id::text from detPreVoy),"
						+ " ( select pol::text from detPreVoy),(select pol_seq::int from detPreVoy)) )," + " " + " result as "
						+ " ( SELECT  '' AS sector,'' as mlo,''as customercode, ''AS vessel,'' AS voyage,pol,"
						+ " ls.port_sequence::int AS pol_seq, pod,pod_seq::int,TO_CHAR(sailing_dt, 'dd/mm/yyyy hh24:mi') AS sailingdt,"
						+ " SUM(d20) AS d20,SUM(r20) AS r20, SUM(mi20 + di20 + ri20 + oogi20) AS imco_20,SUM(imco_20) AS imco51_20,"
						+ " SUM(flexi_20) AS flexi_20,  SUM(imco_40) AS imco51_40,SUM(mi40 + di40 + ri40 + oogi40 + di45) AS imco_40,"
						+ " SUM(flexi_40) AS flexi_40, SUM(d40) AS d40,SUM(r40) AS r40,SUM(d45) AS d45, 0 AS totladen,SUM(m20) AS m20,"
						+ " SUM(m40) AS m40,SUM(m45) AS m45, 0 AS totempty,SUM(oog_slot_loss) AS slotLoss,SUM(no_of_teus) AS loadteus,"
						+ " SUM(total_weight) AS loadtons,'' as dfrate,'' AS dfweight, 0 AS dfamount, '' AS df_teus, 0 AS m20rate,0 AS m40rate,0 AS d20rate,0 AS d40rate,"
						+ " 0 AS reefer20,0 AS reefer40,0 AS imco20, 0 AS imco40,0 AS imco5120,0 AS imco5140,0 AS flexi20,"
						+ "0 AS flexi40,billing_terms  FROM loading_summary ls  left join mlo_master mm on mm.mlo_code=ls.mlo"
						+ " WHERE (special = 'DF' OR billing_terms = 'DF')  AND voyage_id IN (SELECT voyage_id FROM exVoyage)"
						+ " AND pod_seq::int > (SELECT port_sequence FROM exVoyage)  "
						+ " GROUP BY ls.voyage_id, pol,mm.mlo_short_name,ls.mlo, ls.port_sequence, pod, pod_seq, sailing_dt," + " billing_terms " + " " + " union " + " "
						+ " SELECT 	sector AS sector,customer as mlo,ed.customercode as customercode," + " COALESCE((SELECT vessel_name FROM vessel_master"
						+ " WHERE vessel_code IN (SUBSTRING(voyage_id, 0, 5))), '-') AS vessel,	voyage_id AS voyage,"
						+ " loading.pol,pol_seq,pod,pod_seq,TO_CHAR(sailing_dt, 'dd/mm/yyyy hh24:mi') AS sailingdt,"
						+ " d20,r20,	imco_20,imco51_20,flexi_20,imco51_40,imco_40,flexi_40,d40,r40,d45,"
						+ " SUM(d20 + r20 + imco_20 + imco51_20 + flexi_20 + d40 + r40 + d45) AS totladen,	"
						+ " m20,m40,m45,SUM(m20 + m40 + m45) AS totempty,slotLoss,loadteus,loadtons," + " COALESCE(NULLIF(ed.dfrate, ''), '0') AS dfrate,"
						+ " COALESCE(NULLIF(dfweight, ''), '0') AS dfweight," + " COALESCE(NULLIF(ed.dfamount, 0), 0) AS dfamount,"
						+ " COALESCE(NULLIF(df_teus, ''), '0') AS df_teus,COALESCE(NULLIF(m20rate, 0), '0') AS m20rate,"
						+ " COALESCE(NULLIF(m40rate, 0), '0') AS m40rate,COALESCE(NULLIF(d20rate, 0), '0') AS d20rate," + " COALESCE(NULLIF(d40rate, 0), '0') AS d40rate,	"
						+ " CASE WHEN null_or_empty(r20,0) > 0 THEN SUM(coalesce(r20rate,0)) ELSE 0 END AS reefer20,"
						+ " CASE WHEN null_or_empty(r40,0) > 0 THEN SUM(coalesce(r40rate,0)) ELSE 0 END AS reefer40,	"
						+ " CASE WHEN null_or_empty(imco_20,0) > 0 THEN SUM(coalesce(imco20rate,0)) ELSE 0 END AS imco20,"
						+ " CASE WHEN null_or_empty(imco_40,0) > 0 THEN SUM(coalesce(imco20rate,0)) ELSE 0 END AS imco_40,	"
						+ " CASE WHEN imco51_20 > 0 THEN SUM(imco5120rate) ELSE 0 END AS imco5120," + " CASE WHEN imco51_40 > 0 THEN SUM(imco5140rate) ELSE 0 END AS imco5140,	"
						+ " CASE WHEN flexi_20 > 0 THEN SUM(flexi20rate) ELSE 0 END AS flexi20,"
						+ " CASE WHEN flexi_40 > 0 THEN SUM(flexi40rate) ELSE 0 END AS flexi40,	billing_terms  "
						+ " FROM loading LEFT JOIN excessDec ed ON ed.df_voyage = loading.voyage_id AND loading.pol = ed.pol "
						+ " AND loading.pol = ed.pol and loading.pod=ed.dfpod and loading.customercode=get_customer_account_code(ed.customercode)"
						+ " GROUP BY sector,mlo,ed.customercode,ed.dfrate,ed.dfweight,ed.dfamount, voyage_id, loading.pol, pol_seq, pod, pod_seq, "
						+ " sailing_dt, d20, r20, imco_20, imco51_20, flexi_20, d40, r40, d45, m20, m40, m45, slotLoss,"
						+ " loadteus,  loadtons, df_teus, m20rate, m40rate, d20rate, d40rate, imco_40, imco51_40, flexi_40, billing_terms ) " + " select * from result " + whereCon
						+ " " + " ORDER BY sector,mlo,voyage,pol_seq::int,pod_seq::int";
				System.out.println("MARSALINER-listQuery: " + Query);
				

				row = jdbcTemplate.queryForList(Query);

			} else if (objBean.getMethod().equalsIgnoreCase("view")) {
				
				int count = 0;
				String flag = "",flag1 = "",exc_quotation = "", saildt1 = "", saildt2 = "", saildt3 = "", saildt4 ="";
				
				if(objBean.getSubslot().equalsIgnoreCase("BOX")) {
					
					if(objBean.getPortlist().get(0).toString().matches("SAGT|LKCMB") && objBean.getPortlist().get(1).toString().matches("INIXE")) {
					saildt1 = jdbcTemplate.queryForObject(DFQueryutil.getsailDt_SAGT_INIXE,new Object[] {objBean.getVoyage()}, String.class);
					objBean.setSaildate(saildt1);
					}
					if(objBean.getPortlist().get(0).toString().matches("INIXE") && objBean.getPortlist().get(1).toString().matches("SAGT|LKCMB")) {
					saildt2 = jdbcTemplate.queryForObject(DFQueryutil.getsailDt_INIXE_SAGT,new Object[] {objBean.getVoyage()}, String.class);
					objBean.setSaildate(saildt2);
					}
					if(objBean.getPortlist().get(0).toString().matches("SAGT|LKCMB") && objBean.getPortlist().get(1).toString().matches("INCOK")) {
					saildt3 = jdbcTemplate.queryForObject(DFQueryutil.getsailDt_SAGT_INCOK,new Object[] {objBean.getVoyage()}, String.class);
					objBean.setSaildate(saildt3);
					}
					if(objBean.getPortlist().get(0).toString().matches("INCOK") && objBean.getPortlist().get(1).toString().matches("SAGT|LKCMB")) {
					saildt4 = jdbcTemplate.queryForObject(DFQueryutil.getsailDt_INCOK_SAGT,new Object[] {objBean.getVoyage()}, String.class);
					objBean.setSaildate(saildt4);
					}
					
					String query = "select distinct df.quot_no quotation_no,get_cust_short_account(df.df_customer) customer,SUBSTRING(df.df_voyage FROM '^(.*?)\\-') vessel,"
							+ " df.df_voyage voyage,case when null_or_empty(df_invoice) = false then df_invoice else '-' end as invoice_no,"
							+ " case when null_or_empty(df_invoice) = false then to_char(gh.invoice_dt,'dd/mm/yyyy') else '-' end as invoiceDt,"
							+ " case when null_or_empty(df_invoice) = false then gh.bc_amount else 0 end as inv_amount,case when null_or_empty(df_invoice) = false then 'Approved' else 'Pending' end as status,"
							+ " 'DF' as type,'0' as dftype,case when null_or_empty(df_invoice) = false then 0 else jd.journal_debit end as prov_amount,"
							+ " (select case when count(*)>0 then 'Y' else 'N' end flag from df_quot_container_charges dqc where dqc.quotation_no = df.quot_no) chargeflag,"
							+ " (select case when count(*)>0 then 'Y' else 'N' end flag from df_decl_container_charges dqc where dqc.quotation_no = df.quot_no) chargeflag1,"
							+ " jv_no as jv_number from df_jv_posted df "
							+ " left outer join generalinvoice_hdr gh on gh.inv_quotation = df.quot_no "
							+ " left outer join journalvoucher_dtl jd on jd.journal_no = df.jv_no "
							+ " where df.df_customer = '"+objBean.getSubslot()+"' and df.df_voyage = '"+objBean.getVoyage()+"' and jd.journal_account_head = '10090018' and "
							+ " df.quot_no in (select max(d.quotation_no) from df_declare_quotation d join df_decl_port_pair ddpp on ddpp.quotation_no = d.quotation_no "
							+ " where d.dftype = '3' and (ddpp.pol similar to '%"+objBean.getPortlist().get(0).toString()+"%' or poliso = get_port_iso('"+objBean.getPortlist().get(0).toString()+"')) and (ddpp.pod similar to '%"+objBean.getPortlist().get(1).toString()+"%' or podiso = get_port_iso('"+objBean.getPortlist().get(1).toString()+"')))";
					
					invList = jdbcTemplate.query(query,new BeanPropertyRowMapper<>(DFBean.class));
				
					if(!invList.isEmpty()) {
						flag = invList.get(0).getChargeflag();
						flag1 = invList.get(0).getChargeflag1();
						if(flag.equalsIgnoreCase("Y") || flag1.equalsIgnoreCase("Y")) {
							exc_quotation = invList.get(0).getQuotation_no();
						}					
					}
					
					//provision - voyage / sector /validFrom /validTo
					if (invList.isEmpty()) {
						
						query = "select distinct df.quotation_no quotation_no,df.customer customer,case when null_or_empty(djp.df_voyage) then coalesce(df.df_vessel,'') else SUBSTRING( djp.df_voyage  FROM '^(.*?)\\-') end as vessel,"
								+ " case when null_or_empty(djp.df_voyage) then coalesce(df.voyage,'') else djp.df_voyage end as voyage,'-' as invoice_no,'-' as invoice_dt,0 as amount,"
								+ " 'Pending' as status,'DF' as type,dftype as dftype,df.df_amount as  prov_amount,(select case when count(*)>0 then 'Y' else 'N' end flag "
								+ " from df_decl_container_charges ddcc where ddcc.quotation_no = df.quotation_no) chargeflag,coalesce(jv_no,'') as jv_number "
								+ " from df_declare_quotation df "
								+ " join df_decl_port_pair ddpp on ddpp.quotation_no = df.quotation_no "
								+ " left outer join df_jv_posted djp on df.quotation_no = djp.quot_no  "
								+ " where customer = get_cust_short_account('BOX') and df.payer_code in ('P03243','P03200') and df.voyage = '"+objBean.getVoyage()+"' "
								+ " and  df.df_service = get_sector('"+objBean.getVoyage()+"') and dftype = '3' and active in ('Y') "
								+ " and to_timestamp('"+objBean.getSaildate()+"','dd/mm/yyy') between df.valid_from and df.valid_till "
								+ " and (ddpp.pol similar to '%"+objBean.getPortlist().get(0).toString()+"%' or poliso = get_port_iso('"+objBean.getPortlist().get(0).toString()+"')) and (ddpp.pod similar to '%"+objBean.getPortlist().get(1).toString()+"%' or podiso = get_port_iso('"+objBean.getPortlist().get(1).toString()+"'))";
						
						invList = jdbcTemplate.query(query,new BeanPropertyRowMapper<>(DFBean.class));
						
						if(!invList.isEmpty()) {
							flag = invList.get(0).getChargeflag();
							if(flag.equalsIgnoreCase("Y")) {
								exc_quotation = invList.get(0).getQuotation_no();
							}					
						}
						
					}
//					 Provision - sector / validFrom / validTo
					if (invList.isEmpty()) {
						
						query = "select distinct df.quotation_no quotation_no,df.customer customer,case when null_or_empty(df.df_vessel) then SUBSTRING( ?  FROM '^(.*?)\\-') else df.df_vessel end as vessel,"
								+ " case when null_or_empty(df.voyage) then ? else coalesce(df.voyage,'') end as voyage,'-' as invoice_no,'-' as invoice_dt,0 as amount,'Pending' as status,"
								+ " 'DF' as type,dftype as dftype,df.df_amount as  prov_amount,(select case when count(*)>0 then 'Y' else 'N' end flag "
								+ " from df_decl_container_charges ddcc where ddcc.quotation_no = df.quotation_no) chargeflag,"
								+ " (select jv_no from df_jv_posted djp where quot_no = df.quotation_no and djp.df_voyage = ?) as jv_number "
								+ " from df_declare_quotation df join df_decl_port_pair ddpp on ddpp.quotation_no = df.quotation_no "
								+ " where  df.quotation_no  in (select distinct quotation_no quotation from df_declare_quotation dq where customer = get_cust_short_account('BOX') "
								+ " and payer_code in ('P03243') and df_service = get_sector('"+objBean.getVoyage()+"') and dftype = '3' and active in ('Y') "
								+ " and to_timestamp('"+objBean.getSaildate()+"','dd/mm/yyy') between dq.valid_from and dq.valid_till  and null_or_empty(dq.voyage) = true "
								+ " union "
								+ " select distinct quotation_no quotation from df_declare_quotation dq where customer = get_cust_short_account('BOX') "
								+ " and payer_code in ('P03200') and df_service = get_sector('"+objBean.getVoyage()+"') and dftype = '3' and active in ('Y') "
								+ " and to_timestamp('"+objBean.getSaildate()+"','dd/mm/yyy') between dq.valid_from and dq.valid_till and null_or_empty(dq.voyage) = true) "
								+ " and (ddpp.pol similar to '%"+objBean.getPortlist().get(0).toString()+"%' or poliso = get_port_iso('"+objBean.getPortlist().get(0).toString()+"')) and (ddpp.pod similar to '%"+objBean.getPortlist().get(1).toString()+"%' or podiso = get_port_iso('"+objBean.getPortlist().get(1).toString()+"'))";
						
						invList = jdbcTemplate.query(query,new BeanPropertyRowMapper<>(DFBean.class));
						
						if(!invList.isEmpty()) {
							flag = invList.get(0).getChargeflag();
							if(flag.equalsIgnoreCase("Y")) {
								exc_quotation = invList.get(0).getQuotation_no();
							}					
						}
						
					}
					
					for(DFBean rowct:invList) {
						quotNo = rowct.getQuotation_no();
						System.out.println("Report QuotNo : "+quotNo);
						objBean.setQuotNo(quotNo);
						objBean.setExcQuot(exc_quotation);
					}
					
					Query = "select * from vw_df_report_BOX_new('" + objBean.getVoyage() + "','"+quotNo+"','"+exc_quotation+"','"+objBean.getPortlist().get(0).toString()+"','"+objBean.getPortlist().get(1).toString()+"')";
					System.out.println(Query);
				
				}else {
				
				invList = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST_JV_APPROVED,new Object[] { objBean.getCustomer(),objBean.getVoyage()},new BeanPropertyRowMapper<>(DFBean.class));
				
				if(!invList.isEmpty()) {
					flag = invList.get(0).getChargeflag();
					flag1 = invList.get(0).getChargeflag1();
					if(flag.equalsIgnoreCase("Y") || flag1.equalsIgnoreCase("Y")) {
						exc_quotation = invList.get(0).getQuotation_no();
					}					
				}
				
				// quote - customer / voyage / sector /validFrom /validTo
//				if(invList.isEmpty()) {
//				invList = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST_withSailDt,new Object[] { bean.getCustomer(),bean.getVoyageid(),bean.getVoyageid(),bean.getVoyageid() },new BeanPropertyRowMapper<>(DFBean.class));
//				}
				
				// quote - customer / voyage / sector
				if(invList.isEmpty()) {
				invList = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST,new Object[] { objBean.getCustomer(),objBean.getVoyage(),objBean.getVoyage(),objBean.getVoyage() },new BeanPropertyRowMapper<>(DFBean.class));
				
//				if(!invList.isEmpty()) {
//					flag = invList.get(0).getChargeflag();
//					if(flag.equalsIgnoreCase("Y")) {
//						exc_quotation = invList.get(0).getQuotation_no();
//					}					
//				}
				}
				
				// provision - customer / voyage / sector /validFrom /validTo
				if (invList.isEmpty()) {
					invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_withSailDt, new Object[] { objBean.getCustomer(),objBean.getVoyage(),objBean.getVoyage(),objBean.getSaildate() },new BeanPropertyRowMapper<>(DFBean.class));
					
					if(!invList.isEmpty()) {
						flag = invList.get(0).getChargeflag();
						if(flag.equalsIgnoreCase("Y")) {
							exc_quotation = invList.get(0).getQuotation_no();
						}					
					}
				}
				
				
				
				// Provision - customer / sector / validFrom / validTo
				if (invList.isEmpty()) {
					invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_1_withSailDt,
							new Object[] { objBean.getVoyage(), objBean.getVoyage(), objBean.getVoyage(), objBean.getCustomer(), objBean.getVoyage(),objBean.getSaildate() },
							new BeanPropertyRowMapper<>(DFBean.class));
					
					if(!invList.isEmpty()) {
						flag = invList.get(0).getChargeflag();
						if(flag.equalsIgnoreCase("Y")) {
							exc_quotation = invList.get(0).getQuotation_no();
						}					
					}
				}
				
				
				// Provision - sector / validFrom / validTo
				if (invList.isEmpty()) {
					invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_2_withSailDt, new Object[] { objBean.getVoyage(), objBean.getVoyage(), objBean.getVoyage(), objBean.getVoyage(),objBean.getSaildate() },
							new BeanPropertyRowMapper<>(DFBean.class));
					
					if(!invList.isEmpty()) {
						flag = invList.get(0).getChargeflag();
						if(flag.equalsIgnoreCase("Y")) {
							exc_quotation = invList.get(0).getQuotation_no();
						}					
					}
				}
				
				
				
				// quote - customer / voyage / sector
				if(invList.isEmpty()) {
				invList = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST,new Object[] { objBean.getCustomer(),objBean.getVoyage(),objBean.getVoyage(),objBean.getVoyage() },new BeanPropertyRowMapper<>(DFBean.class));
				
//				if(!invList.isEmpty()) {
//					flag = invList.get(0).getChargeflag();
//					if(flag.equalsIgnoreCase("Y")) {
//						exc_quotation = invList.get(0).getQuotation_no();
//					}					
//				}
				}
				
				
				// provision - customer / voyage / sector
				if(invList.isEmpty()) {
					invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST,new Object[] { objBean.getCustomer(),objBean.getVoyage(),objBean.getVoyage(),objBean.getVoyage() },new BeanPropertyRowMapper<>(DFBean.class));
					//count = 1;
					if(!invList.isEmpty()) {
					flag = invList.get(0).getChargeflag();
					if(flag.equalsIgnoreCase("Y")) {
						exc_quotation = invList.get(0).getQuotation_no();
					}	
					}
				}
				// quote - customer / sector
				if(invList.isEmpty()) {
					invList = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST_1,new Object[] { objBean.getVoyage(),objBean.getVoyage(),objBean.getCustomer(),objBean.getVoyage() },new BeanPropertyRowMapper<>(DFBean.class));
					//count = 2;
//					if(!invList.isEmpty()) {
//					flag = invList.get(0).getChargeflag();
//					if(flag.equalsIgnoreCase("Y")) {
//						exc_quotation = invList.get(0).getQuotation_no();
//					}	
//					}
				}
				// Provision - customer / sector
				if(invList.isEmpty()) {
					invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_1,new Object[] {objBean.getVoyage(),objBean.getVoyage(),objBean.getVoyage(), objBean.getCustomer(),objBean.getVoyage() },new BeanPropertyRowMapper<>(DFBean.class));
					//count = 3;
					if(!invList.isEmpty()) {
					flag = invList.get(0).getChargeflag();
					if(flag.equalsIgnoreCase("Y")) {
						exc_quotation = invList.get(0).getQuotation_no();
					}	
					}
				}
				// quote - sector
				if (invList.isEmpty()) {
					invList =  jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST_2, new Object[] { objBean.getVoyage(),objBean.getVoyage(),objBean.getVoyage() }, new BeanPropertyRowMapper<>(DFBean.class));
				//	count = 4;
//					if(!invList.isEmpty()) {
//					flag = invList.get(0).getChargeflag();
//					if(flag.equalsIgnoreCase("Y")) {
//						exc_quotation = invList.get(0).getQuotation_no();
//					}	
//					}
				}
				// Provision - sector
				if (invList.isEmpty()) {
					invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_2, new Object[] { objBean.getVoyage(),objBean.getVoyage(),objBean.getVoyage(),objBean.getVoyage() }, new BeanPropertyRowMapper<>(DFBean.class));
					//count = 5;
					if(!invList.isEmpty()) {
					flag = invList.get(0).getChargeflag();
					if(flag.equalsIgnoreCase("Y")) {
						exc_quotation = invList.get(0).getQuotation_no();
					}	
					}
				}
				

				if((exc_quotation.equals("-") || exc_quotation.equals(""))) {
					exc_quotation = jdbcTemplate.queryForObject(DFQueryutil.exc_prov_quot_with_sail_dt,new Object[] { objBean.getCustomer(),objBean.getVoyage(),objBean.getVoyage(),objBean.getSaildate() },String.class);					
				}
				
				if((exc_quotation.equals("-") || exc_quotation.equals(""))) {
					exc_quotation = jdbcTemplate.queryForObject(DFQueryutil.exc_prov_quot_with_sail_dt_1,new Object[] { objBean.getCustomer(),objBean.getVoyage(),objBean.getSaildate() },String.class);					
				}
				
				if((exc_quotation.equals("-") || exc_quotation.equals(""))) {
					exc_quotation = jdbcTemplate.queryForObject(DFQueryutil.exc_prov_quot_with_sail_dt_2,new Object[] { objBean.getVoyage(),objBean.getSaildate() },String.class);					
				}
				
				if((exc_quotation.equals("-") || exc_quotation.equals(""))) {
					//flag = invList.get(0).getChargeflag();
					//if(flag.equalsIgnoreCase("N")) {
						exc_quotation = jdbcTemplate.queryForObject(DFQueryutil.exc_prov_quot,new Object[] { objBean.getCustomer(),objBean.getVoyage(),objBean.getVoyage() },String.class);
					//}
				}
				
//				if((exc_quotation.equals("-") || exc_quotation.equals(""))) {
//					//if(flag.equalsIgnoreCase("N")) {
//						exc_quotation = jdbcTemplate.queryForObject(DFQueryutil.exc_quot_1,new Object[] { objBean.getCustomer(),objBean.getVoyage() },String.class);
//					//}
//				}
				
				if((exc_quotation.equals("-") || exc_quotation.equals(""))){
					//if(flag.equalsIgnoreCase("N")) {
						exc_quotation = jdbcTemplate.queryForObject(DFQueryutil.exc_prov_quot_1,new Object[] { objBean.getCustomer(),objBean.getVoyage() },String.class);
					//}
				} 
				
//				if((exc_quotation.equals("-") || exc_quotation.equals(""))){
//					//if(flag.equalsIgnoreCase("N")) {
//						exc_quotation = jdbcTemplate.queryForObject(DFQueryutil.exc_quot_2,new Object[] { objBean.getVoyage() },String.class);
//					//}
//				} 
				
				if((exc_quotation.equals("-") || exc_quotation.equals(""))){
					//if(flag.equalsIgnoreCase("N")) {
						exc_quotation = jdbcTemplate.queryForObject(DFQueryutil.exc_prov_quot_2,new Object[] { objBean.getVoyage() },String.class);
					//}
				}
				
				
				
				
				for(DFBean rowct:invList) {
					quotNo = rowct.getQuotation_no();
					System.out.println("Report QuotNo : "+quotNo);
					objBean.setQuotNo(quotNo);
					objBean.setExcQuot(exc_quotation);
				}

				
				Query = "select * from vw_df_report_with_vp_new('" + objBean.getVoyage() + "','" + objBean.getCustomer() + "','"+quotNo+"','"+exc_quotation+"')";
				System.out.println(Query);
				}
				
				row = jdbcTemplate.queryForList(Query);
				
//				if(row.isEmpty()) {
//					Query = "select * from vw_df_report_last_quot('" + objBean.getCustomer() + "')";
//					System.out.println(Query);
//					
//					row = jdbcTemplate.queryForList(Query);
//				}

			}
			
			try {
				
				auditLogDao.auditLogForInsertList("","F3774", "", "Excel");
			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return row;
	}

	@Override
	public String getPolList(DeadFreightProvisionReportBean objBean, String voyage, String customercode, String sector) {
		// TODO Auto-generated method stub
		String pols = "";
		String Query = "";
		try {

			if (objBean.getMethod() == null || objBean.getMethod().isEmpty()) {

				Query = "with a as ( select distinct pol,pol_seq,voyage from df_prov_function_new ('" + voyage + "','" + customercode + "','" + sector
						+ "') where( billing_terms = 'DF') order by voyage,pol_seq asc ) select string_agg(pol,',') from a  ";
				
				System.out.print("Get POL listQuery: " + Query);
				
				pols = jdbcTemplate.queryForObject(Query, String.class);

			} else if (objBean.getMethod().equalsIgnoreCase("view")) {
				
				
				if(objBean.getSubslot().equalsIgnoreCase("BOX")) {
				Query = " select string_agg(pol,',') pol from vw_df_report_box_new('" + objBean.getVoyage() + "','"+objBean.getQuotNo()+"','"+objBean.getExcQuot()+"','"+objBean.getPortlist().get(0).toString()+"','"+objBean.getPortlist().get(1).toString()+"') ";
				} else {
					Query =" with a as ("
							+ "select port_sequence,from_port_id from voyage_port where voyage_id = '" + objBean.getVoyage() + "' order by port_sequence asc "
							+ ") "
							+ " select string_agg(port_sequence||'-'||from_port_id,',') pol from a ";
					//Query = "select string_agg(port_sequence||'-'||from_port_id,',') pol from voyage_port where voyage_id =  '" + objBean.getVoyage() + "' order by port_sequence asc";
				}
		
				System.out.print("Get POL listQuery: " + Query);
				
				pols = jdbcTemplate.queryForObject(Query, String.class);
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return pols;
	}

	@Override
	public DeadFreightProvisionResultBean approveJvorDFquote(DeadFreightProvisionBean quotationBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String quotationNo = quotationBean.getQuotationNo();
		List<DeadFreightProvisionBean> list = new ArrayList<>();
		DeadFreightProvisionResultBean bean = new DeadFreightProvisionResultBean();
		try {

			String userId = userDetails.getUserId();

			if (quotationBean.getQuotjv().contains("JV")) {
				ArrayList chargesDetails = quotationBean.getChargesDetails();

				for (int j = 0; j < chargesDetails.size(); j++) {

					String dfquotationNo = generateDFQuotationNo();
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);

					dfJVposting(quotationBean, objchargesDetails, userId);

				}

			} else if (quotationBean.getQuotjv().contains("CA")) {
				ArrayList chargesDetails = quotationBean.getChargesDetails();

				//for (int j = 0; j < chargesDetails.size(); j++) {

					//String dfquotationNo = generateDFQuotationNo();

					dfQuoteCretation(quotationBean, "");
					int df = jdbcTemplate.update(DeadFreightProvisionQueryUtil.updateHDR, new Object[] { "N", quotationBean.getQuotationNo() });

			//	}

			}
			bean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
			throw e;
		}

		return bean;
	}

	@Override
	public DeadFreightProvisionResultBean getexcessDFInsertCount(String customer, String voyage, String quotNo) {
		// TODO Auto-generated method stub
		DeadFreightProvisionResultBean rBean = new DeadFreightProvisionResultBean();
		int flag = 0;
		try {
			String Query = "select count(*) from df_excess_jv_posted where customer = get_cust_short_account('"+customer+"') and voyage = '"+voyage+"' and df_quot = '"+quotNo+"'";
			System.out.print(Query);
			flag = jdbcTemplate.queryForInt(Query);
			
			if(flag>0) {
				rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	@Override
	public void updtaeForDFInv(double billExcess, double totamt, double surcharge,double totBillExcess,String exQuot, String cust, String voyage, String quotNo) {
		// TODO Auto-generated method stub
		int exNo = 0;
		try {
			List<Map<String,Object>> rows = jdbcTemplate.queryForList(DeadFreightProvisionQueryUtil.getId,cust,voyage,quotNo);
			
			for(Map row:rows) {
				exNo = Integer.parseInt(row.get("df_un_no").toString());
			}
			
			jdbcTemplate.update(DeadFreightProvisionQueryUtil.updateDFExcess,billExcess,totamt,surcharge,totBillExcess,exQuot,exNo,cust,voyage,quotNo);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void insertForDFInv(String customer, String voyage, String quotNo, double billExcess, double totamt, double surcharge,double totBillExcess,String exQuot) {
		// TODO Auto-generated method stub
		String query = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			query = "Insert into df_excess_jv_posted(customer,voyage,df_quot,bill_excess,excess_amt,surcharge_amt,tot_excess_amt,df_ex_quot_no) "
					+ " values(get_cust_short_account('"+customer +"'),'"+voyage +"','"+quotNo +"',"+billExcess+","+totamt+","+surcharge+","+totBillExcess+",'"+exQuot+"')";
			
			jdbcTemplate.update(query);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List getServicePortwithSeq(String voyage) {
		List lQuotationBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.portPairQuerySeq, new Object[] { voyage });

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setId((String) row.get("pol"));
				bean.setText((String) row.get("pol"));
				bean.setPortCode((String) row.get("pol"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return lQuotationBean;
	}

	@Override
	public List<CommonUtilityBean> getPortList() {
		List<CommonUtilityBean> lPortList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAgent = userDetails.isAgent();
		try {
			
			lPortList = jdbcTemplate.query(DeadFreightProvisionQueryUtil.GET_PORT, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lPortList;
	}

	@Override
	public List getportByService(String service) {
		List lQuotationBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightProvisionQueryUtil.portPairQuerySeq_withSector, new Object[] { service });

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				bean.setPortCode((String) row.get("pol"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return lQuotationBean;
	}

	@Override
	public List<DeadFreightQuotationBean> inActive(DeadFreightProvisionBean quotationBean) {
		List<DeadFreightQuotationBean> lQuotationInactiveQuotesBean = new ArrayList<>();
		try {
			
			String quotationNo = quotationBean.getQuotationNo();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String validTo = quotationBean.getValidTo();
			String customerCode = quotationBean.getCustomerCode();
			String sector = quotationBean.getSector();
			
			String query = " select distinct gh.invoice_no dfInvoiceNo,case when gh.bc_amount is null then 0 else gh.bc_amount end as dfInvoiceAmt,qi.gen_inv_no as excessInvoiceNo,"
					+ " case when gh2.bc_amount is null then 0 else gh2.bc_amount end as excessInvoiceAmt,"
					+ " case when a.df_option='1' then 'ROB' when a.df_option='2' then 'Pol Pod Wise' when a.df_option='3' then 'Legwise' end as option,"
					+ " df_service sectorName,a.CREATED_DT,to_char(a.created_dt,'dd/mm/yyyy') createdDate,a.quotation_no quotationNo,a.remarks,a.customer, "
					+ " case when a.customer like ('C%') then mlo.mlo_name  else v.vendor_name end as customerCode,case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft,"
					+ " to_char(a.created_dt,'dd/mm/yyyy') createdDate,a.voyage as voyage,a.df_teus as dfTeus,a.df_rate dfRate from df_declare_quotation a join df_decl_port_pair QPP on qpp.quotation_no=a.quotation_no "
					+ " left join quoteandinv qi on qi.quote_no= a.quotation_no left join mlo_master mlo on mlo.acct_head_code=a.customer "
					+ " left join vendor_master v on v.acct_head_code=a.customer "
					+ " left join (select * from generalinvoice_hdr gh1 where null_or_empty(gh1.inv_quotation)=false and gh1.invoice_no  "
					+ " not in(select qiv.gen_inv_no from quoteandinv qiv ) ) gh on gh.inv_quotation =a.quotation_no   "
					+ " left join generalinvoice_hdr gh2 on gh2.invoice_no = qi.gen_inv_no where a.active='N'   AND a.QUOTATION_NO=QPP.QUOTATION_NO ";

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + "AND a.QUOTATION_NO='" + quotationNo + "'";
			}

			if (!"".equals(sector) && sector != null) {
				query = query + " AND df_service in (" + sector + ")";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD='" + pod + "' ";
			}

			if (!"".equals(customerCode) && customerCode != null) {
				query = query + " AND a.customer='" + customerCode + "' ";
			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}

			query = query + " order by a.CREATED_DT desc";
			System.out.println(query);
			lQuotationInactiveQuotesBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DeadFreightQuotationBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			
		}

		return lQuotationInactiveQuotesBean;
	}

	@Override
	public void deleteFiles(String voyage, String filename) {
		// TODO Auto-generated method stub
		try {
			jdbcTemplate.update(DeadFreightProvisionQueryUtil.Delete_FILES, new Object[] { voyage, filename });	
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void insertFiles(String voyage, String filename, String pathGI) {
		// TODO Auto-generated method stub
		try {
			jdbcTemplate.update(DeadFreightProvisionQueryUtil.INSERT_FILES, new Object[] { voyage, filename, pathGI });			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List getCustomerList() {
		// TODO Auto-generated method stub
		List lQuotationBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightProvisionQueryUtil.CustomerList);

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return lQuotationBean;
	}
	
	@Override
	public List getSector() {
		// TODO Auto-generated method stub
		List lQuotationBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightProvisionQueryUtil.SectorList);

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return lQuotationBean;
	}
	
	@Override
	public List getSupplierList() {
		// TODO Auto-generated method stub
		List lQuotationBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightProvisionQueryUtil.SupplierList);

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return lQuotationBean;
	}

	@Override
	public List<DeadFreightProvisionBean> getGenVoyInfo(DeadFreightProvisionBean quotationBean) {
		// TODO Auto-generated method stub
		List<DeadFreightProvisionBean> rlist = new ArrayList<>();
		try {
			
			String query = "select * from prov_inv_voy('"+quotationBean.getQuotationNo()+"','"+quotationBean.getCustomer()+"','"+quotationBean.getSector()+"','"+quotationBean.getVoyage()+"')";

			query = query + " order by invoiceNo desc";
			System.out.println(query);
			
			rlist = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DeadFreightProvisionBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rlist;
	}

}
