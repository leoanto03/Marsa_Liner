package com.feedertech.operations.loading.bannedPrefixes;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class BannedPrefixesSerivceImpl implements BannedPrefixesService {
	
	@Autowired
	BannedPrefixesDAO bannedPrefixesDAO;

	@Override
	public BannedPrefixesBean add(BannedPrefixesBean banPrefixes) throws Exception {
		// TODO Auto-generated method stub
		return bannedPrefixesDAO.add(banPrefixes);
	}

	@Override
	public List<BannedPrefixesBean> getList(int limit, int offset) {
		// TODO Auto-generated method stub
		return bannedPrefixesDAO.getlist(limit,offset);
	}

	@Override
	public BannedPrefixesBean edit(String bpId) throws CustomException {
		// TODO Auto-generated method stub
		return bannedPrefixesDAO.getEdit(bpId);
	}

	@Override
	public BannedPrefixesBean update(BannedPrefixesBean banPrefixes) {
		// TODO Auto-generated method stub
		return bannedPrefixesDAO.update(banPrefixes);
	}

	@Override
	public boolean delete(String bpId) {
		// TODO Auto-generated method stub
		return bannedPrefixesDAO.delete(bpId);
	}

}
