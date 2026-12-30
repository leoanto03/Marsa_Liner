package com.feedertech.finance.invoice.dfInvoice.copy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.SelectivityBean;

@RestController
@RequestMapping(value = "app/dfinvoice")
public class DfInvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(DfInvoiceController.class);

	@Autowired
	private DfInvoiceService invoiceService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;
	
	@RequestMapping("/InvoiceGeneratelist")
	public @ResponseBody DfInvoiceResultBean InvoiceGeneratelist(@RequestParam("voyage") String voyage) throws Exception {

		DfInvoiceResultBean invoiceResultBean = new DfInvoiceResultBean();
		invoiceResultBean.setInvoiceGenerateList(invoiceService.getInvoiceGenerateList(voyage));
		
		invoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3674", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return invoiceResultBean;
	}

	@RequestMapping("/generateInvoice")
	public @ResponseBody DfInvoiceResultBean saveInvoice(@RequestBody List<DfInvoiceBean> invList) throws CustomException {
		DfInvoiceResultBean objSavInvcBean = new DfInvoiceResultBean();
		try {
			objSavInvcBean = invoiceService.saveInvoice(invList);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3674", "", "DF GENERATEINVOICE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objSavInvcBean;
	}

	////// If excess invoice has to be raised multiple for same df quote, use the column exno to take values without major changes////
	@RequestMapping("/dfExcessInvoiceGeneratelist")
	public @ResponseBody DfInvoiceResultBean dfExcessInvoiceGeneratelist( ) throws Exception {
		DfInvoiceResultBean invoiceResultBean = new DfInvoiceResultBean();
		invoiceResultBean.setInvoiceGenerateList(invoiceService.getExcessDFInvoiceGenerateList() );
		invoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3712", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return invoiceResultBean;
	}
	
	@RequestMapping("/dfExcessInvoiceGenerate")
	public @ResponseBody DfInvoiceResultBean dfExcessInvoiceGenerate(@RequestBody List<DfInvoiceBean> invList) throws CustomException {
		DfInvoiceResultBean objSavInvcBean = new DfInvoiceResultBean();
		try {
			objSavInvcBean = invoiceService.dfExcessInvoiceGenerate(invList);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return objSavInvcBean;
	}
	
	@RequestMapping("/hapInvoiceGenerate")
	public @ResponseBody DfInvoiceResultBean hapInvoiceGenerate(@RequestBody String invoiceNo ) throws CustomException {
		DfInvoiceResultBean objSavInvcBean = new DfInvoiceResultBean();
		try {
			objSavInvcBean = invoiceService.hapInvoiceGenerate(invoiceNo);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3759", "", "GENERATEINVOICE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objSavInvcBean;
	}
	
	@RequestMapping("/maerskInvoiceGenerate")
	public @ResponseBody DfInvoiceResultBean maerskInvoiceGenerate(@RequestBody String invoiceNo ) throws CustomException {
		DfInvoiceResultBean objSavInvcBean = new DfInvoiceResultBean();
		try {
			objSavInvcBean = invoiceService.maerskInvoiceGenerate(invoiceNo);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3813", "", "GENERATEINVOICE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objSavInvcBean;
	}
	
	@RequestMapping("/hapInvoiceGeneratelist")
	public @ResponseBody DfInvoiceResultBean hapInvoiceGeneratelist( ) throws Exception {
		DfInvoiceResultBean invoiceResultBean = new DfInvoiceResultBean();
		invoiceResultBean.setHapInvoiceGenerateList(invoiceService.gethapInvoiceGeneratelist() );
		invoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3759", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return invoiceResultBean;
	}
	
	@RequestMapping("/maerskInvoiceGeneratelist")
	public @ResponseBody DfInvoiceResultBean maerskInvoiceGeneratelist( ) throws Exception {
		DfInvoiceResultBean invoiceResultBean = new DfInvoiceResultBean();
		invoiceResultBean.setMaershInvoiceGenerateList(invoiceService.getmaerskInvoiceGeneratelist() );
		invoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3813", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return invoiceResultBean;
	}
	
	@RequestMapping(value = "/hapInvoiceGeneratelistsearch" ,method = RequestMethod.POST)
	public @ResponseBody DfInvoiceResultBean hapInvoiceGeneratelistSearch(@RequestBody DfInvoiceBean objbean) throws Exception {
		DfInvoiceResultBean invoiceResultBean = new DfInvoiceResultBean();
		invoiceResultBean.setHapInvoiceGenerateList(invoiceService.gethapInvoiceGeneratelistSearch(objbean) );
		invoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3759", "", "VIEW");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return invoiceResultBean;
	}
	
	@RequestMapping(value = "/maershInvoiceGeneratelistsearch" ,method = RequestMethod.POST)
	public @ResponseBody DfInvoiceResultBean maershInvoiceGeneratelistsearch(@RequestBody DfInvoiceBean objbean) throws Exception {
		DfInvoiceResultBean invoiceResultBean = new DfInvoiceResultBean();
		invoiceResultBean.setMaershInvoiceGenerateList(invoiceService.maershInvoiceGeneratelistsearch(objbean) );
		invoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3813", "", "VIEW");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return invoiceResultBean;
	}
	
	@RequestMapping("/dfPendingInvoiceGenerateFilterlist")
	public @ResponseBody DfInvoiceResultBean dfPendingInvoiceGeneratelist(@RequestBody DfInvoiceBean objBean) throws Exception {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3790","","View Filter Btn");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		DfInvoiceResultBean invoiceResultBean = new DfInvoiceResultBean();
		invoiceResultBean.setInvoiceGenerateList(invoiceService.dfPendingInvoiceGeneratelist(objBean) );
		invoiceResultBean.setSuccess(true);
		return invoiceResultBean;
	}
	
	@RequestMapping("/dfPendingInvoiceGenerate")
	public @ResponseBody DfInvoiceResultBean dfPendingInvoiceGenerate(@RequestParam ("quotNo") String  quotation) throws CustomException {
		DfInvoiceResultBean objSavInvcBean = new DfInvoiceResultBean();
		try {
			objSavInvcBean = invoiceService.dfPendingInvoiceGenerate(quotation);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return objSavInvcBean;
	}
	
	@RequestMapping("/getdfviewList")
	public @ResponseBody DfGIBean getdfviewList(@RequestParam ("quotNo") String  quotation, @RequestParam ("qtype") String  qType,@RequestParam ("voyage") String  voyage,@RequestParam ("cust") String  mlo) throws Exception {
		DfGIBean objBean = new DfGIBean();
		objBean = invoiceService.getdfviewList(quotation,qType,voyage,mlo);
		return objBean;
	}
	
	@RequestMapping(value ="/saveGIDF" , method = RequestMethod.POST)
	public @ResponseBody DfInvoiceResultBean saveGIDF(@RequestBody List<DfGIBean> invList)
	      throws CustomException {
		DfInvoiceResultBean objFinalLoadingSummaryResultBean = new DfInvoiceResultBean();
		try {
			objFinalLoadingSummaryResultBean = invoiceService.saveGIDF(invList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping(value ="/saveGIDFDraft" , method = RequestMethod.POST) 
	public @ResponseBody DfInvoiceResultBean saveGIDFDraft(@RequestBody DfGIBean bean)
	      throws CustomException {
		DfInvoiceResultBean objFinalLoadingSummaryResultBean = new DfInvoiceResultBean();
		try {
			objFinalLoadingSummaryResultBean = invoiceService.saveGIDFDraft(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping("/dfPendingInvoiceGenerateNewlist")
	public @ResponseBody DfInvoiceResultBean dfPendingInvoiceGenerateNewlist( ) throws Exception {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3790","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		DfInvoiceResultBean invoiceResultBean = new DfInvoiceResultBean();
		invoiceResultBean.setInvoiceGenerateList(invoiceService.dfPendingInvoiceGenerateNewlist() );
		invoiceResultBean.setSuccess(true);
		return invoiceResultBean;
	}
	
	@RequestMapping(value ="/saveGIDFConsolidated" , method = RequestMethod.POST)
	public @ResponseBody DfInvoiceResultBean saveGIDFConsolidated(@RequestBody DfGIBean bean)
	      throws CustomException {
		DfInvoiceResultBean objFinalLoadingSummaryResultBean = new DfInvoiceResultBean();
		try {
			objFinalLoadingSummaryResultBean = invoiceService.saveGIDFConsolidated(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping(value ="/viewGIDFConsolidated" , method = RequestMethod.POST) 
	public @ResponseBody DfGIBean viewGIDFConsolidated(@RequestBody List<DfGIBean> invList)
	      throws CustomException {
		DfGIBean objFinalLoadingSummaryResultBean = new DfGIBean();
		try {
			objFinalLoadingSummaryResultBean = invoiceService.viewGIDFConsolidated(invList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping("/getpayerList")
	public @ResponseBody List<SelectivityBean> getPayerList(@RequestParam("customer") String customer){
		List<SelectivityBean> listnew = new ArrayList<>();
		try {
			listnew = invoiceService.getPayerList(customer);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return listnew;
		
	}
	
	@RequestMapping("/excelExportDFPending")
	public @ResponseBody DfInvoiceResultBean excessExport(@RequestBody DfInvoiceBean objBean) throws Exception{
		DfInvoiceResultBean rBean = new DfInvoiceResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			rBean.setMessage(invoiceService.excessExport(objBean, ConfigurationProps.exportFilesPath, number));
			
			if(rBean.getMessage().equalsIgnoreCase("")) {
			rBean.setFilePath(ConfigurationProps.exportFilesPath);
			rBean.setFileName("DF_Pending_invoices_" + number + ".xlsx");
			rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}
	
	@RequestMapping("/checkInvoiced")
	public @ResponseBody DfInvoiceResultBean checkInvoiced(@RequestBody List<DfGIBean> invList) throws CustomException {
		DfInvoiceResultBean rBean = new DfInvoiceResultBean();
		try {
			rBean = invoiceService.checkInvoiced(invList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
}
