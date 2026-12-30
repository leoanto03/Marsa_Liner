package com.feedertech.salesmktg.portiso;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PortIsoServiceImpl implements PortIsoService {
	@Autowired
	PortIsoDAO portdao;

	@Override
	public PortIsoResultBean saveportiso(PortIsoBean portBean) throws Exception {
		// TODO Auto-generated method stub
		return portdao.saveportiso(portBean);
	}

	@Override
	public List<PortIsoBean> gettwoportlist(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return portdao.gettwoportlist(limit, offset);
	}

	@Override
	public boolean delete(String qppid) throws Exception {
		// TODO Auto-generated method stub
		return portdao.delete(qppid);
	}

	@Override
	public List<PortIsoBean> getportisolist(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return portdao.getportisolist(limit, offset);
	}

	@Override
	public boolean deleteportiso(String qppisoid) throws Exception {
		// TODO Auto-generated method stub
		return portdao.deleteportiso(qppisoid);
	}

}
