CREATE OR REPLACE FUNCTION public.fn_mis_vessel_voyage_report_4th_sheet_new(p_company_code text, p_from_date text, p_to_date text)
 RETURNS TABLE(main_order integer, vessel_order integer, sub_order integer, rev_type text, vessel_name text, particulars text, usd numeric, aed numeric)
 LANGUAGE plpgsql
AS $function$
BEGIN

RETURN QUERY

WITH base_raw AS (
    SELECT 
        substring(gl.sub_group_code,1,1)::int AS grp,

        CASE 
            WHEN substring(gl.sub_group_code,1,1)::int = 4 THEN 'REVENUE'
            WHEN substring(gl.sub_group_code,1,1)::int = 7 THEN 'COST OF REVENUE'
        END AS rev_type,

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
    GROUP BY 
        gl.sub_group_code,
        gl.vessel_code,
        gl.voyage_code
),

base AS (
    SELECT 
        br.grp,
        br.rev_type,

        CASE 
            WHEN br.vessel_code = 'MRNEP' THEN 'Marsa Neptune'
            WHEN br.vessel_code = 'MAVY'  THEN 'Marsa Victory'
            WHEN br.vessel_code = 'MARZ'  THEN 'Marsa Zenith'
            WHEN br.vessel_code = 'MARI'  THEN 'Marsa Ivy'
            WHEN br.vessel_code = 'MRVI'  THEN 'Marsa Virgo'
            ELSE 'Outsourced Vessels'
        END AS vessel_name_calc,

        br.voyage_code,
        SUM(br.usd_val) AS usd_val,

        CASE 
            WHEN br.vessel_code = 'MRNEP' THEN 1
            WHEN br.vessel_code = 'MAVY'  THEN 2
            WHEN br.vessel_code = 'MARZ'  THEN 3
            WHEN br.vessel_code = 'MARI'  THEN 4
            WHEN br.vessel_code = 'MRVI'  THEN 5
            ELSE 6
        END AS vessel_order

    FROM base_raw br
    GROUP BY 
        br.grp,
        br.rev_type,
        br.vessel_code,
        br.voyage_code,
        vessel_name_calc
),

final_data AS (
    SELECT 
        CASE WHEN b.grp = 4 THEN 1 ELSE 2 END AS main_order,
        b.vessel_order,

        ROW_NUMBER() OVER (
            PARTITION BY b.grp, b.vessel_name_calc
            ORDER BY b.voyage_code
        )::INT AS sub_order,

        b.rev_type,                     -- ✅ NEW COLUMN
        b.vessel_name_calc AS vessel_name,
        '   V.' || b.voyage_code AS particulars,

        b.usd_val AS usd,
        ROUND(b.usd_val * 3.6725, 2) AS aed

    FROM base b
)

SELECT *
FROM final_data
ORDER BY main_order, vessel_order, sub_order;

END;
$function$

