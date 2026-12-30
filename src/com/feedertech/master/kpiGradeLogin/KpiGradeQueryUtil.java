package com.feedertech.master.kpiGradeLogin;

public class KpiGradeQueryUtil {

	public static String grade_code="SELECT  case when (select max(kpi_gi_id)from kpi_grade_interpretation where kpi_gi_id::text~* ?)"  
			+ " is null then '0001' ELSE lpad(cast(cast((SUBSTRING((select max(kpi_gi_id) from kpi_grade_interpretation where kpi_gi_id::text~* ?),3))" 
			+ " as int)+ 1 as text),4,'0')  END";


	public static String delete="delete from kpi_grade_interpretation where kpi_gi_id=?";

	


	public static String check_cycle ="select count(*) from kpi_grade_interpretation where kpi_cycle=?  and status = true ";

	public static final String check_duplicate = "select count(*)  from kpi_grade_interpretation where score_from=? and score_to=? and kpi_cycle=? ";


	public static final String edit = "select g.kpi_gi_id as gradeId, g.score_from as scoreFrom, g.score_to as scoreTo, " + 
	        " g.kpi_cycle as cycle, interpretation, action_required as actionRequired, g.status as status, " + 
	        " emc.emp_name as createdby, to_char(g.created_date,'DD/MM/YYYY') as createddate, " + 
	        " emm.emp_name as modifiedby, to_char(g.modified_date,'DD/MM/YYYY') as modifieddate " + 
	        " from kpi_grade_interpretation g " + 
	        " left join employee_master emc on g.created_by = emc.emp_id " + 
	        " left join employee_master emm on g.modified_by = emm.emp_id " + 
	        " WHERE kpi_gi_id = ?";
 
	public static final String cycle_deactive=" UPDATE kpi_grade_interpretation SET status = false ";
	
	public static final String check_max="select count(*) from kpi_grade_interpretation where kpi_cycle = ? and score_to >= ? and score_from <= ? and status = true ";
	
	 public static final String action_required = "select action_code as id, action_name as text from kpi_action where status = true";
	 
   public static final String insert =" insert into kpi_grade_interpretation (kpi_gi_id,score_from,score_to,kpi_cycle,interpretation,action_required,status,created_by,created_date)"  
			+" values(?,?,?,?,?,?,?,?,now())";
   
   public static final String update="update kpi_grade_interpretation set score_from=?,score_to=?,kpi_cycle=?,interpretation=?,action_required=?,modified_by=?,modified_date=now(),status=?"
			+" WHERE kpi_gi_id=?";
   
   public static final String list = "select DISTINCT g.kpi_gi_id as gradeId, g.score_from as scoreFrom, g.score_to as scoreTo, " +
		    " g.kpi_cycle as cycle, interpretation, ka.action_name as actionRequired, " +
		    " emc.emp_name as createdby, to_char(g.created_date,'DD/MM/YYYY') as createddate, " +
		    " CASE when g.status = true then 'Active' else 'InActive' end as liststatus, " +
		    " emm.emp_name as modifiedby, to_char(g.modified_date,'DD/MM/YYYY') as modifieddate " +
		    " from kpi_grade_interpretation g " +
		    " left join employee_master emc on g.created_by = emc.emp_id " +
		    " left join employee_master emm on g.modified_by = emm.emp_id " +
		    " left join kpi_action ka on ka.action_code = g.action_required " +
		    " order by g.kpi_gi_id desc";
   
   public static final String update_cycle="select count(*) from kpi_grade_interpretation where kpi_cycle=? and status = true ";
   
   public static final String update_max="select count(*) from kpi_grade_interpretation where kpi_cycle = ? and score_to >= ? and score_from <= ? and status = true and kpi_gi_id != ? ";

   public static final String first_entry ="select count(*) from kpi_grade_interpretation where status = true ";
   
   public static final String first_entry_check ="select max(kpi_cycle) from kpi_grade_interpretation where status=true";
   
    public static final String status_deactivate ="update kpi_grade_interpretation set status = false where status = true";
   
//	public static String max_cycle = "select COALESCE(MAX(kpi_cycle), 0) from kpi_grade_interpretation ";

	public static final String allow_edit = "select count(kp.kpi_gi_id) from kpi_grade_interpretation kg left join kpi_portagent_evaluation_hdr kp on kg.kpi_gi_id = kp.kpi_gi_id where kp.kpi_gi_id =? ";

	
//	public static final String popUp = "select count(*) from kpi_grade_interpretation where kpi_cycle < ? and status = true and kpi_cycle<> ?";

	public static final String Greater_cycle = "select kpi_cycle,status FROM kpi_grade_interpretation where kpi_cycle > ? ";

	public static final String Lesser_cycle = "select kpi_cycle,status FROM kpi_grade_interpretation where kpi_cycle < ? ";

	public static String update_duplicate="select count(*)  from kpi_grade_interpretation where score_from=? and score_to=? and kpi_cycle=? and kpi_gi_id <> ?";


	public static String check_Inactive = "select count(*) from kpi_grade_interpretation where kpi_gi_id = ? and status = false ";


	

	


}
