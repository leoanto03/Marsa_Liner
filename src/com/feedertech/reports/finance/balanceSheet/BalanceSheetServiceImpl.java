package com.feedertech.reports.finance.balanceSheet;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;

@Service
public class BalanceSheetServiceImpl implements BalanceSheetService {

	@Autowired
	BalanceSheetDao objBalanceSheetDao;

	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<SelectivityBean> getCompanyList() {
		return objBalanceSheetDao.getCompanyList();
	}

	@Override
	public List<BalanceSheetBean> getBalanceSheetList(BalanceSheetBean objBalanceSheetBean) {
		return objBalanceSheetDao.getBalanceSheetList(objBalanceSheetBean);
	}

	@Override
	public List<BalanceSheetBean> generateBalanceSheetReportDtl(BalanceSheetBean objBalanceSheetBean) {
		return objBalanceSheetDao.generateBalanceSheetReportDtl(objBalanceSheetBean);
	}

	@Override
	public List<BalanceSheetBean> generateBalanceSheetReportAHDtl(BalanceSheetBean objBalanceSheetBean) {
		return objBalanceSheetDao.generateBalanceSheetReportAHDtl(objBalanceSheetBean);
	}

	@Override
	public BalanceSheetResultBean generateBalanceSheetReportNew(BalanceSheetBean objBalanceSheetBean) {

		BalanceSheetResultBean objBalanceSheetResultBean = new BalanceSheetResultBean();

		Map<String, BalanceSheetBean> hmBalancesheetMap = objBalanceSheetDao.getBalanceSheetReportList(objBalanceSheetBean);

		Iterator<Entry<String, BalanceSheetBean>> it = hmBalancesheetMap.entrySet().iterator();

		double dVesselEquipmentTotal = 0.0;
		List<BalanceSheetBean> lVesselEquipment = new ArrayList<>();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			////System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("1000".equals(hmRow.getKey()) || "1001".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();
				dVesselEquipmentTotal += objVesselEquipBean.getGroupAmount();
				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
					String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
					objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
					objBalanceSheetBeanTemp.setAmount(objAhlist.getAmount());
					lVesselEquipment.add(objBalanceSheetBeanTemp);
				}

			}

		}

		objBalanceSheetResultBean.setdVesselEquipment(dVesselEquipmentTotal);
		objBalanceSheetResultBean.setlVesselEquipment(lVesselEquipment);

		double dInvestmentTotal = 0.0;
		List<BalanceSheetBean> lInvestment = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			////System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("1011".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();
				dInvestmentTotal += objVesselEquipBean.getGroupAmount();
				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
					String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
					objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
					objBalanceSheetBeanTemp.setAmount(objAhlist.getAmount());
					lInvestment.add(objBalanceSheetBeanTemp);
				}

			}

		}

		objBalanceSheetResultBean.setdInvestment(dInvestmentTotal);
		objBalanceSheetResultBean.setlInvestment(lInvestment);

		double dInventoryTotal = 0.0;
		List<BalanceSheetBean> lInventory = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			////System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("1005".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();
				dInventoryTotal += objVesselEquipBean.getGroupAmount();
				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
					String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
					objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
					objBalanceSheetBeanTemp.setAmount(objAhlist.getAmount());
					lInventory.add(objBalanceSheetBeanTemp);
				}

			}

		}

		objBalanceSheetResultBean.setdInventories(dInventoryTotal);
		objBalanceSheetResultBean.setlInventories(lInventory);

		double dAccountReceivable = 0.0;
		List<BalanceSheetBean> lAccountReceivable = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("1004".equals(hmRow.getKey()) || "1006".equals(hmRow.getKey()) || "1007".equals(hmRow.getKey()) || "1008".equals(hmRow.getKey()) || "1009".equals(hmRow.getKey())
					|| "1010".equals(hmRow.getKey()) || "1012".equals(hmRow.getKey()) || "1013".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();
				dAccountReceivable += objVesselEquipBean.getGroupAmount();
				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
					String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
					objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
					objBalanceSheetBeanTemp.setAmount(objAhlist.getAmount());
					lAccountReceivable.add(objBalanceSheetBeanTemp);
				}

			}

		}

		objBalanceSheetResultBean.setdAccountReceivable(dAccountReceivable);
		objBalanceSheetResultBean.setlAccountReceivable(lAccountReceivable);

		double dBankBalance = 0.0;
		List<BalanceSheetBean> lBankBalance = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("1002".equals(hmRow.getKey()) || "1003".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();
				dBankBalance += objVesselEquipBean.getGroupAmount();
				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
					String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
					objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
					objBalanceSheetBeanTemp.setAmount(objAhlist.getAmount());
					lBankBalance.add(objBalanceSheetBeanTemp);
				}

			}

		}

		objBalanceSheetResultBean.setdBankAndCashBalances(dBankBalance);
		objBalanceSheetResultBean.setlBankAndCashBalances(lBankBalance);

		double dShareCapital = 0.0;
		List<BalanceSheetBean> lShareCapital = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("3000".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("30000001".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());
						lShareCapital.add(objBalanceSheetBeanTemp);
						dShareCapital += objAhlist.getAmount();
					}
				}

			}
		}

		objBalanceSheetResultBean.setdShareCapital(-dShareCapital);
		objBalanceSheetResultBean.setlShareCapital(lShareCapital);

		double dStatutoryReserve = 0.0;
		List<BalanceSheetBean> lStatutoryReserve = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("3000".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("30000002".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());

						dStatutoryReserve += objAhlist.getAmount();
						lStatutoryReserve.add(objBalanceSheetBeanTemp);
					}
				}

			}
		}

		objBalanceSheetResultBean.setdStatutoryReserve(-dStatutoryReserve);
		objBalanceSheetResultBean.setlStatutoryReserve(lStatutoryReserve);

		double dRetainedEarnings = 0.0;
		List<BalanceSheetBean> lRetainedEarnings = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("3000".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("30000003".equals(objAhlist.getAccountHeadCode()) || "30000004".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());

						dRetainedEarnings += objAhlist.getAmount();
						lRetainedEarnings.add(objBalanceSheetBeanTemp);
					}
				}

			}
		}

		double profitloss = 0.0;
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ((hmRow.getKey()).startsWith("40") || (hmRow.getKey()).startsWith("50") || (hmRow.getKey()).startsWith("70") || (hmRow.getKey()).startsWith("60")
					|| (hmRow.getKey()).startsWith("80") || (hmRow.getKey()).startsWith("90")) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();
				profitloss = profitloss + objVesselEquipBean.getGroupAmount();
				dRetainedEarnings += objVesselEquipBean.getGroupAmount();

			}

		}
		BalanceSheetBean objBalanceSheetBeanTemps = new BalanceSheetBean();
		String sAcctCodeNamene = " NEW - CURRENT RESULTS";

		objBalanceSheetBeanTemps.setAccountHeadName(sAcctCodeNamene);
		objBalanceSheetBeanTemps.setAmount(-profitloss);
		lRetainedEarnings.add(objBalanceSheetBeanTemps);
		objBalanceSheetResultBean.setdRetainedEarnings(-dRetainedEarnings);
		objBalanceSheetResultBean.setlRetainedEarnings(lRetainedEarnings);

		double dPartnerAccount = 0.0;
		List<BalanceSheetBean> lPartnerAccount = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("3001".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("30010001".equals(objAhlist.getAccountHeadCode()) || "30010002".equals(objAhlist.getAccountHeadCode())
							|| "30010003".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());

						dPartnerAccount += objAhlist.getAmount();
						lPartnerAccount.add(objBalanceSheetBeanTemp);
					}
				}

			}
		}

		objBalanceSheetResultBean.setdPartnerAccount(-dPartnerAccount);
		objBalanceSheetResultBean.setlPartnerAccount(lPartnerAccount);

		double dShareHolderAccount = 0.0;
		List<BalanceSheetBean> lShareHolderAccount = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("3001".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("30010004".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());

						dShareHolderAccount += objAhlist.getAmount();
						lShareHolderAccount.add(objBalanceSheetBeanTemp);
					}
				}

			}
		}

		objBalanceSheetResultBean.setdShareholderAccount(-dShareHolderAccount);
		objBalanceSheetResultBean.setlShareholderAccount(lShareHolderAccount);

		double dLoanFacility = 0.0;
		List<BalanceSheetBean> lLoanFacility = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("2000".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					//if ("20000001".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());

						dLoanFacility += objAhlist.getAmount();
						lLoanFacility.add(objBalanceSheetBeanTemp);
					}
				//}

			}
		}

		objBalanceSheetResultBean.setdLoanFacility(-dLoanFacility);
		objBalanceSheetResultBean.setlLoanFacility(lLoanFacility);

		double dEmployeeService = 0.0;
		List<BalanceSheetBean> lEmployeeService = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("2006".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("20060001".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());

						dEmployeeService += objAhlist.getAmount();
						lEmployeeService.add(objBalanceSheetBeanTemp);
					}
				}

			}
		}

		objBalanceSheetResultBean.setdEmployeeBenefit(-dEmployeeService);
		objBalanceSheetResultBean.setlEmployeeBenefit(lEmployeeService);

		double dAccountPayable = 0.0;
		List<BalanceSheetBean> lAccountPayable = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();
			//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

			if ("2001".equals(hmRow.getKey()) || "2002".equals(hmRow.getKey()) || "2003".equals(hmRow.getKey()) || "2004".equals(hmRow.getKey()) || "2005".equals(hmRow.getKey())
					|| "2009".equals(hmRow.getKey()) || "2010".equals(hmRow.getKey()) || "2011".equals(hmRow.getKey()) || "2012".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
					String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
					objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
					objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());
					dAccountPayable += objAhlist.getAmount();

					lAccountPayable.add(objBalanceSheetBeanTemp);
				}

			}

			if ("2006".equals(hmRow.getKey()) || "2007".equals(hmRow.getKey()) || "2008".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("20060002".equals(objAhlist.getAccountHeadCode()) || "20060003".equals(objAhlist.getAccountHeadCode()) || "20060004".equals(objAhlist.getAccountHeadCode())
							|| "20060005".equals(objAhlist.getAccountHeadCode()) || "20060006".equals(objAhlist.getAccountHeadCode())
							|| "20070001".equals(objAhlist.getAccountHeadCode()) || objAhlist.getAccountHeadCode().startsWith("2008")) {

						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());
						dAccountPayable += objAhlist.getAmount();
						lAccountPayable.add(objBalanceSheetBeanTemp);
					}
				}

			}
		}

		objBalanceSheetResultBean.setdAccountPayable(-dAccountPayable);
		objBalanceSheetResultBean.setlAccountPayable(lAccountPayable);
		try {
			BalanceSheetBean beanLog = new BalanceSheetBean();
			auditLogDao.auditLogForInsertList(beanLog,"F0290","","Generate");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objBalanceSheetResultBean;
	}

	@Override
	public BalanceSheetResultBean generateBalanceSheetReportNewAed(BalanceSheetBean objBalanceSheetBean) {

		BalanceSheetResultBean objBalanceSheetResultBean = new BalanceSheetResultBean();

		Map<String, BalanceSheetBean> hmBalancesheetMap = objBalanceSheetDao.getBalanceSheetReportListAed(objBalanceSheetBean);

		Iterator<Entry<String, BalanceSheetBean>> it = hmBalancesheetMap.entrySet().iterator();

		double dVesselEquipmentTotal = 0.0;
		List<BalanceSheetBean> lVesselEquipment = new ArrayList<>();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("1000".equals(hmRow.getKey()) || "1001".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();
				dVesselEquipmentTotal += objVesselEquipBean.getGroupAmount();
				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
					String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
					objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
					objBalanceSheetBeanTemp.setAmount(objAhlist.getAmount());
					lVesselEquipment.add(objBalanceSheetBeanTemp);
				}

			}

		}

		objBalanceSheetResultBean.setdVesselEquipment(dVesselEquipmentTotal);
		objBalanceSheetResultBean.setlVesselEquipment(lVesselEquipment);

		double dInvestmentTotal = 0.0;
		List<BalanceSheetBean> lInvestment = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("1011".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();
				dInvestmentTotal += objVesselEquipBean.getGroupAmount();
				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
					String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
					objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
					objBalanceSheetBeanTemp.setAmount(objAhlist.getAmount());
					lInvestment.add(objBalanceSheetBeanTemp);
				}

			}

		}

		objBalanceSheetResultBean.setdInvestment(dInvestmentTotal);
		objBalanceSheetResultBean.setlInvestment(lInvestment);

		double dInventoryTotal = 0.0;
		List<BalanceSheetBean> lInventory = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("1005".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();
				dInventoryTotal += objVesselEquipBean.getGroupAmount();
				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
					String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
					objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
					objBalanceSheetBeanTemp.setAmount(objAhlist.getAmount());
					lInventory.add(objBalanceSheetBeanTemp);
				}

			}

		}

		objBalanceSheetResultBean.setdInventories(dInventoryTotal);
		objBalanceSheetResultBean.setlInventories(lInventory);

		double dAccountReceivable = 0.0;
		List<BalanceSheetBean> lAccountReceivable = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("1004".equals(hmRow.getKey()) || "1006".equals(hmRow.getKey()) || "1007".equals(hmRow.getKey()) || "1008".equals(hmRow.getKey()) || "1009".equals(hmRow.getKey())
					|| "1010".equals(hmRow.getKey()) || "1012".equals(hmRow.getKey()) || "1013".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();
				dAccountReceivable += objVesselEquipBean.getGroupAmount();
				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
					String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
					objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
					objBalanceSheetBeanTemp.setAmount(objAhlist.getAmount());
					lAccountReceivable.add(objBalanceSheetBeanTemp);
				}

			}

		}

		objBalanceSheetResultBean.setdAccountReceivable(dAccountReceivable);
		objBalanceSheetResultBean.setlAccountReceivable(lAccountReceivable);

		double dBankBalance = 0.0;
		List<BalanceSheetBean> lBankBalance = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("1002".equals(hmRow.getKey()) || "1003".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();
				dBankBalance += objVesselEquipBean.getGroupAmount();
				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
					String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
					objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
					objBalanceSheetBeanTemp.setAmount(objAhlist.getAmount());
					lBankBalance.add(objBalanceSheetBeanTemp);
				}

			}

		}

		objBalanceSheetResultBean.setdBankAndCashBalances(dBankBalance);
		objBalanceSheetResultBean.setlBankAndCashBalances(lBankBalance);

		double dShareCapital = 0.0;
		List<BalanceSheetBean> lShareCapital = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("3000".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("30000001".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());
						lShareCapital.add(objBalanceSheetBeanTemp);
						dShareCapital += objAhlist.getAmount();
					}
				}

			}
		}

		objBalanceSheetResultBean.setdShareCapital(-dShareCapital);
		objBalanceSheetResultBean.setlShareCapital(lShareCapital);

		double dStatutoryReserve = 0.0;
		List<BalanceSheetBean> lStatutoryReserve = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("3000".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("30000002".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());

						dStatutoryReserve += objAhlist.getAmount();
						lStatutoryReserve.add(objBalanceSheetBeanTemp);
					}
				}

			}
		}

		objBalanceSheetResultBean.setdStatutoryReserve(-dStatutoryReserve);
		objBalanceSheetResultBean.setlStatutoryReserve(lStatutoryReserve);

		double dRetainedEarnings = 0.0;
		List<BalanceSheetBean> lRetainedEarnings = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("3000".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("30000003".equals(objAhlist.getAccountHeadCode()) || "30000004".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());

						dRetainedEarnings += objAhlist.getAmount();
						lRetainedEarnings.add(objBalanceSheetBeanTemp);
					}
				}

			}
		}

		double profitloss = 0.0;
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ((hmRow.getKey()).startsWith("40") || (hmRow.getKey()).startsWith("50") || (hmRow.getKey()).startsWith("70") || (hmRow.getKey()).startsWith("60")
					|| (hmRow.getKey()).startsWith("80") || (hmRow.getKey()).startsWith("90")) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();
				profitloss = profitloss + objVesselEquipBean.getGroupAmount();
				dRetainedEarnings += objVesselEquipBean.getGroupAmount();

			}

		}
		BalanceSheetBean objBalanceSheetBeanTemps = new BalanceSheetBean();
		String sAcctCodeNamene = " NEW - CURRENT RESULTS";

		objBalanceSheetBeanTemps.setAccountHeadName(sAcctCodeNamene);
		objBalanceSheetBeanTemps.setAmount(-profitloss);
		lRetainedEarnings.add(objBalanceSheetBeanTemps);
		objBalanceSheetResultBean.setdRetainedEarnings(-dRetainedEarnings);
		objBalanceSheetResultBean.setlRetainedEarnings(lRetainedEarnings);

		double dPartnerAccount = 0.0;
		List<BalanceSheetBean> lPartnerAccount = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("3001".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("30010001".equals(objAhlist.getAccountHeadCode()) || "30010002".equals(objAhlist.getAccountHeadCode())
							|| "30010003".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());

						dPartnerAccount += objAhlist.getAmount();
						lPartnerAccount.add(objBalanceSheetBeanTemp);
					}
				}

			}
		}

		objBalanceSheetResultBean.setdPartnerAccount(-dPartnerAccount);
		objBalanceSheetResultBean.setlPartnerAccount(lPartnerAccount);

		double dShareHolderAccount = 0.0;
		List<BalanceSheetBean> lShareHolderAccount = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("3001".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("30010004".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());

						dShareHolderAccount += objAhlist.getAmount();
						lShareHolderAccount.add(objBalanceSheetBeanTemp);
					}
				}

			}
		}

		objBalanceSheetResultBean.setdShareholderAccount(-dShareHolderAccount);
		objBalanceSheetResultBean.setlShareholderAccount(lShareHolderAccount);

		double dLoanFacility = 0.0;
		List<BalanceSheetBean> lLoanFacility = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("2000".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());

						dLoanFacility += objAhlist.getAmount();
						lLoanFacility.add(objBalanceSheetBeanTemp);
					}

			}
		}

		objBalanceSheetResultBean.setdLoanFacility(-dLoanFacility);
		objBalanceSheetResultBean.setlLoanFacility(lLoanFacility);

		double dEmployeeService = 0.0;
		List<BalanceSheetBean> lEmployeeService = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("2006".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("20060001".equals(objAhlist.getAccountHeadCode())) {
						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());

						dEmployeeService += objAhlist.getAmount();
						lEmployeeService.add(objBalanceSheetBeanTemp);
					}
				}

			}
		}

		objBalanceSheetResultBean.setdEmployeeBenefit(-dEmployeeService);
		objBalanceSheetResultBean.setlEmployeeBenefit(lEmployeeService);

		double dAccountPayable = 0.0;
		List<BalanceSheetBean> lAccountPayable = new ArrayList<>();
		it = hmBalancesheetMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("unchecked")
			Map.Entry<String, BalanceSheetBean> hmRow = it.next();

			if ("2001".equals(hmRow.getKey()) || "2002".equals(hmRow.getKey()) || "2003".equals(hmRow.getKey()) || "2004".equals(hmRow.getKey()) || "2005".equals(hmRow.getKey())
					|| "2009".equals(hmRow.getKey()) || "2010".equals(hmRow.getKey()) || "2011".equals(hmRow.getKey()) || "2012".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
					String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
					objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
					objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());
					dAccountPayable += objAhlist.getAmount();

					lAccountPayable.add(objBalanceSheetBeanTemp);
				}

			}

			if ("2006".equals(hmRow.getKey()) || "2007".equals(hmRow.getKey()) || "2008".equals(hmRow.getKey())) {
				BalanceSheetBean objVesselEquipBean = hmRow.getValue();

				List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
				for (BalanceSheetBean objAhlist : lAhlist) {
					if ("20060002".equals(objAhlist.getAccountHeadCode()) || "20060003".equals(objAhlist.getAccountHeadCode()) || "20060004".equals(objAhlist.getAccountHeadCode())
							|| "20060005".equals(objAhlist.getAccountHeadCode()) || "20060006".equals(objAhlist.getAccountHeadCode())
							|| "20070001".equals(objAhlist.getAccountHeadCode()) || objAhlist.getAccountHeadCode().startsWith("2008")) {

						BalanceSheetBean objBalanceSheetBeanTemp = new BalanceSheetBean();
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();
						objBalanceSheetBeanTemp.setAccountHeadName(sAcctCodeName);
						objBalanceSheetBeanTemp.setAmount(-objAhlist.getAmount());
						dAccountPayable += objAhlist.getAmount();
						lAccountPayable.add(objBalanceSheetBeanTemp);
					}
				}

			}
		}

		objBalanceSheetResultBean.setdAccountPayable(-dAccountPayable);
		objBalanceSheetResultBean.setlAccountPayable(lAccountPayable);
		try {
			BalanceSheetBean beanLog = new BalanceSheetBean();
			auditLogDao.auditLogForInsertList(beanLog,"F0290","","Generate");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBalanceSheetResultBean;
	}

	@Override
	public boolean exportBSExcel(String sFilePath, BalanceSheetBean objBalanceSheetBean) {

		Map<String, BalanceSheetBean> hmBalancesheetMap = objBalanceSheetDao.getBalanceSheetReportList(objBalanceSheetBean);
		
		List<BalanceSheetBean> Balancesheetreport = objBalanceSheetDao.getReportBSSPLExcel(objBalanceSheetBean);
		
		String Formcode = "F0290";
		String Exporttype=".xls";
		String ExportName="BalanceSheet";
		

		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_LEFT);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style2.setAlignment(my_style.ALIGN_RIGHT);
			my_style2.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style2.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);
			my_style2.setFont(font2);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style3.setAlignment(my_style.ALIGN_CENTER);
			my_style3.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style3.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style3.setFont(font3);

			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style4.setAlignment(my_style.ALIGN_LEFT);
			my_style4.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);
			my_style4.setFont(font4);

			HSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style5.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style5.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style5.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style5.setAlignment(my_style.ALIGN_RIGHT);
			my_style5.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font5.setFontHeightInPoints((short) 10);
			my_style5.setFont(font5);
			
			HSSFCellStyle my_style_green = workbook.createCellStyle();
			my_style_green.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_green.setAlignment(my_style.ALIGN_LEFT);
			
			
			
			HSSFCellStyle my_style_green_right_align = workbook.createCellStyle();
			my_style_green_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setAlignment(my_style.ALIGN_RIGHT);
			my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			Font font_green = workbook.createFont();
			font_green.setColor(HSSFColor.BLACK.index);
			font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green.setFont(font_green);
			font_green.setColor(HSSFColor.BLACK.index);
			font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green_right_align.setFont(font_green);

			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Balance Sheet");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			// setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, (HashMap<String, BalanceSheetBean>) hmBalancesheetMap, Balancesheetreport, my_style, my_style1, my_style2, my_style3, my_style4, my_style5,my_style_green_right_align,objBalanceSheetBean);

			for (int i = 0; i < 12; i++) {
				excelSheet.autoSizeColumn(i);
			}
			excelSheet.autoSizeColumn(7);
			excelSheet.autoSizeColumn(8);

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			try {
				BalanceSheetBean beanLog = new BalanceSheetBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0290","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 1));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("BALANCE SHEET");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Group Head");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Sub Group Account");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Account head");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Balance");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, HashMap<String, BalanceSheetBean> hmBalanceSheetMap, List<BalanceSheetBean> Balancesheetreport, HSSFCellStyle my_style,
			HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3, HSSFCellStyle my_style4, HSSFCellStyle my_style5, HSSFCellStyle my_style_green_right_align,BalanceSheetBean objBalanceSheetBean) {
		try {

			Iterator<Entry<String, BalanceSheetBean>> it = hmBalanceSheetMap.entrySet().iterator();

			// Row 2
			Row row2 = excelSheet.createRow((short) 2);
			row2.setHeight((short) 350);
			Cell cell20 = row2.createCell(0);
			cell20.setCellStyle(my_style);
			cell20.setCellValue("ASSET");

			Cell cell21 = row2.createCell(1);
			cell21.setCellStyle(my_style);
			cell21.setCellValue("AMOUNT(USD)");

			// Row 3
			Row row3 = excelSheet.createRow((short) 3);
			row3.setHeight((short) 350);
			Cell cell30 = row3.createCell(0);
			cell30.setCellStyle(my_style);
			cell30.setCellValue("Non-Current Assets");
			Cell cell31 = row3.createCell(1);
			cell31.setCellStyle(my_style);

			//
			// Cell cell307 = row3.createCell(7);
			// cell307.setCellStyle(my_style);
			// cell307.setCellValue("Assets");
			// Cell cell318 = row3.createCell(8);
			// cell318.setCellStyle(my_style);

			// Row 4
			Row row4 = excelSheet.createRow((short) 4);
			row4.setHeight((short) 350);
			Cell cell40 = row4.createCell(0);
			cell40.setCellStyle(my_style3);
			cell40.setCellValue("Vessels and Equipment - ( A )");

			Cell cell41 = row4.createCell(1);
			cell41.setCellStyle(my_style_green_right_align);

			// Row for Vessels and Equipment
			int counter = 5;
			double dVesselEquipmentTotal = 0.0, dInvestmentTotal = 0.0, dInventoryTotal = 0.0, dAccReceivableTotal = 0.0, dCashbankTotal = 0.0;
			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("1000".equals(hmRow.getKey()) || "1001".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();
					dVesselEquipmentTotal += objVesselEquipBean.getGroupAmount();
					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						Row rowAH = excelSheet.createRow((short) counter++);
						rowAH.setHeight((short) 350);
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						Cell cellAH0 = rowAH.createCell(0);
						cellAH0.setCellStyle(my_style4);
						cellAH0.setCellValue(sAcctCodeName);

						Cell cellAH1 = rowAH.createCell(1);
						cellAH1.setCellStyle(my_style_green_right_align);
						cellAH1.setCellValue(objAhlist.getAmount());
					}

				}

			}
			cell41.setCellValue(dVesselEquipmentTotal);

			// Row for investments
			Row row5 = excelSheet.createRow((short) counter++);
			row5.setHeight((short) 350);

			Cell cell50 = row5.createCell(0);
			cell50.setCellStyle(my_style3);
			cell50.setCellValue("Investment - ( B )");

			Cell cell51 = row5.createCell(1);
			cell51.setCellStyle(my_style_green_right_align);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("1011".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();
					dInvestmentTotal += objVesselEquipBean.getGroupAmount();
					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						Row rowAH = excelSheet.createRow((short) counter++);
						rowAH.setHeight((short) 350);
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						Cell cellAH0 = rowAH.createCell(0);
						cellAH0.setCellStyle(my_style4);
						cellAH0.setCellValue(sAcctCodeName);

						Cell cellAH1 = rowAH.createCell(1);
						cellAH1.setCellStyle(my_style_green_right_align);
						cellAH1.setCellValue(objAhlist.getAmount());
					}

				}

			}
			cell51.setCellValue(dInvestmentTotal);

			// Total row for non - current asset

			Row row6 = excelSheet.createRow((short) counter++);
			row6.setHeight((short) 350);
			Cell cell60 = row6.createCell(0);
			cell60.setCellStyle(my_style);
			cell60.setCellValue("TOTAL C= A+B");

			Cell cell61 = row6.createCell(1);
			cell61.setCellStyle(my_style_green_right_align);
			cell61.setCellValue(dInvestmentTotal + dVesselEquipmentTotal);

			// Empty row
			Row row7 = excelSheet.createRow((short) counter++);
			row7.setHeight((short) 350);

			// Current asset row heading
			Row row8 = excelSheet.createRow((short) counter++);
			row8.setHeight((short) 350);
			Cell cell80 = row8.createCell(0);
			cell80.setCellStyle(my_style);
			cell80.setCellValue("Current Assets");
			Cell cell81 = row8.createCell(1);
			cell81.setCellStyle(my_style_green_right_align);

			// Row for Inventory
			Row row9 = excelSheet.createRow((short) counter++);
			row9.setHeight((short) 350);

			Cell cell90 = row9.createCell(0);
			cell90.setCellStyle(my_style3);
			cell90.setCellValue("Inventories - ( D )");

			Cell cell91 = row9.createCell(1);
			cell91.setCellStyle(my_style_green_right_align);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("1005".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();
					dInventoryTotal += objVesselEquipBean.getGroupAmount();
					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						Row rowAH = excelSheet.createRow((short) counter++);
						rowAH.setHeight((short) 350);
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						Cell cellAH0 = rowAH.createCell(0);
						cellAH0.setCellStyle(my_style4);
						cellAH0.setCellValue(sAcctCodeName);

						Cell cellAH1 = rowAH.createCell(1);
						cellAH1.setCellStyle(my_style_green_right_align);
						cellAH1.setCellValue(objAhlist.getAmount());
					}

				}

			}
			cell91.setCellValue(dInventoryTotal);

			//

			// Row for Accounts Receivables and Prepayments
			Row row10 = excelSheet.createRow((short) counter++);
			row10.setHeight((short) 350);

			Cell cell100 = row10.createCell(0);
			cell100.setCellStyle(my_style3);
			cell100.setCellValue("Accounts Receivables and Prepayments - ( E )");

			Cell cell101 = row10.createCell(1);
			cell101.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("1004".equals(hmRow.getKey()) || "1006".equals(hmRow.getKey()) || "1007".equals(hmRow.getKey()) || "1008".equals(hmRow.getKey())
						|| "1009".equals(hmRow.getKey()) || "1010".equals(hmRow.getKey()) || "1012".equals(hmRow.getKey()) || "1013".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();
					dAccReceivableTotal += objVesselEquipBean.getGroupAmount();
					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						Row rowAH = excelSheet.createRow((short) counter++);
						rowAH.setHeight((short) 350);
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						Cell cellAH0 = rowAH.createCell(0);
						cellAH0.setCellStyle(my_style4);
						cellAH0.setCellValue(sAcctCodeName);

						Cell cellAH1 = rowAH.createCell(1);
						cellAH1.setCellStyle(my_style_green_right_align);
						cellAH1.setCellValue(objAhlist.getAmount());
					}

				}

			}
			cell101.setCellValue(dAccReceivableTotal);

			// Row for Bank Balances and Cash - ( F )
			Row row11 = excelSheet.createRow((short) counter++);
			row11.setHeight((short) 350);

			Cell cell110 = row11.createCell(0);
			cell110.setCellStyle(my_style3);
			cell110.setCellValue("Bank Balances and Cash - ( F )");

			Cell cell111 = row11.createCell(1);
			cell111.setCellStyle(my_style_green_right_align);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("1002".equals(hmRow.getKey()) || "1003".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();
					dCashbankTotal += objVesselEquipBean.getGroupAmount();
					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						Row rowAH = excelSheet.createRow((short) counter++);
						rowAH.setHeight((short) 350);
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						Cell cellAH0 = rowAH.createCell(0);
						cellAH0.setCellStyle(my_style4);
						cellAH0.setCellValue(sAcctCodeName);

						Cell cellAH1 = rowAH.createCell(1);
						cellAH1.setCellStyle(my_style_green_right_align);
						cellAH1.setCellValue(objAhlist.getAmount());
					}

				}

			}
			cell111.setCellValue(dCashbankTotal);

			// total for current asset

			// Total row for non - current asset

			Row row12 = excelSheet.createRow((short) counter++);
			row12.setHeight((short) 350);
			Cell cell120 = row12.createCell(0);
			cell120.setCellStyle(my_style);
			cell120.setCellValue("TOTAL G= D+E+F");

			Cell cell121 = row12.createCell(1);
			cell121.setCellStyle(my_style_green_right_align);
			cell121.setCellValue(dInventoryTotal + dAccReceivableTotal + dCashbankTotal);

			// Empty row
			Row row13 = excelSheet.createRow((short) counter++);
			row13.setHeight((short) 350);

			Row row14 = excelSheet.createRow((short) counter++);
			row14.setHeight((short) 350);
			Cell cell140 = row14.createCell(0);
			cell140.setCellStyle(my_style);
			cell140.setCellValue("TOTAL ASSET (C+G)");
			
			
			

			Cell cell141 = row14.createCell(1);
			cell141.setCellStyle(my_style_green_right_align);
			cell141.setCellValue(dInventoryTotal + dAccReceivableTotal + dCashbankTotal + dVesselEquipmentTotal + dInvestmentTotal);

			// Empty row
			Row row15 = excelSheet.createRow((short) counter++);
			row15.setHeight((short) 350);

			// EQUITY AND LIABLITY

			Row row16 = excelSheet.createRow((short) 2);
			row16.setHeight((short) 350);
			Cell cell160 = row16.createCell(0);
			cell160.setCellStyle(my_style);
			cell160.setCellValue("EQUITY AND LIABILITY");

			Cell cell161 = row16.createCell(1);
			cell161.setCellStyle(my_style);

			Row row17 = excelSheet.createRow((short) 2);
			row17.setHeight((short) 350);
			Cell cell170 = row17.createCell(0);
			cell170.setCellStyle(my_style);
			cell170.setCellValue("Equity");

			Cell cell171 = row17.createCell(1);
			cell171.setCellStyle(my_style);

			// Equity and Liablity side
			// Row for Share Capital - ( A )
			double dShareCapital = 0.0, dStatReserve = 0.0, dRetainedEarning = 0.0, dPartnerAccount = 0.0, dShareholderAccount = 0.0;
			Row row18 = excelSheet.createRow((short) counter++);
			row18.setHeight((short) 350);

			Cell cell180 = row18.createCell(0);
			cell180.setCellStyle(my_style3);
			cell180.setCellValue("Share Capital - ( A )");

			Cell cell181 = row18.createCell(1);
			cell181.setCellStyle(my_style_green_right_align);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("3000".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();

					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						if ("30000001".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style_green_right_align);
							cellAH1.setCellValue(-objAhlist.getAmount());
							dShareCapital += objAhlist.getAmount();
						}
					}

				}

			}
			cell181.setCellValue(-dShareCapital);

			// Statutory Reserve - ( B ) side

			Row row19 = excelSheet.createRow((short) counter++);
			row19.setHeight((short) 350);

			Cell cell190 = row19.createCell(0);
			cell190.setCellStyle(my_style3);
			cell190.setCellValue("Statutory Reserve - ( B )");

			Cell cell191 = row19.createCell(1);
			cell191.setCellStyle(my_style_green_right_align);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("3000".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();

					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						if ("30000002".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style_green_right_align);
							cellAH1.setCellValue(-objAhlist.getAmount());
							dStatReserve += objAhlist.getAmount();
						}
					}

				}

			}
			cell191.setCellValue(-dStatReserve);

			// Retained Earnings - ( C ) side

			Row row20 = excelSheet.createRow((short) counter++);
			row20.setHeight((short) 350);

			Cell cell200 = row20.createCell(0);
			cell200.setCellStyle(my_style3);
			cell200.setCellValue("Retained Earnings - ( C )");

			Cell cell201 = row20.createCell(1);
			cell201.setCellStyle(my_style_green_right_align);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("3000".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();

					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						if ("30000003".equals(objAhlist.getAccountHeadCode()) || "30000004".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style_green_right_align);
							cellAH1.setCellValue(-objAhlist.getAmount());
							dRetainedEarning += objAhlist.getAmount();
						}
					}

				}

			}

			it = hmBalanceSheetMap.entrySet().iterator();
			double reladata = 0.0;
			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ((hmRow.getKey()).startsWith("40") || (hmRow.getKey()).startsWith("50") || (hmRow.getKey()).startsWith("70") || (hmRow.getKey()).startsWith("60")
						|| (hmRow.getKey()).startsWith("80") || (hmRow.getKey()).startsWith("90")) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();

					reladata = reladata + objVesselEquipBean.getGroupAmount();
					dRetainedEarning = dRetainedEarning + objVesselEquipBean.getGroupAmount();

				}

			}
			Row rowCAH = excelSheet.createRow((short) counter++);
			rowCAH.setHeight((short) 350);
			Cell cellAHc0 = rowCAH.createCell(0);
			cellAHc0.setCellStyle(my_style4);
			cellAHc0.setCellValue("NEW - CURRENT RESULTS");

			Cell cellACH1 = rowCAH.createCell(1);
			cellACH1.setCellStyle(my_style_green_right_align);
			cellACH1.setCellValue(-reladata);

			cell201.setCellValue(-dRetainedEarning);

			// Partners Account - ( D ) side

			Row row21 = excelSheet.createRow((short) counter++);
			row21.setHeight((short) 350);

			Cell cell210 = row21.createCell(0);
			cell210.setCellStyle(my_style3);
			cell210.setCellValue("Partners Account - ( D )");

			Cell cell211 = row21.createCell(1);
			cell211.setCellStyle(my_style_green_right_align);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("3001".equals(hmRow.getKey()) || "3000".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();

					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						if ("30010001".equals(objAhlist.getAccountHeadCode()) || "30010002".equals(objAhlist.getAccountHeadCode())
								|| "30010003".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style_green_right_align);
							cellAH1.setCellValue(-objAhlist.getAmount());
							dPartnerAccount += objAhlist.getAmount();
						}
					}

				}

			}
			cell211.setCellValue(-dPartnerAccount);

			// Partners Account - ( D ) side

			Row row22 = excelSheet.createRow((short) counter++);
			row22.setHeight((short) 350);

			Cell cell220 = row22.createCell(0);
			cell220.setCellStyle(my_style3);
			cell220.setCellValue("Shareholders Account - ( E )");

			Cell cell221 = row22.createCell(1);
			cell221.setCellStyle(my_style_green_right_align);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("3001".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();

					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						if ("30010004".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style_green_right_align);
							cellAH1.setCellValue(-objAhlist.getAmount());
							dShareholderAccount += objAhlist.getAmount();
						}
					}

				}

			}

			cell221.setCellValue(-dShareholderAccount);

			// Empty row
			Row row23 = excelSheet.createRow((short) counter++);
			row23.setHeight((short) 350);

			Row row24 = excelSheet.createRow((short) counter++);
			row24.setHeight((short) 350);
			Cell cell240 = row24.createCell(0);
			cell240.setCellStyle(my_style);
			cell240.setCellValue("TOTAL EQUITY F = (A+B+C+D+E)");

			Cell cell241 = row24.createCell(1);
			cell241.setCellStyle(my_style_green_right_align);
			cell241.setCellValue(-dShareCapital - dStatReserve - dRetainedEarning - dPartnerAccount - dShareholderAccount);

			// Empty row
			Row row25 = excelSheet.createRow((short) counter++);
			row25.setHeight((short) 350);

			Row row26 = excelSheet.createRow((short) 2);
			row26.setHeight((short) 350);
			Cell cell260 = row26.createCell(0);
			cell260.setCellStyle(my_style);
			cell260.setCellValue("Non-Current Liabilities");

			Cell cell261 = row26.createCell(1);
			cell261.setCellStyle(my_style);

			// Loan Facility From Bank - ( G) side
			double dLoanFacility = 0.0, dEmployeeBenefit = 0.0;
			Row row27 = excelSheet.createRow((short) counter++);
			row27.setHeight((short) 350);

			Cell cell270 = row27.createCell(0);
			cell270.setCellStyle(my_style3);
			cell270.setCellValue("Loan Facility From Bank - ( G)");

			Cell cell271 = row27.createCell(1);
			cell271.setCellStyle(my_style_green_right_align);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("2000".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();

					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						//if ("20000001".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style_green_right_align);
							cellAH1.setCellValue(-objAhlist.getAmount());
							dLoanFacility += objAhlist.getAmount();
					//	}
					}

				}

			}

			cell271.setCellValue(-dLoanFacility);

			Row row28 = excelSheet.createRow((short) counter++);
			row28.setHeight((short) 350);

			Cell cell280 = row28.createCell(0);
			cell280.setCellStyle(my_style3);
			cell280.setCellValue("Employees End of Service Benefit - ( H )");

			Cell cell281 = row28.createCell(1);
			cell281.setCellStyle(my_style_green_right_align);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("2006".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();

					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						if ("20060001".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style_green_right_align);
							cellAH1.setCellValue(-objAhlist.getAmount());
							dEmployeeBenefit += objAhlist.getAmount();
						}
					}

				}

			}

			cell281.setCellValue(-dEmployeeBenefit);

			Row row29 = excelSheet.createRow((short) counter++);
			row29.setHeight((short) 350);
			Cell cell290 = row29.createCell(0);
			cell290.setCellStyle(my_style);
			cell290.setCellValue("NON CURRENT LIABILITIES I = (G + H)");

			Cell cell291 = row29.createCell(1);
			cell291.setCellStyle(my_style_green_right_align);
			cell291.setCellValue(-dLoanFacility - dEmployeeBenefit);

			// Empty row
			Row row30 = excelSheet.createRow((short) counter++);
			row30.setHeight((short) 350);

			Row row31 = excelSheet.createRow((short) 2);
			row31.setHeight((short) 350);
			Cell cell310 = row31.createCell(0);
			cell310.setCellStyle(my_style);
			cell310.setCellValue("Current Liabilities");

			Cell cell311 = row31.createCell(1);
			cell311.setCellStyle(my_style);

			// Loan Facility From Bank - ( G) side
			double dAccountPayable = 0.0;
			Row row32 = excelSheet.createRow((short) counter++);
			row32.setHeight((short) 350);

			Cell cell320 = row32.createCell(0);
			cell320.setCellStyle(my_style3);
			cell320.setCellValue("Accounts Payable and Accruals - J");

			Cell cell321 = row32.createCell(1);
			cell321.setCellStyle(my_style_green_right_align);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, BalanceSheetBean> hmRow = it.next();
				//System.out.println(hmRow.getKey() + " = " + hmRow.getValue());

				if ("2001".equals(hmRow.getKey()) || "2002".equals(hmRow.getKey()) || "2003".equals(hmRow.getKey()) || "2004".equals(hmRow.getKey())
						|| "2005".equals(hmRow.getKey()) || "2009".equals(hmRow.getKey()) || "2010".equals(hmRow.getKey()) || "2011".equals(hmRow.getKey()) || "2012".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();

					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						Row rowAH = excelSheet.createRow((short) counter++);
						rowAH.setHeight((short) 350);
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						Cell cellAH0 = rowAH.createCell(0);
						cellAH0.setCellStyle(my_style4);
						cellAH0.setCellValue(sAcctCodeName);

						Cell cellAH1 = rowAH.createCell(1);
						cellAH1.setCellStyle(my_style_green_right_align);
						cellAH1.setCellValue(-objAhlist.getAmount());
						dAccountPayable += objAhlist.getAmount();
					}

				}

				if ("2006".equals(hmRow.getKey()) || "2007".equals(hmRow.getKey()) || "2008".equals(hmRow.getKey())) {
					BalanceSheetBean objVesselEquipBean = hmRow.getValue();

					List<BalanceSheetBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (BalanceSheetBean objAhlist : lAhlist) {
						if ("20060002".equals(objAhlist.getAccountHeadCode()) || "20060003".equals(objAhlist.getAccountHeadCode())
								|| "20060004".equals(objAhlist.getAccountHeadCode()) || "20060005".equals(objAhlist.getAccountHeadCode())
								|| "20060006".equals(objAhlist.getAccountHeadCode()) || "20070001".equals(objAhlist.getAccountHeadCode())
								|| objAhlist.getAccountHeadCode().startsWith("2008")) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style_green_right_align);
							cellAH1.setCellValue(-objAhlist.getAmount());
							dAccountPayable += objAhlist.getAmount();
						}
					}

				}
			}

			cell321.setCellValue(-dAccountPayable);

			Row row33 = excelSheet.createRow((short) counter++);
			row33.setHeight((short) 350);
			Cell cell330 = row33.createCell(0);
			cell330.setCellStyle(my_style);
			cell330.setCellValue("Total K = J ");

			Cell cell331 = row33.createCell(1);
			cell331.setCellStyle(my_style_green_right_align);
			cell331.setCellValue(-dAccountPayable);

			// Empty row
			Row row34 = excelSheet.createRow((short) counter++);
			row34.setHeight((short) 350);

			Row row35 = excelSheet.createRow((short) counter++);
			row35.setHeight((short) 350);
			Cell cell350 = row35.createCell(0);
			cell350.setCellStyle(my_style);
			cell350.setCellValue("Total Liability L = (I + K) ");

			Cell cell351 = row35.createCell(1);
			cell351.setCellStyle(my_style_green_right_align);
			cell351.setCellValue(-dLoanFacility - dEmployeeBenefit - dAccountPayable);

			// Empty row
			Row row36 = excelSheet.createRow((short) counter++);
			row36.setHeight((short) 350);

			Row row37 = excelSheet.createRow((short) counter++);
			row37.setHeight((short) 350);
			Cell cell370 = row37.createCell(0);
			cell370.setCellStyle(my_style);
			cell370.setCellValue("TOTAL EQUITY AND LIABILITIES : ( F + L ) ");

			Cell cell371 = row37.createCell(1);
			cell371.setCellStyle(my_style_green_right_align);
			cell371.setCellValue(-dLoanFacility - dEmployeeBenefit - dAccountPayable - dShareCapital - dStatReserve - dRetainedEarning - dPartnerAccount - dShareholderAccount);
int checkgroup=5;
Row usdRow = excelSheet.getRow(checkgroup);
Cell usdCell = usdRow.createCell(7);
usdCell.setCellStyle(my_style3);
usdCell.setCellValue("ASSETS");

//if(objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029") || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0033") || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
Cell nCell = usdRow.createCell(8);
nCell.setCellStyle(my_style3);
nCell.setCellValue(" ");
//}
checkgroup++;

NumberFormat nf = NumberFormat.getNumberInstance(Locale.US);
DecimalFormat d = new DecimalFormat("#");
if(objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029") || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0033") || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
Cell vCell = usdRow.createCell(9);
vCell.setCellStyle(my_style3);
vCell.setCellValue("MYR k");
}else{
	Cell vCell = usdRow.createCell(9);
	vCell.setCellStyle(my_style3);
	vCell.setCellValue("USD k");
}
			for (BalanceSheetBean result : Balancesheetreport) {
				if(result.getGrouptype().equalsIgnoreCase("ASSETS")){

					
				Row usdRow6 = excelSheet.getRow(checkgroup);
				
		        	Cell cell12 = usdRow6.createCell(7);
					cell12.setCellStyle(my_style_green_right_align);
					cell12.setCellValue(result.getDescription());
					
					Cell cell123 = usdRow6.createCell(8);
					cell123.setCellStyle(my_style_green_right_align);
					cell123.setCellValue(result.getTotal());
					
					Cell cell1234 = usdRow6.createCell(9);
					cell1234.setCellStyle(my_style_green_right_align);
					cell1234.setCellValue(nf.format(Math.round(result.getTotal()/1000)));
					
				
					
					checkgroup++;
				}
			}
				/**/
			 Row usdRow67 = excelSheet.getRow(checkgroup);
				Cell usdCell4 = usdRow67.createCell(7);
				usdCell4.setCellStyle(my_style3);
				usdCell4.setCellValue("LIABILITIES");
			//	if(objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029") || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0033") || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				Cell usdCell46 = usdRow67.createCell(8);
				usdCell46.setCellStyle(my_style3);
				usdCell46.setCellValue("");
			//	}
				if(objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029") || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0033") || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				Cell vCell45 = usdRow67.createCell(9);
				vCell45.setCellStyle(my_style3);
				vCell45.setCellValue("MYR k");
				}else{
					Cell vCell45 = usdRow67.createCell(9);
					vCell45.setCellStyle(my_style3);
					vCell45.setCellValue("USD k");
				}
				checkgroup++;
			for (BalanceSheetBean result : Balancesheetreport) {
				 if(result.getGrouptype().equalsIgnoreCase("LIABILITIES")){
					
					
					Row usdRow6 = excelSheet.getRow(checkgroup);
					
			        	Cell cell12 = usdRow6.createCell(7);
						cell12.setCellStyle(my_style_green_right_align);
						cell12.setCellValue(result.getDescription());
						
						Cell cell123 = usdRow6.createCell(8);
						cell123.setCellStyle(my_style_green_right_align);
						cell123.setCellValue(result.getTotal());
						
						Cell cell1234 = usdRow6.createCell(9);
						cell1234.setCellStyle(my_style_green_right_align);
						cell1234.setCellValue(nf.format(Math.round(result.getTotal()/1000)));
						
						checkgroup++;
					
					
				}

			
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*
	 * public void setExcelRows(HSSFSheet excelSheet, List<BalanceSheetBean>
	 * lBalanceSheetList, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
	 * int record = 3, sno = 1; int firstRow = 0, firstSgRow = 0, firstAhRow =
	 * 0; int lastRow = 0; try {
	 * 
	 * for (BalanceSheetBean objBalanceSheetBean : lBalanceSheetList) { Row row
	 * = excelSheet.createRow((short) record++); row.setHeight((short) 350); for
	 * (int i = 0; i < 7; i++) { excelSheet.autoSizeColumn(i); }
	 * 
	 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style2);
	 * cell0.setCellValue(sno++);
	 * 
	 * String sGroupHead = objBalanceSheetBean.getGroupHeadCode() + "-" +
	 * objBalanceSheetBean.getGroupHeadName(); Cell cell1 = row.createCell(1);
	 * cell1.setCellStyle(my_style2);
	 * cell1.setCellValue(checkNullValue(sGroupHead));
	 * row.createCell(2).setCellStyle(my_style2);
	 * row.createCell(3).setCellStyle(my_style2);
	 * 
	 * Cell cell4 = row.createCell(4); cell4.setCellStyle(my_style2);
	 * cell4.setCellValue(objBalanceSheetBean.getBalance()); firstRow = record;
	 * 
	 * if (objBalanceSheetBean.getlSubGroupLevelList().size() > 0) { for
	 * (BalanceSheetBean objBalanceSheetSGBean :
	 * objBalanceSheetBean.getlSubGroupLevelList()) { Row rowsg =
	 * excelSheet.createRow((short) record++); rowsg.setHeight((short) 350);
	 * firstSgRow = record; Cell cellsg0 = rowsg.createCell(0);
	 * cellsg0.setCellStyle(my_style2); cellsg0.setCellValue(sno++);
	 * 
	 * String sSubGroupCode = objBalanceSheetSGBean.getGroupHeadCode() + "-" +
	 * objBalanceSheetSGBean.getGroupHeadName(); Cell cellsg2 =
	 * rowsg.createCell(2); cellsg2.setCellStyle(my_style2);
	 * cellsg2.setCellValue(checkNullValue(sSubGroupCode));
	 * 
	 * rowsg.createCell(1).setCellStyle(my_style2);
	 * rowsg.createCell(3).setCellStyle(my_style2);
	 * 
	 * Cell cellsg4 = rowsg.createCell(4); cellsg4.setCellStyle(my_style2);
	 * cellsg4.setCellValue(objBalanceSheetSGBean.getBalance());
	 * 
	 * if (objBalanceSheetSGBean.getlAccountHeadLevelList().size() > 0) { for
	 * (BalanceSheetBean objBalanceSheetAHBean :
	 * objBalanceSheetSGBean.getlAccountHeadLevelList()) { firstAhRow = record;
	 * Row rowah = excelSheet.createRow((short) record++);
	 * rowah.setHeight((short) 350);
	 * 
	 * Cell cellah0 = rowah.createCell(0); cellah0.setCellStyle(my_style2);
	 * cellah0.setCellValue(sno++);
	 * 
	 * rowah.createCell(1).setCellStyle(my_style2);
	 * rowah.createCell(2).setCellStyle(my_style2);
	 * 
	 * String sAccountHeadCode = objBalanceSheetAHBean.getGroupHeadCode() + "-"
	 * + objBalanceSheetAHBean.getGroupHeadName(); Cell cellah3 =
	 * rowah.createCell(3); cellah3.setCellStyle(my_style2);
	 * cellah3.setCellValue(checkNullValue(sAccountHeadCode));
	 * 
	 * Cell cellah4 = rowah.createCell(4); cellah4.setCellStyle(my_style2);
	 * cellah4.setCellValue(objBalanceSheetAHBean.getBalance());
	 * 
	 * lastRow = record; excelSheet.groupRow(firstAhRow, lastRow);
	 * excelSheet.setRowGroupCollapsed(firstAhRow, true); } } lastRow = record;
	 * excelSheet.groupRow(firstSgRow, lastRow);
	 * excelSheet.setRowGroupCollapsed(firstSgRow, true); }
	 * 
	 * } lastRow = record; excelSheet.groupRow(firstRow, lastRow);
	 * excelSheet.setRowGroupCollapsed(firstRow, true); } } catch (Exception e)
	 * { e.printStackTrace(); } }
	 */

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/BalanceSheet.xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/BalanceSheet.xls";
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return url;
	}

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	@Override
	public List<BalanceSheetBean> getReportBS(BalanceSheetBean objBalanceSheetBean) {
		// TODO Auto-generated method stub
		return objBalanceSheetDao.getReportBS(objBalanceSheetBean);

	}

}
