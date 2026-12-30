package com.feedertech.finance.controlscreen.jvreport;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDAO;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherResultBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class JvReportDAOImpl implements JvReportDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(JvReportDAOImpl.class);
	@Autowired
	DataSource dataSource;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	JournalVoucherDAO objJournalVoucherDAO;

	@Override
	public List<JvReportBean> getJvReport(JvReportBean ibean) {
		List<JvReportBean> list = new ArrayList<>();
		try {
			String validFrom = checkNullValue(ibean.getValidFrom());
			String validTo = checkNullValue(ibean.getValidTo());
			String customer = checkNullValue(ibean.getCustomer());
			String slot = checkNullValue(ibean.getSlot());
			String pol = checkNullValue(ibean.getPol());
			String pod = checkNullValue(ibean.getPod());
		//	String voyage = checkNullValue(ibean.getVoyage());
			String jvtype = checkNullValue(ibean.getJvtype());
			String voyageId = checkNullValue(ibean.getVoyageId());
			String query = "";
			
			String companyCodes1[] = ibean.getVoyage().split(",");
			String voyage = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (voyage == "") {
						voyage = "'" + companyCodes1[i] + "'";
					} else {
						voyage+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/

			if (!checkNullValue(jvtype).equals("")) {
				query += "  and JV_TARIFF_PARTNER_ID='" + jvtype + "'";
			}else{
				jvtype="''";
			}

			if (!checkNullValue(validFrom).equals("")) {
				query += " and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy') >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			if (!checkNullValue(validTo).equals("")) {
				query += "  and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy')  " + " <=to_date('" + validTo + "','dd/mm/yyyy')";
			}
			if (!checkNullValue(customer).equals("")) {
				query += "  and Mlo='" + customer + "'";
			}
			if (!checkNullValue(slot).equals("")) {
				query += "  and SLOT_CODE='" + slot + "'";
			}
			if (!checkNullValue(pol).equals("")) {
				query += "  and pol='" + pol + "'";
			}
			if (!checkNullValue(pod).equals("")) {
				query += "  and pod='" + pod + "'";
			}
			if (!checkNullValue(voyage).equals("")) {
				query += "  and voyage_id in (" + voyage + ")";
			}
			
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvReportQueryUtil.GET_EXCEL_QUERY + " from ( " + " select * from vw_jv_report("+jvtype+","+voyage+") " + ") a where voyage_id is not null"  + query + " order by voyage_id,pol,pod "
					);

			for (Map row : rows) {
				JvReportBean bean = new JvReportBean();
				bean.setVoyage(checkNullValue(String.valueOf(row.get("voyage_id"))));
				bean.setSector(checkNullValue(String.valueOf(row.get("sector_id"))));
				bean.setPol(checkNullValue(String.valueOf(row.get("pol"))));
				bean.setPod(checkNullValue(String.valueOf(row.get("pod"))));
				bean.setJvtypeName(checkNullValue(String.valueOf(row.get("JV_TYPE_NAME"))));
				bean.setCustomer(checkNullValue(String.valueOf(row.get("mlo_short_name"))));
				bean.setSlot(checkNullValue(String.valueOf(row.get("slotname"))));
				bean.setR20qty(checkNullValue(String.valueOf(row.get("R20"))));
				bean.setR40qty(checkNullValue(String.valueOf(row.get("R40"))));
				bean.setRi20qty(checkNullValue(String.valueOf(row.get("RI20"))));
				bean.setRi40qty(checkNullValue(String.valueOf(row.get("RI40"))));
				bean.setDi20qty(checkNullInteger(String.valueOf(row.get("DI20"))));
				bean.setDi40qty(checkNullInteger(String.valueOf(row.get("DI40"))));

				bean.setTotalempty20(checkNullInteger(String.valueOf(row.get("TOTAL_EMPTY_40"))));
				bean.setTotalempty40(checkNullInteger(String.valueOf(row.get("TOTAL_LADEN_20"))));

				bean.setTotalladen20(checkNullInteger(String.valueOf(row.get("TOTAL_LADEN_20"))));
				bean.setTotalladen40(checkNullInteger(String.valueOf(row.get("TOTAL_LADEN_40"))));

				bean.setTotalteus(checkNullValue(String.valueOf(row.get("TOTALTEUS"))));
				bean.setSlotloss(checkNullInteger(String.valueOf(row.get("OOG_SLOT_LOSS"))));

				bean.setM20rate(checkNullValue(String.valueOf(row.get("M20qty"))));
				bean.setM40rate(checkNullValue(String.valueOf(row.get("M40qty"))));

				bean.setR20rate(checkNullValue(String.valueOf(row.get("R20qty"))));
				bean.setR40rate(checkNullValue(String.valueOf(row.get("R40qty"))));

				bean.setD20rate(checkNullValue(String.valueOf(row.get("D20qty"))));
				bean.setD40rate(checkNullValue(String.valueOf(row.get("D40qty"))));

				bean.setImco20(checkNullInteger(String.valueOf(row.get("IMCOD20qty"))));
				bean.setImco40(checkNullInteger(String.valueOf(row.get("IMCOD40qty"))));

				bean.setOog20rate(checkNullValue(String.valueOf(row.get("OOG20qty"))));
				bean.setOog40rate(checkNullValue(String.valueOf(row.get("OOG40qty"))));

				bean.setRevenue(checkNullValue(String.valueOf(row.get("rev"))));
				bean.setRemarks(checkNullValue(String.valueOf(row.get("REMARKS"))));
				bean.setJvtariff(checkNullValue(String.valueOf(row.get("JV_TARIFF_NO"))));
				bean.setSailingdate(checkNullValue(String.valueOf(row.get("sailing_dt"))));
				bean.setCategory(checkNullValue(String.valueOf(row.get("MLO_CATEGORY"))));

				list.add(bean);

			}

		} catch (Exception e) {
e.printStackTrace();
		}
		return list;

	}

	@Override
	public List<Map<String, Object>> generateExcelExport(JvReportBean ibean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			String validFrom = checkNullValue(ibean.getValidFrom());
			String validTo = checkNullValue(ibean.getValidTo());
			String customer = checkNullValue(ibean.getCustomer());
			String slot = checkNullValue(ibean.getSlot());
			String pol = checkNullValue(ibean.getPol());
			String pod = checkNullValue(ibean.getPod());
			//String voyage = checkNullValue(ibean.getVoyage());
			String jvtype = checkNullValue(ibean.getJvtype());
			String query = "";
			
			String companyCodes1[] = ibean.getVoyage().split(",");
			String voyage = "";
			if (companyCodes1.length >=1) {
				for (int i = 0; i < companyCodes1.length; i++) {
					if (voyage == "") {
						voyage = "'" + companyCodes1[i] + "'";
					} else {
						voyage+= "," + "'" + companyCodes1[i] + "'";
					}
				}
			} /*else {
				for (int i = 0; i < companyCodes1.length; i++) {
					compCode1 = "'" + companyCodes1[i] + "'";
				}
			}	*/

			if (!checkNullValue(jvtype).equals("")) {
				query += "  and JV_TARIFF_PARTNER_ID='" + jvtype + "'";
			}else{
				jvtype="''";
			}
			
			
			if (!checkNullValue(validFrom).equals("")) {
				query += " and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy') >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			if (!checkNullValue(validTo).equals("")) {
				query += "  and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy')  " + " <=to_date('" + validTo + "','dd/mm/yyyy')";
			}
			if (!checkNullValue(customer).equals("")) {
				query += "  and Mlo='" + customer + "'";
			}
			if (!checkNullValue(slot).equals("")) {
				query += "  and SLOT_CODE='" + slot + "'";
			}
			if (!checkNullValue(pol).equals("")) {
				query += "  and pol='" + pol + "'";
			}
			if (!checkNullValue(pod).equals("")) {
				query += "  and pod='" + pod + "'";
			}
			if (!checkNullValue(voyage).equals("")) {
				query += "  and voyage_id in (" + voyage + ")";
			}
			
			rows = jdbcTemplate.queryForList(JvReportQueryUtil.GET_EXCEL_QUERY + " from ( " + " select * from vw_jv_report("+jvtype+","+voyage+") " + ") a where voyage_id is not null"  + query + " order by voyage_id,pol,pod ");

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			//rows = jdbcTemplate.queryForList(JvReportQueryUtil.GET_EXCEL_QUERY + query + " order by voyage_id,pol,pod ", new Object[] { jvtype,voyage });
			System.out.println("----" + JvReportQueryUtil.GET_EXCEL_QUERY + query + " order by voyage_id,pol,pod ");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

	}

	@Override
	public List<Map<String, Object>> generateExcelExportPq(JvReportBean ibean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			String validFrom = checkNullValue(ibean.getValidFrom());
			String validTo = checkNullValue(ibean.getValidTo());
			String customer = checkNullValue(ibean.getCustomer());
			String slot = checkNullValue(ibean.getSlot());
			String pol = checkNullValue(ibean.getPol());
			String pod = checkNullValue(ibean.getPod());
			String voyage = checkNullValue(ibean.getVoyage());
			String sector = checkNullValue(ibean.getSector());
			String jvtype = checkNullValue(ibean.getJvtype());
			String query = "";

			if (!checkNullValue(validFrom).equals("")) {
				query += " and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy') >=to_date('" + validFrom + "','dd/mm/yyyy')";
			} else if (!checkNullValue(ibean.getFromDate()).equals("")) {
				query += " and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy') >=to_date('" + ibean.getFromDate() + "','dd/mm/yyyy')";
			}
			
			if (!checkNullValue(validTo).equals("")) {
				query += "  and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy')  " + " <=to_date('" + validTo + "','dd/mm/yyyy')";
			} else if (!checkNullValue(ibean.getToDate()).equals("")) {
				query += " and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy') <=to_date('" + ibean.getToDate() + "','dd/mm/yyyy')";
			}
			
			
			if (!checkNullValue(customer).equals("")) {
				query += "  and Mlo='" + customer + "'";
			}
			if (!checkNullValue(slot).equals("")) {
				query += "  and SLOT_CODE='" + slot + "'";
			}
			if (!checkNullValue(pol).equals("")) {
				query += "  and pol='" + pol + "'";
			}
			if (!checkNullValue(pod).equals("")) {
				query += "  and pod='" + pod + "'";
			}
			
			if (!checkNullValue(sector).equals("")) {
				query += "  and sector_id in (" + sector + ")";
			}
			
			if (!checkNullValue(voyage).equals("")) {
				query += "  and voyage_id in (" + ibean.getQuotevoyage() + ")";
			}

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println("----" + JvReportQueryUtil.GET_EXCEL_QUERY_PQ + query + " order by voyage_id,pol,pod ");
			
			rows = jdbcTemplate.queryForList(JvReportQueryUtil.GET_EXCEL_QUERY_PQ + query + " order by voyage_id,pol,pod ", new Object[] { voyage });
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

	}
	
	@Override
	public JvReportResultBean InsertJournerVouchar(JvReportBean ibean) {
		StringBuffer sb = new StringBuffer();
		StringBuffer jvexists = new StringBuffer();
		JvReportResultBean bean = new JvReportResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String voyage = ibean.getVoyage();

			String[] arr = voyage.split(",");
			HashMap<String,Double> multipartner=new HashMap<>();
			JournalVoucherResultBean rbean =new JournalVoucherResultBean();
			for (int i = 0; i < arr.length; i++) {
				
				if (!checkNullValue(arr[i]).isEmpty()) {
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					int  count = jdbcTemplate.queryForObject(JvReportQueryUtil.JV_EXIST 
								 ,new Object[]{arr[i]}, Integer.class);
					String  owner = jdbcTemplate.queryForObject(JvReportQueryUtil.JV_VOYAGE_OWNER 
							 ,new Object[]{arr[i]}, String.class);
					
					 if(count>0){
						 jvexists.append("Jv Exists for voyage "+arr[i]);
					 }
					 else{
					ibean.setVoyage(arr[i]);
					int voy = 0;
					String alertmsg = "";
					List<Map<String, Object>> objrow = generateExcelExport(ibean);
					for (Map rows : objrow) {
						if (checkNullValue(String.valueOf(rows.get("JV_TARIFF_NO"))).isEmpty() && voy == 0) {
							alertmsg = "Rate not available for all loadings for voyage" + voyage;
							voy++;
						}
						if (checkNullValue(String.valueOf(rows.get("M20qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("M40qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("D20qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("D40qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("R20qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("R40qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("RI20qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("RI40qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")

						) {

							alertmsg = "Rate not available for all loadings for voyage" + voyage;

						}

					}
					
					if (alertmsg.isEmpty()) {
						
						String slot[] = new String[100];
						List<Map<String, String>> objrows = generateJvPosting(ibean);
						JournalVoucherDTO dto = new JournalVoucherDTO();
						List<JournalVoucherBean> list = new ArrayList<>();
						int slno = 1;
						double SSFAmount=0.0;
						double ownerAmount=0.0;
						double otherAmount=0.0;
						for (Map rowss : objrows) {
							if(String.valueOf(rowss.get("slotname")).equals("MARSALINER") && checkDoubleData(String.valueOf(rowss.get("JV_SHARE"))) ==0){
								bean.setMessage(" Jv Share not updated for service "+checkNullValue(String.valueOf(rowss.get("sector_id")))  );
								bean.setSuccess(false);
								return bean;
							}
					
							
							
							
							if(String.valueOf(rowss.get("slotname")).equals("MARSALINER")){
								double jvshare=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
								double per=0.0;
								if(jvshare==33){
									jvshare=1/3;
									per=0.3333333333333333;
								}else{
									per=jvshare/100;
								}
								double jvsharing = checkDoubleData(String.valueOf(rowss.get("Total")))
										* (per);
								SSFAmount= checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
							}
							else if(String.valueOf(rowss.get("slotname")).equals(owner)){

								double jvshare=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
								double per=0.0;
								if(jvshare==33){
									jvshare=1/3;
									per=0.3333333333333333;
								}else{
									per=jvshare/100;
								}
								double jvsharing = checkDoubleData(String.valueOf(rowss.get("Total")))
										* (per);
								ownerAmount= checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
							
							}
							else{

								double jvshare=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
								double per=0.0;
								if(jvshare==33){
									jvshare=1/3;
									per=0.3333333333333333;
								}else{
									per=jvshare/100;
								}
								double jvsharing = checkDoubleData(String.valueOf(rowss.get("Total")))
										* (per);
								double che=checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
								if(che<0){

									otherAmount= checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
									multipartner.put(String.valueOf(rowss.get("slotname")), otherAmount);
								}
							
							
							}
						}
						
						
						
						if(objrows.size()>1){
						for (Map rowss : objrows) {
							
							double jvshare=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
							double per=0.0;
							if(jvshare==33){
								jvshare=1/3;
								per=0.3333333333333333;
							}else{
								per=jvshare/100;
							}
							
							double jvsharing = checkDoubleData(String.valueOf(rowss.get("Total")))
									* (per);
							double share = checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;

							String sectorcompanyId = checkNullValue(String.valueOf(rowss.get("sectorcompanyId")));
							if(SSFAmount<0 && SSFAmount<share && !String.valueOf(rowss.get("slotname")).equals("MARSALINER")){
								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode("20010004");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode(checkNullValue(String.valueOf(rowss.get("slotaccounthead"))));
								jvbean.setCompanyCode(sectorcompanyId);
								jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
								jvbean.setSlNo(slno);
								double s=share+SSFAmount;
								if(s<0){
									share=share;
									SSFAmount=s;
								}else{
									share=(-1)*SSFAmount;
								}

								 

									jvbean.setTcDebitAmount(share);
									jvbean.setTcCreditAmount(0);
									jvbean.setBcDebitAmount(share);
									jvbean.setBcCreditAmount(0);
									
								 
								list.add(jvbean);
							}else if(SSFAmount<0 && String.valueOf(rowss.get("slotname")).equals("MARSALINER")){

								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode("40000017");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode("");
								jvbean.setCompanyCode(sectorcompanyId);
								jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
								jvbean.setSlNo(slno);

								if (share > 0) {

									jvbean.setTcDebitAmount(share);
									jvbean.setTcCreditAmount(0);
									jvbean.setBcDebitAmount(share);
									jvbean.setBcCreditAmount(0);

								} else {

									jvbean.setTcDebitAmount(0);
									jvbean.setTcCreditAmount((-1)*share);
									jvbean.setBcDebitAmount(0);
									jvbean.setBcCreditAmount((-1)*share);

								}
								list.add(jvbean);
							
							}else  if(SSFAmount>0 && ownerAmount<0 && String.valueOf(rowss.get("slotname")).equals("MARSALINER")) {


								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode("40000017");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode("");
								jvbean.setCompanyCode(sectorcompanyId);
								jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
								jvbean.setSlNo(slno);
								double data=(-1)*ownerAmount;
								share=data;
								if(data>SSFAmount){
									share=SSFAmount;
								}
							 
									jvbean.setTcDebitAmount(share);
									jvbean.setTcCreditAmount(0);
									jvbean.setBcDebitAmount(share);
									jvbean.setBcCreditAmount(0);
 
								 
								list.add(jvbean);
							
							
							}else  if(SSFAmount>0 && ownerAmount<0 && String.valueOf(rowss.get("slotname")).equals(owner) && !String.valueOf(rowss.get("slotname")).equals("MARSALINER")) {


								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode("20010004");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode(checkNullValue(String.valueOf(rowss.get("slotaccounthead"))));
								jvbean.setCompanyCode(sectorcompanyId);
								jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
								jvbean.setSlNo(slno);

								double data=(-1)*ownerAmount;
								share=data;
								if(data>SSFAmount){
									share=SSFAmount;
								}
									jvbean.setTcDebitAmount(0);
									jvbean.setTcCreditAmount(share);
									jvbean.setBcDebitAmount(0);
									jvbean.setBcCreditAmount(share);
 
								 
								list.add(jvbean);
							
							
							}else  if(SSFAmount>0 && otherAmount<0 && String.valueOf(rowss.get("slotname")).equals("MARSALINER")) {


								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode("40000017");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode("");
								jvbean.setCompanyCode(sectorcompanyId);
								jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
								jvbean.setSlNo(slno);
								share=0;
								
								for (Map.Entry  entry : multipartner.entrySet())
								{
								    System.out.println(entry.getKey() + "/" + entry.getValue());
								    otherAmount= (double) entry.getValue();
								    
								    double data=(-1)*otherAmount;
									share=share+data;
									if(data>SSFAmount){
										share=SSFAmount;
										
									}
								 
									
	 
								}
								
								jvbean.setTcDebitAmount(share);
								jvbean.setTcCreditAmount(0);
								jvbean.setBcDebitAmount(share);
								jvbean.setBcCreditAmount(0);
								
								
									
								list.add(jvbean);
							
							
							}else  if(SSFAmount>0 && otherAmount<0 && share<0 && !String.valueOf(rowss.get("slotname")).equals(owner) &&  !String.valueOf(rowss.get("slotname")).equals("MARSALINER")) {


								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode("20010004");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode(checkNullValue(String.valueOf(rowss.get("slotaccounthead"))));
								jvbean.setCompanyCode(sectorcompanyId);
								jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
								jvbean.setSlNo(slno);
								
								otherAmount=multipartner.get(String.valueOf(rowss.get("slotname")));

								double data=(-1)*otherAmount;
								share=data;
								if(data>SSFAmount){
									share=SSFAmount;
								}
									jvbean.setTcDebitAmount(0);
									jvbean.setTcCreditAmount(share);
									jvbean.setBcDebitAmount(0);
									jvbean.setBcCreditAmount(share);
 
								 
								list.add(jvbean);
							
							
							}
								
								
								
							
							slno++;

					

						}
						}else if(objrows.size() == 1){
							
							
							for (Map rowss : objrows) {
								if(checkNullValue(String.valueOf(rowss.get("slotname"))).equals("MARSALINER")){
							double jvshare=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
							double per=0.0;
							if(jvshare==33){
								jvshare=1/3;
								per=0.3333333333333333;
							}else{
								per=jvshare/100;
							}
							
							double jvsharing = checkDoubleData(String.valueOf(rowss.get("Total")))
									* (per);
							double share = checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
							
							JournalVoucherBean jvbean = new JournalVoucherBean();
							String v[] = voyage.split("-");
							jvbean.setAccountCode("40000017");
							jvbean.setCurrency("USD");
							jvbean.setExchangeRate(1);
							jvbean.setVoyageCode(arr[i]);
							jvbean.setVesselCode(v[0]);
							jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
							jvbean.setSubAccountCode("");
							jvbean.setCompanyCode(checkNullValue(String.valueOf(rowss.get("sectorcompanyId"))));
							jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
							jvbean.setSlNo(slno);
							 
							 
						 
								jvbean.setTcDebitAmount(share);
								jvbean.setTcCreditAmount(0);
								jvbean.setBcDebitAmount(share);
								jvbean.setBcCreditAmount(0);
								
								list.add(jvbean);

								String jvtype = checkNullValue(ibean.getJvtype());
								String slotname=checkNullValue(String.valueOf(rowss.get("slotname")));
								String servicename=checkNullValue(String.valueOf(rowss.get("sector_id")));
								
							 String partnerdata="";
								List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvReportQueryUtil.BI_JV_PARTNER , 
										new Object[] { servicename,jvtype,slotname });
								
								for (Map row : rows) {
									partnerdata=checkNullValue(String.valueOf(row.get("jv_parner_nameaccount")));
									 jvbean = new JournalVoucherBean();								 
										jvbean.setAccountCode("20010004");
										jvbean.setCurrency("USD");
										jvbean.setExchangeRate(1);
										jvbean.setVoyageCode(arr[i]);
										jvbean.setVesselCode(v[0]);
										jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
										jvbean.setSubAccountCode(partnerdata);
										jvbean.setCompanyCode(checkNullValue(String.valueOf(rowss.get("sectorcompanyId"))));
										jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
										jvbean.setSlNo(slno);

									 
											jvbean.setTcDebitAmount(0);
											jvbean.setTcCreditAmount(share);
											jvbean.setBcDebitAmount(0);
											jvbean.setBcCreditAmount(share);
											
									list.add(jvbean);
								}
							}else{
								

								double jvshare=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
								double per=0.0;
								if(jvshare==33){
									jvshare=1/3;
									per=0.3333333333333333;
								}else{
									per=jvshare/100;
								}
								
								double jvsharing = checkDoubleData(String.valueOf(rowss.get("Total")))
										* (per);
								double share = checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
								String jvtype = checkNullValue(ibean.getJvtype());
								String slotname=checkNullValue(String.valueOf(rowss.get("slotname")));
								String servicename=checkNullValue(String.valueOf(rowss.get("sector_id")));
								
							 String partnerdata="";
								List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvReportQueryUtil.BI_JV_PARTNER , 
										new Object[] { servicename,jvtype,slotname });
								
								for (Map row : rows) {
								if(checkNullValue(String.valueOf(row.get("jv_parner_name"))).equals("MARSALINER")){
								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode("40000017");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode("");
								jvbean.setCompanyCode(checkNullValue(String.valueOf(rowss.get("sectorcompanyId"))));
								jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
								jvbean.setSlNo(slno);
								 
								 
								jvbean.setTcDebitAmount(0);
								jvbean.setTcCreditAmount(share);
								jvbean.setBcDebitAmount(0);
								jvbean.setBcCreditAmount(share);
								
									
									list.add(jvbean);

								
										partnerdata=checkNullValue(String.valueOf(row.get("jv_parner_nameaccount")));
										 jvbean = new JournalVoucherBean();								 
											jvbean.setAccountCode("20010004");
											jvbean.setCurrency("USD");
											jvbean.setExchangeRate(1);
											jvbean.setVoyageCode(arr[i]);
											jvbean.setVesselCode(v[0]);
											jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
											jvbean.setSubAccountCode(checkNullValue(String.valueOf(rowss.get("slotaccounthead"))));
											jvbean.setCompanyCode(checkNullValue(String.valueOf(rowss.get("sectorcompanyId"))));
											jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
											jvbean.setSlNo(slno);

										 
											jvbean.setTcDebitAmount(share);
											jvbean.setTcCreditAmount(0);
											jvbean.setBcDebitAmount(share);
											jvbean.setBcCreditAmount(0);
												
										list.add(jvbean);
									}
								
								}
								
							}
							
							}
							
						}
						SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
						String sCurrentdate = sdf.format(new Date());
						dto.setDataOfIssue(sCurrentdate);
						dto.setNarration("System Jv Revenue Transaction "+arr[i]);
						dto.setTables(list);
						if(list.size()>1){
							 rbean =objJournalVoucherDAO.saveJournalVoucherData(dto, userId);
						}else{
							bean.setMessage("JV not generated Successfully " );
							bean.setSuccess(false);
						}
					

					} else {
						sb.append(alertmsg);
					}
					 }
				}
			}

			if (sb.toString().isEmpty() && jvexists.toString().isEmpty())  {			
				bean.setMessage("JV generated Successfully " +rbean.getJournalNo());
				bean.setSuccess(true);
			} else if(!jvexists.toString().isEmpty()){				
				bean.setMessage(jvexists.toString());
				bean.setSuccess(false);
			}else if(!sb.toString().isEmpty()){				
				bean.setMessage(sb.toString());
				bean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			bean.setMessage("Unable save JV :" + e.getMessage());
			bean.setSuccess(false);
		}
		return bean;
	}
	
	@Override
	public JvReportResultBean showJournerVouchar(JvReportBean ibean) {

		StringBuffer sb = new StringBuffer();
		StringBuffer jvexists = new StringBuffer();
		JvReportResultBean bean = new JvReportResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String voyage = ibean.getVoyage();
         
			String[] arr = voyage.split(",");
			HashMap<String,Double> multipartner=new HashMap<>();
			JournalVoucherResultBean rbean =new JournalVoucherResultBean();
			 List<JournalVoucherDTO> jvdtobean=new ArrayList<>();
			for (int i = 0; i < arr.length; i++) {
				
				if (!checkNullValue(arr[i]).isEmpty()) {
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					int  count = jdbcTemplate.queryForObject(JvReportQueryUtil.JV_EXIST 
								 ,new Object[]{arr[i]}, Integer.class);
					System.out.println(arr[i]);
					String  owner = jdbcTemplate.queryForObject(JvReportQueryUtil.JV_VOYAGE_OWNER 
							 ,new Object[]{arr[i]}, String.class);
					
					 if(count>0){
						 jvexists.append("Jv Exists for voyage "+arr[i]);
					 }
					 else{
					ibean.setVoyage(arr[i]);
					int voy = 0;
					String alertmsg = "";
					List<Map<String, Object>> objrow = generateExcelExport(ibean);
					for (Map rows : objrow) {
						if (checkNullValue(String.valueOf(rows.get("JV_TARIFF_NO"))).isEmpty() && voy == 0) {
							alertmsg = "Rate not available for all loadings for voyage " + arr[i];
							voy++;
						}
						if (checkNullValue(String.valueOf(rows.get("M20qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("M40qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("D20qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("D40qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("R20qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("R40qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("RI20qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("RI40qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")
								|| checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")

						) {

							alertmsg = "Rate not available for all loadings for voyage " + arr[i];

						}

					}
					
					if (alertmsg.isEmpty()) {
						
						String slot[] = new String[100];
						List<Map<String, String>> objrows = generateJvPosting(ibean);
						JournalVoucherDTO dto = new JournalVoucherDTO();
						List<JournalVoucherBean> list = new ArrayList<>();
						int slno = 1;
						double SSFAmount=0.0;
						double ownerAmount=0.0;
						double otherAmount=0.0;
						double OELAmount=0.0;
						double UFZAmount=0.0;
						double XCLAmount=0.0;
						for (Map rowss : objrows) {
							if(String.valueOf(rowss.get("slotname")).equals("MARSALINER") && checkDoubleData(String.valueOf(rowss.get("JV_SHARE"))) ==0){
								bean.setMessage(" Jv Share not updated for service "+checkNullValue(String.valueOf(rowss.get("sector_id")))  );
								bean.setSuccess(false);
								return bean;
							}
					
							
							
							
							if(String.valueOf(rowss.get("slotname")).equals("MARSALINER")){
								double jvshare=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
								double per=0.0;
								if(jvshare==33){
									jvshare=1/3;
									per=0.3333333333333333;
								}else{
									per=jvshare/100;
								}
								double jvsharing = checkDoubleData(String.valueOf(rowss.get("Total")))
										* (per);
								SSFAmount= checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
							}
							else if(String.valueOf(rowss.get("slotname")).equals(owner)){

								double jvshare=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
								double per=0.0;
								if(jvshare==33){
									jvshare=1/3;
									per=0.3333333333333333;
								}else{
									per=jvshare/100;
								}
								double jvsharing = checkDoubleData(String.valueOf(rowss.get("Total")))
										* (per);
								ownerAmount= checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
								if(String.valueOf(rowss.get("slotname")).equals("TWF")){
									OELAmount= checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
								}
								
								if(String.valueOf(rowss.get("slotname")).equals("UFZ")){
									UFZAmount= checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
								}
								if(String.valueOf(rowss.get("slotname")).equals("XPF")){
									XCLAmount= checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
								}
							}
							else{

								double jvshare=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
								double per=0.0;
								if(jvshare==33){
									jvshare=1/3;
									per=0.3333333333333333;
								}else{
									per=jvshare/100;
								}
								double jvsharing = checkDoubleData(String.valueOf(rowss.get("Total")))
										* (per);
								double che=checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
								if(che<0){

									otherAmount= checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
									multipartner.put(String.valueOf(rowss.get("slotname")), otherAmount);
								}
							
								if(String.valueOf(rowss.get("slotname")).equals("TWF")){
									OELAmount= checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
								}
								
								if(String.valueOf(rowss.get("slotname")).equals("UFZ")){
									UFZAmount= checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
								}
								
								
								if(String.valueOf(rowss.get("slotname")).equals("XPF")){
									XCLAmount= checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
								}
							
							}
						}
						
						
						
						if(objrows.size()>1){
						for (Map rowss : objrows) {
							
							double jvshare=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
							double per=0.0;
							if(jvshare==33){
								jvshare=1/3;
								per=0.3333333333333333;
							}else{
								per=jvshare/100;
							}
							
							double jvsharing = checkDoubleData(String.valueOf(rowss.get("Total")))
									* (per);
							double share = checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
							
							String sectorcompanyId = checkNullValue(String.valueOf(rowss.get("sectorcompanyId")));
							if(SSFAmount>0 && OELAmount>0 && XCLAmount>0 && UFZAmount>0 ){
								
							}else if((SSFAmount>0 && OELAmount<0 && XCLAmount<0 && UFZAmount>0)){

								String subaccount=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								String accountcode="40000017";
								//String partner="20010004";
								if(String.valueOf(rowss.get("slotname")).equals("MARSALINER")){
									accountcode="40000017";
									subaccount="";
								}else{
									accountcode="20010004";
									 subaccount=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								}
								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode(accountcode);
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode(subaccount);
								jvbean.setCompanyCode(sectorcompanyId);
								jvbean.setNarration("System Jv Revenue Transaction "+arr[i]);
								jvbean.setSlNo(slno);
								 if(share>0){
									 jvbean.setTcDebitAmount((-1)*(XCLAmount+OELAmount));
										jvbean.setTcCreditAmount(0);
										jvbean.setBcDebitAmount((-1)*(XCLAmount+OELAmount));
										jvbean.setBcCreditAmount(0);
								 }else{
									 jvbean.setTcDebitAmount(0);
										jvbean.setTcCreditAmount((-1)*share);
										jvbean.setBcDebitAmount(0);
										jvbean.setBcCreditAmount((-1)*share);
								 }

								 

									
									
								 
								list.add(jvbean);
							
							}else if (SSFAmount>0 && OELAmount<0 && UFZAmount<0 && XCLAmount>=0 && (String.valueOf(rowss.get("slotname")).equals("MARSALINER") ||
									String.valueOf(rowss.get("slotname")).equals("TWF")||String.valueOf(rowss.get("slotname")).equals("UFZ"))){

								double result=SSFAmount+OELAmount;
								double result1=SSFAmount+UFZAmount;
								String accountcode="40000017";
								String slotaccounthead=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								//String partner="20010004";
								if(String.valueOf(rowss.get("slotname")).equals("MARSALINER")){
									accountcode="40000017";
									 
									share=(-1)*OELAmount; 
									if(result<0){
										share=SSFAmount; 
									}
									slotaccounthead="";
								}else{
									accountcode="20010004";
									share=OELAmount;								 
									if(result<0){
										share=(-1)*SSFAmount; 
									}
									slotaccounthead=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								}
								
								
								if(String.valueOf(rowss.get("slotname")).equals("MARSALINER")){
									accountcode="40000017";
									 
									share=(-1)*UFZAmount; 
									if(result1<0){
										share=SSFAmount; 
									}
									slotaccounthead="";
								}else{
									accountcode="20010004";
									share=UFZAmount;								 
									if(result1<0){
										share=(-1)*SSFAmount; 
									}
									slotaccounthead=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								}
								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode(accountcode);
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode(slotaccounthead);
								jvbean.setCompanyCode(sectorcompanyId);
								jvbean.setNarration("System Jv Revenue Transaction "+arr[i]);
								jvbean.setSlNo(slno);
								 if(share>0){
									 jvbean.setTcDebitAmount(share);
										jvbean.setTcCreditAmount(0);
										jvbean.setBcDebitAmount(share);
										jvbean.setBcCreditAmount(0);
								 }else{
									 jvbean.setTcDebitAmount(0);
										jvbean.setTcCreditAmount((-1)*share);
										jvbean.setBcDebitAmount(0);
										jvbean.setBcCreditAmount((-1)*share);
								 }

								 

									
									
								 
								list.add(jvbean);
							
							}else if (SSFAmount>0 && XCLAmount<0 && OELAmount>=0 && UFZAmount<0 && (String.valueOf(rowss.get("slotname")).equals("MARSALINER") ||
									String.valueOf(rowss.get("slotname")).equals("XPF"))){

								
								double result=SSFAmount+XCLAmount;
								String accountcode="40000017";
								String slotaccounthead=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								//String partner="20010004";
								if(String.valueOf(rowss.get("slotname")).equals("MARSALINER")){
									accountcode="40000017";
									share=(-1)*XCLAmount; 
									if(result<0){
										share=SSFAmount; 
									}
									
									slotaccounthead="";
								}else{
									accountcode="20010004";									
									share=XCLAmount; 
									if(result<0){
										share=(-1)*SSFAmount; 
									}
									
									slotaccounthead=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								}
								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode(accountcode);
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode(slotaccounthead);
								jvbean.setCompanyCode(sectorcompanyId);
								jvbean.setNarration("System Jv Revenue Transaction "+arr[i]);
								jvbean.setSlNo(slno);
								 if(share>0){
									 jvbean.setTcDebitAmount(share);
										jvbean.setTcCreditAmount(0);
										jvbean.setBcDebitAmount(share);
										jvbean.setBcCreditAmount(0);
								 }else{
									 jvbean.setTcDebitAmount(0);
										jvbean.setTcCreditAmount((-1)*share);
										jvbean.setBcDebitAmount(0);
										jvbean.setBcCreditAmount((-1)*share);
								 }

								 

									
									
								 
								list.add(jvbean);
							
							}else if (SSFAmount<0 && XCLAmount>0 && OELAmount>0 && UFZAmount<0){
								
								
								String accountcode="40000017";
								String slotaccounthead=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								//String partner="20010004";
								if(String.valueOf(rowss.get("slotname")).equals("MARSALINER")){
									accountcode="40000017";									
									slotaccounthead="";
								}else{
									accountcode="20010004";									
									slotaccounthead=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								}
								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode(accountcode);
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode(slotaccounthead);
								jvbean.setCompanyCode(sectorcompanyId);
								jvbean.setNarration("System Jv Revenue Transaction "+arr[i]);
								jvbean.setSlNo(slno);
								 if(share>0){
									 jvbean.setTcDebitAmount(share);
										jvbean.setTcCreditAmount(0);
										jvbean.setBcDebitAmount(share);
										jvbean.setBcCreditAmount(0);
								 }else{
									 jvbean.setTcDebitAmount(0);
										jvbean.setTcCreditAmount((-1)*share);
										jvbean.setBcDebitAmount(0);
										jvbean.setBcCreditAmount((-1)*share);
								 }

								 

									
									
								 
								list.add(jvbean);
							}else if (SSFAmount<0 && XCLAmount>0 && OELAmount<=0 && UFZAmount<0 && (String.valueOf(rowss.get("slotname")).equals("MARSALINER") ||
									String.valueOf(rowss.get("slotname")).equals("XPF"))){
								
								double result=SSFAmount+XCLAmount;
								String accountcode="40000017";
								String subaccount=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								//String partner="20010004";
								if(String.valueOf(rowss.get("slotname")).equals("MARSALINER")){
									accountcode="40000017";
									 
									share=SSFAmount; 
									if(result<0){
										share=(-1)*XCLAmount; 
									}
									
									subaccount="";
								}else{
									accountcode="20010004";
									share=(-1)*SSFAmount;
									if(result<0){
										share=XCLAmount; 
									}
									
									subaccount=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								}
								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode(accountcode);
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode(subaccount);
								jvbean.setCompanyCode(sectorcompanyId);
								jvbean.setNarration("System Jv Revenue Transaction "+arr[i]);
								jvbean.setSlNo(slno);
								 if(share>0){
									 jvbean.setTcDebitAmount(share);
										jvbean.setTcCreditAmount(0);
										jvbean.setBcDebitAmount(share);
										jvbean.setBcCreditAmount(0);
								 }else{
									 jvbean.setTcDebitAmount(0);
										jvbean.setTcCreditAmount((-1)*share);
										jvbean.setBcDebitAmount(0);
										jvbean.setBcCreditAmount((-1)*share);
								 }

								list.add(jvbean);
							}else if (SSFAmount<0 && XCLAmount<=0 && OELAmount>0 && UFZAmount>0 && (String.valueOf(rowss.get("slotname")).equals("MARSALINER") ||
									String.valueOf(rowss.get("slotname")).equals("TWF")|| String.valueOf(rowss.get("slotname")).equals("UFZ"))){
								
								double result=SSFAmount+OELAmount;
								String accountcode="40000017";
								String subaccount=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								//String partner="20010004";
								if(String.valueOf(rowss.get("slotname")).equals("MARSALINER")){
									accountcode="40000017";									 
									share=SSFAmount;
									if(result<0){
										share=(-1)*OELAmount; 
									}
									subaccount="";
								}else{
									accountcode="20010004";
									share=(-1)*SSFAmount;									 
									if(result<0){
										share=OELAmount; 
									}
									subaccount=checkNullValue(String.valueOf(rowss.get("slotaccounthead")));
								}
								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode(accountcode);
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode(subaccount);
								jvbean.setCompanyCode(sectorcompanyId);
								jvbean.setNarration("System Jv Revenue Transaction "+arr[i]);
								jvbean.setSlNo(slno);
								 if(share>0){
									 jvbean.setTcDebitAmount(share);
										jvbean.setTcCreditAmount(0);
										jvbean.setBcDebitAmount(share);
										jvbean.setBcCreditAmount(0);
								 }else{
									 jvbean.setTcDebitAmount(0);
										jvbean.setTcCreditAmount((-1)*share);
										jvbean.setBcDebitAmount(0);
										jvbean.setBcCreditAmount((-1)*share);
								 }

								list.add(jvbean);
							}
							else if(SSFAmount==0 && !owner.equals("XPF") && !owner.equals("TWF") && !owner.equals("UFZ") && !owner.equals("MARSALINER")){
								
								
								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode("40000017");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode("");
								jvbean.setCompanyCode(checkNullValue(String.valueOf(rowss.get("sectorcompanyId"))));
								jvbean.setNarration("System Jv Revenue Transaction "+arr[i]);
								jvbean.setSlNo(slno);
								
								
								if(OELAmount>XCLAmount && String.valueOf(rowss.get("slotname")).equals("TWF")){
									
									jvbean.setTcDebitAmount(0);
									jvbean.setTcCreditAmount(OELAmount);
									jvbean.setBcDebitAmount(0);
									jvbean.setBcCreditAmount(OELAmount);
									
									list.add(jvbean); 
									
									jvbean = new JournalVoucherBean();									 
									jvbean.setAccountCode("20010004");
									jvbean.setCurrency("USD");
									jvbean.setExchangeRate(1);
									jvbean.setVoyageCode(arr[i]);
									jvbean.setVesselCode(v[0]);
									jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
									jvbean.setSubAccountCode(checkNullValue(String.valueOf(rowss.get("slotaccounthead"))));
									jvbean.setCompanyCode(sectorcompanyId);
									jvbean.setNarration("System Jv Revenue Transaction "+arr[i]);
									jvbean.setSlNo(slno);
									
									jvbean.setTcDebitAmount(OELAmount);
									jvbean.setTcCreditAmount(0);
									jvbean.setBcDebitAmount(OELAmount);
									jvbean.setBcCreditAmount(0);
									
									list.add(jvbean);
								}else if(OELAmount<XCLAmount && String.valueOf(rowss.get("slotname")).equals("XPF")){
									
									jvbean.setTcDebitAmount(0);
									jvbean.setTcCreditAmount(XCLAmount);
									jvbean.setBcDebitAmount(0);
									jvbean.setBcCreditAmount(XCLAmount);
									
									list.add(jvbean);  
									
									jvbean = new JournalVoucherBean();
								 
									jvbean.setAccountCode("20010004");
									jvbean.setCurrency("USD");
									jvbean.setExchangeRate(1);
									jvbean.setVoyageCode(arr[i]);
									jvbean.setVesselCode(v[0]);
									jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
									jvbean.setSubAccountCode(checkNullValue(String.valueOf(rowss.get("slotaccounthead"))));
									jvbean.setCompanyCode(sectorcompanyId);
									jvbean.setNarration("System Jv Revenue Transaction "+arr[i]);
									jvbean.setSlNo(slno);
									jvbean.setTcDebitAmount(XCLAmount);
									jvbean.setTcCreditAmount(0);
									jvbean.setBcDebitAmount(XCLAmount);
									jvbean.setBcCreditAmount(0);
									
									list.add(jvbean);
								}
								
								
								
								
	if(UFZAmount>XCLAmount && String.valueOf(rowss.get("slotname")).equals("UFZ")){
									
									jvbean.setTcDebitAmount(0);
									jvbean.setTcCreditAmount(UFZAmount);
									jvbean.setBcDebitAmount(0);
									jvbean.setBcCreditAmount(UFZAmount);
									
									list.add(jvbean); 
									
									jvbean = new JournalVoucherBean();									 
									jvbean.setAccountCode("20010004");
									jvbean.setCurrency("USD");
									jvbean.setExchangeRate(1);
									jvbean.setVoyageCode(arr[i]);
									jvbean.setVesselCode(v[0]);
									jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
									jvbean.setSubAccountCode(checkNullValue(String.valueOf(rowss.get("slotaccounthead"))));
									jvbean.setCompanyCode(sectorcompanyId);
									jvbean.setNarration("System Jv Revenue Transaction "+arr[i]);
									jvbean.setSlNo(slno);
									
									jvbean.setTcDebitAmount(OELAmount);
									jvbean.setTcCreditAmount(0);
									jvbean.setBcDebitAmount(OELAmount);
									jvbean.setBcCreditAmount(0);
									
									list.add(jvbean);
								}else if(UFZAmount<XCLAmount && String.valueOf(rowss.get("slotname")).equals("XPF")){
									
									jvbean.setTcDebitAmount(0);
									jvbean.setTcCreditAmount(XCLAmount);
									jvbean.setBcDebitAmount(0);
									jvbean.setBcCreditAmount(XCLAmount);
									
									list.add(jvbean);  
									
									jvbean = new JournalVoucherBean();
								 
									jvbean.setAccountCode("20010004");
									jvbean.setCurrency("USD");
									jvbean.setExchangeRate(1);
									jvbean.setVoyageCode(arr[i]);
									jvbean.setVesselCode(v[0]);
									jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
									jvbean.setSubAccountCode(checkNullValue(String.valueOf(rowss.get("slotaccounthead"))));
									jvbean.setCompanyCode(sectorcompanyId);
									jvbean.setNarration("System Jv Revenue Transaction "+arr[i]);
									jvbean.setSlNo(slno);
									jvbean.setTcDebitAmount(XCLAmount);
									jvbean.setTcCreditAmount(0);
									jvbean.setBcDebitAmount(XCLAmount);
									jvbean.setBcCreditAmount(0);
									
									list.add(jvbean);
								}
								
								
								
								
								
							}
								
								
								
							
							slno++;

					

						}
						}else if(objrows.size() == 1){
							
							
							for (Map rowss : objrows) {
								if(checkNullValue(String.valueOf(rowss.get("slotname"))).equals("MARSALINER")){
							double jvshare=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
							double per=0.0;
							if(jvshare==33){
								jvshare=1/3;
								per=0.3333333333333333;
							}else{
								per=jvshare/100;
							}
							
							double jvsharing = checkDoubleData(String.valueOf(rowss.get("Total")))
									* (per);
							double share = checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
							
							JournalVoucherBean jvbean = new JournalVoucherBean();
							String v[] = voyage.split("-");
							jvbean.setAccountCode("40000017");
							jvbean.setCurrency("USD");
							jvbean.setExchangeRate(1);
							jvbean.setVoyageCode(arr[i]);
							jvbean.setVesselCode(v[0]);
							jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
							jvbean.setSubAccountCode("");
							jvbean.setCompanyCode(checkNullValue(String.valueOf(rowss.get("sectorcompanyId"))));
							jvbean.setNarration("System Jv Revenue Transaction "+arr[i]);
							jvbean.setSlNo(slno);
							 
							 
						 
								jvbean.setTcDebitAmount(share);
								jvbean.setTcCreditAmount(0);
								jvbean.setBcDebitAmount(share);
								jvbean.setBcCreditAmount(0);
								
								list.add(jvbean);

								String jvtype = checkNullValue(ibean.getJvtype());
								String slotname=checkNullValue(String.valueOf(rowss.get("slotname")));
								String servicename=checkNullValue(String.valueOf(rowss.get("sector_id")));
								
							 String partnerdata="";
								List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvReportQueryUtil.BI_JV_PARTNER , 
										new Object[] { servicename,jvtype,slotname });
								
								for (Map row : rows) {
									partnerdata=checkNullValue(String.valueOf(row.get("jv_parner_nameaccount")));
									 jvbean = new JournalVoucherBean();								 
										jvbean.setAccountCode("20010004");
										jvbean.setCurrency("USD");
										jvbean.setExchangeRate(1);
										jvbean.setVoyageCode(arr[i]);
										jvbean.setVesselCode(v[0]);
										jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
										jvbean.setSubAccountCode(partnerdata);
										jvbean.setCompanyCode(checkNullValue(String.valueOf(rowss.get("sectorcompanyId"))));
										jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
										jvbean.setSlNo(slno);

									 
											jvbean.setTcDebitAmount(0);
											jvbean.setTcCreditAmount(share);
											jvbean.setBcDebitAmount(0);
											jvbean.setBcCreditAmount(share);
											
									list.add(jvbean);
								}
							}else{
								

								double jvshare=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
								double per=0.0;
								if(jvshare==33){
									jvshare=1/3;
									per=0.3333333333333333;
								}else{
									per=jvshare/100;
								}
								
								double jvsharing = checkDoubleData(String.valueOf(rowss.get("Total")))
										* (per);
								double share = checkDoubleData(String.valueOf(rowss.get("sum"))) - jvsharing;
								String jvtype = checkNullValue(ibean.getJvtype());
								String slotname=checkNullValue(String.valueOf(rowss.get("slotname")));
								String servicename=checkNullValue(String.valueOf(rowss.get("sector_id")));
								
							 String partnerdata="";
								List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvReportQueryUtil.BI_JV_PARTNER , 
										new Object[] { servicename,jvtype,slotname });
								
								for (Map row : rows) {
								if(checkNullValue(String.valueOf(row.get("jv_parner_name"))).equals("MARSALINER")){
								JournalVoucherBean jvbean = new JournalVoucherBean();
								String v[] = voyage.split("-");
								jvbean.setAccountCode("40000017");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(arr[i]);
								jvbean.setVesselCode(v[0]);
								jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
								jvbean.setSubAccountCode("");
								jvbean.setCompanyCode(checkNullValue(String.valueOf(rowss.get("sectorcompanyId"))));
								jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
								jvbean.setSlNo(slno);
								 
								 
								jvbean.setTcDebitAmount(0);
								jvbean.setTcCreditAmount(share);
								jvbean.setBcDebitAmount(0);
								jvbean.setBcCreditAmount(share);
								
									
									list.add(jvbean);

								
										partnerdata=checkNullValue(String.valueOf(row.get("jv_parner_nameaccount")));
										 jvbean = new JournalVoucherBean();								 
											jvbean.setAccountCode("20010004");
											jvbean.setCurrency("USD");
											jvbean.setExchangeRate(1);
											jvbean.setVoyageCode(arr[i]);
											jvbean.setVesselCode(v[0]);
											jvbean.setSectorCode(checkNullValue(String.valueOf(rowss.get("sector_id"))));
											jvbean.setSubAccountCode(checkNullValue(String.valueOf(rowss.get("slotaccounthead"))));
											jvbean.setCompanyCode(checkNullValue(String.valueOf(rowss.get("sectorcompanyId"))));
											jvbean.setNarration("System Jv Revenue Allocation "+arr[i]);
											jvbean.setSlNo(slno);

										 
											jvbean.setTcDebitAmount(share);
											jvbean.setTcCreditAmount(0);
											jvbean.setBcDebitAmount(share);
											jvbean.setBcCreditAmount(0);
												
										list.add(jvbean);
									}
								
								}
								
							}
							
							}
							
						}
						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
						String sCurrentdate = sdf.format(new Date());
						dto.setDataOfIssue(sCurrentdate);
						dto.setNarration("System Jv Revenue Transaction "+arr[i]);
						dto.setTables(list);
						if(list.size()>1){
							jvdtobean.add(dto);
						}else{
							bean.setMessage("JV not generated Successfully " );
							bean.setSuccess(false);
						}
					

					} else {
						sb.append(alertmsg);
					}
					 }
				}
			}
			if (sb.toString().isEmpty() && jvexists.toString().isEmpty())  {			
				bean.setListJournalVoucherDTO(jvdtobean);
				bean.setSuccess(true);
			} else if(!jvexists.toString().isEmpty()){				
				bean.setMessage(jvexists.toString());
				bean.setSuccess(false);
			}else if(!sb.toString().isEmpty()){				
				bean.setMessage(sb.toString());
				bean.setSuccess(false);
			}
			 

		} catch (Exception e) {
			e.printStackTrace();
			bean.setMessage("Unable show JV :" + e.getMessage());
			bean.setSuccess(false);
		}
		return bean;
	
	}

	
	
	public double checkDoubleData(String value) {
		double result = 0.0;
		try {

			result = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return Double.parseDouble("0.0");
		}

		return result;
	}

	@Override
	public List<Map<String, String>> generateJvPosting(JvReportBean ibean) {
		List<Map<String, String>> list = new ArrayList<>();
		try {
			String validFrom = checkNullValue(ibean.getValidFrom());
			String validTo = checkNullValue(ibean.getValidTo());
			String customer = checkNullValue(ibean.getCustomer());
			String slot = checkNullValue(ibean.getSlot());
			String pol = checkNullValue(ibean.getPol());
			String pod = checkNullValue(ibean.getPod());
			String voyage = checkNullValue(ibean.getVoyage());
			String jvtype = checkNullValue(ibean.getJvtype());
			String query = "";

			if (!checkNullValue(jvtype).equals("")) {
				query += "  and JV_TARIFF_PARTNER_ID='" + jvtype + "'";
			}

			if (!checkNullValue(validFrom).equals("")) {
				query += " and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy') >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			if (!checkNullValue(validTo).equals("")) {
				query += "  and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy')  " + " <=to_date('" + validTo + "','dd/mm/yyyy')";
			}
			if (!checkNullValue(customer).equals("")) {
				query += "  and Mlo='" + customer + "'";
			}
			if (!checkNullValue(slot).equals("")) {
				query += "  and SLOT_CODE='" + slot + "'";
			}
			if (!checkNullValue(pol).equals("")) {
				query += "  and pol='" + pol + "'";
			}
			if (!checkNullValue(pod).equals("")) {
				query += "  and pod='" + pod + "'";
			}
			if (!checkNullValue(voyage).equals("")) {
				query += "  and voyage_id in ('" + voyage + "')";
			}

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvReportQueryUtil.GET_JV_POSTING + query
					+ " order by voyage_id,pol,pod  ) a group  by voyage_id,sector_id,slotname,JV_TYPE_NAME order by slotname desc ", new Object[] { jvtype,voyage });
			System.out.println(JvReportQueryUtil.GET_JV_POSTING + query + " order by voyage_id,pol,pod  ) group  by voyage_id,sector_id,slotname,JV_TYPE_NAME order by slotname desc ");
			jdbcTemplate.update(JvReportQueryUtil.DELETE_JV_ALLOCATION +"('" + voyage + "')",new Object[]{});
			for (Map row : rows) {
				Map<String, String> map = new HashMap<>();
				map.put("sector_id", String.valueOf(row.get("sector_id")));
				map.put("slotname", String.valueOf(row.get("slotname")));
				map.put("sum", String.valueOf(row.get("sum")));
				map.put("sectorcompanyId", String.valueOf(row.get("companyId")));
				map.put("slotaccounthead", String.valueOf(row.get("slotaccounthead")));

				List<Map<String, Object>> rowss = jdbcTemplate.queryForList(JvReportQueryUtil.GET_JV_PARTNER,
						new Object[] { jvtype, String.valueOf(row.get("slotname")), String.valueOf(row.get("sector_id")) });

				for (Map row1 : rowss) {
					System.out.println("JV_SHARE"+String.valueOf(row1.get("JV_SHARE")));
					map.put("JV_SHARE", String.valueOf(row1.get("JV_SHARE")));

				}
				List<Map<String, Object>> tolrows = jdbcTemplate.queryForList(JvReportQueryUtil.GET_TOTAL + query
						+ " order by voyage_id,pol,pod  ) a group  by  sector_id,JV_TYPE_NAME", new Object[] { jvtype,voyage });

				for (Map totrow1 : tolrows) {
					map.put("Total", String.valueOf(totrow1.get("total")));

				}

				double share=checkDoubleData(String.valueOf(map.get("JV_SHARE")));
				if(share==33){
					share=33.33333333333333;
				}
				double jvshare=checkDoubleData(String.valueOf(row.get("sum")))*(share/100);

				
				jdbcTemplate.update(JvReportQueryUtil.INSERT_JV_ALLOCATION
						 , new Object[] { String.valueOf(row.get("voyage_id")),checkDoubleData(String.valueOf(row.get("sum"))),String.valueOf(row.get("slotname")),
						checkDoubleData(String.valueOf(row.get("sum")))-jvshare,jvshare,jvtype,"0"});
				list.add(map);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}

	private String checkNullValue(String value) {
		String data = "";
		try {
			if (value != null && !value.trim().equals("null")) {
				data = value;
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}

	private int checkNullInteger(String value) {
		int data = 0;
		try {
			if (value != null && !value.trim().equals("null")) {
				data = Integer.parseInt(value);
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}

	private double checkNullDouble(String value) {
		double data = 0.0;
		try {
			if (value != null && !value.trim().equals("null")) {
				data = Double.parseDouble(value);
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}

	@Override
	public List<JvReportBean> getVoyage() {
		List<JvReportBean> list = new ArrayList<>();

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvReportQueryUtil.GET_VOYAGE);
			for (Map row : rows) {
				JvReportBean bean = new JvReportBean();
				bean.setId(checkNullValue(String.valueOf(row.get("id"))));
				bean.setText(checkNullValue(String.valueOf(row.get("text"))));
				list.add(bean);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public JvReportResultBean insertjv(JvReportResultBean ibean) {
		StringBuffer sb = new StringBuffer();
		StringBuffer jvexists = new StringBuffer();
		JvReportResultBean bean = new JvReportResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			 
		     JournalVoucherResultBean rbean =new JournalVoucherResultBean();
			for (int i = 0; i < ibean.getListJournalVoucherDTO().size(); i++) {
				JournalVoucherDTO  dto= ibean.getListJournalVoucherDTO().get(i);
			  
						if(dto.getTables().size()>1){
							 rbean =objJournalVoucherDAO.saveJournalVoucherData(dto, userId);
						}else{
							bean.setMessage("JV not generated Successfully " );
							bean.setSuccess(false);
						}
					

					} 
		 

			if (sb.toString().isEmpty() && jvexists.toString().isEmpty())  {			
				bean.setMessage("JV generated Successfully " +rbean.getJournalNo());
				bean.setSuccess(true);
			} else if(!jvexists.toString().isEmpty()){				
				bean.setMessage(jvexists.toString());
				bean.setSuccess(false);
			}else if(!sb.toString().isEmpty()){				
				bean.setMessage(sb.toString());
				bean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			bean.setMessage("Unable save JV :" + e.getMessage());
			bean.setSuccess(false);
		}
		return bean;
	}

}
