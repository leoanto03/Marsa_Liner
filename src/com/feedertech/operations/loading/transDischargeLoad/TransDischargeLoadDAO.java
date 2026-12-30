package com.feedertech.operations.loading.transDischargeLoad;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.operations.loading.transSummary.TransSummaryResultBean;

public interface TransDischargeLoadDAO {

	TransDischargeUploadAlertBean TSuploadFile(TransDischargeLoadBean bean, ArrayList detailList, String userId,String uploadType);

	public List<TransDischargeLoadDtlBean> getDischargeData(TransDischargeLoadBean ibean);

	public String bulkDelete(List<TransDischargeLoadDtlBean> list, String userId);

	public int checkRotation(String voyageCode, String Port, String rotatNumber) throws Exception;

	public List<CommonUtilityBean> getDisRotationNo(String voyage);

	TransSummaryResultBean assignCYfo(TransSummaryResultBean bean);

	TransSummaryResultBean assignFifo(TransSummaryResultBean bean);

	public String getAgentEmailId(String findemail);

	public String getcheckPlayerisexists(String payer);

	public String getcheckSlotisexists(String subslot);
	public int checkTblexists(TransDischargeLoadDtlBean  bean);
	public int checkBlexists(TransDischargeLoadDtlBean  bean);
	public int checkRotationNextLeg(TransDischargeLoadDtlBean  bean) ;
	public int checkContainerexists(TransDischargeLoadDtlBean  bean);

	List<TransDischargeLoadDtlBean> getDischargeDataNew(TransDischargeLoadBean ibean);
	
	TransDischargeUploadAlertBean TSuploadFileNew(TransDischargeLoadBean bean, ArrayList detailList, String userId);

	public int checkTblexistsWithQty(TransDischargeLoadDtlBean bkg);
	
	public int checkTblexistsWithQtyBundle(TransDischargeLoadDtlBean bkg);
	public TransDischargeLoadResultBean insertContainerMoves(List  list,String filename,String filepath) ;
	public List<ContainerMovesBean> getContainerMoves(ContainerMovesBean bean);
	
	public void checkTGXLine( ArrayList detailList, String userId);

	public int checkficycntrinfls(TransDischargeLoadDtlBean  bean);
	
	public List<TransDischargeLoadDtlBean> getContainer(TransDischargeLoadBean ibean);
	
	public List<SelectivityBean> getSurcharges();
	
	public List<SelectivityBean> getshipmentTermlist();

	public List<SelectivityBean> getFpodList();
}
