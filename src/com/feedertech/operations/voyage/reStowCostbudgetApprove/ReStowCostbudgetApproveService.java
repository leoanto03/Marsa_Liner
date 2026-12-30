package com.feedertech.operations.voyage.reStowCostbudgetApprove;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.common.util.CustomException;
import com.feedertech.operations.dangerousGoods.DangerousGoodsResultBean;

public interface ReStowCostbudgetApproveService {

	public List<ReStowCostbudgetApproveBean> getreStowCosttariffrate(
			ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean);

	public ReStowCostbudgetApproveResultBean savereStowCostbudgetApprove(
			ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean, HttpServletRequest request)  throws Exception;

	public void insertFiles(String quotation, String originalFilename, String filepath);

	public ReStowCostbudgetApproveBean getReStowCostView(String reStowCostNo);

	public ReStowCostbudgetApproveResultBean approveFirstLevel(ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean, HttpServletRequest request) throws CustomException;

	public ReStowCostbudgetApproveResultBean rejectFirstLevel(ReStowCostbudgetApproveBean bean, HttpServletRequest request) throws CustomException;

	public List<ReStowCostbudgetApproveBean> getReStowCostbudgetApproveList(int limit, int offset) throws Exception;

	public List<ReStowCostbudgetApproveBean> getAllocatedInfo(ReStowCostbudgetApproveBean reStowCostbudgetApproveBean);

	public void reStowCostbudgetApproveExportExcel(String rstcFilesPath, ReStowCostbudgetApproveBean reStowCostbudgetApproveBean);

	public ReStowCostbudgetApproveResultBean getValidPortList();

	public reStowStatisticsBean reStowStatscnt(reStowStatisticsBean objRequestBean);

	public ReStowCostbudgetApproveResultBean getreStowforAprRejStats(reStowStatisticsBean objRequestBean);

}
