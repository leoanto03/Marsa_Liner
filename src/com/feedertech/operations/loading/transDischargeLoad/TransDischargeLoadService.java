package com.feedertech.operations.loading.transDischargeLoad;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.operations.loading.transSummary.TransSummaryBean;
import com.feedertech.operations.loading.transSummary.TransSummaryResultBean;

public interface TransDischargeLoadService {
	public TransDischargeLoadResultBean uploadfile(MultipartFile file);

	public List<TransDischargeLoadDtlBean> getDischargeData(TransDischargeLoadBean ibean);

	public String bulkDelete(List<TransDischargeLoadDtlBean> list);

	public String generateExcel(TransSummaryBean bean, String path) throws Exception;

	public List<CommonUtilityBean> getDisRotationNo(String voyage);

	TransSummaryResultBean assignCYfo(TransSummaryResultBean bean);

	TransSummaryResultBean assignFifo(TransSummaryResultBean bean);
	public String insertUploadedData(TransDischargeLoadResultBean rBean);

	public TransDischargeLoadResultBean uploadfileNew(MultipartFile file);

	public String insertUploadedDataNew(TransDischargeLoadResultBean rBean);
	
	public List<TransDischargeLoadDtlBean> getDischargeDataNew(TransDischargeLoadBean ibean);

	public TransDischargeLoadResultBean contMoveUploadfile(MultipartFile file);		
	public List<ContainerMovesBean> getContainerMoves(ContainerMovesBean bean);
	
	public List<TransDischargeLoadDtlBean> getContainer(TransDischargeLoadBean ibean);
	
	public List<SelectivityBean> getSurcharges();
	
	public List<SelectivityBean> getshipmentTermlist();
	
	public void excellexport(ContainerMovesBean bean, String filepath, String fileNme);

	public List<SelectivityBean> getFpodList();
}
