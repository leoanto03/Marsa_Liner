package com.feedertech.finance.invoice.jakarataTHC;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewResultBean;

@Service
public class JakarataTHCServiceImpl implements JakarataTHCService {
	
	@Autowired
	JakarataTHCDAO jakTHCDao;

	@Override
	public List<JakarataTHCBean> loadlist(JakarataTHCBean viewlist) {
		// TODO Auto-generated method stub
		return jakTHCDao.loadlist(viewlist);
	}

	@Override
	public PHCInvoiceNewResultBean viewPhcDetail(JakarataTHCBean viewlist) {
		// TODO Auto-generated method stub
		return jakTHCDao.viewPhcDetail(viewlist);
	}

	@Override
	public boolean checkBlExistWthSamePayer(String blNo, String payer, String voyage) {
		// TODO Auto-generated method stub
		return jakTHCDao.checkBlExistWthSamePayer(blNo, payer,voyage);
	}

	@Override
	public PHCInvoiceNewResultBean saveTempData(PHCInvoiceNewBean objPHCInvoiceBean, String userId, String mode) {
		// TODO Auto-generated method stub
		List<PHCInvoiceNewBean> tmpList = new ArrayList<>();
		PHCInvoiceNewResultBean rbean = new PHCInvoiceNewResultBean();
		try{
			tmpList = jakTHCDao.saveTempData(objPHCInvoiceBean, userId,mode);
			rbean.setlPHCInvoiceBean(tmpList);
			
			if(!tmpList.isEmpty()) {
				rbean.setSuccess(true);
			}else {
				rbean.setSuccess(false);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return rbean;
	}

}
