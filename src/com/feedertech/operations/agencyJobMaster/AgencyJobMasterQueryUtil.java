package com.feedertech.operations.agencyJobMaster;

public class AgencyJobMasterQueryUtil {
	
	public final static String getAgencyJobMasterList = "select  agency_job_id as agencyJobId,job_name as agencyJobName,job_type as agencyJobCategory,coalesce(actual_cost,0) as actualCost,coalesce(revenue,0) as revenue,concat(aj.created_by,'-',em.emp_name) as requestBy from agency_job_master aj "
          +" left join employee_master em on em.emp_id = aj.created_by order by agency_job_id desc";
 

	public final static String checkAgencyJobMasterExist = " select count(*) from agency_job_master where upper(trim(job_name))=upper(trim(?)) ";
	
	public final static String insert_agency_job_master = " INSERT INTO agency_job_master(job_type, job_name, actual_cost, revenue, created_by, created_dt) VALUES (?, upper(trim(?)), ?, ?, ?, now()) ";

	public final static String update_agency_job_master = " UPDATE agency_job_master SET job_type=?, job_name=?, actual_cost=?, revenue=?, modified_by=?, modified_dt=now() WHERE agency_job_id=? ";

	public final static String edit_agency_job_master = "select agency_job_id as agencyJobId,job_name as agencyJobName,job_type as agencyJobCategory,actual_cost::numeric as actualCost,revenue::numeric from agency_job_master where agency_job_id=? ";

	public final static String delete_agency_job_master = "DELETE  FROM agency_job_master WHERE agency_job_id=?";
}
