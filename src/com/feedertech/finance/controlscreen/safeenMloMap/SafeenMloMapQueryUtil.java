package com.feedertech.finance.controlscreen.safeenMloMap;

public class SafeenMloMapQueryUtil {

	public static final String getGfsList = "select mlo_code,mlo_name,mlo_address||'-'||mlo_address1 as address,acct_head_code,coalesce(vat_no,'') vat_no from mlo_master where mlo_active = 'Y' order by mlo_code asc;";
	public static final String saveMapMlo = "INSERT INTO safeen_mlo_map (gfs_mlo_code,gfs_mlo_name,gfs_mlo_acct_code,gfs_mlo_address,gfs_mlo_gst,safeen_mlo_code,safeen_mlo_name,safeen_mlo_acct_code,safeen_mlo_address,safeen_mlo_gst) VALUES (?,?,?,?,?,?,?,?,?,?)";
	public static final String getSavedList = "select gfs_mlo_code as gfscust,gfs_mlo_name as gfscustName,gfs_mlo_acct_code as gfsaccCode,safeen_mlo_code as safcust,safeen_mlo_name as safcustName,safeen_mlo_acct_code as safaccCode from safeen_mlo_map order by gfs_mlo_code asc";
	public static final String getcount = "select count(*) from safeen_mlo_map where gfs_mlo_code = ?";
	public static String getsafeenmlocheck ="select count(*) from safeen_mlo_map where gfs_mlo_code = ? and safeen_mlo_code=?";

}
