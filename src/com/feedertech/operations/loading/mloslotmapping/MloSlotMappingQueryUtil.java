package com.feedertech.operations.loading.mloslotmapping;

public class MloSlotMappingQueryUtil {

	public static final String SELECT_MLO_SHORT_NAME = "SELECT " + "mlo_code as id, " + "mlo_short_name as text " + "FROM " + "mlo_master "
			+ "WHERE " + "mlo_short_name IS NOT NULL and mlo_active = 'Y' " + "ORDER BY " + "mlo_short_name";

	public static final String SELECT_MLO_SLOT_MAPPING_BY_MLO_CODE = "SELECT " + "port_iso_code as portIsoCode, " + "mlo_iso_code as mloIsoCode, "
			+ "port_iso_code as tempportIsoCode, " + "mlo_iso_code as tempMloIsoCode, " + "'true' as isEdit " + "FROM " + "mlo_slot_mapping "
			+ "WHERE " + "mlo_code= ? " + "and slot_code = ?";

	public static final String INSERT_MLO_SLOT_MAPPING = "INSERT " + "INTO " + "mlo_slot_mapping " + "(mlo_code, " + "port_iso_code, "
			+ "mlo_iso_code, " + "created_by, " + "created_dt," + "slot_code) " + "VALUES " + "(?, ?, ?, ?, now(),?)";

	public static final String UPDATE_MLO_SLOT_MAPPING = "UPDATE " + "mlo_slot_mapping " + "SET " + "port_iso_code = ?, " + "mlo_iso_code = ? "
			+ "WHERE " + "mlo_code = ? " + "AND port_iso_code = ? " + "AND mlo_iso_code = ? " + "AND slot_code = ?";

	/*
	 * public static final String getPortIsoCode(String userPort) { String
	 * SELECT_PORT_ISO_CODE = "select " + "port_iso_code " + "FROM " +
	 * "port_master " + "WHERE " + "port_iso_code IS NOT NULL "; if (userPort !=
	 * null) { SELECT_PORT_ISO_CODE += " AND port_code in (" + userPort + ")"; }
	 * SELECT_PORT_ISO_CODE += "ORDER BY " + "port_iso_code "; return
	 * SELECT_PORT_ISO_CODE; }
	 */
	public static final String getPortIsoCode(String userPort) {
		String SELECT_PORT_ISO_CODE = "select " + "port_code " + "FROM " + "port_master " + "WHERE " + "port_code IS NOT NULL ";
		if (userPort != null) {
			SELECT_PORT_ISO_CODE += " AND port_code in (" + userPort + ")";
		}
		SELECT_PORT_ISO_CODE += "ORDER BY " + "port_code ";
		return SELECT_PORT_ISO_CODE;
	}

	public static final String DELETE_MLO_SLOT_MAPPING = "DELETE " + "FROM " + "mlo_slot_mapping " + "WHERE " + "port_iso_code = ? "
			+ "AND mlo_iso_code = ? " + "AND mlo_code = ? " + "AND slot_code = ?";

	public static final String SELECT_MLO_SLOT_MAPPING_BY_PORT_ISO_CODE = "SELECT " + "distinct m.mlo_short_name, "
			+ "msm.mlo_iso_code as mloIsoCode, " + "msm.port_iso_code as portIsoCode " + "FROM " + "mlo_slot_mapping msm, " + "mlo_master m "
			+ "WHERE " + "msm.mlo_code = m.mlo_code " + "AND msm.port_iso_code= ?";

	public static final String DELETE_MLO_SLOT_MAPPING_BY_PORT_ISO_CODE = "DELETE " + "FROM " + "mlo_slot_mapping " + "WHERE " + "port_iso_code = ? ";

	public static final String SELECT_SLOT_LIST = "select " + "mlo_code AS id, " + "mlo_short_name as text " + "from mlo_master " + "where "
			+ "SLOT_TYPE = 'Y'";
}
