package com.feedertech.commercial.bunkerReport;

public enum BunkerReportConstants {
	SUPPLIERNAME(" vm.vendor_name as supplierName "), GROUPBYSUPPLIER(" vm.vendor_name "), ORDERBYSUPPLIER(" supplierName "), TOTALSUPPLIER(
			"  ''total''::text as total  "), GROUPBYTOTALSUPPLIER(" total "), TOTALOUTERSUPPLIER("  total "),

	VESSELNAME(" vs.VESSEL_NAME as vesselName "), GROUPBYVESSEL(" vs.VESSEL_NAME "), ORDERBYVESSEL(" vesselName "), OWNERVESSEL(
			" and  vs.FLAG = ''S'' "), CHARTERVESSEL(" and vs.FLAG in (''C'',''J'') "), TOTALVESSEL(" ''total1''::text as total1 "), GROUPBYTOTALVESSEL(" total1 "), TOTALOUTERVESSEL(
			" total1 "),

	MONTHNAME("To_char(NOMINATED_DATE,''MON'') as monthname "), GROUPBYMONTH(" To_char(NOMINATED_DATE,''MON'') "), TOTALMONTH(
			" NOMINATED_DATE "), GROUPBYTOTALMONTH(" To_char(NOMINATED_DATE,''MON'') "), TOTALOUTERMONTH(
			" To_char(NOMINATED_DATE,''MON'') AS monthname "),

	AMNT(" SUM(amount) AS amount "), TOTALOUTERAMOUNT(" sum( amount_usd) AS amount "), TOTALAMOUNT(" pd.amount_usd "), QUANTITY(
			" SUM(quantity) as quantity "), TOTALOUTERQUANTITY(" sum(quantity) AS quantity "), TOTALQUANTITY(" case when pd.quantity_delivered=0 then pd.quantity else pd.quantity_delivered end AS quantity "),

	PORT(" port "), GROUPBYPORT(" port "), ORDERBYPORT(" port "), TOTALPORT(" ''total2''::text port "), GROUPBYTOTALPORT(" port "), TOTALOUTERPORT(
			" port "),

	WHERECONDITION("where 1=1 and to_char(NOMINATED_DATE,''YYYY'') = Extract(year FROM SYSDATE) ");

	private String displayName;

	BunkerReportConstants(String displayName) {
		this.displayName = displayName;
	}

	public String displayName() {
		return displayName;
	}

	// Optionally and/or additionally, toString.
	@Override
	public String toString() {
		return displayName;
	}
}
