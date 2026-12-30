package com.feedertech.salesmktg.porttariffDetails;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.CustomException;

public interface PortTariffDetailsService {
	public List<PortTariffDetailsBean> getVessel(String formCode);

	public List<PortTariffDetailsBean> getVoyage(String vessel);
	
	public  PortTariffDetailsBean  getportCostAmt(String port, String vesselID);

	public List<PortTariffDetailsBean> getPort(String voyage);
	
	public List<PortTariffDetailsBean> getVesselNew(String formCode);

	public List<PortTariffDetailsBean> getVoyageNew(String vessel);

	public List<PortTariffDetailsBean> getPortNew(String voyage);

	public List<PortTariffDetailsBean> getPortSeq(String voyage, String port);

	public List<PortTariffDetailsBean> getDetails(PortTariffDetailsBean bean);
	
	public List<PortTariffDetailsBean> getDetailsNew(PortTariffDetailsBean bean);

	public List testCalculation(PortTariffDetailsBean bean);

	public ArrayList<CalcTariffBean> doSearch(PortTariffDetailsBean bean);
	
	public ArrayList<CalcTariffBean> searchPortTariffCalcNew(PortTariffDetailsBean bean);

	public boolean insertPortTariff(PortTariffDetailsBean bean);
	
	public boolean insertPortTariffCalc(PortTariffDetailsBean bean);

	public List<PortTariffDetailsBean> editDetails(String code);
	public List<PortTariffDetailsBean> editDetails1(PortTariffDetailsBean obj);

	public List<PortTariffDetailsBean> editDetailsNew(String code);

	public boolean updatePortTariff(PortTariffDetailsBean bean);
	
	public boolean updatePortTariffCalc(PortTariffDetailsBean bean);

	public void deletePortTariff(String code);
	
	public void deletePortTariffNew(String code);

	public List<PortTariffDetailsBean> getPortDetails(PortTariffDetailsBean bean);

	public List<PortTariffDetailsBean> getPortDetailsOld(PortTariffDetailsBean bean);

	public List getNewPorttariff(PortTariffDetailsBean bean);

	public void portTariffExcelExport(String path, String voyage, String vessel) throws CustomException;
	
	public PortTariffDetailsResultBean saveEstimate(CalcTariffBean tariffcode);

	public boolean  refreshdata(List<PortTariffDetailsBean> objlist,String vessel,String voyage);
	
	public boolean  savePortCostRefreshdetails(List<PortTariffDetailsBean> objlist);
	
	public List<PortTariffDetailsBean>  getVoyageCompletedLast15Days();

	public List<CalcTariffBean> thcCalc(String vessel, String voyage);
	
	public PortTariffDetailsResultBean saveEstimateTHC(CalcTariffBean tariffcode);

	public List<CalcTariffBean> otherCostCalc(String vessel, String voyage);
	
	public PortTariffDetailsResultBean saveEstimateOtherCost(CalcTariffBean tariffcode);
	
	public PortTariffDetailsResultBean checkShiftBooking(CalcTariffBean tariffcode,String approveFrom) throws CustomException;

}
