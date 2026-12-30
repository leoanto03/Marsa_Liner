package com.feedertech.commercial.spca.vesselinformation;

public class VesselInformationQueryUtil {
	
	public static final String GET_VESSEL_INFO_LIST = "select a.VESSEL_INFO_ID as vesselInfoId,a.VESSEL_ID as vesselCode,b.vessel_name as vesselName,"
			+ " a.TCP_SPEED as tcpSpeed,a.NO_OF_REEFER as noOfReefer, "
			+ " a.ME_CONSUMPTION as meCons,a.AUX1_CONSUMPTION as aux1Cons,a.AUX2_CONSUMPTION as aux2Cons,a.AUX3_CONSUMPTION as aux3Cons, "
			+ " a.BOILER as boiler, a.FO_PER_DAY as fo , a. MGO as mgo, "
			+ " a.CONSUMPTION_TYPE as consumptionType from VESSEL_INFO_DTL a, vessel_master b WHERE "
			+ " a.VESSEL_ID=b.VESSEL_CODE  order by VESSEL_INFO_ID desc";
	public static final String GET_VESSEL_INFOS =  "select vessel_info_id,vessel_id as vesselCode,tcp_speed,ME_CONSUMPTION,AUX1_CONSUMPTION,AUX2_CONSUMPTION,AUX3_CONSUMPTION,no_of_reefer,BOILER,FO_PER_DAY,MGO,consumption_type from vessel_info_dtl where VESSEL_INFO_ID=?";;
	public static final String SAVE_VESSEL_INFO_LIST = " insert into vessel_info_dtl(VESSEL_INFO_ID,VESSEL_ID,TCP_SPEED,ME_CONSUMPTION,AUX1_CONSUMPTION,AUX2_CONSUMPTION,AUX3_CONSUMPTION,NO_OF_REEFER,BOILER,FO_PER_DAY,MGO,CONSUMPTION_TYPE,CREATED_BY,CREATED_DT) " + " values(?,?,?,?,?,?,?,?,?,?,?,?,?,now())";

	public static final String GET_VESSEL_INFO_ID = "select max(VESSEL_INFO_ID)+1 from vessel_info_dtl";
	public static final String GET_VESSEL_INFO = "select vessel_info_id,vessel_id ,tcp_speed,nvl(ME_CONSUMPTION,0.0)as ME_CONSUMPTION,nvl(AUX1_CONSUMPTION,0.0) as AUX1_CONSUMPTION,nvl(AUX2_CONSUMPTION,0.0) AUX2_CONSUMPTION,nvl(AUX3_CONSUMPTION,0.0) as AUX3_CONSUMPTION,nvl(no_of_reefer,0.0) as no_of_reefer,nvl(BOILER,0.0) as BOILER,nvl(FO_PER_DAY,0.0) as FO_PER_DAY,nvl(MGO,0.0) as MGO ,consumption_type from vessel_info_dtl where VESSEL_INFO_ID=?";
	public static final String UPDATE_VESSEL_INFO = "update vessel_info_dtl set VESSEL_ID=?,TCP_SPEED=?,ME_CONSUMPTION=?,AUX1_CONSUMPTION=?,AUX2_CONSUMPTION=?,AUX3_CONSUMPTION=?,NO_OF_REEFER=?,BOILER=?,FO_PER_DAY=?,MGO=?,CONSUMPTION_TYPE=?,modified_by=?,modified_dt=now() " + " where VESSEL_INFO_ID=?";

}
