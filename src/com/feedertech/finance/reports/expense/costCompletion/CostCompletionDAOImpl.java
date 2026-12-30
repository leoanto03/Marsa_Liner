package com.feedertech.finance.reports.expense.costCompletion;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.jexl2.UnifiedJEXL.Exception;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.deadFreightProvision.DeadFreightProvisionQueryUtil;

@Repository
public class CostCompletionDAOImpl implements CostCompletionDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<CostCompletionBean> getList(CostCompletionBean objBean) {
		// TODO Auto-generated method stub
		List<CostCompletionBean> lBean = new ArrayList<>();
		String voyage = "", port = "", saildt = "", accthead = "", wk = "", yr = "", Query = "", whereCond = "",company = "";
		try {

			if (!objBean.getMethod().equalsIgnoreCase("List")) {

				if (objBean.getVoyageCode() != null && !objBean.getVoyageCode().isEmpty()) {
					voyage = objBean.getVoyageCode();
					whereCond += " and voyage_code = '" + voyage + "' ";
				} else if (objBean.getVoyageId() != null && !objBean.getVoyageId().isEmpty()) {
					voyage = objBean.getVoyageId();
					whereCond += " and voyage_code = '" + voyage + "' ";
				}
				if (objBean.getPort() != null && !objBean.getPort().isEmpty()) {

					port = objBean.getPort();

					if (!port.contains("-")) {
						whereCond += " and port_code = '" + port + "' ";
					} else {
						whereCond += " and port_seq||'-'||port_code = '" + port + "' ";
					}
				}
				if (objBean.getSaildate() != null && !objBean.getSaildate().isEmpty()) {
					saildt = objBean.getSaildate();
				}
				if (objBean.getAccountHead() != null && !objBean.getAccountHead().isEmpty()) {
					accthead = objBean.getAccountHead();
					whereCond += " and account_head in ('" + accthead + "') ";
				} else if (objBean.getAhcode() != null && !objBean.getAhcode().isEmpty()) {
					accthead = objBean.getAhcode();
					whereCond += " and account_head in ('" + accthead + "') ";
				}
				if (objBean.getMonth() != null && !objBean.getMonth().isEmpty()) {
					wk = objBean.getMonth();
					whereCond += " and TO_CHAR(CAST(ledger_dt AS DATE), 'Mon') = '" + wk + "' ";
				}
				if (objBean.getYear() != null && !objBean.getYear().isEmpty()) {
					yr = objBean.getYear();
					whereCond += " and extract(year from ledger_dt)::varchar = '" + yr + "' ";
				}
				if (objBean.getCompany() != null && !objBean.getCompany().isEmpty()) {
					company = objBean.getCompany();
				}

			}

			if (objBean.getMethod().equalsIgnoreCase("List")) {

				Query = "select cm.short_name as company,year,month,vesselId,voyageId,round(provision) provision,accountHead,accountHeadName,rotation,hidevoy from cost_compl_initial('','','','','','','') c left join company_master cm on cm.company_code = c.company where voyageid not in ( select distinct voy_id from cost_compl_hide_voy ) and round(provision) != 0  order by year,num_month asc ";

			} else {

				if (objBean.isIncludeHideVoy()) {
					
					Query = "select cm.short_name as company,year,month,vesselId,voyageId,round(provision) provision,accountHead,accountHeadName,rotation,"
							+ " case when (select count(*) from cost_compl_hide_voy ch where ch.voy_id = c.voyageId)>0 then 'Y' else 'N' end as hidevoy "
							+ " from cost_compl_initial('" + voyage + "','" + port + "','" + saildt + "','" + accthead + "','" + wk + "','" + yr + "','" + company + "') c left join company_master cm on cm.company_code = c.company where round(provision) != 0  order by year,num_month asc ";
					
				} else {
					
					Query = "select cm.short_name as company,year,month,vesselId,voyageId,round(provision) provision,accountHead,accountHeadName,rotation,"
						  + " hidevoy from cost_compl_initial('" + voyage + "','" + port + "','" + saildt + "','"+ accthead + "','" + wk + "','" + yr + "','" + company + "') c left join company_master cm on cm.company_code = c.company "
						  + " where voyageid not in ( select distinct voy_id from cost_compl_hide_voy ) and round(provision) != 0 order by year,num_month asc ";
					
				}

			} 

			//System.out.println(Query);

			lBean = jdbcTemplate.query(Query, new BeanPropertyRowMapper<>(CostCompletionBean.class));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lBean;
	}
	

	@Override
	public List<CostCompletionBean> getBalanceList(CostCompletionBean objBean) {
		// TODO Auto-generated method stub
		List<CostCompletionBean> voyBean = new ArrayList<>();
		List<CostCompletionBean> portBean = new ArrayList<>();
		String voyage = "", accthead = "", Query = "";
		try {

				if (objBean.getVoyageCode() != null && !objBean.getVoyageCode().isEmpty()) {
					voyage = objBean.getVoyageCode();
				} else if (objBean.getVoyageId() != null && !objBean.getVoyageId().isEmpty()) {
					voyage = objBean.getVoyageId();
				}
				
				if (objBean.getAccountHead() != null && !objBean.getAccountHead().isEmpty()) {
					accthead = objBean.getAccountHead();
				} else if (objBean.getAhcode() != null && !objBean.getAhcode().isEmpty()) {
					accthead = objBean.getAhcode();
				}

				Query = " select cr as credit, dr as debit,  balance as provision,accountHead ,accountheadname "
						+ " from cost_compl_close_test_ah('" + voyage + "','" + accthead + "') c where (balance > 1 or balance < -1) "
						+ " order by accountHead";

				//System.out.println("Voy List --- "+Query);
				
				voyBean = jdbcTemplate.query(Query, new BeanPropertyRowMapper<>(CostCompletionBean.class));

				for(int i=0;i<voyBean.size();i++) {
				
				Query = " select c.port,c.saildate, cr as credit,dr as debit,   balance as provision,false as isSubListStatus "
						+ " from cost_compl_close('" + voyage + "','" + voyBean.get(i).getAccountHead() + "') c where (balance > 1 or balance < -1) order by c.port asc ";
				
				//System.out.println("Port List --- "+Query);

			    portBean = jdbcTemplate.query(Query, new BeanPropertyRowMapper<>(CostCompletionBean.class));
			    
			    voyBean.get(i).setSubdetailList(portBean);
			
				}			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyBean;
	}

	@Override
	public CostCompletionResultBean getBrkList(CostCompletionBean objBean) {
		// TODO Auto-generated method stub
		List<CostCompletionBean> voyBean = new ArrayList<>();
		List<CostCompletionBean> acctBean = new ArrayList<>();
		String voyage = "", accthead = "", port = "", Query = "";
		double totamt = 0;
		CostCompletionBean newObjBean = new CostCompletionBean();
		CostCompletionResultBean rBean = new CostCompletionResultBean();
		try {

			if (objBean.getVoyageCode() != null && !objBean.getVoyageCode().isEmpty()) {
				voyage = objBean.getVoyageCode();
			} else if (objBean.getVoyageId() != null && !objBean.getVoyageId().isEmpty()) {
				voyage = objBean.getVoyageId();
			}

			if (objBean.getAccountHead() != null && !objBean.getAccountHead().isEmpty()) {
				accthead = objBean.getAccountHead();
			} else if (objBean.getAhcode() != null && !objBean.getAhcode().isEmpty()) {
				accthead = objBean.getAhcode();
			}
			
			if (objBean.getPort() != null && !objBean.getPort().isEmpty()) {
				port = objBean.getPort().equals("-")?"":(objBean.getPort().startsWith("-")?objBean.getPort().substring(1):objBean.getPort());
			}
			
			newObjBean.setOppAcctHead("");
			newObjBean.setOppAcctName("");
			newObjBean.setProvision(objBean.getProvision());
			newObjBean.setRemarks("");
			newObjBean.setDraftjv("-");
			newObjBean.setNarration("");
			
			voyBean.add(newObjBean);
			
			// Getting Acct heads and related datas like Draft JV, Saved remarks
			
			Query = "select * from cost_compl_close_expand('" + accthead + "','" + voyage + "','"+ port +"') c ";
					
			System.out.println("Brk List --- " + Query);

			acctBean = jdbcTemplate.query(Query, new BeanPropertyRowMapper<>(CostCompletionBean.class));
			

			rBean.setListBean(voyBean);
			rBean.setOppAcctHeadList(acctBean);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	@Transactional
	@Override
	public CostCompletionResultBean closeProvision(CostCompletionBean objBean) throws ParseException {
		// TODO Auto-generated method stub
		CostCompletionResultBean rBean = new CostCompletionResultBean();
		String journalVoucherNo = "", port = "", company = "", DrAcctHead = "", CrAcctHead = "", DrSubHead = "",
				CrSubHead = "", narration = "", refernceNo = "",str = "";
		int jv = 0, iCounter = 1, jvd = 0;
		String[] portsplit = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			if (!objBean.getJvDate().isEmpty()) {

				str = objBean.getJvDate();

				DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
				Date date = formatter.parse(CommonExcelUtils.checkEmptyString(str));
				SimpleDateFormat df = new SimpleDateFormat("yyyy");
				String jvYear = df.format(date);
				String jvDate = jvYear.substring(2);

				String query = "select company_wise from voyage where voyage_id  = '" + objBean.getVoyageId() + "' ";

				if (objBean.getAccountHead().equalsIgnoreCase("10090030")) {
					company = "C0028";
				} else {
					company = jdbcTemplate.queryForObject(query, String.class);
				}

				journalVoucherNo = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_DRAFT_NUMBER, String.class);
				refernceNo = getRefernceNo(company, journalVoucherNo);
				System.out.println(":journalVoucherNo:::::::" + journalVoucherNo);

				narration = objBean.getRemarks();

				saveRemarks(objBean);
				
				jv = jdbcTemplate.update(CostCompletionQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_DRAFT_JV_MODULE,
						new Object[] { journalVoucherNo, str, narration, userDetails.getUserId(), company, refernceNo, "D","N",false });
				
//				jv = 1;

				if (jv > 0) {
					rBean.setClosedJV(journalVoucherNo);
				}
			}

			if (jv > 0) {
				

				if (Double.parseDouble(objBean.getProvision().toString()) != 0) {
					
					if (objBean.getPort().contains("-")) {
						portsplit = objBean.getPort().split("-");
					} else {
						port = objBean.getPort();
					}
					
					if (Double.parseDouble(objBean.getProvision().toString()) <= 0) {
						

						DrAcctHead = objBean.getAccountHead();
						DrSubHead = objBean.getAccountHead().substring(0, 4);
						
						CrAcctHead = objBean.getOppAcctHead().equalsIgnoreCase("Others") ? objBean.getOppAcctHead1() : objBean.getOppAcctHead();
						CrSubHead = CrAcctHead.substring(0, 4);
						
						jvd = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL_DRAFT,
								new Object[] { journalVoucherNo, DrAcctHead, "USD", 1,
										Math.abs(Double.parseDouble(objBean.getProvision().toString())) * 1, 0,
										objBean.getRemarks(), "", objBean.getVoyageId(), jdbcTemplate.queryForObject("select vessel_id from voyage where voyage_Id = '"+objBean.getVoyageId()+"'",new Object[] {},String.class),
										jdbcTemplate.queryForObject("select sector_id from voyage where voyage_Id = '"+objBean.getVoyageId()+"'",new Object[] {},String.class), DrSubHead,
										Math.abs(Double.parseDouble(objBean.getProvision().toString())), 0, iCounter,"", "", 
										port == "" ? (portsplit.length == 0 ? jdbcTemplate.queryForObject("select from_port_id from voyage_port where voyage_Id = '"+objBean.getVoyageId()+"' and port_sequence = '1'",new Object[] {},String.class) : portsplit[1]) : port, 
										"", "", "", "", "", company, "", null,null, 
										port == "" ? (portsplit.length == 0 ? "1":portsplit[0]) : "", 
                                        refernceNo, "" });
						
						iCounter++;
						
						jvd = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL_DRAFT,
								new Object[] { journalVoucherNo, CrAcctHead, "USD", 1, 0,
										Math.abs(Double.parseDouble(objBean.getProvision().toString())) * 1,
										objBean.getRemarks(), "", objBean.getVoyageId(), jdbcTemplate.queryForObject("select vessel_id from voyage where voyage_Id = '"+objBean.getVoyageId()+"'",new Object[] {},String.class),
										jdbcTemplate.queryForObject("select sector_id from voyage where voyage_Id = '"+objBean.getVoyageId()+"'",new Object[] {},String.class), CrSubHead, 0,
										Math.abs(Double.parseDouble(objBean.getProvision().toString())), iCounter,"", "", 
										port == "" ? (portsplit.length == 0 ? jdbcTemplate.queryForObject("select from_port_id from voyage_port where voyage_Id = '"+objBean.getVoyageId()+"' and port_sequence = '1'",new Object[] {},String.class) : portsplit[1]) : port, 
										"", "", "", "", "", company, "", null,null, 
										port == "" ? (portsplit.length == 0 ? "1":portsplit[0]) : "", 
                                        refernceNo, "" });
						
						iCounter++;
						
						// Insertion for cost_compl_post_voy table
						jdbcTemplate.update(CostCompletionQueryUtil.insertPostData,objBean.getVoyageId(), DrAcctHead,objBean.getPort(),
								journalVoucherNo,Math.abs(Double.parseDouble(objBean.getProvision().toString())),
								str, userDetails.getUserId(), CrAcctHead, narration,objBean.getOppAcctHead().equalsIgnoreCase("Others") ? true : false);
						
						
					} else {
						
						if (Double.parseDouble(objBean.getProvision().toString()) != 0) {
							
							CrAcctHead = objBean.getAccountHead();
							CrSubHead = objBean.getAccountHead().substring(0, 4);
							
							DrAcctHead = objBean.getOppAcctHead().equalsIgnoreCase("Others") ? objBean.getOppAcctHead1() : objBean.getOppAcctHead();
							DrSubHead = DrAcctHead.substring(0, 4);
							
							jvd = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL_DRAFT,
									new Object[] { journalVoucherNo, DrAcctHead, "USD", 1,
											Math.abs(Double.parseDouble(objBean.getProvision().toString())) * 1, 0,
											objBean.getRemarks(), "", objBean.getVoyageId(), jdbcTemplate.queryForObject("select vessel_id from voyage where voyage_Id = '"+objBean.getVoyageId()+"'",new Object[] {},String.class),
											jdbcTemplate.queryForObject("select sector_id from voyage where voyage_Id = '"+objBean.getVoyageId()+"'",new Object[] {},String.class), DrSubHead,
											Math.abs(Double.parseDouble(objBean.getProvision().toString())), 0, iCounter,"", "", 
											port == "" ? (portsplit.length == 0 ? jdbcTemplate.queryForObject("select from_port_id from voyage_port where voyage_Id = '"+objBean.getVoyageId()+"' and port_sequence = '1'",new Object[] {},String.class) : portsplit[1]) : port, 
											"", "", "", "", "", company, "", null,null, 
											port == "" ? (portsplit.length == 0 ? "1":portsplit[0]) : "", 
			                                refernceNo, "" });
							
							iCounter++;
							
							jvd = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL_DRAFT,
									new Object[] { journalVoucherNo, CrAcctHead, "USD", 1, 0,
											Math.abs(Double.parseDouble(objBean.getProvision().toString())) * 1,
											objBean.getRemarks(), "", objBean.getVoyageId(), jdbcTemplate.queryForObject("select vessel_id from voyage where voyage_Id = '"+objBean.getVoyageId()+"'",new Object[] {},String.class),
											jdbcTemplate.queryForObject("select sector_id from voyage where voyage_Id = '"+objBean.getVoyageId()+"'",new Object[] {},String.class), CrSubHead, 0,
											Math.abs(Double.parseDouble(objBean.getProvision().toString())), iCounter,"", "", 
											port == "" ? (portsplit.length == 0 ? jdbcTemplate.queryForObject("select from_port_id from voyage_port where voyage_Id = '"+objBean.getVoyageId()+"' and port_sequence = '1'",new Object[] {},String.class) : portsplit[1]) : port, 
											"", "", "", "", "", company, "", null,null, 
											port == "" ? (portsplit.length == 0 ? "1":portsplit[0]) : "", 
			                                refernceNo, "" });
							
							iCounter++;
							
							// Insertion for cost_compl_post_voy table
							jdbcTemplate.update(CostCompletionQueryUtil.insertPostData,objBean.getVoyageId(), CrAcctHead,objBean.getPort(),
									journalVoucherNo,Math.abs(Double.parseDouble(objBean.getProvision().toString())),
									str, userDetails.getUserId(), DrAcctHead, narration,objBean.getOppAcctHead().equalsIgnoreCase("Others") ? true : false);
							
						}
						
					}
					
				}
				
				if (jvd > 0) {
					rBean.setSuccess(true);
				}
			} else {
				rBean.setSuccess(false);
				rBean.setMessage("Closing JV is not posted, please check with Support team for further assitance");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	public String getRefernceNo(String sCompanyCode, String journalNumber){
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}

	private String getRefernceNo(String sCompanyCode, String journalNumber, String year) {
		String refno = "";
		String ref = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			ref = "FJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER_JV,
					new Object[] { ref, ref + "%" }, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			ref = "OJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS_JV,
					new Object[] { ref, ref + "%" }, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}

	public String generateJournalNumber_New(String sCompanyCode, String receiptDate) throws ParseException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate
				.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("location");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
		try {
			/*
			 * String sCurrentYear =
			 * String.valueOf(Calendar.getInstance().get(Calendar.YEAR)); sCurrentYear =
			 * sCurrentYear.substring(2);
			 */
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String recDate = receiptDateyear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				if (sLocnName.equalsIgnoreCase("SI")) {
					sJVYearWithLike = "GSIJV" + recDate + "%";
					sJVLocn = "GSIJV";
					sJVYear = "GSIJV" + recDate;
					sJVstartingNo = "GSIJV" + recDate + "00001";

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN,
							new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				} else if (sLocnName.equalsIgnoreCase("CH")) {
					sJVYearWithLike = "GCHJV" + recDate + "%";
					sJVLocn = "GCHJV";
					sJVYear = "GCHJV" + recDate;
					sJVstartingNo = "GCHJV" + recDate + "00001";

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_CHINA,
							new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				} else if (sLocnName.equalsIgnoreCase("MA")) {
					sJVYearWithLike = "GMAJV" + recDate + "%";
					sJVLocn = "GMAJV";
					sJVYear = "GMAJV" + recDate;
					sJVstartingNo = "GMAJV" + recDate + "00001";

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(
							JournalVoucherQueryUtil.AUTO_GEN_SIN_MALAYSIA,
							new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}

			} else {
				sJVYearWithLike = "MJV" + recDate + "%";
				sJVYear = "MJV" + recDate;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + recDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(
						JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	@Override
	public CostCompletionResultBean saveRemarks(CostCompletionBean objBean) {
		// TODO Auto-generated method stub
		CostCompletionResultBean rBean = new CostCompletionResultBean();
		String voyage = "", port = "", saildt = "", accthead = "", wk = "", yr = "";
		int value = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			if (objBean.getVoyageId() != null
					&& !objBean.getVoyageId().isEmpty()) {
				voyage = objBean.getVoyageId();
			}
			if (objBean.getPort() != null
					&& !objBean.getPort().isEmpty()) {
				port = objBean.getPort();
			}
			if (objBean.getSaildate() != null
					&& !objBean.getSaildate().isEmpty()) {
				saildt = objBean.getSaildate();
				if (saildt.equals("-")) {
					saildt = null;
				}
			}
			if (objBean.getAccountHead() != null
					&& !objBean.getAccountHead().isEmpty()) {
				accthead = objBean.getAccountHead();
			}
			if (objBean.getMonth() != null && !objBean.getMonth().isEmpty()) {
				wk = objBean.getMonth();
			}
			if (objBean.getYear() != null && !objBean.getYear().isEmpty()) {
				yr = objBean.getYear();
			}

			int voycount = jdbcTemplate.queryForObject(CostCompletionQueryUtil.getremcount,
					new Object[] { voyage, port, accthead }, Integer.class);

			if (voycount == 0) {
				value = jdbcTemplate.update(CostCompletionQueryUtil.saveRemarks, voyage, port, saildt, accthead, wk, yr,
						objBean.getRemarks(), userDetails.getUserId(), objBean.getOppAcctHead().equalsIgnoreCase("Others") ? objBean.getOppAcctHead1() : objBean.getOppAcctHead());
			} else {
				value = jdbcTemplate.update(CostCompletionQueryUtil.updateRemarks, objBean.getRemarks(),
						userDetails.getUserId(), voyage, port, accthead, objBean.getOppAcctHead().equalsIgnoreCase("Others") ? objBean.getOppAcctHead1() : objBean.getOppAcctHead());
			}

			if (value > 0) {
				rBean.setSuccess(true);
			} else {
				rBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	@Override
	public List<CostCompletionBean> getBreakUp(CostCompletionBean objBean) {
		// TODO Auto-generated method stub
		List<CostCompletionBean> lBean = new ArrayList<>();
		String voyage = "", port = "", saildt = "", accthead = "", wk = "", yr = "", Query = "";
		String[] portsplit = null;
		try {

			if (objBean.getVoyageCode() != null && !objBean.getVoyageCode().isEmpty()) {
				voyage = objBean.getVoyageCode();
			} else if (objBean.getVoyageId() != null && !objBean.getVoyageId().isEmpty()) {
				voyage = objBean.getVoyageId();
			}
			if (objBean.getPort() != null && !objBean.getPort().isEmpty()) {
				port = objBean.getPort();
			}
			if (objBean.getSaildate() != null && !objBean.getSaildate().isEmpty()) {
				saildt = objBean.getSaildate();
			}
			if (objBean.getAccountHead() != null && !objBean.getAccountHead().isEmpty()) {
				accthead = objBean.getAccountHead();
			} else if (objBean.getAhcode() != null && !objBean.getAhcode().isEmpty()) {
				accthead = objBean.getAhcode();
			}

			portsplit = port.split("-");

//			Query = "select voyage voyageId,port,port_sequence pseq,chargetype,bcamount,achead ahcode from cost_compl_break_up('"
//					+ voyage + "','" + portsplit[0] + "') where status not in ('Approved') and achead = '" + accthead
//					+ "' and bcamount > 0";
			
			Query = " "
					+ "WITH a AS ( "
					+ "  SELECT DISTINCT id, gl.voyage_code, gl.port_code, gl.port_seq, gl.credit, c.narration "
					+ "  FROM cost_compl_close_expand('"+accthead+"','"+voyage+"','"+port+"') c "
					+ "  JOIN general_ledger gl  "
					+ "    ON gl.voyage_code = '"+voyage+"' "
					+ "   AND gl.port_code = '"+portsplit[1]+"' "
					+ "   AND gl.port_seq = '"+portsplit[0]+"' "
					+ "   AND gl.account_head = id "
					+ "   AND gl.narration = c.narration "
					+ "  WHERE credit > 0 "
					+ "), "
					+ "b AS ( "
					+ "  SELECT voyage AS voyageId, port, port_sequence AS pseq, chargetype, bcamount, achead AS ahcode "
					+ "  FROM cost_compl_break_up('"+ voyage + "','" + portsplit[0] + "') c "
					+ "  WHERE status NOT IN ('Approved')  "
					+ "    AND achead = '"+accthead+"' "
					+ "    AND bcamount > 0  "
					+ ") "
					+ "SELECT b.voyageId,b.port,b.pseq,b.ahcode, "
					+ "  b.chargetype, "
					+ "  CASE  "
					+ "    WHEN string_to_array(regexp_replace(b.chargetype, '([A-Z])', ' \\1', 'g'), ' ') "
					+ "         && string_to_array(regexp_replace(a.narration, '([A-Z])', ' \\1', 'g'), ' ') "
					+ "    THEN b.bcamount - a.credit  "
					+ "    ELSE b.bcamount  "
					+ "  END AS bcamount "
					+ "FROM b "
					+ "LEFT JOIN a  "
					+ "  ON b.voyageId = a.voyage_code  "
					+ " AND a.port_code = b.port  "
					+ " AND b.pseq = a.port_seq ";

			System.out.println(Query);

			lBean = jdbcTemplate.query(Query, new BeanPropertyRowMapper<>(CostCompletionBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lBean;
	}

	@Override
	public CostCompletionResultBean voyageHide(CostCompletionBean objBean) {
		// TODO Auto-generated method stub
		CostCompletionResultBean rBean = new CostCompletionResultBean();
		int value = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			if (objBean.getVoyhide().equalsIgnoreCase("Hide")) {

				value = jdbcTemplate.update(CostCompletionQueryUtil.hideVoyage, objBean.getVoyageId(),
						userDetails.getUserId());

			} else {

				value = jdbcTemplate.update(CostCompletionQueryUtil.unHideVoyage, objBean.getVoyageId());

			}

			if (value > 0) {
				rBean.setSuccess(true);
			} else {
				rBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}


}
