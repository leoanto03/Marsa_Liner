package com.feedertech.finance.controlscreen.vendoragentmapping;

/**
 * @author paragon
 * 		
 */
import java.io.Serializable;

import com.feedertech.common.util.BasicResultBean;

public class VendorAgentMappingResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

/*	
	private List listCurrencyList;
	private List listCountryList;
	
	
	
*/
	private String empId;
	private String empName;
	private String  port;
	
	private String vendorCode;
	private String vendorName;
	private String vendorCountry;
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	public String getVendorCountry() {
		return vendorCountry;
	}
	public void setVendorCountry(String vendorCountry) {
		this.vendorCountry = vendorCountry;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}



}
