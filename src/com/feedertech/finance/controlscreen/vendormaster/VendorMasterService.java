package com.feedertech.finance.controlscreen.vendormaster;

import java.util.List;

import com.feedertech.common.model.CustomMasterBean;

public interface VendorMasterService {

	public boolean sInsertVendorMasterDetails(VendorMasterDTOBean objBean) throws Exception;

	public VendorMasterResultBean sUpdateVendorMasterDetails(VendorMasterDTOBean objBean) throws Exception;

	public boolean sDeleteVendorMasterDetails(String vendorCode) throws Exception;

	public VendorMasterDTOBean sgetEditVendorList(String vendorCode) throws Exception;

	public List getVendorMaterList() throws Exception;

	public List getCurrencyList() throws Exception;

	public List getCountryList() throws Exception;

	public double getExchangerate(String currencyCode) throws Exception;
	
	public VendorMasterResultBean checkVesselOperatorExists(String vendorCode) throws Exception;

	public void excelExport(VendorMasterResultBean objWholeData, String exportFilesPath, String fileNme);

	public void insertFiles(String vendorCode, String originalFilename, String filepath);

	public String getVendorCode(String vendorShortName);

	public boolean delete(VendorMasterDTOBean objvendor);

	public List getCountryCodeList() throws Exception;
	
	public boolean checkVendorExist(VendorMasterBean vendorMasterBean) throws Exception;
	
	public boolean checkVendorNameExist(VendorMasterBean vendorMasterBean) throws Exception;

}
