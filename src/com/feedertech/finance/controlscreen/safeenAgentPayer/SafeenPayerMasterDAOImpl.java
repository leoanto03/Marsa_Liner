package com.feedertech.finance.controlscreen.safeenAgentPayer;

import java.io.File;
import java.sql.Types;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.PayerCustomMasterBean;
import com.feedertech.common.model.PayerMasterBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.customer.CustomerMasterQueryUtil;
import com.feedertech.finance.controlscreen.payer.PayerMasterQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.country.CommonMsgUtil;
import com.feedertech.master.general.customerPayerCodeCreation.CustPayCodeBean;
import com.feedertech.master.general.customerPayerCodeCreation.CustPayCodeQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class SafeenPayerMasterDAOImpl implements SafeenPayerMasterDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PayerMasterDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Value("${report.export.files.absolutePath}")
	private String payerPath;


	@SuppressWarnings("deprecation")
	@Override
	public List<PayerMasterBean> getCustomerList(int limit, int offset) throws CustomException {
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			List<PayerMasterBean> lCustomerMasterBean = new ArrayList<>();;
			String companyCode = userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if(userDetails.isAgent()) {
			 lCustomerMasterBean = jdbcTemplate.query(SafeenPayerMasterQueryUtil.GET_CUSTOMER_LIST,new Object[] { companyCode,companyCode },
					new BeanPropertyRowMapper<>(PayerMasterBean.class));
			}else {
			 lCustomerMasterBean = jdbcTemplate.query(SafeenPayerMasterQueryUtil.GET_CUSTOMER_LIST1,
					new BeanPropertyRowMapper<>(PayerMasterBean.class));
			}
			return lCustomerMasterBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}

	}
	

	@Override
	public List<PayerCustomMasterBean> getExcelDetails() throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<PayerCustomMasterBean> lCustomerMasterBean = jdbcTemplate.query(SafeenPayerMasterQueryUtil.GET_CUSTOMER_excel,
					new BeanPropertyRowMapper<>(PayerCustomMasterBean.class));
			return lCustomerMasterBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public List<SelectivityBean> getCustomerShortNames() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(SafeenPayerMasterQueryUtil.GET_CUSTOMER_SHORTNAME_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			for (SelectivityBean selectivityBean : lselectivityBean) {
				if (selectivityBean.getId() != null && selectivityBean.getText() != null) {
					selectivityBeanlist.add(selectivityBean);
				}
			}
			return selectivityBeanlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public List<SelectivityBean> getCountryList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(SafeenPayerMasterQueryUtil.GET_COUNTRY_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			for (SelectivityBean selectivityBean : lselectivityBean) {
				if (selectivityBean.getId() != null && selectivityBean.getText() != null) {
					selectivityBeanlist.add(selectivityBean);
				}
			}
			return selectivityBeanlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCountryList", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public List<SelectivityBean> getLocationList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(SafeenPayerMasterQueryUtil.GET_Location_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			for (SelectivityBean selectivityBean : lselectivityBean) {
				if (selectivityBean.getId() != null && selectivityBean.getText() != null) {
					selectivityBeanlist.add(selectivityBean);
				}
			}
			return selectivityBeanlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getLocationList", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
	}


	@Override
	public List<SelectivityBean> getCustomerTypeList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(SafeenPayerMasterQueryUtil.GET_CUSTOMER_SHORTNAME_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			for (SelectivityBean selectivityBean : lselectivityBean) {
				if (selectivityBean.getId() != null && selectivityBean.getText() != null) {
					selectivityBeanlist.add(selectivityBean);
				}
			}
			return selectivityBeanlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCustomerTypeList", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public List<SelectivityBean> getPaymentCenterList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(SafeenPayerMasterQueryUtil.GET_COUNTRY_FOR_PAYMENT,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			for (SelectivityBean selectivityBean : lselectivityBean) {
				if (selectivityBean.getId() != null && selectivityBean.getText() != null) {
					selectivityBeanlist.add(selectivityBean);
				}
			}
			return selectivityBeanlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPaymentCenterList", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public List<SelectivityBean> getCurrencyList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(SafeenPayerMasterQueryUtil.GET_CURREENCY,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			for (SelectivityBean selectivityBean : lselectivityBean) {
				if (selectivityBean.getId() != null && selectivityBean.getText() != null) {
					selectivityBeanlist.add(selectivityBean);
				}
			}
			return selectivityBeanlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCurrencyList", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public List<SelectivityBean> getPortList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(SafeenPayerMasterQueryUtil.GET_PORT_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			for (SelectivityBean selectivityBean : lselectivityBean) {
				if (selectivityBean.getId() != null && selectivityBean.getText() != null) {
					selectivityBean.getText().trim();
					selectivityBean.getId().trim();
					selectivityBeanlist.add(selectivityBean);
				}
			}
			return selectivityBeanlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPortList", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public List<SelectivityBean> getPayerList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(SafeenPayerMasterQueryUtil.PAYER_NAME, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
			for (SelectivityBean selectivityBean : lselectivityBean) {
				if (selectivityBean.getId() != null && selectivityBean.getText() != null) {
					selectivityBeanlist.add(selectivityBean);
				}
			}
			return selectivityBeanlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPayerList", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
	}

	@SuppressWarnings("deprecation")
	@Override
	public boolean checkCustomerExist(PayerCustomMasterBean customerMasterBean) throws CustomException {

		boolean isDuplicate = false;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (!customerMasterBean.isEdit()) {
				int i = jdbcTemplate.queryForInt(SafeenPayerMasterQueryUtil.CHECK_CUSTOMER_SHORTNAME,
						new Object[] { customerMasterBean.getCustomerShortName().trim() });
				if (i > 0) {
					isDuplicate = true;
				} else {
					isDuplicate = false;
				}
			} else {

				int i = jdbcTemplate.queryForInt(SafeenPayerMasterQueryUtil.CHECK_CUSTOME_SHORTNAME_FORUPDATE,
						new Object[] { customerMasterBean.getCustomerShortName().trim(), customerMasterBean.getCustomerCode().trim() });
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
	public boolean saveCustomer(PayerCustomMasterBean customerMasterBean) throws CustomException {
		boolean issucces = false;
		String slotOp = "";
		String refId = customerMasterBean.getCustomerCode();
		if (customerMasterBean.getCustomerCode() == null || customerMasterBean.getCustomerCode() == ""  || customerMasterBean.getCustomerCode().startsWith("CP")) {
			try {
				int value = 0;
				String getCustomerCodeAutoIncrement = "";
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				getCustomerCodeAutoIncrement = jdbcTemplate.queryForObject(PayerMasterQueryUtil.GENERATE_CUSTOMER_CODE, String.class);
				 
				System.out.println("PayerCode::::Increement:::::::::" + getCustomerCodeAutoIncrement);
				Object[] paramsCountry = new Object[] { customerMasterBean.getCountryName() };
				int[] typesCountry = new int[] { Types.VARCHAR };
				String countryName = "";
				try {
					countryName = jdbcTemplate.queryForObject(SafeenPayerMasterQueryUtil.GET_COUNTRY_NAME, paramsCountry, typesCountry, String.class);
				} catch (EmptyResultDataAccessException ex) {
					countryName = "";
				}

				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();

				String mloType = "";
				if(customerMasterBean.getSlotOperator() != null && customerMasterBean.getSlotOperator() != "") {
				slotOp = customerMasterBean.getSlotOperator().equalsIgnoreCase("Y") ? customerMasterBean.getSlotOperator() : "N";
				}
				String category = null;
				String companyType = null;
				String typeOfCustomer = "C";
				double depositAmt = 0.0;
				double creditAmt = 0.0;
				Integer creditDays = 0;
				if (customerMasterBean.getCompanyTypeGrp() != null) {
					category = customerMasterBean.getCompanyTypeGrp().equalsIgnoreCase("NVOCC") ? customerMasterBean.getCategoryWise() : "";
					companyType = !customerMasterBean.getCompanyTypeGrp().isEmpty() ? customerMasterBean.getCompanyTypeGrp() : "";
				} else {
					category = "";
					companyType = "";
				}
				if (customerMasterBean.getTypeOfCustGrp() != null) {
					// typeOfCustomer =
					// !customerMasterBean.getTypeOfCustGrp().isEmpty() ?
					// customerMasterBean.getTypeOfCustGrp() : "";
					depositAmt = customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D") ? customerMasterBean.getDepositAmt() : 0.0;
				} else {
					typeOfCustomer = "";
				}
				
				//newcondition
				if (customerMasterBean.getTypeOfCustGrp() != null) {
					creditAmt = (customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C")||customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D")) ? Double.valueOf(customerMasterBean.getCreditLimitAmt())
							: 0.0;
					
					System.out.println("The value of credit limit is " +creditAmt );
					creditDays = (customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C")||customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D")) ? Integer.valueOf(customerMasterBean
							.getCreditLimitDays()) : 0;
					System.out.println("The value of credit days is " +creditDays );
				}
				//new condition
				
				
				String countryForInvoice = customerMasterBean.getPaymentCenter().toUpperCase().equalsIgnoreCase("01") ? "" : customerMasterBean
						.getPaymentCenter();
				if (customerMasterBean.isShipper()) {
					if (mloType.equals(""))
						mloType = "S";
				}
				if (customerMasterBean.isConsignee()) {
					if (mloType.equals(""))
						mloType = "C";
					else
						mloType = mloType + "," + "C";
				}
				if (customerMasterBean.isNotifyParty()) {
					if (mloType.equals(""))
						mloType = "NP";
					else
						mloType = mloType + "," + "NP";
				}
				if (customerMasterBean.isAgreementParty()) {
					if (mloType.equals(""))
						mloType = "AP";
					else
						mloType = mloType + "," + "AP";
				}
				if (customerMasterBean.isjVPartner()) {
					if (mloType.equals(""))
						mloType = "JP";
					else
						mloType = mloType + "," + "JP";
				}
				customerMasterBean.setPayerType(mloType);
				customerMasterBean.setTypeofCustomer("PAYER");
System.out.println("Exchange Rate+++++++++++++++++++++++++++++++"+customerMasterBean.getExchangeRate());
				String accountheadtype = "P" + (CommonExcelUtils.getOnlyStrings(customerMasterBean.getCustomerName()));
				String acct_head_code = jdbcTemplate.queryForObject(PayerMasterQueryUtil.CHECK_PAYER_ACCT_HEAD, new Object[] { accountheadtype,accountheadtype },
						String.class);
				acct_head_code = accountheadtype + acct_head_code;
				System.out.println("acct_head_code::::Increement:::::::::" + acct_head_code);
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,	 Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR , Types.DOUBLE,Types.NUMERIC , Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR};
				Object[] params = new Object[] { getCustomerCodeAutoIncrement, customerMasterBean.getCustomerName().trim().toUpperCase(),
						customerMasterBean.getAddress(), customerMasterBean.getAddress1() + countryName, customerMasterBean.getCountryName(),
						customerMasterBean.getTelOfficeNum(), customerMasterBean.getFaxNo(), customerMasterBean.getTelexNum(),
						customerMasterBean.getEmail(), customerMasterBean.getCrLimit(), customerMasterBean.getCurrency(),
						customerMasterBean.getExchangeRate(), customerMasterBean.getTeleNumber(), customerMasterBean.getFaxNum(), mloType,
						customerMasterBean.getActive(), customerMasterBean.getShareOfRVC(), customerMasterBean.getSlotSwap(),
						customerMasterBean.getCostRevenueSpaceShare(), customerMasterBean.getDeadFreight(), customerMasterBean.getEmailBooking(),
						customerMasterBean.getEmailPricing(), customerMasterBean.getEmailOperations(), customerMasterBean.getEmailFinance(),
						customerMasterBean.getBookingCntctPrsn(), customerMasterBean.getPricingCntctPrsn(),
						customerMasterBean.getOperationsCntctPrsn(), customerMasterBean.getFinanceCntctPrsn(),
						customerMasterBean.getBookingCntctPrsnEmail(), customerMasterBean.getPricingCntctPrsnEmail(),
						customerMasterBean.getOperationsCntctPrsnEmail(), customerMasterBean.getFinanceCntctPrsnEmail(),
						customerMasterBean.getCustomerShortName().trim().toUpperCase(), userId, acct_head_code, customerMasterBean.getBlRelated(),
						customerMasterBean.getTypeOfCustGrp(), customerMasterBean.getCity(), companyType, customerMasterBean.getArea(),
						customerMasterBean.getAttachFileGroup(), category, depositAmt, customerMasterBean.getControllingAgent(), slotOp,
						customerMasterBean.getCreditCustType(), customerMasterBean.getTypeofCustomer(), countryForInvoice,
						customerMasterBean.getIsVesselGrp(), customerMasterBean.getCustomer_category(),creditAmt,creditDays,customerMasterBean.getSalesPerson() ,customerMasterBean.getRelatedParty(),customerMasterBean.getVatNo(),customerMasterBean.getLocation()};
				        value = jdbcTemplate.update(SafeenPayerMasterQueryUtil.INSERT_CUSTOMER, params,types);
				        
				        int[] typesNew = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
								Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
								Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
								Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,	 Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
								Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
								Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
								Types.VARCHAR, Types.VARCHAR, Types.VARCHAR , Types.DOUBLE,Types.NUMERIC , Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR};
						Object[] paramsNew = new Object[] { getCustomerCodeAutoIncrement, customerMasterBean.getCustomerName().trim().toUpperCase(),
								customerMasterBean.getAddress(), customerMasterBean.getAddress1() + countryName, customerMasterBean.getCountryName(),
								customerMasterBean.getTelOfficeNum(), customerMasterBean.getFaxNo(), customerMasterBean.getTelexNum(),
								customerMasterBean.getEmail(), customerMasterBean.getCrLimit(), customerMasterBean.getCurrency(),
								customerMasterBean.getExchangeRate(), customerMasterBean.getTeleNumber(), customerMasterBean.getFaxNum(), mloType,
								customerMasterBean.getActive(), customerMasterBean.getShareOfRVC(), customerMasterBean.getSlotSwap(),
								customerMasterBean.getCostRevenueSpaceShare(), customerMasterBean.getDeadFreight(), customerMasterBean.getEmailBooking(),
								customerMasterBean.getEmailPricing(), customerMasterBean.getEmailOperations(), customerMasterBean.getEmailFinance(),
								customerMasterBean.getBookingCntctPrsn(), customerMasterBean.getPricingCntctPrsn(),
								customerMasterBean.getOperationsCntctPrsn(), customerMasterBean.getFinanceCntctPrsn(),
								customerMasterBean.getBookingCntctPrsnEmail(), customerMasterBean.getPricingCntctPrsnEmail(),
								customerMasterBean.getOperationsCntctPrsnEmail(), customerMasterBean.getFinanceCntctPrsnEmail(),
								customerMasterBean.getCustomerShortName().trim().toUpperCase(), userId, acct_head_code, customerMasterBean.getBlRelated(),
								customerMasterBean.getTypeOfCustGrp(), customerMasterBean.getCity(), companyType, customerMasterBean.getArea(),
								customerMasterBean.getAttachFileGroup(), category, depositAmt, customerMasterBean.getControllingAgent(), slotOp,
								customerMasterBean.getCreditCustType(), customerMasterBean.getTypeofCustomer(), countryForInvoice,
								customerMasterBean.getIsVesselGrp(), customerMasterBean.getCustomer_category(),creditAmt,creditDays,customerMasterBean.getSalesPerson() ,customerMasterBean.getRelatedParty(),customerMasterBean.getVatNo(),
								customerMasterBean.getLocation(),"Y"};
						        value = jdbcTemplate.update(SafeenPayerMasterQueryUtil.INSERT_Payer_Master_CUSTOMER, paramsNew,typesNew);
				       // sendMail(customerMasterBean, userDetails.getUserId(),getCustomerCodeAutoIncrement);
				if (value != 0) {
					
					 userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					UserLog userLog = userlogDao.userLogForInsert(customerMasterBean, getCustomerCodeAutoIncrement, userDetails.getUserId());
					auditLogDao.auditLogForInsert(customerMasterBean, userLog, null);
					issucces = true;
				}
				
				if(refId.startsWith("CP")) {
					jdbcTemplate.update(CustPayCodeQueryUtil.update_status_payer, customerMasterBean.getCustomerName(),refId);
					//sendCreatedMail(refId,getCustomerCodeAutoIncrement);
					}

			} catch (Exception ae) {
				//LOGGER.error("Error in addCodeStandard", ae);
				ae.printStackTrace();
				throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
			}
		} else {

			issucces = updateCustomer(customerMasterBean);
		}
		return issucces;
	}

	private void sendCreatedMail(String refId, String getCustomerCodeAutoIncrement) {
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		CustPayCodeBean objBean = new CustPayCodeBean();
		try {
			
			List<Map<String,Object>> row = jdbcTemplate.queryForList(CustPayCodeQueryUtil.getEditList,refId);
			
			for(Map rows:row) {
				objBean.setCustomerCode((String) rows.get("customerCode"));
				objBean.setCustomerName((String) rows.get("customerName"));
				objBean.setRequestDate((String) rows.get("request_dt"));
			}
			
				Email email = new Email();
				StringBuffer st = new StringBuffer();

				st.append("<html><body>");
				st.append("<div>Dear Sir/Madam,</div><br>");
				st.append(
						"<b>" + userDetails.getUserId() + "-" + userDetails.getUsername() + " have been Approved and Created the Request for Customer/Payer Code Creation for the Customer/Payer "
								+ objBean.getCustomerCode() + "-" + objBean.getCustomerName() + " Requested on Date - " + objBean.getRequestDate() + " </b> ");
				
				st.append(
						"<br><br> Kindly make a Note and the newly Created Code for the Customer/Payer " + objBean.getCustomerName() + " is " + "<b>"+getCustomerCodeAutoIncrement+"</b>" +" ");

				st.append("</body></html><br><br>");

				st.append("<b>Regards,</b>");
				st.append("<br>");
				st.append("<br>");
				st.append("<b>" + userDetails.getUsername() + "</b>");

				email.setSubject("Customer / Payer Code Creation - GENERATED");
				email.setBodyHtml(st.toString());
				email.setFromEmailAddress("support@paragondynamics.in");
				email.setToEmailAddress(new String[] { "sathiyamoorthy@paragondynamics.in" });
				//MailUtility.sendMail(email, "");
					
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	@Transactional
	public boolean updatePayerCredtCont(PayerCustomMasterBean customerMasterBean,String userId) throws CustomException, ParseException {
		
		boolean issucces = false;
		int value = 0;
		String typeOfCustomer = "C";
		double depositAmt = 0.0;
		double creditAmt = 0.0;
		Integer creditDays = 0;
			
		try{

			if (customerMasterBean.getTypeOfCustGrp() != null) {
				// typeOfCustomer =
				// !customerMasterBean.getTypeOfCustGrp().isEmpty() ?
				// customerMasterBean.getTypeOfCustGrp() : "";
				depositAmt = customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D") ? customerMasterBean.getDepositAmt() : 0.0;
			} else {
				typeOfCustomer = "";
			}
			
			//newcondition
			if (customerMasterBean.getTypeOfCustGrp() != null) {
				creditAmt = (customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C")||customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D")) ? Double.valueOf(customerMasterBean.getCreditLimitAmt())
						: 0.0;
				
				System.out.println("The value of credit limit is " +creditAmt );
				creditDays = (customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C")||customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D")) ? Integer.valueOf(customerMasterBean
						.getCreditLimitDays()) : 0;
				System.out.println("The value of credit days is " +creditDays );
			}
			//new condition
			
			int[] types = new int[] { Types.VARCHAR, Types.DOUBLE, Types.DOUBLE, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR };
			
			Object[] params = new Object[] { customerMasterBean.getTypeOfCustGrp(), depositAmt, creditAmt, creditDays, userId, customerMasterBean.getCustomerCode() };

			value = jdbcTemplate.update(SafeenPayerMasterQueryUtil.UPDATE_MLO_CC_QUERY, params, types);
			issucces = true;
		} catch (Exception ex) {
			ex.printStackTrace();		
		}
		
		return issucces;
	}
	
	@Override
	public boolean updatePayerFinanceDtl(PayerCustomMasterBean customerMasterBean) throws CustomException {
		boolean issucces = false;

		issucces = updateFinanceDtl(customerMasterBean);

		return issucces;
	}
	
	
	public boolean updateFinanceDtl(PayerCustomMasterBean customMasterBean) throws CustomException {
		boolean issucces = false;
		int value = 0;
		String customerCode = "";
		String mloType = "";
		String payerCode = customMasterBean.getCustomerCode();
		PayerCustomMasterBean oldpayerBean = getPayerCode(payerCode);
		double creditAmt = 0.0;
		Integer creditDays = 0;

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		
		//newcondition

		if (customMasterBean.getTypeOfCustGrp() != null) {
			creditAmt = (customMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C")||customMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D")) ? Double.valueOf(CommonExcelUtils.checkEmptyStringToZero(customMasterBean.getCreditLimitAmt()))
					: 0.0;
			
			System.out.println("The value of credit limit is " +creditAmt );
			creditDays = (customMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C")||customMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D")) ? Integer.valueOf(CommonExcelUtils.checkEmptyStringToZero(customMasterBean
					.getCreditLimitDays())) : 0;
			System.out.println("The value of credit days is " +creditDays );
		}
		//new condition
		String countryCodeForpaymentTerms = "";
		if (customMasterBean.getPaymentCenter() != null)
			countryCodeForpaymentTerms = customMasterBean.getPaymentCenter().equals("01") ? "" : customMasterBean.getPaymentCenter();
		try {
			
						
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			customerCode = customMasterBean.getCustomerCode();
			customMasterBean.setPayerType(mloType);
			customMasterBean.setTypeofCustomer("PAYER");

			int[] types = new int[] {Types.NUMERIC,Types.NUMERIC, Types.NUMERIC,Types.VARCHAR,Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR};

			Object[] params = new Object[] {customMasterBean.getCrLimit(),creditAmt,creditDays,customMasterBean.getTypeOfCustGrp(),customMasterBean.getFinanceCntctPrsnEmail(), userId,customMasterBean.getCompanyTypeGrp(), customerCode };

			value = jdbcTemplate.update(SafeenPayerMasterQueryUtil.UPDATE_PAYER_FINANCE_NEW, params,types);
			System.out.println("Update Value" + value);

			int[] typesReason = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] reasonParams = new Object[] { customerCode.toUpperCase(), userDetails.getUserId(), customMasterBean.getRemarks() };
			jdbcTemplate.update(SafeenPayerMasterQueryUtil.INSERT_PAYER_UPDATE_REASON, reasonParams, typesReason);
			
			UpdateMail(customMasterBean, userDetails.getUserId(),customerCode, customMasterBean.getRemarks());
			if (value != 0) {
				userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(oldpayerBean, customMasterBean, payerCode, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldpayerBean, customMasterBean, userLog, null);
				issucces = true;
			}
		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CommonMsgUtil.ERROR_UPDATE);
			
		}
		return issucces;
	}

	@Override
	public Double getCurrency(String currencyCode) throws Exception {
		// TODO Auto-generated method stub
		Double exRate = 0.0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] type = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { currencyCode };
			exRate = jdbcTemplate.queryForObject(SafeenPayerMasterQueryUtil.GET_EXRATE, params, type, Double.class);

		} catch (Exception ex) {
			//LOGGER.error("Error in Get Currency", ex);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return exRate;
	}

	@Override
	public boolean deleteCustomer(String customerCode) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		   PayerCustomMasterBean objCustomerBean = getPayerCode(customerCode);
			value = jdbcTemplate.update(SafeenPayerMasterQueryUtil.DELETE_MLO, customerCode);
			value = jdbcTemplate.update(SafeenPayerMasterQueryUtil.delete_file, customerCode);
			value = jdbcTemplate.update(PayerMasterQueryUtil.DELETE_MLO, customerCode);
			value = jdbcTemplate.update(PayerMasterQueryUtil.delete_file, customerCode);
			deleteSavedFile(customerCode);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(objCustomerBean,customerCode, userDetails.getUserId());
			issucces = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CommonMsgUtil.ERROR_DELETE);
		}
		return issucces;
	}
	

	public PayerCustomMasterBean getPayerCode(String customerCode) throws CustomException {
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(customerCode);
			PayerCustomMasterBean  objBean = jdbcTemplate.queryForObject(SafeenPayerMasterQueryUtil.SELECT_MLO , new Object[] { customerCode },
					new BeanPropertyRowMapper<>(PayerCustomMasterBean.class));
			if(objBean.getCustomerType() == null)
				objBean.setPayerType(objBean.getCustomerType());
			else
				objBean.setPayerType(objBean.getCustomerType().trim());
			return objBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting currency");
		}
		

	}


	@Override
	public PayerCustomMasterBean editCustomer(String customerCode) throws CustomException {
System.out.println("edittttttttttttttttttttttttt");
		PayerCustomMasterBean customMasterBean = new PayerCustomMasterBean();
		// customMasterBean = viewCustomer(customerCode);

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { customerCode };
			customMasterBean = jdbcTemplate.queryForObject(SafeenPayerMasterQueryUtil.SELECT_MLO, params, types,
					new BeanPropertyRowMapper<>(PayerCustomMasterBean.class));
			customMasterBean = mloSplit(customMasterBean.getCustomerType(), customMasterBean);
			customMasterBean.setEdit(true);
			System.out.println("customMasterBean  " + customMasterBean.getCustomerName());
			if (customMasterBean.getPaymentCenter() == null) {
				customMasterBean.setPaymentCenter("");
			}
		} catch (Exception ex) {
			//LOGGER.error("Error in Delete", ex);
			throw new CustomException(CommonMsgUtil.ERROR_EDIT);
		}

		return customMasterBean;
	}

	public boolean updateCustomer(PayerCustomMasterBean customMasterBean) throws CustomException {
		boolean issucces = false;
		int value = 0;
		String customerCode = "";
		String mloType = "";
		String payerCode = customMasterBean.getCustomerCode();
		PayerCustomMasterBean oldpayerBean = getPayerCode(payerCode);
		String category = null;
		double depositAmt = 0.0;
		String slotOp = null;
		double creditAmt = 0.0;
		Integer creditDays = 0;

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		if (customMasterBean.getCompanyTypeGrp() != null) {
			category = customMasterBean.getCompanyTypeGrp().equalsIgnoreCase("NVOCC") ? customMasterBean.getCategoryWise() : "";
		} else {
			category = "";
		}
		if (customMasterBean.getTypeOfCustGrp() != null) {
			depositAmt = customMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D") ? customMasterBean.getDepositAmt() : 0.0;
		}
		if (customMasterBean.getSlotOperator() != null) {
			slotOp = customMasterBean.getSlotOperator().equalsIgnoreCase("Y") ? customMasterBean.getSlotOperator() : "N";
		} else {
			slotOp = "N";
		}
		
		//newcondition
		if (customMasterBean.getTypeOfCustGrp() != null) {
			creditAmt = (customMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C")||customMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D")) ? Double.valueOf(CommonExcelUtils.checkEmptyStringToZero(customMasterBean.getCreditLimitAmt()))
					: 0.0;
			
			System.out.println("The value of credit limit is " +creditAmt );
			creditDays = (customMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C")||customMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D")) ? Integer.valueOf(CommonExcelUtils.checkEmptyStringToZero(customMasterBean
					.getCreditLimitDays())) : 0;
			System.out.println("The value of credit days is " +creditDays );
		}
		//new condition
		String countryCodeForpaymentTerms = "";
		if (customMasterBean.getPaymentCenter() != null)
			countryCodeForpaymentTerms = customMasterBean.getPaymentCenter().equals("01") ? "" : customMasterBean.getPaymentCenter();
		try {
			if (customMasterBean.isShipper()) {
				if (mloType.equals(""))
					mloType = "S";
			}
			if (customMasterBean.isConsignee()) {
				if (mloType.equals(""))
					mloType = "C";
				else
					mloType = mloType + "," + "C";
			}
			if (customMasterBean.isNotifyParty()) {
				if (mloType.equals(""))
					mloType = "NP";
				else
					mloType = mloType + "," + "NP";
			}
			if (customMasterBean.isAgreementParty()) {
				if (mloType.equals(""))
					mloType = "AP";
				else
					mloType = mloType + "," + "AP";
			}
			if (customMasterBean.isjVPartner()) {
				if (mloType.equals(""))
					mloType = "JP";
				else
					mloType = mloType + "," + "JP";
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			customerCode = customMasterBean.getCustomerCode();
			customMasterBean.setPayerType(mloType);
			customMasterBean.setTypeofCustomer("PAYER");
System.out.println("sales name" +customMasterBean.getSalesPerson() );
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.DOUBLE,Types.NUMERIC,Types.VARCHAR ,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR};

			Object[] params = new Object[] { customMasterBean.getCustomerName().trim().toUpperCase(), customMasterBean.getAddress(),
					customMasterBean.getAddress1(), customMasterBean.getCountryName(), customMasterBean.getTelOfficeNum(),
					customMasterBean.getFaxNo(), customMasterBean.getTelexNum(), customMasterBean.getEmail(), customMasterBean.getCrLimit(),
					customMasterBean.getCurrency(), customMasterBean.getExchangeRate(), customMasterBean.getTeleNumber(),
					customMasterBean.getFaxNum(), mloType, customMasterBean.getActive(), customMasterBean.getShareOfRVC(),
					customMasterBean.getSlotSwap(), customMasterBean.getCostRevenueSpaceShare(), customMasterBean.getDeadFreight(),
					customMasterBean.getEmailBooking(), customMasterBean.getEmailPricing(), customMasterBean.getEmailOperations(),
					customMasterBean.getEmailFinance(), customMasterBean.getBookingCntctPrsn(), customMasterBean.getPricingCntctPrsn(),
					customMasterBean.getOperationsCntctPrsn(), customMasterBean.getFinanceCntctPrsn(), customMasterBean.getBookingCntctPrsnEmail(),
					customMasterBean.getPricingCntctPrsnEmail(), customMasterBean.getOperationsCntctPrsnEmail(),
					customMasterBean.getFinanceCntctPrsnEmail(), customMasterBean.getCustomerShortName().trim().toUpperCase(), userId,
					customMasterBean.getBlRelated(), customMasterBean.getTypeOfCustGrp(), customMasterBean.getCity(),
					customMasterBean.getCompanyTypeGrp(), customMasterBean.getArea(), customMasterBean.getAttachFileGroup(), category, depositAmt,
					customMasterBean.getControllingAgent(), slotOp, customMasterBean.getCreditBlockHidden(), customMasterBean.getCreditCustType(),
					customMasterBean.getTypeofCustomer(), countryCodeForpaymentTerms, customMasterBean.getIsVesselGrp(),
					customMasterBean.getCustomer_category(),creditAmt,creditDays,customMasterBean.getSalesPerson(),customMasterBean.getRelatedParty(),customMasterBean.getVatNo(),customMasterBean.getLocation(), customerCode };

			value = jdbcTemplate.update(SafeenPayerMasterQueryUtil.UPDATE_MLO_QUERY, params,types);
			
			int[] typesNew = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.DOUBLE,Types.NUMERIC,Types.VARCHAR ,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR};

			Object[] paramsNew = new Object[] { customMasterBean.getCustomerName().trim().toUpperCase(), customMasterBean.getAddress(),
					customMasterBean.getAddress1(), customMasterBean.getCountryName(), customMasterBean.getTelOfficeNum(),
					customMasterBean.getFaxNo(), customMasterBean.getTelexNum(), customMasterBean.getEmail(), customMasterBean.getCrLimit(),
					customMasterBean.getCurrency(), customMasterBean.getExchangeRate(), customMasterBean.getTeleNumber(),
					customMasterBean.getFaxNum(), mloType, customMasterBean.getActive(), customMasterBean.getShareOfRVC(),
					customMasterBean.getSlotSwap(), customMasterBean.getCostRevenueSpaceShare(), customMasterBean.getDeadFreight(),
					customMasterBean.getEmailBooking(), customMasterBean.getEmailPricing(), customMasterBean.getEmailOperations(),
					customMasterBean.getEmailFinance(), customMasterBean.getBookingCntctPrsn(), customMasterBean.getPricingCntctPrsn(),
					customMasterBean.getOperationsCntctPrsn(), customMasterBean.getFinanceCntctPrsn(), customMasterBean.getBookingCntctPrsnEmail(),
					customMasterBean.getPricingCntctPrsnEmail(), customMasterBean.getOperationsCntctPrsnEmail(),
					customMasterBean.getFinanceCntctPrsnEmail(), customMasterBean.getCustomerShortName().trim().toUpperCase(), userId,
					customMasterBean.getBlRelated(), customMasterBean.getTypeOfCustGrp(), customMasterBean.getCity(),
					customMasterBean.getCompanyTypeGrp(), customMasterBean.getArea(), customMasterBean.getAttachFileGroup(), category, depositAmt,
					customMasterBean.getControllingAgent(), slotOp, customMasterBean.getCreditBlockHidden(), customMasterBean.getCreditCustType(),
					customMasterBean.getTypeofCustomer(), countryCodeForpaymentTerms, customMasterBean.getIsVesselGrp(),
					customMasterBean.getCustomer_category(),creditAmt,creditDays,customMasterBean.getSalesPerson(),customMasterBean.getRelatedParty(),customMasterBean.getVatNo()
					,customMasterBean.getLocation(),"Y", customerCode };

			value = jdbcTemplate.update(SafeenPayerMasterQueryUtil.UPDATE_New_MLO_QUERY, paramsNew,typesNew);
			System.out.println("Update Value" + value);

			if (customMasterBean.getRemarks() != null && !customMasterBean.getRemarks().isEmpty()) {
				int[] typesReason = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] reasonParams = new Object[] { customerCode.toUpperCase(), userDetails.getUserId(), customMasterBean.getRemarks() };
				jdbcTemplate.update(SafeenPayerMasterQueryUtil.INSERT_PAYER_UPDATE_REASON, reasonParams, typesReason);
			}
			UpdateMail(customMasterBean, userDetails.getUserId(),customerCode, customMasterBean.getRemarks());
			if (value != 0) {
				userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(oldpayerBean, customMasterBean, payerCode, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldpayerBean, customMasterBean, userLog, null);
				issucces = true;
			}
		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CommonMsgUtil.ERROR_UPDATE);
			
		}
		return issucces;
	}
	
	

	private PayerCustomMasterBean mloSplit(String mloType, PayerCustomMasterBean mloMaster) {
		if (mloType != null) {

			// String operation = operationValue;
			StringTokenizer st = new StringTokenizer(mloType, ",");
			String flag = "";
			while (st.hasMoreTokens()) {

				flag = st.nextToken().trim();

				if (flag.equalsIgnoreCase("S")) {
					mloMaster.setShipper(true);
				}
				if (flag.equalsIgnoreCase("C")) {
					mloMaster.setConsignee(true);
				}
				if (flag.equalsIgnoreCase("NP")) {
					mloMaster.setNotifyParty(true);
				}
				if (flag.equalsIgnoreCase("AP")) {
					mloMaster.setAgreementParty(true);
				}
				if (flag.equalsIgnoreCase("JP")) {
					mloMaster.setjVPartner(true);
					;
				}
				/*
				 * if (flag.equalsIgnoreCase("A")) { mloMaster.sets(true); }
				 */

			}
		}
		return mloMaster;

	}

	@Override
	public PayerCustomMasterBean viewCustomer(String customerCode) throws CustomException {
		System.out.println("viewwwwwwwwwwwwwwwwwwwwwwwwwwwww");
		PayerCustomMasterBean customMasterBean = new PayerCustomMasterBean();
	
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.DATE, -30);
			System.out.println("Date = " + cal.getTime());
			DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
			Date date = new Date();
			System.out.println(dateFormat.format(date));
			List<PayerCustomMasterBean> fileList = new ArrayList<>();

			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { customerCode };
			customMasterBean = jdbcTemplate.queryForObject(SafeenPayerMasterQueryUtil.SELECT_MLO, params, types,
					new BeanPropertyRowMapper<>(PayerCustomMasterBean.class));
			customMasterBean = mloSplit(customMasterBean.getCustomerType(), customMasterBean);
			customMasterBean.setEdit(true);
			int[] typesMLOOut = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] paramsMLOOut = new Object[] { dateFormat.format(cal.getTime()), dateFormat.format(date), customMasterBean.getCountryName(),
					customMasterBean.getCustomerCode() };
			
			fileList = jdbcTemplate.query(SafeenPayerMasterQueryUtil.getFileList, new Object[] { customerCode },new BeanPropertyRowMapper<>(PayerCustomMasterBean.class));
			customMasterBean.setFileList(fileList);
			/*
			 * List<Map<String, Object>> customerMap =
			 * jdbcTemplate.queryForList(PayerMasterQueryUtil.SELECT_MLO_OUT,
			 * paramsMLOOut, typesMLOOut); if (customerMap.size() > 0) { for
			 * (Map<String, Object> cMap : customerMap) {
			 * customMasterBean.setCompanyId((String) cMap.get("company_id"));
			 * customMasterBean.setOutstandingLocal((Double)
			 * cMap.get("Outstanding"));
			 * customMasterBean.setOutstandingUSD((Double)
			 * cMap.get("AMOUNT_USD")); } } else {
			 * customMasterBean.setCompanyId("");
			 * customMasterBean.setOutstandingLocal(0);
			 * customMasterBean.setOutstandingUSD(0); }
			 */
//			int[] oldRemarks = new int[] { Types.VARCHAR };
//			Object[] paramsoldRemarks = new Object[] { customerCode };
//			List<Map<String, Object>> oldRemarksMap = jdbcTemplate.queryForList(SafeenPayerMasterQueryUtil.get_oldRemarks,paramsoldRemarks, oldRemarks);
//			if (oldRemarksMap.size() > 0) {
//				for (Map<String, Object> rMap : oldRemarksMap) {
//					customMasterBean.setOldremarks((String) rMap.get("remarks"));
//				}
//			} else {
//				customMasterBean.setOldremarks("");
//			}

			int[] typesCountrypmnt = new int[] { Types.VARCHAR };
			Object[] paramsCountrypmnt = new Object[] { customMasterBean.getPaymentCenter() };
			List<Map<String, Object>> countryPaymentMap = jdbcTemplate.queryForList(SafeenPayerMasterQueryUtil.SELECT_COUNTRYFORPAYMENT_TERMS_NAME,
					paramsCountrypmnt, typesCountrypmnt);
			if (countryPaymentMap.size() > 0) {
				for (Map<String, Object> cMap : countryPaymentMap) {
					customMasterBean.setPaymentCountryName((String) cMap.get("LOCATION"));
				}
			} else {
				customMasterBean.setPaymentCountryName("");
			}

			int[] typesMLOTteus = new int[] { Types.VARCHAR, Types.VARCHAR };
			Object[] paramsMLOTteus = new Object[] { customMasterBean.getCustomerShortName(), customMasterBean.getCountryName() };
			List<Map<String, Object>> mloTteus = jdbcTemplate.queryForList(SafeenPayerMasterQueryUtil.SELECT_MLO_TTEUS, paramsMLOTteus, typesMLOTteus);
			if (mloTteus.size() > 0) {
				for (Map<String, Object> cMap : mloTteus) {
					customMasterBean.setCustomerTeus((String) cMap.get("Total"));
					customMasterBean.setCustomerTeusRank(cMap.get("Ranking").toString());
				}
			} else {
				customMasterBean.setCustomerTeus("");
				customMasterBean.setCustomerTeusRank("");
			}

			List<Map<String, Object>> mloIncome = jdbcTemplate.queryForList(SafeenPayerMasterQueryUtil.SELECT_MLO_INCOME, paramsMLOTteus, typesMLOTteus);
			if (mloTteus.size() > 0) {
				for (Map<String, Object> cMap : mloIncome) {
					customMasterBean.setCustomerAmount((String) cMap.get("Total"));
					customMasterBean.setCustomerRank(cMap.get("Ranking").toString());
				}
			} else {
				customMasterBean.setCustomerAmount("");
				customMasterBean.setCustomerRank("");
			}

			List<Map<String, Object>> mloOutStanding = jdbcTemplate.queryForList(SafeenPayerMasterQueryUtil.SELECT_MLO_OUSTANDING_AMOUNT, paramsMLOTteus,
					typesMLOTteus);
			if (mloTteus.size() > 0) {
				for (Map<String, Object> cMap : mloOutStanding) {
					customMasterBean.setCustomerOutAmount((String) cMap.get("TotalAmount"));
					customMasterBean.setCustomerOutRank(cMap.get("Ranking").toString());
				}
			} else {
				customMasterBean.setCustomerOutAmount("");
				customMasterBean.setCustomerOutRank("");
			}

			if (!customMasterBean.getCustomerAmount().isEmpty() && !customMasterBean.getCustomerOutAmount().isEmpty()) {
				float s = Float.parseFloat(customMasterBean.getCustomerAmount()) / Float.parseFloat(customMasterBean.getCustomerOutAmount());

				customMasterBean.setCreditRating(Float.toString(s));
			} else {
				customMasterBean.setCreditRating("");
			}

			System.out.println("customMasterBean  " + customMasterBean.getCustomerName());
		} catch (Exception ex) {
			ex.printStackTrace();
			//LOGGER.error("Error in ERROR_EDIT", ex);
			throw new CustomException(CommonMsgUtil.ERROR_EDIT);
		}
		return customMasterBean;
	}


	@Override
	public String getMloCode(String mloShortName) throws Exception {
		String mloCode = jdbcTemplate.queryForObject(SafeenPayerMasterQueryUtil.GET_MLO_CODE, new Object[] { mloShortName }, String.class);
		return mloCode;
	}

	
	@Override
	public List<CustomMasterBean> getRelatedCustomers(String customerCode) throws CustomException {
		List<CustomMasterBean> customerDtlBeans;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { customerCode };
			System.out.println("id" +  customerCode );
	         customerDtlBeans = jdbcTemplate.query(SafeenPayerMasterQueryUtil.GET_CONNECTED_CUSTOMERS, params, types,
					new BeanPropertyRowMapper<>(CustomMasterBean.class));;
		} catch (Exception ex) {
			//LOGGER.error("Error in Delete", ex);
			throw new CustomException(CommonMsgUtil.ERROR_EDIT);
		}

		return customerDtlBeans;
	}
	@Override
	public boolean checkCustomerNameExist(PayerCustomMasterBean customerMasterBean) throws CustomException {

		boolean isDuplicate = false;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (!customerMasterBean.isEdit()) {
				int i = jdbcTemplate.queryForObject(SafeenPayerMasterQueryUtil.CHECK_CUSTOMER_NAME, new Object[] { customerMasterBean.getCustomerName().trim() },
						Integer.class);
				if (i > 0) {
					isDuplicate = true;
				} else {
					isDuplicate = false;
				}
			} else {

				int i = jdbcTemplate.queryForObject(SafeenPayerMasterQueryUtil.CHECK_CUSTOMER_NAME_FORUPDATE,
						new Object[] { customerMasterBean.getCustomerName().trim(), customerMasterBean.getCustomerCode().trim() }, Integer.class);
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

	private void sendMail(PayerCustomMasterBean customerMasterBean, String userId,String getCustomerCodeAutoIncrement) {
		String mailid = "";
		String bodytext = "";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String query="";
            String date="";
            query="select to_char(created_date,'dd/mm/yyyy') from PAYER_master where payer_code='"+getCustomerCodeAutoIncrement+"'";
			
            JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			date = jdbcTemplate.queryForObject(query, String.class);
			
            mailid = "appsupport@marsaocean.com"; 
			String[] to = { "support@paragondynamics.in" };
			String[] toCCMailIds = {"support@paragondynamics.in","appsupport@marsaocean.com"};
 
			
			String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
			email.setCcEmailAddress(toCCMailIds);
			//email.setBccEmailAddress(BCC);
			email.setSubject("PAYER - CREATE");

			StringBuffer sb = new StringBuffer();
			String path1 = "";

			sb.append("<html><body>");
			sb.append("<div>Dear MARSALINER Team,</div><br><br>");

			sb.append(
					"<div style=\"width:100%\">Payer has been created" + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">PAYER</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">PAYER ID</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CREATED BY</th>"
                    + "</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
//			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > " + "<a href=\"";

			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerMasterBean.getCustomerName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + getCustomerCodeAutoIncrement + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> ADD </td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + date + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">"
					+ CommonUtil.returnEmptyForNull(userDetails.getUsername()+"-" +userId) + "</td>";
			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			email.setBodyHtml(sb.toString());
		MailUtility.sendMail(email, path);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void UpdateMail(PayerCustomMasterBean customerMasterBean, String userId,String customerCode, String remarks) {
		String mailid = "";
		String bodytext = "";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String query="";
            String date="";
            query="select to_char(modified_date,'dd/mm/yyyy') from PAYER_master where payer_code='"+customerCode+"'";
			
            JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			date = jdbcTemplate.queryForObject(query, String.class);
			mailid = "appsupport@marsaocean.com";
			String[] to = { "support@paragondynamics.in" };
			//String[] toCCMailIds = {"support@paragondynamics.in"};
			String[] BCC = { "marsafeeders@gmail.com" };
			
			String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
			//email.setCcEmailAddress(toCCMailIds);
			email.setBccEmailAddress(BCC);
			email.setSubject("PAYER - UPDATE");

			StringBuffer sb = new StringBuffer();
			String path1 = "";

			sb.append("<html><body>");
			sb.append("<div>Dear MARSALINER Team,</div><br><br>");

			sb.append(
					"<div style=\"width:100%\">Payer has been Updated" + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			if (remarks != null && !remarks.isEmpty()) {
				sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">PAYER</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">PAYER ID</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">REMARKS</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">DATE</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">UPDATED BY</th>"
						+ "</thead>");			
			} else {
				sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">PAYER</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">PAYER ID</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">DATE</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">UPDATED BY</th>"
	                    + "</thead>");				
			}

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
//			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > " + "<a href=\"";

			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerMasterBean.getCustomerName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerCode + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> UPDATE </td>";
			if (remarks != null && !remarks.isEmpty()) {
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + remarks + "</td>";				
			}
//			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + remarks + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + date + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">"
					+ CommonUtil.returnEmptyForNull(userDetails.getUsername()+"-" +userId) + "</td>";
			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			email.setBodyHtml(sb.toString());
		MailUtility.sendMail(email, path);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void insertFiles(String code, String filename, String path) {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(SafeenPayerMasterQueryUtil.INSERT_FILES, new Object[] { code, filename, path });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}
	
	@Override
	public boolean delete(PayerCustomMasterBean objcustomer) {
		// TODO Auto-generated method stub
		boolean isdeleted = false;

		try {
			deleteSavedFiles(objcustomer.getCustomerCode(),objcustomer.getFilename());
			jdbcTemplate.update(SafeenPayerMasterQueryUtil.delete_Files, objcustomer.getCustomerCode(),objcustomer.getFilename());
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}
	
	//Delete an particular file in the folder
	public void deleteSavedFiles(String customerCode,String filename) {
		try {
			String filepath = payerPath+"Payer/" +customerCode;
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
	
	//Delete folder
	public void deleteSavedFile(String customerCode) {
		try {
			
			String filepath = payerPath+"Payer/" +customerCode;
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
	public PayerCustomMasterBean viewCustomerCP(String customerCode) {
		// TODO Auto-generated method stub
		PayerCustomMasterBean customMasterBean = new PayerCustomMasterBean();
		try {

			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { customerCode };
			customMasterBean = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.SELECT_CP, params, types,
					new BeanPropertyRowMapper<>(PayerCustomMasterBean.class));
		}catch (Exception e) {
			e.printStackTrace();
		}
		return customMasterBean;	
	}


}
