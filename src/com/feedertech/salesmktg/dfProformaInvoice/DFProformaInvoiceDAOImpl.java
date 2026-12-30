package com.feedertech.salesmktg.dfProformaInvoice;

import java.io.File;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceQueryUtil;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;
import com.feedertech.finance.invoice.generalInvoice.PrintGeneralInvoiceBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;


@Repository
public class DFProformaInvoiceDAOImpl implements DFProformaInvoiceDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<DFProformaInvoiceBean> getBookingID() {
		List<DFProformaInvoiceBean> blLists = new ArrayList<>();
		try {
			blLists = jdbcTemplate.query(DFProformaInvoiceQueryUtil.GET_BOOKING_ID,
					new BeanPropertyRowMapper<>(DFProformaInvoiceBean.class));
			return blLists;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return blLists;
	}
		
	@Override
	public List<DFProformaInvoiceBean> getDfProformaInvoiceList(int limit, int offset, String userId) {
		List<DFProformaInvoiceBean> lGeneralInvoiceList = new ArrayList<>();
		try {
			if (userId.equalsIgnoreCase("E685") || userId.equalsIgnoreCase("E751") || userId.equalsIgnoreCase("E1349") || userId.equalsIgnoreCase("E1348") || userId.equalsIgnoreCase("E1347") || userId.equalsIgnoreCase("E753") || userId.equalsIgnoreCase("E754") || userId.equalsIgnoreCase("E830") || userId.equalsIgnoreCase("E1416") || userId.equalsIgnoreCase("E865")  || userId.equalsIgnoreCase("E1441") || userId.equalsIgnoreCase("E980") || userId.equalsIgnoreCase("E1141") || userId.equalsIgnoreCase("E1144") || userId.equalsIgnoreCase("E1151") || userId.equalsIgnoreCase("E1229") || userId.equalsIgnoreCase("E1244") || userId.equalsIgnoreCase("E1245") || userId.equalsIgnoreCase("E1452") || userId.equalsIgnoreCase("E1253") || userId.equalsIgnoreCase("E1352") || userId.equalsIgnoreCase("E1401") || userId.equalsIgnoreCase("E1414")) {
				lGeneralInvoiceList = jdbcTemplate.query(DFProformaInvoiceQueryUtil.DF_PROFORMA_LIST, new BeanPropertyRowMapper<>(
						DFProformaInvoiceBean.class));
			} else {
				lGeneralInvoiceList = jdbcTemplate.query(DFProformaInvoiceQueryUtil.DF_PROFORMA_LIST, new BeanPropertyRowMapper<>(
						DFProformaInvoiceBean.class));				
			}
			try {
				DFProformaInvoiceBean beanLog = new DFProformaInvoiceBean();
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
		}
		return lGeneralInvoiceList;
	}
	
	@Override
	public List<DFProformaInvoiceBean> getBookingIDValue(String bookReqId) {
		List<DFProformaInvoiceBean> bookingIdValue = new ArrayList<>();
		try {
			bookingIdValue = jdbcTemplate.query(DFProformaInvoiceQueryUtil.GET_BOOKING_ID_VALUES,new Object[] { bookReqId },
					new BeanPropertyRowMapper<>(DFProformaInvoiceBean.class));
			return bookingIdValue;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return bookingIdValue;
	}
	
	@Override
	public Double getBookingIDValueQuotation(String quotationNumber) {
		Double bookingIdValue = 0.0;
		try {
			bookingIdValue = jdbcTemplate.queryForObject(DFProformaInvoiceQueryUtil.GET_BOOKING_ID_QUOTATION_VALUES,new Object[] { quotationNumber },
					Double.class);		
			return bookingIdValue;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return bookingIdValue;
	}
	
	@Override
	public List<DFProformaInvoiceBean> getCurrency() {
		List<DFProformaInvoiceBean> currencyLists = new ArrayList<>();
		try {
			currencyLists = jdbcTemplate.query(DFProformaInvoiceQueryUtil.GET_CURRENCY_DETAILS,
					new BeanPropertyRowMapper<>(DFProformaInvoiceBean.class));
			return currencyLists;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return currencyLists;
	}
	
	@Override
	public List<DFProformaInvoiceBean> getQuotation(String sector, String voyage, String customer) {
		List<DFProformaInvoiceBean> quotationLists = new ArrayList<>();
		try {
			quotationLists = jdbcTemplate.query(DFProformaInvoiceQueryUtil.GET_QUOTATION_DETAILS,new Object[]{ sector, voyage, customer },
					new BeanPropertyRowMapper<>(DFProformaInvoiceBean.class));
			return quotationLists;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return quotationLists;
	}
	
	@Override
	public List<DFProformaInvoiceBean> getExchangeRates(String currencyCode) {
		List<DFProformaInvoiceBean> exchangeLists = new ArrayList<>();
		try {
			exchangeLists = jdbcTemplate.query(DFProformaInvoiceQueryUtil.GET_EXCHANGE_RATES_DETAILS,new Object[] { currencyCode },
					new BeanPropertyRowMapper<>(DFProformaInvoiceBean.class));
			return exchangeLists;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return exchangeLists;
	}
	
	@Override
	public List<DFProformaInvoiceBean> getMloMaster(String customer, String sPol) {
		List<DFProformaInvoiceBean> lMLOList = new ArrayList<>();
		try {
			if (!"null".equalsIgnoreCase(sPol) && sPol != null && !sPol.isEmpty()) {
				lMLOList = jdbcTemplate.query(DFProformaInvoiceQueryUtil.GETMLOLISTBYPOL, new Object[] { customer, sPol }, new BeanPropertyRowMapper<>(DFProformaInvoiceBean.class));
			} else {
				lMLOList = jdbcTemplate.query(DFProformaInvoiceQueryUtil.GETMLOLIST, new Object[] { customer }, new BeanPropertyRowMapper<>(DFProformaInvoiceBean.class));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in MLO LIST", e);
		}
		return lMLOList;
	}
	
	@Override
	@Transactional
	public DFProformaInvoiceResultBean saveProformaInvoice(DFProformaInvoiceBean objProformaInvoiceBean, String userId, String mode) {
	    DFProformaInvoiceResultBean resultBean = new DFProformaInvoiceResultBean();
	    boolean isSuccess = false;
	    double TCamt = 0.0, BCamt = 0.0;

	    try {
	        String location = getLocationForDFProformaInvoice(objProformaInvoiceBean.getCompanyCode());
	        String invoiceNo = generateDFProformaInvoiceNo(location, objProformaInvoiceBean.getInvoiceDate());
	        System.out.println("Inv Date: " + objProformaInvoiceBean.getInvoiceDate() + " | Inv No: " + invoiceNo);

	        objProformaInvoiceBean.setInvoiceNo(invoiceNo);

	        String accountHead = "";

	        if (CommonUtil.checkEmptyString(accountHead).isEmpty()) {

	            try{
	            	jdbcTemplate.update(
	                DFProformaInvoiceQueryUtil.SAVE_DFPROFORMA_INVOICE_HDR,
	                objProformaInvoiceBean.getInvoiceNo(),
	                objProformaInvoiceBean.getInvoiceDate(),
	                objProformaInvoiceBean.getCustomerName(),
	                objProformaInvoiceBean.getSubject(),	                               
	                objProformaInvoiceBean.getCurrencyName(),
	                Double.parseDouble(objProformaInvoiceBean.getExchangeRate()),
	                objProformaInvoiceBean.getVoyage(),
	                objProformaInvoiceBean.getServiceName(),
	                objProformaInvoiceBean.getUnit20(),
	                objProformaInvoiceBean.getUnit40(),
	                userId,
	                objProformaInvoiceBean.getMloName(),
	                objProformaInvoiceBean.getVesselName(),
	                objProformaInvoiceBean.getPol(),
	                objProformaInvoiceBean.getPod(),	                 
	                objProformaInvoiceBean.getCompanyCode(),
	                objProformaInvoiceBean.getQuotationNumber(),
//	                AccountsConstants.TRADE_CREDITORS_AH,
//	                AccountsConstants.TRADE_CREDITORS_SG,
	                objProformaInvoiceBean.getFpod(),
	                mode,
	                objProformaInvoiceBean.getWorkOrder()
	               );
	            	
	            	isSuccess = saveDFProformaInvoiceDetails(invoiceNo, objProformaInvoiceBean.getgIDtl(), objProformaInvoiceBean, userId);
	            	
	            }
	            catch(Exception e) {
	            	e.printStackTrace();
	            }
	           

	            resultBean.setCode(invoiceNo);
	            resultBean.setSuccess(isSuccess);

	        } else {
	            resultBean.setSuccess(false);
	            resultBean.setMessage(accountHead);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();

	        // Parse cause if any
	        if (e.getCause() != null) {
	            String cause = e.getCause().toString();
	            resultBean.setMessage(cause.replace("org.postgresql.util.PSQLException: ERROR:", " "));
	        }

	        // Handle duplicate key exception
	        if (!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty()
	                && e.getMessage().contains("gi_invno_ukey")) {
	            resultBean.setMessage("Duplicate values occurred.");
	        }

	        resultBean.setSuccess(false);
	    }

	    return resultBean;
	}

	
	public String generateDFProformaInvoiceNo(String sLocation,String invoicedate) {
		String sInvoiceNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));	
		if(sLocation.length()>2) {sLocation = sLocation.substring(0, 2);}
		String sGITerm,sStatingNo;
		int sGITermLength=0;
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date;
		try {
			date = formatter.parse(invoicedate);
		
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String Gidate = df.format(date);

		if (sLocation.equalsIgnoreCase("DU")) {
			sCurrentYear = Gidate.substring(2);
			sGITerm = "DFPI" + sCurrentYear;
			sStatingNo = "DFPI" + sCurrentYear + "0001";
			sGITermLength = (sGITerm.length() + 1);

		} else {
			sCurrentYear = Gidate.substring(2);
			sGITerm = sLocation + "DFPI" + sCurrentYear;
			sStatingNo = sLocation + "DFPI" + sCurrentYear + "0001";
			sGITermLength = (sGITerm.length() + 1);
		}
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DFProformaInvoiceQueryUtil.GET_DFPROFORMA_INVOICE_NO, new Object[] { sStatingNo, sGITermLength - 1, sGITerm,
				sGITermLength, sGITerm + '%' });
		for (Map row : rows) {
			sInvoiceNo = (String) row.get("INVOICE_NO");
		}
		}

		catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return sInvoiceNo;
	}
	
	public String getLocationForDFProformaInvoice(String sCompanyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DFProformaInvoiceQueryUtil.GET_DFPROFORMA_INV_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}
	
	
	public boolean saveDFProformaInvoiceDetails(String sInvoiceNo, List<DFProformaInvoiceDetailBean> alDetailList,
			DFProformaInvoiceBean objProformaInvoiceBean, String userId) {
		boolean isSuccess = false; //
		UserDetail userDetails = (UserDetail) //
		SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String userCompany = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_USER_COMPANY,
					new Object[] { userId }, String.class);
			int slNo = 1;
			for (DFProformaInvoiceDetailBean objproformaInvoiceDetailBean : alDetailList) {
				if (userCompany.equalsIgnoreCase("C0001")) {
					if ("".equalsIgnoreCase(
							CommonExcelUtils.checkEmptyString(objproformaInvoiceDetailBean.getVoyageCode()))) {
						if (objProformaInvoiceBean.getVoyage() != null && !objProformaInvoiceBean.getVoyage().isEmpty()) {
							objproformaInvoiceDetailBean.setVoyageCode(objProformaInvoiceBean.getVoyage());
						}
					}
					if ("".equalsIgnoreCase(
							CommonExcelUtils.checkEmptyString(objproformaInvoiceDetailBean.getSectorCode()))) {
						if (objProformaInvoiceBean.getServiceName() != null
								&& !objProformaInvoiceBean.getServiceName().isEmpty()) {
							objproformaInvoiceDetailBean.setSectorCode(objProformaInvoiceBean.getServiceName());
						}
					}
					if ("".equalsIgnoreCase(
							CommonExcelUtils.checkEmptyString(objproformaInvoiceDetailBean.getVesselCode()))) {
						if (objProformaInvoiceBean.getVesselName() != null
								&& !objProformaInvoiceBean.getVesselName().isEmpty()) {
							objproformaInvoiceDetailBean.setVesselCode(objProformaInvoiceBean.getVesselName());
						}
					}
				}

				if ((objProformaInvoiceBean.getCompanyCode().equals("C0001")))

				if (objproformaInvoiceDetailBean.getPortCode() != null) {
					if (objproformaInvoiceDetailBean.getPortCode().contains("-")) {
						String[] polseq = objproformaInvoiceDetailBean.getPortCode().split("-");
						objproformaInvoiceDetailBean.setPortSequence(polseq[0]);
						objproformaInvoiceDetailBean.setPortCode(polseq[1]);
					}
				}
	
					slNo++;
					int iGiDtl = jdbcTemplate.update(DFProformaInvoiceQueryUtil.SAVE_DFPROFORMA_INVOICE_DTL, new Object[] { sInvoiceNo,
							slNo,objproformaInvoiceDetailBean.getAccountHead(),objproformaInvoiceDetailBean.getSubAccountCode(),
							objproformaInvoiceDetailBean.getNarration(),  safeParseDouble(objproformaInvoiceDetailBean.getTcAmount()),
							safeParseDouble(objproformaInvoiceDetailBean.getBcAmount()),  safeParseDouble(objproformaInvoiceDetailBean.getTotalBCamount()),
							safeParseDouble(objproformaInvoiceDetailBean.getTotalTCamount()),objproformaInvoiceDetailBean.getPortSequence(),objproformaInvoiceDetailBean.getVesselCode(),
							objproformaInvoiceDetailBean.getVoyageCode(),objproformaInvoiceDetailBean.getSector()
																			

					});
					
					if (iGiDtl > 0) {
						isSuccess = true;
					}
					
				
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return isSuccess;
	}
	
	private double safeParseDouble(String value) {
	    try {
	        return Double.parseDouble(value != null ? value.trim() : "0");
	    } catch (NumberFormatException e) {
	        return 0.0;
	    }
	}
	
	@Override
	public List<DFProformaInvoiceBean> searchInvoiceDtl(DFProformaInvoiceBean invoiceBean, String userId) {
	    List<DFProformaInvoiceBean> invoiceDtlList = new ArrayList<>();
	    try {
	        String query = DFProformaInvoiceQueryUtil.SEARCH_LIST_DF_PROFORMA_INVOICE;

	        if (invoiceBean.getVoyageCode() != null && !invoiceBean.getVoyageCode().isEmpty()) {
	            query += " AND a.voyage_code = '" + invoiceBean.getVoyageCode().trim() + "'";
	        }
	        if (invoiceBean.getPol() != null && !invoiceBean.getPol().isEmpty()) {
	            query += " AND a.pol = '" + invoiceBean.getPol().trim() + "'";
	        }
	        if (invoiceBean.getPod() != null && !invoiceBean.getPod().isEmpty()) {
	            query += " AND a.pod = '" + invoiceBean.getPod().trim() + "'";
	        }
	        if (invoiceBean.getVessel() != null && !invoiceBean.getVessel().isEmpty()) {
	            query += " AND a.vessel = '" + invoiceBean.getVessel().trim() + "'";
	        }
	        if (invoiceBean.getPayer() != null && !invoiceBean.getPayer().isEmpty()) {
	            query += " AND a.customer = '" + invoiceBean.getPayer().trim() + "'";
	        }
	        if (invoiceBean.getInvoiceNo() != null && !invoiceBean.getInvoiceNo().isEmpty()) {
	            query += " AND a.invoice_no LIKE '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%'";
	        }

	        System.out.println("Invoice Search Query = " + query);

	        invoiceDtlList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DFProformaInvoiceBean.class));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return invoiceDtlList;
	}

	
	@Override
	public List<DFProformaInvoiceBean> getInvoiceReport(DFProformaInvoiceBean invoiceBean) {
		List<DFProformaInvoiceBean> invoiceDtlList = new ArrayList<>();
		String Exporttype=".xlsx";
		String ExportName="GeneralInvoice";
		
		try {
			String query = DFProformaInvoiceQueryUtil.SEARCH_LIST_DF_PROFORMA_INVOICE;

	        if (invoiceBean.getVoyageCode() != null && !invoiceBean.getVoyageCode().isEmpty()) {
	            query += " AND a.voyage_code = '" + invoiceBean.getVoyageCode().trim() + "'";
	        }
	        if (invoiceBean.getPol() != null && !invoiceBean.getPol().isEmpty()) {
	            query += " AND a.pol = '" + invoiceBean.getPol().trim() + "'";
	        }
	        if (invoiceBean.getPod() != null && !invoiceBean.getPod().isEmpty()) {
	            query += " AND a.pod = '" + invoiceBean.getPod().trim() + "'";
	        }
	        if (invoiceBean.getVessel() != null && !invoiceBean.getVessel().isEmpty()) {
	            query += " AND a.vessel = '" + invoiceBean.getVessel().trim() + "'";
	        }
	        if (invoiceBean.getPayer() != null && !invoiceBean.getPayer().isEmpty()) {
	            query += " AND a.customer = '" + invoiceBean.getPayer().trim() + "'";
	        }
	        if (invoiceBean.getInvoiceNo() != null && !invoiceBean.getInvoiceNo().isEmpty()) {
	            query += " AND a.invoice_no LIKE '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%'";
	        }

	        System.out.println("Invoice Export Query = " + query);
	        
	        invoiceDtlList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DFProformaInvoiceBean.class));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceDtlList;
	}
	
	@Override
	public String claimIdCheck(String quotation) {

		String claim_id = "";
		int i = 0;
		int j = 0;
		
		try{
			if (quotation != null && !quotation.equals("")) {

				if (quotation.startsWith("DPI") || quotation.startsWith("SIDPI")) {

					i = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getClaimIdCheckPINTEMP, new Object[] { quotation }, Integer.class);

					if (i > 0) {

						claim_id = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getClaimIdfromDPI, new Object[] { quotation }, String.class);

					}

				} else if (quotation.startsWith("MPIN")) {

					j = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getClaimIdCheckPIN, new Object[] { quotation }, Integer.class);

					if (j > 0) {

						claim_id = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getClaimIdfromDPI_PIN, new Object[] { quotation }, String.class);

					}

				}

			}
		}catch(Exception e){
			e.printStackTrace();
		}

		

		return claim_id;
	}
	
	public void insertFiles(String invoiceNo, String  filename,String  path)  {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 	
			 	jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { invoiceNo, filename,path });
			 
		}catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		
	}
	
	@Override
	public String checkPayerForIndiaBankDetails(String invoice) {
		String paymentCountry = "";
		try {
			paymentCountry = jdbcTemplate.queryForObject(DFProformaInvoiceQueryUtil.GETPAYE_COUNTRY, new Object[] { invoice }, String.class);
			System.out.println("paymentCountry" + paymentCountry);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}
	
	@Override
	public DFProformaInvoiceBean getDfProformaInvoiceView(String invoiceNo) {
		DFProformaInvoiceBean objGeneralInvoiceBean = null;
		List<DFProformaInvoiceDetailBean> lGIDetList = new ArrayList<>();
try {
			
			 objGeneralInvoiceBean = jdbcTemplate.queryForObject(
				    DFProformaInvoiceQueryUtil.GET_DF_PROFORMA_INVOICE_HDR_VIEWS,
				    new Object[] { invoiceNo },
				    new BeanPropertyRowMapper<>(DFProformaInvoiceBean.class)
				);
			
			
			lGIDetList = jdbcTemplate.query(DFProformaInvoiceQueryUtil.GET_DF_PROFORMA_INVOICE_DTL_VIEWS, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(DFProformaInvoiceDetailBean.class));

			
			String currency = lGIDetList.get(0).getCurrencyName();
			
			List<Map<String, Object>> vatInDt = jdbcTemplate
					.queryForList(
							" select count(*) as cont from dfproforma_invoice_hdr where to_date(to_char(invoice_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('01-01-2018','dd-mm-YYYY') and invoice_no = ? and  (gi_company_code='C0001') \r\n"
							+ " ",
							new Object[] { invoiceNo });
			objGeneralInvoiceBean.setCheckVATDate("N");
			for (Map<String, Object> vatDt : vatInDt) {
				if (Integer.parseInt(String.valueOf(vatDt.get("cont"))) > 0) {
					objGeneralInvoiceBean.setCheckVATDate("Y");
				}
			}
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DFProformaInvoiceQueryUtil.GET_DF_PROFORMA_INVOICE_DTL_TOTAL, new Object[] { invoiceNo });

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DFProformaInvoiceQueryUtil.GET_DF_PROFORMA_INVOICE_DTL_TOTAL1, new Object[] { invoiceNo });
			
			for (Map row : rows) {
			    Object bcAmountObj = row.get("bcamount");
			    Object tcAmountObj = row.get("tcamount");

			    if (bcAmountObj instanceof BigDecimal) {
			        objGeneralInvoiceBean.setBcAmount(((BigDecimal) bcAmountObj).doubleValue());
			    } else {
			        objGeneralInvoiceBean.setBcAmount(0.0);
			    }

			    if (tcAmountObj instanceof BigDecimal) {
			        objGeneralInvoiceBean.setTcAmount(((BigDecimal) tcAmountObj).doubleValue());
			    } else {
			        objGeneralInvoiceBean.setTcAmount(0.0);
			    }
			}

			for (Map row : rows1) {
			    Object bcAmountObj = row.get("bcamount");
			    Object tcAmountObj = row.get("tcamount");

			    if (bcAmountObj instanceof BigDecimal) {
			        objGeneralInvoiceBean.setBcAmount(((BigDecimal) bcAmountObj).doubleValue());
			    } else {
			        objGeneralInvoiceBean.setBcAmount(0.0);
			    }

			    if (tcAmountObj instanceof BigDecimal) {
			        objGeneralInvoiceBean.setTcAmount(((BigDecimal) tcAmountObj).doubleValue());
			    } else {
			        objGeneralInvoiceBean.setTcAmount(0.0);
			    }
			}
			
			objGeneralInvoiceBean.setgIDtl(lGIDetList);
	//		objGeneralInvoiceBean.setGIhdr(headerBean);
			
			objGeneralInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTcAmount(), currency));			
			objGeneralInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getBcAmount(), currency));
			objGeneralInvoiceBean.setFiles(fetchFileName(invoiceNo));
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in view data GI:::", e);
		}
		return objGeneralInvoiceBean;
	}
	
	@Override
	public DFProformaInvoiceBean getDFInvoiceForView(String invoiceNo) {
		DFProformaInvoiceBean objGeneralInvoiceBean = null;
		List<DFProformaInvoiceDetailBean> lGIDetList = new ArrayList<>();
		try {
			
			DFProformaInvoiceBean headerBean = jdbcTemplate.queryForObject(
				    DFProformaInvoiceQueryUtil.GET_DF_PROFORMA_INVOICE_DTL_VIEW,
				    new Object[] { invoiceNo },
				    new BeanPropertyRowMapper<>(DFProformaInvoiceBean.class)
				);
			
			objGeneralInvoiceBean = new DFProformaInvoiceBean();
			
			lGIDetList = jdbcTemplate.query(DFProformaInvoiceQueryUtil.GET_DF_PROFORMA_INVOICE_DTL_VIEW, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(DFProformaInvoiceDetailBean.class));

			
			String currency = lGIDetList.get(0).getCurrencyName();

			List<Map<String, Object>> vatInDt = jdbcTemplate
					.queryForList(
							" select count(*) as cont from dfproforma_invoice_hdr where to_date(to_char(invoice_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('01-01-2018','dd-mm-YYYY') and invoice_no = ? and  (gi_company_code='C0001') \r\n"
							+ " ",
							new Object[] { invoiceNo });
			objGeneralInvoiceBean.setCheckVATDate("N");
			for (Map<String, Object> vatDt : vatInDt) {
				if (Integer.parseInt(String.valueOf(vatDt.get("cont"))) > 0) {
					objGeneralInvoiceBean.setCheckVATDate("Y");
				}
			}
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DFProformaInvoiceQueryUtil.GET_DF_PROFORMA_INVOICE_DTL_TOTAL, new Object[] { invoiceNo });

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DFProformaInvoiceQueryUtil.GET_DF_PROFORMA_INVOICE_DTL_TOTAL1, new Object[] { invoiceNo });
			
			for (Map row : rows) {
			    Object bcAmountObj = row.get("bcamount");
			    Object tcAmountObj = row.get("tcamount");

			    if (bcAmountObj instanceof BigDecimal) {
			        objGeneralInvoiceBean.setBcAmount(((BigDecimal) bcAmountObj).doubleValue());
			    } else {
			        objGeneralInvoiceBean.setBcAmount(0.0);
			    }

			    if (tcAmountObj instanceof BigDecimal) {
			        objGeneralInvoiceBean.setTcAmount(((BigDecimal) tcAmountObj).doubleValue());
			    } else {
			        objGeneralInvoiceBean.setTcAmount(0.0);
			    }
			}

			for (Map row : rows1) {
			    Object bcAmountObj = row.get("bcamount");
			    Object tcAmountObj = row.get("tcamount");

			    if (bcAmountObj instanceof BigDecimal) {
			        objGeneralInvoiceBean.setBcAmount(((BigDecimal) bcAmountObj).doubleValue());
			    } else {
			        objGeneralInvoiceBean.setBcAmount(0.0);
			    }

			    if (tcAmountObj instanceof BigDecimal) {
			        objGeneralInvoiceBean.setTcAmount(((BigDecimal) tcAmountObj).doubleValue());
			    } else {
			        objGeneralInvoiceBean.setTcAmount(0.0);
			    }
			}
			
			objGeneralInvoiceBean.setgIDtl(lGIDetList);
			objGeneralInvoiceBean.setGIhdr(headerBean);
			
			objGeneralInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTcAmount(), currency));			
			objGeneralInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getBcAmount(), currency));
			objGeneralInvoiceBean.setFiles(fetchFileName(invoiceNo));
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in view data GI:::", e);
		}
		return objGeneralInvoiceBean;
	}
	
	private List<QuotationFileBean> fetchFileName(String invoiceno) {
		List<QuotationFileBean> quotCharges = new ArrayList<>();

		try {
			String filepath = ConfigurationProps.quotationFilesPath + "/" + invoiceno;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(filepath);
						bean.setInvoice(invoiceno);
						;
						quotCharges.add(bean);

					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	
	@Override
	public boolean checkCCGService(String invoiceCode) {
		boolean isSuccess = false;
		try {
			int ccgType = jdbcTemplate.queryForObject(DFProformaInvoiceQueryUtil.CCG_SERVICE_TYPE_CHECK, new Object[] { invoiceCode },Integer.class);
			if (ccgType > 0) {
				isSuccess = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("ERROR IN DELETE GENERAL INVOICE", e);
		}
		return isSuccess;
	}
	
	@Override
	public DFProformaInvoiceResultBean getVatAccountGeneralInvoice(DFProformaInvoiceBean objGeneralInvoiceBean) {

		boolean isSuccess = false;
		double TCamt = 0.0, BCamt = 0.0;
		DFProformaInvoiceResultBean generalInvoiceResultBean = new DFProformaInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String sLocation = getLocationForDFProformaInvoice(objGeneralInvoiceBean.getCompanyCode());
		String sInvoiceNo = generateDFProformaInvoiceNo(sLocation,objGeneralInvoiceBean.getInvoiceDate());
		objGeneralInvoiceBean.setInvoiceNo(sInvoiceNo);

		try {
			String accounthead = "";
			if (objGeneralInvoiceBean.getCompanyCode().equals("C0001") || objGeneralInvoiceBean.getCompanyCode().equals("C0029") || objGeneralInvoiceBean.getCompanyCode().equals("C0033")) {
				for (DFProformaInvoiceDetailBean objGeneralInvoiceDetailBean : objGeneralInvoiceBean.getgIDtl()) {
					int serviceType = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.SERVICE_TYPE, new Object[] { objGeneralInvoiceDetailBean.getAccountHead() },
							Integer.class);
					if (serviceType == 0) {
						accounthead = " VAT account not mapped for account " + objGeneralInvoiceDetailBean.getAccountHead();
					}
				}

				if (accounthead.isEmpty()) {
					for (DFProformaInvoiceDetailBean objGeneralInvoiceDetailBean : objGeneralInvoiceBean.getgIDtl()) {
						DFProformaInvoiceBean obj = new DFProformaInvoiceBean();
						if ((objGeneralInvoiceBean.getBlRelated() == "Y") && (objGeneralInvoiceBean.getBl() != null)) {
							if (objGeneralInvoiceBean.getBl().length() > 0) {
								obj = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_BL_POL, new Object[] { objGeneralInvoiceBean.getBl() }, new BeanPropertyRowMapper<>(
										DFProformaInvoiceBean.class));
							}
						} else {
							obj.setPol(objGeneralInvoiceBean.getPol());
							obj.setPod(objGeneralInvoiceBean.getPod());
						}

						String clientType = "";
						try {

							clientType = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.CLIENT_TYPE, new Object[] { objGeneralInvoiceBean.getMloName() }, String.class);

						} catch (Exception e) {
							generalInvoiceResultBean.setMessage("Please select payer");
							generalInvoiceResultBean.setSuccess(false);

							return generalInvoiceResultBean;
						}

						String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE, new Object[] { objGeneralInvoiceDetailBean.getAccountHead() },
								String.class);

						String serviceProvided = "";

						if (obj.getPod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")
								&& obj.getPol().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) { // UAE
																																				// PORTS
																																				// check..
							serviceProvided = "domestic";

						} else if (!obj.getPod().isEmpty() && !obj.getPol().isEmpty()) {

							if ("Freight Service".equalsIgnoreCase(serviceType.trim())) {
								serviceProvided = "Both";

							} else {

								if (obj.getPod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) // UAE
																																				// PORTS
																																				// check..
									serviceProvided = "domestic";
								else
									serviceProvided = "international";
							}
						}

						String tax_perc = "0";
						String taxAccount = "";
						String tax_type = "";
						List<Map<String, Object>> rows = null;
						if (!CommonUtil.checkEmptyString(serviceProvided).isEmpty()) {
							rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_TAX, new Object[] { serviceType, serviceProvided, clientType });
						} else if(objGeneralInvoiceBean.getCompanyCode().equals("C0001")) {
							rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_TAX_WITHOUT_SERVCE, new Object[] { serviceType, clientType });

						} else if(objGeneralInvoiceBean.getCompanyCode().equals("C0029")){
							rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_TAX_WITHOUT_SERVCE_MALSIYA, new Object[] { serviceType, clientType });

						}
						else if(objGeneralInvoiceBean.getCompanyCode().equals("C0033")){
							rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_TAX_WITHOUT_SERVCE_MALSIYA, new Object[] { serviceType, clientType });

						}
						DFProformaInvoiceBean bean = new DFProformaInvoiceBean();
						for (Map row : rows) {
//							if (row.get("tax_type") != null) {
//
//								tax_type = String.valueOf(row.get("tax_type"));
//								tax_perc = row.get("tax_perc").toString().trim();
//								taxAccount = row.get("tax_account_id").toString().trim();
//
//								double tctax = objGeneralInvoiceDetailBean.getTcAmount() * (Double.parseDouble(tax_perc) / 100);
//
//								double bctax = objGeneralInvoiceDetailBean.getBcAmount() * (Double.parseDouble(tax_perc) / 100);
//								bean.setVatType(tax_type);
//								bean.setVatTcAmount(tctax);
//								bean.setVatBcAmount(bctax);
//								bean.setVatPerc(tax_perc);
//								bean.setVatAccount(taxAccount);
//							}
						}

						generalInvoiceResultBean.setbGeneralInvoice(bean);
						generalInvoiceResultBean.setSuccess(true);
					}

				} else {
					generalInvoiceResultBean.setMessage(accounthead);
					generalInvoiceResultBean.setSuccess(false);
				}
			}
		} catch (DuplicateKeyException e) {
			e.printStackTrace();

		}

		return generalInvoiceResultBean;

	}

}
