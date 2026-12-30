package com.feedertech.finance.invoice.dfInvoice.copy;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.set.SynchronizedSet;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDao;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;
import com.feedertech.finance.invoice.invoicegenerate.SelectivityBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteDAO;
import com.feedertech.finance.transaction.debitnote.DebitNoteResultBean;
import com.feedertech.master.user.UserDetail;

@Service
public class DfInvoiceServiceImpl implements DfInvoiceService {

	@Autowired
	DfInvoiceDAO invoicedao;

	@Autowired
	GeneralInvoiceDao objGeneralInvoiceDao;
	
	@Autowired
	DebitNoteDAO objDebitNoteDAO;
	
	@Value("${file.upload.dfabsolutePath}")
	private String dfPath;

	@Override
	public List<DfInvoiceBean> getInvoiceGenerateList(String voyage) throws Exception {
		return invoicedao.getInvoiceGenerateList(voyage);
	}

	@Override
	@Transactional
	public synchronized DfInvoiceResultBean saveInvoice(List<DfInvoiceBean> invList) {
		DfInvoiceResultBean rsBean = new DfInvoiceResultBean();
		rsBean.setSuccess(false);
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			String currentdate = dateFormat.format(new Date());
			for (int i = 0; i < invList.size(); i++) {
				if (invList.get(i).getCheck() == true && invList.get(i).getBcAmount() > 0) {
					GeneralInvoiceBean giHdrBean = new GeneralInvoiceBean();
					giHdrBean.setBlRelated("False");
					giHdrBean.setDfRelated("True");
					giHdrBean.setInvoiceDate(currentdate);
					giHdrBean.setQuotationNumber(invList.get(i).getQuotationNo());
					giHdrBean.setCustomerName(invList.get(i).getMlo());
					giHdrBean.setSubject("DF");
					giHdrBean.setCurrencyName(invList.get(i).getCurrency());
					giHdrBean.setExchangeRate(invList.get(i).getExchangeRate() + "");
					giHdrBean.setVoyage(invList.get(i).getVoyage());
					giHdrBean.setServiceName(invList.get(i).getSectorId());
					giHdrBean.setMloName(invList.get(i).getActualPayer());
					giHdrBean.setVesselName(invList.get(i).getVesselid());
					giHdrBean.setPol(invList.get(i).getPol());
					giHdrBean.setPod(invList.get(i).getPod());
					giHdrBean.setFpod(invList.get(i).getPod());
					giHdrBean.setUnit20(0);
					giHdrBean.setUnit40(0);
					if ((invList.get(i).getSectorId() != null && invList.get(i).getSectorId().equals("CSC"))) {
						giHdrBean.setCompanyCode("C0028");
					} else {
						giHdrBean.setCompanyCode("C0001");
					}
					giHdrBean.setBl(invList.get(i).getBlno());
					giHdrBean.setDfbl(invList.get(i).getBlno());
					// List<DfInvoiceBean> dtlList =
					// invoicedao.getDFDetails(invList.get(i));
					List<GeneralInvoiceDetailBean> giDtlList = new ArrayList<>();
					// for( DfInvoiceBean obj :dtlList ){
					DfInvoiceBean obj = invList.get(i);
					GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
					giDtlBean.setAccountHead(obj.getAccountHead());
					giDtlBean.setNarration(obj.getNarration());
					giDtlBean.setBcAmount(obj.getBcAmount());
					giDtlBean.setTcAmount(obj.getTcAmount());
					giDtlBean.setSubAccountCode("");
					giDtlBean.setVoyageCode(invList.get(i).getVoyage());
					giDtlBean.setSectorCode(invList.get(i).getSectorId());
					giDtlBean.setVesselCode(invList.get(i).getVessel());
					giDtlBean.setVatType("ZR");
					giDtlBean.setVatPerc("0");
					giDtlBean.setVatAccount("20020024");
					// giDtlBean =
					// invoicedao.findVatAccount(invList.get(i).getPayerCode() ,
					// obj.getAccountHead() ,
					// invList.get(i).getPol(),invList.get(i).getPod(),
					// giDtlBean);
					giDtlList.add(giDtlBean);
					// }

					giHdrBean.setGIDtl(giDtlList);
					if (!invoicedao.checkDFInvoiced(invList.get(i).getQuotationNo())) {
						objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean, userDetail.getUserId(), "M");
					}
				}
			}
			rsBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	}

	@Override
	public List<DfInvoiceBean> getExcessDFInvoiceGenerateList() throws Exception {
		return invoicedao.getExcessDFInvoiceGenerateList();
	}

	@Override
	public List<DfInvoiceBean> gethapInvoiceGeneratelist() throws Exception {
		return invoicedao.gethapInvoiceGeneratelist();
	}
	
	@Override
	public List<DfInvoiceBean> getmaerskInvoiceGeneratelist() throws Exception{
		// TODO Auto-generated method stub
		return invoicedao.getmaerskInvoiceGeneratelist();
	}

	@Override
	public List<DfInvoiceBean> gethapInvoiceGeneratelistSearch(DfInvoiceBean objbean) throws Exception {
		return invoicedao.gethapInvoiceGeneratelistSearch(objbean);
	}
	
	@Override
	public List<DfInvoiceBean> maershInvoiceGeneratelistsearch(DfInvoiceBean objbean) throws Exception {
		return invoicedao.maershInvoiceGeneratelistsearch(objbean);
	}

	@Override
	@Transactional
	public synchronized DfInvoiceResultBean dfExcessInvoiceGenerate(List<DfInvoiceBean> invList) {
		DfInvoiceResultBean rsBean = new DfInvoiceResultBean();
		rsBean.setSuccess(false);
		GeneralInvoiceResultBean giRsbean = new GeneralInvoiceResultBean();
		String msg = "Payer has been Inactive for the following quotes - ";
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			String currentdate = dateFormat.format(new Date());
			for (int i = 0; i < invList.size(); i++) {
				if (invList.get(i).getCheck() == true && invList.get(i).getBcAmount() > 0) {
					GeneralInvoiceBean giHdrBean = new GeneralInvoiceBean();
					giHdrBean.setBlRelated("False");
					giHdrBean.setDfRelated("True");
					giHdrBean.setInvoiceDate(currentdate);
					giHdrBean.setQuotationNumber(invList.get(i).getQuotationNo());
					giHdrBean.setCustomerName(invList.get(i).getMlo());
					giHdrBean.setSubject("DF Excess ");
					giHdrBean.setCurrencyName(invList.get(i).getCurrency());
					giHdrBean.setCurrencyCode(invList.get(i).getCurrency());
					giHdrBean.setExchangeRate(invList.get(i).getExchangeRate() + "");
					giHdrBean.setVoyage(invList.get(i).getVoyage());
					giHdrBean.setServiceName(invList.get(i).getSectorId());
					giHdrBean.setMloName(invList.get(i).getActualPayer());
					System.out.println(invList.get(i).getActualPayer());
					boolean flag = invoicedao.checkPayer(invList.get(i).getActualPayer());
					
					if(!flag) {
						msg += invList.get(i).getQuotationNo()+", ";
						rsBean.setMessage(msg);
						continue;
					}
					
					giHdrBean.setVesselName(invList.get(i).getVesselid());
					giHdrBean.setPol(invList.get(i).getPol());
					giHdrBean.setPod(invList.get(i).getPod());
					giHdrBean.setFpod(invList.get(i).getPod());
					giHdrBean.setUnit20(0);
					giHdrBean.setUnit40(0);
					if ((invList.get(i).getSectorId() != null && invList.get(i).getSectorId().equals("CSC"))) {
						giHdrBean.setCompanyCode("C0028");
					} else {
						giHdrBean.setCompanyCode("C0001");
					}
					giHdrBean.setBl(invList.get(i).getBlno());
					giHdrBean.setDfbl(invList.get(i).getBlno());
					/// getting excess inv detail ///
					giHdrBean.setGIDtl(invoicedao.getExcessInvoiceDetail(invList.get(i).getQuotationNo()));
					giRsbean = objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean, userDetail.getUserId(), "M");
					invoicedao.getexno(invList.get(i).getQuotationNo(), giRsbean);
					invoicedao.updateWithInvNo(giRsbean, giHdrBean);
				}
			}
			rsBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	}

	@Override
	@Transactional
	public synchronized DfInvoiceResultBean hapInvoiceGenerate(String invoiceNo) {
		DfInvoiceResultBean rsBean = new DfInvoiceResultBean();
		List<Map<String, Object>> hapList = null;
		List<GeneralInvoiceDetailBean> hapdtlList = new ArrayList();
		rsBean.setSuccess(false);
		GeneralInvoiceResultBean giRsbean = new GeneralInvoiceResultBean();
		GeneralInvoiceBean giHdrBean = new GeneralInvoiceBean();
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			String currentdate = dateFormat.format(new Date());
			hapList = invoicedao.getHapInvoiceHdr(invoiceNo);
			for (Map row : hapList) {
				if (Double.parseDouble(row.get("total").toString()) > 0) {
					giHdrBean.setBlRelated("true");
					giHdrBean.setDfRelated("false");
					giHdrBean.setInvoiceDate(currentdate);
					giHdrBean.setQuotationNumber(row.get("QuotationNumber").toString());
					giHdrBean.setMloName(row.get("agent").toString());
					giHdrBean.setCustomerName(row.get("MloName").toString());
					giHdrBean.setSubject("HAP Invoice ");
					giHdrBean.setCurrencyName(row.get("CurrencyName").toString());
					giHdrBean.setExchangeRate(row.get("ExchangeRate").toString());
					giHdrBean.setPol(row.get("pol").toString());
					giHdrBean.setPod(row.get("pod").toString());
					giHdrBean.setFpod(row.get("fpod").toString());
					giHdrBean.setVesselName(row.get("vessel").toString());
					giHdrBean.setVoyage(row.get("voyage").toString());
					giHdrBean.setServiceName(row.get("sector").toString());
					giHdrBean.setUnit20(0);
					giHdrBean.setUnit40(0);
					if ((row.get("sector").toString() != null && row.get("sector").toString().equals("CSC"))) {
						giHdrBean.setCompanyCode("C0028");
					} else {
						giHdrBean.setCompanyCode("C0001");
					}
					giHdrBean.setBl(row.get("blno").toString());
					giHdrBean.setDfbl("");
				}
				giHdrBean.setGIDtl(invoicedao.getHapInvoice(invoiceNo, giHdrBean));
			}
			giRsbean = objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean, userDetail.getUserId(), "M");
			invoicedao.insertmapInvoice(giRsbean, invoiceNo);
			invoicedao.insertCreditNote(giHdrBean, invoiceNo);
			rsBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	}

	@Override
	public List<DfInvoiceBean> dfPendingInvoiceGeneratelist(DfInvoiceBean objBean) {
		// TODO Auto-generated method stub
		return invoicedao.dfPendingInvoiceGeneratelist(objBean);
	}

	@Override
	public DfInvoiceResultBean dfPendingInvoiceGenerate(String quotation) {
		DfInvoiceResultBean rsBean = new DfInvoiceResultBean();
		rsBean.setSuccess(false);
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			String currentdate = dateFormat.format(new Date());

			// for(int i =0;i<invList.size();i++){
			// if(invList.get(i).getCheck()==true &&
			// invList.get(i).getBcAmount()>0 ){
			// GeneralInvoiceBean giHdrBean=new GeneralInvoiceBean();
			// giHdrBean.setBlRelated("False");
			// giHdrBean.setDfRelated("True");
			// giHdrBean.setInvoiceDate(currentdate);
			// giHdrBean.setQuotationNumber(invList.get(i).getQuotationNo());
			// giHdrBean.setCustomerName(invList.get(i).getMlo() );
			// giHdrBean.setSubject("DF");
			// giHdrBean.setCurrencyName(invList.get(i).getCurrency() );
			// giHdrBean.setExchangeRate(invList.get(i).getExchangeRate()+"");
			// giHdrBean.setVoyage(invList.get(i).getVoyage() );
			// giHdrBean.setServiceName(invList.get(i).getSectorId() );
			// giHdrBean.setMloName(invList.get(i).getActualPayer() );
			// giHdrBean.setVesselName(invList.get(i).getVesselid() );
			// giHdrBean.setPol(invList.get(i).getPol() );
			// giHdrBean.setPod(invList.get(i).getPod());
			// giHdrBean.setFpod(invList.get(i).getPod());
			// giHdrBean.setUnit20(0);
			// giHdrBean.setUnit40(0);
			// if( (invList.get(i).getSectorId()!=null &&
			// invList.get(i).getSectorId().equals("CSC")) ){
			// giHdrBean.setCompanyCode("C0028");
			// }else{
			// giHdrBean.setCompanyCode("C0001");
			// }
			// giHdrBean.setBl(invList.get(i).getBlno());
			// giHdrBean.setDfbl(invList.get(i).getBlno());
			//// List<DfInvoiceBean> dtlList =
			// invoicedao.getDFDetails(invList.get(i));
			// List<GeneralInvoiceDetailBean> giDtlList=new ArrayList<>();
			//// for( DfInvoiceBean obj :dtlList ){
			// DfInvoiceBean obj = invList.get(i);
			// GeneralInvoiceDetailBean giDtlBean=new
			// GeneralInvoiceDetailBean();
			// giDtlBean.setAccountHead(obj.getAccountHead() );
			// giDtlBean.setNarration(obj.getNarration() );
			// giDtlBean.setBcAmount(obj.getBcAmount());
			// giDtlBean.setTcAmount(obj.getTcAmount() );
			// giDtlBean.setSubAccountCode("");
			// giDtlBean.setVoyageCode(invList.get(i).getVoyage() );
			// giDtlBean.setSectorCode(invList.get(i).getSectorId());
			// giDtlBean.setVesselCode(invList.get(i).getVessel() );
			// giDtlBean.setVatType("ZR");
			// giDtlBean.setVatPerc("0");
			// giDtlBean.setVatAccount("20020024");
			//// giDtlBean =
			// invoicedao.findVatAccount(invList.get(i).getPayerCode() ,
			// obj.getAccountHead() ,
			// invList.get(i).getPol(),invList.get(i).getPod(), giDtlBean);
			// giDtlList.add(giDtlBean);
			//// }
			//
			// giHdrBean.setGIDtl(giDtlList);
			// objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean,userDetail.getUserId(),"M");
			//
			// }
			// }
			rsBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	}

	@Override
	public DfGIBean getdfviewList(String quotation, String qType, String voyage , String mlo) {
		// TODO Auto-generated method stub
		return invoicedao.getdfviewList(quotation, qType,voyage,mlo);
	}

	
	@Override
	@Transactional
	public synchronized DfInvoiceResultBean saveGIDF(List<DfGIBean> invList) {
		DfInvoiceResultBean rsBean = new DfInvoiceResultBean();
		GeneralInvoiceResultBean giBean = new GeneralInvoiceResultBean();
		rsBean.setSuccess(false);
		String invNo = "";
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			for (int i = 0; i < invList.size(); i++) {

				DfGIBean bean = invoicedao.getdfviewList(invList.get(i).getQuotNo(), invList.get(i).getQuotType(),invList.get(i).getVoyage(), invList.get(i).getCustomer());

				DateFormat dateFormat1 = new SimpleDateFormat("dd-MM-yyyy");
				Date date = dateFormat1.parse(bean.getInvDate());

				DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				String currentdate = dateFormat.format(date);

				GeneralInvoiceBean giHdrBean = new GeneralInvoiceBean();
				giHdrBean.setBlRelated("N");
				giHdrBean.setDfRelated("Y");
				giHdrBean.setInvoiceDate(currentdate);
				giHdrBean.setQuotationNumber(bean.getQuotNo());
				giHdrBean.setCustomerName(bean.getCustomer());
				giHdrBean.setSubject(bean.getSubject());
				giHdrBean.setType("DF");
				giHdrBean.setCurrencyName(bean.getCurrency());
				giHdrBean.setCurrencyCode(bean.getCurrency());
				giHdrBean.setExchangeRate(bean.getExRate() + "");
				giHdrBean.setVoyage(bean.getVoyage());
				giHdrBean.setServiceName(bean.getService());
				giHdrBean.setMloName(bean.getPayer());
				giHdrBean.setVesselName(bean.getVessel());
				giHdrBean.setPol("");
				giHdrBean.setPod("");
				giHdrBean.setFpod("");
				giHdrBean.setUnit20(0);
				giHdrBean.setUnit40(0);
				if ((bean.getService() != null && bean.getService().equals("CSC"))) {
					giHdrBean.setCompanyCode("C0028");
				} else {
					giHdrBean.setCompanyCode("C0001");
				}
				giHdrBean.setBl("");
				giHdrBean.setDfbl("");

				List<GeneralInvoiceDetailBean> giDtlList = new ArrayList<>();
				// DfInvoiceBean obj = invList.get(i);
				for (int j = 0; j < bean.getGIDtl().size(); j++) {
					GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
					giDtlBean.setAccountHead(bean.getGIDtl().get(j).getAccounthead());
					giDtlBean.setNarration(bean.getGIDtl().get(j).getNarration());
					giDtlBean.setBcAmount(bean.getGIDtl().get(j).getBcAmount());
					giDtlBean.setTcAmount(bean.getGIDtl().get(j).getBcAmount() * Double.parseDouble(bean.getExRate()));
					giDtlBean.setSubAccountCode("");
					giDtlBean.setVoyageCode(bean.getGIDtl().get(j).getVoyagecode());
					giDtlBean.setSectorCode(bean.getGIDtl().get(j).getSectorcode());
					giDtlBean.setVesselCode(bean.getGIDtl().get(j).getVesselcode());
					giDtlBean.setVatType("ZR");
					giDtlBean.setVatPerc("0");
					giDtlBean.setVatAccount("20020024");
					// giDtlBean =
					// invoicedao.findVatAccount(invList.get(i).getPayerCode() ,
					// obj.getAccountHead() ,
					// invList.get(i).getPol(),invList.get(i).getPod(),
					// giDtlBean);
					giDtlList.add(giDtlBean);
				}

				giHdrBean.setGIDtl(giDtlList);
				
				// Without Normal DF Invoice, Excess can't be created for DF Quotations (starting with 'DF') - requested by Sujatha on 19-02-2025 - mail Sub - DF Excess generated without before DF invoice / DF quote approved but not reflecting to generate
				if (giHdrBean.getQuotationNumber().startsWith("DFP") ? true : invoicedao.checkDFInvoiced(giHdrBean.getQuotationNumber())) {
				giBean = objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean, userDetail.getUserId(), "M");
				}else {
					rsBean.setSuccess(false);
					giBean.setMessage("STOP");
					rsBean.setMessage("Excess Invoice should post only after Normal DF Invoice generation, Please check with Billing Team for this Quote - "+giHdrBean.getQuotationNumber());
				}

				if (giBean.getMessage().isEmpty()) {
					rsBean.setInvoiceNo(giBean.getCode());
					if(invNo.equals("")) {
					invNo = giBean.getCode();
					}else {
						invNo = invNo +","+giBean.getCode();
					}
					rsBean.setInvAmount(giBean.getInvAmount());
					rsBean.setInvDate(currentdate);
					rsBean.setQuotno(invList.get(i).getQuotNo());

					if (!giBean.getCode().isEmpty()) {
						rsBean.setSuccess(true);
					}

					if (bean.getQuotType().equalsIgnoreCase("Excess")) {

						List<Map<String, Object>> rows1 = invoicedao.getJVDetails(bean.getQuotNo(),bean.getVoyage(),bean.getCustomer());
						JournalVoucherDTO jvBean = new JournalVoucherDTO();

						for (Map jvrow : rows1) {
							jvBean.setJvNumber(jvrow.get("df_jv_number").toString());
							jvBean.setDataOfIssue(currentdate);
						}
						
//						FileCopyThreadGI(jvBean.getJvNumber(),giBean.getCode());

						rsBean = invoicedao.reverseJV(jvBean, rsBean);

						if (rsBean.getMessage().equalsIgnoreCase("JV reversed sucessfully")) {
							rsBean.setSuccess(true);
						} else {
							rsBean.setSuccess(false);
						}

					} else if (bean.getQuotType().equalsIgnoreCase("Provision")) {

						List<Map<String, Object>> rows1 = invoicedao.getJVPROVDetails(bean.getQuotNo(), bean.getVoyage(),bean.getCustomer());
						JournalVoucherDTO jvBean = new JournalVoucherDTO();

						for (Map jvrow : rows1) {
							jvBean.setJvNumber(jvrow.get("jv_no").toString());
							jvBean.setDataOfIssue(currentdate);
						}

						rsBean = invoicedao.reverseJVProv(jvBean, rsBean);

						if (rsBean.getMessage().equalsIgnoreCase("JV reversed sucessfully")) {
							rsBean.setSuccess(true);
						} else {
							rsBean.setSuccess(false);
						}

					} else if (bean.getQuotType().equalsIgnoreCase("DF and Excess")) {

						invoicedao.updateExInv(bean.getQuotNo(),rsBean);
                        rsBean.setSuccess(true);
						
					}

				} else {
					rsBean.setSuccess(false);
				}
			}
			
			rsBean.setInvoiceNo(invNo);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	}

	@Override
	@Transactional
	public synchronized DfInvoiceResultBean saveGIDFDraft(DfGIBean bean) {
		DfInvoiceResultBean rsBean = new DfInvoiceResultBean();
		GeneralInvoiceResultBean giBean = new GeneralInvoiceResultBean();
		rsBean.setSuccess(false);
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date date = dateFormat.parse(bean.getInvDate());
			String currentdate = dateFormat.format(date);

			GeneralInvoiceBean giHdrBean = new GeneralInvoiceBean();
			giHdrBean.setBlRelated("N");
			giHdrBean.setDfRelated("True");
			giHdrBean.setInvoiceDate(currentdate);
			giHdrBean.setQuotationNumber(bean.getQuotNo());
			giHdrBean.setCustomerName(bean.getCustomer());
			giHdrBean.setSubject(bean.getSubject());
			giHdrBean.setType("DF");
			giHdrBean.setCurrencyName(bean.getCurrency());
			giHdrBean.setExchangeRate(bean.getExRate() + "");
			giHdrBean.setVoyage(bean.getVoyage());
			giHdrBean.setServiceName(bean.getService());
			giHdrBean.setMloName(bean.getPayer());
			giHdrBean.setVesselName(bean.getVessel());
			giHdrBean.setPol("");
			giHdrBean.setPod("");
			giHdrBean.setFpod("");
			giHdrBean.setUnit20(0);
			giHdrBean.setUnit40(0);
			giHdrBean.setProvisionAmt(bean.getProvisionAmt());
			if ((bean.getService() != null && bean.getService().equals("CSC"))) {
				giHdrBean.setCompanyCode("C0028");
			} else {
				giHdrBean.setCompanyCode("C0001");
			}
			giHdrBean.setBl("");
			giHdrBean.setDfbl("");

			List<GeneralInvoiceDetailBean> giDtlList = new ArrayList<>();
			// DfInvoiceBean obj = invList.get(i);
			for (int i = 0; i < bean.getGIDtl().size(); i++) {
				GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
				giDtlBean.setAccountHead(bean.getGIDtl().get(i).getAccounthead());
				giDtlBean.setNarration(bean.getGIDtl().get(i).getNarration());
				giDtlBean.setBcAmount(bean.getGIDtl().get(i).getBcAmount());
				giDtlBean.setTcAmount(bean.getGIDtl().get(i).getTcAmount());
				giDtlBean.setSubAccountCode("");
				giDtlBean.setVoyageCode(bean.getGIDtl().get(i).getVoyagecode());
				giDtlBean.setSectorCode(bean.getGIDtl().get(i).getSectorcode());
				giDtlBean.setVesselCode(bean.getGIDtl().get(i).getVesselcode());
				giDtlBean.setVatType("ZR");
				giDtlBean.setVatPerc("0");
				giDtlBean.setVatAccount("20020024");
				// giDtlBean =
				// invoicedao.findVatAccount(invList.get(i).getPayerCode() ,
				// obj.getAccountHead() ,
				// invList.get(i).getPol(),invList.get(i).getPod(), giDtlBean);
				giDtlList.add(giDtlBean);
			}

			giHdrBean.setGIDtl(giDtlList);

			if (bean.getRefId().equalsIgnoreCase("Draft")) {

				// Without Normal DF Invoice, Excess can't be created for DF Quotations (starting with 'DF') - requested by Sujatha on 19-02-2025 - mail Sub - DF Excess generated without before DF invoice / DF quote approved but not reflecting to generate
				if (giHdrBean.getQuotationNumber().startsWith("DFP") ? true : invoicedao.checkDFInvoiced(giHdrBean.getQuotationNumber())) {
					rsBean = invoicedao.saveGIDFDraft(giHdrBean);
					giBean.setCode(rsBean.getInvoiceNo());
				}else {
					rsBean.setSuccess(false);
					rsBean.setMessage("Excess Invoice should post only after Normal DF Invoice generation, Please check with Billing Team for this Quote - "+giHdrBean.getQuotationNumber());
				}
				
				if (rsBean.getMessage().equalsIgnoreCase("Saved sucessfully")) {
					rsBean.setSuccess(true);
					
					if (bean.getQuotType().equalsIgnoreCase("Excess")) {

						List<Map<String, Object>> rows1 = invoicedao.getJVDetails(bean.getQuotNo(),bean.getVoyage(),bean.getCustomer());
						JournalVoucherDTO jvBean = new JournalVoucherDTO();

						for (Map jvrow : rows1) {
							jvBean.setJvNumber(jvrow.get("df_jv_number").toString());
							jvBean.setDataOfIssue(currentdate);
						}
						
//						FileCopyThreadGI(jvBean.getJvNumber(),giBean.getCode());

						rsBean = invoicedao.reverseJV(jvBean, rsBean);
						
						if (rsBean.getMessage().equalsIgnoreCase("JV reversed sucessfully")) {
							rsBean.setSuccess(true);
						} else {
							rsBean.setSuccess(false);
						}

					} else if (bean.getQuotType().equalsIgnoreCase("Provision")) {

						List<Map<String, Object>> rows1 = invoicedao.getJVPROVDetails(bean.getQuotNo(), bean.getVoyage(),bean.getCustomer());
						JournalVoucherDTO jvBean = new JournalVoucherDTO();

						for (Map jvrow : rows1) {
							jvBean.setJvNumber(jvrow.get("jv_no").toString());
							jvBean.setDataOfIssue(currentdate);
						}

						rsBean = invoicedao.reverseJVProv(jvBean, rsBean);
						
						if (rsBean.getMessage().equalsIgnoreCase("JV reversed sucessfully")) {
							rsBean.setSuccess(true);
						} else {
							rsBean.setSuccess(false);
						}

					}
					
					// For getting JV number rsBean has been used due to that Invoice no will be removed, so reassigning the following.
					rsBean.setInvoiceNo(giBean.getCode());
					
					if(!giBean.getCode().isEmpty()) {
					rsBean.setSuccess(true);
					}
					
				} else {
					rsBean.setSuccess(false);
				}

			} else {

				// Without Normal DF Invoice, Excess can't be created for DF Quotations (starting with 'DF') - requested by Sujatha on 19-02-2025 - mail Sub - DF Excess generated without before DF invoice / DF quote approved but not reflecting to generate
				if (giHdrBean.getQuotationNumber().startsWith("DFP") ? true : invoicedao.checkDFInvoiced(giHdrBean.getQuotationNumber())) {
				giBean = objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean, userDetail.getUserId(), "M");
				}else {
					rsBean.setSuccess(false);
					giBean.setMessage("STOP");
					rsBean.setMessage("Excess Invoice should post only after Normal DF Invoice generation, Please check with Billing Team for this Quote - "+giHdrBean.getQuotationNumber());
				}

				if (giBean.getMessage().isEmpty()) {
					
					rsBean.setInvoiceNo(giBean.getCode());
					rsBean.setInvAmount(giBean.getInvAmount());
					rsBean.setInvDate(currentdate);
					rsBean.setQuotno(bean.getQuotNo());

					if (bean.getQuotType().equalsIgnoreCase("Excess")) {

						List<Map<String, Object>> rows1 = invoicedao.getJVDetails(bean.getQuotNo(),bean.getVoyage(),bean.getCustomer());
						JournalVoucherDTO jvBean = new JournalVoucherDTO();

						for (Map jvrow : rows1) {
							jvBean.setJvNumber(jvrow.get("df_jv_number").toString());
							jvBean.setDataOfIssue(currentdate);
						}
						
//						FileCopyThreadGI(jvBean.getJvNumber(),giBean.getCode());

						rsBean = invoicedao.reverseJV(jvBean, rsBean);
						
						if (rsBean.getMessage().equalsIgnoreCase("JV reversed sucessfully")) {
							rsBean.setSuccess(true);
						} else {
							rsBean.setSuccess(false);
						}

					} else if (bean.getQuotType().equalsIgnoreCase("Provision")) {

						List<Map<String, Object>> rows1 = invoicedao.getJVPROVDetails(bean.getQuotNo(), bean.getVoyage(),bean.getCustomer());
						JournalVoucherDTO jvBean = new JournalVoucherDTO();

						for (Map jvrow : rows1) {
							jvBean.setJvNumber(jvrow.get("jv_no").toString());
							jvBean.setDataOfIssue(currentdate);
						}

						rsBean = invoicedao.reverseJVProv(jvBean, rsBean);
						
						if (rsBean.getMessage().equalsIgnoreCase("JV reversed sucessfully")) {
							rsBean.setSuccess(true);
						} else {
							rsBean.setSuccess(false);
						}

					}  else if (bean.getQuotType().equalsIgnoreCase("DF and Excess")) {

						invoicedao.updateExInv(bean.getQuotNo(),rsBean);
						rsBean.setSuccess(true);

					}

					// For getting JV number rsBean has been used due to that Invoice no will be removed, so reassigning the following.
					rsBean.setInvoiceNo(giBean.getCode());
					rsBean.setInvAmount(giBean.getInvAmount());
					rsBean.setInvDate(currentdate);
					rsBean.setQuotno(bean.getQuotNo());
					
					if(!giBean.getCode().isEmpty()) {
					rsBean.setSuccess(true);
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	}

//	private void FileCopyThreadGI(String draftno, String sInvoice) {
//		System.out.println("Thread");
//		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
//		try {
//			fileList = invoicedao.getFiles(draftno); 
//					//jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileList, new Object[] { draftno }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
//
//			for (PurchaseInvoiceListBean objFileList : fileList) {
//
//				String originalPath = ConfigurationProps.quotationFilesPath + "/" + draftno;
//				String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + sInvoice;
//
//				File checkfile1 = new File(DestinationPath);
//				if (!checkfile1.exists())
//					checkfile1.mkdir();
//
//				int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
//				System.out.println("fileCheck :" + fileCheck);
//
//				if (fileCheck == 1) {
//					File original = new File(originalPath + "/" + objFileList.getFilename());
//					File destination = new File(DestinationPath + "/" + objFileList.getFilename());
//
//					com.google.common.io.Files.copy(original, destination);
//					invoicedao.insertFiles(sInvoice, objFileList.getFilename(), DestinationPath);
//					//jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { sInvoice, objFileList.getFilename(), DestinationPath });
//				}
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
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

	@Override
	public List<DfInvoiceBean> dfPendingInvoiceGenerateNewlist() {
		// TODO Auto-generated method stub
		return invoicedao.dfPendingInvoiceGenerateNewlist();
	}

	@Override
	@Transactional
	public synchronized DfInvoiceResultBean saveGIDFConsolidated(DfGIBean bean) {
		DfInvoiceResultBean rsBean = new DfInvoiceResultBean();
		GeneralInvoiceResultBean giBean = new GeneralInvoiceResultBean();
		rsBean.setSuccess(false);
		String invNo = "";
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

				//DfGIBean bean = invoicedao.getdfviewListConsolidated(invList);

				DateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
				Date date = dateFormat1.parse(bean.getInvDate());

				DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				String currentdate = dateFormat.format(date);

				GeneralInvoiceBean giHdrBean = new GeneralInvoiceBean();
				giHdrBean.setBlRelated("N");
				giHdrBean.setDfRelated("Y");
				giHdrBean.setInvoiceDate(currentdate);
				giHdrBean.setQuotationNumber("");
				giHdrBean.setCustomerName(bean.getCustomer());
				giHdrBean.setSubject(bean.getSubject());
				giHdrBean.setType("DF");
				giHdrBean.setCurrencyName(bean.getCurrency());
				giHdrBean.setCurrencyCode(bean.getCurrency());
				giHdrBean.setExchangeRate(bean.getExRate() + "");
				giHdrBean.setVoyage("");
				giHdrBean.setServiceName("");
				giHdrBean.setMloName(bean.getPayer());
				giHdrBean.setVesselName("");
				giHdrBean.setPol("");
				giHdrBean.setPod("");
				giHdrBean.setFpod("");
				giHdrBean.setUnit20(0);
				giHdrBean.setUnit40(0);
				if ((bean.getService() != null && bean.getService().equals("CSC"))) {
					giHdrBean.setCompanyCode("C0028");
				} else {
					giHdrBean.setCompanyCode("C0001");
				}
				giHdrBean.setBl("");
				giHdrBean.setDfbl("");

				List<GeneralInvoiceDetailBean> giDtlList = new ArrayList<>();
				// DfInvoiceBean obj = invList.get(i);
				for (int j = 0; j < bean.getGIDtl().size(); j++) {
					GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
					giDtlBean.setAccountHead(bean.getGIDtl().get(j).getAccounthead());
					giDtlBean.setNarration(bean.getGIDtl().get(j).getNarration());
					giDtlBean.setBcAmount(bean.getGIDtl().get(j).getBcAmount());
					giDtlBean.setTcAmount(bean.getGIDtl().get(j).getBcAmount() * Double.parseDouble(bean.getExRate()));
					giDtlBean.setSubAccountCode("");
					giDtlBean.setVoyageCode(bean.getGIDtl().get(j).getVoyagecode());
					giDtlBean.setSectorCode(bean.getGIDtl().get(j).getSectorcode());
					giDtlBean.setVesselCode(bean.getGIDtl().get(j).getVesselcode());
					giDtlBean.setVatType("ZR");
					giDtlBean.setVatPerc("0");
					giDtlBean.setVatAccount("20020024");
					// giDtlBean =
					// invoicedao.findVatAccount(invList.get(i).getPayerCode() ,
					// obj.getAccountHead() ,
					// invList.get(i).getPol(),invList.get(i).getPod(),
					// giDtlBean);
					giDtlList.add(giDtlBean);
				}

				giHdrBean.setGIDtl(giDtlList);
				giBean = objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean, userDetail.getUserId(), "M");
				System.out.print(giBean.getMessage().toString());
				if (giBean.getMessage().isEmpty()) {
						if (invNo.equals("")) {
							invNo = giBean.getCode();
						} else {
							invNo = invNo + "," + giBean.getCode();
						}
						
						for (int i = 0; i < bean.getCheckedList().size(); i++) {
							rsBean.setInvoiceNo(giBean.getCode());
							rsBean.setInvAmount(giBean.getInvAmount());
							rsBean.setInvDate(currentdate);
							rsBean.setQuotno(bean.getCheckedList().get(i).getQuotNo());

						if (!giBean.getCode().isEmpty()) {
							rsBean.setSuccess(true);
						}

						if (bean.getCheckedList().get(i).getQuotType().equalsIgnoreCase("Excess")) {
							System.out.print("Vanthutan");

							List<Map<String, Object>> rows1 = invoicedao.getJVDetails(bean.getCheckedList().get(i).getQuotNo(), bean.getCheckedList().get(i).getVoyage(), bean.getCheckedList().get(i).getCustomer());
							JournalVoucherDTO jvBean = new JournalVoucherDTO();

							for (Map jvrow : rows1) {
								jvBean.setJvNumber(jvrow.get("df_jv_number").toString());
								jvBean.setDataOfIssue(currentdate);
							}

//							FileCopyThreadGI(jvBean.getJvNumber(), giBean.getCode());

							rsBean = invoicedao.reverseJV(jvBean, rsBean);

							if (rsBean.getMessage().equalsIgnoreCase("JV reversed sucessfully")) {
								rsBean.setSuccess(true);
							} else {
								rsBean.setSuccess(false);
							}

						} else if (bean.getCheckedList().get(i).getQuotType().equalsIgnoreCase("Provision")) {

							List<Map<String, Object>> rows1 = invoicedao.getJVPROVDetails(bean.getCheckedList().get(i).getQuotNo(), bean.getCheckedList().get(i).getVoyage(), bean.getCheckedList().get(i).getCustomer());
							JournalVoucherDTO jvBean = new JournalVoucherDTO();

							for (Map jvrow : rows1) {
								jvBean.setJvNumber(jvrow.get("jv_no").toString());
								jvBean.setDataOfIssue(currentdate);
							}

							rsBean = invoicedao.reverseJVProv(jvBean, rsBean);

							if (rsBean.getMessage().equalsIgnoreCase("JV reversed sucessfully")) {
								rsBean.setSuccess(true);
							} else {
								rsBean.setSuccess(false);
							}

						} else if (bean.getCheckedList().get(i).getQuotType().equalsIgnoreCase("DF and Excess")) {

							invoicedao.updateExInv(bean.getCheckedList().get(i).getQuotNo(), rsBean);
							rsBean.setSuccess(true);

						}else {
							if (bean.getCheckedList().get(i).getQuotType().equalsIgnoreCase("DF") && bean.getCheckedList().get(i).getInvoice_no() == null) {

								invoicedao.updateConsolQuotin_GI(bean.getCheckedList().get(i).getConsol_quot(), rsBean);
								rsBean.setSuccess(true);

							}							
						}
						}

					} else {
						rsBean.setSuccess(false);
					}
			
			
			rsBean.setInvoiceNo(invNo);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	}

	@Override
	public DfGIBean viewGIDFConsolidated(List<DfGIBean> invList) {
		// TODO Auto-generated method stub
		return invoicedao.getdfviewListConsolidated(invList);
	}

	@Override
	public List<SelectivityBean> getPayerList(String customer) {
		// TODO Auto-generated method stub
		return invoicedao.getPayerList(customer);
	}

	@Override
	public String excessExport(DfInvoiceBean objBean, String exportFilesPath, String number) {
		// TODO Auto-generated method stub
		String error = "";
		DfInvoiceResultBean rBean = new DfInvoiceResultBean();
		try {
			XSSFWorkbook wb = new XSSFWorkbook();

			XSSFCellStyle mainHeaderResultStyle = wb.createCellStyle();
			mainHeaderResultStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderResultStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderResultStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			mainHeaderResultStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = wb.createFont();

			font2.setFontHeight((short) 100);
			font2.setFontName("Calibri");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);

			mainHeaderResultStyle.setFont(font2);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Calibri");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 9);
			subHeaderStyle.setFont(font1);

			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font12 = wb.createFont();
			font12.setFontName("Calibri");
			font12.setColor(HSSFColor.BLACK.index);
			font12.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font12.setFontHeightInPoints((short) 11);

			my_style2.setFont(font12);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			rBean.setInvoiceGenerateList(invoicedao.dfPendingInvoiceGeneratelist(objBean));
			
			XSSFSheet exsheet = wb.createSheet("DF Invoice");
			
			setMainHeader(wb,mainHeaderResultStyle,objBean,exsheet);
			setSubHeader(wb,subHeaderStyle, objBean,exsheet);
			
			error = setExcelRows(wb, rBean, mainHeaderResultStyle, subHeaderStyle, objBean, my_style2,exsheet);
			
			for (int i = 0; i < 10; i++) {
				exsheet.autoSizeColumn(i);
			}

			writeExcel(wb, exportFilesPath, number);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return error;
	}

	private String setExcelRows(XSSFWorkbook wb, DfInvoiceResultBean rBean, XSSFCellStyle mainHeaderResultStyle, XSSFCellStyle subHeaderStyle, DfInvoiceBean objBean,
			XSSFCellStyle my_style2, XSSFSheet exsheet) {
		// TODO Auto-generated method stub
		String error = "";
		int rowCount = 3;
		try {
			
			for(DfInvoiceBean bean : rBean.getInvoiceGenerateList()) {
				
				int count = 0;
				
				Row row = exsheet.createRow(rowCount);
				
				Cell cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getDfjvnumber());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getVoyage());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getCustomer());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getSailingDate());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getQuotationNo());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getType());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getInvoiceNo());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getBcAmount());

				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getStatus());
				
				rowCount += 1;				
				
			}
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return error;
	}

	private void writeExcel(XSSFWorkbook wb, String exportFilesPath, String number) {
		// TODO Auto-generated method stub
		
		String l_str_file_out = exportFilesPath + "/DF_Pending_invoices_" + number + ".xlsx";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			wb.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		
	}

	private void setSubHeader(XSSFWorkbook wb, XSSFCellStyle subHeaderStyle, DfInvoiceBean objBean, XSSFSheet exsheet) {
		// TODO Auto-generated method stub

		int count = 0;

		try {

			Row row = exsheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("JV No.");

			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("Voyage");

			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("Customer");

			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("Sailing Date");

			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("DF Quote");

			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("DF Type");

			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("Invoice NO");

			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("Invoiced Amount");
			
			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("Status");

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	private void setMainHeader(XSSFWorkbook wb, XSSFCellStyle mainHeaderResultStyle, DfInvoiceBean objBean, XSSFSheet exsheet) {
		// TODO Auto-generated method stub
		
		try {

			Row row = exsheet.createRow((short) 0);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(mainHeaderResultStyle);
			cell0.setCellValue("DF INVOICE SUMMARY");

			cell0 = row.createCell(1);
			cell0.setCellStyle(mainHeaderResultStyle);
			cell0.setCellValue("");
			exsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 8));
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	@Transactional
	public DfInvoiceResultBean maerskInvoiceGenerateOld(String invoiceNo) {

		DfInvoiceResultBean rsBean = new DfInvoiceResultBean();
		List<Map<String, Object>> maerskList = null;
		List<GeneralInvoiceDetailBean> hapdtlList = new ArrayList();
		rsBean.setSuccess(false);
		GeneralInvoiceResultBean giRsbean = new GeneralInvoiceResultBean();
		GeneralInvoiceBean giHdrBean = new GeneralInvoiceBean();
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			String currentdate = dateFormat.format(new Date());
			maerskList = invoicedao.getMaerskInvoiceHdr(invoiceNo);
			for (Map row : maerskList) {
				if (Double.parseDouble(row.get("total").toString()) > 0) {
					giHdrBean.setBlRelated("true");
					giHdrBean.setDfRelated("false");
					giHdrBean.setInvoiceDate(currentdate);
					giHdrBean.setQuotationNumber(row.get("QuotationNumber").toString());
					giHdrBean.setMloName(row.get("agent").toString());
					giHdrBean.setCustomerName(row.get("MloName").toString());
					giHdrBean.setSubject("MAERSK Invoice");
					giHdrBean.setCurrencyName(row.get("CurrencyName").toString());
					giHdrBean.setExchangeRate(row.get("ExchangeRate").toString());
					giHdrBean.setPol(row.get("pol").toString());
					giHdrBean.setPod(row.get("pod").toString());
					giHdrBean.setFpod(row.get("fpod").toString());
					giHdrBean.setUnit20(0);
					giHdrBean.setUnit40(0);
					if ((row.get("sector").toString() != null && row.get("sector").toString().equals("CSC"))) {
						giHdrBean.setCompanyCode("C0028");
					} else {
						giHdrBean.setCompanyCode("C0001");
					}
					giHdrBean.setBl(row.get("blno").toString());
					giHdrBean.setDfbl("");
				}
				giHdrBean.setGIDtl(invoicedao.getMaersk(invoiceNo, giHdrBean));
			}
			giRsbean = objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean, userDetail.getUserId(), "M");
			invoicedao.insertmapInvoice(giRsbean, invoiceNo);
			invoicedao.insertMaerskInvoiceCreditNote(giHdrBean, invoiceNo);
			rsBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return rsBean;
	}
	
	@Override
	@Transactional
	public synchronized DfInvoiceResultBean maerskInvoiceGenerate(String invoiceNo) {

		DfInvoiceResultBean rsBean = new DfInvoiceResultBean();
		List<Map<String, Object>> maerskList = null;
		List<GeneralInvoiceDetailBean> hapdtlList = new ArrayList();
		rsBean.setSuccess(false);
		DebitNoteResultBean giRsbean = new DebitNoteResultBean();
		DebitNoteBean dnHdrBean = new DebitNoteBean();
		
		double dTcAmountDtl = 0.0, dBcAmountDtl = 0.0;
		
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			String currentdate = dateFormat.format(new Date());
			maerskList = invoicedao.getMaerskInvoiceHdr(invoiceNo);
			
			for (Map row : maerskList) {
			    double total = Double.parseDouble(row.get("total").toString());
			    double exchangeRate = Double.parseDouble(row.get("ExchangeRate").toString());

			    dBcAmountDtl += total;
			    dTcAmountDtl += total * exchangeRate;
			}
			
			
			for (Map row : maerskList) {
				if (Double.parseDouble(row.get("total").toString()) > 0) {
					dnHdrBean.setNarration("MAERSK Invoice");
					dnHdrBean.setDebitNoteDate(currentdate);
					dnHdrBean.setAcctHeadName("PSAF0007");
					dnHdrBean.setCurrencyCode(row.get("CurrencyName").toString());
					dnHdrBean.setBcAmount(dBcAmountDtl);
					dnHdrBean.setTcAmount(dTcAmountDtl);
					dnHdrBean.setExchangeRate(Double.parseDouble(row.get("ExchangeRate").toString()));
				//	dnHdrBean.setInvoiceNo(invoiceNo);
					dnHdrBean.setWithOutInv("Y");
					if ((row.get("sector").toString() != null && row.get("sector").toString().equals("CSC"))) {
						dnHdrBean.setCompanyCode("C0028");
					} else {
						dnHdrBean.setCompanyCode("C0001");
					}

				}
				dnHdrBean.setDebittables(invoicedao.getMaerskDNdtl(invoiceNo, dnHdrBean));
			}
			giRsbean = objDebitNoteDAO.saveDebitNoteData(dnHdrBean, userDetail.getUserId());
			invoicedao.insertmapInvoiceNew(giRsbean, invoiceNo);
			invoicedao.insertMaerskInvoiceCreditNoteNew(dnHdrBean, invoiceNo);
			rsBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return rsBean;
	}

	@Override
	public DfInvoiceResultBean checkInvoiced(List<DfGIBean> invList) {
		// TODO Auto-generated method stub
		DfInvoiceResultBean rBean = new DfInvoiceResultBean();
		boolean isinvoiced = false;
		try {
			for(DfGIBean row:invList) {
			isinvoiced = row.getQuotNo().startsWith("DFP") ? true : invoicedao.checkDFInvoiced(row.getQuotNo());
			
			if(!isinvoiced) {
				rBean.setMessage("Consolidate Invoice is Not Allowed for the quote - "+row.getQuotNo() +" ,as the Normal DF Invoice is not yet generated for this quote.");
				rBean.setSuccess(false);
				break;
			} else {
				rBean.setSuccess(true);
			}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

}
