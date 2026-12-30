package com.feedertech.operations.flexiTank;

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
public class FlexiTankDAOImpl implements FlexiTankDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FlexiTankDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;


	
	@Override
	public List<FlexiTankBean> getdetaillist(String voyage,String status) {
		List<FlexiTankBean> dangerousGoodsFileUploadBeanList =new ArrayList<FlexiTankBean>();
		try
		{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			dangerousGoodsFileUploadBeanList = jdbcTemplate.query(FlexiTankQueryUtill.Get_Dg_container_List,
					
					new BeanPropertyRowMapper<FlexiTankBean>(FlexiTankBean.class),voyage,status);;
		
	} catch (DataAccessException e) {
		//LOGGER.error("Error in edit of billof ladding", e);
	}
		return dangerousGoodsFileUploadBeanList;

	}
	
	@Override
	public String saveDGRecordUpload(List<FlexiTankBean> dangerousGoodsFileUploadBeanList) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
         String alertMsg="";
		try{
			for(FlexiTankBean bean :dangerousGoodsFileUploadBeanList){
				
				Integer val = jdbcTemplate.queryForObject(FlexiTankQueryUtill.Bulk_Mail_Save, new Object[] {bean.getBookingRefNo(),bean.getContainerNo(),bean.getCommodity(),bean.getVessel(),bean.getNetWeight(), bean.getNoOfUnits(), bean.getPhoneNo(),
						bean.getPol(),bean.getPod(), "R",userDetails.getUserId()},Integer.class);
			}
			alertMsg="uploaded successfully!";
			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");
			
			sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "Approval request for Flexi-Tank are below, kindly take an action.</b></FONT></td> "
					+ "</tr></TABLE><br> ");
			
			
			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
				     + "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>Container No</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Booking Ref No</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>POL</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>POD</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Commodity</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>No Of Units</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Emergency No</b></font></TD><TD align='center' width='5%' height='22' >"
				     + "<FONT face=Verdana size=2><b>Gross and Net Weight</b></font></TD></tr>");

				   for (FlexiTankBean bean :dangerousGoodsFileUploadBeanList) {

				    sb.append("<TR>" + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getContainerNo())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getBookingRefNo())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getPol())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getPod())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getCommodity())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getNoOfUnits())) + "</TD>"
				      + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getPhoneNo())) + "</TD>"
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
					TransModuleMailFormat.sendMailFlexitank(emailId, sb.toString());
			}
		
		catch(Exception e){
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return alertMsg;
		
	}

	@Override
	public FlexiTankResultBean bulkApprove(List<FlexiTankBean> dgBean) {
		FlexiTankResultBean dangerousGoodsResultBean = new FlexiTankResultBean();
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for(FlexiTankBean bean : dgBean){
			 jdbcTemplate.update(FlexiTankQueryUtill.Bulk_Approval, new Object[] {"A",bean.getFlexiTankAppId()});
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
	public FlexiTankResultBean bulkApproveReject(List<FlexiTankBean> dgBean) {
		FlexiTankResultBean dangerousGoodsResultBean = new FlexiTankResultBean();
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for(FlexiTankBean bean : dgBean){
			 jdbcTemplate.update(FlexiTankQueryUtill.Bulk_Approval, new Object[] {"C",bean.getFlexiTankAppId()});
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
	public List<FlexiTankBean> getDangerousGoodsList() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public FlexiTankResultBean getAutoGenNo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public FlexiTankResultBean saveDG(FlexiTankBean dgBean, HttpServletRequest request) {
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
	public FlexiTankBean getdgDetail(int parseInt) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public FlexiTankBean edit(Integer dgId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public FlexiTankResultBean edit(FlexiTankBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public FlexiTankResultBean saveasDraftDG(FlexiTankBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public FlexiTankResultBean updateasreq(FlexiTankBean dgBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String uploadFile(ArrayList<SlotMessageFileUploadBean> slotList, SlotMessageFileUploadBean objFileUploadBean) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}


}
