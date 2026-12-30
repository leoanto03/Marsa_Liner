package com.feedertech.finance.controlscreen.jvtariffcategory;

public class JvTariffCategoryQueryUtil {

	public static String GET_CATEGORY = "select distinct  trim(MLO_CATEGORY) id,trim(MLO_CATEGORY) as  text from mlo_master where  MLO_ACTIVE='Y' AND MLO_CATEGORY is not null and MLO_CATEGORY<>''";

	public static String GET_JV_TARIFF_DATA = "SELECT JV_TARIFF_NO JVTariffNo,to_char(JV_TARIFF_DT,'dd/mm/yyyy') dataOfIssues,JV_TARIFF_PARTNER_ID jvpartner, "
			+ "JV_TARIFF.JV_TYPE jvType, VESSEL,VOYAGE,JV_TYPE_MASTER.JV_TYPE_NAME jvPartnerName ,JV_TARIFF.customer jvCategory "
			+ "FROM JV_TARIFF  LEFT JOIN JV_TYPE_MASTER ON JV_TYPE_MASTER.JV_TYPE_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID "
			+ "where JV_TARIFF.active='Y' and JV_TARIFF_NO like 'JVTG%'";

	public static String GET_JV_PARTNER = " select JV_TYPE_CODE as id,JV_TYPE_NAME as text from JV_TYPE_MASTER ";

	public static String GET_PORT = " select distinct port_id from sector_port " + "where sector_id = ? ";

	public static String GET_SURCHARGE = " select sur_code,sur_name " + " from surcharge_master  order by TRID ";

	public static String JV_TARIFF_NUMBER = "SELECT CASE WHEN MAX(JV_TARIFF_NO) IS NULL THEN 'MJVTG0001'  ELSE 'MJVTG' || lpad(CAST((max(to_number(substr(JV_TARIFF_NO,5),'999999999999'))+1 ) AS TEXT),(case when length(cast(cast((SUBSTRING(MAX(JV_TARIFF_NO),6)) as int)+1 as text))>4 then length(cast(cast((SUBSTRING(MAX(JV_TARIFF_NO),6)) as int)+1 as text)) else 4  end),'0') END As JVNUMBER FROM JV_TARIFF  where JV_TARIFF_NO like 'MJVTG%'  ";

	public static String INSERT_JV_TARIFF = "  INSERT INTO JV_TARIFF (JV_TARIFF_NO,JV_TARIFF_DT,JV_TARIFF_PARTNER_ID,JV_TYPE, "
			+ " VESSEL,VOYAGE,ACTIVE,CREATED_BY,CREATED_DT,customer) " + " VALUES (?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?,now(),?)";

	public static String UPDATE_JV_TARIFF = "UPDATE  JV_TARIFF set JV_TARIFF_DT=to_date(?,'dd-mm-yy')," + " JV_TARIFF_PARTNER_ID=?,JV_TYPE=?,"
			+ "vessel=?,voyage=?,active=?,modified_by=?,modified_dt=now(),customer=? where JV_TARIFF_NO=?";

	public static String FIND_SURCHARGE_CODE = "select sur_code from surcharge_master where sur_name=upper(?)";

	public static String INSERT_CONTAINER_CHARGES = " insert into JV_TARIFF_CONTAINER_CHARGES (JV_TARIFF_NO,JVT_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String INSERT_PORT_PAIR = " INSERT INTO JV_TARIFF_PORT_PAIR (JVT_ID,JV_TARIFF_NO,POL,POD,SECTOR,VALID_FROM,VALID_TILL,remarks,slot,is_tbl,tbl_special,jv_sub_slot) VALUES(?,?,?,?,?,to_date(?,'dd-mm-yy'),to_date(?,'dd-mm-yy'),?,?,?,?,?) ";

	public static String GET_CHARGES_SUR = "  select JV_TARIFF_NO,JVT_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45 ,R20,R40,OOG20,OOG40,RI20,RI40 from (select  JV_TARIFF_NO,JVT_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40" + " from JV_TARIFF_CONTAINER_CHARGES qc ,"
			+ " surcharge_master sm WHERE JV_TARIFF_NO=?  and JVT_ID=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE) a ";

	public static String GET_JV_HEADER = "SELECT JV_TARIFF_NO,to_char(JV_TARIFF_DT,'dd/mm/yyyy') jvTariffDT,JV_TARIFF_PARTNER_ID,JV_TYPE,VESSEL,VOYAGE,VENDOR_NAME,JV_TARIFF.customer  FROM JV_TARIFF  "
			+ " LEFT JOIN vendor_master ON vendor_master.VENDOR_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID WHERE JV_TARIFF_NO=?";

	public static String GET_JV_PORT_PAIR = "SELECT JVT_ID,JV_TARIFF_NO,POL,POD,to_char(VALID_FROM,'dd/mm/yyyy') VALID_FROM, to_char(VALID_TILL,'dd/mm/yyyy') VALID_TILL,SECTOR,JV_TARIFF_PORT_PAIR.remarks,JV_TARIFF_PORT_PAIR.slot FROM JV_TARIFF_PORT_PAIR  WHERE JV_TARIFF_NO=? ORDER BY JVT_ID";

	public static String GET_SURCHARGE_Defalut = " select sur_code,sur_name "
			+ " from surcharge_master where (sur_name like 'OF%' or  sur_desc like 'REEFER SURCHARGE' or sur_name like 'IMCO')  and active='Y'  order by TRID ";

	public static String GET_SURCHARGE_NDefalut = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='N' order by TRID ";

	public static String DELETE_CONTAINER = " delete from JV_TARIFF_CONTAINER_CHARGES " + " where JV_TARIFF_NO=? ";

	public static String DELETE_PORT_PAIR = " delete from JV_TARIFF_PORT_PAIR where JV_TARIFF_NO = ? ";

	public static String DELETE_JV_TARIFF = "update JV_TARIFF set active='N'" + " where JV_TARIFF_NO = ? ";

	public static String CHECK_JV_PARTNER = " select JV_TYPE_CODE as id from JV_TYPE_MASTER where JV_TYPE_NAME like ? ";

	public static String CHECK_CATEGORY = "select distinct  MLO_CATEGORY id from mlo_master where  MLO_ACTIVE='Y' AND MLO_CATEGORY is not null and MLO_CATEGORY=?";
	public static String getSubSlot = "select mlo_code ,mlo_short_name  from mlo_master where is_sub_slot = 'Y'  and MLO_active='Y'  and mlo_short_name=?   order by mlo_short_name";
}
