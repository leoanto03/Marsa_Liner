package com.feedertech.common.auditlog;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserMasterService;

@RestController
@RequestMapping(value = "app/userlog")
public class UserLogController {

	@Autowired
	private UserLogService userLogService;

	@Autowired
	private UserMasterService userMasterService;

	@RequestMapping(value = "/list")
	public UserLogResultBean getUserLogList(@RequestBody UserLog userLog) throws CustomException {
		UserLogResultBean userLogResultBean = new UserLogResultBean();

		userLogResultBean.setUserLogList(userLogService.getUserLogList(userLog));
		userLogResultBean.setSuccess(true);
 
		return userLogResultBean;

	}

	@RequestMapping(value = "/employeelist")
	public UserLogResultBean getEmployeeList() throws CustomException {
		UserLogResultBean auditLogResultBean = new UserLogResultBean();
		try {
			/*auditLogResultBean.setEmployeeList(userMasterService.getUserList());
			auditLogResultBean.setFormCodeList(userLogService.getFormCodeList());
			auditLogResultBean.setTableNameList(userLogService.getTableNameList());*/
			
			auditLogResultBean = userLogService.getDropdownList();
			
			auditLogResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return auditLogResultBean;

	}
	
	//User IP Log List
	
		@RequestMapping(value = "/userlist")
		public UserLogResultBean getUserIPLogList(@RequestBody UserLog userLog) throws CustomException {
			UserLogResultBean userLogResultBean = new UserLogResultBean();

			userLogResultBean.setUserIPLogList(userLogService.getUserIPLogList(userLog));
			userLogResultBean.setSuccess(true);

			return userLogResultBean;

		}
		
		
		// excel
		@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
		public @ResponseBody UserLog exportExcel(@RequestBody UserLog userLog, HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
			UserLog userLogResultBean = new UserLog();
			try {
				userLogService.excelExport(userLog, ConfigurationProps.exportFilesPath, null);
				userLogResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return userLogResultBean;
		}
		
		@RequestMapping(value = "/vslVoyUserLogList", method = RequestMethod.POST)
	    public @ResponseBody UserLogResultBean getVslVoyUserLogList(@RequestBody UserLog userLog) throws CustomException  {
	        UserLogResultBean userLogResultBean = new UserLogResultBean();
	            // Service execution passing the parsed requestData properties
	            userLogResultBean.setUserLogList(userLogService.getVslVoyUserLogList(userLog));
	            userLogResultBean.setSuccess(true);
	        
	        return userLogResultBean;
	    }
}
// excel}

