package com.feedertech.salesmktg.reports.quotvsgenTariffReport;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.reports.freightReport.CustomerTariffReportBean;
import com.feedertech.salesmktg.reports.freightReport.FreightReportBean;
import com.feedertech.salesmktg.reports.freightReport.FreightReportQueryUtil;
import com.feedertech.salesmktg.reports.freightReport.FreightReportResultBean;

@Repository
public class QuotVSGenTariffDAOImpl implements QuotVSGenTariffDAO{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	@Override
	public FreightReportResultBean viewExcelReport(FreightReportBean bean) {
		// TODO Auto-generated method stub
		FreightReportResultBean rBean = new FreightReportResultBean();
		List<QuotVSGenTariffBean> lFreightReportBean = new ArrayList<>();
		String pol = "", pod = "", polIso = "", podIso = "", Sector = "", Query = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isagent=userDetails.isAgent();
		 String portstr=userDetails.getUserPortStr();
		try {
		
			String polarr[] = bean.getPol().split(",");
			for(int i=0;i<polarr.length;i++) {
				if(pol == "") {
					pol = polarr[i];					
				}else {
					pol += ","+polarr[i];
				}
			}
			
			pol = pol.replaceAll("'", "");
			
			String podarr[] = bean.getPod().split(",");
			for(int i=0;i<podarr.length;i++) {
				if(pod == "") {
					pod = podarr[i];					
				}else {
					pod += ","+podarr[i];
				}
			}
			
			pod = pod.replaceAll("'", "");
			
			String polIsoarr[] = bean.getPoliso().split(",");
			for(int i=0;i<polIsoarr.length;i++) {
				if(polIso == "") {
					polIso = polIsoarr[i];					
				}else {
					polIso += ","+polIsoarr[i];
				}
			}
			
			polIso = polIso.replaceAll("'", "");
			
			String podIsoarr[] = bean.getPodiso().split(",");
			for(int i=0;i<podIsoarr.length;i++) {
				if(podIso == "") {
					podIso = podIsoarr[i];					
				}else {
					podIso += ","+podIsoarr[i];
				}
			}
			
			podIso = podIso.replaceAll("'", "");
		
			String sectorarr[] = bean.getSector().split(",");
			for(int i=0;i<sectorarr.length;i++) {
				if(Sector == "") {
					Sector = sectorarr[i];					
				}else {
					Sector += ","+sectorarr[i];
				}
			}
			
			Sector = Sector.replaceAll("'", "");
			
			String mlo = bean.getMloshtname();
			String formdate=bean.getFrmDate();
			String todate=bean.getToDate();
			
//			String Query = "select quottype , quotation_no quotationNo , customer , sector , pol , pod , coalesce(pot,'-') pot , coalesce(terms_of_shipment,'-') shipment, valid_from quotvalidFrom,"
//					+ " gnl_valid_from tariffvalidFrom, valid_till quotvalidTill, gnl_valid_till tariffvalidTill, coalesce(vessel,'-') vessel , coalesce(of_m20,0) qm20, coalesce(gnl_of_m20,0) tm20, coalesce(of_m40,0) qm40,"
//					+ " coalesce(gnl_of_m40,0) tm40, coalesce(of_d20,0) qd20, coalesce(gnl_of_d20,0) td20, coalesce(of_d40,0) qd40, coalesce(gnl_of_d40,0) td40, coalesce(of_r20,0) qr20, coalesce(gnl_of_r20,0) tr20, coalesce(of_r40,0) qr40, coalesce(gnl_of_r40,0) tr40, coalesce(imco_d20,0) qdi20,"
//					+ " coalesce(gnl_imco_d20,0) tdi20, coalesce(imco_d40,0) qdi40, coalesce(gnl_imco_d40,0) tdi40, coalesce(baf_m20,0) qbm20, coalesce(gnl_baf_m20,0) tbm20, coalesce(baf_m40,0) qbm40, coalesce(gnl_baf_m40,0) tbm40, coalesce(baf_d20,0) qbd20,"
//					+ " coalesce(gnl_baf_d20,0) tbd20, coalesce(baf_d40,0) qbd40, coalesce(gnl_baf_d40,0) tbd40, coalesce(ewri_m20,0) qem20, coalesce(gnl_ewri_m20,0) tem20, coalesce(ewri_m40,0) qem40, coalesce(gnl_ewri_m40,0) tem40, coalesce(ewri_d20,0) qed20,"
//					+ " coalesce(gnl_ewri_d20,0) ted20, coalesce(ewri_d40,0) qed40, coalesce(gnl_ewri_d40,0) ted40, coalesce(remarks,'-') remarks , coalesce(gnl_remarks,'-') tremarks "
//					+ " from  fn_get_quotation_vs_gen_tariff_user_bsd('"+mlo+"','"+pol+"','"+pod+"','"+polIso+"','"+podIso+"','"+formdate+"','"+todate+"','"+userId+"',"+isagent+",'"+portstr+"','"+Sector+"')";
//
//			lFreightReportBean = jdbcTemplate.query(Query,new BeanPropertyRowMapper<>(QuotVSGenTariffBean.class));
			
			if(bean.getBason().equalsIgnoreCase("VP")) {
			
			if(!bean.getMethod().equalsIgnoreCase("oneoff")) {
			Query = "select quotation quotationNo ,quot_mlo customer , quot_sector sector ,quot_pol pol ,quot_pod pod ,quot_validfrom quotvalidFrom,"
					+ " quot_validtill quotvalidTill, coalesce(qof_m20,0) qm20, coalesce(qof_m40,0) qm40,coalesce(qof_d20,0) qd20, coalesce(qof_d40,0) qd40, coalesce(qof_r20,0) qr20,"
					+ " coalesce(qof_r40,0) qr40, coalesce(qimco_d20,0) qdi20,coalesce(qimco_d40,0) qdi40, coalesce(qbaf_m20,0) qbm20, coalesce(qbaf_m40,0) qbm40,"
					+ " coalesce(qbaf_d20,0) qbd20,coalesce(qbaf_d40,0) qbd40, coalesce(qewri_m20,0) qem20, coalesce(qewri_m40,0) qem40, coalesce(qewri_d20,0) qed20,"
					+ " coalesce(qewri_d40,0) qed40, rr_quot rrquotationNo ,rr_mlo rrcustomer , rr_sector rrsector ,rr_pol rrpol ,rr_pod rrpod ,rr_validfrom tariffvalidFrom,"
					+ " rr_validtill tariffvalidTill, coalesce(crof_m20,0) tm20, coalesce(crof_m40,0) tm40, coalesce(crof_d20,0) td20, coalesce(crof_d40,0) td40,"
					+ " coalesce(crof_r20,0) tr20, coalesce(crof_r40,0) tr40,coalesce(crimco_d20,0) tdi20, coalesce(crimco_d40,0) tdi40,coalesce(crbaf_m20,0) tbm20,"
					+ " coalesce(crbaf_m40,0) tbm40,coalesce(crbaf_d20,0) tbd20, coalesce(crbaf_d40,0) tbd40, coalesce(crewri_m20,0) tem20, coalesce(crewri_m40,0) tem40,"
					+ " coalesce(crewri_d20,0) ted20, coalesce(crewri_d40,0) ted40 "
					+ " from  quot_vs_gnl_rr('"+mlo+"','"+pol+"','"+pod+"','"+polIso+"','"+podIso+"','"+formdate+"','"+todate+"','"+Sector+"')";
			} else {
				Query = "select quotation quotationNo ,quot_mlo customer , quot_sector sector ,quot_pol pol ,quot_pod pod ,quot_validfrom quotvalidFrom,"
						+ " quot_validtill quotvalidTill, coalesce(qof_m20,0) qm20, coalesce(qof_m40,0) qm40,coalesce(qof_d20,0) qd20, coalesce(qof_d40,0) qd40, coalesce(qof_r20,0) qr20,"
						+ " coalesce(qof_r40,0) qr40, coalesce(qimco_d20,0) qdi20,coalesce(qimco_d40,0) qdi40, coalesce(qbaf_m20,0) qbm20, coalesce(qbaf_m40,0) qbm40,"
						+ " coalesce(qbaf_d20,0) qbd20,coalesce(qbaf_d40,0) qbd40, coalesce(qewri_m20,0) qem20, coalesce(qewri_m40,0) qem40, coalesce(qewri_d20,0) qed20,"
						+ " coalesce(qewri_d40,0) qed40, rr_quot rrquotationNo ,rr_mlo rrcustomer , rr_sector rrsector ,rr_pol rrpol ,rr_pod rrpod ,rr_validfrom tariffvalidFrom,"
						+ " rr_validtill tariffvalidTill, coalesce(crof_m20,0) tm20, coalesce(crof_m40,0) tm40, coalesce(crof_d20,0) td20, coalesce(crof_d40,0) td40,"
						+ " coalesce(crof_r20,0) tr20, coalesce(crof_r40,0) tr40,coalesce(crimco_d20,0) tdi20, coalesce(crimco_d40,0) tdi40,coalesce(crbaf_m20,0) tbm20,"
						+ " coalesce(crbaf_m40,0) tbm40,coalesce(crbaf_d20,0) tbd20, coalesce(crbaf_d40,0) tbd40, coalesce(crewri_m20,0) tem20, coalesce(crewri_m40,0) tem40,"
						+ " coalesce(crewri_d20,0) ted20, coalesce(crewri_d40,0) ted40 "
						+ " from  quot_vs_gnl_rr_oneoff('"+mlo+"','"+pol+"','"+pod+"','"+polIso+"','"+podIso+"','"+formdate+"','"+todate+"','"+Sector+"')";
			}
			
			} else {
				
				if(!bean.getMethod().equalsIgnoreCase("oneoff")) {
					Query = "select quotation quotationNo ,quot_mlo customer , quot_sector sector ,quot_pol pol ,quot_pod pod ,quot_validfrom quotvalidFrom,"
							+ " quot_validtill quotvalidTill, coalesce(qof_m20,0) qm20, coalesce(qof_m40,0) qm40,coalesce(qof_d20,0) qd20, coalesce(qof_d40,0) qd40, coalesce(qof_r20,0) qr20,"
							+ " coalesce(qof_r40,0) qr40, coalesce(qimco_d20,0) qdi20,coalesce(qimco_d40,0) qdi40, coalesce(qbaf_m20,0) qbm20, coalesce(qbaf_m40,0) qbm40,"
							+ " coalesce(qbaf_d20,0) qbd20,coalesce(qbaf_d40,0) qbd40, coalesce(qewri_m20,0) qem20, coalesce(qewri_m40,0) qem40, coalesce(qewri_d20,0) qed20,"
							+ " coalesce(qewri_d40,0) qed40, rr_quot rrquotationNo ,rr_mlo rrcustomer , rr_sector rrsector ,rr_pol rrpol ,rr_pod rrpod ,rr_validfrom tariffvalidFrom,"
							+ " rr_validtill tariffvalidTill, coalesce(crof_m20,0) tm20, coalesce(crof_m40,0) tm40, coalesce(crof_d20,0) td20, coalesce(crof_d40,0) td40,"
							+ " coalesce(crof_r20,0) tr20, coalesce(crof_r40,0) tr40,coalesce(crimco_d20,0) tdi20, coalesce(crimco_d40,0) tdi40,coalesce(crbaf_m20,0) tbm20,"
							+ " coalesce(crbaf_m40,0) tbm40,coalesce(crbaf_d20,0) tbd20, coalesce(crbaf_d40,0) tbd40, coalesce(crewri_m20,0) tem20, coalesce(crewri_m40,0) tem40,"
							+ " coalesce(crewri_d20,0) ted20, coalesce(crewri_d40,0) ted40 "
							+ " from  quot_vs_gnl_rr_crd('"+mlo+"','"+pol+"','"+pod+"','"+polIso+"','"+podIso+"','"+formdate+"','"+todate+"','"+Sector+"')";
					} else {
						Query = "select quotation quotationNo ,quot_mlo customer , quot_sector sector ,quot_pol pol ,quot_pod pod ,quot_validfrom quotvalidFrom,"
								+ " quot_validtill quotvalidTill, coalesce(qof_m20,0) qm20, coalesce(qof_m40,0) qm40,coalesce(qof_d20,0) qd20, coalesce(qof_d40,0) qd40, coalesce(qof_r20,0) qr20,"
								+ " coalesce(qof_r40,0) qr40, coalesce(qimco_d20,0) qdi20,coalesce(qimco_d40,0) qdi40, coalesce(qbaf_m20,0) qbm20, coalesce(qbaf_m40,0) qbm40,"
								+ " coalesce(qbaf_d20,0) qbd20,coalesce(qbaf_d40,0) qbd40, coalesce(qewri_m20,0) qem20, coalesce(qewri_m40,0) qem40, coalesce(qewri_d20,0) qed20,"
								+ " coalesce(qewri_d40,0) qed40, rr_quot rrquotationNo ,rr_mlo rrcustomer , rr_sector rrsector ,rr_pol rrpol ,rr_pod rrpod ,rr_validfrom tariffvalidFrom,"
								+ " rr_validtill tariffvalidTill, coalesce(crof_m20,0) tm20, coalesce(crof_m40,0) tm40, coalesce(crof_d20,0) td20, coalesce(crof_d40,0) td40,"
								+ " coalesce(crof_r20,0) tr20, coalesce(crof_r40,0) tr40,coalesce(crimco_d20,0) tdi20, coalesce(crimco_d40,0) tdi40,coalesce(crbaf_m20,0) tbm20,"
								+ " coalesce(crbaf_m40,0) tbm40,coalesce(crbaf_d20,0) tbd20, coalesce(crbaf_d40,0) tbd40, coalesce(crewri_m20,0) tem20, coalesce(crewri_m40,0) tem40,"
								+ " coalesce(crewri_d20,0) ted20, coalesce(crewri_d40,0) ted40 "
								+ " from  quot_vs_gnl_rr_oneoff_crd('"+mlo+"','"+pol+"','"+pod+"','"+polIso+"','"+podIso+"','"+formdate+"','"+todate+"','"+Sector+"')";
					}
				
			}
			
			System.out.println(Query);

			lFreightReportBean = jdbcTemplate.query(Query,new BeanPropertyRowMapper<>(QuotVSGenTariffBean.class));
			
			if(!lFreightReportBean.isEmpty()) {
				rBean.setlQuotVSGenTariffBean(lFreightReportBean);
				rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
				rBean.setlQuotVSGenTariffBean(new ArrayList<>());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	
	
}
