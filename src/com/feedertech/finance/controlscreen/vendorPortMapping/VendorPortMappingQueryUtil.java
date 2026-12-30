package com.feedertech.finance.controlscreen.vendorPortMapping;

public class VendorPortMappingQueryUtil {
	
	public static String sVendorDropDown = " select vendor_code as id, vendor_name as text from vendor_master where vendor_active = 'Y' order by vendor_code asc ";
	
	public static String getVendorAcctCode = " select acct_head_code from vendor_master where vendor_code = ? ";
	
	public static String sAddVendorPortMap = " insert into vendor_port_mapping (vendor_code, acct_head_code, port) VALUES (?,?,?) ";
	
	public static String getVendorAcctCodeCount = " select count(*) from vendor_master where vendor_code = ? and null_or_empty(acct_head_code)=false ";
	
	public static String getVendorCodeExists = " select count(*) from vendor_port_mapping where vendor_code = ? ";
	
	public static String getVendorPortMapList = " select vpm.vendor_code as vendorCode, vendor_name as vendorName, vpm.acct_head_code as acctHeadCode, "
			+ " vendor_short_name as vendorShortName, port as port from vendor_port_mapping vpm "
			+ " inner join vendor_master vm on vm.vendor_code = vpm.vendor_code order by vpm.vendor_code asc ";
	
	public static final String deleteVendorPortMapping = " delete from vendor_port_mapping where vendor_code = ? ";
	
	public static String sEditVendorPortMap = " select vpm.vendor_code as vendorCode, port as port, vendor_name as vendorName from vendor_port_mapping vpm "
			+ " inner join vendor_master vm on vm.vendor_code = vpm.vendor_code where vpm.vendor_code =? ";
	
	public static String sUpdateVendorPortMapping = " update vendor_port_mapping set port = ? where vendor_code = ? ";

}
