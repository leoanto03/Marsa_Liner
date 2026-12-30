/**
 *
 */
package com.feedertech.common.auditlog;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.springframework.security.core.context.SecurityContextHolder;

import com.feedertech.master.mrg.MrgBean;
import com.feedertech.master.user.UserDetail;

/**
 * @author paragon
 *
 */
public class UserLogUtil {

	public static final String AUDIT_ACTION_INSERT = "ADD";

	public static final String AUDIT_ACTION_UPDATE = "UPDATE";

	public static final String AUDIT_ACTION_DELETE = "DELETE";
	public static final String AUDIT_ACTION_DEACTIVE_PTI = "DEPOT_PTI DEACTIVATED";
	public static final String AUDIT_ACTION_APPROVED_PTI = "DEPOT_PTI APPOVED";

 
	public static UserLog userLogDescForUpdate(Object oldObject, Object newObject, String primaryId, String updatedBy) {
		String ipAddress="";
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			ipAddress=userDetails.getUserIpAddress();
		}catch(Exception e){
			e.printStackTrace();
		}
		
		String logDescription = "";
		String newValue = "";
		String oldValue = "";
		String formCode = "";
		String tableName = "";
		UserLog userLog = new UserLog();
		Method[] methods = oldObject.getClass().getMethods();
		try {
			for (Method method : methods) {
				if (method.getName().startsWith("get") || method.getName().startsWith("is")) {
					if (method.isAnnotationPresent(AuditLoggable.class)) {
						String isUserLoggable = method.getAnnotation(AuditLoggable.class).isUserLog();
						if (isUserLoggable == null || (isUserLoggable != null && isUserLoggable.isEmpty())
								|| (isUserLoggable != null && isUserLoggable.equals("true"))) {
							Method compareMethod;

							compareMethod = newObject.getClass().getMethod(method.getName());
							Object baseResult = method.invoke(oldObject);
							Object compareResult = compareMethod.invoke(newObject);
							if (!new EqualsBuilder().append(baseResult, compareResult).isEquals()) {
								String name = method.getAnnotation(AuditLoggable.class).displayName();
								if (compareResult != null) {
									newValue = compareResult.toString();
								}
								if (baseResult != null) {
									oldValue = baseResult.toString();

								}
								logDescription += name + " Changed from '" + oldValue + "' to '" + newValue + "'. ";
							}

						}
					}
				}
			}

			if (newObject.getClass().isAnnotationPresent(AuditLoggableType.class)) {
				AuditLoggableType annotation = newObject.getClass().getAnnotation(AuditLoggableType.class);
				if (annotation.formCode() != null) {
					formCode = annotation.formCode();
				}

				if (annotation.tableName() != null) {
					tableName = annotation.tableName().toString();
				}
			}
			userLog.setEmployeeId(updatedBy);
			userLog.setFormCode(formCode);
			userLog.setActionType(UserLogUtil.AUDIT_ACTION_UPDATE);
			userLog.setPrimaryDataId(primaryId);
			userLog.setTableName(tableName);
			userLog.setIpAddres(ipAddress);
			userLog.setLogDescription(logDescription);
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return userLog;
	}
	
	public static UserLog userLogForInsertUpdateCost(Object newObject, String primaryId, String createdBy)
			throws Exception {
		UserLog userLog = new UserLog();
		try {
			String ipAddress = "";
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication()
						.getPrincipal();
				ipAddress = userDetails.getUserIpAddress();
			} catch (Exception e) {
				e.printStackTrace();
			}
			String logDescription = "";
			String formCode = "";
			String tableName = "";
			SecurityContextHolder.getContext().getAuthentication();
			Method[] methods = newObject.getClass().getMethods();

			for (Method method : methods) {
				if (method.getName().startsWith("get") || method.getName().startsWith("is")) {
					if (method.isAnnotationPresent(AuditLoggable.class)) {
						String isUserLoggable = method.getAnnotation(AuditLoggable.class).isUserLog();
						if (isUserLoggable == null || (isUserLoggable != null && isUserLoggable.isEmpty())
								|| (isUserLoggable != null && isUserLoggable.equals("true"))) {
							Object value;

							value = method.invoke(newObject);
							String name = method.getAnnotation(AuditLoggable.class).displayName();
							String newValue = "";
							if (value != null) {
								newValue = value.toString();
							}
							logDescription += "Container Charges -" + name + "='" + newValue + "'. ";

						}
					}
				}
			}

			if (newObject.getClass().isAnnotationPresent(AuditLoggableType.class)) {
				AuditLoggableType annotation = newObject.getClass().getAnnotation(AuditLoggableType.class);
				if (annotation.formCode() != null) {
					formCode = annotation.formCode();
				}

				if (annotation.tableName() != null) {
					tableName = annotation.tableName().toString();
				}
			}

			userLog.setEmployeeId(createdBy);
			userLog.setFormCode(formCode);
			userLog.setActionType(UserLogUtil.AUDIT_ACTION_UPDATE);
			userLog.setPrimaryDataId(primaryId + "");
			userLog.setTableName(tableName);
			userLog.setIpAddres(ipAddress);
			userLog.setLogDescription(logDescription);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return userLog;
	}
	
	public static UserLog userLogDescForUpdateCost(int k, String chargeType, String conType, Double approvedRate,
			MrgBean oldObject, MrgBean newObject, String primaryId, String updatedBy, Integer mrgId) {
		String ipAddress = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			ipAddress = userDetails.getUserIpAddress();
		} catch (Exception e) {
			e.printStackTrace();
		}

		String logDescription = "";
		String newValue = "";
		String oldValue = "";
		String formCode = "";
		String tableName = "";
		String lcDtlId = "";
		String Surchargecode="";
		String Costcode="";
		int j = k + 1;
		UserLog userLog = new UserLog();
		Method[] methods = oldObject.getClass().getMethods();
		try {
			for (Method method : methods) {
				if (method.getName().startsWith("get") || method.getName().startsWith("is")) {
					if (method.isAnnotationPresent(AuditLoggable.class)) {
						String isUserLoggable = method.getAnnotation(AuditLoggable.class).isUserLog();
						if (isUserLoggable == null || (isUserLoggable != null && isUserLoggable.isEmpty())
								|| (isUserLoggable != null && isUserLoggable.equals("true"))) {
							Method compareMethod;

							compareMethod = newObject.getClass().getMethod(method.getName());
							Object baseResult = method.invoke(oldObject);
							Object compareResult = compareMethod.invoke(newObject);
							if (!new EqualsBuilder().append(baseResult, compareResult).isEquals()) {
								String name = method.getAnnotation(AuditLoggable.class).displayName();
								if (compareResult != null) {
									newValue = compareResult.toString();
								}
								if (baseResult != null) {
									oldValue = baseResult.toString();
								}

//								logDescription += "Container Charges" + "-" + "Row No:" + j + "-" + name
//										+ " Changed from '" + oldValue + "' to '" + newValue + "'. ";
								logDescription +=  name
										+ " Changed from '" + oldValue + "' to '" + newValue +
										"' for Container Type '"+conType+"'. ";
							}

						}
					}
				}
			}

			if (newObject.getClass().isAnnotationPresent(AuditLoggableType.class)) {
				AuditLoggableType annotation = newObject.getClass().getAnnotation(AuditLoggableType.class);
				if (annotation.formCode() != null) {
					formCode = annotation.formCode();
				}

				if (annotation.tableName() != null) {
					tableName = annotation.tableName().toString();
				}
			}
			// logDescription += " Revenue :'" + newObjec + "'cost code : '" +
			// newObject + "'. ";
			lcDtlId = "";
			Surchargecode=chargeType;
			Costcode=conType;
			userLog.setEmployeeId(updatedBy);
			userLog.setFormCode(formCode);
			userLog.setActionType(UserLogUtil.AUDIT_ACTION_UPDATE);
			userLog.setPrimaryDataId(primaryId);
			userLog.setTableName(tableName);
			userLog.setIpAddres(ipAddress);
			userLog.setLogDescription(logDescription);
			userLog.setMrgId(mrgId);
			userLog.setSurcharge(Surchargecode);
			userLog.setCostcode(Costcode);

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return userLog;
	}
	public static UserLog userLogForApprovePTI(Object newObject, String primaryId, String createdBy) throws Exception {
		UserLog userLog = new UserLog();
		try {
			String ipAddress = "";
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication()
						.getPrincipal();
				ipAddress = userDetails.getUserIpAddress();
			} catch (Exception e) {
				e.printStackTrace();
			}
			String logDescription = "";
			String formCode = "";
			String tableName = "";
			SecurityContextHolder.getContext().getAuthentication();
			Method[] methods = newObject.getClass().getMethods();

			for (Method method : methods) {
				if (method.getName().startsWith("get") || method.getName().startsWith("is")) {
					if (method.isAnnotationPresent(AuditLoggable.class)) {
						String isUserLoggable = method.getAnnotation(AuditLoggable.class).isUserLog();
						if (isUserLoggable == null || (isUserLoggable != null && isUserLoggable.isEmpty())
								|| (isUserLoggable != null && isUserLoggable.equals("true"))) {
							Object value;

							value = method.invoke(newObject);
							String name = method.getAnnotation(AuditLoggable.class).displayName();
							String newValue = "";
							if (value != null) {
								newValue = value.toString();
							}
							logDescription += name + "='" + newValue + "'. ";

						}
					}
				}
			}

			if (newObject.getClass().isAnnotationPresent(AuditLoggableType.class)) {
				AuditLoggableType annotation = newObject.getClass().getAnnotation(AuditLoggableType.class);
				if (annotation.formCode() != null) {
					formCode = annotation.formCode();
				}

				if (annotation.tableName() != null) {
					tableName = annotation.tableName().toString();
				}
			}

			userLog.setEmployeeId(createdBy);
			userLog.setFormCode(formCode);
			
				userLog.setActionType(UserLogUtil.AUDIT_ACTION_APPROVED_PTI);
			
			userLog.setPrimaryDataId(primaryId + "");
			userLog.setTableName(tableName);
			userLog.setIpAddres(ipAddress);
			userLog.setLogDescription(logDescription);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return userLog;
	}
	public static UserLog userLogForDeactivatePTI(Object newObject, String primaryId, String createdBy) throws Exception {
		UserLog userLog = new UserLog();
		try {
			String ipAddress = "";
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication()
						.getPrincipal();
				ipAddress = userDetails.getUserIpAddress();
			} catch (Exception e) {
				e.printStackTrace();
			}
			String logDescription = "";
			String formCode = "";
			String tableName = "";
			SecurityContextHolder.getContext().getAuthentication();
			Method[] methods = newObject.getClass().getMethods();

			for (Method method : methods) {
				if (method.getName().startsWith("get") || method.getName().startsWith("is")) {
					if (method.isAnnotationPresent(AuditLoggable.class)) {
						String isUserLoggable = method.getAnnotation(AuditLoggable.class).isUserLog();
						if (isUserLoggable == null || (isUserLoggable != null && isUserLoggable.isEmpty())
								|| (isUserLoggable != null && isUserLoggable.equals("true"))) {
							Object value;

							value = method.invoke(newObject);
							String name = method.getAnnotation(AuditLoggable.class).displayName();
							String newValue = "";
							if (value != null) {
								newValue = value.toString();
							}
							logDescription += name + "='" + newValue + "'. ";

						}
					}
				}
			}

			if (newObject.getClass().isAnnotationPresent(AuditLoggableType.class)) {
				AuditLoggableType annotation = newObject.getClass().getAnnotation(AuditLoggableType.class);
				if (annotation.formCode() != null) {
					formCode = annotation.formCode();
				}

				if (annotation.tableName() != null) {
					tableName = annotation.tableName().toString();
				}
			}

			userLog.setEmployeeId(createdBy);
			userLog.setFormCode(formCode);
			
				userLog.setActionType(UserLogUtil.AUDIT_ACTION_DEACTIVE_PTI);
			
			userLog.setPrimaryDataId(primaryId + "");
			userLog.setTableName(tableName);
			userLog.setIpAddres(ipAddress);
			userLog.setLogDescription(logDescription);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return userLog;
	}
	

	public static UserLog userLogDescForInsert(Object newObject, String primaryId, String createdBy) throws Exception {
		UserLog userLog = new UserLog();
		try{
			String ipAddress="";
			try{
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				ipAddress=userDetails.getUserIpAddress();
			}catch(Exception e){
				e.printStackTrace();
			}
			String logDescription = "";
			String formCode = "";
			String tableName = "";
			SecurityContextHolder.getContext().getAuthentication();
			Method[] methods = newObject.getClass().getMethods();
			
			for (Method method : methods) {
				if (method.getName().startsWith("get") || method.getName().startsWith("is")) {
					if (method.isAnnotationPresent(AuditLoggable.class)) {
						String isUserLoggable = method.getAnnotation(AuditLoggable.class).isUserLog();
						if (isUserLoggable == null || (isUserLoggable != null && isUserLoggable.isEmpty())
								|| (isUserLoggable != null && isUserLoggable.equals("true"))) {
							Object value;
	
							value = method.invoke(newObject);
							String name = method.getAnnotation(AuditLoggable.class).displayName();
							String newValue = "";
							if (value != null) {
								newValue = value.toString();
							}
							logDescription += name + "='" + newValue + "'. ";
	
						}
					}
				}
			}
	
			if (newObject.getClass().isAnnotationPresent(AuditLoggableType.class)) {
				AuditLoggableType annotation = newObject.getClass().getAnnotation(AuditLoggableType.class);
				if (annotation.formCode() != null) {
					formCode = annotation.formCode();
				}
	
				if (annotation.tableName() != null) {
					tableName = annotation.tableName().toString();
				}
			}
	
			userLog.setEmployeeId(createdBy);
			userLog.setFormCode(formCode);
			userLog.setActionType(UserLogUtil.AUDIT_ACTION_INSERT);
			userLog.setPrimaryDataId(primaryId + "");
			userLog.setTableName(tableName);
			userLog.setIpAddres(ipAddress);
			userLog.setLogDescription(logDescription);
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
		return userLog;
	}

	public static UserLog userLogDescForDelete(Object newObject, String primaryId, String createdBy) {
		String ipAddress="";
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			ipAddress=userDetails.getUserIpAddress();
		}catch(Exception e){
			e.printStackTrace();
		}
		String logDescription = "";
		String formCode = "";
		String tableName = "";
		SecurityContextHolder.getContext().getAuthentication();
		UserLog userLog = new UserLog();
		Method[] methods = newObject.getClass().getMethods();
		try {
			for (Method method : methods) {
				if (method.getName().startsWith("get") || method.getName().startsWith("is")) {
					if (method.isAnnotationPresent(AuditLoggable.class)) {
						String isUserLoggable = method.getAnnotation(AuditLoggable.class).isUserLog();
						if (isUserLoggable == null || (isUserLoggable != null && isUserLoggable.isEmpty())
								|| (isUserLoggable != null && isUserLoggable.equals("true"))) {
							Object value;

							value = method.invoke(newObject);
							String name = method.getAnnotation(AuditLoggable.class).displayName();
							String oldValue = "";
							if (value != null) {
								oldValue = value.toString();
							}
							logDescription += name + "='" + oldValue + "'. ";

						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (newObject.getClass().isAnnotationPresent(AuditLoggableType.class)) {
			AuditLoggableType annotation = newObject.getClass().getAnnotation(AuditLoggableType.class);
			if (annotation.formCode() != null) {
				formCode = annotation.formCode();
			}

			if (annotation.tableName() != null) {
				tableName = annotation.tableName().toString();
			}
		}

		userLog.setEmployeeId(createdBy);
		userLog.setFormCode(formCode);
		userLog.setActionType(UserLogUtil.AUDIT_ACTION_DELETE);
		userLog.setPrimaryDataId(primaryId);
		userLog.setTableName(tableName);
		userLog.setIpAddres(ipAddress);
		userLog.setLogDescription(logDescription);
		

		return userLog;
	}
	
//	public static final String getVslVoyUserLogList(String vesselCode, String voyageId) {
//        StringBuilder sql = new StringBuilder();
//        
//        // Base select clause matching your original legacy layout
//        sql.append("SELECT al.employee_id ||'-'||e.emp_name as employeeName, ")
//           .append("al.action_type actionType, al.primary_data_id as primaryDataId, ")
//           .append("f.form_code||'-'|| f.form_name formName, ")
//           .append("to_char(al.log_date,'DD/MM/YYYY hh24:MI:ss') logDate, ")
//           .append("al.log_description logDescription, al.user_log_id userLogId, ")
//           .append("userip as ipAddres ")
//           .append("FROM user_log al ")
//           .append("INNER JOIN employee_master e ON e.emp_id = al.employee_id ")
//           .append("INNER JOIN form_master_new f ON f.form_code = al.form_code");
//
//        boolean conditionFlag = false;
//        List<String> conditions = new ArrayList<>();
//
//        if ((vesselCode != null && !vesselCode.trim().isEmpty()) || (voyageId != null && !voyageId.trim().isEmpty())) {
//            conditionFlag = true;
//            
//            String vsl = (vesselCode != null) ? vesselCode.trim() : "";
//            String voy = (voyageId != null) ? voyageId.trim() : "";
//            
//            String vslCheck = !vsl.isEmpty() ? " = '" + vsl + "'" : " IS NOT NULL";
//            String voyCheck = !voy.isEmpty() ? " = '" + voy + "'" : " IS NOT NULL";
//
//            StringBuilder traceCondition = new StringBuilder();
//            traceCondition.append(" ( ");
//
//            // 1. vessel_service_master (Key: service_id, Filter: vessel_code)
//            traceCondition.append(" (upper(al.table_name) = 'VESSEL_SERVICE_MASTER' ")
//                          .append("AND al.primary_data_id IN (SELECT service_id::varchar FROM vessel_service_master WHERE vessel_code " + vslCheck + ")) OR ");
//
//            // 2. VESSEL_SCHEDULE (Key: vessel_schedule_id, Filter: vessel_code)
//            traceCondition.append(" (upper(al.table_name) = 'VESSEL_SCHEDULE' ")
//                          .append("AND al.primary_data_id IN (SELECT vessel_schedule_id::varchar FROM vessel_schedule WHERE vessel_code " + vslCheck + ")) OR ");
//
//            // 3. VSL_VOYAGE_SCHEDULE (Key: vsl_voyage_schedule_id, Filter: voyage_id)
//            traceCondition.append(" (upper(al.table_name) = 'VSL_VOYAGE_SCHEDULE' ")
//                          .append("AND al.primary_data_id IN (SELECT vsl_voyage_schedule_id::varchar FROM vsl_voyage_schedule WHERE voyage_id " + voyCheck + ")) OR ");
//
//            // 4. VSL_VOYAGE_SCHEDULE_dtl (Key: vsl_voyage_schedule_dtl_id, Links via parent vsl_voyage_schedule_id)
//            traceCondition.append(" (upper(al.table_name) = 'VSL_VOYAGE_SCHEDULE_DTL' ")
//                          .append("AND al.primary_data_id IN (SELECT dtl.vsl_voyage_schedule_dtl_id::varchar FROM vsl_voyage_schedule_dtl dtl INNER JOIN vsl_voyage_schedule h ON h.vsl_voyage_schedule_id = dtl.vsl_voyage_schedule_id WHERE h.voyage_id " + voyCheck + ")) OR ");
//
//            // 5. VOYAGE_PORT (Composite Key, matches voyage_id directly)
//            traceCondition.append(" (upper(al.table_name) = 'VOYAGE_PORT' ")
//                          .append("AND al.primary_data_id IN (SELECT voyage_id FROM voyage_port WHERE voyage_id " + voyCheck + ")) OR ");
//
//            // 6. VOYAGE (Assuming core audit ID aligns to voyage_id value string)
//            traceCondition.append(" (upper(al.table_name) = 'VOYAGE' ")
//                          .append("AND al.primary_data_id IN (SELECT voyage_id FROM voyage_port WHERE voyage_id " + voyCheck + ")) OR ");
//
//            // 7. cust_rate_req (Key: quotation_no, Filter: vessel and voyage fields)
//            traceCondition.append(" (upper(al.table_name) = 'CUSTOMER RATE REQ' ")
//                          .append("AND al.primary_data_id IN (SELECT quotation_no FROM cust_rate_req WHERE vessel " + vslCheck + " AND voyage " + voyCheck + ")) OR ");
//            
//            // 8. Quotation (Key: quotation_no, Filter: vessel and voyage fields)
//            traceCondition.append(" (upper(al.table_name) = 'QUOTATION' ")
//                          .append("AND al.primary_data_id IN (SELECT quotation_no FROM quotation WHERE vessel " + vslCheck + " OR voyage " + voyCheck + ")) OR ");
//            
//            // 9. BOOKING_REQUEST_HEADER (Key: book_req_id, maps via detail child records to verify ex_voyage or quotation matches)
//            traceCondition.append(" (upper(al.table_name) = 'BOOKING_REQUEST_HEADER' ")
//                          .append("AND al.primary_data_id IN (SELECT brd.book_req_id FROM booking_request_detail brd WHERE brd.ex_voyage " + voyCheck + " OR brd.quotation_no IN (SELECT quotation_no FROM quotation WHERE vessel " + vslCheck + " OR voyage " + voyCheck + "))) OR ");
//
//            // 10. BOOKING_REQUEST_DETAIL (Key: book_dtl_id, Filter: ex_voyage or linked quotation)
//            traceCondition.append(" (upper(al.table_name) = 'BOOKING_REQUEST_DETAIL' ")
//                          .append("AND al.primary_data_id IN (SELECT book_dtl_id FROM booking_request_detail WHERE ex_voyage " + voyCheck + " OR quotation_no IN (SELECT quotation_no FROM quotation WHERE vessel " + vslCheck + " OR voyage " + voyCheck + "))) OR ");
//            
//            // 11. LOADING_SUMMARY (Key: loading_id, Filter: voyage_id)
//            traceCondition.append(" (upper(al.table_name) = 'LOADING_SUMMARY' ")
//                          .append("AND al.primary_data_id IN (SELECT loading_id FROM loading_summary WHERE voyage_id " + voyCheck + ")) OR ");
//            
//            // 12. SLOT_MSG_DTL (Key: slot_msg_dtl_id, traces up to booking_request_detail via book_dtl_id to check context voyage)
//            traceCondition.append(" (upper(al.table_name) = 'SLOT_MSG_DTL' ")
//                          .append("AND al.primary_data_id IN (SELECT smd.slot_msg_dtl_id FROM slot_msg_dtl smd INNER JOIN booking_request_detail brd ON brd.book_dtl_id = smd.book_dtl_id WHERE brd.ex_voyage " + voyCheck + ")) OR ");
//            
//            // 13. VESSEL_ARRIVAL_HDR (Key: arrival_rpt_id, Filter: voyage_id and vessel)
//            traceCondition.append(" (upper(al.table_name) = 'VESSEL_ARRIVAL_HDR' ")
//                          .append("AND al.primary_data_id IN (SELECT arrival_rpt_id FROM vessel_arrival_hdr WHERE voyage_id " + voyCheck + " AND vessel " + vslCheck + ")) OR ");
//            
//            // 14. VESSEL_DEPARTURE_HDR (Key: departure_id, Filter: voyage_no and vessel_name)
//            traceCondition.append(" (upper(al.table_name) = 'VESSEL_DEPARTURE_HDR' ")
//                          .append("AND al.primary_data_id IN (SELECT departure_id FROM vessel_departure_hdr WHERE voyage_no " + voyCheck + " AND vessel_name " + vslCheck + ")) ");
//
//            traceCondition.append(" ) ");
//            conditions.add(traceCondition.toString());
//        }
//
//        if (!conditions.isEmpty()) {
//            sql.append(" WHERE ").append(String.join(" AND ", conditions));
//        }
//
//        // Apply ordering rules matching legacy behavior rules
//        if (conditionFlag) {
//            sql.append(" ORDER BY al.log_date DESC");
//        } else {
//            sql.append(" ORDER BY al.log_date DESC LIMIT 100");
//        }
//
//        return sql.toString();
//    }
	
	public static final String getVslVoyUserLogList(String vesselCode, String voyageId) {
	    StringBuilder sql = new StringBuilder();
	    
	    // MODIFIED: Select raw table codes directly to enable clean lookup matching in your Service Map loop
	    sql.append("SELECT al.employee_id ||'-'|| e.emp_name as employeeId, ") // Map straight to log.getEmployeeId()
	       .append("al.action_type actionType, al.primary_data_id as primaryDataId, ")
	       .append("al.form_code  ||'-'|| f.form_name as formCode, ")           // Map straight to log.getFormCode()
	       .append("to_char(al.log_date,'DD/MM/YYYY hh24:MI:ss') logdate, ") // Aligns with your UI model property mapping
	       .append("al.log_description logDescription, al.user_log_id userLogId, ")
	       .append("al.userip as ipAddres, ")
	       
	       // NEW COLUMN
	       .append("CASE ")

	       // CRR
	       .append("WHEN upper(al.table_name) = 'CUSTOMER RATE REQ' ")
	       .append("THEN 'CRR' ")

	       // QUOTATION
	       .append("WHEN upper(al.table_name) = 'QUOTATION' ")
	       .append("THEN 'Quote' ")

	       // BOOKING
	       .append("WHEN upper(al.table_name) IN ")
	       .append("('BOOKING_REQUEST_HEADER','BOOKING_REQUEST_DETAIL') ")
	       .append("THEN 'Booking' ")

	       // PROFORMA
	       .append("WHEN upper(al.table_name) LIKE '%PROFORMA%' ")
	       .append("THEN 'Proforma' ")

	       // AGENCY RECEIPT
	       .append("WHEN upper(al.table_name) LIKE '%AGENCY%' ")
	       .append("THEN 'Agency Receipt' ")

	       // LOADING
	       .append("WHEN upper(al.table_name) = 'LOADING_SUMMARY' ")
	       .append("THEN 'Loading' ")

	       // SLOT
	       .append("WHEN upper(al.table_name) = 'SLOT_MSG_DTL' ")
	       .append("THEN 'Slot' ")

	       // INVOICE
	       .append("WHEN upper(al.table_name) LIKE '%INVOICE%' ")
	       .append("THEN 'Invoice' ")

	       // FALLBACK
	       .append("ELSE 'Others' ")

	       .append("END as moduleType ")
	       
	       .append("FROM user_log al ")
	       .append("INNER JOIN employee_master e ON e.emp_id = al.employee_id ")
	       .append("INNER JOIN form_master_new f ON f.form_code = al.form_code");

	    boolean conditionFlag = false;
	    List<String> conditions = new ArrayList<>();

	    if ((vesselCode != null && !vesselCode.trim().isEmpty()) || (voyageId != null && !voyageId.trim().isEmpty())) {
	        conditionFlag = true;
	        
	        String vsl = (vesselCode != null) ? vesselCode.trim() : "";
	        String voy = (voyageId != null) ? voyageId.trim() : "";
	        
	        String vslCheck = !vsl.isEmpty() ? " = '" + vsl + "'" : " IS NOT NULL";
	        String voyCheck = !voy.isEmpty() ? " = '" + voy + "'" : " IS NOT NULL";

	        StringBuilder traceCondition = new StringBuilder();
	        traceCondition.append(" ( ");

	        // 1. vessel_service_master
	        traceCondition.append(" (upper(al.table_name) = 'VESSEL_SERVICE_MASTER' ")
	                      .append("AND al.primary_data_id IN (SELECT service_id::varchar FROM vessel_service_master WHERE vessel_code " + vslCheck + ")) OR ");

	        // 2. VESSEL_SCHEDULE
//	        traceCondition.append(" (upper(al.table_name) = 'VESSEL_SCHEDULE' ")
//	                      .append("AND al.primary_data_id IN (SELECT vessel_schedule_id::varchar FROM vessel_schedule WHERE vessel_code " + vslCheck + ")) OR ");

	        // 3. VSL_VOYAGE_SCHEDULE
	        traceCondition.append(" (upper(al.table_name) = 'VSL_VOYAGE_SCHEDULE' ")
	                      .append("AND al.primary_data_id IN (SELECT vsl_voyage_schedule_id::varchar FROM vsl_voyage_schedule WHERE voyage_id " + voyCheck + ")) OR ");

	        // 4. VSL_VOYAGE_SCHEDULE_dtl
	        traceCondition.append(" (upper(al.table_name) = 'VSL_VOYAGE_SCHEDULE_DTL' ")
	                      .append("AND al.primary_data_id IN (SELECT dtl.vsl_voyage_schedule_dtl_id::varchar FROM vsl_voyage_schedule_dtl dtl INNER JOIN vsl_voyage_schedule h ON h.vsl_voyage_schedule_id = dtl.vsl_voyage_schedule_id WHERE h.voyage_id " + voyCheck + ")) OR ");

	        // 5. VOYAGE_PORT
	        traceCondition.append(" (upper(al.table_name) = 'VOYAGE_PORT' ")
	                      .append("AND al.primary_data_id IN (SELECT voyage_id FROM voyage_port WHERE voyage_id " + voyCheck + ")) OR ");

	        // 6. VOYAGE
	        traceCondition.append(" (upper(al.table_name) = 'VOYAGE' ")
	                      .append("AND al.primary_data_id IN (SELECT voyage_id FROM voyage_port WHERE voyage_id " + voyCheck + ")) OR ");

	        // 7. cust_rate_req
	        traceCondition.append(" (upper(al.table_name) = 'CUSTOMER RATE REQ' ")
	                      .append("AND al.primary_data_id IN (SELECT quotation_no FROM cust_rate_req WHERE vessel " + vslCheck + " AND voyage " + voyCheck + ")) OR ");
	        
	        // 8. Quotation
	        traceCondition.append(" (upper(al.table_name) = 'QUOTATION' ")
	                      .append("AND al.primary_data_id IN (SELECT quotation_no FROM quotation WHERE vessel " + vslCheck + " AND voyage " + voyCheck + ")) OR ");
	        
	        // 9. BOOKING_REQUEST_HEADER
	        traceCondition.append(" (upper(al.table_name) = 'BOOKING_REQUEST_HEADER' AND al.primary_data_id IN (SELECT brd.book_req_id FROM booking_request_detail brd INNER JOIN loading_summary ls ON ls.book_dtl_id = brd.book_dtl_id WHERE ls.voyage_id = '" + voy + "')) OR ");
	        
	        // 10. BOOKING_REQUEST_DETAIL
	        traceCondition.append(" (upper(al.table_name) = 'BOOKING_REQUEST_DETAIL' AND al.primary_data_id IN (SELECT book_dtl_id FROM loading_summary WHERE voyage_id = '" + voy + "')) OR ");
	        
	        // 11. LOADING_SUMMARY
	        traceCondition.append(" (upper(al.table_name) = 'LOADING_SUMMARY' ")
	                      .append("AND al.primary_data_id IN (SELECT loading_id FROM loading_summary WHERE voyage_id " + voyCheck + ")) OR ");
	        
	        // 12. SLOT_MSG_DTL
	        traceCondition.append(" (upper(al.table_name) = 'SLOT_MSG_DTL' AND al.primary_data_id IN (SELECT dtl.slot_msg_dtl_id FROM slot_msg_dtl dtl INNER JOIN slot_msg_hdr hdr ON hdr.slot_msg_id = dtl.slot_msg_id WHERE hdr.voyage_no = '" + voy + "')) OR ");
	        
	        // 13. VESSEL_ARRIVAL_HDR
	        traceCondition.append(" (upper(al.table_name) = 'VESSEL_ARRIVAL_HDR' ")
	                      .append("AND al.primary_data_id IN (SELECT arrival_rpt_id FROM vessel_arrival_hdr WHERE voyage_id " + voyCheck + " AND vessel " + vslCheck + ")) OR ");
	        
	        // 14. VESSEL_DEPARTURE_HDR
	        traceCondition.append(" (upper(al.table_name) = 'VESSEL_DEPARTURE_HDR' ")
	                      .append("AND al.primary_data_id IN (SELECT departure_id FROM vessel_departure_hdr WHERE voyage_no " + voyCheck + " AND vessel_name " + vslCheck + ")) ");

	        traceCondition.append(" ) ");
	        conditions.add(traceCondition.toString());
	    }

	    if (!conditions.isEmpty()) {
	        sql.append(" WHERE ").append(String.join(" AND ", conditions));
	    }

	    if (conditionFlag) {
	        sql.append(" ORDER BY al.log_date desc");
	    } else {
	        sql.append(" ORDER BY al.log_date desc LIMIT 100");
	    }

	    return sql.toString();
	}
	
}
