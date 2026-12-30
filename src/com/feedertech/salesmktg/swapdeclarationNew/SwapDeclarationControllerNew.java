package com.feedertech.salesmktg.swapdeclarationNew;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesService;

@RestController
@RequestMapping(value = "app/swapDecNew")
public class SwapDeclarationControllerNew {
	
	@Autowired
	SwapDeclarationServiceNew swapDecSernew;
	
	@Autowired
	private EstimatesService estimatesService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getSwapList")
	public @ResponseBody List<SelectivityBean> getswapList() {
		List<SelectivityBean> listswap = new ArrayList<>();
		try {
			listswap = swapDecSernew.getswapList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return listswap;
	}
	
	@RequestMapping("/list")
	public @ResponseBody SwapDeclarationResultBeanNew getswapmasterList() {
		SwapDeclarationResultBeanNew listbean = new SwapDeclarationResultBeanNew();
		try {
			listbean = swapDecSernew.getswapmasterList();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3770","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return listbean;
	}
	
	@Transactional
	@RequestMapping("/swapDecSave")
	public @ResponseBody SwapDeclarationResultBeanNew saveSwapDec(@RequestBody SwapDeclarationBeanNew objBean) throws Exception{
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.saveSwapDec(objBean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/getSwapEditList")
	public @ResponseBody SwapDeclarationResultBeanNew swapEditList(@RequestParam ("swapNo") String swapDecId) throws Exception{
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.swapEditList(swapDecId);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;	
	}
	
	@Transactional
	@RequestMapping("/swapDecUpdate")
	public @ResponseBody SwapDeclarationResultBeanNew updateSwapDec(@RequestBody SwapDeclarationBeanNew objBean) throws Exception{
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.updateSwapDec(objBean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/getSwapListExcess")
	public @ResponseBody SwapDeclarationResultBeanNew getSwapListExcess(@RequestParam ("swapNo") String swapDecId) throws Exception{
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.getSwapListExcess(swapDecId);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;	
	}
	
	@RequestMapping("/swapDecExcessSave")
	public @ResponseBody SwapDeclarationResultBeanNew saveSwapDecExcess(@RequestBody SwapDeclarationBeanNew objBean) throws Exception{
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.saveSwapDecExcess(objBean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/swapDecExcessUpdate")
	public @ResponseBody SwapDeclarationResultBeanNew swapDecExcessUpdate(@RequestBody SwapDeclarationBeanNew objBean) throws Exception{
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.swapDecExcessUpdate(objBean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/getSwapCyclePartnerList")
	public @ResponseBody SwapDeclarationResultBeanNew getSwapCyclePartnerList(@RequestParam ("swapdec") String swapId,@RequestParam ("basedOn") String swapBased) throws Exception{
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.getSwapCyclePartnerList(swapId,swapBased);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;	
	}
	
	@RequestMapping("/deleteSwap")
	public @ResponseBody SwapDeclarationResultBeanNew deleteSwap(@RequestBody String swapDecId) throws Exception{
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.deleteSwap(swapDecId);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;	
	}
	

	@RequestMapping("getPartnerSwapProAct")
	public @ResponseBody SwapDeclarationBeanNew getPartnerSwapProAct(@RequestParam("voyage") String voyage) throws Exception {
		SwapDeclarationBeanNew bean = new SwapDeclarationBeanNew();
		try {
			bean = swapDecSernew.getPartnerSwapProAct(voyage);
						
//			Estimates estimate = estimatesService.viewEstimatesOptimized("", bean.getEstimateCode());
//			
//			double charterhire = estimate.getCharterHireCost();
//			double bunkercost = estimate.getFuelOilCost()+estimate.getGasOilCost()+estimate.getLsmgoCost()+estimate.getVlsfoCost();
//			double otherCost = estimate.getOtherCostList().stream().mapToDouble(fList -> fList.getBcAmount()).sum();
//			double portCost = estimate.getPortCostList().stream().mapToDouble(fList -> fList.getBcAmount()).sum();
//			double insCost = estimate.getInsuranceCostList().stream().mapToDouble(fList -> fList.getBcAmount()).sum();
//			double ipaCost = estimate.getIpastevedoringCostList().stream().mapToDouble(fList -> fList.getBcAmount()).sum();
//			double termCost = estimate.getTermCostList().stream().mapToDouble(fList -> fList.getBcAmount()).sum();
//			double tallyCost = estimate.getTallyCostList().stream().mapToDouble(fList -> fList.getBcAmount()).sum();
//			double ittCost = estimate.getIttChargesCostList().stream().mapToDouble(fList -> fList.getBcAmount()).sum();
//			double lashunlashCost = estimate.getLashingUnlashingList().stream().mapToDouble(fList -> fList.getBcAmount()).sum();
//			double dardCost = estimate.getDardanellesList().stream().mapToDouble(fList -> fList.getBcAmount()).sum();
//			double portchangeCost = estimate.getPortChangeChargeList().stream().mapToDouble(fList -> fList.getBcAmount()).sum();
//			double suezCost = estimate.getSuezCanalTransitChargesList().stream().mapToDouble(fList -> fList.getBcAmount()).sum();
//			double overtimeCost = estimate.getOvertimeCostList().stream().mapToDouble(fList -> fList.getBcAmount()).sum();
//			
//			System.out.println(charterhire);
//			System.out.println(bunkercost);
//			System.out.println(otherCost);
//			System.out.println(portCost);
//			System.out.println(insCost);
//			System.out.println(ipaCost);
//			System.out.println(termCost);
//			System.out.println(tallyCost);
//			System.out.println(ittCost);
//			System.out.println(lashunlashCost);
//			System.out.println(dardCost);
//			System.out.println(portchangeCost);
//			System.out.println(suezCost);
//			System.out.println(overtimeCost);
//			System.out.println(charterhire + bunkercost + otherCost + portCost + insCost + ipaCost + termCost + tallyCost + ittCost + lashunlashCost + dardCost + portchangeCost + suezCost + overtimeCost);
//			
//			bean.setGfsactualCost(charterhire + bunkercost + otherCost + portCost + insCost + ipaCost + termCost + tallyCost + ittCost + lashunlashCost + dardCost + portchangeCost + suezCost + overtimeCost);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return bean;
	}

	@RequestMapping("/compJvPost")
	public @ResponseBody SwapDeclarationResultBeanNew compJvPost(@RequestBody SwapDeclarationBeanNew objBean) throws Exception{
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.compJvPost(objBean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;	
	}

	@RequestMapping("/swapJvPost")
	public @ResponseBody SwapDeclarationResultBeanNew swapJvPost(@RequestBody SwapDeclarationBeanNew objBean) throws Exception{
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.swapJvPost(objBean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;	
	}
	
	@RequestMapping("/getPortsForSwapExcess")
	public @ResponseBody SwapDeclarationResultBeanNew getPortsForSwapExcess(@RequestParam ("swapId") String swapid,@RequestParam ("sector") String sector,@RequestParam ("refId") String refId) {
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.getPortsForSwapExcess(swapid,sector,refId);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/getCycleTo")
	public @ResponseBody SwapDeclarationResultBeanNew getcycleTo(@RequestParam ("swapId") String swapId,@RequestParam ("cycleNo") String cycleNo) {
		SwapDeclarationResultBeanNew rbean = new SwapDeclarationResultBeanNew();
		try{
			rbean.setCycleTo(swapDecSernew.getcycleTo(swapId,cycleNo));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	@Transactional
	@RequestMapping("/pertnersswapJvPost")
	public @ResponseBody SwapDeclarationResultBeanNew parSwapJvPost(@RequestBody SwapDeclarationBeanNew objBean) throws Exception{
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.parSwapJvPost(objBean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;	
	}
	
	@RequestMapping("/swapJvPostOld")
	public @ResponseBody SwapDeclarationResultBeanNew swapJvPostOld(@RequestBody SwapDeclarationBeanNew objBean) throws Exception{
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {
			rBean = swapDecSernew.swapJvPostOld(objBean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;	
	}

}
