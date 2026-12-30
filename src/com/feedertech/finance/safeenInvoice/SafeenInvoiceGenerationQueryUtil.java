package com.feedertech.finance.safeenInvoice;

public class SafeenInvoiceGenerationQueryUtil {

	public static final String SAVE_SAFEEN_INVOICE_HDR_temp = "insert into safeen_invoice_hdr_temp(safeen_invoice,invoice_dt,customer,customer_name,agent,currency,exchange_rate,status,bl_no,pol,pod,subject,total,amttotal,vessel,voyage,sailing_date,created_by,created_dt,payment_terms,si_company_code,payer_code,mlo_code,sector)values(?,to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-mm-yyyy'),?,now(),?,?,?,?,?)";

	public static final String SAVE_SAFEEN_INVOICE_DTL_temp = "insert into safeen_invoice_dtl_temp(invoice_dt,sl_no,particulars,description,amount_usd,amount,safeen_invoice)"
			+ "values(to_date(?,'dd-mm-yyyy'),?::int,?,?,?,?,?)";

	public static final String SAVE_SAFEEN_INVOICE_CONTAINER_temp = "insert into safeen_slot_msg_dtl_temp(safeen_invoice,type,mlocode,slot,slot_size,container_no,status,weight,pol_seq,pol,pod,contr_type,subslot,invoice_dt,vgm,container_type)values(?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-mm-yyyy'),?,?);";

	public static final String SAVE_SAFEEN_INVOICE_CON_DTL = "insert into safeen_invoice_con_dtl_temp(safeen_invoice ,container_id,sur_id,qty,rate,pol,pod,lumpsum_rate,amount_bc,amount_tc,vat_type,vat_perc,vat_exg_rate,of_amount_aed,quot_currency_rate)values(?,?::int,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String getDraftHeaderList = "select safeen_invoice invoiceNo,to_char(invoice_dt,'DD-MM-YYYY') invoicedate,smm.gfs_mlo_code customer,smm.gfs_mlo_acct_code customer,pm.acct_head_code payercode,pm.payer_code,currency currency,"
			+ "	exchange_rate exchangerate,bl_no blno,sihd.pol,sihd.pod,sihd.total,sihd.amttotal,sihd.vessel vesselid,sihd.voyage voyage,sihd.si_company_code companycode "
			+ "	from safeen_invoice_hdr_temp sihd "
			+ "	left join safeen_mlo_map smm on smm.safeen_mlo_code=sihd.mlo_code "
			+ "	left join mlo_master_dtl mmd on mmd.mlo_code =smm.gfs_mlo_code and mmd.port_code =sihd.pol and mmd.pod =sihd.pod "
			+ "	left join payer_master pm on pm.payer_code =mmd.payer_id where sihd.safeen_invoice =?";

	public static String getHeaderList = "select safeen_invoice ,to_char(invoice_dt,'DD-MM-YYYY') invoicedate,customer customer,pm.payer_code  payercode,"
			+ "currency currency,exchange_rate exchangerate,bl_no blno,pol,pod,total ,"
			+ "amttotal, vessel vesselid,voyage voyage,si_company_code companycode from  safeen_invoice_hdr "
			+ "left join payer_master pm on pm.acct_head_code =agent where safeen_invoice=?  order by invoice_dt desc";
	
	public static String getSafeenInvoiceView ="select sih.invoice_no invoiceNo,sih.safeen_invoice safeeninvoice,to_char(sih.invoice_dt,'DD-MM-YYYY') invoicedate,sih.exchange_rate exchangerate,"
			+ "sih.customer_name customer,sih.agent payerid,sih.currency currency,sih.bl_no blno,sih.pol,sih.pod,sih.subject,sih.vessel vesselid,sih.voyage voyage,sih.total bcAmount,sih.amttotal tcAmount,"
			+ "to_char(sih.sailing_date,'DD-MM-YYYY')sailingdate,sih.si_company_code,cm.short_name  companycode,pm.payer_name agent from  safeen_invoice_hdr sih left join payer_master pm on pm.acct_head_code =sih.agent  "
			+ "left join company_master cm on cm.company_code =sih.si_company_code where sih.invoice_no =?";
	
	
//	public static String getSafeenInvoiceView = "select sih.invoice_no invoiceNo,to_char(sih.invoice_dt,'DD-MM-YYYY') invoicedate,sih.customer ,mm.mlo_name customer,sih.agent,pm.payer_name agent,sih.currency,sih.exchange_rate exchangerate,sih.bl_no blno,sih.subject,sih.vessel vesselid,sih.voyage, to_char(sih.sailing_date ,'DD-MM-YYYY'),cm.short_name companycode,cm.short_name ,sih.pol,sih,pod,sih.total bcAmount,sih.amttotal tcAmount,sid.chargetype chargetype,sid.twentyqty,sid.twentyrate,sid.fourtyqty,sid.fourtyrate  from  safeen_invoice_hdr sih  left join safeen_invoice_dtl sid on sid.invoice_no =sih.invoice_no "
//			+ "left join mlo_master mm on mm.acct_head_code =sih.customer left join payer_master pm on pm.acct_head_code =sih.agent left join company_master cm on cm.company_code =sih.si_company_code where sih.invoice_no=?";

	public static final String getDraftDetailList = "select sicd.safeen_invoice invoiceNo,qty,rate,sicd.pol,sicd.pod,sur_id,sm.sur_name,ctm.container_type,ctm.description conatainername,case when lumpsum_rate>0 then lumpsum_rate else  amount_bc end as amount_bc,amount_tc,container_id,siht.exchange_rate vat_exg_rate,siht.subject subject,'20020034'as vatAccount,'SST0'as vatType,'0' as vatPerc,0 as vatBcAmount,0 as vatTcAmount "
			+ " from safeen_invoice_con_dtl_temp sicd left join surcharge_master sm on sm.sur_code = sicd.sur_id "
			+ " left join container_type_master ctm on ctm.container_type_id= sicd.container_id "
			+ " left join safeen_invoice_hdr_temp siht on siht.safeen_invoice =sicd.safeen_invoice where sicd.safeen_invoice=?";

	public static final String getDetailList = "select safeen_invoice invoiceNo,qty,rate,pol,pod,sur_id,sm.sur_name,ctm.container_type,ctm.description conatainername,amount_bc,amount_tc,container_id,sicd.vat_exg_rate  "
			+ "from safeen_invoice_con_dtl sicd left join surcharge_master sm on sm.sur_code = sicd.sur_id "
			+ "left join container_type_master ctm on ctm.container_type_id= sicd.container_id where safeen_invoice=?";

	public static final String GENERATE_INVOICE_NO = " SELECT ? || LPAD((COALESCE(MAX(SUBSTRING(invoice_no FROM 8)::int), 0) + 1)::text, 6, '0') AS invoice_no "
			+ " FROM safeen_invoice_hdr WHERE invoice_no LIKE ?";

	public final static String GET_SURCHARGE_NAME = "select SUR_SHORT_NAME from surcharge_master where SUR_CODE = ?";

	
	public final static String GET_EDIT_INVOICE_SURCHARGE = "select distinct SUR_ID from safeen_invoice_con_dtl_temp where safeen_invoice = ? order by SUR_ID ";

	public final static String GET_INVOICE_SURCHARGE = "select distinct SUR_ID from safeen_invoice_con_dtl where invoice_no = ? order by SUR_ID ";

	public static final String GET_INVOICE_VIEW_DTL = "select exchange_rate  from  safeen_invoice_hdr where invoice_no =?";

	public static final String GET_SAFEEN_Invoice_VIEW_DATA = "select sih.invoice_no sfinvoiceno,safeen_invoice safeeninvoice,to_char(sih.invoice_dt,'DD-MM-YYYY') sfinvdate,sih.customer sfcustomercode,mm.mlo_name sfcustomername,mm.mlo_short_name sfmloshortname,mm.mlo_address sfmloaddress,mm.mlo_email sfmloemail,sih.agent sfpayercode,pm.payer_name sfpayername,pm.payer_address sfpayeraddress,pm.payer_address1 sfpayeraddrs,pm.payer_curr_code sfpayercurrency,pm.payer_exg_rate sfpayerexgrate,pm.payer_short_name sfpayershortname,pm.payer_fax_num sfpayfax,pm.payer_off_tel_num sfpaytelnum,pm.payer_email sfpayemail,sih.currency sfcurrency,sih.exchange_rate sfexchangerate,sih.bl_no sfblno,sih.pol sfpol,sih.pod sfpod,sih.subject sfsubject,sih.vessel sfvessel,"
			+ "sih.voyage sfvoyage,to_char(sih.sailing_date,'DD-MM-YYYY') sfsailingdate,sih.si_company_code sfcompany,comp.COMPANY_CODE sfcompanyCode,comp.COMPANY_NAME sfcompanynme,comp.CURRENCY as sfcompanyCurrency,comp.LOCATION sflocationName, "
			+ "comp.ADDRESS sfcompanyAddress, comp.PH_NO sfcompanyPhoneNo, comp.FAX_NO sfcompanyFaxNo, comp.EMAIL sfcompanyEmail,sih.total totbcAmount,sih.amttotal tottcAmount,em.emp_id||'-'||em.emp_name as invCreatedUser "
			+ " from  safeen_invoice_hdr sih "
			+ "left join mlo_master mm on mm.acct_head_code =sih.customer "
			+ "left join payer_master pm on pm.acct_head_code=sih.agent "
			+ "left join employee_master em on em.emp_id = sih.created_by "
			+ "left join company_master comp on comp.company_code =sih.si_company_code  where sih.invoice_no=?";

	
	public static String GET_INVOICE_DTL_RATE_QTY = "select QTY,RATE,lumpsum_rate from safeen_invoice_con_dtl_temp where invoice_no = ? and container_id = ? and sur_id = ?";

	public static String GET_INVOICE_RATE_QTY = "select QTY,RATE,lumpsum_rate from safeen_invoice_con_dtl where invoice_no = ? and container_id = ? and sur_id = ?";

	public static String insertInvoiceHDR = "insert into safeen_invoice_hdr(invoice_no,safeen_invoice,invoice_dt,customer,customer_name,agent,currency,"
			+ "exchange_rate,status,bl_no,pol,pod,subject,total,amttotal,vessel,voyage,sailing_date,created_by,created_dt,"
			+ "payment_terms,si_company_code,approve_by,approve_date,mlo_code,payer_code,sector) select ?,safeen_invoice,to_timestamp(?,'dd/mm/yyyy'),customer,customer_name,?,currency,"
			+ "?::numeric,status,bl_no,pol,pod,subject,"
			+ "?,?,vessel,voyage,sailing_date,created_by,now(),"
			+ "payment_terms,'C0029',?,approve_date,mlo_code,payer_code,sector	from  safeen_invoice_hdr_temp where safeen_invoice= ?";

	//public static String insertInvoiceDTL = "insert into safeen_invoice_dtl(invoice_no,invoice_dt,sl_no,particulars,description,amount,amount_usd,safeen_invoice) values (?,to_date(?,'MM-DD-YYYY'),?,?,?,?,?,?)";
	public static String insertInvoiceDTL = " insert into safeen_invoice_dtl (invoice_no,safeen_invoice,invoice_dt,sl_no,particulars,description,amount,amount_usd) "
			+ " select ?,safeen_invoice,to_timestamp(?,'dd/mm/yyyy'),1,particulars,'Safeen Invoice' ||' - '|| safeen_invoice ,? AS total_amount,? AS total_amount_usd "
			+ " from  safeen_invoice_dtl_temp where safeen_invoice =? and amount > 0 "
			+ " GROUP by invoice_no,safeen_invoice,invoice_dt,particulars;";

	public static String insertVatTaxDTL ="insert into safeen_invoice_dtl (invoice_no,safeen_invoice,invoice_dt,sl_no,particulars,description,amount,amount_usd) values (?,?,to_timestamp(?,'dd/mm/yyyy'),?,?,?,?,?)";

	public static String insertInvoiceSlotMsg = "insert into safeen_slot_msg_dtl(invoice_no,safeen_invoice,type,mlocode,slot,slot_size,container_no,status,weight,pol_seq,pol,pod,contr_type,subslot,invoice_dt)select ?,safeen_invoice,type,mlocode,slot,slot_size,container_no,status,weight,pol_seq,pol,pod,contr_type,subslot,to_timestamp(?,'dd/mm/yyyy') from  safeen_slot_msg_dtl_temp where safeen_invoice=?";

	public static String insertInvCon = "insert into safeen_invoice_con_dtl (invoice_no,safeen_invoice,container_id,sur_id,qty,rate,pol,pod,lumpsum_rate,amount_bc,amount_tc,vat_type,vat_perc,vat_exg_rate,of_amount_aed,quot_currency_rate)select ?,safeen_invoice,container_id,sur_id,qty,rate,pol,pod,lumpsum_rate,?,?,vat_type,vat_perc,vat_exg_rate,of_amount_aed,quot_currency_rate from  safeen_invoice_con_dtl_temp where safeen_invoice= ? ";

	public static String updateInvoiceDTL="update safeen_invoice_dtl_temp set invoice_no =? where safeen_invoice =?";

	public static String updateInvoiceHDR="update safeen_invoice_hdr_temp set invoice_no =? where safeen_invoice =?";

	public static String updateInvoiceSlotMsg="update safeen_slot_msg_dtl_temp set invoice_no =? where safeen_invoice =?";

	public static String updateInvCon="update safeen_invoice_con_dtl set invoice_no =? where safeen_invoice =?";

	public static String getBLList;

	public static String deleteGL ="delete from  general_ledger where particulars =?";

	public static String deleteinvConDtl ="delete from  safeen_invoice_con_dtl where invoice_no =?";

	public static String deleteSlotMsg ="delete from  safeen_slot_msg_dtl where invoice_no =? ";

	public static String deleteInvDtl ="delete from  safeen_invoice_dtl where invoice_no =?";

	public static String deleteInvHdr ="delete from  safeen_invoice_hdr where invoice_no =?";

	public static String updateConDtl ="update  safeen_invoice_con_dtl_temp  set invoice_no = '' where invoice_no =?";

	public static String updateSlotMsg ="update   safeen_slot_msg_dtl_temp set invoice_no = '' where invoice_no =?";

	public static String updateInvDtl ="update   safeen_invoice_dtl_temp set invoice_no = '' where invoice_no =?";

	public static String updateInvHdr ="update  safeen_invoice_hdr_temp set invoice_no = '' where invoice_no =?";

	public static String getDraftHeaderListNew =" select  safeen_invoice invoiceNo,to_char(invoice_dt,'DD/MM/YYYY') invoicedate,to_char(sailing_date,'DD/MM/YYYY') sailingdate,mm.acct_head_code acctheadcode,"
			+ " mm.mlo_code gfsmlocode, mm.mlo_name  customername,pm.payer_code  payercode, pm.acct_head_code payeracctheadcode,"
			+ " pm.payer_name  payername, pm.payer_curr_code currency,(select value from (select VALUE from (select VALUE,EX_DATE from EXCHANGE_RATE_TABLE where currency=pm.payer_curr_code and ex_date <= sihd.sailing_date ORDER BY EX_DATE DESC) AS T1 limit 1) t1) exchangerate,"
			+ " bl_no blno,sihd.pol,sihd.pod,sihd.total ,"
			+ "	sihd.amttotal,sihd.vessel vesselid,sihd.voyage voyage,'C0029'||'-'||'MARSALINER-MALAYSIA' companycode "
			+ "	from safeen_invoice_hdr_temp sihd "
			+ "	left join safeen_mlo_map smm on smm.safeen_mlo_code=sihd.mlo_code "
			+ "	left join mlo_master mm on mm.mlo_code =smm.gfs_mlo_code "
			+ "	left join mlo_master_dtl mmd on mmd.mlo_code =mm.mlo_code and mmd.port_code =sihd.pol and mmd.pod =sihd.pod "
			+ "	left join payer_master pm on pm.payer_code =mmd.payer_id  "
			+ "	where sihd.safeen_invoice =?";


	public static String getSafeenInvoiceHDRView ="  select sch.creditnote_no creditnoteno,to_char(sch.creditnote_date,'dd/mm/yyyy') creditnotedate,to_char(sch.invoice_dt,'dd/mm/yyyy') invoicedt,"
			+ " sch.creditnote_account_head creditnoteaccounthead,"
			+ " sch.creditnote_currency creditnotecurrency,sch.creditnote_exchange_rate creditnoteexchangerate,"
			+ " sch.creditnote_invoice_no creditnoteinvoiceno,"
			+ " sch.creditnote_narration creditnotenarration,sch.company_code companycode,sch.bc_amount bcamount,"
			+ " sch.tc_amount tcamount,sch.without_inv_no withoutinvno,  sch.creditnote_account_head||'-'||sch.payer_name payername"
			+ " from  safeen_creditnote_temp_hdr sch  "
			+ " where creditnote_no =? ";
	
	public static final String GET_SAFEEN_INVOICE_QTY_DESC = " Select subtitle description,substr(sur_desc,4,length(sur_desc)-7)  accountHeadName,  "
			+ " LOCAL tcamount, usd  AS bcamount, sur_id surchargeCode, invpol as pol, invpod as pod, pmpol.PORT_ISO_CODE as polISOCode,pmpod.PORT_ISO_CODE as podISOCode from vw_safeen_invoice_qty_desc phcinv  "
			+ " left join port_master pmpol on pmpol.port_code = phcinv.invpol  left join port_master pmpod on pmpod.port_code = phcinv.invpod where invoice_no = ? order by sur_id, description, sur_desc ";

	public static final String GET_IN_OUT_BOUND_CONTAINER_DETAILS = "select invoice_no,type sftype,slot_size sfslotsize,container_no sfcontainerno,contr_type sfcontainerType,weight sfweight,pol sfpol,pod sfpod from  safeen_slot_msg_dtl where invoice_no=?";

	public static final String GET_PAYER_PAYMENT_CENTER = "select PAYMENT_CENTER_COUNTRY as PAYMENT_COUNTRY from payer_master inner join safeen_invoice_hdr sih  on ACCT_HEAD_CODE=agent and invoice_no= ?";

	public static final String GET_INVOICE_DRAFT_SURCHARGE = "select distinct SUR_ID from safeen_invoice_con_dtl_temp where safeen_invoice = ? order by SUR_ID ";

	public static final String GET_INVOICE_DRAFT_RATE_QTY = "select QTY,RATE,lumpsum_rate from safeen_invoice_con_dtl_temp where safeen_invoice = ? and container_id = ? and sur_id = ?";

	public static final String GET_CUSTOMER_LIST = " select acct_head_code  as id,mlo_short_name ||'-' ||MLO_NAME as text from MLO_MASTER  WHERE MLO_OR_PAYER = 'MLO' and mlo_active='Y' ORDER BY MLO_NAME ";

	public static final String SAVE_SAFEEN_BL = "INSERT INTO safeen_invoice_bl_temp (SAFEEN_inv,safeen_bl,LOADING_NO,MLO,SHIPPER,CONSIGNEE,VOYAGE,POL,POD,POT,FPOD,PLACE_OF_DELIVERY,FR_PAID_AT,NOTIFY_PARTY,NO_OF_PKGS,DESCRIPTION_OF_GOODS,GROSS_WEIGHT,BL_TMPVOYAGE,CREATED_BY,CREATED_DT,BL_DATE,BL_TYPE,TRANSHIPMENT_FLAG,MARKS,BL_TEMPTOTAL,EX_VESSEL,bl_pqno,sail_date,consigneeMloAddr,consigneeMloAddr1,consigneeMloCountry,consigneeMloArea,consigneeMloTelex,consigneeMloAddrsDtl) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?::int,?,?::numeric,?,?,NOW(),NOW(),'S',0,'SOC','-',?,?,to_timestamp(?,'dd/mm/yyyy'),?,?,?,?,?,?)";

	public static final String get_safeen_bl_temp = "select SAFEEN_inv invoiceNo,safeen_bl billNo,LOADING_NO loading,MLO,SHIPPER shipper1,CONSIGNEE mloName,VOYAGE voyage,POL,POD,POT,FPOD,PLACE_OF_DELIVERY placeOfdelivery,FR_PAID_AT,NOTIFY_PARTY as notify,no_of_pkgs::varchar noofpackers,DESCRIPTION_OF_GOODS descofgoods,GROSS_WEIGHT grossweight,BL_TMPVOYAGE,CREATED_BY,CREATED_DT,BL_DATE,BL_TYPE,TRANSHIPMENT_FLAG,MARKS marksandnumbers,BL_TEMPTOTAL,EX_VESSEL vessel,bl_pqno,to_char(sail_date,'dd/mm/yyyy') sailDate,consigneeMloAddr,consigneeMloAddr1,consigneeMloCountry,consigneeMloArea,consigneeMloTelex,consigneeMloAddrsDtl from  safeen_invoice_bl_temp  where SAFEEN_inv = ? and safeen_bl = ?";

	public static final String getExchangeRate = "select (select value from (select VALUE from (select VALUE,EX_DATE from EXCHANGE_RATE_TABLE where currency= 'MYR' and ex_date <= to_timestamp(?,'dd/mm/yyyy') ORDER BY EX_DATE DESC) AS T1 limit 1) t1) as exchangerate";

	public static final String SAVE_CNHDR_ = " INSERT INTO safeen_creditnote_hdr  (creditnote_no, creditnote_date, creditnote_invoice_no,creditnote_account_head, creditnote_currency,creditnote_exchange_rate, creditnote_narration, company_code,bc_amount,tc_amount, without_inv_no,invoice_dt,sflocation )VALUES (?, to_date(?,'dd-mm-yyyy'), ?, ?, ?, ?, ?, ?, ?,?,?,to_date(?,'dd-mm-yyyy'),?)";
	       
	public static final String SAVE_CNDTL_ = " insert into safeen_creditnote_dtl (creditnote_no,creditnote_account_head,creditnote_currency,creditnote_exchnage_rate,creditnote_amount,creditnote_narration,creditnote_amountusd,creditnote_slno,sub_account_code) values (?,?,?,?,?,?,?,?,?)";

	public static final String SAVE_TEMP_CNHDR_ = " INSERT INTO safeen_creditnote_temp_hdr  (creditnote_no, creditnote_date, creditnote_invoice_no,creditnote_account_head, creditnote_currency,creditnote_exchange_rate, creditnote_narration, company_code,bc_amount,tc_amount, without_inv_no,payer_code,payer_short_name,payer_name,invoice_dt,sflocation )VALUES (?,to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-mm-yyyy'),?)";
    
	public static final String SAVE_TEMP_CNDTL_ = " insert into safeen_creditnote_temp_dtl (creditnote_no,creditnote_account_head,creditnote_currency,creditnote_exchnage_rate,creditnote_amount,creditnote_narration,creditnote_amountusd,creditnote_slno,sub_account_code,voyage,vessel,sector,vat_code,vat_usd,vat_aed,vat_perc) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String SAVE_SAFEEN_SIN_INVOICE_HDR_temp = "insert into safeen_sin_invoice_hdr_temp(safeen_invoice,invoice_dt,customer,customer_name,agent,currency,exchange_rate,status,bl_no,pol,pod,subject,total,amttotal,vessel,voyage,sailing_date,created_by,created_dt,payment_terms,si_company_code,payer_code,mlo_code,vessel_name,sector )values(?,to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-mm-yyyy'),?,now(),?,?,?,?,?,?)";

	public static final String SAVE_SAFEEN_SIN_INVOICE_DTL_temp = "insert into safeen_sin_invoice_dtl_temp(invoice_dt,sl_no,particulars,description,amount_usd,amount,safeen_invoice)"
			+ "values(to_date(?,'dd-mm-yyyy'),?::int,?,?,?,?,?)";

	public static final String SAVE_SAFEEN_SIN_INVOICE_CONTAINER_temp = "insert into safeen_sin_slot_msg_dtl_temp(safeen_invoice,type,mlocode,slot,slot_size,container_no,status,weight,pol_seq,pol,pod,contr_type,subslot,invoice_dt,vgm,container_type)values(?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-mm-yyyy'),?,?);";
	
	public static final String SAVE_SAFEEN_SIN_INVOICE_CON_DTL = "insert into safeen_sin_invoice_con_dtl_temp(safeen_invoice ,container_id,sur_id,qty,rate,pol,pod,lumpsum_rate,amount_bc,amount_tc,vat_type,vat_perc,vat_exg_rate,of_amount_aed,quot_currency_rate)values(?,?::int,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String SAVE_SAFEEN_SIN_BL = "INSERT INTO safeen_sin_invoice_bl_temp (SAFEEN_inv,safeen_bl,LOADING_NO,MLO,SHIPPER,CONSIGNEE,VOYAGE,POL,POD,POT,FPOD,PLACE_OF_DELIVERY,FR_PAID_AT,NOTIFY_PARTY,NO_OF_PKGS,DESCRIPTION_OF_GOODS,GROSS_WEIGHT,BL_TMPVOYAGE,CREATED_BY,CREATED_DT,BL_DATE,BL_TYPE,TRANSHIPMENT_FLAG,MARKS,BL_TEMPTOTAL,EX_VESSEL,bl_pqno,sail_date,consigneeMloAddr,consigneeMloAddr1,consigneeMloCountry,consigneeMloArea,consigneeMloTelex,consigneeMloAddrsDtl) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?::int,?,?::numeric,?,?,NOW(),NOW(),'S',0,'SOC','-',?,?,to_timestamp(?,'dd/mm/yyyy'),?,?,?,?,?,?)";

    public static final String SAVE_TEMP_SIN_CNHDR_ = " INSERT INTO safeen_sin_creditnote_temp_hdr  (creditnote_no, creditnote_date, creditnote_invoice_no,creditnote_account_head, creditnote_currency,creditnote_exchange_rate, creditnote_narration, company_code,bc_amount,tc_amount, without_inv_no,payer_code,payer_short_name,payer_name,invoice_dt,sflocation )VALUES (?,to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-mm-yyyy'),?)";
    
	public static final String SAVE_SIN_CNDTL_ = " insert into safeen_sin_creditnote_temp_dtl (creditnote_no,creditnote_account_head,creditnote_currency,creditnote_exchnage_rate,creditnote_amount,creditnote_narration,creditnote_amountusd,creditnote_slno,sub_account_code,voyage,vessel,sector,vat_code,vat_usd,vat_aed,vat_perc) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	

	public static String getDraftSINHeaderListNew =" select  safeen_invoice invoiceNo,to_char(invoice_dt,'DD/MM/YYYY') invoicedate,to_char(sailing_date,'DD/MM/YYYY') sailingdate,mm.acct_head_code acctheadcode,"
			+ " mm.mlo_code gfsmlocode, sihd.customer_name  customername,pm.payer_code  payercode, pm.acct_head_code payeracctheadcode,"
			+ " pm.payer_name  payername, pm.payer_curr_code currency,(select value from (select VALUE from (select VALUE,EX_DATE from EXCHANGE_RATE_TABLE where currency=pm.payer_curr_code and ex_date <= sihd.sailing_date ORDER BY EX_DATE DESC) AS T1 limit 1) t1) exchangerate,"
			+ " bl_no blno,sihd.pol,sihd.pod,sihd.total ,"
			+ "	sihd.amttotal,sihd.vessel vesselid,sihd.voyage voyage,'C0032'||'-'||'SINGAPORE AGENCY' companycode "
			+ "	from safeen_sin_invoice_hdr_temp sihd "
			+ "	left join safeen_mlo_map smm on smm.safeen_mlo_code=sihd.mlo_code "
			+ "	left join mlo_master mm on mm.mlo_code =smm.gfs_mlo_code "
			+ "	left join mlo_master_dtl mmd on mmd.mlo_code =mm.mlo_code and mmd.port_code =sihd.pol and mmd.pod =sihd.pod "
			+ "	left join payer_master pm on pm.payer_code =mmd.payer_id  "
			+ "	where sihd.safeen_invoice =?";

	public static String getDraftSINDetailList = "select sicd.safeen_invoice invoiceNo,qty,rate,sicd.pol,sicd.pod,sur_id,sm.sur_name,ctm.container_type,ctm.description conatainername,"
			+ " case when lumpsum_rate>0 then lumpsum_rate else  amount_bc end as amount_bc,amount_tc,container_id,siht.exchange_rate vat_exg_rate,siht.subject subject "
			+ " from safeen_sin_invoice_con_dtl_temp sicd left join surcharge_master sm on sm.sur_code = sicd.sur_id "
			+ " left join container_type_master ctm on ctm.container_type_id= sicd.container_id "
			+ " left join safeen_sin_invoice_hdr_temp siht on siht.safeen_invoice =sicd.safeen_invoice where sicd.safeen_invoice=?";

	public static String insertInvoiceSINHDR = " insert into safeen_sin_invoice_hdr(invoice_no,safeen_invoice,invoice_dt,customer,customer_name,agent,currency,"
			+ " exchange_rate,status,bl_no,pol,pod,subject,total,amttotal,vessel,voyage,sailing_date,created_by,created_dt,"
			+ " payment_terms,si_company_code,approve_by,approve_date,mlo_code,payer_code,sector) select ?,safeen_invoice,to_timestamp(?,'dd/mm/yyyy'),customer,customer_name,?,currency,"
			+ " ?::numeric,status,bl_no,pol,pod,subject,"
			+ " ?,?,vessel,voyage,sailing_date,created_by,now(),"
			+ " payment_terms,'C0032',?,approve_date,mlo_code,payer_code,sector	from  safeen_sin_invoice_hdr_temp where safeen_invoice= ?";

	public static String insertInvoiceSINDTL = " insert into safeen_sin_invoice_dtl (invoice_no,safeen_invoice,invoice_dt,sl_no,particulars,description,amount,amount_usd) "
			+ " select ?,safeen_invoice,to_timestamp(?,'dd/mm/yyyy'),1,particulars,'Safeen Invoice' ||' - '|| safeen_invoice ,? AS total_amount,? AS total_amount_usd "
			+ " from  safeen_sin_invoice_dtl_temp where safeen_invoice =? and amount > 0 "
			+ " GROUP by invoice_no,safeen_invoice,invoice_dt,particulars;";

	public static String insertInvoiceSINSlotMsg = "insert into safeen_sin_slot_msg_dtl(invoice_no,safeen_invoice,type,mlocode,slot,slot_size,container_no,status,weight,pol_seq,pol,pod,contr_type,subslot,invoice_dt)select ?,safeen_invoice,type,mlocode,slot,slot_size,container_no,status,weight,pol_seq,pol,pod,contr_type,subslot,to_timestamp(?,'dd/mm/yyyy') from  safeen_sin_slot_msg_dtl_temp where safeen_invoice=?";

	public static String insertInvSINCon = "insert into safeen_sin_invoice_con_dtl (invoice_no,safeen_invoice,container_id,sur_id,qty,rate,pol,pod,lumpsum_rate,amount_bc,amount_tc,vat_type,vat_perc,vat_exg_rate,of_amount_aed,quot_currency_rate)select ?,safeen_invoice,container_id,sur_id,qty,rate,pol,pod,lumpsum_rate,?,?,vat_type,vat_perc,vat_exg_rate,of_amount_aed,quot_currency_rate from  safeen_sin_invoice_con_dtl_temp where safeen_invoice= ? ";

	public static String updateInvoiceSINHDR ="update safeen_sin_invoice_dtl_temp set invoice_no =? where safeen_invoice =?";

	public static String updateInvoiceSINDTL ="update safeen_sin_invoice_hdr_temp set invoice_no =? where safeen_invoice =?";

	public static String updateInvoiceSINSlotMsg ="update safeen_sin_slot_msg_dtl_temp set invoice_no =? where safeen_invoice =?";

	public static String updateInvSINCon ="update safeen_sin_invoice_con_dtl_temp set invoice_no =? where safeen_invoice =?";

	public static String getSafeenSINInvoiceView =" select sih.invoice_no invoiceNo,sih.safeen_invoice safeeninvoice,to_char(sih.invoice_dt,'DD-MM-YYYY') invoicedate,sih.exchange_rate exchangerate,"
			+ " sih.customer_name customer,sih.agent payerid,sih.currency currency,sih.bl_no blno,sih.pol,sih.pod,sih.subject,sih.vessel vesselid,sih.voyage voyage,sih.total bcAmount,sih.amttotal tcAmount,"
			+ " to_char(sih.sailing_date,'DD-MM-YYYY')sailingdate,sih.si_company_code,cm.short_name  companycode,pm.payer_name agent from  safeen_sin_invoice_hdr sih left join payer_master pm on pm.acct_head_code =sih.agent  "
			+ " left join company_master cm on cm.company_code =sih.si_company_code where sih.invoice_no =?";

	public static String getSafeenInvoiceSINHDRView ="  select sch.creditnote_no creditnoteno,to_char(now(),'dd/mm/yyyy') creditnotedate,to_char(sch.invoice_dt,'dd/mm/yyyy') invoicedt,"
			+ " sch.creditnote_account_head creditnoteaccounthead,"
			+ " sch.creditnote_currency creditnotecurrency,sch.creditnote_exchange_rate creditnoteexchangerate,"
			+ " sch.creditnote_invoice_no creditnoteinvoiceno," 
			+ " sch.creditnote_narration creditnotenarration,'C0032'||'-'||'SINGAPORE AGENCY' companycode,sch.bc_amount bcamount,"
			+ " sch.tc_amount tcamount,sch.without_inv_no withoutinvno,  sch.creditnote_account_head||'-'||sch.payer_name payername"
			+ " from  safeen_sin_creditnote_temp_hdr sch  "
			+ " left join safeen_sin_invoice_hdr ssih on ssih.safeen_invoice =sch.creditnote_invoice_no "
			+ " where creditnote_no =? ";

	public static String deleteSINGL ="delete from  general_ledger where particulars =?";

	public static String deleteinvConSINDtl ="delete from  safeen_sin_invoice_con_dtl where invoice_no =?";

	public static String deleteSlotMsgSIN ="delete from  safeen_sin_slot_msg_dtl where invoice_no =? ";

	public static String deleteInvDtlSIN ="delete from  safeen_sin_invoice_dtl where invoice_no =?";

	public static String deleteInvHdrSIN ="delete from  safeen_sin_invoice_hdr where invoice_no =?";

	public static String updateConDtlSIN ="update  safeen_sin_invoice_con_dtl_temp  set invoice_no = '' where invoice_no =?";

	public static String updateSlotMsgSIN ="update   safeen_sin_slot_msg_dtl_temp set invoice_no = '' where invoice_no =?";

	public static String updateInvDtlSIN ="update   safeen_sin_invoice_dtl_temp set invoice_no = '' where invoice_no =?";

	public static String updateInvHdrSIN ="update  safeen_sin_invoice_hdr_temp set invoice_no = '' where invoice_no =?";
	
	public static final String GET_SIN_INVOICE_VIEW_DTL = "select exchange_rate  from  safeen_sin_invoice_hdr where invoice_no =?";

	public static final String GET_SIN_INVOICE_RATE_QTY  = "select QTY,RATE,lumpsum_rate from safeen_sin_invoice_con_dtl where invoice_no = ? and container_id = ? and sur_id = ?";

	public static final String GET_SIN_INVOICE_SURCHARGE = "select distinct SUR_ID from safeen_sin_invoice_con_dtl where invoice_no = ? order by SUR_ID ";

	public static final String GENERATE_SIN_INVOICE_NO = " SELECT ? || LPAD((COALESCE(MAX(SUBSTRING(invoice_no FROM 8)::int), 0) + 1)::text, 6, '0') AS invoice_no "
			+ " FROM safeen_sin_invoice_hdr WHERE invoice_no LIKE ?";

	public static final String GET_SIN_SAFEEN_Invoice_VIEW_DATA = "select sih.invoice_no sfinvoiceno,safeen_invoice safeeninvoice,to_char(sih.invoice_dt,'DD-MM-YYYY') sfinvdate,"
			+ "sih.customer sfcustomercode,sih.customer_name sfcustomername,mm.mlo_short_name sfmloshortname,mm.mlo_address sfmloaddress,mm.mlo_email sfmloemail,sih.agent sfpayercode,pm.payer_name sfpayername,"
			+ "pm.payer_address sfpayeraddress,pm.payer_address1 sfpayeraddrs,pm.payer_curr_code sfpayercurrency,pm.payer_exg_rate sfpayerexgrate,pm.payer_short_name sfpayershortname,pm.payer_fax_num sfpayfax,"
			+ "pm.payer_off_tel_num sfpaytelnum,pm.payer_email sfpayemail,sih.currency sfcurrency,sih.exchange_rate sfexchangerate,sih.bl_no sfblno,sih.pol sfpol,sih.pod sfpod,sih.subject sfsubject,sih.vessel sfvessel,"
			+ "sih.voyage sfvoyage,to_char(sih.sailing_date,'DD-MM-YYYY') sfsailingdate,sih.si_company_code sfcompany,comp.COMPANY_CODE sfcompanyCode,comp.COMPANY_NAME sfcompanynme,comp.CURRENCY as sfcompanyCurrency,"
			+ "comp.LOCATION sflocationName, "
			+ "comp.ADDRESS sfcompanyAddress, comp.PH_NO sfcompanyPhoneNo, comp.FAX_NO sfcompanyFaxNo, comp.EMAIL sfcompanyEmail,sih.total totbcAmount,sih.amttotal tottcAmount,em.emp_id||'-'||em.emp_name as invCreatedUser "
			+ " from  safeen_sin_invoice_hdr sih "
			+ "left join mlo_master mm on mm.acct_head_code =sih.customer "
			+ "left join payer_master pm on pm.acct_head_code=sih.agent "
			+ "left join employee_master em on em.emp_id = sih.created_by "
			+ "left join company_master comp on comp.company_code =sih.si_company_code  where sih.invoice_no=?";

	public static final String GET_SAFEEN_SIN_INVOICE_QTY_DESC = " Select subtitle description,substr(sur_desc,4,length(sur_desc)-7)  accountHeadName,  "
			+ " LOCAL tcamount, usd  AS bcamount, sur_id surchargeCode, invpol as pol, invpod as pod, pmpol.PORT_ISO_CODE as polISOCode,pmpod.PORT_ISO_CODE as podISOCode from vw_safeen_sin_invoice_qty_desc phcinv  "
			+ " left join port_master pmpol on pmpol.port_code = phcinv.invpol  left join port_master pmpod on pmpod.port_code = phcinv.invpod where invoice_no = ? order by sur_id, description, sur_desc ";

	public static final String SIN_GET_IN_OUT_BOUND_CONTAINER_DETAILS = "select invoice_no,type sftype,slot_size sfslotsize,container_no sfcontainerno,contr_type sfcontainerType,weight sfweight,pol sfpol,pod sfpod from  safeen_sin_slot_msg_dtl where invoice_no=?";

	public static final String SIN_get_safeen_bl_temp = "select SAFEEN_inv invoiceNo,safeen_bl billNo,LOADING_NO loading,MLO,SHIPPER shipper1,CONSIGNEE mloName,VOYAGE voyage,POL,POD,POT,FPOD,PLACE_OF_DELIVERY placeOfdelivery,FR_PAID_AT,NOTIFY_PARTY as notify,no_of_pkgs::varchar noofpackers,DESCRIPTION_OF_GOODS descofgoods,GROSS_WEIGHT grossweight,BL_TMPVOYAGE,CREATED_BY,CREATED_DT,BL_DATE,BL_TYPE,TRANSHIPMENT_FLAG,MARKS marksandnumbers,BL_TEMPTOTAL,EX_VESSEL vessel,bl_pqno,to_char(sail_date,'dd/mm/yyyy') sailDate,consigneeMloAddr,consigneeMloAddr1,consigneeMloCountry,consigneeMloArea,consigneeMloTelex,consigneeMloAddrsDtl from  safeen_sin_invoice_bl_temp  where SAFEEN_inv = ? and safeen_bl = ?";

	public static final String GET_SIN_PAYER_PAYMENT_CENTER = "select PAYMENT_CENTER_COUNTRY as PAYMENT_COUNTRY from payer_master inner join safeen_sin_invoice_hdr sih  on ACCT_HEAD_CODE=agent and invoice_no= ?";

	public static final String Savevoyage = " Insert into safeen_voyage (voyage_id,vessel_id,sector_id,vessel_optr,sectorname,vessel_name,created_date) values (?,?,?,?,?,?,now())";

	public static final String SaveVoyagePort = " Insert into safeen_voyage_port (voyage_id,port_sequence,from_port_id,to_port_id,eta,etd) values(?,?,?,?,to_date(?,'dd-mm-yyyy HH24:MI:SS'),now())";

	public static final String GET_PAYER_LIST = "select acct_head_code  as id,payer_short_name ||'-' ||payer_name as text from  payer_master order by payer_short_name||' - '||payer_name";

	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION = "select * from safeen_header_general_ledger_new(?,?,?,?,?,?,?,?,?,?,?,?,?,GET_PAYER_ACCOUNT(?),?,?,?,?,?,?,?)";

	public static final String GET_VAT_TYPE = " select distinct tax_type as id,tax_type as text from tax_service_mapping where tax_type in('SST0','SST6') and tax_perc in('0','6') order by tax_type";

	public static final String VAT_ACCOUNT_LIST_INV = "select tax_account_id as id ,tax_account_id||'-'|| acct_head_name as text from tax,"
			+ " account_head_master where tax_account_id=acct_head_code "
			+ " and tax_account_id  in('20020034','20020033') "
			+ " order by tax_account_id ";

	public static final String GET_VAT_PERC = " select distinct tax_perc as id,tax_perc||'%' as text from tax_service_mapping where tax_perc not in('5')";

	public static final String GET_SAFEEN_VESSEL = " select distinct sv.vessel_id id,(sv.vessel_id || '-' || sv.vessel_name) as text,sv.vessel_name  from safeen_sin_invoice_hdr_temp ssiht left join safeen_voyage sv on ssiht.vessel =sv.vessel_id "
			+ " union "
			+ " select distinct ssght.vessel id,(sv.vessel_id || '-' || sv.vessel_name) as text,sv.vessel_name "
			+ " from  safeen_sin_generalinvoice_hdr_temp ssght left join safeen_voyage sv on ssght.vessel =sv.vessel_id order by id  asc ";

	public static final String GET_SAFEEN_VOYAGE_LIST = " select distinct voyage_id id,voyage_id text from  safeen_voyage where vessel_id =? order by voyage_id  asc";

	public static final String GET_SAFEEN_PORT_LIST = " select distinct  from_port_id id,from_port_id text  from safeen_voyage_port svp where voyage_id =?";

//	public static final String SEARCHLISTNEW = " select  invoice_no invoiceNo,to_char(invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,sihd.mlo_code safeenmlocode, "
//			+ " sihd.customer_name  customername, sihd.currency as currency ,pm.payer_name as agent, "
//			+ " bl_no BlNo,sihd.pol,sihd.pod,sihd.total bcAmount,sihd.amttotal tcAmount, sihd.vessel vessel, "
//			+ " sihd.voyage voyage,(case when invoice_no in (select invoice_no from safeen_sin_invoice_hdr "
//			+ " order by invoice_no desc limit 1 ) then 'Y' Else 'N' End) as isLast "
//			+ " from safeen_sin_invoice_hdr sihd "
//			+ " left join payer_master pm on pm.acct_head_code = sihd.agent "
//			+ " where 1=1 ";
	
	public static final String SEARCHLISTNEW = " select  invoice_no invoiceNo,safeen_invoice safeenInvoiceReferenceNo,to_char(invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,sihd.mlo_code safeenmlocode, "
			+ "					 sihd.customer_name  customername, sihd.currency as currency ,pm.payer_name as agent, "
			+ "					 bl_no BlNo,sihd.pol,sihd.pod,sihd.total bcAmount,sihd.amttotal tcAmount, sihd.vessel vessel, sihd.voyage voyage,(case when invoice_no in "
			+ "					 (select invoice_no from safeen_sin_invoice_hdr order by invoice_no desc limit 1 ) then 'Y' Else 'N' End) as isLast from safeen_sin_invoice_hdr sihd "
			+ "					 left join payer_master pm on pm.acct_head_code = sihd.agent where 1=1 "
			+ "					 union "
			+ "					 select  invoice_no invoiceNo,reference_inv_no safeenInvoiceReferenceNo,to_char(invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,sihd.mlo_code safeenmlocode, "
			+ "					 sihd.mlo_name  customername, sihd.currency as currency ,pm.payer_name as agent, "
			+ "					 quotation_no BlNo,sihd.pol,sihd.pod,sihd.bc_amount  bcAmount,sihd.tc_amount  tcAmount, sihd.vessel vessel, sihd.voyage_code  voyage,"
			+ "					 (case when invoice_no in "
			+ "					 (select invoice_no from safeen_sin_generalinvoice_hdr order by invoice_no desc limit 1 ) then 'Y' Else 'N' End) as isLast "
			+ "					 from safeen_sin_generalinvoice_hdr sihd "
			+ "					 left join payer_master pm on pm.acct_head_code = sihd.mlo where 1=1 ";

	public static final String SaveGeneralinvoiceHdrTemp =  " INSERT INTO safeen_sin_generalinvoice_hdr_temp(reference_inv_no, invoice_dt, customer, subject, currency, exchange_rate, voyage_code, sector, tues_20, tues_40, bc_amount, tc_amount, mlo, vessel, pol, pod, gi_company_code, quotation_no, main_account_code, sub_group_code, mlo_name, mlo_shortname, payer_name, payer_code, payer_shortname, created_by, created_dt)"
			+ "VALUES (?, to_date(?,'dd-mm-yyyy'), ?, ?, ?, ?::numeric, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now())";

	public static final String SaveGeneralinvoiceDtlTemp = "  insert into safeen_sin_generalinvoice_dtl_temp(reference_inv_no,sl_no,particulars,description,tc_amount,bc_amount,vessel,voyage,sector,vat_type,vat_perc,vat_ex_rate,vat_tc,vat_bc,vat_aed) values(?,?::int,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String GENERATE_SINSG_INVOICE_NO = " SELECT ? || LPAD((COALESCE(MAX(SUBSTRING(invoice_no FROM 8)::int), 0) + 1)::text, 6, '0') AS invoice_no "
			+ " FROM safeen_sin_generalinvoice_hdr WHERE invoice_no LIKE ?";

	public static final String INSERT_GENERAL_INVOICE_HDR = " INSERT INTO safeen_sin_generalinvoice_hdr(invoice_no,reference_inv_no, invoice_dt, customer, subject, currency, exchange_rate, voyage_code,"
			+ " sector,tues_20, tues_40, bc_amount, tc_amount, mlo, vessel, pol, pod, gi_company_code, quotation_no, main_account_code, sub_group_code, mlo_name, "
			+ " mlo_shortname, payer_name, payer_code, payer_shortname, created_by, created_dt)"
			+ " select ?,reference_inv_no,to_timestamp(?,'dd/mm/yyyy'),customer,subject,?,?::numeric,voyage_code,sector,tues_20, tues_40,?,?,?,vessel, pol, pod,'C0032', quotation_no,"
			+ " main_account_code, sub_group_code, mlo_name,mlo_shortname, payer_name, payer_code, payer_shortname, ?, created_dt "
			+ " from  safeen_sin_generalinvoice_hdr_temp where reference_inv_no =?";

	public static final String INSERT_GENERAL_INVOICE_DTL = "  insert into safeen_sin_general_invoice_dtl(invoice_no,reference_inv_no,sl_no,particulars,description,tc_amount,bc_amount,vessel,voyage,sector,vat_type,vat_perc,vat_ex_rate,vat_tc,vat_bc,vat_aed) values(?,?,?::int,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String INSERT_GENERAL_INVOICE_DTL_TEMP =  " INSERT INTO safeen_sin_generalinvoice_dtl(invoice_no,reference_inv_no, sl_no,particulars,description,tc_amount, bc_amount,vessel,voyage,sector,vat_type,vat_perc,vat_ex_rate,vat_tc,vat_bc,vat_aed) "
			+ " select  ?,reference_inv_no,1,20020032,'Safeen Invoice' ||' - '|| reference_inv_no ,?,?,vessel,voyage,sector,vat_type,vat_perc,vat_ex_rate,vat_tc,vat_bc,vat_aed from  safeen_sin_generalinvoice_dtl_temp where reference_inv_no =? and tc_amount !=0 and bc_amount !=0 and sl_no=1";
	
	public static final String SaveGeneralinvoiceContainerDtl = "  insert into safeen_sin_generalinvoice_container (reference_inv_no,mloname,pol,pod,containertype,containerno ,slotsize ,weight,imco,refer,remarks)"
			+ " values (?,?,?,?,?,?,?,?::numeric,?,?,?)";

	public static final String GET_SAFEEN_GENERAL_INVOICE_PRINT_VIEW = "select ssgh.invoice_no sfinvoiceno,ssgh.reference_inv_no  safeeninvoice,to_char(ssgh.invoice_dt,'DD-MM-YYYY') sfinvdate,"
			+ " ssgh.customer sfcustomercode,ssgh.mlo_name  sfcustomername,mm.mlo_short_name sfmloshortname,mm.mlo_address sfmloaddress,mm.mlo_email sfmloemail,ssgh.mlo sfpayercode,pm.payer_name sfpayername,"
			+ " pm.payer_address sfpayeraddress,pm.payer_address1 sfpayeraddrs,pm.payer_curr_code sfpayercurrency,pm.payer_exg_rate sfpayerexgrate,pm.payer_short_name sfpayershortname,pm.payer_fax_num sfpayfax,"
			+ " pm.payer_off_tel_num sfpaytelnum,pm.payer_email sfpayemail,ssgh.currency sfcurrency,ssgh.exchange_rate sfexchangerate,ssgh.quotation_no  sfblno,ssgh.pol sfpol,ssgh.pod sfpod,ssgh.subject sfsubject,ssgh.vessel sfvessel,"
			+ " ssgh.voyage_code  sfvoyage,ssgh.gi_company_code sfcompany,comp.COMPANY_CODE sfcompanyCode,comp.COMPANY_NAME sfcompanynme,comp.CURRENCY as sfcompanyCurrency,"
			+ " comp.LOCATION sflocationName,comp.ADDRESS sfcompanyAddress, comp.PH_NO sfcompanyPhoneNo, comp.FAX_NO sfcompanyFaxNo, comp.EMAIL sfcompanyEmail,ssgh.bc_amount  totbcAmount,ssgh.tc_amount tottcAmount,em.emp_id||'-'||em.emp_name as invCreatedUser "
			+ " from  safeen_sin_generalinvoice_hdr ssgh "
			+ " left join mlo_master mm on mm.acct_head_code =ssgh.customer "
			+ " left join payer_master pm on pm.acct_head_code=ssgh.mlo "
			+ " left join employee_master em on em.emp_id = ssgh.created_by "
			+ " left join company_master comp on comp.company_code =ssgh.gi_company_code  where ssgh.invoice_no=?";

	public static final String GET_SAFEEN_GI_DESC_VIEW =   " select DESCRIPTION as narration,"
			+ " case when vat_tc is null or vat_tc =0 then  null_or_empty((select tc_amount from safeen_sin_general_invoice_dtl "
			+ " where invoice_no=ssght.invoice_no limit 1),0) else vat_tc end vattcamount, "
			+ " case when vat_bc is null or vat_bc =0 then  null_or_empty((select bc_amount from safeen_sin_general_invoice_dtl "
			+ " where invoice_no=ssght.invoice_no limit 1),0) else vat_bc end vatbcamount,"
			+ " case when vat_type is null or vat_type='' then case when PARTICULARS ='40000001' and "
			+ " (select count(*) from safeen_sin_general_invoice_dtl where invoice_no=ssght.invoice_no and tc_amount<>0 "
			+ " and bc_amount<>0)>0 then 'SR  @ 5 %' else (select tax_code||' @ '||tax_perc||' % ' from tax_service_mapping tsm "
			+ " inner join tax on tsm.tax_type = tax.tax_code where tax_account_id in ((select PARTICULARS from safeen_sin_general_invoice_dtl "
			+ " where invoice_no=ssght.invoice_no )) limit 1) end else vat_type ||' @ '||vat_perc||' % ' end vattype,"
			+ " ssgc.bc_amount  as bcAmount, ssgc.TC_AMOUNT as tcAmount, ssgc.vessel  as vesselid,ssgc.voyage,ssgc.sector  "
			+ " from  safeen_sin_generalinvoice_hdr ssght "
			+ " left join safeen_sin_general_invoice_dtl ssgc on ssgc.invoice_no=ssght.invoice_no "
			+ " left join payer_master payer on payer.acct_head_code = ssght.mlo "
			+ " left join safeen_voyage sv on sv.voyage_id =ssght.voyage_code "
			+ " where ssght.invoice_no =?";

	public static final String GET_SAFEEN_INVOICE_CONTAINER_LIST = " select mloname,pol,pod,containertype,containerno,slotsize,weight,imco,refer,remarks  from  safeen_sin_generalinvoice_container where invoice_no =?";

	public static final String GENERATE_SINCN_INVOICE_NO = " SELECT ? || LPAD((COALESCE(MAX(SUBSTRING(invoice_no FROM 8)::int), 0) + 1)::text, 6, '0') AS invoice_no "
			+ " FROM safeen_sin_creditnote_hdr WHERE invoice_no LIKE ?";

	public static final String INSERT_CN_INVOICE_HDR = " INSERT INTO safeen_sin_creditnote_hdr (invoice_no,creditnote_no,creditnote_invoice_no,creditnote_account_head,creditnote_currency,creditnote_exchange_rate,creditnote_date,invoice_dt,bc_amount,tc_amount,company_code,creditnote_narration,payer_code,payer_short_name,payer_name,sflocation,created_by, created_date) "
			+ " select ?,?,?,?,?,?,to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy'),?,?,?,creditnote_narration,payer_code,payer_short_name,payer_name,sflocation,?,now() from  safeen_sin_creditnote_temp_hdr where creditnote_no =?	";

	public static final String INSERT_CN__DTL_TEMP = " INSERT INTO safeen_sin_creditnote_dtl(invoice_no,creditnote_no, creditnote_slno,creditnote_account_head,creditnote_narration,creditnote_currency,creditnote_exchnage_rate,creditnote_amount, creditnote_amountusd,vessel,voyage,sector,vat_code,vat_usd,vat_aed,vat_perc) "
			+ " select  ?,creditnote_no,1,20020032,'Safeen Invoice Credit Note' ||' - '|| creditnote_no,?,?,?,?,vessel,voyage,sector,vat_code,vat_usd,vat_aed,vat_perc "
			+ " from  safeen_sin_creditnote_temp_dtl where creditnote_no =? and creditnote_amount !=0 and creditnote_amountusd !=0 and creditnote_slno =1";

	public static final String INSERT_CN_INVOICE_DTL = " INSERT INTO safeen_sin_credit_note_dtl(invoice_no,creditnote_no, creditnote_slno,creditnote_account_head,creditnote_narration,creditnote_currency,creditnote_exchnage_rate,creditnote_amount, creditnote_amountusd,vessel,voyage,sector,vat_code,vat_usd,vat_aed,vat_perc) "
			+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String CN_detail_View = " select creditnote_no,invoice_no,creditnote_account_head accountHeadName,creditnote_currency,creditnote_exchnage_rate,creditnote_amount tcamount,"
			+ "creditnote_amountusd bcamount,creditnote_narration narration,voyage,vessel vesselid,sector from  safeen_sin_credit_note_dtl where invoice_no =?";

	public static String getDraftGeneralInvoiceEdit  =  "  select reference_inv_no invoiceNo,to_char(invoice_dt,'DD/MM/YYYY') invoicedate,quotation_no blno,customer customerCode,mlo_name customername,'C0032'||'-'||'SINGAPORE AGENCY' companycode,pol,pod,sector,"
			+ " payer_name,mlo payeracctheadcode,subject,currency currency,tues_20 tues20,tues_40 tues40,exchange_rate,voyage_code voyage,vessel vesselid,sector,tues_20,tues_40,bc_amount,tc_amount "
			+ " from  safeen_sin_generalinvoice_hdr_temp where reference_inv_no=? ";

	public static String getGenaralInvoiceDraftDetailsList =  " select reference_inv_no invoiceNo,sl_no slno,particulars particulars,particulars || '-' || ahm.acct_head_name AS acctheadname,description description,tc_amount tcamount,bc_amount bcamount,vessel,voyage,sector,vat_type vattype,vat_perc vatperc,vat_ex_rate vatexrate,vat_tc vattc,vat_bc vatbc,vat_aed  vataed "
			+ " from  safeen_sin_generalinvoice_dtl_temp ssgdt "
			+ " left join account_head_master ahm on ahm.acct_head_code =ssgdt.particulars  "
			+ " where reference_inv_no=? and bc_amount !=0";

	public static String update_gerenal_invoice_hdr_temp = "update safeen_sin_generalinvoice_hdr_temp set invoice_no =? where reference_inv_no=?";

	public static String update_gerenal_invoice_dtl_temp  = "update safeen_sin_generalinvoice_dtl_temp set invoice_no =? where reference_inv_no=?";
	
	public static String update_gerenal_invoice_container  = "update safeen_sin_generalinvoice_container set invoice_no =? where reference_inv_no=?";

	public static String getSafeenGeneralInvoiceView = "  select invoice_no invoiceno,reference_inv_no safeeninvoicereferenceno,to_char(invoice_dt,'DD/MM/YYYY') invoicedate,quotation_no blno,customer customerCode,mlo_name customername,'C0032'||'-'||'SINGAPORE AGENCY' companycode,pol,pod,sector,"
			+ " pm.payer_name payername ,mlo payeracctheadcode,subject,currency currency,tues_20 tues20,tues_40 tues40,exchange_rate exchangerate,voyage_code voyage,vessel vesselid,sector,tues_20,tues_40,bc_amount totbcAmount,tc_amount tottcAmount "
			+ " from  safeen_sin_generalinvoice_hdr "
			+ " left join payer_master pm on pm.acct_head_code = safeen_sin_generalinvoice_hdr.mlo where invoice_no=?";

	public static String getGeneralInvoiceDetailsList  = " select invoice_no invoiceNo,reference_inv_no safeeninvoicereferenceno,sl_no slno,particulars particulars,particulars || '-' || ahm.acct_head_name AS acctheadname,description description,tc_amount tcamount,bc_amount bcamount,vessel,voyage,sector,vat_type vattype,vat_perc vatperc,vat_ex_rate vatexrate,vat_tc vattc,vat_bc vatbc,vat_aed  vataed "
			+ "from  safeen_sin_general_invoice_dtl ssgdt "
			+ "left join account_head_master ahm on ahm.acct_head_code =ssgdt.particulars  where invoice_no=?";

	public static String update_cn_invoice_hdr_temp = " update safeen_sin_creditnote_temp_hdr set invoice_no=? where creditnote_no =? ";

	public static String update_cn_invoice_dtl_temp =" update safeen_sin_creditnote_temp_dtl set invoice_no=? where creditnote_no =? ";

	public static String safeenCNView ="  select sch.creditnote_no creditnoteno,to_char(sch.creditnote_date,'dd/mm/yyyy') creditnotedate,to_char(sch.invoice_dt,'dd/mm/yyyy') invoicedt,"
			+ " sch.creditnote_account_head creditnoteaccounthead,"
			+ " sch.creditnote_currency creditnotecurrency,sch.creditnote_exchange_rate creditnoteexchangerate,"
			+ " sch.creditnote_invoice_no creditnoteinvoiceno," 
			+ " sch.creditnote_narration creditnotenarration,'C0032'||'-'||'SINGAPORE AGENCY' companycode,sch.bc_amount bcamount,"
			+ " sch.tc_amount tcamount,sch.without_inv_no withoutinvno,  sch.creditnote_account_head||'-'||pm.payer_name payername"
			+ " from  safeen_sin_creditnote_hdr sch  "
			+ " left join payer_master pm on pm.acct_head_code = sch.creditnote_account_head "
			+ " where invoice_no =? ";

	public static String printCNPrintView = "  select ssch.invoice_no sfinvoiceno,ssch.creditnote_invoice_no refinv,ssch.creditnote_no  safeeninvoice,to_char(ssch.invoice_dt,'DD-MM-YYYY') sfinvdate,to_char(ssch.creditnote_date,'DD-MM-YYYY') creditnotedate,"
			+ " pm.payer_name sfpayername,pm.payer_address sfpayeraddress,pm.payer_address1 sfpayeraddrs,pm.payer_curr_code sfpayercurrency,pm.payer_exg_rate sfpayerexgrate,"
			+ " pm.payer_short_name sfpayershortname,pm.payer_fax_num sfpayfax,pm.payer_off_tel_num sfpaytelnum,pm.payer_email sfpayemail,ssch.creditnote_currency  sfcurrency,"
			+ " ssch.creditnote_exchange_rate  sfexchangerate,''  sfblno,'' sfpol,'' sfpod,ssch.creditnote_narration sfsubject,sscd.vessel sfvessel,"
			+ " sscd.voyage  sfvoyage,ssch.company_code sfcompany,comp.COMPANY_CODE sfcompanyCode,comp.COMPANY_NAME sfcompanynme,comp.CURRENCY as sfcompanyCurrency,"
			+ " comp.LOCATION sflocationName,comp.ADDRESS sfcompanyAddress, comp.PH_NO sfcompanyPhoneNo, comp.FAX_NO sfcompanyFaxNo, comp.EMAIL sfcompanyEmail, "
			+ " ssch.bc_amount  totbcAmount,ssch.tc_amount tottcAmount,em.emp_id||'-'||em.emp_name as invCreatedUser "
			+ " from  safeen_sin_creditnote_hdr ssch "
			+ " left join safeen_sin_creditnote_dtl sscd on sscd.invoice_no =ssch.invoice_no "
			+ " left join payer_master pm on pm.acct_head_code=ssch.creditnote_account_head  "
			+ " left join employee_master em on em.emp_id = ssch.created_by "
			+ " left join company_master comp on comp.company_code =ssch.company_code  where ssch.invoice_no=? ";

	public static String get_acct_code = " select payer_code  from  payer_master where acct_head_code=?";
			


}
