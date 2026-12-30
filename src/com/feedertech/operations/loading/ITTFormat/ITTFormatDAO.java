package com.feedertech.operations.loading.ITTFormat;

import java.util.List;


public interface ITTFormatDAO {
	public boolean checkVoyage(String voyage);
	public ITTFormatResultBean insert(List<ITTFormatBean> list,ITTFormatResultBean bean);
	public List<ITTFormatBean> list(ITTFormatBean bean);
	public ITTFormatResultBean bulkDelete(List<ITTFormatBean> littformatBean);
}
