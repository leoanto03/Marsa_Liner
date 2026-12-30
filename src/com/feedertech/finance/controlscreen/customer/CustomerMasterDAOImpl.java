package com.feedertech.finance.controlscreen.customer;

import java.io.File;
import java.sql.Timestamp;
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
import com.feedertech.common.model.CustomerDtlBean;
import com.feedertech.common.model.CustomerMasterBean;
import com.feedertech.common.model.CustomerMasterResultBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.country.CommonMsgUtil;
import com.feedertech.master.general.customerPayerCodeCreation.CustPayCodeBean;
import com.feedertech.master.general.customerPayerCodeCreation.CustPayCodeQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.bkgrequest.BookingRequestHeader;
import com.feedertech.salesmktg.quotation.QuotationBean;

@Repository
public class CustomerMasterDAOImpl implements CustomerMasterDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CustomerMasterDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	
	@Value("${report.export.files.absolutePath}")
	private String customerPath;
	@Override
	public List<CustomerMasterBean> getCustomerList(int limit, int offset) throws CustomException {
		List<CustomerMasterBean> lCustomerMasterBean = new ArrayList<>();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//			if(userDetails.isAgent()) {
//				lCustomerMasterBean = jdbcTemplate.query(CustomerMasterQueryUtil.GET_CUSTOMER_LIST_for_Agent, new Object[] { userDetails.getUserId()}, 
//						new BeanPropertyRowMapper<>(CustomerMasterBean.class));
//				}
//			else {
//				lCustomerMasterBean = jdbcTemplate.query(CustomerMasterQueryUtil.GET_CUSTOMER_LIST,
//						new BeanPropertyRowMapper<>(CustomerMasterBean.class));
//			}
			
			lCustomerMasterBean = jdbcTemplate.query(CustomerMasterQueryUtil.GET_CUSTOMER_LIST,
					new BeanPropertyRowMapper<>(CustomerMasterBean.class));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lCustomerMasterBean;
	}

	@Override
	public List<SelectivityBean> getCustomerShortNames() throws Exception {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(CustomerMasterQueryUtil.GET_CUSTOMER_SHORTNAME_LIST,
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(CustomerMasterQueryUtil.GET_COUNTRY_LIST,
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
	public List<SelectivityBean> getCustomerTypeList() throws Exception {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(CustomerMasterQueryUtil.GET_CUSTOMER_SHORTNAME_LIST,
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(CustomerMasterQueryUtil.GET_COUNTRY_FOR_PAYMENT,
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(CustomerMasterQueryUtil.GET_CURREENCY,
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(CustomerMasterQueryUtil.GET_PORT_LIST,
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
	public List<SelectivityBean> getcountrybasedport(String port) throws Exception {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(CustomerMasterQueryUtil.getcountrybasedport,new Object[]{port},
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(CustomerMasterQueryUtil.PAYER_NAME,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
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

	@Override
	public boolean checkCustomerExist(CustomMasterBean customerMasterBean) throws CustomException {

		boolean isDuplicate = false;

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (!customerMasterBean.isEdit()) {
				int i = jdbcTemplate.queryForInt(CustomerMasterQueryUtil.CHECK_CUSTOMER_SHORTNAME,
						new Object[] { customerMasterBean.getCustomerShortName() });
				if (i > 0) {
					isDuplicate = true;
				} else {
					isDuplicate = false;
				}
			} else {

				int i = jdbcTemplate.queryForInt(CustomerMasterQueryUtil.CHECK_CUSTOME_SHORTNAME_FORUPDATE,
						new Object[] { customerMasterBean.getCustomerShortName(), customerMasterBean.getCustomerCode() });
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
	@Transactional
	public boolean saveCustomer(CustomMasterBean customerMasterBean,String userId) throws CustomException, ParseException {
		boolean issucces = false;
		String subSlot = "";
		String slotOp = "";
		String refId = customerMasterBean.getCustomerCode();
		refId = refId == null?"":refId;
		try{
		UserDetail userDetails1 = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		if (customerMasterBean.getCustomerCode() == null || customerMasterBean.getCustomerCode() == "" || customerMasterBean.getCustomerCode().startsWith("CP")) {
			
				int value = 0;
				String getCustomerCodeAutoIncrement = "";
//				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				getCustomerCodeAutoIncrement = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.GENERATE_CUSTOMER_CODE, new Object[] { "C","C" },
						String.class);
				getCustomerCodeAutoIncrement = "C" + getCustomerCodeAutoIncrement;
				Object[] paramsCountry = new Object[] { customerMasterBean.getCountryName() };
				int[] typesCountry = new int[] { Types.VARCHAR };
//				String countryName = "";
//				try {
//					countryName = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.GET_COUNTRY_NAME, paramsCountry, typesCountry, String.class);
//				} catch (EmptyResultDataAccessException ex) {
//					countryName = "";
//				}

				String mloType = "";
				if(customerMasterBean.getSlotOperator() != null && customerMasterBean.getSlotOperator() != "") {
				slotOp = customerMasterBean.getSlotOperator().equalsIgnoreCase("Y") ? customerMasterBean.getSlotOperator() : "N";
				}
				if(customerMasterBean.getSubSlot() != null && customerMasterBean.getSubSlot() != "") {
				subSlot = customerMasterBean.getSubSlot().equalsIgnoreCase("Y") ? customerMasterBean.getSubSlot() : "N";
				}
				String category = null;
				String companyType = null;
				String typeOfCustomer = null;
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
					typeOfCustomer = !customerMasterBean.getTypeOfCustGrp().isEmpty() ? customerMasterBean.getTypeOfCustGrp() : "";
					depositAmt = customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D") ? customerMasterBean.getDepositAmt() : 0.0;
				} else {
					typeOfCustomer = "";
				}
				if (customerMasterBean.getTypeOfCustGrp() != null) {
					creditAmt = customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C") ? Double.valueOf(customerMasterBean.getCreditLimitAmt())
							: 0.0;
					creditDays = customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C") ? Integer.valueOf(customerMasterBean
							.getCreditLimitDays()) : 0;
				}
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

				/*
				 * if (customerMasterBean.isSlotOperator()) { if
				 * (mloType.equals("")) mloType = "A"; else mloType = mloType +
				 * "," + "A"; }
				 */
				String Str = customerMasterBean.getCustomerShortName();
				String Str1 = customerMasterBean.getCustomerName();
				customerMasterBean.setCustomerCode(getCustomerCodeAutoIncrement);
				String cusShortName = Str.trim();
				String cusName = Str1.trim();
				System.out.println(Str + "++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++" + cusShortName);
				String accountheadtype = "C" + (CommonExcelUtils.getOnlyStrings(customerMasterBean.getCustomerName()));
				String acct_head_code = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.CHECK_CUSTOMER_ACCT_HEAD,
						new Object[] { accountheadtype,accountheadtype }, String.class);
				acct_head_code = accountheadtype + acct_head_code;
				System.out.println("acct_head_code=" + acct_head_code);
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.DOUBLE , Types.VARCHAR , Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR  };
				Object[] params = new Object[] { getCustomerCodeAutoIncrement, cusName, customerMasterBean.getAddress(),
						customerMasterBean.getAddress1() , customerMasterBean.getCountryName(), customerMasterBean.getTelOfficeNum(),
						customerMasterBean.getFaxNo(), customerMasterBean.getTelexNum(), customerMasterBean.getEmail(),
						customerMasterBean.getCrLimit(), customerMasterBean.getCurrency(), customerMasterBean.getExchangeRate(),
						customerMasterBean.getTeleNumber(), customerMasterBean.getFaxNum(), mloType, customerMasterBean.getActive(),
						customerMasterBean.getShareOfRVC(), customerMasterBean.getSlotSwap(), customerMasterBean.getCostRevenueSpaceShare(),
						customerMasterBean.getDeadFreight(), customerMasterBean.getEmailBooking(), customerMasterBean.getEmailPricing(),
						customerMasterBean.getEmailOperations(), customerMasterBean.getEmailFinance(), customerMasterBean.getBookingCntctPrsn(),
						customerMasterBean.getPricingCntctPrsn(), customerMasterBean.getOperationsCntctPrsn(),
						customerMasterBean.getFinanceCntctPrsn(), customerMasterBean.getBookingCntctPrsnEmail(),
						customerMasterBean.getPricingCntctPrsnEmail(), customerMasterBean.getOperationsCntctPrsnEmail(),
						customerMasterBean.getFinanceCntctPrsnEmail(), Str, userId, acct_head_code, customerMasterBean.getBlRelated(),
						typeOfCustomer, customerMasterBean.getCity(), companyType, customerMasterBean.getArea(),
						customerMasterBean.getAttachFileGroup(), category, depositAmt, customerMasterBean.getControllingAgent(), slotOp,
						customerMasterBean.getCreditCustType(), customerMasterBean.getTypeofCustomer(), countryForInvoice,
						customerMasterBean.getIsVesselGrp(), customerMasterBean.getCustomer_category(), customerMasterBean.getRelatedParty(),
						subSlot, creditAmt, creditDays , customerMasterBean.getFinanceAttn(),customerMasterBean.getInvoiceEmailId(), customerMasterBean.getVatNo(),customerMasterBean.getCentralizedactive(),customerMasterBean.getArrivalnoticeEmail(),customerMasterBean.getLegalapprove(),customerMasterBean.getTerritoryCode(),customerMasterBean.getSalesPerson() };
				System.out.println("financereturn"  + customerMasterBean.getFinanceAttn());
				System.out.println("getInvoiceEmailId"  + customerMasterBean.getInvoiceEmailId());
				System.out.println(types.length);
				System.out.println(params.length);


				value = jdbcTemplate.update(CustomerMasterQueryUtil.INSERT_CUSTOMER, params, types);
				
				if (customerMasterBean.getActive().equals("N")) {

					Integer count1 = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.CheckE_mail_Bank,new Object[] { getCustomerCodeAutoIncrement }, Integer.class);
					if (count1 == 1) {
						value = jdbcTemplate.update(CustomerMasterQueryUtil.Update_Email_Bank, customerMasterBean.getActive(),getCustomerCodeAutoIncrement);	
					}
				}else {
					Integer count1 = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.CheckE_mail_Bank,new Object[] { getCustomerCodeAutoIncrement }, Integer.class);
					if (count1 == 1) {
						value = jdbcTemplate.update(CustomerMasterQueryUtil.Update_Email_Bank, customerMasterBean.getActive(),getCustomerCodeAutoIncrement);	
					}
				}
				

				if (value != 0) {
					
					issucces = true;
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					UserLog userLog = userlogDao.userLogForInsert(customerMasterBean, getCustomerCodeAutoIncrement, userDetails.getUserId());
					auditLogDao.auditLogForInsert(customerMasterBean, userLog, null);
				}
				if (customerMasterBean.getCustomerVoyageList() != null) {
					int[] typesCustDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR};
					for (CustomerDtlBean customerDtlBean : customerMasterBean.getCustomerVoyageList()) {
						int slNo = jdbcTemplate.queryForInt(CustomerMasterQueryUtil.SL_NO,new Object[]{getCustomerCodeAutoIncrement.toUpperCase()});
						Object[] custDtlParams = new Object[] { getCustomerCodeAutoIncrement.toUpperCase(), customerDtlBean.getPolCode(),
								customerDtlBean.getPodCode(), customerDtlBean.getPayerCode(), slNo };
						if (!(customerDtlBean.getPolCode().equals("01"))) {
							 
							jdbcTemplate.update(CustomerMasterQueryUtil.INSERT_CUSTOMER_DTL, custDtlParams, typesCustDtl);
							UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
							UserLog userLog = userlogDao.userLogForInsert(customerDtlBean, customerDtlBean.getPayerCode(), userDetails.getUserId());
							auditLogDao.auditLogForInsert(customerDtlBean, userLog, null);
						}
					}
				}
				
				if(refId != null && refId.startsWith("CP")) {
				jdbcTemplate.update(CustPayCodeQueryUtil.update_status_customer, customerMasterBean.getCustomerName(),refId);
				sendCreatedMail(refId,getCustomerCodeAutoIncrement);
				}
		        sendMail(customerMasterBean, userDetails1.getUserId(),getCustomerCodeAutoIncrement);
		} else {
			
			if(customerMasterBean.getFromDate() != null && !customerMasterBean.getFromDate().isEmpty()) {
				int count = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.CheckCategoryCount,new Object[] { customerMasterBean.getFromDate(),customerMasterBean.getCustomerCode() }, Integer.class);
				if( count == 0) {
				issucces = updateCustomer(customerMasterBean);
				
				}else {
					issucces = false;
				}
			} else {
				issucces = updateCustomer(customerMasterBean);
			

			}

		}
		}catch(Exception e) {
			e.printStackTrace();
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
				MailUtility.sendMail(email, "");
					
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	@Transactional
	public boolean updateCustomerCredtCont(CustomMasterBean customerMasterBean,String userId) throws CustomException, ParseException {
		
		boolean issucces = false;
		int value = 0;
		String typeOfCustomer = null;
		double depositAmt = 0.0;
		double creditAmt = 0.0;
		Integer creditDays = 0;
			
		try{
			if (customerMasterBean.getTypeOfCustGrp() != null) {
				typeOfCustomer = !customerMasterBean.getTypeOfCustGrp().isEmpty() ? customerMasterBean.getTypeOfCustGrp() : "";
				depositAmt = customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D") ? customerMasterBean.getDepositAmt() : 0.0;
			} else {
				typeOfCustomer = "";
			}
			if (customerMasterBean.getTypeOfCustGrp() != null) {
				creditAmt = customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C") ? Double.valueOf(customerMasterBean.getCreditLimitAmt())
						: 0.0;
				creditDays = customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C") ? Integer.valueOf(customerMasterBean
						.getCreditLimitDays()) : 0;
			}
			
			int[] types = new int[] { Types.VARCHAR, Types.DOUBLE, Types.DOUBLE, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR };
			
			Object[] params = new Object[] { customerMasterBean.getTypeOfCustGrp(), depositAmt, creditAmt, creditDays, userId, customerMasterBean.getCustomerCode() };

			value = jdbcTemplate.update(CustomerMasterQueryUtil.UPDATE_MLO_CC_QUERY, params, types);
			issucces = true;
		} catch (Exception ex) {
			ex.printStackTrace();		
		}
		
		return issucces;
	}

	@Override
	public Double getCurrency(String currencyCode) throws Exception {
		// TODO Auto-generated method stub
		Double exRate = 0.0;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] type = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { currencyCode };
			exRate = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.GET_EXRATE, params, type, Double.class);

		} catch (EmptyResultDataAccessException ex) {
			exRate =0.0;
		}
		return exRate;
	}

	@Override
	public boolean deleteCustomer(String customerCode) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			CustomMasterBean objCustomerBean = getCustomer(customerCode);
		 List<CustomerDtlBean> objCustomerBeanDtl  = getCustomerDetail(customerCode);
			value = jdbcTemplate.update(CustomerMasterQueryUtil.DELETE_MLO_DTL, customerCode);
			value = jdbcTemplate.update(CustomerMasterQueryUtil.delete_file, customerCode);
		    value = jdbcTemplate.update(CustomerMasterQueryUtil.DELETE_MLO, customerCode);
		    value = jdbcTemplate.update(CustomerMasterQueryUtil.DELETE_MLO_EMAIL_BANK, customerCode);
			deleteSavedFile(customerCode);
		    value = jdbcTemplate.update(CustomerMasterQueryUtil.DELETE_CUSTOMER_Categroy_DETAIL, customerCode);
			issucces = true;
			UserLog	userLog = userlogDao.userLogForDelete(objCustomerBeanDtl, objCustomerBean.getCustomerCode(), userDetails.getUserId());
		    auditLogDao.auditLogForDelete(objCustomerBeanDtl, userLog, null);
		     userLog = userlogDao.userLogForDelete(objCustomerBean, objCustomerBean.getCustomerCode(), userDetails.getUserId());
		    auditLogDao.auditLogForDelete(objCustomerBean, userLog, null);	
	
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CommonMsgUtil.ERROR_DELETE);
		}
		return issucces;
	}
	
	public CustomMasterBean getCustomer(String customerCode) throws CustomException {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(customerCode);
			CustomMasterBean currencyBean = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.SELECT_MLO, new Object[] { customerCode },
					new BeanPropertyRowMapper<>(CustomMasterBean.class));
			return currencyBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting Customer");
		}
	}
	
	public List<CustomerDtlBean> getCustomerDetail(String customerCode) throws CustomException {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(customerCode);
			List<CustomerDtlBean> cusDetailBean = jdbcTemplate.query(CustomerMasterQueryUtil.SELECT_MLO_DTL,new Object[] { customerCode },
					new BeanPropertyRowMapper<>(CustomerDtlBean.class));
	/*		CustomerDtlBean cusDetailBean = jdbcTemplate.query(CustomerMasterQueryUtil.SELECT_MLO_DTL, new Object[] { customerCode },
					new BeanPropertyRowMapper<CustomerDtlBean>(CustomerDtlBean.class));*/
			return cusDetailBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting Customer Detail");
		}
	}

	public boolean deleteCustomerDtl(String customerCode) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			value = jdbcTemplate.update(CustomerMasterQueryUtil.DELETE_MLO_DTL, customerCode);
			issucces = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CommonMsgUtil.ERROR_DELETE);
		}
		return issucces;
	}

	@Override
	public CustomMasterBean editCustomer(String customerCode) throws CustomException {

		CustomMasterBean customMasterBean = new CustomMasterBean();
		// customMasterBean = viewCustomer(customerCode);

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { customerCode };
			customMasterBean = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.SELECT_MLO, params, types,
					new BeanPropertyRowMapper<>(CustomMasterBean.class));
			customMasterBean = mloSplit(customMasterBean.getCustomerType(), customMasterBean);
			customMasterBean.setEdit(true);
			customMasterBean = getCustomerDtl(customMasterBean);
			customMasterBean.setCustomerMasterCommDetails(getCustomCommDetail(customerCode).getCustomerMasterCommDetails());
		//	customMasterBean.setCustomerCategoryList(getCategory(customerCode).getCustomerCategoryList());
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

	public CustomMasterBean getCustomerDtl(CustomMasterBean customMasterBean) throws CustomException {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { customMasterBean.getCustomerCode() };
			List<CustomerDtlBean> customerDtlBeans = jdbcTemplate.query(CustomerMasterQueryUtil.SELECT_MLO_DTL, params, types,
					new BeanPropertyRowMapper<>(CustomerDtlBean.class));
			customMasterBean.setCustomerVoyageList(customerDtlBeans);
		} catch (Exception ex) {
			//LOGGER.error("Error in Delete", ex);
			throw new CustomException(CommonMsgUtil.ERROR_EDIT);
		}
		return customMasterBean;
	}
	
	public CustomMasterBean getCustomerDtlWithPayerName(CustomMasterBean customMasterBean) throws CustomException {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { customMasterBean.getCustomerCode() };
			List<CustomerDtlBean> customerDtlBeans = jdbcTemplate.query(CustomerMasterQueryUtil.SELECT_MLO_DTL_WITH_PAYER, params, types,
					new BeanPropertyRowMapper<>(CustomerDtlBean.class));
			customMasterBean.setCustomerVoyageList(customerDtlBeans);
		} catch (Exception ex) {
			//LOGGER.error("Error in Delete", ex);
			throw new CustomException(CommonMsgUtil.ERROR_EDIT);
		}
		return customMasterBean;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	public String checkDoubleData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0.0" : value;
		} catch (Exception e) {

			return "0.0";
		}

		return value;
	}

	public String checkIntegerData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0" : value;
		} catch (Exception e) {

			return "0";
		}

		return value;
	}
	
	
	public boolean updateCustomer(CustomMasterBean customMasterBean) throws CustomException, ParseException {
		
		boolean issucces = false;
		int value = 0;
		String customerCode = "";
		String categoryDate = "";
		String customerCategory = "";
		String oldCategory = "";
		String mloType = "";
	//	String userId = "M001";
		String Str = customMasterBean.getCustomerShortName();
		String Str1 = customMasterBean.getCustomerName();
		String cusShortName = Str.trim();
		String cusName = Str1.trim();
		String category = null;
		double depositAmt = 0.0;
		double creditAmt = 0.0;
		Integer creditDays = 0;
		String slotOp = null;
		String subSlot = null;
		Integer count = 0;
		int countCat = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId  = userDetails.getUserId();
		
		
			
		try{
		if (customMasterBean.getCompanyTypeGrp() != null) {
			category = customMasterBean.getCompanyTypeGrp().equalsIgnoreCase("NVOCC") ? customMasterBean.getCategoryWise() : "";
		} else {
			category = "";
		}
		if (customMasterBean.getTypeOfCustGrp() != null) {
			depositAmt = checkData(customMasterBean.getTypeOfCustGrp()).equalsIgnoreCase("D") ? customMasterBean.getDepositAmt() : 0.0;
		}
		if (customMasterBean.getTypeOfCustGrp() != null) {
			System.out.println(customMasterBean.getTypeOfCustGrp());
			creditAmt = checkData(customMasterBean.getTypeOfCustGrp()).equalsIgnoreCase("C") ? Double.valueOf(checkDoubleData(customMasterBean
					.getCreditLimitAmt())) : 0.0;
			creditDays = checkData(customMasterBean.getTypeOfCustGrp()).equalsIgnoreCase("C") ? Integer.valueOf(checkIntegerData(customMasterBean
					.getCreditLimitDays())) : 0;
		}
		if (customMasterBean.getSlotOperator() != null) {
			slotOp = checkData(customMasterBean.getSlotOperator()).equalsIgnoreCase("Y") ? customMasterBean.getSlotOperator() : "N";
		} else {
			slotOp = "N";
		}

		if (customMasterBean.getSubSlot() != null) {
			subSlot = customMasterBean.getSubSlot().equalsIgnoreCase("Y") ? customMasterBean.getSubSlot() : "N";
		} else {
			subSlot = "N";
		}
		String countryCodeForpaymentTerms = "";
		if (customMasterBean.getPaymentCenter() != null){
			countryCodeForpaymentTerms = customMasterBean.getPaymentCenter().equals("01") ? "" : customMasterBean.getPaymentCenter();
		}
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

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			customerCode = customMasterBean.getCustomerCode();
			categoryDate = customMasterBean.getFromDate();
		    customerCategory = customMasterBean.getCustomer_category();
		    oldCategory = customMasterBean.getOldCategory();
			CustomMasterBean objCustomerBeanOld = getCustomer(customerCode);
			List<CustomerDtlBean> objCustomerBeanDetailOld = getCustomerDetail(customerCode);
			boolean isDeleted = deleteCustomerDtl(customerCode);
			if(customerCode != null && customMasterBean.getFromDate() != null && customMasterBean.isCheckCategory()) {
				
				boolean isInsert = getCustCategory(customerCode,categoryDate,customerCategory,oldCategory);
				
			}
			
			
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,Types.VARCHAR ,Types.VARCHAR,Types.VARCHAR};
			/*
			 * "MLO_COUNTRY_ID=?, MLO_OFF_TEL_NUM=?,  MLO_FAX_NUM=?, " +
			 * "MLO_TELEX_NUM=?, MLO_EMAIL=?, MLO_CREDIT_LIMIT=?, " +
			 * "MLO_CURR_CODE=?, MLO_EXG_RATE=?, MLO_CONTACT_TEL_NUM=?, " +
			 * "MLO_CONTACT_FAX_NUM=?, MLO_TYPE=?, MLO_ACTIVE=?, " +
			 * "MLO_JV_TYPE_SHARE_RVC=?, MLO_JV_TYPE_SLOT_SWAP=?, " +
			 * "MLO_JV_TYPE_COST=?, MLO_JV_TYPE_DEAD_FREIGHT=?, EMAIL_BOOKING=?,"
			 * + " EMAIL_PRICING_SALES = ?, EMAIL_OPERATIONS = ?, " +
			 * "EMAIL_FINANCE = ?, MLO_BOOKING_CONTACT_PERSON = ?, " +
			 * "MLO_PRICING_CONTACT_PERSON = ?, MLO_OPERATION_CONTACT_PERSON = ?"
			 * + ", MLO_FINANCE_CONTACT_PERSON = ?, MLO_BOOKING_EMAIL = ?, " +
			 * "MLO_PRICING_EMAIL = ?, MLO_OPERATION_EMAIL = ?, " +
			 * "MLO_FINANCE_EMAIL = ?, MLO_SHORT_NAME = ?,modified_by = ?," +
			 * "modified_date=sysDate ,bl_related=?,type_of_cust=?,mlo_city=?,"
			 * + "COMPANY_TYPE=?,MLO_AREA=?,ATTACH_FILE_FORMAT=?,CATEGORY=?," +
			 * "DEPOSITAMT=?,CONTROLLING_AGENT=?, SLOT_TYPE= ?, " +
			 * "credit_block_status=?,credit_mlo_type=?,MLO_OR_PAYER=?,PAYMENT_CENTER_COUNTRY=?,IS_VSL_OPERATOR=?,MLO_CATEGORY=? where MLO_CODE = ?"
			 * ;
			 */

			Object[] params = new Object[] { cusName, customMasterBean.getAddress(), customMasterBean.getAddress1(),
					customMasterBean.getCountryName(), customMasterBean.getTelOfficeNum(), customMasterBean.getFaxNo(),
					customMasterBean.getTelexNum(), customMasterBean.getEmail(), customMasterBean.getCrLimit(), customMasterBean.getCurrency(),
					customMasterBean.getExchangeRate(), customMasterBean.getTeleNumber(), customMasterBean.getFaxNum(), mloType,
					customMasterBean.getActive(), customMasterBean.getShareOfRVC(), customMasterBean.getSlotSwap(),
					customMasterBean.getCostRevenueSpaceShare(), customMasterBean.getDeadFreight(), customMasterBean.getEmailBooking(),
					customMasterBean.getEmailPricing(), customMasterBean.getEmailOperations(), customMasterBean.getEmailFinance(),
					customMasterBean.getBookingCntctPrsn(), customMasterBean.getPricingCntctPrsn(), customMasterBean.getOperationsCntctPrsn(),
					customMasterBean.getFinanceCntctPrsn(), customMasterBean.getBookingCntctPrsnEmail(), customMasterBean.getPricingCntctPrsnEmail(),
					customMasterBean.getOperationsCntctPrsnEmail(), customMasterBean.getFinanceCntctPrsnEmail(), cusShortName, userId,
					customMasterBean.getBlRelated(), customMasterBean.getTypeOfCustGrp(), customMasterBean.getCity(),
					customMasterBean.getCompanyTypeGrp(), customMasterBean.getArea(), customMasterBean.getAttachFileGroup(), category, depositAmt,
					customMasterBean.getControllingAgent(), slotOp, customMasterBean.getCreditBlockHidden(), customMasterBean.getCreditCustType(),
					customMasterBean.getTypeofCustomer(), countryCodeForpaymentTerms, customMasterBean.getIsVesselGrp(),
					customMasterBean.getCustomer_category(), customMasterBean.getRelatedParty(), subSlot, creditAmt, creditDays,customMasterBean.getFinanceAttn(),customMasterBean.getInvoiceEmailId(), customMasterBean.getVatNo(),customMasterBean.getCentralizedactive(),customMasterBean.getArrivalnoticeEmail(),customMasterBean.getLegalapprove(),customMasterBean.getTerritoryCode(),customMasterBean.getSalesPerson(),customerCode };

			value = jdbcTemplate.update(CustomerMasterQueryUtil.UPDATE_MLO_QUERY, params, types);
			
			if (customMasterBean.getActive().equals("N")) {

				Integer count1 = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.CheckE_mail_Bank,new Object[] { customerCode }, Integer.class);
				if (count1 == 1) {
					value = jdbcTemplate.update(CustomerMasterQueryUtil.Update_Email_Bank, customMasterBean.getActive(),customerCode);
				}
			}else {
				Integer count1 = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.CheckE_mail_Bank,new Object[] { customerCode }, Integer.class);
				if (count1 == 1) {
					value = jdbcTemplate.update(CustomerMasterQueryUtil.Update_Email_Bank, customMasterBean.getActive(),customerCode);	
				}
			}
			
			if (customMasterBean.getRemarks() != null && !customMasterBean.getRemarks().isEmpty()) {
				int[] typesReason = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] reasonParams = new Object[] { customerCode.toUpperCase(), userDetails.getUserId(), customMasterBean.getRemarks() };
				jdbcTemplate.update(CustomerMasterQueryUtil.INSERT_CUSTOMER_UPDATE_REASON, reasonParams, typesReason);
			}
			
		
			if(customMasterBean.getFromDate() != null && !customMasterBean.getFromDate().isEmpty() && customMasterBean.isCheckCategory()) {
				count = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.CheckCategoryCount,new Object[] { customMasterBean.getFromDate(),customMasterBean.getCustomerCode() }, Integer.class);
				
				if( count == 0) {
		
			boolean isUpdate = updateCustCategory(customerCode,categoryDate,oldCategory);
				
				}else {
					issucces = false;
				}
			
			}
						
			if (customMasterBean.getFromDate() != null && !customMasterBean.getFromDate().isEmpty() && customMasterBean.isCheckCategory()) {
				
				countCat = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.CheckCategoryCount,new Object[] { customMasterBean.getFromDate(),customMasterBean.getCustomerCode() }, Integer.class);
				
				if( countCat == 0) {
					
				int[] typesReason = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] reasonParams = new Object[] { customerCode.toUpperCase(),customMasterBean.getFromDate(),customMasterBean.getCustomer_category() };
				jdbcTemplate.update(CustomerMasterQueryUtil.INSERT_CUSTOMER_CATEGORY_DETAIL, reasonParams, typesReason);
				
				}else {
					issucces = false;
				}
			}
			
			System.out.println("Update Value" + value);
	        UpdateMail(customMasterBean,cusName, userDetails.getUserId(),customerCode, customMasterBean.getRemarks());

			if (value != 0) {
				issucces = true;				
				UserLog userLog = userlogDao.userLogForUpdate(objCustomerBeanOld, customMasterBean, customerCode, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objCustomerBeanOld, customMasterBean, userLog, null);
			}
			if (customMasterBean.getCustomerVoyageList() != null) {
			
				int[] typesCustDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,  Types.VARCHAR };
				for (CustomerDtlBean customerDtlBean : customMasterBean.getCustomerVoyageList()) {
					int slNo = jdbcTemplate.queryForInt(CustomerMasterQueryUtil.SL_NO,new Object[]{customerCode.toUpperCase()});
					Object[] custDtlParams = new Object[] { customerCode.toUpperCase(), customerDtlBean.getPolCode(), customerDtlBean.getPodCode(),
							customerDtlBean.getPayerCode(), slNo };
				
						jdbcTemplate.update(CustomerMasterQueryUtil.INSERT_CUSTOMER_DTL, custDtlParams, typesCustDtl);
						UserLog userLog = userlogDao.userLogForInsert(customerDtlBean, customerCode, userDetails.getUserId());
						auditLogDao.auditLogForInsert(customerDtlBean, userLog, null);
			/*			UserLog userLog = userlogDao.userLogForUpdate(objCustomerBeanDetailOld, customerDtlBean, customerCode, userDetails.getUserId());
						auditLogDao.auditLogForUpdate(objCustomerBeanDetailOld, customerDtlBean, userLog, null);*/
					
				
				}
			}
		
		}catch (Exception ex) {
			ex.printStackTrace();;
			//LOGGER.error("Error in update", ex);
			throw new CustomException(CommonMsgUtil.ERROR_EDIT);
		
		}
		
		return issucces;
	}

	private boolean updateCustCategory(String customerCode, String categoryDate, String oldCategory) {
		// TODO Auto-generated method stub
		boolean isupdate = false;
		CustomMasterBean customMasterBean = new CustomMasterBean();
		try {
		if (oldCategory != null && !oldCategory.isEmpty()) {
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerMasterQueryUtil.GET_Date, new Object[] { customerCode });
			
			CustomMasterBean bean = new CustomMasterBean();
			for (Map row : rows) {
				
			bean.setFromDate((String) row.get("from_date"));
			bean.setCustomerCode((String) row.get("mlo_code"));
			}
			
			int[] typesReason = new int[] {  Types.VARCHAR ,Types.VARCHAR,Types.VARCHAR };
			Object[] reasonParams = new Object[] { categoryDate,customerCode.toUpperCase(),bean.getFromDate() };
			jdbcTemplate.update(CustomerMasterQueryUtil.UPDATE_CUSTOMER_CATEGORY_DETAIL, reasonParams, typesReason);
			isupdate = true;
		}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return isupdate;
	}

	private boolean getCustCategory(String customerCode, String categoryDate, String customerCategory,String oldCategory) throws ParseException {
		// TODO Auto-generated method stub
		boolean issuccess = false;
		boolean select = false;
		int count = 0;
		try {
		if(customerCode != null) {
			
			count = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.Check,new Object[] { customerCode , oldCategory} , Integer.class);
			
			if (count == 0) {
							
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerMasterQueryUtil.GET_Category, new Object[] { customerCode });
			
			CustomMasterBean bean = new CustomMasterBean();
			for (Map row : rows) {
			bean.setCustomer_category((String) row.get("mlo_category"));
			bean.setCustomerCode((String) row.get("mlo_code"));
			}
			//SimpleDateFormat format = new SimpleDateFormat("MM/dd/yyyy");
			//String myDefaultDate = "01/01/2018";
			jdbcTemplate.update(CustomerMasterQueryUtil.INSERT_OLD_CUSTOMER_CATEGORY_DETAIL, bean.getCustomerCode(),categoryDate,bean.getCustomer_category());
			issuccess = true;
			
		}else {
			
			issuccess = false;
		}
	}
		}catch (Exception e){
			e.printStackTrace();
		}
		return issuccess;
	}

	private CustomMasterBean mloSplit(String mloType, CustomMasterBean mloMaster) {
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
	public CustomMasterBean viewCustomer(String customerCode) throws CustomException {
		CustomMasterBean customMasterBean = new CustomMasterBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.DATE, -30);
			System.out.println("Date = " + cal.getTime());
			DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
			Date date = new Date();
			System.out.println(dateFormat.format(date));
			List<CustomMasterBean> fileList = new ArrayList<>();
			List<CustomMasterBean> fileListCCA = new ArrayList<>();

			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { customerCode };
			customMasterBean = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.SELECT_MLO, params, types,
					new BeanPropertyRowMapper<>(CustomMasterBean.class));
			customMasterBean = mloSplit(customMasterBean.getCustomerType(), customMasterBean);
			customMasterBean.setEdit(true);
			customMasterBean = getCustomerDtl(customMasterBean);
			int[] typesMLOOut = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] paramsMLOOut = new Object[] { dateFormat.format(cal.getTime()), dateFormat.format(date), customMasterBean.getCountryName(),
					customMasterBean.getCustomerCode() };
			
			fileList = jdbcTemplate.query(CustomerMasterQueryUtil.getFileList, new Object[] { customerCode },new BeanPropertyRowMapper<>(CustomMasterBean.class));
			customMasterBean.setFileList(fileList);
			
			fileListCCA = jdbcTemplate.query(CustomerMasterQueryUtil.getFileListCCA, new Object[] { customerCode },new BeanPropertyRowMapper<>(CustomMasterBean.class));
			customMasterBean.setFileListCCA(fileListCCA);
			
			if(customMasterBean.getCentralizedactive()==null || customMasterBean.getCentralizedactive().isEmpty()) {
				customMasterBean.setCentralizedactive("N");
			}
			
			
			/*
			 * List<Map<String, Object>> customerMap =
			 * jdbcTemplate.queryForList(CustomerMasterQueryUtil.SELECT_MLO_OUT,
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
			int[] oldRemarks = new int[] { Types.VARCHAR };
			Object[] paramsoldRemarks = new Object[] { customerCode };
			List<Map<String, Object>> oldRemarksMap = jdbcTemplate.queryForList(CustomerMasterQueryUtil.get_oldRemarks,paramsoldRemarks, oldRemarks);
			if (oldRemarksMap.size() > 0) {
				for (Map<String, Object> rMap : oldRemarksMap) {
					customMasterBean.setOldremarks((String) rMap.get("remarks"));
				}
			} else {
				customMasterBean.setOldremarks("");
			}

			int[] typesCountrypmnt = new int[] { Types.VARCHAR };
			Object[] paramsCountrypmnt = new Object[] { customMasterBean.getPaymentCenter() };
			List<Map<String, Object>> countryPaymentMap = jdbcTemplate.queryForList(CustomerMasterQueryUtil.SELECT_COUNTRYFORPAYMENT_TERMS_NAME,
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
			List<Map<String, Object>> mloTteus = jdbcTemplate.queryForList(CustomerMasterQueryUtil.SELECT_MLO_TTEUS, paramsMLOTteus, typesMLOTteus);
			if (mloTteus.size() > 0) {
				for (Map<String, Object> cMap : mloTteus) {
					customMasterBean.setCustomerTeus((String) cMap.get("Total"));
					customMasterBean.setCustomerTeusRank(cMap.get("Ranking").toString());
				}
			} else {
				customMasterBean.setCustomerTeus("");
				customMasterBean.setCustomerTeusRank("");
			}
			
			List<Map<String, Object>> mloIncome = jdbcTemplate.queryForList(CustomerMasterQueryUtil.SELECT_MLO_INCOME, paramsMLOTteus, typesMLOTteus);
			if (mloTteus.size() > 0) {
				for (Map<String, Object> cMap : mloIncome) {
					customMasterBean.setCustomerAmount((String) cMap.get("Total"));
					customMasterBean.setCustomerRank(cMap.get("Ranking").toString());
				}
			} else {
				customMasterBean.setCustomerAmount("");
				customMasterBean.setCustomerRank("");
			}
			
			List<Map<String, Object>> mloOutStanding = jdbcTemplate.queryForList(CustomerMasterQueryUtil.SELECT_MLO_OUSTANDING_AMOUNT,
					paramsMLOTteus, typesMLOTteus);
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
	public CustomMasterBean viewCustomerWithPayerName(String customerCode) throws CustomException {
		CustomMasterBean customMasterBean = new CustomMasterBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.DATE, -30);
			System.out.println("Date = " + cal.getTime());
			DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
			Date date = new Date();
			System.out.println(dateFormat.format(date));
			List<CustomMasterBean> fileList = new ArrayList<>();
			
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { customerCode };
			customMasterBean = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.SELECT_MLO, params, types,
					new BeanPropertyRowMapper<>(CustomMasterBean.class));
			customMasterBean = mloSplit(customMasterBean.getCustomerType(), customMasterBean);
			customMasterBean.setEdit(true);
			customMasterBean = getCustomerDtlWithPayerName(customMasterBean);
			int[] typesMLOOut = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] paramsMLOOut = new Object[] { dateFormat.format(cal.getTime()), dateFormat.format(date), customMasterBean.getCountryName(),
					customMasterBean.getCustomerCode() };
			
			fileList = jdbcTemplate.query(CustomerMasterQueryUtil.getFileList, new Object[] { customerCode },new BeanPropertyRowMapper<>(CustomMasterBean.class));
			customMasterBean.setFileList(fileList);
			
			if(customMasterBean.getCentralizedactive()==null || customMasterBean.getCentralizedactive().isEmpty()) {
				customMasterBean.setCentralizedactive("N");
			}
			
			
			/*
			 * List<Map<String, Object>> customerMap =
			 * jdbcTemplate.queryForList(CustomerMasterQueryUtil.SELECT_MLO_OUT,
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
			int[] oldRemarks = new int[] { Types.VARCHAR };
			Object[] paramsoldRemarks = new Object[] { customerCode };
			List<Map<String, Object>> oldRemarksMap = jdbcTemplate.queryForList(CustomerMasterQueryUtil.get_oldRemarks,paramsoldRemarks, oldRemarks);
			if (oldRemarksMap.size() > 0) {
				for (Map<String, Object> rMap : oldRemarksMap) {
					customMasterBean.setOldremarks((String) rMap.get("remarks"));
				}
			} else {
				customMasterBean.setOldremarks("");
			}
			
			int[] typesCountrypmnt = new int[] { Types.VARCHAR };
			Object[] paramsCountrypmnt = new Object[] { customMasterBean.getPaymentCenter() };
			List<Map<String, Object>> countryPaymentMap = jdbcTemplate.queryForList(CustomerMasterQueryUtil.SELECT_COUNTRYFORPAYMENT_TERMS_NAME,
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
			List<Map<String, Object>> mloTteus = jdbcTemplate.queryForList(CustomerMasterQueryUtil.SELECT_MLO_TTEUS, paramsMLOTteus, typesMLOTteus);
			if (mloTteus.size() > 0) {
				for (Map<String, Object> cMap : mloTteus) {
					customMasterBean.setCustomerTeus((String) cMap.get("Total"));
					customMasterBean.setCustomerTeusRank(cMap.get("Ranking").toString());
				}
			} else {
				customMasterBean.setCustomerTeus("");
				customMasterBean.setCustomerTeusRank("");
			}
			
			List<Map<String, Object>> mloIncome = jdbcTemplate.queryForList(CustomerMasterQueryUtil.SELECT_MLO_INCOME, paramsMLOTteus, typesMLOTteus);
			if (mloTteus.size() > 0) {
				for (Map<String, Object> cMap : mloIncome) {
					customMasterBean.setCustomerAmount((String) cMap.get("Total"));
					customMasterBean.setCustomerRank(cMap.get("Ranking").toString());
				}
			} else {
				customMasterBean.setCustomerAmount("");
				customMasterBean.setCustomerRank("");
			}
			
			List<Map<String, Object>> mloOutStanding = jdbcTemplate.queryForList(CustomerMasterQueryUtil.SELECT_MLO_OUSTANDING_AMOUNT,
					paramsMLOTteus, typesMLOTteus);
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
	public boolean saveCustomerCommDetail(CustomerMasterCommDetail customerMasterCommDetail,String userId) throws Exception {
		boolean issucces = false;
		int value = 0;
		Date nextFollowUpDate = null;

		String getmloCommId = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.GET_MLOCOMMID, new Object[] { "MC" }, String.class);
		getmloCommId = "MC" + getmloCommId;
		Date meetCallDate = convertStringToDate(customerMasterCommDetail.getMeetCallDate());
		if (customerMasterCommDetail.getNextFollowUpDate() != null && customerMasterCommDetail.getNextFollowUpDate().length() > 0)
			nextFollowUpDate = convertStringToDate(customerMasterCommDetail.getNextFollowUpDate());
		try {

			Object[] params = new Object[] { getmloCommId, customerMasterCommDetail.getCustomId(), customerMasterCommDetail.getCustomCommunicate(),
					customerMasterCommDetail.getCustomBound(), customerMasterCommDetail.getSubject(), customerMasterCommDetail.getMessage(),
					meetCallDate, customerMasterCommDetail.getReferral(), nextFollowUpDate, customerMasterCommDetail.getAssignedTo(),userId,customerMasterCommDetail.getPersonmet()};

			value = jdbcTemplate.update(CustomerMasterQueryUtil.INSERT_CUSTOMER_COMM_DETAIL, params);
			System.out.println(value);
			issucces = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Customer Communication Detail", e);
			throw new CustomException(CommonMsgUtil.ERROR_UPDATE);
		}

		return issucces;
	}

	@Override
	@Transactional
	public boolean updateCustomerCommDetail(CustomerMasterCommDetail customerMasterCommDetail,String userId) throws Exception {

		boolean issucess = false;
		int value = 0;
		Date meetCallDate = convertStringToDate(customerMasterCommDetail.getMeetCallDate());
		Date nextFollowUpDate = null;
		if (customerMasterCommDetail.getNextFollowUpDate() != null && customerMasterCommDetail.getNextFollowUpDate().length() > 0)
			nextFollowUpDate = convertStringToDate(customerMasterCommDetail.getNextFollowUpDate());
		try {
			Object[] params = new Object[] { customerMasterCommDetail.getCustomCommunicate(), customerMasterCommDetail.getCustomBound(),
					customerMasterCommDetail.getSubject(), customerMasterCommDetail.getMessage(), meetCallDate,
					customerMasterCommDetail.getReferral(), nextFollowUpDate, customerMasterCommDetail.getAssignedTo(),userId,customerMasterCommDetail.getPersonmet(), 
					customerMasterCommDetail.getCustomCommId(),customerMasterCommDetail.getCustomId() };
			value = jdbcTemplate.update(CustomerMasterQueryUtil.UPDATE_CUSTOMER_COMM_DETAIL, params);
			System.out.println(value);
			issucess = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Update Customer Communication Detail", e);
			throw new CustomException(CommonMsgUtil.ERROR_UPDATE);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException(CommonMsgUtil.ERROR_UPDATE);
		}

		return issucess;
	}

	@Override
	public boolean deleteCustomerComm(String customCommId, String customId) throws Exception {
		boolean issucces = false;
		int value = 0;
		try {
			value = jdbcTemplate.update(CustomerMasterQueryUtil.DELETE_CUSTOMER_COMM_DETAIL, customCommId, customId);
			issucces = true;
			//LOGGER.info("Lead Delete", value);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CommonMsgUtil.ERROR_DELETE);
		}
		return issucces;
	}

	@Override
	public CustomMasterBean getCustomCommDetail(String mloCode) {
		CustomMasterBean customMaster = new CustomMasterBean();
		int[] types = new int[] { Types.VARCHAR, Types.VARCHAR };
		Object[] params = new Object[] { mloCode, mloCode };
		List<CustomerMasterCommDetail> customerMasterCommDetails = jdbcTemplate.query(CustomerMasterQueryUtil.SELECT_CUSTOMER_COMM_DETAIL, params,
				types, new BeanPropertyRowMapper<>(CustomerMasterCommDetail.class));
		customMaster.setCustomerMasterCommDetails(customerMasterCommDetails);
		// customMaster.setLeadMasterCommDetails(leadMasterCommDetails);
		return customMaster;
	}

	public Timestamp convertStringToDate(String strDate) throws ParseException {
		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy hh:mm");
		Date date = formatter.parse(strDate);
		java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());
		return timeStampDate;
	}

	public String convertDatetoString(Date sqlDate) throws Exception {

		DateFormat df = new SimpleDateFormat("dd MMMM yyyy");
		String text = df.format(sqlDate);
		return text;
	}

	@Override
	public List<SelectivityBean> getReferralList() throws Exception {
		List<SelectivityBean> referralList = jdbcTemplate.query(CustomerMasterQueryUtil.GET_REFERRAL_LIST,
				new BeanPropertyRowMapper<>(SelectivityBean.class));
		return referralList;
	}

	@Override
	public String getMloCode(String mloShortName) throws Exception {
		String mloCode = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.GET_MLO_CODE, new Object[] { mloShortName }, String.class);
		return mloCode;
	}

	@Override
	public boolean checkCustomerNameExist(CustomMasterBean customerMasterBean) throws CustomException {

		boolean isDuplicate = false;

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (!customerMasterBean.isEdit()) {
				int i = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.CHECK_CUSTOMER_NAME,
						new Object[] { customerMasterBean.getCustomerName() }, Integer.class);
				if (i > 0) {
					isDuplicate = true;
				} else {
					isDuplicate = false;
				}
			} else {

				int i = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.CHECK_CUSTOMER_NAME_FORUPDATE,
						new Object[] { customerMasterBean.getCustomerName(), customerMasterBean.getCustomerCode() }, Integer.class);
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
	public List<Map<String, Object>> generateExcelExport() {
		List<Map<String, Object>> rows = new ArrayList<>();
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		rows = jdbcTemplate.queryForList(CustomerMasterQueryUtil.Excel);
		return rows;
	}
	
	@Override
	public boolean checkRights() throws Exception{
		boolean rights = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int i = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.CHECK_RIGHTS,
				new Object[] { userDetails.getUserId(),userDetails.getCompanyCode() }, Integer.class);
		if(i > 0)
			rights = true;
		return rights;
	}
	
	private void sendMail(CustomMasterBean customerMasterBean, String userId,String getCustomerCodeAutoIncrement) {
		String mailid = "";
		String bodytext = "";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String query="";
            String date="";
            query="select to_char(created_date,'dd/mm/yyyy') from mlo_master where mlo_code='"+getCustomerCodeAutoIncrement+"'";
			
 			date = jdbcTemplate.queryForObject(query, String.class);
			
            mailid = "appsupport@marsaocean.com"; 
        	String[] to = { "support@paragondynamics.in","appsupport@marsaocean.com","appsupport@marsaocean.com" };
 			String[] BCC = { "support@paragondynamics.in" };
 			String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
//			email.setCcEmailAddress(toCCMailIds);
			email.setBccEmailAddress(BCC);
			email.setSubject("CUSTOMER - CREATE");

			StringBuffer sb = new StringBuffer();
			String path1 = "";

			sb.append("<html><body>");
			sb.append("<div>Dear Team,</div><br><br>");

			sb.append(
					"<div style=\"width:100%\">Customer has been created" + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CUSTOMER CODE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CUSTOMER SHORT NAME</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CUSTOMER NAME</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CREATED BY</th>"
                    + "</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";

			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + getCustomerCodeAutoIncrement + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerMasterBean.getCustomerShortName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerMasterBean.getCustomerName() + "</td>";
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
	
	private void UpdateMail(CustomMasterBean customerMasterBean,String custName, String userId,String customerCode,String remarks) {
		String mailid = "";
		String bodytext = "";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String query="";
            String date="";
            query="select to_char(modified_date,'dd/mm/yyyy') from mlo_master where mlo_code='"+customerCode+"'";
			
//            JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			date = jdbcTemplate.queryForObject(query, String.class);
			mailid = "appsupport@marsaocean.com";
			

			String[] to = { "support@paragondynamics.in" };
 			String[] BCC = { "marsafeeders@gmail.com"};
			String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
			email.setBccEmailAddress(BCC);
//			email.setCcEmailAddress(toCCMailIds);
			email.setSubject("CUSTOMER - UPDATE");

			StringBuffer sb = new StringBuffer();
			String path1 = "";

			sb.append("<html><body>");
			sb.append("<div>Dear Team,</div><br><br>");

			sb.append(
					"<div style=\"width:100%\">Customer has been Updated" + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			if (remarks != null && !remarks.isEmpty()) {
				sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CUSTOMER CODE</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CUSTOMER NAME</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION</th>"
							+ "<th style=\"padding: 10px; background-color: #42A5F5;\">REMARKS</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">DATE</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">UPDATED BY</th>"
	                    + "</thead>");				
			} else {
				sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CUSTOMER CODE</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CUSTOMER NAME</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">DATE</th>"
						+ "<th style=\"padding: 10px; background-color: #42A5F5;\">UPDATED BY</th>"
	                    + "</thead>");				
			}

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";

			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerCode + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + custName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> UPDATE </td>";
			if (remarks != null && !remarks.isEmpty()) {
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + remarks + "</td>";			
			}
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
	public CustomerMasterResultBean getCustCatHistory(String custCode) {
		CustomerMasterResultBean bean = new CustomerMasterResultBean();
		List<CustomerMasterBean> lInvoiceBean = new ArrayList();
		int count = 0;
		try {
			count=jdbcTemplate.queryForObject(CustomerMasterQueryUtil.GET_COUNT_Category_DTL,new Object[]{ custCode },Integer.class);
			if (count > 0) {
				lInvoiceBean = jdbcTemplate.query(CustomerMasterQueryUtil.GET_Category_DTL, new Object[] { custCode },
					new BeanPropertyRowMapper<>(CustomerMasterBean.class));
				bean.setCustomerList(lInvoiceBean);
				bean.setSuccess(true);
			} else {
				bean.setSuccess(false);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}

	@Override
	public CustomerMasterResultBean getCustRank(String custCode) {
		CustomerMasterResultBean bean = new CustomerMasterResultBean();
		CustomMasterBean customMasterBean = new CustomMasterBean();
		try {
			List<Map<String, Object>> mloTteus = jdbcTemplate.queryForList(CustomerMasterQueryUtil.SELECT_MLO_TTEUS_RANK, new Object[] { custCode });
			if (mloTteus.size() > 0) {
				for (Map<String, Object> cMap : mloTteus) {
					customMasterBean.setCustomerTeus(CommonExcelUtils.returnEmptyNull(cMap.get("mlototalteus")+""));
					customMasterBean.setCustomerTeusRank(CommonExcelUtils.returnEmptyNull(cMap.get("mloteusrank")+""));
					customMasterBean.setCustomerAmount(CommonExcelUtils.returnEmptyNull(cMap.get("mloBC_AMOUNT")+""));
					customMasterBean.setCustomerRank(CommonExcelUtils.returnEmptyNull(cMap.get("mloincomerank")+""));
				}
			} else {
				customMasterBean.setCustomerTeus("");
				customMasterBean.setCustomerTeusRank("");
			}
			bean.setCustomBeann(customMasterBean);
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}
	/*@Override
	public CustomMasterBean getCategory(String mloCode) {
		// TODO Auto-generated method stub
		CustomMasterBean customMaster = new CustomMasterBean();
		int[] types = new int[] { Types.VARCHAR };
		Object[] params = new Object[] { mloCode };
		List<CustomerMasterCategoryDtlBean> customerMaster = jdbcTemplate.query(CustomerMasterQueryUtil.SELECT_CUSTOMER_CATEGORY_DETAIL, params,
				types, new BeanPropertyRowMapper<>(CustomerMasterCategoryDtlBean.class));
		customMaster.setlCustomerCategory(customerMaster);
		// customMaster.setLeadMasterCommDetails(leadMasterCommDetails);
		return customMaster;
	}

	@Override
	public CustomerMasterResultBean saveCustomerCategory(CustomerMasterCategoryDtlBean customerMasterCategory) throws Exception {
		
		CustomerMasterResultBean Bean = new CustomerMasterResultBean();
		int count = 0;
		int value = 0;
		//boolean issucces = false;
		String mloCode = customerMasterCategory.getCustomId();
		
		
	    try {
			for(CustomerMasterCategoryDtlBean catCheck : customerMasterCategory.getlCustomerCategory()) {
				
				count = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.Check,new Object[] { catCheck.getFromDate(),catCheck.getToDate()} , Integer.class);
				}
			
			if (count == 0) {
		
				if (customerMasterCategory.getCustomer_category() != null) {
					int[] typesCustDtl = new int[] {Types.VARCHAR,Types.VARCHAR, Types.VARCHAR, Types.VARCHAR};
					for (CustomerMasterCategoryDtlBean customerDtlBean : customerMasterCategory.getlCustomerCategory()) {
						
						Object[] custDtlParams = new Object[] {  mloCode,customerDtlBean.getFromDate(),
								customerDtlBean.getToDate(), customerDtlBean.getCustomer_category()};
							 
							jdbcTemplate.update(CustomerMasterQueryUtil.INSERT_CUSTOMER_CATEGORY_DETAIL, custDtlParams, typesCustDtl);	
					}
					Bean.setSuccess(true);
				} else {
					Bean.setSuccess(false);
				}
			}else {
				Bean.setMessage("Category already exisits in the Date Range");
			}
			
	}catch (Exception e) {
		e.printStackTrace();
	}
		
		return Bean;
	}

	
	@Override
	public boolean updateCategory(CustomerMasterCategoryDtlBean customerMasterCategory) throws Exception {
		// TODO Auto-generated method stub
		boolean issucces = false;
		String mloCode = customerMasterCategory.getCustomId();
		jdbcTemplate.update(CustomerMasterQueryUtil.DELETE_CUSTOMER_Categroy_DETAIL, mloCode);
		
		if (customerMasterCategory.getCustomer_category() != null) {
			
			int[] typesCustDtl = new int[] {Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			for (CustomerMasterCategoryDtlBean customerDtlBean : customerMasterCategory.getCustomerCategoryList()) {
				
				Object[] custDtlParams = new Object[] {  mloCode,customerDtlBean.getFromDate(),
						customerDtlBean.getToDate(), customerDtlBean.getCustomer_category()};
			
					jdbcTemplate.update(CustomerMasterQueryUtil.UPDATE_CUSTOMER_CATEGORY_DETAIL, custDtlParams, typesCustDtl);
			}
			issucces = true;
		    } else {

	         issucces = false;
            }
	return issucces;
	}*/

	/*@Override
	public boolean deleteCategory(String mloCode) throws Exception {
		// TODO Auto-generated method stub
		boolean issucces = false;
		int value = 0;
		try {
			value = jdbcTemplate.update(CustomerMasterQueryUtil., mloCode);
			issucces = true;
			
		} catch (DataAccessException e) {
			
			throw new CustomException(CommonMsgUtil.ERROR_DELETE);
		}
		return issucces;
	}*/
	
	@Override
	public void insertFiles(String code, String filename, String path) {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(CustomerMasterQueryUtil.INSERT_FILES, new Object[] { code, filename, path });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}
	
	@Override
	public boolean delete(CustomMasterBean objcustomer) {
		// TODO Auto-generated method stub
		boolean isdeleted = false;

		try {
			deleteSavedFiles(objcustomer.getCustomerCode(),objcustomer.getFilename());
			jdbcTemplate.update(CustomerMasterQueryUtil.delete_Files, objcustomer.getCustomerCode(),objcustomer.getFilename());
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}
	
	//Delete an particular file in the folder
	public void deleteSavedFiles(String customerCode,String filename) {
		try {
			
			String filepath = customerPath+"Customer/" +customerCode;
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
			String cust="Customer";
			String filepath = customerPath+"Customer/" +customerCode;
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
	public CustomMasterBean viewCustomerCP(String customerCode) {
		// TODO Auto-generated method stub
		CustomMasterBean customMasterBean = new CustomMasterBean();
		try {

			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { customerCode };
			customMasterBean = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.SELECT_CP, params, types,
					new BeanPropertyRowMapper<>(CustomMasterBean.class));
		}catch (Exception e) {
			e.printStackTrace();
		}
		return customMasterBean;	
	}

	@Override
	public void insertFilesCCA(String code, String originalFilename, String filepath, String passkey) {
		
		UserDetail userDetails1 = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			String pswd = CommonUtil.encrypt(passkey);
			
			jdbcTemplate.update(CustomerMasterQueryUtil.INSERT_FILES_CCA, new Object[] { code, originalFilename, filepath,pswd,passkey,userDetails1.getUserId() });
			
		} catch (Exception se) {
			se.printStackTrace();
		}

	}
	
	@Override
	public List<QuotationBean> getCrrListForCustomerProfile(String customerCode, String userId) {
	    List<QuotationBean> lQuotationBean = new ArrayList<>();
	    try {
	        // Base Query structured directly from your CRR repository layout
	        String query = "SELECT q.ACTIVE active, qpp.sector, get_company_master_location(sec_company_code) sectorcompany, "
	                + "CASE WHEN qpp.CREATED_QUOT_NO IS NULL OR qpp.CREATED_QUOT_NO ='' THEN '' ELSE "
	                + "  (SELECT CASE WHEN quotation_port_pair.active='Y' THEN 'Valid' ELSE 'Invalid' END "
	                + "   FROM quotation, quotation_port_pair "
	                + "   WHERE quotation.quotation_no=quotation_port_pair.quotation_no "
	                + "   AND quotation_port_pair.quotation_no=qpp.CREATED_QUOT_NO "
	                + "   AND quotation_port_pair.pol=qpp.pol AND quotation_port_pair.pod=qpp.pod "
	                + "   AND quotation_port_pair.sector=qpp.sector "
	                + "   AND quotation_port_pair.terms_of_shipment=qpp.terms_of_shipment LIMIT 1) END validQuot, "
	                + "qpp.auto_approve autoapprove, "
	                + "CASE WHEN ? IN ('M011','M012','E151','E268','E458','E459','E461','E640','E1447','E224','E111','M001','E527','E276','E557','E464','E760','E792','E807','E812','E825','E883','E894','E895','E907','E931','E1026','E990','E1081','E1083','E1086','E1093','E1098','E1099','E1431','E1138','E1139','E1156','E1196','E1197','E1227','E1230','E1276','E1299','E1313','E1339','E1434','E1342','E1358','E1373','E1382','E1384','E1405','E1459','M019') THEN true ELSE false END tradeteam, "
	                + "q.created_by createdby, q.quotation_no quotationNo, q.quotation_type as quotationType, QPP.terms_of_shipment as termsOfShipment, "
	                + "COALESCE(null_or_empty(Q.container_type,'-'),'-') as containerType, q.quotation_dt, TO_CHAR(q.quotation_dt,'dd/mm/yyyy') quotatondt, qpp.pol, qpp.pod, "
	                + "b.mlo_name mloName, b.mlo_category as mloCategory, get_payer_shortname(null_or_empty(qpp.shipper_id, q.shipper_id)) payerName, "
	                + "q.created_dt createDate, SUBSTR(QPP.remarks,0,(CASE WHEN STRPOS(SUBSTR(COALESCE(QPP.remarks,''), 1),'<>')=0 THEN LENGTH(QPP.remarks) ELSE STRPOS(SUBSTR(COALESCE(QPP.remarks,''), 1),'<>')-1 END)+1) remarks, "
	                + "TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom, TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill, "
	                + "CASE WHEN qpp.CREATED_QUOT_NO IS NULL OR qpp.CREATED_QUOT_NO='' THEN 'WAITING' ELSE qpp.STATUS END reqStatus, "
	                + "Q.EMAIL_ID custEmailId, qpp.CREATED_QUOT_NO custQuotation, get_empname(accept_or_reject) acceptreject, "
	                + "CASE WHEN qfcount>0 THEN 'Y' ELSE 'N' END attachedfile, null_or_empty(Q.tendor_share,'0') as tendershare "
	                + "FROM CUST_RATE_REQ q "
	                + "INNER JOIN mlo_master b ON q.mlo_id = b.mlo_code "
	                + "INNER JOIN CUST_RATE_REQ_PORT_PAIR QPP ON q.QUOTATION_NO=QPP.QUOTATION_NO "
	                + "LEFT JOIN sector_master ON sector_master.sector_code=QPP.SECTOR "
	                + "LEFT JOIN quotation qs ON qs.old_quotation_no=q.quotation_no "
	                + "LEFT JOIN (SELECT COUNT(*) qfcount, quotation_no FROM quotation_files GROUP BY quotation_no) qf ON qf.quotation_no=q.quotation_no "
	                + "WHERE null_or_empty(qs.old_quotation_no)=true ";

	        // CRITICAL FIX: Direct Exact Match Binding on the primary code element to prevent multi-customer leakage
	        query += " AND b.mlo_code = ? ";

	        query += " ORDER BY qpp.VALID_TILL DESC NULLS FIRST ";

	        System.out.println("Customer Profile CRR Query: " + query);
	        
	        // Execute template map safely passing the userId and explicit target customerCode
	        lQuotationBean = jdbcTemplate.query(query, new Object[]{userId, customerCode}, new BeanPropertyRowMapper<>(QuotationBean.class));

	    } catch (Exception e) {
	        e.printStackTrace();
	       
	    }
	    return lQuotationBean;
	}
	
	@Override
	public List<BookingRequestHeader> getBookingRequestListForCustomerProfile(String userId, String customerCode) {
	    List<BookingRequestHeader> lBookingRequest = new ArrayList<>();
	    
	    try {
	        String query = CustomerMasterQueryUtil.GETBOOKINGREQUESTLIST_FOR_PROFILE();
	        
	        lBookingRequest = jdbcTemplate.query(
	            query,
	            new Object[]{  customerCode},
	            new BeanPropertyRowMapper<>(BookingRequestHeader.class)
	        );
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    
	    return lBookingRequest;
	}
	
	@Override
	public List<InvoiceBean> getInvoiceListForCustomerProfile(String customerCode, String userId, boolean isAgent, String polStr) throws Exception {
	    List<InvoiceBean> lInvoiceBean = new ArrayList<>();
	    String query;
	    Object[] queryParams;
	    
	    String customerShortNameSubQuery = "(SELECT mlo_short_name FROM mlo_master WHERE mlo_code = ?)";

	    if (isAgent) {
	        query = "SELECT *, COALESCE(total, 0) AS usdamount, COALESCE(amt_aed, 0) AS aedamount, COALESCE(amttotal, 0) AS total "
	              + "FROM vw_invoice_view1agent(?) "
	              + "WHERE customer = " + customerShortNameSubQuery; 
	        queryParams = new Object[] { polStr, customerCode };
	    } else {
	        query = "SELECT *, COALESCE(total, 0) AS usdamount, COALESCE(amt_aed, 0) AS aedamount, COALESCE(amttotal, 0) AS total "
	              + "FROM vw_invoice_view1() "
	              + "WHERE customer = " + customerShortNameSubQuery; 
	        queryParams = new Object[] { customerCode };
	    }
	    
	    query += " ORDER BY created_dt DESC LIMIT 5000";
	    
	    try {
	        System.out.println("Resolved Profile Invoices Query: " + query);
	        lInvoiceBean = jdbcTemplate.query(query, queryParams, new BeanPropertyRowMapper<>(InvoiceBean.class));
	    } catch (DataAccessException e) {
	        e.printStackTrace();
	        throw new CustomException("Database error processing customer invoice records.");
	    }
	    
	    return lInvoiceBean;
	}
	
	
	@Override
	public List<QuotationBean> getQuoteListByCustomerProfile(String customerCode, String userId) {
	    List<QuotationBean> lQuotationBean = new ArrayList<>();
	    try {
	    	
	    	String query = "SELECT * FROM (SELECT DISTINCT "
	                + "  a.quotation_type AS quotationType, "
	                + "  e.emp_id AS loginempid, "
	                + "  qpp.hold_release AS holdrelease, "
	                + "  qpp.pod, "
	                + "  null_or_empty(verify_flag,'N') AS verifyflag, "
	                + "  get_payer_shortname(null_or_empty(qpp.shipper_id, a.shipper_id)) AS payerName, "
	                + "  get_company_master_location(sec_company_code) AS sectorcompany, "
	                + "  qpp.terms_of_shipment AS termsofshipment, "
	                + "  QPP.qpp_id, "
	                + "  QPP.ACTIVE AS activeportpair, "
	                + "  e.company_code AS loginuserlocation, "
	                + "  CASE WHEN a.approved_by IS NULL OR COALESCE(a.approved_by,'')='' THEN 'N' ELSE 'Y' END AS approveby, "
	                + "  a.quotation_no AS quotationNo, "
	                + "  TO_CHAR(a.quotation_dt,'dd/mm/yyyy') AS quotatondt, "
	                + "  QPP.pol, "
	                + "  QPP.pod, "
	                + "  b.mlo_short_name || '-' || b.mlo_name AS mloName, "
	                + "  b.mlo_category AS mloCategory, "
	                + "  a.created_dt AS createDate, "
	                + "  COALESCE(SUBSTR(COALESCE(QPP.remarks, A.REMARKS), 0, (CASE WHEN STRPOS(SUBSTR(COALESCE(QPP.remarks, A.REMARKS), 1), '<>') = 0 THEN LENGTH(COALESCE(QPP.remarks, A.REMARKS)) ELSE STRPOS(SUBSTR(COALESCE(QPP.remarks, A.REMARKS), 1), '<>') - 1 END) + 1), '') AS remarks, "
	                + "  TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') AS validFrom, "
	                + "  TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') AS validTill, "
	                + "  QPP.SECTOR AS sector, "
	                + "  CASE WHEN qfcount > 0 THEN 'Y' ELSE 'N' END AS attachedfile, "
	                + "  CASE WHEN ph.quotation_no IS NULL OR COALESCE(ph.quotation_no,'')='' THEN 'N' ELSE 'Y' END AS invoiceFlag, "
	                + "  COALESCE(null_or_empty(a.container_type,'-'),'-') AS containerType, "
	                + "  null_or_empty(a.tendor_share,'0') AS tendershare, "
	                + "  a.vessel, "
	                + "  a.voyage "
	                + " FROM quotation a "
	                + " INNER JOIN cust_rate_req crr ON crr.quotation_no = a.old_quotation_no "
	                + " INNER JOIN mlo_master b ON a.mlo_id = b.mlo_code "
	                + " INNER JOIN QUOTATION_PORT_PAIR QPP ON a.QUOTATION_NO = QPP.QUOTATION_NO "
	                + " LEFT JOIN sector_master ON sector_master.sector_code = QPP.SECTOR "
	                + " LEFT JOIN employee_master e ON e.emp_id = ? " // Binds to target index 1 (userId)
	                + " LEFT JOIN (SELECT DISTINCT quotation_no FROM proforma_invoice_hdr) ph ON ph.quotation_no = a.quotation_no "
	                + " LEFT JOIN (SELECT COUNT(*) AS qfcount, quotation_no FROM quotation_files GROUP BY quotation_no) qf ON qf.quotation_no = a.quotation_no "
	                + " WHERE QPP.active = 'Y' ";

	        query += " AND b.mlo_code = ? "; 

	        // Close inner inline schema compilation wrapper and apply consistent descending date order formatting
	        query += " ) final_quote ORDER BY final_quote.createDate DESC ";

	        System.out.println("Customer Profile Isolated Quotation List Query: " + query);
	        
	        // Execute template map safely passing the userId and explicit target customerCode
	        lQuotationBean = jdbcTemplate.query(query, new Object[]{userId, customerCode}, new BeanPropertyRowMapper<>(QuotationBean.class));

	    } catch (Exception e) {
	        e.printStackTrace();
	       
	    }
	    return lQuotationBean;
	}
	
}
