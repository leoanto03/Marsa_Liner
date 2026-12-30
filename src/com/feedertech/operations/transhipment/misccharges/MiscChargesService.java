package com.feedertech.operations.transhipment.misccharges;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface MiscChargesService {
	List<MiscChargesBean> getList()  throws CustomException;

	MiscChargesBean add(MiscChargesBean MiscChargesBean, String userId)  throws CustomException ;

	MiscChargesResultBean getEdit(String Id);

	MiscChargesBean update(MiscChargesBean MiscChargesBean, String userId) throws CustomException;

	boolean delete(String Id);

	
	
}
