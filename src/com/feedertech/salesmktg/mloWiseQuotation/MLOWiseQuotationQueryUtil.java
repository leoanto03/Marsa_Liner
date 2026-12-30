package com.feedertech.salesmktg.mloWiseQuotation;

public class MLOWiseQuotationQueryUtil {

	public static String GET_QUOTATION = "select distinct q.QUOTATION_NO QUOTATION_NO from QUOTATION q,quotation_port_pair  qp where "
			+ " q.QUOTATION_NO=qp.QUOTATION_NO and Q.ACTIVE='Y' ";

	public static String fetchPortPairView = " select a.qpp_id, a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, com.location,"
			+ "to_char(a.valid_till,'dd/mm/yyyy') validtill,"
			+ "a.pol as loading, "
			+ " a.pod as departure,TERMS_OF_SHIPMENT,sector,sm.sector_name,a.active,"
			+ "a.pot as transhipment,m.payer_short_name as payer,m.payer_name as payername,a.shipper_id,m.payer_ADDRESS || ',' || m.payer_ADDRESS1 as payeraddress,a.remarks,a.payment_center from "
			+ " quotation_port_pair a left join payer_master m  on a.Shipper_id=m.payer_code "
			+ "left join sector_master sm  on a.SECTOR = sm.SECTOR_CODE  left join company_master com on com.company_code=m.payment_center_country   where "
			+ " a.QUOTATION_NO = ?  ";

}
