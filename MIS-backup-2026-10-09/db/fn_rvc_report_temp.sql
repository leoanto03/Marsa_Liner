CREATE OR REPLACE FUNCTION public.fn_rvc_report_temp(p_vessel_id text, p_voyage_id text, p_sch_start text, p_sch_end text)
 RETURNS TABLE(voyage_id text, sector_name text, vessel_name text, vessel_code text, completion_date text, commence_date text, activity_name text, vessel_optr text, total_teus numeric, total_full numeric, total_empty numeric, total_focons numeric, total_docon numeric, rv_days numeric, total_folscons numeric, total_fohscons numeric, total_fovlscons numeric, total_domgocons numeric, port_rotation text, proformadays numeric)
 LANGUAGE plpgsql
AS $function$
BEGIN
PERFORM set_config('datestyle', 'DMY', true);

RETURN QUERY


WITH voyage_data AS (
    SELECT 
        v.voyage_id,
        v.vessel_id,
        v.sch_start_date,
        v.sch_end_date
    FROM voyage v
    WHERE

	(NULLIF($1, '') IS NULL 
            OR v.vessel_id = $1)
    
    AND 

    (NULLIF($2, '') IS NULL 
            OR v.voyage_id = $2)

    AND (
        NULLIF($3, '') IS NULL
        OR v.sch_start_date >= 
    CASE 
        WHEN NULLIF($3, '') IS NOT NULL 
        THEN to_timestamp($3, 'DD/MM/YYYY HH24:MI')
        ELSE v.sch_start_date
    END
    )

    AND (
        NULLIF($4, '') IS NULL
        OR v.sch_end_date <= 
    CASE 
        WHEN NULLIF($4, '') IS NOT NULL 
        THEN to_timestamp($4, 'DD/MM/YYYY HH24:MI')
        ELSE v.sch_end_date
    END
    )
)

SELECT
    vsl.voyage_id::TEXT,
    vsl.sector_name::TEXT,
    vsl.vessel_name::TEXT,
    vsl.vessel_code::TEXT,
    COALESCE(
        to_char(vsl.completion_date::timestamp, 'dd/mm/yyyy hh24:mi:ss'),
        ''
    )::TEXT AS completion_date,
    COALESCE(
        to_char(vsl.commence_date::timestamp, 'dd/mm/yyyy hh24:mi:ss'),
        ''
    )::TEXT AS commence_date,
    act.activity_name::TEXT,
    v.vessel_optr::TEXT,
    teus.total_teus,
   (teus.laden20 + teus.laden40) as total_full,
   (teus.empty20 + teus.empty40) as total_empty,
    bunker.total_focons,
    bunker.total_docon,
	floor(vsl.total_no_voy_days::numeric) as rv_days,
    bunker.total_folscons,
    bunker.total_fohscons,
    bunker.total_fovlscons::numeric,
    bunker.total_domgocons,
    pr.port_rotation::TEXT,
    COALESCE(NULLIF(v.proforma_days,'')::numeric,'0.0') as proformaDays

FROM voyage_data vd

LEFT JOIN fn_statement_vsl_particulars(vd.voyage_id) vsl
       ON vsl.voyage_id = vd.voyage_id

LEFT JOIN voyage v  
       ON v.voyage_id = vd.voyage_id

LEFT JOIN activity_master act  
       ON act.activity_code = v.activity_code

LEFT JOIN (
    SELECT
        ls.voyage_id,
        COALESCE(SUM(ls.no_of_teus),0)::numeric AS total_teus,sum(D20+R20+OOG20+RI20+IMCO_20)::numeric as laden20, sum((D40+D45+R40+OOG40+RI40+IMCO_40)*2+ls.oog_slot_loss)::numeric as laden40, sum(M20)::numeric as empty20, sum(M40+M45)*2::numeric as empty40
    FROM loading_summary ls
    WHERE ls.approved_by IS NOT NULL
    GROUP BY ls.voyage_id
) teus 
       ON teus.voyage_id = vd.voyage_id

LEFT JOIN LATERAL (
    SELECT
        COALESCE(SUM(focons::numeric),0)::numeric     AS total_focons,
        COALESCE(SUM(docon::numeric),0)::numeric      AS total_docon,
        COALESCE(SUM(folscons::numeric),0)::numeric   AS total_folscons,
        COALESCE(SUM(fohscons::numeric),0)::numeric   AS total_fohscons,
        COALESCE(SUM(fovlscons::numeric),0)::numeric  AS total_fovlscons,
        COALESCE(SUM(domgocons::numeric),0)::numeric  AS total_domgocons
    FROM vw_get_bunker_stock_values(vd.voyage_id)
) bunker ON TRUE

LEFT JOIN (
    SELECT
        prr.voyage_id,
        string_agg(prr.port_rotation, ', ') AS port_rotation
    FROM vw_voayge_port_rotation prr
    GROUP BY prr.voyage_id
) pr 
       ON pr.voyage_id = vd.voyage_id

ORDER BY vsl.completion_date;

END;
$function$

