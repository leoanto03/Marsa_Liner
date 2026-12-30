package com.feedertech.mis.unfinisedvoyage;


import java.io.IOException;
import java.util.List;


public interface UnfinishedvoyageDAO {
	
	public List<UnfinishedvoyageBean> generateExcelReport(UnfinishedvoyageBean objRequestBean) throws IOException, Exception;
	
	

	
	public List<UnfinishedvoyagecostBean> generatecost(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;
	
	public List<UnfinishedvoyagecostBean> generatecostsum(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;
	
	public List<UnfinishedvoyagecostBean> generatecost3shet(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	public List<UnfinishedvoyagecostBean> getvoyage(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	public List<UnfinishedvoyagecostBean> generatecostpoandagnshet(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	
	public List<UnfinishedvoyagecostBean> generatecostsheet2(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	public List<UnfinishedvoyagecostBean> generatecostsheet3(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;
	
	public List<UnfinishedvoyagecostBean> generatecostsheetflssum(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;


	public List<UnfinishedvoyagecostBean> generatecostsheet4(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	public List<UnfinishedvoyagecostBean> generatecostsheet5(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	public UnfinishedvoyageResultBean getrevandcostDetails(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean getviewrevDetails(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean generateviewReportrevenuesummary(UnfinishedvoyageBean bean);

	public UnfinishedvoyageResultBean generateviewReportcostsummary(UnfinishedvoyageBean bean);

	public UnfinishedvoyageResultBean generateviewincomeDetails(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean getviewcostDetails(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean getviewexpenseDetails(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean getSubReportrevenue(UnfinishedvoyageBean bean);
	
	public UnfinishedvoyageResultBean getSubReportrevenuecomp(UnfinishedvoyageBean bean);
	
	public  List<UnfinishedvoyageBean> getSubReportrevenue1(UnfinishedvoyageBean bean);
	
	public  List<UnfinishedvoyageBean> getSubReportrevenue1uf(UnfinishedvoyageBean bean);

	public List<UnfinishedvoyageBean> getSubReport(UnfinishedvoyageBean expensesBean);
	
	public List<UnfinishedvoyageBean> getSubReportuf(UnfinishedvoyageBean expensesBean);


	public UnfinishedvoyageResultBean getSubReportcost(UnfinishedvoyageBean bean);
	public UnfinishedvoyageResultBean getSubReportcostcomp(UnfinishedvoyageBean bean);
	public  List<UnfinishedvoyageBean> getSubReportcost1(UnfinishedvoyageBean bean);
	
	public  List<UnfinishedvoyageBean> getSubReportcost1uf(UnfinishedvoyageBean bean);

	
	public boolean saverevenue(UnfinishedvoyageResultBean bean);
	
	public boolean saverevenuesum(UnfinishedvoyageResultBean bean);

	public boolean savecossum(UnfinishedvoyageResultBean bean);
	
	public String checkflag(String name,String closedate,String company);


	public boolean savecost(UnfinishedvoyageResultBean bean);
	
	
	
public boolean saveincome(UnfinishedvoyageResultBean bean);
	
	public boolean saveexpense(UnfinishedvoyageResultBean bean);
	
	public List<UnfinishedvoyagecostBean> generatecostcomp(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;




	public  List<UnfinishedvoyageBean> getviewincreportDetails(UnfinishedvoyageBean bean) throws IOException, Exception;
	
	public  List<UnfinishedvoyageBean> getviewincreportDetailsuf(UnfinishedvoyageBean bean) throws IOException, Exception;

	public List<UnfinishedvoyagecostBean> generatecostchire(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;
	
	public List<UnfinishedvoyagecostBean> generatecostvlsfo(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	public List<UnfinishedvoyagecostBean> generatecostlsmgo(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	public List<UnfinishedvoyagecostBean> generatecostmgo(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	
	public List<UnfinishedvoyagecostBean> generatecostlsfo(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	
	public List<UnfinishedvoyagecostBean> generatecostinsu(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;
	
	public List<UnfinishedvoyagecostBean> generatecostswap(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	public List<UnfinishedvoyagecostBean> generatecostdf(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	public List<UnfinishedvoyagecostBean> generatecostslot(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;

	public List<UnfinishedvoyagecostBean> generatecostrob(UnfinishedvoyagecostBean objRequestBean) throws IOException, Exception;


	public  List<UnfinishedvoyageBean> getviewexpreportDetails(UnfinishedvoyageBean bean) throws IOException, Exception;
	
	public  List<UnfinishedvoyageBean> getviewexpreportDetailsuf(UnfinishedvoyageBean bean) throws IOException, Exception;

	UnfinishedvoyageResultBean barValues(UnfinishedvoyageResultBean dashBrdBean);
	
	UnfinishedvoyageResultBean barValuescost(UnfinishedvoyageResultBean dashBrdBean);


	UnfinishedvoyageResultBean yearandmonth(UnfinishedvoyageResultBean dashBrdBean);
	
	UnfinishedvoyageResultBean flagcheck(UnfinishedvoyageResultBean dashBrdBean);

	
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
	

	void insertFiles(String swapDec, String filename, String filepath,String closedate,String company);

	void deleteFiles(String name,String company);

	
	UnfinishedvoyageResultBean showContainerTablecost7(UnfinishedvoyageResultBean dashBrdBean);

	
	




}
