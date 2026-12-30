package com.feedertech.finance.controlscreen.safeenMloMap;

public interface SafeenMloMapDAO {

	SafeenMloMapResultBean getMloList();

	SafeenMloMapResultBean saveMloMap(SafeenMloMapBean objBean);

	SafeenMloMapResultBean getList();

}
