package com.feedertech.master.phc;

public class PhcQueryUtil {
	public static String ContianerValue = "select container_type_id as containerTypeId, container_type as containerType, group_id as containerGroupId, description as containerDescription from phc_container_type";
	public static String containerIdValue = "select max(container_type_id+1) from PHC_CONTAINER_TYPE";
	public static String sInsertContainerDeatils = "insert into PHC_CONTAINER_TYPE(container_type_id,container_type , group_id , description)  values (?,?,?,?)";
	public static String deleteValue = "delete  from PHC_CONTAINER_TYPE where container_type_id= ?";
	public static String UpdateValue = "update PHC_CONTAINER_TYPE set  container_type=?,group_id=?,description=? where container_type_id=? returning container_type_id";
	public static String audit = " Select container_type_id,container_type,group_id,description from phc_container_type where container_type_id =?";

}
