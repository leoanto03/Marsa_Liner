package com.feedertech.operations.opsreports.CompetitorPerformance;

public class CompetitorPerformanceQueryUtil {

	final static String sviewAllHdr = " select CUST_NAME as mloName,pol,pod,MMR_MONTH as mmrMonth ,MMR_YEAR as mmrYear,ETY_CUMULATIVE as etyCumulative,LDN_CUMULATIVE as ldnCumulative,TOTAL_CUMULATIVE as totalCumulative,MMR_ID as mmrId from MMR_PERFORMANCE where CUST_NAME not in ('-')  order by mmrId desc ";

	final static String sviewHeader = "select CUST_NAME,pol,pod,TO_CHAR(TO_DATE(MMR_MONTH, 'MM'), 'MONTH') AS MMR_MONTH,MMR_YEAR,ETY_CUMULATIVE,LDN_CUMULATIVE,TOTAL_CUMULATIVE,TITLE,MMR_ID,total_JV,non_JV,JV_SHARE,SSF_SHARE from MMR_PERFORMANCE where  MMR_ID = ? ";

	final static String sviewDetail = "select SLOT_CODE,ETY,LDN,TOTAL  from MMR_PERFORMANCE_DTL where mmr_id= ? ";

	final static String sdeleteHdr = " delete from MMR_PERFORMANCE  where mmr_id= ?";

	final static String sdeletedtl = " delete from MMR_PERFORMANCE_dtl  where mmr_id= ?";

	// final static String getPort = " select port_code as id, port_code as text
	// from port_master where port_code is not null order by port_code";
	final static String getPort = " select port_code as id, port_code as text from (select distinct (case when PORT_CODE in ('AEJE1','AEJE2','AEJE3','AEJE4') then 'AEJEA'  when  PORT_CODE in ('ADANI','IMICT') then 'INMUN' "
			+ " when  PORT_CODE in ('ICT','IQSK','IQSG','UQR') then 'IQUQR'  when  PORT_CODE in ('KICT','PICT') then 'PKKHI' when  PORT_CODE in ('IJNPT') then 'INNSA' else port_code end )  as PORT_CODE from port_master where  port_code is not null order by port_code) t ";

	final static String getMlo = " select mlo_short_name as id, mlo_short_name as text from mlo_master where mlo_active='Y' and mlo_short_name is not null order by mlo_short_name";

	final static String getSlot = " select mlo_short_name as id, mlo_short_name as text from mlo_master where mlo_active='Y' and slot_type='Y' and mlo_short_name is not null order by mlo_short_name";

	final static String getVoyage = " select distinct VSL_VOYAGE as id, VSL_VOYAGE as text from MMR_PERFORMANCE where  VSL_VOYAGE is not null order by VSL_VOYAGE";

	final static String deleteRecords = " select distinct hdr.MMR_ID as MMRID from MMR_PERFORMANCE hdr,MMR_PERFORMANCE_DTL dtl where CUST_NAME not in ('-') and hdr.MMR_ID=dtl.MMR_ID ";

	final static String getMMRHdrId = /*"SELECT CASE WHEN MAX(MMR_ID) IS NULL THEN 'MM00001'" + "  ELSE rpad(to_char(rPAD('MM',2)),2)||"
			+ "lpad(to_char(MAX(TO_NUMBER(SUBSTR(MMR_ID,3))+1)),5,'0') END as MMRHDRID" + "  FROM MMR_PERFORMANCE";*/
// " select  replace( to_char( max(right(MMR_ID,5)::int)+1,'MM00000'),' ','') as MMRHDRID FROM MMR_PERFORMANCE ";
			//" SELECT CASE WHEN MAX(MMR_ID) IS NULL THEN 'MM00001'   ELSE rpad(MAX(MMR_ID),'3','MM')||  lpad(cast(cast((SUBSTRING(MAX(MMR_ID),3)) as int)+1 as text),4,'0') END as MMRHDRID   FROM MMR_PERFORMANCE ";
			" select CASE WHEN MAX(MMR_ID) IS NULL THEN 'MM0000001' else 'MM' || lpad( (coalesce(max( substring(mmr_id, 3)::int),0)+1)::text,7,'0') end as MMRHDRID from mmr_performance";
	final static String getMMRDtlId = /*"select 'MMD'|| coalesce(lpad(to_char(max(to_number(substr(MMR_DTL_ID,4)))+1), "
			+ "decode(length(to_char(max(to_number(substr(MMR_DTL_ID,4)))+1)),2,5,3,5,4,5,5,5,5,5,"
			+ " length(to_char(max(to_number(substr(MMR_DTL_ID,4)))+1))),'0'),'000001') as MMRDTLID"
			+ " from MMR_PERFORMANCE_DTL  where MMR_DTL_ID like 'MMD%'";*/

//			" SELECT CASE WHEN MAX(MMR_DTL_ID) IS NULL THEN 'MMD00001' ELSE rpad(MAX(MMR_DTL_ID),'3','MMD')||  lpad(cast(cast((SUBSTRING(MAX(MMR_DTL_ID),4)) as int)+1 as text),5,'0') END as MMRDTLID   FROM MMR_PERFORMANCE_DTL      where MMR_DTL_ID like 'MMD%' ";
			" select CASE WHEN MAX(MMR_DTL_ID) IS NULL THEN 'MMD0000001' else 'MMD' || lpad( (coalesce(max( substring(MMR_DTL_ID, 4)::int),0)+1)::text,7,'0') end MMRDTLID from MMR_PERFORMANCE_DTL where MMR_DTL_ID like 'MMD%' ";
	final static String insertMMRHdr = " insert into MMR_PERFORMANCE (MMR_ID,pol,pod,MMR_MONTH,MMR_YEAR,CUST_NAME, "
			+ " ETY_CUMULATIVE,LDN_CUMULATIVE,TOTAL_CUMULATIVE,TITLE,CREATED_BY,CREATED_DT) " + " values (?,?,?,?,?,?,?,?,?,?,?,now())";

	final static String insertMMRDtl = " insert into MMR_PERFORMANCE_DTL (MMR_DTL_ID,MMR_ID,SLOT_CODE,ETY,LDN,TOTAL, "
			+ "CREATED_BY,CREATED_DT) values (?,?,?,?,?,?,?,now())";

	final static String insertMMRHdr1 = " insert into MMR_PERFORMANCE (MMR_ID,pol,pod,MMR_MONTH,MMR_YEAR,CUST_NAME, "
			+ " ETY_CUMULATIVE,LDN_CUMULATIVE,TOTAL_CUMULATIVE,TITLE,CREATED_BY,CREATED_DT,total_JV,non_JV,JV_SHARE,SSF_SHARE) "
			+ " values (?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?)";

	final static String insertMMRHdr3 = " insert into MMR_PERFORMANCE (MMR_ID,pol,pod,MMR_MONTH,MMR_YEAR,CUST_NAME, "
			+ " ETY_CUMULATIVE,LDN_CUMULATIVE,TOTAL_CUMULATIVE,TITLE,CREATED_BY,CREATED_DT,total_JV,non_JV,JV_SHARE,SSF_SHARE,VSL_VOYAGE,SAILING_DATE) "
			+ " values (?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?)";

	final static String insertMMRHdr4 = " insert into MMR_PERFORMANCE (MMR_ID,pol,pod,MMR_MONTH,MMR_YEAR,CUST_NAME, "
			+ " ETY_CUMULATIVE,LDN_CUMULATIVE,TOTAL_CUMULATIVE,TITLE,CREATED_BY,CREATED_DT,VSL_VOYAGE,SAILING_DATE) " + " values (?,?,?,?,?,?,?,?,?,?,?,now(),?,?)";

	
	final static String insertMMRHdr5 = " insert into MMR_PERFORMANCE (MMR_ID,pol,pod,MMR_MONTH,MMR_YEAR,CUST_NAME, "
			+ " ETY_CUMULATIVE,LDN_CUMULATIVE,TOTAL_CUMULATIVE,TITLE,CREATED_BY,CREATED_DT,total_JV,non_JV,JV_SHARE,SSF_SHARE,VSL_VOYAGE,SAILING_DATE,separte_report) "
			+ " values (?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?)";

	final static String insertMMRHdr6 = " insert into MMR_PERFORMANCE (MMR_ID,pol,pod,MMR_MONTH,MMR_YEAR,CUST_NAME, "
			+ " ETY_CUMULATIVE,LDN_CUMULATIVE,TOTAL_CUMULATIVE,TITLE,CREATED_BY,CREATED_DT,VSL_VOYAGE,SAILING_DATE,separte_report) " + " values (?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?)";

	final static String insertMMRHdr7 = " insert into MMR_PERFORMANCE (MMR_ID,pol,pod,MMR_MONTH,MMR_YEAR,CUST_NAME, "
			+ " ETY_CUMULATIVE,LDN_CUMULATIVE,TOTAL_CUMULATIVE,TITLE,CREATED_BY,CREATED_DT,SAILING_DATE,VSL_VOYAGE,separte_report,"
			+ "total_containers,teus,weight) " + " values (?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?)";
	
	final static String insertMMRDtl7 = " insert into MMR_PERFORMANCE_DTL (MMR_DTL_ID,MMR_ID,SLOT_CODE,ETY,LDN,TOTAL, "
			+ "CREATED_BY,CREATED_DT,port,twenty,forty) values (?,?,?,?,?,?,?,now(),?,?,?)";

	
	final static String MMR_codequery1 = " select distinct(hdr.MMR_ID) as mmr_id,coalesce(hdr.TOTAL_JV,'0') as total_jv,coalesce(hdr.NON_JV,'0') as non_jv,coalesce(hdr.JV_SHARE,'0') as jv_share,	coalesce(hdr.SSF_SHARE,'0') as ssf_share, coalesce(hdr.TOTAL_CUMULATIVE,'0') as TOTAL_CUMULATIVE from MMR_PERFORMANCE hdr,MMR_PERFORMANCE_DTL dtl where hdr.MMR_ID=dtl.MMR_ID ";

	final static String query = " select dtl.MMR_ID as mmr_id,hdr.CUST_NAME as  CUST_NAME ,POL as POL,hdr.POD as POD ,hdr.MMR_MONTH as MMR_MONTH,hdr.MMR_YEAR as MMR_YEAR,dtl.SLOT_CODE as SLOT_CODE,dtl.ETY as ETY,dtl.LDN as LDN,dtl.TOTAL as TOTAL  from MMR_PERFORMANCE hdr,MMR_PERFORMANCE_DTL dtl where CUST_NAME not in ('-') and hdr.MMR_ID=dtl.MMR_ID  ";

	final static String MMR_codequery = "select distinct   mmr_id from view_competitor_performance hdr where CUST_NAME  not in ('-') and separate_report <>'YES'  ";

	final static String mmr_Details_fls = " select MMR_ID,CUST_NAME,POL,POD,TO_CHAR(TO_DATE(MMR_MONTH, 'MM'), 'MONTH') AS MMR_MONTH,MMR_YEAR,SLOT_CODE,coalesce(ETY,'0') as ETY,coalesce(LDN,'0') as LDN,coalesce(TOTAL,'0') as TOTAL,coalesce(TOTAL_JV,'0') as TOTAL_JV,coalesce(NON_JV,'0') as NON_JV,coalesce(JV_SHARE,'0') as JV_SHARE,coalesce(SSF_SHARE,'0') as SSF_SHARE, coalesce(VSL_VOYAGE,'-') as VSL_VOYAGE,coalesce(SAILING_DATE,'-') as SAILING_DATE,mmr_fpod,mmr_sector from view_competitor_performance hdr where CUST_NAME not in ('-') and ( ETY not in ('0') or LDN not in ('0') or Total not in ('0')) ";
	 
	final static String exportDataNew = " select hdr.MMR_ID MMR_ID,TO_CHAR(TO_DATE(MMR_MONTH, 'MM'), 'MONTH') AS MMR_MONTH,MMR_YEAR,CUST_NAME,SLOT_CODE,POL,POD,coalesce(ETY,'0') ETY,coalesce(LDN,'0') LDN, "+
	 " coalesce((case when TITLE like  ('%GALEX SERVICE%') or TITLE like ('%MILAHA SERVICE%')  then TEUS else TOTAL end),'0') as teus, 	coalesce(TOTAL_CONTAINERS,'0') TOTAL_CONTAINERS,coalesce(WEIGHT,'0') WEIGHT,TITLE,coalesce(port,'-') port,coalesce(TWENTY::bigint,'0') TWENTY,coalesce(FORTY::bigint,'0') FORTY,coalesce(VSL_VOYAGE,'-') VSL_VOYAGE,coalesce(SAILING_DATE,'-') SAILING_DATE,SEPARTE_REPORT from mmr_performance hdr "+
	 " inner join mmr_performance_dtl d on hdr.MMR_ID=d.MMR_ID	where SEPARTE_REPORT='YES'  ";

	final static String mmr_Details = " select MMR_ID,CUST_NAME,POL,POD,TO_CHAR(TO_DATE(MMR_MONTH, 'MM'), 'MONTH') AS MMR_MONTH,MMR_YEAR,SLOT_CODE,sum(ETY) as ETY,sum(LDN) as LDN,sum(TOTAL) as TOTAL,coalesce(TOTAL_JV,'0') as TOTAL_JV,coalesce(NON_JV,'0') as NON_JV,coalesce(JV_SHARE,'0') as JV_SHARE,coalesce(SSF_SHARE,'0') as SSF_SHARE,coalesce(TOTAL_CUMULATIVE,'0') as TOTAL_CUMULATIVE from view_competitor_performance  hdr where CUST_NAME  not in ('-') ";

	final static String slot_query = " select distinct slot_code from view_competitor_performance hdr where CUST_NAME  not in ('-')  and mmr_id in  ";

	final static String insertMMRHdr_cmn = " insert into MMR_PERFORMANCE (MMR_ID,pol,pod,mmr_fpod,mmr_sector,MMR_MONTH,MMR_YEAR,CUST_NAME, "
			+ " ETY_CUMULATIVE,LDN_CUMULATIVE,TOTAL_CUMULATIVE,TITLE,CREATED_BY,CREATED_DT) " + " values (?,?,?,?,?,?,?,?,?,?,?,?,?,now())";
	
}
