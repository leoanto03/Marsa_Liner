package com.feedertech.finance.transaction.jvaccounts.jvType;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JvTypeServiceImpl implements JvTypeService {

	@Autowired
	JvTypeDao objJvTypeDao;

	@Override
	public List<JvTypeBean> getJVTypeList() {
		return objJvTypeDao.getJVTypeList();
	}

	@Override
	public List<JvTypeBean> getJVPartnerList() {
		return objJvTypeDao.getJVPartnerList();
	}

	@Override
	public boolean saveJvType(JvTypeBean objJvTypeBean) {
		return objJvTypeDao.saveJvType(objJvTypeBean);
	}

	@Override
	public JvTypeBean getJvTypeEditList(String jvTypeCode) {
		return objJvTypeDao.getJvTypeEditList(jvTypeCode);
	}

	@Override
	public boolean updateJvType(JvTypeBean objJvTypeBean) {
		return objJvTypeDao.updateJvType(objJvTypeBean);
	}

	@Override
	public boolean deleteJvType(String jvTypeCode) {
		return objJvTypeDao.deleteJvType(jvTypeCode);
	}

	@Override
	public List<JvTypeBean> getJVTypeNameList() {
		return objJvTypeDao.getJVTypeNameList();
	}

	@Override
	public boolean savejvTypeDefn(JvTypeBean objJvTypeBean) {
		return objJvTypeDao.savejvTypeDefn(objJvTypeBean);
	}

	@Override
	public List<JvTypeBean> getJVTypenDefnList() {
		return objJvTypeDao.getJVTypenDefnList();
	}

	@Override
	public JvTypeBean getJvTypeDefnEditList(String jvTypeDefnCode) {
		return objJvTypeDao.getJvTypeDefnEditList(jvTypeDefnCode);
	}

	@Override
	public boolean updatejvTypeDefn(JvTypeBean objJvTypeBean) {
		return objJvTypeDao.updatejvTypeDefn(objJvTypeBean);
	}

	@Override
	public boolean deleteJvTypeDefn(String jvTypeDefnCode) {
		return objJvTypeDao.deleteJvTypeDefn(jvTypeDefnCode);
	}

}
