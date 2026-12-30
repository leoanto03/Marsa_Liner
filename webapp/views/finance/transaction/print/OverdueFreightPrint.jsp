<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>

<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="GENERATOR" content="IBM WebSphere Studio">
<meta http-equiv="Content-Style-Type" content="text/css">


<title>Marsa Ocean-Debit Note</title>
<style>
body {
    background-color: #FFFFFF;
    color: #333366;
    font-family: 'Times New Roman';
}
.form-horizontal{
  margin-right: -15px;
  margin-left: -15px;
}
.padding-20p{
    padding: 20px;
}
.padding-top-10{
	padding-top: 10px;
}
.padding-left-5{
	padding-left: 5px;
}
.padding-5p{
	padding: 5px;
}

.padding-top-30{
	padding-top: 30px;
}
.line-height-23p{
line-height: 23px;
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
.footer{
    width: 100%;
    position: fixed;
    bottom: 0px;
}
.footer-text{
    font-family: Arial, Helvetica, sans-serif;
    font-size: 8pt;
    font-style: normal;
    font-weight: normal;
    color: #000000;
    text-decoration: none;
}
.header-bg{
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
.bold{
font-weight:bold;}

.company-for-seal{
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

.gridheadercell {
	color: #000000;
	background: #ffe6a2;
	text-align: center;
	FONT-FAMILY: Arial;
	FONT-SIZE: 8pt;
	padding: 2px;
	font-weight: bold;
}


</style>
</head>
	<body>
		<c:set var="object1" value="${receiptVoucherList}" />
	 <c:set var="usrnameObject" value="${userName}" />	 
		<c:set var="payercountry" value="${payerIndia}" />
	
		
		<table class="width_100" height="100%" align="center" border="0" cellPadding="0" cellSpacing="0">
			<tr>
				<td>
				<br>
			<br>
			<table border="0" width="100%" cellpadding="0" cellspacing="0" bgcolor="FFFFFF" bordercolor="" align="center">		
				<tr>
					<td><img src='/MARSALINER/img/marsalogo.png'/>'</td>
				</tr>
				
			</table>
			<%-- <c:if test="${object1.debitNoteNo.contains('SIDR')}">
					<span class=normal><b>GST Reg. No.: </b> </span>
				</c:if> <br> --%>
				<br>
				<font size="4" face="arial"><b>OverDue Freight Collection</b></font>
					
				<p>
				<table width=100% align="center" border="0" cellPadding="0" cellSpacing="0">
					<tr>
						<td width=24% height=100%>
							<table width=100% align="left" border="1" height=100%  bordercolor="" cellPadding="0" cellSpacing="0">
								<tr>
									<td valign="top" class="tablespace padding-5p">
										<span class="normal bold">
											<font class="bold" face="arial" size="2"> ${object1.accountName} ,</font><br>
											<font  face="arial" size="2">${object1.vendoraddress}${object1.vendoraddress1}</font><br><br>									
											<font face="arial" size="2"> Telephone: ${object1.vendoretel} | Fax: ${object1.vendorfax} </font><br>
											<font class="" face="arial" size="2"> Email: ${object1.vendoremail}</font><br>
											<!-- companyName, company address, phoneno, fax -->
											
											<c:if test="${object1.accountName.contains('NEPCON SHIPPING LLC')}">
													<!-- <tr>
														<td width=25% align=left> -->
														<span class=normal><b> &nbsp;VAT Reg. No.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </b></span>
														<!-- </td><td> -->
														<span class=normal><b>   :   </b></span><!-- </td>
													</tr> -->
												</c:if>
										</span>
									</td>
								</tr>
							</table>
						</td>
						<td width=2% height=100%><br>
						</td>
						<td width=24% height=100%>
							<table width=100% align="left" border="1" height=100%  bordercolor="" cellPadding="0" cellSpacing="0">
								<tr>
									
									<td valign="top" class="padding-left-5"><span class="normal">
										<b>Voucher No :  ${object1.voucherNo}<br>
										Date : ${object1.cbReceiptDate}<br>
									
        										Reference.From : ${object1.receivedFrom}<br>
										 Account:${object1.accountName}
											Agent: ${object1.subAccountName}
											Desc: ${object1.narration}
										 <%--  <c:if test="${vesselVoyageWithInvoiceNo.vesselvoyagelist.size() < 2 }" >										
									 <c:forEach	var="obkk" items="${vesselVoyageWithInvoiceNo.vesselvoyagelist}">						    
										Voyage : ${obkk.vesselName}<br> 
									    Vessel : ${obkk.voyage}<br><br>
									    </c:forEach>
									    </c:if> --%>
									   <%--  <c:if test="${vesselVoyageWithInvoiceNo.vesselvoyagelist.size() >1 }" >
								    	Voyage :  <br> 
									    Vessel : <br> 
									    </c:if> --%>
									   <!--  &nbsp;BL No. :  BL No
									    	&nbsp;Sailing Date :&nbsp; Fetch slDate - sailing date<br>
									    	&nbsp;Exchange Rate :&nbsp; fetch exchange Rate  -->
										</b></span>
									</td>							
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td colspan="3"><br>
						</td>                  
					</tr>
					<tr>
						<td colspan="4">
							<table class="table table-striped b-t b-light" align="left" border="1"  bordercolor="" cellPadding="0" cellSpacing="0" width=100%>
								<thead>					
									<tr class="description1">
										<th class="width_50" height="10" align="center"  style="border-right: 0pt;"><span class="bold">Description of Charges</span></th>
										<!-- <th class="width_20" align="center"><span class="bold">Sub Account</span></th>		 -->					
										<th class="width_25" height="10" align="center" nowrap="nowrap"  style="border-right: 0pt;"><span class="bold"> Amount (${object1.currency})</span></th>
										<th class="width_25" height="10" align="center" nowrap="nowrap" style="border-right: 0pt;"><span class="bold"> Amount (${object1.companyCurrency})</span></th>
										
									</tr>
								</thead>
								<tbody>
									<tr  border="0">
										<td colspan="4" class="width_60" height="10" align="left" valign="top" class="tablespace"  style="border-right: 0pt;">
												<span class="normal"><b>Subject :   ${object1.narration}</b></span>
										</td>												
									</tr>	
									<c:forEach var="ob" items="${receiptVoucherList.cshBankDetail}" varStatus="status" > 
										<tr class="description">
											<td class=" width_50" align="left" valign="top" height="10"  style="border-right: 0pt;">
												<span class=normal>
												<font face="arial" size="2"> Sub Group Code:- ${ob.subgroupcode}  </font><br>
												<font class="bold" face="arial" size="2">${ob.subGroupAcctName}</font><br>									
												<font face="arial" size="2"> Account Code:- ${ob.acctHeadCode}</font><br>
												<font face="arial" size="2"> Sub Account Code:- ${ob.subAccountName}</font><br>
												<font class="bold" face="arial" size="2">${ob.acctName}</font><br>
												<font class="bold" face="arial" size="2"> Narration:- ${ob.shortDetail}</font>
												<%-- <c:forEach var="obb" items="${vesselVoyageWithInvoiceNo.vesselvoyagelist[status.index]}"> --%>
												<%-- <font class="bold" face="arial" size="2"> Vessel:- ${vesselVoyageWithInvoiceNo.vesselvoyagelist[status.index].vesselName} </font>
												<font class="bold" face="arial" size="2"> Voyage:- ${vesselVoyageWithInvoiceNo.vesselvoyagelist[status.index].voyage}</font> --%>
												<%-- </c:forEach> --%>
												</span>
											</td>
											
											<%-- <td class="subcolor width_20 text-wrap" align="left"  valign="top" nowrap="nowrap">
												<font class="bold" face="arial" size="2">${ob.subAcctName}</font>
											</td> --%>
											
				
											<td class="subcolor width_25" align="right" height="10" nowrap="nowrap"  style="border-right: 0pt;">
											<span class="normal"> 
											${ob.tcamount} 
											</span></td>
											<td class="subcolor width_25" align="right" height="10" nowrap="nowrap" style="border-right: 0pt;"><span class="normal"> 
											${ob.bcamount} 
											</span></td>
										</tr>
										<tr class="description blank_row">
								            <td bgcolor="#FFFFFF" colspan="" height="10"  style="border-right: 0pt;">&nbsp;</td>
								            <td bgcolor="#FFFFFF" height="10"  style="border-right: 0pt;">&nbsp;</td>
								            <td bgcolor="#FFFFFF" height="10"  style="border-right: 0pt;">&nbsp;</td>
								    	</tr>
									</c:forEach>
									
									<tr class="description">
											<td class="width_70 normal" height="150" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
											<td class="width_25 normal" height="150" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
											<td class="width_25 normal" height="150" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>	
									</tr>						
										<tr>
											<td class="width_50" align="right" valign="top" style="border-right: 0pt;">
											</td>											
											<td class="width_25" align="right" style="border-right: 0pt;">
												<span class="normal"><b><!-- total TC Amount -->
												${object1.tcAmountHdr}</b></span>
											</td>
											<td class="width_25" align="right">
												<span class="normal"> <b> <!-- total BC Amount (USD) -->  
												${object1.bcAmountHdr}</b></span></td>
										</tr>
								</tbody>		
							</table>					
						</td>
					</tr>
				</table>
				</td>
			</tr>
			<tr>
				<td align="left" class="tablespace"><span class="normal"><b>E and O.E.</b><br>
				<!-- Fetch TC Amount in words --> ${object1.totalTCAmountInWords}<br>
				<!-- Fetch BC Amount (USD) in words --> ${object1.totalBCAmountInWords} </span></td>
			</tr>
			
			<td>
			
			
			
			
			
			<br><br><br>
			<table class="table table-striped b-t b-light dotted-border" width=100% border="1" bordercolor="" cellspacing="0" cellpadding="2" align="center">
							<thead>					
								<tr>
									<th class="width_15 dotted-border" align="center"><span class="bold">Invoice No</span></th>
									<th class="width_30 dotted-border" align="center"><span class="bold">Received TC Amount</span></th>
									<th class="width_30 dotted-border" align="center"><span class="bold">Received BC Amount</span></th>
								</tr>
							</thead>
							<tbody>
							<c:forEach  var="objDet" items="${receiptVoucherList.cbInvoiceDtl}">							    
								<tr>
									<td class="subcolor width_15 dotted-border" align="left" valign="top" ><span class="normal"> 
									${objDet.invoiceNo}
									</span></td>
									<td class="subcolor width_30 dotted-border" align="right" valign="top">
										<font face="arial" size="2">${objDet.receivedAmount}</font>
									</td>	
									<td class="subcolor width_30 dotted-border" align="right" valign="top">
										<font face="arial" size="2">${objDet.receivedAmountUSD}</font>
									</td>							
								</tr>							  
							</c:forEach>
							
							</tbody>
						</table>
						<table class="width_100">
							<tr class="no-border">
								<td class="no-border" align="center"><font face="arial" size=3> ${usrnameObject} <!-- User Name --></font></td>
								<td class="no-border" align="center"><br></td>
							</tr>	
							<tr class="no-border">							
								<td class="no-border" align="center">________________________<br><font face="arial" size="2">Prepared By</font></td>		
								<td class="no-border" align="center">________________________<br><font face="arial" size="2">Approved By</font></td>
								<td class="no-border" align="center">________________________<br><font face="arial" size="2">Receiver Signature</font></td>
							</tr>
							
							<tr class="no-border">
								<td class="padding-top-10 no-border"" colspan="10" align="center"><span class=footer-text> ${object1.companyAddress}</span></td>
							</tr>
							<tr class="no-border">
								<td class="no-border" colspan="10" align="center">
									<span class="footer-text no-border"><b>Tel.:</b> ${object1.companyPhoneNo}</span>
									<span class="footer-text no-border"><b>FAX:</b> ${object1.companyFaxNo}</span>
									<span class="footer-text no-border"><b>e-mail:</b> ${object1.companyEmail}</span>
								</td>
							</tr>
						</table>
			<%-- <table align ="right" class="width_100" border=0 cellspacing=0 	cellpadding=0>
				<tr>
														<td class="normal">&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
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
														
														&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<b>FOR MARSALINER OCEAN SHIPPING LLC</b> </td>
													</tr>
													
													
													
										<tr>
			<td align="left" class="tablespace"><span class="normal"><br>
					<font style="font-style: italic;"><b>Note:<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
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
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			
																												
													
					
					
					
					
				<b>	${object1.createdUser}</b><br> IN
							CASE OF ANY DISCREPANCIES , PLEASE NOTIFY WITHIN 10 DAYS FROM THE
							DATE OF RECEIPT
							
							</b>
							</font>
							</span>
							</td>
							</tr>
							</table> --%>
					
	
					<%-- </b>&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;${object1.createdUser}</font> </span></td>
		</tr>			
												</table>
											</td>
			 --%>
			<!-- <tr>
				<td><span class="normal"><br>		
				<b><u>BANK DETAILS</u></b></span></td>
			</tr> -->
			
	<%-- <table border="1" width="90%" cellpadding="0" cellspacing="0"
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
	</table> --%>
			
	</body>
</html>


