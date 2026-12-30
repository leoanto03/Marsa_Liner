package com.feedertech.finance.reports.auditTrial.quotation;

public class QuotationAuditTrialQueryUtil {

	public static final String SELECT_EMPLOYEE_LIST = "select EMP_ID as id, EMP_NAME as text from EMPLOYEE_MASTER where status='Y' and login_flag='E'";

	public static String SELECT_QUOTATION_LIST_BY_CUST(QuotationAuditTrialBean bean) {
		System.out.println(bean.getCustomerCode());
		String str = "";
		String sql = "select * from ( SELECT QUOTATION.QUOTATION_NO quotationNo, "
				+ "to_char(QUOTATION.QUOTATION_DT,'dd/mm/yyyy hh24:mm') quotationDate,to_char(QUOTATION.CREATED_DT,'dd/mm/yyyy hh24:mm') createdDate, "
				+ "to_char(QUOTATION.MODIFIED_DT,'dd/mm/yyyy hh24:mm')  modifiedDate,to_char(QUOTATION.VERIFIED_DT,'dd/mm/yyyy hh24:mm') verifiedDate,  EMPLOYEE_MASTER.EMP_NAME empName, "
				+ " QUOTATION.MODIFIED_BY modifiedBy,GET_EMPNAME(QUOTATION.MODIFIED_BY) modifiedName, GET_EMPNAME(QUOTATION.CREATED_BY) createdName,QUOTATION.CREATED_BY createdBy, "
				+ "QUOTATION_PORT_PAIR.POL pol, QUOTATION_PORT_PAIR.POD pod,"
				+ " MLO_MASTER.MLO_SHORT_NAME customerName,QUOTATION.VERIFIED_BY verifiedBy,GET_EMPNAME(QUOTATION.VERIFIED_BY) verifiedName "
				+ "FROM   "
				+ "(QUOTATION_PORT_PAIR QUOTATION_PORT_PAIR "
				+ "INNER JOIN (MLO_MASTER MLO_MASTER INNER JOIN QUOTATION QUOTATION ON MLO_MASTER.MLO_CODE=QUOTATION.MLO_ID) ON QUOTATION_PORT_PAIR.QUOTATION_NO=QUOTATION.QUOTATION_NO) INNER JOIN EMPLOYEE_MASTER EMPLOYEE_MASTER ON QUOTATION.CREATED_BY=EMPLOYEE_MASTER.EMP_ID ";
		/*
		 * if (bean.getCustomerCode() != null &&
		 * !bean.getCustomerCode().isEmpty()) {
		 */
		if (bean.getType() != null && !bean.getType().isEmpty() && !bean.getType().equalsIgnoreCase("B")) {
			if (bean.getType().equalsIgnoreCase("C")) {
				if (bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty()) {
					str = " where ";
					sql += str + " QUOTATION.CREATED_BY in ('" + bean.getCustomerCode() + "') ";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + " (QUOTATION.created_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + "  (QUOTATION.created_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
				}
			}else if (bean.getType().equalsIgnoreCase("V")) {
				if (bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty()) {
					str = " where ";
					sql += str + " QUOTATION.VERIFIED_BY in ('" + bean.getCustomerCode() + "') ";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + " (QUOTATION.VERIFIED_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + "  (QUOTATION.VERIFIED_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
				}
			}  else {
				if (bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty()) {
					str = " where ";
					sql += str + " QUOTATION.MODIFIED_BY in ('" + bean.getCustomerCode() + "' )";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where ";
					} else {
						str = " and ";
					}
					sql += str + " (QUOTATION.modified_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + " (QUOTATION.modified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
				}
			}
		} else {
			if (bean.getFromDate() != null && !bean.getFromDate().isEmpty() && bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					sql += " where ((QUOTATION.created_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					sql += " and (QUOTATION.created_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					sql += " or ((QUOTATION.modified_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					sql += " and (QUOTATION.modified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				}
				
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					sql += " or ((QUOTATION.verified_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					sql += " and (QUOTATION.verified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				}
				
			} else if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
				sql += " where ((QUOTATION.created_dt) >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')) ";
				sql += " or ((QUOTATION.modified_dt) >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')) ";
				sql += " or ((QUOTATION.verified_dt) >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')) ";

			} else if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				sql += " where ((QUOTATION.created_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				sql += " or((QUOTATION.modified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				sql += " or((QUOTATION.verified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
			}
		}
		/* } */
		sql += " ) temp ";
		if (bean.getType().equalsIgnoreCase("B") && bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty())
			sql += " where (createdBy in ('" + bean.getCustomerCode() + "') OR modifiedBy in ('" + bean.getCustomerCode() + "') OR verifiedBy in ('" + bean.getCustomerCode() + "')) ";
		sql += " ORDER BY createdDate DESC";
		return sql;
	}
	
	public static final String SELECT_CRR_LIST_BY_CUST(QuotationAuditTrialBean bean) {
		System.out.println(bean.getCustomerCode());
		String str = "";
		String sql = "select * from ( SELECT cust_rate_req.QUOTATION_NO quotationNo, "
				+ "to_char(cust_rate_req.QUOTATION_DT,'dd/mm/yyyy hh24:mm') quotationDate,to_char(cust_rate_req.CREATED_DT,'dd/mm/yyyy hh24:mm') createdDate, "
				+ "to_char(cust_rate_req.MODIFIED_DT,'dd/mm/yyyy hh24:mm')  modifiedDate,to_char(cust_rate_req.approved_DT,'dd/mm/yyyy hh24:mm') verifiedDate,  EMPLOYEE_MASTER.EMP_NAME empName, "
				+ " cust_rate_req.MODIFIED_BY modifiedBy,GET_EMPNAME(cust_rate_req.MODIFIED_BY) modifiedName, GET_EMPNAME(cust_rate_req.CREATED_BY) createdName,cust_rate_req.CREATED_BY createdBy, "
				+ "cust_rate_req_port_pair.POL pol, cust_rate_req_port_pair.POD pod,"
				+ " MLO_MASTER.MLO_SHORT_NAME customerName,cust_rate_req.approved_by verifiedBy,GET_EMPNAME(cust_rate_req.approved_by) verifiedName "
				+ "FROM   "
				+ "(cust_rate_req_port_pair cust_rate_req_port_pair "
				+ "INNER JOIN (MLO_MASTER MLO_MASTER INNER JOIN cust_rate_req cust_rate_req ON MLO_MASTER.MLO_CODE=cust_rate_req.MLO_ID) ON cust_rate_req_port_pair.QUOTATION_NO=cust_rate_req.QUOTATION_NO) INNER JOIN EMPLOYEE_MASTER EMPLOYEE_MASTER ON cust_rate_req.CREATED_BY=EMPLOYEE_MASTER.EMP_ID ";
		/*
		 * if (bean.getCustomerCode() != null &&
		 * !bean.getCustomerCode().isEmpty()) {
		 */
		if (bean.getType() != null && !bean.getType().isEmpty() && !bean.getType().equalsIgnoreCase("B")) {
			if (bean.getType().equalsIgnoreCase("C")) {
				if (bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty()) {
					str = " where ";
					sql += str + " cust_rate_req.CREATED_BY in ('" + bean.getCustomerCode() + "') ";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + " (cust_rate_req.created_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + "  (cust_rate_req.created_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
				}
			}else if (bean.getType().equalsIgnoreCase("V")) {
				if (bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty()) {
					str = " where ";
					sql += str + " cust_rate_req.approved_BY in ('" + bean.getCustomerCode() + "') ";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + " (cust_rate_req.approved_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + "  (cust_rate_req.approved_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
				}
			}  else {
				if (bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty()) {
					str = " where ";
					sql += str + " cust_rate_req.MODIFIED_BY in ('" + bean.getCustomerCode() + "' )";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where ";
					} else {
						str = " and ";
					}
					sql += str + " (cust_rate_req.modified_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + " (cust_rate_req.modified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
				}
			}
		} else {
			if (bean.getFromDate() != null && !bean.getFromDate().isEmpty() && bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					sql += " where ((cust_rate_req.created_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					sql += " and (cust_rate_req.created_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					sql += " or ((cust_rate_req.modified_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					sql += " and (cust_rate_req.modified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				}
				
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					sql += " or ((cust_rate_req.approved_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					sql += " and (cust_rate_req.approved_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				}
				
			} else if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
				sql += " where ((cust_rate_req.created_dt) >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')) ";
				sql += " or ((cust_rate_req.modified_dt) >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')) ";
				sql += " or ((cust_rate_req.approved_dt) >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')) ";

			} else if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				sql += " where ((cust_rate_req.created_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				sql += " or((cust_rate_req.modified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				sql += " or((cust_rate_req.approved_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
			}
		}
		/* } */
		sql += " ) temp ";
		if (bean.getType().equalsIgnoreCase("B") && bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty())
			sql += " where (createdBy in ('" + bean.getCustomerCode() + "') OR modifiedBy in ('" + bean.getCustomerCode() + "') OR verifiedBy in ('" + bean.getCustomerCode() + "')) ";
		sql += " ORDER BY createdDate DESC";
		return sql;
	}
	public static String SELECT_JVTARIFF_LIST_BY_CUST(QuotationAuditTrialBean bean) {

		System.out.println(bean.getCustomerCode());
		String str = "";
		String sql = "select * from ( SELECT jv_tariff.jv_tariff_NO quotationNo, "
				+ "				to_char(jv_tariff.jv_tariff_DT,'dd/mm/yyyy hh24:mm') quotationDate,to_char(jv_tariff.CREATED_DT,'dd/mm/yyyy hh24:mm') createdDate, "
				+ "				to_char(jv_tariff.MODIFIED_DT,'dd/mm/yyyy hh24:mm')  modifiedDate, EMPLOYEE_MASTER.EMP_NAME empName, "
				+ "				 jv_tariff.MODIFIED_BY modifiedBy,GET_EMPNAME(jv_tariff.MODIFIED_BY) modifiedName, GET_EMPNAME(jv_tariff.CREATED_BY) createdName,jv_tariff.CREATED_BY createdBy, "
				+ "				jv_tariff_port_pair.POL pol, jv_tariff_port_pair.POD pod, "
				+ "				null_or_empty(get_company(customer),customer) customerName ,to_char(jv_tariff.VERIFIED_DT,'dd/mm/yyyy hh24:mm') verifiedDate,jv_tariff.VERIFIED_BY verifiedBy,GET_EMPNAME(jv_tariff.VERIFIED_BY) verifiedName"
				+ "				FROM "
				+ "				(jv_tariff_port_pair "
				+ "				 INNER JOIN jv_tariff  ON jv_tariff.jv_tariff_NO=jv_tariff_port_pair.jv_tariff_NO) INNER JOIN EMPLOYEE_MASTER EMPLOYEE_MASTER ON jv_tariff.CREATED_BY=EMPLOYEE_MASTER.EMP_ID";
		/*
		 * if (bean.getCustomerCode() != null &&
		 * !bean.getCustomerCode().isEmpty()) {
		 */
		if (bean.getType() != null && !bean.getType().isEmpty() && !bean.getType().equalsIgnoreCase("B")) {
			if (bean.getType().equalsIgnoreCase("C")) {
				if (bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty()) {
					str = " where ";
					sql += str + " jv_tariff.CREATED_BY in ('" + bean.getCustomerCode() + "') ";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + " (jv_tariff.created_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + "  (jv_tariff.created_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
				}
			}else if (bean.getType().equalsIgnoreCase("V")) {
				if (bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty()) {
					str = " where ";
					sql += str + " jv_tariff.VERIFIED_BY in ('" + bean.getCustomerCode() + "') ";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + " (jv_tariff.VERIFIED_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + "  (jv_tariff.VERIFIED_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
				}
			}  else {
				if (bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty()) {
					str = " where ";
					sql += str + " jv_tariff.MODIFIED_BY in ('" + bean.getCustomerCode() + "' )";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where ";
					} else {
						str = " and ";
					}
					sql += str + " (jv_tariff.modified_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + " (jv_tariff.modified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
				}
			}
		} else {
			if (bean.getFromDate() != null && !bean.getFromDate().isEmpty() && bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					sql += " where ((jv_tariff.created_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					sql += " and (jv_tariff.created_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					sql += " or ((jv_tariff.modified_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					sql += " and (jv_tariff.modified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					sql += " or ((jv_tariff.verified_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					sql += " and (jv_tariff.verified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				}
					
			} else if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
				sql += " where ((jv_tariff.created_dt) >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')) ";
				sql += " or ((jv_tariff.modified_dt) >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')) ";
				sql += " or((jv_tariff.verified_dt)::date  >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')) ";
				
			} else if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				sql += " where ((jv_tariff.created_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				sql += " or((jv_tariff.modified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				sql += " or((jv_tariff.verified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
			}
		}
		/* } */
		sql += " ) temp ";
		if (bean.getType().equalsIgnoreCase("B") && bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty())
			sql += " where (createdBy in ('" + bean.getCustomerCode() + "') OR modifiedBy in ('" + bean.getCustomerCode() + "')  OR verifiedBy in ('" + bean.getCustomerCode() + "')) ";
		sql += " ORDER BY createdDate DESC";
		return sql;
	
	}
	
	
	public static String SELECT_PURCHASEQUOT_LIST_BY_CUST(QuotationAuditTrialBean bean) {

		System.out.println(bean.getCustomerCode());
		String str = "";
		String sql ="select * from ( SELECT purchase_quotation.quotation_no quotationNo, "
				+ "								to_char(purchase_quotation.quotation_DT,'dd/mm/yyyy hh24:mm') quotationDate,to_char(purchase_quotation.CREATED_DT,'dd/mm/yyyy hh24:mm') createdDate, "
				+ "								to_char(purchase_quotation.MODIFIED_DT,'dd/mm/yyyy hh24:mm')  modifiedDate, EMPLOYEE_MASTER.EMP_NAME empName, "
				+ "								 purchase_quotation.MODIFIED_BY modifiedBy,GET_EMPNAME(purchase_quotation.MODIFIED_BY) modifiedName, GET_EMPNAME(purchase_quotation.CREATED_BY) createdName,purchase_quotation.CREATED_BY createdBy, "
				+ "								purchase_quotation_port_pair.POL pol, purchase_quotation_port_pair.POD pod, "
				+ "								get_vendor_short_name(vendor_id) customerName "
				+ "								FROM "
				+ "								(purchase_quotation_port_pair "
				+ "								 INNER JOIN purchase_quotation  ON purchase_quotation.quotation_no=purchase_quotation_port_pair.quotation_no) INNER JOIN EMPLOYEE_MASTER EMPLOYEE_MASTER ON purchase_quotation.CREATED_BY=EMPLOYEE_MASTER.EMP_ID";
		/*
		 * if (bean.getCustomerCode() != null &&
		 * !bean.getCustomerCode().isEmpty()) {
		 */
		if (bean.getType() != null && !bean.getType().isEmpty() && !bean.getType().equalsIgnoreCase("B")) {
			if (bean.getType().equalsIgnoreCase("C")) {
				if (bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty()) {
					str = " where ";
					sql += str + " purchase_quotation.CREATED_BY in ('" + bean.getCustomerCode() + "') ";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + " (purchase_quotation.created_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + "  (purchase_quotation.created_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
				}
			} else {
				if (bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty()) {
					str = " where ";
					sql += str + " purchase_quotation.MODIFIED_BY in ('" + bean.getCustomerCode() + "' )";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where ";
					} else {
						str = " and ";
					}
					sql += str + " (purchase_quotation.modified_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					if (str.isEmpty()) {
						str = " where";
					} else {
						str = " and ";
					}
					sql += str + " (purchase_quotation.modified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
				}
			}
		} else {
			if (bean.getFromDate() != null && !bean.getFromDate().isEmpty() && bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					sql += " where ((purchase_quotation.created_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					sql += " and (purchase_quotation.created_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				}
				if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
					sql += " or ((purchase_quotation.modified_dt)::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
				}
				if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
					sql += " and (purchase_quotation.modified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				}
				
			} else if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
				sql += " where ((purchase_quotation.created_dt) >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')) ";
				sql += " or ((purchase_quotation.modified_dt) >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')) ";

			} else if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				sql += " where ((purchase_quotation.created_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
				sql += " or((purchase_quotation.modified_dt)::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')) ";
			}
		}
		/* } */
		sql += " ) temp ";
		if (bean.getType().equalsIgnoreCase("B") && bean.getCustomerCode() != null && !bean.getCustomerCode().isEmpty())
			sql += " where (createdBy in ('" + bean.getCustomerCode() + "') OR modifiedBy in ('" + bean.getCustomerCode() + "')) ";
		sql += " ORDER BY createdDate DESC";
		return sql;
	
	}
}
