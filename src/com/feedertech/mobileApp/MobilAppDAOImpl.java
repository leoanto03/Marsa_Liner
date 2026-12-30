package com.feedertech.mobileApp;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationQueryUtil;
import com.feedertech.master.digitalLibrary.DigitalLibraryUtil;
import com.feedertech.master.employee.empmaster.EmpmasterBean;
import com.feedertech.master.employee.empmaster.EmpmasterQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.user.UserMasterDAO;
import com.google.common.base.Joiner;
import com.google.common.base.Optional;

@Repository
public class MobilAppDAOImpl implements MobileAppDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	UserMasterDAO userMasterServiceDAO;

	@Override
	public MobileAppResultBean registerEmployee(MobLoginBean userLogin) throws Exception{
		MobileAppResultBean resultBean = new MobileAppResultBean();
		try {

			long employeeCount = jdbcTemplate.queryForLong(MobileAppQueryUtil.CHECK_EMPLOYEE_COUNT, userLogin.getUserId().trim());
			if (employeeCount > 0) {
				long empDeviceCount = jdbcTemplate.queryForLong(MobileAppQueryUtil.CHECK_EMPLOYEE_DEVICE_COUNT, userLogin.getUserId().trim());
				if (empDeviceCount == 0) {
					jdbcTemplate.update(MobileAppQueryUtil.INSERT_EMPLOYEE_DEVICE, userLogin.getUserId().trim(), userLogin.getDeviceId().trim());
				} else {
					jdbcTemplate.update(MobileAppQueryUtil.UPDATE_EMPLOYEE_DEVICE, userLogin.getDeviceId().trim(), userLogin.getUserId().trim());
				}
				resultBean.setEmpName(jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_EMP_NAME,new Object[]{userLogin.getUserId().trim()},String.class));
				resultBean.setSuccess(true);
				resultBean.setMessage("Registered Successfully");
			} else {
				resultBean.setSuccess(false);
				resultBean.setMessage("Invalid Employee Id");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public MobileAppResultBean getCustomerList() {
		MobileAppResultBean resultBean = new MobileAppResultBean();
		List<SelectivityBean> customerList = new ArrayList<>();
		try {
			customerList = jdbcTemplate.query(MobileAppQueryUtil.customerList, new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setCustomerList(customerList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
 
	@Override
	public MobileAppResultBean getCustomerDetails(String customerCode) throws EmptyResultDataAccessException {
		customerCode=checkData(customerCode);
		MobileAppResultBean resultBean = new MobileAppResultBean();
		MobileAppBean customerDetails = new MobileAppBean();
		List<PortPayerBean> payerList = new ArrayList<>();
		List<PortISOPayerBean> payerListISO=new ArrayList<>();
		int totalTues = 0, quotationCount = 0;
		String shortName = "", lastInvoiceDate = "", mostActive = "",mostActivePortIso="", address = "", name = "",category="";
		int currentOutStanding=0,totalInvoiceAmount=0,rank=0;
		try {
			try{
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(MobileAppQueryUtil.GET_CASHBANK_AMOUNT_COST, new Object[] {customerCode});

				for (Map row : rows) {
					customerDetails.setLastRemittanceDate(checkData(String.valueOf(row.get("lastRemittanceDate"))));
					customerDetails.setLastRemittanceUSDAmount(checkData(String.valueOf(row.get("lastRemittanceUSDAmount"))));
					customerDetails.setLastRemittanceAmount(checkData(String.valueOf(row.get("lastRemittanceAmount"))));
				 
				}
		
			}catch (EmptyResultDataAccessException em) {
				em.printStackTrace();
			}
			try {
				shortName = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_SHORT_NAME, new Object[] { customerCode }, String.class);
			} catch (EmptyResultDataAccessException em) {	em.printStackTrace();}
			try {
				lastInvoiceDate = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_LAST_INVOICE_DATE, new Object[] { customerCode }, String.class);
			} catch (EmptyResultDataAccessException em) {	em.printStackTrace();}
			try {
				totalTues = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_TOTAL_TEUS_OF_YEAR, new Object[] { customerCode },Integer.class);
			} catch (EmptyResultDataAccessException em) {	em.printStackTrace();}
			try {
				mostActive = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_MOST_ACTIVE_PORT_PAIR,new Object[] { customerCode }, String.class);
			} catch (EmptyResultDataAccessException em) {	em.printStackTrace();}
			try {
				mostActivePortIso = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_MOST_ACTIVE_PORT_ISO_PAIR,new Object[] { customerCode }, String.class);
			} catch (EmptyResultDataAccessException em) {	em.printStackTrace();}
			try {
				quotationCount = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_QUOTATION_COUNT, new Object[] { customerCode }, Integer.class);
			} catch (NullPointerException em) {	em.printStackTrace();}
			try {
				address = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_ADDRESS, new Object[] { customerCode }, String.class);
			} catch (EmptyResultDataAccessException em) {}try{
				name = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_NAME, new Object[] { customerCode }, String.class);
			}catch(EmptyResultDataAccessException em){	em.printStackTrace();}
			try {
				category = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_CATEGORY, new Object[] { customerCode }, String.class);
			} catch (EmptyResultDataAccessException em) {	em.printStackTrace();}
			try{
				  Calendar cal = Calendar.getInstance();
				    cal.setTime(new Date());
				    int week = cal.get(Calendar.WEEK_OF_YEAR);
				    int year = cal.get(Calendar.YEAR);

			currentOutStanding = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_CURRENT_OUTSTANDING, new Object[] {year ,week,customerCode}, Integer.class);
			totalInvoiceAmount=jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_TOT_INVOICE_AMOUNT, new Object[]{customerCode},Integer.class);
			if(totalInvoiceAmount >0 && currentOutStanding >0)
				rank=totalInvoiceAmount/currentOutStanding;
			}catch(NullPointerException em){	em.printStackTrace();}
			
			 
			rank=0;
			totalTues=0;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MobileAppQueryUtil.GET_TEUS_RANK, new Object[] {customerCode});

			for (Map row : rows) {
				rank=Integer.parseInt(checkData(String.valueOf(row.get("rankteus"))));
				totalTues=Integer.parseInt(checkData(String.valueOf(row.get("TEUS"))));
				 
			 
			}
				
			customerDetails.setShortName(shortName);
			customerDetails.setLastInvoicedDate(lastInvoiceDate);
			customerDetails.setTotalTues(totalTues);
			customerDetails.setMostActivePortPair(mostActive);
			customerDetails.setMostActivePortIsoPair(mostActivePortIso);
			customerDetails.setName(name);
			customerDetails.setRank(rank);
			customerDetails.setCurrentOutStanding(currentOutStanding);
			customerDetails.setCategory(category);
			if (quotationCount > 0) {
				customerDetails.setValidQuotation("Yes");
			} else {
				customerDetails.setValidQuotation("No");
			}
			customerDetails.setAddress(address);
			payerList = jdbcTemplate.query(MobileAppQueryUtil.GET_PAYER_LIST, new Object[] { customerCode },
					new BeanPropertyRowMapper<>(PortPayerBean.class));
			payerListISO = jdbcTemplate.query(MobileAppQueryUtil.GET_PAYER_ISO_LIST, new Object[] { customerCode },
					new BeanPropertyRowMapper<>(PortISOPayerBean.class));
			resultBean.setCustomerDetails(customerDetails);
			resultBean.setListOfPayers(payerList);
			resultBean.setListOfPayersISO(payerListISO);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	public String checkData(String value) {
		try {
			value = value == null || value.isEmpty() || value.equals("null") ? "" : value.trim();
		} catch (Exception e) {
			value = "";
		}

		return value;
	}
	public double checkIntData(String value) {
		double v=0;
		try {
			v = value == null || value.isEmpty() || value.equals("null") ? 0 : Double.parseDouble(value);
		} catch (Exception e) {
			v = 0;
		}

		return v;
	}
	@Override
	public boolean signUp(EmpmasterBean objEmpmasterBean) {
		int val = 1;
		String port = "";
		boolean isSuccess = false;
		String EmpAutoId = "";
	System.out.println("heloooooooooooooooooooooooooooooooo");
		List<String> mulPortVal = objEmpmasterBean.getMulPort();
		try {
			Map parameters = new HashMap();
			EmpAutoId = jdbcTemplate.queryForObject(EmpmasterQueryUtil.getEmpIdAutoIncrement, String.class);
			String empName = objEmpmasterBean.getEmpName().trim().toUpperCase();
			String doj = objEmpmasterBean.getDoj();
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(doj);
			java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());
          
			String dob = objEmpmasterBean.getDob();
			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter1.parse(dob);
			java.sql.Timestamp timeStampDate1 = new Timestamp(date1.getTime());
	
			String pswd = CommonUtil.encrypt(objEmpmasterBean.getPswd());

			String ppf = objEmpmasterBean.getPpf();
			java.sql.Timestamp timeStampDate2 = null;
			if(!ppf.equals("")){
				DateFormat formatter2;
				formatter2 = new SimpleDateFormat("dd/MM/yyyy");
				Date date2 = formatter2.parse(ppf);
				timeStampDate2 = new Timestamp(date2.getTime());
			}
			String ppt = objEmpmasterBean.getPpt();
			java.sql.Timestamp timeStampDate3 = null;
			if(!ppt.equals("")){
				DateFormat formatter3;
				formatter3 = new SimpleDateFormat("dd/MM/yyyy");
				Date date3 = formatter3.parse(dob);
				timeStampDate3 = new Timestamp(date3.getTime());
			}
			objEmpmasterBean.setEmpId(EmpAutoId);
			String biMark = objEmpmasterBean.getBiMark();
			String company = objEmpmasterBean.getCompany();
			String bldGrp = objEmpmasterBean.getBldGrp();
			String desgn = objEmpmasterBean.getDsgn();
			String dept = objEmpmasterBean.getDept();
			int bPay = objEmpmasterBean.getbPay();
			String moPay = objEmpmasterBean.getMoPay();
			String acNo = objEmpmasterBean.getAcNo();
			String contactNo = objEmpmasterBean.getContactNo();
			String emailId = objEmpmasterBean.getEmailId();
			System.out.println("emailId++++++++++=" + emailId);
			String passNo = objEmpmasterBean.getPassNo();
			String placeIssue = objEmpmasterBean.getPlaceIssue();
			String contactAddr = objEmpmasterBean.getContactAddr();
			String isActive = objEmpmasterBean.getIsActive();
			String accessRight = objEmpmasterBean.getAccessRights();
			String agent = objEmpmasterBean.getAgent();
	
			String LoginFlag = "";
			if (agent.equals("Y")) {
				LoginFlag = "A";
			} else {
				LoginFlag = "E";
			}
			String portStr = Joiner.on(",").join(mulPortVal);			
			String serviceLoc =  objEmpmasterBean.getServiceLoc();
			System.out.println("serviceLoc");
			System.out.println(serviceLoc);	
			//UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = "Mobile";
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.TIMESTAMP, Types.TIMESTAMP, Types.VARCHAR, Types.TIMESTAMP,
					Types.TIMESTAMP, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR , Types.VARCHAR};
			Object[] params = new Object[] { EmpAutoId, empName, timeStampDate, timeStampDate1, pswd, timeStampDate2, timeStampDate3, biMark,
					company, bldGrp, desgn, dept, bPay, moPay, acNo, contactNo, emailId, passNo, placeIssue, contactAddr, isActive, accessRight,
					agent, LoginFlag, portStr, createdBy ,serviceLoc};

			val = jdbcTemplate.update(EmpmasterQueryUtil.sAddEmpMaster, params, types);
			if (val > 0) {
				DigitalLibraryUtil.saveMenu(jdbcTemplate, EmpAutoId, empName, "User");
			}
			isSuccess = true;
			/*UserLog userLog = userlogDao.userLogForInsert(objEmpmasterBean, EmpAutoId, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objEmpmasterBean, userLog, null);	*/
		} catch(Exception e){
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	@Override
	public MobileAppResultBean appleRegister(EmpmasterBean objEmpmasterBean) {
		int val = 1;
		String EmpAutoId = "";
		MobileAppResultBean rsBean = new MobileAppResultBean();
		rsBean.setSuccess(false);
		if(objEmpmasterBean.getCompany().equalsIgnoreCase("") || objEmpmasterBean.getCompany().equalsIgnoreCase(null)) {
			objEmpmasterBean.setCompany("C0001");
		}
		try {
			EmpAutoId = jdbcTemplate.queryForObject(EmpmasterQueryUtil.getEmpIdAutoIncrementNew, String.class);
			String empName = objEmpmasterBean.getEmpName().trim().toUpperCase();
			String pswd = CommonUtil.encrypt(objEmpmasterBean.getPswd());
			objEmpmasterBean.setEmpId(EmpAutoId);
			String contactNo = objEmpmasterBean.getContactNo();
			String emailId = objEmpmasterBean.getEmailId();
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR,   Types.VARCHAR,   Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR  };
			Object[] params = new Object[] { EmpAutoId, empName,   pswd,  objEmpmasterBean.getCompany(),objEmpmasterBean.getDept() ,contactNo, emailId, objEmpmasterBean.getProfileImg()};
			val = jdbcTemplate.update(MobileAppQueryUtil.sAddEmpMaster, params, types);
			if (val > 0) {
				DigitalLibraryUtil.saveMenu(jdbcTemplate, EmpAutoId, empName, "User");
			}
			rsBean.setSuccess(true);
		} catch(Exception e){
			e.printStackTrace();
		}
		return rsBean;
	}
	
	@Override
	public MobileAppResultBean getPortToPortChart(String pol, String pod, String customerCode) {
		MobileAppResultBean resultBean=new MobileAppResultBean();
		PortChartBean portChartBean = new PortChartBean();
		String currentRate="";String currentRateCustomer="",avgRate="",currentjvRate="";
		try{
			if(customerCode != null && !customerCode.isEmpty() && 
					pol != null && !pol.isEmpty() && pod != null && !pod.isEmpty()){
			
				List<Map<String, Object>> minRow = jdbcTemplate.queryForList(MobileAppQueryUtil.GET_MIN_RATE,pol,pod);
				
				List<Map<String, Object>> maxRow = jdbcTemplate.queryForList(MobileAppQueryUtil.GET_MAX_RATE,pol,pod);
				for(Map<String, Object> row:minRow){
					if(row.get("rate") != null)
						portChartBean.setMinRate(row.get("rate").toString());
					if(row.get("MLO_SHORT_NAME") != null)
						portChartBean.setMinRateCustomer(row.get("MLO_SHORT_NAME").toString());
				}
				for(Map<String, Object> row:maxRow){
					if(row.get("rate") != null)
						portChartBean.setMaxRate(row.get("rate").toString());
					if(row.get("MLO_SHORT_NAME") != null)
						portChartBean.setMaxRateCustomer(row.get("MLO_SHORT_NAME").toString());
				}
			try {
				currentRate = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_CURRENT_RATE,new Object[]{customerCode,pol,pod}, String.class);
				currentRateCustomer=jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_SHORT_NAME,new Object[]{customerCode},String.class);
				avgRate=jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_AVG_RATE,new Object[]{pol,pod},String.class);
				currentjvRate = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_CURRENT_JV_RATE,new Object[]{customerCode,pol,pod}, String.class);
			} catch (EmptyResultDataAccessException em) {}
			
			portChartBean.setCurrentRate(currentRate);
			portChartBean.setCurrentRateCustomer(currentRateCustomer);
			portChartBean.setAvgRate(avgRate);
			portChartBean.setCurrentJvRate(currentjvRate);
			resultBean.setPortChartBean(portChartBean);
			
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return resultBean;
	}

	@Override
	public MobileAppResultBean getPortList() {
		MobileAppResultBean resultBean=new MobileAppResultBean();
		List<SelectivityBean> portList=new ArrayList<>();
		try{
			portList = jdbcTemplate.query(MobileAppQueryUtil.GET_PORT_LIST,new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setPortList(portList);
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public boolean checkRegisteredEmp(String deviceId) {
		boolean result=false;
		try{
			int empDeviceCount = jdbcTemplate.queryForInt(MobileAppQueryUtil.CHECK_DEVICE_COUNT, deviceId);
			if(empDeviceCount>0)
				result=true;
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public boolean logout(String deviceId) {
		boolean result=false;
		try{
			jdbcTemplate.update(MobileAppQueryUtil.DELETE_EMP_DEVICE,deviceId);
			result=true;
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<CommentsBean> getCommentList(String customerCode) {
		List<CommentsBean> commentList=new ArrayList<>();
		try{
			commentList=jdbcTemplate.query(MobileAppQueryUtil.SELECT_CUST_COMMENTS,new Object[]{customerCode},new BeanPropertyRowMapper<>(CommentsBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return commentList;
	}

	@Override
	public MobileAppResultBean saveComment(String customerCode, String deviceId, String comment,String followUpDate,String assignedTo,String personmet) {
		MobileAppResultBean result=new MobileAppResultBean(); String empId="";String empName="";
		try{
			if(!CommonUtil.returnEmptyForNull(customerCode).isEmpty() && !CommonUtil.returnEmptyForNull(deviceId).isEmpty() &&
					!CommonUtil.returnEmptyForNull(followUpDate).isEmpty()){
				try{
					String getmloCommId = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_MLOCOMMID, new Object[] { "MC" }, String.class);
				empId=jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_EMP_ID,new Object[]{deviceId},String.class);
				jdbcTemplate.update(MobileAppQueryUtil.INSERT_CUST_COMMENTS,getmloCommId,customerCode,empId,comment,followUpDate,assignedTo,personmet);
				if(assignedTo == null || assignedTo.isEmpty()){
					assignedTo=empId;	
				}
				String mloCommId=jdbcTemplate.queryForObject(MobileAppQueryUtil.SELECT_MAX_MLO_COMM_ID,String.class);
				
				jdbcTemplate.update(MobileAppQueryUtil.INSERT_MLO_COMM_NOTIFICATION,mloCommId,followUpDate,"0",assignedTo,empId);
				result.setSuccess(true);
				result.setMessage("Comment Saved Successfully.");
				}catch(EmptyResultDataAccessException em){
					result.setMessage("Employee not registered.");
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public MobileAppResultBean getPortIsoList() {
		MobileAppResultBean resultBean=new MobileAppResultBean();
		List<SelectivityBean> portIsoList=new ArrayList<>();
		try{
			portIsoList = jdbcTemplate.query(MobileAppQueryUtil.GET_PORT_ISO_CODE_LIST,new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setPortIsoList(portIsoList);
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public List<CompleteListBean> getCustomerListForAll() {
		List<CompleteListBean> customerList=new ArrayList<>();
		try {
			customerList = jdbcTemplate.query(MobileAppQueryUtil.customerList, new BeanPropertyRowMapper<>(CompleteListBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return customerList;
	}

	@Override
	public MobileAppResultBean getPortToPortISOChart(String polIsoCode, String podIsoCode, String customerCode) {
		MobileAppResultBean resultBean=new MobileAppResultBean();
		PortChartBean portIsoChartBean = new PortChartBean();
		String currentRate="";String currentRateCustomer="",avgRate="",currentJvRate="";
		try{
			if(customerCode != null && !customerCode.isEmpty() && 
					polIsoCode != null && !polIsoCode.isEmpty() && podIsoCode != null && !podIsoCode.isEmpty()){
			
				List<Map<String, Object>> minRow = jdbcTemplate.queryForList(MobileAppQueryUtil.GET_MIN_RATE_BY_ISO,polIsoCode,podIsoCode);
				
				List<Map<String, Object>> maxRow = jdbcTemplate.queryForList(MobileAppQueryUtil.GET_MAX_RATE_BY_ISO,polIsoCode,podIsoCode);
				for(Map<String, Object> row:minRow){
					if(row.get("rate") != null)
						portIsoChartBean.setMinRate(row.get("rate").toString());
					if(row.get("MLO_SHORT_NAME") != null)
						portIsoChartBean.setMinRateCustomer(row.get("MLO_SHORT_NAME").toString());
				}
				for(Map<String, Object> row:maxRow){
					if(row.get("rate") != null)
						portIsoChartBean.setMaxRate(row.get("rate").toString());
					if(row.get("MLO_SHORT_NAME") != null)
						portIsoChartBean.setMaxRateCustomer(row.get("MLO_SHORT_NAME").toString());
				}
			try {
				currentRate = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_CURRENT_RATE_BY_ISO,new Object[]{customerCode,polIsoCode,podIsoCode}, String.class);
				currentRateCustomer=jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_SHORT_NAME,new Object[]{customerCode},String.class);
				avgRate=jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_AVG_BY_RATE,new Object[]{polIsoCode,podIsoCode},String.class);
				currentJvRate = jdbcTemplate.queryForObject(MobileAppQueryUtil.GET_CURRENT_JV_RATE_BY_ISO,new Object[]{customerCode,polIsoCode,podIsoCode}, String.class);

				
			} catch (EmptyResultDataAccessException em) {}
			
			portIsoChartBean.setCurrentRate(currentRate);
			portIsoChartBean.setCurrentRateCustomer(currentRateCustomer);
			portIsoChartBean.setAvgRate(avgRate);
			portIsoChartBean.setCurrentJvRate(currentJvRate);	
			resultBean.setPortIsoChartBean(portIsoChartBean);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return resultBean;
	}

	@Override
	public List<SelectivityBean> getEmpList() {
		List<SelectivityBean> empList=new ArrayList<>();
		try{
			empList=jdbcTemplate.query(MobileAppQueryUtil.SELECT_EMP_LIST,new BeanPropertyRowMapper<>(SelectivityBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return empList;
	}

	@Override
	public List<NotificationBean> getNotificationDtl(String empId) {
		List<NotificationBean> notificationList=new ArrayList<>();
		try{
			notificationList=jdbcTemplate.query(MobileAppQueryUtil.SELECT_MLO_COMM_NOTIFICATION,new Object[]{empId},new BeanPropertyRowMapper<>(NotificationBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return notificationList;
	}

	@Override
	public MobileAppResultBean updateNotification(String empId,String mloCommId) {
		MobileAppResultBean mobileAppResultBean=new MobileAppResultBean();
		try{
			if(!CommonUtil.returnEmptyForNull(mloCommId).isEmpty()){
			if(mloCommId.indexOf(",") != -1){
				String ids[]=mloCommId.split(",");
				for(String id:ids){
					jdbcTemplate.update(MobileAppQueryUtil.UPDATE_MLO_COMM_NOTIFICATION,empId,empId,id);
				}
			}else{
				jdbcTemplate.update(MobileAppQueryUtil.UPDATE_MLO_COMM_NOTIFICATION,empId,empId,mloCommId);
			}
			mobileAppResultBean.setSuccess(true);
			mobileAppResultBean.setMessage("Notification Updated.");
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return mobileAppResultBean;
	}
	
	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR(String userId) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			int count = jdbcTemplate.queryForInt(MobileAppQueryUtil.CHECK_IS_AGENT, userId);
			if(count > 0){
				lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_PAYER_BASED_ON_AGENT,new Object[]{userId},
						new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			}else{
				if (!"E437".equals(userId) && !"E285".equals(userId)) {
					lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS_PAYER_ONLY,
							new BeanPropertyRowMapper<>(CommonUtilityBean.class));
				} else {
					lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS_CUSTOMER_ONLY,
							new BeanPropertyRowMapper<>(CommonUtilityBean.class));
				}
			}
			

		} catch (DataAccessException e) {
			
		}
		return lCommonUtilityBean;
	}
	@Override
	public CustomMasterBean getCustomCommDetail(String mloCode,String validfrom,String validtill) {
		CustomMasterBean customMaster = new CustomMasterBean();
		String wherecondition="";
		if(!CommonUtil.checkEmptyString(mloCode).isEmpty()){
			wherecondition= wherecondition+" AND customId ='"+mloCode+"'";
		}
		if(!CommonUtil.checkEmptyString(validfrom).isEmpty() && !validfrom.equals("undefined")){
			wherecondition= wherecondition+" AND MLO_MEET_CALL_DATE::date>=to_date('"+validfrom+"','dd/mm/YYYY')";
		}
		if(!CommonUtil.checkEmptyString(validtill).isEmpty() && !validtill.equals("undefined")){
			wherecondition= wherecondition+" AND MLO_MEET_CALL_DATE::date<=to_date('"+validtill+"','dd/mm/YYYY')";
		}
		wherecondition= wherecondition+" order by customCommId Desc";
		List<MobileCustCommDetail> customerMasterCommDetails = jdbcTemplate.query(MobileAppQueryUtil.SELECT_CUSTOMER_COMM_DETAIL+wherecondition,new Object[]{},  new BeanPropertyRowMapper<>(MobileCustCommDetail.class));
		customMaster.setMobileCustCommDetail(customerMasterCommDetails);
	 
		return customMaster;
	}

	@Override
	public List<PaymentInformationBean> getPaymentInformationList() {
		
		  List<PaymentInformationBean> finalList = new ArrayList<>();
			
			System.out.println("show full list");
			//UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String sCompanyId = "C0001";
			String sLocation = getLocation(sCompanyId);
			String sLocationCode = sLocation.substring(0, 2);
			String sIndexCode = "";
			//String userId = userDetails.getUserId();
			String formId = "F0257";
			String GET_PAYMENT_INFO_LIST_COMPANY = "";
			 Optional<String> companyCodes = Optional.fromNullable(jdbcTemplate.queryForObject(MobileAppQueryUtil.COMPANY_CODE, new Object[] { formId }, String.class));
			 System.out.println("companyCodes " + companyCodes);
			//new add

			try {
				 GET_PAYMENT_INFO_LIST_COMPANY =	" select * from(select distinct PAY_ORDER_NO as PaymentInformationNo ,vps.CREATED_DT as PaymentInformationDate, "
							+ " vendor_code as supplierCode, VENDOR_NAME SupplierName,vps.CREATED_DT as CreatedDate,vps.APPROVED_BY as approvedBy,vps.rejected_by as rejectedBy,case when vps.rejected_by is not null then 'Rejected' when vps.APPROVED_BY is null and vps.rejected_by is null then 'Pending'    else 'Approved' end as statusName,"
							+ "vps.COMPANY_CODE companyCode,COMPANY_NAME companyName,(select sum(pay_amountusd)  from payment_order where payment_order_no=po.payment_order_no) AS totalTC,(select sum(pay_amount)  from payment_order where payment_order_no=po.payment_order_no) as totalBC from view_payment_info_search vps"
							+ " left join payment_order po on po.payment_order_no = vps.pay_order_no where vps.company_code IN ("+ companyCodes.get()+") and PAY_ORDER_NO NOT IN (SELECT SETOFF_NO FROM SETOFF) and vps.APPROVED_BY is null) as temp1 where statusname = 'Pending' ORDER BY PaymentInformationNo desc";
				 System.out.println("company list" + GET_PAYMENT_INFO_LIST_COMPANY);
				if (companyCodes != null && !"".equals(companyCodes)) {
					Optional<List<PaymentInformationBean>>	alPaymentInformationList = Optional.fromNullable(jdbcTemplate.query(GET_PAYMENT_INFO_LIST_COMPANY, new BeanPropertyRowMapper<>(PaymentInformationBean.class)));
					/*alPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PAYMENT_INFO_LIST_COMPANY, new Object[] { companyCodes },
							new BeanPropertyRowMapper<PaymentInformationBean>(PaymentInformationBean.class));*/
					if (alPaymentInformationList.isPresent()) {
						
						for(PaymentInformationBean poBean : alPaymentInformationList.get()){
							
							List<PaymentInformationBean> outStanding = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PAYMENT_ORDER_HDR_OUT, new Object[] {poBean.getSupplierCode(),poBean.getCompanyCode()},
									new BeanPropertyRowMapper<>(PaymentInformationBean.class));
							
							if(outStanding.get(0).getOutAcct().equalsIgnoreCase("ADVANCE TO SUPPLIERS")){
								poBean.setAdvanceSupplier(outStanding.get(0).getOutAmount());
							}
							
							if(outStanding.get(1).getOutAcct().equalsIgnoreCase("AGENTS-COLLECTIONS ACCOUNT")){
								poBean.setAgentCollection(outStanding.get(1).getOutAmount());
							}
							
							if(outStanding.get(2).getOutAcct().equalsIgnoreCase("TRADE CREDITORS")){
								poBean.setTradeCreditors(outStanding.get(2).getOutAmount());
							}
							
							finalList.add(poBean);
						}
					}
				} else {
					if ("DU".equals(sLocationCode)) {
						sIndexCode = "POR%";
					} else if (!"DU".equals(sLocationCode)) {
						sIndexCode = sLocationCode + "POR%";
					}
					Optional<List<PaymentInformationBean>> alPaymentInformationList = Optional.fromNullable(jdbcTemplate.query(PaymentInformationQueryUtil.GET_PAYMENT_INFO_LIST_LOCATION,
							new Object[] { sIndexCode }, new BeanPropertyRowMapper<>(PaymentInformationBean.class)));
					if (alPaymentInformationList.isPresent()) {
						
						for(PaymentInformationBean poBean : alPaymentInformationList.get()){
							
							List<PaymentInformationBean> outStanding = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PAYMENT_ORDER_HDR_OUT, new Object[] {poBean.getSupplierCode(),poBean.getCompanyCode()},
									new BeanPropertyRowMapper<>(PaymentInformationBean.class));
							
							if(outStanding.get(0).getOutAcct().equalsIgnoreCase("ADVANCE TO SUPPLIERS")){
								poBean.setAdvanceSupplier(outStanding.get(0).getOutAmount());
							}
							
							if(outStanding.get(1).getOutAcct().equalsIgnoreCase("AGENTS-COLLECTIONS ACCOUNT")){
								poBean.setAgentCollection(outStanding.get(1).getOutAmount());
							}
							
							if(outStanding.get(2).getOutAcct().equalsIgnoreCase("TRADE CREDITORS")){
								poBean.setTradeCreditors(outStanding.get(2).getOutAmount());
							}
							
							finalList.add(poBean);
						}
						
					}
				}
				;

			} catch (DataAccessException e) {
				e.printStackTrace();
			}
			return finalList;
		}
	
	
	private String getLocation(String sCompanyId) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PaymentInformationQueryUtil.GET_LOCATION, new Object[] { sCompanyId });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}
	
	@Override
	public boolean approvePaymentOrder(List<String> alApprovedList, List<String> alPendingList, String userId) {
		boolean isSuccess = false;
		int i = 0;
		try {
			for (String sPaymentOrderNo : alApprovedList) {
				i = jdbcTemplate.update(PaymentInformationQueryUtil.APPROVE_PAYMENT_ORDER, new Object[] { userId, sPaymentOrderNo });
			}

			for (String sPaymentOrderNo : alPendingList) {
				i = jdbcTemplate.update(PaymentInformationQueryUtil.REJECT_PAYMENT_ORDER, new Object[] { userId, sPaymentOrderNo });
			}
			
			if (i > 0)
				isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	@Override
	public List<DisbursementInvoiceBean> getDisbursemenrInvoiceList() {
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		try {
			 lDisbursementInvoiceList = jdbcTemplate.query(MobileAppQueryUtil.GET_DISBURSEMENT_INVOICE_LIST,
					new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lDisbursementInvoiceList;

	}
	
	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvHdrDraftList(String formCode, String userName) throws CustomException {
		// TODO Auto-generated method stub
		List<PurchaseInvoiceListBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		UserDetail userDetails = null;
		try {
			
			userDetails = userMasterServiceDAO.loadUserByUsername(userName.toUpperCase());
			String userId = userDetails.getUserId();
			rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPurchaseInvoiceHdrList_draft, new Object[] { formCode, userId });
			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceBean = new PurchaseInvoiceListBean();
				objPurchaseInvoiceBean.setPurchaseDraftNo((String) row.get("purchaseDraftNo"));
				objPurchaseInvoiceBean.setDraftMode((String) row.get("draftMode"));
				objPurchaseInvoiceBean.setPuchaseInvoiceDate((String) row.get("puchaseInvoiceDate"));
				objPurchaseInvoiceBean.setPurchaseOrderNo((String) row.get("purchaseNo"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplier"));
				objPurchaseInvoiceBean.setUrIsDelete((String) row.get("urIsDelete"));
				objPurchaseInvoiceBean.setUrIsEdit((String) row.get("urIsEdit"));
				objPurchaseInvoiceBean.setUrIsPrint((String) row.get("urIsPrint"));
				objPurchaseInvoiceBean.setUrIsView((String) row.get("urIsView"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplierName"));
				objPurchaseInvoiceBean.setBcTotal(((BigDecimal) row.get("bcAmount")).doubleValue());
				objPurchaseInvoiceBean.setTcTotal(((BigDecimal) row.get("tcAmount")).doubleValue());
				objPurchaseInvoiceBean.setPartyInvoiceNo((String) row.get("partyInvoiceNo"));
				objPurchaseInvoiceBean.setPartyInvoiceDate((String) row.get("partyInvoiceDate"));
				objPurchaseInvoiceBean.setCompany((String) row.get("company"));
				objPurchaseInvoiceBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				objPurchaseInvoiceBean.setDescription((String) row.get("description"));
				objPurchaseInvoiceBean.setDueDate((String) row.get("dueDate"));
				objPurchaseInvoiceBean.setCreatedBy((String) row.get("createdBy"));
				objPurchaseInvoiceBean.setLoginCompany(userDetails.getCompanyCode());
				objPurchaseInvoiceBean.setLoginId(userDetails.getUserId());
				purInvLstListBean.add(objPurchaseInvoiceBean);
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return purInvLstListBean;
	}

	@Override
	public EmpmasterBean getExtraDetEmp(String empId) {
		EmpmasterBean data = new EmpmasterBean();
		try {
			data = jdbcTemplate.queryForObject(MobileAppQueryUtil.getExtraDetEmp , new Object[] {empId},
					new BeanPropertyRowMapper<>(EmpmasterBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return data;
	}

}
