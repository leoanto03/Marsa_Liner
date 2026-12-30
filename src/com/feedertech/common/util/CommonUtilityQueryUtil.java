package com.feedertech.common.util;

import com.feedertech.common.model.CommonUtilityBean;

public class CommonUtilityQueryUtil {

	public static String MLO_MASTER = "SELECT MLO_NAME,MLO_SHORT_NAME FROM " + "MLO_MASTER WHERE MLO_ACTIVE='Y' AND MLO_OR_PAYER = 'MLO' ORDER BY MLO_SHORT_NAME";
	public static String PORT_LIST_ORIGIN_DEST = "select port_code as id , concat(port_name,'-',port_desc ) as text from port_master order by port_name asc ";
	public static final String commodity_list = "select commodityserial  as id,code as text from commodity  order by commodityserial";
	 
	public static String get_Customer = "select cust_code as id,cust_name as text from customer_master order by cust_name asc";

	public static String Get_RegionList = "select reg_code as id, concat(reg_code,'-',reg_name) as text from region  order by case when reg_code='FA' then 1 when reg_code='SEA' then 2 when reg_code='SA' then 3 when reg_code='ME' then 4 when reg_code='RS' then 5 when reg_code='EA' then 6 when reg_code='MED' then 7  end ";

	public static String Get_containerTypeList = "select container_type_id as id ,container_type as text  from container_type ";

	
	public static String gat_Quotation_specialList = "select id as id, special_name as text from quotation_category";

	public static final String GET_GATEWAY_PORT_LIST = " select * from gatewayport_dropdownlist()";

	public static String serviceIdandName = " SELECT sector_code,sector_name as sector_name,sec_company_code  FROM sector_master order by sector_name";

	public static String gat_serviceList = "select sector_code as id, concat(sector_code,'-',sector_name) as text from SECTOR_MASTER";
	
	
	
	public static String getTerritoryCodeList(String country) {
		
		String qry = "  select t.territory_code as text , t.territory_code as id, em.emp_name as salesPerson from territory t\r\n" + 
				"				left join employee_master em on em.emp_id =t.territory_person\r\n" + 
				"				 where country_code='"+country+"'  and is_active =true";
		return qry;
	}

	public static String GET_PORT_LIST = " SELECT port_code " + " FROM PORT_MASTER where PORT_STATUS = 'Y' order by port_code";
	
	public static final String GET_SHIPER_CONSIGNEE_LIST = "select * from get_ship_consig_list()";

	public static String gat_cargotype = "select commodity_id as id ,commodity as text from commodity where active = 'Y' ORDER BY commodity_id asc ";

	public static String GET_USER_PORT_LIST = " SELECT port_code " + " FROM PORT_MASTER where PORT_STATUS = 'Y' ";
	
	public static String GET_COMPANY ="select distinct company_code from company_master where active  ='Y' and (is_operation ='Y' and null_or_empty(is_operation)=false)  order by company_code";
	public static String get_Port_By_Agent(String userPortStr) {
		String port = "SELECT distinct portcode as id,csl_portcode||' - '||portname as text,portname FROM PORT_MASTER where isactive = 'Y' and portcode in ("
				+ userPortStr + ")  order by portname";
		return port;
	}
	
	public static String GET_customer_category_LIST = "select distinct const_code as id,const_desc as text from sys_const where const_grp ='CC' order by const_code ";

	
	public static String GET_YEAR_LIST = "select id,text from t_year_list ";
	public static String get_SHIPMENT = " select const_code as id ,const_code as text  from sys_const  where const_grp='QT' order by const_code";
	public static String get_currency = "select currency_code as id,concat(currency_code,' - ',currency_name) as text  from currency_master order by currency_code";
	public static String GET_PORT_LIST_PORT = "SELECT distinct portcode as id,csl_portcode||' - '||portname as text,portname FROM PORT_MASTER where isactive = 'Y' and  porttype = 'Port' order by portcode";
	public static final String GET_PORT_LIST_TRANS_HUB = "  SELECT distinct portcode as id,csl_portcode||' - '||portname as text from  port_master  where thub   = 'Yes' and porttype = 'Port' ";
	public static final String GET_POL_LIST_NEW_PORT = " SELECT distinct portcode as id,portcode||' - '||portname as text,portname FROM PORT_MASTER where isactive = 'Y' and porttype = 'Port'";
	public static final String GET_SALES_PERSON_LIST = "select distinct created_by as id , (select user_name from user_master where user_id = ratequotation_hdr.created_by limit 1 ) as text from ratequotation_hdr ";
	public static String GET_POL_LIST_NEW = " SELECT distinct portcode as id,csl_portcode||' - '||portname as text,portname FROM PORT_MASTER where isactive = 'Y' ";
	public static String get_charge = "select sur_code as id ,concat(sur_short_name,' - ',sur_name) as text  from surcharge_master order by sur_short_name";
	public static String get_charge_RRR_OF = "select * from get_surcharge_RRR_of() ";
	public static String get_charge_RRR = "select * from get_surcharge_RRR()";
	public static String get_con = "select container_type as id ,container_type as text  from m_container_type   order by container_type";
	public static String GET_CON_SIZE = "select distinct container_length as id ,container_length as  text from m_container_type order by container_length";
	public static String get_cust = "select cust_code as id,concat(cust_short_name,' - ',cust_name) as text  from customer_master where active ='T' order by cust_short_name";
	public static String get_cust_short_Name = "select cust_short_name as id,concat(cust_short_name,' - ',cust_name) as text  from customer_master where active ='T' order by cust_short_name";
	public static String get_cust_acct_head = "select * from get_customer_list";
	public static String get_vendor_acct_head = "select acct_head_code as id,(acct_head_code::text || ' - '::text) || agent_name::text AS text  from agent_master";
	public static String get_voyage = "select vessel_id as id,voyage_id as text  from voyage";
	public static String get_vessel = "select vesselcode as id , vesselname as text from tb_vessels order by vesselname";
	public static String get_agent = "select acct_head_code as id,agent_name as text from agent_master order by agent_name";
	public static String get_container = "select container_id as id,container_number as text  from  container  order by container_number";
	public static String gate_out = "select go_no as id,go_no as text from gate_out_hdr  ";
	public static String get_agentvendor = "select agent_code as id,concat(agent_shrt_name,'-',agent_name) as text from agent_master where agent_active ='Y' order by agent_shrt_name";
	public static String get_surcharge = "select sur_code as id, concat(sur_short_name,'-',sur_name)  as text from surcharge_master  where loc_chr_id='Y' order by sur_short_name";
	public static String get_stuff = "select stuff_type as id,concat (stuff_type, '-', description) as text from stuffing_type";
	public static String get_charge_EMPTY="	select sur_code as id ,concat(sur_short_name,' - ',sur_name) as text  from surcharge_master order by sur_name \n";

	public static final String GET_CUSTOMER_LIST1 = "select * from (select cust_code as id,(cust_short_name || '-' || cust_name) as text from customer_master  where active ='T' \r\n" + 
			"and case when null_or_empty(is_block::text) = true then 1 = 1 else is_block='f' end\r\n" + 
			"union select consigneecode as id,(consigneecode || '-' || consigname)  as text\r\n" + 
			"from vw_consignee where not null_or_empty(consigneecode) and not null_or_empty(consigname) and  case\r\n" + 
			"when null_or_empty(is_block::text) = true then 1 = 1 else is_block='f' end) t ";
	

	
	public static String get_Port_By_Emp = "SELECT distinct port_code as id,port_code||' - '||port_desc as text,port_name FROM PORT_MASTER  order by port_name";

	public static String get_commodity = "SELECT commodityserial AS id, commodity AS text FROM commodity ORDER BY commodityserial";


	public static String sGetPhcContainerList = "select CONTAINER_TYPE from phc_container_type order by CONTAINER_TYPE";

	public static String getSlot = " select mlo_code as id,mlo_short_name as text from mlo_master where slot_type='Y' order by mlo_short_name ";

	public static String getSubSlot = " select mlo_code as id,mlo_short_name as text from mlo_master where is_sub_slot='Y' order by mlo_short_name ";

	public static String sGetAccountHeadList = "SELECT ACCT_HEAD_CODE || ' - ' || ACCT_HEAD_NAME as ACCT_HEAD_NAME, ACCT_HEAD_CODE, ACCT_CURRENCY, coalesce(cast(ACCT_EXCHANGE_RATE as double precision),0) EXCHANGE_RATE from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' ORDER BY ACCT_HEAD_NAME ASC";

	public static final String sGetSubAccountList = " select ACCT_HEAD_CODE as id , ACCT_HEAD_CODE ||  ' - ' || Payer_name as text from payer_master where Payer_name is not null  union "
			+ " select ACCT_HEAD_CODE as id, ACCT_HEAD_CODE ||  ' - ' || vendor_name as text from VENDOR_MASTER where vendor_name is not null "
			+ " union SELECT ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||  ' - ' || MLO_NAME as text from mlo_master where MLO_CODE is not null and mlo_active = 'Y'";
	
	public static final String sGetSubAccountList_ALL = " select ACCT_HEAD_CODE as id , ACCT_HEAD_CODE ||  ' - ' || Payer_name as text from payer_master where Payer_name is not null  union "
			+ " select ACCT_HEAD_CODE as id, ACCT_HEAD_CODE ||  ' - ' || vendor_name as text from VENDOR_MASTER where vendor_name is not null "
			+ " union SELECT ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||  ' - ' || MLO_NAME as text from mlo_master where MLO_CODE is not null";

	public static String sGetAttributeList = " select ACCOUNT_CODE as accountCode,ATTRIBUTE_NAME as attributeName,is_mandatory as isMandatory from ACCOUNT_ATTRIBUTE_MAPPING where ACCOUNT_CODE=? ";

	public static String GET_EMPLOYEE_LIST = "select EMP_ID as id, EMP_NAME as text from EMPLOYEE_MASTER";

	public static String GET_PORT = "select PORT_CODE as id,PORT_NAME as text from PORT_MASTER where  PORT_STATUS = 'Y' order by PORT_CODE asc ";
	
	public static String GET_PORT_FOR_AGENCY_DEPT = "select PORT_CODE as id,PORT_NAME as text from PORT_MASTER where  PORT_STATUS = 'Y' and port_iso_code='AEJEA' order by PORT_CODE asc ";

	public static String GET_USER_PORT = "select PORT_CODE as id,PORT_NAME as text from PORT_MASTER where  PORT_STATUS = 'Y' ";

	public static String getPortISO_portList = " select   STRING_AGG(chr(39)||port_code ||chr(39),  ',' ORDER BY port_code) As id,port_iso_code as text from port_master where  PORT_STATUS = 'Y'  GROUP BY port_iso_code ORDER BY port_iso_code ";

	public static String GET_DEPARTMENT_LIST = "select DEPT_CODE as id,DEPT_NAME as text from DEPARTMENT_MASTER";

	public static String GET_AGENT_LIST = " select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||  ' - ' ||vendor_name as text from vendor_master WHERE vendor_type like '%A%' and vendor_active='Y' order by  vendor_name  ";

	public static String GET_AGENT_LIST_FOR_AGENT_LOGIN = "select ACCT_HEAD_CODE as id,VENDOR_NAME as text from vendor_master WHERE vendor_active = 'Y' AND ACCT_HEAD_CODE='VSIM0006' ";

	public static String GET_COUNTRY_LIST = "select COUNTRY_ID as id,COUNTRY_NAME as text from COUNTRY_MASTER";

	public static String GET_DESIGNATION_LIST = "select DESGN_CODE as id,DESGN_NAME as text from DESIGNATION_MASTER";

	public static String GET_CUSTOMER_LIST = "select MLO_CODE as id,mlo_short_name ||'-' ||MLO_NAME as text from MLO_MASTER  WHERE MLO_OR_PAYER = 'MLO' and mlo_active='Y'ORDER BY MLO_NAME ";

	public static String GET_QUOTATION_LIST = "select quotation_no as id,quotation_no as text from quotation";

	public static String GET_EXCHANGE_RATE = "select value from (select VALUE from (select VALUE,EX_DATE from EXCHANGE_RATE_TABLE where currency=? ORDER BY EX_DATE DESC) AS T1 limit 1)  t1 "
			+ "UNION ALL (select '1.0' from DUAL  WHERE NOT EXISTS (select VALUE from EXCHANGE_RATE_TABLE where currency=? ))";

	public static String GET_VOYAGE_LIST = "SELECT VOYAGE_ID id,VOYAGE_ID as text,VESSEL_ID as vesselCode FROM VOYAGE order by voyage_id asc";

	public static String GET_VESSEL_LIST = " select Vessel_code id,(Vessel_code || '-' || vessel_name) as text from vessel_master order by  vessel_name ASC ";
	
	public static final String GET_BARGE_VOYAGE_LIST = "select voyage_id as id,voyage_id as text from voyage_port vp where vp.from_port_id in('VNITC','VNCMT') group by voyage_id order by voyage_id ";
	
	public static String GET_VESSEL_LIST_CREDIT = ""
			+ "select Vessel_code id,(Vessel_code || '-' || vessel_name) as text from vessel_master "
			+ "union "
			+ "select vessel as id,vessel as text from safeen_phc_invoice_bl_dtl shphc inner join safeen_phc_invoice_hdr sph on sph.invoice_no=shphc.invoice_no "
			+ "			 order by  id ASC";


	public static String GET_SECTOR_LIST = " select sector_code id,(sector_code || '-' || sector_name) as text,sec_company_code as companycode from SECTOR_MASTER order by sector_name ";
	
	public static String GET_SECTOR_LIST_CREDIT =""
	+ "select sector_code id,(sector_code || '-' || sector_name) as text,sec_company_code as companycode from SECTOR_MASTER "
	+ "                             union "
	+ "select sector_id as id,(sector_id || '-' || sectorname) as text,'' as  companycode from safeen_voyage "
	+ "			order by id";

	public static String GET_SUPPLIER_LIST = " select b.VENDOR_CODE id,b.VENDOR_NAME as text from vendor_master b,Currency_master c "
			+ " where c.currency_code = b.VENDOR_CURR_CODE and vendor_active='Y' ORDER BY b.VENDOR_NAME ";

	public static String GET_COMPANY_LIST = "  select CU.COMPANY_CODE as id,CM.COMPANY_CODE || '-' || CM.SHORT_NAME as text,IS_PRIMARY as baseCompany "
			+ " from COMPANY_USER CU inner join COMPANY_MASTER CM on CM.COMPANY_CODE = CU.COMPANY_CODE " + " WHERE USER_ID=? ";

	public static String GET_OWNERS_COMPANY = "select company_code from owners_company";

	public static String sGetAccountSgList = " select ACCT_HEAD_CODE as id,ACCT_HEAD_NAME as text from ACCOUNT_HEAD_MASTER where SUBGROUP_ACCT_CODE =? ";

	public static String GET_SUBACCOUNT_TRADE_DEBTORS = "select ACCT_HEAD_CODE as id, (ACCT_HEAD_CODE ||  ' - ' || PAYER_NAME) as text from payer_master where PAYER_CODE is not null  and payer_active='Y' "
			+ " UNION SELECT ACCT_HEAD_CODE as id,(ACCT_HEAD_CODE ||  ' - ' || MLO_NAME) as text from mlo_master where MLO_CODE is not null  and mlo_active='Y' ";
	
	public static String GET_SUBACCOUNT_TRADE_DEBTORS_ALL = "select distinct ACCT_HEAD_CODE as id, (ACCT_HEAD_CODE ||  ' - ' || PAYER_NAME) as text from payer_master where PAYER_CODE is not null "
			+ " UNION SELECT distinct ACCT_HEAD_CODE as id,(ACCT_HEAD_CODE ||  ' - ' || MLO_NAME) as text from mlo_master where MLO_CODE is not null "; //GL

	/*public static String GET_SUBACCOUNT_TRADE_CREDITORS = " select ACCT_HEAD_CODE as id , ACCT_HEAD_CODE ||  ' - ' || Payer_name as text from payer_master where Payer_name is not null  and payer_active='Y'  union select ACCT_HEAD_CODE id, (ACCT_HEAD_CODE ||  ' - ' || VENDOR_NAME) as text from vendor_master where vendor_active='Y' union "
			+ " select ACCT_HEAD_CODE id, (ACCT_HEAD_CODE ||  ' - ' || MLO_NAME) as text from MLO_MASTER WHERE RELATED_PARTY='Y' and mlo_active='Y' ";*/
	public static String GET_SUBACCOUNT_TRADE_CREDITORS = " select ACCT_HEAD_CODE id, (ACCT_HEAD_CODE ||  ' - ' || VENDOR_NAME) as text from vendor_master where vendor_active='Y' order by ACCT_HEAD_CODE ";  
	
	public static String GET_SUBACCOUNT_TRADE_CREDITORS_ALL = " select ACCT_HEAD_CODE id, (ACCT_HEAD_CODE ||  ' - ' || VENDOR_NAME) as text from vendor_master order by ACCT_HEAD_CODE ";
	
	public static String GET_STAFF_LIST = "select ACCT_CODE as id,ACCT_CODE || '-' || name as text from STAFF_MASTER where company_code=? and status='Y' and null_or_empty(status)=false order by name";

	public static String GET_STAFF_LIST_FDR="select ACCT_CODE as id,ACCT_CODE || '-' || name as text from STAFF_MASTER where  status='Y' and company_code not in('C0028','C0029','C0030') and null_or_empty(status)=false order by name";
	
	public static String GET_STAFF_LIST_ALL = "select ACCT_CODE as id,ACCT_CODE || '-' || name as text from STAFF_MASTER where company_code=? and null_or_empty(status)=false order by name";

	public static String GET_STAFF_LIST_FDR_ALL="select ACCT_CODE as id,ACCT_CODE || '-' || name as text from STAFF_MASTER where company_code not in('C0028','C0029','C0030') and null_or_empty(status)=false order by name";
	
	public static String GET_SUBACCOUNT_TRADE_DEBTORS_CUSTOMER_ONLY = "SELECT ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||  ' - ' || MLO_NAME as text from mlo_master where MLO_CODE is not null  and mlo_active='Y' ";

	
	public static String GET_SUBACCOUNT_TRADE_DEBTORS_PAYER_ONLY = "select ACCT_HEAD_CODE as id ,ACCT_HEAD_CODE ||  ' - ' ||"
			+ " PAYER_NAME as text from payer_master where PAYER_CODE is not null  and payer_active='Y' " + " union "
			+ " select ACCT_HEAD_CODE as id ,ACCT_HEAD_CODE ||  ' - ' || mlo_name as text from mlo_master where mlo_code  is not null  and " + " ACCT_HEAD_CODE in ('CPER0005', "
			+ "'CINT0011','CABU0001','CNYK0001','CSML0001','CINT0002') ";
	
	public static String GET_SUBACCOUNT_TRADE_DEBTORS_PAYER_ONLY1 = ""
			+ "select ACCT_HEAD_CODE as id ,ACCT_HEAD_CODE ||  ' - ' || "
			+ "			 PAYER_NAME as text from payer_master where PAYER_CODE is not null  and payer_active='Y' "
			//+ "			 --union  "
			//+ "			 --select ACCT_HEAD_CODE as id ,ACCT_HEAD_CODE ||  ' - ' || mlo_name as text from mlo_master where mlo_code  is not null  and   ACCT_HEAD_CODE in ('CPER0005',  "
			//+ "			--'CINT0011','CABU0001','CNYK0001','CSML0001','CINT0002')	 "
			+ "			order by ACCT_HEAD_CODE";
	
	public static String GET_PAYER_BASED_ON_AGENT = " select ACCT_HEAD_CODE as id ,ACCT_HEAD_CODE ||  ' - ' || PAYER_NAME as text from payer_master where payer_country_id= "
			+ " (select vendor_country_id from vendor_master  where acct_head_code  in (select acct_head_code from vendor_agent_mapping where emp_id=?))";

	public static String GET_PAYER_BASED_ON_AGENT_ELDHO = " select ACCT_HEAD_CODE as id ,ACCT_HEAD_CODE ||  ' - ' || PAYER_NAME as text from payer_master where payer_country_id in \r\n" + 
			"(select vendor_country_id from vendor_master  where acct_head_code  in (select acct_head_code from vendor_agent_mapping where emp_id=?) union all select 'C0043')";
	public static String GET_VESSEL_SERVICE = "SELECT VESSEL_ID as vesselCode,VOYAGE_ID as voyageCode,SECTOR_ID as sectorCode FROM VOYAGE WHERE VOYAGE_ID= ?"
			                                 + " union "
			                                 + " SELECT VESSEL_ID as vesselCode,VOYAGE_ID as voyageCode,SECTOR_ID as sectorCode FROM safeen_voyage WHERE VOYAGE_ID= ? ";
			
	public static String GET_VESSEL_SERVICE_CREDIT = ""
			+ "SELECT VESSEL_ID as vesselCode,VOYAGE_ID as voyageCode,SECTOR_ID as sectorCode FROM VOYAGE WHERE VOYAGE_ID= ?"
			+ " union "
			+ " select vessel as vesselCode,voyage as VOYAGE_ID,'' as sectorCode from safeen_phc_invoice_bl_dtl shphc inner join safeen_phc_invoice_hdr sph on sph.invoice_no=shphc.invoice_no where VOYAGE=?";

	public static String GET__DEFAULT_EXCHANGE_RATE = " select case when CURRENCY_CODE='AED' then '3.6725' else CURRENCY_DEFAULT end as CURRENCY_DEFAULT from CURRENCY_MASTER where CURRENCY_CODE=? ";

	public static String GET_ASSET_LIST = "  select ASSET_NO as id,ASSET_NAME as text from ASSET_MASTER_NEW union  select ASSET_NO as id,ASSET_NAME as text from ASSET_MASTER_NEW where ASSET_NO in ('AS00496')";
	

	public static String GET_JV_PARTNER_LIST = "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||'-'||VENDOR_NAME as text from VENDOR_MASTER WHERE vendor_active = 'Y' and VENDOR_TYPE LIKE '%JP%' order by ACCT_HEAD_CODE";

	public static String AGENT_ACCOUNT_ACCESS = "SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate "
			+ " from ACCOUNT_HEAD_MASTER where acct_head_code in('10080001','20020002','20020006','80000001','70000002','60170001') ORDER BY  acct_head_code asc";

	public static String GET_SUPPLIER_CURRENCY = "select VENDOR_CURR_CODE currencyCode,CASE WHEN vendor_type like '%A%' THEN 'Y' ELSE 'N' END as isAgent from vendor_master "
			+ "where  ACCT_HEAD_CODE=?";

	/**
	 * Check Code/Name - return count 0/1
	 */
	public static final String CHECK_CURRENCY_CODE_EXISTS = "select count(CURRENCY_CODE) from CURRENCY_MASTER WHERE CURRENCY_CODE=? ";

	public static final String CHECK_CURRENCY_NAME_EXISTS = "select count(CURRENCY_NAME) from CURRENCY_MASTER WHERE CURRENCY_NAME=? ";

	public static final String CHECK_ACCOUNT_HEAD_NAME_EXISTS = "select count(ACCT_HEAD_NAME) from account_head_master where acct_head_name=?";

	public static final String CHECK_SUB_GROUP_ACCT_NAME_EXISTS = "SELECT COUNT(SUB_GROUP_ACCT_NAME) FROM SUB_GROUP_ACCT_MASTER WHERE SUB_GROUP_ACCT_NAME=?";

	public static final String CHECK_CUSTOMER_NAME_EXISTS = "SELECT COUNT(MLO_NAME) FROM MLO_MASTER WHERE MLO_NAME=? ";

	public static final String CHECK_CASHBANK_NAME_EXISTS = "SELECT COUNT(BANK_NAME) FROM CASH_BANK_HDR WHERE BANK_NAME=?";

	public static final String CHECK_CONSIGNEE_NAME_EXISTS = "select COUNT(CONSIGNEE_NAME) from consignee where CONSIGNEE_NAME=?";

	public static final String CHECK_LEAD_NAME_EXISTS = "SELECT count(LEAD_NAME) FROM lead_master WHERE LEAD_NAME=?";

	public static final String GET_COST_CENTRE_LIST = "select cost_code as id,cost_centre_name as text from cost_centre order by cost_centre_name ASC ";

	public static final String GET_ACCOUNTHEAD_PREV_BALANCE = "select COALESCE(sum(COALESCE(debit,0))-sum(COALESCE(credit,0)),0) as accountPrevBalance from GENERAL_LEDGER where ACCOUNT_HEAD=?";

	public static final String GET_SURVEYOR_LIST = "select MANAGE_ID AS id, M_NAME AS text from MANAGE_SURVEYOR ORDER BY M_NAME ASC";

	public static final String GET_COMPANY_LOCATION_LIST = "select company_code AS id, location AS text from company_master order by location ASC";

	public static final String getCompanyLocationListForBunker = " select company_code AS id, location AS text from company_master where company_code in ('C0001','C0003','C0021','C0028') order by location ASC ";

	public static final String GET_EXCHANGE_RATE_WITH_CURR = "select currency_conver_from AS fromCurrency,currency_conver_to AS toCurrency,currency_default AS exchangeRate "
			+ "from CURRENCY_MASTER where CURRENCY_CODE=?";

	public static final String GET_EXCHANGE_RATE_BY_SAILING_DATE = "select round(value::NUMERIC,4) as exchangeRate, currency_conver_from fromCurrency,"
			+ "currency_conver_to toCurrency from vbusiness_associate v, CURRENCY_MASTER c,exchange_rate_table e"
			+ " where  c.CURRENCY_CODE = v.CURRENCY and c.CURRENCY_CODE=e.CURRENCY and c.CURRENCY_CODE=? AND EX_DATE=TO_DATE(?,'DD/MM/YYYY') limit 1";

	public static final String GET_EXCHANGE_RATE_BY_MAX_DATE = "select round(value::NUMERIC,4) as exchangeRate, currency_conver_from fromCurrency, "
			+ "currency_conver_to toCurrency from vbusiness_associate v, CURRENCY_MASTER c,exchange_rate_table e "
			+ "where  c.CURRENCY_CODE = v.CURRENCY and c.CURRENCY_CODE=e.CURRENCY and c.CURRENCY_CODE=? "
			+ "and EX_DATE = (select max(EX_DATE) from vbusiness_associate v, CURRENCY_MASTER c,exchange_rate_table e "
			+ "where  c.CURRENCY_CODE = v.CURRENCY and c.CURRENCY_CODE=e.CURRENCY and c.CURRENCY_CODE=?) limit 1";

	public static final String GET_SERVICE_ON_VESSEL = "select distinct vm.Vessel_code as id,(vm.Vessel_code || '-' || vessel_name) as text from voyage v INNER JOIN vessel_master vm on v.vessel_id=vm.vessel_Code Where v.sector_id= ?  order by  (vm.Vessel_code || '-' || vessel_name) ";

	public static String GET_EMP_LOCATION = "select company_code from employee_master where emp_id=?";

	public static final String GET_SUPPLIER_LIST_WITH_ACCOUNTCODE = " select acct_head_code as id, acct_head_code ||'-'|| vendor_name as text from vendor_master order by vendor_name ";

	public static final String getCustomer = "select mlo_short_name as id,mlo_short_name|| '-' || mlo_name as text from mlo_master where MLO_ACTIVE = 'Y' order by  mlo_name";

	public static String GET_SUR_PORT = "select sur_name id,port as text,sur_id surchareId from surchare_port_rel";

	public static final String GET_SERVICE_LOCATION_NAME = "select btrim(company_wise) as company	from VOYAGE where VOYAGE_ID= ? ";

	public static final String GET_COMPANY_WISE_SECTOR = "select distinct sm.sec_company_code as id,short_name as text from company_master cm inner join sector_master sm on cm.company_code=sm.sec_company_code "
			+ " where cm.is_operation='Y' order by sm.sec_company_code";

	public static String getonlySupplier = "select ACCT_HEAD_CODE id, (ACCT_HEAD_CODE ||  ' - ' || VENDOR_NAME) as text from vendor_master where vendor_active='Y' ";
	public static String getonlyPayer = "SELECT ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||  ' - ' || MLO_NAME as text from mlo_master where MLO_CODE is not null  and mlo_active='Y' union select ACCT_HEAD_CODE as id, (ACCT_HEAD_CODE ||  ' - ' || PAYER_NAME) as text from payer_master where PAYER_CODE is not null  and payer_active='Y' ";

	public static String vessel_list = "select vessel_code as id,vessel_code ||'-'|| vessel_name as text from vessel_master where vessel_active = 'Y' ";

	public static String staff_list = "select acct_code as id,acct_code ||'-'|| name as text from staff_master ";

	public static String jv_payer = "select ACCT_HEAD_CODE id, (ACCT_HEAD_CODE ||  ' - ' || VENDOR_NAME) as text from vendor_master where vendor_active='Y'";

	public static String vendor_list = " select ACCT_HEAD_CODE id, (ACCT_HEAD_CODE ||  ' - ' || VENDOR_NAME) as text from vendor_master where vendor_active='Y' order by ACCT_HEAD_CODE";
	
	public static String vendor_list_ALL = " select ACCT_HEAD_CODE id, (ACCT_HEAD_CODE ||  ' - ' || VENDOR_NAME) as text from vendor_master order by ACCT_HEAD_CODE ";


	public static String GET_VAT_TYPE_MALAYSIAN = "select distinct tax_type as id,tax_type as text from tax_service_mapping where tax_type in ('SST0','SST6')  order by tax_type";
	
	public static String GET_VAT_TYPE= "select distinct tax_type as id,tax_type as text from tax_service_mapping where tax_type not in ('SST0','SST6') order by tax_type";


	public static String GET_VAT_PERC = "select distinct tax_perc as id,tax_perc||'%' as text from tax_service_mapping  where tax_perc not in ('6')";
	
	public static String GET_VAT_MALAIYSIAN_PERC = "select distinct tax_perc as id,tax_perc||'%' as text from tax_service_mapping where tax_perc in ('0','6')";


	public static String GET_VOYAGE_SERVICE = "SELECT voyage_id as id,voyage_id as text FROM VOYAGE WHERE SECTOR_ID=? order by voyage_id";

	public static String GET_VOYAGE_SERVICE_SWAP_GFS = "select id,text from (SELECT voyage_id as id,voyage_id as text FROM VOYAGE WHERE SECTOR_ID= ? and vessel_id = ? "
			+ "union "
			+ "select 'BLANK VOYAGE' as id , 'BLANK VOYAGE' as text ) a  order by id";
	
//	public static String GET_VOYAGE_SERVICE_SWAP_GFS = "select id,text from (SELECT voyage_id as id,voyage_id as text FROM VSL_VOYAGE_SCHEDULE vvs\r\n" + 
//			"left join vessel_schedule vs on vs.vessel_schedule_id = vvs.vessel_schedule_id  WHERE vs.service_code = ? and vs.vessel_code  = ? \r\n" + 
//			"union select 'BLANK VOYAGE' as id , 'BLANK VOYAGE' as text ) a  order by id";
	
//	public static String GET_VOYAGE_SERVICE_SWAP_NONGFS = "select id,text from (SELECT voyage_id as id,voyage_id as text FROM VOYAGE WHERE SECTOR_ID=? and vessel_optr not in ('MARSALINER') "
//			+ "	union "
//			+ " select 'BLANK VOYAGE' as id , 'BLANK VOYAGE' as text ) a  order by id";

	public static String vesselphclist="select vessel from phc_invoice_bl_dtl";

	public static String GET_VESSELPHC_LIST="select distinct vessel id,(vessel|| '-' ||c.vessel_name) as text from phc_invoice_bl_dtl"
                                            +"  left join vessel_master c on c.vessel_code = vessel"
                                                +"  order by  vessel ASC ";


	public static final String GET_CHARTER_BUNKER_PORT_COST = "select null_or_empty(sum(charter_hire_cost::double precision),0) as charterhirecost,null_or_empty(sum(fo_bunker_consumption_cost::double precision),0) as bunkercost,null_or_empty((select sum(AMT_USD) from PORT_TARIFF_HDR where VOYAGE_ID in (?)),0) as portcharges from voyage_details where  voyage  in (?) ";

	public static final String VAT_ACCOUNT_LIST = "select tax_account_id as id ,tax_account_id||'-'|| acct_head_name as text from tax,account_head_master where tax_account_id=acct_head_code and tax_account_id not in('20020023','20020024','20020025','20020026','20020028') order by tax_account_id";

	public static final String GET_SUBSLOT_PAYER_MAP = "select subslot,payer,company_code companycode,mlo_short_name subslotname,payer_short_name payername from subslot_payer_mapping  inner join mlo_master on mlo_code =subslot inner join payer_master on payer_code=payer";

	public final static String GET_SECTOR = " select company_wise from voyage where voyage_id = ? ";

	public static final String sGetVoyageListonVessel = "select distinct voyage_id as id ,voyage_id as text,sector_name sectorName,sector_id sectorId from voyage vo, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where  vo.sector_id = sm.sector_code and sm.sec_company_code = ur.company_code and ur.user_id = ? and  vessel_id= ? and voyage_id is not null  order by voyage_id";
	
	public static final String sGetVoyageListonVesselSinUser = "select distinct voyage_id as id ,voyage_id as text,sector_name sectorName,sector_id sectorId from voyage vo, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where  vo.sector_id = sm.sector_code and vo.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA'))) and ur.user_id = ? and  vessel_id= ? and voyage_id is not null  order by voyage_id";
	
	
	public static final String sGetCargoArrivalVoyageList = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and "
			+ "vessel_id=?  AND voyage_id is not null  ORDER BY voyage_id";
	
	public static final String sGetCreditvoyagelist=""
	+ "SELECT  voyage_id AS id,  voyage_id AS text FROM  voyage where vessel_id=? "
	+ "			 union "
	+ "select voyage as id,voyage as text from safeen_phc_invoice_bl_dtl shphc inner join safeen_phc_invoice_hdr sph on sph.invoice_no=shphc.invoice_no where vessel=?";
	
	public static final String sGetCargoArrivalVoyageListSUPREETHA = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and "
			+ "vessel_id=?  AND voyage_id is not null  and sector_id ='UAE COASTAL' ORDER BY voyage_id";
	
	public static final String voyageListForThird = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId  FROM  voyage  WHERE "
			+ "vessel_id=?  AND voyage_id is not null  ORDER BY voyage_id";
	
	public static final String getVoyageListByVesselAndCompany= "SELECT  voyage_id AS id,  voyage_id AS text,sector_id as sectorId  FROM  voyage  WHERE "
			+ " vessel_id=? and company_wise=? AND voyage_id is not null  ORDER BY voyage_id";
	
	public static final String getVoyageListByVesselAndCompanyCount= "select count(*) from (select voyage_id,company_wise from voyage union select voyage_code,company_code from general_ledger where voyage_code not in (select voyage_id from voyage)) a where voyage_id = ? and company_wise= ? AND voyage_id is not null" ;
	
	public static final String getVoyageListByVesselCheckCount= "select count(*) from (select voyage_id from voyage union select voyage_code from general_ledger where voyage_code not in (select voyage_id from voyage)) a where voyage_id = ?" ;
	
	public static final String voyageListByCompany= ""
			+ "with a as(SELECT  voyage_id AS id,  voyage_id AS text  FROM  voyage  WHERE company_wise=? AND voyage_id is not null "
			+ "union "
			+ "SELECT  voyage_id AS id,  voyage_id AS text  FROM  voyage  where voyage_id in('PEARL-0001','MISC.VOYAGES')) "
			+ "select id,text from a "
			+ "ORDER BY text";
	
	public static final String voyageListByCompanyWithClosureExclude= ""
			+ "with a as(SELECT  voyage_id AS id,  voyage_id AS text  FROM  voyage  WHERE company_wise=? AND voyage_id is not null and voyage_id not in (select voyage from pending_wpr pw where null_or_empty(pw.locked_by) = false) "
			+ "union "
			+ "SELECT  voyage_id AS id,  voyage_id AS text  FROM  voyage  where voyage_id in('PEARL-0001','MISC.VOYAGES')) "
			+ "select id,text from a "
			+ "ORDER BY text";
	
	public static final String voyageListByCompanycredit= ""
			+ "with a as(SELECT  voyage_id AS id,  voyage_id AS text  FROM  voyage  WHERE company_wise=? AND voyage_id is not null "
			+ "union "
			+ "SELECT  voyage_id AS id,  voyage_id AS text  FROM  voyage  where voyage_id in('PEARL-0001','MISC.VOYAGES') "
			+ "union"
            + " select distinct voyage as id,voyage as text from safeen_phc_invoice_bl_dtl shphc inner join safeen_phc_invoice_hdr sph on sph.invoice_no=shphc.invoice_no where sph.phc_company_code=?) "
			+ "select id,text from a "
			+ "ORDER BY text";
	
	public static final String sGetCargoArrivalVoyageListSin = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId  FROM  voyage  WHERE vessel_id= ? "
			+ " AND voyage_id in (select distinct voy.voyage_id from voyage_port vp "
			+ " join voyage voy on voy.voyage_id=vp.voyage_id where ((from_port_id in ('PSA') or to_port_id in  ('PSA')) or (voy.vessel_id = 'NWIN')) union select 'MISC.VOYAGES' )  ORDER BY voyage_id ";
	
	public static final String sGetCargoArrivalVoyageListSin_NEW = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname  FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id  inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and vessel_id= ? "
			+ " AND voyage_id in (select distinct voy.voyage_id from voyage_port vp "
			+ " join voyage voy on voy.voyage_id=vp.voyage_id where ((from_port_id in ('PSA', 'MYPKG') or to_port_id in  ('PSA','MYPKG')) or (voy.vessel_id = 'NWIN') or (sector_id in('GALEX','AES','ADHOC (SIN)','SGS'))  or null_or_empty(mktg_flag,'')='SIN-MKTG' ) union select 'MISC.VOYAGES' )  ORDER BY voyage_id ";
	
	public static final String sGetCargoArrivalVoyageListSin_NEW_JEASON = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr ,vm.vessel_name as vesselname  FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and  vessel_id= ? "
			+ " AND voyage_id in (select distinct voy.voyage_id from voyage_port vp "
			+ " join voyage voy on voy.voyage_id=vp.voyage_id where ((from_port_id in ('PSA', 'MYPKG') or to_port_id in  ('PSA', 'MYPKG')) or from_port_id in (select port_code from port_master where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) or to_port_id in  (select port_code from port_master where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN'))  or (voy.vessel_id = 'NWIN') or (sector_id in ('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','COSMOS','ADHOC','COSMOS','SMX','FMS','FAD','FAM','FAS'))  or null_or_empty(mktg_flag,'')='SIN-MKTG' ) union select 'MISC.VOYAGES' )  ORDER BY voyage_id ";
	
	public static final String sGetCargoArrivalVoyageListMY = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id  inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and  "
			+ "vessel_id=?  AND voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG','MYKCH','MYTPP','MYPGU') or to_port_id in  ('MYPKL','MYPKG','MYKCH','MYTPP','MYPGU')  or null_or_empty(mktg_flag,'')='PKG-MKTG' ) union select 'MISC.VOYAGES' )  ORDER BY voyage_id ";
	
	public static final String sGetCargoArrivalVoyageList1 = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId  FROM  voyage  WHERE "
			+ "vessel_id=?  AND voyage_id is not null and sector_id=? and sch_start_date::date < ?::date   ORDER BY voyage_id";
	
	public static final String sGetCargoArrivalVoyageListSin1 = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId  FROM  voyage  WHERE vessel_id= ? "
			+ " AND voyage_id in (select distinct voy.voyage_id from voyage_port vp "
			+ " join voyage voy on voy.voyage_id=vp.voyage_id where ((from_port_id in ('PSA') or to_port_id in  ('PSA')) or (voy.vessel_id = 'NWIN'))) and sector_id=? and sch_start_date::date < ?::date   ORDER BY voyage_id ";
	
	public static final String sGetCargoArrivalVoyageListMY1 = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId  FROM  voyage  WHERE "
			+ "vessel_id=?  AND voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG') or null_or_empty(mktg_flag,'')='PKG-MKTG' ) ) and sector_id=? and sch_start_date::date < ?::date   ORDER BY voyage_id ";





	public static final String sGetVoyageListonVesselSector = "select distinct voyage_id as id ,voyage_id as text, sector_id AS sectorId from voyage vo, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where  vo.sector_id = sm.sector_code and sm.sec_company_code = ur.company_code and ur.user_id = ? and  vessel_id= ? order by voyage_id";

	public static final String VAT_ACCOUNT_LIST_INV = "select tax_account_id as id ,tax_account_id||'-'|| acct_head_name as text from tax,account_head_master where tax_account_id=acct_head_code and tax_account_id not in('10090022','10090023','10090024','10090025','10090027','20020033','20020034') order by tax_account_id";

	public static final String VAT_ACCOUNT_LIST_INV_MALASIYAN_CURRENCY = "select tax_account_id as id ,tax_account_id||'-'|| acct_head_name as text from tax,account_head_master where tax_account_id=acct_head_code and tax_account_id not in('10090022','10090023','10090024','10090025','10090027') and acct_currency=? order by tax_account_id";

	public static final String sGetAccountHeadListCN = "SELECT ACCT_HEAD_CODE || ' - ' || ACCT_HEAD_NAME  as ACCT_HEAD_NAME, ACCT_HEAD_CODE, ACCT_CURRENCY, coalesce(cast(ACCT_EXCHANGE_RATE as double precision),0) EXCHANGE_RATE from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and ACCT_HEAD_CODE not in('10090022','10090023','10090024','10090025','10090027') ORDER BY ACCT_HEAD_NAME ASC";

	public static final String GET_CLOSED_VOYAGES = "select vesselName, voyageName,  sectorCode,closedDate,  COALESCE(revenue,0),  COALESCE(cost,0),jv_type_name,  COALESCE(jvShare,0),  jvType from "
			+ "(select vessel_name vesselName,v.voyage_id voyageName, sector_id sectorCode,to_char(to_date(completion_date,'dd/mm/yyyy'),'dd/mm/yyyy')  closedDate, case when revenue>0 then revenue else revenue*-1 end as revenue,case when cost>0 then cost else cost*-1 end as cost,jv_type_name,jv_share jvShare, jv_type_code jvType "
			+ "			 from voyage v "
			+ "			 inner join vessel_master on vessel_code=v.vessel_id "
			+ "			inner join  actual_voyage_time  on v.voyage_id =actual_voyage_time.voyage_no "
			+ "			left join "
			+ "			( select ROUND(sum(case when sg  LIKE ANY(ARRAY['40%','70%']) then COALESCE((DR - CR),0) else 0 end),0) as revenue, "
			+ "			 ROUND(sum(case when sg  LIKE ANY(ARRAY['50%','60%','80%']) then  COALESCE((DR - CR),0) else 0 end),0) as cost,voyage_no  from vw_operation_expenses() where sg  LIKE ANY(ARRAY['40%','70%','50%','60%','80%'])   group by voyage_no ) op on op.voyage_no=v.voyage_id "
			+ "			 left join (select jv_type_share_service.*,jv_type_name,JV_TYPE_DEFINITION.jv_type_code from JV_TYPE_DEFINITION,jv_type_share_service,jv_type_master where jv_type_master.jv_type_code=JV_TYPE_DEFINITION.jv_type_code  and  JV_TYPE_DEFINITION.jv_type_defn_code=jv_type_share_service.jv_type_defn_code and valid_from<=current_date and valid_to>=current_date) sh on sector_id=sh.jv_service_code and  sh.jv_parner_code ='BA1000' "
			+ "			 where to_date(completion_date,'dd/mm/yyyy')=current_date-1 and (v.vsl_operation_flag not like 'T') "
			+ "			 union "
			+ "			  select vessel_name vesselName,v.voyage_id voyageName, sector_id sectorCode,to_char(approved_dt,'dd/mm/yyyy')  closedDate, case when revenue>0 then revenue else revenue*-1 end as revenue,case when cost>0 then cost else cost*-1 end as cost,jv_type_name,jv_share jvShare, jv_type_code jvType "
			+ "			 from voyage v "
			+ "			 inner join vessel_master on vessel_code=v.vessel_id "
			+ "			inner join  (Select max(approved_dt) approved_dt,voyage_id from loading_summary group by voyage_id) ls  on v.voyage_id =ls.voyage_id "
			+ "			left join "
			+ "			( select ROUND(sum(case when sg  LIKE ANY(ARRAY['40%','70%']) then COALESCE((DR - CR),0) else 0 end),0) as revenue, "
			+ "			 ROUND(sum(case when sg  LIKE ANY(ARRAY['50%','60%','80%']) then  COALESCE((DR - CR),0) else 0 end),0) as cost,voyage_no  from vw_operation_expenses() where sg  LIKE ANY(ARRAY['40%','70%','50%','60%','80%'])   group by voyage_no ) op on op.voyage_no=v.voyage_id "
			+ "			 left join (select jv_type_share_service.*,jv_type_name,JV_TYPE_DEFINITION.jv_type_code from JV_TYPE_DEFINITION,jv_type_share_service,jv_type_master where jv_type_master.jv_type_code=JV_TYPE_DEFINITION.jv_type_code  and  JV_TYPE_DEFINITION.jv_type_defn_code=jv_type_share_service.jv_type_defn_code and valid_from<=current_date and valid_to>=current_date) sh on sector_id=sh.jv_service_code and  sh.jv_parner_code ='BA1000' "
			+ "			 where approved_dt::date=current_date-1 and   (v.voyage_id not in (select voyage_no from actual_voyage_time)) and (v.vsl_operation_flag   like 'T'))close";

	public static final String GET_BOOKING_LIST = "SELECT string_agg(distinct em.emp_name,',') as emp_name,string_agg(distinct em.emp_id,',') as emp_id from booking_request_detail brd inner join booking_request_header brh on brh.book_req_id = brd.book_req_id  inner join employee_master em on brd.created_by = em.emp_id  where voyage_no = ?";

	public static final String GET_VOYAGE_STACK_LIST = "select distinct * from (SELECT distinct VOYAGE_ID id,VOYAGE_ID as text,'' as vesselCode FROM VOYAGE " + "union"
			+ " select distinct voyage_name as id,voyage_name as text,'' as vesselCode from stack_usage"
			+" union select distinct voyage_code as id,voyage_code as text,'' as vesselCode from general_ledger where voyage_code is not null)tt";

	public static final String GET_polPHC_LIST = "select distinct pol id,(pol) as text from phc_invoice_bl_dtl order by  pol ASC";

	public static final String sGetPort = "select port_sequence||'-'||from_port_id as id ,port_sequence||'-'||from_port_id as text from "
			+ "voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";
	
	public static final String sGetVoyage = "select port_sequence||'-'||from_port_id as id ,port_sequence||'-'||from_port_id as text from "
			+ "voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";
	
	public static final String sGetPortISOByVoyage ="select port_sequence || '-' || pm.port_iso_code as id,port_sequence || '-' || pm.port_iso_code as text " +
		    "from voyage_port vp " +
		    "join port_master pm on pm.port_code = vp.from_port_id " +
		    "where vp.voyage_id = ? " +
		    "order by port_sequence";	
	public static final String sGetPort_without_port_seq = "select distinct from_port_id as id ,from_port_id as text from "
			+ "voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by from_port_id";
	
	public static final String sGetPort_without_port_seq_credit = ""
	+ "select distinct from_port_id as id ,from_port_id as text from "
	+ "			voyage_port,port_master where from_port_id = port_code and voyage_id = ? "
	+ "			union "
	+ "select distinct from_port_id as id ,from_port_id as text from safeen_voyage_port where "
	+ " voyage_id = ? "
	+ "			order by id;";
	

	public static final String getPortISoCodeList = " select distinct port_iso_code as id,port_iso_code as text from port_master where port_status='Y' order by 1 ";

	public static final String Payer_acct_hd_byCode = "select ACCT_HEAD_CODE as id , ACCT_HEAD_CODE ||  ' - ' || Payer_name as text from payer_master where Payer_code=? ";

	public static final String SELECT_VSL_OPTR = "select vendor_short_name as id ,coalesce(vendor_short_name || '-' ||  vendor_name) as text from vendor_master  where vendor_type like '%VO%'  and nullif(vendor_short_name,'') is not null  " ;
	      
	  public static final String Bank_Payment=" SELECT payment_voucher_no  as voucherNo, acct_head as accthead, invoice as invoiceNo, rcd_amt_local as usdAmount , rcd_amt_usd as localAmount, invoice_amt as invoiceAmount , " + 
	  		" ''::text as allotedDate , ''::text  as allotedBy,vendor_name as PartyName  FROM cb_payment_invoice_dtl e left  join vendor_master cm on cm.acct_head_code =e.acct_head   where invoice=? ";
	  
	  public static final String Bank_Receipt=" SELECT receipt_voucher_no  as voucherNo, invoice as invoiceNo, rcd_amt_local as usdAmount , rcd_amt_usd as localAmount, invoice_amt as invoiceAmount , to_char(alloted_dt,'dd/mm/yyyy HH24:mi') as allotedDate , " + 
	  		" emp.emp_name as allotedBy,payer_name as PartyName FROM cb_receipt_invoice_dtl e  " + 
	  		" left join payer_master cm on cm.acct_head_code =e.acct_head  inner join employee_master emp on emp.emp_id= e.alloted_by  where invoice=?";
	  
	  public static final String GET_PORT_BY_ISO = "select port_code as id,port_code as text from port_master  where port_status  ='Y' and port_iso_code  =? order by port_code";
	  
		public static final String GETCOMPANYUSERLIST = "select distinct cu.company_code as id, COALESCE(cu.IS_PRIMARY,0) as baseCompany,"
				+ "cm.SHORT_NAME as text from company_user cu  join company_master cm "
				+ "on cm.company_code = cu.company_code "
				+ "join user_rights_new urn "
				+ "on urn.company_user_id = cu.company_user_id "
				+ "join form_property fp on fp.form_property_id  = urn.form_property_id where fp.form_code = ? and cu.user_id = ? and  cm.active='Y'  ";
		
		public static final String GET_voucher_type_LIST = " select id , concat(id,'-',text) as text from vouchertype_list() ";
		
		public static final String GET_UserList_from_voucher=" select * from userlist_from_voucher() ";
		
		public static final String GET_DeptList=" select * from vw_dept_list() ";

		public static String GET_FORMAT1_DATA(CommonUtilityBean commonUtilityBean) {
			String query= " select vouchertype,  createdby, vouchercount from vw_get_user_entry('"+commonUtilityBean.getCompanycode()+"','"+commonUtilityBean.getUserCode()+"','"+commonUtilityBean.getFromDate()+"','"+commonUtilityBean.getToDate()+"','"+commonUtilityBean.getVouchertype()+"','"+commonUtilityBean.getDepartment()+"') where createdby<>'-' order by 2,1 ";
			System.out.println("query :"+query);
			return query;
		}

		public static String GET_FORMAT2_DATA(CommonUtilityBean commonUtilityBean) {
			String query= " select * from vw_get_user_entry_format2('"+commonUtilityBean.getCompanycode()+"','"+commonUtilityBean.getUserCode()+"','"+commonUtilityBean.getFromDate()+"','"+commonUtilityBean.getToDate()+"','"+commonUtilityBean.getVouchertype()+"','"+commonUtilityBean.getDepartment()+"') where createdby<>'-' ";
			System.out.println("query :"+query);
			return query;
		}
		
		public static String GET_VOYAGE_LIST_NEW = "SELECT VOYAGE_ID id,VOYAGE_ID as text,VESSEL_ID as vesselCode FROM VOYAGE  where sector_id not in (select distinct sector_code from sector_master where sec_company_code = 'C0028') order by voyage_id desc";

		public static String GET_PAYER_Group_BASED_ON_AGENT = " select payer_group_id as id ,payer_group_id ||  ' - ' || payer_group_name as text from payer_group_master where countryname= (select vendor_country_id from vendor_master  where acct_head_code  in (select acct_head_code from vendor_agent_mapping where emp_id=?))  order by  2  ";
		
		public static String GET_PAYER_Group  = " select payer_group_id as id ,payer_group_id ||  ' - ' || payer_group_name as text from payer_group_master  order by  2 ";
		
		public static String CurrencyChk_Bulk_upload="select count(*) from CURRENCY_MASTER where UPPER(CURRENCY_CODE)=?";

		public static String Acchead_Chk_Bulk_upload="select acct_head_code from account_head_master where acct_head_name = ?";

		public static String Customer_Chk_Bulk_upload="select acct_head_code from payer_master where payer_code=?";

		public static String Customer_Chk_By_Name_Bulk_upload="select acct_head_code from payer_master where payer_name=?";

		public static String Vendor_Chk_Bulk_upload="select acct_head_code from vendor_master where VENDOR_NAME=?";

		// Bulk-load queries for upload pre-caching (load once, lookup in-memory)
		public static String All_Currencies_Bulk_upload    = "select UPPER(CURRENCY_CODE) as currency_code from CURRENCY_MASTER";
		public static String All_AccountHeads_Bulk_upload  = "select UPPER(acct_head_name) as acct_head_name, acct_head_code from account_head_master";
		public static String All_Payers_ByCode_Bulk_upload = "select UPPER(payer_code) as payer_code, acct_head_code from payer_master";
		public static String All_Payers_ByName_Bulk_upload = "select UPPER(payer_name) as payer_name, acct_head_code from payer_master";
		public static String All_Vendors_ByName_Bulk_upload = "select UPPER(vendor_name) as vendor_name, acct_head_code from vendor_master";
	public static String All_Vendors_ByCode_Bulk_upload = "select UPPER(vendor_code) as vendor_code, acct_head_code from vendor_master";
	/** @deprecated use All_Vendors_ByName_Bulk_upload */
	public static String All_Vendors_Bulk_upload       = All_Vendors_ByName_Bulk_upload;

		public static String getSectorForSwapGFS = "select distinct gfs_sector,sm.sector_name from swap_declar_hdr sdh left join swap_master_gfs_dtl smgd on smgd.swap_id = sdh.swap_dec left join sector_master sm on sm.sector_code = smgd.gfs_sector where sdh.swap_dec_id = ?";

		public static String getSectorForSwapNONGFS = "select distinct non_gfs_sector,sm.sector_name from swap_declar_hdr sdh left join swap_master_partner_dtl smpd on smpd.swap_id = sdh.swap_dec left join sector_master sm on sm.sector_code = smpd.non_gfs_sector where sdh.swap_dec_id = ?";

		public static String getPayerCurrency =" select payer_curr_code currencyCode from  payer_master where acct_head_code =?";
		
		public static final String getVoyageListByVesselCheckCountGL = "SELECT  count(*) FROM  general_ledger  WHERE  voyage_code= ? and voyage_code is not null ";

		public static final String getVoyageListByVesselAndCompanyCountGL = "SELECT  count(*) FROM  general_ledger  WHERE  voyage_code=? and company_code=? AND voyage_code is not null ";
		
		public static final String GET_BANK_ACCOUNTCODE=" select acct_head_code as id,acct_head_name as text from account_head_master where subgroup_acct_code='1003' ";

		public static final String serviceIdandNameByPort = "select sp.sector_id,sm.sector_code,sm.sector_code||'-'||sm.sector_name as sector_name,sm.sec_company_code from sector_port sp left join sector_master sm on sm.sector_code = sp.sector_id where sp.port_id = ?";

		public static final String portPairList_by_voyage = "select from_port_id  ||'-'||to_port_id  as id, from_port_id ||'-'||to_port_id as text from voyage_port vp where null_or_empty(from_port_id)=false and null_or_empty(to_port_id)=false and (null_or_empty(?) or voyage_id = any(STRING_TO_ARRAY(?, ',')) )  group by from_port_id, to_port_id order by from_port_id, to_port_id";

		public static final String GET_SERVICE_ON_VESSEL_SWAP = "select id,text from (select distinct vm.Vessel_code as id,(vm.Vessel_code || '-' || vessel_name) as text from voyage v INNER JOIN vessel_master vm on v.vessel_id=vm.vessel_Code Where v.sector_id= ? "
				                                                + "union "
			                                                  	+ "select 'TBA' as id,'TBA' as text ) a order by  text ";

		public static final String SafeenvoyageListByCompany = "select distinct voyage_id id,voyage_id AS text from  safeen_voyage order by text";
		
		public static final String SafeenvoyageListByCompanyWithClosureExclude = "select distinct voyage_id id,voyage_id AS text from  safeen_voyage sv where sv.voyage_id not in (select voyage from pending_wpr pw where null_or_empty(pw.locked_by) = false) order by text";

		public static final String GET_BOTH_VESSEL_LIST = " SELECT id, text FROM ( "
				+ "    SELECT Vessel_code AS id, (Vessel_code || '-' || vessel_name) AS text FROM vessel_master "
				+ "    UNION "
				+ "    SELECT DISTINCT Vessel_id AS id, (Vessel_id || '-' || vessel_name) AS text FROM safeen_voyage  "
				+ "    ) AS combined_data ORDER BY text ASC ";
		
		public static final String GET_BOTH_VESSEL_LIST_COMPANY = " SELECT id, text FROM ( "
				+ "    SELECT Vessel_code AS id, (Vessel_code || '-' || vessel_name) AS text FROM vessel_master"
				+ "    ) AS combined_data ORDER BY text ASC ";

		public static final String GET_BOTH_SECTOR_LIST = "  SELECT id, text, companycode"
				+ "   FROM ("
				+ "    SELECT sector_code AS id, (sector_code || '-' || sector_name) AS text, sec_company_code AS companycode FROM SECTOR_MASTER "
				+ "    UNION "
				+ "    SELECT DISTINCT sector_id AS id, (sector_id || '-' || sectorname) AS text, 'C0032' AS companycode FROM safeen_voyage"
				+ "    ) AS combined_data"
				+ "   ORDER BY text ASC";

		public static final String getSectorBasedVesselList = "select distinct vm.Vessel_code as id,(vm.Vessel_code || '-' || vessel_name) as text from voyage v INNER JOIN vessel_master vm on v.vessel_id=vm.vessel_Code Where v.sector_id= ? order by  (vm.Vessel_code || '-' || vessel_name) asc";
		
		public static String GET__DATEBASED_EXCHANGE_RATE=" SELECT get_exchange_rate(?,?)";

		public static String service_with_user_wise = " SELECT sector_code,sector_name as sector_name,sec_company_code  FROM sector_master where sector_code in ('COSMOS','CSC','FAD','FAM','FMS','GALEX','SGS','SMX','FAS') order by sector_name ";
		
		public static final String SAVE_MAIL_DOCS = "insert into mail_log_docs (module_name,send_date,send_by,status,from_mail,to_mail,cc_mail,bcc_mail,mail_subject,body_html,error_msg) values(?,now(),?,?,?,?,?,?,?,?,?) ";

		public static final String getVesselBasedSlot = "select distinct sa.mlo_code as id, m.mlo_short_name as text from vessel_service_master vsm inner join service_allocation sa on sa.service_id = vsm.service_id left join mlo_master m on m.mlo_code = sa.mlo_code where vsm.vessel_code = ?";
		
		public static final String GET_LOCAL_CURR_RATE = "select * from get_local_currency(?)";

		public static final String update_JV_act_date = "update journalvoucher_hdr set actual_posting_dt=now() where journal_no =? ";
		
		public static final String PAYER_List =
			    "SELECT DISTINCT payer_code AS id, " +
			    "       payer_short_name AS text " +
			    "FROM payer_master " +
			    "WHERE payer_active = 'Y' " +
			    "ORDER BY text";
}
