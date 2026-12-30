package com.feedertech.operations.transhipment.misccharges;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
@Service
public class MiscChargesServiceimpl implements MiscChargesService{
	@Autowired
	MiscChargesDAO MiscChargesDAO;

	@Override
	public List<MiscChargesBean> getList()  throws CustomException{
		// TODO Auto-generated method stub
		return MiscChargesDAO.getList();
	}

	@Override
	public MiscChargesBean add(MiscChargesBean MiscChargesBean, String userId)  throws CustomException  {
		// TODO Auto-generated method stub
		return MiscChargesDAO.add(MiscChargesBean,userId);
	}

	@Override
	public MiscChargesResultBean getEdit(String Id) {
		// TODO Auto-generated method stub
		return MiscChargesDAO.getEdit(Id);
	}

	@Override
	public MiscChargesBean update(MiscChargesBean MiscChargesBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return MiscChargesDAO.update(MiscChargesBean,userId);
	}

	@Override
	public boolean delete(String Id) {
		// TODO Auto-generated method stub
		return MiscChargesDAO.delete(Id);
	}


}
