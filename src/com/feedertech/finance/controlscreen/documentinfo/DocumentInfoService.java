package com.feedertech.finance.controlscreen.documentinfo;

public interface DocumentInfoService {

	public DocumentInfoResultBean getLocationList() throws Exception;

	public DocumentInfoBean getSearchList(DocumentInfoBean objInfoBean) throws Exception;

}
