package com.feedertech.commercial.bunkerRequestDetailedReport;

import java.io.IOException;

public interface BunkerReqDetailReprtService {

	public String generateExcelReport(BunkerReqDetailReprtBean objRequestBean, String path, String number) throws IOException;

}
