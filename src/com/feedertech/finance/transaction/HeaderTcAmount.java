package com.feedertech.finance.transaction;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;

/**
 * Server side check of the header TC amount of a Cash/Bank Receipt or Payment.
 *
 * The header TC is the amount that moves on the cash/bank account, so it is in that account's
 * currency. Each detail line's TC is in the line's own currency. Adding the line TCs is only
 * right when every line is in the account currency; a USD line added into an AED header posts
 * the USD figure to the AED account. The entry screens do the conversion, but the figure they
 * send is checked again here so that it cannot reach the ledger wrong.
 *
 * A voucher with other-currency lines may still carry a header TC that is neither the peg figure
 * nor the line total: the amount the bank actually moved, at its own rate. That is kept, so long
 * as it is close to the peg figure.
 *
 * Only AED and USD accounts are checked: AED is pegged to USD, so the right figure is certain.
 */
public final class HeaderTcAmount {

	public static final double AED_PER_USD = 3.6725;

	/** Differences up to this are rounding, not a wrong amount. */
	private static final double ROUNDING = 1.0;

	/** Further than this from the peg figure is not a bank rate but a wrong currency. */
	private static final double BANK_RATE_SPREAD = 0.005;

	private HeaderTcAmount() {
	}

	/** Account currency units per USD, or 0 for a currency this check does not cover. */
	public static double pegRate(String accountCurrency) {
		if ("AED".equalsIgnoreCase(trim(accountCurrency))) {
			return AED_PER_USD;
		}
		if ("USD".equalsIgnoreCase(trim(accountCurrency))) {
			return 1.0;
		}
		return 0.0;
	}

	/**
	 * @param accountCurrency currency of the cash/bank account in the account master
	 * @param headerCurrency  header currency sent by the screen
	 * @param headerTc        header TC sent by the screen
	 * @param headerBc        header BC (USD) amount
	 * @param lineCurrencies  currency of every detail line
	 * @param lineTcTotal     the line TCs added together, whatever their currencies
	 * @return the header TC to save in place of the one sent, or null to keep what was sent
	 */
	public static Double correction(String accountCurrency, String headerCurrency, double headerTc, double headerBc,
			Collection<String> lineCurrencies, double lineTcTotal) {
		double rate = pegRate(accountCurrency);
		if (rate == 0.0) {
			return null;
		}
		boolean wrongHeaderCurrency = differs(headerCurrency, accountCurrency);
		boolean mixedLines = false;
		for (String lineCurrency : lineCurrencies) {
			mixedLines = mixedLines || differs(lineCurrency, accountCurrency);
		}
		// Every line in the account currency: the line TCs are the money itself, keep it.
		if (!wrongHeaderCurrency && !mixedLines) {
			return null;
		}
		double expected = round(headerBc * rate);
		if (wrongHeaderCurrency) {
			return expected;
		}
		double off = Math.abs(headerTc - expected);
		boolean lineTcsAdded = Math.abs(headerTc - lineTcTotal) < 0.05;
		if (off <= ROUNDING || (!lineTcsAdded && off <= Math.abs(expected) * BANK_RATE_SPREAD)) {
			return null;
		}
		return expected;
	}

	/** Local (AED) amount that goes with a corrected header TC. */
	public static double localAmount(String accountCurrency, double correctedTc, double headerBc) {
		return "AED".equalsIgnoreCase(trim(accountCurrency)) ? correctedTc : round(headerBc * AED_PER_USD);
	}

	private static boolean differs(String currency, String accountCurrency) {
		return !trim(currency).isEmpty() && !trim(currency).equalsIgnoreCase(trim(accountCurrency));
	}

	private static String trim(String value) {
		return value == null ? "" : value.trim();
	}

	private static double round(double value) {
		return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
	}
}
