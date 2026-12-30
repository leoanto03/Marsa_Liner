package com.feedertech.danaos.migratedlpo;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class migratedlpoResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<migratedlpoBean> lmigratedlpoResultBean;

	public void setlmigratedlpoResultBean(List<migratedlpoBean> lmigratedlpoResultBean) {
		this.lmigratedlpoResultBean = lmigratedlpoResultBean;
	}

	public List<migratedlpoBean> getlmigratedlpoResultBean() {
		return lmigratedlpoResultBean;
	}

}
