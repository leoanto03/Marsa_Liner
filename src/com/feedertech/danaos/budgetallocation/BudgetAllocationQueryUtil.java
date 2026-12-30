package com.feedertech.danaos.budgetallocation;

public class BudgetAllocationQueryUtil {
	public static final String GET_BUDGET_ALLOCATION_LSIT = "select vb.VESSEL_CODE as vesselCode,ves.VESSEL_NAME as vesselName,TO_CHAR(vb.FROM_DATE,'DD-MM-YYYY') as fromDate,TO_CHAR(vb.TO_DATE,'DD-MM-YYYY') as toDate " + " from DANAOS_VESSEL_BUDGETS vb inner join DANAOS_VESSEL_DATA ves on vb.VESSEL_CODE = ves.VESSEL_CODE " + " group by ves.VESSEL_NAME,vb.VESSEL_CODE,vb.FROM_DATE,vb.TO_DATE order by vb.TO_DATE desc";
	//where ves.VESSEL_CODE not in('43','47','48')
	public static final String GET_BUDGET_ALLOCATION_DTL = "select ves.VESSEL_NAME,db.BUDGET_DESCRIPTION as budgetDesc,vb.BUDGET_CODE as budgetCode," + "TO_CHAR(FROM_DATE,'DD-MM-YYYY') FROM_DATE,TO_CHAR(TO_DATE,'DD-MM-YYYY') TO_DATE,ALLOCATED_AMOUNT as allocatedAmount,FIRST_QUARTER as firstQuarterAmount," + "SECOND_QUARTER as secondQuarterAmount, THIRD_QUARTER as thirdQuarterAmount, FOURTH_QUARTER  as fourthQuarterAmount " + " from DANAOS_VESSEL_BUDGETS vb inner join DANAOS_VESSEL_DATA ves on vb.VESSEL_CODE = ves.VESSEL_CODE inner join DANAOS_DEPARTMENT_BUDGETS db on vb.BUDGET_CODE=db.BUDGET_CODE "
			+ " where ves.VESSEL_NAME=? and FROM_DATE =TO_DATE(?,'dd/mm/yyyy')  and TO_DATE =TO_DATE(?,'dd/mm/yyyy')";
	public static final String GET_BUDGET_ALLOCATION_HDR = "select ves.VESSEL_NAME as vesselName,TO_CHAR(FROM_DATE,'DD-MM-YYYY') fromDate,TO_CHAR(TO_DATE,'DD-MM-YYYY') toDate,sum(ALLOCATED_AMOUNT) as allocatedTotalAmount,sum(FIRST_QUARTER) as firstQuarterAmount," + " sum(SECOND_QUARTER) as secondQuarterAmount, sum(THIRD_QUARTER) as thirdQuarterAmount, sum(FOURTH_QUARTER)  as fourthQuarterAmount " + " from DANAOS_VESSEL_BUDGETS vb inner join DANAOS_VESSEL_DATA ves on vb.VESSEL_CODE = ves.VESSEL_CODE inner join DANAOS_DEPARTMENT_BUDGETS db on vb.BUDGET_CODE=db.BUDGET_CODE "
			+ " where ves.VESSEL_NAME=? and FROM_DATE =TO_DATE(?,'dd/mm/yyyy')  and TO_DATE =TO_DATE(?,'dd/mm/yyyy') " + " group by  ves.VESSEL_NAME,FROM_DATE,TO_DATE";

	final static String GET_VESSEL = "select vessel_code as id,vessel_name as text,gt_nt as grt,net_reg_ton as nrt from vessel_master order by vessel_name";
	public static final String SAVE_VESSEL_BUDGET = "insert into DANAOS_VESSEL_BUDGETS(VESSEL_CODE,BUDGET_CODE,FROM_DATE,TO_DATE,ALLOCATED_AMOUNT,FIRST_QUARTER,SECOND_QUARTER,THIRD_QUARTER,FOURTH_QUARTER) " + " values(?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,?)";
	public static final String GET_DANAOS_VESSEL_ID = "select VESSEL_CODE from DANAOS_VESSEL_DATA where VESSEL_SHORT_NAME=?";
}
