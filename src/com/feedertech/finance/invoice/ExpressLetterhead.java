package com.feedertech.finance.invoice;

import org.springframework.web.context.ContextLoader;

import com.lowagie.text.Image;
import com.lowagie.text.PageSize;

/**
 * Marsa Express letterhead for the iText mail PDFs (actual and proforma invoice).
 * The on-screen prints use the same file through expressLetterhead.jspf.
 */
public final class ExpressLetterhead {

	public static final String WEB_PATH = "/img/marsaExpressLetterhead.png";

	private ExpressLetterhead() {
	}

	public static boolean isExpress(InvoiceIssuerProfile profile) {
		return profile != null && "EXPRESS".equalsIgnoreCase(profile.getProfileCode());
	}

	/** Centred across the top of an A4 page, in the band the Marsa Ocean logo uses. */
	public static Image image() throws Exception {
		String path = ContextLoader.getCurrentWebApplicationContext().getServletContext().getRealPath(WEB_PATH);
		Image letterhead = Image.getInstance(path);
		letterhead.scaleToFit(260, 50);
		letterhead.setAbsolutePosition((PageSize.A4.getWidth() - letterhead.getScaledWidth()) / 2,
				PageSize.A4.getHeight() - 8 - letterhead.getScaledHeight());
		letterhead.setAlignment(Image.UNDERLYING);
		return letterhead;
	}
}
