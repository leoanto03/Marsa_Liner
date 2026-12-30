package com.feedertech.finance.invoice;

import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;

/**
 * Renders an existing invoice print JSP to a PDF using headless Chrome, so the
 * emailed PDF is generated FROM the print template instead of a hand-maintained
 * iText/HTML clone. Two steps:
 *
 * 1) captureJsp(..) executes the print JSP in-process via RequestDispatcher.include
 *    and captures its rendered HTML to a String. The caller must have already set
 *    the JSP's model objects as request attributes (masterList, middleList, ...).
 *
 * 2) htmlToPdf(..) injects the print-colour fix and shells out to Chrome
 *    (--headless --print-to-pdf) to produce the PDF bytes.
 *
 * Chrome behaviour validated 2026-06-21: background graphics (the yellow header,
 * grey bank rows) only print when print-color-adjust:exact is present; a fresh
 * --user-data-dir is required (otherwise Chrome attaches to a running instance and
 * writes nothing); and the launched process must be waited on.
 */
public final class InvoicePrintPdfRenderer {

	private InvoicePrintPdfRenderer() {
	}

	/** Forces background graphics to print in headless Chrome's --print-to-pdf. */
	private static final String COLOR_FIX =
			"<style>*{-webkit-print-color-adjust:exact;print-color-adjust:exact;}</style>";

	/** Remote Marsa logo the print JSPs reference; inlined so headless Chrome never fetches it at print time. */
	private static final String LOGO_URL = "https://www.marsaocean.com/images/logo.png";

	/** Cached base64 data: URI of the logo (downloaded once per JVM). */
	private static volatile String logoDataUri = null;

	/** Webapp real path of the bundled Poppins font dir (set on first capture); used to register fonts. */
	private static volatile String fontDirRealPath = null;

	/** Fallback Chrome/Chromium locations, used when chrome.binary.path is not set. */
	private static final String[] CHROME_CANDIDATES = {
			"C:/Program Files/Google/Chrome/Application/chrome.exe",
			"C:/Program Files (x86)/Google/Chrome/Application/chrome.exe",
			"C:/Program Files/Microsoft/Edge/Application/msedge.exe",
			"C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe",
			"/usr/bin/google-chrome", "/usr/bin/google-chrome-stable",
			"/usr/bin/chromium-browser", "/usr/bin/chromium",
			"/snap/bin/chromium", "/opt/google/chrome/chrome"
	};

	/**
	 * Execute the JSP in-process and capture its rendered HTML.
	 *
	 * @param dispatcherPath context-relative JSP path,
	 *                       e.g. /views/finance/invoice/printInvoice.jsp
	 */
	public static String captureJsp(HttpServletRequest request, HttpServletResponse response, String dispatcherPath)
			throws ServletException, IOException {
		final CharArrayWriter buffer = new CharArrayWriter();
		final PrintWriter writer = new PrintWriter(buffer);
		HttpServletResponse capturing = new HttpServletResponseWrapper(response) {
			@Override
			public PrintWriter getWriter() {
				return writer;
			}
		};
		request.getRequestDispatcher(dispatcherPath).include(request, capturing);
		writer.flush();
		return buffer.toString();
	}

	/**
	 * Assemble the invoice print model exactly like InvoiceController./print, set it as request
	 * attributes, then capture the matching print JSP to HTML. Single source of the model so the
	 * emailed PDF and the on-screen print never diverge.
	 */
	public static String captureInvoicePrintHtml(HttpServletRequest request, HttpServletResponse response,
		InvoiceService invoiceService, String invoice, String selectedDropDown, UserDetail userDetails) throws Exception {
		String jsp;
		if (selectedDropDown.equals("both")) {
			jsp = "/views/finance/invoice/printInvoice.jsp";
		} else if (selectedDropDown.equals("usd")) {
			jsp = "/views/finance/invoice/printInvoiceUsd.jsp";
		} else if (selectedDropDown.equals("local")) {
			jsp = "/views/finance/invoice/printInvoiceLocal.jsp";
		} else if (selectedDropDown.equals("bothAED")) {
			jsp = "/views/finance/invoice/printInvoiceVAT.jsp";
		} else {
			throw new IllegalArgumentException("Invalid dropdown value: " + selectedDropDown);
		}

		if (fontDirRealPath == null) {
			try {
				fontDirRealPath = request.getServletContext().getRealPath("/fonts");
			} catch (Exception ignore) {
			}
		}
		String usercompcode = userDetails.getCompanyCode();
		String singBankDetailsView = "N";
		String userEmail = userDetails.getEmail();
		String payerForIndiaBankDetails = invoiceService.checkPayerForIndiaBankDetails(invoice);
		if (userDetails.getUserId().matches("E699|E751|E1151|E1229|E1245|E1452|E1349|E1348|E1347")) {
			singBankDetailsView = invoiceService.getPaymentCountry(invoice);
		}
		String compLoc = userDetails.getCompanyCode();
		InvoiceResultBean bean = new InvoiceResultBean();
		bean.setInvoice(invoiceService.printInvoice(invoice, compLoc, selectedDropDown));
		bean.setSearchList(invoiceService.printInvoiceList(invoice, selectedDropDown));
		bean.setBillOfLading(invoiceService.viewBL(bean.getInvoice(), "BL"));
		bean.setPrintBLListDyn(invoiceService.printBL(bean.getInvoice(), "BL"));
		boolean ssi = invoiceService.ssiinvoice(invoice);
		bean.setSlotmessageList(invoiceService.slotmessageList(bean.getInvoice(), bean.getSearchList()));
		boolean polagent = false;
		if (("NSICT".equals(bean.getInvoice().getPol()) || "INMUN".equals(bean.getBillOfLading().getPol()))
			&& userDetails.isAgent()) {
			polagent = true;
		}

		request.setAttribute("masterList", bean.getInvoice());
		request.setAttribute("middleList", bean.getSearchList());
		request.setAttribute("containerList", bean.getSlotmessageList());
		request.setAttribute("billoflading", bean.getBillOfLading());
		request.setAttribute("printBLList", bean.getPrintBLListDyn());
		request.setAttribute("ssiinvoice", ssi);
		request.setAttribute("payerIndia", payerForIndiaBankDetails);
		request.setAttribute("userCompany", usercompcode);
		request.setAttribute("singBankDetailsView", singBankDetailsView);
		request.setAttribute("agent", userDetails.isAgent());
		request.setAttribute("polagent", polagent);
		request.setAttribute("Email", userEmail);
		return captureJsp(request, response, jsp);
	}

		/** Convert a full HTML document to PDF bytes using the pure-Java openhtmltopdf renderer
	 *  (renders in-process via PDFBox - no native binary, nothing installed on the server). */
	public static byte[] htmlToPdf(String html) throws IOException, InterruptedException {
		html = inlineLogo(html);
		html = injectPdfCss(html);
		// openhtmltopdf needs well-formed XHTML; jsoup (already on the classpath) tidies the legacy print markup.
		org.jsoup.nodes.Document doc = org.jsoup.Jsoup.parse(html);
		doc.outputSettings().syntax(org.jsoup.nodes.Document.OutputSettings.Syntax.xml);
		doc.outputSettings().charset("UTF-8");
		// openhtmltopdf XML parser only knows the 5 XML entities; emit &#160; etc. instead of named &nbsp;.
		doc.outputSettings().escapeMode(org.jsoup.nodes.Entities.EscapeMode.xhtml);
		moveHeaderBoxesToRowCells(doc);
		String xhtml = doc.html();

		// Reverted 2026-06-27 with the invoice mail-PDF feature: openhtmltopdf/pdfbox removed from
		// pom.xml, so the renderer no longer generates PDF. Returns empty bytes (this path is now
		// unused). See memory: invoice-mail-pdf-revert-notes.
		/*
		java.io.ByteArrayOutputStream os = new java.io.ByteArrayOutputStream();
		com.openhtmltopdf.pdfboxout.PdfRendererBuilder builder = new com.openhtmltopdf.pdfboxout.PdfRendererBuilder();
		builder.useFastMode();
		builder.withHtmlContent(xhtml, null);
		builder.toStream(os);
		registerFonts(builder);
		builder.run();
		return os.toByteArray();
		*/
		return new byte[0];
	}

	/**
	 * PDF-only header-box fix (the on-screen /print JSP is deliberately left untouched). openhtmltopdf
	 * honors the inner header tables' border=1 attribute and sizes each box to its own content, so the
	 * taller customer block makes its box run lower than the payer's. Move the border off the
	 * content-sized inner tables onto their parent row-cells - cells in one <tr> are always equal height
	 * in every renderer - so the two boxes come out matched. The two header inner tables are the only
	 * ones carrying height=140px. (See: openhtmltopdf honors HTML attributes over conflicting CSS, so
	 * this must be done by editing the attribute here, not via injectPdfCss.)
	 */
	private static void moveHeaderBoxesToRowCells(org.jsoup.nodes.Document doc) {
		try {
			for (org.jsoup.nodes.Element innerTable : doc.select("table[height=140px]")) {
				innerTable.removeAttr("border");
				org.jsoup.nodes.Element cell = innerTable.parent();
				if (cell != null && "td".equalsIgnoreCase(cell.tagName())) {
					String st = cell.attr("style");
					cell.attr("style", (st == null || st.isEmpty() ? "" : st + ";") + "border:1px solid black");
				}
			}
		} catch (Throwable t) {
			t.printStackTrace();
		}
	}

	/** Register an Arial-metric font (the layout is built for Arial width) for the print font families. */
	/* Reverted 2026-06-27 with the invoice mail-PDF feature (openhtmltopdf removed from pom). See memory: invoice-mail-pdf-revert-notes.
	private static void registerFonts(com.openhtmltopdf.pdfboxout.PdfRendererBuilder builder) {
		try {
			String bundled = fontDirRealPath;
			String[][] sets = {
				{ path(bundled, "LiberationSans-Regular.ttf"), path(bundled, "LiberationSans-Bold.ttf"), path(bundled, "LiberationSans-Italic.ttf"), path(bundled, "LiberationSans-BoldItalic.ttf") },
				{ "C:/Windows/Fonts/arial.ttf", "C:/Windows/Fonts/arialbd.ttf", "C:/Windows/Fonts/ariali.ttf", "C:/Windows/Fonts/arialbi.ttf" },
				{ "/usr/share/fonts/truetype/liberation/LiberationSans-Regular.ttf", "/usr/share/fonts/truetype/liberation/LiberationSans-Bold.ttf", "/usr/share/fonts/truetype/liberation/LiberationSans-Italic.ttf", "/usr/share/fonts/truetype/liberation/LiberationSans-BoldItalic.ttf" }
			};
			String[] families = { "Arial", "Helvetica", "Verdana", "sans-serif", "Times New Roman", "Times", "Bookman Old Style" };
			com.openhtmltopdf.outputdevice.helper.BaseRendererBuilder.FontStyle NORMAL = com.openhtmltopdf.outputdevice.helper.BaseRendererBuilder.FontStyle.NORMAL;
			com.openhtmltopdf.outputdevice.helper.BaseRendererBuilder.FontStyle ITALIC = com.openhtmltopdf.outputdevice.helper.BaseRendererBuilder.FontStyle.ITALIC;
			for (String[] set : sets) {
				if (set[0] == null) {
					continue;
				}
				java.io.File reg = new java.io.File(set[0]);
				if (!reg.exists()) {
					continue;
				}
				java.io.File bold = set[1] != null ? new java.io.File(set[1]) : null;
				java.io.File ital = set[2] != null ? new java.io.File(set[2]) : null;
				java.io.File bi = set[3] != null ? new java.io.File(set[3]) : null;
				for (String family : families) {
					builder.useFont(reg, family, 400, NORMAL, true);
					if (bold != null && bold.exists()) {
						builder.useFont(bold, family, 700, NORMAL, true);
					}
					if (ital != null && ital.exists()) {
						builder.useFont(ital, family, 400, ITALIC, true);
					}
					if (bi != null && bi.exists()) {
						builder.useFont(bi, family, 700, ITALIC, true);
					}
				}
				return;
			}
		} catch (Throwable t) {
			t.printStackTrace();
		}
	}
	*/

	/** Null-safe join of a dir and a filename for the font candidate table. */
	private static String path(String dir, String name) {
		return dir == null ? null : new java.io.File(dir, name).getAbsolutePath();
	}

	/** Inject CSS that works around openhtmltopdf layout quirks (it lays out the print template's
	 *  browser-tolerant HTML differently than a browser). Add targeted rules here as issues surface. */
	private static String injectPdfCss(String html) {
		String css = "<style>"
			// height="100%" on the header-box cells collapses to 0 in openhtmltopdf -> charges overlap the boxes
			+ "[height='100%']{height:auto !important;}"
			// both header boxes are height=140px; force it via CSS so openhtmltopdf gives them equal height
			+ "[height='140px']{height:140px !important;}"
			// tighten line spacing + cell padding so the bank-details rows fit on page 1
			+ "*{line-height:1.1 !important;}"
			+ "td,th{padding-top:0 !important;padding-bottom:0 !important;}"
		+ "</style>";
		int head = html.indexOf("</head>");
		if (head >= 0) {
			return html.substring(0, head) + css + html.substring(head);
		}
		return css + html;
	}

	/** Swap the remote logo URL for an inlined data: URI so the PDF logo always renders. */
	private static String inlineLogo(String html) {
		if (html == null || html.indexOf(LOGO_URL) < 0) {
			return html;
		}
		String dataUri = resolveLogoDataUri();
		if (dataUri == null) {
			return html;
		}
		return html.replace(LOGO_URL, dataUri);
	}

	/** Download the logo once and cache it as a data: URI; returns null (leaving the URL) on failure. */
	private static String resolveLogoDataUri() {
		String cached = logoDataUri;
		if (cached != null) {
			return cached;
		}
		InputStream in = null;
		try {
			java.net.URLConnection con = new java.net.URL(LOGO_URL).openConnection();
			con.setConnectTimeout(8000);
			con.setReadTimeout(8000);
			in = con.getInputStream();
			java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
			byte[] buf = new byte[8192];
			int n;
			while ((n = in.read(buf)) != -1) {
				bos.write(buf, 0, n);
			}
			cached = "data:image/png;base64," + java.util.Base64.getEncoder().encodeToString(bos.toByteArray());
			logoDataUri = cached;
			return cached;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		} finally {
			if (in != null) {
				try {
					in.close();
				} catch (IOException ignored) {
				}
			}
		}
	}

	private static String injectColorFix(String html) {
		int headEnd = html.indexOf("</head>");
		if (headEnd >= 0) {
			return html.substring(0, headEnd) + COLOR_FIX + html.substring(headEnd);
		}
		return COLOR_FIX + html;
	}

	private static String toFileUrl(File file) {
		String abs = file.getAbsolutePath().replace('\\', '/');
		return abs.startsWith("/") ? ("file://" + abs) : ("file:///" + abs);
	}

	private static String resolveChromeBinary() {
		String configured = ConfigurationProps.chromePath;
		if (configured != null && configured.trim().length() > 0) {
			return configured.trim();
		}
		for (String candidate : CHROME_CANDIDATES) {
			if (new File(candidate).exists()) {
				return candidate;
			}
		}
		return "chrome";
	}

	private static void drain(InputStream in) {
		try {
			byte[] buf = new byte[4096];
			while (in.read(buf) != -1) {
				// discard Chrome's diagnostic output so the process never blocks on a full pipe
			}
		} catch (IOException ignored) {
		}
	}

	private static void deleteQuietly(File file) {
		if (file == null || !file.exists()) {
			return;
		}
		File[] children = file.listFiles();
		if (children != null) {
			for (File child : children) {
				deleteQuietly(child);
			}
		}
		file.delete();
	}
}
