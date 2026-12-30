package com.feedertech.finance.transaction.jvaccounts.jvType;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "app/jvType")
public class JvTypeController {
	
	@Autowired
	JvTypeService objJvTypeService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public JvTypeResultBean getJVTypeList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		JvTypeResultBean objJvTypeResultBean = new JvTypeResultBean();
		objJvTypeResultBean.setlJvTypeList(objJvTypeService.getJVTypeList());
		objJvTypeResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F0350", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objJvTypeResultBean;
	}
	
	@RequestMapping("/jvTypeDefnlist")
	public JvTypeResultBean getJVTypenDefnList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		JvTypeResultBean objJvTypeResultBean = new JvTypeResultBean();
		objJvTypeResultBean.setlJvTypeDefnList(objJvTypeService.getJVTypenDefnList());
		objJvTypeResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F0404", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objJvTypeResultBean;
	}

	@RequestMapping("/getJVPartnerList")
	public @ResponseBody List<JvTypeBean> getJVPartnerList() throws CustomException {
		List<JvTypeBean> lList = null;
		try {
			lList = objJvTypeService.getJVPartnerList();

		} catch (Exception e) {
			throw new CustomException();
		}
		return lList;
	}
	@RequestMapping("/getJVTypeNameList")
	public @ResponseBody List<JvTypeBean> getJVTypeNameList() throws CustomException {
		List<JvTypeBean> lList = null;
		try {
			lList = objJvTypeService.getJVTypeNameList();

		} catch (Exception e) {
			throw new CustomException();
		}
		return lList;
	}
	
	

	@RequestMapping("/save")
	public @ResponseBody JvTypeResultBean saveJvType(@RequestBody JvTypeBean objJvTypeBean) throws CustomException {
		JvTypeResultBean objJvTypeResultBean = new JvTypeResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = objJvTypeService.saveJvType(objJvTypeBean);
			objJvTypeResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objJvTypeResultBean;
	}
	@RequestMapping("/savejvTypeDefn")
	public @ResponseBody JvTypeResultBean savejvTypeDefn(@RequestBody JvTypeBean objJvTypeBean) throws CustomException {
		JvTypeResultBean objJvTypeResultBean = new JvTypeResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = objJvTypeService.savejvTypeDefn(objJvTypeBean);
			objJvTypeResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objJvTypeResultBean;
	}
	
	@RequestMapping("/update")
	public @ResponseBody JvTypeResultBean updateJvType(@RequestBody JvTypeBean objJvTypeBean) throws CustomException {
		JvTypeResultBean objJvTypeResultBean = new JvTypeResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = objJvTypeService.updateJvType(objJvTypeBean);
			objJvTypeResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objJvTypeResultBean;
	}

	@RequestMapping("/updatejvTypeDefn")
	public @ResponseBody JvTypeResultBean updatejvTypeDefn(@RequestBody JvTypeBean objJvTypeBean) throws CustomException {
		JvTypeResultBean objJvTypeResultBean = new JvTypeResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = objJvTypeService.updatejvTypeDefn(objJvTypeBean);
			objJvTypeResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objJvTypeResultBean;
	}
	
	@RequestMapping("/getJvTypeEdit")
	public @ResponseBody JvTypeBean getJvTypeEditList(@RequestParam("jvTypeCode") String jvTypeCode) throws CustomException {
		JvTypeBean objJvTypeBean= new JvTypeBean();
		try {
			objJvTypeBean = objJvTypeService.getJvTypeEditList(jvTypeCode);

		} catch (DataAccessException e) {
			throw new CustomException();
		}
		return objJvTypeBean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody JvTypeResultBean deleteJvType(@RequestParam("jvTypeCode") String jvTypeCode) throws CustomException {
		JvTypeResultBean objJvTypeResultBean = new JvTypeResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = objJvTypeService.deleteJvType(jvTypeCode);
			if(isSuccess)
				objJvTypeResultBean.setSuccess(isSuccess);
			else
				objJvTypeResultBean.setSuccess(isSuccess);
		} catch (DataAccessException e) {
			throw new CustomException();
		}
		return objJvTypeResultBean;
	}
	@RequestMapping("/deleteJvTypeDefn")
	public @ResponseBody JvTypeResultBean deleteJvTypeDefn(@RequestParam("jvTypeDefnCode") String jvTypeDefnCode) throws CustomException {
		JvTypeResultBean objJvTypeResultBean = new JvTypeResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = objJvTypeService.deleteJvTypeDefn(jvTypeDefnCode);
			System.out.println("isSuccess:::jvtype::::::"+isSuccess);
			if(isSuccess)
				objJvTypeResultBean.setSuccess(isSuccess);
			else
				objJvTypeResultBean.setSuccess(isSuccess);
		} catch (DataAccessException e) {
			throw new CustomException();
		}
		return objJvTypeResultBean;
	}
	
	@RequestMapping("/getJvTypeDefnEdit")
	public @ResponseBody JvTypeBean getJvTypeDefnEditList(@RequestBody String jvTypeDefnCode) throws CustomException {
		JvTypeBean objJvTypeBean= new JvTypeBean();
		try {
			objJvTypeBean = objJvTypeService.getJvTypeDefnEditList(jvTypeDefnCode);

		} catch (DataAccessException e) {
			throw new CustomException();
		}
		return objJvTypeBean;
	}
}
