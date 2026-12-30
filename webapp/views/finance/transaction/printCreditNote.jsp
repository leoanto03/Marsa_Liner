<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<html>
<head>

<style>
body {
	background-color: #FFFFFF;
	color: #333366;
	font-family: 'Times New Roman';
}

.form-horizontal {
	margin-right: -15px;
	margin-left: -15px;
}

.padding-20p {
	padding: 20px;
}

.padding-top-10 {
	padding-top: 10px;
}

.padding-left-5 {
	padding-left: 5px;
}

.padding-5p {
	padding: 5px;
}

.line-height-23p {
	line-height: 23px;
}

.padding-top-30 {
	padding-top: 30px;
}

.custom-color-1 .table-striped>thead>tr>th {
	color: #fff;
	border-bottom: 1px solid rgba(255, 255, 225, .15);
	border-left: 1px solid rgba(255, 255, 225, .15);
	border-top: 1px solid rgba(255, 255, 225, .15);
	background: #42a5f5 !important;
}

.width_auto {
	width: auto;
}

.width_10px {
	width: 10px;
}

.width_05 {
	width: 0.50%;
}

.width_1 {
	width: 1%;
}

.width_2 {
	width: 2%;
}

.width_3 {
	width: 3%;
}

.width_4 {
	width: 4%;
}

.width_5 {
	width: 5%;
}

.width_6 {
	width: 6%;
}

.width_7 {
	width: 7%;
}

.width_8 {
	width: 8%;
}

.width_9 {
	width: 9%;
}

.width_10 {
	width: 10%;
}

.width_11 {
	width: 11%;
}

.width_12 {
	width: 12%;
}

.width_13 {
	width: 13%;
}

.width_14 {
	width: 14%;
}

.width_15 {
	width: 15%;
}

.width_16 {
	width: 16%;
}

.width_17 {
	width: 17%;
}

.width_18 {
	width: 18%;
}

.width_19 {
	width: 19%;
}

.width_20 {
	width: 20%;
}

.width_21 {
	width: 21%;
}

.width_22 {
	width: 22%;
}

.width_23 {
	width: 23%;
}

.width_24 {
	width: 24%;
}

.width_25 {
	width: 25%;
}

.width_26 {
	width: 26%;
}

.width_27 {
	width: 27%;
}

.width_28 {
	width: 28%;
}

.width_29 {
	width: 29%;
}

.width_30 {
	width: 30%;
}

.width_31 {
	width: 31%;
}

.width_32 {
	width: 32%;
}

.width_33 {
	width: 33%;
}

.width_34 {
	width: 34%;
}

.width_35 {
	width: 35%;
}

.width_36 {
	width: 36%;
}

.width_37 {
	width: 37%;
}

.width_38 {
	width: 38%;
}

.width_39 {
	width: 39%;
}

.width_40 {
	width: 40%;
}

.width_41 {
	width: 41%;
}

.width_42 {
	width: 42%;
}

.width_43 {
	width: 43%;
}

.width_44 {
	width: 44%;
}

.width_45 {
	width: 45%;
}

.width_46 {
	width: 46%;
}

.width_47 {
	width: 47%;
}

.width_48 {
	width: 48%;
}

.width_49 {
	width: 49%;
}

.width_50 {
	width: 50%;
}

.width_51 {
	width: 51%;
}

.width_52 {
	width: 52%;
}

.width_53 {
	width: 53%;
}

.width_54 {
	width: 54%;
}

.width_55 {
	width: 55%;
}

.width_56 {
	width: 56%;
}

.width_57 {
	width: 57%;
}

.width_58 {
	width: 58%;
}

.width_59 {
	width: 59%;
}

.width_60 {
	width: 60%;
}

.width_61 {
	width: 61%;
}

.width_62 {
	width: 62%;
}

.width_63 {
	width: 63%;
}

.width_64 {
	width: 64%;
}

.width_65 {
	width: 65%;
}

.width_66 {
	width: 66%;
}

.width_67 {
	width: 67%;
}

.width_68 {
	width: 68%;
}

.width_69 {
	width: 69%;
}

.width_70 {
	width: 70%;
}

.width_71 {
	width: 71%;
}

.width_72 {
	width: 72%;
}

.width_73 {
	width: 73%;
}

.width_74 {
	width: 74%;
}

.width_75 {
	width: 75%;
}

.width_76 {
	width: 76%;
}

.width_77 {
	width: 77%;
}

.width_78 {
	width: 78%;
}

.width_79 {
	width: 79%;
}

.width_80 {
	width: 80%;
}

.width_81 {
	width: 81%;
}

.width_82 {
	width: 82%;
}

.width_83 {
	width: 83%;
}

.width_84 {
	width: 84%;
}

.width_85 {
	width: 85%;
}

.width_100 {
	width: 100%;
}

.footer {
	width: 100%;
	position: fixed;
	bottom: 0px;
}

.footer-text {
	font-family: Arial, Helvetica, sans-serif;
	font-size: 8pt;
	font-style: normal;
	font-weight: normal;
	color: #000000;
	text-decoration: none;
}

.header-bg {
	background-color: #42a5f5;
	color: #fff;
	font-weight: bold;
	font-family: sans-serif;
}

.text-wrap {
	white-space: -moz-pre-wrap; /* Firefox */
	white-space: -o-pre-wrap; /* Opera */
	white-space: pre-wrap; /* Chrome */
	word-wrap: break-word; /* IE */
}

.blprint {
	vertical-align: top;
	font-family: verdana;
	font-size: 11px;
	font-weight: bold;
}

.bold {
	font-family: Arial, Helvetica, sans-serif;
	font-size: 11px;
	font-style: normal;
	font-weight: bold;
	color: #000000;
	text-decoration: none;
	padding-left: 6px;
}

.company-for-seal {
	font-size: 14px;
	font-weight: bold;
	padding-top: 25px;
	text-align: center;
}

.normal {
	font-family: Arial, Helvetica, sans-serif;
	font-size: 11px;
	font-style: normal;
	font-weight: normal;
	color: #000000;
	text-decoration: none
}

.description, .description td {
	border-bottom: 1pt solid #fff;
	border-top: 1pt solid #fff;
}

.description1, .description1 td {
	border-bottom: 0px solid #fff;
}

@page {
	size: A4 portrait; /* auto is the initial value */
	margin: 2mm; /* this affects the margin in the printer settings */
}
</style>
<link rel="stylesheet" href="../../css/jquery.signaturepad.css">

<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/1.5.1/jquery.min.js"></script>
</head>
<body>
	<c:set var="object1" value="${creditNodeList}" />
	<c:set var="object2" value="${companyList}" />
	<c:set var="object3" value="${invoiceDeail}" />
	<c:set var="object4" value="${digitalSignList}" />
	<c:set var="locationName" scope="session" value="DUBAI" />
	<c:set var="locationName1" scope="session" value="SINGAPORE" />
	<c:set var="locationName2" scope="session" value="AMERICA" />
	<c:set var="locationName3" scope="session" value="MUMBAI" />
	<table align=center border=0 cellPadding=0 cellSpacing=0 width="95%">
		<tr>
			<td><br>
				<table border="0" width="100%" cellpadding="0" cellspacing="0"
					bgcolor="FFFFFF" bordercolor="#cccccc" align=center>
					<tr>
						<td><c:if test="${locationName == object2.locationName}">
								<img src="/MARSALINER/img/marsalogo.png">
							</c:if> <c:if test="${locationName1 == object2.locationName}">
								<img src="/MARSALINER/img/marsalogo.png">
							</c:if> <c:if test="${locationName2 == object2.locationName}">
								<img src="/MARSALINER/img/America_logo.jpg">
							</c:if> <c:if test="${locationName3 == object2.locationName}">
							</c:if></td>
					</tr>
				</table> <c:if test="${object1.creditNoteCode.contains('SICN')}">
					<span class=normal><b>GST Reg. No.: </b></span>
				</c:if>
				<TABLE align=center border=0 cellPadding=0 cellSpacing=0
					width="100%">
					<tr>
						<td>&nbsp;</td>
					</tr>


					<c:if
						test="${'Y' == object1.vatTax && !object1.creditNoteCode.contains('SICN')}">
						<tr>
							<td><span class=normal><b>VAT Reg. No.: :
										TRN100441908900003 </b></span></td>
						</tr>
					</c:if>
					<br>


					<td><font face="arial" size="4" align="center"><b>CREDIT
								NOTE   </b></font></td>
					<tr>
						<td>&nbsp;</td>
					</tr>
					<tr>
						<td width="50%" valign="top">
							<table border="1" cellpadding="2" cellspacing="0" width="100%"
								style="min-height:150px;">
								<tr>
									<td valign="top"><span class="normal"> <b>
												${object2.payerName}<br> ${object2.address1}<br>
												${object2.address2}<br> Fax No : ${object2.faxno}<br>
												Tel No : ${object2.officeTelephone}<br> VAT No :
												${object2.vatno}<br>
										</b>
									</span></td>
								</tr>
							</table>
						</td>

						<td width="2%">&nbsp;</td>

						<td width="50%" valign="top">
							<table border="1" cellpadding="2" cellspacing="0" width="100%"
								style="min-height:150px;">
								<tr>
									<td valign="top"><span class="normal"> <b>
												Credit Note Number: ${object1.creditNoteCode}<br> Date
												: ${object1.creditNoteDate}<br> Invoice No :
												${object1.invoiceNo}<br>
											<br> Draft CN Created Dt :
												${object1.user_draft_selection_dt}<br>
											<br> CN Approved Dt: ${object1.approvedate}<br> <c:if
													test="${object1.invoiceNo.contains('GIN')}">
                                Local Invoice No : ${object1.sinseqinvoiceNo}<br>
												</c:if> <c:if test="${object1.creditNoteCode.contains('DCN')}">
                                Voyage : ${object3.voyage}<br>
                                Vessel : ${object3.vesselName}<br>
												</c:if> <c:if test="${object1.produuid != null}">
                                UUID : ${object1.produuid}<br>
													<br>
												</c:if>
										</b>
									</span> <c:if test="${object1.produuid != null}">
											<div style="text-align: center; margin-top: 10px;">
												<img src="/MARSALINER/${object1.qrcodepath}" width="120"
													height="120" alt="QR Code">
											</div>
										</c:if></td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td colspan="3">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="3"><c:if test="${'Y'== object1.vatTax}">
								<table align=left border=1 cellPadding=2 cellSpacing=0
									width="100%"
									style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">
									<tr class="description1">
										<TD width=25% height=10 valign=top align="center"
											style="border-right: 0pt;"><span class=normal><b>Description
													of Charges</b></span></td>
										<c:if test="${'C0029'!= object1.companyCode}">
											<TD align=center width=15% height=10 align="center"
												valign=top style="border-right: 0pt;"><span
												class=normal><b> VAT ( % )</b></span></td>
										</c:if>
										<c:if test="${'C0029'== object1.companyCode}">
											<TD align=center width=15% height=10 align="center"
												valign=top style="border-right: 0pt;"><span
												class=normal><b> SST ( % )</b></span></td>
										</c:if>
										<c:if test="${'C0029'!= object1.companyCode}">
											<TD align=center width=15% height=10 align="center"
												valign=top style="border-right: 0pt;"><span
												class=normal><b>VAT Amt(USD)</b></span></td>
										</c:if>

										<c:if test="${'C0029'== object1.companyCode}">
											<TD align=center width=15% height=10 align="center"
												valign=top style="border-right: 0pt;"><span
												class=normal><b>SST Amt(USD)</b></span></td>
										</c:if>

										<c:if test="${'C0029'!= object1.companyCode}">
											<TD align=center width=15% height=10 align="center"
												valign=top style="border-right: 0pt;"><span
												class=normal><b>VAT Amt (${object1.currencyCode})</b></span></td>
										</c:if>

										<c:if test="${'C0029'== object1.companyCode}">
											<TD align=center width=15% height=10 align="center"
												valign=top style="border-right: 0pt;"><span
												class=normal><b>SST Amt (${object1.currencyCode})</b></span></td>
										</c:if>

										<TD align=center width=15% height=10 align="center" valign=top
											style="border-right: 0pt;"><span class=normal><b>Amount
													(AED)</b></span></td>
										<c:if test="${ object1.currencyCode !='USD' }">
											<TD align=center width=15% height=10 align="center"
												valign=top style="border-right: 0pt;"><span
												class=normal><b>TC Amount
														(${object1.currencyCode})</b></span></td>
										</c:if>
										<TD align=center width=15% height=10 align="center" valign=top><span
											class=normal><b>BC Amount
													(${object1.companyCurrency}) </b></span></td>
									</tr>
									<tr>
										<td align=left width=25% height=10 valign=top colspan="3"
											style="border-right: 0pt;"><span class=normal><b>
													Subject: ${object1.narration} </b></span></td>

										<!-- 										<td width=15% height=10 align="right" valign=top -->
										<!-- 											style="border-right: 0pt; border-left: 0pt;"><span -->
										<!-- 											class=normal><b> </b></span></td> -->
										<td width=15% height=10 align="right" valign=top
											style="border-left: 0pt;"><span class=normal><b>
											</b></span></td>
										<td width=15% height=10 align="right" valign=top
											style="border-right: 0pt; border-left: 0pt;"><span
											class=normal><b> </b></span></td>
										<c:if test="${ object1.currencyCode !='USD' }">
											<td width=15% height=10 align="right" valign=top
												style="border-left: 0pt;"><span class=normal><b>
												</b></span></td>
										</c:if>
										<td width=15% height=10 align="right" valign=top
											style="border-left: 0pt;"><span class=normal><b>
											</b></span></td>
										<!-- <td width=15% height=10 align="right" valign=top
											style="border-right: 0pt; border-left: 0pt;"><span
											class=normal><b> </b></span></td> -->

									</tr>
									<c:forEach var="ob" items="${creditNodeList.credittables}">
										<%-- <c:if test="${ ob.tcamount > 0 }"> --%>
										<tr class="description">
											<td width=15% align=left valign=top
												style="border-right: 0pt;"><span class=normal> <b><c:out
															value="${ob.accountHeadName}" /></b><br> <b><c:out
															value="${ob.narration}" /></b>
											</span><br> <c:choose>
													<c:when test="${empty ob.vesselCode}">
														<font face="arial" size="2"></font>
													</c:when>
													<c:otherwise>
														<font face="arial" size="2"> <b>Vessel:</b>
															${ob.vesselCode} - ${ob.vesselName}
														</font>
														<br>
													</c:otherwise>
												</c:choose> <c:choose>
													<c:when test="${empty ob.voyageCode}">
														<font face="arial" size="2"></font>
													</c:when>
													<c:otherwise>
														<font face="arial" size="2"> <b>Voyage:</b>
															${ob.voyageCode}
														</font>
														<br>
													</c:otherwise>
												</c:choose> <c:choose>
													<c:when test="${empty ob.sectorCode}">
														<font face="arial" size="2"></font>
													</c:when>
													<c:otherwise>
														<font face="arial" size="2"> <b>Service:</b>
															${ob.sectorCode} - ${ob.sectorName}
														</font>
													</c:otherwise>
												</c:choose></td>



											<td width="15%" align="left" valign=top
												style="border-right: 0pt;"><span class=normal> <c:out
														value="${ob.vatCode}" />
											</span></td>
											<td width="15%" align="right" valign=top
												style="border-right: 0pt;"><span class=normal> <c:out
														value="${ob.vatUsd}" />
											</span></td>
											<td width="15%" align="right" valign=top
												style="border-right: 0pt;"><span class=normal> <c:out
														value="${ob.vatAed}" />
											</span></td>
											<c:if test="${object1.creditNoteCode.contains('SICN')}">

												<td width="15%" align="right" valign=top
													style="border-right: 0pt;"><span class=normal>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2" value="${ob.localAmount}" />
												</span></td>
												<c:if test="${ object1.currencyCode !='USD' }">
													<td width="15%" align="right" valign=top
														style="border-right: 0pt;"><span class=normal>
															<fmt:formatNumber type="number" minFractionDigits="2"
																maxFractionDigits="2" value="${ob.tcamount}" />
													</span></td>
												</c:if>
												<td width="15%" align="right" valign=top><span
													class=normal> <fmt:formatNumber type="number"
															minFractionDigits="2" maxFractionDigits="2"
															value="${ob.bcamount}" />
												</span></td>
											</c:if>

											<c:if test="${!object1.creditNoteCode.contains('SICN')}">
												<td width="15%" align="right" valign=top
													style="border-right: 0pt;"><span class=normal>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2" value="${ob.localAmount}" />
												</span></td>
												<c:if test="${ object1.currencyCode !='USD' }">
													<td width="15%" align="right" valign=top
														style="border-right: 0pt;"><span class=normal><fmt:formatNumber
																type="number" minFractionDigits="2"
																maxFractionDigits="2"
																value="
													${ob.tcamount}" /></span></td>
												</c:if>
												<td width="15%" align="right" valign=top><span
													class=normal> <fmt:formatNumber type="number"
															minFractionDigits="2" maxFractionDigits="2"
															value="${ob.bcamount}" /></span></td>
											</c:if>

										</tr>
										<%-- </c:if> --%>
									</c:forEach>
									<tr class="description">
										<td width="25%" align="left" valign=top height="250"
											style="border-right: 0pt;"><span class="normal">&nbsp;</span></td>
										<td width="15%" align="left" valign=top height="250"
											style="border-right: 0pt;"><span class="normal">&nbsp;</span></td>
										<td width="15%" align="left" valign=top height="250"
											style="border-right: 0pt;"><span class="normal">&nbsp;</span></td>

										<td width="15%" align="left" valign=top height="250"
											style="border-right: 0pt;"><span class="normal">&nbsp;</span></td>
										<td width="15%" align="left" valign=top height="250"
											style="border-right: 0pt;"><span class="normal">&nbsp;</span></td>
										<c:if test="${ object1.currencyCode !='USD' }">
											<td width="15%" align="left" valign=top height="250"
												style="border-right: 0pt;"><span class="normal">&nbsp;</span></td>
										</c:if>
										<td width="15%" align="left" valign=top height="250"
											style="border-right: 0pt;"><span class="normal">&nbsp;</span></td>

										<td width="15%" align="left" valign=top height="250"
											style="border-right: 0pt;"><span class="normal">&nbsp;</span></td>

									</tr>
									<tr>
										<td align="left" width="25%" height="10" valign="top"
											colspan="2" style="border-right: 0pt;"><span
											class=normal><b> Exchange Rate: ${object1.exgRate}
													&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Total </b></span></td>
										<!-- <td width="15%" height="10" align="right" valign="top"
											style="border-right: 0pt;"><span class=normal><b>
											</b></span></td> -->

										<td width="15%" height="10" align="right" valign="top"
											style="border-right: 0pt;"><span class=normal><b>
													<fmt:formatNumber type="number" minFractionDigits="2"
														maxFractionDigits="2" value="${object1.totalvatUsd}" />
											</b></span></td>


										<td width="15%" height="10" align="right" valign="top"
											style="border-right: 0pt;"><span class=normal><b><fmt:formatNumber
														type="number" minFractionDigits="2" maxFractionDigits="2"
														value="${object1.totalvatAed}" /> </b></span></td>

										<c:if test="${object1.creditNoteCode.contains('SICN')}">
											<td width="15%" height="10" align="right" valign="top"
												style="border-right: 0pt;"><span class=normal><b>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2" value="${object1.totalLocalAmount}" />
												</b></span></td>
											<td width="15%" height="10" align="right" valign="top"
												style="border-right: 0pt;"><span class=normal><b>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2" value="${object1.totalbc}" />
												</b></span></td>
											<td width="15%" height="10" align="right" valign="top"><span
												class=normal><b> <fmt:formatNumber type="number"
															minFractionDigits="2" maxFractionDigits="2"
															value="${object1.totaltc}" />
												</b></span></td>

										</c:if>

										<c:if test="${!object1.creditNoteCode.contains('SICN')}">
											<td width="15%" height="10" align="right" valign="top"
												style="border-right: 0pt;"><span class=normal><b>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2" value="${object1.totalLocalAmount}" />
												</b></span></td>
											<c:if test="${ object1.currencyCode !='USD' }">
												<td width="15%" height="10" align="right" valign="top"
													style="border-right: 0pt;"><span class=normal><b>
															<fmt:formatNumber type="number" minFractionDigits="2"
																maxFractionDigits="2" value="${object1.totalbc}" />
													</b></span></td>
											</c:if>
											<td width="15%" height="10" align="right" valign="top"><span
												class=normal><b><fmt:formatNumber type="number"
															minFractionDigits="2" maxFractionDigits="2"
															value="${object1.totaltc}" /></b></span></td>

										</c:if>

									</tr>


									<tr height=10>
										<c:if test="${'C0029'== object1.companyCode}">
											<td class="width_48" align=left valign=top
												style="border-bottom-width: 1px; border-left-width: 1px; border-top-width: 0px; border-right-width: 0px;"><span
												class=normal><b>Total SST</b></span></td>
										</c:if>
										<c:if test="${'C0029'!= object1.companyCode}">
											<td class="width_48" align=left valign=top
												style="border-bottom-width: 1px; border-left-width: 1px; border-top-width: 0px; border-right-width: 0px;"><span
												class=normal><b>Total VAT</b></span></td>
										</c:if>
										<td class="width_12" align=left class="width_12" valign=top
											style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
											class=normal></span></td>

										<td class="width_8" class="width_8" align=right valign=top
											style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
											class=normal></span></td>
										<td class="width_8" class="width_8" align=right valign=top
											style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 1px;"><span
											class=normal></span></td>
										<td class="width_8" class="width_8" align=right valign=top
											style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 1px;"><span
											class=normal></span></td>
										<c:if test="${ object1.currencyCode !='USD' }">
											<td class="width_12" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
												class=normal><b> <fmt:formatNumber type="number"
															minFractionDigits="2" maxFractionDigits="2"
															value="${object1.totalvatAed}" /> <%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" /> --%>
												</b></span></td>
										</c:if>
										<td class="width_12" align=right valign=top
											style="border-bottom-width: 1px; border-left-width: 1px; border-top-width: 0px; border-right-width: 1px;"><span
											class=normal><b> <fmt:formatNumber type="number"
														minFractionDigits="2" maxFractionDigits="2"
														value="${object1.totalvatUsd}" /> <%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" /> --%>
											</b></span></td>
									</tr>





									<tr height=10>
										<td class="width_48" align=left class="width_48" valign=top
											style="border-top-width: 0px; border-right-width: 0px;"><span
											class=normal><b>Total Amount </b></span></td>

										<td class="width_12" align=left class="width_12" valign=top
											style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
											class=normal></span></td>

										<td class="width_8" class="width_8" align=right valign=top
											style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
											class=normal></span></td>
										<td class="width_8" class="width_8" align=right valign=top
											style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 1px;"><span
											class=normal></span></td>

										<td class="width_12" class="width_12" align=right valign=top
											style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
											class=normal><b> <%-- ${object1.strTotalUSD + ((object1.strTotalUSD * 6)/100)} --%>
													<fmt:formatNumber type="number" minFractionDigits="2"
														maxFractionDigits="2" value="${object1.totalLocalAmount}" />
													<%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
											 ${totalBC} --%>
											</b></span></td>
										<c:if test="${ object1.currencyCode !='USD' }">
											<td class="width_12" class="width_12" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
												class=normal><b> <%-- ${object1.strTotalUSD + ((object1.strTotalUSD * 6)/100)} --%>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2" value="${object1.totalBCamt}" /> <%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
											 ${totalBC} --%>
												</b></span></td>
										</c:if>
										<td class="width_12" align=right class="width_12" align=right
											valign=top
											style="border-bottom-width: 1px; border-left-width: 1px; border-top-width: 0px; border-right-width: 1px;"><span
											class=normal><b> <%-- ${object1.strTotalAED + ((object1.strTotalAED * 6)/100)} --%>
													<fmt:formatNumber type="number" minFractionDigits="2"
														maxFractionDigits="2" value="${object1.totalTCamt}" /> <%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
											 ${totalTC} --%>
											</b></span></td>
									</tr>





								</table>
							</c:if> <c:if test="${'Y'!= object1.vatTax}">
								<table align=left border=1 cellPadding=2 cellSpacing=0
									width="100%"
									style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">
									<tr class="description1">
										<TD width=70% height=10 valign=top align="center"
											style="border-right: 0pt;"><span class=normal><b>Description
													of Charges</b></span></td>
										<TD align=center width=15% height=10 align="center" valign=top
											style="border-right: 0pt;"><span class=normal><b>Amount (AED)
													</b></span></td>
										<TD align=center width=15% height=10 align="center" valign=top><span
											class=normal><b>Amount
													(${object1.companyCurrency}) </b></span></td>
									</tr>
									<tr>
										<td align=left width=70% height=10 valign=top
											style="border-right: 0pt;"><span class=normal><b>
													Subject: ${object1.narration} </b></span></td>

										<td width=15% height=10 align="right" valign=top
											style="border-right: 0pt; border-left: 0pt;"><span
											class=normal><b> </b></span></td>
										<c:if test="${ object1.currencyCode !='USD' }">
											<td width=15% height=10 align="right" valign=top
												style="border-left: 0pt;"><span class=normal><b>
												</b></span></td>
										</c:if>
										<td width=15% height=10 align="right" valign=top
											style="border-left: 0pt;"><span class=normal><b>
											</b></span></td>
									</tr>
									<c:forEach var="ob" items="${creditNodeList.credittables}">
										<%-- <c:if test="${ ob.tcamount > 0 }"> --%>
										<tr class="description">
											<td width=15% align=left valign=top
												style="border-right: 0pt;"><span class=normal> <b><c:out
															value="${ob.accountHeadName}" /></b><br> <b><c:out
															value="${ob.narration}" /></b>
											</span><br> <c:choose>
													<c:when test="${empty ob.vesselCode}">
														<font face="arial" size="2"></font>
													</c:when>
													<c:otherwise>
														<font face="arial" size="2"> <b>Vessel:</b>
															${ob.vesselCode} - ${ob.vesselName}
														</font>
														<br>
													</c:otherwise>
												</c:choose> <c:choose>
													<c:when test="${empty ob.voyageCode}">
														<font face="arial" size="2"></font>
													</c:when>
													<c:otherwise>
														<font face="arial" size="2"> <b>Voyage:</b>
															${ob.voyageCode}
														</font>
														<br>
													</c:otherwise>
												</c:choose> <c:choose>
													<c:when test="${empty ob.sectorCode}">
														<font face="arial" size="2"></font>
													</c:when>
													<c:otherwise>
														<font face="arial" size="2"> <b>Service:</b>
															${ob.sectorCode} - ${ob.sectorName}
														</font>
													</c:otherwise>
												</c:choose></td>
											<c:if test="${ object1.currencyCode =='USD' }">
												<td width="15%" align="right" valign=top
													style="border-right: 0pt;"><c:out
														value="${ob.localAmount}" /></td>
											</c:if>
											<td width="15%" align="right" valign=top><c:out
													value="${ob.bcamount}" /></td>
										</tr>
										<%-- </c:if> --%>
									</c:forEach>
									<tr class="description">
										<td class="width_70 normal" height="250" align="left"
											valign="top" style="border-right: 0pt;"><span
											class="normal">&nbsp;</span></td>
										<td class="width_15 normal" height="250" align="left"
											valign="top" style="border-right: 0pt;"><span
											class="normal">&nbsp;</span></td>
										<td class="width_15 normal" height="250" align="left"
											valign="top"><span class="normal">&nbsp;</span></td>
									</tr>
									<tr>
										<td align="left" width="70%" height="10" valign="top"
											style="border-right: 0pt;"><span class=normal><b>
													Exchange Rate: ${object1.exgRate}
													&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Total </b></span></td>
										 <td width="15%" height="10" align="right" valign="top"
											style="border-right: 0pt;"><span class=normal>
											<b><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalLocalAmount}" /></b></span></td>
										<c:if test="${ object1.currencyCode !='USD' }">
											<td width="15%" height="10" align="right" valign="top"
												style="border-right: 0pt;"><span class=normal><b>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2" value="${object1.totalbc}" />
												</b></span></td>
										</c:if>
										<td width="15%" height="10" align="right" valign="top"><span
											class=normal><b><fmt:formatNumber type="number"
														minFractionDigits="2" maxFractionDigits="2"
														value="${object1.totaltc}" /></b></span></td>
									</tr>
								</table>
							</c:if></td>
					</tr>
				</table></td>
		</tr>
		<tr>
			<td align=left><span class=normal><b>E &amp;O.E.</b> <br>
					<c:out value="${object1.localamountWords}" /><br> <c:if
						test="${ object1.currencyCode !='USD' }">
						<c:out value="${object1.bcamountWords}" />
						<br>
					</c:if> <c:out value="${object1.tcamountWords}" /> </span></td>
		</tr>


		<table border=0 cellPadding=2 cellSpacing=0 class="width_100">
			<c:choose>
				<c:when test="${object2.locationName =='SINGAPORE'}">
					<tr>
						<td>
							<table align="right" class="width_100" border=0 cellspacing=0
								cellpadding=0>
								<tr>
									<td class="bold text_right" style="float: right;">FOR
										MARSALINER SHIPPING PTE LTD</td>
								</tr>
								<tr>
									<td class="bold text_right padding-top-30"
										style="float: right;">${object1.createdUser}</td>
								</tr>
							</table>
						</td>
					</tr>
				</c:when>
				<c:otherwise>
					<tr>
						<td>
							<table align="right" class="width_100" border=0 cellspacing=0
								cellpadding=0>
								<tr>
									<td class="bold text_right">&nbsp; &nbsp;
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;


										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<b>FOR
											MARSALINER OCEAN SHIPPING LLC</b>
									</td>
								</tr>



								<tr>
									<td align="left" class="tablespace"><span class="normal"><br>
											<font style="font-style: italic;"><b>Note:<br>
													IN CASE OF ANY DISCREPANCIES , PLEASE NOTIFY WITHIN 10 DAYS
													FROM THE DATE OF RECEIPT
											</b>&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
												&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<b>${object1.createdUser}</b></font>
									</span></td>
								</tr>
							</table>
						</td>
					</tr>
				</c:otherwise>
			</c:choose>
		</table>
		</td>
		</tr>
	</table>
	</td>
	</tr>
	</table>
	</td>
	</tr>











	<tr>
		<td><span class="normal"><br> <b><u>BANK
						DETAILS</u></b></span></td>
	</tr>

	<tr>
		<td class="padding-top-10" valign="top">

			<table border=0 cellPadding=0 cellSpacing=0 class="width_100"
				style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">
				<tr>
					<td>
						<table align=left border=1 cellPadding=0 cellSpacing=0
							class="width_100" height=100%
							style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">

							<br>




							<c:choose>





								<c:when test="${object1.currencyCode =='EUR'}">
								</c:when>

								<c:when test="${object2.locationName ==  'INDIA'}">


									<tr>
										<th class="normal" width="50%"><b>Beneficiary Name</b></th>
										<th class="normal" width="50%" colspan="2"><b></b></th>
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;Bank Name</td>
										<td class="normal" height="10">&nbsp;&nbsp;</td>
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;Swift Code</td>
										<td class="normal" height="10">&nbsp;&nbsp;</td>
									</tr>
									<tr>
										<td class="normal" bgcolor="grey">&nbsp;&nbsp;For USD
											Remittance:</td>
										<td></td>
										<!--     													<td></td> -->
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;USD Account Number</td>
										<td class="normal" height="10">&nbsp;&nbsp;</td>
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;IBAN Number (USD A/c)</td>
										<td class="normal" height="10">&nbsp;&nbsp;</td>
									</tr>
									<tr>
										<td class="normal" bgcolor="grey">&nbsp;&nbsp;For AED
											Remittance:</td>
										<td></td>
										<!--     													<td></td> -->
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;AED Account Number</td>
										<td class="normal" height="10">&nbsp;&nbsp;</td>
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;IBAN Number (AED A/c)</td>
										<td class="normal" height="10">&nbsp;&nbsp;</td>
									</tr>

								</c:when>

								<c:when test="${object2.locationName ==  'SRILANKA'}">


									<tr>
										<th class="normal" width="50%"><b>Beneficiary Name</b></th>
										<th class="normal" width="50%" colspan="1"><b></b></th>
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;Bank Name</td>
										<td class="normal" height="10">&nbsp;&nbsp;</td>
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;Swift Code</td>
										<td class="normal" height="10">&nbsp;&nbsp;</td>
									</tr>
									<tr>
										<td class="normal" bgcolor="grey">&nbsp;&nbsp;For USD
											Remittance:</td>
										<td></td>
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;USD Account Number</td>
										<td class="normal" height="10">&nbsp;&nbsp;</td>
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;IBAN Number (USD A/c)</td>
										<td class="normal" height="10">&nbsp;&nbsp;</td>
									</tr>
									<tr>
										<td class="normal" bgcolor="grey">&nbsp;&nbsp;For AED
											Remittance:</td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;AED Account Number</td>
										<td class="normal" height="10">&nbsp;&nbsp;</td>
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;IBAN Number (AED A/c)</td>
										<td class="normal" height="10">&nbsp;&nbsp;</td>
									</tr>

								</c:when>


								<c:when test="${object2.locationName== 'DUBAI'}">

									<tr>
										<th class="normal" width="30%"><b>Beneficiary Name</b></th>
										<th class="normal" width="70%" colspan="3"><b>MARSALINER
												OCEAN SHIPPING LLC</b></th>
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;Bank Name</td>
										<td class="normal" height="10">&nbsp;&nbsp;EMIRATES NBD</td>
										
									</tr>

									<tr>
										<td class="normal">&nbsp;&nbsp;Branch Name</td>
										<td class="normal" height="10">&nbsp;&nbsp;JUMEIRAH LAKE
											TOWERS BRANCH, DUBAI, UAE</td>
										
									</tr>
									<tr>

										<td class="normal">&nbsp;&nbsp;Swift Code</td>
										<td class="normal" height="10">&nbsp;&nbsp;EBILAEAD</td>
										
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;Beneficiary Address</td>
										<td class="normal" height="10">&nbsp;&nbsp;Office 1810
											Citadel Tower, Business Bay, Dubai, UAE</td>
										
									</tr>

									<tr>
										<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b> For
												USD Remittance</b></td>
										<td class="normal">&nbsp;&nbsp;<b></b></td>
										

									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;Account Number USD</td>
										<td class="normal" height="10">&nbsp;&nbsp;1025810767502</td>
										
									</tr>

									<tr>
										<td class="normal">&nbsp;&nbsp;IBAN Number USD</td>
										<td class="normal" height="10">&nbsp;&nbsp;AE32 0260 0010
											2581 0767 502</td>
										
									</tr>


									<tr>
										<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For
												AED Remittance</b></td>
										<td class="normal">&nbsp;&nbsp;</td>
										
									</tr>
									<tr>
										<td class="normal">&nbsp;&nbsp;Account Number AED</td>
										<td class="normal" height="10">&nbsp;&nbsp;1015810767501</td>
										
									</tr>

									<tr>
										<td class="normal">&nbsp;&nbsp;IBAN Number AED</td>
										<td class="normal" height="10">&nbsp;&nbsp;AE24 0260 0010
											1581 0767 501</td>
										
									</tr>
								</c:when>



								<c:when test="${object2.locationName =='SINGAPORE'}">
								</c:when>



							</c:choose>

						</table>
				<TR>
					<TABLE width="100%">
						<tr>
							<td>&nbsp;</td>
							<td>
								<TABLE align=left width=100%>
									<tr>

										<td>${object4.displaySignName}</td>
										<td>
											<div class="sigPad signed">
												<div class="sigWrapper">
													<div class="signed"></div>
													<canvas class="pad" width="400" height="55"></canvas>
												</div>
											</div>
										</td>
									</tr>
								</TABLE>
							</td>
						</tr>

					</TABLE>
				</TR>

			</TABLE> <script src="../../js/vendor/signaturepad/jquery.signaturepad.js"></script>
			<script src="../../js/vendor/signaturepad/json2.min.js"></script> <script>
        $(document).ready(function() {
            var approvedSign = [];
            var status = $
            {
                digitalSignList.status
            }
            ;
            var approvedSign = [];
            approvedSign = $
            {
                digitalSignList.approvedSign
            }
            ;
            if (approvedSign.length > 0) {
                $('.sigPad').signaturePad({
                    displayOnly : true
                }).regenerate(approvedSign);

            }

        });
    </script>
</body>
</html>