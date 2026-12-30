package com.feedertech.salesmktg.porttariffDetails;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.CustomException;

public interface PortTariffDetailsDAO {

	public List<PortTariffDetailsBean> getVessel(String formCode, String userId);

	public List<PortTariffDetailsBean> getVoyage(String vessel);

	public List<PortTariffDetailsBean> getPort(String voyage);
	
	public List<PortTariffDetailsBean> getVesselNew(String formCode, String userId);

	public List<PortTariffDetailsBean> getVoyageNew(String vessel);

	public List<PortTariffDetailsBean> getPortNew(String voyage);

	public List<PortTariffDetailsBean> getPortSeq(String voyage, String port);

	public List<PortTariffDetailsBean> getDetails(PortTariffDetailsBean bean);
	
	public List<PortTariffDetailsBean> getDetailsNew(PortTariffDetailsBean bean);

	public List testCalculation(PortTariffDetailsBean bean);

	public ArrayList<CalcTariffBean> doSearch(PortTariffDetailsBean bean);
	
	public ArrayList<CalcTariffBean> searchPortTariffCalcNew(PortTariffDetailsBean bean);

	public List<PortTariffDetailsBean> editDetails(String code);
	
	public List<PortTariffDetailsBean> editDetailsNew(String code);

	public boolean insertPortTariff(PortTariffDetailsBean bean);
	
	public boolean insertPortTariffCalc(PortTariffDetailsBean bean);

	public boolean updatePortTariff(PortTariffDetailsBean bean);

	public void deletePortTariff(String code);
	
	public void deletePortTariffNew(String code);

	public List<PortTariffDetailsBean> getPortDetails(PortTariffDetailsBean bean);

	public List<PortTariffDetailsBean> getPortDetailsOld(PortTariffDetailsBean bean);

	public List getNewPorttariff(PortTariffDetailsBean bean);

	public List getSHBSHKPorttariff(PortTariffDetailsBean bean);

	public List getSOHARPorttariff(PortTariffDetailsBean bean);

	public String getExcelHeading(String port);

	public List<PortTariffDetailsBean> getExcelPortDetails(String vessel, String voyage);
	
	public PortTariffDetailsResultBean saveEstimate(CalcTariffBean   code);

	public boolean  refreshdata(List<PortTariffDetailsBean> objlist,String vessel,String voyage);
	
	public boolean  savePortCostRefreshdetails(List<PortTariffDetailsBean> objlist);
	
	public List<PortTariffDetailsBean>  getVoyageCompletedLast15Days();

	public PortTariffDetailsBean getportCostAmt(String port, String vesselID);

	public List<PortTariffDetailsBean> editDetails1(PortTariffDetailsBean obj);
	
	public List<CalcTariffBean> thcCalc(String vessel, String voyage);
	
	public PortTariffDetailsResultBean saveEstimateTHC(CalcTariffBean   code);

	public List<CalcTariffBean> otherCostCalc(String vessel, String voyage);
	
	public PortTariffDetailsResultBean saveEstimateOtherCost(CalcTariffBean   code);

	public boolean updatePortTariffCalc(PortTariffDetailsBean bean);
	
	public PortTariffDetailsResultBean checkShiftBooking(CalcTariffBean code,String approveFrom) throws CustomException;

}
