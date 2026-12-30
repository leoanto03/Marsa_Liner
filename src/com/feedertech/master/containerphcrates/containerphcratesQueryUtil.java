package com.feedertech.master.containerphcrates;

public class containerphcratesQueryUtil {

	public static String sViewcontainerphcrates = "select * from (select CONTAINER_TYPE containertype,c.LOCATION locationname,c.COMPANY_CODE as location,SERVICE service,RATE rate,DESCRIPTION descr ,PHC_RATE_ID phc_rate_id,port_code portid from PHC_RATES_CONTAINER p,company_master c  where p.location=c.company_code order by phc_rate_id DESC) as temp";
	public static String sLocationDropDown = "select COMPANY_CODE companycode, LOCATION as location from COMPANY_MASTER  where is_operation='Y' order by location ASC ";
	public static String sContainerTypeDropDown = "select container_type_id containerId,container_type containertype FROM phc_container_type order by containertype ASC";
	public static String sPortISOCode = "select port_code portid,port_iso_code portisocode from port_master where port_iso_code IS NOT NULL order by portisocode ASC ";
	public static String CONTAINER_CODE ="SELECT CASE WHEN MAX(PHC_RATE_ID) IS NULL  THEN 'RFP0001' ELSE rpad(MAX(PHC_RATE_ID),3,'RFP')|| lpad(cast(cast((SUBSTRING(MAX(PHC_RATE_ID),4)) as int)+1  as text),4,'0') END FROM PHC_RATES_CONTAINER";
	public static String sAddContainerPHCRate = "INSERT INTO PHC_RATES_CONTAINER (PHC_RATE_ID,CONTAINER_TYPE, LOCATION,SERVICE,RATE,DESCRIPTION,PORT_CODE,CREATED_BY,CREATED_DT)VALUES(:containerCode,:containerId,:location,:service,:rate,:descr,:portisocode,:userid,current_timestamp)";
	public static String sEditContainerPHCRate = "SELECT PHC_RATE_ID phc_rate_id ,CONTAINER_TYPE containerId,LOCATION as location,SERVICE service,RATE rate,DESCRIPTION descr,PORT_CODE portid FROM PHC_RATES_CONTAINER where phc_rate_id =?";
	public static String sUpdateContainerPHCRate = "UPDATE PHC_RATES_CONTAINER SET  RATE=:rate,LOCATION=:location,SERVICE=:service,DESCRIPTION=:descr,MODIFIED_BY=:userid,MODIFIED_DT=current_timestamp WHERE PHC_RATE_ID=:phc_rate_id";
	public static String sDeleteContainerPHCRate = "DELETE  FROM PHC_RATES_CONTAINER WHERE PHC_RATE_ID = ?";

}
