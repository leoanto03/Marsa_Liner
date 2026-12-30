package com.feedertech.mis.chairmanDashboard;

public final class ChairmanDashboardQueryUtil {

	private ChairmanDashboardQueryUtil() {
	}

	/*
	 * Port calls of each own vessel's current voyage (voyage.third_party = 'S').
	 * Current voyage = the vessel's latest voyage whose first call (ETA of the first
	 * non next-voyage row) is on or before :asOn and not older than :maxAgeDays.
	 * ETB / ETD come from the schedule the same way as the Vessel Position report:
	 * ETA + berth hours, then + stay hours. ATA = arrived harbour (else anchored,
	 * else berthed); ATD = departure report BOSP, COSP, then sailed (the BOSP/COSP
	 * value is used only when it lies near the sailed time, as in that report).
	 */
	public static final String CURRENT_VOYAGE_CALLS = "with ownv as (\n"
			+ "    select v.voyage_id, v.vessel_id,\n"
			+ "           (select min(vp.eta) from voyage_port vp\n"
			+ "             where vp.voyage_id = v.voyage_id and coalesce(vp.is_next_voyage, 'N') <> 'Y') as first_eta\n"
			+ "    from voyage v\n"
			+ "    where v.third_party = 'S'\n"
			+ "),\n"
			+ "cur as (\n"
			+ "    select distinct on (o.vessel_id) o.vessel_id, o.voyage_id\n"
			+ "    from ownv o\n"
			+ "    where o.first_eta <= cast(:asOn as timestamp)\n"
			+ "      and o.first_eta >= cast(:asOn as timestamp) - interval '1 day' * :maxAgeDays\n"
			+ "    order by o.vessel_id, o.first_eta desc, o.voyage_id desc\n"
			+ ")\n"
			+ "select c.vessel_id, vm.vessel_name, vm.imo_no, c.voyage_id,\n"
			// Capacity is the EFFECTIVE TEUs (vessel_master.vessel_capacity, "Effective capacity in
			// TEUs @ 14 MT/TEU" on the Vessel Master screen), not the nominal slot count -- that is
			// what the vessel can actually carry and what the rest of the app measures against.
			// Rounded to an integer here because the caller's parseInt strips the decimal point.
			// Falls back to nominal only when a vessel has no effective capacity recorded.
			+ "       coalesce(nullif(round(vm.vessel_capacity)::int, 0),\n"
			+ "                nullif(regexp_replace(coalesce(vm.nominal_teus, ''), '[^0-9]', '', 'g'), '')::int) as capacity_teus,\n"
			+ "       vp.port_sequence as seq, vp.from_port_id as port_code, vp.eta,\n"
			+ "       vp.eta + interval '1 hour' * coalesce(vp.berth_hour, 0) + interval '1 minute' * coalesce(vp.berth_min, 0)\n"
			+ "              + interval '1 hour' * coalesce(vp.stay_hrs, 0) + interval '1 minute' * coalesce(vp.stay_min, 0) as etd,\n"
			+ "       a.ata, a.atb, d.atd\n"
			+ "from cur c\n"
			+ "join vessel_master vm on vm.vessel_code = c.vessel_id\n"
			+ "join voyage_port vp on vp.voyage_id = c.voyage_id and coalesce(vp.is_next_voyage, 'N') <> 'Y'\n"
			+ "left join lateral (\n"
			+ "    select coalesce(ar.vessel_arrived_harbour, ar.anchored, ar.berthed) as ata, ar.berthed as atb\n"
			+ "    from vessel_arrival_hdr ar\n"
			+ "    where ar.voyage_id = vp.voyage_id and ar.to_port = vp.from_port_id\n"
			+ "      and trim(ar.port_sequence) = vp.port_sequence::text\n"
			+ "    order by ar.created_date desc nulls last\n"
			+ "    limit 1) a on true\n"
			+ "left join lateral (\n"
			+ "    select case when dp.bosp_dt between dp.vessel_sailed - interval '12 hours' and dp.vessel_sailed + interval '3 days' then dp.bosp_dt\n"
			+ "                when dp.cosp between dp.vessel_sailed - interval '12 hours' and dp.vessel_sailed + interval '3 days' then dp.cosp\n"
			+ "                else coalesce(dp.vessel_sailed, dp.bosp_dt, dp.cosp) end as atd\n"
			+ "    from vessel_departure_hdr dp\n"
			+ "    where dp.voyage_no = vp.voyage_id and dp.port_id = vp.from_port_id\n"
			+ "      and trim(dp.port_sequence) = vp.port_sequence::text\n"
			+ "    order by dp.created_dt desc nulls last\n"
			+ "    limit 1) d on true\n"
			+ "order by vm.vessel_name, c.voyage_id, vp.port_sequence";

	/*
	 * TEUs loaded / discharged per port call of one voyage, from the same function
	 * the Voyage Profitability report uses. Rows include the next-voyage ('Y') calls
	 * so cargo carried over can be accounted for.
	 */
	public static final String ROB_DETAILS = "select pol, pol_seq, loadteus, discteus, robteus, is_next_voyage\n"
			+ "from voyage_rob_details(:voyageId)";

	/*
	 * The last 60 noon reports of each vessel up to :asOn, oldest first. Noon
	 * reports arrive by vessel sync (noon_report_hdr), not through the app.
	 */
	public static final String RECENT_NOON_REPORTS = "select x.vessel_code, x.report_date, x.location, x.destination, x.eta,\n"
			+ "       x.latitude, x.langitude, x.true_course, x.avg_speed, x.total_distance_to_go\n"
			+ "from (\n"
			+ "    select n.*, row_number() over (partition by n.vessel_code\n"
			+ "                                   order by n.report_date desc, n.created_on desc) as rn\n"
			+ "    from noon_report_hdr n\n"
			+ "    where n.vessel_code in (:vesselCodes)\n"
			+ "      and n.report_date <= cast(:asOn as date)\n"
			+ ") x\n"
			+ "where x.rn <= 60\n"
			+ "order by x.vessel_code, x.report_date, x.rn desc";

	/* port_geo is created by the setup script; until then the screen still works, without pins. */
	public static final String CHECK_PORT_GEO_READY = "select to_regclass('public.port_geo') is not null";

	/*
	 * Display name, country and coordinates of each port code. A terminal code
	 * (NSICT, YEACT, ...) falls back to the row of its UN/LOCODE (port_iso_code).
	 */
	public static final String PORTS_WITH_GEO = "select pm.port_code,\n"
			+ "       coalesce(g1.port_name, g2.port_name, nullif(trim(pm.port_desc), ''), pm.port_code) as port_name,\n"
			+ "       c.country_name,\n"
			+ "       coalesce(g1.latitude, g2.latitude) as latitude,\n"
			+ "       coalesce(g1.longitude, g2.longitude) as longitude\n"
			+ "from port_master pm\n"
			+ "left join port_geo g1 on g1.port_code = pm.port_code\n"
			+ "left join port_geo g2 on g2.port_code = pm.port_iso_code\n"
			+ "left join country_master c on c.country_id = pm.country_id\n"
			+ "where pm.port_code in (:portCodes)";

	public static final String PORTS_WITHOUT_GEO = "select pm.port_code,\n"
			+ "       coalesce(nullif(trim(pm.port_desc), ''), pm.port_code) as port_name,\n"
			+ "       c.country_name,\n"
			+ "       cast(null as numeric) as latitude,\n"
			+ "       cast(null as numeric) as longitude\n"
			+ "from port_master pm\n"
			+ "left join country_master c on c.country_id = pm.country_id\n"
			+ "where pm.port_code in (:portCodes)";
}
