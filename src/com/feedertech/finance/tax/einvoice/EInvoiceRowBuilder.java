package com.feedertech.finance.tax.einvoice;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Turns one document into rows of the UAE sales template, keyed by the
 * template's column letter.
 *
 * <p>Only mandatory columns, and the conditional ones that apply to our
 * documents, are filled. A mandatory value the system does not hold is left
 * blank and named in the document's "missing" list; it is never guessed.</p>
 */
class EInvoiceRowBuilder {

	static final String TYPE_INVOICE = "380";
	static final String TYPE_INVOICE_OUT_OF_SCOPE = "480";
	static final String TYPE_CREDIT_NOTE = "381";
	static final String TYPE_CREDIT_NOTE_OUT_OF_SCOPE = "81";

	private static final String AED = "AED";

	/** Exchange rates in the system are "currency per 1 USD"; the dirham is pegged at this rate. */
	private static final BigDecimal AED_PER_USD = new BigDecimal("3.6725");

	/** Template's fixed e-invoice addresses for buyers who are not on the e-invoice network. */
	private static final String UAE_BUYER_NOT_REGISTERED = "0235:9900000098";
	private static final String FOREIGN_BUYER_NOT_REGISTERED = "0235:9900000099";

	private static final BigDecimal VAT_PERCENT = new BigDecimal("5");
	private static final BigDecimal VAT_TOLERANCE = new BigDecimal("0.05");

	private static final String SELLER_STATE_COLUMN = "AP";

	private static final String CREDIT_NOTE_SOURCE = "Credit Note";

	/** Template codes for the reason of a credit note. */
	private static final String REASON_CANCELLED = "DL8.61.1.A";
	private static final String REASON_AMOUNT_CHANGED = "DL8.61.1.C";

	/** Remarks saying the billing itself was withdrawn or belongs to someone else, not just its amount. */
	private static final Pattern CANCELLED_REMARKS = Pattern.compile("CANCEL|REVERSAL|BEING REV |WRONG INVOICE|WRONG PAYER"
			+ "|BELONGS TO|NOT LOADED|SKIPPED THE CALL|DUMMY|CORRECTION ADVI[SC]E|ON THE NAME OF|SHALL PAY TO|SPLIT"
			+ "|INV(OICE)? TO BE RAISED TO");

	private static final Map<String, String> VAT_CATEGORY = new HashMap<>();
	private static final Map<String, String> COUNTRY_ISO = new HashMap<>();
	private static final Map<String, String> EMIRATES = new LinkedHashMap<>();

	static {
		for (String sAccount : Arrays.asList("20020023", "10090022")) {
			VAT_CATEGORY.put(sAccount, "S");
		}
		for (String sAccount : Arrays.asList("20020024", "10090028", "10090023")) {
			VAT_CATEGORY.put(sAccount, "Z");
		}
		for (String sAccount : Arrays.asList("20020025", "20020028", "10090025", "10090026")) {
			VAT_CATEGORY.put(sAccount, "O");
		}
		for (String sAccount : Arrays.asList("20020026", "10090027")) {
			VAT_CATEGORY.put(sAccount, "AE");
		}
		VAT_CATEGORY.put("10090024", "E");

		for (String sIso : Locale.getISOCountries()) {
			COUNTRY_ISO.put(new Locale("", sIso).getDisplayCountry(Locale.ENGLISH).toUpperCase(Locale.ENGLISH), sIso);
		}
		// spellings of country_master that differ from the Java names
		COUNTRY_ISO.put("UNITED STATES OF AMERICA", "US");
		COUNTRY_ISO.put("ST VINCENT AND THE GRENADINES", "VC");
		COUNTRY_ISO.put("TURKEY", "TR");
		COUNTRY_ISO.put("VIETNAM", "VN");
		COUNTRY_ISO.put("MYANMAR", "MM");
		COUNTRY_ISO.put("HONG KONG", "HK");

		EMIRATES.put("ABU DHABI", "AUH");
		EMIRATES.put("DUBAI", "DXB");
		EMIRATES.put("SHARJAH", "SHJ");
		EMIRATES.put("UMM AL QUWAIN", "UAQ");
		EMIRATES.put("FUJAIRAH", "FUJ");
		EMIRATES.put("AJMAN", "AJM");
		EMIRATES.put("RAS AL KHAIMAH", "RAK");
	}

	private final Map<String, EInvoiceIssuerBean> issuers;

	EInvoiceRowBuilder(Map<String, EInvoiceIssuerBean> issuers) {
		this.issuers = issuers;
	}

	/** Lines must arrive grouped by document. */
	List<EInvoiceDocBean> build(List<EInvoiceLineBean> lLines, boolean bPayable) {
		Map<String, List<EInvoiceLineBean>> mDocs = new LinkedHashMap<>();
		for (EInvoiceLineBean objLine : lLines) {
			String sKey = objLine.getDocSource() + "|" + objLine.getErpNo();
			if (!mDocs.containsKey(sKey)) {
				mDocs.put(sKey, new ArrayList<EInvoiceLineBean>());
			}
			mDocs.get(sKey).add(objLine);
		}
		List<EInvoiceDocBean> lDocs = new ArrayList<>();
		for (List<EInvoiceLineBean> lDocLines : mDocs.values()) {
			lDocs.add(buildDocument(dropZeroLines(lDocLines), bPayable));
		}
		return lDocs;
	}

	private EInvoiceDocBean buildDocument(List<EInvoiceLineBean> lLines, boolean bPayable) {
		EInvoiceLineBean objFirst = lLines.get(0);
		EInvoiceDocBean objDoc = new EInvoiceDocBean();
		Set<String> missing = objDoc.getMissing();
		Set<String> checks = objDoc.getChecks();

		BigDecimal dNet = BigDecimal.ZERO;
		BigDecimal dVat = BigDecimal.ZERO;
		boolean bAllOutOfScope = true;
		for (EInvoiceLineBean objLine : lLines) {
			dNet = dNet.add(money(objLine.getLineAmount()));
			dVat = dVat.add(money(objLine.getVatAmount()));
			bAllOutOfScope &= "O".equals(VAT_CATEGORY.get(objLine.getVatAccount()));
		}

		// A supplier document with a negative total is the supplier's credit
		// note; the template carries credit notes as positive amounts.
		boolean bNegative = dNet.add(dVat).signum() < 0;
		boolean bCreditNote = CREDIT_NOTE_SOURCE.equals(objFirst.getDocSource()) || bNegative;
		BigDecimal dSign = bNegative ? BigDecimal.ONE.negate() : BigDecimal.ONE;
		dNet = dNet.multiply(dSign);
		dVat = dVat.multiply(dSign);
		BigDecimal dTotal = dNet.add(dVat);

		String sTypeCode = bCreditNote ? (bAllOutOfScope ? TYPE_CREDIT_NOTE_OUT_OF_SCOPE : TYPE_CREDIT_NOTE)
				: (bAllOutOfScope ? TYPE_INVOICE_OUT_OF_SCOPE : TYPE_INVOICE);
		String sCurrency = isoCurrency(objFirst.getCurrency());
		BigDecimal dRateToAed = rateToAed(sCurrency, objFirst.getExchangeRate());
		EInvoiceIssuerBean objMarsa = issuers.get(objFirst.getProfileCode());
		if (objMarsa == null) {
			objMarsa = new EInvoiceIssuerBean();
		}

		objDoc.setDocSource(objFirst.getDocSource());
		objDoc.setErpNo(objFirst.getErpNo());
		objDoc.setDocNo(objFirst.getDocNo());
		objDoc.setDocDate(objFirst.getDocDate());
		objDoc.setTypeCode(sTypeCode);
		objDoc.setCustomerName(clean(objFirst.getCustomerName()));
		objDoc.setPartyName(clean(objFirst.getPartyName()));
		objDoc.setCurrency(sCurrency);
		objDoc.setNetAmount(dNet);
		objDoc.setVatAmount(dVat);
		objDoc.setTotalAmount(dTotal);

		// ---- header, repeated on every line of the document ----
		Map<String, Object> header = new LinkedHashMap<>();
		must(header, "A", tin(objMarsa.getTaxRegistrationNo(), null), "Marsa TIN", missing);
		must(header, "B", clean(objFirst.getDocNo()), bPayable ? "Supplier invoice no." : "Invoice no.", missing);
		header.put("C", sTypeCode);
		must(header, "D", date(objFirst.getDocDate()), bPayable ? "Supplier invoice date" : "Invoice date", missing);
		must(header, "S", sCurrency, "Currency", missing);
		if (!AED.equals(sCurrency)) {
			header.put("T", AED);
			must(header, "U", dRateToAed, "Exchange rate", missing);
		}
		if (bCreditNote) {
			putCreditNoteReason(header, clean(objFirst.getRemarks()), missing, checks);
			must(header, "Q", clean(objFirst.getPrecedingNo()), "Original invoice no. (credit note)", missing);
			must(header, "R", date(objFirst.getPrecedingDate()), "Original invoice date (credit note)", missing);
		}

		if (bPayable) {
			putVendorAsSeller(header, objFirst, missing);
			putMarsaAsBuyer(header, objMarsa, isOutOfScope(sTypeCode), missing);
		} else {
			putMarsaAsSeller(header, objMarsa, missing);
			putPayerAsBuyer(header, objFirst, isOutOfScope(sTypeCode), missing);
		}

		header.put("EG", dNet);
		header.put("FA", dNet);
		header.put("FB", dVat);
		header.put("FC", dTotal);
		header.put("FF", dTotal);
		if (!bCreditNote) {
			must(header, "FG", date(objFirst.getDueDate()), "Payment due date", missing);
			header.put("FM", "30");
			must(header, "FO", bPayable ? clean(objFirst.getPartyBankAccount()) : marsaAccount(objMarsa, sCurrency),
					bPayable ? "Supplier bank account" : "Marsa bank account", missing);
			if (!bPayable && objMarsa.isAgentProfile()) {
				must(header, "FZ", clean(objMarsa.getBeneficiaryName()), "Payee name", missing);
				missing.add("Payee identifier (Eminent)");
			}
		}

		// ---- lines ----
		int nLine = 0;
		for (EInvoiceLineBean objLine : lLines) {
			Map<String, Object> row = new LinkedHashMap<>(header);
			putLine(row, ++nLine, objLine, dSign, sCurrency, dRateToAed, missing, checks);
			objDoc.getTemplateRows().add(row);
		}

		String sPayerTrn = trn(objFirst.getPartyVatNo());
		if (sPayerTrn != null && objFirst.getCustomerTrn() != null && !sPayerTrn.equals(objFirst.getCustomerTrn())) {
			checks.add("TRN differs between Payer and Customer master");
		}
		if (!objFirst.isVerified()) {
			checks.add("Invoice not verified yet");
		}
		if (objFirst.getHeaderTotal() != null
				&& money(objFirst.getHeaderTotal()).abs().subtract(dTotal).abs().compareTo(VAT_TOLERANCE) > 0) {
			checks.add("Lines do not add up to the invoice total");
		}
		if (dTotal.signum() == 0) {
			checks.add("Zero value document");
		}
		return objDoc;
	}

	/** The remarks go in as the note; the reason code is read from their wording. */
	private void putCreditNoteReason(Map<String, Object> header, String sRemarks, Set<String> missing,
			Set<String> checks) {
		if (sRemarks == null) {
			missing.add("Credit note reason code");
			return;
		}
		boolean bCancelled = CANCELLED_REMARKS.matcher(sRemarks.toUpperCase(Locale.ENGLISH)).find();
		header.put("N", bCancelled ? REASON_CANCELLED : REASON_AMOUNT_CHANGED);
		header.put("P", sRemarks);
		checks.add(bCancelled ? "Reason from remarks: Cancelled" : "Reason from remarks: Amount changed");
	}

	private void putLine(Map<String, Object> row, int nLine, EInvoiceLineBean objLine, BigDecimal dSign,
			String sCurrency, BigDecimal dRateToAed, Set<String> missing, Set<String> checks) {
		BigDecimal dNet = money(objLine.getLineAmount()).multiply(dSign);
		BigDecimal dVat = money(objLine.getVatAmount()).multiply(dSign);
		String sCategory = VAT_CATEGORY.get(objLine.getVatAccount());
		if (sCategory == null && CREDIT_NOTE_SOURCE.equals(objLine.getDocSource())) {
			// business rule: a credit note entered without VAT is zero rated
			sCategory = "Z";
			checks.add("VAT not entered - taken as zero rated");
		}
		String sText = clean(objLine.getLineText());
		String sName = clean(objLine.getHeadName());

		row.put("CX", nLine);
		must(row, "CY", sName, "Item name", missing);
		must(row, "CZ", "Freight Invoice".equals(objLine.getDocSource()) && sName != null && sText != null
				? sName + " - " + sText : (sText != null ? sText : sName), "Item description", missing);

		// Each charge is billed as one amount. A price cannot be negative, so a
		// deduction carries the sign on the quantity.
		row.put("DJ", dNet.signum() < 0 ? -1 : 1);
		row.put("DK", "C62");
		row.put("DL", 1);
		row.put("DN", dNet.abs());
		row.put("DP", dNet.abs());
		row.put("EA", dNet);

		must(row, "EC", sCategory, "VAT category (no VAT line entered)", missing);
		if ("S".equals(sCategory)) {
			row.put("ED", VAT_PERCENT);
			BigDecimal dExpected = money(dNet.multiply(VAT_PERCENT).movePointLeft(2));
			if (dExpected.subtract(dVat).abs().compareTo(VAT_TOLERANCE) > 0) {
				checks.add("VAT amount is not 5% of the line");
			}
		} else if ("Z".equals(sCategory) || "AE".equals(sCategory)) {
			row.put("ED", BigDecimal.ZERO);
		}
		if ("AE".equals(sCategory)) {
			missing.add("Reverse charge goods type");
		}
		if ("E".equals(sCategory)) {
			missing.add("VAT exemption reason");
		} else if (sCategory != null && dRateToAed != null) {
			row.put("EH", AED.equals(sCurrency) ? dVat : money(dVat.multiply(dRateToAed)));
		}
	}

	private void putMarsaAsSeller(Map<String, Object> row, EInvoiceIssuerBean objMarsa, Set<String> missing) {
		String sAddress = clean(objMarsa.getHeaderAddress());
		String sEmirate = emirate(sAddress);
		must(row, "X", clean(objMarsa.getIssuerName()), "Marsa company name", missing);
		must(row, "Z", tin(objMarsa.getTaxRegistrationNo(), null), "Marsa e-invoice address", missing);
		must(row, "AA", trn(objMarsa.getTaxRegistrationNo()), "Marsa TRN", missing);
		if (must(row, "AE", clean(objMarsa.getTradeLicenceNo()), "Marsa trade licence no.", missing)) {
			row.put("AG", "TL");
		}
		must(row, "AH", clean(objMarsa.getTradeLicenceAuthority()), "Marsa trade licence authority", missing);
		must(row, "AK", sAddress, "Marsa address", missing);
		must(row, "AN", title(sEmirate), "Marsa city", missing);
		must(row, "AP", EMIRATES.get(sEmirate), "Marsa emirate", missing);
		row.put("AQ", "AE");
	}

	private void putMarsaAsBuyer(Map<String, Object> row, EInvoiceIssuerBean objMarsa, boolean bOutOfScope,
			Set<String> missing) {
		String sAddress = clean(objMarsa.getHeaderAddress());
		String sEmirate = emirate(sAddress);
		must(row, "BD", clean(objMarsa.getIssuerName()), "Marsa company name", missing);
		must(row, "BF", tin(objMarsa.getTaxRegistrationNo(), null), "Marsa e-invoice address", missing);
		must(row, "BG", trn(objMarsa.getTaxRegistrationNo()), "Marsa TRN", missing);
		String sLicence = clean(objMarsa.getTradeLicenceNo());
		if (sLicence != null) {
			row.put("BJ", sLicence);
			row.put("BL", "TL");
			must(row, "BM", clean(objMarsa.getTradeLicenceAuthority()), "Marsa trade licence authority", missing);
		} else if (bOutOfScope) {
			missing.add("Marsa trade licence no.");
		}
		must(row, "BP", sAddress, "Marsa address", missing);
		must(row, "BS", title(sEmirate), "Marsa city", missing);
		must(row, "BU", EMIRATES.get(sEmirate), "Marsa emirate", missing);
		row.put("BV", "AE");
	}

	private void putPayerAsBuyer(Map<String, Object> row, EInvoiceLineBean objLine, boolean bOutOfScope,
			Set<String> missing) {
		String sCountry = countryIso(objLine.getPartyCountry());
		String sTrn = trn(objLine.getPartyVatNo());
		String sTin = tin(objLine.getPartyVatNo(), objLine.getPartyTin());

		must(row, "BD", clean(objLine.getPartyName()), "Payer name", missing);
		if (sTin != null) {
			row.put("BF", sTin);
		} else if ("AE".equals(sCountry)) {
			// allowed by the template, but a UAE customer normally has one
			row.put("BF", UAE_BUYER_NOT_REGISTERED);
			missing.add("Payer TRN / TIN");
		} else if (sCountry != null) {
			row.put("BF", FOREIGN_BUYER_NOT_REGISTERED);
		} else {
			missing.add("Payer e-invoice address");
		}
		if (sTrn != null) {
			row.put("BG", sTrn);
		} else {
			String sOtherId = clean(objLine.getPartyVatNo());
			must(row, "BH", sOtherId != null ? sOtherId : clean(objLine.getPartyCode()), "Payer identifier", missing);
		}
		if (bOutOfScope) {
			missing.add("Payer trade licence no.");
		}
		must(row, "BP", clean(objLine.getPartyAddress()), "Payer address", missing);
		putCity(row, "BS", "BU", objLine, sCountry, "Payer", missing);
		must(row, "BV", sCountry, "Payer country", missing);
	}

	private void putVendorAsSeller(Map<String, Object> row, EInvoiceLineBean objLine, Set<String> missing) {
		String sCountry = countryIso(objLine.getPartyCountry());
		must(row, "X", clean(objLine.getPartyName()), "Supplier name", missing);
		must(row, "Z", tin(objLine.getPartyVatNo(), objLine.getPartyTin()), "Supplier TRN / TIN", missing);
		String sTrn = trn(objLine.getPartyVatNo());
		if (sTrn != null) {
			row.put("AA", sTrn);
		}
		missing.add("Supplier trade licence no. and authority");
		must(row, "AK", clean(objLine.getPartyAddress()), "Supplier address", missing);
		putCity(row, "AN", SELLER_STATE_COLUMN, objLine, sCountry, "Supplier", missing);
		must(row, "AQ", sCountry, "Supplier country", missing);
	}

	/**
	 * City and emirate/state from the master. Where not entered: a UAE party gets
	 * the emirate of its address, else of its area code; any other party gets its
	 * country name (business rule). An unknown emirate stays missing, and so does
	 * the state of a foreign supplier: the seller's column is a list of the seven
	 * emirates only, while the buyer's takes free text.
	 */
	private void putCity(Map<String, Object> row, String sCityColumn, String sStateColumn, EInvoiceLineBean objLine,
			String sCountry, String sParty, Set<String> missing) {
		String sCity = clean(objLine.getPartyCity());
		String sState = clean(objLine.getPartyState());
		if ("AE".equals(sCountry)) {
			String sEmirate = emirate(objLine.getPartyAddress());
			if (sEmirate == null) {
				sEmirate = emirateOfArea(clean(objLine.getPartyArea()));
			}
			if (sCity == null) {
				sCity = title(sEmirate);
			}
			if (sState == null) {
				sState = EMIRATES.get(sEmirate);
			}
		} else if (sCountry != null) {
			String sCountryName = new Locale("", sCountry).getDisplayCountry(Locale.ENGLISH);
			sCity = sCity == null ? sCountryName : sCity;
			if (SELLER_STATE_COLUMN.equals(sStateColumn)) {
				sState = null;
			} else if (sState == null) {
				sState = sCountryName;
			}
		}
		must(row, sCityColumn, sCity, sParty + " city", missing);
		must(row, sStateColumn, sState, sParty + " emirate / state", missing);
	}

	// ------------------------------------------------------------------------
	// helpers
	// ------------------------------------------------------------------------
	private static boolean must(Map<String, Object> row, String sColumn, Object objValue, String sLabel,
			Set<String> missing) {
		if (objValue == null) {
			missing.add(sLabel);
			return false;
		}
		row.put(sColumn, objValue);
		return true;
	}

	private static boolean isOutOfScope(String sTypeCode) {
		return TYPE_INVOICE_OUT_OF_SCOPE.equals(sTypeCode) || TYPE_CREDIT_NOTE_OUT_OF_SCOPE.equals(sTypeCode);
	}

	/** Lines with no amount and no VAT say nothing; kept only if the document has nothing else. */
	private static List<EInvoiceLineBean> dropZeroLines(List<EInvoiceLineBean> lLines) {
		List<EInvoiceLineBean> lKept = new ArrayList<>();
		for (EInvoiceLineBean objLine : lLines) {
			if (money(objLine.getLineAmount()).signum() != 0 || money(objLine.getVatAmount()).signum() != 0) {
				lKept.add(objLine);
			}
		}
		return lKept.isEmpty() ? lLines.subList(0, 1) : lKept;
	}

	private static BigDecimal money(BigDecimal dValue) {
		return dValue == null ? BigDecimal.ZERO : dValue.setScale(2, RoundingMode.HALF_UP);
	}

	/** Dirhams per one unit of the invoice currency, 6 decimals at most (template rule). */
	private static BigDecimal rateToAed(String sCurrency, BigDecimal dRatePerUsd) {
		if (AED.equals(sCurrency)) {
			return BigDecimal.ONE;
		}
		if (dRatePerUsd == null || dRatePerUsd.signum() <= 0) {
			return null;
		}
		return AED_PER_USD.divide(dRatePerUsd, 6, RoundingMode.HALF_UP);
	}

	/** The system's own codes: SRL is the Saudi riyal, SLR the Sri Lankan rupee. */
	private static String isoCurrency(String sCurrency) {
		String sCode = clean(sCurrency);
		if ("SRL".equals(sCode)) {
			return "SAR";
		}
		if ("SLR".equals(sCode)) {
			return "LKR";
		}
		return sCode;
	}

	private static String marsaAccount(EInvoiceIssuerBean objMarsa, String sCurrency) {
		if (objMarsa.isAgentProfile()) {
			return clean(objMarsa.getInrAccount());
		}
		return clean(AED.equals(sCurrency) ? objMarsa.getAedAccount() : objMarsa.getUsdAccount());
	}

	/** A UAE TRN is 15 digits starting with 1; anything else (Indian GSTIN etc.) is not one. */
	private static String trn(String sVatNo) {
		String sDigits = sVatNo == null ? "" : sVatNo.replaceAll("[\\s-]", "");
		return sDigits.matches("1\\d{14}") ? sDigits : null;
	}

	/** The TIN is the first 10 digits of the TRN; one typed in the master wins. */
	private static String tin(String sVatNo, String sMasterTin) {
		String sTyped = sMasterTin == null ? "" : sMasterTin.trim();
		if (sTyped.matches("1\\d{9}")) {
			return sTyped;
		}
		String sTrn = trn(sVatNo);
		return sTrn == null ? null : sTrn.substring(0, 10);
	}

	private static String countryIso(String sCountryName) {
		String sName = clean(sCountryName);
		return sName == null ? null : COUNTRY_ISO.get(sName.toUpperCase(Locale.ENGLISH));
	}

	/** The one emirate named in an address; null when none or several are. */
	private static String emirate(String sAddress) {
		String sText = clean(sAddress);
		if (sText == null) {
			return null;
		}
		sText = sText.toUpperCase(Locale.ENGLISH);
		String sFound = null;
		for (String sEmirate : EMIRATES.keySet()) {
			if (sText.contains(sEmirate)) {
				if (sFound != null) {
					return null;
				}
				sFound = sEmirate;
			}
		}
		return sFound;
	}

	/** Emirate of a master area code (DXB, SHJ, ...); JAL is Jebel Ali, in Dubai. */
	private static String emirateOfArea(String sArea) {
		String sCode = "JAL".equals(sArea) ? "DXB" : sArea;
		for (Map.Entry<String, String> objEmirate : EMIRATES.entrySet()) {
			if (objEmirate.getValue().equals(sCode)) {
				return objEmirate.getKey();
			}
		}
		return null;
	}

	private static String title(String sEmirate) {
		if (sEmirate == null) {
			return null;
		}
		StringBuilder objText = new StringBuilder();
		for (String sWord : sEmirate.split(" ")) {
			objText.append(objText.length() == 0 ? "" : " ").append(sWord.charAt(0))
					.append(sWord.substring(1).toLowerCase(Locale.ENGLISH));
		}
		return objText.toString();
	}

	private static Date date(String sDate) {
		if (sDate == null) {
			return null;
		}
		try {
			return new SimpleDateFormat("dd/MM/yyyy").parse(sDate);
		} catch (ParseException e) {
			return null;
		}
	}

	/** One line of text, or null when there is nothing in it. */
	private static String clean(String sValue) {
		if (sValue == null) {
			return null;
		}
		String sText = sValue.replaceAll("\\s+", " ").trim();
		return sText.isEmpty() ? null : sText;
	}
}
