package com.feedertech.finance.controlscreen.documentinfo;

public interface DocumentInfoDAO {

	public DocumentInfoResultBean getLocationList() throws Exception;

	public DocumentInfoBean getSearchList(DocumentInfoBean objInfoBean) throws Exception;

}
