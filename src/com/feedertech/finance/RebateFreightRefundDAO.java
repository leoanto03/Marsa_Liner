package com.feedertech.finance;

import java.util.List;

import com.feedertech.commercial.spca.vesselinformation.VesselInformationBean;
import com.feedertech.commercial.spca.vesselinformation.VesselInformationDtlBean;
import com.feedertech.common.model.SelectivityBean;

public interface RebateFreightRefundDAO {
	public List<RebateFreightRefundBean> getRebateFreightRefundList();

	public List<VesselInformationDtlBean> saveVesselInformaiton(VesselInformationBean vesselInformationBean, String userId);

	public VesselInformationBean editVesselInformaiton(int vesselInfoId, String userId);

	public List<VesselInformationDtlBean> updateVesselInformaiton(VesselInformationBean vesselInformationBean, String userId);

	public RebateFreightRefundResultBean getDropDownList(RebateFreightRefundBean rebateFreightRefundBean);

	public boolean saveRebateRefund(RebateFreightRefundBean rebateFreightRefundBean, String userId);

	public List<SelectivityBean> getInvoiceList(String customerCode);

}
