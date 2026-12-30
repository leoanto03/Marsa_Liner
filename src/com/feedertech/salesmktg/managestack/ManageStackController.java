package com.feedertech.salesmktg.managestack;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/managestack")
public class ManageStackController {
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(ManageStackController.class);
	
	@Autowired
	ManageStackService ManageStackService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody ManageStackResultBean  list() throws CustomException {

		ManageStackResultBean ResultBean;
		 
		try {

			ResultBean = new ManageStackResultBean();

			ResultBean.setList(ManageStackService.getList());

		} catch (Exception e) {
			
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3551", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return ResultBean;

	}

	
	@RequestMapping("/save")
	public @ResponseBody Object save(@RequestBody ManageStackBean  bean) throws CustomException {

		ManageStackResultBean ResultBean;
		Object isSuccess;
		try {

			ResultBean = new ManageStackResultBean();

			isSuccess = ManageStackService.save(bean);

		} catch (Exception e) {
			
			throw new CustomException();
		}

		return isSuccess;

	}
	
	@RequestMapping("/delete")
	public @ResponseBody int delete(@RequestBody String rowid) throws Exception {
		int isDeleted =0;
		try{
			isDeleted = ManageStackService.delete(rowid);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return isDeleted;
	}
	
	@RequestMapping("/checkStackname")
	public @ResponseBody int checkItemName(@RequestParam("checkStackname") String checkStackname) throws CustomException {
		int category;

		try {
			category = ManageStackService.checkStackname(checkStackname);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return category;
	}
	
	@RequestMapping("/deactive")
	public @ResponseBody int deactiveStack(@RequestParam("rowid") String rowid, @RequestParam("method") String method) throws CustomException {
		int category = 0;
		try {
			category = ManageStackService.deactiveStack(rowid,method);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return category;
	}
	
	
}


