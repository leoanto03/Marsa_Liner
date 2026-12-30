
package com.feedertech.reports.finance.profitandlossstate;

import java.util.List;
import java.util.Map;

public interface ProfitAndLossStateDAO {

	List<ProfitAndLossStateBean> getWeekList();
	
	List<ProfitAndLossStateBean> getWeeklistmonthwise(String vessel);
	
	List<ProfitAndLossStateBean> getVesselList(ProfitAndLossStateBean value);
	
	List<ProfitAndLossStateBean> getSectorList(ProfitAndLossStateBean value);
	
	List<ProfitAndLossStateBean> getSectorlistall();
	
	List<ProfitAndLossStateBean> getvoyagelist(ProfitAndLossStateBean value);
	
	List<ProfitAndLossStateBean> getvoyagelistsectorwise(String vessel);
	
	ProfitLossStateResultBean countcheck(ProfitAndLossStateBean objProfitAndLossBean);
	
	ProfitLossStateResultBean save(ProfitAndLossStateBean objProfitAndLossBean);


	
	
	
Map<String , ProfitAndLossStateBean> getProfitLossReportList(ProfitAndLossStateBean objProfitAndLossBean);
	
	public List <Map<String,Object>>  getReportPL(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLinc(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLsectorcompExcel(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLsectorcompExcelCumulative(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincsectorcompExcel(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincsectorcompExcelCumulative(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  viewcompExcel(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  viewcompExcelCumulative(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  viewcompExcelno(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  viewcompExcelno1(ProfitAndLossStateBean objSOACustomerBean);

	
	public List <Map<String,Object>>  viewcompExcelnoCumulative(ProfitAndLossStateBean objSOACustomerBean); 
	
	public List <Map<String,Object>>  getReportPLincvoy(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincvoytot(ProfitAndLossStateBean objSOACustomerBean);
	public String  getReportPLincexptotsectotsec(ProfitAndLossStateBean objSOACustomerBean);
	public List <Map<String,Object>>  getReportPLexp(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpadminwise(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpvoyadminwise(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpvoycompadminwise(ProfitAndLossStateBean objSOACustomerBean);

	public List <Map<String,Object>>  getReportPLexpadmin(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpvoy(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpvoytot(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpsectorcompExcel(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpsectorcompExcelCumulative(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLsectorcompexpadminwise(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLsectorcompexpadminwiseCumulative(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLinctotectorcompsec(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLinctotectorcompsecCumulative(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexptotectorcompsec(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexptotectorcompsecCumulative(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincexptotectorcompsec(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincexptotectorcompsecCumulative(ProfitAndLossStateBean objSOACustomerBean);
	
	
	public List <Map<String,Object>>  getReportPLPsect(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLPsectCumulative(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincexpvoytot(ProfitAndLossStateBean objSOACustomerBean);
	public String  getReportPLincexpvoytotvoy(ProfitAndLossStateBean objSOACustomerBean);
	
	public String  getReportPLincexptotsectotectorcompsec(ProfitAndLossStateBean objSOACustomerBean);
	
	public String  getReportPLincexptotsectotectorcompsec_second_sheet(ProfitAndLossStateBean objSOACustomerBean);
	
	public String  getReportPLincexptotsectotectorcompsec_second_sheet_Cumulative(ProfitAndLossStateBean objSOACustomerBean);
		
	public String  getReportPLincexptotsectotectorcompsecCumulative(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincexptotsectotectorcompsecwise(ProfitAndLossStateBean objSOACustomerBean);

	
	
public List <Map<String,Object>>  getReportPLinctotsec(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexptotsec(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincexptotsec(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLvoy(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLvoywise(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincvoywise(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpvoywise(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincvoytotwise(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpvoytotwise(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincexpvoytotwise(ProfitAndLossStateBean objSOACustomerBean);
	public String  getReportPLincexpvoytotwisevoy(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLvoywise1(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLvoywise111(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLvoywise11(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincvoywise1(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLincvoywise11(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpvoywise1(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpvoywise11(ProfitAndLossStateBean objSOACustomerBean);
	public List <Map<String,Object>>  getReportPLexpvoywise3(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpvoywise4(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpvoywise41(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  getReportPLexpvoywise42(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  viewFinalTotal(ProfitAndLossStateBean objSOACustomerBean);
	
	public List <Map<String,Object>>  viewFinalTotalCumulative(ProfitAndLossStateBean objSOACustomerBean);

	ProfitLossStateResultBean countcheckaccount(ProfitAndLossStateBean objProfitAndLossBean);

	ProfitLossStateResultBean countcheckaccountvoyage(ProfitAndLossStateBean objProfitAndLossBean);


	/*public List <Map<String,Object>>  getReportPL3(ProfitAndLossStateBean objSOACustomerBean);*/

	/*List<ProfitAndLossBean> generatePLReport(ProfitAndLossBean objProfitAndLossBean);

	List<ProfitAndLossBean> generatePLReportDtl(ProfitAndLossBean objProfitAndLossBean);

	List<ProfitAndLossBean> generatePLReportAHDtl(ProfitAndLossBean objProfitAndLossBean);

	Map<String , ProfitAndLossBean> getProfitLossReportList(ProfitAndLossBean objProfitAndLossBean);
	
	public List<ProfitAndLossBean> getReportPL(ProfitAndLossBean objSOACustomerBean);*/


}
