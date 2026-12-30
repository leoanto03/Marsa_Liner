-- New-client data cleanup. Run ONLY on the cloned database, after taking a backup.
-- Removes rows only: no table, view, function, constraint, key or trigger is dropped or altered.
-- No CASCADE. This version COMMITS: the rows are removed as soon as it runs without error.
-- 1) Put the clone's database name in v_target_db below.

BEGIN;
SET LOCAL lock_timeout = '10s';

DO $$
DECLARE
    v_target_db text := 'PUT_CLONE_DB_NAME_HERE';

    -- Must exist as tables, otherwise the script stops.
    v_keep text[] := ARRAY[
        'stack_usage', 'stack_cost', 'stack_tbl', 'company_master', 'port_master',
        'payer_master', 'sector_master', 'vessel_master', 'user_master', 'employee_master',
        'user_rights_new', 'designation_rights', 'form_master_new', 'form_property', 'property_master',
        'company_user', 'menu_master', 'module_master', 'designation_master',
        'department_master', 'sector_port', 'sector_group_master', 'sector_group_detail_master',
        'country_master', 'currency_master', 'container_type_master', 'bunker_type',
        'port_charge_types', 'document_type', 'claim_type', 'risk_type', 'type_master',
        'distance_master', 'account_head_master', 'group_head_master', 'sub_group_acct_master',
        'account_attribute_mapping', 'tds_nature_master', 'finyear_defn'];

    -- Kept if they exist as tables; otherwise reported and skipped (views are never truncated).
    v_optional text[] := ARRAY[
        'week_date', 'sys_const', 'tax_service_mapping', 'payment_master', 'def_table',
        'disbursement_acct_exp_type', 'tariff_parameters', 'port_country_gmt',
        'monthly_perf_acct_map', 'surcharge_master', 'container_type', 'activity_master',
        'misc_activity_type', 'direct_billing_misc_activity_type', 'tax', 'tax_subtax',
        'tds_tax', 'freight_tax', 'vat_hdr', 'vessel_info_dtl', 'vessel_service_master',
        'port_terminal', 'location_master', 'code_standard', 'jv_type_master',
        'jv_type_definition', 'dashboard_master', 'folder_library', 'country_level_user',
        'region_level_user', 'super_user', 'module_head', 'support_team', 'support_team_users',
        'invoice_issuer_profile', 'invoice_issuer_bank_detail', 'exchange_rate_table',
        'cargo_type', 'stuffing_type', 'acct_head_master', 'customer_type', 'sub_tax',
        'ap_vat_mapping', 'sg_account_attribute_mapping', 'm_container_type',
        'phc_container_type', 'con_type', 'employment_type', 'insurance_type_master',
        'insurance_status_master', 'legal_stage', 'risk_reference', 'party_liable_master',
        'asset_category', 'item_category', 'depreciation_appreciation_methods',
        'bunkerplatts_fuelcode_mapping', 'dashboard_master_type', 'dashboard_widget',
        'dashboard_widget_access', 'kpi_categories', 'kpi_grade_interpretation'];

    -- Sequences the code calls by name for tables being cleared (stack_* left out on purpose).
    v_sequences text[] := ARRAY[
        'avg_code_seq','bl_global_seq','booking_detail_id_seq','booking_header_id_seq',
        'br_refno_app','cbp_draft_no_seq','cost_code_seq','cust_rate_req_seq',
        'dg_slot_msg_dtl_seq','dis_msg_dtl_seq','dis_msg_hdr_id_seq','discharge_sumary_id_seq',
        'fc_advice_no_seq','ficy_id_seq','journalvoucher_hdr_seq',
        'loading_correction_mail_sent_seq','loading_id_seq','mail_sent_bunker_feedback_seq',
        'mail_sent_seq','performance_tracker_tracker_id_seq','pia_id','pia_reason_id',
        'preplan_cal_code_seq','prov_book_dtl_id_seq','prov_book_req_id_seq','quotation_seq',
        'rod_cod_req_rod_id_seq','salesforecast_report_forecast_id_seq','schedule_mail_log_seq',
        'slot_msg_dtl_seq','slot_msg_hdr_id_seq','terr_rev_code_seq',
        'territory_allocation_code_seq','territory_code_seq','trans_detail_id_seq',
        'trans_dis_load_id_seq','trans_header_id_seq','voyage_est_seq'];

    v_missing  text;
    v_blocking text;
    v_targets  text;
    v_count    int;
    r          record;
BEGIN
    IF current_database() <> v_target_db OR current_database() = 'MARSA_LINER' THEN
        RAISE EXCEPTION 'Stopped: connected to "%". Set v_target_db to the clone; MARSA_LINER is refused.', current_database();
    END IF;

    -- Every preserved name must be a real table in public.
    SELECT string_agg(k, ', ') INTO v_missing
    FROM unnest(v_keep) AS k
    WHERE NOT EXISTS (SELECT 1 FROM pg_class c
                      WHERE c.relnamespace = 'public'::regnamespace
                        AND c.relname = k AND c.relkind IN ('r','p'));
    IF v_missing IS NOT NULL THEN
        RAISE EXCEPTION 'Stopped: not a table in public (check the name): %', v_missing;
    END IF;

    FOR r IN SELECT k FROM unnest(v_optional) AS k
             WHERE NOT EXISTS (SELECT 1 FROM pg_class c
                               WHERE c.relnamespace = 'public'::regnamespace
                                 AND c.relname = k AND c.relkind IN ('r','p')) LOOP
        RAISE NOTICE 'not a table, skipped: %', r.k;
    END LOOP;

    -- From here on v_keep holds every preserved table that exists.
    v_keep := v_keep || ARRAY(SELECT c.relname::text FROM pg_class c
                              WHERE c.relnamespace = 'public'::regnamespace
                                AND c.relkind IN ('r','p') AND c.relname = ANY (v_optional));

    CREATE TEMP TABLE _clear ON COMMIT DROP AS
    SELECT c.oid, c.relname, c.relkind
    FROM pg_class c
    WHERE c.relnamespace = 'public'::regnamespace
      AND c.relkind IN ('r','p')
      AND NOT c.relispartition
      AND c.relname <> ALL (v_keep)
      AND NOT EXISTS (SELECT 1 FROM pg_depend d
                      WHERE d.classid = 'pg_class'::regclass AND d.objid = c.oid AND d.deptype = 'e');

    -- A preserved table with a foreign key into a cleared table needs a decision, not CASCADE.
    SELECT string_agg(format('%s -> %s (%s)', f.conrelid::regclass, f.confrelid::regclass, f.conname), E'\n')
      INTO v_blocking
    FROM pg_constraint f
    JOIN _clear t ON t.oid = f.confrelid
    JOIN pg_class p ON p.oid = f.conrelid
    WHERE f.contype = 'f' AND p.relnamespace = 'public'::regnamespace AND p.relname = ANY (v_keep);
    IF v_blocking IS NOT NULL THEN
        RAISE EXCEPTION E'Stopped: preserved tables reference tables to be cleared:\n%', v_blocking;
    END IF;

    SELECT count(*),
           string_agg(format('%s public.%I', CASE WHEN relkind = 'r' THEN 'ONLY' ELSE '' END, relname),
                      ', ' ORDER BY relname)
      INTO v_count, v_targets
    FROM _clear;

    FOR r IN SELECT relname FROM _clear ORDER BY relname LOOP
        RAISE NOTICE 'clear: %', r.relname;
    END LOOP;

    EXECUTE 'TRUNCATE TABLE ' || v_targets || ' RESTART IDENTITY RESTRICT';

    FOR r IN SELECT s AS seq FROM unnest(v_sequences) AS s
             WHERE EXISTS (SELECT 1 FROM pg_class c
                           WHERE c.relnamespace = 'public'::regnamespace
                             AND c.relname = s AND c.relkind = 'S') LOOP
        EXECUTE format('ALTER SEQUENCE public.%I RESTART', r.seq);
        RAISE NOTICE 'sequence restarted: %', r.seq;
    END LOOP;

    -- Materialized views keep old rows until refreshed.
    FOR r IN SELECT schemaname, matviewname FROM pg_matviews LOOP
        RAISE NOTICE 'after COMMIT run: REFRESH MATERIALIZED VIEW %.%;', r.schemaname, r.matviewname;
    END LOOP;

    RAISE NOTICE '% tables cleared, % preserved.', v_count, cardinality(v_keep);
END
$$;

COMMIT;
