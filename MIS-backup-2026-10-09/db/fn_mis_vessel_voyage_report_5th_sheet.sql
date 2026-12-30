CREATE OR REPLACE FUNCTION public.fn_mis_vessel_voyage_report_5th_sheet(p_company_code text, p_from_date text, p_to_date text)
 RETURNS TABLE(main_order integer, vessel_order integer, sub_order integer, vessel_name text, particulars text, usd numeric, aed numeric)
 LANGUAGE plpgsql
AS $function$
BEGIN

RETURN QUERY

WITH base_raw AS (
    SELECT 
        substring(gl.sub_group_code,1,1)::int AS grp,
        gl.vessel_code,
        gl.voyage_code,
        SUM(COALESCE(gl.credit,0) - COALESCE(gl.debit,0)) AS usd_val
    FROM general_ledger gl
    WHERE null_or_empty(gl.vessel_code) = false
      AND substring(gl.sub_group_code,1,1)::int IN (4,7)
      AND gl.company_code = p_company_code
      AND gl.ledger_dt BETWEEN 
            TO_DATE(p_from_date,'dd/mm/yyyy') 
        AND TO_DATE(p_to_date,'dd/mm/yyyy')
    GROUP BY gl.sub_group_code, gl.vessel_code, gl.voyage_code
),

base AS (
    SELECT 
        CASE 
            WHEN br.vessel_code = 'MRNEP' THEN 'Marsa Neptune'
            WHEN br.vessel_code = 'MAVY'  THEN 'Marsa Victory'
            WHEN br.vessel_code = 'MARZ'  THEN 'Marsa Zenith'
            WHEN br.vessel_code = 'MARI'  THEN 'Marsa Ivy'
            WHEN br.vessel_code = 'MRVI'  THEN 'Marsa Virgo'
            ELSE 'Outsourced Vessels'
        END AS vessel_name_calc,

        br.voyage_code,

        CASE 
            WHEN br.vessel_code = 'MRNEP' THEN 1
            WHEN br.vessel_code = 'MAVY'  THEN 2
            WHEN br.vessel_code = 'MARZ'  THEN 3
            WHEN br.vessel_code = 'MARI'  THEN 4
            WHEN br.vessel_code = 'MRVI'  THEN 5
            ELSE 6
        END AS vessel_order,

        SUM(CASE WHEN br.grp = 4 THEN br.usd_val ELSE 0 END) AS revenue_val,
        SUM(CASE WHEN br.grp = 7 THEN br.usd_val ELSE 0 END) AS cost_val

    FROM base_raw br
    GROUP BY br.vessel_code, br.voyage_code
),

final_data AS (
    SELECT 
        3 AS main_order,
        b.vessel_order,

        ROW_NUMBER() OVER (
            PARTITION BY b.vessel_name_calc
            ORDER BY b.voyage_code
        )::INT AS sub_order,

        b.vessel_name_calc AS vessel_name,
        '   V.' || b.voyage_code AS particulars,

        (b.revenue_val - b.cost_val) AS profit_usd,
        ROUND((b.revenue_val - b.cost_val) * 3.6725, 2) AS profit_aed

    FROM base b
),

total_row AS (
    SELECT 
        3 AS main_order,
        999 AS vessel_order,
        999 AS sub_order,
        'Total Voyage profitability' AS vessel_name,
        NULL::text AS particulars,

        SUM(fd.profit_usd) AS profit_usd,
        ROUND(SUM(fd.profit_usd) * 3.6725, 2) AS profit_aed
    FROM final_data fd
)

SELECT 
    fd.main_order,
    fd.vessel_order,
    fd.sub_order,
    fd.vessel_name,
    fd.particulars,
    fd.profit_usd AS usd,   -- ✅ map to output
    fd.profit_aed AS aed
FROM final_data fd

UNION ALL

SELECT 
    tr.main_order,
    tr.vessel_order,
    tr.sub_order,
    tr.vessel_name,
    tr.particulars,
    tr.profit_usd AS usd,
    tr.profit_aed AS aed
FROM total_row tr

ORDER BY main_order, vessel_order, sub_order;

END;
$function$

