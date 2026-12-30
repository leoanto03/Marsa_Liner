package com.feedertech.operations.oog;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface OOGService {

	List<OOGBean> getDangerousGoodsList();

	OOGResultBean getAutoGenNo();

	OOGResultBean saveDG(OOGBean dgBean,HttpServletRequest request);

	String approve(String id);

	String reject(String id);

	OOGBean getdgDetail(int parseInt);

	OOGBean edit(Integer dgId);

	OOGResultBean updateDG(OOGBean dgBean, HttpServletRequest request);

	OOGResultBean saveasDraftDG(OOGBean dgBean, HttpServletRequest request);

	OOGResultBean updateasreq(OOGBean dgBean, HttpServletRequest request);

	String uploadFile(MultipartFile file) throws CustomException, IOException, Exception;

	String bulkUploadfile(MultipartFile file) throws IOException;

	List<OOGBean> getdetaillist(String voyage, String status);

	OOGResultBean bulkApprove(List<OOGBean> dgBean);

	OOGResultBean bulkApproveReject(List<OOGBean> dgBean);;

}
