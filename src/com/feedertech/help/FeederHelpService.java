package com.feedertech.help;

import java.util.List;

public interface FeederHelpService {

	List<FeederHelpBean> getFAQList(String formCode, String userId);

	boolean updateFaq(FeederHelpBean objFeederHelpBean);

	boolean saveFaq(FeederHelpBean objFeederHelpBean);

	boolean deleteFaq(String faqSlNo);

	List<FeederWikiBean> getWikiList(String formCode, String userId);

	boolean saveWiki(FeederWikiBean objFeederWikiBean);

	boolean updateWiki(FeederWikiBean objFeederWikiBean);

	boolean deleteWiki(String wikiSlNo);

	boolean sendReplyWiki(FeederWikiBean objFeederWikiBean);
	
	public List<FeederHelpBean> saveChangeLog(FeederHelpBean lTransQuotBean);
	
	public void insertFiles(String truckId, String  filename,String  path);
	
	public List<FeederHelpBean> getRefList(int limit, int offset) throws Exception;
	
	public List<FeederHelpBean> searchChangeLog(FeederHelpBean transQuotBean);
	
	public void deleteChangeLog(String bookingrefNo);
	
	public List<FeederHelpBean> editChangeLog(String bookingRef);
	
	public List<FeederHelpBean> updateChangeLog(FeederHelpBean lTransQuotBean);
	
	public void updateFiles(String truckId, List<String>  filename,String  path,List<String> filepaths);

}
