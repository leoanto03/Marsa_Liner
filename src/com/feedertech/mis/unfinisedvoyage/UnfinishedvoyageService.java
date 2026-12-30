package com.feedertech.mis.unfinisedvoyage;




import java.io.IOException;
import java.util.List;




public interface UnfinishedvoyageService {
	
	public UnfinishedvoyageResultBean getrevandcostDetails(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean getviewrevDetails(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean generateviewReportrevenuesummary(UnfinishedvoyageBean bean);

	public UnfinishedvoyageResultBean generateviewReportcostsummary(UnfinishedvoyageBean bean);

	public UnfinishedvoyageResultBean getviewcostDetails(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean generateviewincomeDetails(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean getviewexpenseDetails(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean getSubReportrevenue(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean getSubReportrevenuecomp(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean getSubReportcost(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean getSubReportcostcomp(UnfinishedvoyageBean bean);
	
	public List<UnfinishedvoyageBean> getSubReport(UnfinishedvoyageBean expensesBean);
	
	public List<UnfinishedvoyageBean> getSubReportuf(UnfinishedvoyageBean expensesBean);


	public boolean saverevenue(UnfinishedvoyageResultBean bean);
	
	public boolean saverevenuesum(UnfinishedvoyageResultBean bean);

	public boolean savecossum(UnfinishedvoyageResultBean bean);

	String checkflag(String name,String closedate,String company);

	
	public boolean saveincome(UnfinishedvoyageResultBean bean);
	
	public boolean savecost(UnfinishedvoyageResultBean bean);
	
	public boolean saveexpense(UnfinishedvoyageResultBean bean);
	
	UnfinishedvoyageResultBean barValues(UnfinishedvoyageResultBean dashBrdBean);
	
	UnfinishedvoyageResultBean barValuescost(UnfinishedvoyageResultBean dashBrdBean);

	
	UnfinishedvoyageResultBean yearandmonth(UnfinishedvoyageResultBean dashBrdBean);

	UnfinishedvoyageResultBean flagcheck(UnfinishedvoyageResultBean dashBrdBean);

	public String generateExcelReport(UnfinishedvoyageBean objRequestBean, String path, String number) throws IOException;
	
	public String generateExcelSummaryReport(UnfinishedvoyageBean objRequestBean, String path, String number) throws IOException;
	
	public String generateExcelrevenuesummary(UnfinishedvoyageBean objRequestBean, String path, String number) throws IOException;

	public String generateExcelcostsummary(UnfinishedvoyageBean objRequestBean, String path, String number) throws IOException;

	

	
	public String generateExcelReportComp(UnfinishedvoyageBean objRequestBean, String path, String number) throws IOException;
	
	public String generateExcelReportuf(UnfinishedvoyageBean objRequestBean, String path, String number) throws IOException;

	UnfinishedvoyageResultBean showContainerTable1(UnfinishedvoyageResultBean dashBrdBean);
	
UnfinishedvoyageResultBean showContainerTable2(UnfinishedvoyageResultBean dashBrdBean);
	
	UnfinishedvoyageResultBean showContainerTable3(UnfinishedvoyageResultBean dashBrdBean);
	
	UnfinishedvoyageResultBean showContainerTable4(UnfinishedvoyageResultBean dashBrdBean);
	
	UnfinishedvoyageResultBean showContainerTablecost1(UnfinishedvoyageResultBean dashBrdBean);
	
	UnfinishedvoyageResultBean showContainerTablecost2(UnfinishedvoyageResultBean dashBrdBean);

	UnfinishedvoyageResultBean showContainerTablecost3(UnfinishedvoyageResultBean dashBrdBean);

	UnfinishedvoyageResultBean showContainerTablecost4(UnfinishedvoyageResultBean dashBrdBean);

	
	UnfinishedvoyageResultBean showContainerTablecost5(UnfinishedvoyageResultBean dashBrdBean);

	
	UnfinishedvoyageResultBean showContainerTablecost6(UnfinishedvoyageResultBean dashBrdBean);

	
	UnfinishedvoyageResultBean showContainerTablecost7(UnfinishedvoyageResultBean dashBrdBean);





}

