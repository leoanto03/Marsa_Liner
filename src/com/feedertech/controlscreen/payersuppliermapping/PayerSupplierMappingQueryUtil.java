package com.feedertech.controlscreen.payersuppliermapping;

public class PayerSupplierMappingQueryUtil {

	public static final String GET_SUPPLIER_LIST = " select b.ACCT_HEAD_CODE as id,concat(b.ACCT_HEAD_CODE,' - ',b.VENDOR_NAME) as text from vendor_master b  ORDER BY b.VENDOR_NAME ASC ";

	public static final String GET_PAYER_LIST = "select b.ACCT_HEAD_CODE as id,concat(b.ACCT_HEAD_CODE,' - ',b.payer_name ) as text from payer_master b  ORDER BY b.payer_name ASC ";

	public static final String SAVE_PAYER_SUPPLIER_MAP = "INSERT INTO PAYER_SUPPLIER_MAPPING (PAYER_ACCT_CODE,SUPPLIER_ACCT_CODE) VALUES (?,?) ";

	public static final String GET_PAYER_SUPP_MAP_LIST = "SELECT psm_no sNo,PAYER_ACCT_CODE payerAcctCode, PAYER_NAME payerName, SUPPLIER_ACCT_CODE supplierAcctCode, VENDOR_NAME supplierName "
			+ "FROM PAYER_SUPPLIER_MAPPING psm INNER JOIN PAYER_MASTER pm on pm.ACCT_HEAD_CODE = psm.PAYER_ACCT_CODE "
			+ "INNER JOIN VENDOR_MASTER vm on vm.ACCT_HEAD_CODE = psm.SUPPLIER_ACCT_CODE";

	public static final String delete_payer_supplier = "delete from PAYER_SUPPLIER_MAPPING where psm_No = ?";

	public static final String edit_payer_supplier = "select PAYER_ACCT_CODE payerAcctCode, SUPPLIER_ACCT_CODE supplierAcctCode from PAYER_SUPPLIER_MAPPING where psm_No = ?";

	public static final String UPDATE_PAYER_SUPPLIER_MAP = "update PAYER_SUPPLIER_MAPPING set PAYER_ACCT_CODE = ? , SUPPLIER_ACCT_CODE = ? where psm_No = ?::int";

}
