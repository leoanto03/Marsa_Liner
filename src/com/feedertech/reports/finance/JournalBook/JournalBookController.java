package com.feedertech.reports.finance.JournalBook;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "app/journalVoucher")
public class JournalBookController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(JournalBookController.class);

	@Autowired
	private JournalBookService objJournalBookService;

	@RequestMapping(value = "/getGridData")
	public @ResponseBody JournalBookResultBean getJournalBookList(@RequestBody JournalBook objJournalBook) {
		 JournalBookResultBean objJournalBookResultBean = new JournalBookResultBean();
		try {
			objJournalBookResultBean.setJournalList(objJournalBookService.getJournalBookList(objJournalBook));
			objJournalBookResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objJournalBookResultBean;
	}

	// excel
	@RequestMapping(value = "/exportJournalBookExcel", method = RequestMethod.POST)
	public @ResponseBody JournalBookResultBean exportExcel(@RequestBody JournalBook objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		JournalBookResultBean reportBuilderResultBean = new JournalBookResultBean();
		System.out.println("export++++++++++++");
		try {

			objJournalBookService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

}