<%@ taglib uri='http://java.sun.com/jsp/jstl/core' prefix='c'%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="security"%>
<%@ page contentType="text/html; charset=UTF-8" %>
<script type="text/javascript" src="js/vendor/crypto-js.js"></script>
<jsp:useBean id="date" class="java.util.Date" />
<html lang="en" data-ng-app="app" class="ng-scope">
<head>
<meta charset="utf-8">
<title>WAVES</title>
<link rel="icon" type="image/jpg" sizes="32x32" href="https://80.227.247.14:8041/MARSALINER/img/MARSALINER/ParagonLogo.png">
<meta name="description"
 content="app, web app, responsive, responsive layout, admin, admin panel, admin dashboard, flat, flat ui, ui kit, AngularJS, ui route, charts, widgets, components">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1">
<!-- <link rel="stylesheet" href="css/loginstyles.min.css" type="text/css"> -->
<%-- <%@include file="loginstyles.jsp"%> --%>
<link rel="stylesheet" href="../css/bootstrap.css" type="text/css">
<link rel="stylesheet" href="../css/font-awesome.min.css" type="text/css">
<link rel="stylesheet" href="../css/simple-line-icons.css" type="text/css">
<link rel="stylesheet" href="../css/app.css" type="text/css">
<link rel="stylesheet" href="../css/main.css" type="text/css">
<style>
#login-box {
	position: absolute;
	width: 1000px;
	margin: 0 auto;
	left: 50%;
	background: #ffffff;
	opacity : 0.9;
	padding: 0px 22px 0px 24px;
	border-radius: 20px 0 0 0;
	-webkit-border-radius: 20px 0 0 0;
	-moz-border-radius: 20px 0 0 0;
	border-radius: 20px 20px 20px 20px;
	-webkit-box-shadow: 0px 1px 0px #ad392d, inset 0px 1px 0px white;
	-moz-box-shadow: 0px 1px 0px #ad392d, inset 0px 1px 0px white;
	box-shadow: 0px 1px 0px #ad392d, inset 0px 1px 0px white;
	/* box-shadow: 20px 20px 20px; */
	box-shadow: 18px 20px 56px;
	transform: translateX(-50%);
	min-height: 250px;
}

#login-box .logo .logo-caption {
	font-family: 'Poiret One', cursive;
	/* color: white; */
	text-align: center;
	margin-bottom: 0px;
}

#login-box .logo .tweak {
	color: #ff5252;
}

#login-box .controls {
	padding-top: 6px;
}

#login-box .controls input {
	border-radius: 0px;
	background: rgb(98, 96, 96);
	border: 0px;
	color: white;
	font-family: 'Nunito', sans-serif;
}

#login-box .controls input:focus {
	box-shadow: none;
}

#login-box .controls input:first-child {
	border-top-left-radius: 2px;
	border-top-right-radius: 2px;
}

#login-box .controls input:last-child {
	border-bottom-left-radius: 2px;
	border-bottom-right-radius: 2px;
}

#login-box button.btn-custom {
	border-radius: 2px;
	margin-top: 8px;
	/* background:#7b7b7b; */
	background: #ff5252;
	border-color: rgba(48, 46, 45, 1);
	color: white;
	font-family: 'Nunito', sans-serif;
}

#login-box button.btn-custom:hover {
	-webkit-transition: all 500ms ease;
	-moz-transition: all 500ms ease;
	-ms-transition: all 500ms ease;
	-o-transition: all 500ms ease;
	transition: all 500ms ease;
	background: rgba(48, 46, 45, 1);
	/* border-color: #424242; */
	border-color: #ff5252;
}

.btn-facebook {
	color: #fff;
	background-color: #3b5998;
	border-color: rgba(0, 0, 0, 0.2);
}

.btn-facebook-disabled {
	color: #fff;
	background-color: #ccc;
	border-color: rgba(0, 0, 0, 0.2);
}

#imagerepeat {
	background-image: url(/img/);
	background-repeat: repeat-x;
}

#909aa0
.up {
	text-align: right;
}

.sign div {
	display: inline-block;
	width: 50%;
	line-height: 50px;
	color: #ccc;
	font-size: 14px;
}

* {
	margin: 0;
	padding: 0;
}

.up a {
	display: block;
	background: #1f7bb6;
	text-align: center;
	height: 35px;
	line-height: 35px;
	width: 50%;
	font-size: 16px;
	text-decoration: none;
	color: #eee;
	border-bottom: solid 3px #1f7bb6;
	border-radius: 3px;
	font-weight: bold;
	margin-left: 50%;
}

.sign {
	width: 100%;
	padding: 0 5%;
	height: 50px;
	display: table;
	background: #556b8d;
}

.btn-google {
	color: #fff;
	background-color: #dd4b39;
	border-color: rgba(0, 0, 0, 0.2);
}

.btn-google-disabled {
	color: #fff;
	background-color: #ccc;
	border-color: rgba(0, 0, 0, 0.2);
}

.btn-social {
	position: relative;
	padding-left: 44px;
	text-align: left;
	white-space: nowrap;
	overflow: hidden;
	text-overflow: ellipsis;
}

.btn {
	display: inline-block;
	padding: 6px 12px;
	margin-bottom: 0;
	font-size: 14px;
	font-weight: normal;
	line-height: 1.42857143;
	text-align: center;
	white-space: nowrap;
	vertical-align: middle;
	-ms-touch-action: manipulation;
	touch-action: manipulation;
	cursor: pointer;
	-webkit-user-select: none;
	-moz-user-select: none;
	-ms-user-select: none;
	user-select: none;
	background-image: none;
	border: 1px solid transparent;
	border-radius: 4px;
}

a {
	color: #337ab7;
	text-decoration: none;
}

a {
	background-color: transparent;
}

* {
	-webkit-box-sizing: border-box;
	-moz-box-sizing: border-box;
	box-sizing: border-box;
}

.panel>.panel-heading {
	padding: 14px 10px;
}

.w3-animate-fading {
	animation: fading 5s infinite;
}




















@import url('https://fonts.googleapis.com/css?family=Raleway:400,500,600,700,800,900');
html {
	box-sizing: border-box;
}
*, *:before, *:after {
	box-sizing: inherit;
}
article, header, section, aside, details, figcaption, figure, footer, header, hgroup, main, nav, section, summary {
	display: block;
}
body {
	background: #d9e5ed none repeat scroll 0 0;
	color: #222;
	font-size: 100%;
	line-height: 24px;
	margin: 0;
	padding: 0;
	font-family: "Raleway", sans-serif;
}
a {
	font-family: "Raleway", sans-serif;
	text-decoration: none;
	outline: none;
}
a:hover, a:focus {
	color: #373e18;
}
section {
	float: left;
	width: 100%;
	padding-bottom: 3em;
}
h2 {
	color: #1a0e0e;
	font-size: 26px;
	font-weight: 700;
	margin: 0;
	line-height: normal;
	text-transform: uppercase;
}
h2 span {
	display: block;
	padding: 0;
	font-size: 18px;
	opacity: 0.7;
	margin-top: 5px;
	text-transform: uppercase;
}
#float-right {
	float: right;
}
.ScriptTop {
	background: #fff none repeat scroll 0 0;
	float: left;
	font-size: 0.69em;
	font-weight: 600;
	line-height: 2.2;
	padding: 12px 0;
	text-transform: uppercase;
	width: 100%;
}
.ScriptTop ul {
	margin: 24px 0;
	padding: 0;
	text-align: left;
}
.ScriptTop li {
	list-style: none;
	display: inline-block;
}
.ScriptTop li a {
	background: #6a4aed none repeat scroll 0 0;
	color: #fff;
	display: inline-block;
	font-size: 14px;
	font-weight: 600;
	padding: 5px 18px;
	text-decoration: none;
	text-transform: capitalize;
}
.ScriptTop li a:hover {
	background: #000;
	color: #fff;
}
.ScriptHeader {
	float: left;
	width: 100%;
	padding: 2em 0;
}
.rt-heading {
	margin: 0 auto;
	text-align: center;
}
.Scriptcontent {
	line-height: 28px;
}
.ScriptHeader h1 {
	font-family: "brandon-grotesque", "Brandon Grotesque", "Source Sans Pro", "Segoe UI", Frutiger, "Frutiger Linotype", "Dejavu Sans", "Helvetica Neue", Arial, sans-serif;
	text-rendering: optimizeLegibility;
	-webkit-font-smoothing: antialiased;
	color: #6a4aed;
	font-size: 26px;
	font-weight: 700;
	margin: 0;
	line-height: normal;
}
.ScriptHeader h2 {
	color: #312c8f;
	font-size: 20px;
	font-weight: 400;
	margin: 5px 0 0;
	line-height: normal;
}
.ScriptHeader h1 span {
	display: block;
	padding: 0;
	font-size: 22px;
	opacity: 0.7;
	margin-top: 5px;
}
.ScriptHeader span {
	display: block;
	padding: 0;
	font-size: 22px;
	opacity: 0.7;
	margin-top: 5px;
}
.rt-container {
	margin: 0 auto;
	padding-left: 12px;
	padding-right: 12px;
}
.rt-row:before, .rt-row:after {
	display: table;
	line-height: 0;
	content: "";
}
.rt-row:after {
	clear: both;
}
[class^="col-rt-"] {
	box-sizing: border-box;
	-webkit-box-sizing: border-box;
	-moz-box-sizing: border-box;
	-o-box-sizing: border-box;
	-ms-box-sizing: border-box;
	padding: 0 15px;
	min-height: 1px;
	position: relative;
}
@media (min-width: 768px) {
	.rt-container {
		width: 750px;
	}
	[class^="col-rt-"] {
		float: left;
		width: 49.9999999999%;
	}
	.col-rt-6, .col-rt-12 {
		width: 100%;
	}
}
@media (min-width: 1200px) {
	.rt-container {
		/* width: 1170px; */
	}
	.col-rt-1 {
		width: 16.6%;
	}
	.col-rt-2 {
		width: 30.33%;
	}
	.col-rt-3 {
		width: 50%;
	}
	.col-rt-4 {
		width: 67.664%;
	}
	.col-rt-5 {
		width: 83.33%;
	}
}
@media only screen and (min-width:240px) and (max-width: 768px) {
	.ScriptTop h1, .ScriptTop ul {
		text-align: center;
	}
	.ScriptTop h1 {
		margin-top: 0;
		margin-bottom: 15px;
	}
	.ScriptTop ul {
		margin-top: 12px;
	}
	.ScriptHeader h1, .ScriptHeader h2, .scriptnav ul {
		text-align: center;
	}
	.scriptnav ul {
		margin-top: 12px;
	}
	#float-right {
		float: none;
	}
}
.feedback {
	width: 100%;
	max-width: 780px;
	background: #fff;
	margin: 0 auto;
	padding: 15px;
	box-shadow: 1px 1px 16px rgba(0, 0, 0, 0.3);
}
.survey-hr {
	margin: 10px 0;
	border: .5px solid #ddd;
}
.star-rating {
	margin: 25px 0 0px;
	font-size: 0;
	white-space: nowrap;
	display: inline-block;
	width: 175px;
	height: 35px;
	overflow: hidden;
	position: relative;
	background: url('data:image/svg+xml;base64,PHN2ZyB2ZXJzaW9uPSIxLjEiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgeG1sbnM6eGxpbms9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkveGxpbmsiIHg9IjBweCIgeT0iMHB4IiB3aWR0aD0iMjBweCIgaGVpZ2h0PSIyMHB4IiB2aWV3Qm94PSIwIDAgMjAgMjAiIGVuYWJsZS1iYWNrZ3JvdW5kPSJuZXcgMCAwIDIwIDIwIiB4bWw6c3BhY2U9InByZXNlcnZlIj48cG9seWdvbiBmaWxsPSIjREREREREIiBwb2ludHM9IjEwLDAgMTMuMDksNi41ODMgMjAsNy42MzkgMTUsMTIuNzY0IDE2LjE4LDIwIDEwLDE2LjU4MyAzLjgyLDIwIDUsMTIuNzY0IDAsNy42MzkgNi45MSw2LjU4MyAiLz48L3N2Zz4=');
	background-size: contain;
}
.star-rating i {
	opacity: 0;
	position: absolute;
	left: 0;
	top: 0;
	height: 100%;
	width: 20%;
	z-index: 1;
	background: url('data:image/svg+xml;base64,PHN2ZyB2ZXJzaW9uPSIxLjEiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgeG1sbnM6eGxpbms9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkveGxpbmsiIHg9IjBweCIgeT0iMHB4IiB3aWR0aD0iMjBweCIgaGVpZ2h0PSIyMHB4IiB2aWV3Qm94PSIwIDAgMjAgMjAiIGVuYWJsZS1iYWNrZ3JvdW5kPSJuZXcgMCAwIDIwIDIwIiB4bWw6c3BhY2U9InByZXNlcnZlIj48cG9seWdvbiBmaWxsPSIjRkZERjg4IiBwb2ludHM9IjEwLDAgMTMuMDksNi41ODMgMjAsNy42MzkgMTUsMTIuNzY0IDE2LjE4LDIwIDEwLDE2LjU4MyAzLjgyLDIwIDUsMTIuNzY0IDAsNy42MzkgNi45MSw2LjU4MyAiLz48L3N2Zz4=');
	background-size: contain;
}
.star-rating input {
	-moz-appearance: none;
	-webkit-appearance: none;
	opacity: 0;
	display: inline-block;
	width: 20%;
	height: 100%;
	margin: 0;
	padding: 0;
	z-index: 2;
	position: relative;
}
.star-rating input:hover+i, .star-rating input:checked+i {
	opacity: 1;
}
.star-rating i~i {
	width: 40%;
}
.star-rating i~i~i {
	width: 60%;
}
.star-rating i~i~i~i {
	width: 80%;
}
.star-rating i~i~i~i~i {
	width: 100%;
}
.choice {
	position: fixed;
	top: 0;
	left: 0;
	right: 0;
	text-align: center;
	padding: 20px;
	display: block;
}
span.scale-rating {
	margin: 5px 0 15px;
	display: inline-block;
	width: 100%;
}
span.scale-rating>label {
	position: relative;
	-webkit-appearance: none;
	outline: 0 !important;
	border: 1px solid grey;
	height: 33px;
	margin: 0 5px 0 0;
	width: calc(10% - 7px);
	float: left;
	cursor: pointer;
}
span.scale-rating label {
	position: relative;
	-webkit-appearance: none;
	outline: 0 !important;
	height: 33px;
	margin: 0 5px 0 0;
	width: calc(10% - 7px);
	float: left;
	cursor: pointer;
}
span.scale-rating input[type=radio] {
	position: absolute;
	-webkit-appearance: none;
	opacity: 0;
	outline: 0 !important;
	/*border-right: 1px solid grey;*/
	height: 33px;
	margin: 0 5px 0 0;
	width: 100%;
	float: left;
	cursor: pointer;
	z-index: 3;
}
span.scale-rating label:hover {
	background: #fddf8d;
}
span.scale-rating input[type=radio]:last-child {
	border-right: 0;
}
span.scale-rating label input[type=radio]:checked~label {
	-webkit-appearance: none;
	margin: 0;
	background: #fddf8d;
}
span.scale-rating label:before {
	content: attr(value);
	top: 7px;
	width: 100%;
	position: absolute;
	left: 0;
	right: 0;
	text-align: center;
	vertical-align: middle;
	z-index: 2;
}

.popup {
	width : 400px;
	background : #fff;
	border-radius : 6px;
	position : absolute;
	top : 0;
	left : 50%;
	transform : translate(-50%,-50%) scale(0.1);
	text-align: center;
	padding : 0 30px 30px;
	color : #333;	
	visibility : hidden;
}
.open-popup {	
	visibility : visible;
	top : 50%;
	transform : translate(-50%,-50%) scale(1);
}
.popup img {
	width : 100px;
	margin-top : -50px;
	border-radius : 50%;
	box-shadow: 0 2px 5px rgba(0,0,0,0.2);		
}
.popup h2 {
	font-size : 38px;
	font-weight : 500;
	margin : 30px 0 10px;		
}
.popup button {
	width : 100%;
	margin-top : 50px;
	padding : 10px 0;
	background : #6fd649;
	color : #fff;
	border : 0;
	outline : none;
	font-size : 18px;
	border-radius : 4px;
	cursor : pointer; 	
	box-shadow: 0 5px 5px rgba(0,0,0,0.2);		
}
.column-container { 
  display: flex; 
} 
 
.column { 
  flex: 1; 
  padding: 10px; 
}
table {
  font-family: arial, sans-serif;
  border-collapse: collapse;
  width: 100%;
}

td, th {
  border: 1px solid #dddddd;
  text-align: left;
  padding: 8px;
}

tr:nth-child(even) {
  background-color: #f6d8d8;
}
</style>
</head>

<body data-ng-controller="demoController" class="body-login-bg"
	onload="setImageSrc()">
	<section class="container animated fadeInUp">
		<div class="row" style="padding-top: 5%;">
			<div class="col-md-12 col-md-offset-3">
				<div id="login-wrapper">
					<header>
						<div style="text-align: center;">
							<strong>
								<c:if test="${not empty errMsg &&  errMsg ne 'a' && onLoad}">
									<c:if test="${timeValid}">
									<c:if test="${poFeedbackSubmitted}">
										<div class="popup" id="popup"
											style="z-index: 10000; position: fixed;">
											<img src="/MARSALINER/img/exclamation.png">
											<h2>Information!</h2>
											<p>${errMsg}</p>
											<button type="button" onclick="closePopup()">Close</button>
										</div>
										</c:if>
									<c:if test="${!poFeedbackSubmitted}">
										<div class="popup" id="popup"
											style="z-index: 10000; position: fixed;">
											<img src="/MARSALINER/img/tick.png">
											<h2>Thank You!</h2>
											<p>${errMsg}</p>
											<button type="button" onclick="closePopup()">Close</button>
										</div>
										</c:if>
									</c:if>
									<c:if test="${!timeValid}">
										<div class="popup" id="popup"
											style="z-index: 10000; position: fixed;">
											<img src="/MARSALINER/img/time_out.png">
											<h2>Sorry!</h2>
											<p>${errMsg}</p>
											<button type="button" onclick="closePopup()">Close</button>
										</div>
									</c:if>
								</c:if>
								<c:if test="${not empty errMsg &&  errMsg ne 'a' && !onLoad}">
									<c:if test="${successSave}">
										<div class="popup" id="popup"
											style="z-index: 10000; position: fixed;">
											<img src="/MARSALINER/img/tick.png">
											<h2>Thank You!</h2>
											<p>${errMsg}</p>
											<button type="button" onclick="closePopup()">Close</button>
										</div>
									</c:if>
									<c:if test="${!successSave}">
										<div class="popup" id="popup"
											style="z-index: 10000; position: fixed;">
											<img src="/MARSALINER/img/time_out.png">
											<h2>Sorry!</h2>
											<p>${errMsg}</p>
											<button type="button" onclick="closePopup()">Close</button>
										</div>
									</c:if>
								</c:if>
							</strong>
						</div>
					</header>

					<form class="form-horizontal" role="form" action="/MARSALINER/submitMasterFeedback"
						method="post" id="formreset">
						<input type="hidden" name="domaininfo" id="domain_info">
						<input type="hidden" name="macAddress" id="macAddress">
						<input type="hidden" name="vessel" id="vessel" value="${vessel}">
						<input type="hidden" name="voyage" id="voyage" value="${voyage}">
						<input type="hidden" name="port" id="port" value="${port}">
						<input type="hidden" name="supplyDate" id="supplyDate" value="${supplyDate}">
						<input type="hidden" name="supplier" id="supplier" value="${supplier}">
						<input type="hidden" name="bunkerConfNo" id="bunkerConfNo" value="${bunkerConfNo}">
						<input type="hidden" name="poNumber" id="poNumber" value="${poNumber}">
						<input type="hidden" name="errMsg" id="errMsg" value="${errMsg}">
						<input type="hidden" name="reTime" id="reTime" value="${reTime}">
						<input type="hidden" name="onLoad" id="onLoad" value="${onLoad}">
						<input type="hidden" name="timeValid" id="timeValid" value="${timeValid}">
						<div id="login-box">
							<div class="logo" align="center">
								<img height="100" width="275" class="img-responsive img-portfolio img-hover" src="/MARSALINER/img/marsalogo.png" />
							</div>
							<br>
							<header>
								<div style="text-align: center;">
									<h1>
										<span style="color: black;">SUPPLIER SATISFACTION SURVEY</span>
									</h1>
								</div>
							</header>

							<div class="controls" style="margin-bottom: 32px;">
								<br>
								<section>
									<div class="rt-container">
										<div class="col-rt-12">
											<div class="Scriptcontent">
												<div class="feedback">
													<div class="column-container">
														<div class="column">
															<h4>
																<span style="color: black;">Vessel : </span>
																<span style="color: black;">${vessel}</span>
															</h4>
														</div>
														<div class="column">
															<h4>
																<span style="color: black;">Voyage : </span>
																<span style="color: black;">${voyage}</span>
															</h4>
														</div>
													</div>
													<div class="column-container">
														<div class="column">
															<h4>
																<span style="color: black;">Location : </span>
																<span style="color: black;">${port}</span>
															</h4>
														</div>
														<div class="column">
															<h4>
																<span style="color: black;">Supply Date : </span>
																<span style="color: black;">${supplyDate}</span>
															</h4>
														</div>
													</div>
													<div class="column-container">
														<div class="column">
															<h4>
																<span style="color: black;">Physical Supplier : </span>
																<label>${supplier}</label>
															</h4>
														</div>
														<div class="column">
															<h4>
																<span style="color: black;">Barge : </span> <input
																	type="text" id="barge"
																	style="width: inherit; padding: 10px"
																	class="form-control input-sm" ng-model="barge"
																	name="barge" friendly-name="Barge" required />
															</h4>
														</div>
													</div>
													<div class="column-container">
														<div class="column">
															<h4>
																<span style="color: black;">Bunker Confirmation No : </span>
																<label>${bunkerConfNo}</label>
															</h4>
														</div>
														<div class="column">
														</div>
													</div>
													<br>
													<table >
														<tr>
															<th rowspan="2">RATING : </th>
															<th>POOR</th>
															<th>SATISFACTORY</th>
															<th>GOOD</th>
															<th>EXCELLENT</th>
														</tr>
														<tr>
															<td>1 - 3</td>
															<td>4 - 6</td>
															<td>7 - 8</td>
															<td>9 - 10</td>
														</tr>
													</table>
												</div>
											</div>
										</div>
									</div>
								</section>
							</div>



							<div class="controls">
<br>
<section>
  <div class="rt-container">
    <div class="col-rt-12">
      <div class="Scriptcontent">   
        <div class="feedback">
          <form method="post" action="#action-url">
            <label style="font-weight: bolder;">1. Intial Pre-Bunkering procedures / instructions<span style="color: red;"> *</span></label><br><br/>
            <div style="color:grey">
              <span style="float:left">
                POOR
              </span>
              <span style="float:right">
                BEST
              </span>
            </div>
            <span class="scale-rating">
              <label value="1">
                <input type="radio" id="pointOne" name="pointOne" ng-model="pointOne" name="rating" value="1" required>
                <label style="width:100%;"></label>
              </label>
              <label value="2">
                <input type="radio" id="pointOne" name="pointOne" ng-model="pointOne" name="rating" value="2">
                <label style="width:100%;"></label>
              </label>
              <label value="3">
                <input type="radio" id="pointOne" name="pointOne" ng-model="pointOne" name="rating" value="3">
                <label style="width:100%;"></label>
              </label>
              <label value="4">
                <input type="radio" id="pointOne" name="pointOne" ng-model="pointOne" name="rating" value="4">
                <label style="width:100%;"></label>
              </label>
              <label value="5">
                <input type="radio" id="pointOne" name="pointOne" ng-model="pointOne" name="rating" value="5">
                <label style="width:100%;"></label>
              </label>
              <label value="6">
                <input type="radio" id="pointOne" name="pointOne" ng-model="pointOne" name="rating" value="6">
                <label style="width:100%;"></label>
              </label>
              <label value="7">
                <input type="radio" id="pointOne" name="pointOne" ng-model="pointOne" name="rating" value="7">
                <label style="width:100%;"></label>
              </label>
              <label value="8">
                <input type="radio" id="pointOne" name="pointOne" ng-model="pointOne" name="rating" value="8">
                <label style="width:100%;"></label>
              </label>
              <label value="9">
                <input type="radio" id="pointOne" name="pointOne" ng-model="pointOne" name="rating" value="9">
                <label style="width:100%;"></label>
              </label>
              <label value="10">
                <input type="radio" id="pointOne" name="pointOne" ng-model="pointOne" name="rating" value="10">
                <label style="width:100%;"></label>
              </label>
            </span>
            <div class="clear"></div> 
            <hr class="survey-hr"> 

            <label style="font-weight: bolder;">2. Safety precautions followed during STS<span style="color: red;"> *</span></label><br><br/>
            <div style="color:grey">
              <span style="float:left">
                POOR
              </span>
              <span style="float:right">
                BEST
              </span>
            </div>
            <span class="scale-rating">
              <label value="1">
                <input type="radio" id="pointTwo" name="pointTwo" ng-model="pointTwo" name="rating" value="1" required>
                <label style="width:100%;"></label>
              </label>
              <label value="2">
                <input type="radio" id="pointTwo" name="pointTwo" ng-model="pointTwo" name="rating" value="2">
                <label style="width:100%;"></label>
              </label>
              <label value="3">
                <input type="radio" id="pointTwo" name="pointTwo" ng-model="pointTwo" name="rating" value="3">
                <label style="width:100%;"></label>
              </label>
              <label value="4">
                <input type="radio" id="pointTwo" name="pointTwo" ng-model="pointTwo" name="rating" value="4">
                <label style="width:100%;"></label>
              </label>
              <label value="5">
                <input type="radio" id="pointTwo" name="pointTwo" ng-model="pointTwo" name="rating" value="5">
                <label style="width:100%;"></label>
              </label>
              <label value="6">
                <input type="radio" id="pointTwo" name="pointTwo" ng-model="pointTwo" name="rating" value="6">
                <label style="width:100%;"></label>
              </label>
              <label value="7">
                <input type="radio" id="pointTwo" name="pointTwo" ng-model="pointTwo" name="rating" value="7">
                <label style="width:100%;"></label>
              </label>
              <label value="8">
                <input type="radio" id="pointTwo" name="pointTwo" ng-model="pointTwo" name="rating" value="8">
                <label style="width:100%;"></label>
              </label>
              <label value="9">
                <input type="radio" id="pointTwo" name="pointTwo" ng-model="pointTwo" name="rating" value="9">
                <label style="width:100%;"></label>
              </label>
              <label value="10">
                <input type="radio" id="pointTwo" name="pointTwo" ng-model="pointTwo" name="rating" value="10">
                <label style="width:100%;"></label>
              </label>
            </span>
            <div class="clear"></div> 
            <hr class="survey-hr"> 

            <label style="font-weight: bolder;">3. Condition of the Barge equipment<span style="color: red;"> *</span></label><br><br/>
            <div style="color:grey">
              <span style="float:left">
                POOR
              </span>
              <span style="float:right">
                BEST
              </span>
            </div>
            <span class="scale-rating">
              <label value="1">
                <input type="radio" id="pointThr" name="pointThr" ng-model="pointThr" name="rating" value="1" required>
                <label style="width:100%;"></label>
              </label>
              <label value="2">
                <input type="radio" id="pointThr" name="pointThr" ng-model="pointThr" name="rating" value="2">
                <label style="width:100%;"></label>
              </label>
              <label value="3">
                <input type="radio" id="pointThr" name="pointThr" ng-model="pointThr" name="rating" value="3">
                <label style="width:100%;"></label>
              </label>
              <label value="4">
                <input type="radio" id="pointThr" name="pointThr" ng-model="pointThr" name="rating" value="4">
                <label style="width:100%;"></label>
              </label>
              <label value="5">
                <input type="radio" id="pointThr" name="pointThr" ng-model="pointThr" name="rating" value="5">
                <label style="width:100%;"></label>
              </label>
              <label value="6">
                <input type="radio" id="pointThr" name="pointThr" ng-model="pointThr" name="rating" value="6">
                <label style="width:100%;"></label>
              </label>
              <label value="7">
                <input type="radio" id="pointThr" name="pointThr" ng-model="pointThr" name="rating" value="7">
                <label style="width:100%;"></label>
              </label>
              <label value="8">
                <input type="radio" id="pointThr" name="pointThr" ng-model="pointThr" name="rating" value="8">
                <label style="width:100%;"></label>
              </label>
              <label value="9">
                <input type="radio" id="pointThr" name="pointThr" ng-model="pointThr" name="rating" value="9">
                <label style="width:100%;"></label>
              </label>
              <label value="10">
                <input type="radio" id="pointThr" name="pointThr" ng-model="pointThr" name="rating" value="10">
                <label style="width:100%;"></label>
              </label>
            </span>
            <div class="clear"></div> 
            <hr class="survey-hr"> 

            <label style="font-weight: bolder;">4. Agreed pumping rate achieved<span style="color: red;"> *</span></label><br><br/>
            <div style="color:grey">
              <span style="float:left">
                POOR
              </span>
              <span style="float:right">
                BEST
              </span>
            </div>
            <span class="scale-rating">
              <label value="1">
                <input type="radio" id="pointFou" name="pointFou" ng-model="pointFou" name="rating" value="1" required>
                <label style="width:100%;"></label>
              </label>
              <label value="2">
                <input type="radio" id="pointFou" name="pointFou" ng-model="pointFou" name="rating" value="2">
                <label style="width:100%;"></label>
              </label>
              <label value="3">
                <input type="radio" id="pointFou" name="pointFou" ng-model="pointFou" name="rating" value="3">
                <label style="width:100%;"></label>
              </label>
              <label value="4">
                <input type="radio" id="pointFou" name="pointFou" ng-model="pointFou" name="rating" value="4">
                <label style="width:100%;"></label>
              </label>
              <label value="5">
                <input type="radio" id="pointFou" name="pointFou" ng-model="pointFou" name="rating" value="5">
                <label style="width:100%;"></label>
              </label>
              <label value="6">
                <input type="radio" id="pointFou" name="pointFou" ng-model="pointFou" name="rating" value="6">
                <label style="width:100%;"></label>
              </label>
              <label value="7">
                <input type="radio" id="pointFou" name="pointFou" ng-model="pointFou" name="rating" value="7">
                <label style="width:100%;"></label>
              </label>
              <label value="8">
                <input type="radio" id="pointFou" name="pointFou" ng-model="pointFou" name="rating" value="8">
                <label style="width:100%;"></label>
              </label>
              <label value="9">
                <input type="radio" id="pointFou" name="pointFou" ng-model="pointFou" name="rating" value="9">
                <label style="width:100%;"></label>
              </label>
              <label value="10">
                <input type="radio" id="pointFou" name="pointFou" ng-model="pointFou" name="rating" value="10">
                <label style="width:100%;"></label>
              </label>
            </span>
            <div class="clear"></div> 
            <hr class="survey-hr"> 

            <label style="font-weight: bolder;">5. Level of co-operation and communication<span style="color: red;"> *</span></label><br><br/>
            <div style="color:grey">
              <span style="float:left">
                POOR
              </span>
              <span style="float:right">
                BEST
              </span>
            </div>
            <span class="scale-rating">
              <label value="1">
                <input type="radio" id="pointFiv" name="pointFiv" ng-model="pointFiv" name="rating" value="1" required>
                <label style="width:100%;"></label>
              </label>
              <label value="2">
                <input type="radio" id="pointFiv" name="pointFiv" ng-model="pointFiv" name="rating" value="2">
                <label style="width:100%;"></label>
              </label>
              <label value="3">
                <input type="radio" id="pointFiv" name="pointFiv" ng-model="pointFiv" name="rating" value="3">
                <label style="width:100%;"></label>
              </label>
              <label value="4">
                <input type="radio" id="pointFiv" name="pointFiv" ng-model="pointFiv" name="rating" value="4">
                <label style="width:100%;"></label>
              </label>
              <label value="5">
                <input type="radio" id="pointFiv" name="pointFiv" ng-model="pointFiv" name="rating" value="5">
                <label style="width:100%;"></label>
              </label>
              <label value="6">
                <input type="radio" id="pointFiv" name="pointFiv" ng-model="pointFiv" name="rating" value="6">
                <label style="width:100%;"></label>
              </label>
              <label value="7">
                <input type="radio" id="pointFiv" name="pointFiv" ng-model="pointFiv" name="rating" value="7">
                <label style="width:100%;"></label>
              </label>
              <label value="8">
                <input type="radio" id="pointFiv" name="pointFiv" ng-model="pointFiv" name="rating" value="8">
                <label style="width:100%;"></label>
              </label>
              <label value="9">
                <input type="radio" id="pointFiv" name="pointFiv" ng-model="pointFiv" name="rating" value="9">
                <label style="width:100%;"></label>
              </label>
              <label value="10">
                <input type="radio" id="pointFiv" name="pointFiv" ng-model="pointFiv" name="rating" value="10">
                <label style="width:100%;"></label>
              </label>
            </span>
            <div class="clear"></div> 
            <hr class="survey-hr"> 

            <label style="font-weight: bolder;">6. Crew level of competency<span style="color: red;"> *</span></label><br><br/>
            <div style="color:grey">
              <span style="float:left">
                POOR
              </span>
              <span style="float:right">
                BEST
              </span>
            </div>
            <span class="scale-rating">
              <label value="1">
                <input type="radio" id="pointSix" name="pointSix" ng-model="pointSix" name="rating" value="1" required>
                <label style="width:100%;"></label>
              </label>
              <label value="2">
                <input type="radio" id="pointSix" name="pointSix" ng-model="pointSix" name="rating" value="2">
                <label style="width:100%;"></label>
              </label>
              <label value="3">
                <input type="radio" id="pointSix" name="pointSix" ng-model="pointSix" name="rating" value="3">
                <label style="width:100%;"></label>
              </label>
              <label value="4">
                <input type="radio" id="pointSix" name="pointSix" ng-model="pointSix" name="rating" value="4">
                <label style="width:100%;"></label>
              </label>
              <label value="5">
                <input type="radio" id="pointSix" name="pointSix" ng-model="pointSix" name="rating" value="5">
                <label style="width:100%;"></label>
              </label>
              <label value="6">
                <input type="radio" id="pointSix" name="pointSix" ng-model="pointSix" name="rating" value="6">
                <label style="width:100%;"></label>
              </label>
              <label value="7">
                <input type="radio" id="pointSix" name="pointSix" ng-model="pointSix" name="rating" value="7">
                <label style="width:100%;"></label>
              </label>
              <label value="8">
                <input type="radio" id="pointSix" name="pointSix" ng-model="pointSix" name="rating" value="8">
                <label style="width:100%;"></label>
              </label>
              <label value="9">
                <input type="radio" id="pointSix" name="pointSix" ng-model="pointSix" name="rating" value="9">
                <label style="width:100%;"></label>
              </label>
              <label value="10">
                <input type="radio" id="pointSix" name="pointSix" ng-model="pointSix" name="rating" value="10">
                <label style="width:100%;"></label>
              </label>
            </span>
            <div class="clear"></div> 
            <hr class="survey-hr"> 

            <label style="font-weight: bolder;">7. Timely delivery<span style="color: red;"> *</span></label><br><br/>
            <div style="color:grey">
              <span style="float:left">
                POOR
              </span>
              <span style="float:right">
                BEST
              </span>
            </div>
            <span class="scale-rating">
              <label value="1">
                <input type="radio" id="pointSev" name="pointSev" ng-model="pointSev" name="rating" value="1" required>
                <label style="width:100%;"></label>
              </label>
              <label value="2">
                <input type="radio" id="pointSev" name="pointSev" ng-model="pointSev" name="rating" value="2">
                <label style="width:100%;"></label>
              </label>
              <label value="3">
                <input type="radio" id="pointSev" name="pointSev" ng-model="pointSev" name="rating" value="3">
                <label style="width:100%;"></label>
              </label>
              <label value="4">
                <input type="radio" id="pointSev" name="pointSev" ng-model="pointSev" name="rating" value="4">
                <label style="width:100%;"></label>
              </label>
              <label value="5">
                <input type="radio" id="pointSev" name="pointSev" ng-model="pointSev" name="rating" value="5">
                <label style="width:100%;"></label>
              </label>
              <label value="6">
                <input type="radio" id="pointSev" name="pointSev" ng-model="pointSev" name="rating" value="6">
                <label style="width:100%;"></label>
              </label>
              <label value="7">
                <input type="radio" id="pointSev" name="pointSev" ng-model="pointSev" name="rating" value="7">
                <label style="width:100%;"></label>
              </label>
              <label value="8">
                <input type="radio" id="pointSev" name="pointSev" ng-model="pointSev" name="rating" value="8">
                <label style="width:100%;"></label>
              </label>
              <label value="9">
                <input type="radio" id="pointSev" name="pointSev" ng-model="pointSev" name="rating" value="9">
                <label style="width:100%;"></label>
              </label>
              <label value="10">
                <input type="radio" id="pointSev" name="pointSev" ng-model="pointSev" name="rating" value="10">
                <label style="width:100%;"></label>
              </label>
            </span>
            <div class="clear"></div> 
            <hr class="survey-hr"> 

            <label style="font-weight: bolder;">8. Overall experience with the supplier<span style="color: red;">*</span></label><br><br/>
            <div style="color:grey">
              <span style="float:left">
                POOR
              </span>
              <span style="float:right">
                BEST
              </span>
            </div>
            <span class="scale-rating">
              <label value="1">
                <input type="radio" id="pointEig" name="pointEig" ng-model="pointEig" name="rating" value="1" required>
                <label style="width:100%;"></label>
              </label>
              <label value="2">
                <input type="radio" id="pointEig" name="pointEig" ng-model="pointEig" name="rating" value="2">
                <label style="width:100%;"></label>
              </label>
              <label value="3">
                <input type="radio" id="pointEig" name="pointEig" ng-model="pointEig" name="rating" value="3">
                <label style="width:100%;"></label>
              </label>
              <label value="4">
                <input type="radio" id="pointEig" name="pointEig" ng-model="pointEig" name="rating" value="4">
                <label style="width:100%;"></label>
              </label>
              <label value="5">
                <input type="radio" id="pointEig" name="pointEig" ng-model="pointEig" name="rating" value="5">
                <label style="width:100%;"></label>
              </label>
              <label value="6">
                <input type="radio" id="pointEig" name="pointEig" ng-model="pointEig" name="rating" value="6">
                <label style="width:100%;"></label>
              </label>
              <label value="7">
                <input type="radio" id="pointEig" name="pointEig" ng-model="pointEig" name="rating" value="7">
                <label style="width:100%;"></label>
              </label>
              <label value="8">
                <input type="radio" id="pointEig" name="pointEig" ng-model="pointEig" name="rating" value="8">
                <label style="width:100%;"></label>
              </label>
              <label value="9">
                <input type="radio" id="pointEig" name="pointEig" ng-model="pointEig" name="rating" value="9">
                <label style="width:100%;"></label>
              </label>
              <label value="10">
                <input type="radio" id="pointEig" name="pointEig" ng-model="pointEig" name="rating" value="10">
                <label style="width:100%;"></label>
              </label>
            </span>
            
            <div class="clear"></div> 
            <hr class="survey-hr"> 

            <label style="font-weight: bolder;">9. Would you recommend the bunker supplier for future supply<span style="color: red;">*</span></label><br><br/>
            <div style="color:grey">
              <span style="float:left">
                POOR
              </span>
              <span style="float:right">
                BEST
              </span>
            </div>
            <span class="scale-rating">
              <label value="1">
                <input type="radio" id="pointNine" name="pointNine" ng-model="pointNine" name="rating" value="1" required>
                <label style="width:100%;"></label>
              </label>
              <label value="2">
                <input type="radio" id="pointNine" name="pointNine" ng-model="pointNine" name="rating" value="2">
                <label style="width:100%;"></label>
              </label>
              <label value="3">
                <input type="radio" id="pointNine" name="pointNine" ng-model="pointNine" name="rating" value="3">
                <label style="width:100%;"></label>
              </label>
              <label value="4">
                <input type="radio" id="pointNine" name="pointNine" ng-model="pointNine" name="rating" value="4">
                <label style="width:100%;"></label>
              </label>
              <label value="5">
                <input type="radio" id="pointNine" name="pointNine" ng-model="pointNine" name="rating" value="5">
                <label style="width:100%;"></label>
              </label>
              <label value="6">
                <input type="radio" id="pointNine" name="pointNine" ng-model="pointNine" name="rating" value="6">
                <label style="width:100%;"></label>
              </label>
              <label value="7">
                <input type="radio" id="pointNine" name="pointNine" ng-model="pointNine" name="rating" value="7">
                <label style="width:100%;"></label>
              </label>
              <label value="8">
                <input type="radio" id="pointNine" name="pointNine" ng-model="pointNine" name="rating" value="8">
                <label style="width:100%;"></label>
              </label>
              <label value="9">
                <input type="radio" id="pointNine" name="pointNine" ng-model="pointNine" name="rating" value="9">
                <label style="width:100%;"></label>
              </label>
              <label value="10">
                <input type="radio" id="pointNine" name="pointNine" ng-model="pointNine" name="rating" value="10">
                <label style="width:100%;"></label>
              </label>
            </span>
            
            <div class="clear"></div> 
            <hr class="survey-hr"> 

            <label style="font-weight: bolder;">10. Competency of the barge cargo officer/chief engineer<span style="color: red;">*</span></label><br><br/>
            <div style="color:grey">
              <span style="float:left">
                POOR
              </span>
              <span style="float:right">
                BEST
              </span>
            </div>
            <span class="scale-rating">
              <label value="1">
                <input type="radio" id="pointTen" name="pointTen" ng-model="pointTen" name="rating" value="1" required>
                <label style="width:100%;"></label>
              </label>
              <label value="2">
                <input type="radio" id="pointTen" name="pointTen" ng-model="pointTen" name="rating" value="2">
                <label style="width:100%;"></label>
              </label>
              <label value="3">
                <input type="radio" id="pointTen" name="pointTen" ng-model="pointTen" name="rating" value="3">
                <label style="width:100%;"></label>
              </label>
              <label value="4">
                <input type="radio" id="pointTen" name="pointTen" ng-model="pointTen" name="rating" value="4">
                <label style="width:100%;"></label>
              </label>
              <label value="5">
                <input type="radio" id="pointTen" name="pointTen" ng-model="pointTen" name="rating" value="5">
                <label style="width:100%;"></label>
              </label>
              <label value="6">
                <input type="radio" id="pointTen" name="pointTen" ng-model="pointTen" name="rating" value="6">
                <label style="width:100%;"></label>
              </label>
              <label value="7">
                <input type="radio" id="pointTen" name="pointTen" ng-model="pointTen" name="rating" value="7">
                <label style="width:100%;"></label>
              </label>
              <label value="8">
                <input type="radio" id="pointTen" name="pointTen" ng-model="pointTen" name="rating" value="8">
                <label style="width:100%;"></label>
              </label>
              <label value="9">
                <input type="radio" id="pointTen" name="pointTen" ng-model="pointTen" name="rating" value="9">
                <label style="width:100%;"></label>
              </label>
              <label value="10">
                <input type="radio" id="pointTen" name="pointTen" ng-model="pointTen" name="rating" value="10">
                <label style="width:100%;"></label>
              </label>
            </span>
            <div class="clear"></div> 
            <hr class="survey-hr"> 
            <label style="font-weight: bolder;">Additional Comments<span style="color: red;">*</span></label><br/>            
            <span class="scale-rating">
				<textarea rows="3" cols="70" id="remarks" style="height: 100px; width : inherit; border-radius : 15px 15px 15px 15px; padding : 20px"
					class="form-control input-sm" ng-model="remarks"
					name="remarks" friendly-name="Remarks"
					maxlength="250" required></textarea>
			</span>
            <div class="clear"></div> 
            <hr class="survey-hr"> 
            <label style="font-weight: bolder;">NAME<span style="color: red;">*</span></label><br/>            
            <span class="scale-rating">
				<textarea rows="1" cols="70" id="name" style="height: 50px; width : inherit; border-radius : 15px 15px 15px 15px; padding : 10px;"
					class="form-control input-sm" ng-model="name"
					name="name" friendly-name="Name"
					maxlength="250" required></textarea>
			</span>
            <div class="clear"></div> 
            <hr class="survey-hr"> 
            <label style="font-weight: bolder;">RANK<span style="color: red;">*</span></label><br/>            
            <span class="scale-rating">
				<textarea rows="1" cols="70" id="rank" style="height: 50px; width : inherit; border-radius : 15px 15px 15px 15px; padding : 10px;"
					class="form-control input-sm" ng-model="rank"
					name="rank" friendly-name="Rank"
					maxlength="100" required></textarea>
			</span>
            <div class="clear"></div>
			<div style="text-align: center;">
				<button type="submit"
				 style="background: #43a7d5; color: #fff; padding: 12px; border: 0"
				 class="btn btn-default btn-block btn-custom" name="btn">Submit your review</button>
			</div>
			</form>
        </div>     
    	</div>
		</div>
  </div>
</section>
							</div>
							<br>
							<div class="text-center">
								<h5 style="text-align:center;">
									MARSALINER &copy;
									<fmt:formatDate value="${date}" pattern="yyyy"/>
								</h5>
							</div>
						</div>
					</form>
				</div>
			</div>
		</div>
	</section>
	<!--  <script src="js/loginscripts.js"></script> -->
	<div class="backstretch "
		style="left: 0px; top: 0px; overflow: hidden; margin: 0px; padding: 0px; height: 104px; width: 100%; z-index: -999999; position: fixed;">
		<img class="w3-animate-fading" id="img1"
			style="left: 0px; top: 0px; overflow: hidden; margin: 0px; padding: 0px; height: 100%; width: 100%; z-index: -999999; position: fixed;"
			src="">
	</div>
	<!-- <script src="build/loginjs.js"></script> -->
<script src="../../../js/vendor/jquery/dist/jquery.min.js"></script>
<script src="../../../js/vendor/bootstrap/dist/js/bootstrap.min.js"></script>
<script src="../../../js/vendor/jquery-ui/jquery-ui-1.10.0.custom.min.js"></script>
<script src="../../../js/vendor/angular/angular.js"></script>
<script src="../../../js/vendor/angular/angular.ui.min.js"></script>
<script src="../../../js/vendor/ng-backstretch/ng-backstretch.js"></script>
<script src="../../../js/app/login/login.js"></script>
<%-- 	<%@include file="loginscripts.jsp"%> --%>
	<script type="text/javascript">
        var images = [];
        images[0] = "/MARSALINER/img/vessel_modification.jpg";
        var img1 = document.getElementById('img1');
        img1.src = images[0];


    	let popup = document.getElementById('popup');
    	
    	function openPopup() {
    	    popup.classList.add("open-popup");
    	}
    	openPopup();
    	function closePopup() {
    	    popup.classList.remove("open-popup");
            window.close();
    	}
    </script>
</body>
</html>