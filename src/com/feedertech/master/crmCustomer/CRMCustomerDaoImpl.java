
package com.feedertech.master.crmCustomer;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;


@Repository

public class CRMCustomerDaoImpl implements CRMCustomerDAO {
	private final static Logger LOGGER = Logger.getLogger(CRMCustomerDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public CRMCustomer insert(CRMCustomer customer) throws Exception {
		Boolean isSuccess = false;
		Integer checkCust = 0;
		Integer checkGSTExist = 0;
		Integer checkVATExist = 0;
		try {

			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			

			if(customer.isNongst()==false && (customer.getNonGstRemarks() == null || customer.getNonGstRemarks().isEmpty())) {
				
			}
	        else if(customer.isNongst()==true && (customer.getNonGstRemarks() == null || customer.getNonGstRemarks().isEmpty())) {
				
				isSuccess = false;
				customer.setIsSuccess(isSuccess);
				customer.setMessage("Please Enter NON GST Remarks!..");	
				return customer;
		    }
			else if (customer.isNongst()==true && (customer.getNonGstRemarks() != null || !customer.getNonGstRemarks().isEmpty())) {
				
			
		    }
			
			
		
				
			
			int count=jdbcTemplate.queryForObject(CRMCustomerQueryUtil.GET_SHRT_NAME_DUPLICATE, new Object [] {customer.getCustshortname()},
					Integer.class);
			if(count==0) {
			
			
			
			String custCode="";
			
			custCode = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.GENERATE_CUSTOMER_CODE, new Object[] { "CU","CU" },
					String.class);
			custCode = "CU" + custCode;
			
			
			System.out.println("accountname=" + customer.getCustname());
			
			  String date="";
			String accountheadtype = "C" + (CommonExcelUtils.getOnlyStrings(customer.getCustname()));
			
			System.out.println("accountheadtype=" + accountheadtype);
			
			String acct_head_code = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.CHECK_CUSTOMER_ACCT_HEAD,
					new Object[] { accountheadtype }, String.class);
			acct_head_code = accountheadtype + acct_head_code;
			//System.out.println("acct_head_code=" + acct_head_code);
			
			String country=customer.getCountryname().toUpperCase();

			
			checkCust = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.Check_Customer,Integer.class,custCode);
			
			if (country.equalsIgnoreCase("IN")) {

				if (customer.getTaxNo() != null && !customer.getTaxNo().isEmpty()) {
					
					   if(isValidGSTNo(customer.getTaxNo())) {
					checkGSTExist = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.Check_GST_Exist_IN, Integer.class,
							customer.getTaxNo(), customer.getPinCode());
 					if (checkGSTExist > 0) {
 						isSuccess = false;
						customer.setIsSuccess(isSuccess);
						customer.setMessage("Customer with Pin Code has same GST exists..!!!");
						return customer;
 					}
          } else {
         		isSuccess = false;
				customer.setIsSuccess(isSuccess);
				customer.setMessage("The Given GST No is Not  Valid Format..!!!");
				return customer;
                }

				} else {

					isSuccess = false;
					customer.setIsSuccess(isSuccess);
					customer.setMessage("Customer  Transaction Tax/GSTNo Should not  Empty..!!!");
					return customer;
				}
			} else {

				checkGSTExist = 0;

				if (customer.getVatno() != null && !customer.getVatno().isEmpty()) {
					
					
					if(!customer.getVatno().equalsIgnoreCase("NA") && !customer.getVatno().equalsIgnoreCase("N.A.")  && !customer.getVatno().equalsIgnoreCase("NA.") && !customer.getVatno().equalsIgnoreCase(".NA")) {
						
					checkVATExist = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.Check_VAT, Integer.class,
							customer.getVatno());

					if (checkVATExist > 0) {

						isSuccess = false;
						customer.setIsSuccess(isSuccess);
						customer.setMessage("Customer with same VAT No exists..!!!");
						return customer;

					}
					}

				} else {

					isSuccess = false;
					customer.setIsSuccess(isSuccess);
					customer.setMessage("VAT/TAN Number Should not  Empty...!!!");
					return customer;
				}
			}

			if(checkGSTExist == 0 ) {
				
			if(checkCust == 0) {
				
			  if(customer.getFromDate().isEmpty()) {
				   date=null;
			  }else {
				   date=customer.getFromDate();

			  }
			  
			  //for active customers
			  if (customer.getActiveCust().equals("N")) {
				  customer.setActive(false);
			  }else {
				  customer.setActive(true);
			  }
			  
			  if(customer.getCompanyRegDate()!=null && !customer.getCompanyRegDate().equalsIgnoreCase("")) {
				  
			   }else {
				  
				  customer.setCompanyRegDate(null);
			  }
			  
			  if(customer.getValidTill()!=null && !customer.getValidTill().equalsIgnoreCase("")) {
				  
			   }else {
				  
				  customer.setValidTill(null);
			  }
			  
			  
				//System.out.println(	customer.getFromDate());
			 custCode = jdbcTemplate.queryForObject(
					CRMCustomerQueryUtil.INSERT, String.class,custCode,
					customer.getCustname(),customer.getCustshortname(),
					customer.getAddress(),customer.getOfficeno(),
					customer.getState(),customer.getTelexno(),
					customer.getCountryname().toUpperCase(),customer.getCrlimit(),
					customer.getFaxno(),customer.getExchangerate(),customer.getEmail(),customer.getCurrency(),
					customer.getBookingemail(),customer.getBookingperson(),
					customer.getSalesemail(),customer.getSalesperson(),customer.getOperationemail(),
					customer.getOperationperson(),customer.getFinanceemail(),customer.getFinanceperson(),customer.getFaxnum(),
					customer.getInvoiceEmail(),customer.getTelnum(),customer.getCustcategory(),
					customer.getFinanceattn(),customer.isSubslot(),customer.isShipper(),
					customer.isConsignee(),customer.isNotifyParty(),
					customer.isAgreementParty(),customer.isJvPartner(),customer.getCustType(),
					customer.isCreditcust(),customer.getPaymentcenter(),customer.getCompanytype(),
					customer.isActive(),customer.isSlotoperator(),customer.isRelatedparty(),customer.isBooking(),
					customer.isPricing(),customer.isOperations(),customer.isFinance(),
					customer.getVatno(),customer.isBl(),customer.getCity().toUpperCase(),customer.getAttachedfile(),
					customer.getIsvessel(),customer.getPayer(),acct_head_code,
					customer.getTradename(),customer.getCodeNo(),customer.getTaxNo(),customer.getLicenseNo(),
					customer.getDirectorName(),customer.getDirectorNo(),customer.getDirectorId(),
					customer.getAuthorName(),customer.getAuthorNo(),customer.getAuthorId(),customer.getAddress1(),
					customer.getCompcons(),date,customer.getRegNo(),
					customer.getNatureofBusiness(),customer.getPropName(),customer.getPropNo(),customer.getPropid(),
					customer.getAcctInName(),customer.getAcctInNameNo(),customer.getAcctInNameId(),
					customer.getBankName(),customer.getBranchName(),customer.getBankAdd(),customer.getCustAcNo(),customer.getIbanNo(),
					customer.isGencargo(),customer.isRefercargo(),customer.getCategory(),
					customer.isBoth(),customer.getDateofbirth(),customer.getCrdays(),customer.getCategory1(),customer.getCompcons1(),
					
					customer.getNatureofBusiness1(),customer.getIecode(),customer.getHaucode(),customer.getTan(),
					customer.getTerritoryCode(),customer.getKeyName(),customer.getWebsite(),customer.getTrade(),
					userDetails.getUserId(),customer.getExcemption(),customer.getIsblock(),customer.isNongst(),
					customer.getNonGstRemarks(),customer.getPanNo(),customer.getNotifyEmail(),customer.getPinCode(),customer.getCompanyRegDate(),customer.getApprovedDays(),customer.getApprovedValue(),customer.getCreditAprovedBy(),customer.getValidTill(),customer.getLevel1(),customer.getLevel2(),customer.getSezCustomer()
					,customer.getSezWp(),customer.getIstendExRcheck(),customer.getTenderExrate(),customer.getInactive_reason(),customer.getCustomerCatType(),customer.getVendor());
			 
			 int k=0;
				for (CRMCustomer dtl : customer.getCustomerDtl()) {
					  k=1;
					 int i = jdbcTemplate.update(CRMCustomerQueryUtil.INSERT_DTL,
							 custCode,dtl.getName(),dtl.getDesignation(),
							dtl.getDepartment(),dtl.getMobileNo(),dtl.getTelNo(),dtl.getEmailId(),dtl.getDob(),userDetails.getUserId()
							);
							k++;
	}
				for (CRMCustomer dtl : customer.getCustomerDtl1()) {
					  k=1;
					 int i = jdbcTemplate.update(CRMCustomerQueryUtil.INSERT_DTL_REP,
							 custCode,dtl.getName()
							,dtl.getMobileNo(),dtl.getTelNo(),dtl.getEmailId(),userDetails.getUserId()
							);
							k++;
	}

			if(custCode != null) {
            	isSuccess = true;
				customer.setIsSuccess(isSuccess);
				customer.setCustCode(custCode);
				
				UserLog userLog = userlogDao.userLogForInsert(customer, custCode, userDetails.getUserId());
				//.auditLogForInsert(customer, userLog, null);	
				if(customer.getApprovedDays() !=null && customer.getApprovedValue() !=null) {
				
					if(customer.getLevel1() !=null && !customer.getLevel1().equalsIgnoreCase("")) {
						
						creditApproveLevel1(customer);
					}else {
						
						customer.setMessage("Credit Approved Level 1 should not be empty!!!");
					}
				
			}

            }
		}else {
			isSuccess = false;
			customer.setIsSuccess(isSuccess);
			customer.setMessage(custCode+" :Customer Code is already Exists..!!!");
		}
			
			}else {
				isSuccess = false;
				customer.setIsSuccess(isSuccess);
				customer.setMessage("Customer with same GST exists..!!!");
			}
			
			}else {
				customer.setMessage(customer.getCustshortname()+" :Customer Short Name already Exists..!!!");
			}
			
			
			
		}catch (Exception e) {
			e.printStackTrace();
			isSuccess = false;
			customer.setIsSuccess(isSuccess);
			String custCode = null;
			customer.setCustCode(custCode);
			customer.setMessage("Error in Save :" + e.getMessage());
			e.printStackTrace();
		}
		return customer;
		}
	
	
	public static boolean isValidGSTNo(String str)
    {
        // Regex to check valid
        // GST (Goods and Services Tax) number
        String regex = "^[0-9]{2}[A-Z]{5}[0-9]{4}"
                       + "[A-Z]{1}[1-9A-Z]{1}"
                       + "Z[0-9A-Z]{1}$";
 
        // Compile the ReGex
        Pattern p = Pattern.compile(regex);
 
        // If the string is empty
        // return false
        if (str == null) 
        {
            return false;
        }
 
        // Pattern class contains matcher()
        // method to find the matching
        // between the given string
        // and the regular expression.
        Matcher m = p.matcher(str);
 
        // Return if the string
        // matched the ReGex
        return m.matches();
    }
	
	
	@Override
	public void insertFiles(String dbCode,String filename, String path) {
	
			try {
				
			
				jdbcTemplate.update(CRMCustomerQueryUtil.INSERT_FILES, new Object[] {  dbCode,filename, path });

			} catch (Exception se) {
				se.printStackTrace();
				throw se;
			}

		}
	@Override
	public void insertFiles1(String dbCode,String filename, String path) {
	
			try {
				
			
				jdbcTemplate.update(CRMCustomerQueryUtil.INSERT_FILES_KYC, new Object[] {  dbCode,filename, path });

			} catch (Exception se) {
				se.printStackTrace();
				throw se;
			}

		}
	@Override
	public void insertFiles2(String dbCode,String filename, String path) {
	
			try {
				
			
				jdbcTemplate.update(CRMCustomerQueryUtil.INSERT_ADDRESS, new Object[] {  dbCode,filename, path });

			} catch (Exception se) {
				se.printStackTrace();
				throw se;
			}

		}
	
	@Override
	public void insertFiles3(String dbCode,String filename, String path) {
	
			try {
				
			
				jdbcTemplate.update(CRMCustomerQueryUtil.INSERT_GST_DOCUMENT, new Object[] {  dbCode,filename, path });

			} catch (Exception se) {
				se.printStackTrace();
				throw se;
			}

		}
	
	
	public static List<CRMCustomer> fetchFileName1(String id) {

		List<CRMCustomer> quotCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.exportFilesPath + "/" + id;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						CRMCustomer bean = new CRMCustomer();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(ConfigurationProps.exportFilesPath + "/" + id);
						bean.setCustCode(id);
						quotCharges.add(bean);

					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	public static List<CRMCustomer> fetchFileName(String id) {

		List<CRMCustomer> quotCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.exportFilesPath + "/" + id;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						CRMCustomer bean = new CRMCustomer();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(ConfigurationProps.exportFilesPath + "/" + id);
						bean.setCustCode(id);
						quotCharges.add(bean);

					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	@Override
	public List<CRMCustomer> getCustomerList() {
		List<CRMCustomer> list = new ArrayList<CRMCustomer>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			if (!"Y".equalsIgnoreCase(userDetails.getIsVendor())) {
				list = jdbcTemplate.query(CRMCustomerQueryUtil.list +" order by cust_code desc ",new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
			}else {
//				list = jdbcTemplate.query(CustomerQueryUtil.list +"  and country_name in (select country_name from agent_master where agent_code in ('"+userDetails.getVendorName()+"')) order by cust_code desc  ",new BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));
				//list = jdbcTemplate.query(CustomerQueryUtil.list +"  and a.created_by in (select user_id from user_master where   vendor_name = ('"+userDetails.getVendorName()+"')) order by cust_code desc  ",new BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));
//				//System.out.println(CustomerQueryUtil.list +"  and a.created_by in (select user_id from user_master where   vendor_name = ('"+userDetails.getVendorName()+"')) order by cust_code desc  ");
				
				list = jdbcTemplate.query(CRMCustomerQueryUtil.cust_agent_list, new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class), userDetails.getUserId());

			}

		} catch (Exception e) {
			e.printStackTrace();
		
		}

		return list;
	}

	@Override
	public CRMCustomer delete(String custCode) {
		CRMCustomer customerbean =new CRMCustomer();
		 
		Boolean isSuccess = false;
		Integer checkCustomer = 0;
		Integer checkCustomerbooking = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			CRMCustomer oldbean = getCustomerEdit(custCode);
			
			checkCustomer = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.GET_CUSTOMER_COUNT,Integer.class,custCode);
			
			checkCustomerbooking = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.GET_CUSTOMER_BOOKING_COUNT,Integer.class,custCode);

			if(checkCustomer == 0 || checkCustomerbooking==0) {
				int i= jdbcTemplate.update(CRMCustomerQueryUtil.delete, custCode);
				isSuccess = true;
				customerbean.setIsSuccess(isSuccess);
			}else {
				isSuccess = false;
				customerbean.setIsSuccess(isSuccess);
				customerbean.setMessage("Customer can't be deleted, Related data already Exist");
				return customerbean;
			}
			
		
			
			UserLog userLog = userlogDao.userLogForDelete(oldbean, custCode, userDetails.getUserId());
			//auditLogDao.auditLogForDelete(oldbean, userLog, null);
			
		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			customerbean.setIsSuccess(isSuccess);
			customerbean.setMessage("Error in Delete :" + e.getMessage());
			e.printStackTrace();
		}

		return customerbean;
	}
	
	
	@Override
	public CRMCustomer deleteWebRegisterDetail(Integer webRegUniqId) {
		CRMCustomer customerbean =new CRMCustomer();
		 
		Boolean isSuccess = false;
		Integer checkWebCustomer = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			checkWebCustomer = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.GET_WEBCUSTOMER_COUNT,Integer.class,webRegUniqId);
			
			if(checkWebCustomer > 0) {
				int i= jdbcTemplate.update(CRMCustomerQueryUtil.DELETE_CUSTOMER_CREDENTIALS, webRegUniqId);
				isSuccess = true;
				customerbean.setIsSuccess(isSuccess);
			}else {
				isSuccess = false;
				customerbean.setIsSuccess(isSuccess);
				customerbean.setMessage("Web Customer Credentials can't be deleted");
				return customerbean;
			}
			
					
		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			customerbean.setIsSuccess(isSuccess);
			customerbean.setMessage("Error in Delete :" + e.getMessage());
			e.printStackTrace();
		}

		return customerbean;
	}


	@Override
	public CRMCustomer getCustomerEdit(String custCode) {
		
		CRMCustomer customerbean =new CRMCustomer();
		List<CRMCustomer> list = new ArrayList<CRMCustomer>();
		//List<CustomerBean> bookinglist = new ArrayList<CustomerBean>();
		List<CRMCustomer> objList = new ArrayList<CRMCustomer>();
		List<CRMCustomer> ratelist = new ArrayList<CRMCustomer>();
	//	List<CustomerBean> invoicelist = new ArrayList<CustomerBean>();
		List<CRMCustomer> objList1 = new ArrayList<CRMCustomer>();
		List<CRMCustomer> customermnge = new ArrayList<CRMCustomer>();
		List<CRMCustomer> customerrep = new ArrayList<CRMCustomer>();
		List<CRMCustomer> objList2 = new ArrayList<CRMCustomer>();
		List<CRMCustomer> objList3 = new ArrayList<CRMCustomer>();
		List<CRMCustomer> objListtax = new ArrayList<CRMCustomer>();
		List<CRMCustomer> objListgst = new ArrayList<CRMCustomer>();
		List<CRMCustomer> bookingCancellist = new ArrayList<CRMCustomer>();
		List<CRMCustomer> webCustomerlist = new ArrayList<CRMCustomer>();
		//List<CustomerBean> detentionReport = new ArrayList<CustomerBean>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			boolean cheakhead=false;
			cheakhead = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.chech_ter_head,new Object[] {userDetails.getUserId() },
					Boolean.class);
			 
			
		
			
			//if (!"Y".equalsIgnoreCase(userDetails.getIsVendor())) {
				customerbean = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.GET_CUSTOMER+" and  cust_code='"+custCode+"' order by cust_code desc ",new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
			//	}else {
			//	customerbean = jdbcTemplate.queryForObject(CustomerQueryUtil.GET_CUSTOMER + " and  cust_code='"+custCode+"'  and c.created_by in (select user_id from user_master where   ARRAY[string_to_array(vendor_name,',')] && (select ARRAY[string_to_array(STRING_AGG(agent_code,','),',')] from agent_master where port in (select unnest(string_to_array(port,',')) from user_master where user_id='"+userDetails.getUserId()+"')))  ",new BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));
				//}
			
			 //for active customers
			  if (customerbean.isActive()) {
				  customerbean.setActiveCust("Y");
			  }else {
				  customerbean.setActiveCust("N");
			  }
			
			//customerbean = jdbcTemplate.queryForObject(CustomerQueryUtil.GET_CUSTOMER,new Object[] { custCode },new BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));
			
			
			customermnge = jdbcTemplate.query(CRMCustomerQueryUtil.get_customer_mrge,
					new Object[] { custCode },
					new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
					customerrep = jdbcTemplate.query(CRMCustomerQueryUtil.get_customer_rep,
							new Object[] { custCode },
					new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
			list = jdbcTemplate.query(CRMCustomerQueryUtil.GET_Quotation_list,
					new Object[] { custCode,"","" },
					new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
			
			
			
			/*
			 * bookinglist = jdbcTemplate.query(CustomerQueryUtil.GET_BOOKING_list, new
			 * Object[] { custCode, "", "" }, new
			 * BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));
			 * 
			 * detentionReport = jdbcTemplate.query(CustomerQueryUtil.GET_DETENTION_list,
			 * new Object[] { custCode }, new
			 * BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));
			 * 
			 */
			/*bookingCancellist = jdbcTemplate.query(CustomerQueryUtil.GET_BOOKINGCANCEL_list,
					new Object[] { custCode },
					new BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));*/
			
			webCustomerlist = jdbcTemplate.query(CRMCustomerQueryUtil.GET_WEB_CUSTOMER_REGISTER_DETAILS,
					new Object[] { custCode },
					new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
			
			ratelist = jdbcTemplate.query(CRMCustomerQueryUtil.GET_RATE_list,
					new Object[] { custCode },
					new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
			/*
			 * invoicelist = jdbcTemplate.query(CustomerQueryUtil.GET_INVOICE_list, new
			 * Object[] { custCode,"", "" }, new
			 * BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));
			 * 
			 */
			 List<Map<String, Object>> rows=null;
				
				
			    rows = jdbcTemplate.queryForList(CRMCustomerQueryUtil.GET_FILE_PATH,
							new Object[] {custCode});
			    
			    for (Map row : rows) {
			    	CRMCustomer objDetailBean= new CRMCustomer();
					
			    	objDetailBean.setCustCode(row.get("cust_code").toString());
			    	objDetailBean.setFilepath(row.get("file_path").toString());
			    	objDetailBean.setFilename(row.get("file_name").toString());
					objList.add(objDetailBean);
						
				}
			    customerbean.setFiles(objList);
               List<Map<String, Object>> rows1=null;
				
				
			    rows1 = jdbcTemplate.queryForList(CRMCustomerQueryUtil.GET_FILE_PATH1,
							new Object[] {custCode});
			    
			    for (Map row : rows1) {
			    	CRMCustomer objDetailBean1= new CRMCustomer();
					
			    	objDetailBean1.setCustCode(row.get("cust_code").toString());
			    	objDetailBean1.setFilepath(row.get("file_path").toString());
			    	objDetailBean1.setFilename(row.get("file_name").toString());
					objList1.add(objDetailBean1);
						
				}
			    customerbean.setFiles1(objList1);
			    
 List<Map<String, Object>> rows2=null;
				
				
 rows2 = jdbcTemplate.queryForList(CRMCustomerQueryUtil.GET_FILE_PATH2,
							new Object[] {custCode});
			    
			    for (Map row : rows2) {
			    	CRMCustomer objDetailBean2= new CRMCustomer();
					
			    	objDetailBean2.setCustCode(row.get("cust_code").toString());
			    	objDetailBean2.setFilepath(row.get("file_path").toString());
			    	objDetailBean2.setFilename(row.get("file_name").toString());
			    	objList2.add(objDetailBean2);
						
				}
			    
			    
      List<Map<String, Object>> rowstax=null;
				
				
      rowstax = jdbcTemplate.queryForList(CRMCustomerQueryUtil.GET_FILE_taxpath,
							new Object[] {custCode});
			    
			    for (Map row : rowstax) {
			    	CRMCustomer objDetailBeantax= new CRMCustomer();
					
			    	objDetailBeantax.setCustCode(row.get("cust_code").toString());
			    	objDetailBeantax.setFilepath(row.get("file_path").toString());
			    	objDetailBeantax.setFilename(row.get("file_name").toString());
			    	objListtax.add(objDetailBeantax);
						
				}
			    
			    
			    

			    List<Map<String, Object>> rows3=null;
			   				
			   				
			    rows3 = jdbcTemplate.queryForList(CRMCustomerQueryUtil.GET_FILE_PATH3,
			   							new Object[] {custCode});
			   			    
			   			    for (Map row : rows3) {
			   			    	CRMCustomer objDetailBean3= new CRMCustomer();
			   					
			   			    	objDetailBean3.setCustCode(row.get("cust_code").toString());
			   			    	objDetailBean3.setFilepath(row.get("file_path").toString());
			   			    	objDetailBean3.setFilename(row.get("file_name").toString());
			   			    	objList3.add(objDetailBean3);
			   						
			   				}
			   			    
			   			    
			   			    
			   			    
			   			    
			   		      List<Map<String, Object>> rowsnongst=null;
			   						
			   						
			   		      rowstax = jdbcTemplate.queryForList(CRMCustomerQueryUtil.GET_FILE_taxpath_GST,
			   									new Object[] {custCode});
			   					    
			   					    for (Map row : rowstax) {
			   					    	CRMCustomer objDetailBeangst= new CRMCustomer();
			   							
			   					    	objDetailBeangst.setCustCode(row.get("cust_code").toString());
			   					    	objDetailBeangst.setFilepath(row.get("file_path").toString());
			   					    	objDetailBeangst.setFilename(row.get("file_name").toString());
			   					    	objListgst.add(objDetailBeangst);
			   								
			   						}
			   					    
			   					    
			   					    
			   					    
			   			  customerbean.setFiles3(objList3);
			    customerbean.setFiles2(objList2);
			    customerbean.setFilestax(objListtax);
			    customerbean.setFilesgst(objListgst);
			customerbean.setList(list);
			//customerbean.setBookinglist(bookinglist);
			customerbean.setRatereqlist(ratelist);
		//	customerbean.setInvoicelist(invoicelist);
			customerbean.setCustomerDtl(customermnge);
			customerbean.setCustomerDtl1(customerrep);
			customerbean.setBookingCancellist(bookingCancellist);
			customerbean.setWebCustomerlist(webCustomerlist);
			customerbean.setCheckHead(cheakhead);
			
			
		//	customerbean.setDetentionReport(detentionReport);
		}catch (Exception e) {
			e.printStackTrace();
			
		}
		return customerbean;
	}

	@Override
	public CRMCustomer update(CRMCustomer customer) throws Exception {
		Boolean isSuccess = false;
		Integer checkGSTExist = 0;
		Integer checkVATExist =0;
		try {
			String date="";
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			CRMCustomer oldbean = getCustomerEdit(customer.getCustCode());
			
			
		/*	int count=jdbcTemplate.queryForObject(CustomerQueryUtil.GET_SHRT_NAME_DUPLICATE, new Object [] {customer.getCustshortname()},
					Integer.class);
			if(count==0) {*/
			
			
			 //for active customers
			  if (customer.getActiveCust().equals("N")) {
				  customer.setActive(false);
			  }else {
				  customer.setActive(true);
			  }
			
			if(customer.getActiveCust().equalsIgnoreCase("N")) {
				
				int i=jdbcTemplate.update(CRMCustomerQueryUtil.UPDATE_INACTIVE_CUSTOMER,customer.isActive(),customer.getInactive_reason(), userDetails.getUserId(), customer.getCustCode());
				isSuccess = true;
				customer.setIsSuccess(isSuccess);
				customer.setMessage("Customer Inactivated Successfully..");
				return customer;
			}
						 
			
			String creditlimit = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.GET_Customer_creditLimit,new Object[] {customer.getCustCode() },
					String.class);
			
			String approveddays = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.GET_Customer_apprvdays,new Object[] {customer.getCustCode() },
					String.class);
			
			String approvedvalue = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.GET_Customer_apprvvalue,new Object[] {customer.getCustCode() },
					String.class);
			String country=customer.getCountryname().toUpperCase();

			if (country.equalsIgnoreCase("IN")) {

				if (customer.getTaxNo() != null && !customer.getTaxNo().isEmpty()) {
					
					   if(isValidGSTNo(customer.getTaxNo())) {
					checkGSTExist = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.Check_GST_Exist_IN_UPDT, Integer.class,
							customer.getTaxNo(), customer.getPinCode(),customer.getCustCode());
 					if (checkGSTExist > 0) {
 						isSuccess = false;
						customer.setIsSuccess(isSuccess);
						customer.setMessage("Customer with Pin Code has same GST exists..!!!");
						return customer;
 					}
          } else {
         		isSuccess = false;
				customer.setIsSuccess(isSuccess);
				customer.setMessage("The Given GST No is Not  Valid Format..!!!");
				return customer;
                }

				} else {

					isSuccess = false;
					customer.setIsSuccess(isSuccess);
					customer.setMessage("Customer  Transaction Tax/GSTNo Should not  Empty..!!!");
					return customer;
				}
			} else {

				checkGSTExist = 0;

				if (customer.getVatno() != null && !customer.getVatno().isEmpty()) {

					if(!customer.getVatno().equalsIgnoreCase("NA") && !customer.getVatno().equalsIgnoreCase("N.A.")  && !customer.getVatno().equalsIgnoreCase("NA.") && !customer.getVatno().equalsIgnoreCase(".NA")) {
						
						checkVATExist = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.Check_VAT_For_Update, Integer.class,
								customer.getVatno(),customer.getCustCode());

						if (checkVATExist > 0) {

							isSuccess = false;
							customer.setIsSuccess(isSuccess);
							customer.setMessage("Customer with same VAT No exists..!!!");
							return customer;

						}
						}

				} else {

					isSuccess = false;
					customer.setIsSuccess(isSuccess);
					customer.setMessage("VAT/TAN Number Should not  Empty...!!!");
					return customer;
				}
			}

			
			//checkGSTExist = jdbcTemplate.queryForObject(CustomerQueryUtil.Check_GST_Exist_Update,Integer.class,customer.getTaxNo(),customer.getCustCode());
			if(checkGSTExist == 0 ) {

			
				 if(customer.getFromDate()==null) {
					   date=null;
				  }else {
					   date=customer.getFromDate();

				  }
				 
				 if(customer.getCompanyRegDate()!=null && !customer.getCompanyRegDate().equalsIgnoreCase("")) {
					  
				   }else {
					  
					  customer.setCompanyRegDate(null);
				  }
				  
				  if(customer.getValidTill()!=null && !customer.getValidTill().equalsIgnoreCase("")) {
					  
				   }else {
					  
					  customer.setValidTill(null);
				  }
			 
			
			int i=jdbcTemplate.update(CRMCustomerQueryUtil.UPDATE,customer.getCustname(),customer.getCustshortname(),customer.getAddress(),customer.getOfficeno(),customer.getState(),customer.getTelexno(),
					customer.getCountryname().toUpperCase(),customer.getCrlimit(),customer.getFaxno(),customer.getExchangerate(),customer.getEmail(),customer.getCurrency(),customer.getBookingemail(),customer.getBookingperson(),
					customer.getSalesemail(),customer.getSalesperson(),customer.getOperationemail(),customer.getOperationperson(),customer.getFinanceemail(),customer.getFinanceperson(),customer.getFaxnum(),
					customer.getInvoiceEmail(),customer.getTelnum(),customer.getCustcategory(),customer.getFinanceattn(),customer.isSubslot(),customer.isShipper(),customer.isConsignee(),customer.isNotifyParty(),
					customer.isAgreementParty(),customer.isJvPartner(),customer.getCustType(),customer.isCreditcust(),customer.getPaymentcenter(),customer.getCompanytype(),
					customer.isActive(),customer.isSlotoperator(),customer.isRelatedparty(),customer.isBooking(),customer.isPricing(),customer.isOperations(),customer.isFinance(),
					customer.getVatno(),customer.isBl(),customer.getCity().toUpperCase(),customer.getAttachedfile(),customer.getIsvessel(),customer.getPayer(),
					
					customer.getTradename(),customer.getCodeNo(),customer.getTaxNo(),customer.getLicenseNo(),customer.getDirectorName(),customer.getDirectorNo(),customer.getDirectorId(),
					customer.getAuthorName(),customer.getAuthorNo(),customer.getAuthorId(),customer.getAddress1(),customer.getCompcons(),date,customer.getRegNo(),
					customer.getNatureofBusiness(),customer.getPropName(),customer.getPropNo(),customer.getPropid(),
					customer.getAcctInName(),customer.getAcctInNameNo(),customer.getAcctInNameId(),
					customer.getBankName(),customer.getBranchName(),customer.getBankAdd(),customer.getCustAcNo(),
					customer.getIbanNo(),customer.isGencargo(),customer.isRefercargo(),customer.getCategory(),
					customer.isBoth(),customer.getDateofbirth(),customer.getCrdays(),customer.getCategory1(),customer.getCompcons1(),
					
					customer.getNatureofBusiness1(),customer.getIecode(),customer.getHaucode(),customer.getTan(),
					
					
					customer.getTerritoryCode(),customer.getKeyName(),customer.getWebsite(),customer.getTrade(),customer.getExcemption(),
					
					userDetails.getUserId(),
					customer.getIsblock(),
                    customer.isNongst(),customer.getNonGstRemarks(),customer.getPanNo(),customer.getNotifyEmail(), customer.getPinCode(),customer.getCompanyRegDate(),
                    customer.getApprovedDays(),customer.getApprovedValue(),customer.getCreditAprovedBy(),customer.getLevel1(),customer.getLevel2(),customer.getValidTill(),customer.getSezCustomer(),customer.getSezWp(),customer.getIstendExRcheck(),customer.getTenderExrate(),customer.getInactive_reason(),
                    customer.getCustomerCatType(),customer.getVendor(),
					customer.getCustCode());
			int dlt = jdbcTemplate.update(CRMCustomerQueryUtil.DELETE_DTL1_ROW,customer.getCustCode());
			int dlt1 = jdbcTemplate.update(CRMCustomerQueryUtil.DELETE_DTL2_ROW,customer.getCustCode());
			 int k=0;
				
			 if(customer.getCustomerDtl() != null) {
 			 for (CRMCustomer dtl : customer.getCustomerDtl()) {
					  k=1;
					 int j = jdbcTemplate.update(CRMCustomerQueryUtil.INSERT_DTL,
							 customer.getCustCode(),dtl.getName(),dtl.getDesignation(),
							dtl.getDepartment(),dtl.getMobileNo(),dtl.getTelNo(),dtl.getEmailId(),dtl.getDob(),userDetails.getUserId()
							);
							k++;
	
			 }
			 }
			 
			 if(customer.getCustomerDtl1() != null) {
				for (CRMCustomer dtl1 : customer.getCustomerDtl1()) {
					  k=1;
					 int j = jdbcTemplate.update(CRMCustomerQueryUtil.INSERT_DTL_REP,
							 customer.getCustCode(),dtl1.getName()
							,dtl1.getMobileNo(),dtl1.getTelNo(),dtl1.getEmailId(),userDetails.getUserId()
							);
							k++;
	
				}
			 }

			if(i>0) {
            	isSuccess = true;
				customer.setIsSuccess(isSuccess);
				
				UserLog userLog = userlogDao.userLogForUpdate(oldbean, customer, customer.getCustCode(), userDetails.getUserId());
				//auditLogDao.auditLogForUpdate(oldbean, customer, userLog, null);
				
				boolean mail = false;
				
				if(customer.isCreditcust()) {
				
				if(Double.parseDouble(creditlimit) != customer.getCrlimit().doubleValue()) {
					mail = true;
				}
				if( !approveddays.equalsIgnoreCase(customer.getApprovedDays())) {
					mail = true;
				}
				if( !approvedvalue.equalsIgnoreCase(customer.getApprovedValue())) {
					mail = true;
				}
				
				if(mail == true) {
                 if(customer.getLevel1() !=null && !customer.getLevel1().equalsIgnoreCase("")) {
						
						creditApproveLevel1(customer);
					}else {
						
						customer.setMessage("Credit Approved Level 1 should not be empty!!!");
					}
            }
			}
			}
			
			}else {
				isSuccess = false;
				customer.setIsSuccess(isSuccess);
				customer.setMessage("Customer with same GST exists..!!!");
			}
			/*}else {
				customer.setMessage(customer.getCustshortname()+" :Customer Short Name already Exists..!!!");
			}*/
		}catch (Exception e) {
			e.printStackTrace();
			isSuccess = false;
			customer.setIsSuccess(isSuccess);
			customer.setMessage("Error in Update :" + e.getMessage());
			e.printStackTrace();
		}
		return customer;
	}

	/*@Override
	public CustkycBean insert(CustkycBean custkyc) throws Exception {
		Boolean isSuccess = false;
		int count=0;
		int i=0;
		try {
			
			count = jdbcTemplate.queryForObject(CustomerQueryUtil.select_count, new Object[] {custkyc.getCustCode() },
					int.class);
			 
			if(count==0)
			{
			 i=jdbcTemplate.update(CustomerQueryUtil.INSERTKYC,custkyc.getCustCode(),custkyc.getCustName(),custkyc.getCustshortName(),custkyc.getCallDate(),custkyc.getSource(),custkyc.getCommunication(),custkyc.getDirection(),custkyc.getSubject(),custkyc.getMessage1(),custkyc.getFollowDate(),custkyc.getAssignedto(),custkyc.getPersonmet());
			}
			else {
	 i=jdbcTemplate.update(CustomerQueryUtil.UPDATEKYC,custkyc.getCustName(),custkyc.getCustshortName(),custkyc.getCallDate(),custkyc.getSource(),custkyc.getCommunication(),custkyc.getDirection(),custkyc.getSubject(),custkyc.getMessage1(),custkyc.getFollowDate(),custkyc.getAssignedto(),custkyc.getPersonmet(),custkyc.getCustCode());

			}
			if(i>0) {
            	isSuccess = true;
				custkyc.setIsSuccess(isSuccess);
            }
		}catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			custkyc.setIsSuccess(isSuccess);
			custkyc.setMessage("Error in Save :" + e.getMessage());
			LOGGER.error("Error in save", e);
		}
		return custkyc;
	}

	@Override
	public CustkycBean getCustkycEdit(String custCode) {
		CustkycBean custkycbean =new CustkycBean();
		try {
			
			
			
			custkycbean = jdbcTemplate.queryForObject(CustomerQueryUtil.GET_CUSTOMERKYC,
					new Object[] { custCode },
					new BeanPropertyRowMapper<CustkycBean>(CustkycBean.class));

		}catch (DataAccessException e) {
			LOGGER.error("Error in edit", e);
			
		}
		return custkycbean;
	}*/

	@Override
	public List<CRMCustomer> getCountryDropDown() {
		List<CRMCustomer> list = new ArrayList<CRMCustomer>();

		try {
			

			list = jdbcTemplate.query(CRMCustomerQueryUtil.COUNTRYDROPDOWN,new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}
	
	
	@Override
	public List<CRMCustomer> getpayerDropDown() {
		List<CRMCustomer> list = new ArrayList<CRMCustomer>();

		try {
			

			list = jdbcTemplate.query(CRMCustomerQueryUtil.PAYERDROPDOWN,new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}
	@Override
	public List<CRMCustomer> getTerDropDown() {
		List<CRMCustomer> list = new ArrayList<CRMCustomer>();

		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			
			
			int count=jdbcTemplate.queryForObject(CRMCustomerQueryUtil.GET_COUNT,Integer.class,userDetails.getUserId());
			
			if(count==0) {
			list = jdbcTemplate.query(CRMCustomerQueryUtil.TERRITORY,new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
			}else {
				list = jdbcTemplate.query(CRMCustomerQueryUtil.TERRITORY_LIST,new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class),userDetails.getUserId());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}


	@Override
	public List<CRMCustomer> getCurrencyDropDown() {
		List<CRMCustomer> list = new ArrayList<CRMCustomer>();

		try {
			

			list = jdbcTemplate.query(CRMCustomerQueryUtil.CURRENCYDROPDOWN,new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public List<CRMCustomer> getStateDropDown() {
		List<CRMCustomer> list = new ArrayList<CRMCustomer>();

		try {
			

			list = jdbcTemplate.query(CRMCustomerQueryUtil.STATEDROPDOWN,new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}
	
	@Override
	public List<CRMCustomer> creditApprovedBy() {
		List<CRMCustomer> list = new ArrayList<CRMCustomer>();

		try {
			

			list = jdbcTemplate.query(CRMCustomerQueryUtil.creditAprrovedByList,new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public List<SelectivityBean> getportisocde(String bookingNo) {
		List<SelectivityBean> bookipollist = new ArrayList<SelectivityBean>();
		try {
			
			bookipollist = jdbcTemplate.query(CRMCustomerQueryUtil.GET_SALES,new BeanPropertyRowMapper<SelectivityBean>
			(SelectivityBean.class),bookingNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return bookipollist;
	}
	
	
	

	@Override
	public CRMCustomer CustomerWebRegister(CRMCustomer portform) throws Exception {
    Boolean isSuccess = false;
		
      CRMCustomer UserAdminMasterBean = new CRMCustomer();
        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			Email email = new Email();
			
			// Worpresslink Anbu change
			
//			Class.forName("com.mysql.jdbc.Driver");  
//			Connection con=DriverManager.getConnection(  
//			"jdbc:mysql://66.96.147.115:3306/swifly2022","swifly2022","Paragon@01'");  
//			Statement stmt=con.createStatement();  
//			ResultSet rs=stmt.executeQuery("SELECT * FROM wp_users");  
//			while(rs.next())  
//			//System.out.println(rs.getInt(1)+"  "+rs.getString(2)+"  "+rs.getString(3));  
//			con.close();  
			//
						
			int i=jdbcTemplate.update(CRMCustomerQueryUtil.INSERT_WEBSITE_CUSTOMER_REGISTER, portform.getCustomerID(),portform.getUserName(), 
			portform.getPassword(),portform.getEmailID(),userDetails.getUserId());
			
		    isSuccess = true;
        	UserAdminMasterBean.setIsSuccess(isSuccess);
        	
        	email.setBodyHtml(generateEmailBodyWebRegister(portform,userDetails).toString());
        	String from = "teams@sfsline.com";
        	//String assignedEamilId = userDetails.getEmail();
        	String assignedEamilId ="aarasan67@gmail.com";
        	String toIds = portform.getEmailID().trim();   
        	String[] toId = separtormailIds(toIds);
        	String[] bcc = { "anbarasan@paragondynamics.in" };
        	email.setFromEmailAddress(from);
        	email.setToEmailAddress(toId);
        	email.setBccEmailAddress(bcc);
        	email.setSubject("swifly -  Website Credentials");
        	//MailUtility.sendMail(email, "");
        	
        	
        	String result =MailUtility.multiSmtpTDR(email, "");
			 if(result.equalsIgnoreCase("")) {

					 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "CustomerWebRegister", userDetails.getUserId(),"Success",String.join(",", email.getFromEmailAddress()),String.join(",",email.getToEmailAddress()),"",String.join(",",email.getBccEmailAddress()),email.getSubject(),email.getBodyHtml(),"");

			 }else {
				    
				 
				 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "CustomerWebRegister", userDetails.getUserId(),"Failed",String.join(",", email.getFromEmailAddress()),String.join(",",email.getToEmailAddress()),"",String.join(",",email.getBccEmailAddress()),email.getSubject(),email.getBodyHtml(),result);

			 }
        	

	}catch (Exception e) {
		e.printStackTrace();
		isSuccess = true;
		UserAdminMasterBean.setIsSuccess(isSuccess);
		UserAdminMasterBean.setMessage("Error in CustomerWebRegister :" + e.getMessage());
		e.printStackTrace();
	}
	return UserAdminMasterBean;
}
	
	
	

public StringBuffer generateEmailBodyWebRegister(CRMCustomer bean ,UserDetail userDetails){
		StringBuffer sbq = new StringBuffer();
		String  logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";		
		sbq.append("<html><body >");		
		sbq.append("Dear Sir/Madam, \n\n  ");
       
		sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
				+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>  Website Credentials " + bean.getCustomerID() + "</b></FONT></td></tr></TABLE><br> ");

		sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0'	cellspacing='0' width='100%'>	"
				+ "<TR style='background-color: rgb(66, 165, 245);'>	"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Username</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Email</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Password</b></font></TD> "
				+ "</tr>");
		sbq.append("<tr " + "style='background-color: lightgray;' >");
		sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCustomerID()+ "</font></TD>");
		sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getEmailID()+ "</font></TD>");
		sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPassword()+ "</font></TD>");

		sbq.append("</tr>");		
		sbq.append( " <br><br>");
		 
		sbq.append("</table>");
		sbq.append( "<br><br>");
		sbq.append("</body></html>");
		sbq.append( " <br><br>");
		sbq.append("Warm regards,");
		sbq.append("<br>");
		sbq.append("Team swifly");
		sbq.append("<br><br>");
		sbq.append("<img style='width:86px;height:33px;' src="+logoImage+">");

		return sbq;
	}



public CRMCustomer creditApproveLevel1(CRMCustomer portform) throws Exception {
Boolean isSuccess = false;
	
  CRMCustomer UserAdminMasterBean = new CRMCustomer();
    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	try {
		
		Email email = new Email();
		
	    isSuccess = true;
    	UserAdminMasterBean.setIsSuccess(isSuccess);
    	
    	email.setBodyHtml(generateCreditApproveEmailBody(portform,userDetails).toString());
    	String from = "teams@sfsline.com";
    	//String assignedEamilId = userDetails.getEmail();
   // 	String assignedEamilId ="aarasan67@gmail.com";
    	String toIds = portform.getLevel1().trim();   
    	String[] toId = separtormailIds(toIds);
    	String[] bcc = { "anbarasan@paragondynamics.in" };
    	email.setFromEmailAddress(from);
    	email.setToEmailAddress(toId);
    	email.setBccEmailAddress(bcc);
    	email.setSubject("Customer Credit request ");
    	///MailUtility.sendMail(email, "");
    	
    	String result =MailUtility.multiSmtpTDR(email, "");
		 if(result.equalsIgnoreCase("")) {

				 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "creditApproveLevel1", userDetails.getUserId(),"Success",String.join(",", email.getFromEmailAddress()),String.join(",",email.getToEmailAddress()),"",String.join(",",email.getBccEmailAddress()),email.getSubject(),email.getBodyHtml(),"");

		 }else {
			    
			 
			 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "creditApproveLevel1", userDetails.getUserId(),"Failed",String.join(",", email.getFromEmailAddress()),String.join(",",email.getToEmailAddress()),"",String.join(",",email.getBccEmailAddress()),email.getSubject(),email.getBodyHtml(),result);

		 }
    	

}catch (Exception e) {
	e.printStackTrace();
	isSuccess = true;
	UserAdminMasterBean.setIsSuccess(isSuccess);
	UserAdminMasterBean.setMessage("Error in CustomerWebRegister :" + e.getMessage());
	e.printStackTrace();
}
return UserAdminMasterBean;
}

public StringBuffer generateCreditApproveEmailBody(CRMCustomer bean ,UserDetail userDetails){
	StringBuffer sb = new StringBuffer();
	
	String level1approvername = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.GET_Customer_name,new Object[] {bean.getCountryname() },
			String.class);
	
	String  logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";		
		sb.append("<!DOCTYPE html>\r\n");
	sb.append(
			"<html lang=\"en\" xmlns=\"http://www.w3.org/1999/xhtml\" xmlns:o=\"urn:schemas-microsoft-com:office:office\">");

	sb.append("<head>\r\n");
	sb.append("<meta charset=\"UTF-8\">");

	sb.append("<meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">");
	sb.append("<meta name=\"x-apple-disable-message-reformatting\">");

	sb.append("<style>");
	sb.append(" table, td, div, h1, p {font-family: Arial, sans-serif;}\r\n");
	
	sb.append("</style>");
	sb.append("</head>");

	sb.append("<body style=\"margin:0;padding:0;word-spacing:normal;\">");
	sb.append(
			"<table role=\"presentation\" style=\"width:100%;border-collapse:collapse;border:0;border-spacing:0;background:#ffffff;\">");

	sb.append("<tr>");
	sb.append("<td align=\"center\" style=\"padding:0;\">");
	sb.append(
			"<table role=\"presentation\" style=\"width:602px;border-collapse:collapse;border:1px solid #cccccc;border-spacing:0;text-align:left;\">");

	sb.append("<tr>");
	sb.append(
			"<td align=\"center\" style=\"padding:40px 0 30px 0;background: linear-gradient(to right,#0c3a82,#0c3982,#093780,#fffffd);\">");
	sb.append(
			"<img src=\"https://swifly.sfsline.com/img/sfslogopurple.png\" alt=\"\" width=\"200\" style=\"height:auto;display:block;width: 145px;\" />");
	sb.append("</td>");
	sb.append("</tr>");

	sb.append("<tr>");
	sb.append("<td style=\"padding:36px 14px 7px 23px;\">");
	sb.append(
			"<table role=\"presentation\" style=\"width:100%;border-collapse:collapse;border:0;border-spacing:0;\">");

	sb.append("<tr>");
	sb.append("<td style=\"padding:0 0 36px 0;color:#153643; font-weight:600px;\">");
	sb.append("<h1 style=\"font-size:24px;margin:0 0 20px 0;font-family:Arial,sans-serif;\">Dear "+ level1approvername +"</h1>");
	
	sb.append("<h4 style=\"font-size:24px;margin:0 0 20px 0;font-family:Arial,sans-serif;\">Please find below request for the credit customer,</h4>");

	sb.append("<h4 style=\"font-size:12px;margin:0 0 20px 0;margin-top:25px; font-family: 'Google Sans';\">Customer Name :"+ bean.getCustname() + "</h1>");
	sb.append("<h4 style=\"font-size:12px;margin:0 0 20px 0;margin-top:25px; font-family: 'Google Sans';\">Credit Days :"+bean.getCrdays()+ "</h1>");
	sb.append("<h4 style=\"font-size:12px;margin:0 0 20px 0;margin-top:25px; font-family: 'Google Sans';\">Approved days :"+bean.getApprovedDays() + "</h1>");
	sb.append("<h4 style=\"font-size:12px;margin:0 0 20px 0;margin-top:25px; font-family: 'Google Sans';\">Approved Value :"+bean.getApprovedValue() + "</h1>");
	sb.append("</td>");
	sb.append("</tr>");

	sb.append("<tr>");

	sb.append("<td style=\"padding:0;\">");
	sb.append(
			"<table role=\"presentation\" style=\"width:100%;border-collapse:collapse;border:0;border-spacing:0;\">");

	sb.append("<tr>");

	sb.append("<td>");

	
	sb.append("<a href=\'https://swifly.sfsline.com/swifly/api/customer/creditApproved?userID="+bean.getCustCode()+"'>"
			+ "<button style='background-color: #2bde28;border: none;color: white; padding: 12px 30px;text-align: center;font-size: 16px;margin: 10px 6px;border-radius: 10px;margin-left: 105px;'>Accept</button></a>");
	


	sb.append("<td style=\"width:20px;padding:0;font-size:0;line-height:0;\">&nbsp;</td>");

	sb.append("<td style=\"width:260px;padding:0;vertical-align:top;color:#153643;\">");
	
	
	sb.append("<a href=\'https://swifly.sfsline.com/swifly/api/customer/creditReject?userID="+bean.getCustCode()+"'>"
			+ "<button style='background-color: #fd0303;border: none;color: white; padding: 12px 30px;text-align: center;font-size: 16px;margin: 10px 6px;border-radius: 10px;'>Reject</button></a>");
	

	sb.append("</td>");

	sb.append("</tr>");

	sb.append("</table>");
	
	sb.append("<tr>");
	sb.append("<td style=\"padding:0 0 36px 0;color:#153643; font-weight:600px;\">");
	
	sb.append("Warm regards," + "\n\n<br><br>");
	sb.append("Team swifly");
	
	sb.append("</td>");
	sb.append("</tr>");
	sb.append("</td>");
	sb.append("</tr>");

	sb.append("</table>");
	sb.append("</td>");
	sb.append("</tr>");

	sb.append("<tr>");

	sb.append("<td style=\"padding:30px;background: linear-gradient(to right,#0c3a82,#0c3982,#093780,#fffffd);\">");
	sb.append(
			"<table role=\"presentation\" style=\"width:100%;border-collapse:collapse;border:0;border-spacing:0;font-size:9px;font-family:Arial,sans-serif;\">");

	sb.append("<tr>");

	sb.append("<td style=\"padding:0;width:50%;\" align=\"left\">");
	sb.append("<p style=\"margin:0;font-size:14px;line-height:16px;font-family:Arial,sans-serif;color:#ffffff;\">");
	
	sb.append("</p>");
	sb.append("</td>");

	sb.append("<td style=\"padding:0;width:50%;\" align=\"right\">");
	sb.append("<table role=\"presentation\" style=\"border-collapse:collapse;border:0;border-spacing:0;\">");
	sb.append("<tr>");
	sb.append("<td style=\"padding:0 0 0 10px;width:38px;\">");


	sb.append("<td style=\"padding:0 0 0 10px;width:38px;\">");
	
	sb.append("</td>");
	sb.append("</tr>");
	sb.append("</table>");

	sb.append("</td>");

	sb.append("</tr>");
	sb.append("</table>");

	sb.append("</td>");
	sb.append("</tr>");

	sb.append("</table>");
	sb.append("</td>");

	sb.append("</tr>");
	sb.append("</table>");

	sb.append("</body>");
	sb.append("</html>");

	return sb;
}
	
	

	@Override
	public CRMCustomer approve(CRMCustomer portform) throws Exception {
    Boolean isSuccess = false;
		
      CRMCustomer UserAdminMasterBean = new CRMCustomer();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Integer checkExistCount= 0;
		try {
			
			checkExistCount = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.CHECK_EXIST_CUSTOMER_CREDENTIALS, Integer.class,portform.getCustCode());

			if (checkExistCount > 0) {
				
				UserAdminMasterBean.setCustCredential(checkExistCount);
				UserAdminMasterBean.setMessage("Web Customer Already Registered");
			}else
			{
				Email email = new Email();
				int i=jdbcTemplate.update(CRMCustomerQueryUtil.INSERT_WEBSITE, portform.getCustCode(),portform.getCustname(), 
						portform.getPassword(),portform.getEmail(),portform.getUserid(),userDetails.getUserId());
				
			   
	        	UserLog userLog1 = userlogDao.userLogForInsert(portform,portform.getCustCode(), userDetails.getUserId()); 


	        	isSuccess = true;
	        	UserAdminMasterBean.setIsSuccess(isSuccess);
	    		email.setBodyHtml(generateEmailBody(portform,userDetails).toString());

	    		String from = "teams@sfsline.com";

				String toIds = userDetails.getEmail();
	            	            
				String[] toId = separtormailIds(toIds);

				String[] bcc = { "sgopes@gmail.com" };
				String[] cc = { "appsupport@marsaocean.com,nandakumar@paragondynamics.in,support@paragondynamics.in" };
				email.setFromEmailAddress(from);
				email.setToEmailAddress(toId);
				email.setCcEmailAddress(cc);
				email.setBccEmailAddress(bcc);
				
				email.setSubject("swifly -  Website Credentials");
				//MailUtility.sendMail(email, "");
				
				String result =MailUtility.multiSmtpTDR(email, "");
				 if(result.equalsIgnoreCase("")) {

						 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "Website Credentials", userDetails.getUserId(),"Success",String.join(",", email.getFromEmailAddress()),String.join(",",email.getToEmailAddress()),String.join(",",email.getCcEmailAddress()),String.join(",",email.getBccEmailAddress()),email.getSubject(),email.getBodyHtml(),"");

				 }else {
					    
					 
					 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "Website Credentials", userDetails.getUserId(),"Failed",String.join(",", email.getFromEmailAddress()),String.join(",",email.getToEmailAddress()),String.join(",",email.getCcEmailAddress()),String.join(",",email.getBccEmailAddress()),email.getSubject(),email.getBodyHtml(),result);

				 }
			}
			
		
			
			
	}catch (Exception e) {
		e.printStackTrace();
		isSuccess = true;
		UserAdminMasterBean.setIsSuccess(isSuccess);
		UserAdminMasterBean.setMessage("Error in update :" + e.getMessage());
		e.printStackTrace();
	}
	return UserAdminMasterBean;
}
	
	
	public static String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}


	
	private void sendMailThread(final Email email) {
		//System.out.println("Thread");
		new Thread(new Runnable() {
			 @Override
			public void run() {
           	try {
           		MailUtility.sendMail(email, "");
           		}catch(Exception e){
					e.printStackTrace();
				}
        		
            }
       }).start();
	}
	

	
	public StringBuffer generateEmailBody(CRMCustomer bean ,UserDetail userDetails){
		StringBuffer sbq = new StringBuffer();
		String  logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";
		
		
		
		
		sbq.append("<html><body >");
		
		sbq.append("Dear Sir/Madam, \n\n  ");

       
		sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
				+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>  Website Credentials " + bean.getCustCode() + "</b></FONT></td></tr></TABLE><br> ");

		sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0'	cellspacing='0' width='100%'>	"
				+ "<TR style='background-color: rgb(66, 165, 245);'>	"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Username</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Email</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>First Name</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Password</b></font></TD> "
				
				
				
				+ "</tr>");
		sbq.append("<tr " + "style='background-color: lightgray;' >");
		sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCustCode()+ "</font></TD>");
		sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getEmail()+ "</font></TD>");
		sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCustname()+ "</font></TD>");
		sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPassword()+ "</font></TD>");
		

		sbq.append("</tr>");
		
		sbq.append( " <br><br>");
		 

//		}
		sbq.append("</table>");
		sbq.append( "<br><br>");
		sbq.append("<b>NOTE : User can change the password after the first login, Change Password option is under the swifly Menu.</b> ");
		sbq.append("</body></html>");
		sbq.append( " <br><br>");
		sbq.append("Warm regards,");
		sbq.append("<br>");
		sbq.append("Team swifly");
		sbq.append("<br><br>");
		sbq.append("<img style='width:86px;height:33px;' src="+logoImage+">");
	/*	sbq.append(" Best Regards,");
		sbq.append( " <br><br>");
		sbq.append(" swifly Team.");*/

		return sbq;
	}
	@Override
	public void insertFilesTax(String dbCode, String originalFilename, String filepath) {

		
		try {
			
		
			jdbcTemplate.update(CRMCustomerQueryUtil.INSERT_FILES_TAX, new Object[] {  dbCode,originalFilename, filepath });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	
		
	}

	
	
	
	
	
	@Override
	public void insertFilesGst(String dbCode, String originalFilename, String filepath) {

		
		try {
			
		
			jdbcTemplate.update(CRMCustomerQueryUtil.INSERT_FILES_GST, new Object[] {  dbCode,originalFilename, filepath });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	
		
	}
	
	@Override
public List<CRMCustomer> getCustdtlist() {
List<CRMCustomer> detailslist = new ArrayList<CRMCustomer>();
UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

try {
	if (!"Y".equalsIgnoreCase(userDetails.getIsVendor())) {
		detailslist = jdbcTemplate.query(CRMCustomerQueryUtil.GET_details_list +" order by cm.cust_code desc ",new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
	}else {
		detailslist = jdbcTemplate.query(CRMCustomerQueryUtil.GET_details_list +" and cm.created_by in (select user_id from user_master where   vendor_name in (select agent_code from agent_master where ARRAY[string_to_array(port_agent,',')] && (select ARRAY[string_to_array(port,',')]  from user_master where user_id='"+userDetails.getUserId()+"')))",new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));

	}

	//detailslist = jdbcTemplate.query(CustomerQueryUtil.GET_details_list,new BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));

} catch (Exception e) {
	e.printStackTrace();
}

return detailslist;
}
	
	
	@Override
	public List<CRMCustomer> getCustAlllist() {
		List<CRMCustomer> fulldtllist = new ArrayList<CRMCustomer>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			if (!"Y".equalsIgnoreCase(userDetails.getIsVendor())) {
				fulldtllist = jdbcTemplate.query(CRMCustomerQueryUtil.GET_CUSTOMER +" order by cust_code desc ",new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
			}else {
				fulldtllist = jdbcTemplate.query(CRMCustomerQueryUtil.GET_CUSTOMER +" and c.created_by in (select user_id from user_master where   vendor_name in (select agent_code from agent_master where ARRAY[string_to_array(port_agent,',')] && (select ARRAY[string_to_array(port,',')]  from user_master where user_id='"+userDetails.getUserId()+"')))",new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));

				}

			//fulldtllist = jdbcTemplate.query(CustomerQueryUtil.GET_CUSTOMER,new BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return fulldtllist;
}
	@Override
	public CRMCustomerResultBean searchExcel(CRMCustomer bean) {
		List<CRMCustomer> searchList = new ArrayList<CRMCustomer>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<CRMCustomer> list = new ArrayList<CRMCustomer>();
		List<CRMCustomer> details = new ArrayList<CRMCustomer>();

		CRMCustomerResultBean  rbean = new CRMCustomerResultBean ();
		String whereCond = "";
		
		 try {
			 
			 if(bean.getRegion()==null) {
				 bean.setRegion("");
				 
			 }
			 if(bean.getCountry()==null) {
				 bean.setCountry("");
				 
			 }
			 if(bean.getCustomerLocation()==null) {
				 bean.setCustomerLocation("");
				 
			 }
			 
			 if(bean.getActivecheck()==null) {
				 bean.setActivecheck("");
				 
			 }
			 
			 
			 if( bean.getActivecheck().equals("Active")) {
				 whereCond = " and  a.country_name in (select distinct country_code  from port_master where ( null_or_empty('"+bean.getRegion()+"') or region_code = '"+bean.getRegion()+"')) and (null_or_empty('"+bean.getCountry()+"') or a.country_name = '"+bean.getCountry()+"')"
				 + "  and (null_or_empty('"+bean.getCustomerLocation()+"') or terr_code in (select territory_code from territory where location = '"+bean.getCustomerLocation()+"')) and  active = 'true'";
				}else if ( bean.getActivecheck().equals("Inactive") ) {	
					
					 whereCond = " and  a.country_name in (select distinct country_code  from port_master where ( null_or_empty('"+bean.getRegion()+"') or region_code = '"+bean.getRegion()+"')) and (null_or_empty('"+bean.getCountry()+"') or a.country_name = '"+bean.getCountry()+"')"
					 + "  and (null_or_empty('"+bean.getCustomerLocation()+"') or terr_code in (select territory_code from territory where location = '"+bean.getCustomerLocation()+"')) and  active = 'false'";
				}else {
					
					 whereCond = " and  a.country_name in (select distinct country_code  from port_master where ( null_or_empty('"+bean.getRegion()+"') or region_code = '"+bean.getRegion()+"')) and (null_or_empty('"+bean.getCountry()+"') or a.country_name = '"+bean.getCountry()+"')"
					 + "  and (null_or_empty('"+bean.getCustomerLocation()+"') or terr_code in (select territory_code from territory where location = '"+bean.getCustomerLocation()+"'))";
				}
			 			 
			// whereCond = " and  country_name in (select distinct country_code  from port_master where ( null_or_empty('"+bean.getRegion()+"') or region_code = '"+bean.getRegion()+"')) and (null_or_empty('"+bean.getCountry()+"') or country_name = '"+bean.getCountry()+"')";
				
			 ////System.out.println(whereCond);
			 
				if ("Y".equalsIgnoreCase(userDetails.getIsVendor())) {

					searchList = jdbcTemplate.query(CRMCustomerQueryUtil.Search_List +whereCond+"  and a.created_by in (select user_id from user_master where   ARRAY[string_to_array(vendor_name,',')] &&  (select ARRAY[string_to_array(STRING_AGG(agent_code,','),',')] from agent_master where ARRAY[string_to_array(port_agent,',')] && (select ARRAY[string_to_array(port,',')]  from user_master where user_id='"+userDetails.getUserId()+"')))",new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
					list = jdbcTemplate.query(CRMCustomerQueryUtil.GET_CUSTOMER_EXCEL+whereCond +" and a.created_by in (select user_id from user_master where   ARRAY[string_to_array(vendor_name,',')] &&  (select ARRAY[string_to_array(STRING_AGG(agent_code,','),',')] from agent_master where ARRAY[string_to_array(port_agent,',')] && (select ARRAY[string_to_array(port,',')]  from user_master where user_id='"+userDetails.getUserId()+"')))",new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
					details = jdbcTemplate.query(CRMCustomerQueryUtil.GET_details_list +whereCond+" and a.created_by in (select user_id from user_master where   ARRAY[string_to_array(vendor_name,',')] &&  (select ARRAY[string_to_array(STRING_AGG(agent_code,','),',')] from agent_master where ARRAY[string_to_array(port_agent,',')] && (select ARRAY[string_to_array(port,',')]  from user_master where user_id='"+userDetails.getUserId()+"')))",new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));


				}else {
					searchList = jdbcTemplate.query(CRMCustomerQueryUtil.Search_List +whereCond+" order by cust_code desc ",new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
					list = jdbcTemplate.query(CRMCustomerQueryUtil.GET_CUSTOMER_EXCEL +whereCond+" order by cust_code desc ",new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
					details = jdbcTemplate.query(CRMCustomerQueryUtil.GET_details_list +whereCond+" order by a.cust_code desc ",new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));

				}
				
				rbean.setSearchList(searchList);
				rbean.setHeaderList(list);
				rbean.setDetailList(details);
			 
			 
		 }catch (Exception e) {
		  e.printStackTrace();
			 
		}
		
		return rbean;
	}
	
	
	@Override
	public CRMCustomerResultBean search(CRMcustomerListBean bean) {
		List<CRMcustomerListBean> searchList = new ArrayList<CRMcustomerListBean>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
  
		CRMCustomerResultBean  rbean = new CRMCustomerResultBean ();
		String whereCond = "";
		boolean checkact = false ;
		 try {
				/*
				 * if(bean.getRegion()==null) { bean.setRegion("");
				 * 
				 * } if(bean.getCountry()==null) { bean.setCountry("");
				 * 
				 * } if(bean.getCustomerLocation()==null) { bean.setCustomerLocation("");
				 * 
				 * }
				 * 
				 * if(bean.getActivecheck()==null) { bean.setActivecheck("");
				 * 
				 * }
				 */
			 
			if( bean.getActivecheck().equals("Active") ) {
				whereCond = " and  a.country_name in (select distinct country_code  from port_master where ( null_or_empty('"+bean.getRegion()+"') or region_code = '"+bean.getRegion()+"')) and (null_or_empty('"+bean.getCountry()+"') or a.country_name = '"+bean.getCountry()+"')  " 
						 + "  and (null_or_empty('"+bean.getCustomerLocation()+"') or terr_code in (select territory_code from territory where location = '"+bean.getCustomerLocation()+"')) and  active = 'true'";
				
			}else if ( bean.getActivecheck().equals("Inactive") ) {	
				
				whereCond = " and  a.country_name in (select distinct country_code  from port_master where ( null_or_empty('"+bean.getRegion()+"') or region_code = '"+bean.getRegion()+"')) and (null_or_empty('"+bean.getCountry()+"') or a.country_name = '"+bean.getCountry()+"')  " 
						 + "  and (null_or_empty('"+bean.getCustomerLocation()+"') or terr_code in (select territory_code from territory where location = '"+bean.getCustomerLocation()+"')) and  active = 'false'";
			}else {
				
				whereCond = " and  a.country_name in (select distinct country_code  from port_master where ( null_or_empty('"+bean.getRegion()+"') or region_code = '"+bean.getRegion()+"')) and (null_or_empty('"+bean.getCountry()+"') or a.country_name = '"+bean.getCountry()+"')  " 
						 + "  and (null_or_empty('"+bean.getCustomerLocation()+"') or terr_code in (select territory_code from territory where location = '"+bean.getCustomerLocation()+"'))";
			}
						
			 //System.out.println(whereCond);
			 
				if ("Y".equalsIgnoreCase(userDetails.getIsVendor())) {
					

					searchList = jdbcTemplate.query(CRMCustomerQueryUtil.cust_agent_list, new BeanPropertyRowMapper<CRMcustomerListBean>(CRMcustomerListBean.class), userDetails.getUserId());

					//searchList = jdbcTemplate.query(CustomerQueryUtil.Search_List +whereCond+"  and a.created_by in (select user_id from user_master where   ARRAY[string_to_array(vendor_name,',')] && (select ARRAY[string_to_array(STRING_AGG(agent_code,','),',')] from agent_master where ARRAY[string_to_array(port_agent,',')] && (select ARRAY[string_to_array(port,',')]  from user_master where user_id='"+userDetails.getUserId()+"')))",new BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));
 
 				}else {
					searchList = jdbcTemplate.query(CRMCustomerQueryUtil.Search_List +whereCond+" order by cust_code desc ",new BeanPropertyRowMapper<CRMcustomerListBean>(CRMcustomerListBean.class));
 
				}
				
				rbean.setSearchListNew(searchList);
 			 
		 }catch (Exception e) {
			 e.printStackTrace();
			 
		}
		
		return rbean;
	}
	@Override
	public List<CRMCustomer> getsearchRatequote(CRMCustomer customer) {
		// TODO Auto-generated method stub
		List<CRMCustomer> searchList = new ArrayList<CRMCustomer>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<CRMCustomer> list = new ArrayList<CRMCustomer>();
		List<CRMCustomer> details = new ArrayList<CRMCustomer>();

		CRMCustomerResultBean  rbean = new CRMCustomerResultBean ();
		String whereCond = "";
		
		 try {

			 searchList = jdbcTemplate.query(CRMCustomerQueryUtil.GET_BOOKING_list,
						new Object[] { customer.getCustCode(), customer.getYear(), customer.getMonth()},
						new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
			 
			 
		 }catch (Exception e) {
			 
			 
		}
		
		return searchList;
	}
	
	@Override
	public List<CRMCustomer> getsearchCustomerTransaction(CRMCustomer customer) {
		// TODO Auto-generated method stub
		List<CRMCustomer> searchList = new ArrayList<CRMCustomer>();
	
		 try {

			 searchList = jdbcTemplate.query(CRMCustomerQueryUtil.GET_INVOICE_list,
						new Object[] { customer.getCustCode(), customer.getMonth(), customer.getYear()},
						new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
		 }catch (Exception e) {
			 
			 
		}
		
		return searchList;
	}
	
	@Override
	public List<CRMCustomer> getsearchRateQ(CRMCustomer customer) {
		// TODO Auto-generated method stub
		List<CRMCustomer> searchList = new ArrayList<CRMCustomer>();
	
		 try {

			 searchList = jdbcTemplate.query(CRMCustomerQueryUtil.GET_Quotation_list,
						new Object[] { customer.getCustCode(), customer.getMonth(), customer.getYear()},
						new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
		 }catch (Exception e) {
			 
			 
		}
		
		return searchList;
	}
	
	@Override
	public CRMCustomerResultBean getInvType(String bookingNo) {
		CRMCustomerResultBean  rbean = new CRMCustomerResultBean ();
		try {
			
			String invType = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.get_invType,
					new Object[] {bookingNo},String.class);
			if(!invType.equalsIgnoreCase("")) {
				rbean.setInvoiceType(invType);
				rbean.setSuccess(true);
			}else
			{
				rbean.setSuccess(false);
			}
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return rbean;
	}
	
	@Override
	public CRMCustomerResultBean creditApproved(String userID) {
		CRMCustomerResultBean  rbean = new CRMCustomerResultBean ();
		rbean.setSuccess(false);
		try {
			
			 jdbcTemplate.update(CRMCustomerQueryUtil.updateCreditApprove,userID);
		
			rbean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return rbean;
	}
	
	@Override
	public CRMCustomerResultBean creditReject(String userID) {
		CRMCustomerResultBean  rbean = new CRMCustomerResultBean ();
		rbean.setSuccess(false);
		try {
			
			 jdbcTemplate.update(CRMCustomerQueryUtil.updateCreditReject,userID);
				rbean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return rbean;
	}
	
	@Override
	public List<CRMCustomer> getsearchDetention(CRMCustomer customer) {
		// TODO Auto-generated method stub
		List<CRMCustomer> searchList = new ArrayList<CRMCustomer>();
	
		 try {

			 searchList = jdbcTemplate.query(CRMCustomerQueryUtil.GET_DETENTION_list,
						new Object[] { customer.getCustCode()},
						new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
		 }catch (Exception e) {
			 
			 
		}
		
		return searchList;
	}
	
	@Override
	public List<CRMCustomer> getbookingcancellationlist(CRMCustomer customer) {
		// TODO Auto-generated method stub
		List<CRMCustomer> searchList = new ArrayList<CRMCustomer>();
	
		 try {

			 searchList = jdbcTemplate.query(CRMCustomerQueryUtil.GET_BOOKINGCANCEL_list,
						new Object[] { customer.getCustCode()},
						new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
		 }catch (Exception e) {
			 
			 
		}
		
		return searchList;
	}
	
	
	@Override
	public List<CRMCustomer> getsalescallEntryList(CRMCustomer customer) {
		// TODO Auto-generated method stub
		List<CRMCustomer> salescallEntryList = new ArrayList<CRMCustomer>();
	
		 try {
			 
			 String getUsername = jdbcTemplate.queryForObject(CRMCustomerQueryUtil.GET_customer_Name,
						new Object[] {customer.getCustCode()},String.class);

			 salescallEntryList = jdbcTemplate.query(CRMCustomerQueryUtil.GET_SalesCall_list,
						new Object[] { getUsername},
						new BeanPropertyRowMapper<CRMCustomer>(CRMCustomer.class));
		 }catch (Exception e) {
			 
			 
		}
		
		return salescallEntryList;
	}
	
	
	}