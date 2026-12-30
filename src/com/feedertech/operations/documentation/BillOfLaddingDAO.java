package com.feedertech.operations.documentation;

import java.util.List;

public interface BillOfLaddingDAO {

	boolean updatebillooladding(BillOfLaddingBean objBlNo);

	BillOfLaddingResultBean editbillofladding(String blNO);

	BillOfLaddingResultBean getShipperList();

	List<BillOfLaddingBean> getbillOfLaddingList(BillOfLaddingBean objBill);
	
	BillOfLaddingResultBean getBlno(String formCode);

}
