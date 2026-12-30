package com.feedertech.controlscreen.prepaidExpensesMapping;

public interface PrepaidExpensesMappingDAO {

	PrepaidExpensesMappingResultBean getDropValue();

	PrepaidExpensesMappingResultBean savePreExp(PrepaidExpensesMappingBean objPreExpMappingBean);

	PrepaidExpensesMappingResultBean getList();

}
