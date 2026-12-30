package com.feedertech.master.insTypeMaster;

public class InsTypeMasterQueryUtil {

	public static final String GET_MAX_SEQ = "select coalesce(max(cast(substring(ins_type_code from 4) as integer)), 0) from insurance_type_master";
	
	public static final String INSERT = "insert into insurance_type_master(ins_type_code, ins_type_short_name, ins_type_name, ins_category,is_active, description,other_category, created_by, created_date)"    
	         +"values (?, ?, ?, ?, ?, ?, ?,?, now()) ";
	
	public static final String UPDATE = "update insurance_type_master set ins_type_short_name = ?,ins_type_name = ?,ins_category = ?,is_active = ?,description = ?,other_category= ?, updated_by = ?,updated_date = now() where ins_type_code = ?  ";
	
	public static final String DELETE = "delete from insurance_type_master where ins_type_code = ?";
	
	public static final String GET_EDIT = "select ins_type_code as insTypeCode, ins_type_short_name as insTypeShortName, ins_type_name as insTypeName, ins_category as insCategory,is_active as active,other_category as otherCategory,description, created_by as createdBy,  created_date as createdDate,updated_by as updatedBy,updated_date as updatedDate  from insurance_type_master  where ins_type_code = ? ";
	
	public static final String TOGGLE_STATUS = "update insurance_type_master set is_active = ?,updated_by = ?,updated_date = now() where ins_type_code = ? ";
	
	public static final String GET_LIST = "select ins_type_code as insTypeCode,ins_type_short_name as insTypeShortName,ins_type_name as insTypeName,ins_category as insCategory,   \r\n"
			+ "        is_active as active,description,other_category as otherCategory,created_by as createdBy,created_date as createdDate,updated_by as updatedBy,updated_date as updatedDate \r\n"
			+ "        from insurance_type_master  order by ins_type_code desc  ";
	
	public static final String CHECK_SHORT_NAME_EXISTS = "select count(*) from insurance_type_master where ins_type_short_name = ? and ins_type_code != ?";



}
