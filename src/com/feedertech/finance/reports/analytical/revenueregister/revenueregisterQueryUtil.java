package com.feedertech.finance.reports.analytical.revenueregister;

public class revenueregisterQueryUtil {

	public static final String GET_REVENUE_REGISTER_LISTs = " SELECT invoice_no,QUOTATION_NO,INVOICE_DT,sum(TC_AMOUNT) TC_AMOUNT ,"
			+ " sum(BC_AMOUNT) BC_AMOUNT, payer, MLO_code,sailing_dt, Month,voyage,pol,pod,fpod,SI_COMPANY_CODE, ACCTCODE ,created_by"
			+ " FROM  VW_REVENUE group by invoice_no,QUOTATION_NO,INVOICE_DT,payer, MLO_code,sailing_dt, Month, voyage,pol,pod,fpod,"
			+ " SI_COMPANY_CODE, ACCTCODE ,created_by";
	
	public static final String payerList  =	"select payer_code as id,payer_code||'-'||payer_name  as text from PAYER_MASTER ORDER BY payer_name";
	
	public static final String customerList  =	"select mlo_code as id,mlo_short_name||'-'||mlo_name  as text from MLO_MASTER ORDER BY mlo_name";

	public static final String GET_REVENUE_REGISTER_LIST = 
			" select v.bl_no bl_no, v.INVOICE_NO ,v.QUOTATION_NO ,TO_CHAR(to_date(v.INVOICE_DT,'dd-mon-yyyy') ,'dd mon YYYY') as INVOICE_DT ,TO_CHAR(to_date(v.INVOICE_DT,'dd-mon-yyyy') ,'Mon-yyyy') as INVOICE_MONTH,v.PAYER ,pmz.payer_short_name as payershortName ,pmz.payer_code as payerCode,acct_head_name accountname ,c.MLO_code mlocode, "+
			" pm.port_iso_code as portisocode, pmd.port_iso_code as podisocode, pay.payment_country paymentCenter, "+
			"  cmm.country_name  as paymentCenters , cmm.country_name countryName, "+
			" pmz.PAYER_NAME payerName,v.CUSTOMER ,vye.ACTIVITY_CODE  , act.ACTIVITY_SHORT activityShortName,"+
			" c.CATEGORY category,c.MLO_CATEGORY mloCategory,c.TYPE_OF_CUST creditCategory ,to_char(v.SAILING_DT :: date,'dd/mm/yyyy') as  sailingDate,c.COMPANY_TYPE  "+
			" as customertype ,c.mlo_name as mloName , c.MLO_SHORT_NAME customerShortName , vye.VESSEL_ID vesselId,vye.SECTOR_ID sectorId,"+
			" cm.COMPANY_NAME companyName,           v.VOYAGE ,v.POL ,v.POD  ,v.FPOD ,v.COMPANY_ID  ,v.CREATED_BY,"+
			" sum(v.TC_AMOUNT)TC_AMOUNT,sum(v.BC_AMOUNT)BC_AMOUNT,v.MONTH  ,           sum(v.OF_USD) OF_USD  ,    "+
			" sum(v.IMCO_USD) IMCO_USD ,           sum(v.OOG_USD) OOG_USD,sum(v.CR_USD) rcr,sum(v.CBR_USD) CBR_USD,   "+
			" sum(v.OTHERS_USD) OTHERS_USD,c.mlo_short_name mloShortName,v.teus,v.special,v.currency,v.exchange_rate as exchangerate, v.ref_no  from VW_REVENUE v       "+
			" left  join MLO_MASTER c on v.customer=c.ACCT_HEAD_CODE "+
			" left join COMPANY_MASTER cm on v.COMPANY_ID= cm.COMPANY_CODE   "  +  
			" left join VOYAGE vye on v.VOYAGE = vye.VOYAGE_ID "+
			" left join PAYER_MASTER pmz on v.PAYER= pmz.ACCT_HEAD_CODE   "+
			" left join ACTIVITY_MASTER act on act.ACTIVITY_CODE = vye.ACTIVITY_CODE    "+
			" left join PORT_MASTER pm on pm.PORT_CODE =  v.POL        "+
			" left join payment_master pay on pay.payment_code=pmz.payment_center_country "+
			" left join country_master cmm  on pmz.payer_country_id = cmm.country_id   "+
			" left join PORT_MASTER pmd on pmd.PORT_CODE =  v.POD   "+
			"  where v.INVOICE_NO is not null ";
	
	public static final String getPortIsoCode = "select distinct port_iso_code portIsoCode from port_master";

}
/*
 * select V.INVOICE_NO grp_invoice_no,V.INVOICE_DT grp_invoice_dt ,V.VOYAGE_CODE
 * voyage,v.pol pol, a.AGING aging, V.POD pod,V.SAILING_DT
 * sailingDt,V.GI_COMPANY_CODE, V.MLO ,V.CUSTOMER mloname , vye.SECTOR_ID
 * servicename, V.BALANCE_USD balance_usd,V.BALANCE balance, MLO_NAME payer,
 * MLO_CITY mloCity, COUNTRY_NAME country from VW_AR_REGISTER V left outer join
 * MLO_MASTER M on CUSTOMER = MLO_CODE left outer join COUNTRY_MASTER on
 * COUNTRY_ID = MLO_COUNTRY_ID join VOYAGE vye on V.VOYAGE_CODE = vye.VOYAGE_ID
 * join AR_REG a on V.INVOICE_NO = a.GRP_INVOICE_NO; }
 */
