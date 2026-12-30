package com.feedertech.salesmktg.reports.pricing;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class PricingReportDAOImpl implements PricingReportDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PricingReportDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<Map<String, Object>> getCurrentRateOnFile(PricingReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {

			String mloshtname = bean.getMloshtname();
			String validFrom = bean.getValidFrom();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String mlo = bean.getMlo();
			String validTo = bean.getValidTo();
			String payer = bean.getPayerCode();
			String shipmentterms = bean.getShipmentterms();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String podiso = bean.getPodiso();
			String poliso = bean.getPoliso();
			String wherecondition = " ";
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " AND QPP.POD='" + pod + "' ";
			}

			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
			}

			if (!"".equals(podiso) && podiso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POD)='" + podiso + "' ";
			}

			if (!"".equals(mloshtname) && mloshtname != null) {
				wherecondition = wherecondition + " AND upper(SIMCOMPANYNAME(Q.MLO_ID)) LIKE  '" + mloshtname.toUpperCase() + "'";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			} else {

				wherecondition = wherecondition + " and qpp.VALID_TILL >= now()";

			}
			if (!"".equals(shipmentterms) && shipmentterms != null) {
				wherecondition = wherecondition + " and upper(qpp.terms_of_shipment)  =  '" + shipmentterms + "'";
			}

			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and upper(qpp.shipper_id)  LIKE  '%" + payer + "'";
			}
			String servicehub = bean.getServicehub();
			if (!servicehub.isEmpty() && servicehub != null) {
				wherecondition = wherecondition + " AND " + "  (qpp.SECTOR in (select sector_code from sector_master where sec_company_code ='" + servicehub + "' )) ";
			}
			if (!userId.equalsIgnoreCase("E002") && !userId.equalsIgnoreCase("E427") && !userId.equalsIgnoreCase("E046")) {

				wherecondition = wherecondition + " and (q.is_private is null or q.is_private ='' or q.is_private ='N')";

			}
			// wherecondition =wherecondition+ " limit 30000";
			String query = PricingReportQueryUtil.GET_CURRENT_RATE_ON_FILE_QUOT + wherecondition + " UNION " + PricingReportQueryUtil.GET_CURRENT_RATE_ON_FILE_TRANS_QUOT
					+ wherecondition;

			rows = jdbcTemplate.queryForList(query);
			System.out.println("query " + query + " Size " + rows.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> getCurrentThroughCargo(PricingReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {

			String mloshtname = bean.getMloshtname();
			String validFrom = bean.getValidFrom();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String mlo = bean.getMlo();
			String validTo = bean.getValidTo();
			String payer = bean.getPayerCode();
			String shipmentterms = bean.getShipmentterms();
			String wherecondition = "  ";
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " AND QPP.POD='" + pod + "' ";
			}
			String podiso = bean.getPodiso();
			String poliso = bean.getPoliso();
			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
			}

			if (!"".equals(podiso) && podiso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POD)='" + podiso + "' ";
			}

			if (!"".equals(mloshtname) && mloshtname != null) {
				wherecondition = wherecondition + " AND upper(SIMCOMPANYNAME(Q.MLO_ID)) LIKE  '" + mloshtname.toUpperCase() + "%'";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and upper(qpp.shipper_id)  LIKE  '%" + payer + "%'";
			}
			if (!"".equals(shipmentterms) && shipmentterms != null) {
				wherecondition = wherecondition + " and upper(qpp.terms_of_shipment)  =  '" + shipmentterms + "'";
			}
			String servicehub = bean.getServicehub();
			if (!servicehub.isEmpty() && servicehub != null) {
				wherecondition = wherecondition + " AND " + "  (qpp.SECTOR in (select sector_code from sector_master where sec_company_code ='" + servicehub + "' )) ";
			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if (!userId.equalsIgnoreCase("E002") && !userId.equalsIgnoreCase("E427") && !userId.equalsIgnoreCase("E046")) {

				wherecondition = wherecondition + " and (q.is_private is null or q.is_private ='' or q.is_private ='N')";

			}
			// wherecondition =wherecondition+ " ";
			String query = PricingReportQueryUtil.GET_CURRENT_RATE_ON_FILE_TRANS_QUOT + wherecondition + " and (qpp.quotation_no,qpp.qpp_id) not in ( "
					+ PricingReportQueryUtil.GET_TRANS_QUOT_SURCHARGES + " ) limit 30000 ";

			rows = jdbcTemplate.queryForList(query, new Object[] { "SC0002" });
			System.out.println("query " + query + " Size " + rows.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> getCurrentPemoc(PricingReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {

			String mloshtname = bean.getMloshtname();
			String validFrom = bean.getValidFrom();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String mlo = bean.getMlo();
			String validTo = bean.getValidTo();
			String payer = bean.getPayerCode();
			String shipmentterms = bean.getShipmentterms();
			String wherecondition = " ";
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " AND QPP.POD='" + pod + "' ";
			}

			String podiso = bean.getPodiso();
			String poliso = bean.getPoliso();
			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
			}

			if (!"".equals(podiso) && podiso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POD)='" + podiso + "' ";
			}

			if (!"".equals(mloshtname) && mloshtname != null) {
				wherecondition = wherecondition + " AND upper(SIMCOMPANYNAME(Q.MLO_ID)) LIKE  '" + mloshtname.toUpperCase() + "%'";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and upper(qpp.shipper_id)  LIKE  '%" + payer + "%'";
			}
			if (!"".equals(shipmentterms) && shipmentterms != null) {
				wherecondition = wherecondition + " and upper(qpp.terms_of_shipment)  =  '" + shipmentterms + "'";
			}
			String servicehub = bean.getServicehub();
			if (!servicehub.isEmpty() && servicehub != null) {
				wherecondition = wherecondition + " AND " + "  (qpp.SECTOR in (select sector_code from sector_master where sec_company_code ='" + servicehub + "' )) ";
			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if (!userId.equalsIgnoreCase("E002") && !userId.equalsIgnoreCase("E427") && !userId.equalsIgnoreCase("E046")) {

				wherecondition = wherecondition + " and (q.is_private is null or q.is_private ='' or q.is_private ='N')";

			}
			wherecondition = wherecondition + " AND  M20=0 AND M40=0 AND M45=0 ";
			String query = PricingReportQueryUtil.GET_CURRENT_RATE_ON_FILE_TRANS_QUOT + wherecondition + " and (qpp.quotation_no,qpp.qpp_id)  in ( "
					+ PricingReportQueryUtil.GET_TRANS_QUOT_SURCHARGES + " ) limit 30000";

			rows = jdbcTemplate.queryForList(query, new Object[] { "SC0002" });
			System.out.println("query " + query + " Size " + rows.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> getCurrentTermsCYFO(PricingReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {

			String mloshtname = bean.getMloshtname();
			String validFrom = bean.getValidFrom();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String mlo = bean.getMlo();
			String validTo = bean.getValidTo();
			String payer = bean.getPayerCode();
			String shipmentterms = bean.getShipmentterms();
			String wherecondition = "  ";
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " AND QPP.POD='" + pod + "' ";
			}
			String podiso = bean.getPodiso();
			String poliso = bean.getPoliso();
			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
			}

			if (!"".equals(podiso) && podiso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POD)='" + podiso + "' ";
			}
			if (!"".equals(mloshtname) && mloshtname != null) {
				wherecondition = wherecondition + " AND upper(SIMCOMPANYNAME(Q.MLO_ID)) LIKE  '" + mloshtname.toUpperCase() + "%'";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and upper(qpp.shipper_id)  LIKE  '%" + payer + "%'";
			}
			if (!"".equals(shipmentterms) && shipmentterms != null) {
				wherecondition = wherecondition + " and upper(qpp.terms_of_shipment)  =  '" + shipmentterms + "'";
			}
			String servicehub = bean.getServicehub();
			if (!servicehub.isEmpty() && servicehub != null) {
				wherecondition = wherecondition + " AND " + "  (qpp.SECTOR in (select sector_code from sector_master where sec_company_code ='" + servicehub + "' )) ";
			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if (!userId.equalsIgnoreCase("E002") && !userId.equalsIgnoreCase("E427") && !userId.equalsIgnoreCase("E046")) {

				wherecondition = wherecondition + " and (q.is_private is null or q.is_private ='' or q.is_private ='N')";

			}
			// wherecondition =wherecondition+ " ";
			String query = PricingReportQueryUtil.GET_CURRENT_RATE_ON_FILE_TRANS_QUOT_DOHA + wherecondition + " and qpp.TERMS_OF_SHIPMENT in ('CY/FO','FI/CY') limit 30000";

			rows = jdbcTemplate.queryForList(query, new Object[] {});
			System.out.println("query " + query + " Size " + rows.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> getTendorShareVolume(PricingReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {

			String mloshtname = bean.getMloshtname();
			String validFrom = bean.getValidFrom();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String mlo = bean.getMlo();
			String validTo = bean.getValidTo();
			String payer = bean.getPayerCode();
			String shipmentterms = bean.getShipmentterms();
			String wherecondition = "  ";
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " AND POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " AND POD='" + pod + "' ";
			}
			String podiso = bean.getPodiso();
			String poliso = bean.getPoliso();
			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(POL)='" + poliso + "' ";
			}

			if (!"".equals(podiso) && podiso != null) {
				wherecondition = wherecondition + " AND get_port_iso(POD)='" + podiso + "' ";
			}
			if (!"".equals(mloshtname) && mloshtname != null) {
				wherecondition = wherecondition + " AND upper(MLO) LIKE  '" + mloshtname.toUpperCase() + "%'";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and SAILING_DT >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and SAILING_DT <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and upper(shipper_id)  LIKE  '%" + payer + "%'";
			}
			if (!"".equals(shipmentterms) && shipmentterms != null) {
				wherecondition = wherecondition + " and upper(terms_of_shipment)  =  '" + shipmentterms + "'";
			}
			String servicehub = bean.getServicehub();
			/*
			 * if(!servicehub.isEmpty() && servicehub != null){ wherecondition =
			 * wherecondition + " AND " +
			 * "  (SECTOR in (select sector_code from sector_master where sec_company_code ='"
			 * +servicehub+"' )) "; }
			 */
			wherecondition = wherecondition + " limit 30000";
			String query = PricingReportQueryUtil.GET_TENDER_VOLUME_REPORT + wherecondition;

			rows = jdbcTemplate.queryForList(query);
			System.out.println("query " + query + " Size " + rows.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3459","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> getTransCost(PricingReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {

			String mloshtname = bean.getMloshtname();
			String validFrom = bean.getValidFrom();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String mlo = bean.getMlo();
			String validTo = bean.getValidTo();
			String payer = bean.getPayerCode();
			String shipmentterms = bean.getShipmentterms();
			String wherecondition = "  ";
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " AND l.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " AND l.POD='" + pod + "' ";
			}

			String podiso = bean.getPodiso();
			String poliso = bean.getPoliso();
			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
			}

			if (!"".equals(podiso) && podiso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POD)='" + podiso + "' ";
			}

			if (!"".equals(mloshtname) && mloshtname != null) {
				wherecondition = wherecondition + " AND upper(SIMCOMPANYNAME(MLO)) LIKE  '" + mloshtname.toUpperCase() + "%'";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and SAILING_DT >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and SAILING_DT <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if (!"".equals(shipmentterms) && shipmentterms != null) {
				wherecondition = wherecondition + " and upper(terms_of_shipment)  =  '" + shipmentterms + "'";
			}
			String servicehub = bean.getServicehub();
			if (!servicehub.isEmpty() && servicehub != null) {
				wherecondition = wherecondition + " AND " + "  (SECTOR in (select sector_code from sector_master where sec_company_code ='" + servicehub + "' )) ";
			}
			wherecondition = wherecondition + " limit 30000";
			String query = PricingReportQueryUtil.GET_TRANS_COST + wherecondition;

			rows = jdbcTemplate.queryForList(query);
			System.out.println("query " + query + " Size " + rows.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> getCustomerWise(PricingReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {

			String fromCust = bean.getFromCust();
			String toCust = bean.getToCust();
			String validFrom1 = bean.getValidFrom1();
			String validTo1 = bean.getValidTo1();
			String validFrom2 = bean.getValidFrom2();
			String validTo2 = bean.getValidTo2();
			String shipmentterms = bean.getShipmentterms();
			String wherecondition1 = " ";
			String wherecondition2 = " ";
			String wherecondition = " ";
			if (!"".equals(fromCust) && fromCust != null) {
				wherecondition1 = wherecondition1 + " AND CUSTOMER='" + fromCust + "' ";
			}

			if (!"".equals(toCust) && toCust != null) {
				wherecondition2 = wherecondition2 + " AND CUSTOMER='" + toCust + "' ";

			}
			if (!"".equals(validFrom1) && validFrom1 != null) {
				wherecondition1 = wherecondition1 + " and VALID_FROM >= " + "to_date('" + validFrom1 + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo1) && validTo1 != null) {
				wherecondition1 = wherecondition1 + " and VALID_TILL <= " + "to_date('" + validTo1 + "','dd-mm-yyyy')";
			}

			if (!"".equals(validFrom2) && validFrom2 != null) {
				wherecondition2 = wherecondition2 + " and VALID_FROM >= " + "to_date('" + validFrom2 + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo2) && validTo2 != null) {
				wherecondition2 = wherecondition2 + " and VALID_TILL <= " + "to_date('" + validTo2 + "','dd-mm-yyyy')";
			}
			wherecondition = wherecondition + " limit 30000";
			String query = "select DISTINCT a.POL,b.POD,a.D20 FD20,a.D40 FD40,a.D45 FD45,a.M20 FM20,a.M40 FM40,a.M45 FM45,a.imcod20 Fimcod20, "
					+ " a.imcod40 Fimcod40, a.imcod45 Fimcod45, a.r20 Fr20, a.r40 Fr40," + "B.D20 SD20,B.D40 SD40,B.D45 SD45,B.M20 SM20,B.M40 SM40,B.M45 SM45,b.imcod20 Simcod20, "
					+ " b.imcod40 Simcod40, b.imcod45 Simcod45, b.r20 Sr20, b.r40 Sr40,to_char(a.VALID_FROM,'dd/mm/yyyy') FVALID_FROM,"
					+ "to_char(a.VALID_TILL,'dd/mm/yyyy') FVALID_TILL,to_char(b.VALID_FROM,'dd/mm/yyyy') SVALID_FROM,to_char(b.VALID_TILL,'dd/mm/yyyy') SVALID_TILL" + "  from ("
					+ PricingReportQueryUtil.GET_QUOTATION_DATA + wherecondition1 + ") a," + "(" + PricingReportQueryUtil.GET_QUOTATION_DATA + wherecondition2
					+ ") b where a.pol=b.pol and a.pod=b.pod  AND B.VALID_FROM BETWEEN a.VALID_FROM AND A.VALID_TILL ";

			rows = jdbcTemplate.queryForList(query + wherecondition);
			System.out.println("query " + query + " Size " + rows.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> getDateWise(PricingReportBean bean) {

		List<Map<String, Object>> rows = new ArrayList<>();
		try {

			String fromCust = bean.getFromCust();
			String toCust = bean.getToCust();
			String validFrom1 = bean.getValidFrom1();
			String validTo1 = bean.getValidTo1();
			String validFrom2 = bean.getValidFrom2();
			String validTo2 = bean.getValidTo2();
			String shipmentterms = bean.getShipmentterms();
			String wherecondition1 = " ";
			String wherecondition2 = " ";

			String wherecondition = " ";

			if (!"".equals(fromCust) && fromCust != null) {
				wherecondition1 = wherecondition1 + " AND CUSTOMER='" + fromCust + "' ";
			}

			if (!"".equals(toCust) && toCust != null) {
				wherecondition2 = wherecondition2 + " AND CUSTOMER='" + toCust + "' ";

			}

			if (!"".equals(validFrom1) && validFrom1 != null) {
				wherecondition1 = wherecondition1 + " and VALID_FROM >= " + "to_date('" + validFrom1 + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo1) && validTo1 != null) {
				wherecondition1 = wherecondition1 + " and VALID_TILL <= " + "to_date('" + validTo1 + "','dd-mm-yyyy')";
			}

			if (!"".equals(validFrom2) && validFrom2 != null) {
				wherecondition2 = wherecondition2 + " and VALID_FROM >= " + "to_date('" + validFrom2 + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo2) && validTo2 != null) {
				wherecondition2 = wherecondition2 + " and VALID_TILL <= " + "to_date('" + validTo2 + "','dd-mm-yyyy')";
			}

			String query = "select DISTINCT a.POL,b.POD,a.D20 FD20,a.D40 FD40,a.D45 FD45,a.M20 FM20,a.M40 FM40,a.M45 FM45,"
					+ "B.D20 SD20,B.D40 SD40,B.D45 SD45,B.M20 SM20,B.M40 SM40,B.M45 SM45,to_char(a.VALID_FROM,'dd/mm/yyyy') FVALID_FROM,"
					+ "to_char(a.VALID_TILL,'dd/mm/yyyy') FVALID_TILL,to_char(b.VALID_FROM,'dd/mm/yyyy') SVALID_FROM,to_char(b.VALID_TILL,'dd/mm/yyyy') SVALID_TILL" + "  from ("
					+ PricingReportQueryUtil.GET_QUOTATION_DATA + wherecondition1 + ") a left outer join (" + PricingReportQueryUtil.GET_QUOTATION_DATA + wherecondition2
					+ ") b on a.pol=b.pol and a.pod=b.pod AND B.VALID_FROM BETWEEN a.VALID_FROM AND A.VALID_TILL";

			rows = jdbcTemplate.queryForList(query + wherecondition);
			System.out.println("query " + query + " Size " + rows.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> getRateCompareWithJvTariff(PricingReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {

			String mloshtname = bean.getMloshtname();
			String validFrom = bean.getValidFrom();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String mlo = bean.getMlo();
			String validTo = bean.getValidTo();
			String payer = bean.getPayerCode();
			String shipmentterms = bean.getShipmentterms();
			String wherecondition = " ";
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " AND POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " AND POD='" + pod + "' ";
			}
			String podiso = bean.getPodiso();
			String poliso = bean.getPoliso();
			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(POL)='" + poliso + "' ";
			}

			if (!"".equals(podiso) && podiso != null) {
				wherecondition = wherecondition + " AND get_port_iso(POD)='" + podiso + "' ";
			}
			if (!"".equals(mloshtname) && mloshtname != null) {
				wherecondition = wherecondition + " AND upper(SIMCOMPANYNAME(mlo)) LIKE  '" + mloshtname.toUpperCase() + "%'";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and valid_from >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and valid_till <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}

			String query = PricingReportQueryUtil.GET_COMP_QUOT_JV + wherecondition;

			rows = jdbcTemplate.queryForList(query);
			System.out.println("query " + query + " Size " + rows.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3459","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> jvvsinvoiceamount(JvTariffReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			String vessel = bean.getVesselId();
			String voyage = bean.getVoyageNo();
			String jvType = bean.getJvType();
			String query = PricingReportQueryUtil.JV_VS_INVOICE;

			rows = jdbcTemplate.queryForList(query, new Object[] { vessel, voyage, jvType });

			query = PricingReportQueryUtil.JV_VS_INVOICE_TOTAL_AMOUNT;

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query, new Object[] { vessel, voyage, jvType });
			if (rows1.size() > 0) {
				System.out.println(rows1.size());
				rows.add(rows1.get(0));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> getCurrentRateVsJv(PricingReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {

			String mloshtname = bean.getMloshtname();
			String validFrom = bean.getValidFrom();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String mlo = bean.getMlo();
			String validTo = bean.getValidTo();
			String payer = bean.getPayerCode();
			String shipmentterms = bean.getShipmentterms();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String podiso = bean.getPodiso();
			String poliso = bean.getPoliso();
			String wherecondition = " ";
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " AND quot_POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " AND quot_POD='" + pod + "' ";
			}

			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(quot_POL)='" + poliso + "' ";
			}

			if (!"".equals(podiso) && podiso != null) {
				wherecondition = wherecondition + " AND get_port_iso(quot_POD)='" + podiso + "' ";
			}

			if (!"".equals(mloshtname) && mloshtname != null) {
				wherecondition = wherecondition + " AND upper(qcustomer) LIKE  '" + mloshtname.toUpperCase() + "'";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and quot_VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and quot_VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			} else {

				wherecondition = wherecondition + " and COALESCE(quot_VALID_TILL,now()) >= now()";

			}
			if (!"".equals(shipmentterms) && shipmentterms != null) {
				wherecondition = wherecondition + " and upper(terms_of_shipment)  =  '" + shipmentterms + "'";
			}

			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and upper(shipper_id)  LIKE  '%" + payer + "'";
			}
			String servicehub = bean.getServicehub();
			if (!servicehub.isEmpty() && servicehub != null) {
				wherecondition = wherecondition + " AND " + "  (SECTOR in (select sector_code from sector_master where sec_company_code ='" + servicehub + "' )) ";
			}
			if (!userId.equalsIgnoreCase("E002") && !userId.equalsIgnoreCase("E427") && !userId.equalsIgnoreCase("E046")) {

				wherecondition = wherecondition + " and (is_private is null or is_private ='' or is_private ='N')";

			}
			// wherecondition =wherecondition+ " limit 30000";
			String query = PricingReportQueryUtil.GET_CURRENT_RATE_ON_VS_JV + wherecondition;

			rows = jdbcTemplate.queryForList(query);
			System.out.println("query " + query + " Size " + rows.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3459","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> jvvspendinginvoice(JvTariffReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			String vessel = bean.getVesselId();
			String voyage = bean.getVoyageNo();
			String jvType = bean.getJvType();
			String query = PricingReportQueryUtil.JV_VS_PENDINGINVOCE;

			rows = jdbcTemplate.queryForList(query, new Object[] { vessel, voyage, jvType });

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<PricingReportBean> getVoyage() {
		List<PricingReportBean> lQuotationBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PricingReportQueryUtil.voyages);

			for (Map row : rows) {
				PricingReportBean bean = new PricingReportBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyage", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<Map<String, Object>> getPol(PricingReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {

			String voyage = bean.getVoyage();

			rows = jdbcTemplate.queryForList(PricingReportQueryUtil.voyagespol,voyage);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> getPod(PricingReportBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {

			String voyage = bean.getVoyage();

			rows = jdbcTemplate.queryForList(PricingReportQueryUtil.voyagespod,voyage);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}

	@SuppressWarnings("unused")
	@Override
	public Double teus(String pol, String pod, String polseq,String podseq, String voyage,String customerid,String slotid) {
		Double teus = 0.0;
		try {
			 if((customerid != null && !customerid.isEmpty()) && (slotid != null && !slotid.isEmpty())) {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesValeforcustslot,Double.class, new Object[] {pol, pod,voyage,slotid,polseq,podseq,customerid});
				}
			
			 else if(slotid != null && !slotid.isEmpty()) {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesValeforslot,Double.class, new Object[] {pol, pod,voyage,slotid,polseq,podseq});
				}
			else if(customerid != null && !customerid.isEmpty()) {
			teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesValeforcust,Double.class, new Object[] {pol, pod,voyage,customerid,polseq,podseq});
			}
	
			else {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesVale,Double.class, new Object[] {pol, pod,voyage,polseq,podseq});

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return teus;
	}

	@SuppressWarnings("unused")
	@Override
	public Double weight(String pol, String pod, String polseq,String podseq,String voyage,String customerid,String slotid) {
		Double weight = 0.0;
		try {
			 if((customerid != null && !customerid.isEmpty()) && (slotid != null && !slotid.isEmpty())) {
	        	   weight = jdbcTemplate.queryForObject(PricingReportQueryUtil.weightValeforcustslot,Double.class, new Object[] {pol, pod,voyage,slotid,polseq,podseq,customerid}); 
	           }
			 else  if(slotid != null && !slotid.isEmpty()) {
	        	   weight = jdbcTemplate.queryForObject(PricingReportQueryUtil.weightValeforslot,Double.class, new Object[] {pol, pod,voyage,slotid,polseq,podseq}); 
	           }
			 else if(customerid != null && !customerid.isEmpty()) {
        	   weight = jdbcTemplate.queryForObject(PricingReportQueryUtil.weightValeforcust,Double.class, new Object[] {pol, pod,voyage,customerid,polseq,podseq}); 
           }
           
           else {
           weight = jdbcTemplate.queryForObject(PricingReportQueryUtil.weightVale,Double.class, new Object[] {pol, pod,voyage,polseq,podseq});
           }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}

	@Override
	public String teusBasedonPOL(String pol) {
		String teus = "";
		try {

			teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.teus,String.class, new Object[] {pol,});
		} catch (Exception e) {
			e.printStackTrace();
		}
		return teus;
	}

	@SuppressWarnings("unused")
	@Override
	public String refteus(String pol, String voyage,String customerid) {
		String teus = "";
		try {
			if(customerid != null && !customerid.isEmpty()) 
			{
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.refteuscust,String.class, new Object[] {pol,voyage,customerid});
			}
			else {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.refteus,String.class, new Object[] {pol,voyage});
			}

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return teus;
	}

	@SuppressWarnings("unused")
	@Override
	public String refrate(String pol,String customerid) {
		String rate = "";
		try {
			 if(customerid != null && !customerid.isEmpty())
			{
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refratecust,String.class, new Object[] {pol,customerid});
			}
			else {
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate,String.class, new Object[] {pol});
			}

			
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("No reefer rate present for pol - "+pol);
		}
		return rate;
	}

	@SuppressWarnings("unused")
	@Override
	public String imcoteus(String pol, String voyage,String customerid) {
		String teus = "";
		try {
			 if(customerid != null && !customerid.isEmpty())
			{
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoteuscust,String.class, new Object[] {pol,voyage,customerid});
			}else {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoteus,String.class, new Object[] {pol,voyage});
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return teus;
	}

	@SuppressWarnings("unused")
	@Override
	public Double imcoweight(String pol,String customerid) {
		Double weight = 0.0;
		try {
			 if(customerid != null && !customerid.isEmpty())
			{
				weight = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoweightcust,Double.class, new Object[] {pol,customerid});
			}else {
				weight = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoweight,Double.class, new Object[] {pol});
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}

	@SuppressWarnings("unused")
	@Override
	public String imcorate(String pol,String customerid) {
		String rate = "";
		try {
			 if(customerid != null && !customerid.isEmpty())
			{
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoratecust,String.class, new Object[] {pol,customerid});
			}else {
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate,String.class, new Object[] {pol});
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("No IMCO rate present for pol - "+pol);
		}
		return rate;
	}

	@SuppressWarnings("unused")
	@Override
	public String flexiteus(String pol, String voyage,String customerid) {
		String teus = "";
		try {
			 if(customerid != null && !customerid.isEmpty())
			{
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.flexiteuscust,String.class, new Object[] {pol,voyage,customerid});
			}
			else {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.flexiteus,String.class, new Object[] {pol,voyage});
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return teus;
	}

	@SuppressWarnings("unused")
	@Override
	public String flexirate(String pol,String customerid) {
		String rate = "";
		try {
			 if(customerid != null && !customerid.isEmpty())
			{
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.flexiratecust,String.class, new Object[] {pol,customerid});
			}
			else {
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.flexirate,String.class, new Object[] {pol});
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("No reeflexi rate present for pol - "+pol);
		}
		return rate;
	}
	
	
	@Override
	public Integer m20(String pol, String pod, String voyage) {
		Integer m20 = 0;
		try {

			m20 = jdbcTemplate.queryForObject(PricingReportQueryUtil.m20Value,Integer.class, new Object[] {pol, pod,voyage});
		} catch (Exception e) {
			e.printStackTrace();
		}
		return m20;
	}
	
	
	@Override
	public Integer m40(String pol, String pod, String voyage) {
		Integer m40 = 0;
		try {

			m40 = jdbcTemplate.queryForObject(PricingReportQueryUtil.m40Value,Integer.class, new Object[] {pol, pod,voyage});
		} catch (Exception e) {
			e.printStackTrace();
		}
		return m40;
	}
	
	
	
	@Override
	public Integer d20(String pol, String pod, String voyage) {
		Integer d20 = 0;
		try {

			d20 = jdbcTemplate.queryForObject(PricingReportQueryUtil.d20Value,Integer.class, new Object[] {pol, pod,voyage});
		} catch (Exception e) {
			e.printStackTrace();
		}
		return d20;
	}
	
	
	
	@Override
	public Integer d40(String pol, String pod, String voyage) {
		Integer d40 = 0;
		try {

			d40 = jdbcTemplate.queryForObject(PricingReportQueryUtil.d40Value,Integer.class, new Object[] {pol, pod,voyage});
		} catch (Exception e) {
			e.printStackTrace();
		}
		return d40;
	}

	@Override
	public Integer teusBasedonPOLPOD(String pol, String pod, String voyage,String customerid,String slotid) {
		Integer  teus = 0;
		int count1 =0;
		String wherecond ="";
		try {
			
			
			
			 if(slotid != null && !slotid.isEmpty())
			{
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"'";
			}
			 else if(customerid != null && !customerid.isEmpty())
			{
				 if(customerid.contains(",")){
						customerid = customerid.split(",")[0];
					}
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm.mlo_code ='"+customerid+"'";
			}
			
			else {
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' ";
			}
			 count1 = jdbcTemplate.queryForObject(PricingReportQueryUtil.countteuspolpod + wherecond,Integer.class, new Object[] {});
			 if(count1 > 0) {
				
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.teuspolpod + wherecond,Integer.class, new Object[] {});
				
				if(teus == null ||teus ==0 ) {
					if((customerid != null && !customerid.isEmpty())) {
						teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.teuspolpod + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm.mlo_code ='"+customerid+"'",Integer.class, new Object[] {});

						
					}
				else {
					teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.teuspolpod + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm.mlo_code ='"+slotid+"'",Integer.class, new Object[] {});

					
				}
					if(teus == null ||teus ==0 ) {
						teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.teuspolpod + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm.mlo_code ='"+slotid+"'",Integer.class, new Object[] {});	
						if(teus == null ||teus ==0 ) {
							teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.teuspolpod + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001'  ",Integer.class, new Object[] {});
							if(teus == null ||teus ==0 ) {
								teus =0;	
							}
						}
					}
				}
		  }
			 
			 else {
				 if(teus == null ||teus ==0 ) {
						teus =0;	
					}
				 
			 }
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return teus;
	}

	@Override
	public Double twgtBasedonPOLPOD(String pol, String pod, String voyage,String customerid,String slotid) {
		Double twgt = 0.0;
		int count2 =0;
		String wherecond ="";
		try {
			
			 if(slotid != null && !slotid.isEmpty())
			{
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"' ";
			}
			else if(customerid != null && !customerid.isEmpty())
			{
				if(customerid.contains(",")){
					customerid = customerid.split(",")[0];
				}
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm.mlo_code ='"+customerid+"'";
			}
			
			else {
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' ";
			}
			 count2 = jdbcTemplate.queryForObject(PricingReportQueryUtil.twgtteuspolpod + wherecond,Integer.class, new Object[] {});
			 if(count2 > 0) {
			twgt = jdbcTemplate.queryForObject(PricingReportQueryUtil.twgtpolpod+wherecond,Double.class, new Object[] {});
			if(twgt == null ||twgt ==0.0 ) {
				twgt = jdbcTemplate.queryForObject(PricingReportQueryUtil.twgtpolpod+ " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+customerid+"' ",Double.class, new Object[] {});
				if(twgt == null ||twgt ==0.0 ) {
					twgt = jdbcTemplate.queryForObject(PricingReportQueryUtil.twgtpolpod+ " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"' ",Double.class, new Object[] {});
					if(twgt == null ||twgt ==0.0 ) {
						twgt = jdbcTemplate.queryForObject(PricingReportQueryUtil.twgtpolpod+ " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001'  ",Double.class, new Object[] {});
						if(twgt == null ||twgt ==0.0 ) {
							twgt =0.0;	
						}
					}
				}
			}
			 }
			 
			 else {
				 if(twgt == null ||twgt ==0.0 ) {
						twgt =0.0;	
					}
				 
			 }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return twgt;
	}

	@Override
	public Double m20rateBasedonPOLPOD(String pol, String pod, String voyage,String customerid,String slotid) {
		Double m20rate = 0.0;
		int count3 = 0;
		String wherecond ="";
		try {
			
			 if((customerid != null && !customerid.isEmpty()) && (slotid != null && !slotid.isEmpty()))
			{
				 if(customerid.contains(",")){
						customerid = customerid.split(",")[0];
					}
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001'  and mm1.mlo_code ='"+slotid+"' and mm.mlo_code ='"+customerid+"'";
			}
			
			 else  if(slotid != null && !slotid.isEmpty())
			{
			  wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"' ";
			}
			 else if(customerid != null && !customerid.isEmpty())
			{
				 if(customerid.contains(",")){
						customerid = customerid.split(",")[0];
					}
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm.mlo_code ='"+customerid+"'";
			}
			else {
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' ";
			}

			count3 = jdbcTemplate.queryForObject(PricingReportQueryUtil.countm20ratepolpod + wherecond,Integer.class, new Object[] {});
	
			 
			if(count3 > 0) {
			m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.m20ratepolpod + wherecond,Double.class, new Object[] {});	
			if(m20rate == null ||m20rate ==0.0 ) {
				m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.m20ratepolpod+ " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+customerid+"' ",Double.class, new Object[] {});
				if(m20rate == null ||m20rate ==0.0 ) {
					m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.m20ratepolpod+ " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"' ",Double.class, new Object[] {});
					if(m20rate == null ||m20rate ==0.0 ) {
						m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.m20ratepolpod+ " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001'  ",Double.class, new Object[] {});
						if(m20rate == null ||m20rate ==0.0 ) {
							m20rate =0.0;	
						}
					}
				}
			}
			 }
			
			else {
				if(m20rate == null ||m20rate ==0.0 ) {
					m20rate =0.0;	
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return m20rate;
	}

	@Override
	public Double d20rateBasedonPOLPOD(String pol, String pod, String voyage,String customerid,String slotid) {
		Double d20rate = 0.0;
		int count4 = 0;
		String wherecond ="";
		try {
		  if((customerid != null && !customerid.isEmpty()) && (slotid != null && !slotid.isEmpty()) )
			{
				if(customerid.contains(",")){
					customerid = customerid.split(",")[0];
				}
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"' and mm.mlo_code ='"+customerid+"'";
			}
			
		  else if(slotid != null && !slotid.isEmpty())
			{
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"'";
			}
			else  if(customerid != null && !customerid.isEmpty())
			{
				if(customerid.contains(",")){
					customerid = customerid.split(",")[0];
				}
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm.mlo_code ='"+customerid+"'";
			}
			
			else {
				wherecond = wherecond + " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' ";
			}

			
			 count4 = jdbcTemplate.queryForObject(PricingReportQueryUtil.countm40ratepolpod +wherecond,Integer.class, new Object[] {});

			 if(count4 > 0) {
			d20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.d20ratepolpod +wherecond,Double.class, new Object[] {});
			if(d20rate == null ||d20rate ==0.0 ) {
				d20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.d20ratepolpod+ " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+customerid+"' ",Double.class, new Object[] {});
				if(d20rate == null ||d20rate ==0.0 ) {
					d20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.d20ratepolpod+ " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"' ",Double.class, new Object[] {});
					if(d20rate == null ||d20rate ==0.0 ) {
						d20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.d20ratepolpod+ " where pol = '"+pol+"' and  pod = '"+pod+"'  and surcharge_id = 'SC0001'  ",Double.class, new Object[] {});
						if(d20rate == null ||d20rate ==0.0 ) {
							d20rate =0.0;
						}
					}
				}
			}
			 } 
			 else {
				 if(d20rate == null ||d20rate ==0.0 ) {
						d20rate =0.0;
					}
				 
			 }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return d20rate;
	}

	@Override
	public List<PricingReportBean> getdfpolpod(String voyage) {
		
		List<PricingReportBean> dfpolpodlist = new ArrayList<>();
		
		try {

			dfpolpodlist = jdbcTemplate.query(PricingReportQueryUtil.getdfpolpod_LIST(voyage), new BeanPropertyRowMapper<>(PricingReportBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			
		}

		return dfpolpodlist;
	}
	
	@Override
	public Integer teusBasedonPOLPOD1(String pol,String voyage,String customerid) {
		Integer  teus = 0;
		int count1 =0;
		String wherecond ="";
		try {
			if(customerid != null && !customerid.isEmpty())
			{
				wherecond = wherecond + " where pol = '"+pol+"' and surcharge_id = 'SC0001' and mm.mlo_code ='"+customerid+"'";
			}
			else {
				wherecond = wherecond + " where pol = '"+pol+"' and surcharge_id = 'SC0001' ";
			}
			
			/* count1 = jdbcTemplate.queryForObject(PricingReportQueryUtil.countteuspolpod1 + wherecond,Integer.class, new Object[] {});
			 if(count1 > 0) {*/
					teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.teuspolpod1 + wherecond,Integer.class, new Object[] {});
					if(teus == null ||teus ==0 ) {
						teus =0;
					}
			/* }*/
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return teus;
	}

	@Override
	public Double twgtBasedonPOLPOD1(String pol,String voyage,String customerid) {
		Double twgt = 0.0;
		int count2 =0;
		String wherecond ="";
		try {
			if(customerid != null && !customerid.isEmpty())
			{
				wherecond = wherecond + " where pol = '"+pol+"' and surcharge_id = 'SC0001' and mm.mlo_code ='"+customerid+"'";
			}
			else {
				wherecond = wherecond + " where pol = '"+pol+"' and surcharge_id = 'SC0001' ";
			}
			
		/*	 count2 = jdbcTemplate.queryForObject(PricingReportQueryUtil.twgtteuspolpod1 + wherecond,Integer.class, new Object[] {});
			 if(count2 > 0) {*/
						twgt = jdbcTemplate.queryForObject(PricingReportQueryUtil.twgtpolpod1 + wherecond,Double.class, new Object[] {});
						if(twgt == null ||twgt ==0.0 ) {
							twgt =0.0;
						}
			/* }*/
		} catch (Exception e) {
			e.printStackTrace();
		}
		return twgt;
	}

	@Override
	public Double m20rateBasedonPOLPOD1(String pol,String voyage,String customerid) {
		Double m20rate = 0.0;
		int count3 = 0;
		String wherecond ="";
		try {
			if(customerid != null && !customerid.isEmpty())
			{
				wherecond = wherecond + " where pol = '"+pol+"' and surcharge_id = 'SC0001' and mm.mlo_code ='"+customerid+"'";
			}
			else {
				wherecond = wherecond + " where pol = '"+pol+"' and surcharge_id = 'SC0001' ";
			}

			/* count3 = jdbcTemplate.queryForObject(PricingReportQueryUtil.countm20ratepolpod1 + wherecond,Integer.class, new Object[] {});
	
			 
			if(count3 > 0) {*/
				m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.m20ratepolpod1 + wherecond,Double.class, new Object[] {});	
				
			if(m20rate == null ||m20rate ==0.0 ) {
				m20rate =0.0;
			}
			/* }*/
		} catch (Exception e) {
			e.printStackTrace();
		}
		return m20rate;
	}

	@Override
	public Double m40rateBasedonPOLPOD1(String pol,String voyage,String customerid) {
		Double m40rate = 0.0;
		int count4 = 0;
		String wherecond ="";
		try {
			if(customerid != null && !customerid.isEmpty())
			{
				wherecond = wherecond + " where pol = '"+pol+"' and surcharge_id = 'SC0001' and mm.mlo_code ='"+customerid+"'";
			}
			else {
				wherecond = wherecond + " where pol = '"+pol+"' and surcharge_id = 'SC0001'";
			}
		/*	
			 count4 = jdbcTemplate.queryForObject(PricingReportQueryUtil.countm40ratepolpod1 + wherecond,Integer.class, new Object[] {});

			 if(count4 > 0) {*/
					m40rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.m40ratepolpod1 + wherecond,Double.class, new Object[] {});
					if(m40rate == null ||m40rate ==0.0 ) {
						m40rate =0.0;
					}
			 /*}*/
		} catch (Exception e) {
			e.printStackTrace();
		}
		return m40rate;
	}

	
	@SuppressWarnings("unused")
	@Override
	public String refteus1(String dfpol, String dfpod, String voyage,String customerid,String slotid) {
		String teus = "";
		try {
			  if((customerid != null && !customerid.isEmpty()) && (slotid != null && !slotid.isEmpty())) {
	            	teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.refteus1custslot,String.class, new Object[] {dfpol,dfpod,voyage,customerid,slotid});
	            }
			  else  if(slotid != null && !slotid.isEmpty()) {
	            	teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.refteus1slot,String.class, new Object[] {dfpol,dfpod,voyage,slotid});

	            } 
			  else if(customerid != null && !customerid.isEmpty()) {
            	teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.refteus1cust,String.class, new Object[] {dfpol,dfpod,voyage,customerid});
            }
			
            else {
            	teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.refteus1,String.class, new Object[] {dfpol,dfpod,voyage});	
            }
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return teus;
	}

	@SuppressWarnings("unused")
	@Override
	public String refrate1(String dfpol, String dfpod,String customerid,String slotid) {
		String rate = "0";
		int count4 =0;
		try {
		/*	count4 = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1Count,Integer.class, new Object[] {dfpol,dfpod,customerid,slotid});
			if(count4 > 0) {*/
			
			if(customerid == null){
				if(slotid != null && !slotid.isEmpty()) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1slot,String.class, new Object[] {dfpol,dfpod,slotid});

				}	
				if( (Integer.parseInt(rate)==0) && customerid != null && !customerid.isEmpty()) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1cust,String.class, new Object[] {dfpol,dfpod,customerid});
					if(Integer.parseInt(rate)==0){
						rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1cust,String.class, new Object[] {dfpol,dfpod,slotid});
					}
				}
				if(Integer.parseInt(rate)==0) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1,String.class, new Object[] {dfpol,dfpod});
				}
				
			}
			else if(!customerid.contains(",")){
				
				  if((customerid != null && !customerid.isEmpty()) && (slotid != null && !slotid.isEmpty())) {
					    customerid = customerid.replace("'", "");
					    count4 = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1custslotcount,Integer.class, new Object[] {dfpol,dfpod,customerid,slotid});
						if(count4 > 0) {
						rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1custslot,String.class, new Object[] {dfpol,dfpod,customerid,slotid});
						}
						else {
							rate = "0";
						}
					
				}
				  else if( (Integer.parseInt(rate)==0) && customerid != null && !customerid.isEmpty()) {
						customerid = customerid.replace("'", "");
						  count4 = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1custcount,Integer.class, new Object[] {dfpol,dfpod,customerid});
							if(count4 > 0) {
						
						rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1cust,String.class, new Object[] {dfpol,dfpod,customerid});
						
							}
							else {
								rate = "0";
							}/*if(Integer.parseInt(rate)==0){
							rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1cust,String.class, new Object[] {dfpol,dfpod,slotid});
						}*/
					}
			else if(slotid != null && !slotid.isEmpty()) {
				  count4 = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1slotcount,Integer.class, new Object[] {dfpol,dfpod,slotid});
					if(count4 > 0) {
				
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1slot,String.class, new Object[] {dfpol,dfpod,slotid});
					
		
				
				if(Integer.parseInt(rate)==0) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1,String.class, new Object[] {dfpol,dfpod});
				}
					}
					else {
						rate = "0";
					}
					
			}
				
			}else{
				if(customerid != null && !customerid.isEmpty()) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1cust,String.class, new Object[] {dfpol,dfpod,customerid.split(",")[0]});
					if(Integer.parseInt(rate)==0){
						rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1cust,String.class, new Object[] {dfpol,dfpod,slotid});
					}
				}
				if(Integer.parseInt(rate)==0) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.refrate1,String.class, new Object[] {dfpol,dfpod});
				}
			}
			 
			 
			/*}
			else {
				rate = "0";
			}*/
			
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("No reefer rate present for pol - "+dfpol);
		}
		return rate;
	}

	
	
	
	@SuppressWarnings("unused")
	@Override
	public String imcoteus1(String dfpol, String dfpod, String voyage,String customerid,String slotid ) {
		String teus = "";
		try {
			
			if((slotid != null && !slotid.isEmpty()) && (customerid != null && !customerid.isEmpty())){
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoteus1custslot,String.class, new Object[] {dfpol,dfpod,voyage,customerid,slotid});

			}
			 
			else if(slotid != null && !slotid.isEmpty()){
					teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoteus1slot,String.class, new Object[] {dfpol,dfpod,voyage,slotid});

				}
			 else  if(customerid != null && !customerid.isEmpty()) {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoteus1cust,String.class, new Object[] {dfpol,dfpod,voyage,customerid});
			}
			
			else {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoteus1,String.class, new Object[] {dfpol,dfpod,voyage});
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return teus;
	}

	@SuppressWarnings("unused")
	@Override
	public Double imcoweight1(String dfpol, String dfpod,String customerid) {
		Double weight = 0.0;
		try {
			 if(customerid != null && !customerid.isEmpty()) {
				weight = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoweight1cust,Double.class, new Object[] {dfpol,dfpod,customerid});
			}
			else {
				weight = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoweight1,Double.class, new Object[] {dfpol,dfpod});
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}

	@SuppressWarnings("unused")
	@Override
	public String imcorate1(String dfpol, String dfpod,String customerid,String slotid) {
		String rate = "0";
		int count4 = 0;
		try {
			/*count4 = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate1Count,Integer.class, new Object[] {dfpol,dfpod});
			if(count4 > 0) {*/
			
			
			
			if(customerid == null){
				if (customerid != null && !customerid.isEmpty()) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate1slot,String.class, new Object[] {dfpol,dfpod,slotid});

				 }
				if( (Integer.parseInt(rate)==0) && customerid != null && !customerid.isEmpty()){
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate1cust,String.class, new Object[] {dfpol,dfpod,customerid});
					if(Integer.parseInt(rate)==0){
						rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate1cust,String.class, new Object[] {dfpol,dfpod,slotid});
					}
				}
				else if( (Integer.parseInt(rate)==0)) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate1,String.class, new Object[] {dfpol,dfpod});
				}
			}
			else if(!customerid.contains(",")){
				if (customerid != null && !customerid.isEmpty()) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate1slot,String.class, new Object[] {dfpol,dfpod,slotid});

				 }
				if( (Integer.parseInt(rate)==0) && customerid != null && !customerid.isEmpty()){
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate1cust,String.class, new Object[] {dfpol,dfpod,customerid});
					if(Integer.parseInt(rate)==0){
						rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate1cust,String.class, new Object[] {dfpol,dfpod,slotid});
					}
				}
				else if( (Integer.parseInt(rate)==0)) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate1,String.class, new Object[] {dfpol,dfpod});
				}
			}else{

				if(customerid != null && !customerid.isEmpty()) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate1cust,String.class, new Object[] {dfpol,dfpod,customerid.split(",")[0]});
					if(Integer.parseInt(rate)==0){
						rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate1cust,String.class, new Object[] {dfpol,dfpod,slotid});
					}
				}
				if( (Integer.parseInt(rate)==0)) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate1,String.class, new Object[] {dfpol,dfpod});
				}
			
			}
			
			/*}
			else {
				rate = "0";
			}*/
		
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("No IMCO rate present for pol - "+dfpol);
		}
		return rate;
	}

	
	
	@Override
	public String flexiteus1(String dfpol, String dfpod, String voyage,String customerid) {
		String teus = "";
		try {
			 if(customerid != null && !customerid.isEmpty()) {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.flexiteus1cust,String.class, new Object[] {dfpol,dfpod,voyage,customerid});
			}
			else {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.flexiteus1,String.class, new Object[] {dfpol,dfpod,voyage});
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return teus;
	}

	@Override
	public String flexirate1(String dfpol, String dfpod,String customerid) {
		String rate = "";
		try {
			 if(customerid != null && !customerid.isEmpty()) {
				
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.flexirate1cust,String.class, new Object[] {dfpol,dfpod,customerid});
			}
			else {
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.flexirate1,String.class, new Object[] {dfpol,dfpod});
			}
		
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("No reeflexi rate present for pol - "+dfpol);
		}
		return rate;
	}


	
	
	
	@SuppressWarnings("unused")
	@Override
	public Double teusRob(String pod, String voyage,String customerid,String slotid) {
		Double teus = 0.0;
		try {
			
			 if((slotid != null && !slotid.isEmpty())) {
					teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobValeforslot,Double.class, new Object[] {voyage,pod,slotid,slotid});

				//teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobValeforslot,Double.class, new Object[] {voyage,pod,customerid,slotid,customerid,slotid});
				}
			 else if(customerid != null && !customerid.isEmpty()) {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobValeforcust,Double.class, new Object[] {voyage,pod,customerid,customerid});
				}
			 
			 
			 else if((customerid != null && !customerid.isEmpty()) && (slotid != null && !slotid.isEmpty())){
					teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobValeforcustslot,Double.class, new Object[] {voyage,pod,customerid,slotid,customerid,slotid});

				 
				 
			 }
			 
			 
			else {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobVale,Double.class, new Object[] {voyage,pod});

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return teus;
	}

	@SuppressWarnings("unused")
	@Override
	public Double weightRob(String pod, String voyage,String customerid,String slotid) {
		Double weight = 0.0;
		try {
			
			 if(slotid != null && !slotid.isEmpty()) {
	        	   weight = jdbcTemplate.queryForObject(PricingReportQueryUtil.weightRobValeforslot,Double.class, new Object[] { voyage,pod,slotid,slotid}); 
	           }
			 else if(customerid != null && !customerid.isEmpty()) {
        	   weight = jdbcTemplate.queryForObject(PricingReportQueryUtil.weightRobValeforcust,Double.class, new Object[] { voyage,pod,customerid,customerid}); 
           }
			 
			 else if((customerid != null && !customerid.isEmpty()) && (slotid != null && !slotid.isEmpty()) ) {
	        	   weight = jdbcTemplate.queryForObject(PricingReportQueryUtil.weightRobValeforcustslot,Double.class, new Object[] { voyage,pod,customerid,slotid,customerid,slotid}); 

				 
				 
			 }
           
           else {
           weight = jdbcTemplate.queryForObject(PricingReportQueryUtil.weightRobVale,Double.class, new Object[] { voyage,pod});
           }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}

	@Override
	public int countnectVoy(String voyage) {
		int  nextVoy = 0;
		try {
          
         
			nextVoy = jdbcTemplate.queryForObject(PricingReportQueryUtil.countnextVoy,Integer.class, new Object[] { voyage});
       
		} catch (Exception e) {
			e.printStackTrace();
		}
		return nextVoy;
	}

	@Override
	public List<PricingReportBean> getdfpolpodREFER(String voyage) {
	  List<PricingReportBean> dfpolpodlistREFER = new ArrayList<>();
		
		try {

			dfpolpodlistREFER = jdbcTemplate.query(PricingReportQueryUtil.getdfpolpodREFER_LIST(voyage), new BeanPropertyRowMapper<>(PricingReportBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			
		}

		return dfpolpodlistREFER;
	}

	@Override
	public Double mtteusBasedonPOLPOD(String dfpol, String dfpod, String voyage, String customerid,String slotid) {
		Double m20rate = 0.0;
		int count3 = 0;
		String wherecond ="";
		try {
			 if((customerid != null && !customerid.isEmpty()) && (slotid != null && !slotid.isEmpty()) ) {
				 
				 
				
					wherecond = wherecond + " where pol = '"+dfpol+"' and  pod = '"+dfpod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"' and mm.mlo_code in(select unnest( string_to_array('"+customerid+"' , ',') ) )";
					 count3 = jdbcTemplate.queryForObject(PricingReportQueryUtil.countmtratepolpod + wherecond,Integer.class, new Object[] {});

				 if(count3 > 0) {

					m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.mtratepolpod+ " where pol = '"+dfpol+"' and  pod = '"+dfpod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"' and mm.mlo_code in(select unnest( string_to_array('"+customerid+"' , ',') ) ) ",Double.class, new Object[] {});
				 }
				 else {
						if(m20rate == null ||m20rate ==0.0 ) {
							m20rate =0.0;
						}
				 
				 
				 
				 }
				 
			 
			 }
			
			else  if(slotid != null && !slotid.isEmpty())
			{
				wherecond = wherecond + " where pol = '"+dfpol+"' and  pod = '"+dfpod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"'";
				 count3 = jdbcTemplate.queryForObject(PricingReportQueryUtil.countmtratepolpod + wherecond,Integer.class, new Object[] {});
				 if(count3 > 0) {
				 
					m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.mtratepolpod+ " where pol = '"+dfpol+"' and  pod = '"+dfpod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"' ",Double.class, new Object[] {});

				 }
				 else {
						if(m20rate == null ||m20rate ==0.0 ) {
							m20rate =0.0;
						}
				 
				 
				 
				 }
				 
			}
			 else if(customerid != null && !customerid.isEmpty())
				{
					if(customerid.contains(",")){
						customerid = customerid.split(",")[0];
					}
					wherecond = wherecond + " where pol = '"+dfpol+"' and  pod = '"+dfpod+"'  and surcharge_id = 'SC0001' and mm.mlo_code ='"+customerid+"'";
					 count3 = jdbcTemplate.queryForObject(PricingReportQueryUtil.countmtratepolpod + wherecond,Integer.class, new Object[] {});

					 if(count3 > 0) {
							m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.mtratepolpod+ " where pol = '"+dfpol+"' and  pod = '"+dfpod+"'  and surcharge_id = 'SC0001' and mm.mlo_code ='"+customerid+"' ",Double.class, new Object[] {});

					
					 }
					 else {
							if(m20rate == null ||m20rate ==0.0 ) {
								m20rate =0.0;
							}
					 
					 
					 
					 }
					
					
				}
			 
			else {
				wherecond = wherecond + " where pol = '"+dfpol+"' and  pod = '"+dfpod+"'  and surcharge_id = 'SC0001' ";
			

			 count3 = jdbcTemplate.queryForObject(PricingReportQueryUtil.countmtratepolpod + wherecond,Integer.class, new Object[] {});
	
			 
			if(count3 > 0) {
			m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.mtratepolpod + wherecond,Double.class, new Object[] {});	
			if(m20rate == null ||m20rate ==0.0 ) {
				m20rate =0.0;
			}
			/*if(m20rate == null ||m20rate ==0.0 ) {
				if(customerid != null && !customerid.isEmpty()) {
				
				//m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.mtratepolpod+ " where pol = '"+dfpol+"' and  pod = '"+dfpod+"'  and surcharge_id = 'SC0001' and mm.mlo_code ='"+customerid+"' ",Double.class, new Object[] {});
				}
		
				else if((customerid != null && !customerid.isEmpty()) && (slotid != null && !slotid.isEmpty()) ) {
					
					//m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.mtratepolpod+ " where pol = '"+dfpol+"' and  pod = '"+dfpod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"' and mm.mlo_code =in(select unnest( string_to_array('"+customerid+"' , ',') ) ) ",Double.class, new Object[] {});

					
					
				
				}
				
				else {
					//m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.mtratepolpod+ " where pol = '"+dfpol+"' and  pod = '"+dfpod+"'  and surcharge_id = 'SC0001' and mm1.mlo_code ='"+slotid+"' ",Double.class, new Object[] {});

					
				}
				//if(m20rate == null ||m20rate ==0.0 ) {
					if(m20rate == null) {
					m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.mtratepolpod+ " where pol = '"+dfpol+"' and  pod = '"+dfpod+"'  and surcharge_id = 'SC0001' and mm.mlo_code ='"+slotid+"' ",Double.class, new Object[] {});
					if(m20rate == null ||m20rate ==0.0 ) {
						m20rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.mtratepolpod+ " where pol = '"+dfpol+"' and  pod = '"+dfpod+"'  and surcharge_id = 'SC0001'  ",Double.class, new Object[] {});
						if(m20rate == null ||m20rate ==0.0 ) {
							m20rate =0.0;
						}
					}
				}
			}*/
			
			 }
			
			else {
				if(m20rate == null ||m20rate ==0.0 ) {
					m20rate =0.0;
				}
				
			}
			
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return m20rate;
	}

	@Override
	public List<PricingReportBean> getdfpolpodIMCO(String voyage) {
		 List<PricingReportBean> dfpolpodlistIMCO = new ArrayList<>();
			
			try {

				dfpolpodlistIMCO = jdbcTemplate.query(PricingReportQueryUtil.getdfpolpodIMCO_LIST(voyage), new BeanPropertyRowMapper<>(PricingReportBean.class));

			} catch (Exception e) {
				e.printStackTrace();
				
			}

			return dfpolpodlistIMCO;
	}

	@Override
public String imcoteus5one(String dfpol, String dfpod, String voyage, String customerid,String slotid) {

	String teus = "";
	try {
		 if((customerid != null && !customerid.isEmpty())&&(slotid != null && !slotid.isEmpty())) {
			teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoteusone5custslot,String.class, new Object[] {dfpol,dfpod,voyage,customerid,slotid});
		}
		 else if(slotid != null && !slotid.isEmpty()) {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoteusone5slot,String.class, new Object[] {dfpol,dfpod,voyage,slotid});

			}
		 
		 else if(customerid != null && !customerid.isEmpty()) {
				teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoteusone5cust,String.class, new Object[] {dfpol,dfpod,voyage,customerid});
			}
		 
		 
		 
		 
		 
		else {
			teus = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcoteusone5,String.class, new Object[] {dfpol,dfpod,voyage});
		}
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	return teus;

}

@Override
public String imcorate5one(String dfpol, String dfpod, String customerid,String slotid) {

	String rate = "0";
	int count4 = 0;
	try {
		
	/*	count4 = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15Count,Integer.class, new Object[] {dfpol,dfpod});
		if(count4 > 0) {*/
		if(customerid == null){
			if(slotid != null && !slotid.isEmpty()){
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15slot,String.class, new Object[] {dfpol,dfpod,slotid});
				//rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15slot,String.class, new Object[] {dfpol,dfpod,customerid,slotid});

			}
			if( (Integer.parseInt(rate)==0) && customerid != null && !customerid.isEmpty()){
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15cust,String.class, new Object[] {dfpol,dfpod,customerid});
				if (Integer.parseInt(rate)==0) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15cust,String.class, new Object[] {dfpol,dfpod,slotid});	
				}
			}
			else if (Integer.parseInt(rate)==0) {
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15,String.class, new Object[] {dfpol,dfpod});
			}
		}		
		
		
		else if(!customerid.contains(",")){
			if(slotid != null && !slotid.isEmpty()){
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15slot,String.class, new Object[] {dfpol,dfpod,slotid});
				//rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15slot,String.class, new Object[] {dfpol,dfpod,customerid,slotid});

			}
			
			 if((customerid != null && !customerid.isEmpty())&&(slotid != null && !slotid.isEmpty())) {
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15custslot,String.class, new Object[] {dfpol,dfpod,customerid,slotid});

				
			}
			if( (Integer.parseInt(rate)==0) && customerid != null && !customerid.isEmpty()){
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15cust,String.class, new Object[] {dfpol,dfpod,customerid});
				if (Integer.parseInt(rate)==0) {
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15cust,String.class, new Object[] {dfpol,dfpod,slotid});	
				}
			}
			else if (Integer.parseInt(rate)==0) {
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15,String.class, new Object[] {dfpol,dfpod});
			}
		}else{
			if(customerid != null && !customerid.isEmpty()) {
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15cust,String.class, new Object[] {dfpol,dfpod,customerid.split(",")[0]});
				if(Integer.parseInt(rate)==0){
					rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15cust,String.class, new Object[] {dfpol,dfpod,slotid});
				}
			}
			if( (Integer.parseInt(rate)==0)) {
				rate = jdbcTemplate.queryForObject(PricingReportQueryUtil.imcorate15,String.class, new Object[] {dfpol,dfpod});
			}
		}
		
		/*}
		else {
			rate = "0";
		}*/
	
	} catch (Exception e) {
		e.printStackTrace();
		System.out.println("No IMCO rate present for pol - "+dfpol);
	}
	return rate;

}

@Override
public List<PricingReportBean> getContainerReportData(String voyage,String custid,String slotid) {

	// TODO Auto-generated method stub
	List<PricingReportBean> getContainerReportData= new ArrayList<>();
	try
	{
		
		 if(custid != null && !custid.isEmpty()){
			 getContainerReportData=jdbcTemplate.query(PricingReportQueryUtil.GET_CONTAINERLIST_CUST,new BeanPropertyRowMapper<>(PricingReportBean.class),voyage,custid);
		 }
		 
		 else if(slotid != null && !slotid.isEmpty()){
			 getContainerReportData=jdbcTemplate.query(PricingReportQueryUtil.GET_CONTAINERLIST_SLOT,new BeanPropertyRowMapper<>(PricingReportBean.class),voyage,custid,slotid);
		 }
		 else {

			 	getContainerReportData=jdbcTemplate.query(PricingReportQueryUtil.GET_CONTAINERLIST,new BeanPropertyRowMapper<>(PricingReportBean.class),voyage);
		 	}
		}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return getContainerReportData;

}

@Override
public String getCustName(String custid) {
	
	String custname = "";


		try
		{
		
			custname = jdbcTemplate.queryForObject(PricingReportQueryUtil.GET_CustData, new Object[] { custid }, String.class);
			}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return custname;
}

@Override
public int getDfCount(String voyage,String custid,String slotid ) {

	int dfcount= 0;
	try {
//		custid = custid.substring(1, custid.length()-1);
		//
		  if(slotid != null && !slotid.isEmpty()) {
			 dfcount = jdbcTemplate.queryForObject(PricingReportQueryUtil.getDfCountslot,Integer.class, new Object[] {voyage,slotid});
		 }
		  
		  else if((slotid != null && !slotid.isEmpty())&& (custid != null && !custid.isEmpty())) {
				 dfcount = jdbcTemplate.queryForObject(PricingReportQueryUtil.getDfCountslotcust,Integer.class, new Object[] {voyage,custid,slotid});
			 }
		  else if(custid != null && !custid.isEmpty()) {
			  custid = custid.replaceAll("'" , "");
			 dfcount = jdbcTemplate.queryForObject(PricingReportQueryUtil.getDfCountCust,Integer.class, new Object[] {voyage,custid});
		 }
		
		 else {
			 dfcount = jdbcTemplate.queryForObject(PricingReportQueryUtil.getDfCount,Integer.class, new Object[] {voyage});
		 }
		
			

	} catch (Exception e) {
		e.printStackTrace();
	}
	return dfcount;

}

@Override
public Double teusMtRob(String pod, String voyage, String customerid,String slotid) {

	Double mtteus = 0.0;
	try {
		
		 if(slotid != null && !slotid.isEmpty()){
				mtteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobMTValeforslot,Double.class, new Object[] {voyage,pod,slotid,slotid});

		}
		 else if(customerid != null && !customerid.isEmpty()) {
			mtteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobMTValeforcust,Double.class, new Object[] {voyage,pod,customerid,customerid});
		}
		
		 
		 else if((slotid != null && !slotid.isEmpty()) &&(customerid != null && !customerid.isEmpty()) )
		 {
				mtteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobMTValeforcustslot,Double.class, new Object[] {voyage,pod,customerid,slotid,customerid,slotid});

			 
		 }
		else {
			mtteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobMTVale,Double.class, new Object[] {voyage,pod});

		}
	} catch (Exception e) {
		e.printStackTrace();
	}
	return mtteus;

}

@Override
public Double teusLDRob(String pod, String voyage, String customerid,String slotid) {
	Double ldteus = 0.0;
	try {
		
		 if(slotid != null && !slotid.isEmpty()) {
			ldteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobLDValeforslot,Double.class, new Object[] {voyage,pod,slotid,slotid});
		}
		 else  if((slotid != null && !slotid.isEmpty()) && (customerid != null && !customerid.isEmpty()) ){
				ldteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobLDValeforcustslot,Double.class, new Object[] {voyage,pod,customerid,slotid,customerid,slotid});
			}
		 else if(customerid != null && !customerid.isEmpty()) {
			ldteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobLDValeforcust,Double.class, new Object[] {voyage,pod,customerid,customerid});
		}
		
		else {
			ldteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.tuesRobLDVale,Double.class, new Object[] {voyage,pod});

		}
	} catch (Exception e) {
		e.printStackTrace();
	}
	return ldteus;
}

@Override
public Double Mtteus(String pol, String pod, String polseq, String podseq, String voyage, String customerid,String slotid) {

	Double Mtteus = 0.0;
	try {
		
		  if((slotid != null && !slotid.isEmpty()) && (customerid != null && !customerid.isEmpty()) ){
			Mtteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.MTtuesValeforcustslot,Double.class, new Object[] {pol, pod,voyage,slotid,polseq,podseq,customerid});
		}
		  else  if(slotid != null && !slotid.isEmpty()) {
			Mtteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.MTtuesValeforslot,Double.class, new Object[] {pol, pod,voyage,slotid,polseq,podseq});
		}
		 else if(customerid != null && !customerid.isEmpty()) {
			Mtteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.MTtuesValeforcust,Double.class, new Object[] {pol, pod,voyage,customerid,polseq,podseq});
		}
		 
		else {
			Mtteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.MTtuesVale,Double.class, new Object[] {pol, pod,voyage,polseq,podseq});

		}
	} catch (Exception e) {
		e.printStackTrace();
	}
	return Mtteus;

}

@Override
public Double Ldteus(String pol, String pod, String polseq, String podseq, String voyage, String customerid,String slotid) {

	Double Ldteus = 0.0;
	try {
		  if((slotid != null && !slotid.isEmpty()) && (customerid != null && !customerid.isEmpty()) ){
			Ldteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.LDtuesValeforcustslot,Double.class, new Object[] {pol, pod,voyage,slotid,customerid,polseq,podseq,});
		}
		  else if(slotid != null && !slotid.isEmpty()){
			Ldteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.LDtuesValeforslot,Double.class, new Object[] {pol, pod,voyage,slotid,polseq,podseq});
		}
		 else if(customerid != null && !customerid.isEmpty()) {
			Ldteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.LDtuesValeforcust,Double.class, new Object[] {pol, pod,voyage,customerid,polseq,podseq});
		}
		 
		 

		else {
			Ldteus = jdbcTemplate.queryForObject(PricingReportQueryUtil.LDtuesVale,Double.class, new Object[] {pol, pod,voyage,polseq,podseq});

		}
	} catch (Exception e) {
		e.printStackTrace();
	}
	return Ldteus;

}

@Override
public Integer dfmtrate(String customerid, String slotid) {

	Integer dfmtrate = 0;
	try {
		//if(!customerid.contains(",")){
		if((customerid != null && !customerid.isEmpty())&&(slotid != null && !slotid.isEmpty()))
		{
			
			customerid = customerid.replace("'", "");
			 int count = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtratecustslotcount,Integer.class, new Object[] {customerid,slotid});			 
			 if(count>0) {
			if((customerid != null && !customerid.isEmpty())&& (slotid != null && !slotid.isEmpty()))
			{
				 dfmtrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtratecustslot,Integer.class, new Object[] {customerid,slotid});
			}
			if(dfmtrate == null || dfmtrate==0) {
				 dfmtrate = 0;
			 }
			
		}
		else {
			if(dfmtrate == null || dfmtrate==0) {
				 dfmtrate = 0;
			 }	
		}
		}
		
		
		
		else if (slotid != null && !slotid.isEmpty()){			
			 int count = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtrateCOUNT,Integer.class, new Object[] {slotid});			 
			 if(count>0) {
			if (slotid != null && !slotid.isEmpty())
			{
				 dfmtrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtrateslot,Integer.class, new Object[] {slotid});
			}	
			if(dfmtrate == null || dfmtrate==0) {
				 dfmtrate = 0;
			 }
				
			}
			else {
				if(dfmtrate == null || dfmtrate==0) {
					 dfmtrate = 0;
				 }			
			
		}
		}
		
		
		else if(customerid != null && !customerid.isEmpty()){		
			
			 customerid = customerid.replace("'", "");
			 int count = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtrateCOUNT, new Object[] { customerid }, Integer.class);



			 if(count > 0) {
			if(dfmtrate==null || dfmtrate==0) {
				 dfmtrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtrate,Integer.class, new Object[] {customerid});
			}
			if(dfmtrate == null || dfmtrate==0) {
				 dfmtrate = 0;
			 }	
			
			
				
			}
			else {
				if(dfmtrate == null || dfmtrate==0) {
					 dfmtrate = 0;
				 }	
			}
			
			
		}
		
		
		
		
		else{
			if(dfmtrate==null || dfmtrate==0) {
				dfmtrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtrate,Integer.class, new Object[] {customerid.split(",")[0]});
			}
			if(dfmtrate==null || dfmtrate==0) {
				dfmtrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtrate,Integer.class, new Object[] {slotid});
			}
		}
		
		 
		 
		/* if(dfmtrate == null) {
			 dfmtrate = 0;
		 }*/
		
	} catch (Exception e) {
		e.printStackTrace();
		
	}
	return dfmtrate;

}

@Override
public Integer dfmtvolume(String customerid, String slotid) {
	Integer dfmtvolume =0;
	try {
		if((customerid != null && !customerid.isEmpty())&&(slotid != null && !slotid.isEmpty()))
		{
		//if(!customerid.contains(",")){
			 customerid = customerid.replace("'", "");
			 int count = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtvolumecustSlotcount, new Object[] { customerid,slotid }, Integer.class);



			 if(count > 0) {
			if((customerid != null && !customerid.isEmpty())&&(slotid != null && !slotid.isEmpty()))
			{
				 dfmtvolume = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtvolumecustSlot,Integer.class, new Object[] {customerid,slotid});
			}
			
			if(dfmtvolume == null || dfmtvolume==0) {
				dfmtvolume = 0;
			 }	
			
			
		}
		else {
			if(dfmtvolume == null || dfmtvolume==0) {
				dfmtvolume = 0;
			 }	
		}
		}
			
		
		
		
		else if (slotid != null && !slotid.isEmpty()){
			
			
			int  count = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtvolumecount,Integer.class, new Object[] {slotid});
			
			
			if(count>0) {
			
			
			if(slotid != null && !slotid.isEmpty())
			{
				 dfmtvolume = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtvolumeSlot,Integer.class, new Object[] {slotid});

			}
			 if(dfmtvolume == null) {
				 dfmtvolume = 0;
			 }
			
			
			
		}
			else {
				 if(dfmtvolume == null) {
					 dfmtvolume = 0;
				 }
			}
		}
		
		else if(customerid != null && !customerid.isEmpty()){
			
			 customerid = customerid.replace("'", "");
			 int count = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtvolumecount, new Object[] { customerid }, Integer.class);



		 if(count > 0) {
		
		//else if(!customerid.contains(",")){
		
			if(dfmtvolume==null || dfmtvolume==0) {
				dfmtvolume = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtvolume,Integer.class, new Object[] {customerid});
			}
			if(dfmtvolume == null || dfmtvolume==0) {
				dfmtvolume = 0;
			 }
			
			
		 }else {
				if(dfmtvolume == null || dfmtvolume==0) {
					dfmtvolume = 0;
				 }	
			}
		}else{
			if(dfmtvolume==null || dfmtvolume==0) {
				dfmtvolume = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtvolume,Integer.class, new Object[] {customerid.split(",")[0]});
			}
			if(dfmtvolume==null || dfmtvolume==0) {
				dfmtvolume = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfmtvolume,Integer.class, new Object[] {slotid});
			}
		}
		
		 /*
		 if(dfmtvolume == null) {
			 dfmtvolume = 0;
		 }*/
		
	} catch (Exception e) {
		e.printStackTrace();
		
	}
	return dfmtvolume;
}

@Override
public Integer dfldnrate(String customerid, String slotid) {
	Integer dfldnrate = 0;
	try {
		//if(!customerid.contains(",")){
		if((customerid != null && !customerid.isEmpty())&& (slotid != null && !slotid.isEmpty()))
		{
			
			 customerid = customerid.replace("'", "");
			 int count = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnratecustslotcount, new Object[] { customerid,slotid }, Integer.class);



		 if(count > 0) {
			
			
			
			if((customerid != null && !customerid.isEmpty())&& (slotid != null && !slotid.isEmpty()))
			{
				 dfldnrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnratecustslot,Integer.class, new Object[] {customerid,slotid});
			}
			if(dfldnrate == null || dfldnrate==0) {
				 dfldnrate = 0;
			 }
			/*if(dfldnrate==null || dfldnrate==0) {
				dfldnrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnrate,Double.class, new Object[] {customerid});
			}
			if(dfldnrate==null || dfldnrate==0) {
				dfldnrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnrate,Double.class, new Object[] {slotid});
			}*/
			
		 }else {
			 if(dfldnrate==null || dfldnrate==0) {
					dfldnrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnrate1,Integer.class, new Object[] {slotid});
			 }
			 else if(dfldnrate == null || dfldnrate==0) {
					dfldnrate = 0;
				 }	
			}
		}
		else if (slotid != null && !slotid.isEmpty()){
			int  count = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnrateslotcount,Integer.class, new Object[] {slotid});

			if(count>0)
			{
			
			if (slotid != null && !slotid.isEmpty())
			{
				 dfldnrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnrateslot,Integer.class, new Object[] {slotid});
			}
			if(dfldnrate == null) {
				 dfldnrate = 0;
			 }
			}
			else {
				if(dfldnrate == null) {
					 dfldnrate = 0;
				 }
				
				
			}
			
		}
		else if(customerid != null && !customerid.isEmpty()){
			
			customerid = customerid.replace("'", "");
			 int count = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnratecountcust, new Object[] { customerid }, Integer.class);



		 if(count > 0) {		
			if(dfldnrate==null || dfldnrate==0) {
				dfldnrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnrate,Integer.class, new Object[] {customerid});
			}
			if(dfldnrate == null) {
				 dfldnrate = 0;
			 }
			
		 }
			else {
			
				if(dfldnrate == null || dfldnrate==0) {
					 dfldnrate = 0;
				 }
				
				
			}
		}else{
			if(dfldnrate==null || dfldnrate==0) {
				dfldnrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnrateslot,Integer.class, new Object[] {customerid.split(",")[0]});
			}
			if(dfldnrate==null || dfldnrate==0) {
				dfldnrate = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnrate,Integer.class, new Object[] {slotid});
			}
		}
		/* if(dfldnrate == null) {
			 dfldnrate = 0;
		 }*/
		
	} catch (Exception e) {
		e.printStackTrace();
		
	}
	return dfldnrate;
}

@Override
public Integer dfldnvolume(String customerid, String slotid) {
	Integer dfldnvolume = 0;
	try {
		//if(!customerid.contains(",")){
			
		if((customerid != null && !customerid.isEmpty())&&(slotid != null && !slotid.isEmpty()))
		{
			 customerid = customerid.replace("'", "");
			 int count = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnvolumecustslotcount, new Object[] { customerid,slotid }, Integer.class);



		 if(count > 0) {
			if((customerid != null && !customerid.isEmpty())&&(slotid != null && !slotid.isEmpty()))
			{
				 dfldnvolume = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnvolumecustslot,Integer.class, new Object[] {customerid,slotid});

			}
			 if(dfldnvolume == null || dfldnvolume==0) {
				 dfldnvolume = 0;
			 }
		
		 }
		else {			
			
			if(dfldnvolume==null || dfldnvolume==0) {
				dfldnvolume = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnvolume1,Integer.class, new Object[] {slotid});
			}
			if(dfldnvolume == null || dfldnvolume==0) {
				dfldnvolume = 0;
			 }
		}
			
		}
		
		else if (slotid != null && !slotid.isEmpty()){
			 int count  = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnvolumeslotcount,Integer.class, new Object[] {slotid});	
			 if(count>0)
			 {
			if(slotid != null && !slotid.isEmpty())
			{
				 dfldnvolume = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnvolumeslot,Integer.class, new Object[] {slotid});
			}
			 if(dfldnvolume == null || dfldnvolume==0) {
				 dfldnvolume = 0;
			 }
			 }			 
			 else {
				 if(dfldnvolume == null || dfldnvolume==0) {
					 dfldnvolume = 0;
				 }
				 
			 }
			
		}
		else if(customerid != null && !customerid.isEmpty()){
			customerid = customerid.replace("'", "");
			 int count = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnratecountcust, new Object[] { customerid }, Integer.class);



		 if(count > 0) {
		//else if(!customerid.contains(",")){
			
			if(dfldnvolume==null || dfldnvolume==0) {
				dfldnvolume = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnvolume,Integer.class, new Object[] {customerid});
			}
			 if(dfldnvolume == null || dfldnvolume==0) {
				 dfldnvolume = 0;
			 }
			
			
		 }			 
		 else {
			 if(dfldnvolume == null) {
				 dfldnvolume = 0;
			 }
		 }
		}else{
			if(dfldnvolume==null || dfldnvolume==0) {
				dfldnvolume = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnvolume,Integer.class, new Object[] {customerid.split(",")[0]});
			}
			if(dfldnvolume==null || dfldnvolume==0) {
				dfldnvolume = jdbcTemplate.queryForObject(PricingReportQueryUtil.dfldnvolume,Integer.class, new Object[] {slotid});
			}
		}
		 
		
		 if(dfldnvolume == null || dfldnvolume==0) {
			 dfldnvolume = 0;
		 }
		 
	} catch (Exception e) {
		e.printStackTrace();
		
	}
	return dfldnvolume;
}
	
}
