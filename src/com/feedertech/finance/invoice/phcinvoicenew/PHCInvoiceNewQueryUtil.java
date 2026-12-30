package com.feedertech.finance.invoice.phcinvoicenew;

import com.feedertech.common.util.CommonUtil;

public class PHCInvoiceNewQueryUtil {

	public final static String getSailingDt = "select to_char(l.sailing_dt,'DD/MM/YYYY') as sailing_dt from loading_summary l , bill_of_lading_hdr b where b.loading_no =l.loading_id and b.bl_no = ?";

	public final static String getExrate = "select e.CURRENCY as currency, round(value::numeric,3) as round from exchange_rate_table e where   e.CURRENCY='SGD' AND EX_DATE=TO_DATE(?,'DD/MM/YYYY')";

	public final static String getVoyageList = " select distinct VOYAGE.voyage_id from voyage   INNER JOIN VOYAGE_PORT ON VOYAGE_PORT.VOYAGE_ID = VOYAGE.VOYAGE_ID where vessel_id= ? and VOYAGE_PORT.FROM_PORT_ID = 'PSA'  order by VOYAGE.voyage_id ";

	public final static String getPHCRate = "select Rate from PHC_RATES_CONTAINER where container_type=? and location='C0003' and service=? and port_code=?";

	public final static String getPortList = " select distinct FROM_PORT_ID from voyage_port where voyage_id= ?  union SELECT DISTINCT FPOD FROM BILL_OF_LADING_HDR WHERE VOYAGE= ?  AND FPOD IS NOT NULL";

	public final static String getPortListForAgent(String portList) { 
		return " select distinct FROM_PORT_ID from voyage_port where voyage_id= ? AND from_port_id in (" + portList + ")  ";
			/*	+ "union SELECT DISTINCT FPOD FROM BILL_OF_LADING_HDR WHERE VOYAGE= ?  AND FPOD IS NOT NULL AND pol in (" + portList + ")";*/
	}
	
	public static final String sGetAcctHeadDropDown = "select ACCT_HEAD_CODE as id,PAYER_NAME as text,PAYER_CURR_CODE as currencyCode from PAYER_MASTER";

	public static final String sGetInvoiceNumber = "select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate from GENERALINVOICE_HDR where MLO=? UNION "
			+ "select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate from SINGLEINVOICE_HDR where AGENT=? UNION "
			+ "select TRANSACTION_NO as invoiceNo,TO_CHAR(TRANSACTION_DT,'DD/MM/YYYY') invoiceDate,CURRENCY as currencyCode, "
			+ "EXCHANGE_RATE as exgRate from TRANSACTIONS_IN_OLD where NEW_PAYER_CODE=?";

	public static final String sGetPHCInvoiceList ="select * from (select  (select string_agg(TO_CHAR(ms.send_dt,'DD-MM-YYYY'),',') from mail_sent_invoice ms where ms.error_log='SENT SUCCESS' and ms.invoice_no = a.invoice_no ) as senddate,a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as invoice_dt, "
			+ "c.vessel_name,m.mlo_name as mlo_name ,p.payer_name as payer,b.voyage,a.phc_company_code,b.bl_no as blNo,b.pol as pol,"
			+ " b.pod as pod,sbl.invoice_no fInvoiceNo from "
			+ "phc_invoice_bl_dtl b inner join vessel_master c on b.vessel = c.vessel_code inner join phc_invoice_hdr a on a.invoice_no = b.invoice_no inner join mlo_master m on customer=m.acct_head_code left join singleinvoice_bl_dtl sbl on sbl.bl_no=b.bl_no left outer join payer_master p on payer=p.acct_head_code   group by "
			+ "a.invoice_no,b.invoice_dt,c.vessel_name,m.mlo_name,p.payer_name,b.voyage,b.bl_no,sbl.invoice_no,b.pol,b.pod order by a.created_dt desc) temp limit 20000";
	
//	public static final String sGetPHCInvoiceListNew ="select * from (select  (select string_agg(TO_CHAR(ms.send_dt,'DD-MM-YYYY'),',') from mail_sent_invoice ms where ms.error_log='SENT SUCCESS' and ms.invoice_no = a.invoice_no ) as senddate,a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as invoice_dt, "
//			+ " (case when a.invoice_no in (select invoice_no from phc_invoice_hdr order by created_dt desc limit 1 ) then 'Y' Else 'N' End) as isLast, "
//			+ "c.vessel_name,m.mlo_name as mlo_name ,p.payer_name as payer,b.voyage,a.phc_company_code,b.bl_no as blNo,b.pol as pol,"
//			+ " b.pod as pod,sbl.invoice_no fInvoiceNo from "
//			+ "phc_invoice_bl_dtl b inner join vessel_master c on b.vessel = c.vessel_code inner join phc_invoice_hdr a on a.invoice_no = b.invoice_no inner join mlo_master m on customer=m.acct_head_code left join singleinvoice_bl_dtl sbl on sbl.bl_no=b.bl_no left outer join payer_master p on payer=p.acct_head_code   group by "
//			+ "a.invoice_no,b.invoice_dt,c.vessel_name,m.mlo_name,p.payer_name,b.voyage,b.bl_no,sbl.invoice_no,b.pol,b.pod order by a.created_dt desc) temp limit 20000";
	
	public static final String sGetPHCInvoiceListNew ="with mailsent as ( "
			+ " select ms.invoice_no,ms.send_dt from mail_sent_invoice ms where ms.error_log='SENT SUCCESS' and ms.invoice_no like '%PHC%' "
			+ " ) "
			+ " select  string_agg(TO_CHAR(ms.send_dt,'DD-MM-YYYY'),',') as senddate,a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as invoice_dt,  (case when a.invoice_no in (select invoice_no from phc_invoice_hdr order by created_dt desc limit 1 ) then 'Y' Else 'N' End) as isLast, c.vessel_name,m.mlo_name as mlo_name ,p.payer_name as payer,b.voyage,a.phc_company_code,b.bl_no as blNo,b.pol as pol, b.pod as pod,sbl.invoice_no fInvoiceNo " 
			+ " from phc_invoice_bl_dtl b  "
			+ " inner join vessel_master c on b.vessel = c.vessel_code " 
			+ " inner join phc_invoice_hdr a on a.invoice_no = b.invoice_no " 
			+ " inner join mlo_master m on customer=m.acct_head_code  "
			+ " left join singleinvoice_bl_dtl sbl on sbl.bl_no=b.bl_no " 
			+ " left outer join payer_master p on payer=p.acct_head_code  "  
			+ " left join mailsent ms on ms.invoice_no = a.invoice_no  where a.invoice_no ilike '%PHC%'"
			+ " group by a.invoice_no,b.invoice_dt,c.vessel_name,m.mlo_name,p.payer_name,b.voyage,b.bl_no,sbl.invoice_no,b.pol,b.pod " 
			+ " order by a.created_dt desc limit 20000";
	
	public static final String sGetPHCInvoiceListNewTHC ="with mailsent as ( "
			+ " select ms.invoice_no,ms.send_dt from mail_sent_invoice ms where ms.error_log='SENT SUCCESS' and ms.invoice_no like '%PHC%' "
			+ " ) "
			+ " select  string_agg(TO_CHAR(ms.send_dt,'DD-MM-YYYY'),',') as senddate,a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as invoice_dt,  (case when a.invoice_no in (select invoice_no from phc_invoice_hdr order by created_dt desc limit 1 ) then 'Y' Else 'N' End) as isLast, c.vessel_name,m.mlo_name as mlo_name ,p.payer_name as payer,b.voyage,a.phc_company_code,b.bl_no as blNo,b.pol as pol, b.pod as pod,sbl.invoice_no fInvoiceNo " 
			+ " from phc_invoice_bl_dtl b  "
			+ " inner join vessel_master c on b.vessel = c.vessel_code " 
			+ " inner join phc_invoice_hdr a on a.invoice_no = b.invoice_no " 
			+ " inner join mlo_master m on customer=m.acct_head_code  "
			+ " left join singleinvoice_bl_dtl sbl on sbl.bl_no=b.bl_no " 
			+ " left outer join payer_master p on payer=p.acct_head_code  "  
			+ " left join mailsent ms on ms.invoice_no = a.invoice_no  where a.invoice_no ilike '%THC%'"
			+ " group by a.invoice_no,b.invoice_dt,c.vessel_name,m.mlo_name,p.payer_name,b.voyage,b.bl_no,sbl.invoice_no,b.pol,b.pod " 
			+ " order by a.created_dt desc limit 20000";

	public static final String savePHCInvoiceData = "Insert into phc_invoice_hdr " + "(invoice_no, invoice_dt, customer, payer, "
			+ "currency, exchange_rate, total, amttotal, " + "created_by, created_dt, PHC_COMPANY_CODE,quotation_no,mode) values (?, "
			+ "to_date(?,'dd-mm-YYYY'), ?, ?, " + "?, ?,  ?, ?, ?, now(), ?,?,?)";
	
	
	public static final String addphcblInvoice = "insert into phc_invoice_bl_dtl " + "(invoice_no, invoice_dt,sl_no, bl_no, "
			+ "voyage, vessel,SI_INV_NO,CHK_FLAG,TS_NORMAL,CUST_CODE,PYR_CODE,LEG_FLAG,POL,POD,LOADING_NO) values (?, to_date(?,'dd-mm-YYYY'), "
			+ "1, ?, ?, ?,GET_BL_INVOICE(?),?,?,?,?,?,?,?,?)";

	public static final String sGetLocationWithInvoiceNo = "select COMPANY_CODE,LOCATION from invoices_location where INVOICE_NO=?";

	public static final String savePHCInvoiceDetailData = "insert into PHC_INVOICE_dtl "
			+ "(invoice_no, invoice_dt, sl_no, particulars, description, " + "amount_usd, amount) values (?, to_date(?,'dd-mm-YYYY'), "
			+ "?, GET_ACCT_CODE(?), ?, ?, ?)";
	

	public static final String savePHCInvoiceDetailData1 = "insert into PHC_INVOICE_dtl "
			+ "(invoice_no, invoice_dt, sl_no, particulars, description, " + "amount_usd, amount) values (?, to_date(?,'dd-mm-YYYY'), "
			+ "?,?, ?, ?, ?)";
	
	
	public static final String addphcInvoice_fee_dtl = "insert into phc_invoice_fee_dtl "
			+ "(invoice_no, Fee_type,qty, rate,SUR_ID,USD_AMT,loc_amt) values " + "(?, ?, ?, ?,?,?,?)";

	
	
	public static final String addphcInvoicecontdtl = "insert into phc_inv_con_dtl "
			+ "(invoice_no, CONTAINER_TYPE,qty, rate,service,sl_no,SUR_ID,usd_amt) values " + "(?, ?, ?, ?,?,?,?,?)";
	
	


	/**
	 * PHC Invoice Header for View and Print
	 */

	public static final String GET_PHC_Invoice_VIEW_DATA = "select phchdr.invoice_No as PHCInvoiceCode,TO_CHAR(phchdr.invoice_Dt,'DD/MM/YYYY') PHCInvoiceDate, phchdr.CUSTOMER customerCode, cust.MLO_NAME customerName, "
			+ "phchdr.payer payerAcctCode,payer.Payer_name accountName,COALESCE(payer.payer_address,'') payerAddress,COALESCE(payer.payer_address1,'') payerAddress1, "
			+ "COALESCE(payer_fax_num,'') payerFaxNo, phchdr.CURRENCY currencyCode,COALESCE(phchdr.EXCHANGE_RATE,0) exchangeRate, "
			+ "phcbl.bl_no blNo,phcbl.vessel vessel, vess.vessel_name vesselName, phcbl.voyage, phcbl.si_inv_no  invoiceNo, "
			+ "comp.COMPANY_CODE companyCode,comp.COMPANY_NAME company,comp.CURRENCY as companyCurrency,comp.LOCATION locationName, "
			+ "comp.ADDRESS companyAddress, comp.PH_NO companyPhoneNo, comp.FAX_NO companyFaxNo, comp.EMAIL companyEmail, "
			+ "bill.pol as pol, bill.pod as pod, pmpol.PORT_ISO_CODE as polISOCode,pmpod.PORT_ISO_CODE as podISOCode,bill.MLO as mlo,coalesce(fee_type,'') as feeType, COALESCE(Qty,0) AS noOfBill,COALESCE(RATE,0) AS feeRate, COALESCE(USD_AMT,0) AS totalBCFee,COALESCE(LOC_AMT,0) as totalTCFee, e.emp_name as invCreatedUser,to_char(ls.sailing_dt,'dd/mm/yyyy') as sailingDate,cust.supplier_code supplierCode, "
			+ " (select  quotationphc_payer from quotation_port_pair where quotation_no =sh.quotation_no and pol=bill.pol and pod=bill.pod and case when null_or_empty(sector) then 1=1 else get_sector(bill.voyage)=sector end ) cfPayer, "
			+ " (select payer_curr_code   from payer_master where  acct_head_code =phchdr.payer) as payerCurrency, "
			+ " coalesce(( select   round(value::numeric,3) as round from exchange_rate_table e where   e.CURRENCY=(select payer_curr_code   from payer_master where  acct_head_code =phchdr.payer) AND EX_DATE= (select sailing_dt::date from loading_summary  where loading_id  in(select loading_no from bill_of_lading_hdr where bl_no  in(select bl_no from phc_invoice_bl_dtl  where invoice_No=phchdr.invoice_no ))) ),1) as payerExRate, sm.sector_code as sectorCode, sm.sector_name as sectorName "
			+ "from phc_invoice_hdr phchdr "
			+ "left join PAYER_MASTER payer on payer.ACCT_HEAD_CODE = phchdr.payer left join MLO_MASTER cust on cust.ACCT_HEAD_CODE = phchdr.CUSTOMER "
			+ "inner join phc_invoice_bl_dtl phcbl on phcbl.invoice_no = phchdr.invoice_no "
			+ "left join singleinvoice_bl_dtl sbd on sbd.bl_no=phcbl.bl_no "
			+ "left join singleinvoice_hdr sh on sh.invoice_no=sbd.invoice_no "
			+ "LEFT JOIN phc_invoice_fee_dtl phcfee on phcfee.invoice_no = phchdr.invoice_no "
			+ "left join company_master comp on comp.company_code = phchdr.PHC_COMPANY_CODE "
			+ "left join vessel_master vess on vess.vessel_code = phcbl.vessel "
			+ "left join bill_of_lading_hdr bill on bill.bl_no = phcbl.bl_no "
			+ "left join port_master pmpol on pmpol.port_code = bill.pol "
			+ "left join port_master pmpod on pmpod.port_code = bill.pod "
			+ "inner join loading_summary ls on ls.loading_id = bill.loading_no "
			+ "left join voyage v on v.voyage_id= ls.voyage_id "
			+ "left join sector_master sm on sm.sector_code = v.sector_id "
			+ "inner join employee_master e on e.emp_id = phchdr.created_by "
			+ "where phchdr.invoice_No=?";

	public static final String GET_VOYAGE_POL_POD_PHC_Invoice = "select VOYAGE as voyage,POL as pol,POD as pod,MLO as mlo from bill_of_lading_hdr where BL_NO=?";

	public static final String GET_PHC_INVOICE_QTY_DESC = "  Select subtitle description,substr(sur_desc,4,length(sur_desc)-7)  accountHeadName, " 
			+ " LOCAL tcamount, usd  AS bcamount, sur_id surchargeCode, POL as pol, POD as pod, pmpol.PORT_ISO_CODE as polISOCode,pmpod.PORT_ISO_CODE as podISOCode,round(usd*coalesce(nullif((select   round(value::numeric,3) as round from exchange_rate_table e where   e.CURRENCY= ? AND EX_DATE= (select sailing_dt::date from loading_summary  where loading_id  in(select loading_no from bill_of_lading_hdr where bl_no  in(select bl_no from phc_invoice_bl_dtl  where invoice_No=phcinv.invoice_no ))))::numeric,2),1),1) as payerAmount from PHC_INVOICE_QTY_DESC phcinv " 
			+ " left join port_master pmpol on pmpol.port_code = phcinv.pol  left join port_master pmpod on pmpod.port_code = phcinv.pod "
			+ " where invoice_no = ? order by sur_id, description, sur_desc";
	
	public static final String GET_THC_INVOICE_QTY_DESC = "  Select subtitle description,substr(sur_desc,4,length(sur_desc)-7)  accountHeadName, " 
			+ " LOCAL tcamount, usd  AS bcamount, sur_id surchargeCode, POL as pol, POD as pod, pmpol.PORT_ISO_CODE as polISOCode,pmpod.PORT_ISO_CODE as podISOCode,round(usd*coalesce(nullif((select   round(value::numeric,3) as round from exchange_rate_table e where   e.CURRENCY= ? AND EX_DATE= (select sailing_dt::date from loading_summary  where loading_id  in(select loading_no from bill_of_lading_hdr where bl_no  in(select bl_no from phc_invoice_bl_dtl  where invoice_No=phcinv.invoice_no ))))::numeric,2),1),1) as payerAmount from THC_INVOICE_QTY_DESC phcinv " 
			+ " left join port_master pmpol on pmpol.port_code = phcinv.pol  left join port_master pmpod on pmpod.port_code = phcinv.pod "
			+ " where invoice_no = ? order by sur_id, description, sur_desc";
	
	public static final String GET_PHC_INVOICE_DETAIL_VIEW = "select ahm.acct_head_name as crdtlAccountHead, CASE WHEN service='L' THEN 'LOCAL' WHEN service='T' THEN 'TRANSHIPMENT' end as service,  "
			+ "container_type as conType, coalesce(rate,'0') as conRate,qty as noOfCon, amount as tcamount, amount_usd as bcamount from phc_invoice_dtl pdtl "
			+ "LEFT JOIN phc_inv_con_dtl pcon on pcon.invoice_no = pdtl.invoice_no LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code= particulars "
			+ "where pdtl.invoice_no=? and pdtl.particulars not in ('40050004','40050002')";
	
	public static final String GET_PHC_INVOICE_DETAIL_VIEW_NEW = "select  ahm.acct_head_name as crdtlAccountHead, CASE WHEN service='L' THEN 'LOCAL' WHEN service='T' THEN 'TRANSHIPMENT' end as service,  "
			+ "container_type as conType, coalesce(rate,'0') as conRate,coalesce(qty,'0') as noOfCon,coalesce((pcon.QTY * pcon.RATE),'0')  as tcamount, coalesce(pcon.USD_AMT,'0') as bcamount from phc_invoice_dtl pdtl "
			+ "LEFT JOIN phc_inv_con_dtl pcon on pcon.invoice_no = pdtl.invoice_no LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code= particulars "
			+ "  join surcharge_master sm on sm.sur_code=pcon.sur_id and sm.sur_no =pdtl.particulars where pdtl.invoice_no=? and pdtl.particulars not in ('40050004','40050002') order by container_type";

	public static final String GET_PHC_INVOICE_SLOT_MESSAGE_LIST = "SELECT slot_msg_dtl_id slotMsgDtlId,vessel_name vesselName,VOYAGE_NO voyageCode,mlo_name mloName,POL pol,FPOD as pod, SAILING_DT AS sailingDate, "
			+ "CONTAINER_NO containerNumber, "
			+ "SLOT_SIZE slotSize,STOWAGE stowage,WEIGHT,CONTR_TYPE containerType,IMCO imcoCode,REFER refer,remarks, "
			+ "pmpol.port_iso_code as polISOCode ,pmpod.port_iso_code as podISOCode "
			+ "FROM PHC_INV_CONTAINER_DTLS "
			+ "left join port_master pmpol on pmpol.port_code = pol "
			+ "left join port_master pmpod on pmpod.port_code = FPOD "
			+ "where  voyage_no=? and pol=? and FPOD=? and mlo_code=?";
	
	public static final String GET_PHC_INVOICE_SLOT_MESSAGE_LIST1 = "SELECT slot_msg_dtl_id slotMsgDtlId,vessel_name vesselName,VOYAGE_NO voyageCode,mlo_name mloName,POL pol,FPOD as pod, SAILING_DT AS sailingDate, "
			+ "CONTAINER_NO containerNumber, "
			+ "SLOT_SIZE slotSize,STOWAGE stowage,WEIGHT,CONTR_TYPE containerType,IMCO imcoCode,REFER refer,remarks, "
			+ "pmpol.port_iso_code as polISOCode ,pmpod.port_iso_code as podISOCode "
			+ "FROM PHC_INV_CONTAINER_DTLS "
			+ "left join port_master pmpol on pmpol.port_code = pol "
			+ "left join port_master pmpod on pmpod.port_code = FPOD "
			+ "where  voyage_no=? and pol=? and pod1=? and mlo_code=?";
	
	public static final String GET_THC_INVOICE_SLOT_MESSAGE_LIST1 = "SELECT slot_msg_dtl_id slotMsgDtlId,vessel_name vesselName,VOYAGE_NO voyageCode,mlo_name mloName,POL pol,FPOD as pod, SAILING_DT AS sailingDate, "
			+ "CONTAINER_NO containerNumber, "
			+ "SLOT_SIZE slotSize,STOWAGE stowage,WEIGHT,CONTR_TYPE containerType,IMCO imcoCode,REFER refer,remarks, "
			+ "pmpol.port_iso_code as polISOCode ,pmpod.port_iso_code as podISOCode "
			+ "FROM PHC_INV_CONTAINER_DTLS "
			+ "left join port_master pmpol on pmpol.port_code = pol "
			+ "left join port_master pmpod on pmpod.port_code = FPOD "
			+ "where  voyage_no=? and pol=? and pod1=?  and FPOD=? and mlo_code=?";

	public static final String selectCrediteDetailViewData = "select cndtl.PHCInvoice_ACCOUNT_HEAD as crdtlAccountHead, ahm.ACCT_HEAD_NAME as accountHeadName,PHCInvoice_AMOUNT as tcamount,PHCInvoice_NARRATION as narration, "
			+ "PHCInvoice_AMOUNTUSD as bcamount,PHCInvoice_SLNO as slNo, cndtl.SUB_ACCOUNT_CODE as subAcctCode, (mlo.mlo_name || ven.vendor_name || payer.payer_name) as subAcctName, "
			+ "EMPLOYEE as employeeCode, "
			+ "PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode,  "
			+ "DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, QUANTITY_FO as quantityFO, "
			+ "PORT_SEQUENCE as portSequence,DEPARTMENT as departmentCode,VOYAGE as voyageCode,VESSEL as vesselCode,vess.VESSEL_NAME as vesselName,SECTOR as sectorCode, sect.SECTOR_NAME as sectorName "
			+ "FROM PHCInvoice_TEMP_DTL cndtl  "
			+ "left join account_head_master ahm on ahm.ACCT_HEAD_CODE = cndtl.PHCInvoice_ACCOUNT_HEAD "
			+ "left join mlo_master mlo on mlo.acct_head_code = cndtl.SUB_ACCOUNT_CODE  "
			+ "left join vendor_master ven on ven.acct_head_code = cndtl.SUB_ACCOUNT_CODE  "
			+ "left join payer_master payer on payer.acct_head_code = cndtl.SUB_ACCOUNT_CODE  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = cndtl.VESSEL "
			+ "LEFT JOIN Sector_Master sect on sect.Sector_Code = cndtl.SECTOR " + "WHERE cndtl.PHCInvoice_NO=? ";

	

	public static final String selectVoyageVesselByInvoice = "select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a, singleinvoice_bl_dtl b, vessel_master c "
			+ "where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no and a.invoice_no=? "
			+ "UNION select invoice_no,vessel as vessel_name,VOYAGE_CODE as voyage  from GENERALINVOICE_HDR  where invoice_no=? "
			+ "UNION select transaction_no, '' as vessel,Voyage from transactions_in_old where transaction_no=?";

	public static String getMloListold = " select distinct b.mlo as id,m.mlo_short_name || '-' || m.mlo_name as text from bill_of_lading_hdr b, mlo_master m "
			+ " where m.mlo_code = b.mlo and VOYAGE=? and pol = ?";
	
	public static String getMloList = " select distinct l.mlo as id,m.mlo_short_name || '-' || m.mlo_name as text from loading_summary l, mlo_master m "
			+ " where m.mlo_code = l.mlo and l.VOYAGE_id=? and l.pol = ?";

	public static String getBLList = " select b.bl_no as id,b.bl_no as text,'1' as Flag from bill_of_lading_hdr b, mlo_master m "
			+ " where m.mlo_code = b.mlo and VOYAGE=? and pol = ? and b.mlo=? " +
			" union " +
			" select b.bl_no as id,b.bl_no as text,'2' as Flag from bill_of_lading_hdr b, loading_summary l, mlo_master m " +
			" where l.loading_id = b.loading_no and m.mlo_code = l.mlo and " +
			" l.BOOK_DTL_ID in (select tr.BOOKING_REQ_DTL_ID from loading_summary l,booking_request_detail br, " +
			" transhipment_request_detail tr where br.BOOK_DTL_ID = l.BOOK_DTL_ID and " +
			" br.TRANSHIPMENT_DTL_ID = tr.TRANSHIPMENT_DTL_ID and l.VOYAGE_id= ? and l.pol = ? " +
			" and l.mlo= ? and l.BL_GENERATED = 'C' and (l.pol = 'PSA' or l.pod = 'PSA')) ";

	public static String getPayerList = " select payer_id as id,payerPHC as text from VW_MLO_PAYER where mlo_code= ?";
//	public static String getPayerList = 
//	"SELECT DISTINCT mm.mlo_name," +
//    " mm.mlo_code," +
//   " mmd.payer_id," +
//  "  mmpn.payer_name || '-' || mmpn.payer_short_name AS payer," +
//  "  mmpn.payer_short_name as payerShortName," +
//  " FROM mlo_master mm, " +
//  "  mlo_master_dtl mmd, " +
//   " payer_master mmpn  " +
//  "WHERE mmd.payer_id::text = mmpn.payer_code::text AND mm.mlo_code::text = mmd.mlo_code::text where mlo_code= ?";

	
	public static final String GET_INDIA_DUBAI_RELATED_PAYER = "select PAYMENT_COUNTRY from singleinvoice_bl_dtl where invoice_no= ? ";

	public static final String GET_PAYER_PAYMENT_CENTER = "select PAYMENT_CENTER_COUNTRY as PAYMENT_COUNTRY from payer_master inner join phc_invoice_hdr on ACCT_HEAD_CODE=PAYER and invoice_no= ?";

	/**
	 * FOR MAIL ************
	 */
	public static final String GET_PAYER_SHORT_NAME = "select PAYER_SHORT_NAME from payer_master where PAYER_FINANCE_EMAIL is not null and  acct_head_code = ? ";

	public static final String GET_USER_MAILID = "select email_id from employee_master where email_id is not null and emp_id = ? ";

	public static final String GET_PAYER_MAILID = "select PAYER_FINANCE_EMAIL from payer_master where PAYER_FINANCE_EMAIL is not null and  acct_head_code = ?";

	public static final String FILEFORMAT = "select ATTACH_FILE_FORMAT from phc_invoice_hdr, payer_master where payer=acct_head_code and invoice_no=?";
	
	public final static String GET_MAIL_SENT_INVOICE_SEQ = " select nextVal('mail_sent_seq') as SEQ_NO";

	public final static String INSERT_MAIL_SENT_INVOICE = "insert into MAIL_SENT_INVOICE (MAIL_SENT_ID,INVOICE_NO,"
			+ "SEND_DT,SEND_BY,"
			+ "FROM_EMAIL_ID,TO_EMAIL_ID,ATTACHED_TYPE ) "
			+ " values (?,?,now(),?,?,?,?)";

	public static final String BLLISTCHECK = "select * from payer_master where bl_related='Y' AND PAYER_NAME = ?";

	public static final String GET_INVOICE_TAX_LIST = "select ACCT_HEAD_NAME as invTaxAC ,sum(amount) as invTaxLocal, sum(amount_usd) as invTaxUSD  "
			+ "from phc_invoice_dtl,account_head_master where particulars=ACCT_HEAD_code and particulars  in('20020011','20020012','20020013')  and invoice_no =? "
			+ "group by ACCT_HEAD_NAME,ACCT_HEAD_code ORDER BY ACCT_HEAD_code,ACCT_HEAD_NAME";

	public static final String GET_VOYAGE_LIST = "SELECT distinct VOYAGE.VOYAGE_ID id,VOYAGE.VOYAGE_ID text,VOYAGE.VESSEL_ID as vesselCode FROM VOYAGE INNER JOIN VOYAGE_PORT ON VOYAGE_PORT.VOYAGE_ID = VOYAGE.VOYAGE_ID where VOYAGE_PORT.FROM_PORT_ID = 'PSA' order by VOYAGE.voyage_id";

	public static final String getCustAcct = "SELECT  ACCT_HEAD_CODE  from mlo_master WHERE MLO_CODE = ? ";
	public static final String getPyrAcct = "SELECT  ACCT_HEAD_CODE  from payer_master WHERE payer_code = ? ";

	public static final String getVoucherNoOnDelete = "select voucher_no from VIEW_inv_link_another_tab where invoice_no=?";
	public static final String deleteInvoice_BL = "delete from phc_invoice_bl_dtl where invoice_no = ?";
	public static final String deleteInvoice_cont = "delete from phc_inv_con_dtl  where invoice_no = ?";
	public static final String deleteInvoice_dtl = "delete from PHC_INVOICE_dtl  where invoice_no = ?";
	public static final String deleteInvoice_dor_open = "delete from phc_inv_door_open_fee  where invoice_no =?";
	public static final String deleteInvoice_hdr = "delete from phc_invoice_hdr  where invoice_no = ?";
	public static final String deleteInvoiceFee = "delete from phc_invoice_fee_dtl  where invoice_no = ?";
	public static final String deleteGLEntry = "delete from general_ledger where particulars = ?";
	
	public final static String getSlotStatus = "select get_slot_flag_phc(?) as FLAG";
	
	public static final String get2ndLegLoadingIdForBl = " select LOADING_ID from loading_summary where BOOK_DTL_ID in("
		       +" select BOOK_DTL_ID from booking_request_detail where TRANSHIPMENT_DTL_ID in( "
		       +" select TRANSHIPMENT_DTL_ID from transhipment_request_detail where BOOKING_REQ_DTL_ID in( "       
		       +" select BOOK_DTL_ID from BILL_OF_LADING_HDR b join loading_summary l on l.loading_id = b.loading_no "         
		       +" where flag='1' and bl_no=?))) and flag='2' ";
			
	public static final String get3rdLegLoadingIdForBl = " select LOADING_ID from loading_summary where BOOK_DTL_ID in("
		       +" select BOOK_DTL_ID from booking_request_detail where TRANSHIPMENT_DTL_ID in( "
		       +" select TRANSHIPMENT_DTL_ID from transhipment_request_detail where BOOKING_REQ_DTL_ID in( "       
		       +" select BOOK_DTL_ID from BILL_OF_LADING_HDR b join loading_summary l on l.loading_id = b.loading_no "         
		       +" where flag='1' and bl_no=?))) and flag='3'";

	public static final String GENERATE_PHC_INVOICE_NO = "select CASE WHEN MAX( substring(invoice_no, 8)::int) is null then ? else ? || lpad( (max( substring(invoice_no, 8)::int)+1)::text,5,'0') end  invoice_no from phc_invoice_hdr where invoice_no like ?";
	
	public static final String GENERATE_PHC_INVOICE_NO_temp = "SELECT CASE WHEN MAX(INVOICE_NO) IS NULL THEN 'SIPHC1600001' ELSE rpad(MAX(INVOICE_NO),8,'SIPHC16')|| 	lpad(cast(cast((SUBSTRING(MAX(INVOICE_NO),8)) as int)+1 as text),4,'0') END AS INVOICE_NO		FROM temp_phc_invoice_hdr where INVOICE_NO like 'SIPHC16%'";

	public static final String GET_BL_COMPANY_CODE = "select distinct sec_company_code from sector_master s,voyage v "+ 
			"WHERE v.sector_id=s.SECTOR_CODE AND voyage_id IN (select voyage from bill_of_lading_hdr  where bl_no= ?)";

	public static final String GET_SLOT_STATUS_DXB = "SELECT (CASE WHEN SUM(A.D20+A.D40+A.M20+A.M40+A.R20+A.R40+A.OOG20+A.OOG40) <= SUM(B.D20+B.D40+B.M20+B.M40+B.R20+B.R40+B.OOG20+B.OOG40) THEN 'Y' "
	+ "ELSE 'N' END ) AS FLAG    FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	SLOT_SUM_TOTAL_DXB_FLS B "
	+ "on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
	+ "and B.FPOD = (case when (A.FPOD IS NOT NULL AND A.FPOD::text <> '') then A.FPOD else A.POD end ) "
	+ "and B.slot = A.SLOT_CODE and B.POL_SEQ = trim(A.POL_SEQ) AND A.bl_no  = (case when (b.bill_no IS NULL OR b.bill_no::text = '') then b.bill_no else b.bill_no END) where A.BL_NO= ? ";

	public static final String GET_SLOT_STATUS_SG = "SELECT (CASE WHEN SUM(A.D20+A.D40+A.M20+A.M40+A.R20+A.R40+A.OOG20+A.OOG40) <= SUM(B.D20+B.D40+B.M20+B.M40+B.R20+B.R40+B.OOG20+B.OOG40) THEN 'Y' "
			+ "ELSE 'N' END ) AS FLAG    FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	SLOT_SUM_TOTAL_SIN_FLS B "
			+ "on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
			+ "and B.FPOD = (case when (A.FPOD IS NOT NULL AND A.FPOD::text <> '') then A.FPOD else A.POD end ) "
			+ "and B.slot = A.SLOT_CODE and B.POL_SEQ = trim(A.POL_SEQ) AND A.bl_no  = (case when (b.bill_no IS NULL OR b.bill_no::text = '') then b.bill_no else b.bill_no END) where A.BL_NO= ? ";

	public static final String GET_LEG_FOR_INVOICE = "select leg_Flag from phc_invoice_bl_dtl where invoice_no=?";

	public static final String GET_2ND_LEG_VOYAGE_DTLS_WITH_BL_NO = "select ls.voyage_id voyage, ls.pol,ls.pod,ls.fpod as pod,ls.mlo from bill_of_lading_hdr  blhdr "+
			"inner join loading_summary ls on ls.loading_id = blhdr.loading_no "+
			"where bl_no=? ";
	
	public static final String GET_2ND_LEG_VOYAGE_DTLS_WITH_BL_NO_THC = "select ls.voyage_id voyage, ls.pol,ls.pod,ls.fpod,ls.mlo from bill_of_lading_hdr  blhdr "+
			"inner join loading_summary ls on ls.loading_id = blhdr.loading_no "+
			"where bl_no=? ";
	
	public static final String GET_SLOT_STATUS_SG_WITHOUT_CONDITON = "SELECT (CASE WHEN SUM(A.D20+A.D40+A.M20+A.M40+A.R20+A.R40+A.OOG20+A.OOG40) <= SUM(B.D20+B.D40+B.M20+B.M40+B.R20+B.R40+B.OOG20+B.OOG40) THEN 'Y' "
			+ "ELSE 'N' END ) AS FLAG    FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	SLOT_SUM_TOTAL_SIN_FLS B "
			+ "on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
			+ "and B.FPOD = (case when (A.FPOD IS NOT NULL AND A.FPOD::text <> '') then A.FPOD else A.POD end ) "
			+ "and B.slot = A.SLOT_CODE and B.POL_SEQ = trim(A.POL_SEQ)  where A.BL_NO= ? ";
	
	public static final String GET_SLOT_STATUS_DXB_WITHOUT_CONDITON = "SELECT (CASE WHEN SUM(A.D20+A.D40+A.M20+A.M40+A.R20+A.R40+A.OOG20+A.OOG40) <= SUM(B.D20+B.D40+B.M20+B.M40+B.R20+B.R40+B.OOG20+B.OOG40) THEN 'Y' "
	+ "ELSE 'N' END ) AS FLAG    FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	SLOT_SUM_TOTAL_DXB_FLS B "
	+ "on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
	+ "and B.FPOD = (case when (A.FPOD IS NOT NULL AND A.FPOD::text <> '') then A.FPOD else A.POD end ) "
	+ "and B.slot = A.SLOT_CODE and B.POL_SEQ = trim(A.POL_SEQ) where A.BL_NO= ? ";
	
	public static String getCustomerListByVoyage = " select distinct l.mlo as id,m.mlo_short_name || '-' || m.mlo_name as text from loading_summary l, mlo_master m "
			+ " where m.mlo_code = l.mlo and l.VOYAGE_id=? order by text";
	
	public final static String SELECT_PENDING_PHC_INVOICE(PHCFilterBean bean,String bl){
		String 	sql="";
		if(bl != null){
			sql=" select * from (SELECT  to_char(l.sailing_dt,'DD/MM/YYYY') as sailingdt,bl_no blNo,VESSEL_NAME vessel, l.voyage_id voyage,l.pol,l.pod,l.fpod,coalesce(l.POT,'-') pot,trim(l.port_sequence) as polSeq,trim(l.pod_seq) as podSeq, " 
				+"  mlo.mlo_name as customerName, l.mlo as mlo,m20,m40,m45,d20,d40,d45,r20,r40,OOG20 as oog20,OOG40 as oog40, "
				+"  ri20,ri40, M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20 as total20 ,M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40  AS TOTAL40,(M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20+M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40 ) as  totContainers, " 
				+"  NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, FLEXI_20 as flexi20,FLEXI_40 as flexi40,IMCO_20 as im20,IMCO_40 as im40,OOG_SLOT_LOSS oogSlotLoss,case when (l.SHIPMENT IS NULL OR SHIPMENT ='' or  l.SHIPMENT ='null') then '-' else l.SHIPMENT end as shipment,  "
				+"  l.flag as flag,COALESCE(REMARKS,'-') remarks  "
				+"	FROM LOADING_SUMMARY l inner join bill_of_lading_hdr on loading_id=loading_no  inner join voyage v on l.voyage_id=v.voyage_id "  
				+"	inner join vessel_master on vessel_id =vessel_code "
				+"	inner join mlo_master mlo on mlo.mlo_code=l.mlo "
				+"	WHERE   l.approved_by is not null and"
				+ " bl_no='"+bl+"')  as t1  "; 
		}else{
		sql="  select * from VIEW_PHC_PENDING_LIST where blno is not null ";
					if(!CommonUtil.returnEmptyForNull(bean.getVoyage()).isEmpty()){
						sql+=" and voyageid='"+bean.getVoyage()+"'";
					}
					if(!CommonUtil.returnEmptyForNull(bean.getPol()).isEmpty()){
						sql+=" and pol='"+bean.getPol()+"'";
					}
					if(!CommonUtil.returnEmptyForNull(bean.getPod()).isEmpty()){
						sql+=" and pod='"+bean.getPod()+"'";
					}
					if(!CommonUtil.returnEmptyForNull(bean.getCustomerCode()).isEmpty()){
						sql+=" and mloCode='"+bean.getCustomerCode()+"'";
					}
					if(!CommonUtil.returnEmptyForNull(bean.getBlNo()).isEmpty()){
						sql+=" and blno='"+bean.getBlNo()+"'";
					}
		}
			return sql;
	}

	public final static String GET_CONTAINER_RATE_DETAILS="select PORT_CODE as portCode,RATE as conRate,SERVICE as service,CONTAINER_TYPE as conType from PHC_RATES_CONTAINER  WHERE port_code='PSA' ORDER BY CONTAINER_TYPE,PORT_CODE desc ";
	
	public static final String sGetVesselId = "select vessel_id from voyage where voyage_id= ? ";
	
	public static final String voyage_company = "select company_wise from voyage where voyage_id = ? ";

	
	public static final String sGetSectorId = "select sector_id from voyage where voyage_id= ? ";
	
	public final static String GET_OUT_BOUND_TRANS_DETAILS="SELECT local_ts_ind FROM outbound_tans_local_dtl";
	
	public final static String GET_IN_BOUND_TRANS_DETAILS="SELECT local_ts_ind FROM inbound_tans_local_dtl";
	
	public final static String sGet_payer_list="select distinct pm.payer_code as id, pm.payer_name as text  from mlo_master_dtl mlo INNER JOIN PAYER_BL_DOC_FEE pbl on mlo.payer_id=pbl.payer_code INNER JOIN payer_master pm on pm.payer_code=pbl.payer_Code where mlo_code= ? ";
	
	//public final static String sGet_payer_list_outbound="select distinct pm.payer_code as id, pm.payer_name as text  from mlo_master_dtl mlo INNER JOIN payer_master pm on pm.payer_code=mlo.payer_ID where (mlo.port_code='PSA' OR pod='PSA' )  AND payer_country_id= ? AND  mlo_code= ?";
	
	public final static String  sGet_PHC_payer_FOR_outbound_invoice_OF =" select distinct  payer_code as id,payer_name as text ,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry,q.quotation_no quotationNo,qpp.terms_of_shipment shipment,qpp.dis_charge_included disChargeIncluded "
			+ " from singleinvoice_hdr sh INNER JOIN singleinvoice_bl_dtl " 
			+ " sbl on sh.invoice_no =sbl.invoice_no inner join quotation q on q.quotation_no =sh.quotation_no inner join quotation_port_pair qpp on q.quotation_no=qpp.quotation_no "
			+ " INNER JOIN payer_master pm on qpp.phc_payer=pm.payer_code "
			+ " INNER JOIN country_master cm  on pm.payer_country_id=cm.country_id "
			+ "	where bl_no= ? and qpp.pol='PSA'  and q.mlo_id= ? and qpp.pod= ?";
	
	public final static String  sGet_OF_payer_FOR_outbound_invoice_OF =" select distinct  payer_code as id,payer_name as text ,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry,q.quotation_no quotationNo,qpp.terms_of_shipment shipment,qpp.dis_charge_included disChargeIncluded "
			+ " from singleinvoice_hdr sh INNER JOIN singleinvoice_bl_dtl " 
			+ " sbl on sh.invoice_no =sbl.invoice_no inner join quotation q on q.quotation_no =sh.quotation_no inner join quotation_port_pair qpp on q.quotation_no=qpp.quotation_no "
			+ " INNER JOIN payer_master pm on qpp.shipper_id=pm.payer_code "
			+ " INNER JOIN country_master cm  on pm.payer_country_id=cm.country_id "
			+ "	where bl_no= ? and qpp.pol='PSA'  and q.mlo_id= ? and qpp.pod= ?";
	
	public final static String  sGet_PHC_payer_FOR_inbound_invoice_OF =" select distinct  payer_code as id,payer_name as text ,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry,q.quotation_no quotationNo,qpp.terms_of_shipment shipment,qpp.dis_charge_included disChargeIncluded "
			+ " from singleinvoice_hdr sh INNER JOIN singleinvoice_bl_dtl " 
			+ " sbl on sh.invoice_no =sbl.invoice_no inner join quotation q on q.quotation_no =sh.quotation_no inner join quotation_port_pair qpp on q.quotation_no=qpp.quotation_no "
			+ " INNER JOIN payer_master pm on qpp.phc_payer=pm.payer_code "
			+ " INNER JOIN country_master cm  on pm.payer_country_id=cm.country_id "
			+ "	where bl_no= ? and qpp.pod='PSA'  and q.mlo_id= ? and qpp.pol= ? ";
	
	public final static String  sGet_OF_payer_FOR_inbound_invoice_OF =" select distinct  payer_code as id,payer_name as text ,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry,q.quotation_no quotationNo,qpp.terms_of_shipment shipment,qpp.dis_charge_included disChargeIncluded  "
			+ " from singleinvoice_hdr sh INNER JOIN singleinvoice_bl_dtl " 
			+ " sbl on sh.invoice_no =sbl.invoice_no inner join quotation q on q.quotation_no =sh.quotation_no inner join quotation_port_pair qpp on q.quotation_no=qpp.quotation_no "
			+ " INNER JOIN payer_master pm on qpp.shipper_id=pm.payer_code "
			+ " INNER JOIN country_master cm  on pm.payer_country_id=cm.country_id "
			+ "	where bl_no= ?  and q.mlo_id= ? and qpp.pol= ? and qpp.pod='PSA' ";
	
	public final static String  sGet_payer_list_outbound_invoice=" select   payer_code as id,payer_name as text ,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry "
																+ " from singleinvoice_hdr sh INNER JOIN singleinvoice_bl_dtl " 
																+ " sbl on sh.invoice_no =sbl.invoice_no INNER JOIN payer_master pm on pm.acct_head_code=agent "
																+ " INNER JOIN country_master cm  on pm.payer_country_id=cm.country_id "
																+ "	where bl_no= ? ";
	
	public final static String sGet_payer_list_outbound_quot="select distinct quotation.quotation_dt,pm.payer_code as id, payer_name as text,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry,quotation.quotation_no quotationNo,quotation_port_pair.terms_of_shipment shipment,quotation_port_pair.dis_charge_included disChargeIncluded "
															+" from quotation,quotation_port_pair,payer_master pm,country_master cm where quotation.quotation_no=quotation_port_pair.quotation_no " 
															+" and quotation.active='Y' and quotation_port_pair.phc_payer=pm.payer_code and pm.payer_country_id=cm.country_id  "
//															+ "and  now()::date between valid_from::date and valid_till::date  "
															+ "and (quotation_port_pair.pol='PSA')  and quotation.mlo_id= ? and quotation_port_pair.pod= ?  order by quotation.quotation_dt desc  "; 

	public final static String sGet_payer_list_outbound_quot_payer="select distinct quotation.quotation_dt,pm.payer_code as id, payer_name as text,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry,quotation.quotation_no quotationNo,quotation_port_pair.terms_of_shipment shipment,quotation_port_pair.dis_charge_included disChargeIncluded "
			+" from quotation,quotation_port_pair,payer_master pm,country_master cm where quotation.quotation_no=quotation_port_pair.quotation_no " 
			+" and quotation.active='Y' and quotation_port_pair.shipper_id = pm.payer_code and pm.payer_country_id=cm.country_id  "
//			+ "and  now()::date between valid_from::date and valid_till::date  "
			+ "and (quotation_port_pair.pol='PSA')  and quotation.mlo_id= ? and quotation_port_pair.pod= ? order by quotation.quotation_dt desc "; 

	public final static String sGet_payer_list_outbound_quot1="select distinct pm.payer_code as id, payer_name as text,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry "
			+" from quotation,quotation_port_pair,payer_master pm,country_master cm where quotation.quotation_no=quotation_port_pair.quotation_no " 
			+" and quotation.active='Y' and quotation_port_pair.phc_payer=pm.payer_code and pm.payer_country_id=cm.country_id  "
//			+ "and now()::date between valid_from::date and valid_till::date "
			+ " and (quotation_port_pair.pol='PSA')  and quotation.mlo_id= ?"; 

	public final static String sGet_payer_list_inbound_quot_payer="select distinct quotation.quotation_dt,pm.payer_code as id, payer_name as text,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry,quotation.quotation_no quotationNo,quotation_port_pair.terms_of_shipment shipment,quotation_port_pair.dis_charge_included disChargeIncluded "
			+" from quotation,quotation_port_pair,payer_master pm,country_master cm where quotation.quotation_no=quotation_port_pair.quotation_no " 
			+" and quotation.active='Y' and quotation_port_pair.shipper_id = pm.payer_code and pm.payer_country_id=cm.country_id  "
//			+ "and  now()::date between valid_from::date and valid_till::date  "
			+ "and (quotation_port_pair.pod='PSA')  and quotation.mlo_id= ? and quotation_port_pair.pol= ? order by quotation.quotation_dt desc "; 

	public final static String sGet_payer_list_outbound=" select distinct pm.payer_code as id, payer_name as text,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry 	from mlo_master_dtl mlo INNER JOIN payer_master pm on pm.payer_code=mlo.payer_ID INNER JOIN country_master cm on pm.payer_country_id=cm.country_id 	where (mlo.port_code='PSA' OR pod='PSA' ) AND payer_country_id= ? AND  mlo_code= ?";
	
	public final static String sGet_payer_list_inBound="select distinct payer_id from mlo_master_dtl ml INNER JOIN payer_master pm on pm.payer_code=ml.payer_id  where mlo_code = ? and (pod='PSA' or port_Code='PSA' )";
	
	public final static String S_GET_OUT_BOUND_PHC_DTLS=" select VESSEL_NAME as vessel,voyage_no as voyage,mlo.mlo_name as customerName, otdb.FT_MLO as mlo,pol_CODE as pol,POD_CODE as pod,FPOD_cODE as fpod, "
														+" case when pot_code is null or pot_code ='' then '-' else pot_code end as pot,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40,dh40,rh40,di20,di40, "
														+" local_ts_ind as service ,shipment,do_fee as doFee,bl as blCount,id as slNo,to_char(otdb.created_date,'dd/mm/yyyy') createdDate from outbound_tans_local_dtl otdb inner join voyage v on otdb.voyage_no=v.voyage_id  "
														+" inner join vessel_master vm on otdb.vessel_id =vessel_code  "
														+" inner join mlo_master mlo on mlo.mlo_code=otdb.FT_MLO  "
														+" where voyage_no = ? and pol_CODE=? AND POL_SEQ= ? AND POD_CODE= ? AND pod_Sequence= ? AND FPOD_cODE=? AND FT_MLO= ? and invoiced=0";
	
	public final static String S_GET_IN_BOUND_PHC_DTLS=" select FT_MLO as payer, vESSEL_NAME as vessel,voyage_no as voyage, pol_CODE as pol,POD_CODE as pod,FPOD_cODE as fpod, " 
			 +" case when pot_code is null or pot_code ='' then '-' else pot_code end as pot,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40,dh40,rh40,di20,di40,(M20 + D20 + R20+ OOG20 + RI20) as total20 ,(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40)  AS total40, " 
			 +" local_ts_ind as service,shipment,do_fee as doFee,bl as blCount,id as slNo,to_char(itdb.created_date,'dd/mm/yyyy') createdDate from inbound_tans_local_dtl itdb "
			 +" inner join voyage v on itdb.voyage_no=v.voyage_id	inner join vessel_master vm on itdb.vessel_id =vessel_code " 
			 +" where voyage_no = ? and pol_CODE=? AND POL_SEQ= ? and POD_CODE= ? AND pod_Seq= ? AND FPOD_cODE=? AND FT_MLO_code =? and  invoiced=0";
	
	/*public final static String S_GET_in_BOUND_PHC_DTLS="select  distinct itdb.FT_MLO as payer,VESSEL_NAME as vessel,voyage_no as voyage, pol_CODE as pol,POD_CODE as pod,FPOD_cODE as fpod, " 
	 										+ " case when pot_code is null or pot_code ='' then '-' else pot_code end as pot,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40,dh40,rh40,di20,di40, " 
	 										+" local_ts_ind,shipment from inbound_tans_local_dtl itdb inner join mlo_master_dtl pm on pm.payer_id=itdb.FT_MLO inner join mlo_master mlo on mlo.mlo_code=pm.mlo_code " 
	 										+" inner join voyage v on itdb.voyage_no=v.voyage_id	inner join vessel_master vm on itdb.vessel_id =vessel_code "
	 										+"	where voyage_no = ? and POD_CODE= ? AND pod_Seq= ? AND FPOD_cODE=? AND FT_MLO =?";*/
	
	public final static String S_GET_in_BOUND_PHC_DTLS="select  vESSEL_NAME as vessel,voyage_no as voyage, pol_CODE as pol,POD_CODE as pod,FPOD_cODE as fpod, " 
 +" case when pot_code is null or pot_code ='' then '-' else pot_code end as pot,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40,dh40,rh40,di20,di40,(M20 + D20 + R20+ OOG20 + RI20) as total20 ,(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40)  AS total40, " 
 +" local_ts_ind as service,shipment,do_fee as doFee,bl as blCount,id as slNo from inbound_tans_local_dtl itdb "
 +" inner join voyage v on itdb.voyage_no=v.voyage_id	inner join vessel_master vm on itdb.vessel_id =vessel_code " 
 +" where voyage_no = ? and pol_CODE=? AND POL_SEQ= ? and POD_CODE= ? AND pod_Seq= ? AND FPOD_cODE=? AND FT_MLO =? and  invoiced=0";
	
	public static final String sGetPHCInvoiceList_temp = "select * from(select a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as invoice_dt, "
			+ " c.vessel_name,m.mlo_name as mlo_name ,p.payer_name as payer,b.voyage,a.phc_company_code,b.bl_no as blNo from  "
			+ " temp_phc_invoice_bl_dtl b, vessel_master c ,mlo_master m, temp_phc_invoice_hdr a left outer join payer_master p on payer=p.acct_head_code where b.vessel = c.vessel_code and "
			+ " a.invoice_no = b.invoice_no and customer=m.acct_head_code order by a.created_dt desc) temp limit 10000 ";
	
	
	public final static String sGetPHCInvoiceFilterList(PHCFilterBean bean){
		String wherCondition="";
		if(!CommonUtil.returnEmptyForNull(bean.getVoyage()).isEmpty()){
			wherCondition+=" voyage='"+bean.getVoyage()+"'";
		}
		if(!CommonUtil.returnEmptyForNull(bean.getPol()).isEmpty()){
			wherCondition+=" and pol='"+bean.getPol()+"'";
		}
		if(!CommonUtil.returnEmptyForNull(bean.getPod()).isEmpty()){
			wherCondition+=" and pod='"+bean.getPod()+"'";
		}
		if(!CommonUtil.returnEmptyForNull(bean.getCustomerCode()).isEmpty()){
			wherCondition+=" and mlo_Code='"+bean.getCustomerCode()+"'";
		}
		if(!CommonUtil.returnEmptyForNull(bean.getBlNo()).isEmpty()){
			wherCondition+=" and bl_no='"+bean.getBlNo()+"'";
		}
		

		String query="select a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as invoice_dt, "
				+ " c.vessel_name,m.mlo_name as mlo_name ,p.payer_name as payer,b.voyage,a.phc_company_code,b.bl_no as blNo from  "
				+ " phc_invoice_bl_dtl b, vessel_master c ,mlo_master m, phc_invoice_hdr a left outer join payer_master p on payer=p.acct_head_code where b.vessel = c.vessel_code and "
			+ " a.invoice_no = b.invoice_no and customer=m.acct_head_code and "
			+ wherCondition
			+ "order by a.created_dt desc";
		
		return query;
	};
			

	
	public static final String GET_PAYER_BASED_ON_MLO="select distinct payer_id as payerId,payer_name as payerName from mlo_master_dtl  ml INNER JOIN payer_master pm on pm.payer_code=ml.payer_id where mlo_code =? and port_code = ? and (pod='PSA')";
	
	public final static String sGet_payer_list_inbound_quot="select distinct pm.payer_code as payerId,pm.payer_code id, payer_name as text,payer_name as payerName,quotation.quotation_no quotationNo,quotation_port_pair.terms_of_shipment shipment,quotation_port_pair.dis_charge_included disChargeIncluded "
			+" from quotation,quotation_port_pair,payer_master pm,country_master cm where quotation.quotation_no=quotation_port_pair.quotation_no " 
			+" and quotation.active='Y' and quotation_port_pair.phc_payer=pm.payer_code and pm.payer_country_id=cm.country_id  and "
//			+" now()::date between valid_from::date and valid_till::date  and "
			+ " (quotation_port_pair.pod='PSA')  and quotation.mlo_id= ? and quotation_port_pair.pol= ?";  
	
	public final static String GET_2LEG_PHC_DTL(String bookdtlid){
	
		return "select * from (SELECT  to_char(l.sailing_dt,'DD/MM/YYYY') as sailingdt,bl_no blNo,VESSEL_NAME vessel, l.voyage_id voyage,l.pol,l.pod,l.fpod,coalesce(l.POT,'-') pot,trim(l.port_sequence) as polSeq,trim(l.pod_seq) as podSeq, "  
						+" mlo.mlo_name as customerName, l.mlo as mlo,m20,m40,m45,d20,d40,d45,r20,r40,OOG20 as oog20,OOG40 as oog40, "
						+" ri20,ri40, M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20 as total20 ,M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40  AS TOTAL40,ri20,ri40, (M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20+M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40 ) as  totContainers, "
						+" NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, FLEXI_20 as flexi20,FLEXI_40 as flexi40,IMCO_20 as im20,IMCO_40 as im40,OOG_SLOT_LOSS oogSlotLoss,case when (l.SHIPMENT IS NULL OR SHIPMENT ='' or  l.SHIPMENT ='null') then '-' else l.SHIPMENT end as shipment, "  
						+" l.flag as flag,COALESCE(REMARKS,'-') remarks  "
						+" FROM LOADING_SUMMARY l left join bill_of_lading_hdr on loading_id=loading_no  inner join voyage v on l.voyage_id=v.voyage_id "   
						+" inner join vessel_master on vessel_id =vessel_code " 
						+" inner join mlo_master mlo on mlo.mlo_code=l.mlo "
						+" WHERE   l.approved_by is not null and  book_dtl_id = '"+bookdtlid+"')  as t1 ";
	}
	
	public static String getPayerListWTHDTLS = " select payer_id as id, payer as text,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry from VW_MLO_PAYER vmp INNER JOIN payer_master PM ON payer_code=payer_id  INNER JOIN country_master cm on pm.payer_country_id=cm.country_id where mlo_code= ?";
	
	public final  static String getLoadingIdStack=" select loading_id,stack_type from loading_summary where loading_id in (select loading_no from bill_of_lading_hdr where bl_no = ?)";
	
	public final static String GET_FULL_PAYER = "select payer_code as id, payer_code ||'-'|| payer_name as text from payer_master where payer_active ='Y' order by payer_name ";
	
	
	
	public final static String sGet_payer_list_inbound_frtInvoice="select payer_code as payerId,payer_name as payerName  from singleinvoice_hdr sh INNER JOIN singleinvoice_bl_dtl " 
										+" sbl on sh.invoice_no =sbl.invoice_no INNER JOIN payer_master pm on pm.acct_head_code=agent "
										+" where bl_no= ? "; 

	public final static String sGet_payer_list_inbound_quot1="select distinct pm.payer_code as payerId, payer_name as payerName "
			+" from quotation,quotation_port_pair,payer_master pm,country_master cm where quotation.quotation_no=quotation_port_pair.quotation_no " 
			+" and quotation.active='Y' and quotation_port_pair.shipper_id=pm.payer_code and pm.payer_country_id=cm.country_id  and "
			+" now()::date between valid_from::date and valid_till::date  and (quotation_port_pair.pod='PSA')  and quotation.mlo_id= ?"; 

	
	public final static String getVoyageListNew = "select voyage_id from (select distinct VOYAGE.voyage_id from voyage "  
					+" INNER JOIN VOYAGE_PORT ON VOYAGE_PORT.VOYAGE_ID = VOYAGE.VOYAGE_ID "
					+" INNER JOIN inbound_tans_local_dtl itlb ON VOYAGE_PORT.VOYAGE_ID = itlb.VOYAGE_no "
					+" where  VOYAGE.vessel_id= ? and company_wise= ?  and VOYAGE_PORT.FROM_PORT_ID = 'PSA'  " 
					+" union "
					+" select distinct VOYAGE.voyage_id from voyage  "
					+" INNER JOIN VOYAGE_PORT ON VOYAGE_PORT.VOYAGE_ID = VOYAGE.VOYAGE_ID "
					+" INNER JOIN outbound_tans_local_dtl otlb ON VOYAGE_PORT.VOYAGE_ID = otlb.VOYAGE_no "
					+" where  VOYAGE.vessel_id= ? and company_wise= ?  and  VOYAGE_PORT.FROM_PORT_ID = 'PSA'  ) temp order by temp.voyage_id";

	
	public final static String Update_Out_in_Invoice(String tableName){
		
		return "UPDATE "+tableName+" SET Invoiced=1,phc_invoice_no=? where id = ?";
	}
	
	public final static String sGet_payer="select payer_code as payerId,payer_name as payerName  from  payer_master where payer_code= ? ";
	
	/*public final static String updateGeneralLedgerWithVoyage="update general_ledger set VOYAGE_cODE= ?, VESSEL_CODE= ? where PARTICULARS = ? ";*/
	
															//update general_ledger set voyage_code = ?, vessel_code = ?, port_code = ?, pod = ?, sector_code = ? where particulars = ?
	public final static String updateGeneralLedgerWithVoyage="update general_ledger set narration = ?,VOYAGE_CODE= ?, VESSEL_CODE= ?, PORT_CODE = ?, POD = ?, SECTOR_CODE = ? where PARTICULARS = ? ";
	
	public final static String GET_OUT_IN_DETAILS(String tableName){
		String sqlQuery="";
		if(tableName.equalsIgnoreCase("outbound_tans_local_dtl")){
			sqlQuery = "select id from BILL_OF_LADING_HDR b join  loading_summary lo on lo.loading_id = b.loading_no " 
					+"	inner join outbound_tans_local_dtl otlb on lo.voyage_id=otlb.voyage_no "
					+"	and lo.pol=otlb.pol_code and lo.pod=otlb.pod_Code and lo.fpod=otlb.fpod_Code "
					+"	and lo.port_Sequence::int=otlb.pol_Seq and lo.pod_Seq::int =otlb.pod_Sequence and lo.mlo=otlb.ft_mlo "
					+"	where bl_no= ? and invoiced=0 " ;
		}else{
			sqlQuery ="select id from BILL_OF_LADING_HDR b join  loading_summary lo on lo.loading_id = b.loading_no " 
					+" inner join inbound_tans_local_dtl itlb on lo.voyage_id=itlb.voyage_no "
					+" and lo.pol=itlb.pol_code and lo.pod=itlb.pod_Code and lo.fpod=itlb.fpod_Code "
					+" and lo.port_Sequence::int=itlb.pol_Seq and lo.pod_Seq::int =itlb.pod_Seq and lo.mlo=itlb.ft_mlo_code "
					+" where invoiced=0 and bl_no= ? ";
		}
		
		return sqlQuery;
	}
	
	public final static String GET_OUT_IN_DETAILS_loading(String tableName){
		String sqlQuery="";
		if(tableName.equalsIgnoreCase("outbound_tans_local_dtl")){
			sqlQuery = "select id from loading_summary lo  " 
					+"	inner join outbound_tans_local_dtl otlb on lo.voyage_id=otlb.voyage_no "
					+"	and lo.pol=otlb.pol_code and lo.pod=otlb.pod_Code and lo.fpod=otlb.fpod_Code "
					+"	and lo.port_Sequence::int=otlb.pol_Seq and lo.pod_Seq::int =otlb.pod_Sequence and lo.mlo=otlb.ft_mlo "
					+"	where lo.approved_by is not null and lo.loading_id= ? and invoiced=0 " ;
		}else{
			sqlQuery ="select id from loading_summary lo  " 
					+" inner join inbound_tans_local_dtl itlb on lo.voyage_id=itlb.voyage_no "
					+" and lo.pol=itlb.pol_code and lo.pod=itlb.pod_Code and lo.fpod=itlb.fpod_Code "
					+" and lo.port_Sequence::int=itlb.pol_Seq and lo.pod_Seq::int =itlb.pod_Seq and lo.mlo=itlb.ft_mlo_code "
					+" where lo.approved_by is not null and invoiced=0 and lo.loading_id = ? ";
		}
		
		return sqlQuery;
	}
	
//	public final static String GET_PHC_PAYER_FOR_OUTBOUND(String index){
//		return " select distinct  payer_code as id,pm.payer_name as text ,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry "
//				+"	from outbound_tans_local_dtl otld INNER JOIN payer_master pm  "
//				+"	on otld.payer_name =pm.payer_code  "
//				+"	INNER JOIN country_master cm  on pm.payer_country_id=cm.country_id " 
//				+"	where id in ("+index+") ";
//	}
	
	public final static String GET_PHC_PAYER_FOR_OUTBOUND(String voyage,String pol,String pod,String cust){
		return " select distinct  payer_code as id,pm.payer_name as text ,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry "
				+"	from outbound_tans_local_dtl otld INNER JOIN payer_master pm  "
				+"	on otld.payer_name =pm.payer_code  "
				+"	INNER JOIN country_master cm  on pm.payer_country_id=cm.country_id " 
				+"	where  otld.voyage_no='"+voyage+"' and ft_mlo='"+cust+"' and otld.pol_code='"+pol+"' and otld.fpod_code='"+pod+"' limit 1";
	}
	
	public final static String GET_IN_OUT_BOUND_CONTAINER_DETAILS(String pol,String phcInvoiceNo){
		String query="";
		if(pol.equalsIgnoreCase("PSA")){
			query ="WITH tempOutBound "
					+ "AS ( "
					+ "	SELECT voyage_no AS voyage,ft_mlo AS mlo,local_ts_ind AS service,pol_Seq AS polSeq "
					+ "	      ,pol_Code AS pol,pod_sequence AS podseq,pod_Code AS pod,fpod_code AS fpod FROM phc_invoice_hdr pid "
					+ "	INNER JOIN phc_inv_con_dtl pcd ON pid.invoice_no = pcd.invoice_no "
					+ "	INNER JOIN outbound_tans_local_dtl otd ON otd.phc_invoice_no = pcd.invoice_no "
					+ "	WHERE pid.invoice_no = '"+phcInvoiceNo+"' "
					+ "	) "
					+ " SELECT vessel_id as vesselName,VOYAGE_id as voyageCode,ft_mlo as mloName,pol_code as pol,fpod_Code AS pod "
					+ "	,CONTAINER_NO AS containerNumber,ctr_size as slotSize,WEIGHT,capacity_type AS containerType "
					+ "	,class AS imcoCode,remarks_slot AS remarks,pmpol.port_iso_code AS polISOCode,pmpod.port_iso_code AS podISOCode "
					+ " FROM ctr_dtl ctid LEFT JOIN port_master pmpol ON pmpol.port_code = pol_code "
					+ " LEFT JOIN port_master pmpod ON pmpod.port_code = fpod_Code "
					+ " WHERE (voyage_id,pol_code,pod_code,fpod_Code,ft_mlo,local_ts_ind) IN ( "
					+ " SELECT voyage,pol,pod,fpod,get_company(mlo),service FROM tempOutBound ) ";
		}else{
			query= " WITH tempInbound "
							+ "AS ( "
							+ "	SELECT voyage_no AS voyage,ft_mlo_code AS mlo,ft_mlo AS payer,local_ts_ind AS service,pol_Seq AS polSeq "
							+ "	      ,pol_Code AS pol,pod_Seq AS podseq,pod_Code AS pod,fpod_code AS fpod FROM phc_invoice_hdr pid "
							+ "	INNER JOIN phc_inv_con_dtl pcd ON pid.invoice_no = pcd.invoice_no "
							+ "	INNER JOIN inbound_tans_local_dtl itd ON itd.phc_invoice_no = pcd.invoice_no "
							+ "	WHERE pid.invoice_no = '"+phcInvoiceNo+"' "
							+ "	) "
							+ "SELECT vessel_id as vesselName,VOYAGE_id as voyageCode,ft_mlo_code as mloName,pol_code as pol,fpod_Code AS pod "
							+ "	,CONTAINER_NO AS containerNumber,ctr_size as slotSize,WEIGHT,capacity_type AS containerType "
							+ "	,class AS imcoCode,remarks_slot AS remarks,pmpol.port_iso_code AS polISOCode,pmpod.port_iso_code AS podISOCode "
							+ "FROM ctr_dtl_inbound_psa ctid LEFT JOIN port_master pmpol ON pmpol.port_code = pol_code "
							+ "LEFT JOIN port_master pmpod ON pmpod.port_code = fpod_Code "
							+ "WHERE (voyage_id,pol_code,pod_code,fpod_Code,ft_mlo_code,ft_mlo,local_ts_ind) IN ( "
							+ "SELECT voyage,pol,pod,fpod,get_company(mlo),payer,service FROM tempInbound )";
			
		}
		return query;
	}
	
	
	public final static String GET_INDV_CONTAINER_RATE_DETAILS="select RATE as conRate from PHC_RATES_CONTAINER  WHERE port_code=? and service=? and CONTAINER_TYPE=?";

	public final static String addphcInvoiceDOFeeDtl = "insert into phc_inv_door_open_fee "
			+ "(invoice_no, CONTAINER_TYPE,qty, rate,service,sl_no,SUR_ID,usd_amt) values " + "(?, ?, ?, ?,?,?,?,?)";
	
	public final static String GET_PHC_INVOICE_OD_DETAIL_VIEW_NEW = "select distinct ahm.acct_head_name as crdtlAccountHead, CASE WHEN service='L' THEN 'LOCAL' WHEN service='T' THEN 'TRANSHIPMENT' end as service,  "
			+ "container_type as conType, coalesce(rate,'0') as conRate,coalesce(qty,'0') as noOfCon,coalesce((pcon.QTY * pcon.RATE),'0')  as tcamount, coalesce(pcon.USD_AMT,'0') as bcamount from phc_invoice_dtl pdtl "
			+ "LEFT JOIN phc_inv_door_open_fee pcon on pcon.invoice_no = pdtl.invoice_no LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code= particulars "
			+ "where pdtl.invoice_no=? and pdtl.particulars not in ('40050004','40050002') order by container_type";

	public final static String GET_INBOUND_DETAILS = "select * from inbound_tans_local_dtl where id=?";
	
	public final static String GET_OUTBOUND_DETAILS = "select * from outbound_tans_local_dtl where id=?";
	
	public final static String EXCLUSION_BL_LIST = "with t as (SELECT  to_char(l.sailing_dt,'DD/MM/YYYY') as sailingdt,bl_no blNo,VESSEL_NAME vessel, l.voyage_id voyage,l.pol,l.pod,l.fpod, "
			+ " coalesce(l.POT,'-') pot,trim(l.port_sequence) as polSeq,trim(l.pod_seq) as podSeq,  "
			+ "   mlo.mlo_name as customerName, l.mlo as mlo,m20,m40,m45,d20,d40,d45,r20,r40,OOG20 as oog20,OOG40 as oog40, "
			+ " ri20,ri40, M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20 as total20 ,M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40  AS TOTAL40, "
			+ " (M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20+M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40 ) as  totContainers,  "
			+ " NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, FLEXI_20 as flexi20,FLEXI_40 as flexi40,IMCO_20 as im20,IMCO_40 as im40, "
			+ " OOG_SLOT_LOSS oogSlotLoss,case when (l.SHIPMENT IS NULL OR SHIPMENT ='' or  l.SHIPMENT ='null') then '-' else l.SHIPMENT end as shipment,   "
			+ " l.flag as flag,COALESCE(REMARKS,'-') remarks ,sector_id as  sectorId    "
			+ " FROM LOADING_SUMMARY l inner join bill_of_lading_hdr on loading_id=loading_no  inner join voyage v on l.voyage_id=v.voyage_id "
			+ " inner join vessel_master on vessel_id =vessel_code  "
			+ " inner join mlo_master mlo on mlo.mlo_code=l.mlo  "
			+ " WHERE   l.approved_by is not null )  "
			+ " select t1.blNo from t inner join t t1 on t1.mlo=t.mlo and t1.voyage=t.voyage and t.pol=t1.pol and  t.pod=t1.pod and t.fpod= t1.fpod "
			+ " and t.polSeq=t1.polSeq and t.podSeq=t1.podSeq where t.blNo=? and t1.blNo not in((select bl_no from exclusion_bl) union (select ?::character varying))";
	
	public final static String INSERT_EXCLUSION_BL = "insert into exclusion_bl(bl_no,remarks) values(?,?)";

	public final static String CHECK_PAYMENT = "with t as (select distinct case when payment='N' then false else true end payment from inbound_tans_local_dtl where phc_invoice_no = ? union select distinct case when payment='N' then false else true end payment from outbound_tans_local_dtl where phc_invoice_no = ? ), tcount as (select count(*) from t) select distinct (case when tcount.count > 1 then false else payment end )from t, tcount";
	
	public final static String GET_DF_OUTBOUND_PAYER_LIST = "select payer_code as id,payer_name as text,'FIFO' as shipment,'Defined' as quotationNo from df_payer_outbound where mlo_code=? ";
	
	public final static String INV_VOYAGE_TO_BE_INVOICED = "select distinct voyage_id voyageId from loading_summary  where approved_dt  is not null and approved_by is not null  and approved_dt::date>to_date('01/06/2024','dd/mm/yyyy') and billing_terms !='Not to be Invoiced' and billing_terms !='SWAP' and (pol ='PSA' or pod='PSA') and slot_code::text = 'BA1000' and voyage_id in(select distinct voyage_no from inbound_tans_local_dtl where invoiced=0  and voyage_no is not null and voyage_no !='' and voyage_no not in ('TESTING-0004')   union all   select distinct voyage_no from outbound_tans_local_dtl  where invoiced=0 and voyage_no is not null and voyage_no !='' and voyage_no not in ('TESTING-0004') ) order by voyage_id";

//	public final static String INV_VOYAGE_TO_BE_INVOICED = "select distinct voyage_id voyageId from loading_summary  where approved_dt  is not null and approved_by is not null  and billing_terms !='Not to be Invoiced' and billing_terms !='SWAP' and (pol ='PSA' or pod='PSA') and voyage_id in('HLOY-0070','WH513-0053E-D-1')  order by voyage_id";

	public final static String GET_TODAY_INV_LIST = "select invoice_no invoiceNo from phc_invoice_hdr where invoice_no ilike '%PHC%' and invoice_dt  ::date=now()::date and mode='A' and invoice_no  not in(select unnest(string_to_array(string_agg(generated_invoices,','), ',')) from phc_invoice_automation_session_list where mail_timing::date=now()::date)  order by invoice_no ";

	public final static String GET_AUTOMATED_INVOICE_LIST = "select a.invoice_no invoiceNo, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as invoiceDate,   c.vessel_name vesselName,m.mlo_name as mloName ,p.payer_name as payerPHC,b.voyage,a.phc_company_code,b.bl_no as blNo,amttotal as totalTCAmount from  phc_invoice_bl_dtl b, vessel_master c ,mlo_master m, phc_invoice_hdr a left outer join payer_master p on payer=p.acct_head_code where b.vessel = c.vessel_code and  a.invoice_no = b.invoice_no and customer=m.acct_head_code and a.invoice_no ilike '%PHC%' and  a.invoice_dt::date=now()::date and mode='A'  and a.invoice_no not in(select unnest(string_to_array(string_agg(generated_invoices,','), ',')) from phc_invoice_automation_session_list where mail_timing::date=now()::date) order by a.invoice_no asc";
	
	public final static String INSERT_INV_AUTOMATION_MAIL = "insert into phc_invoice_automation_session_list(generated_invoices,mail_timing) values(?,now())";
	
	public final static String getVoyageListR = " select distinct VOYAGE.voyage_id from voyage   INNER JOIN VOYAGE_PORT ON VOYAGE_PORT.VOYAGE_ID = VOYAGE.VOYAGE_ID where vessel_id= ? and VOYAGE_PORT.FROM_PORT_ID = 'PSA' and (modified_by != ? or null_or_empty(modified_by)) order by VOYAGE.voyage_id ";

	
	public static final String SEARCHLIST = "with mailsent as ("
			+ "select ms.invoice_no,ms.send_dt from mail_sent_invoice ms where ms.error_log='SENT SUCCESS' and ms.invoice_no like '%PHC%' "
			+ "),temp1 as ( "
			+ "select    string_agg(TO_CHAR(ms.send_dt,'DD-MM-YYYY'),',')  as senddate,a.invoice_no as phcinvoiceCode, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as phcinvoiceDate,   "
			+ "(case when a.invoice_no in (select max(invoice_no) from phc_invoice_hdr where invoice_no like left(a.invoice_no,3)||'%') then 'Y' Else 'N' End) as isLast, "
			+ "c.vessel_name as vesselName,c.vessel_code,m.mlo_name as mloName ,m.mlo_code as mlo_code,p.payer_name as accountName,b.voyage,a.phc_company_code, b.bl_no as blNo,"
			+ "a.total as totalBCAmount,amttotal as totalTCAmount ,sbl.invoice_no fInvoiceNo,b.pol as pol,b.pod as pod from  phc_invoice_bl_dtl b "
			+ "inner join vessel_master c on b.vessel = c.vessel_code inner join phc_invoice_hdr a on a.invoice_no = b.invoice_no  "
			+ "inner join mlo_master m on customer=m.acct_head_code left join singleinvoice_bl_dtl sbl on sbl.bl_no=b.bl_no  "
			+ "left outer join payer_master p on payer=p.acct_head_code left join mailsent ms on ms.invoice_no = a.invoice_no  "
			+ "group by  a.invoice_no,b.invoice_dt,c.vessel_name,c.vessel_code,m.mlo_name,m.mlo_code,p.payer_name,b.voyage,b.bl_no,sbl.invoice_no,b.pol,b.pod  "
			+ "order by a.created_dt desc"
			+ ") "
			+ "select * from  temp1 where 1=1 and phcinvoicecode ilike '%PHC%' ";
	
	public static final String SEARCHLIST_THC = "with mailsent as ("
			+ "select ms.invoice_no,ms.send_dt from mail_sent_invoice ms where ms.error_log='SENT SUCCESS' and ms.invoice_no like '%THC%' "
			+ "),temp1 as ( "
			+ "select    string_agg(TO_CHAR(ms.send_dt,'DD-MM-YYYY'),',')  as senddate,a.invoice_no as phcinvoiceCode, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as phcinvoiceDate,   "
			+ "(case when a.invoice_no in (select max(invoice_no) from phc_invoice_hdr where invoice_no like left(a.invoice_no,3)||'%') then 'Y' Else 'N' End) as isLast, "
			+ "c.vessel_name as vesselName,c.vessel_code,m.mlo_name as mloName ,m.mlo_code as mlo_code,p.payer_name as accountName,b.voyage,a.phc_company_code, b.bl_no as blNo,"
			+ "a.total as totalBCAmount,amttotal as totalTCAmount ,sbl.invoice_no fInvoiceNo,b.pol as pol,b.pod as pod from  phc_invoice_bl_dtl b "
			+ "inner join vessel_master c on b.vessel = c.vessel_code inner join phc_invoice_hdr a on a.invoice_no = b.invoice_no  "
			+ "inner join mlo_master m on customer=m.acct_head_code left join singleinvoice_bl_dtl sbl on sbl.bl_no=b.bl_no  "
			+ "left outer join payer_master p on payer=p.acct_head_code left join mailsent ms on ms.invoice_no = a.invoice_no  "
			+ "group by  a.invoice_no,b.invoice_dt,c.vessel_name,c.vessel_code,m.mlo_name,m.mlo_code,p.payer_name,b.voyage,b.bl_no,sbl.invoice_no,b.pol,b.pod  "
			+ "order by a.created_dt desc"
			+ ") "
			+ "select * from  temp1 where 1=1 and phcinvoicecode ilike '%THC%' ";
	

	public static final String update_outbound = "update outbound_tans_local_dtl set invoiced =0,phc_invoice_no='' where phc_invoice_no =? ";

	public static final String update_inbound = "update inbound_tans_local_dtl set invoiced =0,phc_invoice_no='' where phc_invoice_no =? ";

	public static final String GET_PHC_INVOICE_DETAIL_VIEW_NEW_THC = "select distinct container_type as conType,ahm.acct_head_name as crdtlAccountHead, '-' as service,  coalesce(rate,'0') as conRate,coalesce(qty,'0') as noOfCon,coalesce(pdtl.amount,'0')  as tcamount, coalesce(pcon.USD_AMT,'0') as bcamount from phc_invoice_dtl pdtl LEFT JOIN phc_inv_con_dtl pcon on pcon.invoice_no = pdtl.invoice_no  and pdtl.sl_no = pcon.sl_no LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code= particulars  where pdtl.invoice_no= ? and pdtl.particulars not in ('40050004','40050002') order by container_type";

	public static final String getVoyageListTHC = "select distinct VOYAGE.voyage_id from voyage   INNER JOIN VOYAGE_PORT ON VOYAGE_PORT.VOYAGE_ID = VOYAGE.VOYAGE_ID where vessel_id= ? order by VOYAGE.voyage_id ";
}
