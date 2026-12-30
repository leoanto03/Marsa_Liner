package com.feedertech.operations.flexiTank;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface FlexiTankService {

	List<FlexiTankBean> getDangerousGoodsList();

	FlexiTankResultBean getAutoGenNo();

	FlexiTankResultBean saveDG(FlexiTankBean dgBean,HttpServletRequest request);

	String approve(String id);

	String reject(String id);

	FlexiTankBean getdgDetail(int parseInt);

	FlexiTankBean edit(Integer dgId);

	FlexiTankResultBean updateDG(FlexiTankBean dgBean, HttpServletRequest request);

	FlexiTankResultBean saveasDraftDG(FlexiTankBean dgBean, HttpServletRequest request);

	FlexiTankResultBean updateasreq(FlexiTankBean dgBean, HttpServletRequest request);

	String uploadFile(MultipartFile file) throws CustomException, IOException, Exception;

	String bulkUploadfile(MultipartFile file) throws IOException;

	List<FlexiTankBean> getdetaillist(String voyage, String status);

	FlexiTankResultBean bulkApprove(List<FlexiTankBean> dgBean);

	FlexiTankResultBean bulkApproveReject(List<FlexiTankBean> dgBean);;

}
