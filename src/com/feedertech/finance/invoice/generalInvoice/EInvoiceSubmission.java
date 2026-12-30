package com.feedertech.finance.invoice.generalInvoice;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Base64;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component 
public class EInvoiceSubmission {
	
	@Autowired
    private JdbcTemplate jdbcTemplate;

	private static final String tokenUrl = "https://preprod-api.myinvois.hasil.gov.my/connect/token";
	private static final String clientId = "38f70529-d2c0-4bd9-b2ee-398ba5b75484";
	private static final String clientSecret = "94ea6480-b0be-49fc-aae1-5bd10b859d59";
	private static final String grantType = "client_credentials";
	private static final String scope = "InvoicingAPI";

	
	private static final String TIN_VALIDATE_URL = "https://preprod-api.myinvois.hasil.gov.my/api/v1.0/taxpayer/validate/{tin}?idType={idType}&idValue={idValue}";
	private static final String SUBMIT_URL = "https://preprod-api.myinvois.hasil.gov.my/api/v1.0/documentsubmissions";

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

    public synchronized GeneralInvoiceResultBean eInvoiceGenerationCheck(EInvoiceSubmissionBean bean,EInvoiceSubmissionBean detailbean) throws NoSuchAlgorithmException {
    	GeneralInvoiceResultBean finalbean = new GeneralInvoiceResultBean();
		try {

			String accessToken = getAccessToken();

			if (accessToken != null) {

				int error = getTinValidation(accessToken,bean);

				if (error == 200) {
			
			
			String payerAddress = returnEmptyForNull(bean.getPayeraddress());
			if (payerAddress != null) {
			    payerAddress = payerAddress.replace("\r", "").replace("\n", "\\n");
			}
			
			OffsetTime currentUtcTime = OffsetTime.now(ZoneOffset.UTC);
	        String formattedTime = currentUtcTime.format(DateTimeFormatter.ofPattern("HH:mm:ssXXX"));
	        System.out.println("Current UTC Time: " + formattedTime);

			
			String input ="{\n"
					+ "    \"_D\": \"urn:oasis:names:specification:ubl:schema:xsd:Invoice-2\",\n"
					+ "    \"_A\": \"urn:oasis:names:specification:ubl:schema:xsd:CommonAggregateComponents-2\",\n"
					+ "    \"_B\": \"urn:oasis:names:specification:ubl:schema:xsd:CommonBasicComponents-2\",\n"
					+ "    \"Invoice\": [\n"
					+ "        {\n"
					+ "            \"ID\": [\n"
					+ "                {\n"
					+ "                    \"_\": \""+returnEmptyForNull(bean.getInvoiceno())+"\"\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"IssueDate\": [\n"
					+ "                {\n"
					+ "                    \"_\": \""+bean.getInvoicedate()+"\"\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"IssueTime\": [\n"
					+ "                {\n"
					+ "                    \"_\": \""+formattedTime+"\"\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"InvoiceTypeCode\": [\n"
					+ "                {\n"
					+ "                    \"_\": \"01\",\n"
					+ "                    \"listVersionID\": \"1.0\"\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"DocumentCurrencyCode\": [\n"
					+ "                {\n"
					+ "                    \"_\": \"MYR\"\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"TaxCurrencyCode\": [\n"
					+ "                {\n"
					+ "                    \"_\": \"MYR\"\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"InvoicePeriod\": [\n"
					+ "                {\n"
					+ "                    \"StartDate\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"EndDate\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"Description\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"Not Applicable\"\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"BillingReference\": [\n"
					+ "                {\n"
					+ "                    \"AdditionalDocumentReference\": [\n"
					+ "                        {\n"
					+ "                            \"ID\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": \"\"\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"AdditionalDocumentReference\": [\n"
					+ "                {\n"
					+ "                    \"ID\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"DocumentType\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                },\n"
					+ "                {\n"
					+ "                    \"ID\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"DocumentType\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"DocumentDescription\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                },\n"
					+ "                {\n"
					+ "                    \"ID\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"DocumentType\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                },\n"
					+ "                {\n"
					+ "                    \"ID\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"AccountingSupplierParty\": [\n"
					+ "                {\n"
					+ "                    \"AdditionalAccountID\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\",\n"
					+ "                            \"schemeAgencyName\": \"\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"Party\": [\n"
					+ "                        {\n"
					+ "                            \"IndustryClassificationCode\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": \"52291\",\n"
					+ "                                    \"name\": \"Forwarding of freight\"\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"PartyIdentification\": [\n"
					+ "                                {\n"
					+ "                                    \"ID\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"C25688011050\",\n"
					+ "                                            \"schemeID\": \"TIN\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                },\n"
					+ "                                {\n"
					+ "                                    \"ID\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"201801034242\",\n"
					+ "                                            \"schemeID\": \"BRN\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                },\n"
					+ "                                {\n"
					+ "                                    \"ID\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"B10-2403-32000600\",\n"
					+ "                                            \"schemeID\": \"SST\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                },\n"
					+ "                                {\n"
					+ "                                    \"ID\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"NA\",\n"
					+ "                                            \"schemeID\": \"TTX\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"PostalAddress\": [\n"
					+ "                                {\n"
					+ "                                    \"CityName\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"SELANGOR\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"PostalZone\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"41300\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"CountrySubentityCode\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"10\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"AddressLine\": [\n"
					+ "                                        {\n"
					+ "                                            \"Line\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \"Unit I-07-08 & I-07-09, Block I, Level 7, Mercu Maybank, ,No.3, Persiaran Multimedia,\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        },\n"
					+ "                                        {\n"
					+ "                                            \"Line\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \" I-City,Seksyen 7, 40000 Shah Alam, Selangor.,41300, KLANG,\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        },\n"
					+ "                                        {\n"
					+ "                                            \"Line\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \" SELANGOR, MALAYSIA\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"Country\": [\n"
					+ "                                        {\n"
					+ "                                            \"IdentificationCode\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \"MYS\",\n"
					+ "                                                    \"listID\": \"ISO3166-1\",\n"
					+ "                                                    \"listAgencyID\": \"6\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"PartyLegalEntity\": [\n"
					+ "                                {\n"
					+ "                                    \"RegistrationName\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"MARSALINER SHIPPING (M) SDN BHD\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"Contact\": [\n"
					+ "                                {\n"
					+ "                                    \"Telephone\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"+60358706262\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"ElectronicMail\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"anna@@paragondynamics.in\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"AccountingCustomerParty\": [\n"
					+ "                {\n"
					+ "                    \"Party\": [\n"
					+ "                        {\n"
					+ "                            \"PostalAddress\": [\n"
					+ "                                {\n"
					+ "                                    \"CityName\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getCityname())+"\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"PostalZone\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getPostcode())+"\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"CountrySubentityCode\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getStatecode())+"\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"AddressLine\": [\n"
					+ "                                        {\n"
					+ "                                            \"Line\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \""+payerAddress+"\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        },\n"
					+ "                                        {\n"
					+ "                                            \"Line\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \""+returnEmptyForNull(bean.getPayeraddress1())+"\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        },\n"
					+ "                                        {\n"
					+ "                                            \"Line\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \""+returnEmptyForNull(bean.getPayeraddress2())+"\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"Country\": [\n"
					+ "                                        {\n"
					+ "                                            \"IdentificationCode\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \""+returnEmptyForNull(bean.getCountrycode())+"\",\n"
					+ "                                                    \"listID\": \"ISO3166-1\",\n"
					+ "                                                    \"listAgencyID\": \"6\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"PartyLegalEntity\": [\n"
					+ "                                {\n"
					+ "                                    \"RegistrationName\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getPayer())+"\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"PartyIdentification\": [\n"
					+ "                                {\n"
					+ "                                    \"ID\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getPayertin())+"\",\n"
					+ "                                            \"schemeID\": \"TIN\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                },\n"
					+ "                                {\n"
					+ "                                    \"ID\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getPayerbrn())+"\",\n"
					+ "                                            \"schemeID\": \"BRN\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                },\n"
					+ "                                {\n"
					+ "                                    \"ID\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getSstnumber())+"\",\n"
					+ "                                            \"schemeID\": \"SST\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                },\n"
					+ "                                {\n"
					+ "                                    \"ID\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"NA\",\n"
					+ "                                            \"schemeID\": \"TTX\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"Contact\": [\n"
					+ "                                {\n"
					+ "                                    \"Telephone\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getPayerphno())+"\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"ElectronicMail\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getPayeremail())+"\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"Delivery\": [\n"
					+ "                {\n"
					+ "                    \"DeliveryParty\": [\n"
					+ "                        {\n"
					+ "                            \"PartyLegalEntity\": [\n"
					+ "                                {\n"
					+ "                                    \"RegistrationName\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getPayer())+"\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"PostalAddress\": [\n"
					+ "                                {\n"
					+ "                                    \"CityName\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getCityname())+"\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"PostalZone\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getPostcode())+"\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"CountrySubentityCode\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getStatecode())+"\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"AddressLine\": [\n"
					+ "                                        {\n"
					+ "                                            \"Line\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \""+payerAddress+"\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        },\n"
					+ "                                        {\n"
					+ "                                            \"Line\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \""+returnEmptyForNull(bean.getPayeraddress1())+"\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        },\n"
					+ "                                        {\n"
					+ "                                            \"Line\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \""+returnEmptyForNull(bean.getPayeraddress2())+"\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"Country\": [\n"
					+ "                                        {\n"
					+ "                                            \"IdentificationCode\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \""+returnEmptyForNull(bean.getCountrycode())+"\",\n"
					+ "                                                    \"listID\": \"ISO3166-1\",\n"
					+ "                                                    \"listAgencyID\": \"6\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"PartyIdentification\": [\n"
					+ "                                {\n"
					+ "                                    \"ID\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getPayertin())+"\",\n"
					+ "                                            \"schemeID\": \"TIN\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                },\n"
					+ "                                {\n"
					+ "                                    \"ID\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \""+returnEmptyForNull(bean.getPayerbrn())+"\",\n"
					+ "                                            \"schemeID\": \"BRN\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"Shipment\": [\n"
					+ "                        {\n"
					+ "                            \"ID\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": \"\"\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"FreightAllowanceCharge\": [\n"
					+ "                                {\n"
					+ "                                    \"ChargeIndicator\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": false\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"AllowanceChargeReason\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"Amount\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": 0,\n"
					+ "                                            \"currencyID\": \"MYR\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"PaymentMeans\": [\n"
					+ "                {\n"
					+ "                    \"PaymentMeansCode\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"03\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"PayeeFinancialAccount\": [\n"
					+ "                        {\n"
					+ "                            \"ID\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": \"\"\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"PaymentTerms\": [\n"
					+ "                {\n"
					+ "                    \"Note\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"BANK TRANSAFER\"\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"PrepaidPayment\": [\n"
					+ "                {\n"
					+ "                    \"ID\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"PaidAmount\": [\n"
					+ "                        {\n"
					+ "                            \"_\": 0,\n"
					+ "                            \"currencyID\": \"MYR\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"PaidDate\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"PaidTime\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"AllowanceCharge\": [\n"
					+ "                {\n"
					+ "                    \"ChargeIndicator\": [\n"
					+ "                        {\n"
					+ "                            \"_\": false\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"AllowanceChargeReason\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"Amount\": [\n"
					+ "                        {\n"
					+ "                            \"_\": 0,\n"
					+ "                            \"currencyID\": \"MYR\"\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                },\n"
					+ "                {\n"
					+ "                    \"ChargeIndicator\": [\n"
					+ "                        {\n"
					+ "                            \"_\": false\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"AllowanceChargeReason\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"Amount\": [\n"
					+ "                        {\n"
					+ "                            \"_\": 0,\n"
					+ "                            \"currencyID\": \"MYR\"\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"TaxTotal\": [\n"
					+ "                {\n"
					+ "                    \"TaxAmount\": [\n"
					+ "                        {\n"
					+ "                            \"_\": "+returnZeroIfNullOrEmpty(detailbean.getTaxamount())+",\n"
					+ "                            \"currencyID\": \"MYR\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"TaxSubtotal\": [\n"
					+ "                        {\n"
					+ "                            \"TaxableAmount\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": "+returnZeroIfNullOrEmpty(detailbean.getTaxableamount())+",\n"
					+ "                                    \"currencyID\": \"MYR\"\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"TaxAmount\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": "+returnZeroIfNullOrEmpty(detailbean.getTaxamount())+",\n"
					+ "                                    \"currencyID\": \"MYR\"\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"TaxCategory\": [\n"
					+ "                                {\n"
					+ "                                    \"ID\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"02\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"TaxScheme\": [\n"
					+ "                                        {\n"
					+ "                                            \"ID\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \"OTH\",\n"
					+ "                                                    \"schemeID\": \"UN/ECE 5153\",\n"
					+ "                                                    \"schemeAgencyID\": \"6\"\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"LegalMonetaryTotal\": [\n"
					+ "                {\n"
					+ "                    \"LineExtensionAmount\": [\n"
					+ "                        {\n"
					+ "                            \"_\": "+returnZeroIfNullOrEmpty(detailbean.getTaxableamount())+",\n"
					+ "                            \"currencyID\": \"MYR\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"TaxExclusiveAmount\": [\n"
					+ "                        {\n"
					+ "                            \"_\": "+returnZeroIfNullOrEmpty(detailbean.getTaxableamount())+",\n"
					+ "                            \"currencyID\": \"MYR\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"TaxInclusiveAmount\": [\n"  
					+ "                        {\n"
					+ "                            \"_\": "+returnZeroIfNullOrEmpty(detailbean.getTotalPayableAmount())+",\n"
					+ "                            \"currencyID\": \"MYR\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"AllowanceTotalAmount\": [\n"
					+ "                        {\n"
					+ "                            \"_\": 0,\n"
					+ "                            \"currencyID\": \"MYR\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"ChargeTotalAmount\": [\n"
					+ "                        {\n"
					+ "                            \"_\": 0,\n"
					+ "                            \"currencyID\": \"MYR\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"PayableRoundingAmount\": [\n"
					+ "                        {\n"
					+ "                            \"_\": 0,\n"
					+ "                            \"currencyID\": \"MYR\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"PayableAmount\": [\n"
					+ "                        {\n"
					+ "                            \"_\": "+returnZeroIfNullOrEmpty(detailbean.getTotalPayableAmount())+",\n"
					+ "                            \"currencyID\": \"MYR\"\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ],\n"
					+ "            \"InvoiceLine\": [\n"
					+ "                {\n"
					+ "                    \"ID\": [\n"
					+ "                        {\n"
					+ "                            \"_\": \"1\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"InvoicedQuantity\": [\n"
					+ "                        {\n"
					+ "                            \"_\": 1,\n"
					+ "                            \"unitCode\": \"XUN\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"LineExtensionAmount\": [\n"
					+ "                        {\n"
					+ "                            \"_\": 0.0,\n"
					+ "                            \"currencyID\": \"MYR\"\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"AllowanceCharge\": [\n"
					+ "                        {\n"
					+ "                            \"ChargeIndicator\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": false\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"AllowanceChargeReason\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": \"\"\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"MultiplierFactorNumeric\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": 0.0\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"Amount\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": 0,\n"
					+ "                                    \"currencyID\": \"MYR\"\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        },\n"
					+ "                        {\n"
					+ "                            \"ChargeIndicator\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": false\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"AllowanceChargeReason\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": \"\"\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"MultiplierFactorNumeric\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": 0.0\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"Amount\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": 0,\n"
					+ "                                    \"currencyID\": \"MYR\"\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"TaxTotal\": [\n"
					+ "                        {\n"
					+ "                            \"TaxAmount\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": "+returnZeroIfNullOrEmpty(detailbean.getTaxamount())+",\n"
					+ "                                    \"currencyID\": \"MYR\"\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"TaxSubtotal\": [\n"
					+ "                                {\n"
					+ "                                    \"TaxableAmount\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": "+returnZeroIfNullOrEmpty(detailbean.getTaxableamount())+",\n"
					+ "                                            \"currencyID\": \"MYR\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"TaxAmount\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": "+returnZeroIfNullOrEmpty(detailbean.getTaxamount())+",\n"
					+ "                                            \"currencyID\": \"MYR\"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"Percent\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": "+detailbean.getVatperc()+"\n"
					+ "                                        }\n"
					+ "                                    ],\n"
					+ "                                    \"TaxCategory\": [\n"
					+ "                                        {\n"
					+ "                                            \"ID\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \"02\"\n"
					+ "                                                }\n"
					+ "                                            ],\n"
					+ "                                            \"TaxExemptionReason\": [\n"
					+ "                                                {\n"
					+ "                                                    \"_\": \"Not Applicable\"\n"
					+ "                                                }\n"
					+ "                                            ],\n"
					+ "                                            \"TaxScheme\": [\n"
					+ "                                                {\n"
					+ "                                                    \"ID\": [\n"
					+ "                                                        {\n"
					+ "                                                            \"_\": \"OTH\",\n"
					+ "                                                            \"schemeID\": \"UN/ECE 5153\",\n"
					+ "                                                            \"schemeAgencyID\": \"6\"\n"
					+ "                                                        }\n"
					+ "                                                    ]\n"
					+ "                                                }\n"
					+ "                                            ]\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"Item\": [\n"
					+ "                        {\n"
					+ "                            \"CommodityClassification\": [\n"
					+ "                                {\n"
					+ "                                    \"ItemClassificationCode\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"022\",\n"
					+ "                                            \"listID\": \"CLASS\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                },\n"
					+ "                                {\n"
					+ "                                    \"ItemClassificationCode\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"022\",\n"
					+ "                                            \"listID\": \"OTHERS\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"Description\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": \""+returnEmptyForNull(detailbean.getDescription())+"\"\n"
					+ "                                }\n"
					+ "                            ],\n"
					+ "                            \"OriginCountry\": [\n"
					+ "                                {\n"
					+ "                                    \"IdentificationCode\": [\n"
					+ "                                        {\n"
					+ "                                            \"_\": \"MYS\"\n"
					+ "                                        }\n"
					+ "                                    ]\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"Price\": [\n"
					+ "                        {\n"
					+ "                            \"PriceAmount\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": "+returnZeroIfNullOrEmpty(detailbean.getTaxableamount())+",\n"
					+ "                                    \"currencyID\": \"MYR\"\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        }\n"
					+ "                    ],\n"
					+ "                    \"ItemPriceExtension\": [\n"
					+ "                        {\n"
					+ "                            \"Amount\": [\n"
					+ "                                {\n"
					+ "                                    \"_\": "+returnZeroIfNullOrEmpty(detailbean.getTaxableamount())+",\n"
					+ "                                    \"currencyID\": \"MYR\"\n"
					+ "                                }\n"
					+ "                            ]\n"
					+ "                        }\n"
					+ "                    ]\n"
					+ "                }\n"
					+ "            ]\n"
					+ "        }\n"
					+ "    ]\n"
					+ "}";
			
//			try {
//				
//
//				System.out.println(input);
//
//				
//				String documentHash = calculateSHA256(input);
//	            String base64Encoded = encodeToBase64(input);
//
//				// 4. Build final JSON structure
//				Map<String, Object> documentMap = new HashMap<>();
//				documentMap.put("format", "JSON");
//				documentMap.put("documentHash", documentHash);
//				documentMap.put("codeNumber", bean.getInvoiceno());
//				documentMap.put("document", base64Encoded);
//
//				Map<String, Object> rootMap = new HashMap<>();
//				rootMap.put("documents", new Object[] { documentMap });
//
//				// 5. Convert to pretty JSON
//				ObjectMapper mapper = new ObjectMapper();
//				mapper.enable(SerializationFeature.INDENT_OUTPUT);
//				String finalJson = mapper.writeValueAsString(rootMap);
//
//				System.out.println("Final JSON to Submit:");
//				System.out.println(finalJson);
//				
//				Client restClient = Client.create();
//				WebResource webResource = restClient.resource(SUBMIT_URL);
//				ClientResponse resp = webResource.type("application/json").accept("application/json").header("Authorization", "Bearer " + accessToken).post(ClientResponse.class, finalJson);
//
//				int statusCode = resp.getStatus();
//	            InputStream responseStream = resp.getEntityInputStream();
//
//	            // Read the response stream safely
//	            String responseEntity = null;
//				try {
//					responseEntity = IOUtils.toString(responseStream, "UTF-8");
//				} catch (IOException e1) {
//					// TODO Auto-generated catch block
//					e1.printStackTrace();
//				}
//	            try {
//					responseStream.close();
//				} catch (IOException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				} // Always close the stream
//
//	            if (statusCode == 200 || statusCode == 202) {
//	                System.out.println("Response: " + responseEntity);
//	                try {
//	                	finalbean=parseInvoiceResponse(responseEntity,bean.getInvoiceno(),finalJson,input,statusCode,accessToken);
//					} catch (JSONException e) {
//						// TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//	            } else {
//	                System.err.println("Error Response (" + statusCode + "): " + responseEntity);
//	    			try {
//	    				String invoiceNo = bean.getInvoiceno();
//	    				finalbean=parseInvoiceExceptionResponse(responseEntity,bean.getInvoiceno(),finalJson,input,statusCode);
//	    			  
//	    			} catch (Exception e) {
//	    			    e.printStackTrace();
//	    			}
//	            }
//
//			} catch (JsonProcessingException e) {
//				int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.insertException, bean.getInvoiceno(),"Invoice Submission");
//				e.printStackTrace();
//			}

			
			
		} else {
			finalbean.setMessage(error +" - TIN number not valid");
			finalbean.setSuccess(false);
			int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.insertException, bean.getInvoiceno(),"Invoice Submission");
			//System.out.println("Failed to generate access token.");
		}
		
		}else {
			finalbean.setMessage("Failed to generate access token.");
			finalbean.setSuccess(false);
			int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.insertException, bean.getInvoiceno(),"Invoice Submission");
			//System.out.println("Failed to generate access token.");
		}
		
	} catch (Exception e) {
		int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.insertException, bean.getInvoiceno(),"Invoice Submission");
		e.printStackTrace();
	}
		return finalbean;
	}

	
	
	
	private GeneralInvoiceResultBean parseInvoiceExceptionResponse(String responseEntity, String invoiceno,
			String finalJson, String input, int statusCode) {
		GeneralInvoiceResultBean finalbean = new GeneralInvoiceResultBean();
		String message = "", error = "", submissionUid = "", invoiceCodeNumber = "";
		try {
			JSONObject responseBody = new JSONObject(responseEntity);
			error = responseBody.optString("error");
			finalbean.setMessage(error);
			finalbean.setSuccess(false);
			int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.insertLog, invoiceno, input, finalJson, statusCode,
					responseEntity, "Invoice Submission");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return finalbean;
	}

	private GeneralInvoiceResultBean parseInvoiceResponse(String responseEntity, String invoiceNo, String invoiceJson,String finalJson,int statusCode, String accessToken) throws JSONException {
		GeneralInvoiceResultBean finalbean = new GeneralInvoiceResultBean();
		
		String message = "",uuid="",submissionUid="",invoiceCodeNumber="";

		try {
			JSONObject responseBody = new JSONObject(responseEntity);

			// Get accepted documents
			 submissionUid = responseBody.optString("submissionUid");
		     System.out.println("Submission UID: " + submissionUid);

		    // Get accepted documents
		    JSONArray acceptedDocs = responseBody.optJSONArray("acceptedDocuments");
		    if (acceptedDocs != null && acceptedDocs.length() > 0) {
		        for (int i = 0; i < acceptedDocs.length(); i++) {
		            JSONObject doc = acceptedDocs.getJSONObject(i);
		             uuid = doc.optString("uuid");
		             invoiceCodeNumber = doc.optString("invoiceCodeNumber");

		            System.out.println("ACCEPTED:");
		            System.out.println(" - UUID: " + uuid);
		            System.out.println(" - InvoiceCodeNumber: " + invoiceCodeNumber);
		        }
		        
		        if(statusCode == 200 || statusCode == 202) {
		        	int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.updateGLInvoice, submissionUid,uuid,invoiceNo);
		        	jdbcTemplate.update(GeneralInvoiceQueryUtil.updateGeneralInvoiceInsert,"S",invoiceNo);
		        	//finalbean= getDetailsServicecall(submissionUid,uuid,invoiceNo,accessToken);
		        }
		        
		        int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.insertLog1, invoiceNo,submissionUid,uuid, invoiceJson, finalJson,statusCode, responseEntity,"Invoice Submission");
		        finalbean.setMessage("UUID Generated - " + uuid + " for the Invoice Number - " + invoiceNo);
		        finalbean.setSuccess(true);
		    }

			// Get rejected documents
			JSONArray rejectedDocs = responseBody.optJSONArray("rejectedDocuments");
			if (rejectedDocs != null && rejectedDocs.length() > 0) {
				for (int i = 0; i < rejectedDocs.length(); i++) {
					JSONObject doc = rejectedDocs.getJSONObject(i);
					 invoiceCodeNumber = doc.optString("invoiceCodeNumber");

					JSONObject error = doc.optJSONObject("error");
					if (error != null) {
						String errorCode = error.optString("code");
						String errorMessage = error.optString("message");

						JSONArray detailsArray = error.optJSONArray("details");
						if (detailsArray != null && detailsArray.length() > 0) {
							for (int j = 0; j < detailsArray.length(); j++) {
								JSONObject detail = detailsArray.getJSONObject(j);
								String detailMessage = detail.optString("message");

//								System.out.println("REJECTED: InvoiceCode = " + invoiceCodeNumber + ", ErrorCode = "
//										+ errorCode + ", ErrorMessage = " + errorMessage + ", DetailMessage = "
//										+ detailMessage);
								finalbean.setMessage("REJECTED: InvoiceCode = " + invoiceCodeNumber + ", ErrorCode = "
										+ errorCode + ", ErrorMessage = " + errorMessage + ", DetailMessage = "
										+ detailMessage);
								finalbean.setSuccess(false);
							}
						} else {
//							System.out.println("REJECTED: InvoiceCode = " + invoiceCodeNumber + ", ErrorCode = "
//									+ errorCode + ", ErrorMessage = " + errorMessage);
							finalbean.setMessage("REJECTED: InvoiceCode = " + invoiceCodeNumber + ", ErrorCode = "
									+ errorCode + ", ErrorMessage = " + errorMessage);
							finalbean.setSuccess(false);
						}
					}
				}
				
				try {

					int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.insertLog, invoiceNo, invoiceJson, finalJson,statusCode,responseEntity,"Invoice Submission");
					finalbean.setSuccess(false);
				} catch (Exception e) {
					int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.insertLog, invoiceNo, invoiceJson, finalJson,statusCode,responseEntity,"Invoice Submission");
					e.printStackTrace();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return finalbean;

	}

	private  int getTinValidation(String accessToken, EInvoiceSubmissionBean bean) {
		int statusCode = 0;

		String tin = "NA";
		String idType = "NA";
		String idValue = "NA";
//		try {
//
//			if (bean.getPayertin().equals("EI00000000020")) {
//				tin = "EI00000000020";
//				idType = "BRN";
//				idValue = "NA";
//				statusCode = 200;
//			} else if (!bean.getPayertin().equals("EI00000000020")) {
//				tin = bean.getPayertin();
//				idType = bean.getIdtypedesc();
//				idValue = bean.getIdtype();
//
//				String url = "https://preprod-api.myinvois.hasil.gov.my/api/v1.0/taxpayer/validate/" + tin + "?idType="+ idType + "&idValue=" + idValue;
//
//				Client restClient = Client.create();
//				WebResource webResource = restClient.resource(url);
//
//				ClientResponse resp = webResource.accept("application/json").header("Authorization", "Bearer " + accessToken).get(ClientResponse.class);
//				statusCode = resp.getStatus();
//				
//				InputStream responseStream = resp.getEntityInputStream();
//				// Read the response stream safely
//				String responseEntity = null;
//				try {
//					responseEntity = IOUtils.toString(responseStream, "UTF-8");
//				} catch (IOException e1) {
//					// TODO Auto-generated catch block
//					e1.printStackTrace();
//				}
//				try {
//					responseStream.close();
//				} catch (IOException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				} // Always close the stream
//				
//				int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.insertExceptionTIN, bean.getInvoiceno(),responseEntity,statusCode,"TIN Verification");
//				System.out.println("Response: " + statusCode);
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

		return statusCode;
	}


	public static String calculateSHA256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));

            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }
	
	public static String encodeToBase64(String input) {
        return Base64.getEncoder().encodeToString(input.getBytes(StandardCharsets.UTF_8));
    }
	
	
	private String returnEmptyForNull(String inputString) {
		String s = "";
		try {

			if (inputString == null || inputString == "" || inputString.equals("null") || inputString == "null") {
				s = "NA";
			} else {
				s = inputString;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return s;
	}
	
	private double returnZeroIfNullOrEmpty(Double inputDouble) {
	    if (inputDouble == null) {
	        return 0.0;
	    } else {
	        return inputDouble;
	    }
	}
	
	public GeneralInvoiceResultBean cancelInvoice(String uuid) {
	    GeneralInvoiceResultBean finalBean = new GeneralInvoiceResultBean();

//	    try {
//	        String accessToken = getAccessToken(); // Get access token
//
//	        if (accessToken != null && uuid != null && !uuid.isEmpty()) {
//	            String url = "https://preprod-api.myinvois.hasil.gov.my/api/v1.0/documents/state/" + uuid + "/state";
//	            Client client = Client.create();
//	            WebResource webResource = client.resource(url);
//
//	            // Construct JSON request body
//	            JSONObject requestBody = new JSONObject();
//	            requestBody.put("status", "cancelled");
//	            requestBody.put("reason", "Wrong buyer details"); // Example reason
//
//	            // Send PUT request
//	            ClientResponse response = webResource .type("application/json").accept("application/json") .header("Authorization", "Bearer " + accessToken).put(ClientResponse.class, requestBody.toString());
//
//	            int statusCode = response.getStatus();
//	            System.out.println("Response Code: " + statusCode);
//
//	            InputStream responseStream = response.getEntityInputStream();
//	            String responseBody = IOUtils.toString(responseStream, "UTF-8");
//	            responseStream.close();
//
//	            System.out.println("Raw Response Body: " + responseBody);
//
//	            JSONObject jsonResponse = new JSONObject(responseBody);
//
//	            if (statusCode == 200 && jsonResponse.has("uuid")) {
//	                finalBean.setSuccess(true);
//	                finalBean.setMessage("Invoice " + jsonResponse.getString("uuid") + " successfully cancelled.");
//	                jdbcTemplate.update(GeneralInvoiceQueryUtil.insertCancelLog,uuid, statusCode, jsonResponse.toString(),"","Cancel Invoice");
//    	            jdbcTemplate.update(GeneralInvoiceQueryUtil.updateGeneralInvoiceCancel,"C",uuid);
//	                System.out.println("Invoice Cancelled Successfully.");
//	            } else if (jsonResponse.has("error")) {
//	                // ⚠️ Handle error
//	                JSONObject error = jsonResponse.getJSONObject("error");
//	                String code = error.optString("code", "UNKNOWN_ERROR");
//	                String message = error.optString("message", "Unknown error occurred");
//
//	                String detailMessage = "";
//	                if (error.has("details")) {
//	                    JSONArray details = error.getJSONArray("details");
//	                    if (details.length() > 0) {
//	                        JSONObject detail = details.getJSONObject(0);
//	                        detailMessage = detail.optString("message", "No detail message");
//	                        System.out.println("Detail Message: " + detailMessage);
//	        	            jdbcTemplate.update(GeneralInvoiceQueryUtil.insertCancelLog,uuid, statusCode, detailMessage,code,"Cancel Invoice");
//	        	            jdbcTemplate.update(GeneralInvoiceQueryUtil.updateGeneralInvoiceCancel,"C",uuid);
//
//	                    }
//	                }
//
//	                // Set error on result bean
//	                finalBean.setSuccess(false);
//	                finalBean.setMessage(detailMessage.isEmpty() ? message : detailMessage);
//
//	                // Log error
//	                jdbcTemplate.update(GeneralInvoiceQueryUtil.insertErrorLog,uuid, statusCode, detailMessage, code, message, "Cancel Invoice");
//
//	                System.out.println("Error Code: " + code);
//	                System.out.println("Error Message: " + message);
//	            } else {
//	                // ⚠️ Unknown response (no uuid, no error)
//	                finalBean.setSuccess(false);
//	                finalBean.setMessage("Unexpected response from server.");
//	                System.out.println("Unexpected response: " + responseBody);
//	            }
//
//	        } else {
//	            System.out.println("Invalid access token or UUID.");
//	            finalBean.setSuccess(false);
//	            finalBean.setMessage("Invalid access token or UUID.");
//	            jdbcTemplate.update(GeneralInvoiceQueryUtil.insertErrorLog,uuid, "", "", "", "Missing token or UUID", "Cancel Invoice");
//	        }
//
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	        finalBean.setSuccess(false);
//	        finalBean.setMessage("Exception occurred: " + e.getMessage());
//	        jdbcTemplate.update(GeneralInvoiceQueryUtil.insertErrorLog,uuid, "", "", "", e.getMessage(), "Cancel Invoice");
//	    }

	    return finalBean;
	}

	public GeneralInvoiceResultBean getDetailsServicecall(String submissionUid1, String uuid1, String invoiceNo, String accessToken) {
	    GeneralInvoiceResultBean bean = new GeneralInvoiceResultBean();
	    int statusCode = 0;

//	    try {
//	        if (submissionUid1 != null && !submissionUid1.isEmpty() && uuid1 != null && !uuid1.isEmpty()) {
//	            String url = "https://preprod-api.myinvois.hasil.gov.my/api/v1.0/documents/" + uuid1 + "/details";
//
//	            Client restClient = Client.create();
//	            WebResource webResource = restClient.resource(url);
//	            ClientResponse resp = webResource.accept("application/json")
//	                .header("Authorization", "Bearer " + accessToken).get(ClientResponse.class);
//
//	            statusCode = resp.getStatus();
//	            String responseEntity = IOUtils.toString(resp.getEntityInputStream(), "UTF-8");
//
//	            JSONObject responseBody = new JSONObject(responseEntity);
//
//	            String uuid = responseBody.optString("uuid");
//	            String submissionUid = responseBody.optString("submissionUid");
//	            String longId = responseBody.optString("longId");
//	            String typeName = responseBody.optString("typeName");
//	            String typeVersionName = responseBody.optString("typeVersionName");
//	            String issuerTin = responseBody.optString("issuerTin");
//	            String issuerName = responseBody.optString("issuerName");
//	            String receiverId = responseBody.optString("receiverId");
//	            String receiverName = responseBody.optString("receiverName");
//
//	            Timestamp dateTimeReceived = parseTimestamp(responseBody.optString("dateTimeReceived"));
//	            Timestamp dateTimeValidated = parseTimestamp(responseBody.optString("dateTimeValidated"));
//	            Timestamp cancelDateTime = parseTimestamp(responseBody.optString("cancelDateTime"));
//	            Timestamp rejectRequestDateTime = parseTimestamp(responseBody.optString("rejectRequestDateTime"));
//	            Timestamp dateTimeIssued = parseTimestamp(responseBody.optString("dateTimeIssued"));
//
//	            double totalExcludingTax = responseBody.optDouble("totalExcludingTax", 0.0);
//	            double totalDiscount = responseBody.optDouble("totalDiscount", 0.0);
//	            double totalNetAmount = responseBody.optDouble("totalNetAmount", 0.0);
//	            double totalPayableAmount = responseBody.optDouble("totalPayableAmount", 0.0);
//
//	            String status = responseBody.optString("status");
//	            String createdByUserId = responseBody.optString("createdByUserId");
//	            String documentStatusReason = responseBody.optString("documentStatusReason");
//	            String internalId = responseBody.optString("internalId");
//
//	            String validationStatus = "";
//	            if (responseBody.has("validationResults")) {
//	                JSONObject validationResults = responseBody.optJSONObject("validationResults");
//	                validationStatus = validationResults.optString("status");
//	            }
//	            
//				if (uuid != null && !uuid.isEmpty() && longId != null && !longId.isEmpty()) {
//
//					String formattedQRData = "https://preprod.myinvois.hasil.gov.my/" + uuid + "/share/" + longId;
//					String localDir = ConfigurationProps.eInvoiceFilesUploadPath; // e.g., "C:/.../QR"
//					String fileName = "invoice_qr_" + invoiceNo + ".png";
//
//					// Ensure directory exists
//					File dir = new File(localDir);
//					if (!dir.exists()) {
//						dir.mkdirs(); // Creates full directory path if needed
//					}
//
//					// Build full path using Path
//					Path qrPath = Paths.get(localDir, fileName);
//					String qrCodePath = qrPath.toString(); // If you need to store path as string
//					byte[] qrCodeBytes = null;
//
//					// Generate QR code and write to PNG file
//					try {
//						QRCodeWriter qrCodeWriter = new QRCodeWriter();
//						BitMatrix bitMatrix = qrCodeWriter.encode(formattedQRData, BarcodeFormat.QR_CODE, 300, 300);
//
//						// Ensure parent directory exists
//						Files.createDirectories(qrPath.getParent());
//
//						// Write the QR image to file
//						MatrixToImageWriter.writeToPath(bitMatrix, "PNG", qrPath);
//
//						// Optionally read file back into byte array
//						qrCodeBytes = Files.readAllBytes(qrPath);
//
//						System.out.println("QR code saved at: " + qrPath.toAbsolutePath());
//
//					} catch (WriterException | IOException e) {
//						e.printStackTrace();
//					}
//
//					// If you need to save a relative path for UI or DB:
//					String relativePath = "einvoicePath/" + fileName;
//
//					String insertSubmissionSQL = "INSERT INTO E_INVOICE_SUBMISSION ("
//							+ "uuid, submission_uid, long_id, type_name, type_version_name, issuer_tin, issuer_name, "
//							+ "receiver_id, receiver_name, date_time_received, date_time_validated, total_excluding_tax, "
//							+ "total_discount, total_net_amount, total_payable_amount, status, created_by_user_id, "
//							+ "document_status_reason, cancel_date_time, reject_request_date_time, invoice_no, date_time_issued, "
//							+ "validation_status, qr_code, qr_code_path,qr_code_file_name) "
//							+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
//
//					jdbcTemplate.update(insertSubmissionSQL, uuid, submissionUid, longId, typeName, typeVersionName,
//							issuerTin, issuerName, receiverId, receiverName, dateTimeReceived, dateTimeValidated,
//							totalExcludingTax, totalDiscount, totalNetAmount, totalPayableAmount, status,
//							createdByUserId, documentStatusReason, cancelDateTime, rejectRequestDateTime, internalId,
//							dateTimeIssued, validationStatus, qrCodeBytes, relativePath, fileName);
//
//					if (responseBody.has("validationResults")) {
//						JSONArray steps = responseBody.getJSONObject("validationResults")
//								.optJSONArray("validationSteps");
//						if (steps != null) {
//							String insertStepSQL = "INSERT INTO E_INVOICE_SUBMISSION_DETAILS (invoice_uuid, step_name, step_status) VALUES (?, ?, ?)";
//							for (int i = 0; i < steps.length(); i++) {
//								JSONObject step = steps.getJSONObject(i);
//								String stepName = step.optString("name");
//								String stepStatus = step.optString("status");
//								jdbcTemplate.update(insertStepSQL, uuid, stepName, stepStatus);
//							}
//						}
//					}
//
//					jdbcTemplate.update(GeneralInvoiceQueryUtil.insertExceptionTIN, invoiceNo, responseEntity,
//							statusCode, "Document Details Retrieval");
//
//				}else {
//					int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.insertExceptionDetails, invoiceNo,responseBody.toString(),"Invoice Submission Get Details Servicecall - LongId");
//				}
//	        }
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	        int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.insertExceptionDetails, invoiceNo,e.toString(),"Invoice Submission Get Details Servicecall");
//
//	    }

	    return bean;
	}



	private String formatDateTime(String iso) {
		try {
			if (iso == null || iso.isEmpty())
				return "-";
			DateTimeFormatter isoFormatter = DateTimeFormatter.ISO_DATE_TIME;
			LocalDateTime dateTime = LocalDateTime.parse(iso, isoFormatter);
			return dateTime.format(DateTimeFormatter.ofPattern("d/M/yyyy h:mm:ss a"));
		} catch (Exception e) {
			return "-";
		}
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
