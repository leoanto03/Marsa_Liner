<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<html>
<head>

<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<%@ page contentType="text/html; charset=UTF-8"%>
<meta name="GENERATOR" content="IBM WebSphere Studio">
<meta http-equiv="Content-Style-Type" content="text/css">


<style>
@media all {
	.page-break {
		display: block;
	}
}

@media print {
	.page-break {
		display: block;
		page-break-before: always;
	}
}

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

.padding-top-30 {
	padding-top: 30px;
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
	position: relative;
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

.bold {
	font-weight: bold;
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

.description, .description th {
	border-bottom: 1pt solid #fff;
	border-top: 1pt solid #fff;
}

.description1, .description1 th {
	border-bottom: 0px solid #fff;
}

.description, .description td {
	border-bottom: 1pt solid #fff;
	border-top: 1pt solid #fff;
}

.description1, .description1 td {
	border-bottom: 0px solid #fff;
}

.tablespace {
	padding-left: 5px;
	font-size: 15px;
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

.gridheadercell {
	/* color: #000000;
 background: #ffe6a2; */
	color: #fff;
	background: #F37F52;
	text-align: center;
	FONT-FAMILY: Arial;
	FONT-SIZE: 8pt;
	padding: 2px;
	font-weight: bold;
}
</style>
<style type="text/css" media="print">
html, body {
	margin: 0;
	padding: 0;
}
/* body { height: 11in;  width: 8.5in; } */
a[href]:after {
	content: " (" attr(href) ")";
}
/* #footer { position: absolute; bottom: 0; width:100%; margin:0 auto;} */
@page :last { @bottom-center { content:element(footer, last);
	
}

#content {
	display: table;
}

#footer {
	display: table-footer-group;
	width: 100%;
	position: absolute;
	bottom: 0;
}

#pageFooter:after {
	counter-increment: page;
	content: counter(page);
}

}
@page { @bottom-right { content:counter(page)" of "counter(pages);
	
}
}
</style>
</head>
<body>
	<c:set var="payerForIndia" value="${invoice.payementcenter}" />
	<c:set var="hdr" value="${invoice}" />
	<c:set var="chargeDtlList" value="${invoice.chargeDtlList}" />
	<c:set var="conDtlList" value="${invoice.conDtlList}" />

	<%-- <c:set var="object2" value="${vesselVoyageWithInvoiceNo}" /> --%>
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
	<c:set var="clocationName8" scope="session" value="C0015" />

	<div id="content">
		<div class="page-break">
			<table class="width_100" height="95%" align="center" border="0"
				cellPadding="0" cellSpacing="0">
				<tr>
					<td>
						<table border="0" class="padding-top-10" width="100%"
							cellpadding="0" cellspacing="0" bgcolor="FFFFFF" bordercolor=""
							align="center">
						</table> 
							<font size="4" class="padding-top-10" face="arial"><b>INVOICE</b></font>
							<!-- 						 <br> -->
							<!-- 						<span class=normal><b>GST Reg. No.: </b></span> -->
						<p>
						<table width=100% align="center" border="0" cellPadding="0"
							cellSpacing="0">
							<tr>
								<td width=24% height=100%>
									<table width=100% align="left" border="1" height=100%
										bordercolor="" cellPadding="0" cellSpacing="0">
										<tr>
											<td valign="top" class="tablespace padding-5p"><span
												class="normal bold"> ${hdr.payername} ,<br>
													Address: ${hdr.payeraddress} <br>
												<br> Address1: ${hdr.payeraddress1} <br>
												<br> Tel No.: ${hdr.payerphoneno} | Fax No.:
													${hdr.payerfaxno}<br> Email:
													${hdr.payeremail}<br> 
											</span></td>
										</tr>
									</table>
								</td>
								<td width=2% height=100%></td>
								<td width=24% height=100%>
									<table width=100% align="left" border="1" height=100%
										bordercolor="" cellPadding="0" cellSpacing="0">
										<tr>
												<td valign="top" class="padding-left-5"><span
													class="normal"> 
													<b>Customer : ${hdr.payername}</b>
											   		<br> <b>Inv. No : ${hdr.invoiceno}
											   		<br> Inv. Date : ${hdr.invoicedt}
											   		<br> RotaionNo : ${hdr.rotationno}
													</b></span></td>
										</tr>
									</table>
								</td>
							</tr>
							<tr>
								<td colspan="4" class="padding-top-10">
									<table class="" align="left" border="1" bordercolor=""
										cellPadding="0" cellSpacing="0" width=100%>
										<thead>
											<tr class="">
													<th class="width_60" height="10" align="center"
														style="border-right: 0pt;"><span class="normal bold">Description
															of Charges</span></th>
													<th class="width_20" height="10" align="center"
														style="border-right: 0pt;"><span class="normal bold">TC
															Amount (${hdr.currency})</span></th>
													<th class="width_20" height="10" align="center"
														style="border-right: 0pt;"><span class="normal bold">BC
															Amount (${hdr.companycurrency})</span></th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="ob" items="${chargeDtlList}"
												varStatus="theCount">
												<tr class="description">
														<td class="subcolor width_60" height="10" align="left"
															valign="top" style="border-right: 0pt;"><span
															class="normal"> <font class="" face="arial"
																size="2">${ob.chargetype}</font> <br>
															<font class="" face="arial" size="2">${ob.narration}</font>
														</span><br></td>

														<td class="subcolor width_20" height="10" align="right"
															nowrap="nowrap" style="border-right: 0pt;"><span
															class="normal"> ${ob.tcamount} </span></td>
														<td class="subcolor width_20" height="10" align="right"
															nowrap="nowrap" style="border-right: 0pt;"><span
															class="normal"> ${ob.bcamount} </span></td>
												</tr>
												<tr class="description blank_row">
													<td bgcolor="#FFFFFF" colspan="" height="10"
														style="border-right: 0pt;">&nbsp;</td>
													<td bgcolor="#FFFFFF" height="10"
														style="border-right: 0pt;">&nbsp;</td>
													<td bgcolor="#FFFFFF" height="10"
														style="border-right: 0pt;">&nbsp;</td>
												</tr>
											</c:forEach>
											<tr class="description">
													<td class="width_60 normal" height="50" align="left"
														valign="top" style="border-right: 0pt;"><span
														class="normal">&nbsp;</span></td>

													<td class="width_20 normal" height="50" align="left"
														valign="top" style="border-right: 0pt;"><span
														class="normal">&nbsp;</span></td>
													<td class="width_20 normal" height="50" align="left"
														valign="top" style="border-right: 0pt;"><span
														class="normal">&nbsp;</span></td>
											</tr>

												<tr>
													<td class="width_60" align="left" valign="top"><span
														class="normal"><b>Exchange Rate:
																${hdr.exchangerate}</b></span> <span class="normal"
														style="float: right; padding-right: 10px;"><b>Total</b></span>
													</td>

													<td class="width_20" align="right"><span
														class="normal"><b>
																<!-- total TC Amount --> <fmt:formatNumber type="number"
																	minFractionDigits="2" maxFractionDigits="2"
																	value="${hdr.tcamount}" />
														</b></span></td>
													<td class="width_20" align="right"><span
														class="normal"> <b> <!-- total BC Amount (USD) -->
																<fmt:formatNumber type="number" minFractionDigits="2"
																	maxFractionDigits="2" value="${hdr.bcamount}" />
														</b></span></td>
												</tr>

										</tbody>
									</table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<!-- Fetch TC Amount and BC Amount (USD) in words -->
					<td align="left" class="tablespace"><span class="normal"><b>E
								and O.E.</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
							&nbsp;&nbsp;<b>For MARSALINER OCEAN SHIPPING LLC<b></b><br>
								${hdr.tcAmountInWords} <br>
								${hdr.bcAmountInWords} &nbsp;&nbsp;&nbsp;&nbsp;
								&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;
								&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

								&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
								&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
								&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

								&nbsp;&nbsp;&nbsp;&nbsp;${hdr.invoicedby} </span></td>
					</td>
				</tr>

				<tr>
					<td class="padding-top-10"><span class="normal"> <b><u>BANK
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
											<c:when test="${payerForIndia ==  clocationName1}">
											</c:when>
											<c:when test="${payerForIndia ==  clocationName6}">
											</c:when>
											<c:when test="${payerForIndia ==  clocationName7}">
											</c:when>
											<c:when test="${payerForIndia ==  clocationName2}">
											</c:when>
											<c:when test="${payerForIndia== clocationName}">
											</c:when>
											<c:when test="${payerForIndia== clocationName8}">
												<c:if
													test="${hdr.payername=='HYUNDAI MERCHANT MARINE CO., LTD'}">
													<c:if test="${locationName == hdr.companylocation}">
													</c:if>
													<c:if test="${locationName1 == hdr.companylocation}">
													</c:if>
												</c:if>
												<tr>
													<c:if
														test="${hdr.payername !='HYUNDAI MERCHANT MARINE CO., LTD'}">
														<c:if test="${locationName2 == hdr.companylocation}">
														</c:if>
														<c:if test="${locationName3 == hdr.companylocation}">
														</c:if>
													</c:if>
												</tr>
											</c:when>
											<c:otherwise>
												<tr>
													<c:if test="${locationName == hdr.companylocation}">
													</c:if>
													<c:if test="${locationName2 == hdr.companylocation}">
													</c:if>
													<c:if test="${locationName3 == hdr.companylocation}">
													</c:if>
												</tr>
											</c:otherwise>
										</c:choose>



									</table>
								</td>
								<td border=0 cellPadding=2 cellSpacing=0 class="width_10">
								</td>

							</tr>
						</table> <!-- Detail table - ends -->

					</td>
				</tr>
				<tr>

					<td style="width: 90%; text-align: right">
						<!-- Page 
	            	<span style="font-weight: bold">1</span> of <span style="font-size: 16px; font-weight: bold">2</span> 	           -->
					</td>
				</tr>


			</table>

			<!-- 			 <br><br><br><br><br> -->
			<table id="footer" border=0 bordercolor="" cellspacing="0"
				cellpadding="2" align="center">
				<tr>

					<td class="" colspan="10" align="center"><span
						class=footer-text> ${hdr.companyaddress}</span></td>
				</tr>
				<tr>
					<td colspan="10" align="center"><span class=footer-text><b>Tel.:</b>
							${hdr.companyphoneno}</span> <span class=footer-text><b>FAX:</b>
							${hdr.companyfaxno}</span> <span class=footer-text><b>e-mail:</b>
							${hdr.companyemail}</span></td>
				</tr>
			</table>
		</div>
		<!-- 			  <br><br><br><br><br><br> <br><br><br><br><br><br> -->
		<div class="page-break">

				<table width="100%">
					<tr>
						<td class="" colspan="10" align="center"> 
								<table border="1" width="90%" cellpadding="0" cellspacing="0"
									bgcolor="FFFFFF" bordercolor="#cccccc" align="center">
									<tr>
										<td class="gridheadercell" colspan="12">CONTAINERS
											DETAILS</td>
									</tr>
									<tr>
										<td class="gridheadercell">S.No</td>
										<td class="gridheadercell">ROTATION NO</td>
										<td class="gridheadercell">CONTAINER</td>
										<td class="gridheadercell">CUST</td>
										<td class="gridheadercell">FULL/EMPTY</td>
										<td class="gridheadercell">TYPE</td>
										<td class="gridheadercell">SLOT_SIZE</td>
									</tr>
									<c:set var="index" value="0"></c:set>
									<c:forEach var="conDtl" items="${conDtlList}" varStatus="theCount">
										<tr>
											<td class="tablespace"><span class=normal>${theCount.count}</span></td>
											<td class="tablespace"><span class=normal>${conDtl.rotationno}</span></td>
											<td class="tablespace"><span class=normal>${conDtl.containerno}</span></td>
											<td class="tablespace"><span class=normal>${conDtl.customer}</span></td>
											<td class="tablespace"><span class=normal>${conDtl.full_empty}</span></td>
											<td class="tablespace"><span class=normal>${conDtl.ctype}</span></td>
											<td class="tablespace"><span class=normal>${conDtl.size}</span></td>
										</tr>
									</c:forEach>
								</table>
					</tr>

					<tr>
						<!-- <TD class="normal" style="text-align: right">Page 2 of 2</TD> -->
						<td style="width: 90%; text-align: right">
							<!-- Page <span style="font-weight: bold">2</span> of 
			   <span style="font-size: 16px; font-weight: bold">2</span> -->
						</td>
					</tr>
				</table>
				<!-- 			 <br><br><br><br><br><br> <br><br><br><br><br><br> -->
				<table border=0 bordercolor="" cellspacing="0" cellpadding="2"
					align="center">
					<tr>

						<td class="" colspan="10" align="center"><span
							class=footer-text> ${hdr.companyaddress}</span></td>
					</tr>
					<tr>
						<td colspan="10" align="center"><span class=footer-text><b>Tel.:</b>
								${hdr.companyphoneno}</span> <span class=footer-text><b>FAX:</b>
								${hdr.companyfaxno}</span> <span class=footer-text><b>e-mail:</b>
								${hdr.companyemail}</span></td>
					</tr>
				</table>
		</div>

	</div>
</body>
</html>

