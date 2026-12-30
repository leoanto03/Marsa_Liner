package com.feedertech.commercial.bunkerRateEnquiry;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

@Service
public class BunkerEnquiryServiceImpl implements BunkerEnquiryService {

	@Autowired
	BunkerEnquiryDAO objBunkerRateDAO;

	@Override
	public List<BunkerEnquiry> getBunkerEnquiryList() throws CustomException {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.getBunkerEnquireList();
	}

	@Override
	public List<BunkerEnquiry> getSupplierName() throws CustomException {

		return objBunkerRateDAO.getSupplierName();
	}

	@Override
	public boolean addBunkerEnquiry(BunkerEnquiry objBunkerEnquiry) throws Exception {
		return objBunkerRateDAO.addBunkerEnquiry(objBunkerEnquiry);
	}

	@Override
	public BunkerEnquiry onChangeSupplier(String supplierName) throws CustomException {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.onChangeSupplier(supplierName);
	}

	@Override
	public BunkerEnquiry delete(String quotationId) throws CustomException {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.delete(quotationId);
	}

	@Override
	public BunkerEnquiry edit(String quotationId) throws CustomException {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.edit(quotationId);
	}

	@Override
	public boolean updateBunkerEnquiry(BunkerEnquiry objBunkerEnquiry) throws CustomException {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.updateBunkerEnquiry(objBunkerEnquiry);
	}

	@Override
	public BunkerEnquiryResultBean uploadBunkerFile(MultipartFile file, String filePath) throws CustomException {
		return objBunkerRateDAO.uploadBunkerFile(file, filePath);
	}

	@Override
	public List<BunkerEnquiry> getBunkerRequest() throws CustomException {
		// TODO Auto-generated method stub
		return objBunkerRateDAO.getBunkerRequest();
	}

	@Override
	public BunkerEnquiryResultBean email(BunkerEnquiry objBunker) throws Exception {

		BunkerEnquiryResultBean obj = new BunkerEnquiryResultBean();
		Email email = new Email();
		// String emailids1 = "veera@helios.in";
		String from = "dhivya.bs23@gmail.com";
		String emailids1 = "deepak.jeyabal@gmail.com";
		// String from = loadingSummaryService.getmail(userId);
		String[] to = getmailseparate(emailids1);
		email.setFromEmailAddress(from);
		email.setToEmailAddress(to);
		StringBuffer sbq = new StringBuffer();
		String path = "";
		// sbq.append("<html><body ><table align='center' border='1' color =
		// 'green'><tr><td>Fuel Type</td><td>Request Date</td><td>Bunker Enquiry
		// No</td></tr>");
		sbq.append("<html><body ><table align='center' border='1' style=width:100%> <tr><th>Fuel Type:</th>");
		sbq.append("<td>" + objBunker.getFueloil() + "</td>");
		sbq.append("</tr> ");
		sbq.append("<tr>");
		sbq.append("<th>Bunker Enquiry Date:</th>");
		sbq.append("<td>" + objBunker.getQdate() + "</td>");
		sbq.append("</tr>");

		sbq.append("<tr>");
		sbq.append("<th>Bunker Request No:</th>");
		sbq.append("<td>" + objBunker.getBunkerRequestNo() + "</td>");
		sbq.append("</tr>");
		sbq.append("</table>");
		sbq.append("</body>");
		sbq.append("</table></body></html>");

		sbq.append("This is a system generated mail.No Signature Required");
		email.setBodyHtml(sbq.toString());
		email.setSubject("Bunker Rate Enquiry for :" + objBunker.getBunkerRequestNo());

		MailUtility.sendMail(email, path);
		return obj;

	}

	private String[] getmailseparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

	@Override
	public List<BunkerEnquiry> getBunkerReqDetails(String bunkerRequestNo) {
		return objBunkerRateDAO.getBunkerReqDetails(bunkerRequestNo);
	}

	@Override
	public List<BunkerEnquiry> getBunkerRequestDetails() throws Exception {
		return objBunkerRateDAO.getBunkerRequestDetails();
	}

	@Override
	public BunkerEnquiryResultBean mail(String quotationId) throws Exception {
		return objBunkerRateDAO.mail(quotationId);
	}
}
