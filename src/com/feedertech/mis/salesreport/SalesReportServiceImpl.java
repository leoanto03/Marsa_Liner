package com.feedertech.mis.salesreport;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.master.user.UserDetail;

@Service
public class SalesReportServiceImpl implements SalesReportService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SalesReportServiceImpl.class);

	@Autowired
	SalesReportDAO objVoyageReportDAO;

	@Override
	public List<SalesReportBean> getBocData() {
		return objVoyageReportDAO.getBocData();
	}

	@Override
	public List<SalesReportBean> getVesselData(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return objVoyageReportDAO.getVesselData(formCode, userDetails.getUserId());
	}

	@Override
	public List<SalesReportBean> getVoyageData(String vessel) {
		return objVoyageReportDAO.getVoyageData(vessel);
	}

	@Override
	public List<SalesReportBean> getCustomerData() {
		return objVoyageReportDAO.getCustomerData();
	}

	@Override
	public List<SalesReportBean> getPortData() {
		return objVoyageReportDAO.getPortData();
	}

	@Override
	public List<SalesReportBean> getUserData() {
		return objVoyageReportDAO.getUserData();
	}

	@Override
	public List<SalesReportBean> getCompanyData() {
		return objVoyageReportDAO.getCompanyData();
	}

	@Override
	public List<SalesReportBean> getSectorData() {
		return objVoyageReportDAO.getSectorData();
	}

	@Override
	public List<SalesReportBean> getSectorVoyageData(String sectorId) {
		return objVoyageReportDAO.getSectorVoyageData(sectorId);
	}

	@Override
	public List<SalesReportBean> getVesselSectorData(String vessel) {
		return objVoyageReportDAO.getVesselSectorData(vessel);
	}

	@Override
	public List<SalesReportBean> getBocCountData(String bocdata, String year, String sector) {
		return objVoyageReportDAO.getBocCountData(bocdata, year, sector);
	}

	@Override
	public List<SalesReportBean> getActualProject(String vessel, String year, String sector) {
		return objVoyageReportDAO.getActualProject(vessel, year, sector);
	}

	@Override
	public List<SalesReportBean> getCostofvoyage(String voyage) {
		return objVoyageReportDAO.getCostofvoyage(voyage);
	}

	@Override
	public List<SalesReportBean> getVendorData() {
		return objVoyageReportDAO.getVendorData();
	}

	@Override
	public List<SalesReportBean> getVesselPunctual(String vessel, String year) {
		return objVoyageReportDAO.getVesselPunctual(vessel, year);
	}

	@Override
	public List<SalesReportBean> getBunkerPunctual(String supplier, String year) {
		return objVoyageReportDAO.getBunkerPunctual(supplier, year);
	}

	@Override
	public List<SalesReportBean> getChartHireCost(String vessel, String year) {
		return objVoyageReportDAO.getChartHireCost(vessel, year);
	}

	@Override
	public List<SalesReportBean> getBunkerCost(String month, String year) {
		return objVoyageReportDAO.getBunkerCost(month, year);
	}

	@Override
	public List<SalesReportBean> getPortandAgentCost(String month, String year, String vessel) {
		return objVoyageReportDAO.getPortandAgentCost(month, year, vessel);
	}

	@Override
	public List<SalesReportBean> getMiscellaneCost(String month, String year, String vessel) {
		return objVoyageReportDAO.getMiscellaneCost(month, year, vessel);
	}

	@Override
	public List<SalesReportBean> getBunkerCOnsumption(String month, String year, String vessel) {
		return objVoyageReportDAO.getBunkerCOnsumption(month, year, vessel);
	}

	@Override
	public List<SalesReportBean> getPortStay(String month, String year, String vessel) {
		return objVoyageReportDAO.getPortStay(month, year, vessel);
	}

	@Override
	public List<SalesReportBean> getBerthStay(String month, String year, String vessel) {
		return objVoyageReportDAO.getBerthStay(month, year, vessel);
	}

	@Override
	public List<SalesReportBean> getRoundVoyage(String month, String year, String vessel) {
		return objVoyageReportDAO.getRoundVoyage(month, year, vessel);
	}

	@Override
	public List<SalesReportBean> getNoOfMoves(String voyage, String year) {
		return objVoyageReportDAO.getNoOfMoves(voyage, year);
	}

	@Override
	public List<SalesReportBean> geNoofMoveVoyage() {
		return objVoyageReportDAO.geNoofMoveVoyage();
	}

	@Override
	public List<SalesReportBean> getSpeed(String vessel, String sector, String year) {
		return objVoyageReportDAO.getSpeed(vessel, sector, year);
	}

	@Override
	public List<SalesReportBean> getBerthProd(String year, String vessel) {
		return objVoyageReportDAO.getBerthProd(year, vessel);
	}

	@Override
	public List<SalesReportBean> getCostPerTeu(String voyage, String year) {
		return objVoyageReportDAO.getCostPerTeu(voyage, year);
	}

	@Override
	public List<SalesReportBean> getPortToPortStay(String pol, String pod, String year, String customer) {
		return objVoyageReportDAO.getPortToPortStay(pol, pod, year, customer);
	}

	@Override
	public List<SalesReportBean> getMloPortToPortStay(String customer, String pol, String pod, String year) {
		return objVoyageReportDAO.getMloPortToPortStay(customer, pol, pod, year);
	}

	@Override
	public List<SalesReportBean> getRateandTeus(String customer, String pol, String pod, String fromdate, String todate) {
		return objVoyageReportDAO.getRateandTeus(customer, pol, pod, fromdate, todate);
	}

	@Override
	public List<SalesReportBean> getTeusUtilization(String vessel, String year) {
		return objVoyageReportDAO.getTeusUtilization(vessel, year);
	}

	@Override
	public List<SalesReportBean> getEWUtilization(String vessel, String year, String direction) {
		return objVoyageReportDAO.getEWUtilization(vessel, year, direction);
	}

	@Override
	public List<SalesReportBean> getCustomPerform(String company, String year) {
		return objVoyageReportDAO.getCustomPerform(company, year);
	}

	@Override
	public List<SalesReportBean> getCustomSupport(String company, String year) {
		return objVoyageReportDAO.getCustomSupport(company, year);
	}

	@Override
	public List<SalesReportBean> getBillPerformance(String user, String year) {
		return objVoyageReportDAO.getBillPerformance(user, year);
	}

	@Override
	public List<SalesReportBean> getTdrPerformance(String company, String vessel, String year) {
		return objVoyageReportDAO.getTdrPerformance(company, vessel, year);
	}

	@Override
	public List<SalesReportBean> getflsPerformance(String company, String vessel, String year) {
		return objVoyageReportDAO.getflsPerformance(company, vessel, year);
	}

	@Override
	public List<SalesReportBean> getflsApprovalUnlock(String year, String month, String approval, String unlock) {
		return objVoyageReportDAO.getflsApprovalUnlock(year, month, approval, unlock);
	}

	@Override
	public List<SalesReportBean> getIncomeAccountCode() {
		return objVoyageReportDAO.getIncomeAccountCode();
	}

	@Override
	public List<SalesReportBean> getExpenseAccountCode() {
		return objVoyageReportDAO.getExpenseAccountCode();
	}

	@Override
	public List<SalesReportBean> getIncomeData(String year, String month, String account) {
		return objVoyageReportDAO.getIncomeData(year, month, account);
	}

	@Override
	public List<SalesReportBean> getExPenseData(String year, String month, String account) {
		return objVoyageReportDAO.getExPenseData(year, month, account);
	}

	@Override
	public List<SalesReportBean> getScroing(String year, String month, String customer) {
		return objVoyageReportDAO.getScroing(year, month, customer);
	}

	@Override
	public List<SalesReportBean> getTopTeus(String year, String month) {
		return objVoyageReportDAO.getTopTeus(year, month);
	}

	@Override
	public List<SalesReportBean> getFeetAvail(SalesReportBean ibean) {
		return objVoyageReportDAO.getFeetAvail(ibean);
	}

	@Override
	public List<SalesReportBean> getCapacityAvail(SalesReportBean bean) {
		return objVoyageReportDAO.getCapacityAvail(bean);
	}

	@Override
	public List<SalesReportBean> getLadenAvail(SalesReportBean bean) {
		return objVoyageReportDAO.getLadenAvail(bean);
	}

	@Override
	public List<SalesReportBean> getCostPerTeusMilaha(SalesReportBean bean) {
		return objVoyageReportDAO.getCostPerTeusMilaha(bean);
	}

}
