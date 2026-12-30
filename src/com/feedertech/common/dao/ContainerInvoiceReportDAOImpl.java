package com.feedertech.common.dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.ContainerInvoiceReportBean;
import com.feedertech.common.util.ContainerInvoiceReportQueryUtil;

@Repository
public class ContainerInvoiceReportDAOImpl implements ContainerInvoiceReportDAO {
	@Autowired
	DataSource dataSource;

	public ContainerInvoiceReportBean viewInvoice(String invoiceNo) {
		ContainerInvoiceReportBean bean = new ContainerInvoiceReportBean();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ContainerInvoiceReportQueryUtil.getvoyageforInvoice, new Object[] { invoiceNo });

			for (Map rs : rows) {
				bean.setInvoice(invoiceNo);
				bean.setVoyage((String) rs.get("voyage"));
				bean.setPol((String) rs.get("pol"));
				bean.setPod((String) rs.get("pod"));
				bean.setMlo((String) rs.get("mlo"));
				bean.setInvoicedt((String) rs.get("invoicedt"));
				bean.setBl_no((String) rs.get("bl_no"));
			}

		} catch (Exception sqle) {

		}
		return bean;

	}

	public ContainerInvoiceReportBean viewBlNumber(String blNumber) {
		ContainerInvoiceReportBean bean = new ContainerInvoiceReportBean();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ContainerInvoiceReportQueryUtil.getvoyageforBL, new Object[] { blNumber });

			for (Map rs : rows) {
				bean.setInvoice((String) rs.get("INVOICE_NO"));
				bean.setVoyage((String) rs.get("voyage"));
				bean.setPol((String) rs.get("pol"));
				bean.setPod((String) rs.get("pod"));
				bean.setMlo((String) rs.get("mlo"));
				bean.setInvoicedt((String) rs.get("invoicedt"));
				bean.setBl_no((String) rs.get("bl_no"));
			}

		} catch (Exception sqle) {

		}
		return bean;

	}

	public ArrayList<ContainerInvoiceReportBean> viewContainer(String containerNo) {

		ArrayList<ContainerInvoiceReportBean> list = new ArrayList<ContainerInvoiceReportBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ContainerInvoiceReportQueryUtil.getvoyageforContainer, new Object[] { containerNo });

			for (Map rs : rows) {
				ContainerInvoiceReportBean bean = new ContainerInvoiceReportBean();
				bean.setContainer(containerNo);
				bean.setVoyage((String) rs.get("VOYAGE_NO"));
				bean.setPol((String) rs.get("pol"));
				bean.setPod((String) rs.get("pod"));
				bean.setMlo((String) rs.get("mlo_code"));
				bean.setMloName((String) rs.get("mlo_name"));
				bean.setContr_type((String) rs.get("CONTR_TYPE"));
				bean.setSize((String) rs.get("SLOT_SIZE"));
				list.add(bean);
			}

		} catch (Exception sqle) {

		}
		return list;

	}

	public ArrayList<ContainerInvoiceReportBean> getInvoiceDetails(String invoiceNo) {
		ArrayList<ContainerInvoiceReportBean> list = new ArrayList<ContainerInvoiceReportBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ContainerInvoiceReportBean result = viewInvoice(invoiceNo);
			String query = ContainerInvoiceReportQueryUtil.slotmsg_hdr + " " + " voyage_no='" + result.getVoyage() + "' and pol='" + result.getPol() + "'" + " and" + " pod='" + result.getPod() + "' and mlo_code='" + result.getMlo() + "'";
//			//System.out.println(query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map rs : rows) {
				ContainerInvoiceReportBean slotMessageDtl = new ContainerInvoiceReportBean();
				slotMessageDtl.setInvoice(invoiceNo);
				slotMessageDtl.setInvoicedt(result.getInvoicedt());
				slotMessageDtl.setBl_no(result.getBl_no());
				slotMessageDtl.setSlot_dtl_id((String) rs.get("slot_msg_dtl_id"));
				slotMessageDtl.setVessel((String) rs.get("vessel_name"));
				slotMessageDtl.setVoyage((String) rs.get("VOYAGE_NO"));
				slotMessageDtl.setMlo((String) rs.get("mlo_name"));
				slotMessageDtl.setPol((String) rs.get("POL"));
				slotMessageDtl.setPod((String) rs.get("POD"));
				slotMessageDtl.setSail_date((String) rs.get("SAILING_DT"));
				slotMessageDtl.setContainer_NO((String) rs.get("CONTAINER_NO"));
				slotMessageDtl.setSize((String) rs.get("SLOT_SIZE"));
				slotMessageDtl.setStowage(((BigDecimal) rs.get("STOWAGE")).longValue());
				slotMessageDtl.setWeight(((BigDecimal) rs.get("WEIGHT")).doubleValue());
				slotMessageDtl.setContr_type((String) rs.get("CONTR_TYPE"));
				slotMessageDtl.setRemarks(((String) rs.get("remarks")).trim());
				list.add(slotMessageDtl);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public ArrayList<ContainerInvoiceReportBean> getBlDetails(String blNumber) {
		ArrayList<ContainerInvoiceReportBean> list = new ArrayList<ContainerInvoiceReportBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ContainerInvoiceReportBean result = viewBlNumber(blNumber);
			String query = ContainerInvoiceReportQueryUtil.slotmsg_hdr + " " + " voyage_no='" + result.getVoyage() + "' and pol='" + result.getPol() + "'" + " and" + " pod='" + result.getPod() + "' and mlo_code='" + result.getMlo() + "'";
//			//System.out.println(query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map rs : rows) {
				ContainerInvoiceReportBean slotMessageDtl = new ContainerInvoiceReportBean();
				slotMessageDtl.setInvoice(result.getInvoice());
				slotMessageDtl.setInvoicedt(result.getInvoicedt());
				slotMessageDtl.setBl_no(result.getBl_no());
				slotMessageDtl.setSlot_dtl_id((String) rs.get("slot_msg_dtl_id"));
				slotMessageDtl.setVessel((String) rs.get("vessel_name"));
				slotMessageDtl.setVoyage((String) rs.get("VOYAGE_NO"));
				slotMessageDtl.setMlo((String) rs.get("mlo_name"));
				slotMessageDtl.setPol((String) rs.get("POL"));
				slotMessageDtl.setPod((String) rs.get("POD"));
				slotMessageDtl.setSail_date((String) rs.get("SAILING_DT"));
				slotMessageDtl.setContainer_NO((String) rs.get("CONTAINER_NO"));
				slotMessageDtl.setSize((String) rs.get("SLOT_SIZE"));
				slotMessageDtl.setStowage(((BigDecimal) rs.get("STOWAGE")).longValue());
				slotMessageDtl.setWeight(((BigDecimal) rs.get("WEIGHT")).doubleValue());
				slotMessageDtl.setContr_type((String) rs.get("CONTR_TYPE"));
				slotMessageDtl.setRemarks(((String) rs.get("remarks")).trim());
				list.add(slotMessageDtl);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public ArrayList<ContainerInvoiceReportBean> getContainerDetails(String container) {
		ArrayList<ContainerInvoiceReportBean> list = new ArrayList<ContainerInvoiceReportBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			ArrayList<ContainerInvoiceReportBean> result = viewContainer(container);
			for (ContainerInvoiceReportBean lst : result) {
				String query = "select INVOICE_NO,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoicedt,bl_no from VSI_GI_AMOUNT where bl_no in (select bl_no from bill_of_lading_hdr where  voyage='" + lst.getVoyage() + "' and pol='" + lst.getPol() + "' and pod='" + lst.getPod() + "' and mlo='" + lst.getMlo() + "')";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
				for (Map rs : rows) {
					ContainerInvoiceReportBean slotMessageDtl = new ContainerInvoiceReportBean();
					slotMessageDtl.setContainer_NO(container);
					slotMessageDtl.setVoyage(lst.getVoyage());
					slotMessageDtl.setMlo(lst.getMloName());
					slotMessageDtl.setPol(lst.getPol());
					slotMessageDtl.setPod(lst.getPod());
					slotMessageDtl.setBl_no((String) rs.get("bl_no"));
					slotMessageDtl.setInvoice((String) rs.get("INVOICE_NO"));
					slotMessageDtl.setContr_type(lst.getContr_type());
					slotMessageDtl.setSize(lst.getSize());
					slotMessageDtl.setInvoicedt((String) rs.get("invoicedt"));
					list.add(slotMessageDtl);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public ArrayList<ContainerInvoiceReportBean> getslotmsghdr(ContainerInvoiceReportBean bean) {

		ArrayList<ContainerInvoiceReportBean> list = new ArrayList<ContainerInvoiceReportBean>();
		String invoice = bean.getInvoice();
		String container = bean.getContainer();
		String bl_no = bean.getBl_no();
		if (!invoice.isEmpty()) {
			list = getInvoiceDetails(invoice);
		} else if (!container.isEmpty()) {
			list = getContainerDetails(container);
		} else if (!bl_no.isEmpty()) {
			list = getBlDetails(bl_no);
		}

		return list;
	}

	@Override
	public List<ContainerInvoiceReportBean> getInvoice(String invoice) {
		ArrayList<ContainerInvoiceReportBean> list = new ArrayList<ContainerInvoiceReportBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			/* ContainerInvoiceReportQueryUtil.getInvoice, new Object[] { } */
			List<Map<String, Object>> rows = jdbcTemplate.queryForList("select INVOICE_NO from SINGLEINVOICE_HDR where INVOICE_NO like '%" + invoice.toUpperCase() + "%' and rownum<10");
			for (Map rs : rows) {
				ContainerInvoiceReportBean slotMessageDtl = new ContainerInvoiceReportBean();
				slotMessageDtl.setId((String) rs.get("INVOICE_NO"));
				slotMessageDtl.setText((String) rs.get("INVOICE_NO"));
				slotMessageDtl.setInvoice((String) rs.get("INVOICE_NO"));

				list.add(slotMessageDtl);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}

	@Override
	public List<ContainerInvoiceReportBean> getContainer(String container) {
		ArrayList<ContainerInvoiceReportBean> list = new ArrayList<ContainerInvoiceReportBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList("select distinct CONTAINER_NO from INV_Container_dtls where CONTAINER_NO like '%" + container.toUpperCase() + "%' and rownum<10");
			for (Map rs : rows) {
				ContainerInvoiceReportBean slotMessageDtl = new ContainerInvoiceReportBean();
				slotMessageDtl.setId((String) rs.get("CONTAINER_NO"));
				slotMessageDtl.setText((String) rs.get("CONTAINER_NO"));
				slotMessageDtl.setContainer((String) rs.get("CONTAINER_NO"));

				list.add(slotMessageDtl);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}

	@Override
	public List<ContainerInvoiceReportBean> getBlNumber(String blnumber) {
		ArrayList<ContainerInvoiceReportBean> list = new ArrayList<ContainerInvoiceReportBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList("select bl_no from bill_of_lading_hdr where bl_no like '%" + blnumber.toUpperCase() + "%' and rownum<10");
			for (Map rs : rows) {
				ContainerInvoiceReportBean slotMessageDtl = new ContainerInvoiceReportBean();
				slotMessageDtl.setId((String) rs.get("bl_no"));
				slotMessageDtl.setText((String) rs.get("bl_no"));
				slotMessageDtl.setBl_no((String) rs.get("bl_no"));

				list.add(slotMessageDtl);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}
}
