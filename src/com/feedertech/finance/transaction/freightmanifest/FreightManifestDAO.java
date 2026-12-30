package com.feedertech.finance.transaction.freightmanifest;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResultBean;

public interface FreightManifestDAO {

	public List getvessel();
	
	public List getvesselNew();

	public List getslot();

	public List getport(String voyage, String sector, String slot);

	public List getservice();

	public List getvoyage(String vesselId);

	public List getContainersType();

	public List getContainerList(FreightManifestBean freightValue);
	
	public List getContainerListPendingwpr(FreightManifestBean freightValue);

	public List getSlotList(FreightManifestBean freightManifestBean);

	public List getPortList(FreightManifestBean freightManifestBean, FreightManifestResultBean freightManifestReportBean);

	String getServiceForVoyage(String voyageCode);

	double getGeneralInvoiceAmt(FreightManifestBean freightValue);

	List<FreightManifestBean> getAllPort();

	List getmlo(String voyage, List<String> polList, List<String> podList);

	ArrayList getFMCustomerWiseList(FreightManifestBean freightValue);

	List getSubSlot();
	
	public List<CommonUtilityBean> getGeneralInvoiceDetails(FreightManifestBean freightValue);

	public List<FreightManifestReportBean> getContainerListNew(FreightManifestBean freightManifestBean);
	public List<FreightManifestReportBean> getContainerListOld(FreightManifestBean freightManifestBean);
	
	public List<FreightManifestReportBean> getReverseList(FreightManifestBean freightManifestBean);
	
	public List<RevenueBean> getRevenueDetails(FreightManifestBean freightManifestBean);

	
	public List<FreightManifestReportBean> getReverseList1(FreightManifestBean freightManifestBean);

	public List<FreightManifestReportBean> getGroupInvCAList(FreightManifestBean freightManifestBean);

	
	
	//temp
	public List<FreightManifestReportBean> getContainerListRights(FreightManifestBean freightManifestBean);

	public List<CommonUtilityBean> getDebitNoteDetails(FreightManifestBean freightValue);
	
	public FreightManifestResultBean getRevenueReport(FreightManifestBean freightManifestBean);

	public List sectorBasedVessel(String sectorId);

	public LoadingSummaryResultBean getVoyagePortList(String voyageCode, boolean agent, String userPortStr);

	public List<FreightManifestReportBean> getContainerListConsolidated(FreightManifestBean freightManifestBean);

	public ArrayList getPortListConsolidated(FreightManifestBean freightManifestBean,
			FreightManifestResultBean freightManifestReportBean);

	public List<CommonUtilityBean> getGeneralInvoiceDetailsConsolidated(FreightManifestBean freightValue);

	public double getGeneralInvoiceAmtConsolidated(FreightManifestBean freightValue);

	public List<FreightManifestReportBean> getReverseListConsolidated(FreightManifestBean freightManifestBean);

	public List<FreightManifestReportBean> getReverseList1Consolidated(FreightManifestBean freightManifestBean);

	public List<FreightManifestReportBean> getGroupInvCAListConsolidated(FreightManifestBean freightManifestBean);

	public List<CommonUtilityBean> getDebitNoteDetailsConsolidated(FreightManifestBean freightManifestBean);

	public ArrayList getFMCustomerWiseListConsolidated(FreightManifestBean freightManifestBean);
	public ArrayList containerTypeListDAO() throws SQLException ;
 
}
