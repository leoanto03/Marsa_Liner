package com.feedertech.finance.invoice.dfInvoice.copy;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.df.DFQueryutil;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.SelectivityBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteDetailBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.Quoteinv.QuoteinvQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.google.common.io.Files;

@Repository
public class DfInvoiceDAOImpl implements DfInvoiceDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DfInvoiceDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Value("${report.export.files.absolutePath}")
	private String exratePath;
	
	@Value("${file.upload.dfabsolutePath}")
	private String dfPath;
	
	@Override
	public List<DfInvoiceBean> getInvoiceGenerateList( String voyage) throws CustomException {
		try {
			
			String query="select   df_vessel as vesselId,df_voyage as voyage,mlo ,mloName,payer_id as payerCode ,get_payer_account(payer_id) actualPayer,"
					+ "payerName,payer_curr_code currency,quotation_no quotationNo, exrate exchangeRate,bc_amount as bcAmount,tc_amount tcAmount,"
					+ "accounthead accountHead,narration,df_start_pol as pol,sailing_dt as sailingDate,get_sector(df_voyage) sectorId "
					+ " from df_invoice_list_by_voyage  () order by quotation_no,payerName";
			
			List<DfInvoiceBean> lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(DfInvoiceBean.class));
			
			return lInvoiceBean;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}
	
	@Override
	public List<DfInvoiceBean> getExcessDFInvoiceGenerateList( ) throws CustomException {
		try {
			
			String query="select   df_vessel as vesselId,df_voyage as voyage,mlo ,mloName,payer_id as payerCode ,get_payer_account(payer_id) actualPayer,"
					+ "payerName,payer_curr_code currency,quotation_no quotationNo, exrate exchangeRate,bc_amount as bcAmount,tc_amount tcAmount,narration,df_start_pol as pol,sailing_dt as sailingDate,get_sector(df_voyage) sectorId "
					+ " from df_excess_invoice_list  () order by quotation_no,payerName";
			
			List<DfInvoiceBean> lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(DfInvoiceBean.class));
			
			return lInvoiceBean;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}
	
	@Override
	public List<DfInvoiceBean> gethapInvoiceGeneratelist( ) throws CustomException {
		try {
			
			String query="select 'false' as select,i.invoice_no as invoiceNo, i.invoice_dt as invoiceDt, i.voyage as voyage, get_customer_name(h.customer) as mlo, " + 
					"b.pol as pol, b.pod as pod, v.sector_id as sector, l.wo_no as workOrder, h.amttotal as totaAmt from " + 
					"singleinvoice_bl_dtl i inner join singleinvoice_hdr h on i.invoice_no = h.invoice_no " + 
					"inner join bill_of_lading_hdr b  on i.bl_no = b.bl_no  " + 
					"inner join loading_summary l on b.loading_no = l.loading_id " + 
					"inner join voyage v on l.voyage_id = v.voyage_id " + 
					"where v.sector_id in ('SPM', 'STS','EBS','ECS2','EMS','SPX','TES') and l.mlo= 'C00234' and i.invoice_no not in (select single_inv_no from group_invoice_mapping_gi) " + 
					"order by voyage, pol, l.wo_no ";
			
			List<DfInvoiceBean> lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(DfInvoiceBean.class));
			
			return lInvoiceBean;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}
	
	@Override
	public List<DfInvoiceBean> getmaerskInvoiceGeneratelist()  throws Exception{
		try {
			
			String query=" select 'false' as select,i.invoice_no as invoiceNo, i.invoice_dt as invoiceDt, i.voyage as voyage, get_customer_name(h.customer) as mlo,  "
					+ " b.pol as pol, b.pod as pod, v.sector_id as sector, l.wo_no as workOrder, h.amttotal as totaAmt,l.sailing_dt,h.quotation_no quotation_no,"
					+ " case when extract(day from l.sailing_dt) < 15 then  to_char(l.sailing_dt, 'Mon') || '-1' else  to_char(l.sailing_dt, 'Mon') || '-2'  end as period "
					+ " from  singleinvoice_bl_dtl i "
					+ " inner join singleinvoice_hdr h on i.invoice_no = h.invoice_no  "
					+ " inner join bill_of_lading_hdr b  on i.bl_no = b.bl_no   "
					+ " inner join loading_summary l on b.loading_no = l.loading_id  "
					+ " inner join voyage v on l.voyage_id = v.voyage_id  "
					+ " where v.sector_id in ('ECS 1', 'ECS 2') and l.mlo= 'C00042' and l.pol in ('EGPSD','EGPSE') and l.pod in ('EGPSD','EGPSE') "
					+ " and i.invoice_no not in (select single_inv_no from group_invoice_mapping_gi)  order by l.sailing_dt desc ";
			
			List<DfInvoiceBean> lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(DfInvoiceBean.class));
			
			return lInvoiceBean;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}
	
	@Override
	public List<DfInvoiceBean> gethapInvoiceGeneratelistSearch(DfInvoiceBean objbean) throws CustomException {
		try {
			String whereCon = " 1=1 and ";
			if (objbean.getVessel() != null && !objbean.getVessel().isEmpty() ) {
				whereCon = whereCon + "v.vessel_id='"+objbean.getVessel()+"' and ";
			}
			if (objbean.getVoyage() != null && !objbean.getVoyage().isEmpty() ) {
				whereCon = whereCon + "v.voyage_id='"+objbean.getVoyage()+"' and ";
			}
			if (objbean.getPol() != null && !objbean.getPol().isEmpty() ) {
			String pollist[] = objbean.getPol().split("-");
				whereCon = whereCon + "l.pol='"+pollist[1]+"' and ";
			}
			String query="select 'false' as select,i.invoice_no as invoiceNo, i.invoice_dt as invoiceDt, i.voyage as voyage, get_customer_name(h.customer) as mlo, " + 
					"b.pol as pol, b.pod as pod, v.sector_id as sector, l.wo_no as workOrder, h.amttotal as totaAmt from " + 
					"singleinvoice_bl_dtl i inner join singleinvoice_hdr h on i.invoice_no = h.invoice_no " + 
					"inner join bill_of_lading_hdr b  on i.bl_no = b.bl_no  " + 
					"inner join loading_summary l on b.loading_no = l.loading_id " + 
					"inner join voyage v on l.voyage_id = v.voyage_id " + 
					"where "+whereCon+" v.sector_id in ('SPM', 'STS','EBS','ECS 2','EMS','SPX','TES') and l.mlo= 'C00234' and i.invoice_no not in (select single_inv_no from group_invoice_mapping_gi) " + 
					"order by voyage, pol, l.wo_no ";
			
			List<DfInvoiceBean> lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(DfInvoiceBean.class));
			
			return lInvoiceBean;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}
	
	@Override
	public List<DfInvoiceBean> maershInvoiceGeneratelistsearch(DfInvoiceBean objbean) throws CustomException {
		try {
			String whereCon = " 1=1 and ";
			if (objbean.getVessel() != null && !objbean.getVessel().isEmpty() ) {
				whereCon = whereCon + "v.vessel_id='"+objbean.getVessel()+"' and ";
			}
			if (objbean.getVoyage() != null && !objbean.getVoyage().isEmpty() ) {
				whereCon = whereCon + "v.voyage_id='"+objbean.getVoyage()+"' and ";
			}
			if (objbean.getPol() != null && !objbean.getPol().isEmpty() ) {
			String pollist[] = objbean.getPol().split("-");
				whereCon = whereCon + "l.pol='"+pollist[1]+"' and ";
			}
			String query=" select 'false' as select,i.invoice_no as invoiceNo, i.invoice_dt as invoiceDt, i.voyage as voyage, get_customer_name(h.customer) as mlo,  "
					+ "	b.pol as pol, b.pod as pod, v.sector_id as sector, l.wo_no as workOrder, h.amttotal as totaAmt,l.sailing_dt,h.quotation_no quotation_no,"
					+ "	case when extract(day from l.sailing_dt) < 15 then  to_char(l.sailing_dt, 'Mon') || '-1' else  to_char(l.sailing_dt, 'Mon') || '-2'  end as period "
					+ "	from  singleinvoice_bl_dtl i "
					+ "	inner join singleinvoice_hdr h on i.invoice_no = h.invoice_no  "
					+ "	inner join bill_of_lading_hdr b  on i.bl_no = b.bl_no   "
					+ "	inner join loading_summary l on b.loading_no = l.loading_id  "
					+ "	inner join voyage v on l.voyage_id = v.voyage_id  "
					+ "	where "+whereCon+" v.sector_id in ('ECS 1', 'ECS 2') and l.mlo= 'C00042'  "
					+ "	and i.invoice_no not in (select single_inv_no from group_invoice_mapping_gi)  order by l.sailing_dt desc";
			
			List<DfInvoiceBean> lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(DfInvoiceBean.class));
			
			return lInvoiceBean;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List<GeneralInvoiceDetailBean> getExcessInvoiceDetail(String quotationNo) {
		List<GeneralInvoiceDetailBean> invDtlList = new ArrayList<>();
		try {
			invDtlList = jdbcTemplate.query(DfInvoiceQueryUtil.Excess_inv_Dtl, new Object[] { quotationNo },
					new BeanPropertyRowMapper<>(GeneralInvoiceDetailBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return invDtlList;
	}
	
	@Override
	public List<GeneralInvoiceDetailBean> getHapInvoice(String quotationNo,GeneralInvoiceBean giHdrBean) {
		List<GeneralInvoiceDetailBean> invDtlList = new ArrayList<>();
		try {
			
			String Payer = jdbcTemplate.queryForObject(DfInvoiceQueryUtil.getPayer, new Object[] { giHdrBean.getMloName() },String.class);
			
			
			String query = "select ROW_NUMBER() OVER (ORDER BY sur_no),sur_no as AccountHead," + 
					" subtitle as narration,usd as bcAmount, local as tcAmount,sur_id,invpol,invpod," + 
					" '' as subAccountCode from vw_invoice_qty_desc where invoice_no in ("+quotationNo+") order by invoice_no asc";
			
			List<Map<String,Object>> row = jdbcTemplate.queryForList(query);
			
			for(Map rows:row) {
				GeneralInvoiceDetailBean detlbean = new GeneralInvoiceDetailBean();
				
				detlbean.setNarration(rows.get("narration").toString());
				detlbean.setAccountHead(rows.get("AccountHead").toString());
//				detlbean.setPol(rows.get("pol").toString());
				detlbean.setBcAmount(Double.parseDouble(rows.get("bcAmount").toString()));
				detlbean.setTcAmount(Double.parseDouble(rows.get("tcAmount").toString()));
				findVatAccount(Payer, rows.get("sur_id").toString(), rows.get("invpol").toString(), rows.get("invpod").toString(), detlbean);
				
				invDtlList.add(detlbean);
			}		
		}catch(Exception e) {
			e.printStackTrace();
		}
		return invDtlList;
	}
	
	private void findVatAccount(String payer,String surCode,String pol,String pod,GeneralInvoiceDetailBean  bean){
		String clientType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CLIENT_TYPE,new Object[]{payer},String.class);
		
		String surNum = getSurchargeNumber(surCode);
		
		String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE,new Object[]{surNum},String.class);
		
		String serviceProvided = "";
		
	/*if("Y".equalsIgnoreCase(allInRate)){
		serviceType = "Freight Service";
	}*/
	
		if(pod.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") && 
				pol.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")){  //UAE PORTS check..
			
				serviceProvided = "domestic";
				
		}else{
			
			if("Freight Service".equalsIgnoreCase(serviceType.trim())){
				serviceProvided = "Both";
				
			}else {
				
				if(pod.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") || 
						pol.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"))  //UAE PORTS check..
					serviceProvided = "domestic";
				else
					serviceProvided = "international";
			}
		}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_TAX,
					new Object[] { serviceType,serviceProvided,clientType });
			for (Map row : rows) {
				if(row.get("tax_type") != null){
					bean.setVatType(row.get("tax_type").toString().trim());	
					bean.setVatPerc(row.get("tax_perc").toString().trim());
					bean.setVatAccount(row.get("tax_account_id").toString().trim());
				}
			}
	}
	
	private String getSurchargeNumber(String surchageid) {
		String surNum = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List sectorList = new ArrayList();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surNo, surchageid);

			for (Map<String, Object> row : rows) {
				surNum = row.get("sur_no").toString();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return surNum;
	}
	
	@Override
	public GeneralInvoiceBean getexno(String quotationNo,GeneralInvoiceResultBean giRsbean) {
		GeneralInvoiceBean invDtlList = new GeneralInvoiceBean();
		int Filescount=0;
		String exno="";
		try {
			exno = jdbcTemplate.queryForObject(DfInvoiceQueryUtil.GET_EXNO, new Object[] { quotationNo },String.class);
			
				
				//Filescount = jdbcTemplate.queryForObject(DfInvoiceQueryUtil.GET_Files_COUNT,new Object[]{exno}, Integer.class);

					 FileCopyThread(exno,giRsbean.getCode());
				
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return invDtlList;
	}
	
	private void FileCopyThread(String exnono, String sInvoice) {
		System.out.println("Thread");

		List<DfInvoiceBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(DfInvoiceQueryUtil.getFileList, new Object[] { exnono }, new BeanPropertyRowMapper<>(DfInvoiceBean.class));

			for (DfInvoiceBean objFileList : fileList) {
				
				String originalPath = exratePath+"Exrate/" +exnono;
				String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + sInvoice;

				File checkfile1 = new File(DestinationPath);
				if (!checkfile1.exists())
					checkfile1.mkdir();

				int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
				System.out.println("fileCheck :" + fileCheck);

				if (fileCheck == 1) {
					File original = new File(originalPath + "/" + objFileList.getFilename());
					File destination = new File(DestinationPath + "/" + objFileList.getFilename());
					// check if file exists.

					// copy file.
					Files.copy(original, destination);
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { sInvoice, objFileList.getFilename(), DestinationPath });
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public int checkFileExists(String originalPath,String  argv) throws IOException {
		int flag = 0;
		try {
			// Create an object of the File class
			// Replace the file path with path of the directory
			File directory = new File( originalPath);

			// store all names with same name
			// with/without extension
			String[] flist = directory.list();
			
			if (flist == null) {
				System.out.println("Empty directory.");
			} else {

				// Linear search in the array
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

	@Override
	public void updateWithInvNo(GeneralInvoiceResultBean giRsbean, GeneralInvoiceBean giHdrBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			jdbcTemplate.update(DfInvoiceQueryUtil.update_with_excess_inv,giRsbean.getCode(), giHdrBean.getQuotationNumber());
			jdbcTemplate.update(QuoteinvQueryUtil.insertQuoteandinv,new Object[] {giHdrBean.getQuotationNumber(),giRsbean.getCode(),userDetails.getUserId()});

		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Map<String, Object>> getHapInvoiceHdr(String invoiceNo) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> invDtlList = new ArrayList<>();
		try {
			String query="select sbl.vessel,sbl.voyage,sbl.bl_no as blno,v.sector_id as sector,h.agent,h.quotation_no as QuotationNumber, m.mlo_code as MloName, h.currency as CurrencyName, "
					+ "h.exchange_rate as ExchangeRate,h.total,bl.pol as pol,bl.pod as pod,bl.fpod as fpod from singleinvoice_hdr h left join singleinvoice_bl_dtl sbl on sbl.invoice_no = h.invoice_no "
					+ " left join mlo_master m on m.acct_head_code = h.customer left join bill_of_lading_hdr bl on bl.bl_no = sbl.bl_no  left join voyage v on v.voyage_id = sbl.voyage "
					+ " where h.invoice_no in ("+invoiceNo+")";
			
	        invDtlList = jdbcTemplate.queryForList(query);
	        
		}catch(Exception e) {
			e.printStackTrace();
		}
		return invDtlList;
	}

	@Override
	public void insertmapInvoice(GeneralInvoiceResultBean giRsbean, String invoiceNo) {
		// TODO Auto-generated method stub
		try {
			String [] invoiceList = invoiceNo.split(",");
			
			for(int i=0;i<invoiceList.length;i++) {
				jdbcTemplate.update(DfInvoiceQueryUtil.insertMapInv,new Object[] {giRsbean.getCode(),invoiceList[i].replaceAll("'", "")});
				}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void insertmapInvoiceNew(DebitNoteResultBean giRsbean, String invoiceNo) {
		// TODO Auto-generated method stub
		try {
			String [] invoiceList = invoiceNo.split(",");
			
			for(int i=0;i<invoiceList.length;i++) {
				jdbcTemplate.update(DfInvoiceQueryUtil.insertMapInv,new Object[] {giRsbean.getDebitNoteNumber(),invoiceList[i].replaceAll("'", "")});
				}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void insertCreditNote(GeneralInvoiceBean objGeneralInvoiceBean, String invoiceNo) {
		// TODO Auto-generated method stub
		String sCompanyCode = "", sLocnName = "";
		try {
			List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
					new Object[] { objGeneralInvoiceBean.getCompanyCode() });
			for (Map row : locnNameRows) {
				sLocnName = (String) row.get("LOCATION");
			}

			
			String [] invoiceList = invoiceNo.split(",");
			
			for(int i=0;i<invoiceList.length;i++) {
				String creditNoteNo = generateCreditNoteNumber_New(sLocnName, objGeneralInvoiceBean.getInvoiceDate());
				
				jdbcTemplate.update(DfInvoiceQueryUtil.insert_creditNote_hdr,new Object[] {creditNoteNo, objGeneralInvoiceBean.getCompanyCode(), invoiceList[i].replaceAll("'", "")});
				jdbcTemplate.update(DfInvoiceQueryUtil.insert_creditNote_dtl,new Object[] {creditNoteNo, invoiceList[i].replaceAll("'", "")});
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void insertMaerskInvoiceCreditNote(GeneralInvoiceBean objGeneralInvoiceBean, String invoiceNo) {
		
			// TODO Auto-generated method stub
			String sCompanyCode = "", sLocnName = "";
			try {
				UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
						new Object[] { objGeneralInvoiceBean.getCompanyCode() });
				for (Map row : locnNameRows) {
					sLocnName = (String) row.get("LOCATION");
				}

				
				String [] invoiceList = invoiceNo.split(",");
				
				for(int i=0;i<invoiceList.length;i++) {
					String creditNoteNo = generateCreditNoteNumber_New(sLocnName, objGeneralInvoiceBean.getInvoiceDate());
					
					jdbcTemplate.update(DfInvoiceQueryUtil.insert_creditNote_hdr_new,new Object[] {creditNoteNo, userDetail.getUserId(),objGeneralInvoiceBean.getCompanyCode(),invoiceList[i].replaceAll("'", "")});
					jdbcTemplate.update(DfInvoiceQueryUtil.insert_creditNote_dtl,new Object[] {creditNoteNo, invoiceList[i].replaceAll("'", "")});
				}
				
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
	
	@Override
	public void insertMaerskInvoiceCreditNoteNew(DebitNoteBean dnHdrBean, String invoiceNo) {
		
		// TODO Auto-generated method stub
		String sCompanyCode = "", sLocnName = "";
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
					new Object[] { dnHdrBean.getCompanyCode() });
			for (Map row : locnNameRows) {
				sLocnName = (String) row.get("LOCATION");
			}

			
			String [] invoiceList = invoiceNo.split(",");
			
			for(int i=0;i<invoiceList.length;i++) {
				String creditNoteNo = generateCreditNoteNumber_New(sLocnName, dnHdrBean.getDebitNoteDate());
				
				jdbcTemplate.update(DfInvoiceQueryUtil.insert_creditNote_hdr_new,new Object[] {creditNoteNo, userDetail.getUserId(),dnHdrBean.getCompanyCode(),invoiceList[i].replaceAll("'", "")});
				jdbcTemplate.update(DfInvoiceQueryUtil.insert_creditNote_dtl,new Object[] {creditNoteNo, invoiceList[i].replaceAll("'", "")});
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public String generateCreditNoteNumber_New(String sLocnName, String recDate) throws ParseException {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "", sCNStartingNo = "";
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = formatter.parse(recDate);
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String receiptDateyear = df.format(date);
		String receiptDate = receiptDateyear.substring(2);
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// String sCurrentYear =
			// String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				// sCurrentYear = sCurrentYear.substring(2);
				sCNYear = sLocnName + "CN" + receiptDate + "%";
				sCNLocn = sLocnName + "CN";
				sCNStartingNo = sLocnName + "CN" + receiptDate + "00001";

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.AUTO_GEN_CREDITNOTE_NO, new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("CREDITNOTE_NO");
				}
			} else {
				// sCurrentYear = sCurrentYear.substring(2);
				sCNYear = "MCN" + receiptDate + "%";
				sCNLocn = "MCN";
				sCNStartingNo = "MCN" + receiptDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.AUTO_GEN_CREDITNOTE_NO_DUBAI, new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("CREDITNOTE_NO");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Credit Note Number", e);
		}
		return creditNoteNoValue;
	}

	@Override
	public List<DfInvoiceBean> dfPendingInvoiceGeneratelist(DfInvoiceBean objBean) {
		List<DfInvoiceBean> lInvoiceBean = new ArrayList<>();
		try {
			
			String wherecon = "";
			
			if(objBean.getVessel() != null && !objBean.getVessel().isEmpty()) {
				wherecon = wherecon + " and vessel = '"+ objBean.getVessel() +"' ";
			}
			if(objBean.getVoyage() != null && !objBean.getVoyage().isEmpty()) {
				wherecon = wherecon + " and voyage = '"+ objBean.getVoyage() +"' ";
			}
			if(objBean.getCustomer() != null && !objBean.getCustomer().isEmpty()) {
				wherecon = wherecon + " and mlo = get_customer_account_code('"+ objBean.getCustomer() +"') ";
			}
			if(objBean.getStatus() != null && !objBean.getStatus().isEmpty()) {
				if(objBean.getStatus().equalsIgnoreCase("Pending")) {
				wherecon = wherecon + " and status in ('"+ objBean.getStatus() +"') ";
				} else if(objBean.getStatus().equalsIgnoreCase("Approved")) {
					wherecon = wherecon + " and status in ('"+ objBean.getStatus() +"') ";
				}else if(objBean.getStatus().equalsIgnoreCase("GI Draft")) {
					wherecon = wherecon + " and status in ('"+ objBean.getStatus() +"') ";
				}else {
					wherecon = wherecon + " and status in ('Pending','Approved','GI Draft') ";
				}

			}
			
//			String query="select vessel as vessel,voyage as voyage,get_cust_gen_code(customer) as mlo ,get_customer_account_name(customer) as customer,quotation quotationNo,"
//					+ " invoice invoiceNo,inv_amount as bcAmount,excessno,excessamt,status,type from df_inv_gen_list() where voyage is not null and dftype = '2' "
//					+ wherecon + " order by type,quotation ";
			String query ="";
			if(objBean.getStatus().equalsIgnoreCase("Approved")) {
				 query = "select * from (with a as ( "
						+ "	select vessel as vessel,voyage_code as voyage,customer as mlo ,get_customer_account_name(get_cust_code_account_head(customer)) as customer,to_char(min(ls.sailing_dt),'dd/mm/yyyy') sailingDate,quotation_no quotationNo,case when inv_status in ('Approved') then invoice_no else gen_draft_no end as invoiceNo,bc_amount as bcAmount,case when inv_status in ('Approved') then 'Approved' else 'GI Draft' end as status,'Draft' type,'' dfjvnumber,''dfreversejv,'' showType from gen_invoice_draft_hdr left join loading_summary ls on voyage_id = voyage_code where quotation_no in (select distinct quotation from df_inv_gen_list() where voyage is not null and dftype = '2') group by vessel,voyage_code,customer,quotation_no,inv_status,bc_amount,invoice_no,gen_draft_no	 "
						+ "	)	 "
						+ "	select vessel as vessel,voyage as voyage,get_cust_gen_code(customer) as mlo ,get_customer_account_name(customer) as customer,to_char(min(ls.sailing_dt),'dd/mm/yyyy') sailingDate,quotation quotationNo,invoice invoiceNo,coalesce(inv_amount,0) as bcAmount,df.status,type,dfjvnumber,dfreversejv,case when type in ('DF','Provision') then 'DF' else 'Excess' end as showType from df_inv_gen_list() df left join loading_summary ls on voyage_id = voyage where dftype = '2' and (quotation,voyage,dfjvnumber) not in (select quotationNo,voyage,dfjvnumber from a) group by vessel,voyage,customer,quotation,df.status,inv_amount,invoice,type,dfjvnumber,dfreversejv "
						+ "	union  "
						+ "	select * from a) b where voyage is not null and bcAmount>0 and dfjvnumber not like 'DJV%' "+ wherecon +" order by quotationno,sailingdate asc";
			}else if(objBean.getStatus().equalsIgnoreCase("Pending") || objBean.getStatus().equalsIgnoreCase("GI Draft")) {
				 query = "select * from (with a as ( "
						+ "	select vessel as vessel,voyage_code as voyage,customer as mlo ,get_customer_account_name(get_cust_code_account_head(customer)) as customer,to_char(min(ls.sailing_dt),'dd/mm/yyyy') sailingDate,quotation_no quotationNo,case when inv_status in ('Approved') then invoice_no else gen_draft_no end as invoiceNo,bc_amount as bcAmount,case when inv_status in ('Approved') then 'Approved' else 'GI Draft' end as status,'Draft' type,'' showType,'' dfjvnumber from gen_invoice_draft_hdr left join loading_summary ls on voyage_id = voyage_code where quotation_no in (select distinct quotation from df_inv_gen_list() where voyage is not null and dftype = '2') group by vessel,voyage_code,customer,quotation_no,inv_status,bc_amount,invoice_no,gen_draft_no	 "
						+ "	)	 "
						+ "	select vessel as vessel,voyage as voyage,get_cust_gen_code(customer) as mlo ,get_customer_account_name(customer) as customer,to_char(min(ls.sailing_dt),'dd/mm/yyyy') sailingDate,quotation quotationNo,invoice invoiceNo,coalesce(inv_amount,0) as bcAmount,df.status,type,case when type in ('DF','Provision') then 'DF' else 'Excess' end as showType,dfjvnumber from df_inv_gen_list_Pend() df left join loading_summary ls on voyage_id = voyage where dftype = '2' and (quotation,voyage,dfjvnumber) not in (select quotationNo,voyage,dfjvnumber from a) group by vessel,voyage,customer,quotation,df.status,inv_amount,invoice,type,dfjvnumber "
						+ "	union  "
						+ "	select * from a) b where voyage is not null and bcAmount>0 and dfjvnumber not like 'DJV%'  "+ wherecon +" order by quotationno,sailingdate asc";
			}else {
				 query = "select * from (with a as ( "
				 		+ " select vessel as vessel,voyage_code as voyage,customer as mlo ,get_customer_account_name(get_cust_code_account_head(customer)) as customer, "
				 		+ " to_char(min(ls.sailing_dt),'dd/mm/yyyy') sailingDate,quotation_no quotationNo,case when inv_status in ('Approved') then invoice_no else gen_draft_no end as invoiceNo, "
				 		+ " bc_amount as bcAmount,case when inv_status in ('Approved') then 'Approved' else 'GI Draft' end as status,'Draft' type,(select distinct coalesce(dfjvnumber,'') from df_inv_gen_list() where voyage is not null and dftype = '2' and invoice = invoice_no) dfjvnumber,(select distinct coalesce(dfreversejv,'') from df_inv_gen_list() where voyage is not null and dftype = '2' and invoice = invoice_no) dfreversejv,case when subject like '%Excess%' then 'Excess' else 'DF' end showType from gen_invoice_draft_hdr left join loading_summary ls on voyage_id = voyage_code where quotation_no in (select distinct quotation from df_inv_gen_list() where voyage is not null and dftype = '2') group by vessel,voyage_code,customer,quotation_no,inv_status,bc_amount,invoice_no,gen_draft_no) "
						+ " select vessel as vessel,voyage as voyage,get_cust_gen_code(customer) as mlo ,get_customer_account_name(customer) as customer,to_char(min(ls.sailing_dt),'dd/mm/yyyy') sailingDate,"
						+ " quotation quotationNo,invoice invoiceNo,coalesce(inv_amount,0) as bcAmount,df.status,type,dfjvnumber,dfreversejv,case when type in ('DF','Provision') then 'DF' else 'Excess' end as showType "
						+ " from df_inv_gen_list_Pend() df "
						+ " left join loading_summary ls on voyage_id = voyage where voyage is not null and dftype = '2' and (quotation,voyage,dfjvnumber) not in (select quotationNo,voyage,dfjvnumber from a) "
						+ " group by vessel,voyage,customer,quotation,df.status,inv_amount,invoice,type,dfjvnumber,dfreversejv	"
				 		+ " union  	select * from a) b where voyage is not null and bcAmount>0 and dfjvnumber not like 'DJV%'  "+ wherecon +" order by quotationno,sailingdate asc";
			}
			
			
			
			
			System.out.print(query);
			
			lInvoiceBean = jdbcTemplate.query(query, new Object[] {  }, new BeanPropertyRowMapper<>(DfInvoiceBean.class));
			
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);
		}

		return lInvoiceBean;
	}

	@Override
	public DfGIBean getdfviewList(String quotation, String qType, String voyage , String mlo) {
		// TODO Auto-generated method stub
		DfGIBean objBean = new DfGIBean();
		List<DfGIBean> objList = new ArrayList<>();
		List<Map<String,Object>> rowlist = null;
		List<Map<String,Object>> rowlistDet = null;
		try {
			
			if(qType.equalsIgnoreCase("DF")) {
				System.out.println(qType +" - "+ DfInvoiceQueryUtil.DF_LIST_HDR_DFQUOT);
				rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_DFQUOT, new Object[] { quotation });
				rowlistDet = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_DTL_DFQUOT, new Object[] { quotation });
			}else if (qType.equalsIgnoreCase("DF and Excess")) {
				System.out.println(qType +" - "+ DfInvoiceQueryUtil.DF_LIST_HDR_DFEXQUOT);
				rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_DFEXQUOT, new Object[] { quotation });
				rowlistDet = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_DTL_DFEXQUOT, new Object[] { quotation });			
			} else if(qType.equalsIgnoreCase("Excess")) {
				if(quotation.startsWith("DFP")) {
					System.out.println(qType +" DFP - "+ DfInvoiceQueryUtil.DF_LIST_HDR_Excess_master);
					rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_Excess_master, new Object[] { quotation,quotation,voyage,mlo });
					rowlistDet = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_DTL_Excess, new Object[] { quotation,quotation,voyage,mlo });
				}else {
				System.out.println(qType +" DF - "+ DfInvoiceQueryUtil.DF_LIST_HDR_Excess);
				rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_Excess, new Object[] { quotation,voyage,mlo });
				rowlistDet = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_DTL_Excess, new Object[] { quotation,voyage,mlo });
				}
			} else if(qType.equalsIgnoreCase("Provision")) {
				if(quotation.startsWith("DFP")) {
					System.out.println(qType +" DFP - "+ DfInvoiceQueryUtil.DF_LIST_HDR_DFPROV_master);
					rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_DFPROV_master, new Object[] { quotation,voyage,mlo });
					rowlistDet = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_DTL_DFPROV, new Object[] { quotation,voyage,mlo });
				}else {
				System.out.println(qType +" DF - "+ DfInvoiceQueryUtil.DF_LIST_HDR_DFPROV);
				rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_DFPROV, new Object[] { quotation,voyage,mlo });
				rowlistDet = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_DTL_DFPROV, new Object[] { quotation,voyage,mlo });
				}
			}
			
			for(Map row:rowlist) {
				objBean.setCompany(row.get("company").toString());
				objBean.setCompanyName(row.get("companyName").toString());
				objBean.setInvDate(row.get("invDate").toString());
				objBean.setQuotNo(row.get("quotNo").toString());
				objBean.setService(row.get("service").toString());
				objBean.setVessel(row.get("vessel").toString());
				objBean.setVesselName(row.get("vesselName").toString());
				objBean.setVoyage(row.get("voyage").toString());
				objBean.setSubject(row.get("subject").toString());
				objBean.setCustomer(row.get("customer").toString());
				objBean.setCustomerName(row.get("customerName").toString());
				if(!row.get("payer").toString().equals("-")) {
				objBean.setPayer(row.get("payer").toString());
				objBean.setPayerName(row.get("payerName").toString());
				objBean.setCurrency(row.get("currency").toString());
				objBean.setExRate(row.get("exRate").toString());
				}else {
					objBean.setPayer("");
					objBean.setPayerName("");
					objBean.setCurrency("");
					objBean.setExRate("");
				}
				objBean.setQuotType(qType);
			}
			
			for(Map row:rowlistDet) {
				DfGIBean Bean = new DfGIBean();
				Bean.setAccounthead(row.get("accounthead").toString());
				Bean.setAccountheadName(row.get("accountheadName").toString());
				Bean.setNarration(row.get("narration").toString());
				Bean.setBcAmount(Double.parseDouble(row.get("bcAmount").toString()));
				Bean.setTcAmount(Double.parseDouble(row.get("tcAmount").toString()));
				Bean.setVesselcode(row.get("vesselcode").toString());
				Bean.setVoyagecode(row.get("voyagecode").toString());
				Bean.setSectorcode(row.get("sectorcode").toString());
				
				objList.add(Bean);
			}
			
			objBean.setGIDtl(objList);	
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}

	@Override
	public List<Map<String, Object>> getJVDetails(String quotNo, String voyage, String mlo) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> rows = null;
		try {
			rows = jdbcTemplate.queryForList(DfInvoiceQueryUtil.getJVDet,new Object [] {quotNo,quotNo,voyage, mlo});
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	@Transactional
	public DfInvoiceResultBean reverseJV(JournalVoucherDTO jvBean,DfInvoiceResultBean rsBean) {
		String sReceiptStatus = "";
		String sMessage = "";
		DfInvoiceResultBean rBean = new DfInvoiceResultBean();
		try {
			List<Map<String, Object>> RowData = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_JV_STATUS, new Object[] { jvBean.getJvNumber() });
			for (Map<String, Object> row : RowData) {
				sReceiptStatus = (String) row.get("IS_REVERSED");
			}
			 
			 String approvate=jvBean.getDataOfIssue();
			 String invdate=String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 String [] apprdt=approvate.split("/");
			 String indat=invdate;
			 
			 String apdt=apprdt[2];
			 int invdt=Integer.parseInt(indat);
			 int aprrdt=Integer.parseInt(apdt);

			 if(invdt<aprrdt){
				 sMessage = "System will not allow to post future year of entry"+'\n'+approvate+". Please select current year's date to reverse.";
				 
			 }
			 
			 if(sMessage.equalsIgnoreCase("")){
			if ("N".equalsIgnoreCase(sReceiptStatus) || sReceiptStatus == null) {
				String newJournalNo = reverseJVVoucher(jvBean);
				jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_JVNO_JV_HDR, new Object[] { newJournalNo, jvBean.getJvNumber() });
				jdbcTemplate.update(DfInvoiceQueryUtil.UPDATE_JVNO, new Object[] {rsBean.getInvoiceNo(),rsBean.getInvAmount(),rsBean.getInvDate(),newJournalNo,rsBean.getQuotno(),rsBean.getQuotno(),jvBean.getJvNumber() });
				sMessage = "JV reversed sucessfully";
				rBean.setJvnumber(newJournalNo);
				rBean.setMessage(sMessage);
			} else {
				sMessage = "JV is already reversed !..";
				rBean.setMessage(sMessage);
			}
			 }
			 
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return rBean;
	}

	private String reverseJVVoucher(JournalVoucherDTO jvBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String journalNumber = "";
		try {
			JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_ON_EDIT, new Object[] { jvBean.getJvNumber() },
					new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

			List<JournalVoucherBean> lDtlList = new ArrayList<>();

			lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_EDIT, new Object[] { jvBean.getJvNumber() }, new BeanPropertyRowMapper<>(
					JournalVoucherBean.class));

			journalNumber = generateJournalNumber_New(lDtlList.get(0).getCompanyCode(), jvBean.getDataOfIssue());
			String sRefNo = getRefernceNo(lDtlList.get(0).getCompanyCode(), journalNumber);
			objJournalVoucher.setRefNo(sRefNo);
			jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, jvBean.getDataOfIssue(),
					objJournalVoucher.getNarration()+"_REVERSE FOR " + jvBean.getJvNumber(), "M001", objJournalVoucher.getCompany(), sRefNo,userId });

			int iJvDtlCount = 1;
			
			if(jvBean.getJvNumber().contains("JVT")){
			for (JournalVoucherBean objJournalVoucherBean : lDtlList) {
				jdbcTemplate
						.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
										-objJournalVoucherBean.getTcDebitAmount(), -objJournalVoucherBean.getTcCreditAmount(),objJournalVoucherBean.getNarration(),
										objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(),
										objJournalVoucherBean.getSectorCode(), objJournalVoucherBean.getAccountCode().substring(0, 4), -objJournalVoucherBean.getBcDebitAmount(),
										-objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
										objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
										objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
										objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(),
										objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(),
										objJournalVoucher.getRefNo(), objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType() });

				iJvDtlCount++;
			}
			}else{
				for (JournalVoucherBean objJournalVoucherBean : lDtlList) {
					jdbcTemplate
							.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
									new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
											-objJournalVoucherBean.getTcDebitAmount(), -objJournalVoucherBean.getTcCreditAmount(),objJournalVoucher.getNarration()+"_REVERSE FOR " + jvBean.getJvNumber(),
											objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(),
											objJournalVoucherBean.getSectorCode(), objJournalVoucherBean.getAccountCode().substring(0, 4), -objJournalVoucherBean.getBcDebitAmount(),
											-objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
											objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
											objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
											objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(),
											objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(),
											objJournalVoucher.getRefNo(), objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType() });

					iJvDtlCount++;
				}	
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return journalNumber;
	}

	private String getRefernceNo(String sCompanyCode, String journalNumber) {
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

	private String generateJournalNumber_New(String companyCode, String receiptDate) throws ParseException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { companyCode });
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
			e.printStackTrace();
		}
		return journalNo;
	}

	@Override
	public DfInvoiceResultBean saveGIDFDraft(GeneralInvoiceBean giHdrBean) {
		// TODO Auto-generated method stub
		DfInvoiceResultBean rBean = new DfInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int value = 0;
		double BcAmt = 0;
		double TcAmt = 0;
		int slno = 1;
		try {
			
			String draftNo = jdbcTemplate.queryForObject(DfInvoiceQueryUtil.getIDAutoIncrement, String.class);
			
			for(int i=0;i<giHdrBean.getGIDtl().size();i++) {
				BcAmt = BcAmt + giHdrBean.getGIDtl().get(i).getBcAmount();
				TcAmt = TcAmt + giHdrBean.getGIDtl().get(i).getTcAmount();
			}
			
			value = jdbcTemplate.update(DfInvoiceQueryUtil.addGIDraftHDR,
					new Object[] { draftNo,giHdrBean.getInvoiceDate(), 'N',giHdrBean.getCustomerName(),giHdrBean.getSubject(),giHdrBean.getCurrencyName(),giHdrBean.getExchangeRate(),
							giHdrBean.getVoyage(),giHdrBean.getServiceName(),giHdrBean.getUnit20(),giHdrBean.getUnit40(),BcAmt,TcAmt,userDetails.getUserId(),
							giHdrBean.getMloName(),giHdrBean.getVesselName(),giHdrBean.getPol(),giHdrBean.getPod(),giHdrBean.getCompanyCode(),giHdrBean.getQuotationNumber(),"Y",giHdrBean.getType(),giHdrBean.getProvisionAmt() });

			if (value > 0) {
				for(int i=0;i<giHdrBean.getGIDtl().size();i++) {
					jdbcTemplate.update(DfInvoiceQueryUtil.addGIDraftDTL,
							new Object[] { draftNo, slno++,giHdrBean.getGIDtl().get(i).getAccountHead(),giHdrBean.getGIDtl().get(i).getNarration(),giHdrBean.getGIDtl().get(i).getBcAmount()
									,giHdrBean.getGIDtl().get(i).getTcAmount(),giHdrBean.getGIDtl().get(i).getSubAccountCode(),giHdrBean.getGIDtl().get(i).getVoyageCode(),
									giHdrBean.getGIDtl().get(i).getSectorCode(),giHdrBean.getGIDtl().get(i).getVesselCode(),null,null});
				}
				
				FileCopyThreadGIDraft(giHdrBean.getVoyage(),draftNo);
				
				if(value>0) {
					rBean.setMessage("Saved sucessfully");
					rBean.setInvoiceNo(draftNo);
					rBean.setInvAmount(BcAmt);
					rBean.setInvDate(giHdrBean.getInvoiceDate());
					rBean.setQuotno(giHdrBean.getQuotationNumber());
				}else {
					rBean.setMessage("Error!..");
				}
				
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	private void FileCopyThreadGIDraft(String voyage, String sInvoice) {
		System.out.println("Thread");
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(DFQueryutil.getFileList, new Object[] { voyage }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

			for (PurchaseInvoiceListBean objFileList : fileList) {

				String originalPath = dfPath + "/" + voyage;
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
	public boolean checkDFInvoiced(String quotationNo) {
		boolean checkDFInvoiced = true;
		try {
			Boolean dfCheck = jdbcTemplate.queryForObject(DfInvoiceQueryUtil.IS_DF_Invoiced,new Object[]{quotationNo}, Boolean.class);
			checkDFInvoiced = dfCheck;
		}catch(Exception e){
			checkDFInvoiced = true;
			e.printStackTrace();
		}
		return checkDFInvoiced;
	}

	@Override
	public List<DfInvoiceBean> dfPendingInvoiceGenerateNewlist() {
		List<DfInvoiceBean> lInvoiceBean = new ArrayList<>();
		try {
			
//			String query="select vessel as vessel,voyage as voyage,get_cust_gen_code(customer) as mlo ,get_customer_account_name(customer) as customer,quotation quotationNo,"
//					+ " invoice invoiceNo,inv_amount as bcAmount,excessno,excessamt,status,type from df_inv_gen_list() where voyage is not null and status in ('Pending') "
//					+ " and inv_amount > 0 and dftype = '2' order by type,quotation ";
			
			String query = "select * from (with a as ( select vessel as vessel,voyage_code as voyage,customer as mlo ,get_customer_account_name(get_cust_code_account_head(customer)) as customer,"
					+ " to_char(min(ls.sailing_dt),'dd/mm/yyyy') sailingDate,quotation_no quotationNo,case when inv_status in ('Approved') then invoice_no else gen_draft_no end as invoiceNo,"
					+ " bc_amount as bcAmount,case when inv_status in ('Approved') then 'Approved' else 'GI Draft' end as status,'GI Draft' type,'' showType "
					+ " from gen_invoice_draft_hdr left join loading_summary ls on voyage_id = voyage_code where quotation_no in (select distinct quotation from df_inv_gen_list() where voyage is not null and inv_status in ('Pending') and inv_amount > 0 and dftype = '2')"
					+ " group by vessel,voyage_code,customer,quotation_no,inv_status,bc_amount,invoice_no,gen_draft_no ) "
					+ " select vessel as vessel,voyage as voyage,get_cust_gen_code(customer) as mlo ,get_customer_account_name(customer) as customer,"
					+ " to_char(min(ls.sailing_dt),'dd/mm/yyyy') sailingDate,quotation quotationNo,invoice invoiceNo,inv_amount as bcAmount,df.status,type,"
					+ " case when type in ('DF','Provision') then 'DF' else 'Excess' end as showType "
					+ " from df_inv_gen_list_Pend() df "
					+ " left join loading_summary ls on voyage_id = voyage where voyage is not null and df.status in ('Pending') and inv_amount > 0 and dftype = '2' "
					+ " and quotation not in (select distinct quotationNo from a) group by vessel,voyage,customer,quotation,df.status,inv_amount,invoice,type union select * from a )"
					+ " b where quotationno not in ('DF1017','DF1018') and invoiceNo not like 'DJV%' order by voyage,customer asc";
			
		lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(DfInvoiceBean.class));
			
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return lInvoiceBean;
	}

	@Override
	public List<Map<String, Object>> getJVPROVDetails(String quotNo, String voyage, String mlo) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> rows = null;
		try {
			rows = jdbcTemplate.queryForList(DfInvoiceQueryUtil.getJVProvDet,new Object [] {quotNo,voyage,mlo,mlo});
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	@Transactional
	public DfInvoiceResultBean reverseJVProv(JournalVoucherDTO jvBean, DfInvoiceResultBean rsBean) {
		String sReceiptStatus = "";
		String sMessage = "";
		DfInvoiceResultBean rBean = new DfInvoiceResultBean();
		try {
			List<Map<String, Object>> RowData = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_JV_STATUS, new Object[] { jvBean.getJvNumber() });
			for (Map<String, Object> row : RowData) {
				sReceiptStatus = (String) row.get("IS_REVERSED");
			}
			 
			 String approvate=jvBean.getDataOfIssue();
			 String invdate=String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 String [] apprdt=approvate.split("/");
			 String indat=invdate;
			 
			 String apdt=apprdt[2];
			 int invdt=Integer.parseInt(indat);
			 int aprrdt=Integer.parseInt(apdt);

			 if(invdt<aprrdt){
				 sMessage = "System will not allow to post future year of entry"+'\n'+approvate+". Please select current year's date to reverse.";
				 
			 }
			 
			 if(sMessage.equalsIgnoreCase("")){
			if ("N".equalsIgnoreCase(sReceiptStatus) || sReceiptStatus == null) {
				String newJournalNo = reverseJVVoucher(jvBean);
				jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_JVNO_JV_HDR, new Object[] { newJournalNo, jvBean.getJvNumber() });
				jdbcTemplate.update(DfInvoiceQueryUtil.UPDATE_JVNO_PROV, new Object[] {rsBean.getInvoiceNo(),rsBean.getInvAmount(),rsBean.getInvDate(),newJournalNo,rsBean.getQuotno(),jvBean.getJvNumber() });
				sMessage = "JV reversed sucessfully";
				rBean.setJvnumber(newJournalNo);
				rBean.setMessage(sMessage);
			} else {
				sMessage = "JV is already reversed !..";
				rBean.setMessage(sMessage);
			}
			 }
			 
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return rBean;
	}

	@Override
	public void updateExInv(String quotNo, DfInvoiceResultBean rsBean) {
		// TODO Auto-generated method stub
		DfInvoiceResultBean rbean = new DfInvoiceResultBean();
		try {
			jdbcTemplate.update(DfInvoiceQueryUtil.updateExInv,rsBean.getInvoiceNo(),quotNo);
			rsBean.setSuccess(true);
						
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean checkPayer(String actualPayer) {
		// TODO Auto-generated method stub
		boolean flag = false;
		String checkFlag = "";
		try {
			checkFlag = jdbcTemplate.queryForObject(DfInvoiceQueryUtil.getPayerStatus, new Object[] {actualPayer},String.class);
			
			if(checkFlag.equalsIgnoreCase("N")) {
				flag = false;				
			}else {
				flag = true;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public List<PurchaseInvoiceListBean> getFiles(String draftno) {
		// TODO Auto-generated method stub
		List<PurchaseInvoiceListBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileList, new Object[] { draftno }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public void insertFiles(String sInvoice, String filename, String destinationPath) {
		// TODO Auto-generated method stub
		try {
			jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { sInvoice, filename, destinationPath });
		}catch(Exception e){
			e.printStackTrace();
		}
	}

	@Override
	public DfGIBean getdfviewListConsolidated(List<DfGIBean> invList) {
		// TODO Auto-generated method stub
		DfGIBean objBean = new DfGIBean();
		List<DfGIBean> objList = new ArrayList<>();
		List<Map<String,Object>> rowlist = null;
		List<Map<String,Object>> rowlistDet = null;
		try {
			
			rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_CONSOLIDATED, new Object[] { invList.get(0).getQuotNo(),invList.get(0).getQuotNo() });
			
			for(Map row:rowlist) {
				objBean.setCompany("C0001");
				objBean.setCompanyName("C0001 - MARSALINER-DXB");
				objBean.setSubject(row.get("subject").toString());
				objBean.setCustomer(row.get("customer").toString());
				objBean.setCustomerName(row.get("customerName").toString());
				if(!row.get("payer").toString().equals("-")) {
				objBean.setPayer(row.get("payer").toString());
				objBean.setPayerName(row.get("payerName").toString());
				objBean.setCurrency(row.get("currency").toString());
				objBean.setExRate(row.get("exRate").toString());
				}else {
					objBean.setPayer("");
					objBean.setPayerName("");
					objBean.setCurrency("");
					objBean.setExRate("");
				}
				
				DateFormat dateFormat1 = new SimpleDateFormat("dd-MM-yyyy");
				Date date = dateFormat1.parse(row.get("invDate").toString());

				DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				String currentdate = dateFormat.format(date);
				
				objBean.setInvDate(currentdate);
			}
			
			for(int i=0;i<invList.size();i++) {
				
				String qType = invList.get(i).getQuotType();
				String quotation = invList.get(i).getQuotNo();
				String voyage = invList.get(i).getVoyage();
			
			if(qType.equalsIgnoreCase("DF")) {
//				System.out.println(qType +" - "+ DfInvoiceQueryUtil.DF_LIST_HDR_DFQUOT);
				//rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_DFQUOT, new Object[] { quotation });
				rowlistDet = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_DTL_DFQUOT, new Object[] { quotation });
			}else if (qType.equalsIgnoreCase("DF and Excess")) {
//				System.out.println(qType +" - "+ DfInvoiceQueryUtil.DF_LIST_HDR_DFEXQUOT);
				//rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_DFEXQUOT, new Object[] { quotation });
				rowlistDet = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_DTL_DFEXQUOT, new Object[] { quotation });			
			} else if(qType.equalsIgnoreCase("Excess")) {
				if(quotation.startsWith("DFP")) {
//					System.out.println(qType +" DFP - "+ DfInvoiceQueryUtil.DF_LIST_HDR_Excess_master);
					//rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_Excess_master, new Object[] { quotation,voyage });
					rowlistDet = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_DTL_Excess, new Object[] { quotation,voyage });
				}else {
//				System.out.println(qType +" DF - "+ DfInvoiceQueryUtil.DF_LIST_HDR_Excess);
				//rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_Excess, new Object[] { quotation,voyage });
				rowlistDet = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_DTL_Excess, new Object[] { quotation,voyage });
				}
			} else if(qType.equalsIgnoreCase("Provision")) {
				if(quotation.startsWith("DFP")) {
//					System.out.println(qType +" DFP - "+ DfInvoiceQueryUtil.DF_LIST_HDR_DFPROV_master);
				//	rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_DFPROV_master, new Object[] { quotation,voyage });
					rowlistDet = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_DTL_DFPROV, new Object[] { quotation,voyage,invList.get(i).getCustomer() });
				}else {
//				System.out.println(qType +" DF - "+ DfInvoiceQueryUtil.DF_LIST_HDR_DFPROV);
				//rowlist = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_HDR_DFPROV, new Object[] { quotation,voyage });
				rowlistDet = jdbcTemplate.queryForList(DfInvoiceQueryUtil.DF_LIST_DTL_DFPROV, new Object[] { quotation,voyage,invList.get(i).getCustomer() });
				}
			}
			
			for(Map row:rowlistDet) {
				DfGIBean Bean = new DfGIBean();
				Bean.setAccounthead(row.get("accounthead").toString());
				Bean.setAccountheadName(row.get("accountheadName").toString());
				Bean.setNarration(row.get("narration").toString());
				Bean.setBcAmount(Double.parseDouble(row.get("bcAmount").toString()));
				Bean.setTcAmount(Double.parseDouble(row.get("tcAmount").toString()));
				Bean.setVesselcode(row.get("vesselcode").toString());
				Bean.setVoyagecode(row.get("voyagecode").toString());
				Bean.setSectorcode(row.get("sectorcode").toString());
				
				objList.add(Bean);
			}
			}
			
			objBean.setGIDtl(objList);	
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}

	@Override
	public List<SelectivityBean> getPayerList(String customer) {
		// TODO Auto-generated method stub
		List<SelectivityBean> listnew = new ArrayList<>();
		List<Map<String,Object>> rows = null;
		try {
			rows = jdbcTemplate.queryForList(DfInvoiceQueryUtil.get_payer,customer);
			
			for(Map row:rows) {
				SelectivityBean sbean = new SelectivityBean();
				
				sbean.setId(row.get("id").toString());
				sbean.setText(row.get("text").toString());
				
				listnew.add(sbean);
			}
			
		}catch( Exception e) {
			e.printStackTrace();
		}
		return listnew;
	}

	@Override
	public void updateConsolQuotin_GI(String consol_quot, DfInvoiceResultBean rsBean) {
		// TODO Auto-generated method stub
		try {
			jdbcTemplate.update(DfInvoiceQueryUtil.update_consol_quot_in_GI,consol_quot,rsBean.getInvoiceNo());						
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Map<String, Object>> getMaerskInvoiceHdr(String invoiceNo) {

		List<Map<String, Object>> invDtlList = new ArrayList<>();
		try {

			String query="select sbl.bl_no as blno,v.sector_id as sector,h.agent,h.quotation_no as QuotationNumber, m.mlo_code as MloName, h.currency as CurrencyName, "
					+ "h.exchange_rate as ExchangeRate,h.total,bl.pol as pol,bl.pod as pod,bl.fpod as fpod from singleinvoice_hdr h left join singleinvoice_bl_dtl sbl on sbl.invoice_no = h.invoice_no "
					+ " left join mlo_master m on m.acct_head_code = h.customer left join bill_of_lading_hdr bl on bl.bl_no = sbl.bl_no  left join voyage v on v.voyage_id = sbl.voyage "
					+ " where h.invoice_no in ("+invoiceNo+")";
			
			invDtlList = jdbcTemplate.queryForList(query);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invDtlList;

	}

	@Override
	public List<GeneralInvoiceDetailBean> getMaersk(String quotationNo, GeneralInvoiceBean giHdrBean) {

		List<GeneralInvoiceDetailBean> invDtlList = new ArrayList<>();
		try {
			
			String Payer = jdbcTemplate.queryForObject(DfInvoiceQueryUtil.getPayer, new Object[] { giHdrBean.getMloName() },String.class);
			
			
			String query = "select ROW_NUMBER() OVER (ORDER BY sur_no),sur_no as AccountHead," + 
					" subtitle as narration,usd as bcAmount, local as tcAmount,sur_id,invpol,invpod,sbl.voyage,sbl.vessel,v.sector_id sectorid," + 
					" '' as subAccountCode from vw_invoice_qty_desc "
					+ " left join singleinvoice_bl_dtl sbl on sbl.invoice_no=vw_invoice_qty_desc.invoice_no  "
					+ " left join voyage v on v.voyage_id =sbl.voyage  "
					+ " where vw_invoice_qty_desc.invoice_no in ("+quotationNo+") order by vw_invoice_qty_desc.invoice_no asc";

			List<Map<String, Object>> row = jdbcTemplate.queryForList(query);

			for (Map rows : row) {
				GeneralInvoiceDetailBean detlbean = new GeneralInvoiceDetailBean();

				detlbean.setNarration(rows.get("narration").toString());
				detlbean.setAccountHead(rows.get("AccountHead").toString());
				detlbean.setSubAccountCode("");
				detlbean.setVoyageCode(rows.get("voyage").toString());
				detlbean.setVesselCode(rows.get("vessel").toString());
				detlbean.setSectorCode(rows.get("sectorid").toString());
				detlbean.setPortCode(rows.get("invpol").toString());
				detlbean.setBcAmount(Double.parseDouble(rows.get("bcAmount").toString()));
				detlbean.setTcAmount(Double.parseDouble(rows.get("tcAmount").toString()));
				findVatAccount(Payer, rows.get("sur_id").toString(), rows.get("invpol").toString(),rows.get("invpod").toString(), detlbean);

				invDtlList.add(detlbean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invDtlList;

	}

	@Override
	public List<DebitNoteDetailBean> getMaerskDNdtl(String invoiceNo, DebitNoteBean dnHdrBean) {

		List<DebitNoteDetailBean> invDtlList = new ArrayList<>();
		try {
			
			String Payer = jdbcTemplate.queryForObject(DfInvoiceQueryUtil.getPayer, new Object[] { dnHdrBean.getAcctHeadName() },String.class);
			
			
			String query = "select ROW_NUMBER() OVER (ORDER BY sur_no),sur_no as AccountHead," + 
					" subtitle as narration,usd as bcAmount, local as tcAmount,sur_id,invpol,invpod,sbl.voyage,sbl.vessel,v.sector_id sectorid," + 
					" '' as subAccountCode from vw_invoice_qty_desc "
					+ " left join singleinvoice_bl_dtl sbl on sbl.invoice_no=vw_invoice_qty_desc.invoice_no  "
					+ " left join voyage v on v.voyage_id =sbl.voyage  "
					+ " where vw_invoice_qty_desc.invoice_no in ("+invoiceNo+") order by vw_invoice_qty_desc.invoice_no asc";

			List<Map<String, Object>> row = jdbcTemplate.queryForList(query);

			for (Map rows : row) {
				DebitNoteDetailBean detlbean = new DebitNoteDetailBean();

				detlbean.setDtlNarration(rows.get("narration").toString());
				detlbean.setDrdtlAccountHead(rows.get("AccountHead").toString());
				detlbean.setVoyageCode(rows.get("voyage").toString());
				detlbean.setVesselCode(rows.get("vessel").toString());
				detlbean.setSectorCode(rows.get("sectorid").toString());
				detlbean.setBcAmount(Double.parseDouble(rows.get("bcAmount").toString()));
				detlbean.setTcAmount(Double.parseDouble(rows.get("tcAmount").toString()));
				findVatAccount(Payer, rows.get("sur_id").toString(), rows.get("invpol").toString(),rows.get("invpod").toString(), detlbean);

				invDtlList.add(detlbean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invDtlList;

	}

	private void findVatAccount(String payer,String surCode,String pol,String pod,DebitNoteDetailBean bean) {
		String clientType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CLIENT_TYPE,new Object[]{payer},String.class);
		
		String surNum = getSurchargeNumber(surCode);
		
		String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE,new Object[]{surNum},String.class);
		
		String serviceProvided = "";
		
	/*if("Y".equalsIgnoreCase(allInRate)){
		serviceType = "Freight Service";
	}*/
	
		if(pod.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") && 
				pol.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")){  //UAE PORTS check..
			
				serviceProvided = "domestic";
				
		}else{
			
			if("Freight Service".equalsIgnoreCase(serviceType.trim())){
				serviceProvided = "Both";
				
			}else {
				
				if(pod.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") || 
						pol.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"))  //UAE PORTS check..
					serviceProvided = "domestic";
				else
					serviceProvided = "international";
			}
		}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_TAX,
					new Object[] { serviceType,serviceProvided,clientType });
			for (Map row : rows) {
				if(row.get("tax_type") != null){
				//	bean.setVatType(row.get("tax_type").toString().trim());	
				//	bean.setVatPerc(row.get("tax_perc").toString().trim());
					bean.setVatAccount(row.get("tax_account_id").toString().trim());
				}
			}
	}

	
}