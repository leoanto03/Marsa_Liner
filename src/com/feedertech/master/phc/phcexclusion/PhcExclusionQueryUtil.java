package com.feedertech.master.phc.phcexclusion;

public class PhcExclusionQueryUtil {

	public static final String GET_LIST = "select id as id,mlo as mlo,lo.MLO_SHORT_NAME||'-'||lo.mlo_name  as mloshtname,sm.sector_code as sectorId,sm.SECTOR_CODE||'-'||sm.SECTOR_NAME as sectorName, "
			+ " to_char(from_date,'dd/mm/yyyy') as fromDate ,to_char(to_date, 'dd/mm/yyyy') as toDate ,string_agg(pemd.voyage_id,',') voyages from phc_exclusion_mlo pem  "
			+ " inner join mlo_master lo on  lo.mlo_code = pem.mlo inner join sector_master sm on  sm.sector_code = pem.sector  "
			+ " left join phc_exclusion_mlo_dtl pemd on pemd.phc_exclusion_mlo_id=pem.id group by pem.id,lo.MLO_SHORT_NAME||'-'||lo.mlo_name,sm.sector_code, "
			+ " sm.SECTOR_CODE||'-'||sm.SECTOR_NAME,to_char(from_date,'dd/mm/yyyy'),to_char(to_date, 'dd/mm/yyyy'),pem.created_dt order by id desc";

	public static final String GET_ID = "select id as Id from phc_exclusion_mlo";
	
	public static final String INSERT_PHC = "INSERT INTO phc_exclusion_mlo(mlo, sector,from_date,to_date,created_by,created_dt) VALUES ( ?, ?, to_date(?,'DD-MM-YYYY'), to_date(?,'DD-MM-YYYY'),?,now()) returning id";

	public static final String INSERT_PHC_PORT_INCLUSION = "insert into phc_exclusion_port_inclusion(phc_exclusion_mlo_id,polwithseq) values(?,?)";
	
	public static final String INSERT_PHC_DTL = "insert into phc_exclusion_mlo_dtl(phc_exclusion_mlo_id,vessel_code,voyage_id) values(?,?,?)";

	public static final String EDIT_PHC = "select id,mlo as mlo,lo.mlo_name as mloshtname,sm.sector_code as sectorId,sm.sector_name as sectorName,to_char(from_date,'dd/mm/yyyy') as fromDate ,to_char(to_date, 'dd/mm/yyyy') as toDate from phc_exclusion_mlo pem inner join mlo_master lo on  lo.mlo_code = pem.mlo  inner join sector_master sm on  sm.sector_code = pem.sector where id=?";

	public static final String EDIT_INCLUSION_PORT_LIST = "select unnest(string_to_array(string_agg(polwithseq,','), ',')) from phc_exclusion_port_inclusion where phc_exclusion_mlo_id=?";

	public static final String UPDATE_PHC = "update phc_exclusion_mlo set mlo =?,sector =?,from_date = to_date(?,'dd/mm/yyyy'), to_date = to_date(?,'dd/mm/yyyy') , modified_by = ? , modifed_dt = now() where id= ?" ;
	
	public static final String DELETE_PHC = "delete from phc_exclusion_mlo where id = ?";
	
	public static final String DELETE_PHC_PORT_INCLUSION = "delete from phc_exclusion_port_inclusion where phc_exclusion_mlo_id=?";

	public static final String DELETE_PHC_DTL = "delete from phc_exclusion_mlo_dtl where phc_exclusion_mlo_id=?";

	public static final String SELECT_COUNT = "select count(*) from phc_exclusion_mlo where mlo=?";

	public static final String GET_DTL_LIST = "select phc_exclusion_mlo_dtl_id as exclusionDtlId,vessel_code vesselCode,voyage_id as voyageId from phc_exclusion_mlo_dtl where phc_exclusion_mlo_id=? ";

	public static final String CHECK_DATE_OVERLAP = "select  count(*) from phc_exclusion_mlo where mlo=? and sector=? and ((to_date(?,'dd/mm/yyyy') between from_date::Date and to_date::date ) or (to_date(?,'dd/mm/yyyy') between from_date::date and to_date::Date ))";
	
	public static final String CHECK_DATE_OVERLAP_UPDATE = "select  count(*) from phc_exclusion_mlo where mlo=? and sector=? and ((to_date(?,'dd/mm/yyyy') between from_date::Date and to_date::date ) or (to_date(?,'dd/mm/yyyy') between from_date::date and to_date::Date )) and id!=?";
	
	public static final String GET_PORT_WITH_SEQ_LIST = "select distinct port_sequence||'-'||pol as id,port_sequence||'-'||pol as text,pol,port_sequence::integer From loading_summary  where mlo = ? and  billing_terms !='SWAP' and billing_terms !='Not to be Invoiced' and (pod  ='PSA' or pol='PSA') order by pol,port_sequence::integer";


}
