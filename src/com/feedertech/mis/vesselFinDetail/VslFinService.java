package com.feedertech.mis.vesselFinDetail;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;


public interface VslFinService {

	public List<VslFinBean> getList(VslFinBean list) throws CustomException;

	public VslFinResultBean uploadFile(MultipartFile file) throws Exception;

	public VslFinResultBean delete(String uId);

	public VslFinResultBean edit(String uId);

}
