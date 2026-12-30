package com.feedertech.operations.loading.transModify;

import java.util.List;

public interface TransModifyService {

	public List<TransModifyBean> getTransLegData(TransModifyBean ibean);

	public String deleteData(TransModifyBean bean);

	public List<Object> getDPWTrans(TransModifyBean ibean) ;

	public TransModifyResultBean insertDpw(TransModifyResultBean bean);

	public List<Object> dpwTransNew(TransModifyBean bean);

	public TransModifyResultBean insertDpwNew(TransModifyResultBean bean);

}
