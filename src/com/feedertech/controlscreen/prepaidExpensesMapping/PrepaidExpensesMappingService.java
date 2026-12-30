package com.feedertech.controlscreen.prepaidExpensesMapping;

public interface PrepaidExpensesMappingService {

	PrepaidExpensesMappingResultBean getDropValue();

	PrepaidExpensesMappingResultBean savePreExp(PrepaidExpensesMappingBean objPreExpMappingBean);

	PrepaidExpensesMappingResultBean getList();
	

}
