package com.feedertech.salesmktg.porttariffDetails;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.porttariff.PortTariffBean;

public interface PortTariffDetailExcelService {
	public String portTariffExcelExport(String path, String voyage, String vessel,String manaulCalcParam,List<PortTariffDetailsBean> objlist) throws CustomException;
	
	public boolean portTariffExcelExportapprove(String path, String voyage, String vessel,List<PortTariffDetailsBean> objlist,Integer portSeq,double amount) throws CustomException;

	public List<PortTariffBean> portTariffExcelExportCorrected(String path, String voyage, String vessel,List<PortTariffDetailsBean> objlist,Integer portSeq) throws CustomException;

	public void portTariffCalcExcelExport(String path, String tariffCode, List<PortTariffDetailsBean> objlist) throws CustomException; 

	public List<List> portTariffTest1(String voyage, String vessel, String port, String portseq,String expense) throws CustomException;
	public List<List> portTariffTest(String flag,String acctHdCode,String voyage, String vessel, String port, String portseq,String manaulCalcParam) throws CustomException;

	public List<List> portTariffTestNew(PortTariffDetailsBean bean) throws CustomException;

	public List<PortTariffDetailsBean> refreshPortTariff(String path, String voyage, String vessel,List<PortTariffDetailsBean> objlist, boolean refreshFlag) throws CustomException;

	public PortTariffDetailsBean portTariffExcelExportDA(String exportFilesPath, String voyage, String vessel, String port, List<PortTariffDetailsBean> objlist);

	public List<PortTariffDetailsBean> portTariffRefreshDA(String voyage, String vessel, String port, List<PortTariffDetailsBean> objlist);

}
