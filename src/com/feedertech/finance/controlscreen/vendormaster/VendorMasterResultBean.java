package com.feedertech.finance.controlscreen.vendormaster;

/**
 * @author paragon
 * 		
 */
import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VendorMasterResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private VendorMasterBean listVendormaster;

	private VendorMasterDTOBean objVendorMasterDtoBean;

	private List listCurrencyList;
	private List listCountryList;
	private List listCountryCodeList;
	
	private String filePath;
	private String fileName;
	private String vendorCode;
	private boolean isExists;
	private boolean isVendorNameExists;
	
	

	/**
	 * @return the listVendormaster
	 */
	public VendorMasterBean getListVendormaster() {
		return listVendormaster;
	}

	/**
	 * @param listVendormaster
	 *            the listVendormaster to set
	 */
	public void setListVendormaster(VendorMasterBean listVendormaster) {
		this.listVendormaster = listVendormaster;
	}

	/**
	 * @return the listCurrencyList
	 */
	public List getListCurrencyList() {
		return listCurrencyList;
	}

	/**
	 * @param listCurrencyList
	 *            the listCurrencyList to set
	 */
	public void setListCurrencyList(List listCurrencyList) {
		this.listCurrencyList = listCurrencyList;
	}

	/**
	 * @return the listCountryList
	 */
	public List getListCountryList() {
		return listCountryList;
	}

	/**
	 * @param listCountryList
	 *            the listCountryList to set
	 */
	public void setListCountryList(List listCountryList) {
		this.listCountryList = listCountryList;
	}

	/**
	 * @return the objVendorMasterDtoBean
	 */
	public VendorMasterDTOBean getObjVendorMasterDtoBean() {
		return objVendorMasterDtoBean;
	}

	/**
	 * @param objVendorMasterDtoBean
	 *            the objVendorMasterDtoBean to set
	 */
	public void setObjVendorMasterDtoBean(VendorMasterDTOBean objVendorMasterDtoBean) {
		this.objVendorMasterDtoBean = objVendorMasterDtoBean;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	private List<VendorMasterBean> lVendorMasterBeans;
	private List<VendorMasterBean> lVendorMasterExcel;




	public List<VendorMasterBean> getlVendorMasterExcel() {
		return lVendorMasterExcel;
	}

	public void setlVendorMasterExcel(List<VendorMasterBean> lVendorMasterExcel) {
		this.lVendorMasterExcel = lVendorMasterExcel;
	}

	public List<VendorMasterBean> getlVendorMasterBeans() {
		return lVendorMasterBeans;
	}

	public void setlVendorMasterBeans(List<VendorMasterBean> lVendorMasterBeans) {
		this.lVendorMasterBeans = lVendorMasterBeans;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public List getListCountryCodeList() {
		return listCountryCodeList;
	}

	public void setListCountryCodeList(List listCountryCodeList) {
		this.listCountryCodeList = listCountryCodeList;
	}

	public boolean isExists() {
		return isExists;
	}

	public void setExists(boolean isExists) {
		this.isExists = isExists;
	}
	
	public boolean isVendorNameExists() {
		return isVendorNameExists;
	}

	public void setVendorNameExists(boolean isVendorNameExists) {
		this.isVendorNameExists = isVendorNameExists;
	}
	

}
