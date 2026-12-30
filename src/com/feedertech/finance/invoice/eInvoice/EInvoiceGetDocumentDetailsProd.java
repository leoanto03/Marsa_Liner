package com.feedertech.finance.invoice.eInvoice;

import java.sql.Timestamp;
import java.time.OffsetDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class EInvoiceGetDocumentDetailsProd {

	@Autowired
	private JdbcTemplate jdbcTemplate;

//	private static final String tokenUrl = "https://api.myinvois.hasil.gov.my/connect/token";
//	private static final String clientId = "38f70529-d2c0-4bd9-b2ee-398ba5b75484";
//	private static final String clientSecret = "94ea6480-b0be-49fc-aae1-5bd10b859d59";
//	private static final String grantType = "client_credentials";
//	private static final String scope = "InvoicingAPI";
//
//	private static final String TIN_VALIDATE_URL = "https://api.myinvois.hasil.gov.my/api/v1.0/taxpayer/validate/{tin}?idType={idType}&idValue={idValue}";
//	private static final String SUBMIT_URL = "https://api.myinvois.hasil.gov.my/api/v1.0/documentsubmissions";
	
	
	private static final String tokenUrl = "https://api.myinvois.hasil.gov.my/connect/token";
	private static final String clientId = "860c576e-36d8-438a-8a01-bbd890b8ce09";
	private static final String clientSecret = "65049663-e6be-4291-b010-c014575bf30b";
	private static final String grantType = "client_credentials";
	private static final String scope = "InvoicingAPI";

	
	private static final String TIN_VALIDATE_URL = "https://api.myinvois.hasil.gov.my/api/v1.0/taxpayer/validate/{tin}?idType={idType}&idValue={idValue}";
	private static final String SUBMIT_URL = "https://api.myinvois.hasil.gov.my/api/v1.0/documentsubmissions";

	public static String getAccessToken() {
//		try {
//			// Use Apache HttpClient
//			HttpClient httpClient = HttpClients.custom().build();
//			Unirest.setHttpClient(httpClient);
//
//			// Call token endpoint with required form params
//			HttpResponse<String> response = Unirest.post(tokenUrl)
//					.header("Content-Type", "application/x-www-form-urlencoded").field("client_id", clientId)
//					.field("client_secret", clientSecret).field("grant_type", grantType).field("scope", scope)
//					.asString();
//
//			if (response.getStatus() == 200) {
//				JSONObject json = null;
//				try {
//					json = new JSONObject(response.getBody());
//				} catch (JSONException e1) {
//					// TODO Auto-generated catch block
//					e1.printStackTrace();
//				}
//				try {
//					return json.getString("access_token");
//				} catch (JSONException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//			} else {
//				System.out.println("Token request failed with status: " + response.getStatus());
//				System.out.println("Response: " + response.getBody());
//			}
//
//		} catch (UnirestException e) {
//			e.printStackTrace();
//		}

		return null;
	}

	public EInvoiceResultBean getDetailsServicecall(String submissionUid1, String uuid1, String invoiceNo) {
		EInvoiceResultBean bean = new EInvoiceResultBean();
		int statusCode = 0;

//		try {
//			if (submissionUid1 != null && !submissionUid1.isEmpty() && uuid1 != null && !uuid1.isEmpty()) {
//
//				String accesstoken = getAccessToken();
//
//				String url = "https://api.myinvois.hasil.gov.my/api/v1.0/documents/" + uuid1 + "/details";
//
//				Client restClient = Client.create();
//				WebResource webResource = restClient.resource(url);
//				ClientResponse resp = webResource.accept("application/json")
//						.header("Authorization", "Bearer " + accesstoken).get(ClientResponse.class);
//
//				statusCode = resp.getStatus();
//				String responseEntity = IOUtils.toString(resp.getEntityInputStream(), "UTF-8");
//
//				JSONObject responseBody = new JSONObject(responseEntity);
//
//				String uuid = responseBody.optString("uuid");
//				String submissionUid = responseBody.optString("submissionUid");
//				String longId = responseBody.optString("longId");
//				String typeName = responseBody.optString("typeName");
//				String typeVersionName = responseBody.optString("typeVersionName");
//				String issuerTin = responseBody.optString("issuerTin");
//				String issuerName = responseBody.optString("issuerName");
//				String receiverId = responseBody.optString("receiverId");
//				String receiverName = responseBody.optString("receiverName");
//
//				Timestamp dateTimeReceived = parseTimestamp(responseBody.optString("dateTimeReceived"));
//				Timestamp dateTimeValidated = parseTimestamp(responseBody.optString("dateTimeValidated"));
//				Timestamp cancelDateTime = parseTimestamp(responseBody.optString("cancelDateTime"));
//				Timestamp rejectRequestDateTime = parseTimestamp(responseBody.optString("rejectRequestDateTime"));
//				Timestamp dateTimeIssued = parseTimestamp(responseBody.optString("dateTimeIssued"));
//
//				double totalExcludingTax = responseBody.optDouble("totalExcludingTax", 0.0);
//				double totalDiscount = responseBody.optDouble("totalDiscount", 0.0);
//				double totalNetAmount = responseBody.optDouble("totalNetAmount", 0.0);
//				double totalPayableAmount = responseBody.optDouble("totalPayableAmount", 0.0);
//
//				String status = responseBody.optString("status");
//				String createdByUserId = responseBody.optString("createdByUserId");
//				String documentStatusReason = responseBody.optString("documentStatusReason");
//				String internalId = responseBody.optString("internalId");
//
//				String validationStatus = "";
//				if (responseBody.has("validationResults")) {
//					JSONObject validationResults = responseBody.optJSONObject("validationResults");
//					validationStatus = validationResults.optString("status");
//				}
//
//				if (uuid != null && !uuid.isEmpty() && longId != null && !longId.isEmpty()) {
//
//					String generalInvoiceCountSQL = "select count(*) from  E_INVOICE_SUBMISSION where invoice_no=? and uuid=? and submission_uid=?";
//							
//					int generalInvoiceCount = jdbcTemplate.queryForObject(generalInvoiceCountSQL, Integer.class, invoiceNo,uuid,submissionUid);
//
////					String purchaseCreditNoteCountSQL = "SELECT COUNT(*) FROM purchase_creditnote_hdr WHERE uuid = ? AND submissionuid = ? AND pur_creditnote_no = ?";
////					int purchaseCreditNoteCount = jdbcTemplate.queryForObject(purchaseCreditNoteCountSQL, Integer.class,
////							uuid, submissionUid, invoiceNo);
////
////					String creditNoteCountSQL = "SELECT COUNT(*) FROM creditnote_hdr WHERE uuid = ? AND submissionuid = ? AND creditnote_no = ?";
////					int creditNoteCount = jdbcTemplate.queryForObject(creditNoteCountSQL, Integer.class, uuid,
////							submissionUid, invoiceNo);
//
//					if (generalInvoiceCount==0) {
//
//						String formattedQRData = "https://myinvois.hasil.gov.my/" + uuid + "/share/" + longId;
//						String localDir = ConfigurationProps.eInvoiceFilesUploadPath; // e.g., "C:/.../QR"
//						String fileName = "invoice_qr_" + invoiceNo + ".png";
//
//						File dir = new File(localDir);
//						if (!dir.exists()) {
//							dir.mkdirs();
//						}
//
//						Path qrPath = Paths.get(localDir, fileName);
//						String qrCodePath = qrPath.toString();
//						byte[] qrCodeBytes = null;
//
//						try {
//							QRCodeWriter qrCodeWriter = new QRCodeWriter();
//							BitMatrix bitMatrix = qrCodeWriter.encode(formattedQRData, BarcodeFormat.QR_CODE, 300, 300);
//							Files.createDirectories(qrPath.getParent());
//							MatrixToImageWriter.writeToPath(bitMatrix, "PNG", qrPath);
//							qrCodeBytes = Files.readAllBytes(qrPath);
//							System.out.println("QR code saved at: " + qrPath.toAbsolutePath());
//						} catch (WriterException | IOException e) {
//							e.printStackTrace();
//						}
//						String relativePath = "einvoicePath/" + fileName;
//						String insertSubmissionSQL = "INSERT INTO E_INVOICE_SUBMISSION ("
//								+ "uuid, submission_uid, long_id, type_name, type_version_name, issuer_tin, issuer_name, "
//								+ "receiver_id, receiver_name, date_time_received, date_time_validated, total_excluding_tax, "
//								+ "total_discount, total_net_amount, total_payable_amount, status, created_by_user_id, "
//								+ "document_status_reason, cancel_date_time, reject_request_date_time, invoice_no, date_time_issued, "
//								+ "validation_status, qr_code, qr_code_path,qr_code_file_name) "
//								+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
//
//						jdbcTemplate.update(insertSubmissionSQL, uuid, submissionUid, longId, typeName, typeVersionName,
//								issuerTin, issuerName, receiverId, receiverName, dateTimeReceived, dateTimeValidated,
//								totalExcludingTax, totalDiscount, totalNetAmount, totalPayableAmount, status,
//								createdByUserId, documentStatusReason, cancelDateTime, rejectRequestDateTime,
//								internalId, dateTimeIssued, validationStatus, qrCodeBytes, relativePath, fileName);
//
//						if (responseBody.has("validationResults")) {
//							JSONArray steps = responseBody.getJSONObject("validationResults")
//									.optJSONArray("validationSteps");
//							if (steps != null) {
//								String insertStepSQL = "INSERT INTO E_INVOICE_SUBMISSION_DETAILS (invoice_uuid, step_name, step_status) VALUES (?, ?, ?)";
//								for (int i = 0; i < steps.length(); i++) {
//									JSONObject step = steps.getJSONObject(i);
//									String stepName = step.optString("name");
//									String stepStatus = step.optString("status");
//									jdbcTemplate.update(insertStepSQL, uuid, stepName, stepStatus);
//								}
//							}
//						}
//
//						//jdbcTemplate.update(CreditNoteQueryUtil.insertExceptionTIN, invoiceNo, responseEntity,statusCode, "ALL Document Details Retrieval");
//
//					} else {
//					//	int iTemp = jdbcTemplate.update(CreditNoteQueryUtil.insertExceptionDetails, invoiceNo,responseBody.toString(), "ALL Document Details Retrieval LongId");
//					}
//				} else {
//				//	int iTemp = jdbcTemplate.update(CreditNoteQueryUtil.insertExceptionDetails, invoiceNo,responseBody.toString(), "ALL Document Details Retrieval LongId");
//				}
//
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//			int iTemp = jdbcTemplate.update(CreditNoteQueryUtil.insertExceptionDetails, invoiceNo, e.toString(),"ALL Document Details Retrieval Servicecall");
//		}

		return bean;
	}

	private Timestamp parseTimestamp(String datetime) {
		try {
			if (datetime != null && !datetime.trim().isEmpty() && !"null".equalsIgnoreCase(datetime.trim())) {
				// If the datetime string has timezone offset (e.g. "2025-07-18T08:00:00+08:00")
				OffsetDateTime odt = OffsetDateTime.parse(datetime);
				return Timestamp.from(odt.toInstant());
			}
		} catch (Exception e) {
			System.err.println("Failed to parse timestamp: " + datetime);
			e.printStackTrace();
		}
		return null;
	}

}
