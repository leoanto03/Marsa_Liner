package com.feedertech.operations.oog;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;

@Repository
public class OOGDAOImpl implements OOGDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(OOGDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;


	
	@Override
	public List<OOGBean> getdetaillist(String voyage,String status) {
		List<OOGBean> dangerousGoodsFileUploadBeanList =new ArrayList<OOGBean>();
		try
		{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			dangerousGoodsFileUploadBeanList = jdbcTemplate.query(OOGQueryUtill.Get_Dg_container_List,
					
					new BeanPropertyRowMapper<OOGBean>(OOGBean.class),voyage,status);;
		
	} catch (DataAccessException e) {
		//LOGGER.error("Error in edit of billof ladding", e);
	}
		return dangerousGoodsFileUploadBeanList;

	}
	
	@Override
	public String saveDGRecordUpload(List<OOGBean> dangerousGoodsFileUploadBeanList) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
         String alertMsg="";
		try{
			for(OOGBean bean :dangerousGoodsFileUploadBeanList){
				
				Integer val = jdbcTemplate.queryForObject(OOGQueryUtill.Bulk_Mail_Save, new Object[] {bean.getContainerNo(),bean.getContainerType(),bean.getVessel(),bean.getHeight(), bean.getLength(), bean.getWidth(),bean.getNetWeight(), 
						bean.getPol(),bean.getPod(),bean.getNoOfContainers(),bean.getOverHeight(),bean.getOverWidth(),bean.getOverLength(), "R",userDetails.getUserId()},Integer.class);
			}
			alertMsg="uploaded successfully!";
			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");
			
			sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "Approval request for OOG are below, kindly take an action.</b></FONT></td> "
					+ "</tr></TABLE><br> ");
			
			
			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
				     + "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>Container No</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Booking Ref No</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Cargo Dtl</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>POL</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>POD</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Container Type</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>No Of Container</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Length</b></font></TD><TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Width</b></font></TD>"
				     + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Height</b></font></TD>"
				     + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Over Length(cm)</b></font></TD>"
				     + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Over Width(cm)</b></font></TD>"
				     + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Over Height(cm)</b></font></TD>"
				     + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Cargo Gross/Net Weight</b></font></TD></tr>");

				   for (OOGBean bean :dangerousGoodsFileUploadBeanList) {

				    sb.append("<TR>" + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getContainerNo())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getBookingRefNo())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getCargoDtl())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getPol())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getPod())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getContainerType())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getNoOfContainers())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getLength())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getWidth())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getHeight())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getOverLength())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getOverWidth())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getOverHeight())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getNetWeight())) + "</TD></tr>");
				   }
				   sb.append("</table>");
					sb.append("<br>");
					
					sb.append("<br>");
					sb.append("Best Regards,");
					sb.append("<br>");
					/*sb.append("TRANSHIPMENT DESK,");
					sb.append("<br>");*/
					sb.append("Team-CSR.");
				 
					sb.append("<br>");
					
					String emailId = "sgopes@gmail.com";
					TransModuleMailFormat.sendMailOOG(emailId, sb.toString());
			}
		
		catch(Exception e){
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return alertMsg;
		
	}

	@Override
	public OOGResultBean bulkApprove(List<OOGBean> dgBean) {
		OOGResultBean dangerousGoodsResultBean = new OOGResultBean();
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for(OOGBean bean : dgBean){
			 jdbcTemplate.update(OOGQueryUtill.Bulk_Approval, new Object[] {"A",bean.getOogAppId()});
			}
			dangerousGoodsResultBean.setSuccess(true);
		}
		catch(Exception e){
			e.printStackTrace();
			dangerousGoodsResultBean.setSuccess(false);
		}
		return dangerousGoodsResultBean;
	}

	@Override
	public OOGResultBean bulkApproveReject(List<OOGBean> dgBean) {
		OOGResultBean dangerousGoodsResultBean = new OOGResultBean();
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for(OOGBean bean : dgBean){
			 jdbcTemplate.update(OOGQueryUtill.Bulk_Approval, new Object[] {"C",bean.getOogAppId()});
			}
			dangerousGoodsResultBean.setSuccess(true);
		}
		catch(Exception e){
			e.printStackTrace();
			dangerousGoodsResultBean.setSuccess(false);
		}
		return dangerousGoodsResultBean;
	}

	@Override
	public List<OOGBean> getDangerousGoodsList() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OOGResultBean getAutoGenNo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OOGResultBean saveDG(OOGBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String approve(String id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String reject(String id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OOGBean getdgDetail(int parseInt) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OOGBean edit(Integer dgId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OOGResultBean edit(OOGBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OOGResultBean saveasDraftDG(OOGBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OOGResultBean updateasreq(OOGBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String uploadFile(ArrayList<SlotMessageFileUploadBean> slotList, SlotMessageFileUploadBean objFileUploadBean) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}


}
