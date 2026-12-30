package com.feedertech.reports.finance.JournalBook;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class JournalBookDaoImpl implements JournalBookDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(JournalBookDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	String whereCond;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<JournalBook> getJournalBookList(JournalBook objJournalBook) throws ParseException {
		
		List<JournalBook> ljournalBook = new ArrayList<JournalBook>();
		///code added for multi companies//-- 31/01/2019
		String companyCodes[] = objJournalBook.getCompanyCode().split(",");
		String compCode="";
		for(int i=0;i<companyCodes.length;i++){
			if(compCode==""){
				compCode="'"+companyCodes[i]+"'";
			}					
			else{
				compCode+=","+"'"+companyCodes[i]+"'";
			}
		}
	
		
		String sDynamicQuery = JournalBookQueryUtil.GET_JOURNAL_BOOK_REPORT;
		
//		sDynamicQuery += " AND JVHDR.journal_company_code in ("+compCode+")"
//				+ "  group by voucher_no,jvNumber,dataOfIssue,narration,accountCode,accountName,  JOURNAL_CURRENCY,subAccountCode,subGroupAcctName,companyCode,companyName,voyage,vessel,sector,em.emp_name ,mlo.mlo_name,payer.payer_name ,vm.vendor_name ,sm.name order by JVHDR.JOURNAL_NO  ";
//		
		
		sDynamicQuery += "  AND JVHDR.journal_company_code in ("+compCode+") group by jvNumber,dataOfIssue,narration,accountName,subAccountCode,companyCode,companyName,JOURNAL_ACCOUNT_HEAD,SUB_ACCOUNT_CODE   order by JVHDR.JOURNAL_NO";
			System.out.println(sDynamicQuery);
	
		
		ljournalBook = jdbcTemplate.query(sDynamicQuery,	
				new Object[] {  objJournalBook.getFromDate(), objJournalBook.getToDate() },
				new BeanPropertyRowMapper<JournalBook>(JournalBook.class));
		try {
			JournalBook beanLog = new JournalBook();
			auditLogDao.auditLogForInsertList(beanLog,"F0305","","VIEW");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
			return ljournalBook;
	
	
		}
	
	
	

}
