package com.feedertech.salesmktg.porttariff;

public class PortTariffQueryUtil {

	public static String CHARGES_TYPE = "select distinct CHARGE_CODE chargescode,CHARGE_NAME chargesname from PORT_CHARGE_TYPES where STATUS = 'Y' order by CHARGE_NAME";

	public static String CURRENCY = "select CURRENCY_CODE currency ,CURRENCY_CODE as id,CURRENCY_CODE as text from CURRENCY_MASTER";

	public static String SLAB_ON = "select PARAM_CODE slabCode,PARAM_DESC slabDesc from TARIFF_PARAMETERS where PARAM_DESC  not Like 'GRT & %' order by PRAM_TYPE_ID";

	public static String SEARCH_PORT_TARIFF = "select PORT_TARIFF_SK id,PORT port,PORT_CHARGE_TYPE chargeType,CURRENCY_CODE currency,SLAB_ON slabOn,CHARGE_ON chargeOn,to_char(VALID_FROM,'dd/mm/yyyy') as validFrom,to_char(VALID_TO,'dd/mm/yyyy') as validTo ,DISPLAY_ORDER,direct_calculation,service_tax_Calc serviceTax,rebate" + " from PORT_TARIFF_CALC  ptc ";

	public static String VIEW_PORT_TARIFF = "select * from (select PORT_TARIFF_SK id,PORT port,PORT_CHARGE_TYPE chargeType,CURRENCY_CODE currency,SLAB_ON slabOn,CHARGE_ON chargeOn,to_char(VALID_FROM,'dd/mm/yyyy') as validFrom,to_char(VALID_TO,'dd/mm/yyyy') as validTo ,DISPLAY_ORDER,direct_calculation from PORT_TARIFF_CALC order by PORT_TARIFF_SK desc) a where  PORT=? and validTo IS NULL";
	public static String GET_SLABON = "select max(PORT_TARIFF_SK),CHARGE_ON from port_tariff_details where PORT_TARIFF_SK=? group by CHARGE_ON";

	public static String GET_PORTCHARGE = "select PORT_TARIFF_SK,RANGE_FROM  as \"from\" ,RANGE_TO as \"to\" ,CHARGE_PER_UNIT chargeunit,MIN_CHARGE minimum,CHARGE_ON slabon,IS_INCREAMENTAL increamental,'false' isActive from port_tariff_details where PORT_TARIFF_SK=? and CHARGE_ON=?";

	public static String GET_PORTCHARGE_NEW = "select * from PORT_TARIFF_DETAILS_CALC where PORT_TARIFF_SK=? order by RANGE_FROM ";

	public static String DELETE_TARIFF = "delete from PORT_TARIFF_CALC where PORT= ? ";
	public static String DELETE_TARIFF_NEW = "delete from PORT_TARIFF_CALC where port_tariff_sk= ? ";

	public static String DELETE_TARIFF_DETAILS = "delete from PORT_TARIFF_DETAILS_CALC where port_tariff_sk in (select port_tariff_sk from PORT_TARIFF_CALC where PORT= ?) ";
	public static String DELETE_TARIFF_DETAILS_NEW = "delete from PORT_TARIFF_DETAILS_CALC where port_tariff_sk =? ";

	public static String GENERATE_ID = "select coalesce(max(port_tariff_sk), 0)+1 from PORT_TARIFF_CALC";

	public static String GENERATE_OLD_ID = "select  coalesce(max(port_tariff_sk), 0) from PORT_TARIFF_CALC where PORT_CHARGE_TYPE= ? and PORT=?";

	public static String INSERT_PORTTARIFF = "insert into PORT_TARIFF_CALC(PORT_TARIFF_SK,PORT,PORT_CHARGE_TYPE,VALID_FROM,CURRENCY_CODE,CHARGE_ON,DISPLAY_ORDER,direct_calculation,service_tax_Calc,rebate) values(?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?)";

	public static String INSERT_PORTTARIFF_DETAILS = "insert into PORT_TARIFF_DETAILS_CALC(PORT_TARIFF_SK,RANGE_FROM,RANGE_TO,CHARGE_PER_UNIT,MIN_CHARGE,CHARGE_ON,is_increamental) values(?,?,?,?,?,?,?)";

	public static String INSERT_PORTTARIFF_CALC = "  insert into PORT_TARIFF_DETAILS_CALC (PORT_TARIFF_SK,USE_SLAB,RANGE_FROM,RANGE_TO,   " + "  CHARGE_PER_UNIT,SLAB_ON1,SLAB_ON2,Operation1,Operation2,type,direct_value,SLAB_ON3,OPERATION3,minimum_value)  values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String COPY_PORTTARIFF = "INSERT INTO PORT_TARIFF_DETAILS_CALC(PORT_TARIFF_SK,USE_SLAB,RANGE_FROM,RANGE_TO,CHARGE_PER_UNIT,SLAB_ON1,SLAB_ON2,SLAB_ON3,Operation1,Operation2,Operation3,type,minimum_value)  SELECT ?,USE_SLAB,RANGE_FROM,RANGE_TO, CHARGE_PER_UNIT,SLAB_ON1,SLAB_ON2,SLAB_ON3,Operation1,Operation2,Operation3,type,minimum_value " + " FROM PORT_TARIFF_DETAILS_CALC where PORT_TARIFF_SK=?";

	public static String UPDATE_PERVIOUS_RECORD = "update PORT_TARIFF_CALC set  " + " VALID_TO=to_date(?,'dd/mm/yyyy')-1" + " where PORT_TARIFF_SK in (select max(PORT_TARIFF_SK) from PORT_TARIFF_CALC where PORT_CHARGE_TYPE= ? and PORT=?) ";

	public static String selectChargeName = " select count(*) from PORT_CHARGE_TYPES " + " where upper(REPLACE( CHARGE_NAME,' ','')) = ";

	public static String geChargeTypeCode = "SELECT CASE WHEN MAX(CHARGE_CODE) IS NULL THEN 'CT001'  ELSE  'CT' ||   lpad(cast((max(to_number(substr(CHARGE_CODE,3),'999999999999'))+1) as text),3,'0') END FROM PORT_CHARGE_TYPES";
  public static final String UPDATE_PORTTARIFF =  "UPDATE PORT_TARIFF_CALC SET " + 
		    "PORT = ?, " + 
		    "PORT_CHARGE_TYPE = ?, " + 
		    "VALID_FROM = to_date(?, 'dd/mm/yyyy'), " + 
		    "VALID_TO = to_date(?, 'dd/mm/yyyy'), " +
		    "CURRENCY_CODE = ?, " + 
		    "CHARGE_ON = ?, " + 
		    "DISPLAY_ORDER = ?, " + 
		    "direct_calculation = ?, " + 
		    "service_tax_Calc = ?, " + 
		    "REBATE = ? " + 
		    "WHERE PORT_TARIFF_SK = CAST(? AS bigint)";
	public static String insertChargeType = "insert into PORT_CHARGE_TYPES (CHARGE_CODE,CHARGE_NAME,CHARGE_DESC," + "STATUS,CREATED_BY,CREATED_DT) values(?,?,?,?,?,now()) ";
	
 public static String UPDATE_PORTTARIFF_CALC = "UPDATE PORT_TARIFF_DETAILS_CALC SET "+ "USE_SLAB = ?, "+ "RANGE_FROM = ?, "+ "RANGE_TO = ?, "+ "CHARGE_PER_UNIT = ?, "+ "SLAB_ON1 = ?, "+ "SLAB_ON2 = ?, "+ "Operation1 = ?, "+ "Operation2 = ?, "+ "type = ?, "+ "direct_value = ?, "+ "SLAB_ON3 = ?, "+ "OPERATION3 = ?, "+ "minimum_value = ? "+ "WHERE PORT_TARIFF_SK = CAST(? AS bigint)";

	public static String  ESTIMATE_VOYAGE_CLOSE="select count(*) from voyagecompletiondate where completion_date >=to_date(?,'dd/mm/YYYY') "
			+ " and voyage_id in (select voyage_id  from voyage_port where from_port_id =? "
			+ "  and is_next_voyage='N') and (status ='A' or status='PA')";

	public static final String GET_NEXT_DISPLAY_ORDER = "select coalesce(max(display_order), 0) + 1 as nextDisplayOrder from port_tariff_calc ptc where ptc.port = ? and ptc.valid_to is null";
	
	public static final String HAS_EFFECTIVE_DATE_CONFLICT = "select coalesce((select to_date(?, 'dd/MM/yyyy') <= valid_from::date from port_tariff_calc ptc where ptc.port = ? and ptc.port_charge_type = ? order by ptc.valid_from desc limit 1), false)";

}
