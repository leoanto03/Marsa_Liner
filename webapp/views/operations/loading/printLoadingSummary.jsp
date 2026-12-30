<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="GENERATOR" content="IBM WebSphere Studio">
<meta http-equiv="Content-Style-Type" content="text/css">
<style>
.width_5 {
	width: 5%;
}

;
.padding-spac {
	padding-top: 5px !important;
	padding-bottom: 5px !important;
}

.normal {
	padding-top: 10px;
	padding-bottom: 10px;
	padding-left: 2px;
	padding-right: 2px;
	font-family: Arial, Helvetica, sans-serif;
	font-size: 10px;
	font-style: normal;
	font-weight: normal;
	color: #000000;
	text-decoration: none;
}

.bold {
	font-family: Arial, Helvetica, sans-serif;
	font-size: 11px;
	font-style: normal;
	font-weight: bold;
	color: #000000;
	text-decoration: none;
	padding-left: 2px;
	padding-right: 2px;
	text-align: center;
}

.subcolor {
	background-color: #ffffff;
	color: #000000;
	font-family: Arial, Helvetica, sans-serif;
	font-size: 8px;
	font-style: normal;
	text-decoration: none;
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
	size: A4 landscape; /* auto is the initial value */
	margin: 2mm; /* this affects the margin in the printer settings */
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

.nowrap {
	white-space: nowrap;
}

.breakWrap {
	max-width: 200px;
	word-wrap: break-word;
}

.padding-left-0 {
	padding-left: 0px !important;
}

.padding-top-5 {
	padding-top: 5px !important;
}

.text_center {
	text-align: center;
}
</style>
</head>
<body>
	<table class="width_95" align="center" border="0" cellPadding="0"
		cellSpacing="0">
		<tr>
			<td><img border=0 src=/MARSALINER/img/marsalogo.png> <br> <br>
				<table class="width_100" border=0 cellspacing=0 cellpadding=0
					align=center>
					<tr>
						<td>
							<table height=35px border=0 cellpadding=0 cellspacing=0
								class="width_100">
								<tbody>
									<tr>
										<td colspan=30 bgcolor=#ffd06e class="text_center"><span
											class=bold><font size=3>LOADING SUMMARY REPORT</font></span></td>
									</tr>
								</tbody>
							</table>
							<table border=1 cellpadding=0 cellspacing=0 class="width_90">
								<thead>
									<tr>
										<td class='bold'>Vessel</td>
										<td class='bold'>VOYAGE</td>
										<td class='bold'>POL</td>
										<td class='bold'>POD</td>
										<td class='bold'>FPOD</td>
										<td class='bold'>SAILING DT.</td>
										<td class='bold'>Customer</td>
										<td class='bold'>Stack</td>
										<td class='bold'>SLot</td>
										<td class='bold'>Sub Slot</td>
										<td class='bold'>M20</td>
										<td class='bold'>M40</td>
										<td class='bold'>M45</td>
										<td class='bold'>D20</td>
										<td class='bold'>D40</td>
										<td class='bold'>D45</td>
										<td class='bold'>R20</td>
										<td class='bold'>R40</td>
										<td class='bold'>OOG20</td>
										<td class='bold'>OOG40</td>
										<td class='bold'>RI20</td>
										<td class='bold'>RI40</td>
										<td class='bold'>FLEXI-20</td>
										<td class='bold'>FLEXI-40</td>
										<td class='bold'>IM51-20</td>
										<td class='bold'>IM51-40</td>
										<td class='bold'>OOG SL</td>
										<td class='bold'>TOT-20'S</td>
										<td class='bold'>TOT-40'S</td>
										<td class='bold'>TOT</td>
										<td class='bold'>WEIGHT</td>
										<td class='bold'>MH40</td>
										<td class='bold'>DH40</td>
										<td class='bold'>RH40</td>
										<td class='bold'>DI20</td>
										<td class='bold'>DI40</td>
										<td class='bold'>MI20</td>
										<td class='bold'>MI40</td>
										<td class='bold'>REMARKS</td>
									</tr>
								</thead>
								<tbody>
									<c:forEach var="object" items="${approveDataList}">
										<tr>
											<td class='normal '><c:out value="${object.vessel}" /></td>
											<td class='normal nowrap'><c:out
													value="${object.voyage}" /></td>
											<td class='normal nowrap'><c:out value="${object.pol}" /></td>
											<td class='normal nowrap'><c:out value="${object.pod}" /></td>
											<td class='normal nowrap'><c:out value="${object.fpod}" /></td>
											<td class='normal nowrap'><c:out
													value="${object.sailingDate}" /></td>
											<td class='normal nowrap'><c:out
													value="${object.mloName}" /></td>
											<td class='normal nowrap'><c:out value="${object.stack}" /></td>
											<td class='normal nowrap'><c:out
													value="${object.slotName}" /></td>
											<td class='normal nowrap'><c:out
													value="${object.subSlot}" /></td>

											<td class='normal nowrap'><c:out value="${object.m20}" /></td>
											<td class='normal nowrap'><c:out value="${object.m40}" /></td>

											<td class='normal nowrap'><c:out value="${object.m45}" /></td>
											<td class='normal nowrap'><c:out value="${object.d20}" /></td>
											<td class='normal nowrap'><c:out value="${object.d40}" /></td>

											<td class='normal nowrap'><c:out value="${object.d45}" /></td>
											<td class='normal nowrap'><c:out value="${object.r20}" /></td>
											<td class='normal nowrap'><c:out value="${object.r40}" /></td>
											<td class='normal nowrap'><c:out value="${object.OOG20}" /></td>

											<td class='normal nowrap'><c:out value="${object.OOG40}" /></td>
											<td class='normal nowrap'><c:out value="${object.rI20}" /></td>
											<td class='normal nowrap'><c:out value="${object.rI40}" /></td>
											<td class='normal nowrap'><c:out
													value="${object.flexi20}" /></td>
											<td class='normal nowrap'><c:out
													value="${object.flexi40}" /></td>

											<td class='normal nowrap'><c:out value="${object.im20}" /></td>
											<td class='normal nowrap'><c:out value="${object.im40}" /></td>
											<td class='normal nowrap'><c:out
													value="${object.oogslotLoss}" /></td>
											<td class='normal nowrap'><c:out
													value="${object.total20}" /></td>
											<td class='normal nowrap'><c:out
													value="${object.total40}" /></td>

											<td class='normal nowrap'><c:out
													value="${object.totalTues}" /></td>
											<td class='normal nowrap'><c:out
													value="${object.weight}" /></td>
											<td class='normal nowrap'><c:out value="${object.mH40}" /></td>
											<td class='normal nowrap'><c:out value="${object.DH40}" /></td>
											<td class='normal nowrap'><c:out value="${object.rH40}" /></td>

											<td class='normal nowrap'><c:out value="${object.dI20}" /></td>
											<td class='normal nowrap'><c:out value="${object.dI40}" /></td>
											<td class='normal nowrap'><c:out value="${object.mI20}" /></td>
											<td class='normal nowrap'><c:out value="${object.mI40}" /></td>
											<td class='normal breakWrap'><c:out
													value="${object.REMARKS}" /></td>
										</tr>

									</c:forEach>

								</tbody>

							</table>
						</td>
					</tr>
				</table></td>
		</tr>
	</table>
</body>
</br>
<table border=0 cellPadding=2 cellSpacing=0 class="width_100">

	<tr>
		<td class="text_center"><span class="normal">BUILDING NO.4, THIRD FLOOR, BAY SQUARE, BUSINESS BAY,DUBAI, UAE<br>Tel.:
				 04 2 105105 Fax :  04 2 105106 
				e-mail: support@paragondynamics.in<br>
			<br>
		</span></td>

	</tr>
</table>
</html>