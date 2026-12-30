package com.feedertech.help;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class FeederHelpServiceImpl implements FeederHelpService {

	@Autowired
	FeederHelpDAO feederHelpDAO;

	@Override
	public List<FeederHelpBean> getFAQList(String formCode, String userId) {
		return feederHelpDAO.getFAQList(formCode, userId);
	}

	@Override
	public boolean updateFaq(FeederHelpBean objFeederHelpBean) {
		return feederHelpDAO.updateFaq(objFeederHelpBean);
	}

	@Override
	public boolean saveFaq(FeederHelpBean objFeederHelpBean) {
		return feederHelpDAO.saveFaq(objFeederHelpBean);
	}

	@Override
	public boolean deleteFaq(String faqSlNo) {
		return feederHelpDAO.deleteFaq(faqSlNo);
	}

	@Override
	public List<FeederWikiBean> getWikiList(String formCode, String userId) {
		return feederHelpDAO.getWikiList(formCode, userId);
	}

	@Override
	public boolean saveWiki(FeederWikiBean objFeederWikiBean) {
		return feederHelpDAO.saveWiki(objFeederWikiBean);
	}

	@Override
	public boolean updateWiki(FeederWikiBean objFeederWikiBean) {
		return feederHelpDAO.updateWiki(objFeederWikiBean);
	}

	@Override
	public boolean deleteWiki(String wikiSlNo) {
		return feederHelpDAO.deleteWiki(wikiSlNo);
	}

	@Override
	public boolean sendReplyWiki(FeederWikiBean objFeederWikiBean) {
		return feederHelpDAO.sendReplyWiki(objFeederWikiBean);
	}

	@Override
	public List<FeederHelpBean> saveChangeLog(FeederHelpBean lTransQuotBean) {
		return feederHelpDAO.saveChangeLog(lTransQuotBean);
	}

	@Override
	public void insertFiles(String truckId, String filename, String path) {
		feederHelpDAO.insertFiles(truckId, filename, path);	
	}

	@Override
	public List<FeederHelpBean> getRefList(int limit, int offset) throws Exception {
		return feederHelpDAO.getRefList(limit, offset);
	}

	@Override
	public List<FeederHelpBean> searchChangeLog(FeederHelpBean transQuotBean) {
		return feederHelpDAO.searchChangeLog(transQuotBean);
	}

	@Override
	public void deleteChangeLog(String bookingrefNo) {
		feederHelpDAO.deleteChangeLog(bookingrefNo);
	}

	@Override
	public List<FeederHelpBean> editChangeLog(String bookingRef) {
		return feederHelpDAO.editChangeLog(bookingRef);
	}

	@Override
	public List<FeederHelpBean> updateChangeLog(FeederHelpBean lTransQuotBean) {
		return feederHelpDAO.updateChangeLog(lTransQuotBean);
	}

	@Override
	public void updateFiles(String truckId, List<String> filename, String path, List<String> filepaths) {
		feederHelpDAO.updateFiles(truckId, filename, path, filepaths);
	}

}
