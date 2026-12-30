package com.feedertech.salesmktg.swapExcessReport;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.dfInvoice.copy.DfInvoiceQueryUtil;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDao;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherDAO;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.deadFreightProvision.DeadFreightProvisionQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.swapdeclarationNew.SwapDeclarationQueryUtilNew;
import com.feedertech.salesmktg.swapmaster.SwapMasterQueryUtil;

@Repository
public class SwapExcessReportDAOImpl implements SwapExcessReportDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	GeneralInvoiceDao objGeneralInvoiceDao;
	
	@Autowired
	JournalVoucherDAO jvDao;
	
	@Value("${file.upload.swapabsolutePath}")
	private String swapPath;

	@Override
	public List<Map<String, Object>> excessExport(SwapExcessReportBean objBean) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> row = null;
		String whereCon = "";
		String Query = "";
		try {

			if (objBean.getBasedOn().equalsIgnoreCase("MARSALINER")) {
				
				Query = "select * from vw_swap_gfs_report_vp_new_withmlo('"+ objBean.getSwapDec() +"','" + objBean.getCycles() + "','" + objBean.getSector() + "','" + objBean.getVoyage() + "','" + objBean.getPartner() + "') ";
//				Query = "select * from vw_swap_gfs_report('"+ objBean.getSwapDec() +"','" + objBean.getCycles() + "','" + objBean.getSector() + "','" + objBean.getVoyage() + "')";
				
				System.out.println("MARSALINER-listQuery: " + Query);

			} else {
				
				Query = "select * from vw_swap_non_gfs_report_vp_new_withmlo('"+ objBean.getSwapDec() +"','" + objBean.getCycles() + "','" + objBean.getSector() + "','" + objBean.getVoyage() + "','" + objBean.getPartner() + "')";

				System.out.println("Partners-listQuery: " + Query);

			}

			row = jdbcTemplate.queryForList(Query);
			
			if(objBean.getPartner() != null && !objBean.getPartner().isEmpty()) {
				String query = "select mlo_short_name from mlo_master where mlo_code = '"+objBean.getPartner()+"'";
				objBean.setPartnername(jdbcTemplate.queryForObject(query,String.class));
		}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return row;
	}

	@Override
	public String getPolList(SwapExcessReportBean objBean, String voyage, String slot, String sector) {
		// TODO Auto-generated method stub
		String pols = "";
		try {
//			String Query = "with a as ( select distinct pol,pol_seq,voyage from swap_gfs('" + objBean.getSwapDec() + "') where voyage in ('" + voyage + "') and slot_code = '"
//					+ slot + "' and sector = '" + sector + "' order by voyage,pol_seq asc ) select string_agg(pol,',') from a  ";
			
//			String Query = "with aa as ( "
//					+ "select distinct pol_seq,pol  pol from vw_swap_gfs_pollist('" + objBean.getSwapDec() + "','"+ slot + "','" + sector + "','" + voyage + "') where voyage = '" + voyage + "' "
//					+ ") select string_agg( pol ,',' order by pol_seq) pol from aa ";
			
			String Query =" with a as ("
					+ "select port_sequence,from_port_id from voyage_port where voyage_id = '" + voyage + "' order by port_sequence asc "
					+ ") "
					+ " select string_agg(port_sequence||'-'||from_port_id,',') pol from a ";
			
			System.out.println("MARSALINER-pollistQuery: " + Query);

			pols = jdbcTemplate.queryForObject(Query, String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pols;
	}
	
	@Override
	public String getPolListNONGFS(SwapExcessReportBean objBean,String cycle, String sector, String voyage) {
		// TODO Auto-generated method stub
		String pols = "";
		try {
//			String Query = "with a as ( select distinct pol,pol_seq,voyage from vw_swap_non_gfs_report('" + objBean.getSwapDec() + "','" + objBean.getCycles() + "','" + sector + "','" + voyage + "') where null_or_empty(cycle) = false  order by voyage,pol_seq asc ) select string_agg(pol,',') from a  ";
			
			String Query =" with a as ("
					+ "select port_sequence,from_port_id from voyage_port where voyage_id = '" + voyage + "' order by port_sequence asc "
					+ ") "
					+ " select string_agg(port_sequence||'-'||from_port_id,',') pol from a ";
			
			System.out.println("Partners-POLlistQuery: " + Query);

			pols = jdbcTemplate.queryForObject(Query, String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pols;
	}

	@Override
	public void insertForSwapInv(String swid,String sname,String stype, String scycle, String sslot, String ssec, String sves, String svoy, double excamt, double suramt, double totexcamt, String basedOn) {
		// TODO Auto-generated method stub
		String query = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			query = "with a as(SELECT CASE WHEN MAX(sea_id) IS NULL  THEN 'EXA0001' ELSE rpad(MAX(sea_id),3,'EXA')|| lpad(cast(cast((SUBSTRING(MAX(sea_id),4)) as int)+1  as text),4,'0') END as sId FROM swap_excess_amt)"
					+ " Insert into swap_excess_amt(sea_id,swap_id,swap_dec,swap_type,swap_cycle,swap_customer,swap_sector,swap_vessel,swap_voyage,exc_amt,surcharge_amt,tot_exc_amt,created_by,created_dt,swap_related_to) "
					+ " values((select sId from a),'"+swid+"','"+sname+"','"+stype+"','"+scycle+"','"+sslot+"','"+ssec+"','"+sves+"','"+svoy+"','"+excamt+"','"+suramt+"','"+totexcamt+"','"+userDetails.getUserId()+"',now(),'"+basedOn+"')";
			
			jdbcTemplate.update(query);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public SwapExcessReportResultBean getexcessSwapInvList() {
		// TODO Auto-generated method stub
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		List<SwapExcessReportBean> lBean = new ArrayList<>();
		try {
			lBean = jdbcTemplate.query(SwapMasterQueryUtil.getListForInvPendingExcessSwap+ " order by sea_id,swap_cycle,swap_voyage",new BeanPropertyRowMapper<>(SwapExcessReportBean.class));
			if(!lBean.isEmpty()) {
				rBean.setExcessList(lBean);
				rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
		}catch(Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@Override
	public SwapExcessReportResultBean excessJv(SwapExcessReportBean objBean) {
		// TODO Auto-generated method stub
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		String company = "C0001";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String Query = "select count(*) from swap_excess_amt where swap_id = '"+objBean.getSwapDec()+"' ";
			
			if(objBean.getSector()!= null && !objBean.getSector().isEmpty()) {
				Query += " and swap_sector = '"+objBean.getSector()+"' ";
			}
			if(objBean.getCycles() != null && !objBean.getCycles().isEmpty()) {
				Query += " and swap_cycle = '"+objBean.getCycles()+"' ";
			}
			if(objBean.getVoyage()!= null && !objBean.getVoyage().isEmpty()) {
				Query += " and swap_voyage = '"+objBean.getVoyage()+"' ";
			}
			
			Query += " and swap_related_to = '"+objBean.getBasedOn()+"' ";
			System.out.print(Query);
			int count = jdbcTemplate.queryForInt(Query);
			
			if(count > 0) {
				
				String whereCon = "";
				

				if(objBean.getSector()!= null && !objBean.getSector().isEmpty()) {
					whereCon += " and swap_sector = '"+objBean.getSector()+"' ";
				}
				if(objBean.getCycles() != null && !objBean.getCycles().isEmpty()) {
					whereCon += " and swap_cycle = '"+objBean.getCycles()+"' ";
				}
				if(objBean.getVoyage()!= null && !objBean.getVoyage().isEmpty()) {
					whereCon += " and swap_voyage = '"+objBean.getVoyage()+"' ";
				}
				if(objBean.getPartner()!= null && !objBean.getPartner().isEmpty()) {
					whereCon += " and swap_customer = '"+ objBean.getPartner() +"' ";

					String query = "select mlo_short_name from mlo_master where mlo_code = '" + objBean.getPartner()+ "'";
					objBean.setPartnername(jdbcTemplate.queryForObject(query, String.class));
				}
				
				whereCon += " and swap_related_to = '"+objBean.getBasedOn()+"' ";
				
				List<Map<String,Object>> row = null;
				
				if (objBean.getBasedOn().equalsIgnoreCase("MARSALINER")) {
					row = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapExcessForJv + whereCon, objBean.getSwapDec());
				} else {
					row = jdbcTemplate.queryForList(SwapMasterQueryUtil.getPartnerSwapExcessForJv + whereCon, objBean.getSwapDec());
				}
				String journalVoucherNo="";
				for(Map rows:row) {
					
					boolean jvcount = false;
					
					List<Map<String,Object>> flagcheck = jdbcTemplate.queryForList(SwapMasterQueryUtil.getJvCount,rows.get("sea_id").toString());
					
					for(Map check:flagcheck) {
						jvcount = Boolean.parseBoolean(check.get("flag").toString());
						
						if (!jvcount) {
							String query = "select excess_jv  from swap_excess_amt where sea_id   = '" + rows.get("sea_id").toString() + "' ";
							String excessjv = jdbcTemplate.queryForObject(query, String.class);
							rBean.setMessage("Already JV Posted"+"'"+excessjv+"'");
						}
					}
					
					String query = "select company_wise from voyage where voyage_id  = '"+rows.get("swap_voyage").toString()+"' ";
					
					company = jdbcTemplate.queryForObject(query,String.class);

//					DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//					LocalDateTime now = LocalDateTime.now();
//					dtf.format(now);
//					String str = dtf.format(now);
					String str =  objBean.getJvDate();
					
					DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
					Date date = formatter.parse(CommonExcelUtils.checkEmptyString(str));
					SimpleDateFormat df = new SimpleDateFormat("yyyy");
					String jvYear = df.format(date);
					String jvDate = jvYear.substring(2);
					
					if(jvcount && Double.parseDouble(rows.get("tot_exc_amt").toString()) > 0 ) {
					journalVoucherNo = generateJournalNumber_New(company,str);
					String refernceNo = getRefernceNo(company, journalVoucherNo,jvDate);
					System.out.println(":journalVoucherNo:::::::" + journalVoucherNo);
					int slno = 0;
					

					String narration = "Swap Excess Amount - " + rows.get("swap_dec").toString() + " - " + rows.get("swap_cycle").toString() + " - " + rows.get("swap_customer").toString();
					int jv = jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVHdr, journalVoucherNo, str,narration, company, "M001", refernceNo,userDetails.getUserId());
			
					if (jv > 0) {
						if (objBean.getBasedOn().equalsIgnoreCase("MARSALINER")) {
							jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "10090018", "USD", 1,
									Double.parseDouble(rows.get("tot_exc_amt").toString()) * 1, 0, narration, "", rows.get("swap_voyage").toString(),
									rows.get("swap_vessel").toString(), rows.get("swap_sector").toString(), "1009", "", Double.parseDouble(rows.get("tot_exc_amt").toString()), 0,
									++slno, company,refernceNo,rows.get("swap_voyage").toString());

							jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "40000011", "USD", 1, 0,
									Double.parseDouble(rows.get("tot_exc_amt").toString()) * 1, narration, "", rows.get("swap_voyage").toString(),
									rows.get("swap_vessel").toString(), rows.get("swap_sector").toString(), "4000", "", 0, Double.parseDouble(rows.get("tot_exc_amt").toString()),
									++slno, company,refernceNo,rows.get("swap_voyage").toString());
						} else {
							jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50000003", "USD", 1,
									Double.parseDouble(rows.get("tot_exc_amt").toString()) * 1, 0, narration, "", rows.get("swap_voyage").toString(),
									rows.get("swap_vessel").toString(), rows.get("swap_sector").toString(), "5000", "", Double.parseDouble(rows.get("tot_exc_amt").toString()), 0,
									++slno, company,refernceNo,rows.get("swap_voyage").toString());

							jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050003", "USD", 1, 0,
									Double.parseDouble(rows.get("tot_exc_amt").toString()) * 1, narration, "", rows.get("swap_voyage").toString(),
									rows.get("swap_vessel").toString(), rows.get("swap_sector").toString(), "2005", "", 0, Double.parseDouble(rows.get("tot_exc_amt").toString()),
									++slno, company,refernceNo,rows.get("swap_voyage").toString());
						}
					}
					
					jdbcTemplate.update(SwapMasterQueryUtil.updateJVSwapExcess, 'Y',journalVoucherNo,userDetails.getUserId(),rows.get("sea_id").toString());
					rBean.setMessage("JV Posted Successfully "+"'"+journalVoucherNo+"'");
					
					if (journalVoucherNo != null && !journalVoucherNo.isEmpty()) {
						FileCopyThread(objBean.getSwapDec(), journalVoucherNo,objBean.getPartnername());
					}

					}
					
				}
				
				rBean.setSuccess(true);
				
			}else {
				rBean.setMessage("Please Verify the report and then try to post JV's");
				rBean.setSuccess(false);
			}
			
		}catch(Exception e) {
			rBean.setSuccess(false);
			e.printStackTrace();
		}
		return rBean;
	}

	private void FileCopyThread(String draftno, String sInvoice, String partner) {
		System.out.println("Thread");
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(SwapMasterQueryUtil.getFileList, new Object[] { draftno }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

			for (PurchaseInvoiceListBean objFileList : fileList) {

				if (partner != null && !partner.isEmpty()) {
					String originalPath = swapPath + "/" + draftno + "/" + partner;
					String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + sInvoice;

					File checkfile1 = new File(DestinationPath);
					if (!checkfile1.exists())
						checkfile1.mkdir();

					int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
					System.out.println("fileCheck :" + fileCheck);

					if (fileCheck == 1) {
						File original = new File(originalPath + "/" + objFileList.getFilename());
						File destination = new File(DestinationPath + "/" + objFileList.getFilename());

						com.google.common.io.Files.copy(original, destination);
						jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES,
								new Object[] { sInvoice, objFileList.getFilename(), DestinationPath });
					}

				} else {
					String originalPath = swapPath + "/" + draftno;
					String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + sInvoice;

					File checkfile1 = new File(DestinationPath);
					if (!checkfile1.exists())
						checkfile1.mkdir();

					int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
					System.out.println("fileCheck :" + fileCheck);

					if (fileCheck == 1) {
						File original = new File(originalPath + "/" + objFileList.getFilename());
						File destination = new File(DestinationPath + "/" + objFileList.getFilename());

						com.google.common.io.Files.copy(original, destination);
						jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES,
								new Object[] { sInvoice, objFileList.getFilename(), DestinationPath });
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public int checkFileExists(String originalPath, String argv) throws IOException {
		int flag = 0;
		try {
			File directory = new File(originalPath);
			String[] flist = directory.list();
			if (flist == null) {
				System.out.println("Empty directory.");
			} else {
				for (int i = 0; i < flist.length; i++) {
					String filename = flist[i];
					if (filename.equalsIgnoreCase(argv)) {
						System.out.println(filename + " found");
						flag = 1;
					}
				}
			}
			if (flag == 0) {
				System.out.println("File Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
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
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER_JV, new Object[] { ref, ref + "%" }, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			ref = "OJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS_JV, new Object[] { ref, ref + "%" }, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}

	public String generateJournalNumber_New(String sCompanyCode, String receiptDate) throws ParseException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("location");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
		try {
			/*
			 * String sCurrentYear =
			 * String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 * sCurrentYear = sCurrentYear.substring(2);
			 */
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String recDate = receiptDateyear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				if(sLocnName.equalsIgnoreCase("SI")){
					sJVYearWithLike =  "GSIJV" + recDate + "%";
					sJVLocn =   "GSIJV";
					sJVYear =   "GSIJV" + recDate;
					sJVstartingNo = "GSIJV" + recDate + "00001";	
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("CH")){
					sJVYearWithLike =  "GCHJV" + recDate + "%";
					sJVLocn =   "GCHJV";
					sJVYear =   "GCHJV" + recDate;
					sJVstartingNo = "GCHJV" + recDate + "00001";	
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_CHINA, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("MA")){
					sJVYearWithLike = "GMAJV" + recDate + "%";
					sJVLocn = "GMAJV";
					sJVYear = "GMAJV" + recDate;
					sJVstartingNo = "GMAJV" + recDate + "00001";
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN_MALAYSIA, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				
				
			} else {
				sJVYearWithLike = "MJV" + recDate + "%";
				sJVYear = "MJV" + recDate;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + recDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW, new Object[] { sJVstartingNo, sJVLocn,
						sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}


	@Override
	public SwapExcessReportResultBean getexcessSwapInsertCount(String swapId, String cycle, String slot, String sector, String voyage, String basedOn) {
		// TODO Auto-generated method stub
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		int flag = 0;
		try {
			String Query = "with a as ("
					+ " select sea_id,swap_id,swap_dec,swap_cycle,swap_customer,swap_sector,swap_voyage,exc_amt,surcharge_amt,tot_exc_amt from swap_excess_amt "
					+ " where swap_id = '"+swapId+"' and swap_cycle = '"+cycle+"' and swap_customer = '"+slot+"' and swap_sector = '"+sector+"' and swap_voyage = '"+voyage+"' and swap_related_to = '"+basedOn+"' "
					+ ") "
					+ " select count(*) from a";
			System.out.print(Query);
			flag = jdbcTemplate.queryForInt(Query);
			
			if(flag>0) {
				rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	@Override
	public void updtaeForSwapInv(double excamt, double suramt, double totexcamt, String swapId, String cycle, String slot, String sector, String voyage, String basedOn) {
		// TODO Auto-generated method stub
		String exNo = "";
		try {
			List<Map<String,Object>> rows = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSeaId,swapId,cycle,slot,sector,voyage,basedOn);
			
			for(Map row:rows) {
				exNo = row.get("sea_id").toString();
			}
			
			jdbcTemplate.update(SwapMasterQueryUtil.updateSwapExcess,excamt,suramt,totexcamt,exNo);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public SwapExcessReportResultBean getDataForInv(String seaId, String swapId, String cyc) {
		// TODO Auto-generated method stub
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		List<SwapExcessReportBean> detList = new ArrayList<>();
		SwapExcessReportBean objBean = new SwapExcessReportBean();
		try {
			
			String [] cycSplit = cyc.split(" - ");
			
			String headerQuery = " with a as( "
					+ " select master_id,master_cycle,cycle_from, cycle_to from Swap_master_declar_cycle_mapping where master_id = '"+swapId+"' "
					+ "),swapList as ("
					+ " select sea_id,swap_dec,swap_customer as customer,case when sea.swap_related_to = 'MARSALINER' then get_payer_account(sg.gfs_mapped_payer) else get_payer_account(sd.non_gfs_mapped_payer) end as payer,"
					+ " swap_voyage as voyage, vm.vessel_code||'-'||vm.vessel_name as vessel,swap_sector as service,'' as pol, '' as pod,'' as fpod,"
					+ " 'Excess for'||' '|| swap_dec||'-'||swap_cycle as subject, (select company_wise from voyage where voyage_id  = swap_voyage) as company "
					+ " from a left join swap_excess_amt sea on sea.swap_id = a.master_id "
					+ " left join vessel_master vm on vm.vessel_name = sea.swap_vessel "
					+ " left join swap_master_gfs_dtl sg on sg.swap_id = sea.swap_id and sg.gfs_to_partner = sea.swap_customer and sg.gfs_sector = sea.swap_sector and sg.gfs_cycle  = a.master_cycle  "
					+ " left join swap_master_partner_dtl sd on sd.swap_id = sea.swap_id and sd.partner_to_gfs = sea.swap_customer  and sd.non_gfs_sector = sea.swap_sector and sd.non_gfs_cycle = a.master_cycle "
					+ " where sea_id = '"+seaId+"' and a.cycle_from::int <= '"+cycSplit[1]+"'::int AND (null_or_empty(a.cycle_to) = true or a.cycle_to::int >= '"+cycSplit[1]+"'::int) "		
					+ ") "
					+ " select sea_id,swap_dec,customer,mm.acct_head_code||'-'||mm.mlo_name as customerName,payer,payer||'-'||pm.payer_name as payerName,pm.payer_curr_code as currency,0 as unit20, 0 as unit40,"
					+ " voyage, vessel,service||'-'||sm.sector_name as service,pol,pod,fpod,subject,company||'-'||cm.short_name as company "
					+ " from swapList sl "
					+ " left join mlo_master mm on mm.mlo_code = customer "
					+ " left join payer_master pm on pm.acct_head_code = payer "
					+ " left join sector_master sm on sm.sector_code = service "
					+ " left join company_master cm on cm.company_code = sl.company ";
			
			System.out.print(headerQuery);
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(headerQuery);
			
			for(Map row:rows) {
				objBean.setExcessId(row.get("sea_id").toString());
				objBean.setSwapDec(row.get("swap_dec").toString());
				objBean.setCustomer(row.get("customer").toString());
				objBean.setCustomerName(row.get("customerName").toString());
				objBean.setPayer(row.get("payer").toString());
				objBean.setPayerName(row.get("payerName").toString());
				objBean.setCurrency(row.get("currency").toString());
				objBean.setUnit20(Integer.parseInt(row.get("unit20").toString()));
				objBean.setUnit40(Integer.parseInt(row.get("unit40").toString()));
				objBean.setVoyage(row.get("voyage").toString());
				objBean.setVessel(row.get("vessel").toString());
				objBean.setService(row.get("service").toString());
				objBean.setPol(row.get("pol").toString());
				objBean.setPod(row.get("pod").toString());
				objBean.setFpod(row.get("fpod").toString());
				objBean.setSubject(row.get("subject").toString());
				objBean.setCompanyCode(row.get("company").toString());			
			}
			
			String detailQuery = "SELECT '40000001 - VOYAGE FREIGHT' as accountHead, 'Excess for'||' '|| swap_dec||'-'||swap_cycle as narration, case when null_or_empty(excess_jv) = false then (select journal_debit from journalvoucher_dtl where journal_no = excess_jv and sl_no = 1) else tot_exc_amt end as bcAmount, 0 as tcAmount,"
					+ " vm.vessel_code||'-'||swap_vessel as vesselCode,swap_voyage as voyageCode ,swap_sector||'-'||sm.sector_name as sectorCode,4000 as subGrpCode "
					+ " from swap_excess_amt "
					+ " left join vessel_master vm on vm.vessel_name = swap_vessel "
					+ " left join sector_master sm on sm.sector_code = swap_sector "
					+ " where sea_id = '"+seaId+"' ";
			
			List<Map<String, Object>> rowsdet = jdbcTemplate.queryForList(detailQuery);

			for (Map row : rowsdet) {
				SwapExcessReportBean objBeanDet = new SwapExcessReportBean();
				
				objBeanDet.setAccountHead(row.get("accountHead").toString());
				objBeanDet.setNarration(row.get("narration").toString());
				objBeanDet.setBcAmount(Double.parseDouble(row.get("bcAmount").toString()));
				objBeanDet.setTcAmount(Double.parseDouble(row.get("tcAmount").toString()));
				objBeanDet.setVesselCode(row.get("vesselCode").toString());
				objBeanDet.setVoyageCode(row.get("voyageCode").toString());
				objBeanDet.setServiceCode(row.get("sectorCode").toString());
				objBeanDet.setSubGrpCode(row.get("subGrpCode").toString());
				
				detList.add(objBeanDet);
			}
			
			objBean.setDetailList(detList);
			
			rBean.setSwapExcRepBean(objBean);
			rBean.setSuccess(true);			
			
		}catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@Override
	public SwapExcessReportResultBean getExchangeRate(String currency, String invDate) {
		// TODO Auto-generated method stub
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		try {
			
			String Query = "select (select value from (select VALUE from (select VALUE,EX_DATE from EXCHANGE_RATE_TABLE where currency = '"+currency+"' and ex_date <= to_timestamp('"+invDate+"','dd/MM/yyyy') ORDER BY EX_DATE DESC) AS T1 limit 1) t1) rate";
			
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
			
			for(Map row:rows) {
				rBean.setExchangeRate(Double.parseDouble(row.get("rate").toString()));	
				rBean.setSuccess(true);
			}
			
			
		}catch(Exception e) {
			rBean.setSuccess(false);
			e.printStackTrace();			
		}
		return rBean;
	}

	@Override
	public SwapExcessReportResultBean saveGI(SwapExcessReportBean objBean) {
		// TODO Auto-generated method stub
		List<GeneralInvoiceDetailBean> giDtlList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		GeneralInvoiceResultBean giBean = new GeneralInvoiceResultBean();
		JournalVoucherDTO jvBean = new JournalVoucherDTO();
		String jvno  = "";
		String message = "";
		try {
			
			String [] ser = objBean.getService().split("-");
			String [] ves = objBean.getVessel().split("-");
			
		//String accmt_monitor_payer = getAccountHead(payer);
		GeneralInvoiceBean giHdrBean=new GeneralInvoiceBean();
		giHdrBean.setBlRelated("False");
		giHdrBean.setInvoiceDate(objBean.getInvoiceDate());
		giHdrBean.setQuotationNumber("NIL");
		giHdrBean.setCustomerName(objBean.getCustomer());
		giHdrBean.setSubject(objBean.getSubject());
		giHdrBean.setCurrencyName(objBean.getCurrency());
		giHdrBean.setExchangeRate(objBean.getExchangeRate()+"");			
		giHdrBean.setVoyage(objBean.getVoyage());
		giHdrBean.setServiceName(ser[0]);		 
		giHdrBean.setMloName(objBean.getPayer());
		giHdrBean.setVesselName(ves[0]);
		giHdrBean.setPol(""); 
		giHdrBean.setPod("");
		giHdrBean.setFpod("");
		giHdrBean.setUnit20(objBean.getUnit20()); 
		giHdrBean.setUnit40(objBean.getUnit40());	
		
		String query = "select company_wise from voyage where voyage_id  = '"+objBean.getVoyage()+"' ";
		
		giHdrBean.setCompanyCode(jdbcTemplate.queryForObject(query,String.class));			
		giHdrBean.setBl("");
		
		for(int i=0;i<objBean.getDetailList().size();i++) {
			GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
			
			String [] serdet = objBean.getDetailList().get(i).getServiceCode().split("-");
			String [] vesdet = objBean.getDetailList().get(i).getVesselCode().split("-");
			
			giDtlBean.setAccountHead(objBean.getDetailList().get(i).getAccountHead().substring(0, 8));
			giDtlBean.setNarration(objBean.getDetailList().get(i).getNarration());
			giDtlBean.setBcAmount(objBean.getDetailList().get(i).getBcAmount());
			giDtlBean.setTcAmount(objBean.getDetailList().get(i).getTcAmount());
			giDtlBean.setSubAccountCode("");
			giDtlBean.setVoyageCode(objBean.getDetailList().get(i).getVoyageCode());
			giDtlBean.setSectorCode(serdet[0]);
			giDtlBean.setVesselCode(vesdet[0]);
			giDtlBean.setVatAccount("20020024");
			giDtlBean.setVatType("ZR");
			giDtlBean.setVatPerc("0");
			giDtlList.add(giDtlBean);	
		}
		
		giHdrBean.setGIDtl(giDtlList);
		
		giBean = objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean,userDetails.getUserId(),"M");
		
		jdbcTemplate.update(SwapMasterQueryUtil.updateINVNO,objBean.getPayer(),giBean.getCode(),objBean.getTotalBCamount(),userDetails.getUserId(),"Approved",objBean.getExcessId());
		
		//For Auto Reversal of JV
		List<Map<String,Object>> rows = jdbcTemplate.queryForList(SwapMasterQueryUtil.getJVNO,objBean.getExcessId());
		
		for(Map row:rows) {
		jvBean.setJvNumber(row.get("excess_jv").toString());
		}
		jvBean.setDataOfIssue(objBean.getInvoiceDate());
		jvBean.setNarration(objBean.getSubject());
		
		//FileCopyThreadGI(jvBean.getJvNumber(),giBean.getCode());
		
		message = jvDao.reverseJV(jvBean);
		
		String updateQuery  = "update swap_excess_amt set reverse_jv = (select journal_no from journalvoucher_hdr where journal_narration ilike '%"+jvBean.getJvNumber()+"%') where sea_id = '"+objBean.getExcessId()+"'";
		
		jdbcTemplate.update(updateQuery);
		
		if(message.equalsIgnoreCase("JV reversed sucessfully")) {
			rBean.setSuccess(true);
			rBean.setInvNo(giBean.getCode());
		}else {
			rBean.setSuccess(false);
			rBean.setMessage("Error while reversing JV!");
		}
		
		
		}catch(Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}		
		return rBean;
	}
	
	private void FileCopyThreadGI(String draftno, String sInvoice) {
		System.out.println("Thread");
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileList, new Object[] { draftno }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

			for (PurchaseInvoiceListBean objFileList : fileList) {

				String originalPath = ConfigurationProps.quotationFilesPath + "/" + draftno;
				String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + sInvoice;

				File checkfile1 = new File(DestinationPath);
				if (!checkfile1.exists())
					checkfile1.mkdir();

				int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
				System.out.println("fileCheck :" + fileCheck);

				if (fileCheck == 1) {
					File original = new File(originalPath + "/" + objFileList.getFilename());
					File destination = new File(DestinationPath + "/" + objFileList.getFilename());

					com.google.common.io.Files.copy(original, destination);
					jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { sInvoice, objFileList.getFilename(), DestinationPath });
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public SwapExcessReportResultBean saveDraft(SwapExcessReportBean objBean) {
		// TODO Auto-generated method stub
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int value = 0;
		double BcAmt = 0;
		double TcAmt = 0;
		int slno = 1;
		List<GeneralInvoiceDetailBean> giDtlList = new ArrayList<>();
		try {
			
		jdbcTemplate.update(SwapMasterQueryUtil.updateModifiedAmt,objBean.getTotalBCamount(),userDetails.getUserId(),"GI Draft",objBean.getUnit20(),objBean.getUnit40(),objBean.getInvoiceDate(),objBean.getExcessId());
			
			String [] ser = objBean.getService().split("-");
			String [] ves = objBean.getVessel().split("-");
			
		//String accmt_monitor_payer = getAccountHead(payer);
		GeneralInvoiceBean giHdrBean=new GeneralInvoiceBean();
		giHdrBean.setBlRelated("False");
		giHdrBean.setInvoiceDate(objBean.getInvoiceDate());
		giHdrBean.setQuotationNumber(objBean.getExcessId());
		giHdrBean.setCustomerName(objBean.getCustomer());
		giHdrBean.setSubject(objBean.getSubject());
		giHdrBean.setCurrencyName(objBean.getCurrency());
		giHdrBean.setExchangeRate(objBean.getExchangeRate()+"");			
		giHdrBean.setVoyage(objBean.getVoyage());
		giHdrBean.setServiceName(ser[0]);		 
		giHdrBean.setMloName(objBean.getPayer());
		giHdrBean.setVesselName(ves[0]);
		giHdrBean.setPol(""); 
		giHdrBean.setPod("");
		giHdrBean.setFpod("");
		giHdrBean.setUnit20(objBean.getUnit20()); 
		giHdrBean.setUnit40(objBean.getUnit40());	
		giHdrBean.setType("SWAP");
		
		String query = "select company_wise from voyage where voyage_id  = '"+objBean.getVoyage()+"' ";
		
		giHdrBean.setCompanyCode(jdbcTemplate.queryForObject(query,String.class));			
		giHdrBean.setBl("");
		
		for(int i=0;i<objBean.getDetailList().size();i++) {
			GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
			
			String [] serdet = objBean.getDetailList().get(i).getServiceCode().split("-");
			String [] vesdet = objBean.getDetailList().get(i).getVesselCode().split("-");
			
			giDtlBean.setAccountHead(objBean.getDetailList().get(i).getAccountHead().substring(0, 8));
			giDtlBean.setNarration(objBean.getDetailList().get(i).getNarration());
			giDtlBean.setBcAmount(objBean.getDetailList().get(i).getBcAmount());
			giDtlBean.setTcAmount(objBean.getDetailList().get(i).getTcAmount());
			giDtlBean.setSubAccountCode("");
			giDtlBean.setVoyageCode(objBean.getDetailList().get(i).getVoyageCode());
			giDtlBean.setSectorCode(serdet[0]);
			giDtlBean.setVesselCode(vesdet[0]);
			giDtlBean.setVatAccount("20020024");
			giDtlBean.setVatType("ZR");
			giDtlBean.setVatPerc("0");
			giDtlList.add(giDtlBean);	
		}
		
		giHdrBean.setGIDtl(giDtlList);
			
			String draftNo = jdbcTemplate.queryForObject(DfInvoiceQueryUtil.getIDAutoIncrement, String.class);
			
			for(int i=0;i<giHdrBean.getGIDtl().size();i++) {
				BcAmt = BcAmt + giHdrBean.getGIDtl().get(i).getBcAmount();
				TcAmt = TcAmt + giHdrBean.getGIDtl().get(i).getTcAmount();
			}
			
			value = jdbcTemplate.update(DfInvoiceQueryUtil.addGIDraftHDR,
					new Object[] { draftNo,giHdrBean.getInvoiceDate(), 'N',giHdrBean.getCustomerName(),giHdrBean.getSubject(),giHdrBean.getCurrencyName(),giHdrBean.getExchangeRate(),
							giHdrBean.getVoyage(),giHdrBean.getServiceName(),giHdrBean.getUnit20(),giHdrBean.getUnit40(),BcAmt,TcAmt,userDetails.getUserId(),
							giHdrBean.getMloName(),giHdrBean.getVesselName(),giHdrBean.getPol(),giHdrBean.getPod(),giHdrBean.getCompanyCode(),giHdrBean.getQuotationNumber(),"N",giHdrBean.getType(),objBean.getOldAmount() });

			if (value > 0) {
				for(int i=0;i<giHdrBean.getGIDtl().size();i++) {
					jdbcTemplate.update(DfInvoiceQueryUtil.addGIDraftDTL,
							new Object[] { draftNo, slno++,giHdrBean.getGIDtl().get(i).getAccountHead(),giHdrBean.getGIDtl().get(i).getNarration(),giHdrBean.getGIDtl().get(i).getBcAmount()
									,giHdrBean.getGIDtl().get(i).getTcAmount(),giHdrBean.getGIDtl().get(i).getSubAccountCode(),giHdrBean.getGIDtl().get(i).getVoyageCode(),
									giHdrBean.getGIDtl().get(i).getSectorCode(),giHdrBean.getGIDtl().get(i).getVesselCode(),null,null});
				}
				
				//FileCopyThreadGIDraft(jdbcTemplate.queryForObject(SwapMasterQueryUtil.getJV,new Object[] {objBean.getExcessId()},String.class),draftNo);
				
				if(value>0) {
					rBean.setMessage("Saved sucessfully");
					rBean.setInvNo(draftNo);
					rBean.setSuccess(true);
				}else {
					rBean.setMessage("Error!..");
					rBean.setSuccess(false);
				}
				
			}
			
		}catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}
	
	private void FileCopyThreadGIDraft(String draftno, String sInvoice) {
		System.out.println("Thread");
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileList, new Object[] { draftno }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

			for (PurchaseInvoiceListBean objFileList : fileList) {

				String originalPath = ConfigurationProps.quotationFilesPath + "/" + draftno;
				String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + sInvoice;

				File checkfile1 = new File(DestinationPath);
				if (!checkfile1.exists())
					checkfile1.mkdir();

				int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
				System.out.println("fileCheck :" + fileCheck);

				if (fileCheck == 1) {
					File original = new File(originalPath + "/" + objFileList.getFilename());
					File destination = new File(DestinationPath + "/" + objFileList.getFilename());

					com.google.common.io.Files.copy(original, destination);
					jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { sInvoice, objFileList.getFilename(), DestinationPath });
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public SwapExcessReportResultBean getDataForApproval(String seaId) {
		// TODO Auto-generated method stub
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		List<SwapExcessReportBean> detList = new ArrayList<>();
		SwapExcessReportBean objBean = new SwapExcessReportBean();
		try {
			
			String headerQuery = "with swapList as ("
					+ " select sea_id,swap_dec,swap_customer as customer,case when sea.swap_related_to = 'MARSALINER' then get_payer_account(sg.gfs_mapped_payer) else get_payer_account(sd.non_gfs_mapped_payer) end as payer,"
					+ " swap_voyage as voyage, vm.vessel_code||'-'||vm.vessel_name as vessel,swap_sector as service,'' as pol, '' as pod,'' as fpod,"
					+ " 'Excess for'||' '|| swap_dec||'-'||swap_cycle as subject,  (select company_wise from voyage where voyage_id  = swap_voyage) as company , to_char(modified_amt_inv_dt,'dd/mm/yyyy') as invoiceDt,unit_20 as unit20, unit_40 as unit40 "
					+ " from swap_excess_amt sea "
					+ " left join vessel_master vm on vm.vessel_name = sea.swap_vessel "
					+ " left join swap_master_gfs_dtl sg on sg.swap_id = sea.swap_id and sg.gfs_to_partner = sea.swap_customer and sg.gfs_sector = sea.swap_sector and sg.gfs_cycle  = sea.swap_cycle "
					+ " left join swap_master_partner_dtl sd on sd.swap_id = sea.swap_id and sd.partner_to_gfs = sea.swap_customer  and sd.non_gfs_sector = sea.swap_sector and sd.non_gfs_cycle = sea.swap_cycle "
					+ " where sea_id = '"+seaId+"' "		
					+ ") "
					+ " select sea_id,swap_dec,customer,mm.acct_head_code||'-'||mm.mlo_name as customerName,payer,payer||'-'||pm.payer_name as payerName,pm.payer_curr_code as currency,unit20,unit40,"
					+ " voyage, vessel,service||'-'||sm.sector_name as service,pol,pod,fpod,subject,company||'-'||cm.short_name as company,invoiceDt "
					+ " from swapList sl "
					+ " left join mlo_master mm on mm.mlo_code = customer "
					+ " left join payer_master pm on pm.acct_head_code = payer "
					+ " left join sector_master sm on sm.sector_code = service "
					+ " left join company_master cm on cm.company_code = sl.company ";
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(headerQuery);
			
			for(Map row:rows) {
				objBean.setExcessId(row.get("sea_id").toString());
				objBean.setSwapDec(row.get("swap_dec").toString());
				objBean.setInvoiceDate(row.get("invoiceDt").toString());
				objBean.setCustomer(row.get("customer").toString());
				objBean.setCustomerName(row.get("customerName").toString());
				objBean.setPayer(row.get("payer").toString());
				objBean.setPayerName(row.get("payerName").toString());
				objBean.setCurrency(row.get("currency").toString());
				objBean.setUnit20(Integer.parseInt(row.get("unit20").toString()));
				objBean.setUnit40(Integer.parseInt(row.get("unit40").toString()));
				objBean.setVoyage(row.get("voyage").toString());
				objBean.setVessel(row.get("vessel").toString());
				objBean.setService(row.get("service").toString());
				objBean.setPol(row.get("pol").toString());
				objBean.setPod(row.get("pod").toString());
				objBean.setFpod(row.get("fpod").toString());
				objBean.setSubject(row.get("subject").toString());
				objBean.setCompanyCode(row.get("company").toString());			
			}
			
			String detailQuery = "SELECT '40000001 - VOYAGE FREIGHT' as accountHead, 'Excess for'||' '|| swap_dec||'-'||swap_cycle as narration, modified_amt as bcAmount, 0 as tcAmount,"
					+ " vm.vessel_code||'-'||swap_vessel as vesselCode,swap_voyage as voyageCode ,swap_sector||'-'||sm.sector_name as sectorCode,4000 as subGrpCode "
					+ " from swap_excess_amt "
					+ " left join vessel_master vm on vm.vessel_name = swap_vessel "
					+ " left join sector_master sm on sm.sector_code = swap_sector "
					+ " where sea_id = '"+seaId+"' ";
			
			List<Map<String, Object>> rowsdet = jdbcTemplate.queryForList(detailQuery);

			for (Map row : rowsdet) {
				SwapExcessReportBean objBeanDet = new SwapExcessReportBean();
				
				objBeanDet.setAccountHead(row.get("accountHead").toString());
				objBeanDet.setNarration(row.get("narration").toString());
				objBeanDet.setBcAmount(Double.parseDouble(row.get("bcAmount").toString()));
				objBeanDet.setTcAmount(Double.parseDouble(row.get("tcAmount").toString()));
				objBeanDet.setVesselCode(row.get("vesselCode").toString());
				objBeanDet.setVoyageCode(row.get("voyageCode").toString());
				objBeanDet.setServiceCode(row.get("sectorCode").toString());
				objBeanDet.setSubGrpCode(row.get("subGrpCode").toString());
				
				detList.add(objBeanDet);
			}
			
			objBean.setDetailList(detList);
			
			rBean.setSwapExcRepBean(objBean);
			rBean.setSuccess(true);			
			
		}catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@Override
	public void insertFiles(String swapDec, String filename, String filepath) {
		// TODO Auto-generated method stub
		try {
			jdbcTemplate.update(SwapMasterQueryUtil.INSERT_FILES, new Object[] { swapDec, filename, filepath });			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteFiles(String swapDec, String filename) {
		// TODO Auto-generated method stub
		try {
			jdbcTemplate.update(SwapMasterQueryUtil.Delete_FILES, new Object[] { swapDec, filename });	
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public String getcustomerId(String parslot) {
		// TODO Auto-generated method stub
		String mlo_code = "";
		try {
			mlo_code = jdbcTemplate.queryForObject(SwapMasterQueryUtil.get_Mlo_code, new Object[] { parslot },String.class);	
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return mlo_code;
	}

	@Override
	public SwapExcessReportResultBean getSearchList(SwapExcessReportBean objBean) {
		// TODO Auto-generated method stub
		SwapExcessReportResultBean rBean = new SwapExcessReportResultBean();
		List<SwapExcessReportBean> lBean = new ArrayList<>();
		String WhereCon = "";
		try {
			
			if (objBean.getSwapDec() != null && !objBean.getSwapDec().isEmpty()) {
				WhereCon += " and sea.swap_id = '"+ objBean.getSwapDec() +"' "; 
			}

			if (objBean.getCustomer() != null && !objBean.getCustomer().isEmpty()) {
				WhereCon += " and sea.swap_customer = '"+ objBean.getCustomer() +"' "; 
			}

			if (objBean.getFromdate() != null && !objBean.getFromdate().isEmpty()) {
				WhereCon += " and jh.journal_created_dt >= to_date('"+ objBean.getFromdate() +"','dd/mm/yyyy') "; 
			}

			if (objBean.getStatus() != null && !objBean.getStatus().isEmpty()) {
				if(!objBean.getStatus().equalsIgnoreCase("All")) {
				WhereCon += " and status = '"+ objBean.getStatus() +"' ";
				}
			}
			
			System.out.println(SwapMasterQueryUtil.getListForInvPendingExcessSwap + WhereCon + " order by sea.swap_id, swap_cycle, swap_voyage");
			
			lBean = jdbcTemplate.query(SwapMasterQueryUtil.getListForInvPendingExcessSwap + WhereCon + " order by sea.swap_id, swap_cycle, swap_voyage",new BeanPropertyRowMapper<>(SwapExcessReportBean.class));
			
			if(!lBean.isEmpty()) {
				rBean.setExcessList(lBean);
				rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
		}catch(Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@Override
	public List<SelectivityBean> getCustomerList() {
		// TODO Auto-generated method stub
		List<SelectivityBean> listSwap = new ArrayList<>();
		try {
			listSwap = jdbcTemplate.query(SwapDeclarationQueryUtilNew.getCustomerList, new BeanPropertyRowMapper(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listSwap;
	}


}
