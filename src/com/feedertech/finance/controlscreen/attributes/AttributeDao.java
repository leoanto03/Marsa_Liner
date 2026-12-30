package com.feedertech.finance.controlscreen.attributes;

import java.util.List;

public interface AttributeDao {

	List<AttributeBean> getAttributesList();

	boolean saveAttribute(AttributeBean objAttributeBean);

}
