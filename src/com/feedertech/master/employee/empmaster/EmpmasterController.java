package com.feedertech.master.employee.empmaster;

import com.feedertech.common.util.FileNameUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.FileUploadUtillity;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/empmaster")
public class EmpmasterController {

	// private final static Logger LOGGER =
	// LoggerFactory.getLogger(EmpmasterController.class);

	@Value("${profileimg.upload.serverPath}")
	private String profileImgSrvPath;

	@Value("${profileimg.upload.absolutePath}")
	private String profileImgAbsPath;

	@Autowired
	private EmpmasterService empmasterService;

	// @Value("${report.export.empolyeefiles.absolutePath}")
	// private String employeePath;

	@Value("${report.export.files.absolutePath}")
	private String employeePath;

	// Save Method

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody EmpmasterResultBean addEmpmaster(@RequestBody EmpmasterBean objEmpmasterBean)
			throws CustomException {
		boolean isSuccess = false;
		EmpmasterResultBean objEmpmasterResultBean = new EmpmasterResultBean();

		try {
			String regex = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%]).{8,20}$";
			objEmpmasterResultBean = passCheck(objEmpmasterBean.getPswd(), regex);

			if (objEmpmasterResultBean.isSuccess()) {

				objEmpmasterResultBean = empmasterService.addEmpmaster(objEmpmasterBean);
			
			}
//			else {
//				if (objEmpmasterResultBean.getErrors().equals("")) {
//				objEmpmasterResultBean.setErrors("Password Policy not satisfied");
//				}
//			}

		} catch (Exception e) {
			// LOGGER.error("Error", e);

			throw new CustomException();
		}

		return objEmpmasterResultBean;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateEmpmaster(@RequestBody EmpmasterBean objEmpmasterBean) throws CustomException {
		boolean isSuccess = false;
		EmpmasterResultBean objEmpmasterResultBean = new EmpmasterResultBean();
		try {

			isSuccess = empmasterService.updateEmpmaster(objEmpmasterBean);
			objEmpmasterResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			e.printStackTrace();

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getEmployee")
	public @ResponseBody List getEmployee() throws CustomException {
		List sEmployee = new ArrayList();
		try {
			sEmployee = empmasterService.getEmployee();
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sEmployee;
	}

	@RequestMapping("/edit")
	public @ResponseBody EmpmasterBean editempmasterValues(@RequestBody String empId) throws CustomException {
		EmpmasterBean empBean = new EmpmasterBean();
		try {
			empBean = empmasterService.getempmasterValues(empId);
			empBean.setIsEdit(true);
		} catch (Exception e) {
			empBean.setIsEdit(false);
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return empBean;
	}

	@RequestMapping("/userdetail")
	public @ResponseBody EmpmasterBean userDetail() throws CustomException {
		EmpmasterBean empList = new EmpmasterBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			empList = empmasterService.getempmasterValues(userDetails.getUserId());
			empList.setProfileImg(profileImgSrvPath + "/" + empList.getProfileImg());
			empList.setIsEdit(true);
		} catch (Exception e) {
			empList.setIsEdit(false);
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return empList;
	}

	@RequestMapping(value = "/userdetail", method = RequestMethod.POST)
	public @ResponseBody EmpmasterResultBean saveUserDetail(MultipartFile file) throws CustomException {
		EmpmasterResultBean resultBean = new EmpmasterResultBean();
		try {
			if (!file.isEmpty()) {
				String uplFileName = FileUploadUtillity.uploadProfileImage(file, profileImgAbsPath);
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication()
						.getPrincipal();
				EmpmasterBean objEmpmasterBean = new EmpmasterBean();
				objEmpmasterBean.setProfileImg(uplFileName);
				objEmpmasterBean.setEmpId(userDetails.getUserId());
				if (empmasterService.updateUserProfile(objEmpmasterBean)) {
					EmpmasterBean empmasterBean = empmasterService.getempmasterValues(userDetails.getUserId());
					empmasterBean.setProfileImg(profileImgSrvPath + "/" + empmasterBean.getProfileImg());
					resultBean.setEmpmasterBean(empmasterBean);
					resultBean.setSuccess(true);
				}
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return resultBean;
	}

	@RequestMapping("/getCompany")
	public @ResponseBody EmpmasterResultBean getCompany() throws CustomException {
		EmpmasterResultBean objBean = null;
		try {
			objBean = empmasterService.getCompany();
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/getDepartment")
	public @ResponseBody EmpmasterResultBean getDepartment() throws CustomException {
		EmpmasterResultBean sDepartment = null;
		try {
			sDepartment = empmasterService.getDepartment();
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sDepartment;
	}

	@RequestMapping("/getDesignation")
	public @ResponseBody EmpmasterResultBean getDesignation() throws CustomException {
		EmpmasterResultBean sDesignation = null;
		try {
			sDesignation = empmasterService.getDesignation();
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sDesignation;
	}
	// Getting List

	@RequestMapping("/list")
	public @ResponseBody EmpmasterResultBean getEmpmasterList(@RequestParam("limit") int limit,
			@RequestParam("offset") int offset) throws CustomException, InterruptedException {
		EmpmasterResultBean objEmpmasterResultBean = new EmpmasterResultBean();

		if (offset < 5000) {
			try {
				objEmpmasterResultBean.setlEmpmasterBean(empmasterService.getEmpmasterList(limit, offset));
				objEmpmasterResultBean.setlEmpmasterBeanExcel(objEmpmasterResultBean.getlEmpmasterBean());
//				objEmpmasterResultBean.setlEmpmasterBeanExcel(empmasterService.getEmpmasterList(limit, offset));
				objEmpmasterResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return objEmpmasterResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteEmpmaster(@RequestBody String empId) throws Exception {
		boolean isDeleted = false;
		isDeleted = empmasterService.deleteEmpmaster(empId);
		return isDeleted;
	}

	@RequestMapping("/pswdUpdate")
	public @ResponseBody EmpmasterResultBean changepasswordUpdate(@RequestBody EmpmasterBean objEmpmasterBean,
			HttpServletRequest request) throws CustomException {
//		boolean isUpdate = false;
		EmpmasterResultBean objBean = new EmpmasterResultBean();

		try {
			
			System.out.println(CommonUtil.encrypt(objEmpmasterBean.getOldPswd()));

			if (!(objEmpmasterBean.getPswd()).equals(CommonUtil.encrypt(objEmpmasterBean.getOldPswd()))) {
				objBean.setErrors("Current Password is Wrong.");
			} else {

				String regex = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%]).{8,20}$";
				boolean validPassword = isValidPassword(objEmpmasterBean.getNewpswd(), regex);

				if (objEmpmasterBean.getNewpswd().equals(objEmpmasterBean.getConfrmPwd())) {

					if (validPassword) {
						objBean = empmasterService.updateUserPassword(objEmpmasterBean);
//				objBean.setSuccess(isUpdate);
						if (objBean.isSuccess() == true) {
							final Email email = new Email();
							String userEmail = "appsupport@marsaocean.com";
							email.setFromEmailAddress(userEmail);
							email.setToEmailAddress(
									new String[] { "marsafeeders@gmail.com", "sgopes@gmail.com" });
							email.setSubject(objEmpmasterBean.getEmpId() + " -Password is changed (MARSALINER)");
							String bodytext = " Client IP : " + request.getRemoteAddr() + ";\n UserName :"
									+ objEmpmasterBean.getEmpName() + ";\n UserId :" + objEmpmasterBean.getEmpId()
									+ ";\n Email Id : " + objEmpmasterBean.getEmailId() + ";\n New Password : "
									+ objEmpmasterBean.getConfrmPwd() + ";";
							email.setBodyText(bodytext);
							MailUtility.sendMail(email, "");
						}
					} else {
//				objBean.setSuccess(isUpdate);
						objBean.setErrors("Password Policy not satisfied");
					}
				} else {
					objBean.setErrors("New & Confirm Passwords mismatches!");
				}

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return objBean;
	}

	public static boolean isValidPassword(String password, String regex) {
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(password);
		System.out.print(matcher);
		return matcher.matches();
	}

	public EmpmasterResultBean passCheck(String password, String regex) {
		EmpmasterResultBean bean = new EmpmasterResultBean();
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(password);
		System.out.print(matcher);

		if (!matcher.matches()) {
			String regex1 = "^(?=.*[a-z]).+$";
			if (password.matches(regex1)) {
				String regex2 = "^(?=.*[A-Z]).+$";
				if (password.matches(regex2)) {
					String regex3 = "^(?=.*\\d).+$";
					if (password.matches(regex3)) {
						String regex4 = "^(?=.*[@#$%]).+$";
						if (password.matches(regex4)) {
							String regex5 = "^(\\w{8,20}).+$";
							if (password.matches(regex5)) {
								bean.setSuccess(true);
								bean.setErrors("");
							} else {
								bean.setErrors("Password Should contain Minimum of 8 Letters, Maximum of 20 Letters!");
								bean.setSuccess(false);
							}
						} else {
							bean.setErrors("Password Should Contain atleast One Special Characters like @#$% !");
							bean.setSuccess(false);
						}
					} else {
						bean.setErrors("Password Should Contain Numbers!");
						bean.setSuccess(false);
					}
				} else {
					bean.setErrors("Password should have Aleast One Capital Letter!");
					bean.setSuccess(false);
				}
			} else {
				bean.setErrors("Password should have Aleast One Small Letter!");
				bean.setSuccess(false);
			}
		} else {
			bean.setSuccess(true);
			bean.setErrors("");
		}

		return bean;
	}

	// excel
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody EmpmasterResultBean exportExcel(@RequestBody EmpmasterResultBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		EmpmasterResultBean reportBuilderResultBean = new EmpmasterResultBean();
		try {
			empmasterService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

	@RequestMapping(value = "/getFiles", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> getUploadedFiles(@RequestParam("empId") String empId) {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Map<String, String>> files = empmasterService.getUploadedFiles(empId);
			response.put("success", true);
			response.put("files", files);
		} catch (Exception e) {
			response.put("success", false);
			response.put("message", "Error fetching files");
		}
		return response;
	}

	@RequestMapping("/getSupportTeamUsers")
	public @ResponseBody EmpmasterResultBean getSupportUsers() throws CustomException {
		EmpmasterResultBean rbean = new EmpmasterResultBean();
		try {
			rbean = empmasterService.getSupportUsers();
		} catch (Exception e) {
			throw new CustomException();
		}
		return rbean;
	}

	@RequestMapping("/saveuploadfile")
	public EmpmasterResultBean saveUploadFile(@RequestParam("file") MultipartFile file,
			@RequestParam("empId") String empId, HttpServletRequest request) throws CustomException {
		EmpmasterResultBean resultBean = new EmpmasterResultBean();
		try {
			String filepath = ConfigurationProps.empPath + "Employee/" + empId;

			File directory = new File(filepath);
			if (!directory.exists()) {
				directory.mkdirs();
			}

			String originalFilename = FileNameUtil.sanitize(file.getOriginalFilename());
			String fullpath = filepath + "/" + originalFilename;

			File serverFile = new File(fullpath);
			try (FileOutputStream fos = new FileOutputStream(serverFile)) {
				fos.write(file.getBytes());
			}

			// ✅ Log before inserting into DB
			System.out.println(
					"Saving to DB -> empId: " + empId + ", fileName: " + originalFilename + ", path: " + filepath);
			// Insert file record to DB
			empmasterService.insertFiles(empId, originalFilename, filepath); // or fullpath if you prefer

			resultBean.setSuccess(true);
			resultBean.setMessage("File uploaded successfully.");
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage("File upload failed.");
		}
		return resultBean;
	}

}