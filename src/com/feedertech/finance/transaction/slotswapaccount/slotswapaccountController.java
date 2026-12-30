package com.feedertech.finance.transaction.slotswapaccount;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/slotswapaccount")
public class slotswapaccountController {
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(slotswapaccountController.class);
	
	@Autowired
	slotswapaccountService slotswapaccountService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/voucher")
	public @ResponseBody slotswapaccountResultBean  voucher() throws CustomException {

		slotswapaccountResultBean ResultBean;
		 
		try {

			ResultBean = new slotswapaccountResultBean();

			ResultBean.setSerialCode(slotswapaccountService.SerialCode());

		} catch (Exception e) {
			
			throw new CustomException();
		}

		return ResultBean;

	}
	
	@RequestMapping(value = "/sector")
	public @ResponseBody slotswapaccountResultBean gettype() {
		slotswapaccountResultBean ResultBean = null;

		try {
			
			ResultBean = new slotswapaccountResultBean();
			
			
			ResultBean = slotswapaccountService.selectivity();
			
		} catch (CustomException e) {

			e.printStackTrace();
		} catch (Exception e) {

			e.printStackTrace();
		}

		return ResultBean;

	}
	
	@RequestMapping(value = "/voyage")
	 public @ResponseBody slotswapaccountResultBean getStuDetails(@RequestParam("id") String newid) {
		slotswapaccountResultBean roomResultBean = new slotswapaccountResultBean();

	  try {
	   roomResultBean = slotswapaccountService.selectivity1(newid);	   
	  } catch (CustomException e) {

	   e.printStackTrace();
	  } catch (Exception e) {

	   e.printStackTrace();
	  }

	  return roomResultBean;

	 }
	
	@RequestMapping(value = "/operator")
	 public @ResponseBody slotswapaccountResultBean getoperator(@RequestParam("id") String newid) {
		slotswapaccountResultBean roomResultBean = new slotswapaccountResultBean();

	  try {
	   roomResultBean = slotswapaccountService.sectorA(newid);
			  
	  } catch (CustomException e) {

	   e.printStackTrace();
	  } catch (Exception e) {

	   e.printStackTrace();
	  }

	  return roomResultBean;

	 }
	
	@RequestMapping(value = "/vessel")
	 public @ResponseBody slotswapaccountResultBean getvessel(@RequestParam("id") String newid) {
		slotswapaccountResultBean roomResultBean = new slotswapaccountResultBean();

	  try {
	   roomResultBean = slotswapaccountService.sectorB(newid);
			  
	  } catch (CustomException e) {

	   e.printStackTrace();
	  } catch (Exception e) {

	   e.printStackTrace();
	  }

	  return roomResultBean;

	 }
	
	@RequestMapping("/save")
	public @ResponseBody slotswapaccountResultBean save(@RequestBody slotswapaccountBean  bean) throws CustomException {

		slotswapaccountResultBean ResultBean;
		Object isSuccess;
		try {

			ResultBean = new slotswapaccountResultBean();

			ResultBean = slotswapaccountService.save(bean);

		} catch (Exception e) {
			
			throw new CustomException();
		}

		return ResultBean;

	}
	
	@RequestMapping("/list")
	public @ResponseBody slotswapaccountResultBean  list() throws CustomException {

		slotswapaccountResultBean ResultBean;
		 
		try {

			ResultBean = new slotswapaccountResultBean();

			ResultBean.setListbean(slotswapaccountService.getList());

		} catch (Exception e) {
			//LOGGER.error("error on closing account" + e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3552", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return ResultBean;

	}
	
	@RequestMapping("/delete")
	public @ResponseBody int delete(@RequestBody String rowid) throws Exception {
		int isDeleted =0;
		try{
			isDeleted = slotswapaccountService.delete(rowid);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return isDeleted;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody slotswapaccountBean  editvalue(@RequestBody int rowid) throws CustomException {
		slotswapaccountBean bean = new slotswapaccountBean();
		try {
			bean = slotswapaccountService.edit(rowid);
			
		} catch (Exception e) {
			
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;
	}
	
	@RequestMapping(value = "/update")
	public @ResponseBody boolean update(@RequestBody slotswapaccountBean update) throws CustomException {
		boolean isSuccess = false;
		
		try {
			isSuccess = slotswapaccountService.update(update);
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/edit1")
	public @ResponseBody slotswapaccountResultBean list(@RequestBody int rowid) throws CustomException {
		slotswapaccountResultBean rb = null;
 		try {			 
			rb = slotswapaccountService.edit1(rowid);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rb;
	}
	

}
