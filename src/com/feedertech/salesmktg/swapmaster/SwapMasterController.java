package com.feedertech.salesmktg.swapmaster;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/swapmaster")
public class SwapMasterController {
	
	@Autowired
	SwapMasterService swapmasterservice;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/saveSwap")
	public @ResponseBody SwapMasterResultBean addSwapMaster(@RequestBody SwapMasterBean objbean) throws Exception {
		SwapMasterResultBean rBean = new SwapMasterResultBean();
		try {
			rBean = swapmasterservice.addSwapMaster(objbean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/listSwap")
	public @ResponseBody SwapMasterResultBean listSwapMaster() throws Exception {
		SwapMasterResultBean rbean = new SwapMasterResultBean();
		try {
			rbean = swapmasterservice.listSwapMaster();
			
			if(!rbean.getSwapList().isEmpty()) {
				rbean.setSuccess(true);
			}else {
				rbean.setSuccess(false);
			}
		}catch(Exception e) { 
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3768","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rbean;
	}
	
	@RequestMapping("/editSwap")
	public @ResponseBody SwapMasterResultBean editSwapMaster(@RequestParam("swapId") String swapId ) throws Exception {
		SwapMasterResultBean rbean = new SwapMasterResultBean();
		try {
			rbean = swapmasterservice.editSwapMaster(swapId);
		}catch(Exception e) { 
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping("/updateSwap")
	public @ResponseBody boolean updateSwapMaster(@RequestBody SwapMasterBean objbean) throws Exception {
		boolean issuccess = false;
		try {
			issuccess = swapmasterservice.updateSwapMaster(objbean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return issuccess;
	}
	
	@RequestMapping("/getSwap")
	public @ResponseBody SwapMasterResultBean getSwapMasterDet(@RequestParam("swapdec") String swapdec ,@RequestParam("swaptype") String swaptype ,@RequestParam("cycle") String cycle) throws Exception {
		SwapMasterResultBean rbean = new SwapMasterResultBean();
		try {
			rbean = swapmasterservice.getSwapMasterDet(swapdec,swaptype,cycle);
		}catch(Exception e) { 
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping("/swapDelete")
	public @ResponseBody SwapMasterResultBean deleteSwap(@RequestBody String swapId ) throws Exception {
		SwapMasterResultBean rbean = new SwapMasterResultBean();
		try {
			rbean = swapmasterservice.deleteSwap(swapId);
		}catch(Exception e) { 
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping("/getPartnersList")
	public @ResponseBody SwapMasterResultBean getPartnersList(@RequestParam("swapdec") String swapdec ,@RequestParam("swaptype") String swaptype) throws Exception {
		SwapMasterResultBean rbean = new SwapMasterResultBean();
		try {
			rbean.setPartnerList(swapmasterservice.getPartnersList(swapdec,swaptype));
		}catch(Exception e) { 
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping("getPartnerSwapList")
	public @ResponseBody SwapMasterBean getPartnerSwapList(@RequestParam("service") String sector, @RequestParam("swapdec") String swapdec ) throws Exception {
		SwapMasterBean bean = new SwapMasterBean();
		try {
			bean = swapmasterservice.getPartnerSwapList(sector,swapdec);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("getPartnerSwapTeusAlloc")
	public @ResponseBody SwapMasterBean getPartnerSwapTeusAlloc(@RequestParam("service") String sector, @RequestParam("swapdec") String swapdec ,@RequestParam("partner") String partner) throws Exception {
		SwapMasterBean bean = new SwapMasterBean();
		try {
			bean = swapmasterservice.getPartnerSwapTeusAlloc(sector,swapdec,partner);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("getVesselCapacity")
	public @ResponseBody Double getVesselCapacity(@RequestParam("vessel") String vessel) throws Exception {
		Double capacity = 0.0;
		try {
			capacity = swapmasterservice.getVesselCapacity(vessel);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return capacity;
	}
	
	@RequestMapping("/getPort")
	public @ResponseBody SwapMasterResultBean getPort(@RequestParam("service") String sector) throws CustomException {
		SwapMasterResultBean rBean = new SwapMasterResultBean();

		try {
			rBean.setPortList(swapmasterservice.getPort(sector));
			rBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}

		return rBean;
	}
	
	@RequestMapping("getVesselDet")
	public @ResponseBody SwapMasterBean getVesselDet(@RequestParam ("swapdec") String swapId,@RequestParam("vessel") String vessel,@RequestParam ("cycle") String cycle,@RequestParam ("partner") String partner) throws Exception {
		SwapMasterBean bean = new SwapMasterBean();
		try {
			bean = swapmasterservice.getVesselDet(swapId,vessel,cycle,partner);
		}catch(Exception e){
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("getVesselDetNew")
	public @ResponseBody SwapMasterBean getVesselDetNew(@RequestParam ("swapdec") String swapId,@RequestParam("vessel") String vessel,@RequestParam ("cycle") String cycle,@RequestParam ("partner") String partner) throws Exception {
		SwapMasterBean bean = new SwapMasterBean();
		try {
			bean = swapmasterservice.getVesselDetNew(swapId,vessel,cycle,partner);
		}catch(Exception e){
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("/getPayerList")
	public @ResponseBody SwapMasterResultBean getPayerList(@RequestParam("cust") String cust) throws CustomException {
		SwapMasterResultBean rBean = new SwapMasterResultBean();

		try {
			rBean.setPayerList(swapmasterservice.getPayerList(cust));
			rBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}

		return rBean;
	}
	
	@RequestMapping("/getVendorList")
	public @ResponseBody SwapMasterResultBean getVendorList(@RequestParam("cust") String cust) throws CustomException {
		SwapMasterResultBean rBean = new SwapMasterResultBean();

		try {
			rBean.setVendorList(swapmasterservice.getVendorList(cust));
			rBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}

		return rBean;
	}
	

}
