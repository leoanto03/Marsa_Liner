package com.feedertech.finance.controlscreen.documentinfo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DocumentInfoServiceImpl implements DocumentInfoService {

	@Autowired
	DocumentInfoDAO objDocumentInfoDAO;

	@Override
	public DocumentInfoResultBean getLocationList() throws Exception {
		return objDocumentInfoDAO.getLocationList();
	}

	@Override
	public DocumentInfoBean getSearchList(DocumentInfoBean objInfoBean) throws Exception {
		return objDocumentInfoDAO.getSearchList(objInfoBean);
	}

}
