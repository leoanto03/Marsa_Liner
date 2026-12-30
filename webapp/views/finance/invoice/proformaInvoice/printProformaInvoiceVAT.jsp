<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<html>
<head>
<style>
.description, .description td {
	border-bottom: 1pt solid #fff;
	border-top: 1pt solid #fff;
}

.description1, .description1 td {
	border-bottom: 0px solid #fff;
}
/*  tr,td {
}
 */
.blterms {
	font-family: Bookman OLD style;
	font-size: 5px;
	font-weight: bold;
	font: normal;
	font-style: normal;
	text-align: justify;
	width: 30%;
}

.note_hdr {
	font-style: italic;
	font-weight: bold;
	font-size: 12px;
	font-family: arial;
}

.gridheadercell {
	color: #000000;
	background: #ffe6a2;
	text-align: center;
	FONT-FAMILY: Arial;
	FONT-SIZE: 8pt;
	padding: 2px;
	font-weight: bold;
}

.blprint {
	vertical-align: top;
	font-family: verdana;
	font-size: 11px;
	font-weight: bold;
}

.blprint1 {
	font-family: verdana;
	font-size: 10px;
	line-height: 1.5;
	text-align: justify;
}

.text_center {
	text-align: center
}

.text_right {
	text-align: right
}

.text_left {
	text-align: left
}

.width_100 {
	width: 100%;
}

.width_90 {
	width: 90%;
}

.width_95 {
	width: 95%;
}

.width_70 {
	width: 70%;
}

.width_50 {
	width: 50%;
}

.width_40 {
	width: 40%;
}

.width_30 {
	width: 30%;
}

.width_25 {
	width: 25%;
}

.width_15 {
	width: 15%;
}

.width_8 {
	width: 8%;
}

.width_12 {
	width: 12%;
}

.width_48 {
	width: 48%;
}

.width_10 {
	width: 10%;
}

.width_44 {
	width: 44%;
}

.text_decoration {
	text-decoration: underline
}

.tablespace {
	padding-left: 5px;
}

.tablespace1 {
	padding-top: 5px;
	padding-bottom: 5px;
}

.tablespace2 {
	padding-top: 5px;
	padding-bottom: 5px;
	padding-left: 10px;
}

@page {
	size: A4 portrait; /* auto is the initial value */
	margin: 2mm; /* this affects the margin in the printer settings */
}

@media print {
	.page-break {
		display: block;
		page-break-after: always;
	}
}

.normal {
	font-family: Arial, Helvetica, sans-serif;
	font-size: 11px;
	font-style: normal;
	font-weight: normal;
	color: #000000;
	text-decoration: none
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

.footer {
	width: 100%;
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

.padding-bottom-15p {
	padding-bottom: 15px;
}

.padding-bottom-20p {
	padding-bottom: 20px;
}

.padding-left-5p {
	padding-left: 5px;
}

.padding-5p {
	padding: 5px
}

.custom-color-1 .table-striped>thead>tr>th {
	color: #fff;
	border-bottom: 1px solid rgba(255, 255, 225, .15);
	border-left: 1px solid rgba(255, 255, 225, .15);
	border-top: 1px solid rgba(255, 255, 225, .15);
	background: #42a5f5 !important;
}

.padding-left-0 {
	padding-left: 0px !important;
}

.padding-top-5 {
	padding-top: 5px !important;
}

span.f1 {
	font-family: Arial, Helvetica, sans-serif;
	font-size: 11px;
	font-style: normal;
	font-weight: normal;
	color: #000000;
	text-decoration: none;
	width: 25%;
}
</style>
</head>
<body marginheight=0 marginwidth=0 topmargin=0 leftmargin=0
	style="background-color: white">
	<c:set var="object1" value="${masterList}" />
	<c:set var="billofladingobject" value="${printBLList}" />
	<c:set var="payerForIndia" value="${payerIndia}" />


	<c:set var="locationName" scope="session" value="DUBAI" />
	<c:set var="locationName1" scope="session" value="SINGAPORE" />
	<c:set var="locationName2" scope="session" value="AMERICA" />
	<c:set var="locationName3" scope="session" value="MUMBAI" />

	<c:set var="clocationName" scope="session" value="C0001" />
	<c:set var="clocationName1" scope="session" value="C0002" />
	<c:set var="clocationName2" scope="session" value="C0003" />
	<c:set var="clocationName3" scope="session" value="C0004" />
	<c:set var="clocationName5" scope="session" value="C0005" />
	<c:set var="clocationName6" scope="session" value="C0007" />
	<c:set var="clocationName7" scope="session" value="C0004" />


	<TABLE align=center border=0 cellPadding=0 cellSpacing=0 width="95%"
		height="97%">
		<TR>
			<td>
				<table border="0" width="100%" cellpadding="0" cellspacing="0"
					bgcolor="FFFFFF" bordercolor="#cccccc" align=center>
					<tr>
						<td><c:choose>
								<c:when test="${'C0023' != object1.payerCountryId}">

									<c:choose>
										<c:when test="${issuerProfile.profileCode == 'EXPRESS'}">
											<%@ include file="../expressLetterhead.jspf" %>
											<c:if test="${'Y' == object1.vatTax && !(object1.referenceNo.contains('GSIN') || object1.referenceNo.contains('GMIN'))}">
												<table width="100%" cellpadding="0" cellspacing="0" border="0">
													<tr><td align="left" style="padding-left: 10px;"><span style="font-family: 'Times New Roman'; font-size: 12px;"><b>TRN No.:${issuerProfile.taxRegistrationNo}</b></span></td></tr>
												</table>
											</c:if>
										</c:when>
										<c:otherwise>
<table width="100%" cellpadding="0" cellspacing="0" border="0">
											<tr>
												<td width="30%" valign="top" align="left" style="padding-top: 10px; padding-left: 10px;">
													<img src="https://www.marsaocean.com/images/logo.png" style="height: 60px;">
													<c:if test="${'Y' == object1.vatTax && !(object1.referenceNo.contains('GSIN') || object1.referenceNo.contains('GMIN'))}">
														<br><br>
														<span style="font-family: 'Times New Roman'; font-size: 12px;"><b>TRN No. :100441908900003</b></span>
													</c:if>
													<c:if test="${object1.invoiceno.contains('SIN')}">
														<br>
														<span class=normal><b>GST Reg. No.: </b></span>
													</c:if>
												</td>
												<td width="40%" valign="top" align="center" style="line-height: 16px; padding-top: 28px;"><br>
													<div style="font-size: 16px; font-weight: bold; margin-bottom: 2px;">MARSALINER OCEAN SHIPPING LLC</div>
													<div style="font-size: 11px; font-weight: bold; white-space: nowrap;">OFFICE 1810 CITADEL TOWER, BUSINESS BAY, DUBAI, UNITED ARAB EMIRATES</div>
													<div style="font-size: 10px; font-weight: bold; margin-top: 2px;">www.marsaocean.com</div>
												</td>
												<td width="30%">&nbsp;</td>
											</tr>
										</table>
										</c:otherwise>
									</c:choose>

									</c:when>
								<c:otherwise>
									<br>
									<br>
									<br>
									<br>
									<br>
									<br>
									<font face="arial" size="5"><b> PROFORMA INVOICE</b></font>
								</c:otherwise>
							</c:choose></td>
					</tr>
				</table> <c:if test="${'C0023' != object1.payerCountryId}">
					<br>
					<c:if test="${object1.invoiceno.contains('SIN')}">
						<font face="arial" size="5"><b> TAX INVOICE</b></font>
					</c:if>
					<c:if
						test="${!object1.invoiceno.contains('SIN') && 'Y' == object1.vatTax}">
						<font face="arial" size="5"><b> TAX INVOICE</b></font>
					</c:if>
					<c:if
						test="${!object1.invoiceno.contains('SIN') && 'Y' != object1.vatTax }">
						<font face="arial" size="4"><b>INVOICE</b></font>
					</c:if>

				</c:if>

				<table class="width_100" align="center" border="0" cellPadding="0"
					cellSpacing="0">
					<tr>
						<td></td>
					</tr>
					<TR>
						<TD width=24%>

							<TABLE align=left border=1 cellPadding=2 cellSpacing=0 width=100%
								style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">
								<TR>

									<TD align=left><span class="normal"><b>${object1.agent}<br>
												${object1.address1} <br> ${object1.address2} <br>
												<%-- Fax No :${object1.faxno}<br> --%> Tel
												No:${object1.officeTelephone}
										</b><br></span> <span class="normal"><b>Shipment Terms :
										</b></span> <c:if
											test="${billofladingobject.shipment != null && billofladingobject.shipment != 'null' && billofladingobject.shipment != ''}">
											<span class=normal><b>${billofladingobject.shipment}</b></span>
										</c:if> <c:if
											test="${billofladingobject.shipment == null || billofladingobject.shipment == 'null' || billofladingobject.shipment == ''}">
											<span class=normal><b>FI/FO<br></b></span>
										</c:if><br> <c:if
											test="${billofladingobject.creditDays != null && billofladingobject.creditDays != ''}">
											<span class=normal><b>Business Terms : </b></span>
											<c:if test="${object1.locationName != 'SINGAPORE'}">
												<span class=normal><b>${billofladingobject.creditDays}
														days</b></span>
											</c:if>
										</c:if> <br> <c:if
											test="${'Y' == object1.vatTax && !(object1.referenceNo.contains( 'GSIN') || object1.referenceNo.contains( 'GMIN')) }">
											<!-- <tr>
														<td width=25% align=left> -->
											<span class=normal><b> &nbsp;VAT Reg.
													No.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </b></span>
											<!-- </td><td> -->
											<span class=normal><b> : ${object1.taxNo}</b></span>
											<!-- </td>
													</tr> -->
										</c:if></TD>
								</tr>

							</table>
						</td>

						<TD width=2%>&nbsp;</td>

						<TD width=24%>
							<TABLE align=left border=1 cellPadding=2 cellSpacing=0 width=100%
								style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">
								<TR>


									<TD align=left height=100%>
										<table width=100% border=0 cellspacing=0 cellpadding=0
											height=100%
											style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">

											<tr>
												<td width=25% align=left><span class=bold>Customer</span></td>
												<td><span class=bold>: ${object1.customer}</span></td>
											</tr>
											<tr>
												<td width=25% align=left><span class=bold>Inv.
														No</span></td>
												<c:choose>
													<c:when test="${payerForIndia == clocationName && userCompanyCode != 'C0001'}">
														<td><span class=bold>: ${object1.invoiceno}</span></td>
													</c:when>
													<c:when test="${object1.referenceNo != null && object1.referenceNo != 'null' && object1.referenceNo != ''}">
														<td><span class=bold>: ${object1.referenceNo}</span></td>
													</c:when>
													<c:otherwise>
														<td><span class=bold>: ${object1.invoiceno}</span></td>
													</c:otherwise>
												</c:choose>
											</tr>
											<tr>
												<td width=25% align=left><span class=bold>Inv.
														Date</span></td>
												<td><span class=bold>: ${object1.invoiceDate} </span></td>
											</tr>
											<tr>
												<td width=25% align=left><span class=bold>Vessel</span></td>
												<td><span class=bold>: ${object1.vessel}</span>
											</tr>
											<tr>
												<td width=25% align=left><span class=bold>Voyage</span></td>
												<td><span class=bold>: ${object1.voyage} </span>
											</tr>
											<tr>
												<td width=25% align=left><span class=bold>POL</span></td>
												<td><span class=bold>: ${object1.pol}</span></td>
											</tr>
											<tr>
												<td width=25% align=left><span class=bold>POD</span></td>
												<td><span class=bold>: ${object1.pod}</span></td>
											</tr>
											<c:if test="${object1.fpod != null && object1.fpod != '' && object1.fpod != object1.pod}">
											<tr>
												<td width=25% align=left><span class=bold>FPOD</span></td>
												<td><span class=bold>: ${object1.fpod}</span></td>
											</tr>
											</c:if>


											<tr>
												<td width=25% align=left><span class=bold>Sailing
														Date</span></td>
												<td><span class=bold>: ${object1.sailingdate}</span></td>
											</tr>
											<tr>
												<td width=25% align=left><span class=bold>Book
														No</span></td>
												<td><c:if test="${ null != object1.otherblno }">
														<span class=bold>: ${object1.blno},
															${object1.otherblno}</span>
													</c:if> <c:if
														test="${null == object1.otherblno or object1.otherblno == ''}">
														<span class=bold>: ${object1.blno}</span>
													</c:if></td>
											</tr>
											<tr>
												<td width=25% align=left><span class=bold>WO No</span></td>
												<td><span class=bold>: ${object1.woNo}</span></td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td colspan="3"></td>
					</tr>
					<tr>
						<td class="padding-top-5" colspan="3" valign="top">
							<table align="left" border="1" cellPadding=2 cellSpacing=0
								width="100%"
								style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">
								<thead>
									<c:if
										test="${'Y' == object1.vatTax && !(object1.referenceNo.contains( 'GSIN') || object1.referenceNo.contains( 'GMIN')) }">
										<tr>
											<%-- <c:if test="${'AED' == object1.currency}"> --%>
											<th class="width_48" height="10" valign=top
												style="border-right-width: 0px;"><span class=normal><b>Description
														of Charges</b></span></th>
											<th class="width_12" height="10" valign=top><span
												class=normal><b> VAT ( % )</b></span></th>

											<th class="width_8" align=center class="" height="10"
												valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal><b>VAT Amt - AED</b></span></th>

											<th class="width_8" align=center class="" height="10"
												valign=top><span class=normal><b>VAT Amt -
														USD</b></span></th>

											<th class="width_12" align=center class="" height="10"
												valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal><b>Amount - AED </b></span></th>

											<th class="width_12" align=center class="" height="10"
												valign=top><span class=normal><b>Amount -
														USD</b></span></th>
											<%-- </c:if>	
											<c:if test="${'AED' != object1.currency}">	
												<th class="width_44"  height="10" valign=top 
												style=" border-right-width: 0px;" ><span class=normal><b>Description
															of Charges</b></span></th>
												<th class="width_12"  height="10" valign=top><span class=normal><b> VAT ( % )</b></span></th>
												
												<th class="width_8" align=center class="" height="10" valign=top style="border-left-width: 0px;"><span
													class=normal><b>VAT Amt - AED</b></span></th>
													
												<th class="width_8" align=center class="" height="10" valign=top style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
													class=normal><b>VAT Amt - US$</b></span></th>
												
												<th class="width_8" align=center class="" height="10" valign=top ><span
													class=normal><b>VAT Amt - ${object1.currency}</b></span></th>
												
												<th class="width_10" align=center class="" height="10" valign=top style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
													class=normal><b>Amount - US$</b></span></th>
												<th class="width_10" align=center class="" height="10" valign=top><span
													class=normal><b>Amount ${object1.currency} </b></span></th>
											</c:if> --%>

										</tr>
									</c:if>
									<c:if test="${'Y' != object1.vatTax}">
										<tr>
											<th class="width_70" height="10" valign=top
												style="border-right-width: 0px;"><span class=normal><b>Description
														of Charges</b></span></th>
											<th class="width_15" align=center class="" height="10"
												valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal><b>Amount - US$</b></span></th>
											<th class="width_15" align=center class="" height="10"
												valign=top><span class=normal><b>Amount
														${object1.currency} </b></span></th>
										</tr>
									</c:if>
								</thead>
								<tbody>
									<c:forEach var="ob" items="${middleList}">
										<%-- <c:if test="${ ob.amountusd > 0 }"> --%>
										<c:if
											test="${'Y' == object1.vatTax && !(object1.referenceNo.contains( 'GSIN') || object1.referenceNo.contains( 'GMIN')) }">
											<tr class="description">
												<%-- <c:if test="${'AED' == object1.currency}"> --%>
												<td class="width_48" height="10" align=left valign="top"
													style="border-right: 0pt;"><span class=normal>
														<b><c:out value="${ob.accountHead}" /> <c:if
																test="${ob.pol != null}">
																<c:out value="${ob.pol}-${ob.pod}" />
															</c:if></b><br> <c:out value="${ob.voyageIdwithhdr}" />
												</span></td>
												<td class="width_12 normal" height="10"
													style="border-right: 0pt; padding-left: 2pt;" align=left
													valign="top">${ob.vatPercent}%</td>
												<td class="width_8 normal" height="10"
													style="border-right-width: 0px;" align=right valign="top"><c:out
														value="${ob.vatAed}" /></td>
												<td class="width_8 normal" height="10"
													style="border-right-width: 0px;" align=right valign="top">
													<c:out value="${ob.vatUsd}" />
												</td>

												<td class="width_12 normal" height="10"
													style="border-right: 0pt;" align=right valign="top"><c:out
														value="${ob.amountaed}" /></td>
												<td class="width_12 normal" height="10" align=right
													valign="top"><c:out value="${ob.amountusd}" /></td>

												<%-- </c:if>	
													
											<c:if test="${'AED' != object1.currency}">		
												<td class="width_44" height="10" align=left valign="top" style="border-right: 0pt;"><span
													class=normal> <b><c:out value="${ob.accountHead}" />
															<c:if test="${ob.pol != null}">
																<c:out value="${ob.pol}-${ob.pod}" />
															</c:if></b><br> <c:out value="${ob.voyageIdwithhdr}" />
												</span></td>
												<td  class="width_12 normal" height="10"  style="border-right: 0pt; padding-left: 2pt;" align=left valign="top">
													<c:out value="${ob.vatCode}" /></td>
												<td  class="width_8 normal" height="10" style="border-right-width: 0px;" align=right valign="top">
													<c:out value="${ob.vatUsd}" /></td>
												<td  class="width_8 normal" height="10" style="border-right-width: 0px;" align=right valign="top"><c:out
															value="${ob.vatAed}" /></td>
													<td  class="width_8 normal" height="10" style="border-right-width: 0px;" align=right valign="top"><c:out
															value="${ob.vatAed}" /></td>
												<td  class="width_10 normal" height="10"  style="border-right: 0pt;" align=right valign="top">
													<c:out value="${ob.amountusd}" /></td>
												<td  class="width_10 normal" height="10" align=right valign="top"><c:out
														value="${ob.amountaed}" /></td>
											</c:if> --%>
											</tr>
											<%-- <c:set var="totalTCAmt" value="${totalTCAmt + ob.amountaed}" />
										<c:set var="totalBCAmt" value="${totalBCAmt + ob.amountusd}" /> --%>
											<%-- </c:if>	 --%>
										</c:if>

										<c:if test="${'Y' != object1.vatTax}">
											<tr class="description">
												<td class="width_70" height="10" align=left valign="top"
													style="border-right: 0pt;"><span class=normal>
														<b><c:out value="${ob.accountHead}" /> <c:if
																test="${ob.pol != null}">
																<c:out value="${ob.pol}-${ob.pod}" />
															</c:if></b><br> <c:out value="${ob.voyageIdwithhdr}" />
												</span></td>
												<td class="width_15 normal" height="10"
													style="border-right: 0pt;" align=right valign="top"><c:out
														value="${ob.amountusd}" /></td>
												<td class="width_15 normal" height="10" align=right
													valign="top"><c:out value="${ob.amountaed}" /></td>
											</tr>
										</c:if>
									</c:forEach>
									<c:if
										test="${'Y' == object1.vatTax && !(object1.referenceNo.contains( 'GSIN') || object1.referenceNo.contains( 'GMIN')) }">
										<tr class="description">
											<%-- <c:if test="${'AED' == object1.currency}"> --%>
											<td class="width_48 normal" height="260" align="left"
												valign="top" style="border-right: 0pt;"><span
												class="normal">&nbsp;</span></td>
											<td class="width_12 normal" height="260" align="left"
												valign="top" style="border-right: 0pt;"><span
												class="normal">&nbsp;</span></td>
											<td class="width_8 normal" height="260" align="left"
												valign="top" style="border-right: 0pt;"><span
												class="normal">&nbsp;</span></td>
											<td class="width_8 normal" height="260" align="left"
												valign="top" style="border-right: 0pt;"><span
												class="normal">&nbsp;</span></td>
											<td class="width_12 normal" height="260" align="left"
												valign="top" style="border-right: 0pt;"><span
												class="normal">&nbsp;</span></td>
											<td class="width_12 normal" height="260" align="left"
												valign="top"><span class="normal">&nbsp;</span></td>
											<%-- </c:if>
										
										<c:if test="${'AED' != object1.currency}">	
											<td class="width_44 normal" height="260" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
											<td class="width_12 normal" height="260" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
											<td class="width_8 normal" height="260" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
											<td class="width_8 normal" height="260" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
											<td class="width_8 normal" height="260" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
											<td class="width_10 normal" height="260" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
											<td class="width_10 normal" height="260" align="left" valign="top"><span class="normal">&nbsp;</span> </td>
										</c:if> --%>
										</tr>
									</c:if>

									<c:if test="${'Y' != object1.vatTax}">
										<tr class="description">
											<td class="width_70 normal" height="260" align="left"
												valign="top" style="border-right: 0pt;"><span
												class="normal">&nbsp;</span></td>
											<td class="width_15 normal" height="260" align="left"
												valign="top" style="border-right: 0pt;"><span
												class="normal">&nbsp;</span></td>
											<td class="width_15 normal" height="260" align="left"
												valign="top"><span class="normal">&nbsp;</span></td>
										</tr>
									</c:if>

								</tbody>
								<tfoot>

									<tr height=10>
										<c:if
											test="${'Y' == object1.vatTax && !(object1.referenceNo.contains( 'GSIN') || object1.referenceNo.contains( 'GMIN')) }">
											<%-- <c:if test="${'AED' == object1.currency}">	 --%>
											<td class="width_48" align=left class="width_48" valign=top style="border-right-width: 0px;"><span class=normal><b> Exchange Rate: 3.6725 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Amount Before VAT </b></span></td>

											<td class="width_12" class="width_12" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal></span></td>

											<td class="width_8" align=right valign=top style="border-right-width: 0px;"><span class=normal><b>&nbsp;</b></span></td>

											<td class="width_8" align=right valign=top><span class=normal><b>&nbsp;</b></span></td>


											<td class="width_12" align=right valign=top style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span class=normal><b> <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.strTotalAED}" /> </b></span></td>

											<td class="width_12" class="width_12" align=right valign=top><span class=normal><b> <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.strTotalUSD}" /> </b></span></td>
											<%-- 	</c:if>	
											
											
										<c:if test="${'AED' != object1.currency}">	
											<td class="width_44" align=left class="width_44" valign=top 
												style=" border-right-width: 0px;"><span
												class=normal><b> Exchange Rate:
														${object1.exchangeRate}
														&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Total </b></span></td>
														
											<td class="width_12" class="width_12" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal></span></td>
												
											<td class="width_8" align=right valign=top style=" border-right-width: 0px;"><span
												class=normal><b> 0.00
												</b></span></td>
												
												<td class="width_8" align=right valign=top style=" border-right-width: 0px;"><span
														class=normal><b> 0.00
														</b></span></td>
												<td class="width_8" align=right valign=top><span
														class=normal><b> 0.00
														</b></span></td>
											
											<td class="width_10" class="width_10" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal><b> ${object1.strTotalUSD}
												<fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
												 ${totalBC}
												</b></span></td>
											<td class="width_10" align=right valign=top><span
												class=normal><b> ${object1.strTotalAED} 
												<fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
												 ${totalTC}
												</b></span></td>
										</c:if>	 --%>
										</c:if>

										<c:if test="${'Y' != object1.vatTax}">
											<td class="width_70" align=left class="width_70" valign=top><span
												class=normal><b> Exchange Rate:
														${object1.exchangeRate}
														&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Total </b></span></td>
											<td class="width_15" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal><b> ${object1.strTotalUSD} <%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
											 ${totalBC} --%>
												</b></span></td>
											<td class="width_15" align=right valign=top><span
												class=normal><b> ${object1.strTotalAED} <%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
											 ${totalTC} --%>
												</b></span></td>
										</c:if>


									</tr>

									<c:if test="${'Y' == object1.sector}">
										<tr height=10>
											<td class="width_70" align=left class="width_70" valign=top><span
												class=normal><b>*GST Payable@ 6%</b></span></td>

											<td class="width_15" class="width_15" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal><b> <%-- ${(object1.strTotalUSD * 6)/100} --%>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2"
															value="${(object1.strTotalUSD * 6)/100}" /> <%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
										 ${totalBC} --%>
												</b></span></td>
											<td class="width_70" align=right valign=top><span
												class=normal><b> <%-- ${(object1.strTotalAED * 6)/100} --%>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2"
															value="${(object1.strTotalAED * 6)/100}" /> <%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
										 ${totalTC} --%>
												</b></span></td>
										</tr>
									</c:if>

									<!-- VAT Tax -->

									<c:if
										test="${'Y' == object1.vatTax && !(object1.referenceNo.contains( 'GSIN') || object1.referenceNo.contains( 'GMIN')) }">

										<%-- <c:if test="${'AED' == object1.currency}"> --%>
										<tr height=10>
											<td class="width_48" align=left valign=top style="border-bottom-width: 1px; border-left-width: 1px; border-top-width: 0px; border-right-width: 0px;"><span class=normal><b>VAT Amount</b></span></td>

											<td class="width_12" align=left class="width_12" valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
												class=normal></span></td>

											<td class="width_8" class="width_8" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
												class=normal></span></td>


											<td class="width_8" class="width_8" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 1px;"><span
												class=normal></span></td>


											<td class="width_12" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
												class=normal><b> <fmt:formatNumber type="number"
															minFractionDigits="2" maxFractionDigits="2"
															value=" ${object1.strVatTotalAED}" /> <%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" /> --%>
												</b></span></td>

											<td class="width_12" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 1px; border-top-width: 0px; border-right-width: 1px;"><span
												class=normal><b> <fmt:formatNumber type="number"
															minFractionDigits="2" maxFractionDigits="2"
															value=" ${object1.strVatTotalUSD}" /> <%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" /> --%>
												</b></span></td>
										</tr>
										<%-- </c:if>
											
										<c:if test="${'AED' != object1.currency}">
											<tr height=10>	
												<td class="width_44" align=left valign=top 
												style="border-bottom-width: 1px; border-left-width: 1px; border-top-width: 0px; border-right-width: 0px;"><span
													class=normal><b>Total VAT</b></span></td>
			
												<td class="width_12" align=left class="width_12" valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
													class=normal></span></td>
			
												<td class="width_8" class="width_8" align=right valign=top
													style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
													class=normal></span></td>
													
			
													<td class="width_8" class="width_8" align=right valign=top
														style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
														class=normal></span></td>
													<td class="width_8" class="width_8" align=right valign=top
														style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 1px;"><span
														class=normal></span></td>
												<td class="width_10" align=right valign=top
													style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
													class=normal><b> 
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${(object1.strTotalUSD * 0)/100}" />
													<fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
													</b></span></td>
												<td class="width_10" align=right valign=top 
												    style="border-bottom-width: 1px; border-left-width: 1px; border-top-width: 0px; border-right-width: 1px;"><span
													class=normal><b>
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${(object1.strTotalAED * 0)/100}" />
													<fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
													</b></span></td>
											</tr>
											<tr height=10>	
													<td class="width_44" align=left valign=top 
												style="border-bottom-width: 1px; border-left-width: 1px; border-top-width: 0px; border-right-width: 0px;"><span
													class=normal><b>Total VAT AED</b></span></td>
			
												<td class="width_12" align=left class="width_12" valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
													class=normal></span></td>
			
												<td class="width_8" class="width_8" align=right valign=top
													style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
													class=normal></span></td>
													
			
													<td class="width_8" class="width_8" align=right valign=top
														style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
														class=normal></span></td>
													<td class="width_8" class="width_8" align=right valign=top
														style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 1px;"><span
														class=normal></span></td>
												<td class="width_10" align=right valign=top
													style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
													class=normal></span></td>
												<td class="width_10" align=right valign=top 
												    style="border-bottom-width: 1px; border-left-width: 1px; border-top-width: 0px; border-right-width: 1px;"><span
													class=normal><b>
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${(object1.strTotalAED * 0)/100}" />
													<fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
													</b></span></td>
											</tr>
										</c:if> --%>

									</c:if>


									<!-- Tax -->

									<c:if test="${'Y' == object1.sTax}">
										<tr height=10>
											<td class="width_70" align=left class="width_70" valign=top><span
												class=normal><b>*Service Tax Payable@ 4.20%</b></span></td>

											<td class="width_15" class="width_15" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal><b> ${object1.sTaxAmountUsd} <%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
										 ${totalBC} --%>
												</b></span></td>
											<td class="width_70" align=right valign=top><span
												class=normal><b> ${object1.sTaxAmount} <%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
										 ${totalTC} --%>
												</b></span></td>
										</tr>

										<tr height=10>
											<td class="width_70" align=left class="width_70" valign=top><span
												class=normal><b>*SBC Tax Payable@ 0.15%</b></span></td>

											<td class="width_15" class="width_15" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal><b> ${object1.sbcTaxAmountUsd} <%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
										 ${totalBC} --%>
												</b></span></td>
											<td class="width_70" align=right valign=top><span
												class=normal><b> ${object1.sbcTaxAmount} <%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
										 ${totalTC} --%>
												</b></span></td>
										</tr>

										<tr height=10>
											<td class="width_70" align=left class="width_70" valign=top><span
												class=normal><b>*KKC Tax Payable@ 0.15%</b></span></td>

											<td class="width_15" class="width_15" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal><b> ${object1.kkcTaxAmountUsd} <%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
										 ${totalBC} --%>
												</b></span></td>
											<td class="width_70" align=right valign=top><span
												class=normal><b> ${object1.kkcTaxAmount} <%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
										 ${totalTC} --%>
												</b></span></td>
										</tr>
									</c:if>


									<!-- Tax End -->




									<c:if
										test="${'C0023' == object1.payerCountryId || object1.invoiceno.contains('SIN')}">
										<c:if test="${'Y' != object1.sector}">
											<tr height=10>
												<c:if test="${!object1.invoiceno.contains('SIN')}">
													<td class="width_70" align=left class="width_70" valign=top><span
														class=normal><b>Zero Rated GST@ 6%</b></span></td>
												</c:if>
												<c:if test="${object1.invoiceno.contains('SIN')}">
													<td class="width_70" align=left class="width_70" valign=top><span
														class=normal><b>Zero Rated GST@ 0%</b></span></td>
												</c:if>

												<td class="width_15" class="width_15" align=right valign=top
													style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
													class=normal><b> 0 <%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
												 ${totalBC} --%>
													</b></span></td>
												<td class="width_70" align=right valign=top><span
													class=normal><b> 0 <%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
												 ${totalTC} --%>
													</b></span></td>
											</tr>
											<tr height=10>
												<td class="width_70" align=left class="width_70" valign=top><span
													class=normal><b>Total After GST</b></span></td>
												<td class="width_15" class="width_15" align=right valign=top
													style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
													class=normal><b> <%-- ${object1.strTotalUSD + object1.sTaxAmountUsd + object1.sbcTaxAmountUsd + object1.kkcTaxAmountUsd} --%>
															<fmt:formatNumber type="number" minFractionDigits="2"
																maxFractionDigits="2" value="${object1.strTotalUSD}" />
															<%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
											 ${totalBC} --%>
													</b></span></td>
												<td class="width_70" align=right valign=top><span
													class=normal><b> <%--  ${object1.strTotalAED + object1.sTaxAmount + object1.sbcTaxAmount + object1.kkcTaxAmount}  --%>
															<fmt:formatNumber type="number" minFractionDigits="2"
																maxFractionDigits="2" value="${object1.strTotalAED}" />
															<%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
											 ${totalTC} --%>
													</b></span></td>

											</tr>
										</c:if>
										<c:if test="${'Y' == object1.sector}">
											<tr height=10>
												<td class="width_70" align=left class="width_70" valign=top><span
													class=normal><b>Total After GST</b></span></td>
												<td class="width_15" class="width_15" align=right valign=top
													style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
													class=normal><b> <%-- ${object1.strTotalUSD + object1.sTaxAmountUsd + object1.sbcTaxAmountUsd + object1.kkcTaxAmountUsd} --%>
															<fmt:formatNumber type="number" minFractionDigits="2"
																maxFractionDigits="2"
																value="${object1.strTotalUSD + object1.sTaxAmountUsd + object1.sbcTaxAmountUsd + object1.kkcTaxAmountUsd + ((object1.strTotalUSD * 6)/100)}" />
															<%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
												 ${totalBC} --%>
													</b></span></td>
												<td class="width_70" align=right valign=top><span
													class=normal><b> <%--  ${object1.strTotalAED + object1.sTaxAmount + object1.sbcTaxAmount + object1.kkcTaxAmount}  --%>
															<fmt:formatNumber type="number" minFractionDigits="2"
																maxFractionDigits="2"
																value="${object1.strTotalAED + object1.sTaxAmount + object1.sbcTaxAmount + object1.kkcTaxAmount + ((object1.strTotalAED * 6)/100)}" />
															<%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
												 ${totalTC} --%>
													</b></span></td>

											</tr>
										</c:if>
									</c:if>


									<c:if test="${'C0023' != object1.payerCountryId}">
										<c:if test="${'Y' == object1.sector}">
											<tr height=10>
												<td class="width_70" align=left class="width_70" valign=top><span
													class=normal><b>Total After GST</b></span></td>
												<td class="width_15" class="width_15" align=right valign=top
													style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
													class=normal><b> <%-- ${object1.strTotalUSD + object1.sTaxAmountUsd + object1.sbcTaxAmountUsd + object1.kkcTaxAmountUsd} --%>
															<fmt:formatNumber type="number" minFractionDigits="2"
																maxFractionDigits="2"
																value="${object1.strTotalUSD + object1.sTaxAmountUsd + object1.sbcTaxAmountUsd + object1.kkcTaxAmountUsd + ((object1.strTotalUSD * 6)/100)}" />
															<%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
												 ${totalBC} --%>
													</b></span></td>
												<td class="width_70" align=right valign=top><span
													class=normal><b> <%--  ${object1.strTotalAED + object1.sTaxAmount + object1.sbcTaxAmount + object1.kkcTaxAmount}  --%>
															<fmt:formatNumber type="number" minFractionDigits="2"
																maxFractionDigits="2"
																value="${object1.strTotalAED + object1.sTaxAmount + object1.sbcTaxAmount + object1.kkcTaxAmount + ((object1.strTotalAED * 6)/100)}" />
															<%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
												 ${totalTC} --%>
													</b></span></td>

											</tr>
										</c:if>
									</c:if>



									<c:if test="${'Y' == object1.sector}">
										<tr height=10>
											<td class="width_70" align=left class="width_70" valign=top><span
												class=normal><b>Total Amount Payable</b></span></td>

											<td class="width_15" class="width_15" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal><b> <%-- ${object1.strTotalUSD + ((object1.strTotalUSD * 6)/100)} --%>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2"
															value="${object1.strTotalUSD + ((object1.strTotalUSD * 6)/100)}" />
														<%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
											 ${totalBC} --%>
												</b></span></td>
											<td class="width_10" align=right valign=top><span
												class=normal><b> <%-- ${object1.strTotalAED + ((object1.strTotalAED * 6)/100)} --%>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2"
															value="${object1.strTotalAED + ((object1.strTotalAED * 6)/100)}" />
														<%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
											 ${totalTC} --%>
												</b></span></td>
										</tr>
									</c:if>

									<c:if test="${'Y' == object1.sTax}">
										<tr height=10>
											<td class="width_70" align=left class="width_70" valign=top><span
												class=normal><b>Total Amount Payable</b></span></td>

											<td class="width_15" class="width_15" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
												class=normal><b> ${object1.payTotalAmountUsd} <%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
											 ${totalBC} --%>
												</b></span></td>
											<td class="width_70" align=right valign=top><span
												class=normal><b> ${object1.payTotalAmount} <%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
											 ${totalTC} --%>
												</b></span></td>
										</tr>
									</c:if>


									<c:if
										test="${'Y' == object1.vatTax && !(object1.referenceNo.contains( 'GSIN') || object1.referenceNo.contains( 'GMIN')) }">
										<%-- <c:if test="${'AED' == object1.currency}"> --%>
										<tr height=10>
											<td class="width_48" align=left class="width_48" valign=top style="border-top-width: 0px; border-right-width: 0px;"><span class=normal><b>Net Amount (Total Amount Payable)</b></span></td>

											<td class="width_12" align=left class="width_12" valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
												class=normal></span></td>

											<td class="width_8" class="width_8" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
												class=normal></span></td>


											<td class="width_8" class="width_8" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 1px;"><span
												class=normal></span></td>



											<td class="width_12" align=right class="width_12" align=right
												valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
												class=normal><b> <%-- ${object1.strTotalAED + ((object1.strTotalAED * 6)/100)} --%>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2"
															value="${object1.strTotalAEDwithVat}" /> <%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
											 ${totalTC} --%>
												</b></span></td>

											<td class="width_12" class="width_12" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 1px; border-top-width: 0px; border-right-width: 1px;"><span
												class=normal><b> <%-- ${object1.strTotalUSD + ((object1.strTotalUSD * 6)/100)} --%>
														<fmt:formatNumber type="number" minFractionDigits="2"
															maxFractionDigits="2"
															value="${object1.strTotalUSDwithVat}" /> <%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
											 ${totalBC} --%>
												</b></span></td>
										</tr>
										<%-- </c:if>	
									<c:if test="${'AED' != object1.currency}">	
									<tr height=10>
										<td class="width_44" align=left class="width_44" valign=top style=" border-top-width: 0px; border-right-width: 0px;"><span
											class=normal><b>Total Amount </b></span></td>
											
										<td class="width_12" align=left class="width_12" valign=top
										style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
											class=normal></span></td>
	
										<td class="width_8" class="width_8" align=right valign=top
											style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
											class=normal></span></td>
											
											<td class="width_8" class="width_8" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
												class=normal></span></td>
											<td class="width_8" class="width_8" align=right valign=top
												style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 1px;"><span
												class=normal></span></td>
										
	
										<td class="width_10" class="width_10" align=right valign=top
											style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 0px; border-right-width: 0px;"><span
											class=normal><b> ${object1.strTotalUSD + ((object1.strTotalUSD * 6)/100)}
											<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.strTotalUSD}" /> 
											<fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
											 ${totalBC}
											</b></span></td>
										<td class="width_10" align=right class="width_10" align=right valign=top 
										 style="border-bottom-width: 1px; border-left-width: 1px; border-top-width: 0px; border-right-width: 1px;"><span
											class=normal><b> ${object1.strTotalAED + ((object1.strTotalAED * 6)/100)}
											<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.strTotalAED}" /> 
											<fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
											 ${totalTC}
											</b></span></td>
									</tr>	
									</c:if> --%>
									</c:if>

								</tfoot>
							</table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<%-- <tr>
			<td>
				<table align=center border=0 cellPadding=0 cellSpacing=0
					class="width_95">
					<tr>
						<td><span class=normal><b>E &amp;O.E.</b> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
																		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
																								&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						
												&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						
						&nbsp;&nbsp;<b>For MARSALINER OCEAN SHIPPING LLC<b></b><br> <br> <br>
						
						
						
						<br> <c:out
									value="${object1.usdwords}" /><br> <c:out
									value="${object1.aedwords}" /> </span></td>
					</tr>
				</table>
			</td>
		</tr>
		<tr> --%>
		<%-- <td>
				<table align=center border=0 cellPadding=0 cellSpacing=0
					class="width_95">
					<tr>
						<td align=left><br> <span class="note_hdr">Note:- <c:if test="${object1.checkGSTDate != 'Y'}">1.</c:if>
								In case of any discrepancies, please notify within 10 days from
								date of receipt</span></td>
					</tr>
				</table>
			</td>
		</tr>
 --%>

		<tr>
			<td>
				<table align=center border=0 cellPadding=0 cellSpacing=0
					class="width_95">
					<tr>
						<td><span class=normal><b>E &amp;O.E.</b> <br> <c:out
									value="${object1.usdwords}" /><br> <c:out
									value="${object1.aedwords}" /> <br> </span></td>
					</tr>

				</table>
			</td>
		</tr>
		<tr>
			<td>
				<table align=center border=0 cellPadding=0 cellSpacing=0
					class="width_95">
					<tr>
						<td align=left><br> <span class="note_hdr">Note:-
								<c:if test="${object1.checkGSTDate != 'Y'}">1.</c:if> In case of
								any discrepancies, please notify within 10 days from date of
								receipt
						</span></td>
						<td align=left><br> <span class="note_hdr">Mode
								of payment :- Cheque / Online Transfer only</span></td>
						<td>
							<table class="width_100" border=0 cellspacing=0 cellpadding=0>
								<tr>
									<td class="bold text_right"><c:choose><c:when test="${issuerProfile.profileCode == 'EXPRESS'}">${issuerProfile.issuerDeclaration}</c:when><c:otherwise>FOR MARSALINER OCEAN SHIPPING L.L.C</c:otherwise></c:choose></td>
								</tr>
								<%-- <tr>
																	<td class="bold text_right">
																		<!-- 															FORWARDING L.L.C <br> --> <br>
																		${object1.invCreatedUser}
																	</td>
																</tr> --%>


							</table>
						</td>
					</tr>
				</table>
			</td>
		</tr>







		<!-- INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA -->
		<c:if test="${object1.checkGSTDate != 'Y'}">
			<c:if
				test="${(object1.podChk == 'INMRM' || object1.podChk == 'INKAT' || object1.podChk == 'INIXE' || object1.podChk == 'INKRI' || object1.podChk == 'INCCU' || object1.podChk == 'INHZA' || object1.podChk == 'INPAV' || object1.podChk == 'INMAA' || object1.podChk == 'INTUT' || object1.podChk == 'INVTZ' || object1.podChk == 'INCOK' || object1.podChk == 'INAMD' || object1.podChk == 'INBLR' || object1.podChk == 'IJNPT' || object1.podChk == 'ADANI' || object1.podChk == 'IMICT' || object1.podChk == 'GTI' || object1.podChk == 'KPCT' || object1.podChk == 'INGOA') && (object1.sTaxAmount == null || object1.sTaxAmount == '' || object1.sTaxAmountUsd == null || object1.sTaxAmountUsd == '')}">
				<tr>
					<td>
						<table align=center border=0 cellPadding=0 cellSpacing=0
							class="width_95">
							<tr>
								<td align=left><br> <span class="note_hdr">Note:-
										2. "With reference to Service tax notification
										1/2/3-2017-Service tax, dated 12 January 2017. Non Payment of
										Service tax liability @4.5% applicable on Import freights
										including interest, penalty, if any will be solely borne by
										the customer or by their authorized Agents in India under
										their registered Indian service tax ".</span></td>
							</tr>
						</table>
					</td>
				</tr>
			</c:if>
		</c:if>

		<br>
		<tr>
			<td>
				<table align=center border=0 cellPadding=0 cellSpacing=0
					class="width_95"
					style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">
					<tr>
						<td><span class=normal class="text_decoration"><b>
									&nbsp;Bank Details :<br>
							</b></span></td>
					</tr>





					<tr>
						<td class="padding-top-10" valign="top">

							<table border=0 cellPadding=0 cellSpacing=0 class="width_100"
								style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">
								<tr>
									<td><br>
										<c:choose>
											<c:when test="${issuerProfile.profileCode == 'EXPRESS' || issuerProfile.agentProfile}">
												<%@ include file="../expressIssuerBankDetails.jspf" %>
											</c:when>
											<c:otherwise>
										<table align=left border=1 cellPadding=0 cellSpacing=0
											class="width_100" height=100%
											style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">

											<!--DUBAI BANK -->

											<!-- <table> -->
											<tr>
												<th class="normal" width="30%"><b>Beneficiary Name</b></th>

												<th class="normal" width="40%"><b>Marsa Ocean
														Shipping LLC</b></th>


											</tr>

											<tr>
												<td class="normal">&nbsp;&nbsp;Bank Name</td>
												<td class="normal" height="10">&nbsp;&nbsp;EMIRATES NBD</td>
											</tr>
											<tr>
												<td class="normal">&nbsp;&nbsp;Swift Code</td>
												<td class="normal" height="10">&nbsp;&nbsp;EBILAEAD</td>
											</tr>
											<tr>
												<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For
														AED Remittance:</b></td>

												<td></td>


											</tr>
											<tr>
												<td class="normal">&nbsp;&nbsp;AED Account Number</td>
												<td class="normal" height="10">&nbsp;&nbsp;1015810767501</td>
											</tr>
											<tr>
												<td class="normal">&nbsp;&nbsp;IBAN Number (AED A/c)</td>
												<td class="normal" height="10">&nbsp;&nbsp;AE240260001015810767501</td>
											</tr>
											<tr>
												<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For
														USD Remittance:</b></td>
												<td></td>


											</tr>
											<tr>
												<td class="normal">&nbsp;&nbsp;USD Account Number</td>
												<td class="normal" height="10">&nbsp;&nbsp;
													1025810767502</td>
											</tr>
											<tr>
												<td class="normal">&nbsp;&nbsp;IBAN Number (USD A/c)</td>
												<td class="normal" height="10">&nbsp;&nbsp;AE320260001025810767502</td>
											</tr>
										</table>
											</c:otherwise>
										</c:choose></td>
								</tr>


								<tr>
									<td colspan="2" align="center"><br> <br> <span
										style='font-family: "bookman old style"; border: 0; overflow: auto; font-weight: normal; font-size: x-small; line-height: 1.5em;'>
											<c:choose><c:when test="${issuerProfile.profileCode == 'EXPRESS'}">
											${issuerProfile.footerAddress}<br>
											<c:if test="${not empty issuerProfile.footerTelephone}">Tel.:${issuerProfile.footerTelephone}&nbsp;</c:if>
											<c:if test="${not empty creatorEmail}">e-mail : <span style="text-transform: lowercase; text-decoration: underline;"><c:out value="${creatorEmail}"/></span></c:if><br>
											&nbsp;Website:${issuerProfile.website}&nbsp;
											</c:when><c:otherwise>
											Office 1810 Citadel Tower, Business Bay, Dubai, UAE <br>
											Tel.:+971 48346896&nbsp; <c:if test="${not empty creatorEmail}">e-mail : <span
											style="text-transform: lowercase; text-decoration: underline;"><c:out value="${creatorEmail}"/></span></c:if><br>
											&nbsp;Website:www.marsaocean.com&nbsp;
											</c:otherwise></c:choose>
									</span></td>
								</tr>


							</table> <%-- <br><br> <br> <br> <br><br><br> <br><br><br> <br><br>

	<table align=center border=0 cellPadding=0 cellSpacing=0
		class="footer width_95">
		<tr>
			<td colspan="2" align="center"><br> <br> <span
				style='font-family: "bookman old style"; border: 0; overflow: auto; font-weight: normal; font-size: x-small; line-height: 1.5em;'>${object1.footeraddr}<br>
					Tel.:${object1.footerphno}&nbsp;FAX:${object1.footerfaxno}&nbsp;
					e-mail : <span
					style="text-transform: lowercase; text-decoration: underline;">${object1.footermail}</span><br>
					&nbsp;Website:www.marsaocean.com&nbsp;
			</span></td>
		</tr>
	</table> --%>

							<DIV class="page-break" style="page-break-after: always;"></DIV>
							<br> <br> <br> <br> <br>
							<table border="1" width="90%" cellpadding="0" cellspacing="0"
								bgcolor="FFFFFF" bordercolor="#cccccc" align=center>
								<tr>
									<td class="gridheadercell" colspan="13">CONTAINERS DETAILS</td>
								</tr>
								<tr>
									<td class="gridheadercell">S.No</td>
									<td class="gridheadercell">Voyage</td>
									<td class="gridheadercell">CUST.</td>
									<td class="gridheadercell">POL</td>
									<td class="gridheadercell">POD</td>
									<td class="gridheadercell">TYPE</td>
									<td class="gridheadercell">CONTAINER_NO</td>
									<td class="gridheadercell">SLOT_SIZE</td>

									<td class="gridheadercell">WEIGHT</td>
									<td class="gridheadercell">IMCO</td>

									<td class="gridheadercell">REFER</td>
									<td class="gridheadercell">Remarks</td>
									<td class="gridheadercell">Slot Loss</td>
								</tr>
								<c:set var="index" value="0"></c:set>
								<%
									int i = 1;
								%>
								<c:forEach var="slotmessageList" items="${containerList}">
									<tr>
										<td class="tablespace"><span class=normal><%=i++%></span></td>
										<td class="tablespace"><span class=normal>${slotmessageList.voyage}</span></td>
										<td class="tablespace"><span class=normal>${slotmessageList.mloname}</span></td>
										<td class="tablespace"><span class=normal>${slotmessageList.pol}</span></td>
										<td class="tablespace"><span class=normal>${slotmessageList.pod}</span></td>

										<td class="tablespace"><span class=normal>${slotmessageList.containerType}</span></td>
										<td class="tablespace"><span class=normal>${slotmessageList.containerNO}</span></td>
										<td class="tablespace"><span class=normal>${slotmessageList.slotsize}</span></td>

										<td class="tablespace"><span class=normal>${slotmessageList.weight}</span></td>
										<td class="tablespace"><span class=normal>${slotmessageList.imco}</span></td>

										<td class="tablespace"><span class=normal>${slotmessageList.refer}</span></td>
										<td class="tablespace"><span class=normal>${slotmessageList.remarks}</span></td>
										<td class="tablespace"><span class=normal>${slotmessageList.slotloss}</span></td>
									</tr>
								</c:forEach>
							</table>
</body>
</html>