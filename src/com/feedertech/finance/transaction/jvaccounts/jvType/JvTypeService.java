package com.feedertech.finance.transaction.jvaccounts.jvType;

import java.util.List;

public interface JvTypeService {

	List<JvTypeBean> getJVTypeList();

	List<JvTypeBean> getJVPartnerList();

	boolean saveJvType(JvTypeBean objJvTypeBean);

	JvTypeBean getJvTypeEditList(String jvTypeCode);

	boolean updateJvType(JvTypeBean objJvTypeBean);

	boolean deleteJvType(String jvTypeCode);

	List<JvTypeBean> getJVTypeNameList();

	boolean savejvTypeDefn(JvTypeBean objJvTypeBean);

	List<JvTypeBean> getJVTypenDefnList();

	JvTypeBean getJvTypeDefnEditList(String jvTypeDefnCode);

	boolean updatejvTypeDefn(JvTypeBean objJvTypeBean);

	boolean deleteJvTypeDefn(String jvTypeDefnCode);

}
