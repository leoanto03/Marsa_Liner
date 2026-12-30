package com.feedertech.master.employee.staffmaster;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/staffmaster")
public class StaffmasterController {
	
	@Autowired
	private StaffmasterService StaffmasterService;

	@RequestMapping("/list")
	public @ResponseBody StaffmasterResultBean getList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		StaffmasterResultBean ResultBean = new StaffmasterResultBean();

		if (offset < 5000) {
			try {
				ResultBean.setListBean(StaffmasterService.getList(limit, offset));
				ResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return ResultBean;
	}
	
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public @ResponseBody boolean save(@RequestBody StaffmasterBean bean) throws CustomException {
		boolean isSuccess = false;
		StaffmasterResultBean resultBean = new StaffmasterResultBean();
		try {

			isSuccess = StaffmasterService.save(bean);
			
			resultBean.setSuccess(isSuccess);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}
	
	@RequestMapping(value = "/update")
	public @ResponseBody boolean update(@RequestBody StaffmasterBean Bean) throws CustomException {
		boolean isSuccess = false;
		StaffmasterResultBean resultBean = new StaffmasterResultBean();
		try {

			isSuccess = StaffmasterService.update(Bean);
			resultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}
	
	@RequestMapping(value = "/delete")
	public @ResponseBody boolean delete(@RequestParam("companyCode") String companyCode) throws CustomException {
		boolean isDeleted = false;
		try {
			isDeleted = StaffmasterService.delete(companyCode);
			isDeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isDeleted;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody StaffmasterBean edit(@RequestBody String rowId) throws CustomException {
		StaffmasterBean bean = new StaffmasterBean();
		try {
			bean = StaffmasterService.edit(rowId);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping(value = "/companycode")
	public @ResponseBody StaffmasterResultBean getList() {
		StaffmasterResultBean ResultBean = new StaffmasterResultBean();
		try {
			ResultBean.setCompanyCode(StaffmasterService.getcompanyCode());			
			
		} catch (Exception e) { // TODO Auto-generated catch
			e.printStackTrace();
		}
		return ResultBean;
	}
	
	@RequestMapping("/getDepartment")
	public @ResponseBody StaffmasterResultBean getDepartment() throws CustomException {
		StaffmasterResultBean sDepartment = null;
		try {
			sDepartment = StaffmasterService.getDepartment();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sDepartment;
	}

	@RequestMapping("/getDesignation")
	public @ResponseBody StaffmasterResultBean getDesignation() throws CustomException {
		StaffmasterResultBean sDesignation = null;
		try {
			sDesignation = StaffmasterService.getDesignation();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sDesignation;
	}
}
