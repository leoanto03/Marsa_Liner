package com.feedertech.finance.controlscreen.daRestrictionMapping;

public class DARestrictionMappingQueryUtil {
	
	public static String sVendorDropDown = " select vendor_code as id, vendor_name as text from vendor_master where vendor_active = 'Y' order by vendor_code asc ";
	
	public static String sChargeDropDown = " select charge_name from port_charge_types ";
	
	public static String getVendorAcctCodeCount = " select count(*) from vendor_master where vendor_code = ? and null_or_empty(acct_head_code)=false ";
	
	public static String getVendorCodeExists = " select count(*) from da_restriction_mapping where vendor_code = ? ";
	
	public static String getVendorAcctCode = " select acct_head_code from vendor_master where vendor_code = ? ";
	
	public static String sAddVendorChargeMap = " insert into da_restriction_mapping (vendor_code, acct_head_code, charges) VALUES (?,?,?) ";
	
	public static String getVendorPortMapList = " select drm.vendor_code as vendorCode, vendor_name as vendorName, drm.acct_head_code as acctHeadCode, "
			+ " vendor_short_name as vendorShortName, charges as charges from da_restriction_mapping drm "
			+ " inner join vendor_master vm on vm.vendor_code = drm.vendor_code order by drm.vendor_code asc ";
	
	public static String sEdit = " select drm.vendor_code as vendorCode, charges as charges, vendor_name as vendorName from da_restriction_mapping drm "
			+ " inner join vendor_master vm on vm.vendor_code = drm.vendor_code where drm.vendor_code =? ";

	public static String sUpdate = " update da_restriction_mapping set charges = ? where vendor_code = ? ";
	
	public static final String delete = " delete from da_restriction_mapping where vendor_code = ? ";
}
