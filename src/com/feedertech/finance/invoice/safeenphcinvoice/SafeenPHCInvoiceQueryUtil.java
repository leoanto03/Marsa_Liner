package com.feedertech.finance.invoice.safeenphcinvoice;

import com.feedertech.common.util.CommonUtil;

public class SafeenPHCInvoiceQueryUtil {


	public static String GET_VESSEL_LIST = " select distinct sv.vessel_id id,(sv.vessel_id || '-' || sv.vessel_name) as text,sv.vessel_name from safeen_voyage sv order by vessel_id ASC  ";
	
	public static final String VW_LOADING_SLOT_WITH_SLOT_BL = "select * from vw_loading_vs_slot_bl(?)";

	public static final String check_BL_Exist_in_slot ="select count(*) from safeen_slot_msg_dtl  where bill_no IN (select bl_no from bill_of_lading_hdr where loading_no = ?)";	
	
	 public static final String GET_SPECIAL = "select special from safeen_loading_summary where loading_id=?";
	 
	 public static final String VW_LOADING_SLOT_WITH_SLOT="select * from vw_loading_vs_slot(?,?)"; 
	 
	 public static final String VW_LOADING_SLOT_WITH_OUT_SLOT="select * from vw_loading_vs_slot(?)"; 
	 
	 public static final String VW_LOADING_vs_BOOKING="select * from vw_loading_vs_booking(?)";
	 
	public final static String getSailingDt = "select to_char(l.sailing_dt,'DD/MM/YYYY') as sailing_dt from loading_summary l , bill_of_lading_hdr b where b.loading_no =l.loading_id and b.bl_no = ?";

	public final static String getExrate = "select e.CURRENCY as currency, round(value::numeric,3) as round from exchange_rate_table e where   e.CURRENCY='SGD' AND EX_DATE=TO_DATE(?,'DD/MM/YYYY')";

	public final static String getVoyageList = " select distinct VOYAGE.voyage_id from voyage   INNER JOIN VOYAGE_PORT ON VOYAGE_PORT.VOYAGE_ID = VOYAGE.VOYAGE_ID where vessel_id= ? and VOYAGE_PORT.FROM_PORT_ID = 'PSA'  order by VOYAGE.voyage_id ";

	public final static String getPHCRate = "select Rate from PHC_RATES_CONTAINER where container_type=? and location='C0003' and service=? and port_code=?";

	public final static String getPortList = " select distinct FROM_PORT_ID from safeen_voyage_port where voyage_id= ?  union SELECT DISTINCT FPOD FROM safeen_loading_summary WHERE voyage_id= ?  AND FPOD IS NOT NULL ";

	public static final String sGetAcctHeadDropDown = "select ACCT_HEAD_CODE as id,PAYER_NAME as text,PAYER_CURR_CODE as currencyCode from PAYER_MASTER";

	public final static String sectorActivity = "select sectorname,vessel_optr from safeen_voyage v where voyage_ID=?";

	public final static String companyCode = "select c.location as location from company_master c where company_code='C0032' ";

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
	
	public static final String sGetPHCInvoiceListNew =" with mailsent as (select ms.invoice_no,ms.send_dt from mail_sent_invoice ms where ms.error_log='SENT SUCCESS' and ms.invoice_no like '%SFPHC%') "
			+ "select  string_agg(TO_CHAR(ms.send_dt,'DD-MM-YYYY'),',') as senddate,a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as invoice_dt,  "
			+ "(case when a.invoice_no in (select invoice_no from safeen_phc_invoice_hdr order by created_dt desc limit 1 ) then 'Y' Else 'N' End) as isLast, "
			+ "c.vessel_name,mm.mlo_name as mlo_name ,pm.payer_name as payer,b.voyage,a.phc_company_code,b.bl_no as blNo,b.pol as pol, b.pod as pod "
			+ "from safeen_phc_invoice_bl_dtl b "
			+ "inner join safeen_voyage c on b.vessel = c.vessel_id "
			+ "inner join safeen_phc_invoice_hdr a on a.invoice_no = b.invoice_no "
			+ "inner join mlo_master mm on customer=mm.acct_head_code "
			+ "left outer join payer_master pm on payer=pm.acct_head_code "
			+ "left join mailsent ms on ms.invoice_no = a.invoice_no "
			+ "group by a.invoice_no,b.invoice_dt,c.vessel_name,mm.mlo_name ,pm.payer_name,b.voyage,b.bl_no,b.pol,b.pod order by a.created_dt desc limit 20000 ";

	public static final String savePHCInvoiceData = "Insert into safeen_phc_invoice_hdr " + "(invoice_no, invoice_dt, customer, payer, "
			+ "currency, exchange_rate, total, amttotal, " + "created_by, created_dt, PHC_COMPANY_CODE,quotation_no,mode) values (?, "
			+ "to_date(?,'dd-mm-YYYY'), ?, ?, " + "?, ?,  ?, ?, ?, now(), ?,?,?)";
	
	
	public static final String addphcblInvoice = "insert into safeen_phc_invoice_bl_dtl " + "(invoice_no, invoice_dt,sl_no, bl_no, "
			+ "voyage, vessel,SI_INV_NO,CHK_FLAG,TS_NORMAL,CUST_CODE,PYR_CODE,LEG_FLAG,POL,POD,LOADING_NO) values (?, to_date(?,'dd-mm-YYYY'), "
			+ "1, ?, ?, ?,GET_BL_INVOICE(?),?,?,?,?,?,?,?,?)";

	public static final String sGetLocationWithInvoiceNo = "select COMPANY_CODE,LOCATION from invoices_location where INVOICE_NO=?";

	public static final String savePHCInvoiceDetailData = "insert into safeen_phc_invoice_dtl "
			+ "(invoice_no, invoice_dt, sl_no, particulars, description, " + "amount_usd, amount) values (?, to_date(?,'dd-mm-YYYY'), "
			+ "?, GET_ACCT_CODE(?), ?, ?, ?)";
	

	public static final String savePHCInvoiceDetailData1 = "insert into safeen_phc_invoice_dtl "
			+ "(invoice_no, invoice_dt, sl_no, particulars, description, " + "amount_usd, amount) values (?, to_date(?,'dd-mm-YYYY'), "
			+ "?,?, ?, ?, ?)";
	
	
	public static final String addphcInvoice_fee_dtl = "insert into safeen_phc_invoice_fee_dtl "
			+ "(invoice_no, Fee_type,qty, rate,SUR_ID,USD_AMT,loc_amt) values " + "(?, ?, ?, ?,?,?,?)";

	
	
	public static final String addphcInvoicecontdtl = "insert into safeen_phc_inv_con_dtl "
			+ "(invoice_no, CONTAINER_TYPE,qty, rate,service,sl_no,SUR_ID,usd_amt) values " + "(?, ?, ?, ?,?,?,?,?)";
	
	


	/**
	 * PHC Invoice Header for View and Print
	 */

	public static final String GET_PHC_Invoice_VIEW_DATA = " select phchdr.invoice_No as PHCInvoiceCode,TO_CHAR(phchdr.invoice_Dt,'DD/MM/YYYY') PHCInvoiceDate, mm.mlo_code customerCode, mm.mlo_name customerName, phchdr.payer payerAcctCode,pm.payer_name accountName,COALESCE(pm.payer_address,'') payerAddress,COALESCE(pm.payer_address1,'') payerAddress1, COALESCE(payer_fax_num,'') payerFaxNo, phchdr.CURRENCY currencyCode,COALESCE(phchdr.EXCHANGE_RATE,0) exchangeRate, phcbl.bl_no blNo,phcbl.vessel vessel, v.vessel_name  vesselName, phcbl.voyage, phcbl.si_inv_no  invoiceNo, comp.COMPANY_CODE companyCode,comp.COMPANY_NAME company,comp.CURRENCY as companyCurrency,comp.LOCATION locationName, comp.ADDRESS companyAddress, comp.PH_NO companyPhoneNo, comp.FAX_NO companyFaxNo, comp.EMAIL companyEmail, ls.pol as pol, ls.pod as pod, pmpol.PORT_ISO_CODE as polISOCode,pmpod.PORT_ISO_CODE as podISOCode,ls.MLO as mlo,coalesce(fee_type,'') as feeType, COALESCE(Qty,0) AS noOfBill,COALESCE(RATE,0) AS feeRate, COALESCE(USD_AMT,0) AS totalBCFee,COALESCE(LOC_AMT,0) as totalTCFee, e.emp_name as invCreatedUser,to_char(ls.sailing_dt,'dd/mm/yyyy') as sailingDate,mm.mlo_code supplierCode, (select payer_curr_code   from payer_master where  acct_head_code =phchdr.payer) as payerCurrency, coalesce(( select   round(value::numeric,3) as round from exchange_rate_table e where   e.CURRENCY=(select payer_curr_code   from payer_master where  acct_head_code =phchdr.payer) AND EX_DATE= (select sailing_dt::date from safeen_loading_summary  where loading_id  in(select bl_no from safeen_phc_invoice_bl_dtl  where invoice_No=phchdr.invoice_no )) ),1) as payerExRate, v.sector_id as sectorCode, v.sectorname as sectorName "
			+ " from safeen_phc_invoice_hdr phchdr "
			+ " left join payer_master pm on pm.acct_head_code= phchdr.payer "
			+ " left join mlo_master mm on mm.acct_head_code= phchdr.CUSTOMER "
			+ " inner join safeen_phc_invoice_bl_dtl phcbl on phcbl.invoice_no = phchdr.invoice_no "
			+ " LEFT JOIN safeen_phc_invoice_fee_dtl phcfee on phcfee.invoice_no = phchdr.invoice_no "
			+ " left join company_master comp on comp.company_code = phchdr.PHC_COMPANY_CODE "
			+ " inner join safeen_loading_summary ls on ls.loading_id = phcbl.bl_no "
			+ " left join port_master pmpol on pmpol.port_code = ls.pol "
			+ " left join port_master pmpod on pmpod.port_code = ls.pod "
			+ " left join safeen_voyage v on v.voyage_id= ls.voyage_id "
			+ " inner join employee_master e on e.emp_id = phchdr.created_by "
			+ " where phchdr.invoice_No=?";

	public static final String GET_VOYAGE_POL_POD_PHC_Invoice = "select VOYAGE as voyage,POL as pol,POD as pod,MLO as mlo from bill_of_lading_hdr where BL_NO=?";

	public static final String GET_PHC_INVOICE_QTY_DESC = "  Select subtitle description,substr(sur_desc,4,length(sur_desc)-7)  accountHeadName, LOCAL tcamount, usd  AS bcamount, sur_id surchargeCode, POL as pol, POD as pod, pmpol.PORT_ISO_CODE as polISOCode,pmpod.PORT_ISO_CODE as podISOCode,round(usd*coalesce(nullif((select   round(value::numeric,3) as round from exchange_rate_table e where   e.CURRENCY= ? AND EX_DATE= (select sailing_dt::date from safeen_loading_summary  where loading_id  in(select bl_no from safeen_phc_invoice_bl_dtl  where invoice_No=phcinv.invoice_no )))::numeric,2),1),1) as payerAmount from safeen_PHC_INVOICE_QTY_DESC phcinv left join port_master pmpol on pmpol.port_code = phcinv.pol  left join port_master pmpod on pmpod.port_code = phcinv.pod where invoice_no = ? order by sur_id, description, sur_desc ";
	
	public static final String GET_PHC_INVOICE_DETAIL_VIEW = "select ahm.acct_head_name as crdtlAccountHead, CASE WHEN service='L' THEN 'LOCAL' WHEN service='T' THEN 'TRANSHIPMENT' end as service,  "
			+ "container_type as conType, coalesce(rate,'0') as conRate,qty as noOfCon, amount as tcamount, amount_usd as bcamount from phc_invoice_dtl pdtl "
			+ "LEFT JOIN phc_inv_con_dtl pcon on pcon.invoice_no = pdtl.invoice_no LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code= particulars "
			+ "where pdtl.invoice_no=? and pdtl.particulars not in ('40050004','40050002')";
	
	public static final String GET_PHC_INVOICE_DETAIL_VIEW_NEW = "select  ahm.acct_head_name as crdtlAccountHead, CASE WHEN service='L' THEN 'LOCAL' WHEN service='T' THEN 'TRANSHIPMENT' end as service,  "
			+ "container_type as conType, coalesce(rate,'0') as conRate,coalesce(qty,'0') as noOfCon,coalesce((pcon.QTY * pcon.RATE),'0')  as tcamount, coalesce(pcon.USD_AMT,'0') as bcamount from safeen_phc_invoice_dtl pdtl "
			+ "LEFT JOIN safeen_phc_inv_con_dtl pcon on pcon.invoice_no = pdtl.invoice_no LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code= particulars "
			+ "where pdtl.invoice_no=? and pdtl.particulars not in ('40050004','40050002') order by container_type";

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

	public static String getBLList = "  select b.loading_id as id,b.loading_id as text,'1' as Flag from safeen_loading_summary b, mlo_master mm where mm.mlo_code = b.mlo and b.voyage_id =? and pol =? and b.mlo=? union select l.loading_id as id,l.loading_id as text,'2' as Flag from safeen_loading_summary l, mlo_master mm where mm.mlo_code= l.mlo and l.BOOK_DTL_ID in (select tr.BOOKING_REQ_DTL_ID from safeen_loading_summary l,safeen_booking_request_detail br, safeen_transhipment_request_detail tr where br.BOOK_DTL_ID = l.BOOK_DTL_ID and br.TRANSHIPMENT_DTL_ID = tr.TRANSHIPMENT_DTL_ID and l.VOYAGE_id=? and l.pol =? and l.mlo=? and l.BL_GENERATED = 'C' and (l.pol = 'PSA' or l.pod = 'PSA'))  ";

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

	public static final String GET_PAYER_PAYMENT_CENTER = "select PAYMENT_CENTER_COUNTRY as PAYMENT_COUNTRY from payer_master inner join safeen_phc_invoice_hdr on ACCT_HEAD_CODE=PAYER and invoice_no= ?";

	/**
	 * FOR MAIL ************
	 */
	public static final String GET_PAYER_SHORT_NAME = "select PAYER_SHORT_NAME from payer_master where PAYER_FINANCE_EMAIL is not null and  acct_head_code = ? ";

	public static final String GET_USER_MAILID = "select email_id from employee_master where email_id is not null and emp_id = ? ";

	public static final String GET_PAYER_MAILID = "select PAYER_FINANCE_EMAIL from payer_master where PAYER_FINANCE_EMAIL is not null and  acct_head_code = ?";

	public static final String FILEFORMAT = "select ATTACH_FILE_FORMAT from safeen_phc_invoice_hdr, payer_master where payer=acct_head_code and invoice_no=?";
	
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
	public static final String deleteInvoice_BL = "delete from safeen_phc_invoice_bl_dtl where invoice_no = ?";
	public static final String deleteInvoice_cont = "delete from safeen_phc_inv_con_dtl  where invoice_no = ?";
	public static final String deleteInvoice_dtl = "delete from safeen_PHC_INVOICE_dtl  where invoice_no = ?";
	public static final String deleteInvoice_dor_open = "delete from safeen_phc_inv_door_open_fee  where invoice_no =?";
	public static final String deleteInvoice_hdr = "delete from safeen_phc_invoice_hdr  where invoice_no = ?";
	public static final String deleteInvoiceFee = "delete from safeen_phc_invoice_fee_dtl  where invoice_no = ?";
	public static final String deleteGLEntry = "delete from general_ledger where particulars = ?";
	
	public final static String getSlotStatus = "select get_slot_flag_phc(?) as FLAG";
	
	public static final String get2ndLegLoadingIdForBl = " select LOADING_ID from safeen_loading_summary where BOOK_DTL_ID in("
		       +" select BOOK_DTL_ID from safeen_booking_request_detail where TRANSHIPMENT_DTL_ID in( "
		       +" select TRANSHIPMENT_DTL_ID from safeen_transhipment_request_detail where BOOKING_REQ_DTL_ID in( "       
		       +" select BOOK_DTL_ID from safeen_loading_summary l where flag='1' and loading_id=?))) and flag='2' ";
			
	public static final String get3rdLegLoadingIdForBl = " select LOADING_ID from safeen_loading_summary where BOOK_DTL_ID in("
		       +" select BOOK_DTL_ID from safeen_booking_request_detail where TRANSHIPMENT_DTL_ID in( "
		       +" select TRANSHIPMENT_DTL_ID from safeen_transhipment_request_detail where BOOKING_REQ_DTL_ID in( "       
		       +" select BOOK_DTL_ID from safeen_loading_summary l where flag='1' and loading_id=?))) and flag='3'";

	public static final String GENERATE_PHC_INVOICE_NO = "select CASE WHEN MAX( substring(invoice_no, 8)::int) is null then ? else ? || lpad( (max( substring(invoice_no, 8)::int)+1)::text,5,'0') end  invoice_no from safeen_phc_invoice_hdr where invoice_no like ?";
	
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

	public static final String GET_LEG_FOR_INVOICE = "select leg_Flag from safeen_phc_invoice_bl_dtl where invoice_no=?";

	public static final String GET_2ND_LEG_VOYAGE_DTLS_WITH_BL_NO = "select ls.voyage_id voyage, ls.pol,ls.pod,ls.fpod as pod,ls.mlo from safeen_loading_summary ls where loading_id=? ";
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
	
	public static String getCustomerListByVoyage = " select distinct l.mlo as id,mm.mlo_short_name || '-' || mm.mlo_name as text from safeen_loading_summary l, mlo_master mm where mm.mlo_code=l.mlo and l.VOYAGE_id=? order by text ";
	

	public final static String SELECT_PENDING_PHC_INVOICE(SafeenPHCFilterBean bean,String mode){
		String 	sql="";
		sql="  select bookdtlid,loadingNo, loadingNo as blNo, loadingNo as originalbl, vesselName,voyageId,sectorName,pol,port_Sequence::int as polSeq,pod,"
				+ " pod_seq::int as podSeq,fpod,pot,customer,mloCode,sailingDate,leg,flag,shipment, loadbillterms as billingTerms "
				+ " from view_safeen_phc_pending_list_test where 1=1 and loadingno not in (select bl_no from safeen_phc_invoice_bl_dtl) ";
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
					if(!CommonUtil.returnEmptyForNull(mode).isEmpty() && (!mode.equalsIgnoreCase("M") && !mode.equalsIgnoreCase("A"))){
						sql+=" and loadingNo='"+mode+"'";
					}
					/*
					 * if(mode.equalsIgnoreCase("A")){ sql+
					 * =" and to_date(sailingdate,'dd/mm/yyyy')>=to_date('01/02/2019','dd/mm/yyyy')"
					 * ; }
					 */
			return sql;
	}

	public final static String SELECT_PENDING_PHC_INVOICE_NEW(SafeenPHCFilterBean bean,String loadingID){
		String 	sql="";
		sql="  select bookdtlid,loadingNo,vesselName,voyageId,sectorName,pol,port_Sequence::int as polSeq,pod,"
				+ " pod_seq::int as podSeq,fpod,pot,customer,mloCode,sailingDate,leg,flag,shipment, loadbillterms as billingTerms "
				+ " from view_safeen_phc_pending_list_test where 1=1 ";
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
					if(!CommonUtil.returnEmptyForNull(loadingID).isEmpty()){
						sql+=" and loadingNo='"+loadingID+"'";
					}
			return sql;
	}
	
	public final static String GET_CONTAINER_RATE_DETAILS="select PORT_CODE as portCode,RATE as conRate,SERVICE as service,CONTAINER_TYPE as conType from PHC_RATES_CONTAINER  WHERE port_code='PSA' ORDER BY CONTAINER_TYPE,PORT_CODE desc ";
	
	public static final String sGetVesselId = "select sv.vessel_id from safeen_voyage sv where sv.voyage_id=? ";
	
	public static final String voyage_company = "select company_wise from voyage where voyage_id = ? ";

	
	public static final String sGetSectorId = "select sv.sector_id  from safeen_voyage sv where sv.voyage_id= ? ";
	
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

	public final static String sGet_payer_list_outbound_tbl =" select distinct spm.payer_code as id, spm.payer_name as text,concat(spm.payer_Address ||','||spm.payer_Address1) as payerAddrs,cm.country_name as payerCountry from payer_master spm join safeen_outbound_tans_local_dtl sotld on sotld.payer_name=spm.payer_code join country_master cm on cm.country_id=spm.payer_country_id where sotld.voyage_no=? and sotld.ft_mlo=? and sotld.pol_code=? and (sotld.pol_code='PSA') ";
	
	public final static String sGet_payer_list_inbound_tbl =" select distinct spm.payer_code as id, spm.payer_name as text,concat(spm.payer_Address ||','||spm.payer_Address1) as payerAddrs,cm.country_name as payerCountry from payer_master spm join safeen_inbound_tans_local_dtl sotld on sotld.ft_mlo=spm.payer_code join country_master cm on cm.country_id=spm.payer_country_id where sotld.voyage_no=? and sotld.ft_mlo_code=? and sotld.pod_code=? and (sotld.pod_code='PSA') ";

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
	
	public final static String S_GET_OUT_BOUND_PHC_DTLS=" select VESSEL_NAME as vessel,voyage_no as voyage,mm.mlo_name as customerName, otdb.FT_MLO as mlo,pol_CODE as pol,POD_CODE as pod,FPOD_cODE as fpod, "
														+" case when pot_code is null or pot_code ='' then '-' else pot_code end as pot,do20,do40,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40,dh40,rh40,di20,di40, "
														+" local_ts_ind as service ,shipment,CASE WHEN do_fee~E'^\\\\\\\\d+$' THEN do_fee::integer ELSE 0 END as doFee,bl as blCount,id as slNo,to_char(otdb.created_date,'dd/mm/yyyy') createdDate from safeen_outbound_tans_local_dtl otdb inner join safeen_voyage v on otdb.voyage_no=v.voyage_id  "
														+" inner join mlo_master mm on mm.mlo_code=otdb.FT_MLO  "
														+" where voyage_no = ? and pol_CODE=? AND POL_SEQ= ? AND POD_CODE= ? AND pod_Sequence= ? AND FPOD_cODE=? AND FT_MLO= ? and invoiced=0";
	
	public final static String S_GET_IN_BOUND_PHC_DTLS=" select FT_MLO as payer, vESSEL_NAME as vessel,voyage_no as voyage, pol_CODE as pol,POD_CODE as pod,FPOD_cODE as fpod, " 
			 +" case when pot_code is null or pot_code ='' then '-' else pot_code end as pot,m20,m40,m45,d20,d40,do20,do40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40,dh40,rh40,di20,di40,(M20 + D20 + R20+ OOG20 + RI20) as total20 ,(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40)  AS total40, " 
			 +" local_ts_ind as service,shipment,CASE WHEN do_fee~E'^\\\\d+$' THEN do_fee::integer ELSE 0 END as doFee,bl as blCount,id as slNo,to_char(itdb.created_date,'dd/mm/yyyy') createdDate from safeen_inbound_tans_local_dtl itdb "
			 +" inner join safeen_voyage v on itdb.voyage_no=v.voyage_id	" 
			 +" where voyage_no = ? and pol_CODE=? AND POL_SEQ= ? and POD_CODE= ? AND pod_Seq= ? AND FPOD_cODE=? AND FT_MLO_code =? and  invoiced=0";
	
	/*public final static String S_GET_in_BOUND_PHC_DTLS="select  distinct itdb.FT_MLO as payer,VESSEL_NAME as vessel,voyage_no as voyage, pol_CODE as pol,POD_CODE as pod,FPOD_cODE as fpod, " 
	 										+ " case when pot_code is null or pot_code ='' then '-' else pot_code end as pot,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40,dh40,rh40,di20,di40, " 
	 										+" local_ts_ind,shipment from inbound_tans_local_dtl itdb inner join mlo_master_dtl pm on pm.payer_id=itdb.FT_MLO inner join mlo_master mlo on mlo.mlo_code=pm.mlo_code " 
	 										+" inner join voyage v on itdb.voyage_no=v.voyage_id	inner join vessel_master vm on itdb.vessel_id =vessel_code "
	 										+"	where voyage_no = ? and POD_CODE= ? AND pod_Seq= ? AND FPOD_cODE=? AND FT_MLO =?";*/
	
	public final static String S_GET_in_BOUND_PHC_DTLS="select  vESSEL_NAME as vessel,voyage_no as voyage, pol_CODE as pol,POD_CODE as pod,FPOD_cODE as fpod, " 
 +" case when pot_code is null or pot_code ='' then '-' else pot_code end as pot,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40,dh40,rh40,di20,di40,(M20 + D20 + R20+ OOG20 + RI20) as total20 ,(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40)  AS total40, " 
 +" local_ts_ind as service,shipment,CASE WHEN do_fee~E'^\\\\d+$' THEN do_fee::integer ELSE 0 END as doFee,bl as blCount,id as slNo from inbound_tans_local_dtl itdb "
 +" inner join voyage v on itdb.voyage_no=v.voyage_id	inner join vessel_master vm on itdb.vessel_id =vessel_code " 
 +" where voyage_no = ? and pol_CODE=? AND POL_SEQ= ? and POD_CODE= ? AND pod_Seq= ? AND FPOD_cODE=? AND FT_MLO =? and  invoiced=0";
	
	public static final String sGetPHCInvoiceList_temp = "select * from(select a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as invoice_dt, "
			+ " c.vessel_name,m.mlo_name as mlo_name ,p.payer_name as payer,b.voyage,a.phc_company_code,b.bl_no as blNo from  "
			+ " temp_phc_invoice_bl_dtl b, vessel_master c ,mlo_master m, temp_phc_invoice_hdr a left outer join payer_master p on payer=p.acct_head_code where b.vessel = c.vessel_code and "
			+ " a.invoice_no = b.invoice_no and customer=m.acct_head_code order by a.created_dt desc) temp limit 10000 ";
	
	
	public final static String sGetPHCInvoiceFilterList(SafeenPHCFilterBean bean){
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
		

		String query="select distinct a.created_dt,a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as invoice_dt, c.vessel_name,mm.mlo_name as mlo_name ,pm.payer_name as payer,b.voyage,a.phc_company_code,b.bl_no as blNo from safeen_phc_invoice_bl_dtl b, safeen_voyage c ,mlo_master mm , safeen_phc_invoice_hdr a left outer join payer_master pm on payer=pm.acct_head_code where b.vessel = c.vessel_id and "
			+ " a.invoice_no = b.invoice_no and customer=mm.acct_head_code and "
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
						+" mm.mlo_name as customerName, l.mlo as mlo,m20,m40,m45,d20,d40,d45,r20,r40,OOG20 as oog20,OOG40 as oog40, "
						+" ri20,ri40, M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20 as total20 ,M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40  AS TOTAL40,ri20,ri40, (M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20+M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40 ) as  totContainers, "
						+" NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, FLEXI_20 as flexi20,FLEXI_40 as flexi40,IMCO_20 as im20,IMCO_40 as im40,OOG_SLOT_LOSS oogSlotLoss,case when (l.SHIPMENT IS NULL OR SHIPMENT ='' or  l.SHIPMENT ='null') then '-' else l.SHIPMENT end as shipment, "  
						+" l.flag as flag,COALESCE(REMARKS,'-') remarks  "
						+" FROM safeen_LOADING_SUMMARY l inner join safeen_voyage v on l.voyage_id=v.voyage_id "   
						+" inner join mlo_master mm on mm.mlo_code=l.mlo "
						+" WHERE book_dtl_id = '"+bookdtlid+"')  as t1 ";
	}
	
	public static String getPayerListWTHDTLS = " select payer_id as id, payer as text,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry from VW_MLO_PAYER vmp INNER JOIN payer_master PM ON payer_code=payer_id  INNER JOIN country_master cm on pm.payer_country_id=cm.country_id where mlo_code= ?";
	
	public final  static String getLoadingIdStack=" select loading_id,stack_type from safeen_loading_summary where loading_id in (?)";
	
	public final static String GET_FULL_PAYER = "select payer_code as id, payer_code ||'-'|| payer_name as text from payer_master where payer_active ='Y' order by payer_name ";
	
	
	
	public final static String sGet_payer_list_inbound_frtInvoice="select payer_code as payerId,payer_name as payerName  from singleinvoice_hdr sh INNER JOIN singleinvoice_bl_dtl " 
										+" sbl on sh.invoice_no =sbl.invoice_no INNER JOIN payer_master pm on pm.acct_head_code=agent "
										+" where bl_no= ? "; 

	public final static String sGet_payer_list_inbound_quot1="select distinct pm.payer_code as payerId, payer_name as payerName "
			+" from quotation,quotation_port_pair,payer_master pm,country_master cm where quotation.quotation_no=quotation_port_pair.quotation_no " 
			+" and quotation.active='Y' and quotation_port_pair.shipper_id=pm.payer_code and pm.payer_country_id=cm.country_id  and "
			+" now()::date between valid_from::date and valid_till::date  and (quotation_port_pair.pod='PSA')  and quotation.mlo_id= ?"; 

	
	public final static String getVoyageListNew = " select voyage_id from ( "
			+ "select distinct VOYAGE.voyage_id from safeen_voyage VOYAGE INNER JOIN safeen_voyage_port VOYAGE_PORT ON VOYAGE_PORT.VOYAGE_ID = VOYAGE.VOYAGE_ID INNER JOIN safeen_inbound_tans_local_dtl itlb ON VOYAGE_PORT.VOYAGE_ID = itlb.VOYAGE_no where  VOYAGE.vessel_id=? and VOYAGE_PORT.FROM_PORT_ID = 'PSA' "
			+ "union "
			+ "select distinct VOYAGE.voyage_id from safeen_voyage VOYAGE INNER JOIN safeen_voyage_port VOYAGE_PORT ON VOYAGE_PORT.VOYAGE_ID = VOYAGE.VOYAGE_ID INNER JOIN safeen_outbound_tans_local_dtl otlb ON VOYAGE_PORT.VOYAGE_ID = otlb.VOYAGE_no where  VOYAGE.vessel_id=? and  VOYAGE_PORT.FROM_PORT_ID = 'PSA'  ) temp order by temp.voyage_id ";

	
	public final static String Update_Out_in_Invoice(String tableName){
		
		return "UPDATE "+tableName+" SET Invoiced=1,phc_invoice_no=? where id = ?";
	}
	
	public final static String sGet_payer="select payer_code as payerId,payer_name as payerName  from  payer_master where payer_code= ? ";
	
	/*public final static String updateGeneralLedgerWithVoyage="update general_ledger set VOYAGE_cODE= ?, VESSEL_CODE= ? where PARTICULARS = ? ";*/
	
															//update general_ledger set voyage_code = ?, vessel_code = ?, port_code = ?, pod = ?, sector_code = ? where particulars = ?
	public final static String updateGeneralLedgerWithVoyage="update general_ledger set VOYAGE_CODE= ?, VESSEL_CODE= ?, PORT_CODE = ?, POD = ?, SECTOR_CODE = ? where PARTICULARS = ? ";
	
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
	
	public final static String GET_PHC_PAYER_FOR_OUTBOUND(String index){
		return " select distinct  payer_code as id,pm.payer_name as text ,concat(payer_Address ||','||payer_Address1) as payerAddrs,country_name as payerCountry "
				+"	from outbound_tans_local_dtl otld INNER JOIN payer_master pm  "
				+"	on otld.payer_name =pm.payer_code  "
				+"	INNER JOIN country_master cm  on pm.payer_country_id=cm.country_id " 
				+"	where id in ("+index+") ";
	}
	
	public final static String GET_IN_OUT_BOUND_CONTAINER_DETAILS(String pol,String phcInvoiceNo){
		String query="";
		if(pol.equalsIgnoreCase("PSA")){
			query ="WITH tempOutBound "
					+ "AS ( "
					+ "	SELECT voyage_no AS voyage,ft_mlo AS mlo,local_ts_ind AS service,pol_Seq AS polSeq "
					+ "	      ,pol_Code AS pol,pod_sequence AS podseq,pod_Code AS pod,fpod_code AS fpod FROM safeen_phc_invoice_hdr pid "
					+ "	INNER JOIN safeen_phc_inv_con_dtl pcd ON pid.invoice_no = pcd.invoice_no "
					+ "	INNER JOIN safeen_outbound_tans_local_dtl otd ON otd.phc_invoice_no = pcd.invoice_no "
					+ "	WHERE pid.invoice_no = '"+phcInvoiceNo+"' "
					+ "	) "
					+ " SELECT vessel_id as vesselName,VOYAGE_id as voyageCode,ft_mlo as mloName,pol_code as pol,fpod_Code AS pod "
					+ "	,CONTAINER_NO AS containerNumber,ctr_size as slotSize,WEIGHT,capacity_type AS containerType "
					+ "	,class AS imcoCode,remarks_slot AS remarks,pmpol.port_iso_code AS polISOCode,pmpod.port_iso_code AS podISOCode "
					+ " FROM safeen_ctr_dtl ctid LEFT JOIN port_master pmpol ON pmpol.port_code = pol_code "
					+ " LEFT JOIN port_master pmpod ON pmpod.port_code = fpod_Code "
					+ " WHERE (voyage_id,pol_code,pod_code,fpod_Code,ft_mlo,local_ts_ind) IN ( "
					+ " SELECT voyage,pol,pod,fpod,get_company(mlo),service FROM tempOutBound ) ";
		}else{
			query= " WITH tempInbound "
							+ "AS ( "
							+ "	SELECT voyage_no AS voyage,ft_mlo_code AS mlo,ft_mlo AS payer,local_ts_ind AS service,pol_Seq AS polSeq "
							+ "	      ,pol_Code AS pol,pod_Seq AS podseq,pod_Code AS pod,fpod_code AS fpod FROM safeen_phc_invoice_hdr pid "
							+ "	INNER JOIN safeen_phc_inv_con_dtl pcd ON pid.invoice_no = pcd.invoice_no "
							+ "	INNER JOIN safeen_inbound_tans_local_dtl itd ON itd.phc_invoice_no = pcd.invoice_no "
							+ "	WHERE pid.invoice_no = '"+phcInvoiceNo+"' "
							+ "	) "
							+ "SELECT vessel_id as vesselName,VOYAGE_id as voyageCode,ft_mlo_code as mloName,pol_code as pol,fpod_Code AS pod "
							+ "	,CONTAINER_NO AS containerNumber,ctr_size as slotSize,WEIGHT,capacity_type AS containerType "
							+ "	,class AS imcoCode,remarks_slot AS remarks,pmpol.port_iso_code AS polISOCode,pmpod.port_iso_code AS podISOCode "
							+ "FROM safeen_ctr_dtl_inbound_psa ctid LEFT JOIN port_master pmpol ON pmpol.port_code = pol_code "
							+ "LEFT JOIN port_master pmpod ON pmpod.port_code = fpod_Code "
							+ "WHERE (voyage_id,pol_code,pod_code,fpod_Code,ft_mlo_code,ft_mlo,local_ts_ind) IN ( "
							+ "SELECT voyage,pol,pod,fpod,get_company(mlo),payer,service FROM tempInbound )";
			
		}
		return query;
	}
	

	public static final String SELECT_REMARKS_LOADING = "select remarks from safeen_loading_summary where loading_id=?";
	
	public final static String GET_INDV_CONTAINER_RATE_DETAILS="select RATE as conRate from PHC_RATES_CONTAINER  WHERE port_code=? and service=? and CONTAINER_TYPE=?";

	public final static String addphcInvoiceDOFeeDtl = "insert into safeen_phc_inv_door_open_fee "
			+ "(invoice_no, CONTAINER_TYPE,qty, rate,service,sl_no,SUR_ID,usd_amt) values " + "(?, ?, ?, ?,?,?,?,?)";
	
	public final static String GET_PHC_INVOICE_OD_DETAIL_VIEW_NEW = "select distinct ahm.acct_head_name as crdtlAccountHead, CASE WHEN service='L' THEN 'LOCAL' WHEN service='T' THEN 'TRANSHIPMENT' end as service,  "
			+ "container_type as conType, coalesce(rate,'0') as conRate,coalesce(qty,'0') as noOfCon,coalesce((pcon.QTY * pcon.RATE),'0')  as tcamount, coalesce(pcon.USD_AMT,'0') as bcamount from safeen_phc_invoice_dtl pdtl "
			+ "LEFT JOIN safeen_phc_inv_door_open_fee pcon on pcon.invoice_no = pdtl.invoice_no LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code= particulars "
			+ "where pdtl.invoice_no=? and pdtl.particulars not in ('40050004','40050002') order by container_type";

	public final static String GET_INBOUND_DETAILS = "select * from safeen_inbound_tans_local_dtl where id=?";
	
	public final static String GET_OUTBOUND_DETAILS = "select * from safeen_outbound_tans_local_dtl where id=?";
	
	public final static String EXCLUSION_BL_LIST = "with t as (SELECT  to_char(l.sailing_dt,'DD/MM/YYYY') as sailingdt,l.loading_id blNo,VESSEL_NAME vessel, l.voyage_id voyage,l.pol,l.pod,l.fpod, coalesce(l.POT,'-') pot,trim(l.port_sequence) as polSeq,trim(l.pod_seq) as podSeq, mm.mlo_name as customerName, l.mlo as mlo,m20,m40,m45,d20,d40,d45,r20,r40,OOG20 as oog20,OOG40 as oog40, ri20,ri40, M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20 as total20 ,M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40  AS TOTAL40, (M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20+M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40 ) as  totContainers, NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, FLEXI_20 as flexi20,FLEXI_40 as flexi40,IMCO_20 as im20,IMCO_40 as im40, OOG_SLOT_LOSS oogSlotLoss,case when (l.SHIPMENT IS NULL OR SHIPMENT ='' or  l.SHIPMENT ='null') then '-' else l.SHIPMENT end as shipment, l.flag as flag,COALESCE(REMARKS,'-') remarks ,sector_id as  sectorId "
			+ " FROM safeen_LOADING_SUMMARY l "
			+ " inner join safeen_voyage v on l.voyage_id=v.voyage_id "
			+ " inner join mlo_master mm on mm.mlo_code=l.mlo ) "
			+ " select t1.blNo from t inner join t t1 on t1.mlo=t.mlo and t1.voyage=t.voyage and t.pol=t1.pol and  t.pod=t1.pod and t.fpod= t1.fpod and t.polSeq=t1.polSeq and t.podSeq=t1.podSeq where t.blNo=? and t1.blNo not in((select bl_no from safeen_exclusion_bl) union (select ?::character varying))";
	
	public final static String INSERT_EXCLUSION_BL = "insert into safeen_exclusion_bl(bl_no,remarks) values(?,?)";

	public final static String CHECK_PAYMENT = "with t as (select distinct case when payment='N' then false else true end payment from safeen_inbound_tans_local_dtl where phc_invoice_no = ? union select distinct case when payment='N' then false else true end payment from safeen_outbound_tans_local_dtl where phc_invoice_no = ? ), tcount as (select count(*) from t) select distinct (case when tcount.count > 1 then false else payment end )from t, tcount";
	
	public final static String GET_DF_OUTBOUND_PAYER_LIST = "select payer_code as id,payer_name as text,'FIFO' as shipment,'Defined' as quotationNo from df_payer_outbound where mlo_code=? ";
	
	public final static String INV_VOYAGE_TO_BE_INVOICED = "select distinct voyage_id voyageId from loading_summary  where approved_dt  is not null and approved_by is not null  and billing_terms !='Not to be Invoiced' and billing_terms !='SWAP' and (pol ='PSA' or pod='PSA') and slot_code::text = 'BA1000' and voyage_id in(select distinct voyage_no from inbound_tans_local_dtl where invoiced=0  and voyage_no is not null and voyage_no !='' and voyage_no not in ('TESTING-0004')   union all   select distinct voyage_no from outbound_tans_local_dtl  where invoiced=0 and voyage_no is not null and voyage_no !='' and voyage_no not in ('TESTING-0004') ) order by voyage_id";

//	public final static String INV_VOYAGE_TO_BE_INVOICED = "select distinct voyage_id voyageId from loading_summary  where approved_dt  is not null and approved_by is not null  and billing_terms !='Not to be Invoiced' and billing_terms !='SWAP' and (pol ='PSA' or pod='PSA') and voyage_id in('HLOY-0070','WH513-0053E-D-1')  order by voyage_id";

	public final static String GET_TODAY_INV_LIST = "select invoice_no invoiceNo from phc_invoice_hdr where invoice_dt  ::date=now()::date and mode='A' and invoice_no  not in(select unnest(string_to_array(string_agg(generated_invoices,','), ',')) from phc_invoice_automation_session_list where mail_timing::date=now()::date)  order by invoice_no ";

	public final static String GET_AUTOMATED_INVOICE_LIST = "select a.invoice_no invoiceNo, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as invoiceDate,   c.vessel_name vesselName,m.mlo_name as mloName ,p.payer_name as payerPHC,b.voyage,a.phc_company_code,b.bl_no as blNo,amttotal as totalTCAmount from  phc_invoice_bl_dtl b, vessel_master c ,mlo_master m, phc_invoice_hdr a left outer join payer_master p on payer=p.acct_head_code where b.vessel = c.vessel_code and  a.invoice_no = b.invoice_no and customer=m.acct_head_code and   a.invoice_dt::date=now()::date and mode='A'  and a.invoice_no not in(select unnest(string_to_array(string_agg(generated_invoices,','), ',')) from phc_invoice_automation_session_list where mail_timing::date=now()::date) order by a.invoice_no asc";
	
	public final static String INSERT_INV_AUTOMATION_MAIL = "insert into phc_invoice_automation_session_list(generated_invoices,mail_timing) values(?,now())";
	
	public final static String getVoyageListR = " select distinct VOYAGE.voyage_id from voyage   INNER JOIN VOYAGE_PORT ON VOYAGE_PORT.VOYAGE_ID = VOYAGE.VOYAGE_ID where vessel_id= ? and VOYAGE_PORT.FROM_PORT_ID = 'PSA' and (modified_by != ? or null_or_empty(modified_by)) order by VOYAGE.voyage_id ";

	
	public static final String SEARCHLIST = "with mailsent as ("
			+ "select ms.invoice_no,ms.send_dt from mail_sent_invoice ms where ms.error_log='SENT SUCCESS' and ms.invoice_no like '%SFPHC%' "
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
			+ "select * from  temp1 where 1=1";

	public static final String update_outbound = "update safeen_outbound_tans_local_dtl set invoiced =0,phc_invoice_no='' where phc_invoice_no =? ";

	public static final String update_inbound = "update safeen_inbound_tans_local_dtl set invoiced =0,phc_invoice_no='' where phc_invoice_no =? ";
	
		
	public final static String GET_PENDING_PHC_INVOICE(SafeenPHCFilterBean bean,String blNo){
		String 	sql="";
		sql="  select bookdtlid,loadingNo,vesselName,voyageId,sectorName,pol,port_Sequence::int as polSeq,pod,"
				+ " pod_seq::int as podSeq,fpod,pot,customer,mloCode,sailingDate,leg,flag,shipment  "
				+ " from view_safeen_phc_pending_list_test where  1=1 and loadingno not in (select bl_no from safeen_phc_invoice_bl_dtl) ";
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
					if(!CommonUtil.returnEmptyForNull(blNo).isEmpty()){
						sql+=" and loadingNo not in ("+blNo+")"; 
					}
					 
					sql+= "order by loadingNo";
			return sql;
	}
	
	public final static String GET_OUT_BOUND_DETAILS(SafeenPHCFilterBean bean){
		String sql="";
			sql="select voyage_no as voyageId,ft_mlo as mloCode,pol_seq as polSeq,pol_code as pol,"
					+ " pod_Sequence as podSeq,pod_code as pod,fpod_code as fpod,local_ts_ind as service,id as slNo,COALESCE(bl,0) as docBl,(m20+m40+m45) as totEmpty ,(d20+d40+d45+r20+r40+oog20+oog40+ri20+ri40+di20+di40+mi20+mi40+imco_20+imco_40) as totCount,(di20+di40+mi20+mi40+imco_20+imco_40) as totDg,payment as payment,payer_name as payer " 
					+ " from safeen_outbound_tans_local_dtl where invoiced=0  ";
				
			if(!CommonUtil.returnEmptyForNull(bean.getVoyage()).isEmpty()){
					sql+=" and voyage_no='"+bean.getVoyage()+"'";
				}
				if(!CommonUtil.returnEmptyForNull(bean.getPol()).isEmpty()){
					sql+=" and pol_code='"+bean.getPol()+"'";
				}
				if(!CommonUtil.returnEmptyForNull(bean.getPod()).isEmpty()){
					sql+=" and pod_code='"+bean.getPod()+"'";
				}
				if(!CommonUtil.returnEmptyForNull(bean.getCustomerCode()).isEmpty()){
					sql+=" and ft_mlo='"+bean.getCustomerCode()+"'";
				}
		
				sql +=" order by pol_seq,pod_Sequence";
		return sql;
	}
	
	public final static String GET_IN_BOUND_DETAILS(SafeenPHCFilterBean bean){
		String sql="";
		sql="select voyage_no as voyageId,ft_mlo_code as mloCode,pol_seq as polSeq,pol_code as pol,"
				+ " pod_Seq as podSeq,pod_code as pod,fpod_code as fpod,local_ts_ind as service,id as slNo,ft_mlo as payer,COALESCE(bl,0) as docBl,(m20+m40+m45) as totEmpty ,(d20+d40+d45+r20+r40+oog20+oog40+ri20+ri40+di20+di40+mi20+mi40+imco_20+imco_40) as totCount ,(di20+di40+mi20+mi40+imco_20+imco_40) as totDg,payment as payment  " 
				+ " from safeen_inbound_tans_local_dtl where invoiced=0 and ft_mlo_code is not null ";
			
		if(!CommonUtil.returnEmptyForNull(bean.getVoyage()).isEmpty()){
				sql+=" and voyage_no='"+bean.getVoyage()+"'";
			}
			if(!CommonUtil.returnEmptyForNull(bean.getPol()).isEmpty()){
				sql+=" and pol_code='"+bean.getPol()+"'";
			}
			if(!CommonUtil.returnEmptyForNull(bean.getPod()).isEmpty()){
				sql+=" and pod_code='"+bean.getPod()+"'";
			}
			if(!CommonUtil.returnEmptyForNull(bean.getCustomerCode()).isEmpty()){
				sql+=" and ft_mlo_code='"+bean.getCustomerCode()+"'";
			}
	
			sql +=" order by pol_seq,pod_seq";
	return sql;
	}
	
	public final static String CHECK_EXIST_PAYER="select count(*) from safeen_phc_invoice_bl_dtl where bl_no = ? and pyr_Code = ?";
	
	
	public final static String SELECT_PENDING_PHC_INVOICE(String bl){
		String 	sql="";
			sql=" select * from (SELECT  to_char(l.sailing_dt,'DD/MM/YYYY') as sailingdt,l.loading_id blNo,VESSEL_NAME vessel, l.voyage_id voyage,l.pol,l.pod,l.fpod,coalesce(l.POT,'-') pot,trim(l.port_sequence) as polSeq,trim(l.pod_seq) as podSeq, " 
				+"  mm.mlo_name as customerName, l.mlo as mlo,m20,m40,m45,d20,d40,d45,r20,r40,OOG20 as oog20,OOG40 as oog40, "
				+"  ri20,ri40, M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20 as total20 ,M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40  AS TOTAL40,(M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20+M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40 ) as  totContainers, " 
				+"  NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, FLEXI_20 as flexi20,FLEXI_40 as flexi40,IMCO_20 as im20,IMCO_40 as im40,OOG_SLOT_LOSS oogSlotLoss,case when (l.SHIPMENT IS NULL OR SHIPMENT ='' or  l.SHIPMENT ='null') then '-' else l.SHIPMENT end as shipment,  "
				+"  l.flag as flag,COALESCE(REMARKS,'-') remarks ,sector_id as  sectorId ,'C0001' as companyCode  "
				+"	FROM safeen_LOADING_SUMMARY l inner join safeen_voyage v on l.voyage_id=v.voyage_id "  
				+"	inner join mlo_master mm on mm.mlo_code=l.mlo "
				+"	WHERE l.loading_id='"+bl+"')  as t1  "; 
			return sql;
	}
	
	public final static String GET_SHIPMENT_TERMS="select l.shipment from safeen_loading_summary l where l.loading_id = ?";

	public final static String CHECK_EXIST_PAYER_TS = "select count(*) from safeen_phc_invoice_bl_dtl where bl_no = ? and pyr_Code = ? and voyage = ?";
	
	public final static String GET_LOADING_DET_BY_BL ="select book_dtl_id bookdtlid,loading_id loadingNo,loading_id blNo,voyage_Id voyageId,l.pol,port_Sequence::int as polSeq,l.pod,  pod_seq::int as podSeq,l.fpod,l.pot,l.mlo mloCode,sailing_Dt sailingDate,flag,shipment  from safeen_loading_summary l where l.loading_id  =? ";
	
	public final static String DELETE_PENDING_LIST = "delete from pending_phc_daily where bl=? ";
	
	public static final String Temp_PHC_Pending_List = "select sector sectorName,vessel vesselName,voyage voyageId,pol,pod,fpod,customer,sailing_date ,leg ,booking_id,loading_id loadingNo,bl blNo,shipment,status,reason_for_pending,bill_type payment,available,pod_eta as podEta From pending_phc_daily ";
	
	public final static String CHECK_INVOICED_BL_COUNT ="";
	
	public final static String GET_PayerName_BY_Payer_ID = "select payer_name from payer_master where payer_code=? ";

	public final static String updateGeneralLedger_NARRATION = " update general_ledger set narration = subquery.narration from ( "
			+ " with inv_qt as ( "
			+ " select string_agg(distinct subtitle,',') subtitle,invoice_no ,sur_no ,usd from safeen_phc_invoice_qty_desc where (invoice_no like'%SFPHC%' ) and invoice_no =? "
			+ " group by invoice_no ,sur_no , usd "
			+ " ),gldtls as ( "
			+ " select ledger_no,particulars,account_head,credit,sl_no,voyage_code,customer_code,port_code from general_ledger gl where particulars=? and ledger_dt ::date>=to_date('01/01/2024','dd/mm/yyyy') and (particulars like 'SFPHC%'))"
			+ " ,fin as ( "
			+ " select gd.account_head,case when gd.account_head not like '4%' and sl_no=0 then gd.voyage_code||'-'||simcompanyname(gd.customer_code)||'-'||port_code "
			+ " when gd.account_head not like '4%' and sl_no!=0 then "
			+ " get_acct_name(gd.account_head) "
			+ " else iq.subtitle end as narration ,gd.ledger_no from gldtls gd left join inv_qt iq on gd.particulars=iq.invoice_no and gd.account_head=iq.sur_no and gd.credit=iq.usd::numeric ) "
			+ " ,ss1 as ( "
			+ " select null_or_empty(narration,get_acct_name(account_head)) narration , ledger_no from fin "
			+ " )select  * from ss1 "
			+ " ) as subquery where general_ledger.ledger_no=subquery.ledger_no ";

	
	public static final String SEARCHLISTNEW = " select spih.invoice_no phcinvoiceCode,TO_CHAR(spih.invoice_dt,'DD-MM-YYYY') as phcinvoiceDate,sv.vessel_name,"
			                                  + " spibd.voyage,mm.mlo_name as mlo_name ,pm.payer_name as accountName,spih.total totalBCAmount,spih.amttotal totalTCAmount "
			                                  + " from   safeen_phc_invoice_hdr spih "
			                                  + " left join safeen_phc_invoice_bl_dtl spibd on spibd.invoice_no=spih.invoice_no "
			                                  + " left join safeen_voyage sv on sv.voyage_id=spibd.voyage "
			                                  + " left join mlo_master mm on mm.acct_head_code=spih.customer"
			                                  + " left join payer_master pm on pm.acct_head_code =spih.payer where 1=1 ";


}
