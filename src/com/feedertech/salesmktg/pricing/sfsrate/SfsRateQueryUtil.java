package com.feedertech.salesmktg.pricing.sfsrate;

/**
 * SQL for the SFS Rate screen (customer-wise minimum rate filing).
 *
 * Mirrors the MRG queries in {@code TariffQueryUtil} but every statement is
 * scoped by customer (mlo_master.mlo_code) held on sfs_header.
 */
public class SfsRateQueryUtil {

	/* ---------------------------------------------------------------- list */

	public static final String GET_LIST =
			  " SELECT h.sfs_no                                     AS sfsNo, "
			+ "        h.mlo_code                                   AS mloCode, "
			+ "        m.mlo_short_name                             AS mloShortName, "
			+ "        m.mlo_name                                   AS mloName, "
			+ "        p.spp_id                                     AS sppId, "
			+ "        p.pol                                        AS pol, "
			+ "        p.pod                                        AS pod, "
			+ "        coalesce(p.sector, '')                       AS sector, "
			+ "        coalesce(s.sector_name, '')                  AS sectorName, "
			+ "        pol_port.port_name                           AS polName, "
			+ "        pod_port.port_name                           AS podName, "
			+ "        to_char(p.valid_from, 'dd/mm/yyyy')          AS validFrom, "
			+ "        to_char(p.valid_till, 'dd/mm/yyyy')          AS validTill, "
			+ "        to_char(h.sfs_dt, 'dd/mm/yyyy')              AS sfsDate, "
			+ "        h.active                                     AS active, "
			+ "        h.created_by                                 AS createdBy, "
			+ "        to_char(h.created_dt, 'dd/mm/yyyy')          AS createdDate "
			+ " FROM   sfs_header h "
			+ "        JOIN sfs_port_pair p ON p.sfs_no = h.sfs_no "
			+ "        LEFT JOIN mlo_master m ON m.mlo_code = h.mlo_code "
			+ "        LEFT JOIN sector_master s ON s.sector_code = p.sector "
			+ "        LEFT JOIN port_master pol_port ON pol_port.port_code = p.pol "
			+ "        LEFT JOIN port_master pod_port ON pod_port.port_code = p.pod "
			+ " WHERE  p.active = 'Y' ";

	public static final String LIST_ORDER = " ORDER BY h.created_dt DESC, h.sfs_no DESC, p.spp_id ";

	/** Appended to {@link #GET_LIST} one fragment at a time -- keep the leading space. */
	public static final String FILTER_SFS_NO      = " AND h.sfs_no = :sfsNo ";
	public static final String FILTER_MLO         = " AND h.mlo_code = :mloCode ";
	public static final String FILTER_POL         = " AND p.pol = :pol ";
	public static final String FILTER_POD         = " AND p.pod = :pod ";
	public static final String FILTER_SECTOR      = " AND p.sector = :sector ";
	public static final String FILTER_VALID_ON    = " AND to_date(:validOn, 'dd/mm/yyyy') BETWEEN p.valid_from AND p.valid_till ";

	/* -------------------------------------------------------------- header */

	public static final String NEXT_SFS_NO =
			  " SELECT 'SFS' || lpad((coalesce(max(substring(sfs_no, 4)::int), 0) + 1)::text, 7, '0') AS sfsNo "
			+ " FROM   sfs_header "
			+ " WHERE  sfs_no LIKE 'SFS%' ";

	public static final String CHECK_SFS_EXISTS =
			" SELECT count(*) FROM sfs_header WHERE sfs_no = :sfsNo ";

	public static final String INSERT_HEADER =
			  " INSERT INTO sfs_header (sfs_no, mlo_code, sfs_dt, created_by, created_dt, active) "
			+ " VALUES (:sfsNo, :mloCode, now(), :userId, now(), 'Y') ";

	public static final String UPDATE_HEADER =
			  " UPDATE sfs_header "
			+ " SET    mlo_code = :mloCode, modified_by = :userId, modified_dt = now(), active = :active "
			+ " WHERE  sfs_no = :sfsNo ";

	public static final String DELETE_HEADER =
			" DELETE FROM sfs_header WHERE sfs_no = :sfsNo ";

	public static final String FETCH_HEADER =
			  " SELECT h.sfs_no                                     AS sfsNo, "
			+ "        h.mlo_code                                   AS mloCode, "
			+ "        m.mlo_short_name                             AS mloShortName, "
			+ "        m.mlo_name                                   AS mloName, "
			+ "        to_char(h.sfs_dt, 'dd/mm/yyyy')              AS sfsDate, "
			+ "        h.active                                     AS active, "
			+ "        coalesce(GET_EMPNAME(h.created_by), '')       AS createdBy, "
			+ "        coalesce(to_char(h.created_dt, 'dd/mm/yyyy'), '') AS createdDate, "
			+ "        coalesce(GET_EMPNAME(h.modified_by), '')      AS modifiedBy, "
			+ "        coalesce(to_char(h.modified_dt, 'dd/mm/yyyy'), '') AS modifiedDate "
			+ " FROM   sfs_header h "
			+ "        LEFT JOIN mlo_master m ON m.mlo_code = h.mlo_code "
			+ " WHERE  h.sfs_no = :sfsNo ";

	/* ----------------------------------------------------------- port pair */

	public static final String GET_MAX_PORT_PAIR_ID =
			" SELECT coalesce(max(spp_id), 0) FROM sfs_port_pair WHERE sfs_no = :sfsNo ";

	public static final String INSERT_PORT_PAIR =
			  " INSERT INTO sfs_port_pair (spp_id, sfs_no, pol, pod, sector, valid_from, valid_till, active, remarks) "
			+ " VALUES (:sppId, :sfsNo, :pol, :pod, :sector, to_date(:validFrom, 'dd/mm/yyyy'), to_date(:validTill, 'dd/mm/yyyy'), 'Y', :remarks) ";

	public static final String FETCH_PORT_PAIR =
			  " SELECT p.spp_id                                     AS sppId, "
			+ "        p.pol                                        AS pol, "
			+ "        p.pod                                        AS pod, "
			+ "        coalesce(p.sector, '')                       AS sector, "
			+ "        to_char(p.valid_from, 'dd/mm/yyyy')          AS validFrom, "
			+ "        to_char(p.valid_till, 'dd/mm/yyyy')          AS validTill, "
			+ "        p.active                                     AS active, "
			+ "        p.remarks                                    AS remarks "
			+ " FROM   sfs_port_pair p "
			+ " WHERE  p.sfs_no = :sfsNo "
			+ "   AND  p.active = 'Y' "
			+ " ORDER BY p.spp_id ";

	public static final String DELETE_PORT_PAIR =
			" DELETE FROM sfs_port_pair WHERE sfs_no = :sfsNo ";

	public static final String DELETE_ONE_PORT_PAIR =
			" DELETE FROM sfs_port_pair WHERE sfs_no = :sfsNo AND spp_id = :sppId ";

	/**
	 * A customer may not have two overlapping rate sheets for the same port pair
	 * on the same sector. Sector is part of the key, so the same lane may carry
	 * a different floor per sector; blank counts as its own value, which is what
	 * allows one catch-all sheet alongside sector-specific ones. Excludes the
	 * sheet being edited.
	 */
	public static final String CHECK_DUPLICATE_PORT_PAIR =
			  " SELECT count(*) "
			+ " FROM   sfs_port_pair p "
			+ "        JOIN sfs_header h ON h.sfs_no = p.sfs_no "
			+ " WHERE  h.mlo_code = :mloCode "
			+ "   AND  p.pol = :pol "
			+ "   AND  p.pod = :pod "
			+ "   AND  coalesce(p.sector, '') = coalesce(:sector, '') "
			+ "   AND  p.active = 'Y' "
			+ "   AND  (p.valid_from, p.valid_till) OVERLAPS "
			+ "        (to_date(:validFrom, 'dd/mm/yyyy'), to_date(:validTill, 'dd/mm/yyyy')) "
			+ "   AND  h.sfs_no <> :sfsNo ";

	/* ------------------------------------------------------------- charges */

	public static final String INSERT_CHARGES =
			  " INSERT INTO sfs_container_charges (sfs_no, spp_id, surcharge_id, "
			+ "        m20, m40, m45, d20, d40, d45, oog20, oog40, r20, r40, ri20, ri40, trans_port_id, nil_val) "
			+ " VALUES (:sfsNo, :sppId, :surchargeId, "
			+ "        :m20, :m40, :m45, :d20, :d40, :d45, :oog20, :oog40, :r20, :r40, :ri20, :ri40, :transPortId, :nilVal) ";

	public static final String FETCH_CHARGES =
			  " SELECT c.surcharge_id                                AS surchargeId, "
			+ "        s.sur_name                                    AS surName, "
			+ "        c.m20, c.m40, c.m45, c.d20, c.d40, c.d45, "
			+ "        c.r20, c.r40, c.oog20, c.oog40, c.ri20, c.ri40, "
			+ "        coalesce(c.nil_val, '')                       AS nilVal "
			+ " FROM   sfs_container_charges c "
			+ "        JOIN surcharge_master s ON s.sur_code = c.surcharge_id "
			+ " WHERE  c.sfs_no = :sfsNo "
			+ "   AND  c.spp_id = :sppId "
			+ " ORDER BY s.trid ";

	public static final String DELETE_CHARGES =
			" DELETE FROM sfs_container_charges WHERE sfs_no = :sfsNo ";

	public static final String DELETE_CHARGES_FOR_PAIR =
			" DELETE FROM sfs_container_charges WHERE sfs_no = :sfsNo AND spp_id = :sppId ";

	/* ----------------------------------------------------- CRR integration */

	/**
	 * The rate sheet that applies to a CRR line: same customer, same port pair,
	 * and the CRR validity window sitting inside the sheet's own window.
	 *
	 * Sector is optional on the sheet. A blank sector is a catch-all that covers
	 * every sector on the lane; a filled one only covers requests raised on that
	 * sector. Where both exist the sector-specific sheet wins, which is what the
	 * first ORDER BY term does. Passing no sector matches catch-alls only.
	 */
	private static final String SECTOR_MATCH =
			  "   AND  (coalesce(p.sector, '') = '' OR p.sector = :sector) ";

	private static final String SECTOR_PREFERENCE =
			  " ORDER BY (CASE WHEN p.sector = :sector THEN 0 ELSE 1 END), p.valid_from DESC ";

	public static final String GET_SFS_NO_FOR_CRR =
			  " SELECT p.sfs_no AS sfsNo, p.spp_id AS sppId, coalesce(p.sector, '') AS sector "
			+ " FROM   sfs_port_pair p "
			+ "        JOIN sfs_header h ON h.sfs_no = p.sfs_no "
			+ " WHERE  h.mlo_code = :mloCode "
			+ "   AND  h.active = 'Y' "
			+ "   AND  p.active = 'Y' "
			+ "   AND  p.pol = :pol "
			+ "   AND  p.pod = :pod "
			+ SECTOR_MATCH
			+ "   AND  p.valid_from <= to_date(:validFrom, 'dd/mm/yyyy') "
			+ "   AND  p.valid_till >= to_date(:validTill, 'dd/mm/yyyy') "
			+ SECTOR_PREFERENCE
			+ " LIMIT 1 ";

	/** Same as {@link #GET_SFS_NO_FOR_CRR} but for a single effective date. */
	public static final String GET_SFS_NO_FOR_DATE =
			  " SELECT p.sfs_no AS sfsNo, p.spp_id AS sppId, coalesce(p.sector, '') AS sector "
			+ " FROM   sfs_port_pair p "
			+ "        JOIN sfs_header h ON h.sfs_no = p.sfs_no "
			+ " WHERE  h.mlo_code = :mloCode "
			+ "   AND  h.active = 'Y' "
			+ "   AND  p.active = 'Y' "
			+ "   AND  p.pol = :pol "
			+ "   AND  p.pod = :pod "
			+ SECTOR_MATCH
			+ "   AND  to_date(:effectiveDate, 'dd/mm/yyyy') BETWEEN p.valid_from AND p.valid_till "
			+ SECTOR_PREFERENCE
			+ " LIMIT 1 ";

	/* -------------------------------------------------------- master lists */

	public static final String GET_MLO_LIST =
			  " SELECT mlo_code AS id, mlo_short_name || ' - ' || mlo_name AS text, mlo_name AS mloName "
			+ " FROM   mlo_master "
			+ " WHERE  mlo_active = 'Y' "
			+ "   AND  (null_or_empty(mlo_or_payer, 'MLO') = 'MLO' OR mlo_or_payer = 'N' OR mlo_or_payer = 'Y') "
			+ " ORDER BY mlo_short_name ";

	/** Same source the CRR Sector dropdown uses, so the codes line up. */
	public static final String GET_SECTOR_LIST =
			  " SELECT sector_code AS id, sector_code || ' - ' || sector_name AS text, sector_name "
			+ " FROM   sector_master "
			+ " ORDER BY sector_name ";

	/** Same source the CRR POL/POD dropdowns use, so the codes line up. */
	public static final String GET_PORT_LIST =
			  " SELECT DISTINCT port_code AS id, port_code || ' - ' || port_name AS text, port_name "
			+ " FROM   port_master "
			+ " WHERE  port_status = 'Y' "
			+ " ORDER BY port_name ";

	public static final String GET_SURCHARGE_LIST =
			" SELECT sur_code, sur_name FROM surcharge_master WHERE active = 'Y' ORDER BY trid ";

	public static final String FIND_SURCHARGE_CODE =
			" SELECT sur_code FROM surcharge_master WHERE TRIM(sur_name) = upper(TRIM(:surName)) ";

	/* ------------------------------------------------------------- upload */

	/** The sheet may name a customer by code or by short name -- accept either. */
	public static final String FIND_MLO_CODE =
			  " SELECT mlo_code "
			+ " FROM   mlo_master "
			+ " WHERE  mlo_active = 'Y' "
			+ "   AND  (upper(TRIM(mlo_code)) = upper(TRIM(:customer)) "
			+ "         OR upper(TRIM(mlo_short_name)) = upper(TRIM(:customer))) "
			+ " LIMIT 1 ";

	public static final String CHECK_PORT_EXISTS =
			" SELECT count(*) FROM port_master WHERE port_status = 'Y' AND upper(TRIM(port_code)) = upper(TRIM(:port)) ";

	public static final String CHECK_SECTOR_EXISTS =
			" SELECT count(*) FROM sector_master WHERE upper(TRIM(sector_code)) = upper(TRIM(:sector)) ";

	public static final String SAVE_UPLOAD_LOG =
			  " INSERT INTO sfs_upload_log (file_name, ip_address, row_count, sheet_count, status, remarks, uploaded_by, uploaded_date) "
			+ " VALUES (:fileName, :ipAddress, :rowCount, :sheetCount, :status, :remarks, :uploadedBy, now()) ";

	/**
	 * True once both setup scripts have been run -- the base tables, and the
	 * sector column added by setup-2026-08-17-sfs-rate-sector.sql. Neither
	 * to_regclass nor information_schema raises on something that is missing, so
	 * this is safe to call against a database at either stage: until both are in
	 * place every read short-circuits and Customer Rate Request is untouched.
	 */
	public static final String CHECK_TABLES_READY =
			  " SELECT to_regclass('public.sfs_port_pair') IS NOT NULL "
			+ "    AND EXISTS (SELECT 1 FROM information_schema.columns "
			+ "                WHERE table_schema = 'public' "
			+ "                  AND table_name   = 'sfs_port_pair' "
			+ "                  AND column_name  = 'sector') ";
}
