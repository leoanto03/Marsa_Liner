package com.feedertech.finance.controlscreen.vendormaster;

import java.util.List;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.util.CustomException;

/**
 * 
 * @author paragon
 *
 */
public interface VendorMasterDAO {

	public boolean sInsertVendorMasterDetails(VendorMasterDTOBean objBean);

	public VendorMasterResultBean sUpdateVendorMasterDetails(VendorMasterDTOBean objBean) throws CustomException;

	public boolean sDeleteVendorMasterDetails(String vendorCode);

	public VendorMasterDTOBean sgetEditVendorList(String vendorCode);

	public List getVendorMaterList();

	public List getCurrencyList();

	public List getCountryList();

	public double getExchangerate(String currencyCode);

	public VendorMasterResultBean checkVesselOperatorExists(String vendorCode);

	public void insertFiles(String vendorCode, String originalFilename, String filepath);

	public String getVendorCode(String vendorShortName);

	public boolean delete(VendorMasterDTOBean objvendor);

	public List getCountryCodeList();

	public boolean checkVendorExist(VendorMasterBean vendorMasterBean) throws Exception;
	
	public boolean checkVendorNameExist(VendorMasterBean vendorMasterBean) throws Exception;
}
