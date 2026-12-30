package com.feedertech.master.employee.empmaster;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.digitalLibrary.DigitalLibraryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.user.UserMasterDAO;
import com.feedertech.master.vessel.VesselMasterMsgUtil;
import com.google.common.base.Joiner;

@Repository
public class EmpmasterDAOImpl implements EmpmasterDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(EmpmasterDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	UserMasterDAO objUserMasterDAO;
	
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	UserMasterDAO userMasterServiceDAO;
	
	@Value("${report.export.files.absolutePath}")
	private String employeePath;
	
//	@SuppressWarnings("deprecation")
//	@Override
//	public boolean addEmpmaster(EmpmasterBean objEmpmasterBean) throws Exception {
//		int val = 1;
//		String port = "";
//		boolean isSuccess = false;
//		String EmpAutoId = "";
//	System.out.println("heloooooooooooooooooooooooooooooooo");
//		List<String> mulPortVal = objEmpmasterBean.getMulPort();
//		try {
//			Map parameters = new HashMap();
//			EmpAutoId = jdbcTemplate.queryForObject(EmpmasterQueryUtil.getEmpIdAutoIncrementNew, String.class);
//			String empName = objEmpmasterBean.getEmpName().trim().toUpperCase();
//			String doj = objEmpmasterBean.getDoj();
//			DateFormat formatter;
//			formatter = new SimpleDateFormat("dd/MM/yyyy");
//			Date date = formatter.parse(doj);
//			java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());
//          
//			String dob = objEmpmasterBean.getDob();
//			DateFormat formatter1;
//			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
//			Date date1 = formatter1.parse(dob);
//			java.sql.Timestamp timeStampDate1 = new Timestamp(date1.getTime());
//	
//			String pswd = CommonUtil.encrypt(objEmpmasterBean.getPswd());
//
//			String ppf = objEmpmasterBean.getPpf();
//			java.sql.Timestamp timeStampDate2 = null;
//			if(!ppf.equals("")){
//				DateFormat formatter2;
//				formatter2 = new SimpleDateFormat("dd/MM/yyyy");
//				Date date2 = formatter2.parse(ppf);
//				timeStampDate2 = new Timestamp(date2.getTime());
//			}
//			String ppt = objEmpmasterBean.getPpt();
//			java.sql.Timestamp timeStampDate3 = null;
//			if(!ppt.equals("")){
//				DateFormat formatter3;
//				formatter3 = new SimpleDateFormat("dd/MM/yyyy");
//				Date date3 = formatter3.parse(dob);
//				timeStampDate3 = new Timestamp(date3.getTime());
//			}
//			objEmpmasterBean.setEmpId(EmpAutoId);
//			String biMark = objEmpmasterBean.getBiMark();
//			String company = objEmpmasterBean.getCompany();
//			String bldGrp = objEmpmasterBean.getBldGrp();
//			String desgn = objEmpmasterBean.getDsgn();
//			String dept = objEmpmasterBean.getDept();
//			int bPay = objEmpmasterBean.getbPay();
//			String moPay = objEmpmasterBean.getMoPay();
//			String acNo = objEmpmasterBean.getAcNo();
//			String contactNo = objEmpmasterBean.getContactNo();
//			String emailId = objEmpmasterBean.getEmailId();
//			System.out.println("emailId++++++++++=" + emailId);
//			String passNo = objEmpmasterBean.getPassNo();
//			String placeIssue = objEmpmasterBean.getPlaceIssue();
//			String contactAddr = objEmpmasterBean.getContactAddr();
//			String isActive = objEmpmasterBean.getIsActive();
//			isActive = "Y";
//			String accessRight = objEmpmasterBean.getAccessRights();
//			String agent = objEmpmasterBean.getAgent();
//	
//			String LoginFlag = "";
//			if (agent.equals("Y")) {
//				LoginFlag = "A";
//			} else {
//				LoginFlag = "E";
//			}
//			String portStr = Joiner.on(",").join(mulPortVal);			
//			String serviceLoc =  objEmpmasterBean.getServiceLoc();
//			System.out.println("serviceLoc");
//			System.out.println(serviceLoc);	
//			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//			String createdBy = userDetails.getUserId();
//			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.TIMESTAMP, Types.TIMESTAMP, Types.VARCHAR, Types.TIMESTAMP,
//					Types.TIMESTAMP, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR,
//					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
//					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR , Types.VARCHAR};
//			Object[] params = new Object[] { EmpAutoId, empName, timeStampDate, timeStampDate1, pswd, timeStampDate2, timeStampDate3, biMark,
//					company, bldGrp, desgn, dept, bPay, moPay, acNo, contactNo, emailId, passNo, placeIssue, contactAddr, isActive, accessRight,
//					agent, LoginFlag, portStr, createdBy ,serviceLoc};
//
//			val = jdbcTemplate.update(EmpmasterQueryUtil.sAddEmpMaster, params, types);
//			if (val > 0) {
//				DigitalLibraryUtil.saveMenu(jdbcTemplate, EmpAutoId, empName, "User");
//			}
//			if (LoginFlag.equalsIgnoreCase("A")) {
//				insertUserToUser("E698",EmpAutoId);
//			}
//			isSuccess = true;
//			UserLog userLog = userlogDao.userLogForInsert(objEmpmasterBean, EmpAutoId, userDetails.getUserId());
//			auditLogDao.auditLogForInsert(objEmpmasterBean, userLog, null);	
//		} catch (DataAccessException e) {
//			//LOGGER.error("Error in addCostCentre", e);
//			e.printStackTrace();
//		}
//		return isSuccess;
//	}

	
	@SuppressWarnings("deprecation")
	@Override
	public EmpmasterResultBean addEmpmaster(EmpmasterBean objEmpmasterBean) throws Exception
 {
		  EmpmasterResultBean resultBean = new EmpmasterResultBean();
		int val = 1;
		boolean isSuccess = false;
		String EmpAutoId = "";
		List<String> mulPortVal = objEmpmasterBean.getMulPort();

		try {
			EmpAutoId = jdbcTemplate.queryForObject(EmpmasterQueryUtil.getEmpIdAutoIncrementNew, String.class);
			String empName = objEmpmasterBean.getEmpName().trim().toUpperCase();
			DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

			Timestamp timeStampDate = new Timestamp(formatter.parse(objEmpmasterBean.getDoj()).getTime());
			Timestamp timeStampDate1 = new Timestamp(formatter.parse(objEmpmasterBean.getDob()).getTime());
			String pswd = CommonUtil.encrypt(objEmpmasterBean.getPswd());

			// PPF
			Timestamp timeStampDate2 = null;
			if (!objEmpmasterBean.getPpf().equals("")) {
				timeStampDate2 = new Timestamp(formatter.parse(objEmpmasterBean.getPpf()).getTime());
			}

			// PPT
			Timestamp timeStampDate3 = null;
			if (!objEmpmasterBean.getPpt().equals("")) {
				timeStampDate3 = new Timestamp(formatter.parse(objEmpmasterBean.getPpt()).getTime());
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
			String passNo = objEmpmasterBean.getPassNo();
			String placeIssue = objEmpmasterBean.getPlaceIssue();
			String contactAddr = objEmpmasterBean.getContactAddr();
			String isActive = objEmpmasterBean.getIsActive();
			String accessRight = objEmpmasterBean.getAccessRights();
			String agent = objEmpmasterBean.getAgent();
			String loginFlag = agent.equals("Y") ? "A" : "E";
			String portStr = Joiner.on(",").join(mulPortVal);
			String serviceLoc = objEmpmasterBean.getServiceLoc();
			
			Timestamp deactiveDate = null;
			if (objEmpmasterBean.getIsActive().equals("N")) {
			    deactiveDate = Timestamp.valueOf(LocalDateTime.now());
			}
			
			// ✅ New fields
			String assignedSupportUser = objEmpmasterBean.getAssignedSupportUser();
			String fileRemarks = objEmpmasterBean.getFileRemarks();

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();

			int[] types = new int[] {
				    Types.VARCHAR, // emp_id
				    Types.VARCHAR, // emp_name
				    Types.TIMESTAMP, // dt_of_join
				    Types.TIMESTAMP, // dt_of_birth
				    Types.VARCHAR, // password
				    Types.TIMESTAMP, // dt_probation_from
				    Types.TIMESTAMP, // dt_probation_to
				    Types.VARCHAR, // brth_identy
				    Types.VARCHAR, // company_code
				    Types.VARCHAR, // blood_group
				    Types.VARCHAR, // designation
				    Types.VARCHAR, // dept
				    Types.INTEGER, // basic_pay
				    Types.VARCHAR, // payment_mode
				    Types.VARCHAR, // bankacct_no
				    Types.VARCHAR, // contact_no
				    Types.VARCHAR, // email_id
				    Types.VARCHAR, // passport_no
				    Types.VARCHAR, // place_issue
				    Types.VARCHAR, // address
				    Types.VARCHAR, // status
				    Types.VARCHAR, // access_status
				    Types.VARCHAR, // sa_right
				    Types.VARCHAR, // login_flag
				    Types.VARCHAR, // port
				    Types.VARCHAR, // created_by
				    // skip created_dt (current_timestamp)
				    Types.VARCHAR, // service_loc
				    Types.VARCHAR,  // assigned_support_user
				    Types.VARCHAR,  // file_remarks
				    Types.TIMESTAMP, // deactive_dt
				};


//			Object[] params = new Object[] {
//				EmpAutoId, empName, timeStampDate, timeStampDate1, pswd, timeStampDate2, timeStampDate3, biMark, company,
//				bldGrp, desgn, dept, bPay, moPay, acNo, contactNo, emailId, passNo, placeIssue, contactAddr, isActive,
//				accessRight, agent, loginFlag, portStr, createdBy, serviceLoc,
//				// new fields
//				assignedSupportUser, fileRemarks
//			};
			Object[] params = new Object[] {
				    EmpAutoId, empName, timeStampDate, timeStampDate1, pswd, timeStampDate2, timeStampDate3, biMark,
				    company, bldGrp, desgn, dept, bPay, moPay, acNo, contactNo, emailId, passNo, placeIssue,
				    contactAddr, isActive, accessRight, agent, loginFlag, portStr, createdBy,
				    serviceLoc, objEmpmasterBean.getAssignedSupportUser(),fileRemarks,deactiveDate
				};


			val = jdbcTemplate.update(EmpmasterQueryUtil.sAddEmpMaster, params, types);


			if (val > 0) {
				DigitalLibraryUtil.saveMenu(jdbcTemplate, EmpAutoId, empName, "User");
			}
			if (loginFlag.equalsIgnoreCase("A")) {
				insertUserToUser("E698", EmpAutoId);
			}

			 // ✅ success
		    resultBean.setSuccess(true);
		    resultBean.setEmpId(EmpAutoId); // ✅ set generated ID

			UserLog userLog = userlogDao.userLogForInsert(objEmpmasterBean, EmpAutoId, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objEmpmasterBean, userLog, null);

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	@Transactional
	public boolean insertUserToUser(String fromUserId, String toUserId) throws CustomException {
		List<EmpmasterBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(EmpmasterQueryUtil.getCompanyCode, new BeanPropertyRowMapper<>(EmpmasterBean.class));

		for (EmpmasterBean compCode : companyList) {
			int fromCompUserId = getCompanyUserId(compCode.getCompany(), fromUserId);
			if (fromCompUserId != 0) {
				int toCompUserId = insertCompanyUserId(compCode.getCompany(), toUserId);
				if (toCompUserId != 0)
					insertCompanyToCompany(fromCompUserId, toCompUserId);
			}
		}
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
		}
		return true;
	}
	
	@Override
	public int insertCompanyUserId(String companyCode, String userId) throws CustomException {
		int companyUserId = getCompanyUserId(companyCode, userId);
		if (companyUserId == 0) {
			//final String INSERT_SQL = UserMasterQueryUtil.INSERT_COMPANY_USER_ID;
			final String finalUserId = userId;
			final String finalCompanyCode = companyCode;
			companyUserId = jdbcTemplate.queryForInt(EmpmasterQueryUtil.INSERT_COMPANY_USER_ID,finalUserId,finalCompanyCode,0);
			//KeyHolder keyHolder = new GeneratedKeyHolder();
			/*jdbcTemplate.update(new PreparedStatementCreator() {
				@Override
				public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
					PreparedStatement ps = connection.prepareStatement(INSERT_SQL, new String[] { "company_user_id" });
					ps.setString(1, finalUserId);
					ps.setString(2, finalCompanyCode);
					ps.setInt(3, 0);
					return ps;
				}
			}, keyHolder);
			companyUserId = Integer.parseInt(String.valueOf(keyHolder.getKey()));*/
		}
		return companyUserId;
	}

	@Override
	public int getCompanyUserId(String companyCode, String userId) throws CustomException {
		String companyUserId="";
		List<Map<String, Object>> rows = jdbcTemplate
				.queryForList(EmpmasterQueryUtil.GET_COMPANY_USER_ID, new Object[] { companyCode, userId });
		for (Map<String, Object> row : rows) {
			companyUserId = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("COMPANY_USER_ID")));
		}
		companyUserId = companyUserId.equals("") ? "0" : companyUserId;
		return Integer.parseInt(companyUserId );
	}

	@Override
	public void insertCompanyToCompany(int fromCompUserId, int toCompUserId) throws CustomException {
		try {
			jdbcTemplate.update(EmpmasterQueryUtil.INSERT_COMPANY_TO_COMPANY, new Object[] { toCompUserId, fromCompUserId });
		} catch (Exception e) {
			//LOGGER.error("Error in getVesselMasterList", e);
		}
	}
	
/*	public String getOrConditions(String src) {
		String result = null;
		String[] splitted = (src != null) ? src.split(",") : null;
		if (splitted != null && splitted.length > 0) {
			for (int i = 0; i < splitted.length; i++) {				
				result += splitted[i];
	
			}
		}
		return result;
	}*/
	
	//edit cotrrrwdsd
	@Override
	public EmpmasterBean getempmasterValues(String empId) throws CustomException {
		EmpmasterBean objBean = new EmpmasterBean();
		
		
		try {
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { empId };
			Map row = jdbcTemplate.queryForMap(EmpmasterQueryUtil.sEditempMaster, params, types);
			
			objBean.setServiceLoc((String) row.get("serviceLoc"));
			objBean.setEmpId((String) row.get("empId"));
			objBean.setEmpName((String) row.get("empName"));
			objBean.setDoj((String) row.get("doj"));
			objBean.setPswd((String) row.get("pswd"));
			objBean.setContactAddr((String) row.get("contactAddr"));
			objBean.setBiMark((String) row.get("biMark"));
			objBean.setCompany((String) row.get("company"));
			objBean.setBldGrp((String) row.get("bldGrp"));
			objBean.setDsgn((String) row.get("dsgn"));
			objBean.setDept((String) row.get("dept"));
			objBean.setbPay(((BigDecimal) row.get("bPay")).intValue());
			objBean.setMoPay((String) row.get("moPay"));
			objBean.setAcNo((String) row.get("acNo"));
			objBean.setContactNo((String) row.get("contactNo"));
			objBean.setEmailId((String) row.get("emailId"));
			objBean.setPassNo((String) row.get("passNo"));
			objBean.setPlaceIssue((String) row.get("placeIssue"));
			objBean.setIsActive((String) row.get("isActive"));
			objBean.setAgent((String) row.get("agent"));
			objBean.setAssignedSupportUser((String) row.get("assignedSupportUser"));
			objBean.setFileRemarks((String) row.get("fileRemarks"));
			objBean.setAccessRights((String) row.get("accessRights"));
			objBean.setLeaveDate((String) row.get("leaveDate"));
			objBean.setConfDate((String) row.get("confDate"));
			objBean.setDob((String) row.get("dob"));
			objBean.setPpf((String) row.get("ppf"));
			objBean.setPpt((String) row.get("ppt"));
			objBean.setProfileImg(StringUtils.trimToEmpty((String) row.get("profileImg")));
			objBean.setCreatedDate((String) row.get("createdOn"));
			objBean.setDeactiveDate((String) row.get("deactiveDate"));
			String portsList = (String) row.get("port");
			if (StringUtils.isNotBlank(portsList)) {
				String arrass[] = portsList.split(",");
				List alresult = new ArrayList();
				for (int i = 0; i < arrass.length; i++) {
					alresult.add(arrass[i]);
				}
				objBean.setMulPort(alresult);
			}
			
			String serviceLoc = (String) row.get("serviceLoc");
			if (StringUtils.isNotBlank(serviceLoc)) {
				String arrass[] = serviceLoc.split(",");
				List alresult = new ArrayList();
				for (int i = 0; i < arrass.length; i++) {
					alresult.add(arrass[i]);
				}
				objBean.setLserviceLoc(alresult);
			}
			
			objBean.setIsEdit(true);
			// Add this before return objBean;
			String fileQuery = "SELECT file_name, file_path FROM employee_uploaded_files WHERE emp_id = ?";
			List<Map<String, Object>> fileList = jdbcTemplate.queryForList(fileQuery, empId);

			List<Map<String, String>> uploadedFiles = new ArrayList<>();

			for (Map<String, Object> fileRow : fileList) {
			    Map<String, String> fileMap = new HashMap<>();
			    fileMap.put("fileName", (String) fileRow.get("file_name"));
			    fileMap.put("filePath", (String) fileRow.get("file_path"));
			    fileMap.put("empId", empId);
			    uploadedFiles.add(fileMap);
			}

			objBean.setUploadedFiles(uploadedFiles);  // ✅ Set the files to bean

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getList", e);
			throw new CustomException(VesselMasterMsgUtil.ERROR_ADD);
		}
		return objBean;
	}

	@Override
	public List<EmpmasterBean> getEmpmasterList(int limit, int offset) throws CustomException {
		try {
			List<EmpmasterBean> lEmpmasterBean = jdbcTemplate.query(EmpmasterQueryUtil.sGetEmpmasterValues, new BeanPropertyRowMapper<>(
					EmpmasterBean.class));
			return lEmpmasterBean;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public EmpmasterResultBean getCompany() {
		EmpmasterResultBean resultBean = new EmpmasterResultBean();
		List<EmpmasterBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(EmpmasterQueryUtil.sCompanyDropDown, new BeanPropertyRowMapper<>(EmpmasterBean.class));
			resultBean.setCompanyList(companyList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public EmpmasterResultBean getDepartment() {
		EmpmasterResultBean resultBean = new EmpmasterResultBean();
		List<EmpmasterBean> departmentList = new ArrayList<>();
		try {
			departmentList = jdbcTemplate
					.query(EmpmasterQueryUtil.sDepartmentDropDown, new BeanPropertyRowMapper<>(EmpmasterBean.class));
			resultBean.setDepartmentList(departmentList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public EmpmasterResultBean getDesignation() {
		EmpmasterResultBean resultBean = new EmpmasterResultBean();
		List<EmpmasterBean> designationList = new ArrayList<>();
		try {
			designationList = jdbcTemplate.query(EmpmasterQueryUtil.sDesignationDropDown, new BeanPropertyRowMapper<>(
					EmpmasterBean.class));
			resultBean.setDesignationList(designationList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public List getEmployee() {
		List lEmployee = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EmpmasterQueryUtil.sEmployeeDropDown);

			for (Map row : rows) {
				EmpmasterBean bean = new EmpmasterBean();
				bean.setEmpName((String) row.get("emp_name"));
				lEmployee.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getService", e);
		}
		return lEmployee;
	}

	@Override
	public boolean deleteEmpmaster(String empId) throws CustomException {
		boolean isDeleted = false;
		int val = 1;
		EmpmasterBean objPortMaster = getempvalues(empId);
		try {
			val = jdbcTemplate.update(EmpmasterQueryUtil.sDeleteEmpMaster, empId);
			if (val > 0) {
				objUserMasterDAO.deleteFormPropertyBeanListByUser(empId);
			}

			isDeleted = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(objPortMaster, empId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(objPortMaster, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_DELETE);
		}

		return isDeleted;
	}

	@Override
	public boolean updateUserProfile(EmpmasterBean objEmpmasterBean) throws CustomException {

		boolean issucces = false;
		int value = 1;
		try {
			value = jdbcTemplate.update(EmpmasterQueryUtil.SUpadateEmpmasterProfileImg, new Object[] { objEmpmasterBean.getProfileImg(),
					objEmpmasterBean.getEmpId() });

			if (value != 0) {
				issucces = true;
			}
		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public boolean updateEmpmaster(EmpmasterBean objEmpmasterBean) throws CustomException {

	    boolean issuccess = false;
	    int value = 1;
	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	    List<String> mulPortVal = objEmpmasterBean.getMulPort();

	    try {
	        String empId = objEmpmasterBean.getEmpId();
	        String empName = objEmpmasterBean.getEmpName().trim().toUpperCase();
	        DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

	        Timestamp timeStampDate = new Timestamp(formatter.parse(objEmpmasterBean.getDoj()).getTime());
	        Timestamp timeStampDate1 = new Timestamp(formatter.parse(objEmpmasterBean.getDob()).getTime());

	        // No encryption here
	        String pswd = objEmpmasterBean.getPswd();

	        // PPF
	        Timestamp timeStampDate2 = null;
	        if (objEmpmasterBean.getPpf() != null && !objEmpmasterBean.getPpf().isEmpty()) {
	            timeStampDate2 = new Timestamp(formatter.parse(objEmpmasterBean.getPpf()).getTime());
	        }

	        // PPT
	        Timestamp timeStampDate3 = null;
	        if (objEmpmasterBean.getPpt() != null && !objEmpmasterBean.getPpt().isEmpty()) {
	            timeStampDate3 = new Timestamp(formatter.parse(objEmpmasterBean.getPpt()).getTime());
	        }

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
	        String passNo = objEmpmasterBean.getPassNo();
	        String placeIssue = objEmpmasterBean.getPlaceIssue();
	        String contactAddr = objEmpmasterBean.getContactAddr();
	        String isActive = objEmpmasterBean.getIsActive();
	        String accessRight = objEmpmasterBean.getAccessRights();
	        String agent = objEmpmasterBean.getAgent();
	        String modifiedBy = userDetails.getUserId();
	        String confDate = objEmpmasterBean.getConfDate();
	        String serviceLoc = objEmpmasterBean.getServiceLoc();
	    	String assignedSupportUser = objEmpmasterBean.getAssignedSupportUser();
			String fileRemarks = objEmpmasterBean.getFileRemarks();

	        Timestamp timeStampDate4 = null;
	        Timestamp timeStampDate5 = null;

	        if (confDate != null && !confDate.isEmpty()) {
	            timeStampDate4 = new Timestamp(formatter.parse(confDate).getTime());
	        }

	        String leaveDate = objEmpmasterBean.getLeaveDate();
	        if (leaveDate != null && !leaveDate.isEmpty()) {
	            timeStampDate5 = new Timestamp(formatter.parse(leaveDate).getTime());
	        }

	        String portStr = "";
	        if (mulPortVal != null && !mulPortVal.isEmpty()) {
	            portStr = Joiner.on(",").join(mulPortVal);
	        }

	        String loginFlag = agent.equals("Y") ? "A" : "E";

	        Timestamp deactiveDate = null;
	        if (objEmpmasterBean.getIsActive().equals("N")) {
	            deactiveDate = Timestamp.valueOf(LocalDateTime.now());
	        }
	        
	        EmpmasterBean oldempmasterbean = getempmasterValues(empId);

	        int[] types = new int[] {
	            Types.VARCHAR, // emp_name
	            Types.TIMESTAMP, // dt_of_join
	            Types.TIMESTAMP, // dt_of_birth
	            Types.TIMESTAMP, // dt_probation_from
	            Types.TIMESTAMP, // dt_probation_to
	            Types.VARCHAR, // brth_identy
	            Types.VARCHAR, // company_code
	            Types.VARCHAR, // blood_group
	            Types.VARCHAR, // designation
	            Types.VARCHAR, // dept
	            Types.INTEGER, // basic_pay
	            Types.VARCHAR, // payment_mode
	            Types.VARCHAR, // bankacct_no
	            Types.VARCHAR, // contact_no
	            Types.VARCHAR, // email_id
	            Types.VARCHAR, // passport_no
	            Types.VARCHAR, // place_issue
	            Types.VARCHAR, // address
	            Types.VARCHAR, // status
	            Types.VARCHAR, // access_status
	            Types.VARCHAR, // sa_right
	            Types.VARCHAR, // modified_by
	            Types.TIMESTAMP, // dt_confirmation
	            Types.TIMESTAMP, // dt_left
	            Types.VARCHAR, // login_flag
	            Types.VARCHAR, // port
	            Types.VARCHAR, // service_loc
	            Types.VARCHAR, // assigned_support_user
	            Types.VARCHAR, // file_remarks
	            Types.TIMESTAMP, // deactive_dt
	            Types.VARCHAR  // emp_id (for WHERE clause)
	        };
	        
	        int[] types1 = new int[] {
		            Types.VARCHAR, // emp_name
		            Types.TIMESTAMP, // dt_of_join
		            Types.TIMESTAMP, // dt_of_birth
		            Types.TIMESTAMP, // dt_probation_from
		            Types.TIMESTAMP, // dt_probation_to
		            Types.VARCHAR, // brth_identy
		            Types.VARCHAR, // company_code
		            Types.VARCHAR, // blood_group
		            Types.VARCHAR, // designation
		            Types.VARCHAR, // dept
		            Types.INTEGER, // basic_pay
		            Types.VARCHAR, // payment_mode
		            Types.VARCHAR, // bankacct_no
		            Types.VARCHAR, // contact_no
		            Types.VARCHAR, // email_id
		            Types.VARCHAR, // passport_no
		            Types.VARCHAR, // place_issue
		            Types.VARCHAR, // address
		            Types.VARCHAR, // status
		            Types.VARCHAR, // access_status
		            Types.VARCHAR, // sa_right
		            Types.VARCHAR, // modified_by
		            Types.TIMESTAMP, // dt_confirmation
		            Types.TIMESTAMP, // dt_left
		            Types.VARCHAR, // login_flag
		            Types.VARCHAR, // port
		            Types.VARCHAR, // service_loc
		            Types.VARCHAR, // assigned_support_user
		            Types.VARCHAR, // file_remarks
		            Types.VARCHAR  // emp_id (for WHERE clause)
		        };
	        
	        Boolean activeStatus = jdbcTemplate.queryForObject(EmpmasterQueryUtil.getStatus, new Object[]{empId}, Boolean.class);

	        if (objEmpmasterBean.getIsActive().equals("N") && activeStatus) {
	        Object[] params = new Object[] {
	            empName, timeStampDate, timeStampDate1, timeStampDate2, timeStampDate3, biMark, company, bldGrp, desgn,
	            dept, bPay, moPay, acNo, contactNo, emailId, passNo, placeIssue, contactAddr, isActive,
	            accessRight, agent, modifiedBy, timeStampDate4, timeStampDate5, loginFlag, portStr, serviceLoc,
	            assignedSupportUser, fileRemarks,deactiveDate, empId
	        };
	        
	        value = jdbcTemplate.update(EmpmasterQueryUtil.SUpadateEmpmaster, params, types);

	        }else {
	        	if(!activeStatus && objEmpmasterBean.getIsActive().equals("Y")) {
	        		Object[] params = new Object[] {
	        	            empName, timeStampDate, timeStampDate1, timeStampDate2, timeStampDate3, biMark, company, bldGrp, desgn,
	        	            dept, bPay, moPay, acNo, contactNo, emailId, passNo, placeIssue, contactAddr, isActive,
	        	            accessRight, agent, modifiedBy, timeStampDate4, timeStampDate5, loginFlag, portStr, serviceLoc,
	        	            assignedSupportUser, fileRemarks,deactiveDate, empId
	        	        };
	        	        
	        	        value = jdbcTemplate.update(EmpmasterQueryUtil.SUpadateEmpmaster, params, types);
	        	}else {
	        		Object[] params = new Object[] {
		    	            empName, timeStampDate, timeStampDate1, timeStampDate2, timeStampDate3, biMark, company, bldGrp, desgn,
		    	            dept, bPay, moPay, acNo, contactNo, emailId, passNo, placeIssue, contactAddr, isActive,
		    	            accessRight, agent, modifiedBy, timeStampDate4, timeStampDate5, loginFlag, portStr, serviceLoc,
		    	            assignedSupportUser, fileRemarks, empId
		    	        };
		    	        
		    	        value = jdbcTemplate.update(EmpmasterQueryUtil.SUpadateEmpmaster1, params, types1);
	        	}
	        }

	        if (value > 0) {
	            DigitalLibraryUtil.updateMenu(jdbcTemplate, empId, empName, "User");
	        }

	        if (value > 0) {
	            UserLog userLog = userlogDao.userLogForUpdate(oldempmasterbean, objEmpmasterBean, empId, userDetails.getUserId());
	            auditLogDao.auditLogForUpdate(oldempmasterbean, objEmpmasterBean, userLog, null);
	            issuccess = true;
	        }

	    } catch (Exception ae) {
	        throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
	    }

	    return issuccess;
	}


	@Override
	public EmpmasterResultBean updateUserPassword(EmpmasterBean objEmpmasterBean) throws CustomException {
		EmpmasterResultBean resultBean = new EmpmasterResultBean();
		resultBean.setSuccess(false);
		int value = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			UserDetail user = userMasterServiceDAO.loadUserByUsername(userDetails.getEmail().toUpperCase());
			if (!(user.getPassword()).equals(CommonUtil.encrypt(objEmpmasterBean.getConfrmPwd()))) {
				String pswd = CommonUtil.encrypt(objEmpmasterBean.getConfrmPwd());
				String oldpswd = jdbcTemplate.queryForObject(EmpmasterQueryUtil.getOldpswrd, String.class,objEmpmasterBean.getEmpId());

				EmpmasterBean1 old = new EmpmasterBean1();
				old.setPswd(oldpswd);
				old.setEmpId(objEmpmasterBean.getEmpId());
				
				EmpmasterBean2 newone = new EmpmasterBean2();
				newone.setPswd(pswd);
				newone.setEmpId(objEmpmasterBean.getEmpId());
				
				
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] params = new Object[] { pswd, objEmpmasterBean.getEmpId(), objEmpmasterBean.getEmpId() };

				value = jdbcTemplate.update(EmpmasterQueryUtil.SUpadatePassword, params, types);
				if (value > 0) {
					objEmpmasterBean.setPswd(pswd);
					UserLog userLog = userlogDao.userLogForUpdate(old, newone, objEmpmasterBean.getEmpId(), userDetails.getUserId());
					auditLogDao.auditLogForUpdate(old, newone, userLog, null);
					
					resultBean.setSuccess(true);
				} else {
					resultBean.setSuccess(false);
					resultBean.setErrors("Please try Later!");
				}
			} else {
				resultBean.setErrors("New Password Should be Diff. from Old Password!");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	public EmpmasterBean getempvalues(String objPortMasterId) throws CustomException {
		try {
			EmpmasterBean obj = jdbcTemplate.queryForObject(EmpmasterQueryUtil.sGetEmpmasterValuesaudit, new Object[] { objPortMasterId },
					new BeanPropertyRowMapper<>(EmpmasterBean.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}
	
	@Override
	public void insertFiles(String empId, String fileName, String filePath) {
	    try {
	    	
	    	String sql = "INSERT INTO employee_uploaded_files (emp_id, file_name, file_path) VALUES (?, ?, ?)";
	        
	    	int rows = jdbcTemplate.update(sql, empId, fileName, filePath);
	    	
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public EmpmasterResultBean getSupportUsers() throws Exception {
	    EmpmasterResultBean resultBean = new EmpmasterResultBean();
	    List<EmpmasterBean> supportUserList = new ArrayList<>();

	    try {
	        supportUserList = jdbcTemplate.query(
	            EmpmasterQueryUtil.sSupportUserDropDown,
	            new BeanPropertyRowMapper<>(EmpmasterBean.class)
	        );
	        resultBean.setSupportTeamUserList(supportUserList);
	        if(resultBean.getSupportTeamUserList().size() > 0) {
	        resultBean.setMessage("success");
	        resultBean.setSuccess(true);
	        } else {
		        resultBean.setSuccess(false);
	        }
	    } catch (Exception e) {
	    	e.printStackTrace();
	        resultBean.setMessage("failure");
	    }

	    return resultBean;
	}


	@Override
	public List<Map<String, String>> getUploadedFiles(String empId) throws Exception {
	    List<Map<String, String>> fileList = new ArrayList<>();

	    String sql = EmpmasterQueryUtil.GET_EMPLOYEE_FILES;
	    List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, new Object[] { empId });

	    for (Map<String, Object> row : rows) {
	        Map<String, String> fileMap = new HashMap<>();
	        fileMap.put("fileName", (String) row.get("file_name"));
	        fileMap.put("filePath", (String) row.get("file_path"));
	        fileMap.put("empId", empId);
	        fileList.add(fileMap);
	    }

	    return fileList;
	}

}