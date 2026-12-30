package com.feedertech.finance.tax.einvoice;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service("eInvoiceExportServiceImpl")
public class EInvoiceServiceImpl implements EInvoiceService {

	static final String TYPE_PAYABLE = "AP";

	private static final String TEMPLATE = "einvoice/Sales_Template_UAE.xlsx";

	private static final String EXPRESS_PROFILE = "EXPRESS";

	@Autowired
	private EInvoiceDAO objEInvoiceDAO;

	@Value("${einvoice.marsa.tradelicence.no:}")
	private String marsaLicenceNo;

	@Value("${einvoice.marsa.tradelicence.authority:}")
	private String marsaLicenceAuthority;

	@Value("${einvoice.express.tradelicence.no:}")
	private String expressLicenceNo;

	@Value("${einvoice.express.tradelicence.authority:}")
	private String expressLicenceAuthority;

	@Override
	public EInvoiceResultBean getDocuments(EInvoiceBean objEInvoiceBean) throws CustomException {
		EInvoiceResultBean objResultBean = new EInvoiceResultBean();
		objResultBean.setDocuments(buildDocuments(objEInvoiceBean));
		objResultBean.setMissingSummary(summarise(objResultBean.getDocuments()));
		objEInvoiceDAO.logActivity("VIEW");
		return objResultBean;
	}

	@Override
	public String exportExcel(String sFilePath, EInvoiceBean objEInvoiceBean) throws CustomException {
		List<EInvoiceDocBean> lDocs = buildDocuments(objEInvoiceBean);
		if (lDocs.isEmpty()) {
			throw new CustomException("No invoices found for this period");
		}
		String sFileName = "E_Invoice_" + (isPayable(objEInvoiceBean) ? "AP" : "AR") + "_"
				+ new SimpleDateFormat("dd_MMM_yyyy_HH_mm_ss").format(new Date()) + ".xlsx";
		new File(sFilePath).mkdirs();
		try (InputStream objTemplate = new ClassPathResource(TEMPLATE).getInputStream();
				OutputStream objOut = new FileOutputStream(new File(sFilePath, sFileName))) {
			new EInvoiceExcelWriter().write(objTemplate, lDocs, objOut);
		} catch (IOException e) {
			e.printStackTrace();
			throw new CustomException("Error in E-Invoice Export - Excel");
		}
		objEInvoiceDAO.logActivity("Export Excel");
		return sFileName;
	}

	private List<EInvoiceDocBean> buildDocuments(EInvoiceBean objEInvoiceBean) throws CustomException {
		boolean bPayable = isPayable(objEInvoiceBean);
		List<EInvoiceLineBean> lLines = bPayable ? objEInvoiceDAO.getPayableLines(objEInvoiceBean)
				: objEInvoiceDAO.getReceivableLines(objEInvoiceBean);
		return new EInvoiceRowBuilder(getIssuers()).build(lLines, bPayable);
	}

	private boolean isPayable(EInvoiceBean objEInvoiceBean) {
		return TYPE_PAYABLE.equalsIgnoreCase(objEInvoiceBean.getInvoiceType());
	}

	private Map<String, EInvoiceIssuerBean> getIssuers() throws CustomException {
		Map<String, EInvoiceIssuerBean> mIssuers = new HashMap<>();
		for (EInvoiceIssuerBean objIssuer : objEInvoiceDAO.getIssuers()) {
			boolean bExpress = EXPRESS_PROFILE.equals(objIssuer.getProfileCode());
			objIssuer.setTradeLicenceNo(bExpress ? expressLicenceNo : marsaLicenceNo);
			objIssuer.setTradeLicenceAuthority(bExpress ? expressLicenceAuthority : marsaLicenceAuthority);
			mIssuers.put(objIssuer.getProfileCode(), objIssuer);
		}
		return mIssuers;
	}

	/** Missing fields with the number of documents each affects, most frequent first. */
	private List<EInvoiceMissingBean> summarise(List<EInvoiceDocBean> lDocs) {
		Map<String, EInvoiceMissingBean> mCounts = new LinkedHashMap<>();
		for (EInvoiceDocBean objDoc : lDocs) {
			for (String sField : objDoc.getMissing()) {
				EInvoiceMissingBean objCount = mCounts.get(sField);
				if (objCount == null) {
					objCount = new EInvoiceMissingBean();
					objCount.setFieldName(sField);
					mCounts.put(sField, objCount);
				}
				objCount.setDocumentCount(objCount.getDocumentCount() + 1);
			}
		}
		List<EInvoiceMissingBean> lSummary = new ArrayList<>(mCounts.values());
		Collections.sort(lSummary, new Comparator<EInvoiceMissingBean>() {
			@Override
			public int compare(EInvoiceMissingBean a, EInvoiceMissingBean b) {
				return b.getDocumentCount() - a.getDocumentCount();
			}
		});
		return lSummary;
	}
}
