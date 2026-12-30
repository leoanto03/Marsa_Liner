package com.feedertech.commercial.bunkerSupplier;

public class BunkerSupplierQueryUtil {

	// as requested by user these vendors are omitted
	public static final String getList = "select vendor_code vendorCode,acct_head_code acctHeadCode,vendor_name vendorName,vendor_short_name vendorShortName,case when (select count(*) from PO_BUNKER_SUPPLIED po where po.created_dt > current_date - interval '2 years' and po.supplier_id = vm.vendor_code ) > 0 then 'Y' else 'N' end as active from vendor_master vm where bunker_supplier in ('Y') and vendor_code not in ('V01340','V01328','V01280','V01211','V01194','V01191','V01009','V00648','V00442') order by vendor_code desc";

}
