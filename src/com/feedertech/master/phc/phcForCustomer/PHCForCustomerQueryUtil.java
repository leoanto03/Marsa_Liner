package com.feedertech.master.phc.phcForCustomer;

public class PHCForCustomerQueryUtil {
	
	public static String CUSTOMER_LIST = "select mlo_code as id,MLO_SHORT_NAME || ' - ' || mlo_name as text,MLO_SHORT_NAME as shortName from mlo_master where mlo_code is not null and mlo_short_name is not null order by MLO_SHORT_NAME";
	
	public static String PAYER_LIST = "select payer_code as id,PAYER_SHORT_NAME || ' - ' || PAYER_NAME as text,PAYER_SHORT_NAME as shortName from PAYER_MASTER where PAYER_SHORT_NAME != '' ORDER BY PAYER_SHORT_NAME";
	
	public static String CUSTOMER_PAYER_LIST = "select pmm.mlo_code customerCode, "
								+ "MLO_SHORT_NAME || ' - ' || mlo_name customerName, "
								+ "pmm.payer_code payerCode, "
								+ "PAYER_SHORT_NAME || ' - ' || PAYER_NAME payerName "
								+ "from phc_payer_mlo_mapping pmm "
								+ "inner join mlo_master mlo "
								+ "on mlo.mlo_code=pmm.mlo_code "
								+ "inner join PAYER_MASTER pm "
								+ "on pm.payer_code=pmm.payer_code";
	
	public static String SAVE_CUSTOMER = "insert into phc_payer_mlo_mapping(mlo_code,payer_code) values(?,?)";
			
	public static String DELETE_PHC_CUSTOMER_PAYER = "delete from phc_payer_mlo_mapping where mlo_code=? and payer_code=?";
	
	public static String PAYER_FOR_CUSTOMER = "select payer_code as id,PAYER_SHORT_NAME || ' - ' || PAYER_NAME as text,PAYER_SHORT_NAME as shortName from PAYER_MASTER pm where PAYER_SHORT_NAME != '' and pm.payer_code not in(select payer_code from phc_payer_mlo_mapping where mlo_code=?) ORDER BY pm.PAYER_SHORT_NAME";
			
}