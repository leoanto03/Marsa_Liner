package com.feedertech.operation.dpa.tdrconvert;

import java.util.List;

public interface TdrConvertService {
	public List<TdrConvertResultBean> getPortMsgData(TdrConvertBean bean);

	public String convertToSlot(TdrConvertBean bean);

	public String convertToTdr(List<TdrConvertBean> list);

}
