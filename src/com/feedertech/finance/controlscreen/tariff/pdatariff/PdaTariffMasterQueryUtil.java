package com.feedertech.finance.controlscreen.tariff.pdatariff;

public class PdaTariffMasterQueryUtil {

	public static final String GET_LIST = "select m.pda_tariff_id as pdaTariffId, m.vessel_code as vesselCode, v.vessel_name as vesselName, "
			+ " m.port_code as portCode, m.terminal_code as terminalCode, to_char(m.validity_from,'DD/MM/YYYY') as validityFrom, "
			+ " to_char(m.validity_to,'DD/MM/YYYY') as validityTo, m.currency_code as currencyCode, "
			+ " (select coalesce(sum(d.amount),0) from pda_tariff_cost_detail d where d.pda_tariff_id = m.pda_tariff_id) as grandTotal "
			+ " from pda_tariff_master m left join vessel_master v on v.vessel_code = m.vessel_code "
			+ " order by m.pda_tariff_id desc limit ? offset ?";

	public static final String GET_BY_ID = "select m.pda_tariff_id as pdaTariffId, m.vessel_code as vesselCode, v.vessel_name as vesselName, "
			+ " m.port_code as portCode, m.terminal_code as terminalCode, to_char(m.validity_from,'DD/MM/YYYY') as validityFrom, "
			+ " to_char(m.validity_to,'DD/MM/YYYY') as validityTo, m.currency_code as currencyCode, "
			+ " m.port_tariff_file_name as portTariffFileName, m.calc_excel_file_name as calcExcelFileName, "
			+ " m.changes_file_name as changesFileName "
			+ " from pda_tariff_master m left join vessel_master v on v.vessel_code = m.vessel_code "
			+ " where m.pda_tariff_id = ?";

	/* Inactive cost types are still returned here, so saved records keep showing them. */
	public static final String GET_DETAILS = "select d.cost_type_id as costTypeId, t.cost_type_name as costTypeName, "
			+ " t.is_active as isActive, d.amount as amount "
			+ " from pda_tariff_cost_detail d join pda_tariff_cost_type t on t.cost_type_id = d.cost_type_id "
			+ " where d.pda_tariff_id = ? order by d.line_no";

	public static final String GET_VESSEL = "select vessel_code as id, vessel_code||'-'||vessel_name as text "
			+ " from vessel_master where vessel_active = 'Y' order by vessel_name";

	public static final String GET_PORT = "select distinct p.port_code as id, p.port_code as text "
			+ " from voyage v join voyage_port vp on vp.voyage_id = v.voyage_id "
			+ " join port_master p on p.port_code = vp.from_port_id "
			+ " where v.vessel_id = ? order by 1";

	public static final String GET_CURRENCY = "select currency_code as id, currency_code as text "
			+ " from currency_master order by currency_code";

	public static final String COUNT_CURRENCY = "select count(*) from currency_master where currency_code = ?";

	public static final String GET_ACTIVE_COST_TYPE = "select cost_type_id as costTypeId, cost_type_name as costTypeName "
			+ " from pda_tariff_cost_type where is_active = 'Y' order by cost_type_id";

	public static final String COUNT_COST_TYPE_NAME = "select count(*) from pda_tariff_cost_type where upper(cost_type_name) = ?";

	public static final String INSERT_COST_TYPE = "insert into pda_tariff_cost_type (cost_type_name, remarks, is_active, created_by) "
			+ " values (?, ?, ?, ?)";

	/* Held until the transaction ends, so two users cannot pass the duplicate check together. */
	public static final String LOCK_TARIFF_KEY = "select pg_advisory_xact_lock(hashtext(?))";

	public static final String FIND_OVERLAP = "select to_char(validity_from,'DD/MM/YYYY')||' to '||to_char(validity_to,'DD/MM/YYYY') from pda_tariff_master "
			+ " where vessel_code = ? and port_code = ? and pda_tariff_id <> ? "
			+ " and validity_from <= to_date(?,'DD/MM/YYYY') and validity_to >= to_date(?,'DD/MM/YYYY') order by pda_tariff_id limit 1";

	public static final String INSERT_MASTER = "insert into pda_tariff_master "
			+ " (vessel_code, port_code, terminal_code, validity_from, validity_to, currency_code, created_by) "
			+ " values (?, ?, ?, to_date(?,'DD/MM/YYYY'), to_date(?,'DD/MM/YYYY'), ?, ?) returning pda_tariff_id";

	public static final String UPDATE_MASTER = "update pda_tariff_master set vessel_code = ?, port_code = ?, terminal_code = ?, "
			+ " validity_from = to_date(?,'DD/MM/YYYY'), validity_to = to_date(?,'DD/MM/YYYY'), currency_code = ?, "
			+ " modified_by = ?, modified_dt = now() where pda_tariff_id = ?";

	/* The cost rows go with it (ON DELETE CASCADE). */
	public static final String DELETE_MASTER = "delete from pda_tariff_master where pda_tariff_id = ?";

	public static final String DELETE_DETAILS = "delete from pda_tariff_cost_detail where pda_tariff_id = ?";

	public static final String INSERT_DETAIL = "insert into pda_tariff_cost_detail "
			+ " (pda_tariff_id, cost_type_id, line_no, amount, created_by) values (?, ?, ?, ?, ?)";

	public static final String UPDATE_PORT_TARIFF_FILE = "update pda_tariff_master set port_tariff_file_name = ?, "
			+ " port_tariff_file_path = ?, modified_by = ?, modified_dt = now() where pda_tariff_id = ?";

	public static final String UPDATE_CALC_EXCEL_FILE = "update pda_tariff_master set calc_excel_file_name = ?, "
			+ " calc_excel_file_path = ?, modified_by = ?, modified_dt = now() where pda_tariff_id = ?";

	public static final String UPDATE_CHANGES_FILE = "update pda_tariff_master set changes_file_name = ?, "
			+ " changes_file_path = ?, modified_by = ?, modified_dt = now() where pda_tariff_id = ?";
}
