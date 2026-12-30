package com.feedertech.salesmktg.swapDeclarationReport;

import java.util.List;

public interface SwapDeclarationReportDAO {

	public List<SwapDeclarationReportBean> getDFValues(SwapDeclarationReportBean bean);

	public List<SwapDeclarationReportBean> getSWAPValues(SwapDeclarationReportBean bean);

}
