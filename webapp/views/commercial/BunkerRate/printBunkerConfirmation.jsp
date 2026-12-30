<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<html>
<head>
	<c:set var="objectBunkerConfirm" value="${bunkerConfirmList}" />
	<c:set var="currentDate" value="<%=new java.util.Date()%>" />
	<c:set var="locationName" scope="session" value="DUBAI" />
	<c:set var="locationName1" scope="session" value="SINGAPORE" />
	<c:set var="locationName2" scope="session" value="AMERICA" />
	<c:set var="locationName3" scope="session" value="MUMBAI" />
<style type="text/css">
.container {
	font-size: 13px;
	font-family: BOOKMAN OLD STYLE;
}

.lable {
	font-family: Bookman OLD style;
	font-size: 14px;
	font-weight: bold;
	font-style: normal;
	text-align: right;
	width: 20%;
	padding-right: 10px;
}

.disp {
	font-family: Bookman OLD style;
	font-size: 13px;
	font-weight: normal;
	font-style: normal;
	text-align: left;
	width: 50%;
	padding-left: 10px;
	border-bottom-color: black;
	border-bottom: thin;
	border-bottom-style: solid;
}

.dtl {
	font-family: BOOKMAN OLD STYLE;
	font-size: 13px;
	font-weight: bold;
	text-align: center;
	padding-left: 10px;
	text-transform: capitalize;
}

hr {
	width: 50%;
	height: 10%;
	text-align: left;
	vertical-align: top;
}
.width_100 {
	width: 100%;
}
.width_90{
	width: 90%;
}
.width_95{
	width: 95%;
}
.width_80{
	width: 80%;
}
.width_60{
	width: 60%;
}
.width_50 {
	width: 50%;
}
.width_40 {
	width: 40%;
}
.width_30{
	width: 30%;
}
.padding-right-35{
    padding-right: 35px;
}
.padding-right-45{
    padding-right: 45px;
}
 .padding-top-10{
 	padding-top: 10px;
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

.sign {
	width: 50%;
	border-top-color: black;
	border-top: thin;
	border-top-style: solid;
}
.margin-bottom-10p{
    margin-bottom: 10px;
}
/* .footer{
    width: 100%;
    position: fixed;
    bottom: 0px;
} */
.footer-text{
    font-family: Arial, Helvetica, sans-serif;
    font-size: 8pt;
    font-style: normal;
    font-weight: normal;
    color: #000000;
    text-decoration: none;
}
.note-contents{
	font-family:"bookman old style"; 
	border: 0; 
	overflow: auto; 
	font-style: italic;
	font-weight: normal;
	font-size: 10px;
}
.footer-company-details{
font-family: "bookman old style"; 
border: 0; 
overflow: auto; 
font-weight: normal; 
font-size: 10px; 
line-height: 1.5em;
}
/* .print+.print {
    page-break-before: always;
} */

@page {
	size: A4; /* auto is the initial value */
	margin: 0mm; /* this affects the margin in the printer settings */
}
@media print {
    html, body {
	    width: 210mm;
	    height: 297mm;
	 }
	 a[href]:after {
	    content: " (" attr(href) ")";
	 }
	 .page-break  {page-break-before: always;}
}
 .page {
	      width: 210mm;
   		  height: 297mm;
	        
	        padding: 10px;
	        size: 7in 9.25in;
 		    /* margin: 27mm 16mm 27mm 16mm; */
	      /*   margin: 10mm auto 10mm auto; */
	      
	        border-radius: 5px;
	        background: white;
	    }
  
	  /* table { page-break-inside:auto } */
    tr    { page-break-inside:avoid; page-break-after:auto }
    
	    #footer {
		        width: 85%;
			    margin: 0 auto;
			    position: absolute;
			    bottom:0;
		  }
    /* tfoot { display:table-footer-group } */

</style>
<title>${objectBunkerConfirm.bunkerConfirmRefNo}_${objectBunkerConfirm.vesselName}</title>
</head>
<body>
	<div class="page">
			<table border="0" class="width_90" cellpadding="0" cellspacing="0" bgcolor="FFFFFF" bordercolor="#cccccc" align="center">
				<tr>
					<td><c:if
							test="${locationName == objectBunkerConfirm.companyLocation}">
							<img class="width_50" src="/MARSALINER/img/marsalogo.png">
						</c:if> <c:if
							test="${locationName1 == objectBunkerConfirm.companyLocation}">
							<img class="width_50" src="/MARSALINER/img/marsalogo.png">
						</c:if> <c:if
							test="${locationName2 == objectBunkerConfirm.companyLocation}">
							<img class="width_50" src="/MARSALINER/img/America_logo.jpg">
						</c:if> <c:if
							test="${locationName3 == objectBunkerConfirm.companyLocation}">
							<img class="width_50" src="/MARSALINER/img/marsalogo.png">
						</c:if></td>
				</tr>
			</table><br>
			
			<table align="center" class="width_100 margin-bottom-10p" cellspacing="0" cellpadding="0" border="0">
				<tbody>
					<tr>
						<td>
							<table border="0" class="width_90" align="center" cellspacing="0" cellpadding="8">
								<tbody>
									<tr>
										<td class="text_center" colspan="3"><span
											style='font-family: BOOKMAN OLD STYLE; font-size: 18px; font-weight: bold; text-decoration: underline;'>BUNKER
												CONFIRMATION </span></td>
									</tr>
									<tr>
										<td class="container text_center">Bunker Confirmation
											No.:&nbsp;<b>${objectBunkerConfirm.bunkerConfirmRefNo}</b>
										</td>

									</tr>
									<tr>
										<td class="container text_right">Date:&nbsp;<b>${objectBunkerConfirm.qdate}</b>
										</td>
									</tr>
									<tr>
										<td align="left" colspan="3" class="container"
											style='font-weight: bold'><i>We hereby confirm</i></td>
									</tr>
								</tbody>
							</table>
						</td>
					</tr>
					<tr>
						<td>
							<table border="0" class="width_90" align="center" cellpadding="4"
								cellspacing="2">
								<tbody>
									<tr>
										<td class="lable">To:</td>
										<td class="disp">${objectBunkerConfirm.supplierName}</td>
									</tr>
									<tr>
										<td class="lable">Attention:</td>
										<td class="disp">${objectBunkerConfirm.vendorContPerson}</td>
									</tr>
									<tr>
										<td class="lable">Email:</td>
										<td class="disp">${objectBunkerConfirm.vendorEmail}</td>
									</tr>
									<tr>
										<td class="lable">Vessel Name:</td>
										<td class="disp">${objectBunkerConfirm.vesselName}</td>
									</tr>
									<tr>
										<td class="lable">Port:</td>
										<td class="disp">${objectBunkerConfirm.portName}</td>
									</tr>
									<tr>
										<td class="lable">Supply Date:</td>
										<td class="disp width_100">
											<span class="width_50 padding-right-35">${objectBunkerConfirm.supplyDate}</span>
											<span class="width_50 lable">To :</span>
											<span>${objectBunkerConfirm.supplyToDate}</span>
										</td>											
									</tr>									
								</tbody>
							</table>
						</td>
					</tr>
					<tr class="padding-top-10">
						<td border="0"><br>
							<table border="1" class="width_90" align="center" cellpadding="4" cellspacing="0">
								<thead>
									<tr>
										<td class="dtl">PRODUCT</td>
										<!-- <td class="dtl">GRADE</td> -->
										<td class="dtl">QUANTITY <BR>(MT)
										</td>
										<td class="dtl">PRICE <BR>(USD/MT)
										</td>
										<td class="dtl">TOTAL PURCHASE</td>
									</tr>
								</thead>
								<tbody>
									<c:forEach var="bunkerDetailList"
										items="${objectBunkerConfirm.bunkerConfirmList}">
										<tr>
											<td class="dtl">${bunkerDetailList.bunkerTypeName }</td>
											<%-- <td class="dtl">${bunkerDetailList.grade}</td> --%>
											<td class="dtl">${bunkerDetailList.quantity }</td>
											<td class="dtl">${bunkerDetailList.bunkerTypeRate }</td>
											<td class="dtl" style="text-align: right !important;">${bunkerDetailList.totalRate}</td>
										</tr>
									</c:forEach>
									<tr>
										<td colspan="3" class="dtl">Total</td>
										<td class="dtl" style="text-align: right !important;">${objectBunkerConfirm.grandTotal }
										</td>
									</tr>
								</tbody>
							</table>
						</td>
					</tr>
				</tbody>
			</table>
			
			<table align="center" class="width_100 margin-bottom-10p" cellspacing="0" cellpadding="0" border="0">
				<tbody>
					<tr>
						<td>
							<table class="width_90" align="center" cellspacing="0"  cellpadding="2" border="0">
								<tbody>
									<tr>
										<td align="left" style='font-family: bookman old style; font-weight: bold; font-size: 13px'>
										REMARKS :</td>
									</tr>
									<tr>
										<!-- <td><textarea rows="3" cols="67" style='border: 0; overflow: auto; resize:none; font-family: "bookman old style"'
												title="Enter the Remarks"></textarea></td> -->
										<td align="left">
										<span class="note-contents">
										1. We need the payment confirmation from the physical supplier before we can remit the funds (for trader).<br>
										2. The bunker sample will be taken from the receiving vessel's manifold<br>
										3. Any quality dispute, sample will be tested in any mutually agreed reputable lab.  The bunker sample retained by our vessel will be tested (joint testing) or from barge sample but with receiving vessel's counterseal.  The result will be final and binding.<br>
										4. A competent surveyor will be supervising the bunker supply by checking the quantity and quality, will sound the supplying barge and the receiving vessel before and after the supply.<br>
										5. All the samples to be mentioned in the BDN which has to be signed by both Chief Engineer.<br>
										6. Supplier to comply with Marpol Annex VI regulation.<br>
										7. Supplier to provide MSDS as per MARPOL Annex.<br>	 
											 </span></td>
									</tr>
								</tbody>
							</table>
						</td>
					</tr>
					<!-- <tr>
						<td>
							<table class="width_90" align="center" cellspacing="0"
								cellpadding="10" border="0">
								<tbody>
									<tr>
										<td align="left"
											style='font-family: bookman old style; font-size: 10px; font-weight:bold;'>NOTE:</td>
									</tr>
									<tr>
										<td align="left">
										<span class="note-contents">
										---&gt; Original BDN/BDR is required to process the payment.<br>
										---&gt; Bunker sample will be taken from the receiving vessel's manifold; All the samples to be mentioned
											in the BDN which has to be signed by both Chief Engineers.<br>
										---&gt; If any quality dispute arises,the bunker sample retained by our vessel will be tested again and the
											results will be final and binding. Sample will be tested in any mutually agreed reputable lab.<br>
										---&gt;	Vessel schedule is subject to change.	 
											 </span></td>
									</tr>
								</tbody>
							</table>
						</td>
					</tr> -->
					<tr>
						<td>
							<table class="width_30" align="right" border="0">
								<tbody>
									<!-- <tr>
										<td class="width_100" align="center" style="position: relative; top:12px;">
												<img class="width_100" src="/MARSALINER/img/simaCompany/RameshSignature.jpg" />
										</td>
									</tr>
									<tr>
										<td class="width_100" align="center">
											<span class="lable">
							   					-----------------------------------------
											</span>
										</td>
									</tr> -->
									<tr>
										<td class="width_100" align="center">
											<span class="lable">
							   					Administrator
											</span>
										</td>
									</tr>
									<tr>
										<td class="width_100" align="center">												
											<span class="lable">
						  						Deputy Manager - Commercial
											</span>
										</td>
									</tr>
								</tbody>
							</table>
						</td>
					</tr>
				</tbody>
				 <tfoot class="footer">
				    <tr>
						<td align="center" valign="bottom"><br><br><br><br>
							<span class="footer-company-details">${objectBunkerConfirm.companyaddr}<br>
								Tel.:${objectBunkerConfirm.companyphno}&nbsp;FAX:${objectBunkerConfirm.companyfaxno}&nbsp;
								e-mail : <span style="text-transform: lowercase;text-decoration: underline;">${objectBunkerConfirm.companymail}</span><br> &nbsp;
								Website:www.marsaocean.com&nbsp;
						</span>
						</td>
					</tr>
				  </tfoot>
			</table>
		</div>
	</body>
</html>