package com.feedertech.master.portform;

public class PortQueryUtil {

	public static final String list = "select  portcode as portcode,portname as portname,email as email,concat(pm.country_code,'-',cm.country_name) as country,porttype as porttype,portisocode as portisocode,concat(region_code,'-',r.reg_name) as region,case when isactive='Y' then 'Yes' else 'No' end as isactiveView,case when thub='Yes' then 'Yes' else 'No' end as thub,csl_portcode as cslPortCode,igm_terminal as igmTerminal,igm_terminal as igmTerminal ,coalesce(gateway_port,'') as gatewayPort  from port_master pm left join country_master cm on cm.country_code = pm.country_code left join region r on r.reg_code = pm.region_code order by portcode,pm.created_date";

	public static final String DEPOT_PTI_LIST = "select  portcode as portcode,portname as portname,email as email,country_code as country,porttype as porttype,portisocode as portisocode,region_code as region,case when isactive='Y' then 'Yes' else 'No' end as isactive,case when thub='Yes' then 'Yes' else 'No' end as thub,csl_portcode as cslPortCode,igm_terminal as igmTerminal,igm_terminal as igmTerminal,case when dp.pti_automate='Y' then 'Y' else 'N' end as autoPTI    from port_master pm  left join depot_pti dp on dp.port_code = pm.portcode  where porttype='Depot'  order by portcode,created_date ";

	public static final String INSERT = "insert into port_master (portcode,csl_portcode, portname,email,region_code,country_code,porttype,portisocode,isactive,created_date,agent_name,depotagentname,created_by,thub,ctrl_branch,demdet,bl_free,discharge_dwell_ref,load_dwell_dry,discharge_dwell_dry,load_dwell_rfr,	customTransmode,carrierName1,carrierCode,bondNo,portTransmode,fpodPortCode,haulage_type,rrrblock,gateway_port,is_both_port,nearby_hub,category,storage_category,applicable_storage_tariff) values(?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String Insert_depot ="insert into depot_master (depot_code,depot_name,portiso_code,is_active,created_by,created_date,depotagent_name) values (?,?,?,?,?,now(),?)";
	
	public static final String UPDATE = "update port_master set portname=?, csl_portcode=?, email=?, region_code= ?, country_code=?,porttype=?,portisocode=?,isactive=?,agent_name=?,depotagentname=? ,modified_by=?,modified_date= now(),thub=?,ctrl_branch=?,demdet = ?,bl_free =?,discharge_dwell_ref=?,load_dwell_dry=?,discharge_dwell_dry=?,load_dwell_rfr=?,customTransmode=?,carrierName1=?,carrierCode=?,bondNo=?,portTransmode=?,fpodPortCode=?,haulage_type =?,rrrblock =?,gateway_port =?,is_both_port=?,nearby_hub=?,category=?,storage_category = ?,applicable_storage_tariff =? where portcode=?";

	public static final String delete = "delete from port_master where portcode=?";
 
	public static final String voyage_port = "delete from voyage_port where from_port_id = ?";
	
	public static final String updateLog = "insert into user_log_master(employee_id,log_date,log_description) values (?,now(),?)";
	
	public static final String GET_PORTFORM = "select  portcode as portcode,csl_portcode as cslPortCode, portname as portname,p.email as email,region_code as region,r.reg_name as regionName,  p.country_code as country, cn.country_name as countryName,  porttype as porttype,portisocode as portisocode,p.agent_name as agentname,depotagentname,vm.agent_name as agentFullname,vm3.vendor_name as depotagentFullName,case when isactive='Y' then true else false end as isactive,case when isactive='Y' then 'Yes' else 'No' end as isactiveView,rrrblock as rrrBlock, case when thub='Yes' then 'Yes' else 'No' end as thub,  \r\n" + 
			" emc.user_name as created_by ,to_char(p.CREATED_DATE,'dd/MM/yyyy')  as created_date,emm.user_name  AS modified_by, to_char(p.MODIFIED_DATE,'dd/MM/yyyy') AS modified_date,p.ctrl_branch as ctrlBranch,demdet as demDet,COALESCE(bl_free,0) as blfreeDays,COALESCE(discharge_dwell_ref,0) as dischargeDwell,COALESCE(load_dwell_dry,0) as loadDewll,COALESCE(discharge_dwell_dry,0) as dry,COALESCE(load_dwell_rfr,0) as reefer,csl_portcode as cslPortCode,bm.branch_name as branchName,demdet as demDet,customTransmode,carrierName1,carrierCode,COALESCE(bondNo,0) bondNo,portTransmode,fpodPortCode,p.haulage_type as haulageType,p.gateway_port as gatewayPort,p.is_both_port as isBoth,coalesce(p.nearby_hub,'') as nearbyhub,p.category as category,p.storage_category as storageCategory,case when p.storage_category = 'ASEAN' then 'ASEAN' else 'NON ASEAN' end as storageCategoryView ,coalesce(p.applicable_storage_tariff,'') as appstoragetariff, case when customTransmode='R' then 'Road' when customTransmode='T' then 'Train' when customTransmode='S' then 'Sea' else '' end as customTransportmode,case when portTransmode='R' then 'Rail' when portTransmode='T' then 'Truck' when portTransmode='S' then 'Sea' else '' end as portTransportmode  from port_master p  \r\n" + 
			" left join agent_master vm on vm.agent_code=p.agent_name  \r\n" + 
			" left join agent_master vm1 on vm1.agent_code=p.depotagentname  \r\n" + 
			" left join branch bm on bm.branch_code=p.ctrl_branch  \r\n" + 
			" left join country_master cn on cn.country_code= p.country_code  \r\n" + 
			" left join region r on r.reg_code= p.region_code  \r\n" + 
			" left join user_master emc on emc.user_id = p.CREATED_BY  \r\n" + 
			" left join user_master emm on emm.user_id = p.MODIFIED_BY  left join vendor_master vm3 on vm3.vendor_code=p.depotagentname \r\n" + 
			" where portcode= ?";
	
	public static final String  GETlist ="select country_code as id,country_code||'-'|| country_name as text from country_master  where is_active=true  order by country_name asc";

	public static final String INSERT_PORT_FREE_DAYS = "insert into port_free_days (portcode,free_days,from_date,to_date) values (?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'))";

	public static final String DELETE_PORT_FREE_DAYS = "delete from port_free_days where portcode=?";

	public static final String port_free_days_edit = "select  portcode,free_days as freeDays,to_char(from_date,'dd/mm/yyyy') as fromDate,to_char(to_date,'dd/mm/yyyy') as toDate from port_free_days where portcode=?";

	public static final String CheckPortUniqueIDCount = " select count(*) from port_master where port_unique_id = ? " ;

	public static final String CheckPortCount = "select * from checkportcount(?)";

	public static final String CHECK_DEPOTPTI_STATUS ="select count(*) from depot_pti where port_code=?";
			
	public static final String UPDATE_APPROVE = "insert into depot_pti (port_code,pti_automate,created_by,created_on)values(?,'Y',?,now())";
	
	public static final String UPDATE_DEACTIVATE = "update depot_pti set pti_automate='N',modified_by=?,modified_on=now() where port_code=?";

	public static final String UPDATE_ACTIVATE = "update depot_pti set pti_automate='Y',modified_by=?,modified_on=now() where port_code=?";

	public static  String  GET_COUNTRY = "select distinct cm.country_code as id,cm.country_code||'-'|| country_name as text from country_master cm left  outer join port_master pm on pm.country_code = cm.country_code  where pm.region_code  = ? and cm.is_active=true  order by  cm.country_code asc";

	public static final String get_port_list = "select portcode as id, concat(portcode,'-',portname) as text from port_master where  porttype in ('Port') order by id asc ";

	public static final String get_cslport_list = " select csl_portcode as id, concat(csl_portcode,'-',portname) as text from port_master where  porttype in ('Port') order by id asc ";

	public static final String GET_PORT_DUPLICATE_COUNT = "select count(portcode) from port_master where UPPER(portcode) = ?";

 }


