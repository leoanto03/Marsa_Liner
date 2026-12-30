<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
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

.padding-top-50 {
	padding-top: 50px;
}

.padding-top-40 {
	padding-top: 40px;
}

.padding-top-90 {
	padding-top: 90px;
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

.padding-top-20 {
	padding-top: 20px;
}

.padding-top-10 {
	padding-top: 10px;
}

.bank-details {
	border-left-width: 0px;
	border-right-width: 0px;
	border-top-width: 0px;
	border-bottom-width: 0px;
	border: black;
}

.footer-details {
	font-family: "bookman old style";
	border: 0;
	overflow: auto;
	font-weight: normal;
	font-size: x-small;
	line-height: 1.5em;
}
</style>
</head>
<body marginheight=0 marginwidth=0 topmargin=0 leftmargin=0
	style="background-color: white">
	<c:set var="object1" value="${phcInvoiceList}" />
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


	<table align="center" border="0" cellPadding="0" cellSpacing="0"
		width="95%" height="90%">

		<tr>
			<td><br>
				<table border="0" class="width_100" cellpadding="0" cellspacing="0"
					bgcolor="FFFFFF" bordercolor="#cccccc" align="center">
					<tr>
						<td><img src="/MARSALINER/img/marsalogo.png"> <br> <br>

							<span class=normal><b>GST Reg. No.: </b></span></td>
					</tr>

				</table> <br>

				<table class="width_100" align="center" border="0" cellPadding="0"
					cellSpacing="0">
					<tr>
						<td><font face="arial" size="4"><b>CREDIT NOTE</b></font></td>
					</tr>
					<tr>
						<td width="24%">
							<TABLE align=left border="1" cellPadding="2" cellSpacing="0"
								width=100%
								style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">
								<TR>

									<TD align=left height="100%" style="padding-top: 14px;"><span
										class="normal"><b> ${object1.sfpayername }<br>

												${object1.sfpayeraddress} <br>
												${object1.sflocationName} <br> Fax No
												:${object1.sfpayfax}<br> Tel
												No:${object1.sfcompanyPhoneNo} <br> <br>
										</b></span></td>

								</tr>
							</table>
						</td>

						<td width="2%" style="width: 0% !important;">&nbsp;</td>

						<td width="24%" height="100%">
							<table align=left border="1" cellPadding="2" cellSpacing="0"
								width=100% height="100%"
								style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">
								<TR>


									<TD align=left height="100%">
										<table width=100% border="0" cellpadding="0" cellspacing="0"
											height="100%"
											style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">
											<%-- <tr>
												<td width=25% align=left><span class=bold>Customer</span></td>
												<td><span class=bold>: ${object1.sfcustomername}
												</span></td>
											</tr> --%>
											<tr>
												<td width=25% align=left><span class=bold>Credit
														Note Number</span></td>
												<td><span class=bold>: ${object1.sfinvoiceno}</span></td>
											</tr>
											<tr>
												<td width=25% align=left><span class=bold>Ref CN
														no</span></td>
												<td><span class=bold>: ${object1.safeeninvoice}</span></td>
											</tr>
											
											<tr>
												<td width=25% align=left><span class=bold>Ref Invoice No</span></td>
												<td><span class=bold>: ${object1.refinv}</span></td>
											</tr>
											
											<tr>
												<td width=25% align=left><span class=bold>Cn Date</span></td>
												<td><span class=bold>: ${object1.creditnotedate} </span></td>
											</tr>

											<tr>
												<td width=25% align=left><span class=bold>Inv.
														Date</span></td>
												<td><span class=bold>: ${object1.sfinvdate} </span></td>
											</tr>
											<tr>
												<td width=25% align=left><span class=bold>Vessel</span></td>
												<td><span class=bold>: ${object1.sfvessel}</span>
											</tr>
											<tr>
												<td width=25% align=left><span class=bold>Voyage</span></td>
												<td><span class=bold>: ${object1.sfvoyage} </span>
											</tr>

											<%-- <tr>
												<td width=25% align=left><span class=bold>B/L No</span></td>
												<td><span class=bold>: ${object1.sfblno}</span></td>
											</tr> --%>

											<%-- <tr>
												<td width=25% align=left><span class=bold>Sailing
														Date</span></td>
												<td><span class=bold>: ${object1.sfsailingdate}</span></td>
											</tr> --%>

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
						<td class="padding-top-5" colspan="3">
							<table align="left" border="1" cellPadding="2" cellSpacing="0"
								class="width_100">
								<thead>
									<tr>
										<th class="width_70" height="10" valign="top"><span
											class=normal><b>Description of Charges</b></span></th>

										<th class="width_15" align="center" height="10" valign="top"><span
											class=normal><b>BC Amount (${object1.sfcompanyCurrency}) </b></span></th>
										<th class="width_15" align="center" height="10" valign=top><span
											class=normal><b>TC Amount (SGD)</b></span></th>
									</tr>
								</thead>
								<tbody>
									<!-- phcInvQtyDescList -->
									<c:forEach var="ob" items="${phcInvoiceList.safeeninvQtyList}"
										varStatus="theCount">

										<tr class="description">
											<td class="width_70" height="10" align=left valign="top"
												style="border-right: 0pt;"><span class="normal">
													<c:if test="${theCount.count == 1}">
														<b>Subject:${object1.sfsubject} </b>
														<br>
														<br>
													</c:if> <b>Narration:</b><br>
													<c:out value="${ob.narration}" /><br><br> <b>Veesel:
												</b> <c:out value="${ob.vesselid}" /> <br>
												<b>Voayge: </b> <c:out value="${ob.voyage}" /> <br>
												<b>Sector: </b> <c:out value="${ob.sector}" />

											</span></td>





											<td class="width_15 normal" width=15% height="10"
												style="border-right: 0pt;" align="right" >
												<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${ob.bcamount}" />
											</td>
											<td class="width_15 normal" height="10" align="right"
												><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${ob.tcamount}" /></td>
										</tr>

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
								</tbody>
								<tfoot>
									<tr height=10>



										<td class="width_60" align=left class="width_70" valign=top><span
											class=normal><b>Zero Rated GST@ 0%</b></span></td>

										<td class="width_15" class="width_15" align="right" valign=top><span
											class=normal><b> 0</b></span></td>
										<td class="width_15" align="right" valign=top><span
											class=normal><b> 0 </b></span></td>
									</tr>

									<tr height=10>
										<td class="width_70" align=left class="width_70" valign=top><span
											class=normal><b> Exchange Rate:
													${object1.sfexchangerate} &nbsp;&nbsp;Total </b></span></td>

										<td class="width_15" class="width_15" align="right" valign=top><span
											class=normal><b> <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalbc}" /></b></span></td>
										<td class="width_15" align="right" valign=top><span
											class=normal><b> <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totaltc}" /> </b></span></td>
									</tr>
								</tfoot>
							</table>
						</td>
					</tr>
				</table></td>
		</tr>
		<tr>
			<td><span class=normal><b>E &amp;O.E.</b> <br> <c:out
						value="${object1.bcamountWords}" /><br> <c:out
						value="${object1.tcamountWords}" /><br> </span></td>
		</tr>
		<tr>
			<td>
				<table align="center" border="0" cellPadding="0" cellSpacing="0"
					class="width_95">
					<tr>
						<td align=left><br> <span class="note_hdr">Note:
								IN CASE OF ANY DISCREPANCIES ,PLEASE NOTIFY WITHIN 10 DAYS FROM
								DATE OF RECEIPT</span></td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td>
				<table align="center" border="0" cellPadding="0" cellSpacing="0"
					class="width_95 padding-top-20 bank-details" height="100%">
					<tr>
						<td><span class=normal class="text_decoration"><b><u>BANK
										DETAILS</u> : </b></span></td>
						<td class="bold text_right">Marsa Shipping Pte Ltd.</td>
					</tr>
					<tr>
						<td class="bold text_right"><br> <span
							style="display: flex; justify-content: flex-end; width: 150%; margin-left: 102%;">${object1.invCreatedUser}</span><br></td>
					</tr>
				</table>
			</td>
		</tr>
		<br>
		<tr>
			<td class="padding-top-10">
				<table align=center border="0" cellPadding="0" cellSpacing="0"
					style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">
					<tr>
						<td width="1%">
							<table align="center" border="1" cellPadding="0" cellSpacing="0"
								height="150%"
								style="border-left-width: 0px; border-right-width: 10px; border-top-width: 10px; border-bottom-width: 0px; border: black;">



							</table>
						</td>

					</tr>

					<!-- emd -->

				</table>
			</td>
		</tr>
	</table>
	<table align="center">


		<tr>
			<td colspan="2" align="center"><br> <br> <span
				style='font-family: "bookman old style"; border: 0; overflow: auto; font-weight: normal; font-size: x-small; line-height: 1.5em;'>600
					North Bridge Road, #09-06/07/08 Parkview Square, Singapore 188778 <br>Tel:
					+65 69043326&nbsp;FAX: +65 69043325&nbsp;<br> Email:
					support@paragondynamics.in&nbsp;Website:www.marsaocean.com&nbsp;
			</span></td>
		</tr>
	</table>
	<br>
</body>
</html>
