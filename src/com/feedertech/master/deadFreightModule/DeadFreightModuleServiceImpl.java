	package com.feedertech.master.deadFreightModule;
	
	import java.util.List;
	
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;
	
	import com.feedertech.common.model.SelectivityBean;
	
	@Service
	public class DeadFreightModuleServiceImpl implements DeadFreightModuleService{
	
	
		@Autowired
		private DeadFreightModuleDAO dao;
		@Override
		public DeadFreightModuleBean save(DeadFreightModuleBean bean) {
			// TODO Auto-generated method stub
			return dao.save(bean);
		}
		@Override
		public List<SelectivityBean> getTermlist(String serviceCode) {
			// TODO Auto-generated method stub
			return dao.getTermlist(serviceCode);
		}
		
		@Override
		public void insertFiles(String freightID, String fileName, String filepath) {
			// TODO Auto-generated method stub
			dao.insertFiles(freightID,fileName,filepath);
			
		}
		@Override
		public DeadFreightModuleBean getEdit(String id) {
			// TODO Auto-generated method stub
			return dao.getEdit(id);
		}
		@Override
		public DeadFreightModuleBean update(DeadFreightModuleBean updateBean) {
			// TODO Auto-generated method stub
			return dao.update(updateBean);
		}
		@Override
		public boolean delete(String id) {
			// TODO Auto-generated method stub
			return dao.delete(id);
		}
		@Override
		public List<DeadFreightModuleBean> getList() {
			// TODO Auto-generated method stub
			return dao.getList();
		}
		@Override
		public List<SelectivityBean> getPortList(String polterminal) {
			// TODO Auto-generated method stub
			return dao.getPortList(polterminal);
		}
		@Override
		public List<SelectivityBean> getPartyList() {
			return dao.getPartyList(); // Null-a thookitu itha podunga
		}

		@Override
		public List<SelectivityBean> getServiceList() {
			return dao.getServiceList(); // Null-a thookitu itha podunga
		}

		@Override
		public List<SelectivityBean> getVesselList() {
			return dao.getVesselList(); // Null-a thookitu itha podunga
		}

		@Override
		public List<SelectivityBean> getRotation(String serviceCode) {
			return dao.getRotation(serviceCode);
		}

		@Override
		public void uploadSigned(String code, String fileName, String filePath) {
			dao.uploadSigned(code, fileName, filePath);
		}

		@Override
		public List<DeadFreightSignedBean> getSignedList(String code) {
			return dao.getSignedList(code);
		}

		@Override
		public boolean deleteSigned(String signedId) {
			return dao.deleteSigned(signedId);
		}

		@Override
		public String generateDoc(String code, String outPath) throws Exception {
			return dao.generateDoc(code, outPath);
		}
	
	
	
	}
