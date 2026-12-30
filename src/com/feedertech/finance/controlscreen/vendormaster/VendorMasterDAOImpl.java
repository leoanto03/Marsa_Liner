package com.feedertech.finance.controlscreen.vendormaster;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerLab.labInvoiceConfirmation.LabInvoiceConfBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationDAO;
import com.feedertech.finance.controlscreen.customer.CustomerMasterQueryUtil;
import com.feedertech.master.country.CommonMsgUtil;
import com.feedertech.master.service.ServiceMasterMsgUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class VendorMasterDAOImpl implements VendorMasterDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VendorMasterDAOImpl.class);
	@Autowired
	DataSource dataSource;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	GFSVoyageIntegrationDAO gfsvoyageintegrationDAO;
	
	@Value("${report.export.files.absolutePath}")
	private String vendorfilePath;

	/*@Override
	public List getVendorMaterList() {
		List alresult = new ArrayList();
		VendorMasterBean objVendorMasterbean = null;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VendorMasterQueryUtil.sGetVendorMasterList);

			for (Map<String, Object> row : rows) {
				objVendorMasterbean = new VendorMasterBean();
				objVendorMasterbean.setVendorCode(String.valueOf(row.get("vendor_code")));
				objVendorMasterbean.setVendorName(String.valueOf(row.get("vendor_name")));

				if (String.valueOf(row.get("vENDOR_CREDIT_PERIOD_TYPE")).equals("D"))
					objVendorMasterbean.setVendorCreditPeriod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("VENDOR_CREDIT_PERIOD")))
							+ "- Days");
				else
					objVendorMasterbean.setVendorCreditPeriod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("VENDOR_CREDIT_PERIOD")))
							+ "- Months");

				if (String.valueOf(row.get("VENDOR_ACTIVE")).equals("Y"))
					objVendorMasterbean.setVendorActive("True");
				else
					objVendorMasterbean.setVendorActive("False");
				objVendorMasterbean.setCountryName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("COUNTRY_NAME"))));
				objVendorMasterbean.setVendorShortName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("VENDOR_SHORT_NAME"))));

				alresult.add(objVendorMasterbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVendorMaterList", e);
		}

		return alresult;
	}*/

	
	@Override
	public List<VendorMasterBean> getVendorMaterList()  {
/*		
		List<PortMasterBean> ObjPortMasterList = new ArrayList<PortMasterBean>();
		try {
			ObjPortMasterList = jdbcTemplate.query(PortMasterQueryUtil.GET_PORT_MASTER_LIST, new BeanPropertyRowMapper<PortMasterBean>(
					PortMasterBean.class));

			return ObjPortMasterList;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
		}*/
		
	
		List<VendorMasterBean> ObjVendorMasterList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ObjVendorMasterList= jdbcTemplate.query(VendorMasterQueryUtil.sGetVendorMasterList,  new BeanPropertyRowMapper<>(
					VendorMasterBean.class));
			
			if (ObjVendorMasterList.size() > 0) {
				for (VendorMasterBean row : ObjVendorMasterList) {
					row.setFiles(fetchFileName(row.getVendorCode().toString()));
				}
			}

			return ObjVendorMasterList;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
/*			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
*/		}finally {
	try {
		VendorMasterBean beanLog = new VendorMasterBean();
		auditLogDao.auditLogForInsertList(beanLog,"F0165","","LIST");
	} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}
           }
		return ObjVendorMasterList;
	}
	
	
	private List<VendorMasterBean> fetchFileName(String vendorCode) {
		List<VendorMasterBean> bean = new ArrayList<>();

		try {
			String filepath = vendorfilePath+"Vendor/" +vendorCode;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	VendorMasterBean bean1=new VendorMasterBean();
			        	bean1.setFilename(fileEntry.getName());
			        	bean1.setFilepath("/MARSALINER/"+filepath);
			        	bean1.setVendorCode(vendorCode);
						bean.add(bean1);
			           
			        }
			    }
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	
	@Override
	public List getCurrencyList() {
		List alCurrencyList = new ArrayList();
		VendorMasterBean objVendorMasterbean = null;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VendorMasterQueryUtil.sGetCurrencyList);

			for (Map<String, Object> row : rows) {
				objVendorMasterbean = new VendorMasterBean();
				objVendorMasterbean.setId(row.get("id").toString());
				objVendorMasterbean.setText(row.get("text").toString());
				alCurrencyList.add(objVendorMasterbean);
			}
		} catch (Exception ae) {
			//LOGGER.error("Error in getCurrencyList", ae);
		}
		return alCurrencyList;
	}

	@Override
	public List getCountryList() {
		List alCountryList = new ArrayList();
		VendorMasterBean objVendorMasterbean = null;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VendorMasterQueryUtil.sGetCountryList);

			for (Map<String, Object> row : rows) {
				objVendorMasterbean = new VendorMasterBean();
				objVendorMasterbean.setId(row.get("id").toString());
				objVendorMasterbean.setText(row.get("text").toString());
				alCountryList.add(objVendorMasterbean);
			}
		} catch (Exception ae) {
			//LOGGER.error("Error in getCountryList", ae);
		}
		return alCountryList;
	}
	
	@Override
	public List getCountryCodeList() {
		List alCountryList = new ArrayList();
		VendorMasterBean objVendorMasterbean = null;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VendorMasterQueryUtil.getCountryCodeList);

			for (Map<String, Object> row : rows) {
				objVendorMasterbean = new VendorMasterBean();
				objVendorMasterbean.setId(row.get("id").toString());
				objVendorMasterbean.setText(row.get("text").toString());
				alCountryList.add(objVendorMasterbean);
			}
		} catch (Exception ae) {
			//LOGGER.error("Error in getCountryList", ae);
		}
		return alCountryList;
	}

	@Override
	public double getExchangerate(String currencyCode) {
		double exchangeRate = 0.0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List rows = jdbcTemplate.queryForList(VendorMasterQueryUtil.sGetExchangeRate, new Object[] { currencyCode }, Double.class);
			if (rows.size() != 0) {
				exchangeRate = Double.parseDouble(rows.get(0).toString());
			}

		} catch (Exception e) {
			//LOGGER.error("Error in getExchangeRateValue", e);
		}
		return exchangeRate;
	}

	@Override
	public boolean sInsertVendorMasterDetails(VendorMasterDTOBean objBean) {
		System.out.println("subslot+++++++++++++++++++++++++++" + objBean.getSubSlot());
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		int value = 0;
		char vendorCreditPeriodType, vendorActive;
		String vendorType = "", jvvendorType = "";
		String autogeneratevendorCode = "", bunkerSupplier = "",creditAmtType=null;
		double vendorCreditLimit = 0.0;
		int vendorCreditPeriod = 0;
		float vendorCreditamount;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			autogeneratevendorCode = jdbcTemplate.queryForObject(VendorMasterQueryUtil.sAutoGenerateNumber, String.class);

			if (objBean.getVendorCreditLimit().isEmpty()) {
				vendorCreditLimit = 0.0;
			} else {
				vendorCreditLimit = Double.parseDouble(objBean.getVendorCreditLimit());
			}

			double exchangeRate = Double.parseDouble(objBean.getExchangeRate());
			System.out.println(objBean.getVendorType());
			if (objBean.getVendorType()!=null && !objBean.getVendorType().isEmpty()) {
				vendorType = "V";
			}
			System.out.println("subslot+++++++++++++++++++++++++++" + objBean.getSlotOperator());
			if (objBean.getSlotOperator()!=null && !objBean.getSlotOperator().isEmpty()) {
				if (vendorType.isEmpty()) {
					vendorType = "SO";
				} else {
					vendorType += "," + "SO";
				}
			}

			if (objBean.getSubSlot()!=null && !objBean.getSubSlot().isEmpty()) {
				if (vendorType.isEmpty()) {
					vendorType = "SS";
				} else {
					vendorType += "," + "SS";
				}
			}
			if (objBean.getVesselOperator()!=null && !objBean.getVesselOperator().isEmpty()) {
				if (vendorType.isEmpty()) {
					vendorType = "VO";
				} else {
					vendorType += "," + "VO";
				}
			}
			if (objBean.getJvPartner()!=null && !objBean.getJvPartner().isEmpty()) {
				if (vendorType.isEmpty()) {
					vendorType = "JP";
				} else {
					vendorType += "," + "JP";
				}
			}
			if (objBean.getServicePartner()!=null && !objBean.getServicePartner().isEmpty()) {
				if (vendorType.isEmpty()) {
					vendorType = "SP";
				} else {
					vendorType += "," + "SP";
				}

			}
			if (objBean.getAgent()!=null && !objBean.getAgent().isEmpty()) {
				if (vendorType.isEmpty()) {
					vendorType = "A";
				} else {
					vendorType += "," + "A";
				}

			}

			if (objBean.getJvTypeShareRVC()!=null && !objBean.getJvTypeShareRVC().isEmpty()) {
				if (jvvendorType.isEmpty()) {
					jvvendorType = "R";
				}
			}
			if (objBean.getJvTypeCost()!=null && !objBean.getJvTypeCost().isEmpty()) {
				if (jvvendorType.isEmpty()) {
					jvvendorType = "C";
				} else {
					jvvendorType += "," + "C";
				}
			}
			if (objBean.getJvTypeSlotSwap()!=null && !objBean.getJvTypeSlotSwap().isEmpty()) {
				if (jvvendorType.isEmpty()) {
					jvvendorType = "S";
				} else {
					jvvendorType += "," + "S";
				}
			}
			if (objBean.getJvTypeSlotSwap()!=null && !objBean.getJvTypeDeadFreight().isEmpty()) {
				if (jvvendorType.isEmpty()) {
					jvvendorType = "D";
				} else {
					jvvendorType += "," + "D";
				}
			}
			if (objBean.getVendorActive()!=null && !objBean.getVendorActive().isEmpty()) {
				vendorActive = 'Y';
			} else {
				vendorActive = 'N';
			}
			
			
			if (objBean.getVendorCreditPeriod()!=null && objBean.getVendorCreditPeriod().isEmpty()) {
				vendorCreditPeriod = 0;
			} else {
				vendorCreditPeriod = Integer.parseInt(objBean.getVendorCreditPeriod());
			}
			if (objBean.getVendorCreditPeriodType().equalsIgnoreCase("DAYS")) {
				vendorCreditPeriodType = 'D';
			} else {
				vendorCreditPeriodType = 'M';
			}
			if (objBean.getVendorCreditAmount()!=null && objBean.getVendorCreditAmount().isEmpty()) {
				vendorCreditamount = 0;
			} else {
				vendorCreditamount = Float.parseFloat(objBean.getVendorCreditAmount());
			}
			
			if (objBean.getVendorCreditAmtType()!=null && !objBean.getVendorCreditAmtType().trim().isEmpty()) {
				creditAmtType = objBean.getVendorCreditAmtType();
				
			} else {
				creditAmtType=null;
			}

			if (objBean.getBunkerSupplier()!=null && !objBean.getBunkerSupplier().isEmpty()) {
				bunkerSupplier = "Y";
			} else {
				bunkerSupplier = "N";
			}
			objBean.setVendorCode(autogeneratevendorCode);
			/*
			 * String accountheadtype = "%V" +
			 * (CommonExcelUtils.getOnlyStrings(objBean.getVendorName())) + "%";
			 * int count =
			 * jdbcTemplate.queryForInt(VendorMasterQueryUtil.CHECKEXISTSACCOUNTHEAD
			 * , new Object[] { accountheadtype }); accountheadtype = "V" +
			 * (CommonExcelUtils.getOnlyStrings(objBean.getVendorName())) + "";
			 * count = count + 1; if (count > 0 && count < 9) { accountheadtype
			 * = accountheadtype + "000" + count; } else if (count >= 9 && count
			 * < 99) { accountheadtype = accountheadtype + "00" + count; } else
			 * { accountheadtype = accountheadtype + "0" + count; }
			 */
			String vendorName = "V" + (CommonExcelUtils.getOnlyStrings(objBean.getVendorName()));
			String accountheadtype = jdbcTemplate.queryForObject(VendorMasterQueryUtil.CHECKEXISTSACCOUNTHEAD, new Object[] { vendorName ,vendorName},
					String.class);
			accountheadtype=vendorName+accountheadtype;
			System.out.println("vendor acct_head_code=" + accountheadtype);

			int i = jdbcTemplate.queryForInt(VendorMasterQueryUtil.sCheckVendorNameandShortName,
					new Object[] { objBean.getVendorName(), objBean.getVendorShortName() });
			
			if (i == 0) {

				String query = "INSERT INTO VENDOR_MASTER ( VENDOR_CODE ,VENDOR_NAME, VENDOR_ADDRESS , VENDOR_ADDRESS1, VENDOR_COUNTRY_ID,"
						+ " VENDOR_OFF_TEL_NUM, VENDOR_FAX_NUM , VENDOR_EMAIL , VENDOR_TELEX_NUM , VENDOR_CREDIT_LIMIT, VENDOR_CURR_CODE, "
						+ "VENDOR_EXG_RATE, VENDOR_CONTACT_PERSON, VENDOR_CONTACT_EMAIL, VENDOR_CONTACT_TEL_NUM, VENDOR_CONTACT_FAX_NUM,"
						+ " VENDOR_TYPE, VENDOR_JV_TYPE, VENDOR_ACTIVE,VENDOR_CREDIT_PERIOD, VENDOR_CREDIT_PERIOD_TYPE, VENDOR_CREDIT_AMT,"
						+ "VENDOR_CREDIT_AMT_TYPE,BENE_BANK_ACCT_NUM, BENE_BANK_ACCT_NAME, BENE_ADDRESS, BENE_SWIFT_CODE, CORRES_BANK_ACCT_NUM,"
						+ "CORRES_BANK_ACCT_NAME, CORRES_BANK_ACCT_ADDR, CORRES_BANK_SWIFT_CODE,VENDOR_SHORT_NAME,BUNKER_SUPPLIER,Acct_head_code,"
						+ "CREATED_BY,CREATED_DATE,VAT_NO,related_party ) values (?,?,?,?,?,"
						+ "?,?,?,?,?,"
						+ "?,?,?,?,?,"
						+ "?,?,?,?,?,"
						+ "?,?,?,?,?,"
						+ "?,?,?,?,?,"
						+ "?,?,?,?,?,now(),?,?)";
				
System.out.println("Vendor Credit Type="+creditAmtType);
				value = jdbcTemplate.update(query,new Object[]{autogeneratevendorCode,objBean.getVendorName().trim().toUpperCase(),objBean.getVendorAddress(), objBean.getVendorAddress1(), objBean.getCountryId()
						, objBean.getVendorOfficTelephno(), objBean.getVendorFaxNumber(), objBean.getVendorEmail(), objBean.getTelexNo(), vendorCreditLimit
						, objBean.getCurrencyCode(), exchangeRate, objBean.getVendorContactPerson(), objBean.getVendorContactEmail(), objBean.getVendorContactTelephno()
						, objBean.getVendorContactFaxNumber(), vendorType, jvvendorType, vendorActive, vendorCreditPeriod, vendorCreditPeriodType, vendorCreditamount
						, creditAmtType, objBean.getBeneBankAcctNumber(), objBean.getBeneBankAcctName(), objBean.getBeneAddress()
						, objBean.getBeneSwiftCode(), objBean.getCorressBankAccountNumber(), objBean.getCorressBankAccountName(), objBean.getCorressBankAccountAddr()
						, objBean.getCorressBankSwiftCode(), objBean.getVendorShortName().trim().toUpperCase() ,bunkerSupplier ,accountheadtype ,userDetails.getUserId(),objBean.getVatNo(),objBean.getRelatedParty()});
				if (value != 0) {
				
					UserLog userLog = userlogDao.userLogForInsert(objBean, autogeneratevendorCode, userDetails.getUserId());
					auditLogDao.auditLogForInsert(objBean, userLog, null);
					isSuccess = true;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return isSuccess;
	}

	@Override
	public VendorMasterResultBean sUpdateVendorMasterDetails(VendorMasterDTOBean objBean) throws CustomException {
		boolean isSuccess = false;
		String bunkerSupplier = "", vendorType = "", jvvendorType = "",creditAmtType=null;
		float vendorCreditamount = 0;
		char vendorActive, vendorCreditPeriodType;
		int vendorCreditPeriod;
		double vendorCreditLimit;
		String vendorCode  = objBean.getVendorCode();
		VendorMasterDTOBean objvendorBeanOld = sgetEditVendorList(vendorCode);
		VendorMasterResultBean rsltBean = new VendorMasterResultBean();
		rsltBean.setSuccess(false);
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			double exchangeRate = Double.parseDouble(objBean.getExchangeRate());
			if (objBean.getVendorCreditLimit().isEmpty()) {
				vendorCreditLimit = 0.0;
			} else {
				vendorCreditLimit = Double.parseDouble(objBean.getVendorCreditLimit());
			}
			if (objBean.getVendorType().equalsIgnoreCase("Y")) {
				vendorType = "V";
			}
			if (objBean.getSlotOperator().equalsIgnoreCase("Y")) {
				if (vendorType.isEmpty()) {
					vendorType = "SO";
				} else {
					vendorType += "," + "SO";
				}

			}

			if (objBean.getSubSlot().equalsIgnoreCase("Y")) {
				if (vendorType.isEmpty()) {
					vendorType = "SS";
				} else {
					vendorType += "," + "SS";
				}

			}
			if (objBean.getVesselOperator().equalsIgnoreCase("Y")) {
				if (vendorType.isEmpty()) {
					vendorType = "VO";
				} else {
					vendorType += "," + "VO";
				}

			}
			if (objBean.getJvPartner().equalsIgnoreCase("Y")) {
				if (vendorType.isEmpty()) {
					vendorType = "JP";
				} else {
					vendorType += "," + "JP";
				}
			}
			if (objBean.getServicePartner().equalsIgnoreCase("Y")) {
				if (vendorType.isEmpty()) {
					vendorType = "SP";
				} else {
					vendorType += "," + "SP";
				}

			}
			if (objBean.getAgent().equalsIgnoreCase("Y")) {
				if (vendorType.isEmpty()) {
					vendorType = "A";
				} else {
					vendorType += "," + "A";
				}

			}

			if (objBean.getJvTypeShareRVC().equalsIgnoreCase("Y")) {
				if (jvvendorType.isEmpty()) {
					jvvendorType = "R";
				}
			}
			if (objBean.getJvTypeCost().equalsIgnoreCase("Y")) {
				if (jvvendorType.isEmpty()) {
					jvvendorType = "C";
				} else {
					jvvendorType += "," + "C";
				}
			}
			if (objBean.getJvTypeSlotSwap().equalsIgnoreCase("Y")) {
				if (jvvendorType.isEmpty()) {
					jvvendorType = "S";
				} else {
					jvvendorType += "," + "S";
				}
			}
			if (objBean.getJvTypeDeadFreight().equalsIgnoreCase("Y")) {
				if (jvvendorType.isEmpty()) {
					jvvendorType = "D";
				} else {
					jvvendorType += "," + "D";
				}
			}

			if (objBean.getBunkerSupplier().equalsIgnoreCase("Y")) {
				bunkerSupplier = "Y";
			} else {
				bunkerSupplier = "N";
			}

			if (objBean.getVendorActive().equalsIgnoreCase("Y")) {
				vendorActive = 'Y';
			} else {
				vendorActive = 'N';
			}
			if (objBean.getVendorCreditPeriod().isEmpty()) {
				vendorCreditPeriod = 0;
			} else {
				vendorCreditPeriod = Integer.parseInt(objBean.getVendorCreditPeriod());
			}
			if (objBean.getVendorCreditPeriodType().equalsIgnoreCase("DAYS")) {
				vendorCreditPeriodType = 'D';
			} else {
				vendorCreditPeriodType = 'M';
			}
			if (objBean.getVendorCreditAmount().isEmpty()) {
				vendorCreditamount = 0;
			} else {
				vendorCreditamount = Float.parseFloat(objBean.getVendorCreditAmount());
			}
			
			
			if (objBean.getVendorCreditAmtType()!=null && !objBean.getVendorCreditAmtType().trim().isEmpty()) {
				System.out.println("credit type iff");
				creditAmtType = objBean.getVendorCreditAmtType();
				
			} else {
				System.out.println("credit type eisel");
				creditAmtType=null;
			}
			
			int i = jdbcTemplate.queryForInt(VendorMasterQueryUtil.sCheckUpdateVendorNameandShortName, new Object[] { objBean.getVendorCode(),
					objBean.getVendorName(), objBean.getVendorShortName() });
			if(i==0 && !(objvendorBeanOld.getVendorShortName().equalsIgnoreCase(objBean.getVendorShortName())) ){
				i = jdbcTemplate.queryForInt(VendorMasterQueryUtil.check_voyage_operator, new Object[] {   objvendorBeanOld.getVendorShortName() });
				rsltBean.setMessage("Dependencies exists for previous Short Name!");
			}
			if (i == 0) {
				
				
				String query = " Update VENDOR_MASTER set  VENDOR_NAME = ?, VENDOR_ADDRESS =?,VENDOR_ADDRESS1 = ?,VENDOR_COUNTRY_ID =?, "
						+" VENDOR_OFF_TEL_NUM = ?,VENDOR_FAX_NUM =?,VENDOR_EMAIL =?,VENDOR_TELEX_NUM =?, "
						+  "VENDOR_CREDIT_LIMIT =?, VENDOR_CURR_CODE= ?, VENDOR_EXG_RATE =?,VENDOR_CONTACT_PERSON =?,VENDOR_CONTACT_EMAIL =?,"
						+" VENDOR_CONTACT_TEL_NUM =? ,VENDOR_CONTACT_FAX_NUM= ?,VENDOR_TYPE =?,VENDOR_JV_TYPE =?,"
						+ "VENDOR_ACTIVE= ?,VENDOR_CREDIT_PERIOD=?,VENDOR_CREDIT_PERIOD_TYPE=?,VENDOR_CREDIT_AMT =?,VENDOR_CREDIT_AMT_TYPE= ?,"
						+  "BENE_BANK_ACCT_NUM=?,BENE_BANK_ACCT_NAME= ?, BENE_ADDRESS=? , BENE_SWIFT_CODE= ?,CORRES_BANK_ACCT_NUM=?,"
						+ " CORRES_BANK_ACCT_NAME=?,CORRES_BANK_ACCT_ADDR=?,CORRES_BANK_SWIFT_CODE=?,VENDOR_SHORT_NAME=?, "
						+ "BUNKER_SUPPLIER=?,VAT_NO=?, related_party = ?   WHERE VENDOR_CODE =?";

				value = jdbcTemplate.update(query,new Object[]{objBean.getVendorName().trim().toUpperCase() ,objBean.getVendorAddress(), objBean.getVendorAddress1(),objBean.getCountryId(),
						objBean.getVendorOfficTelephno(),objBean.getVendorFaxNumber(),objBean.getVendorEmail(),objBean.getTelexNo(),vendorCreditLimit,
						objBean.getCurrencyCode(),exchangeRate,objBean.getVendorContactPerson(),objBean.getVendorContactEmail(),objBean.getVendorContactTelephno() ,
						objBean.getVendorContactFaxNumber(), vendorType,jvvendorType,vendorActive,
						vendorCreditPeriod,vendorCreditPeriodType,vendorCreditamount,creditAmtType,objBean.getBeneBankAcctNumber(),objBean.getBeneBankAcctName(),
						objBean.getBeneAddress(),objBean.getBeneSwiftCode(),objBean.getCorressBankAccountNumber(),objBean.getCorressBankAccountName(),
						objBean.getCorressBankAccountAddr(),objBean.getCorressBankSwiftCode(),objBean.getVendorShortName().trim().toUpperCase(),
						bunkerSupplier,objBean.getVatNo(),objBean.getRelatedParty(), objBean.getVendorCode() });
				if (value != 0) {
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					UserLog userLog = userlogDao.userLogForUpdate(objvendorBeanOld, objBean, objBean.getVendorCode(), userDetails.getUserId());
					auditLogDao.auditLogForUpdate(objvendorBeanOld, objBean, userLog, null);
					isSuccess = true;
					rsltBean.setSuccess(true);
					rsltBean.setVendorCode(objBean.getVendorCode());
				}
			}
			
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Update Vendor Details", e);

		}
		return rsltBean;
	}

	
	public VendorMasterDTOBean getVendorDetails(String vendorCode) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			VendorMasterDTOBean objBean = jdbcTemplate.queryForObject(VendorMasterQueryUtil.sGetVendorMasterDetails, new Object[] { vendorCode },
					new BeanPropertyRowMapper<>(VendorMasterDTOBean.class));
			return objBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting currency");
		}
	}

	@Override
	public boolean sDeleteVendorMasterDetails(String vendorCode) {
		boolean isSuccess = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			VendorMasterDTOBean objBean = getVendorDetails(vendorCode);
			value = jdbcTemplate.update(VendorMasterQueryUtil.delete_file, vendorCode);
			value = jdbcTemplate.update(VendorMasterQueryUtil.sDeleteVendorMasterDetails, vendorCode);
			deleteSavedFile(vendorCode);
			if (value != 0) {
				isSuccess = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(objBean, objBean.getVendorCode(), userDetails.getUserId());
				auditLogDao.auditLogForDelete(objBean, userLog, null);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	//Delete folder
		public void deleteSavedFile(String vendorCode) {
			try {
				String filepath = vendorfilePath+"Vendor/" +vendorCode;
				File folder = new File(filepath);
				if (folder.listFiles() != null) {
					for (File fileEntry : folder.listFiles()) {
						if (fileEntry.isDirectory()) {

						} else {
							fileEntry.delete();
						}
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	@Override
	public VendorMasterDTOBean sgetEditVendorList(String vendorCode) {
		VendorMasterDTOBean objVendorMasterDTOBean = null;
		String vendorTypeResult, jvvendorTypeResult;
		List<VendorMasterDTOBean> fileList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map rows = jdbcTemplate.queryForMap(VendorMasterQueryUtil.sGetVendorMasterDetails, vendorCode);

			objVendorMasterDTOBean = new VendorMasterDTOBean();
			objVendorMasterDTOBean.setVendorCode(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_CODE")));
			objVendorMasterDTOBean.setVendorName(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_NAME")));

			objVendorMasterDTOBean.setVendorAddress(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_ADDRESS")));
			objVendorMasterDTOBean.setVendorAddress1(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_ADDRESS1")));

			objVendorMasterDTOBean.setCountryId(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_COUNTRY_ID")));
			objVendorMasterDTOBean.setVendorOfficTelephno(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_OFF_TEL_NUM")));
			objVendorMasterDTOBean.setVendorFaxNumber(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_FAX_NUM")));
			objVendorMasterDTOBean.setVendorEmail(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_EMAIL")));
			objVendorMasterDTOBean.setTelexNo(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_TELEX_NUM")));

			objVendorMasterDTOBean.setVendorCreditLimit(CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("VENDOR_CREDIT_LIMIT"))));
			objVendorMasterDTOBean.setCurrencyCode(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_CURR_CODE")));
			objVendorMasterDTOBean.setExchangeRate(CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("VENDOR_EXG_RATE"))));
			objVendorMasterDTOBean.setVendorContactPerson(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_CONTACT_PERSON")));
			objVendorMasterDTOBean.setVendorContactEmail(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_CONTACT_EMAIL")));
			objVendorMasterDTOBean.setVendorContactTelephno(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_CONTACT_TEL_NUM")));
			objVendorMasterDTOBean.setVendorContactFaxNumber(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_CONTACT_FAX_NUM")));
			

			vendorTypeResult = CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_TYPE"));
			String[] vendor = vendorTypeResult.split(",");
			for (String vendorTypes : vendor) {
				if (vendorTypes.equalsIgnoreCase("")) {
					objVendorMasterDTOBean.setVendorType("N");
				}
				if (vendorTypes.equalsIgnoreCase("V")) {
					objVendorMasterDTOBean.setVendorType("Y");
				}
				if (vendorTypes.equalsIgnoreCase("A")) {
					objVendorMasterDTOBean.setAgent("Y");
				}
				if (vendorTypes.equalsIgnoreCase("SP")) {
					objVendorMasterDTOBean.setServicePartner("Y");
				}
				if (vendorTypes.equalsIgnoreCase("JP")) {
					objVendorMasterDTOBean.setJvPartner("Y");
				}
				if (vendorTypes.equalsIgnoreCase("SO")) {
					objVendorMasterDTOBean.setSlotOperator("Y");
				}

				if (vendorTypes.equalsIgnoreCase("SS")) {
					objVendorMasterDTOBean.setSubSlot("Y");
				}
				if (vendorTypes.equalsIgnoreCase("VO")) {
					objVendorMasterDTOBean.setVesselOperator("Y");
				}
			}
			jvvendorTypeResult = CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_JV_TYPE"));
			String jv[] = jvvendorTypeResult.split(",");
			for (String jvTypes : jv) {
				if (jvTypes.equalsIgnoreCase("C")) {
					objVendorMasterDTOBean.setJvTypeCost("Y");
				}
				if (jvTypes.equalsIgnoreCase("D")) {
					objVendorMasterDTOBean.setJvTypeDeadFreight("Y");
				}
				if (jvTypes.equalsIgnoreCase("R")) {
					objVendorMasterDTOBean.setJvTypeShareRVC("Y");
				}
				if (jvTypes.equalsIgnoreCase("S")) {
					objVendorMasterDTOBean.setJvTypeSlotSwap("Y");
				}
			}

			objVendorMasterDTOBean.setVendorActive(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_ACTIVE")));
			objVendorMasterDTOBean.setVendorCreditPeriod(CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("VENDOR_CREDIT_PERIOD"))));

			if (CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_CREDIT_PERIOD_TYPE")).equalsIgnoreCase("D")) {
				objVendorMasterDTOBean.setVendorCreditPeriodType("Days");
			} else {
				objVendorMasterDTOBean.setVendorCreditPeriodType("Months");
			}

			objVendorMasterDTOBean.setVendorCreditAmount(CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("VENDOR_CREDIT_AMT"))));
			objVendorMasterDTOBean.setVendorCreditAmtType(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_CREDIT_AMT_TYPE")));

			objVendorMasterDTOBean.setBeneBankAcctNumber(CommonExcelUtils.checkEmptyString((String) rows.get("BENE_BANK_ACCT_NUM")));
			objVendorMasterDTOBean.setBeneBankAcctName(CommonExcelUtils.checkEmptyString((String) rows.get("BENE_BANK_ACCT_NAME")));
			objVendorMasterDTOBean.setBeneAddress(CommonExcelUtils.checkEmptyString((String) rows.get("BENE_ADDRESS")));

			objVendorMasterDTOBean.setBeneSwiftCode(CommonExcelUtils.checkEmptyString((String) rows.get("BENE_SWIFT_CODE")));
			objVendorMasterDTOBean.setCorressBankAccountNumber(CommonExcelUtils.checkEmptyString((String) rows.get("CORRES_BANK_ACCT_NUM")));
			objVendorMasterDTOBean.setCorressBankAccountName(CommonExcelUtils.checkEmptyString((String) rows.get("CORRES_BANK_ACCT_NAME")));
			objVendorMasterDTOBean.setCorressBankAccountAddr(CommonExcelUtils.checkEmptyString((String) rows.get("CORRES_BANK_ACCT_ADDR")));

			objVendorMasterDTOBean.setCorressBankSwiftCode(CommonExcelUtils.checkEmptyString((String) rows.get("CORRES_BANK_SWIFT_CODE")));
			objVendorMasterDTOBean.setVendorShortName(CommonExcelUtils.checkEmptyString((String) rows.get("VENDOR_SHORT_NAME")));
			objVendorMasterDTOBean.setBunkerSupplier(CommonExcelUtils.checkEmptyString((String) rows.get("BUNKER_SUPPLIER")));
			objVendorMasterDTOBean.setVatNo(CommonExcelUtils.checkEmptyString((String) rows.get("VAT_NO")));
			
			objVendorMasterDTOBean.setRelatedParty(CommonExcelUtils.checkEmptyString((String) rows.get("relatedParty")));
			
			fileList = jdbcTemplate.query(VendorMasterQueryUtil.getFileList, new Object[] { vendorCode },new BeanPropertyRowMapper<>(VendorMasterDTOBean.class));
			objVendorMasterDTOBean.setFileList(fileList);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objVendorMasterDTOBean;
	}

	@Override
	public VendorMasterResultBean checkVesselOperatorExists(String vendorCode) {
		VendorMasterResultBean resBean = new VendorMasterResultBean();
		resBean.setSuccess(false);
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Boolean count = jdbcTemplate.queryForObject(VendorMasterQueryUtil.CHECK_VO_FOR_VESSEL, new Object[] { vendorCode}, Boolean.class);

			if (count!=null && count==true) {
				resBean.setSuccess(true);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resBean;
	}



	@Override
	public void insertFiles(String vendorCode, String originalFilename, String filepath) {
		try {
			jdbcTemplate.update(VendorMasterQueryUtil.INSERT_FILES, new Object[] { vendorCode, originalFilename, filepath });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}



	@Override
	public String getVendorCode(String vendorShortName) {
		String vendorCode = jdbcTemplate.queryForObject(VendorMasterQueryUtil.GET_VENDOR_CODE, new Object[] { vendorShortName }, String.class);
		return vendorCode;
	}


	@Override
	public boolean delete(VendorMasterDTOBean objvendor) {
		// TODO Auto-generated method stub
		boolean isdeleted = false;

		try {
			deleteSavedFiles(objvendor.getVendorCode(),objvendor.getFilename());
			jdbcTemplate.update(VendorMasterQueryUtil.delete_Files, objvendor.getVendorCode(),objvendor.getFilename());
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}
	
	//Delete an particular file in the folder
		public void deleteSavedFiles(String vendorCode,String filename) {
			try {
				
				String filepath = vendorfilePath+"Vendor/" +vendorCode;
				String path = filepath+"/"+filename;
				File folder = new File(filepath);
				if (folder.listFiles() != null) {
					for (File fileEntry : folder.listFiles()) {
						if (fileEntry.getPath().equalsIgnoreCase(path)) {
							fileEntry.delete();
						}
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		@Override
		public boolean checkVendorNameExist(VendorMasterBean vendorMasterBean) throws CustomException {

			boolean isDuplicate = false;

			try {
//				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				if (!vendorMasterBean.isEdit()) {
					int i = jdbcTemplate.queryForObject(VendorMasterQueryUtil.CHECK_VENDOR_NAME,
							new Object[] { vendorMasterBean.getVendorName() }, Integer.class);
					if (i > 0) {
						isDuplicate = true;
					} else {
						isDuplicate = false;
					}
				} else {

					int i = jdbcTemplate.queryForObject(VendorMasterQueryUtil.CHECK_VENDOR_NAME_FORUPDATE,
							new Object[] { vendorMasterBean.getVendorName(), vendorMasterBean.getVendorCode() }, Integer.class);
					if (i > 0) {
						isDuplicate = true;
					} else {
						isDuplicate = false;
					}

				}
			} catch (DataAccessException e) {
				//LOGGER.error("Error in checkCustomerExist", e);
				throw new CustomException(CommonMsgUtil.ERROR_CHECK_DUP);
			}

			return isDuplicate;
		}
		
		@Override
		public boolean checkVendorExist(VendorMasterBean vendorMasterBean) throws CustomException {

			boolean isDuplicate = false;

			try {
//				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				if (!vendorMasterBean.isEdit()) {
					int i = jdbcTemplate.queryForInt(VendorMasterQueryUtil.CHECK_VENDOR_SHORTNAME,
							new Object[] { vendorMasterBean.getVendorShortName() });
					if (i > 0) {
						isDuplicate = true;
					} else {
						isDuplicate = false;
					}
				} else {

					int i = jdbcTemplate.queryForInt(VendorMasterQueryUtil.CHECK_VENDOR_SHORTNAME_FORUPDATE,
							new Object[] { vendorMasterBean.getVendorShortName(),vendorMasterBean.getVendorCode()});
					if (i > 0) {
						isDuplicate = true;
					} else {
						isDuplicate = false;
					}

				}
			} catch (DataAccessException e) {
				//LOGGER.error("Error in checkCustomerExist", e);
				throw new CustomException(CommonMsgUtil.ERROR_CHECK_DUP);
			}

			return isDuplicate;
		}
}
