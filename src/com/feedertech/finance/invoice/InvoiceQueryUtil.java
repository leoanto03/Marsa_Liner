package com.feedertech.finance.invoice;

public class InvoiceQueryUtil {

	public static final String GET_INVOICE_ISSUER_PROFILE = "select p.profile_code, p.issuer_name, p.tax_registration_no, "
			+ "p.header_address, p.header_sub_title, p.footer_address, p.footer_telephone, p.footer_fax, "
			+ "p.footer_email, p.website, p.issuer_declaration, p.display_company_code, p.agent_profile "
			+ "from singleinvoice_hdr h join invoice_issuer_profile p on p.profile_code = "
			+ "coalesce(h.issuer_profile, get_invoice_issuer_profile(h.created_by)) where h.invoice_no = ?";

	// Generate-screen preview: the invoice is still a draft, so the issuer comes from the draft's creator.
	public static final String GET_DRAFT_INVOICE_ISSUER_PROFILE = "select p.profile_code, p.issuer_name, p.tax_registration_no, "
			+ "p.header_address, p.header_sub_title, p.footer_address, p.footer_telephone, p.footer_fax, "
			+ "p.footer_email, p.website, p.issuer_declaration, p.display_company_code, p.agent_profile "
			+ "from singleinvoice_hdr_draft h join invoice_issuer_profile p on p.profile_code = "
			+ "get_invoice_issuer_profile(h.created_by) where h.invoice_no = ?";

	// Footer e-mail of the freight invoice print: the user who created the invoice.
	public static final String GET_INVOICE_CREATOR_EMAIL = "select e.email_id from singleinvoice_hdr h "
			+ "join employee_master e on e.emp_id = h.created_by where h.invoice_no = ?";

	public static final String GET_INVOICE_ISSUER_BANK_DETAILS = "select display_order, detail_type, detail_label, detail_value "
			+ "from invoice_issuer_bank_detail where profile_code = ? and active_flag = 'Y' order by display_order";

	public static final String IS_INVOICE_CREATOR_SPECIAL_BANK_USER = "select count(*) from singleinvoice_hdr "
			+ "where invoice_no = ? and created_by in ('E699','E751','E1151','E1229','E1245','E1452','E1349','E1348','E1347')";

	public final static String UPDATE_MAIL_SENT_INVOICE = "update MAIL_SENT_INVOICE set SENT_DT = now(),error_log='SENT SUCCESS' where MAIL_SENT_ID = ?";
	
	public final static String UPDATE_MAIL_ERROR_INVOICE = "update MAIL_SENT_INVOICE set error_log = ? where MAIL_SENT_ID = ?";

	public final static String gettingYear_OLD = "select (to_char(now(),'YY')) as year";
	public static final String GET_INV_HDR = "select * from get_invoice_hdr_freight(?)";
	public static final String GET_FREIGHT_TYPE = "select freight_type from surcharge_master  WHERE sur_no LIKE '400%' and sur_code = ? ";
	public static final String GET_FREIGHT_TYPE_CURRENCY = "with a as ( " + 
			"select l_no from local_charges_hdr where port =? and now()::date between from_date and to_date order by created_date desc limit 1 ) " + 
			",tm as ( " + 
			"select container_type conType , amount, " + 
			" " + 
			"b.surcharge chargeType,currency localCurrency, " + 
			"case when a.is_slab='t' then (select rateday from local_charges_slab where l_no =a.l_no " + 
			"and l_no_dtl=b.l_no_dtl limit 1) when a.is_slab='f' then amount else 0 end as tariff ,is_hazardous as hazardous,is_oog as oog " + 
			"from local_charges_dtl b join local_charges_hdr a using(l_no) where a.l_no=(select * from a) " + 
			"and (charge_type ='Export' or charge_type ='' or charge_type is null ) " + 
			"), " + 
			"tp as ( " + 
			"select distinct ? as chargeType,conType ,localCurrency, hazardous, oog from tm cross join (select ?)aa where conType is not null and conType !='' " + 
			") " + 
			"select localcurrency from tm ";
	public static final String GET_PORT_REGION = "select case when (select portisocode port_master where portcode = ?) = 'SGSIN' then '' else region_code end from port_master  where   portcode  = ? ";
	public static String GET_POD_COUNTRY="select (select country_code from country_master where country_code = port_master.country_code)  from port_master  where portcode  =?";


	public final static String INSERT_MAIL_SENT_INVOICE = "insert into MAIL_SENT_INVOICE (MAIL_SENT_ID,INVOICE_NO,SEND_DT,SEND_BY,FROM_EMAIL_ID,TO_EMAIL_ID,ATTACHED_TYPE ) "
			+ " values (?,?,now(),?,?,?,?)";
	public final static String GET_MAIL_SENT_INVOICE_SEQ = " select nextVal('mail_sent_seq') as SEQ_NO";
	
	public static final String PAYER_NAME = "select payer_code as id,payer_name as text from PAYER_MASTER ORDER BY payer_name";
	
	public final static String GET_SPECIAL_FOR_INVOICE = "select special from loading_summary  where loading_id  in (select loading_no from bill_of_lading_hdr  where bl_no  in (select bl_no from singleinvoice_bl_dtl  where invoice_no=?))";

	public final static String GET_SUM_OF_UNITPRICE_FOR_OVERWEIGHT_INVOICE = "select sum(UNIT_PRICE) from inv_contner_edi_dtl where invoice_no =? ";

	public final static String GET_SURCHARGE_NAME = "select SUR_SHORT_NAME from surcharge_master where SUR_CODE = ?";
	public final static String GET_INVOICE_SURCHARGE = "select distinct SUR_ID from invoice_con_dtl where invoice_no = ? order by SUR_ID ";

	public static String GET_INVOICE_RATE_QTY = "select QTY,RATE,lumpsum_rate from invoice_con_dtl where invoice_no = ? and container_id = ? and sur_id = ?";

	public static String GET_INVOICE_VIEW_DTL = "select h.invoice_no,h.QUOTATION_NO,bl.BL_NO,bl.POL,bl.POD,bl.fpod,h.EXCHANGE_RATE,h.amt_aed from singleinvoice_hdr h , "
			+ " singleinvoice_bl_dtl d, bill_of_lading_hdr bl " + "	where d.invoice_no = h.invoice_no and bl.bl_no = d.bl_no and h.invoice_no = ? ";

	public static String GET_INVOICE_HDR = "select  Invoice_no,to_char(Invoice_dt,'YYYYMMDD') InvoiceDate,GET_CUSTOMER_ACCOUNT_NAME(h.customer) customerName"
			+ ",GET_PAYER_ACCOUNT_NAME(h.agent) payerName,currency,Exchange_rate, "
			+ " Total,AmtTotal from SINGLEINVOICE_HDR h"
			+ " where  Invoice_no=?";

	public static String GETInvoiceALL = " select invoice_no,invoicedate,vessel,inv.voyage,blno,quotationno,m.mlo_short_name as customer,p.payer_short_name as payerName,"
			+ "bl.pol,(case when bl.fpod is not null then bl.fpod else bl.pod end) as pod,GET_FLS_SUM(bl.bl_no) as flsCont, GET_FLS_SUM(bl.bl_no) as slotCont "
			+ "from ( "
			+ "select a.invoice_no,a.quotation_no as quotationno,a.customer,a.agent,TO_CHAR(b.invoice_dt,'DD-MM-YYYY')as invoicedate,b.vessel,b.bl_no as blno,b.voyage,a.created_dt from "
			+ "(select invoice_no,quotation_no,customer,agent,created_dt from singleinvoice_hdr where si_company_code in "
			+ "(select c.company_code from company_user c, user_rights_new u where user_id = ?  "
			+ "and u.company_user_id = c.company_user_id and u.FORM_PROPERTY_ID='7725')) a inner join singleinvoice_bl_dtl b on  a.invoice_no = b.invoice_no)inv  inner join "
			+ "vessel_master c on inv.vessel = c.vessel_code inner join mlo_master m on inv.customer=m.acct_head_code "
			+ "inner join payer_master p on inv.agent=p.acct_head_code  left outer join  bill_of_lading_hdr bl on inv.blno=bl.bl_no ";
	
	public static String GETInvoiceALL_Fltr_PC = " select invoice_no,invoicedate,vessel,inv.voyage,blno,quotationno,m.mlo_short_name as customer,p.payer_short_name as payerName,"
			+ "bl.pol,(case when bl.fpod is not null then bl.fpod else bl.pod end) as pod,GET_FLS_SUM(bl.bl_no) as flsCont, GET_FLS_SUM(bl.bl_no) as slotCont,si_company_code,payment_country "
			+ "from ( "
			+ "select a.invoice_no,a.quotation_no as quotationno,a.customer,a.agent,TO_CHAR(b.invoice_dt,'DD-MM-YYYY')as invoicedate,b.vessel,b.bl_no as blno,b.voyage,a.created_dt,a.si_company_code,b.payment_country from "
			+ "(select invoice_no,quotation_no,customer,agent,created_dt,si_company_code from singleinvoice_hdr) a inner join singleinvoice_bl_dtl b on  a.invoice_no = b.invoice_no)inv  inner join "
			+ "vessel_master c on inv.vessel = c.vessel_code inner join mlo_master m on inv.customer=m.acct_head_code "
			+ "inner join payer_master p on inv.agent=p.acct_head_code  left outer join  bill_of_lading_hdr bl on inv.blno=bl.bl_no ";

	public static String GET_EDI_INVOICE = "select INVOICE_NO,to_char(INVOICE_DT,'yyyy.mm.dd') INVOICEDT, GET_PAYER_ACCOUNT_CODE(AGENT) AGENT,GET_PAYER_ACCOUNT_NAME(AGENT) payershortname, GET_CUSTOMER_ACCOUNT_CODE(CUSTOMER) CUSTOMER,GET_CUSTOMER_ACCOUNT_NAME(CUSTOMER) custshortname, CURRENCY,QUOTATION_NO, ACCOUNT_CODE, "
			+ "ACCT_HEAD_NAME, QTY, UNIT_PRICE, LOCAL_AMT, USD_AMT,BL_NO, VOYAGE, POL, POD,fpod,to_char(SAILING_DT,'yyyy.mm.dd') SAILINGDT,container_type,slot,stack_type,port_sequence from INV_CONTNER_EDI_dtl where invoice_no =?";

	public static String GET_EDI_FOR_OOG = "select INVOICE_NO,to_char(INVOICE_DT,'yyyy.mm.dd') INVOICEDT, GET_PAYER_ACCOUNT_CODE(AGENT) AGENT,GET_PAYER_ACCOUNT_NAME(AGENT) payershortname, GET_CUSTOMER_ACCOUNT_CODE(CUSTOMER) CUSTOMER,GET_CUSTOMER_ACCOUNT_NAME(CUSTOMER) custshortname, CURRENCY,QUOTATION_NO, ACCOUNT_CODE, "
			+ "ACCT_HEAD_NAME, QTY, UNIT_PRICE, LOCAL_AMT, USD_AMT,BL_NO, VOYAGE, POL, POD,to_char(SAILING_DT,'yyyy.mm.dd') SAILINGDT,container_type,slot,stack_type,port_sequence from inv_contner_edi_dtl where invoice_no =? and container_type=? limit 1 ";

	public static String getVoyagewithdirslot = "select distinct v.VOYAGE_ID ||case when LEG_DEC='.' or LEG_DEC='01' then '' else upper (substr(trim(sp.LEG_DEC),0,1))end as type from sector_master sm, sector_port sp , voyage v ,bill_of_lading_hdr bl where sm.SECTOR_CODE=sp.SECTOR_ID and v.SECTOR_ID=sm.SECTOR_CODE and bl.voyage= v.VOYAGE_ID and bl.pol=sp.PORT_ID  and bl.VOYAGE=? and bl.pol=?";

	public static String slotEDIdtl = "select  VOYAGE_NO,MLO_CODE, POL, POD, POL_ISO,POD_ISO, CONTAINER_NO, SLOT_SIZE, upper(CONTR_TYPE) uppCONTR_TYPE, TYPE, CON_TYPE,dg from SLOT_CONT_EDI_DTLS "
			+ " where VOYAGE_NO=? and mlo_code=? and pol=?  and pod=? and fpod=? and slot=? AND PORT_SEQUENCE=?";

	public static String acctEDImapping = "select SIMATECH_CODE, SIMATECH_NAME, COST_CODE, COST_DESCRIPTION from  ACCT_HEAD_EDI_MAPPING where PAYER_CODE=? and INV_ACCOUNT_CODE=? and CONTAINER_TYPE=? ";

	public static String getOverWeightUnits = "select  VOYAGE_NO,MLO_CODE, POL, POD, POL_ISO,POD_ISO, CONTAINER_NO, SLOT_SIZE, upper(CONTR_TYPE) uppCONTR_TYPE, TYPE, CON_TYPE,dg from SLOT_CONT_EDI_DTLS  where VOYAGE_NO=? and mlo_code=? and pol=? and pod=? and slot=? AND PORT_SEQUENCE=? and CON_TYPE like '%OOG SLOT LOSS%'  and stack_type in (?)  and container_no in (select container_no from slot_msg_dtl where bill_no in (?)) and slot_size=?  LIMIT ?";

	// public static String
	// GETInvoiceALL="select * from(select
	// a.INVOICE_NO,TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as
	// InvoiceDate,c.vessel_name as Vessel, b.voyage from SINGLEINVOICE_HDR
	// a,singleinvoice_bl_dtl b,vessel_master c where b.vessel = c.vessel_code
	// and a.invoice_no = b.invoice_no order by a.INVOICE_NO desc) where rownum
	// < 100";

	/*
	 * public static String GetInvoiceAddresList =
	 * "select  invoiceno,referenceNo, InvoiceDate,slInvLocation,get_company_master_name(slInvLocation) companyName,company_name as officeName, regexp_replace(address1, E'[\\n\\r]+', '<br> ', 'g' ) ADDRESS1,ADDRESS2,faxno,officeTelephone,CURRENCY,EXCHANGE_RATE,TOTAL,AMTTOTAL,agent,customer,emp_name as invCreatedUser,customerId,taxNo "
	 * +
	 * " from (select INVOICE_NO as invoiceno,ref_no as referenceNo,TO_CHAR(invoice_dt,'DD-MM-YYYY') as InvoiceDate,si_company_code as slInvLocation, "
	 * +
	 * "company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
	 * +
	 * "sh.CURRENCY,sh.EXCHANGE_RATE, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,case when find_Cosco_loading(INVOICE_NO) >0 then GET_COMPANY_NAME(GET_CUST_GEN_CODE('CTEH0001')) else GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer)) end  customer,vbusiness_associate.company_code,e.emp_name,customer as customerId,coalesce(vbusiness_associate.tax_no,' - ') as taxNo "
	 * +
	 * "from vbusiness_associate,SINGLEINVOICE_HDR SH, employee_master e where e.emp_id = SH.created_by ) temp where agent = company_code and invoiceno = ? "
	 * ;
	 */
	
	public static String GetInvoiceAddresList = "select invoiceno,referenceNo, InvoiceDate,slInvLocation,"
		    + "get_company_master_name(slInvLocation) companyName,company_name as officeName, "
		    + "regexp_replace(address1, E'[\\n\\r]+', '<br> ', 'g' ) ADDRESS1,ADDRESS2,faxno,officeTelephone,"
		    + "CURRENCY,EXCHANGE_RATE,TOTAL,AMTTOTAL,agent,customer,emp_name as invCreatedUser,customerId,taxNo, "
		    + "lineCode " // <--- ADD THIS
		    + " from (select INVOICE_NO as invoiceno,ref_no as referenceNo,TO_CHAR(invoice_dt,'DD-MM-YYYY') as InvoiceDate,"
		    + "si_company_code as slInvLocation, company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,"
		    + "OFFICE_TELEPHONE as officeTelephone, vbusiness_associate.company_short_name as lineCode, " // <--- MAP IT HERE
		    + "sh.CURRENCY,sh.EXCHANGE_RATE, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,"
		    + "case when find_Cosco_loading(INVOICE_NO) >0 then GET_COMPANY_NAME(GET_CUST_GEN_CODE('CTEH0001')) "
		    + "else GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer)) end customer,vbusiness_associate.company_code,"
		    + "e.emp_name,customer as customerId,coalesce(vbusiness_associate.tax_no,' - ') as taxNo "
		    + "from vbusiness_associate, SINGLEINVOICE_HDR SH, employee_master e "
		    + "where e.emp_id = SH.created_by ) temp where agent = company_code and invoiceno = ? ";
	
	public static String GetCountInvoiceAddresListNew = "select count(*) from (select SH.INVOICE_NO as invoiceno,SH.REF_NO as referenceNo, TO_CHAR(SH.invoice_dt,'DD-MM-YYYY') as InvoiceDate,"
			+ "	company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "	sh.CURRENCY,sh.EXCHANGE_RATE  as exchangeRate, SH.TOTAL, SH.AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer))  customer, SH.QUOTATION_NO as quotNo, BL.pol,"
			+ "	(case when BL.fpod is not null then bl.fpod else bl.pod end) as pod, TO_CHAR(QP.VALID_FROM,'DD-MM-YY') as quotValidFrom , TO_CHAR(QP.VALID_TILL,'DD-MM-YY') as quotValidTo,QP.REMARKS "
			+ " from vbusiness_associate,SINGLEINVOICE_HDR SH,singleinvoice_bl_dtl BLD, bill_of_lading_hdr BL, quotation_port_pair qp where  GET_PAYER_GEN_CODE(agent) = company_code "
			+ " and BLD.invoice_no = SH.invoice_no and BL.bl_no = BLD.bl_no " + " and QP.quotation_no = SH.QUOTATION_NO "
			+ "	and get_port_iso(QP.POL) = get_port_iso(BL.pol) and get_port_iso(QP.POD) = get_port_iso((case when BL.fpod is not null then BL.FPOD else BL.POD end)) and SH.INVOICE_NO = ? "
			+ " union "
			+ "select SH.INVOICE_NO as invoiceno,SH.REF_NO as referenceNo, TO_CHAR(SH.invoice_dt,'DD-MM-YYYY') as InvoiceDate,"
			+ "company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "sh.CURRENCY,sh.EXCHANGE_RATE  as exchangeRate, SH.TOTAL, SH.AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer))  customer, SH.QUOTATION_NO as quotNo, BL.pol, "
			+ "(case when BL.fpod is not null then bl.fpod else bl.pod end) as pod, TO_CHAR(QP.VALID_FROM,'DD-MM-YY') as quotValidFrom , TO_CHAR(QP.VALID_TILL,'DD-MM-YY') as quotValidTo,QP.REMARKS  "
			+ "from vbusiness_associate,SINGLEINVOICE_HDR SH,singleinvoice_bl_dtl BLD, bill_of_lading_hdr BL, quotation_port_pair qp where  GET_PAYER_GEN_CODE(agent) = company_code  "
			+ "and BLD.invoice_no = SH.invoice_no and BL.bl_no = BLD.bl_no    and QP.quotation_no = SH.QUOTATION_NO "
			+ "and QP.POL = BL.pol and BL.mlo='C00167' and (qp.POL = 'AEJE1' or qp.POL = 'AEJE2' or qp.POL = 'AEJE3' or qp.POL = 'AEJE4' or qp.POL = 'AEKLF')AND qp.POT = 'SOBBO' "
			+ "and (qp.POD = 'AEJE1' or qp.POD = 'AEJE2' or qp.POD = 'AEJE3' or qp.POD = 'AEJE4' or qp.POD = 'AEKLF') and SH.INVOICE_NO = ? limit 1) x";

	public static String GetInvoiceAddresListNew = "select SH.INVOICE_NO as invoiceno,SH.REF_NO as referenceNo, TO_CHAR(SH.invoice_dt,'DD-MM-YYYY') as InvoiceDate,"
			+ "	company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "	sh.CURRENCY,sh.EXCHANGE_RATE  as exchangeRate, SH.TOTAL, SH.AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer))  customer, SH.QUOTATION_NO as quotNo, BL.pol,"
			+ "	(case when BL.fpod is not null then bl.fpod else bl.pod end) as pod, TO_CHAR(QP.VALID_FROM,'DD-MM-YY') as quotValidFrom , TO_CHAR(QP.VALID_TILL,'DD-MM-YY') as quotValidTo,QP.REMARKS "
			+ " from vbusiness_associate,SINGLEINVOICE_HDR SH,singleinvoice_bl_dtl BLD, bill_of_lading_hdr BL, quotation_port_pair qp where  GET_PAYER_GEN_CODE(agent) = company_code "
			+ " and BLD.invoice_no = SH.invoice_no and BL.bl_no = BLD.bl_no " + " and QP.quotation_no = SH.QUOTATION_NO "
			+ "	and get_port_iso(QP.POL) = get_port_iso(BL.pol) and get_port_iso(QP.POD) = get_port_iso((case when BL.fpod is not null then BL.FPOD else BL.POD end)) and SH.INVOICE_NO = ? "
			+ " union "
			+ "select SH.INVOICE_NO as invoiceno,SH.REF_NO as referenceNo, TO_CHAR(SH.invoice_dt,'DD-MM-YYYY') as InvoiceDate,"
			+ "company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "sh.CURRENCY,sh.EXCHANGE_RATE  as exchangeRate, SH.TOTAL, SH.AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer))  customer, SH.QUOTATION_NO as quotNo, BL.pol, "
			+ "(case when BL.fpod is not null then bl.fpod else bl.pod end) as pod, TO_CHAR(QP.VALID_FROM,'DD-MM-YY') as quotValidFrom , TO_CHAR(QP.VALID_TILL,'DD-MM-YY') as quotValidTo,QP.REMARKS  "
			+ "from vbusiness_associate,SINGLEINVOICE_HDR SH,singleinvoice_bl_dtl BLD, bill_of_lading_hdr BL, quotation_port_pair qp where  GET_PAYER_GEN_CODE(agent) = company_code  "
			+ "and BLD.invoice_no = SH.invoice_no and BL.bl_no = BLD.bl_no  and QP.quotation_no = SH.QUOTATION_NO "
			+ "and QP.POL = BL.pol and BL.mlo='C00167' and (qp.POL = 'AEJE1' or qp.POL = 'AEJE2' or qp.POL = 'AEJE3' or qp.POL = 'AEJE4' or qp.POL = 'AEKLF')AND qp.POT = 'SOBBO' "
			+ "and (qp.POD = 'AEJE1' or qp.POD = 'AEJE2' or qp.POD = 'AEJE3' or qp.POD = 'AEJE4' or qp.POD = 'AEKLF') and SH.INVOICE_NO = ? limit 1";

	//Row wise Tax
	//public static String GetInvoicePrintList = "select  subtitle1 as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod from VW_INVOICE_QTY_DESC where invoice_no = ? order by sl_no,sur_id, description, sur_desc";
	
	//Column wise Tax
	public static String GetInvoicePrintList = "select  subtitle1 as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, pol polcheck, pod podcheck, vat_code as vatcode,coalesce(vat_aed,0) as vataed,coalesce(vat_usd,0) as vatusd,invpol,invpod from VW_INVOICE_QTY_DESC where invoice_no = ? order by sl_no nulls first,sur_id, description, sur_desc";

	public static String GetInvoicePrintList_group_hap = "select  subtitle1 as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, pol polcheck, pod podcheck, vat_code as vatcode,coalesce(vat_aed,0) as vataed,coalesce(vat_usd,0) as vatusd,invpol,invpod from VW_INVOICE_QTY_DESC where invoice_no = ? order by invpol,invpod,sl_no nulls first,sur_id, description, sur_desc";
	/*public static String GetInvoicePrintList = 
			" select (prefix || postfix) voyageIdwithhdr,accountHead,amountaed,amountusd,pol,pod from (select (((qty::text || '  X  '::text) "+
            " ||description::text) || ' @ USD '::text) prefix,  rate::character varying(5)::text AS postfix,subtitle as voyageIdwithhdr,"
            + " substr(sur_desc,4,length(sur_desc)-7)  as accountHead, local as amountaed , usd  as amountusd , sur_name as surid, "
            + " GET_PORT_ISO(POL) as pol,GET_PORT_ISO(POD) as pod from VW_INVOICE_QTY_DESC where invoice_no = ? "
            + " group by pol,pod,description,prefix,rate,subtitle,sur_desc,sur_name,local,usd order by   description, sur_desc) t1  ";
	*/
	public static String GetInvoicePrintListLumpSum = "select  subtitle as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, pol polcheck, pod podcheck from vw_invoice_qty_lsum where invoice_no = ? order by sur_id, description, sur_desc";

	public static String GetInvoicePrintListLumpSum_BRKBLK = "select  subtitle as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod,invpol,invpod, pol polcheck, pod podcheck from vw_invoice_qty_lsum_breakbulk where invoice_no = ? order by sur_id, description, sur_desc";

	public static String GetBBOInvoicePrintList = "select  subtitle as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, pol polcheck, pod podcheck from vw_bbo_invoice_qty_desc where invoice_no = ? order by sur_id, description, sur_desc";

	public static String printInvoice = "select bldtl.VOYAGE, vessel_name as vessel, sector_id as sectorCode,sm.sector_name as sectorName,bldtl.other_bl as otherbl, bldtl.bl_no as blno, wo_no as woNo, (case when bl.fpod is not null then bl.fpod else bl.pod end) as podChk "
			+ "from SINGLEINVOICE_BL_DTL bldtl, vessel_master vm, "
			+ "voyage, Bill_Of_Lading_Hdr bl, loading_summary ls,sector_master sm "
			+ "where voyage.sector_id=sm.sector_code and vm.vessel_code = voyage.vessel_id and voyage.voyage_id = bldtl.voyage and bl.bl_no = regexp_replace(bldtl.bl_no, 'R$', '') and bl.loading_no = ls.loading_id "
			+ "and INVOICE_NO = ? order by ls.port_sequence limit 1";

	// public static String getCompanyAddres =
	// "select LOCATION as locationName,company_name as officeName,c.address as
	// footeraddr,ph_no as footerphno, fax_no as footerfaxno,email as footermail
	// ,c.COMPANY_CODE as locationId, SUBSTR(INVOICE_NO, 0, 4) as invoiceId from
	// singleinvoice_HDR g, company_master c where
	// g.SI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO=?";

	public static String getCompanyAddres = "select LOCATION as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "
			+ "  fax_no as footerfaxno,email as footermail ,c.COMPANY_CODE as locationId, SUBSTR(INVOICE_NO, 0, 4)  as invoiceId ,  g.all_in_rate as allInRate"
			+ " from singleinvoice_HDR g, company_master c where  g.sI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO=? ";
	
	public static String getCompanyAddres2 = "select (CASE WHEN g.sI_COMPANY_CODE = 'C0015' THEN (CASE WHEN INVOICE_NO LIKE 'DIN%' THEN 'DUBAI' ELSE 'SINGAPORE' END) ELSE LOCATION END) as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "
			+ "  fax_no as footerfaxno,email as footermail ,(CASE WHEN c.COMPANY_CODE = 'C0015' THEN (CASE WHEN INVOICE_NO LIKE 'DIN%' THEN 'C0001' ELSE 'C0003' END) ELSE c.COMPANY_CODE END) as locationId, SUBSTR(INVOICE_NO, 0, 4)  as invoiceId "
			+ " from singleinvoice_HDR g, company_master c where  g.sI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO=? ";

	
	public static String viewBL = "select b.bl_no as billNo,to_char(b.bl_date,'dd/mm/yyyy'),ba.MLO_NAME, "
			+ "b.loading_no,b.shipper_refer as shipperReference,b.agent_name_refer , ba.MLO_NAME ||'  ' || ba.MLO_ADDRESS || ' TEL: ' || ba.MLO_OFF_TEL_NUM || ' FAX: ' || ba.MLO_FAX_NUM as shipperDetail,"
			+ "ba.MLO_NAME || ba.MLO_ADDRESS || ' TEL: ' || ba.MLO_OFF_TEL_NUM || ' FAX: ' || ba.MLO_FAX_NUM as address,vm.vessel_name as vessel,vm.VESSEL_CODE,b.voyage as voyage,sm.sector_name,GET_PORT_ISO(b.pol) as pol, "
			+ "GET_PORT_ISO(b.pod) as pod, GET_PORT_ISO(b.fpod) as fpod,l.pre_carraige_by as carraige,b.fr_paid_at as paidAt,b.value_of_reciept, "
			+ "b.no_of_bl as noOfBill,b.marks as marks,b.no_of_pkgs as packages,b.description_of_goods as goods, "
			+ "l.total_weight as grossWeight,b.measurement as measurement,l.total_weight as total,b.control_instrs as tempControl, "
			+ "b.freight_and_charges,b.mlo,to_char(l.SAILING_DT,'dd/mm/yyyy') as sailingDate,b.notify_party as notifyParty,b.consignee as consignee,b.BL_TEMPTOTAL,b.BL_TMPVOYAGE,"
			+ "l.shipment "
			+ " from bill_of_lading_hdr b, "
			+ " mlo_master ba,voyage v, vessel_master vm, " + "sector_master sm, LOADING_SUMMARY l where b.mlo = ba.MLO_CODE "
			+ " and v.voyage_id = b.voyage and v.vessel_id = vm.vessel_code and " + "v.sector_id = sm.sector_code";
	/* change */
	/*
	 * public static String slotmessage_hdr =
	 * "SELECT VOYAGE_NO as voyage,mlo_name as mloname ,POL,POD,CONTR_TYPE as containerType,"
	 * +
	 * "CONTAINER_NO as containerNO,SLOT_SIZE as slotsize,round(WEIGHT::numeric, 2) as weight,IMCO as imco,"
	 * + "REFER as refer,remarks,COALESCE(slot_loss,'') as slotloss," +
	 * "case when vye.rotation_no != ''  and vye.from_port_id like '%JEA%' then rotation_no  else ''::text end as loadrt, "
	 * +
	 * "case when vye.rotation_no != '' and vye.to_port_id like '%JEA%' then  rotation_no   else ''::text end as dischargert from inv_container_dtls inv "
	 * +
	 * "left join voyage_port vye on vye.voyage_id = inv.voyage_no and vye.from_port_id = inv.pol and vye.port_sequence::bigint =inv.port_sequence::bigint  where "
	 * ;
	 */
	public static String slotmessage_hdr = "SELECT VOYAGE_NO as voyage,mlo_name as mloname ,POL,POD,CONTR_TYPE as containerType,"
		    + "CONTAINER_NO as containerNO,SLOT_SIZE as slotsize,round(WEIGHT::numeric, 2) as weight,IMCO as imco, "
//		    + "unno, " 
		    + "REFER as refer,remarks,COALESCE(slot_loss,'') as slotloss, "
		    + "CASE WHEN inv.contr_type = 'FULL' THEN 'Laden' ELSE 'Empty' END as status, " 
		    + "case when vye.rotation_no != ''  and vye.from_port_id like '%JEA%' then rotation_no  else ''::text end as loadrt, " 
		    + "case when vye.rotation_no != '' and vye.to_port_id like '%JEA%' then  rotation_no   else ''::text end as dischargert from inv_container_dtls inv "  
		    + "left join voyage_port vye on vye.voyage_id = inv.voyage_no and vye.from_port_id = inv.pol and vye.port_sequence::bigint =inv.port_sequence::bigint  where ";
	
	
	public static String slotmessage_hdr_Cargo = "SELECT VOYAGE_NO as voyage,mlo_name as mloname ,inv.POL,inv.POD,inv.CONTR_TYPE as containerType,"
	        + "inv.CONTAINER_NO as containerNO,inv.SLOT_SIZE as slotsize,round(inv.WEIGHT::numeric, 2) as weight,IMCO as imco, "
	        + "REFER as refer,inv.remarks,COALESCE(inv.slot_loss,'') as slotloss, "
	        + "CASE WHEN inv.contr_type = 'FULL' THEN 'Laden' ELSE 'Empty' END as status, "
	        + "case when vye.rotation_no != '' and vye.from_port_id like '%JEA%' then rotation_no else ''::text end as loadrt, "
	        + "case when vye.rotation_no != '' and vye.to_port_id like '%JEA%' then rotation_no else ''::text end as dischargert, "
	        + "inv.slot_msg_dtl_id as slot_id,smd.pod_agent as podAgent "
	        + "from inv_container_dtls inv "
	        + "left join slot_msg_dtl smd on smd.slot_msg_dtl_id = inv.slot_msg_dtl_id "
	        + "left join voyage_port vye on vye.voyage_id = inv.voyage_no "
	        + "and vye.from_port_id = inv.pol "
	        + "and vye.port_sequence::bigint = inv.port_sequence::bigint "
	        + "where ";
	
	public static String companyName = "select company_code as id, Location as text from company_master order by Location";

	public static String vessellistquery = "select vessel_code as id,concat(concat(vessel_name,' - '), vessel_code) as text from vessel_master order by vessel_name";

	public static String getVoyage = "select voyage_id as id, voyage_id as text from voyage where vessel_id = ? order by voyage_id";

	public static String getBlno = "SELECT distinct BL_NO as id, BL_NO as text FROM VW_BL_FOR_INVOICE_GEN where";

	public static String getService = "select sector_id,sector_name from sector_master,voyage " + "where voyage_id=?"
			+ " and sector_id=sector_code order by sector_name";

	public static String getPortLt = "select port_Sequence as id, concat(concat(from_port_id,' - '),port_Sequence) as text from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_Sequence";

	public static String mlolistquery = "select distinct mlo_code as id, mlo_name as text from " + "VW_BL_FOR_INVOICE_GEN, mlo_master where "
			+ "MLO = mlo_code";

	public static String slotlistquery = "select distinct Slot_Ac as id ,mlo_name as text from " + "VW_BL_FOR_INVOICE_GEN, mlo_master where "
			+ "Slot_ac = mlo_code";

	public static String blnolistquery = "select distinct(a.bl_no),c.PORT_SEQUENCE,a.pod,a.mlo from VW_BL_FOR_INVOICE_GEN a, bill_of_lading_hdr b,LOADING_SUMMARY c";

	public static String getsailing_dt = "SELECT TO_CHAR(SAILING_DT,'DD/MM/YYYY') SAILING_DT FROM LOADING_SUMMARY,BILL_OF_LADING_HDR WHERE LOADING_ID=LOADING_NO AND BL_NO=?";

	public static String quotationquery = "select distinct QUOTATION_NO as id, QUOTATION_NO as text from VW_BL_QT_DTLS_NON_SSF where BL_DATE  BETWEEN VALID_FROM AND VALID_TILL AND bl_no= ? and MLO_id = ? order by QUOTATION_NO";

	public static String servicequery = "select s.sector_code as id,s.sector_name as text from voyage v,sector_master s where s.sector_code=v.sector_id and v.voyage_id= ?";

	public static String activityquery = "select activity_name as id, activity_name as text from voyage v,activity_master a where "
			+ "v.ACTIVITY_CODE=a.ACTIVITY_CODE AND voyage_ID=?";

	public static String changeBlgetPort = "select pol, pod, pot from BILL_OF_LADING_HDR where bl_no = ?";

	public static String getPayerId = "select actual_payer, slot_ac, mlo from " + "VW_BL_FOR_INVOICE_GEN where bl_no = ?";

	public static String validTill = "select distinct " + "TO_CHAR(valid_till,'DD-MM-YYYY') valid_till from VW_BL_QT_DTLS VBL where "
			+ "BL_DATE  BETWEEN VALID_FROM AND VALID_TILL AND " + "quotation_no = ? and bl_no = ?";

	public static String validTillNonSlot = "select distinct " + "TO_CHAR(valid_till,'DD-MM-YYYY') valid_till from VW_BL_QT_DTLS_NON_SSF"
			+ " VBL where BL_DATE  BETWEEN VALID_FROM AND VALID_TILL AND " + "quotation_no = ? and bl_no = ?";

	public static String getPayer = "select company_name from vbusiness_associate where company_code = ?";

	public static String onChangeQuotation = "select MLO_ID, Shipper_id, "
			+ "substr(remarks,0,"
			+ "(case WHEN position('<>' in remarks)=0 THEN length(remarks) ELSE position('<>' in remarks) END)) as rmks from "
			+ "quotation where quotation_no=?";

	public static String getExchangeCurrency = "select v.CURRENCY as amount, round(value::NUMERIC,4) as exchgRate, currency_conver_from,"
			+ "currency_conver_to from vbusiness_associate v, CURRENCY_MASTER c,exchange_rate_table e"
			+ " where  c.CURRENCY_CODE = v.CURRENCY and c.CURRENCY_CODE=e.CURRENCY and company_code=? AND EX_DATE=TO_DATE(?,'DD/MM/YYYY')";

	public static String getContainerType = "select container_type as text from container_type order by container_type_id";

	public static String surcharge = "select distinct surcharge_id,trid from "
			+ "quotation_container_charges QC, quotation_port_pair qpp,surcharge_master sm "
			+ "where qc.qpp_id=qpp.QPP_ID and qc.SURCHARGE_ID=sm.SUR_CODE " + "and qc.quotation_no=qpp.QUOTATION_NO "
			+ "and qpp.pol=? and qpp.POD=? and " + "qc.quotation_no = ? order by sm.TRID";

	public static String checkSlotAvail = " SELECT (CASE WHEN SUM(A.D20+A.D40+A.D45+A.M20+A.M40+A.M45+A.R20+A.R40) <= SUM(B.D20+B.D40+B.M20+B.M40+B.R20+B.R40) THEN 'GREEN' ELSE 'RED' END ) AS FLAG,SUM(A.D20+A.D40+A.D45+A.M20+A.M40+A.M45+A.R20+A.R40) as FLS,SUM(B.D20+B.D40+B.M20+B.M40+B.R20+B.R40) as SLT "
			+ " FROM VW_FLS_INV_SLOT_COMPARE A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
			+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD " + " where A.BL_NO= ? ";

	public static String getDi20 = "select DI20, DI40, OOG_SLOT_LOSS,mi20,mi40,flexi_20 from LOADING_SUMMARY,bill_of_lading_hdr where "
			+ "loading_no = loading_id and bl_no = ?";
	/* change */
	public static String fetchD20Rate = "select d20,coalesce(slotloss,0) slotloss from quotation_container_charges QC, "
			+ "quotation_port_pair qpp where qc.qpp_id=qpp.QPP_ID and " + "qc.quotation_no=qpp.QUOTATION_NO and qpp.pol=? and qpp.POD=?"
			+ " and surcharge_id='SC0001' and qc.quotation_no = ?";

	public static String getImco = "select distinct SURCHARGE_ID from quotation_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0002'";

	public static String getImcoThc = "select distinct SURCHARGE_ID from quotation_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0025'";

	public static String getflexiImco = "select distinct SURCHARGE_ID from quotation_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0020'";

	public static String getContainerDetails = "select M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40 from quotation_container_charges where QUOTATION_NO=? and  SURCHARGE_ID= ?";

	public static String surchargeName = "select sur_name from surcharge_master where sur_code = ?";

	public static String containerQty = "SELECT  LT.CONTAINER_TYPE_ID,LT.QUANTITY as qty, "
			+ "HDR.DI20 as di20, HDR.DI40 as di40, HDR.LOADING_ID, HDR.OOG_SLOT_LOSS,HDR.MI20 as mi20,HDR.MI40 as mi40,HDR.flexi_20 as flexi FROM "
			+ "LOADING_CONTAINER_TYPE LT, LOADING_SUMMARY HDR, BILL_OF_LADING_HDR " + "where  LT.LOADING_ID = HDR.LOADING_ID and "
			+ "HDR.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO AND " + "LT.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO and "
			+ "BILL_OF_LADING_HDR.BL_NO = ? and container_type_id=?";
	/* end */
	public static String quoteCharges = "select M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40 from quotation_container_charges qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID  and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=?";

	public static String blCheck = "select * from singleinvoice_bl_dtl where BL_NO=?";

	public static String surNo = "select sur_no from surcharge_master where sur_code = ?";

	public static String getAccount = "select ACCT_HEAD_CODE from vbusiness_associate where COMPANY_CODE = ?";

	public static String addInvoice = "Insert into singleinvoice_hdr " + "(invoice_no, invoice_dt, customer, agent, "
			+ "currency, exchange_rate, status, total, amttotal, " + "created_by, created_dt, payment_terms, "
			+ "quotation_no, si_company_code,reason_surcharge) values (?, " + "to_date(?,'MM-DD-YYYY'), ?, ?, " + "?, ?, 'SI', ?, ?, ?, "
			+ "now(), 0, ?, ?,?)";

	public static String addInvoice1 = "insert into singleinvoice_bl_dtl " + "(invoice_no, invoice_dt,sl_no, bl_no, "
			+ "voyage, vessel, status) values (?, to_date(?,'MM-DD-YYYY'), " + "1, ?, ?, ?,'SI')";

	public static String addInvoice2 = "insert into invoice_con_dtl " + "(invoice_no, container_id, sur_id, qty, rate) values " + "(?, ?, ?, ?, ?)";

	public static String addInvoice3 = "insert into singleinvoice_dtl " + "(invoice_no, invoice_dt, sl_no, particulars, description, "
			+ "amount_usd, amount) values (?, to_date(?,'MM-DD-YYYY'), " + "?, ?, ?, ?, ?)";

	public static String addInvoice4 = "update BILL_OF_LADING_HDR set " + "APPROVED_BY='' where BL_NO in(select BL_NO from "
			+ "SINGLEINVOICE_BL_DTL where invoice_no = ?)";

	public static String addInvoice5 = "update quotation set approved_by = 'Y' where quotation_no = ?";

	public static final String GET_VESSEL_LIST = "select " + "vessel_code as id," + "vessel_code||'-'||vessel_name as text " + "from " + "VESSEL_MASTER "
			+ "where  VESSEL_ACTIVE='Y' " + "order by vessel_name";
	
	public static final String GET_VESSEL_LIST_SIN_USER = "select vessel_code as id,vessel_code||'-'||vessel_name as text from VESSEL_MASTER where vessel_code in "
			+ "(select distinct vessel_id from voyage where voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id "
			+ "join vessel_service_master vsm on vsm.vessel_code=vessel_code where (from_port_id in ('PSA') or to_port_id in  ('PSA') or from_port_id in ('MYPKG') or "
			+ "to_port_id in  ('MYPKG')) or vsm.sector_code = 'GALEX'))  and VESSEL_ACTIVE='Y' order by vessel_name";
	
	public static final String GET_VESSEL_LIST_MY_USER = "select " + "vessel_code as id," + "vessel_code||'-'||vessel_name as text " + "from " + "VESSEL_MASTER "
			+ "where vessel_code in (select distinct vessel_id from voyage where voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG')))) "
			+ " and VESSEL_ACTIVE='Y' " + "order by vessel_name";


	public static String SEARCH_INVOICE_DTL = "select * from(select a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as InvoiceDate, c.vessel_name as Vessel, b.voyage, " +
			" b.bl_no as blno,a.quotation_no as quotationNo,m.mlo_short_name as customer,p.payer_short_name as payerName, " +
			" bl.pol,(case when bl.fpod is not null then bl.fpod else bl.pod end) as pod,GET_FLS_SUM(bl.bl_no) as flsCont, GET_FLS_SUM(bl.bl_no) as slotCont, wo_no woNo from singleinvoice_hdr a, " +
			" vessel_master c,mlo_master m,payer_master p,singleinvoice_bl_dtl b left outer join  bill_of_lading_hdr bl on bl.bl_no = b.bl_no inner join loading_summary loadsum on loadsum.loading_id = bl.loading_no " +
			" where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no  and m.mlo_code=get_cust_gen_code(a.CUSTOMER) and p.PAYER_CODE=get_payer_gen_code(a.AGENT) " +
			" and a.SI_COMPANY_CODE in (select c.COMPANY_CODE from company_user c, user_rights_new u where user_id = ? " +
			" and u.company_user_id = c.company_user_id and u.FORM_PROPERTY_ID='7725') ";
	
	public static String SEARCH_INVOICE_DTL_PAYMENT_CNTR = "select * from(select a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as InvoiceDate, c.vessel_name as Vessel, b.voyage,  b.other_bl as otherbl, b.bl_no blno,a.quotation_no as quotationNo,m.mlo_short_name as customer,p.payer_short_name as payerName,  bl.pol, "
			+ "(case when bl.fpod is not null then bl.fpod else bl.pod end) as pod, "
			+ "loadsum.total_moves as flsCont, loadsum.total_moves as slotCont, loadsum.wo_no woNo,currency as currency, exchange_rate as exchangeRate, amttotal as total, total as usdamount,  a.ref_no,v.sector_id,   total as usdamount, "
			+ "case when currency='MYR' then amttotal else cast('0' as double precision)  end as myramount, "
			+ "a.currency,loadsum.shipment ldShipment, loadsum.m20 jlm20,loadsum.m40 jlm40,loadsum.m45 jlm45,loadsum.d20 jld20,loadsum.d40 jld40,loadsum.d45 jld45,loadsum.r20 jlr20,loadsum.r40 jlr40,  loadsum.oog20 jloog20,loadsum.oog40 jloog40,(case when (total_moves=m20+m40+m45) then 'Empty' else 'Laden' end) as ContainerStatus  "
			+ " from singleinvoice_hdr a join singleinvoice_bl_dtl b on a.invoice_no = b.invoice_no  "
			+ "join vessel_master c on b.vessel = c.vessel_code  "
			+ "join mlo_master m on m.ACCT_HEAD_CODE= a.CUSTOMER "
			+ "join payer_master p on p.ACCT_HEAD_CODE= a.AGENT "
			+ "join  bill_of_lading_hdr bl on bl.bl_no = b.bl_no "
			+ "inner join loading_summary loadsum on loadsum.loading_id = bl.loading_no   "
			+ "inner join voyage v on v.voyage_id=loadsum.voyage_id "
			+ " where 1=1  ";
	
	
	public static final String SEARCH_INVOICE_DTLOLD = "select * from(select a.invoice_no ,a.quotation_no as quotationNo, b.bl_no as blno,TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as InvoiceDate,c.vessel_name as Vessel,"
			+ "b.voyage,m.mlo_short_name as customer,p.payer_short_name as payerName "
			+ "from "
			+ "singleinvoice_hdr a, singleinvoice_bl_dtl b,vessel_master c,mlo_master m,payer_master p "
			+ "where "
			+ "b.vessel = c.vessel_code and a.invoice_no = b.invoice_no and m.mlo_code=a.CUSTOMER and p.PAYER_CODE=a.AGENT";

	public static final String GET_CUSTOMER_LIST = "select mlo_code as id,MLO_SHORT_NAME || '-' || mlo_name as text from mlo_master where mlo_code is not null and mlo_short_name is not null order by MLO_SHORT_NAME";

	public static final String containerQtyChangeImco = "SELECT  HDR.DI20 as di20, HDR.DI40 as di40, HDR.LOADING_ID, HDR.OOG_SLOT_LOSS,HDR.MI20 as mi20,HDR.MI40 as mi40,HDR.flexi_20 as flexi  "
			+ "FROM  LOADING_SUMMARY HDR, BILL_OF_LADING_HDR "
			+ "where   HDR.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO "
			+ "AND  BILL_OF_LADING_HDR.BL_NO =?";
	
	public static final String GETSSI_INVOICE="select count(*) from loading_summary l inner join  bill_of_lading_hdr b on l.loading_id = b.loading_no inner join singleinvoice_bl_dtl sd on sd.bl_no=b.bl_no inner join voyage v on v.voyage_id=l.voyage_id where v.sector_id='CSC' and sd.invoice_no=?";

	public static String slotmessage_hdr_change = "select distinct surcharge_id,trid from  QUOTATION_CONTAINER_CHARGES QC, quotation_port_pair qpp,surcharge_master sm  where qc.qpp_id=qpp.QPP_ID and qc.SURCHARGE_ID=sm.SUR_CODE  and qc.quotation_no=qpp.QUOTATION_NO  and qpp.pol=? and qpp.POD=? and  qc.quotation_no = ? order by sm.TRID";

	public static String fetchD20RateChange = "select D20,coalesce(slotloss,0) from QUOTATION_CONTAINER_CHARGES qc ,quotation_port_pair qpp where   qc.qpp_id=qpp.QPP_ID and qpp.pol=? and qpp.POD=? and  qc.quotation_no=qpp.QUOTATION_NO    and D20<>0 and surcharge_id='SC0001' and qpp.QUOTATION_NO = ?";

	public static String getImcoChange = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0002'";

	public static String getImcoThcChange = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0090'";

	public static String getflexiImcoChange = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0083'";

	public static String containerQtyChange = "SELECT  HDR.M20,HDR.M40,HDR.M45,HDR.D20,HDR.D40,HDR.D45,HDR.R20,HDR.R40,HDR.OOG20,HDR.OOG40,HDR.RI20,HDR.RI40  FROM  loading_summary HDR, BILL_OF_LADING_HDR  where    HDR.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO  and  BILL_OF_LADING_HDR.BL_NO = ? ";

	public static String containerRateChange = "select M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40 from quotation_container_charges qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID  and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=?";

	public static final String FILEFORMAT = "select ATTACH_FILE_FORMAT from singleinvoice_hdr, payer_master where agent=acct_head_code and invoice_no= ? ";
	public static final String GETUSERMAILID = "select email_id from employee_master where email_id is not null and emp_id = ? ";

	public static final String GETPAYERMAILID = "select PAYER_FINANCE_EMAIL from payer_master where PAYER_FINANCE_EMAIL is not null and  payer_code = ?";

	public static final String GETPAYERNAME = "select PAYER_SHORT_NAME from payer_master where PAYER_FINANCE_EMAIL is not null and  payer_code = ?";

	public static final String PRINTINVOICETAXLIST = "select ACCT_HEAD_NAME as invTaxAC ,sum(amount) as invTaxLocal, sum(amount_usd) as invTaxUSD  from singleinvoice_dtl,account_head_master where particulars=ACCT_HEAD_code  and  particulars  in('L061412','L061404','L061413') and invoice_no =? group by ACCT_HEAD_NAME,ACCT_HEAD_code ORDER BY ACCT_HEAD_code,ACCT_HEAD_NAME ";

	public static final String BLLISTCHECKOLD = "select * from mlo_master where bl_related='Y' AND mlo_name=?";

	public static final String BLLISTCHECK = "select * from payer_master where bl_related='Y' AND PAYER_NAME = ?";

	public static final String SLOTMSG_HDR = "SELECT 	slot_msg_dtl_id slot_dtl_id,vessel_name vessel,VOYAGE_NO voyageId,mlo_name mlo,POL,POD,SAILING_DT sailDate, CONTAINER_NO containerNO,SLOT_SIZE slotsize,STOWAGE stowage,WEIGHT weight,CONTR_TYPE contrType,IMCO imco,REFER refer,remarks remarks FROM INV_Container_dtls where    ";

	public static final String getVoucherNoOnDelete = "select voucher_no from VIEW_inv_link_another_tab where invoice_no=?";

	public static final String deleteGLEntry = "delete from general_ledger where particulars = ?";

	public static final String deleteInvoice = "delete from singleinvoice_hdr where invoice_no = ?";

	public static final String deleteInvoice1 = "delete from singleinvoice_dtl where invoice_no = ?";

	public static final String deleteInvoice3 = "delete from invoice_con_dtl where invoice_no = ?";

	public static final String deleteInvoice2 = "delete from singleinvoice_bl_dtl where invoice_no = ?";

	public static final String deleteInvoiceslot = "update slot_msg_dtl set status='' where status = ? ";
	
	public static final String DELETE_REVENUE_COMP_GRP_INVOICE = "DELETE from revenue_completion_close rcc where lower(rcc.remarks) like '%invoice%' and rcc.bl_no in (select unnest(string_to_array(other_bl, ',')) from singleinvoice_bl_dtl sbd where sbd.invoice_no=? )";
	
	public static final String DELETE_REVENUE_COMP = "DELETE from revenue_completion_close bc where bl_no =?";
	
	public static final String IndiadubaiRelatedpayer = "select PAYMENT_COUNTRY from singleinvoice_bl_dtl where invoice_no= ? ";

	public static final String getPayerPaymentCenter = " select PAYMENT_CENTER_COUNTRY as PAYMENT_COUNTRY from payer_master inner join singleinvoice_hdr on ACCT_HEAD_CODE=AGENT  and invoice_no= ? ";

	public static final String getinvoiceListUserWise = /*"  select h.invoice_no as invoiceNo,TO_char(h.INVOICE_DT, 'DD/MM/YYYY')  invoiceDate,get_company(get_cust_gen_code(h.Customer)) as mloCode,  "+
			 " get_company(get_payer_gen_code(h.agent)) as actualPayer ,h.CREATED_BY createdBy,b.bl_no as blno,c.pol as pol,c.pod as pod  "
						+ " from singleinvoice_hdr h inner join  T_COCHIN_INV t on h.invoice_no=t.invoice_no inner join singleinvoice_bl_dtl b  "
						+ " on h.invoice_no=b.invoice_no inner join bill_of_lading_hdr c on  b.bl_no=c.bl_no   and h.CREATED_BY  =? order by h.invoice_no ";
	*/
			

" select h.invoice_no as invoiceNo,TO_char(h.INVOICE_DT, 'DD/MM/YYYY')  invoiceDate,get_company(get_cust_gen_code(h.Customer)) as mloCode,  "+
 " get_company(get_payer_gen_code(h.agent)) as actualPayer ,h.CREATED_BY createdBy,b.bl_no as blno,c.pol as pol,c.pod as pod    "+
 " from singleinvoice_hdr h   inner join singleinvoice_bl_dtl b  on h.invoice_no=b.invoice_no inner join bill_of_lading_hdr c on  "+
  " b.bl_no=c.bl_no   and h.INVOICE_DT::date  >=to_date(?,'dd/mm/yyyy')   ";
  		
	public static final String deleteTempInvoice = "delete from temp_reverse_inv";
	public static final String insertTempInvoice = "insert into temp_reverse_inv values (?)";

	public static final String GENERATE_INVOICE_NO = "select ? || lpad( (coalesce(max( substring(invoice_no, 6)::int),0)+1)::text,5,'0') invoice_no from singleinvoice_hdr "
			+ "where invoice_no like ?";
	
	public static final String GENERATE_INVOICE_NO_SINGAPORE = "select ? || lpad( (coalesce(max( substring(ref_no, 7)::int),0)+1)::text,5,'0') ref_no from singleinvoice_hdr "
			+ "where ref_no like ?";
	
	public static final String GENERATE_INVOICE_NO_MALAYSIA = "select ? || lpad( (coalesce(max( substring(ref_no, 7)::int),0)+1)::text,5,'0') ref_no from singleinvoice_hdr "
			+ "where ref_no like ?";
	
	public static final String GENERATE_SIN_INVOICE_NO = "select ? || lpad( (coalesce(max( substring(invoice_no, 6)::int),0)+1)::text,5,'0') invoice_no from singleinvoice_hdr "
			+ "where invoice_no like ?";
	

public static final String SELECT_ALL_IN_RATE =
    "SELECT " +
    "    CASE " +
    "        WHEN NULLIF(hdr.all_in_rate::text, 'false') IS NOT NULL THEN 'Y' " +
    "        WHEN NULLIF(q.all_in_rate, 'N') IS NOT NULL THEN 'Y' " +
    "        ELSE 'N' " +
    "    END AS all_in_rate " +
    "FROM singleinvoice_hdr hdr " +
    "LEFT JOIN quotation q " +
    "    ON hdr.quotation_no = q.quotation_no " +
    "WHERE hdr.invoice_no = ?";
	
	

	
	
	
	
	// public static final String SELECT_ALL_IN_RATE = "select q.all_in_rate from singleinvoice_hdr hdr inner join quotation q on hdr.quotation_no=q.quotation_no     where invoice_no = ?";

	public static final String getThirdexchangeRate = "select ex_rate from local_currency_rate limit 1";

	
//	public static final String GetInvoicePrintListForAllRate = "with af as (select 'A'::text inditype,service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,	 "
//			+ "	1 as sl_no,invpol,invpod from (select service_type,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,container_id,(((qty::text || '  X  '::text) 		 "
//	+ "	 ||description::text) || ' @ USD '::text) prefix, 		 rate::numeric::text AS postfix, 		 "
//	 	+ "	 cast(local as numeric) as amountaed ,cast(usd as numeric)  as amountusd , 		 GET_PORT_ISO(POL) as pol,	 "
//	 	+ "	  GET_PORT_ISO(POD) as pod, vat_code as vatcode,case when cast(vat_aed as numeric) > 0 then round(coalesce((cast(local as numeric) * 5) /100,0),2) else coalesce(cast(vat_aed as numeric),0) end as vataed , case when cast(vat_usd as numeric) > 0 then round(coalesce((cast(usd as numeric) * 5) /100,0),2) else coalesce(cast(vat_usd as numeric),0) end   as vatusd ,invpol,invpod	 "
//			+ "		 from (select vw.*,case when service_type = 'Freight Related Service' then 'THC' else vw.acct_head_name end as service_type from vw_invoice_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code where vw.sur_no not in('40010015','40000024')) aa where invoice_no = ? and aa.service_type != 'THC' ) t1 "
//			+ "	union all "
//			+ "	select 'B'::text inditype,service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,2 as sl_no,invpol,invpod from (select 'OCEAN FREIGHT' as service_type,'OCEAN FREIGHT' as accountHead,container_id,(((qty::text || '  X  '::text) 		 ||description::text) || ' @ USD '::text) prefix, 		 "
//			+ "sum(rate::numeric)::text AS postfix, 		 sum(cast(local as numeric)) as amountaed , sum(cast(usd as numeric))  as amountusd , 		 GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(sum(cast(vat_aed as numeric)),0) as vataed , coalesce(sum(cast(vat_usd as numeric)),0)  as vatusd ,invpol,invpod		"
//			+ " from (select vw.*,case when service_type = 'Freight Related Service' then 'THC' else vw.acct_head_name end as service_type from vw_invoice_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code where vw.sur_no not in('40010015','40000024','40000030','40000036','40000037')) aa where invoice_no = ? and aa.service_type = 'THC' group by pol,pod,description,container_id,prefix,vat_code,service_type,accountHead,invpol,invpod) t1 "
//			+ " union all "
//			+ "select 'C'::text inditype,service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,3 as sl_no,invpol,invpod from (select service_type,service_type as accountHead,container_id,(((qty::text || '  X  '::text) 		 ||description::text) || ' @ USD '::text) prefix, 		 sum(rate::numeric)::text AS postfix, 	  sum(cast(local as numeric)) as amountaed ,"
//			+ " sum(cast(usd as numeric))  as amountusd , 		 GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(sum(cast(vat_aed as numeric)),0) as vataed , coalesce(sum(cast(vat_usd as numeric)),0)  as vatusd ,invpol,invpod		 from (select vw.*, vw.acct_head_name::text as service_type from vw_invoice_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code "
//			+ "where vw.sur_no in('40010015','40000024','40000030','40000036','40000037')) aa where invoice_no = ? and aa.service_type != 'OF' group by pol,pod,description,container_id,prefix,vat_code,service_type,accountHead,invpol,invpod) t1 )"
//			+ "select * from af order by  inditype,service_type,amountaed ";
	
	public static final String GetInvoicePrintListForAllRate = "SELECT  'OF'::text AS inditype, 'VOYAGE FREIGHT'::text AS service_type,  'OCEAN FREIGHT'::text AS accountHead, 'VOYAGE FREIGHT'::text AS voyageIdwithhdr, SUM(CAST(local AS numeric)) AS amountaed, SUM(CAST(usd AS numeric)) AS amountusd,  GET_PORT_ISO(MIN(pol)) AS pol, GET_PORT_ISO(MIN(pod)) AS pod,  MAX(vat_code) AS vatcode,  COALESCE(SUM(CAST(vat_aed AS numeric)),0) AS vataed,  COALESCE(SUM(CAST(vat_usd AS numeric)),0) AS vatusd,  MIN(container_id) AS container_id,   1 AS sl_no,  MIN(invpol) AS invpol,  MIN(invpod) AS invpod FROM vw_invoice_qty_desc_allrate vw INNER JOIN account_head_master ah  ON vw.sur_no = ah.acct_head_code WHERE vw.invoice_no = ? ";
	
	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION = "select * from HEADER_GENERAL_LEDGER_SIN(?,?,?,?,?,?,?,?,?,?,?,?,?,GET_PAYER_ACCOUNT(?),?,?,?,?,CAST(? AS numeric))";

	public static final String CHECK_BL_RELATED_WITH_PAYER_CODE = "select * from payer_master where bl_related='Y' AND PAYER_CODE = ?";

	public static final String INVOICE_BL_COUNT = "select count(other_bl) from singleinvoice_bl_dtl where invoice_no =?";

	public static final String SELECT_BBO_POL = "select string_agg(port_iso_code,'/') pol from ("
			+ "select  port_iso_code from invoice_con_dtl dtl inner join port_master pm on "
			+ "dtl.pol=pm.port_code  where invoice_no =? and pod='SOBBO' group by port_iso_code) t1";
	
	public static final String SELECT_HAP_POL = "select string_agg(port_iso_code,'/') pol from ("
			+ "select  port_iso_code from invoice_con_dtl dtl inner join port_master pm on "
			+ "dtl.pol=pm.port_code  where invoice_no =? group by port_iso_code) t1";

	public static final String SELECT_INV_BILL_NO = "select distinct unnest(array_append(string_to_array(other_bl, ','),bl_no::text)) bl_no,voyage  from singleinvoice_bl_dtl where invoice_no =?";

	public static final String SELECT_CREDIT_DAYS = "select credit_days creditDays from SINGLEINVOICE_HDR hdr inner join payer_master pm on hdr.agent=pm.acct_head_code where hdr.invoice_no=?";

	public static final String SELECT_OTHER_BLS = "select other_bl from singleinvoice_bl_dtl where invoice_no = ?";

	public static String GetInvoiceDtl = "select INVOICE_NO as invoiceno, TO_CHAR(invoice_dt,'DD-MM-YYYY') as InvoiceDate, "
			+ "company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "sh.CURRENCY,sh.EXCHANGE_RATE, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer))  customer "
			+ "from vbusiness_associate,SINGLEINVOICE_HDR SH where GET_PAYER_GEN_CODE(agent) = company_code and INVOICE_NO = ? ";

	public static String printInvoice2 = "select VOYAGE, vessel_name as vessel , bl_no as blno from SINGLEINVOICE_BL_DTL, vessel_master, voyage where vessel_code = vessel_id and voyage_id = voyage and INVOICE_NO = ?";
	
	public static String GetInvoicePrintReverse = "select  '' as voyageIdwithhdr,ah.ACCT_HEAD_NAME  as accountHead,AMOUNT as amountaed , " +
			" AMOUNT_USD  as amountusd , '' as surid, '' as pol, '' as pod " +
			" from singleinvoice_dtl s, account_head_master ah where ah.ACCT_HEAD_CODE = s.PARTICULARS and invoice_no = ? order by ah.ACCT_HEAD_CODE";

	public static String SELECT_CUSTOMER_INVOICE_DTL = "select  h.Invoice_no,bh.pol polId,pl.port_desc as polName,bh.fpod podId,pd.port_desc as podName,to_char(h.Invoice_dt,'YYYYMMDD') InvoiceDate, "
			+ "h.currency,h.Exchange_rate, h.Total,h.AmtTotal , e.emp_name as customerName, d.dept_name as deptName, e.email_id as email, ls.wo_no woNo, "
			+ "ib.voyage, ib.vessel, pl.port_iso_code as pol, pd.port_iso_code as pod, to_char(ls.sailing_dt,'YYYYMMDD') sailingdate, to_char(v.vessel_arrived_harbour,'YYYYMMDD') dischargeDate "
			+ "from SINGLEINVOICE_HDR h "
			+ "inner join employee_master e on e.emp_id = h.created_by "
			+ "inner join department_master d on d.dept_code = e.dept "
			+ "inner join singleinvoice_bl_dtl ib on ib.invoice_no = h.invoice_no "
			+ "inner join bill_of_lading_hdr bh on bh.bl_no = ib.bl_no "
			+ "inner join port_master pl on pl.port_code = bh.pol "
			+ "inner join port_master pd on pd.port_code = bh.fpod "
			+ "inner join loading_summary ls on ls.loading_id = bh.loading_no "
//			+ "inner join booking_request_detail brd on brd.book_dtl_id = ls.book_dtl_id "
			+ "left join vessel_arrival_hdr v on v.voyage_id = ib.voyage and v.to_port = bh.pol and v.port_sequence = ls.port_sequence "
			+ "where  h.invoice_no = ? limit 1";
			
	public static String SELECT_CONTAINER_DETAILS = "select * from invoice_slot_details(?) where 1=1";
	
	public static String getContainerCharges(boolean isDimco, boolean isOog,boolean isFlexi,Integer cntrType){
		String SELECT_CONTAINER_CHARGES = "select      sum(distinct rate) rate, 'FRT' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and  case when 14 = :containerTypeId  then container_id in(14,20)  when 57 = :containerTypeId  then container_id in(11) when 3 = :containerTypeId  then container_id in(2,3) else container_id = :containerTypeId end and sur_id  in ('SC0001','SC0003') group by container_id   ";//and container_id = :containerTypeId
		//		+ " UNION "
			//	+ " select container_id::text, sum(rate) rate, 'FRT' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and container_id = :containerTypeId and sur_id  in ('SC0001','SC0003') group by container_id ";
		
		if(isOog){
			SELECT_CONTAINER_CHARGES += " UNION "
					+ " select  rate*(select coalesce(slot_loss,'0')::numeric from slot_msg_dtl  where container_no  =:containerNo and slot_msg_dtl_id  =:slot_msg_dtl_id), 'OOG' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and container_id = (select container_type_id from container_type_master where container_type ='D20')  and sur_id = 'SC0006' ";
		}
		
		if(!isDimco){
			SELECT_CONTAINER_CHARGES += "UNION "
					+ " select  rate, 'BAF' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and (case when 14 = :containerTypeId then container_id in(14,20) when 3 = :containerTypeId  then container_id in(2,3) else container_id = :containerTypeId end) and sur_id = 'SC0011' "
					+ " union "
					+ " select  sum(distinct rate) as rate, 'WRS' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and "  
					+ " (case when 11 = :containerTypeId then container_id in(11,55) when 14 = :containerTypeId then container_id in(14,20,56) when 3 = :containerTypeId  then container_id in(2,3)  else container_id=:containerTypeId end ) and sur_id ='SC0016'  group by container_id "
					+ " union "
					+ " select  sum(distinct rate) as rate, 'FHC' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and "  
					+ " (case when 11 = :containerTypeId then container_id in(11,55) when 14 = :containerTypeId then container_id in(14,20,56) when 3 = :containerTypeId  then container_id in(2,3)  else container_id=:containerTypeId end ) and sur_id ='SC0037'  group by container_id "
					+ " union "
					+ " select   sum(distinct rate) as rate, 'CGS' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and "  
					+ " (case when 11 = :containerTypeId then container_id in(11,55) when 14 = :containerTypeId then container_id in(14,20,56) when 3 = :containerTypeId  then container_id in(2,3)  else container_id=:containerTypeId end ) and sur_id ='SC0054' group by container_id " 
					+ " union "
					+ " select   sum(distinct rate) as rate, 'ECR' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and "  
					+ " (case when 11 = :containerTypeId then container_id in(11,55) when 14 = :containerTypeId then container_id in(14,20,56) when 3 = :containerTypeId  then container_id in(2,3)  else container_id=:containerTypeId end ) and sur_id ='SC0071' group by container_id "; 
			if(isOog && (cntrType==43 || cntrType==52) ){
				/////checked for oog20 and oog40 type to pick slot loss as others for ECRS alone////
				SELECT_CONTAINER_CHARGES += " UNION (with a as (select container_id::text, sum(distinct rate) as rate, 'OTH' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and  (case when 11 = :containerTypeId then container_id in(11,55) when 14 = :containerTypeId then container_id in(14,20,56)  else container_id=:containerTypeId end )  and sur_id not in ('SC0001','SC0002','SC0003','SC0006','SC0011','SC0016','SC0025','SC0054','SC0071','SC0037') group by container_id " 
						+ " 	union  "
						+ " select container_id::text, min(rate)*(select  null_or_empty((case when (slot_loss ~'^[0-9\\.]+$')=true then slot_loss::numeric::integer else (select case when (oog_slot_loss::numeric::integer-oog20)<0 then 0 else oog_slot_loss::numeric::integer-oog20 end from loading_summary  where loading_id= ( get_loading ((select bl_no from singleinvoice_bl_dtl  where invoice_no =:invoiceNo )::text) ) ) end),0) from slot_msg_dtl "
						+ "  where slot_msg_dtl_id  =:slot_msg_dtl_id) as rate, 'OTH' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and   container_id=43   and sur_id   in ('SC0054') group by container_id " 
						+ " ) select sum(distinct rate),curtype from a group by curtype,container_id ) ";
			}if(isFlexi &&(cntrType==11 || cntrType==14) ){
				SELECT_CONTAINER_CHARGES += " UNION select   sum(distinct rate) as rate, 'OTH' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and  (case when 11 = :containerTypeId then container_id in(11,55) when 14 = :containerTypeId then container_id in(14,20,56)  else container_id=14 end )  and sur_id not in ('SC0006','SC0001','SC0003','SC0011','SC0002','SC0025','SC0032','SC0016','SC0054','SC0071','SC0037') group by container_id " 
						+ " 	union "
						+ " 	select   sum(distinct rate) as rate, 'OTH' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and  (case when 11 = :containerTypeId then container_id in(11,55) when 14 = :containerTypeId then container_id in(14,20,56)  else container_id=14 end ) and sur_id  in ( 'SC0032' ) group by container_id ";
			}else{
				SELECT_CONTAINER_CHARGES += " UNION select   sum(distinct rate) as rate, 'OTH' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and "  
						+ " (case when 11 = :containerTypeId then container_id in(11,55) when 14 = :containerTypeId then container_id in(14,20,56) when 3 = :containerTypeId  then container_id in(2,3)  else container_id=:containerTypeId end ) " 
						+ " and sur_id not in ('SC0006','SC0001','SC0003','SC0011','SC0002','SC0025','SC0032','SC0016','SC0054','SC0071','SC0037') group by container_id ";
			}
						
		}else{
			SELECT_CONTAINER_CHARGES += "UNION "
					+ " select   rate, 'DGS' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and (case when 14 = :containerTypeId then container_id in(14,20) else container_id=:containerTypeId end) and sur_id in ('SC0002' ) "
			   		+ " UNION "
					+ " select  rate, 'BAF' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and container_id = :containerTypeId and sur_id = 'SC0011' "
					+ " union "
					+ " select  sum(distinct rate) as rate, 'OTH' as curType from invoice_con_dtl where  invoice_no =:invoiceNo and container_id = :containerTypeId and sur_id not in ('SC0006','SC0001','SC0003','SC0011','SC0002','SC0014')  group by container_id ";
		}
		
	
		return SELECT_CONTAINER_CHARGES;
	}
	
	
	public static final String getPayerCountry = " select payer_country_id from payer_master inner join singleinvoice_hdr on ACCT_HEAD_CODE=AGENT  and invoice_no= ? ";
	
	public final static String getGST = "select particulars from singleinvoice_dtl where invoice_no = ? and particulars='10090011'";
	
	public final static String getTax = "select particulars, amount, amount_usd from singleinvoice_dtl where invoice_no = ? and particulars in ('10090011','10090020','20020011','20020021','20020022','10090022','10090023','10090024','10090025','10090026','10090027','10090028','20020023','20020024','20020025','20020026')";

	public final static String SELECT_MLO_OF_INVOICE = "select mlo_short_name from mlo_master where mlo_code  in(select mlo from bill_of_lading_hdr where bl_no in(select bl_no from singleinvoice_bl_dtl where invoice_no  =?))";
	
	public final static String GET_SPECIAL_OF_LOADING = "select special from loading_summary where loading_id  in(select loading_no from bill_of_lading_hdr  where bl_no  in(select bl_no from singleinvoice_bl_dtl where invoice_no=?))";
	
	//print preview 
	
	public static final String GENERATE_INVOICE_PREVIEW_NO = "select ? || lpad( (coalesce(max( substring(invoice_no, 6)::int),0)+1)::text,5,'0') invoice_no from singleinvoice_hdr_draft "
			+ "where invoice_no like ?";
	
	public static final String GENERATE_INVOICE_PREVIEW_NO_SINGAPORE = "select ? || lpad( (coalesce(max( substring(ref_no, 5)::int),0)+1)::text,7,'0') ref_no from singleinvoice_hdr_draft "
			+ "where ref_no like ?";
	
	public static final String GENERATE_INVOICE_PREVIEW_NO_MALAYSIA = "select ? || lpad( (coalesce(max( substring(ref_no, 5)::int),0)+1)::text,7,'0') ref_no from singleinvoice_hdr_draft "
			+ "where ref_no like ?";
	
	public static final String IndiadubaiRelatedpayerPreview = "select PAYMENT_COUNTRY from singleinvoice_bl_dtl_draft where invoice_no= ? ";
	
	public static final String getPayerPaymentCenterPreview = " select PAYMENT_CENTER_COUNTRY as PAYMENT_COUNTRY from payer_master inner join singleinvoice_hdr_draft on ACCT_HEAD_CODE=AGENT  and invoice_no= ? ";


	public static String GetInvoiceAddresListPreview = "select  invoiceno,referenceNo, InvoiceDate,slInvLocation,get_company_master_name(slInvLocation) companyName,company_name as officeName,ADDRESS1,ADDRESS2,faxno,officeTelephone,CURRENCY,EXCHANGE_RATE,TOTAL,AMTTOTAL,agent,customer,emp_name as invCreatedUser,customerId,taxNo "
			+ " from (select INVOICE_NO as invoiceno,ref_no as referenceNo,TO_CHAR(invoice_dt,'DD-MM-YYYY') as InvoiceDate,si_company_code as slInvLocation, "
			+ "company_name, ADDRESS1, ADDRESS2, FAX_NO as faxno,OFFICE_TELEPHONE as officeTelephone, "
			+ "sh.CURRENCY,sh.EXCHANGE_RATE, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent,case when find_Cosco_loading(INVOICE_NO) >0 then GET_COMPANY_NAME(GET_CUST_GEN_CODE('CTEH0001')) else GET_COMPANY_NAME(GET_CUST_GEN_CODE(customer)) end  customer,vbusiness_associate.company_code,e.emp_name,customer as customerId,coalesce(vbusiness_associate.tax_no,' - ') as taxNo "
			+ "from vbusiness_associate,SINGLEINVOICE_HDR_DRAFT SH, employee_master e where e.emp_id = SH.created_by ) temp where agent = company_code and invoiceno = ? ";

	public static final String getPayerCountryPreview = " select payer_country_id from payer_master inner join singleinvoice_hdr_draft on ACCT_HEAD_CODE=AGENT  and invoice_no= ? ";

	public static String printInvoicePreview = "select bldtl.VOYAGE, vessel_name as vessel, sector_id as sectorCode, bldtl.bl_no as blno, wo_no as woNo, (case when bl.fpod is not null then bl.fpod else bl.pod end) as podChk "
			+ "from SINGLEINVOICE_BL_DTL_DRAFT bldtl, vessel_master vm, "
			+ "voyage, Bill_Of_Lading_Hdr bl, loading_summary ls "
			+ "where vm.vessel_code = voyage.vessel_id and voyage.voyage_id = bldtl.voyage and bl.bl_no = bldtl.bl_no and bl.loading_no = ls.loading_id "
			+ "and INVOICE_NO = ? order by ls.port_sequence limit 1";
	
	public static String getCompanyAddresPreview = "select LOCATION as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "
			+ "  fax_no as footerfaxno,email as footermail ,c.COMPANY_CODE as locationId, SUBSTR(INVOICE_NO, 0, 4)  as invoiceId "
			+ " from singleinvoice_HDR_DRAFT g, company_master c where  g.sI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO=? ";
	
	
	public static final String SELECT_ALL_IN_RATE_PREVIEW =
		    "SELECT " +
		    "    CASE " +
		    "        WHEN NULLIF(hdr.all_in_rate::text, 'false') IS NOT NULL THEN 'Y' " +
		    "        WHEN NULLIF(q.all_in_rate, 'N') IS NOT NULL THEN 'Y' " +
		    "        ELSE 'N' " +
		    "    END AS all_in_rate " +
		    "FROM singleinvoice_hdr_draft hdr " +
		    "LEFT JOIN quotation q " +
		    "    ON hdr.quotation_no = q.quotation_no " +
		    "WHERE hdr.invoice_no = ?";
	
	
	//public static final String SELECT_ALL_IN_RATE_PREVIEW = "select q.all_in_rate from singleinvoice_hdr_draft hdr inner join quotation q on hdr.quotation_no=q.quotation_no     where invoice_no = ?";

	public static final String INVOICE_BL_COUNT_PREVIEW = "select count(other_bl) from singleinvoice_bl_dtl_draft where invoice_no =?";
	
	public final static String SELECT_MLO_OF_INVOICE_PREVIEW = "select mlo_short_name from mlo_master where mlo_code  in(select mlo from bill_of_lading_hdr where bl_no in(select bl_no from singleinvoice_bl_dtl_draft where invoice_no  =?))";

	public final static String GET_SPECIAL_OF_LOADING_PREVIEW = "select special from loading_summary where loading_id  in(select loading_no from bill_of_lading_hdr  where bl_no  in(select bl_no from singleinvoice_bl_dtl_draft where invoice_no=?))";

	
	public static final String SELECT_BBO_POL_PREVIEW = "select string_agg(port_iso_code,'/') pol from ("
			+ "select  port_iso_code from invoice_con_dtl_draft dtl inner join port_master pm on "
			+ "dtl.pol=pm.port_code  where invoice_no =? and pod='SOBBO' group by port_iso_code) t1";
	
	public static final String SELECT_HAP_POL_PREVIEW = "select string_agg(port_iso_code,'/') pol from ("
			+ "select  port_iso_code from invoice_con_dtl_draft dtl inner join port_master pm on "
			+ "dtl.pol=pm.port_code  where invoice_no =? group by port_iso_code) t1";
	
	public static final String SELECT_CREDIT_DAYS_PREVIEW = "select credit_days creditDays from SINGLEINVOICE_HDR_DRAFT hdr inner join payer_master pm on hdr.agent=pm.acct_head_code where hdr.invoice_no=?";

	public static final String SELECT_INV_BILL_NO_PREVIEW = "select distinct unnest(array_append(string_to_array(other_bl, ','),bl_no::text)) bl_no from singleinvoice_bl_dtl_draft where invoice_no =?";

	public static String GetInvoicePrintListPreview = "select  subtitle1 as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(vat_aed,0) as vataed,coalesce(vat_usd,0) as vatusd from vw_invoice_preview_qty_desc where invoice_no = ? order by sl_no,sur_id, description, sur_desc";

	public static String GetInvoicePrintListLumpSumPreview = "select  subtitle as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod from vw_invoice_preview_qty_lsum where invoice_no = ? order by sur_id, description, sur_desc";

	public static String GetInvoicePrintListLumpSum_BRKBLKPreview = "select  subtitle as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod from vw_invoice_preview_qty_lsum_breakbulk where invoice_no = ? order by sur_id, description, sur_desc";

	public static final String GetInvoicePrintListForAllRatePreview = "select service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,	 "
			+ "	1 as sl_no from (select service_type,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,container_id,(((qty::text || '  X  '::text) 		 "
	+ "	 ||description::text) || ' @ USD '::text) prefix, 		 rate::numeric::character varying(5)::text AS postfix, 		 "
	 	+ "	 cast(local as numeric) as amountaed ,cast(usd as numeric)  as amountusd , 		 GET_PORT_ISO(POL) as pol,	 "
	 	+ "	  GET_PORT_ISO(POD) as pod, vat_code as vatcode,case when cast(vat_aed as numeric) > 0 then round(coalesce((cast(local as numeric) * 5) /100,0),2) else coalesce(cast(vat_aed as numeric),0) end as vataed , case when cast(vat_usd as numeric) > 0 then round(coalesce((cast(usd as numeric) * 5) /100,0),2) else coalesce(cast(vat_usd as numeric),0) end   as vatusd 	 "
			+ "		 from (select vw.*,case when service_type = 'Freight Service' then 'OF' else 'THC' end as service_type from vw_invoice_preview_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code where vw.sur_no not in('40010015','40000024')) aa where invoice_no = ? and aa.service_type = 'OF' ) t1 "
			+ "	union "
			+ "	select service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,2 as sl_no from (select service_type,'THC' as accountHead,container_id,(((qty::text || '  X  '::text) 		 ||description::text) || ' @ USD '::text) prefix, 		 "
			+ "sum(rate::numeric)::character varying(5)::text AS postfix, 		 sum(cast(local as numeric)) as amountaed , sum(cast(usd as numeric))  as amountusd , 		 GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(sum(cast(vat_aed as numeric)),0) as vataed , coalesce(sum(cast(vat_usd as numeric)),0)  as vatusd 		"
			+ " from (select vw.*,case when service_type = 'Freight Service' then 'OF' else 'THC' end as service_type from vw_invoice_preview_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code where vw.sur_no not in('40010015','40000024')) aa where invoice_no = ? and aa.service_type = 'THC' group by pol,pod,description,container_id,prefix,vat_code,service_type,accountHead) t1 "
			+ " union "
			+ "select service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,3 as sl_no from (select service_type,'PHC AT UMMQASR' as accountHead,container_id,(((qty::text || '  X  '::text) 		 ||description::text) || ' @ USD '::text) prefix, 		 sum(rate::numeric)::character varying(5)::text AS postfix, 		"
			+ " sum(cast(local as numeric)) as amountaed , sum(cast(usd as numeric))  as amountusd , 		 GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(sum(cast(vat_aed as numeric)),0) as vataed , coalesce(sum(cast(vat_usd as numeric)),0)  as vatusd 		 from (select vw.*, 'PHC'::text as service_type from vw_invoice_preview_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code "
			+ " where vw.sur_no in('40010015')) aa where invoice_no = ? and aa.service_type != 'OF' group by pol,pod,description,container_id,prefix,vat_code,service_type,accountHead) t1  "
			+ "union "
			+ "select service_type,accountHead,(prefix || postfix) voyageIdwithhdr,amountaed,amountusd,pol,pod,vatcode,vataed,vatusd,container_id,4 as sl_no from (select service_type,'EMPTY MONITORING FEE' as accountHead,container_id,(((qty::text || '  X  '::text) 		 ||description::text) || ' @ USD '::text) prefix, 		 sum(rate::numeric)::character varying(5)::text AS postfix, 		 sum(cast(local as numeric)) as amountaed , sum(cast(usd as numeric))  as amountusd , 		"
			+ " GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(sum(cast(vat_aed as numeric)),0) as vataed , coalesce(sum(cast(vat_usd as numeric)),0)  as vatusd 		 from (select vw.*, 'MT CONTAINER MONITORING FEE'::text as service_type from vw_invoice_preview_qty_desc_allrate vw inner join account_head_master ah on vw.sur_no = ah.acct_head_code where vw.sur_no in('40000024')) aa where invoice_no = ? and aa.service_type!= 'OF' "
			+ "group by pol,pod,description,container_id,prefix,vat_code,service_type,accountHead) t1 order by sl_no,service_type ,container_id,amountusd desc";
	
	public final static String GET_ref_count = "select count(ref_no) from singleinvoice_hdr where invoice_no =? and ref_no is not null and ref_no !=''";

	public final static String getPayerPaymentCountry = "select case when payer_country_id='C0003' then 'Y' else 'F' end singPayerCntry From payer_master where  acct_head_code in(select agent from singleinvoice_hdr  where invoice_no  =?)";
	
	public final static String get_dynamic_headers = "select (select string_agg( '\"'||sname,'\" numeric ,') || '\" numeric' as sndqry from( select distinct sur_id||'-'||res.container_type_id code ,(select sur_short_name from surcharge_master where sur_code= sur_id)||'-'||(select description from container_type_master ct where ct.container_type_id = res.container_type_id) as sname "
			+ " from (select * from of_invoice_dtl_rp(?,'','','') where qty!=0 and rate!=0 )res "
			+ " order by sur_id||'-'||res.container_type_id)t)";
	
	public final static String get_sch_leg = " select case when null_or_empty(leg_dec) or leg_dec='0' then ''::text else substring(leg_dec,1,1) end  from voyage_port  where (voyage_id ,from_port_id,port_sequence::text ) in (select voyage_id,pol,port_sequence    from loading_summary where  loading_id  =(select loading_no from bill_of_lading_hdr where bl_no  =(select bl_no from singleinvoice_bl_dtl where invoice_no  =? ) ) )"; 

	public final static String get_pol_pod_fpod = " select pol,pod,fpod from bill_of_lading_hdr bolh where bolh.bl_no=? "; 

	public final static String get_loading_id = " select bolh.loading_no from bill_of_lading_hdr bolh where bolh.bl_no=? "; 

	public final static String get_ts_vessel = " select vesselname from get_ts_vessel_voyage(?) "; 

	public final static String get_ts_voyage = " select voyageno from get_ts_vessel_voyage(?) "; 
	
	public static String getlist ="with port as("
			+ " select distinct invoice_no,pol,pod from invoice_con_dtl"
			+ " )"
			+ " select concat('D-',sh.invoice_no) as invoice_no,to_char(sh.invoice_dt,'dd-mm-yyyy') invoice_dt,customer,"
			+ " 'OCEAN FREIGHT' as subject,sd.bl_no as blNo,'SAFEEN FEEDER COMPANY-SOLE PROPRIETORSHIP LLC' as line,'INR' as currency,"
			+ " 1.00 as exchange_rate,split_part(sd.voyage,'-',2) as voyage,total as bc_amount,total as tc_amount,"
			+ " sd.vessel as vessel,vm.vessel_name vesselname,pol,pod,mm.mlo_name as customer_name,"
			+ " case when pol='INVTZ' then 'C0025' else 'C0023' end as company_code,false as skip_irn,"
			+ " (select to_char(sailing_dt,'dd-mm-yyyy')  from loading_summary where loading_id = "
			+ " (select loading_no from bill_of_lading_hdr where bl_no=sd.bl_no)) sailing_date,"
			+ " sh.invoice_no as safeen_invoice_reference_no"
			+ " from singleinvoice_hdr sh"
			+ " left join singleinvoice_bl_dtl sd on sh.invoice_no=sd.invoice_no"
			+ " left join port  on sh.invoice_no=port.invoice_no"
			+ " left join mlo_master mm on sh.customer=mm.acct_head_code"
			+ " left join country_master cm on mm.mlo_country_id=cm.country_id"
			+ " left join vessel_master vm on vm.vessel_code =sd.vessel  "
			+ " where agent in ('PSIM0001') "
			+ " and sh.invoice_dt::date >= CURRENT_DATE - INTERVAL '20 days' "
			+ " and null_or_empty(customer)=false ";

	public static String getlist1 ="with charge as( "
			+ "  select sur_code,sur_desc from surcharge_master "
			+ " ),con_type as( "
			+ "  select container_type_id,right(container_type,2) as type from container_type_master "
			+ " )"
			+ " select concat('D-',sh.invoice_no) as invoice_no,row_number() OVER (ORDER BY ic.invoice_no)::int  as sl_no,"
			+ " ic.pol as dtlpol,ic.pod as dtlpod,sm.sur_desc as chargeType,"
			+ " case when type='20' then qty else 0 end  as twentyVol,case when type='40'  or type='45' then qty else 0 end  as fourtyVol,"
			+ " case when type='20' then rate else 0 end twentyRate,case when type='40' or type='45' then rate else 0 end fourtyRate,"
			+ " '996521' as sacCode,sm.sur_desc as particulars,'USD' as currencyDtl,sh.invoice_no as safeen_invoice_reference_no,"
			+ " to_char(sh.invoice_dt,'dd-mm-yyyy') invoice_dt,"
			+ " (select billing_terms from loading_summary where loading_id = (select loading_no from bill_of_lading_hdr where bl_no=sd.bl_no)) billingterms,"
			+ " (select special from loading_summary where loading_id = (select loading_no from bill_of_lading_hdr where bl_no=sd.bl_no)) special,"
			+ " (select case when null_or_empty(q.container_type,'') ='BREAKBULK' then true else false end isBreakBulk "
			+ " from quotation q join singleinvoice_hdr sih using(quotation_no) where sih.invoice_no =sh.invoice_no) as isBreakBulk "
			+ " from invoice_con_dtl ic "
			+ " left  join charge sm on ic.sur_id=sm.sur_code "
			+ " left join con_type on ic.container_id=container_type_id "
			+ " left join singleinvoice_hdr sh on ic.invoice_no=sh.invoice_no "
			+ " left join singleinvoice_bl_dtl sd on sh.invoice_no=sd.invoice_no"
			+ " where agent in ('PSIM0001') and sh.invoice_dt::date >= CURRENT_DATE - INTERVAL '20 days' ";
	
//	public static String getContainerList ="select row_number() OVER (ORDER BY sm.status,sm.container_no)::bigint  as sl_no,concat('D-',sm.status) as invoice_no,"
//			+ "		     sm.contr_type as type,sm.container_no,sm.weight,sm.status as safeen_invoice_reference_no "
//			+ "			 from slot_msg_dtl sm "
//			+ "			 left join singleinvoice_hdr sh on sm.status=sh.invoice_no "
//			+ "			 where agent in ('PSIM0001') and sh.invoice_dt::date > CURRENT_DATE - INTERVAL '120 days' ";
	
	public static String getContainerList ="select row_number() OVER (ORDER BY sm.status,sm.container_no)::bigint  as sl_no,concat('D-',sm.status) as invoice_no,"
			+ " sm.contr_type as type,sm.container_no,sm.weight,mlo_code,mlo_shrt_name,smh.vessel_id,smh.voyage_no,sm.pol,sm.pod,sm.fpod,sm.slot_size,sm.slot_loss,sm.status as safeen_invoice_reference_no "
			+ " from slot_msg_dtl sm "
			+ " left join slot_msg_hdr smh on smh.slot_msg_id =sm.slot_msg_id "
			+ " left join singleinvoice_hdr sh on sm.status=sh.invoice_no "
			+ " where agent in ('PSIM0001') and sh.invoice_dt::date >= CURRENT_DATE - INTERVAL '20 days' ";
	
	public static String getPrintBL =" select BILL_OF_LADING_HDR.BL_NO as billNo,sh.invoice_no invoiceno,to_char(l.SAILING_DT,'dd/mm/yyyy')  as sailDate,mlo.mlo_name as mlo,     "
			+ "to_char(BILL_OF_LADING_HDR.BL_DATE,'dd/mm/yyyy') as billDate,shippermlo.mlo_name as mloName,         "
			+ "BILL_OF_LADING_HDR.LOADING_NO as loading,shippermlo.mlo_name as shipper,BILL_OF_LADING_HDR.shipper as shipperCode,    "
			+ "BILL_OF_LADING_HDR.CONSIGNEE as consignee,BILL_OF_LADING_HDR.notify_party as notify,vom.sector_id as service,   "
			+ "v.vessel_name as vessel,BILL_OF_LADING_HDR.voyage,BILL_OF_LADING_HDR.pol as pol,BILL_OF_LADING_HDR.pod as pod,   "
			+ "BILL_OF_LADING_HDR.place_of_delivery as place,BILL_OF_LADING_HDR.No_OF_BL as nobillofladding,       "
			+ "BILL_OF_LADING_HDR.marks as marksandnumbers, BILL_OF_LADING_HDR.NO_OF_PKGS as noofpackers,   "
			+ "BILL_OF_LADING_HDR.DESCRIPTION_OF_GOODS as descofgoods,round(BILL_OF_LADING_HDR.gross_weight::numeric,3) as grossweight,    "
			+ "mlo.mlo_name as mloName , (case when (consignee_address is not null AND consignee_address <> '') then ( ' '||consignee_address) else '' end)||  (case when consignee_tele_num is not null AND consignee_tele_num <> ''  then (' TEL: '||consignee_tele_num) else '' end)||   (case when consignee_area is not null  AND consignee_area  <> '' then (' AREA: '||  consignee_area) else '' end)   as consigneeAddr ,   "
			+ "shippermlo.MLO_NAME as mloName ,(case when (shippermlo.MLO_ADDRESS is not null and shippermlo.MLO_ADDRESS  <> '')  then (' '||shippermlo.MLO_ADDRESS) else '' end)||  (case when shippermlo.MLO_OFF_TEL_NUM is not null AND  shippermlo.MLO_OFF_TEL_NUM <> '' then (' TEL: '||shippermlo.MLO_OFF_TEL_NUM ) else '' end)||   (case when shippermlo.MLO_FAX_NUM is not null AND shippermlo.MLO_FAX_NUM <> '' then (' FAX : '||  shippermlo.MLO_FAX_NUM ) else '' end)    as shipper1 ,      "
			+ "consigneemlo.MLO_NAME as mloName ,(case when (consigneemlo.MLO_ADDRESS is not null and consigneemlo.MLO_ADDRESS  <> '' ) then (' '||consigneemlo.MLO_ADDRESS) else '' end)||   (case when consigneemlo.MLO_OFF_TEL_NUM is not null AND consigneemlo.MLO_OFF_TEL_NUM  <> ''  then (' TEL: '|| consigneemlo.MLO_OFF_TEL_NUM) else '' end)||  (case when consigneemlo.MLO_FAX_NUM  is not null AND consigneemlo.MLO_FAX_NUM <> '' then (' FAX : '||  shippermlo.MLO_FAX_NUM ) else '' end)      as consigneeMloAddrDtl ,  "
			+ "BILL_OF_LADING_HDR.fpod fpod,     consignee_address,consignee_address1,consignee_country_id,consignee_area,consignee_tele_num,      "
			+ "consigneemlo.MLO_ADDRESS,consigneemlo.MLO_ADDRESS1,consigneemlo.MLO_country_id,consigneemlo.mlo_area, consigneemlo.MLO_OFF_TEL_NUM ,l.shipment shipment "
			+ "from   BILL_OF_LADING_HDR  "
			+ "left join singleinvoice_bl_dtl sd on BILL_OF_LADING_HDR.bl_no =sd.bl_no "
			+ "left  join singleinvoice_hdr sh on sh.invoice_no =sd.invoice_no "
			+ "inner join mlo_master shippermlo on BILL_OF_LADING_HDR.shipper=shippermlo.mlo_code    "
			+ "inner join vessel_master v on BILL_OF_LADING_HDR.ex_vessel = v.vessel_code    "
			+ "inner join voyage vom on vom.voyage_id = BILL_OF_LADING_HDR.voyage     "
			+ "inner join LOADING_SUMMARY l on trim(l.LOADING_ID) = trim(BILL_OF_LADING_HDR.LOADING_NO)    "
			+ "inner join  mlo_master mlo  on  BILL_OF_LADING_HDR.MLO = mlo.mlo_code    "
			+ "inner join  mlo_master consigneemlo  on  consigneemlo.MLO_short_name = BILL_OF_LADING_HDR.consignee   where agent in ('PSIM0001') "
			+ "and sh.invoice_dt::date >= CURRENT_DATE  - INTERVAL '20 days' and null_or_empty(customer)=false; ";
	
	public static String getCustomerList="select mlo_code gfscustomercode,mlo_name gfscustomername,acct_head_code gfsheadcode  from  mlo_master";

	public static String getContCount = "select empty20, empty40, empty45, laden20, laden40, laden45, "
		    + " flexi20, flexi40, imco20, imco40, oog20, oog40, totFlexi, totImco, totOog, " 
		    + " sum(empty20+empty40+empty45) as totEmpty, "
		    + " sum(laden20+laden40+laden45) as totLaden, "
		    + " sum(empty20+laden20) as tot20, "
		    + " sum(empty40+laden40) as tot40, "
		    + " sum(empty45+laden45) as tot45, "
		    + " sum((empty20+empty40+empty45) + (laden20+laden40+laden45)) as totalcount "
		    + " from (select "
		    + "  sum(m20) as empty20, sum(m40) as empty40, sum(m45) as empty45, "
		    + "  (sum(d20) + sum(r20) + sum(oog20) + sum(ri20) + sum(flexi_20) + sum(imco_20)) as laden20, "
		    + "  (sum(d40) + sum(r40) + sum(oog40) + sum(ri40) + sum(flexi_40) + sum(imco_40)) as laden40, "
		    + "  (sum(d45) + sum(di45)) as laden45, "
		    + "  sum(flexi_20) as flexi20, sum(flexi_40) as flexi40, " // For Flexi row
		    + "  (sum(imco_20) + sum(ri20)) as imco20, (sum(imco_40) + sum(ri40)) as imco40, " // For IMCO row
		    + "  sum(oog20) as oog20, sum(oog40) as oog40, " // For OOG row
		    + "  (sum(flexi_20) + sum(flexi_40)) as totFlexi, "
		    + "  (sum(imco_20) + sum(imco_40) + sum(ri20) + sum(ri40)) as totImco, "
		    + "  (sum(oog20) + sum(oog40)) as totOog "
		    + " from loading_summary "
		    + " where loading_id in (select loading_no from bill_of_lading_hdr where bl_no = ?)) a "
		    + " group by empty20, empty40, empty45, laden20, laden40, laden45, flexi20, flexi40, imco20, imco40, oog20, oog40, totFlexi, totImco, totOog";

}
